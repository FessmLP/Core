package de.faesm.Utils;

import de.faesm.main.Main;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapelessRecipe;

public class Recipes {
    Main plugin;
    public Recipes() {
        this.plugin = Main.getPlugin();
    }

    public void addRecipes() {
        NamespacedKey eiche = new NamespacedKey(plugin, "eichensetzling");
        NamespacedKey birke = new NamespacedKey(plugin, "birkensetzling");
        NamespacedKey fichte = new NamespacedKey(plugin, "fichtensetzling");
        NamespacedKey jungel = new NamespacedKey(plugin, "jungelsetzling");
        NamespacedKey akazie = new NamespacedKey(plugin, "akaziensetzling");
        NamespacedKey schwarzeiche = new NamespacedKey(plugin, "schwarzeichensetzling");
        NamespacedKey kirschensetzling = new NamespacedKey(plugin, "kirschensetzling");
        NamespacedKey blasseichensetzling = new NamespacedKey(plugin, "blasseichensetzling");
        NamespacedKey mangrovensetzling = new NamespacedKey(plugin, "mangrovensetzling");
        NamespacedKey quarz = new NamespacedKey(plugin, "quarz");

        ItemStack eiche2 = new ItemStack(Material.OAK_SAPLING);
        ItemStack birke2 = new ItemStack(Material.BIRCH_SAPLING);
        ItemStack fichte2 = new ItemStack(Material.SPRUCE_SAPLING);
        ItemStack jungel2 = new ItemStack(Material.JUNGLE_SAPLING);
        ItemStack akazie2 = new ItemStack(Material.ACACIA_SAPLING);
        ItemStack schwarzeiche2 = new ItemStack(Material.DARK_OAK_SAPLING);
        ItemStack kirschensetzling2 = new ItemStack(Material.CHERRY_SAPLING);
        ItemStack blasseichensetzling2 = new ItemStack(Material.PALE_OAK_SAPLING);
        ItemStack mangrovensetzling2 = new ItemStack(Material.MANGROVE_PROPAGULE);
        ItemStack quarz2 = new ItemStack(Material.QUARTZ);
        quarz2.setAmount(4);

        ShapelessRecipe eichensetz = new ShapelessRecipe(eiche, eiche2);
        ShapelessRecipe birkensetz = new ShapelessRecipe(birke, birke2);
        ShapelessRecipe fichtensetz = new ShapelessRecipe(fichte, fichte2);
        ShapelessRecipe jungelsetz = new ShapelessRecipe(jungel, jungel2);
        ShapelessRecipe akaziensetz = new ShapelessRecipe(akazie, akazie2);
        ShapelessRecipe schwarzeichensetz = new ShapelessRecipe(schwarzeiche, schwarzeiche2);
        ShapelessRecipe kirschensetz = new ShapelessRecipe(kirschensetzling, kirschensetzling2);
        ShapelessRecipe blasseichensetz = new ShapelessRecipe(blasseichensetzling, blasseichensetzling2);
        ShapelessRecipe mangrovensetz = new ShapelessRecipe(mangrovensetzling, mangrovensetzling2);
        ShapelessRecipe quartz = new ShapelessRecipe(quarz, quarz2);

        for(int i = 0; i < 4; i++) {
            eichensetz.addIngredient(Material.OAK_LEAVES);
            birkensetz.addIngredient(Material.BIRCH_LEAVES);
            fichtensetz.addIngredient(Material.SPRUCE_LEAVES);
            jungelsetz.addIngredient(Material.JUNGLE_LEAVES);
            akaziensetz.addIngredient(Material.ACACIA_LEAVES);
            schwarzeichensetz.addIngredient(Material.DARK_OAK_LEAVES);
            kirschensetz.addIngredient(Material.CHERRY_LEAVES);
            blasseichensetz.addIngredient(Material.PALE_OAK_LEAVES);
            mangrovensetz.addIngredient(Material.MANGROVE_LEAVES);
        }
        quartz.addIngredient(Material.QUARTZ_BLOCK);

        Bukkit.addRecipe(eichensetz);
        Bukkit.addRecipe(birkensetz);
        Bukkit.addRecipe(fichtensetz);
        Bukkit.addRecipe(jungelsetz);
        Bukkit.addRecipe(akaziensetz);
        Bukkit.addRecipe(schwarzeichensetz);
        Bukkit.addRecipe(kirschensetz);
        Bukkit.addRecipe(blasseichensetz);
        Bukkit.addRecipe(mangrovensetz);
        Bukkit.addRecipe(quartz);
    }
}
