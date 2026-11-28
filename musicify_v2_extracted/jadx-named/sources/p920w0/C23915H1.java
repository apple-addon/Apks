package p920w0;

import p118F9.C1362h;
import p438V0.C7017y;

/* JADX INFO: renamed from: w0.H1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23915H1 {

    /* JADX INFO: renamed from: a */
    public final long f80010a;

    /* JADX INFO: renamed from: b */
    public final long f80011b;

    /* JADX INFO: renamed from: c */
    public final long f80012c;

    /* JADX INFO: renamed from: d */
    public final long f80013d;

    public C23915H1(long j10, long j11, long j12, long j13) {
        this.f80010a = j10;
        this.f80011b = j11;
        this.f80012c = j12;
        this.f80013d = j13;
    }

    /* JADX INFO: renamed from: a */
    public static C23915H1 m30286a(C23915H1 c23915h1, long j10, long j11, long j12, int i10) {
        int i11 = i10 & 1;
        long j13 = c23915h1.f80010a;
        long j14 = i11 != 0 ? j13 : j10;
        int i12 = i10 & 2;
        long j15 = c23915h1.f80011b;
        long j16 = i12 != 0 ? j15 : j11;
        int i13 = i10 & 8;
        long j17 = c23915h1.f80013d;
        long j18 = i13 != 0 ? j17 : j12;
        return new C23915H1(j14 != 16 ? j14 : j13, j16 != 16 ? j16 : j15, c23915h1.f80012c, j18 != 16 ? j18 : j17);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C23915H1)) {
            return false;
        }
        C23915H1 c23915h1 = (C23915H1) obj;
        return C7017y.m9470c(this.f80010a, c23915h1.f80010a) && C7017y.m9470c(this.f80011b, c23915h1.f80011b) && C7017y.m9470c(this.f80012c, c23915h1.f80012c) && C7017y.m9470c(this.f80013d, c23915h1.f80013d);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f80013d) + C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f80010a) * 31, 31, this.f80011b), 31, this.f80012c);
    }
}
