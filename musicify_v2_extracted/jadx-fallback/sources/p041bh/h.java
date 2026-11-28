package p041bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f36191c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<java.lang.Double> f36192d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f36193e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f36194f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<java.lang.Long> f36195g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K2.InterfaceC1581i<O2.e> f36196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p041bh.e f36197b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.settings.SettingsCache$1", f = "SettingsCache.kt", l = {46}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p041bh.h f36198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p041bh.h f36200c;

        public a(p041bh.h r1, kotlin.coroutines.Continuation<? super bh.h.a> r2) {
                r0 = this;
                r0.f36200c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                bh.h$a r1 = new bh.h$a
                bh.h r0 = r0.f36200c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                bh.h$a r0 = (bh.h.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f36199b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                bh.h r4 = r4.f36198a
                p020ai.r.b(r5)
                goto L30
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                bh.h r5 = r4.f36200c
                K2.i<O2.e> r1 = r5.f36196a
                Qj.g r1 = r1.getData()
                r4.f36198a = r5
                r4.f36199b = r2
                java.lang.Object r4 = com.apple.android.music.library3.Q0.v(r1, r4)
                if (r4 != r0) goto L2d
                return r0
            L2d:
                r3 = r5
                r5 = r4
                r4 = r3
            L30:
                O2.e r5 = (O2.e) r5
                O2.a r5 = r5.e()
                p041bh.h.a(r4, r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            java.lang.String r0 = "firebase_sessions_enabled"
            O2.e$a r0 = O2.h.a(r0)
            p041bh.h.f36191c = r0
            O2.e$a r0 = new O2.e$a
            java.lang.String r1 = "firebase_sessions_sampling_rate"
            r0.<init>(r1)
            p041bh.h.f36192d = r0
            java.lang.String r0 = "firebase_sessions_restart_timeout"
            O2.e$a r0 = O2.h.b(r0)
            p041bh.h.f36193e = r0
            java.lang.String r0 = "firebase_sessions_cache_duration"
            O2.e$a r0 = O2.h.b(r0)
            p041bh.h.f36194f = r0
            java.lang.String r0 = "firebase_sessions_cache_updated_time"
            O2.e$a r0 = O2.h.c(r0)
            p041bh.h.f36195g = r0
            return
    }

    public h(K2.InterfaceC1581i<O2.e> r2) {
            r1 = this;
            r1.<init>()
            r1.f36196a = r2
            bh.h$a r2 = new bh.h$a
            r0 = 0
            r2.<init>(r1, r0)
            Nj.C1699g.e(r2)
            return
    }

    public static final void a(p041bh.h r6, O2.e r7) {
            r6.getClass()
            bh.e r0 = new bh.e
            O2.e$a<java.lang.Boolean> r1 = p041bh.h.f36191c
            java.lang.Object r1 = r7.c(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            O2.e$a<java.lang.Double> r2 = p041bh.h.f36192d
            java.lang.Object r2 = r7.c(r2)
            java.lang.Double r2 = (java.lang.Double) r2
            O2.e$a<java.lang.Integer> r3 = p041bh.h.f36193e
            java.lang.Object r3 = r7.c(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            O2.e$a<java.lang.Integer> r4 = p041bh.h.f36194f
            java.lang.Object r4 = r7.c(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            O2.e$a<java.lang.Long> r5 = p041bh.h.f36195g
            java.lang.Object r7 = r7.c(r5)
            r5 = r7
            java.lang.Long r5 = (java.lang.Long) r5
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f36197b = r0
            return
    }

    public final boolean b() {
            r5 = this;
            bh.e r5 = r5.f36197b
            r0 = 0
            java.lang.String r1 = "sessionConfigs"
            if (r5 == 0) goto L2f
            if (r5 == 0) goto L2b
            java.lang.Long r0 = r5.f36180e
            if (r0 == 0) goto L29
            java.lang.Integer r5 = r5.f36179d
            if (r5 == 0) goto L29
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r0.longValue()
            long r1 = r1 - r3
            r0 = 1000(0x3e8, float:1.401E-42)
            long r3 = (long) r0
            long r1 = r1 / r3
            int r5 = r5.intValue()
            long r3 = (long) r5
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto L29
            r5 = 0
            return r5
        L29:
            r5 = 1
            return r5
        L2b:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L2f:
            kotlin.jvm.internal.l.m(r1)
            throw r0
    }

    public final java.lang.Object c(O2.e.a r6, java.lang.Object r7, p150gi.c r8) {
            r5 = this;
            boolean r0 = r8 instanceof p041bh.i
            if (r0 == 0) goto L13
            r0 = r8
            bh.i r0 = (p041bh.i) r0
            int r1 = r0.f36203c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36203c = r1
            goto L18
        L13:
            bh.i r0 = new bh.i
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f36201a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f36203c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r8)     // Catch: java.io.IOException -> L43
            goto L47
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p020ai.r.b(r8)
            K2.i<O2.e> r8 = r5.f36196a     // Catch: java.io.IOException -> L43
            bh.j r2 = new bh.j     // Catch: java.io.IOException -> L43
            r4 = 0
            r2.<init>(r7, r6, r5, r4)     // Catch: java.io.IOException -> L43
            r0.f36203c = r3     // Catch: java.io.IOException -> L43
            java.lang.Object r5 = O2.j.f(r8, r2, r0)     // Catch: java.io.IOException -> L43
            if (r5 != r1) goto L47
            return r1
        L43:
            r5 = move-exception
            r5.toString()
        L47:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
