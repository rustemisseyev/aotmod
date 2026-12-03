package com.dohtitans.mod;

import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DohTitansMod.MODID);

    // The original mod had no spawn egg; added for convenience.
    public static final RegistryObject<Item> ARMOURED_TITAN_EGG = ITEMS.register("armoured_titan_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ARMOURED_TITAN, 0x5A5A5A, 0xC0392B, new Item.Properties()));
}
