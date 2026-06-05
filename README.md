# FuryAntiElytra

[Leer en Español (README_ES.md)](README_ES.md)

**FuryAntiElytra** is a modern and lightweight base plugin for Minecraft Paper (and forks like Purpur) designed to restrict and disable Elytra flight in specific worlds.

It is built utilizing modern PaperMC APIs, compiles under **Java 25**, and supports dynamic command registration via Brigadier lifecycle events.

---

## Features

- **Per-World Elytra Restriction**: Cancels and prevents Elytra gliding in real-time within configured worlds.
- **Advanced Color Support (Adventure/MiniMessage)**: Supports both traditional legacy ampersand codes (e.g., `&c`) and modern Adventure MiniMessage tags (e.g., `<red>Message</red>`) in configuration messages.
- **Spam Prevention**: Warns players using a built-in 2-second message cooldown to avoid chat flooding.
- **Bypass Permission**: Allows granting exceptions (`furyantielytra.bypass`) to specific players so they can glide anywhere.
- **Modern Command System**: Registers command structures dynamically during startup using Paper's `LifecycleEventManager` and `BasicCommand` classes, offering native autocompletion.

---

## Requirements

- **Server**: PaperMC, Purpur, or any other fork compatible with version **26.1.2** or higher.
- **Java**: Version **25** (Eclipse Temurin recommended).

---

## Installation & Compilation

1. Clone or download this project repository.
2. Open your terminal in the project's root directory.
3. Compile the code using the Gradle wrapper:
   ```bash
   ./gradlew build
   ```
4. The compiled JAR artifact will be generated at:
   `app/build/libs/FuryAntiElytra.jar`
5. Copy `FuryAntiElytra.jar` into your server's `plugins/` directory and restart/reload the server.

---

## Configuration (`config.yml`)

The configuration file is automatically created at `plugins/FuryAntiElytra/config.yml` when the server starts up for the first time:

```yaml
# FuryAntiElytra Configuration

# Global toggle to enable/disable the plugin
enabled: true

# Whether to respect the bypass permission (furyantielytra.bypass)
use-bypass-permission: true

# Message sent to the player when their Elytra flight is canceled.
# You can use standard color codes (e.g. &c) or modern MiniMessage tags (e.g. <red>Text</red>).
# Leave it empty to send no message.
deny-message: "&c[FuryAntiElytra] The use of Elytra is disabled in this world!"

# List of world names where Elytra flight is forbidden.
# Case-sensitive. If a world is listed here and the plugin is enabled, players cannot fly.
blocked-worlds:
  - world
```

---

## Commands & Permissions

### Commands
- `/furyantielytra reload` (Aliases: `/fae reload`, `/antielytra reload`) - Reloads the plugin configuration from disk.
- `/furyantielytra status` (Aliases: `/fae status`, `/antielytra status`) - Displays the current plugin state and configured blocked worlds.

### Permissions
- `furyantielytra.admin`: Grants access to the `/furyantielytra` commands (`reload` and `status`). *Default: OP*.
- `furyantielytra.bypass`: Allows using Elytra in blocked worlds if `use-bypass-permission` is set to true. *Default: false*.
