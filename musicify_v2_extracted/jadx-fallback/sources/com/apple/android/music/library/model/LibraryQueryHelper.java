package com.apple.android.music.library.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryQueryHelper {
    private static final java.lang.String TAG = "LibraryQueryHelper";
    private com.apple.android.music.library.model.LibraryState currentLibraryState;
    private final boolean isDownloadedMusicMode;
    private final boolean isInLibraryItemsOnly;

    /* JADX INFO: renamed from: com.apple.android.music.library.model.LibraryQueryHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public class AnonymousClass1 implements Dh.g<java.lang.Integer, zk.a<java.lang.Boolean>> {
        final /* synthetic */ com.apple.android.music.library.model.LibraryQueryHelper this$0;
        final /* synthetic */ boolean val$isDownloadedMode;
        final /* synthetic */ java.util.List val$sectionsToCheck;

        public AnonymousClass1(com.apple.android.music.library.model.LibraryQueryHelper r1, java.util.List r2, boolean r3) {
                r0 = this;
                r0.this$0 = r1
                r0.val$sectionsToCheck = r2
                r0.val$isDownloadedMode = r3
                r0.<init>()
                return
        }

        public static /* synthetic */ java.lang.Boolean a(com.apple.android.music.library.model.LibrarySections r0, java.lang.Throwable r1) {
                java.lang.Boolean r0 = lambda$apply$0(r0, r1)
                return r0
        }

        private static /* synthetic */ java.lang.Boolean lambda$apply$0(com.apple.android.music.library.model.LibrarySections r0, java.lang.Throwable r1) throws java.lang.Throwable {
                java.util.Objects.toString(r0)
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                return r0
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public /* bridge */ /* synthetic */ zk.a<java.lang.Boolean> mo3apply(java.lang.Integer r1) throws java.lang.Throwable {
                r0 = this;
                java.lang.Integer r1 = (java.lang.Integer) r1
                zk.a r0 = r0.apply2(r1)
                return r0
        }

        /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
        public zk.a<java.lang.Boolean> apply2(java.lang.Integer r2) throws java.lang.Exception {
                r1 = this;
                java.util.List r0 = r1.val$sectionsToCheck
                int r2 = r2.intValue()
                java.lang.Object r2 = r0.get(r2)
                com.apple.android.music.library.model.LibrarySections r2 = (com.apple.android.music.library.model.LibrarySections) r2
                boolean r1 = r1.val$isDownloadedMode
                N6.h$a r1 = com.apple.android.music.library.model.LibraryQueryHelper.d(r2, r1)
                com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
                if (r0 != 0) goto L32
                java.util.Objects.toString(r2)
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                Mh.k r1 = p522zh.m.g(r1)
                boolean r2 = r1 instanceof Gh.a
                if (r2 == 0) goto L2c
                Gh.a r1 = (Gh.a) r1
                Ih.v r1 = r1.c()
                return r1
            L2c:
                Mh.p r2 = new Mh.p
                r2.<init>(r1)
                return r2
            L32:
                N6.g r1 = r1.a()
                com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
                zh.m r1 = r0.p(r1)
                Oh.f r0 = Wh.a.f25062c
                Mh.o r1 = r1.l(r0)
                com.apple.android.music.library.model.b r0 = new com.apple.android.music.library.model.b
                r0.<init>(r2)
                Mh.n r2 = new Mh.n
                r2.<init>(r1, r0)
                boolean r1 = r2 instanceof Gh.a
                if (r1 == 0) goto L57
                Gh.a r2 = (Gh.a) r2
                Ih.v r1 = r2.c()
                return r1
            L57:
                Mh.p r1 = new Mh.p
                r1.<init>(r2)
                return r1
        }
    }


    /* JADX INFO: renamed from: com.apple.android.music.library.model.LibraryQueryHelper$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$library$model$LibrarySections = null;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$library$model$LibraryState = null;

        static {
                com.apple.android.music.library.model.LibraryState[] r0 = com.apple.android.music.library.model.LibraryState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState = r0
                r1 = 1
                com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                r2 = 3
                int[] r3 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES     // Catch: java.lang.NoSuchFieldError -> L28
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                r3 = 4
                int[] r4 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.library.model.LibraryState r5 = com.apple.android.music.library.model.LibraryState.NORMAL     // Catch: java.lang.NoSuchFieldError -> L33
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r4[r5] = r3     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                r4 = 5
                int[] r5 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState     // Catch: java.lang.NoSuchFieldError -> L3e
                com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS     // Catch: java.lang.NoSuchFieldError -> L3e
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r5[r6] = r4     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                r5 = 6
                int[] r6 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState     // Catch: java.lang.NoSuchFieldError -> L49
                com.apple.android.music.library.model.LibraryState r7 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC     // Catch: java.lang.NoSuchFieldError -> L49
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r6[r7] = r5     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                com.apple.android.music.library.model.LibrarySections[] r6 = com.apple.android.music.library.model.LibrarySections.values()
                int r6 = r6.length
                int[] r6 = new int[r6]
                com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections = r6
                com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU     // Catch: java.lang.NoSuchFieldError -> L5a
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r6[r7] = r1     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                int[] r1 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections     // Catch: java.lang.NoSuchFieldError -> L64
                com.apple.android.music.library.model.LibrarySections r6 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS     // Catch: java.lang.NoSuchFieldError -> L64
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r1[r6] = r0     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections     // Catch: java.lang.NoSuchFieldError -> L6e
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ALBUMS     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections     // Catch: java.lang.NoSuchFieldError -> L78
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ARTISTS     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections     // Catch: java.lang.NoSuchFieldError -> L82
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPILATIONS     // Catch: java.lang.NoSuchFieldError -> L82
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L82
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L82
            L82:
                int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections     // Catch: java.lang.NoSuchFieldError -> L8c
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SONGS     // Catch: java.lang.NoSuchFieldError -> L8c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8c
                r0[r1] = r5     // Catch: java.lang.NoSuchFieldError -> L8c
            L8c:
                int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections     // Catch: java.lang.NoSuchFieldError -> L97
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS     // Catch: java.lang.NoSuchFieldError -> L97
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L97
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L97
            L97:
                int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections     // Catch: java.lang.NoSuchFieldError -> La3
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.GENRES     // Catch: java.lang.NoSuchFieldError -> La3
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La3
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La3
            La3:
                int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections     // Catch: java.lang.NoSuchFieldError -> Laf
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPOSERS     // Catch: java.lang.NoSuchFieldError -> Laf
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Laf
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Laf
            Laf:
                int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections     // Catch: java.lang.NoSuchFieldError -> Lbb
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SHOWS     // Catch: java.lang.NoSuchFieldError -> Lbb
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lbb
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lbb
            Lbb:
                int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections     // Catch: java.lang.NoSuchFieldError -> Lc7
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED     // Catch: java.lang.NoSuchFieldError -> Lc7
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc7
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lc7
            Lc7:
                return
        }
    }

    public LibraryQueryHelper(boolean r2) {
            r1 = this;
            r1.<init>()
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.NORMAL
            r1.currentLibraryState = r0
            r1.isDownloadedMusicMode = r2
            r2 = 1
            r1.isInLibraryItemsOnly = r2
            return
    }

    public LibraryQueryHelper(boolean r2, boolean r3) {
            r1 = this;
            r1.<init>()
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.NORMAL
            r1.currentLibraryState = r0
            r1.isDownloadedMusicMode = r2
            r1.isInLibraryItemsOnly = r3
            return
    }

    public static /* synthetic */ java.lang.Boolean a(java.lang.Boolean r0, java.lang.Boolean r1) {
            java.lang.Boolean r0 = lambda$isLibraryEmpty$0(r0, r1)
            return r0
    }

    private static void addLibraryAndMoviesRestrictions(N6.h.a r5) {
            N6.d r0 = new N6.d
            r0.<init>()
            int r1 = getLibraryMoviesCurrentSettingRatingLevel()     // Catch: A6.b -> L32
            java.lang.String r2 = "Illegal tvShows rank"
            if (r1 < 0) goto L2c
            r3 = 1000(0x3e8, float:1.401E-42)
            if (r1 > r3) goto L2c
            com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r4 = r0.f13147a     // Catch: A6.b -> L32
            r4.setRestrictedMoviesRank(r1)     // Catch: A6.b -> L32
            int r1 = getLibraryShowsCurrentSettingRatingLevel()     // Catch: A6.b -> L32
            if (r1 < 0) goto L26
            if (r1 > r3) goto L26
            com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r2 = r0.f13147a     // Catch: A6.b -> L32
            r2.setRestrictedTVShowsRank(r1)     // Catch: A6.b -> L32
            r5.f13180e = r0     // Catch: A6.b -> L32
            return
        L26:
            A6.b r5 = new A6.b     // Catch: A6.b -> L32
            r5.<init>(r2)     // Catch: A6.b -> L32
            throw r5     // Catch: A6.b -> L32
        L2c:
            A6.b r5 = new A6.b     // Catch: A6.b -> L32
            r5.<init>(r2)     // Catch: A6.b -> L32
            throw r5     // Catch: A6.b -> L32
        L32:
            return
    }

    private static void addLibraryMovieRatingsParams(N6.h.a r3) {
            N6.d r0 = new N6.d
            r0.<init>()
            int r1 = getLibraryMoviesCurrentSettingRatingLevel()     // Catch: A6.b -> L1d
            if (r1 < 0) goto L15
            r2 = 1000(0x3e8, float:1.401E-42)
            if (r1 > r2) goto L15
            com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r2 = r0.f13147a     // Catch: A6.b -> L1d
            r2.setRestrictedMoviesRank(r1)     // Catch: A6.b -> L1d
            goto L1d
        L15:
            A6.b r1 = new A6.b     // Catch: A6.b -> L1d
            java.lang.String r2 = "Illegal tvShows rank"
            r1.<init>(r2)     // Catch: A6.b -> L1d
            throw r1     // Catch: A6.b -> L1d
        L1d:
            r3.f13180e = r0
            return
    }

    private void addLibrarySectionIfNotAdded(java.util.List<com.apple.android.music.library.model.LibrarySections> r1, com.apple.android.music.library.model.LibrarySections r2) {
            r0 = this;
            if (r1 == 0) goto Le
            if (r2 != 0) goto L5
            goto Le
        L5:
            boolean r0 = r1.contains(r2)
            if (r0 != 0) goto Le
            r1.add(r2)
        Le:
            return
    }

    private static void addLibraryShowsRatingsParams(N6.h.a r3) {
            N6.d r0 = new N6.d
            r0.<init>()
            int r1 = getLibraryShowsCurrentSettingRatingLevel()     // Catch: A6.b -> L1d
            if (r1 < 0) goto L15
            r2 = 1000(0x3e8, float:1.401E-42)
            if (r1 > r2) goto L15
            com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r2 = r0.f13147a     // Catch: A6.b -> L1d
            r2.setRestrictedTVShowsRank(r1)     // Catch: A6.b -> L1d
            goto L1d
        L15:
            A6.b r1 = new A6.b     // Catch: A6.b -> L1d
            java.lang.String r2 = "Illegal tvShows rank"
            r1.<init>(r2)     // Catch: A6.b -> L1d
            throw r1     // Catch: A6.b -> L1d
        L1d:
            r3.f13180e = r0
            return
    }

    public static /* synthetic */ java.lang.Boolean b(java.lang.Boolean r0, java.lang.Boolean r1) {
            java.lang.Boolean r0 = lambda$isRecentlyAddedEmpty$1(r0, r1)
            return r0
    }

    public static /* synthetic */ java.util.List c(com.apple.android.music.library.model.LibraryQueryHelper r0, java.util.List r1, boolean r2, com.apple.android.music.library.model.LibraryState r3, java.util.List r4) {
            java.util.List r0 = r0.lambda$getFunctionToMap$2(r1, r2, r3, r4)
            return r0
    }

    private p522zh.m<java.util.List<com.apple.android.music.library.model.LibrarySections>> checkAndRemoveEmptySections(boolean r4, java.util.List<com.apple.android.music.library.model.LibrarySections> r5, java.util.List<com.apple.android.music.library.model.LibrarySections> r6) {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L9:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r6.next()
            com.apple.android.music.library.model.LibrarySections r1 = (com.apple.android.music.library.model.LibrarySections) r1
            boolean r2 = r5.contains(r1)
            if (r2 == 0) goto L9
            r0.add(r1)
            goto L9
        L1f:
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L2a
            Mh.k r3 = p522zh.m.g(r5)
            return r3
        L2a:
            zh.m r4 = r3.getLibraryNonEmptySectionsSingle(r0, r4)
            com.apple.android.music.library.model.LibraryQueryHelper$2 r6 = new com.apple.android.music.library.model.LibraryQueryHelper$2
            r6.<init>(r3, r5, r0)
            Mh.l r3 = r4.h(r6)
            return r3
    }

    public static /* bridge */ /* synthetic */ N6.h.a d(com.apple.android.music.library.model.LibrarySections r2, boolean r3) {
            r0 = 0
            r1 = 1
            N6.h$a r2 = populateDownloadedQueryParams(r2, r3, r0, r1, r0)
            return r2
    }

    private p522zh.m<java.util.List<com.apple.android.music.library.model.LibrarySections>> doEmptyCheckIfNeeded(java.util.List<com.apple.android.music.library.model.LibrarySections> r5, com.apple.android.music.library.model.LibraryState r6) {
            r4 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            r1 = 1
            if (r0 == 0) goto Lc
            boolean r0 = r0.isVideoSupported()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r6 == r2) goto L17
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r6 != r2) goto L16
            goto L17
        L16:
            r1 = 0
        L17:
            int[] r2 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState
            int r3 = r6.ordinal()
            r2 = r2[r3]
            r3 = 3
            if (r2 == r3) goto L3e
            r3 = 4
            if (r2 == r3) goto L35
            r3 = 5
            if (r2 == r3) goto L35
            zh.m r1 = r4.getLibraryNonEmptySectionsSingle(r5, r1)
            Dh.g r4 = r4.getFunctionToMap(r0, r5, r6)
            Mh.l r4 = r1.h(r4)
            return r4
        L35:
            java.util.List r6 = r4.getLibrarySectionsToRemoveIfEmpty(r0)
            zh.m r4 = r4.checkAndRemoveEmptySections(r1, r5, r6)
            return r4
        L3e:
            if (r0 == 0) goto L45
            Mh.k r4 = p522zh.m.g(r5)
            return r4
        L45:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.SHOWS
            r6.add(r0)
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            r6.add(r0)
            zh.m r4 = r4.checkAndRemoveEmptySections(r1, r5, r6)
            return r4
    }

    public static int getDefaultSortPreferenceForSection(com.apple.android.music.library.model.LibrarySections r1) {
            int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L15
            r0 = 2
            if (r1 == r0) goto L15
            Oa.d r1 = Oa.d.BY_TITLE
            int r1 = r1.getPosition()
            return r1
        L15:
            Oa.d r1 = Oa.d.BY_PLAYLIST_TYPE
            int r1 = r1.getPosition()
            return r1
    }

    private Dh.g<java.util.List<java.lang.Boolean>, java.util.List<com.apple.android.music.library.model.LibrarySections>> getFunctionToMap(boolean r2, java.util.List<com.apple.android.music.library.model.LibrarySections> r3, com.apple.android.music.library.model.LibraryState r4) {
            r1 = this;
            com.apple.android.music.library.model.a r0 = new com.apple.android.music.library.model.a
            r0.<init>(r1, r3, r2, r4)
            return r0
    }

    public static int getLibraryMoviesCurrentSettingRatingLevel() {
            ja.L0 r0 = p202ja.L0.f60507a
            ja.E0 r0 = p202ja.L0.a()
            O2.e$a<java.lang.String> r1 = p202ja.L0.f60512f
            java.lang.String r2 = ""
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Integer r0 = Gj.v.q(r0)
            if (r0 == 0) goto L1b
            int r0 = r0.intValue()
            return r0
        L1b:
            r0 = 900(0x384, float:1.261E-42)
            return r0
    }

    private p522zh.m<com.apple.android.medialibrary.results.l> getLibraryPins(com.apple.android.music.library.model.LibraryState r3) {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r2 = "MediaLibraryImp instance null!!"
            Mh.h r2 = A6.m.a(r2)
            return r2
        Ld:
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r3 != r1) goto L1f
            r2 = 1
            r3 = 0
            com.apple.android.medialibrary.results.i r2 = com.apple.android.medialibrary.results.i.o(r3, r2, r3)
            r2.release()
            Mh.k r2 = p522zh.m.g(r2)
            return r2
        L1f:
            boolean r2 = r2.isDownloadedMusicMode
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r2 = r0.l0(r2)
            return r2
    }

    private p522zh.m<com.apple.android.medialibrary.results.l> getLibraryRecentlyAddedOrDownloaded(com.apple.android.music.library.model.LibraryState r4, boolean r5) {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r3 = "MediaLibraryImp instance null!!"
            Mh.h r3 = A6.m.a(r3)
            return r3
        Ld:
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            r2 = 1
            if (r4 != r1) goto L1f
            r3 = 0
            com.apple.android.medialibrary.results.i r3 = com.apple.android.medialibrary.results.i.o(r3, r2, r3)
            r3.release()
            Mh.k r3 = p522zh.m.g(r3)
            return r3
        L1f:
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            if (r4 == r1) goto L29
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r4 != r1) goto L28
            goto L29
        L28:
            r2 = 0
        L29:
            boolean r3 = r3.isDownloadedMusicMode
            java.util.HashMap r3 = getRecentlyAddedOrDownloadedQueryParams(r2, r5, r3, r4)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r3 = r0.j(r3)
            return r3
    }

    public static N6.l getLibrarySectionSortDescriptor(com.apple.android.music.library.model.LibrarySections r4) {
            N6.l$a r0 = N6.l.a.NONE
            N6.l r1 = N6.l.a(r0)
            int r2 = p202ja.Y.h(r4)
            r3 = -1
            if (r2 != r3) goto L11
            int r2 = getDefaultSortPreferenceForSection(r4)
        L11:
            Oa.d r4 = Oa.d.BY_TITLE
            int r4 = r4.getPosition()
            if (r2 != r4) goto L20
            N6.l$a r4 = N6.l.a.BY_TITLE
            N6.l r4 = N6.l.a(r4)
            return r4
        L20:
            Oa.d r4 = Oa.d.BY_ARTIST
            int r4 = r4.getPosition()
            if (r2 != r4) goto L32
            N6.l$a r4 = N6.l.a.BY_ARTIST_NAME
            N6.l$b r0 = N6.l.b.ASCENDING_ORDER
            N6.l r1 = new N6.l
            r1.<init>(r4, r0)
            return r1
        L32:
            Oa.d r4 = Oa.d.BY_PLAYLIST_TYPE
            int r4 = r4.getPosition()
            if (r2 != r4) goto L3f
            N6.l r4 = N6.l.a(r0)
            return r4
        L3f:
            Oa.d r4 = Oa.d.BY_OLDEST_FIRST
            int r4 = r4.getPosition()
            if (r2 != r4) goto L51
            N6.l$a r4 = N6.l.a.BY_DATE_RELEASED
            N6.l$b r0 = N6.l.b.ASCENDING_ORDER
            N6.l r1 = new N6.l
            r1.<init>(r4, r0)
            return r1
        L51:
            Oa.d r4 = Oa.d.BY_NEWEST_FIRST
            int r4 = r4.getPosition()
            if (r2 != r4) goto L63
            N6.l$a r4 = N6.l.a.BY_DATE_RELEASED
            N6.l$b r0 = N6.l.b.DESCENDING_ORDER
            N6.l r1 = new N6.l
            r1.<init>(r4, r0)
            return r1
        L63:
            Oa.d r4 = Oa.d.BY_RECENTLY_ADDED
            int r4 = r4.getPosition()
            if (r2 != r4) goto L75
            N6.l$a r4 = N6.l.a.BY_DATE_ADDED
            N6.l$b r0 = N6.l.b.DESCENDING_ORDER
            N6.l r1 = new N6.l
            r1.<init>(r4, r0)
            return r1
        L75:
            Oa.d r4 = Oa.d.BY_RECENTLY_PLAYED
            int r4 = r4.getPosition()
            if (r2 != r4) goto L87
            N6.l$a r4 = N6.l.a.BY_DATE_PLAYED
            N6.l$b r0 = N6.l.b.DESCENDING_ORDER
            N6.l r1 = new N6.l
            r1.<init>(r4, r0)
            return r1
        L87:
            Oa.d r4 = Oa.d.BY_RECENTLY_DOWNLOADED
            int r4 = r4.getPosition()
            if (r2 != r4) goto L99
            N6.l$a r4 = N6.l.a.BY_RECENTLY_DOWNLOADED
            N6.l$b r0 = N6.l.b.DESCENDING_ORDER
            N6.l r1 = new N6.l
            r1.<init>(r4, r0)
            return r1
        L99:
            Oa.d r4 = Oa.d.BY_RECENTLY_UPDATED
            int r4 = r4.getPosition()
            if (r2 != r4) goto Laa
            N6.l$a r4 = N6.l.a.BY_DATE_MODIFIED
            N6.l$b r0 = N6.l.b.DESCENDING_ORDER
            N6.l r1 = new N6.l
            r1.<init>(r4, r0)
        Laa:
            return r1
    }

    public static int getLibraryShowsCurrentSettingRatingLevel() {
            ja.L0 r0 = p202ja.L0.f60507a
            ja.E0 r0 = p202ja.L0.a()
            O2.e$a<java.lang.String> r1 = p202ja.L0.f60513g
            java.lang.String r2 = ""
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Integer r0 = Gj.v.q(r0)
            if (r0 == 0) goto L1b
            int r0 = r0.intValue()
            return r0
        L1b:
            r0 = 900(0x384, float:1.261E-42)
            return r0
    }

    private static java.util.HashMap<com.apple.android.medialibrary.library.MediaLibrary.e, N6.g> getRecentlyAddedOrDownloadedQueryParams(boolean r5, boolean r6, boolean r7, com.apple.android.music.library.model.LibraryState r8) {
            N6.a$b r0 = new N6.a$b
            r0.<init>()
            N6.a$a r1 = N6.a.EnumC0127a.ALBUM
            r0.b(r1)
            N6.a$a r1 = N6.a.EnumC0127a.COMPILATION
            r0.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.e(r1)
            N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
            r0.c(r1)
            if (r5 != 0) goto L25
            N6.g$c r5 = N6.g.c.MediaTypeMovie
            r0.c(r5)
            N6.g$c r5 = N6.g.c.MediaTypeTVShow
            r0.c(r5)
        L25:
            N6.j r5 = new N6.j
            r1 = 66
            r5.<init>(r1)
            r0.f13177b = r5
            addLibraryAndMoviesRestrictions(r0)
            if (r6 == 0) goto L36
            N6.l$a r5 = N6.l.a.BY_RECENTLY_ADDED
            goto L38
        L36:
            N6.l$a r5 = N6.l.a.BY_RECENTLY_DOWNLOADED
        L38:
            N6.l$b r2 = N6.l.b.DESCENDING_ORDER
            N6.l r3 = new N6.l
            r3.<init>(r5, r2)
            r0.f13176a = r3
            if (r7 == 0) goto L46
            N6.g$a r5 = N6.g.a.Downloaded
            goto L48
        L46:
            N6.g$a r5 = N6.g.a.None
        L48:
            r0.f13138o = r5
            addLibraryAndMoviesRestrictions(r0)
            N6.i$a r5 = new N6.i$a
            r5.<init>()
            if (r6 == 0) goto L57
            N6.l$a r3 = N6.l.a.BY_RECENTLY_ADDED
            goto L59
        L57:
            N6.l$a r3 = N6.l.a.BY_RECENTLY_DOWNLOADED
        L59:
            N6.l r4 = new N6.l
            r4.<init>(r3, r2)
            r5.f13176a = r4
            N6.j r2 = new N6.j
            r2.<init>(r1)
            r5.f13177b = r2
            if (r7 == 0) goto L6c
            N6.g$a r7 = N6.g.a.Downloaded
            goto L6e
        L6c:
            N6.g$a r7 = N6.g.a.None
        L6e:
            r5.f13178c = r7
            r7 = 1
            r5.f13197p = r7
            r5.f13195n = r7
            if (r6 != 0) goto L81
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            if (r8 == r6) goto L81
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r8 != r6) goto L80
            goto L81
        L80:
            r7 = 0
        L81:
            r5.f13199r = r7
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            com.apple.android.medialibrary.library.MediaLibrary$e r7 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            N6.g r8 = r0.a()
            r6.put(r7, r8)
            com.apple.android.medialibrary.library.MediaLibrary$e r7 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            N6.g r5 = r5.a()
            r6.put(r7, r5)
            return r6
    }

    public static p522zh.m<java.lang.Boolean> isEmptyCollaborationPlaylists() {
            N6.i$a r0 = new N6.i$a
            r0.<init>()
            N6.g$a r1 = N6.g.a.None
            r0.f13178c = r1
            N6.i$b r1 = N6.i.b.COLLABORATIVE_PLAYLISTS
            r0.b(r1)
            r1 = 0
            r0.f13199r = r1
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 != 0) goto L1e
            java.lang.String r0 = "MediaLibrary instance null"
            Mh.h r0 = A6.m.a(r0)
            return r0
        L1e:
            N6.g r0 = r0.a()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            zh.m r0 = r1.p(r0)
            return r0
    }

    public static p522zh.m<java.lang.Boolean> isEntityEmpty(com.apple.android.music.library.model.LibrarySections r1, boolean r2) {
            java.util.Objects.toString(r1)
            r0 = 0
            zh.m r1 = isEntityEmpty(r1, r2, r0, r0, r0)
            return r1
    }

    public static p522zh.m<java.lang.Boolean> isEntityEmpty(com.apple.android.music.library.model.LibrarySections r1, boolean r2, boolean r3, boolean r4, boolean r5) {
            r0 = 1
            N6.h$a r1 = populateDownloadedQueryParams(r1, r2, r3, r0, r5)
            boolean r2 = r1 instanceof N6.i.a
            if (r2 == 0) goto Le
            r2 = r1
            N6.i$a r2 = (N6.i.a) r2
            r2.f13199r = r4
        Le:
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 != 0) goto L1b
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        L1b:
            N6.g r1 = r1.a()
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            zh.m r1 = r2.p(r1)
            return r1
    }

    public static p522zh.m<java.lang.Boolean> isLibraryEmpty(boolean r4, com.apple.android.music.library.model.LibraryState r5) {
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            r1 = 1
            r2 = 0
            if (r5 == r0) goto Ld
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r5 != r0) goto Lb
            goto Ld
        Lb:
            r0 = r2
            goto Le
        Ld:
            r0 = r1
        Le:
            N6.h$a r4 = populateItemQueryParams(r4, r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L1f
            java.lang.String r4 = "MediaLibrary instance null"
            Mh.h r4 = A6.m.a(r4)
            return r4
        L1f:
            N6.g r4 = r4.a()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r4 = r0.p(r4)
            zh.l r0 = p502yh.a.a()
            Mh.m r4 = r4.i(r0)
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r5 != r3) goto L38
            goto L39
        L38:
            r1 = r2
        L39:
            zh.m r5 = isEntityEmpty(r0, r1)
            zh.l r0 = p502yh.a.a()
            Mh.m r5 = r5.i(r0)
            J3.H r0 = new J3.H
            r0.<init>()
            zh.m r4 = p522zh.m.m(r4, r5, r0)
            return r4
    }

    public static p522zh.m<java.lang.Boolean> isRecentlyAddedEmpty() {
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            r1 = 1
            r2 = 0
            java.util.HashMap r0 = getRecentlyAddedOrDownloadedQueryParams(r1, r1, r2, r0)
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            java.lang.Object r1 = r0.get(r1)
            N6.g r1 = (N6.g) r1
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 != 0) goto L1d
            java.lang.String r0 = "MediaLibrary instance null"
            Mh.h r0 = A6.m.a(r0)
            return r0
        L1d:
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            zh.m r1 = r2.p(r1)
            com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            java.lang.Object r0 = r0.get(r3)
            N6.g r0 = (N6.g) r0
            zh.m r0 = r2.p(r0)
            J3.G r2 = new J3.G
            r3 = 5
            r2.<init>(r3)
            zh.m r0 = p522zh.m.m(r0, r1, r2)
            return r0
    }

    private boolean isShowsRestrictedInSettings() {
            r0 = this;
            int r0 = getLibraryMoviesCurrentSettingRatingLevel()
            if (r0 != 0) goto Le
            int r0 = getLibraryShowsCurrentSettingRatingLevel()
            if (r0 != 0) goto Le
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    private /* synthetic */ java.util.List lambda$getFunctionToMap$2(java.util.List r5, boolean r6, com.apple.android.music.library.model.LibraryState r7, java.util.List r8) throws java.lang.Throwable {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.size()
            r0.<init>(r1)
            r1 = 0
        La:
            int r2 = r8.size()
            if (r1 >= r2) goto L45
            java.lang.Object r2 = r5.get(r1)
            com.apple.android.music.library.model.LibrarySections r2 = (com.apple.android.music.library.model.LibrarySections) r2
            java.lang.Object r3 = r8.get(r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r4.skipVideoForStoreFront(r6, r2, r3)
            if (r2 == 0) goto L23
            goto L42
        L23:
            java.lang.Object r2 = r5.get(r1)
            com.apple.android.music.library.model.LibrarySections r2 = (com.apple.android.music.library.model.LibrarySections) r2
            java.lang.Object r3 = r8.get(r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            boolean r2 = r4.showSectionForMode(r7, r2, r3)
            if (r2 == 0) goto L42
            java.lang.Object r2 = r5.get(r1)
            com.apple.android.music.library.model.LibrarySections r2 = (com.apple.android.music.library.model.LibrarySections) r2
            r0.add(r2)
        L42:
            int r1 = r1 + 1
            goto La
        L45:
            return r0
    }

    private static /* synthetic */ java.lang.Boolean lambda$isLibraryEmpty$0(java.lang.Boolean r1, java.lang.Boolean r2) throws java.lang.Throwable {
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L7
            return r2
        L7:
            return r1
    }

    private static /* synthetic */ java.lang.Boolean lambda$isRecentlyAddedEmpty$1(java.lang.Boolean r0, java.lang.Boolean r1) throws java.lang.Throwable {
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Le
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    private static N6.h.a populateDownloadedQueryParams(com.apple.android.music.library.model.LibrarySections r3, boolean r4, boolean r5, boolean r6, boolean r7) {
            r0 = 1
            r1 = 0
            if (r4 != 0) goto Lf
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto Ld
            goto Lf
        Ld:
            r4 = r1
            goto L10
        Lf:
            r4 = r0
        L10:
            int[] r2 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections
            int r3 = r3.ordinal()
            r3 = r2[r3]
            switch(r3) {
                case 1: goto Lec;
                case 2: goto Ld9;
                case 3: goto Lbf;
                case 4: goto La8;
                case 5: goto L97;
                case 6: goto L83;
                case 7: goto L6f;
                case 8: goto L60;
                case 9: goto L51;
                case 10: goto L35;
                default: goto L1b;
            }
        L1b:
            N6.f$a r3 = new N6.f$a
            r3.<init>()
            if (r5 != 0) goto L2c
            N6.g$c r5 = N6.g.c.MediaTypeMovie
            r3.b(r5)
            N6.g$c r5 = N6.g.c.MediaTypeTVShow
            r3.b(r5)
        L2c:
            N6.g$a r5 = N6.g.a.Downloaded
            r3.f13178c = r5
            if (r4 == 0) goto L34
            r3.f13181f = r1
        L34:
            return r3
        L35:
            N6.f$a r3 = new N6.f$a
            r3.<init>()
            N6.g$c r5 = N6.g.c.MediaTypeTVShow
            r3.c(r5)
            N6.g$c r5 = N6.g.c.MediaTypeMovie
            r3.b(r5)
            addLibraryAndMoviesRestrictions(r3)
            if (r4 == 0) goto L4c
            N6.g$a r4 = N6.g.a.Downloaded
            goto L4e
        L4c:
            N6.g$a r4 = N6.g.a.None
        L4e:
            r3.f13178c = r4
            return r3
        L51:
            N6.c$a r3 = new N6.c$a
            r3.<init>()
            if (r4 == 0) goto L5b
            N6.g$a r4 = N6.g.a.Downloaded
            goto L5d
        L5b:
            N6.g$a r4 = N6.g.a.None
        L5d:
            r3.f13178c = r4
            return r3
        L60:
            N6.e$a r3 = new N6.e$a
            r3.<init>()
            if (r4 == 0) goto L6a
            N6.g$a r4 = N6.g.a.Downloaded
            goto L6c
        L6a:
            N6.g$a r4 = N6.g.a.None
        L6c:
            r3.f13178c = r4
            return r3
        L6f:
            N6.f$a r3 = new N6.f$a
            r3.<init>()
            N6.g$c r5 = N6.g.c.MediaTypeMusicVideo
            r3.c(r5)
            if (r4 == 0) goto L7e
            N6.g$a r4 = N6.g.a.Downloaded
            goto L80
        L7e:
            N6.g$a r4 = N6.g.a.None
        L80:
            r3.f13178c = r4
            return r3
        L83:
            N6.f$a r3 = new N6.f$a
            r3.<init>()
            N6.g$c r5 = N6.g.c.MediaTypeSong
            r3.c(r5)
            if (r4 == 0) goto L92
            N6.g$a r4 = N6.g.a.Downloaded
            goto L94
        L92:
            N6.g$a r4 = N6.g.a.None
        L94:
            r3.f13178c = r4
            return r3
        L97:
            N6.a$b r3 = new N6.a$b
            r3.<init>()
            N6.a$a r5 = N6.a.EnumC0127a.COMPILATION
            r3.d(r5)
            if (r4 == 0) goto La7
            N6.g$a r4 = N6.g.a.Downloaded
            r3.f13138o = r4
        La7:
            return r3
        La8:
            N6.b$a r3 = new N6.b$a
            r3.<init>()
            if (r4 == 0) goto Lb2
            N6.g$a r4 = N6.g.a.Downloaded
            goto Lb4
        Lb2:
            N6.g$a r4 = N6.g.a.None
        Lb4:
            r3.f13178c = r4
            if (r6 == 0) goto Lba
            r3.f13145n = r1
        Lba:
            if (r7 == 0) goto Lbe
            r3.f13146o = r0
        Lbe:
            return r3
        Lbf:
            N6.a$b r3 = new N6.a$b
            r3.<init>()
            N6.a$a r5 = N6.a.EnumC0127a.ALBUM
            r3.d(r5)
            if (r4 == 0) goto Lcf
            N6.g$a r4 = N6.g.a.Downloaded
            r3.f13138o = r4
        Lcf:
            if (r6 == 0) goto Ld8
            r3.f13139p = r1
            N6.a$a r4 = N6.a.EnumC0127a.COMPILATION
            r3.b(r4)
        Ld8:
            return r3
        Ld9:
            N6.i$a r3 = new N6.i$a
            r3.<init>()
            if (r4 == 0) goto Le3
            N6.g$a r5 = N6.g.a.Downloaded
            goto Le5
        Le3:
            N6.g$a r5 = N6.g.a.None
        Le5:
            r3.f13178c = r5
            if (r4 == 0) goto Leb
            r3.f13181f = r1
        Leb:
            return r3
        Lec:
            N6.i$a r3 = new N6.i$a
            r3.<init>()
            N6.i$b r5 = N6.i.b.PERSONALIZED_PLAYLISTS
            r3.b(r5)
            if (r4 == 0) goto Lfb
            N6.g$a r5 = N6.g.a.Downloaded
            goto Lfd
        Lfb:
            N6.g$a r5 = N6.g.a.None
        Lfd:
            r3.f13178c = r5
            if (r4 == 0) goto L103
            r3.f13181f = r1
        L103:
            return r3
    }

    private static N6.h.a populateItemQueryParams(boolean r2, boolean r3) {
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.c(r1)
            N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
            r0.b(r1)
            if (r3 != 0) goto L1b
            N6.g$c r3 = N6.g.c.MediaTypeMovie
            r0.b(r3)
            N6.g$c r3 = N6.g.c.MediaTypeTVShow
            r0.b(r3)
        L1b:
            if (r2 == 0) goto L20
            N6.g$a r2 = N6.g.a.Downloaded
            goto L22
        L20:
            N6.g$a r2 = N6.g.a.None
        L22:
            r0.f13178c = r2
            return r0
    }

    private void setInLibraryItemsOnlyFilterParam(N6.h.a r1) {
            r0 = this;
            boolean r0 = r0.isInLibraryItemsOnly
            if (r0 != 0) goto L7
            r0 = 0
            r1.f13181f = r0
        L7:
            return
    }

    private void setOfflineFilterParamForAlbumQuery(N6.a.b r1) {
            r0 = this;
            boolean r0 = r0.isDownloadedMusicMode
            if (r0 == 0) goto L7
            N6.g$a r0 = N6.g.a.Downloaded
            goto L9
        L7:
            N6.g$a r0 = N6.g.a.None
        L9:
            r1.f13138o = r0
            return
    }

    private boolean shouldQueryFavoritesOnly(com.apple.android.music.library.model.LibrarySections r4, boolean r5) {
            r3 = this;
            com.apple.android.music.library.model.LibraryState r3 = r3.currentLibraryState
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            r1 = 0
            r2 = 1
            if (r3 != r0) goto La
            r3 = r2
            goto Lb
        La:
            r3 = r1
        Lb:
            if (r5 == 0) goto L10
            if (r3 != 0) goto L10
            r1 = r2
        L10:
            java.util.Objects.toString(r4)
            return r1
    }

    private boolean skipVideoForStoreFront(boolean r1, com.apple.android.music.library.model.LibrarySections r2, java.lang.Boolean r3) {
            r0 = this;
            if (r1 != 0) goto L12
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto L12
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            if (r2 == r0) goto L10
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.SHOWS
            if (r2 != r0) goto L12
        L10:
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getAllDownloadedArtists() {
            r2 = this;
            N6.b$a r0 = new N6.b$a
            r0.<init>()
            r2.setOfflineFilterParam(r0)
            r2.setInLibraryItemsOnlyFilterParam(r0)
            N6.g$c r2 = N6.g.c.MediaTypeMusicVideo
            int r1 = r0.f13144m
            int r2 = r2.a()
            r2 = r2 | r1
            r0.f13144m = r2
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            N6.l r2 = getLibrarySectionSortDescriptor(r2)
            r0.f13176a = r2
            r2 = 0
            r0.f13145n = r2
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 != 0) goto L2e
            java.lang.String r2 = "MediaLibrary instance null"
            Mh.h r2 = A6.m.a(r2)
            return r2
        L2e:
            N6.b r1 = new N6.b
            r1.<init>(r0)
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            zh.m r2 = r2.h(r1)
            return r2
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getAllDownloadedAssets() {
            r2 = this;
            N6.f$a r2 = new N6.f$a
            r2.<init>()
            N6.g$c r0 = N6.g.c.MediaTypeSong
            r2.c(r0)
            N6.g$c r0 = N6.g.c.MediaTypeMusicVideo
            r2.b(r0)
            N6.g$c r0 = N6.g.c.MediaTypeMovie
            r2.b(r0)
            N6.g$c r0 = N6.g.c.MediaTypeTVShow
            r2.b(r0)
            r0 = 0
            r2.f13181f = r0
            N6.g$a r0 = N6.g.a.Downloaded
            r2.f13178c = r0
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L2d
            java.lang.String r2 = "MediaLibrary instance null"
            Mh.h r2 = A6.m.a(r2)
            return r2
        L2d:
            N6.f r1 = new N6.f
            r1.<init>(r2)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r2 = r0.g(r1)
            return r2
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getAllDownloadedEpisodes() {
            r2 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            r2.setOfflineFilterParam(r0)
            r2.setInLibraryItemsOnlyFilterParam(r0)
            N6.g$c r2 = N6.g.c.MediaTypeTVShow
            r0.c(r2)
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 != 0) goto L1d
            java.lang.String r2 = "MediaLibrary instance null"
            Mh.h r2 = A6.m.a(r2)
            return r2
        L1d:
            N6.f r1 = new N6.f
            r1.<init>(r0)
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            zh.m r2 = r2.g(r1)
            return r2
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getAllDownloadedMovies() {
            r2 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeMovie
            r0.c(r1)
            r2.setOfflineFilterParam(r0)
            r2.setInLibraryItemsOnlyFilterParam(r0)
            N6.f r2 = new N6.f
            r2.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L22
            java.lang.String r2 = "MediaLibrary instance null"
            Mh.h r2 = A6.m.a(r2)
            return r2
        L22:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r2 = r0.g(r2)
            return r2
    }

    public p522zh.m<java.lang.Long> getAllDownloadedSongsFileSize() {
            r5 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeMovie
            r0.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeTVShow
            r0.b(r1)
            r5.setOfflineFilterParam(r0)
            r5.setInLibraryItemsOnlyFilterParam(r0)
            N6.f r5 = new N6.f
            r5.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L27
            java.lang.String r5 = "MediaLibrary instance null"
            Mh.h r5 = A6.m.a(r5)
            return r5
        L27:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r1 = r0.r()
            if (r1 == 0) goto L74
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r0.f37778g
            F6.l r2 = new F6.l
            E5.b r3 = r0.f37776e
            java.lang.Object r3 = r3.f3194a
            java.util.concurrent.atomic.AtomicInteger r3 = (java.util.concurrent.atomic.AtomicInteger) r3
            int r3 = r3.getAndIncrement()
            java.lang.String r4 = "l"
            r2.<init>(r3, r4, r0)
            r2.f3937g = r1
            r2.f3936f = r5
            java.util.concurrent.ExecutorService r5 = F6.n.f3939e
            Oh.o r1 = Wh.a.f25060a
            Oh.d r1 = new Oh.d
            r1.<init>(r5)
            Mh.o r5 = r2.l(r1)
            G6.i r1 = new G6.i
            E6.a r0 = r0.f37775d
            r1.<init>(r2, r0)
            Mh.f r3 = new Mh.f
            r3.<init>(r5, r1)
            G6.h r5 = new G6.h
            r5.<init>(r2, r0)
            Mh.d r1 = new Mh.d
            r1.<init>(r3, r5)
            G6.j r5 = new G6.j
            r5.<init>(r2, r0)
            Mh.g r0 = new Mh.g
            r0.<init>(r1, r5)
            return r0
        L74:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getTotalDownloadedSpace error, state = "
            r1.<init>(r2)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r5.<init>(r0)
            Mh.h r5 = p522zh.m.e(r5)
            return r5
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getArtistAlbums(long r2) {
            r1 = this;
            r0 = 6
            M6.d r2 = F9.o.h(r0, r2)
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 != 0) goto L12
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        L12:
            N6.g r1 = r1.getArtistAlbumsParams()
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r1 = r3.t(r2, r1)
            return r1
    }

    public N6.g getArtistAlbumsParams() {
            r3 = this;
            N6.a$b r0 = new N6.a$b
            r0.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.e(r1)
            N6.a$a r1 = N6.a.EnumC0127a.ALBUM
            r0.d(r1)
            N6.a$a r1 = N6.a.EnumC0127a.COMPILATION
            r0.b(r1)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            N6.l r2 = getLibrarySectionSortDescriptor(r1)
            r0.f13176a = r2
            boolean r1 = p202ja.Y.n(r1)
            r0.f13185j = r1
            r3.setOfflineFilterParamForAlbumQuery(r0)
            r3.setInLibraryItemsOnlyFilterParam(r0)
            N6.g r3 = r0.a()
            return r3
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getComposerAlbums(long r4) {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer
            M6.d$b r1 = M6.d.b.ID_TYPE_PID
            M6.d r2 = new M6.d
            r2.<init>(r0, r1, r4)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L16
            java.lang.String r3 = "MediaLibrary instance null"
            Mh.h r3 = A6.m.a(r3)
            return r3
        L16:
            N6.g r3 = r3.getComposerAlbumsParams()
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r3 = r4.H(r2, r3)
            return r3
    }

    public N6.g getComposerAlbumsParams() {
            r3 = this;
            N6.a$b r0 = new N6.a$b
            r0.<init>()
            N6.l$a r1 = N6.l.a.NONE
            N6.l r1 = N6.l.a(r1)
            r0.f13176a = r1
            r3.setOfflineFilterParamForAlbumQuery(r0)
            N6.a$a r3 = N6.a.EnumC0127a.COMPILATION
            r0.b(r3)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            N6.l r2 = getLibrarySectionSortDescriptor(r1)
            r0.f13176a = r2
            boolean r1 = p202ja.Y.n(r1)
            r0.f13185j = r1
            N6.a$a r1 = N6.a.EnumC0127a.ALBUM
            r0.d(r1)
            r0.b(r3)
            N6.g r3 = r0.a()
            return r3
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getDownloadedSongsForAlbum(long r4) {
            r3 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            r3.setOfflineFilterParam(r0)
            r3.setInLibraryItemsOnlyFilterParam(r0)
            N6.g$c r3 = N6.g.c.MediaTypeSong
            r0.c(r3)
            com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            M6.d$b r1 = M6.d.b.ID_TYPE_PID
            M6.d r2 = new M6.d
            r2.<init>(r3, r1, r4)
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 != 0) goto L26
            java.lang.String r3 = "MediaLibrary instance null"
            Mh.h r3 = A6.m.a(r3)
            return r3
        L26:
            N6.f r4 = new N6.f
            r4.<init>(r0)
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r3 = r3.d(r2, r4)
            return r3
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getGenreAlbums(long r4) {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre
            M6.d$b r1 = M6.d.b.ID_TYPE_PID
            M6.d r2 = new M6.d
            r2.<init>(r0, r1, r4)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L16
            java.lang.String r3 = "MediaLibrary instance null"
            Mh.h r3 = A6.m.a(r3)
            return r3
        L16:
            N6.g r3 = r3.getGenreAlbumsParams()
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r3 = r4.M(r2, r3)
            return r3
    }

    public N6.g getGenreAlbumsParams() {
            r2 = this;
            N6.a$b r0 = new N6.a$b
            r0.<init>()
            N6.l$a r1 = N6.l.a.NONE
            N6.l r1 = N6.l.a(r1)
            r0.f13176a = r1
            r2.setOfflineFilterParamForAlbumQuery(r0)
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.GENRES
            N6.l r1 = getLibrarySectionSortDescriptor(r2)
            r0.f13176a = r1
            boolean r2 = p202ja.Y.n(r2)
            r0.f13185j = r2
            r2 = 0
            r0.f13139p = r2
            N6.a$a r2 = N6.a.EnumC0127a.COMPILATION
            r0.b(r2)
            N6.g$c r2 = N6.g.c.MediaTypeMovie
            r0.c(r2)
            N6.g$c r2 = N6.g.c.MediaTypeMusicVideo
            r0.c(r2)
            N6.g$c r2 = N6.g.c.MediaTypeTVShow
            r0.c(r2)
            N6.g$c r2 = N6.g.c.MediaTypeSong
            r0.c(r2)
            N6.g r2 = r0.a()
            return r2
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryAlbums() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        Ld:
            N6.g r1 = r1.getLibraryAlbumsParams()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r1 = r0.v(r1)
            return r1
    }

    public N6.g getLibraryAlbumsParams() {
            r3 = this;
            N6.a$b r0 = new N6.a$b
            r0.<init>()
            N6.a$a r1 = N6.a.EnumC0127a.ALBUM
            r0.d(r1)
            N6.a$a r1 = N6.a.EnumC0127a.COMPILATION
            r0.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.e(r1)
            N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
            r0.c(r1)
            r1 = 0
            r0.f13139p = r1
            r3.setOfflineFilterParamForAlbumQuery(r0)
            r3.setInLibraryItemsOnlyFilterParam(r0)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            boolean r2 = p202ja.Y.e(r1)
            boolean r3 = r3.shouldQueryFavoritesOnly(r1, r2)
            r0.f13185j = r3
            N6.l r3 = getLibrarySectionSortDescriptor(r1)
            r0.f13176a = r3
            N6.g r3 = r0.a()
            return r3
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryArtists() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        Ld:
            N6.g r1 = r1.getLibraryArtistsParams()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r1 = r0.h(r1)
            return r1
    }

    public N6.g getLibraryArtistsParams() {
            r3 = this;
            N6.b$a r0 = new N6.b$a
            r0.<init>()
            r3.setOfflineFilterParam(r0)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            N6.l r2 = getLibrarySectionSortDescriptor(r1)
            r0.f13176a = r2
            boolean r2 = p202ja.Y.e(r1)
            boolean r3 = r3.shouldQueryFavoritesOnly(r1, r2)
            r0.f13185j = r3
            N6.g$c r3 = N6.g.c.MediaTypeMusicVideo
            int r1 = r0.f13144m
            int r3 = r3.a()
            r3 = r3 | r1
            r0.f13144m = r3
            r3 = 0
            r0.f13145n = r3
            N6.b r3 = new N6.b
            r3.<init>(r0)
            return r3
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryCompilations() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        Ld:
            N6.g r1 = r1.getLibraryCompilationsParams()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r1 = r0.v(r1)
            return r1
    }

    public N6.g getLibraryCompilationsParams() {
            r3 = this;
            N6.a$b r0 = new N6.a$b
            r0.<init>()
            N6.a$a r1 = N6.a.EnumC0127a.COMPILATION
            r0.d(r1)
            N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
            r0.e(r1)
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.c(r1)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPILATIONS
            N6.l r2 = getLibrarySectionSortDescriptor(r1)
            r0.f13176a = r2
            boolean r2 = p202ja.Y.e(r1)
            boolean r1 = r3.shouldQueryFavoritesOnly(r1, r2)
            r0.f13185j = r1
            r3.setOfflineFilterParamForAlbumQuery(r0)
            N6.g r3 = r0.a()
            return r3
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryComposers() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        Ld:
            N6.g r1 = r1.getLibraryComposersParams()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r1 = r0.L(r1)
            return r1
    }

    public N6.g getLibraryComposersParams() {
            r1 = this;
            N6.c$a r0 = new N6.c$a
            r0.<init>()
            r1.setOfflineFilterParam(r0)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            N6.l r1 = getLibrarySectionSortDescriptor(r1)
            r0.f13176a = r1
            N6.g r1 = r0.a()
            return r1
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryGenres() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        Ld:
            N6.g r1 = r1.getLibraryGenresParams()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r1 = r0.O(r1)
            return r1
    }

    public N6.g getLibraryGenresParams() {
            r1 = this;
            N6.e$a r0 = new N6.e$a
            r0.<init>()
            r1.setOfflineFilterParam(r0)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.GENRES
            N6.l r1 = getLibrarySectionSortDescriptor(r1)
            r0.f13176a = r1
            N6.g r1 = r0.a()
            return r1
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryMadeForYou(long r2, N6.i.b r4) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        Ld:
            N6.g r1 = r1.getLibraryMadeForYouParams(r2, r4)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r1 = r0.R(r1)
            return r1
    }

    public N6.g getLibraryMadeForYouParams(long r1, N6.i.b r3) {
            r0 = this;
            N6.i$a r1 = new N6.i$a
            r1.<init>()
            r0.setOfflineFilterParam(r1)
            r2 = 1
            r1.f13181f = r2
            r1.f13197p = r2
            N6.i$b r2 = N6.i.b.PERSONALIZED_PLAYLISTS
            r1.b(r2)
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            N6.l r3 = getLibrarySectionSortDescriptor(r2)
            r1.f13176a = r3
            boolean r3 = p202ja.Y.e(r2)
            boolean r0 = r0.shouldQueryFavoritesOnly(r2, r3)
            r1.f13185j = r0
            N6.g r0 = r1.a()
            return r0
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryMovies() {
            r2 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            addLibraryMovieRatingsParams(r0)
            N6.g$c r1 = N6.g.c.MediaTypeMovie
            r0.c(r1)
            r2.setOfflineFilterParam(r0)
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.SHOWS
            N6.l r2 = getLibrarySectionSortDescriptor(r2)
            r0.f13176a = r2
            N6.f r2 = new N6.f
            r2.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L2a
            java.lang.String r2 = "MediaLibrary instance null"
            Mh.h r2 = A6.m.a(r2)
            return r2
        L2a:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r2 = r0.g(r2)
            return r2
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryMusicVideos() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        Ld:
            N6.g r1 = r1.getLibraryMusicVideosParams()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r1 = r0.g(r1)
            return r1
    }

    public N6.g getLibraryMusicVideosParams() {
            r3 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
            r0.c(r1)
            r3.setOfflineFilterParam(r0)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            N6.l r2 = getLibrarySectionSortDescriptor(r1)
            r0.f13176a = r2
            boolean r2 = p202ja.Y.e(r1)
            boolean r3 = r3.shouldQueryFavoritesOnly(r1, r2)
            r0.f13185j = r3
            N6.f r3 = new N6.f
            r3.<init>(r0)
            return r3
    }

    public p522zh.m<java.util.List<java.lang.Boolean>> getLibraryNonEmptySectionsSingle(java.util.List<com.apple.android.music.library.model.LibrarySections> r7, boolean r8) {
            r6 = this;
            r0 = 1
            int r1 = r7.size()
            int r2 = p522zh.c.f87519a
            if (r1 < 0) goto L57
            if (r1 != 0) goto Le
            Ih.f r1 = Ih.f.f7702b
            goto L2e
        Le:
            r2 = 0
            if (r1 != r0) goto L1c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            Ih.l r2 = new Ih.l
            r2.<init>(r1)
        L1a:
            r1 = r2
            goto L2e
        L1c:
            long r2 = (long) r2
            int r4 = r1 + (-1)
            long r4 = (long) r4
            long r2 = r2 + r4
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L4f
            Ih.s r2 = new Ih.s
            r2.<init>(r1)
            goto L1a
        L2e:
            com.apple.android.music.library.model.LibraryQueryHelper$1 r2 = new com.apple.android.music.library.model.LibraryQueryHelper$1
            r2.<init>(r6, r7, r8)
            r1.getClass()
            java.lang.String r6 = "maxConcurrency"
            r7 = 8
            com.apple.android.music.library3.librarypin.j.i(r7, r6)
            java.lang.String r6 = "prefetch"
            com.apple.android.music.library3.librarypin.j.i(r0, r6)
            Ih.d r6 = new Ih.d
            Rh.e r7 = Rh.e.IMMEDIATE
            r6.<init>(r1, r2, r7)
            Ih.w r7 = new Ih.w
            r7.<init>(r6)
            return r7
        L4f:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Integer overflow"
            r6.<init>(r7)
            throw r6
        L57:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "count >= 0 required but it was "
            java.lang.String r7 = F9.c.a(r1, r7)
            r6.<init>(r7)
            throw r6
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryPins() {
            r1 = this;
            com.apple.android.music.library.model.LibraryState r0 = r1.currentLibraryState
            zh.m r1 = r1.getLibraryPins(r0)
            return r1
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryPlaylists(long r3, java.util.List<N6.i.b> r5) {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r2 = "MediaLibrary instance null"
            Mh.h r2 = A6.m.a(r2)
            return r2
        Ld:
            r1 = 0
            N6.g r2 = r2.getLibraryPlaylistsParams(r3, r5, r1)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r2 = r0.R(r2)
            return r2
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryPlaylists(long r2, java.util.List<N6.i.b> r4, boolean r5) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        Ld:
            N6.g r1 = r1.getLibraryPlaylistsParams(r2, r4, r5)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r1 = r0.R(r1)
            return r1
    }

    public N6.g getLibraryPlaylistsParams(long r2, java.util.List<N6.i.b> r4) {
            r1 = this;
            r0 = 0
            N6.g r1 = r1.getLibraryPlaylistsParams(r2, r4, r0)
            return r1
    }

    public N6.g getLibraryPlaylistsParams(long r4, java.util.List<N6.i.b> r6, boolean r7) {
            r3 = this;
            N6.i$a r0 = new N6.i$a
            r0.<init>()
            r3.setOfflineFilterParam(r0)
            boolean r1 = r3.isDownloadedMusicMode
            r2 = 0
            if (r1 == 0) goto Lf
            r0.f13181f = r2
        Lf:
            r0.f13194m = r4
            if (r6 == 0) goto L3c
            boolean r4 = r6.isEmpty()
            if (r4 != 0) goto L3c
        L19:
            int r4 = r6.size()
            if (r2 >= r4) goto L3c
            java.lang.Object r4 = r6.get(r2)
            N6.i$b r4 = (N6.i.b) r4
            if (r4 == 0) goto L39
            if (r2 != 0) goto L30
            int r4 = r4.a()
            r0.f13196o = r4
            goto L39
        L30:
            int r5 = r0.f13196o
            int r4 = r4.a()
            r4 = r4 | r5
            r0.f13196o = r4
        L39:
            int r2 = r2 + 1
            goto L19
        L3c:
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            N6.l r5 = getLibrarySectionSortDescriptor(r4)
            r0.f13176a = r5
            boolean r5 = p202ja.Y.e(r4)
            boolean r3 = r3.shouldQueryFavoritesOnly(r4, r5)
            r0.f13185j = r3
            r0.f13199r = r7
            N6.g r3 = r0.a()
            return r3
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryRecentPlaylists(long r5, int r7) {
            r4 = this;
            N6.i$a r0 = new N6.i$a
            r0.<init>()
            N6.l$a r1 = N6.l.a.BY_DATE_MODIFIED
            N6.l$b r2 = N6.l.b.DESCENDING_ORDER
            N6.l r3 = new N6.l
            r3.<init>(r1, r2)
            r0.f13176a = r3
            N6.i$b r1 = N6.i.b.USER_CREATED_PLAYLISTS
            r0.b(r1)
            N6.i$b r1 = N6.i.b.COLLABORATIVE_PLAYLISTS
            int r2 = r0.f13196o
            int r1 = r1.a()
            r1 = r1 | r2
            r0.f13196o = r1
            r4.setOfflineFilterParam(r0)
            boolean r4 = r4.isDownloadedMusicMode
            if (r4 == 0) goto L2a
            r4 = 0
            r0.f13181f = r4
        L2a:
            r0.f13194m = r5
            N6.j r4 = new N6.j
            r4.<init>(r7)
            r0.f13177b = r4
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L40
            java.lang.String r4 = "MediaLibrary instance null"
            Mh.h r4 = A6.m.a(r4)
            return r4
        L40:
            N6.g r5 = r0.a()
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r4 = r4.R(r5)
            return r4
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryRecentlyAdded(com.apple.android.music.library.model.LibraryState r2) {
            r1 = this;
            r0 = 1
            zh.m r1 = r1.getLibraryRecentlyAddedOrDownloaded(r2, r0)
            return r1
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryRecentlyDownloaded(com.apple.android.music.library.model.LibraryState r2) {
            r1 = this;
            r0 = 0
            zh.m r1 = r1.getLibraryRecentlyAddedOrDownloaded(r2, r0)
            return r1
    }

    public java.util.List<com.apple.android.music.library.model.LibrarySections> getLibrarySectionsToRemoveIfEmpty(boolean r4) {
            r3 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r0 = p202ja.Y.l()
            if (r0 == 0) goto L2c
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r1 = r1.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r1)
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r1 != r2) goto Lf
            goto L31
        L2c:
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            r3.add(r0)
        L31:
            if (r4 == 0) goto L39
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            r3.add(r4)
            return r3
        L39:
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.SHOWS
            r3.add(r4)
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            r3.add(r4)
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            r3.add(r4)
            return r3
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibraryShows() {
            r2 = this;
            N6.b$a r0 = new N6.b$a
            r0.<init>()
            addLibraryShowsRatingsParams(r0)
            r2.setOfflineFilterParam(r0)
            N6.g$c r2 = N6.g.c.MediaTypeTVShow
            int r2 = r2.a()
            r0.f13144m = r2
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 != 0) goto L20
            java.lang.String r2 = "MediaLibrary instance null"
            Mh.h r2 = A6.m.a(r2)
            return r2
        L20:
            N6.b r1 = new N6.b
            r1.<init>(r0)
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            zh.m r2 = r2.K(r1)
            return r2
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getLibrarySongs() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        Ld:
            N6.g r1 = r1.getLibrarySongsParams()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r1 = r0.g(r1)
            return r1
    }

    public N6.g getLibrarySongsParams() {
            r3 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.c(r1)
            r3.setOfflineFilterParam(r0)
            r3.setInLibraryItemsOnlyFilterParam(r0)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SONGS
            boolean r2 = p202ja.Y.e(r1)
            boolean r3 = r3.shouldQueryFavoritesOnly(r1, r2)
            r0.f13185j = r3
            N6.l r3 = getLibrarySectionSortDescriptor(r1)
            r0.f13176a = r3
            N6.f r3 = new N6.f
            r3.<init>(r0)
            return r3
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getMusicVideosForArtist(long r3, boolean r5) {
            r2 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            r2.setOfflineFilterParam(r0)
            r2.setInLibraryItemsOnlyFilterParam(r0)
            if (r5 == 0) goto L2e
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            N6.l r2 = getLibrarySectionSortDescriptor(r2)
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r5 = r2.f13206a
            int r5 = r5.sortType()
            N6.l$a r5 = N6.l.a.a(r5)
            N6.l$a r1 = N6.l.a.BY_TITLE
            if (r5 != r1) goto L2c
            N6.l$a r5 = N6.l.a.BY_TITLE_ONLY
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r1 = r2.f13206a
            int r5 = r5.e()
            r1.setSortType(r5)
        L2c:
            r0.f13176a = r2
        L2e:
            N6.g$c r2 = N6.g.c.MediaTypeMusicVideo
            r0.c(r2)
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist
            M6.d$b r5 = M6.d.b.ID_TYPE_PID
            M6.d r1 = new M6.d
            r1.<init>(r2, r5, r3)
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 != 0) goto L49
            java.lang.String r2 = "MediaLibrary instance null"
            Mh.h r2 = A6.m.a(r2)
            return r2
        L49:
            N6.f r3 = new N6.f
            r3.<init>(r0)
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            zh.m r2 = r2.k(r1, r3)
            return r2
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getSeasonEpisodes(long r4) {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            M6.d$b r1 = M6.d.b.ID_TYPE_PID
            M6.d r2 = new M6.d
            r2.<init>(r0, r1, r4)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L16
            java.lang.String r3 = "MediaLibrary instance null"
            Mh.h r3 = A6.m.a(r3)
            return r3
        L16:
            N6.g r3 = r3.getSeasonEpisodesParams()
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r3 = r4.Q(r2, r3)
            return r3
    }

    public N6.g getSeasonEpisodesParams() {
            r2 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeTVShow
            r0.c(r1)
            r2.setOfflineFilterParam(r0)
            N6.f r2 = new N6.f
            r2.<init>(r0)
            return r2
    }

    public p522zh.m<java.util.List<com.apple.android.music.library.model.LibrarySections>> getSectionsToShow(java.util.List<com.apple.android.music.library.model.LibrarySections> r7, com.apple.android.music.library.model.LibraryState r8) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            int[] r1 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState
            int r2 = r8.ordinal()
            r1 = r1[r2]
            switch(r1) {
                case 1: goto L63;
                case 2: goto L52;
                case 3: goto L2d;
                case 4: goto L91;
                case 5: goto L91;
                case 6: goto L12;
                default: goto L10;
            }
        L10:
            goto L90
        L12:
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            r7.remove(r0)
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.CURRENTLY_DOWNLOADING
            boolean r1 = r0.isHidden()
            if (r1 == 0) goto L23
            r7.remove(r0)
            goto L26
        L23:
            r6.addLibrarySectionIfNotAdded(r7, r0)
        L26:
            r7.size()
            r8.toString()
            goto L91
        L2d:
            com.apple.android.music.library.model.LibrarySections[] r7 = com.apple.android.music.library.model.LibrarySections.values()
            int r1 = r7.length
            r2 = 0
            r3 = r2
        L34:
            if (r3 >= r1) goto L4e
            r4 = r7[r3]
            boolean r5 = r4.isHidden()
            if (r5 == 0) goto L3f
            goto L4b
        L3f:
            boolean r5 = r0.contains(r4)
            if (r5 != 0) goto L4b
            r4.setEnabled(r2)
            r0.add(r4)
        L4b:
            int r3 = r3 + 1
            goto L34
        L4e:
            r0.toString()
            goto L90
        L52:
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.SHOWS
            r0.remove(r7)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            r0.remove(r7)
            r0.size()
            r8.toString()
            goto L90
        L63:
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.SHOWS
            r0.remove(r7)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            r6.addLibrarySectionIfNotAdded(r0, r7)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            r6.addLibrarySectionIfNotAdded(r0, r7)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            r6.addLibrarySectionIfNotAdded(r0, r7)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.SONGS
            r6.addLibrarySectionIfNotAdded(r0, r7)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            r6.addLibrarySectionIfNotAdded(r0, r7)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.GENRES
            r6.addLibrarySectionIfNotAdded(r0, r7)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.COMPILATIONS
            r6.addLibrarySectionIfNotAdded(r0, r7)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            r6.addLibrarySectionIfNotAdded(r0, r7)
        L90:
            r7 = r0
        L91:
            zh.m r6 = r6.doEmptyCheckIfNeeded(r7, r8)
            return r6
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getShowSeasons(long r2) {
            r1 = this;
            r0 = 33
            M6.d r2 = F9.o.h(r0, r2)
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 != 0) goto L13
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        L13:
            N6.g r1 = r1.getShowSeasonsParams()
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r1 = r3.F(r2, r1)
            return r1
    }

    public N6.g getShowSeasonsParams() {
            r2 = this;
            N6.a$b r0 = new N6.a$b
            r0.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeTVShow
            r0.e(r1)
            r2.setOfflineFilterParamForAlbumQuery(r0)
            N6.g r2 = r0.a()
            return r2
    }

    public p522zh.m<com.apple.android.medialibrary.results.l> getUpcomingPrereleaseAlbums(int r2) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Ld
            java.lang.String r1 = "MediaLibrary instance null"
            Mh.h r1 = A6.m.a(r1)
            return r1
        Ld:
            N6.g r1 = r1.getUpcomingPrereleaseAlbumsParams(r2)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r1 = r0.v(r1)
            return r1
    }

    public N6.g getUpcomingPrereleaseAlbumsParams(int r4) {
            r3 = this;
            N6.a$b r3 = new N6.a$b
            r3.<init>()
            N6.a$a r0 = N6.a.EnumC0127a.ALBUM
            r3.d(r0)
            N6.a$a r0 = N6.a.EnumC0127a.COMPILATION
            r3.b(r0)
            N6.g$c r0 = N6.g.c.MediaTypeSong
            r3.e(r0)
            N6.g$c r0 = N6.g.c.MediaTypeMusicVideo
            r3.c(r0)
            r0 = 0
            r3.f13139p = r0
            r0 = 1
            r3.f13140q = r0
            N6.l$a r0 = N6.l.a.BY_EXPECTED_RELEASE_DATE
            N6.l$b r1 = N6.l.b.ASCENDING_ORDER
            N6.l r2 = new N6.l
            r2.<init>(r0, r1)
            r3.f13176a = r2
            N6.j r0 = new N6.j
            r0.<init>(r4)
            r3.f13177b = r0
            N6.g r3 = r3.a()
            return r3
    }

    public void setCurrentLibraryState(com.apple.android.music.library.model.LibraryState r1) {
            r0 = this;
            r0.currentLibraryState = r1
            return
    }

    public void setOfflineFilterParam(N6.h.a r1) {
            r0 = this;
            boolean r0 = r0.isDownloadedMusicMode
            if (r0 == 0) goto L7
            N6.g$a r0 = N6.g.a.Downloaded
            goto L9
        L7:
            N6.g$a r0 = N6.g.a.None
        L9:
            r1.f13178c = r0
            return
    }

    public boolean showSectionForMode(com.apple.android.music.library.model.LibraryState r4, com.apple.android.music.library.model.LibrarySections r5, boolean r6) {
            r3 = this;
            int[] r0 = com.apple.android.music.library.model.LibraryQueryHelper.AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L47
            r2 = 2
            if (r4 == r2) goto L3a
            r2 = 3
            if (r4 == r2) goto L39
            r2 = 4
            if (r4 == r2) goto L2f
            r2 = 6
            if (r4 == r2) goto L19
            return r0
        L19:
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r5 != r4) goto L1e
            return r0
        L1e:
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.SHOWS
            if (r5 != r4) goto L2c
            boolean r3 = r3.isShowsRestrictedInSettings()
            if (r3 != 0) goto L2b
            if (r6 != 0) goto L2b
            return r1
        L2b:
            return r0
        L2c:
            r3 = r6 ^ 1
            return r3
        L2f:
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.SHOWS
            if (r5 != r4) goto L39
            boolean r3 = r3.isShowsRestrictedInSettings()
            r3 = r3 ^ r1
            return r3
        L39:
            return r1
        L3a:
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.SHOWS
            if (r5 == r3) goto L46
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r5 != r3) goto L43
            goto L46
        L43:
            r3 = r6 ^ 1
            return r3
        L46:
            return r0
        L47:
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.SHOWS
            if (r5 != r3) goto L4c
            return r0
        L4c:
            r3 = r6 ^ 1
            return r3
    }
}
