package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u000f2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'H\u0002¢\u0006\u0004\b*\u0010+J \u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u00107\u001a\b\u0012\u0004\u0012\u000203068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R'\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;0'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010+R!\u0010C\u001a\b\u0012\u0004\u0012\u00020#0'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\bB\u0010+R'\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\bE\u0010+R1\u0010I\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020) H*\n\u0012\u0004\u0012\u00020)\u0018\u00010(0(0G8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\"\u0010M\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010[\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010T\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010_\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010T\u001a\u0004\b_\u0010\\\"\u0004\b`\u0010^R\u001e\u0010a\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\ba\u0010b\u0012\u0004\bc\u0010\u001bR$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010T\u001a\u0004\b\u000e\u0010\\\"\u0004\bk\u0010^R\u0016\u0010l\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010TR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR.\u0010q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160p0'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010+\"\u0004\bt\u0010uR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006|"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Landroid/os/Bundle;", "extra", "", "isLibraryContext", "", "setArgs", "(Landroid/os/Bundle;Z)V", "", "searchTerm", "getRecentAndUserPlaylistFromLibrary", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "playlist", "addSelectedItemToPlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSearchSession", "()V", "getUserPlaylistFromLibraryBySearchTerm", "LN6/g;", "libraryQueryParams", "LN6/g$a;", "getSearchDownloadState", "(LN6/g;)LN6/g$a;", "Lzh/m;", "Lcom/apple/android/medialibrary/results/l;", "queryResult", "subscribeAndHandleQueryResult", "(Lzh/m;)V", "Landroidx/lifecycle/MutableLiveData;", "", "", "getPlaylistContainersWithItemToAdd", "()Landroidx/lifecycle/MutableLiveData;", "LM6/d;", "playlistItemInfo", "params", "", "queryItemCount", "(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/i0;", "Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;", "_duplicatesDialogEvents", "LQj/i0;", "LQj/n0;", "duplicatesDialogEvents", "LQj/n0;", "getDuplicatesDialogEvents", "()LQj/n0;", "", "Lcom/apple/android/music/model/CollectionItemView;", "suggestedPlaylistResultLiveData$delegate", "Lai/k;", "getSuggestedPlaylistResultLiveData", "suggestedPlaylistResultLiveData", "libraryUserPlaylistResultLiveData$delegate", "getLibraryUserPlaylistResultLiveData", "libraryUserPlaylistResultLiveData", "libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate", "getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData", "libraryUserPlaylistWithAddToPlaylistItemResultLiveData", "Landroidx/lifecycle/H;", "kotlin.jvm.PlatformType", "libraryUserPlaylistWithAddToPlaylistItem", "Landroidx/lifecycle/H;", "getLibraryUserPlaylistWithAddToPlaylistItem", "()Landroidx/lifecycle/H;", "parentPidForNewPlaylists", "J", "getParentPidForNewPlaylists", "()J", "setParentPidForNewPlaylists", "(J)V", "isAddItemToPlaylist", "Z", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "getItemToAddToPlaylist", "()Lcom/apple/android/music/model/CollectionItemView;", "setItemToAddToPlaylist", "(Lcom/apple/android/music/model/CollectionItemView;)V", "isAddingMultipleItems", "()Z", "setAddingMultipleItems", "(Z)V", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "launchMode", "Ljava/lang/Integer;", "getLaunchMode$annotations", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "setFilterByEntity", "(LF9/a;)V", "setLibraryContext", "isFolderPlaylist", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "", "searchResultsLiveData", "Landroidx/lifecycle/MutableLiveData;", "getSearchResultsLiveData", "setSearchResultsLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "liveDataObserver", "Landroidx/lifecycle/K;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectPlaylistViewModel extends com.apple.android.music.common.BaseViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.a Companion = null;
    private static final int MOST_RECENT_PLAYLIST_COUNT_TO_DISPLAY = 3;
    private static final int MOST_RECENT_PLAYLIST_COUNT_TO_QUERY = 4;
    private static final java.lang.String TAG = null;
    private final Qj.i0<com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent> _duplicatesDialogEvents;
    private final Qj.n0<com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent> duplicatesDialogEvents;
    private F9.a filterByEntity;
    private boolean isAddItemToPlaylist;
    private boolean isAddingMultipleItems;
    private boolean isFolderPlaylist;
    private boolean isLibraryContext;
    private boolean isShowOfflineContentOnly;
    private com.apple.android.music.model.CollectionItemView itemToAddToPlaylist;
    private java.lang.Integer launchMode;
    private final p020ai.k libraryUserPlaylistResultLiveData$delegate;
    private final androidx.lifecycle.H<java.util.Set<java.lang.Long>> libraryUserPlaylistWithAddToPlaylistItem;
    private final p020ai.k libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate;
    private final androidx.lifecycle.K<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> liveDataObserver;
    private long parentPidForNewPlaylists;
    private androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> searchResultsLiveData;
    private com.apple.android.music.mediaapi.repository.MediaApiSearchSession searchSession;
    private final p020ai.k suggestedPlaylistResultLiveData$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel", f = "SelectPlaylistViewModel.kt", l = {350, 389, 406, 410}, m = "addSelectedItemToPlaylist")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f39585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.MediaEntity f39586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.io.Serializable f39587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Object f39588d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.Object f39589e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f39590f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39591g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel f39592h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f39593j;

        public b(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.b> r2) {
                r0 = this;
                r0.f39592h = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39591g = r2
                int r2 = r1.f39593j
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39593j = r2
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r2 = r1.f39592h
                r0 = 0
                java.lang.Object r1 = r2.addSelectedItemToPlaylist(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$createSearchSession$1", f = "SelectPlaylistViewModel.kt", l = {166}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel f39595b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel f39596a;

            public a(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39596a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r1
                    com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = r0.f39596a
                    androidx.lifecycle.K r0 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.access$getLiveDataObserver$p(r0)
                    r0.onChanged(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public c(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.c> r2) {
                r0 = this;
                r0.f39595b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$c r1 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$c
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = r0.f39595b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$c r0 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39594a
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
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r5 = r4.f39595b
                com.apple.android.music.mediaapi.repository.MediaApiSearchSession r1 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.access$getSearchSession$p(r5)
                if (r1 == 0) goto L3a
                Qj.n0 r1 = r1.searchResultsResponseSharedFlow()
                if (r1 == 0) goto L3a
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$c$a r3 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$c$a
                r3.<init>(r5)
                r4.f39594a = r2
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$getPlaylistContainersWithItemToAdd$1", f = "SelectPlaylistViewModel.kt", l = {294}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ N6.i f39599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel f39600d;

        public d(N6.i r1, com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f39599c = r1
                r0.f39600d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$d r0 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$d
                N6.i r1 = r2.f39599c
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r2 = r2.f39600d
                r0.<init>(r1, r2, r4)
                r0.f39598b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$d r0 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f39597a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> L7b
                goto L39
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f39598b
                Nj.G r7 = (Nj.G) r7
                com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L7b
                if (r7 != 0) goto L28
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> L7b
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L7b
                return r6
            L28:
                N6.i r1 = r6.f39599c     // Catch: java.lang.Exception -> L7b
                com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7     // Catch: java.lang.Exception -> L7b
                zh.m r7 = r7.R(r1)     // Catch: java.lang.Exception -> L7b
                r6.f39597a = r2     // Catch: java.lang.Exception -> L7b
                java.lang.Object r7 = com.apple.android.music.utils.P0.a(r7, r6)     // Catch: java.lang.Exception -> L7b
                if (r7 != r0) goto L39
                return r0
            L39:
                java.lang.String r0 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r7, r0)     // Catch: java.lang.Exception -> L7b
                com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7     // Catch: java.lang.Exception -> L7b
                int r0 = r7.getItemCount()     // Catch: java.lang.Throwable -> L68
                if (r0 <= 0) goto L73
                java.util.LinkedHashSet r0 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> L68
                r0.<init>()     // Catch: java.lang.Throwable -> L68
                int r1 = r7.getItemCount()     // Catch: java.lang.Throwable -> L68
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L68
                r2 = 0
            L53:
                if (r2 >= r1) goto L6a
                com.apple.android.music.model.CollectionItemView r3 = r7.getItemAtIndex(r2)     // Catch: java.lang.Throwable -> L68
                long r3 = r3.getPersistentId()     // Catch: java.lang.Throwable -> L68
                java.lang.Long r5 = new java.lang.Long     // Catch: java.lang.Throwable -> L68
                r5.<init>(r3)     // Catch: java.lang.Throwable -> L68
                r0.add(r5)     // Catch: java.lang.Throwable -> L68
                int r2 = r2 + 1
                goto L53
            L68:
                r6 = move-exception
                goto L77
            L6a:
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r6 = r6.f39600d     // Catch: java.lang.Throwable -> L68
                androidx.lifecycle.MutableLiveData r6 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.access$getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData(r6)     // Catch: java.lang.Throwable -> L68
                com.apple.android.music.utils.ExtensionsKt.x(r6, r0)     // Catch: java.lang.Throwable -> L68
            L73:
                r7.release()     // Catch: java.lang.Exception -> L7b
                goto L7e
            L77:
                r7.release()     // Catch: java.lang.Exception -> L7b
                throw r6     // Catch: java.lang.Exception -> L7b
            L7b:
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.access$getTAG$cp()
            L7e:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T, R> implements Dh.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel f39601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.model.LibraryQueryHelper f39602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f39603c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary f39604d;

        public e(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1, com.apple.android.music.library.model.LibraryQueryHelper r2, long r3, com.apple.android.medialibrary.library.MediaLibrary r5) {
                r0 = this;
                r0.<init>()
                r0.f39601a = r1
                r0.f39602b = r2
                r0.f39603c = r3
                r0.f39604d = r5
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object r8) {
                r7 = this;
                com.apple.android.medialibrary.results.l r8 = (com.apple.android.medialibrary.results.l) r8
                java.lang.String r0 = "recentQueryResults"
                kotlin.jvm.internal.l.g(r8, r0)
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.access$getTAG$cp()
                r8.getItemCount()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                int r1 = r8.getItemCount()
                r2 = 0
            L17:
                r3 = 3
                if (r2 >= r1) goto L3c
                com.apple.android.music.model.CollectionItemView r4 = r8.getItemAtIndex(r2)
                boolean r5 = r4 instanceof com.apple.android.music.model.Playlist
                if (r5 == 0) goto L25
                com.apple.android.music.model.Playlist r4 = (com.apple.android.music.model.Playlist) r4
                goto L26
            L25:
                r4 = 0
            L26:
                if (r4 == 0) goto L39
                boolean r5 = r4.isEditable()
                r6 = 1
                if (r5 != r6) goto L39
                r0.add(r4)
                int r4 = r0.size()
                if (r4 != r3) goto L39
                goto L3c
            L39:
                int r2 = r2 + 1
                goto L17
            L3c:
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r8 = r7.f39601a
                boolean r1 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.access$isFolderPlaylist$p(r8)
                if (r1 != 0) goto L53
                int r1 = r0.size()
                if (r1 >= r3) goto L4b
                goto L53
            L4b:
                androidx.lifecycle.MutableLiveData r8 = r8.getSuggestedPlaylistResultLiveData()
                r8.postValue(r0)
                goto L5f
            L53:
                androidx.lifecycle.MutableLiveData r8 = r8.getSuggestedPlaylistResultLiveData()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r8.postValue(r0)
            L5f:
                N6.i$b r8 = N6.i.b.USER_CREATED_PLAYLISTS
                N6.i$b r0 = N6.i.b.COLLABORATIVE_PLAYLISTS
                N6.i$b[] r8 = new N6.i.b[]{r8, r0}
                java.util.List r8 = p042bi.o.t(r8)
                com.apple.android.music.library.model.LibraryQueryHelper r0 = r7.f39602b
                long r1 = r7.f39603c
                N6.g r8 = r0.getLibraryPlaylistsParams(r1, r8)
                N6.l$a r0 = N6.l.a.BY_FOLDERS_FIRST
                N6.l r0 = N6.l.a(r0)
                r8.d(r0)
                com.apple.android.medialibrary.library.MediaLibrary r7 = r7.f39604d
                zh.m r7 = r7.R(r8)
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel", f = "SelectPlaylistViewModel.kt", l = {443}, m = "queryItemCount")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel f39606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39607c;

        public f(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.f> r2) {
                r0 = this;
                r0.f39606b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39605a = r2
                int r2 = r1.f39607c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39607c = r2
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r2 = r1.f39606b
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.access$queryItemCount(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$subscribeAndHandleQueryResult$1", f = "SelectPlaylistViewModel.kt", l = {251}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f39609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel f39610c;

        public g(p522zh.m<com.apple.android.medialibrary.results.l> r1, com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.g> r3) {
                r0 = this;
                r0.f39609b = r1
                r0.f39610c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$g r2 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$g
                zh.m<com.apple.android.medialibrary.results.l> r0 = r1.f39609b
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1 = r1.f39610c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$g r0 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f39608a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)     // Catch: java.lang.Exception -> L2f
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                zh.m<com.apple.android.medialibrary.results.l> r4 = r3.f39609b     // Catch: java.lang.Exception -> L2f
                r3.f39608a = r2     // Catch: java.lang.Exception -> L2f
                java.lang.Object r4 = com.apple.android.music.utils.P0.a(r4, r3)     // Catch: java.lang.Exception -> L2f
                if (r4 != r0) goto L23
                return r0
            L23:
                com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4     // Catch: java.lang.Exception -> L2f
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r3 = r3.f39610c     // Catch: java.lang.Exception -> L2f
                androidx.lifecycle.MutableLiveData r3 = r3.getLibraryUserPlaylistResultLiveData()     // Catch: java.lang.Exception -> L2f
                com.apple.android.music.utils.ExtensionsKt.x(r3, r4)     // Catch: java.lang.Exception -> L2f
                goto L32
            L2f:
                com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.access$getTAG$cp()
            L32:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.Companion = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel> r1 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.i()
            if (r0 != 0) goto L17
            java.lang.String r0 = ""
        L17:
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.TAG = r0
            return
    }

    public SelectPlaylistViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
            r1 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>(r2, r3, r4, r5)
            Pj.a r2 = Pj.a.DROP_OLDEST
            r3 = 1
            r4 = 0
            r5 = 2
            Qj.o0 r2 = Qj.q0.b(r3, r4, r2, r5)
            r1._duplicatesDialogEvents = r2
            Qj.k0 r2 = com.apple.android.music.library3.Q0.e(r2)
            r1.duplicatesDialogEvents = r2
            Sa.F r2 = new Sa.F
            r3 = 1
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.suggestedPlaylistResultLiveData$delegate = r2
            Sa.G r2 = new Sa.G
            r3 = 3
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.libraryUserPlaylistResultLiveData$delegate = r2
            F7.i r2 = new F7.i
            r3 = 2
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate = r2
            androidx.lifecycle.MutableLiveData r2 = r1.getLibraryUserPlaylistResultLiveData()
            Z.k r3 = new Z.k
            r5 = 5
            r3.<init>(r1, r5)
            androidx.lifecycle.MediatorLiveData r2 = androidx.lifecycle.Transformations.b(r2, r3)
            r1.libraryUserPlaylistWithAddToPlaylistItem = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r1.launchMode = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.searchResultsLiveData = r2
            com.apple.android.music.collection.mediaapi.viewmodel.u r2 = new com.apple.android.music.collection.mediaapi.viewmodel.u
            r3 = 0
            r2.<init>(r1, r3)
            r1.liveDataObserver = r2
            return
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.K access$getLiveDataObserver$p(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0) {
            androidx.lifecycle.K<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r0 = r0.liveDataObserver
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSession access$getSearchSession$p(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0) {
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r0.searchSession
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.TAG
            return r0
    }

    public static final /* synthetic */ boolean access$isFolderPlaylist$p(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0) {
            boolean r0 = r0.isFolderPlaylist
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryItemCount(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0, M6.d r1, N6.g r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.queryItemCount(r1, r2, r3)
            return r0
    }

    private static final void addSelectedItemToPlaylist$lambda$9(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r3, com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r4) {
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r0 = new com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent
            int r1 = r4.f37805b
            com.apple.android.music.collection.mediaapi.viewmodel.w r2 = new com.apple.android.music.collection.mediaapi.viewmodel.w
            r2.<init>(r4, r3)
            int r4 = r4.f37806c
            r0.<init>(r1, r4, r2)
            Qj.i0<com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent> r3 = r3._duplicatesDialogEvents
            r3.a(r0)
            return
    }

    private static final void addSelectedItemToPlaylist$lambda$9$lambda$8(com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r0, com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1, boolean r2) {
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent$a r0 = r0.f37807d
            r0.a(r2)
            Qj.i0<com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent> r0 = r1._duplicatesDialogEvents
            r0.h()
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0, com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r1) {
            addSelectedItemToPlaylist$lambda$9(r0, r1)
            return
    }

    public static /* synthetic */ void c(com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r0, com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1, boolean r2) {
            addSelectedItemToPlaylist$lambda$9$lambda$8(r0, r1, r2)
            return
    }

    private final void createSearchSession() {
            r7 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r7.searchSession
            if (r0 != 0) goto L27
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r0.getInstance()
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r2 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LIBRARY
            u3.a r3 = androidx.lifecycle.c0.a(r7)
            r6 = 0
            r4 = 0
            r5 = 4
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.DefaultImpls.createMediaApiSearchSession$default(r1, r2, r3, r4, r5, r6)
            r7.searchSession = r0
            u3.a r0 = androidx.lifecycle.c0.a(r7)
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$c r1 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$c
            r2 = 0
            r1.<init>(r7, r2)
            r7 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r7)
        L27:
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1) {
            liveDataObserver$lambda$4(r0, r1)
            return
    }

    public static /* synthetic */ androidx.lifecycle.H e(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0, com.apple.android.medialibrary.results.l r1) {
            androidx.lifecycle.H r0 = libraryUserPlaylistWithAddToPlaylistItem$lambda$3(r0, r1)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData f() {
            androidx.lifecycle.MutableLiveData r0 = suggestedPlaylistResultLiveData_delegate$lambda$0()
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData g() {
            androidx.lifecycle.MutableLiveData r0 = libraryUserPlaylistWithAddToPlaylistItemResultLiveData_delegate$lambda$2()
            return r0
    }

    private static /* synthetic */ void getLaunchMode$annotations() {
            return
    }

    private final androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.Long>> getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData() {
            r0 = this;
            ai.k r0 = r0.libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.Long>> getPlaylistContainersWithItemToAdd() {
            r7 = this;
            N6.i$a r0 = new N6.i$a
            r0.<init>()
            N6.i$b r1 = N6.i.b.USER_CREATED_PLAYLISTS
            r0.b(r1)
            N6.i$b r1 = N6.i.b.COLLABORATIVE_PLAYLISTS
            int r2 = r0.f13196o
            int r1 = r1.a()
            r1 = r1 | r2
            r0.f13196o = r1
            N6.l$a r1 = N6.l.a.BY_TITLE
            N6.l r1 = N6.l.a(r1)
            r0.f13176a = r1
            N6.g r0 = r0.a()
            com.apple.android.music.model.CollectionItemView r1 = r7.itemToAddToPlaylist
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L61
            long r5 = r1.getPersistentId()
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L61
            com.apple.android.music.model.CollectionItemView r1 = r7.itemToAddToPlaylist
            if (r1 == 0) goto L3f
            java.lang.String r1 = r1.getId()
            if (r1 == 0) goto L3f
            java.lang.Long r1 = Gj.v.r(r1)
            goto L40
        L3f:
            r1 = r2
        L40:
            if (r1 != 0) goto L4e
            com.apple.android.music.model.CollectionItemView r0 = r7.itemToAddToPlaylist
            if (r0 == 0) goto L49
            r0.getTitle()
        L49:
            androidx.lifecycle.MutableLiveData r7 = r7.getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData()
            return r7
        L4e:
            com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r4 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID
            long r5 = r1.longValue()
            M6.d r1 = new M6.d
            r1.<init>(r3, r4, r5)
            r3 = r0
            N6.h r3 = (N6.h) r3
            r3.f13172k = r1
            goto L7e
        L61:
            com.apple.android.music.model.CollectionItemView r1 = r7.itemToAddToPlaylist
            if (r1 == 0) goto L69
            long r3 = r1.getPersistentId()
        L69:
            com.apple.android.music.model.CollectionItemView r1 = r7.itemToAddToPlaylist
            if (r1 == 0) goto L70
            r1.getPersistentId()
        L70:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r5 = M6.d.b.ID_TYPE_PID
            M6.d r6 = new M6.d
            r6.<init>(r1, r5, r3)
            r1 = r0
            N6.h r1 = (N6.h) r1
            r1.f13172k = r6
        L7e:
            u3.a r1 = androidx.lifecycle.c0.a(r7)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$d r4 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$d
            N6.i r0 = (N6.i) r0
            r4.<init>(r0, r7, r2)
            r0 = 2
            Nj.C1699g.c(r1, r3, r2, r4, r0)
            androidx.lifecycle.MutableLiveData r7 = r7.getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData()
            return r7
    }

    public static /* synthetic */ void getRecentAndUserPlaylistFromLibrary$default(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0, java.lang.String r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.getRecentAndUserPlaylistFromLibrary(r1)
            return
    }

    private final N6.g.a getSearchDownloadState(N6.g r1) {
            r0 = this;
            boolean r0 = r1 instanceof N6.a
            if (r0 == 0) goto Lc
            N6.a r1 = (N6.a) r1
            N6.g$a r0 = r1.f13133r
            kotlin.jvm.internal.l.d(r0)
            return r0
        Lc:
            if (r1 == 0) goto L16
            N6.g$a r0 = r1.getDownloadState()
            if (r0 != 0) goto L15
            goto L16
        L15:
            return r0
        L16:
            N6.g$a r0 = N6.g.a.None
            return r0
    }

    private final void getUserPlaylistFromLibraryBySearchTerm(java.lang.String r6) {
            r5 = this;
            long r0 = r5.parentPidForNewPlaylists
            com.apple.android.music.library.model.LibraryQueryHelper r2 = new com.apple.android.music.library.model.LibraryQueryHelper
            r3 = 0
            r2.<init>(r3)
            N6.i$b r3 = N6.i.b.USER_CREATED_PLAYLISTS
            N6.i$b r4 = N6.i.b.COLLABORATIVE_PLAYLISTS
            N6.i$b[] r3 = new N6.i.b[]{r3, r4}
            java.util.List r3 = p042bi.o.t(r3)
            N6.g r0 = r2.getLibraryPlaylistsParams(r0, r3)
            N6.g$a r1 = r5.getSearchDownloadState(r0)
            r0.b(r1)
            if (r6 == 0) goto L2a
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r5 = r5.searchSession
            if (r5 == 0) goto L2a
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            r5.searchLibrary(r6, r0, r1)
        L2a:
            return
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData h() {
            androidx.lifecycle.MutableLiveData r0 = libraryUserPlaylistResultLiveData_delegate$lambda$1()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData libraryUserPlaylistResultLiveData_delegate$lambda$1() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.H libraryUserPlaylistWithAddToPlaylistItem$lambda$3(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0, com.apple.android.medialibrary.results.l r1) {
            androidx.lifecycle.MutableLiveData r0 = r0.getPlaylistContainersWithItemToAdd()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData libraryUserPlaylistWithAddToPlaylistItemResultLiveData_delegate$lambda$2() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private static final void liveDataObserver$lambda$4(com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r2, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r3) {
            r0 = 0
            if (r3 == 0) goto L8
            com.apple.android.music.mediaapi.models.Error r1 = r3.getError()
            goto L9
        L8:
            r1 = r0
        L9:
            if (r1 == 0) goto Lc
            return
        Lc:
            if (r3 == 0) goto L23
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r3.getResults()
            if (r1 == 0) goto L23
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getPlaylist()
            if (r1 == 0) goto L23
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto L23
            r1.size()
        L23:
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r2.searchResultsLiveData
            if (r3 == 0) goto L37
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r3 = r3.getResults()
            if (r3 == 0) goto L37
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r3 = r3.getPlaylist()
            if (r3 == 0) goto L37
            java.util.List r0 = r3.getData()
        L37:
            r2.postValue(r0)
            return
    }

    private final java.lang.Object queryItemCount(M6.d r5, N6.g r6, kotlin.coroutines.Continuation<? super java.lang.Integer> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.f
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$f r0 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.f) r0
            int r1 = r0.f39607c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39607c = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$f r0 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$f
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.f39605a
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f39607c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L4e
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L3f
            java.lang.Integer r4 = new java.lang.Integer
            r5 = 0
            r4.<init>(r5)
            return r4
        L3f:
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r4 = r4.e(r5, r6)
            r0.f39607c = r2
            java.lang.Object r4 = B3.h.g(r4, r0)
            if (r4 != r7) goto L4e
            return r7
        L4e:
            java.lang.String r5 = "await(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
            int r5 = r4.getItemCount()     // Catch: java.lang.Throwable -> L62
            r4.release()
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r5)
            return r4
        L62:
            r5 = move-exception
            r4.release()
            throw r5
    }

    private final void subscribeAndHandleQueryResult(p522zh.m<com.apple.android.medialibrary.results.l> r5) {
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$g r2 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$g
            r3 = 0
            r2.<init>(r5, r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    private static final androidx.lifecycle.MutableLiveData suggestedPlaylistResultLiveData_delegate$lambda$0() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    public final java.lang.Object addSelectedItemToPlaylist(com.apple.android.music.mediaapi.models.MediaEntity r20, kotlin.coroutines.Continuation<? super java.lang.Boolean> r21) {
            r19 = this;
            r0 = r19
            r1 = r21
            boolean r2 = r1 instanceof com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.b
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$b r2 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.b) r2
            int r3 = r2.f39593j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f39593j = r3
            goto L1c
        L17:
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$b r2 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$b
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f39591g
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f39593j
            r5 = 4
            r6 = 2
            r7 = 3
            r8 = 1
            r9 = 0
            if (r4 == 0) goto L8d
            if (r4 == r8) goto L6e
            if (r4 == r6) goto L53
            if (r4 == r7) goto L42
            if (r4 != r5) goto L3a
            java.lang.Object r0 = r2.f39585a
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            p020ai.r.b(r1)     // Catch: java.lang.Exception -> L217
            goto L1f0
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            int r0 = r2.f39590f
            java.io.Serializable r4 = r2.f39587c
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r2.f39586b
            java.lang.Object r10 = r2.f39585a
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r10 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel) r10
            p020ai.r.b(r1)     // Catch: java.lang.Exception -> L217
            goto L1c1
        L53:
            int r0 = r2.f39590f
            java.lang.Object r4 = r2.f39589e
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            java.lang.Object r6 = r2.f39588d
            N6.g r6 = (N6.g) r6
            java.io.Serializable r10 = r2.f39587c
            M6.d r10 = (M6.d) r10
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r2.f39586b
            java.lang.Object r12 = r2.f39585a
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r12 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel) r12
            p020ai.r.b(r1)     // Catch: java.lang.Exception -> L21a
            r15 = r10
            r10 = r12
            goto L191
        L6e:
            java.lang.Object r0 = r2.f39589e
            N6.g r0 = (N6.g) r0
            java.lang.Object r4 = r2.f39588d
            java.lang.String r4 = (java.lang.String) r4
            java.io.Serializable r10 = r2.f39587c
            M6.d r10 = (M6.d) r10
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r2.f39586b
            java.lang.Object r12 = r2.f39585a
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r12 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel) r12
            p020ai.r.b(r1)
            r15 = r11
            r11 = r1
            r1 = r15
            r15 = r10
            r10 = r0
            r0 = r12
        L89:
            r17 = r4
            goto L10e
        L8d:
            p020ai.r.b(r1)
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r4 = M6.d.b.ID_TYPE_PID
            java.lang.Long r10 = r20.getPersistentId()
            if (r10 == 0) goto L9f
            long r10 = r10.longValue()
            goto La1
        L9f:
            r10 = 0
        La1:
            M6.d r12 = new M6.d
            r12.<init>(r1, r4, r10)
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r12.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r1 = r1.get()
            r1.setFromCollectionLibrary(r8)
            F9.a r1 = r0.filterByEntity
            if (r1 == 0) goto Ld1
            java.lang.String r4 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.TAG
            kotlin.jvm.internal.l.d(r1)
            F9.a r1 = r0.filterByEntity
            M6.d r1 = F9.o.c(r1)
            if (r1 == 0) goto Lc8
            java.util.List r1 = Bd.c.l(r1)
            r12.e(r1)
            goto Ld1
        Lc8:
            java.lang.String r1 = "addItemToPlaylist filterByEntity is not supported "
            int r1 = android.util.Log.e(r4, r1)
            Nj.K.c(r1)
        Ld1:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.storeapi.model.UserProfile r1 = Xa.c.c()
            if (r1 == 0) goto Le5
            java.lang.String r1 = r1.getSocialProfileId()
            if (r1 != 0) goto Le3
            goto Le5
        Le3:
            r4 = r1
            goto Le8
        Le5:
            java.lang.String r1 = ""
            goto Le3
        Le8:
            N6.f$a r1 = new N6.f$a
            r1.<init>()
            r10 = 0
            r1.f13181f = r10
            N6.f r10 = new N6.f
            r10.<init>(r1)
            r2.f39585a = r0
            r1 = r20
            r2.f39586b = r1
            r2.f39587c = r12
            r2.f39588d = r4
            r2.f39589e = r10
            r2.f39593j = r8
            java.lang.Object r11 = r0.queryItemCount(r12, r10, r2)
            if (r11 != r3) goto L10b
            goto L1ee
        L10b:
            r15 = r12
            goto L89
        L10e:
            java.lang.Number r11 = (java.lang.Number) r11
            int r4 = r11.intValue()
            com.apple.android.music.model.CollectionItemView r11 = r0.itemToAddToPlaylist
            if (r11 != 0) goto L11b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L11b:
            boolean r12 = r0.isAddingMultipleItems
            if (r12 == 0) goto L133
            r12 = r11
            com.apple.android.music.model.PlaylistCollectionItem r12 = (com.apple.android.music.model.PlaylistCollectionItem) r12
            java.util.Map r12 = r12.getChildren()
            java.util.Collection r12 = r12.values()
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.List r12 = p042bi.v.M0(r12)
        L130:
            r16 = r12
            goto L138
        L133:
            java.util.List r12 = Bd.c.l(r11)
            goto L130
        L138:
            com.apple.android.music.collection.mediaapi.viewmodel.v r14 = new com.apple.android.music.collection.mediaapi.viewmodel.v
            r14.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()
            if (r12 != 0) goto L146
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L146:
            r13 = r12
            com.apple.android.medialibrary.library.a r13 = (com.apple.android.medialibrary.library.a) r13     // Catch: java.lang.Exception -> L21a
            boolean r12 = r13.isReady()     // Catch: java.lang.Exception -> L21a
            if (r12 != 0) goto L169
            A6.b r12 = new A6.b     // Catch: java.lang.Exception -> L21a
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L21a
            java.lang.String r8 = "addItemsToPlaylist error, state = "
            r14.<init>(r8)     // Catch: java.lang.Exception -> L21a
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r8 = r13.f37779h     // Catch: java.lang.Exception -> L21a
            r14.append(r8)     // Catch: java.lang.Exception -> L21a
            java.lang.String r8 = r14.toString()     // Catch: java.lang.Exception -> L21a
            r12.<init>(r8)     // Catch: java.lang.Exception -> L21a
            Mh.h r8 = p522zh.m.e(r12)     // Catch: java.lang.Exception -> L21a
            goto L173
        L169:
            A6.h r12 = new A6.h     // Catch: java.lang.Exception -> L21a
            r12.<init>(r13, r14, r15, r16, r17)     // Catch: java.lang.Exception -> L21a
            Mh.b r8 = new Mh.b     // Catch: java.lang.Exception -> L21a
            r8.<init>(r12)     // Catch: java.lang.Exception -> L21a
        L173:
            r2.f39585a = r0     // Catch: java.lang.Exception -> L21a
            r2.f39586b = r1     // Catch: java.lang.Exception -> L21a
            r2.f39587c = r15     // Catch: java.lang.Exception -> L21a
            r2.f39588d = r10     // Catch: java.lang.Exception -> L21a
            r2.f39589e = r11     // Catch: java.lang.Exception -> L21a
            r2.f39590f = r4     // Catch: java.lang.Exception -> L21a
            r2.f39593j = r6     // Catch: java.lang.Exception -> L21a
            java.lang.Object r6 = B3.h.g(r8, r2)     // Catch: java.lang.Exception -> L21a
            if (r6 != r3) goto L188
            goto L1ee
        L188:
            r18 = r10
            r10 = r0
            r0 = r4
            r4 = r11
            r11 = r1
            r1 = r6
            r6 = r18
        L191:
            com.apple.android.medialibrary.results.SVMediaError r1 = (com.apple.android.medialibrary.results.SVMediaError) r1     // Catch: java.lang.Exception -> L21a
            kotlin.jvm.internal.l.d(r1)
            com.apple.android.medialibrary.results.SVMediaError$a r8 = r1.code()
            com.apple.android.medialibrary.results.SVMediaError$a r12 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r8 == r12) goto L1a8
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r1.code()
            java.util.Objects.toString(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L1a8:
            kotlin.jvm.internal.l.d(r15)     // Catch: java.lang.Exception -> L217
            r2.f39585a = r10     // Catch: java.lang.Exception -> L217
            r2.f39586b = r11     // Catch: java.lang.Exception -> L217
            r2.f39587c = r4     // Catch: java.lang.Exception -> L217
            r2.f39588d = r9     // Catch: java.lang.Exception -> L217
            r2.f39589e = r9     // Catch: java.lang.Exception -> L217
            r2.f39590f = r0     // Catch: java.lang.Exception -> L217
            r2.f39593j = r7     // Catch: java.lang.Exception -> L217
            java.lang.Object r1 = r10.queryItemCount(r15, r6, r2)     // Catch: java.lang.Exception -> L217
            if (r1 != r3) goto L1c0
            goto L1ee
        L1c0:
            r6 = r11
        L1c1:
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Exception -> L217
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L217
            lh.b r8 = p248lh.b.b()     // Catch: java.lang.Exception -> L217
            com.apple.android.music.events.SnackBarEvent r11 = new com.apple.android.music.events.SnackBarEvent     // Catch: java.lang.Exception -> L217
            W7.d$c r12 = W7.d.c.ADD_TO_PLAYLIST_SONGS     // Catch: java.lang.Exception -> L217
            java.lang.String r6 = r6.getTitle()     // Catch: java.lang.Exception -> L217
            int r1 = r1 - r0
            r11.<init>(r12, r6, r1)     // Catch: java.lang.Exception -> L217
            r8.f(r11)     // Catch: java.lang.Exception -> L217
            boolean r0 = r10.isAddingMultipleItems     // Catch: java.lang.Exception -> L217
            if (r0 != 0) goto L217
            ja.Y r0 = p202ja.Y.f60604a     // Catch: java.lang.Exception -> L217
            r2.f39585a = r4     // Catch: java.lang.Exception -> L217
            r2.f39586b = r9     // Catch: java.lang.Exception -> L217
            r2.f39587c = r9     // Catch: java.lang.Exception -> L217
            r2.f39593j = r5     // Catch: java.lang.Exception -> L217
            java.lang.Enum r1 = r0.d(r2)     // Catch: java.lang.Exception -> L217
            if (r1 != r3) goto L1ef
        L1ee:
            return r3
        L1ef:
            r0 = r4
        L1f0:
            com.apple.android.medialibrary.library.MediaLibrary$b r2 = com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary     // Catch: java.lang.Exception -> L217
            if (r1 != r2) goto L217
            r1 = 1
            r0.setInLibrary(r1)     // Catch: java.lang.Exception -> L217
            com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1 = new com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent     // Catch: java.lang.Exception -> L217
            java.lang.String r2 = r0.getId()     // Catch: java.lang.Exception -> L217
            r1.<init>(r2, r7)     // Catch: java.lang.Exception -> L217
            boolean r2 = r0 instanceof com.apple.android.music.model.BaseContentItem     // Catch: java.lang.Exception -> L217
            if (r2 == 0) goto L208
            r9 = r0
            com.apple.android.music.model.BaseContentItem r9 = (com.apple.android.music.model.BaseContentItem) r9     // Catch: java.lang.Exception -> L217
        L208:
            if (r9 == 0) goto L20d
            r9.getArtistId()     // Catch: java.lang.Exception -> L217
        L20d:
            P9.d r0 = new P9.d     // Catch: java.lang.Exception -> L217
            r2 = 27
            r0.<init>(r2, r1)     // Catch: java.lang.Exception -> L217
            P9.f.a(r0)     // Catch: java.lang.Exception -> L217
        L217:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L21a:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
    }

    public final Qj.n0<com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent> getDuplicatesDialogEvents() {
            r0 = this;
            Qj.n0<com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent> r0 = r0.duplicatesDialogEvents
            return r0
    }

    public final F9.a getFilterByEntity() {
            r0 = this;
            F9.a r0 = r0.filterByEntity
            return r0
    }

    public final com.apple.android.music.model.CollectionItemView getItemToAddToPlaylist() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.itemToAddToPlaylist
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.results.l> getLibraryUserPlaylistResultLiveData() {
            r0 = this;
            ai.k r0 = r0.libraryUserPlaylistResultLiveData$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    public final androidx.lifecycle.H<java.util.Set<java.lang.Long>> getLibraryUserPlaylistWithAddToPlaylistItem() {
            r0 = this;
            androidx.lifecycle.H<java.util.Set<java.lang.Long>> r0 = r0.libraryUserPlaylistWithAddToPlaylistItem
            return r0
    }

    public final long getParentPidForNewPlaylists() {
            r2 = this;
            long r0 = r2.parentPidForNewPlaylists
            return r0
    }

    public final void getRecentAndUserPlaylistFromLibrary(java.lang.String r9) {
            r8 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 0
            if (r0 == 0) goto Le
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.r()
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 != 0) goto L12
            goto L31
        L12:
            if (r9 == 0) goto L1d
            int r0 = r9.length()
            if (r0 != 0) goto L1b
            goto L1d
        L1b:
            r0 = r1
            goto L1e
        L1d:
            r0 = 1
        L1e:
            if (r0 != 0) goto L24
            r8.getUserPlaylistFromLibraryBySearchTerm(r9)
            return
        L24:
            long r5 = r8.parentPidForNewPlaylists
            com.apple.android.music.library.model.LibraryQueryHelper r4 = new com.apple.android.music.library.model.LibraryQueryHelper
            r4.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            if (r7 != 0) goto L32
        L31:
            return
        L32:
            long r0 = r8.parentPidForNewPlaylists
            r9 = 4
            zh.m r9 = r4.getLibraryRecentPlaylists(r0, r9)
            if (r9 == 0) goto L46
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$e r2 = new com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$e
            r3 = r8
            r2.<init>(r3, r4, r5, r7)
            Mh.i r8 = r9.f(r2)
            goto L48
        L46:
            r3 = r8
            r8 = 0
        L48:
            r3.subscribeAndHandleQueryResult(r8)
            return
    }

    public final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getSearchResultsLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.searchResultsLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.model.CollectionItemView>> getSuggestedPlaylistResultLiveData() {
            r0 = this;
            ai.k r0 = r0.suggestedPlaylistResultLiveData$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    public final boolean isAddingMultipleItems() {
            r0 = this;
            boolean r0 = r0.isAddingMultipleItems
            return r0
    }

    public final boolean isLibraryContext() {
            r0 = this;
            boolean r0 = r0.isLibraryContext
            return r0
    }

    public final boolean isShowOfflineContentOnly() {
            r0 = this;
            boolean r0 = r0.isShowOfflineContentOnly
            return r0
    }

    public final void setAddingMultipleItems(boolean r1) {
            r0 = this;
            r0.isAddingMultipleItems = r1
            return
    }

    public final void setArgs(android.os.Bundle r4, boolean r5) {
            r3 = this;
            if (r4 == 0) goto L5e
            java.lang.String r0 = "intent_key_add_item_to_playlist_in_mode"
            r1 = 0
            boolean r0 = r4.getBoolean(r0, r1)
            r3.isAddItemToPlaylist = r0
            java.lang.String r0 = "intent_key_add_item_to_playlist"
            java.io.Serializable r0 = r4.getSerializable(r0)
            boolean r2 = r0 instanceof com.apple.android.music.model.CollectionItemView
            if (r2 == 0) goto L18
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            goto L19
        L18:
            r0 = 0
        L19:
            if (r0 != 0) goto L1d
            com.apple.android.music.model.CollectionItemView r0 = r3.itemToAddToPlaylist
        L1d:
            r3.itemToAddToPlaylist = r0
            java.lang.String r0 = "intent_key_is_adding_multiple_items_to_playlist"
            boolean r0 = r4.getBoolean(r0, r1)
            r3.isAddingMultipleItems = r0
            java.lang.String r0 = "intent_key_library_downloaded_music"
            boolean r0 = r4.getBoolean(r0)
            r3.isShowOfflineContentOnly = r0
            java.lang.String r0 = "launchMode"
            int r0 = r4.getInt(r0, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.launchMode = r0
            java.lang.String r0 = "intent_key_filter_by_entity"
            android.os.Parcelable r0 = r4.getParcelable(r0)
            F9.a r0 = (F9.a) r0
            r3.filterByEntity = r0
            java.lang.String r0 = "intent_key_is_playlist_folder"
            boolean r0 = r4.getBoolean(r0, r1)
            r3.isFolderPlaylist = r0
            if (r0 == 0) goto L59
            java.lang.String r0 = "medialibrary_pid"
            r1 = 0
            long r0 = r4.getLong(r0, r1)
            r3.parentPidForNewPlaylists = r0
        L59:
            r3.isLibraryContext = r5
            r3.createSearchSession()
        L5e:
            return
    }

    public final void setFilterByEntity(F9.a r1) {
            r0 = this;
            r0.filterByEntity = r1
            return
    }

    public final void setItemToAddToPlaylist(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0.itemToAddToPlaylist = r1
            return
    }

    public final void setLibraryContext(boolean r1) {
            r0 = this;
            r0.isLibraryContext = r1
            return
    }

    public final void setParentPidForNewPlaylists(long r1) {
            r0 = this;
            r0.parentPidForNewPlaylists = r1
            return
    }

    public final void setSearchResultsLiveData(androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.searchResultsLiveData = r2
            return
    }

    public final void setShowOfflineContentOnly(boolean r1) {
            r0 = this;
            r0.isShowOfflineContentOnly = r1
            return
    }
}
