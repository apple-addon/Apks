package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0016j\b\u0012\u0004\u0012\u00020\u0014`\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010\u0012J\u0017\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\fJ-\u00101\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u00108R\u001c\u0010:\u001a\n 9*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020%0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010BR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010K\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010;¨\u0006L"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "LNj/G;", "scope", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mediaApiResponse", "", "onlyDownloads", "<init>", "(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)V", "", "initPlaylistInCatalogueSearch", "()V", "loadAllSearchInPlaylistCatalogue", "(LNj/G;)V", "", "searchTerm", "searchPlaylistItemsCatalogue", "(Ljava/lang/String;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "searchEntities", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "searchICUSearch", "(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/LinkedHashSet;", "", "searchResultsList", "prepareAndSendSearchPlaylistItemsCatalogueResults", "(Ljava/lang/String;Ljava/util/List;)V", "searchPlaylistItemsInLibrary", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/medialibrary/results/n;", "searchQueryResults", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "transformPlaylistItemsInLibrarySearchResultsToMediaApi", "(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "mediaApiSearchResultsResponse", "sendResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", "description", "reportError", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Ljava/lang/String;)V", "searchPlaylistItems", "Landroidx/lifecycle/H;", "searchResultsResponseObservable", "()Landroidx/lifecycle/H;", "cancel", "searchPlaylistItemsCatalogueBruteForce", "(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getMediaApiResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "lastSearchedTerm", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "LNj/r0;", "searchPlaylistItemsJob", "LNj/r0;", "Landroidx/lifecycle/MutableLiveData;", "searchResultsResponseLiveData", "Landroidx/lifecycle/MutableLiveData;", "loadAllPaginationJob", "mediaApiResponseCallbacksFlowJob", "LN6/f;", "itemsQueryParams", "LN6/f;", "localLanguage", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiPlaylistSearchSessionImpl implements com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession {
    private final java.lang.String TAG;
    private N6.f itemsQueryParams;
    private java.lang.String lastSearchedTerm;
    private Nj.InterfaceC1721r0 loadAllPaginationJob;
    private java.lang.String localLanguage;
    private final com.apple.android.music.mediaapi.repository.MediaApiResponse mediaApiResponse;
    private Nj.InterfaceC1721r0 mediaApiResponseCallbacksFlowJob;
    private final Nj.G scope;
    private Nj.InterfaceC1721r0 searchPlaylistItemsJob;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsResponseLiveData;
    private com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType sessionType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.medialibrary.results.l$a[] r0 = com.apple.android.medialibrary.results.l.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ITEMS     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {174}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LA9/a;", "kotlin.jvm.PlatformType", "it", "", "<anonymous>", "(LA9/a;)V"}, k = 3, mv = {2, 1, 0})
        @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {}, m = "invokeSuspend")
        public static final class C05411 extends p150gi.i implements p308oi.p<A9.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ Nj.G $$this$launch;
            /* synthetic */ java.lang.Object L$0;
            int label;
            final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl this$0;

            /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1$WhenMappings */
            /* JADX INFO: compiled from: MusicApp */
            @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

                static {
                        A9.b[] r0 = A9.b.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        A9.b r1 = A9.b.OFF     // Catch: java.lang.NoSuchFieldError -> L10
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                        r2 = 1
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                    L10:
                        A9.b r1 = A9.b.ON_PAGE_LOADED     // Catch: java.lang.NoSuchFieldError -> L19
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                        r2 = 2
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                    L19:
                        A9.b r1 = A9.b.ON_PAGE_LOADING     // Catch: java.lang.NoSuchFieldError -> L22
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                        r2 = 3
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                    L22:
                        A9.b r1 = A9.b.ON_PAGE_LOADING_ERROR     // Catch: java.lang.NoSuchFieldError -> L2b
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                        r2 = 4
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                    L2b:
                        com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.AnonymousClass1.C05411.WhenMappings.$EnumSwitchMapping$0 = r0
                        return
                }
            }

            public C05411(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1, Nj.G r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.AnonymousClass1.C05411> r3) {
                    r0 = this;
                    r0.this$0 = r1
                    r0.$$this$launch = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1 = r2.this$0
                    Nj.G r2 = r2.$$this$launch
                    r0.<init>(r1, r2, r4)
                    r0.L$0 = r3
                    return r0
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(A9.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.AnonymousClass1.C05411) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ java.lang.Object invoke(A9.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    A9.a r1 = (A9.a) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r0 = r0.invoke2(r1, r2)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                    r2 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r0 = r2.label
                    if (r0 != 0) goto L9b
                    p020ai.r.b(r3)
                    java.lang.Object r3 = r2.L$0
                    A9.a r3 = (A9.a) r3
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0 = r2.this$0
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getTAG$p(r0)
                    A9.b r0 = r3.f367a
                    java.util.Objects.toString(r0)
                    int[] r0 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.AnonymousClass1.C05411.WhenMappings.$EnumSwitchMapping$0
                    A9.b r3 = r3.f367a
                    int r1 = r3.ordinal()
                    r0 = r0[r1]
                    r1 = 1
                    if (r0 == r1) goto L43
                    r1 = 2
                    if (r0 == r1) goto L43
                    r3 = 3
                    if (r0 == r3) goto L98
                    r3 = 4
                    if (r0 != r3) goto L3d
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r2 = r2.this$0
                    java.lang.String r2 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getTAG$p(r2)
                    java.lang.String r3 = " There has been an error while paginating "
                    int r2 = android.util.Log.e(r2, r3)
                    Nj.K.c(r2)
                    goto L98
                L3d:
                    ai.n r2 = new ai.n
                    r2.<init>()
                    throw r2
                L43:
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0 = r2.this$0
                    java.lang.String r0 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getLastSearchedTerm$p(r0)
                    if (r0 == 0) goto L5c
                    boolean r1 = Gj.A.Q(r0)
                    if (r1 == 0) goto L52
                    goto L5c
                L52:
                    A9.b r1 = A9.b.ON_PAGE_LOADED
                    if (r3 != r1) goto L6b
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r3 = r2.this$0
                    r3.searchPlaylistItems(r0)
                    goto L6b
                L5c:
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r3 = r2.this$0
                    java.lang.String r3 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getTAG$p(r3)
                    java.lang.String r0 = "SearchTerm is null or Pagination OFF "
                    int r3 = android.util.Log.e(r3, r0)
                    Nj.K.c(r3)
                L6b:
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r3 = r2.this$0
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getTAG$p(r3)
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r3 = r2.this$0
                    Nj.r0 r3 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getLoadAllPaginationJob$p(r3)
                    if (r3 == 0) goto L7b
                    r3.isActive()
                L7b:
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r3 = r2.this$0
                    Nj.r0 r3 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getLoadAllPaginationJob$p(r3)
                    if (r3 == 0) goto L91
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r3 = r2.this$0
                    Nj.r0 r3 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getLoadAllPaginationJob$p(r3)
                    if (r3 == 0) goto L98
                    boolean r3 = r3.isActive()
                    if (r3 != 0) goto L98
                L91:
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r3 = r2.this$0
                    Nj.G r2 = r2.$$this$launch
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$loadAllSearchInPlaylistCatalogue(r3, r2)
                L98:
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
                L9b:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                    r2.<init>(r3)
                    throw r2
            }
        }

        public AnonymousClass1(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L54
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.L$0
                Nj.G r7 = (Nj.G) r7
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1 = r6.this$0
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.getMediaApiResponse()
                androidx.lifecycle.MutableLiveData r1 = r1.getMediaApiResponseEventLiveData()
                if (r1 == 0) goto L54
                Qj.g r1 = androidx.lifecycle.C2916n.a(r1)
                if (r1 == 0) goto L54
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r4 = r6.this$0
                r5 = 0
                r3.<init>(r4, r7, r5)
                r6.label = r2
                Rj.t r7 = Rj.t.f18531a
                Qj.b0$a r2 = new Qj.b0$a
                r2.<init>(r7, r3)
                java.lang.Object r6 = r1.collect(r2, r6)
                fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                if (r6 != r7) goto L48
                goto L4a
            L48:
                kotlin.Unit r6 = kotlin.Unit.f62964a
            L4a:
                fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                if (r6 != r7) goto L4f
                goto L51
            L4f:
                kotlin.Unit r6 = kotlin.Unit.f62964a
            L51:
                if (r6 != r0) goto L54
                return r0
            L54:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {183}, m = "invokeSuspend")
    public static final class C37761 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {}, m = "invokeSuspend")
        public static final class C05421 extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl this$0;

            public C05421(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37761.C05421> r2) {
                    r0 = this;
                    r0.this$0 = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1 = r1.this$0
                    r0.<init>(r1, r3)
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r1 = r2.booleanValue()
                    r0.Z$0 = r1
                    return r0
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r0 = r0.invoke(r1, r2)
                    return r0
            }

            public final java.lang.Object invoke(boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37761.C05421) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r0 = r1.label
                    if (r0 != 0) goto L11
                    p020ai.r.b(r2)
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1 = r1.this$0
                    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getTAG$p(r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                L11:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r2)
                    throw r1
            }
        }

        public C37761(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37761> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37761) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r7 = r7.L$0
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r7 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl) r7
                p020ai.r.b(r8)
                goto L3f
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L19:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.L$0
                Nj.G r8 = (Nj.G) r8
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1 = r7.this$0
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getTAG$p(r1)
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1 = r7.this$0
                com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = r1.getMediaApiResponse()
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1 r4 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r5 = r7.this$0
                r6 = 0
                r4.<init>(r5, r6)
                r7.L$0 = r1
                r7.label = r2
                java.lang.Object r8 = r3.loadAll(r8, r4, r7)
                if (r8 != r0) goto L3e
                return r0
            L3e:
                r7 = r1
            L3f:
                Nj.r0 r8 = (Nj.InterfaceC1721r0) r8
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$setLoadAllPaginationJob$p(r7, r8)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {119}, m = "invokeSuspend")
    public static final class C37771 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $searchTerm;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl this$0;

        public C37771(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37771> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$searchTerm = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0 = r1.this$0
                java.lang.String r1 = r1.$searchTerm
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37771) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L37
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r4 = r3.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r4 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getSessionType$p(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.CATALOGUE
                if (r4 != r1) goto L2a
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r4 = r3.this$0
                java.lang.String r3 = r3.$searchTerm
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$searchPlaylistItemsCatalogue(r4, r3)
                goto L37
            L2a:
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r4 = r3.this$0
                java.lang.String r1 = r3.$searchTerm
                r3.label = r2
                java.lang.Object r3 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$searchPlaylistItemsInLibrary(r4, r1, r3)
                if (r3 != r0) goto L37
                return r0
            L37:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {}, m = "invokeSuspend")
    public static final class C37781 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] $searchEntities;
        final /* synthetic */ java.lang.String $searchTerm;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl this$0;

        public C37781(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1, java.lang.String r2, com.apple.android.music.mediaapi.models.MediaEntity[] r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37781> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$searchTerm = r2
                r0.$searchEntities = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0 = r2.this$0
                java.lang.String r1 = r2.$searchTerm
                com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.$searchEntities
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37781) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r4.label
                if (r0 != 0) goto L68
                p020ai.r.b(r5)
                java.lang.System.currentTimeMillis()
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r5 = r4.this$0
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getTAG$p(r5)
                java.lang.String r5 = r4.$searchTerm
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0 = r4.this$0     // Catch: java.lang.Exception -> L31
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r4.$searchEntities     // Catch: java.lang.Exception -> L31
                java.util.LinkedHashSet r5 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$searchICUSearch(r0, r5, r1)     // Catch: java.lang.Exception -> L31
                java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L31
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0 = r4.this$0     // Catch: java.lang.Exception -> L31
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getTAG$p(r0)     // Catch: java.lang.Exception -> L31
                r5.size()     // Catch: java.lang.Exception -> L31
                com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r4.$searchEntities     // Catch: java.lang.Exception -> L31
                if (r0 == 0) goto L33
                int r0 = r0.length     // Catch: java.lang.Exception -> L31
                java.lang.Integer r1 = new java.lang.Integer     // Catch: java.lang.Exception -> L31
                r1.<init>(r0)     // Catch: java.lang.Exception -> L31
                goto L33
            L31:
                r5 = move-exception
                goto L3f
            L33:
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0 = r4.this$0     // Catch: java.lang.Exception -> L31
                java.lang.String r1 = r4.$searchTerm     // Catch: java.lang.Exception -> L31
                java.util.List r5 = p042bi.v.M0(r5)     // Catch: java.lang.Exception -> L31
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$prepareAndSendSearchPlaylistItemsCatalogueResults(r0, r1, r5)     // Catch: java.lang.Exception -> L31
                goto L60
            L3f:
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0 = r4.this$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = new com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse
                r1.<init>()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r2 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.CATALOGUE
                r1.setSearchSessionType(r2)
                java.lang.String r5 = r5.getMessage()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = " Error in Search Playlist in Catalogue "
                r2.<init>(r3)
                r2.append(r5)
                java.lang.String r5 = r2.toString()
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$reportError(r0, r1, r5)
            L60:
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r4 = r4.this$0
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$getTAG$p(r4)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L68:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {297}, m = "searchPlaylistItemsInLibrary")
    public static final class C37791 extends p150gi.c {
        long J$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl this$0;

        public C37791(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37791> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.access$searchPlaylistItemsInLibrary(r2, r0, r1)
                return r1
        }
    }

    public MediaApiPlaylistSearchSessionImpl(Nj.G r7, com.apple.android.music.mediaapi.repository.MediaApiResponse r8, java.lang.Boolean r9) {
            r6 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "mediaApiResponse"
            kotlin.jvm.internal.l.g(r8, r0)
            r6.<init>()
            r6.scope = r7
            r6.mediaApiResponse = r8
            java.lang.String r7 = "MediaApiPlaylistSearchSessionImpl"
            r6.TAG = r7
            androidx.lifecycle.MutableLiveData r7 = new androidx.lifecycle.MutableLiveData
            r7.<init>()
            r6.searchResultsResponseLiveData = r7
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r8.getData()
            r0 = 0
            r2 = 0
            if (r7 == 0) goto L34
            r7 = r7[r2]
            if (r7 == 0) goto L34
            java.lang.Long r7 = r7.getPersistentId()
            if (r7 == 0) goto L34
            long r3 = r7.longValue()
            goto L35
        L34:
            r3 = r0
        L35:
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r8.getData()
            r8 = 0
            if (r7 == 0) goto L45
            r7 = r7[r2]
            if (r7 == 0) goto L45
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r7.getLibraryAttributes()
            goto L46
        L45:
            r7 = r8
        L46:
            boolean r5 = r7 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r5 == 0) goto L4d
            r8 = r7
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r8 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r8
        L4d:
            if (r8 == 0) goto L54
            boolean r7 = r8.isSmart()
            goto L55
        L54:
            r7 = r2
        L55:
            if (r8 == 0) goto L5c
            boolean r8 = r8.isFavoritePlaylist()
            goto L5d
        L5c:
            r8 = r2
        L5d:
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lc3
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LIBRARY
            r6.sessionType = r0
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
            r0.b(r1)
            r0.f13181f = r2
            if (r8 == 0) goto L7b
            r1 = 1
            r0.f13185j = r1
        L7b:
            if (r7 == 0) goto L88
            if (r8 != 0) goto L88
            N6.f$b r7 = N6.f.b.CollectionTypeSmartPlaylist
            java.lang.String r8 = "collectionType"
            kotlin.jvm.internal.l.g(r7, r8)
            r0.f13157o = r7
        L88:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.l.c(r9, r7)
            if (r7 == 0) goto L94
            N6.g$a r7 = N6.g.a.Downloaded
            r0.f13178c = r7
        L94:
            N6.f r7 = new N6.f
            r7.<init>(r0)
            r6.itemsQueryParams = r7
            com.apple.android.medialibrary.library.MediaLibrary$e r7 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r8 = M6.d.b.ID_TYPE_PID
            M6.d r9 = new M6.d
            r9.<init>(r7, r8, r3)
            N6.f r7 = r6.itemsQueryParams
            if (r7 == 0) goto Laa
            r7.f13172k = r9
        Laa:
            lb.a r7 = Oc.c.h()
            Ck.b0 r7 = r7.a()
            java.lang.Object r7 = r7.f2301a
            android.content.Context r7 = (android.content.Context) r7
            java.lang.String[] r7 = Q6.a.b(r7)
            java.lang.Object r7 = p042bi.n.S(r7)
            java.lang.String r7 = (java.lang.String) r7
            r6.localLanguage = r7
            return
        Lc3:
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r7 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.CATALOGUE
            r6.sessionType = r7
            r6.initPlaylistInCatalogueSearch()
            return
    }

    public static /* synthetic */ com.apple.android.medialibrary.results.n a(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0, java.lang.Throwable r1) {
            com.apple.android.medialibrary.results.n r0 = searchPlaylistItemsInLibrary$lambda$2(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getLastSearchedTerm$p(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0) {
            java.lang.String r0 = r0.lastSearchedTerm
            return r0
    }

    public static final /* synthetic */ Nj.InterfaceC1721r0 access$getLoadAllPaginationJob$p(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0) {
            Nj.r0 r0 = r0.loadAllPaginationJob
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType access$getSessionType$p(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0) {
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = r0.sessionType
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ void access$loadAllSearchInPlaylistCatalogue(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0, Nj.G r1) {
            r0.loadAllSearchInPlaylistCatalogue(r1)
            return
    }

    public static final /* synthetic */ void access$prepareAndSendSearchPlaylistItemsCatalogueResults(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0, java.lang.String r1, java.util.List r2) {
            r0.prepareAndSendSearchPlaylistItemsCatalogueResults(r1, r2)
            return
    }

    public static final /* synthetic */ void access$reportError(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1, java.lang.String r2) {
            r0.reportError(r1, r2)
            return
    }

    public static final /* synthetic */ java.util.LinkedHashSet access$searchICUSearch(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity[] r2) {
            java.util.LinkedHashSet r0 = r0.searchICUSearch(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$searchPlaylistItemsCatalogue(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0, java.lang.String r1) {
            r0.searchPlaylistItemsCatalogue(r1)
            return
    }

    public static final /* synthetic */ java.lang.Object access$searchPlaylistItemsInLibrary(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0, java.lang.String r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.searchPlaylistItemsInLibrary(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$setLoadAllPaginationJob$p(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0, Nj.InterfaceC1721r0 r1) {
            r0.loadAllPaginationJob = r1
            return
    }

    private final void initPlaylistInCatalogueSearch() {
            r5 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r5.mediaApiResponse
            androidx.lifecycle.MutableLiveData r0 = r0.getMediaApiResponseEventLiveData()
            r1 = 0
            if (r0 == 0) goto L10
            java.lang.Object r0 = r0.getValue()
            A9.a r0 = (A9.a) r0
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 == 0) goto L16
            A9.b r0 = r0.f367a
            goto L17
        L16:
            r0 = r1
        L17:
            java.util.Objects.toString(r0)
            Nj.G r0 = r5.scope
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1
            r3.<init>(r5, r1)
            r4 = 2
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r1, r3, r4)
            r5.mediaApiResponseCallbacksFlowJob = r0
            return
    }

    private final void loadAllSearchInPlaylistCatalogue(Nj.G r3) {
            r2 = this;
            Nj.r0 r0 = r2.loadAllPaginationJob
            if (r0 == 0) goto L7
            r0.isActive()
        L7:
            Nj.r0 r0 = r2.loadAllPaginationJob
            if (r0 == 0) goto Le
            r0.e0()
        Le:
            Nj.r0 r0 = r2.loadAllPaginationJob
            if (r0 == 0) goto L24
            boolean r0 = r0.isActive()
            if (r0 != 0) goto L23
            Nj.r0 r0 = r2.loadAllPaginationJob
            if (r0 == 0) goto L24
            boolean r0 = r0.e0()
            r1 = 1
            if (r0 != r1) goto L24
        L23:
            return
        L24:
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    private final void prepareAndSendSearchPlaylistItemsCatalogueResults(java.lang.String r11, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r12) {
            r10 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r0 = new com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse
            r0.<init>()
            r0.setSearchTerm(r11)
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r11 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.CATALOGUE
            r0.setSearchSessionType(r11)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r11 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse
            r11.<init>()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse
            r6 = 0
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = 63
            r9 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.setData(r12)
            r11.setSong(r1)
            r0.setResults(r11)
            C9.G.m(r1)
            r10.sendResults(r0)
            return
    }

    private final void reportError(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r10, java.lang.String r11) {
            r9 = this;
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            r7 = 63
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0.setTitle(r11)
            r10.setError(r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r9 = r9.searchResultsResponseLiveData
            r9.postValue(r10)
            return
    }

    private final java.util.LinkedHashSet<com.apple.android.music.mediaapi.models.MediaEntity> searchICUSearch(java.lang.String r9, com.apple.android.music.mediaapi.models.MediaEntity[] r10) {
            r8 = this;
            java.lang.System.currentTimeMillis()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            com.apple.android.mediaservices.javanative.utils.SVSearchMatcher$SearchMatcherNative r1 = new com.apple.android.mediaservices.javanative.utils.SVSearchMatcher$SearchMatcherNative
            java.lang.String r2 = r8.localLanguage
            r3 = 3
            r4 = 0
            r1.<init>(r9, r2, r3, r4)
            if (r10 == 0) goto L69
            int r9 = r10.length
        L14:
            if (r4 >= r9) goto L69
            r2 = r10[r4]
            java.lang.String r3 = r2.getTitle()
            r5 = 2
            boolean r6 = r1.matches(r3, r5)
            if (r6 == 0) goto L27
            r0.add(r2)
            goto L66
        L27:
            r6 = 5
            boolean r3 = r1.matches(r3, r6)
            if (r3 == 0) goto L32
            r0.add(r2)
            goto L66
        L32:
            Nj.r0 r3 = r8.searchPlaylistItemsJob
            if (r3 == 0) goto L3e
            boolean r3 = r3.e0()
            r7 = 1
            if (r3 != r7) goto L3e
            goto L69
        L3e:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L49
            java.lang.String r3 = r3.getArtistName()
            goto L4a
        L49:
            r3 = 0
        L4a:
            if (r3 == 0) goto L66
            boolean r7 = Gj.A.Q(r3)
            if (r7 == 0) goto L53
            goto L66
        L53:
            boolean r5 = r1.matches(r3, r5)
            if (r5 == 0) goto L5d
            r0.add(r2)
            goto L66
        L5d:
            boolean r3 = r1.matches(r3, r6)
            if (r3 == 0) goto L66
            r0.add(r2)
        L66:
            int r4 = r4 + 1
            goto L14
        L69:
            java.lang.System.currentTimeMillis()
            r0.size()
            return r0
    }

    private final void searchPlaylistItemsCatalogue(java.lang.String r6) {
            r5 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r5.mediaApiResponse
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
            r1 = 0
            if (r0 == 0) goto L23
            r2 = 0
            r0 = r0[r2]
            if (r0 == 0) goto L23
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L23
            java.lang.String r2 = "tracks"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L23
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            goto L24
        L23:
            r0 = r1
        L24:
            Nj.G r2 = r5.scope
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1 r4 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1
            r4.<init>(r5, r6, r0, r1)
            r6 = 2
            Nj.J0 r6 = Nj.C1699g.c(r2, r3, r1, r4, r6)
            r5.searchPlaylistItemsJob = r6
            return
    }

    private final java.lang.Object searchPlaylistItemsInLibrary(java.lang.String r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            r13 = this;
            boolean r0 = r15 instanceof com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37791
            if (r0 == 0) goto L13
            r0 = r15
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.C37791) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r13 = r0.L$2
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r13
            java.lang.Object r14 = r0.L$1
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r0 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl) r0
            p020ai.r.b(r15)
            r12 = r15
            r15 = r13
            r13 = r0
            r0 = r12
            goto Lec
        L38:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L40:
            p020ai.r.b(r15)
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r15 = new com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse
            r15.<init>()
            long r4 = java.lang.System.currentTimeMillis()
            N6.f r2 = r13.itemsQueryParams
            java.util.Objects.toString(r2)
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L13c
            N6.f r9 = r13.itemsQueryParams
            r10 = r2
            com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10
            boolean r2 = r10.r()
            if (r2 == 0) goto Lb9
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r7 = r10.f37778g
            int r2 = F6.p.f3947i
            java.lang.String r2 = "library"
            kotlin.jvm.internal.l.g(r7, r2)
            java.lang.String r2 = "searchPattern"
            kotlin.jvm.internal.l.g(r14, r2)
            java.lang.String r2 = "params"
            kotlin.jvm.internal.l.g(r9, r2)
            java.lang.String r2 = "idGenerator"
            E5.b r6 = r10.f37776e
            kotlin.jvm.internal.l.g(r6, r2)
            r2 = r6
            F6.p r6 = new F6.p
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r11 = r2.getAndIncrement()
            r8 = r14
            r6.<init>(r7, r8, r9, r10, r11)
            java.util.concurrent.ExecutorService r14 = F6.n.f3939e
            Oh.o r2 = Wh.a.f25060a
            Oh.d r2 = new Oh.d
            r2.<init>(r14)
            Mh.o r14 = r6.l(r2)
            G6.i r2 = new G6.i
            E6.a r7 = r10.f37775d
            r2.<init>(r6, r7)
            Mh.f r9 = new Mh.f
            r9.<init>(r14, r2)
            G6.h r14 = new G6.h
            r14.<init>(r6, r7)
            Mh.d r2 = new Mh.d
            r2.<init>(r9, r14)
            G6.j r14 = new G6.j
            r14.<init>(r6, r7)
            Mh.g r6 = new Mh.g
            r6.<init>(r2, r14)
            goto Ld3
        Lb9:
            r8 = r14
            A6.b r14 = new A6.b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "searchForPlaylistItemsWithPattern error, state = "
            r2.<init>(r6)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = r10.f37779h
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            r14.<init>(r2)
            Mh.h r6 = p522zh.m.e(r14)
        Ld3:
            L0.g r14 = new L0.g
            r2 = 5
            r14.<init>(r13, r2)
            r0.L$0 = r13
            r0.L$1 = r8
            r0.L$2 = r15
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r14 = p515z9.j.c(r6, r14, r0)
            if (r14 != r1) goto Lea
            return r1
        Lea:
            r0 = r14
            r14 = r8
        Lec:
            com.apple.android.medialibrary.results.n r0 = (com.apple.android.medialibrary.results.n) r0
            if (r0 != 0) goto Lf8
            java.lang.String r14 = " Library Search failed, Query Results Error "
            r13.reportError(r15, r14)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lf8:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector r1 = r0.f37832b
            if (r1 == 0) goto Lff
            r1.size()
        Lff:
            java.lang.System.currentTimeMillis()
            java.lang.String r1 = r13.TAG
            java.lang.String r1 = r13.lastSearchedTerm
            java.lang.String r2 = r0.f37831a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L124
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r13.transformPlaylistItemsInLibrarySearchResultsToMediaApi(r0)
            r15.setSearchTerm(r14)
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r14 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LIBRARY
            r15.setSearchSessionType(r14)
            r15.setResults(r0)
            java.lang.System.currentTimeMillis()
            r13.sendResults(r15)
            goto L141
        L124:
            java.lang.String r13 = r13.TAG
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "Not processing old search results "
            r14.<init>(r15)
            r14.append(r2)
            java.lang.String r14 = r14.toString()
            int r13 = android.util.Log.e(r13, r14)
            Nj.K.c(r13)
            goto L141
        L13c:
            java.lang.String r14 = " Library Search failed, ML is not ready "
            r13.reportError(r15, r14)
        L141:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }

    private static final com.apple.android.medialibrary.results.n searchPlaylistItemsInLibrary$lambda$2(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1, java.lang.Throwable r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r1 = r1.TAG
            r1 = 0
            return r1
    }

    private final void sendResults(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r2) {
            r1 = this;
            Nj.r0 r0 = r1.searchPlaylistItemsJob
            if (r0 == 0) goto L7
            r0.isActive()
        L7:
            Nj.r0 r0 = r1.searchPlaylistItemsJob
            if (r0 == 0) goto L25
            if (r0 == 0) goto L16
            boolean r0 = r0.isActive()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L17
        L16:
            r0 = 0
        L17:
            kotlin.jvm.internal.l.d(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L25
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r1 = r1.searchResultsResponseLiveData
            r1.postValue(r2)
        L25:
            return
    }

    private final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse transformPlaylistItemsInLibrarySearchResultsToMediaApi(com.apple.android.medialibrary.results.n r25) {
            r24 = this;
            r0 = r25
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse
            r1.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector r2 = r0.f37832b
            r3 = 0
            if (r2 == 0) goto L12
            long r4 = r2.size()
            int r2 = (int) r4
            goto L13
        L12:
            r2 = r3
        L13:
            r4 = r3
        L14:
            if (r4 >= r2) goto Lc5
            com.apple.android.medialibrary.results.l r5 = r0.a(r4)
            if (r5 == 0) goto Lc1
            r6 = 0
            r7 = 6
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = C9.G.p(r5, r3, r6, r7)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r8 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse
            r13 = 0
            r14 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 63
            r16 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            if (r7 == 0) goto L3e
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r7.getData()
            if (r9 == 0) goto L3e
            java.util.List r9 = p242la.C5335f0.d(r9)
            goto L3f
        L3e:
            r9 = r6
        L3f:
            r8.setData(r9)
            r5.getItemCount()
            if (r7 == 0) goto L4b
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r7.getData()
        L4b:
            com.apple.android.medialibrary.results.l$a r8 = r5.f37825a
            java.util.Objects.toString(r8)
            java.util.Objects.toString(r8)
            if (r8 != 0) goto L57
            r9 = -1
            goto L5f
        L57:
            int[] r9 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.WhenMappings.$EnumSwitchMapping$0
            int r10 = r8.ordinal()
            r9 = r9[r10]
        L5f:
            r10 = 1
            if (r9 != r10) goto Lbb
            if (r7 == 0) goto La6
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
            if (r7 == 0) goto La6
            int r8 = r7.length
            r11 = r3
            r9 = r6
        L6d:
            if (r11 >= r8) goto La6
            r12 = r7[r11]
            int r13 = r12.getContentType()
            if (r13 == r10) goto L7e
            r14 = 2
            if (r13 == r14) goto L7e
            r12.getContentType()
            goto La3
        L7e:
            if (r6 != 0) goto L96
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r15 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse
            r20 = 0
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r22 = 63
            r23 = 0
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
            r6 = r15
        L96:
            if (r9 != 0) goto L9d
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L9d:
            r6.setData(r9)
            r9.add(r12)
        La3:
            int r11 = r11 + 1
            goto L6d
        La6:
            if (r6 == 0) goto Lbe
            java.util.List r7 = r6.getData()
            if (r7 == 0) goto Lbe
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            r7 = r7 ^ r10
            if (r7 != r10) goto Lbe
            r1.setSong(r6)
            goto Lbe
        Lbb:
            java.util.Objects.toString(r8)
        Lbe:
            r5.release()
        Lc1:
            int r4 = r4 + 1
            goto L14
        Lc5:
            return r1
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession
    public void cancel() {
            r2 = this;
            Nj.r0 r0 = r2.loadAllPaginationJob
            if (r0 == 0) goto L7
            r0.isActive()
        L7:
            Nj.r0 r0 = r2.searchPlaylistItemsJob
            if (r0 == 0) goto Le
            r0.isActive()
        Le:
            Nj.r0 r0 = r2.loadAllPaginationJob
            if (r0 == 0) goto L17
            java.lang.String r1 = "Cancelling pagination "
            Nj.C1727u0.f(r0, r1)
        L17:
            Nj.r0 r0 = r2.searchPlaylistItemsJob
            if (r0 == 0) goto L20
            java.lang.String r1 = "Cancelling Search"
            Nj.C1727u0.f(r0, r1)
        L20:
            Nj.r0 r2 = r2.mediaApiResponseCallbacksFlowJob
            if (r2 == 0) goto L29
            java.lang.String r0 = "Cancelling MAR callbacks"
            Nj.C1727u0.f(r2, r0)
        L29:
            return
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiResponse getMediaApiResponse() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.mediaApiResponse
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession
    public void searchPlaylistItems(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "searchTerm"
            kotlin.jvm.internal.l.g(r5, r0)
            Nj.r0 r0 = r4.searchPlaylistItemsJob
            r1 = 0
            if (r0 == 0) goto Ld
            r0.a(r1)
        Ld:
            r4.lastSearchedTerm = r5
            Nj.G r0 = r4.scope
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1
            r3.<init>(r4, r5, r1)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r0, r2, r1, r3, r5)
            r4.searchPlaylistItemsJob = r5
            return
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> searchPlaylistItemsCatalogueBruteForce(java.lang.String r7, com.apple.android.music.mediaapi.models.MediaEntity[] r8) {
            r6 = this;
            java.lang.String r6 = "searchTerm"
            kotlin.jvm.internal.l.g(r7, r6)
            if (r8 == 0) goto L41
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r0 = r8.length
            r1 = 0
            r2 = r1
        Lf:
            if (r2 >= r0) goto L40
            r3 = r8[r2]
            java.lang.String r4 = r3.getTitle()
            r5 = 1
            if (r4 == 0) goto L1f
            boolean r4 = Gj.A.F(r4, r7, r5)
            goto L20
        L1f:
            r4 = r1
        L20:
            if (r4 != 0) goto L38
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L33
            java.lang.String r4 = r4.getArtistName()
            if (r4 == 0) goto L33
            boolean r4 = Gj.A.F(r4, r7, r5)
            goto L34
        L33:
            r4 = r1
        L34:
            if (r4 == 0) goto L37
            goto L38
        L37:
            r5 = r1
        L38:
            if (r5 == 0) goto L3d
            r6.add(r3)
        L3d:
            int r2 = r2 + 1
            goto Lf
        L40:
            return r6
        L41:
            r6 = 0
            return r6
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession
    public androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsResponseObservable() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r0 = r0.searchResultsResponseLiveData
            return r0
    }
}
