package fr.openmc.core.features.skills.skill.passive;

import fr.openmc.core.features.skills.data.SkillState;
import fr.openmc.core.features.skills.skill.PassiveSkill;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class IronSkinSkill extends PassiveSkill {
	
	/// The damage causes that are ignored by the skill
	private static final Set<EntityDamageEvent.DamageCause> IGNORED_CAUSES = EnumSet.of(
			EntityDamageEvent.DamageCause.DROWNING,
			EntityDamageEvent.DamageCause.FALL,
			EntityDamageEvent.DamageCause.FLY_INTO_WALL,
			EntityDamageEvent.DamageCause.SONIC_BOOM,
			EntityDamageEvent.DamageCause.POISON,
			EntityDamageEvent.DamageCause.STARVATION,
			EntityDamageEvent.DamageCause.SUFFOCATION,
			EntityDamageEvent.DamageCause.WORLD_BORDER,
			EntityDamageEvent.DamageCause.VOID,
			EntityDamageEvent.DamageCause.CAMPFIRE,
			EntityDamageEvent.DamageCause.CRAMMING,
			EntityDamageEvent.DamageCause.FREEZE,
			EntityDamageEvent.DamageCause.KILL,
			EntityDamageEvent.DamageCause.MAGIC,
			EntityDamageEvent.DamageCause.SUICIDE,
			EntityDamageEvent.DamageCause.WITHER
	);

	@Override
	public Listener event() {
		return new Listener() {
			@EventHandler
			public void onPlayerDamage(EntityDamageEvent e) {
				// Check the player, causes and damage
				if (! (e.getEntity() instanceof Player player)) return;
				if (e.getDamage() == 0) return;
				if (IGNORED_CAUSES.contains(e.getCause())) return;

				// Check if the player has the skill
				if (cantUseSkill(player.getUniqueId())) return;

				// Reduce the damage
				e.setDamage(e.getDamage() * (1 - (Math.max(3, 9 - ((4 * e.getDamage()) / 8))) / 25));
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
