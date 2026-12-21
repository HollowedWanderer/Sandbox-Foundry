package hollowed.sandfound.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import hollowed.sandfound.index.SandboxFoundryRecipeSerializer;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class CraftingRepairToolRecipe extends CustomRecipe {

	private static final MapCodec<CraftingRepairToolRecipe> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
							Codec.STRING.optionalFieldOf("group", "").forGetter(recipe -> recipe.group),
							CraftingBookCategory.CODEC.fieldOf("category").orElse(CraftingBookCategory.MISC).forGetter(recipe -> recipe.category),
							Ingredient.CODEC.listOf(1, 9).fieldOf("ingredients").forGetter(recipe -> recipe.ingredients),
							Codec.BOOL.optionalFieldOf("retain_data", false).forGetter(recipe -> recipe.retainData)
					)
					.apply(instance, CraftingRepairToolRecipe::new)
	);
	public static final StreamCodec<RegistryFriendlyByteBuf, CraftingRepairToolRecipe> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.STRING_UTF8,
			recipe -> recipe.group,
			CraftingBookCategory.STREAM_CODEC,
			recipe -> recipe.category,
			Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()),
			recipe -> recipe.ingredients,
			ByteBufCodecs.BOOL,
			recipe -> recipe.retainData,
			CraftingRepairToolRecipe::new
	);

	public static final RecipeSerializer<CraftingRepairToolRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);

	final String group;
	final CraftingBookCategory category;
	final List<Ingredient> ingredients;
	final boolean retainData;
	@Nullable
	private PlacementInfo ingredientPlacement;

	public CraftingRepairToolRecipe(String group, CraftingBookCategory category, List<Ingredient> ingredients, boolean retainData) {
		this.group = group;
		this.category = category;
		this.ingredients = ingredients;
		this.retainData = retainData;
	}

	@Override
	public @NotNull RecipeSerializer<@NotNull CraftingRepairToolRecipe> getSerializer() {
		return SandboxFoundryRecipeSerializer.CRAFTING_REPAIR_TOOL;
	}

	@Override
	public @NotNull String group() {
		return this.group;
	}

	@Override
	public @NotNull CraftingBookCategory category() {
		return this.category;
	}

	@Override
	public @NotNull PlacementInfo placementInfo() {
		if (this.ingredientPlacement == null) {
			this.ingredientPlacement = PlacementInfo.create(this.ingredients);
		}

		return this.ingredientPlacement;
	}

	@SuppressWarnings("all")
	public boolean matches(CraftingInput craftingRecipeInput, @NotNull Level world) {
		if (craftingRecipeInput.ingredientCount() != this.ingredients.size()) {
			return false;
		} else {
			return craftingRecipeInput.size() == 1 && this.ingredients.size() == 1
					? this.ingredients.getFirst().test(craftingRecipeInput.getItem(0))
					: craftingRecipeInput.stackedContents().canCraft(this, null);
		}
	}

	@Override
	public @NonNull ItemStack assemble(CraftingInput input) {
		ItemStack toolStack = null;

		for (ItemStack stack : input.items()) {
			if (stack.is(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "tools")))) toolStack = stack;
		}

		if (toolStack != null) {
			ItemStack result = retainData ? toolStack.copy() : toolStack.getItem().getDefaultInstance();
			result.setDamageValue(0);
			return result;
		}
		return ItemStack.EMPTY;
	}
}