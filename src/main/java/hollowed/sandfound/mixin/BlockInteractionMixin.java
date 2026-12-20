package hollowed.sandfound.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets = "net.minecraft.world.level.Explosion$BlockInteraction")
public enum BlockInteractionMixin {
    SANDFOUND_FORTUNE(true);

    @Shadow
    BlockInteractionMixin(final boolean shouldAffectBlocklikeEntities) {
    }
}
