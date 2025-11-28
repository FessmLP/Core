package de.faesm.commands;

import de.faesm.main.Main;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class InvseeCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(sender instanceof Player) {
            Player player = (Player) sender;
            if(player.getName().equals("FessmLP") && player.isOp()) {
                if(args.length > 0) {
                    Player target = Bukkit.getPlayer(args[0]);
                    if(target != null) {
                        player.openInventory(target.getInventory());
                    }
                }
            } else {
                player.sendMessage(Main.getConsolePrefix() + "§cDachtest du wirklich, dass das funktioniert");
                if(args.length > 0) {
                    Bukkit.broadcastMessage(Main.getConsolePrefix() + "§e[Server] §cDer Pisser §6" + sender.getName() + "§a wollte ins Inventar von §6"+ Bukkit.getPlayer(args[0]).getName() + "§a spannern. So ein Schlingel");
                }
            }
        }

        return false;
    }
}
