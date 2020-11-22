/*
 * @Author DarkPhantom1337
 * @Version 1.0.3
 * @Country UA
 */
package ua.darkphantom1337.cubenoarmor;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType.SlotType;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class InventoryListener implements Listener {

	private Main plugin;

	public InventoryListener(Main plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void onInventoryClick(InventoryClickEvent e) {
		Player p = (Player) e.getWhoClicked();
		if (e.getSlotType() == SlotType.ARMOR && e.getCursor() != null
				&& plugin.cfg.getBlockedArmor().contains(e.getCursor().getType().toString())) {
			e.setCancelled(true);
			p.sendMessage(plugin.cfg.getMsg());
			return;
		}
		if (e.getAction().equals(InventoryAction.MOVE_TO_OTHER_INVENTORY)
				&& e.getCurrentItem() != null
				&& plugin.cfg.getBlockedArmor().contains(e.getCurrentItem().getType().toString())) {
			e.setCancelled(true);
			p.sendMessage(plugin.cfg.getMsg());
			return;
		}
		if (e.getClickedInventory() == p.getInventory()) {
			if (e.getCurrentItem() != null && e.getCurrentItem().getType() != Material.AIR) {
				if (plugin.cfg.getBlockedArmor().contains(e.getCurrentItem().getType().toString())) {
					if (e.getSlotType() == SlotType.ARMOR) {
						e.setCancelled(true);
						ItemStack item = e.getCurrentItem();
						p.getInventory().setItem(e.getSlot(), new ItemStack(Material.AIR));
						p.getInventory().addItem(item);
						p.sendMessage(plugin.cfg.getMsg());
					}
				}
			}
		}
	}

	@EventHandler
	public void onInventoryInteract(PlayerInteractEvent e) {
		if (e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK) {
			if (e.getItem() != null && plugin.cfg.getBlockedArmor().contains(e.getItem().getType().toString())) {
				e.setCancelled(true);
				e.getPlayer().sendMessage(plugin.cfg.getMsg());
			}
		}
	}

}
