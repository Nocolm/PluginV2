package fr.openmc.core.features.skills.skill;

import fr.openmc.core.OMCRegistry;
import fr.openmc.core.features.skills.data.SkillScrollsData;
import fr.openmc.core.features.skills.item.SkillScrolltem;
import fr.openmc.core.features.skills.data.SkillsLevel;
import fr.openmc.core.features.skills.utils.SkillsUtils;
import fr.openmc.core.registry.items.CustomItem;
import lombok.Getter;
import org.bukkit.inventory.ItemStack;

import java.util.*;

@Getter
public class PlayerSkills {

    public Map<PassiveSkill, SkillScrollsData> passiveSkills = new HashMap<>();
    public Map<ActiveSkill, SkillScrollsData> activeSkills = new HashMap<>();

    public int currentSkillIndex;
    public SkillsLevel skillsWandLevel;

    public ActiveSkill currentActiveSkill;

    public PlayerSkills() {
        this.currentSkillIndex = 0;
        this.skillsWandLevel = SkillsLevel.LEVEL_1;
        this.currentActiveSkill = null;
    }

    public PlayerSkills(ItemStack[] activeSkillsContent, ItemStack[] passiveSkillsContent, int currentSkillIndex, SkillsLevel skillsWandLevel) {
        this.skillsWandLevel = skillsWandLevel;

        updateSkills(passiveSkillsContent, activeSkillsContent);

        this.currentSkillIndex = currentSkillIndex;
        this.currentActiveSkill = activeSkills.keySet().stream().toList().get(currentSkillIndex);
    }

    public void updateSkills(ItemStack[] newPassiveSkills, ItemStack[] newActiveSkills) {
        updateActiveSkills(newActiveSkills);
        updatePassiveSkills(newPassiveSkills);
    }

    public void updatePassiveSkills(ItemStack[] incomingPassiveSkills) {

        Map<PassiveSkill, SkillScrollsData> newPassiveSkills = new HashMap<>();

        Iterator<Integer> passiveSlots = new ArrayList<>(skillsWandLevel.getPassiveSkillsSlots()).iterator();

        for (ItemStack passiveSkillScroll : incomingPassiveSkills) {

            if (!passiveSlots.hasNext()) {
                //TODO message : plus d'item que de slot
                return;
            }

            int slot = passiveSlots.next();

            CustomItem item = OMCRegistry.CUSTOM_ITEMS.get(passiveSkillScroll).orElse(null);
            if (item == null) {
                //TODO warn
                continue;
            }

            if (item instanceof SkillScrolltem scroll)
                if (scroll.skill instanceof PassiveSkill skill)
                    newPassiveSkills.put(skill, SkillsUtils.updateStats(skill, passiveSkillScroll, slot, item.getMeta()));
        }

        passiveSkills = newPassiveSkills;
    }

    public void updateActiveSkills(ItemStack[] incomingActiveSkills) {

        Map<ActiveSkill, SkillScrollsData> newActiveSkills = new HashMap<>();

        Iterator<Integer> activeSlots = new ArrayList<>(skillsWandLevel.getActiveSkillsSlots()).iterator();

        for (ItemStack activeSkillScroll : incomingActiveSkills) {

            if (!activeSlots.hasNext()) {
                //TODO message : plus d'item que de slot
                return;
            }

            int slot = activeSlots.next();

            CustomItem item = OMCRegistry.CUSTOM_ITEMS.get(activeSkillScroll).orElse(null);
            if (item == null) {
                //TODO warn
                continue;
            }

            if (item instanceof SkillScrolltem scroll)
                if (scroll.skill instanceof ActiveSkill skill)
                    newActiveSkills.put(skill, SkillsUtils.updateStats(skill, activeSkillScroll, slot, item.getMeta()));
        }

        activeSkills = newActiveSkills;
    }

    public ItemStack[] getPassiveSkillsContent() {
        List<ItemStack> items = new ArrayList<>(passiveSkills.size());

        for (Map.Entry<PassiveSkill, SkillScrollsData> skill : passiveSkills.entrySet()) {
            items.add(skill.getValue().linkedItem());
        }

        return items.toArray(new ItemStack[0]);
    }

    public ItemStack[] getActiveSkillsContent() {
        List<ItemStack> items = new ArrayList<>(activeSkills.size());

        for (Map.Entry<ActiveSkill, SkillScrollsData> skill : activeSkills.entrySet()) {
            items.add(skill.getValue().linkedItem());
        }

        return items.toArray(new ItemStack[0]);
    }

    public void upgradeWand() {

    }

    public void nextSkill() {
        List<ActiveSkill> activeSkillList = activeSkills.keySet().stream().toList();

        if (activeSkillList.isEmpty())
            return;

        //update index and get the new skill
        currentSkillIndex = (currentSkillIndex + 1) % activeSkillList.size();
        currentActiveSkill = activeSkillList.get(currentSkillIndex);
    }

    public void previousSkill() {
        List<ActiveSkill> activeSkillList = activeSkills.keySet().stream().toList();

        if (activeSkillList.isEmpty())
            return;

        //update index and get the new skill
        currentSkillIndex = (currentSkillIndex - 1 + activeSkillList.size()) % activeSkillList.size();
        currentActiveSkill = activeSkillList.get(currentSkillIndex);
    }

    public SkillScrollsData getActiveSkillData() {
        return activeSkills.get(currentActiveSkill);
    }
}
