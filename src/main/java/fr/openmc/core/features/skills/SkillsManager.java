package fr.openmc.core.features.skills;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import fr.openmc.core.OMCRegistry;
import fr.openmc.core.bootstrap.features.Feature;
import fr.openmc.core.bootstrap.features.types.HasCommands;
import fr.openmc.core.bootstrap.features.types.HasDatabase;
import fr.openmc.core.bootstrap.features.types.HasListeners;
import fr.openmc.core.bootstrap.integration.OMCLogger;
import fr.openmc.core.bootstrap.listeners.ListenerFactory;
import fr.openmc.core.features.skills.commands.SkillsCommand;
import fr.openmc.core.features.skills.events.ActiveSkillEvent;
import fr.openmc.core.features.skills.models.PlayerSkillDB;
import fr.openmc.core.features.skills.skill.ActiveSkill;
import fr.openmc.core.features.skills.data.SkillsLevel;
import fr.openmc.core.features.skills.skill.PlayerSkills;
import fr.openmc.core.utils.bukkit.ItemUtils;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Consumable;
import io.papermc.paper.datacomponent.item.consumable.ItemUseAnimation;
import io.papermc.paper.registry.keys.SoundEventKeys;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.sql.SQLException;
import java.util.*;


public class SkillsManager extends Feature implements HasDatabase, HasCommands, HasListeners {
	
	public static final Map<UUID, PlayerSkills> playerSkills = new HashMap<>(); // Current skills in the wand
	public static final Map<UUID, ItemStack> playersWand = new HashMap<>();

	private static List<PlayerSkillDB> playerSkillsDB;
	public static Dao<PlayerSkillDB, UUID> skillsDao;
	
	@Override
	public void initDB(ConnectionSource connectionSource) throws SQLException {
		TableUtils.createTableIfNotExists(connectionSource, PlayerSkillDB.class);
		skillsDao = DaoManager.createDao(connectionSource, PlayerSkillDB.class);
	}
	
	@Override
	public void init() {
		playerSkillsDB = loadAllSkillsDB();

		if (playerSkillsDB != null)
			for (PlayerSkillDB skill : playerSkillsDB)
				playerSkills.computeIfAbsent(skill.getPlayerUUID(), _ -> new PlayerSkills(
						skill.getActiveSkillsContent(),
						skill.getPassiveSkillsContent(),
						skill.getCurrentSkillIndex(),
						SkillsLevel.valueOf(skill.getSkillsWandLevel())
				));
	}

	@Override
	protected void save() {
		savePlayerSkills();
	}

	private static void savePlayerSkills() {
		try {
			skillsDao.callBatchTasks(() -> {
				for (PlayerSkillDB player : playerSkillsDB) {

					PlayerSkills playerSkill = playerSkills.get(player.getPlayerUUID());

					player.update(playerSkill);

					skillsDao.createOrUpdate(player);
				}
				return null;
			});
		} catch (Exception e) {
			OMCLogger.error("Impossible de sauvegarder les skills pendant l'arrêt.", e); //Log les skills dans ce cas ?
		}
	}

	public static List<PlayerSkillDB> loadAllSkillsDB() {
		List<PlayerSkillDB> skills;

		try {
			skills = skillsDao.queryForAll();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		return skills;
	}

	public static boolean isSkillsWand(ItemStack item) {
		return ItemUtils.isSimilar(item, OMCRegistry.CUSTOM_ITEMS.SKILLS_WAND.getBest());
	}

	public static ItemStack createSkillsWand(Player player) {
		PlayerSkills playerSkill = playerSkills.get(player.getUniqueId());

		if (playerSkill == null)
			return null;

		ActiveSkill skill = playerSkill.getCurrentActiveSkill();

		if (skill == null)
			return null;

		ItemStack wand = OMCRegistry.CUSTOM_ITEMS.SKILLS_WAND.getBest();
		updateData(wand, skill.useTime());

		playersWand.put(player.getUniqueId(), wand);

		return wand;
	}

	public static void updateData(ItemStack wand, float animTime) {
		wand.setData(DataComponentTypes.CONSUMABLE, Consumable.consumable()
				.consumeSeconds(animTime)
				.animation(ItemUseAnimation.BOW)
				.hasConsumeParticles(false)
				.sound(SoundEventKeys.ENTITY_EVOKER_CAST_SPELL)
				.build());
	}

	public static void switchSkill(UUID playerUUID, boolean positif) {
		PlayerSkills playerSkill = playerSkills.get(playerUUID);

		if (playerSkill == null) return;

		if (positif) playerSkill.nextSkill();
		else playerSkill.previousSkill();

		ActiveSkill skill = playerSkill.getCurrentActiveSkill();

		if (skill == null)
			return;

		updateData(playersWand.get(playerUUID), skill.useTime());
	}

	public static void useSkill(Player player) {
		PlayerSkills playerSkill = playerSkills.get(player.getUniqueId());

		if (playerSkill == null)
			return;

		ActiveSkill skill = playerSkill.getCurrentActiveSkill();

		if (skill == null)
			return;

		Bukkit.getPluginManager().callEvent(new ActiveSkillEvent(player, skill));
		skill.activeSkill(player);
	}


	@Override
	public Set<Object> getCommands() {
		return Set.of(
				new SkillsCommand()
		);
	}

	@Override
	public Set<ListenerFactory> getListeners() {
		return Set.of(
				SkillsListener::new
		);
	}
}