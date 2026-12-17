package xmc.core.mixin;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.PacketEncoder;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xmc.lib.net.XmcPayloads;

/** Marks tunnel data packets so the compression encoder can leave them raw. */
@Mixin(PacketEncoder.class)
abstract class PacketEncoderMixin {
    @Inject(method = "encode", at = @At("HEAD"))
    private void xmc$markTunnelData(ChannelHandlerContext context, Packet<?> packet, ByteBuf out, CallbackInfo info) {
        XmcCompression.setUncompressed(packet instanceof ClientboundCustomPayloadPacket custom
                && custom.payload() instanceof XmcPayloads.Data);
    }

    @Inject(method = "encode", at = @At("RETURN"))
    private void xmc$clearTunnelData(ChannelHandlerContext context, Packet<?> packet, ByteBuf out, CallbackInfo info) {
        XmcCompression.setUncompressed(false);
    }
}
