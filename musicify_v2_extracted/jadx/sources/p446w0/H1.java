package p446w0;

import F9.h;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f78235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f78236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f78238d;

    public H1(long j10, long j11, long j12, long j13) {
        this.f78235a = j10;
        this.f78236b = j11;
        this.f78237c = j12;
        this.f78238d = j13;
    }

    public static H1 a(H1 h3, long j10, long j11, long j12, int i10) {
        int i11 = i10 & 1;
        long j13 = h3.f78235a;
        long j14 = i11 != 0 ? j13 : j10;
        int i12 = i10 & 2;
        long j15 = h3.f78236b;
        long j16 = i12 != 0 ? j15 : j11;
        int i13 = i10 & 8;
        long j17 = h3.f78238d;
        long j18 = i13 != 0 ? j17 : j12;
        return new H1(j14 != 16 ? j14 : j13, j16 != 16 ? j16 : j15, h3.f78237c, j18 != 16 ? j18 : j17);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof H1)) {
            return false;
        }
        H1 h3 = (H1) obj;
        return C2558y.c(this.f78235a, h3.f78235a) && C2558y.c(this.f78236b, h3.f78236b) && C2558y.c(this.f78237c, h3.f78237c) && C2558y.c(this.f78238d, h3.f78238d);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f78238d) + h.b(h.b(Long.hashCode(this.f78235a) * 31, 31, this.f78236b), 31, this.f78237c);
    }
}
