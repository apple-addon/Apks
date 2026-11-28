package p456Vi;

import p118F9.C1364j;
import p179I8.C2316a;

/* JADX INFO: renamed from: Vi.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7257h {

    /* JADX INFO: renamed from: e */
    public static final C7257h f24634e = new C7257h(null, false);

    /* JADX INFO: renamed from: a */
    public final EnumC7260k f24635a;

    /* JADX INFO: renamed from: b */
    public final EnumC7258i f24636b;

    /* JADX INFO: renamed from: c */
    public final boolean f24637c;

    /* JADX INFO: renamed from: d */
    public final boolean f24638d;

    public C7257h(EnumC7260k enumC7260k, EnumC7258i enumC7258i, boolean z10, boolean z11) {
        this.f24635a = enumC7260k;
        this.f24636b = enumC7258i;
        this.f24637c = z10;
        this.f24638d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7257h)) {
            return false;
        }
        C7257h c7257h = (C7257h) obj;
        return this.f24635a == c7257h.f24635a && this.f24636b == c7257h.f24636b && this.f24637c == c7257h.f24637c && this.f24638d == c7257h.f24638d;
    }

    public final int hashCode() {
        EnumC7260k enumC7260k = this.f24635a;
        int iHashCode = (enumC7260k == null ? 0 : enumC7260k.hashCode()) * 31;
        EnumC7258i enumC7258i = this.f24636b;
        return Boolean.hashCode(this.f24638d) + C1364j.m2296b((iHashCode + (enumC7258i != null ? enumC7258i.hashCode() : 0)) * 31, 31, this.f24637c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaTypeQualifiers(nullability=");
        sb2.append(this.f24635a);
        sb2.append(", mutability=");
        sb2.append(this.f24636b);
        sb2.append(", definitelyNotNull=");
        sb2.append(this.f24637c);
        sb2.append(", isNullabilityQualifierForWarning=");
        return C2316a.m3648a(sb2, this.f24638d, ')');
    }

    public /* synthetic */ C7257h(EnumC7260k enumC7260k, boolean z10) {
        this(enumC7260k, null, z10, false);
    }
}
