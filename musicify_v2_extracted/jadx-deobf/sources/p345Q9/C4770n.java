package p345Q9;

import p138G8.C1592m;
import p170I.C2084W;

/* JADX INFO: renamed from: Q9.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4770n {

    /* JADX INFO: renamed from: a */
    public final int f15965a;

    /* JADX INFO: renamed from: b */
    public final int f15966b;

    /* JADX INFO: renamed from: c */
    public final int f15967c;

    public C4770n(int i10, int i11, int i12) {
        this.f15965a = i10;
        this.f15966b = i11;
        this.f15967c = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4770n)) {
            return false;
        }
        C4770n c4770n = (C4770n) obj;
        return this.f15965a == c4770n.f15965a && this.f15966b == c4770n.f15966b && this.f15967c == c4770n.f15967c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f15967c) + C2084W.m3470a(this.f15966b, Integer.hashCode(this.f15965a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhatsNewFeature(imageRes=");
        sb2.append(this.f15965a);
        sb2.append(", titleRes=");
        sb2.append(this.f15966b);
        sb2.append(", messageRes=");
        return C1592m.m2677b(this.f15967c, ")", sb2);
    }
}
