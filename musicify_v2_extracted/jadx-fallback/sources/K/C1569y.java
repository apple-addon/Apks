package K;

/* JADX INFO: renamed from: K.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1569y extends O0.i.c implements p291o1.r, p291o1.InterfaceC5572k0, p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f9837L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public V0.AbstractC2555v f9838M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f9839Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public V0.f0 f9840T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f9841U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public O1.n f9842V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public V0.U f9843W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public V0.f0 f9844X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public V0.U f9845Y;

    @Override // p291o1.G0
    public final void I0(p447w1.L r1) {
            r0 = this;
            V0.f0 r0 = r0.f9840T
            p447w1.H.o(r1, r0)
            return
    }

    @Override // p291o1.r
    public final void i(p291o1.H r17) {
            r16 = this;
            r0 = r16
            V0.f0 r1 = r0.f9840T
            V0.a0$a r2 = V0.a0.f23213a
            if (r1 != r2) goto L3c
            long r1 = r0.f9837L
            long r3 = V0.C2558y.f23311i
            boolean r1 = V0.C2558y.c(r1, r3)
            if (r1 != 0) goto L21
            long r2 = r0.f9837L
            r8 = 0
            r10 = 126(0x7e, float:1.77E-43)
            r4 = 0
            r6 = 0
            r9 = 0
            r1 = r17
            X0.e.u1(r1, r2, r4, r6, r8, r9, r10)
        L21:
            V0.v r1 = r0.f9838M
            if (r1 == 0) goto L38
            float r6 = r0.f9839Q
            r7 = 0
            r10 = 118(0x76, float:1.65E-43)
            r2 = 0
            r4 = 0
            r8 = 0
            r9 = 0
            r0 = r17
            X0.e.J1(r0, r1, r2, r4, r6, r7, r8, r9, r10)
            r1 = r0
            goto L149
        L38:
            r1 = r17
            goto L149
        L3c:
            r1 = r17
            X0.a r2 = r1.f66522a
            long r3 = r2.c()
            long r5 = r0.f9841U
            boolean r3 = U0.f.a(r3, r5)
            if (r3 == 0) goto L64
            O1.n r3 = r1.getLayoutDirection()
            O1.n r4 = r0.f9842V
            if (r3 != r4) goto L64
            V0.f0 r3 = r0.f9844X
            V0.f0 r4 = r0.f9840T
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L64
            V0.U r3 = r0.f9843W
            kotlin.jvm.internal.l.d(r3)
            goto L72
        L64:
            K.x r3 = new K.x
            r4 = 0
            r3.<init>(r0, r4, r1)
            p291o1.C5574l0.a(r0, r3)
            V0.U r3 = r0.f9845Y
            r4 = 0
            r0.f9845Y = r4
        L72:
            r0.f9843W = r3
            long r4 = r2.c()
            r0.f9841U = r4
            O1.n r2 = r1.getLayoutDirection()
            r0.f9842V = r2
            V0.f0 r2 = r0.f9840T
            r0.f9844X = r2
            kotlin.jvm.internal.l.d(r3)
            long r4 = r0.f9837L
            long r6 = V0.C2558y.f23311i
            boolean r2 = V0.C2558y.c(r4, r6)
            if (r2 != 0) goto L96
            long r4 = r0.f9837L
            V0.V.b(r1, r3, r4)
        L96:
            V0.v r2 = r0.f9838M
            if (r2 == 0) goto L149
            float r6 = r0.f9839Q
            X0.i r4 = X0.i.f25382a
            boolean r0 = r3 instanceof V0.U.b
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r9 = 32
            r5 = 0
            r11 = 3
            if (r0 == 0) goto Ld1
            V0.U$b r3 = (V0.U.b) r3
            U0.d r0 = r3.f23206a
            float r3 = r0.f21745a
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r12 = (long) r3
            float r3 = r0.f21746b
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r14 = (long) r3
            long r9 = r12 << r9
            long r7 = r7 & r14
            long r7 = r7 | r9
            long r9 = V0.V.c(r0)
            r0 = r1
            r1 = r2
            r2 = r7
            r7 = r4
            r8 = r5
            r4 = r9
            r9 = r11
            r0.P0(r1, r2, r4, r6, r7, r8, r9)
            goto L149
        Ld1:
            r1 = r2
            boolean r0 = r3 instanceof V0.U.c
            if (r0 == 0) goto L134
            r10 = r3
            V0.U$c r10 = (V0.U.c) r10
            r2 = r1
            V0.k r1 = r10.f23208b
            if (r1 == 0) goto Le7
            r0 = r17
            r3 = r6
            r6 = r11
        Le2:
            r0.b2(r1, r2, r3, r4, r5, r6)
            goto L149
        Le7:
            r1 = r2
            r3 = r6
            r6 = r11
            U0.e r0 = r10.f23207a
            long r10 = r0.f21756h
            long r10 = r10 >> r9
            int r2 = (int) r10
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r10 = r0.f21749a
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r10 = (long) r10
            float r12 = r0.f21750b
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r12 = (long) r12
            long r10 = r10 << r9
            long r12 = r12 & r7
            long r10 = r10 | r12
            float r12 = r0.b()
            float r0 = r0.a()
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r12 = (long) r12
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r14 = (long) r0
            long r12 = r12 << r9
            long r14 = r14 & r7
            long r12 = r12 | r14
            int r0 = java.lang.Float.floatToRawIntBits(r2)
            long r14 = (long) r0
            int r0 = java.lang.Float.floatToRawIntBits(r2)
            long r5 = (long) r0
            long r14 = r14 << r9
            long r5 = r5 & r7
            long r6 = r14 | r5
            r0 = r17
            r8 = r3
            r9 = r4
            r2 = r10
            r4 = r12
            r10 = 0
            r11 = 3
            r0.D(r1, r2, r4, r6, r8, r9, r10, r11)
            goto L149
        L134:
            boolean r0 = r3 instanceof V0.U.a
            if (r0 == 0) goto L143
            V0.U$a r3 = (V0.U.a) r3
            V0.k r0 = r3.f23205a
            r2 = r1
            r3 = r6
            r6 = r11
            r1 = r0
            r0 = r17
            goto Le2
        L143:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L149:
            r17.Z1()
            return
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
            r2 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f9841U = r0
            r0 = 0
            r2.f9842V = r0
            r2.f9843W = r0
            r2.f9844X = r0
            p291o1.C5583s.a(r2)
            return
    }

    @Override // p291o1.G0
    public final boolean w() {
            r0 = this;
            r0 = 0
            return r0
    }
}
