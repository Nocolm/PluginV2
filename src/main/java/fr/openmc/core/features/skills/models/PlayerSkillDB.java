package fr.openmc.core.features.skills.models;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;
import fr.openmc.core.features.skills.skill.PlayerSkills;
import fr.openmc.core.utils.bukkit.serializer.BukkitSerializer;
import lombok.Getter;
import org.bukkit.inventory.ItemStack;

import java.io.IOException;
import java.util.UUID;

@Getter
@DatabaseTable(tableName = "skills")
public class PlayerSkillDB {

	@DatabaseField(id = true, canBeNull = false, columnName = "player_uuid")
	private UUID playerUUID;

	@DatabaseField(columnName = "passive_skills_content", canBeNull = false, dataType = DataType.BYTE_ARRAY)
	private byte[] passiveSkillsContent;

	@DatabaseField(columnName = "active_skills_content", canBeNull = false, dataType = DataType.BYTE_ARRAY)
	private byte[] activeSkillsContent;

	@DatabaseField(columnName = "current_skill_index")
	private int currentSkillIndex;

	@DatabaseField(columnName = "skills_wand_level")
	private String skillsWandLevel;

	public PlayerSkillDB() {
		// Requis par ORMLite
	}

	public PlayerSkillDB(UUID playerUUID, ItemStack[] passiveSkillsContent, ItemStack[] activeSkillsContent, int currentSkillIndex, String skillsWandLevel) {
		this.playerUUID = playerUUID;

		try {
			this.passiveSkillsContent = BukkitSerializer.serializeItemStacks(passiveSkillsContent);
			this.activeSkillsContent = BukkitSerializer.serializeItemStacks(activeSkillsContent);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		this.currentSkillIndex = currentSkillIndex;
		this.skillsWandLevel = skillsWandLevel;
	}

	public ItemStack[] getPassiveSkillsContent() {
		return BukkitSerializer.deserializeItemStacks(passiveSkillsContent);
	}

	public ItemStack[] getActiveSkillsContent() {
		return BukkitSerializer.deserializeItemStacks(activeSkillsContent);
	}

	public void update(PlayerSkills playerSkills) {
        try {
            this.passiveSkillsContent = BukkitSerializer.serializeItemStacks(playerSkills.getPassiveSkillsContent());
            this.activeSkillsContent = BukkitSerializer.serializeItemStacks(playerSkills.getActiveSkillsContent());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
		this.currentSkillIndex = playerSkills.getCurrentSkillIndex();
		this.skillsWandLevel = playerSkills.getSkillsWandLevel().name();
    }
}
