package com.rubycraft;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

/**
 * 客户端染色。
 *
 * 本模组不自带任何 PNG 贴图，而是复用原版材质（石英、铁工具、铁块、铁矿石），
 * 再通过颜色处理器把贴图乘以红宝石色 0xE0115F，得到统一的红宝石外观。
 *
 * 原理：模型 JSON 中 tintindex=0 的层/面会被交给颜色处理器上色，
 * 最终像素 = 贴图像素 × 处理器返回的颜色。
 *
 * 想换成自己画的贴图？把模型 JSON 里的 textures 指向自己的 PNG，
 * 并删掉对应的 tintindex 与本类中的注册即可。
 */
@EventBusSubscriber(modid = RubyCraft.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class RubyCraftClient {

    /** 红宝石色（Ruby Red） */
    private static final int RUBY_COLOR = 0xE0115F;

    /** 物品染色：红宝石 + 五件工具（模型 layer0 的 tintindex 为 0） */
    @SubscribeEvent
    public static void onRegisterItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> tintIndex == 0 ? RUBY_COLOR : 0xFFFFFF,
                RubyCraft.RUBY.get(),
                RubyCraft.RUBY_SWORD.get(),
                RubyCraft.RUBY_PICKAXE.get(),
                RubyCraft.RUBY_AXE.get(),
                RubyCraft.RUBY_SHOVEL.get(),
                RubyCraft.RUBY_HOE.get());
    }

    /**
     * 方块染色：三个方块的自定义模型所有面都带 tintindex=0。
     * 方块物品的库存渲染会自动回落到方块颜色处理器，无需重复注册。
     */
    @SubscribeEvent
    public static void onRegisterBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, tintIndex) -> RUBY_COLOR,
                RubyCraft.RUBY_BLOCK.get(),
                RubyCraft.RUBY_ORE.get(),
                RubyCraft.DEEPSLATE_RUBY_ORE.get());
    }
}
