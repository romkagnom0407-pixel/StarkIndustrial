package ru.starkindustrial;

import org.bukkit.plugin.java.JavaPlugin;

public final class StarkIndustrialPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        getLogger().info("Stark Industrial включён.");
        getLogger().info("Версия плагина: " + getDescription().getVersion());
    }

    @Override
    public void onDisable() {
        getLogger().info("Stark Industrial выключен.");
    }
}
