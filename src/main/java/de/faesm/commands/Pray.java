package de.faesm.commands;

import de.faesm.main.Main;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.ThreadLocalRandom;

public class Pray implements CommandExecutor {
    private static Plugin plugin = Main.getPlugin();
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(sender instanceof Player player) {
            player.sendMessage("§e[Server] §aDu hast ein Gebet gestartet");
            player.setHealth(player.getHealth() - 4);
            if(player.getHealth() > 0) {
                AttributeInstance attribute = player.getAttribute(Attribute.MOVEMENT_SPEED);
                attribute.setBaseValue(0);
                Bukkit.getScheduler().runTaskLater(plugin, () -> {
                    attribute.setBaseValue(0.1);
                    if(ThreadLocalRandom.current().nextDouble() < 0.5) {
                        player.sendMessage("§e[Server] §aDie Götter haben dein Gebet beantwortet. Bitte geben sie Ihnen eine gute Bewertung auf Trustpilot");
                        int strength = ThreadLocalRandom.current().nextInt(1, 101);
                        int duration = ThreadLocalRandom.current().nextInt(1, 1001);
                        PotionEffectType[] effects = PotionEffectType.values();
                        PotionEffectType randomEffect = effects[ThreadLocalRandom.current().nextInt(effects.length)];
                        player.addPotionEffect(new PotionEffect(randomEffect, duration, strength));
                    } else {
                        player.sendMessage("§cDie Götter haben einen wichtigen Termin und können Ihr Gebet daher nicht beantworten. Bitte hinterlassen sie eine Nachricht nach dem Piepton");
                        Location l = player.getLocation();
                        World w = player.getWorld();
                        if (ThreadLocalRandom.current().nextDouble() < 0.5) {
                            w.strikeLightning(l);
                        } else {
                            w.strikeLightningEffect(l);
                        }

                    }
                }, 20L * 10);
            }
        }

        return false;
    }
}
