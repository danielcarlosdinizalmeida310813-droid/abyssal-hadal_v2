package com.abyssal.hadal.mechanics.transition;

/** Estado puro (sem classes de cliente do MC) para poder ser tocado de qualquer lado. */
public final class ClientTransitionState {
    private static volatile long armedUntilMillis = 0L;

    public static void arm() {
        armedUntilMillis = System.currentTimeMillis() + 4000L;
    }

    public static boolean isArmed() {
        return System.currentTimeMillis() < armedUntilMillis;
    }

    private ClientTransitionState() {}
}
