package fr.openmc.core.features.skills.skill;

import org.bukkit.entity.Player;

public abstract class ActiveSkill implements Skill {

	/** The effect when the skill is used, what happened */
	public abstract void activeSkill(Player player);

	/** The cooldown of the skill applied on the Skills Wand*/
	public abstract int cooldown(); // En secondes

	/** The time the player need to use the Skills Wand
	 *	The time is in seconds.
	 *	By default, return 1.0f.
	 */
	public float useTime() {return 1.0f;}

	/** The key use for the registry ( passing by the namespace() ) */
	public abstract String namespaceKey();

	@Override
	public String namespace() {
		return Skill.ACTIVE_NAMESPACE + namespaceKey();
	}
}
