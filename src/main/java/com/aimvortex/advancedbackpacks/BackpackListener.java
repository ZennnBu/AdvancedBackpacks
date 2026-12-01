
package com.aimvortex.advancedbackpacks;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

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

        if (event.getAction() != Action.RIGHT_CLICK_AIR
                && event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }

        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();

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

        if (plugin.getEquipManager().hasBackpack(player)) {
            player.sendMessage(
                    ChatColor.RED + "You already have a backpack equipped!"
            );
            return;
        }

        ItemStack equippedItem = item.clone();
        equippedItem.setAmount(1);

        if (!plugin.getEquipManager().equip(player, equippedItem)) {
            player.sendMessage(
                    ChatColor.RED + "Could not equip backpack. Try again!"
            );
            return;
        }

        if (item.getAmount() > 1) {
            item.setAmount(item.getAmount() - 1);
        } else {
            player.getInventory().setItemInMainHand(
                    new ItemStack(Material.AIR)
            );
        }

        player.sendMessage(
                ChatColor.LIGHT_PURPLE
                        + "Backpack equipped successfully!"
        );
    }
}
