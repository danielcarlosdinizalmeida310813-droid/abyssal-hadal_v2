package com.abyssal.hadal.create_integration;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.ModList;
import org.slf4j.Logger;

/**
 * Create Deep Seas (mod id "create_submarine") e fechado e nao publica API.
 * Por isso a Fase 1-2 so DETECTA o mod. Nenhuma classe dele e referenciada.
 */
public final class DeepSeasCompat {
    public static final String DEEP_SEAS_ID = "create_submarine";
    private static final Logger LOGGER = LogUtils.getLogger();
    private static boolean loaded;

    public static void init() {
        loaded = ModList.get().isLoaded(DEEP_SEAS_ID);
        if (loaded) {
            LOGGER.info("[Abyssal] Create Deep Seas detectado. Modo de compatibilidade (sem API) ativo.");
        }
    }

    public static boolean isLoaded() {
        return loaded;
    }

    private DeepSeasCompat() {}
}
