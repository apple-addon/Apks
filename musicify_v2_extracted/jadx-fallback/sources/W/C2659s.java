package W;

/* JADX INFO: renamed from: W.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2659s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final long f24578s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f24579t = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.G f24580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.I f24581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N5.P f24582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I.C1250l0 f24583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I.C1250l0 f24584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I.C1250l0 f24585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f24586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C0 f24587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.C0 f24588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C0 f24589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f24590k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f24591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Y0.e f24592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I.C1231c<O1.j, I.C1257p> f24593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final I.C1231c<java.lang.Float, I.C1255o> f24594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p506z0.C0 f24595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f24596r;

    /* JADX INFO: renamed from: W.s$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1", f = "LazyLayoutItemAnimation.kt", l = {171}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ W.C2659s f24598b;

        public a(W.C2659s r1, kotlin.coroutines.Continuation<? super W.C2659s.a> r2) {
                r0 = this;
                r0.f24598b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                W.s$a r1 = new W.s$a
                W.s r0 = r0.f24598b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                W.s$a r0 = (W.C2659s.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f24597a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2c
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                W.s r5 = r4.f24598b
                I.c<java.lang.Float, I.o> r5 = r5.f24594p
                java.lang.Float r1 = new java.lang.Float
                r3 = 1065353216(0x3f800000, float:1.0)
                r1.<init>(r3)
                r4.f24597a = r2
                java.lang.Object r4 = r5.e(r1, r4)
                if (r4 != r0) goto L2c
                return r0
            L2c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: W.s$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2", f = "LazyLayoutItemAnimation.kt", l = {183, 185}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f24600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ W.C2659s f24601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ I.C1250l0 f24602d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Y0.e f24603e;

        public b(boolean r1, W.C2659s r2, I.C1250l0 r3, Y0.e r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f24600b = r1
                r0.f24601c = r2
                r0.f24602d = r3
                r0.f24603e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                W.s$b r0 = new W.s$b
                boolean r1 = r6.f24600b
                W.s r2 = r6.f24601c
                I.l0 r3 = r6.f24602d
                Y0.e r4 = r6.f24603e
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                W.s$b r0 = (W.C2659s.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                r1 = 0
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r12.f24599a
                r3 = 2
                r4 = 1
                W.s r5 = r12.f24601c
                if (r2 == 0) goto L22
                if (r2 == r4) goto L1e
                if (r2 != r3) goto L16
                p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L13
                goto L57
            L13:
                r0 = move-exception
                r12 = r0
                goto L61
            L16:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1e:
                p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L13
                goto L3a
            L22:
                p020ai.r.b(r13)
                boolean r13 = r12.f24600b     // Catch: java.lang.Throwable -> L13
                if (r13 == 0) goto L3a
                I.c<java.lang.Float, I.o> r13 = r5.f24594p     // Catch: java.lang.Throwable -> L13
                java.lang.Float r2 = new java.lang.Float     // Catch: java.lang.Throwable -> L13
                r6 = 0
                r2.<init>(r6)     // Catch: java.lang.Throwable -> L13
                r12.f24599a = r4     // Catch: java.lang.Throwable -> L13
                java.lang.Object r13 = r13.e(r2, r12)     // Catch: java.lang.Throwable -> L13
                if (r13 != r0) goto L3a
                goto L56
            L3a:
                I.c<java.lang.Float, I.o> r6 = r5.f24594p     // Catch: java.lang.Throwable -> L13
                java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L13
                r13 = 1065353216(0x3f800000, float:1.0)
                r7.<init>(r13)     // Catch: java.lang.Throwable -> L13
                I.l0 r8 = r12.f24602d     // Catch: java.lang.Throwable -> L13
                Y0.e r13 = r12.f24603e     // Catch: java.lang.Throwable -> L13
                W.t r9 = new W.t     // Catch: java.lang.Throwable -> L13
                r9.<init>(r13, r1, r5)     // Catch: java.lang.Throwable -> L13
                r12.f24599a = r3     // Catch: java.lang.Throwable -> L13
                r11 = 4
                r10 = r12
                java.lang.Object r13 = I.C1231c.c(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L13
                if (r13 != r0) goto L57
            L56:
                return r0
            L57:
                I.j r13 = (I.C1245j) r13     // Catch: java.lang.Throwable -> L13
                int r12 = W.C2659s.f24579t
                r5.d(r1)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L61:
                int r13 = W.C2659s.f24579t
                r5.d(r1)
                throw r12
        }
    }

    /* JADX INFO: renamed from: W.s$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$1", f = "LazyLayoutItemAnimation.kt", l = {218}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ W.C2659s f24605b;

        public c(W.C2659s r1, kotlin.coroutines.Continuation<? super W.C2659s.c> r2) {
                r0 = this;
                r0.f24605b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                W.s$c r1 = new W.s$c
                W.s r0 = r0.f24605b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                W.s$c r0 = (W.C2659s.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f24604a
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
                W.s r4 = r3.f24605b
                I.c<O1.j, I.p> r4 = r4.f24593o
                r3.f24604a = r2
                java.lang.Object r3 = r4.f(r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: W.s$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$2", f = "LazyLayoutItemAnimation.kt", l = {222}, m = "invokeSuspend", v = 1)
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ W.C2659s f24607b;

        public d(W.C2659s r1, kotlin.coroutines.Continuation<? super W.C2659s.d> r2) {
                r0 = this;
                r0.f24607b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                W.s$d r1 = new W.s$d
                W.s r0 = r0.f24607b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                W.s$d r0 = (W.C2659s.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f24606a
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
                W.s r4 = r3.f24607b
                I.c<java.lang.Float, I.o> r4 = r4.f24594p
                r3.f24606a = r2
                java.lang.Object r3 = r4.f(r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: W.s$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$3", f = "LazyLayoutItemAnimation.kt", l = {226}, m = "invokeSuspend", v = 1)
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ W.C2659s f24609b;

        public e(W.C2659s r1, kotlin.coroutines.Continuation<? super W.C2659s.e> r2) {
                r0 = this;
                r0.f24609b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                W.s$e r1 = new W.s$e
                W.s r0 = r0.f24609b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                W.s$e r0 = (W.C2659s.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f24608a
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
                W.s r4 = r3.f24609b
                I.c<java.lang.Float, I.o> r4 = r4.f24594p
                r3.f24608a = r2
                java.lang.Object r3 = r4.f(r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            r0 = 2147483647(0x7fffffff, float:NaN)
            long r0 = (long) r0
            r2 = 32
            long r2 = r0 << r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            W.C2659s.f24578s = r0
            return
    }

    public C2659s(Nj.G r7, V0.I r8, N5.P r9) {
            r6 = this;
            r6.<init>()
            r6.f24580a = r7
            r6.f24581b = r8
            r6.f24582c = r9
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            z0.C0 r9 = C4.f.h(r7)
            r6.f24587h = r9
            z0.C0 r9 = C4.f.h(r7)
            r6.f24588i = r9
            z0.C0 r9 = C4.f.h(r7)
            r6.f24589j = r9
            z0.C0 r7 = C4.f.h(r7)
            r6.f24590k = r7
            long r0 = W.C2659s.f24578s
            r6.l = r0
            r2 = 0
            r6.f24591m = r2
            r7 = 0
            if (r8 == 0) goto L33
            Y0.e r8 = r8.c()
            goto L34
        L33:
            r8 = r7
        L34:
            r6.f24592n = r8
            I.c r8 = new I.c
            O1.j r9 = new O1.j
            r9.<init>(r2)
            I.T0 r4 = I.i1.f6774g
            r5 = 12
            r8.<init>(r9, r4, r7, r5)
            r6.f24593o = r8
            I.c r8 = new I.c
            r9 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            I.T0 r4 = I.i1.f6768a
            r8.<init>(r9, r4, r7, r5)
            r6.f24594p = r8
            O1.j r7 = new O1.j
            r7.<init>(r2)
            z0.C0 r7 = C4.f.h(r7)
            r6.f24595q = r7
            r6.f24596r = r0
            return
    }

    public final void a() {
            r9 = this;
            Y0.e r4 = r9.f24592n
            I.l0 r3 = r9.f24583d
            z0.C0 r0 = r9.f24588i
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            Nj.G r6 = r9.f24580a
            r7 = 3
            r8 = 0
            if (r0 != 0) goto L1a
            if (r3 == 0) goto L1a
            if (r4 != 0) goto L1c
        L1a:
            r2 = r9
            goto L37
        L1c:
            r0 = 1
            r9.d(r0)
            boolean r0 = r9.b()
            r1 = r0 ^ 1
            if (r0 != 0) goto L2c
            r0 = 0
            r4.h(r0)
        L2c:
            W.s$b r0 = new W.s$b
            r5 = 0
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            Nj.C1699g.c(r6, r8, r8, r0, r7)
            return
        L37:
            boolean r9 = r2.b()
            if (r9 == 0) goto L4c
            if (r4 == 0) goto L44
            r9 = 1065353216(0x3f800000, float:1.0)
            r4.h(r9)
        L44:
            W.s$a r9 = new W.s$a
            r9.<init>(r2, r8)
            Nj.C1699g.c(r6, r8, r8, r9, r7)
        L4c:
            return
    }

    public final boolean b() {
            r0 = this;
            z0.C0 r0 = r0.f24589j
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final void c() {
            r5 = this;
            z0.C0 r0 = r5.f24587h
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            Nj.G r1 = r5.f24580a
            r2 = 3
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L1e
            r5.f(r4)
            W.s$c r0 = new W.s$c
            r0.<init>(r5, r3)
            Nj.C1699g.c(r1, r3, r3, r0, r2)
        L1e:
            z0.C0 r0 = r5.f24588i
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L37
            r5.d(r4)
            W.s$d r0 = new W.s$d
            r0.<init>(r5, r3)
            Nj.C1699g.c(r1, r3, r3, r0, r2)
        L37:
            boolean r0 = r5.b()
            if (r0 == 0) goto L48
            r5.e(r4)
            W.s$e r0 = new W.s$e
            r0.<init>(r5, r3)
            Nj.C1699g.c(r1, r3, r3, r0, r2)
        L48:
            r5.f24586g = r4
            r0 = 0
            r5.g(r0)
            long r0 = W.C2659s.f24578s
            r5.l = r0
            Y0.e r0 = r5.f24592n
            if (r0 == 0) goto L5e
            V0.I r1 = r5.f24581b
            if (r1 == 0) goto L5e
            r1.a(r0)
        L5e:
            r5.f24592n = r3
            r5.f24583d = r3
            r5.f24585f = r3
            r5.f24584e = r3
            return
    }

    public final void d(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f24588i
            r0.setValue(r1)
            return
    }

    public final void e(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f24589j
            r0.setValue(r1)
            return
    }

    public final void f(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f24587h
            r0.setValue(r1)
            return
    }

    public final void g(long r2) {
            r1 = this;
            O1.j r0 = new O1.j
            r0.<init>(r2)
            z0.C0 r1 = r1.f24595q
            r1.setValue(r0)
            return
    }
}
