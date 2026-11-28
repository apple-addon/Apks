package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f5706a = 0;

    static {
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            long r0 = (long) r0
            r2 = 32
            long r2 = r0 << r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            H.W.f5706a = r0
            return
    }

    public static O0.i a(O0.i r5, I.C1250l0 r6, int r7) {
            r0 = 1
            r7 = r7 & r0
            if (r7 == 0) goto L1c
            long r6 = (long) r0
            r1 = 32
            long r1 = r6 << r1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r3
            long r6 = r6 | r1
            O1.l r1 = new O1.l
            r1.<init>(r6)
            r6 = 0
            r7 = 1137180672(0x43c80000, float:400.0)
            I.l0 r6 = I.C1251m.e(r6, r7, r1, r0)
        L1c:
            O0.i r5 = Kf.f.g(r5)
            H.X0 r7 = new H.X0
            r7.<init>(r6)
            O0.i r5 = r5.d1(r7)
            return r5
    }
}
