
package com.aimvortex.advancedbackpacks;

import org.bukkit.plugin.java.JavaPlugin;

public final class AdvancedBackpacks extends JavaPlugin {

    private static AdvancedBackpacks instance;

    private BackpackManager backpackManager;
    private BackpackItem backpackItem;
    private BackpackVisuals backpackVisuals;
    private BackpackEquipManager equipManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        backpackManager = new BackpackManager(this);
        backpackItem = new BackpackItem(this);
        backpackVisuals = new BackpackVisuals(this);
        equipManager = new BackpackEquipManager(backpackVisuals);

        getServer().getPluginManager().registerEvents(
                new BackpackListener(this), this
        );
        getServer().getPluginManager().registerEvents(
                new BackpackStorageListener(this), this
        );
        getServer().getPluginManager().registerEvents(
                new BackpackPlayerListener(this), this
        );
        getServer().getPluginManager().registerEvents(
                new BackpackDeathListener(this), this
        );
        getServer().getPluginManager().registerEvents(
                new BackpackSecurityListener(this), this
        );

        if (getCommand("backpack") != null) {
            getCommand("backpack").setExecutor(
                    new BackpackCommand(this)
            );
        }

        getLogger().info("AdvancedBackpacks enabled!");
    }

    @Override
    public void onDisable() {
        if (backpackVisuals != null) {
            backpackVisuals.removeAll();
        }

        if (equipManager != null) {
            equipManager.clear();
        }
    }

    public static AdvancedBackpacks getInstance() {
        return instance;
    }

    public BackpackManager getBackpackManager() {
        return backpackManager;
    }

    public BackpackItem getBackpackItem() {
        return backpackItem;
    }

    public BackpackVisuals getBackpackVisuals() {
        return backpackVisuals;
    }

    public BackpackEquipManager getEquipManager() {
        return equipManager;
    }
}
