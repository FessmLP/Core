package de.faesm.commands;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class GiftCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(sender instanceof Player) {
            Player player = (Player) sender;
            if(args.length > 0) {
                Player target = Bukkit.getPlayer(args[0]);
                if(target != null) {
                    if(target.getInventory().firstEmpty() >= 0 && player.getItemOnCursor().getType() != Material.AIR) {
                        //Gifter has Item in Hand and the receiving player has at least one empty inventory slot
                        ItemStack stack = player.getItemOnCursor();
                        ItemStack empty = new ItemStack(Material.AIR);
                        target.getInventory().addItem(stack);
                        player.setItemOnCursor(empty);
                    }
                }
            }
        }

        return false;
    }
}
