
package com.aimvortex.advancedbackpacks;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;

public class BackpackSecurityListener implements Listener {

    private final AdvancedBackpacks plugin;

    public BackpackSecurityListener(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBackpackPlace(BlockPlaceEvent event) {
        if (plugin.getBackpackItem().isBackpack(event.getItemInHand())) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(
                    "§cYou cannot place a backpack as a block!"
            );
        }
    }

    @EventHandler
    public void onHopperMove(InventoryMoveItemEvent event) {
        if (plugin.getBackpackItem().isBackpack(event.getItem())) {
            event.setCancelled(true);
        }
    }
}
