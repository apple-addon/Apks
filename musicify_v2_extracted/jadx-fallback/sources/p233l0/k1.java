package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends p291o1.AbstractC5575m implements p291o1.B, p291o1.InterfaceC5584t, p291o1.InterfaceC5565h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p233l0.l1 f63310Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f63311T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final Y.f f63312U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> f63313V;

    public k1(p233l0.l1 r7, p233l0.m1 r8, p507z1.X r9, boolean r10, p024b0.T0 r11) {
            r6 = this;
            r6.<init>()
            r6.f63310Q = r7
            r6.f63311T = r10
            Y.f r10 = new Y.f
            Y.d r7 = r7.f63322g
            r10.<init>(r7)
            r6.r2(r10)
            r6.f63312U = r10
            l0.l1 r7 = r6.f63310Q
            r7.getClass()
            boolean r3 = r6.f63311T
            r4 = r3 ^ 1
            l0.i1 r6 = r7.f63316a
            r6.getClass()
            l0.i1$c r0 = new l0.i1$c
            int r7 = r11.f34372c
            r10 = 4
            if (r7 != r10) goto L2d
            r7 = 1
        L29:
            r5 = r7
            r1 = r8
            r2 = r9
            goto L2f
        L2d:
            r7 = 0
            goto L29
        L2f:
            r0.<init>(r1, r2, r3, r4, r5)
            z0.C0 r6 = r6.f63273a
            r6.setValue(r0)
            return
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(p291o1.AbstractC5558d0 r1) {
            r0 = this;
            l0.l1 r0 = r0.f63310Q
            z0.C0 r0 = r0.f63318c
            r0.setValue(r1)
            return
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r8, p252m1.Z r9, long r10) {
            r7 = this;
            l0.l1 r0 = r7.f63310Q
            O1.n r3 = r8.getLayoutDirection()
            z0.E1 r1 = p312p1.C5675o0.f67969k
            java.lang.Object r1 = p291o1.C5567i.a(r7, r1)
            r4 = r1
            D1.f$a r4 = (D1.f.a) r4
            l0.i1 r0 = r0.f63316a
            r0.getClass()
            l0.i1$b r1 = new l0.i1$b
            r2 = r8
            r5 = r10
            r1.<init>(r2, r3, r4, r5)
            z0.C0 r8 = r0.f63274b
            r8.setValue(r1)
            z0.C0 r8 = r0.f63273a
            java.lang.Object r8 = r8.getValue()
            l0.i1$c r8 = (l0.i1.c) r8
            if (r8 == 0) goto L9a
            z1.Q r8 = r0.e(r8, r1)
            r10 = 32
            long r0 = r8.f86315c
            long r10 = r0 >> r10
            int r10 = (int) r10
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r11 = (int) r0
            long r0 = O1.a.C0145a.b(r10, r10, r11, r11)
            m1.y0 r9 = r9.z(r0)
            l0.l1 r0 = r7.f63310Q
            boolean r1 = r7.f63311T
            r3 = 0
            if (r1 == 0) goto L5a
            z1.s r1 = r8.f86314b
            float r1 = r1.b(r3)
            int r1 = p024b0.C3021l1.a(r1)
            float r1 = r2.q1(r1)
            goto L5b
        L5a:
            float r1 = (float) r3
        L5b:
            z0.C0 r0 = r0.f63321f
            O1.f r3 = new O1.f
            r3.<init>(r1)
            r0.setValue(r3)
            java.util.Map<m1.a, java.lang.Integer> r0 = r7.f63313V
            if (r0 != 0) goto L6f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r1 = 2
            r0.<init>(r1)
        L6f:
            m1.o r1 = p252m1.C5435b.f64951a
            float r3 = r8.f86316d
            int r3 = java.lang.Math.round(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.put(r1, r3)
            m1.o r1 = p252m1.C5435b.f64952b
            float r8 = r8.f86317e
            int r8 = java.lang.Math.round(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r0.put(r1, r8)
            r7.f63313V = r0
            Sa.J r7 = new Sa.J
            r8 = 5
            r7.<init>(r9, r8)
            m1.b0 r7 = r2.G0(r10, r11, r0, r7)
            return r7
        L9a:
            java.lang.String r7 = "Called layoutWithNewMeasureInputs before updateNonMeasureInputs"
            R.d.d(r7)
            ai.h r7 = new ai.h
            r7.<init>()
            throw r7
    }
}
