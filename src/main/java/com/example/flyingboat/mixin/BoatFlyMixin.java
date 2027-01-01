package com.example.flyingboat.mixin;

import com.example.flyingboat.FlyingBoatClient;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.AbstractBoat;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractBoat.class)
public abstract class BoatFlyMixin extends Entity {

    public BoatFlyMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(CallbackInfo ci) {
        if (!FlyingBoatClient.flyEnabled) {
            return;
        }
        if (!(this.getControllingPassenger() instanceof Player player)) {
            return;
        }

        Vec3 vel = this.getDeltaMovement();
        double vertical = vel.y;

        if (player.jumping) {
            vertical = 0.42;
        } else if (player.isSprinting()) {
            vertical = -0.35;
        } else if (!this.onGround() && !this.isInWater()) {
            vertical = -0.02;
        }

        double speedMultiplier = (player.zza > 0 && !this.onGround() && !this.isInWater()) ? 1.06 : 1.0;
        double vx = Math.max(-1.8, Math.min(1.8, vel.x * speedMultiplier));
        double vz = Math.max(-1.8, Math.min(1.8, vel.z * speedMultiplier));

        this.setDeltaMovement(vx, vertical, vz);
        this.resetFallDistance();
    }
}
