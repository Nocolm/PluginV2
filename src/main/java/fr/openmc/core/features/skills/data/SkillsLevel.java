package fr.openmc.core.features.skills.data;

import lombok.Getter;

import java.util.List;

@Getter
public enum SkillsLevel {
    LEVEL_1(List.of(4, 19, 25, 47, 51), List.of(22)),
    LEVEL_2(List.of(4, 10, 16, 37, 43, 49), List.of(22)),
    LEVEL_3(List.of(4, 10, 16, 37, 43, 49), List.of(30, 32)),
    LEVEL_4(List.of(3, 5, 10, 16, 37, 43, 48, 50), List.of(30, 32)),
    LEVEL_5(List.of(4, 11, 15, 19, 25, 37, 41, 47, 49), List.of(22, 29, 31)),
    ;

    private final List<Integer> activeSkillsSlots;
    private final List<Integer> passiveSkillsSlots;

    SkillsLevel(List<Integer> activeSkillsSlots, List<Integer> passiveSkillsSlots) {
        this.activeSkillsSlots = activeSkillsSlots;
        this.passiveSkillsSlots = passiveSkillsSlots;
    }
}
