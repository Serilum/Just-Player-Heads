package com.serilum.justplayerheads.cmds;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.serilum.collective.features.PlayerHeadCacheFeature;
import com.serilum.collective.functions.ItemFunctions;
import com.serilum.collective.functions.MessageFunctions;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class CommandJph {
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("jph")
				.requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
				.then(Commands.literal("head")
				.then(Commands.argument("name", StringArgument.word())
				.then(Commands.argument("amount", IntegerArgument.integer(1, 64))
				.executes((command) -> {
					int amount = 1;
					int specifiedAmount = IntegerArgument.getInteger(command, "amount");
					if (specifiedAmount > 1 && specifiedAmount <= 64) {
						amount = specifiedAmount;
					}
					
					processJph(command, amount);
					return 1;
				}))))

				.then(Commands.literal("head")
				.then(Commands.argument("name", StringArgument.word())
				.executes((command) -> {
					processJph(command, 1);
					return 1;
				})))

				.executes((command) -> {
					CommandSourceStack source = command.getSource();

					MessageFunctions.sendTranslatableMessage(source, "collective.justplayerheads.message.allowsgethead", ChatFormatting.DARK_GREEN);
					MessageFunctions.sendTranslatableMessage(source, " ", "collective.justplayerheads.message.usagejphplayername", ChatFormatting.DARK_GREEN);
					return 1;
				})
			);
	}
	
	public static void processJph(CommandContext<CommandSourceStack> command, Integer amount) {
		CommandSourceStack source = command.getSource();

		String target = StringArgument.getString(command, "name");

		Player player;
		try {
			player = source.getPlayerOrException();
		}
		catch (CommandSyntaxException ex) {
			MessageFunctions.sendTranslatableMessage(source, "collective.shared.message.playeronly", ChatFormatting.RED);
			return;
		}

		ItemStack headStack = PlayerHeadCacheFeature.getPlayerHeadStackFromCache(source.getLevel(), target);

		if (headStack != null) {
			headStack.setCount(amount);

			String message = "Succesfully generated the head of the player '" + target + "'.";
			MessageFunctions.sendMessage(source, message, ChatFormatting.DARK_GREEN);

			ItemFunctions.giveOrDropItemStack(player, headStack);
		}
		else {
			String message = "Unable to generate the player head. Either the player '" + target + "' does not exist or the Mojang API server has had too many requests in a short period of time.";
			MessageFunctions.sendMessage(source, message, ChatFormatting.RED);
		}
	}
}