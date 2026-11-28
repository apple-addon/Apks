package p920w0;

import p118F9.C1362h;
import p438V0.C7017y;

/* JADX INFO: renamed from: w0.b2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24056b2 {

    /* JADX INFO: renamed from: a */
    public final long f80735a;

    /* JADX INFO: renamed from: b */
    public final long f80736b;

    /* JADX INFO: renamed from: c */
    public final long f80737c;

    /* JADX INFO: renamed from: d */
    public final long f80738d;

    /* JADX INFO: renamed from: e */
    public final long f80739e;

    /* JADX INFO: renamed from: f */
    public final long f80740f;

    public C24056b2(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f80735a = j10;
        this.f80736b = j11;
        this.f80737c = j12;
        this.f80738d = j13;
        this.f80739e = j14;
        this.f80740f = j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C24056b2)) {
            return false;
        }
        C24056b2 c24056b2 = (C24056b2) obj;
        return C7017y.m9470c(this.f80735a, c24056b2.f80735a) && C7017y.m9470c(this.f80736b, c24056b2.f80736b) && C7017y.m9470c(this.f80737c, c24056b2.f80737c) && C7017y.m9470c(this.f80738d, c24056b2.f80738d) && C7017y.m9470c(this.f80739e, c24056b2.f80739e) && C7017y.m9470c(this.f80740f, c24056b2.f80740f);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f80740f) + C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f80735a) * 31, 31, this.f80736b), 31, this.f80737c), 31, this.f80738d), 31, this.f80739e);
    }
}
