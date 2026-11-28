package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements J6.f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f9219o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.medialibrary.library.a f9222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E6.a f9223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E5.b f9224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public J6.e f9225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef f9226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Xh.b f9227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.util.concurrent.ExecutorService f9228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.concurrent.ExecutorService f9229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> f9230k;
    public java.util.ArrayList<com.apple.android.medialibrary.results.l> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public J6.d f9231m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9232n;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> implements Dh.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J6.q f9233a;

        public a(J6.q r1) {
                r0 = this;
                r0.<init>()
                r0.f9233a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object r8) {
                r7 = this;
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r8 = (com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef) r8
                java.lang.String r0 = "s"
                kotlin.jvm.internal.l.g(r8, r0)
                J6.q r7 = r7.f9233a
                r7.getClass()
                java.lang.Thread r8 = java.lang.Thread.currentThread()
                r8.getName()
                java.util.concurrent.ExecutorService r8 = r7.f9229j
                r8.shutdown()
                java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L26
                r1 = 30
                boolean r0 = r8.awaitTermination(r1, r0)     // Catch: java.lang.InterruptedException -> L26
                if (r0 != 0) goto L30
                r8.shutdownNow()     // Catch: java.lang.InterruptedException -> L26
                goto L30
            L26:
                r8.shutdownNow()
                java.lang.Thread r8 = java.lang.Thread.currentThread()
                r8.interrupt()
            L30:
                J6.d r8 = r7.f9231m
                J6.b r0 = r8.f9179a
                java.util.List<java.lang.String> r1 = r0.f9172a
                int r2 = r1.size()
                java.util.List<java.lang.Long> r3 = r0.f9173b
                int r4 = r3.size()
                java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.f9175d
                int r0 = r0.size()
                int r5 = r3.size()
                if (r5 != r2) goto Lfa
                if (r4 != r0) goto Lfa
                java.util.ListIterator r0 = r3.listIterator()
                r2 = 0
            L53:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L9a
                java.lang.Object r3 = r0.next()
                java.lang.Number r3 = (java.lang.Number) r3
                long r3 = r3.longValue()
                r5 = 0
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 != 0) goto L97
                java.lang.Object r3 = r1.get(r2)
                java.lang.String r3 = (java.lang.String) r3
                java.lang.String r4 = "storeId"
                kotlin.jvm.internal.l.g(r3, r4)
                J6.b r4 = r8.f9179a
                J6.r r4 = r4.f9176e
                long r3 = r4.a(r3)
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 <= 0) goto L8b
                r0.remove()
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                r0.add(r3)
                goto L97
            L8b:
                java.lang.RuntimeException r7 = new java.lang.RuntimeException
                java.lang.String r8 = "We must have a pid by now  "
                java.lang.String r8 = C3.J.b(r3, r8)
                r7.<init>(r8)
                throw r7
            L97:
                int r2 = r2 + 1
                goto L53
            L9a:
                java.util.List<? extends com.apple.android.music.model.CollectionItemView> r0 = I6.E.f7225g
                E5.b r0 = r7.f9224e
                kotlin.jvm.internal.l.d(r0)
                J6.b r8 = r8.f9179a
                java.util.List<java.lang.Long> r5 = r8.f9173b
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r2 = r7.f9226g
                java.lang.String r1 = "playlistSessionSRef"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.android.medialibrary.library.a r3 = r7.f9222c
                java.lang.String r1 = "stateProvider"
                kotlin.jvm.internal.l.g(r3, r1)
                java.lang.String r1 = "persistentIDsToSave"
                kotlin.jvm.internal.l.g(r5, r1)
                java.util.List<com.apple.android.music.model.CollectionItemView> r6 = r8.f9175d
                java.lang.String r8 = "playlistItemsToSave"
                kotlin.jvm.internal.l.g(r6, r8)
                I6.E r1 = new I6.E
                java.lang.Object r8 = r0.f3194a
                java.util.concurrent.atomic.AtomicInteger r8 = (java.util.concurrent.atomic.AtomicInteger) r8
                int r4 = r8.getAndIncrement()
                r1.<init>(r2, r3, r4, r5, r6)
                java.util.concurrent.ExecutorService r8 = I6.V.f7270e
                Oh.o r0 = Wh.a.f25060a
                Oh.d r0 = new Oh.d
                r0.<init>(r8)
                Mh.o r8 = r1.l(r0)
                G6.i r0 = new G6.i
                E6.a r7 = r7.f9223d
                r0.<init>(r1, r7)
                Mh.f r2 = new Mh.f
                r2.<init>(r8, r0)
                G6.h r8 = new G6.h
                r8.<init>(r1, r7)
                Mh.d r0 = new Mh.d
                r0.<init>(r2, r8)
                G6.j r8 = new G6.j
                r8.<init>(r1, r7)
                Mh.g r7 = new Mh.g
                r7.<init>(r0, r8)
                return r7
            Lfa:
                java.lang.RuntimeException r7 = new java.lang.RuntimeException
                java.lang.String r8 = "Trying to save but sizes of ids do not match "
                r7.<init>(r8)
                throw r7
        }
    }

    public q(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r5, com.apple.android.medialibrary.results.l r6, int r7, com.apple.android.medialibrary.library.a r8, E6.a r9, E5.b r10) throws A6.b {
            r4 = this;
            java.lang.String r0 = "library"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "collectionQueryResults"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "operationManager"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "idGenerator"
            kotlin.jvm.internal.l.g(r10, r0)
            r4.<init>()
            J6.e r0 = new J6.e
            r0.<init>()
            r4.f9225f = r0
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            java.lang.String r1 = "newSingleThreadExecutor(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r4.f9228i = r0
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            kotlin.jvm.internal.l.f(r0, r1)
            r4.f9229j = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r4.f9230k = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.l = r0
            J6.d r1 = new J6.d
            r2 = 0
            r1.<init>(r2)
            r4.f9231m = r1
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.COLLECTION
            com.apple.android.medialibrary.results.l$a r3 = r6.f37825a
            if (r3 == r1) goto Ldc
            J6.q.f9219o = r2
            r4.f9220a = r7
            r4.f9222c = r8
            r4.f9223d = r9
            r4.f9224e = r10
            J6.e r7 = new J6.e
            r7.<init>()
            r4.f9225f = r7
            Xh.b r7 = new Xh.b
            r7.<init>()
            r4.f9227h = r7
            r7 = r6
            com.apple.android.medialibrary.results.d r7 = (com.apple.android.medialibrary.results.d) r7
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r8 = r6.m()
            com.apple.android.music.model.CollectionItemView r9 = r7.f37818f
            if (r8 == 0) goto Lc2
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r8 = r6.m()
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r8 = r8.get()
            if (r8 == 0) goto Lc2
            boolean r8 = r9 instanceof com.apple.android.music.model.Playlist
            if (r8 == 0) goto L83
            r8 = r9
            com.apple.android.music.model.Playlist r8 = (com.apple.android.music.model.Playlist) r8
            goto L84
        L83:
            r8 = 0
        L84:
            if (r8 == 0) goto L8b
            boolean r8 = r8.isSmart()
            goto L8c
        L8b:
            r8 = r2
        L8c:
            r4.f9221b = r8
            long r9 = r9.getPersistentId()
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r1 = r6.m()
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef r1 = com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef.create(r1)
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r5 = com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistEditSession.create(r5, r9, r1)
            r4.f9226g = r5
            r0.add(r6)
            boolean r5 = J6.q.f9219o
            if (r5 != 0) goto Lcc
            J6.d r5 = new J6.d
            com.apple.android.medialibrary.results.l r6 = r7.f37819g
            java.lang.String r7 = "null cannot be cast to non-null type com.apple.android.medialibrary.results.SVItemsQueryResults"
            kotlin.jvm.internal.l.e(r6, r7)
            com.apple.android.medialibrary.results.i r6 = (com.apple.android.medialibrary.results.i) r6
            J6.c r7 = J6.c.f9178a
            r9 = 10
            J6.b r6 = r7.a(r6, r9, r8)
            r5.<init>()
            r5.f9179a = r6
            r4.f9231m = r5
            goto Lcc
        Lc2:
            long r6 = r9.getPersistentId()
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r5 = com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistEditSession.create(r5, r6)
            r4.f9226g = r5
        Lcc:
            boolean r5 = J6.q.f9219o
            if (r5 != 0) goto Ld9
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r4 = r4.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r4 = r4.get()
            r4.init()
        Ld9:
            J6.q.f9219o = r2
            return
        Ldc:
            A6.b r4 = new A6.b
            java.lang.String r5 = "Wrong results obj type"
            r4.<init>(r5)
            throw r4
    }

    public static void d(java.lang.String r1) {
            java.lang.String r0 = "playlist session ref is invalid release "
            java.lang.String r1 = r0.concat(r1)
            if (r1 == 0) goto L15
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r0 == 0) goto L15
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.log(r1)
        L15:
            return
    }

    public final void a(java.util.List<? extends com.apple.android.music.model.CollectionItemView> r11, com.apple.android.music.model.CollectionItemView r12) {
            r10 = this;
            r11.size()
            J6.d r0 = r10.f9231m
            J6.b r1 = r0.f9179a
            java.util.List<java.lang.String> r1 = r1.f9172a
            r1.size()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.getName()
            C3.m0 r1 = new C3.m0
            r2 = 1
            r1.<init>(r10, r2, r11)
            java.util.concurrent.ExecutorService r2 = r10.f9229j
            r2.submit(r1)
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            r3 = r11
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r4 = r3.iterator()
        L2f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L81
            java.lang.Object r5 = r4.next()
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            long r6 = r5.getPersistentId()
            java.lang.String r8 = r5.getId()
            if (r8 == 0) goto L5d
            boolean r9 = Gj.A.Q(r8)
            if (r9 != 0) goto L5d
            boolean r8 = r0.a(r8)
            if (r8 == 0) goto L59
            java.lang.Long r5 = java.lang.Long.valueOf(r6)
            r1.add(r5)
            goto L2f
        L59:
            r2.add(r5)
            goto L2f
        L5d:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException
            java.lang.String r11 = r5.getTitle()
            int r12 = r5.getContentType()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Store id is null in pledit session "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r11 = " "
            r0.append(r11)
            r0.append(r12)
            java.lang.String r11 = r0.toString()
            r10.<init>(r11)
            throw r10
        L81:
            r1.size()
            r2.size()
            kotlin.Pair r0 = new kotlin.Pair
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1, r2)
            java.lang.Object r1 = r0.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 <= 0) goto Ld7
            java.util.concurrent.Semaphore r8 = new java.util.concurrent.Semaphore
            r1 = 0
            r8.<init>(r1)
            java.lang.Object r0 = r0.getSecond()
            r7 = r0
            java.util.List r7 = (java.util.List) r7
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r0 = new com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent
            int r1 = r7.size()
            int r2 = r11.size()
            J6.p r4 = new J6.p
            r5 = r10
            r6 = r11
            r9 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.<init>(r1, r2, r4)
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.getName()
            Xh.b r10 = r5.f9227h
            r10.c(r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r10 = r5.f9230k
            r10.postValue(r0)
            r8.acquire()
            return
        Ld7:
            r5 = r10
            r9 = r12
            java.util.Iterator r10 = r3.iterator()
        Ldd:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto Lf2
            java.lang.Object r11 = r10.next()
            com.apple.android.music.model.CollectionItemView r11 = (com.apple.android.music.model.CollectionItemView) r11
            J6.a r12 = new J6.a
            r12.<init>(r11, r9)
            r5.b(r12)
            goto Ldd
        Lf2:
            r5.e()
            return
    }

    @Override // J6.f
    public final void addEntities(com.apple.android.medialibrary.results.l r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.lang.String r0 = "entitySvQueryResults"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.l r0 = new J6.l
            r0.<init>(r1, r2, r3)
            java.util.concurrent.ExecutorService r1 = r1.f9228i
            r1.submit(r0)
            return
    }

    @Override // J6.f
    public final void addEntities(java.util.List<? extends com.apple.android.music.model.CollectionItemView> r3, com.apple.android.music.model.CollectionItemView r4) {
            r2 = this;
            java.lang.String r0 = "collectionItemViewList"
            kotlin.jvm.internal.l.g(r3, r0)
            J6.g r0 = new J6.g
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            java.util.concurrent.ExecutorService r2 = r2.f9228i
            r2.submit(r0)
            return
    }

    @Override // J6.f
    public final void addEntity(M6.d r3, com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr r4) {
            r2 = this;
            java.lang.String r0 = "itemInfo"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "lookupItem"
            kotlin.jvm.internal.l.g(r4, r0)
            J6.m r0 = new J6.m
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            boolean r3 = J6.q.f9219o
            if (r3 != 0) goto L19
            java.util.concurrent.ExecutorService r2 = r2.f9228i
            r2.submit(r0)
        L19:
            r2 = 0
            J6.q.f9219o = r2
            return
    }

    @Override // J6.f
    public final void addEntity(com.apple.android.music.model.CollectionItemView r3, com.apple.android.music.model.CollectionItemView r4) {
            r2 = this;
            java.lang.String r0 = "collectionItemView"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r0.add(r3)
            J6.j r3 = new J6.j
            r1 = 0
            r3.<init>(r2, r0, r4, r1)
            java.util.concurrent.ExecutorService r2 = r2.f9228i
            r2.submit(r3)
            return
    }

    public final void b(J6.a r7) {
            r6 = this;
            J6.e r0 = r6.f9225f
            r0.getClass()
            com.apple.android.music.model.CollectionItemView r5 = r7.b()
            J6.a r6 = new J6.a
            com.apple.android.music.model.CollectionItemView r7 = r7.f9171b
            r6.<init>(r5, r7)
            java.lang.String r1 = r6.a()
            int r6 = r5.getContentType()
            r2 = 1
            if (r6 == r2) goto L2f
            int r6 = r5.getContentType()
            r2 = 2
            if (r6 == r2) goto L2f
            int r6 = r5.getContentType()
            r2 = 36
            if (r6 != r2) goto L2b
            goto L2f
        L2b:
            r5.getContentType()
            return
        L2f:
            long r2 = r5.getPersistentId()
            if (r7 == 0) goto L3b
            java.lang.String r6 = r7.getId()
        L39:
            r4 = r6
            goto L3d
        L3b:
            r6 = 0
            goto L39
        L3d:
            r0.b(r1, r2, r4, r5)
            return
    }

    public final boolean c() {
            r1 = this;
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r1.f9226g
            boolean r0 = r1.isNull()
            if (r0 != 0) goto L10
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // J6.f
    public final void discardActiveSession() {
            r0 = this;
            J6.e r0 = r0.f9225f
            r0.a()
            return
    }

    public final void e() {
            r5 = this;
            J6.e r0 = r5.f9225f
            java.util.LinkedHashMap<java.lang.String, java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView>> r0 = r0.f9181b
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
        L16:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L38
            java.lang.Object r3 = r0.next()
            java.lang.String r4 = "next(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.util.HashMap r3 = (java.util.HashMap) r3
            java.util.Collection r4 = r3.values()
            r1.addAll(r4)
            java.util.Set r3 = r3.keySet()
            java.util.Collection r3 = (java.util.Collection) r3
            r2.addAll(r3)
            goto L16
        L38:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r2, r1)
            java.lang.Object r1 = r0.getFirst()
            java.util.LinkedList r1 = (java.util.LinkedList) r1
            r1.size()
            com.apple.android.medialibrary.playlist.events.c r1 = new com.apple.android.medialibrary.playlist.events.c
            J6.d r2 = r5.f9231m
            J6.b r2 = r2.f9179a
            java.util.List<java.lang.String> r2 = r2.f9172a
            int r2 = r2.size()
            java.lang.Object r0 = r0.getFirst()
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            int r0 = r0.size()
            int r0 = r0 + r2
            r1.<init>(r0)
            Xh.b r0 = r5.f9227h
            r0.c(r1)
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r5 = r5.f9230k
            r5.postValue(r1)
            return
    }

    public final void finalize() throws java.lang.Throwable {
            r0 = this;
            r0.release()
            return
    }

    @Override // J6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r13) {
            r12 = this;
            J6.d r0 = r12.f9231m
            J6.b r1 = r0.f9179a
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r1.f9175d
            int r3 = r2.size()
            r4 = 0
            if (r13 >= r3) goto L14
            java.lang.Object r3 = r2.get(r13)
            if (r3 != 0) goto L64
        L14:
            java.util.List<java.lang.String> r1 = r1.f9172a
            java.lang.Object r1 = r1.get(r13)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = "storeId"
            kotlin.jvm.internal.l.g(r1, r3)
            J6.b r3 = r0.f9179a
            J6.r r3 = r3.f9176e
            long r6 = r3.a(r1)
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 == 0) goto Lb9
            java.util.ArrayList<com.apple.android.medialibrary.results.l> r1 = r12.l
            java.util.Iterator r1 = r1.iterator()
        L33:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lb1
            java.lang.Object r3 = r1.next()
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            int r8 = r3.c(r6)
            r3.getItemCount()
            r9 = -1
            if (r8 <= r9) goto L33
            com.apple.android.music.model.CollectionItemView r3 = r3.getItemAtIndex(r8)
            if (r3 == 0) goto L33
            int r1 = r2.size()
            if (r13 < r1) goto L5d
            J6.b r1 = r0.f9179a
            java.util.List<com.apple.android.music.model.CollectionItemView> r1 = r1.f9175d
            r1.add(r13, r3)
            goto L64
        L5d:
            J6.b r1 = r0.f9179a
            java.util.List<com.apple.android.music.model.CollectionItemView> r1 = r1.f9175d
            r1.set(r13, r3)
        L64:
            java.lang.Object r1 = r2.get(r13)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            boolean r12 = r12.f9221b
            if (r12 != 0) goto La8
            J6.b r12 = r0.f9179a
            java.util.List<java.lang.Long> r3 = r12.f9174c
            int r3 = r3.size()
            if (r13 >= r3) goto L85
            java.util.List<java.lang.Long> r12 = r12.f9174c
            java.lang.Object r12 = r12.get(r13)
            java.lang.Number r12 = (java.lang.Number) r12
            long r12 = r12.longValue()
            goto L86
        L85:
            r12 = r4
        L86:
            int r3 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r3 > 0) goto L9f
            J6.b r12 = r0.f9179a
            long r6 = r12.f9177f
            java.lang.Long r13 = java.lang.Long.valueOf(r6)
            java.util.List<java.lang.Long> r0 = r12.f9174c
            r0.add(r13)
            long r8 = r12.f9177f
            r10 = 1
            long r8 = r8 + r10
            r12.f9177f = r8
            r12 = r6
        L9f:
            int r0 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r0 <= 0) goto La8
            if (r1 == 0) goto La8
            r1.setPlaylistItemPersistentId(r12)
        La8:
            r2.size()
            if (r1 == 0) goto Lb0
            r1.getPlaylistItemPersistentId()
        Lb0:
            return r1
        Lb1:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException
            java.lang.String r13 = "No pid in the original playlist item results!!!!"
            r12.<init>(r13)
            throw r12
        Lb9:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException
            java.lang.String r13 = "Pid cannot be 0 here storeId  "
            java.lang.String r13 = r13.concat(r1)
            r12.<init>(r13)
            throw r12
    }

    @Override // J6.f
    public final int getItemsSizeFromCurrentSession() {
            r3 = this;
            J6.e r3 = r3.f9225f
            java.util.LinkedHashMap<java.lang.String, java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView>> r3 = r3.f9181b
            java.util.Collection r3 = r3.values()
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        Ld:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r3.next()
            java.lang.String r2 = "next(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.util.Set r1 = r1.keySet()
            int r1 = r1.size()
            int r0 = r0 + r1
            goto Ld
        L28:
            return r0
    }

    @Override // J6.f
    public final java.util.List<java.lang.Long> getPlaylistItemsIdsToSave() {
            r0 = this;
            J6.d r0 = r0.f9231m
            J6.b r0 = r0.f9179a
            java.util.List<java.lang.Long> r0 = r0.f9173b
            return r0
    }

    @Override // J6.f
    public final java.lang.String getPlaylistProperty(J6.f.a r7) {
            r6 = this;
            java.lang.String r0 = "propertyType"
            kotlin.jvm.internal.l.g(r7, r0)
            r7.toString()
            boolean r0 = r6.c()
            java.lang.String r1 = ""
            if (r0 == 0) goto L43
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r6 = r6.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r6 = r6.get()
            int r7 = r7.a()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r6 = r6.getPlaylistProperty(r7)
            if (r6 == 0) goto L25
            com.apple.android.mediaservices.javanative.common.Data$DataNative r7 = r6.get()
            goto L26
        L25:
            r7 = 0
        L26:
            if (r7 == 0) goto L42
            com.apple.android.mediaservices.javanative.common.Data$DataNative r7 = r6.get()
            long r2 = r7.getLength()
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L42
            com.apple.android.mediaservices.javanative.common.Data$DataNative r7 = r6.get()
            java.lang.String r7 = r7.toString()
            r6.deallocate()
            return r7
        L42:
            return r1
        L43:
            java.lang.String r6 = "getPlaylistProperty"
            d(r6)
            return r1
    }

    @Override // J6.f
    public final boolean isPlaylistVisible() {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 == 0) goto L11
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r1.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()
            boolean r1 = r1.isPlaylistVisible()
            return r1
        L11:
            java.lang.String r1 = "isPlaylistVisible"
            d(r1)
            r1 = 0
            return r1
    }

    @Override // J6.f
    public final boolean isSaved() {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 == 0) goto L11
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r1.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()
            boolean r1 = r1.isSaved()
            return r1
        L11:
            java.lang.String r1 = "isSaved"
            d(r1)
            r1 = 0
            return r1
    }

    @Override // J6.f
    public final void makePlaylistVisible(boolean r2) {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 == 0) goto L10
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r1.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()
            r1.makePlaylistVisible(r2)
            return
        L10:
            java.lang.String r1 = "makePlaylistVisible"
            d(r1)
            return
    }

    @Override // J6.f
    public final com.apple.android.medialibrary.results.SVMediaError moveItemToIdx(int r3, int r4) {
            r2 = this;
            J6.d r2 = r2.f9231m
            J6.b r2 = r2.f9179a
            int r0 = r3 - r4
            java.lang.Math.abs(r0)
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            r1 = 0
            r0.<init>(r1)
            java.util.List<java.lang.String> r1 = r2.f9172a     // Catch: java.lang.Exception -> L24
            J6.d.b(r3, r4, r1)     // Catch: java.lang.Exception -> L24
            java.util.List<java.lang.Long> r1 = r2.f9173b     // Catch: java.lang.Exception -> L24
            J6.d.b(r3, r4, r1)     // Catch: java.lang.Exception -> L24
            java.util.List<com.apple.android.music.model.CollectionItemView> r1 = r2.f9175d     // Catch: java.lang.Exception -> L24
            J6.d.b(r3, r4, r1)     // Catch: java.lang.Exception -> L24
            java.util.List<java.lang.Long> r2 = r2.f9174c     // Catch: java.lang.Exception -> L24
            J6.d.b(r3, r4, r2)     // Catch: java.lang.Exception -> L24
            return r0
        L24:
            r2 = move-exception
            r2.getMessage()
            com.apple.android.medialibrary.results.SVMediaError r2 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r3 = com.apple.android.medialibrary.results.SVMediaError.a.OutOfBounds
            r2.<init>(r3)
            return r2
    }

    @Override // J6.f
    public final int numOfItems() {
            r0 = this;
            J6.d r0 = r0.f9231m
            J6.b r0 = r0.f9179a
            java.util.List<java.lang.String> r0 = r0.f9172a
            int r0 = r0.size()
            return r0
    }

    @Override // J6.f
    public final long playlistPersistentID() {
            r2 = this;
            boolean r0 = r2.c()
            if (r0 == 0) goto L11
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r2 = r2.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r2 = r2.get()
            long r0 = r2.persistentID()
            return r0
        L11:
            java.lang.String r2 = "playlistPersistentID returning 0 as pid"
            d(r2)
            r0 = 0
            return r0
    }

    @Override // J6.f
    public final void release() {
            r3 = this;
            r0 = 1
            J6.q.f9219o = r0
            boolean r0 = r3.c()
            java.util.concurrent.ExecutorService r1 = r3.f9228i
            if (r0 == 0) goto L15
            J4.Z0 r0 = new J4.Z0
            r2 = 1
            r0.<init>(r3, r2)
            r1.submit(r0)
            goto L1a
        L15:
            java.lang.String r0 = "release"
            d(r0)
        L1a:
            J6.e r0 = r3.f9225f
            r0.a()
            r1.shutdown()
            java.util.concurrent.ExecutorService r3 = r3.f9229j
            boolean r0 = r3.isShutdown()
            if (r0 != 0) goto L2d
            r3.shutdown()
        L2d:
            return
    }

    @Override // J6.f
    public final void removeEntities(com.apple.android.medialibrary.results.l r3, com.apple.android.music.model.CollectionItemView r4) {
            r2 = this;
            java.lang.String r0 = "entitySvQueryResults"
            kotlin.jvm.internal.l.g(r3, r0)
            J6.i r0 = new J6.i
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            java.util.concurrent.ExecutorService r2 = r2.f9228i
            r2.submit(r0)
            return
    }

    @Override // J6.f
    public final void removeEntities(java.util.List<? extends com.apple.android.music.model.CollectionItemView> r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.lang.String r0 = "collectionItemViewList"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.k r0 = new J6.k
            r0.<init>(r1, r2, r3)
            java.util.concurrent.ExecutorService r1 = r1.f9228i
            r1.submit(r0)
            return
    }

    @Override // J6.f
    public final void removeEntity(com.apple.android.music.model.CollectionItemView r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.lang.String r0 = "collectionItemView"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r0.add(r2)
            r1.removeEntities(r0, r3)
            return
    }

    @Override // J6.f
    public final com.apple.android.medialibrary.results.SVMediaError removeItemAtIdx(int r10) {
            r9 = this;
            J6.d r9 = r9.f9231m
            J6.b r9 = r9.f9179a
            java.util.List<java.lang.String> r0 = r9.f9172a
            int r0 = r0.size()
            if (r0 <= r10) goto L6e
            java.util.List<java.lang.Long> r0 = r9.f9173b
            int r1 = r0.size()
            if (r1 <= r10) goto L6e
            java.util.List<java.lang.String> r1 = r9.f9172a
            java.lang.Object r2 = r1.get(r10)
            java.lang.String r2 = (java.lang.String) r2
            J6.r r3 = r9.f9176e
            r3.getClass()
            java.lang.String r4 = "storeId"
            kotlin.jvm.internal.l.g(r2, r4)
            java.util.HashMap<java.lang.String, J6.r$a> r3 = r3.f9234a
            java.lang.Object r4 = r3.get(r2)
            J6.r$a r4 = (J6.r.a) r4
            if (r4 == 0) goto L66
            int r5 = r4.f9236b
            int r5 = r5 + (-1)
            if (r5 < 0) goto L5e
            J6.r$a r6 = new J6.r$a
            long r7 = r4.f9235a
            r6.<init>(r7, r5)
            r3.put(r2, r6)
            r1.remove(r10)
            r0.remove(r10)
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r9.f9175d
            r0.remove(r10)
            java.util.List<java.lang.Long> r9 = r9.f9174c
            int r0 = r9.size()
            if (r0 <= r10) goto L56
            r9.remove(r10)
        L56:
            com.apple.android.medialibrary.results.SVMediaError r9 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r10 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r9.<init>(r10)
            return r9
        L5e:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            java.lang.String r10 = "Counter is below 0"
            r9.<init>(r10)
            throw r9
        L66:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            java.lang.String r10 = "Trying to remove an item that does not exist"
            r9.<init>(r10)
            throw r9
        L6e:
            com.apple.android.medialibrary.results.SVMediaError r9 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r10 = com.apple.android.medialibrary.results.SVMediaError.a.OutOfBounds
            r9.<init>(r10)
            return r9
    }

    @Override // J6.f
    public final p522zh.m<com.apple.android.medialibrary.results.c> save() {
            r3 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            com.apple.android.medialibrary.library.a r0 = r3.f9222c
            boolean r1 = r0.isReady()
            if (r1 == 0) goto L3d
            boolean r1 = r3.f9232n
            if (r1 != 0) goto L3d
            r0 = 1
            r3.f9232n = r0
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r0 = r3.f9226g
            Mh.k r0 = p522zh.m.g(r0)
            java.util.concurrent.ExecutorService r1 = r3.f9228i
            Oh.o r2 = Wh.a.f25060a
            Oh.d r2 = new Oh.d
            r2.<init>(r1)
            Mh.o r0 = r0.l(r2)
            J6.q$a r1 = new J6.q$a
            r1.<init>(r3)
            Mh.i r0 = r0.f(r1)
            J6.n r1 = new J6.n
            r1.<init>(r3)
            Mh.c r3 = new Mh.c
            r3.<init>(r0, r1)
            return r3
        L3d:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "save error, state = "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            boolean r1 = r3.f9232n
            if (r1 == 0) goto L53
            java.lang.String r0 = "save error because there is already a saving playlist task in progress on playlist "
        L53:
            Mh.h r0 = A6.m.a(r0)
            r1 = 0
            r3.f9232n = r1
            return r0
    }

    @Override // J6.f
    public final void saveActiveSession() {
            r12 = this;
            J6.e r0 = r12.f9225f
            java.util.LinkedHashMap<java.lang.String, java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView>> r1 = r0.f9181b
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.LinkedList r3 = new java.util.LinkedList
            r3.<init>()
        L16:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L38
            java.lang.Object r4 = r1.next()
            java.lang.String r5 = "next(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.util.HashMap r4 = (java.util.HashMap) r4
            java.util.Collection r5 = r4.values()
            r2.addAll(r5)
            java.util.Set r4 = r4.keySet()
            java.util.Collection r4 = (java.util.Collection) r4
            r3.addAll(r4)
            goto L16
        L38:
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            J6.r r4 = r0.f9182c
            java.lang.String r5 = "smartItemsDataResult"
            kotlin.jvm.internal.l.g(r4, r5)
            java.util.Iterator r1 = r1.iterator()
            r5 = 0
            r7 = r5
        L50:
            boolean r9 = r1.hasNext()
            if (r9 == 0) goto L66
            java.lang.Object r9 = r1.next()
            java.lang.Number r9 = (java.lang.Number) r9
            long r9 = r9.longValue()
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 <= 0) goto L50
            r7 = r9
            goto L50
        L66:
            J6.d r12 = r12.f9231m
            r12.getClass()
            r3.size()
            r2.size()
            J6.b r12 = r12.f9179a
            java.util.List<java.lang.String> r1 = r12.f9172a
            r1.addAll(r3)
            int r1 = r3.size()
            r7 = 0
        L7d:
            java.util.List<java.lang.Long> r8 = r12.f9173b
            if (r7 >= r1) goto L8b
            java.lang.Long r9 = java.lang.Long.valueOf(r5)
            r8.add(r9)
            int r7 = r7 + 1
            goto L7d
        L8b:
            java.util.Iterator r1 = r3.iterator()
        L8f:
            boolean r3 = r1.hasNext()
            J6.r r5 = r12.f9176e
            if (r3 == 0) goto La6
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            long r6 = r4.a(r3)
            r9 = 1
            r5.b(r9, r3, r6)
            goto L8f
        La6:
            java.util.List<com.apple.android.music.model.CollectionItemView> r1 = r12.f9175d
            r1.addAll(r2)
            java.util.List<java.lang.String> r12 = r12.f9172a
            int r2 = r12.size()
            int r3 = r8.size()
            if (r2 != r3) goto Ld3
            int r2 = r1.size()
            int r3 = r12.size()
            if (r2 != r3) goto Ld3
            r12.size()
            r8.size()
            r1.size()
            java.util.HashMap<java.lang.String, J6.r$a> r12 = r5.f9234a
            r12.size()
            r0.a()
            return
        Ld3:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException
            java.lang.String r0 = "Sizes should be the same in all the collections."
            r12.<init>(r0)
            throw r12
    }

    @Override // J6.f
    public final int sessionID() {
            r0 = this;
            int r0 = r0.f9220a
            return r0
    }

    @Override // J6.f
    public final androidx.lifecycle.H<com.apple.android.medialibrary.playlist.events.f> sessionLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r0 = r0.f9230k
            return r0
    }

    @Override // J6.f
    public final J6.e sessionRegistry() {
            r0 = this;
            J6.e r0 = r0.f9225f
            return r0
    }

    @Override // J6.f
    public final J6.f.b sessionType() {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 == 0) goto L1c
            J6.f$b$a r0 = J6.f.b.Companion
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r1.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()
            int r1 = r1.sessionType()
            r0.getClass()
            J6.f$b[] r0 = J6.f.b.a()
            r1 = r0[r1]
            return r1
        L1c:
            java.lang.String r1 = "sessionType"
            d(r1)
            J6.f$b r1 = J6.f.b.CREATE_PLIST_SESSION
            return r1
    }

    @Override // J6.f
    public final com.apple.android.medialibrary.results.SVMediaError setPlaylistProperty(J6.f.a r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "propertyType"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r0.<init>(r1)
            if (r4 == 0) goto L45
            boolean r1 = r2.c()
            if (r1 == 0) goto L40
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            byte[] r4 = r4.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            int r0 = r4.length
            r1 = 1
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r4 = com.apple.android.mediaservices.javanative.common.Data.DataPtr.create(r4, r0, r1)
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r2 = r2.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r2 = r2.get()
            int r3 = r3.a()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r2 = r2.setPlaylistProperty(r3, r4)
            r4.deallocate()
            com.apple.android.medialibrary.results.SVMediaError r3 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r2.errorCode()
            r3.<init>(r2)
            return r3
        L40:
            java.lang.String r2 = "setPlaylistProperty"
            d(r2)
        L45:
            return r0
    }

    @Override // J6.f
    public final boolean wasChanged() {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 == 0) goto L11
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r1.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()
            boolean r1 = r1.wasChanged()
            return r1
        L11:
            java.lang.String r1 = "wasChanged"
            d(r1)
            r1 = 0
            return r1
    }
}
