
package me.dragondamage;

import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class DragonDamage extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("DragonDamage aktif!");
    }

    @EventHandler
    public void onDragonDamage(EntityDamageByEntityEvent event) {

        // Damage Ender Dragon ke player: 2.5x
        if (event.getEntity() instanceof Player
                && event.getDamager() instanceof EnderDragon) {
            event.setDamage(event.getDamage() * 2.5);
        }

        // Damage player ke Ender Dragon: dikurangi 30%
        if (event.getEntity() instanceof EnderDragon
                && event.getDamager() instanceof Player) {
            event.setDamage(event.getDamage() * 0.7);
        }
    }
}
