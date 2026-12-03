package com.dohtitans.mod;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DohTitansMod.MODID);

    // base size 1 x 3, the entity scales it by 3 -> 3 x 9 blocks (see ArmouredTitanEntity.getDimensions)
    public static final RegistryObject<EntityType<ArmouredTitanEntity>> ARMOURED_TITAN = ENTITIES.register("armoured_titan",
            () -> EntityType.Builder.of(ArmouredTitanEntity::new, MobCategory.MONSTER)
                    .sized(1.0F, 3.0F).fireImmune().clientTrackingRange(64).updateInterval(3)
                    .build(new ResourceLocation(DohTitansMod.MODID, "armoured_titan").toString()));
}
