package de.faesm.Utils;

import de.faesm.main.Main;
import org.bukkit.Bukkit;
import org.bukkit.GameRule;
import org.bukkit.Statistic;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class ScoreboardGenerator {
    private static Plugin plugin = Main.getPlugin();
    public static ArrayList<Player> disabled = new ArrayList<>();

    public void startScoreboard() {
        Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, new Runnable() {
            @Override
            public void run() {
                for (Player current : Bukkit.getOnlinePlayers()) {
                    if(!disabled.contains(current)) {
                        Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();
                        World world = current.getWorld();
                        Boolean keepInventory = world.getGameRuleValue(GameRule.KEEP_INVENTORY);

                        Objective objective = board.registerNewObjective("abcd", "abcd","bcad");
                        objective.setDisplaySlot(DisplaySlot.SIDEBAR);
                        objective.setDisplayName("§6§lFBI | UDFSR GmbH & Co KG");
                        objective.getScore("§6§lDatum: " + getDate()).setScore(13);
                        objective.getScore("§6§lUhrzeit: " + getTime()).setScore(12);
                        objective.getScore("§2").setScore(11);
                        if(Boolean.TRUE.equals(keepInventory)) {
                            objective.getScore("§6§lkeepInventory: §c§lAn").setScore(10);
                        } else {
                            objective.getScore("§6§lkeepInventory: §c§lAus").setScore(10);
                        }
                        objective.getScore("§3").setScore(9);
                        objective.getScore("§6§lTode: §c§l" + current.getStatistic(Statistic.DEATHS)).setScore(8);
                        objective.getScore("§6§lFaulheit: §c§l" + Main.getPlugin().getConfigManager().getFaulheit(current.getName())).setScore(7);
                        objective.getScore("§6§lGesamtfaulheit: §c§l" + Main.getPlugin().getConfigManager().getFaulheit("general")).setScore(6);
                        objective.getScore("§6§lSpielzeit: §c§l" + Math.convertTicks(current.getStatistic(Statistic.PLAY_ONE_MINUTE))).setScore(5);

                        objective.getScore("§l§a").setScore(4);
                        objective.getScore("§6§lX: " + "§c§l" + String.valueOf(current.getLocation().getBlockX())).setScore(3);
                        objective.getScore("§6§lY: " + "§c§l" + String.valueOf(current.getLocation().getBlockY())).setScore(2);
                        objective.getScore("§6§lZ: " + "§c§l" + String.valueOf(current.getLocation().getBlockZ())).setScore(1);

                        current.setScoreboard(board);
                    } else {
                        Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();
                        Objective objective = board.registerNewObjective("abcd", "abcd","bcad");
                        objective.getScore("§a");
                        current.setScoreboard(board);
                    }
                }
            }
        },0,20);
    }

    public String getTime() {
        return "§c§l" + LocalTime.now().toString().substring(0, 8);
    }

    public String getDate() {
        return "§c§l" + LocalDate.now().toString().substring(8, 10) + "." + LocalDate.now().toString().substring(5, 7) + "." + LocalDate.now().toString().substring(0, 4);
    }

    public static void disableScoreboard(Player player) {
        if(disabled.contains(player)) {
            player.sendMessage(Main.getConsolePrefix() + "§aDein Scoreboard wurde aktiviert");
            disabled.remove(player);
        } else {
            player.sendMessage(Main.getConsolePrefix() + "§aDein Scoreboard wurde deaktiviert");
            disabled.add(player);
        }
    }
}
