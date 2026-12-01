
package com.aimvortex.advancedbackpacks;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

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
        if (args.length > 0 && args[0].equalsIgnoreCase("give")) {
            if (!sender.hasPermission("advancedbackpacks.admin")) {
                sender.sendMessage(ChatColor.RED + "You don't have permission!");
                return true;
            }

            if (args.length < 2) {
                sender.sendMessage(ChatColor.YELLOW + "Usage: /backpack give <player>");
                return true;
            }

            Player target = plugin.getServer().getPlayerExact(args[1]);

            if (target == null) {
                sender.sendMessage(ChatColor.RED + "Player is not online!");
                return true;
            }

            if (plugin.getEquipManager().hasBackpack(target)
                    || plugin.getBackpackItem().hasBackpackInInventory(target)
                    || plugin.getBackpackItem().isBackpack(
                            target.getInventory().getItemInOffHand())) {
                sender.sendMessage(
                        ChatColor.RED + target.getName()
                                + " already has a backpack!"
                );
                return true;
            }

            ItemStack item = plugin.getBackpackItem().create(target);
            target.getInventory().addItem(item);

            sender.sendMessage(
                    ChatColor.GREEN + "Backpack given to " + target.getName()
            );
            target.sendMessage(
                    ChatColor.GREEN + "You received a backpack!"
            );
            return true;
        }

        if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("advancedbackpacks.admin")) {
                sender.sendMessage(ChatColor.RED + "You don't have permission!");
                return true;
            }

            plugin.reloadConfig();
            sender.sendMessage(ChatColor.GREEN + "Backpack config reloaded!");
            return true;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        if (!player.hasPermission("advancedbackpacks.use")) {
            player.sendMessage(ChatColor.RED + "You don't have permission!");
            return true;
        }

        if (args.length > 0 && args[0].equalsIgnoreCase("unequip")) {
            ItemStack backpack = plugin.getEquipManager().unequip(player);

            if (backpack == null) {
                player.sendMessage(
                        ChatColor.RED + "You don't have a backpack equipped!"
                );
                return true;
            }

            player.getInventory().addItem(backpack).values().forEach(
                    item -> player.getWorld().dropItemNaturally(
                            player.getLocation(), item
                    )
            );

            player.sendMessage(ChatColor.GREEN + "Backpack unequipped!");
            return true;
        }

        if (!plugin.getEquipManager().hasBackpack(player)) {
            player.sendMessage(
                    ChatColor.RED + "You must equip your backpack first!"
            );
            return true;
        }

        Inventory inventory =
                plugin.getBackpackManager().createInventory(player);

        player.openInventory(inventory);
        return true;
    }
}
