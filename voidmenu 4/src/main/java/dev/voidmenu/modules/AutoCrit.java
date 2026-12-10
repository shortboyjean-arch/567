package dev.voidmenu.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import org.lwjgl.glfw.GLFW;

/**
 * Queues a melee attack while the attack key is held, jumps, then performs
 * the attack during the falling critical-hit window.
 */
public class AutoCrit extends Module {
    private boolean waitingForFall;

    public AutoCrit() {
        super("auto_crit", "Auto Crit", "Times queued melee attacks for the falling critical-hit window.", false);
    }

    @Override
    protected void onToggle() {
        waitingForFall = false;
    }

    @Override
    public void tick(Minecraft mc) {
        LocalPlayer player = mc.player;
        if (player == null || mc.gameMode == null || mc.screen != null) {
            waitingForFall = false;
            return;
        }

        boolean attackHeld = mc.options.keyAttack.isDown();
        if (!waitingForFall && attackHeld && player.onGround()) {
            Entity target = currentTarget(mc);
            if (target != null && player.getAttackStrengthScale(0.5F) >= 0.9F) {
                waitingForFall = true;
                mc.options.keyAttack.setDown(false);
                player.jumpFromGround();
            }
            return;
        }

        if (waitingForFall) {
            mc.options.keyAttack.setDown(false);
            Entity target = currentTarget(mc);
            if (target == null || !target.isAlive()) {
                waitingForFall = false;
                return;
            }

            if (!player.onGround() && player.getDeltaMovement().y < 0.0D
                    && player.fallDistance > 0.0F
                    && player.getAttackStrengthScale(0.5F) >= 0.9F) {
                mc.gameMode.attack(player, target);
                player.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
                waitingForFall = false;
            } else if (player.onGround()) {
                // The jump did not produce a usable falling window.
                waitingForFall = false;
            }
        }
    }

    private static Entity currentTarget(Minecraft mc) {
        if (mc.hitResult instanceof EntityHitResult hit) return hit.getEntity();
        return null;
    }
}
