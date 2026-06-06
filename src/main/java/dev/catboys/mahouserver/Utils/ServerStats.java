package dev.catboys.mahouserver.Utils;

import net.minecraft.server.MinecraftServer;

public class ServerStats {
    public static MinecraftServer server;
    private static final Runtime runtime = Runtime.getRuntime();

    public static double MSPT() {
        return server.getAverageTickTimeNanos() / 1000000.0;
    }
    public static double TPS() {
        return Math.min(server.tickRateManager().tickrate(), MSPT() == 0 ? 20.0 : 1000.0 / MSPT());
    }

    // Values returned as MiB
    public static double MemoryUsed() {
        return (runtime.totalMemory() - runtime.freeMemory()) / 1048576.0;
    }
    public static double MemoryMax() {
        return runtime.maxMemory() / 1048576.0;
    }

    public static int PlayerCount() {
        return server.getPlayerCount();
    }
    public static int PlayerLimit() {
        return server.getPlayerList().getMaxPlayers();
    }
}
