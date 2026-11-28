package com.apple.mediaservices.amskit.datastorage;

import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0349b;
import p034Bc.C0350c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\bJ\u0006\u0010\u000b\u001a\u00020\u0000J\u0018\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0007J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0000J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\u001d\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001eJ\u0013\u0010\u001f\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "", "internal", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "()V", "other", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "copy", "toJson", "", "option", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;", "toPlist", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "toString", "isEmpty", "", "merge", "", "insert", "key", "value", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "insert$AMSKit_fullRelease", "insertByMove", "insertByMove$AMSKit_fullRelease", "equals", "hashCode", "", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSAnyMap {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AMSAnyMapImpl internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap$Companion;", "", "<init>", "()V", "fromJson", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "json", "", "fromPlist", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final Expected<AMSAnyMap> fromJson(String json) {
            C19981l.m26525g(json, "json");
            return ExpectedKt.map(AMSAnyMapImpl.INSTANCE.decode(json).toExpected(), new C0350c(0));
        }

        public final Expected<AMSAnyMap> fromPlist(String json) {
            C19981l.m26525g(json, "json");
            return ExpectedKt.map(AMSAnyMapImpl.INSTANCE.decodePlistMap(json).toExpected(), new C0349b(0));
        }

        private Companion() {
        }
    }

    public AMSAnyMap(AMSAnyMapImpl internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String toJson$default(AMSAnyMap aMSAnyMap, EnumSet enumSet, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumSet = EnumSet.of(EncodeOptions.None);
        }
        return aMSAnyMap.toJson(enumSet);
    }

    public final AMSAnyMap copy() {
        return new AMSAnyMap(this);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof AMSAnyMap) {
            return this.internal.isEqualTo(((AMSAnyMap) other).internal);
        }
        return false;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final AMSAnyMapImpl getInternal() {
        return this.internal;
    }

    public int hashCode() {
        return AMSAnyMapImpl.INSTANCE.hash(this.internal);
    }

    public final void insert$AMSKit_fullRelease(String key, AMSAny value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        this.internal.emplace(key, value.getInternal());
    }

    public final void insertByMove$AMSKit_fullRelease(String key, AMSAny value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        this.internal.emplaceByMove(key, value.getInternal());
    }

    public final boolean isEmpty() {
        return this.internal.isEmpty();
    }

    public final void merge(AMSAnyMap other) {
        C19981l.m26525g(other, "other");
        this.internal.merge(other);
    }

    public final String toJson(EnumSet<EncodeOptions> option) {
        C19981l.m26525g(option, "option");
        return AppleMediaServicesCore.encode(this.internal, EncodeOptionsKt.toByte(option)).intoString();
    }

    public final Expected<String> toPlist() {
        return AMSAnyMapImpl.INSTANCE.encodePlist(this.internal).toExpected();
    }

    public String toString() {
        return toJson$default(this, null, 1, null);
    }

    public AMSAnyMap() {
        this(new AMSAnyMapImpl());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AMSAnyMap(AMSAnyMap other) {
        this(new AMSAnyMapImpl(other.internal));
        C19981l.m26525g(other, "other");
    }
}
