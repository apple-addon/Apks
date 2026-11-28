package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.session.TimerScopeKt$withTimer$2", f = "TimerScope.kt", l = {82}, m = "invokeSuspend", v = 1)
public final class H extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.glance.session.SessionWorker.d f60016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F9.g f60017d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.TimerScopeKt$withTimer$2$1", f = "TimerScope.kt", l = {135}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.session.SessionWorker.d f60020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F9.g f60021d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Nj.G f60022e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.util.concurrent.atomic.AtomicReference<Nj.InterfaceC1721r0> f60023f;

        /* JADX INFO: renamed from: j3.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0714a implements p195j3.G, Nj.G {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Nj.G f60024a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.util.concurrent.atomic.AtomicReference<java.lang.Long> f60025b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ F9.g f60026c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Nj.G f60027d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ androidx.glance.session.SessionWorker.d f60028e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ java.util.concurrent.atomic.AtomicReference<Nj.InterfaceC1721r0> f60029f;

            /* JADX INFO: renamed from: j3.H$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.glance.session.TimerScopeKt$withTimer$2$1$blockScope$1$startTimer$1", f = "TimerScope.kt", l = {122}, m = "invokeSuspend", v = 1)
            public static final class C0715a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f60030a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ j3.H.a.C0714a f60031b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ F9.g f60032c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Nj.G f60033d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.glance.session.SessionWorker.d f60034e;

                public C0715a(j3.H.a.C0714a r1, F9.g r2, Nj.G r3, androidx.glance.session.SessionWorker.d r4, kotlin.coroutines.Continuation r5) {
                        r0 = this;
                        r0.f60031b = r1
                        r0.f60032c = r2
                        r0.f60033d = r3
                        r0.f60034e = r4
                        r1 = 2
                        r0.<init>(r1, r5)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                        r6 = this;
                        j3.H$a$a$a r0 = new j3.H$a$a$a
                        j3.H$a$a r1 = r6.f60031b
                        F9.g r2 = r6.f60032c
                        Nj.G r3 = r6.f60033d
                        androidx.glance.session.SessionWorker$d r4 = r6.f60034e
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
                        j3.H$a$a$a r0 = (j3.H.a.C0714a.C0715a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                        r7 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r7.f60030a
                        r2 = 1
                        if (r1 == 0) goto L12
                        if (r1 != r2) goto La
                        goto L12
                    La:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L12:
                        p020ai.r.b(r8)
                    L15:
                        j3.H$a$a r8 = r7.f60031b
                        java.util.concurrent.atomic.AtomicReference<java.lang.Long> r1 = r8.f60025b
                        java.lang.Object r1 = r1.get()
                        kotlin.jvm.internal.l.d(r1)
                        java.lang.Number r1 = (java.lang.Number) r1
                        long r3 = r1.longValue()
                        F9.g r1 = r7.f60032c
                        r1.getClass()
                        long r5 = java.lang.System.currentTimeMillis()
                        int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                        if (r1 <= 0) goto L40
                        long r3 = r8.c0()
                        r7.f60030a = r2
                        java.lang.Object r8 = Nj.S.c(r3, r7)
                        if (r8 != r0) goto L15
                        return r0
                    L40:
                        j3.E r8 = new j3.E
                        androidx.glance.session.SessionWorker$d r0 = r7.f60034e
                        int r0 = r0.hashCode()
                        java.lang.String r1 = "Timed out of executing block."
                        r8.<init>(r1, r0)
                        Nj.G r7 = r7.f60033d
                        Nj.H.d(r7, r8)
                        kotlin.Unit r7 = kotlin.Unit.f62964a
                        return r7
                }
            }

            public C0714a(Nj.G r1, F9.g r2, Nj.G r3, androidx.glance.session.SessionWorker.d r4, java.util.concurrent.atomic.AtomicReference r5) {
                    r0 = this;
                    r0.<init>()
                    r0.f60026c = r2
                    r0.f60027d = r3
                    r0.f60028e = r4
                    r0.f60029f = r5
                    r0.f60024a = r1
                    java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
                    r2 = 0
                    r1.<init>(r2)
                    r0.f60025b = r1
                    return
            }

            @Override // p195j3.G
            public final long c0() {
                    r4 = this;
                    java.util.concurrent.atomic.AtomicReference<java.lang.Long> r0 = r4.f60025b
                    java.lang.Object r0 = r0.get()
                    java.lang.Long r0 = (java.lang.Long) r0
                    if (r0 == 0) goto L21
                    long r0 = r0.longValue()
                    F9.g r4 = r4.f60026c
                    r4.getClass()
                    long r2 = java.lang.System.currentTimeMillis()
                    long r0 = r0 - r2
                    int r4 = Hj.a.f6551d
                    Hj.c r4 = Hj.c.MILLISECONDS
                    long r0 = Gj.C1149a.v(r0, r4)
                    return r0
                L21:
                    long r0 = Hj.a.f6549b
                    return r0
            }

            @Override // Nj.G
            public final p108ei.e getCoroutineContext() {
                    r0 = this;
                    Nj.G r0 = r0.f60024a
                    ei.e r0 = r0.getCoroutineContext()
                    return r0
            }

            @Override // p195j3.G
            public final void h(long r6) {
                    r5 = this;
                    java.util.concurrent.atomic.AtomicReference<java.lang.Long> r5 = r5.f60025b
                L2:
                    java.lang.Object r0 = r5.get()
                    r1 = r0
                    java.lang.Long r1 = (java.lang.Long) r1
                    if (r1 == 0) goto L36
                    int r2 = Hj.a.f6551d
                    r2 = 0
                    int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                    if (r2 <= 0) goto L2e
                    long r1 = r1.longValue()
                    long r3 = Hj.a.n(r6)
                    long r3 = r3 + r1
                    java.lang.Long r1 = java.lang.Long.valueOf(r3)
                L20:
                    boolean r2 = r5.compareAndSet(r0, r1)
                    if (r2 == 0) goto L27
                    return
                L27:
                    java.lang.Object r2 = r5.get()
                    if (r2 == r0) goto L20
                    goto L2
                L2e:
                    java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                    java.lang.String r6 = "Cannot call addTime with a negative duration"
                    r5.<init>(r6)
                    throw r5
                L36:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "Start the timer with startTimer before calling addTime"
                    r5.<init>(r6)
                    throw r5
            }

            @Override // p195j3.G
            public final void n(long r8) {
                    r7 = this;
                    long r0 = Hj.a.n(r8)
                    r2 = 0
                    int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r0 > 0) goto L1d
                    j3.E r8 = new j3.E
                    androidx.glance.session.SessionWorker$d r9 = r7.f60028e
                    int r9 = r9.hashCode()
                    java.lang.String r0 = "Timed out immediately"
                    r8.<init>(r0, r9)
                    Nj.G r7 = r7.f60027d
                    Nj.H.d(r7, r8)
                    return
                L1d:
                    long r0 = r7.c0()
                    int r0 = Hj.a.g(r0, r8)
                    if (r0 >= 0) goto L28
                    goto L5f
                L28:
                    java.util.concurrent.atomic.AtomicReference<java.lang.Long> r0 = r7.f60025b
                    F9.g r1 = r7.f60026c
                    r1.getClass()
                    long r1 = java.lang.System.currentTimeMillis()
                    long r8 = Hj.a.n(r8)
                    long r8 = r8 + r1
                    java.lang.Long r8 = java.lang.Long.valueOf(r8)
                    r0.set(r8)
                    j3.H$a$a$a r1 = new j3.H$a$a$a
                    F9.g r3 = r7.f60026c
                    Nj.G r4 = r7.f60027d
                    androidx.glance.session.SessionWorker$d r5 = r7.f60028e
                    r6 = 0
                    r2 = r7
                    r1.<init>(r2, r3, r4, r5, r6)
                    r7 = 3
                    r8 = 0
                    Nj.J0 r7 = Nj.C1699g.c(r4, r8, r8, r1, r7)
                    java.util.concurrent.atomic.AtomicReference<Nj.r0> r9 = r2.f60029f
                    java.lang.Object r7 = r9.getAndSet(r7)
                    Nj.r0 r7 = (Nj.InterfaceC1721r0) r7
                    if (r7 == 0) goto L5f
                    r7.a(r8)
                L5f:
                    return
            }
        }

        public a(androidx.glance.session.SessionWorker.d r1, F9.g r2, Nj.G r3, java.util.concurrent.atomic.AtomicReference r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f60020c = r1
                r0.f60021d = r2
                r0.f60022e = r3
                r0.f60023f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                j3.H$a r0 = new j3.H$a
                java.util.concurrent.atomic.AtomicReference<Nj.r0> r4 = r6.f60023f
                androidx.glance.session.SessionWorker$d r1 = r6.f60020c
                F9.g r2 = r6.f60021d
                Nj.G r3 = r6.f60022e
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f60019b = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                j3.H$a r0 = (j3.H.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f60018a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                return r10
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f60019b
                r4 = r10
                Nj.G r4 = (Nj.G) r4
                j3.H$a$a r3 = new j3.H$a$a
                java.util.concurrent.atomic.AtomicReference<Nj.r0> r8 = r9.f60023f
                F9.g r5 = r9.f60021d
                Nj.G r6 = r9.f60022e
                androidx.glance.session.SessionWorker$d r7 = r9.f60020c
                r3.<init>(r4, r5, r6, r7, r8)
                r9.f60018a = r2
                androidx.glance.session.SessionWorker$d r10 = r9.f60020c
                java.lang.Object r9 = r10.invoke(r3, r9)
                if (r9 != r0) goto L35
                return r0
            L35:
                return r9
        }
    }

    public H(androidx.glance.session.SessionWorker.d r1, F9.g r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f60016c = r1
            r0.f60017d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            j3.H r0 = new j3.H
            androidx.glance.session.SessionWorker$d r1 = r2.f60016c
            F9.g r2 = r2.f60017d
            r0.<init>(r1, r2, r4)
            r0.f60015b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j3.H r0 = (p195j3.H) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f60014a
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 != r3) goto L12
            java.lang.Object r10 = r10.f60015b
            java.util.concurrent.atomic.AtomicReference r10 = (java.util.concurrent.atomic.AtomicReference) r10
            p020ai.r.b(r11)
            goto L3d
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1a:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f60015b
            r7 = r11
            Nj.G r7 = (Nj.G) r7
            java.util.concurrent.atomic.AtomicReference r8 = new java.util.concurrent.atomic.AtomicReference
            r8.<init>(r2)
            j3.H$a r4 = new j3.H$a
            r9 = 0
            androidx.glance.session.SessionWorker$d r5 = r10.f60016c
            F9.g r6 = r10.f60017d
            r4.<init>(r5, r6, r7, r8, r9)
            r10.f60015b = r8
            r10.f60014a = r3
            java.lang.Object r11 = Nj.H.e(r4, r10)
            if (r11 != r0) goto L3c
            return r0
        L3c:
            r10 = r8
        L3d:
            java.lang.Object r10 = r10.get()
            Nj.r0 r10 = (Nj.InterfaceC1721r0) r10
            if (r10 == 0) goto L48
            r10.a(r2)
        L48:
            return r11
    }
}
