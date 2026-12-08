package sanguinae.entity;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.api.TerraformBoatTypeRegistry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import sanguinae.block.ModBlocks;
import sanguinae.item.ModItems;
import sanguinae.Sanguinae;
import net.minecraft.registry.Registry;

public class ModBoats {

    public static final Identifier CHARRED_BOAT_ID = Identifier.of(Sanguinae.MOD_ID, "charred_boat");
    public static final Identifier CHARRED_CHEST_BOAT_ID = Identifier.of(Sanguinae.MOD_ID, "charred_chest_boat");

    public static final RegistryKey<TerraformBoatType> CHARRED_BOAT_KEY = TerraformBoatTypeRegistry.createKey(CHARRED_BOAT_ID);

    public static void registerBoats() {
        TerraformBoatType charredBoat = new TerraformBoatType.Builder()
                .item(ModItems.CHARRED_BOAT)
                .chestItem(ModItems.CHARRED_CHEST_BOAT)
                .planks(ModBlocks.CHARRED_PLANKS.asItem())
                .build();
        Registry.register(TerraformBoatTypeRegistry.INSTANCE, CHARRED_BOAT_KEY, charredBoat);
    }

}
