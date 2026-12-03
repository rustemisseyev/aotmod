package com.dohtitans.mod.client;

import com.dohtitans.mod.ArmouredTitanEntity;
import com.dohtitans.mod.DohTitansMod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ArmouredTitanRenderer extends MobRenderer<ArmouredTitanEntity, ArmouredTitanModel> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(DohTitansMod.MODID, "textures/entity/armoured_txt_v6.png");

    public ArmouredTitanRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new ArmouredTitanModel(ctx.bakeLayer(ArmouredTitanModel.LAYER)), 3.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(ArmouredTitanEntity entity) {
        return TEXTURE;
    }
}
