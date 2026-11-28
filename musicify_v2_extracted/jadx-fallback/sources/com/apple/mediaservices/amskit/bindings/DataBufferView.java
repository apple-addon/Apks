package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Data Storage/Any.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0013\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u001d\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0082 J\t\u0010\r\u001a\u00020\u0007H\u0083 J\t\u0010\b\u001a\u00020\tH\u0086 J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0007¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "Lorg/bytedeco/javacpp/Pointer;", "dataBuffer", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V", "value", "Lorg/bytedeco/javacpp/BytePointer;", "size", "", "(Lorg/bytedeco/javacpp/BytePointer;I)V", "allocate", "", "data", "getData", "", "getDataAsByteBuffer", "Ljava/nio/ByteBuffer;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"DataBufferView"})
public final class DataBufferView extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.DataBufferView.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0080\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/DataBufferView$Companion;", "", "<init>", "()V", "T", "", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "block", "withDataBufferView$AMSKit_fullRelease", "([BLoi/l;)Ljava/lang/Object;", "withDataBufferView", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final <T> T withDataBufferView$AMSKit_fullRelease(byte[] r5, p308oi.l<? super com.apple.mediaservices.amskit.bindings.DataBufferView, ? extends T> r6) {
                r4 = this;
                java.lang.String r4 = "<this>"
                kotlin.jvm.internal.l.g(r5, r4)
                java.lang.String r4 = "block"
                kotlin.jvm.internal.l.g(r6, r4)
                java.nio.ByteBuffer r4 = java.nio.ByteBuffer.wrap(r5)
                org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer     // Catch: java.lang.Throwable -> L39
                r0.<init>(r4)     // Catch: java.lang.Throwable -> L39
                com.apple.mediaservices.amskit.bindings.DataBufferView r1 = new com.apple.mediaservices.amskit.bindings.DataBufferView     // Catch: java.lang.Throwable -> L32
                int r2 = r5.length     // Catch: java.lang.Throwable -> L32
                r3 = 0
                r1.<init>(r0, r2, r3)     // Catch: java.lang.Throwable -> L32
                java.lang.Object r6 = r6.invoke(r1)     // Catch: java.lang.Throwable -> L2b
                r1.close()     // Catch: java.lang.Throwable -> L32
                r0.close()     // Catch: java.lang.Throwable -> L39
                java.lang.ref.Reference.reachabilityFence(r5)
                java.lang.ref.Reference.reachabilityFence(r4)
                return r6
            L2b:
                r6 = move-exception
                throw r6     // Catch: java.lang.Throwable -> L2d
            L2d:
                r2 = move-exception
                N5.b0.b(r1, r6)     // Catch: java.lang.Throwable -> L32
                throw r2     // Catch: java.lang.Throwable -> L32
            L32:
                r6 = move-exception
                throw r6     // Catch: java.lang.Throwable -> L34
            L34:
                r1 = move-exception
                N5.b0.b(r0, r6)     // Catch: java.lang.Throwable -> L39
                throw r1     // Catch: java.lang.Throwable -> L39
            L39:
                r6 = move-exception
                java.lang.ref.Reference.reachabilityFence(r5)
                java.lang.ref.Reference.reachabilityFence(r4)
                throw r6
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.DataBufferView$Companion r0 = new com.apple.mediaservices.amskit.bindings.DataBufferView$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.DataBufferView.Companion = r0
            return
    }

    public DataBufferView(com.apple.mediaservices.amskit.bindings.DataBuffer r2) {
            r1 = this;
            java.lang.String r0 = "dataBuffer"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    @com.apple.mediaservices.amskit.bindings.DangerousSharedMemoryApi
    private DataBufferView(org.bytedeco.javacpp.BytePointer r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1, r2)
            return
    }

    public /* synthetic */ DataBufferView(org.bytedeco.javacpp.BytePointer r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.DataBuffer r1);

    private final native void allocate(@org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.Cast({"std::size_t"}) int r2);

    @org.bytedeco.javacpp.annotation.Cast({"signed char *"})
    private final native org.bytedeco.javacpp.BytePointer data();

    public final byte[] getData() {
            r2 = this;
            int r0 = r2.size()
            byte[] r0 = new byte[r0]
            org.bytedeco.javacpp.BytePointer r2 = r2.data()
            r2.get(r0)     // Catch: java.lang.Throwable -> L11
            r2.close()
            return r0
        L11:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L13
        L13:
            r1 = move-exception
            N5.b0.b(r2, r0)
            throw r1
    }

    @com.apple.mediaservices.amskit.bindings.DangerousSharedMemoryApi
    public final java.nio.ByteBuffer getDataAsByteBuffer() {
            r3 = this;
            org.bytedeco.javacpp.BytePointer r0 = r3.data()
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L1e
            long r1 = (long) r3     // Catch: java.lang.Throwable -> L1e
            org.bytedeco.javacpp.BytePointer r3 = r0.capacity(r1)     // Catch: java.lang.Throwable -> L1e
            org.bytedeco.javacpp.BytePointer r3 = r3.limit(r1)     // Catch: java.lang.Throwable -> L1e
            java.nio.ByteBuffer r3 = r3.asByteBuffer()     // Catch: java.lang.Throwable -> L1e
            r0.close()
            java.lang.String r0 = "use(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
        L1e:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L20
        L20:
            r1 = move-exception
            N5.b0.b(r0, r3)
            throw r1
    }

    public final native int size();
}
