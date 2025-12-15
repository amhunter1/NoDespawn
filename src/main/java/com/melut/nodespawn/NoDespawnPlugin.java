package com.melut.nodespawn;

import com.melut.nodespawn.config.ConfigManager;
import com.melut.nodespawn.commands.NoDespawnCommand;
import com.melut.nodespawn.listeners.DespawnListener;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * NoDespawn Plugin - Prevents configured items and mobs from despawning
 * 
 * @author melut
 * @version 1.0.0
 */
public class NoDespawnPlugin extends JavaPlugin {
    
    private static NoDespawnPlugin instance;
    private ConfigManager configManager;
    private DespawnListener despawnListener;
    
    @Override
    public void onEnable() {
        instance = this;
        
        // Initialize configuration
        this.configManager = new ConfigManager(this);
        configManager.loadConfig();
        
        // Register event listeners
        this.despawnListener = new DespawnListener(this);
        getServer().getPluginManager().registerEvents(despawnListener, this);
        
        // Register commands
        NoDespawnCommand commandHandler = new NoDespawnCommand(this);
        getCommand("nodespawn").setExecutor(commandHandler);
        getCommand("nodespawn").setTabCompleter(commandHandler);
        
        // Plugin startup message
        getLogger().info("NoDespawn plugin has been enabled!");
        getLogger().info("Protected items: " + configManager.getProtectedItems().size());
        getLogger().info("Protected mobs: " + configManager.getProtectedMobs().size());
        getLogger().info("Enabled worlds: " + configManager.getEnabledWorlds().size());
    }
    
    @Override
    public void onDisable() {
        getLogger().info("NoDespawn plugin has been disabled!");
    }
    
    /**
     * Get the plugin instance
     * @return NoDespawnPlugin instance
     */
    public static NoDespawnPlugin getInstance() {
        return instance;
    }
    
    /**
     * Get the configuration manager
     * @return ConfigManager instance
     */
    public ConfigManager getConfigManager() {
        return configManager;
    }
    
    /**
     * Get the despawn listener
     * @return DespawnListener instance
     */
    public DespawnListener getDespawnListener() {
        return despawnListener;
    }
    
    /**
     * Reload the plugin configuration
     */
    public void reloadPluginConfig() {
        reloadConfig();
        configManager.loadConfig();
        getLogger().info("Configuration reloaded successfully!");
    }
}