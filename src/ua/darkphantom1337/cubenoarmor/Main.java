package ua.darkphantom1337.cubenoarmor;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public class Main extends JavaPlugin {

	public ConfigFile cfg;

	public void onEnable() {
		try {
			cfg = new ConfigFile(this);
			Bukkit.getPluginManager().registerEvents(new JoinListener(this), this);
			Bukkit.getPluginManager().registerEvents(new InventoryListener(this), this);
			startBlockArmorHandler();
			this.getLogger().info("Plugin succesfully enabled! // by DarkPhantom1337, 2020");
		} catch (Exception e) {
			this.getLogger().info("Error in enabling plugin!");
			this.setEnabled(false);
		}
	}

	public void onDisable() {
		this.getLogger().info("Plugin succesfully disabled! // by DarkPhantom1337, 2020");
	}

	public void startBlockArmorHandler() {
		new BukkitRunnable() {

			@Override
			public void run() {
				for (Player p : Bukkit.getOnlinePlayers())
					if (p.getInventory().getArmorContents().length >= 1)
						handleInventory(p);
			}
		}.runTaskTimer(this, 20, 20 * 10);
	}

	public void handleInventory(Player p) {
		ItemStack[] armors = p.getInventory().getArmorContents();
		Integer i = 0;
		for (ItemStack armor : armors) {
			if (armor != null && armor.getType() != Material.AIR) {
				getLogger().info(armor.getType().toString());
				if (cfg.getBlockedArmor().contains(armor.getType().toString())) {
					getLogger().info(armor.getType().toString() + "Contains");
					armors[i] = new ItemStack(Material.AIR);
					p.getInventory().setArmorContents(armors);
					p.getInventory().addItem(armor);
					p.sendMessage(cfg.getMsg());
				}
			}
			i++;
		}
	}

}
