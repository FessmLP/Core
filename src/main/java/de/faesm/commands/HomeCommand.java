package de.faesm.commands;

import de.faesm.Core;
import de.faesm.utils.Text;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class HomeCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Text.withConsolePrefix("Du musst ein Spieler sein um diesen Command zu verwenden!"));
            return false;
        }
        if (null == player.getRespawnLocation()) {
            player.sendMessage(Text.withConsolePrefix("§cDu hast noch kein Bett gesetzt!"));
            return false;
        }
        player.teleport(player.getRespawnLocation());
        Bukkit.broadcast(Text.withConsolePrefix(player.getName() + " §6war zu faul nach Hause zu laufen"));
        Core.getPlugin().getConfigManager().addFaulheit(player.getName());
        return true;
    }
}
