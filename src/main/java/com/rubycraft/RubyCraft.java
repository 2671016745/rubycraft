package com.rubycraft;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * RubyCraft 主类。
 * @Mod 注解的值必须与 neoforge.mods.toml 中的 modId 一致。
 */
@Mod(RubyCraft.MODID)
public class RubyCraft {

    public static final String MODID = "rubycraft";

    /**
     * 红宝石色（Ruby Red）。物品/方块颜色处理器按 32 位 ARGB 解析，
     * 必须带满 alpha（0xFF），只写 24 位 RGB（如 0xE0115F）会被解析成 alpha=0，
     * 物品渲染成全透明。方块颜色不受 alpha 影响，但统一带 alpha 最保险。
     */
    public static final int RUBY_COLOR = 0xFFE0115F;

    // DeferredRegister（延迟注册器）：先把"要注册什么"记下来，
    // 等 NeoForge 在正确的时机触发注册事件时再真正创建对象。
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // ==================== 方块 ====================

    /** 红宝石块：金属音效，硬度 5，抗爆 6，需要铁镐及以上挖掘 */
    public static final DeferredBlock<Block> RUBY_BLOCK = BLOCKS.register("ruby_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .strength(5.0F, 6.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)));

    /** 红宝石矿石（石头变种） */
    public static final DeferredBlock<Block> RUBY_ORE = BLOCKS.register("ruby_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.0F, 3.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    /** 深层红宝石矿石（深板岩变种），比石头变种更硬 */
    public static final DeferredBlock<Block> DEEPSLATE_RUBY_ORE = BLOCKS.register("deepslate_ruby_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .strength(4.5F, 3.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE)));

    /** 红宝石灯：恒定亮度 15，玻璃音效，徒手即可挖掘 */
    public static final DeferredBlock<Block> RUBY_LAMP = BLOCKS.register("ruby_lamp",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .strength(0.3F)
                    .sound(SoundType.GLASS)
                    .lightLevel(state -> 15)));

    /** 红宝石砖：装饰建筑方块，任何镐可挖 */
    public static final DeferredBlock<Block> RUBY_BRICKS = BLOCKS.register("ruby_bricks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .strength(2.0F, 6.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    // 方块要有对应的 BlockItem 才能拿在手里 / 放进背包
    public static final DeferredItem<BlockItem> RUBY_BLOCK_ITEM =
            ITEMS.registerSimpleBlockItem("ruby_block", RUBY_BLOCK);
    public static final DeferredItem<BlockItem> RUBY_ORE_ITEM =
            ITEMS.registerSimpleBlockItem("ruby_ore", RUBY_ORE);
    public static final DeferredItem<BlockItem> DEEPSLATE_RUBY_ORE_ITEM =
            ITEMS.registerSimpleBlockItem("deepslate_ruby_ore", DEEPSLATE_RUBY_ORE);
    public static final DeferredItem<BlockItem> RUBY_LAMP_ITEM =
            ITEMS.registerSimpleBlockItem("ruby_lamp", RUBY_LAMP);
    public static final DeferredItem<BlockItem> RUBY_BRICKS_ITEM =
            ITEMS.registerSimpleBlockItem("ruby_bricks", RUBY_BRICKS);

    // ==================== 物品 ====================

    /** 红宝石：基础材料 */
    public static final DeferredItem<Item> RUBY = ITEMS.register("ruby",
            () -> new Item(new Item.Properties()));

    /** 红宝石粒：9 粒 = 1 颗红宝石，方便小额交易与合成 */
    public static final DeferredItem<Item> RUBY_NUGGET = ITEMS.register("ruby_nugget",
            () -> new Item(new Item.Properties()));

    /**
     * 红宝石苹果：金苹果同款效果（生命恢复 II + 伤害吸收），随时可食用。
     * effect() 第一个参数是 Supplier<MobEffectInstance>，延迟到食用时才创建效果实例。
     */
    public static final DeferredItem<Item> RUBY_APPLE = ITEMS.register("ruby_apple",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(4)
                    .saturationModifier(1.2F)
                    .alwaysEdible()
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 100, 1), 1.0F)
                    .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 2400, 0), 1.0F)
                    .build())));

    /**
     * 工具材质（挖掘等级）。1.21.1 使用 Tier 接口，NeoForge 提供 SimpleTier 实现。
     * 修复材料是 Supplier<Ingredient>，延迟求值，避免注册顺序问题。
     */
    public static final Tier RUBY_TIER = new SimpleTier(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1200, 8.5F, 3.0F, 16,
            () -> Ingredient.of(RUBY.get()));

    public static final DeferredItem<SwordItem> RUBY_SWORD = ITEMS.register("ruby_sword",
            () -> new SwordItem(RUBY_TIER, new Item.Properties()
                    .attributes(SwordItem.createAttributes(RUBY_TIER, 3.0F, -2.4F))));

    public static final DeferredItem<PickaxeItem> RUBY_PICKAXE = ITEMS.register("ruby_pickaxe",
            () -> new PickaxeItem(RUBY_TIER, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(RUBY_TIER, 1.0F, -2.8F))));

    public static final DeferredItem<AxeItem> RUBY_AXE = ITEMS.register("ruby_axe",
            () -> new AxeItem(RUBY_TIER, new Item.Properties()
                    .attributes(AxeItem.createAttributes(RUBY_TIER, 5.0F, -3.0F))));

    public static final DeferredItem<ShovelItem> RUBY_SHOVEL = ITEMS.register("ruby_shovel",
            () -> new ShovelItem(RUBY_TIER, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(RUBY_TIER, 1.5F, -3.0F))));

    public static final DeferredItem<HoeItem> RUBY_HOE = ITEMS.register("ruby_hoe",
            () -> new HoeItem(RUBY_TIER, new Item.Properties()
                    .attributes(HoeItem.createAttributes(RUBY_TIER, -3.0F, 0.0F))));

    // ==================== 盔甲（可染色） ====================
    //
    // 零贴图方案：材质层指向原版皮革盔甲贴图（见 RubyArmorMaterials），
    // 层标记 dyeable=true，物品加入 minecraft:dyeable 标签后，
    // 渲染时读取 DYED_COLOR 组件上色。这里给每件盔甲预设默认染料 = 红宝石色，
    // 玩家还可以用任意染料在工作台重新染色（原版皮革染色配方自动生效）。

    public static final DeferredItem<ArmorItem> RUBY_HELMET = ITEMS.register("ruby_helmet",
            () -> new ArmorItem(RubyArmorMaterials.RUBY_ARMOR, ArmorItem.Type.HELMET,
                    new Item.Properties()
                            .durability(ArmorItem.Type.HELMET.getDurability(30))
                            .component(DataComponents.DYED_COLOR, new DyedItemColor(RUBY_COLOR, false))));

    public static final DeferredItem<ArmorItem> RUBY_CHESTPLATE = ITEMS.register("ruby_chestplate",
            () -> new ArmorItem(RubyArmorMaterials.RUBY_ARMOR, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties()
                            .durability(ArmorItem.Type.CHESTPLATE.getDurability(30))
                            .component(DataComponents.DYED_COLOR, new DyedItemColor(RUBY_COLOR, false))));

    public static final DeferredItem<ArmorItem> RUBY_LEGGINGS = ITEMS.register("ruby_leggings",
            () -> new ArmorItem(RubyArmorMaterials.RUBY_ARMOR, ArmorItem.Type.LEGGINGS,
                    new Item.Properties()
                            .durability(ArmorItem.Type.LEGGINGS.getDurability(30))
                            .component(DataComponents.DYED_COLOR, new DyedItemColor(RUBY_COLOR, false))));

    public static final DeferredItem<ArmorItem> RUBY_BOOTS = ITEMS.register("ruby_boots",
            () -> new ArmorItem(RubyArmorMaterials.RUBY_ARMOR, ArmorItem.Type.BOOTS,
                    new Item.Properties()
                            .durability(ArmorItem.Type.BOOTS.getDurability(30))
                            .component(DataComponents.DYED_COLOR, new DyedItemColor(RUBY_COLOR, false))));

    // ==================== 创造模式物品栏 ====================

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> RUBY_TAB =
            CREATIVE_TABS.register("ruby_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.rubycraft"))
                    .icon(() -> new ItemStack(RUBY.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(RUBY.get());
                        output.accept(RUBY_NUGGET.get());
                        output.accept(RUBY_APPLE.get());
                        output.accept(RUBY_BLOCK_ITEM.get());
                        output.accept(RUBY_BRICKS_ITEM.get());
                        output.accept(RUBY_LAMP_ITEM.get());
                        output.accept(RUBY_ORE_ITEM.get());
                        output.accept(DEEPSLATE_RUBY_ORE_ITEM.get());
                        output.accept(RUBY_SWORD.get());
                        output.accept(RUBY_PICKAXE.get());
                        output.accept(RUBY_AXE.get());
                        output.accept(RUBY_SHOVEL.get());
                        output.accept(RUBY_HOE.get());
                        output.accept(RUBY_HELMET.get());
                        output.accept(RUBY_CHESTPLATE.get());
                        output.accept(RUBY_LEGGINGS.get());
                        output.accept(RUBY_BOOTS.get());
                    })
                    .build());

    /**
     * 模组构造函数：FML 加载模组时最先执行。
     * IEventBus 是"模组事件总线"，注册类事件都发到这里。
     */
    public RubyCraft(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);
    }
}
