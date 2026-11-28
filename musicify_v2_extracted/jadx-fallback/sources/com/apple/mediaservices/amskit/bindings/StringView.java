package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"string_view"})
@org.bytedeco.javacpp.annotation.Namespace("std")
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0013\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\n\u001a\u00020\u0003H\u0083 J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StringView;", "Lorg/bytedeco/javacpp/Pointer;", "value", "Lorg/bytedeco/javacpp/BytePointer;", "size", "", "<init>", "(Lorg/bytedeco/javacpp/BytePointer;I)V", "allocate", "", "data", "getData", "", "string", "", "getString", "()Ljava/lang/String;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"string_view"})
public final class StringView extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.StringView.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0080\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;", "", "<init>", "()V", "T", "", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/StringView;", "block", "withStringView$AMSKit_fullRelease", "(Ljava/lang/String;Loi/l;)Ljava/lang/Object;", "withStringView", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final <T> T withStringView$AMSKit_fullRelease(java.lang.String r3, p308oi.l<? super com.apple.mediaservices.amskit.bindings.StringView, ? extends T> r4) {
                r2 = this;
                java.lang.String r2 = "<this>"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "block"
                kotlin.jvm.internal.l.g(r4, r2)
                org.bytedeco.javacpp.BytePointer r2 = new org.bytedeco.javacpp.BytePointer
                r2.<init>(r3)
                com.apple.mediaservices.amskit.bindings.StringView r0 = new com.apple.mediaservices.amskit.bindings.StringView     // Catch: java.lang.Throwable -> L2b
                int r3 = r3.length()     // Catch: java.lang.Throwable -> L2b
                r1 = 0
                r0.<init>(r2, r3, r1)     // Catch: java.lang.Throwable -> L2b
                java.lang.Object r3 = r4.invoke(r0)     // Catch: java.lang.Throwable -> L24
                r0.close()     // Catch: java.lang.Throwable -> L2b
                r2.close()
                return r3
            L24:
                r3 = move-exception
                throw r3     // Catch: java.lang.Throwable -> L26
            L26:
                r4 = move-exception
                N5.b0.b(r0, r3)     // Catch: java.lang.Throwable -> L2b
                throw r4     // Catch: java.lang.Throwable -> L2b
            L2b:
                r3 = move-exception
                throw r3     // Catch: java.lang.Throwable -> L2d
            L2d:
                r4 = move-exception
                N5.b0.b(r2, r3)
                throw r4
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.StringView$Companion r0 = new com.apple.mediaservices.amskit.bindings.StringView$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.StringView.Companion = r0
            return
    }

    @com.apple.mediaservices.amskit.bindings.DangerousSharedMemoryApi
    private StringView(org.bytedeco.javacpp.BytePointer r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1, r2)
            return
    }

    public /* synthetic */ StringView(org.bytedeco.javacpp.BytePointer r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    private final native void allocate(@org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r1, int r2);

    @org.bytedeco.javacpp.annotation.Cast({"signed char *"})
    private final native org.bytedeco.javacpp.BytePointer data();

    private final native int size();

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

    public final java.lang.String getString() {
            r0 = this;
            byte[] r0 = r0.getData()
            java.lang.String r0 = Gj.w.w(r0)
            return r0
    }
}
