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

        // 盔甲图标：layer0 皮革底色按染料上色（默认红宝石色），layer1 皮革细节层不染
        event.register((stack, tintIndex) -> tintIndex == 0
                        ? DyedItemColor.getOrDefault(stack, RubyCraft.RUBY_COLOR) : -1,
                RubyCraft.RUBY_HELMET.get(),
                RubyCraft.RUBY_CHESTPLATE.get(),
                RubyCraft.RUBY_LEGGINGS.get(),
                RubyCraft.RUBY_BOOTS.get());
    }

    /**
     * 方块染色。方块物品的库存渲染会自动回落到方块颜色处理器，无需重复注册。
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
