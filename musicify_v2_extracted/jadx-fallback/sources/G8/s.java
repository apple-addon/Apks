package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements Dh.e, C3.C1004w.a, J4.i4.f, androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f, p326pg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5120b;

    public /* synthetic */ s(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5119a = r2
            r0.f5120b = r1
            r0.<init>()
            return
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public void a() {
            r5 = this;
            int r0 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            java.lang.Object r5 = r5.f5120b
            com.apple.android.music.library2.LibraryRecyclerContentFragment r5 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r5
            boolean r0 = r5.canLoadContent()
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            r2 = 0
            if (r1 == 0) goto L16
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r1.f37779h
            goto L17
        L16:
            r1 = r2
        L17:
            java.util.Objects.toString(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            r4 = 0
            if (r1 == r3) goto L26
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r1 != r3) goto L24
            goto L26
        L24:
            r1 = r4
            goto L27
        L26:
            r1 = 1
        L27:
            if (r0 == 0) goto L2f
            if (r1 == 0) goto L2f
            r5.A1()
            return
        L2f:
            q8.F4 r5 = r5.f44121x
            if (r5 == 0) goto L39
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r5 = r5.f69915a0
            r5.setRefreshing(r4)
            return
        L39:
            java.lang.String r5 = "binding"
            kotlin.jvm.internal.l.m(r5)
            throw r2
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f5120b
            G8.x r4 = (G8.x) r4
            android.database.sqlite.SQLiteDatabase r0 = r4.getWritableDatabase()
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto L6e
            r5.getItemCount()
            r5.toString()
            boolean r0 = r5 instanceof com.apple.android.medialibrary.results.d
            if (r0 == 0) goto L5c
            com.apple.android.medialibrary.results.d r5 = (com.apple.android.medialibrary.results.d) r5
            com.apple.android.music.model.CollectionItemView r0 = r5.f37818f
            boolean r1 = r0 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r1 == 0) goto L4a
            com.apple.android.medialibrary.results.l r1 = r5.f37819g
            int r2 = r1.getItemCount()
            com.apple.android.music.model.PlaylistCollectionItem r0 = (com.apple.android.music.model.PlaylistCollectionItem) r0
            r0.getPersistentId()
            r0.getTitle()
            r0 = 0
        L36:
            if (r0 >= r2) goto L46
            com.apple.android.music.model.CollectionItemView r3 = r1.getItemAtIndex(r0)
            if (r3 == 0) goto L43
            com.apple.android.music.model.BasePlaybackItem r3 = (com.apple.android.music.model.BasePlaybackItem) r3
            r4.w(r3)
        L43:
            int r0 = r0 + 1
            goto L36
        L46:
            r5.release()
            return
        L4a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "removeDownloadablePlaylist ERROR invalid collection EntityType "
            r5.<init>(r1)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.k(r5)
            return
        L5c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "removeDownloadablePlaylist ERROR invalid collection results type "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.k(r5)
            return
        L6e:
            java.lang.String r5 = "removeDownloadablePlaylist ERROR DB is not open"
            r4.k(r5)
            return
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r56) {
            r55 = this;
            r0 = r56
            int r4 = com.google.firebase.crashlytics.CrashlyticsRegistrar.f55550d
            r4 = r55
            java.lang.Object r4 = r4.f5120b
            com.google.firebase.crashlytics.CrashlyticsRegistrar r4 = (com.google.firebase.crashlytics.CrashlyticsRegistrar) r4
            r4.getClass()
            wg.i$a r5 = p462wg.i.f82337d
            r5.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.Class<kg.f> r7 = p229kg.f.class
            java.lang.Object r7 = r0.a(r7)
            r9 = r7
            kg.f r9 = (p229kg.f) r9
            java.lang.Class<Qg.g> r7 = Qg.g.class
            java.lang.Object r7 = r0.a(r7)
            Qg.g r7 = (Qg.g) r7
            java.lang.Class<sg.a> r8 = p385sg.a.class
            Pg.a r8 = r0.h(r8)
            java.lang.Class<mg.a> r10 = p267mg.a.class
            Pg.a r10 = r0.h(r10)
            java.lang.Class<Yg.a> r11 = Yg.a.class
            Pg.a r11 = r0.h(r11)
            pg.u<java.util.concurrent.ExecutorService> r12 = r4.f55551a
            java.lang.Object r12 = r0.e(r12)
            java.util.concurrent.ExecutorService r12 = (java.util.concurrent.ExecutorService) r12
            pg.u<java.util.concurrent.ExecutorService> r13 = r4.f55552b
            java.lang.Object r13 = r0.e(r13)
            java.util.concurrent.ExecutorService r13 = (java.util.concurrent.ExecutorService) r13
            pg.u<java.util.concurrent.ExecutorService> r4 = r4.f55553c
            java.lang.Object r0 = r0.e(r4)
            java.util.concurrent.ExecutorService r0 = (java.util.concurrent.ExecutorService) r0
            r9.a()
            android.content.Context r4 = r9.f62893a
            java.lang.String r14 = r4.getPackageName()
            wg.i r15 = new wg.i
            r15.<init>(r12, r13)
            r18 = r15
            Bg.g r15 = new Bg.g
            r15.<init>(r4)
            vg.E r12 = new vg.E
            r12.<init>(r9)
            vg.K r13 = new vg.K
            r13.<init>(r4, r14, r7, r12)
            sg.c r7 = new sg.c
            r7.<init>(r8)
            rg.a r8 = new rg.a
            r8.<init>(r10)
            vg.l r10 = new vg.l
            r10.<init>(r12, r15)
            ah.a r14 = p019ah.a.f29075a
            ah.c$a r14 = ah.c.a.CRASHLYTICS
            ah.a r16 = p019ah.a.f29075a
            r29 = 1
            ah.a$a r3 = p019ah.a.a(r14)
            vg.l r1 = r3.f29078b
            r2 = 0
            if (r1 == 0) goto L94
            java.util.Objects.toString(r14)
            goto L9e
        L94:
            r3.f29078b = r10
            java.util.Objects.toString(r14)
            Zj.c r1 = r3.f29077a
            r1.b(r2)
        L9e:
            sg.h r1 = new sg.h
            r1.<init>(r11)
            vg.z r3 = new vg.z
            r24 = r13
            G8.p r13 = new G8.p
            r11 = 9
            r13.<init>(r8, r11)
            J4.P0 r14 = new J4.P0
            r11 = 5
            r14.<init>(r8, r11)
            r17 = r1
            r8 = r3
            r11 = r7
            r16 = r10
            r10 = r24
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r24 = r10
            r1 = r18
            wg.i r3 = r8.f77879p
            r9.a()
            kg.g r7 = r9.f62895c
            java.lang.String r7 = r7.f62907b
            java.lang.String r9 = "com.google.firebase.crashlytics.mapping_file_id"
            java.lang.String r10 = "string"
            int r9 = p443vg.C6353h.e(r4, r9, r10)
            if (r9 != 0) goto Ldc
            java.lang.String r9 = "com.crashlytics.android.build_id"
            int r9 = p443vg.C6353h.e(r4, r9, r10)
        Ldc:
            if (r9 == 0) goto Le9
            android.content.res.Resources r10 = r4.getResources()
            java.lang.String r9 = r10.getString(r9)
            r32 = r9
            goto Leb
        Le9:
            r32 = r2
        Leb:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.String r10 = "com.google.firebase.crashlytics.build_ids_lib"
            java.lang.String r11 = "array"
            int r10 = p443vg.C6353h.e(r4, r10, r11)
            java.lang.String r13 = "com.google.firebase.crashlytics.build_ids_arch"
            int r13 = p443vg.C6353h.e(r4, r13, r11)
            java.lang.String r14 = "com.google.firebase.crashlytics.build_ids_build_id"
            int r11 = p443vg.C6353h.e(r4, r14, r11)
            java.lang.String r14 = "FirebaseCrashlytics"
            r55 = r2
            if (r10 == 0) goto L10e
            if (r13 == 0) goto L10e
            if (r11 != 0) goto L113
        L10e:
            r39 = r5
            r31 = r7
            goto L174
        L113:
            android.content.res.Resources r2 = r4.getResources()
            java.lang.String[] r2 = r2.getStringArray(r10)
            android.content.res.Resources r10 = r4.getResources()
            java.lang.String[] r10 = r10.getStringArray(r13)
            android.content.res.Resources r13 = r4.getResources()
            java.lang.String[] r11 = r13.getStringArray(r11)
            int r13 = r2.length
            r39 = r5
            int r5 = r11.length
            if (r13 != r5) goto L135
            int r5 = r10.length
            int r6 = r11.length
            if (r5 == r6) goto L138
        L135:
            r31 = r7
            goto L157
        L138:
            r5 = 0
        L139:
            int r6 = r11.length
            if (r5 >= r6) goto L153
            vg.e r6 = new vg.e
            r13 = r2[r5]
            r16 = r5
            r5 = r10[r16]
            r31 = r7
            r7 = r11[r16]
            r6.<init>(r13, r5, r7)
            r9.add(r6)
            int r5 = r16 + 1
            r7 = r31
            goto L139
        L153:
            r31 = r7
        L155:
            r2 = 3
            goto L18d
        L157:
            int r2 = r2.length
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r5 = r10.length
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r6 = r11.length
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r5, r6}
            java.lang.String r5 = "Lengths did not match: %d %d %d"
            java.lang.String.format(r5, r2)
            r2 = 3
            android.util.Log.isLoggable(r14, r2)
            goto L155
        L174:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r5, r6}
            java.lang.String r5 = "Could not find resources: %d %d %d"
            java.lang.String.format(r5, r2)
            r2 = 3
            android.util.Log.isLoggable(r14, r2)
        L18d:
            android.util.Log.isLoggable(r14, r2)
            java.util.Iterator r5 = r9.iterator()
        L194:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L1a7
            java.lang.Object r6 = r5.next()
            vg.e r6 = (p443vg.C6350e) r6
            java.lang.String r6 = r6.f77808a
            android.util.Log.isLoggable(r14, r2)
            r2 = 3
            goto L194
        L1a7:
            sg.d r2 = new sg.d
            r2.<init>(r4)
            java.lang.String r5 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4fc
            java.lang.String r34 = r24.d()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4fc
            android.content.pm.PackageManager r6 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4fc
            r7 = 0
            android.content.pm.PackageInfo r6 = r6.getPackageInfo(r5, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4fc
            long r10 = r6.getLongVersionCode()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4fc
            java.lang.String r36 = java.lang.Long.toString(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4fc
            java.lang.String r6 = r6.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4fc
            if (r6 != 0) goto L1cb
            java.lang.String r6 = "0.0"
        L1cb:
            r37 = r6
            vg.a r44 = new vg.a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4fc
            r38 = r2
            r35 = r5
            r33 = r9
            r30 = r44
            r30.<init>(r31, r32, r33, r34, r35, r36, r37, r38)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4fc
            r7 = r30
            r2 = r31
            r5 = r36
            r6 = r37
            r9 = 2
            android.util.Log.isLoggable(r14, r9)
            Mf.e r10 = new Mf.e
            r11 = r29
            r10.<init>(r11)
            java.lang.String r11 = r24.d()
            g1.c r13 = new g1.c
            r9 = 10
            r13.<init>(r9)
            Dg.i r9 = new Dg.i
            r9.<init>(r13)
            r18 = r9
            Dg.a r9 = new Dg.a
            r9.<init>(r15)
            java.util.Locale r15 = java.util.Locale.US
            java.lang.String r15 = "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/"
            r16 = r9
            java.lang.String r9 = "/settings"
            java.lang.String r9 = F9.j.c(r15, r2, r9)
            Dg.c r15 = new Dg.c
            r15.<init>(r9, r10)
            java.lang.String r9 = android.os.Build.MANUFACTURER
            java.lang.String r10 = p443vg.K.f77774h
            r17 = r11
            java.lang.String r11 = ""
            java.lang.String r9 = r9.replaceAll(r10, r11)
            java.lang.String r11 = android.os.Build.MODEL
            r31 = r12
            java.lang.String r12 = ""
            java.lang.String r11 = r11.replaceAll(r10, r12)
            java.lang.String r12 = "/"
            java.lang.String r21 = J3.C1334e.a(r9, r12, r11)
            java.lang.String r9 = android.os.Build.VERSION.INCREMENTAL
            java.lang.String r11 = ""
            java.lang.String r22 = r9.replaceAll(r10, r11)
            java.lang.String r9 = android.os.Build.VERSION.RELEASE
            java.lang.String r11 = ""
            java.lang.String r23 = r9.replaceAll(r10, r11)
            java.lang.String r9 = "com.google.firebase.crashlytics.mapping_file_id"
            java.lang.String r10 = "string"
            int r9 = p443vg.C6353h.e(r4, r9, r10)
            if (r9 != 0) goto L251
            java.lang.String r9 = "com.crashlytics.android.build_id"
            int r9 = p443vg.C6353h.e(r4, r9, r10)
        L251:
            if (r9 == 0) goto L25c
            android.content.res.Resources r10 = r4.getResources()
            java.lang.String r9 = r10.getString(r9)
            goto L25e
        L25c:
            r9 = r55
        L25e:
            java.lang.String[] r9 = new java.lang.String[]{r9, r2, r6, r5}
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r11 = 0
        L268:
            java.lang.String r12 = ""
            r20 = r2
            r2 = 4
            if (r11 >= r2) goto L28d
            r2 = r9[r11]
            r32 = r4
            if (r2 == 0) goto L284
            java.lang.String r4 = "-"
            java.lang.String r2 = r2.replace(r4, r12)
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r2 = r2.toLowerCase(r4)
            r10.add(r2)
        L284:
            r29 = 1
            int r11 = r11 + 1
            r2 = r20
            r4 = r32
            goto L268
        L28d:
            r32 = r4
            java.util.Collections.sort(r10)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.util.Iterator r4 = r10.iterator()
        L29b:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L2ab
            java.lang.Object r9 = r4.next()
            java.lang.String r9 = (java.lang.String) r9
            r2.append(r9)
            goto L29b
        L2ab:
            java.lang.String r2 = r2.toString()
            int r4 = r2.length()
            if (r4 <= 0) goto L2bc
            java.lang.String r2 = p443vg.C6353h.i(r2)
            r25 = r2
            goto L2be
        L2bc:
            r25 = r55
        L2be:
            if (r17 == 0) goto L2c3
            vg.F r2 = p443vg.F.APP_STORE
            goto L2c5
        L2c3:
            vg.F r2 = p443vg.F.DEVELOPER
        L2c5:
            int r28 = r2.getId()
            Dg.k r19 = new Dg.k
            r27 = r5
            r26 = r6
            r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28)
            Dg.h r48 = new Dg.h
            r2 = r19
            r19 = r16
            r16 = r2
            r17 = r13
            r2 = r14
            r20 = r15
            r21 = r31
            r15 = r32
            r14 = r48
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)
            Dg.e r4 = Dg.e.USE_CACHE
            android.content.Context r5 = r14.f2880a
            java.lang.String r6 = "com.google.firebase.crashlytics"
            r9 = 0
            android.content.SharedPreferences r5 = r5.getSharedPreferences(r6, r9)
            java.lang.String r6 = "existing_instance_identifier"
            java.lang.String r5 = r5.getString(r6, r12)
            Dg.k r6 = r14.f2881b
            java.lang.String r6 = r6.f2895f
            boolean r5 = r5.equals(r6)
            java.util.concurrent.atomic.AtomicReference<Ve.l<Dg.d>> r6 = r14.f2888i
            java.util.concurrent.atomic.AtomicReference<Dg.d> r9 = r14.f2887h
            if (r5 == 0) goto L31e
            Dg.d r4 = r14.a(r4)
            if (r4 == 0) goto L31e
            r9.set(r4)
            java.lang.Object r1 = r6.get()
            Ve.l r1 = (Ve.l) r1
            r1.d(r4)
            Ve.F r1 = Ve.n.e(r55)
            goto L34f
        L31e:
            Dg.e r4 = Dg.e.IGNORE_CACHE_EXPIRATION
            Dg.d r4 = r14.a(r4)
            if (r4 == 0) goto L332
            r9.set(r4)
            java.lang.Object r5 = r6.get()
            Ve.l r5 = (Ve.l) r5
            r5.d(r4)
        L332:
            vg.E r4 = r14.f2886g
            Ve.l<java.lang.Void> r5 = r4.f77763g
            Ve.F r5 = r5.f24187a
            java.lang.Object r6 = r4.f77759c
            monitor-enter(r6)
            Ve.l<java.lang.Void> r4 = r4.f77760d     // Catch: java.lang.Throwable -> L4f9
            Ve.F r4 = r4.f24187a     // Catch: java.lang.Throwable -> L4f9
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4f9
            Ve.F r4 = p462wg.a.a(r5, r4)
            Dg.g r5 = new Dg.g
            r5.<init>(r14, r1)
            wg.b r1 = r1.f82338a
            Ve.k r1 = r4.q(r1, r5)
        L34f:
            B3.b r4 = new B3.b
            r4.<init>()
            r1.e(r0, r4)
            Bg.g r0 = r8.f77874j
            android.content.Context r1 = r8.f77865a
            if (r1 == 0) goto L383
            android.content.res.Resources r4 = r1.getResources()
            if (r4 == 0) goto L383
            java.lang.String r5 = "bool"
            java.lang.String r6 = "com.crashlytics.RequireBuildId"
            int r5 = p443vg.C6353h.e(r1, r6, r5)
            if (r5 <= 0) goto L372
            boolean r4 = r4.getBoolean(r5)
            goto L384
        L372:
            java.lang.String r4 = "string"
            int r4 = p443vg.C6353h.e(r1, r6, r4)
            if (r4 <= 0) goto L383
            java.lang.String r4 = r1.getString(r4)
            boolean r4 = java.lang.Boolean.parseBoolean(r4)
            goto L384
        L383:
            r4 = 1
        L384:
            if (r4 != 0) goto L38b
            r4 = 2
            android.util.Log.isLoggable(r2, r4)
            goto L393
        L38b:
            java.lang.String r4 = r7.f77795b
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L4f1
        L393:
            vg.g r4 = new vg.g
            r4.<init>()
            java.lang.String r4 = r4.f77816a
            vg.A r5 = new vg.A     // Catch: java.lang.Exception -> L4d9
            java.lang.String r6 = "crash_marker"
            r5.<init>(r6, r0)     // Catch: java.lang.Exception -> L4d9
            r8.f77870f = r5     // Catch: java.lang.Exception -> L4d9
            vg.A r5 = new vg.A     // Catch: java.lang.Exception -> L4d9
            java.lang.String r6 = "initialization_marker"
            r5.<init>(r6, r0)     // Catch: java.lang.Exception -> L4d9
            r8.f77869e = r5     // Catch: java.lang.Exception -> L4d9
            xg.o r5 = new xg.o     // Catch: java.lang.Exception -> L4d9
            r5.<init>(r4, r0, r3)     // Catch: java.lang.Exception -> L4d9
            xg.f r6 = new xg.f     // Catch: java.lang.Exception -> L4d9
            r6.<init>(r0)     // Catch: java.lang.Exception -> L4d9
            Eg.a r0 = new Eg.a     // Catch: java.lang.Exception -> L4d9
            Eg.b r9 = new Eg.b     // Catch: java.lang.Exception -> L4d9
            r10 = 0
            r9.<init>(r10)     // Catch: java.lang.Exception -> L4d9
            r11 = 1
            Eg.c[] r12 = new Eg.c[r11]     // Catch: java.lang.Exception -> L4d9
            r12[r10] = r9     // Catch: java.lang.Exception -> L4d9
            r0.<init>(r12)     // Catch: java.lang.Exception -> L4d9
            sg.h r9 = r8.f77878o     // Catch: java.lang.Exception -> L4d9
            r9.getClass()     // Catch: java.lang.Exception -> L4d9
            Re.M r10 = new Re.M     // Catch: java.lang.Exception -> L4d9
            r11 = 8
            r10.<init>(r11)     // Catch: java.lang.Exception -> L4d9
            J3.s r10 = new J3.s     // Catch: java.lang.Exception -> L4d9
            r10.<init>()     // Catch: java.lang.Exception -> L4d9
            Pg.a<Yg.a> r9 = r9.f75699a     // Catch: java.lang.Exception -> L4d9
            pg.t r9 = (p326pg.t) r9     // Catch: java.lang.Exception -> L4d9
            r9.a(r10)     // Catch: java.lang.Exception -> L4d9
            android.content.Context r9 = r8.f77865a     // Catch: java.lang.Exception -> L4d9
            vg.K r10 = r8.f77873i     // Catch: java.lang.Exception -> L4d9
            Bg.g r11 = r8.f77874j     // Catch: java.lang.Exception -> L4d9
            Re.C3 r12 = r8.f77867c     // Catch: java.lang.Exception -> L4d9
            vg.l r13 = r8.f77876m     // Catch: java.lang.Exception -> L4d9
            wg.i r15 = r8.f77879p     // Catch: java.lang.Exception -> L4d9
            r47 = r0
            r46 = r5
            r45 = r6
            r44 = r7
            r41 = r9
            r42 = r10
            r43 = r11
            r49 = r12
            r50 = r13
            r48 = r14
            r51 = r15
            vg.S r50 = p443vg.S.c(r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51)     // Catch: java.lang.Exception -> L4d9
            r14 = r48
            vg.u r41 = new vg.u     // Catch: java.lang.Exception -> L4d9
            android.content.Context r0 = r8.f77865a     // Catch: java.lang.Exception -> L4d9
            vg.K r5 = r8.f77873i     // Catch: java.lang.Exception -> L4d9
            vg.E r6 = r8.f77866b     // Catch: java.lang.Exception -> L4d9
            Bg.g r7 = r8.f77874j     // Catch: java.lang.Exception -> L4d9
            vg.A r9 = r8.f77870f     // Catch: java.lang.Exception -> L4d9
            sg.c r10 = r8.f77877n     // Catch: java.lang.Exception -> L4d9
            J4.P0 r11 = r8.l     // Catch: java.lang.Exception -> L4d9
            vg.l r12 = r8.f77876m     // Catch: java.lang.Exception -> L4d9
            wg.i r13 = r8.f77879p     // Catch: java.lang.Exception -> L4d9
            r42 = r0
            r43 = r5
            r51 = r10
            r52 = r11
            r53 = r12
            r54 = r13
            r47 = r44
            r49 = r45
            r48 = r46
            r44 = r6
            r45 = r7
            r46 = r9
            r41.<init>(r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54)     // Catch: java.lang.Exception -> L4d9
            r0 = r41
            r8.f77872h = r0     // Catch: java.lang.Exception -> L4d9
            vg.A r0 = r8.f77869e     // Catch: java.lang.Exception -> L4d9
            java.lang.String r5 = r0.f77743a     // Catch: java.lang.Exception -> L4d9
            Bg.g r0 = r0.f77744b     // Catch: java.lang.Exception -> L4d9
            r0.getClass()     // Catch: java.lang.Exception -> L4d9
            java.io.File r6 = new java.io.File     // Catch: java.lang.Exception -> L4d9
            java.io.File r0 = r0.f1436c     // Catch: java.lang.Exception -> L4d9
            r6.<init>(r0, r5)     // Catch: java.lang.Exception -> L4d9
            boolean r0 = r6.exists()     // Catch: java.lang.Exception -> L4d9
            wg.b r5 = r3.f82338a     // Catch: java.lang.Exception -> L4d9
            java.util.concurrent.ExecutorService r5 = r5.f82331a     // Catch: java.lang.Exception -> L4d9
            N8.i r6 = new N8.i     // Catch: java.lang.Exception -> L4d9
            r11 = 1
            r6.<init>(r8, r11)     // Catch: java.lang.Exception -> L4d9
            java.util.concurrent.Future r5 = r5.submit(r6)     // Catch: java.lang.Exception -> L4d9
            r6 = 3
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Exception -> L46e
            java.lang.Object r5 = r5.get(r6, r9)     // Catch: java.lang.Exception -> L46e
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Exception -> L46e
            java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L4d9
            boolean r5 = r9.equals(r5)     // Catch: java.lang.Exception -> L4d9
            r8.f77871g = r5     // Catch: java.lang.Exception -> L4d9
            goto L471
        L46e:
            r9 = 0
            r8.f77871g = r9     // Catch: java.lang.Exception -> L4d9
        L471:
            vg.u r5 = r8.f77872h     // Catch: java.lang.Exception -> L4d9
            java.lang.Thread$UncaughtExceptionHandler r9 = java.lang.Thread.getDefaultUncaughtExceptionHandler()     // Catch: java.lang.Exception -> L4d9
            wg.i r10 = r5.f77842e     // Catch: java.lang.Exception -> L4d9
            wg.b r10 = r10.f82338a     // Catch: java.lang.Exception -> L4d9
            J4.P1 r11 = new J4.P1     // Catch: java.lang.Exception -> L4d9
            r12 = 5
            r11.<init>(r5, r12, r4)     // Catch: java.lang.Exception -> L4d9
            r10.a(r11)     // Catch: java.lang.Exception -> L4d9
            vg.n r4 = new vg.n     // Catch: java.lang.Exception -> L4d9
            r4.<init>(r5)     // Catch: java.lang.Exception -> L4d9
            vg.D r10 = new vg.D     // Catch: java.lang.Exception -> L4d9
            sg.c r11 = r5.f77847j     // Catch: java.lang.Exception -> L4d9
            r10.<init>(r4, r14, r9, r11)     // Catch: java.lang.Exception -> L4d9
            r5.f77850n = r10     // Catch: java.lang.Exception -> L4d9
            java.lang.Thread.setDefaultUncaughtExceptionHandler(r10)     // Catch: java.lang.Exception -> L4d9
            wg.b r3 = r3.f82338a
            if (r0 == 0) goto L4b7
            java.lang.String r0 = "android.permission.ACCESS_NETWORK_STATE"
            int r0 = r1.checkCallingOrSelfPermission(r0)     // Catch: java.lang.Exception -> L4d9
            if (r0 != 0) goto L4b5
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r1.getSystemService(r0)     // Catch: java.lang.Exception -> L4d9
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Exception -> L4d9
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: java.lang.Exception -> L4d9
            if (r0 == 0) goto L4b7
            boolean r0 = r0.isConnectedOrConnecting()     // Catch: java.lang.Exception -> L4d9
            if (r0 == 0) goto L4b7
        L4b5:
            r0 = 3
            goto L4b9
        L4b7:
            r0 = 3
            goto L4dc
        L4b9:
            android.util.Log.isLoggable(r2, r0)     // Catch: java.lang.Exception -> L4d9
            java.util.concurrent.ExecutorService r1 = r3.f82331a     // Catch: java.lang.Exception -> L4d9
            Cg.d r3 = new Cg.d     // Catch: java.lang.Exception -> L4d9
            r11 = 5
            r3.<init>(r8, r11, r14)     // Catch: java.lang.Exception -> L4d9
            java.util.concurrent.Future r1 = r1.submit(r3)     // Catch: java.lang.Exception -> L4d9
            android.util.Log.isLoggable(r2, r0)     // Catch: java.lang.Exception -> L4d9
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L4d1 java.lang.Exception -> L4d9 java.lang.Throwable -> L4eb
            r1.get(r6, r0)     // Catch: java.lang.InterruptedException -> L4d1 java.lang.Exception -> L4d9 java.lang.Throwable -> L4eb
            goto L4eb
        L4d1:
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Exception -> L4d9
            r0.interrupt()     // Catch: java.lang.Exception -> L4d9
            goto L4eb
        L4d9:
            r0 = r55
            goto L4e9
        L4dc:
            android.util.Log.isLoggable(r2, r0)
            com.apple.android.music.radio2.s r0 = new com.apple.android.music.radio2.s
            r11 = 1
            r0.<init>(r8, r11, r14)
            r3.a(r0)
            goto L4eb
        L4e9:
            r8.f77872h = r0
        L4eb:
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = new com.google.firebase.crashlytics.FirebaseCrashlytics
            r0.<init>(r8)
            goto L4ff
        L4f1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin"
            r0.<init>(r1)
            throw r0
        L4f9:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4f9
            throw r0
        L4fc:
            r0 = r55
            r2 = r14
        L4ff:
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r39
            r5 = 16
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L50f
            r1 = 3
            android.util.Log.isLoggable(r2, r1)
        L50f:
            return r0
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r1, J4.C1452q2.e r2, int r3) {
            r0 = this;
            java.lang.Object r0 = r0.f5120b
            Uf.l0 r0 = (Uf.l0) r0
            Zf.q r0 = r1.r(r2, r0)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f5119a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 1: goto L11;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f5120b
            J4.m4 r1 = (J4.m4) r1
            boolean r1 = r1.f8819y
            r2.onIsLoadingChanged(r1)
            return
        L11:
            java.lang.Object r1 = r1.f5120b
            I3.s0 r1 = (I3.s0) r1
            boolean r0 = r1.l
            int r1 = r1.f7144e
            r2.onPlayerStateChanged(r0, r1)
            return
    }
}
