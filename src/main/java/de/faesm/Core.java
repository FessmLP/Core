package de.faesm;

import de.faesm.utils.ConfigManager;
import de.faesm.utils.Recipes;
import de.faesm.utils.ScoreboardGenerator;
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

public class Core extends JavaPlugin {
    private ConfigManager config;
    private ScoreboardGenerator scg;
    private Recipes recipes;

    @Override
    public void onEnable() {
        scg = new ScoreboardGenerator();
        this.config = new ConfigManager();
        recipes = new Recipes();

        scg.startScoreboard();
        getCommand("echest").setExecutor(new EnderchestCommand());
        getCommand("invsee").setExecutor(new InvseeCommand());
        getCommand("deport").setExecutor(new DeportCommand());
        getCommand("home").setExecutor(new HomeCommand());
        getCommand("disableSB").setExecutor(new DisableScoreboardCommand());
        getCommand("rename").setExecutor(new RenameCommand());
        getCommand("filter").setExecutor(new FilterCommand());
        getCommand("back").setExecutor(new WhatHappenedCommand());
        getCommand("nsa").setExecutor(new NsaCommand());
        getCommand("gift").setExecutor(new GiftCommand());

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

    @Override
    public void onDisable() {
        config.saveData();
        Bukkit.savePlayers();
        for (World w : Bukkit.getWorlds()) {
            w.save();
        }
    }

    public static Core getPlugin() {
        return JavaPlugin.getPlugin(Core.class);
    }

    public ConfigManager getConfigManager() {
        return this.config;
    }
}
