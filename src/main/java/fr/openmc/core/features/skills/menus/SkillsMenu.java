package fr.openmc.core.features.skills.menus;

import fr.openmc.api.menulib.Menu;
import fr.openmc.api.menulib.utils.InventorySize;
import fr.openmc.api.menulib.utils.ItemMenuBuilder;
import fr.openmc.core.features.skills.skill.PlayerSkills;
import fr.openmc.core.features.skills.data.SkillScrollsData;
import fr.openmc.core.features.skills.SkillsManager;
import fr.openmc.core.features.skills.skill.ActiveSkill;
import fr.openmc.core.features.skills.skill.PassiveSkill;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class SkillsMenu extends Menu {

    private final PlayerSkills playerSkills;

    protected SkillsMenu(Player owner) {
        super(owner);

        playerSkills = SkillsManager.playerSkills.computeIfAbsent(
                owner.getUniqueId(), ps -> new PlayerSkills()
        );
    }

    @Override
    public @NotNull Component getName() {
        return Component.text("skills"); //TODO trad
    }

    @Override
    public String getTexture() {
        return ""; //TODO texture
    }

    @Override
    public @NotNull InventorySize getInventorySize() {
        return InventorySize.LARGEST;
    }

    @Override
    public void onInventoryClick(InventoryClickEvent e) {

    }

    @Override
    public void onClose(InventoryCloseEvent event) {

        Map<Integer, ItemMenuBuilder> content = getContent();

        List<ItemStack> newPassiveSkills = new ArrayList<>();
        List<ItemStack> newActiveSkills = new ArrayList<>();

        for (Integer slot : playerSkills.skillsWandLevel.getPassiveSkillsSlots()) {
            ItemStack item = content.get(slot);
            newPassiveSkills.add(item);
        }

        for (Integer slot : playerSkills.skillsWandLevel.getActiveSkillsSlots()) {
            ItemStack item = content.get(slot);
            newActiveSkills.add(item);
        }

        playerSkills.updateSkills(
                newPassiveSkills.toArray(new ItemStack[0]),
                newActiveSkills.toArray(new ItemStack[0])
        );
    }

    @Override
    public @NotNull Map<Integer, ItemMenuBuilder> getContent() {
        Map<Integer, ItemMenuBuilder> content = new HashMap<>(getTakableSlot().size());

        for (Map.Entry<ActiveSkill, SkillScrollsData> entry : playerSkills.getActiveSkills().entrySet()) {
            SkillScrollsData data = entry.getValue();

            content.put(data.slot(), new ItemMenuBuilder(this, data.linkedItem()));
        }

        for (Map.Entry<PassiveSkill, SkillScrollsData> entry : playerSkills.getPassiveSkills().entrySet()) {
            SkillScrollsData data = entry.getValue();

            content.put(data.slot(), new ItemMenuBuilder(this, data.linkedItem()));
        }

        return content;
    }

    @Override
    public List<Integer> getTakableSlot() {
        return Stream.concat(
                playerSkills.skillsWandLevel.getActiveSkillsSlots().stream(),
                playerSkills.skillsWandLevel.getPassiveSkillsSlots().stream()
        ).toList();
    }
}
