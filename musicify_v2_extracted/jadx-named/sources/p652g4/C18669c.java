package p652g4;

import java.io.IOException;
import p047C3.C0497K;
import p521Z3.C8196j;

/* JADX INFO: renamed from: g4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18669c {
    /* JADX INFO: renamed from: a */
    public static boolean m24792a(C8196j c8196j, boolean z10) throws IOException {
        int i10;
        C0497K c0497k = new C0497K(16);
        boolean z11 = true;
        while (true) {
            c0497k.m880K(8);
            if (!c8196j.peekFully(c0497k.f1631a, 0, 8, true)) {
                break;
            }
            long jM872C = c0497k.m872C();
            int iM894m = c0497k.m894m();
            if (jM872C != 1) {
                i10 = 8;
            } else {
                if (!c8196j.peekFully(c0497k.f1631a, 8, 8, true)) {
                    break;
                }
                jM872C = c0497k.m876G();
                i10 = 16;
            }
            long j10 = i10;
            if (jM872C < j10) {
                break;
            }
            int i11 = (int) (jM872C - j10);
            if (z11) {
                if (iM894m != 1718909296 || i11 < 8) {
                    break;
                }
                c0497k.m880K(4);
                c8196j.peekFully(c0497k.f1631a, 0, 4, false);
                if (c0497k.m894m() != 1751476579) {
                    break;
                }
                if (!z10) {
                    return true;
                }
                c8196j.m10725c(i11 - 4, false);
                z11 = false;
            } else {
                if (iM894m == 1836086884) {
                    return true;
                }
                if (i11 != 0) {
                    c8196j.m10725c(i11, false);
                }
            }
        }
        return false;
    }
}
