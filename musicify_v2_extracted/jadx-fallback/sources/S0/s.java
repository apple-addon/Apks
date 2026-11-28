package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends O0.i.c implements p291o1.B, p291o1.r {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Z0.c f18945L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18946M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public O0.c f18947Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p252m1.InterfaceC5453k f18948T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f18949U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public V0.C2559z f18950V;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f18951a;

        public a(p252m1.y0 r1) {
                r0 = this;
                r0.f18951a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r2) {
                r1 = this;
                m1.y0$a r2 = (m1.y0.a) r2
                m1.y0 r1 = r1.f18951a
                r0 = 0
                m1.y0.a.k(r2, r1, r0, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public static boolean s2(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            boolean r0 = U0.f.a(r2, r0)
            if (r0 != 0) goto L24
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            r3 = 2147483647(0x7fffffff, float:NaN)
            r2 = r2 & r3
            r3 = 2139095040(0x7f800000, float:Infinity)
            if (r2 >= r3) goto L24
            r2 = 1
            return r2
        L24:
            r2 = 0
            return r2
    }

    public static boolean t2(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            boolean r0 = U0.f.a(r2, r0)
            if (r0 != 0) goto L21
            r0 = 32
            long r2 = r2 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            r3 = 2147483647(0x7fffffff, float:NaN)
            r2 = r2 & r3
            r3 = 2139095040(0x7f800000, float:Infinity)
            if (r2 >= r3) goto L21
            r2 = 1
            return r2
        L21:
            r2 = 0
            return r2
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p291o1.B
    public final int h(p291o1.L r3, p252m1.InterfaceC5472u r4, int r5) {
            r2 = this;
            boolean r3 = r2.r2()
            if (r3 == 0) goto L1d
            r3 = 7
            r0 = 0
            long r0 = O1.b.b(r0, r5, r3)
            long r2 = r2.u2(r0)
            int r4 = r4.v(r5)
            int r2 = O1.a.j(r2)
            int r2 = java.lang.Math.max(r2, r4)
            return r2
        L1d:
            int r2 = r4.v(r5)
            return r2
    }

    @Override // p291o1.r
    public final void i(p291o1.H r18) {
            r17 = this;
            r0 = r17
            Z0.c r1 = r0.f18945L
            long r1 = r1.h()
            boolean r3 = t2(r1)
            r5 = r18
            X0.a r10 = r5.f66522a
            r4 = 32
            if (r3 == 0) goto L1c
            long r6 = r1 >> r4
            int r3 = (int) r6
            float r3 = java.lang.Float.intBitsToFloat(r3)
            goto L26
        L1c:
            long r6 = r10.c()
            long r6 = r6 >> r4
            int r3 = (int) r6
            float r3 = java.lang.Float.intBitsToFloat(r3)
        L26:
            boolean r6 = s2(r1)
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r6 == 0) goto L38
            long r1 = r1 & r7
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            goto L42
        L38:
            long r1 = r10.c()
            long r1 = r1 & r7
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
        L42:
            int r2 = java.lang.Float.floatToRawIntBits(r3)
            long r2 = (long) r2
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r11 = (long) r1
            long r1 = r2 << r4
            long r11 = r11 & r7
            long r1 = r1 | r11
            long r11 = r10.c()
            long r11 = r11 >> r4
            int r3 = (int) r11
            float r3 = java.lang.Float.intBitsToFloat(r3)
            r6 = 0
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L60
            goto L6e
        L60:
            long r11 = r10.c()
            long r11 = r11 & r7
            int r3 = (int) r11
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L71
        L6e:
            r1 = 0
            goto L7f
        L71:
            m1.k r3 = r0.f18948T
            long r11 = r10.c()
            long r11 = r3.a(r1, r11)
            long r1 = F2.a.o(r1, r11)
        L7f:
            O0.c r11 = r0.f18947Q
            long r12 = r1 >> r4
            int r3 = (int) r12
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r3 = java.lang.Math.round(r3)
            long r12 = r1 & r7
            int r6 = (int) r12
            float r6 = java.lang.Float.intBitsToFloat(r6)
            int r6 = java.lang.Math.round(r6)
            long r12 = (long) r3
            long r12 = r12 << r4
            long r14 = (long) r6
            long r14 = r14 & r7
            long r12 = r12 | r14
            long r14 = r10.c()
            long r14 = r14 >> r4
            int r3 = (int) r14
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r3 = java.lang.Math.round(r3)
            long r14 = r10.c()
            long r14 = r14 & r7
            int r6 = (int) r14
            float r6 = java.lang.Float.intBitsToFloat(r6)
            int r6 = java.lang.Math.round(r6)
            long r14 = (long) r3
            long r14 = r14 << r4
            r3 = r4
            long r4 = (long) r6
            long r4 = r4 & r7
            long r14 = r14 | r4
            O1.n r16 = r18.getLayoutDirection()
            long r4 = r11.a(r12, r14, r16)
            long r11 = r4 >> r3
            int r3 = (int) r11
            float r3 = (float) r3
            long r4 = r4 & r7
            int r4 = (int) r4
            float r11 = (float) r4
            X0.a$b r4 = r10.f25367b
            X0.b r4 = r4.f25374a
            r4.a(r3, r11)
            Z0.c r4 = r0.f18945L     // Catch: java.lang.Throwable -> Led
            float r8 = r0.f18949U     // Catch: java.lang.Throwable -> Led
            V0.z r9 = r0.f18950V     // Catch: java.lang.Throwable -> Led
            r5 = r18
            r6 = r1
            r4.g(r5, r6, r8, r9)     // Catch: java.lang.Throwable -> Led
            X0.a$b r0 = r10.f25367b
            X0.b r0 = r0.f25374a
            float r1 = -r3
            float r2 = -r11
            r0.a(r1, r2)
            r18.Z1()
            return
        Led:
            r0 = move-exception
            X0.a$b r1 = r10.f25367b
            X0.b r1 = r1.f25374a
            float r2 = -r3
            float r3 = -r11
            r1.a(r2, r3)
            throw r0
    }

    @Override // p291o1.B
    public final int k(p291o1.L r3, p252m1.InterfaceC5472u r4, int r5) {
            r2 = this;
            boolean r3 = r2.r2()
            if (r3 == 0) goto L1e
            r3 = 13
            r0 = 0
            long r0 = O1.b.b(r5, r0, r3)
            long r2 = r2.u2(r0)
            int r4 = r4.o(r5)
            int r2 = O1.a.i(r2)
            int r2 = java.lang.Math.max(r2, r4)
            return r2
        L1e:
            int r2 = r4.o(r5)
            return r2
    }

    @Override // p291o1.B
    public final int n(p291o1.L r3, p252m1.InterfaceC5472u r4, int r5) {
            r2 = this;
            boolean r3 = r2.r2()
            if (r3 == 0) goto L1e
            r3 = 13
            r0 = 0
            long r0 = O1.b.b(r5, r0, r3)
            long r2 = r2.u2(r0)
            int r4 = r4.f(r5)
            int r2 = O1.a.i(r2)
            int r2 = java.lang.Math.max(r2, r4)
            return r2
        L1e:
            int r2 = r4.f(r5)
            return r2
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r1, p252m1.Z r2, long r3) {
            r0 = this;
            long r3 = r0.u2(r3)
            m1.y0 r0 = r2.z(r3)
            int r2 = r0.f65019a
            int r3 = r0.f65020b
            S0.s$a r4 = new S0.s$a
            r4.<init>(r0)
            bi.y r0 = p042bi.y.f36259a
            m1.b0 r0 = r1.G0(r2, r3, r0, r4)
            return r0
    }

    public final boolean r2() {
            r4 = this;
            boolean r0 = r4.f18946M
            if (r0 == 0) goto L15
            Z0.c r4 = r4.f18945L
            long r0 = r4.h()
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L15
            r4 = 1
            return r4
        L15:
            r4 = 0
            return r4
    }

    @Override // p291o1.B
    public final int s(p291o1.L r3, p252m1.InterfaceC5472u r4, int r5) {
            r2 = this;
            boolean r3 = r2.r2()
            if (r3 == 0) goto L1d
            r3 = 7
            r0 = 0
            long r0 = O1.b.b(r0, r5, r3)
            long r2 = r2.u2(r0)
            int r4 = r4.x(r5)
            int r2 = O1.a.j(r2)
            int r2 = java.lang.Math.max(r2, r4)
            return r2
        L1d:
            int r2 = r4.x(r5)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PainterModifier(painter="
            r0.<init>(r1)
            Z0.c r1 = r2.f18945L
            r0.append(r1)
            java.lang.String r1 = ", sizeToIntrinsics="
            r0.append(r1)
            boolean r1 = r2.f18946M
            r0.append(r1)
            java.lang.String r1 = ", alignment="
            r0.append(r1)
            O0.c r1 = r2.f18947Q
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            float r1 = r2.f18949U
            r0.append(r1)
            java.lang.String r1 = ", colorFilter="
            r0.append(r1)
            V0.z r2 = r2.f18950V
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final long u2(long r12) {
            r11 = this;
            boolean r0 = O1.a.d(r12)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L10
            boolean r0 = O1.a.c(r12)
            if (r0 == 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            boolean r3 = O1.a.f(r12)
            if (r3 == 0) goto L1e
            boolean r3 = O1.a.e(r12)
            if (r3 == 0) goto L1e
            r1 = r2
        L1e:
            boolean r2 = r11.r2()
            if (r2 != 0) goto L26
            if (r0 != 0) goto L28
        L26:
            if (r1 == 0) goto L3a
        L28:
            int r5 = O1.a.h(r12)
            int r7 = O1.a.g(r12)
            r6 = 0
            r8 = 0
            r9 = 10
            r3 = r12
            long r11 = O1.a.a(r3, r5, r6, r7, r8, r9)
            return r11
        L3a:
            r0 = r12
            Z0.c r12 = r11.f18945L
            long r12 = r12.h()
            boolean r2 = t2(r12)
            r3 = 32
            if (r2 == 0) goto L55
            long r4 = r12 >> r3
            int r2 = (int) r4
            float r2 = java.lang.Float.intBitsToFloat(r2)
            int r2 = java.lang.Math.round(r2)
            goto L59
        L55:
            int r2 = O1.a.j(r0)
        L59:
            boolean r4 = s2(r12)
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r4 == 0) goto L6f
            long r12 = r12 & r5
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            int r12 = java.lang.Math.round(r12)
            goto L73
        L6f:
            int r12 = O1.a.i(r0)
        L73:
            int r13 = O1.b.g(r2, r0)
            int r12 = O1.b.f(r12, r0)
            float r13 = (float) r13
            float r12 = (float) r12
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            long r7 = (long) r13
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r12 = (long) r12
            long r7 = r7 << r3
            long r12 = r12 & r5
            long r12 = r12 | r7
            boolean r2 = r11.r2()
            if (r2 != 0) goto L92
            goto L104
        L92:
            Z0.c r2 = r11.f18945L
            long r7 = r2.h()
            boolean r2 = t2(r7)
            if (r2 != 0) goto La6
            long r7 = r12 >> r3
            int r2 = (int) r7
            float r2 = java.lang.Float.intBitsToFloat(r2)
            goto Lb2
        La6:
            Z0.c r2 = r11.f18945L
            long r7 = r2.h()
            long r7 = r7 >> r3
            int r2 = (int) r7
            float r2 = java.lang.Float.intBitsToFloat(r2)
        Lb2:
            Z0.c r4 = r11.f18945L
            long r7 = r4.h()
            boolean r4 = s2(r7)
            if (r4 != 0) goto Lc6
            long r7 = r12 & r5
            int r4 = (int) r7
            float r4 = java.lang.Float.intBitsToFloat(r4)
            goto Ld2
        Lc6:
            Z0.c r4 = r11.f18945L
            long r7 = r4.h()
            long r7 = r7 & r5
            int r4 = (int) r7
            float r4 = java.lang.Float.intBitsToFloat(r4)
        Ld2:
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r7 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r4)
            long r9 = (long) r2
            long r7 = r7 << r3
            long r9 = r9 & r5
            long r7 = r7 | r9
            long r9 = r12 >> r3
            int r2 = (int) r9
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto Lec
            goto Lf7
        Lec:
            long r9 = r12 & r5
            int r2 = (int) r9
            float r2 = java.lang.Float.intBitsToFloat(r2)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto Lfa
        Lf7:
            r12 = 0
            goto L104
        Lfa:
            m1.k r11 = r11.f18948T
            long r11 = r11.a(r7, r12)
            long r12 = F2.a.o(r7, r11)
        L104:
            long r2 = r12 >> r3
            int r11 = (int) r2
            float r11 = java.lang.Float.intBitsToFloat(r11)
            int r11 = java.lang.Math.round(r11)
            int r2 = O1.b.g(r11, r0)
            long r11 = r12 & r5
            int r11 = (int) r11
            float r11 = java.lang.Float.intBitsToFloat(r11)
            int r11 = java.lang.Math.round(r11)
            int r4 = O1.b.f(r11, r0)
            r3 = 0
            r5 = 0
            r6 = 10
            long r11 = O1.a.a(r0, r2, r3, r4, r5, r6)
            return r11
    }
}
