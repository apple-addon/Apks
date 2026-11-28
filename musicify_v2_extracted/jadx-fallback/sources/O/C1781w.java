package O;

/* JADX INFO: renamed from: O.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1781w extends O0.i.c implements p291o1.InterfaceC5565h, p291o1.A {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public O.D0 f14276L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final O.m1 f14277M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f14278Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public X.C2689p f14279T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final F7.m f14280U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final O.C1773s f14281V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f14282W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f14283X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f14284Y;

    /* JADX INFO: renamed from: O.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y.h.a.C0285a f14285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Nj.C1709l f14286b;

        public a(Y.h.a.C0285a r1, Nj.C1709l r2) {
                r0 = this;
                r0.<init>()
                r0.f14285a = r1
                r0.f14286b = r2
                return
        }

        public final java.lang.String toString() {
                r5 = this;
                Nj.l r0 = r5.f14286b
                Nj.F$a r1 = Nj.F.f13563b
                ei.e r2 = r0.f13641e
                ei.e$a r1 = r2.get(r1)
                Nj.F r1 = (Nj.F) r1
                if (r1 == 0) goto L11
                java.lang.String r1 = r1.f13564a
                goto L12
            L11:
                r1 = 0
            L12:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "Request@"
                r2.<init>(r3)
                int r3 = r5.hashCode()
                r4 = 16
                Gj.C1149a.h(r4)
                java.lang.String r3 = java.lang.Integer.toString(r3, r4)
                java.lang.String r4 = "toString(...)"
                kotlin.jvm.internal.l.f(r3, r4)
                r2.append(r3)
                if (r1 == 0) goto L3a
                java.lang.String r3 = "["
                java.lang.String r4 = "]("
                java.lang.String r1 = F9.j.c(r3, r1, r4)
                if (r1 != 0) goto L3c
            L3a:
                java.lang.String r1 = "("
            L3c:
                r2.append(r1)
                java.lang.String r1 = "currentBounds()="
                r2.append(r1)
                Y.h$a$a r5 = r5.f14285a
                java.lang.Object r5 = r5.invoke()
                r2.append(r5)
                java.lang.String r5 = ", continuation="
                r2.append(r5)
                r2.append(r0)
                r5 = 41
                r2.append(r5)
                java.lang.String r5 = r2.toString()
                return r5
        }
    }

    /* JADX INFO: renamed from: O.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14287a = null;

        static {
                O.D0[] r0 = O.D0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O.D0 r1 = O.D0.Vertical     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                O.D0 r1 = O.D0.Horizontal     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                O.C1781w.b.f14287a = r0
                return
        }
    }

    /* JADX INFO: renamed from: O.w$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", l = {282}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f14289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O.C1781w f14290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ O.B1 f14291d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ O.InterfaceC1775t f14292e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f14293f;

        /* JADX INFO: renamed from: O.w$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", l = {289}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<O.B0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f14294a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f14295b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ O.B1 f14296c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ O.C1781w f14297d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ O.InterfaceC1775t f14298e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ long f14299f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ Nj.InterfaceC1721r0 f14300g;

            public a(O.B1 r1, O.C1781w r2, O.InterfaceC1775t r3, long r4, Nj.InterfaceC1721r0 r6, kotlin.coroutines.Continuation<? super O.C1781w.c.a> r7) {
                    r0 = this;
                    r0.f14296c = r1
                    r0.f14297d = r2
                    r0.f14298e = r3
                    r0.f14299f = r4
                    r0.f14300g = r6
                    r1 = 2
                    r0.<init>(r1, r7)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                    r8 = this;
                    O.w$c$a r0 = new O.w$c$a
                    long r4 = r8.f14299f
                    Nj.r0 r6 = r8.f14300g
                    O.B1 r1 = r8.f14296c
                    O.w r2 = r8.f14297d
                    O.t r3 = r8.f14298e
                    r7 = r10
                    r0.<init>(r1, r2, r3, r4, r6, r7)
                    r0.f14295b = r9
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(O.B0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    O.B0 r1 = (O.B0) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    O.w$c$a r0 = (O.C1781w.c.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f14294a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r8)
                    goto L40
                Ld:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L15:
                    p020ai.r.b(r8)
                    java.lang.Object r8 = r7.f14295b
                    O.B0 r8 = (O.B0) r8
                    O.w r1 = r7.f14297d
                    O.t r3 = r7.f14298e
                    long r4 = r7.f14299f
                    float r4 = O.C1781w.r2(r1, r3, r4)
                    O.B1 r5 = r7.f14296c
                    r5.f13711e = r4
                    O.x r4 = new O.x
                    Nj.r0 r6 = r7.f14300g
                    r4.<init>(r1, r5, r6, r8)
                    O.y r8 = new O.y
                    r6 = 0
                    r8.<init>(r1, r5, r3, r6)
                    r7.f14294a = r2
                    java.lang.Object r7 = r5.a(r4, r8, r7)
                    if (r7 != r0) goto L40
                    return r0
                L40:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public c(O.C1781w r1, O.B1 r2, O.InterfaceC1775t r3, long r4, kotlin.coroutines.Continuation<? super O.C1781w.c> r6) {
                r0 = this;
                r0.f14290c = r1
                r0.f14291d = r2
                r0.f14292e = r3
                r0.f14293f = r4
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                O.w$c r0 = new O.w$c
                O.t r3 = r7.f14292e
                long r4 = r7.f14293f
                O.w r1 = r7.f14290c
                O.B1 r2 = r7.f14291d
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r6)
                r0.f14289b = r8
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O.w$c r0 = (O.C1781w.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f14288a
                O.w r4 = r13.f14290c
                r10 = 1
                r11 = 0
                r12 = 0
                if (r1 == 0) goto L20
                if (r1 != r10) goto L18
                p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                goto L4a
            L11:
                r0 = move-exception
                r13 = r0
                goto L5c
            L14:
                r0 = move-exception
                r13 = r0
                r12 = r13
                goto L5b
            L18:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L20:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.f14289b
                Nj.G r14 = (Nj.G) r14
                ei.e r14 = r14.getCoroutineContext()
                Nj.r0 r8 = Nj.C1727u0.k(r14)
                r4.f14284Y = r10     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                O.m1 r14 = r4.f14277M     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                K.O0 r1 = K.O0.Default     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                O.w$c$a r2 = new O.w$c$a     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                O.B1 r3 = r13.f14291d     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                O.t r5 = r13.f14292e     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                long r6 = r13.f14293f     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                r9 = 0
                r2.<init>(r3, r4, r5, r6, r8, r9)     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                r13.f14288a = r10     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                java.lang.Object r13 = r14.f(r1, r2, r13)     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                if (r13 != r0) goto L4a
                return r0
            L4a:
                O.s r13 = r4.f14281V     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                r13.b()     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L14
                r4.f14284Y = r11
                O.s r13 = r4.f14281V
                r13.a(r12)
                r4.f14282W = r11
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            L5b:
                throw r12     // Catch: java.lang.Throwable -> L11
            L5c:
                r4.f14284Y = r11
                O.s r14 = r4.f14281V
                r14.a(r12)
                r4.f14282W = r11
                throw r13
        }
    }

    public C1781w(O.D0 r1, O.m1 r2, boolean r3, X.C2689p r4, F7.m r5) {
            r0 = this;
            r0.<init>()
            r0.f14276L = r1
            r0.f14277M = r2
            r0.f14278Q = r3
            r0.f14279T = r4
            r0.f14280U = r5
            O.s r1 = new O.s
            r1.<init>()
            r0.f14281V = r1
            r1 = 0
            r0.f14283X = r1
            return
    }

    public static final float r2(O.C1781w r17, O.InterfaceC1775t r18, long r19) {
            r0 = r17
            r1 = r18
            long r2 = r0.f14283X
            r4 = 0
            boolean r2 = O1.l.b(r2, r4)
            if (r2 == 0) goto L10
            goto L96
        L10:
            O.s r2 = r0.f14281V
            B0.c<O.w$a> r2 = r2.f14231a
            int r3 = r2.f757c
            r4 = 1
            int r3 = r3 - r4
            T[] r2 = r2.f755a
            int r5 = r2.length
            r6 = 2
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r10 = 32
            if (r3 >= r5) goto L82
            r5 = 0
        L26:
            if (r3 < 0) goto L83
            r11 = r2[r3]
            O.w$a r11 = (O.C1781w.a) r11
            Y.h$a$a r11 = r11.f14285a
            java.lang.Object r11 = r11.invoke()
            U0.d r11 = (U0.d) r11
            if (r11 == 0) goto L7f
            long r12 = r11.e()
            long r14 = r0.f14283X
            long r14 = O1.m.c(r14)
            O.D0 r7 = r0.f14276L
            int[] r16 = O.C1781w.b.f14287a
            int r7 = r7.ordinal()
            r7 = r16[r7]
            if (r7 == r4) goto L66
            if (r7 != r6) goto L60
            long r12 = r12 >> r10
            int r7 = (int) r12
            float r7 = java.lang.Float.intBitsToFloat(r7)
            long r12 = r14 >> r10
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            int r7 = java.lang.Float.compare(r7, r12)
            goto L77
        L60:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L66:
            long r12 = r12 & r8
            int r7 = (int) r12
            float r7 = java.lang.Float.intBitsToFloat(r7)
            long r12 = r14 & r8
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            int r7 = java.lang.Float.compare(r7, r12)
        L77:
            if (r7 > 0) goto L7b
            r5 = r11
            goto L7f
        L7b:
            if (r5 != 0) goto L83
            r5 = r11
            goto L83
        L7f:
            int r3 = r3 + (-1)
            goto L26
        L82:
            r5 = 0
        L83:
            if (r5 != 0) goto L99
            boolean r2 = r0.f14282W
            if (r2 == 0) goto L93
            F7.m r2 = r0.f14280U
            java.lang.Object r2 = r2.invoke()
            r7 = r2
            U0.d r7 = (U0.d) r7
            goto L94
        L93:
            r7 = 0
        L94:
            if (r7 != 0) goto L98
        L96:
            r0 = 0
            return r0
        L98:
            r5 = r7
        L99:
            long r2 = r0.f14283X
            long r2 = O1.m.c(r2)
            O.D0 r0 = r0.f14276L
            int[] r7 = O.C1781w.b.f14287a
            int r0 = r0.ordinal()
            r0 = r7[r0]
            if (r0 == r4) goto Lc9
            if (r0 != r6) goto Lc3
            long r6 = r19 >> r10
            int r0 = (int) r6
            float r0 = (float) r0
            float r4 = r5.f21745a
            float r0 = r4 - r0
            float r5 = r5.f21747c
            float r5 = r5 - r4
            long r2 = r2 >> r10
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r0 = r1.a(r0, r5, r2)
            return r0
        Lc3:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lc9:
            long r6 = r19 & r8
            int r0 = (int) r6
            float r0 = (float) r0
            float r4 = r5.f21746b
            float r0 = r4 - r0
            float r5 = r5.f21748d
            float r5 = r5 - r4
            long r2 = r2 & r8
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r0 = r1.a(r0, r5, r2)
            return r0
    }

    public static boolean s2(O.C1781w r6, U0.d r7, long r8, long r10, int r12) {
            r0 = r12 & 1
            if (r0 == 0) goto L6
            long r8 = r6.f14283X
        L6:
            r2 = r8
            r8 = r12 & 2
            if (r8 == 0) goto Ld
            r10 = 0
        Ld:
            r0 = r6
            r1 = r7
            r4 = r10
            long r6 = r0.u2(r1, r2, r4)
            r8 = 32
            long r8 = r6 >> r8
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r8 = java.lang.Math.abs(r8)
            r9 = 1056964608(0x3f000000, float:0.5)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 > 0) goto L3c
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r10
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = java.lang.Math.abs(r6)
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 > 0) goto L3c
            r6 = 1
            return r6
        L3c:
            r6 = 0
            return r6
    }

    @Override // p291o1.A
    public final void f(long r15) {
            r14 = this;
            r1 = r15
            long r3 = r14.f14283X
            r14.f14283X = r1
            O.D0 r5 = r14.f14276L
            int[] r6 = O.C1781w.b.f14287a
            int r5 = r5.ordinal()
            r5 = r6[r5]
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r8 = 32
            r9 = 1
            if (r5 == r9) goto L2d
            r10 = 2
            if (r5 != r10) goto L27
            long r10 = r1 >> r8
            int r5 = (int) r10
            long r10 = r3 >> r8
            int r10 = (int) r10
            int r5 = kotlin.jvm.internal.l.h(r5, r10)
            goto L37
        L27:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L2d:
            long r10 = r1 & r6
            int r5 = (int) r10
            long r10 = r3 & r6
            int r10 = (int) r10
            int r5 = kotlin.jvm.internal.l.h(r5, r10)
        L37:
            if (r5 < 0) goto L3a
            goto L8d
        L3a:
            boolean r5 = r14.f14278Q
            if (r5 != 0) goto L5d
            O.D0 r5 = r14.f14276L
            O.D0 r10 = O.D0.Vertical
            r11 = 0
            if (r5 != r10) goto L53
            long r12 = r3 & r6
            int r5 = (int) r12
            long r1 = r1 & r6
            int r1 = (int) r1
            int r5 = r5 - r1
            long r1 = (long) r11
            long r1 = r1 << r8
            long r10 = (long) r5
        L4e:
            long r5 = r10 & r6
            long r1 = r1 | r5
        L51:
            r7 = r1
            goto L60
        L53:
            long r12 = r3 >> r8
            int r5 = (int) r12
            long r1 = r1 >> r8
            int r1 = (int) r1
            int r5 = r5 - r1
            long r1 = (long) r5
            long r1 = r1 << r8
            long r10 = (long) r11
            goto L4e
        L5d:
            r1 = 0
            goto L51
        L60:
            F7.m r1 = r14.f14280U
            java.lang.Object r1 = r1.invoke()
            U0.d r1 = (U0.d) r1
            if (r1 == 0) goto L8d
            boolean r2 = r14.f14284Y
            if (r2 != 0) goto L8d
            boolean r2 = r14.f14282W
            if (r2 != 0) goto L8d
            r6 = 2
            r2 = r3
            r4 = 0
            r0 = r14
            boolean r2 = s2(r0, r1, r2, r4, r6)
            if (r2 == 0) goto L8d
            r6 = 1
            r2 = 0
            r0 = r14
            r4 = r7
            boolean r1 = s2(r0, r1, r2, r4, r6)
            if (r1 != 0) goto L8d
            r14.f14282W = r9
            r14.t2(r4)
        L8d:
            return
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void t2(long r10) {
            r9 = this;
            X.p r0 = r9.f14279T
            if (r0 != 0) goto Lc
            z0.J r0 = O.C1779v.f14272a
            java.lang.Object r0 = p291o1.C5567i.a(r9, r0)
            O.t r0 = (O.InterfaceC1775t) r0
        Lc:
            r4 = r0
            boolean r0 = r9.f14284Y
            if (r0 == 0) goto L16
            java.lang.String r0 = "launchAnimation called when previous animation was running"
            R.d.c(r0)
        L16:
            O.B1 r3 = new O.B1
            X.p r0 = r9.f14279T
            if (r0 != 0) goto L24
            z0.J r0 = O.C1779v.f14272a
            java.lang.Object r0 = p291o1.C5567i.a(r9, r0)
            O.t r0 = (O.InterfaceC1775t) r0
        L24:
            r0.getClass()
            O.t$a r0 = O.InterfaceC1775t.f14241a
            r0.getClass()
            I.l0 r0 = O.InterfaceC1775t.a.f14243b
            r3.<init>(r0)
            Nj.G r0 = r9.f2()
            Nj.I r8 = Nj.I.UNDISPATCHED
            O.w$c r1 = new O.w$c
            r7 = 0
            r2 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r7)
            r9 = 1
            r10 = 0
            Nj.C1699g.c(r0, r10, r8, r1, r9)
            return
    }

    public final long u2(U0.d r7, long r8, long r10) {
            r6 = this;
            long r8 = O1.m.c(r8)
            O.D0 r0 = r6.f14276L
            int[] r1 = O.C1781w.b.f14287a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r5 = 32
            if (r0 == r1) goto L51
            r1 = 2
            if (r0 != r1) goto L4b
            X.p r0 = r6.f14279T
            if (r0 != 0) goto L29
            z0.J r0 = O.C1779v.f14272a
            java.lang.Object r6 = p291o1.C5567i.a(r6, r0)
            r0 = r6
            O.t r0 = (O.InterfaceC1775t) r0
        L29:
            long r10 = r10 >> r5
            int r6 = (int) r10
            float r6 = (float) r6
            float r10 = r7.f21745a
            float r6 = r10 - r6
            float r7 = r7.f21747c
            float r7 = r7 - r10
            long r8 = r8 >> r5
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r6 = r0.a(r6, r7, r8)
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r6 = (long) r6
            int r8 = java.lang.Float.floatToRawIntBits(r2)
            long r8 = (long) r8
            long r6 = r6 << r5
            long r8 = r8 & r3
        L49:
            long r6 = r6 | r8
            return r6
        L4b:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L51:
            X.p r0 = r6.f14279T
            if (r0 != 0) goto L5e
            z0.J r0 = O.C1779v.f14272a
            java.lang.Object r6 = p291o1.C5567i.a(r6, r0)
            r0 = r6
            O.t r0 = (O.InterfaceC1775t) r0
        L5e:
            long r10 = r10 & r3
            int r6 = (int) r10
            float r6 = (float) r6
            float r10 = r7.f21746b
            float r6 = r10 - r6
            float r7 = r7.f21748d
            float r7 = r7 - r10
            long r8 = r8 & r3
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r6 = r0.a(r6, r7, r8)
            int r7 = java.lang.Float.floatToRawIntBits(r2)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r9 = (long) r6
            long r6 = r7 << r5
            long r8 = r9 & r3
            goto L49
    }
}
