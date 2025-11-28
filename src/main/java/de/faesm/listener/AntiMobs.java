package de.faesm.listener;

import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityBreakDoorEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityExplodeEvent;

public class AntiMobs implements Listener {
    @EventHandler
    public void noCreeper(EntityExplodeEvent event) {
        if(event.getEntity() instanceof Creeper) {
            event.setCancelled(true);
        } else if(event.getEntity() instanceof Fireball) {
            if(((Fireball) event.getEntity()).getShooter() instanceof Ghast) {
                event.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void handleYoink(EntityChangeBlockEvent event) {
        if(event.getEntity() instanceof Enderman) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void lassDieTuerHeileDuHurensohn(EntityBreakDoorEvent event) {
        if(event.getEntity() instanceof Zombie) {
            event.setCancelled(true);
        }
    }
}
