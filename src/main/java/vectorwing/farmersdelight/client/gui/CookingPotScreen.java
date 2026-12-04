package vectorwing.farmersdelight.client.gui;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.UnknownNullability;
import org.jspecify.annotations.NonNull;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.block.entity.container.CookingPotMenu;
import vectorwing.farmersdelight.common.mixin.refabricated.AbstractRecipeBookScreenAccessor;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CookingPotScreen extends AbstractRecipeBookScreen<CookingPotMenu> implements RecipeUpdateListener
{
	private static final Identifier BACKGROUND_TEXTURE = Identifier.fromNamespaceAndPath(FarmersDelight.MODID, "textures/gui/cooking_pot.png");
	private static final Rectangle HEAT_ICON = new Rectangle(47, 55, 17, 15);
	private static final Rectangle PROGRESS_ARROW = new Rectangle(89, 25, 0, 17);

	public CookingPotScreen(CookingPotMenu screenContainer, Inventory inv, Component titleIn) {
		super(screenContainer, new CookingPotRecipeBookComponent(screenContainer), inv, titleIn);
	}

	@Override
	public void init() {
		super.init();
		if (!Configuration.ENABLE_COOKING_POT_RECIPE_BOOK.get()) {
			RecipeBookComponent<?> component = ((AbstractRecipeBookScreenAccessor)this).fdrf$getRecipeBookComponent();
			if (component.isVisible()) {
				component.toggleVisibility();
			}
		}
		titleLabelX = 28;
	}

	@Override
	protected @NonNull ScreenPosition getRecipeBookButtonPosition() {
		return new ScreenPosition(this.leftPos + 5, this.height / 2 - 49);
	}

	private void renderHeatIndicatorTooltip(GuiGraphicsExtractor gui) {
		if (this.isHovering(HEAT_ICON.x, HEAT_ICON.y, HEAT_ICON.width, HEAT_ICON.height, gui.mouseX(), gui.mouseY())) {
			String key = "cooking_pot." + (this.menu.isHeated() ? "heated" : "not_heated");
			gui.setTooltipForNextFrame(TextUtils.container(key), gui.mouseX(), gui.mouseY());
		}
	}

	@Override
	public void extractCarriedItem(GuiGraphicsExtractor graphics) {
		super.extractCarriedItem(graphics);
		renderHeatIndicatorTooltip(graphics);
	}

	public static List<Component> createMealDisplayTooltip(Slot hoveredSlot, CookingPotMenu menu) {
		List<Component> tooltip = new ArrayList<>();

		ItemStack mealStack = hoveredSlot.getItem();
		tooltip.add(Component.translatable(mealStack.getItem().getDescriptionId()).withStyle(mealStack.getRarity().color()));

		ItemStack containerStack = menu.blockEntity.getContainer();
		if (!containerStack.isEmpty()) {
			String container = !containerStack.isEmpty() ? containerStack.getItem().getDescriptionId() : "";
			tooltip.add(TextUtils.container("cooking_pot.served_on", Component.translatable(container)).withStyle(ChatFormatting.GRAY));
		}
		return tooltip;
	}

	@Override
    public void extractBackground(GuiGraphicsExtractor gui) {
        super.extractBackground(gui);
        gui.blit(GuiPipeline.TEXTURED, BACKGROUND_TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256);

		// Render heat icon
		if (this.menu.isHeated()) {
			gui.blit(GuiPipeline.TEXTURED, BACKGROUND_TEXTURE, this.leftPos + HEAT_ICON.x, this.topPos + HEAT_ICON.y, 176, 0, HEAT_ICON.width, HEAT_ICON.height, 256, 256);
		}

		// Render progress arrow
		int l = this.menu.getCookProgressionScaled();
		gui.blit(GuiPipeline.TEXTURED, BACKGROUND_TEXTURE, this.leftPos + PROGRESS_ARROW.x, this.topPos + PROGRESS_ARROW.y, 176, 15, l + 1, PROGRESS_ARROW.height, 256, 256);
	}
}
