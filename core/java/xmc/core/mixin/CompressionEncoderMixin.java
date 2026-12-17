package xmc.core.mixin;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.CompressionEncoder;
import net.minecraft.network.VarInt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xmc.core.net.XmcCompression;

/** Writes tunnel data packets with dataLength 0 instead of compressing them. */
@Mixin(CompressionEncoder.class)
abstract class CompressionEncoderMixin {
    @Inject(method = "encode", at = @At("HEAD"), cancellable = true)
    private void xmc$writeTunnelDataUncompressed(ChannelHandlerContext context, ByteBuf in, ByteBuf out,
                                                 CallbackInfo info) {
        if (!XmcCompression.isUncompressed()) {
            return;
        }
        VarInt.write(out, 0);
        out.writeBytes(in);
        XmcCompression.setUncompressed(false);
        info.cancel();
    }
}
