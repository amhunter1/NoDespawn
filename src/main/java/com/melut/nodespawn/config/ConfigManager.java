package com.melut.nodespawn.config;

import com.melut.nodespawn.NoDespawnPlugin;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.EntityType;

import java.util.*;
import java.util.logging.Level;

/**
 * Manages plugin configuration and provides access to config values
 * 
 * @author melut
 */
public class ConfigManager {
    
    private final NoDespawnPlugin plugin;
    private FileConfiguration config;
    
    private boolean enabled;
    private boolean debugMode;
    private Set<String> enabledWorlds;
    private Set<Material> protectedItems;
    private Set<EntityType> protectedMobs;
    
    public ConfigManager(NoDespawnPlugin plugin) {
        this.plugin = plugin;
        this.enabledWorlds = new HashSet<>();
        this.protectedItems = new HashSet<>();
        this.protectedMobs = new HashSet<>();
    }
    
    /**
     * Load configuration from config.yml
     */
    public void loadConfig() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
        config = plugin.getConfig();
        
        // Load settings
        enabled = config.getBoolean("settings.enabled", true);
        debugMode = config.getBoolean("settings.debug", false);
        
        // Load enabled worlds
        loadEnabledWorlds();
        
        // Load protected items
        loadProtectedItems();
        
        // Load protected mobs
        loadProtectedMobs();
        
        if (debugMode) {
            plugin.getLogger().info("Configuration loaded:");
            plugin.getLogger().info("- Enabled: " + enabled);
            plugin.getLogger().info("- Debug mode: " + debugMode);
            plugin.getLogger().info("- Enabled worlds: " + enabledWorlds.size());
            plugin.getLogger().info("- Protected items: " + protectedItems.size());
            plugin.getLogger().info("- Protected mobs: " + protectedMobs.size());
        }
    }
    
    /**
     * Load enabled worlds from config
     */
    private void loadEnabledWorlds() {
        enabledWorlds.clear();
        List<String> worldsList = config.getStringList("settings.enabled-worlds");
        
        if (worldsList.isEmpty()) {
            // If no worlds specified, enable in all worlds
            if (debugMode) {
                plugin.getLogger().info("No specific worlds configured - enabling in all worlds");
            }
        } else {
            enabledWorlds.addAll(worldsList);
            if (debugMode) {
                plugin.getLogger().info("Enabled in worlds: " + enabledWorlds);
            }
        }
    }
    
    /**
     * Load protected items from config
     */
    private void loadProtectedItems() {
        protectedItems.clear();
        List<String> itemsList = config.getStringList("protected-items");
        
        for (String itemName : itemsList) {
            try {
                Material material = Material.valueOf(itemName.toUpperCase());
                protectedItems.add(material);
            } catch (IllegalArgumentException e) {
                plugin.getLogger().warning("Invalid item material: " + itemName);
            }
        }
        
        if (debugMode) {
            plugin.getLogger().info("Protected items loaded: " + protectedItems.size());
        }
    }
    
    /**
     * Load protected mobs from config
     */
    private void loadProtectedMobs() {
        protectedMobs.clear();
        List<String> mobsList = config.getStringList("protected-mobs");
        
        for (String mobName : mobsList) {
            try {
                EntityType entityType = EntityType.valueOf(mobName.toUpperCase());
                protectedMobs.add(entityType);
            } catch (IllegalArgumentException e) {
                plugin.getLogger().warning("Invalid entity type: " + mobName);
            }
        }
        
        if (debugMode) {
            plugin.getLogger().info("Protected mobs loaded: " + protectedMobs.size());
        }
    }
    
    /**
     * Check if the plugin is enabled globally
     * @return true if enabled
     */
    public boolean isEnabled() {
        return enabled;
    }
    
    /**
     * Check if debug mode is enabled
     * @return true if debug mode is enabled
     */
    public boolean isDebugMode() {
        return debugMode;
    }
    
    /**
     * Check if the plugin is enabled in the specified world
     * @param worldName the world name to check
     * @return true if enabled in the world
     */
    public boolean isEnabledInWorld(String worldName) {
        if (!enabled) return false;
        
        // If no specific worlds are configured, enable in all worlds
        if (enabledWorlds.isEmpty()) {
            return true;
        }
        
        return enabledWorlds.contains(worldName);
    }
    
    /**
     * Check if an item is protected from despawning
     * @param material the item material to check
     * @return true if the item is protected
     */
    public boolean isItemProtected(Material material) {
        return protectedItems.contains(material);
    }
    
    /**
     * Check if a mob is protected from despawning
     * @param entityType the entity type to check
     * @return true if the mob is protected
     */
    public boolean isMobProtected(EntityType entityType) {
        return protectedMobs.contains(entityType);
    }
    
    /**
     * Get the set of enabled worlds
     * @return Set of world names
     */
    public Set<String> getEnabledWorlds() {
        return new HashSet<>(enabledWorlds);
    }
    
    /**
     * Get the set of protected items
     * @return Set of Material types
     */
    public Set<Material> getProtectedItems() {
        return new HashSet<>(protectedItems);
    }
    
    /**
     * Get the set of protected mobs
     * @return Set of EntityType types
     */
    public Set<EntityType> getProtectedMobs() {
        return new HashSet<>(protectedMobs);
    }
    
    /**
     * Log debug message if debug mode is enabled
     * @param message the message to log
     */
    public void debug(String message) {
        if (debugMode) {
            plugin.getLogger().log(Level.INFO, "[DEBUG] " + message);
        }
    }
}