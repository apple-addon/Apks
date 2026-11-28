package p047C3;

import p195J3.C2519q;

/* JADX INFO: renamed from: C3.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0502P extends IllegalStateException {

    /* JADX INFO: renamed from: a */
    public final int f1678a;

    /* JADX INFO: renamed from: b */
    public final int f1679b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0502P(int i10, int i11) {
        String strM4021d;
        if (i10 == 0) {
            strM4021d = C2519q.m4021d(i11, "Player stuck buffering and not loading for ", " ms");
        } else if (i10 == 1) {
            strM4021d = C2519q.m4021d(i11, "Player stuck buffering with no progress for ", " ms");
        } else if (i10 == 2) {
            strM4021d = C2519q.m4021d(i11, "Player stuck playing with no progress for ", " ms");
        } else if (i10 == 3) {
            strM4021d = C2519q.m4021d(i11, "Player stuck playing without ending for ", " ms");
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            strM4021d = C2519q.m4021d(i11, "Player stuck suppressed for ", " ms");
        }
        super(strM4021d);
        this.f1678a = i10;
        this.f1679b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0502P.class != obj.getClass()) {
            return false;
        }
        C0502P c0502p = (C0502P) obj;
        return this.f1678a == c0502p.f1678a && this.f1679b == c0502p.f1679b;
    }

    public final int hashCode() {
        return ((527 + this.f1678a) * 31) + this.f1679b;
    }
}
