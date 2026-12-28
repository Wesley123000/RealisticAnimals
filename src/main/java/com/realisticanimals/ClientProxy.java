package com.realisticanimals;

import com.realisticanimals.client.renderer.RenderRealisticCow;
import com.realisticanimals.entity.EntityRealisticCow;
import cpw.mods.fml.client.registry.RenderingRegistry;

public class ClientProxy extends CommonProxy {

    @Override
    public void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(
                EntityRealisticCow.class,
                new RenderRealisticCow()
        );
    }
}
