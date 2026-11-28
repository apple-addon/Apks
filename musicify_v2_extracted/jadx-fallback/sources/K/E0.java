package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.T f9438a = null;

    static {
            K.C0 r0 = new K.C0
            r1 = 0
            r0.<init>(r1)
            z0.T r1 = new z0.T
            r1.<init>(r0)
            K.E0.f9438a = r1
            return
    }

    public static final O0.i a(O0.i r2, Q.k r3, K.B0 r4) {
            if (r4 != 0) goto L3
            return r2
        L3:
            boolean r0 = r4 instanceof K.I0
            if (r0 == 0) goto L13
            K.G0 r0 = new K.G0
            K.I0 r4 = (K.I0) r4
            r0.<init>(r3, r4)
            O0.i r2 = r2.d1(r0)
            return r2
        L13:
            p1.G0$a r0 = p312p1.G0.f67799a
            K.D0 r1 = new K.D0
            r1.<init>(r4, r3)
            O0.i r2 = O0.h.a(r2, r0, r1)
            return r2
    }
}
