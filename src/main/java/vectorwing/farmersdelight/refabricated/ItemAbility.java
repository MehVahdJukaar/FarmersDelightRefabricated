package vectorwing.farmersdelight.refabricated;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.Holder;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import org.jspecify.annotations.NonNull;
import vectorwing.farmersdelight.common.tag.CommonTags;

import java.util.Locale;

public enum ItemAbility implements StringRepresentable {
    //just contains stuff fd has. Could have been hardcoded, Hoping that keeping like this will make it easier to merge
    SWORD_DIG, SHOVEL_DIG, PICKAXE_DIG,
    SHEARS_CARVE, SHEARS_DIG, SHEARS_HARVEST,
    AXE_DIG, AXE_STRIP,
	HOE_DIG,
	KNIFE_DIG, KNIFE_HARVEST, //just add needed ones, same names as neo so we can keep the recipe as is
	SHOVEL_DOUSE, FIRESTARTER_LIGHT;

    @Override
    public String getSerializedName() {
        return this.name().toLowerCase(Locale.ROOT);
    }

    public static final Codec<ItemAbility> CODEC = StringRepresentable.fromEnum(ItemAbility::values);

    public boolean canPerformAction(@NonNull ItemInstance stack) {
        return canPerformAction(stack.typeHolder());
    }

    public boolean canPerformAction(@NonNull Holder<Item> itemHolder) {
        //item ability -> tag

        return switch (this) {
			case SHEARS_CARVE, SHEARS_HARVEST, SHEARS_DIG -> itemHolder.is(ConventionalItemTags.SHEAR_TOOLS);
            case SWORD_DIG -> itemHolder.is(ItemTags.SWORDS);
            case SHOVEL_DIG, SHOVEL_DOUSE -> itemHolder.is(ItemTags.SHOVELS);
            case PICKAXE_DIG -> itemHolder.is(ItemTags.PICKAXES);
            case AXE_DIG, AXE_STRIP -> itemHolder.is(ItemTags.AXES);
			case HOE_DIG -> itemHolder.is(ItemTags.HOES);
			case KNIFE_DIG, KNIFE_HARVEST -> itemHolder.is(CommonTags.Items.TOOLS_KNIFE);
			case FIRESTARTER_LIGHT -> itemHolder.is(ConventionalItemTags.IGNITER_TOOLS);
		};
    }
}
