package furyantielytra.listener;

import furyantielytra.FuryAntiElytra;
import furyantielytra.MessageUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class ElytraListener implements Listener {

    private final FuryAntiElytra plugin;
    private final Map<UUID, Long> cooldowns = new HashMap<>();

    public ElytraListener(FuryAntiElytra plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEntityToggleGlide(EntityToggleGlideEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        // We only care if the player is trying to START gliding
        if (!event.isGliding()) {
            return;
        }

        if (shouldBlockElytra(player)) {
            event.setCancelled(true);
            sendDenyMessage(player);
        }
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        
        // Fallback: if they are somehow gliding when they shouldn't be, force stop it
        if (player.isGliding() && shouldBlockElytra(player)) {
            player.setGliding(false);
            sendDenyMessage(player);
        }
    }

    @EventHandler
    public void onPlayerChangedWorld(PlayerChangedWorldEvent event) {
        Player player = event.getPlayer();

        // If they enter a new world gliding and it's blocked, stop them
        if (player.isGliding() && shouldBlockElytra(player)) {
            player.setGliding(false);
            sendDenyMessage(player);
        }
    }

    /**
     * Checks if Elytra flight should be blocked for the given player.
     */
    private boolean shouldBlockElytra(Player player) {
        // 1. Is the plugin enabled?
        if (!plugin.getConfig().getBoolean("enabled", true)) {
            return false;
        }

        // 2. Is the player in a blocked world?
        String worldName = player.getWorld().getName();
        List<String> blockedWorlds = plugin.getConfig().getStringList("blocked-worlds");
        if (!blockedWorlds.contains(worldName)) {
            return false;
        }

        // 3. Does the player have the bypass permission?
        if (plugin.getConfig().getBoolean("use-bypass-permission", true)) {
            if (player.hasPermission("furyantielytra.bypass")) {
                return false;
            }
        }

        return true;
    }

    /**
     * Sends the configured deny message to the player with a 2-second cooldown to avoid chat spam.
     */
    private void sendDenyMessage(Player player) {
        long now = System.currentTimeMillis();
        long lastSent = cooldowns.getOrDefault(player.getUniqueId(), 0L);
        if (now - lastSent < 2000) {
            return;
        }

        String denyMsg = plugin.getConfig().getString("deny-message");
        if (denyMsg != null && !denyMsg.trim().isEmpty()) {
            player.sendMessage(MessageUtils.format(denyMsg));
        }

        cooldowns.put(player.getUniqueId(), now);
    }
}
