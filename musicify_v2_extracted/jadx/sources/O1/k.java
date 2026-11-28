package O1;

import I.W;
import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f14401e = new k(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14405d;

    public k(int i10, int i11, int i12, int i13) {
        this.f14402a = i10;
        this.f14403b = i11;
        this.f14404c = i12;
        this.f14405d = i13;
    }

    public final long a() {
        return (((long) ((b() / 2) + this.f14403b)) & 4294967295L) | (((long) ((d() / 2) + this.f14402a)) << 32);
    }

    public final int b() {
        return this.f14405d - this.f14403b;
    }

    public final long c() {
        return (((long) this.f14402a) << 32) | (((long) this.f14403b) & 4294967295L);
    }

    public final int d() {
        return this.f14404c - this.f14402a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f14402a == kVar.f14402a && this.f14403b == kVar.f14403b && this.f14404c == kVar.f14404c && this.f14405d == kVar.f14405d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14405d) + W.a(this.f14404c, W.a(this.f14403b, Integer.hashCode(this.f14402a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRect.fromLTRB(");
        sb2.append(this.f14402a);
        sb2.append(", ");
        sb2.append(this.f14403b);
        sb2.append(", ");
        sb2.append(this.f14404c);
        sb2.append(", ");
        return C1366x.d(sb2, this.f14405d, ')');
    }
}
