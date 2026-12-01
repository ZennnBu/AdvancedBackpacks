
package com.aimvortex.advancedbackpacks;

import org.bukkit.plugin.java.JavaPlugin;

public final class AdvancedBackpacks extends JavaPlugin {

    private static AdvancedBackpacks instance;
    private BackpackManager backpackManager;
    private BackpackItem backpackItem;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        backpackManager = new BackpackManager(this);
        backpackItem = new BackpackItem(this);

        getServer().getPluginManager().registerEvents(
                new BackpackListener(this), this
        );

        getLogger().info("AdvancedBackpacks enabled!");
    }

    @Override
    public void onDisable() {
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
}
