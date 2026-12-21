package hollowed.sandfound.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import hollowed.sandfound.index.SandboxFoundryBlockTags;
import hollowed.sandfound.util.duck.TntJump;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ServerExplosion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ServerExplosion.class)
public class ServerExplosionMixin {

    @Shadow
    @Final
    private ServerLevel level;

    @Shadow
    private static void addOrAppendStack(List<ServerExplosion.StackCollector> stacks, ItemStack stack, BlockPos pos) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Shadow
    @Final
    private Explosion.BlockInteraction blockInteraction;

    @Inject(method = "interactWithBlocks", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"))
    private void tntFortune(List<BlockPos> targetBlocks, CallbackInfo ci, @Local(name = "pos") BlockPos pos, @Local(name = "stacks") List<ServerExplosion.StackCollector> stacks) {
        this.level.getBlockState(pos).onExplosionHit(this.level, pos, (Explosion) this, (stackx, position) -> {

            if (this.level.getBlockState(pos).is(SandboxFoundryBlockTags.TNT_FORTUNE_ORES) && this.blockInteraction == Explosion.BlockInteraction.SANDFOUND_FORTUNE) {
                double random = Math.random();
                if (random >= 0.4) stackx.setCount(stackx.count() + 1);
                if (random >= 0.6) stackx.setCount(stackx.count() + 1);
                if (random >= 0.8) stackx.setCount(stackx.count() + 1);
            }

            addOrAppendStack(stacks, stackx, position);
        });
    }

    @Inject(method = "hurtEntities", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;pushFromExplosion(Lnet/minecraft/world/phys/Vec3;)V"))
    private void applyTntJump(CallbackInfo ci, @Local(name = "entity") Entity entity) {
        if (entity instanceof TntJump tntJump) {
            tntJump.sandfound$setJumping(true);
        }
    }
}
