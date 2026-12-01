
package com.aimvortex.advancedbackpacks;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;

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
                ChatColor.DARK_PURPLE + "✦ " +
                        ChatColor.BOLD + "BACKPACK"
        );

        File file = getPlayerFile(player);

        if (file.exists()) {
            YamlConfiguration data =
                    YamlConfiguration.loadConfiguration(file);

            for (int slot = 0; slot < 54; slot++) {
                ItemStack item = data.getItemStack("slots." + slot);

                if (item != null) {
                    inventory.setItem(slot, item);
                }
            }
        }

        return inventory;
    }

    public void saveInventory(Player player, Inventory inventory) {
        File file = getPlayerFile(player);
        YamlConfiguration data = new YamlConfiguration();

        for (int slot = 0; slot < 54; slot++) {
            ItemStack item = inventory.getItem(slot);

            if (item != null) {
                data.set("slots." + slot, item);
            }
        }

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
        return new File(
                folder,
                player.getUniqueId() + ".yml"
        );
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
