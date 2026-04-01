package com.jeff.betterstring;

import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.renderer.v1.Renderer;
import net.fabricmc.fabric.api.client.renderer.v1.mesh.MutableMesh;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.Blocks;

public class BetterStringClient implements ClientModInitializer {

    @Override
	public void onInitializeClient() {

        ModelLoadingPlugin.register((context) -> {
            context.modifyBlockModelAfterBake().register((phase, listener) -> {
                if (listener.state().is(Blocks.TRIPWIRE)) {
                    return new TranslucentTripwire(phase);
                }
                return phase;
            });
        });
        BlockRenderLayerMap.putBlock(Blocks.TRIPWIRE, ChunkSectionLayer.TRANSLUCENT);

    }
}