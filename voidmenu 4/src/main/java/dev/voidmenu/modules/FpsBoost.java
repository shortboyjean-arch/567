package dev.voidmenu.modules;

import dev.voidmenu.setting.BoolSetting;
import dev.voidmenu.setting.IntSetting;
import net.minecraft.client.GraphicsStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.CloudStatus;

/**
 * Trades a few visual extras for frame rate by turning down rendering options
 * while enabled, then restores whatever you had set before.
 */
public class FpsBoost extends Module {
    public final BoolSetting fastGraphics = add(new BoolSetting("fast_graphics", "Fast graphics", true));
    public final BoolSetting hideClouds = add(new BoolSetting("hide_clouds", "Hide clouds", true));
    public final BoolSetting fewerParticles = add(new BoolSetting("fewer_particles", "Minimal particles", true));
    public final BoolSetting noEntityShadows = add(new BoolSetting("no_shadows", "No entity shadows", true));
    public final BoolSetting noSmoothLighting = add(new BoolSetting("no_smooth_lighting", "No smooth lighting", false));
    public final BoolSetting capRenderDistance = add(new BoolSetting("cap_render_distance", "Limit render distance", true));
    public final IntSetting renderDistance = add(new IntSetting("render_distance", "Max render distance", 2, 32, 8, " chunks"));

    private boolean saved;
    private GraphicsStatus prevGraphics;
    private CloudStatus prevClouds;
    private ParticleStatus prevParticles;
    private boolean prevShadows;
    private boolean prevSmoothLighting;
    private int prevRenderDistance;

    public FpsBoost() {
        super("fps_boost", "FPS Boost", "Temporarily lowers graphics settings for a smoother frame rate, and restores them when turned off.", false);
    }

    private void save(Minecraft mc) {
        if (saved) return;
        var o = mc.options;
        prevGraphics = o.graphicsMode().get();
        prevClouds = o.cloudStatus().get();
        prevParticles = o.particles().get();
        prevShadows = o.entityShadows().get();
        prevSmoothLighting = o.ambientOcclusion().get();
        prevRenderDistance = o.renderDistance().get();
        saved = true;
    }

    private void restore(Minecraft mc) {
        if (!saved) return;
        var o = mc.options;
        o.graphicsMode().set(prevGraphics);
        o.cloudStatus().set(prevClouds);
        o.particles().set(prevParticles);
        o.entityShadows().set(prevShadows);
        o.ambientOcclusion().set(prevSmoothLighting);
        o.renderDistance().set(prevRenderDistance);
        saved = false;
    }

    private void apply(Minecraft mc) {
        var o = mc.options;
        if (fastGraphics.value) o.graphicsMode().set(GraphicsStatus.FAST);
        if (hideClouds.value) o.cloudStatus().set(CloudStatus.OFF);
        if (fewerParticles.value) o.particles().set(ParticleStatus.MINIMAL);
        if (noEntityShadows.value) o.entityShadows().set(false);
        if (noSmoothLighting.value) o.ambientOcclusion().set(false);
        if (capRenderDistance.value && o.renderDistance().get() > renderDistance.value) {
            o.renderDistance().set(renderDistance.value);
        }
    }

    @Override
    protected void onToggle() {
        Minecraft mc = Minecraft.getInstance();
        if (enabled) {
            save(mc);
            apply(mc);
        } else {
            restore(mc);
        }
    }

    @Override
    public void tick(Minecraft mc) {
        // Re-apply each tick in case something else (an F3 shortcut, another mod) changes a value back.
        apply(mc);
    }
}
