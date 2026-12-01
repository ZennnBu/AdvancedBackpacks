
package com.aimvortex.advancedbackpacks;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BackpackManager {

    private final AdvancedBackpacks plugin;
    private final File dataFolder;

    public BackpackManager(AdvancedBackpacks plugin) {
        this.plugin = plugin;

        dataFolder = new File(
                plugin.getDataFolder(),
                "backpacks"
        );

        if (!dataFolder.exists()) {
            dataFolder.mkdirs();
        }
    }

    public Inventory createInventory(Player player) {
        Inventory inventory = Bukkit.createInventory(
                player,
                54,
                ChatColor.DARK_PURPLE + "✦ " +
                ChatColor.BOLD + "BACKPACK"
        );

        File file = getPlayerFile(player);
        if (!file.exists()) return inventory;

        YamlConfiguration config =
                YamlConfiguration.loadConfiguration(file);

        List<?> contents = config.getList("contents");

        if (contents == null) return inventory;

        for (int i = 0; i < Math.min(contents.size(), 54); i++) {
            Object object = contents.get(i);

            if (object instanceof ItemStack item) {
                inventory.setItem(i, item);
            }
        }

        return inventory;
    }

    public void saveInventory(Player player, Inventory inventory) {
        if (inventory.getSize() != 54) return;

        File file = getPlayerFile(player);
        YamlConfiguration config =
                new YamlConfiguration();

        List<ItemStack> contents = new ArrayList<>();

        for (ItemStack item : inventory.getContents()) {
            contents.add(item);
        }

        config.set("contents", contents);

        try {
            config.save(file);
        } catch (IOException exception) {
            plugin.getLogger().severe(
                    "Could not save backpack for " +
                    player.getName()
            );

            exception.printStackTrace();
        }
    }

    private File getPlayerFile(Player player) {
        return new File(
                dataFolder,
                player.getUniqueId() + ".yml"
        );
    }

    public void clearBackpack(Player player) {
        File file = getPlayerFile(player);

        if (file.exists()) {
            file.delete();
        }
    }
}
