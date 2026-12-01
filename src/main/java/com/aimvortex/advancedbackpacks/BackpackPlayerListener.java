
package com.aimvortex.advancedbackpacks;

import net.kyori.adventure.text.Component;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class BackpackPlayerListener implements Listener {

    private final AdvancedBackpacks plugin;

    public BackpackPlayerListener(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        plugin.getServer().getScheduler().runTaskLater(
                plugin,
                () -> {
                    if (!player.isOnline()) {
                        return;
                    }

                    plugin.getEquipManager().load(player);
                    sendResourcePack(player);
                },
                40L
        );
    }

    private void sendResourcePack(Player player) {
        if (!plugin.getConfig().getBoolean(
                "wearable.resource-pack.enabled", true)) {
            return;
        }

        String url = plugin.getConfig().getString(
                "wearable.resource-pack.url", ""
        );

        String hash = plugin.getConfig().getString(
                "wearable.resource-pack.sha1", ""
        );

        String prompt = plugin.getConfig().getString(
                "wearable.resource-pack.prompt",
                "&5Download the Backpack Resource Pack?"
        );

        if (url == null || url.isBlank()
                || url.contains("__RESOURCE_PACK_URL__")) {
            plugin.getLogger().warning(
                    "Resource pack URL is not configured!"
            );
            return;
        }

        if (hash == null || !hash.matches("(?i)[a-f0-9]{40}")) {
            plugin.getLogger().warning(
                    "Resource pack SHA-1 hash is invalid!"
            );
            return;
        }

        Component message = Component.text(
                ChatColor.translateAlternateColorCodes('&', prompt)
        );

        boolean required = plugin.getConfig().getBoolean(
                "wearable.resource-pack.required", false
        );

        try {
            player.setResourcePack(
                    url,
                    hash.toLowerCase(),
                    required,
                    message
            );
        } catch (IllegalArgumentException exception) {
            plugin.getLogger().warning(
                    "Could not send resource pack: "
                            + exception.getMessage()
            );
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        plugin.getBackpackVisuals().unequip(event.getPlayer());
    }
}
