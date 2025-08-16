package me.logam.elytrafly;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class ElytraFly extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("ElytraFly enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("ElytraFly disabled!");
    }

    /** Shift to activate fly while gliding */
    @EventHandler
    public void onShift(PlayerToggleSneakEvent event) {
        Player player = event.getPlayer();

        // Only when beginning to sneak
        if (!event.isSneaking()) return;

        // Only if the player is gliding
        if (!player.isGliding()) return;

        // Enable fly
        player.setAllowFlight(true);
        player.setFlying(true);
    }

    /** Disable fly when player stops gliding */
    @EventHandler
    public void onStopGlide(EntityToggleGlideEvent event) {
        if (!(event.getEntity() instanceof Player)) return;

        Player player = (Player) event.getEntity();

        // If they stopped gliding, disable fly (unless in creative/spectator)
        if (!event.isGliding() && player.getGameMode() == GameMode.SURVIVAL) {
            player.setFlying(false);
            player.setAllowFlight(false);
        }
    }

    /** Disable fly when player touches ground */
    @EventHandler
    public void onLand(PlayerMoveEvent event) {
        Player player = event.getPlayer();

        // If they’re on the ground and not in creative/spectator
        if (player.isOnGround() && player.getGameMode() == GameMode.SURVIVAL) {
            player.setFlying(false);
            player.setAllowFlight(false);
        }
    }
}
