package com.apple.android.music.search2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001$B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001d\u0010\u000eR\"\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/apple/android/music/search2/RecentlySearchedViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "registerRecentlySearchedSearchResultsListener", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/search2/RecentlySearchedViewModel$a;", "getRecentlySearchedPageResponse", "()Landroidx/lifecycle/H;", "getRecentlySearchedItems", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "addToRecentlySearched", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "clearAllRecentlySearched", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "onCleared", "Landroidx/lifecycle/MutableLiveData;", "recentlySearchedLiveData", "Landroidx/lifecycle/MutableLiveData;", "LNj/r0;", "recentlySearchedJob", "LNj/r0;", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlySearchedViewModel extends com.apple.android.music.search.Search2ViewModel<com.apple.android.music.search.Search2PageResultsViewModel.d> {
    public static final int $stable = 8;
    private Nj.InterfaceC1721r0 recentlySearchedJob;
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search2.RecentlySearchedViewModel.a>> recentlySearchedLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> f49066a;

        public a() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public a(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
                r0 = this;
                r0.<init>()
                r0.f49066a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search2.RecentlySearchedViewModel$registerRecentlySearchedSearchResultsListener$1", f = "RecentlySearchedViewModel.kt", l = {42}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search2.RecentlySearchedViewModel f49068b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.search2.RecentlySearchedViewModel f49069a;

            public a(com.apple.android.music.search2.RecentlySearchedViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49069a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r4, kotlin.coroutines.Continuation r5) {
                    r3 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r4
                    com.apple.android.music.search.Search2ViewModel$a r5 = com.apple.android.music.search.Search2ViewModel.Companion
                    r5.getClass()
                    com.apple.android.music.search.Search2ViewModel.access$getTAG$cp()
                    if (r4 == 0) goto L1b
                    java.util.List r5 = r4.getRecentlySearchedList()
                    if (r5 == 0) goto L1b
                    int r5 = r5.size()
                    java.lang.Integer r0 = new java.lang.Integer
                    r0.<init>(r5)
                L1b:
                    com.apple.android.music.search2.RecentlySearchedViewModel r3 = r3.f49069a
                    androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.search2.RecentlySearchedViewModel.access$getRecentlySearchedLiveData$p(r3)
                    com.apple.android.music.common.T0 r5 = new com.apple.android.music.common.T0
                    com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
                    com.apple.android.music.search2.RecentlySearchedViewModel$a r1 = new com.apple.android.music.search2.RecentlySearchedViewModel$a
                    r2 = 0
                    if (r4 == 0) goto L2f
                    java.util.List r4 = r4.getRecentlySearchedList()
                    goto L30
                L2f:
                    r4 = r2
                L30:
                    r1.<init>(r4)
                    r5.<init>(r0, r1, r2)
                    r3.setValue(r5)
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public b(com.apple.android.music.search2.RecentlySearchedViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.search2.RecentlySearchedViewModel.b> r2) {
                r0 = this;
                r0.f49068b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.search2.RecentlySearchedViewModel$b r1 = new com.apple.android.music.search2.RecentlySearchedViewModel$b
                com.apple.android.music.search2.RecentlySearchedViewModel r0 = r0.f49068b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.search2.RecentlySearchedViewModel$b r0 = (com.apple.android.music.search2.RecentlySearchedViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49067a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L34
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.search2.RecentlySearchedViewModel r5 = r4.f49068b
                com.apple.android.music.mediaapi.repository.MediaApiSearchSession r1 = com.apple.android.music.search2.RecentlySearchedViewModel.access$getSearchSession(r5)
                if (r1 == 0) goto L3a
                Qj.n0 r1 = r1.searchRecentlySearchedSharedFlow()
                if (r1 == 0) goto L3a
                com.apple.android.music.search2.RecentlySearchedViewModel$b$a r3 = new com.apple.android.music.search2.RecentlySearchedViewModel$b$a
                r3.<init>(r5)
                r4.f49067a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L34
                return r0
            L34:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
            L3a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public RecentlySearchedViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
            r1 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>(r2, r3, r4, r5)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.recentlySearchedLiveData = r2
            r1.registerRecentlySearchedSearchResultsListener()
            return
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getRecentlySearchedLiveData$p(com.apple.android.music.search2.RecentlySearchedViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search2.RecentlySearchedViewModel$a>> r0 = r0.recentlySearchedLiveData
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSession access$getSearchSession(com.apple.android.music.search2.RecentlySearchedViewModel r0) {
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r0.getSearchSession()
            return r0
    }

    private final void registerRecentlySearchedSearchResultsListener() {
            r4 = this;
            Nj.r0 r0 = r4.recentlySearchedJob
            r1 = 0
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L13
            Nj.r0 r0 = r4.recentlySearchedJob
            if (r0 == 0) goto L13
            r0.a(r1)
        L13:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.search2.RecentlySearchedViewModel$b r2 = new com.apple.android.music.search2.RecentlySearchedViewModel$b
            r2.<init>(r4, r1)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r2, r3)
            r4.recentlySearchedJob = r0
            return
    }

    public final void addToRecentlySearched(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            if (r1 == 0) goto Lb
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r0.getSearchSession()
            if (r0 == 0) goto Lb
            r0.addRecentlySearched(r1)
        Lb:
            return
    }

    public final void clearAllRecentlySearched() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r0.getSearchSession()
            if (r0 == 0) goto L9
            r0.clearRecentlySearched()
        L9:
            return
    }

    public final void getRecentlySearchedItems() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r0.getSearchSession()
            if (r0 == 0) goto L9
            r0.getRecentlySearched()
        L9:
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.search2.RecentlySearchedViewModel.a>> getRecentlySearchedPageResponse() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search2.RecentlySearchedViewModel$a>> r0 = r0.recentlySearchedLiveData
            return r0
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            super.onCleared()
            Nj.r0 r0 = r2.recentlySearchedJob
            if (r0 == 0) goto L16
            boolean r0 = r0.isActive()
            r1 = 1
            if (r0 != r1) goto L16
            Nj.r0 r2 = r2.recentlySearchedJob
            if (r2 == 0) goto L16
            r0 = 0
            r2.a(r0)
        L16:
            return
    }

    @Override // com.apple.android.music.search.Search2ViewModel
    public com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType sessionType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.RECENTLY
            return r0
    }
}
