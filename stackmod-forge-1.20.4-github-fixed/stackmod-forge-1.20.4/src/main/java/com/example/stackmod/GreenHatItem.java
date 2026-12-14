package com.example.stackmod;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.ItemStack;

public class GreenHatItem extends ArmorItem implements DyeableLeatherItem {
    public static final int GREEN = 0x2ECC40;

    public GreenHatItem(Properties properties) {
        super(GreenHatMaterial.INSTANCE, ArmorItem.Type.HELMET, properties);
    }

    @Override
    public int getColor(ItemStack stack) {
        return GREEN; // luôn xanh lá
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return false; // vô hạn độ bền
    }
}
