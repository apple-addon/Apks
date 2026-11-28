package Z3;

import C3.C1005x;

/* JADX INFO: renamed from: Z3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2798f {
    public static void a(long j10, C3.K k10, M[] mArr) {
        int i10;
        int iA;
        while (true) {
            if (k10.a() <= 1) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (k10.a() == 0) {
                    i10 = -1;
                    break;
                }
                int iA2 = k10.A();
                i11 += iA2;
                if (iA2 != 255) {
                    i10 = i11;
                    break;
                }
            }
            int i12 = 0;
            do {
                if (k10.a() == 0) {
                    i12 = -1;
                    break;
                } else {
                    iA = k10.A();
                    i12 += iA;
                }
            } while (iA == 255);
            int i13 = k10.f1639b + i12;
            if (i12 == -1 || i12 > k10.a()) {
                C1005x.g("Skipping remainder of malformed SEI NAL unit.");
                i13 = k10.f1640c;
            } else if (i10 == 4 && i12 >= 8) {
                int iA3 = k10.A();
                int iH = k10.H();
                int iM = iH == 49 ? k10.m() : 0;
                int iA4 = k10.A();
                if (iH == 47) {
                    k10.O(1);
                }
                boolean z10 = iA3 == 181 && (iH == 49 || iH == 47) && iA4 == 3;
                if (iH == 49) {
                    z10 &= iM == 1195456820;
                }
                if (z10) {
                    b(j10, k10, mArr);
                }
            }
            k10.N(i13);
        }
    }

    public static void b(long j10, C3.K k10, M[] mArr) {
        int iA = k10.A();
        if ((iA & 64) != 0) {
            k10.O(1);
            int i10 = (iA & 31) * 3;
            int i11 = k10.f1639b;
            for (M m10 : mArr) {
                k10.N(i11);
                m10.b(i10, k10);
                F3.m.y(j10 != com.google.android.exoplayer2.C.TIME_UNSET);
                m10.e(j10, 1, i10, 0, null);
            }
        }
    }
}
