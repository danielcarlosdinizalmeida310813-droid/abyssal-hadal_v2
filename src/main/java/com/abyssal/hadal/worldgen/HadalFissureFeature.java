package com.abyssal.hadal.worldgen;

import com.abyssal.hadal.blocks.ModBlocks;
import com.abyssal.hadal.config.AbyssalConfig;
import com.abyssal.hadal.mechanics.depth.DepthScale;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.material.FluidState;

/**
 * Fenda vertical no fundo do oceano profundo. Desce do leito marinho ate (handoffY - 3).
 * O chao do poco ("sump") e de Basalto Hadal em (handoffY - 4): esse bloco e o MARCADOR
 * que a logica de transicao usa para saber que o jogador esta numa fenda de verdade.
 */
public class HadalFissureFeature extends Feature<NoneFeatureConfiguration> {
    private static final int TOP_RADIUS = 12;
    private static final int BOTTOM_RADIUS = 7;
    private static final int FLOOR_RADIUS = 9;

    public HadalFissureFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    /** Y do bloco marcador (chao do poco). */
    public static int markerY(int handoffY) {
        return handoffY - 4;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource rand = ctx.random();
        BlockPos origin = ctx.origin();
        int cx = origin.getX();
        int cz = origin.getZ();

        int floorY = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, cx, cz);
        if (floorY > DepthScale.SEA_LEVEL_Y - 18) return false; // so oceano fundo
        if (!level.getBiome(new BlockPos(cx, floorY, cz)).is(BiomeTags.IS_DEEP_OCEAN)) return false;

        int handoff = AbyssalConfig.COMMON.overworldHandoffY.get();
        int bottomY = handoff - 3;
        int marker = markerY(handoff);
        if (floorY - bottomY < 20) return false;

        double phase = rand.nextDouble() * Math.PI * 2.0;
        int originChunkX = cx >> 4;
        int originChunkZ = cz >> 4;
        BlockState water = Blocks.WATER.defaultBlockState();
        BlockState wall = ModBlocks.ABYSSAL_BASALT.get().defaultBlockState();
        BlockState sump = ModBlocks.HADAL_BASALT.get().defaultBlockState();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        // chao do poco (marcador): disco de Basalto Hadal em 2 camadas
        for (int dx = -FLOOR_RADIUS; dx <= FLOOR_RADIUS; dx++) {
            for (int dz = -FLOOR_RADIUS; dz <= FLOOR_RADIUS; dz++) {
                if (dx * dx + dz * dz > FLOOR_RADIUS * FLOOR_RADIUS) continue;
                int x = cx + dx;
                int z = cz + dz;
                if (!inRegion(originChunkX, originChunkZ, x, z)) continue;
                level.setBlock(pos.set(x, marker, z), sump, 2);
                level.setBlock(pos.set(x, marker - 1, z), sump, 2);
            }
        }

        // poco afunilado
        for (int y = bottomY; y <= floorY + 1; y++) {
            double t = (double) (y - bottomY) / (double) (floorY - bottomY);
            double r = BOTTOM_RADIUS + t * (TOP_RADIUS - BOTTOM_RADIUS) + Math.sin(y * 0.31 + phase) * 1.2;
            int ri = (int) Math.ceil(r) + 2;
            for (int dx = -ri; dx <= ri; dx++) {
                for (int dz = -ri; dz <= ri; dz++) {
                    double d2 = dx * dx + dz * dz;
                    int x = cx + dx;
                    int z = cz + dz;
                    if (!inRegion(originChunkX, originChunkZ, x, z)) continue;
                    pos.set(x, y, z);
                    if (d2 <= r * r) {
                        level.setBlock(pos, water, 2);
                    } else if (y < floorY && d2 <= (r + 2) * (r + 2)) {
                        BlockState st = level.getBlockState(pos);
                        FluidState fs = st.getFluidState();
                        boolean lava = fs.is(FluidTags.LAVA);
                        if (lava || (fs.isEmpty() && !st.isAir() && !st.is(Blocks.BEDROCK))) {
                            level.setBlock(pos, wall, 2);
                        }
                    }
                }
            }
        }
        return true;
    }

    private static boolean inRegion(int originChunkX, int originChunkZ, int x, int z) {
        return Math.abs((x >> 4) - originChunkX) <= 1 && Math.abs((z >> 4) - originChunkZ) <= 1;
    }
}
