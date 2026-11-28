package com.apple.mediaservices.amskit.datastorage;

import com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl;
import com.apple.mediaservices.amskit.bindings.ExpectedString;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Android/library/src/main/cpp/AnyMapAdapter.hpp", "AMSKit/Core/Data Storage/PlistEncode.hpp"})
@Name({"AMSCore::AnyMap"})
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0003\u0018\u0019\u001aB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0006¢\u0006\u0004\b\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u000bH\u0082 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u0000H\u0082 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u0006H\u0082 J\u0013\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0004\u001a\u00020\u0000H\u0087 J\u001d\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0086 J\u001d\u0010\u0013\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0087 J\u001b\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0014H\u0086 J\t\u0010\u0015\u001a\u00020\rH\u0087 J\u0013\u0010\u0016\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u0000H\u0082 J\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\tJ\b\u0010\u0017\u001a\u00020\u0006H\u0007¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "other", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;)V", "wrap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "allocate", "", "isEqualTo", "", "emplace", "key", "", "value", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "emplaceByMove", "", "isEmpty", "merge", "copyToSharedPtr", "Optional", "SPtr", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSAnyMapImpl extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\u0007H\u0087 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0087 J\u0013\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\f\u001a\u00020\rH\u0087 ¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Companion;", "", "<init>", "()V", "decode", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;", "json", "", "decodePlistMap", "plist", "encodePlist", "Lcom/apple/mediaservices/amskit/bindings/ExpectedString;", "any", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "hash", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        @ByVal
        @Name({"decodeMap"})
        @Namespace("::AMSCore")
        public final ExpectedAMSAnyMapImpl decode(@Cast({"AMSCore::DataBuffer"}) String json) {
            return AMSAnyMapImpl.decode(json);
        }

        @ByVal
        @Name({"decodePlistMap"})
        @Namespace("::AMSCore")
        public final ExpectedAMSAnyMapImpl decodePlistMap(@Cast({"AMSCore::DataBuffer"}) String plist) {
            return AMSAnyMapImpl.decodePlistMap(plist);
        }

        @ByVal
        @Name({"encode"})
        @Namespace("::AMSCore::PListData")
        public final ExpectedString encodePlist(@ByRef AMSAnyMapImpl any) {
            return AMSAnyMapImpl.encodePlist(any);
        }

        @ByVal
        @Name({"hash<AMSCore::AnyMap>{}"})
        @Namespace("::std")
        public final int hash(@ByRef AMSAnyMapImpl any) {
            return AMSAnyMapImpl.hash(any);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Optional;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"std::optional<AMSCore::AnyMap>"})
    public static final class Optional extends Pointer {
        public Optional() {
            allocate();
        }

        private final native void allocate();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0083 J\u0006\u0010\b\u001a\u00020\u0003¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;", "Lorg/bytedeco/javacpp/Pointer;", "map", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "allocate", "", "get", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"AMSCore::AnyMap"})
    public static final class SPtr extends Pointer {
        public SPtr(AMSAnyMapImpl map) {
            C19981l.m26525g(map, "map");
            allocate(map);
        }

        @Name({"::std::make_shared<AMSCore::AnyMap>"})
        @Namespace("")
        @SharedPtr
        private final native void allocate(@ByVal AMSAnyMapImpl map);

        public final AMSAnyMapImpl get() {
            return new AMSAnyMapImpl(this);
        }
    }

    public AMSAnyMapImpl() {
        allocate();
    }

    private final native void allocate();

    private final native void allocate(@ByVal SPtr other);

    private final native void allocate(@ByRef AMSAnyMapImpl other);

    @ByVal
    @Name({"decodeMap"})
    @Namespace("::AMSCore")
    public static final native ExpectedAMSAnyMapImpl decode(@Cast({"AMSCore::DataBuffer"}) String str);

    @ByVal
    @Name({"decodePlistMap"})
    @Namespace("::AMSCore")
    public static final native ExpectedAMSAnyMapImpl decodePlistMap(@Cast({"AMSCore::DataBuffer"}) String str);

    @ByVal
    @Name({"encode"})
    @Namespace("::AMSCore::PListData")
    public static final native ExpectedString encodePlist(@ByRef AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @Name({"hash<AMSCore::AnyMap>{}"})
    @Namespace("::std")
    public static final native int hash(@ByRef AMSAnyMapImpl aMSAnyMapImpl);

    private final native void merge(@ByVal AMSAnyMapImpl other);

    public final SPtr copyToSharedPtr() {
        return new SPtr(this);
    }

    public final native void emplace(@StdString String key, int value);

    public final native void emplace(@StdString String key, @ByVal AMSAnyImpl value);

    @Name({"emplace"})
    public final native void emplaceByMove(@StdString String key, @ByRef(true) AMSAnyImpl value);

    @Name({"empty"})
    public final native boolean isEmpty();

    @ByVal
    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef AMSAnyMapImpl other);

    public final void merge(AMSAnyMap other) {
        C19981l.m26525g(other, "other");
        merge(new AMSAnyMapImpl(other.getInternal()));
    }

    public final AMSAnyMap wrap() {
        return new AMSAnyMap(this);
    }

    public AMSAnyMapImpl(AMSAnyMapImpl other) {
        C19981l.m26525g(other, "other");
        allocate(other);
    }

    public AMSAnyMapImpl(SPtr other) {
        C19981l.m26525g(other, "other");
        allocate(other);
    }
}
