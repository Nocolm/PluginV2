package fr.openmc.core.features.skills.item;

import fr.openmc.core.features.skills.skill.Skill;
import fr.openmc.core.registry.items.CustomItem;
import fr.openmc.core.registry.items.CustomItemMeta;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NonNull;

public class SkillScrolltem extends CustomItem {

    public Skill skill;

    public SkillScrolltem(Skill skill) {
        CustomItemMeta meta = new CustomItemMeta(skill.namespace());

        if (!skill.getStates().isEmpty())
            skill.getStates().forEach(
                    skillState -> meta.add(skillState.getStateName(), skillState.getCurrent())
            );

        super(meta);

        this.skill = skill;
    }

    @Override
    public @NonNull ItemStack getVanilla() {
        return ItemStack.of(Material.PAPER);
    }
}
