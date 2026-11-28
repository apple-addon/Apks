package I6;

/* JADX INFO: renamed from: I6.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1324u extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.content.Context f7345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.apple.android.music.download.b f7347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent f7349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Xh.c f7350k;
    public final Xh.c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.apple.android.medialibrary.library.a.b f7351m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback f7352n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback f7353o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.callbacks.InitializeLibraryErrorCallback f7354p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f7355q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.apple.android.medialibrary.library.a f7356r;

    public C1324u(android.content.Context r2, com.apple.android.music.download.b r3, boolean r4, Xh.c r5, Xh.c r6, com.apple.android.medialibrary.library.a.b r7, com.apple.android.medialibrary.library.a r8, int r9, com.apple.android.medialibrary.library.a r10, boolean r11) {
            r1 = this;
            java.lang.String r0 = "u"
            r1.<init>(r9, r0, r8)
            r1.f7345f = r2
            r1.f7347h = r3
            r1.f7348i = r4
            r1.f7350k = r5
            r1.l = r6
            r1.f7351m = r7
            r1.f7355q = r11
            r1.f7356r = r10
            return
    }

    @Override // I6.V
    public final boolean t() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r24) {
            r23 = this;
            r1 = r23
            r2 = r24
            r3 = 1
            G6.g r0 = r1.f7271c
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = r0.state()
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE
            if (r5 == r6) goto L39
            boolean r0 = r0.E()
            if (r0 != 0) goto L39
            java.util.Objects.toString(r5)
            Ah.b r0 = r1.f7272d
            if (r0 == 0) goto L338
            boolean r0 = r0.e()
            if (r0 != 0) goto L338
            A6.b r0 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "ERROR Not Ready to Initialize because it is in state: "
            r1.<init>(r3)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r2.onError(r0)
            return
        L39:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            r6 = 0
            if (r5 != r0) goto L54
            com.apple.android.medialibrary.results.h r0 = new com.apple.android.medialibrary.results.h
            com.apple.android.medialibrary.results.h$a r7 = com.apple.android.medialibrary.results.h.a.NoReason
            r0.<init>(r7)
            com.apple.android.medialibrary.library.a$b r7 = r1.f7351m
            monitor-enter(r7)
            com.apple.android.medialibrary.library.a r8 = r7.f37797a     // Catch: java.lang.Throwable -> L51
            r8.f37792v = r0     // Catch: java.lang.Throwable -> L51
            monitor-exit(r7)
            r7.a(r6)
            goto L54
        L51:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L51
            throw r0
        L54:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.VALIDATING
            r1.w(r0)
            com.apple.android.medialibrary.library.a r7 = r1.f7356r
            android.content.Context r8 = r7.f37774c
            u6.a r9 = new u6.a     // Catch: java.lang.Exception -> L101
            android.content.Context r0 = r8.getApplicationContext()     // Catch: java.lang.Exception -> L101
            java.lang.String r10 = "MediaLibrary.sqlitedb"
            r9.<init>(r0, r10, r6, r3)     // Catch: java.lang.Exception -> L101
            r9.f76478a = r0     // Catch: java.lang.Exception -> L101
            java.io.File r10 = new java.io.File     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L103
            java.io.File r0 = r0.getFilesDir()     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L103
            java.lang.String r11 = "MediaLibraryCore"
            r10.<init>(r0, r11)     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L103
            boolean r0 = r10.exists()     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L103
            if (r0 == 0) goto L92
            java.io.File[] r0 = r10.listFiles()     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L103
            if (r0 == 0) goto L92
            java.io.File[] r0 = r10.listFiles()     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L103
            int r0 = r0.length     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L103
            long r10 = (long) r0
            r12 = 0
            int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r0 <= 0) goto L92
            goto L95
        L8e:
            r0 = move-exception
            r0.toString()     // Catch: java.lang.Throwable -> L103
        L92:
            r9.a()     // Catch: java.lang.Throwable -> L103
        L95:
            r9.close()     // Catch: java.lang.Exception -> L101
            com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterPtr r0 = r7.f37771D
            if (r0 == 0) goto Lda
            com.apple.android.music.download.b r0 = r7.f37785o
            if (r0 == 0) goto La5
            java.io.File r0 = r0.d()
            goto La6
        La5:
            r0 = r6
        La6:
            com.apple.android.mediaservices.javanative.content.ContentBundle$ContentBundlePtr r9 = Q6.a.a(r8)
            if (r0 == 0) goto Lb2
            java.lang.String r0 = r0.getAbsolutePath()
        Lb0:
            r11 = r0
            goto Lb5
        Lb2:
            java.lang.String r0 = ""
            goto Lb0
        Lb5:
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSAccountJNIConnectorKotlin r0 = r7.f37768A
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSLookupJNIConnectorKotlin r8 = r7.f37769B
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin$RequestContextKotlinPtr r10 = r7.f37772a
            boolean r12 = r7.f37784n
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.CloudServiceNotificationCallback r13 = r7.f37777f
            com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterPtr r14 = r7.f37771D
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback r15 = r7.w
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback r3 = r7.f37793x
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSNetworkJNIConnectorKotlin r4 = r7.f37794y
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSBagJNIConnectorKotlin r6 = r7.f37795z
            r19 = r0
            r16 = r3
            r17 = r4
            r18 = r6
            r20 = r8
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryNative.createLibrary(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r7.f37778g = r0
            goto Lf6
        Lda:
            com.apple.android.mediaservices.javanative.content.ContentBundle$ContentBundlePtr r8 = Q6.a.a(r8)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSAccountJNIConnectorKotlin r15 = r7.f37768A
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSLookupJNIConnectorKotlin r0 = r7.f37769B
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin$RequestContextKotlinPtr r9 = r7.f37772a
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.CloudServiceNotificationCallback r10 = r7.f37777f
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback r11 = r7.w
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback r12 = r7.f37793x
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSNetworkJNIConnectorKotlin r13 = r7.f37794y
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSBagJNIConnectorKotlin r14 = r7.f37795z
            r16 = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryNative.createLibrary(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r7.f37778g = r0
        Lf6:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r7.f37778g
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r7.f37778g
            if (r0 == 0) goto L111
            r0 = 1
            goto L112
        L101:
            r0 = move-exception
            goto L10e
        L103:
            r0 = move-exception
            r3 = r0
            r9.close()     // Catch: java.lang.Throwable -> L109
            goto L10d
        L109:
            r0 = move-exception
            r3.addSuppressed(r0)     // Catch: java.lang.Exception -> L101
        L10d:
            throw r3     // Catch: java.lang.Exception -> L101
        L10e:
            r0.getMessage()
        L111:
            r0 = 0
        L112:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r7.f37778g
            r1.f7346g = r3
            if (r0 != 0) goto L152
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            com.apple.android.medialibrary.results.SVMediaError r3 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r4 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidResources
            r3.<init>(r4)
            com.apple.android.medialibrary.results.h r4 = new com.apple.android.medialibrary.results.h
            com.apple.android.medialibrary.results.h$a r6 = com.apple.android.medialibrary.results.h.a.ResourcesFailed
            r4.<init>(r6)
            r6 = 51
            r0.<init>(r6, r3, r4)
            r1.v(r0)
            Ah.b r0 = r1.f7272d
            if (r0 == 0) goto L338
            boolean r0 = r0.e()
            if (r0 != 0) goto L338
            A6.b r0 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "ERROR Library resources - Validation Error: "
            r1.<init>(r3)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r2.onError(r0)
            goto L338
        L152:
            android.content.Context r0 = r1.f7345f
            Q6.c.a.a(r0)
            java.lang.String r3 = "getInstance(...)"
            boolean r4 = r1.f7348i
            java.lang.String r5 = "DeorphaningWorker"
            if (r4 == 0) goto L169
            N5.Z r6 = N5.Z.f(r0)
            kotlin.jvm.internal.l.f(r6, r3)
            r6.c(r5)
        L169:
            androidx.work.impl.utils.h r6 = new androidx.work.impl.utils.h
            M5.s r6 = M5.s.NOT_REQUIRED
            java.util.LinkedHashSet r6 = new java.util.LinkedHashSet
            r6.<init>()
            M5.s r9 = M5.s.UNMETERED
            java.lang.String r7 = "networkType"
            kotlin.jvm.internal.l.g(r9, r7)
            androidx.work.impl.utils.h r8 = new androidx.work.impl.utils.h
            r7 = 0
            r8.<init>(r7)
            java.util.Set r18 = p042bi.v.R0(r6)
            M5.e r7 = new M5.e
            r12 = 0
            r13 = 0
            r10 = 1
            r11 = 1
            r14 = -1
            r16 = r14
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r16, r18)
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.DAYS
            M5.B$a r8 = new M5.B$a
            java.lang.Class<com.apple.android.medialibrary.operations.work.DeorphaningWorker> r10 = com.apple.android.medialibrary.operations.work.DeorphaningWorker.class
            r11 = 1
            r8.<init>(r10, r11, r6)
            U5.z r10 = r8.f12244b
            r10.f22178j = r7
            java.util.Set<java.lang.String> r7 = r8.f12245c
            r7.add(r5)
            M5.E r7 = r8.a()
            M5.B r7 = (M5.B) r7
            N5.Z r8 = N5.Z.f(r0)
            kotlin.jvm.internal.l.f(r8, r3)
            M5.i r10 = M5.EnumC1649i.KEEP
            r8.d(r5, r10, r7)
            if (r4 != 0) goto L1bc
        L1b8:
            r22 = r4
            r4 = r11
            goto L21d
        L1bc:
            java.lang.String r5 = "refresh_metadata_prefs"
            r7 = 0
            android.content.SharedPreferences r5 = r0.getSharedPreferences(r5, r7)
            java.lang.String r8 = "getSharedPreferences(...)"
            kotlin.jvm.internal.l.f(r5, r8)
            java.lang.String r8 = "lastExecutedForRevision"
            int r5 = r5.getInt(r8, r7)
            r7 = 2
            if (r5 == r7) goto L1b8
            androidx.work.impl.utils.h r5 = new androidx.work.impl.utils.h
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            androidx.work.impl.utils.h r8 = new androidx.work.impl.utils.h
            r7 = 0
            r8.<init>(r7)
            java.util.Set r18 = p042bi.v.R0(r5)
            M5.e r7 = new M5.e
            r10 = r11
            r12 = 0
            r13 = 0
            r14 = r10
            r10 = 1
            r11 = 1
            r16 = r14
            r14 = -1
            r19 = r16
            r16 = r14
            r22 = r4
            r4 = r19
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r16, r18)
            M5.u$a r8 = new M5.u$a
            java.lang.Class<com.apple.android.medialibrary.operations.work.RefreshMetadataWorker> r10 = com.apple.android.medialibrary.operations.work.RefreshMetadataWorker.class
            r8.<init>(r10)
            U5.z r10 = r8.f12244b
            r10.f22178j = r7
            java.lang.String r7 = "RefreshMetadataWorker"
            java.util.Set<java.lang.String> r10 = r8.f12245c
            r10.add(r7)
            M5.E r8 = r8.a()
            M5.u r8 = (M5.u) r8
            N5.Z r10 = N5.Z.f(r0)
            kotlin.jvm.internal.l.f(r10, r3)
            M5.j r11 = M5.j.REPLACE
            r10.a(r7, r11, r8)
        L21d:
            androidx.work.impl.utils.h r7 = new androidx.work.impl.utils.h
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            androidx.work.impl.utils.h r8 = new androidx.work.impl.utils.h
            r10 = 0
            r8.<init>(r10)
            M5.B$a r11 = new M5.B$a
            java.lang.Class<com.apple.android.medialibrary.operations.work.UpdateSubscriptionPlaylistsWorker> r12 = com.apple.android.medialibrary.operations.work.UpdateSubscriptionPlaylistsWorker.class
            r11.<init>(r12, r4, r6)
            java.util.Set r18 = p042bi.v.R0(r7)
            M5.e r7 = new M5.e
            r12 = 0
            r13 = 0
            r21 = r10
            r10 = 0
            r4 = r11
            r11 = 1
            r14 = -1
            r16 = r14
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r16, r18)
            U5.z r5 = r4.f12244b
            r5.f22178j = r7
            java.lang.String r5 = "UpdateSubsPlaylistsWrk"
            java.util.Set<java.lang.String> r6 = r4.f12245c
            r6.add(r5)
            M5.E r4 = r4.a()
            M5.B r4 = (M5.B) r4
            N5.Z r6 = N5.Z.f(r0)
            kotlin.jvm.internal.l.f(r6, r3)
            M5.i r3 = M5.EnumC1649i.REPLACE
            r6.d(r5, r3, r4)
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r3 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback
            H6.b r4 = new H6.b
            r7 = 1
            r4.<init>(r1, r7, r2)
            r3.<init>(r4)
            r1.f7352n = r3
            G8.t r4 = new G8.t
            r5 = 3
            r4.<init>(r1, r5)
            r3.setInitialLibraryRevisionStepsStatus(r4)
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback r3 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback
            I6.t r4 = new I6.t
            r5 = 0
            r4.<init>(r1, r5)
            r3.<init>(r4)
            r1.f7353o = r3
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.InitializeLibraryErrorCallback r3 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.InitializeLibraryErrorCallback
            r3.<init>()
            r1.f7354p = r3
            java.lang.String r9 = ""
            com.apple.android.music.download.b r3 = r1.f7347h     // Catch: java.lang.Exception -> L316
            if (r3 == 0) goto L297
            java.io.File r6 = r3.d()     // Catch: java.lang.Exception -> L316
            goto L299
        L297:
            r6 = r21
        L299:
            if (r6 == 0) goto L29e
            r6.getAbsolutePath()     // Catch: java.lang.Exception -> L316
        L29e:
            L6.a r3 = L6.a.d(r0)     // Catch: java.lang.Exception -> L316
            B6.h r3 = r3.a()     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVInitialLibraryRevisionStepsStatusNative r13 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVInitialLibraryRevisionStepsStatusNative     // Catch: java.lang.Exception -> L316
            r13.<init>(r3)     // Catch: java.lang.Exception -> L316
            android.app.ActivityManager$RunningAppProcessInfo r3 = new android.app.ActivityManager$RunningAppProcessInfo     // Catch: java.lang.Exception -> L316
            r3.<init>()     // Catch: java.lang.Exception -> L316
            android.app.ActivityManager.getMyMemoryState(r3)     // Catch: java.lang.Exception -> L316
            int r3 = r3.importance     // Catch: java.lang.Exception -> L316
            r4 = 100
            if (r3 == r4) goto L2c0
            r4 = 200(0xc8, float:2.8E-43)
            if (r3 != r4) goto L2be
            goto L2c0
        L2be:
            r3 = r5
            goto L2c1
        L2c0:
            r3 = r7
        L2c1:
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L316
            r6 = 35
            if (r4 < r6) goto L2c9
            r4 = r7
            goto L2ca
        L2c9:
            r4 = r5
        L2ca:
            if (r3 != 0) goto L2d0
            if (r4 == 0) goto L2d0
            r15 = r7
            goto L2d1
        L2d0:
            r15 = r5
        L2d1:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r1.f7346g     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r8 = r3.get()     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r10 = r1.f7352n     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback r11 = r1.f7353o     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.InitializeLibraryErrorCallback r12 = r1.f7354p     // Catch: java.lang.Exception -> L316
            boolean r14 = r1.f7355q     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r3 = r8.initialize(r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.results.SVMediaError r4 = new com.apple.android.medialibrary.results.SVMediaError     // Catch: java.lang.Exception -> L316
            r4.<init>(r3)     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r4.code()     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.results.SVMediaError$a r4 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Exception -> L316
            if (r3 != r4) goto L2f5
            G6.f r3 = G6.f.INSTANCE     // Catch: java.lang.Exception -> L316
            r3.a(r0)     // Catch: java.lang.Exception -> L316
        L2f5:
            if (r22 == 0) goto L30b
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r1.f7349j     // Catch: java.lang.Exception -> L316
            r1.v(r0)     // Catch: java.lang.Exception -> L316
            Ah.b r0 = r1.f7272d     // Catch: java.lang.Exception -> L316
            boolean r0 = r0.e()     // Catch: java.lang.Exception -> L316
            if (r0 != 0) goto L30b
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r1.f7349j     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.results.SVMediaError r0 = r0.f37762b     // Catch: java.lang.Exception -> L316
            r2.onSuccess(r0)     // Catch: java.lang.Exception -> L316
        L30b:
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r0 = r1.f7352n     // Catch: java.lang.Exception -> L316
            r0.deallocate()     // Catch: java.lang.Exception -> L316
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback r0 = r1.f7353o     // Catch: java.lang.Exception -> L316
            r0.deallocate()     // Catch: java.lang.Exception -> L316
            goto L338
        L316:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ERROR Initializing library "
            r1.<init>(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            if (r0 == 0) goto L338
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r1 == 0) goto L338
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r1.log(r0)
        L338:
            return
    }

    public final void v(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r6) {
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            int r0 = r6.f37761a
            com.apple.android.medialibrary.results.SVMediaError r1 = r6.f37762b
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r1.code()
            java.util.Objects.toString(r1)
            r1 = 51
            if (r0 != r1) goto L59
            A6.a r0 = new A6.a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "LIBRARY_VALIDATION_ERROR failedReason: "
            r1.<init>(r2)
            com.apple.android.medialibrary.results.h r2 = r6.f37763c
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r0.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r1 == 0) goto L37
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r1.recordException(r0)
        L37:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            r5.w(r0)
            com.apple.android.medialibrary.library.a$b r1 = r5.f7351m
            com.apple.android.medialibrary.results.h r0 = r6.f37763c
            monitor-enter(r1)
            com.apple.android.medialibrary.library.a r2 = r1.f37797a     // Catch: java.lang.Throwable -> L56
            r2.f37792v = r0     // Catch: java.lang.Throwable -> L56
            monitor-exit(r1)
            com.apple.android.medialibrary.library.a$b r0 = r5.f7351m
            com.apple.android.medialibrary.results.SVMediaError r1 = r6.f37762b
            r0.a(r1)
            com.apple.android.medialibrary.results.h r0 = r6.f37763c
            com.apple.android.medialibrary.results.h$a r0 = r0.f37822a
            java.util.Objects.toString(r0)
            goto L10a
        L56:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            throw r5
        L59:
            r1 = 50
            if (r0 != r1) goto Ldc
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r5.f7346g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            int r0 = r0.libraryRevisionNumber()
            if (r0 >= 0) goto L79
            mb.a r1 = p262mb.a.f()
            android.content.Context r2 = r5.f7345f
            mb.b r1 = (p262mb.b) r1
            boolean r1 = r1.g(r2)
            if (r1 != 0) goto L79
            r1 = 1
            goto L7a
        L79:
            r1 = 0
        L7a:
            if (r0 > 0) goto Ld6
            if (r1 == 0) goto L7f
            goto Ld6
        L7f:
            com.apple.android.medialibrary.results.SVMediaError r0 = r6.f37762b
            com.apple.android.medialibrary.results.h r1 = r6.f37763c
            com.apple.android.medialibrary.library.a$b r2 = r5.f7351m
            r2.a(r0)
            com.apple.android.medialibrary.library.a$b r2 = r5.f7351m
            monitor-enter(r2)
            com.apple.android.medialibrary.library.a r3 = r2.f37797a     // Catch: java.lang.Throwable -> Ld3
            r3.f37792v = r1     // Catch: java.lang.Throwable -> Ld3
            monitor-exit(r2)
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r0.code()
            java.util.Objects.toString(r2)
            com.apple.android.medialibrary.results.h$a r2 = r1.f37822a
            java.util.Objects.toString(r2)
            A6.a r2 = new A6.a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "LIBRARY_UPDATE_ERROR errorCode: "
            r3.<init>(r4)
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r0.code()
            r3.append(r0)
            java.lang.String r0 = " reason: "
            r3.append(r0)
            com.apple.android.medialibrary.results.h$a r0 = r1.f37822a
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            r2.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r0 == 0) goto Lcd
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.recordException(r2)
        Lcd:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            r5.w(r0)
            goto L10a
        Ld3:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld3
            throw r5
        Ld6:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            r5.w(r0)
            goto L10a
        Ldc:
            r1 = 31
            r2 = 30
            if (r0 == r2) goto Le4
            if (r0 != r1) goto L10a
        Le4:
            com.apple.android.medialibrary.library.a$b r3 = r5.f7351m
            monitor-enter(r3)
            com.apple.android.medialibrary.library.a r4 = r3.f37797a     // Catch: java.lang.Throwable -> L10e
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h     // Catch: java.lang.Throwable -> L10e
            monitor-exit(r3)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS
            if (r4 != r3) goto Lf7
            if (r0 != r1) goto Lf7
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r6 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            r6.<init>(r2)
        Lf7:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r5.f7346g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            r0.libraryRevisionNumber()
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            r5.w(r0)
            android.content.Context r0 = r5.f7345f
            Q6.c.a.a(r0)
        L10a:
            r5.x(r6)
            return
        L10e:
            r5 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L10e
            throw r5
    }

    public final void w(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r2) {
            r1 = this;
            r2.name()
            com.apple.android.medialibrary.library.a$b r0 = r1.f7351m
            r0.b(r2)
            Xh.c r1 = r1.f7350k
            r1.c(r2)
            return
    }

    public final void x(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2) {
            r1 = this;
            Xh.c r1 = r1.l
            r1.c(r2)
            boolean r0 = r2.a()
            if (r0 == 0) goto L1a
            r0 = 50
            int r2 = r2.f37761a
            if (r2 != r0) goto L1a
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            r0 = 0
            r2.<init>(r0)
            r1.c(r2)
        L1a:
            return
    }
}
