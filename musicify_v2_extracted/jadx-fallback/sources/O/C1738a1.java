package O;

/* JADX INFO: renamed from: O.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1738a1 extends O.T implements p133g1.f, p291o1.G0 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public K.X0 f13931k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public O.InterfaceC1749f0 f13932l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final p154h1.b f13933m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final O.P0 f13934n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final O.C f13935o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final O.m1 f13936p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final O.V0 f13937q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final T0.I f13938r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final O.C1781w f13939s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public O.W0 f13940t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public O.d1 f13941u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public O.C1767o0 f13942v0;

    /* JADX INFO: renamed from: O.a1$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1", f = "Scrollable.kt", l = {395}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O.F.d f13944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O.C1738a1 f13945c;

        public a(O.F.d r1, O.C1738a1 r2, kotlin.coroutines.Continuation<? super O.C1738a1.a> r3) {
                r0 = this;
                r0.f13944b = r1
                r0.f13945c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                O.a1$a r2 = new O.a1$a
                O.F$d r0 = r1.f13944b
                O.a1 r1 = r1.f13945c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O.a1$a r0 = (O.C1738a1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f13943a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L37
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                O.F$d r7 = r6.f13944b
                boolean r1 = r7.f13744b
                if (r1 == 0) goto L21
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                goto L23
            L21:
                r1 = 1065353216(0x3f800000, float:1.0)
            L23:
                O.a1 r3 = r6.f13945c
                O.m1 r3 = r3.f13936p0
                long r4 = r7.f13743a
                long r4 = O1.s.f(r4, r1)
                r6.f13943a = r2
                r7 = 0
                java.lang.Object r6 = r3.b(r4, r7, r6)
                if (r6 != r0) goto L37
                return r0
            L37:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: O.a1$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1", f = "Scrollable.kt", l = {532}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O.C1738a1 f13947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f13948c;

        /* JADX INFO: renamed from: O.a1$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1", f = "Scrollable.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<O.B0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f13949a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f13950b;

            public a(long r1, kotlin.coroutines.Continuation<? super O.C1738a1.b.a> r3) {
                    r0 = this;
                    r0.f13950b = r1
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                    r3 = this;
                    O.a1$b$a r0 = new O.a1$b$a
                    long r1 = r3.f13950b
                    r0.<init>(r1, r5)
                    r0.f13949a = r4
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(O.B0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    O.B0 r1 = (O.B0) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    O.a1$b$a r0 = (O.C1738a1.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                    r2 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r3)
                    java.lang.Object r3 = r2.f13949a
                    O.B0 r3 = (O.B0) r3
                    long r0 = r2.f13950b
                    r3.a(r0)
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }
        }

        public b(O.C1738a1 r1, long r2, kotlin.coroutines.Continuation<? super O.C1738a1.b> r4) {
                r0 = this;
                r0.f13947b = r1
                r0.f13948c = r2
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                O.a1$b r4 = new O.a1$b
                O.a1 r0 = r3.f13947b
                long r1 = r3.f13948c
                r4.<init>(r0, r1, r5)
                return r4
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O.a1$b r0 = (O.C1738a1.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f13946a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L2f
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                O.a1 r8 = r7.f13947b
                O.m1 r8 = r8.f13936p0
                K.O0 r1 = K.O0.UserInput
                O.a1$b$a r3 = new O.a1$b$a
                long r4 = r7.f13948c
                r6 = 0
                r3.<init>(r4, r6)
                r7.f13946a = r2
                java.lang.Object r7 = r8.f(r1, r3, r7)
                if (r7 != r0) goto L2f
                return r0
            L2f:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public C1738a1(K.X0 r11, O.InterfaceC1749f0 r12, O.D0 r13, O.e1 r14, Q.k r15, X.C2689p r16, boolean r17, boolean r18) {
            r10 = this;
            r9 = r17
            Cc.a r0 = O.R0.f13846a
            r10.<init>(r0, r9, r15, r13)
            r10.f13931k0 = r11
            r10.f13932l0 = r12
            h1.b r6 = new h1.b
            r6.<init>()
            r10.f13933m0 = r6
            O.P0 r0 = new O.P0
            r0.<init>(r9)
            r10.r2(r0)
            r10.f13934n0 = r0
            O.C r0 = new O.C
            O.R0$c r1 = O.R0.f13849d
            H.d1 r3 = new H.d1
            r3.<init>(r1)
            I.z r1 = new I.z
            r1.<init>(r3)
            r0.<init>(r1)
            r10.f13935o0 = r0
            K.X0 r2 = r10.f13931k0
            O.f0 r1 = r10.f13932l0
            if (r1 != 0) goto L37
            r3 = r0
            goto L38
        L37:
            r3 = r1
        L38:
            O.m1 r0 = new O.m1
            F7.l r8 = new F7.l
            r1 = 1
            r8.<init>(r10, r1)
            r7 = r10
            r4 = r13
            r1 = r14
            r5 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r3 = r0
            r0 = r6
            r10.f13936p0 = r3
            O.V0 r8 = new O.V0
            r8.<init>(r3, r9)
            r10.f13937q0 = r8
            T0.J r1 = new T0.J
            r2 = 10
            r4 = 2
            r5 = 0
            r1.<init>(r4, r5, r2)
            r10.r2(r1)
            T0.I r1 = (T0.I) r1
            r10.f13938r0 = r1
            O.w r1 = new O.w
            F7.m r6 = new F7.m
            r2 = 1
            r6.<init>(r10, r2)
            r2 = r13
            r5 = r16
            r4 = r18
            r1.<init>(r2, r3, r4, r5, r6)
            r10.r2(r1)
            r10.f13939s0 = r1
            h1.g r2 = new h1.g
            r2.<init>(r8, r0)
            r10.r2(r2)
            Y.i r0 = new Y.i
            r0.<init>()
            r0.f26528L = r1
            r10.r2(r0)
            return
    }

    @Override // O.T
    public final void D2(long r1) {
            r0 = this;
            return
    }

    @Override // O.T
    public final void E2(O.F.d r4) {
            r3 = this;
            h1.b r0 = r3.f13933m0
            Nj.G r0 = r0.c()
            O.a1$a r1 = new O.a1$a
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r5) {
            r4 = this;
            boolean r0 = r4.f13857U
            r1 = 0
            if (r0 == 0) goto L1b
            O.W0 r0 = r4.f13940t0
            if (r0 == 0) goto Ld
            O.d1 r0 = r4.f13941u0
            if (r0 != 0) goto L1b
        Ld:
            O.W0 r0 = new O.W0
            r0.<init>(r4)
            r4.f13940t0 = r0
            O.d1 r0 = new O.d1
            r0.<init>(r4, r1)
            r4.f13941u0 = r0
        L1b:
            O.W0 r0 = r4.f13940t0
            if (r0 == 0) goto L2b
            vi.l<java.lang.Object>[] r2 = p447w1.H.f80111a
            w1.K<w1.a<oi.p<java.lang.Float, java.lang.Float, java.lang.Boolean>>> r2 = p447w1.C6561p.f80156d
            w1.a r3 = new w1.a
            r3.<init>(r1, r0)
            r5.d(r2, r3)
        L2b:
            O.d1 r4 = r4.f13941u0
            if (r4 == 0) goto L36
            vi.l<java.lang.Object>[] r0 = p447w1.H.f80111a
            w1.K<oi.p<U0.c, kotlin.coroutines.Continuation<? super U0.c>, java.lang.Object>> r0 = p447w1.C6561p.f80157e
            r5.d(r0, r4)
        L36:
            return
    }

    @Override // O.T
    public final boolean J2() {
            r1 = this;
            O.m1 r1 = r1.f13936p0
            O.e1 r0 = r1.f14090a
            boolean r0 = r0.b()
            if (r0 != 0) goto L19
            K.X0 r1 = r1.f14091b
            r0 = 0
            if (r1 == 0) goto L14
            boolean r1 = r1.i()
            goto L15
        L14:
            r1 = r0
        L15:
            if (r1 == 0) goto L18
            goto L19
        L18:
            return r0
        L19:
            r1 = 1
            return r1
    }

    public final void M2(K.X0 r11, O.InterfaceC1749f0 r12, O.D0 r13, O.e1 r14, Q.k r15, X.C2689p r16, boolean r17, boolean r18) {
            r10 = this;
            r2 = r17
            r3 = r18
            boolean r4 = r10.f13857U
            r5 = 1
            r6 = 0
            if (r4 == r2) goto L14
            O.V0 r4 = r10.f13937q0
            r4.f13902b = r2
            O.P0 r4 = r10.f13934n0
            r4.f13833M = r2
            r7 = r5
            goto L15
        L14:
            r7 = r6
        L15:
            if (r12 != 0) goto L1a
            O.C r4 = r10.f13935o0
            goto L1b
        L1a:
            r4 = r12
        L1b:
            O.m1 r8 = r10.f13936p0
            O.e1 r9 = r8.f14090a
            boolean r9 = kotlin.jvm.internal.l.c(r9, r14)
            if (r9 != 0) goto L28
            r8.f14090a = r14
            r6 = r5
        L28:
            r8.f14091b = r11
            O.D0 r1 = r8.f14093d
            if (r1 == r13) goto L31
            r8.f14093d = r13
            r6 = r5
        L31:
            boolean r1 = r8.f14094e
            if (r1 == r3) goto L38
            r8.f14094e = r3
            goto L39
        L38:
            r5 = r6
        L39:
            r8.f14092c = r4
            h1.b r1 = r10.f13933m0
            r8.f14095f = r1
            O.w r1 = r10.f13939s0
            r1.f14276L = r13
            r1.f14278Q = r3
            r0 = r16
            r1.f14279T = r0
            r10.f13931k0 = r11
            r10.f13932l0 = r12
            Cc.a r1 = O.R0.f13846a
            O.D0 r11 = r8.f14093d
            O.D0 r12 = O.D0.Vertical
            if (r11 != r12) goto L59
        L55:
            r0 = r10
            r4 = r12
            r3 = r15
            goto L5c
        L59:
            O.D0 r12 = O.D0.Horizontal
            goto L55
        L5c:
            r0.L2(r1, r2, r3, r4, r5)
            if (r7 == 0) goto L6d
            r11 = 0
            r10.f13940t0 = r11
            r10.f13941u0 = r11
            o1.E r10 = p291o1.C5571k.g(r10)
            r10.Q()
        L6d:
            return
    }

    @Override // p133g1.f
    public final boolean O0(android.view.KeyEvent r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p133g1.f
    public final boolean g1(android.view.KeyEvent r12) {
            r11 = this;
            boolean r0 = r11.f13857U
            r1 = 0
            if (r0 == 0) goto L9f
            long r2 = p133g1.c.i(r12)
            long r4 = p133g1.a.f58458D
            boolean r0 = p133g1.a.a(r2, r4)
            if (r0 != 0) goto L21
            int r0 = r12.getKeyCode()
            long r2 = E1.M.b(r0)
            long r4 = p133g1.a.f58457C
            boolean r0 = p133g1.a.a(r2, r4)
            if (r0 == 0) goto L9f
        L21:
            int r0 = p133g1.c.j(r12)
            r2 = 2
            if (r0 != r2) goto L9f
            boolean r0 = r12.isCtrlPressed()
            if (r0 != 0) goto L9f
            O.m1 r0 = r11.f13936p0
            O.D0 r0 = r0.f14093d
            O.D0 r2 = O.D0.Vertical
            r3 = 1
            if (r0 != r2) goto L38
            r1 = r3
        L38:
            r0 = 0
            O.w r2 = r11.f13939s0
            r4 = 32
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r1 == 0) goto L6b
            long r1 = r2.f14283X
            long r1 = r1 & r5
            int r1 = (int) r1
            int r12 = r12.getKeyCode()
            long r7 = E1.M.b(r12)
            long r9 = p133g1.a.f58457C
            boolean r12 = p133g1.a.a(r7, r9)
            if (r12 == 0) goto L5a
            float r12 = (float) r1
            goto L5c
        L5a:
            float r12 = (float) r1
            float r12 = -r12
        L5c:
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r7 = (long) r12
            long r0 = r0 << r4
        L67:
            long r4 = r7 & r5
            long r0 = r0 | r4
            goto L90
        L6b:
            long r1 = r2.f14283X
            long r1 = r1 >> r4
            int r1 = (int) r1
            int r12 = r12.getKeyCode()
            long r7 = E1.M.b(r12)
            long r9 = p133g1.a.f58457C
            boolean r12 = p133g1.a.a(r7, r9)
            if (r12 == 0) goto L81
            float r12 = (float) r1
            goto L83
        L81:
            float r12 = (float) r1
            float r12 = -r12
        L83:
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r1 = (long) r12
            int r12 = java.lang.Float.floatToRawIntBits(r0)
            long r7 = (long) r12
            long r0 = r1 << r4
            goto L67
        L90:
            Nj.G r12 = r11.f2()
            O.a1$b r2 = new O.a1$b
            r4 = 0
            r2.<init>(r11, r0, r4)
            r11 = 3
            Nj.C1699g.c(r12, r4, r4, r2, r11)
            return r3
        L9f:
            return r1
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // O0.i.c
    public final void j2() {
            r3 = this;
            boolean r0 = r3.f14366H
            if (r0 != 0) goto L5
            goto L1c
        L5:
            o1.E r0 = p291o1.C5571k.g(r3)
            O1.c r0 = r0.f66481b0
            O.C r1 = r3.f13935o0
            r1.getClass()
            H.d1 r2 = new H.d1
            r2.<init>(r0)
            I.z r0 = new I.z
            r0.<init>(r2)
            r1.f13712a = r0
        L1c:
            O.o0 r0 = r3.f13942v0
            if (r0 == 0) goto L28
            o1.E r3 = p291o1.C5571k.g(r3)
            O1.c r3 = r3.f66481b0
            r0.f14148d = r3
        L28:
            return
    }

    @Override // p291o1.InterfaceC5569j, p291o1.D0
    public final void p() {
            r3 = this;
            r3.m1()
            boolean r0 = r3.f14366H
            if (r0 != 0) goto L8
            goto L1f
        L8:
            o1.E r0 = p291o1.C5571k.g(r3)
            O1.c r0 = r0.f66481b0
            O.C r1 = r3.f13935o0
            r1.getClass()
            H.d1 r2 = new H.d1
            r2.<init>(r0)
            I.z r0 = new I.z
            r0.<init>(r2)
            r1.f13712a = r0
        L1f:
            O.o0 r0 = r3.f13942v0
            if (r0 == 0) goto L2b
            o1.E r3 = p291o1.C5571k.g(r3)
            O1.c r3 = r3.f66481b0
            r0.f14148d = r3
        L2b:
            return
    }

    @Override // O.T, p291o1.D0
    public final void p0(p173i1.C5058o r16, p173i1.EnumC5059p r17, long r18) {
            r15 = this;
            r7 = r16
            r8 = r17
            r9 = r18
            java.lang.Object r0 = r7.f59518a
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r11 = 0
            r3 = r11
        L11:
            if (r3 >= r1) goto L35
            java.lang.Object r4 = r0.get(r3)
            i1.x r4 = (p173i1.x) r4
            oi.l<? super i1.I, java.lang.Boolean> r5 = r15.f13856T
            int r4 = r4.f59539i
            i1.I r6 = new i1.I
            r6.<init>(r4)
            java.lang.Object r4 = r5.invoke(r6)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L32
            super.p0(r16, r17, r18)
            goto L35
        L32:
            int r3 = r3 + 1
            goto L11
        L35:
            boolean r0 = r15.f13857U
            if (r0 == 0) goto Lf5
            i1.p r0 = p173i1.EnumC5059p.Initial
            r12 = 6
            if (r8 != r0) goto L8d
            int r0 = r7.f59523f
            if (r0 != r12) goto L8d
            O.o0 r0 = r15.f13942v0
            if (r0 != 0) goto L74
            O.o0 r13 = new O.o0
            O.q r14 = new O.q
            android.view.View r0 = p291o1.C5573l.a(r15)
            android.content.Context r0 = r0.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            r14.<init>(r0)
            O.Z0 r0 = new O.Z0
            java.lang.Class<O.a1> r3 = O.C1738a1.class
            java.lang.String r4 = "onWheelScrollStopped"
            r1 = 2
            java.lang.String r5 = "onWheelScrollStopped-TH1AsA0(J)V"
            r6 = 4
            r2 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            o1.E r1 = p291o1.C5571k.g(r15)
            O1.c r1 = r1.f66481b0
            O.m1 r3 = r15.f13936p0
            r13.<init>(r3, r14, r0, r1)
            r15.f13942v0 = r13
        L74:
            O.o0 r0 = r15.f13942v0
            if (r0 == 0) goto L8d
            Nj.G r1 = r15.f2()
            Nj.J0 r3 = r0.f14151g
            if (r3 != 0) goto L8d
            O.w0 r3 = new O.w0
            r4 = 0
            r3.<init>(r0, r4)
            r5 = 3
            Nj.J0 r1 = Nj.C1699g.c(r1, r4, r4, r3, r5)
            r0.f14151g = r1
        L8d:
            O.o0 r0 = r15.f13942v0
            if (r0 == 0) goto Lf5
            int r1 = r7.f59523f
            if (r1 != r12) goto Lf5
            java.lang.Object r1 = r7.f59518a
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = r11
        L9f:
            if (r3 >= r2) goto Lb1
            java.lang.Object r4 = r1.get(r3)
            i1.x r4 = (p173i1.x) r4
            boolean r4 = r4.b()
            if (r4 == 0) goto Lae
            goto Lf5
        Lae:
            int r3 = r3 + 1
            goto L9f
        Lb1:
            i1.p r2 = p173i1.EnumC5059p.Initial
            if (r8 != r2) goto Ld2
            boolean r2 = r0.f14150f
            if (r2 == 0) goto Ld2
            r0.d(r7, r9)
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = r11
        Lc4:
            if (r3 >= r2) goto Ld2
            java.lang.Object r4 = r1.get(r3)
            i1.x r4 = (p173i1.x) r4
            r4.a()
            int r3 = r3 + 1
            goto Lc4
        Ld2:
            i1.p r2 = p173i1.EnumC5059p.Main
            if (r8 != r2) goto Lf5
            boolean r2 = r0.f14150f
            if (r2 != 0) goto Lf5
            boolean r0 = r0.d(r7, r9)
            if (r0 == 0) goto Lf5
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
        Le7:
            if (r11 >= r0) goto Lf5
            java.lang.Object r2 = r1.get(r11)
            i1.x r2 = (p173i1.x) r2
            r2.a()
            int r11 = r11 + 1
            goto Le7
        Lf5:
            return
    }

    @Override // O.T
    public final java.lang.Object y2(O.T.b.a r4, O.T.b r5) {
            r3 = this;
            K.O0 r0 = K.O0.UserInput
            O.Y0 r1 = new O.Y0
            O.m1 r3 = r3.f13936p0
            r2 = 0
            r1.<init>(r4, r3, r2)
            java.lang.Object r3 = r3.f(r0, r1, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
