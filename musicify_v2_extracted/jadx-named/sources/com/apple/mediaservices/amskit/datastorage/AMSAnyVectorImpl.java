package com.apple.mediaservices.amskit.datastorage;

import com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyVectorImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Android/library/src/main/cpp/AnyMapAdapter.hpp"})
@Name({"AMSCore::AnyVector"})
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0006\u0010\u0006\u001a\u00020\u0007J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0087 J\u0013\u0010\u000b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0087 J\u0013\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u0000H\u0087 ¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "wrap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "pushBack", "value", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "pushBackWithMove", "isEqualTo", "", "other", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSAnyVectorImpl extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl$Companion;", "", "<init>", "()V", "decode", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyVectorImpl;", "json", "", "hash", "", "any", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        @ByVal
        @Name({"decodeVector"})
        @Namespace("::AMSCore")
        public final ExpectedAMSAnyVectorImpl decode(@Cast({"AMSCore::DataBuffer"}) String json) {
            return AMSAnyVectorImpl.decode(json);
        }

        @ByVal
        @Name({"hash<AMSCore::AnyVector>{}"})
        @Namespace("::std")
        public final int hash(@ByRef AMSAnyVectorImpl any) {
            return AMSAnyVectorImpl.hash(any);
        }

        private Companion() {
        }
    }

    public AMSAnyVectorImpl() {
        allocate();
    }

    private final native void allocate();

    @ByVal
    @Name({"decodeVector"})
    @Namespace("::AMSCore")
    public static final native ExpectedAMSAnyVectorImpl decode(@Cast({"AMSCore::DataBuffer"}) String str);

    @ByVal
    @Name({"hash<AMSCore::AnyVector>{}"})
    @Namespace("::std")
    public static final native int hash(@ByRef AMSAnyVectorImpl aMSAnyVectorImpl);

    @Name({"operator=="})
    public final native boolean isEqualTo(@ByRef AMSAnyVectorImpl other);

    @Name({"push_back"})
    public final native void pushBack(@ByVal AMSAnyImpl value);

    @Name({"push_back"})
    public final native void pushBackWithMove(@ByRef(true) AMSAnyImpl value);

    public final AMSAnyVector wrap() {
        return new AMSAnyVector(this);
    }
}
