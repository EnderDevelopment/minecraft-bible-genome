package com.example.biblemod;

import com.mojang.brigadier.Command;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

/**
 * /bible — gives the player the Bible item, or tells them they already have it.
 */
public final class BibleCommands {
    private BibleCommands() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register(
            Commands.literal("bible")
                .executes(ctx -> giveBible(ctx.getSource()))
                .then(Commands.literal("give")
                    .executes(ctx -> giveBible(ctx.getSource())))));
    }

    private static int giveBible(CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();
        if (player == null) {
            source.sendFailure(Component.literal("Only players can receive the Bible."));
            return Command.SINGLE_SUCCESS;
        }
        boolean added = player.getInventory().add(BibleMod.createBibleStack());
        if (added) {
            source.sendSuccess(() -> Component.literal("The Holy Bible has been added to your inventory.")
                .withStyle(net.minecraft.ChatFormatting.GOLD), false);
        } else {
            source.sendFailure(Component.literal("Your inventory is full."));
        }
        return Command.SINGLE_SUCCESS;
    }
}
