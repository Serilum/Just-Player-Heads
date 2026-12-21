package com.serilum.justplayerheads.config;

import com.serilum.collective.config.DuskConfig;
import com.serilum.justplayerheads.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<String, List<String>>();

	@Entry public static boolean playerDropsHeadOnDeath = true;
	@Entry(min = 0.0001, max = 1.0) public static double playerHeadDropChance = 1.0;
	@Entry public static boolean onlyOperatorsCanUseJphCommand = true;

	public static void initConfig() {
		configMetaData.put("playerDropsHeadOnDeath", Arrays.asList(
			"If enabled, allows players to drop their head on death."
		));
		configMetaData.put("playerHeadDropChance", Arrays.asList(
			"Sets the chance of a player dropping their head if 'playerDropsHeadOnDeath' is enabled."
		));
		configMetaData.put("onlyOperatorsCanUseJphCommand", Arrays.asList(
			"If only operators can use the /jph command to get a player's head."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}