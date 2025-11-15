package net.ueccheeemob;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.ueccheeemob.entity.ModEntities;
import net.ueccheeemob.entity.client.TigerRenderer;

public class EntitymodClient implements ClientModInitializer {
    @Override
    public void onInitializeClient(){
        EntityRendererRegistry.register(ModEntities.TIGER, TigerRenderer::new);
    }
}
