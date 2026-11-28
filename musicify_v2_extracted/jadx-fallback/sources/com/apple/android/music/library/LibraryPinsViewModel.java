package com.apple.android.music.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 p2\u00020\u0001:\u0001qB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\r\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\bJ\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\bJ\u001b\u0010#\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\bJ\u0015\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0016¢\u0006\u0004\b'\u0010\u0019J\r\u0010(\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010-\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020*2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010\bR \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0!0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R#\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0!0=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020*0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010<R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020*0=8\u0006¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010AR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020*0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010<R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020*0=8\u0006¢\u0006\f\n\u0004\bF\u0010?\u001a\u0004\bG\u0010AR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00160:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010<R\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00160=8\u0006¢\u0006\f\n\u0004\bI\u0010?\u001a\u0004\bJ\u0010AR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00160:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010<R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00160=8\u0006¢\u0006\f\n\u0004\bL\u0010?\u001a\u0004\bM\u0010AR\u0016\u0010N\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u0016\u0010Q\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0016\u0010R\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010SR\u0016\u0010U\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010OR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010]\u001a\u0002052\u0006\u0010\\\u001a\u0002058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b]\u0010S\u001a\u0004\b^\u0010_R\u0016\u0010`\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010SR\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR$\u0010f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0dj\b\u0012\u0004\u0012\u00020\u000e`e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR(\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\\\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010h\u001a\u0004\bi\u0010jR\u0014\u0010n\u001a\u00020k8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010)¨\u0006r"}, d2 = {"Lcom/apple/android/music/library/LibraryPinsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "onStart", "()V", "Landroid/os/Bundle;", "bundle", "parseArguments", "(Landroid/os/Bundle;)V", "loadData", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "removePinItemFromCache", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/medialibrary/results/l;", "queryResults", "(Lcom/apple/android/medialibrary/results/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCleared", "", "isRefreshing", "updatePullToRefreshState", "(Z)V", "Lcom/apple/android/music/library/model/LibraryState;", "currentLibraryState", "setCurrentLibraryState", "(Lcom/apple/android/music/library/model/LibraryState;)V", "onDownloadedLibraryStateChanged", "createView", "onRefresh", "", "newLibItemPositions", "cacheNewItemPositions", "(Ljava/util/List;)V", "updatePinItemNewPositions", "editMode", "setEditMode", "isEditMode", "()Z", "", "title", "description", "setError", "(Ljava/lang/String;Ljava/lang/String;)V", "observeCloudServiceUpdates", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw6/c;", "cloudServiceEvent", "onCloudServiceUpdate", "(Lw6/c;)V", "", "id", "getString", "(I)Ljava/lang/String;", "swipeRefreshLibraryUpdateCallback", "LQj/j0;", "_pinItems", "LQj/j0;", "LQj/x0;", "pinItems", "LQj/x0;", "getPinItems", "()LQj/x0;", "_errorTitle", "errorTitle", "getErrorTitle", "_errorDescription", "errorDescription", "getErrorDescription", "_libraryPinsState", "libraryPinsState", "getLibraryPinsState", "_libraryRefreshingSate", "libraryRefreshingState", "getLibraryRefreshingState", "hasLoadedOnce", "Z", "isLoadInProgress", "fullReload", "svQueryResultVersionNumber", "I", "downloadsSvQueryResultVersionNumber", "priorShowDownloaded", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCommitingEditChanges", "Ljava/util/concurrent/atomic/AtomicBoolean;", "LNj/r0;", "mediaLibraryCreationJob", "LNj/r0;", "value", "playlistTrackCount", "getPlaylistTrackCount", "()I", "playlistSessionId", "LAh/a;", "compositeDisposable", "LAh/a;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "originalPinnedItemList", "Ljava/util/ArrayList;", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "isDownloadedMusicMode", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryPinsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.library.LibraryPinsViewModel.a Companion = null;
    private static final java.lang.String TAG = "LibraryPinsViewModel";
    private final Qj.j0<java.lang.String> _errorDescription;
    private final Qj.j0<java.lang.String> _errorTitle;
    private final Qj.j0<java.lang.Boolean> _libraryPinsState;
    private final Qj.j0<java.lang.Boolean> _libraryRefreshingSate;
    private final Qj.j0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> _pinItems;
    private final Ah.a compositeDisposable;
    private com.apple.android.music.library.model.LibraryState currentLibraryState;
    private int downloadsSvQueryResultVersionNumber;
    private final Qj.x0<java.lang.String> errorDescription;
    private final Qj.x0<java.lang.String> errorTitle;
    private boolean fullReload;
    private boolean hasLoadedOnce;
    private final java.util.concurrent.atomic.AtomicBoolean isCommitingEditChanges;
    private boolean isLoadInProgress;
    private final Qj.x0<java.lang.Boolean> libraryPinsState;
    private final Qj.x0<java.lang.Boolean> libraryRefreshingState;
    private Nj.InterfaceC1721r0 mediaLibraryCreationJob;
    private final java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> originalPinnedItemList;
    private final Qj.x0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> pinItems;
    private int playlistSessionId;
    private int playlistTrackCount;
    private boolean priorShowDownloaded;
    private int svQueryResultVersionNumber;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel$loadData$1", f = "LibraryPinsViewModel.kt", l = {153, 160}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.medialibrary.results.l f43710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f43711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryPinsViewModel f43712c;

        public b(com.apple.android.music.library.LibraryPinsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryPinsViewModel.b> r2) {
                r0 = this;
                r0.f43712c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library.LibraryPinsViewModel$b r1 = new com.apple.android.music.library.LibraryPinsViewModel$b
                com.apple.android.music.library.LibraryPinsViewModel r0 = r0.f43712c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.LibraryPinsViewModel$b r0 = (com.apple.android.music.library.LibraryPinsViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                java.lang.String r0 = "getString(...)"
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r7.f43711b
                com.apple.android.music.library.LibraryPinsViewModel r3 = r7.f43712c
                r4 = 0
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L23
                if (r2 == r6) goto L1f
                if (r2 != r5) goto L17
                com.apple.android.medialibrary.results.l r7 = r7.f43710a
                p020ai.r.b(r8)     // Catch: A6.b -> La3
                goto L58
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                p020ai.r.b(r8)     // Catch: A6.b -> La3
                goto L3c
            L23:
                p020ai.r.b(r8)
                com.apple.android.music.library.model.LibraryQueryHelper r8 = new com.apple.android.music.library.model.LibraryQueryHelper     // Catch: A6.b -> La3
                boolean r2 = com.apple.android.music.library.LibraryPinsViewModel.access$isDownloadedMusicMode(r3)     // Catch: A6.b -> La3
                r8.<init>(r2)     // Catch: A6.b -> La3
                zh.m r8 = r8.getLibraryPins()     // Catch: A6.b -> La3
                r7.f43711b = r6     // Catch: A6.b -> La3
                java.lang.Object r8 = com.apple.android.music.utils.P0.a(r8, r7)     // Catch: A6.b -> La3
                if (r8 != r1) goto L3c
                goto L56
            L3c:
                java.lang.String r2 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r8, r2)     // Catch: A6.b -> La3
                com.apple.android.medialibrary.results.l r8 = (com.apple.android.medialibrary.results.l) r8     // Catch: A6.b -> La3
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()     // Catch: A6.b -> La3
                r8.getItemCount()     // Catch: A6.b -> La3
                r8.toString()     // Catch: A6.b -> La3
                r7.f43710a = r8     // Catch: A6.b -> La3
                r7.f43711b = r5     // Catch: A6.b -> La3
                java.lang.Object r7 = r3.loadData(r8, r7)     // Catch: A6.b -> La3
                if (r7 != r1) goto L57
            L56:
                return r1
            L57:
                r7 = r8
            L58:
                int r8 = r7.getItemCount()     // Catch: A6.b -> La3
                if (r8 <= 0) goto L62
                com.apple.android.music.library.LibraryPinsViewModel.access$setHasLoadedOnce$p(r3, r6)     // Catch: A6.b -> La3
                goto L9f
            L62:
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()     // Catch: A6.b -> La3
                boolean r8 = com.apple.android.music.library.LibraryPinsViewModel.access$isDownloadedMusicMode(r3)     // Catch: A6.b -> La3
                if (r8 == 0) goto L7d
                r8 = 2132018326(0x7f140496, float:1.9674955E38)
                java.lang.String r8 = com.apple.android.music.library.LibraryPinsViewModel.access$getString(r3, r8)     // Catch: A6.b -> La3
                r0 = 2132018325(0x7f140495, float:1.9674953E38)
                java.lang.String r0 = com.apple.android.music.library.LibraryPinsViewModel.access$getString(r3, r0)     // Catch: A6.b -> La3
                r3.setError(r8, r0)     // Catch: A6.b -> La3
                goto L9c
            L7d:
                android.content.Context r8 = com.apple.android.music.library.LibraryPinsViewModel.access$getContext(r3)     // Catch: A6.b -> La3
                r1 = 2132018331(0x7f14049b, float:1.9674966E38)
                java.lang.String r8 = r8.getString(r1)     // Catch: A6.b -> La3
                kotlin.jvm.internal.l.f(r8, r0)     // Catch: A6.b -> La3
                android.content.Context r1 = com.apple.android.music.library.LibraryPinsViewModel.access$getContext(r3)     // Catch: A6.b -> La3
                r2 = 2132018329(0x7f140499, float:1.9674962E38)
                java.lang.String r1 = r1.getString(r2)     // Catch: A6.b -> La3
                kotlin.jvm.internal.l.f(r1, r0)     // Catch: A6.b -> La3
                r3.setError(r8, r1)     // Catch: A6.b -> La3
            L9c:
                com.apple.android.music.library.LibraryPinsViewModel.access$setLoadInProgress$p(r3, r4)     // Catch: A6.b -> La3
            L9f:
                r7.release()     // Catch: A6.b -> La3
                goto La9
            La3:
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()
                com.apple.android.music.library.LibraryPinsViewModel.access$setLoadInProgress$p(r3, r4)
            La9:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel", f = "LibraryPinsViewModel.kt", l = {216}, m = "loadData")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.library.LibraryPinsViewModel f43713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.ArrayList f43714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f43715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryPinsViewModel f43716d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f43717e;

        public c(com.apple.android.music.library.LibraryPinsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryPinsViewModel.c> r2) {
                r0 = this;
                r0.f43716d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f43715c = r2
                int r2 = r1.f43717e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f43717e = r2
                com.apple.android.music.library.LibraryPinsViewModel r2 = r1.f43716d
                r0 = 0
                java.lang.Object r1 = r2.loadData(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryPinsViewModel f43718a;

        public d(com.apple.android.music.library.LibraryPinsViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f43718a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                w6.c r1 = (p452w6.c) r1
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()
                com.apple.android.music.library.LibraryPinsViewModel r0 = r0.f43718a
                com.apple.android.music.library.LibraryPinsViewModel.access$onCloudServiceUpdate(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel$onStart$1", f = "LibraryPinsViewModel.kt", l = {98, 99}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryPinsViewModel f43720b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel$onStart$1$1", f = "LibraryPinsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f43721a;

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.library.LibraryPinsViewModel$e$a r1 = new com.apple.android.music.library.LibraryPinsViewModel$e$a
                    r0 = 2
                    r1.<init>(r0, r3)
                    r1.f43721a = r2
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.library.LibraryPinsViewModel$e$a r0 = (com.apple.android.music.library.LibraryPinsViewModel.e.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    java.lang.Object r1 = r1.f43721a
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    java.lang.Boolean r2 = java.lang.Boolean.TRUE
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    return r1
            }
        }

        public e(com.apple.android.music.library.LibraryPinsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryPinsViewModel.e> r2) {
                r0 = this;
                r0.f43720b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library.LibraryPinsViewModel$e r1 = new com.apple.android.music.library.LibraryPinsViewModel$e
                com.apple.android.music.library.LibraryPinsViewModel r0 = r0.f43720b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.LibraryPinsViewModel$e r0 = (com.apple.android.music.library.LibraryPinsViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43719a
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1c
                if (r1 == r2) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r6)
                goto L44
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L39
            L1c:
                p020ai.r.b(r6)
                Xh.c r6 = com.apple.android.medialibrary.library.a.f37767F
                java.lang.String r1 = "libraryCreationObservable(...)"
                kotlin.jvm.internal.l.f(r6, r1)
                Qj.b r6 = p515z9.j.a(r6)
                com.apple.android.music.library.LibraryPinsViewModel$e$a r1 = new com.apple.android.music.library.LibraryPinsViewModel$e$a
                r4 = 0
                r1.<init>(r3, r4)
                r5.f43719a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.w(r6, r1, r5)
                if (r6 != r0) goto L39
                goto L43
            L39:
                r5.f43719a = r3
                com.apple.android.music.library.LibraryPinsViewModel r6 = r5.f43720b
                java.lang.Object r5 = com.apple.android.music.library.LibraryPinsViewModel.access$observeCloudServiceUpdates(r6, r5)
                if (r5 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel$onStart$2", f = "LibraryPinsViewModel.kt", l = {104}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryPinsViewModel f43723b;

        public f(com.apple.android.music.library.LibraryPinsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryPinsViewModel.f> r2) {
                r0 = this;
                r0.f43723b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library.LibraryPinsViewModel$f r1 = new com.apple.android.music.library.LibraryPinsViewModel$f
                com.apple.android.music.library.LibraryPinsViewModel r0 = r0.f43723b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.LibraryPinsViewModel$f r0 = (com.apple.android.music.library.LibraryPinsViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f43722a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f43722a = r2
                com.apple.android.music.library.LibraryPinsViewModel r4 = r3.f43723b
                java.lang.Object r3 = com.apple.android.music.library.LibraryPinsViewModel.access$observeCloudServiceUpdates(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel$updatePinItemNewPositions$2", f = "LibraryPinsViewModel.kt", l = {343}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryPinsViewModel f43725b;

        public h(com.apple.android.music.library.LibraryPinsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryPinsViewModel.h> r2) {
                r0 = this;
                r0.f43725b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library.LibraryPinsViewModel$h r1 = new com.apple.android.music.library.LibraryPinsViewModel$h
                com.apple.android.music.library.LibraryPinsViewModel r0 = r0.f43725b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.LibraryPinsViewModel$h r0 = (com.apple.android.music.library.LibraryPinsViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f43724a
                com.apple.android.music.library.LibraryPinsViewModel r2 = r7.f43725b
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L1c
                if (r1 != r3) goto L14
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L11
                goto L8b
            L11:
                r7 = move-exception
                goto Lad
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1c:
                p020ai.r.b(r8)
                java.util.concurrent.atomic.AtomicBoolean r8 = com.apple.android.music.library.LibraryPinsViewModel.access$isCommitingEditChanges$p(r2)
                r8.set(r3)
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L11
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L11
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L11
                Qj.j0 r8 = com.apple.android.music.library.LibraryPinsViewModel.access$get_pinItems$p(r2)     // Catch: java.lang.Throwable -> L11
                java.lang.Object r8 = r8.getValue()     // Catch: java.lang.Throwable -> L11
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L11
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L11
                r1 = r4
            L3e:
                boolean r5 = r8.hasNext()     // Catch: java.lang.Throwable -> L11
                if (r5 == 0) goto L61
                java.lang.Object r5 = r8.next()     // Catch: java.lang.Throwable -> L11
                int r6 = r1 + 1
                if (r1 < 0) goto L5c
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5     // Catch: java.lang.Throwable -> L11
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L11
                r5.getTitle()     // Catch: java.lang.Throwable -> L11
                r5.getPersistentId()     // Catch: java.lang.Throwable -> L11
                r5.getId()     // Catch: java.lang.Throwable -> L11
                r1 = r6
                goto L3e
            L5c:
                p042bi.o.z()     // Catch: java.lang.Throwable -> L11
                r7 = 0
                throw r7     // Catch: java.lang.Throwable -> L11
            L61:
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L11
                java.util.ArrayList r8 = com.apple.android.music.library.LibraryPinsViewModel.access$getOriginalPinnedItemList$p(r2)     // Catch: java.lang.Throwable -> L11
                r8.size()     // Catch: java.lang.Throwable -> L11
                java.util.ArrayList r8 = com.apple.android.music.library.LibraryPinsViewModel.access$getOriginalPinnedItemList$p(r2)     // Catch: java.lang.Throwable -> L11
                java.util.Objects.toString(r8)     // Catch: java.lang.Throwable -> L11
                F9.q r8 = F9.q.f4134a     // Catch: java.lang.Throwable -> L11
                java.util.ArrayList r1 = com.apple.android.music.library.LibraryPinsViewModel.access$getOriginalPinnedItemList$p(r2)     // Catch: java.lang.Throwable -> L11
                Qj.j0 r5 = com.apple.android.music.library.LibraryPinsViewModel.access$get_pinItems$p(r2)     // Catch: java.lang.Throwable -> L11
                java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L11
                java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L11
                r7.f43724a = r3     // Catch: java.lang.Throwable -> L11
                java.lang.Object r7 = r8.b(r1, r5, r7)     // Catch: java.lang.Throwable -> L11
                if (r7 != r0) goto L8b
                return r0
            L8b:
                com.apple.android.music.library.LibraryPinsViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L11
                java.util.ArrayList r7 = com.apple.android.music.library.LibraryPinsViewModel.access$getOriginalPinnedItemList$p(r2)     // Catch: java.lang.Throwable -> L11
                r7.size()     // Catch: java.lang.Throwable -> L11
                java.util.ArrayList r7 = com.apple.android.music.library.LibraryPinsViewModel.access$getOriginalPinnedItemList$p(r2)     // Catch: java.lang.Throwable -> L11
                java.util.Objects.toString(r7)     // Catch: java.lang.Throwable -> L11
                java.util.ArrayList r7 = com.apple.android.music.library.LibraryPinsViewModel.access$getOriginalPinnedItemList$p(r2)     // Catch: java.lang.Throwable -> L11
                r7.clear()     // Catch: java.lang.Throwable -> L11
                java.util.concurrent.atomic.AtomicBoolean r7 = com.apple.android.music.library.LibraryPinsViewModel.access$isCommitingEditChanges$p(r2)
                r7.set(r4)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            Lad:
                java.util.concurrent.atomic.AtomicBoolean r8 = com.apple.android.music.library.LibraryPinsViewModel.access$isCommitingEditChanges$p(r2)
                r8.set(r4)
                throw r7
        }
    }

    static {
            com.apple.android.music.library.LibraryPinsViewModel$a r0 = new com.apple.android.music.library.LibraryPinsViewModel$a
            r0.<init>()
            com.apple.android.music.library.LibraryPinsViewModel.Companion = r0
            return
    }

    public LibraryPinsViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            bi.x r2 = p042bi.x.f36258a
            Qj.y0 r2 = Qj.z0.a(r2)
            r1._pinItems = r2
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r2)
            r1.pinItems = r2
            java.lang.String r2 = ""
            Qj.y0 r0 = Qj.z0.a(r2)
            r1._errorTitle = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r1.errorTitle = r0
            Qj.y0 r2 = Qj.z0.a(r2)
            r1._errorDescription = r2
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r2)
            r1.errorDescription = r2
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            Qj.y0 r0 = Qj.z0.a(r2)
            r1._libraryPinsState = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r1.libraryPinsState = r0
            Qj.y0 r2 = Qj.z0.a(r2)
            r1._libraryRefreshingSate = r2
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r2)
            r1.libraryRefreshingState = r2
            r2 = -1
            r1.downloadsSvQueryResultVersionNumber = r2
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r0 = 0
            r2.<init>(r0)
            r1.isCommitingEditChanges = r2
            Ah.a r2 = new Ah.a
            r2.<init>()
            r1.compositeDisposable = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.originalPinnedItemList = r2
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.NORMAL
            r1.currentLibraryState = r2
            return
    }

    public static final /* synthetic */ android.content.Context access$getContext(com.apple.android.music.library.LibraryPinsViewModel r0) {
            android.content.Context r0 = r0.getContext()
            return r0
    }

    public static final /* synthetic */ java.util.ArrayList access$getOriginalPinnedItemList$p(com.apple.android.music.library.LibraryPinsViewModel r0) {
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.originalPinnedItemList
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getString(com.apple.android.music.library.LibraryPinsViewModel r0, int r1) {
            java.lang.String r0 = r0.getString(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.library.LibraryPinsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_pinItems$p(com.apple.android.music.library.LibraryPinsViewModel r0) {
            Qj.j0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0._pinItems
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$isCommitingEditChanges$p(com.apple.android.music.library.LibraryPinsViewModel r0) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.isCommitingEditChanges
            return r0
    }

    public static final /* synthetic */ boolean access$isDownloadedMusicMode(com.apple.android.music.library.LibraryPinsViewModel r0) {
            boolean r0 = r0.isDownloadedMusicMode()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$observeCloudServiceUpdates(com.apple.android.music.library.LibraryPinsViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.observeCloudServiceUpdates(r1)
            return r0
    }

    public static final /* synthetic */ void access$onCloudServiceUpdate(com.apple.android.music.library.LibraryPinsViewModel r0, p452w6.c r1) {
            r0.onCloudServiceUpdate(r1)
            return
    }

    public static final /* synthetic */ void access$setHasLoadedOnce$p(com.apple.android.music.library.LibraryPinsViewModel r0, boolean r1) {
            r0.hasLoadedOnce = r1
            return
    }

    public static final /* synthetic */ void access$setLoadInProgress$p(com.apple.android.music.library.LibraryPinsViewModel r0, boolean r1) {
            r0.isLoadInProgress = r1
            return
    }

    private final android.content.Context getContext() {
            r0 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            return r0
    }

    private final java.lang.String getString(int r1) {
            r0 = this;
            android.content.Context r0 = r0.getContext()
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    private final boolean isDownloadedMusicMode() {
            r1 = this;
            com.apple.android.music.library.model.LibraryState r1 = r1.currentLibraryState
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    private final java.lang.Object observeCloudServiceUpdates(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L9
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L9:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            java.lang.String r1 = "cloudServiceObservable(...)"
            Xh.b r0 = r0.f37788r
            kotlin.jvm.internal.l.f(r0, r1)
            Qj.b r0 = p515z9.j.a(r0)
            com.apple.android.music.library.LibraryPinsViewModel$d r1 = new com.apple.android.music.library.LibraryPinsViewModel$d
            r1.<init>(r2)
            java.lang.Object r2 = r0.collect(r1, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L24
            return r2
        L24:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private final void onCloudServiceUpdate(p452w6.c r2) {
            r1 = this;
            if (r2 == 0) goto L5
            w6.c$a r0 = r2.f80338a
            goto L6
        L5:
            r0 = 0
        L6:
            java.util.Objects.toString(r0)
            if (r2 != 0) goto Lc
            goto L17
        Lc:
            w6.c$a r2 = r2.f80338a
            w6.c$a r0 = w6.c.a.REVISION_NUMBER_UPDATE
            if (r2 == r0) goto L18
            w6.c$a r0 = w6.c.a.ENTITY_CHANGE_EVENT
            if (r2 != r0) goto L17
            goto L18
        L17:
            return
        L18:
            r1.loadData()
            return
    }

    private final void swipeRefreshLibraryUpdateCallback() {
            r5 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 0
            if (r0 != 0) goto Lb
            r5.updatePullToRefreshState(r1)
            return
        Lb:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            long r2 = r0.q0()
            int r2 = (int) r2
            int r3 = r5.svQueryResultVersionNumber
            if (r3 == 0) goto L33
            if (r3 == r2) goto L19
            goto L33
        L19:
            boolean r2 = r5.isDownloadedMusicMode()
            if (r2 == 0) goto L2f
            int r2 = r5.downloadsSvQueryResultVersionNumber
            r3 = -1
            if (r2 == r3) goto L2f
            long r3 = r0.a0()
            int r0 = (int) r3
            if (r2 == r0) goto L2f
            r5.loadData()
            return
        L2f:
            r5.updatePullToRefreshState(r1)
            return
        L33:
            r5.loadData()
            return
    }

    public final void cacheNewItemPositions(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2) {
            r1 = this;
            java.lang.String r0 = "newLibItemPositions"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.size()
            Qj.j0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r1._pinItems
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = p042bi.v.M0(r2)
            r1.setValue(r2)
            return
    }

    public final void createView() {
            r5 = this;
            boolean r0 = r5.isDownloadedMusicMode()
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            boolean r2 = r5.isDownloadedMusicMode()
            boolean r3 = r5.priorShowDownloaded
            if (r2 == r3) goto L14
            r5.loadData()
            goto L42
        L14:
            boolean r2 = r5.hasLoadedOnce
            if (r2 != 0) goto L1c
            r5.loadData()
            goto L42
        L1c:
            if (r1 == 0) goto L42
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            long r2 = r1.q0()
            int r2 = (int) r2
            int r3 = r5.svQueryResultVersionNumber
            if (r3 == r2) goto L2d
            r5.loadData()
            goto L42
        L2d:
            boolean r2 = r5.isDownloadedMusicMode()
            if (r2 == 0) goto L42
            int r2 = r5.downloadsSvQueryResultVersionNumber
            r3 = -1
            if (r2 == r3) goto L42
            long r3 = r1.a0()
            int r1 = (int) r3
            if (r2 == r1) goto L42
            r5.loadData()
        L42:
            r5.priorShowDownloaded = r0
            return
    }

    public final com.apple.android.music.library.model.LibraryState getCurrentLibraryState() {
            r0 = this;
            com.apple.android.music.library.model.LibraryState r0 = r0.currentLibraryState
            return r0
    }

    public final Qj.x0<java.lang.String> getErrorDescription() {
            r0 = this;
            Qj.x0<java.lang.String> r0 = r0.errorDescription
            return r0
    }

    public final Qj.x0<java.lang.String> getErrorTitle() {
            r0 = this;
            Qj.x0<java.lang.String> r0 = r0.errorTitle
            return r0
    }

    public final Qj.x0<java.lang.Boolean> getLibraryPinsState() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.libraryPinsState
            return r0
    }

    public final Qj.x0<java.lang.Boolean> getLibraryRefreshingState() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.libraryRefreshingState
            return r0
    }

    public final Qj.x0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getPinItems() {
            r0 = this;
            Qj.x0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.pinItems
            return r0
    }

    public final int getPlaylistTrackCount() {
            r0 = this;
            int r0 = r0.playlistTrackCount
            return r0
    }

    public final boolean isEditMode() {
            r0 = this;
            Qj.j0<java.lang.Boolean> r0 = r0._libraryPinsState
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final java.lang.Object loadData(com.apple.android.medialibrary.results.l r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            r9 = this;
            boolean r0 = r11 instanceof com.apple.android.music.library.LibraryPinsViewModel.c
            if (r0 == 0) goto L13
            r0 = r11
            com.apple.android.music.library.LibraryPinsViewModel$c r0 = (com.apple.android.music.library.LibraryPinsViewModel.c) r0
            int r1 = r0.f43717e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f43717e = r1
            goto L18
        L13:
            com.apple.android.music.library.LibraryPinsViewModel$c r0 = new com.apple.android.music.library.LibraryPinsViewModel$c
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f43715c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f43717e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.util.ArrayList r9 = r0.f43714b
            com.apple.android.music.library.LibraryPinsViewModel r10 = r0.f43713a
            p020ai.r.b(r11)
            r11 = r9
            r9 = r10
            goto L8c
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            p020ai.r.b(r11)
            int r11 = r10.l()
            r9.svQueryResultVersionNumber = r11
            int r11 = r10.k()
            r9.downloadsSvQueryResultVersionNumber = r11
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            int r2 = r10.getItemCount()
            if (r2 <= 0) goto L7d
            int r2 = r10.getItemCount()
            int r2 = r2 - r3
            if (r2 < 0) goto L7d
            r5 = r4
        L58:
            com.apple.android.music.model.CollectionItemView r6 = r10.getItemAtIndex(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = C9.C1012e.i(r6)
            r6.getTitle()
            r6.getId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            if (r7 == 0) goto L75
            int r7 = r7.getPinAction()
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r7)
        L75:
            r11.add(r6)
            if (r5 == r2) goto L7d
            int r5 = r5 + 1
            goto L58
        L7d:
            com.apple.android.music.library2.LibraryViewModel$a r10 = com.apple.android.music.library2.LibraryViewModel.Companion
            r0.f43713a = r9
            r0.f43714b = r11
            r0.f43717e = r3
            java.lang.Object r10 = r10.a(r11, r0)
            if (r10 != r1) goto L8c
            return r1
        L8c:
            Qj.j0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r10 = r9._pinItems
            r10.setValue(r11)
            r9.fullReload = r4
            r9.isLoadInProgress = r4
            r9.updatePullToRefreshState(r4)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    public final void loadData() {
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.isCommitingEditChanges
            r0.get()
            r3.isEditMode()
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.library.LibraryPinsViewModel$b r1 = new com.apple.android.music.library.LibraryPinsViewModel$b
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            super.onCleared()
            Nj.r0 r0 = r2.mediaLibraryCreationJob
            r1 = 0
            if (r0 == 0) goto Lb
            r0.a(r1)
        Lb:
            r2.mediaLibraryCreationJob = r1
            Ah.a r2 = r2.compositeDisposable
            r2.d()
            return
    }

    public final void onDownloadedLibraryStateChanged() {
            r1 = this;
            r0 = 1
            r1.fullReload = r0
            return
    }

    public final void onRefresh() {
            r0 = this;
            r0.swipeRefreshLibraryUpdateCallback()
            return
    }

    public final void onStart() {
            r4 = this;
            Nj.r0 r0 = r4.mediaLibraryCreationJob
            r1 = 0
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L13
            Nj.r0 r0 = r4.mediaLibraryCreationJob
            if (r0 == 0) goto L13
            r0.a(r1)
        L13:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r2 = 3
            if (r0 != 0) goto L2a
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.library.LibraryPinsViewModel$e r3 = new com.apple.android.music.library.LibraryPinsViewModel$e
            r3.<init>(r4, r1)
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r3, r2)
            r4.mediaLibraryCreationJob = r0
            return
        L2a:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.library.LibraryPinsViewModel$f r3 = new com.apple.android.music.library.LibraryPinsViewModel$f
            r3.<init>(r4, r1)
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r3, r2)
            r4.mediaLibraryCreationJob = r0
            return
    }

    public final void parseArguments(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "intent_key_playlist_edit_ongoing"
            r1 = -1
            int r0 = r3.getInt(r0, r1)
            r2.playlistSessionId = r0
            java.lang.String r0 = "intent_key_playlist_track_count"
            r1 = 0
            int r3 = r3.getInt(r0, r1)
            r2.playlistTrackCount = r3
            return
    }

    public final void removePinItemFromCache(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            Qj.j0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r1._pinItems
            java.lang.Object r0 = r1.getValue()
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.ArrayList r0 = p042bi.v.O0(r0)
            r0.remove(r2)
            r1.setValue(r0)
            return
    }

    public final void setCurrentLibraryState(com.apple.android.music.library.model.LibraryState r1) {
            r0 = this;
            r0.currentLibraryState = r1
            return
    }

    public final void setEditMode(boolean r3) {
            r2 = this;
            Qj.j0<java.lang.Boolean> r0 = r2._libraryPinsState
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            r0.setValue(r1)
            if (r3 == 0) goto L1d
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r2.originalPinnedItemList
            r3.clear()
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r2.originalPinnedItemList
            Qj.j0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r2._pinItems
            java.lang.Object r2 = r2.getValue()
            java.util.Collection r2 = (java.util.Collection) r2
            r3.addAll(r2)
        L1d:
            return
    }

    public final void setError(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "description"
            kotlin.jvm.internal.l.g(r3, r0)
            Qj.j0<java.lang.String> r0 = r1._errorTitle
            r0.setValue(r2)
            Qj.j0<java.lang.String> r1 = r1._errorDescription
            r1.setValue(r3)
            return
    }

    public final void updatePinItemNewPositions() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto Lf
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto Lf
            return
        Lf:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.library.LibraryPinsViewModel$g r2 = new com.apple.android.music.library.LibraryPinsViewModel$g
            r2.<init>(r1)
            com.apple.android.music.library.LibraryPinsViewModel$h r1 = new com.apple.android.music.library.LibraryPinsViewModel$h
            r3 = 0
            r1.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r2, r3, r1, r4)
            return
    }

    public final void updatePullToRefreshState(boolean r1) {
            r0 = this;
            Qj.j0<java.lang.Boolean> r0 = r0._libraryRefreshingSate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }
}
