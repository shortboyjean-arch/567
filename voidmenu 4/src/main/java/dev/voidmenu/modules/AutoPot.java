package dev.voidmenu.modules;

import dev.voidmenu.setting.IntSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Uses a splash potion from the configured hotbar slot when health is low.
 * Put a healing splash potion in that slot and aim at the ground before use.
 */
public class AutoPot extends Module {
    public final IntSetting health = add(new IntSetting("health", "Use below", 1, 20, 10, " HP"));
    public final IntSetting slot = add(new IntSetting("slot", "Potion hotbar slot", 1, 9, 1, ""));
    private int cooldown;

    public AutoPot() {
        super("auto_pot", "Auto Pot", "Uses the selected hotbar splash potion when your health is low.", false);
    }

    @Override
    protected void onToggle() {
        cooldown = 0;
    }

    @Override
    public void tick(Minecraft mc) {
        LocalPlayer player = mc.player;
        if (player == null || mc.gameMode == null || mc.screen != null) return;
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (player.getHealth() > health.value || player.isUsingItem()) return;

        Inventory inventory = player.getInventory();
        int targetSlot = slot.value - 1;
        ItemStack potion = inventory.getItem(targetSlot);
        if (!potion.is(Items.SPLASH_POTION)) return;

        int previousSlot = inventory.getSelectedSlot();
        inventory.setSelectedSlot(targetSlot);
        mc.gameMode.useItem(player, InteractionHand.MAIN_HAND);
        inventory.setSelectedSlot(previousSlot);
        cooldown = 20;
    }
}
