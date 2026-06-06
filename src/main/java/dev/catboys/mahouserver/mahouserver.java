package dev.catboys.mahouserver;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

import dev.catboys.mahouserver.TabList.TabList;
import net.minecraft.server.MinecraftServer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;


@Mod(mahouserver.MODID)
public class mahouserver {
    public static final String MODID = "mahouserver";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static MinecraftServer server;
   

    public mahouserver(IEventBus modEventBus, ModContainer modContainer) {
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);
        NeoForge.EVENT_BUS.register(TabList.class);

        modContainer.registerConfig(ModConfig.Type.SERVER, Config.SPEC);
    }


    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
        server = event.getServer();
    }
}
