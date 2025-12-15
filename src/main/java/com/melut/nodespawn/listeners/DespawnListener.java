package com.melut.nodespawn.listeners;

import com.melut.nodespawn.NoDespawnPlugin;
import com.melut.nodespawn.config.ConfigManager;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.entity.ItemDespawnEvent;

/**
 * Handles despawn events for items and mobs
 * 
 * @author melut
 */
public class DespawnListener implements Listener {
    
    private final NoDespawnPlugin plugin;
    private final ConfigManager configManager;
    
    public DespawnListener(NoDespawnPlugin plugin) {
        this.plugin = plugin;
        this.configManager = plugin.getConfigManager();
    }
    
    /**
     * Handle item despawn events
     * Cancel despawn for protected items
     */
    @EventHandler(priority = EventPriority.HIGH)
    public void onItemDespawn(ItemDespawnEvent event) {
        // Check if plugin is enabled
        if (!configManager.isEnabled()) {
            return;
        }
        
        Item item = event.getEntity();
        String worldName = item.getWorld().getName();
        
        // Check if plugin is enabled in this world
        if (!configManager.isEnabledInWorld(worldName)) {
            configManager.debug("Plugin disabled in world: " + worldName);
            return;
        }
        
        // Check if item type is protected
        if (configManager.isItemProtected(item.getItemStack().getType())) {
            event.setCancelled(true);
            configManager.debug("Prevented despawn of " + item.getItemStack().getType() + 
                               " in world " + worldName + " at " + item.getLocation());
        }
    }
    
    /**
     * Handle entity spawn events for mobs
     * Set protected mobs to be persistent (won't despawn naturally)
     */
    @EventHandler(priority = EventPriority.HIGH)
    public void onEntitySpawn(EntitySpawnEvent event) {
        // Check if plugin is enabled
        if (!configManager.isEnabled()) {
            return;
        }
        
        Entity entity = event.getEntity();
        String worldName = entity.getWorld().getName();
        
        // Check if plugin is enabled in this world
        if (!configManager.isEnabledInWorld(worldName)) {
            return;
        }
        
        // Only handle living entities
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        
        LivingEntity livingEntity = (LivingEntity) entity;
        
        // Check if mob type is protected
        if (configManager.isMobProtected(entity.getType())) {
            // Set entity to be persistent (won't despawn naturally)
            livingEntity.setPersistent(true);
            livingEntity.setRemoveWhenFarAway(false);
            
            configManager.debug("Made " + entity.getType() + " persistent in world " + 
                               worldName + " at " + entity.getLocation());
        }
    }
    
    /**
     * Alternative handler for creature spawn events
     * This provides more specific handling for creature spawning
     */
    @EventHandler(priority = EventPriority.HIGH)
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        // Check if plugin is enabled
        if (!configManager.isEnabled()) {
            return;
        }
        
        LivingEntity entity = event.getEntity();
        String worldName = entity.getWorld().getName();
        
        // Check if plugin is enabled in this world
        if (!configManager.isEnabledInWorld(worldName)) {
            return;
        }
        
        // Check if mob type is protected
        if (configManager.isMobProtected(entity.getType())) {
            // Set entity to be persistent (won't despawn naturally)
            entity.setPersistent(true);
            entity.setRemoveWhenFarAway(false);
            
            configManager.debug("Made creature " + entity.getType() + " persistent in world " + 
                               worldName + " at " + entity.getLocation() + 
                               " (spawn reason: " + event.getSpawnReason() + ")");
        }
    }
}