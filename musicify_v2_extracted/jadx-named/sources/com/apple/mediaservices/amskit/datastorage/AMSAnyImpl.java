package com.apple.mediaservices.amskit.datastorage;

import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amskit.bindings.DataBufferView;
import com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl;
import com.apple.mediaservices.amskit.bindings.NativeLibraryConfig;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Data Storage/Any.hpp", "AMSKit/Core/Data Storage/JsonDecode.hpp", "AMSKit/Core/Data Storage/JsonEncode.hpp"})
@Metadata(m26486d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 !2\u00020\u0001:\u0001!B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u000b¢\u0006\u0004\b\u0002\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u0002\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0002\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0019H\u0097 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\r\u001a\u00020\u0001H\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0010\u001a\u00020\u0014H\u0086 J\t\u0010\u001a\u001a\u00020\u001bH\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0004\u001a\u00020\u0007H\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0004\u001a\u00020\tH\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0004\u001a\u00020\u000bH\u0086 J\u0013\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0004\u001a\u00020\u001cH\u0086 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0005H\u0087 J\u0013\u0010\u001f\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0005H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0007H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\tH\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u000bH\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0019H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0011H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0014H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0000H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020 H\u0087 ¨\u0006\""}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "value", "", "(J)V", "", "(D)V", "", "(Z)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "str", "", "([B)V", "map", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "vector", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)V", "wrap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "toString", "", "allocate", "", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "isEqualTo", "other", "isEqualToULong", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"AMSCore::Any"})
@Properties(inherit = {NativeLibraryConfig.class})
public final class AMSAnyImpl extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u001b\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0087 J\u0013\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u0007H\u0087 J\u0013\u0010\u000f\u001a\u00020\t2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0087 J\u0013\u0010\u0012\u001a\u00020\r2\b\b\u0001\u0010\u0013\u001a\u00020\tH\u0087 ¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;", "", "<init>", "()V", "decode", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;", "json", "", "fromDataBuffer", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "buffer", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "fromString", "fromULong", "value", "", "hash", "any", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        @Name({"decode"})
        @Namespace("::AMSCore::JsonData")
        @Optional
        public final ExpectedAMSAnyImpl decode(@Cast({"AMSCore::DataBufferView"}) String json) {
            return AMSAnyImpl.decode(json);
        }

        @ByVal
        @Namespace("::AMSCore")
        public final AMSAnyImpl fromDataBuffer(@Cast({"const char *"}) byte[] buffer, int size) {
            return AMSAnyImpl.fromDataBuffer(buffer, size);
        }

        @ByVal
        @Namespace("::AMSCore")
        public final AMSAnyImpl fromString(@StdString String buffer) {
            return AMSAnyImpl.fromString(buffer);
        }

        @ByVal
        @Namespace("::AMSCore")
        public final AMSAnyImpl fromULong(@ByVal @Cast({"std::uint64_t"}) long value) {
            return AMSAnyImpl.fromULong(value);
        }

        @ByVal
        @Name({"hash<AMSCore::Any>{}"})
        @Namespace("::std")
        public final int hash(@ByRef AMSAnyImpl any) {
            return AMSAnyImpl.hash(any);
        }

        private Companion() {
        }
    }

    public AMSAnyImpl() {
        allocate();
    }

    @Name({"decode"})
    @Namespace("::AMSCore::JsonData")
    @Optional
    public static final native ExpectedAMSAnyImpl decode(@Cast({"AMSCore::DataBufferView"}) String str);

    @ByVal
    @Namespace("::AMSCore")
    public static final native AMSAnyImpl fromDataBuffer(@Cast({"const char *"}) byte[] bArr, int i10);

    @ByVal
    @Namespace("::AMSCore")
    public static final native AMSAnyImpl fromString(@StdString String str);

    @ByVal
    @Namespace("::AMSCore")
    public static final native AMSAnyImpl fromULong(@ByVal @Cast({"std::uint64_t"}) long j10);

    @ByVal
    @Name({"hash<AMSCore::Any>{}"})
    @Namespace("::std")
    public static final native int hash(@ByRef AMSAnyImpl aMSAnyImpl);

    public final native void allocate();

    public final native void allocate(@ByVal double value);

    public final native void allocate(@ByVal long value);

    public final native void allocate(@ByVal Chrono.TimePoint value);

    public final native void allocate(@ByVal DataBuffer value);

    public final native void allocate(@ByRef(true) AMSAnyMapImpl map);

    public final native void allocate(@ByRef(true) AMSAnyVectorImpl map);

    public final native void allocate(@Cast({"const char *"}) Pointer str);

    public final native void allocate(@ByVal @Cast({"bool"}) boolean value);

    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef double other);

    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef long other);

    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef Chrono.TimePoint other);

    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef DataBufferView other);

    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef AMSAnyImpl other);

    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef AMSAnyMapImpl other);

    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef AMSAnyVectorImpl other);

    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef String other);

    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef boolean other);

    @Name({"operator=="})
    public final native boolean isEqualToULong(@ByRef @Cast({"std::uint64_t"}) long other);

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    @StdString
    @NoException(true)
    public native String toString();

    public final AMSAny wrap() {
        return new AMSAny(this);
    }

    public AMSAnyImpl(long j10) {
        allocate(j10);
    }

    public AMSAnyImpl(double d10) {
        allocate(d10);
    }

    public AMSAnyImpl(boolean z10) {
        allocate(z10);
    }

    public AMSAnyImpl(Chrono.TimePoint value) {
        C19981l.m26525g(value, "value");
        allocate(value);
    }

    public AMSAnyImpl(byte[] str) {
        C19981l.m26525g(str, "str");
        allocate(new Pointer(ByteBuffer.wrap(str)));
    }

    public AMSAnyImpl(AMSAnyMapImpl map) {
        C19981l.m26525g(map, "map");
        allocate(map);
    }

    public AMSAnyImpl(AMSAnyVectorImpl vector) {
        C19981l.m26525g(vector, "vector");
        allocate(vector);
    }
}
