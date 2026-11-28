package com.apple.android.music;

/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/AppleMusicApplication;", "Landroid/app/Application;", "LX5/h;", "<init>", "()V", "Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;", "event", "", "onEventMainThread", "(Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;)V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleMusicApplication extends android.app.Application implements X5.h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static com.apple.android.music.AppleMusicApplication f37873Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final java.lang.UnsatisfiedLinkError f37874T = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final p020ai.t f37875U = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public J9.a f37876H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final com.apple.android.music.AppleMusicApplication.d f37877L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f37878M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f37880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f37881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f37883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Kh.o f37884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p075d7.a f37885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37886h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.AMApplicationObserver f37887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p020ai.t f37888k;
    public final p020ai.t l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Ah.a f37889x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Hh.i f37890y;

    public static final class a {
        public static android.content.Context a() {
                com.apple.android.music.AppleMusicApplication r0 = c()
                android.content.Context r0 = r0.getApplicationContext()
                java.lang.String r1 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
        }

        public static com.apple.android.mediaservices.javanative.utils.SVErrorReporter.SVErrorReporterPtr b() {
                com.apple.android.mediaservices.utils.a$b r0 = com.apple.android.mediaservices.utils.a.b.CRASHLYTICS_ERROR_REPORTER
                com.apple.android.mediaservices.utils.a r0 = com.apple.android.mediaservices.utils.a.a(r0)
                com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterPtr r0 = r0.f37833a
                com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterNative r1 = r0.get()
                com.apple.android.mediaservices.javanative.callback.ErrorReporterCallback r2 = new com.apple.android.mediaservices.javanative.callback.ErrorReporterCallback
                com.google.firebase.crashlytics.FirebaseCrashlytics r3 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
                r2.<init>(r3)
                r1.setErrorReporterCallback(r2)
                return r0
        }

        public static com.apple.android.music.AppleMusicApplication c() {
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                if (r0 == 0) goto L5
                return r0
            L5:
                java.lang.String r0 = "instance"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }

        public static com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin d() {
                ai.t r0 = com.apple.android.music.AppleMusicApplication.f37875U
                java.lang.Object r0 = r0.getValue()
                com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r0 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin) r0
                return r0
        }
    }

    @p150gi.e(c = "com.apple.android.music.AppleMusicApplication$onCreate$1", f = "AppleMusicApplication.kt", l = {459, 460, 461, 462, 469}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37891a;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.AppleMusicApplication$b r0 = new com.apple.android.music.AppleMusicApplication$b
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
                com.apple.android.music.AppleMusicApplication$b r0 = (com.apple.android.music.AppleMusicApplication.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f37891a
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L31
                if (r1 == r6) goto L2d
                if (r1 == r5) goto L29
                if (r1 == r4) goto L25
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L7a
            L19:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L21:
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L6c
            L25:
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L4f
            L29:
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L46
            L2d:
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L3d
            L31:
                p020ai.r.b(r8)
                r7.f37891a = r6     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r8 = p202ja.C5141t0.b(r7)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 != r0) goto L3d
                goto L77
            L3d:
                r7.f37891a = r5     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r8 = p202ja.T0.o(r7)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 != r0) goto L46
                goto L77
            L46:
                r7.f37891a = r4     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r8 = p202ja.T0.p(r7)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 != r0) goto L4f
                goto L77
            L4f:
                r7.f37891a = r3     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r8 = p202ja.h1.f60831f     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r8 = r8.get()     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 == 0) goto L5c
                kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L69
            L5c:
                Qj.b0 r8 = p202ja.h1.a()     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r8 = com.apple.android.music.library3.Q0.v(r8, r7)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 != r0) goto L67
                goto L69
            L67:
                kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
            L69:
                if (r8 != r0) goto L6c
                goto L77
            L6c:
                p202ja.C5143u0.h()     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                r7.f37891a = r2     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r7 = p202ja.Y.A(r7)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r7 != r0) goto L7a
            L77:
                return r0
            L78:
                com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q
            L7a:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L7d:
                r7 = move-exception
                throw r7
        }
    }

    @p150gi.e(c = "com.apple.android.music.AppleMusicApplication", f = "AppleMusicApplication.kt", l = {1278}, m = "onLogout")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.AppleMusicApplication f37892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f37893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.AppleMusicApplication f37894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37895d;

        public c(com.apple.android.music.AppleMusicApplication r1, kotlin.coroutines.Continuation<? super com.apple.android.music.AppleMusicApplication.c> r2) {
                r0 = this;
                r0.f37894c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f37893b = r2
                int r2 = r1.f37895d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f37895d = r2
                com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r2 = r1.f37894c
                java.lang.Object r1 = r2.j(r1)
                return r1
        }
    }

    public static final class d implements p434v6.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.AppleMusicApplication f37896a;

        public static final class a extends Sh.b {
            @Override // p522zh.o
            public final void onError(java.lang.Throwable r1) {
                    r0 = this;
                    java.lang.String r0 = "e"
                    kotlin.jvm.internal.l.g(r1, r0)
                    return
            }

            @Override // p522zh.o, Ve.g
            public final void onSuccess(java.lang.Object r6) {
                    r5 = this;
                    com.apple.android.medialibrary.results.l r6 = (com.apple.android.medialibrary.results.l) r6
                    java.lang.String r5 = "results"
                    kotlin.jvm.internal.l.g(r6, r5)
                    com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
                    r6.getItemCount()
                    int r5 = r6.getItemCount()
                    r0 = 0
                    r1 = r0
                L12:
                    if (r1 >= r5) goto L32
                    com.apple.android.music.model.CollectionItemView r2 = r6.getItemAtIndex(r1)
                    boolean r3 = r2 instanceof com.apple.android.music.model.BaseContentItem
                    if (r3 == 0) goto L2f
                    com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
                    com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
                    r2.getId()
                    r2.getTitle()
                    android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
                    r4 = 28
                    com.apple.android.music.download.controller.a.d(r3, r2, r0, r4)
                L2f:
                    int r1 = r1 + 1
                    goto L12
                L32:
                    return
            }
        }

        public d(com.apple.android.music.AppleMusicApplication r1) {
                r0 = this;
                r0.<init>()
                r0.f37896a = r1
                return
        }

        public static p522zh.m e(int r3, java.util.List r4) {
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r4 = r4.iterator()
            L9:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L21
                java.lang.Object r1 = r4.next()
                java.lang.Number r1 = (java.lang.Number) r1
                long r1 = r1.longValue()
                M6.d r1 = F9.o.h(r3, r1)
                r0.add(r1)
                goto L9
            L21:
                com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
                if (r3 == 0) goto L3d
                r4 = 0
                com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
                zh.m r3 = r3.D(r0, r4)
                Oh.f r4 = Wh.a.f25062c
                Mh.o r3 = r3.l(r4)
                zh.l r4 = p502yh.a.a()
                Mh.m r3 = r3.i(r4)
                return r3
            L3d:
                java.lang.Throwable r3 = new java.lang.Throwable
                com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
                java.lang.String r4 = "AppleMusicApplication : convertQueryResultsToBaseContentItems: MediaLibrary is null"
                r3.<init>(r4)
                Mh.h r3 = p522zh.m.e(r3)
                return r3
        }

        @Override // p434v6.f
        public final void a(com.apple.android.medialibrary.results.l r2) {
                r1 = this;
                java.lang.String r1 = "svQueryResults"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                r2.getItemCount()
                Mh.k r1 = p522zh.m.g(r2)
                Oh.f r2 = Wh.a.f25062c
                Mh.o r1 = r1.l(r2)
                com.apple.android.music.AppleMusicApplication$d$a r2 = new com.apple.android.music.AppleMusicApplication$d$a
                r0 = 0
                r2.<init>(r0)
                r1.b(r2)
                return
        }

        @Override // p434v6.f
        public final void b() {
                r4 = this;
                com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
                if (r0 == 0) goto L23
                r1 = 0
                com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
                zh.m r0 = r0.l0(r1)
                G4.E r1 = new G4.E
                r2 = 3
                r1.<init>(r4, r2)
                com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
                com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
                r2.<init>()
                com.apple.android.music.common.D0$a r2 = r2.a()
                Hh.f r0 = r0.j(r1, r2)
                goto L24
            L23:
                r0 = 0
            L24:
                if (r0 == 0) goto L2d
                com.apple.android.music.AppleMusicApplication r4 = r4.f37896a
                Ah.a r4 = r4.f37889x
                r4.c(r0)
            L2d:
                return
        }

        @Override // p434v6.f
        public final void c(long r4) {
                r3 = this;
                com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r1 = M6.d.b.ID_TYPE_PID
                M6.d r2 = new M6.d
                r2.<init>(r0, r1, r4)
                com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
                if (r0 == 0) goto L17
                com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
                r1 = 0
                zh.m r0 = r0.C(r2, r1)
                goto L24
            L17:
                java.lang.Throwable r0 = new java.lang.Throwable
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                java.lang.String r1 = "AppleMusicApplication : redownloadContainerIfNeeded: MediaLibrary is null"
                r0.<init>(r1)
                Mh.h r0 = p522zh.m.e(r0)
            L24:
                zh.l r1 = p502yh.a.a()
                Mh.m r0 = r0.i(r1)
                J4.X2 r1 = new J4.X2
                r1.<init>(r3, r4)
                G4.A r4 = new G4.A
                r5 = 5
                r4.<init>(r5)
                Hh.f r4 = r0.j(r1, r4)
                com.apple.android.music.AppleMusicApplication r3 = r3.f37896a
                Ah.a r3 = r3.f37889x
                r3.c(r4)
                return
        }

        @Override // p434v6.f
        public final void d(java.util.List<java.lang.Long> r2, com.apple.android.medialibrary.library.MediaLibrary.e r3, int r4, long r5) {
                r1 = this;
                boolean r0 = r2.isEmpty()
                if (r0 != 0) goto L26
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                r0 = 1
                zh.m r2 = e(r0, r2)
                com.apple.android.music.G r0 = new com.apple.android.music.G
                r0.<init>(r3, r4, r5)
                com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
                r3.<init>()
                com.apple.android.music.common.D0$a r3 = r3.a()
                Hh.f r2 = r2.j(r0, r3)
                com.apple.android.music.AppleMusicApplication r1 = r1.f37896a
                Ah.a r1 = r1.f37889x
                r1.c(r2)
            L26:
                return
        }
    }

    static {
            java.lang.String r0 = "0"
            java.lang.String r1 = "org.bytedeco.javacpp.maxphysicalbytes"
            java.lang.System.setProperty(r1, r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r1 = "org.bytedeco.javacpp.maxbytes"
            java.lang.System.setProperty(r1, r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "c++_shared"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "xml2"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "icudata_sv_apple"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "icuuc_sv_apple"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "icui18n_sv_apple"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "BlocksRuntime"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "dispatch"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "CoreFoundation"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "mediaplatform"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "CoreADI"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "CoreFP"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "CoreLSKD"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "daapkit"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "medialibrarycore"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            java.lang.String r0 = "androidappmusic"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L58 java.lang.UnsatisfiedLinkError -> L5d
            goto L63
        L58:
            r0 = move-exception
            android.util.Log.getStackTraceString(r0)
            throw r0
        L5d:
            r0 = move-exception
            android.util.Log.getStackTraceString(r0)
            com.apple.android.music.AppleMusicApplication.f37874T = r0
        L63:
            Rb.h r0 = new Rb.h
            r1 = 1
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.AppleMusicApplication.f37875U = r0
            return
    }

    public AppleMusicApplication() {
            r2 = this;
            r2.<init>()
            r0 = 1
            r2.f37879a = r0
            java.lang.String r0 = ""
            r2.f37883e = r0
            d7.a r0 = new d7.a
            r0.<init>()
            r2.f37885g = r0
            I.s0 r0 = new I.s0
            r1 = 4
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f37888k = r0
            F7.g r0 = new F7.g
            r1 = 2
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.l = r0
            Ah.a r0 = new Ah.a
            r0.<init>()
            r2.f37889x = r0
            com.apple.android.music.AppleMusicApplication$d r0 = new com.apple.android.music.AppleMusicApplication$d
            r0.<init>(r2)
            r2.f37877L = r0
            com.apple.android.music.AppleMusicApplication.f37873Q = r2
            return
    }

    public static final java.lang.Object b(com.apple.android.music.AppleMusicApplication r11, P9.a r12, kotlin.coroutines.Continuation r13) {
            r0 = 2
            boolean r1 = r13 instanceof com.apple.android.music.D
            if (r1 == 0) goto L14
            r1 = r13
            com.apple.android.music.D r1 = (com.apple.android.music.D) r1
            int r2 = r1.f37942j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L14
            int r2 = r2 - r3
            r1.f37942j = r2
            goto L19
        L14:
            com.apple.android.music.D r1 = new com.apple.android.music.D
            r1.<init>(r11, r13)
        L19:
            java.lang.Object r13 = r1.f37940g
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f37942j
            r4 = 4
            r5 = 3
            r6 = 0
            r7 = 1
            if (r3 == 0) goto L6c
            if (r3 == r7) goto L60
            if (r3 == r0) goto L55
            if (r3 == r5) goto L44
            if (r3 != r4) goto L3c
            boolean r11 = r1.f37939f
            boolean r12 = r1.f37938e
            boolean r0 = r1.f37937d
            boolean r2 = r1.f37936c
            int r1 = r1.f37935b
            p020ai.r.b(r13)
            goto L199
        L3c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L44:
            boolean r11 = r1.f37938e
            boolean r12 = r1.f37937d
            boolean r0 = r1.f37936c
            int r3 = r1.f37935b
            p020ai.r.b(r13)
            r10 = r12
            r12 = r11
            r11 = r0
            r0 = r10
            goto L16c
        L55:
            boolean r11 = r1.f37937d
            boolean r12 = r1.f37936c
            int r0 = r1.f37935b
            p020ai.r.b(r13)
            goto L145
        L60:
            boolean r11 = r1.f37937d
            boolean r12 = r1.f37936c
            int r3 = r1.f37935b
            com.apple.android.music.AppleMusicApplication r8 = r1.f37934a
            p020ai.r.b(r13)
            goto Lac
        L6c:
            p020ai.r.b(r13)
            lb.b r13 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r13 = r13.a()
            boolean r13 = r13.isLoggedIn()
            java.lang.Object r12 = r12.f15328b
            boolean r12 = r12 instanceof P9.i
            Qb.a r12 = Qb.a.f15781a
            r12.getClass()
            boolean r12 = Qb.a.h()
            ja.Y r3 = p202ja.Y.f60604a
            r1.f37934a = r11
            r1.f37935b = r6
            r1.f37936c = r13
            r1.f37937d = r12
            r1.f37942j = r7
            r3.getClass()
            ja.E0 r3 = p202ja.Y.j()
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r9 = p202ja.Y.f60611h
            java.lang.Object r3 = r3.e(r9, r8, r1)
            if (r3 != r2) goto La7
            goto L194
        La7:
            r8 = r11
            r11 = r12
            r12 = r13
            r13 = r3
            r3 = r6
        Lac:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lbd
            com.apple.android.medialibrary.library.MediaLibrary r13 = com.apple.android.medialibrary.library.a.d0()
            if (r13 != 0) goto Lbb
            goto Lbd
        Lbb:
            r13 = r6
            goto Lbe
        Lbd:
            r13 = r7
        Lbe:
            if (r11 == 0) goto L109
            if (r13 == 0) goto L109
            if (r12 == 0) goto L109
            r8.g()
            boolean r13 = p202ja.T0.i()
            if (r13 == 0) goto L103
            ja.t0 r13 = p202ja.C5141t0.f60939a
            ja.E0 r13 = p202ja.C5141t0.a()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r9 = p202ja.C5141t0.f60941c
            java.lang.Object r13 = r13.d(r9, r3)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L103
            java.lang.String r13 = "SOCIAL"
            com.apple.android.music.pushnotifications.PushNotificationsHandler.deleteNotificationChannelById(r13)
            zh.m r13 = com.apple.android.music.pushnotifications.PushNotificationsHandler.getNotificationSettingsFromServer()
            J3.v r3 = new J3.v
            r3.<init>(r0)
            com.apple.android.music.common.D0 r9 = new com.apple.android.music.common.D0
            r9.<init>()
            com.apple.android.music.common.D0$a r9 = r9.a()
            Hh.f r13 = r13.j(r3, r9)
            Ah.a r3 = r8.f37889x
            r3.c(r13)
        L103:
            Xa.h$a r13 = Xa.h.f26124a
            Xa.h.a.c()
            goto L10f
        L109:
            if (r11 != 0) goto L10e
            p202ja.Y.x(r6)
        L10e:
            r7 = r3
        L10f:
            Qb.a r13 = Qb.a.f15781a
            r13.getClass()
            boolean r13 = Qb.a.j()
            r3 = 0
            if (r13 == 0) goto L11e
            p202ja.a1.l(r3)
        L11e:
            boolean r13 = r8.f37882d
            if (r13 == r11) goto L129
            if (r12 == 0) goto L127
            com.apple.android.music.pushnotifications.PushNotificationsHandler.forceInappNotificationsSyncJob()
        L127:
            r8.f37882d = r11
        L129:
            ja.T0 r13 = p202ja.T0.f60558a
            r1.f37934a = r3
            r1.f37935b = r7
            r1.f37936c = r12
            r1.f37937d = r11
            r1.f37942j = r0
            ja.E0 r13 = p202ja.T0.e()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.T0.f60564g
            java.lang.Object r13 = r13.e(r3, r0, r1)
            if (r13 != r2) goto L144
            goto L194
        L144:
            r0 = r7
        L145:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            ja.T0 r3 = p202ja.T0.f60558a
            r1.f37935b = r0
            r1.f37936c = r12
            r1.f37937d = r11
            r1.f37938e = r13
            r1.f37942j = r5
            ja.E0 r3 = p202ja.T0.e()
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r8 = p202ja.T0.l
            java.lang.Object r3 = r3.e(r8, r7, r1)
            if (r3 != r2) goto L166
            goto L194
        L166:
            r10 = r0
            r0 = r11
            r11 = r12
            r12 = r13
            r13 = r3
            r3 = r10
        L16c:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            ja.c r7 = p202ja.C5107c.f60731a
            r1.f37935b = r3
            r1.f37936c = r11
            r1.f37937d = r0
            r1.f37938e = r12
            r1.f37939f = r13
            r1.f37942j = r4
            r7.getClass()
            ja.E0 r4 = p202ja.C5107c.f()
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            O2.e$a<java.lang.Integer> r6 = p202ja.C5107c.f60741f
            java.lang.Object r1 = r4.e(r6, r7, r1)
            if (r1 != r2) goto L195
        L194:
            return r2
        L195:
            r2 = r11
            r11 = r13
            r13 = r1
            r1 = r3
        L199:
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            if (r1 != 0) goto L1b0
            if (r0 == 0) goto L1b0
            if (r2 == 0) goto L1b0
            if (r12 != 0) goto L1b0
            if (r11 != 0) goto L1b0
            if (r13 != r5) goto L1b0
            Xa.h$a r11 = Xa.h.f26124a
            Xa.h.a.c()
        L1b0:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }

    public static boolean f() {
            java.lang.UnsatisfiedLinkError r0 = com.apple.android.music.AppleMusicApplication.f37874T
            if (r0 != 0) goto Ld
            boolean r0 = h()
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            return r0
        Ld:
            r0 = 1
            return r0
    }

    public static boolean h() {
            boolean r0 = p443vg.C6353h.h()
            if (r0 == 0) goto L7
            goto L14
        L7:
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "/system/bin/su"
            r0.<init>(r1)
            boolean r0 = r0.exists()
            if (r0 == 0) goto L16
        L14:
            r0 = 1
            return r0
        L16:
            r0 = 0
            return r0
    }

    @Override // X5.h
    public final X5.n a() {
            r3 = this;
            X5.g$a r3 = new X5.g$a
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r3.<init>(r0)
            N5.U r0 = new N5.U
            r1 = 3
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r3.f25805c = r0
            X5.b$a r0 = new X5.b$a
            r0.<init>()
            com.apple.android.music.common.coil.e r1 = com.apple.android.music.common.coil.e.f41379a
            java.util.ArrayList r2 = r0.f25794a
            r2.add(r1)
            X5.b r0 = r0.c()
            r3.f25806d = r0
            X5.n r3 = r3.a()
            return r3
    }

    public final void c(java.lang.String r4) throws java.io.IOException {
            r3 = this;
            android.content.res.AssetManager r3 = r3.getAssets()
            java.lang.String r0 = "Certificates.pem"
            java.io.InputStream r3 = r3.open(r0)
            java.lang.String r1 = "open(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            java.lang.String r1 = java.io.File.separator
            java.lang.String r4 = J3.C1334e.a(r4, r1, r0)
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r4)
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]
        L1e:
            int r1 = r3.read(r4)
            if (r1 <= 0) goto L29
            r2 = 0
            r0.write(r4, r2, r1)
            goto L1e
        L29:
            r0.flush()
            r0.close()
            r3.close()
            return
    }

    public final void d() {
            r1 = this;
            Hh.i r0 = r1.f37890y
            if (r0 == 0) goto L15
            boolean r0 = r0.e()
            if (r0 != 0) goto L15
            Hh.i r0 = r1.f37890y
            kotlin.jvm.internal.l.d(r0)
            Eh.b.a(r0)
            r0 = 0
            r1.f37890y = r0
        L15:
            return
    }

    public final p202ja.E0 e() {
            r0 = this;
            ai.t r0 = r0.f37888k
            java.lang.Object r0 = r0.getValue()
            ja.E0 r0 = (p202ja.E0) r0
            return r0
    }

    public final void g() {
            r15 = this;
            Ah.a r0 = r15.f37889x
            java.lang.String r3 = "AppleMusicApplication"
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()     // Catch: A6.b -> L4e
            if (r1 != 0) goto Le6
            boolean r1 = r15.i()     // Catch: A6.b -> L4e
            r15.f37886h = r1     // Catch: A6.b -> L4e
            boolean r8 = p202ja.Y.o()     // Catch: A6.b -> L4e
            boolean r1 = p202ja.C5107c.g()     // Catch: A6.b -> L4e
            if (r1 == 0) goto L51
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: A6.b -> L4e
            com.apple.android.music.download.b r5 = new com.apple.android.music.download.b     // Catch: A6.b -> L4e
            r5.<init>()     // Catch: A6.b -> L4e
            boolean r6 = r15.f37886h     // Catch: A6.b -> L4e
            com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterPtr r7 = com.apple.android.music.AppleMusicApplication.a.b()     // Catch: A6.b -> L4e
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()     // Catch: A6.b -> L4e
            com.apple.android.music.AppleMusicApplication$d r9 = r1.f37877L     // Catch: A6.b -> L4e
            com.apple.android.music.X0 r10 = new com.apple.android.music.X0     // Catch: A6.b -> L4e
            r10.<init>()     // Catch: A6.b -> L4e
            com.apple.android.music.V0 r11 = new com.apple.android.music.V0     // Catch: A6.b -> L4e
            r11.<init>()     // Catch: A6.b -> L4e
            com.apple.android.music.U0 r12 = new com.apple.android.music.U0     // Catch: A6.b -> L4e
            r12.<init>()     // Catch: A6.b -> L4e
            com.apple.android.music.W0 r13 = new com.apple.android.music.W0     // Catch: A6.b -> L4e
            r13.<init>()     // Catch: A6.b -> L4e
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r14 = com.apple.android.music.AppleMusicApplication.a.d()     // Catch: A6.b -> L4e
            com.apple.android.medialibrary.library.a.Z(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: A6.b -> L4e
            goto L82
        L4b:
            r5 = r15
            goto Lda
        L4e:
            r0 = move-exception
            r15 = r0
            goto L4b
        L51:
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: A6.b -> L4e
            com.apple.android.music.download.b r5 = new com.apple.android.music.download.b     // Catch: A6.b -> L4e
            r5.<init>()     // Catch: A6.b -> L4e
            boolean r6 = r15.f37886h     // Catch: A6.b -> L4e
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()     // Catch: A6.b -> L4e
            com.apple.android.music.AppleMusicApplication$d r9 = r1.f37877L     // Catch: A6.b -> L4e
            com.apple.android.music.X0 r10 = new com.apple.android.music.X0     // Catch: A6.b -> L4e
            r10.<init>()     // Catch: A6.b -> L4e
            com.apple.android.music.V0 r11 = new com.apple.android.music.V0     // Catch: A6.b -> L4e
            r11.<init>()     // Catch: A6.b -> L4e
            com.apple.android.music.U0 r12 = new com.apple.android.music.U0     // Catch: A6.b -> L4e
            r12.<init>()     // Catch: A6.b -> L4e
            com.apple.android.music.W0 r13 = new com.apple.android.music.W0     // Catch: A6.b -> L4e
            r13.<init>()     // Catch: A6.b -> L4e
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r14 = com.apple.android.music.AppleMusicApplication.a.d()     // Catch: A6.b -> L4e
            java.lang.Class<com.apple.android.medialibrary.library.a> r1 = com.apple.android.medialibrary.library.a.class
            monitor-enter(r1)     // Catch: A6.b -> L4e
            r7 = 0
            com.apple.android.medialibrary.library.a.Z(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> Ld7
            monitor-exit(r1)     // Catch: A6.b -> L4e
        L82:
            Kh.o r1 = r15.f37884f     // Catch: A6.b -> L4e
            r2 = 0
            if (r1 != 0) goto L92
            com.apple.android.music.H r1 = new com.apple.android.music.H     // Catch: A6.b -> L4e
            r1.<init>(r15)     // Catch: A6.b -> L4e
            Kh.o r1 = F9.o.l(r1, r2)     // Catch: A6.b -> L4e
            r15.f37884f = r1     // Catch: A6.b -> L4e
        L92:
            Kh.o r15 = r15.f37884f     // Catch: A6.b -> L4e
            if (r15 == 0) goto Lcf
            Hd.w r1 = new Hd.w     // Catch: A6.b -> L4e
            r2 = 5
            r1.<init>(r2)     // Catch: A6.b -> L4e
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0     // Catch: A6.b -> L4e
            r2.<init>()     // Catch: A6.b -> L4e
            com.apple.android.music.common.D0$a r2 = r2.a()     // Catch: A6.b -> L4e
            Hh.i r15 = r15.j(r1, r2)     // Catch: A6.b -> L4e
            r0.c(r15)     // Catch: A6.b -> L4e
            com.apple.android.medialibrary.library.MediaLibrary r15 = com.apple.android.medialibrary.library.a.d0()     // Catch: A6.b -> L4e
            if (r15 != 0) goto Lb3
            goto Le6
        Lb3:
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: A6.b -> L4e
            com.apple.android.medialibrary.library.a r15 = (com.apple.android.medialibrary.library.a) r15     // Catch: A6.b -> L4e
            zh.m r15 = r15.c0(r1)     // Catch: A6.b -> L4e
            H4.b r1 = new H4.b     // Catch: A6.b -> L4e
            r1.<init>()     // Catch: A6.b -> L4e
            C3.c0 r2 = new C3.c0     // Catch: A6.b -> L4e
            r2.<init>()     // Catch: A6.b -> L4e
            Hh.f r15 = r15.j(r1, r2)     // Catch: A6.b -> L4e
            r0.c(r15)     // Catch: A6.b -> L4e
            return
        Lcf:
            java.lang.String r15 = "libraryLoadObservable"
            kotlin.jvm.internal.l.m(r15)     // Catch: A6.b -> L4e
            throw r2     // Catch: A6.b -> L4e
        Ld5:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld7
            throw r15     // Catch: A6.b -> L4e
        Ld7:
            r0 = move-exception
            r15 = r0
            goto Ld5
        Lda:
            java.lang.String r4 = "Error instantiating media library"
            W6.a r1 = R6.b.f16945b
            if (r1 != 0) goto Le1
            goto Le6
        Le1:
            r6 = 0
            r2 = 6
            r1.a(r2, r3, r4, r5, r6)
        Le6:
            return
    }

    public final boolean i() {
            r10 = this;
            java.lang.String r0 = "AppleMusicApplication"
            ja.c r1 = p202ja.C5107c.f60731a
            r1.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            r2 = 0
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            O2.e$a<java.lang.Long> r5 = p202ja.C5107c.f60747i
            java.lang.Object r1 = r1.d(r5, r4)
            java.lang.Number r1 = (java.lang.Number) r1
            long r4 = r1.longValue()
            r1 = 0
            android.content.pm.PackageManager r6 = r10.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            java.lang.String r10 = r10.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            android.content.pm.PackageInfo r10 = r6.getPackageInfo(r10, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            long r6 = r10.getLongVersionCode()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            goto L45
        L2f:
            r10 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = " needsDownloadMigration getPackageInfo error: "
            r6.<init>(r7)
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            R6.b.f(r0, r6, r1)
            r10.toString()
            r6 = r2
        L45:
            boolean r10 = p202ja.J.h()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "needsDownloadsMigration(): "
            r8.<init>(r9)
            r8.append(r10)
            java.lang.String r9 = ", versions:"
            r8.append(r9)
            r8.append(r4)
            java.lang.String r9 = " -> "
            r8.append(r9)
            r8.append(r6)
            java.lang.String r8 = r8.toString()
            R6.b.f(r0, r8, r1)
            if (r10 != 0) goto L74
            int r10 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r10 <= 0) goto L75
            int r10 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r10 <= 0) goto L75
        L74:
            r1 = 1
        L75:
            return r1
    }

    public final java.lang.Object j(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r7 = this;
            boolean r0 = r8 instanceof com.apple.android.music.AppleMusicApplication.c
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.AppleMusicApplication$c r0 = (com.apple.android.music.AppleMusicApplication.c) r0
            int r1 = r0.f37895d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37895d = r1
            goto L18
        L13:
            com.apple.android.music.AppleMusicApplication$c r0 = new com.apple.android.music.AppleMusicApplication$c
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f37893b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f37895d
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.AppleMusicApplication r7 = r0.f37892a
            p020ai.r.b(r8)
            goto La3
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            p020ai.r.b(r8)
            com.apple.android.music.common.activity.PlayerActivity$m r8 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER
            com.apple.android.music.common.activity.PlayerActivity.f41235p1 = r8
            com.apple.android.music.metrics.b r8 = com.apple.android.music.metrics.b.INSTANCE
            N8.j r8 = N8.j.c()
            r8.getClass()
            boolean r2 = N8.m.f13294h
            if (r2 != 0) goto L54
            boolean r2 = N8.m.f13293g
            if (r2 == 0) goto L4b
            goto L54
        L4b:
            N8.j.f13274n = r3
            java.util.concurrent.ScheduledExecutorService r2 = r8.f13277a
            N8.j$a r8 = r8.f13282f
            r2.submit(r8)
        L54:
            N8.j r8 = N8.j.c()
            r8.getClass()
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            N8.j$b r4 = r8.f13283g
            r5 = 1000(0x3e8, double:4.94E-321)
            java.util.concurrent.ScheduledExecutorService r8 = r8.f13277a
            r8.schedule(r4, r5, r2)
            U9.d r8 = new U9.d
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            r8.<init>(r2)
            U9.a r2 = r8.f22235c
            r4 = 0
            if (r2 == 0) goto L7d
            java.lang.String r2 = "bookkeeper.db"
            android.content.Context r5 = r8.f22233a
            r5.deleteDatabase(r2)
            r8.f22235c = r4
        L7d:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r8 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r8.clear()
            ja.c r8 = p202ja.C5107c.f60731a
            r0.f37892a = r7
            r0.f37895d = r3
            r8.getClass()
            Xj.c r8 = Nj.Y.f13596a
            Xj.b r8 = Xj.b.f26480b
            ja.g r2 = new ja.g
            r3 = 2
            r2.<init>(r3, r4)
            java.lang.Object r8 = Nj.C1699g.f(r8, r2, r0)
            if (r8 != r1) goto L9e
            goto La0
        L9e:
            kotlin.Unit r8 = kotlin.Unit.f62964a
        La0:
            if (r8 != r1) goto La3
            return r1
        La3:
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.SharedPreferences r8 = O8.a.C0148a.a(r8)
            android.content.SharedPreferences$Editor r8 = r8.edit()
            android.content.SharedPreferences$Editor r8 = r8.clear()
            if (r8 == 0) goto Lb8
            r8.apply()
        Lb8:
            r7.getClass()
            N5.Z r8 = N5.Z.e()
            if (r8 == 0) goto L16a
            java.lang.String r0 = "inapp_notification_periodic_sync"
            r8.c(r0)
            java.lang.String r0 = "single_restore_work"
            r8.c(r0)
            java.lang.String r0 = "single_sync_work"
            r8.c(r0)
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> Ldc
            com.apple.android.music.model.notifications.NotificationsDB r8 = com.apple.android.music.model.notifications.InappNotificationsDB.getInstance(r8)     // Catch: java.lang.Exception -> Ldc
            r8.deleteAllNotifications()     // Catch: java.lang.Exception -> Ldc
            goto Le0
        Ldc:
            r8 = move-exception
            r8.printStackTrace()
        Le0:
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
            N5.Z r8 = N5.Z.f(r8)
            java.lang.String r0 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            java.lang.String r0 = "ArtworkRepairWorker"
            r8.c(r0)
            lb.b r8 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r8 = r8.e()
            java.lang.String r0 = "itfe"
            com.apple.android.music.storeapi.stores.StoreExtensionsKt.removeCookieByName(r8, r0)
            android.content.Intent r8 = new android.content.Intent
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.Class<com.apple.android.music.player.MediaPlaybackService> r1 = com.apple.android.music.player.MediaPlaybackService.class
            r8.<init>(r0, r1)
            java.lang.String r0 = "com.apple.android.music.playback.service.ACTION_LOGOUT"
            r8.setAction(r0)
            r7.startService(r8)
            com.apple.android.music.playback.SleepTimer$Companion r8 = com.apple.android.music.playback.SleepTimer.Companion
            com.apple.android.music.playback.SleepTimer r7 = r8.getInstance(r7)
            r7.cleanup()
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            java.util.Objects.toString(r7)
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            if (r7 == 0) goto L143
            com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r7 = r7.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r8 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE
            if (r7 == r8) goto L143
            android.content.Context r7 = com.apple.android.music.AppleMusicApplication.a.a()
            zh.m r7 = com.apple.android.medialibrary.library.a.Y(r7)
            I6.P r8 = new I6.P
            r8.<init>()
            Fh.a$j r0 = Fh.a.f4432e
            r7.j(r8, r0)
            goto L164
        L143:
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            r7.getName()
            lh.b r7 = p248lh.b.b()
            java.util.concurrent.ConcurrentHashMap r8 = r7.f64486c
            monitor-enter(r8)
            java.util.concurrent.ConcurrentHashMap r7 = r7.f64486c     // Catch: java.lang.Throwable -> L167
            r7.clear()     // Catch: java.lang.Throwable -> L167
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L167
            java.lang.Thread r7 = new java.lang.Thread
            com.apple.android.music.t r8 = new com.apple.android.music.t
            r8.<init>()
            r7.<init>(r8)
            r7.start()
        L164:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L167:
            r7 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L167
            throw r7
        L16a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."
            r7.<init>(r8)
            throw r7
    }

    public final void k() {
            r6 = this;
            p201j9.a.C0720a.a()
            boolean r0 = p202ja.C5107c.g()
            r1 = 0
            if (r0 == 0) goto La4
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r2 = 1
            r0.setCrashlyticsCollectionEnabled(r2)
            com.apple.android.mediaservices.javanative.common.AndroidMediaServices.SVMediaServices.init()
            java.lang.String r0 = " - Apple Music Version "
            W6.a r2 = R6.b.f16945b
            if (r2 == 0) goto L1c
            return
        L1c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            lb.a r3 = Oc.c.h()
            java.lang.String r3 = r3.d()
            r2.append(r3)
            java.lang.String r3 = " Android "
            r2.append(r3)
            java.lang.String r3 = android.os.Build.VERSION.RELEASE
            r2.append(r3)
            android.content.pm.PackageManager r3 = r6.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            java.lang.String r6 = r6.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            android.content.pm.PackageInfo r6 = r3.getPackageInfo(r6, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            java.lang.String r3 = r6.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            long r4 = r6.getLongVersionCode()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            r6.<init>(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            r6.append(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            java.lang.String r0 = " / "
            r6.append(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            r6.append(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            java.lang.String r6 = r6.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            r2.append(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            goto L64
        L60:
            r6 = move-exception
            r6.printStackTrace()
        L64:
            java.lang.String r6 = r2.toString()
            W6.a r0 = R6.b.f16945b
            if (r0 != 0) goto L73
            W6.a r0 = new W6.a
            r0.<init>()
            R6.b.f16945b = r0
        L73:
            R6.b.f16946c = r6
            boolean r6 = p202ja.C5107c.h()
            R6.b.f16947d = r6
            S6.a r6 = new S6.a
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r6.<init>(r0)
            W6.a r0 = R6.b.f16945b
            if (r0 == 0) goto L99
            Oh.f r2 = Wh.a.f25062c
            java.lang.Object r0 = r0.f24791a
            Xh.a r0 = (Xh.a) r0
            Kh.u r0 = r0.l(r2)
            Kh.p r0 = r0.i(r2)
            r0.d(r6)
        L99:
            R6.b.g()
            java.lang.String r6 = "AppleMusicApplication"
            java.lang.String r0 = "onCreate: AMLog initialization"
            R6.b.f(r6, r0, r1)
            return
        La4:
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r6.setCrashlyticsCollectionEnabled(r1)
            return
    }

    public final void l(com.apple.android.medialibrary.library.MediaLibrary.g r4, Dh.e<com.apple.android.medialibrary.results.SVMediaError> r5, Dh.e<java.lang.Throwable> r6) {
            r3 = this;
            java.lang.String r0 = "updateLibraryReason"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.toString()
            lb.a r0 = Oc.c.h()
            mb.a r0 = r0.f()
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            mb.b r0 = (p262mb.b) r0
            boolean r0 = r0.h(r1)
            if (r0 != 0) goto L1e
            goto Lb7
        L1e:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L28
            r3.g()
            return
        L28:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE
            if (r0 != r1) goto L37
            r3.g()
            return
        L37:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 0
            if (r0 == 0) goto L43
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            goto L44
        L43:
            r0 = r1
        L44:
            java.util.Objects.toString(r0)
            boolean r0 = r3.f37880b
            if (r0 != 0) goto Lb7
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L56
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            goto L57
        L56:
            r0 = r1
        L57:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS
            if (r0 == r2) goto Lb7
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L66
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            goto L67
        L66:
            r0 = r1
        L67:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            if (r0 != r2) goto L6c
            goto Lb7
        L6c:
            if (r5 != 0) goto L75
            I3.F r5 = new I3.F
            r0 = 4
            r5.<init>(r3, r0)
            goto L7c
        L75:
            a7.a r0 = new a7.a
            r2 = 1
            r0.<init>(r3, r2, r5)
            r5 = r0
        L7c:
            if (r6 != 0) goto L85
            J4.N0 r6 = new J4.N0
            r0 = 5
            r6.<init>(r3, r0)
            goto L8b
        L85:
            com.apple.android.music.r r0 = new com.apple.android.music.r
            r0.<init>(r3, r6)
            r6 = r0
        L8b:
            r0 = 1
            r3.f37880b = r0
            r4.toString()
            Kh.o r0 = r3.f37884f
            if (r0 == 0) goto Lb1
            J4.Z r1 = new J4.Z
            r2 = 3
            r1.<init>(r4, r2)
            r4 = 2147483647(0x7fffffff, float:NaN)
            zh.i r4 = r0.g(r1, r4)
            zh.l r0 = p502yh.a.a()
            Kh.p r4 = r4.i(r0)
            Hh.i r4 = r4.j(r5, r6)
            r3.f37890y = r4
            return
        Lb1:
            java.lang.String r3 = "libraryLoadObservable"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        Lb7:
            return
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r2) {
            r1 = this;
            java.lang.String r0 = "newConfig"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.toString()
            super.onConfigurationChanged(r2)
            return
    }

    @Override // android.app.Application
    public final void onCreate() {
            r26 = this;
            r0 = r26
            r1 = 1
            super.onCreate()
            java.lang.UnsatisfiedLinkError r2 = com.apple.android.music.AppleMusicApplication.f37874T
            if (r2 == 0) goto L6f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r2 = r2.getMessage()
            java.lang.String r4 = "unsatisfiedLinkError: "
            java.lang.String r2 = A.b.e(r4, r2)
            r3.<init>(r2)
            android.content.pm.ApplicationInfo r2 = r0.getApplicationInfo()
            java.lang.String r2 = r2.nativeLibraryDir
            java.lang.String r4 = "\n"
            r3.append(r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "nativeLibraryDir: "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            r3.append(r5)
            java.io.File r5 = new java.io.File
            r5.<init>(r2)
            java.lang.String[] r2 = r5.list()
            if (r2 == 0) goto L57
            kotlin.jvm.internal.b r2 = D1.c.s(r2)
        L44:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L57
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            r3.append(r4)
            r3.append(r5)
            goto L44
        L57:
            com.google.firebase.crashlytics.FirebaseCrashlytics r2 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r2.setCrashlyticsCollectionEnabled(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "AppleMusicApplication - Could not load library "
            r2.<init>(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            p080dc.c.b(r2)
        L6f:
            p202ja.U.a()
            ai.t r2 = p202ja.L0.f60523r
            java.lang.Object r2 = r2.getValue()
            Qj.x0 r2 = (Qj.x0) r2
            androidx.lifecycle.N r2 = androidx.lifecycle.N.f31455h
            androidx.lifecycle.x r2 = E.a.g(r2)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            com.apple.android.music.AppleMusicApplication$b r4 = new com.apple.android.music.AppleMusicApplication$b
            r5 = 2
            r6 = 0
            r4.<init>(r5, r6)
            Nj.C1699g.c(r2, r3, r6, r4, r5)
            d7.a r2 = r0.f37885g
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            r2.getClass()
            d7.a$a r4 = r2.f56663a
            java.util.Objects.toString(r4)
            java.lang.Class<d7.a> r4 = p075d7.a.class
            kotlin.jvm.internal.H r7 = kotlin.jvm.internal.G.f62970a
            vi.d r4 = r7.b(r4)
            monitor-enter(r4)
            d7.a$a r7 = r2.f56663a     // Catch: java.lang.Throwable -> Lbf
            int[] r8 = d7.a.b.f56665a     // Catch: java.lang.Throwable -> Lbf
            int r7 = r7.ordinal()     // Catch: java.lang.Throwable -> Lbf
            r7 = r8[r7]     // Catch: java.lang.Throwable -> Lbf
            if (r7 == r1) goto L405
            if (r7 == r5) goto L3fd
            r8 = 3
            if (r7 == r8) goto Lca
            r0 = 4
            if (r7 == r0) goto Lc2
            ai.n r0 = new ai.n     // Catch: java.lang.Throwable -> Lbf
            r0.<init>()     // Catch: java.lang.Throwable -> Lbf
            throw r0     // Catch: java.lang.Throwable -> Lbf
        Lbf:
            r0 = move-exception
            goto L40d
        Lc2:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r1 = "Can not start Init because Shutdown is still in progress."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lbf
            throw r0     // Catch: java.lang.Throwable -> Lbf
        Lca:
            d7.a$a r7 = p075d7.a.EnumC0660a.Initializing     // Catch: java.lang.Throwable -> Lbf
            r2.f56663a = r7     // Catch: java.lang.Throwable -> Lbf
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r4)
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> Lfd
            r4.<init>()     // Catch: java.lang.Exception -> Lfd
            java.util.ArrayList<d7.b<? extends java.lang.Object>> r7 = r2.f56664b     // Catch: java.lang.Exception -> Lfd
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Exception -> Lfd
        Ldc:
            boolean r9 = r7.hasNext()     // Catch: java.lang.Exception -> Lfd
            if (r9 == 0) goto L106
            java.lang.Object r9 = r7.next()     // Catch: java.lang.Exception -> Lfd
            d7.b r9 = (p075d7.b) r9     // Catch: java.lang.Exception -> Lfd
            r9.getClass()     // Catch: java.lang.Exception -> Lfd
            java.lang.Object r9 = r9.a(r3, r4)     // Catch: java.lang.Exception -> Lfd
            if (r9 == 0) goto L100
            java.lang.Class r10 = r9.getClass()     // Catch: java.lang.Exception -> Lfd
            java.lang.String r10 = r10.getSimpleName()     // Catch: java.lang.Exception -> Lfd
            r4.put(r10, r9)     // Catch: java.lang.Exception -> Lfd
            goto L100
        Lfd:
            r0 = move-exception
            goto L3e9
        L100:
            java.util.Objects.toString(r9)     // Catch: java.lang.Exception -> Lfd
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lfd
            goto Ldc
        L106:
            java.lang.Class<d7.a> r3 = p075d7.a.class
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            vi.d r3 = r4.b(r3)
            monitor-enter(r3)
            d7.a$a r4 = p075d7.a.EnumC0660a.Initialized     // Catch: java.lang.Throwable -> L3e6
            r2.f56663a = r4     // Catch: java.lang.Throwable -> L3e6
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3e6
            monitor-exit(r3)
            java.util.Objects.toString(r4)
            Hd.b r2 = new Hd.b
            r3 = 5
            r2.<init>(r3)
            N8.j.f13269h = r2
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            ja.a1 r2 = p202ja.a1.f60659a
            r2.getClass()
            java.util.concurrent.atomic.AtomicBoolean r2 = p202ja.a1.f60658I
            r3 = 0
            boolean r2 = r2.compareAndSet(r3, r1)
            if (r2 != 0) goto L135
            goto L14f
        L135:
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.L0 r4 = Gj.p.c()
            ei.e r2 = r2.plus(r4)
            Uj.d r2 = Nj.H.a(r2)
            ja.d1 r4 = new ja.d1
            r4.<init>(r5, r6)
            Nj.C1699g.c(r2, r6, r6, r4, r8)
            ja.a1 r2 = p202ja.a1.f60659a
        L14f:
            com.apple.android.music.AMApplicationObserver r2 = new com.apple.android.music.AMApplicationObserver
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            androidx.lifecycle.N r7 = androidx.lifecycle.N.f31455h
            r2.<init>(r4, r7)
            r0.f37887j = r2
            androidx.lifecycle.D r4 = r7.f31461f
            r4.a(r2)
            com.apple.android.music.AMApplicationObserver r2 = r0.f37887j
            kotlin.jvm.internal.l.d(r2)
            r0.registerActivityLifecycleCallbacks(r2)
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.AMApplicationObserver r4 = r0.f37887j
            android.content.IntentFilter r7 = new android.content.IntentFilter
            java.lang.String r9 = "android.intent.action.LOCALE_CHANGED"
            r7.<init>(r9)
            r2.registerReceiver(r4, r7)
            q8.W2 r2 = new q8.W2
            r2.<init>()
            androidx.databinding.g.f30585b = r2
            lh.b r2 = p248lh.b.b()
            r2.j(r1, r0, r3)
            com.apple.android.music.common.activity.PlayerActivity$m r2 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER
            com.apple.android.music.common.activity.PlayerActivity.f41235p1 = r2
            boolean r2 = p037bd.k.f35883g
            if (r2 != 0) goto L3de
            r2 = 2131363338(0x7f0a060a, float:1.8346482E38)
            p037bd.k.f35884h = r2
            java.util.concurrent.atomic.AtomicReference<Ic.f> r2 = p179i7.e.f59690a
            ad.h r2 = new ad.h
            r2.<init>()
            ad.a r2 = r2.c()
            ad.h r2 = (p015ad.h) r2
            p179i7.e.f59694e = r2
            ja.c r2 = p202ja.C5107c.f60731a
            r2.getClass()
            ja.E0 r2 = p202ja.C5107c.f()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            O2.e$a<java.lang.Integer> r7 = p202ja.C5107c.f60724T
            java.lang.Object r2 = r2.d(r7, r4)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.util.concurrent.atomic.AtomicReference<Ic.f> r4 = p179i7.e.f59690a
            dd.d r7 = new dd.d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r7.<init>(r2)
            r4.set(r7)
            r2 = 15
            int[] r4 = new int[r2]
            p179i7.e.f59696g = r4
        L1d0:
            if (r3 >= r2) goto L1dc
            int[] r4 = p179i7.e.f59696g
            int r7 = r3 * 50
            int r7 = r7 + 100
            r4[r3] = r7
            int r3 = r3 + r1
            goto L1d0
        L1dc:
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131166625(0x7f0705a1, float:1.79475E38)
            r3.getDimensionPixelSize(r4)
            i7.f r3 = p179i7.f.INSTANCE
            r3.n()
            i7.j r3 = p179i7.j.INSTANCE
            r3.t()
            com.apple.android.music.y r3 = new com.apple.android.music.y
            r3.<init>()
            com.airbnb.epoxy.Carousel.setDefaultGlobalSnapHelperFactory(r3)
            m9.b r3 = new m9.b
            r3.<init>()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r4 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            dc.c r7 = new dc.c
            r7.<init>()
            m9.a r9 = new m9.a
            r9.<init>()
            B9.h r10 = new B9.h
            r10.<init>(r3)
            r4.init(r3, r7, r9, r10)
            androidx.lifecycle.N r4 = androidx.lifecycle.N.f31455h
            androidx.lifecycle.x r7 = E.a.g(r4)
            Xj.c r9 = Nj.Y.f13596a
            Xj.b r9 = Xj.b.f26480b
            com.apple.android.music.v r10 = new com.apple.android.music.v
            r10.<init>(r3, r6)
            Nj.C1699g.c(r7, r9, r6, r10, r5)
            r0.k()
            boolean r3 = r0.i()
            java.lang.String r7 = "networkType"
            java.lang.String r10 = "getInstance(...)"
            java.lang.Class<com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker> r11 = com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker.class
            java.lang.String r12 = "AudioAnalysisSanitizer"
            if (r3 == 0) goto L25b
            M5.u$a r3 = new M5.u$a
            r3.<init>(r11)
            java.util.Set<java.lang.String> r11 = r3.f12245c
            r11.add(r12)
            M5.E r3 = r3.a()
            M5.u r3 = (M5.u) r3
            android.content.Context r11 = com.apple.android.music.AppleMusicApplication.a.a()
            N5.Z r11 = N5.Z.f(r11)
            kotlin.jvm.internal.l.f(r11, r10)
            M5.j r13 = M5.j.REPLACE
            r11.a(r12, r13, r3)
            r25 = r9
            goto L2ae
        L25b:
            androidx.work.impl.utils.h r3 = new androidx.work.impl.utils.h
            M5.s r3 = M5.s.NOT_REQUIRED
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            M5.s r15 = M5.s.UNMETERED
            kotlin.jvm.internal.l.g(r15, r7)
            androidx.work.impl.utils.h r14 = new androidx.work.impl.utils.h
            r14.<init>(r6)
            M5.B$a r13 = new M5.B$a
            r25 = r9
            r8 = 3
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.DAYS
            r13.<init>(r11, r8, r5)
            java.util.Set r24 = p042bi.v.R0(r3)
            r3 = r13
            M5.e r13 = new M5.e
            r17 = 0
            r20 = -1
            r16 = 0
            r18 = 0
            r19 = 0
            r22 = r20
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r22, r24)
            U5.z r5 = r3.f12244b
            r5.f22178j = r13
            java.util.Set<java.lang.String> r5 = r3.f12245c
            r5.add(r12)
            M5.E r3 = r3.a()
            M5.B r3 = (M5.B) r3
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            N5.Z r5 = N5.Z.f(r5)
            kotlin.jvm.internal.l.f(r5, r10)
            M5.i r8 = M5.EnumC1649i.KEEP
            r5.d(r12, r8, r3)
        L2ae:
            androidx.work.impl.utils.h r3 = new androidx.work.impl.utils.h
            M5.s r3 = M5.s.NOT_REQUIRED
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            M5.s r13 = M5.s.UNMETERED
            kotlin.jvm.internal.l.g(r13, r7)
            androidx.work.impl.utils.h r12 = new androidx.work.impl.utils.h
            r12.<init>(r6)
            M5.B$a r5 = new M5.B$a
            long r7 = (long) r2
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.DAYS
            java.lang.Class<com.apple.android.music.common.audioanalysis.AudioAnalysisRefreshWorker> r9 = com.apple.android.music.common.audioanalysis.AudioAnalysisRefreshWorker.class
            r5.<init>(r9, r7, r2)
            java.util.Set r22 = p042bi.v.R0(r3)
            M5.e r11 = new M5.e
            r15 = 0
            r18 = -1
            r14 = 1
            r16 = 0
            r17 = 0
            r20 = r18
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r20, r22)
            U5.z r2 = r5.f12244b
            r2.f22178j = r11
            java.lang.String r2 = "AudioAnalysisRefresh"
            java.util.Set<java.lang.String> r3 = r5.f12245c
            r3.add(r2)
            M5.E r3 = r5.a()
            M5.B r3 = (M5.B) r3
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            N5.Z r5 = N5.Z.f(r5)
            kotlin.jvm.internal.l.f(r5, r10)
            M5.i r7 = M5.EnumC1649i.KEEP
            r5.d(r2, r7, r3)
            com.apple.android.music.AMApplicationObserver r2 = r0.f37887j
            if (r2 == 0) goto L313
            androidx.lifecycle.N r9 = r2.f37859b
            if (r9 == 0) goto L313
            com.apple.android.music.data.emoji.EmojiProvider$Companion r7 = com.apple.android.music.data.emoji.EmojiProvider.Companion
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
            r10 = 0
            r11 = 4
            r12 = 0
            com.apple.android.music.data.emoji.EmojiProvider.Companion.init$default(r7, r8, r9, r10, r11, r12)
        L313:
            ja.Y r2 = p202ja.Y.f60604a
            r2.getClass()
            ja.E0 r2 = p202ja.Y.j()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r5 = p202ja.Y.f60620r
            java.lang.Object r2 = r2.d(r5, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L33e
            com.apple.android.music.utils.s$b r2 = com.apple.android.music.utils.C4172s.f51405c
            com.apple.android.music.utils.s r2 = r2.a()
            com.apple.android.music.utils.s$a r3 = com.apple.android.music.utils.C4172s.a.ON_CREATE_APP
            java.lang.String r5 = "auditSource"
            kotlin.jvm.internal.l.g(r3, r5)
            r7 = -1
            r2.f(r3, r7, r1)
        L33e:
            androidx.lifecycle.x r1 = E.a.g(r4)
            com.apple.android.music.z r2 = new com.apple.android.music.z
            r3 = 2
            r2.<init>(r3, r6)
            r5 = r25
            Nj.C1699g.c(r1, r5, r6, r2, r3)
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r1 = com.apple.android.music.utils.C4153i.w(r1)
            if (r1 == 0) goto L364
            boolean r1 = r0.f37878M
            if (r1 == 0) goto L35c
            goto L364
        L35c:
            com.apple.android.music.w r1 = new com.apple.android.music.w
            r1.<init>(r0)
            r0.registerActivityLifecycleCallbacks(r1)
        L364:
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.utils.C4153i.w(r1)
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r1 = com.apple.android.music.utils.C4153i.w(r1)
            if (r1 == 0) goto L380
            com.apple.android.music.E r1 = new com.apple.android.music.E
            r3 = 2
            r1.<init>(r3, r6)
            java.lang.String r2 = "AppleMusicApplication"
            com.apple.android.music.utils.H.a(r2, r5, r1)
        L380:
            androidx.lifecycle.x r1 = E.a.g(r4)
            com.apple.android.music.A r2 = new com.apple.android.music.A
            r2.<init>(r0, r6)
            r3 = 3
            Nj.C1699g.c(r1, r6, r6, r2, r3)
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            boolean r1 = r1.isLoggedIn()
            if (r1 == 0) goto L3b0
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            if (r1 == 0) goto L3a9
            r0.g()
        L3a9:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
            com.apple.android.music.pushnotifications.PushNotificationsHandler.sendRegistrationToServer(r1)
        L3b0:
            Uj.d r1 = Nj.H.b()
            com.apple.android.music.x r2 = new com.apple.android.music.x
            r2.<init>(r0, r6)
            r3 = 3
            Nj.C1699g.c(r1, r6, r6, r2, r3)
            java.io.File r1 = r0.getFilesDir()     // Catch: java.io.IOException -> L3c9
            java.lang.String r1 = r1.getAbsolutePath()     // Catch: java.io.IOException -> L3c9
            r0.c(r1)     // Catch: java.io.IOException -> L3c9
            goto L3cd
        L3c9:
            r0 = move-exception
            r0.printStackTrace()
        L3cd:
            androidx.lifecycle.N r0 = androidx.lifecycle.N.f31455h
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.C r1 = new com.apple.android.music.C
            r3 = 2
            r1.<init>(r3, r6)
            r3 = 3
            Nj.C1699g.c(r0, r6, r6, r1, r3)
            return
        L3de:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "You cannot set the tag id more than once or change the tag id after the first request has been made"
            r0.<init>(r1)
            throw r0
        L3e6:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L3e9:
            java.lang.Class<d7.a> r1 = p075d7.a.class
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r3.b(r1)
            monitor-enter(r1)
            d7.a$a r3 = p075d7.a.EnumC0660a.Uninitialized     // Catch: java.lang.Throwable -> L3fa
            r2.f56663a = r3     // Catch: java.lang.Throwable -> L3fa
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3fa
            monitor-exit(r1)
            throw r0
        L3fa:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L3fd:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r1 = "Second call to init! Modules are already initialized."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lbf
            throw r0     // Catch: java.lang.Throwable -> Lbf
        L405:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r1 = "Second call to init! Modules are already initializing."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lbf
            throw r0     // Catch: java.lang.Throwable -> Lbf
        L40d:
            monitor-exit(r4)
            throw r0
    }

    public final void onEventMainThread(com.apple.android.music.commerce.events.ExplicitSettingsUpdateEvent r1) {
            r0 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.f40040a
            p202ja.L0.g(r0)
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.utils.C4153i.A(r1, r0)
            return
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int r3) {
            r2 = this;
            super.onTrimMemory(r3)
            java.lang.String r2 = "TrimMemory"
            android.util.Pair r2 = com.apple.android.music.utils.C4171r0.a(r2)
            r0 = 20
            if (r3 == r0) goto L1b
            r0 = 40
            if (r3 == r0) goto L1b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LEVEL_"
            r0.<init>(r1)
            r0.append(r3)
        L1b:
            java.lang.Object r3 = r2.first
            java.lang.Object r2 = r2.second
            java.util.Objects.toString(r3)
            java.util.Objects.toString(r2)
            return
    }
}
