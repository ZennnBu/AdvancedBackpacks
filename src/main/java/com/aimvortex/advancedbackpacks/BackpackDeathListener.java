
package com.aimvortex.advancedbackpacks;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class BackpackDeathListener implements Listener {

    private final AdvancedBackpacks plugin;

    public BackpackDeathListener(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();

        if (!plugin.getEquipManager().hasBackpack(player)) {
            return;
        }

        // The equipped backpack is stored separately,
        // so it is not part of the player's death drops.
        plugin.getBackpackVisuals().unequip(player);
    }
}
