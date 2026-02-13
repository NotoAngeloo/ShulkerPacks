package me.angeloo.shulkerpacks;

import org.bukkit.plugin.java.JavaPlugin;

public final class ShulkerPacks extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getServer().getPluginManager().registerEvents(new ShulkerListener(this), this);
        getLogger().info("Shulkerpacks Enabled");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        getLogger().info("Shulkerpacks Disabled");
    }
}
