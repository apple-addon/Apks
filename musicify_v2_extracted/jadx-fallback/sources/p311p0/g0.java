package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends p311p0.AbstractC5628k<p311p0.g0> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E1.L f67611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p024b0.O1 f67612i;

    public g0(E1.L r8, E1.B r9, p024b0.O1 r10, p311p0.z0 r11) {
            r7 = this;
            z1.c r1 = r8.f3071a
            if (r10 == 0) goto L8
            z1.Q r0 = r10.f34333a
        L6:
            r4 = r0
            goto La
        L8:
            r0 = 0
            goto L6
        La:
            long r2 = r8.f3072b
            r0 = r7
            r5 = r9
            r6 = r11
            r0.<init>(r1, r2, r4, r5, r6)
            r0.f67611h = r8
            r0.f67612i = r10
            return
    }

    public final java.util.List<E1.InterfaceC1051j> q(p308oi.l<? super p311p0.g0, ? extends E1.InterfaceC1051j> r6) {
            r5 = this;
            r0 = 0
            long r1 = r5.f67632f
            boolean r1 = p507z1.W.d(r1)
            if (r1 == 0) goto L18
            java.lang.Object r5 = r6.invoke(r5)
            E1.j r5 = (E1.InterfaceC1051j) r5
            if (r5 == 0) goto L16
            java.util.List r5 = Bd.c.l(r5)
            return r5
        L16:
            r5 = 0
            return r5
        L18:
            E1.b r6 = new E1.b
            java.lang.String r1 = ""
            r6.<init>(r1, r0)
            E1.I r1 = new E1.I
            long r2 = r5.f67632f
            int r2 = p507z1.W.g(r2)
            long r3 = r5.f67632f
            int r5 = p507z1.W.g(r3)
            r1.<init>(r2, r5)
            r5 = 2
            E1.j[] r5 = new E1.InterfaceC1051j[r5]
            r5[r0] = r6
            r6 = 1
            r5[r6] = r1
            java.util.List r5 = p042bi.o.t(r5)
            return r5
    }

    public final int r(p024b0.O1 r8, int r9) {
            r7 = this;
            m1.A r0 = r8.f34334b
            if (r0 == 0) goto L11
            m1.A r1 = r8.f34335c
            if (r1 == 0) goto Le
            r2 = 1
            U0.d r0 = r1.N(r0, r2)
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 != 0) goto L13
        L11:
            U0.d r0 = U0.d.f21744e
        L13:
            E1.L r1 = r7.f67611h
            long r1 = r1.f3072b
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            E1.B r7 = r7.f67630d
            int r1 = r7.b(r1)
            z1.Q r8 = r8.f34333a
            U0.d r1 = r8.c(r1)
            long r5 = r0.e()
            long r5 = r5 & r3
            int r0 = (int) r5
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r9 = (float) r9
            float r0 = r0 * r9
            float r9 = r1.f21746b
            float r0 = r0 + r9
            float r9 = r1.f21745a
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r1 = (long) r9
            int r9 = java.lang.Float.floatToRawIntBits(r0)
            long r5 = (long) r9
            r9 = 32
            long r0 = r1 << r9
            long r2 = r5 & r3
            long r0 = r0 | r2
            z1.s r8 = r8.f86314b
            int r8 = r8.g(r0)
            int r7 = r7.a(r8)
            return r7
    }
}
