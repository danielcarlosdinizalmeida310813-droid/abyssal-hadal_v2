package com.abyssal.hadal.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public final class AbyssalConfig {
    public static final ModConfigSpec COMMON_SPEC;
    public static final Common COMMON;
    public static final ModConfigSpec CLIENT_SPEC;
    public static final Client CLIENT;

    static {
        Pair<Common, ModConfigSpec> c = new ModConfigSpec.Builder().configure(Common::new);
        COMMON = c.getLeft();
        COMMON_SPEC = c.getRight();
        Pair<Client, ModConfigSpec> cl = new ModConfigSpec.Builder().configure(Client::new);
        CLIENT = cl.getLeft();
        CLIENT_SPEC = cl.getRight();
    }

    public static final class Common {
        public final ModConfigSpec.BooleanValue enableDepthSystem;
        public final ModConfigSpec.BooleanValue enableHadalTransition;
        public final ModConfigSpec.IntValue overworldHandoffY;
        // Reservados para a Fase 3 (ainda sem efeito):
        public final ModConfigSpec.BooleanValue enableHypothermia;
        public final ModConfigSpec.BooleanValue enablePressure;
        public final ModConfigSpec.BooleanValue enableMarineSnow;

        Common(ModConfigSpec.Builder b) {
            b.push("depth");
            enableDepthSystem = b.comment("Liga o sistema de profundidade em metros (HUD).")
                    .define("enableDepthSystem", true);
            enableHadalTransition = b.comment("Liga a transicao continua Overworld <-> Hadal Trench pelas fendas.")
                    .define("enableHadalTransition", true);
            overworldHandoffY = b.comment("Y do Overworld onde a fenda entrega o jogador a Fossa Hadal (6.000 m).",
                            "NAO mude depois de criar o mundo: fendas ja geradas usam o valor antigo.")
                    .defineInRange("overworldHandoffY", -56, -58, -20);
            b.pop();
            b.push("reserved_phase3");
            enableHypothermia = b.define("enableHypothermia", true);
            enablePressure = b.define("enablePressure", true);
            enableMarineSnow = b.define("enableMarineSnow", true);
            b.pop();
        }
    }

    public static final class Client {
        public final ModConfigSpec.BooleanValue showDepthHud;
        public final ModConfigSpec.BooleanValue onlyShowInWater;
        public final ModConfigSpec.DoubleValue hudSmoothing;
        public final ModConfigSpec.BooleanValue suppressLoadingScreen;
        // Reservados para a Fase 3:
        public final ModConfigSpec.BooleanValue marineSnowParticles;
        public final ModConfigSpec.BooleanValue planktonGlow;

        Client(ModConfigSpec.Builder b) {
            b.push("hud");
            showDepthHud = b.define("showDepthHud", true);
            onlyShowInWater = b.comment("Se true, no Overworld o HUD so aparece dentro da agua.")
                    .define("onlyShowInWater", true);
            hudSmoothing = b.comment("Velocidade da suavizacao do contador (maior = mais rapido).")
                    .defineInRange("hudSmoothing", 10.0, 1.0, 60.0);
            b.pop();
            b.push("transition");
            suppressLoadingScreen = b.comment("Esconde a tela de carregamento nas transicoes das fendas.")
                    .define("suppressLoadingScreen", true);
            b.pop();
            b.push("reserved_phase3");
            marineSnowParticles = b.define("marineSnowParticles", true);
            planktonGlow = b.define("planktonGlow", true);
            b.pop();
        }
    }

    private AbyssalConfig() {}
}
