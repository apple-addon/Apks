package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Data Storage/Any.hpp", "AMSKit/Android/library/src/main/cpp/StringUtils.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000b\u0010\u0006J\"\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u000b\u0010\u0010J\u0010\u0010\u000b\u001a\u00020\nH\u0082 ¢\u0006\u0004\b\u000b\u0010\u0003J\u0010\u0010\r\u001a\u00020\u0011H\u0083 ¢\u0006\u0004\b\r\u0010\u0012J\u0010\u0010\u000f\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u000f\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00028\u00000\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "", "value", "(Ljava/lang/String;)V", "", "([B)V", "str", "", "allocate", "Ljava/nio/ByteBuffer;", "data", "", "size", "(Ljava/nio/ByteBuffer;I)V", "Lorg/bytedeco/javacpp/BytePointer;", "()Lorg/bytedeco/javacpp/BytePointer;", "()I", "intoString", "()Ljava/lang/String;", "getData", "()[B", "T", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "cb", "asDataBufferView", "(Loi/l;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"DataBuffer"})
public final class DataBuffer extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.DataBuffer.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/DataBuffer$Companion;", "", "<init>", "()V", "dataBufferToString", "", "dataBuffer", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static final /* synthetic */ java.lang.String access$dataBufferToString(com.apple.mediaservices.amskit.bindings.DataBuffer.Companion r0, com.apple.mediaservices.amskit.bindings.DataBuffer r1) {
                java.lang.String r0 = r0.dataBufferToString(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        @org.bytedeco.javacpp.annotation.StdString
        private final java.lang.String dataBufferToString(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.DataBuffer r1) {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.DataBuffer.access$dataBufferToString(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.DataBuffer$Companion r0 = new com.apple.mediaservices.amskit.bindings.DataBuffer$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.DataBuffer.Companion = r0
            return
    }

    public DataBuffer() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public DataBuffer(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    public DataBuffer(byte[] r3) {
            r2 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r3)
            java.lang.String r1 = "wrap(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            int r3 = r3.length
            r2.allocate(r0, r3)
            return
    }

    public static final /* synthetic */ java.lang.String access$dataBufferToString(com.apple.mediaservices.amskit.bindings.DataBuffer r0) {
            java.lang.String r0 = dataBufferToString(r0)
            return r0
    }

    private final native void allocate();

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    private final native void allocate(@org.bytedeco.javacpp.annotation.Cast({"const char*"}) java.nio.ByteBuffer r1, int r2);

    @org.bytedeco.javacpp.annotation.Cast({"signed char *"})
    private final native org.bytedeco.javacpp.BytePointer data();

    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    private static final native java.lang.String dataBufferToString(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.DataBuffer r0);

    private final native int size();

    public final <T> T asDataBufferView(p308oi.l<? super com.apple.mediaservices.amskit.bindings.DataBufferView, ? extends T> r2) {
            r1 = this;
            java.lang.String r0 = "cb"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.DataBufferView r0 = new com.apple.mediaservices.amskit.bindings.DataBufferView
            r0.<init>(r1)
            java.lang.Object r1 = r2.invoke(r0)     // Catch: java.lang.Throwable -> L12
            r0.close()
            return r1
        L12:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L14
        L14:
            r2 = move-exception
            N5.b0.b(r0, r1)
            throw r2
    }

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

    public final java.lang.String intoString() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.DataBuffer$Companion r0 = com.apple.mediaservices.amskit.bindings.DataBuffer.Companion
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.DataBuffer.Companion.access$dataBufferToString(r0, r1)
            return r1
    }
}
