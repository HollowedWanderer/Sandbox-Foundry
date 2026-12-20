package hollowed.sandfound.index;

import hollowed.sandfound.SandboxFoundry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class SandboxFoundryBlockTags {

    public static final TagKey<Block> TNT_FORTUNE_ORES = of("tnt_fortune_ores");

    private static TagKey<Block> of(String id) {
        return TagKey.create(Registries.BLOCK, SandboxFoundry.id(id));
    }
}
