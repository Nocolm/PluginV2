package fr.openmc.core.features.skills.commands;

import fr.openmc.core.features.skills.SkillsManager;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Subcommand;

@Command("skills")
public class SkillsCommand {

    @Subcommand("wand")
    public void getWand(Player player) {

        ItemStack wand = SkillsManager.createSkillsWand(player);

        if (wand == null)
            return;

        player.give(wand);
    }

}
