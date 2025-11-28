package de.faesm.commands;

import de.faesm.main.Main;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class Home implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(sender instanceof Player) {
            Player player = (Player) sender;
            if(player.getBedSpawnLocation() != null) {
                player.teleport(player.getBedSpawnLocation());
                Bukkit.broadcastMessage(Main.getConsolePrefix() + player.getName() + " §6war zu faul nach Hause zu laufen");
                Main.getPlugin().getConfigManager().addFaulheit(player.getName());
            }
        }

        return false;
    }
}
