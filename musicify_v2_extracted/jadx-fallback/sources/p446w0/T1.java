package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T1 extends p291o1.AbstractC5575m implements p291o1.InterfaceC5565h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f78587Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f78588T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Q.k f78589U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f78590V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f78591W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f78592X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Nj.J0 f78593Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public p446w0.C6510u5 f78594Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public I.C1231c<V0.C2558y, I.r> f78595a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public V0.f0 f78596b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final I.C1231c<O1.f, I.C1255o> f78597c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final S0.c f78598d0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$1", f = "TextField.kt", l = {1599}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.T1 f78600b;

        public a(p446w0.T1 r1, kotlin.coroutines.Continuation<? super w0.T1.a> r2) {
                r0 = this;
                r0.f78600b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                w0.T1$a r1 = new w0.T1$a
                w0.T1 r0 = r0.f78600b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w0.T1$a r0 = (w0.T1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f78599a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L6e
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                w0.T1 r10 = r9.f78600b
                I.c<V0.y, I.r> r3 = r10.f78595a0
                if (r3 == 0) goto L70
                w0.u5 r1 = r10.f78594Z
                if (r1 != 0) goto L38
                w0.B5 r1 = p446w0.B5.f78004a
                z0.E1 r1 = p446w0.C6478q0.f79637a
                java.lang.Object r1 = p291o1.C5567i.a(r10, r1)
                w0.o0 r1 = (p446w0.C6464o0) r1
                z0.T r4 = p311p0.B0.f67495a
                java.lang.Object r4 = p291o1.C5567i.a(r10, r4)
                p0.A0 r4 = (p311p0.A0) r4
                w0.u5 r1 = p446w0.B5.f(r1, r4)
            L38:
                boolean r4 = r10.f78587Q
                boolean r5 = r10.f78588T
                boolean r6 = r10.f78592X
                long r4 = r1.c(r4, r5, r6)
                r5 = r4
                V0.y r4 = new V0.y
                r4.<init>(r5)
                boolean r1 = r10.f78587Q
                if (r1 == 0) goto L5c
                z0.E1 r1 = p446w0.Z1.f78833a
                java.lang.Object r10 = p291o1.C5567i.a(r10, r1)
                w0.T2 r10 = (p446w0.T2) r10
                y0.A r1 = p486y0.A.FastEffects
                I.E r10 = p446w0.U2.a(r10, r1)
            L5a:
                r5 = r10
                goto L61
            L5c:
                I.j0 r10 = I.C1251m.d()
                goto L5a
            L61:
                r9.f78599a = r2
                r6 = 0
                r8 = 12
                r7 = r9
                java.lang.Object r10 = I.C1231c.c(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L6e
                return r0
            L6e:
                I.j r10 = (I.C1245j) r10
            L70:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$2", f = "TextField.kt", l = {1611}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.T1 f78602b;

        public b(p446w0.T1 r1, kotlin.coroutines.Continuation<? super w0.T1.b> r2) {
                r0 = this;
                r0.f78602b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                w0.T1$b r1 = new w0.T1$b
                w0.T1 r0 = r0.f78602b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w0.T1$b r0 = (w0.T1.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f78601a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L54
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                w0.T1 r10 = r9.f78602b
                I.c<O1.f, I.o> r3 = r10.f78597c0
                boolean r1 = r10.f78592X
                if (r1 == 0) goto L27
                boolean r1 = r10.f78587Q
                if (r1 == 0) goto L27
                float r1 = r10.f78590V
                goto L29
            L27:
                float r1 = r10.f78591W
            L29:
                O1.f r4 = new O1.f
                r4.<init>(r1)
                boolean r1 = r10.f78587Q
                if (r1 == 0) goto L42
                z0.E1 r1 = p446w0.Z1.f78833a
                java.lang.Object r10 = p291o1.C5567i.a(r10, r1)
                w0.T2 r10 = (p446w0.T2) r10
                y0.A r1 = p486y0.A.FastSpatial
                I.E r10 = p446w0.U2.a(r10, r1)
            L40:
                r5 = r10
                goto L47
            L42:
                I.j0 r10 = I.C1251m.d()
                goto L40
            L47:
                r9.f78601a = r2
                r6 = 0
                r8 = 12
                r7 = r9
                java.lang.Object r9 = I.C1231c.c(r3, r4, r5, r6, r7, r8)
                if (r9 != r0) goto L54
                return r0
            L54:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.IndicatorLineNode$onAttach$1", f = "TextField.kt", l = {1569}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.T1 f78604b;

        public c(p446w0.T1 r1, kotlin.coroutines.Continuation<? super w0.T1.c> r2) {
                r0 = this;
                r0.f78604b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                w0.T1$c r1 = new w0.T1$c
                w0.T1 r0 = r0.f78604b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w0.T1$c r0 = (w0.T1.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f78603a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f78603a = r2
                w0.T1 r4 = r3.f78604b
                java.lang.Object r3 = p446w0.T1.u2(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public T1(boolean r1, boolean r2, Q.k r3, p446w0.C6510u5 r4, V0.f0 r5, float r6, float r7) {
            r0 = this;
            r0.<init>()
            r0.f78587Q = r1
            r0.f78588T = r2
            r0.f78589U = r3
            r0.f78590V = r6
            r0.f78591W = r7
            r0.f78594Z = r4
            r0.f78596b0 = r5
            I.c r2 = new I.c
            boolean r3 = r0.f78592X
            if (r3 == 0) goto L1a
            if (r1 == 0) goto L1a
            goto L1b
        L1a:
            r6 = r7
        L1b:
            O1.f r1 = new O1.f
            r1.<init>(r6)
            I.T0 r3 = I.i1.f6770c
            r4 = 0
            r5 = 12
            r2.<init>(r1, r3, r4, r5)
            r0.f78597c0 = r2
            com.apple.android.music.collection.mediaapi.fragment.m0 r1 = new com.apple.android.music.collection.mediaapi.fragment.m0
            r2 = 9
            r1.<init>(r0, r2)
            S0.d r2 = new S0.d
            S0.f r3 = new S0.f
            r3.<init>()
            r2.<init>(r3, r1)
            r0.r2(r2)
            r0.f78598d0 = r2
            return
    }

    public static final java.lang.Object u2(p446w0.T1 r3, p150gi.i r4) {
            r0 = 0
            r3.f78592X = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Q.k r1 = r3.f78589U
            Qj.o0 r1 = r1.c()
            w0.U1 r2 = new w0.U1
            r2.<init>(r0, r3)
            r1.getClass()
            fi.a r3 = Qj.o0.l(r1, r2, r4)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L1f
            return r3
        L1f:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // O0.i.c
    public final void j2() {
            r6 = this;
            Nj.G r0 = r6.f2()
            w0.T1$c r1 = new w0.T1$c
            r2 = 0
            r1.<init>(r6, r2)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            r6.f78593Y = r0
            I.c<V0.y, I.r> r0 = r6.f78595a0
            if (r0 != 0) goto L53
            w0.u5 r0 = r6.f78594Z
            if (r0 != 0) goto L2f
            w0.B5 r0 = p446w0.B5.f78004a
            z0.E1 r0 = p446w0.C6478q0.f79637a
            java.lang.Object r0 = p291o1.C5567i.a(r6, r0)
            w0.o0 r0 = (p446w0.C6464o0) r0
            z0.T r1 = p311p0.B0.f67495a
            java.lang.Object r1 = p291o1.C5567i.a(r6, r1)
            p0.A0 r1 = (p311p0.A0) r1
            w0.u5 r0 = p446w0.B5.f(r0, r1)
        L2f:
            boolean r1 = r6.f78587Q
            boolean r3 = r6.f78588T
            boolean r4 = r6.f78592X
            long r0 = r0.c(r1, r3, r4)
            I.c r3 = new I.c
            V0.y r4 = new V0.y
            r4.<init>(r0)
            H.a0$a r5 = H.C1152a0.f5733a
            W0.c r0 = V0.C2558y.f(r0)
            java.lang.Object r0 = r5.invoke(r0)
            I.S0 r0 = (I.S0) r0
            r1 = 12
            r3.<init>(r4, r0, r2, r1)
            r6.f78595a0 = r3
        L53:
            return
    }

    public final void v2() {
            r4 = this;
            Nj.G r0 = r4.f2()
            w0.T1$a r1 = new w0.T1$a
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            Nj.G r0 = r4.f2()
            w0.T1$b r1 = new w0.T1$b
            r1.<init>(r4, r2)
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
