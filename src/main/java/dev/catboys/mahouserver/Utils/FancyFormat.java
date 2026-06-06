package dev.catboys.mahouserver.Utils;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import net.minecraft.network.chat.Component; 

public class FancyFormat {
    private static final Pattern customPattern = Pattern.compile("(?<!\\\\)&\\{(\\w+)}");

    // please someone tell me there is a better way than this
    public static Component format(String input) {
        Map<String, String> customFormats = Map.of(
            "tps", String.format("%.1f", ServerStats.TPS()),
            "mspt", String.format("%.1f", ServerStats.MSPT()),

            "memoryusedm", String.format("%.0f", ServerStats.MemoryUsed()),
            "memoryusedg", String.format("%.1f", ServerStats.MemoryUsed() / 1024.0),
            "memorymaxm", String.format("%.0f", ServerStats.MemoryMax()),
            "memorymaxg", String.format("%.1f", ServerStats.MemoryMax() / 1024.0),

            "players", String.format("%d", ServerStats.PlayerCount()),
            "maxplayers", String.format("%d", ServerStats.PlayerLimit())
        );
        Matcher customMatcher = customPattern.matcher(input);
        StringBuffer stringBuffer = new StringBuffer();

        while (customMatcher.find()) {
            customMatcher.appendReplacement(
                stringBuffer,
                customFormats.getOrDefault(customMatcher.group(1).toLowerCase(), customMatcher.group(0))
            );
        }
        customMatcher.appendTail(stringBuffer);

        input = stringBuffer.toString();
        return Component.literal(input
            .replaceAll("(?<!\\\\)&([0-9a-fk-orA-FK-OR])", "§$1")  // &a -> §a
            .replaceAll("\\\\(&\\{?)", "$1")                       // \&behhh -> &behhh                            
            .replaceAll("(?<!\\\\)\\\\n", "\n")                    // \\n -> \n
        ); 
    }
}
