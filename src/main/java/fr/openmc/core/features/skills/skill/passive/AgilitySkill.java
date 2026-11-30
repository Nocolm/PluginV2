package fr.openmc.core.features.skills.skill.passive;

import fr.openmc.core.features.skills.data.SkillState;
import fr.openmc.core.features.skills.skill.PassiveSkill;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.List;

public class AgilitySkill extends PassiveSkill {

	@Override
	public Listener event() {
		return new Listener() {
			@EventHandler
			public void onPlayerMove(PlayerMoveEvent e) {
				// Check if the player is on the ground
				if (!e.getPlayer().isOnGround()) return;

				// Check if the player has the skill
				Player player = e.getPlayer();
				if (cantUseSkill(player.getUniqueId())) return;

				// Increase the player's walk speed by 15%
				player.setWalkSpeed(0.2f * 1.15f);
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