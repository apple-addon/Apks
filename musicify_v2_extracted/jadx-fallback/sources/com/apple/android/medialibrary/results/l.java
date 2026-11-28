package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends Z6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.medialibrary.results.l.a f37825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr f37826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap<java.lang.Integer, Z6.f.a> f37827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.medialibrary.results.m f37828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f37829e;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.medialibrary.results.l.a> {
        private static final /* synthetic */ com.apple.android.medialibrary.results.l.a[] $VALUES = null;
        public static final com.apple.android.medialibrary.results.l.a ALBUMS = null;
        public static final com.apple.android.medialibrary.results.l.a ARTISTS = null;
        public static final com.apple.android.medialibrary.results.l.a COLLABORATORS = null;
        public static final com.apple.android.medialibrary.results.l.a COLLECTION = null;
        public static final com.apple.android.medialibrary.results.l.a COMPOSERS = null;
        public static final com.apple.android.medialibrary.results.l.a ENTITIES = null;
        public static final com.apple.android.medialibrary.results.l.a GENRES = null;
        public static final com.apple.android.medialibrary.results.l.a ITEMS = null;
        public static final com.apple.android.medialibrary.results.l.a ITEM_ARTIST = null;
        public static final com.apple.android.medialibrary.results.l.a NONE = null;
        public static final com.apple.android.medialibrary.results.l.a PERSONS = null;
        public static final com.apple.android.medialibrary.results.l.a PLAYLISTS = null;
        public static final com.apple.android.medialibrary.results.l.a PLAYLIST_ITEMS = null;
        public static final com.apple.android.medialibrary.results.l.a REACTIONS = null;
        private static com.apple.android.medialibrary.results.l.a[] allValues;
        private final int type;

        static {
                com.apple.android.medialibrary.results.l$a r0 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.medialibrary.results.l.a.NONE = r0
                com.apple.android.medialibrary.results.l$a r1 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r2 = "ITEMS"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.medialibrary.results.l.a.ITEMS = r1
                com.apple.android.medialibrary.results.l$a r2 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r3 = "ALBUMS"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.medialibrary.results.l.a.ALBUMS = r2
                com.apple.android.medialibrary.results.l$a r3 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r4 = "ARTISTS"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.apple.android.medialibrary.results.l.a.ARTISTS = r3
                com.apple.android.medialibrary.results.l$a r4 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r5 = "ITEM_ARTIST"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.apple.android.medialibrary.results.l.a.ITEM_ARTIST = r4
                com.apple.android.medialibrary.results.l$a r5 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r6 = "PLAYLISTS"
                r7 = 5
                r5.<init>(r6, r7, r7)
                com.apple.android.medialibrary.results.l.a.PLAYLISTS = r5
                com.apple.android.medialibrary.results.l$a r6 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r7 = "GENRES"
                r8 = 6
                r6.<init>(r7, r8, r8)
                com.apple.android.medialibrary.results.l.a.GENRES = r6
                com.apple.android.medialibrary.results.l$a r7 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r8 = "COMPOSERS"
                r9 = 7
                r7.<init>(r8, r9, r9)
                com.apple.android.medialibrary.results.l.a.COMPOSERS = r7
                com.apple.android.medialibrary.results.l$a r8 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r9 = "PLAYLIST_ITEMS"
                r10 = 8
                r8.<init>(r9, r10, r10)
                com.apple.android.medialibrary.results.l.a.PLAYLIST_ITEMS = r8
                com.apple.android.medialibrary.results.l$a r9 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r10 = "ENTITIES"
                r11 = 9
                r9.<init>(r10, r11, r11)
                com.apple.android.medialibrary.results.l.a.ENTITIES = r9
                com.apple.android.medialibrary.results.l$a r10 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r11 = "PERSONS"
                r12 = 10
                r10.<init>(r11, r12, r12)
                com.apple.android.medialibrary.results.l.a.PERSONS = r10
                com.apple.android.medialibrary.results.l$a r11 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r12 = "REACTIONS"
                r13 = 11
                r11.<init>(r12, r13, r13)
                com.apple.android.medialibrary.results.l.a.REACTIONS = r11
                com.apple.android.medialibrary.results.l$a r12 = new com.apple.android.medialibrary.results.l$a
                java.lang.String r13 = "COLLABORATORS"
                r14 = 12
                r12.<init>(r13, r14, r14)
                com.apple.android.medialibrary.results.l.a.COLLABORATORS = r12
                com.apple.android.medialibrary.results.l$a r13 = new com.apple.android.medialibrary.results.l$a
                r14 = 100
                java.lang.String r15 = "COLLECTION"
                r16 = r0
                r0 = 13
                r13.<init>(r15, r0, r14)
                com.apple.android.medialibrary.results.l.a.COLLECTION = r13
                r0 = r16
                com.apple.android.medialibrary.results.l$a[] r0 = new com.apple.android.medialibrary.results.l.a[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
                com.apple.android.medialibrary.results.l.a.$VALUES = r0
                com.apple.android.medialibrary.results.l$a[] r0 = values()
                com.apple.android.medialibrary.results.l.a.allValues = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static com.apple.android.medialibrary.results.l.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.results.l$a> r0 = com.apple.android.medialibrary.results.l.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.results.l$a r1 = (com.apple.android.medialibrary.results.l.a) r1
                return r1
        }

        public static com.apple.android.medialibrary.results.l.a[] values() {
                com.apple.android.medialibrary.results.l$a[] r0 = com.apple.android.medialibrary.results.l.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.results.l$a[] r0 = (com.apple.android.medialibrary.results.l.a[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.type
                return r0
        }
    }

    public l(com.apple.android.medialibrary.results.l.a r2, com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr r3, int r4, java.lang.String r5) {
            r1 = this;
            r1.<init>()
            r1.f37825a = r2
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r3 == 0) goto L80
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r5 = r3.get()
            if (r5 == 0) goto L80
            if (r2 == 0) goto L80
            r1.f37826b = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r1.f37827c = r3
            if (r4 <= 0) goto L2c
            com.apple.android.medialibrary.results.m r3 = new com.apple.android.medialibrary.results.m
            r3.<init>()
            android.util.LruCache r5 = new android.util.LruCache
            r5.<init>(r4)
            r3.f37830a = r5
            r1.f37828d = r3
        L2c:
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            O6.a r2 = r2.f37781j
            monitor-enter(r2)
            int r3 = r1.hashCode()     // Catch: java.lang.Throwable -> L69
            java.lang.Object r4 = r2.f14777a     // Catch: java.lang.Throwable -> L69
            java.util.concurrent.ConcurrentHashMap r4 = (java.util.concurrent.ConcurrentHashMap) r4     // Catch: java.lang.Throwable -> L69
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L69
            boolean r3 = r4.containsKey(r3)     // Catch: java.lang.Throwable -> L69
            if (r3 != 0) goto L6b
            android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L69
            java.lang.Object r3 = r2.f14777a     // Catch: java.lang.Throwable -> L69
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3     // Catch: java.lang.Throwable -> L69
            int r4 = r1.hashCode()     // Catch: java.lang.Throwable -> L69
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L69
            O6.b r5 = new O6.b     // Catch: java.lang.Throwable -> L69
            r5.<init>()     // Catch: java.lang.Throwable -> L69
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L69
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L69
            r5.f14778a = r0     // Catch: java.lang.Throwable -> L69
            r3.put(r4, r5)     // Catch: java.lang.Throwable -> L69
            java.lang.Object r3 = r2.f14777a     // Catch: java.lang.Throwable -> L69
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3     // Catch: java.lang.Throwable -> L69
            r3.size()     // Catch: java.lang.Throwable -> L69
            goto L6b
        L69:
            r1 = move-exception
            goto L7e
        L6b:
            java.lang.Object r3 = r2.f14777a     // Catch: java.lang.Throwable -> L69
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3     // Catch: java.lang.Throwable -> L69
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L69
            r4 = 7
            if (r3 <= r4) goto L79
            r2.b()     // Catch: java.lang.Throwable -> L69
        L79:
            monitor-exit(r2)
            r2 = 0
            r1.f37829e = r2
            return
        L7e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L69
            throw r1
        L80:
            r2 = 0
            r1.f37826b = r2
            r2 = 1
            r1.f37829e = r2
            return
    }

    public abstract B6.f a(int r1);

    @Override // Z6.c, Z6.f
    public final synchronized void addObserver(Z6.f.a r4) {
            r3 = this;
            monitor-enter(r3)
            int r0 = r4.hashCode()     // Catch: java.lang.Throwable -> L1b
            java.util.HashMap<java.lang.Integer, Z6.f$a> r1 = r3.f37827c     // Catch: java.lang.Throwable -> L1b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L1b
            boolean r1 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L1d
            java.util.HashMap<java.lang.Integer, Z6.f$a> r1 = r3.f37827c     // Catch: java.lang.Throwable -> L1b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L1b
            r1.put(r0, r4)     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r4 = move-exception
            goto L1f
        L1d:
            monitor-exit(r3)
            return
        L1f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1b
            throw r4
    }

    public final synchronized long[] b() {
            r12 = this;
            monitor-enter(r12)
            boolean r0 = r12.h()     // Catch: java.lang.Throwable -> L43
            if (r0 != 0) goto L62
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r12.f37826b     // Catch: java.lang.Throwable -> L43
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L43
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorPtr r0 = r0.getItemsSubscriptionStoreIDs()     // Catch: java.lang.Throwable -> L43
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r1 = r12.f37826b     // Catch: java.lang.Throwable -> L43
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r1 = r1.get()     // Catch: java.lang.Throwable -> L43
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorPtr r1 = r1.getItemsPersistentIDs()     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L62
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r2 = r0.get()     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L62
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r2 = r0.get()     // Catch: java.lang.Throwable -> L43
            long r2 = r2.size()     // Catch: java.lang.Throwable -> L43
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L43
            long[] r3 = new long[r2]     // Catch: java.lang.Throwable -> L43
            r4 = 0
        L2f:
            if (r4 >= r2) goto L5e
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r5 = r0.get()     // Catch: java.lang.Throwable -> L43
            long r6 = (long) r4     // Catch: java.lang.Throwable -> L43
            long r8 = r5.get(r6)     // Catch: java.lang.Throwable -> L43
            r10 = 0
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 <= 0) goto L45
            r3[r4] = r8     // Catch: java.lang.Throwable -> L43
            goto L53
        L43:
            r0 = move-exception
            goto L65
        L45:
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r5 = r1.get()     // Catch: java.lang.Throwable -> L43
            long r5 = r5.get(r6)     // Catch: java.lang.Throwable -> L43
            int r7 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r7 < 0) goto L56
            r3[r4] = r5     // Catch: java.lang.Throwable -> L43
        L53:
            int r4 = r4 + 1
            goto L2f
        L56:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L43
            java.lang.String r1 = "some items do not have store id use persistent Id instead "
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L43
            throw r0     // Catch: java.lang.Throwable -> L43
        L5e:
            r0.deallocate()     // Catch: java.lang.Throwable -> L43
            goto L63
        L62:
            r3 = 0
        L63:
            monitor-exit(r12)
            return r3
        L65:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L43
            throw r0
    }

    public synchronized int c(long r2) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.h()     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L14
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r1.f37826b     // Catch: java.lang.Throwable -> L12
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L12
            int r2 = r0.indexAtPersistentID(r2)     // Catch: java.lang.Throwable -> L12
            goto L15
        L12:
            r2 = move-exception
            goto L17
        L14:
            r2 = -1
        L15:
            monitor-exit(r1)
            return r2
        L17:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
    }

    public final boolean f() {
            r0 = this;
            com.apple.android.medialibrary.results.m r0 = r0.f37828d
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final void finalize() throws java.lang.Throwable {
            r0 = this;
            r0.release()
            super.finalize()
            return
    }

    @Override // Z6.c, Z6.f
    public abstract com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1);

    @Override // Z6.c, Z6.f
    public final synchronized int getItemCount() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.h()     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L14
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r1.f37826b     // Catch: java.lang.Throwable -> L12
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L12
            int r0 = r0.numOfItems()     // Catch: java.lang.Throwable -> L12
            goto L15
        L12:
            r0 = move-exception
            goto L17
        L14:
            r0 = 0
        L15:
            monitor-exit(r1)
            return r0
        L17:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r0
    }

    public final synchronized boolean h() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f37829e     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    public final synchronized long[] i() {
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.h()     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L3b
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r7.f37826b     // Catch: java.lang.Throwable -> L35
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L35
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorPtr r0 = r0.getItemsPersistentIDs()     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L3b
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r1 = r0.get()     // Catch: java.lang.Throwable -> L35
            if (r1 == 0) goto L3b
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r1 = r0.get()     // Catch: java.lang.Throwable -> L35
            long r1 = r1.size()     // Catch: java.lang.Throwable -> L35
            int r1 = (int) r1     // Catch: java.lang.Throwable -> L35
            long[] r2 = new long[r1]     // Catch: java.lang.Throwable -> L35
            r3 = 0
        L25:
            if (r3 >= r1) goto L37
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r4 = r0.get()     // Catch: java.lang.Throwable -> L35
            long r5 = (long) r3     // Catch: java.lang.Throwable -> L35
            long r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L35
            r2[r3] = r4     // Catch: java.lang.Throwable -> L35
            int r3 = r3 + 1
            goto L25
        L35:
            r0 = move-exception
            goto L3e
        L37:
            r0.deallocate()     // Catch: java.lang.Throwable -> L35
            goto L3c
        L3b:
            r2 = 0
        L3c:
            monitor-exit(r7)
            return r2
        L3e:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L35
            throw r0
    }

    public final synchronized long[] j() {
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.h()     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L3b
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r7.f37826b     // Catch: java.lang.Throwable -> L35
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L35
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorPtr r0 = r0.getItemsSubscriptionStoreIDs()     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L3b
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r1 = r0.get()     // Catch: java.lang.Throwable -> L35
            if (r1 == 0) goto L3b
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r1 = r0.get()     // Catch: java.lang.Throwable -> L35
            long r1 = r1.size()     // Catch: java.lang.Throwable -> L35
            int r1 = (int) r1     // Catch: java.lang.Throwable -> L35
            long[] r2 = new long[r1]     // Catch: java.lang.Throwable -> L35
            r3 = 0
        L25:
            if (r3 >= r1) goto L37
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r4 = r0.get()     // Catch: java.lang.Throwable -> L35
            long r5 = (long) r3     // Catch: java.lang.Throwable -> L35
            long r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L35
            r2[r3] = r4     // Catch: java.lang.Throwable -> L35
            int r3 = r3 + 1
            goto L25
        L35:
            r0 = move-exception
            goto L3e
        L37:
            r0.deallocate()     // Catch: java.lang.Throwable -> L35
            goto L3c
        L3b:
            r2 = 0
        L3c:
            monitor-exit(r7)
            return r2
        L3e:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L35
            throw r0
    }

    public final int k() {
            r1 = this;
            boolean r0 = r1.h()
            if (r0 != 0) goto L11
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r1 = r1.f37826b
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r1 = r1.get()
            int r1 = r1.downloadRevision()
            return r1
        L11:
            r1 = 0
            return r1
    }

    public final int l() {
            r1 = this;
            boolean r0 = r1.h()
            if (r0 != 0) goto L11
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r1 = r1.f37826b
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r1 = r1.get()
            int r1 = r1.cloudRevision()
            return r1
        L11:
            r1 = 0
            return r1
    }

    public final synchronized com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr m() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r1.f37826b     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    public synchronized java.util.Vector<N6.k> n() {
            r9 = this;
            monitor-enter(r9)
            boolean r0 = r9.h()     // Catch: java.lang.Throwable -> L4f
            if (r0 != 0) goto L51
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r9.f37826b     // Catch: java.lang.Throwable -> L4f
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L4f
            com.apple.android.medialibrary.javanative.medialibrary.query.SectionVector$SectionVectorNative r0 = r0.getSections()     // Catch: java.lang.Throwable -> L4f
            long r1 = r0.size()     // Catch: java.lang.Throwable -> L4f
            java.util.Vector r3 = new java.util.Vector     // Catch: java.lang.Throwable -> L4f
            int r4 = (int) r1     // Catch: java.lang.Throwable -> L4f
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L4f
            r4 = 0
        L1c:
            long r5 = (long) r4     // Catch: java.lang.Throwable -> L4f
            int r7 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r7 >= 0) goto L52
            com.apple.android.medialibrary.javanative.medialibrary.query.Section$SectionNative r5 = r0.get(r5)     // Catch: java.lang.Throwable -> L4f
            N6.k r6 = new N6.k     // Catch: java.lang.Throwable -> L4f
            r6.<init>()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r7 = r5.localizedTitle()     // Catch: java.lang.Throwable -> L4f
            r6.f13203a = r7     // Catch: java.lang.Throwable -> L4f
            com.apple.android.medialibrary.javanative.medialibrary.query.Range$RangeNative r7 = r5.range()     // Catch: java.lang.Throwable -> L4f
            int r7 = r7.location()     // Catch: java.lang.Throwable -> L4f
            long r7 = (long) r7     // Catch: java.lang.Throwable -> L4f
            r6.f13204b = r7     // Catch: java.lang.Throwable -> L4f
            com.apple.android.medialibrary.javanative.medialibrary.query.Range$RangeNative r7 = r5.range()     // Catch: java.lang.Throwable -> L4f
            int r7 = r7.offset()     // Catch: java.lang.Throwable -> L4f
            long r7 = (long) r7     // Catch: java.lang.Throwable -> L4f
            r6.f13205c = r7     // Catch: java.lang.Throwable -> L4f
            r3.add(r4, r6)     // Catch: java.lang.Throwable -> L4f
            r5.deallocate()     // Catch: java.lang.Throwable -> L4f
            int r4 = r4 + 1
            goto L1c
        L4f:
            r0 = move-exception
            goto L54
        L51:
            r3 = 0
        L52:
            monitor-exit(r9)
            return r3
        L54:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L4f
            throw r0
    }

    @Override // Z6.c
    public synchronized void release() {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.f37829e     // Catch: java.lang.Throwable -> L3e
            if (r0 != 0) goto L55
            r0 = 1
            r4.f37829e = r0     // Catch: java.lang.Throwable -> L3e
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L40
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0     // Catch: java.lang.Throwable -> L3e
            O6.a r0 = r0.f37781j     // Catch: java.lang.Throwable -> L3e
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L3e
            int r1 = r4.hashCode()     // Catch: java.lang.Throwable -> L38
            java.lang.Object r2 = r0.f14777a     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2     // Catch: java.lang.Throwable -> L38
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L38
            boolean r2 = r2.containsKey(r3)     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r0.f14777a     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2     // Catch: java.lang.Throwable -> L38
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L38
            r2.remove(r1)     // Catch: java.lang.Throwable -> L38
            java.lang.Object r1 = r0.f14777a     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1     // Catch: java.lang.Throwable -> L38
            r1.size()     // Catch: java.lang.Throwable -> L38
            goto L3a
        L38:
            r1 = move-exception
            goto L3c
        L3a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            goto L40
        L3c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L38
            throw r1     // Catch: java.lang.Throwable -> L3e
        L3e:
            r0 = move-exception
            goto L57
        L40:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r4.f37826b     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L55
            r0.deallocate()     // Catch: java.lang.Throwable -> L3e
            r0 = 0
            r4.f37826b = r0     // Catch: java.lang.Throwable -> L3e
            com.apple.android.medialibrary.results.m r1 = r4.f37828d     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L55
            android.util.LruCache<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r1 = r1.f37830a     // Catch: java.lang.Throwable -> L3e
            r1.evictAll()     // Catch: java.lang.Throwable -> L3e
            r4.f37828d = r0     // Catch: java.lang.Throwable -> L3e
        L55:
            monitor-exit(r4)
            return
        L57:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3e
            throw r0
    }

    @Override // Z6.c, Z6.f
    public final synchronized void removeObserver(Z6.f.a r3) {
            r2 = this;
            monitor-enter(r2)
            int r3 = r3.hashCode()     // Catch: java.lang.Throwable -> L1b
            java.util.HashMap<java.lang.Integer, Z6.f$a> r0 = r2.f37827c     // Catch: java.lang.Throwable -> L1b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L1d
            java.util.HashMap<java.lang.Integer, Z6.f$a> r0 = r2.f37827c     // Catch: java.lang.Throwable -> L1b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1b
            r0.remove(r3)     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r3 = move-exception
            goto L1f
        L1d:
            monitor-exit(r2)
            return
        L1f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1b
            throw r3
    }
}
