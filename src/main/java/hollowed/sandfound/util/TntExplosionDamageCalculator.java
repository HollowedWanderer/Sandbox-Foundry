package hollowed.sandfound.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EntityBasedExplosionDamageCalculator;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

public class TntExplosionDamageCalculator extends EntityBasedExplosionDamageCalculator {

    public TntExplosionDamageCalculator(Entity source) {
        super(source);
    }

    @Override
    public @NonNull Optional<Float> getBlockExplosionResistance(
            final @NonNull Explosion explosion, final @NonNull BlockGetter level, final @NonNull BlockPos pos, final @NonNull BlockState block, final @NonNull FluidState fluid
    ) {
        Optional<Float> resistance = super.getBlockExplosionResistance(explosion, level, pos, block, fluid);
        if (resistance.isPresent() && !fluid.is(Fluids.WATER)) resistance = Optional.of(resistance.get() * 0.25F);
        return resistance;
    }

    @Override
    public float getEntityDamageAmount(@NonNull Explosion explosion, @NonNull Entity entity, float exposure) {
        return entity.is(EntityTypes.ITEM) ? 0 : super.getEntityDamageAmount(explosion, entity, exposure) * 0.65F;
    }

    @Override
    public float getKnockbackMultiplier(@NonNull Entity entity) {
        return super.getKnockbackMultiplier(entity) * 3;
    }
}
