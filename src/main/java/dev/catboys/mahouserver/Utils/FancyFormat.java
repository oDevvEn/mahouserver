package dev.catboys.mahouserver.Utils;

import net.minecraft.network.chat.Component; 

public class FancyFormat {
    // please someone tell me there is a better way than this
    public static Component format(String input) {
        return Component.literal(input
                .replaceAll("(?<!\\\\)&([0-9a-fk-orA-FK-OR])", "§$1")                        // &a -> §a
                .replaceAll("\\\\&([0-9a-fk-orA-FK-OR])", "&$1")                             // \&a -> &a
                .replaceAll("(?<!\\\\)&\\{tps}", String.format("%.1f", TickStats.TPS()))     // &{tps} -> [TPS VALUE]
                .replaceAll("\\\\&\\{tps}", "&{tps}")                                        // \&{tps} -> &{tps}
                .replaceAll("(?<!\\\\)&\\{mspt}", String.format("%.1f", TickStats.MSPT()))   // &{mspt} -> [MSPT VALUE]
                .replaceAll("\\\\&\\{mspt}", "&{mspt}")                                      // \&{mspt} -> &{mspt}
                .replaceAll("(?<!\\\\)\\\\n", "\n")                                          // \\n -> \n
        ); 
    }
}
