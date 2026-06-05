package furyantielytra;

import furyantielytra.command.FuryAntiElytraCommand;
import furyantielytra.listener.ElytraListener;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class FuryAntiElytra extends JavaPlugin {

    private ElytraListener elytraListener;

    @Override
    public void onEnable() {
        // Save default config.yml if not exists
        saveDefaultConfig();

        // Register event listener
        elytraListener = new ElytraListener(this);
        getServer().getPluginManager().registerEvents(elytraListener, this);

        // Register command executor dynamically using Paper's LifecycleEventManager
        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            final Commands commands = event.registrar();
            commands.register(
                "furyantielytra",
                "Control the FuryAntiElytra plugin.",
                List.of("fae", "antielytra"),
                new FuryAntiElytraCommand(this)
            );
        });

        getLogger().info("FuryAntiElytra are activated.");
    }

    @Override
    public void onDisable() {
        getLogger().info("FuryAntiElytra are deactivated.");
    }
}
