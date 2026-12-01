
package com.aimvortex.advancedbackpacks;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;

public class BackpackStorageListener implements Listener {

    private final AdvancedBackpacks plugin;

    public BackpackStorageListener(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {

        if (!(event.getPlayer() instanceof Player player)) {
            return;
        }

        if (!event.getView().getTitle().contains("BACKPACK")) {
            return;
        }

        plugin.getBackpackManager().saveInventory(
                player,
                event.getInventory()
        );

        player.sendMessage(
                "§5Backpack §8» §aStorage saved successfully!"
        );
    }
}
