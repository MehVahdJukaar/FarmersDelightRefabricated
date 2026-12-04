package vectorwing.farmersdelight.common.mixin.refabricated;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.client.gui.CookingPotScreen;
import vectorwing.farmersdelight.client.gui.HUDOverlays;


@Mixin(value = SlotWidget.TooltipProvider.WithDefaultFilledSlot.class)
public class SlotWidgetMixin {

    @ModifyReturnValue(method = "forFilledSlot", at = @At("TAIL"))
    private Tooltip farmersdelightrefabricated$renderCookingPotTooltip(Tooltip original, final Slot slot, final ItemStack contents) {
        if (Minecraft.getInstance().gui.screen() instanceof CookingPotScreen cookingPotScreen && slot.index == 6 && !contents.isEmpty()) {
			return Tooltip.createForItem(CookingPotScreen.createMealDisplayTooltip(slot, cookingPotScreen.getMenu()), contents);
		}
		return original;
	}
}
