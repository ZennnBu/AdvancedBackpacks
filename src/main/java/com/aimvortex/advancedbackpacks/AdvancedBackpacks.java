
package com.aimvortex.advancedbackpacks;

import org.bukkit.plugin.java.JavaPlugin;

public final class AdvancedBackpacks extends JavaPlugin {

    private static AdvancedBackpacks instance;

    private BackpackManager backpackManager;
    private BackpackItem backpackItem;
    private BackpackVisuals backpackVisuals;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        backpackManager = new BackpackManager(this);
        backpackItem = new BackpackItem(this);
        backpackVisuals = new BackpackVisuals(this);

        getServer().getPluginManager().registerEvents(
                new BackpackListener(this), this
        );

        getLogger().info("AdvancedBackpacks enabled!");
        getLogger().info("Storage and visual systems initialized!");
    }

    @Override
    public void onDisable() {
        if (backpackVisuals != null) {
            backpackVisuals.removeAll();
        }

        getLogger().info("AdvancedBackpacks disabled!");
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
}
