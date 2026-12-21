package hollowed.sandfound.index;

import hollowed.sandfound.util.CraftingRepairToolRecipe;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.NotNull;

public interface SandboxFoundryRecipeSerializer {

    RecipeSerializer<@NotNull CraftingRepairToolRecipe> CRAFTING_REPAIR_TOOL = register(
            "crafting_special_repair_tool", CraftingRepairToolRecipe.SERIALIZER
    );

    static void initialize() {}

    static <S extends RecipeSerializer<@NotNull T>, T extends Recipe<?>> S register(String id, S serializer) {
        return Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, "sandfound:" + id, serializer);
    }
}