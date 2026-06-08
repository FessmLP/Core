package de.faesm.commands;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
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
        if(!(sender instanceof Player player)) {
            sender.sendMessage("Du musst ein Spieler sein um diesen Command zu verwenden!");
            return true;
        }
        if(args.length == 0) {
            sender.sendMessage(Component.text("Bitte gib einen Spieler an!", NamedTextColor.GOLD));
            return true;
        }
        Player target = Bukkit.getPlayer(args[0]);
        if(null == target) {
            sender.sendMessage(Component.text("Der angegebene Spieler konnte nicht gefunden werden!", NamedTextColor.GOLD));
            return true;
        }
        if(target.getInventory().firstEmpty() == -1){
            sender.sendMessage(Component.text("Der angegebene Spieler hat keinen freien Slot im Inventar!", NamedTextColor.GOLD));
            return true;
        }
        ItemStack cursorItem = player.getInventory().getItemInMainHand();
        if(cursorItem.getType() == Material.AIR){
            sender.sendMessage(Component.text("Du musst ein Item in der Hand halten um es zu verschenken!", NamedTextColor.GOLD));
            return true;
        }
        //Gifter has Item in Hand and the receiving player has at least one empty inventory slot
        target.getInventory().addItem(cursorItem);
        player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
        return true;
    }
}
