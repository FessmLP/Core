package de.faesm.Utils;

import org.bukkit.Bukkit;

import java.util.HashMap;

public class ConfigManager {
    private final ConfigData data;
    HashMap<String,Integer> faulheit;
    HashMap<String,Integer> uwu;

    public ConfigManager() {
        this.data = new ConfigData("");
        this.faulheit = new HashMap<>();
        this.uwu = new HashMap<>();
        this.faulheit.put("general",this.data.config.getInt("core.playerdata.general.faulheit"));
        this.uwu.put("general",this.data.config.getInt("core.playerdata.general.uwu"));
    }

    private void getData(String player) {
        data.createPlayerdata(Bukkit.getPlayer(player));
        this.faulheit.put(player,this.data.config.getInt("core.playerdata." + player + ".faulheit"));
        this.uwu.put(player,this.data.config.getInt("core.playerdata." + player + ".uwu"));
    }

    public int getFaulheit(String name) {
        return this.faulheit.get(name);
    }

    public int getUwU(String name) {
        return this.uwu.get(name);
    }

    public void addFaulheit(String name) {
        int faulheit = this.faulheit.get(name);
        faulheit++;
        int faulheit2 = this.faulheit.get("general");
        faulheit2++;
        this.faulheit.put(name,faulheit);
        this.faulheit.put("general", faulheit2);
        this.data.saveFile();
    }

    public void addUwU(String name) {
        int uwu = this.uwu.get(name);
        uwu++;
        this.uwu.put(name,uwu);
    }

    public void handleJoin(String name) {
        this.getData(name);
        this.saveData();
    }

    public void saveData() {
        for(String s : this.faulheit.keySet()) {
            int wert = this.faulheit.get(s);
            this.data.config.set("core.playerdata." + s + ".faulheit", wert);
        }

        for(String s : this.uwu.keySet()) {
            int wert = this.uwu.get(s);
            this.data.config.set("core.playerdata." + s + ".uwu", wert);
        }
        data.saveFile();
    }
}
