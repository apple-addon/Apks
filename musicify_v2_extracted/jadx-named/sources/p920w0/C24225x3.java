package p920w0;

import p118F9.C1362h;
import p438V0.C7017y;

/* JADX INFO: renamed from: w0.x3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24225x3 {

    /* JADX INFO: renamed from: a */
    public final long f81784a;

    /* JADX INFO: renamed from: b */
    public final long f81785b;

    /* JADX INFO: renamed from: c */
    public final long f81786c;

    /* JADX INFO: renamed from: d */
    public final long f81787d;

    public C24225x3(long j10, long j11, long j12, long j13) {
        this.f81784a = j10;
        this.f81785b = j11;
        this.f81786c = j12;
        this.f81787d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C24225x3)) {
            return false;
        }
        C24225x3 c24225x3 = (C24225x3) obj;
        return C7017y.m9470c(this.f81784a, c24225x3.f81784a) && C7017y.m9470c(this.f81785b, c24225x3.f81785b) && C7017y.m9470c(this.f81786c, c24225x3.f81786c) && C7017y.m9470c(this.f81787d, c24225x3.f81787d);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f81787d) + C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f81784a) * 31, 31, this.f81785b), 31, this.f81786c);
    }
}
