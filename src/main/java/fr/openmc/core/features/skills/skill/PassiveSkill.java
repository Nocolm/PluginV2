package fr.openmc.core.features.skills.skill;

import fr.openmc.core.features.skills.SkillsManager;
import org.bukkit.event.Listener;

import java.util.UUID;

public abstract class PassiveSkill implements Skill {

	public abstract Listener event();

	public boolean cantUseSkill(UUID uuid) {
		PlayerSkills playerSkills = SkillsManager.playerSkills.get(uuid);

		if (playerSkills == null) return false;

		return playerSkills.getPassiveSkills().keySet().stream()
				.filter(pSkill -> pSkill.getClass().equals(super.getClass()))
				.findFirst()
				.orElse(null) == null;
	}

	/** The key use for the registry ( passing by the namespace() ) */
	public abstract String namespaceKey();

	@Override
	public String namespace() {
		return Skill.PASSIVE_NAMESPACE + namespaceKey();
	}
}
