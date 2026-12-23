package com.lunarclientremake;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.lwjgl.input.Keyboard;

@Mod(modid = LunarClientForge.MODID, name = "Lunar Client Forge Remake", version = "1.0.0", clientSideOnly = true)
public class LunarClientForge {
    public static final String MODID = "lunarclientforge";
    private static KeyBinding openMenu;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        openMenu = new KeyBinding("Open Lunar-style menu", Keyboard.KEY_RSHIFT, "Lunar Client Forge");
        ClientRegistry.registerKeyBinding(openMenu);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent event) {
        if (openMenu != null && openMenu.isPressed()) {
            Minecraft.getMinecraft().displayGuiScreen(new LunarMenuScreen());
        }
    }
}
