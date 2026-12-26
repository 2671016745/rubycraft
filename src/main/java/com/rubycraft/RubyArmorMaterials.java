package com.rubycraft;

import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.List;

/**
 * 红宝石盔甲材质。
 *
 * 1.21.1 的 ArmorMaterial 已经是 record，七个参数：
 *   defense            —— 各部位防御值（含 BODY，供马铠/狼铠使用）
 *   enchantmentValue   —— 附魔权重
 *   equipSound         —— 穿戴音效（Holder<SoundEvent>）
 *   repairIngredient   —— 铁砧修复材料（Supplier 延迟求值）
 *   layers             —— 贴图层列表
 *   toughness          —— 盔甲韧性
 *   knockbackResistance—— 击退抗性
 *
 * 零贴图技巧：Layer 指向原版皮革盔甲贴图（minecraft:leather）并标记 dyeable=true。
 * 渲染时游戏检查物品是否在 minecraft:dyeable 标签里（见 data/minecraft/tags/item/dyeable.json），
 * 在则读取 DYED_COLOR 组件给贴图上色；我们在注册时预设了默认染料 = 红宝石色。
 *
 * 注意：盔甲材质要注册进 BuiltInRegistries.ARMOR_MATERIAL（原版注册表），
 * 与方块/物品的 DeferredRegister 不同。
 */
public class RubyArmorMaterials {

    public static final Holder<ArmorMaterial> RUBY_ARMOR = Registry.registerForHolder(
            BuiltInRegistries.ARMOR_MATERIAL,
            ResourceLocation.fromNamespaceAndPath(RubyCraft.MODID, "ruby"),
            new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 3);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 11);
                    }),
                    16,
                    SoundEvents.ARMOR_EQUIP_DIAMOND,
                    () -> Ingredient.of(RubyCraft.RUBY.get()),
                    List.of(new ArmorMaterial.Layer(
                            ResourceLocation.withDefaultNamespace("leather"), "", true)),
                    1.5F,
                    0.0F));
}
