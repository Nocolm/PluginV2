package fr.openmc.core.features.skills.skill.active;

import fr.openmc.core.features.skills.data.SkillState;
import fr.openmc.core.features.skills.skill.ActiveSkill;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.List;

public class HealSkill extends ActiveSkill {
	
	@Override
	public void activeSkill(Player player) {
		// Apply instant health effect
		player.addPotionEffect(new PotionEffect(PotionEffectType.INSTANT_HEALTH, 1, 1, false, false, false), true);
	}

	@Override
	public Component name() {
		return Component.empty();
	}

	@Override
	public Component description() {
		return Component.empty();
	}

	@Override
	public int cooldown() {
		return 300;
	}

	@Override
	public float useTime() {
		return 3.5f;
	}

	@Override
	public String namespaceKey() {
		return "heal_skill";
	}

	@Override
	public List<SkillState<?>> getStates() {
		return List.of();
	}
}
