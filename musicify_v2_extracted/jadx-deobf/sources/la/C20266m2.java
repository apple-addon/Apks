package la;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: la.m2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20266m2 {

    /* JADX INFO: renamed from: a */
    public final String f65714a;

    /* JADX INFO: renamed from: b */
    public final String f65715b;

    public C20266m2(String str, String str2) {
        this.f65714a = str;
        this.f65715b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20266m2)) {
            return false;
        }
        C20266m2 c20266m2 = (C20266m2) obj;
        return C19981l.m26521c(this.f65714a, c20266m2.f65714a) && C19981l.m26521c(this.f65715b, c20266m2.f65715b);
    }

    public final int hashCode() {
        String str = this.f65714a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f65715b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UberHeaderArtwork(url=");
        sb2.append(this.f65714a);
        sb2.append(", cropCode=");
        return C2446B.m3847a(sb2, this.f65715b, ")");
    }
}
