package com.apple.mediaservices.amskit.datastorage;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/AnyMapAdapter.hpp"})
@org.bytedeco.javacpp.annotation.Name({"AMSCore::AnyVector"})
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0006\u0010\u0006\u001a\u00020\u0007J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0087 J\u0013\u0010\u000b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0087 J\u0013\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u0000H\u0087 ¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "wrap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "pushBack", "value", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "pushBackWithMove", "isEqualTo", "", "other", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMSAnyVectorImpl extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl$Companion;", "", "<init>", "()V", "decode", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyVectorImpl;", "json", "", "hash", "", "any", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"decodeVector"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyVectorImpl decode(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DataBuffer"}) java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyVectorImpl r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl.decode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"hash<AMSCore::AnyVector>{}"})
        @org.bytedeco.javacpp.annotation.Namespace("::std")
        public final int hash(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1) {
                r0 = this;
                int r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl.hash(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl$Companion r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl.Companion = r0
            return
    }

    public AMSAnyVectorImpl() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private final native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"decodeVector"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyVectorImpl decode(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DataBuffer"}) java.lang.String r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"hash<AMSCore::AnyVector>{}"})
    @org.bytedeco.javacpp.annotation.Namespace("::std")
    public static final native int hash(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r0);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1);

    @org.bytedeco.javacpp.annotation.Name({"push_back"})
    public final native void pushBack(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1);

    @org.bytedeco.javacpp.annotation.Name({"push_back"})
    public final native void pushBackWithMove(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1);

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyVector wrap() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyVector
            r0.<init>(r1)
            return r0
    }
}
