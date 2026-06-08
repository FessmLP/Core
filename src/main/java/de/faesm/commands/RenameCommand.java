package de.faesm.commands;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

public class RenameCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Du musst ein Spieler sein um diesen Command zu verwenden!");
            return false;
        }
        ItemStack itemInHand = player.getInventory().getItemInMainHand();
        if (itemInHand.getType().equals(Material.AIR)) {
            player.sendMessage(Component.text("Du musst ein Item in der Hand halten, um es umbenennen zu können!", NamedTextColor.GOLD));
            return true;
        }
        if (0 == args.length) {
            player.sendMessage(Component.text("Du musst einen Namen angeben!", NamedTextColor.GOLD));
            return false;
        }
        ItemMeta meta = itemInHand.getItemMeta();
        String name = String.join(" ", args);
        meta.displayName(Component.text(name.replace("&", "§")));
        itemInHand.setItemMeta(meta);
        player.getInventory().setItemInMainHand(itemInHand);
        return true;
    }
}
