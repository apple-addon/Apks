package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P0 extends p291o1.AbstractC5575m implements p291o1.B, p291o1.r, p291o1.InterfaceC5565h, p291o1.InterfaceC5584t, p291o1.G0 {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f63076Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f63077T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public p233l0.l1 f63078U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p233l0.m1 f63079V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public p251m0.q f63080W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public V0.i0 f63081X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f63082Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public K.p1 f63083Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public O.D0 f63084a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p153h0.q f63085b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public p311p0.InterfaceC5635s f63086c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public p233l0.D f63087d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Nj.J0 f63088e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p507z1.W f63089f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public U0.d f63090g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f63091h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f63092i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final p251m0.AbstractC5427g f63093j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final p153h0.o f63094k0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1", f = "TextFieldCoreModifier.kt", l = {619}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p233l0.P0 f63096b;

        /* JADX INFO: renamed from: l0.P0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1$2", f = "TextFieldCoreModifier.kt", l = {621}, m = "invokeSuspend", v = 1)
        public static final class C0746a extends p150gi.i implements p308oi.p<java.lang.Integer, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63097a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ int f63098b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p233l0.P0 f63099c;

            public C0746a(p233l0.P0 r1, kotlin.coroutines.Continuation<? super l0.P0.a.C0746a> r2) {
                    r0 = this;
                    r0.f63099c = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    l0.P0$a$a r0 = new l0.P0$a$a
                    l0.P0 r1 = r1.f63099c
                    r0.<init>(r1, r3)
                    java.lang.Number r2 = (java.lang.Number) r2
                    int r1 = r2.intValue()
                    r0.f63098b = r1
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Integer r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r1 = r1.intValue()
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    l0.P0$a$a r0 = (l0.P0.a.C0746a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f63097a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L3a
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    int r4 = r3.f63098b
                    int r4 = java.lang.Math.abs(r4)
                    if (r4 != r2) goto L3a
                    l0.P0 r4 = r3.f63099c
                    l0.D r4 = r4.f63087d0
                    if (r4 == 0) goto L3a
                    r3.f63097a = r2
                    l0.C r1 = new l0.C
                    r2 = 0
                    r1.<init>(r4, r2)
                    java.lang.Object r3 = Nj.H.e(r1, r3)
                    if (r3 != r0) goto L35
                    goto L37
                L35:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                L37:
                    if (r3 != r0) goto L3a
                    return r0
                L3a:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public a(p233l0.P0 r1, kotlin.coroutines.Continuation<? super l0.P0.a> r2) {
                r0 = this;
                r0.f63096b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                l0.P0$a r1 = new l0.P0$a
                l0.P0 r0 = r0.f63096b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.P0$a r0 = (l0.P0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f63095a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3a
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                kotlin.jvm.internal.D r6 = new kotlin.jvm.internal.D
                r6.<init>()
                r6.f62967a = r2
                L1.i r1 = new L1.i
                l0.P0 r3 = r5.f63096b
                r4 = 5
                r1.<init>(r3, r4, r6)
                Qj.m0 r6 = C4.f.l(r1)
                l0.P0$a$a r1 = new l0.P0$a$a
                r4 = 0
                r1.<init>(r3, r4)
                r5.f63095a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r6, r1, r5)
                if (r5 != r0) goto L3a
                return r0
            L3a:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public P0(boolean r1, boolean r2, p233l0.l1 r3, p233l0.m1 r4, p251m0.q r5, V0.i0 r6, boolean r7, K.p1 r8, O.D0 r9, p153h0.q r10, p311p0.InterfaceC5635s r11) {
            r0 = this;
            r0.<init>()
            r0.f63076Q = r1
            r0.f63077T = r2
            r0.f63078U = r3
            r0.f63079V = r4
            r0.f63080W = r5
            r0.f63081X = r6
            r0.f63082Y = r7
            r0.f63083Z = r8
            r0.f63084a0 = r9
            r0.f63085b0 = r10
            r0.f63086c0 = r11
            U0.d r6 = new U0.d
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r6.<init>(r7, r7, r7, r7)
            r0.f63090g0 = r6
            if (r1 != 0) goto L29
            if (r2 == 0) goto L27
            goto L29
        L27:
            r1 = 0
            goto L2a
        L29:
            r1 = 1
        L2a:
            w1.K<oi.a<U0.c>> r2 = K.N0.f9509a
            m0.i r2 = new m0.i
            r2.<init>(r4, r5, r3, r1)
            r0.r2(r2)
            r0.f63093j0 = r2
            h0.o r1 = new h0.o
            h0.q r2 = r0.f63085b0
            l0.Q0 r3 = new l0.Q0
            r4 = 0
            r3.<init>(r0, r4)
            l0.R0 r5 = new l0.R0
            r5.<init>(r0, r4)
            com.apple.android.music.library3.e r4 = new com.apple.android.music.library3.e
            r6 = 3
            r4.<init>(r0, r6)
            r1.<init>(r2, r3, r5, r4)
            r0.r2(r1)
            r0.f63094k0 = r1
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r1) {
            r0 = this;
            m0.g r0 = r0.f63093j0
            r0.I0(r1)
            return
    }

    @Override // p291o1.r
    public final void i(p291o1.H r23) {
            r22 = this;
            r0 = r22
            r23.Z1()
            l0.m1 r1 = r0.f63079V
            k0.b r1 = r1.d()
            l0.l1 r2 = r0.f63078U
            z1.Q r2 = r2.c()
            if (r2 != 0) goto L14
            return
        L14:
            kotlin.Pair<k0.g, z1.W> r3 = r1.f61741f
            if (r3 == 0) goto L90
            java.lang.Object r4 = r3.component1()
            k0.g r4 = (p213k0.g) r4
            int r4 = r4.f61755a
            java.lang.Object r3 = r3.component2()
            z1.W r3 = (p507z1.W) r3
            long r5 = r3.f86329a
            boolean r3 = p507z1.W.d(r5)
            if (r3 == 0) goto L2f
            goto L90
        L2f:
            int r3 = p507z1.W.g(r5)
            int r5 = p507z1.W.f(r5)
            V0.k r7 = r2.j(r3, r5)
            r3 = 1
            if (r4 != r3) goto L7d
            z1.P r3 = r2.f86313a
            z1.X r3 = r3.f86304b
            z1.L r4 = r3.f86331a
            K1.k r4 = r4.f86281a
            V0.v r8 = r4.d()
            if (r8 == 0) goto L5a
            r10 = 0
            r13 = 56
            r9 = 1045220557(0x3e4ccccd, float:0.2)
            r11 = 0
            r12 = 0
            r6 = r23
            X0.e.A(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L90
        L5a:
            long r3 = r3.b()
            r5 = 16
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L65
            goto L67
        L65:
            long r3 = V0.C2558y.f23304b
        L67:
            float r5 = V0.C2558y.d(r3)
            r6 = 1045220557(0x3e4ccccd, float:0.2)
            float r5 = r5 * r6
            long r8 = V0.C2558y.b(r3, r5)
            r11 = 0
            r12 = 60
            r10 = 0
            r6 = r23
            X0.e.g0(r6, r7, r8, r10, r11, r12)
            goto L90
        L7d:
            z0.T r3 = p311p0.B0.f67495a
            java.lang.Object r3 = p291o1.C5567i.a(r0, r3)
            p0.A0 r3 = (p311p0.A0) r3
            long r8 = r3.f67490b
            r11 = 0
            r12 = 60
            r10 = 0
            r6 = r23
            X0.e.g0(r6, r7, r8, r10, r11, r12)
        L90:
            long r3 = r1.f61739d
            boolean r5 = p507z1.W.d(r3)
            kotlin.Pair<k0.g, z1.W> r1 = r1.f61741f
            if (r5 == 0) goto Lf7
            X0.a$b r3 = r23.E1()
            V0.x r3 = r3.a()
            p507z1.V.a(r3, r2)
            if (r1 != 0) goto L129
            l0.D r1 = r0.f63087d0
            r2 = 0
            if (r1 == 0) goto Lb5
            z0.z0 r1 = r1.f63025c
            float r1 = r1.a()
            r21 = r1
            goto Lb7
        Lb5:
            r21 = r2
        Lb7:
            int r1 = (r21 > r2 ? 1 : (r21 == r2 ? 0 : -1))
            if (r1 != 0) goto Lbc
            goto L129
        Lbc:
            boolean r1 = r0.u2()
            if (r1 != 0) goto Lc3
            goto L129
        Lc3:
            m0.q r1 = r0.f63080W
            U0.d r1 = r1.k()
            V0.i0 r15 = r0.f63081X
            float r2 = r1.f21747c
            float r3 = r1.f21745a
            float r20 = r2 - r3
            r2 = 1073741824(0x40000000, float:2.0)
            float r2 = r20 / r2
            float r2 = r2 + r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r2 = (long) r2
            float r4 = r1.f21746b
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            r6 = 32
            long r2 = r2 << r6
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            long r16 = r2 | r4
            long r18 = r1.c()
            r14 = r23
            r14.j0(r15, r16, r18, r20, r21)
            goto L129
        Lf7:
            if (r1 != 0) goto L11e
            int r1 = p507z1.W.g(r3)
            int r3 = p507z1.W.f(r3)
            if (r1 == r3) goto L11e
            z0.T r4 = p311p0.B0.f67495a
            java.lang.Object r4 = p291o1.C5567i.a(r0, r4)
            p0.A0 r4 = (p311p0.A0) r4
            long r4 = r4.f67490b
            V0.k r15 = r2.j(r1, r3)
            r19 = 0
            r20 = 60
            r18 = 0
            r14 = r23
            r16 = r4
            X0.e.g0(r14, r15, r16, r18, r19, r20)
        L11e:
            X0.a$b r1 = r23.E1()
            V0.x r1 = r1.a()
            p507z1.V.a(r1, r2)
        L129:
            m0.g r0 = r0.f63093j0
            r6 = r23
            r0.i(r6)
            return
    }

    @Override // O0.i.c
    public final void j2() {
            r1 = this;
            boolean r0 = r1.f63076Q
            if (r0 == 0) goto Ld
            boolean r0 = r1.u2()
            if (r0 == 0) goto Ld
            r1.v2()
        Ld:
            return
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(p291o1.AbstractC5558d0 r2) {
            r1 = this;
            l0.l1 r0 = r1.f63078U
            z0.C0 r0 = r0.f63319d
            r0.setValue(r2)
            m0.g r1 = r1.f63093j0
            r1.m(r2)
            return
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r11, p252m1.Z r12, long r13) {
            r10 = this;
            O.D0 r0 = r10.f63084a0
            O.D0 r1 = O.D0.Vertical
            bi.y r2 = p042bi.y.f36259a
            if (r0 != r1) goto L2e
            r6 = 0
            r9 = 7
            r5 = 0
            r7 = 0
            r8 = 2147483647(0x7fffffff, float:NaN)
            r3 = r13
            long r13 = O1.a.a(r3, r5, r6, r7, r8, r9)
            m1.y0 r12 = r12.z(r13)
            int r13 = r12.f65020b
            int r14 = O1.a.g(r3)
            int r13 = java.lang.Math.min(r13, r14)
            int r14 = r12.f65019a
            l0.O0 r0 = new l0.O0
            r0.<init>(r10, r13, r12, r11)
            m1.b0 r10 = r11.G0(r14, r13, r2, r0)
            return r10
        L2e:
            r3 = r13
            r6 = 2147483647(0x7fffffff, float:NaN)
            r9 = 13
            r5 = 0
            r7 = 0
            r8 = 0
            long r13 = O1.a.a(r3, r5, r6, r7, r8, r9)
            m1.y0 r12 = r12.z(r13)
            int r13 = r12.f65019a
            int r14 = O1.a.h(r3)
            int r13 = java.lang.Math.min(r13, r14)
            int r14 = r12.f65020b
            l0.N0 r0 = new l0.N0
            r0.<init>(r10, r13, r12, r11)
            m1.b0 r10 = r11.G0(r13, r14, r2, r0)
            return r10
    }

    public final boolean u2() {
            r4 = this;
            boolean r0 = r4.f63082Y
            if (r0 == 0) goto L1d
            boolean r0 = r4.f63076Q
            if (r0 != 0) goto Lc
            boolean r0 = r4.f63077T
            if (r0 == 0) goto L1d
        Lc:
            V0.i0 r4 = r4.f63081X
            float r0 = p233l0.M0.f63067a
            if (r4 == 0) goto L1b
            long r0 = r4.f23277a
            r2 = 16
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L1b
            goto L1d
        L1b:
            r4 = 1
            return r4
        L1d:
            r4 = 0
            return r4
    }

    public final void v2() {
            r4 = this;
            l0.D r0 = r4.f63087d0
            if (r0 != 0) goto L1a
            l0.D r0 = new l0.D
            z0.E1 r1 = p312p1.C5675o0.w
            java.lang.Object r1 = p291o1.C5567i.a(r4, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r0.<init>(r1)
            r4.f63087d0 = r0
            p291o1.C5583s.a(r4)
        L1a:
            Nj.G r0 = r4.f2()
            l0.P0$a r1 = new l0.P0$a
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            r4.f63088e0 = r0
            return
    }

    public final void w2(m1.y0.a r10, int r11, int r12, long r13, O1.n r15) {
            r9 = this;
            K.p1 r0 = r9.f63083Z
            z0.A0 r0 = r0.f9760b
            r0.f(r11)
            int r0 = r12 - r11
            K.p1 r1 = r9.f63083Z
            r1.f(r0)
            z1.W r0 = r9.f63089f0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r0 == 0) goto L38
            int r3 = p507z1.W.f86328c
            long r3 = r13 & r1
            int r3 = (int) r3
            long r4 = r0.f86329a
            long r6 = r4 & r1
            int r0 = (int) r6
            if (r3 != r0) goto L38
            r0 = 32
            long r1 = r13 >> r0
            int r1 = (int) r1
            long r2 = r4 >> r0
            int r0 = (int) r2
            if (r1 != r0) goto L3d
            int r0 = r9.f63091h0
            if (r12 != r0) goto L3d
            int r0 = r9.f63092i0
            if (r11 == r0) goto L36
            goto L3d
        L36:
            r1 = -1
            goto L3d
        L38:
            int r0 = p507z1.W.f86328c
            long r0 = r13 & r1
            int r1 = (int) r0
        L3d:
            if (r1 < 0) goto L10e
            boolean r0 = r9.u2()
            if (r0 != 0) goto L47
            goto L10e
        L47:
            l0.l1 r0 = r9.f63078U
            z1.Q r0 = r0.c()
            if (r0 != 0) goto L51
            goto L10e
        L51:
            ui.f r2 = new ui.f
            z1.P r3 = r0.f86313a
            z1.c r3 = r3.f86303a
            java.lang.String r3 = r3.f86347b
            int r3 = r3.length()
            r4 = 0
            r5 = 1
            r2.<init>(r4, r3, r5)
            int r1 = p425ui.j.i(r1, r2)
            U0.d r0 = r0.c(r1)
            O1.n r1 = O1.n.Rtl
            if (r15 != r1) goto L70
            r15 = r5
            goto L71
        L70:
            r15 = r4
        L71:
            float r1 = p233l0.M0.f63067a
            int r10 = r10.x0(r1)
            float r1 = r0.f21745a
            float r2 = r0.f21747c
            if (r15 == 0) goto L80
            float r3 = (float) r12
            float r3 = r3 - r2
            goto L81
        L80:
            r3 = r1
        L81:
            if (r15 == 0) goto L88
            float r15 = (float) r12
            float r15 = r15 - r2
            float r10 = (float) r10
            float r15 = r15 + r10
            goto L8b
        L88:
            float r10 = (float) r10
            float r15 = r1 + r10
        L8b:
            r10 = 10
            U0.d r10 = U0.d.b(r0, r3, r15, r10)
            U0.d r15 = r9.f63090g0
            float r1 = r15.f21745a
            float r2 = r10.f21745a
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            float r3 = r10.f21746b
            if (r1 != 0) goto Lab
            float r15 = r15.f21746b
            int r15 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r15 != 0) goto Lab
            int r15 = r9.f63091h0
            if (r12 == r15) goto La8
            goto Lab
        La8:
            r15 = r12
            r12 = r4
            goto Lad
        Lab:
            r15 = r12
            r12 = r5
        Lad:
            if (r12 != 0) goto Lb3
            int r1 = r9.f63092i0
            if (r11 == r1) goto L10e
        Lb3:
            O.D0 r1 = r9.f63084a0
            O.D0 r6 = O.D0.Vertical
            if (r1 != r6) goto Lba
            r4 = r5
        Lba:
            if (r4 == 0) goto Lbd
            r2 = r3
        Lbd:
            if (r4 == 0) goto Lc2
            float r1 = r10.f21748d
            goto Lc4
        Lc2:
            float r1 = r10.f21747c
        Lc4:
            K.p1 r3 = r9.f63083Z
            z0.A0 r3 = r3.f9759a
            int r3 = r3.p()
            int r4 = r3 + r11
            float r4 = (float) r4
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 <= 0) goto Ld5
        Ld3:
            float r1 = r1 - r4
            goto Lee
        Ld5:
            float r3 = (float) r3
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 >= 0) goto Le2
            float r7 = r1 - r2
            float r8 = (float) r11
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto Le2
            goto Ld3
        Le2:
            if (r6 >= 0) goto Led
            float r1 = r1 - r2
            float r4 = (float) r11
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 > 0) goto Led
            float r1 = r2 - r3
            goto Lee
        Led:
            r1 = 0
        Lee:
            z1.W r2 = new z1.W
            r2.<init>(r13)
            r9.f63089f0 = r2
            r9.f63090g0 = r10
            r9.f63092i0 = r11
            r9.f63091h0 = r15
            Nj.G r15 = r9.f2()
            Nj.I r2 = Nj.I.UNDISPATCHED
            r10 = r9
            l0.S0 r9 = new l0.S0
            r14 = 0
            r13 = r0
            r11 = r1
            r9.<init>(r10, r11, r12, r13, r14)
            r10 = 0
            Nj.C1699g.c(r15, r10, r2, r9, r5)
        L10e:
            return
    }
}
