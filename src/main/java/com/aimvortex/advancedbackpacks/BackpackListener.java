
package com.aimvortex.advancedbackpacks;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.block.Action;

public class BackpackListener implements Listener {

    private final AdvancedBackpacks plugin;

    public BackpackListener(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBackpackUse(PlayerInteractEvent event) {

        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }

        if (event.getAction() != Action.RIGHT_CLICK_AIR &&
            event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }

        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        if (!plugin.getBackpackItem().isBackpack(item)) {
            return;
        }

        event.setCancelled(true);

        if (!plugin.getBackpackItem().isOwner(item, player)) {
            player.sendMessage(
                    ChatColor.RED + "This backpack doesn't belong to you!"
            );
            return;
        }

        player.sendMessage(
                ChatColor.LIGHT_PURPLE +
                "Backpack interaction detected!"
        );
    }
}
