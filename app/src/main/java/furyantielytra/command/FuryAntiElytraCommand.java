package furyantielytra.command;

import furyantielytra.FuryAntiElytra;
import furyantielytra.MessageUtils;
import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class FuryAntiElytraCommand implements BasicCommand {

    private final FuryAntiElytra plugin;

    public FuryAntiElytraCommand(FuryAntiElytra plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(@NotNull CommandSourceStack source, @NotNull String[] args) {
        CommandSender sender = source.getSender();

        if (args.length == 0) {
            sendHelp(sender);
            return;
        }

        String subCommand = args[0].toLowerCase();
        switch (subCommand) {
            case "reload" -> handleReload(sender);
            case "status" -> handleStatus(sender);
            default -> sendHelp(sender);
        }
    }

    private void handleReload(CommandSender sender) {
        plugin.reloadConfig();
        sender.sendMessage(MessageUtils.format("&a[FuryAntiElytra] Configuración recargada con éxito."));
    }

    private void handleStatus(CommandSender sender) {
        boolean enabled = plugin.getConfig().getBoolean("enabled", true);
        boolean useBypass = plugin.getConfig().getBoolean("use-bypass-permission", true);
        List<String> blockedWorlds = plugin.getConfig().getStringList("blocked-worlds");

        sender.sendMessage(MessageUtils.format("&e=== FuryAntiElytra Status ==="));
        sender.sendMessage(MessageUtils.format("&7Globaly enabled: " + (enabled ? "&aSí" : "&cNo")));
        sender.sendMessage(MessageUtils.format("&7Use bypass permission: " + (useBypass ? "&aSí" : "&cNo")));
        sender.sendMessage(MessageUtils.format("&7Blocked worlds: &b" + String.join(", ", blockedWorlds)));
    }

    private void sendHelp(CommandSender sender) {
        sender.sendMessage(MessageUtils.format("&e=== FuryAntiElytra Commands ==="));
        sender.sendMessage(MessageUtils.format("&b/furyantielytra reload &7- Reload the plugin configuration."));
        sender.sendMessage(MessageUtils.format("&b/furyantielytra status &7- Show the plugin status and blocked worlds."));
    }

    @Override
    public @NotNull Collection<String> suggest(@NotNull CommandSourceStack source, @NotNull String[] args) {
        if (args.length == 1) {
            List<String> completions = new ArrayList<>();
            String input = args[0].toLowerCase();
            if ("reload".startsWith(input)) completions.add("reload");
            if ("status".startsWith(input)) completions.add("status");
            return completions;
        }

        return List.of();
    }

    @Override
    public boolean canUse(@NotNull CommandSender sender) {
        return sender.hasPermission("furyantielytra.admin");
    }
}
