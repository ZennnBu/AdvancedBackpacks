
package com.aimvortex.advancedbackpacks;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.Transformation;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BackpackVisuals {

    private final AdvancedBackpacks plugin;
    private final Map<UUID, ItemDisplay> displays = new HashMap<>();

    public BackpackVisuals(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    public void equip(Player player) {
        unequip(player);

        Location location = player.getLocation();

        ItemStack backpackModel = new ItemStack(Material.CHEST);
        ItemMeta meta = backpackModel.getItemMeta();

        if (meta != null) {
            meta.setCustomModelData(
                    plugin.getConfig().getInt(
                            "backpack.custom-model-data", 10001
                    )
            );
            backpackModel.setItemMeta(meta);
        }

        ItemDisplay display = player.getWorld().spawn(
                location,
                ItemDisplay.class,
                entity -> {
                    entity.setItemStack(backpackModel);
                    entity.setItemDisplayTransform(
                            ItemDisplay.ItemDisplayTransform.FIXED
                    );

                    entity.setTransformation(
                            new Transformation(
                                    new Vector3f(0, -0.45f, 0.25f),
                                    new Quaternionf(),
                                    new Vector3f(0.7f, 0.7f, 0.7f),
                                    new Quaternionf()
                            )
                    );

                    entity.setPersistent(false);
                    entity.setInvulnerable(true);
                    entity.setGravity(false);
                    entity.setSilent(true);
                }
        );

        if (player.addPassenger(display)) {
            displays.put(player.getUniqueId(), display);
        } else {
            display.remove();
            plugin.getLogger().warning(
                    "Could not attach backpack to " + player.getName()
            );
        }
    }

    public void unequip(Player player) {
        ItemDisplay display = displays.remove(player.getUniqueId());

        if (display != null && display.isValid()) {
            display.remove();
        }
    }

    public void removeAll() {
        for (ItemDisplay display : displays.values()) {
            if (display.isValid()) {
                display.remove();
            }
        }

        displays.clear();
    }
}
