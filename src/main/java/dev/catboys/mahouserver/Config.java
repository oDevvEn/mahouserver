package dev.catboys.mahouserver;

import net.neoforged.neoforge.common.ModConfigSpec;


public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<String> TAB_HEADER = BUILDER
        .comment("Content to put above tab player list")
        .define("tabHeader", "");
    public static final ModConfigSpec.ConfigValue<String> TAB_FOOTER = BUILDER
        .comment("Content to put below tab player list")
        .define("tabFooter", "");
    public static final ModConfigSpec.IntValue TAB_UPDATE_RATE = BUILDER
        .comment("Every how many ticks (20 per second btw) to update the content")
        .defineInRange("tabUpdateRate", 20, 1, Integer.MAX_VALUE);

    static final ModConfigSpec SPEC = BUILDER.build();
}
