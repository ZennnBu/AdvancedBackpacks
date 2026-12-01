
package com.aimvortex.advancedbackpacks;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.command.PluginCommand;

public final class AdvancedBackpacks extends JavaPlugin {

    private static AdvancedBackpacks instance;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        getLogger().info("AdvancedBackpacks enabled!");
        getLogger().info("Wearable Backpack System loading...");
    }

    @Override
    public void onDisable() {
        getLogger().info("AdvancedBackpacks disabled!");
    }

    public static AdvancedBackpacks getInstance() {
        return instance;
    }
}
