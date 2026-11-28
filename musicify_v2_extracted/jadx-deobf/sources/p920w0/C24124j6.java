package p920w0;

import p118F9.C1362h;
import p438V0.C7017y;

/* JADX INFO: renamed from: w0.j6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24124j6 {

    /* JADX INFO: renamed from: a */
    public final long f81089a;

    /* JADX INFO: renamed from: b */
    public final long f81090b;

    /* JADX INFO: renamed from: c */
    public final long f81091c;

    /* JADX INFO: renamed from: d */
    public final long f81092d;

    /* JADX INFO: renamed from: e */
    public final long f81093e;

    /* JADX INFO: renamed from: f */
    public final long f81094f;

    public C24124j6(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f81089a = j10;
        this.f81090b = j11;
        this.f81091c = j12;
        this.f81092d = j13;
        this.f81093e = j14;
        this.f81094f = j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C24124j6)) {
            return false;
        }
        C24124j6 c24124j6 = (C24124j6) obj;
        return C7017y.m9470c(this.f81089a, c24124j6.f81089a) && C7017y.m9470c(this.f81090b, c24124j6.f81090b) && C7017y.m9470c(this.f81091c, c24124j6.f81091c) && C7017y.m9470c(this.f81092d, c24124j6.f81092d) && C7017y.m9470c(this.f81093e, c24124j6.f81093e) && C7017y.m9470c(this.f81094f, c24124j6.f81094f);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f81094f) + C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f81089a) * 31, 31, this.f81090b), 31, this.f81091c), 31, this.f81092d), 31, this.f81093e);
    }
}
