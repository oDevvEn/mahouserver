package dev.catboys.mahouserver.TabList;

import dev.catboys.mahouserver.Utils.PlayerColor;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public class TabListPlayer {
    @SubscribeEvent
    public static void onTabName(PlayerEvent.TabListNameFormat event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            event.setDisplayName(PlayerColor.GetPlayerName(player));
        }
    }
}
