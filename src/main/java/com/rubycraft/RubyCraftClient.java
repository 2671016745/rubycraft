package com.rubycraft;

import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

/**
 * 客户端染色。
 *
 * 本模组不自带任何 PNG 贴图，而是复用原版材质并通过颜色处理器染色：
 * 最终像素 = 贴图像素 × 处理器返回的颜色。
 * 模型 JSON 中 tintindex=0 的层/面会被交给颜色处理器上色。
 */
@EventBusSubscriber(modid = RubyCraft.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class RubyCraftClient {

    /** 物品染色：红宝石、红宝石粒、红宝石苹果 + 五件工具 */
    @SubscribeEvent
    public static void onRegisterItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> tintIndex == 0 ? RubyCraft.RUBY_COLOR : 0xFFFFFF,
                RubyCraft.RUBY.get(),
                RubyCraft.RUBY_NUGGET.get(),
                RubyCraft.RUBY_APPLE.get(),
                RubyCraft.RUBY_SWORD.get(),
                RubyCraft.RUBY_PICKAXE.get(),
                RubyCraft.RUBY_AXE.get(),
                RubyCraft.RUBY_SHOVEL.get(),
                RubyCraft.RUBY_HOE.get());

        // 盔甲图标：layer0 皮革底色按染料上色（默认红宝石色），layer1 皮革细节层不染。
        // 存储的 DYED_COLOR 可能是只含 RGB 的旧值（alpha=0 → 渲染透明），统一补满 alpha
        event.register((stack, tintIndex) -> tintIndex == 0
                        ? (DyedItemColor.getOrDefault(stack, RubyCraft.RUBY_COLOR) | 0xFF000000) : -1,
                RubyCraft.RUBY_HELMET.get(),
                RubyCraft.RUBY_CHESTPLATE.get(),
                RubyCraft.RUBY_LEGGINGS.get(),
                RubyCraft.RUBY_BOOTS.get());

        // 方块物品（背包/手持里的方块图标）必须单独注册物品颜色处理器：
        // ItemColors.getColor 对未注册的物品直接返回 -1，不会回落到方块颜色处理器。
        // 漏掉这里会出现“放下的方块是红色，背包里却还是原版颜色”。
        event.register((stack, tintIndex) -> tintIndex == 0 ? RubyCraft.RUBY_COLOR : -1,
                RubyCraft.RUBY_BLOCK_ITEM.get(),
                RubyCraft.RUBY_ORE_ITEM.get(),
                RubyCraft.DEEPSLATE_RUBY_ORE_ITEM.get(),
                RubyCraft.RUBY_LAMP_ITEM.get(),
                RubyCraft.RUBY_BRICKS_ITEM.get());
    }

    /**
     * 方块染色：世界中放置的方块。
     */
    @SubscribeEvent
    public static void onRegisterBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, tintIndex) -> RubyCraft.RUBY_COLOR,
                RubyCraft.RUBY_BLOCK.get(),
                RubyCraft.RUBY_ORE.get(),
                RubyCraft.DEEPSLATE_RUBY_ORE.get(),
                RubyCraft.RUBY_LAMP.get(),
                RubyCraft.RUBY_BRICKS.get());
    }
}
