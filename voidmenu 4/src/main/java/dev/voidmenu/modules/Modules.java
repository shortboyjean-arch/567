package dev.voidmenu.modules;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;

public final class Modules {
    public static final List<Module> ALL = new ArrayList<>();
    public static ChestEsp CHEST;
    public static PlayerEsp PLAYER;
    public static HitboxEsp HITBOX;
    public static OreEsp ORE;
    public static FpsOverlay FPS;
    public static AutoEat AUTO_EAT;
    public static FpsBoost FPS_BOOST;
    public static AutoTotem AUTO_TOTEM;
    public static AutoPot AUTO_POT;
    public static AutoCrit AUTO_CRIT;

    private Modules() {}

    public static void init() {
        CHEST = add(new ChestEsp());
        PLAYER = add(new PlayerEsp());
        HITBOX = add(new HitboxEsp());
        ORE = add(new OreEsp());
        FPS = add(new FpsOverlay());
        AUTO_EAT = add(new AutoEat());
        FPS_BOOST = add(new FpsBoost());
        AUTO_TOTEM = add(new AutoTotem());
        AUTO_POT = add(new AutoPot());
        AUTO_CRIT = add(new AutoCrit());
    }

    private static <T extends Module> T add(T m) {
        ALL.add(m);
        return m;
    }

    public static void tick(Minecraft mc) {
        for (Module m : ALL) {
            if (m.enabled) m.tick(mc);
        }
    }
}
