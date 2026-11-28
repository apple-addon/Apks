package p493y7;

import F9.j;
import J3.C1340h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f84938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f84939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84940c;

    public P(boolean z10, boolean z11, boolean z12) {
        this.f84938a = z10;
        this.f84939b = z11;
        this.f84940c = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p8 = (P) obj;
        return this.f84938a == p8.f84938a && this.f84939b == p8.f84939b && this.f84940c == p8.f84940c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f84940c) + j.b(Boolean.hashCode(this.f84938a) * 31, 31, this.f84939b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackRowCapabilities(isDimmed=");
        sb2.append(this.f84938a);
        sb2.append(", isSwipeEnabled=");
        sb2.append(this.f84939b);
        sb2.append(", isTapEnabled=");
        return C1340h.b(sb2, this.f84940c, ")");
    }
}
