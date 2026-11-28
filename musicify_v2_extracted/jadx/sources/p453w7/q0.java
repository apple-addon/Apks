package p453w7;

import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80541c;

    public q0(String str, String str2, String str3) {
        this.f80539a = str;
        this.f80540b = str2;
        this.f80541c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return l.c(this.f80539a, q0Var.f80539a) && l.c(this.f80540b, q0Var.f80540b) && l.c(this.f80541c, q0Var.f80541c);
    }

    public final int hashCode() {
        String str = this.f80539a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f80540b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f80541c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackInfo(artworkId=");
        sb2.append(this.f80539a);
        sb2.append(", artworkUrl=");
        sb2.append(this.f80540b);
        sb2.append(", artworkColor=");
        return B.a(sb2, this.f80541c, ")");
    }
}
