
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
    private final Map<UUID, ItemStack> equipped = new HashMap<>();
    private final File folder;

    public BackpackEquipManager(BackpackVisuals visuals) {
        this.visuals = visuals;
        this.folder = new File(
                AdvancedBackpacks.getInstance().getDataFolder(),
                "equipped"
        );

        if (!folder.exists()) {
            folder.mkdirs();
        }
    }

    public void equip(Player player, ItemStack backpack) {
        if (backpack == null || hasBackpack(player)) {
            return;
        }

        ItemStack savedItem = backpack.clone();
        equipped.put(player.getUniqueId(), savedItem);
        save(player.getUniqueId(), savedItem);

        visuals.equip(player);
    }

    public ItemStack unequip(Player player) {
        UUID uuid = player.getUniqueId();
        ItemStack backpack = equipped.remove(uuid);

        if (backpack == null) {
            return null;
        }

        deleteSaved(uuid);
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

        YamlConfiguration data = YamlConfiguration.loadConfiguration(file);
        ItemStack backpack = data.getItemStack("backpack");

        if (backpack == null) {
            return;
        }

        equipped.put(uuid, backpack);
        visuals.equip(player);
    }

    private void save(UUID uuid, ItemStack backpack) {
        File file = getFile(uuid);
        YamlConfiguration data = new YamlConfiguration();

        data.set("backpack", backpack);

        try {
            data.save(file);
        } catch (IOException exception) {
            AdvancedBackpacks.getInstance().getLogger()
                    .severe("Could not save equipped backpack for " + uuid);
            exception.printStackTrace();
        }
    }

    private void deleteSaved(UUID uuid) {
        File file = getFile(uuid);

        if (file.exists() && !file.delete()) {
            AdvancedBackpacks.getInstance().getLogger()
                    .warning("Could not delete equipped backpack data for " + uuid);
        }
    }

    private File getFile(UUID uuid) {
        return new File(folder, uuid + ".yml");
    }

    public void clear() {
        equipped.clear();
    }
}
