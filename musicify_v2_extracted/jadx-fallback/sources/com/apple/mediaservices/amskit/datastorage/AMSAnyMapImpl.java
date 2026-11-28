package com.apple.mediaservices.amskit.datastorage;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/AnyMapAdapter.hpp", "AMSKit/Core/Data Storage/PlistEncode.hpp"})
@org.bytedeco.javacpp.annotation.Name({"AMSCore::AnyMap"})
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0003\u0018\u0019\u001aB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0006¢\u0006\u0004\b\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u000bH\u0082 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u0000H\u0082 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u0006H\u0082 J\u0013\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0004\u001a\u00020\u0000H\u0087 J\u001d\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0086 J\u001d\u0010\u0013\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0087 J\u001b\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0014H\u0086 J\t\u0010\u0015\u001a\u00020\rH\u0087 J\u0013\u0010\u0016\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u0000H\u0082 J\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\tJ\b\u0010\u0017\u001a\u00020\u0006H\u0007¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "other", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;)V", "wrap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "allocate", "", "isEqualTo", "", "emplace", "key", "", "value", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "emplaceByMove", "", "isEmpty", "merge", "copyToSharedPtr", "Optional", "SPtr", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMSAnyMapImpl extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\u0007H\u0087 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0087 J\u0013\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\f\u001a\u00020\rH\u0087 ¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Companion;", "", "<init>", "()V", "decode", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;", "json", "", "decodePlistMap", "plist", "encodePlist", "Lcom/apple/mediaservices/amskit/bindings/ExpectedString;", "any", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "hash", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
        @org.bytedeco.javacpp.annotation.Name({"decodeMap"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl decode(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DataBuffer"}) java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.decode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"decodePlistMap"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl decodePlistMap(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DataBuffer"}) java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.decodePlistMap(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"encode"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::PListData")
        public final com.apple.mediaservices.amskit.bindings.ExpectedString encodePlist(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExpectedString r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.encodePlist(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"hash<AMSCore::AnyMap>{}"})
        @org.bytedeco.javacpp.annotation.Namespace("::std")
        public final int hash(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1) {
                r0 = this;
                int r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.hash(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Optional;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"std::optional<AMSCore::AnyMap>"})
    public static final class Optional extends org.bytedeco.javacpp.Pointer {
        public Optional() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private final native void allocate();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0083 J\u0006\u0010\b\u001a\u00020\u0003¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;", "Lorg/bytedeco/javacpp/Pointer;", "map", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "allocate", "", "get", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::AnyMap"})
    public static final class SPtr extends org.bytedeco.javacpp.Pointer {
        public SPtr(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2) {
                r1 = this;
                java.lang.String r0 = "map"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"::std::make_shared<AMSCore::AnyMap>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        @org.bytedeco.javacpp.annotation.SharedPtr
        private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl get() {
                r1 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl
                r0.<init>(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$Companion r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.Companion = r0
            return
    }

    public AMSAnyMapImpl() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public AMSAnyMapImpl(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.SPtr r2) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    public AMSAnyMapImpl(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    private final native void allocate();

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.SPtr r1);

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"decodeMap"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl decode(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DataBuffer"}) java.lang.String r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"decodePlistMap"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl decodePlistMap(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DataBuffer"}) java.lang.String r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"encode"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::PListData")
    public static final native com.apple.mediaservices.amskit.bindings.ExpectedString encodePlist(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"hash<AMSCore::AnyMap>{}"})
    @org.bytedeco.javacpp.annotation.Namespace("::std")
    public static final native int hash(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0);

    private final native void merge(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.SPtr copyToSharedPtr() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$SPtr r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$SPtr
            r0.<init>(r1)
            return r0
    }

    public final native void emplace(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, int r2);

    public final native void emplace(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2);

    @org.bytedeco.javacpp.annotation.Name({"emplace"})
    public final native void emplaceByMove(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2);

    @org.bytedeco.javacpp.annotation.Name({"empty"})
    public final native boolean isEmpty();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    public final native boolean isEqualTo(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    public final void merge(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
            r0.<init>(r2)
            r1.merge(r0)
            return
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap wrap() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMap
            r0.<init>(r1)
            return r0
    }
}
