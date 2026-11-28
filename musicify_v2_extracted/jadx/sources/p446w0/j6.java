package p446w0;

import F9.h;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f79288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f79289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f79290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f79291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f79292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f79293f;

    public j6(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f79288a = j10;
        this.f79289b = j11;
        this.f79290c = j12;
        this.f79291d = j13;
        this.f79292e = j14;
        this.f79293f = j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j6)) {
            return false;
        }
        j6 j6Var = (j6) obj;
        return C2558y.c(this.f79288a, j6Var.f79288a) && C2558y.c(this.f79289b, j6Var.f79289b) && C2558y.c(this.f79290c, j6Var.f79290c) && C2558y.c(this.f79291d, j6Var.f79291d) && C2558y.c(this.f79292e, j6Var.f79292e) && C2558y.c(this.f79293f, j6Var.f79293f);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f79293f) + h.b(h.b(h.b(h.b(Long.hashCode(this.f79288a) * 31, 31, this.f79289b), 31, this.f79290c), 31, this.f79291d), 31, this.f79292e);
    }
}
