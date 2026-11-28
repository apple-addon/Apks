package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y implements p252m1.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p291o1.N f64949a;

    public Y(p291o1.N r1) {
            r0 = this;
            r0.<init>()
            r0.f64949a = r1
            return
    }

    @Override // p252m1.A
    public final p252m1.A E() {
            r1 = this;
            boolean r0 = r1.b()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            p234l1.a.b(r0)
        Lb:
            o1.N r1 = r1.f64949a
            o1.d0 r1 = r1.f66571M
            o1.E r1 = r1.f66708M
            o1.b0 r1 = r1.f66494i0
            o1.d0 r1 = r1.f66678d
            o1.d0 r1 = r1.f66712V
            if (r1 == 0) goto L22
            o1.N r1 = r1.l1()
            if (r1 == 0) goto L22
            m1.Y r1 = r1.f66574U
            return r1
        L22:
            r1 = 0
            return r1
    }

    @Override // p252m1.A
    public final void G(p252m1.A r1, float[] r2) {
            r0 = this;
            o1.N r0 = r0.f64949a
            o1.d0 r0 = r0.f66571M
            r0.G(r1, r2)
            return
    }

    @Override // p252m1.A
    public final long H(p252m1.A r10, long r11) {
            r9 = this;
            boolean r0 = r10 instanceof p252m1.Y
            o1.N r1 = r9.f64949a
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r4 = 32
            if (r0 == 0) goto L9f
            m1.Y r10 = (p252m1.Y) r10
            o1.N r9 = r10.f64949a
            o1.d0 r10 = r9.f66571M
            r10.F1()
            o1.d0 r10 = r1.f66571M
            o1.d0 r0 = r9.f66571M
            o1.d0 r10 = r10.i1(r0)
            o1.N r10 = r10.l1()
            r0 = 0
            if (r10 == 0) goto L50
            long r5 = r9.Y0(r10, r0)
            long r11 = E1.M.s(r11)
            long r11 = O1.j.d(r5, r11)
            long r9 = r1.Y0(r10, r0)
            long r9 = O1.j.c(r11, r9)
            long r11 = r9 >> r4
            int r11 = (int) r11
            float r11 = (float) r11
            long r9 = r9 & r2
            int r9 = (int) r9
            float r9 = (float) r9
            int r10 = java.lang.Float.floatToRawIntBits(r11)
            long r10 = (long) r10
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r0 = (long) r9
            long r9 = r10 << r4
            long r11 = r0 & r2
            long r9 = r9 | r11
            return r9
        L50:
            o1.N r10 = Gj.r.g(r9)
            long r5 = r9.Y0(r10, r0)
            long r7 = r10.f66572Q
            long r5 = O1.j.d(r5, r7)
            long r11 = E1.M.s(r11)
            long r11 = O1.j.d(r5, r11)
            o1.N r9 = Gj.r.g(r1)
            long r0 = r1.Y0(r9, r0)
            long r5 = r9.f66572Q
            long r0 = O1.j.d(r0, r5)
            long r11 = O1.j.c(r11, r0)
            long r0 = r11 >> r4
            int r0 = (int) r0
            float r0 = (float) r0
            long r11 = r11 & r2
            int r11 = (int) r11
            float r11 = (float) r11
            int r12 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r12
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r11 = (long) r11
            long r0 = r0 << r4
            long r11 = r11 & r2
            long r11 = r11 | r0
            o1.d0 r9 = r9.f66571M
            o1.d0 r9 = r9.f66712V
            kotlin.jvm.internal.l.d(r9)
            o1.d0 r10 = r10.f66571M
            o1.d0 r10 = r10.f66712V
            kotlin.jvm.internal.l.d(r10)
            long r9 = r9.H(r10, r11)
            return r9
        L9f:
            o1.N r0 = Gj.r.g(r1)
            m1.Y r1 = r0.f66574U
            long r11 = r9.H(r1, r11)
            long r5 = r0.f66572Q
            long r7 = r5 >> r4
            int r9 = (int) r7
            float r9 = (float) r9
            long r5 = r5 & r2
            int r1 = (int) r5
            float r1 = (float) r1
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r5 = (long) r9
            int r9 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r9
            long r4 = r5 << r4
            long r1 = r7 & r2
            long r1 = r1 | r4
            long r11 = U0.c.e(r11, r1)
            o1.d0 r9 = r0.f66571M
            O0.i$c r0 = r9.n1()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld4
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            p234l1.a.b(r0)
        Ld4:
            r9.F1()
            o1.d0 r0 = r9.f66712V
            if (r0 != 0) goto Ldc
            goto Ldd
        Ldc:
            r9 = r0
        Ldd:
            r0 = 0
            long r9 = r9.H(r10, r0)
            long r9 = U0.c.f(r11, r9)
            return r9
    }

    @Override // p252m1.A
    public final long I(long r4) {
            r3 = this;
            o1.N r0 = r3.f64949a
            o1.d0 r0 = r0.f66571M
            long r1 = r3.c()
            long r3 = U0.c.f(r4, r1)
            long r3 = r0.I(r3)
            return r3
    }

    @Override // p252m1.A
    public final U0.d N(p252m1.A r1, boolean r2) {
            r0 = this;
            o1.N r0 = r0.f64949a
            o1.d0 r0 = r0.f66571M
            U0.d r0 = r0.N(r1, r2)
            return r0
    }

    @Override // p252m1.A
    public final long a() {
            r6 = this;
            o1.N r6 = r6.f64949a
            int r0 = r6.f65019a
            int r6 = r6.f65020b
            long r0 = (long) r0
            r2 = 32
            long r0 = r0 << r2
            long r2 = (long) r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            return r0
    }

    @Override // p252m1.A
    public final boolean b() {
            r0 = this;
            o1.N r0 = r0.f64949a
            o1.d0 r0 = r0.f66571M
            O0.i$c r0 = r0.n1()
            boolean r0 = r0.f14366H
            return r0
    }

    public final long c() {
            r7 = this;
            o1.N r0 = r7.f64949a
            o1.N r1 = Gj.r.g(r0)
            m1.Y r2 = r1.f66574U
            r3 = 0
            long r5 = r7.H(r2, r3)
            o1.d0 r7 = r1.f66571M
            o1.d0 r0 = r0.f66571M
            long r0 = r0.H(r7, r3)
            long r0 = U0.c.e(r5, r0)
            return r0
    }

    @Override // p252m1.A
    public final long i(long r3) {
            r2 = this;
            o1.N r0 = r2.f64949a
            o1.d0 r0 = r0.f66571M
            long r3 = r0.i(r3)
            long r0 = r2.c()
            long r2 = U0.c.f(r3, r0)
            return r2
    }

    @Override // p252m1.A
    public final long m(long r3) {
            r2 = this;
            o1.N r0 = r2.f64949a
            o1.d0 r0 = r0.f66571M
            long r3 = r0.m(r3)
            long r0 = r2.c()
            long r2 = U0.c.f(r3, r0)
            return r2
    }

    @Override // p252m1.A
    public final long p(long r4) {
            r3 = this;
            o1.N r0 = r3.f64949a
            o1.d0 r0 = r0.f66571M
            long r1 = r3.c()
            long r3 = U0.c.f(r4, r1)
            long r3 = r0.p(r3)
            return r3
    }

    @Override // p252m1.A
    public final long q(p252m1.A r1, long r2) {
            r0 = this;
            long r0 = r0.H(r1, r2)
            return r0
    }

    @Override // p252m1.A
    public final void u(float[] r1) {
            r0 = this;
            o1.N r0 = r0.f64949a
            o1.d0 r0 = r0.f66571M
            r0.u(r1)
            return
    }

    @Override // p252m1.A
    public final long y(long r5) {
            r4 = this;
            o1.N r5 = r4.f64949a
            o1.d0 r5 = r5.f66571M
            long r0 = r4.c()
            r2 = 0
            long r0 = U0.c.f(r2, r0)
            long r4 = r5.y(r0)
            return r4
    }
}
