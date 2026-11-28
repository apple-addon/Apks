package com.apple.android.medialibrary.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements com.apple.android.medialibrary.library.MediaLibrary, G6.g {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static com.apple.android.medialibrary.library.a f37766E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final Xh.c f37767F = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSAccountJNIConnectorKotlin f37768A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSLookupJNIConnectorKotlin f37769B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin f37770C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final com.apple.android.mediaservices.javanative.utils.SVErrorReporter.SVErrorReporterPtr f37771D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin.RequestContextKotlinPtr f37772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.AppleMusicApplication.d f37773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f37774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E6.a f37775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E5.b f37776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.callbacks.CloudServiceNotificationCallback f37777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f37778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState f37779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.HashMap<java.lang.Integer, J6.f> f37780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O6.a f37781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.medialibrary.results.SVMediaError f37782k;
    public final java.util.concurrent.atomic.AtomicLong l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f37783m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f37784n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.apple.android.music.download.b f37785o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Xh.c f37786p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Xh.c f37787q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Xh.b f37788r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Xh.b f37789s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Xh.b f37790t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f37791u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.apple.android.medialibrary.results.h f37792v;
    public final com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback f37793x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSNetworkJNIConnectorKotlin f37794y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSBagJNIConnectorKotlin f37795z;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0458a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37796a = null;

        static {
                com.apple.android.medialibrary.results.h$a[] r0 = com.apple.android.medialibrary.results.h.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.medialibrary.library.a.C0458a.f37796a = r0
                com.apple.android.medialibrary.results.h$a r1 = com.apple.android.medialibrary.results.h.a.InitialLoadContainersFailed     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.medialibrary.library.a.C0458a.f37796a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.medialibrary.results.h$a r1 = com.apple.android.medialibrary.results.h.a.InitialLoadLyricsFailed     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.medialibrary.library.a.C0458a.f37796a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.medialibrary.results.h$a r1 = com.apple.android.medialibrary.results.h.a.InitialLoadLikesFailed     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.medialibrary.library.a f37797a;

        public b(com.apple.android.medialibrary.library.a r1) {
                r0 = this;
                r0.<init>()
                r0.f37797a = r1
                return
        }

        public final synchronized void a(com.apple.android.medialibrary.results.SVMediaError r2) {
                r1 = this;
                monitor-enter(r1)
                com.apple.android.medialibrary.library.a r0 = r1.f37797a     // Catch: java.lang.Throwable -> L7
                r0.f37782k = r2     // Catch: java.lang.Throwable -> L7
                monitor-exit(r1)
                return
            L7:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
                throw r2
        }

        public final synchronized void b(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r2) {
                r1 = this;
                monitor-enter(r1)
                java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L13
                com.apple.android.medialibrary.library.a r0 = r1.f37797a     // Catch: java.lang.Throwable -> L13
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h     // Catch: java.lang.Throwable -> L13
                java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L13
                com.apple.android.medialibrary.library.a r0 = com.apple.android.medialibrary.library.a.f37766E     // Catch: java.lang.Throwable -> L13
                com.apple.android.medialibrary.library.a r0 = r1.f37797a     // Catch: java.lang.Throwable -> L13
                r0.f37779h = r2     // Catch: java.lang.Throwable -> L13
                monitor-exit(r1)
                return
            L13:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
                throw r2
        }
    }

    static {
            Xh.c r0 = Xh.c.p()
            com.apple.android.medialibrary.library.a.f37767F = r0
            return
    }

    public a(android.content.Context r5, com.apple.android.music.download.b r6, boolean r7, com.apple.android.mediaservices.javanative.utils.SVErrorReporter.SVErrorReporterPtr r8, boolean r9, com.apple.android.music.AppleMusicApplication.d r10, com.apple.android.music.X0 r11, com.apple.android.music.V0 r12, com.apple.android.music.U0 r13, com.apple.android.music.W0 r14, com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r15) throws A6.b {
            r4 = this;
            r4.<init>()
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE
            r4.f37779h = r0
            java.lang.String r0 = "playlistDialogConnector"
            java.util.Objects.requireNonNull(r15, r0)
            r4.f37770C = r15
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin$RequestContextKotlinPtr r0 = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin.RequestContextKotlinPtr.create()
            r4.f37772a = r0
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin$RequestContextKotlinNative r1 = r0.get()
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            long r2 = r2.dsid()
            r1.setPreferredAccountDSID(r2)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin$RequestContextKotlinNative r1 = r0.get()
            P8.a r2 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r2 = r2.a()
            java.lang.String r2 = r2.a()
            r1.setDeviceFPGUID(r2)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin$RequestContextKotlinNative r1 = r0.get()
            lb.b r2 = D1.v.e()
            java.lang.String r2 = r2.k()
            r1.setStoreFrontIdentifier(r2)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin$RequestContextKotlinNative r0 = r0.get()
            r0.setShowDuplicatesDialog(r15)
            android.content.pm.ApplicationInfo r15 = r5.getApplicationInfo()
            java.lang.String r15 = r15.name
            if (r15 == 0) goto L5e
            java.lang.String r0 = "SVMediaLibraryApplication"
            boolean r15 = r15.endsWith(r0)
        L5e:
            A6.d r15 = new A6.d
            r15.<init>(r4)
            r0 = 0
            java.lang.Object r15 = java.util.Objects.requireNonNullElseGet(r0, r15)
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.CloudServiceNotificationCallback r15 = (com.apple.android.medialibrary.javanative.medialibrary.callbacks.CloudServiceNotificationCallback) r15
            r4.f37777f = r15
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback r15 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback
            A6.e r0 = new A6.e
            r1 = 0
            r0.<init>(r4, r1)
            r15.<init>(r0)
            r4.f37793x = r15
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSNetworkJNIConnectorKotlin r15 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSNetworkJNIConnectorKotlin
            r15.<init>(r11)
            r4.f37794y = r15
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSBagJNIConnectorKotlin r11 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSBagJNIConnectorKotlin
            r11.<init>(r12)
            r4.f37795z = r11
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSAccountJNIConnectorKotlin r11 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSAccountJNIConnectorKotlin
            r11.<init>(r13)
            r4.f37768A = r11
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSLookupJNIConnectorKotlin r11 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSLookupJNIConnectorKotlin
            r11.<init>(r14)
            r4.f37769B = r11
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback r11 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback
            r11.<init>(r10)
            r4.w = r11
            r4.f37774c = r5
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            r4.f37780i = r11
            E6.a r11 = new E6.a
            r11.<init>()
            java.util.HashSet r12 = new java.util.HashSet
            r12.<init>()
            r11.f3198a = r12
            r4.f37775d = r11
            E5.b r11 = new E5.b
            r11.<init>()
            java.util.concurrent.atomic.AtomicInteger r12 = new java.util.concurrent.atomic.AtomicInteger
            r13 = 0
            r12.<init>(r13)
            r11.f3194a = r12
            r4.f37776e = r11
            O6.a r11 = new O6.a
            r11.<init>()
            java.util.concurrent.ConcurrentHashMap r12 = new java.util.concurrent.ConcurrentHashMap
            r13 = 7
            r12.<init>(r13)
            r11.f14777a = r12
            r4.f37781j = r11
            java.util.concurrent.atomic.AtomicLong r11 = new java.util.concurrent.atomic.AtomicLong
            L6.a r5 = L6.a.d(r5)
            android.content.SharedPreferences r5 = r5.f11624a
            java.lang.String r12 = "cloud_revision"
            r13 = 0
            long r12 = r5.getLong(r12, r13)
            r11.<init>(r12)
            r4.l = r11
            java.util.concurrent.atomic.AtomicLong r5 = new java.util.concurrent.atomic.AtomicLong
            r5.<init>()
            r4.f37783m = r5
            r4.f37785o = r6
            r4.f37784n = r7
            Xh.c r5 = Xh.c.p()
            r4.f37786p = r5
            Xh.c r5 = Xh.c.p()
            r4.f37787q = r5
            Xh.b r5 = new Xh.b
            r5.<init>()
            r4.f37788r = r5
            Xh.b r5 = new Xh.b
            r5.<init>()
            r4.f37789s = r5
            Xh.b r5 = new Xh.b
            r5.<init>()
            r4.f37790t = r5
            r4.f37791u = r9
            r4.f37773b = r10
            r4.f37771D = r8
            java.util.Objects.toString(r11)
            return
    }

    public static synchronized p522zh.m<com.apple.android.medialibrary.results.SVMediaError> Y(android.content.Context r3) {
            java.lang.Class<com.apple.android.medialibrary.library.a> r0 = com.apple.android.medialibrary.library.a.class
            monitor-enter(r0)
            com.apple.android.medialibrary.library.a r1 = com.apple.android.medialibrary.library.a.f37766E     // Catch: java.lang.Throwable -> L1b
            java.util.Objects.toString(r1)     // Catch: java.lang.Throwable -> L1b
            com.apple.android.medialibrary.library.a r1 = com.apple.android.medialibrary.library.a.f37766E     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L1d
            zh.m r3 = r1.o0(r3)     // Catch: java.lang.Throwable -> L1b
            A6.f r1 = new A6.f     // Catch: java.lang.Throwable -> L1b
            r2 = 0
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1b
            Mh.l r3 = r3.h(r1)     // Catch: java.lang.Throwable -> L1b
            goto L28
        L1b:
            r3 = move-exception
            goto L2a
        L1d:
            A6.b r3 = new A6.b     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = "ERROR invalid instance"
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L1b
            Mh.h r3 = p522zh.m.e(r3)     // Catch: java.lang.Throwable -> L1b
        L28:
            monitor-exit(r0)
            return r3
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r3
    }

    public static synchronized com.apple.android.medialibrary.library.MediaLibrary Z(android.content.Context r14, com.apple.android.music.download.b r15, boolean r16, com.apple.android.mediaservices.javanative.utils.SVErrorReporter.SVErrorReporterPtr r17, boolean r18, com.apple.android.music.AppleMusicApplication.d r19, com.apple.android.music.X0 r20, com.apple.android.music.V0 r21, com.apple.android.music.U0 r22, com.apple.android.music.W0 r23, com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r24) throws A6.b {
            java.lang.Class<com.apple.android.medialibrary.library.a> r1 = com.apple.android.medialibrary.library.a.class
            monitor-enter(r1)
            com.apple.android.medialibrary.library.a r0 = com.apple.android.medialibrary.library.a.f37766E     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L37
            com.apple.android.medialibrary.library.a r2 = new com.apple.android.medialibrary.library.a     // Catch: java.lang.Throwable -> L2a A6.b -> L2d
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            r12 = r23
            r13 = r24
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L2a A6.b -> L2d
            com.apple.android.medialibrary.library.a.f37766E = r2     // Catch: java.lang.Throwable -> L2a A6.b -> L2d
            Xh.c r14 = com.apple.android.medialibrary.library.a.f37767F     // Catch: java.lang.Throwable -> L2a A6.b -> L2d
            java.lang.Boolean r15 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L2a A6.b -> L2d
            r14.c(r15)     // Catch: java.lang.Throwable -> L2a A6.b -> L2d
            goto L37
        L2a:
            r0 = move-exception
            r14 = r0
            goto L42
        L2d:
            r0 = move-exception
            r14 = r0
            Xh.c r15 = com.apple.android.medialibrary.library.a.f37767F     // Catch: java.lang.Throwable -> L2a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L2a
            r15.c(r0)     // Catch: java.lang.Throwable -> L2a
            throw r14     // Catch: java.lang.Throwable -> L2a
        L37:
            com.apple.android.medialibrary.library.MediaLibrary r14 = d0()     // Catch: java.lang.Throwable -> L2a
            java.util.Objects.toString(r14)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.medialibrary.library.a r14 = com.apple.android.medialibrary.library.a.f37766E     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r1)
            return r14
        L42:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            throw r14
    }

    public static synchronized com.apple.android.medialibrary.library.MediaLibrary d0() {
            java.lang.Class<com.apple.android.medialibrary.library.a> r0 = com.apple.android.medialibrary.library.a.class
            monitor-enter(r0)
            com.apple.android.medialibrary.library.a r1 = com.apple.android.medialibrary.library.a.f37766E     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            throw r1
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final Xh.b A() {
            r0 = this;
            Xh.b r0 = r0.f37788r
            return r0
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.c> B(com.apple.android.medialibrary.library.MediaLibrary.a r5) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L56
            int r0 = I6.G.f7230h
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            java.lang.String r1 = "library"
            kotlin.jvm.internal.l.g(r0, r1)
            E6.a r1 = r4.f37775d
            java.lang.String r2 = "operationManager"
            kotlin.jvm.internal.l.g(r1, r2)
            E5.b r2 = r4.f37776e
            java.lang.String r3 = "idGenerator"
            kotlin.jvm.internal.l.g(r2, r3)
            I6.G r3 = new I6.G
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            r3.<init>(r0, r5, r4, r2)
            java.util.concurrent.ExecutorService r4 = I6.V.f7270e
            Oh.o r5 = Wh.a.f25060a
            Oh.d r5 = new Oh.d
            r5.<init>(r4)
            Mh.o r4 = r3.l(r5)
            G6.i r5 = new G6.i
            r5.<init>(r3, r1)
            Mh.f r0 = new Mh.f
            r0.<init>(r4, r5)
            G6.h r4 = new G6.h
            r4.<init>(r3, r1)
            Mh.d r5 = new Mh.d
            r5.<init>(r0, r4)
            G6.j r4 = new G6.j
            r4.<init>(r3, r1)
            Mh.g r0 = new Mh.g
            r0.<init>(r5, r4)
            return r0
        L56:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setAddToFavoritesBehavior error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> C(M6.d r2, N6.g r3) {
            r1 = this;
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r0.add(r2)
            zh.m r1 = r1.D(r0, r3)
            return r1
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> D(java.util.List<M6.d> r5, N6.g r6) {
            r4 = this;
            boolean r0 = r4.r()
            if (r0 == 0) goto L4d
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            F6.k r1 = new F6.k
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = "k"
            r1.<init>(r2, r3, r4)
            r1.f3933f = r0
            r1.f3934g = r5
            r1.f3935h = r6
            java.util.concurrent.ExecutorService r5 = F6.n.f3939e
            Oh.o r6 = Wh.a.f25060a
            Oh.d r6 = new Oh.d
            r6.<init>(r5)
            Mh.o r5 = r1.l(r6)
            G6.i r6 = new G6.i
            E6.a r4 = r4.f37775d
            r6.<init>(r1, r4)
            Mh.f r0 = new Mh.f
            r0.<init>(r5, r6)
            G6.h r5 = new G6.h
            r5.<init>(r1, r4)
            Mh.d r6 = new Mh.d
            r6.<init>(r0, r5)
            G6.j r5 = new G6.j
            r5.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r6, r5)
            return r4
        L4d:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "queryEntitiesMetadata error, state = "
            r6.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    @Override // G6.g
    public final boolean E() {
            r2 = this;
            com.apple.android.medialibrary.results.h r0 = r2.f37792v
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r2 != r1) goto L1f
            if (r0 == 0) goto L1f
            int[] r2 = com.apple.android.medialibrary.library.a.C0458a.f37796a
            com.apple.android.medialibrary.results.h$a r0 = r0.f37822a
            int r0 = r0.ordinal()
            r2 = r2[r0]
            r0 = 1
            if (r2 == r0) goto L1e
            r1 = 2
            if (r2 == r1) goto L1e
            r1 = 3
            if (r2 == r1) goto L1e
            goto L1f
        L1e:
            return r0
        L1f:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> F(M6.d r3, N6.g r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r3)
            r3 = r4
            N6.h r3 = (N6.h) r3
            r3.l(r0)
            N6.h$b r0 = N6.h.b.TVSEASONS_FROM_SHOW
            r3.f13175o = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r0 = r2.f37775d
            E5.b r1 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r4, r0, r2, r1)
            return r2
        L23:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryTVSeasonsFromShow error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> G(N6.g r4) {
            r3 = this;
            boolean r0 = r3.r()
            if (r0 == 0) goto L18
            r0 = r4
            N6.h r0 = (N6.h) r0
            N6.h$b r1 = N6.h.b.TVSEASONS_FROM_LIBRARY
            r0.f13175o = r1
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f37778g
            E6.a r1 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = F6.g.u(r0, r4, r1, r3, r2)
            return r3
        L18:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryTVSeasonsFromLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> H(M6.d r3, N6.g r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r3)
            r3 = r4
            N6.h r3 = (N6.h) r3
            r3.l(r0)
            N6.h$b r0 = N6.h.b.ALBUMS_FROM_COMPOSER
            r3.f13175o = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r0 = r2.f37775d
            E5.b r1 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r4, r0, r2, r1)
            return r2
        L23:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryAlbumsFromComposer error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.c> I(com.apple.android.medialibrary.library.MediaLibrary.b r5) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L4b
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            I6.H r1 = new I6.H
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = "H"
            r1.<init>(r2, r3, r4)
            r1.f7233f = r0
            r1.f7234g = r5
            java.util.concurrent.ExecutorService r5 = I6.V.f7270e
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            r0.<init>(r5)
            Mh.o r5 = r1.l(r0)
            G6.i r0 = new G6.i
            E6.a r4 = r4.f37775d
            r0.<init>(r1, r4)
            Mh.f r2 = new Mh.f
            r2.<init>(r5, r0)
            G6.h r5 = new G6.h
            r5.<init>(r1, r4)
            Mh.d r0 = new Mh.d
            r0.<init>(r2, r5)
            G6.j r5 = new G6.j
            r5.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r0, r5)
            return r4
        L4b:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setAddToPlaylistBehavior error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    @Override // G6.g
    public final boolean J() {
            r0 = this;
            boolean r0 = r0.isReady()
            return r0
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> K(N6.g r4) {
            r3 = this;
            boolean r0 = r3.r()
            if (r0 == 0) goto L18
            r0 = r4
            N6.h r0 = (N6.h) r0
            N6.h$b r1 = N6.h.b.TVSHOWS_FROM_LIBRARY
            r0.f13175o = r1
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f37778g
            E6.a r1 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = F6.g.u(r0, r4, r1, r3, r2)
            return r3
        L18:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryTVShowsFromLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> L(N6.g r4) {
            r3 = this;
            boolean r0 = r3.r()
            if (r0 == 0) goto L18
            r0 = r4
            N6.h r0 = (N6.h) r0
            N6.h$b r1 = N6.h.b.COMPOSERS_FROM_LIBRARY
            r0.f13175o = r1
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f37778g
            E6.a r1 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = F6.g.u(r0, r4, r1, r3, r2)
            return r3
        L18:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryComposersFromLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> M(M6.d r3, N6.g r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r3)
            r3 = r4
            N6.h r3 = (N6.h) r3
            r3.l(r0)
            N6.h$b r0 = N6.h.b.ALBUMS_FROM_GENRE
            r3.f13175o = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r0 = r2.f37775d
            E5.b r1 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r4, r0, r2, r1)
            return r2
        L23:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryAlbumsFromGenre error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> N(M6.d r3, N6.g r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r3)
            r3 = r4
            N6.h r3 = (N6.h) r3
            r3.l(r0)
            N6.h$b r0 = N6.h.b.ITEMS_FROM_COMPOSER
            r3.f13175o = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r0 = r2.f37775d
            E5.b r1 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r4, r0, r2, r1)
            return r2
        L23:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryItemsFromComposer error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> O(N6.g r4) {
            r3 = this;
            boolean r0 = r3.r()
            if (r0 == 0) goto L18
            r0 = r4
            N6.h r0 = (N6.h) r0
            N6.h$b r1 = N6.h.b.GENRES_FROM_LIBRARY
            r0.f13175o = r1
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f37778g
            E6.a r1 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = F6.g.u(r0, r4, r1, r3, r2)
            return r3
        L18:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryGenresFromLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> P(M6.d r2) {
            r1 = this;
            r0 = 0
            zh.m r1 = r1.C(r2, r0)
            return r1
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> Q(M6.d r3, N6.g r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r3)
            r3 = r4
            N6.h r3 = (N6.h) r3
            r3.l(r0)
            N6.h$b r0 = N6.h.b.TVEPISODES_FROM_SEASON
            r3.f13175o = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r0 = r2.f37775d
            E5.b r1 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r4, r0, r2, r1)
            return r2
        L23:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryTVEpisodesFromSeason error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> R(N6.g r4) {
            r3 = this;
            boolean r0 = r3.r()
            if (r0 == 0) goto L18
            r0 = r4
            N6.h r0 = (N6.h) r0
            N6.h$b r1 = N6.h.b.PLAYLISTS_FROM_LIBRARY
            r0.f13175o = r1
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f37778g
            E6.a r1 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = F6.g.u(r0, r4, r1, r3, r2)
            return r3
        L18:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryPlaylistsFromLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final Xh.b S() {
            r0 = this;
            Xh.b r0 = r0.f37790t
            return r0
    }

    public final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> T(M6.d r10, com.apple.android.music.model.CollectionItemView r11, java.lang.String r12, boolean r13) {
            r9 = this;
            boolean r0 = r9.isReady()
            if (r0 == 0) goto L61
            int r0 = I6.C1308d.f7282k
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r9.f37778g
            java.lang.String r0 = "library"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "sourceCollectionItemView"
            kotlin.jvm.internal.l.g(r11, r0)
            E6.a r0 = r9.f37775d
            java.lang.String r1 = "operationManager"
            kotlin.jvm.internal.l.g(r0, r1)
            E5.b r1 = r9.f37776e
            java.lang.String r3 = "idGenerator"
            kotlin.jvm.internal.l.g(r1, r3)
            r3 = r1
            I6.d r1 = new I6.d
            java.lang.Object r3 = r3.f3194a
            java.util.concurrent.atomic.AtomicInteger r3 = (java.util.concurrent.atomic.AtomicInteger) r3
            int r7 = r3.getAndIncrement()
            r6 = r9
            r3 = r10
            r5 = r11
            r8 = r12
            r4 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            java.util.concurrent.ExecutorService r9 = I6.V.f7270e
            Oh.o r10 = Wh.a.f25060a
            Oh.d r10 = new Oh.d
            r10.<init>(r9)
            Mh.o r9 = r1.l(r10)
            G6.i r10 = new G6.i
            r10.<init>(r1, r0)
            Mh.f r11 = new Mh.f
            r11.<init>(r9, r10)
            G6.h r9 = new G6.h
            r9.<init>(r1, r0)
            Mh.d r10 = new Mh.d
            r10.<init>(r11, r9)
            G6.j r9 = new G6.j
            r9.<init>(r1, r0)
            Mh.g r11 = new Mh.g
            r11.<init>(r10, r9)
            return r11
        L61:
            r6 = r9
            A6.b r9 = new A6.b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "addItemToPlaylist error, state = "
            r10.<init>(r11)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r11 = r6.f37779h
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            Mh.h r9 = p522zh.m.e(r9)
            return r9
    }

    public final p522zh.m<p472x6.a> U(M6.d r8, kotlin.Pair<java.lang.String, java.lang.Boolean>[] r9) {
            r7 = this;
            boolean r0 = r7.isReady()
            if (r0 == 0) goto L5f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r7.f37778g
            java.lang.String r0 = I6.C1312h.f7302i
            E6.a r0 = r7.f37775d
            java.lang.String r1 = "operationManager"
            kotlin.jvm.internal.l.g(r0, r1)
            E5.b r1 = r7.f37776e
            java.lang.String r2 = "idGenerator"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "library"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "approvalActionData"
            kotlin.jvm.internal.l.g(r9, r2)
            r2 = r1
            I6.h r1 = new I6.h
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            r3 = r7
            r5 = r8
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ExecutorService r7 = I6.V.f7270e
            Oh.o r8 = Wh.a.f25060a
            Oh.d r8 = new Oh.d
            r8.<init>(r7)
            Mh.o r7 = r1.l(r8)
            G6.i r8 = new G6.i
            r8.<init>(r1, r0)
            Mh.f r9 = new Mh.f
            r9.<init>(r7, r8)
            G6.h r7 = new G6.h
            r7.<init>(r1, r0)
            Mh.d r8 = new Mh.d
            r8.<init>(r9, r7)
            G6.j r7 = new G6.j
            r7.<init>(r1, r0)
            Mh.g r9 = new Mh.g
            r9.<init>(r8, r7)
            return r9
        L5f:
            r3 = r7
            A6.b r7 = new A6.b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "approveCollaboration error, state = "
            r8.<init>(r9)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r3.f37779h
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            Mh.h r7 = p522zh.m.e(r7)
            return r7
    }

    public final p522zh.m<p472x6.a> V(M6.d r8, boolean r9) {
            r7 = this;
            boolean r0 = r7.isReady()
            if (r0 == 0) goto L5a
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r7.f37778g
            java.lang.String r0 = I6.C1313i.f7306i
            E6.a r0 = r7.f37775d
            java.lang.String r1 = "operationManager"
            kotlin.jvm.internal.l.g(r0, r1)
            E5.b r1 = r7.f37776e
            java.lang.String r2 = "idGenerator"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "library"
            kotlin.jvm.internal.l.g(r4, r2)
            r2 = r1
            I6.i r1 = new I6.i
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            r3 = r7
            r5 = r8
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ExecutorService r7 = I6.V.f7270e
            Oh.o r8 = Wh.a.f25060a
            Oh.d r8 = new Oh.d
            r8.<init>(r7)
            Mh.o r7 = r1.l(r8)
            G6.i r8 = new G6.i
            r8.<init>(r1, r0)
            Mh.f r9 = new Mh.f
            r9.<init>(r7, r8)
            G6.h r7 = new G6.h
            r7.<init>(r1, r0)
            Mh.d r8 = new Mh.d
            r8.<init>(r9, r7)
            G6.j r7 = new G6.j
            r7.<init>(r1, r0)
            Mh.g r9 = new Mh.g
            r9.<init>(r8, r7)
            return r9
        L5a:
            r3 = r7
            A6.b r7 = new A6.b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "changeCollaborationInviteType error, state = "
            r8.<init>(r9)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r3.f37779h
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            Mh.h r7 = p522zh.m.e(r7)
            return r7
    }

    public final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> W() {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L12
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            E5.b r1 = r4.f37776e
            r2 = 0
            E6.a r3 = r4.f37775d
            Mh.g r4 = I6.C1317m.v(r0, r2, r4, r3, r1)
            return r4
        L12:
            A6.b r0 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "clearDownloadedItems error, state = "
            r1.<init>(r2)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            Mh.h r4 = p522zh.m.e(r0)
            return r4
    }

    public final p522zh.m X(java.util.ArrayList r4) {
            r3 = this;
            boolean r0 = r3.isReady()
            if (r0 == 0) goto L11
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f37778g
            E6.a r1 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = I6.C1317m.v(r0, r4, r3, r1, r2)
            return r3
        L11:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "clearDownloadedItems error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m a(java.util.ArrayList r5) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L4e
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            I6.c r1 = new I6.c
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = "c"
            r1.<init>(r2, r3, r4)
            r1.f7279f = r0
            r1.f7280g = r5
            r5 = 1
            r1.f7281h = r5
            java.util.concurrent.ExecutorService r5 = I6.V.f7270e
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            r0.<init>(r5)
            Mh.o r5 = r1.l(r0)
            G6.i r0 = new G6.i
            E6.a r4 = r4.f37775d
            r0.<init>(r1, r4)
            Mh.f r2 = new Mh.f
            r2.<init>(r5, r0)
            G6.h r5 = new G6.h
            r5.<init>(r1, r4)
            Mh.d r0 = new Mh.d
            r0.<init>(r2, r5)
            G6.j r5 = new G6.j
            r5.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r0, r5)
            return r4
        L4e:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "addToLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    public final long a0() {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L12
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r2.f37778g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r2 = r2.get()
            int r2 = r2.libraryDownloadRevisionNumber()
            long r0 = (long) r2
            return r0
        L12:
            r0 = -1
            return r0
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m b(java.util.List r8, java.util.List r9) {
            r7 = this;
            boolean r0 = r7.isReady()
            if (r0 == 0) goto L5e
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r7.f37778g
            int r0 = I6.L.f7245j
            java.lang.String r0 = "library"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "looksUps"
            kotlin.jvm.internal.l.g(r9, r0)
            E5.b r0 = r7.f37776e
            java.lang.String r1 = "idGenerator"
            kotlin.jvm.internal.l.g(r0, r1)
            I6.L r1 = new I6.L
            java.lang.Object r0 = r0.f3194a
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            int r6 = r0.getAndIncrement()
            r5 = r7
            r3 = r8
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ExecutorService r7 = I6.V.f7270e
            Oh.o r8 = Wh.a.f25060a
            Oh.d r8 = new Oh.d
            r8.<init>(r7)
            Mh.o r7 = r1.l(r8)
            G6.i r8 = new G6.i
            E6.a r9 = r5.f37775d
            r8.<init>(r1, r9)
            Mh.f r0 = new Mh.f
            r0.<init>(r7, r8)
            G6.h r7 = new G6.h
            r7.<init>(r1, r9)
            Mh.d r8 = new Mh.d
            r8.<init>(r0, r7)
            G6.j r7 = new G6.j
            r7.<init>(r1, r9)
            Mh.g r9 = new Mh.g
            r9.<init>(r8, r7)
            return r9
        L5e:
            r5 = r7
            A6.b r7 = new A6.b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "setItemLikeState error, state = "
            r8.<init>(r9)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r5.f37779h
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            Mh.h r7 = p522zh.m.e(r7)
            return r7
    }

    public final p522zh.m<p472x6.a> b0(M6.d r5) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L56
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            java.lang.String r1 = I6.r.f7339h
            E6.a r1 = r4.f37775d
            java.lang.String r2 = "operationManager"
            kotlin.jvm.internal.l.g(r1, r2)
            E5.b r2 = r4.f37776e
            java.lang.String r3 = "idGenerator"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "library"
            kotlin.jvm.internal.l.g(r0, r3)
            I6.r r3 = new I6.r
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            r3.<init>(r2, r5, r0, r4)
            java.util.concurrent.ExecutorService r4 = I6.V.f7270e
            Oh.o r5 = Wh.a.f25060a
            Oh.d r5 = new Oh.d
            r5.<init>(r4)
            Mh.o r4 = r3.l(r5)
            G6.i r5 = new G6.i
            r5.<init>(r3, r1)
            Mh.f r0 = new Mh.f
            r0.<init>(r4, r5)
            G6.h r4 = new G6.h
            r4.<init>(r3, r1)
            Mh.d r5 = new Mh.d
            r5.<init>(r0, r4)
            G6.j r4 = new G6.j
            r4.<init>(r3, r1)
            Mh.g r0 = new Mh.g
            r0.<init>(r5, r4)
            return r0
        L56:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "endCollaboration error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final com.apple.android.medialibrary.results.h c() {
            r0 = this;
            com.apple.android.medialibrary.results.h r0 = r0.f37792v
            return r0
    }

    public final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> c0(android.content.Context r13) {
            r12 = this;
            boolean r0 = r12.E()
            com.apple.android.medialibrary.library.a$b r7 = new com.apple.android.medialibrary.library.a$b
            r7.<init>(r12)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r12.f37779h
            java.util.Objects.toString(r1)
            com.apple.android.medialibrary.results.h r1 = r12.f37792v
            java.util.Objects.toString(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r12.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r1 != r2) goto L29
            com.apple.android.medialibrary.results.h r1 = r12.f37792v
            if (r1 == 0) goto L29
            com.apple.android.medialibrary.results.h$a r1 = r1.f37822a
            if (r1 == 0) goto L29
            com.apple.android.medialibrary.results.h$a r2 = com.apple.android.medialibrary.results.h.a.ResourcesFailed
            if (r1 != r2) goto L29
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE
            r12.f37779h = r1
        L29:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r12.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE
            if (r1 == r2) goto L72
            if (r0 == 0) goto L32
            goto L72
        L32:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "ML trying to initialize in an invalid state "
            r13.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r12.f37779h
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            if (r13 == 0) goto L51
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r0 == 0) goto L51
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.log(r13)
        L51:
            A6.b r13 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "initialize error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r12 = r12.f37779h
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidState
            r0.<init>(r1)
            r13.<init>(r12, r0)
            Mh.h r12 = p522zh.m.e(r13)
            return r12
        L72:
            I6.u r1 = new I6.u
            E5.b r0 = r12.f37776e
            java.lang.Object r0 = r0.f3194a
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            int r9 = r0.getAndIncrement()
            boolean r4 = r12.f37784n
            boolean r11 = r12.f37791u
            com.apple.android.music.download.b r3 = r12.f37785o
            Xh.c r5 = r12.f37786p
            Xh.c r6 = r12.f37787q
            r10 = r12
            r8 = r12
            r2 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.util.concurrent.ExecutorService r12 = I6.V.f7270e
            Oh.o r13 = Wh.a.f25060a
            Oh.d r13 = new Oh.d
            r13.<init>(r12)
            Mh.o r12 = r1.l(r13)
            G6.i r13 = new G6.i
            E6.a r0 = r8.f37775d
            r13.<init>(r1, r0)
            Mh.f r2 = new Mh.f
            r2.<init>(r12, r13)
            G6.h r12 = new G6.h
            r12.<init>(r1, r0)
            Mh.d r13 = new Mh.d
            r13.<init>(r2, r12)
            G6.j r12 = new G6.j
            r12.<init>(r1, r0)
            Mh.g r0 = new Mh.g
            r0.<init>(r13, r12)
            return r0
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> d(M6.d r3, N6.g r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r3)
            r3 = r4
            N6.h r3 = (N6.h) r3
            r3.l(r0)
            N6.h$b r0 = N6.h.b.ITEMS_FROM_ALBUM
            r3.f13175o = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r0 = r2.f37775d
            E5.b r1 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r4, r0, r2, r1)
            return r2
        L23:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryItemsFromAlbum error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> e(M6.d r3, N6.g r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r3)
            r3 = r4
            N6.h r3 = (N6.h) r3
            r3.l(r0)
            N6.h$b r0 = N6.h.b.ITEMS_FROM_PLAYLIST
            r3.f13175o = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r0 = r2.f37775d
            E5.b r1 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r4, r0, r2, r1)
            return r2
        L23:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryItemsFromPlaylist error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    public final boolean e0() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r1.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            if (r1 == r0) goto L15
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS
            if (r1 == r0) goto L15
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS
            if (r1 == r0) goto L15
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.VALIDATING
            if (r1 != r0) goto L13
            goto L15
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final Xh.c f() {
            r0 = this;
            Xh.c r0 = r0.f37786p
            return r0
    }

    public final boolean f0() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r1 = d0()
            if (r1 == 0) goto L20
            com.apple.android.medialibrary.library.MediaLibrary r1 = d0()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r1.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED
            if (r1 == r0) goto L1e
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.CONTAINERS_INITIALIZED
            if (r1 == r0) goto L1e
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.LYRICS_INITIALIZED
            if (r1 == r0) goto L1e
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.TASTES_INITIALIZED
            if (r1 != r0) goto L20
        L1e:
            r1 = 1
            return r1
        L20:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> g(N6.g r4) {
            r3 = this;
            boolean r0 = r3.r()
            if (r0 == 0) goto L18
            r0 = r4
            N6.h r0 = (N6.h) r0
            N6.h$b r1 = N6.h.b.ITEMS_FROM_LIBRARY
            r0.f13175o = r1
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f37778g
            E6.a r1 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = F6.g.u(r0, r4, r1, r3, r2)
            return r3
        L18:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryItemsFromLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    public final p522zh.m<p472x6.a> g0(java.lang.String r8, java.lang.String r9) {
            r7 = this;
            boolean r0 = r7.isReady()
            if (r0 == 0) goto L64
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r7.f37778g
            java.lang.String r0 = I6.C1325v.f7357i
            E6.a r0 = r7.f37775d
            java.lang.String r1 = "operationManager"
            kotlin.jvm.internal.l.g(r0, r1)
            E5.b r1 = r7.f37776e
            java.lang.String r2 = "idGenerator"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "library"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "playlistGlobalId"
            kotlin.jvm.internal.l.g(r8, r2)
            java.lang.String r2 = "inviteUrl"
            kotlin.jvm.internal.l.g(r9, r2)
            r2 = r1
            I6.v r1 = new I6.v
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            r3 = r7
            r5 = r8
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ExecutorService r7 = I6.V.f7270e
            Oh.o r8 = Wh.a.f25060a
            Oh.d r8 = new Oh.d
            r8.<init>(r7)
            Mh.o r7 = r1.l(r8)
            G6.i r8 = new G6.i
            r8.<init>(r1, r0)
            Mh.f r9 = new Mh.f
            r9.<init>(r7, r8)
            G6.h r7 = new G6.h
            r7.<init>(r1, r0)
            Mh.d r8 = new Mh.d
            r8.<init>(r9, r7)
            G6.j r7 = new G6.j
            r7.<init>(r1, r0)
            Mh.g r9 = new Mh.g
            r9.<init>(r8, r7)
            return r9
        L64:
            r3 = r7
            A6.b r7 = new A6.b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "joinCollaboration error, state = "
            r8.<init>(r9)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r3.f37779h
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            Mh.h r7 = p522zh.m.e(r7)
            return r7
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> h(N6.g r4) {
            r3 = this;
            boolean r0 = r3.r()
            if (r0 == 0) goto L18
            r0 = r4
            N6.h r0 = (N6.h) r0
            N6.h$b r1 = N6.h.b.ARTISTS_FROM_LIBRARY
            r0.f13175o = r1
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f37778g
            E6.a r1 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = F6.g.u(r0, r4, r1, r3, r2)
            return r3
        L18:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryArtistsFromLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    public final long h0() {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto Ld
            java.util.concurrent.atomic.AtomicLong r2 = r2.f37783m
            long r0 = r2.get()
            return r0
        Ld:
            r0 = -1
            return r0
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final Xh.c i() {
            r0 = this;
            Xh.c r0 = r0.f37787q
            return r0
    }

    public final p522zh.m<p472x6.a> i0(M6.d r5) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L56
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            java.lang.String r1 = I6.w.f7361h
            E6.a r1 = r4.f37775d
            java.lang.String r2 = "operationManager"
            kotlin.jvm.internal.l.g(r1, r2)
            E5.b r2 = r4.f37776e
            java.lang.String r3 = "idGenerator"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "library"
            kotlin.jvm.internal.l.g(r0, r3)
            I6.w r3 = new I6.w
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            r3.<init>(r2, r5, r0, r4)
            java.util.concurrent.ExecutorService r4 = I6.V.f7270e
            Oh.o r5 = Wh.a.f25060a
            Oh.d r5 = new Oh.d
            r5.<init>(r4)
            Mh.o r4 = r3.l(r5)
            G6.i r5 = new G6.i
            r5.<init>(r3, r1)
            Mh.f r0 = new Mh.f
            r0.<init>(r4, r5)
            G6.h r4 = new G6.h
            r4.<init>(r3, r1)
            Mh.d r5 = new Mh.d
            r5.<init>(r0, r4)
            G6.j r4 = new G6.j
            r4.<init>(r3, r1)
            Mh.g r0 = new Mh.g
            r0.<init>(r5, r4)
            return r0
        L56:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "leaveCollaboration error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final boolean isReady() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r1.f37779h
            if (r1 == 0) goto La
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r1 != r0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> j(java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, N6.g> r4) {
            r3 = this;
            boolean r0 = r3.r()
            if (r0 == 0) goto L11
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f37778g
            E6.a r1 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = F6.c.u(r0, r4, r1, r3, r2)
            return r3
        L11:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryEntitiesFromLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    public final p522zh.m<com.apple.android.medialibrary.results.l> j0(java.util.List<M6.d> r3, N6.g r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L1b
            r0 = r4
            N6.h r0 = (N6.h) r0
            N6.h$b r1 = N6.h.b.ITEMS_METADATA
            r0.f13175o = r1
            r0.l(r3)
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r0 = r2.f37775d
            E5.b r1 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r4, r0, r2, r1)
            return r2
        L1b:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryItemsFromEntities error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> k(M6.d r3, N6.g r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r3)
            r3 = r4
            N6.h r3 = (N6.h) r3
            r3.l(r0)
            N6.h$b r0 = N6.h.b.ITEMS_FROM_ARTIST
            r3.f13175o = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r0 = r2.f37775d
            E5.b r1 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r4, r0, r2, r1)
            return r2
        L23:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryItemsFromArtist error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    public final p522zh.m<com.apple.android.medialibrary.results.l> k0() {
            r4 = this;
            boolean r0 = r4.r()
            if (r0 == 0) goto L49
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            F6.e r1 = new F6.e
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = F6.e.f3920g
            r1.<init>(r2, r3, r4)
            r1.f3921f = r0
            java.util.concurrent.ExecutorService r0 = F6.n.f3939e
            Oh.o r2 = Wh.a.f25060a
            Oh.d r2 = new Oh.d
            r2.<init>(r0)
            Mh.o r0 = r1.l(r2)
            G6.i r2 = new G6.i
            E6.a r4 = r4.f37775d
            r2.<init>(r1, r4)
            Mh.f r3 = new Mh.f
            r3.<init>(r0, r2)
            G6.h r0 = new G6.h
            r0.<init>(r1, r4)
            Mh.d r2 = new Mh.d
            r2.<init>(r3, r0)
            G6.j r0 = new G6.j
            r0.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r2, r0)
            return r4
        L49:
            A6.b r0 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "queryItemsFromHistoryPlaylist error, state = "
            r1.<init>(r2)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            Mh.h r4 = p522zh.m.e(r0)
            return r4
    }

    @Override // G6.g
    public final boolean l() {
            r0 = this;
            boolean r0 = r0.r()
            return r0
    }

    public final p522zh.m<com.apple.android.medialibrary.results.l> l0(boolean r11) {
            r10 = this;
            boolean r0 = r10.r()
            if (r0 == 0) goto Ldb
            int r0 = F6.m.f3938f
            N6.a$b r0 = new N6.a$b
            r0.<init>()
            N6.a$a r1 = N6.a.EnumC0127a.ALBUM
            r0.b(r1)
            N6.a$a r1 = N6.a.EnumC0127a.COMPILATION
            r0.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.e(r1)
            N6.g$c r2 = N6.g.c.MediaTypeMusicVideo
            r0.c(r2)
            N6.g$c r3 = N6.g.c.MediaTypeMovie
            r0.c(r3)
            N6.g$c r3 = N6.g.c.MediaTypeTVShow
            r0.c(r3)
            r3 = 1
            r0.f13186k = r3
            N6.l$a r4 = N6.l.a.BY_PIN_POSITION
            N6.l$b r5 = N6.l.b.ASCENDING_ORDER
            N6.l r6 = new N6.l
            r6.<init>(r4, r5)
            r0.f13176a = r6
            if (r11 == 0) goto L3e
            N6.g$a r6 = N6.g.a.Downloaded
            goto L40
        L3e:
            N6.g$a r6 = N6.g.a.None
        L40:
            r0.f13138o = r6
            N6.i$a r6 = new N6.i$a
            r6.<init>()
            r7 = 0
            r6.f13197p = r7
            r6.f13195n = r3
            r6.f13199r = r7
            r6.f13186k = r3
            N6.l r8 = new N6.l
            r8.<init>(r4, r5)
            r6.f13176a = r8
            if (r11 == 0) goto L5c
            N6.g$a r8 = N6.g.a.Downloaded
            goto L5e
        L5c:
            N6.g$a r8 = N6.g.a.None
        L5e:
            r6.f13178c = r8
            N6.f$a r8 = new N6.f$a
            r8.<init>()
            r8.f13181f = r3
            r8.f13186k = r3
            r8.c(r1)
            r8.b(r2)
            N6.l r9 = new N6.l
            r9.<init>(r4, r5)
            r8.f13176a = r9
            if (r11 == 0) goto L7b
            N6.g$a r9 = N6.g.a.Downloaded
            goto L7d
        L7b:
            N6.g$a r9 = N6.g.a.None
        L7d:
            r8.f13178c = r9
            N6.b$a r9 = new N6.b$a
            r9.<init>()
            int r1 = r1.a()
            r9.f13144m = r1
            int r2 = r2.a()
            r1 = r1 | r2
            r9.f13144m = r1
            r9.f13145n = r7
            r9.f13186k = r3
            N6.l r1 = new N6.l
            r1.<init>(r4, r5)
            r9.f13176a = r1
            if (r11 == 0) goto La1
            N6.g$a r11 = N6.g.a.Downloaded
            goto La3
        La1:
            N6.g$a r11 = N6.g.a.None
        La3:
            r9.f13178c = r11
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            N6.g r0 = r0.a()
            r11.put(r1, r0)
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            N6.g r1 = r6.a()
            r11.put(r0, r1)
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            N6.f r1 = new N6.f
            r1.<init>(r8)
            r11.put(r0, r1)
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist
            N6.b r1 = new N6.b
            r1.<init>(r9)
            r11.put(r0, r1)
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r10.f37778g
            E6.a r1 = r10.f37775d
            E5.b r2 = r10.f37776e
            Mh.g r10 = F6.c.u(r0, r11, r1, r10, r2)
            return r10
        Ldb:
            A6.b r11 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryPinsFromLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r10 = r10.f37779h
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r11.<init>(r10)
            Mh.h r10 = p522zh.m.e(r11)
            return r10
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.c> m(M6.d r5, boolean r6) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L4d
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            I6.o r1 = new I6.o
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = "o"
            r1.<init>(r2, r3, r4)
            r1.f7330f = r0
            r1.f7331g = r5
            r1.f7332h = r6
            java.util.concurrent.ExecutorService r5 = I6.V.f7270e
            Oh.o r6 = Wh.a.f25060a
            Oh.d r6 = new Oh.d
            r6.<init>(r5)
            Mh.o r5 = r1.l(r6)
            G6.i r6 = new G6.i
            E6.a r4 = r4.f37775d
            r6.<init>(r1, r4)
            Mh.f r0 = new Mh.f
            r0.<init>(r5, r6)
            G6.h r5 = new G6.h
            r5.<init>(r1, r4)
            Mh.d r6 = new Mh.d
            r6.<init>(r0, r5)
            G6.j r5 = new G6.j
            r5.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r6, r5)
            return r4
        L4d:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "deleteFromLibrary error, state = "
            r6.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    public final p522zh.m<com.apple.android.medialibrary.results.l> m0(M6.d r3, boolean r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L2e
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.f r1 = new N6.f
            r1.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r3)
            r3 = r4 ^ 1
            r1.f13167f = r3
            r1.l(r0)
            N6.h$b r3 = N6.h.b.COLLABORATORS_FROM_PLAYLIST
            r1.f13175o = r3
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r4 = r2.f37775d
            E5.b r0 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r1, r4, r2, r0)
            return r2
        L2e:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryItemsFromPlaylist error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr n() {
            r0 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r0.f37778g
            return r0
    }

    public final p522zh.m<p472x6.a> n0(M6.d r8, java.lang.String r9) {
            r7 = this;
            boolean r0 = r7.isReady()
            if (r0 == 0) goto L5f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r7.f37778g
            java.lang.String r0 = I6.A.f7208i
            E6.a r0 = r7.f37775d
            java.lang.String r1 = "operationManager"
            kotlin.jvm.internal.l.g(r0, r1)
            E5.b r1 = r7.f37776e
            java.lang.String r2 = "idGenerator"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "library"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "socialProfileId"
            kotlin.jvm.internal.l.g(r9, r2)
            r2 = r1
            I6.A r1 = new I6.A
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            r5 = r7
            r3 = r8
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ExecutorService r7 = I6.V.f7270e
            Oh.o r8 = Wh.a.f25060a
            Oh.d r8 = new Oh.d
            r8.<init>(r7)
            Mh.o r7 = r1.l(r8)
            G6.i r8 = new G6.i
            r8.<init>(r1, r0)
            Mh.f r9 = new Mh.f
            r9.<init>(r7, r8)
            G6.h r7 = new G6.h
            r7.<init>(r1, r0)
            Mh.d r8 = new Mh.d
            r8.<init>(r9, r7)
            G6.j r7 = new G6.j
            r7.<init>(r1, r0)
            Mh.g r9 = new Mh.g
            r9.<init>(r8, r7)
            return r9
        L5f:
            r5 = r7
            A6.b r7 = new A6.b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "removeCollaboration error, state = "
            r8.<init>(r9)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r5.f37779h
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            Mh.h r7 = p522zh.m.e(r7)
            return r7
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> o(boolean r5) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L4b
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            I6.q r1 = new I6.q
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = I6.C1321q.f7336h
            r1.<init>(r2, r3, r4)
            r1.f7337f = r0
            r1.f7338g = r5
            java.util.concurrent.ExecutorService r5 = I6.V.f7270e
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            r0.<init>(r5)
            Mh.o r5 = r1.l(r0)
            G6.i r0 = new G6.i
            E6.a r4 = r4.f37775d
            r0.<init>(r1, r4)
            Mh.f r2 = new Mh.f
            r2.<init>(r5, r0)
            G6.h r5 = new G6.h
            r5.<init>(r1, r4)
            Mh.d r0 = new Mh.d
            r0.<init>(r2, r5)
            G6.j r5 = new G6.j
            r5.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r0, r5)
            return r4
        L4b:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "enablePrivateListening error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    public final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> o0(android.content.Context r6) {
            r5 = this;
            r0 = 0
            r5.f37792v = r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r5.f37779h
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r5.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE
            if (r0 == r1) goto L76
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r5.f37778g
            com.apple.android.medialibrary.library.a$b r1 = new com.apple.android.medialibrary.library.a$b
            r1.<init>(r5)
            I6.D r2 = new I6.D
            E5.b r3 = r5.f37776e
            java.lang.Object r3 = r3.f3194a
            java.util.concurrent.atomic.AtomicInteger r3 = (java.util.concurrent.atomic.AtomicInteger) r3
            int r3 = r3.getAndIncrement()
            java.lang.String r4 = "D"
            r2.<init>(r3, r4, r5)
            r2.f7219f = r6
            r2.f7220g = r0
            Xh.c r0 = r5.f37786p
            r2.f7221h = r0
            Xh.c r0 = r5.f37787q
            r2.f7222i = r0
            r2.f7223j = r1
            int r0 = p416u6.a.f76477b
            java.lang.String r0 = "MediaLibrary.sqlitedb"
            java.io.File r6 = r6.getDatabasePath(r0)
            java.lang.String r6 = r6.getAbsolutePath()
            java.lang.String r1 = ""
            java.lang.String r6 = r6.replaceAll(r0, r1)
            r2.f7224k = r6
            java.util.concurrent.ExecutorService r6 = I6.V.f7270e
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            r0.<init>(r6)
            Mh.o r6 = r2.l(r0)
            G6.i r0 = new G6.i
            E6.a r5 = r5.f37775d
            r0.<init>(r2, r5)
            Mh.f r1 = new Mh.f
            r1.<init>(r6, r0)
            G6.h r6 = new G6.h
            r6.<init>(r2, r5)
            Mh.d r0 = new Mh.d
            r0.<init>(r1, r6)
            G6.j r6 = new G6.j
            r6.<init>(r2, r5)
            Mh.g r5 = new Mh.g
            r5.<init>(r0, r6)
            return r5
        L76:
            A6.b r6 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "reset error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = r5.f37779h
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            Mh.h r5 = p522zh.m.e(r6)
            return r5
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<java.lang.Boolean> p(N6.g r5) {
            r4 = this;
            boolean r0 = r4.r()
            if (r0 == 0) goto L4b
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            F6.b r1 = new F6.b
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = "b"
            r1.<init>(r2, r3, r4)
            r1.f3915g = r0
            r1.f3914f = r5
            java.util.concurrent.ExecutorService r5 = F6.n.f3939e
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            r0.<init>(r5)
            Mh.o r5 = r1.l(r0)
            G6.i r0 = new G6.i
            E6.a r4 = r4.f37775d
            r0.<init>(r1, r4)
            Mh.f r2 = new Mh.f
            r2.<init>(r5, r0)
            G6.h r5 = new G6.h
            r5.<init>(r1, r4)
            Mh.d r0 = new Mh.d
            r0.<init>(r2, r5)
            G6.j r5 = new G6.j
            r5.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r0, r5)
            return r4
        L4b:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "isEmpty error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    public final p522zh.m<p472x6.a> p0(M6.d r5) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L56
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            java.lang.String r1 = I6.C.f7216h
            E6.a r1 = r4.f37775d
            java.lang.String r2 = "operationManager"
            kotlin.jvm.internal.l.g(r1, r2)
            E5.b r2 = r4.f37776e
            java.lang.String r3 = "idGenerator"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "library"
            kotlin.jvm.internal.l.g(r0, r3)
            I6.C r3 = new I6.C
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            r3.<init>(r2, r5, r0, r4)
            java.util.concurrent.ExecutorService r4 = I6.V.f7270e
            Oh.o r5 = Wh.a.f25060a
            Oh.d r5 = new Oh.d
            r5.<init>(r4)
            Mh.o r4 = r3.l(r5)
            G6.i r5 = new G6.i
            r5.<init>(r3, r1)
            Mh.f r0 = new Mh.f
            r0.<init>(r4, r5)
            G6.h r4 = new G6.h
            r4.<init>(r3, r1)
            Mh.d r5 = new Mh.d
            r5.<init>(r0, r4)
            G6.j r4 = new G6.j
            r4.<init>(r3, r1)
            Mh.g r0 = new Mh.g
            r0.<init>(r5, r4)
            return r0
        L56:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "endCollaboration error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<p434v6.a> q(java.util.List<M6.d> r3) {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary$c r0 = com.apple.android.medialibrary.library.MediaLibrary.c.Unknown
            r1 = 1
            zh.m r2 = r2.w(r3, r0, r1)
            return r2
    }

    public final long q0() {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto Ld
            java.util.concurrent.atomic.AtomicLong r2 = r2.l
            long r0 = r2.get()
            return r0
        Ld:
            r0 = -1
            return r0
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final boolean r() {
            r5 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r5.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            r2 = 1
            r3 = 0
            if (r0 == r1) goto Lf
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS
            if (r0 != r1) goto Ld
            goto Lf
        Ld:
            r1 = r3
            goto L10
        Lf:
            r1 = r2
        L10:
            boolean r4 = r5.isReady()
            if (r4 != 0) goto L36
            if (r1 != 0) goto L36
            boolean r1 = r5.f0()
            if (r1 != 0) goto L36
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r0 != r1) goto L35
            com.apple.android.medialibrary.results.h r5 = r5.f37792v
            if (r5 == 0) goto L35
            com.apple.android.medialibrary.results.h$a r5 = r5.f37822a
            com.apple.android.medialibrary.results.h$a r0 = com.apple.android.medialibrary.results.h.a.InitialLoadItemsFailed
            if (r5 == r0) goto L35
            com.apple.android.medialibrary.results.h$a r0 = com.apple.android.medialibrary.results.h.a.ValidationFailed
            if (r5 == r0) goto L35
            com.apple.android.medialibrary.results.h$a r0 = com.apple.android.medialibrary.results.h.a.ResourcesFailed
            if (r5 == r0) goto L35
            goto L36
        L35:
            return r3
        L36:
            return r2
    }

    public final Mh.g r0(com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef r3, java.util.ArrayList r4) {
            r2 = this;
            java.util.ArrayList r0 = I6.F.f7228g
            java.lang.String r0 = "playlistSessionSRef"
            kotlin.jvm.internal.l.g(r3, r0)
            E5.b r0 = r2.f37776e
            java.lang.String r1 = "idGenerator"
            kotlin.jvm.internal.l.g(r0, r1)
            I6.F r1 = new I6.F
            java.lang.Object r0 = r0.f3194a
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            int r0 = r0.getAndIncrement()
            r1.<init>(r3, r2, r0, r4)
            java.util.concurrent.ExecutorService r3 = I6.V.f7270e
            Oh.o r4 = Wh.a.f25060a
            Oh.d r4 = new Oh.d
            r4.<init>(r3)
            Mh.o r3 = r1.l(r4)
            G6.i r4 = new G6.i
            E6.a r2 = r2.f37775d
            r4.<init>(r1, r2)
            Mh.f r0 = new Mh.f
            r0.<init>(r3, r4)
            G6.h r3 = new G6.h
            r3.<init>(r1, r2)
            Mh.d r4 = new Mh.d
            r4.<init>(r0, r3)
            G6.j r3 = new G6.j
            r3.<init>(r1, r2)
            Mh.g r2 = new Mh.g
            r2.<init>(r4, r3)
            return r2
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.c> s(java.util.List<M6.d> r8, java.util.List<com.apple.android.music.model.CollectionItemView> r9) {
            r7 = this;
            boolean r0 = r7.isReady()
            if (r0 == 0) goto L5e
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r7.f37778g
            int r0 = I6.M.f7250i
            java.lang.String r0 = "library"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "collectionItemViews"
            kotlin.jvm.internal.l.g(r9, r0)
            E5.b r0 = r7.f37776e
            java.lang.String r1 = "idGenerator"
            kotlin.jvm.internal.l.g(r0, r1)
            I6.M r1 = new I6.M
            java.lang.Object r0 = r0.f3194a
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            int r6 = r0.getAndIncrement()
            r5 = r7
            r3 = r8
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ExecutorService r7 = I6.V.f7270e
            Oh.o r8 = Wh.a.f25060a
            Oh.d r8 = new Oh.d
            r8.<init>(r7)
            Mh.o r7 = r1.l(r8)
            G6.i r8 = new G6.i
            E6.a r9 = r5.f37775d
            r8.<init>(r1, r9)
            Mh.f r0 = new Mh.f
            r0.<init>(r7, r8)
            G6.h r7 = new G6.h
            r7.<init>(r1, r9)
            Mh.d r8 = new Mh.d
            r8.<init>(r0, r7)
            G6.j r7 = new G6.j
            r7.<init>(r1, r9)
            Mh.g r9 = new Mh.g
            r9.<init>(r8, r7)
            return r9
        L5e:
            r5 = r7
            A6.b r7 = new A6.b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "setItemLikeState error, state = "
            r8.<init>(r9)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r5.f37779h
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            Mh.h r7 = p522zh.m.e(r7)
            return r7
    }

    public final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> s0(M6.a r8) {
            r7 = this;
            boolean r0 = r7.isReady()
            if (r0 == 0) goto L15
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r7.f37778g
            com.apple.android.medialibrary.library.MediaLibrary$d r3 = com.apple.android.medialibrary.library.MediaLibrary.d.SourceLibraryPage
            E6.a r5 = r7.f37775d
            E5.b r6 = r7.f37776e
            r4 = r7
            r2 = r8
            Mh.g r7 = I6.C1314j.v(r1, r2, r3, r4, r5, r6)
            return r7
        L15:
            r4 = r7
            A6.b r7 = new A6.b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "setItemDownloaded error, state = "
            r8.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r4.f37779h
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            Mh.h r7 = p522zh.m.e(r7)
            return r7
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary, G6.g
    public final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState state() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            return r0
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> t(M6.d r3, N6.g r4) {
            r2 = this;
            boolean r0 = r2.r()
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r3)
            r3 = r4
            N6.h r3 = (N6.h) r3
            r3.l(r0)
            N6.h$b r0 = N6.h.b.ALBUMS_FROM_ARTIST
            r3.f13175o = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            E6.a r0 = r2.f37775d
            E5.b r1 = r2.f37776e
            Mh.g r2 = F6.g.u(r3, r4, r0, r2, r1)
            return r2
        L23:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "queryAlbumsFromArtist error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
            return r2
    }

    public final p522zh.m<p472x6.a> t0(M6.d r8, boolean r9) {
            r7 = this;
            boolean r0 = r7.isReady()
            if (r0 == 0) goto L5a
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r7.f37778g
            java.lang.String r0 = I6.I.f7235i
            E6.a r0 = r7.f37775d
            java.lang.String r1 = "operationManager"
            kotlin.jvm.internal.l.g(r0, r1)
            E5.b r1 = r7.f37776e
            java.lang.String r2 = "idGenerator"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "library"
            kotlin.jvm.internal.l.g(r4, r2)
            r2 = r1
            I6.I r1 = new I6.I
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            r3 = r7
            r5 = r8
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ExecutorService r7 = I6.V.f7270e
            Oh.o r8 = Wh.a.f25060a
            Oh.d r8 = new Oh.d
            r8.<init>(r7)
            Mh.o r7 = r1.l(r8)
            G6.i r8 = new G6.i
            r8.<init>(r1, r0)
            Mh.f r9 = new Mh.f
            r9.<init>(r7, r8)
            G6.h r7 = new G6.h
            r7.<init>(r1, r0)
            Mh.d r8 = new Mh.d
            r8.<init>(r9, r7)
            G6.j r7 = new G6.j
            r7.<init>(r1, r0)
            Mh.g r9 = new Mh.g
            r9.<init>(r8, r7)
            return r9
        L5a:
            r3 = r7
            A6.b r7 = new A6.b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "startCollaboration error, state = "
            r8.<init>(r9)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r3.f37779h
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            Mh.h r7 = p522zh.m.e(r7)
            return r7
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> u(M6.d r9, com.apple.android.medialibrary.library.MediaLibrary.d r10) {
            r8 = this;
            boolean r0 = r8.isReady()
            if (r0 == 0) goto L49
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r8.f37778g
            I6.j r1 = new I6.j
            E5.b r0 = r8.f37776e
            java.lang.Object r0 = r0.f3194a
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            int r7 = r0.getAndIncrement()
            r4 = 0
            r6 = r8
            r3 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            java.util.concurrent.ExecutorService r8 = I6.V.f7270e
            Oh.o r9 = Wh.a.f25060a
            Oh.d r9 = new Oh.d
            r9.<init>(r8)
            Mh.o r8 = r1.l(r9)
            G6.i r9 = new G6.i
            E6.a r10 = r6.f37775d
            r9.<init>(r1, r10)
            Mh.f r0 = new Mh.f
            r0.<init>(r8, r9)
            G6.h r8 = new G6.h
            r8.<init>(r1, r10)
            Mh.d r9 = new Mh.d
            r9.<init>(r0, r8)
            G6.j r8 = new G6.j
            r8.<init>(r1, r10)
            Mh.g r10 = new Mh.g
            r10.<init>(r9, r8)
            return r10
        L49:
            r6 = r8
            A6.b r8 = new A6.b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "clearItemDownloadState error, state = "
            r9.<init>(r10)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r10 = r6.f37779h
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            Mh.h r8 = p522zh.m.e(r8)
            return r8
    }

    public final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> u0(M6.d r5) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L5b
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            int r1 = I6.K.f7242h
            java.lang.String r1 = "library"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "albumInfo"
            kotlin.jvm.internal.l.g(r5, r1)
            E6.a r1 = r4.f37775d
            java.lang.String r2 = "operationManager"
            kotlin.jvm.internal.l.g(r1, r2)
            E5.b r2 = r4.f37776e
            java.lang.String r3 = "idGenerator"
            kotlin.jvm.internal.l.g(r2, r3)
            I6.K r3 = new I6.K
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            r3.<init>(r2, r5, r0, r4)
            java.util.concurrent.ExecutorService r4 = I6.V.f7270e
            Oh.o r5 = Wh.a.f25060a
            Oh.d r5 = new Oh.d
            r5.<init>(r4)
            Mh.o r4 = r3.l(r5)
            G6.i r5 = new G6.i
            r5.<init>(r3, r1)
            Mh.f r0 = new Mh.f
            r0.<init>(r4, r5)
            G6.h r4 = new G6.h
            r4.<init>(r3, r1)
            Mh.d r5 = new Mh.d
            r5.<init>(r0, r4)
            G6.j r4 = new G6.j
            r4.<init>(r3, r1)
            Mh.g r0 = new Mh.g
            r0.<init>(r5, r4)
            return r0
        L5b:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "updateAlbumItemsAvailability error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> v(N6.g r4) {
            r3 = this;
            boolean r0 = r3.r()
            if (r0 == 0) goto L18
            r0 = r4
            N6.h r0 = (N6.h) r0
            N6.h$b r1 = N6.h.b.ALBUMS_FROM_LIBRARY
            r0.f13175o = r1
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f37778g
            E6.a r1 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = F6.g.u(r0, r4, r1, r3, r2)
            return r3
        L18:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryAlbumsFromLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    public final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> v0(com.apple.android.medialibrary.library.MediaLibrary.g r5) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L53
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            I6.Q r1 = new I6.Q
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = "Q"
            r1.<init>(r2, r3, r4)
            android.content.Context r2 = r4.f37774c
            r1.f7258f = r2
            r1.f7259g = r0
            r1.f7260h = r5
            Xh.c r5 = r4.f37787q
            r1.f7261i = r5
            java.util.concurrent.ExecutorService r5 = I6.V.f7270e
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            r0.<init>(r5)
            Mh.o r5 = r1.l(r0)
            G6.i r0 = new G6.i
            E6.a r4 = r4.f37775d
            r0.<init>(r1, r4)
            Mh.f r2 = new Mh.f
            r2.<init>(r5, r0)
            G6.h r5 = new G6.h
            r5.<init>(r1, r4)
            Mh.d r0 = new Mh.d
            r0.<init>(r2, r5)
            G6.j r5 = new G6.j
            r5.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r0, r5)
            return r4
        L53:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "updateLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<p434v6.a> w(java.util.List<M6.d> r5, com.apple.android.medialibrary.library.MediaLibrary.c r6, boolean r7) {
            r4 = this;
            boolean r0 = r4.r()
            if (r0 == 0) goto L58
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            F6.a r1 = new F6.a
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = "a"
            r1.<init>(r2, r3, r4)
            android.content.Context r2 = r4.f37774c
            r1.f3909f = r2
            r1.f3910g = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r5)
            r1.f3911h = r0
            r1.f3912i = r6
            r1.f3913j = r7
            java.util.concurrent.ThreadPoolExecutor r5 = F6.a.f3908k
            Oh.o r6 = Wh.a.f25060a
            Oh.d r6 = new Oh.d
            r6.<init>(r5)
            Mh.o r5 = r1.l(r6)
            G6.i r6 = new G6.i
            E6.a r4 = r4.f37775d
            r6.<init>(r1, r4)
            Mh.f r7 = new Mh.f
            r7.<init>(r5, r6)
            G6.h r5 = new G6.h
            r5.<init>(r1, r4)
            Mh.d r6 = new Mh.d
            r6.<init>(r7, r5)
            G6.j r5 = new G6.j
            r5.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r6, r5)
            return r4
        L58:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "queryArtworkForItems error, state = "
            r6.<init>(r7)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    public final p522zh.m<com.apple.android.medialibrary.results.j> w0(java.util.List<M6.d> r5, com.apple.android.medialibrary.library.MediaLibrary.g r6) {
            r4 = this;
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L51
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f37778g
            I6.T r1 = new I6.T
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = "T"
            r1.<init>(r2, r3, r4)
            android.content.Context r2 = r4.f37774c
            r1.f7266f = r2
            r1.f7267g = r0
            r1.f7268h = r5
            r1.f7269i = r6
            java.util.concurrent.ExecutorService r5 = I6.V.f7270e
            Oh.o r6 = Wh.a.f25060a
            Oh.d r6 = new Oh.d
            r6.<init>(r5)
            Mh.o r5 = r1.l(r6)
            G6.i r6 = new G6.i
            E6.a r4 = r4.f37775d
            r6.<init>(r1, r4)
            Mh.f r0 = new Mh.f
            r0.<init>(r5, r6)
            G6.h r5 = new G6.h
            r5.<init>(r1, r4)
            Mh.d r6 = new Mh.d
            r6.<init>(r0, r5)
            G6.j r5 = new G6.j
            r5.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r6, r5)
            return r4
        L51:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "updateSubscribedPlaylist error, state = "
            r6.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            return r4
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final p522zh.m<com.apple.android.medialibrary.results.l> x(M6.d r4) {
            r3 = this;
            boolean r0 = r3.r()
            if (r0 == 0) goto L2a
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.f r1 = new N6.f
            r1.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r4)
            r1.l(r0)
            N6.h$b r4 = N6.h.b.REACTIONS_FROM_PLAYLIST_ITEM
            r1.f13175o = r4
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r3.f37778g
            E6.a r0 = r3.f37775d
            E5.b r2 = r3.f37776e
            Mh.g r3 = F6.g.u(r4, r1, r0, r3, r2)
            return r3
        L2a:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryPlaylistItemReactions error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
            return r3
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final Xh.b y() {
            r0 = this;
            Xh.b r0 = r0.f37789s
            return r0
    }

    @Override // G6.g
    public final boolean z() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r4.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            r2 = 1
            r3 = 0
            if (r0 == r1) goto Lf
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS
            if (r0 != r1) goto Ld
            goto Lf
        Ld:
            r0 = r3
            goto L10
        Lf:
            r0 = r2
        L10:
            boolean r1 = r4.isReady()
            if (r1 != 0) goto L20
            if (r0 != 0) goto L20
            boolean r4 = r4.f0()
            if (r4 == 0) goto L1f
            goto L20
        L1f:
            return r3
        L20:
            return r2
    }
}
