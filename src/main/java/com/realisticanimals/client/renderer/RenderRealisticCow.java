package com.realisticanimals.client.renderer;

import com.realisticanimals.RealisticAnimalsMod;
import com.realisticanimals.client.model.ModelRealisticCow;
import com.realisticanimals.entity.EntityRealisticCow;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderRealisticCow extends RenderLiving {

    private static final ResourceLocation TEXTURE = new ResourceLocation(
            RealisticAnimalsMod.MODID,
            "textures/entity/realistic_cow.png"
    );

    public RenderRealisticCow() {
        super(new ModelRealisticCow(), 0.6F);
    }

    @Override
    protected void preRenderCallback(EntityLivingBase entity, float partialTickTime) {
        float scale = 1.0F;
        if (entity.isChild()) {
            scale = 0.55F;
        }
        GL11.glScalef(scale, scale, scale);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return TEXTURE;
    }

    public ResourceLocation getTexture(EntityRealisticCow cow) {
        return TEXTURE;
    }
}
