package vectorwing.farmersdelight.integration.rrv.cutting;

import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.util.List;

public class CuttingClientRecipeType implements ReliableClientRecipeType {

    public static final CuttingClientRecipeType INSTANCE = new CuttingClientRecipeType();

    @Override
    public Component getDisplayName() {
        return TextUtils.JEI("cutting");
    }

    @Override
    public Identifier getId() {
        return FarmersDelight.id("cutting");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(ModItems.CUTTING_BOARD.get());
    }

    @Override
    public int getDisplayWidth() {
        return 118;
    }

    @Override
    public int getDisplayHeight() {
        return 58;
    }

    @Override
    public Identifier getGuiTexture() {
        return FarmersDelight.id("textures/gui/eiv/cutting_board.png");
    }

    @Override
    public List<ItemStack> getCraftReferences() {
        return List.of(new ItemStack(ModItems.CUTTING_BOARD.get()));
    }
}