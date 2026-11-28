package Vb;

import I3.C1283d;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23787d;

    public I(long j10, long j11, long j12, long j13) {
        this.f23784a = j10;
        this.f23785b = j11;
        this.f23786c = j12;
        this.f23787d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return C2558y.c(this.f23784a, i10.f23784a) && C2558y.c(this.f23785b, i10.f23785b) && C2558y.c(this.f23786c, i10.f23786c) && C2558y.c(this.f23787d, i10.f23787d);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f23787d) + F9.h.b(F9.h.b(Long.hashCode(this.f23784a) * 31, 31, this.f23785b), 31, this.f23786c);
    }

    public final String toString() {
        String strI = C2558y.i(this.f23784a);
        String strI2 = C2558y.i(this.f23785b);
        return C1283d.e(A6.m.b("LockupColors(label=", strI, ", secondaryLabel=", strI2, ", explicitBadge="), C2558y.i(this.f23786c), ", favoriteBadge=", C2558y.i(this.f23787d), ")");
    }
}
