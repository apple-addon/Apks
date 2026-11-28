package p446w0;

import F9.h;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f77968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f77969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f77970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f77971d;

    public B(long j10, long j11, long j12, long j13) {
        this.f77968a = j10;
        this.f77969b = j11;
        this.f77970c = j12;
        this.f77971d = j13;
    }

    public static /* synthetic */ B b(B b10, long j10, long j11, int i10) {
        if ((i10 & 2) != 0) {
            j11 = b10.f77969b;
        }
        return b10.a(j10, j11, b10.f77970c, b10.f77971d);
    }

    public final B a(long j10, long j11, long j12, long j13) {
        return new B(j10 != 16 ? j10 : this.f77968a, j11 != 16 ? j11 : this.f77969b, j12 != 16 ? j12 : this.f77970c, j13 != 16 ? j13 : this.f77971d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return C2558y.c(this.f77968a, b10.f77968a) && C2558y.c(this.f77969b, b10.f77969b) && C2558y.c(this.f77970c, b10.f77970c) && C2558y.c(this.f77971d, b10.f77971d);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f77971d) + h.b(h.b(Long.hashCode(this.f77968a) * 31, 31, this.f77969b), 31, this.f77970c);
    }
}
