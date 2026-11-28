package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AMApplicationObserver extends android.content.BroadcastReceiver implements androidx.lifecycle.A, android.app.Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f37857h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f37858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.N f37859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f37862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f37863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ah.a f37864g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends N8.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.AMApplicationObserver.a f37865a = null;

        static {
                com.apple.android.music.AMApplicationObserver$a r0 = new com.apple.android.music.AMApplicationObserver$a
                r0.<init>()
                com.apple.android.music.AMApplicationObserver.a.f37865a = r0
                return
        }

        @Override // N8.b, N8.q
        public final java.lang.String getRefApp() {
                r1 = this;
                kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
                r1.<init>()
                java.lang.String r0 = ""
                r1.f62969a = r0
                T r1 = r1.f62969a
                java.lang.String r1 = (java.lang.String) r1
                return r1
        }

        @Override // N8.b, N8.q
        public final java.lang.String getRefUrl() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37866a = null;

        static {
                androidx.lifecycle.u$a[] r0 = androidx.lifecycle.AbstractC2922u.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_STOP     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_START     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_PAUSE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.AMApplicationObserver.b.f37866a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.AMApplicationObserver$initiateLoggedInState$1", f = "AMApplicationObserver.kt", l = {461}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37867a;

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.AMApplicationObserver$c r0 = new com.apple.android.music.AMApplicationObserver$c
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.AMApplicationObserver$c r0 = (com.apple.android.music.AMApplicationObserver.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f37867a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Qb.a r4 = Qb.a.f15781a
                r3.f37867a = r2
                r4.getClass()
                r1 = 2
                java.lang.Object r3 = Qb.a.d(r4, r2, r3, r1)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.AMApplicationObserver$initiateLoggedInState$2", f = "AMApplicationObserver.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.AMApplicationObserver$d r0 = new com.apple.android.music.AMApplicationObserver$d
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.AMApplicationObserver$d r0 = (com.apple.android.music.AMApplicationObserver.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                ja.u0 r1 = p202ja.C5143u0.f60961a
                r1.getClass()
                ja.E0 r1 = p202ja.C5143u0.j()
                java.lang.Boolean r2 = java.lang.Boolean.TRUE
                O2.e$a<java.lang.Boolean> r0 = p202ja.C5143u0.f60965e
                java.lang.Object r1 = r1.d(r0, r2)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L26
                com.apple.android.music.utils.x0 r1 = new com.apple.android.music.utils.x0
                r1.<init>()
                r1.run()
            L26:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                boolean r0 = com.apple.android.music.AMApplicationObserver.f37857h
                com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
                if (r0 == 0) goto Lb
                r0.recordException(r2)
            Lb:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.AMApplicationObserver$onAppCreatedOrForegrounded$2", f = "AMApplicationObserver.kt", l = {210, 213}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.AMApplicationObserver f37869b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Dh.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.AMApplicationObserver.f.a<T> f37870a = null;

            static {
                    com.apple.android.music.AMApplicationObserver$f$a r0 = new com.apple.android.music.AMApplicationObserver$f$a
                    r0.<init>()
                    com.apple.android.music.AMApplicationObserver.f.a.f37870a = r0
                    return
            }

            @Override // Dh.e
            public final void accept(java.lang.Object r6) {
                    r5 = this;
                    v6.b r6 = (p434v6.b) r6
                    java.lang.String r5 = "contextEvent"
                    kotlin.jvm.internal.l.g(r6, r5)
                    com.apple.android.medialibrary.results.SVMediaError r5 = r6.f77400a
                    byte[] r6 = r6.f77401b
                    boolean r0 = com.apple.android.music.AMApplicationObserver.f37857h
                    java.util.Objects.toString(r5)
                    com.apple.android.medialibrary.results.SVMediaError$a r5 = r5.code()
                    com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
                    if (r5 != r0) goto L6d
                    int r5 = r6.length
                    if (r5 != 0) goto L1c
                    goto L6d
                L1c:
                    int r5 = com.apple.android.music.medialibrary.b.f45411a
                    java.lang.Class<com.apple.android.music.medialibrary.b> r5 = com.apple.android.music.medialibrary.b.class
                    monitor-enter(r5)
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> L5d
                    android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L5d
                    java.lang.String r1 = "context.tmp"
                    r2 = 0
                    java.io.FileOutputStream r3 = r0.openFileOutput(r1, r2)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    byte[] r6 = android.util.Base64.encode(r6, r2)     // Catch: java.lang.Throwable -> L5f
                    r3.write(r6)     // Catch: java.lang.Throwable -> L5f
                    kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L5f
                    r3.close()     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    java.io.File r2 = r0.getFilesDir()     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    r6.<init>(r2, r1)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    java.io.File r3 = r0.getFilesDir()     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    java.lang.String r4 = "context"
                    r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    boolean r6 = r6.renameTo(r2)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    if (r6 == 0) goto L55
                    goto L69
                L55:
                    java.io.IOException r6 = new java.io.IOException     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    java.lang.String r2 = "Failed to rename temp file to context"
                    r6.<init>(r2)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    throw r6     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                L5d:
                    r6 = move-exception
                    goto L6b
                L5f:
                    r6 = move-exception
                    throw r6     // Catch: java.lang.Throwable -> L61
                L61:
                    r2 = move-exception
                    Bd.c.g(r3, r6)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                    throw r2     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L66
                L66:
                    r0.deleteFile(r1)     // Catch: java.lang.Throwable -> L5d
                L69:
                    monitor-exit(r5)
                    goto L6d
                L6b:
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L5d
                    throw r6
                L6d:
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Dh.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.AMApplicationObserver.f.b<T> f37871a = null;

            static {
                    com.apple.android.music.AMApplicationObserver$f$b r0 = new com.apple.android.music.AMApplicationObserver$f$b
                    r0.<init>()
                    com.apple.android.music.AMApplicationObserver.f.b.f37871a = r0
                    return
            }

            @Override // Dh.e
            public final void accept(java.lang.Object r1) {
                    r0 = this;
                    java.lang.Throwable r1 = (java.lang.Throwable) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.l.g(r1, r0)
                    F9.o.e()
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.AMApplicationObserver$onAppCreatedOrForegrounded$2$foregroundCount$1", f = "AMApplicationObserver.kt", l = {}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {
            public c() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.AMApplicationObserver$f$c r0 = new com.apple.android.music.AMApplicationObserver$f$c
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.AMApplicationObserver$f$c r0 = (com.apple.android.music.AMApplicationObserver.f.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    ja.c r1 = p202ja.C5107c.f60731a
                    r1.getClass()
                    ja.E0 r1 = p202ja.C5107c.f()
                    r2 = 0
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    O2.e$a<java.lang.Integer> r0 = p202ja.C5107c.f60741f
                    java.lang.Object r1 = r1.d(r0, r2)
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r1 = r1.intValue()
                    java.lang.Integer r2 = new java.lang.Integer
                    r2.<init>(r1)
                    return r2
            }
        }

        public f(com.apple.android.music.AMApplicationObserver r1, kotlin.coroutines.Continuation<? super com.apple.android.music.AMApplicationObserver.f> r2) {
                r0 = this;
                r0.f37869b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.AMApplicationObserver$f r1 = new com.apple.android.music.AMApplicationObserver$f
                com.apple.android.music.AMApplicationObserver r0 = r0.f37869b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.AMApplicationObserver$f r0 = (com.apple.android.music.AMApplicationObserver.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f37868a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L48
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L2a
            L1c:
                p020ai.r.b(r6)
                com.apple.android.music.AMApplicationObserver r6 = r5.f37869b
                r5.f37868a = r3
                java.lang.Object r6 = com.apple.android.music.AMApplicationObserver.a(r6, r5)
                if (r6 != r0) goto L2a
                goto L47
            L2a:
                Qb.a r6 = Qb.a.f15781a
                r6.getClass()
                boolean r6 = Qb.a.h()
                if (r6 == 0) goto L64
                Xj.c r6 = Nj.Y.f13596a
                Xj.b r6 = Xj.b.f26480b
                com.apple.android.music.AMApplicationObserver$f$c r1 = new com.apple.android.music.AMApplicationObserver$f$c
                r4 = 0
                r1.<init>(r2, r4)
                r5.f37868a = r2
                java.lang.Object r6 = Nj.C1699g.f(r6, r1, r5)
                if (r6 != r0) goto L48
            L47:
                return r0
            L48:
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                r0 = 3
                if (r6 >= r0) goto L64
                int r6 = r6 + r3
                ja.c r0 = p202ja.C5107c.f60731a
                r0.getClass()
                ja.E0 r0 = p202ja.C5107c.f()
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                O2.e$a<java.lang.Integer> r1 = p202ja.C5107c.f60741f
                r0.h(r1, r6)
            L64:
                android.os.Handler r6 = new android.os.Handler
                r6.<init>()
                com.apple.android.music.g r0 = new com.apple.android.music.g
                r0.<init>()
                com.apple.android.music.AMApplicationObserver r1 = r5.f37869b
                android.content.Context r1 = r1.f37858a
                boolean r1 = r1 instanceof com.apple.android.music.common.activity.PlayerActivity
                r2 = 0
                if (r1 == 0) goto L79
                r1 = r2
                goto L7b
            L79:
                r1 = 1000(0x3e8, float:1.401E-42)
            L7b:
                long r3 = (long) r1
                r6.postDelayed(r0, r3)
                int r6 = com.apple.android.music.medialibrary.b.f45411a
                java.lang.Class<com.apple.android.music.medialibrary.b> r6 = com.apple.android.music.medialibrary.b.class
                monitor-enter(r6)
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> La2 java.lang.Exception -> Lac
                android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> La2 java.lang.Exception -> Lac
                java.lang.String r1 = "context"
                java.io.FileInputStream r0 = r0.openFileInput(r1)     // Catch: java.lang.Throwable -> La2 java.lang.Exception -> Lac
                kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> La5
                byte[] r1 = F3.m.G(r0)     // Catch: java.lang.Throwable -> La5
                byte[] r1 = android.util.Base64.decode(r1, r2)     // Catch: java.lang.Throwable -> La5
                r0.close()     // Catch: java.lang.Throwable -> La2 java.lang.Exception -> Lac
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> La2 java.lang.Exception -> Lac
                goto Lae
            La2:
                r5 = move-exception
                goto L12a
            La5:
                r1 = move-exception
                throw r1     // Catch: java.lang.Throwable -> La7
            La7:
                r3 = move-exception
                Bd.c.g(r0, r1)     // Catch: java.lang.Throwable -> La2 java.lang.Exception -> Lac
                throw r3     // Catch: java.lang.Throwable -> La2 java.lang.Exception -> Lac
            Lac:
                byte[] r1 = new byte[r2]     // Catch: java.lang.Throwable -> La2
            Lae:
                monitor-exit(r6)
                com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
                if (r6 == 0) goto L127
                com.apple.android.music.AMApplicationObserver r5 = r5.f37869b
                r5.getClass()
                com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
                boolean r5 = r6.isReady()
                if (r5 == 0) goto L107
                com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r5 = r6.f37778g
                I6.l r0 = new I6.l
                E5.b r2 = r6.f37776e
                java.lang.Object r2 = r2.f3194a
                java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
                int r2 = r2.getAndIncrement()
                java.lang.String r3 = "l"
                r0.<init>(r2, r3, r6)
                r0.f7324f = r5
                r0.f7325g = r1
                java.util.concurrent.ExecutorService r5 = I6.V.f7270e
                Oh.o r1 = Wh.a.f25060a
                Oh.d r1 = new Oh.d
                r1.<init>(r5)
                Mh.o r5 = r0.l(r1)
                G6.i r1 = new G6.i
                E6.a r6 = r6.f37775d
                r1.<init>(r0, r6)
                Mh.f r2 = new Mh.f
                r2.<init>(r5, r1)
                G6.h r5 = new G6.h
                r5.<init>(r0, r6)
                Mh.d r1 = new Mh.d
                r1.<init>(r2, r5)
                G6.j r5 = new G6.j
                r5.<init>(r0, r6)
                Mh.g r6 = new Mh.g
                r6.<init>(r1, r5)
                goto L120
            L107:
                A6.b r5 = new A6.b
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "checkContext error, state = "
                r0.<init>(r1)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = r6.f37779h
                r0.append(r6)
                java.lang.String r6 = r0.toString()
                r5.<init>(r6)
                Mh.h r6 = p522zh.m.e(r5)
            L120:
                com.apple.android.music.AMApplicationObserver$f$a<T> r5 = com.apple.android.music.AMApplicationObserver.f.a.f37870a
                com.apple.android.music.AMApplicationObserver$f$b<T> r0 = com.apple.android.music.AMApplicationObserver.f.b.f37871a
                r6.j(r5, r0)
            L127:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L12a:
                monitor-exit(r6)     // Catch: java.lang.Throwable -> La2
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.AMApplicationObserver$onReceive$1", f = "AMApplicationObserver.kt", l = {658}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37872a;

        public g() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.AMApplicationObserver$g r0 = new com.apple.android.music.AMApplicationObserver$g
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.AMApplicationObserver$g r0 = (com.apple.android.music.AMApplicationObserver.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f37872a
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
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r4 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                r3.f37872a = r2
                java.lang.Object r3 = r4.clear(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public AMApplicationObserver(android.content.Context r1, androidx.lifecycle.N r2) {
            r0 = this;
            r0.<init>()
            r0.f37858a = r1
            r0.f37859b = r2
            Ah.a r1 = new Ah.a
            r1.<init>()
            r0.f37864g = r1
            return
    }

    public static final java.lang.Object a(com.apple.android.music.AMApplicationObserver r12, p150gi.c r13) {
            r0 = 3
            r12.getClass()
            boolean r1 = r13 instanceof com.apple.android.music.C3255c
            if (r1 == 0) goto L17
            r1 = r13
            com.apple.android.music.c r1 = (com.apple.android.music.C3255c) r1
            int r2 = r1.f38399e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f38399e = r2
            goto L1c
        L17:
            com.apple.android.music.c r1 = new com.apple.android.music.c
            r1.<init>(r12, r13)
        L1c:
            java.lang.Object r13 = r1.f38397c
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f38399e
            r4 = 2
            r5 = 0
            r6 = 0
            java.lang.String r7 = "AMApplicationObserver"
            r8 = 4
            r9 = 1
            if (r3 == 0) goto L57
            if (r3 == r9) goto L4f
            if (r3 == r4) goto L49
            if (r3 == r0) goto L42
            if (r3 != r8) goto L3a
            com.apple.android.music.AMApplicationObserver r12 = r1.f38395a
            p020ai.r.b(r13)
            goto Lc6
        L3a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L42:
            com.apple.android.music.AMApplicationObserver r12 = r1.f38395a
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> Laf
            goto Lb8
        L49:
            com.apple.android.music.AMApplicationObserver r12 = r1.f38395a
            p020ai.r.b(r13)
            goto L86
        L4f:
            com.apple.android.music.AMApplicationObserver r12 = r1.f38396b
            com.apple.android.music.AMApplicationObserver r3 = r1.f38395a
            p020ai.r.b(r13)
            goto L69
        L57:
            p020ai.r.b(r13)
            r1.f38395a = r12
            r1.f38396b = r12
            r1.f38399e = r9
            java.lang.Object r13 = r12.d(r1)
            if (r13 != r2) goto L68
            goto L234
        L68:
            r3 = r12
        L69:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r12.f37861d = r13
            boolean r12 = r3.f37861d
            if (r12 == 0) goto L91
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r12 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            r1.f38395a = r3
            r1.f38396b = r6
            r1.f38399e = r4
            java.lang.Object r12 = r12.clear(r1)
            if (r12 != r2) goto L85
            goto L234
        L85:
            r12 = r3
        L86:
            mc.O r13 = p263mc.O.f65263a
            android.content.Context r3 = r12.f37858a
            r13.getClass()
            p263mc.O.p(r3)
            goto L92
        L91:
            r12 = r3
        L92:
            com.apple.android.music.storeapi.model.BagConfig r13 = H.C1151a.b()
            if (r13 != 0) goto Lb8
            java.lang.String r13 = "Initiate App: Bag Config is null - refetching the bag"
            R6.b.f(r7, r13, r5)
            lb.b r13 = D1.v.e()     // Catch: java.lang.Exception -> Laf
            r1.f38395a = r12     // Catch: java.lang.Exception -> Laf
            r1.f38396b = r6     // Catch: java.lang.Exception -> Laf
            r1.f38399e = r0     // Catch: java.lang.Exception -> Laf
            java.lang.Object r13 = p243lb.b.b(r13, r6, r1, r0)     // Catch: java.lang.Exception -> Laf
            if (r13 != r2) goto Lb8
            goto L234
        Laf:
            java.lang.String r13 = "Failed to get the bag."
            int r13 = android.util.Log.e(r7, r13)
            Nj.K.c(r13)
        Lb8:
            r1.f38395a = r12
            r1.f38396b = r6
            r1.f38399e = r8
            java.lang.Object r13 = r12.f(r1)
            if (r13 != r2) goto Lc6
            goto L234
        Lc6:
            boolean r13 = r12.f37861d
            android.content.Context r1 = r12.f37858a
            if (r13 == 0) goto L1f5
            com.google.firebase.crashlytics.FirebaseCrashlytics r13 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            boolean r13 = r13.isCrashlyticsCollectionEnabled()
            if (r13 == 0) goto Le4
            Xj.c r13 = Nj.Y.f13596a
            Uj.d r13 = Nj.H.a(r13)
            com.apple.android.music.f r2 = new com.apple.android.music.f
            r2.<init>(r12, r6)
            Nj.C1699g.c(r13, r6, r6, r2, r0)
        Le4:
            lb.b r13 = D1.v.e()
            java.lang.String r13 = r13.k()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r2 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA
            java.lang.String r2 = r2.getStoreFrontId()
            boolean r13 = Gj.w.E(r13, r2, r5)
            long r2 = r12.f37862e
            r7 = 0
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 != 0) goto L102
            p202ja.C5107c.j(r9)
            goto L129
        L102:
            if (r13 == 0) goto L115
            android.content.res.Resources r13 = r1.getResources()
            r2 = 2131034142(0x7f05001e, float:1.7678793E38)
            boolean r13 = r13.getBoolean(r2)
            if (r13 != 0) goto L115
            p202ja.C5107c.j(r9)
            goto L129
        L115:
            android.content.res.Resources r13 = r1.getResources()
            r2 = 2131034145(0x7f050021, float:1.76788E38)
            boolean r13 = r13.getBoolean(r2)
            if (r13 == 0) goto L126
            p202ja.C5107c.j(r5)
            goto L129
        L126:
            p202ja.C5107c.j(r9)
        L129:
            com.apple.android.music.utils.f r13 = new com.apple.android.music.utils.f
            r13.<init>(r1)
            r13.a()
            ja.J r13 = p202ja.J.f60481a
            r13.getClass()
            ja.E0 r13 = p202ja.J.g()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r3 = p202ja.J.f60486f
            r13.h(r3, r2)
            Qb.a r13 = Qb.a.f15781a
            r13.getClass()
            boolean r13 = Qb.a.j()
            if (r13 == 0) goto L162
            com.google.firebase.messaging.FirebaseMessaging r13 = com.google.firebase.messaging.FirebaseMessaging.getInstance()
            Ve.k r13 = r13.getToken()
            M0.s r2 = new M0.s
            r2.<init>(r12, r0)
            J4.S r0 = new J4.S
            r3 = 5
            r0.<init>(r2, r3)
            r13.f(r0)
        L162:
            java.lang.String r13 = "com.apple.music.Chromecast"
            p202ja.T.f(r13, r6)
            ja.T r13 = p202ja.T.f60556a
            r13.getClass()
            java.lang.String r13 = p202ja.T.f60557b
            java.lang.String r0 = "TAG"
            kotlin.jvm.internal.l.f(r13, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.N r2 = new ja.N
            java.lang.String r3 = "key_music_user_token"
            r2.<init>(r3, r6, r6)
            com.apple.android.music.utils.H.a(r13, r0, r2)
            long r2 = java.lang.System.currentTimeMillis()
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.MINUTES
            r7 = 2
            long r7 = r13.toMillis(r7)
            long r7 = r7 + r2
            long r2 = java.lang.System.currentTimeMillis()
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.DAYS
            r10 = 10
            long r10 = r13.toMillis(r10)
            long r10 = r10 + r2
            java.lang.String r13 = Bj.a.c(r7)
            java.lang.String r2 = Bj.a.c(r10)
            java.lang.Object[] r13 = new java.lang.Object[]{r13, r2}
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r4)
            java.lang.String r2 = "showInAppReviewDialog() upgrade, next review date debug: %s , release: %s"
            java.lang.String.format(r2, r13)
            java.lang.Long r13 = java.lang.Long.valueOf(r10)
            p202ja.C5107c.f60736c0 = r13
            ja.c r13 = p202ja.C5107c.f60731a
            r13.getClass()
            ja.E0 r13 = p202ja.C5107c.f()
            O2.e$a<java.lang.Long> r2 = p202ja.C5107c.f60721Q
            java.lang.Long r3 = java.lang.Long.valueOf(r10)
            r13.h(r2, r3)
            com.apple.android.music.utils.s$b r13 = com.apple.android.music.utils.C4172s.f51405c
            com.apple.android.music.utils.s r13 = r13.a()
            com.apple.android.music.utils.s$a r2 = com.apple.android.music.utils.C4172s.a.ON_APP_UPGRADE
            java.lang.String r3 = "auditSource"
            kotlin.jvm.internal.l.g(r2, r3)
            r7 = -1
            r13.f(r2, r7, r9)
            androidx.lifecycle.N r13 = r12.f37859b
            if (r13 == 0) goto L1f5
            androidx.lifecycle.x r13 = E.a.g(r13)
            Nj.D$a r2 = Nj.D.a.f13561a
            com.apple.android.music.h r3 = new com.apple.android.music.h
            r3.<init>(r2)
            ei.e r0 = r0.plus(r3)
            com.apple.android.music.i r2 = new com.apple.android.music.i
            r2.<init>(r4, r6)
            Nj.C1699g.c(r13, r0, r6, r2, r4)
        L1f5:
            boolean r13 = A.b.g()
            if (r13 == 0) goto L1fe
            r12.c()
        L1fe:
            gc.d r13 = p144gc.d.d()
            r13.getClass()
            boolean r13 = p144gc.d.h(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r13)
            p202ja.C5143u0.f60984z = r0
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            ja.E0 r0 = p202ja.C5143u0.j()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5143u0.f60974o
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r13)
            r0.h(r1, r2)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            java.lang.String r1 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r0.setCellularDataSaverEnabled(r13)
            r0.setDebugIsBuild(r5)
            r12.f37860c = r9
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L234:
            return r2
    }

    public final java.lang.Object b(p150gi.c r12) {
            r11 = this;
            android.content.Context r0 = r11.f37858a
            java.lang.String r1 = " – Apple Music Version "
            boolean r2 = r12 instanceof com.apple.android.music.C3249a
            if (r2 == 0) goto L17
            r2 = r12
            com.apple.android.music.a r2 = (com.apple.android.music.C3249a) r2
            int r3 = r2.f38280e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f38280e = r3
            goto L1c
        L17:
            com.apple.android.music.a r2 = new com.apple.android.music.a
            r2.<init>(r11, r12)
        L1c:
            java.lang.Object r12 = r2.f38278c
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f38280e
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L39
            if (r4 != r6) goto L31
            java.lang.StringBuilder r11 = r2.f38277b
            com.apple.android.music.AMApplicationObserver r0 = r2.f38276a
            p020ai.r.b(r12)
            goto Lba
        L31:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L39:
            p020ai.r.b(r12)
            W6.a r12 = R6.b.f16945b
            if (r12 == 0) goto L43
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L43:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            Oc.c.h()
            java.lang.String r4 = android.os.Build.BRAND
            java.lang.String r7 = android.os.Build.MANUFACTURER
            if (r4 != 0) goto L55
            kotlin.jvm.internal.l.d(r7)
            r4 = r7
        L55:
            r12.append(r4)
            java.lang.String r4 = " / "
            r12.append(r4)
            lb.a r7 = Oc.c.h()
            java.lang.String r7 = r7.c()
            r12.append(r7)
            java.lang.String r7 = " – Android "
            r12.append(r7)
            java.lang.String r7 = android.os.Build.VERSION.RELEASE
            r12.append(r7)
            android.content.pm.PackageManager r7 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            java.lang.String r0 = r0.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            android.content.pm.PackageInfo r0 = r7.getPackageInfo(r0, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            java.lang.String r7 = r0.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            long r8 = r0.getLongVersionCode()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            r0.<init>(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            r0.append(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            r0.append(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            r0.append(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            java.lang.String r0 = r0.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            r12.append(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a
            goto L9e
        L9a:
            r0 = move-exception
            r0.printStackTrace()
        L9e:
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.b r1 = new com.apple.android.music.b
            r4 = 2
            r7 = 0
            r1.<init>(r4, r7)
            r2.f38276a = r11
            r2.f38277b = r12
            r2.f38280e = r6
            java.lang.Object r0 = Nj.C1699g.f(r0, r1, r2)
            if (r0 != r3) goto Lb6
            return r3
        Lb6:
            r10 = r0
            r0 = r11
            r11 = r12
            r12 = r10
        Lba:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            java.lang.String r11 = r11.toString()
            W6.a r1 = R6.b.f16945b
            if (r1 != 0) goto Lcf
            W6.a r1 = new W6.a
            r1.<init>()
            R6.b.f16945b = r1
        Lcf:
            R6.b.f16946c = r11
            R6.b.f16947d = r12
            S6.a r11 = new S6.a
            android.content.Context r12 = r0.f37858a
            r11.<init>(r12)
            W6.a r12 = R6.b.f16945b
            if (r12 == 0) goto Lef
            Oh.f r0 = Wh.a.f25062c
            java.lang.Object r12 = r12.f24791a
            Xh.a r12 = (Xh.a) r12
            Kh.u r12 = r12.l(r0)
            Kh.p r12 = r12.i(r0)
            r12.d(r11)
        Lef:
            java.lang.String r11 = "AMApplicationObserver"
            java.lang.String r12 = "onCreate: AMLog initialization"
            R6.b.f(r11, r12, r5)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }

    public final void c() {
            r8 = this;
            android.content.Context r0 = r8.f37858a
            p202ja.U.b(r0)
            boolean r8 = r8.f37861d
            r1 = 2
            r2 = 0
            java.lang.String r3 = "AMApplicationObserver"
            if (r8 != 0) goto L18
            Qb.a r8 = Qb.a.f15781a
            r8.getClass()
            boolean r8 = Qb.a.h()
            if (r8 != 0) goto L32
        L18:
            boolean r8 = p202ja.U.c()
            com.apple.android.music.utils.C4153i.A(r0, r8)
            Xj.c r8 = Nj.Y.f13596a
            Oj.e r8 = Uj.q.f22955a
            com.apple.android.music.AMApplicationObserver$c r0 = new com.apple.android.music.AMApplicationObserver$c
            r0.<init>(r1, r2)
            com.apple.android.music.utils.H.a(r3, r8, r0)
            boolean r8 = p202ja.T0.i()
            p202ja.T0.l(r8)
        L32:
            ua.c r8 = p419ua.c.f76507d
            r8.b()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r8 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r8.isEqualizerSupportChecked()
            if (r0 != 0) goto L79
            java.util.concurrent.atomic.AtomicInteger r0 = p419ua.a.f76503d
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r4 = "android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL"
            r0.<init>(r4)
            lb.a r4 = Oc.c.h()
            Ck.b0 r4 = r4.a()
            java.lang.Object r4 = r4.f2301a
            android.content.Context r4 = (android.content.Context) r4
            android.content.pm.PackageManager r4 = r4.getPackageManager()
            android.content.ComponentName r0 = r0.resolveActivity(r4)
            if (r0 == 0) goto L61
            goto L75
        L61:
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r4 = android.os.Build.MANUFACTURER
            ua.b r5 = new ua.b
            java.lang.String r6 = "No Equalizer support for "
            java.lang.String r7 = " Model: "
            java.lang.String r0 = J4.C1480w1.d(r6, r4, r7, r0)
            r5.<init>(r0)
            p080dc.c.c(r5)
        L75:
            r0 = 1
            r8.setEqualizerSupportChecked(r0)
        L79:
            com.apple.android.music.pushnotifications.PushNotificationsHandler.checkNotificationsSettingsInSync()
            Xj.c r8 = Nj.Y.f13596a
            Xj.b r8 = Xj.b.f26480b
            com.apple.android.music.AMApplicationObserver$d r0 = new com.apple.android.music.AMApplicationObserver$d
            r0.<init>(r1, r2)
            com.apple.android.music.utils.H.a(r3, r8, r0)
            t8.e$a r8 = p398t8.e.f76164b
            t8.e r8 = r8.a()
            com.apple.android.music.download.controller.a.q(r8)
            return
    }

    public final java.lang.Object d(p150gi.c r11) {
            r10 = this;
            android.content.Context r0 = r10.f37858a
            java.lang.String r1 = "IsVersionUpgrade:, currentVersion: "
            boolean r2 = r11 instanceof com.apple.android.music.C3571d
            if (r2 == 0) goto L17
            r2 = r11
            com.apple.android.music.d r2 = (com.apple.android.music.C3571d) r2
            int r3 = r2.f42975e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f42975e = r3
            goto L1c
        L17:
            com.apple.android.music.d r2 = new com.apple.android.music.d
            r2.<init>(r10, r11)
        L1c:
            java.lang.Object r11 = r2.f42973c
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f42975e
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L38
            if (r4 != r6) goto L30
            android.content.pm.PackageInfo r10 = r2.f42972b
            com.apple.android.music.AMApplicationObserver r0 = r2.f42971a
            p020ai.r.b(r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            goto L63
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L38:
            p020ai.r.b(r11)
            android.content.pm.PackageManager r11 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            java.lang.String r0 = r0.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            android.content.pm.PackageInfo r11 = r11.getPackageInfo(r0, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            Xj.c r0 = Nj.Y.f13596a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            Xj.b r0 = Xj.b.f26480b     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            com.apple.android.music.e r4 = new com.apple.android.music.e     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r7 = 2
            r8 = 0
            r4.<init>(r7, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r2.f42971a = r10     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r2.f42972b = r11     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r2.f42975e = r6     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            java.lang.Object r0 = Nj.C1699g.f(r0, r4, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            if (r0 != r3) goto L5f
            return r3
        L5f:
            r9 = r0
            r0 = r10
            r10 = r11
            r11 = r9
        L63:
            java.lang.Number r11 = (java.lang.Number) r11     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            long r2 = r11.longValue()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            long r10 = r10.getLongVersionCode()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            java.lang.String r4 = "AMApplicationObserver"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r6.<init>(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r6.append(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            java.lang.String r1 = ", incomingVersion: "
            r6.append(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r6.append(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            java.lang.String r1 = r6.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            R6.b.f(r4, r1, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r0.f37862e = r2     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            ja.c r0 = p202ja.C5107c.f60731a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r0.getClass()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            ja.E0 r0 = p202ja.C5107c.f()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            java.lang.Long r1 = java.lang.Long.valueOf(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            O2.e$a<java.lang.Long> r4 = p202ja.C5107c.f60745h     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r0.h(r4, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            ja.E0 r0 = p202ja.C5107c.f()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            java.lang.Long r1 = java.lang.Long.valueOf(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            O2.e$a<java.lang.Long> r4 = p202ja.C5107c.f60747i     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r0.h(r4, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 <= 0) goto Lc4
            r10 = 0
            int r10 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r10 <= 0) goto Lc1
            ja.J r10 = p202ja.J.f60481a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r10.getClass()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            ja.E0 r10 = p202ja.J.g()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            java.lang.Boolean r11 = java.lang.Boolean.TRUE     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            O2.e$a<java.lang.Boolean> r0 = p202ja.J.f60489i     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r10.h(r0, r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
        Lc1:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            return r10
        Lc4:
            ja.J r10 = p202ja.J.f60481a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r10.getClass()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            ja.E0 r10 = p202ja.J.g()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            O2.e$a<java.lang.Boolean> r0 = p202ja.J.f60489i     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
            r10.h(r0, r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld4
        Ld4:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
    }

    public final void e() {
            r5 = this;
            boolean r0 = r5.f37860c
            r1 = 0
            if (r0 == 0) goto L1d
            boolean r0 = p202ja.h1.b()
            if (r0 != 0) goto L1d
            com.apple.android.music.AMApplicationObserver$a r0 = com.apple.android.music.AMApplicationObserver.a.f37865a
            com.apple.android.music.metrics.b r2 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.EnterEvent$EnterType r2 = com.apple.android.music.figarometrics.events.EnterEvent.EnterType.taskSwitch
            N8.j r3 = N8.j.c()
            com.apple.android.music.figarometrics.events.EnterEvent r4 = new com.apple.android.music.figarometrics.events.EnterEvent
            r4.<init>(r0, r1, r2)
            r3.d(r4)
        L1d:
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            android.content.pm.PackageManager r2 = r0.getPackageManager()
            java.lang.String r3 = "android.hardware.type.automotive"
            boolean r2 = r2.hasSystemFeature(r3)
            if (r2 == 0) goto L3b
            v.a r0 = new v.a
            r0.<init>()
            goto L41
        L3b:
            v.b r2 = new v.b
            r2.<init>(r0)
            r0 = r2
        L41:
            androidx.lifecycle.N r2 = androidx.lifecycle.N.f31455h
            Bc.a r3 = new Bc.a
            r4 = 2
            r3.<init>(r4)
            com.apple.android.music.AMApplicationObserver$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.AMApplicationObserver$sam$androidx_lifecycle_Observer$0
            r4.<init>(r3)
            r0.observe(r2, r4)
            com.apple.mediaservices.amsfacade.MetricsClientId r0 = com.apple.mediaservices.amsfacade.MetricsClientId.INSTANCE
            androidx.lifecycle.x r2 = E.a.g(r2)
            r0.refresh(r2)
            Xj.c r0 = Nj.Y.f13596a
            Oj.e r0 = Uj.q.f22955a
            Nj.D$a r2 = Nj.D.a.f13561a
            com.apple.android.music.AMApplicationObserver$e r3 = new com.apple.android.music.AMApplicationObserver$e
            r3.<init>(r2)
            ei.e r0 = r0.plus(r3)
            Uj.d r0 = Nj.H.a(r0)
            com.apple.android.music.AMApplicationObserver$f r2 = new com.apple.android.music.AMApplicationObserver$f
            r2.<init>(r5, r1)
            r5 = 3
            Nj.C1699g.c(r0, r1, r1, r2, r5)
            return
    }

    public final java.lang.Object f(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.C3609j
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.j r0 = (com.apple.android.music.C3609j) r0
            int r1 = r0.f43591d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f43591d = r1
            goto L18
        L13:
            com.apple.android.music.j r0 = new com.apple.android.music.j
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f43589b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f43591d
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r7)
            goto L70
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            com.apple.android.music.AMApplicationObserver r6 = r0.f43588a
            p020ai.r.b(r7)
            goto L53
        L39:
            p020ai.r.b(r7)
            p201j9.a.C0720a.a()
            Xj.c r7 = Nj.Y.f13596a
            Xj.b r7 = Xj.b.f26480b
            com.apple.android.music.k r2 = new com.apple.android.music.k
            r2.<init>(r4, r3)
            r0.f43588a = r6
            r0.f43591d = r5
            java.lang.Object r7 = Nj.C1699g.f(r7, r2, r0)
            if (r7 != r1) goto L53
            goto L6f
        L53:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L73
            com.google.firebase.crashlytics.FirebaseCrashlytics r7 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r7.setCrashlyticsCollectionEnabled(r5)
            com.apple.android.mediaservices.javanative.common.AndroidMediaServices.SVMediaServices.init()
            r0.f43588a = r3
            r0.f43591d = r4
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L70
        L6f:
            return r1
        L70:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L73:
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r7 = 0
            r6.setCrashlyticsCollectionEnabled(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r5, androidx.lifecycle.AbstractC2922u.a r6) {
            r4 = this;
            androidx.lifecycle.u$b r5 = r6.a()
            r6.name()
            java.util.Objects.toString(r5)
            int[] r5 = com.apple.android.music.AMApplicationObserver.b.f37866a
            int r0 = r6.ordinal()
            r5 = r5[r0]
            r0 = 1
            if (r5 == r0) goto L2d4
            r1 = 2
            r2 = 0
            if (r5 == r1) goto L204
            r1 = 3
            if (r5 == r1) goto L49
            r0 = 4
            if (r5 == r0) goto L48
            r0 = 5
            if (r5 == r0) goto L2d
            androidx.lifecycle.u$b r4 = r6.a()
            r6.name()
            java.util.Objects.toString(r4)
            return
        L2d:
            androidx.lifecycle.N r5 = r4.f37859b
            if (r5 == 0) goto L38
            androidx.lifecycle.D r5 = r5.f31461f
            if (r5 == 0) goto L38
            r5.d(r4)
        L38:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$Companion r5 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.Companion
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface r5 = r5.getInstance()
            r5.endConnection()
            Ah.a r5 = r4.f37864g
            r5.dispose()
            r4.f37859b = r2
        L48:
            return
        L49:
            java.lang.String r5 = "Foreground"
            android.util.Pair r5 = com.apple.android.music.utils.C4171r0.a(r5)
            java.lang.Object r6 = r5.first
            java.lang.Object r5 = r5.second
            java.util.Objects.toString(r6)
            java.util.Objects.toString(r5)
            boolean r5 = com.apple.android.music.AMApplicationObserver.f37857h
            if (r5 == 0) goto L65
            r4.e()
            r5 = 0
            com.apple.android.music.AMApplicationObserver.f37857h = r5
            goto L1c8
        L65:
            com.apple.android.music.metrics.f r5 = com.apple.android.music.metrics.f.f()
            java.util.concurrent.atomic.AtomicBoolean r5 = r5.f45424q
            r5.set(r0)
            com.apple.mediaservices.amsfacade.MetricsClientId r5 = com.apple.mediaservices.amsfacade.MetricsClientId.INSTANCE
            java.lang.String r6 = r5.getCachedId()
            if (r6 != 0) goto L7f
            androidx.lifecycle.N r6 = androidx.lifecycle.N.f31455h
            androidx.lifecycle.x r6 = E.a.g(r6)
            r5.refresh(r6)
        L7f:
            boolean r5 = r4.f37861d
            if (r5 != 0) goto L99
            ja.B r5 = p202ja.B.f60375a
            ja.E0 r5 = p202ja.B.b()
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60385k
            java.lang.Object r5 = r5.d(r0, r6)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L1c8
        L99:
            lb.b r5 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r5 = r5.e()
            java.lang.String r6 = "itfe"
            com.apple.android.music.storeapi.stores.StoreExtensionsKt.removeCookieByName(r5, r6)
            ja.c r5 = p202ja.C5107c.f60731a
            ja.B r5 = p202ja.B.f60375a
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            p202ja.B.f60374B = r5
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60377c
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60376b
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60379e
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60384j
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60398z
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60373A
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.String> r0 = p202ja.B.f60394u
            java.lang.String r3 = "Production"
            r6.h(r0, r3)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.w
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60396x
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60391r
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60383i
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60385k
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.l
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.String> r0 = p202ja.B.f60388o
            java.lang.String r3 = "5"
            r6.h(r0, r3)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60390q
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60389p
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60387n
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60397y
            r6.h(r0, r5)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.String> r0 = p202ja.B.f60378d
            r6.h(r0, r2)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.String> r0 = p202ja.B.f60392s
            java.lang.String r3 = p202ja.B.f60393t
            r6.h(r0, r3)
            ja.E0 r6 = p202ja.B.b()
            O2.e$a<java.lang.String> r0 = p202ja.B.f60386m
            java.lang.String r3 = ""
            r6.h(r0, r3)
            ja.a1 r6 = p202ja.a1.f60659a
            r6.getClass()
            ja.E0 r6 = p202ja.a1.j()
            O2.e$a<java.lang.Boolean> r0 = p202ja.a1.l
            r6.h(r0, r5)
            ja.c r6 = p202ja.C5107c.f60731a
            r6.getClass()
            ja.E0 r6 = p202ja.C5107c.f()
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60718N
            r6.h(r0, r5)
            ja.Y r6 = p202ja.Y.f60604a
            r6.getClass()
            ja.E0 r6 = p202ja.Y.j()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r3 = p202ja.Y.f60607d
            r6.h(r3, r0)
            ja.M0 r6 = p202ja.M0.f60526a
            r6.getClass()
            ja.E0 r6 = p202ja.M0.c()
            O2.e$a<java.lang.Boolean> r3 = p202ja.M0.f60527b
            r6.h(r3, r5)
            ja.t0 r6 = p202ja.C5141t0.f60939a
            ja.E0 r6 = p202ja.C5141t0.a()
            O2.e$a<java.lang.Boolean> r3 = p202ja.C5141t0.f60942d
            r6.h(r3, r0)
            ja.E0 r6 = p202ja.Y.j()
            O2.e$a<java.lang.Boolean> r0 = p202ja.Y.f60609f
            r6.h(r0, r5)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r5 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r5.clearDebugPreferences()
        L1c8:
            r8.a r5 = p358r8.a.f74842a
            android.content.Context r4 = r4.f37858a
            r5.getClass()
            java.lang.String r5 = "context"
            kotlin.jvm.internal.l.g(r4, r5)
            Nj.r0 r5 = p358r8.a.f74843b
            if (r5 == 0) goto L1db
            r5.a(r2)
        L1db:
            Xj.c r5 = Nj.Y.f13596a
            Xj.b r5 = Xj.b.f26480b
            Nj.D$a r6 = Nj.D.a.f13561a
            r8.f r0 = new r8.f
            r0.<init>(r6)
            ei.e r5 = r5.plus(r0)
            Uj.d r5 = Nj.H.a(r5)
            r8.g r6 = new r8.g
            r6.<init>(r4, r2)
            Nj.J0 r4 = Nj.C1699g.c(r5, r2, r2, r6, r1)
            p358r8.a.f74843b = r4
            P9.a r4 = new P9.a
            com.apple.android.music.viewmodel.e r5 = com.apple.android.music.viewmodel.e.APP_FOREGROUND
            r4.<init>(r5, r2)
            P9.f.a(r4)
            return
        L204:
            P9.a r5 = new P9.a
            com.apple.android.music.viewmodel.e r6 = com.apple.android.music.viewmodel.e.APP_BACKGROUND
            r5.<init>(r6, r2)
            P9.f.a(r5)
            java.lang.String r5 = "Background"
            android.util.Pair r5 = com.apple.android.music.utils.C4171r0.a(r5)
            java.lang.Object r6 = r5.first
            java.lang.Object r5 = r5.second
            java.util.Objects.toString(r6)
            java.util.Objects.toString(r5)
            com.apple.android.music.AMApplicationObserver.f37857h = r0
            r8.a r5 = p358r8.a.f74842a
            r5.getClass()
            Nj.r0 r5 = p358r8.a.f74843b
            if (r5 == 0) goto L22c
            r5.a(r2)
        L22c:
            mc.O r5 = p263mc.O.f65263a
            r5.getClass()
            p263mc.O.l()
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.a.c()
            Ah.a r5 = r5.f37889x
            r5.d()
            Nj.J0 r5 = Xa.h.f26126c
            if (r5 == 0) goto L246
            r5.a(r2)
        L246:
            Hh.f r5 = Xa.h.f26128e
            if (r5 == 0) goto L24d
            Eh.b.a(r5)
        L24d:
            Ah.a r4 = r4.f37864g
            r4.d()
        L252:
            java.util.LinkedList r4 = com.apple.android.music.player.fragment.AbstractC3918m.f46806Y
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L264
            java.lang.Object r4 = r4.remove()
            android.graphics.SurfaceTexture r4 = (android.graphics.SurfaceTexture) r4
            r4.release()
            goto L252
        L264:
            java.util.LinkedList r4 = com.apple.android.music.player.fragment.PlayerMainFragment.f46633k0
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L276
            java.lang.Object r4 = r4.remove()
            android.graphics.SurfaceTexture r4 = (android.graphics.SurfaceTexture) r4
            r4.release()
            goto L264
        L276:
            boolean r4 = p202ja.h1.b()
            if (r4 != 0) goto L296
            com.apple.android.music.AMApplicationObserver$a r4 = com.apple.android.music.AMApplicationObserver.a.f37865a
            N8.q r5 = com.apple.android.music.metrics.b.p(r4)
            boolean r5 = r5.isMetricEnabled()
            if (r5 == 0) goto L296
            N8.j r5 = N8.j.c()
            com.apple.android.music.figarometrics.events.ExitEvent r6 = new com.apple.android.music.figarometrics.events.ExitEvent
            com.apple.android.music.figarometrics.events.ExitEvent$ExitType r1 = com.apple.android.music.figarometrics.events.ExitEvent.ExitType.taskSwitch
            r6.<init>(r4, r1, r2)
            r5.d(r6)
        L296:
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r4 = p202ja.h1.f60832g
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.set(r5)
            ja.E0 r4 = p202ja.h1.c()
            O2.e$a<java.lang.Boolean> r6 = p202ja.h1.f60830e
            r4.h(r6, r5)
            com.apple.android.music.metrics.b r4 = com.apple.android.music.metrics.b.INSTANCE
            N8.j r4 = N8.j.c()
            r4.getClass()
            boolean r5 = N8.m.f13294h
            if (r5 != 0) goto L2c1
            boolean r5 = N8.m.f13293g
            if (r5 == 0) goto L2b8
            goto L2c1
        L2b8:
            N8.j.f13274n = r0
            java.util.concurrent.ScheduledExecutorService r5 = r4.f13277a
            N8.j$a r4 = r4.f13282f
            r5.submit(r4)
        L2c1:
            N8.j r4 = N8.j.c()
            r4.getClass()
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            N8.j$b r6 = r4.f13283g
            r0 = 1000(0x3e8, double:4.94E-321)
            java.util.concurrent.ScheduledExecutorService r4 = r4.f13277a
            r4.schedule(r6, r0, r5)
            return
        L2d4:
            r4.e()
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(android.app.Activity r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r2 = r2 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r2 == 0) goto L18
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r2 = r2.toLanguageTag()
            r1.f37863f = r2
        L18:
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r4, android.content.Intent r5) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r5 = r5.getAction()
            java.lang.String r0 = "android.intent.action.LOCALE_CHANGED"
            boolean r5 = kotlin.jvm.internal.l.c(r5, r0)
            if (r5 == 0) goto L9c
            java.lang.String r5 = r3.f37863f
            if (r5 == 0) goto L9c
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.toLanguageTag()
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L9c
            java.util.Locale r5 = java.util.Locale.getDefault()
            r5.toLanguageTag()
            r2.f r5 = p352r2.f.f74668b
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L4f
            java.lang.String r0 = "locale"
            java.lang.Object r0 = r4.getSystemService(r0)
            if (r0 == 0) goto L63
            android.os.LocaleList r5 = p215k2.g.a(r0)
            r2.f r0 = new r2.f
            r2.h r1 = new r2.h
            r1.<init>(r5)
            r0.<init>(r1)
            r5 = r0
            goto L63
        L4f:
            android.content.res.Resources r5 = android.content.res.Resources.getSystem()
            android.content.res.Configuration r5 = r5.getConfiguration()
            android.os.LocaleList r5 = r5.getLocales()
            java.lang.String r5 = r5.toLanguageTags()
            r2.f r5 = p352r2.f.a(r5)
        L63:
            r2.h r5 = r5.f74669a
            android.os.LocaleList r5 = r5.f74671a
            r0 = 0
            java.util.Locale r5 = r5.get(r0)
            if (r5 == 0) goto L71
            r5.toLanguageTag()
        L71:
            r5 = 0
            r3.f37863f = r5
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            r0.reset()
            androidx.lifecycle.N r3 = r3.f37859b
            if (r3 == 0) goto L94
            androidx.lifecycle.x r3 = E.a.g(r3)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.AMApplicationObserver$g r1 = new com.apple.android.music.AMApplicationObserver$g
            r2 = 2
            r1.<init>(r2, r5)
            Nj.C1699g.c(r3, r0, r5, r1, r2)
        L94:
            mc.O r3 = p263mc.O.f65263a
            r3.getClass()
            p263mc.O.p(r4)
        L9c:
            return
    }
}
