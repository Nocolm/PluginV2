package fr.openmc.core.features.skills.skill.passive;

import fr.openmc.core.features.skills.data.SkillState;
import fr.openmc.core.features.skills.skill.PassiveSkill;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.List;

public class ResilienceSkill extends PassiveSkill {

	@Override
	public Listener event() {
		return  new Listener() {
			@EventHandler
			public void onPlayerDamage(EntityDamageByEntityEvent e) {
				// Check if the damager is a player
				if (! (e.getDamager() instanceof Player)) return;

				// Check if the player has the skill
				Player player = ((Player) e.getDamager()).getPlayer();
				if (player == null) return;
				if (cantUseSkill(player.getUniqueId())) return;

				// Increase the damage by 5%
				e.setDamage(e.getDamage() * 1.05);
			}
		};
	}

	@Override
	public String namespaceKey() {
		return "";
	}

	@Override
	public Component name() {
		return null;
	}

	@Override
	public Component description() {
		return null;
	}

	@Override
	public List<SkillState<?>> getStates() {
		return List.of();
	}
}