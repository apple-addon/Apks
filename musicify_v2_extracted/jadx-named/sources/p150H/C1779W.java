package p150H;

import p170I.C2126l0;
import p170I.C2128m;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p295O1.C4298l;

/* JADX INFO: renamed from: H.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1779W {

    /* JADX INFO: renamed from: a */
    public static final long f5752a;

    static {
        long j10 = Integer.MIN_VALUE;
        f5752a = (j10 & 4294967295L) | (j10 << 32);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC4280i m3011a(InterfaceC4280i interfaceC4280i, C2126l0 c2126l0, int i10) {
        if ((i10 & 1) != 0) {
            long j10 = 1;
            c2126l0 = C2128m.m3508e(0.0f, 400.0f, new C4298l((j10 & 4294967295L) | (j10 << 32)), 1);
        }
        return C3300f.m5180g(interfaceC4280i).mo6436d1(new C1782X0(c2126l0));
    }
}
