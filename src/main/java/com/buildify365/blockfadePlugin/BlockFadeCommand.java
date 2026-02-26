package com.buildify365.blockfadePlugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class BlockFadeCommand implements CommandExecutor {

    private final BlockfadePlugin plugin;

    public BlockFadeCommand(BlockfadePlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Component.text("Usage: /blockfade <on|off>")
                .color(NamedTextColor.YELLOW));
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "on" -> {
                plugin.setFadeEnabled(true);
                sender.sendMessage(Component.text("BlockFade has been enabled!")
                    .color(NamedTextColor.GREEN));
            }
            case "off" -> {
                plugin.setFadeEnabled(false);
                sender.sendMessage(Component.text("BlockFade has been disabled!")
                    .color(NamedTextColor.RED));
            }
            default -> sender.sendMessage(Component.text("Usage: /blockfade <on|off>")
                .color(NamedTextColor.YELLOW));
        }
        return true;
    }
}
