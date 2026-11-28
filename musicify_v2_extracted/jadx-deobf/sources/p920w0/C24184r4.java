package p920w0;

import p118F9.C1362h;
import p438V0.C7017y;

/* JADX INFO: renamed from: w0.r4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24184r4 {

    /* JADX INFO: renamed from: a */
    public final long f81497a;

    /* JADX INFO: renamed from: b */
    public final long f81498b;

    /* JADX INFO: renamed from: c */
    public final long f81499c;

    /* JADX INFO: renamed from: d */
    public final long f81500d;

    /* JADX INFO: renamed from: e */
    public final long f81501e;

    /* JADX INFO: renamed from: f */
    public final long f81502f;

    /* JADX INFO: renamed from: g */
    public final long f81503g;

    /* JADX INFO: renamed from: h */
    public final long f81504h;

    /* JADX INFO: renamed from: i */
    public final long f81505i;

    /* JADX INFO: renamed from: j */
    public final long f81506j;

    public C24184r4(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        this.f81497a = j10;
        this.f81498b = j11;
        this.f81499c = j12;
        this.f81500d = j13;
        this.f81501e = j14;
        this.f81502f = j15;
        this.f81503g = j16;
        this.f81504h = j17;
        this.f81505i = j18;
        this.f81506j = j19;
    }

    /* JADX INFO: renamed from: a */
    public final long m30431a(boolean z10, boolean z11) {
        if (z10) {
            return z11 ? this.f81498b : this.f81500d;
        }
        return z11 ? this.f81503g : this.f81505i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C24184r4)) {
            return false;
        }
        C24184r4 c24184r4 = (C24184r4) obj;
        return C7017y.m9470c(this.f81497a, c24184r4.f81497a) && C7017y.m9470c(this.f81498b, c24184r4.f81498b) && C7017y.m9470c(this.f81499c, c24184r4.f81499c) && C7017y.m9470c(this.f81500d, c24184r4.f81500d) && C7017y.m9470c(this.f81501e, c24184r4.f81501e) && C7017y.m9470c(this.f81502f, c24184r4.f81502f) && C7017y.m9470c(this.f81503g, c24184r4.f81503g) && C7017y.m9470c(this.f81504h, c24184r4.f81504h) && C7017y.m9470c(this.f81505i, c24184r4.f81505i) && C7017y.m9470c(this.f81506j, c24184r4.f81506j);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f81506j) + C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f81497a) * 31, 31, this.f81498b), 31, this.f81499c), 31, this.f81500d), 31, this.f81501e), 31, this.f81502f), 31, this.f81503g), 31, this.f81504h), 31, this.f81505i);
    }
}
