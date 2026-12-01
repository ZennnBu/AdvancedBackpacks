
package com.aimvortex.advancedbackpacks;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class BackpackManager {

    private final AdvancedBackpacks plugin;
    private final File folder;

    public BackpackManager(AdvancedBackpacks plugin) {
        this.plugin = plugin;
        this.folder = new File(plugin.getDataFolder(), "backpacks");

        if (!folder.exists()) {
            folder.mkdirs();
        }
    }

    public Inventory createInventory(Player player) {
        Inventory inventory = Bukkit.createInventory(
                null,
                54,
                ChatColor.DARK_PURPLE + "✦ " + ChatColor.BOLD + "BACKPACK"
        );

        File file = getPlayerFile(player);

        if (file.exists()) {
            YamlConfiguration data = YamlConfiguration.loadConfiguration(file);
            List<?> contents = data.getList("contents");

            if (contents != null) {
                for (int i = 0; i < Math.min(contents.size(), 54); i++) {
                    Object item = contents.get(i);

                    if (item instanceof ItemStack stack) {
                        inventory.setItem(i, stack);
                    }
                }
            }
        }

        decorate(inventory);
        return inventory;
    }

    private void decorate(Inventory inventory) {
        ItemStack purple = createPane(
                Material.PURPLE_STAINED_GLASS_PANE, " "
        );

        ItemStack cyan = createPane(
                Material.CYAN_STAINED_GLASS_PANE, " "
        );

        for (int slot = 0; slot < 54; slot++) {
            if (slot < 9 || slot >= 45 || slot % 9 == 0 || slot % 9 == 8) {
                inventory.setItem(slot, purple);
            }
        }

        inventory.setItem(4, createPane(
                Material.NETHER_STAR,
                ChatColor.LIGHT_PURPLE + "✦ Your Backpack"
        ));

        inventory.setItem(49, createPane(
                Material.CYAN_STAINED_GLASS_PANE,
                ChatColor.AQUA + "Storage"
        ));

        inventory.setItem(45, cyan);
        inventory.setItem(53, cyan);
    }

    private ItemStack createPane(Material material, String name) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        if (meta != null) {
            meta.setDisplayName(name);
            item.setItemMeta(meta);
        }

        return item;
    }

    public void saveInventory(Player player, Inventory inventory) {
        File file = getPlayerFile(player);
        YamlConfiguration data = new YamlConfiguration();

        ItemStack[] contents = Arrays.copyOfRange(
                inventory.getContents(), 0, 54
        );

        data.set("contents", Arrays.asList(contents));

        try {
            data.save(file);
        } catch (IOException exception) {
            plugin.getLogger().severe(
                    "Could not save backpack for " + player.getName()
            );
            exception.printStackTrace();
        }
    }

    private File getPlayerFile(Player player) {
        return new File(folder, player.getUniqueId() + ".yml");
    }

    public void clearBackpack(Player player) {
        File file = getPlayerFile(player);

        if (file.exists() && !file.delete()) {
            plugin.getLogger().warning(
                    "Could not clear backpack for " + player.getName()
            );
        }
    }
}
