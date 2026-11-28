package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements Zg.t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Zg.u.c f28542e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N2.c f28543f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f28544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f28545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Zg.m> f28546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zg.u.f f28547d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$1", f = "SessionDatastore.kt", l = {82}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Zg.u f28549b;

        /* JADX INFO: renamed from: Zg.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0324a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Zg.u f28550a;

            public C0324a(Zg.u r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f28550a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    Zg.m r1 = (Zg.m) r1
                    Zg.u r0 = r0.f28550a
                    java.util.concurrent.atomic.AtomicReference<Zg.m> r0 = r0.f28546c
                    r0.set(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(Zg.u r1, kotlin.coroutines.Continuation<? super Zg.u.a> r2) {
                r0 = this;
                r0.f28549b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Zg.u$a r1 = new Zg.u$a
                Zg.u r0 = r0.f28549b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Zg.u$a r0 = (Zg.u.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f28548a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2a
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Zg.u r5 = r4.f28549b
                Zg.u$f r1 = r5.f28547d
                Zg.u$a$a r3 = new Zg.u$a$a
                r3.<init>(r5)
                r4.f28548a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L2a
                return r0
            L2a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<K2.C1574b, O2.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Zg.u.b f28551a = null;

        static {
                Zg.u$b r0 = new Zg.u$b
                r1 = 1
                r0.<init>(r1)
                Zg.u.b.f28551a = r0
                return
        }

        @Override // p308oi.l
        public final O2.e invoke(K2.C1574b r1) {
                r0 = this;
                K2.b r1 = (K2.C1574b) r1
                java.lang.String r0 = "ex"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 33
                if (r0 < r1) goto L17
                java.lang.String r0 = p385sg.f.a()
                java.lang.String r1 = "myProcessName()"
                kotlin.jvm.internal.l.f(r0, r1)
                goto L21
            L17:
                java.lang.String r0 = android.app.Application.getProcessName()
                if (r0 == 0) goto L1e
                goto L21
            L1e:
                p384se.f.a()
            L21:
                O2.a r0 = O2.f.a()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<java.lang.Object>[] f28552a = null;

        static {
                kotlin.jvm.internal.z r0 = new kotlin.jvm.internal.z
                java.lang.Class<Zg.u$c> r1 = Zg.u.c.class
                java.lang.String r2 = "dataStore"
                java.lang.String r3 = "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"
                r0.<init>(r2, r3, r1)
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.o r0 = r1.h(r0)
                r1 = 1
                vi.l[] r1 = new p445vi.l[r1]
                r2 = 0
                r1[r2] = r0
                Zg.u.c.f28552a = r1
                return
        }

        public c() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final O2.e.a<java.lang.String> f28553a = null;

        static {
                java.lang.String r0 = "session_id"
                O2.e$a r0 = O2.h.d(r0)
                Zg.u.d.f28553a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$firebaseSessionDataFlow$1", f = "SessionDatastore.kt", l = {76}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super O2.e>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f28555b;

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super O2.e> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                Zg.u$e r0 = new Zg.u$e
                r2 = 3
                r0.<init>(r2, r3)
                r0.f28555b = r1
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f28554a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2a
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Qj.h r5 = r4.f28555b
                O2.a r1 = O2.f.a()
                r3 = 0
                r4.f28555b = r3
                r4.f28554a = r2
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L2a
                return r0
            L2a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements Qj.InterfaceC1832g<Zg.m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.C1850z f28556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Zg.u f28557b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f28558a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Zg.u f28559b;

            /* JADX INFO: renamed from: Zg.u$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2", f = "SessionDatastore.kt", l = {223}, m = "emit")
            public static final class C0325a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f28560a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f28561b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Zg.u.f.a f28562c;

                public C0325a(Zg.u.f.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f28562c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f28560a = r2
                        int r2 = r1.f28561b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f28561b = r2
                        Zg.u$f$a r2 = r1.f28562c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1, Zg.u r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f28558a = r1
                    r0.f28559b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof Zg.u.f.a.C0325a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Zg.u$f$a$a r0 = (Zg.u.f.a.C0325a) r0
                    int r1 = r0.f28561b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f28561b = r1
                    goto L18
                L13:
                    Zg.u$f$a$a r0 = new Zg.u$f$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f28560a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f28561b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L53
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    O2.e r5 = (O2.e) r5
                    Zg.u$c r6 = Zg.u.f28542e
                    Zg.u r6 = r4.f28559b
                    r6.getClass()
                    Zg.m r6 = new Zg.m
                    O2.e$a<java.lang.String> r2 = Zg.u.d.f28553a
                    java.lang.Object r5 = r5.c(r2)
                    java.lang.String r5 = (java.lang.String) r5
                    r6.<init>(r5)
                    r0.f28561b = r3
                    Qj.h r4 = r4.f28558a
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L53
                    return r1
                L53:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public f(Qj.C1850z r1, Zg.u r2) {
                r0 = this;
                r0.<init>()
                r0.f28556a = r1
                r0.f28557b = r2
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super Zg.m> r3, kotlin.coroutines.Continuation r4) {
                r2 = this;
                Zg.u$f$a r0 = new Zg.u$f$a
                Zg.u r1 = r2.f28557b
                r0.<init>(r3, r1)
                Qj.z r2 = r2.f28556a
                java.lang.Object r2 = r2.collect(r0, r4)
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                if (r2 != r3) goto L12
                return r2
            L12:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$updateSessionId$1", f = "SessionDatastore.kt", l = {89}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Zg.u f28564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f28565c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$updateSessionId$1$1", f = "SessionDatastore.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f28566a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f28567b;

            public a(java.lang.String r1, kotlin.coroutines.Continuation<? super Zg.u.g.a> r2) {
                    r0 = this;
                    r0.f28567b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    Zg.u$g$a r0 = new Zg.u$g$a
                    java.lang.String r1 = r1.f28567b
                    r0.<init>(r1, r3)
                    r0.f28566a = r2
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    O2.a r1 = (O2.a) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Zg.u$g$a r0 = (Zg.u.g.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    java.lang.Object r2 = r1.f28566a
                    O2.a r2 = (O2.a) r2
                    O2.e$a<java.lang.String> r0 = Zg.u.d.f28553a
                    O2.e$a<java.lang.String> r0 = Zg.u.d.f28553a
                    java.lang.String r1 = r1.f28567b
                    r2.h(r0, r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public g(Zg.u r1, java.lang.String r2, kotlin.coroutines.Continuation<? super Zg.u.g> r3) {
                r0 = this;
                r0.f28564b = r1
                r0.f28565c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Zg.u$g r2 = new Zg.u$g
                Zg.u r0 = r1.f28564b
                java.lang.String r1 = r1.f28565c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Zg.u$g r0 = (Zg.u.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f28563a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)     // Catch: java.io.IOException -> L3f
                goto L43
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                Zg.u$c r6 = Zg.u.f28542e     // Catch: java.io.IOException -> L3f
                Zg.u r1 = r5.f28564b     // Catch: java.io.IOException -> L3f
                android.content.Context r1 = r1.f28544a     // Catch: java.io.IOException -> L3f
                r6.getClass()     // Catch: java.io.IOException -> L3f
                N2.c r6 = Zg.u.f28543f     // Catch: java.io.IOException -> L3f
                vi.l<java.lang.Object>[] r3 = Zg.u.c.f28552a     // Catch: java.io.IOException -> L3f
                r4 = 0
                r3 = r3[r4]     // Catch: java.io.IOException -> L3f
                java.lang.Object r6 = r6.a(r1, r3)     // Catch: java.io.IOException -> L3f
                K2.i r6 = (K2.InterfaceC1581i) r6     // Catch: java.io.IOException -> L3f
                Zg.u$g$a r1 = new Zg.u$g$a     // Catch: java.io.IOException -> L3f
                java.lang.String r3 = r5.f28565c     // Catch: java.io.IOException -> L3f
                r4 = 0
                r1.<init>(r3, r4)     // Catch: java.io.IOException -> L3f
                r5.f28563a = r2     // Catch: java.io.IOException -> L3f
                java.lang.Object r5 = O2.j.f(r6, r1, r5)     // Catch: java.io.IOException -> L3f
                if (r5 != r0) goto L43
                return r0
            L3f:
                r5 = move-exception
                r5.toString()
            L43:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    static {
            Zg.u$c r0 = new Zg.u$c
            r0.<init>()
            Zg.u.f28542e = r0
            java.lang.String r0 = Zg.s.f28540a
            L2.b r1 = new L2.b
            Zg.u$b r2 = Zg.u.b.f28551a
            r1.<init>(r2)
            r2 = 12
            r3 = 0
            N2.c r0 = Eg.b.e(r0, r1, r3, r2)
            Zg.u.f28543f = r0
            return
    }

    public u(android.content.Context r5, p108ei.e r6) {
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.<init>()
            r4.f28544a = r5
            r4.f28545b = r6
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r4.f28546c = r0
            Zg.u$c r0 = Zg.u.f28542e
            r0.getClass()
            vi.l<java.lang.Object>[] r0 = Zg.u.c.f28552a
            r1 = 0
            r0 = r0[r1]
            N2.c r1 = Zg.u.f28543f
            java.lang.Object r5 = r1.a(r5, r0)
            K2.i r5 = (K2.InterfaceC1581i) r5
            Qj.g r5 = r5.getData()
            Zg.u$e r0 = new Zg.u$e
            r1 = 3
            r2 = 0
            r0.<init>(r1, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r5, r0)
            Zg.u$f r5 = new Zg.u$f
            r5.<init>(r3, r4)
            r4.f28547d = r5
            Uj.d r5 = Nj.H.a(r6)
            Zg.u$a r6 = new Zg.u$a
            r6.<init>(r4, r2)
            Nj.C1699g.c(r5, r2, r2, r6, r1)
            return
    }

    @Override // Zg.t
    public final java.lang.String a() {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<Zg.m> r0 = r0.f28546c
            java.lang.Object r0 = r0.get()
            Zg.m r0 = (Zg.m) r0
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.f28528a
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // Zg.t
    public final void b(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "sessionId"
            kotlin.jvm.internal.l.g(r4, r0)
            ei.e r0 = r3.f28545b
            Uj.d r0 = Nj.H.a(r0)
            Zg.u$g r1 = new Zg.u$g
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
