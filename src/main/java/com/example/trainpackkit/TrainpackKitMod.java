package com.example.trainpackkit;

import com.mojang.brigadier.Command;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod("trainpackkit")
public final class TrainpackKitMod {
    public static final String MOD_ID = "trainpackkit";

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);

    // Creative helper item: right-click reports coordinates for rail/road planning.
    public static final RegistryObject<Item> SURVEYOR_TOOL = ITEMS.register("surveyor_tool",
            () -> new SurveyorToolItem(new Item.Properties().setId(ITEMS.key("surveyor_tool"))));

    public static final RegistryObject<Item> TRACK_BLUEPRINT = ITEMS.register("track_blueprint",
            () -> new TrackBlueprintItem(new Item.Properties().setId(ITEMS.key("track_blueprint"))));

    public TrainpackKitMod(FMLJavaModLoadingContext context) {
        ITEMS.register(context.getModBusGroup());
        BuildCreativeModeTabContentsEvent.BUS.addListener(TrainpackKitMod::addCreative);
        RegisterCommandsEvent.BUS.addListener(TrainpackKitMod::onRegisterCommands);
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(SURVEYOR_TOOL);
            event.accept(TRACK_BLUEPRINT);
        }
    }

    private static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("trainpackkit")
                .executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "Trainpack Toolkit: surveyor_tool surveys positions, track_blueprint prints rail "
                                    + "length between two right-clicks. Use in creative for Create train planning."), false);
                    return Command.SINGLE_SUCCESS;
                }));
    }
}
