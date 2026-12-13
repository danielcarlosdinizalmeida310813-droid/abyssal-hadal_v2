package com.abyssal.hadal.mechanics.depth;

import com.abyssal.hadal.worldgen.ModDimensions;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;

/**
 * Converte Y em metros. Contínuo em toda a descida (sem saltos):
 *  - Overworld: 0..60 m a 1 bloco = 1 m; depois comprime linearmente ate a fenda (handoffY) = 6.000 m.
 *  - Hadal Trench: Y=2000 = 6.000 m ... Y=0 = 11.000 m (2,5 m por bloco).
 */
public final class DepthScale {
    public static final int SEA_LEVEL_Y = 63;
    public static final double LINEAR_METERS = 60.0;
    public static final double HADAL_START_METERS = 6000.0;
    public static final double HADAL_END_METERS = 11000.0;
    public static final int HADAL_TOP_Y = 2000;
    public static final int HADAL_BOTTOM_Y = 0;

    public static double overworldMeters(double y, int handoffY) {
        double d = SEA_LEVEL_Y - y;
        if (d <= 0) return 0;
        if (d <= LINEAR_METERS) return d;
        double dHandoff = SEA_LEVEL_Y - handoffY;
        double slope = (HADAL_START_METERS - LINEAR_METERS) / (dHandoff - LINEAR_METERS);
        return LINEAR_METERS + (d - LINEAR_METERS) * slope;
    }

    public static double hadalMeters(double y) {
        double t = (HADAL_TOP_Y - y) / (double) (HADAL_TOP_Y - HADAL_BOTTOM_Y);
        t = Mth.clamp(t, 0.0, 1.0);
        return HADAL_START_METERS + t * (HADAL_END_METERS - HADAL_START_METERS);
    }

    /** NaN = dimensao sem escala de profundidade (HUD escondido). */
    public static double metersAt(ResourceKey<Level> dim, double y, int handoffY) {
        if (dim.equals(ModDimensions.HADAL_TRENCH)) return hadalMeters(y);
        if (dim.equals(Level.OVERWORLD)) return overworldMeters(y, handoffY);
        return Double.NaN;
    }

    private DepthScale() {}
}
