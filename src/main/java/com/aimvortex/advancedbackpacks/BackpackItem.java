
package com.aimvortex.advancedbackpacks;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.Arrays;

public class BackpackItem {

    private final AdvancedBackpacks plugin;
    private final NamespacedKey backpackKey;
    private final NamespacedKey ownerKey;

    public BackpackItem(AdvancedBackpacks plugin) {
        this.plugin = plugin;
        this.backpackKey = new NamespacedKey(plugin, "backpack");
        this.ownerKey = new NamespacedKey(plugin, "backpack_owner");
    }

    public ItemStack create(Player owner) {
        ItemStack item = new ItemStack(Material.CHEST);
        ItemMeta meta = item.getItemMeta();

        if (meta == null) {
            return item;
        }

        meta.setDisplayName(
                ChatColor.DARK_PURPLE + "" + ChatColor.BOLD
                        + "Premium Backpack"
        );

        meta.setLore(Arrays.asList(
                ChatColor.DARK_GRAY + "━━━━━━━━━━━━━━━━",
                ChatColor.GRAY + "Wearable Storage",
                "",
                ChatColor.AQUA + "Storage: "
                        + ChatColor.WHITE + "54 Slots",
                ChatColor.AQUA + "Owner: "
                        + ChatColor.WHITE + owner.getName(),
                "",
                ChatColor.LIGHT_PURPLE + "Right-click to equip",
                ChatColor.DARK_GRAY + "━━━━━━━━━━━━━━━━"
        ));

        meta.setCustomModelData(
                plugin.getConfig().getInt(
                        "backpack.custom-model-data", 10001
                )
        );

        meta.getPersistentDataContainer().set(
                backpackKey,
                PersistentDataType.BYTE,
                (byte) 1
        );

        meta.getPersistentDataContainer().set(
                ownerKey,
                PersistentDataType.STRING,
                owner.getUniqueId().toString()
        );

        item.setItemMeta(meta);
        return item;
    }

    public boolean isBackpack(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return false;
        }

        return item.getItemMeta()
                .getPersistentDataContainer()
                .has(backpackKey, PersistentDataType.BYTE);
    }

    public boolean isOwner(ItemStack item, Player player) {
        if (!isBackpack(item)) {
            return false;
        }

        String owner = item.getItemMeta()
                .getPersistentDataContainer()
                .get(ownerKey, PersistentDataType.STRING);

        return owner != null
                && owner.equals(player.getUniqueId().toString());
    }

    public boolean hasBackpackInInventory(Player player) {
        for (ItemStack item : player.getInventory().getContents()) {
            if (isBackpack(item) && isOwner(item, player)) {
                return true;
            }
        }

        return false;
    }
}
