package com.serilum.justplayerheads.util;

import com.serilum.justplayerheads.config.ConfigHandler;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.scores.PlayerTeam;

public class Util {
	public static PermissionCheck getJphCommandPermission() {
		if (ConfigHandler.onlyOperatorsCanUseJphCommand) {
			return CommandPermissionLevels.LEVEL_ADMINS;
		}

		return CommandPermissionLevels.LEVEL_ALL;
	}

	public static boolean keepsInventoryOnDeath(ServerLevel serverLevel) {
		return serverLevel.getGameRules().get(GameRules.KEEP_INVENTORY);
	}

	public static void nameHeadAfterNickname(Player player, ItemStack headStack) {
		String nickname = player.getDisplayName().getString();
		String teamPlayerName = PlayerTeam.formatNameForTeam(player.getTeam(), player.getName()).getString();
		if (nickname.equals(teamPlayerName)) {
			return;
		}

		headStack.set(DataComponents.CUSTOM_NAME, Component.literal(nickname + "'s Head"));
	}
}
