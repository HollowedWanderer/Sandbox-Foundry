package hollowed.sandfound.mixin;

import hollowed.sandfound.util.TntExplosionDamageCalculator;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.ExplosionDamageCalculator;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PrimedTnt.class)
public class StrongerTNTMixin {

    @Shadow
    private float explosionPower;

    @Inject(method = "<init>*", at = @At("TAIL"))
    private void increaseExplosionPower(CallbackInfo ci) {
        this.explosionPower += 1;
    }



    @ModifyArg(method = "explode", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;explode(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;Lnet/minecraft/world/level/ExplosionDamageCalculator;DDDFZLnet/minecraft/world/level/Level$ExplosionInteraction;)V"), index = 2)
    private @NonNull ExplosionDamageCalculator modifyExplosionDamageCalculator(@Nullable ExplosionDamageCalculator damageCalculator) {
        return damageCalculator == null ? new TntExplosionDamageCalculator((Entity) (Object) this) : damageCalculator;
    }
}
