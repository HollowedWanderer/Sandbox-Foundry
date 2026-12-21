package hollowed.sandfound.index;

import hollowed.sandfound.SandboxFoundry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

@SuppressWarnings("unused")
public class SandboxFoundryItemTags {

    public static final TagKey<Item> WOOD_STONE_TOOLS = of("wood_stone_tools");

    private static TagKey<Item> of(String id) {
        return TagKey.create(Registries.ITEM, SandboxFoundry.id(id));
    }
}
