package dev.catboys.mahouserver.Utils;

import dev.catboys.mahouserver.mahouserver;

public class TickStats {
    public static double MSPT() {
        return mahouserver.server.getAverageTickTimeNanos() / 1000000.0;
    }

    public static double TPS() {
        return Math.min(mahouserver.server.tickRateManager().tickrate(), MSPT() == 0 ? 20.0 : 1000.0 / MSPT());
    }
}
