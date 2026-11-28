package com.apple.android.music.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u000278B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b%\u0010\u0010J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000eH\u0014¢\u0006\u0004\b+\u0010\u0015R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R$\u0010/\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010*\"\u0004\b2\u0010\u0010R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/apple/android/music/search/Search2HintsViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Lcom/apple/android/music/search/Search2HintsViewModel$b;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "searchTerm", "", "load", "(Ljava/lang/String;)V", "", "getHintsParams", "()Ljava/util/Map;", "registerHintsSearchResultsListener", "()V", "notifyCachedResults", "notifyLoading", "Lcom/apple/android/music/mediaapi/models/Error;", "error", "notifyError", "(Lcom/apple/android/music/mediaapi/models/Error;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "response", "notifyResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V", "Lcom/apple/android/music/common/U0;", "state", "payload", "postPageResponse", "(Lcom/apple/android/music/common/U0;Lcom/apple/android/music/search/Search2HintsViewModel$b;)V", "performHintSearch", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getPageUrl", "()Ljava/lang/String;", "onCleared", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "searchHintsResult", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "storeFrontID", "Ljava/lang/String;", "getStoreFrontID", "setStoreFrontID", "LNj/r0;", "hintsSearchJob", "LNj/r0;", "Companion", "b", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2HintsViewModel extends com.apple.android.music.search.Search2ViewModel<com.apple.android.music.search.Search2HintsViewModel.b> {
    public static final int $stable = 8;
    public static final com.apple.android.music.search.Search2HintsViewModel.a Companion = null;
    private static final java.lang.String TAG = "Search2HintsViewModel";
    private Nj.InterfaceC1721r0 hintsSearchJob;
    private com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse searchHintsResult;
    private java.lang.String storeFrontID;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse f48801a;

        public b(Da.a.EnumC0030a r2, com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r3) {
                r1 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f48801a = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2HintsViewModel$load$1", f = "Search2HintsViewModel.kt", l = {91}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.search.Search2HintsViewModel f48802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.Search2HintsViewModel f48804c;

        public c(com.apple.android.music.search.Search2HintsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.search.Search2HintsViewModel.c> r2) {
                r0 = this;
                r0.f48804c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.search.Search2HintsViewModel$c r1 = new com.apple.android.music.search.Search2HintsViewModel$c
                com.apple.android.music.search.Search2HintsViewModel r0 = r0.f48804c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.search.Search2HintsViewModel$c r0 = (com.apple.android.music.search.Search2HintsViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48803b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                com.apple.android.music.search.Search2HintsViewModel r3 = r3.f48802a
                p020ai.r.b(r4)
                goto L2e
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p020ai.r.b(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r4 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                w9.a r4 = r4.getMediaApi()
                com.apple.android.music.search.Search2HintsViewModel r1 = r3.f48804c
                r3.f48802a = r1
                r3.f48803b = r2
                java.lang.Object r4 = r4.f0(r3)
                if (r4 != r0) goto L2d
                return r0
            L2d:
                r3 = r1
            L2e:
                java.lang.String r4 = (java.lang.String) r4
                r3.setStoreFrontID(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2HintsViewModel$registerHintsSearchResultsListener$1", f = "Search2HintsViewModel.kt", l = {142}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.Search2HintsViewModel f48806b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.search.Search2HintsViewModel f48807a;

            public a(com.apple.android.music.search.Search2HintsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f48807a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse) r1
                    com.apple.android.music.search.Search2HintsViewModel r0 = r0.f48807a
                    r2 = 0
                    r0.setForceRequery(r2)
                    com.apple.android.music.mediaapi.models.Error r2 = r1.getError()
                    if (r2 == 0) goto L16
                    com.apple.android.music.mediaapi.models.Error r1 = r1.getError()
                    com.apple.android.music.search.Search2HintsViewModel.access$notifyError(r0, r1)
                    goto L19
                L16:
                    com.apple.android.music.search.Search2HintsViewModel.access$notifyResults(r0, r1)
                L19:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public d(com.apple.android.music.search.Search2HintsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.search.Search2HintsViewModel.d> r2) {
                r0 = this;
                r0.f48806b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.search.Search2HintsViewModel$d r1 = new com.apple.android.music.search.Search2HintsViewModel$d
                com.apple.android.music.search.Search2HintsViewModel r0 = r0.f48806b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.search.Search2HintsViewModel$d r0 = (com.apple.android.music.search.Search2HintsViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f48805a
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
                com.apple.android.music.search.Search2HintsViewModel r5 = r4.f48806b
                com.apple.android.music.mediaapi.repository.MediaApiSearchSession r1 = r5.getSearchSession()
                if (r1 == 0) goto L3a
                Qj.n0 r1 = r1.searchResultsHintsResponseSharedFlow()
                if (r1 == 0) goto L3a
                com.apple.android.music.search.Search2HintsViewModel$d$a r3 = new com.apple.android.music.search.Search2HintsViewModel$d$a
                r3.<init>(r5)
                r4.f48805a = r2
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

    static {
            com.apple.android.music.search.Search2HintsViewModel$a r0 = new com.apple.android.music.search.Search2HintsViewModel$a
            r0.<init>()
            com.apple.android.music.search.Search2HintsViewModel.Companion = r0
            return
    }

    public Search2HintsViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
            r1 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>(r2, r3, r4, r5)
            r1.registerHintsSearchResultsListener()
            return
    }

    public static final /* synthetic */ void access$notifyError(com.apple.android.music.search.Search2HintsViewModel r0, com.apple.android.music.mediaapi.models.Error r1) {
            r0.notifyError(r1)
            return
    }

    public static final /* synthetic */ void access$notifyResults(com.apple.android.music.search.Search2HintsViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r1) {
            r0.notifyResults(r1)
            return
    }

    private final java.util.Map<java.lang.String, java.lang.String> getHintsParams() {
            r5 = this;
            java.lang.Object r0 = Ia.g.f7575c
            java.util.LinkedHashMap r0 = p042bi.H.B(r0)
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r1 = r1.d()
            com.apple.android.music.storeapi.model.BagConfig r2 = r1.lastBagConfig()
            if (r2 == 0) goto L56
            int r3 = r2.getSearchSuggestionsLimit()
            if (r3 <= 0) goto L27
            int r3 = r2.getSearchSuggestionsLimit()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "limit"
            r0.put(r4, r3)
        L27:
            int r3 = r2.getSearchSuggestionsTermsLimit()
            if (r3 <= 0) goto L3a
            int r3 = r2.getSearchSuggestionsTermsLimit()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "limit[results:terms]"
            r0.put(r4, r3)
        L3a:
            int r3 = r2.getSearchSuggestionsTopResultsLimit()
            if (r3 <= 0) goto L4d
            int r2 = r2.getSearchSuggestionsTopResultsLimit()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "limit[results:topResults]"
            r0.put(r3, r2)
        L4d:
            java.lang.String r2 = "l"
            java.lang.String r1 = r1.storeFrontLanguageOrDefault()
            r0.put(r2, r1)
        L56:
            boolean r5 = r5.isAddMusicMode()
            if (r5 == 0) goto L63
            java.lang.String r5 = "types"
            java.lang.String r1 = "albums,music-videos,playlists,songs,music-movies,tv-episodes,tv-shows,artists"
            r0.put(r5, r1)
        L63:
            return r0
    }

    private final void load(java.lang.String r6) {
            r5 = this;
            boolean r0 = r5.canLoadContent()
            r1 = 0
            if (r0 == 0) goto L3b
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 != 0) goto Le
            goto L3b
        Le:
            r5.setLastHintSearchTerm(r6)
            r5.notifyLoading()
            java.util.Map r0 = r5.getHintsParams()
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r2 = r5.getSearchSession()
            if (r2 == 0) goto L25
            z9.f r3 = p515z9.f.NONE
            com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r4 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.HINTS
            r2.searchCatalogue(r6, r3, r4, r0)
        L25:
            java.lang.String r6 = r5.storeFrontID
            if (r6 != 0) goto L3a
            u3.a r6 = androidx.lifecycle.c0.a(r5)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.search.Search2HintsViewModel$c r2 = new com.apple.android.music.search.Search2HintsViewModel$c
            r2.<init>(r5, r1)
            r5 = 2
            Nj.C1699g.c(r6, r0, r1, r2, r5)
        L3a:
            return
        L3b:
            androidx.lifecycle.MutableLiveData r5 = r5.getPageResponse()
            com.apple.android.music.common.T0 r6 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.NETWORK_FAIL
            r6.<init>(r0, r1, r1)
            r5.postValue(r6)
            return
    }

    private final void notifyCachedResults() {
            r4 = this;
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.CACHED
            com.apple.android.music.search.Search2HintsViewModel$b r1 = new com.apple.android.music.search.Search2HintsViewModel$b
            Da.a$a r2 = Da.a.EnumC0030a.HINTS
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r3 = r4.searchHintsResult
            r1.<init>(r2, r3)
            r4.postPageResponse(r0, r1)
            return
    }

    private final void notifyError(com.apple.android.music.mediaapi.models.Error r4) {
            r3 = this;
            if (r4 == 0) goto L5
            r4.getCode()
        L5:
            if (r4 == 0) goto La
            r4.getId()
        La:
            if (r4 == 0) goto Lf
            r4.getTitle()
        Lf:
            if (r4 == 0) goto L14
            r4.getDetail()
        L14:
            com.apple.android.music.common.U0 r4 = com.apple.android.music.common.U0.FAIL
            com.apple.android.music.search.Search2HintsViewModel$b r0 = new com.apple.android.music.search.Search2HintsViewModel$b
            Da.a$a r1 = Da.a.EnumC0030a.HINTS
            r2 = 0
            r0.<init>(r1, r2)
            r3.postPageResponse(r4, r0)
            return
    }

    private final void notifyLoading() {
            r4 = this;
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.LOADING
            com.apple.android.music.search.Search2HintsViewModel$b r1 = new com.apple.android.music.search.Search2HintsViewModel$b
            Da.a$a r2 = Da.a.EnumC0030a.HINTS
            r3 = 0
            r1.<init>(r2, r3)
            r4.postPageResponse(r0, r1)
            return
    }

    private final void notifyResults(com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r4) {
            r3 = this;
            if (r4 == 0) goto L7
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r4 = r4.getResults()
            goto L8
        L7:
            r4 = 0
        L8:
            r3.searchHintsResult = r4
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
            com.apple.android.music.search.Search2HintsViewModel$b r1 = new com.apple.android.music.search.Search2HintsViewModel$b
            Da.a$a r2 = Da.a.EnumC0030a.HINTS
            r1.<init>(r2, r4)
            r3.postPageResponse(r0, r1)
            return
    }

    private final void postPageResponse(com.apple.android.music.common.U0 r3, com.apple.android.music.search.Search2HintsViewModel.b r4) {
            r2 = this;
            androidx.lifecycle.MutableLiveData r2 = r2.getPageResponse()
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            r1 = 0
            r0.<init>(r3, r4, r1)
            r2.postValue(r0)
            return
    }

    private final void registerHintsSearchResultsListener() {
            r5 = this;
            Nj.r0 r0 = r5.hintsSearchJob
            r1 = 0
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L13
            Nj.r0 r0 = r5.hintsSearchJob
            if (r0 == 0) goto L13
            r0.a(r1)
        L13:
            u3.a r0 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.search.Search2HintsViewModel$d r3 = new com.apple.android.music.search.Search2HintsViewModel$d
            r3.<init>(r5, r1)
            r4 = 2
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r1, r3, r4)
            r5.hintsSearchJob = r0
            return
    }

    public final java.lang.String getPageUrl() {
            r4 = this;
            java.lang.String r0 = r4.getLastHintSearchTerm()
            if (r0 == 0) goto L70
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L12
            java.lang.String r0 = r0.getMediaApiDefaultDomain()
            if (r0 != 0) goto L14
        L12:
            java.lang.String r0 = "amp-api.music.apple.com"
        L14:
            java.lang.String r1 = r4.storeFrontID
            java.lang.String r2 = "/v1/catalog/"
            java.lang.String r3 = "/search/suggestions"
            java.lang.String r1 = F9.j.c(r2, r1, r3)
            java.util.Map r2 = r4.getHintsParams()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r0 = r0.buildUpon()
            java.lang.String r1 = "term"
            java.lang.String r4 = r4.getLastHintSearchTerm()
            android.net.Uri$Builder r4 = r0.appendQueryParameter(r1, r4)
            java.util.Set r0 = r2.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L4b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L67
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r4.appendQueryParameter(r2, r1)
            goto L4b
        L67:
            android.net.Uri r4 = r4.build()
            java.lang.String r4 = r4.toString()
            return r4
        L70:
            r4 = 0
            return r4
    }

    public final java.lang.String getStoreFrontID() {
            r0 = this;
            java.lang.String r0 = r0.storeFrontID
            return r0
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            super.onCleared()
            Nj.r0 r0 = r2.hintsSearchJob
            if (r0 == 0) goto L16
            boolean r0 = r0.isActive()
            r1 = 1
            if (r0 != r1) goto L16
            Nj.r0 r2 = r2.hintsSearchJob
            if (r2 == 0) goto L16
            r0 = 0
            r2.a(r0)
        L16:
            return
    }

    public final void performHintSearch(java.lang.String r2) {
            r1 = this;
            r0 = 0
            r1.setLastSearchedTerm(r0)
            r1.getLastHintSearchTerm()
            if (r2 != 0) goto La
            return
        La:
            java.lang.String r0 = r1.getLastHintSearchTerm()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L21
            boolean r0 = r1.getForceRequery()
            if (r0 != 0) goto L21
            r1.getLastHintSearchTerm()
            r1.notifyCachedResults()
            return
        L21:
            r1.load(r2)
            return
    }

    @Override // com.apple.android.music.search.Search2ViewModel
    public com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType sessionType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.CATALOGUE
            return r0
    }

    public final void setStoreFrontID(java.lang.String r1) {
            r0 = this;
            r0.storeFrontID = r1
            return
    }
}
