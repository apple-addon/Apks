package p822q0;

import p118F9.C1362h;
import p438V0.C7017y;

/* JADX INFO: renamed from: q0.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21837y {

    /* JADX INFO: renamed from: a */
    public final long f71044a;

    /* JADX INFO: renamed from: b */
    public final long f71045b;

    /* JADX INFO: renamed from: c */
    public final long f71046c;

    /* JADX INFO: renamed from: d */
    public final long f71047d;

    public C21837y(long j10, long j11, long j12, long j13) {
        this.f71044a = j10;
        this.f71045b = j11;
        this.f71046c = j12;
        this.f71047d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21837y.class != obj.getClass()) {
            return false;
        }
        C21837y c21837y = (C21837y) obj;
        return C7017y.m9470c(this.f71044a, c21837y.f71044a) && C7017y.m9470c(this.f71045b, c21837y.f71045b) && C7017y.m9470c(this.f71046c, c21837y.f71046c) && C7017y.m9470c(this.f71047d, c21837y.f71047d);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f71047d) + C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f71044a) * 31, 31, this.f71045b), 31, this.f71046c);
    }
}
