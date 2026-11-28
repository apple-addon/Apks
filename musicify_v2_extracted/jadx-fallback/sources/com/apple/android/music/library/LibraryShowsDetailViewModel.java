package com.apple.android.music.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryShowsDetailViewModel extends com.apple.android.music.library.LibrarySortOptionsViewModel {
    private static final java.lang.String TAG = "LibraryShowsDetailViewModel";
    private Ah.a compositeDisposable;
    private int contentType;
    private androidx.lifecycle.MutableLiveData<p120f9.b> dataSourceMutableLiveData;
    private boolean isDownloadedMusicMode;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> isErrorLayoutVisibleLiveData;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> isFastScrollerEnabled;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> isRefreshLibraryProgressBarVisible;
    private androidx.lifecycle.MutableLiveData<java.lang.Integer> libraryProgressBarProgress;
    private java.lang.String pageTitle;
    private com.apple.android.music.library.model.LibraryQueryHelper queryHelper;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> refreshLayoutRefreshing;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<com.apple.android.medialibrary.results.l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryShowsDetailViewModel f43740a;

        public a(com.apple.android.music.library.LibraryShowsDetailViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f43740a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.medialibrary.results.l r3) throws java.lang.Throwable {
                r2 = this;
                com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
                com.apple.android.music.library.LibraryShowsDetailViewModel r2 = r2.f43740a
                com.apple.android.music.library.LibraryShowsDetailViewModel.f(r2, r3)
                int r0 = r2.getContentType()
                f9.b r0 = com.apple.android.music.library.LibraryShowsDetailViewModel.e(r2, r3, r0)
                int r3 = r3.getItemCount()
                r1 = 0
                r2.setupIndexListView(r1, r3)
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.library.LibraryShowsDetailViewModel.d(r2)
                r2.postValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Sh.a<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryShowsDetailViewModel f43741b;

        public b(com.apple.android.music.library.LibraryShowsDetailViewModel r1) {
                r0 = this;
                r0.f43741b = r1
                r0.<init>()
                return
        }

        @Override // p522zh.k
        public final void b() {
                r0 = this;
                return
        }

        @Override // p522zh.k
        public final void c(java.lang.Object r1) {
                r0 = this;
                com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1 = (com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent) r1
                com.apple.android.music.library.LibraryShowsDetailViewModel r0 = r0.f43741b
                r0.onUpdateLibraryEvent(r1)
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                r1.toString()
                return
        }
    }

    public LibraryShowsDetailViewModel(com.apple.android.music.viewmodel.a r1, com.apple.android.music.viewmodel.a r2, com.apple.android.music.library2.LibraryViewModel r3, com.apple.android.music.viewmodel.c r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            Ah.a r1 = new Ah.a
            r1.<init>()
            r0.compositeDisposable = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.isRefreshLibraryProgressBarVisible = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.libraryProgressBarProgress = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.refreshLayoutRefreshing = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.isErrorLayoutVisibleLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.isFastScrollerEnabled = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.dataSourceMutableLiveData = r1
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.library.LibraryShowsDetailViewModel r0, java.lang.Boolean r1) {
            r0.lambda$loadData$1(r1)
            return
    }

    public static /* synthetic */ void c(java.lang.Boolean r0) {
            lambda$onStart$0(r0)
            return
    }

    private p120f9.b createDataSource(com.apple.android.medialibrary.results.l r9, int r10) {
            r8 = this;
            r0 = 30
            if (r10 == r0) goto La
            r0 = 33
            if (r10 == r0) goto La
            r8 = 0
            goto L1b
        La:
            f9.f r0 = new f9.f
            android.content.Context r1 = r8.getContext()
            java.lang.String r6 = r8.pageTitle
            r5 = 0
            r3 = 0
            r4 = 0
            r2 = r9
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8 = r0
        L1b:
            return r8
    }

    public static /* bridge */ /* synthetic */ androidx.lifecycle.MutableLiveData d(com.apple.android.music.library.LibraryShowsDetailViewModel r0) {
            androidx.lifecycle.MutableLiveData<f9.b> r0 = r0.dataSourceMutableLiveData
            return r0
    }

    public static /* bridge */ /* synthetic */ p120f9.b e(com.apple.android.music.library.LibraryShowsDetailViewModel r0, com.apple.android.medialibrary.results.l r1, int r2) {
            f9.b r0 = r0.createDataSource(r1, r2)
            return r0
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.library.LibraryShowsDetailViewModel r0, com.apple.android.medialibrary.results.l r1) {
            r0.setupResults(r1)
            return
    }

    private Dh.e<com.apple.android.medialibrary.results.l> getQueryResultConsumer() {
            r1 = this;
            com.apple.android.music.library.LibraryShowsDetailViewModel$a r0 = new com.apple.android.music.library.LibraryShowsDetailViewModel$a
            r0.<init>(r1)
            return r0
    }

    private Sh.a getUpdateLibraryObserver() {
            r1 = this;
            com.apple.android.music.library.LibraryShowsDetailViewModel$b r0 = new com.apple.android.music.library.LibraryShowsDetailViewModel$b
            r0.<init>(r1)
            Ah.a r1 = r1.compositeDisposable
            r1.c(r0)
            return r0
    }

    private /* synthetic */ void lambda$loadData$1(java.lang.Boolean r2) throws java.lang.Throwable {
            r1 = this;
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto Le
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.isErrorLayoutVisibleLiveData
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.postValue(r2)
            return
        Le:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r1.isErrorLayoutVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.postValue(r0)
            r1.setupDetailPage()
            return
    }

    private static /* synthetic */ void lambda$onStart$0(java.lang.Boolean r0) throws java.lang.Throwable {
            return
    }

    private void setupDetailPage() {
            r3 = this;
            int r0 = r3.getContentType()
            r1 = 30
            if (r0 == r1) goto L2a
            r1 = 33
            if (r0 == r1) goto Ld
            return
        Ld:
            Ah.a r0 = r3.compositeDisposable
            com.apple.android.music.library.model.LibraryQueryHelper r1 = r3.queryHelper
            zh.m r1 = r1.getLibraryShows()
            Dh.e r3 = r3.getQueryResultConsumer()
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.f r3 = r1.j(r3, r2)
            r0.c(r3)
            return
        L2a:
            Ah.a r0 = r3.compositeDisposable
            com.apple.android.music.library.model.LibraryQueryHelper r1 = r3.queryHelper
            zh.m r1 = r1.getLibraryMovies()
            Dh.e r3 = r3.getQueryResultConsumer()
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.f r3 = r1.j(r3, r2)
            r0.c(r3)
            return
    }

    private void setupResults(com.apple.android.medialibrary.results.l r1) {
            r0 = this;
            com.apple.android.music.medialibrary.a r0 = new com.apple.android.music.medialibrary.a
            r0.<init>()
            r1.addObserver(r0)
            return
    }

    public int getContentType() {
            r0 = this;
            int r0 = r0.contentType
            return r0
    }

    public android.content.Context getContext() {
            r0 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            return r0
    }

    public androidx.lifecycle.MutableLiveData<p120f9.b> getDataSourceMutableLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<f9.b> r0 = r0.dataSourceMutableLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getIsErrorLayoutVisibleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isErrorLayoutVisibleLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getIsFastScrollerEnabled() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isFastScrollerEnabled
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getIsRefreshLibraryProgressBarVisible() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isRefreshLibraryProgressBarVisible
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getLibraryProgressBarProgress() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.libraryProgressBarProgress
            return r0
    }

    public java.lang.String getPageTitle() {
            r0 = this;
            java.lang.String r0 = r0.pageTitle
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getRefreshLayoutRefreshing() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.refreshLayoutRefreshing
            return r0
    }

    public void loadData() {
            r4 = this;
            int r0 = r4.contentType
            if (r0 == 0) goto L32
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L32
            Ah.a r0 = r4.compositeDisposable
            com.apple.android.music.library.model.LibrarySections r1 = r4.detailTypeSection
            boolean r2 = r4.isDownloadedMusicMode
            zh.m r1 = com.apple.android.music.library.model.LibraryQueryHelper.isEntityEmpty(r1, r2)
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
            A6.i r2 = new A6.i
            r3 = 3
            r2.<init>(r4, r3)
            com.apple.android.music.common.D0 r4 = new com.apple.android.music.common.D0
            r4.<init>()
            com.apple.android.music.common.D0$a r4 = r4.a()
            Hh.f r4 = r1.j(r2, r4)
            r0.c(r4)
        L32:
            return
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            super.onCleared()
            Ah.a r0 = r1.compositeDisposable
            if (r0 == 0) goto La
            r0.d()
        La:
            androidx.lifecycle.MutableLiveData<f9.b> r0 = r1.dataSourceMutableLiveData
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L1d
            androidx.lifecycle.MutableLiveData<f9.b> r1 = r1.dataSourceMutableLiveData
            java.lang.Object r1 = r1.getValue()
            f9.b r1 = (p120f9.b) r1
            r1.release()
        L1d:
            return
    }

    public void onStart() {
            r3 = this;
            Sh.a r0 = r3.getUpdateLibraryObserver()
            r1 = 0
            Kh.o r0 = F9.o.l(r0, r1)
            Cg.a r1 = new Cg.a
            r2 = 6
            r1.<init>(r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.i r0 = r0.j(r1, r2)
            Ah.a r1 = r3.compositeDisposable
            r1.c(r0)
            r3.loadData()
            return
    }

    public void onUpdateLibraryEvent(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r3) {
            r2 = this;
            int r0 = r3.f37761a
            r1 = 19
            if (r0 == r1) goto L31
            r3 = 30
            if (r0 == r3) goto L26
            r3 = 31
            if (r0 == r3) goto L1f
            r3 = 50
            if (r0 == r3) goto L1f
            r3 = 51
            if (r0 == r3) goto L1f
            r3 = 60
            if (r0 == r3) goto L26
            r3 = 61
            if (r0 == r3) goto L26
            return
        L1f:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.isRefreshLibraryProgressBarVisible
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.postValue(r0)
        L26:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.refreshLayoutRefreshing
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.postValue(r0)
            r2.loadData()
            return
        L31:
            y6.b r3 = (p492y6.b) r3
            double r0 = r3.f84880d
            int r3 = (int) r0
            r2.updateRefreshLoader(r3)
            return
    }

    public void setContentType(int r1) {
            r0 = this;
            r0.contentType = r1
            return
    }

    public void setDownloadedMusicMode(boolean r2) {
            r1 = this;
            r1.isDownloadedMusicMode = r2
            com.apple.android.music.library.model.LibraryQueryHelper r0 = new com.apple.android.music.library.model.LibraryQueryHelper
            r0.<init>(r2)
            r1.queryHelper = r0
            return
    }

    public void setIsErrorLayoutVisibleLiveData(androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1) {
            r0 = this;
            r0.isErrorLayoutVisibleLiveData = r1
            return
    }

    public void setPageTitle(java.lang.String r1) {
            r0 = this;
            r0.pageTitle = r1
            return
    }

    public void setupIndexListView(boolean r1, int r2) {
            r0 = this;
            if (r1 != 0) goto Ld
            r1 = 2
            if (r2 < r1) goto Ld
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isFastScrollerEnabled
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.postValue(r1)
            return
        Ld:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isFastScrollerEnabled
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.postValue(r1)
            return
    }

    public void updateRefreshLoader(int r3) {
            r2 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r2.isRefreshLibraryProgressBarVisible
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.postValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r2 = r2.libraryProgressBarProgress
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.postValue(r3)
            return
    }
}
