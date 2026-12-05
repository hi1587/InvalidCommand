
package me.darboy.invalidcommand;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.command.UnknownCommandEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class InvalidCommand extends JavaPlugin implements Listener {

    private static final Component ERROR_MESSAGE =
            Component.text("This command does not exist", NamedTextColor.RED);

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("InvalidCommand has been enabled!");
    }

    @EventHandler
    public void onUnknownCommand(UnknownCommandEvent event) {
        if (!(event.getSender() instanceof Player player)) {
            return;
        }

        event.message(null);

        showError(player);
    }

    private void showError(Player player) {
        player.sendActionBar(ERROR_MESSAGE);

        player.sendMessage(ERROR_MESSAGE);

        player.playSound(
                player.getLocation(),
                Sound.ENTITY_VILLAGER_NO,
                1.0f,
                1.0f
        );
    }
}
