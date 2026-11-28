package com.apple.mediaservices.amskit.datastorage;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Data Storage/Any.hpp", "AMSKit/Core/Data Storage/JsonDecode.hpp", "AMSKit/Core/Data Storage/JsonEncode.hpp"})
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 !2\u00020\u0001:\u0001!B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u000b¢\u0006\u0004\b\u0002\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u0002\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0002\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0019H\u0097 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\r\u001a\u00020\u0001H\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0010\u001a\u00020\u0014H\u0086 J\t\u0010\u001a\u001a\u00020\u001bH\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0004\u001a\u00020\u0007H\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0004\u001a\u00020\tH\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0004\u001a\u00020\u000bH\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0004\u001a\u00020\u001cH\u0086 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0005H\u0087 J\u0013\u0010\u001f\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0005H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0007H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\tH\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u000bH\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0019H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0011H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0014H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0000H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020 H\u0087 ¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "value", "", "(J)V", "", "(D)V", "", "(Z)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "str", "", "([B)V", "map", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "vector", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)V", "wrap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "toString", "", "allocate", "", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "isEqualTo", "other", "isEqualToULong", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Any"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public final class AMSAnyImpl extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u001b\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0087 J\u0013\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u0007H\u0087 J\u0013\u0010\u000f\u001a\u00020\t2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0087 J\u0013\u0010\u0012\u001a\u00020\r2\b\b\u0001\u0010\u0013\u001a\u00020\tH\u0087 ¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;", "", "<init>", "()V", "decode", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;", "json", "", "fromDataBuffer", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "buffer", "", "size", "", "fromString", "fromULong", "value", "", "hash", "any", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        @org.bytedeco.javacpp.annotation.Name({"decode"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::JsonData")
        @org.bytedeco.javacpp.annotation.Optional
        public final com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl decode(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DataBufferView"}) java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.decode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final com.apple.mediaservices.amskit.datastorage.AMSAnyImpl fromDataBuffer(@org.bytedeco.javacpp.annotation.Cast({"const char *"}) byte[] r1, int r2) {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.fromDataBuffer(r1, r2)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final com.apple.mediaservices.amskit.datastorage.AMSAnyImpl fromString(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.fromString(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final com.apple.mediaservices.amskit.datastorage.AMSAnyImpl fromULong(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.fromULong(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"hash<AMSCore::Any>{}"})
        @org.bytedeco.javacpp.annotation.Namespace("::std")
        public final int hash(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1) {
                r0 = this;
                int r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.hash(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl$Companion r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.Companion = r0
            return
    }

    public AMSAnyImpl() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public AMSAnyImpl(double r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public AMSAnyImpl(long r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public AMSAnyImpl(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    public AMSAnyImpl(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2) {
            r1 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    public AMSAnyImpl(com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r2) {
            r1 = this;
            java.lang.String r0 = "vector"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    public AMSAnyImpl(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public AMSAnyImpl(byte[] r2) {
            r1 = this;
            java.lang.String r0 = "str"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            org.bytedeco.javacpp.Pointer r0 = new org.bytedeco.javacpp.Pointer
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)
            r0.<init>(r2)
            r1.allocate(r0)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"decode"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::JsonData")
    @org.bytedeco.javacpp.annotation.Optional
    public static final native com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl decode(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DataBufferView"}) java.lang.String r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native com.apple.mediaservices.amskit.datastorage.AMSAnyImpl fromDataBuffer(@org.bytedeco.javacpp.annotation.Cast({"const char *"}) byte[] r0, int r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native com.apple.mediaservices.amskit.datastorage.AMSAnyImpl fromString(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native com.apple.mediaservices.amskit.datastorage.AMSAnyImpl fromULong(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"hash<AMSCore::Any>{}"})
    @org.bytedeco.javacpp.annotation.Namespace("::std")
    public static final native int hash(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0);

    public final native void allocate();

    public final native void allocate(@org.bytedeco.javacpp.annotation.ByVal double r1);

    public final native void allocate(@org.bytedeco.javacpp.annotation.ByVal long r1);

    public final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);

    public final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r1);

    public final native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    public final native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1);

    public final native void allocate(@org.bytedeco.javacpp.annotation.Cast({"const char *"}) org.bytedeco.javacpp.Pointer r1);

    public final native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef double r1);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef long r1);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.DataBufferView r1);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef java.lang.String r1);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef boolean r1);

    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualToULong(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.NoException(true)
    public native java.lang.String toString();

    public final com.apple.mediaservices.amskit.datastorage.AMSAny wrap() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r1)
            return r0
    }
}
