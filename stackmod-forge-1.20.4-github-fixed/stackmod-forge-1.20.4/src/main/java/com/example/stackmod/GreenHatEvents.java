package com.example.stackmod;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class GreenHatEvents {
    private static final String FLY_TAG = "stackmod_hat_flight";

    private static boolean wearingHat(Player p) {
        return p.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.GREEN_HAT.get());
    }

    // ---- Bất tử khi ĐỘI mũ ----
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onAttack(LivingAttackEvent e) {
        if (e.getEntity() instanceof Player p && wearingHat(p)) e.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onHurt(LivingHurtEvent e) {
        if (e.getEntity() instanceof Player p && wearingHat(p)) e.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onDamage(LivingDamageEvent e) {
        if (e.getEntity() instanceof Player p && wearingHat(p)) e.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onDeath(LivingDeathEvent e) {
        if (e.getEntity() instanceof Player p && wearingHat(p)) {
            e.setCanceled(true);
            p.setHealth(p.getMaxHealth());
        }
    }

    // ---- Bay khi CẦM mũ ở tay trái ----
    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent e) {
        if (e.phase != TickEvent.Phase.END || !(e.player instanceof ServerPlayer p)) return;

        if (wearingHat(p) && p.isOnFire()) p.clearFire();

        CompoundTag data = p.getPersistentData();
        Abilities ab = p.getAbilities();
        boolean holding = p.getOffhandItem().is(ModItems.GREEN_HAT.get());

        if (holding) {
            if (!ab.mayfly) {
                ab.mayfly = true;
                data.putBoolean(FLY_TAG, true);
                p.onUpdateAbilities();
            }
        } else if (data.getBoolean(FLY_TAG)) {
            data.remove(FLY_TAG);
            if (!p.isCreative() && !p.isSpectator()) {
                ab.mayfly = false;
                ab.flying = false;
                p.onUpdateAbilities();
            }
        }
    }
}
