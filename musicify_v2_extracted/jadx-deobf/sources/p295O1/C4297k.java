package p295O1;

import p170I.C2084W;
import p195J3.C2533x;

/* JADX INFO: renamed from: O1.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4297k {

    /* JADX INFO: renamed from: e */
    public static final C4297k f14584e = new C4297k(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f14585a;

    /* JADX INFO: renamed from: b */
    public final int f14586b;

    /* JADX INFO: renamed from: c */
    public final int f14587c;

    /* JADX INFO: renamed from: d */
    public final int f14588d;

    public C4297k(int i10, int i11, int i12, int i13) {
        this.f14585a = i10;
        this.f14586b = i11;
        this.f14587c = i12;
        this.f14588d = i13;
    }

    /* JADX INFO: renamed from: a */
    public final long m6486a() {
        return (((long) ((m6487b() / 2) + this.f14586b)) & 4294967295L) | (((long) ((m6489d() / 2) + this.f14585a)) << 32);
    }

    /* JADX INFO: renamed from: b */
    public final int m6487b() {
        return this.f14588d - this.f14586b;
    }

    /* JADX INFO: renamed from: c */
    public final long m6488c() {
        return (((long) this.f14585a) << 32) | (((long) this.f14586b) & 4294967295L);
    }

    /* JADX INFO: renamed from: d */
    public final int m6489d() {
        return this.f14587c - this.f14585a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4297k)) {
            return false;
        }
        C4297k c4297k = (C4297k) obj;
        return this.f14585a == c4297k.f14585a && this.f14586b == c4297k.f14586b && this.f14587c == c4297k.f14587c && this.f14588d == c4297k.f14588d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14588d) + C2084W.m3470a(this.f14587c, C2084W.m3470a(this.f14586b, Integer.hashCode(this.f14585a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRect.fromLTRB(");
        sb2.append(this.f14585a);
        sb2.append(", ");
        sb2.append(this.f14586b);
        sb2.append(", ");
        sb2.append(this.f14587c);
        sb2.append(", ");
        return C2533x.m4043d(sb2, this.f14588d, ')');
    }
}
