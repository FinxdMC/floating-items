package com.finxd.floatingitems;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;

@Mod.EventBusSubscriber(modid = FloatingItems.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {

    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static boolean enableMod;
    public static int itemBehaviour;

    public static final ForgeConfigSpec.BooleanValue ENABLE_MOD = BUILDER
            .comment(" Should items be floaty?")
            .define("enableMod", true);

    public static final ForgeConfigSpec.IntValue ITEM_BEHAVIOUR = BUILDER
            .comment("")
            .comment(" How items should behave?")
            .comment(" 0 = Vanilla NoGravity behaviour: Items float around for a short bit when spawned and will stop moving after that")
            .comment(" 1 = (Default) Same as 0, but with minimal vertical movement so items won't float too high up")
            .comment(" 2 = Items will not move in any direction no matter what and stay frozen in air")
            .comment(" 3 = Items float upwards slowly")
            .comment(" 4 = Items float upwards fast, pretty much reversed gravity for items")
            .defineInRange("itemBehaviour", 1, 0, 4);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    @SubscribeEvent
    public static void onConstructModEvent(final FMLConstructModEvent event) {
        final ModLoadingContext context = ModLoadingContext.get();
        context.registerConfig(ModConfig.Type.SERVER, SPEC);
    }

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        enableMod = ENABLE_MOD.get();
        itemBehaviour = ITEM_BEHAVIOUR.get();
    }
}
