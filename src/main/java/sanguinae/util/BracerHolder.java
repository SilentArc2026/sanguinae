package sanguinae.util;

import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;

public interface BracerHolder {
    SimpleInventory sanguinae$getBracerInventory();

    default ItemStack sanguinae$getEquippedBracer() {
        return this.sanguinae$getBracerInventory().getStack(0);
    }

    default void sanguinae$setEquippedBracer(ItemStack stack) {
        this.sanguinae$getBracerInventory().setStack(0, stack);
    }
}
