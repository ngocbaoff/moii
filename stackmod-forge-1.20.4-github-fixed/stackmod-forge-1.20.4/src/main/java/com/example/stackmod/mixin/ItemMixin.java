package com.example.stackmod.mixin;

import com.example.stackmod.StackConfig;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {
    /** Mọi item vốn xếp chồng được (16/64...) => nâng lên MAX_STACK. Item stack 1 (đồ, giáp) giữ nguyên. */
    @Inject(method = "getMaxStackSize()I", at = @At("RETURN"), cancellable = true)
    private void stackmod$maxStack(CallbackInfoReturnable<Integer> cir) {
        if (cir.getReturnValue() > 1) {
            cir.setReturnValue(StackConfig.MAX_STACK);
        }
    }
}
