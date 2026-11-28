package H;

import I.C1250l0;
import I.C1251m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f5706a;

    static {
        long j10 = Integer.MIN_VALUE;
        f5706a = (j10 & 4294967295L) | (j10 << 32);
    }

    public static O0.i a(O0.i iVar, C1250l0 c1250l0, int i10) {
        if ((i10 & 1) != 0) {
            long j10 = 1;
            c1250l0 = C1251m.e(0.0f, 400.0f, new O1.l((j10 & 4294967295L) | (j10 << 32)), 1);
        }
        return Kf.f.g(iVar).d1(new X0(c1250l0));
    }
}
