package p506z0;

import F.A;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class L0 {
    public static final void a(A a10, int i10) {
        if (a10.f3637b == 0 || !(a10.b(0) == i10 || a10.b(a10.f3637b - 1) == i10)) {
            int i11 = a10.f3637b;
            a10.e(i10);
            while (i11 > 0) {
                int i12 = ((i11 + 1) >>> 1) - 1;
                int iB = a10.b(i12);
                if (i10 <= iB) {
                    break;
                }
                a10.i(i11, iB);
                i11 = i12;
            }
            a10.i(i11, i10);
        }
    }

    public static final int b(A a10) {
        int iB;
        int i10 = a10.f3637b;
        int iB2 = a10.b(0);
        while (a10.f3637b != 0 && a10.b(0) == iB2) {
            a10.i(0, a10.c());
            a10.h(a10.f3637b - 1);
            int i11 = a10.f3637b;
            int i12 = i11 >>> 1;
            int i13 = 0;
            while (i13 < i12) {
                int iB3 = a10.b(i13);
                int i14 = (i13 + 1) * 2;
                int i15 = i14 - 1;
                int iB4 = a10.b(i15);
                if (i14 < i11 && (iB = a10.b(i14)) > iB4) {
                    if (iB <= iB3) {
                        break;
                    }
                    a10.i(i13, iB);
                    a10.i(i14, iB3);
                    i13 = i14;
                } else {
                    if (iB4 <= iB3) {
                        break;
                    }
                    a10.i(i13, iB4);
                    a10.i(i15, iB3);
                    i13 = i15;
                }
            }
        }
        return iB2;
    }
}
