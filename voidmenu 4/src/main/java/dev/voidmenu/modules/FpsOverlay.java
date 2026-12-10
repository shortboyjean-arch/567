package dev.voidmenu.modules;

import dev.voidmenu.render.Draw;
import dev.voidmenu.setting.BoolSetting;
import dev.voidmenu.setting.ChoiceSetting;
import dev.voidmenu.setting.ColorSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

/** Not an ESP feature, so it works everywhere. */
public class FpsOverlay extends Module {
    public final ChoiceSetting position = add(new ChoiceSetting("position", "Position",
            new String[]{"Top left", "Top right", "Bottom left", "Bottom right"}, 0));
    public final BoolSetting background = add(new BoolSetting("background", "Background", true));
    public final BoolSetting colorByFps = add(new BoolSetting("color_by_fps", "Color by FPS", false));
    public final ColorSetting color = add(new ColorSetting("color", "Text color", 0xA66CFF));

    public FpsOverlay() {
        super("fps_overlay", "FPS Overlay", "Shows your frames per second on screen.", false);
        this.enabled = true;
    }

    public void renderHud(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (!enabled || mc.options.hideGui || mc.player == null) return;
        Font font = mc.font;
        int fps = mc.getFps();
        String text = fps + " FPS";
        int w = font.width(text);
        int margin = 4;
        int x = (position.index % 2 == 0) ? margin + 2 : g.guiWidth() - w - margin - 2;
        int y = (position.index < 2) ? margin + 2 : g.guiHeight() - 9 - margin - 2;
        if (background.value) {
            g.fill(x - 3, y - 2, x + w + 3, y + 10, 0xB0141418);
            g.fill(x - 3, y - 2, x - 2, y + 10, Draw.argb(0xA66CFF));
        }
        int c;
        if (colorByFps.value) {
            c = fps >= 60 ? 0xFF4CE66B : fps >= 30 ? 0xFFFFC23A : 0xFFFF4D4D;
        } else {
            c = Draw.argb(color.rgb);
        }
        g.drawString(font, text, x, y, c, true);
    }
}
