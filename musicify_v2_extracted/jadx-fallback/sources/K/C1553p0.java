package K;

/* JADX INFO: renamed from: K.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1553p0 extends p291o1.AbstractC5575m implements p291o1.r {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final K.C1542k f9755Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final K.C1535g0 f9756T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final S.T0 f9757U;

    public C1553p0(p173i1.T r1, K.C1542k r2, K.C1535g0 r3, S.T0 r4) {
            r0 = this;
            r0.<init>()
            r0.f9755Q = r2
            r0.f9756T = r3
            r0.f9757U = r4
            r0.r2(r1)
            return
    }

    public static boolean u2(float r3, long r4, android.widget.EdgeEffect r6, android.graphics.Canvas r7) {
            int r0 = r7.save()
            r7.rotate(r3)
            r3 = 32
            long r1 = r4 >> r3
            int r3 = (int) r1
            float r3 = java.lang.Float.intBitsToFloat(r3)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r7.translate(r3, r4)
            boolean r3 = r6.draw(r7)
            r7.restoreToCount(r0)
            return r3
    }

    @Override // p291o1.r
    public final void i(p291o1.H r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            X0.a r2 = r1.f66522a
            long r3 = r2.c()
            K.k r5 = r0.f9755Q
            r5.l(r3)
            long r3 = r2.c()
            boolean r3 = U0.f.e(r3)
            if (r3 == 0) goto L1d
            r1.Z1()
            return
        L1d:
            r1.Z1()
            z0.C0 r3 = r5.f9714d
            r3.getValue()
            X0.a$b r3 = r2.f25367b
            V0.x r3 = r3.a()
            android.graphics.Canvas r3 = V0.C2537c.b(r3)
            K.g0 r4 = r0.f9756T
            android.widget.EdgeEffect r6 = r4.f9682f
            boolean r6 = K.C1535g0.f(r6)
            r7 = 32
            S.T0 r0 = r0.f9757U
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r10 = 0
            if (r6 == 0) goto L72
            android.widget.EdgeEffect r6 = r4.c()
            long r11 = r2.c()
            long r11 = r11 & r8
            int r11 = (int) r11
            float r11 = java.lang.Float.intBitsToFloat(r11)
            float r11 = -r11
            O1.n r12 = r1.getLayoutDirection()
            float r12 = r0.c(r12)
            float r12 = r1.A1(r12)
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r13 = (long) r11
            int r11 = java.lang.Float.floatToRawIntBits(r12)
            long r11 = (long) r11
            long r13 = r13 << r7
            long r11 = r11 & r8
            long r11 = r11 | r13
            r13 = 1132920832(0x43870000, float:270.0)
            boolean r6 = u2(r13, r11, r6, r3)
            goto L73
        L72:
            r6 = r10
        L73:
            android.widget.EdgeEffect r11 = r4.f9680d
            boolean r11 = K.C1535g0.f(r11)
            r12 = 0
            r13 = 1
            if (r11 == 0) goto La7
            android.widget.EdgeEffect r11 = r4.e()
            float r14 = r0.f18671c
            float r14 = r1.A1(r14)
            int r15 = java.lang.Float.floatToRawIntBits(r12)
            r16 = r7
            r17 = r8
            long r7 = (long) r15
            int r9 = java.lang.Float.floatToRawIntBits(r14)
            long r14 = (long) r9
            long r7 = r7 << r16
            long r14 = r14 & r17
            long r7 = r7 | r14
            boolean r7 = u2(r12, r7, r11, r3)
            if (r7 != 0) goto La5
            if (r6 == 0) goto La3
            goto La5
        La3:
            r6 = r10
            goto Lab
        La5:
            r6 = r13
            goto Lab
        La7:
            r16 = r7
            r17 = r8
        Lab:
            android.widget.EdgeEffect r7 = r4.f9683g
            boolean r7 = K.C1535g0.f(r7)
            if (r7 == 0) goto Lf2
            android.widget.EdgeEffect r7 = r4.d()
            long r8 = r2.c()
            long r8 = r8 >> r16
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            int r8 = p347qi.a.b(r8)
            O1.n r9 = r1.getLayoutDirection()
            float r9 = r0.b(r9)
            float r8 = (float) r8
            float r8 = -r8
            float r9 = r1.A1(r9)
            float r9 = r9 + r8
            int r8 = java.lang.Float.floatToRawIntBits(r12)
            long r11 = (long) r8
            int r8 = java.lang.Float.floatToRawIntBits(r9)
            long r8 = (long) r8
            long r11 = r11 << r16
            long r8 = r8 & r17
            long r8 = r8 | r11
            r11 = 1119092736(0x42b40000, float:90.0)
            boolean r7 = u2(r11, r8, r7, r3)
            if (r7 != 0) goto Lf1
            if (r6 == 0) goto Lef
            goto Lf1
        Lef:
            r6 = r10
            goto Lf2
        Lf1:
            r6 = r13
        Lf2:
            android.widget.EdgeEffect r7 = r4.f9681e
            boolean r7 = K.C1535g0.f(r7)
            if (r7 == 0) goto L138
            android.widget.EdgeEffect r4 = r4.b()
            float r0 = r0.f18673e
            float r0 = r1.A1(r0)
            long r7 = r2.c()
            long r7 = r7 >> r16
            int r1 = (int) r7
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = -r1
            long r7 = r2.c()
            long r7 = r7 & r17
            int r2 = (int) r7
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = -r2
            float r2 = r2 + r0
            int r0 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r0
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r7 = (long) r2
            long r0 = r0 << r16
            long r7 = r7 & r17
            long r0 = r0 | r7
            r2 = 1127481344(0x43340000, float:180.0)
            boolean r0 = u2(r2, r0, r4, r3)
            if (r0 != 0) goto L136
            if (r6 == 0) goto L137
        L136:
            r10 = r13
        L137:
            r6 = r10
        L138:
            if (r6 == 0) goto L13d
            r5.c()
        L13d:
            return
    }
}
