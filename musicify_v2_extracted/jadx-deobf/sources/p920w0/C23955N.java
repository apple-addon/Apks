package p920w0;

import p118F9.C1362h;
import p438V0.C7017y;

/* JADX INFO: renamed from: w0.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23955N {

    /* JADX INFO: renamed from: a */
    public final long f80198a;

    /* JADX INFO: renamed from: b */
    public final long f80199b;

    /* JADX INFO: renamed from: c */
    public final long f80200c;

    /* JADX INFO: renamed from: d */
    public final long f80201d;

    public C23955N(long j10, long j11, long j12, long j13) {
        this.f80198a = j10;
        this.f80199b = j11;
        this.f80200c = j12;
        this.f80201d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C23955N)) {
            return false;
        }
        C23955N c23955n = (C23955N) obj;
        return C7017y.m9470c(this.f80198a, c23955n.f80198a) && C7017y.m9470c(this.f80199b, c23955n.f80199b) && C7017y.m9470c(this.f80200c, c23955n.f80200c) && C7017y.m9470c(this.f80201d, c23955n.f80201d);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f80201d) + C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f80198a) * 31, 31, this.f80199b), 31, this.f80200c);
    }
}
