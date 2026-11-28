package K2;

/* JADX INFO: renamed from: K2.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", l = {72, 74, 100}, m = "invokeSuspend")
public final class C1587o extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K2.C1576d f10064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f10066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f10067d;

    /* JADX INFO: renamed from: K2.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", l = {102}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super K2.k0<java.lang.Object>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K2.C1585m<java.lang.Object> f10069b;

        public a(K2.C1585m<java.lang.Object> r1, kotlin.coroutines.Continuation<? super K2.C1587o.a> r2) {
                r0 = this;
                r0.f10069b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                K2.o$a r1 = new K2.o$a
                K2.m<java.lang.Object> r0 = r0.f10069b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super K2.k0<java.lang.Object>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K2.o$a r0 = (K2.C1587o.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f10068a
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
                r3.f10068a = r2
                K2.m<java.lang.Object> r4 = r3.f10069b
                java.lang.Object r3 = K2.C1585m.d(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: K2.o$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<K2.k0<java.lang.Object>, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f10070a;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                K2.o$b r1 = new K2.o$b
                r0 = 2
                r1.<init>(r0, r3)
                r1.f10070a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(K2.k0<java.lang.Object> r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                K2.k0 r1 = (K2.k0) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K2.o$b r0 = (K2.C1587o.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r1 = r1.f10070a
                K2.k0 r1 = (K2.k0) r1
                boolean r1 = r1 instanceof K2.W
                r1 = r1 ^ 1
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: K2.o$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<K2.k0<java.lang.Object>, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f10071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K2.k0<java.lang.Object> f10072b;

        public c(K2.k0<java.lang.Object> r1, kotlin.coroutines.Continuation<? super K2.C1587o.c> r2) {
                r0 = this;
                r0.f10072b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                K2.o$c r0 = new K2.o$c
                K2.k0<java.lang.Object> r1 = r1.f10072b
                r0.<init>(r1, r3)
                r0.f10071a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(K2.k0<java.lang.Object> r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                K2.k0 r1 = (K2.k0) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K2.o$c r0 = (K2.C1587o.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f10071a
                K2.k0 r2 = (K2.k0) r2
                boolean r0 = r2 instanceof K2.C1576d
                if (r0 == 0) goto L17
                int r2 = r2.f10033a
                K2.k0<java.lang.Object> r1 = r1.f10072b
                int r1 = r1.f10033a
                if (r2 > r1) goto L17
                r1 = 1
                goto L18
            L17:
                r1 = 0
            L18:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: K2.o$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", l = {116}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<java.lang.Object>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K2.C1585m<java.lang.Object> f10074b;

        public d(K2.C1585m<java.lang.Object> r1, kotlin.coroutines.Continuation<? super K2.C1587o.d> r2) {
                r0 = this;
                r0.f10074b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<java.lang.Object> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                K2.o$d r1 = new K2.o$d
                K2.m<java.lang.Object> r0 = r0.f10074b
                r1.<init>(r0, r3)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f10073a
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
                r3.f10073a = r2
                K2.m<java.lang.Object> r4 = r3.f10074b
                java.lang.Object r3 = K2.C1585m.b(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: K2.o$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Qj.InterfaceC1832g<java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.F f10075a;

        /* JADX INFO: renamed from: K2.o$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f10076a;

            /* JADX INFO: renamed from: K2.o$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", l = {223}, m = "emit")
            public static final class C0084a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f10077a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f10078b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ K2.C1587o.e.a f10079c;

                public C0084a(K2.C1587o.e.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f10079c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f10077a = r2
                        int r2 = r1.f10078b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f10078b = r2
                        K2.o$e$a r2 = r1.f10079c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f10076a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof K2.C1587o.e.a.C0084a
                    if (r0 == 0) goto L13
                    r0 = r6
                    K2.o$e$a$a r0 = (K2.C1587o.e.a.C0084a) r0
                    int r1 = r0.f10078b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f10078b = r1
                    goto L18
                L13:
                    K2.o$e$a$a r0 = new K2.o$e$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f10077a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f10078b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L4b
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    K2.k0 r5 = (K2.k0) r5
                    boolean r6 = r5 instanceof K2.a0
                    if (r6 != 0) goto L65
                    boolean r6 = r5 instanceof K2.C1576d
                    if (r6 == 0) goto L4e
                    K2.d r5 = (K2.C1576d) r5
                    T r5 = r5.f9980b
                    r0.f10078b = r3
                    Qj.h r4 = r4.f10076a
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4b
                    return r1
                L4b:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
                L4e:
                    boolean r4 = r5 instanceof K2.W
                    if (r4 == 0) goto L53
                    goto L55
                L53:
                    boolean r3 = r5 instanceof K2.n0
                L55:
                    if (r3 == 0) goto L5f
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
                    r4.<init>(r5)
                    throw r4
                L5f:
                    ai.n r4 = new ai.n
                    r4.<init>()
                    throw r4
                L65:
                    K2.a0 r5 = (K2.a0) r5
                    java.lang.Throwable r4 = r5.f9974b
                    throw r4
            }
        }

        public e(Qj.F r1) {
                r0 = this;
                r0.<init>()
                r0.f10075a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                K2.o$e$a r0 = new K2.o$e$a
                r0.<init>(r2)
                Qj.F r1 = r1.f10075a
                java.lang.Object r1 = r1.collect(r0, r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L10
                return r1
            L10:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C1587o(K2.C1585m<java.lang.Object> r1, kotlin.coroutines.Continuation<? super K2.C1587o> r2) {
            r0 = this;
            r0.f10067d = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            K2.o r0 = new K2.o
            K2.m<java.lang.Object> r1 = r1.f10067d
            r0.<init>(r1, r3)
            r0.f10066c = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K2.o r0 = (K2.C1587o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f10065b
            r2 = 3
            r3 = 1
            K2.m<java.lang.Object> r4 = r9.f10067d
            r5 = 2
            r6 = 0
            if (r1 == 0) goto L32
            if (r1 == r3) goto L29
            if (r1 == r5) goto L1f
            if (r1 != r2) goto L17
            p020ai.r.b(r10)
            goto Lbc
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1f:
            K2.d r1 = r9.f10064a
            java.lang.Object r3 = r9.f10066c
            Qj.h r3 = (Qj.InterfaceC1833h) r3
            p020ai.r.b(r10)
            goto L7c
        L29:
            java.lang.Object r1 = r9.f10066c
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r10)
            r3 = r1
            goto L51
        L32:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f10066c
            Qj.h r10 = (Qj.InterfaceC1833h) r10
            r9.f10066c = r10
            r9.f10065b = r3
            Nj.G r1 = r4.f10049c
            ei.e r1 = r1.getCoroutineContext()
            K2.B r3 = new K2.B
            r3.<init>(r4, r6)
            java.lang.Object r1 = Nj.C1699g.f(r1, r3, r9)
            if (r1 != r0) goto L4f
            goto Lbb
        L4f:
            r3 = r10
            r10 = r1
        L51:
            r1 = r10
            K2.k0 r1 = (K2.k0) r1
            boolean r10 = r1 instanceof K2.C1576d
            if (r10 == 0) goto L6d
            r10 = r1
            K2.d r10 = (K2.C1576d) r10
            T r10 = r10.f9980b
            r9.f10066c = r3
            r7 = r1
            K2.d r7 = (K2.C1576d) r7
            r9.f10064a = r7
            r9.f10065b = r5
            java.lang.Object r10 = r3.emit(r10, r9)
            if (r10 != r0) goto L7c
            goto Lbb
        L6d:
            boolean r10 = r1 instanceof K2.n0
            if (r10 != 0) goto Lc4
            boolean r10 = r1 instanceof K2.a0
            if (r10 != 0) goto Lbf
            boolean r10 = r1 instanceof K2.W
            if (r10 == 0) goto L7c
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L7c:
            K2.K r10 = r4.f10054h
            java.lang.Object r10 = r10.f9928a
            Qj.y0 r10 = (Qj.y0) r10
            K2.o$a r7 = new K2.o$a
            r7.<init>(r4, r6)
            Qj.y r8 = new Qj.y
            r8.<init>(r10, r7)
            K2.o$b r10 = new K2.o$b
            r10.<init>(r5, r6)
            Qj.K r5 = new Qj.K
            r5.<init>(r8, r10)
            K2.o$c r10 = new K2.o$c
            r10.<init>(r1, r6)
            Qj.F r1 = new Qj.F
            r1.<init>(r5, r10)
            K2.o$e r10 = new K2.o$e
            r10.<init>(r1)
            K2.o$d r1 = new K2.o$d
            r1.<init>(r4, r6)
            Qj.v r4 = new Qj.v
            r4.<init>(r10, r1)
            r9.f10066c = r6
            r9.f10064a = r6
            r9.f10065b = r2
            java.lang.Object r9 = com.apple.android.music.library3.Q0.q(r3, r4, r9)
            if (r9 != r0) goto Lbc
        Lbb:
            return r0
        Lbc:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lbf:
            K2.a0 r1 = (K2.a0) r1
            java.lang.Throwable r9 = r1.f9974b
            throw r9
        Lc4:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            r9.<init>(r10)
            throw r9
    }
}
