package com.example.cobblemoncompanion;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("hello").executes(context -> {
                context.getSource().sendSuccess(() -> Component.literal(
                        "Hello, trainer! Welcome to the Cobblemon server."), false);
                return Command.SINGLE_SUCCESS;
            }));

            dispatcher.register(Commands.literal("serverinfo").executes(context -> {
                context.getSource().sendSuccess(() -> Component.literal(
                        "This server runs Cobblemon on Fabric. Be kind, no griefing, and have fun!"), false);
                return Command.SINGLE_SUCCESS;
            }));

            dispatcher.register(Commands.literal("tips").executes(context -> {
                context.getSource().sendSuccess(() -> Component.literal(
                        "Tip: Right-click Cobblemon with a Poke Ball of the right type to catch them."), false);
                return Command.SINGLE_SUCCESS;
            }));
        });
    }
}
