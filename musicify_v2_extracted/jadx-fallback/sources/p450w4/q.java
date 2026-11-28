package p450w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Z3.M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.M f80244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w4.n.a f80245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f80246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f80248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f80249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p450w4.n f80250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p509z3.r f80251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f80252i;

    public q(Z3.M r1, w4.n.a r2) {
            r0 = this;
            r0.<init>()
            r0.f80244a = r1
            r0.f80245b = r2
            r1 = 0
            r0.f80247d = r1
            r0.f80248e = r1
            byte[] r1 = C3.d0.f1725f
            r0.f80249f = r1
            C3.K r1 = new C3.K
            r1.<init>()
            r0.f80246c = r1
            return
    }

    @Override // Z3.M
    public final int c(p509z3.InterfaceC7050m r3, int r4, boolean r5) throws java.io.IOException {
            r2 = this;
            w4.n r0 = r2.f80250g
            if (r0 != 0) goto Lb
            Z3.M r2 = r2.f80244a
            int r2 = r2.c(r3, r4, r5)
            return r2
        Lb:
            r2.h(r4)
            byte[] r0 = r2.f80249f
            int r1 = r2.f80248e
            int r3 = r3.read(r0, r1, r4)
            r4 = -1
            if (r3 != r4) goto L22
            if (r5 == 0) goto L1c
            return r4
        L1c:
            java.io.EOFException r2 = new java.io.EOFException
            r2.<init>()
            throw r2
        L22:
            int r4 = r2.f80248e
            int r4 = r4 + r3
            r2.f80248e = r4
            return r3
    }

    @Override // Z3.M
    public final void d(C3.K r2, int r3, int r4) {
            r1 = this;
            w4.n r0 = r1.f80250g
            if (r0 != 0) goto La
            Z3.M r1 = r1.f80244a
            r1.d(r2, r3, r4)
            return
        La:
            r1.h(r3)
            byte[] r4 = r1.f80249f
            int r0 = r1.f80248e
            r2.k(r4, r0, r3)
            int r2 = r1.f80248e
            int r2 = r2 + r3
            r1.f80248e = r2
            return
    }

    @Override // Z3.M
    public final void e(long r5, int r7, int r8, int r9, Z3.M.a r10) {
            r4 = this;
            w4.n r0 = r4.f80250g
            if (r0 != 0) goto La
            Z3.M r4 = r4.f80244a
            r4.e(r5, r7, r8, r9, r10)
            return
        La:
            r1 = 0
            if (r10 != 0) goto Lf
            r10 = 1
            goto L10
        Lf:
            r10 = r1
        L10:
            java.lang.String r0 = "DRM on subtitles is not supported"
            F3.m.m(r0, r10)
            int r10 = r4.f80248e
            int r10 = r10 - r9
            int r10 = r10 - r8
            r2 = r5
            w4.n r5 = r4.f80250g     // Catch: java.lang.RuntimeException -> L2e
            byte[] r6 = r4.f80249f     // Catch: java.lang.RuntimeException -> L2e
            w4.n$b r9 = w4.n.b.f80234c     // Catch: java.lang.RuntimeException -> L2e
            r0 = r7
            r7 = r10
            w4.p r10 = new w4.p     // Catch: java.lang.RuntimeException -> L2b
            r10.<init>(r4, r2, r0)     // Catch: java.lang.RuntimeException -> L2b
            r5.b(r6, r7, r8, r9, r10)     // Catch: java.lang.RuntimeException -> L2b
            goto L3a
        L2b:
            r0 = move-exception
        L2c:
            r5 = r0
            goto L31
        L2e:
            r0 = move-exception
            r7 = r10
            goto L2c
        L31:
            boolean r6 = r4.f80252i
            if (r6 == 0) goto L47
            java.lang.String r6 = "Parsing subtitles failed, ignoring sample."
            C3.C1005x.h(r6, r5)
        L3a:
            int r10 = r7 + r8
            r4.f80247d = r10
            int r5 = r4.f80248e
            if (r10 != r5) goto L46
            r4.f80247d = r1
            r4.f80248e = r1
        L46:
            return
        L47:
            throw r5
    }

    @Override // Z3.M
    public final void f(p509z3.r r6) {
            r5 = this;
            java.lang.String r0 = r6.f86915o
            r0.getClass()
            java.lang.String r0 = r6.f86915o
            int r1 = p509z3.A.h(r0)
            r2 = 3
            if (r1 != r2) goto L10
            r1 = 1
            goto L11
        L10:
            r1 = 0
        L11:
            F3.m.n(r1)
            z3.r r1 = r5.f80251h
            boolean r1 = r6.equals(r1)
            w4.n$a r2 = r5.f80245b
            if (r1 != 0) goto L2e
            r5.f80251h = r6
            boolean r1 = r2.a(r6)
            if (r1 == 0) goto L2b
            w4.n r1 = r2.c(r6)
            goto L2c
        L2b:
            r1 = 0
        L2c:
            r5.f80250g = r1
        L2e:
            w4.n r1 = r5.f80250g
            Z3.M r5 = r5.f80244a
            if (r1 != 0) goto L38
            r5.f(r6)
            return
        L38:
            z3.r$a r1 = r6.a()
            java.lang.String r3 = "application/x-media3-cues"
            java.lang.String r3 = p509z3.A.n(r3)
            r1.f86959n = r3
            r1.f86956j = r0
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r1.f86964s = r3
            int r6 = r2.b(r6)
            r1.f86937L = r6
            J3.C1365w.a(r1, r5)
            return
    }

    public final void h(int r5) {
            r4 = this;
            byte[] r0 = r4.f80249f
            int r0 = r0.length
            int r1 = r4.f80248e
            int r0 = r0 - r1
            if (r0 < r5) goto L9
            return
        L9:
            int r0 = r4.f80247d
            int r1 = r1 - r0
            int r0 = r1 * 2
            int r5 = r5 + r1
            int r5 = java.lang.Math.max(r0, r5)
            byte[] r0 = r4.f80249f
            int r2 = r0.length
            if (r5 > r2) goto L1a
            r5 = r0
            goto L1c
        L1a:
            byte[] r5 = new byte[r5]
        L1c:
            int r2 = r4.f80247d
            r3 = 0
            java.lang.System.arraycopy(r0, r2, r5, r3, r1)
            r4.f80247d = r3
            r4.f80248e = r1
            r4.f80249f = r5
            return
    }
}
