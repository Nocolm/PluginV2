package fr.openmc.core.features.skills;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;

public class SkillsListener implements Listener {

	@EventHandler
	public void onScroll(PlayerItemHeldEvent e) {
		Player p = e.getPlayer();

		if (!SkillsManager.isSkillsWand(p.getInventory().getItemInMainHand()))
			return;

		if (!p.isSneaking()) return;

		int diff = Math.floorMod(
				e.getNewSlot() - e.getPreviousSlot(),
				9
		);

		boolean scrollUp;

        if (diff == 0) {
			return;
		} else scrollUp = diff > 4;

		e.setCancelled(true);

		SkillsManager.switchSkill(p.getUniqueId(), scrollUp);
	}

	@EventHandler
	public void onInteraction(PlayerInteractEvent event) {
		Player player = event.getPlayer();

		if (!SkillsManager.isSkillsWand(player.getInventory().getItemInMainHand()))
			return;

		if (!player.isSneaking()) return;

		if (event.getAction().isLeftClick()) {

			event.setCancelled(true);
		}
	}

	@EventHandler
	public void onConsume(PlayerItemConsumeEvent event) {
		Player player = event.getPlayer();
		ItemStack item = event.getItem();

		if (SkillsManager.isSkillsWand(item)) {
			player.setCooldown(item, 20 * 3);
			SkillsManager.useSkill(player);
		}
	}
}