package p242la;

import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f64077b;

    public m2(String str, String str2) {
        this.f64076a = str;
        this.f64077b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m2)) {
            return false;
        }
        m2 m2Var = (m2) obj;
        return l.c(this.f64076a, m2Var.f64076a) && l.c(this.f64077b, m2Var.f64077b);
    }

    public final int hashCode() {
        String str = this.f64076a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f64077b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UberHeaderArtwork(url=");
        sb2.append(this.f64076a);
        sb2.append(", cropCode=");
        return B.a(sb2, this.f64077b, ")");
    }
}
