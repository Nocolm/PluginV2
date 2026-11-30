package fr.openmc.core.features.skills.skill.passive;

import fr.openmc.core.features.skills.data.SkillState;
import fr.openmc.core.features.skills.skill.PassiveSkill;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

import java.util.List;

public class RollSkill extends PassiveSkill {

	@Override
	public Listener event() {
		return   new Listener() {
			@EventHandler
			public void onPlayerFall(EntityDamageEvent e) {
				// Check if the entity is a player and if the damage cause is fall
				if (! (e.getEntity() instanceof Player)) return;
				if (e.getCause() != EntityDamageEvent.DamageCause.FALL) return;
				if (e.getDamage() == 0) return;

				// Check if the player has the skill
				Player player = ((Player) e.getEntity()).getPlayer();
				if (player == null) return;
				if (cantUseSkill(player.getUniqueId())) return;

				// Reduce the damage by 10%
				e.setDamage(e.getDamage() * 0.9);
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
