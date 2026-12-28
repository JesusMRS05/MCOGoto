package com.github.jesusmrs05.client.config;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.api.controller.StringControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class MCOGotoConfigScreen {

    private static final String DEFAULT_TP_COMMAND =
            "/tpto {x} {y} {z} {dimension}";

    private static final String DEFAULT_LOCATIONS_ENDPOINT =
            "https://map.minecraftonline.com/markersDB.js";

    private static final String DEFAULT_MARKER_PATH = "$.*.raw[*]";
    private static final String DEFAULT_NAME_PATH = "hovertext";
    private static final String DEFAULT_X_PATH = "x";
    private static final String DEFAULT_Y_PATH = "y";
    private static final String DEFAULT_Z_PATH = "z";
    private static final String DEFAULT_DIMENSION_REGEX =
            "^.+_(overworld|nether|end)$";

    private MCOGotoConfigScreen() {
    }

    public static Screen create(Screen parent, MCOGotoConfig config) {
        return YetAnotherConfigLib.createBuilder()
                .title(Component.literal("MCO Goto"))
                .category(ConfigCategory.createBuilder()
                        .name(Component.literal("General"))
                        .group(OptionGroup.createBuilder()
                                .name(Component.literal("General settings"))
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Enabled"))
                                        .description(OptionDescription.of(
                                                Component.literal("Enable or disable MCO Goto.")
                                        ))
                                        .binding(
                                                true,
                                                config::isEnabled,
                                                config::setEnabled
                                        )
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .option(Option.<String>createBuilder()
                                        .name(Component.literal("Teleport command"))
                                        .description(OptionDescription.of(
                                                Component.literal("Command sent when selecting a location. Supports {x}, {y}, {z} and {dimension}.")
                                        ))
                                        .binding(
                                                DEFAULT_TP_COMMAND,
                                                config::getTpCommand,
                                                config::setTpCommand
                                        )
                                        .controller(StringControllerBuilder::create)
                                        .build())
                                .build())
                        .build())
                .category(ConfigCategory.createBuilder()
                        .name(Component.literal("Locations"))
                        .group(OptionGroup.createBuilder()
                                .name(Component.literal("Locations database"))
                                .option(Option.<String>createBuilder()
                                        .name(Component.literal("Locations endpoint"))
                                        .description(OptionDescription.of(
                                                Component.literal("URL of the markers database.")
                                        ))
                                        .binding(
                                                DEFAULT_LOCATIONS_ENDPOINT,
                                                config::getLocationsEndpoint,
                                                config::setLocationsEndpoint
                                        )
                                        .controller(StringControllerBuilder::create)
                                        .build())
                                .option(Option.<String>createBuilder()
                                        .name(Component.literal("Marker path"))
                                        .description(OptionDescription.of(
                                                Component.literal("JSONPath used to find marker entries.")
                                        ))
                                        .binding(
                                                DEFAULT_MARKER_PATH,
                                                config::getMarkerPath,
                                                config::setMarkerPath
                                        )
                                        .controller(StringControllerBuilder::create)
                                        .build())
                                .option(Option.<String>createBuilder()
                                        .name(Component.literal("Name path"))
                                        .description(OptionDescription.of(
                                                Component.literal("JSONPath used to read each marker's name.")
                                        ))
                                        .binding(
                                                DEFAULT_NAME_PATH,
                                                config::getNamePath,
                                                config::setNamePath
                                        )
                                        .controller(StringControllerBuilder::create)
                                        .build())
                                .build())
                        .group(OptionGroup.createBuilder()
                                .name(Component.literal("Marker coordinates"))
                                .option(Option.<String>createBuilder()
                                        .name(Component.literal("X path"))
                                        .binding(
                                                DEFAULT_X_PATH,
                                                config::getXPath,
                                                config::setXPath
                                        )
                                        .controller(StringControllerBuilder::create)
                                        .build())
                                .option(Option.<String>createBuilder()
                                        .name(Component.literal("Y path"))
                                        .binding(
                                                DEFAULT_Y_PATH,
                                                config::getYPath,
                                                config::setYPath
                                        )
                                        .controller(StringControllerBuilder::create)
                                        .build())
                                .option(Option.<String>createBuilder()
                                        .name(Component.literal("Z path"))
                                        .binding(
                                                DEFAULT_Z_PATH,
                                                config::getZPath,
                                                config::setZPath
                                        )
                                        .controller(StringControllerBuilder::create)
                                        .build())
                                .option(Option.<String>createBuilder()
                                        .name(Component.literal("Dimension regex"))
                                        .description(OptionDescription.of(
                                                Component.literal("Regular expression used to identify a marker's dimension.")
                                        ))
                                        .binding(
                                                DEFAULT_DIMENSION_REGEX,
                                                config::getDimensionRegex,
                                                config::setDimensionRegex
                                        )
                                        .controller(StringControllerBuilder::create)
                                        .build())
                                .build())
                        .build())
                .save(config::save)
                .build()
                .generateScreen(parent);
    }
}
