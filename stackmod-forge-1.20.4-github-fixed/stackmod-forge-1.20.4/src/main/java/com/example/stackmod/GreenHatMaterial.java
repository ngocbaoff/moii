package com.example.stackmod;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public class GreenHatMaterial implements ArmorMaterial {
    public static final GreenHatMaterial INSTANCE = new GreenHatMaterial();

    // Độ bền 0 => item không có thanh độ bền => không bao giờ hỏng.
    @Override public int getDurabilityForType(ArmorItem.Type type) { return 0; }
    @Override public int getDefenseForType(ArmorItem.Type type) { return type == ArmorItem.Type.HELMET ? 2 : 0; }
    @Override public int getEnchantmentValue() { return 15; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_LEATHER; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
    // "leather" => dùng texture giáp da của vanilla, được nhuộm xanh lá bằng code.
    @Override public String getName() { return "leather"; }
    @Override public float getToughness() { return 0.0F; }
    @Override public float getKnockbackResistance() { return 0.0F; }
}
