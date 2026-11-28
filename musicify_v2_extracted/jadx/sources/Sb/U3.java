package Sb;

import J3.C1344j;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19857b;

    public U3(long j10, long j11) {
        this.f19856a = j10;
        this.f19857b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U3)) {
            return false;
        }
        U3 u9 = (U3) obj;
        return C2558y.c(this.f19856a, u9.f19856a) && C2558y.c(this.f19857b, u9.f19857b);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f19857b) + (Long.hashCode(this.f19856a) * 31);
    }

    public final String toString() {
        return C1344j.e("StandardShelfColors(label=", C2558y.i(this.f19856a), ", secondaryLabel=", C2558y.i(this.f19857b), ")");
    }
}
