package de.faesm.commands;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class Gift implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(sender instanceof Player player) {
            if(args.length > 0) {
                Player target = Bukkit.getPlayer(args[0]);
                ItemStack item = player.getInventory().getItemInMainHand();
                if(target != null) {
                    if(target.getInventory().firstEmpty() != -1 && item.getType() != Material.AIR) {
                        //Gifter has Item in Hand and the receiving player has at least one empty inventory slot
                        target.getInventory().addItem(item);
                        player.getInventory().setItemInMainHand(null);
                        player.sendMessage("§e[Server] §aDu hast §6" + target.getName() + "§a ein Geschenk gemacht");
                        target.sendMessage("§e[Server] §aDu hast von §6" + player.getName() + "§a ein Geschenk erhalten");
                    } else {
                        player.sendMessage("§e[Server] §6Du hast entweder kein Item in der Hand oder §c" + target.getName() + " §6hat keinen freien Platz im Inventar");
                    }
                }
            }
        }

        return false;
    }
}
