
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

    // Display the message when a command genuinely does not exist.
    @EventHandler
    public void onUnknownCommand(UnknownCommandEvent event) {
        if (!(event.getSender() instanceof Player player)) {
            return;
        }

        // Hide the default unknown-command message.
        event.message(null);

        showError(player);
    }

    // Send the error to chat and the action bar, and play the sound.
    private void showError(Player player) {
        // Message above the hotbar.
        player.sendActionBar(ERROR_MESSAGE);

        // Message in chat.
        player.sendMessage(ERROR_MESSAGE);

        player.playSound(
                player.getLocation(),
                Sound.ENTITY_VILLAGER_NO,
                1.0f,
                1.0f
        );
    }
}