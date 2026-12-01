
package com.aimvortex.advancedbackpacks;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BackpackVisuals {

    private final AdvancedBackpacks plugin;

    private final Map<UUID, ItemDisplay> displays = new HashMap<>();
    private final Map<UUID, BukkitTask> tasks = new HashMap<>();

    public BackpackVisuals(AdvancedBackpacks plugin) {
        this.plugin = plugin;
    }

    public void equip(Player player) {
        unequip(player);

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
                player.getLocation(),
                ItemDisplay.class,
                entity -> {
                    entity.setItemStack(backpackModel);
                    entity.setItemDisplayTransform(
                            ItemDisplay.ItemDisplayTransform.FIXED
                    );

                    entity.setTransformation(
                            new Transformation(
                                    new Vector3f(0, 0, 0),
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

        UUID uuid = player.getUniqueId();
        displays.put(uuid, display);

        BukkitTask task = plugin.getServer().getScheduler()
                .runTaskTimer(plugin, () -> {
                    if (!player.isOnline()
                            || !display.isValid()
                            || !player.isValid()) {
                        unequip(player);
                        return;
                    }

                    Vector direction = player.getLocation()
                            .getDirection()
                            .setY(0);

                    if (direction.lengthSquared() > 0) {
                        direction.normalize();
                    }

                    Location backLocation = player.getLocation().clone()
                            .add(direction.multiply(-0.35))
                            .add(0, 0.25, 0);

                    backLocation.setPitch(0);

                    display.teleport(backLocation);
                }, 1L, 1L);

        tasks.put(uuid, task);
    }

    public void unequip(Player player) {
        UUID uuid = player.getUniqueId();

        BukkitTask task = tasks.remove(uuid);

        if (task != null) {
            task.cancel();
        }

        ItemDisplay display = displays.remove(uuid);

        if (display != null && display.isValid()) {
            display.remove();
        }
    }

    public void removeAll() {
        for (BukkitTask task : tasks.values()) {
            task.cancel();
        }

        tasks.clear();

        for (ItemDisplay display : displays.values()) {
            if (display.isValid()) {
                display.remove();
            }
        }

        displays.clear();
    }
}
