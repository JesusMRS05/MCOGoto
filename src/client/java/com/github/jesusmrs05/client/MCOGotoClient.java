
package com.github.jesusmrs05.client;

import com.github.jesusmrs05.client.config.MCOGotoConfig;
import com.github.jesusmrs05.client.markers.MCOGotoResolver;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class MCOGotoClient
        implements ClientModInitializer {

    private static MCOGotoConfig config;

    @Override
    public void onInitializeClient() {
        config = MCOGotoConfig.load();

        ClientCommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess) ->
                        registerCommands(dispatcher)
        );
    }

    private void registerCommands(
            CommandDispatcher<FabricClientCommandSource> dispatcher
    ) {
        dispatcher.register(
                ClientCommandManager.literal("goto")
                        .requires(source ->
                                config != null && config.isEnabled()
                        )
                        .executes(context -> {
                            context.getSource().sendFeedback(
                                    Component.literal(
                                            "MCO Goto (unofficial) is ENABLED"
                                    )
                            );
                            return 1;
                        })
                        .then(
                                ClientCommandManager.argument(
                                        "location|random",
                                        StringArgumentType.greedyString()
                                ).executes(context -> {
                                    String location =
                                            StringArgumentType.getString(
                                                    context,
                                                    "location|random"
                                            );

                                    Minecraft client =
                                            Minecraft.getInstance();

                                    if (location.equals("random")) {
                                        MCOGotoResolver.resolveRandom(
                                                client,
                                                config
                                        );
                                    } else {
                                        MCOGotoResolver.resolve(
                                                client,
                                                config,
                                                location
                                        );
                                    }

                                    return 1;
                                })
                        )
        );
    }

    public static MCOGotoConfig getConfig() {
        return config;
    }
}
