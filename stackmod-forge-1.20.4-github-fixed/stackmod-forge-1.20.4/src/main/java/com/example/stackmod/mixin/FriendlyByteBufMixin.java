package com.example.stackmod.mixin;

import com.example.stackmod.StackConfig;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.FriendlyByteBuf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Vanilla gửi số lượng item qua mạng dạng BYTE. Đổi sang VarInt để client thấy đúng số lượng lớn.
 */
@Mixin(FriendlyByteBuf.class)
public abstract class FriendlyByteBufMixin {

    @Redirect(method = {"writeItem", "writeItemStack"},
            at = @At(value = "INVOKE", target = "Lnet/minecraft/network/FriendlyByteBuf;writeByte(I)Lio/netty/buffer/ByteBuf;"),
            require = 0)
    private ByteBuf stackmod$writeCount(FriendlyByteBuf buf, int count) {
        return buf.writeVarInt(count);
    }

    @Redirect(method = "readItem",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/network/FriendlyByteBuf;readByte()B"),
            require = 0)
    private byte stackmod$readCount(FriendlyByteBuf buf) {
        int count = buf.readVarInt();
        StackConfig.NET_COUNT.set(count);
        return (byte) Math.min(count, 127);
    }

    @ModifyVariable(method = "readItem", at = @At("STORE"), ordinal = 0, require = 0)
    private int stackmod$fixCount(int original) {
        Integer real = StackConfig.NET_COUNT.get();
        if (real != null) {
            StackConfig.NET_COUNT.remove();
            return real;
        }
        return original;
    }
}
