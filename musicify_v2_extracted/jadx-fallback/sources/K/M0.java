package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 extends O0.i.c implements p291o1.InterfaceC5584t, p291o1.r, p291o1.G0, p291o1.InterfaceC5572k0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p308oi.l<? super O1.c, U0.c> f9486L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p308oi.l<? super O1.h, kotlin.Unit> f9487M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f9488Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f9489T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f9490U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f9491V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f9492W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f9493X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public K.c1 f9494Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public android.view.View f9495Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public O1.c f9496a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public K.b1 f9497b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p506z0.C0 f9498c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public p506z0.M f9499d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f9500e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public O1.l f9501f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Pj.c f9502g0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.MagnifierNode$onAttach$1", f = "Magnifier.android.kt", l = {382, 386}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K.M0 f9504b;

        public a(K.M0 r1, kotlin.coroutines.Continuation<? super K.M0.a> r2) {
                r0 = this;
                r0.f9504b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                K.M0$a r1 = new K.M0$a
                K.M0 r0 = r0.f9504b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.M0$a r0 = (K.M0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f9503a
                r2 = 2
                r3 = 1
                K.M0 r4 = r5.f9504b
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r6)
                goto L41
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2e
            L1e:
                p020ai.r.b(r6)
            L21:
                Pj.c r6 = r4.f9502g0
                if (r6 == 0) goto L2e
                r5.f9503a = r3
                java.lang.Object r6 = r6.F(r5)
                if (r6 != r0) goto L2e
                goto L40
            L2e:
                K.b1 r6 = r4.f9497b0
                if (r6 == 0) goto L21
                Cc.a r6 = new Cc.a
                r1 = 1
                r6.<init>(r1)
                r5.f9503a = r2
                java.lang.Object r6 = p506z0.C6987m0.b(r6, r5)
                if (r6 != r0) goto L41
            L40:
                return r0
            L41:
                K.b1 r6 = r4.f9497b0
                if (r6 == 0) goto L21
                r6.c()
                goto L21
        }
    }

    public M0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public M0(p308oi.l r1, p308oi.l r2, float r3, boolean r4, long r5, float r7, float r8, boolean r9, K.c1 r10) {
            r0 = this;
            r0.<init>()
            r0.f9486L = r1
            r0.f9487M = r2
            r0.f9488Q = r3
            r0.f9489T = r4
            r0.f9490U = r5
            r0.f9491V = r7
            r0.f9492W = r8
            r0.f9493X = r9
            r0.f9494Y = r10
            z0.v0 r1 = p506z0.C7004v0.f86196a
            z0.C0 r2 = new z0.C0
            r3 = 0
            r2.<init>(r3, r1)
            r0.f9498c0 = r2
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r0.f9500e0 = r1
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r4) {
            r3 = this;
            w1.K<oi.a<U0.c>> r0 = K.N0.f9509a
            K.L0 r1 = new K.L0
            r2 = 0
            r1.<init>(r3, r2)
            r4.d(r0, r1)
            return
    }

    @Override // p291o1.r
    public final void i(p291o1.H r1) {
            r0 = this;
            r1.Z1()
            Pj.c r0 = r0.f9502g0
            if (r0 == 0) goto Lc
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r0.e(r1)
        Lc:
            return
    }

    @Override // O0.i.c
    public final void j2() {
            r4 = this;
            r4.u0()
            r0 = 0
            r1 = 0
            r2 = 7
            Pj.c r0 = Pj.k.a(r0, r2, r1)
            r4.f9502g0 = r0
            Nj.G r0 = r4.f2()
            Nj.I r2 = Nj.I.UNDISPATCHED
            K.M0$a r3 = new K.M0$a
            r3.<init>(r4, r1)
            r4 = 1
            Nj.C1699g.c(r0, r1, r2, r3, r4)
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r1 = this;
            K.b1 r0 = r1.f9497b0
            if (r0 == 0) goto L7
            r0.dismiss()
        L7:
            r0 = 0
            r1.f9497b0 = r0
            return
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(p291o1.AbstractC5558d0 r1) {
            r0 = this;
            z0.C0 r0 = r0.f9498c0
            r0.setValue(r1)
            return
    }

    public final long r2() {
            r2 = this;
            z0.M r0 = r2.f9499d0
            if (r0 != 0) goto L10
            F7.j r0 = new F7.j
            r1 = 1
            r0.<init>(r2, r1)
            z0.M r0 = C4.f.f(r0)
            r2.f9499d0 = r0
        L10:
            z0.M r2 = r2.f9499d0
            if (r2 == 0) goto L1d
            java.lang.Object r2 = r2.getValue()
            U0.c r2 = (U0.c) r2
            long r0 = r2.f21743a
            return r0
        L1d:
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            return r0
    }

    public final void s2() {
            r11 = this;
            K.b1 r0 = r11.f9497b0
            if (r0 == 0) goto L7
            r0.dismiss()
        L7:
            android.view.View r0 = r11.f9495Z
            if (r0 != 0) goto Lf
            android.view.View r0 = p291o1.C5573l.a(r11)
        Lf:
            r2 = r0
            r11.f9495Z = r2
            O1.c r0 = r11.f9496a0
            if (r0 != 0) goto L1c
            o1.E r0 = p291o1.C5571k.g(r11)
            O1.c r0 = r0.f66481b0
        L1c:
            r9 = r0
            r11.f9496a0 = r9
            K.c1 r1 = r11.f9494Y
            boolean r3 = r11.f9489T
            long r4 = r11.f9490U
            float r6 = r11.f9491V
            float r7 = r11.f9492W
            boolean r8 = r11.f9493X
            float r10 = r11.f9488Q
            K.b1 r0 = r1.a(r2, r3, r4, r6, r7, r8, r9, r10)
            r11.f9497b0 = r0
            r11.u2()
            return
    }

    public final void t2() {
            r12 = this;
            O1.c r0 = r12.f9496a0
            if (r0 != 0) goto Lc
            o1.E r0 = p291o1.C5571k.g(r12)
            O1.c r0 = r0.f66481b0
            r12.f9496a0 = r0
        Lc:
            oi.l<? super O1.c, U0.c> r1 = r12.f9486L
            java.lang.Object r0 = r1.invoke(r0)
            U0.c r0 = (U0.c) r0
            long r0 = r0.f21743a
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r4 = r0 & r2
            r9 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 == 0) goto L4f
            long r4 = r12.r2()
            long r2 = r2 & r4
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 == 0) goto L4f
            long r2 = r12.r2()
            long r0 = U0.c.f(r2, r0)
            r12.f9500e0 = r0
            K.b1 r0 = r12.f9497b0
            if (r0 != 0) goto L40
            r12.s2()
        L40:
            K.b1 r6 = r12.f9497b0
            if (r6 == 0) goto L4b
            long r7 = r12.f9500e0
            float r11 = r12.f9488Q
            r6.b(r7, r9, r11)
        L4b:
            r12.u2()
            return
        L4f:
            r12.f9500e0 = r9
            K.b1 r12 = r12.f9497b0
            if (r12 == 0) goto L58
            r12.dismiss()
        L58:
            return
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
            r2 = this;
            K.K0 r0 = new K.K0
            r1 = 0
            r0.<init>(r2, r1)
            p291o1.C5574l0.a(r2, r0)
            return
    }

    public final void u2() {
            r5 = this;
            K.b1 r0 = r5.f9497b0
            if (r0 != 0) goto L5
            goto L39
        L5:
            O1.c r1 = r5.f9496a0
            if (r1 != 0) goto La
            goto L39
        La:
            long r2 = r0.a()
            O1.l r4 = r5.f9501f0
            boolean r2 = O1.l.a(r2, r4)
            if (r2 != 0) goto L39
            oi.l<? super O1.h, kotlin.Unit> r2 = r5.f9487M
            if (r2 == 0) goto L2e
            long r3 = r0.a()
            long r3 = O1.m.c(r3)
            long r3 = r1.C(r3)
            O1.h r1 = new O1.h
            r1.<init>(r3)
            r2.invoke(r1)
        L2e:
            long r0 = r0.a()
            O1.l r2 = new O1.l
            r2.<init>(r0)
            r5.f9501f0 = r2
        L39:
            return
    }
}
