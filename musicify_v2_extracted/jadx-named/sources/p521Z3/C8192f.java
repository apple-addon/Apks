package p521Z3;

import com.google.android.exoplayer2.C16311C;
import p047C3.C0497K;
import p047C3.C0550x;
import p112F3.C1255m;

/* JADX INFO: renamed from: Z3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8192f {
    /* JADX INFO: renamed from: a */
    public static void m10721a(long j10, C0497K c0497k, InterfaceC8183M[] interfaceC8183MArr) {
        int i10;
        int iM870A;
        while (true) {
            if (c0497k.m885a() <= 1) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (c0497k.m885a() == 0) {
                    i10 = -1;
                    break;
                }
                int iM870A2 = c0497k.m870A();
                i11 += iM870A2;
                if (iM870A2 != 255) {
                    i10 = i11;
                    break;
                }
            }
            int i12 = 0;
            do {
                if (c0497k.m885a() == 0) {
                    i12 = -1;
                    break;
                } else {
                    iM870A = c0497k.m870A();
                    i12 += iM870A;
                }
            } while (iM870A == 255);
            int i13 = c0497k.f1632b + i12;
            if (i12 == -1 || i12 > c0497k.m885a()) {
                C0550x.m1062g("Skipping remainder of malformed SEI NAL unit.");
                i13 = c0497k.f1633c;
            } else if (i10 == 4 && i12 >= 8) {
                int iM870A3 = c0497k.m870A();
                int iM877H = c0497k.m877H();
                int iM894m = iM877H == 49 ? c0497k.m894m() : 0;
                int iM870A4 = c0497k.m870A();
                if (iM877H == 47) {
                    c0497k.m884O(1);
                }
                boolean z10 = iM870A3 == 181 && (iM877H == 49 || iM877H == 47) && iM870A4 == 3;
                if (iM877H == 49) {
                    z10 &= iM894m == 1195456820;
                }
                if (z10) {
                    m10722b(j10, c0497k, interfaceC8183MArr);
                }
            }
            c0497k.m883N(i13);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m10722b(long j10, C0497K c0497k, InterfaceC8183M[] interfaceC8183MArr) {
        int iM870A = c0497k.m870A();
        if ((iM870A & 64) != 0) {
            c0497k.m884O(1);
            int i10 = (iM870A & 31) * 3;
            int i11 = c0497k.f1632b;
            for (InterfaceC8183M interfaceC8183M : interfaceC8183MArr) {
                c0497k.m883N(i11);
                interfaceC8183M.mo7219b(i10, c0497k);
                C1255m.m2211y(j10 != C16311C.TIME_UNSET);
                interfaceC8183M.mo5384e(j10, 1, i10, 0, null);
            }
        }
    }
}
