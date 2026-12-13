package com.abyssal.hadal.client;

import com.abyssal.hadal.AbyssalHadal;
import com.abyssal.hadal.config.AbyssalConfig;
import com.abyssal.hadal.mechanics.depth.DepthScale;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

import java.util.Locale;

@EventBusSubscriber(modid = AbyssalHadal.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class DepthHud {
    private static final ResourceLocation LAYER_ID =
            ResourceLocation.fromNamespaceAndPath(AbyssalHadal.MOD_ID, "depth_hud");
    private static final Locale PT_BR = Locale.of("pt", "BR");

    private static double shown = Double.NaN;
    private static long lastNanos = 0L;

    @SubscribeEvent
    public static void registerLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(LAYER_ID, DepthHud::render);
    }

    private static void render(GuiGraphics g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        Player p = mc.player;
        Level level = mc.level;
        if (p == null || level == null || mc.options.hideGui) return;
        if (!AbyssalConfig.CLIENT.showDepthHud.get() || !AbyssalConfig.COMMON.enableDepthSystem.get()) return;

        float partial = delta.getGameTimeDeltaPartialTick(true);
        double y = p.getPosition(partial).y;
        double target = DepthScale.metersAt(level.dimension(), y, AbyssalConfig.COMMON.overworldHandoffY.get());

        boolean visible = !Double.isNaN(target) && target > 0.0
                && (!AbyssalConfig.CLIENT.onlyShowInWater.get() || p.isInWater() || p.isUnderWater()
                || target >= DepthScale.HADAL_START_METERS);
        if (!visible) {
            shown = Double.NaN;
            return;
        }

        long now = System.nanoTime();
        double dt = lastNanos == 0L ? 0.016 : Mth.clamp((now - lastNanos) / 1.0e9, 0.0, 0.25);
        lastNanos = now;

        if (Double.isNaN(shown) || Math.abs(target - shown) > 3000.0) {
            shown = target;
        } else {
            double rate = AbyssalConfig.CLIENT.hudSmoothing.get();
            shown += (target - shown) * (1.0 - Math.exp(-dt * rate));
        }

        String text = String.format(PT_BR, "%,d m", Math.round(shown));
        Component label = Component.translatable("hud.abyssal_hadal.depth");
        int x = g.guiWidth() - 10;
        g.drawString(mc.font, label, x - mc.font.width(label), 8, 0xFF7FB8D8, true);
        g.drawString(mc.font, text, x - mc.font.width(text), 19, 0xFFE6F6FF, true);
    }

    private DepthHud() {}
}
