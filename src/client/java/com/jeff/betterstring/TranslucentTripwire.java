package com.jeff.betterstring;

import net.fabricmc.fabric.api.client.renderer.v1.mesh.QuadEmitter;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.function.Predicate;

public class TranslucentTripwire implements BlockStateModel {

    private final BlockStateModel part;

    @Override
    public void emitQuads(QuadEmitter emitter, BlockAndTintGetter level, BlockPos pos, BlockState state, RandomSource random, Predicate<@Nullable Direction> cullTest) {

        emitter.pushTransform(quad -> {
            quad.chunkLayer(ChunkSectionLayer.TRANSLUCENT);
            int color = 0x40FFFFFF;
            quad.color(color, color, color, color);
            quad.emissive(true);

            return true;
        });

        this.part.emitQuads(emitter, level, pos, state, random, cullTest);

        emitter.popTransform();
    }
    public TranslucentTripwire(BlockStateModel part) {
        this.part = part;
    }

    @Override
    public void collectParts(RandomSource random, List<BlockStateModelPart> output) {
        part.collectParts(random, output);
    }

    @Override
    public Material.Baked particleMaterial() {
        return part.particleMaterial();
    }

    @Override
    public @BakedQuad.MaterialFlags int materialFlags() {
        return part.materialFlags();
    }
}
