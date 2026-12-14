package com.example.stackmod;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, StackMod.MODID);

    public static final RegistryObject<Item> GREEN_HAT = ITEMS.register("green_hat",
            () -> new GreenHatItem(new Item.Properties().rarity(Rarity.EPIC).fireResistant()));

    private ModItems() {}
}
