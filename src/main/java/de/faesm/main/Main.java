package de.faesm.main;

import de.faesm.Utils.ConfigData;
import de.faesm.Utils.ConfigManager;
import de.faesm.Utils.Recipes;
import de.faesm.Utils.ScoreboardGenerator;
import de.faesm.commands.*;
import de.faesm.listener.AntiMobs;
import de.faesm.listener.Messages;
import de.faesm.listener.PreventDeporterMissuse;
import de.faesm.listener.Relocate;
import org.bukkit.Bukkit;
import org.bukkit.GameRule;
import org.bukkit.World;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    private static Main plugin;
    private ConfigManager config;
    private ScoreboardGenerator scg;
    private Recipes recipes;

    public Main() {
        plugin = this;
        scg = new ScoreboardGenerator();
        this.config = new ConfigManager();
        recipes = new Recipes();
    }

    @Override
    public void onEnable() {
        scg.startScoreboard();
        getCommand("echest").setExecutor(new Enderchest());
        getCommand("invsee").setExecutor(new InvseeCommand());
        getCommand("deport").setExecutor(new Deport());
        getCommand("home").setExecutor(new Home());
        getCommand("DisableSB").setExecutor(new DisableScoreboard());
        getCommand("rename").setExecutor(new Rename());
        getCommand("filter").setExecutor(new Filter());
        getCommand("back").setExecutor(new WhatHappened());
        getCommand("nsa").setExecutor(new Nsa());
        getCommand("gift").setExecutor(new Gift());

        PluginManager manager = Bukkit.getPluginManager();
        manager.registerEvents(new Messages(), this);
        manager.registerEvents(new AntiMobs(), this);
        manager.registerEvents(new Relocate(), this);
        manager.registerEvents(new PreventDeporterMissuse(), this);

        for (World w : Bukkit.getWorlds()) {
            w.setGameRule(GameRule.KEEP_INVENTORY, true);
        }

        recipes.addRecipes();
    }

    public void onDisable() {
        config.saveData();
        Bukkit.savePlayers();
        for (World w : Bukkit.getWorlds()) {
            w.save();
        }
    }

    public static Main getPlugin() {
        return plugin;
    }

    public static String getConsolePrefix() {
        return "§aWelt §6>> ";
    }

    public ConfigManager getConfigManager() {
        return this.config;
    }
}
