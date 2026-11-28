package p136g4;

import C3.K;
import Z3.C2802j;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static boolean a(C2802j c2802j, boolean z10) throws IOException {
        int i10;
        K k10 = new K(16);
        boolean z11 = true;
        while (true) {
            k10.K(8);
            if (!c2802j.peekFully(k10.f1638a, 0, 8, true)) {
                break;
            }
            long jC = k10.C();
            int iM = k10.m();
            if (jC != 1) {
                i10 = 8;
            } else {
                if (!c2802j.peekFully(k10.f1638a, 8, 8, true)) {
                    break;
                }
                jC = k10.G();
                i10 = 16;
            }
            long j10 = i10;
            if (jC < j10) {
                break;
            }
            int i11 = (int) (jC - j10);
            if (z11) {
                if (iM != 1718909296 || i11 < 8) {
                    break;
                }
                k10.K(4);
                c2802j.peekFully(k10.f1638a, 0, 4, false);
                if (k10.m() != 1751476579) {
                    break;
                }
                if (!z10) {
                    return true;
                }
                c2802j.c(i11 - 4, false);
                z11 = false;
            } else {
                if (iM == 1836086884) {
                    return true;
                }
                if (i11 != 0) {
                    c2802j.c(i11, false);
                }
            }
        }
        return false;
    }
}
