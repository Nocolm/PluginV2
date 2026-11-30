package fr.openmc.core.features.skills.data;

import org.bukkit.inventory.ItemStack;

import java.util.List;

public record SkillScrollsData(List<SkillState<?>> skillStates, ItemStack linkedItem, int slot) {
}
