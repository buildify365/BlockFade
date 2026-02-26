package com.buildify365.blockfadePlugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.HashSet;
import java.util.Set;

public class BlockFadeListener implements Listener {

    private final BlockfadePlugin plugin;
    private final Set<Location> fadingBlocks = new HashSet<>();

    public BlockFadeListener(BlockfadePlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        if (!plugin.isFadeEnabled()) return;

        Player player = event.getPlayer();
        Block below = player.getLocation().subtract(0, 1, 0).getBlock();

        if (below.getType() == Material.AIR) return;
        if (fadingBlocks.contains(below.getLocation())) return;

        fadingBlocks.add(below.getLocation());

        // Read fade block type from config.yml
        String blockName = plugin.getConfig().getString("fade-block", "RED_STAINED_GLASS");
        Material fadeMaterial = Material.valueOf(blockName);

        // Step 1: Immediately change to fade block
        below.setType(fadeMaterial);

        // Step 2: Remove block after 1 second
        BukkitScheduler scheduler = plugin.getServer().getScheduler();
        scheduler.runTaskLater(plugin, () -> {
            below.setType(Material.AIR);
            fadingBlocks.remove(below.getLocation());

            // Increment count and display on action bar
            plugin.incrementFadeCount();
            player.sendActionBar(
                    Component.text("Blocks faded: " + plugin.getFadeCount())
                            .color(NamedTextColor.YELLOW)
            );
        }, 20);
    }
}