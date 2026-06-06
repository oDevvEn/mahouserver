package dev.catboys.mahouserver.TabList;

import dev.catboys.mahouserver.Config;
import dev.catboys.mahouserver.Utils.FancyFormat;
import dev.catboys.mahouserver.Utils.ServerStats;
import net.minecraft.network.protocol.game.ClientboundTabListPacket;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public class TabList {
    public static void updateTabList(ServerPlayer player) {
        player.connection.send(
            new ClientboundTabListPacket(
                FancyFormat.format(Config.TAB_HEADER.get()), 
                FancyFormat.format(Config.TAB_FOOTER.get())
        ));
    }


    @SubscribeEvent
    public static void onJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            updateTabList(player);
        }
    }


    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (event.getServer().getTickCount() % Config.TAB_UPDATE_RATE.get() != 0) return;
        
        for (ServerPlayer player : ServerStats.server.getPlayerList().getPlayers()) {
            updateTabList(player);
        }
    }
}
