package de.faesm.listener;

import de.faesm.commands.DeportCommand;
import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Set;

public class Relocate implements Listener {

    private final Set<EntityType> relocatableEntities = Set.of(
            EntityType.VILLAGER,
            EntityType.COW,
            EntityType.PIG,
            EntityType.SHEEP,
            EntityType.CHICKEN,
            EntityType.CAT,
            EntityType.OCELOT
    );

    @EventHandler
    public void onDeport(PlayerInteractEntityEvent event) {
        Player player = event.getPlayer();
        if (!player.getInventory().getItemInMainHand().equals(DeportCommand.getRelocator())) {
            return;
        }
        Entity mob = event.getRightClicked();
        if (!relocatableEntities.contains(mob.getType())) {
            // Soll nur mit gewissen Mobs funktionieren
            return;
        }
        Material spawnEggMaterial = player.getServer().getItemFactory().getSpawnEgg(mob.getType());
        if (null == spawnEggMaterial) {
            return;
        }
        ItemStack egg = new ItemStack(spawnEggMaterial);

        // Drop the created egg at the location of the mob entity
        player.getWorld().dropItem(mob.getLocation(), egg);

        mob.remove();
    }
}
