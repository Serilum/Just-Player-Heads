package com.serilum.justplayerheads.util;

import com.serilum.justplayerheads.config.ConfigHandler;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.scores.PlayerTeam;

public class Util {
	public static boolean canUseJphCommand(CommandSourceStack source) {
		if (!ConfigHandler.onlyOperatorsCanUseJphCommand) {
			return true;
		}

		return source.permissions().hasPermission(Permissions.COMMANDS_ADMIN);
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
