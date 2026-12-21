package com.serilum.justplayerheads.events;

import com.natamus.collective.data.GlobalVariables;
import com.natamus.collective.features.PlayerHeadCacheFeature;
import com.serilum.justplayerheads.config.ConfigHandler;
import com.serilum.justplayerheads.util.Util;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public class PlayerHeadEvent {
	public static void onPlayerDeath(ServerLevel serverLevel, ServerPlayer player) {
		if (!ConfigHandler.playerDropsHeadOnDeath) {
			return;
		}

		double num = GlobalVariables.random.nextDouble();
		if (num > ConfigHandler.playerHeadDropChance) {
			return;
		}
				
		ItemStack headStack = PlayerHeadCacheFeature.getPlayerHeadStackFromCache(player);
		if (headStack == null) {
			headStack = PlayerHeadCacheFeature.getPlayerHeadStackFromCache(player.level(), player.getName().getString());
		}

		if (headStack == null) {
			return;
		}

		Util.nameHeadAfterNickname(player, headStack);

		if (Util.keepsInventoryOnDeath(serverLevel) || player.isCreative() || !player.getInventory().add(headStack)) {
			player.spawnAtLocation(serverLevel, headStack, 1);
		}
	}
}
