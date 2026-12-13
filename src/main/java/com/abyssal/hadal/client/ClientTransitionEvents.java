package com.abyssal.hadal.client;

import com.abyssal.hadal.AbyssalHadal;
import com.abyssal.hadal.config.AbyssalConfig;
import com.abyssal.hadal.mechanics.transition.ClientTransitionState;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

/** Cancela a tela "Loading terrain" apenas durante transicoes das fendas. */
@EventBusSubscriber(modid = AbyssalHadal.MOD_ID, value = Dist.CLIENT)
public final class ClientTransitionEvents {
    @SubscribeEvent
    public static void onScreenOpening(ScreenEvent.Opening event) {
        if (!AbyssalConfig.CLIENT.suppressLoadingScreen.get()) return;
        if (!ClientTransitionState.isArmed()) return;
        if (event.getNewScreen() instanceof ReceivingLevelScreen) {
            event.setCanceled(true);
        }
    }

    private ClientTransitionEvents() {}
}
