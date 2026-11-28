package O4;

import android.os.Bundle;

/* JADX INFO: renamed from: O4.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1807q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L f14714b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f14715c = null;

    public C1807q(int i10) {
        this.f14713a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1807q)) {
            return false;
        }
        C1807q c1807q = (C1807q) obj;
        if (this.f14713a != c1807q.f14713a || !kotlin.jvm.internal.l.c(this.f14714b, c1807q.f14714b)) {
            return false;
        }
        Bundle bundle = this.f14715c;
        Bundle bundle2 = c1807q.f14715c;
        if (kotlin.jvm.internal.l.c(bundle, bundle2)) {
            return true;
        }
        return (bundle == null || bundle2 == null || !Bf.d.a(bundle, bundle2)) ? false : true;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f14713a) * 31;
        L l = this.f14714b;
        int iHashCode2 = iHashCode + (l != null ? l.hashCode() : 0);
        Bundle bundle = this.f14715c;
        if (bundle != null) {
            return Bf.d.b(bundle) + (iHashCode2 * 31);
        }
        return iHashCode2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C1807q.class.getSimpleName());
        sb2.append("(0x");
        sb2.append(Integer.toHexString(this.f14713a));
        sb2.append(")");
        if (this.f14714b != null) {
            sb2.append(" navOptions=");
            sb2.append(this.f14714b);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }
}
