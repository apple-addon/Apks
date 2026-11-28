package N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M0.q<p308oi.q<N.d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit>> f12607a;

    public g() {
            r1 = this;
            r1.<init>()
            M0.q r0 = new M0.q
            r0.<init>()
            r1.f12607a = r0
            return
    }

    public static void b(N.g r0, p308oi.p r1, H0.h r2, p308oi.a r3, int r4) {
            r4 = r4 & 8
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            r0.getClass()
            N.f r4 = new N.f
            r4.<init>(r1, r0, r2, r3)
            H0.h r1 = new H0.h
            r2 = -1789283891(0xffffffff9559b1cd, float:-4.396306E-26)
            r3 = 1
            r1.<init>(r2, r4, r3)
            M0.q<oi.q<N.d, z0.n, java.lang.Integer, kotlin.Unit>> r0 = r0.f12607a
            r0.add(r1)
            return
    }

    public final void a(N.d r7, p506z0.InterfaceC6988n r8, int r9) {
            r6 = this;
            r0 = -798501095(0xffffffffd067d719, float:-1.5558534E10)
            z0.q r8 = r8.i(r0)
            boolean r0 = r8.O(r7)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r9
            boolean r1 = r8.O(r6)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            r1 = r0 & 19
            r2 = 18
            r3 = 0
            if (r1 == r2) goto L26
            r1 = 1
            goto L27
        L26:
            r1 = r3
        L27:
            r2 = r0 & 1
            boolean r1 = r8.s(r2, r1)
            if (r1 == 0) goto L49
            M0.q<oi.q<N.d, z0.n, java.lang.Integer, kotlin.Unit>> r1 = r6.f12607a
            int r2 = r1.size()
        L35:
            if (r3 >= r2) goto L4c
            java.lang.Object r4 = r1.get(r3)
            oi.q r4 = (p308oi.q) r4
            r5 = r0 & 14
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.invoke(r7, r8, r5)
            int r3 = r3 + 1
            goto L35
        L49:
            r8.I()
        L4c:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L5a
            N.e r0 = new N.e
            r1 = 0
            r0.<init>(r9, r1, r6, r7)
            r8.f85921d = r0
        L5a:
            return
    }
}
