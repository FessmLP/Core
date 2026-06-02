package de.faesm.listener;

import de.faesm.commands.DeportCommand;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;

public class Relocate implements Listener {
    @EventHandler
    public void onDeport(PlayerInteractEntityEvent event) {
        Player player = event.getPlayer();
        if(player.getItemInHand().equals(DeportCommand.getRelocator())) {
            Entity mob = event.getRightClicked();
            if(mob instanceof Villager || mob instanceof Cow || mob instanceof Pig || mob instanceof Sheep || mob instanceof Chicken || mob instanceof Cat || mob instanceof Ocelot ) {
                //Soll nur mit gewissen Mobs funktionieren
                Material egg = Material.getMaterial(mob.getType().toString().toUpperCase() + "_SPAWN_EGG");

                ItemStack s = new ItemStack(egg);

                Location pos = mob.getLocation();

                player.getWorld().dropItem(pos, s);

                LivingEntity mob2 = (LivingEntity) mob;
                mob2.remove();
            }
        }
    }
}
