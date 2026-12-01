
package com.aimvortex.advancedbackpacks;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;

public class BackpackStorageListener implements Listener {

    private final AdvancedBackpacks plugin;

    public BackpackStorageListener(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    private boolean isBackpack(InventoryView view) {
        String title = ChatColor.stripColor(view.getTitle());

        return title != null && title.contains("BACKPACK");
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        if (!(event.getPlayer() instanceof Player player)) {
            return;
        }

        if (!isBackpack(event.getView())) {
            return;
        }

        Inventory inventory = event.getView().getTopInventory();

        plugin.getBackpackManager().saveInventory(
                player,
                inventory
        );
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!isBackpack(event.getView())) {
            return;
        }

        if (event.getClickedInventory() == null) {
            return;
        }

        if (event.getClickedInventory().equals(
                event.getView().getBottomInventory()
        )) {
            if (event.isShiftClick()
                    || event.getClick().isKeyboardClick()) {
                event.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {
        if (!isBackpack(event.getView())) {
            return;
        }

        int topSize = event.getView()
                .getTopInventory()
                .getSize();

        boolean touchesTop = event.getRawSlots()
                .stream()
                .anyMatch(slot -> slot < topSize);

        boolean touchesBottom = event.getRawSlots()
                .stream()
                .anyMatch(slot -> slot >= topSize);

        if (touchesTop && touchesBottom) {
            event.setCancelled(true);
        }
    }
}
