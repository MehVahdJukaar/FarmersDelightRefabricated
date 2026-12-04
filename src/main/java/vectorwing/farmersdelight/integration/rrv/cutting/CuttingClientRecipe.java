package vectorwing.farmersdelight.integration.rrv.cutting;

import cc.cassian.rrv.api.recipe.ReliableClientRecipe;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import org.jspecify.annotations.NonNull;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.crafting.ingredient.ChanceResult;

import java.util.*;

public class CuttingClientRecipe implements ReliableClientRecipe {

    private final LinkedHashMap<SlotContent, Float> rollableResults;
    private final SlotContent ingredient;
    private final List<SlotContent> results;
    private final SlotContent tool;
	private final Identifier id;

	public CuttingClientRecipe(Identifier identifier, Ingredient input, List<ItemStackTemplate> results, Ingredient tool, List<ChanceResult> rollableResults) {
		this.id = identifier;
		this.results = new ArrayList<>();
		this.rollableResults = new LinkedHashMap<>();


		results.forEach(ingredient -> {
			this.results.add(SlotContent.of(ingredient));
		});

		rollableResults.forEach(ingredient -> {
			this.rollableResults.put(SlotContent.of(ingredient.stack()), ingredient.chance());
		});

		this.ingredient = SlotContent.of(input);
		this.tool = SlotContent.of(tool);
	}

	@Override
    public ReliableClientRecipeType getType() {
        return CuttingClientRecipeType.INSTANCE;
    }

	@Override
	public Identifier getId() {
		return id;
	}

	@Override
	public void addSlots(SlotPlacementDefinition builder) {
		builder.addItemSlot(16, 28).bindSlot(ingredient);
		builder.addItemSlot(tool, 16, 8);
        for (Map.Entry<SlotContent, Float> result : rollableResults.entrySet()) {
            var chance = result.getValue();
			var slot = builder.addItemSlot(75, 20).bindSlot(result.getKey());
            if (chance != 1.0) {
                slot.bindOptionalSlot(CuttingSlotRenderer.CHANCE_OUTPUT);
                slot.addAdditionalStackModifier((stack, tooltip) -> {
                    tooltip.add(Component.literal("Production chance: %s%%".formatted(chance * 100)).setStyle(Style.EMPTY.withColor(TextColor.fromLegacyFormat(ChatFormatting.GOLD))));
                });
            } else {
                slot.bindOptionalSlot(CuttingSlotRenderer.GUARANTEED_OUTPUT);
            }
        }
    }

	public interface CuttingSlotRenderer {
        Identifier SLOT_TEXTURE = FarmersDelight.id("textures/gui/jei/cutting_board.png");

        RecipeViewMenu.OptionalSlotRenderer GUARANTEED_OUTPUT = (guiGraphics, mouseX, mouseY, partialTicks) -> guiGraphics.blit(GuiPipeline.TEXTURED, SLOT_TEXTURE, 0,0,0,58, 18,18, 256,256);
        RecipeViewMenu.OptionalSlotRenderer CHANCE_OUTPUT = (guiGraphics, mouseX, mouseY, partialTicks) -> guiGraphics.blit(GuiPipeline.TEXTURED, SLOT_TEXTURE, 0,0,18,58, 18,18, 256,256);

        void render(GuiGraphicsExtractor var1, int var2, int var3, float var4);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return Collections.singletonList(this.ingredient);
    }

    @Override
    public List<SlotContent> getResults() {
        return this.results;
    }

}