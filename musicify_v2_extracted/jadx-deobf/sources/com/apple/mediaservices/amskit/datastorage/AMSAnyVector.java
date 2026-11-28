package com.apple.mediaservices.amskit.datastorage;

import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0351d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "", "internal", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)V", "()V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;", "add", "", "value", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "addByMove", "toJson", "", "option", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;", "toString", "equals", "", "other", "hashCode", "", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSAnyVector {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AMSAnyVectorImpl internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector$Companion;", "", "<init>", "()V", "fromJson", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "json", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final Expected<AMSAnyVector> fromJson(String json) {
            C19981l.m26525g(json, "json");
            return ExpectedKt.map(AMSAnyVectorImpl.INSTANCE.decode(json).toExpected(), new C0351d(0));
        }

        private Companion() {
        }
    }

    public AMSAnyVector(AMSAnyVectorImpl internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String toJson$default(AMSAnyVector aMSAnyVector, EnumSet enumSet, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumSet = EnumSet.of(EncodeOptions.None);
        }
        return aMSAnyVector.toJson(enumSet);
    }

    public final void add(AMSAny value) {
        C19981l.m26525g(value, "value");
        this.internal.pushBack(value.getInternal());
    }

    public final void addByMove(AMSAny value) {
        C19981l.m26525g(value, "value");
        this.internal.pushBack(value.getInternal());
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof AMSAnyVector) {
            return this.internal.isEqualTo(((AMSAnyVector) other).internal);
        }
        return false;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final AMSAnyVectorImpl getInternal() {
        return this.internal;
    }

    public int hashCode() {
        return AMSAnyVectorImpl.INSTANCE.hash(this.internal);
    }

    public final String toJson(EnumSet<EncodeOptions> option) {
        C19981l.m26525g(option, "option");
        return AppleMediaServicesCore.encode(this.internal, EncodeOptionsKt.toByte(option)).intoString();
    }

    public String toString() {
        return toJson$default(this, null, 1, null);
    }

    public AMSAnyVector() {
        this(new AMSAnyVectorImpl());
    }
}
