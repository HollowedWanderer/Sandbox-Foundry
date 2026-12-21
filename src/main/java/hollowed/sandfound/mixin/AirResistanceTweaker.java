package hollowed.sandfound.mixin;

import hollowed.sandfound.util.duck.TntJump;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityFluidInteraction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class AirResistanceTweaker implements TntJump {

    @Shadow
    private boolean onGround;

    @Shadow
    public abstract Vec3 getDeltaMovement();

    @Shadow
    public abstract void setDeltaMovement(double xd, double yd, double zd);

    @Shadow
    public abstract boolean isSpectator();

    @Shadow
    public boolean syncVelocity;
    @Shadow
    @Final
    protected EntityFluidInteraction fluidInteraction;
    @Unique
    private boolean tntJumping;

    @Override
    public boolean sandfound$getJumping() {
        return tntJumping;
    }

    @Override
    public void sandfound$setJumping(boolean jumping) {
        this.tntJumping = jumping;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void reduceTntJumpAirResistance(CallbackInfo ci) {
        Entity entity = (Entity) (Object) this;
        if (entity instanceof LivingEntity livingEntity) {
            Vec3 velocity = this.getDeltaMovement();
            if (livingEntity instanceof Player player && player.isFallFlying()) {
                this.tntJumping = false;
                return;
            }

            if (this.tntJumping && !this.isSpectator()) {
                double airResistanceCounter = 1.075;

                if (!this.onGround) {
                    this.setDeltaMovement(velocity.x * airResistanceCounter, velocity.y, velocity.z * airResistanceCounter);
                    this.syncVelocity = true;
                }
            }
        }

        if (this.onGround || this.fluidInteraction.isInFluid()) this.tntJumping = false;
    }
}
