
package com.aimvortex.advancedbackpacks;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;

public class BackpackStorageListener implements Listener {

    private final AdvancedBackpacks plugin;

    public BackpackStorageListener(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    private boolean isBackpack(Inventory inventory) {
        return inventory.getViewers().stream().anyMatch(viewer ->
                viewer instanceof Player
                && viewer.getOpenInventory().getTopInventory().equals(inventory)
                && ChatColor.stripColor(
                        viewer.getOpenInventory().getTitle()
                ).contains("BACKPACK")
        );
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        if (!(event.getPlayer() instanceof Player player)) {
            return;
        }

        if (isBackpack(event.getInventory())) {
            plugin.getBackpackManager().saveInventory(
                    player, event.getInventory()
            );
        }
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!isBackpack(event.getView().getTopInventory())) {
            return;
        }

        if (event.getClickedInventory() == null) {
            return;
        }

        // Prevent moving backpack items into player inventory
        // through shift-click or number-key shortcuts.
        if (event.getClickedInventory().equals(
                event.getView().getBottomInventory()
        ) && (event.isShiftClick()
                || event.getClick().isKeyboardClick())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {
        if (!isBackpack(event.getView().getTopInventory())) {
            return;
        }

        // Normal dragging inside the backpack remains allowed.
        // Cross-inventory drag is blocked.
        int topSize = event.getView().getTopInventory().getSize();

        if (event.getRawSlots().stream().anyMatch(slot -> slot >= topSize)
                && event.getRawSlots().stream().anyMatch(slot -> slot < topSize)) {
            event.setCancelled(true);
        }
    }
}
