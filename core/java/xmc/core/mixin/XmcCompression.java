package xmc.core.mixin;

/** Per-thread marker set by the packet encoder for tunnel data packets. */
final class XmcCompression {
    private static final ThreadLocal<Boolean> UNCOMPRESSED = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private XmcCompression() {
    }

    static void setUncompressed(boolean value) {
        UNCOMPRESSED.set(value);
    }

    static boolean isUncompressed() {
        return UNCOMPRESSED.get();
    }
}
