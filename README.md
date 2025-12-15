# NoDespawn Plugin

A powerful Minecraft plugin for **Paper 1.21.x** servers that prevents configured items and mobs from despawning.

## Features

✅ **Item Protection** - Prevent valuable items from despawning  
✅ **Mob Protection** - Keep important mobs from despawning naturally  
✅ **Multi-World Support** - Configure per-world settings  
✅ **Easy Configuration** - Simple YAML-based configuration  
✅ **Permission System** - Admin-only command access  
✅ **Debug Mode** - Detailed logging for troubleshooting  

## Installation

1. Download the plugin JAR file
2. Place it in your server's `plugins` folder
3. Restart your server
4. Configure the plugin using `config.yml`

## Configuration

The plugin creates a `config.yml` file with the following structure:

```yaml
settings:
  enabled: true
  enabled-worlds:
    - "world"
    - "world_nether"
    - "world_the_end"
  debug: false

protected-items:
  - DIAMOND
  - EMERALD
  - NETHERITE_INGOT
  - ENCHANTED_GOLDEN_APPLE

protected-mobs:
  - VILLAGER
  - IRON_GOLEM
  - HORSE
  - CAT
```

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/nodespawn reload` | Reload the plugin configuration | `nodespawn.admin` |
| `/nodespawn info` | Show plugin status and info | `nodespawn.admin` |
| `/nodespawn help` | Display help message | `nodespawn.admin` |

**Aliases**: `/nd`

## Permissions

- `nodespawn.admin` - Access to all plugin commands (default: OP)

## Building

This plugin uses **Maven** and requires **Java 21**:

```bash
mvn clean package
```

The compiled JAR will be available in the `target` folder.

## Requirements

- **Minecraft Version**: 1.21.x
- **Server Software**: Paper (recommended) or Spigot
- **Java Version**: 21+

## Author

**melut** - [GitHub](https://github.com/amhunter1)

## License

This project is open source. Feel free to contribute!

---

*Made with ❤️ for the Minecraft community*