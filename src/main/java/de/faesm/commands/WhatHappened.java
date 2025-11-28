package de.faesm.commands;

import de.faesm.main.Main;
import org.bukkit.Location;
import org.bukkit.Statistic;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class WhatHappened implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(sender instanceof Player) {
            Player player = (Player) sender;
            if(player.getStatistic(Statistic.DEATHS) > 0 && player.getStatistic(Statistic.PLAY_ONE_MINUTE) < 216000 && player.getLastDeathLocation() != null) {
                player.teleport(player.getLastDeathLocation());
            } else {
                player.sendMessage(Main.getConsolePrefix() + "§cDu hast bereits zu viel Spielzeit, um diesen Command auszuführen oder bist noch nicht gestorben");
            }
        }

        return false;
    }
}
