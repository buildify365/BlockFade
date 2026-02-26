package com.buildify365.blockfadePlugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class BlockfadePlugin extends JavaPlugin {

    private boolean enabled = false;
    private int fadeCount = 0;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        getServer().getPluginManager().registerEvents(
                new BlockFadeListener(this), this
        );
        getCommand("blockfade").setExecutor(new BlockFadeCommand(this));

        getLogger().info("BlockFade plugin has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("BlockFade plugin has been disabled!");
    }

    public boolean isFadeEnabled() { return enabled; }
    public void setFadeEnabled(boolean enabled) { this.enabled = enabled; }
    public int getFadeCount() { return fadeCount; }
    public void incrementFadeCount() { fadeCount++; }
}
