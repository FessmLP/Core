package de.faesm.listener;

import de.faesm.Core;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class Messages implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        event.setJoinMessage(Core.getConsolePrefix() + "§aDie geile Schnitte §6" + event.getPlayer().getName() + "§a hat den Server betreten.");
        Core.getPlugin().getConfigManager().handleJoin(event.getPlayer().getName());
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        event.setQuitMessage(Core.getConsolePrefix() + "§cDer Pisser §6" + event.getPlayer().getName() + "§c hat den Server verlassen");
        Core.getPlugin().getConfigManager().saveData();
    }

    @EventHandler
    public void onBeingUnalived(PlayerDeathEvent event) {
        Player opfer = event.getEntity();
        Player moerder = event.getEntity().getKiller();

        if(moerder != null) {
            //Spieler wurde von einem anderen Spieler getötet
            String item = moerder.getItemInHand().getItemMeta().getDisplayName();
            event.setDeathMessage(Core.getConsolePrefix() + "§4" + moerder.getName() + "§c hat §6" + opfer.getName() + "§c auf kaltblütigste und hinterhältigste Weise mit §4" + item + "§c massakriert");
        } else {
            //Spieler starb an Skill Issue
            if(opfer.getLastDamage() > 1000 || event.getEntity().getLastDamageCause().getCause().equals(EntityDamageEvent.DamageCause.SUICIDE)) {
                //Spieler war zu faul nach Hause zu laufen aber mit extra step
                event.setDeathMessage(Core.getConsolePrefix() + "§5 " + opfer.getName() + "§c war zu faul nach Hause zu laufen");
                Core.getPlugin().getConfigManager().addFaulheit(opfer.getName());
            } else {
                //Spieler starb wirklich durch nen Skill Issue
                event.setDeathMessage(Core.getConsolePrefix() + opfer.getName() + "§4" + event.getDeathMessage().substring(opfer.getName().length()));
            }
        }
    }

    @EventHandler
    public void handlePlayerChat(AsyncPlayerChatEvent event) {
        String message = event.getMessage().replaceAll("&","§");
        event.setFormat("§a" + event.getPlayer().getName()  + " §6>>§7 " + message);
    }

    @EventHandler
    public void onPlayerConnect(PlayerLoginEvent event) {
        if(Bukkit.hasWhitelist()) {
            Player player = event.getPlayer();
            if(!player.isWhitelisted())
            {
                Bukkit.broadcastMessage(Core.getConsolePrefix() + "§cDer nicht gewhitelistete Spieler �6" + event.getPlayer().getName() + "§c hat versucht den Server zu betreten");
                event.setKickMessage("§cYOU SHALL NOT PASS. Go Away. Now. Pour les francais: Dégage!");
            }
        }
    }

    private int countUwU(String nachricht) {
        if(nachricht.toLowerCase().contains("uwu") || nachricht.contains("owo")) {
            //Nachricht beinhaltet OwO
            int retval = 0;

            return retval;
        } else {
            return 0;
        }
    }
}
