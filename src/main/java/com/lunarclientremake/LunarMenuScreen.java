package com.lunarclientremake;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Client menu layout using textures already present in Resources/1.8.9.
 * This is an initial functional layout shell, not a claim of full Lunar parity.
 */
public class LunarMenuScreen extends GuiScreen {
    private static final ResourceLocation PANORAMA =
            new ResourceLocation("lunar", "backgrounds/panorama_0.png");
    private static final ResourceLocation LOGO =
            new ResourceLocation("lunar", "animatedlogo/128/logo_128_no_stars.png");

    private final String[] sections = {"Mods", "HUD", "Settings", "Profiles"};
    private final String[] modNames = {
            "Keystrokes", "CPS", "FPS", "Coordinates", "Ping", "ToggleSneak",
            "Zoom", "Crosshair", "Freelook", "Armor Status", "Potion Effects",
            "1.7 Visuals", "Time Changer", "Waypoints", "Nick Hider", "Item Physics"
    };
    private final boolean[] enabled = new boolean[modNames.length];
    private final List<GuiButton> dynamicButtons = new ArrayList<GuiButton>();
    private int selectedSection = 0;
    private int scroll = 0;

    @Override
    public void initGui() {
        buttonList.clear();
        dynamicButtons.clear();
        int left = Math.max(18, width / 2 - 310);
        int top = Math.max(18, height / 2 - 205);
        int panelWidth = Math.min(620, width - 36);
        int panelHeight = Math.min(410, height - 36);
        int sidebarWidth = 145;

        for (int i = 0; i < sections.length; i++) {
            GuiButton b = new GuiButton(10 + i, left + 12, top + 92 + i * 34,
                    sidebarWidth - 24, 25, sections[i]);
            buttonList.add(b);
        }

        if (selectedSection == 0) {
            int contentX = left + sidebarWidth + 18;
            int contentY = top + 76;
            int tileW = (panelWidth - sidebarWidth - 54) / 2;
            int tileH = 42;
            for (int i = scroll; i < Math.min(modNames.length, scroll + 12); i++) {
                int visible = i - scroll;
                int col = visible % 2;
                int row = visible / 2;
                GuiButton b = new GuiButton(100 + i,
                        contentX + col * (tileW + 10),
                        contentY + row * (tileH + 9),
                        tileW, tileH, modNames[i] + (enabled[i] ? "  ON" : "  OFF"));
                buttonList.add(b);
                dynamicButtons.add(b);
            }
        } else if (selectedSection == 1) {
            buttonList.add(new GuiButton(200, left + sidebarWidth + 22, top + 105, 190, 28, "Edit HUD Layout"));
            buttonList.add(new GuiButton(201, left + sidebarWidth + 22, top + 143, 190, 28, "HUD Scale"));
        } else if (selectedSection == 2) {
            buttonList.add(new GuiButton(300, left + sidebarWidth + 22, top + 105, 190, 28, "General Settings"));
            buttonList.add(new GuiButton(301, left + sidebarWidth + 22, top + 143, 190, 28, "Video Settings"));
            buttonList.add(new GuiButton(302, left + sidebarWidth + 22, top + 181, 190, 28, "Controls"));
        } else {
            buttonList.add(new GuiButton(400, left + sidebarWidth + 22, top + 105, 190, 28, "Default Profile"));
            buttonList.add(new GuiButton(401, left + sidebarWidth + 22, top + 143, 190, 28, "Create Profile"));
        }
        buttonList.add(new GuiButton(999, left + panelWidth - 94, top + panelHeight - 38, 78, 22, "Close"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 999) {
            mc.displayGuiScreen(null);
            return;
        }
        if (button.id >= 10 && button.id < 10 + sections.length) {
            selectedSection = button.id - 10;
            scroll = 0;
            initGui();
            return;
        }
        if (button.id >= 100 && button.id < 100 + modNames.length) {
            int index = button.id - 100;
            enabled[index] = !enabled[index];
            initGui();
        }
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int wheel = org.lwjgl.input.Mouse.getEventDWheel();
        if (selectedSection == 0 && wheel != 0) {
            int maxScroll = Math.max(0, modNames.length - 12);
            scroll = Math.max(0, Math.min(maxScroll, scroll + (wheel < 0 ? 2 : -2)));
            initGui();
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        int left = Math.max(18, width / 2 - 310);
        int top = Math.max(18, height / 2 - 205);
        int panelWidth = Math.min(620, width - 36);
        int panelHeight = Math.min(410, height - 36);

        mc.getTextureManager().bindTexture(PANORAMA);
        drawModalRectWithCustomSizedTexture(0, 0, 0, 0, width, height, 256, 256);
        drawRect(0, 0, width, height, 0x99000000);

        // Main Lunar-style client panel and navigation rail.
        drawRect(left, top, left + panelWidth, top + panelHeight, 0xF0181A20);
        drawRect(left, top, left + 1, top + panelHeight, 0xFF343943);
        drawRect(left, top, left + 145, top + panelHeight, 0xF0101217);
        drawRect(left + 145, top + 1, left + 146, top + panelHeight - 1, 0xFF30343D);

        mc.getTextureManager().bindTexture(LOGO);
        drawModalRectWithCustomSizedTexture(left + 17, top + 17, 0, 0, 34, 34, 128, 128);
        fontRendererObj.drawString("LUNAR CLIENT", left + 60, top + 22, 0xFFFFFFFF);
        fontRendererObj.drawString("1.8.9", left + 60, top + 36, 0xFF9299A6);

        String heading = sections[selectedSection].toUpperCase();
        fontRendererObj.drawString(heading, left + 166, top + 25, 0xFFFFFFFF);
        fontRendererObj.drawString("Select a feature to configure", left + 166, top + 42, 0xFF9299A6);

        if (selectedSection == 0) {
            fontRendererObj.drawString("MODS", left + 166, top + 62, 0xFFB7C0D0);
            fontRendererObj.drawString("Scroll to view more modules", left + panelWidth - 190, top + 62, 0xFF747D8B);
        } else if (selectedSection == 1) {
            fontRendererObj.drawString("Customize the position and scale of your HUD elements.", left + 166, top + 72, 0xFFB7C0D0);
        } else if (selectedSection == 2) {
            fontRendererObj.drawString("Client preferences and game integration.", left + 166, top + 72, 0xFFB7C0D0);
        } else {
            fontRendererObj.drawString("Switch or create saved configurations.", left + 166, top + 72, 0xFFB7C0D0);
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
