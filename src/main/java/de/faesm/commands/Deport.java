package de.faesm.commands;

import de.faesm.Core;
import de.faesm.utils.Text;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public class Deport implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(sender instanceof Player) {
            Player player = (Player) sender;
            if(player.getItemInHand() == null || player.getItemInHand().getType() == Material.AIR) {
               ItemStack stack = getRelocator();
                player.setItemInHand(stack);
            } else {
                player.sendMessage(Text.withConsolePrefix("§cDieser Befehl funktioniert nur, wenn du kein Item in der Hand hast"));
            }
        }
        return false;
    }

    public static ItemStack getRelocator() {
        ItemStack stack = new ItemStack(Material.WOODEN_HOE);
        ItemMeta meta = stack.getItemMeta();
        meta.setUnbreakable(true);
        meta.setDisplayName("§cTrain");
        meta.setLore(List.of("Nutz dieses Item, um ein Mob in sein Spawnei zu verwandeln"));
        stack.setItemMeta(meta);
        return stack;
    }
}
