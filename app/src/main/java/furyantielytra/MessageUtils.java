package furyantielytra;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public final class MessageUtils {

    private MessageUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Translates a string message into a formatted Adventure Component.
     * Supports both modern MiniMessage tags (if the text contains '<' and '>') and 
     * classic legacy ampersand color codes.
     *
     * @param input The raw input string.
     * @return The formatted Component.
     */
    public static Component format(String input) {
        if (input == null || input.isEmpty()) {
            return Component.empty();
        }
        
        // If the string contains tags that look like MiniMessage, deserialize it using MiniMessage.
        // Otherwise, fallback to translating legacy & color codes.
        if (input.contains("<") && input.contains(">")) {
            return MiniMessage.miniMessage().deserialize(input);
        } else {
            return LegacyComponentSerializer.legacyAmpersand().deserialize(input);
        }
    }
}
