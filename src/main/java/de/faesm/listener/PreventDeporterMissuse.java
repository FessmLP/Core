package de.faesm.listener;

import de.faesm.commands.Deport;
import de.faesm.Core;
import de.faesm.utils.Text;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class PreventDeporterMissuse implements Listener {
    @EventHandler
    public void onWoodenHoeUse(PlayerInteractEvent event) {
        if(event.getAction().equals(Action.RIGHT_CLICK_BLOCK) && (event.getClickedBlock().getType().equals(Material.DIRT) || event.getClickedBlock().getType().equals(Material.GRASS_BLOCK))) {
            Player player = event.getPlayer();
            if(player.getItemInHand().equals(Deport.getRelocator())) {
                event.setCancelled(true);
                player.sendMessage(Text.withConsolePrefix("§cBitte benutze diese Hacke ausschließlich zum deportieren"));
            }
        }
    }
}
