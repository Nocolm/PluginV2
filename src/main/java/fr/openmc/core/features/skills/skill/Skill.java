package fr.openmc.core.features.skills.skill;

import fr.openmc.core.features.skills.data.SkillState;
import net.kyori.adventure.text.Component;

import java.util.List;

public interface Skill {

    String PASSIVE_NAMESPACE = "";
    String ACTIVE_NAMESPACE = "";

    /** The name of the skill */
    Component name();

    /** The description of the skill, keep in mind that some state could be added to the description */
    Component description();

    /** The registry keu of the skill */
    String namespace();

    /** The possible states of the skill ( every single states will be added to the description ) */
    List<SkillState<?>> getStates();
}
