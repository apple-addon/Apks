package C3;

import J3.C1358q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1686b;

    /* JADX WARN: Illegal instructions before constructor call */
    public P(int i10, int i11) {
        String strD;
        if (i10 == 0) {
            strD = C1358q.d(i11, "Player stuck buffering and not loading for ", " ms");
        } else if (i10 == 1) {
            strD = C1358q.d(i11, "Player stuck buffering with no progress for ", " ms");
        } else if (i10 == 2) {
            strD = C1358q.d(i11, "Player stuck playing with no progress for ", " ms");
        } else if (i10 == 3) {
            strD = C1358q.d(i11, "Player stuck playing without ending for ", " ms");
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            strD = C1358q.d(i11, "Player stuck suppressed for ", " ms");
        }
        super(strD);
        this.f1685a = i10;
        this.f1686b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || P.class != obj.getClass()) {
            return false;
        }
        P p8 = (P) obj;
        return this.f1685a == p8.f1685a && this.f1686b == p8.f1686b;
    }

    public final int hashCode() {
        return ((527 + this.f1685a) * 31) + this.f1686b;
    }
}
