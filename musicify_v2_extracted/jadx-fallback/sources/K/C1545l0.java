package K;

/* JADX INFO: renamed from: K.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1545l0 extends p291o1.AbstractC5575m implements p291o1.G0, p291o1.InterfaceC5584t, p291o1.InterfaceC5565h, p291o1.InterfaceC5572k0, p291o1.L0 {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final K.C1545l0.a f9729Y = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Q.k f9730Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p308oi.l<java.lang.Boolean, kotlin.Unit> f9731T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Q.d f9732U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p252m1.InterfaceC5477w0.a f9733V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public p291o1.AbstractC5558d0 f9734W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final T0.I f9735X;

    /* JADX INFO: renamed from: K.l0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: K.l0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.a<java.lang.Boolean> {
        @Override // p308oi.a
        public final java.lang.Boolean invoke() {
                r1 = this;
                java.lang.Object r1 = r1.receiver
                K.l0 r1 = (K.C1545l0) r1
                r0 = 7
                T0.I r1 = r1.f9735X
                boolean r1 = r1.v(r0)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: K.l0$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.FocusableNode$emitWithFallback$1", f = "Focusable.kt", l = {322}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f9737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.j f9738c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Nj.InterfaceC1688a0 f9739d;

        public c(Q.k r1, Q.j r2, Nj.InterfaceC1688a0 r3, kotlin.coroutines.Continuation<? super K.C1545l0.c> r4) {
                r0 = this;
                r0.f9737b = r1
                r0.f9738c = r2
                r0.f9739d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                K.l0$c r3 = new K.l0$c
                Q.j r0 = r2.f9738c
                Nj.a0 r1 = r2.f9739d
                Q.k r2 = r2.f9737b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.l0$c r0 = (K.C1545l0.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f9736a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f9736a = r2
                Q.j r4 = r3.f9738c
                Q.k r1 = r3.f9737b
                java.lang.Object r4 = r1.b(r4, r3)
                if (r4 != r0) goto L25
                return r0
            L25:
                Nj.a0 r3 = r3.f9739d
                if (r3 == 0) goto L2c
                r3.dispose()
            L2c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: K.l0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.p<T0.G, T0.G, kotlin.Unit> {
        @Override // p308oi.p
        public final kotlin.Unit invoke(T0.G r4, T0.G r5) {
                r3 = this;
                T0.G r4 = (T0.G) r4
                T0.G r5 = (T0.G) r5
                java.lang.Object r3 = r3.receiver
                K.l0 r3 = (K.C1545l0) r3
                boolean r0 = r3.f14366H
                if (r0 != 0) goto Le
                goto La8
            Le:
                boolean r5 = r5.a()
                boolean r4 = r4.a()
                if (r5 != r4) goto L1a
                goto La8
            L1a:
                oi.l<java.lang.Boolean, kotlin.Unit> r4 = r3.f9731T
                if (r4 == 0) goto L25
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                r4.invoke(r0)
            L25:
                r4 = 0
                if (r5 == 0) goto L65
                Nj.G r0 = r3.f2()
                K.m0 r1 = new K.m0
                r1.<init>(r3, r4)
                r2 = 3
                Nj.C1699g.c(r0, r4, r4, r1, r2)
                kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
                r0.<init>()
                K.k0 r1 = new K.k0
                r2 = 0
                r1.<init>(r0, r2, r3)
                p291o1.C5574l0.a(r3, r1)
                T r0 = r0.f62969a
                m1.w0 r0 = (p252m1.InterfaceC5477w0) r0
                if (r0 == 0) goto L4e
                W.b0 r0 = r0.a()
                goto L4f
            L4e:
                r0 = r4
            L4f:
                r3.f9733V = r0
                o1.d0 r0 = r3.f9734W
                if (r0 == 0) goto L74
                O0.i$c r0 = r0.n1()
                boolean r0 = r0.f14366H
                if (r0 == 0) goto L74
                K.n0 r0 = r3.v2()
                if (r0 != 0) goto L64
                goto L74
            L64:
                throw r4
            L65:
                m1.w0$a r0 = r3.f9733V
                if (r0 == 0) goto L6c
                r0.release()
            L6c:
                r3.f9733V = r4
                K.n0 r0 = r3.v2()
                if (r0 != 0) goto Lab
            L74:
                o1.E r0 = p291o1.C5571k.g(r3)
                r0.Q()
                Q.k r0 = r3.f9730Q
                if (r0 == 0) goto La8
                if (r5 == 0) goto L9a
                Q.d r5 = r3.f9732U
                if (r5 == 0) goto L8f
                Q.e r1 = new Q.e
                r1.<init>(r5)
                r3.u2(r0, r1)
                r3.f9732U = r4
            L8f:
                Q.d r4 = new Q.d
                r4.<init>()
                r3.u2(r0, r4)
                r3.f9732U = r4
                goto La8
            L9a:
                Q.d r5 = r3.f9732U
                if (r5 == 0) goto La8
                Q.e r1 = new Q.e
                r1.<init>(r5)
                r3.u2(r0, r1)
                r3.f9732U = r4
            La8:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            Lab:
                throw r4
        }
    }

    static {
            K.l0$a r0 = new K.l0$a
            r0.<init>()
            K.C1545l0.f9729Y = r0
            return
    }

    public C1545l0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C1545l0(Q.k r8, int r9, p308oi.l r10) {
            r7 = this;
            r7.<init>()
            r7.f9730Q = r8
            r7.f9731T = r10
            K.l0$d r0 = new K.l0$d
            java.lang.String r5 = "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V"
            r6 = 0
            r1 = 2
            java.lang.Class<K.l0> r3 = K.C1545l0.class
            java.lang.String r4 = "onFocusStateChange"
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            T0.J r7 = new T0.J
            r8 = 10
            r7.<init>(r9, r0, r8)
            r2.r2(r7)
            r2.f9735X = r7
            return
    }

    public /* synthetic */ C1545l0(Q.k r1, Ck.j0 r2, int r3) {
            r0 = this;
            r3 = r3 & 4
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 1
            r0.<init>(r1, r3, r2)
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r10) {
            r9 = this;
            T0.I r0 = r9.f9735X
            T0.G r0 = r0.H()
            T0.H r0 = (T0.H) r0
            boolean r0 = r0.a()
            vi.l<java.lang.Object>[] r1 = p447w1.H.f80111a
            w1.K<java.lang.Boolean> r1 = p447w1.D.f80076k
            vi.l<java.lang.Object>[] r2 = p447w1.H.f80111a
            r3 = 4
            r2 = r2[r3]
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r10.d(r1, r0)
            K.l0$b r2 = new K.l0$b
            java.lang.String r7 = "requestFocus()Z"
            r8 = 0
            r3 = 0
            java.lang.Class<K.l0> r5 = K.C1545l0.class
            java.lang.String r6 = "requestFocus"
            r4 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r9 = p447w1.C6561p.w
            w1.a r0 = new w1.a
            r1 = 0
            r0.<init>(r1, r2)
            r10.d(r9, r0)
            return
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // O0.i.c
    public final void l2() {
            r1 = this;
            m1.w0$a r0 = r1.f9733V
            if (r0 == 0) goto L7
            r0.release()
        L7:
            r0 = 0
            r1.f9733V = r0
            return
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(p291o1.AbstractC5558d0 r2) {
            r1 = this;
            r1.f9734W = r2
            T0.I r0 = r1.f9735X
            T0.G r0 = r0.H()
            T0.H r0 = (T0.H) r0
            boolean r0 = r0.a()
            if (r0 != 0) goto L11
            goto L34
        L11:
            O0.i$c r2 = r2.n1()
            boolean r2 = r2.f14366H
            r0 = 0
            if (r2 == 0) goto L2e
            o1.d0 r2 = r1.f9734W
            if (r2 == 0) goto L34
            O0.i$c r2 = r2.n1()
            boolean r2 = r2.f14366H
            if (r2 == 0) goto L34
            K.n0 r1 = r1.v2()
            if (r1 != 0) goto L2d
            goto L34
        L2d:
            throw r0
        L2e:
            K.n0 r1 = r1.v2()
            if (r1 != 0) goto L35
        L34:
            return
        L35:
            throw r0
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
            r3 = this;
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            K.k0 r1 = new K.k0
            r2 = 0
            r1.<init>(r0, r2, r3)
            p291o1.C5574l0.a(r3, r1)
            T r0 = r0.f62969a
            m1.w0 r0 = (p252m1.InterfaceC5477w0) r0
            T0.I r1 = r3.f9735X
            T0.G r1 = r1.H()
            T0.H r1 = (T0.H) r1
            boolean r1 = r1.a()
            if (r1 == 0) goto L31
            m1.w0$a r1 = r3.f9733V
            if (r1 == 0) goto L27
            r1.release()
        L27:
            if (r0 == 0) goto L2e
            W.b0 r0 = r0.a()
            goto L2f
        L2e:
            r0 = 0
        L2f:
            r3.f9733V = r0
        L31:
            return
    }

    public final void u2(Q.k r5, Q.j r6) {
            r4 = this;
            boolean r0 = r4.f14366H
            if (r0 == 0) goto L31
            Nj.G r0 = r4.f2()
            Uj.d r0 = (Uj.C2505d) r0
            Nj.r0$a r1 = Nj.InterfaceC1721r0.a.f13653a
            ei.e r0 = r0.f22923a
            ei.e$a r0 = r0.get(r1)
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            r1 = 0
            if (r0 == 0) goto L22
            K.j0 r2 = new K.j0
            r3 = 0
            r2.<init>(r5, r3, r6)
            Nj.a0 r0 = r0.G(r2)
            goto L23
        L22:
            r0 = r1
        L23:
            Nj.G r4 = r4.f2()
            K.l0$c r2 = new K.l0$c
            r2.<init>(r5, r6, r0, r1)
            r5 = 3
            Nj.C1699g.c(r4, r1, r1, r2, r5)
            return
        L31:
            r5.a(r6)
            return
    }

    public final K.C1549n0 v2() {
            r1 = this;
            boolean r0 = r1.f14366H
            if (r0 == 0) goto L11
            K.n0$a r0 = K.C1549n0.f9747L
            o1.L0 r1 = R6.b.h(r1, r0)
            boolean r0 = r1 instanceof K.C1549n0
            if (r0 == 0) goto L11
            K.n0 r1 = (K.C1549n0) r1
            return r1
        L11:
            r1 = 0
            return r1
    }

    public final void w2(Q.k r4) {
            r3 = this;
            Q.k r0 = r3.f9730Q
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            if (r0 != 0) goto L1d
            Q.k r0 = r3.f9730Q
            if (r0 == 0) goto L18
            Q.d r1 = r3.f9732U
            if (r1 == 0) goto L18
            Q.e r2 = new Q.e
            r2.<init>(r1)
            r0.a(r2)
        L18:
            r0 = 0
            r3.f9732U = r0
            r3.f9730Q = r4
        L1d:
            return
    }

    @Override // p291o1.L0
    public final java.lang.Object x() {
            r0 = this;
            K.l0$a r0 = K.C1545l0.f9729Y
            return r0
    }
}
