package fr.openmc.core.features.skills.skill.passive;

import fr.openmc.core.features.skills.data.SkillState;
import fr.openmc.core.features.skills.skill.PassiveSkill;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.List;

public class SwimMasterSkill extends PassiveSkill {

	@Override
	public Listener event() {
		return  new Listener() {
			@EventHandler
			public void onPlayerSwim(PlayerMoveEvent e) {
				// Check if the player is swimming
				if (! e.getPlayer().isInWater()) return;

				// Check if the player has the skill
				Player player = e.getPlayer();
				if (cantUseSkill(player.getUniqueId())) return;

				// Apply the effect
				player.addPotionEffect(new PotionEffect(PotionEffectType.DOLPHINS_GRACE, 10, 0, false, false, false));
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
