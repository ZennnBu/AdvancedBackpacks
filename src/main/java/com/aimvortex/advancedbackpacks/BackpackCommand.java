
package com.aimvortex.advancedbackpacks;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class BackpackCommand implements CommandExecutor {

    private final AdvancedBackpacks plugin;

    public BackpackCommand(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        if (!player.hasPermission("advancedbackpacks.use")) {
            player.sendMessage(ChatColor.RED +
                    "You don't have permission!");
            return true;
        }

        if (!plugin.getEquipManager().hasBackpack(player)) {
            player.sendMessage(ChatColor.RED +
                    "You must equip your backpack first!");
            return true;
        }

        Inventory inventory =
                plugin.getBackpackManager().createInventory(player);

        player.openInventory(inventory);

        return true;
    }
}
