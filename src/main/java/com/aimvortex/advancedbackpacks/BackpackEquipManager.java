
package com.aimvortex.advancedbackpacks;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BackpackEquipManager {

    private final BackpackVisuals visuals;
    private final AdvancedBackpacks plugin;
    private final Map<UUID, ItemStack> equipped = new HashMap<>();
    private final File folder;

    public BackpackEquipManager(BackpackVisuals visuals) {
        this.visuals = visuals;
        this.plugin = AdvancedBackpacks.getInstance();

        this.folder = new File(
                plugin.getDataFolder(),
                "equipped"
        );

        if (!folder.exists()) {
            folder.mkdirs();
        }
    }

    public boolean equip(Player player, ItemStack backpack) {
        UUID uuid = player.getUniqueId();

        if (backpack == null || hasBackpack(player)) {
            return false;
        }

        if (!plugin.getBackpackItem().isBackpack(backpack)
                || !plugin.getBackpackItem().isOwner(backpack, player)) {
            return false;
        }

        ItemStack savedItem = backpack.clone();

        if (!save(uuid, savedItem)) {
            return false;
        }

        equipped.put(uuid, savedItem);
        visuals.equip(player);

        return true;
    }

    public ItemStack unequip(Player player) {
        UUID uuid = player.getUniqueId();
        ItemStack backpack = equipped.get(uuid);

        if (backpack == null) {
            return null;
        }

        if (!deleteSaved(uuid)) {
            return null;
        }

        equipped.remove(uuid);
        visuals.unequip(player);

        return backpack.clone();
    }

    public boolean hasBackpack(Player player) {
        return equipped.containsKey(player.getUniqueId());
    }

    public void load(Player player) {
        UUID uuid = player.getUniqueId();
        File file = getFile(uuid);

        if (!file.exists()) {
            return;
        }

        YamlConfiguration data =
                YamlConfiguration.loadConfiguration(file);

        ItemStack backpack = data.getItemStack("backpack");

        if (backpack == null
                || !plugin.getBackpackItem().isBackpack(backpack)
                || !plugin.getBackpackItem().isOwner(backpack, player)) {
            plugin.getLogger().warning(
                    "Invalid equipped backpack data for " + player.getName()
            );
            return;
        }

        equipped.put(uuid, backpack.clone());
        visuals.equip(player);
    }

    private boolean save(UUID uuid, ItemStack backpack) {
        File file = getFile(uuid);
        YamlConfiguration data = new YamlConfiguration();

        data.set("backpack", backpack);

        try {
            data.save(file);
            return true;
        } catch (IOException exception) {
            plugin.getLogger().severe(
                    "Could not save equipped backpack for " + uuid
            );
            exception.printStackTrace();
            return false;
        }
    }

    private boolean deleteSaved(UUID uuid) {
        File file = getFile(uuid);

        if (!file.exists() || file.delete()) {
            return true;
        }

        plugin.getLogger().warning(
                "Could not delete equipped backpack data for " + uuid
        );

        return false;
    }

    private File getFile(UUID uuid) {
        return new File(folder, uuid + ".yml");
    }

    public void clear() {
        equipped.clear();
    }
}
