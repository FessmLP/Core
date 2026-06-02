package de.faesm.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;

public final class Text {
    private Text() {}

    public static TextComponent withConsolePrefix(String message) {
        return Component.text("Welt", NamedTextColor.GREEN)
            .append(Component.text(" >> ", NamedTextColor.GOLD))
            .append(Component.text(message, NamedTextColor.WHITE));
    }

}
