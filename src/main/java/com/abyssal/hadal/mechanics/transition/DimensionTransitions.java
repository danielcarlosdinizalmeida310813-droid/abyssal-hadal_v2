package com.abyssal.hadal.mechanics.transition;

import com.abyssal.hadal.AbyssalHadal;
import com.abyssal.hadal.blocks.ModBlocks;
import com.abyssal.hadal.config.AbyssalConfig;
import com.abyssal.hadal.mechanics.depth.DepthScale;
import com.abyssal.hadal.worldgen.HadalFissureFeature;
import com.abyssal.hadal.worldgen.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.TicketType;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * Transicao invisivel Overworld <-> Hadal Trench pela fenda.
 * Server-side, so avalia 1x a cada 4 ticks e so quando o jogador esta perto do limiar.
 * Pre-aquece (ticket de chunk) o destino antes de cruzar, para o "vazio" durar o minimo.
 */
@EventBusSubscriber(modid = AbyssalHadal.MOD_ID)
public final class DimensionTransitions {
    private static final int WARM_RANGE = 24;
    private static final int COOLDOWN_TICKS = 40;
    private static final String KEY_X = "abyssal_hadal_entry_x";
    private static final String KEY_Z = "abyssal_hadal_entry_z";
    private static final String KEY_LAST = "abyssal_hadal_last_transition";
    private static final int RETURN_MAX_OFFSET = 4;

    private static final TicketType<Integer> WARM =
            TicketType.create("abyssal_hadal_warm", Integer::compareTo, 100);

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if ((player.tickCount & 3) != 0) return;
        if (!AbyssalConfig.COMMON.enableHadalTransition.get()) return;
        if (player.isSpectator() || player.isPassenger()) return;

        ServerLevel level = player.serverLevel();
        int handoff = AbyssalConfig.COMMON.overworldHandoffY.get();
        if (level.dimension().equals(Level.OVERWORLD)) {
            tickOverworld(player, level, handoff);
        } else if (level.dimension().equals(ModDimensions.HADAL_TRENCH)) {
            tickHadal(player, level, handoff);
        }
    }

    private static void tickOverworld(ServerPlayer player, ServerLevel level, int handoff) {
        double y = player.getY();
        if (y > handoff + WARM_RANGE) return;

        BlockPos feet = player.blockPosition();
        BlockPos marker = new BlockPos(feet.getX(), HadalFissureFeature.markerY(handoff), feet.getZ());
        if (!level.hasChunkAt(marker)) return;
        if (!level.getBlockState(marker).is(ModBlocks.HADAL_BASALT.get())) return; // nao e uma fenda

        ServerLevel hadal = level.getServer().getLevel(ModDimensions.HADAL_TRENCH);
        if (hadal == null) return;

        warm(hadal, player.getX(), player.getZ(), player);

        if (y >= handoff || !cooledDown(player)) return;

        double excess = handoff - y;
        double targetY = Mth.clamp(DepthScale.HADAL_TOP_Y - excess, 1900.0, DepthScale.HADAL_TOP_Y - 0.01);
        CompoundTag data = player.getPersistentData();
        data.putInt(KEY_X, feet.getX());
        data.putInt(KEY_Z, feet.getZ());
        transition(player, hadal, new Vec3(player.getX(), targetY, player.getZ()));
    }

    private static void tickHadal(ServerPlayer player, ServerLevel level, int handoff) {
        double y = player.getY();
        if (y < DepthScale.HADAL_TOP_Y - WARM_RANGE) return;

        ServerLevel overworld = level.getServer().overworld();
        CompoundTag data = player.getPersistentData();
        boolean hasEntry = data.contains(KEY_X) && data.contains(KEY_Z);

        double destX;
        double destZ;
        double destY;
        if (hasEntry) {
            double ex = data.getInt(KEY_X) + 0.5;
            double ez = data.getInt(KEY_Z) + 0.5;
            destX = ex + Mth.clamp(player.getX() - ex, -RETURN_MAX_OFFSET, RETURN_MAX_OFFSET);
            destZ = ez + Mth.clamp(player.getZ() - ez, -RETURN_MAX_OFFSET, RETURN_MAX_OFFSET);
            destY = handoff + Math.max(0.05, y - DepthScale.HADAL_TOP_Y);
        } else {
            BlockPos spawn = overworld.getSharedSpawnPos();
            destX = spawn.getX() + 0.5;
            destZ = spawn.getZ() + 0.5;
            destY = spawn.getY();
        }

        warm(overworld, destX, destZ, player);

        if (y <= DepthScale.HADAL_TOP_Y || !cooledDown(player)) return;
        transition(player, overworld, new Vec3(destX, destY, destZ));
    }

    private static void warm(ServerLevel dest, double x, double z, ServerPlayer player) {
        if (player.tickCount % 20 != 0) return;
        ChunkPos cp = new ChunkPos(BlockPos.containing(x, 0, z));
        dest.getChunkSource().addRegionTicket(WARM, cp, 1, player.getId());
    }

    private static boolean cooledDown(ServerPlayer player) {
        CompoundTag data = player.getPersistentData();
        int last = data.getInt(KEY_LAST);
        return !data.contains(KEY_LAST) || player.tickCount - last > COOLDOWN_TICKS || player.tickCount < last;
    }

    private static void transition(ServerPlayer player, ServerLevel dest, Vec3 pos) {
        player.getPersistentData().putInt(KEY_LAST, player.tickCount);
        PacketDistributor.sendToPlayer(player, SeamlessTransitionPayload.INSTANCE);
        DimensionTransition t = new DimensionTransition(dest, pos, player.getDeltaMovement(),
                player.getYRot(), player.getXRot(), DimensionTransition.DO_NOTHING);
        player.changeDimension(t);
    }

    private DimensionTransitions() {}
}
