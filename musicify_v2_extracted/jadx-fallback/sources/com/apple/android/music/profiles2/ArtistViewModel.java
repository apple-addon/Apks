package com.apple.android.music.profiles2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 ~2\u00020\u0001:\u0003\u007f\u0080\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0014¢\u0006\u0004\b&\u0010\u0018J\u0017\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010)J$\u0010,\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+2\u0006\u0010*\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0019H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u0010.\u001a\u00020\u00192\b\u00100\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b.\u00101J\u0018\u00103\u001a\u0002022\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b3\u0010-J\"\u00103\u001a\u0002022\u0006\u0010\u0014\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b?\u0010;J\u000f\u0010@\u001a\u00020\u000eH\u0002¢\u0006\u0004\b@\u0010\u0018J\u0019\u0010B\u001a\u00020\u000e2\b\u0010A\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\bD\u0010EJ$\u0010J\u001a\u0004\u0018\u00010I2\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\tH\u0082@¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u0002022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020\u000e2\b\u0010N\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\bO\u0010\u001cJ\u0017\u0010Q\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u0019H\u0002¢\u0006\u0004\bQ\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010RR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020 0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR \u0010X\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010WR \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010c\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010bR\u0016\u0010d\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020\t0i8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bj\u0010lR\u0018\u0010m\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001c\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010hR\u001f\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190i8\u0006¢\u0006\f\n\u0004\bp\u0010k\u001a\u0004\bq\u0010lR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010hR\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020\t0i8\u0006¢\u0006\f\n\u0004\bs\u0010k\u001a\u0004\bs\u0010lR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010hR\u001d\u0010u\u001a\b\u0012\u0004\u0012\u00020\t0i8\u0006¢\u0006\f\n\u0004\bu\u0010k\u001a\u0004\bu\u0010lR\u0018\u0010v\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010x\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010RR\u0018\u0010y\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010{\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010}\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010|¨\u0006\u0081\u0001"}, d2 = {"Lcom/apple/android/music/profiles2/ArtistViewModel;", "Lcom/apple/android/music/profiles2/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "", "isTabletDevice", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Z)V", "hidden", "", "setHostHidden", "(Z)V", "expanded", "setPlayerExpanded", "Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;", "requestProfileType", "getPageResponse", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V", "reloadFromCloudServiceEvent", "()V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "getArtistInFavorites", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/profiles2/c;", "toggleArtistFavorite", "()Lcom/apple/android/music/profiles2/c;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "onCleared", "id", "isOnPage", "(Ljava/lang/String;)Z", "profileRequestType", "", "getQueryParams", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQueryEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "artistId", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "getQueryCmd", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/D;", "getErrorHandler", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)LNj/D;", "Lcom/apple/android/music/profiles2/ArtistViewModel$d;", "urgency", "schedulePageRefresh", "(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V", "", "refreshDelayMs", "(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)J", "deferRefresh", "runDeferredRefresh", "forArtistId", "fetchDefaultPlayableContent", "(Ljava/lang/String;)V", "getArtistID", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LM6/d;", "itemInfo", "withQueryResults", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCmdForArtistDetailPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "libraryArtistEntity", "mergeFavoriteAttributes", "entity", "seedFavoriteStateFrom", "Z", "", "addedSongsLimitedViews", "Ljava/util/List;", "artistParams", "Ljava/util/Map;", "addedSongsArtistParams", "defaultPlayableContentParams", "LNj/r0;", "artistPageRequestJob", "LNj/r0;", "isArtistFavoriteJob", "setFavoriteJob", "defaultPlayableContentJob", "pageRefreshJob", "deferredRefresh", "Lcom/apple/android/music/profiles2/ArtistViewModel$d;", "scheduledRefreshUrgency", "pageQueryAt", "J", "LQj/j0;", "_isArtistFavorite", "LQj/j0;", "LQj/x0;", "isArtistFavoriteFlow", "LQj/x0;", "()LQj/x0;", "pendingFavoriteWrite", "Ljava/lang/Boolean;", "_defaultPlayableContent", "defaultPlayableContentFlow", "getDefaultPlayableContentFlow", "_isHostHidden", "isHostHiddenFlow", "_isPlayerExpanded", "isPlayerExpandedFlow", "lastSeenArtistId", "Ljava/lang/String;", "defaultPlayableContentFetched", "pageEntity", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "artistDefaultPlayableErrorHandler", "LNj/D;", "pageRefreshErrorHandler", "Companion", "c", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistViewModel extends com.apple.android.music.profiles2.GenericProfileViewModel {
    public static final int $stable = 8;
    private static final int ARTISTS_TOP_SONGS_VIEW_LIMIT = 24;
    public static final com.apple.android.music.profiles2.ArtistViewModel.c Companion = null;
    private static final int PHONE_ADAPTIVE_HORIZONTAL_SQUARE_LOCKUP_MEDIUM_LIMIT = 5;
    private static final int PHONE_CALENDAR_EVENT_LOCKUP_LIMIT = 5;
    private static final int PHONE_FEATURED_TRACK_LOCKUP_LIMIT = 24;
    private static final int PHONE_HORIZONTAL_LOCKUP_LIMIT = 5;
    private static final int PHONE_SQUARE_LOCKUP_LIMIT = 13;
    private static final long REFRESH_DEBOUNCE_MS = 300;
    private static final long ROUTINE_REFRESH_MIN_INTERVAL_MS = 5000;
    private static final int TABLET_ADAPTIVE_HORIZONTAL_SQUARE_LOCKUP_MEDIUM_LIMIT = 8;
    private static final int TABLET_CALENDAR_EVENT_LOCKUP_LIMIT = 8;
    private static final int TABLET_FEATURED_TRACK_LOCKUP_LIMIT = 24;
    private static final int TABLET_HORIZONTAL_LOCKUP_LIMIT = 9;
    private static final int TABLET_SQUARE_LOCKUP_LIMIT = 13;
    private static final java.lang.String TAG = "ArtistViewModel";
    private static final java.lang.String limitsForPhoneLayout = null;
    private static final java.lang.String limitsForTabletLayout = null;
    private final Qj.j0<com.apple.android.music.mediaapi.models.MediaEntity> _defaultPlayableContent;
    private final Qj.j0<java.lang.Boolean> _isArtistFavorite;
    private final Qj.j0<java.lang.Boolean> _isHostHidden;
    private final Qj.j0<java.lang.Boolean> _isPlayerExpanded;
    private final java.util.Map<java.lang.String, java.lang.String> addedSongsArtistParams;
    private final java.util.List<java.lang.String> addedSongsLimitedViews;
    private final Nj.D artistDefaultPlayableErrorHandler;
    private Nj.InterfaceC1721r0 artistPageRequestJob;
    private final java.util.Map<java.lang.String, java.lang.String> artistParams;
    private boolean defaultPlayableContentFetched;
    private final Qj.x0<com.apple.android.music.mediaapi.models.MediaEntity> defaultPlayableContentFlow;
    private Nj.InterfaceC1721r0 defaultPlayableContentJob;
    private final java.util.Map<java.lang.String, java.lang.String> defaultPlayableContentParams;
    private com.apple.android.music.profiles2.ArtistViewModel.d deferredRefresh;
    private final Qj.x0<java.lang.Boolean> isArtistFavoriteFlow;
    private Nj.InterfaceC1721r0 isArtistFavoriteJob;
    private final Qj.x0<java.lang.Boolean> isHostHiddenFlow;
    private final Qj.x0<java.lang.Boolean> isPlayerExpandedFlow;
    private final boolean isTabletDevice;
    private java.lang.String lastSeenArtistId;
    private com.apple.android.music.mediaapi.models.MediaEntity pageEntity;
    private long pageQueryAt;
    private final Nj.D pageRefreshErrorHandler;
    private Nj.InterfaceC1721r0 pageRefreshJob;
    private java.lang.Boolean pendingFavoriteWrite;
    private com.apple.android.music.profiles2.ArtistViewModel.d scheduledRefreshUrgency;
    private Nj.InterfaceC1721r0 setFavoriteJob;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$1", f = "ArtistViewModel.kt", l = {272}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47889b;

        /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0557a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47890a;

            public C0557a(com.apple.android.music.profiles2.ArtistViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f47890a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
                    r2 = this;
                    com.apple.android.music.profiles2.d r3 = (com.apple.android.music.profiles2.d) r3
                    com.apple.android.music.profiles2.ArtistViewModel r2 = r2.f47890a
                    boolean r4 = r3 instanceof com.apple.android.music.profiles2.d.C0559d     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    if (r4 == 0) goto L48
                    r4 = r3
                    com.apple.android.music.profiles2.d$d r4 = (com.apple.android.music.profiles2.d.C0559d) r4     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.f47958e     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    com.apple.android.music.profiles2.ArtistViewModel.access$setPageEntity$p(r2, r4)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    r4 = r3
                    com.apple.android.music.profiles2.d$d r4 = (com.apple.android.music.profiles2.d.C0559d) r4     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.f47958e     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    com.apple.android.music.profiles2.ArtistViewModel.access$seedFavoriteStateFrom(r2, r4)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    com.apple.android.music.profiles2.d$d r3 = (com.apple.android.music.profiles2.d.C0559d) r3     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f47958e     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    java.lang.String r3 = r3.getId()     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    java.lang.String r4 = com.apple.android.music.profiles2.ArtistViewModel.access$getLastSeenArtistId$p(r2)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    boolean r4 = kotlin.jvm.internal.l.c(r3, r4)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    if (r4 != 0) goto L39
                    com.apple.android.music.profiles2.ArtistViewModel.access$setLastSeenArtistId$p(r2, r3)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    Qj.j0 r0 = com.apple.android.music.profiles2.ArtistViewModel.access$get_defaultPlayableContent$p(r2)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    r1 = 0
                    r0.setValue(r1)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    r0 = 0
                    com.apple.android.music.profiles2.ArtistViewModel.access$setDefaultPlayableContentFetched$p(r2, r0)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                L39:
                    if (r4 == 0) goto L41
                    boolean r4 = com.apple.android.music.profiles2.ArtistViewModel.access$getDefaultPlayableContentFetched$p(r2)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    if (r4 != 0) goto L48
                L41:
                    com.apple.android.music.profiles2.ArtistViewModel.access$fetchDefaultPlayableContent(r2, r3)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4b
                    goto L48
                L45:
                    com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()
                L48:
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
                L4b:
                    r2 = move-exception
                    throw r2
            }
        }

        public a(com.apple.android.music.profiles2.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.a> r2) {
                r0 = this;
                r0.f47889b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.profiles2.ArtistViewModel$a r1 = new com.apple.android.music.profiles2.ArtistViewModel$a
                com.apple.android.music.profiles2.ArtistViewModel r0 = r0.f47889b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles2.ArtistViewModel$a r0 = (com.apple.android.music.profiles2.ArtistViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f47888a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L2c
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.profiles2.ArtistViewModel r5 = r4.f47889b
                Qj.x0 r1 = r5.getUiStateFlow()
                com.apple.android.music.profiles2.ArtistViewModel$a$a r3 = new com.apple.android.music.profiles2.ArtistViewModel$a$a
                r3.<init>(r5)
                r4.f47888a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L2c
                return r0
            L2c:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$2", f = "ArtistViewModel.kt", l = {312}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47892b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47893a;

            public a(com.apple.android.music.profiles2.ArtistViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f47893a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    P9.c r2 = (P9.c) r2
                    com.apple.android.music.common.v0 r2 = r2.f15329a     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    java.lang.String r3 = r2.f41790a     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    com.apple.android.music.profiles2.ArtistViewModel r1 = r1.f47893a
                    if (r3 == 0) goto L3a
                    java.lang.String r0 = r1.getId()     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    boolean r0 = r3.equals(r0)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    if (r0 == 0) goto L3a
                    int r2 = r2.f41791b     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    r0 = 2
                    if (r2 != r0) goto L1e
                    r2 = 1
                    goto L1f
                L1e:
                    r2 = 0
                L1f:
                    java.lang.Boolean r0 = com.apple.android.music.profiles2.ArtistViewModel.access$getPendingFavoriteWrite$p(r1)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    if (r0 == 0) goto L3a
                    java.lang.Boolean r0 = com.apple.android.music.profiles2.ArtistViewModel.access$getPendingFavoriteWrite$p(r1)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    boolean r2 = kotlin.jvm.internal.l.c(r0, r2)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    if (r2 != 0) goto L3a
                    com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    r2 = 0
                    com.apple.android.music.profiles2.ArtistViewModel.access$setPendingFavoriteWrite$p(r1, r2)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                L3a:
                    if (r3 == 0) goto L49
                    boolean r2 = com.apple.android.music.profiles2.ArtistViewModel.access$isOnPage(r1, r3)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    if (r2 != 0) goto L43
                    goto L49
                L43:
                    com.apple.android.music.profiles2.ArtistViewModel$d r2 = com.apple.android.music.profiles2.ArtistViewModel.d.URGENT     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    com.apple.android.music.profiles2.ArtistViewModel.access$schedulePageRefresh(r1, r2)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    goto L54
                L49:
                    com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
                    return r1
                L4f:
                    r1 = move-exception
                    goto L57
                L51:
                    com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()
                L54:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                L57:
                    throw r1
            }
        }

        public b(com.apple.android.music.profiles2.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.b> r2) {
                r0 = this;
                r0.f47892b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.profiles2.ArtistViewModel$b r1 = new com.apple.android.music.profiles2.ArtistViewModel$b
                com.apple.android.music.profiles2.ArtistViewModel r0 = r0.f47892b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles2.ArtistViewModel$b r0 = (com.apple.android.music.profiles2.ArtistViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f47891a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L31
            L15:
                p020ai.r.b(r5)
                P9.f r5 = P9.f.f15333a
                r5.getClass()
                Qj.k0 r5 = P9.f.l
                com.apple.android.music.profiles2.ArtistViewModel$b$a r1 = new com.apple.android.music.profiles2.ArtistViewModel$b$a
                com.apple.android.music.profiles2.ArtistViewModel r3 = r4.f47892b
                r1.<init>(r3)
                r4.f47891a = r2
                Qj.i0 r5 = r5.f16132a
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L31
                return r0
            L31:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<com.apple.android.music.profiles2.ArtistViewModel.d> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel.d[] $VALUES = null;
        public static final com.apple.android.music.profiles2.ArtistViewModel.d ROUTINE = null;
        public static final com.apple.android.music.profiles2.ArtistViewModel.d URGENT = null;

        static {
                com.apple.android.music.profiles2.ArtistViewModel$d r0 = new com.apple.android.music.profiles2.ArtistViewModel$d
                java.lang.String r1 = "URGENT"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.profiles2.ArtistViewModel.d.URGENT = r0
                com.apple.android.music.profiles2.ArtistViewModel$d r1 = new com.apple.android.music.profiles2.ArtistViewModel$d
                java.lang.String r2 = "ROUTINE"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.profiles2.ArtistViewModel.d.ROUTINE = r1
                com.apple.android.music.profiles2.ArtistViewModel$d[] r0 = new com.apple.android.music.profiles2.ArtistViewModel.d[]{r0, r1}
                com.apple.android.music.profiles2.ArtistViewModel.d.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.profiles2.ArtistViewModel.d.$ENTRIES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.profiles2.ArtistViewModel.d valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.profiles2.ArtistViewModel$d> r0 = com.apple.android.music.profiles2.ArtistViewModel.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.profiles2.ArtistViewModel$d r1 = (com.apple.android.music.profiles2.ArtistViewModel.d) r1
                return r1
        }

        public static com.apple.android.music.profiles2.ArtistViewModel.d[] values() {
                com.apple.android.music.profiles2.ArtistViewModel$d[] r0 = com.apple.android.music.profiles2.ArtistViewModel.d.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.profiles2.ArtistViewModel$d[] r0 = (com.apple.android.music.profiles2.ArtistViewModel.d[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47894a = null;

        static {
                com.apple.android.music.profiles2.GenericProfileViewModel$a[] r0 = com.apple.android.music.profiles2.GenericProfileViewModel.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.profiles2.GenericProfileViewModel$a r1 = com.apple.android.music.profiles2.GenericProfileViewModel.a.GENERIC_PROFILE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.profiles2.GenericProfileViewModel$a r1 = com.apple.android.music.profiles2.GenericProfileViewModel.a.PLAYABLE_DEFAULT_CONTENT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.profiles2.GenericProfileViewModel$a r1 = com.apple.android.music.profiles2.GenericProfileViewModel.a.SIMPLIFIED_RESPONSE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.profiles2.ArtistViewModel.e.f47894a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$fetchDefaultPlayableContent$1", f = "ArtistViewModel.kt", l = {608, 609}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f47897c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f47898a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47899b;

            public a(com.apple.android.music.profiles2.ArtistViewModel r1, java.lang.String r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f47898a = r2
                    r0.f47899b = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                    if (r5 == 0) goto L25
                    boolean r0 = r5.isCommandCompleted()
                    r1 = 1
                    if (r0 != r1) goto L25
                    Xj.c r0 = Nj.Y.f13596a
                    Oj.e r0 = Uj.q.f22955a
                    com.apple.android.music.profiles2.b r1 = new com.apple.android.music.profiles2.b
                    r2 = 0
                    java.lang.String r3 = r4.f47898a
                    com.apple.android.music.profiles2.ArtistViewModel r4 = r4.f47899b
                    r1.<init>(r3, r4, r5, r2)
                    java.lang.Object r4 = Nj.C1699g.f(r0, r1, r6)
                    fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
                    if (r4 != r5) goto L22
                    return r4
                L22:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
                L25:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public f(com.apple.android.music.profiles2.ArtistViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.f> r3) {
                r0 = this;
                r0.f47896b = r1
                r0.f47897c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.profiles2.ArtistViewModel$f r2 = new com.apple.android.music.profiles2.ArtistViewModel$f
                com.apple.android.music.profiles2.ArtistViewModel r0 = r1.f47896b
                java.lang.String r1 = r1.f47897c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles2.ArtistViewModel$f r0 = (com.apple.android.music.profiles2.ArtistViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f47895a
                java.lang.String r2 = r6.f47897c
                com.apple.android.music.profiles2.ArtistViewModel r3 = r6.f47896b
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L20
                if (r1 == r5) goto L1c
                if (r1 != r4) goto L14
                p020ai.r.b(r7)
                goto L4c
            L14:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1c:
                p020ai.r.b(r7)
                goto L2e
            L20:
                p020ai.r.b(r7)
                com.apple.android.music.profiles2.GenericProfileViewModel$a r7 = com.apple.android.music.profiles2.GenericProfileViewModel.a.PLAYABLE_DEFAULT_CONTENT
                r6.f47895a = r5
                java.lang.Object r7 = com.apple.android.music.profiles2.ArtistViewModel.access$getQueryCmd(r3, r7, r2, r6)
                if (r7 != r0) goto L2e
                goto L4b
            L2e:
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r7 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder) r7
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r7 = r7.build()
                Qj.g r7 = r1.queryEntityWithFlow(r7)
                com.apple.android.music.profiles2.ArtistViewModel$f$a r1 = new com.apple.android.music.profiles2.ArtistViewModel$f$a
                r1.<init>(r3, r2)
                r6.f47895a = r4
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L4c
            L4b:
                return r0
            L4c:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel", f = "ArtistViewModel.kt", l = {642}, m = "getArtistID")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f47902c;

        public g(com.apple.android.music.profiles2.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.g> r2) {
                r0 = this;
                r0.f47901b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f47900a = r2
                int r2 = r1.f47902c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f47902c = r2
                com.apple.android.music.profiles2.ArtistViewModel r2 = r1.f47901b
                java.lang.Object r1 = com.apple.android.music.profiles2.ArtistViewModel.access$getArtistID(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$getArtistInFavorites$1", f = "ArtistViewModel.kt", l = {668}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47905c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47906a;

            public a(com.apple.android.music.profiles2.ArtistViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f47906a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                    if (r1 == 0) goto L11
                    com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getData()
                    if (r1 == 0) goto L11
                    java.lang.Object r1 = p042bi.n.S(r1)
                    com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                    goto L12
                L11:
                    r1 = 0
                L12:
                    com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()
                    if (r1 == 0) goto L1a
                    r1.getTitle()
                L1a:
                    if (r1 == 0) goto L1f
                    r1.isFavorite()
                L1f:
                    com.apple.android.music.profiles2.ArtistViewModel r0 = r0.f47906a
                    com.apple.android.music.profiles2.ArtistViewModel.access$mergeFavoriteAttributes(r0, r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public h(com.apple.android.music.profiles2.ArtistViewModel r1, com.apple.android.music.mediaapi.models.MediaEntity r2, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.h> r3) {
                r0 = this;
                r0.f47904b = r1
                r0.f47905c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.profiles2.ArtistViewModel$h r2 = new com.apple.android.music.profiles2.ArtistViewModel$h
                com.apple.android.music.profiles2.ArtistViewModel r0 = r1.f47904b
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f47905c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles2.ArtistViewModel$h r0 = (com.apple.android.music.profiles2.ArtistViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f47903a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3c
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f47905c
                com.apple.android.music.profiles2.ArtistViewModel r1 = r4.f47904b
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = com.apple.android.music.profiles2.ArtistViewModel.access$queryCmdForArtistDetailPage(r1, r5)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r3 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r3 = r3.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r5 = r5.build()
                Qj.g r5 = r3.queryEntityWithFlow(r5)
                com.apple.android.music.profiles2.ArtistViewModel$h$a r3 = new com.apple.android.music.profiles2.ArtistViewModel$h$a
                r3.<init>(r1)
                r4.f47903a = r2
                java.lang.Object r4 = r5.collect(r3, r4)
                if (r4 != r0) goto L3c
                return r0
            L3c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$getPageResponse$1", f = "ArtistViewModel.kt", l = {451, 467, 469}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.repository.MediaApiRepository f47907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47909c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.GenericProfileViewModel.a f47910d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47911a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles2.GenericProfileViewModel.a f47912b;

            public a(com.apple.android.music.profiles2.ArtistViewModel r1, com.apple.android.music.profiles2.GenericProfileViewModel.a r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f47911a = r1
                    r0.f47912b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
                    if (r2 == 0) goto L12
                    boolean r3 = r2.isCommandCompleted()
                    r0 = 1
                    if (r3 != r0) goto L12
                    com.apple.android.music.profiles2.ArtistViewModel r3 = r1.f47911a
                    com.apple.android.music.profiles2.GenericProfileViewModel$a r1 = r1.f47912b
                    r3.handleProfileRequestResponse(r2, r1)
                L12:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public i(com.apple.android.music.profiles2.ArtistViewModel r1, com.apple.android.music.profiles2.GenericProfileViewModel.a r2, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.i> r3) {
                r0 = this;
                r0.f47909c = r1
                r0.f47910d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.profiles2.ArtistViewModel$i r2 = new com.apple.android.music.profiles2.ArtistViewModel$i
                com.apple.android.music.profiles2.ArtistViewModel r0 = r1.f47909c
                com.apple.android.music.profiles2.GenericProfileViewModel$a r1 = r1.f47910d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles2.ArtistViewModel$i r0 = (com.apple.android.music.profiles2.ArtistViewModel.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f47908b
                com.apple.android.music.profiles2.GenericProfileViewModel$a r2 = r8.f47910d
                com.apple.android.music.profiles2.ArtistViewModel r3 = r8.f47909c
                r4 = 0
                r5 = 3
                r6 = 2
                r7 = 1
                if (r1 == 0) goto L2e
                if (r1 == r7) goto L28
                if (r1 == r6) goto L21
                if (r1 != r5) goto L19
                p020ai.r.b(r9)
                goto Lcc
            L19:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L21:
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r8.f47907a
                p020ai.r.b(r9)
                goto Lb2
            L28:
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r8.f47907a
                p020ai.r.b(r9)
                goto L49
            L2e:
                p020ai.r.b(r9)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r9 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r9.getInstance()
                java.lang.String r9 = r3.getId()
                if (r9 != 0) goto La7
                r8.f47907a = r1
                r8.f47908b = r7
                java.lang.Object r9 = com.apple.android.music.profiles2.ArtistViewModel.access$getArtistID(r3, r8)
                if (r9 != r0) goto L49
                goto Lcb
            L49:
                java.lang.String r9 = (java.lang.String) r9
                if (r9 == 0) goto L51
                r3.setId(r9)
                goto La7
            L51:
                com.apple.android.music.profiles2.GenericProfileViewModel$a r8 = com.apple.android.music.profiles2.GenericProfileViewModel.a.GENERIC_PROFILE
                java.lang.String r9 = " "
                if (r2 == r8) goto L7c
                com.apple.android.music.profiles2.GenericProfileViewModel$a r8 = com.apple.android.music.profiles2.GenericProfileViewModel.a.SIMPLIFIED_RESPONSE
                if (r2 != r8) goto L5c
                goto L7c
            L5c:
                java.lang.Exception r8 = new java.lang.Exception
                java.lang.Long r0 = r3.getPersistentId()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Unable to get Default Playable Content for Artist Id from persistentID "
                r1.<init>(r2)
                r1.append(r0)
                r1.append(r9)
                java.lang.String r9 = r1.toString()
                r8.<init>(r9)
                com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L7c:
                java.lang.Exception r8 = new java.lang.Exception
                java.lang.Long r0 = r3.getPersistentId()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Unable to get Artist Id from persistentID "
                r1.<init>(r2)
                r1.append(r0)
                r1.append(r9)
                java.lang.String r9 = r1.toString()
                r8.<init>(r9)
                androidx.lifecycle.MediatorLiveData r9 = r3.getMGenericProfileResult()
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r1, r4, r8)
                r9.postValue(r0)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            La7:
                r8.f47907a = r1
                r8.f47908b = r6
                java.lang.Object r9 = com.apple.android.music.profiles2.ArtistViewModel.access$getQueryCmd(r3, r2, r8)
                if (r9 != r0) goto Lb2
                goto Lcb
            Lb2:
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r9 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder) r9
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r9 = r9.build()
                Qj.g r9 = r1.queryEntityWithFlow(r9)
                com.apple.android.music.profiles2.ArtistViewModel$i$a r1 = new com.apple.android.music.profiles2.ArtistViewModel$i$a
                r1.<init>(r3, r2)
                r8.f47907a = r4
                r8.f47908b = r5
                java.lang.Object r8 = r9.collect(r1, r8)
                if (r8 != r0) goto Lcc
            Lcb:
                return r0
            Lcc:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel", f = "ArtistViewModel.kt", l = {421}, m = "getQueryCmd")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder f47913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47916d;

        public j(com.apple.android.music.profiles2.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.j> r2) {
                r0 = this;
                r0.f47915c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f47914b = r2
                int r2 = r1.f47916d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f47916d = r2
                com.apple.android.music.profiles2.ArtistViewModel r2 = r1.f47915c
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.profiles2.ArtistViewModel.access$getQueryCmd(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel", f = "ArtistViewModel.kt", l = {375}, m = "getQueryParams")
    public static final class k extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.profiles2.ArtistViewModel f47917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.profiles2.GenericProfileViewModel.a f47918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47920d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f47921e;

        public k(com.apple.android.music.profiles2.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.k> r2) {
                r0 = this;
                r0.f47920d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f47919c = r2
                int r2 = r1.f47921e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f47921e = r2
                com.apple.android.music.profiles2.ArtistViewModel r2 = r1.f47920d
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.profiles2.ArtistViewModel.access$getQueryParams(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel", f = "ArtistViewModel.kt", l = {656}, m = "queryLibraryEntityMetadata")
    public static final class l extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f47922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47925d;

        public l(com.apple.android.music.profiles2.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.l> r2) {
                r0 = this;
                r0.f47924c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f47923b = r3
                int r3 = r2.f47925d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f47925d = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.profiles2.ArtistViewModel r1 = r2.f47924c
                java.lang.Object r2 = com.apple.android.music.profiles2.ArtistViewModel.access$queryLibraryEntityMetadata(r1, r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$runDeferredRefresh$1", f = "ArtistViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47926a;

        public m(com.apple.android.music.profiles2.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.m> r2) {
                r0 = this;
                r0.f47926a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.profiles2.ArtistViewModel$m r1 = new com.apple.android.music.profiles2.ArtistViewModel$m
                com.apple.android.music.profiles2.ArtistViewModel r0 = r0.f47926a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles2.ArtistViewModel$m r0 = (com.apple.android.music.profiles2.ArtistViewModel.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                com.apple.android.music.profiles2.ArtistViewModel r1 = r1.f47926a
                com.apple.android.music.profiles2.ArtistViewModel$d r2 = com.apple.android.music.profiles2.ArtistViewModel.access$getDeferredRefresh$p(r1)
                if (r2 != 0) goto L10
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L10:
                r0 = 0
                com.apple.android.music.profiles2.ArtistViewModel.access$setDeferredRefresh$p(r1, r0)
                com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()
                r2.toString()
                com.apple.android.music.profiles2.ArtistViewModel.access$schedulePageRefresh(r1, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$schedulePageRefresh$1", f = "ArtistViewModel.kt", l = {546, 547, 548}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f47928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f47930d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47931a;

            public a(com.apple.android.music.profiles2.ArtistViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f47931a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
                    if (r2 == 0) goto L25
                    boolean r3 = r2.isCommandCompleted()
                    r0 = 1
                    if (r3 != r0) goto L25
                    com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r2.getData()
                    if (r3 == 0) goto L1f
                    int r3 = r3.length
                    if (r3 != 0) goto L15
                    goto L1f
                L15:
                    com.apple.android.music.profiles2.ArtistViewModel r1 = r1.f47931a
                    com.apple.android.music.profiles2.GenericProfileViewModel$a r3 = com.apple.android.music.profiles2.GenericProfileViewModel.a.GENERIC_PROFILE
                    r1.handleProfileRequestResponse(r2, r3)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                L1f:
                    com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                L25:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public n(long r1, com.apple.android.music.profiles2.ArtistViewModel r3, java.lang.String r4, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.n> r5) {
                r0 = this;
                r0.f47928b = r1
                r0.f47929c = r3
                r0.f47930d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.profiles2.ArtistViewModel$n r0 = new com.apple.android.music.profiles2.ArtistViewModel$n
                com.apple.android.music.profiles2.ArtistViewModel r3 = r6.f47929c
                java.lang.String r4 = r6.f47930d
                long r1 = r6.f47928b
                r5 = r8
                r0.<init>(r1, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles2.ArtistViewModel$n r0 = (com.apple.android.music.profiles2.ArtistViewModel.n) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f47927a
                com.apple.android.music.profiles2.ArtistViewModel r2 = r7.f47929c
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L21
                if (r1 == r4) goto L1d
                if (r1 != r3) goto L15
                p020ai.r.b(r8)
                goto L5e
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                p020ai.r.b(r8)
                goto L40
            L21:
                p020ai.r.b(r8)
                goto L33
            L25:
                p020ai.r.b(r8)
                r7.f47927a = r5
                long r5 = r7.f47928b
                java.lang.Object r8 = Nj.S.b(r5, r7)
                if (r8 != r0) goto L33
                goto L5d
            L33:
                com.apple.android.music.profiles2.GenericProfileViewModel$a r8 = com.apple.android.music.profiles2.GenericProfileViewModel.a.GENERIC_PROFILE
                r7.f47927a = r4
                java.lang.String r1 = r7.f47930d
                java.lang.Object r8 = com.apple.android.music.profiles2.ArtistViewModel.access$getQueryCmd(r2, r8, r1, r7)
                if (r8 != r0) goto L40
                goto L5d
            L40:
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder) r8
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r8.build()
                Qj.g r8 = r1.queryEntityWithFlow(r8)
                com.apple.android.music.profiles2.ArtistViewModel$n$a r1 = new com.apple.android.music.profiles2.ArtistViewModel$n$a
                r1.<init>(r2)
                r7.f47927a = r3
                java.lang.Object r7 = r8.collect(r1, r7)
                if (r7 != r0) goto L5e
            L5d:
                return r0
            L5e:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47932a;

        public o(com.apple.android.music.profiles2.ArtistViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f47932a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()
                com.apple.android.music.profiles2.ArtistViewModel r0 = r0.f47932a
                r0.getId()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$toggleArtistFavorite$1", f = "ArtistViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f47934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f47936d;

        public q(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, com.apple.android.music.profiles2.ArtistViewModel r3, boolean r4, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistViewModel.q> r5) {
                r0 = this;
                r0.f47933a = r1
                r0.f47934b = r2
                r0.f47935c = r3
                r0.f47936d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.profiles2.ArtistViewModel$q r0 = new com.apple.android.music.profiles2.ArtistViewModel$q
                com.apple.android.music.profiles2.ArtistViewModel r3 = r6.f47935c
                boolean r4 = r6.f47936d
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r6.f47933a
                int r2 = r6.f47934b
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles2.ArtistViewModel$q r0 = (com.apple.android.music.profiles2.ArtistViewModel.q) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r7)
                com.apple.android.music.mediaapi.models.MediaEntity r7 = r6.f47933a
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r7.getLibraryAttributes()
                r1 = 0
                if (r0 == 0) goto L18
                int r0 = r0.getLikeState()
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r0)
                goto L19
            L18:
                r2 = r1
            L19:
                r0 = 1
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r7.getLibraryAttributes()     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L66
                int r4 = r6.f47934b
                if (r3 == 0) goto L25
                r3.setLikeState(r4)     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L66
            L25:
                com.apple.android.music.model.CollectionItemView r3 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r7, r1, r0, r1)     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L66
                boolean r5 = r3 instanceof com.apple.android.music.model.BaseContentItem     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L66
                if (r5 == 0) goto L30
                com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L66
                goto L31
            L30:
                r3 = r1
            L31:
                if (r3 != 0) goto L36
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L66
                return r6
            L36:
                com.apple.android.medialibrary.library.MediaLibrary$f r5 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r4)     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L66
                F9.o.v(r3, r5, r4, r0)     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L66
                goto L63
            L3e:
                com.apple.android.music.profiles2.ArtistViewModel.access$getTAG$cp()
                if (r2 == 0) goto L50
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r7.getLibraryAttributes()
                if (r7 == 0) goto L50
                int r2 = r2.intValue()
                r7.setLikeState(r2)
            L50:
                com.apple.android.music.profiles2.ArtistViewModel r7 = r6.f47935c
                Qj.j0 r2 = com.apple.android.music.profiles2.ArtistViewModel.access$get_isArtistFavorite$p(r7)
                boolean r6 = r6.f47936d
                r6 = r6 ^ r0
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                r2.setValue(r6)
                com.apple.android.music.profiles2.ArtistViewModel.access$setPendingFavoriteWrite$p(r7, r1)
            L63:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L66:
                r6 = move-exception
                throw r6
        }
    }

    static {
            com.apple.android.music.profiles2.ArtistViewModel$c r0 = new com.apple.android.music.profiles2.ArtistViewModel$c
            r0.<init>()
            com.apple.android.music.profiles2.ArtistViewModel.Companion = r0
            java.lang.String r0 = "horizontal-lockup:5"
            java.lang.String r1 = "artist-featured-track-lockup:24"
            java.lang.String r2 = "square-lockup:13"
            java.lang.String r3 = "calendar-event-lockup:5"
            java.lang.String r4 = "adaptive-horizontal-square-lockup-medium:5"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r0, r3, r4}
            java.util.List r0 = p042bi.o.t(r0)
            r3 = r0
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r6 = 0
            r7 = 0
            java.lang.String r4 = ","
            r5 = 0
            r8 = 62
            java.lang.String r0 = p042bi.v.j0(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.profiles2.ArtistViewModel.limitsForPhoneLayout = r0
            java.lang.String r0 = "adaptive-horizontal-square-lockup-medium:8"
            java.lang.String r3 = "horizontal-lockup:9"
            java.lang.String r4 = "calendar-event-lockup:8"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r0}
            java.util.List r0 = p042bi.o.t(r0)
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r4 = 0
            java.lang.String r2 = ","
            r3 = 0
            r6 = 62
            java.lang.String r0 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.profiles2.ArtistViewModel.limitsForTabletLayout = r0
            return
    }

    public ArtistViewModel(com.apple.android.music.viewmodel.a r10, com.apple.android.music.viewmodel.a r11, com.apple.android.music.library2.LibraryViewModel r12, com.apple.android.music.viewmodel.c r13) {
            r9 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r13, r0)
            r7 = 16
            r8 = 0
            r6 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public ArtistViewModel(com.apple.android.music.viewmodel.a r29, com.apple.android.music.viewmodel.a r30, com.apple.android.music.library2.LibraryViewModel r31, com.apple.android.music.viewmodel.c r32, boolean r33) {
            r28 = this;
            r0 = r28
            java.lang.String r1 = "activityLevelAttributesReaderInterface"
            r2 = r29
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "playerLevelAttributesReaderInterface"
            r3 = r30
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "notifyActivityOfChanges"
            r4 = r32
            kotlin.jvm.internal.l.g(r4, r1)
            r28.<init>(r29, r30, r31, r32)
            r1 = r33
            r0.isTabletDevice = r1
            java.lang.String r7 = "live-albums"
            java.lang.String r8 = "compilation-albums"
            java.lang.String r1 = "top-songs"
            java.lang.String r2 = "full-albums"
            java.lang.String r3 = "featured-albums"
            java.lang.String r4 = "featured-playlists"
            java.lang.String r5 = "latest-release"
            java.lang.String r6 = "singles"
            java.lang.String r9 = "appears-on-albums"
            java.lang.String r10 = "featured-release"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
            java.util.List r1 = p042bi.o.t(r1)
            r0.addedSongsLimitedViews = r1
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "canvas,artist-biography-canvas"
            java.lang.String r4 = "views"
            r2.<init>(r4, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r5 = "include[canvas-shelves-collection]"
            java.lang.String r6 = "contents"
            r3.<init>(r5, r6)
            r5 = r4
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r6 = "include[canvas-shelves-group]"
            java.lang.String r7 = "children"
            r4.<init>(r6, r7)
            r6 = r5
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r7 = "include[uploaded-videos]"
            java.lang.String r8 = "curator"
            r5.<init>(r7, r8)
            r7 = r6
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r8 = "extend[canvas-shelves-header]"
            java.lang.String r9 = "badge"
            r6.<init>(r8, r9)
            java.lang.String r14 = "isGroup"
            java.lang.String r15 = "editorialArtwork"
            java.lang.String r10 = "keyColor"
            java.lang.String r11 = "hero"
            java.lang.String r12 = "bornOrFormed"
            java.lang.String r13 = "artistBio"
            java.lang.String r16 = "origin"
            java.lang.String r17 = "editorialNotes"
            java.lang.String[] r8 = new java.lang.String[]{r10, r11, r12, r13, r14, r15, r16, r17}
            java.util.List r8 = p042bi.o.t(r8)
            r9 = r8
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            r12 = 0
            r13 = 0
            java.lang.String r10 = ","
            r11 = 0
            r14 = 62
            java.lang.String r8 = p042bi.v.j0(r9, r10, r11, r12, r13, r14)
            r9 = r7
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r10 = "extend"
            r7.<init>(r10, r8)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r10 = "extend[artists]"
            java.lang.String r11 = "editorialVideo"
            r8.<init>(r10, r11)
            r12 = r9
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r13 = "extend[albums]"
            r9.<init>(r13, r11)
            r13 = r10
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r14 = "c,f"
            java.lang.String r15 = "art[artists:url]"
            r10.<init>(r15, r14)
            r14 = r11
            kotlin.Pair r11 = new kotlin.Pair
            r29 = r1
            java.lang.String r1 = "relate[songs]"
            java.lang.String r0 = "artists"
            r11.<init>(r1, r0)
            r16 = r12
            kotlin.Pair r12 = new kotlin.Pair
            r30 = r1
            java.lang.String r1 = "relate[music-videos]"
            r12.<init>(r1, r0)
            r17 = r13
            kotlin.Pair r13 = new kotlin.Pair
            r31 = r2
            java.lang.String r2 = "include[songs]"
            r32 = r1
            java.lang.String r1 = "albums"
            r13.<init>(r2, r1)
            r2 = r14
            kotlin.Pair r14 = new kotlin.Pair
            r33 = r1
            java.lang.String r1 = "omit[resource]"
            r18 = r2
            java.lang.String r2 = "autos"
            r14.<init>(r1, r2)
            r19 = r2
            java.lang.String r2 = "venues"
            java.lang.String[] r2 = new java.lang.String[]{r0, r2}
            java.util.List r2 = p042bi.o.t(r2)
            r20 = r2
            java.lang.Iterable r20 = (java.lang.Iterable) r20
            r23 = 0
            r24 = 0
            java.lang.String r21 = ","
            r22 = 0
            r25 = 62
            java.lang.String r2 = p042bi.v.j0(r20, r21, r22, r23, r24, r25)
            r20 = r15
            kotlin.Pair r15 = new kotlin.Pair
            r21 = r3
            java.lang.String r3 = "include[concerts]"
            r15.<init>(r3, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "extend[concerts]"
            r22 = r4
            java.lang.String r4 = "tickets"
            r2.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "relate[canvas-shelves-collection]"
            r23 = r2
            java.lang.String r2 = "see-all"
            r3.<init>(r4, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r4 = "platform"
            r24 = r3
            java.lang.String r3 = "android"
            r2.<init>(r4, r3)
            r25 = r1
            r1 = r18
            r27 = r19
            r26 = r20
            r3 = r21
            r4 = r22
            r18 = r2
            r19 = r16
            r16 = r23
            r2 = r31
            r31 = r0
            r0 = r17
            r17 = r24
            kotlin.Pair[] r2 = new kotlin.Pair[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18}
            java.util.LinkedHashMap r2 = p042bi.H.t(r2)
            r3 = r28
            r3.artistParams = r2
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r1)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r0 = "c"
            r1 = r26
            r5.<init>(r1, r0)
            r6 = r29
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r9 = 0
            r10 = 0
            java.lang.String r7 = ","
            r8 = 0
            r11 = 62
            java.lang.String r2 = p042bi.v.j0(r6, r7, r8, r9, r10, r11)
            kotlin.Pair r6 = new kotlin.Pair
            r12 = r19
            r6.<init>(r12, r2)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r2 = "limit[artists:view.top-songs]"
            java.lang.String r8 = "24"
            r7.<init>(r2, r8)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r2 = "limit[artists:view.nearby-upcoming-concerts]"
            java.lang.String r9 = "4"
            r8.<init>(r2, r9)
            r2 = r31
            r9 = r33
            java.lang.String[] r9 = new java.lang.String[]{r2, r9}
            java.util.List r9 = p042bi.o.t(r9)
            r10 = r9
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            r13 = 0
            r14 = 0
            java.lang.String r11 = ","
            r12 = 0
            r15 = 62
            java.lang.String r9 = p042bi.v.j0(r10, r11, r12, r13, r14, r15)
            kotlin.Pair r10 = new kotlin.Pair
            r11 = r30
            r10.<init>(r11, r9)
            r9 = r10
            kotlin.Pair r10 = new kotlin.Pair
            r11 = r32
            r10.<init>(r11, r2)
            kotlin.Pair r11 = new kotlin.Pair
            r2 = r25
            r12 = r27
            r11.<init>(r2, r12)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.LinkedHashMap r4 = p042bi.H.t(r4)
            r3.addedSongsArtistParams = r4
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r1, r0)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "include"
            java.lang.String r5 = "default-playable-content"
            r0.<init>(r1, r5)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r2, r12)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r4, r0, r1}
            java.util.LinkedHashMap r0 = p042bi.H.t(r0)
            r3.defaultPlayableContentParams = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Qj.y0 r1 = Qj.z0.a(r0)
            r3._isArtistFavorite = r1
            Qj.l0 r1 = com.apple.android.music.library3.Q0.f(r1)
            r3.isArtistFavoriteFlow = r1
            r1 = 0
            Qj.y0 r2 = Qj.z0.a(r1)
            r3._defaultPlayableContent = r2
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r2)
            r3.defaultPlayableContentFlow = r2
            Qj.y0 r2 = Qj.z0.a(r0)
            r3._isHostHidden = r2
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r2)
            r3.isHostHiddenFlow = r2
            Qj.y0 r0 = Qj.z0.a(r0)
            r3._isPlayerExpanded = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.isPlayerExpandedFlow = r0
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.profiles2.ArtistViewModel$a r2 = new com.apple.android.music.profiles2.ArtistViewModel$a
            r2.<init>(r3, r1)
            r4 = 3
            Nj.C1699g.c(r0, r1, r1, r2, r4)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.profiles2.ArtistViewModel$b r2 = new com.apple.android.music.profiles2.ArtistViewModel$b
            r2.<init>(r3, r1)
            Nj.C1699g.c(r0, r1, r1, r2, r4)
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.profiles2.ArtistViewModel$o r1 = new com.apple.android.music.profiles2.ArtistViewModel$o
            r1.<init>(r3)
            r3.artistDefaultPlayableErrorHandler = r1
            com.apple.android.music.profiles2.ArtistViewModel$p r1 = new com.apple.android.music.profiles2.ArtistViewModel$p
            r1.<init>(r0)
            r3.pageRefreshErrorHandler = r1
            return
    }

    public /* synthetic */ ArtistViewModel(com.apple.android.music.viewmodel.a r7, com.apple.android.music.viewmodel.a r8, com.apple.android.music.library2.LibraryViewModel r9, com.apple.android.music.viewmodel.c r10, boolean r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r6 = this;
            r12 = r12 & 16
            if (r12 == 0) goto L15
            com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r11 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r11 = r11.getResources()
            r12 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r11 = r11.getBoolean(r12)
        L15:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ void access$fetchDefaultPlayableContent(com.apple.android.music.profiles2.ArtistViewModel r0, java.lang.String r1) {
            r0.fetchDefaultPlayableContent(r1)
            return
    }

    public static final /* synthetic */ java.lang.Object access$getArtistID(com.apple.android.music.profiles2.ArtistViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.getArtistID(r1)
            return r0
    }

    public static final /* synthetic */ boolean access$getDefaultPlayableContentFetched$p(com.apple.android.music.profiles2.ArtistViewModel r0) {
            boolean r0 = r0.defaultPlayableContentFetched
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel.d access$getDeferredRefresh$p(com.apple.android.music.profiles2.ArtistViewModel r0) {
            com.apple.android.music.profiles2.ArtistViewModel$d r0 = r0.deferredRefresh
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getLastSeenArtistId$p(com.apple.android.music.profiles2.ArtistViewModel r0) {
            java.lang.String r0 = r0.lastSeenArtistId
            return r0
    }

    public static final /* synthetic */ java.lang.Boolean access$getPendingFavoriteWrite$p(com.apple.android.music.profiles2.ArtistViewModel r0) {
            java.lang.Boolean r0 = r0.pendingFavoriteWrite
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getQueryCmd(com.apple.android.music.profiles2.ArtistViewModel r0, com.apple.android.music.profiles2.GenericProfileViewModel.a r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.getQueryCmd(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getQueryCmd(com.apple.android.music.profiles2.ArtistViewModel r0, com.apple.android.music.profiles2.GenericProfileViewModel.a r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.getQueryCmd(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getQueryParams(com.apple.android.music.profiles2.ArtistViewModel r0, com.apple.android.music.profiles2.GenericProfileViewModel.a r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.getQueryParams(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.profiles2.ArtistViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_defaultPlayableContent$p(com.apple.android.music.profiles2.ArtistViewModel r0) {
            Qj.j0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0._defaultPlayableContent
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_isArtistFavorite$p(com.apple.android.music.profiles2.ArtistViewModel r0) {
            Qj.j0<java.lang.Boolean> r0 = r0._isArtistFavorite
            return r0
    }

    public static final /* synthetic */ boolean access$isOnPage(com.apple.android.music.profiles2.ArtistViewModel r0, java.lang.String r1) {
            boolean r0 = r0.isOnPage(r1)
            return r0
    }

    public static final /* synthetic */ void access$mergeFavoriteAttributes(com.apple.android.music.profiles2.ArtistViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0.mergeFavoriteAttributes(r1)
            return
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder access$queryCmdForArtistDetailPage(com.apple.android.music.profiles2.ArtistViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.queryCmdForArtistDetailPage(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryLibraryEntityMetadata(com.apple.android.music.profiles2.ArtistViewModel r0, M6.d r1, boolean r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.queryLibraryEntityMetadata(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ void access$schedulePageRefresh(com.apple.android.music.profiles2.ArtistViewModel r0, com.apple.android.music.profiles2.ArtistViewModel.d r1) {
            r0.schedulePageRefresh(r1)
            return
    }

    public static final /* synthetic */ void access$seedFavoriteStateFrom(com.apple.android.music.profiles2.ArtistViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0.seedFavoriteStateFrom(r1)
            return
    }

    public static final /* synthetic */ void access$setDefaultPlayableContentFetched$p(com.apple.android.music.profiles2.ArtistViewModel r0, boolean r1) {
            r0.defaultPlayableContentFetched = r1
            return
    }

    public static final /* synthetic */ void access$setDeferredRefresh$p(com.apple.android.music.profiles2.ArtistViewModel r0, com.apple.android.music.profiles2.ArtistViewModel.d r1) {
            r0.deferredRefresh = r1
            return
    }

    public static final /* synthetic */ void access$setLastSeenArtistId$p(com.apple.android.music.profiles2.ArtistViewModel r0, java.lang.String r1) {
            r0.lastSeenArtistId = r1
            return
    }

    public static final /* synthetic */ void access$setPageEntity$p(com.apple.android.music.profiles2.ArtistViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0.pageEntity = r1
            return
    }

    public static final /* synthetic */ void access$setPendingFavoriteWrite$p(com.apple.android.music.profiles2.ArtistViewModel r0, java.lang.Boolean r1) {
            r0.pendingFavoriteWrite = r1
            return
    }

    private final void deferRefresh(com.apple.android.music.profiles2.ArtistViewModel.d r2) {
            r1 = this;
            com.apple.android.music.profiles2.ArtistViewModel$d r0 = com.apple.android.music.profiles2.ArtistViewModel.d.URGENT
            if (r2 == r0) goto Lb
            com.apple.android.music.profiles2.ArtistViewModel$d r2 = r1.deferredRefresh
            if (r2 != r0) goto L9
            goto Lb
        L9:
            com.apple.android.music.profiles2.ArtistViewModel$d r0 = com.apple.android.music.profiles2.ArtistViewModel.d.ROUTINE
        Lb:
            r1.deferredRefresh = r0
            return
    }

    private final void fetchDefaultPlayableContent(java.lang.String r5) {
            r4 = this;
            Nj.r0 r0 = r4.defaultPlayableContentJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            if (r5 != 0) goto Lb
            return
        Lb:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.D r3 = r4.artistDefaultPlayableErrorHandler
            ei.e r2 = r2.plus(r3)
            com.apple.android.music.profiles2.ArtistViewModel$f r3 = new com.apple.android.music.profiles2.ArtistViewModel$f
            r3.<init>(r4, r5, r1)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r0, r2, r1, r3, r5)
            r4.defaultPlayableContentJob = r5
            return
    }

    public static /* synthetic */ kotlin.Unit g(com.apple.android.music.profiles2.ArtistViewModel r0, java.lang.Throwable r1) {
            kotlin.Unit r0 = schedulePageRefresh$lambda$10(r0, r1)
            return r0
    }

    private final java.lang.Object getArtistID(kotlin.coroutines.Continuation<? super java.lang.String> r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.profiles2.ArtistViewModel.g
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.profiles2.ArtistViewModel$g r0 = (com.apple.android.music.profiles2.ArtistViewModel.g) r0
            int r1 = r0.f47902c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47902c = r1
            goto L18
        L13:
            com.apple.android.music.profiles2.ArtistViewModel$g r0 = new com.apple.android.music.profiles2.ArtistViewModel$g
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f47900a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f47902c
            r3 = 1
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p020ai.r.b(r9)
            goto L79
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            p020ai.r.b(r9)
            r8.getPersistentId()
            com.apple.android.music.mediaapi.models.Artist r9 = new com.apple.android.music.mediaapi.models.Artist
            r9.<init>()
            java.lang.Long r2 = r8.getPersistentId()
            if (r2 == 0) goto La2
            long r6 = r2.longValue()
            r9.setPersistentId(r6)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r2 = r2.getType()
            r9.setType(r2)
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L5f
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.r()
            goto L60
        L5f:
            r2 = r5
        L60:
            if (r2 == 0) goto La2
            java.util.ArrayList r9 = C9.G.u(r9)
            if (r9 == 0) goto L6f
            java.lang.Object r9 = p042bi.v.b0(r9)
            M6.d r9 = (M6.d) r9
            goto L70
        L6f:
            r9 = r4
        L70:
            r0.f47902c = r3
            java.lang.Object r9 = r8.queryLibraryEntityMetadata(r9, r5, r0)
            if (r9 != r1) goto L79
            return r1
        L79:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9
            if (r9 == 0) goto L82
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r9.getData()
            goto L83
        L82:
            r8 = r4
        L83:
            if (r8 == 0) goto L8f
            int r8 = r8.length
            if (r8 != 0) goto L8a
            r8 = r3
            goto L8b
        L8a:
            r8 = r5
        L8b:
            if (r8 == 0) goto L8e
            goto L8f
        L8e:
            r3 = r5
        L8f:
            if (r3 != 0) goto La2
            if (r9 == 0) goto La2
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r9.getData()
            if (r8 == 0) goto La2
            r8 = r8[r5]
            if (r8 == 0) goto La2
            java.lang.String r8 = r8.catalogId()
            return r8
        La2:
            return r4
    }

    private final Nj.D getErrorHandler(com.apple.android.music.profiles2.GenericProfileViewModel.a r2) {
            r1 = this;
            int[] r0 = com.apple.android.music.profiles2.ArtistViewModel.e.f47894a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L1f
            r0 = 2
            if (r2 == r0) goto L1c
            r0 = 3
            if (r2 != r0) goto L16
            Nj.D r1 = r1.getGenericProfileErrorHandler()
            return r1
        L16:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L1c:
            Nj.D r1 = r1.artistDefaultPlayableErrorHandler
            return r1
        L1f:
            Nj.D r1 = r1.getGenericProfileErrorHandler()
            return r1
    }

    private static final kotlin.Unit getPageResponse$lambda$8(com.apple.android.music.profiles2.ArtistViewModel r0, java.lang.Throwable r1) {
            r0.runDeferredRefresh()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final java.lang.Object getQueryCmd(com.apple.android.music.profiles2.GenericProfileViewModel.a r5, java.lang.String r6, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.profiles2.ArtistViewModel.j
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.profiles2.ArtistViewModel$j r0 = (com.apple.android.music.profiles2.ArtistViewModel.j) r0
            int r1 = r0.f47916d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47916d = r1
            goto L18
        L13:
            com.apple.android.music.profiles2.ArtistViewModel$j r0 = new com.apple.android.music.profiles2.ArtistViewModel$j
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f47914b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f47916d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = r0.f47913a
            p020ai.r.b(r7)
            goto L4d
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.getQueryEntity(r6)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r7 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r7.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r7.forEntity(r6)
            r0.f47913a = r6
            r0.f47916d = r3
            java.lang.Object r7 = r4.getQueryParams(r5, r0)
            if (r7 != r1) goto L4c
            return r1
        L4c:
            r4 = r6
        L4d:
            java.util.Map r7 = (java.util.Map) r7
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = r4.withUrlQueryParams(r7)
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r3)
            java.lang.Integer r6 = new java.lang.Integer
            r7 = 2
            r6.<init>(r7)
            java.lang.Integer[] r5 = new java.lang.Integer[]{r5, r6}
            java.util.Set r5 = p042bi.n.q0(r5)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = r4.withSources(r5)
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r3)
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r7)
            java.lang.Integer r7 = new java.lang.Integer
            r1 = 8
            r7.<init>(r1)
            java.lang.Integer r1 = new java.lang.Integer
            r2 = 32
            r1.<init>(r2)
            java.lang.Integer[] r6 = new java.lang.Integer[]{r6, r0, r7, r1}
            java.util.Set r6 = p042bi.n.q0(r6)
            r5.withMergeStrategy(r6)
            return r4
    }

    private final java.lang.Object getQueryCmd(com.apple.android.music.profiles2.GenericProfileViewModel.a r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder> r3) {
            r1 = this;
            java.lang.String r0 = r1.getId()
            java.lang.Object r1 = r1.getQueryCmd(r2, r0, r3)
            return r1
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity getQueryEntity() {
            r1 = this;
            java.lang.String r0 = r1.getId()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getQueryEntity(r0)
            return r1
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity getQueryEntity(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Artist r0 = new com.apple.android.music.mediaapi.models.Artist
            r0.<init>()
            r0.setId(r1)
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r1 = r1.getType()
            r0.setType(r1)
            return r0
    }

    private final java.lang.Object getQueryParams(com.apple.android.music.profiles2.GenericProfileViewModel.a r5, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.profiles2.ArtistViewModel.k
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.profiles2.ArtistViewModel$k r0 = (com.apple.android.music.profiles2.ArtistViewModel.k) r0
            int r1 = r0.f47921e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47921e = r1
            goto L18
        L13:
            com.apple.android.music.profiles2.ArtistViewModel$k r0 = new com.apple.android.music.profiles2.ArtistViewModel$k
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f47919c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f47921e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            com.apple.android.music.profiles2.GenericProfileViewModel$a r5 = r0.f47918b
            com.apple.android.music.profiles2.ArtistViewModel r4 = r0.f47917a
            p020ai.r.b(r6)
            goto L43
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            r0.f47917a = r4
            r0.f47918b = r5
            r0.f47921e = r3
            java.lang.Object r6 = p202ja.r.a(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            j8.B r6 = (p200j8.B) r6
            int[] r0 = com.apple.android.music.profiles2.ArtistViewModel.e.f47894a
            int r5 = r5.ordinal()
            r5 = r0[r5]
            if (r5 == r3) goto L69
            r6 = 2
            if (r5 == r6) goto L62
            r6 = 3
            if (r5 != r6) goto L5c
            java.util.Map<java.lang.String, java.lang.String> r4 = r4.addedSongsArtistParams
            java.util.LinkedHashMap r4 = p042bi.H.B(r4)
            return r4
        L5c:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L62:
            java.util.Map<java.lang.String, java.lang.String> r4 = r4.defaultPlayableContentParams
            java.util.LinkedHashMap r4 = p042bi.H.B(r4)
            return r4
        L69:
            java.util.Map<java.lang.String, java.lang.String> r5 = r4.artistParams
            java.util.LinkedHashMap r5 = p042bi.H.B(r5)
            if (r6 == 0) goto L7c
            java.lang.String r6 = p200j8.J.f(r6)
            if (r6 == 0) goto L7c
            java.lang.String r0 = "geoHashLocation"
            r5.put(r0, r6)
        L7c:
            boolean r4 = r4.isTabletDevice
            if (r4 == 0) goto L83
            java.lang.String r4 = com.apple.android.music.profiles2.ArtistViewModel.limitsForTabletLayout
            goto L85
        L83:
            java.lang.String r4 = com.apple.android.music.profiles2.ArtistViewModel.limitsForPhoneLayout
        L85:
            java.lang.String r6 = "limit[canvas-shelves-collection:contents{displayStyle}]"
            r5.put(r6, r4)
            return r5
    }

    public static /* synthetic */ kotlin.Unit h(com.apple.android.music.profiles2.ArtistViewModel r0, java.lang.Throwable r1) {
            kotlin.Unit r0 = getPageResponse$lambda$8(r0, r1)
            return r0
    }

    private final boolean isOnPage(java.lang.String r10) {
            r9 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r9.pageEntity
            r0 = 0
            if (r9 != 0) goto L7
            goto Lfa
        L7:
            java.lang.String r1 = r9.getId()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r10)
            if (r1 == 0) goto L13
            goto Lf1
        L13:
            la.d0 r1 = p242la.C5329d0.f63910a
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = p242la.C5335f0.s(r9, r1)
            if (r1 == 0) goto L30
            int r2 = r1.length
            r3 = r0
        L1d:
            if (r3 >= r2) goto L30
            r4 = r1[r3]
            java.lang.String r4 = r4.getId()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r10)
            if (r4 == 0) goto L2d
            goto Lf1
        L2d:
            int r3 = r3 + 1
            goto L1d
        L30:
            la.e0 r1 = p242la.C5332e0.f63924a
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = p242la.C5335f0.s(r9, r1)
            if (r1 == 0) goto L4d
            int r2 = r1.length
            r3 = r0
        L3a:
            if (r3 >= r2) goto L4d
            r4 = r1[r3]
            java.lang.String r4 = r4.getId()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r10)
            if (r4 == 0) goto L4a
            goto Lf1
        L4a:
            int r3 = r3 + 1
            goto L3a
        L4d:
            java.util.Map r9 = r9.getViews()
            if (r9 == 0) goto Lfa
            java.lang.String r1 = "canvas"
            java.lang.Object r9 = r9.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto Lfa
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            if (r9 == 0) goto Lfa
            int r1 = r9.length
            r2 = r0
        L65:
            if (r2 >= r1) goto Lfa
            r3 = r9[r2]
            java.util.Map r4 = r3.getRelationships()
            if (r4 == 0) goto Laf
            java.util.Collection r4 = r4.values()
            if (r4 == 0) goto Laf
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r5 = r4 instanceof java.util.Collection
            if (r5 == 0) goto L85
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L85
            goto Laf
        L85:
            java.util.Iterator r4 = r4.iterator()
        L89:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Laf
            java.lang.Object r5 = r4.next()
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto L89
            int r6 = r5.length
            r7 = r0
        L9d:
            if (r7 >= r6) goto L89
            r8 = r5[r7]
            java.lang.String r8 = r8.getId()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r10)
            if (r8 == 0) goto Lac
            goto Lf1
        Lac:
            int r7 = r7 + 1
            goto L9d
        Laf:
            java.util.Map r3 = r3.getViews()
            if (r3 == 0) goto Lf6
            java.util.Collection r3 = r3.values()
            if (r3 == 0) goto Lf6
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r4 = r3 instanceof java.util.Collection
            if (r4 == 0) goto Lcb
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto Lcb
            goto Lf6
        Lcb:
            java.util.Iterator r3 = r3.iterator()
        Lcf:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lf6
            java.lang.Object r4 = r3.next()
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto Lcf
            int r5 = r4.length
            r6 = r0
        Le3:
            if (r6 >= r5) goto Lcf
            r7 = r4[r6]
            java.lang.String r7 = r7.getId()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r10)
            if (r7 == 0) goto Lf3
        Lf1:
            r9 = 1
            return r9
        Lf3:
            int r6 = r6 + 1
            goto Le3
        Lf6:
            int r2 = r2 + 1
            goto L65
        Lfa:
            return r0
    }

    private final void mergeFavoriteAttributes(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            java.util.Objects.toString(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.getData()
            if (r0 == 0) goto L14
            if (r3 == 0) goto L10
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r3.getLibraryAttributes()
            goto L11
        L10:
            r3 = 0
        L11:
            r0.setLibraryAttributes(r3)
        L14:
            Qj.j0<java.lang.Boolean> r3 = r2._isArtistFavorite
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getData()
            r0 = 0
            if (r2 == 0) goto L25
            boolean r2 = r2.isFavorite()
            r1 = 1
            if (r2 != r1) goto L25
            r0 = r1
        L25:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            r3.setValue(r2)
            return
    }

    private final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder queryCmdForArtistDetailPage(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            com.apple.android.music.mediaapi.models.Artist r1 = new com.apple.android.music.mediaapi.models.Artist
            r1.<init>()
            java.lang.String r2 = r2.getId()
            r1.setId(r2)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r2.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r2.forEntity(r1)
            N6.b$a r2 = new N6.b$a
            r2.<init>()
            N6.b r0 = new N6.b
            r0.<init>(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r1.withMediaLibraryQueryParams(r0)
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r0}
            java.util.LinkedHashSet r0 = p042bi.L.q(r0)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r2.withSources(r0)
            r0 = 1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r2.withQueryOnlyEntityMetadata(r0)
            r2.withQueryResults(r0)
            return r1
    }

    private final java.lang.Object queryLibraryEntityMetadata(M6.d r5, boolean r6, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.profiles2.ArtistViewModel.l
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.profiles2.ArtistViewModel$l r0 = (com.apple.android.music.profiles2.ArtistViewModel.l) r0
            int r1 = r0.f47925d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47925d = r1
            goto L18
        L13:
            com.apple.android.music.profiles2.ArtistViewModel$l r0 = new com.apple.android.music.profiles2.ArtistViewModel$l
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.f47923b
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f47925d
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L32
            if (r1 != r3) goto L2a
            boolean r6 = r0.f47922a
            p020ai.r.b(r4)
            goto L51
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            p020ai.r.b(r4)
            java.util.Objects.toString(r5)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L45
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r4 = r4.C(r5, r2)
            goto L46
        L45:
            r4 = r2
        L46:
            r0.f47922a = r6
            r0.f47925d = r3
            java.lang.Object r4 = p515z9.j.b(r4, r0)
            if (r4 != r7) goto L51
            return r7
        L51:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
            r5 = 4
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = C9.G.p(r4, r6, r2, r5)
            return r4
    }

    private final long refreshDelayMs(com.apple.android.music.profiles2.ArtistViewModel.d r6) {
            r5 = this;
            com.apple.android.music.profiles2.ArtistViewModel$d r0 = com.apple.android.music.profiles2.ArtistViewModel.d.URGENT
            r1 = 300(0x12c, double:1.48E-321)
            if (r6 != r0) goto L7
            return r1
        L7:
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5.pageQueryAt
            long r3 = r3 - r5
            r5 = 5000(0x1388, double:2.4703E-320)
            long r5 = r5 - r3
            long r5 = java.lang.Math.max(r1, r5)
            return r5
    }

    private final void runDeferredRefresh() {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            com.apple.android.music.profiles2.ArtistViewModel$m r2 = new com.apple.android.music.profiles2.ArtistViewModel$m
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    private final void schedulePageRefresh(com.apple.android.music.profiles2.ArtistViewModel.d r10) {
            r9 = this;
            Nj.r0 r0 = r9.artistPageRequestJob
            r1 = 1
            if (r0 == 0) goto Lf
            boolean r0 = r0.isActive()
            if (r0 != r1) goto Lf
            r9.deferRefresh(r10)
            return
        Lf:
            java.lang.String r6 = r9.getId()
            if (r6 != 0) goto L19
            r9.deferRefresh(r10)
            return
        L19:
            Nj.r0 r0 = r9.pageRefreshJob
            r8 = 0
            if (r0 == 0) goto L48
            boolean r0 = r0.isActive()
            if (r0 != r1) goto L48
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r9.pageQueryAt
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L32
            r9.deferRefresh(r10)
            return
        L32:
            com.apple.android.music.profiles2.ArtistViewModel$d r0 = com.apple.android.music.profiles2.ArtistViewModel.d.ROUTINE
            if (r10 == r0) goto L47
            com.apple.android.music.profiles2.ArtistViewModel$d r0 = r9.scheduledRefreshUrgency
            com.apple.android.music.profiles2.ArtistViewModel$d r1 = com.apple.android.music.profiles2.ArtistViewModel.d.URGENT
            if (r0 != r1) goto L3d
            goto L47
        L3d:
            r9.deferredRefresh = r8
            Nj.r0 r0 = r9.pageRefreshJob
            if (r0 == 0) goto L48
            r0.a(r8)
            goto L48
        L47:
            return
        L48:
            long r3 = r9.refreshDelayMs(r10)
            java.util.Objects.toString(r10)
            r9.deferredRefresh = r8
            r9.scheduledRefreshUrgency = r10
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r0 = r0 + r3
            r9.pageQueryAt = r0
            u3.a r10 = androidx.lifecycle.c0.a(r9)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Nj.D r1 = r9.pageRefreshErrorHandler
            ei.e r0 = r0.plus(r1)
            com.apple.android.music.profiles2.ArtistViewModel$n r2 = new com.apple.android.music.profiles2.ArtistViewModel$n
            r7 = 0
            r5 = r9
            r2.<init>(r3, r5, r6, r7)
            r9 = 2
            Nj.J0 r9 = Nj.C1699g.c(r10, r0, r8, r2, r9)
            r5.pageRefreshJob = r9
            R4.i r10 = new R4.i
            r0 = 12
            r10.<init>(r5, r0)
            r9.G(r10)
            return
    }

    private static final kotlin.Unit schedulePageRefresh$lambda$10(com.apple.android.music.profiles2.ArtistViewModel r0, java.lang.Throwable r1) {
            r0.runDeferredRefresh()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final void seedFavoriteStateFrom(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            boolean r3 = r3.isFavorite()
            java.lang.Boolean r0 = r2.pendingFavoriteWrite
            if (r0 == 0) goto L13
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L13
            return
        L13:
            r0 = 0
            r2.pendingFavoriteWrite = r0
            Qj.j0<java.lang.Boolean> r2 = r2._isArtistFavorite
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.setValue(r3)
            return
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public void getArtistInFavorites(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.getTitle()
            r4.getId()
            Nj.r0 r0 = r3.isArtistFavoriteJob
            r1 = 0
            if (r0 == 0) goto L13
            r0.a(r1)
        L13:
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.profiles2.ArtistViewModel$h r2 = new com.apple.android.music.profiles2.ArtistViewModel$h
            r2.<init>(r3, r4, r1)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r1, r2, r4)
            r3.isArtistFavoriteJob = r4
            return
    }

    public final Qj.x0<com.apple.android.music.mediaapi.models.MediaEntity> getDefaultPlayableContentFlow() {
            r0 = this;
            Qj.x0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.defaultPlayableContentFlow
            return r0
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public void getPageResponse(com.apple.android.music.profiles2.GenericProfileViewModel.a r5) {
            r4 = this;
            java.lang.String r0 = "requestProfileType"
            kotlin.jvm.internal.l.g(r5, r0)
            Nj.r0 r0 = r4.artistPageRequestJob
            r1 = 0
            if (r0 == 0) goto Ld
            r0.a(r1)
        Ld:
            Nj.r0 r0 = r4.pageRefreshJob
            if (r0 == 0) goto L14
            r0.a(r1)
        L14:
            Nj.D r0 = r4.getErrorHandler(r5)
            u3.a r2 = androidx.lifecycle.c0.a(r4)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            ei.e r0 = r3.plus(r0)
            com.apple.android.music.profiles2.ArtistViewModel$i r3 = new com.apple.android.music.profiles2.ArtistViewModel$i
            r3.<init>(r4, r5, r1)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r2, r0, r1, r3, r5)
            r4.artistPageRequestJob = r5
            long r0 = android.os.SystemClock.elapsedRealtime()
            r4.pageQueryAt = r0
            Nj.r0 r5 = r4.artistPageRequestJob
            if (r5 == 0) goto L44
            L0.g r0 = new L0.g
            r1 = 8
            r0.<init>(r4, r1)
            r5.G(r0)
        L44:
            return
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public java.lang.String getPlayActivityFeatureName() {
            r0 = this;
            java.lang.String r0 = "artist_detail"
            return r0
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public J9.a getPlaylistSession() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.activityLevelAttributesReaderInterface
            if (r2 == 0) goto Lf
            r0 = 32
            java.lang.Class<J9.a> r1 = J9.a.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            J9.a r2 = (J9.a) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public final Qj.x0<java.lang.Boolean> isArtistFavoriteFlow() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.isArtistFavoriteFlow
            return r0
    }

    public final Qj.x0<java.lang.Boolean> isHostHiddenFlow() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.isHostHiddenFlow
            return r0
    }

    public final Qj.x0<java.lang.Boolean> isPlayerExpandedFlow() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.isPlayerExpandedFlow
            return r0
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            super.onCleared()
            Nj.r0 r0 = r2.artistPageRequestJob
            r1 = 0
            if (r0 == 0) goto Lb
            r0.a(r1)
        Lb:
            Nj.r0 r0 = r2.isArtistFavoriteJob
            if (r0 == 0) goto L12
            r0.a(r1)
        L12:
            Nj.r0 r0 = r2.setFavoriteJob
            if (r0 == 0) goto L19
            r0.a(r1)
        L19:
            Nj.r0 r0 = r2.defaultPlayableContentJob
            if (r0 == 0) goto L20
            r0.a(r1)
        L20:
            Nj.r0 r2 = r2.pageRefreshJob
            if (r2 == 0) goto L27
            r2.a(r1)
        L27:
            return
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
            r1 = this;
            com.apple.android.music.profiles2.ArtistViewModel$d r0 = com.apple.android.music.profiles2.ArtistViewModel.d.ROUTINE
            r1.schedulePageRefresh(r0)
            return
    }

    public final void setHostHidden(boolean r1) {
            r0 = this;
            Qj.j0<java.lang.Boolean> r0 = r0._isHostHidden
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setPlayerExpanded(boolean r1) {
            r0 = this;
            Qj.j0<java.lang.Boolean> r0 = r0._isPlayerExpanded
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final com.apple.android.music.profiles2.c toggleArtistFavorite() {
            r9 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L5e
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto Lf
            goto L5e
        Lf:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r9.getData()
            if (r2 != 0) goto L18
            com.apple.android.music.profiles2.c$a r9 = com.apple.android.music.profiles2.c.a.f47947a
            return r9
        L18:
            Qj.j0<java.lang.Boolean> r0 = r9._isArtistFavorite
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = r0 ^ 1
            if (r0 != 0) goto L2b
            r1 = 2
        L29:
            r3 = r1
            goto L2d
        L2b:
            r1 = 1
            goto L29
        L2d:
            Qj.j0<java.lang.Boolean> r1 = r9._isArtistFavorite
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r5)
            r1.setValue(r4)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            r9.pendingFavoriteWrite = r1
            Nj.r0 r1 = r9.setFavoriteJob
            r7 = 0
            if (r1 == 0) goto L44
            r1.a(r7)
        L44:
            u3.a r8 = androidx.lifecycle.c0.a(r9)
            com.apple.android.music.profiles2.ArtistViewModel$q r1 = new com.apple.android.music.profiles2.ArtistViewModel$q
            r6 = 0
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r9 = 3
            Nj.J0 r9 = Nj.C1699g.c(r8, r7, r7, r1, r9)
            r4.setFavoriteJob = r9
            if (r0 != 0) goto L5b
            com.apple.android.music.profiles2.c$c r9 = com.apple.android.music.profiles2.c.C0558c.f47949a
            return r9
        L5b:
            com.apple.android.music.profiles2.c$d r9 = com.apple.android.music.profiles2.c.d.f47950a
            return r9
        L5e:
            com.apple.android.music.profiles2.c$b r9 = com.apple.android.music.profiles2.c.b.f47948a
            return r9
    }
}
