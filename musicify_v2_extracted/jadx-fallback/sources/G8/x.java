package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends android.database.sqlite.SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xh.b f5128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f5129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.database.Cursor f5130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p379s8.a f5131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashSet f5132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.LinkedHashSet f5133f;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5134a = null;

        static {
                C8.c$a[] r0 = C8.c.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                C8.c$a r1 = C8.c.a.DOWNLOAD_PREPARED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                C8.c$a r1 = C8.c.a.DOWNLOADING_STARTED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                C8.c$a r1 = C8.c.a.DOWNLOAD_PROGRESS     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                C8.c$a r1 = C8.c.a.DOWNLOAD_COMPLETE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                C8.c$a r1 = C8.c.a.ERROR     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                C8.c$a r1 = C8.c.a.DOWNLOAD_PAUSED     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                C8.c$a r1 = C8.c.a.DOWNLOAD_RESUMED     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                G8.x.a.f5134a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final G8.x.b<T> f5135a = null;

        static {
                G8.x$b r0 = new G8.x$b
                r0.<init>()
                G8.x.b.f5135a = r0
                return
        }

        @Override // Dh.e
        public final /* bridge */ /* synthetic */ void accept(java.lang.Object r1) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final G8.x.c<T> f5136a = null;

        static {
                G8.x$c r0 = new G8.x$c
                r0.<init>()
                G8.x.c.f5136a = r0
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T1, T2> implements Dh.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ G8.x f5137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C8.c f5138b;

        public d(G8.x r1, C8.c r2) {
                r0 = this;
                r0.<init>()
                r0.f5137a = r1
                r0.f5138b = r2
                return
        }

        @Override // Dh.b
        public final void a(java.io.Serializable r25, java.lang.Object r26) {
                r24 = this;
                r0 = r24
                r1 = 0
                r2 = r26
                com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
                r3 = r25
                java.lang.Throwable r3 = (java.lang.Throwable) r3
                G8.x r4 = r0.f5137a
                r4.getClass()
                C8.c r0 = r0.f5138b
                H8.b r5 = r0.f1925b
                if (r5 == 0) goto L19
                r5.getFileSize()
            L19:
                int r6 = r4.h()
                Xh.b r7 = r4.f5128a
                if (r6 != 0) goto L30
                C8.h r8 = new C8.h
                C8.h$a r9 = C8.h.a.ON_START_SANITIZER
                r11 = 0
                r12 = 0
                r10 = 0
                r13 = 14
                r8.<init>(r9, r10, r11, r12, r13)
                r7.c(r8)
            L30:
                H8.b r13 = r0.f1925b
                if (r13 == 0) goto L56
                C8.h r9 = new C8.h
                C8.h$a r10 = C8.h.a.ON_DOWNLOAD_AUDIO_ANALYSIS
                r11 = 0
                r12 = 0
                r14 = 6
                r9.<init>(r10, r11, r12, r13, r14)
                r7.c(r9)
                boolean r6 = r5.hasLyrics()
                if (r6 == 0) goto L56
                C8.h r8 = new C8.h
                C8.h$a r9 = C8.h.a.ON_DOWNLOAD_LYRICS
                r11 = 0
                H8.b r12 = r0.f1925b
                r10 = 0
                r13 = 6
                r8.<init>(r9, r10, r11, r12, r13)
                r7.c(r8)
            L56:
                android.database.sqlite.SQLiteDatabase r0 = r4.getReadableDatabase()
                r4.v(r0, r1)
                int r0 = r4.h()
                if (r0 <= 0) goto L67
                r4.r()
                goto L76
            L67:
                C8.h r8 = new C8.h
                C8.h$a r9 = C8.h.a.ON_QUEUE_CONSUMED
                r10 = 0
                r13 = 14
                r11 = 0
                r12 = 0
                r8.<init>(r9, r10, r11, r12, r13)
                r7.c(r8)
            L76:
                r8 = 0
                if (r5 == 0) goto L7d
                long r10 = r5.f6185g
                goto L7e
            L7d:
                r10 = r8
            L7e:
                int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                r6 = 0
                java.lang.String r12 = "rawQuery(...)"
                if (r0 == 0) goto L194
                android.database.sqlite.SQLiteDatabase r0 = r4.getWritableDatabase()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r7 = "SELECT COUNT(*) FROM  downloadable_item WHERE playlist_persistent_id = "
                r5.<init>(r7)
                r5.append(r10)
                java.lang.String r5 = r5.toString()
                android.database.Cursor r0 = r0.rawQuery(r5, r6)
                kotlin.jvm.internal.l.f(r0, r12)
                r0.moveToFirst()
                int r5 = r0.getInt(r1)
                java.util.LinkedHashSet r7 = r4.f5132e
                java.util.concurrent.ExecutorService r8 = r4.f5129b
                if (r5 != 0) goto Lf3
                G8.o r5 = new G8.o
                r5.<init>(r10, r4)
                G8.p r9 = new G8.p
                r9.<init>(r4, r1)
                java.lang.Long r1 = java.lang.Long.valueOf(r10)
                r7.remove(r1)
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r7 = M6.d.b.ID_TYPE_PID
                M6.d r13 = new M6.d
                r13.<init>(r1, r7, r10)
                com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
                if (r1 == 0) goto L190
                M6.a r12 = new M6.a
                r19 = 0
                r23 = 126(0x7e, float:1.77E-43)
                r14 = 0
                r15 = 0
                r17 = 0
                r20 = 0
                r21 = 0
                r12.<init>(r13, r14, r15, r17, r19, r20, r21, r23)
                com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
                zh.m r1 = r1.s0(r12)
                Oh.o r7 = Wh.a.f25060a
                Oh.d r7 = new Oh.d
                r7.<init>(r8)
                Mh.o r1 = r1.l(r7)
                r1.j(r5, r9)
                goto L190
            Lf3:
                java.lang.Long r1 = java.lang.Long.valueOf(r10)
                boolean r1 = r7.contains(r1)
                if (r1 != 0) goto L190
                java.lang.Long r1 = java.lang.Long.valueOf(r10)
                r7.add(r1)
                G8.l r1 = new G8.l
                r1.<init>(r10, r4)
                G8.m r5 = new G8.m
                r5.<init>()
                com.apple.android.medialibrary.library.MediaLibrary$e r7 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r9 = M6.d.b.ID_TYPE_PID
                M6.d r14 = new M6.d
                r14.<init>(r7, r9, r10)
                com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
                if (r7 == 0) goto L190
                com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
                boolean r9 = r7.isReady()
                if (r9 == 0) goto L169
                com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r13 = r7.f37778g
                I6.j r12 = new I6.j
                com.apple.android.medialibrary.library.MediaLibrary$d r16 = com.apple.android.medialibrary.library.MediaLibrary.d.SourceLibraryPage
                E5.b r9 = r7.f37776e
                java.lang.Object r9 = r9.f3194a
                java.util.concurrent.atomic.AtomicInteger r9 = (java.util.concurrent.atomic.AtomicInteger) r9
                int r18 = r9.getAndIncrement()
                r15 = 2
                r17 = r7
                r12.<init>(r13, r14, r15, r16, r17, r18)
                java.util.concurrent.ExecutorService r9 = I6.V.f7270e
                Oh.o r10 = Wh.a.f25060a
                Oh.d r10 = new Oh.d
                r10.<init>(r9)
                Mh.o r9 = r12.l(r10)
                G6.i r10 = new G6.i
                E6.a r7 = r7.f37775d
                r10.<init>(r12, r7)
                Mh.f r11 = new Mh.f
                r11.<init>(r9, r10)
                G6.h r9 = new G6.h
                r9.<init>(r12, r7)
                Mh.d r10 = new Mh.d
                r10.<init>(r11, r9)
                G6.j r9 = new G6.j
                r9.<init>(r12, r7)
                Mh.g r7 = new Mh.g
                r7.<init>(r10, r9)
                goto L182
            L169:
                A6.b r9 = new A6.b
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                java.lang.String r11 = "setCollectionPartiallyDownloaded error, state = "
                r10.<init>(r11)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r7 = r7.f37779h
                r10.append(r7)
                java.lang.String r7 = r10.toString()
                r9.<init>(r7)
                Mh.h r7 = p522zh.m.e(r9)
            L182:
                Oh.o r9 = Wh.a.f25060a
                Oh.d r9 = new Oh.d
                r9.<init>(r8)
                Mh.o r7 = r7.l(r9)
                r7.j(r1, r5)
            L190:
                r0.close()
                goto L205
            L194:
                if (r5 == 0) goto L199
                long r10 = r5.f6184f
                goto L19a
            L199:
                r10 = r8
            L19a:
                int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r0 == 0) goto L205
                android.database.sqlite.SQLiteDatabase r0 = r4.getWritableDatabase()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r8 = "SELECT COUNT(*) FROM  downloadable_album WHERE persistent_id = "
                r5.<init>(r8)
                r5.append(r10)
                java.lang.String r5 = r5.toString()
                android.database.Cursor r0 = r0.rawQuery(r5, r6)
                kotlin.jvm.internal.l.f(r0, r12)
                r0.moveToFirst()
                int r1 = r0.getInt(r1)
                java.util.LinkedHashSet r5 = r4.f5133f
                if (r1 != 0) goto L1e2
                java.lang.Long r1 = java.lang.Long.valueOf(r10)
                r5.remove(r1)
                com.apple.android.music.model.Album r1 = new com.apple.android.music.model.Album
                r1.<init>()
                r1.setPersistentId(r10)
                C8.h r12 = new C8.h
                C8.h$a r13 = C8.h.a.ON_COLLECTION_DOWNLOADED
                r15 = 0
                r17 = 6
                r14 = 0
                r16 = r1
                r12.<init>(r13, r14, r15, r16, r17)
                r7.c(r12)
                goto L202
            L1e2:
                java.lang.Long r1 = java.lang.Long.valueOf(r10)
                boolean r1 = r5.contains(r1)
                if (r1 != 0) goto L202
                java.lang.Long r1 = java.lang.Long.valueOf(r10)
                r5.add(r1)
                C8.h r8 = new C8.h
                C8.h$a r9 = C8.h.a.ON_COLLECTIONS_DOWNLOADING_REFRESH
                r10 = 0
                r13 = 14
                r11 = 0
                r12 = 0
                r8.<init>(r9, r10, r11, r12, r13)
                r7.c(r8)
            L202:
                r0.close()
            L205:
                if (r3 != 0) goto L215
                if (r2 == 0) goto L20e
                com.apple.android.medialibrary.results.SVMediaError$a r0 = r2.code()
                goto L20f
            L20e:
                r0 = r6
            L20f:
                com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
                if (r0 == r1) goto L214
                goto L215
            L214:
                return
            L215:
                if (r2 == 0) goto L21c
                com.apple.android.medialibrary.results.SVMediaError$a r0 = r2.code()
                goto L21d
            L21c:
                r0 = r6
            L21d:
                java.util.Objects.toString(r0)
                if (r2 == 0) goto L226
                com.apple.android.medialibrary.results.SVMediaError$a r6 = r2.code()
            L226:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Error when setting the item to downloaded after download complete errorCode: "
                r0.<init>(r1)
                r0.append(r6)
                java.lang.String r0 = r0.toString()
                r4.k(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final G8.x.e<T> f5139a = null;

        static {
                G8.x$e r0 = new G8.x$e
                r0.<init>()
                G8.x.e.f5139a = r0
                return
        }

        @Override // Dh.e
        public final /* bridge */ /* synthetic */ void accept(java.lang.Object r1) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final G8.x.f<T> f5140a = null;

        static {
                G8.x$f r0 = new G8.x$f
                r0.<init>()
                G8.x.f.f5140a = r0
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final G8.x.g<T> f5141a = null;

        static {
                G8.x$g r0 = new G8.x$g
                r0.<init>()
                G8.x.g.f5141a = r0
                return
        }

        @Override // Dh.e
        public final /* bridge */ /* synthetic */ void accept(java.lang.Object r1) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final G8.x.h<T> f5142a = null;

        static {
                G8.x$h r0 = new G8.x$h
                r0.<init>()
                G8.x.h.f5142a = r0
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    public x(com.apple.android.music.download.controller.DownloadService r3, java.lang.String r4) {
            r2 = this;
            r0 = 0
            r1 = 8
            r2.<init>(r3, r4, r0, r1)
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.f5132e = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.f5133f = r3
            android.database.sqlite.SQLiteDatabase r3 = r2.getWritableDatabase()
            r3.isOpen()
            android.database.sqlite.SQLiteDatabase r3 = r2.getWritableDatabase()
            r3.getVersion()
            Xh.b r3 = new Xh.b
            r3.<init>()
            r2.f5128a = r3
            java.util.concurrent.ExecutorService r3 = java.util.concurrent.Executors.newSingleThreadExecutor()
            r2.f5129b = r3
            r2.f5130c = r0
            return
    }

    public static void u(android.database.sqlite.SQLiteDatabase r3) {
            if (r3 == 0) goto L7
            java.lang.String r0 = "DELETE FROM downloadable_item;"
            r3.execSQL(r0)
        L7:
            if (r3 == 0) goto Le
            java.lang.String r0 = "DELETE FROM downloadable_album;"
            r3.execSQL(r0)
        Le:
            if (r3 == 0) goto L15
            java.lang.String r0 = "DELETE FROM downloadable_playlist;"
            r3.execSQL(r0)
        L15:
            if (r3 == 0) goto L1c
            java.lang.String r0 = "DROP INDEX IF EXISTS downloadable_item_playback_id;"
            r3.execSQL(r0)
        L1c:
            if (r3 == 0) goto L23
            java.lang.String r0 = "DROP INDEX IF EXISTS downloadable_item_album_id;"
            r3.execSQL(r0)
        L23:
            if (r3 == 0) goto L2a
            java.lang.String r0 = "DROP INDEX IF EXISTS downloadable_item_playlist_id;"
            r3.execSQL(r0)
        L2a:
            if (r3 == 0) goto L31
            java.lang.String r0 = "DROP INDEX IF EXISTS downloadable_album_id;"
            r3.execSQL(r0)
        L31:
            if (r3 == 0) goto L38
            java.lang.String r0 = "DROP INDEX IF EXISTS downloadable_playlist_global_id;"
            r3.execSQL(r0)
        L38:
            java.lang.String r0 = "Exception in dropSchema "
            if (r3 == 0) goto L44
            java.lang.String r1 = "DROP INDEX IF EXISTS downloadable_item_artist_id;"
            r3.execSQL(r1)     // Catch: java.lang.Exception -> L42
            goto L44
        L42:
            r1 = move-exception
            goto L4c
        L44:
            if (r3 == 0) goto L5f
            java.lang.String r1 = "DROP INDEX IF EXISTS downloadable_artist_id;"
            r3.execSQL(r1)     // Catch: java.lang.Exception -> L42
            goto L5f
        L4c:
            java.lang.String r1 = r1.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            p080dc.c.e(r1)
        L5f:
            if (r3 == 0) goto L66
            java.lang.String r1 = "DROP TRIGGER IF EXISTS max_retry_count;"
            r3.execSQL(r1)
        L66:
            if (r3 == 0) goto L6d
            java.lang.String r1 = "DROP TRIGGER IF EXISTS deorphan_downloadable_album;"
            r3.execSQL(r1)
        L6d:
            if (r3 == 0) goto L74
            java.lang.String r1 = "DROP TRIGGER IF EXISTS deorphan_downloadable_playlist;"
            r3.execSQL(r1)
        L74:
            if (r3 == 0) goto L90
            java.lang.String r1 = "DROP TRIGGER IF EXISTS deorphan_downloadable_artist;"
            r3.execSQL(r1)     // Catch: java.lang.Exception -> L7c
            goto L90
        L7c:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            p080dc.c.e(r1)
        L90:
            if (r3 == 0) goto L97
            java.lang.String r1 = "DROP TABLE IF EXISTS downloadable_item;"
            r3.execSQL(r1)
        L97:
            if (r3 == 0) goto L9e
            java.lang.String r1 = "DROP TABLE IF EXISTS downloadable_album;"
            r3.execSQL(r1)
        L9e:
            if (r3 == 0) goto La5
            java.lang.String r1 = "DROP TABLE IF EXISTS downloadable_playlist;"
            r3.execSQL(r1)
        La5:
            if (r3 == 0) goto Lc1
            java.lang.String r1 = "DROP TABLE IF EXISTS downloadable_artist;"
            r3.execSQL(r1)     // Catch: java.lang.Exception -> Lad
            goto Lc1
        Lad:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            p080dc.c.e(r0)
        Lc1:
            E.a.d(r3)
            return
    }

    public final void a() {
            r2 = this;
            G8.c r0 = new G8.c
            r0.<init>(r2)
            Mh.j r1 = new Mh.j
            r1.<init>(r0)
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            java.util.concurrent.ExecutorService r2 = r2.f5129b
            r0.<init>(r2)
            Mh.o r2 = r1.l(r0)
            G8.x$b<T> r0 = G8.x.b.f5135a
            G8.x$c<T> r1 = G8.x.c.f5136a
            r2.j(r0, r1)
            return
    }

    public final synchronized java.util.ArrayList b() {
            r3 = this;
            monitor-enter(r3)
            android.database.sqlite.SQLiteDatabase r0 = r3.getReadableDatabase()     // Catch: java.lang.Throwable -> L30
            r1 = 0
            if (r0 == 0) goto L12
            android.database.sqlite.SQLiteDatabase r0 = r3.getReadableDatabase()     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = "SELECT * FROM  downloadable_item "
            android.database.Cursor r1 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L30
        L12:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L30
            r0.<init>()     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L2a
        L19:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L2a
            H8.b r2 = G.b.g(r1)     // Catch: java.lang.Throwable -> L30
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L30
            r0.add(r2)     // Catch: java.lang.Throwable -> L30
            goto L19
        L2a:
            if (r1 == 0) goto L32
            r1.close()     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
            r0 = move-exception
            goto L34
        L32:
            monitor-exit(r3)
            return r0
        L34:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L30
            throw r0
    }

    public final G8.A c(com.apple.android.music.model.BaseContentItem r4) {
            r3 = this;
            java.lang.String r0 = "contentItem"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.getContentType()
            G8.A r1 = G8.A.NONE
            r2 = 27
            if (r0 == r2) goto L30
            r2 = 30
            if (r0 == r2) goto L30
            r2 = 36
            if (r0 == r2) goto L30
            switch(r0) {
                case 1: goto L30;
                case 2: goto L30;
                case 3: goto L29;
                case 4: goto L22;
                case 5: goto L29;
                case 6: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L36
        L1b:
            java.lang.String r0 = "downloadable_artist"
            G8.A r1 = r3.t(r4, r0)
            goto L36
        L22:
            java.lang.String r0 = "downloadable_playlist"
            G8.A r1 = r3.t(r4, r0)
            goto L36
        L29:
            java.lang.String r0 = "downloadable_album"
            G8.A r1 = r3.t(r4, r0)
            goto L36
        L30:
            java.lang.String r0 = "downloadable_item"
            G8.A r1 = r3.t(r4, r0)
        L36:
            r4.getTitle()
            r4.getPersistentId()
            r1.a()
            return r1
    }

    public final int h() {
            r2 = this;
            android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()
            java.lang.String r0 = "SELECT COUNT(*) FROM  downloadable_item"
            r1 = 0
            android.database.Cursor r2 = r2.rawQuery(r0, r1)
            java.lang.String r0 = "rawQuery(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            r2.moveToFirst()
            r0 = 0
            int r0 = r2.getInt(r0)
            r2.close()
            return r0
    }

    public final void i(C8.c r2) {
            r1 = this;
            java.lang.String r0 = "downloadEvent"
            kotlin.jvm.internal.l.g(r2, r0)
            C8.c$a r0 = r2.f1924a
            java.util.Objects.toString(r0)
            G8.n r0 = new G8.n
            r0.<init>(r1, r2)
            Mh.j r2 = new Mh.j
            r2.<init>(r0)
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            java.util.concurrent.ExecutorService r1 = r1.f5129b
            r0.<init>(r1)
            Mh.o r1 = r2.l(r0)
            G8.x$e<T> r2 = G8.x.e.f5139a
            G8.x$f<T> r0 = G8.x.f.f5140a
            r1.j(r2, r0)
            return
    }

    public final boolean j(com.apple.android.music.model.BasePlaybackItem r9, long r10, boolean r12) {
            r8 = this;
            int r0 = r9.getPlaybackEndpointType()
            r1 = -1
            r3 = 1
            r4 = 0
            if (r0 == r3) goto L4e
            r5 = 2
            if (r0 == r5) goto L45
            r5 = 3
            if (r0 == r5) goto L15
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            goto L5c
        L15:
            java.lang.String r0 = r9.getSubscriptionStoreId()
            if (r0 == 0) goto L34
            int r0 = r0.length()
            if (r0 != 0) goto L22
            goto L34
        L22:
            java.lang.String r0 = r9.getSubscriptionStoreId()
            java.lang.String r5 = "getSubscriptionStoreId(...)"
            kotlin.jvm.internal.l.f(r0, r5)
            long r5 = java.lang.Long.parseLong(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            goto L5c
        L34:
            java.lang.String r0 = r9.getId()
            if (r0 == 0) goto L43
            long r5 = java.lang.Long.parseLong(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            goto L5c
        L43:
            r0 = r4
            goto L5c
        L45:
            long r5 = r9.getCloudId()
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            goto L5c
        L4e:
            java.lang.String r0 = r9.getId()
            if (r0 == 0) goto L43
            long r5 = java.lang.Long.parseLong(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
        L5c:
            android.content.ContentValues r5 = new android.content.ContentValues
            r5.<init>()
            long r6 = r9.getPersistentId()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "persistent_id"
            r5.put(r7, r6)
            java.lang.String r6 = "playback_id"
            r5.put(r6, r0)
            int r0 = r9.getPlaybackEndpointType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r6 = "playback_endpoint_type"
            r5.put(r6, r0)
            int r0 = r9.getContentType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r6 = "media_type"
            r5.put(r6, r0)
            java.lang.String r0 = "title"
            java.lang.String r6 = r9.getTitle()
            r5.put(r0, r6)
            long r6 = r9.getCollectionPersistentId()
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "album_persistent_id"
            r5.put(r6, r0)
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.String r11 = "playlist_persistent_id"
            r5.put(r11, r10)
            java.lang.String r10 = "artist_id"
            java.lang.String r11 = r9.getArtistId()
            r5.put(r10, r11)
            java.lang.String r10 = "artist_name"
            java.lang.String r11 = r9.getArtistName()
            r5.put(r10, r11)
            int r10 = r9.trackNumber
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r11 = "track_number"
            r5.put(r11, r10)
            int r10 = r9.discNumber
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r11 = "disc_number"
            r5.put(r11, r10)
            if (r12 == 0) goto Ldd
            G8.A r10 = G8.A.PAUSED
        Ld8:
            int r10 = r10.a()
            goto Le0
        Ldd:
            G8.A r10 = G8.A.IDLE
            goto Ld8
        Le0:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r11 = "download_state"
            r5.put(r11, r10)
            r10 = 0
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            java.lang.String r12 = "download_progress"
            r5.put(r12, r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            java.lang.String r12 = "file_size"
            r5.put(r12, r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            java.lang.String r12 = "retry_count"
            r5.put(r12, r11)
            java.lang.String r11 = "artwork_token"
            java.lang.String r12 = r9.getArtworkToken()
            r5.put(r11, r12)
            boolean r11 = r9.isExplicit()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.String r12 = "explicit_content"
            r5.put(r12, r11)
            java.lang.String r11 = "download_params"
            java.lang.String r12 = r9.getDownloadParams()
            r5.put(r11, r12)
            boolean r11 = r9.hasLyrics()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.String r12 = "has_lyrics"
            r5.put(r12, r11)
            r9.getPersistentId()
            r9.getTitle()
            android.database.sqlite.SQLiteDatabase r8 = r8.getWritableDatabase()
            java.lang.String r9 = "downloadable_item"
            long r8 = r8.insert(r9, r4, r5)
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 <= 0) goto L146
            return r3
        L146:
            return r10
    }

    public final void k(java.lang.String r3) {
            r2 = this;
            s8.a r2 = r2.f5131d
            if (r2 == 0) goto L22
            G8.a r2 = new G8.a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DownloadQueueImpl "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            r2.getMessage()
            p080dc.c.c(r2)
        L22:
            return
    }

    public final void l(com.apple.android.music.model.BaseContentItem r7) {
            r6 = this;
            C8.h r0 = new C8.h
            C8.h$a r1 = C8.h.a.ON_COLLECTION_DOWNLOADING
            r2 = 0
            r3 = 0
            r5 = 6
            r4 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            Xh.b r6 = r6.f5128a
            r6.c(r0)
            return
    }

    public final void m() {
            r3 = this;
            s8.a r3 = r3.f5131d
            if (r3 == 0) goto Lf
            B8.a r0 = new B8.a
            B8.a$a r1 = B8.a.EnumC0014a.ERROR_EXPLICIT_ITEM_DETECTED
            r2 = 0
            r0.<init>(r1, r2)
            r3.b(r0)
        Lf:
            return
    }

    public final void n(com.apple.android.music.model.BasePlaybackItem r4, com.apple.android.music.model.BaseContentItem r5) {
            r3 = this;
            C8.h$a r0 = C8.h.a.ON_ITEM_ADDED
            H8.b r4 = G.b.h(r4)
            java.util.List r4 = Bd.c.l(r4)
            C8.h r1 = new C8.h
            r2 = 1
            r1.<init>(r0, r4, r2, r5)
            Xh.b r3 = r3.f5128a
            r3.c(r1)
            return
    }

    public final void o(H8.b r9) {
            r8 = this;
            java.lang.String r0 = r9.f6183e
            C8.h r1 = new C8.h
            C8.h$a r2 = C8.h.a.ON_ITEM_REMOVED
            java.util.List r3 = Bd.c.l(r9)
            r4 = 0
            r5 = 0
            r6 = 12
            r1.<init>(r2, r3, r4, r5, r6)
            Xh.b r9 = r8.f5128a
            r9.c(r1)
            android.database.sqlite.SQLiteDatabase r8 = r8.getWritableDatabase()
            java.lang.String r0 = "SELECT COUNT(*) FROM  downloadable_item"
            r1 = 0
            android.database.Cursor r8 = r8.rawQuery(r0, r1)
            java.lang.String r0 = "rawQuery(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            r8.moveToFirst()
            r0 = 0
            int r0 = r8.getInt(r0)
            r1 = 1
            if (r0 >= r1) goto L40
            C8.h r2 = new C8.h
            C8.h$a r3 = C8.h.a.ON_QUEUE_CONSUMED
            r4 = 0
            r7 = 14
            r5 = 0
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            r9.c(r2)
        L40:
            r8.close()
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            E.a.d(r1)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(android.database.sqlite.SQLiteDatabase r2) {
            r1 = this;
            super.onOpen(r2)
            r0 = 0
            r1.v(r2, r0)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            u(r1)     // Catch: java.lang.Exception -> L4
            return
        L4:
            r1 = move-exception
            r1.getMessage()
            java.lang.String r1 = r1.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onUpgrade ERROR msg: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.k(r1)
            return
    }

    public final void p(int r7) {
            r6 = this;
            C8.h r0 = new C8.h
            C8.h$a r1 = C8.h.a.ON_ITEMS_ADDED
            r2 = 0
            r4 = 0
            r5 = 10
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            Xh.b r6 = r6.f5128a
            r6.c(r0)
            return
    }

    public final void r() {
            r6 = this;
            C8.h r0 = new C8.h
            C8.h$a r1 = C8.h.a.ON_QUEUE_CHANGED
            r3 = 0
            r4 = 0
            r2 = 0
            r5 = 14
            r0.<init>(r1, r2, r3, r4, r5)
            Xh.b r6 = r6.f5128a
            r6.c(r0)
            return
    }

    public final G8.A t(com.apple.android.music.model.BaseContentItem r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = "SELECT "
            G8.A r1 = G8.A.NONE
            android.database.sqlite.SQLiteDatabase r2 = r4.getReadableDatabase()     // Catch: java.lang.Exception -> L91
            boolean r2 = r2.isOpen()     // Catch: java.lang.Exception -> L91
            if (r2 == 0) goto L90
            r5.getTitle()     // Catch: java.lang.Exception -> L91
            r5.getContentType()     // Catch: java.lang.Exception -> L91
            r5.getPersistentId()     // Catch: java.lang.Exception -> L91
            android.database.sqlite.SQLiteDatabase r4 = r4.getReadableDatabase()     // Catch: java.lang.Exception -> L91
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L91
            r2.<init>(r0)     // Catch: java.lang.Exception -> L91
            r2.append(r6)     // Catch: java.lang.Exception -> L91
            java.lang.String r0 = ".download_state FROM "
            r2.append(r0)     // Catch: java.lang.Exception -> L91
            r2.append(r6)     // Catch: java.lang.Exception -> L91
            java.lang.String r0 = " WHERE "
            r2.append(r0)     // Catch: java.lang.Exception -> L91
            r2.append(r6)     // Catch: java.lang.Exception -> L91
            java.lang.String r6 = ".persistent_id = ?"
            r2.append(r6)     // Catch: java.lang.Exception -> L91
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Exception -> L91
            long r2 = r5.getPersistentId()     // Catch: java.lang.Exception -> L91
            java.lang.String r0 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L91
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L91
            android.database.Cursor r4 = r4.rawQuery(r6, r0)     // Catch: java.lang.Exception -> L91
            java.lang.String r6 = "rawQuery(...)"
            kotlin.jvm.internal.l.f(r4, r6)     // Catch: java.lang.Exception -> L91
            boolean r6 = r4.moveToFirst()     // Catch: java.lang.Exception -> L91
            if (r6 == 0) goto L8a
            r6 = 0
            int r6 = r4.getInt(r6)     // Catch: java.lang.Exception -> L91
            G8.A r0 = G8.A.IDLE     // Catch: java.lang.Exception -> L91
            int r2 = r0.a()     // Catch: java.lang.Exception -> L91
            if (r6 != r2) goto L66
        L64:
            r1 = r0
            goto L8a
        L66:
            G8.A r0 = G8.A.DOWNLOADING     // Catch: java.lang.Exception -> L91
            int r2 = r0.a()     // Catch: java.lang.Exception -> L91
            if (r6 != r2) goto L6f
            goto L64
        L6f:
            G8.A r0 = G8.A.DOWNLOADED     // Catch: java.lang.Exception -> L91
            int r2 = r0.a()     // Catch: java.lang.Exception -> L91
            if (r6 != r2) goto L78
            goto L64
        L78:
            G8.A r0 = G8.A.PREPARED     // Catch: java.lang.Exception -> L91
            int r2 = r0.a()     // Catch: java.lang.Exception -> L91
            if (r6 != r2) goto L81
            goto L64
        L81:
            G8.A r0 = G8.A.PAUSED     // Catch: java.lang.Exception -> L91
            int r2 = r0.a()     // Catch: java.lang.Exception -> L91
            if (r6 != r2) goto L8a
            goto L64
        L8a:
            r1.getClass()     // Catch: java.lang.Exception -> L91
            r4.close()     // Catch: java.lang.Exception -> L91
        L90:
            return r1
        L91:
            r5.getContentType()
            return r1
    }

    public final boolean v(android.database.sqlite.SQLiteDatabase r6, boolean r7) {
            r5 = this;
            java.lang.String r0 = "SELECT * FROM  downloadable_item WHERE download_state = "
            monitor-enter(r5)
            r1 = 0
            if (r6 == 0) goto L4b
            android.database.Cursor r2 = r5.f5130c     // Catch: java.lang.Throwable -> Lf
            if (r2 == 0) goto L11
            int r2 = r2.getPosition()     // Catch: java.lang.Throwable -> Lf
            goto L12
        Lf:
            r6 = move-exception
            goto L4f
        L11:
            r2 = r1
        L12:
            android.database.Cursor r3 = r5.f5130c     // Catch: java.lang.Throwable -> Lf
            if (r3 == 0) goto L1a
            int r1 = r3.getCount()     // Catch: java.lang.Throwable -> Lf
        L1a:
            r3 = -1
            r4 = 1
            if (r2 == r3) goto L23
            int r2 = r2 + r4
            if (r2 >= r1) goto L23
            if (r7 == 0) goto L3c
        L23:
            G8.A r7 = G8.A.IDLE     // Catch: java.lang.Throwable -> Lf
            int r7 = r7.a()     // Catch: java.lang.Throwable -> Lf
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lf
            r1.append(r7)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Throwable -> Lf
            r0 = 0
            android.database.Cursor r6 = r6.rawQuery(r7, r0)     // Catch: java.lang.Throwable -> Lf
            r5.f5130c = r6     // Catch: java.lang.Throwable -> Lf
        L3c:
            android.database.Cursor r6 = r5.f5130c     // Catch: java.lang.Throwable -> Lf
            if (r6 == 0) goto L43
            r6.getPosition()     // Catch: java.lang.Throwable -> Lf
        L43:
            android.database.Cursor r6 = r5.f5130c     // Catch: java.lang.Throwable -> Lf
            if (r6 == 0) goto L4a
            r6.getCount()     // Catch: java.lang.Throwable -> Lf
        L4a:
            r1 = r4
        L4b:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r5)
            return r1
        L4f:
            monitor-exit(r5)
            throw r6
    }

    public final void w(com.apple.android.music.model.BaseContentItem r2) {
            r1 = this;
            java.lang.String r0 = "contentItem"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.getTitle()
            r2.getPersistentId()
            r2.toString()
            G8.q r0 = new G8.q
            r0.<init>(r1, r2)
            Mh.j r2 = new Mh.j
            r2.<init>(r0)
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            java.util.concurrent.ExecutorService r1 = r1.f5129b
            r0.<init>(r1)
            Mh.o r1 = r2.l(r0)
            G8.x$g<T> r2 = G8.x.g.f5141a
            G8.x$h<T> r0 = G8.x.h.f5142a
            r1.j(r2, r0)
            return
    }
}
