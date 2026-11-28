package p446w0;

import F9.h;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f78419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f78420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f78422d;

    public N(long j10, long j11, long j12, long j13) {
        this.f78419a = j10;
        this.f78420b = j11;
        this.f78421c = j12;
        this.f78422d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof N)) {
            return false;
        }
        N n10 = (N) obj;
        return C2558y.c(this.f78419a, n10.f78419a) && C2558y.c(this.f78420b, n10.f78420b) && C2558y.c(this.f78421c, n10.f78421c) && C2558y.c(this.f78422d, n10.f78422d);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f78422d) + h.b(h.b(Long.hashCode(this.f78419a) * 31, 31, this.f78420b), 31, this.f78421c);
    }
}
