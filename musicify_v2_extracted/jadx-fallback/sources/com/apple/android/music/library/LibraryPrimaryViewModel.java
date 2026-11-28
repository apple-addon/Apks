package com.apple.android.music.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class LibraryPrimaryViewModel extends com.apple.android.music.library.LibraryBaseViewModel {
    private static final int LIBRARY_PROGRESS_BANNER_ITEM_POSITION = 1;
    private static final java.lang.String TAG = "LibraryPrimaryViewModel";
    private p522zh.l backgroundWorkerThread;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> canViewLibraryLiveData;
    private Ah.b cloudEventDisposable;
    private Ah.a compositeDisposable;
    private p120f9.g dataSource;
    private boolean enabledStateOfShows;
    private boolean forceRequeryRecentlyDownloads;
    private androidx.lifecycle.MutableLiveData<java.lang.String> headerLinkTextLiveData;
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.library.LibraryPrimaryViewModel.f<p120f9.a>> headerSourceMutableLiveData;
    private p120f9.a headersListDataSource;
    private volatile java.util.List<com.apple.android.music.model.CommonHeaderCollectionItem> headersListViewModel;
    private boolean ignoreAllLibraryImportUpdates;
    private androidx.lifecycle.MutableLiveData<java.lang.Integer> indexForLeftRightSpacingLiveData;
    private boolean isDownloadsEmpty;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> isEditButtonEnabledLiveData;
    private boolean isLibraryEmpty;
    private boolean isUserEnabled;
    private android.util.Pair<java.lang.Integer, com.apple.android.music.model.CollectionItemView> libraryLoadingEventToItemPair;
    private java.util.Map<com.apple.android.music.library.model.LibrarySections, com.apple.android.music.model.CommonHeaderCollectionItem> librarySectionItemsMap;
    private com.apple.android.music.library.model.LibraryViewModel libraryViewModel;
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.library.LibraryPrimaryViewModel.f<p120f9.g>> mainDataSourceMutableLiveData;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> offlineFeedbackVisibleLiveData;
    private volatile java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> originaLibrarySections;
    private int playlistTrackCount;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> progressLoaderLiveData;
    protected com.apple.android.medialibrary.results.l recentsQueryResult;
    protected com.apple.android.medialibrary.results.l recentsQueryResultToRelease;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> recyclerViewVisibleLiveData;
    private Ah.b refreshHeadersDisposable;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> refreshLayoutEnabledLiveData;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> refreshLayoutIsRefreshingMutableLiveData;
    private com.apple.android.music.viewmodel.DisposableEventObservable<java.lang.Boolean> shouldFinishAppLiveData;
    private boolean shouldRefreshLibraryOnRevisionUpdate;
    private int svQueryResultVersionNumber;
    private boolean upsellMode;
    private java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> userSelectedPositionToEnabledList;
    private boolean userStatusUpdatedDirtyFlag;
    private androidx.lifecycle.MutableLiveData<java.lang.Integer> viewPagerTabsColorLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.apple.android.music.model.CommonHeaderCollectionItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.model.LibrarySections f43726a;

        public a(java.lang.String r1, android.graphics.drawable.Drawable r2, com.apple.android.music.library.model.LibrarySections r3) {
                r0 = this;
                r0.f43726a = r3
                r0.<init>(r1, r2)
                boolean r1 = r3.isEnabled()
                r0.setInLibrary(r1)
                return
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final int getPosition() {
                r0 = this;
                com.apple.android.music.library.model.LibrarySections r0 = r0.f43726a
                int r0 = r0.getPosition()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends com.apple.android.music.library.LibraryPrimaryViewModel.e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f43727e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f43728f;

        public b(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                r0.f43727e = r1
                r0.f43728f = r2
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getDescription() {
                r0 = this;
                java.lang.String r0 = r0.f43728f
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.f43727e
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Dh.f<java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryPrimaryViewModel f43729a;

        public c(com.apple.android.music.library.LibraryPrimaryViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f43729a = r1
                return
        }

        @Override // Dh.f
        public final java.lang.Boolean a(java.lang.Boolean r2, java.lang.Boolean r3, java.lang.Boolean r4, java.lang.Boolean r5) throws java.lang.Throwable {
                r1 = this;
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                com.apple.android.music.library.LibraryPrimaryViewModel r1 = r1.f43729a
                r4 = 0
                r5 = 1
                if (r2 == 0) goto L16
                boolean r0 = r2.booleanValue()
                if (r0 == 0) goto L16
                r0 = r5
                goto L17
            L16:
                r0 = r4
            L17:
                com.apple.android.music.library.LibraryPrimaryViewModel.D(r1, r0)
                if (r3 == 0) goto L24
                boolean r3 = r3.booleanValue()
                if (r3 == 0) goto L24
                r3 = r5
                goto L25
            L24:
                r3 = r4
            L25:
                com.apple.android.music.library.LibraryPrimaryViewModel.C(r1, r3)
                boolean r3 = com.apple.android.music.library.LibraryPrimaryViewModel.F(r1)
                if (r3 != 0) goto L43
                boolean r3 = r1.isDownloadedMusicMode()
                if (r3 == 0) goto L43
                boolean r3 = com.apple.android.music.library.LibraryPrimaryViewModel.z(r1)
                if (r3 == 0) goto L43
                com.apple.android.music.viewmodel.DisposableEventObservable r1 = com.apple.android.music.library.LibraryPrimaryViewModel.B(r1)
                java.lang.Boolean r3 = java.lang.Boolean.TRUE
                r1.postValue(r3)
            L43:
                if (r2 == 0) goto L4b
                boolean r1 = r2.booleanValue()
                if (r1 == 0) goto L4c
            L4b:
                r4 = r5
            L4c:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Dh.e<java.util.List<com.apple.android.music.library.model.LibrarySections>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryPrimaryViewModel f43730a;

        public d(com.apple.android.music.library.LibraryPrimaryViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f43730a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.util.List<com.apple.android.music.library.model.LibrarySections> r2) throws java.lang.Throwable {
                r1 = this;
                java.util.List r2 = (java.util.List) r2
                java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
                r0.<init>(r2)
                com.apple.android.music.library.LibraryPrimaryViewModel r1 = r1.f43730a
                com.apple.android.music.library.LibraryPrimaryViewModel.E(r1, r0)
                com.apple.android.medialibrary.results.l r2 = r1.recentsQueryResult
                java.util.concurrent.CopyOnWriteArrayList r0 = com.apple.android.music.library.LibraryPrimaryViewModel.A(r1)
                com.apple.android.music.library.LibraryPrimaryViewModel.G(r1, r2, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends com.apple.android.music.model.BaseCollectionItemView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f43731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f43732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f43733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f43734d;

        public e() {
                r1 = this;
                r1.<init>()
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                r1.f43731a = r0
                r0 = 0
                r1.f43732b = r0
                r0 = 1
                r1.f43733c = r0
                r1.f43734d = r0
                return
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
                r0 = this;
                r0 = 40
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final float getProgress() {
                r0 = this;
                float r0 = r0.f43731a
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isAvailable() {
                r0 = this;
                boolean r0 = r0.f43732b
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isDownloaded() {
                r0 = this;
                boolean r0 = r0.f43734d
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isInLibrary() {
                r0 = this;
                boolean r0 = r0.f43733c
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final void setInLibrary(boolean r1) {
                r0 = this;
                r0.f43733c = r1
                return
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final void setProgress(float r1) {
                r0 = this;
                r0.f43731a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f43735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.common.w0 f43736b;

        public f(com.apple.android.music.common.w0 r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f43735a = r2
                r0.f43736b = r1
                return
        }
    }

    public LibraryPrimaryViewModel() {
            r1 = this;
            r1.<init>()
            Ah.a r0 = new Ah.a
            r0.<init>()
            r1.compositeDisposable = r0
            r0 = 0
            r1.playlistTrackCount = r0
            r1.upsellMode = r0
            r1.shouldRefreshLibraryOnRevisionUpdate = r0
            r1.svQueryResultVersionNumber = r0
            r1.forceRequeryRecentlyDownloads = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.recyclerViewVisibleLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.progressLoaderLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.offlineFeedbackVisibleLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.refreshLayoutIsRefreshingMutableLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.refreshLayoutEnabledLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.indexForLeftRightSpacingLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.viewPagerTabsColorLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mainDataSourceMutableLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.headerSourceMutableLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.headerLinkTextLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.canViewLibraryLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.isEditButtonEnabledLiveData = r0
            Oh.o r0 = Wh.a.f25060a
            r1.backgroundWorkerThread = r0
            com.apple.android.music.viewmodel.DisposableEventObservable r0 = new com.apple.android.music.viewmodel.DisposableEventObservable
            r0.<init>()
            r1.shouldFinishAppLiveData = r0
            return
    }

    public static /* bridge */ /* synthetic */ java.util.concurrent.CopyOnWriteArrayList A(com.apple.android.music.library.LibraryPrimaryViewModel r0) {
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> r0 = r0.originaLibrarySections
            return r0
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.viewmodel.DisposableEventObservable B(com.apple.android.music.library.LibraryPrimaryViewModel r0) {
            com.apple.android.music.viewmodel.DisposableEventObservable<java.lang.Boolean> r0 = r0.shouldFinishAppLiveData
            return r0
    }

    public static /* bridge */ /* synthetic */ void C(com.apple.android.music.library.LibraryPrimaryViewModel r0, boolean r1) {
            r0.isDownloadsEmpty = r1
            return
    }

    public static /* bridge */ /* synthetic */ void D(com.apple.android.music.library.LibraryPrimaryViewModel r0, boolean r1) {
            r0.isLibraryEmpty = r1
            return
    }

    public static /* bridge */ /* synthetic */ void E(com.apple.android.music.library.LibraryPrimaryViewModel r0, java.util.concurrent.CopyOnWriteArrayList r1) {
            r0.originaLibrarySections = r1
            return
    }

    public static /* bridge */ /* synthetic */ boolean F(com.apple.android.music.library.LibraryPrimaryViewModel r0) {
            boolean r0 = r0.isTablet()
            return r0
    }

    public static /* bridge */ /* synthetic */ void G(com.apple.android.music.library.LibraryPrimaryViewModel r1, com.apple.android.medialibrary.results.l r2, java.util.concurrent.CopyOnWriteArrayList r3) {
            r0 = 0
            r1.updatePage(r2, r3, r0)
            return
    }

    private void addLoadingBanner(com.apple.android.music.model.CollectionItemView r3) {
            r2 = this;
            f9.g r2 = r2.dataSource
            com.apple.android.music.common.w0 r0 = r2.f58058y
            r1 = 1
            r0.f42691b = r1
            r2.k(r1, r3)
            return
    }

    private p522zh.m<java.lang.Boolean> checkForEmptyLibraryObs() {
            r8 = this;
            boolean r0 = r8.isDownloadedMusicMode()
            com.apple.android.music.library.model.LibraryState r1 = r8.getCurrentLibraryState()
            zh.m r0 = com.apple.android.music.library.model.LibraryQueryHelper.isLibraryEmpty(r0, r1)
            zh.l r1 = r8.backgroundWorkerThread
            Mh.m r0 = r0.i(r1)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            com.apple.android.music.library.model.LibraryState r2 = r8.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            r4 = 0
            r5 = 1
            if (r2 != r3) goto L20
            r2 = r5
            goto L21
        L20:
            r2 = r4
        L21:
            zh.m r1 = com.apple.android.music.library.model.LibraryQueryHelper.isEntityEmpty(r1, r2)
            zh.l r2 = r8.backgroundWorkerThread
            Mh.m r1 = r1.i(r2)
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.SHOWS
            com.apple.android.music.library.model.LibraryState r6 = r8.getCurrentLibraryState()
            if (r6 != r3) goto L35
            r6 = r5
            goto L36
        L35:
            r6 = r4
        L36:
            zh.m r2 = com.apple.android.music.library.model.LibraryQueryHelper.isEntityEmpty(r2, r6)
            zh.l r6 = r8.backgroundWorkerThread
            Mh.m r2 = r2.i(r6)
            com.apple.android.music.library.model.LibrarySections r6 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            com.apple.android.music.library.model.LibraryState r7 = r8.getCurrentLibraryState()
            if (r7 != r3) goto L49
            r4 = r5
        L49:
            zh.m r3 = com.apple.android.music.library.model.LibraryQueryHelper.isEntityEmpty(r6, r4)
            zh.l r4 = r8.backgroundWorkerThread
            Mh.m r3 = r3.i(r4)
            com.apple.android.music.library.LibraryPrimaryViewModel$c r4 = new com.apple.android.music.library.LibraryPrimaryViewModel$c
            r4.<init>(r8)
            zh.m r8 = p522zh.m.n(r0, r3, r2, r1, r4)
            return r8
    }

    private com.apple.android.music.model.CollectionItemView createBaseCollectionItemView(java.lang.String r1, java.lang.String r2, float r3) {
            r0 = this;
            com.apple.android.music.library.LibraryPrimaryViewModel$b r0 = new com.apple.android.music.library.LibraryPrimaryViewModel$b
            r0.<init>(r1, r2)
            return r0
    }

    private void createDataSourceForPage(com.apple.android.medialibrary.results.l r11, java.util.List<com.apple.android.music.library.model.LibrarySections> r12, boolean r13) {
            r10 = this;
            com.apple.android.music.library.model.LibraryState r0 = r10.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            r2 = 0
            r3 = 1
            if (r0 == r1) goto Lc
            r0 = r3
            goto Ld
        Lc:
            r0 = r2
        Ld:
            r10.enableRefreshLayout(r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r10.progressLoaderLiveData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.postValue(r1)
            r10.getCurrentLibraryState()
            java.util.List r12 = r10.getMostRecentSectionItems(r12)
            r10.headersListViewModel = r12
            boolean r12 = r10.isTablet()
            if (r12 == 0) goto L32
            java.util.List<com.apple.android.music.model.CommonHeaderCollectionItem> r11 = r10.headersListViewModel
            r10.generateHeadersListDataSource(r11)
            f9.a r11 = r10.headersListDataSource
            r10.notifyHeaderChanged(r11)
            goto L105
        L32:
            com.apple.android.music.library.model.LibrarySections r12 = com.apple.android.music.library.model.LibrarySections.SHOWS
            int r12 = r12.getTitleResourceId()
            java.lang.String r12 = r10.getString(r12)
            java.util.List<com.apple.android.music.model.CommonHeaderCollectionItem> r0 = r10.headersListViewModel
            java.util.Iterator r0 = r0.iterator()
        L42:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5b
            java.lang.Object r1 = r0.next()
            com.apple.android.music.model.CommonHeaderCollectionItem r1 = (com.apple.android.music.model.CommonHeaderCollectionItem) r1
            java.lang.String r1 = r1.getTitle()
            boolean r1 = r12.equals(r1)
            if (r1 == 0) goto L42
            r10.enabledStateOfShows = r3
            goto L42
        L5b:
            java.util.List<com.apple.android.music.model.CommonHeaderCollectionItem> r12 = r10.headersListViewModel
            r10.generateHeadersListDataSource(r12)
            if (r11 != 0) goto L6d
            f9.g r12 = r10.dataSource
            if (r12 == 0) goto L6d
            f9.a r0 = r10.headersListDataSource
            r12.t(r0)
            r6 = r11
            goto La4
        L6d:
            boolean r12 = r10.isDownloadedMusicMode()
            r0 = 0
            if (r12 == 0) goto L8f
            f9.g r4 = new f9.g
            android.content.Context r5 = r10.getContext()
            f9.a r7 = r10.headersListDataSource
            f9.g r12 = r10.dataSource
            if (r12 != 0) goto L82
        L80:
            r8 = r0
            goto L85
        L82:
            com.apple.android.music.common.w0 r0 = r12.f58058y
            goto L80
        L85:
            r9 = 2132019298(0x7f140862, float:1.9676927E38)
            r6 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            r10.dataSource = r4
            goto La4
        L8f:
            r6 = r11
            f9.g r11 = new f9.g
            android.content.Context r12 = r10.getContext()
            f9.a r1 = r10.headersListDataSource
            f9.g r4 = r10.dataSource
            if (r4 != 0) goto L9d
            goto L9f
        L9d:
            com.apple.android.music.common.w0 r0 = r4.f58058y
        L9f:
            r11.<init>(r12, r6, r1, r0)
            r10.dataSource = r11
        La4:
            f9.g r11 = r10.dataSource
            com.apple.android.music.common.w0 r12 = r11.f58052f
            r12.f42691b = r2
            boolean r12 = r10.isDownloadedMusicMode()
            com.apple.android.music.common.w0 r11 = r11.f58051e
            r12 = r12 ^ r3
            r11.f42691b = r12
            f9.a r11 = r10.headersListDataSource
            r11.getClass()
            f9.g r11 = r10.dataSource
            boolean r12 = r10.isDownloadedMusicMode()
            com.apple.android.music.common.w0 r11 = r11.f58051e
            r12 = r12 ^ r3
            r11.f42691b = r12
            f9.g r11 = r10.dataSource
            com.apple.android.music.library.model.LibraryState r12 = r10.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r12 != r0) goto Lce
            r2 = r3
        Lce:
            r11.v(r2)
            f9.g r11 = r10.dataSource
            boolean r12 = r10.isAddMusicToPlaylistMode()
            r11.f58057x = r12
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r11 = r10.indexForLeftRightSpacingLiveData
            f9.g r12 = r10.dataSource
            int r12 = r12.r()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r11.postValue(r12)
            f9.g r11 = r10.dataSource
            r10.notifyAllDataChanged(r11, r13)
            boolean r11 = r10.isDownloadedMusicMode()
            if (r11 == 0) goto L105
            if (r6 == 0) goto Lfd
            f9.g r11 = r10.dataSource
            int r11 = r11.getItemCount()
            if (r11 != 0) goto L105
        Lfd:
            com.apple.android.music.viewmodel.DisposableEventObservable<java.lang.Boolean> r10 = r10.shouldFinishAppLiveData
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r10.postValue(r11)
            return
        L105:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r10 = r10.isEditButtonEnabledLiveData
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r10.postValue(r11)
            return
    }

    private void enableRefreshLayout(boolean r3) {
            r2 = this;
            com.apple.android.music.library.model.LibraryState r0 = r2.getCurrentLibraryState()
            java.util.Objects.toString(r0)
            r2.isAddMusicToPlaylistMode()
            if (r3 == 0) goto L2a
            com.apple.android.music.library.model.LibraryState r0 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 == r1) goto L29
            boolean r0 = p202ja.Y.g()
            if (r0 == 0) goto L29
            boolean r0 = r2.isAddMusicToPlaylistMode()
            if (r0 != 0) goto L29
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.refreshLayoutEnabledLiveData
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.postValue(r3)
        L29:
            return
        L2a:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.refreshLayoutEnabledLiveData
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.postValue(r3)
            return
    }

    private p120f9.a generateHeadersListDataSource(java.util.List<com.apple.android.music.model.CommonHeaderCollectionItem> r5) {
            r4 = this;
            boolean r0 = r4.isTablet()
            if (r0 == 0) goto L2d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.model.CommonHeaderCollectionItem r1 = new com.apple.android.music.model.CommonHeaderCollectionItem
            android.content.Context r2 = r4.getContext()
            r3 = 2132019297(0x7f140861, float:1.9676925E38)
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r2 = r2.toUpperCase()
            r1.<init>(r2)
            r0.add(r1)
            r0.addAll(r5)
            f9.a r5 = new f9.a
            r5.<init>(r0)
            r4.headersListDataSource = r5
            goto L34
        L2d:
            f9.a r0 = new f9.a
            r0.<init>(r5)
            r4.headersListDataSource = r0
        L34:
            f9.a r4 = r4.headersListDataSource
            return r4
    }

    private java.util.ArrayList<com.apple.android.music.model.CommonHeaderCollectionItem> generateHeadersListViewModel(java.util.List<com.apple.android.music.library.model.LibrarySections> r3) {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.size()
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r3.next()
            com.apple.android.music.library.model.LibrarySections r1 = (com.apple.android.music.library.model.LibrarySections) r1
            com.apple.android.music.model.CommonHeaderCollectionItem r1 = r2.getLibrarySectionItem(r1)
            r0.add(r1)
            goto Ld
        L21:
            return r0
    }

    private int getEditPlaylistSessionId() {
            r0 = this;
            r0 = 0
            return r0
    }

    private java.lang.String getLibrarySectionId(com.apple.android.music.library.model.LibrarySections r1) {
            r0 = this;
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r1 != r0) goto L7
            java.lang.String r0 = "MadeForYou"
            return r0
        L7:
            java.lang.String r0 = r1.getPlayActivityFeatureName()
            return r0
    }

    private com.apple.android.music.model.CommonHeaderCollectionItem getLibrarySectionItem(com.apple.android.music.library.model.LibrarySections r5) {
            r4 = this;
            java.util.Map<com.apple.android.music.library.model.LibrarySections, com.apple.android.music.model.CommonHeaderCollectionItem> r0 = r4.librarySectionItemsMap
            if (r0 != 0) goto Lb
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.librarySectionItemsMap = r0
        Lb:
            java.util.Map<com.apple.android.music.library.model.LibrarySections, com.apple.android.music.model.CommonHeaderCollectionItem> r0 = r4.librarySectionItemsMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L23
            java.util.Map<com.apple.android.music.library.model.LibrarySections, com.apple.android.music.model.CommonHeaderCollectionItem> r4 = r4.librarySectionItemsMap
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.model.CommonHeaderCollectionItem r4 = (com.apple.android.music.model.CommonHeaderCollectionItem) r4
            boolean r5 = r5.isEnabled()
            r4.setInLibrary(r5)
            return r4
        L23:
            android.content.Context r0 = r4.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r1 = r5.getTitleResourceId()
            java.lang.String r0 = r0.getString(r1)
            com.apple.android.music.library.LibraryPrimaryViewModel$a r1 = new com.apple.android.music.library.LibraryPrimaryViewModel$a
            boolean r2 = r4.isTablet()
            if (r2 == 0) goto L3f
            java.lang.String r0 = r0.toUpperCase()
        L3f:
            android.content.Context r2 = r4.getContext()
            android.content.res.Resources r2 = r2.getResources()
            int r3 = r5.getIconResource()
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r3)
            r1.<init>(r0, r2, r5)
            java.lang.String r0 = r4.getLibrarySectionId(r5)
            r1.setId(r0)
            java.util.Map<com.apple.android.music.library.model.LibrarySections, com.apple.android.music.model.CommonHeaderCollectionItem> r4 = r4.librarySectionItemsMap
            r4.put(r5, r1)
            return r1
    }

    private com.apple.android.music.model.CollectionItemView getLoadingStatusItem(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r4) {
            r3 = this;
            android.util.Pair<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r0 = r3.libraryLoadingEventToItemPair
            if (r0 == 0) goto L37
            java.lang.Object r0 = r0.first
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r1 = r4.f37761a
            if (r0 == r1) goto L11
            goto L37
        L11:
            android.util.Pair<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r3 = r3.libraryLoadingEventToItemPair
            java.lang.Object r3 = r3.second
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            r0 = 21
            if (r0 == r1) goto L21
            r0 = 22
            if (r0 != r1) goto L20
            goto L21
        L20:
            return r3
        L21:
            y6.c r4 = (p492y6.c) r4
            long r0 = r4.f84881d
            float r0 = (float) r0
            long r1 = r4.f84882e
            float r4 = (float) r1
            r1 = 0
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 <= 0) goto L33
            r1 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 * r1
            float r1 = r0 / r4
        L33:
            r3.setProgress(r1)
            return r3
        L37:
            com.apple.android.music.model.CollectionItemView r0 = r3.getNewLibraryLoadingStatusItem(r4)
            android.util.Pair r1 = new android.util.Pair
            int r4 = r4.f37761a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.<init>(r4, r0)
            r3.libraryLoadingEventToItemPair = r1
            return r0
    }

    private java.util.List<com.apple.android.music.model.CommonHeaderCollectionItem> getMostRecentSectionItems(java.util.List<com.apple.android.music.library.model.LibrarySections> r5) {
            r4 = this;
            com.apple.android.music.library.model.LibraryState r0 = r4.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 != r1) goto L9
            goto L28
        L9:
            com.apple.android.music.library.model.LibraryState r0 = r4.getCurrentLibraryState()
            ja.Y r1 = p202ja.Y.f60604a
            java.lang.String r1 = "state"
            kotlin.jvm.internal.l.g(r0, r1)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ja.e0 r2 = new ja.e0
            r3 = 0
            r2.<init>(r0, r3)
            java.lang.Object r0 = Nj.C1699g.d(r1, r2)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L27
            goto L28
        L27:
            r5 = r0
        L28:
            boolean r0 = r4.isTablet()
            if (r0 == 0) goto L33
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            r5.remove(r0)
        L33:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.areMusicVideosAllowed()
            if (r0 != 0) goto L42
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            r5.remove(r0)
        L42:
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>(r5)
            r4.originaLibrarySections = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.size()
            r0.<init>(r1)
            java.util.Iterator r5 = r5.iterator()
        L56:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L6a
            java.lang.Object r1 = r5.next()
            com.apple.android.music.library.model.LibrarySections r1 = (com.apple.android.music.library.model.LibrarySections) r1
            com.apple.android.music.model.CommonHeaderCollectionItem r1 = r4.getLibrarySectionItem(r1)
            r0.add(r1)
            goto L56
        L6a:
            return r0
    }

    private com.apple.android.music.model.CollectionItemView getNewLibraryLoadingStatusItem(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r4) {
            r3 = this;
            int r4 = r4.f37761a
            r0 = -1
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = 2132018650(0x7f1405da, float:1.9675613E38)
            if (r4 != r0) goto L24
            r4 = 2132018643(0x7f1405d3, float:1.9675598E38)
            java.lang.String r4 = r3.getString(r4)
            java.lang.String r0 = r3.getString(r2)
            com.apple.android.music.model.CollectionItemView r3 = r3.createBaseCollectionItemView(r4, r0, r1)
            if (r3 == 0) goto L23
            r4 = r3
            com.apple.android.music.library.LibraryPrimaryViewModel$e r4 = (com.apple.android.music.library.LibraryPrimaryViewModel.e) r4
            r0 = 0
            r4.f43732b = r0
            r4.f43734d = r0
        L23:
            return r3
        L24:
            r0 = 4
            if (r4 == r0) goto L68
            r0 = 50
            if (r4 == r0) goto L58
            r0 = 30
            if (r4 == r0) goto L56
            r0 = 31
            if (r4 == r0) goto L56
            switch(r4) {
                case 61: goto L46;
                case 62: goto L46;
                case 63: goto L46;
                default: goto L36;
            }
        L36:
            r4 = 2132018642(0x7f1405d2, float:1.9675596E38)
            java.lang.String r4 = r3.getString(r4)
            java.lang.String r0 = r3.getString(r2)
            com.apple.android.music.model.CollectionItemView r3 = r3.createBaseCollectionItemView(r4, r0, r1)
            return r3
        L46:
            r4 = 2132018641(0x7f1405d1, float:1.9675594E38)
            java.lang.String r4 = r3.getString(r4)
            java.lang.String r0 = r3.getString(r2)
            com.apple.android.music.model.CollectionItemView r3 = r3.createBaseCollectionItemView(r4, r0, r1)
            return r3
        L56:
            r3 = 0
            return r3
        L58:
            r4 = 2132018644(0x7f1405d4, float:1.96756E38)
            java.lang.String r4 = r3.getString(r4)
            java.lang.String r0 = r3.getString(r2)
            com.apple.android.music.model.CollectionItemView r3 = r3.createBaseCollectionItemView(r4, r0, r1)
            return r3
        L68:
            r4 = 2132018680(0x7f1405f8, float:1.9675673E38)
            java.lang.String r4 = r3.getString(r4)
            java.lang.String r0 = r3.getString(r2)
            com.apple.android.music.model.CollectionItemView r3 = r3.createBaseCollectionItemView(r4, r0, r1)
            return r3
    }

    private p522zh.m<com.apple.android.medialibrary.results.l> getRecentsQuerySingle() {
            r6 = this;
            com.apple.android.music.library.model.LibraryState r0 = r6.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 != r1) goto L1f
            com.apple.android.medialibrary.results.l r0 = r6.recentsQueryResult
            if (r0 == 0) goto L1f
            boolean r0 = r0.h()
            if (r0 != 0) goto L1f
            com.apple.android.medialibrary.results.l r0 = r6.recentsQueryResult
            Mh.k r0 = p522zh.m.g(r0)
            zh.l r6 = r6.backgroundWorkerThread
            Mh.m r6 = r0.i(r6)
            return r6
        L1f:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L3c
            java.lang.Throwable r6 = new java.lang.Throwable
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = com.apple.android.music.library.LibraryPrimaryViewModel.TAG
            java.lang.String r2 = " : getRecentsQuerySingle: MediaLibrary is null"
            java.lang.String r0 = J3.B.a(r0, r1, r2)
            r6.<init>(r0)
            Mh.h r6 = p522zh.m.e(r6)
            return r6
        L3c:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            long r1 = r0.q0()
            int r1 = (int) r1
            com.apple.android.music.library.model.LibraryState r2 = r6.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r2 != r3) goto L65
            long r2 = r0.a0()
            com.apple.android.medialibrary.results.l r0 = r6.recentsQueryResult
            if (r0 == 0) goto L59
            int r0 = r0.k()
            long r4 = (long) r0
            goto L5e
        L59:
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L5e:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L65
            r0 = 1
            r6.forceRequeryRecentlyDownloads = r0
        L65:
            com.apple.android.music.library.model.LibraryState r0 = r6.getCurrentLibraryState()
            java.util.Objects.toString(r0)
            com.apple.android.music.library.model.LibraryState r0 = r6.getPreviousLibraryStateObserved()
            java.util.Objects.toString(r0)
            boolean r0 = r6.forceRequeryRecentlyDownloads
            if (r0 != 0) goto La2
            if (r1 == 0) goto La2
            int r0 = r6.svQueryResultVersionNumber
            if (r0 != r1) goto La2
            com.apple.android.medialibrary.results.l r0 = r6.recentsQueryResult
            if (r0 == 0) goto La2
            boolean r0 = r0.h()
            if (r0 != 0) goto La2
            com.apple.android.music.library.model.LibraryState r0 = r6.getPreviousLibraryStateObserved()
            com.apple.android.music.library.model.LibraryState r1 = r6.getCurrentLibraryState()
            if (r0 == r1) goto L92
            goto La2
        L92:
            r6.isDownloadedMusicMode()
            com.apple.android.medialibrary.results.l r0 = r6.recentsQueryResult
            Mh.k r0 = p522zh.m.g(r0)
            zh.l r6 = r6.backgroundWorkerThread
            Mh.m r6 = r0.i(r6)
            return r6
        La2:
            r6.isDownloadedMusicMode()
            r0 = 0
            r6.forceRequeryRecentlyDownloads = r0
            boolean r0 = r6.isDownloadedMusicMode()
            if (r0 == 0) goto Lcd
            com.apple.android.music.library.model.LibraryState r0 = r6.getCurrentLibraryState()
            r6.setPreviousLibraryStateObserved(r0)
            com.apple.android.music.library.model.LibraryQueryHelper r0 = new com.apple.android.music.library.model.LibraryQueryHelper
            boolean r1 = r6.isDownloadedMusicMode()
            r0.<init>(r1)
            com.apple.android.music.library.model.LibraryState r1 = r6.getCurrentLibraryState()
            zh.m r0 = r0.getLibraryRecentlyDownloaded(r1)
            zh.l r6 = r6.backgroundWorkerThread
            Mh.m r6 = r0.i(r6)
            return r6
        Lcd:
            com.apple.android.music.library.model.LibraryState r0 = r6.getCurrentLibraryState()
            r6.setPreviousLibraryStateObserved(r0)
            com.apple.android.music.library.model.LibraryQueryHelper r0 = new com.apple.android.music.library.model.LibraryQueryHelper
            boolean r1 = r6.isDownloadedMusicMode()
            r0.<init>(r1)
            com.apple.android.music.library.model.LibraryState r1 = r6.getCurrentLibraryState()
            zh.m r0 = r0.getLibraryRecentlyAdded(r1)
            zh.l r6 = r6.backgroundWorkerThread
            Mh.m r6 = r0.i(r6)
            return r6
    }

    private p522zh.m<java.util.List<com.apple.android.music.library.model.LibrarySections>> getSectionHeaderListSingle(java.util.List<com.apple.android.music.library.model.LibrarySections> r3) {
            r2 = this;
            boolean r0 = r2.isTablet()
            if (r0 == 0) goto L15
            com.apple.android.music.library.model.LibraryState r0 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r0 != r1) goto L15
            if (r3 == 0) goto L15
            Mh.k r2 = p522zh.m.g(r3)
            return r2
        L15:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = new com.apple.android.music.library.model.LibraryQueryHelper
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.library.model.LibraryState r1 = r2.getCurrentLibraryState()
            zh.m r3 = r0.getSectionsToShow(r3, r1)
            zh.l r2 = r2.backgroundWorkerThread
            Mh.m r2 = r3.i(r2)
            return r2
    }

    private java.util.List<com.apple.android.music.library.model.LibrarySections> getUserSelectedSectionHeaders(boolean r11) {
            r10 = this;
            r0 = 1
            boolean r1 = p202ja.Y.f60602N
            if (r1 == 0) goto L8
            java.util.List<? extends android.util.Pair<java.lang.Integer, java.lang.Boolean>> r1 = p202ja.Y.f60601M
            goto L2e
        L8:
            ja.Y r1 = p202ja.Y.f60604a
            monitor-enter(r1)
            boolean r2 = p202ja.Y.f60602N     // Catch: java.lang.Throwable -> L14
            if (r2 == 0) goto L17
            java.util.List<? extends android.util.Pair<java.lang.Integer, java.lang.Boolean>> r2 = p202ja.Y.f60601M     // Catch: java.lang.Throwable -> L14
            monitor-exit(r1)
        L12:
            r1 = r2
            goto L2e
        L14:
            r10 = move-exception
            goto L15f
        L17:
            Xj.c r2 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L14
            Xj.b r2 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L14
            ja.b0 r3 = new ja.b0     // Catch: java.lang.Throwable -> L14
            r4 = 2
            r5 = 0
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L14
            java.lang.Object r2 = Nj.C1699g.d(r2, r3)     // Catch: java.lang.Throwable -> L14
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L14
            p202ja.Y.f60601M = r2     // Catch: java.lang.Throwable -> L14
            p202ja.Y.f60602N = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r1)
            goto L12
        L2e:
            r10.userSelectedPositionToEnabledList = r1
            boolean r1 = r10.isTablet()
            if (r1 != 0) goto L48
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r1 = r10.userSelectedPositionToEnabledList
            if (r1 == 0) goto L48
            int r1 = r1.size()
            com.apple.android.music.library.model.LibrarySections[] r2 = com.apple.android.music.library.model.LibrarySections.values()
            int r2 = r2.length
            if (r1 == r2) goto L48
            r10.repairLibrarySections()
        L48:
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r1 = r10.userSelectedPositionToEnabledList
            java.util.Objects.toString(r1)
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r1 = r10.userSelectedPositionToEnabledList
            r2 = 0
            if (r1 != 0) goto Lb3
            java.util.ArrayList r1 = new java.util.ArrayList
            com.apple.android.music.library.model.LibrarySections[] r3 = com.apple.android.music.library.model.LibrarySections.values()
            int r3 = r3.length
            r1.<init>(r3)
            boolean r3 = r10.isTablet()
            java.util.Set r3 = com.apple.android.music.library.model.LibrarySections.getDefaultEnabledSections(r3)
            com.apple.android.music.library.model.LibrarySections[] r4 = com.apple.android.music.library.model.LibrarySections.values()
            int r5 = r4.length
            r6 = r2
        L6a:
            if (r6 >= r5) goto Lb2
            r7 = r4[r6]
            boolean r8 = r3.contains(r7)
            if (r8 != 0) goto L78
            r7.setEnabled(r2)
            goto L94
        L78:
            com.apple.android.music.library.model.LibrarySections r8 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r7 != r8) goto L94
            if (r11 != 0) goto L91
            boolean r8 = r10.isDownloadsEmpty
            if (r8 != 0) goto L91
            boolean r8 = r10.isDownloadedMusicMode()
            if (r8 == 0) goto L89
            goto L91
        L89:
            boolean r8 = r10.isDownloadsEmpty
            if (r8 != 0) goto L94
            r7.setEnabled(r0)
            goto L94
        L91:
            r7.setEnabled(r2)
        L94:
            com.apple.android.music.library.model.LibraryState r8 = r10.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r9 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r8 != r9) goto La7
            com.apple.android.music.library.model.LibrarySections r8 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r7 != r8) goto La3
            r7.setEnabled(r2)
        La3:
            r1.add(r7)
            goto Lb0
        La7:
            boolean r8 = r7.isEnabled()
            if (r8 == 0) goto Lb0
            r1.add(r7)
        Lb0:
            int r6 = r6 + r0
            goto L6a
        Lb2:
            return r1
        Lb3:
            com.apple.android.music.library.model.LibraryState r11 = r10.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r11 != r1) goto Lf3
            java.util.ArrayList r11 = new java.util.ArrayList
            com.apple.android.music.library.model.LibrarySections[] r0 = com.apple.android.music.library.model.LibrarySections.values()
            int r0 = r0.length
            r11.<init>(r0)
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r10 = r10.userSelectedPositionToEnabledList
            java.util.Iterator r10 = r10.iterator()
        Lcb:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lf2
            java.lang.Object r0 = r10.next()
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r1 = r0.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r1)
            java.lang.Object r0 = r0.second
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1.setEnabled(r0)
            r11.add(r1)
            goto Lcb
        Lf2:
            return r11
        Lf3:
            java.util.ArrayList r11 = new java.util.ArrayList
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r1 = r10.userSelectedPositionToEnabledList
            int r1 = r1.size()
            r11.<init>(r1)
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r1 = r10.userSelectedPositionToEnabledList
            java.util.Iterator r1 = r1.iterator()
        L104:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L15e
            java.lang.Object r3 = r1.next()
            android.util.Pair r3 = (android.util.Pair) r3
            java.lang.Object r4 = r3.first
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r4)
            com.apple.android.music.library.model.LibraryState r5 = r10.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.NORMAL
            if (r5 == r6) goto L12f
            com.apple.android.music.library.model.LibraryState r5 = r10.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r5 != r6) goto L12d
            goto L12f
        L12d:
            r5 = r2
            goto L130
        L12f:
            r5 = r0
        L130:
            if (r5 == 0) goto L13c
            java.lang.Object r6 = r3.second
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L13e
        L13c:
            if (r5 != 0) goto L14d
        L13e:
            java.lang.Object r3 = r3.second
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r4.setEnabled(r3)
            r11.add(r4)
            goto L104
        L14d:
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r4 != r3) goto L104
            boolean r3 = r10.shouldShowDownloadedLibrarySection(r4)
            if (r3 == 0) goto L104
            r4.setEnabled(r0)
            r11.add(r4)
            goto L104
        L15e:
            return r11
        L15f:
            monitor-exit(r1)
            throw r10
    }

    private boolean ignoreUpdateEvent(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r3) {
            r2 = this;
            com.apple.android.music.library.model.LibraryState r2 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            r1 = 1
            if (r2 != r0) goto La
            return r1
        La:
            int r2 = r3.f37761a
            if (r2 == 0) goto L2c
            if (r2 == r1) goto L2c
            r3 = 2
            if (r2 == r3) goto L2c
            r3 = 3
            if (r2 == r3) goto L2c
            r3 = 10
            if (r2 == r3) goto L2c
            r3 = 60
            if (r2 == r3) goto L2c
            r3 = 101(0x65, float:1.42E-43)
            if (r2 == r3) goto L2c
            r3 = 19
            if (r2 == r3) goto L2c
            r3 = 20
            if (r2 == r3) goto L2c
            r2 = 0
            return r2
        L2c:
            return r1
    }

    private void initBanner(com.apple.android.music.model.CollectionItemView r3, com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r4) {
            r2 = this;
            int r2 = r4.f37761a
            r4 = 50
            r0 = 0
            r1 = 1
            if (r2 != r4) goto L11
            if (r3 == 0) goto L11
            r4 = r3
            com.apple.android.music.library.LibraryPrimaryViewModel$e r4 = (com.apple.android.music.library.LibraryPrimaryViewModel.e) r4
            r4.f43732b = r1
            r4.f43734d = r0
        L11:
            r4 = 4
            if (r2 != r4) goto L1c
            if (r3 == 0) goto L1c
            com.apple.android.music.library.LibraryPrimaryViewModel$e r3 = (com.apple.android.music.library.LibraryPrimaryViewModel.e) r3
            r3.f43732b = r0
            r3.f43734d = r1
        L1c:
            return
    }

    private void initializeEmptyLibraryPage() {
            r4 = this;
            r0 = 0
            r4.enableRefreshLayout(r0)
            com.apple.android.medialibrary.results.l r1 = r4.recentsQueryResult
            r2 = 0
            if (r1 == 0) goto L1c
            int r1 = r1.getItemCount()
            if (r1 <= 0) goto L1c
            com.apple.android.medialibrary.results.l r1 = r4.recentsQueryResultToRelease
            if (r1 == 0) goto L16
            r1.release()
        L16:
            com.apple.android.medialibrary.results.l r1 = r4.recentsQueryResult
            r4.recentsQueryResultToRelease = r1
            r4.recentsQueryResult = r2
        L1c:
            com.apple.android.music.library.model.LibraryState r1 = r4.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r1 == r3) goto L31
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> r1 = r4.originaLibrarySections
            if (r1 == 0) goto L31
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> r1 = r4.originaLibrarySections
            com.apple.android.music.library.model.LibraryState r3 = r4.getCurrentLibraryState()
            p202ja.Y.r(r1, r3)
        L31:
            java.util.List r1 = r4.getUserSelectedSectionHeaders()
            java.util.List r1 = r4.getMostRecentSectionItems(r1)
            r4.headersListViewModel = r1
            boolean r1 = r4.isTablet()
            if (r1 == 0) goto L50
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r4.recyclerViewVisibleLiveData
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r1.postValue(r3)
            boolean r1 = r4.isTablet()
            r4.updatePage(r2, r1)
            goto L62
        L50:
            boolean r1 = r4.userStatusUpdatedDirtyFlag
            if (r1 == 0) goto L62
            com.apple.android.medialibrary.results.l r1 = r4.recentsQueryResultToRelease
            if (r1 == 0) goto L5b
            r1.release()
        L5b:
            boolean r1 = r4.isTablet()
            r4.updatePage(r2, r1)
        L62:
            r4.updatePage(r2, r0)
            return
    }

    private boolean isTablet() {
            r0 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            return r0
    }

    private /* synthetic */ void lambda$initializePage$5(java.lang.Boolean r1) throws java.lang.Throwable {
            r0 = this;
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto La
            r0.initializeEmptyLibraryPage()
            goto L10
        La:
            r0.removeEmptyState()
            r0.loadEntirePageContent()
        L10:
            r0.hideProgressBars()
            return
    }

    private /* synthetic */ java.lang.Boolean lambda$loadEntirePageContent$6(com.apple.android.medialibrary.results.l r5, java.util.List r6) throws java.lang.Throwable {
            r4 = this;
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L21
            boolean r2 = r5.h()
            if (r2 != 0) goto L21
            com.apple.android.medialibrary.results.l r2 = r4.recentsQueryResult
            if (r5 == r2) goto L30
            r4.recentsQueryResultToRelease = r2
            r4.recentsQueryResult = r5
            int r2 = r5.l()
            r4.svQueryResultVersionNumber = r2
            if (r2 <= 0) goto L1c
            r2 = r0
            goto L1d
        L1c:
            r2 = r1
        L1d:
            r4.enableRefreshLayout(r2)
            goto L31
        L21:
            com.apple.android.medialibrary.results.l r2 = r4.recentsQueryResult
            if (r2 == 0) goto L30
            int r2 = r2.l()
            int r3 = r5.l()
            if (r2 == r3) goto L30
            goto L31
        L30:
            r0 = r1
        L31:
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>(r6)
            r4.originaLibrarySections = r2
            com.apple.android.music.library.model.LibraryState r6 = r4.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r6 == r2) goto L49
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> r6 = r4.originaLibrarySections
            com.apple.android.music.library.model.LibraryState r2 = r4.getCurrentLibraryState()
            p202ja.Y.r(r6, r2)
        L49:
            f9.g r6 = r4.dataSource
            java.util.Objects.toString(r6)
            boolean r6 = r4.isTablet()
            if (r6 != 0) goto L65
            f9.g r6 = r4.dataSource
            if (r6 == 0) goto L5c
            boolean r6 = r4.userStatusUpdatedDirtyFlag
            if (r6 == 0) goto L65
        L5c:
            com.apple.android.medialibrary.results.l r6 = r4.recentsQueryResultToRelease
            if (r6 == 0) goto L63
            r6.release()
        L63:
            r4.userStatusUpdatedDirtyFlag = r1
        L65:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r6 = r4.progressLoaderLiveData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r6.postValue(r1)
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> r6 = r4.originaLibrarySections
            r4.updatePage(r5, r6, r0)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
    }

    private static /* synthetic */ java.lang.Boolean lambda$loadEntirePageContent$7(java.lang.Throwable r0) throws java.lang.Throwable {
            r0.toString()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
    }

    private static /* synthetic */ void lambda$loadEntirePageContent$8(java.lang.Boolean r0) throws java.lang.Throwable {
            return
    }

    private /* synthetic */ void lambda$onStart$10(p452w6.c r1) throws java.lang.Throwable {
            r0 = this;
            r0.onCloudServiceUpdate(r1)
            return
    }

    private p522zh.j lambda$onStart$9(java.lang.Boolean r1) throws java.lang.Throwable {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            Xh.b r1 = r1.f37788r
            zh.l r0 = r0.backgroundWorkerThread
            Kh.p r0 = r1.i(r0)
            return r0
    }

    private /* synthetic */ void lambda$refresh$0(com.apple.android.medialibrary.results.SVMediaError r1) throws java.lang.Throwable {
            r0 = this;
            r1 = 0
            r0.isRefreshingLibrary = r1
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.refreshLayoutIsRefreshingMutableLiveData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.postValue(r1)
            return
    }

    private /* synthetic */ void lambda$refresh$1(java.lang.Throwable r1) throws java.lang.Throwable {
            r0 = this;
            r1 = 0
            r0.isRefreshingLibrary = r1
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.refreshLayoutIsRefreshingMutableLiveData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.postValue(r1)
            return
    }

    private /* synthetic */ java.util.List lambda$refreshHeaders$2() throws java.lang.Exception {
            r1 = this;
            java.util.List r0 = r1.getUserSelectedSectionHeaders()
            java.util.List r1 = r1.getMostRecentSectionItems(r0)
            return r1
    }

    private /* synthetic */ void lambda$refreshHeaders$3(java.util.List r1) throws java.lang.Throwable {
            r0 = this;
            r0.headersListViewModel = r1
            java.util.List<com.apple.android.music.model.CommonHeaderCollectionItem> r1 = r0.headersListViewModel
            r0.generateHeadersListDataSource(r1)
            f9.a r1 = r0.headersListDataSource
            r0.notifyHeaderChanged(r1)
            return
    }

    private static /* synthetic */ void lambda$refreshHeaders$4(java.lang.Throwable r0) throws java.lang.Throwable {
            return
    }

    private void lambda$refreshRecentlyAddedOnly$11(com.apple.android.medialibrary.results.l r5) throws java.lang.Throwable {
            r4 = this;
            if (r5 == 0) goto L45
            boolean r0 = r5.h()
            if (r0 != 0) goto L45
            f9.g r0 = new f9.g
            android.content.Context r1 = r4.getContext()
            f9.a r2 = r4.headersListDataSource
            f9.g r3 = r4.dataSource
            if (r3 != 0) goto L16
            r3 = 0
            goto L18
        L16:
            com.apple.android.music.common.w0 r3 = r3.f58058y
        L18:
            r0.<init>(r1, r5, r2, r3)
            r4.dataSource = r0
            boolean r5 = r4.isDownloadedMusicMode()
            com.apple.android.music.common.w0 r0 = r0.f58051e
            r1 = 1
            r5 = r5 ^ r1
            r0.f42691b = r5
            f9.g r5 = r4.dataSource
            com.apple.android.music.library.model.LibraryState r0 = r4.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 != r2) goto L32
            goto L33
        L32:
            r1 = 0
        L33:
            r5.v(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r5 = r4.indexForLeftRightSpacingLiveData
            f9.g r4 = r4.dataSource
            int r4 = r4.r()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.postValue(r4)
        L45:
            return
    }

    private void loadEntirePageContent() {
            r3 = this;
            com.apple.android.music.library.model.LibraryState r0 = r3.getCurrentLibraryState()
            java.util.Objects.toString(r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.LibraryPrimaryViewModel$f<f9.g>> r0 = r3.mainDataSourceMutableLiveData
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L16
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r3.progressLoaderLiveData
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.postValue(r1)
        L16:
            zh.m r0 = r3.getRecentsQuerySingle()
            java.util.List r1 = r3.getUserSelectedSectionHeaders()
            zh.m r1 = r3.getSectionHeaderListSingle(r1)
            zh.l r2 = r3.backgroundWorkerThread
            Mh.m r1 = r1.i(r2)
            J4.P2 r2 = new J4.P2
            r2.<init>(r3)
            r0.getClass()
            zh.m r0 = p522zh.m.m(r0, r1, r2)
            Hd.a r1 = new Hd.a
            r2 = 6
            r1.<init>(r2)
            Mh.n r2 = new Mh.n
            r2.<init>(r0, r1)
            Hd.b r0 = new Hd.b
            r1 = 7
            r0.<init>(r1)
            com.apple.android.music.common.D0 r1 = new com.apple.android.music.common.D0
            r1.<init>()
            com.apple.android.music.common.D0$a r1 = r1.a()
            Hh.f r0 = r2.j(r0, r1)
            Ah.a r3 = r3.compositeDisposable
            r3.c(r0)
            return
    }

    public static /* synthetic */ void n(com.apple.android.music.library.LibraryPrimaryViewModel r0, java.lang.Boolean r1) {
            r0.lambda$initializePage$5(r1)
            return
    }

    private void notifyAllDataChanged(p120f9.g r2) {
            r1 = this;
            r0 = 0
            r1.notifyAllDataChanged(r2, r0)
            return
    }

    private void notifyAllDataChanged(p120f9.g r3, boolean r4) {
            r2 = this;
            com.apple.android.music.library.LibraryPrimaryViewModel$f r0 = new com.apple.android.music.library.LibraryPrimaryViewModel$f
            com.apple.android.music.model.CollectionItemView r3 = r3.clone()
            f9.g r3 = (p120f9.g) r3
            r0.<init>(r3, r4)
            androidx.lifecycle.MutableLiveData r3 = r2.getShowErrorLiveData()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r3.postValue(r1)
            r2.restoreDisplayOfflineBanner()
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.LibraryPrimaryViewModel$f<f9.g>> r3 = r2.mainDataSourceMutableLiveData
            r3.postValue(r0)
            boolean r3 = r2.isTablet()
            if (r3 == 0) goto L27
            f9.a r3 = r2.headersListDataSource
            r2.notifyHeaderChanged(r3, r4)
        L27:
            return
    }

    private void notifyHeaderChanged(p120f9.a r2) {
            r1 = this;
            r0 = 0
            r1.notifyHeaderChanged(r2, r0)
            return
    }

    private void notifyHeaderChanged(p120f9.a r2, boolean r3) {
            r1 = this;
            if (r2 == 0) goto L12
            com.apple.android.music.library.LibraryPrimaryViewModel$f r0 = new com.apple.android.music.library.LibraryPrimaryViewModel$f
            com.apple.android.music.model.CollectionItemView r2 = r2.clone()
            f9.a r2 = (p120f9.a) r2
            r0.<init>(r2, r3)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.LibraryPrimaryViewModel$f<f9.a>> r2 = r1.headerSourceMutableLiveData
            r2.postValue(r0)
        L12:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.isEditButtonEnabledLiveData
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.postValue(r2)
            return
    }

    public static /* synthetic */ void o(com.apple.android.music.library.LibraryPrimaryViewModel r0, java.util.List r1) {
            r0.lambda$refreshHeaders$3(r1)
            return
    }

    public static /* synthetic */ java.util.List p(com.apple.android.music.library.LibraryPrimaryViewModel r0) {
            java.util.List r0 = r0.lambda$refreshHeaders$2()
            return r0
    }

    public static /* synthetic */ void q(com.apple.android.music.library.LibraryPrimaryViewModel r0, p452w6.c r1) {
            r0.lambda$onStart$10(r1)
            return
    }

    public static /* synthetic */ void r(java.lang.Throwable r0) {
            lambda$refreshHeaders$4(r0)
            return
    }

    private void refreshActionBarTitle() {
            r0 = this;
            return
    }

    private void removeLoadingBanner() {
            r1 = this;
            f9.g r1 = r1.dataSource
            r0 = 1
            r1.removeItemAt(r0)
            return
    }

    private void repairLibrarySections() {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
        L7:
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r3 = r8.userSelectedPositionToEnabledList
            int r3 = r3.size()
            if (r2 >= r3) goto L21
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r3 = r8.userSelectedPositionToEnabledList
            java.lang.Object r3 = r3.get(r2)
            android.util.Pair r3 = (android.util.Pair) r3
            java.lang.Object r3 = r3.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            r0.add(r3)
            int r2 = r2 + 1
            goto L7
        L21:
            com.apple.android.music.library.model.LibrarySections[] r2 = com.apple.android.music.library.model.LibrarySections.values()
            int r3 = r2.length
        L26:
            if (r1 >= r3) goto L59
            r4 = r2[r1]
            int r5 = r4.getPosition()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r5 = r0.contains(r5)
            if (r5 != 0) goto L56
            r4.toString()
            r4.getPosition()
            r5 = 1
            r4.setEnabled(r5)
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r5 = r8.userSelectedPositionToEnabledList
            android.util.Pair r6 = new android.util.Pair
            int r4 = r4.getPosition()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r6.<init>(r4, r7)
            r5.add(r6)
        L56:
            int r1 = r1 + 1
            goto L26
        L59:
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r8 = r8.userSelectedPositionToEnabledList
            p202ja.Y.y(r8)
            return
    }

    public static /* synthetic */ java.lang.Boolean s(java.lang.Throwable r0) {
            java.lang.Boolean r0 = lambda$loadEntirePageContent$7(r0)
            return r0
    }

    private boolean shouldRegisterCloudServiceUpdateListener() {
            r2 = this;
            boolean r0 = r2.isTablet()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            Ah.b r2 = r2.cloudEventDisposable
            if (r2 == 0) goto L14
            boolean r2 = r2.e()
            if (r2 == 0) goto L13
            goto L14
        L13:
            return r1
        L14:
            r2 = 1
            return r2
    }

    private boolean shouldShowDownloadedLibrarySection(com.apple.android.music.library.model.LibrarySections r3) {
            r2 = this;
            com.apple.android.music.library.model.LibraryState r0 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.NORMAL
            if (r0 == r1) goto L10
            com.apple.android.music.library.model.LibraryState r0 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r0 != r1) goto L37
        L10:
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r3 != r0) goto L37
            ja.Y r3 = p202ja.Y.f60604a
            r3.getClass()
            ja.E0 r3 = p202ja.Y.j()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r1 = p202ja.Y.f60606c
            java.lang.Object r3 = r3.d(r1, r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L37
            boolean r3 = r2.isDownloadsEmpty
            if (r3 != 0) goto L37
            boolean r2 = r2.isLibraryEmpty
            if (r2 != 0) goto L37
            r2 = 1
            return r2
        L37:
            r2 = 0
            return r2
    }

    public static /* synthetic */ void t(java.lang.Boolean r0) {
            lambda$loadEntirePageContent$8(r0)
            return
    }

    public static /* synthetic */ java.lang.Boolean u(com.apple.android.music.library.LibraryPrimaryViewModel r0, com.apple.android.medialibrary.results.l r1, java.util.List r2) {
            java.lang.Boolean r0 = r0.lambda$loadEntirePageContent$6(r1, r2)
            return r0
    }

    private void updatePage(com.apple.android.medialibrary.results.l r1, java.util.List<com.apple.android.music.library.model.LibrarySections> r2, boolean r3) {
            r0 = this;
            r0.createDataSourceForPage(r1, r2, r3)
            return
    }

    private void updatePage(com.apple.android.medialibrary.results.l r3, boolean r4) {
            r2 = this;
            com.apple.android.music.library.model.LibraryState r0 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 != r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            java.util.List r0 = r2.getUserSelectedSectionHeaders(r0)
            r2.createDataSourceForPage(r3, r0, r4)
            return
    }

    private void updatePageForEditMode() {
            r2 = this;
            java.util.List r0 = r2.getUserSelectedSectionHeaders()
            zh.m r0 = r2.getSectionHeaderListSingle(r0)
            zh.l r1 = r2.backgroundWorkerThread
            Mh.m r0 = r0.i(r1)
            com.apple.android.music.library.LibraryPrimaryViewModel$d r1 = new com.apple.android.music.library.LibraryPrimaryViewModel$d
            r1.<init>(r2)
            Fh.a$j r2 = Fh.a.f4432e
            r0.j(r1, r2)
            return
    }

    private void updatePersistedSections() {
            r3 = this;
            f9.g r0 = r3.dataSource
            com.apple.android.music.common.w0 r0 = r0.f58053g
            boolean r1 = r0 instanceof p120f9.a
            r2 = 0
            if (r1 != 0) goto Lb
            r0 = r2
            goto Ld
        Lb:
            f9.a r0 = (p120f9.a) r0
        Ld:
            if (r0 != 0) goto L10
            return
        L10:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            f9.g r3 = r3.dataSource
            com.apple.android.music.common.w0 r3 = r3.f58053g
            boolean r1 = r3 instanceof p120f9.a
            if (r1 != 0) goto L1e
            goto L21
        L1e:
            r2 = r3
            f9.a r2 = (p120f9.a) r2
        L21:
            java.util.List r3 = r2.o()
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.Iterator r3 = r3.iterator()
        L2b:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L43
            java.lang.Object r1 = r3.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r1)
            r0.add(r1)
            goto L2b
        L43:
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.NORMAL
            p202ja.Y.r(r0, r3)
            return
    }

    private void updateSubscriptionUpsellButton() {
            r0 = this;
            return
    }

    private void updateUpsellButton() {
            r0 = this;
            return
    }

    public static /* synthetic */ p522zh.j v(com.apple.android.music.library.LibraryPrimaryViewModel r0, java.lang.Boolean r1) {
            zh.j r0 = r0.lambda$onStart$9(r1)
            return r0
    }

    public static /* synthetic */ void w(com.apple.android.music.library.LibraryPrimaryViewModel r0, com.apple.android.medialibrary.results.l r1) {
            r0.lambda$refreshRecentlyAddedOnly$11(r1)
            return
    }

    public static /* synthetic */ void x(com.apple.android.music.library.LibraryPrimaryViewModel r0, java.lang.Throwable r1) {
            r0.lambda$refresh$1(r1)
            return
    }

    public static /* synthetic */ void y(com.apple.android.music.library.LibraryPrimaryViewModel r0, com.apple.android.medialibrary.results.SVMediaError r1) {
            r0.lambda$refresh$0(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean z(com.apple.android.music.library.LibraryPrimaryViewModel r0) {
            boolean r0 = r0.isDownloadsEmpty
            return r0
    }

    public void commitChangesToLibraryHeader() {
            r2 = this;
            f9.g r0 = r2.dataSource
            com.apple.android.music.common.w0 r0 = r0.f58053g
            boolean r1 = r0 instanceof p120f9.a
            if (r1 != 0) goto La
            r0 = 0
            goto Lc
        La:
            f9.a r0 = (p120f9.a) r0
        Lc:
            java.util.ArrayList r0 = r0.n()
            r2.userSelectedPositionToEnabledList = r0
            p202ja.Y.y(r0)
            r2.updatePersistedSections()
            return
    }

    public void configurePageTopUI() {
            r3 = this;
            boolean r0 = A.b.g()
            r1 = 0
            if (r0 == 0) goto L48
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 == 0) goto L48
            boolean r0 = p202ja.Y.g()
            if (r0 == 0) goto L34
            boolean r0 = r3.isDownloadedMusicMode()
            if (r0 != 0) goto L24
            boolean r0 = r3.isAddMusicToPlaylistMode()
            if (r0 == 0) goto L34
        L24:
            r3.refreshActionBarTitle()
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r3.viewPagerTabsColorLiveData
            r2 = 2131100656(0x7f0603f0, float:1.78137E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.postValue(r2)
            goto L4b
        L34:
            r3.refreshActionBarTitle()
            r0 = 1
            r3.enableRefreshLayout(r0)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r3.viewPagerTabsColorLiveData
            r2 = 2131099697(0x7f060031, float:1.7811755E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.postValue(r2)
            goto L4b
        L48:
            r3.enableRefreshLayout(r1)
        L4b:
            r3.updateViewLibraryStatus()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            boolean r0 = r0.isLoggedIn()
            if (r0 != 0) goto L6a
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 != 0) goto L6a
            r3.enableRefreshLayout(r1)
        L6a:
            return
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getCanViewLibraryLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.canViewLibraryLiveData
            return r0
    }

    public com.apple.android.music.library.model.LibraryState getCurrentLibraryState() {
            r0 = this;
            com.apple.android.music.library.model.LibraryViewModel r0 = r0.libraryViewModel
            androidx.lifecycle.MutableLiveData r0 = r0.getLibraryStateLiveData()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library.model.LibraryState r0 = (com.apple.android.music.library.model.LibraryState) r0
            return r0
    }

    public int getEditPlaylistSessionTrackCount() {
            r0 = this;
            J6.f r0 = r0.getPlaylistSession()
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = r0.numOfItems()
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.String> getHeaderLinkTextLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.headerLinkTextLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<com.apple.android.music.library.LibraryPrimaryViewModel.f<p120f9.a>> getHeaderSourceMutableLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.LibraryPrimaryViewModel$f<f9.a>> r0 = r0.headerSourceMutableLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getIndexForLeftRightSpacingLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.indexForLeftRightSpacingLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getIsEditButtonEnabledLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isEditButtonEnabledLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<com.apple.android.music.library.LibraryPrimaryViewModel.f<p120f9.g>> getMainDataSourceMutableLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.LibraryPrimaryViewModel$f<f9.g>> r0 = r0.mainDataSourceMutableLiveData
            return r0
    }

    public java.util.List<com.apple.android.music.library.model.LibrarySections> getOriginaLibrarySections() {
            r0 = this;
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> r0 = r0.originaLibrarySections
            return r0
    }

    public J6.f getPlaylistSession() {
            r2 = this;
            com.apple.android.music.viewmodel.b r2 = r2.activityLevelAttributesReaderWriterInterface
            r0 = 32
            java.lang.Class<J6.f> r1 = J6.f.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            J6.f r2 = (J6.f) r2
            return r2
    }

    public int getPlaylistTrackCount() {
            r0 = this;
            int r0 = r0.playlistTrackCount
            return r0
    }

    public com.apple.android.music.library.model.LibraryState getPreviousLibraryStateObserved() {
            r0 = this;
            com.apple.android.music.library.model.LibraryViewModel r0 = r0.libraryViewModel
            com.apple.android.music.library.model.LibraryState r0 = r0.getPreviousLibraryStateObserved()
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getProgressLoaderLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.progressLoaderLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getRecyclerViewVisibleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.recyclerViewVisibleLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getRefreshLayoutEnabledLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.refreshLayoutEnabledLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getRefreshLayoutIsRefreshingMutableLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.refreshLayoutIsRefreshingMutableLiveData
            return r0
    }

    public com.apple.android.music.viewmodel.DisposableEventObservable<java.lang.Boolean> getShouldFinishAppLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.DisposableEventObservable<java.lang.Boolean> r0 = r0.shouldFinishAppLiveData
            return r0
    }

    public java.util.List<com.apple.android.music.library.model.LibrarySections> getUserSelectedSectionHeaders() {
            r1 = this;
            r0 = 0
            java.util.List r1 = r1.getUserSelectedSectionHeaders(r0)
            return r1
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getViewPagerTabsColorLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.viewPagerTabsColorLiveData
            return r0
    }

    public void hideEditModeState() {
            r2 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r2.headerLinkTextLiveData
            r1 = 2132018590(0x7f14059e, float:1.967549E38)
            java.lang.String r1 = r2.getString(r1)
            r0.postValue(r1)
            r0 = 1
            r2.enableRefreshLayout(r0)
            f9.g r0 = r2.dataSource
            if (r0 != 0) goto L15
            goto L21
        L15:
            com.apple.android.music.common.w0 r0 = r0.f58053g
            boolean r1 = r0 instanceof p120f9.a
            if (r1 != 0) goto L1d
            r0 = 0
            goto L1f
        L1d:
            f9.a r0 = (p120f9.a) r0
        L1f:
            if (r0 != 0) goto L22
        L21:
            return
        L22:
            r2.updateDataSourceForEditMode()
            return
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void hideRefreshAnimation() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.refreshLayoutIsRefreshingMutableLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.postValue(r0)
            return
    }

    public void ignoreAllLibraryImportUpdates(boolean r2) {
            r1 = this;
            r1.ignoreAllLibraryImportUpdates = r2
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            r0 = 0
            r2.<init>(r0)
            r1.refreshLoadingStatusBanner(r2)
            return
    }

    public void initUI() {
            r5 = this;
            r5.configurePageTopUI()
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            r5.isUserEnabled = r1
            boolean r1 = A.b.g()
            boolean r2 = r5.isUserEnabled
            r3 = 0
            if (r1 == 0) goto Laa
            if (r2 == 0) goto Laa
            if (r0 != 0) goto L24
            r0 = 0
            r5.showErrorView(r0)
            return
        L24:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.results.SVMediaError r1 = r0.f37782k
            if (r1 == 0) goto L5f
            boolean r1 = r0.E()
            if (r1 != 0) goto L5f
            com.apple.android.medialibrary.results.SVMediaError r1 = r0.f37782k
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r1.code()
            r1.name()
            com.apple.android.medialibrary.results.SVMediaError r1 = r0.f37782k
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r1.code()
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.DeviceOutOfMemory
            if (r1 != r2) goto L47
            r5.showErrorView(r2)
            return
        L47:
            com.apple.android.medialibrary.results.SVMediaError r1 = r0.f37782k
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r1.code()
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            if (r1 != r2) goto L5b
            com.apple.android.medialibrary.results.SVMediaError r0 = r0.f37782k
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r0.code()
            r5.showErrorView(r0)
            return
        L5b:
            r5.showErrorView(r3)
            return
        L5f:
            boolean r1 = F9.o.t()
            r2 = 1
            if (r1 == 0) goto L75
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            java.util.Objects.toString(r0)
            r5.hideProgressBars()
            r5.showContent()
            p202ja.Y.x(r2)
            return
        L75:
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1 = r5.getLatestUpdateEvent()
            java.util.Objects.toString(r1)
            boolean r1 = r5.canLoadContent()
            if (r1 != 0) goto L86
            r5.showContent()
            return
        L86:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r5.libraryProgressLoaderVisibileLiveData
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r1.postValue(r4)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r5.libraryProgressLoaderisIndeterminateLiveData
            r1.postValue(r4)
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1 = r5.getLatestUpdateEvent()
            if (r1 != 0) goto La2
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            java.lang.String r0 = r5.getStatusTextToDisplay(r0)
            r5.updateMainLoader(r2, r0, r3)
            return
        La2:
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r5.getLatestUpdateEvent()
            r5.updateMainLoaderWithEvent(r0)
            return
        Laa:
            com.apple.android.music.model.subscription.MusicReason r0 = p202ja.a1.h()
            com.apple.android.music.model.subscription.MusicReason r1 = com.apple.android.music.model.subscription.MusicReason.INVALID_TOKEN
            if (r0 != r1) goto Lb9
            r5.showExpiredTokenErrorView()
            r5.showErrorView(r3)
            return
        Lb9:
            p202ja.Y.x(r3)
            r5.hideProgressBars()
            boolean r0 = r5.upsellMode
            if (r0 != 0) goto Lc7
            r5.showUpsellContent()
            return
        Lc7:
            f9.g r0 = r5.dataSource
            java.util.Objects.toString(r0)
            r5.updateSubscriptionUpsellButton()
            return
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void initializePage() {
            r3 = this;
            zh.m r0 = r3.checkForEmptyLibraryObs()
            I3.F r1 = new I3.F
            r2 = 6
            r1.<init>(r3, r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.f r0 = r0.j(r1, r2)
            Ah.a r3 = r3.compositeDisposable
            r3.c(r0)
            return
    }

    public boolean isAddMusicToPlaylistMode() {
            r1 = this;
            com.apple.android.music.viewmodel.b r0 = r1.activityLevelAttributesReaderWriterInterface
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r1 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r1)
            boolean r1 = r1.isAddMusicMode()
            return r1
    }

    public boolean isDownloadedMusicMode() {
            r1 = this;
            com.apple.android.music.viewmodel.b r0 = r1.activityLevelAttributesReaderWriterInterface
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r1 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r1)
            boolean r1 = r1.isDownloadMode()
            return r1
    }

    public boolean needsUpdate() {
            r5 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            boolean r1 = r5.shouldRefreshLibraryOnRevisionUpdate
            if (r1 != 0) goto L1c
            int r5 = r5.svQueryResultVersionNumber
            if (r5 == 0) goto L1a
            if (r0 == 0) goto L1a
            long r1 = (long) r5
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            long r3 = r0.q0()
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L1a
            goto L1c
        L1a:
            r5 = 0
            return r5
        L1c:
            r5 = 1
            return r5
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            super.onCleared()
            Ah.a r0 = r1.compositeDisposable
            if (r0 == 0) goto La
            r0.d()
        La:
            f9.g r0 = r1.dataSource
            if (r0 == 0) goto L11
            r0.release()
        L11:
            com.apple.android.medialibrary.results.l r0 = r1.recentsQueryResult
            if (r0 == 0) goto L18
            r0.release()
        L18:
            com.apple.android.medialibrary.results.l r0 = r1.recentsQueryResultToRelease
            if (r0 == 0) goto L22
            r0.release()
            r0 = 0
            r1.recentsQueryResultToRelease = r0
        L22:
            Ah.a r1 = r1.compositeDisposable
            r1.d()
            return
    }

    public void onCloudServiceUpdate(p452w6.c r3) {
            r2 = this;
            boolean r0 = r2.needsUpdate()
            w6.c$a r3 = r3.f80338a
            w6.c$a r1 = w6.c.a.REVISION_NUMBER_UPDATE
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L16
            if (r0 == 0) goto L16
            r3 = 0
            r2.shouldRefreshLibraryOnRevisionUpdate = r3
            r2.initializePage()
        L16:
            return
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void onMediaLibraryStateUpdate(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r1) {
            r0 = this;
            boolean r1 = r0.upsellMode
            if (r1 == 0) goto Ld
            r1 = 0
            r0.upsellMode = r1
            r1 = 1
            r0.userStatusUpdatedDirtyFlag = r1
            r0.initUI()
        Ld:
            return
    }

    public void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1) {
            r0 = this;
            r1 = 1
            r0.shouldRefreshLibraryOnRevisionUpdate = r1
            boolean r1 = r0.canLoadContent()
            if (r1 != 0) goto Lc
            r0.initializePage()
        Lc:
            return
    }

    public void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r4) {
            r3 = this;
            com.apple.android.music.library.model.LibraryState r4 = r3.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            r1 = 1
            if (r4 != r0) goto La
            goto L33
        La:
            com.apple.android.music.library.model.LibraryState r4 = r3.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.NORMAL
            r2 = 0
            if (r4 != r0) goto L32
            java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> r4 = r3.userSelectedPositionToEnabledList
            if (r4 == 0) goto L23
            java.util.List r4 = r3.getUserSelectedSectionHeaders()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            boolean r4 = r4.contains(r0)
            if (r4 == 0) goto L32
        L23:
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> r4 = r3.originaLibrarySections
            if (r4 == 0) goto L32
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> r4 = r3.originaLibrarySections
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            boolean r4 = r4.contains(r0)
            if (r4 != 0) goto L32
            goto L33
        L32:
            r1 = r2
        L33:
            if (r1 == 0) goto L38
            r3.initializePage()
        L38:
            return
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void onStart() {
            r7 = this;
            super.onStart()
            r0 = 0
            r7.upsellMode = r0
            com.apple.android.music.library.model.LibraryState r1 = r7.getCurrentLibraryState()
            java.util.Objects.toString(r1)
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> r1 = r7.originaLibrarySections
            java.util.Objects.toString(r1)
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.library.model.LibrarySections> r1 = r7.originaLibrarySections
            if (r1 == 0) goto L27
            com.apple.android.music.library.model.LibraryState r1 = r7.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            if (r1 == r2) goto L26
            com.apple.android.music.library.model.LibraryState r1 = r7.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r1 != r2) goto L27
        L26:
            return
        L27:
            boolean r1 = r7.shouldRegisterCloudServiceUpdateListener()
            if (r1 == 0) goto L56
            Xh.c r1 = com.apple.android.medialibrary.library.a.f37767F
            I3.w r2 = new I3.w
            r3 = 2
            r2.<init>(r7, r3)
            r3 = 2147483647(0x7fffffff, float:NaN)
            zh.i r1 = r1.g(r2, r3)
            I3.x r2 = new I3.x
            r3 = 4
            r2.<init>(r7, r3)
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            com.apple.android.music.common.D0$a r3 = r3.a()
            Hh.i r1 = r1.j(r2, r3)
            r7.cloudEventDisposable = r1
            Ah.a r2 = r7.compositeDisposable
            r2.c(r1)
        L56:
            int r1 = r7.svQueryResultVersionNumber
            r2 = 1
            if (r1 <= 0) goto L5d
            r1 = r2
            goto L5e
        L5d:
            r1 = r0
        L5e:
            r7.enableRefreshLayout(r1)
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 == 0) goto L87
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.isReady()
            if (r1 == 0) goto L87
            int r1 = r7.svQueryResultVersionNumber
            if (r1 == 0) goto L86
            long r3 = (long) r1
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            long r5 = r1.q0()
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L87
        L86:
            r0 = r2
        L87:
            f9.g r1 = r7.dataSource
            if (r1 == 0) goto La1
            com.apple.android.music.common.w0 r1 = r1.f58052f
            boolean r1 = r1.isEnabled()
            if (r1 == 0) goto La1
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            if (r1 == 0) goto La1
            r7.userStatusUpdatedDirtyFlag = r2
            goto Lb6
        La1:
            if (r0 == 0) goto Lb6
            boolean r0 = r7.isTablet()
            if (r0 != 0) goto Lb6
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            r0.q0()
            r7.initUI()
            return
        Lb6:
            boolean r0 = r7.isTablet()
            if (r0 == 0) goto Lc8
            java.util.List<com.apple.android.music.model.CommonHeaderCollectionItem> r0 = r7.headersListViewModel
            if (r0 != 0) goto Lc4
            r7.initUI()
            return
        Lc4:
            r7.showContent()
            return
        Lc8:
            com.apple.android.medialibrary.results.l r0 = r7.recentsQueryResult
            if (r0 != 0) goto Ld0
            r7.initUI()
            return
        Ld0:
            r7.showContent()
            return
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void onStop() {
            r1 = this;
            super.onStop()
            com.apple.android.medialibrary.results.l r0 = r1.recentsQueryResultToRelease
            if (r0 == 0) goto Ld
            r0.release()
            r0 = 0
            r1.recentsQueryResultToRelease = r0
        Ld:
            return
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void onUpdateLibraryEvent(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2) {
            r1 = this;
            super.onUpdateLibraryEvent(r2)
            int r0 = r2.f37761a
            boolean r0 = r1.upsellMode
            if (r0 == 0) goto L13
            r2 = 0
            r1.upsellMode = r2
            r2 = 1
            r1.userStatusUpdatedDirtyFlag = r2
            r1.initUI()
            return
        L13:
            f9.g r0 = r1.dataSource
            if (r0 == 0) goto L20
            boolean r0 = r1.ignoreUpdateEvent(r2)
            if (r0 != 0) goto L20
            r1.refreshLoadingStatusBanner(r2)
        L20:
            return
    }

    public void parseArguments(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "intent_key_playlist_track_count"
            r1 = 0
            int r0 = r3.getInt(r0, r1)
            r2.playlistTrackCount = r0
            java.lang.String r0 = "intent_key_show_offline_banner"
            boolean r3 = r3.getBoolean(r0, r1)
            r2.setDefaultOfflineBannerVisibility(r3)
            boolean r3 = r2.isDownloadedMusicMode()
            if (r3 == 0) goto L20
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.offlineFeedbackVisibleLiveData
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.postValue(r3)
            return
        L20:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.offlineFeedbackVisibleLiveData
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.postValue(r3)
            return
    }

    public void refresh() {
            r5 = this;
            r0 = 3
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 == 0) goto L3b
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.isReady()
            if (r1 != 0) goto L14
            goto L3b
        L14:
            boolean r1 = r5.canLoadContent()
            if (r1 == 0) goto L33
            r1 = 1
            r5.isRefreshingLibrary = r1
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
            com.apple.android.medialibrary.library.MediaLibrary$g r2 = com.apple.android.medialibrary.library.MediaLibrary.g.UserInitiatedPoll
            J4.k0 r3 = new J4.k0
            r3.<init>(r5, r0)
            A6.e r4 = new A6.e
            r4.<init>(r5, r0)
            r1.l(r2, r3, r4)
            return
        L33:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r5.refreshLayoutIsRefreshingMutableLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.postValue(r0)
            return
        L3b:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r5.refreshLayoutIsRefreshingMutableLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.postValue(r0)
            return
    }

    public void refreshHeaders() {
            r4 = this;
            Ah.b r0 = r4.refreshHeadersDisposable
            if (r0 == 0) goto Le
            r0.dispose()
            Ah.a r0 = r4.compositeDisposable
            Ah.b r1 = r4.refreshHeadersDisposable
            r0.a(r1)
        Le:
            com.apple.android.music.library.b r0 = new com.apple.android.music.library.b
            r0.<init>(r4)
            Mh.j r1 = new Mh.j
            r1.<init>(r0)
            zh.l r0 = r4.backgroundWorkerThread
            Mh.o r0 = r1.l(r0)
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            J4.j0 r1 = new J4.j0
            r2 = 2
            r1.<init>(r4, r2)
            J3.A r2 = new J3.A
            r3 = 4
            r2.<init>(r3)
            Hh.f r0 = r0.j(r1, r2)
            r4.refreshHeadersDisposable = r0
            Ah.a r4 = r4.compositeDisposable
            r4.c(r0)
            return
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void refreshLoadingStatusBanner(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r4) {
            r3 = this;
            f9.g r0 = r3.dataSource
            if (r0 != 0) goto L5
            goto L5c
        L5:
            boolean r1 = r3.isRefreshingLibrary
            r2 = 1
            if (r1 != 0) goto L4a
            boolean r1 = r3.ignoreAllLibraryImportUpdates
            if (r1 == 0) goto Lf
            goto L4a
        Lf:
            com.apple.android.music.model.CollectionItemView r0 = r3.getLoadingStatusItem(r4)
            r3.initBanner(r0, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "refreshStatusBanner at pos: 1, null? "
            r4.<init>(r1)
            if (r0 != 0) goto L21
            r1 = r2
            goto L22
        L21:
            r1 = 0
        L22:
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r1 = "LPVM"
            p080dc.c.d(r1, r4, r2)
            if (r0 != 0) goto L41
            f9.g r4 = r3.dataSource
            if (r4 == 0) goto L3d
            com.apple.android.music.common.w0 r4 = r4.f58058y
            boolean r4 = r4.isEnabled()
            if (r4 != 0) goto L3d
            goto L41
        L3d:
            r3.removeLoadingBanner()
            goto L44
        L41:
            r3.addLoadingBanner(r0)
        L44:
            f9.g r4 = r3.dataSource
            r3.notifyAllDataChanged(r4, r2)
            return
        L4a:
            if (r0 == 0) goto L5c
            com.apple.android.music.common.w0 r4 = r0.f58058y
            boolean r4 = r4.isEnabled()
            if (r4 == 0) goto L5c
            r3.removeLoadingBanner()
            f9.g r4 = r3.dataSource
            r3.notifyAllDataChanged(r4, r2)
        L5c:
            return
    }

    public void refreshRecentlyAddedOnly() {
            r3 = this;
            f9.g r0 = r3.dataSource
            if (r0 != 0) goto L5
            return
        L5:
            boolean r1 = r3.shouldRefreshLibraryOnRevisionUpdate
            if (r1 != 0) goto L16
            f9.b r0 = r0.f58055j
            r1 = 0
            if (r0 == 0) goto L13
            int r0 = r0.getItemCount()
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 != 0) goto L17
        L16:
            r1 = 1
        L17:
            r3.shouldRefreshLibraryOnRevisionUpdate = r1
            zh.m r0 = r3.getRecentsQuerySingle()
            I3.v r1 = new I3.v
            r2 = 7
            r1.<init>(r3, r2)
            Dh.e r3 = F9.o.e()
            r0.j(r1, r3)
            return
    }

    public void setForceRequeryRecentlyDownloads(boolean r1) {
            r0 = this;
            r0.forceRequeryRecentlyDownloads = r1
            return
    }

    public void setLibraryViewModel(com.apple.android.music.library.model.LibraryViewModel r1) {
            r0 = this;
            r0.libraryViewModel = r1
            return
    }

    public void setPreviousLibraryStateObserved(com.apple.android.music.library.model.LibraryState r1) {
            r0 = this;
            com.apple.android.music.library.model.LibraryViewModel r0 = r0.libraryViewModel
            r0.setPreviousLibraryStateObserved(r1)
            return
    }

    public void showLibraryEdit() {
            r2 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r2.headerLinkTextLiveData
            r1 = 2132018648(0x7f1405d8, float:1.9675609E38)
            java.lang.String r1 = r2.getString(r1)
            r0.postValue(r1)
            r0 = 0
            r2.enableRefreshLayout(r0)
            r2.getUserSelectedSectionHeaders()
            r2.updateDataSourceForEditMode()
            return
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void showRefreshAnimation() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.refreshLayoutIsRefreshingMutableLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
            return
    }

    public void showUpsellContent() {
            r5 = this;
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.k()
            boolean r1 = r5.isTablet()
            if (r1 == 0) goto L16
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r5.recyclerViewVisibleLiveData
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.postValue(r2)
        L16:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r5.offlineFeedbackVisibleLiveData
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.postValue(r2)
            r1 = 0
            r5.enableRefreshLayout(r1)
            r1 = 1
            r5.upsellMode = r1
            r5.hideProgressBars()
            f9.g r2 = new f9.g
            android.content.Context r3 = r5.getContext()
            r4 = 0
            r2.<init>(r3, r4, r4, r4)
            r5.dataSource = r2
            com.apple.android.music.common.w0 r3 = r2.f58052f
            r3.f42691b = r1
            r2.l = r0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "upsellContent:carrier?"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "LPVM"
            p080dc.c.d(r2, r0, r1)
            f9.g r0 = r5.dataSource
            r5.notifyAllDataChanged(r0)
            r5.updateSubscriptionUpsellButton()
            return
    }

    public void updateDataSourceForEditMode() {
            r3 = this;
            r3.getUserSelectedSectionHeaders()
            f9.g r0 = r3.dataSource
            if (r0 == 0) goto L15
            com.apple.android.music.library.model.LibraryState r1 = r3.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r1 != r2) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            r0.v(r1)
        L15:
            boolean r0 = r3.isTablet()
            if (r0 != 0) goto L1e
            r3.updatePageForEditMode()
        L1e:
            return
    }

    public void updateHeaders() {
            r0 = this;
            return
    }

    public void updateViewLibraryStatus() {
            r1 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L19
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 == 0) goto L19
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.canViewLibraryLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            return
        L19:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.canViewLibraryLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            return
    }
}
