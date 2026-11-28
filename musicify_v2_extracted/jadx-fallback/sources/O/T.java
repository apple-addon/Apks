package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class T extends p291o1.AbstractC5575m implements p291o1.D0, p112f1.d, p291o1.InterfaceC5565h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public O.D0 f13855Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p308oi.l<? super p173i1.I, java.lang.Boolean> f13856T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f13857U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Q.k f13858V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Pj.c f13859W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Q.b f13860X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f13861Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f13862Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public O.E.a f13863a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public O.E.d f13864b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public O.E.c f13865c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public O.E.b f13866d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public O.E f13867e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Wi.v f13868f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f13869g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public O.x1 f13870h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public O.C1757j0 f13871i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f13872j0;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13873a = null;

        static {
                O.E$a$a[] r0 = O.E.a.EnumC0136a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O.E$a$a r1 = O.E.a.EnumC0136a.NotInitialized     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                O.T.a.f13873a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", f = "Draggable.kt", l = {499, 501, 503, 510, 512, 515}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.F f13874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public kotlin.jvm.internal.F f13875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f13877d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ O.T f13878e;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", f = "Draggable.kt", l = {506}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<p308oi.l<? super O.F.b, ? extends kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public kotlin.jvm.internal.F f13879a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f13880b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f13881c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F<O.F> f13882d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ O.T f13883e;

            public a(kotlin.jvm.internal.F<O.F> r1, O.T r2, kotlin.coroutines.Continuation<? super O.T.b.a> r3) {
                    r0 = this;
                    r0.f13882d = r1
                    r0.f13883e = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    O.T$b$a r0 = new O.T$b$a
                    kotlin.jvm.internal.F<O.F> r1 = r2.f13882d
                    O.T r2 = r2.f13883e
                    r0.<init>(r1, r2, r4)
                    r0.f13881c = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(p308oi.l<? super O.F.b, ? extends kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    oi.l r1 = (p308oi.l) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    O.T$b$a r0 = (O.T.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    r6 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r6.f13880b
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    kotlin.jvm.internal.F r1 = r6.f13879a
                    java.lang.Object r3 = r6.f13881c
                    oi.l r3 = (p308oi.l) r3
                    p020ai.r.b(r7)
                    goto L50
                L13:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1b:
                    p020ai.r.b(r7)
                    java.lang.Object r7 = r6.f13881c
                    oi.l r7 = (p308oi.l) r7
                    r3 = r7
                L23:
                    kotlin.jvm.internal.F<O.F> r1 = r6.f13882d
                    T r7 = r1.f62969a
                    boolean r4 = r7 instanceof O.F.d
                    if (r4 != 0) goto L56
                    boolean r4 = r7 instanceof O.F.a
                    if (r4 != 0) goto L56
                    boolean r4 = r7 instanceof O.F.b
                    r5 = 0
                    if (r4 == 0) goto L37
                    O.F$b r7 = (O.F.b) r7
                    goto L38
                L37:
                    r7 = r5
                L38:
                    if (r7 == 0) goto L3d
                    r3.invoke(r7)
                L3d:
                    O.T r7 = r6.f13883e
                    Pj.c r7 = r7.f13859W
                    if (r7 == 0) goto L53
                    r6.f13881c = r3
                    r6.f13879a = r1
                    r6.f13880b = r2
                    java.lang.Object r7 = r7.F(r6)
                    if (r7 != r0) goto L50
                    return r0
                L50:
                    r5 = r7
                    O.F r5 = (O.F) r5
                L53:
                    r1.f62969a = r5
                    goto L23
                L56:
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
            }
        }

        public b(O.T r1, kotlin.coroutines.Continuation<? super O.T.b> r2) {
                r0 = this;
                r0.f13878e = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                O.T$b r0 = new O.T$b
                O.T r1 = r1.f13878e
                r0.<init>(r1, r3)
                r0.f13877d = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O.T$b r0 = (O.T.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f13876c
                r2 = 0
                O.T r3 = r6.f13878e
                switch(r1) {
                    case 0: goto L4e;
                    case 1: goto L42;
                    case 2: goto L38;
                    case 3: goto L29;
                    case 4: goto L22;
                    case 5: goto L1a;
                    case 6: goto L12;
                    default: goto La;
                }
            La:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L12:
                java.lang.Object r1 = r6.f13877d
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r7)
                goto L27
            L1a:
                java.lang.Object r1 = r6.f13877d
                Nj.G r1 = (Nj.G) r1
            L1e:
                p020ai.r.b(r7)     // Catch: java.util.concurrent.CancellationException -> Lda
                goto L27
            L22:
                java.lang.Object r1 = r6.f13877d
                Nj.G r1 = (Nj.G) r1
                goto L1e
            L27:
                r5 = r1
                goto L56
            L29:
                kotlin.jvm.internal.F r1 = r6.f13874a
                java.lang.Object r4 = r6.f13877d
                Nj.G r4 = (Nj.G) r4
                p020ai.r.b(r7)     // Catch: java.util.concurrent.CancellationException -> L35
            L32:
                r5 = r4
                goto Lab
            L35:
                r1 = r4
                goto Lda
            L38:
                kotlin.jvm.internal.F r1 = r6.f13874a
                java.lang.Object r4 = r6.f13877d
                Nj.G r4 = (Nj.G) r4
                p020ai.r.b(r7)
                goto L98
            L42:
                kotlin.jvm.internal.F r1 = r6.f13875b
                kotlin.jvm.internal.F r4 = r6.f13874a
                java.lang.Object r5 = r6.f13877d
                Nj.G r5 = (Nj.G) r5
                p020ai.r.b(r7)
                goto L77
            L4e:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f13877d
                Nj.G r7 = (Nj.G) r7
                r5 = r7
            L56:
                boolean r7 = Nj.H.g(r5)
                if (r7 == 0) goto Le8
                kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
                r1.<init>()
                Pj.c r7 = r3.f13859W
                if (r7 == 0) goto L7a
                r6.f13877d = r5
                r6.f13874a = r1
                r6.f13875b = r1
                r4 = 1
                r6.f13876c = r4
                java.lang.Object r7 = r7.F(r6)
                if (r7 != r0) goto L76
                goto Le7
            L76:
                r4 = r1
            L77:
                O.F r7 = (O.F) r7
                goto L7c
            L7a:
                r4 = r1
                r7 = r2
            L7c:
                r1.f62969a = r7
                T r7 = r4.f62969a
                boolean r1 = r7 instanceof O.F.c
                if (r1 == 0) goto L56
                O.F$c r7 = (O.F.c) r7
                r6.f13877d = r5
                r6.f13874a = r4
                r6.f13875b = r2
                r1 = 2
                r6.f13876c = r1
                java.lang.Object r7 = O.T.v2(r3, r7, r6)
                if (r7 != r0) goto L96
                goto Le7
            L96:
                r1 = r4
                r4 = r5
            L98:
                O.T$b$a r7 = new O.T$b$a     // Catch: java.util.concurrent.CancellationException -> L35
                r7.<init>(r1, r3, r2)     // Catch: java.util.concurrent.CancellationException -> L35
                r6.f13877d = r4     // Catch: java.util.concurrent.CancellationException -> L35
                r6.f13874a = r1     // Catch: java.util.concurrent.CancellationException -> L35
                r5 = 3
                r6.f13876c = r5     // Catch: java.util.concurrent.CancellationException -> L35
                java.lang.Object r7 = r3.y2(r7, r6)     // Catch: java.util.concurrent.CancellationException -> L35
                if (r7 != r0) goto L32
                goto Le7
            Lab:
                T r7 = r1.f62969a     // Catch: java.util.concurrent.CancellationException -> Lc6
                boolean r1 = r7 instanceof O.F.d     // Catch: java.util.concurrent.CancellationException -> Lc6
                if (r1 == 0) goto Lc8
                java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped"
                kotlin.jvm.internal.l.e(r7, r1)     // Catch: java.util.concurrent.CancellationException -> Lc6
                O.F$d r7 = (O.F.d) r7     // Catch: java.util.concurrent.CancellationException -> Lc6
                r6.f13877d = r5     // Catch: java.util.concurrent.CancellationException -> Lc6
                r6.f13874a = r2     // Catch: java.util.concurrent.CancellationException -> Lc6
                r1 = 4
                r6.f13876c = r1     // Catch: java.util.concurrent.CancellationException -> Lc6
                java.lang.Object r7 = O.T.w2(r3, r7, r6)     // Catch: java.util.concurrent.CancellationException -> Lc6
                if (r7 != r0) goto L56
                goto Le7
            Lc6:
                r1 = r5
                goto Lda
            Lc8:
                boolean r7 = r7 instanceof O.F.a     // Catch: java.util.concurrent.CancellationException -> Lc6
                if (r7 == 0) goto L56
                r6.f13877d = r5     // Catch: java.util.concurrent.CancellationException -> Lc6
                r6.f13874a = r2     // Catch: java.util.concurrent.CancellationException -> Lc6
                r7 = 5
                r6.f13876c = r7     // Catch: java.util.concurrent.CancellationException -> Lc6
                java.lang.Object r7 = O.T.u2(r3, r6)     // Catch: java.util.concurrent.CancellationException -> Lc6
                if (r7 != r0) goto L56
                goto Le7
            Lda:
                r6.f13877d = r1
                r6.f13874a = r2
                r7 = 6
                r6.f13876c = r7
                java.lang.Object r7 = O.T.u2(r3, r6)
                if (r7 != r0) goto L27
            Le7:
                return r0
            Le8:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public T(p308oi.l<? super p173i1.I, java.lang.Boolean> r1, boolean r2, Q.k r3, O.D0 r4) {
            r0 = this;
            r0.<init>()
            r0.f13855Q = r4
            r0.f13856T = r1
            r0.f13857U = r2
            r0.f13858V = r3
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r0.f13869g0 = r1
            r1 = 0
            r0.f13872j0 = r1
            return
    }

    public static void B2(O.T r3, p173i1.x r4, long r5, long r7, int r9) {
            r9 = r9 & 4
            if (r9 == 0) goto L6
            r7 = 0
        L6:
            O.E$c r9 = r3.f13865c0
            r0 = 0
            if (r9 != 0) goto L1e
            O.E$c r9 = new O.E$c
            r9.<init>()
            r1 = 0
            r9.f13735a = r1
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r9.f13736b = r1
            r9.f13737c = r0
            r3.f13865c0 = r9
        L1e:
            r9.f13735a = r4
            r9.f13736b = r5
            O.x1 r4 = r3.f13870h0
            if (r4 != 0) goto L30
            O.x1 r4 = new O.x1
            O.D0 r5 = r3.f13855Q
            r4.<init>(r5)
            r3.f13870h0 = r4
            goto L36
        L30:
            O.D0 r5 = r3.f13855Q
            r4.f14313a = r5
            r4.f14314b = r7
        L36:
            r9.f13737c = r0
            r3.f13867e0 = r9
            return
    }

    public static final java.lang.Object u2(O.T r5, p150gi.c r6) {
            r5.getClass()
            boolean r0 = r6 instanceof O.U
            if (r0 == 0) goto L16
            r0 = r6
            O.U r0 = (O.U) r0
            int r1 = r0.f13890c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f13890c = r1
            goto L1b
        L16:
            O.U r0 = new O.U
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.f13888a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13890c
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)
            goto L4b
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r6)
            Q.b r6 = r5.f13860X
            if (r6 == 0) goto L4e
            Q.k r2 = r5.f13858V
            if (r2 == 0) goto L4b
            Q.a r4 = new Q.a
            r4.<init>(r6)
            r0.f13890c = r3
            java.lang.Object r6 = r2.b(r4, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r6 = 0
            r5.f13860X = r6
        L4e:
            O.F$d r6 = new O.F$d
            r0 = 0
            r2 = 0
            r6.<init>(r0, r2)
            r5.E2(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    public static final java.lang.Object v2(O.T r6, O.F.c r7, p150gi.c r8) {
            r6.getClass()
            boolean r0 = r8 instanceof O.V
            if (r0 == 0) goto L16
            r0 = r8
            O.V r0 = (O.V) r0
            int r1 = r0.f13900e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f13900e = r1
            goto L1b
        L16:
            O.V r0 = new O.V
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.f13898c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13900e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            Q.b r7 = r0.f13897b
            O.F$c r0 = r0.f13896a
            p020ai.r.b(r8)
            goto L72
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            O.F$c r7 = r0.f13896a
            p020ai.r.b(r8)
            goto L5a
        L3f:
            p020ai.r.b(r8)
            Q.b r8 = r6.f13860X
            if (r8 == 0) goto L5a
            Q.k r2 = r6.f13858V
            if (r2 == 0) goto L5a
            Q.a r5 = new Q.a
            r5.<init>(r8)
            r0.f13896a = r7
            r0.f13900e = r4
            java.lang.Object r8 = r2.b(r5, r0)
            if (r8 != r1) goto L5a
            goto L6f
        L5a:
            Q.b r8 = new Q.b
            r8.<init>()
            Q.k r2 = r6.f13858V
            if (r2 == 0) goto L74
            r0.f13896a = r7
            r0.f13897b = r8
            r0.f13900e = r3
            java.lang.Object r0 = r2.b(r8, r0)
            if (r0 != r1) goto L70
        L6f:
            return r1
        L70:
            r0 = r7
            r7 = r8
        L72:
            r8 = r7
            r7 = r0
        L74:
            r6.f13860X = r8
            long r7 = r7.f13742a
            r6.D2(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static final java.lang.Object w2(O.T r5, O.F.d r6, p150gi.c r7) {
            r5.getClass()
            boolean r0 = r7 instanceof O.W
            if (r0 == 0) goto L16
            r0 = r7
            O.W r0 = (O.W) r0
            int r1 = r0.f13910d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f13910d = r1
            goto L1b
        L16:
            O.W r0 = new O.W
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f13908b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13910d
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            O.F$d r6 = r0.f13907a
            p020ai.r.b(r7)
            goto L4f
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            p020ai.r.b(r7)
            Q.b r7 = r5.f13860X
            if (r7 == 0) goto L52
            Q.k r2 = r5.f13858V
            if (r2 == 0) goto L4f
            Q.c r4 = new Q.c
            r4.<init>(r7)
            r0.f13907a = r6
            r0.f13910d = r3
            java.lang.Object r7 = r2.b(r4, r0)
            if (r7 != r1) goto L4f
            return r1
        L4f:
            r7 = 0
            r5.f13860X = r7
        L52:
            r5.E2(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    public final void A2(p173i1.x r4, long r5, O.x1 r7) {
            r3 = this;
            O.E$b r0 = r3.f13866d0
            if (r0 != 0) goto L15
            O.E$b r0 = new O.E$b
            r0.<init>()
            r1 = 0
            r0.f13733a = r1
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r0.f13734b = r1
            r3.f13866d0 = r0
        L15:
            r0.f13733a = r4
            r0.f13734b = r5
            r4 = 0
            r7.f14314b = r4
            r3.f13867e0 = r0
            return
    }

    @Override // p112f1.d
    public final void C1() {
            r2 = this;
            O.j0 r2 = r2.f13871i0
            if (r2 == 0) goto L1f
            r2.a()
            O.T r0 = r2.f14049a
            boolean r1 = r0.f13861Y
            if (r1 == 0) goto L12
            O.F$a r1 = O.F.a.f13739a
            r0.C2(r1)
        L12:
            r0 = 0
            r2.f14055g = r0
            O.C0 r2 = r2.f14059k
            r0 = 0
            r2.f13714a = r0
            java.util.ArrayList r2 = r2.f13715b
            r2.clear()
        L1f:
            return
    }

    public final void C2(O.F r2) {
            r1 = this;
            boolean r0 = r2 instanceof O.F.c
            if (r0 == 0) goto Le
            boolean r0 = r1.f13861Y
            if (r0 != 0) goto Le
            r0 = 1
            r1.f13861Y = r0
            r1.K2()
        Le:
            Pj.h r1 = r1.F2()
            r1.e(r2)
            return
    }

    public abstract void D2(long r1);

    public abstract void E2(O.F.d r1);

    public final Pj.h<O.F> F2() {
            r1 = this;
            Pj.c r1 = r1.f13859W
            if (r1 == 0) goto L5
            return r1
        L5:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Events channel not initialized."
            r1.<init>(r0)
            throw r1
    }

    public final Wi.v G2() {
            r1 = this;
            Wi.v r1 = r1.f13868f0
            if (r1 == 0) goto L5
            return r1
        L5:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Velocity Tracker not initialized."
            r1.<init>(r0)
            throw r1
    }

    public final void H2(p173i1.x r7, long r8) {
            r6 = this;
            O0.i$c r0 = r6.f14367a
            o1.d0 r0 = p291o1.C5571k.f(r0)
            r1 = 0
            long r0 = r0.y(r1)
            long r2 = r6.f13869g0
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            boolean r2 = U0.c.b(r2, r4)
            if (r2 != 0) goto L2f
            long r2 = r6.f13869g0
            boolean r2 = U0.c.b(r0, r2)
            if (r2 != 0) goto L2f
            long r2 = r6.f13869g0
            long r2 = U0.c.e(r0, r2)
            long r4 = r6.f13872j0
            long r2 = U0.c.f(r4, r2)
            r6.f13872j0 = r2
        L2f:
            r6.f13869g0 = r0
            Wi.v r0 = r6.G2()
            long r1 = r6.f13872j0
            com.apple.android.music.library3.librarypin.p.c(r0, r7, r1)
            Pj.h r6 = r6.F2()
            O.F$b r7 = new O.F$b
            r0 = 0
            r7.<init>(r8, r0)
            r6.e(r7)
            return
    }

    public final void I2(p173i1.x r6, p173i1.x r7, long r8) {
            r5 = this;
            Wi.v r0 = r5.f13868f0
            if (r0 != 0) goto Lc
            Wi.v r0 = new Wi.v
            r1 = 1
            r0.<init>(r1)
            r5.f13868f0 = r0
        Lc:
            Wi.v r0 = r5.G2()
            r1 = 0
            com.apple.android.music.library3.librarypin.p.c(r0, r6, r1)
            long r3 = r7.f59533c
            long r7 = U0.c.e(r3, r8)
            r5.f13872j0 = r1
            oi.l<? super i1.I, java.lang.Boolean> r9 = r5.f13856T
            i1.I r0 = new i1.I
            int r6 = r6.f59539i
            r0.<init>(r6)
            java.lang.Object r6 = r9.invoke(r0)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L5e
            boolean r6 = r5.f13861Y
            if (r6 != 0) goto L48
            Pj.c r6 = r5.f13859W
            if (r6 != 0) goto L45
            r6 = 2147483647(0x7fffffff, float:NaN)
            r9 = 6
            r0 = 0
            Pj.c r6 = Pj.k.a(r6, r9, r0)
            r5.f13859W = r6
        L45:
            r5.K2()
        L48:
            o1.d0 r6 = p291o1.C5571k.f(r5)
            long r0 = r6.y(r1)
            r5.f13869g0 = r0
            Pj.h r5 = r5.F2()
            O.F$c r6 = new O.F$c
            r6.<init>(r7)
            r5.e(r6)
        L5e:
            return
    }

    public abstract boolean J2();

    public final void K2() {
            r3 = this;
            r0 = 1
            r3.f13861Y = r0
            Pj.c r0 = r3.f13859W
            r1 = 0
            if (r0 != 0) goto L12
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2 = 6
            Pj.c r0 = Pj.k.a(r0, r2, r1)
            r3.f13859W = r0
        L12:
            Nj.G r0 = r3.f2()
            O.T$b r2 = new O.T$b
            r2.<init>(r3, r1)
            r3 = 3
            Nj.C1699g.c(r0, r1, r1, r2, r3)
            return
    }

    public final void L2(p308oi.l<? super p173i1.I, java.lang.Boolean> r3, boolean r4, Q.k r5, O.D0 r6, boolean r7) {
            r2 = this;
            r2.f13856T = r3
            boolean r3 = r2.f13857U
            r0 = 0
            r1 = 1
            if (r3 == r4) goto L12
            r2.f13857U = r4
            if (r4 != 0) goto L11
            r2.x2()
            r2.f13871i0 = r0
        L11:
            r7 = r1
        L12:
            Q.k r3 = r2.f13858V
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            if (r3 != 0) goto L1f
            r2.x2()
            r2.f13858V = r5
        L1f:
            O.D0 r3 = r2.f13855Q
            if (r3 == r6) goto L26
            r2.f13855Q = r6
            goto L27
        L26:
            r1 = r7
        L27:
            if (r1 == 0) goto L5d
            boolean r3 = r2.f13862Z
            if (r3 == 0) goto L3f
            r2.z2()
            boolean r3 = r2.f13861Y
            if (r3 == 0) goto L3d
            Pj.h r3 = r2.F2()
            O.F$a r4 = O.F.a.f13739a
            r3.e(r4)
        L3d:
            r2.f13868f0 = r0
        L3f:
            O.j0 r2 = r2.f13871i0
            if (r2 == 0) goto L5d
            r2.a()
            O.T r3 = r2.f14049a
            boolean r4 = r3.f13861Y
            if (r4 == 0) goto L51
            O.F$a r4 = O.F.a.f13739a
            r3.C2(r4)
        L51:
            r2.f14055g = r0
            O.C0 r2 = r2.f14059k
            r3 = 0
            r2.f13714a = r3
            java.util.ArrayList r2 = r2.f13715b
            r2.clear()
        L5d:
            return
    }

    @Override // p112f1.d
    public final void V0(p112f1.a r25, p173i1.EnumC5059p r26) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = 1
            boolean r4 = r0.f13857U
            if (r4 == 0) goto L3f5
            O.j0 r4 = r0.f13871i0
            if (r4 != 0) goto L16
            O.j0 r4 = new O.j0
            r4.<init>(r0)
            r0.f13871i0 = r4
        L16:
            O.j0 r5 = r0.f13871i0
            if (r5 == 0) goto L3f5
            O.j0$a r0 = r5.f14054f
            r4 = 0
            if (r0 != 0) goto L2c
            O.j0$a$a r0 = r5.f14050b
            if (r0 != 0) goto L2a
            O.j0$a$a r0 = new O.j0$a$a
            r0.<init>(r4)
            r5.f14050b = r0
        L2a:
            r5.f14054f = r0
        L2c:
            O.j0$a r0 = r5.f14054f
            if (r0 == 0) goto L3ed
            boolean r6 = r0 instanceof O.C1757j0.a.C0138a
            r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r13 = 0
            int r15 = r1.f57473b
            java.util.ArrayList r1 = r1.f57472a
            O.T r7 = r5.f14049a
            if (r6 == 0) goto Lce
            O.j0$a$a r0 = (O.C1757j0.a.C0138a) r0
            boolean r6 = r1.isEmpty()
            if (r6 == 0) goto L4b
            goto L3f5
        L4b:
            int r6 = r1.size()
        L4f:
            if (r4 >= r6) goto L62
            java.lang.Object r8 = r1.get(r4)
            f1.c r8 = (p112f1.c) r8
            boolean r9 = r8.f57483h
            if (r9 != 0) goto L61
            boolean r8 = r8.f57479d
            if (r8 == 0) goto L61
            int r4 = r4 + r3
            goto L4f
        L61:
            return
        L62:
            java.lang.Object r1 = p042bi.v.b0(r1)
            r6 = r1
            f1.c r6 = (p112f1.c) r6
            O.j0$a$a$a r1 = r0.f14060a
            int[] r4 = O.C1757j0.b.f14068a
            int r1 = r1.ordinal()
            r1 = r4[r1]
            if (r1 != r3) goto L81
            boolean r1 = r7.J2()
            if (r1 != 0) goto L7e
            O.j0$a$a$a r1 = O.C1757j0.a.C0138a.EnumC0139a.Yes
            goto L83
        L7e:
            O.j0$a$a$a r1 = O.C1757j0.a.C0138a.EnumC0139a.No
            goto L83
        L81:
            O.j0$a$a$a r1 = r0.f14060a
        L83:
            r0.f14060a = r1
            i1.p r4 = p173i1.EnumC5059p.Initial
            if (r2 != r4) goto L91
            O.j0$a$a$a r4 = O.C1757j0.a.C0138a.EnumC0139a.No
            if (r1 != r4) goto L91
            r6.f57484i = r3
            r0.f14061b = r3
        L91:
            i1.p r3 = p173i1.EnumC5059p.Main
            if (r2 != r3) goto L3f5
            O.j0$a$a$a r2 = O.C1757j0.a.C0138a.EnumC0139a.Yes
            if (r1 != r2) goto La3
            long r7 = r6.f57476a
            r11 = 12
            r9 = 0
            O.C1757j0.c(r5, r6, r7, r9, r11)
            return
        La3:
            boolean r0 = r0.f14061b
            if (r0 == 0) goto L3f5
            f1.b r8 = new f1.b
            r8.<init>(r15)
            r9 = 0
            r7 = r6
            r5.f(r6, r7, r8, r9)
            f1.b r0 = new f1.b
            r0.<init>(r15)
            r5.e(r6, r0, r13)
            O.j0$a$d r0 = r5.f14051c
            if (r0 != 0) goto Lc7
            O.j0$a$d r0 = new O.j0$a$d
            r0.<init>()
            r0.f14067a = r11
            r5.f14051c = r0
        Lc7:
            long r1 = r6.f57476a
            r0.f14067a = r1
            r5.f14054f = r0
            return
        Lce:
            boolean r6 = r0 instanceof O.C1757j0.a.c
            if (r6 == 0) goto L25d
            O.j0$a$c r0 = (O.C1757j0.a.c) r0
            i1.p r6 = p173i1.EnumC5059p.Initial
            if (r2 != r6) goto Lda
            goto L3f5
        Lda:
            int r6 = r1.size()
            r10 = r4
        Ldf:
            if (r10 >= r6) goto Lfc
            java.lang.Object r13 = r1.get(r10)
            r14 = r13
            f1.c r14 = (p112f1.c) r14
            r24 = 0
            long r8 = r14.f57476a
            long r11 = r0.f14065b
            boolean r8 = p173i1.w.a(r8, r11)
            if (r8 == 0) goto Lf5
            goto Lff
        Lf5:
            int r10 = r10 + r3
            r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto Ldf
        Lfc:
            r24 = 0
            r13 = 0
        Lff:
            f1.c r13 = (p112f1.c) r13
            if (r13 != 0) goto L126
            int r6 = r1.size()
            r8 = r4
        L108:
            if (r8 >= r6) goto L118
            java.lang.Object r9 = r1.get(r8)
            r10 = r9
            f1.c r10 = (p112f1.c) r10
            boolean r10 = r10.f57479d
            if (r10 == 0) goto L116
            goto L119
        L116:
            int r8 = r8 + r3
            goto L108
        L118:
            r9 = 0
        L119:
            r13 = r9
            f1.c r13 = (p112f1.c) r13
            if (r13 != 0) goto L122
            r5.a()
            return
        L122:
            long r8 = r13.f57476a
            r0.f14065b = r8
        L126:
            i1.p r6 = p173i1.EnumC5059p.Main
            java.lang.String r11 = "AwaitTouchSlop.touchSlopDetector was not initialized"
            java.lang.String r12 = "AwaitTouchSlop.initialDown was not initialized"
            if (r2 != r6) goto L156
            boolean r6 = r13.f57484i
            if (r6 != 0) goto L219
            boolean r6 = B3.h.d(r13)
            if (r6 == 0) goto L15e
            int r6 = r1.size()
            r7 = r4
        L13d:
            if (r7 >= r6) goto L14e
            java.lang.Object r8 = r1.get(r7)
            r9 = r8
            f1.c r9 = (p112f1.c) r9
            boolean r9 = r9.f57479d
            if (r9 == 0) goto L14c
            r9 = r8
            goto L14f
        L14c:
            int r7 = r7 + r3
            goto L13d
        L14e:
            r9 = 0
        L14f:
            f1.c r9 = (p112f1.c) r9
            if (r9 != 0) goto L159
            r5.a()
        L156:
            r7 = r13
            goto L234
        L159:
            long r6 = r9.f57476a
            r0.f14065b = r6
            goto L156
        L15e:
            z0.E1 r1 = p312p1.C5675o0.f67976s
            java.lang.Object r1 = p291o1.C5567i.a(r7, r1)
            p1.p1 r1 = (p312p1.p1) r1
            float r6 = O.S.f13850a
            float r23 = r1.g()
            O.x1 r1 = r5.f14057i
            if (r1 == 0) goto L211
            O.D0 r6 = r7.f13855Q
            f1.b r8 = new f1.b
            r8.<init>(r15)
            long r19 = B3.h.o(r13, r6, r8)
            O.D0 r6 = r7.f13855Q
            long r7 = r13.f57482g
            if (r6 != 0) goto L186
        L181:
            r18 = r1
            r21 = r7
            goto L1c9
        L186:
            r14 = 32
            if (r15 != r3) goto L196
            long r7 = r7 >> r14
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            r21 = 4294967295(0xffffffff, double:2.1219957905E-314)
            goto L1a5
        L196:
            r21 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r9 = 2
            if (r15 != r9) goto L181
            long r7 = r7 & r21
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
        L1a5:
            O.D0 r8 = O.D0.Horizontal
            if (r6 != r8) goto L1b9
            int r6 = java.lang.Float.floatToRawIntBits(r7)
            long r6 = (long) r6
            int r8 = java.lang.Float.floatToRawIntBits(r24)
            long r8 = (long) r8
            long r6 = r6 << r14
            long r8 = r8 & r21
            long r7 = r6 | r8
            goto L181
        L1b9:
            int r6 = java.lang.Float.floatToRawIntBits(r24)
            long r8 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r7)
            long r6 = (long) r6
            long r8 = r8 << r14
            long r6 = r6 & r21
            long r7 = r8 | r6
            goto L181
        L1c9:
            long r9 = r18.a(r19, r21, r23)
            r6 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r6 = r6 & r9
            r18 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r1 == 0) goto L20d
            r13.f57484i = r3
            f1.c r6 = r0.f14064a
            kotlin.jvm.internal.l.d(r6)
            f1.b r8 = new f1.b
            r8.<init>(r15)
            r7 = r13
            r5.f(r6, r7, r8, r9)
            f1.b r1 = new f1.b
            r1.<init>(r15)
            r5.e(r7, r1, r9)
            O.j0$a$d r1 = r5.f14051c
            if (r1 != 0) goto L206
            O.j0$a$d r1 = new O.j0$a$d
            r1.<init>()
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r1.f14067a = r8
            r5.f14051c = r1
        L206:
            long r8 = r7.f57476a
            r1.f14067a = r8
            r5.f14054f = r1
            goto L234
        L20d:
            r7 = r13
            r0.f14066c = r3
            goto L234
        L211:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Touch slop detector not initialized."
            r0.<init>(r1)
            throw r0
        L219:
            r7 = r13
            f1.c r1 = r0.f14064a
            if (r1 == 0) goto L22e
            long r8 = r0.f14065b
            O.x1 r3 = r5.f14057i
            if (r3 == 0) goto L228
            r5.b(r1, r8, r3)
            goto L234
        L228:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r11)
            throw r0
        L22e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r12)
            throw r0
        L234:
            i1.p r1 = p173i1.EnumC5059p.Final
            if (r2 != r1) goto L3f5
            boolean r1 = r0.f14066c
            if (r1 == 0) goto L3f5
            boolean r1 = r7.f57484i
            if (r1 == 0) goto L25a
            f1.c r1 = r0.f14064a
            if (r1 == 0) goto L254
            long r2 = r0.f14065b
            O.x1 r0 = r5.f14057i
            if (r0 == 0) goto L24e
            r5.b(r1, r2, r0)
            return
        L24e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r11)
            throw r0
        L254:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r12)
            throw r0
        L25a:
            r0.f14066c = r4
            return
        L25d:
            r24 = 0
            boolean r6 = r0 instanceof O.C1757j0.a.b
            if (r6 == 0) goto L2d9
            O.j0$a$b r0 = (O.C1757j0.a.b) r0
            i1.p r6 = p173i1.EnumC5059p.Final
            if (r2 == r6) goto L26b
            goto L3f5
        L26b:
            int r2 = r1.size()
            r6 = r4
        L270:
            if (r6 >= r2) goto L280
            java.lang.Object r8 = r1.get(r6)
            f1.c r8 = (p112f1.c) r8
            boolean r8 = r8.f57484i
            if (r8 == 0) goto L27e
            r2 = r4
            goto L281
        L27e:
            int r6 = r6 + r3
            goto L270
        L280:
            r2 = r3
        L281:
            int r6 = r1.size()
        L285:
            if (r4 >= r6) goto L2d5
            java.lang.Object r8 = r1.get(r4)
            f1.c r8 = (p112f1.c) r8
            boolean r8 = r8.f57479d
            if (r8 == 0) goto L2d3
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L298
            goto L2d5
        L298:
            if (r2 == 0) goto L3f5
            java.lang.Object r1 = p042bi.v.b0(r1)
            f1.c r1 = (p112f1.c) r1
            O.D0 r2 = r7.f13855Q
            f1.b r3 = new f1.b
            r3.<init>(r15)
            long r1 = B3.h.o(r1, r2, r3)
            f1.c r3 = r0.f14062a
            kotlin.jvm.internal.l.d(r3)
            O.D0 r4 = r7.f13855Q
            f1.b r6 = new f1.b
            r6.<init>(r15)
            long r3 = B3.h.o(r3, r4, r6)
            long r9 = U0.c.e(r1, r3)
            f1.c r6 = r0.f14062a
            if (r6 == 0) goto L2cb
            long r7 = r0.f14063b
            r11 = 8
            O.C1757j0.c(r5, r6, r7, r9, r11)
            return
        L2cb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "AwaitGesturePickup.initialDown was not initialized."
            r0.<init>(r1)
            throw r0
        L2d3:
            int r4 = r4 + r3
            goto L285
        L2d5:
            r5.a()
            return
        L2d9:
            boolean r6 = r0 instanceof O.C1757j0.a.d
            if (r6 == 0) goto L3e7
            O.j0$a$d r0 = (O.C1757j0.a.d) r0
            i1.p r6 = p173i1.EnumC5059p.Main
            if (r2 == r6) goto L2e5
            goto L3f5
        L2e5:
            long r8 = r0.f14067a
            int r2 = r1.size()
            r6 = r4
        L2ec:
            if (r6 >= r2) goto L300
            java.lang.Object r10 = r1.get(r6)
            r11 = r10
            f1.c r11 = (p112f1.c) r11
            long r11 = r11.f57476a
            boolean r11 = p173i1.w.a(r11, r8)
            if (r11 == 0) goto L2fe
            goto L301
        L2fe:
            int r6 = r6 + r3
            goto L2ec
        L300:
            r10 = 0
        L301:
            f1.c r10 = (p112f1.c) r10
            if (r10 != 0) goto L307
            goto L3f5
        L307:
            boolean r2 = B3.h.d(r10)
            if (r2 == 0) goto L39d
            int r2 = r1.size()
            r6 = r4
        L312:
            if (r6 >= r2) goto L322
            java.lang.Object r8 = r1.get(r6)
            r9 = r8
            f1.c r9 = (p112f1.c) r9
            boolean r9 = r9.f57479d
            if (r9 == 0) goto L320
            goto L323
        L320:
            int r6 = r6 + r3
            goto L312
        L322:
            r8 = 0
        L323:
            f1.c r8 = (p112f1.c) r8
            if (r8 != 0) goto L398
            boolean r0 = r10.f57484i
            if (r0 != 0) goto L38f
            boolean r0 = B3.h.d(r10)
            if (r0 == 0) goto L38f
            f1.b r0 = new f1.b
            r0.<init>(r15)
            Wi.v r16 = r5.d()
            O.D0 r1 = r7.f13855Q
            O.k0 r2 = r5.f14058j
            long r8 = r5.l
            r19 = r0
            r18 = r1
            r20 = r2
            r21 = r8
            r17 = r10
            B3.h.c(r16, r17, r18, r19, r20, r21)
            z0.E1 r0 = p312p1.C5675o0.f67976s
            java.lang.Object r0 = p291o1.C5567i.a(r7, r0)
            p1.p1 r0 = (p312p1.p1) r0
            float r0 = r0.f()
            Wi.v r1 = r5.d()
            long r8 = Ji.e.b(r0, r0)
            long r0 = r1.c(r8)
            Wi.v r2 = r5.d()
            java.lang.Object r2 = r2.f25150c
            j1.b r2 = (p193j1.b) r2
            j1.d r6 = r2.f59982a
            j1.a[] r8 = r6.f59990d
            r9 = 0
            p242la.C5335f0.y(r8, r9)
            r6.f59991e = r4
            j1.d r6 = r2.f59983b
            j1.a[] r8 = r6.f59990d
            p242la.C5335f0.y(r8, r9)
            r6.f59991e = r4
            r2.f59984c = r13
            O.F$d r2 = new O.F$d
            long r0 = O.C1737a0.b(r0)
            r2.<init>(r0, r3)
            r7.C2(r2)
            goto L394
        L38f:
            O.F$a r0 = O.F.a.f13739a
            r7.C2(r0)
        L394:
            r5.a()
            return
        L398:
            long r1 = r8.f57476a
            r0.f14067a = r1
            return
        L39d:
            boolean r0 = r10.f57484i
            if (r0 == 0) goto L3a7
            O.F$a r0 = O.F.a.f13739a
            r7.C2(r0)
            return
        L3a7:
            O.D0 r0 = r7.f13855Q
            f1.b r1 = new f1.b
            r1.<init>(r15)
            long r8 = B3.h.p(r10, r0, r1)
            long r0 = B3.h.o(r10, r0, r1)
            long r0 = U0.c.e(r0, r8)
            float r0 = U0.c.c(r0)
            int r0 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            if (r0 != 0) goto L3c3
            goto L3f5
        L3c3:
            O.D0 r0 = r7.f13855Q
            f1.b r1 = new f1.b
            r1.<init>(r15)
            long r6 = B3.h.p(r10, r0, r1)
            long r0 = B3.h.o(r10, r0, r1)
            long r0 = U0.c.e(r0, r6)
            boolean r2 = r10.f57484i
            if (r2 == 0) goto L3db
            goto L3dc
        L3db:
            r13 = r0
        L3dc:
            f1.b r0 = new f1.b
            r0.<init>(r15)
            r5.e(r10, r0, r13)
            r10.f57484i = r3
            return
        L3e7:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L3ed:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "currentDragState should not be null"
            r0.<init>(r1)
            throw r0
        L3f5:
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r2 = this;
            r0 = 0
            r2.f13861Y = r0
            r2.x2()
            r0 = 0
            r2.f13872j0 = r0
            return
    }

    @Override // p291o1.D0
    public final void m1() {
            r2 = this;
            boolean r0 = r2.f13862Z
            if (r0 == 0) goto L17
            r2.z2()
            boolean r0 = r2.f13861Y
            if (r0 == 0) goto L14
            Pj.h r0 = r2.F2()
            O.F$a r1 = O.F.a.f13739a
            r0.e(r1)
        L14:
            r0 = 0
            r2.f13868f0 = r0
        L17:
            r0 = 0
            r2.f13862Z = r0
            return
    }

    @Override // p291o1.D0
    public void p0(p173i1.C5058o r20, p173i1.EnumC5059p r21, long r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = 1
            r0.f13862Z = r3
            boolean r4 = r0.f13857U
            if (r4 == 0) goto L357
            O.E r4 = r0.f13867e0
            r5 = 0
            if (r4 != 0) goto L1f
            O.E$a r4 = r0.f13863a0
            if (r4 != 0) goto L1d
            O.E$a r4 = new O.E$a
            r4.<init>(r5)
            r0.f13863a0 = r4
        L1d:
            r0.f13867e0 = r4
        L1f:
            O.E r4 = r0.f13867e0
            if (r4 == 0) goto L34f
            boolean r6 = r4 instanceof O.E.a
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r9 = 0
            if (r6 == 0) goto La3
            O.E$a r4 = (O.E.a) r4
            java.lang.Object r6 = r1.f59518a
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L3a
            goto L357
        L3a:
            boolean r5 = O.n1.f(r1, r5)
            if (r5 != 0) goto L42
            goto L357
        L42:
            java.lang.Object r1 = r1.f59518a
            java.lang.Object r1 = p042bi.v.b0(r1)
            i1.x r1 = (p173i1.x) r1
            O.E$a$a r5 = r4.f13731a
            int[] r6 = O.T.a.f13873a
            int r5 = r5.ordinal()
            r5 = r6[r5]
            if (r5 != r3) goto L62
            boolean r5 = r0.J2()
            if (r5 != 0) goto L5f
            O.E$a$a r5 = O.E.a.EnumC0136a.Yes
            goto L64
        L5f:
            O.E$a$a r5 = O.E.a.EnumC0136a.No
            goto L64
        L62:
            O.E$a$a r5 = r4.f13731a
        L64:
            r4.f13731a = r5
            i1.p r6 = p173i1.EnumC5059p.Initial
            if (r2 != r6) goto L73
            O.E$a$a r6 = O.E.a.EnumC0136a.No
            if (r5 != r6) goto L73
            r1.a()
            r4.f13732b = r3
        L73:
            i1.p r3 = p173i1.EnumC5059p.Main
            if (r2 != r3) goto L357
            O.E$a$a r2 = O.E.a.EnumC0136a.Yes
            if (r5 != r2) goto L85
            long r2 = r1.f59531a
            r6 = 12
            r4 = 0
            B2(r0, r1, r2, r4, r6)
            return
        L85:
            boolean r2 = r4.f13732b
            if (r2 == 0) goto L357
            r0.I2(r1, r1, r9)
            r0.H2(r1, r9)
            O.E$d r2 = r0.f13864b0
            if (r2 != 0) goto L9c
            O.E$d r2 = new O.E$d
            r2.<init>()
            r2.f13738a = r7
            r0.f13864b0 = r2
        L9c:
            long r3 = r1.f59531a
            r2.f13738a = r3
            r0.f13867e0 = r2
            return
        La3:
            boolean r6 = r4 instanceof O.E.c
            if (r6 == 0) goto L1de
            O.E$c r4 = (O.E.c) r4
            i1.p r6 = p173i1.EnumC5059p.Initial
            if (r2 != r6) goto Laf
            goto L357
        Laf:
            java.lang.Object r6 = r1.f59518a
            r9 = r6
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r10 = r5
        Lb9:
            if (r10 >= r9) goto Ld4
            java.lang.Object r12 = r6.get(r10)
            r13 = r12
            i1.x r13 = (p173i1.x) r13
            long r13 = r13.f59531a
            r23 = r12
            long r11 = r4.f13736b
            boolean r11 = p173i1.w.a(r13, r11)
            if (r11 == 0) goto Ld1
            r12 = r23
            goto Ld5
        Ld1:
            int r10 = r10 + 1
            goto Lb9
        Ld4:
            r12 = 0
        Ld5:
            i1.x r12 = (p173i1.x) r12
            java.lang.Object r1 = r1.f59518a
            if (r12 != 0) goto L102
            r6 = r1
            java.util.Collection r6 = (java.util.Collection) r6
            int r6 = r6.size()
            r9 = r5
        Le3:
            if (r9 >= r6) goto Lf4
            java.lang.Object r10 = r1.get(r9)
            r11 = r10
            i1.x r11 = (p173i1.x) r11
            boolean r11 = r11.f59534d
            if (r11 == 0) goto Lf1
            goto Lf5
        Lf1:
            int r9 = r9 + 1
            goto Le3
        Lf4:
            r10 = 0
        Lf5:
            r12 = r10
            i1.x r12 = (p173i1.x) r12
            if (r12 != 0) goto Lfe
            r0.z2()
            return
        Lfe:
            long r9 = r12.f59531a
            r4.f13736b = r9
        L102:
            i1.p r6 = p173i1.EnumC5059p.Main
            java.lang.String r9 = "AwaitTouchSlop.touchSlopDetector was not initialized"
            java.lang.String r10 = "AwaitTouchSlop.initialDown was not initialized"
            if (r2 != r6) goto L1b2
            boolean r6 = r12.b()
            if (r6 != 0) goto L198
            boolean r6 = Oc.c.g(r12)
            if (r6 == 0) goto L140
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r6 = r5
        L11e:
            if (r6 >= r3) goto L130
            java.lang.Object r7 = r1.get(r6)
            r8 = r7
            i1.x r8 = (p173i1.x) r8
            boolean r8 = r8.f59534d
            if (r8 == 0) goto L12d
            r11 = r7
            goto L131
        L12d:
            int r6 = r6 + 1
            goto L11e
        L130:
            r11 = 0
        L131:
            i1.x r11 = (p173i1.x) r11
            if (r11 != 0) goto L13a
            r0.z2()
            goto L1b2
        L13a:
            long r6 = r11.f59531a
            r4.f13736b = r6
            goto L1b2
        L140:
            z0.E1 r1 = p312p1.C5675o0.f67976s
            java.lang.Object r1 = p291o1.C5567i.a(r0, r1)
            p1.p1 r1 = (p312p1.p1) r1
            int r6 = r12.f59539i
            float r18 = O.S.i(r1, r6)
            O.x1 r13 = r0.f13870h0
            if (r13 == 0) goto L190
            long r14 = r12.f59533c
            long r5 = r12.f59537g
            r16 = r5
            long r5 = r13.a(r14, r16, r18)
            r13 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r13 = r13 & r5
            r15 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r1 == 0) goto L18d
            r12.a()
            i1.x r1 = r4.f13735a
            kotlin.jvm.internal.l.d(r1)
            r0.I2(r1, r12, r5)
            r0.H2(r12, r5)
            O.E$d r1 = r0.f13864b0
            if (r1 != 0) goto L186
            O.E$d r1 = new O.E$d
            r1.<init>()
            r1.f13738a = r7
            r0.f13864b0 = r1
        L186:
            long r5 = r12.f59531a
            r1.f13738a = r5
            r0.f13867e0 = r1
            goto L1b2
        L18d:
            r4.f13737c = r3
            goto L1b2
        L190:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Touch slop detector not initialized."
            r0.<init>(r1)
            throw r0
        L198:
            i1.x r1 = r4.f13735a
            if (r1 == 0) goto L1ac
            long r5 = r4.f13736b
            O.x1 r3 = r0.f13870h0
            if (r3 == 0) goto L1a6
            r0.A2(r1, r5, r3)
            goto L1b2
        L1a6:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r9)
            throw r0
        L1ac:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r10)
            throw r0
        L1b2:
            i1.p r1 = p173i1.EnumC5059p.Final
            if (r2 != r1) goto L357
            boolean r1 = r4.f13737c
            if (r1 == 0) goto L357
            boolean r1 = r12.b()
            if (r1 == 0) goto L1da
            i1.x r1 = r4.f13735a
            if (r1 == 0) goto L1d4
            long r2 = r4.f13736b
            O.x1 r4 = r0.f13870h0
            if (r4 == 0) goto L1ce
            r0.A2(r1, r2, r4)
            return
        L1ce:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r9)
            throw r0
        L1d4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r10)
            throw r0
        L1da:
            r0 = 0
            r4.f13737c = r0
            return
        L1de:
            boolean r5 = r4 instanceof O.E.b
            if (r5 == 0) goto L257
            O.E$b r4 = (O.E.b) r4
            i1.p r5 = p173i1.EnumC5059p.Final
            if (r2 == r5) goto L1ea
            goto L357
        L1ea:
            java.lang.Object r2 = r1.f59518a
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r6 = 0
        L1f4:
            if (r6 >= r5) goto L207
            java.lang.Object r7 = r2.get(r6)
            i1.x r7 = (p173i1.x) r7
            boolean r7 = r7.b()
            if (r7 == 0) goto L204
            r3 = 0
            goto L207
        L204:
            int r6 = r6 + 1
            goto L1f4
        L207:
            java.lang.Object r1 = r1.f59518a
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = 0
        L211:
            if (r5 >= r2) goto L253
            java.lang.Object r6 = r1.get(r5)
            i1.x r6 = (p173i1.x) r6
            boolean r6 = r6.f59534d
            if (r6 == 0) goto L250
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L224
            goto L253
        L224:
            if (r3 == 0) goto L357
            java.lang.Object r1 = p042bi.v.b0(r1)
            i1.x r1 = (p173i1.x) r1
            long r1 = r1.f59533c
            i1.x r3 = r4.f13733a
            kotlin.jvm.internal.l.d(r3)
            long r5 = r3.f59533c
            long r1 = U0.c.e(r1, r5)
            r2 = r1
            i1.x r1 = r4.f13733a
            if (r1 == 0) goto L248
            r5 = r2
            long r2 = r4.f13734b
            r4 = r5
            r6 = 8
            B2(r0, r1, r2, r4, r6)
            return
        L248:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "AwaitGesturePickup.initialDown was not initialized."
            r0.<init>(r1)
            throw r0
        L250:
            int r5 = r5 + 1
            goto L211
        L253:
            r0.z2()
            return
        L257:
            boolean r5 = r4 instanceof O.E.d
            if (r5 == 0) goto L349
            O.E$d r4 = (O.E.d) r4
            i1.p r5 = p173i1.EnumC5059p.Main
            if (r2 == r5) goto L263
            goto L357
        L263:
            long r5 = r4.f13738a
            java.lang.Object r2 = r1.f59518a
            r7 = r2
            java.util.Collection r7 = (java.util.Collection) r7
            int r7 = r7.size()
            r8 = 0
        L26f:
            if (r8 >= r7) goto L284
            java.lang.Object r11 = r2.get(r8)
            r12 = r11
            i1.x r12 = (p173i1.x) r12
            long r12 = r12.f59531a
            boolean r12 = p173i1.w.a(r12, r5)
            if (r12 == 0) goto L281
            goto L285
        L281:
            int r8 = r8 + 1
            goto L26f
        L284:
            r11 = 0
        L285:
            i1.x r11 = (p173i1.x) r11
            if (r11 != 0) goto L28b
            goto L357
        L28b:
            boolean r2 = Oc.c.g(r11)
            if (r2 == 0) goto L31f
            java.lang.Object r1 = r1.f59518a
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
        L29b:
            if (r3 >= r2) goto L2ac
            java.lang.Object r5 = r1.get(r3)
            r6 = r5
            i1.x r6 = (p173i1.x) r6
            boolean r6 = r6.f59534d
            if (r6 == 0) goto L2a9
            goto L2ad
        L2a9:
            int r3 = r3 + 1
            goto L29b
        L2ac:
            r5 = 0
        L2ad:
            i1.x r5 = (p173i1.x) r5
            if (r5 != 0) goto L31a
            boolean r1 = r11.b()
            if (r1 != 0) goto L30d
            boolean r1 = Oc.c.g(r11)
            if (r1 == 0) goto L30d
            Wi.v r1 = r0.G2()
            com.apple.android.music.library3.librarypin.p.c(r1, r11, r9)
            z0.E1 r1 = p312p1.C5675o0.f67976s
            java.lang.Object r1 = p291o1.C5567i.a(r0, r1)
            p1.p1 r1 = (p312p1.p1) r1
            float r1 = r1.f()
            Wi.v r2 = r0.G2()
            long r3 = Ji.e.b(r1, r1)
            long r1 = r2.c(r3)
            Wi.v r3 = r0.G2()
            java.lang.Object r3 = r3.f25150c
            j1.b r3 = (p193j1.b) r3
            j1.d r4 = r3.f59982a
            j1.a[] r5 = r4.f59990d
            r6 = 0
            p242la.C5335f0.y(r5, r6)
            r5 = 0
            r4.f59991e = r5
            j1.d r4 = r3.f59983b
            j1.a[] r7 = r4.f59990d
            p242la.C5335f0.y(r7, r6)
            r4.f59991e = r5
            r3.f59984c = r9
            Pj.h r3 = r0.F2()
            O.F$d r4 = new O.F$d
            long r1 = O.C1737a0.b(r1)
            r4.<init>(r1, r5)
            r3.e(r4)
            r0.f13862Z = r5
            goto L316
        L30d:
            Pj.h r1 = r0.F2()
            O.F$a r2 = O.F.a.f13739a
            r1.e(r2)
        L316:
            r0.z2()
            return
        L31a:
            long r0 = r5.f59531a
            r4.f13738a = r0
            return
        L31f:
            boolean r1 = r11.b()
            if (r1 == 0) goto L32f
            Pj.h r0 = r0.F2()
            O.F$a r1 = O.F.a.f13739a
            r0.e(r1)
            return
        L32f:
            long r1 = Oc.c.m(r11, r3)
            float r1 = U0.c.c(r1)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L33d
            goto L357
        L33d:
            r5 = 0
            long r1 = Oc.c.m(r11, r5)
            r0.H2(r11, r1)
            r11.a()
            return
        L349:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L34f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "currentDragState should not be null"
            r0.<init>(r1)
            throw r0
        L357:
            return
    }

    public final void x2() {
            r3 = this;
            Q.b r0 = r3.f13860X
            if (r0 == 0) goto L13
            Q.k r1 = r3.f13858V
            if (r1 == 0) goto L10
            Q.a r2 = new Q.a
            r2.<init>(r0)
            r1.a(r2)
        L10:
            r0 = 0
            r3.f13860X = r0
        L13:
            return
    }

    public abstract java.lang.Object y2(O.T.b.a r1, O.T.b r2);

    public final void z2() {
            r3 = this;
            O.E$a r0 = r3.f13863a0
            r1 = 0
            if (r0 != 0) goto Lc
            O.E$a r0 = new O.E$a
            r0.<init>(r1)
            r3.f13863a0 = r0
        Lc:
            O.E$a$a r2 = O.E.a.EnumC0136a.NotInitialized
            r0.f13731a = r2
            r0.f13732b = r1
            r3.f13867e0 = r0
            return
    }
}
