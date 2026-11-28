package p377S;

import p195J3.C2533x;

/* JADX INFO: renamed from: S.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5612n0 {

    /* JADX INFO: renamed from: a */
    public final int f19061a;

    /* JADX INFO: renamed from: b */
    public final int f19062b;

    /* JADX INFO: renamed from: c */
    public final int f19063c;

    /* JADX INFO: renamed from: d */
    public final int f19064d;

    public C5612n0(int i10, int i11, int i12, int i13) {
        this.f19061a = i10;
        this.f19062b = i11;
        this.f19063c = i12;
        this.f19064d = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5612n0)) {
            return false;
        }
        C5612n0 c5612n0 = (C5612n0) obj;
        return this.f19061a == c5612n0.f19061a && this.f19062b == c5612n0.f19062b && this.f19063c == c5612n0.f19063c && this.f19064d == c5612n0.f19064d;
    }

    public final int hashCode() {
        return (((((this.f19061a * 31) + this.f19062b) * 31) + this.f19063c) * 31) + this.f19064d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InsetsValues(left=");
        sb2.append(this.f19061a);
        sb2.append(", top=");
        sb2.append(this.f19062b);
        sb2.append(", right=");
        sb2.append(this.f19063c);
        sb2.append(", bottom=");
        return C2533x.m4043d(sb2, this.f19064d, ')');
    }
}
