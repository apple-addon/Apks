package p389Sb;

import p118F9.C1364j;
import p195J3.C2501h;

/* JADX INFO: renamed from: Sb.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5920O {

    /* JADX INFO: renamed from: a */
    public final boolean f19915a;

    /* JADX INFO: renamed from: b */
    public final boolean f19916b;

    /* JADX INFO: renamed from: c */
    public final boolean f19917c;

    public C5920O(boolean z10, boolean z11, boolean z12) {
        this.f19915a = z10;
        this.f19916b = z11;
        this.f19917c = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5920O)) {
            return false;
        }
        C5920O c5920o = (C5920O) obj;
        return this.f19915a == c5920o.f19915a && this.f19916b == c5920o.f19916b && this.f19917c == c5920o.f19917c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19917c) + C1364j.m2296b(Boolean.hashCode(this.f19915a) * 31, 31, this.f19916b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AudioBadgeState(hasDolbyAtmos=");
        sb2.append(this.f19915a);
        sb2.append(", hasLossless=");
        sb2.append(this.f19916b);
        sb2.append(", hasHiResLossless=");
        return C2501h.m3991b(sb2, this.f19917c, ")");
    }
}
