
package com.aimvortex.advancedbackpacks;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BackpackManager {

    private final AdvancedBackpacks plugin;
    private final Map<UUID, ItemStack[]> backpacks = new HashMap<>();

    public BackpackManager(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    public Inventory createInventory(Player player) {
        UUID uuid = player.getUniqueId();

        ItemStack[] contents = backpacks.computeIfAbsent(
                uuid,
                key -> new ItemStack[54]
        );

        Inventory inventory = Bukkit.createInventory(
                player,
                54,
                ChatColor.DARK_PURPLE + "✦ " +
                ChatColor.BOLD + "BACKPACK"
        );

        inventory.setContents(contents.clone());
        return inventory;
    }

    public void saveInventory(Player player, Inventory inventory) {
        if (inventory.getSize() != 54) {
            return;
        }

        backpacks.put(
                player.getUniqueId(),
                inventory.getContents().clone()
        );
    }

    public void removePlayer(UUID uuid) {
        backpacks.remove(uuid);
    }

    public void clearBackpack(Player player) {
        backpacks.put(
                player.getUniqueId(),
                new ItemStack[54]
        );
    }
}
