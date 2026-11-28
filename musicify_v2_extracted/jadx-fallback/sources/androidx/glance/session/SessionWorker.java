package androidx.glance.session;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/glance/session/SessionWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Lj3/k;", "sessionManager", "Lj3/F;", "timeouts", "LNj/C;", "coroutineContext", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lj3/k;Lj3/F;LNj/C;)V", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "glance"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SessionWorker extends androidx.work.CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.WorkerParameters f31391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p195j3.InterfaceC5091k f31392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p195j3.F f31393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nj.C f31394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f31395e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorker", f = "SessionWorker.kt", l = {103, 124, 155, 151, 155, 155}, m = "doWork", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f31397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.session.SessionWorker f31399d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31400e;

        public a(androidx.glance.session.SessionWorker r1, kotlin.coroutines.Continuation<? super androidx.glance.session.SessionWorker.a> r2) {
                r0 = this;
                r0.f31399d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f31398c = r2
                int r2 = r1.f31400e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f31400e = r2
                androidx.glance.session.SessionWorker r2 = r1.f31399d
                java.lang.Object r1 = r2.doWork(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$2", f = "SessionWorker.kt", l = {151}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<p195j3.t, kotlin.coroutines.Continuation<? super p195j3.AbstractC5090j>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p195j3.AbstractC5090j f31403c;

        public b(p195j3.AbstractC5090j r1, kotlin.coroutines.Continuation<? super androidx.glance.session.SessionWorker.b> r2) {
                r0 = this;
                r0.f31403c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.glance.session.SessionWorker$b r0 = new androidx.glance.session.SessionWorker$b
                j3.j r1 = r1.f31403c
                r0.<init>(r1, r3)
                r0.f31402b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p195j3.t r1, kotlin.coroutines.Continuation<? super p195j3.AbstractC5090j> r2) {
                r0 = this;
                j3.t r1 = (p195j3.t) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.session.SessionWorker$b r0 = (androidx.glance.session.SessionWorker.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f31401a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f31402b
                j3.t r4 = (p195j3.t) r4
                r3.f31401a = r2
                j3.j r1 = r3.f31403c
                java.lang.Object r3 = r4.b(r1, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$3", f = "SessionWorker.kt", l = {156}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.session.SessionWorker f31405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p195j3.AbstractC5090j f31406c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$3$1", f = "SessionWorker.kt", l = {156}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<p195j3.t, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f31407a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f31408b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p195j3.AbstractC5090j f31409c;

            public a(p195j3.AbstractC5090j r1, kotlin.coroutines.Continuation<? super androidx.glance.session.SessionWorker.c.a> r2) {
                    r0 = this;
                    r0.f31409c = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.glance.session.SessionWorker$c$a r0 = new androidx.glance.session.SessionWorker$c$a
                    j3.j r1 = r1.f31409c
                    r0.<init>(r1, r3)
                    r0.f31408b = r2
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(p195j3.t r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    j3.t r1 = (p195j3.t) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    androidx.glance.session.SessionWorker$c$a r0 = (androidx.glance.session.SessionWorker.c.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f31407a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L29
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    java.lang.Object r4 = r3.f31408b
                    j3.t r4 = (p195j3.t) r4
                    j3.j r1 = r3.f31409c
                    r3.f31407a = r2
                    java.lang.String r3 = r1.f60082a
                    kotlin.Unit r3 = r4.a(r3)
                    if (r3 != r0) goto L29
                    return r0
                L29:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public c(androidx.glance.session.SessionWorker r1, p195j3.AbstractC5090j r2, kotlin.coroutines.Continuation<? super androidx.glance.session.SessionWorker.c> r3) {
                r0 = this;
                r0.f31405b = r1
                r0.f31406c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.glance.session.SessionWorker$c r2 = new androidx.glance.session.SessionWorker$c
                androidx.glance.session.SessionWorker r0 = r1.f31405b
                j3.j r1 = r1.f31406c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.session.SessionWorker$c r0 = (androidx.glance.session.SessionWorker.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f31404a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L2d
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                androidx.glance.session.SessionWorker r6 = r5.f31405b
                androidx.glance.session.SessionWorker$c$a r1 = new androidx.glance.session.SessionWorker$c$a
                j3.j r3 = r5.f31406c
                r4 = 0
                r1.<init>(r3, r4)
                r5.f31404a = r2
                j3.k r6 = r6.f31392b
                java.lang.Object r5 = r6.a(r1, r5)
                if (r5 != r0) goto L2d
                return r0
            L2d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$result$1", f = "SessionWorker.kt", l = {125}, m = "invokeSuspend", v = 1)
    public static final class d extends p150gi.i implements p308oi.p<p195j3.G, kotlin.coroutines.Continuation<? super androidx.work.c.a>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.session.SessionWorker f31412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p195j3.AbstractC5090j f31413d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$result$1$1", f = "SessionWorker.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p195j3.G f31414a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ androidx.glance.session.SessionWorker f31415b;

            public a(p195j3.G r1, androidx.glance.session.SessionWorker r2, kotlin.coroutines.Continuation<? super androidx.glance.session.SessionWorker.d.a> r3) {
                    r0 = this;
                    r0.f31414a = r1
                    r0.f31415b = r2
                    r1 = 1
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
                    r2 = this;
                    androidx.glance.session.SessionWorker$d$a r0 = new androidx.glance.session.SessionWorker$d$a
                    j3.G r1 = r2.f31414a
                    androidx.glance.session.SessionWorker r2 = r2.f31415b
                    r0.<init>(r1, r2, r3)
                    return r0
            }

            @Override // p308oi.l
            public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
                    r0 = this;
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    kotlin.coroutines.Continuation r0 = r0.create(r1)
                    androidx.glance.session.SessionWorker$d$a r0 = (androidx.glance.session.SessionWorker.d.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                    r2 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r3)
                    androidx.glance.session.SessionWorker r3 = r2.f31415b
                    j3.F r3 = r3.f31393c
                    long r0 = r3.f60012c
                    j3.G r2 = r2.f31414a
                    r2.n(r0)
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$result$1$2", f = "SessionWorker.kt", l = {133}, m = "invokeSuspend", v = 1)
        public static final class b extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super androidx.work.c.a>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f31416a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p195j3.G f31417b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ androidx.glance.session.SessionWorker f31418c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p195j3.AbstractC5090j f31419d;

            public b(p195j3.G r1, androidx.glance.session.SessionWorker r2, p195j3.AbstractC5090j r3, kotlin.coroutines.Continuation<? super androidx.glance.session.SessionWorker.d.b> r4) {
                    r0 = this;
                    r0.f31417b = r1
                    r0.f31418c = r2
                    r0.f31419d = r3
                    r1 = 1
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
                    r3 = this;
                    androidx.glance.session.SessionWorker$d$b r0 = new androidx.glance.session.SessionWorker$d$b
                    androidx.glance.session.SessionWorker r1 = r3.f31418c
                    j3.j r2 = r3.f31419d
                    j3.G r3 = r3.f31417b
                    r0.<init>(r3, r1, r2, r4)
                    return r0
            }

            @Override // p308oi.l
            public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super androidx.work.c.a> r1) {
                    r0 = this;
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    kotlin.coroutines.Continuation r0 = r0.create(r1)
                    androidx.glance.session.SessionWorker$d$b r0 = (androidx.glance.session.SessionWorker.d.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                    r9 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r9.f31416a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r10)
                    goto L34
                Ld:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L15:
                    p020ai.r.b(r10)
                    androidx.glance.session.SessionWorker r10 = r9.f31418c
                    android.content.Context r4 = r10.getApplicationContext()
                    N5.Y r7 = new N5.Y
                    r1 = 6
                    r7.<init>(r10, r1)
                    r9.f31416a = r2
                    j3.j r5 = r9.f31419d
                    j3.G r3 = r9.f31417b
                    j3.F r6 = r10.f31393c
                    r8 = r9
                    java.lang.Object r9 = p195j3.C.a(r3, r4, r5, r6, r7, r8)
                    if (r9 != r0) goto L34
                    return r0
                L34:
                    androidx.work.c$a$c r9 = new androidx.work.c$a$c
                    r9.<init>()
                    return r9
            }
        }

        public d(androidx.glance.session.SessionWorker r1, p195j3.AbstractC5090j r2, kotlin.coroutines.Continuation<? super androidx.glance.session.SessionWorker.d> r3) {
                r0 = this;
                r0.f31412c = r1
                r0.f31413d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.glance.session.SessionWorker$d r0 = new androidx.glance.session.SessionWorker$d
                androidx.glance.session.SessionWorker r1 = r2.f31412c
                j3.j r2 = r2.f31413d
                r0.<init>(r1, r2, r4)
                r0.f31411b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p195j3.G r1, kotlin.coroutines.Continuation<? super androidx.work.c.a> r2) {
                r0 = this;
                j3.G r1 = (p195j3.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.session.SessionWorker$d r0 = (androidx.glance.session.SessionWorker.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f31410a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r9)
                return r9
            Ld:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L15:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f31411b
                j3.G r9 = (p195j3.G) r9
                androidx.glance.session.SessionWorker r1 = r8.f31412c
                android.content.Context r3 = r1.getApplicationContext()
                androidx.glance.session.SessionWorker$d$a r4 = new androidx.glance.session.SessionWorker$d$a
                r5 = 0
                r4.<init>(r9, r1, r5)
                androidx.glance.session.SessionWorker$d$b r6 = new androidx.glance.session.SessionWorker$d$b
                j3.j r7 = r8.f31413d
                r6.<init>(r9, r1, r7, r5)
                r8.f31410a = r2
                j3.e r9 = new j3.e
                r9.<init>(r3, r6, r4, r5)
                java.lang.Object r8 = Nj.H.e(r9, r8)
                if (r8 != r0) goto L3d
                return r0
            L3d:
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorker$doWork$session$1", f = "SessionWorker.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class e extends p150gi.i implements p308oi.p<p195j3.t, kotlin.coroutines.Continuation<? super p195j3.AbstractC5090j>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.session.SessionWorker f31421b;

        public e(androidx.glance.session.SessionWorker r1, kotlin.coroutines.Continuation<? super androidx.glance.session.SessionWorker.e> r2) {
                r0 = this;
                r0.f31421b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.glance.session.SessionWorker$e r0 = new androidx.glance.session.SessionWorker$e
                androidx.glance.session.SessionWorker r1 = r1.f31421b
                r0.<init>(r1, r3)
                r0.f31420a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p195j3.t r1, kotlin.coroutines.Continuation<? super p195j3.AbstractC5090j> r2) {
                r0 = this;
                j3.t r1 = (p195j3.t) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.session.SessionWorker$e r0 = (androidx.glance.session.SessionWorker.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f31420a
                j3.t r2 = (p195j3.t) r2
                androidx.glance.session.SessionWorker r1 = r1.f31421b
                java.lang.String r1 = r1.f31395e
                j3.j r1 = r2.d(r1)
                return r1
        }
    }

    public SessionWorker(android.content.Context r9, androidx.work.WorkerParameters r10) {
            r8 = this;
            j3.r r3 = p195j3.s.f60111a
            r4 = 0
            r5 = 0
            r6 = 24
            r7 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public SessionWorker(android.content.Context r1, androidx.work.WorkerParameters r2, p195j3.InterfaceC5091k r3, p195j3.F r4, Nj.C r5) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f31391a = r2
            r0.f31392b = r3
            r0.f31393c = r4
            r0.f31394d = r5
            androidx.work.b r1 = r0.getInputData()
            r3.getClass()
            r1.getClass()
            java.util.HashMap r1 = r1.f34063a
            java.lang.String r2 = "KEY"
            java.lang.Object r1 = r1.get(r2)
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto L24
            java.lang.String r1 = (java.lang.String) r1
            goto L25
        L24:
            r1 = 0
        L25:
            if (r1 == 0) goto L2a
            r0.f31395e = r1
            return
        L2a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "SessionWorker must be started with a key"
            r0.<init>(r1)
            throw r0
    }

    public SessionWorker(android.content.Context r7, androidx.work.WorkerParameters r8, p195j3.InterfaceC5091k r9, p195j3.F r10, Nj.C r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r6 = this;
            r13 = r12 & 4
            if (r13 == 0) goto L6
            j3.r r9 = p195j3.s.f60111a
        L6:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto L10
            j3.F r10 = new j3.F
            r10.<init>()
        L10:
            r4 = r10
            r9 = r12 & 16
            if (r9 == 0) goto L19
            Xj.c r9 = Nj.Y.f13596a
            Oj.e r11 = Uj.q.f22955a
        L19:
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.work.CoroutineWorker
    public final java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.c.a> r10) {
            r9 = this;
            boolean r0 = r10 instanceof androidx.glance.session.SessionWorker.a
            if (r0 == 0) goto L13
            r0 = r10
            androidx.glance.session.SessionWorker$a r0 = (androidx.glance.session.SessionWorker.a) r0
            int r1 = r0.f31400e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31400e = r1
            goto L18
        L13:
            androidx.glance.session.SessionWorker$a r0 = new androidx.glance.session.SessionWorker$a
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f31398c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f31400e
            r3 = 3
            j3.k r4 = r9.f31392b
            r5 = 0
            switch(r2) {
                case 0: goto L64;
                case 1: goto L60;
                case 2: goto L56;
                case 3: goto L4e;
                case 4: goto L40;
                case 5: goto L36;
                case 6: goto L2d;
                default: goto L25;
            }
        L25:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L2d:
            java.lang.Object r9 = r0.f31397b
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            p020ai.r.b(r10)
            goto L12d
        L36:
            int r2 = r0.f31396a
            java.lang.Object r6 = r0.f31397b
            j3.j r6 = (p195j3.AbstractC5090j) r6
            p020ai.r.b(r10)
            goto La3
        L40:
            int r2 = r0.f31396a
            java.lang.Object r6 = r0.f31397b
            j3.j r6 = (p195j3.AbstractC5090j) r6
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L4b
            goto Lf2
        L4b:
            r10 = move-exception
            goto L111
        L4e:
            java.lang.Object r9 = r0.f31397b
            androidx.work.c$a r9 = (androidx.work.c.a) r9
            p020ai.r.b(r10)
            return r9
        L56:
            int r2 = r0.f31396a
            java.lang.Object r6 = r0.f31397b
            j3.j r6 = (p195j3.AbstractC5090j) r6
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L4b
            goto Lc0
        L60:
            p020ai.r.b(r10)
            goto L77
        L64:
            p020ai.r.b(r10)
            androidx.glance.session.SessionWorker$e r10 = new androidx.glance.session.SessionWorker$e
            r10.<init>(r9, r5)
            r2 = 1
            r0.f31400e = r2
            java.lang.Object r10 = r4.a(r10, r0)
            if (r10 != r1) goto L77
            goto L12b
        L77:
            j3.j r10 = (p195j3.AbstractC5090j) r10
            if (r10 != 0) goto La1
            androidx.work.WorkerParameters r10 = r9.f31391a
            int r10 = r10.f34040e
            if (r10 == 0) goto L87
            androidx.work.c$a$c r9 = new androidx.work.c$a$c
            r9.<init>()
            return r9
        L87:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "No session available for key "
            r0.<init>(r1)
            java.lang.String r9 = r9.f31395e
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        La1:
            r2 = 0
        La2:
            r6 = r10
        La3:
            if (r6 == 0) goto L12f
            if (r2 >= r3) goto L12f
            int r2 = r2 + 1
            j3.F r10 = r9.f31393c     // Catch: java.lang.Throwable -> L4b
            F9.g r10 = r10.f60013d     // Catch: java.lang.Throwable -> L4b
            androidx.glance.session.SessionWorker$d r7 = new androidx.glance.session.SessionWorker$d     // Catch: java.lang.Throwable -> L4b
            r7.<init>(r9, r6, r5)     // Catch: java.lang.Throwable -> L4b
            r0.f31397b = r6     // Catch: java.lang.Throwable -> L4b
            r0.f31396a = r2     // Catch: java.lang.Throwable -> L4b
            r8 = 2
            r0.f31400e = r8     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r10 = E.a.r(r10, r7, r0)     // Catch: java.lang.Throwable -> L4b
            if (r10 != r1) goto Lc0
            goto L12b
        Lc0:
            androidx.work.c$a r10 = (androidx.work.c.a) r10     // Catch: java.lang.Throwable -> L4b
            if (r10 == 0) goto Ldf
            java.util.concurrent.atomic.AtomicBoolean r2 = r6.f60084c
            boolean r2 = r2.get()
            if (r2 == 0) goto Lde
            Nj.C0 r2 = Nj.C0.f13560a
            androidx.glance.session.SessionWorker$c r4 = new androidx.glance.session.SessionWorker$c
            r4.<init>(r9, r6, r5)
            r0.f31397b = r10
            r0.f31400e = r3
            java.lang.Object r9 = Nj.C1699g.f(r2, r4, r0)
            if (r9 != r1) goto Lde
            goto L12b
        Lde:
            return r10
        Ldf:
            androidx.glance.session.SessionWorker$b r10 = new androidx.glance.session.SessionWorker$b     // Catch: java.lang.Throwable -> L4b
            r10.<init>(r6, r5)     // Catch: java.lang.Throwable -> L4b
            r0.f31397b = r6     // Catch: java.lang.Throwable -> L4b
            r0.f31396a = r2     // Catch: java.lang.Throwable -> L4b
            r7 = 4
            r0.f31400e = r7     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r10 = r4.a(r10, r0)     // Catch: java.lang.Throwable -> L4b
            if (r10 != r1) goto Lf2
            goto L12b
        Lf2:
            j3.j r10 = (p195j3.AbstractC5090j) r10     // Catch: java.lang.Throwable -> L4b
            java.util.concurrent.atomic.AtomicBoolean r7 = r6.f60084c
            boolean r7 = r7.get()
            if (r7 == 0) goto La2
            Nj.C0 r7 = Nj.C0.f13560a
            androidx.glance.session.SessionWorker$c r8 = new androidx.glance.session.SessionWorker$c
            r8.<init>(r9, r6, r5)
            r0.f31397b = r10
            r0.f31396a = r2
            r6 = 5
            r0.f31400e = r6
            java.lang.Object r6 = Nj.C1699g.f(r7, r8, r0)
            if (r6 != r1) goto La2
            goto L12b
        L111:
            java.util.concurrent.atomic.AtomicBoolean r2 = r6.f60084c
            boolean r2 = r2.get()
            if (r2 == 0) goto L12e
            Nj.C0 r2 = Nj.C0.f13560a
            androidx.glance.session.SessionWorker$c r3 = new androidx.glance.session.SessionWorker$c
            r3.<init>(r9, r6, r5)
            r0.f31397b = r10
            r9 = 6
            r0.f31400e = r9
            java.lang.Object r9 = Nj.C1699g.f(r2, r3, r0)
            if (r9 != r1) goto L12c
        L12b:
            return r1
        L12c:
            r9 = r10
        L12d:
            r10 = r9
        L12e:
            throw r10
        L12f:
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            java.lang.String r0 = "TIMEOUT_EXIT_REASON"
            r9.put(r0, r10)
            androidx.work.b r10 = new androidx.work.b
            r10.<init>(r9)
            androidx.work.b.C0407b.c(r10)
            androidx.work.c$a$c r9 = new androidx.work.c$a$c
            r9.<init>(r10)
            return r9
    }

    @Override // androidx.work.CoroutineWorker
    public final Nj.C getCoroutineContext() {
            r0 = this;
            Nj.C r0 = r0.f31394d
            return r0
    }
}
