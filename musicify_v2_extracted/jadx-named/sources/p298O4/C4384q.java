package p298O4;

import android.os.Bundle;
import kotlin.jvm.internal.C19981l;
import p037Bf.C0382d;

/* JADX INFO: renamed from: O4.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4384q {

    /* JADX INFO: renamed from: a */
    public final int f14901a;

    /* JADX INFO: renamed from: b */
    public C4355L f14902b = null;

    /* JADX INFO: renamed from: c */
    public Bundle f14903c = null;

    public C4384q(int i10) {
        this.f14901a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4384q)) {
            return false;
        }
        C4384q c4384q = (C4384q) obj;
        if (this.f14901a != c4384q.f14901a || !C19981l.m26521c(this.f14902b, c4384q.f14902b)) {
            return false;
        }
        Bundle bundle = this.f14903c;
        Bundle bundle2 = c4384q.f14903c;
        if (C19981l.m26521c(bundle, bundle2)) {
            return true;
        }
        return (bundle == null || bundle2 == null || !C0382d.m651a(bundle, bundle2)) ? false : true;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f14901a) * 31;
        C4355L c4355l = this.f14902b;
        int iHashCode2 = iHashCode + (c4355l != null ? c4355l.hashCode() : 0);
        Bundle bundle = this.f14903c;
        if (bundle != null) {
            return C0382d.m652b(bundle) + (iHashCode2 * 31);
        }
        return iHashCode2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C4384q.class.getSimpleName());
        sb2.append("(0x");
        sb2.append(Integer.toHexString(this.f14901a));
        sb2.append(")");
        if (this.f14902b != null) {
            sb2.append(" navOptions=");
            sb2.append(this.f14902b);
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }
}
