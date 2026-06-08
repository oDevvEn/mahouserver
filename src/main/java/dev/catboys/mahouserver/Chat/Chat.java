package dev.catboys.mahouserver.Chat;

import dev.catboys.mahouserver.Utils.FancyFormat;
import dev.catboys.mahouserver.Utils.PlayerColor;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public class Chat {
    @SubscribeEvent
    public static void onNameFormat(PlayerEvent.NameFormat event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            event.setDisplayname(PlayerColor.GetPlayerName(player));
        }
    }

    @SubscribeEvent
    public static void onChat(ServerChatEvent event) {
        event.setMessage(FancyFormat.format(event.getRawText()));
    }
}
