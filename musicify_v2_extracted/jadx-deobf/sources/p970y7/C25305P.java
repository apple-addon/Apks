package p970y7;

import p118F9.C1364j;
import p195J3.C2501h;

/* JADX INFO: renamed from: y7.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25305P {

    /* JADX INFO: renamed from: a */
    public final boolean f86825a;

    /* JADX INFO: renamed from: b */
    public final boolean f86826b;

    /* JADX INFO: renamed from: c */
    public final boolean f86827c;

    public C25305P(boolean z10, boolean z11, boolean z12) {
        this.f86825a = z10;
        this.f86826b = z11;
        this.f86827c = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25305P)) {
            return false;
        }
        C25305P c25305p = (C25305P) obj;
        return this.f86825a == c25305p.f86825a && this.f86826b == c25305p.f86826b && this.f86827c == c25305p.f86827c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f86827c) + C1364j.m2296b(Boolean.hashCode(this.f86825a) * 31, 31, this.f86826b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackRowCapabilities(isDimmed=");
        sb2.append(this.f86825a);
        sb2.append(", isSwipeEnabled=");
        sb2.append(this.f86826b);
        sb2.append(", isTapEnabled=");
        return C2501h.m3991b(sb2, this.f86827c, ")");
    }
}
