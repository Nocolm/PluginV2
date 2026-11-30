package fr.openmc.core.registry.skills;

import fr.openmc.core.bootstrap.registries.KeyedRegistry;
import fr.openmc.core.bootstrap.registries.Registry;
import fr.openmc.core.features.skills.skill.Skill;
import fr.openmc.core.features.skills.skill.ActiveSkill;
import fr.openmc.core.features.skills.skill.active.HealSkill;
import fr.openmc.core.features.skills.skill.PassiveSkill;
import fr.openmc.core.features.skills.skill.passive.RollSkill;

public class SkillsRegistry extends Registry<String, Skill> implements KeyedRegistry<String, Skill> {

    public final PassiveSkill TEST_PASSIVE = register(new RollSkill());
    public final ActiveSkill TEST_ACTIVE = register(new HealSkill());

    @Override
    public String key(Skill registryObject) {
        return registryObject.namespace();
    }
}