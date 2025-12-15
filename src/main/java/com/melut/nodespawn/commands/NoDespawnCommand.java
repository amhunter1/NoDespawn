package com.melut.nodespawn.commands;

import com.melut.nodespawn.NoDespawnPlugin;
import com.melut.nodespawn.config.ConfigManager;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Handles /nodespawn commands
 * 
 * @author melut
 */
public class NoDespawnCommand implements CommandExecutor, TabCompleter {
    
    private final NoDespawnPlugin plugin;
    private final ConfigManager configManager;
    
    private static final String PREFIX = ChatColor.GOLD + "[NoDespawn] " + ChatColor.RESET;
    private static final String NO_PERMISSION = PREFIX + ChatColor.RED + "You don't have permission to use this command!";
    private static final String RELOAD_SUCCESS = PREFIX + ChatColor.GREEN + "Configuration reloaded successfully!";
    private static final String INVALID_COMMAND = PREFIX + ChatColor.RED + "Invalid command! Use: /nodespawn reload";
    
    public NoDespawnCommand(NoDespawnPlugin plugin) {
        this.plugin = plugin;
        this.configManager = plugin.getConfigManager();
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        // Check permission
        if (!sender.hasPermission("nodespawn.admin")) {
            sender.sendMessage(NO_PERMISSION);
            return true;
        }
        
        // No arguments - show help
        if (args.length == 0) {
            showHelp(sender);
            return true;
        }
        
        // Handle subcommands
        String subCommand = args[0].toLowerCase();
        
        switch (subCommand) {
            case "reload":
                handleReload(sender);
                break;
            case "help":
                showHelp(sender);
                break;
            case "info":
            case "status":
                showInfo(sender);
                break;
            default:
                sender.sendMessage(INVALID_COMMAND);
                break;
        }
        
        return true;
    }
    
    /**
     * Handle reload command
     */
    private void handleReload(CommandSender sender) {
        try {
            plugin.reloadPluginConfig();
            sender.sendMessage(RELOAD_SUCCESS);
            
            // Send additional info if debug mode is enabled
            if (configManager.isDebugMode()) {
                sender.sendMessage(PREFIX + ChatColor.YELLOW + "Debug mode is enabled - check console for detailed logs");
            }
            
            // Show summary
            sender.sendMessage(PREFIX + ChatColor.AQUA + "Protected items: " + configManager.getProtectedItems().size());
            sender.sendMessage(PREFIX + ChatColor.AQUA + "Protected mobs: " + configManager.getProtectedMobs().size());
            sender.sendMessage(PREFIX + ChatColor.AQUA + "Enabled worlds: " + 
                (configManager.getEnabledWorlds().isEmpty() ? "All worlds" : configManager.getEnabledWorlds().size()));
            
        } catch (Exception e) {
            sender.sendMessage(PREFIX + ChatColor.RED + "Error reloading configuration: " + e.getMessage());
            plugin.getLogger().severe("Error reloading configuration: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Show plugin information and status
     */
    private void showInfo(CommandSender sender) {
        sender.sendMessage(PREFIX + ChatColor.GOLD + "=== NoDespawn Plugin Info ===");
        sender.sendMessage(PREFIX + ChatColor.YELLOW + "Version: " + plugin.getDescription().getVersion());
        sender.sendMessage(PREFIX + ChatColor.YELLOW + "Author: " + plugin.getDescription().getAuthors().get(0));
        sender.sendMessage(PREFIX + ChatColor.YELLOW + "Status: " + 
            (configManager.isEnabled() ? ChatColor.GREEN + "Enabled" : ChatColor.RED + "Disabled"));
        sender.sendMessage(PREFIX + ChatColor.YELLOW + "Debug Mode: " + 
            (configManager.isDebugMode() ? ChatColor.GREEN + "On" : ChatColor.RED + "Off"));
        
        sender.sendMessage(PREFIX + ChatColor.AQUA + "Protected Items: " + configManager.getProtectedItems().size());
        sender.sendMessage(PREFIX + ChatColor.AQUA + "Protected Mobs: " + configManager.getProtectedMobs().size());
        
        if (configManager.getEnabledWorlds().isEmpty()) {
            sender.sendMessage(PREFIX + ChatColor.AQUA + "Enabled Worlds: All worlds");
        } else {
            sender.sendMessage(PREFIX + ChatColor.AQUA + "Enabled Worlds: " + String.join(", ", configManager.getEnabledWorlds()));
        }
    }
    
    /**
     * Show help message
     */
    private void showHelp(CommandSender sender) {
        sender.sendMessage(PREFIX + ChatColor.GOLD + "=== NoDespawn Commands ===");
        sender.sendMessage(PREFIX + ChatColor.YELLOW + "/nodespawn reload" + ChatColor.WHITE + " - Reload the plugin configuration");
        sender.sendMessage(PREFIX + ChatColor.YELLOW + "/nodespawn info" + ChatColor.WHITE + " - Show plugin information and status");
        sender.sendMessage(PREFIX + ChatColor.YELLOW + "/nodespawn help" + ChatColor.WHITE + " - Show this help message");
        sender.sendMessage(PREFIX + ChatColor.GRAY + "Aliases: /nd");
    }
    
    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        // Check permission for tab completion
        if (!sender.hasPermission("nodespawn.admin")) {
            return Collections.emptyList();
        }
        
        if (args.length == 1) {
            List<String> completions = new ArrayList<>();
            String input = args[0].toLowerCase();
            
            List<String> subCommands = List.of("reload", "help", "info", "status");
            
            for (String subCommand : subCommands) {
                if (subCommand.startsWith(input)) {
                    completions.add(subCommand);
                }
            }
            
            return completions;
        }
        
        return Collections.emptyList();
    }
}