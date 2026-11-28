package p984z0;

import ni.InterfaceC20884b;
import p108F.C1174A;

/* JADX INFO: renamed from: z0.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C25537L0 {
    /* JADX INFO: renamed from: a */
    public static final void m31696a(C1174A c1174a, int i10) {
        if (c1174a.f3647b == 0 || !(c1174a.m2115b(0) == i10 || c1174a.m2115b(c1174a.f3647b - 1) == i10)) {
            int i11 = c1174a.f3647b;
            c1174a.m1991e(i10);
            while (i11 > 0) {
                int i12 = ((i11 + 1) >>> 1) - 1;
                int iM2115b = c1174a.m2115b(i12);
                if (i10 <= iM2115b) {
                    break;
                }
                c1174a.m1995i(i11, iM2115b);
                i11 = i12;
            }
            c1174a.m1995i(i11, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m31697b(C1174A c1174a) {
        int iM2115b;
        int i10 = c1174a.f3647b;
        int iM2115b2 = c1174a.m2115b(0);
        while (c1174a.f3647b != 0 && c1174a.m2115b(0) == iM2115b2) {
            c1174a.m1995i(0, c1174a.m2116c());
            c1174a.m1994h(c1174a.f3647b - 1);
            int i11 = c1174a.f3647b;
            int i12 = i11 >>> 1;
            int i13 = 0;
            while (i13 < i12) {
                int iM2115b3 = c1174a.m2115b(i13);
                int i14 = (i13 + 1) * 2;
                int i15 = i14 - 1;
                int iM2115b4 = c1174a.m2115b(i15);
                if (i14 < i11 && (iM2115b = c1174a.m2115b(i14)) > iM2115b4) {
                    if (iM2115b <= iM2115b3) {
                        break;
                    }
                    c1174a.m1995i(i13, iM2115b);
                    c1174a.m1995i(i14, iM2115b3);
                    i13 = i14;
                } else {
                    if (iM2115b4 <= iM2115b3) {
                        break;
                    }
                    c1174a.m1995i(i13, iM2115b4);
                    c1174a.m1995i(i15, iM2115b3);
                    i13 = i15;
                }
            }
        }
        return iM2115b2;
    }
}
