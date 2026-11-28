package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends O0.i.c implements p173i1.O, p173i1.E, O1.c {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.Object f59456L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.Object f59457M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.Object[] f59458Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public androidx.compose.ui.input.pointer.PointerInputEventHandler f59459T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Nj.J0 f59460U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p173i1.C5058o f59461V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final B0.c<i1.T.a<?>> f59462W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final B0.c f59463X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final B0.c<i1.T.a<?>> f59464Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public p173i1.C5058o f59465Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f59466a0;

    /* JADX INFO: compiled from: MusicApp */
    public final class a<R> implements p173i1.InterfaceC5046c, O1.c, kotlin.coroutines.Continuation<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p173i1.T f59467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Nj.C1709l f59468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Nj.C1709l f59469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p173i1.EnumC5059p f59470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p108ei.f f59471e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p173i1.T f59472f;

        public a(p173i1.T r1, Nj.C1709l r2) {
                r0 = this;
                r0.<init>()
                r0.f59472f = r1
                r0.f59467a = r1
                r0.f59468b = r2
                i1.p r1 = p173i1.EnumC5059p.Main
                r0.f59470d = r1
                ei.f r1 = p108ei.f.f57341a
                r0.f59471e = r1
                return
        }

        @Override // O1.c
        public final float A1(float r1) {
                r0 = this;
                i1.T r0 = r0.f59467a
                float r0 = r0.getDensity()
                float r0 = r0 * r1
                return r0
        }

        @Override // O1.c
        public final long B(float r1) {
                r0 = this;
                i1.T r0 = r0.f59467a
                long r0 = r0.B(r1)
                return r0
        }

        @Override // O1.c
        public final long C(long r1) {
                r0 = this;
                i1.T r0 = r0.f59467a
                long r0 = r0.C(r1)
                return r0
        }

        @Override // O1.c
        public final float H0(long r1) {
                r0 = this;
                i1.T r0 = r0.f59467a
                float r0 = r0.H0(r1)
                return r0
        }

        @Override // p173i1.InterfaceC5046c
        public final java.lang.Object H1(p173i1.EnumC5059p r3, p150gi.a r4) {
                r2 = this;
                Nj.l r0 = new Nj.l
                kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
                r1 = 1
                r0.<init>(r1, r4)
                r0.s()
                r2.f59470d = r3
                r2.f59469c = r0
                java.lang.Object r2 = r0.r()
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                return r2
        }

        @Override // p173i1.InterfaceC5046c
        public final java.lang.Object J(long r5, p308oi.p r7, p150gi.a r8) {
                r4 = this;
                boolean r0 = r8 instanceof p173i1.S
                if (r0 == 0) goto L13
                r0 = r8
                i1.S r0 = (p173i1.S) r0
                int r1 = r0.f59455c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f59455c = r1
                goto L18
            L13:
                i1.S r0 = new i1.S
                r0.<init>(r4, r8)
            L18:
                java.lang.Object r8 = r0.f59453a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f59455c
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                p020ai.r.b(r8)     // Catch: p173i1.C5060q -> L3c
                return r8
            L27:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L2f:
                p020ai.r.b(r8)
                r0.f59455c = r3     // Catch: p173i1.C5060q -> L3c
                java.lang.Object r4 = r4.c1(r5, r7, r0)     // Catch: p173i1.C5060q -> L3c
                if (r4 != r1) goto L3b
                return r1
            L3b:
                return r4
            L3c:
                r4 = 0
                return r4
        }

        @Override // O1.c
        public final float K(long r1) {
                r0 = this;
                i1.T r0 = r0.f59467a
                float r0 = r0.K(r1)
                return r0
        }

        @Override // p173i1.InterfaceC5046c
        public final p173i1.C5058o R0() {
                r0 = this;
                i1.T r0 = r0.f59472f
                i1.o r0 = r0.f59461V
                return r0
        }

        @Override // O1.c
        public final long U(float r1) {
                r0 = this;
                i1.T r0 = r0.f59467a
                long r0 = r0.U(r1)
                return r0
        }

        @Override // O1.c
        public final long U1(long r1) {
                r0 = this;
                i1.T r0 = r0.f59467a
                long r0 = r0.U1(r1)
                return r0
        }

        @Override // p173i1.InterfaceC5046c
        public final long a() {
                r2 = this;
                i1.T r2 = r2.f59472f
                long r0 = r2.f59466a0
                return r0
        }

        @Override // p173i1.InterfaceC5046c
        public final java.lang.Object c1(long r8, p308oi.p r10, p150gi.a r11) {
                r7 = this;
                boolean r0 = r11 instanceof p173i1.P
                if (r0 == 0) goto L13
                r0 = r11
                i1.P r0 = (p173i1.P) r0
                int r1 = r0.f59449d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f59449d = r1
                goto L18
            L13:
                i1.P r0 = new i1.P
                r0.<init>(r7, r11)
            L18:
                java.lang.Object r11 = r0.f59447b
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f59449d
                r3 = 1
                if (r2 == 0) goto L33
                if (r2 != r3) goto L2b
                Nj.J0 r7 = r0.f59446a
                p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L29
                goto L69
            L29:
                r8 = move-exception
                goto L73
            L2b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L33:
                p020ai.r.b(r11)
                r4 = 0
                int r11 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r11 > 0) goto L4c
                Nj.l r11 = r7.f59469c
                if (r11 == 0) goto L4c
                i1.q r2 = new i1.q
                r2.<init>(r8)
                ai.q$a r2 = p020ai.r.a(r2)
                r11.resumeWith(r2)
            L4c:
                i1.T r11 = r7.f59472f
                Nj.G r11 = r11.f2()
                i1.Q r2 = new i1.Q
                r4 = 0
                r2.<init>(r8, r7, r4)
                r8 = 3
                Nj.J0 r8 = Nj.C1699g.c(r11, r4, r4, r2, r8)
                r0.f59446a = r8     // Catch: java.lang.Throwable -> L6f
                r0.f59449d = r3     // Catch: java.lang.Throwable -> L6f
                java.lang.Object r11 = r10.invoke(r7, r0)     // Catch: java.lang.Throwable -> L6f
                if (r11 != r1) goto L68
                return r1
            L68:
                r7 = r8
            L69:
                i1.d r8 = p173i1.C5047d.f59478b
                r7.a(r8)
                return r11
            L6f:
                r7 = move-exception
                r6 = r8
                r8 = r7
                r7 = r6
            L73:
                i1.d r9 = p173i1.C5047d.f59478b
                r7.a(r9)
                throw r8
        }

        @Override // kotlin.coroutines.Continuation
        public final p108ei.e getContext() {
                r0 = this;
                ei.f r0 = r0.f59471e
                return r0
        }

        @Override // O1.c
        public final float getDensity() {
                r0 = this;
                i1.T r0 = r0.f59467a
                float r0 = r0.getDensity()
                return r0
        }

        @Override // p173i1.InterfaceC5046c
        public final p312p1.p1 getViewConfiguration() {
                r0 = this;
                i1.T r0 = r0.f59472f
                r0.getClass()
                o1.E r0 = p291o1.C5571k.g(r0)
                p1.p1 r0 = r0.f66485d0
                return r0
        }

        @Override // O1.c
        public final float q1(int r1) {
                r0 = this;
                i1.T r0 = r0.f59467a
                float r0 = r0.q1(r1)
                return r0
        }

        @Override // O1.c
        public final float r1(float r1) {
                r0 = this;
                i1.T r0 = r0.f59467a
                float r0 = r0.getDensity()
                float r1 = r1 / r0
                return r1
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(java.lang.Object r3) {
                r2 = this;
                i1.T r0 = r2.f59472f
                B0.c r1 = r0.f59463X
                monitor-enter(r1)
                B0.c<i1.T$a<?>> r0 = r0.f59462W     // Catch: java.lang.Throwable -> L13
                r0.s(r2)     // Catch: java.lang.Throwable -> L13
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L13
                monitor-exit(r1)
                Nj.l r2 = r2.f59468b
                r2.resumeWith(r3)
                return
            L13:
                r2 = move-exception
                monitor-exit(r1)
                throw r2
        }

        @Override // p173i1.InterfaceC5046c
        public final long s0() {
                r9 = this;
                i1.T r9 = r9.f59472f
                r9.getClass()
                o1.E r0 = p291o1.C5571k.g(r9)
                p1.p1 r0 = r0.f66485d0
                long r0 = r0.e()
                long r0 = r9.U1(r0)
                long r2 = r9.f59466a0
                r9 = 32
                long r4 = r0 >> r9
                int r4 = (int) r4
                float r4 = java.lang.Float.intBitsToFloat(r4)
                long r5 = r2 >> r9
                int r5 = (int) r5
                float r5 = (float) r5
                float r4 = r4 - r5
                r5 = 0
                float r4 = java.lang.Math.max(r5, r4)
                r6 = 1073741824(0x40000000, float:2.0)
                float r4 = r4 / r6
                r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r7
                int r0 = (int) r0
                float r0 = java.lang.Float.intBitsToFloat(r0)
                long r1 = r2 & r7
                int r1 = (int) r1
                float r1 = (float) r1
                float r0 = r0 - r1
                float r0 = java.lang.Math.max(r5, r0)
                float r0 = r0 / r6
                int r1 = java.lang.Float.floatToRawIntBits(r4)
                long r1 = (long) r1
                int r0 = java.lang.Float.floatToRawIntBits(r0)
                long r3 = (long) r0
                long r0 = r1 << r9
                long r2 = r3 & r7
                long r0 = r0 | r2
                return r0
        }

        @Override // O1.c
        public final int x0(float r1) {
                r0 = this;
                i1.T r0 = r0.f59467a
                int r0 = r0.x0(r1)
                return r0
        }

        @Override // O1.c
        public final float y1() {
                r0 = this;
                i1.T r0 = r0.f59467a
                float r0 = r0.y1()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59473a = null;

        static {
                i1.p[] r0 = p173i1.EnumC5059p.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                i1.p r1 = p173i1.EnumC5059p.Initial     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                i1.p r1 = p173i1.EnumC5059p.Final     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                i1.p r1 = p173i1.EnumC5059p.Main     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                i1.T.b.f59473a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i1.T.a<R> f59474a;

        public c(i1.T.a<R> r1) {
                r0 = this;
                r0.f59474a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r2) {
                r1 = this;
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                i1.T$a<R> r1 = r1.f59474a
                Nj.l r0 = r1.f59469c
                if (r0 == 0) goto Lb
                r0.q(r2)
            Lb:
                r2 = 0
                r1.f59469c = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1", f = "SuspendingPointerInputFilter.kt", l = {718, 720}, m = "invokeSuspend", v = 1)
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f59475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p173i1.T f59476b;

        public d(p173i1.T r1, kotlin.coroutines.Continuation<? super i1.T.d> r2) {
                r0 = this;
                r0.f59476b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                i1.T$d r1 = new i1.T$d
                i1.T r0 = r0.f59476b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                i1.T$d r0 = (i1.T.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f59475a
                r2 = 2
                if (r1 == 0) goto L19
                r3 = 1
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                goto L2c
            L19:
                p020ai.r.b(r4)
                i1.T r4 = r3.f59476b
                r4.getClass()
                androidx.compose.ui.input.pointer.PointerInputEventHandler r1 = r4.f59459T
                r3.f59475a = r2
                java.lang.Object r3 = r1.invoke(r4, r3)
                if (r3 != r0) goto L2c
                return r0
            L2c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public T(java.lang.Object r1, java.lang.Object r2, java.lang.Object[] r3, androidx.compose.ui.input.pointer.PointerInputEventHandler r4) {
            r0 = this;
            r0.<init>()
            r0.f59456L = r1
            r0.f59457M = r2
            r0.f59458Q = r3
            r0.f59459T = r4
            i1.o r1 = p173i1.M.f59444a
            r0.f59461V = r1
            B0.c r1 = new B0.c
            r2 = 16
            i1.T$a[] r3 = new i1.T.a[r2]
            r4 = 0
            r1.<init>(r4, r3)
            r0.f59462W = r1
            r0.f59463X = r1
            B0.c r1 = new B0.c
            i1.T$a[] r2 = new i1.T.a[r2]
            r1.<init>(r4, r2)
            r0.f59464Y = r1
            r1 = 0
            r0.f59466a0 = r1
            return
    }

    @Override // p173i1.E
    public final <R> java.lang.Object F0(p308oi.p<? super p173i1.InterfaceC5046c, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super R> r5) {
            r3 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r5 = com.apple.android.music.library3.W.c(r5)
            r1 = 1
            r0.<init>(r1, r5)
            r0.s()
            i1.T$a r5 = new i1.T$a
            r5.<init>(r3, r0)
            B0.c r1 = r3.f59463X
            monitor-enter(r1)
            B0.c<i1.T$a<?>> r3 = r3.f59462W     // Catch: java.lang.Throwable -> L3c
            r3.e(r5)     // Catch: java.lang.Throwable -> L3c
            ei.g r3 = new ei.g     // Catch: java.lang.Throwable -> L3c
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.b(r5, r5, r4)     // Catch: java.lang.Throwable -> L3c
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)     // Catch: java.lang.Throwable -> L3c
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED     // Catch: java.lang.Throwable -> L3c
            r3.<init>(r4, r2)     // Catch: java.lang.Throwable -> L3c
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3c
            r3.resumeWith(r4)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r1)
            i1.T$c r3 = new i1.T$c
            r3.<init>(r5)
            r0.u(r3)
            java.lang.Object r3 = r0.r()
            return r3
        L3c:
            r3 = move-exception
            monitor-exit(r1)
            throw r3
    }

    @Override // p173i1.O
    public final void M0() {
            r4 = this;
            Nj.J0 r0 = r4.f59460U
            if (r0 == 0) goto L12
            i1.D r1 = new i1.D
            java.lang.String r2 = "Pointer input was reset"
            r3 = 2
            r1.<init>(r2, r3)
            r0.Q(r1)
            r0 = 0
            r4.f59460U = r0
        L12:
            return
    }

    @Override // p291o1.D0
    public final void W1() {
            r0 = this;
            r0.M0()
            return
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            o1.E r0 = p291o1.C5571k.g(r0)
            O1.c r0 = r0.f66481b0
            float r0 = r0.getDensity()
            return r0
    }

    @Override // p173i1.E
    public final p312p1.p1 getViewConfiguration() {
            r0 = this;
            o1.E r0 = p291o1.C5571k.g(r0)
            p1.p1 r0 = r0.f66485d0
            return r0
    }

    @Override // O0.i.c
    public final void k2() {
            r0 = this;
            r0.M0()
            return
    }

    @Override // p291o1.D0
    public final void m1() {
            r24 = this;
            r0 = r24
            i1.o r1 = r0.f59465Z
            if (r1 != 0) goto L8
            goto L77
        L8:
            java.lang.Object r1 = r1.f59518a
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
            r4 = r3
        L13:
            if (r4 >= r2) goto L77
            java.lang.Object r5 = r1.get(r4)
            i1.x r5 = (p173i1.x) r5
            boolean r5 = r5.f59534d
            if (r5 == 0) goto L74
            java.util.ArrayList r2 = new java.util.ArrayList
            int r4 = r1.size()
            r2.<init>(r4)
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
        L2f:
            if (r3 >= r4) goto L5a
            java.lang.Object r5 = r1.get(r3)
            i1.x r5 = (p173i1.x) r5
            long r7 = r5.f59531a
            i1.x r6 = new i1.x
            boolean r9 = r5.f59534d
            int r10 = r5.f59539i
            r19 = r9
            r21 = r10
            long r9 = r5.f59532b
            long r11 = r5.f59533c
            r13 = 0
            float r14 = r5.f59535e
            r22 = 0
            r15 = r9
            r17 = r11
            r20 = r19
            r6.<init>(r7, r9, r11, r13, r14, r15, r17, r19, r20, r21, r22)
            r2.add(r6)
            int r3 = r3 + 1
            goto L2f
        L5a:
            i1.o r1 = new i1.o
            r3 = 0
            r1.<init>(r2, r3)
            r0.f59461V = r1
            i1.p r2 = p173i1.EnumC5059p.Initial
            r0.r2(r1, r2)
            i1.p r2 = p173i1.EnumC5059p.Main
            r0.r2(r1, r2)
            i1.p r2 = p173i1.EnumC5059p.Final
            r0.r2(r1, r2)
            r0.f59465Z = r3
            return
        L74:
            int r4 = r4 + 1
            goto L13
        L77:
            return
    }

    @Override // p291o1.InterfaceC5569j, p291o1.D0
    public final void p() {
            r0 = this;
            r0.M0()
            return
    }

    @Override // p291o1.D0
    public final void p0(p173i1.C5058o r4, p173i1.EnumC5059p r5, long r6) {
            r3 = this;
            r3.f59466a0 = r6
            i1.p r6 = p173i1.EnumC5059p.Initial
            if (r5 != r6) goto L8
            r3.f59461V = r4
        L8:
            Nj.J0 r6 = r3.f59460U
            r7 = 0
            if (r6 != 0) goto L1f
            Nj.G r6 = r3.f2()
            Nj.I r0 = Nj.I.UNDISPATCHED
            i1.T$d r1 = new i1.T$d
            r1.<init>(r3, r7)
            r2 = 1
            Nj.J0 r6 = Nj.C1699g.c(r6, r7, r0, r1, r2)
            r3.f59460U = r6
        L1f:
            r3.r2(r4, r5)
            java.lang.Object r5 = r4.f59518a
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            int r6 = r6.size()
            r0 = 0
        L2c:
            if (r0 >= r6) goto L3e
            java.lang.Object r1 = r5.get(r0)
            i1.x r1 = (p173i1.x) r1
            boolean r1 = Oc.c.g(r1)
            if (r1 != 0) goto L3b
            goto L3f
        L3b:
            int r0 = r0 + 1
            goto L2c
        L3e:
            r4 = r7
        L3f:
            r3.f59465Z = r4
            return
    }

    public final void r2(p173i1.C5058o r7, p173i1.EnumC5059p r8) {
            r6 = this;
            B0.c r0 = r6.f59463X
            monitor-enter(r0)
            B0.c<i1.T$a<?>> r1 = r6.f59464Y     // Catch: java.lang.Throwable -> L70
            B0.c<i1.T$a<?>> r2 = r6.f59462W     // Catch: java.lang.Throwable -> L70
            int r3 = r1.f757c     // Catch: java.lang.Throwable -> L70
            r1.f(r3, r2)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r0)
            int[] r0 = i1.T.b.f59473a     // Catch: java.lang.Throwable -> L3f
            int r1 = r8.ordinal()     // Catch: java.lang.Throwable -> L3f
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L3f
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L47
            r3 = 2
            if (r0 == r3) goto L47
            r3 = 3
            if (r0 != r3) goto L41
            B0.c<i1.T$a<?>> r0 = r6.f59464Y     // Catch: java.lang.Throwable -> L3f
            int r3 = r0.f757c     // Catch: java.lang.Throwable -> L3f
            int r3 = r3 - r2
            T[] r0 = r0.f755a     // Catch: java.lang.Throwable -> L3f
            int r2 = r0.length     // Catch: java.lang.Throwable -> L3f
            if (r3 >= r2) goto L64
        L29:
            if (r3 < 0) goto L64
            r2 = r0[r3]     // Catch: java.lang.Throwable -> L3f
            i1.T$a r2 = (i1.T.a) r2     // Catch: java.lang.Throwable -> L3f
            i1.p r4 = r2.f59470d     // Catch: java.lang.Throwable -> L3f
            if (r8 != r4) goto L3c
            Nj.l r4 = r2.f59469c     // Catch: java.lang.Throwable -> L3f
            if (r4 == 0) goto L3c
            r2.f59469c = r1     // Catch: java.lang.Throwable -> L3f
            r4.resumeWith(r7)     // Catch: java.lang.Throwable -> L3f
        L3c:
            int r3 = r3 + (-1)
            goto L29
        L3f:
            r7 = move-exception
            goto L6a
        L41:
            ai.n r7 = new ai.n     // Catch: java.lang.Throwable -> L3f
            r7.<init>()     // Catch: java.lang.Throwable -> L3f
            throw r7     // Catch: java.lang.Throwable -> L3f
        L47:
            B0.c<i1.T$a<?>> r0 = r6.f59464Y     // Catch: java.lang.Throwable -> L3f
            T[] r2 = r0.f755a     // Catch: java.lang.Throwable -> L3f
            int r0 = r0.f757c     // Catch: java.lang.Throwable -> L3f
            r3 = 0
        L4e:
            if (r3 >= r0) goto L64
            r4 = r2[r3]     // Catch: java.lang.Throwable -> L3f
            i1.T$a r4 = (i1.T.a) r4     // Catch: java.lang.Throwable -> L3f
            i1.p r5 = r4.f59470d     // Catch: java.lang.Throwable -> L3f
            if (r8 != r5) goto L61
            Nj.l r5 = r4.f59469c     // Catch: java.lang.Throwable -> L3f
            if (r5 == 0) goto L61
            r4.f59469c = r1     // Catch: java.lang.Throwable -> L3f
            r5.resumeWith(r7)     // Catch: java.lang.Throwable -> L3f
        L61:
            int r3 = r3 + 1
            goto L4e
        L64:
            B0.c<i1.T$a<?>> r6 = r6.f59464Y
            r6.o()
            return
        L6a:
            B0.c<i1.T$a<?>> r6 = r6.f59464Y
            r6.o()
            throw r7
        L70:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            o1.E r0 = p291o1.C5571k.g(r0)
            O1.c r0 = r0.f66481b0
            float r0 = r0.y1()
            return r0
    }
}
