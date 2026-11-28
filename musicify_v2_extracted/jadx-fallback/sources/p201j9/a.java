package p201j9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements java.lang.Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f60359c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Thread.UncaughtExceptionHandler f60360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.C1706j0 f60361b;

    /* JADX INFO: renamed from: j9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0720a {
        public static void a() {
                java.lang.String r0 = "AppleMusicApplicationCrash"
                java.lang.String r1 = "installHandler"
                R6.b.m(r0, r1)
                java.lang.Thread$UncaughtExceptionHandler r1 = java.lang.Thread.getDefaultUncaughtExceptionHandler()
                boolean r1 = r1 instanceof p201j9.a
                if (r1 != 0) goto L1c
                java.lang.String r1 = "installHandler - safe"
                R6.b.m(r0, r1)
                j9.a r0 = new j9.a
                r0.<init>()
                java.lang.Thread.setDefaultUncaughtExceptionHandler(r0)
            L1c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.log.AppleMusicApplicationCrashHandler$uncaughtException$1", f = "AppleMusicApplicationCrashHandler.kt", l = {33}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p201j9.a f60363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Thread f60364c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.Throwable f60365d;

        /* JADX INFO: renamed from: j9.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.log.AppleMusicApplicationCrashHandler$uncaughtException$1$1", f = "AppleMusicApplicationCrashHandler.kt", l = {36, 49}, m = "invokeSuspend")
        public static final class C0721a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f60366a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.Throwable f60367b;

            public C0721a(java.lang.Throwable r1, kotlin.coroutines.Continuation<? super j9.a.b.C0721a> r2) {
                    r0 = this;
                    r0.f60367b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    j9.a$b$a r1 = new j9.a$b$a
                    java.lang.Throwable r0 = r0.f60367b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    j9.a$b$a r0 = (j9.a.b.C0721a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                    r8 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r8.f60366a
                    r2 = 0
                    r3 = 2
                    java.lang.String r4 = "a"
                    r5 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r5) goto L1c
                    if (r1 != r3) goto L14
                    p020ai.r.b(r9)
                    goto L87
                L14:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L1c:
                    p020ai.r.b(r9)
                    goto L37
                L20:
                    p020ai.r.b(r9)
                    ja.c r9 = p202ja.C5107c.f60731a
                    r8.f60366a = r5
                    r9.getClass()
                    ja.E0 r9 = p202ja.C5107c.f()
                    O2.e$a<java.lang.Boolean> r1 = p202ja.C5107c.f60714J
                    java.lang.Object r9 = r9.f(r1, r8)
                    if (r9 != r0) goto L37
                    goto L86
                L37:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    if (r9 == 0) goto L40
                    boolean r9 = r9.booleanValue()
                    goto L41
                L40:
                    r9 = r5
                L41:
                    if (r9 == 0) goto L65
                    R6.b.f16947d = r5
                    java.lang.Throwable r9 = r8.f60367b
                    java.lang.String r1 = r9.toString()
                    java.lang.String r9 = android.util.Log.getStackTraceString(r9)
                    java.lang.Object[] r9 = new java.lang.Object[]{r1, r9}
                    java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r3)
                    java.lang.String r1 = "Exception: %s\n%s"
                    java.lang.String r9 = java.lang.String.format(r1, r9)
                    R6.b.f(r4, r9, r5)
                    java.lang.String r9 = "After Saving setPendingSendLogFile"
                    R6.b.f(r4, r9, r2)
                L65:
                    ja.c r9 = p202ja.C5107c.f60731a
                    long r6 = java.lang.System.currentTimeMillis()
                    r8.f60366a = r3
                    r9.getClass()
                    ja.E0 r9 = p202ja.C5107c.f()
                    java.lang.Long r1 = new java.lang.Long
                    r1.<init>(r6)
                    O2.e$a<java.lang.Long> r3 = p202ja.C5107c.f60720P
                    java.lang.Object r8 = r9.g(r3, r1, r8)
                    if (r8 != r0) goto L82
                    goto L84
                L82:
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                L84:
                    if (r8 != r0) goto L87
                L86:
                    return r0
                L87:
                    java.lang.String r8 = "After Saving setNewestCrashTime"
                    R6.b.f(r4, r8, r2)
                    com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
                    android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
                    android.content.SharedPreferences r8 = android.preference.PreferenceManager.getDefaultSharedPreferences(r8)
                    android.content.SharedPreferences$Editor r8 = r8.edit()
                    java.lang.String r9 = "key_reset_http_cache_on_next_context_create"
                    r8.putBoolean(r9, r5)
                    r8.commit()
                    java.lang.String r8 = "After Saving setResetHttpCrashOnNextContextCreate"
                    int r8 = R6.b.f(r4, r8, r2)
                    java.lang.Integer r9 = new java.lang.Integer
                    r9.<init>(r8)
                    return r9
            }
        }

        public b(p201j9.a r1, java.lang.Thread r2, java.lang.Throwable r3, kotlin.coroutines.Continuation<? super j9.a.b> r4) {
                r0 = this;
                r0.f60363b = r1
                r0.f60364c = r2
                r0.f60365d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                j9.a$b r3 = new j9.a$b
                java.lang.Thread r0 = r2.f60364c
                java.lang.Throwable r1 = r2.f60365d
                j9.a r2 = r2.f60363b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                j9.a$b r0 = (j9.a.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
                r16 = this;
                r0 = r16
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f60362a
                java.lang.Thread r3 = r0.f60364c
                j9.a r4 = r0.f60363b
                java.lang.Throwable r5 = r0.f60365d
                r6 = 1
                java.lang.String r7 = "After Saving uncaughtException"
                java.lang.Thread$UncaughtExceptionHandler r4 = r4.f60360a
                java.lang.String r8 = "Calling UncaughtExceptionHandler.uncaughtException()"
                r9 = 0
                java.lang.String r12 = "a"
                if (r2 == 0) goto L2b
                if (r2 != r6) goto L23
                p020ai.r.b(r17)     // Catch: java.lang.Throwable -> L20
                r0 = r17
                goto L44
            L20:
                r0 = move-exception
                r14 = r0
                goto L55
            L23:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2b:
                p020ai.r.b(r17)
                java.lang.String r2 = "uncaughtException()"
                R6.b.f(r12, r2, r9)
                j9.a$b$a r2 = new j9.a$b$a     // Catch: java.lang.Throwable -> L20
                r10 = 0
                r2.<init>(r5, r10)     // Catch: java.lang.Throwable -> L20
                r0.f60362a = r6     // Catch: java.lang.Throwable -> L20
                r10 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r0 = Nj.S0.b(r10, r2, r0)     // Catch: java.lang.Throwable -> L20
                if (r0 != r1) goto L44
                return r1
            L44:
                java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L20
                r0.intValue()     // Catch: java.lang.Throwable -> L20
                R6.b.f(r12, r8, r9)
                if (r4 == 0) goto L51
            L4e:
                r4.uncaughtException(r3, r5)
            L51:
                R6.b.f(r12, r7, r9)
                goto L67
            L55:
                java.lang.String r13 = "Error persisting diagnostics state during crash handling"
                W6.a r10 = R6.b.f16945b     // Catch: java.lang.Throwable -> L6a
                if (r10 != 0) goto L5c
                goto L61
            L5c:
                r15 = 0
                r11 = 6
                r10.a(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L6a
            L61:
                R6.b.f(r12, r8, r9)
                if (r4 == 0) goto L51
                goto L4e
            L67:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L6a:
                r0 = move-exception
                R6.b.f(r12, r8, r9)
                if (r4 == 0) goto L73
                r4.uncaughtException(r3, r5)
            L73:
                R6.b.f(r12, r7, r9)
                throw r0
        }
    }

    public a() {
            r2 = this;
            r2.<init>()
            java.lang.Thread$UncaughtExceptionHandler r0 = java.lang.Thread.getDefaultUncaughtExceptionHandler()
            r2.f60360a = r0
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            java.lang.String r1 = "newSingleThreadExecutor(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            Nj.j0 r1 = new Nj.j0
            r1.<init>(r0)
            r2.f60361b = r1
            return
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(java.lang.Thread r4, java.lang.Throwable r5) {
            r3 = this;
            java.lang.String r0 = "t"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r5, r0)
            Nj.j0 r0 = r3.f60361b
            Uj.d r0 = Nj.H.a(r0)
            j9.a$b r1 = new j9.a$b
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
