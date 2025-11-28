package de.faesm.Utils;

import de.faesm.main.Main;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;

public class ConfigData {
    public File file;
    public YamlConfiguration config;

    public ConfigData(String configName) {
        if (configName == "") {
            configName = "config.yml";
        }
        file = new File(Main.getPlugin().getDataFolder(), configName);
        config = YamlConfiguration.loadConfiguration(file);
        if (!file.exists()) {
            createConfig();
        }
    }

    private void createConfig() {
        config.set("core.playerdata.general.uwu", 0);
        config.set("core.playerdata.general.faulheit", 0);

        saveFile();
    }

    public void createPlayerdata(Player player) {
        if(!checkForPlayer(player)) {
            Bukkit.broadcastMessage("Oh no, the french are francing again");
            config.set("core.playerdata." + player.getName() + ".uwu", 0);
            config.set("core.playerdata." + player.getName() + ".faulheit", 0);
        }

        saveFile();
    }

    public boolean checkForPlayer(Player player) {
        if(config.get("core.playerdata." + player.getName()) != null) {
            return true;
        } else {
            return false;
        }

    }

    public void saveFile() {
        try {
            config.save(file);
        } catch (IOException var2) {
            var2.printStackTrace();
        }
    }
}
