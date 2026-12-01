
package com.aimvortex.advancedbackpacks;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BackpackEquipManager {

    private final BackpackVisuals visuals;
    private final Map<UUID, ItemStack> equipped = new HashMap<>();

    public BackpackEquipManager(BackpackVisuals visuals) {
        this.visuals = visuals;
    }

    public boolean equip(Player player, ItemStack backpack) {
        UUID uuid = player.getUniqueId();

        if (equipped.containsKey(uuid)) {
            return false;
        }

        equipped.put(uuid, backpack.clone());
        visuals.equip(player);
        return true;
    }

    public ItemStack unequip(Player player) {
        UUID uuid = player.getUniqueId();

        ItemStack backpack = equipped.remove(uuid);

        if (backpack == null) {
            return null;
        }

        visuals.unequip(player);
        return backpack;
    }

    public boolean hasBackpack(Player player) {
        return equipped.containsKey(player.getUniqueId());
    }

    public void clear() {
        equipped.clear();
    }
}
