
package com.aimvortex.advancedbackpacks;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerRespawnEvent;

public class BackpackDeathListener implements Listener {

    private final AdvancedBackpacks plugin;

    public BackpackDeathListener(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();

        if (plugin.getEquipManager().hasBackpack(player)) {
            plugin.getBackpackVisuals().unequip(player);
        }
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent event) {
        Player player = event.getPlayer();

        plugin.getServer().getScheduler().runTaskLater(
                plugin,
                () -> {
                    if (player.isOnline()
                            && plugin.getEquipManager().hasBackpack(player)) {
                        plugin.getBackpackVisuals().equip(player);
                    }
                },
                2L
        );
    }
}
