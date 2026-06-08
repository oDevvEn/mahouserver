package dev.catboys.mahouserver.Utils;

import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.serialization.Codec;

import dev.catboys.mahouserver.mahouserver;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class PlayerColor {
    public static final DeferredRegister<AttachmentType<?>> ATTATCHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, mahouserver.MODID);
    public static final Supplier<AttachmentType<String>> HEX_COLOR = ATTATCHMENT_TYPES.register(
        "hex_color", () -> AttachmentType.builder(() -> "ff0000").serialize(Codec.STRING).copyOnDeath().build()
    );



    public static void RegisterCommand(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("playercolor")
                .then(Commands.argument("RGB hex code", StringArgumentType.word())
                    .executes(PlayerColor::SetColorCommand)
                )
        );
    }

    private static final Pattern hexPattern = Pattern.compile("^#?([0-9a-fA-F]{6})$");
    private static int SetColorCommand(CommandContext<CommandSourceStack> context) {
        String argument = StringArgumentType.getString(context, "RGB hex code");
        String hex;

        if (!(context.getSource().getEntity() instanceof ServerPlayer player)) {
            context.getSource().sendFailure(Component.literal("Command can only be executed by in game player!"));
            return 0;
        }

        Matcher matcher = hexPattern.matcher(argument);
        if (!matcher.find()) {
            context.getSource().sendFailure(Component.literal("Invalid RGB hex code entered!"));
            return 0;
        }

        hex = matcher.group(1);
        player.setData(PlayerColor.HEX_COLOR, hex);
        player.refreshTabListName();
        player.refreshDisplayName();
        context.getSource().sendSuccess(() -> Component.literal("Successfully set color to #" + hex), true);
        
        return 1;
    }


    public static Component GetPlayerName(ServerPlayer player) {
        return player.getName().copy().withStyle(style -> style.withColor(Integer.parseInt(player.getData(PlayerColor.HEX_COLOR), 16)));
    }
}
