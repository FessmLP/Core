package de.faesm.commands;

import de.faesm.main.Main;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class Nsa implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(sender instanceof Player) {
            Player player = (Player) sender;
            if(player.hasPermission("core.nsa")) {
                if(args.length == 0) {
                    player.sendMessage(Main.getConsolePrefix() + "§cBitte benutze /nsa Spieler");
                }
                else if(args.length == 1) {
                    Player target = Bukkit.getPlayer(args[0]);
                    if(target == null) {
                        player.sendMessage(Main.getConsolePrefix() + "§cDer Spieler  §6" + args[0] + "  §ist nicht online");
                        return false;
                    }
                    player.sendMessage("§6" + target.getName() + "§a ist auf Level §6" + getXp(target));
                    player.sendMessage("§aDie Koordinaten von §6" + target.getName() + "§a sind: " + getX(target) + " §a" + getY(target) + " §a" + getZ(target));
                    player.sendMessage("§aDie Dimension von §6" + target.getName() + "§a ist: " + getDimension(target));

                }
            } else {
                if(args.length > 0) {
                    Bukkit.broadcastMessage(Main.getConsolePrefix() + "§cDer Spieler §6" + player.getName() + "§c wollte §6" + args[0] + "§c hinterherspannern");
                } else {
                    player.sendMessage(Main.getConsolePrefix() + "§cDieser Befehl ist so nützlich wie die französische Armee");
                }
            }
        }
        return false;
    }


    private int getXp(Player target) {
        return target.getLevel();
    }

    private String getX(Player target) {
        return " §6" + String.valueOf(target.getLocation().getBlockX());
    }

    private String getY(Player target) {
        return " §6" + String.valueOf(target.getLocation().getBlockY());
    }

    private String getZ(Player target) {
        return " §6" + String.valueOf(target.getLocation().getBlockZ());
    }

    private String getDimension(Player target) {
        World.Environment env = target.getWorld().getEnvironment();
        if(env.equals(World.Environment.NORMAL)) {
            return "§6Overworld";
        } else if(env.equals(World.Environment.NETHER)) {
            return "§6Nether";
        }
        return "§6Ende";
    }
}
