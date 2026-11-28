package S;

/* JADX INFO: renamed from: S.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2063g extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f18766L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18767M;

    @Override // p291o1.B
    public final int h(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r1) goto Le
            float r1 = (float) r3
            float r0 = r0.f18766L
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            return r0
        Le:
            int r0 = r2.v(r3)
            return r0
    }

    @Override // p291o1.B
    public final int k(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r1) goto Le
            float r1 = (float) r3
            float r0 = r0.f18766L
            float r1 = r1 / r0
            int r0 = java.lang.Math.round(r1)
            return r0
        Le:
            int r0 = r2.o(r3)
            return r0
    }

    @Override // p291o1.B
    public final int n(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r1) goto Le
            float r1 = (float) r3
            float r0 = r0.f18766L
            float r1 = r1 / r0
            int r0 = java.lang.Math.round(r1)
            return r0
        Le:
            int r0 = r2.f(r3)
            return r0
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r8, p252m1.Z r9, long r10) {
            r7 = this;
            boolean r0 = r7.f18767M
            r1 = 0
            r3 = 1
            r4 = 0
            if (r0 != 0) goto L67
            long r5 = r7.s2(r10, r3)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L14
            goto Lc0
        L14:
            long r5 = r7.r2(r10, r3)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L20
            goto Lc0
        L20:
            long r5 = r7.u2(r10, r3)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L2c
            goto Lc0
        L2c:
            long r5 = r7.t2(r10, r3)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L38
            goto Lc0
        L38:
            long r5 = r7.s2(r10, r4)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L44
            goto Lc0
        L44:
            long r5 = r7.r2(r10, r4)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L50
            goto Lc0
        L50:
            long r5 = r7.u2(r10, r4)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L5c
            goto Lc0
        L5c:
            long r5 = r7.t2(r10, r4)
            boolean r7 = O1.l.b(r5, r1)
            if (r7 != 0) goto Lbf
            goto Lc0
        L67:
            long r5 = r7.r2(r10, r3)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L72
            goto Lc0
        L72:
            long r5 = r7.s2(r10, r3)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L7d
            goto Lc0
        L7d:
            long r5 = r7.t2(r10, r3)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L88
            goto Lc0
        L88:
            long r5 = r7.u2(r10, r3)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L93
            goto Lc0
        L93:
            long r5 = r7.r2(r10, r4)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto L9e
            goto Lc0
        L9e:
            long r5 = r7.s2(r10, r4)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto La9
            goto Lc0
        La9:
            long r5 = r7.t2(r10, r4)
            boolean r0 = O1.l.b(r5, r1)
            if (r0 != 0) goto Lb4
            goto Lc0
        Lb4:
            long r5 = r7.u2(r10, r4)
            boolean r7 = O1.l.b(r5, r1)
            if (r7 != 0) goto Lbf
            goto Lc0
        Lbf:
            r5 = r1
        Lc0:
            boolean r7 = O1.l.b(r5, r1)
            if (r7 != 0) goto Le7
            r7 = 32
            long r10 = r5 >> r7
            int r7 = (int) r10
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r10 & r5
            int r10 = (int) r10
            if (r7 < 0) goto Ld6
            r11 = r3
            goto Ld7
        Ld6:
            r11 = r4
        Ld7:
            if (r10 < 0) goto Lda
            goto Ldb
        Lda:
            r3 = r4
        Ldb:
            r11 = r11 & r3
            if (r11 != 0) goto Le3
            java.lang.String r11 = "width and height must be >= 0"
            O1.i.a(r11)
        Le3:
            long r10 = O1.b.h(r7, r7, r10, r10)
        Le7:
            m1.y0 r7 = r9.z(r10)
            int r9 = r7.f65019a
            int r10 = r7.f65020b
            Ck.k0 r11 = new Ck.k0
            r0 = 1
            r11.<init>(r7, r0)
            bi.y r7 = p042bi.y.f36259a
            m1.b0 r7 = r8.G0(r9, r10, r7, r11)
            return r7
    }

    public final long r2(long r3, boolean r5) {
            r2 = this;
            int r0 = O1.a.g(r3)
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L28
            float r1 = (float) r0
            float r2 = r2.f18766L
            float r1 = r1 * r2
            int r2 = java.lang.Math.round(r1)
            if (r2 <= 0) goto L28
            if (r5 == 0) goto L1b
            boolean r3 = S.J0.d(r2, r0, r3)
            if (r3 == 0) goto L28
        L1b:
            long r2 = (long) r2
            r4 = 32
            long r2 = r2 << r4
            long r4 = (long) r0
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            long r2 = r2 | r4
            return r2
        L28:
            r2 = 0
            return r2
    }

    @Override // p291o1.B
    public final int s(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r1) goto Le
            float r1 = (float) r3
            float r0 = r0.f18766L
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            return r0
        Le:
            int r0 = r2.x(r3)
            return r0
    }

    public final long s2(long r5, boolean r7) {
            r4 = this;
            int r0 = O1.a.h(r5)
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L29
            float r1 = (float) r0
            float r4 = r4.f18766L
            float r1 = r1 / r4
            int r4 = java.lang.Math.round(r1)
            if (r4 <= 0) goto L29
            if (r7 == 0) goto L1b
            boolean r5 = S.J0.d(r0, r4, r5)
            if (r5 == 0) goto L29
        L1b:
            long r5 = (long) r0
            r7 = 32
            long r5 = r5 << r7
            long r0 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r5 | r0
            return r4
        L29:
            r4 = 0
            return r4
    }

    public final long t2(long r3, boolean r5) {
            r2 = this;
            int r0 = O1.a.i(r3)
            float r1 = (float) r0
            float r2 = r2.f18766L
            float r1 = r1 * r2
            int r2 = java.lang.Math.round(r1)
            if (r2 <= 0) goto L23
            if (r5 == 0) goto L16
            boolean r3 = S.J0.d(r2, r0, r3)
            if (r3 == 0) goto L23
        L16:
            long r2 = (long) r2
            r4 = 32
            long r2 = r2 << r4
            long r4 = (long) r0
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            long r2 = r2 | r4
            return r2
        L23:
            r2 = 0
            return r2
    }

    public final long u2(long r5, boolean r7) {
            r4 = this;
            int r0 = O1.a.j(r5)
            float r1 = (float) r0
            float r4 = r4.f18766L
            float r1 = r1 / r4
            int r4 = java.lang.Math.round(r1)
            if (r4 <= 0) goto L24
            if (r7 == 0) goto L16
            boolean r5 = S.J0.d(r0, r4, r5)
            if (r5 == 0) goto L24
        L16:
            long r5 = (long) r0
            r7 = 32
            long r5 = r5 << r7
            long r0 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r5 | r0
            return r4
        L24:
            r4 = 0
            return r4
    }
}
