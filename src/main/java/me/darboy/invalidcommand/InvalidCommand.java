/* Main Package */
package me.darboy.invalidcommand;

/* Adventure imports */

import java.util.List;
import java.util.Locale;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.command.UnknownCommandEvent;
import org.bukkit.plugin.java.JavaPlugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

/* main plugin */

public final class InvalidCommand extends JavaPlugin implements Listener, TabExecutor {

    private static final Component MISSING_ARGUMENTS_MESSAGE = Component
            .text("This command requires 1 or more arguments", NamedTextColor.RED);
    private static final Component ERROR_MESSAGE = Component.text("This command does not exist", NamedTextColor.RED);

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(this, this);
        if (getCommand("invalidcommand") == null) {
            getLogger().severe("Command 'invalidcommand' is missing from plugin.yml!");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        getCommand("invalidcommand").setExecutor(this);
        getLogger().info("InvalidCommand has been enabled!");
    }

    @EventHandler
    public void onUnknownCommand(UnknownCommandEvent event) {
        if (!(event.getSender() instanceof Player player)) {
            return;
        }

        String commandLine = event.getCommandLine().strip();

        if (commandLine.startsWith("/")) {
            commandLine = commandLine.substring(1);
        }

        String[] parts = commandLine.split("\\s+", 2);
        String commandName = parts[0];

        CommandMap commandMap = Bukkit.getCommandMap();
        boolean commandExists = commandMap.getCommand(commandName) != null;

        Component message = commandExists
                ? MISSING_ARGUMENTS_MESSAGE
                : ERROR_MESSAGE;

        event.message(null);

        if (getConfig().getBoolean("action-bar")) {
            player.sendActionBar(message);
        }

        if (getConfig().getBoolean("chat-message")) {
            player.sendMessage(message);
        }

        player.playSound(
                player.getLocation(),
                Sound.ENTITY_VILLAGER_NO,
                1.0f,
                1.0f);
    }

    /* command */

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage("Usage: /invalidcommand <reload|set>");
            return true;
        }

        switch (args[0].toLowerCase(Locale.ROOT)) {
            case "reload" -> {
                reloadConfig();
                sender.sendMessage("Config reloaded.");
            }
            case "set" -> {
                if (args.length < 3) {
                    sender.sendMessage("Usage: /invalidcommand set <action-bar|chat-message> <true|false>");
                    return true;
                }
                String key = args[1].toLowerCase(Locale.ROOT);
                if (!args[2].equalsIgnoreCase("true") &&
                        !args[2].equalsIgnoreCase("false")) {
                    sender.sendMessage("Value must be true or false.");
                    return true;
                }

                boolean value = Boolean.parseBoolean(args[2]);

                switch (key) {
                    case "action-bar" -> getConfig().set("action-bar", value);
                    case "chat-message" -> getConfig().set("chat-message", value);
                    default -> {
                        sender.sendMessage("Unknown key: " + key);
                        return true;
                    }
                }
                saveConfig();
                sender.sendMessage(key + " set to " + value);
            }
            default -> sender.sendMessage("Usage: /invalidcommand <reload|set>");
        }
        return true;
    }

    /* tab completioner */

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1) {
            return List.of("reload", "set");
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("set")) {
            return List.of("action-bar", "chat-message");
        }
        if (args.length == 3 && args[0].equalsIgnoreCase("set")) {
            return List.of("true", "false");
        }
        return List.of();
    }
}
