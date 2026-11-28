package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f4025p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p413u3.a f4026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel f4027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E7.g f4028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E7.r f4029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F7.K f4030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Qj.l0 f4031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f4032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Qj.y0 f4033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Qj.l0 f4034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Qj.k0 f4035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap.KeySetView<p398t8.c, java.lang.Boolean> f4036k;
    public volatile boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Qj.C1823b f4037m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap<java.lang.String, Nj.InterfaceC1721r0> f4038n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4039o;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4040a = null;

        static {
                t8.d[] r0 = p398t8.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                t8.d r1 = p398t8.d.SERVICE_CANCEL_ALL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                t8.d r1 = p398t8.d.SERVICE_OUT_OF_STORAGE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                t8.d r1 = p398t8.d.SERVICE_PAUSED     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                t8.d r1 = p398t8.d.SERVICE_DOWNLOAD_START     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                t8.d r1 = p398t8.d.SERVICE_DOWNLOADING     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                t8.d r1 = p398t8.d.SERVICE_CONNECTED     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                t8.d r1 = p398t8.d.START     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                t8.d r1 = p398t8.d.COMPLETE     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                t8.d r1 = p398t8.d.CANCEL     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                t8.d r1 = p398t8.d.ERROR     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                F7.x.a.f4040a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$registerTrackProgress$1", f = "CollectionLibraryStateMachine.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ float f4041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ F7.x f4042b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f4043c;

        public b(F7.x r1, java.lang.String r2, kotlin.coroutines.Continuation<? super F7.x.b> r3) {
                r0 = this;
                r0.f4042b = r1
                r0.f4043c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                F7.x$b r0 = new F7.x$b
                F7.x r1 = r2.f4042b
                java.lang.String r2 = r2.f4043c
                r0.<init>(r1, r2, r4)
                java.lang.Number r3 = (java.lang.Number) r3
                float r2 = r3.floatValue()
                r0.f4041a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Float r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                float r1 = r1.floatValue()
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Float r1 = java.lang.Float.valueOf(r1)
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                F7.x$b r0 = (F7.x.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r14)
                float r14 = r13.f4041a
                F7.x r0 = r13.f4042b
                java.util.concurrent.ConcurrentHashMap<java.lang.String, Nj.r0> r1 = r0.f4038n
                java.lang.String r13 = r13.f4043c
                boolean r1 = r1.containsKey(r13)
                if (r1 != 0) goto L14
                goto L5f
            L14:
                r1 = 0
                r2 = 1065353216(0x3f800000, float:1.0)
                float r14 = p425ui.j.g(r14, r1, r2)
                r1 = 100
                float r1 = (float) r1
                float r14 = r14 * r1
                int r14 = p347qi.a.b(r14)
                float r14 = (float) r14
                r1 = 1120403456(0x42c80000, float:100.0)
                float r14 = r14 / r1
                F7.K r0 = r0.f4030e
                r0.getClass()
            L2c:
                Qj.y0 r1 = r0.f3987a
                java.lang.Object r2 = r1.getValue()
                r3 = r2
                Jj.a r3 = (Jj.a) r3
                java.lang.Object r4 = r3.get(r13)
                r5 = r4
                D7.u$a r5 = (D7.u.a) r5
                if (r5 != 0) goto L3f
                goto L59
            L3f:
                java.lang.Float r7 = java.lang.Float.valueOf(r14)
                r9 = 0
                r12 = 61
                r6 = 0
                r8 = 0
                r10 = 0
                r11 = 0
                D7.u$a r4 = D7.u.a.a(r5, r6, r7, r8, r9, r10, r11, r12)
                boolean r5 = kotlin.jvm.internal.l.c(r4, r5)
                if (r5 == 0) goto L55
                goto L59
            L55:
                Jj.a r3 = r3.S(r13, r4)
            L59:
                boolean r1 = r1.compareAndSet(r2, r3)
                if (r1 == 0) goto L2c
            L5f:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    public x(p413u3.a r5, com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r6) {
            r4 = this;
            r4.<init>()
            r4.f4026a = r5
            r4.f4027b = r6
            E7.g r6 = E7.g.f3220a
            r4.f4028c = r6
            E7.r r6 = new E7.r
            F7.y r0 = new F7.y
            r1 = 0
            r0.<init>(r4, r1)
            F7.r r2 = new F7.r
            r3 = 0
            r2.<init>(r4, r3)
            r6.<init>(r5, r0, r2)
            r4.f4029d = r6
            F7.K r5 = new F7.K
            r5.<init>()
            r4.f4030e = r5
            Qj.l0 r5 = r5.f3988b
            r4.f4031f = r5
            boolean r5 = com.apple.android.music.download.controller.a.m()
            r4.f4032g = r5
            B7.i r5 = new B7.i
            r0 = 0
            r5.<init>(r0)
            Qj.y0 r5 = Qj.z0.a(r5)
            r4.f4033h = r5
            Qj.l0 r5 = com.apple.android.music.library3.Q0.f(r5)
            r4.f4034i = r5
            Qj.k0 r5 = r6.f3249e
            r4.f4035j = r5
            java.util.concurrent.ConcurrentHashMap$KeySetView r5 = java.util.concurrent.ConcurrentHashMap.newKeySet()
            r4.f4036k = r5
            F7.A r5 = new F7.A
            r5.<init>(r4, r1)
            Qj.b r5 = com.apple.android.music.library3.Q0.h(r5)
            r4.f4037m = r5
            java.util.concurrent.ConcurrentHashMap r5 = new java.util.concurrent.ConcurrentHashMap
            r5.<init>()
            r4.f4038n = r5
            return
    }

    public final boolean a(D7.d r14) {
            r13 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r14, r0)
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L10d
            Qj.l0 r0 = r13.f4034i
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r0 = r0.getValue()
            B7.i r0 = (B7.i) r0
            B7.h r0 = r0.f960b
            r1 = 0
            r2 = r1
        L21:
            Qj.y0 r3 = r13.f4033h
            java.lang.Object r4 = r3.getValue()
            r5 = r4
            B7.i r5 = (B7.i) r5
            D7.d r6 = r5.f962d
            if (r6 == 0) goto L30
            goto Ldf
        L30:
            E7.g r6 = E7.g.f3220a
            r6.getClass()
            java.lang.String r6 = "current"
            kotlin.jvm.internal.l.g(r0, r6)
            D7.d$a r6 = D7.d.a.f2681a
            boolean r6 = r14.equals(r6)
            if (r6 == 0) goto L52
            B7.h$e r6 = B7.h.e.f958a
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L4f
            B7.h$c r6 = B7.h.c.f956a
        L4c:
            r8 = r6
            goto Ldd
        L4f:
            r8 = r1
            goto Ldd
        L52:
            D7.d$d r6 = D7.d.C0028d.f2684a
            boolean r6 = r14.equals(r6)
            if (r6 == 0) goto L8d
            B7.h$c r6 = B7.h.c.f956a
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L8a
            B7.h$a r6 = B7.h.a.f954a
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L8a
            B7.h$b r6 = B7.h.b.f955a
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L73
            goto L8a
        L73:
            B7.h$e r6 = B7.h.e.f958a
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L4f
            B7.h$d r6 = B7.h.d.f957a
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L84
            goto L4f
        L84:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        L8a:
            B7.h$d r6 = B7.h.d.f957a
            goto L4c
        L8d:
            D7.d$b r6 = D7.d.b.f2682a
            boolean r6 = r14.equals(r6)
            if (r6 == 0) goto La0
            B7.h$c r6 = B7.h.c.f956a
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L4f
            B7.h$b r6 = B7.h.b.f955a
            goto L4c
        La0:
            D7.d$c r6 = D7.d.c.f2683a
            boolean r6 = r14.equals(r6)
            if (r6 == 0) goto L107
            B7.h$a r6 = B7.h.a.f954a
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto Ld9
            B7.h$b r6 = B7.h.b.f955a
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto Lb9
            goto Ld9
        Lb9:
            B7.h$e r6 = B7.h.e.f958a
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L4f
            B7.h$c r6 = B7.h.c.f956a
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L4f
            B7.h$d r6 = B7.h.d.f957a
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto Ld3
            goto L4f
        Ld3:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        Ld9:
            B7.h$c r6 = B7.h.c.f956a
            goto L4c
        Ldd:
            if (r8 != 0) goto Le2
        Ldf:
            r6 = 0
            r9 = r14
            goto Lef
        Le2:
            r10 = 0
            r11 = 0
            r6 = 0
            r7 = 0
            r12 = 51
            r9 = r14
            B7.i r5 = B7.i.a(r5, r6, r7, r8, r9, r10, r11, r12)
            r6 = 1
            r2 = r8
        Lef:
            boolean r14 = r3.compareAndSet(r4, r5)
            if (r14 == 0) goto L104
            r9.toString()
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r2)
            if (r6 == 0) goto L103
            r13.e()
        L103:
            return r6
        L104:
            r14 = r9
            goto L21
        L107:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        L10d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "dispatchContainer must be called on the main thread"
            r13.<init>(r14)
            throw r13
    }

    public final void b(p398t8.d r4) {
            r3 = this;
            java.util.Objects.toString(r4)
            t8.d r0 = p398t8.d.START
            if (r4 == r0) goto Lf
            boolean r0 = r3.l
            if (r0 != 0) goto Lf
            java.util.Objects.toString(r4)
            return
        Lf:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0 = r3.f4027b
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.currentContainer()
            E7.s r1 = E7.s.f3251a
            r1.getClass()
            E7.s.b(r0, r4)
            int[] r1 = F7.x.a.f4040a
            int r2 = r4.ordinal()
            r1 = r1[r2]
            r2 = 0
            switch(r1) {
                case 8: goto L52;
                case 9: goto L3e;
                case 10: goto L2a;
                case 11: goto L2a;
                default: goto L29;
            }
        L29:
            goto L5f
        L2a:
            r3.l = r2
            B7.g$d r1 = B7.g.d.f952a
            r3.h(r1)
            E7.s.a(r0, r4)
            r3.k()
            r3.c()
            r3.j()
            goto L5f
        L3e:
            r3.l = r2
            B7.g$a r1 = B7.g.a.f949a
            r3.h(r1)
            E7.s.a(r0, r4)
            r3.k()
            r3.c()
            r3.j()
            goto L5f
        L52:
            r4 = 1
            r3.l = r4
            B7.g$b r4 = B7.g.b.f950a
            r3.h(r4)
            D7.d$b r4 = D7.d.b.f2682a
            r3.g(r4)
        L5f:
            r3.e()
            return
    }

    public final void c() {
            r2 = this;
            Qj.y0 r0 = r2.f4033h
            java.lang.Object r0 = r0.getValue()
            B7.i r0 = (B7.i) r0
            D7.d r0 = r0.f962d
            D7.d$c r1 = D7.d.c.f2683a
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto L1c
            D7.d$b r1 = D7.d.b.f2682a
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L1b
            goto L1c
        L1b:
            return
        L1c:
            r2.g(r0)
            return
    }

    public final void d(java.lang.String r12) {
            r11 = this;
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0 = r11.f4027b
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemById(r12)
            if (r0 != 0) goto L9
            return
        L9:
            E7.g r1 = r11.f4028c
            r1.getClass()
            D7.o r3 = E7.g.b(r0)
            java.util.Objects.toString(r3)
            F7.K r11 = r11.f4030e
            r11.getClass()
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r12, r0)
        L1f:
            Qj.y0 r0 = r11.f3987a
            java.lang.Object r1 = r0.getValue()
            r10 = r1
            Jj.a r10 = (Jj.a) r10
            java.lang.Object r2 = r10.get(r12)
            D7.u$a r2 = (D7.u.a) r2
            if (r2 != 0) goto L31
            goto L47
        L31:
            r6 = 0
            r9 = 62
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            D7.u$a r4 = D7.u.a.a(r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L43
            goto L47
        L43:
            Jj.a r10 = r10.S(r12, r4)
        L47:
            boolean r0 = r0.compareAndSet(r1, r10)
            if (r0 == 0) goto L1f
            return
    }

    public final void e() {
            r13 = this;
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0 = r13.f4027b
            kotlin.Pair r1 = r0.getLibraryItemCounts()
            java.lang.Object r2 = r1.component1()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.component2()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r0 = r0.launchMode()
            Qj.y0 r3 = r13.f4033h
            java.lang.Object r4 = r3.getValue()
            B7.i r4 = (B7.i) r4
            boolean r4 = r4.f964f
            E7.g r13 = r13.f4028c
            if (r4 == 0) goto L4e
            r13.getClass()
            boolean r4 = E7.g.a(r0, r2, r1)
            if (r4 == 0) goto L4e
        L35:
            java.lang.Object r4 = r3.getValue()
            r5 = r4
            B7.i r5 = (B7.i) r5
            r10 = 0
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 31
            B7.i r5 = B7.i.a(r5, r6, r7, r8, r9, r10, r11, r12)
            boolean r4 = r3.compareAndSet(r4, r5)
            if (r4 == 0) goto L35
        L4e:
            java.lang.Object r4 = r3.getValue()
            B7.i r4 = (B7.i) r4
            B7.g r4 = r4.f959a
            java.lang.Object r5 = r3.getValue()
            B7.i r5 = (B7.i) r5
            boolean r5 = r5.f964f
            r13.getClass()
            java.lang.String r13 = "downloadState"
            kotlin.jvm.internal.l.g(r4, r13)
            boolean r13 = E7.g.a(r0, r2, r1)
            r4.toString()
            if (r5 != 0) goto L75
            if (r13 != 0) goto L75
            B7.h$e r13 = B7.h.e.f958a
        L73:
            r6 = r13
            goto Lb0
        L75:
            B7.g$b r13 = B7.g.b.f950a
            boolean r13 = r4.equals(r13)
            if (r13 == 0) goto L80
            B7.h$b r13 = B7.h.b.f955a
            goto L73
        L80:
            B7.g$a r13 = B7.g.a.f949a
            boolean r13 = r4.equals(r13)
            if (r13 == 0) goto L8b
            B7.h$a r13 = B7.h.a.f954a
            goto L73
        L8b:
            B7.g$c r13 = B7.g.c.f951a
            boolean r13 = r4.equals(r13)
            if (r13 == 0) goto L96
            B7.h$d r13 = B7.h.d.f957a
            goto L73
        L96:
            B7.g$d r13 = B7.g.d.f952a
            boolean r13 = r4.equals(r13)
            if (r13 != 0) goto Lad
            B7.g$e r13 = B7.g.e.f953a
            boolean r13 = r4.equals(r13)
            if (r13 == 0) goto La7
            goto Lad
        La7:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        Lad:
            B7.h$c r13 = B7.h.c.f956a
            goto L73
        Lb0:
            java.lang.Object r13 = r3.getValue()
            r4 = r13
            B7.i r4 = (B7.i) r4
            B7.h r0 = r4.f960b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r6)
            if (r0 == 0) goto Lc0
            goto Lcb
        Lc0:
            r8 = 0
            r11 = 61
            r5 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            B7.i r4 = B7.i.a(r4, r5, r6, r7, r8, r9, r10, r11)
        Lcb:
            boolean r13 = r3.compareAndSet(r13, r4)
            if (r13 == 0) goto Lb0
            return
    }

    public final void f(com.apple.android.music.mediaapi.models.MediaEntity r6) {
            r5 = this;
            java.lang.String r0 = r6.getId()
            if (r0 != 0) goto L7
            goto L41
        L7:
            java.lang.Long r1 = r6.getPersistentId()
            if (r1 == 0) goto L41
            long r1 = r1.longValue()
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L18
            goto L41
        L18:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, Nj.r0> r3 = r5.f4038n
            boolean r4 = r3.containsKey(r0)
            if (r4 == 0) goto L21
            goto L41
        L21:
            r6.getTitle()
            F7.H r6 = new F7.H
            r4 = 0
            r6.<init>(r5, r1, r4)
            Qj.b r6 = com.apple.android.music.library3.Q0.h(r6)
            F7.x$b r1 = new F7.x$b
            r1.<init>(r5, r0, r4)
            Qj.b0 r2 = new Qj.b0
            r2.<init>(r6, r1)
            u3.a r5 = r5.f4026a
            Nj.J0 r5 = com.apple.android.music.library3.Q0.B(r2, r5)
            r3.put(r0, r5)
        L41:
            return
    }

    public final void g(D7.d r11) {
            r10 = this;
            java.util.Objects.toString(r11)
        L3:
            Qj.y0 r0 = r10.f4033h
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            B7.i r2 = (B7.i) r2
            D7.d r3 = r2.f962d
            boolean r3 = kotlin.jvm.internal.l.c(r3, r11)
            if (r3 != 0) goto L15
            goto L21
        L15:
            r7 = 0
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r9 = 51
            B7.i r2 = B7.i.a(r2, r3, r4, r5, r6, r7, r8, r9)
        L21:
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L3
            return
    }

    public final void h(B7.g r11) {
            r10 = this;
        L0:
            Qj.y0 r0 = r10.f4033h
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            B7.i r2 = (B7.i) r2
            B7.g r3 = r2.f959a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r11)
            if (r3 == 0) goto L13
            r3 = r11
            goto L1f
        L13:
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r9 = 62
            r3 = r11
            B7.i r2 = B7.i.a(r2, r3, r4, r5, r6, r7, r8, r9)
        L1f:
            boolean r11 = r0.compareAndSet(r1, r2)
            if (r11 == 0) goto L26
            return
        L26:
            r11 = r3
            goto L0
    }

    public final void i(boolean r11) {
            r10 = this;
        L0:
            Qj.y0 r0 = r10.f4033h
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            B7.i r2 = (B7.i) r2
            boolean r3 = r2.f963e
            if (r3 != r11) goto Lf
            r7 = r11
            goto L1b
        Lf:
            r6 = 0
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r9 = 47
            r7 = r11
            B7.i r2 = B7.i.a(r2, r3, r4, r5, r6, r7, r8, r9)
        L1b:
            boolean r11 = r0.compareAndSet(r1, r2)
            if (r11 == 0) goto L22
            return
        L22:
            r11 = r7
            goto L0
    }

    public final void j() {
            r5 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, Nj.r0> r0 = r5.f4038n
            r0.size()
            java.util.Set r1 = r0.keySet()
            java.lang.String r2 = "<get-keys>(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = p042bi.v.R0(r1)
            java.util.Collection r2 = r0.values()
            java.lang.String r3 = "<get-values>(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L23:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L34
            java.lang.Object r3 = r2.next()
            Nj.r0 r3 = (Nj.InterfaceC1721r0) r3
            r4 = 0
            r3.a(r4)
            goto L23
        L34:
            r0.clear()
            java.util.Collection r1 = (java.util.Collection) r1
            F7.u r0 = new F7.u
            r2 = 0
            r0.<init>(r2)
            F7.K r5 = r5.f4030e
            r5.a(r1, r0)
            return
    }

    public final void k() {
            r2 = this;
            F7.w r0 = new F7.w
            r1 = 0
            r0.<init>(r2, r1)
            r1 = 0
            F7.K r2 = r2.f4030e
            r2.a(r1, r0)
            return
    }
}
