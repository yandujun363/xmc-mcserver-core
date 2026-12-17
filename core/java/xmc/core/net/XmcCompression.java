package xmc.core.net;

/** Per-thread marker set by the packet encoder for tunnel data packets. */
public final class XmcCompression {
    private static final ThreadLocal<Boolean> UNCOMPRESSED = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private XmcCompression() {
    }

    public static void setUncompressed(boolean value) {
        UNCOMPRESSED.set(value);
    }

    public static boolean isUncompressed() {
        return UNCOMPRESSED.get();
    }
}
