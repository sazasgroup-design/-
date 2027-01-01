package com.example.flyingboat.mixin;

import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.vehicle.AbstractBoat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class ServerGamePacketListenerMixin {

    @Shadow
    private int clientVehicleIsFloatingTickCount;

    @Inject(method = "tick", at = @At("HEAD"))
    private void preventBoatFlyKick(CallbackInfo ci) {
        ServerGamePacketListenerImpl handler = (ServerGamePacketListenerImpl) (Object) this;
        if (handler.player != null && handler.player.getVehicle() instanceof AbstractBoat) {
            this.clientVehicleIsFloatingTickCount = 0;
        }
    }
}
