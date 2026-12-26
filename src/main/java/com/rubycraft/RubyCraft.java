package com.rubycraft;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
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

    // 方块要有对应的 BlockItem 才能拿在手里 / 放进背包
    public static final DeferredItem<BlockItem> RUBY_BLOCK_ITEM =
            ITEMS.registerSimpleBlockItem("ruby_block", RUBY_BLOCK);
    public static final DeferredItem<BlockItem> RUBY_ORE_ITEM =
            ITEMS.registerSimpleBlockItem("ruby_ore", RUBY_ORE);
    public static final DeferredItem<BlockItem> DEEPSLATE_RUBY_ORE_ITEM =
            ITEMS.registerSimpleBlockItem("deepslate_ruby_ore", DEEPSLATE_RUBY_ORE);

    // ==================== 物品 ====================

    /** 红宝石：基础材料 */
    public static final DeferredItem<Item> RUBY = ITEMS.register("ruby",
            () -> new Item(new Item.Properties()));

    /**
     * 工具材质。1.21 起 ToolMaterial 是一个 record：
     *   incorrectBlocksForDrops —— 不能正确挖掘的方块标签（这里用钻石级，即能挖黑曜石）
     *   durability              —— 耐久 1200（铁 250 / 钻石 1561 之间）
     *   speed                   —— 挖掘速度 8.5（钻石 8.0）
     *   attackDamageBonus       —— 攻击伤害加成 3.0
     *   enchantmentValue        —— 附魔权重 16（越高越容易出好附魔）
     *   repairIngredient        —— 铁砧修复材料：红宝石
     *
     * 注意：必须在注册回调内部调用（延迟创建），
     * 否则类加载时 RUBY 还没注册完成，Ingredient.of(RUBY.get()) 会崩溃。
     */
    private static ToolMaterial rubyMaterial() {
        return new ToolMaterial(
                BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
                1200, 8.5F, 3.0F, 16,
                Ingredient.of(RUBY.get()));
    }

    public static final DeferredItem<SwordItem> RUBY_SWORD = ITEMS.register("ruby_sword",
            () -> {
                ToolMaterial m = rubyMaterial();
                return new SwordItem(m, new Item.Properties()
                        .attributes(SwordItem.createAttributes(m, 3.0F, -2.4F)));
            });

    public static final DeferredItem<PickaxeItem> RUBY_PICKAXE = ITEMS.register("ruby_pickaxe",
            () -> {
                ToolMaterial m = rubyMaterial();
                return new PickaxeItem(m, new Item.Properties()
                        .attributes(PickaxeItem.createAttributes(m, 1.0F, -2.8F)));
            });

    public static final DeferredItem<AxeItem> RUBY_AXE = ITEMS.register("ruby_axe",
            () -> {
                ToolMaterial m = rubyMaterial();
                return new AxeItem(m, new Item.Properties()
                        .attributes(AxeItem.createAttributes(m, 5.0F, -3.0F)));
            });

    public static final DeferredItem<ShovelItem> RUBY_SHOVEL = ITEMS.register("ruby_shovel",
            () -> {
                ToolMaterial m = rubyMaterial();
                return new ShovelItem(m, new Item.Properties()
                        .attributes(ShovelItem.createAttributes(m, 1.5F, -3.0F)));
            });

    public static final DeferredItem<HoeItem> RUBY_HOE = ITEMS.register("ruby_hoe",
            () -> {
                ToolMaterial m = rubyMaterial();
                return new HoeItem(m, new Item.Properties()
                        .attributes(HoeItem.createAttributes(m, -3.0F, 0.0F)));
            });

    // ==================== 创造模式物品栏 ====================

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> RUBY_TAB =
            CREATIVE_TABS.register("ruby_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.rubycraft"))
                    .icon(() -> new ItemStack(RUBY.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(RUBY.get());
                        output.accept(RUBY_BLOCK_ITEM.get());
                        output.accept(RUBY_ORE_ITEM.get());
                        output.accept(DEEPSLATE_RUBY_ORE_ITEM.get());
                        output.accept(RUBY_SWORD.get());
                        output.accept(RUBY_PICKAXE.get());
                        output.accept(RUBY_AXE.get());
                        output.accept(RUBY_SHOVEL.get());
                        output.accept(RUBY_HOE.get());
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
