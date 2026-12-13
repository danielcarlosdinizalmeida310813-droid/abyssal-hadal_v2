package com.abyssal.hadal.mechanics.transition;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class ModNetwork {
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1").optional();
        registrar.playToClient(SeamlessTransitionPayload.TYPE, SeamlessTransitionPayload.CODEC,
                (payload, ctx) -> ctx.enqueueWork(ClientTransitionState::arm));
    }

    private ModNetwork() {}
}
