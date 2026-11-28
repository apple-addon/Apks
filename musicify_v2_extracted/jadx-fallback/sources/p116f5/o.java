package p116f5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1", f = "RunBlockingUninterruptible.android.kt", l = {}, m = "invokeSuspend")
    public static final class a<T> extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super T>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f57989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f57990b;

        /* JADX INFO: renamed from: f5.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1", f = "RunBlockingUninterruptible.android.kt", l = {52}, m = "invokeSuspend")
        public static final class C0682a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f57991a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f57992b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Nj.C1722s f57993c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p150gi.i f57994d;

            public C0682a(Nj.C1722s r1, p308oi.p r2, kotlin.coroutines.Continuation r3) {
                    r0 = this;
                    r0.f57993c = r1
                    gi.i r2 = (p150gi.i) r2
                    r0.f57994d = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    f5.o$a$a r0 = new f5.o$a$a
                    Nj.s r1 = r2.f57993c
                    gi.i r2 = r2.f57994d
                    r0.<init>(r1, r2, r4)
                    r0.f57992b = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    f5.o$a$a r0 = (f5.o.a.C0682a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f57991a
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r4 = r4.f57992b
                    Nj.r r4 = (Nj.r) r4
                    p020ai.r.b(r5)     // Catch: java.lang.Throwable -> L11
                    goto L39
                L11:
                    r5 = move-exception
                    goto L35
                L13:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L1b:
                    p020ai.r.b(r5)
                    java.lang.Object r5 = r4.f57992b
                    Nj.G r5 = (Nj.G) r5
                    Nj.s r1 = r4.f57993c
                    gi.i r3 = r4.f57994d
                    r4.f57992b = r1     // Catch: java.lang.Throwable -> L33
                    r4.f57991a = r2     // Catch: java.lang.Throwable -> L33
                    java.lang.Object r5 = r3.invoke(r5, r4)     // Catch: java.lang.Throwable -> L33
                    if (r5 != r0) goto L31
                    return r0
                L31:
                    r4 = r1
                    goto L39
                L33:
                    r5 = move-exception
                    r4 = r1
                L35:
                    ai.q$a r5 = p020ai.r.a(r5)
                L39:
                    java.lang.Throwable r0 = p020ai.q.a(r5)
                    if (r0 != 0) goto L43
                    r4.u(r5)
                    goto L46
                L43:
                    r4.t(r0)
                L46:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2", f = "RunBlockingUninterruptible.android.kt", l = {58}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super T>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f57995a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.C1722s f57996b;

            public b(Nj.C1722s r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f57996b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    f5.o$a$b r1 = new f5.o$a$b
                    Nj.s r0 = r0.f57996b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, java.lang.Object r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    f5.o$a$b r0 = (f5.o.a.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f57995a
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
                    r3.f57995a = r2
                    Nj.s r4 = r3.f57996b
                    java.lang.Object r3 = r4.O(r3)
                    if (r3 != r0) goto L23
                    return r0
                L23:
                    return r3
            }
        }

        public a(p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super f5.o.a> r2) {
                r0 = this;
                gi.i r1 = (p150gi.i) r1
                r0.f57990b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                f5.o$a r0 = new f5.o$a
                gi.i r1 = r1.f57990b
                r0.<init>(r1, r3)
                r0.f57989a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, java.lang.Object r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                f5.o$a r0 = (f5.o.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f57989a
                Nj.G r6 = (Nj.G) r6
                ei.e r6 = r6.getCoroutineContext()
                ei.d$a r0 = ei.d.a.f57340a
                ei.e$a r6 = r6.get(r0)
                kotlin.jvm.internal.l.d(r6)
                ei.d r6 = (p108ei.d) r6
                Nj.s r0 = new Nj.s
                r0.<init>()
                Nj.k0 r1 = Nj.C1708k0.f13636a
                Nj.I r2 = Nj.I.UNDISPATCHED
                f5.o$a$a r3 = new f5.o$a$a
                gi.i r5 = r5.f57990b
                r4 = 0
                r3.<init>(r0, r5, r4)
                Nj.C1699g.b(r1, r6, r2, r3)
            L2c:
                boolean r5 = r0.z()
                if (r5 != 0) goto L3c
                f5.o$a$b r5 = new f5.o$a$b     // Catch: java.lang.InterruptedException -> L2c
                r5.<init>(r0, r4)     // Catch: java.lang.InterruptedException -> L2c
                java.lang.Object r5 = Nj.C1699g.d(r6, r5)     // Catch: java.lang.InterruptedException -> L2c
                return r5
            L3c:
                java.lang.Object r5 = r0.Y()
                return r5
        }
    }

    public static final <T> T a(p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r2) {
            java.lang.Thread.interrupted()
            f5.o$a r0 = new f5.o$a
            r1 = 0
            r0.<init>(r2, r1)
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r2 = Nj.C1699g.d(r2, r0)
            return r2
    }
}
