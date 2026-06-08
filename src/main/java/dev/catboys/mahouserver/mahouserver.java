package dev.catboys.mahouserver;

import org.slf4j.Logger;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.logging.LogUtils;

import dev.catboys.mahouserver.Utils.PlayerColor;
import dev.catboys.mahouserver.Chat.Chat;
import dev.catboys.mahouserver.TabList.TabList;
import dev.catboys.mahouserver.TabList.TabListPlayer;
import dev.catboys.mahouserver.Utils.ServerStats;
import net.minecraft.commands.CommandSourceStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;


@Mod(mahouserver.MODID)
public class mahouserver {
    public static final String MODID = "mahouserver";
    public static final Logger LOGGER = LogUtils.getLogger();

    public mahouserver(IEventBus modEventBus, ModContainer modContainer) {
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);
        NeoForge.EVENT_BUS.register(TabList.class);
        NeoForge.EVENT_BUS.register(TabListPlayer.class);
        NeoForge.EVENT_BUS.register(Chat.class);

        modContainer.registerConfig(ModConfig.Type.SERVER, Config.SPEC);
        PlayerColor.ATTATCHMENT_TYPES.register(modEventBus);
    }


    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
        ServerStats.server = event.getServer();
    }


    @SubscribeEvent
    public void registerCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        
        PlayerColor.RegisterCommand(dispatcher); 
    }
}
