package fr.openmc.core.features.skills.skill.active;

import fr.openmc.core.features.skills.data.SkillState;
import fr.openmc.core.features.skills.skill.ActiveSkill;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.List;

public class MineBoostSkill extends ActiveSkill {
	
	@Override
	public void activeSkill(Player player) {
		// Apply Haste effect for 10 minutes
		player.addPotionEffect(new PotionEffect(PotionEffectType.HASTE, 10 * 60, 0, false, false, false), true);
	}

	@Override
	public int cooldown() {
		return 0;
	}

	@Override
	public float useTime() {
		return 5.0f;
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
