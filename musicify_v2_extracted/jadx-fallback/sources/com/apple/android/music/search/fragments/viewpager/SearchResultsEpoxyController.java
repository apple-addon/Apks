package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u0093\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002\u0094\u0001B3\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010!J\u0015\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\u0018J\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010!J\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b)\u0010(J#\u0010+\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b+\u0010,J9\u00104\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\n\u00100\u001a\u0006\u0012\u0002\b\u00030/2\u0006\u00102\u001a\u0002012\f\u00103\u001a\b\u0012\u0002\b\u0003\u0018\u00010/H\u0014¢\u0006\u0004\b4\u00105J#\u00107\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\n\u00106\u001a\u0006\u0012\u0002\b\u00030/H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0014¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020\u00132\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\u00020\u00132\u0006\u0010B\u001a\u00020E¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020\u00132\u0006\u0010B\u001a\u00020H¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u00020\u00132\u0006\u0010B\u001a\u00020K¢\u0006\u0004\bL\u0010MJ!\u0010O\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bO\u0010PJ!\u0010Q\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bQ\u0010PJ!\u0010R\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bR\u0010PJ!\u0010S\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bS\u0010PJ!\u0010T\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bT\u0010PJ\u000f\u0010U\u001a\u000201H\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020=H\u0002¢\u0006\u0004\bW\u0010XJ\u001f\u0010]\u001a\u00020\\2\u0006\u0010Y\u001a\u00020\u00112\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b]\u0010^J!\u0010`\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u0010_\u001a\u000201H\u0002¢\u0006\u0004\b`\u0010PJ\u0017\u0010a\u001a\u00020\u00132\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\ba\u0010bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010cR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010gR\u0018\u0010h\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0018\u0010q\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010\"\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010fR\u0018\u0010u\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010rR\u0016\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010fR\u0016\u0010v\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010tR\u0016\u0010 \u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010fR$\u0010x\u001a\u0004\u0018\u00010w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R%\u0010~\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010r\u001a\u0004\b\u007f\u0010(\"\u0005\b\u0080\u0001\u0010\u0015R8\u0010\u0082\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u000201\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R(\u0010\u0088\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0083\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008b\u0001\u001a\u00020\\8\u0006¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R5\u0010\u0091\u0001\u001a \u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\\0\u008f\u0001j\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\\`\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001¨\u0006\u0095\u0001"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Lcom/apple/android/music/common/U0;", "LHa/a;", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "LGa/a;", "mViewCtrl", "", "mIsLibrarySearchResult", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(LHa/b;LHa/c;LGa/a;ZLandroidx/lifecycle/C;)V", "", "currentSearchingTerm", "", "setCurrentSearchingTerm", "(Ljava/lang/String;)V", "isAddMusicMode", "setAddMusicMode", "(Z)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "appSearchResultsResponse", "addSocialItems", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V", "isFirstLoad", "()Z", "isSocialItemsAdded", "firstLoad", "setFirstLoad", "hasResults", "hasMoreItems", "getNextPageUrl", "()Ljava/lang/String;", "getCurrentPageUrl", "viewState", "buildModels", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/common/U0;)V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "model", "onModelUnbound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "item", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "itemsCount", "()I", "isItemTitleNull", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "uiItemPosition", "onSwipeAction", "putBackSwipedItem", "(I)V", "LHa/b;", "LHa/c;", "LGa/a;", "Z", "Landroidx/lifecycle/C;", "mAppSearchResultsResponse", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Lz9/f;", "mSearchSectionType", "Lz9/f;", "getMSearchSectionType", "()Lz9/f;", "setMSearchSectionType", "(Lz9/f;)V", "nextPageUrl", "Ljava/lang/String;", "socialItemsLimit", "I", "mCurrentlySearchingTerm", "socialItemOffset", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "mParentId", "getMParentId", "setMParentId", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "idsVisible", "playbackState", "Lcom/apple/android/music/player/a;", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "trackProgressListenerMap", "Ljava/util/HashMap;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchResultsEpoxyController extends com.airbnb.epoxy.Typed2EpoxyController<com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse, com.apple.android.music.common.U0> implements Ha.a {
    public static final int $stable = 8;
    public static final com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.a Companion = null;
    private static final int SEARCH_RESULTS_LIMIT = 38;
    private static final int SOCIAL_ITEMS_LIMIT = 100;
    private static final java.lang.String TAG = "SearchResultsEpoxyController";
    private final p398t8.c containerDownloadProgressListener;
    private java.util.Map<java.lang.String, java.lang.Integer> idsToIndex;
    private java.util.Map<java.lang.String, java.lang.Boolean> idsVisible;
    private N8.d impressionLogger;
    private boolean isAddMusicMode;
    private boolean isFirstLoad;
    private boolean isSocialItemsAdded;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse mAppSearchResultsResponse;
    private java.lang.String mCurrentlySearchingTerm;
    private final boolean mIsLibrarySearchResult;
    private java.lang.String mParentId;
    private final Ha.b mSearchItemClickListener;
    private final Ha.c mSearchPlaylistEditListener;
    public p515z9.f mSearchSectionType;
    private final Ga.a mViewCtrl;
    private java.lang.String nextPageUrl;
    private com.apple.android.music.player.C3882a playbackState;
    private int socialItemOffset;
    private int socialItemsLimit;
    private final java.util.HashMap<java.lang.String, p398t8.c> trackProgressListenerMap;
    private final androidx.lifecycle.C viewLifecycleOwner;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48970a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f48971b = null;

        static {
                com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.CACHED     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L19
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r3 = 2
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.b.f48970a = r0
                z9.f[] r0 = p515z9.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                z9.f r2 = p515z9.f.TOP_RESULTS     // Catch: java.lang.NoSuchFieldError -> L2a
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.b.f48971b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController f48972a;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48973a = null;

            static {
                    t8.d[] r0 = p398t8.d.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    t8.d r1 = p398t8.d.IDLE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    t8.d r1 = p398t8.d.REQUEST_RECEIVED     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    t8.d r1 = p398t8.d.START     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    t8.d r1 = p398t8.d.CANCEL     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    t8.d r1 = p398t8.d.ERROR     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    t8.d r1 = p398t8.d.COMPLETE     // Catch: java.lang.NoSuchFieldError -> L3d
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                    r2 = 6
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
                L3d:
                    com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.c.a.f48973a = r0
                    return
            }
        }

        public c(com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1) {
                r0 = this;
                r0.<init>()
                r0.f48972a = r1
                return
        }

        @Override // p398t8.c
        public final java.lang.String getIdForDownloadProgress() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float r1) {
                r0 = this;
                return
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b r5, p398t8.d r6) {
                r4 = this;
                java.lang.String r0 = "newState"
                kotlin.jvm.internal.l.g(r6, r0)
                com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getTAG$cp()
                if (r5 == 0) goto Ld
                r5.getId()
            Ld:
                if (r5 == 0) goto L104
                com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r4 = r4.f48972a
                java.util.Map r0 = r4.getIdsToIndex()
                r1 = 0
                if (r0 == 0) goto L23
                java.lang.String r2 = r5.getId()
                java.lang.Object r0 = r0.get(r2)
                java.lang.Integer r0 = (java.lang.Integer) r0
                goto L24
            L23:
                r0 = r1
            L24:
                if (r0 == 0) goto L3d
                int r0 = r0.intValue()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getMAppSearchResultsResponse$p(r4)
                if (r2 == 0) goto L3d
                java.util.List r2 = r2.getData()
                if (r2 == 0) goto L3d
                java.lang.Object r0 = r2.get(r0)
                r1 = r0
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            L3d:
                com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getTAG$cp()
                if (r1 == 0) goto L45
                r1.getId()
            L45:
                if (r1 == 0) goto L4a
                r1.getPersistentId()
            L4a:
                r6.toString()
                if (r1 == 0) goto L104
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
                if (r0 != 0) goto L67
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                java.lang.Long r2 = r1.getPersistentId()
                if (r2 == 0) goto L62
                long r2 = r2.longValue()
                goto L64
            L62:
                r2 = 0
            L64:
                r0.<init>(r2)
            L67:
                r1.setLibraryAttributes(r0)
                int[] r0 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.c.a.f48973a
                int r2 = r6.ordinal()
                r0 = r0[r2]
                r2 = 8
                r3 = 1
                switch(r0) {
                    case 1: goto Lf2;
                    case 2: goto Lf2;
                    case 3: goto Ld1;
                    case 4: goto Laa;
                    case 5: goto Laa;
                    case 6: goto L83;
                    default: goto L78;
                }
            L78:
                com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getTAG$cp()
                r5.getId()
                r6.toString()
                goto Lfb
            L83:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r1.getLibraryAttributes()
                if (r6 == 0) goto L8c
                r6.setDownloaded(r3)
            L8c:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r1.getLibraryAttributes()
                if (r6 == 0) goto L96
                r0 = 3
                r6.setActionButtonState(r0)
            L96:
                java.util.HashMap r6 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getTrackProgressListenerMap$p(r4)
                java.lang.String r5 = r5.getId()
                java.lang.Object r5 = r6.remove(r5)
                t8.c r5 = (p398t8.c) r5
                if (r5 == 0) goto Lfb
                com.apple.android.music.download.controller.a.u(r5)
                goto Lfb
            Laa:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r1.getLibraryAttributes()
                if (r6 == 0) goto Lb4
                r0 = 0
                r6.setDownloaded(r0)
            Lb4:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r1.getLibraryAttributes()
                if (r6 == 0) goto Lbd
                r6.setActionButtonState(r3)
            Lbd:
                java.util.HashMap r6 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getTrackProgressListenerMap$p(r4)
                java.lang.String r5 = r5.getId()
                java.lang.Object r5 = r6.remove(r5)
                t8.c r5 = (p398t8.c) r5
                if (r5 == 0) goto Lfb
                com.apple.android.music.download.controller.a.u(r5)
                goto Lfb
            Ld1:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Lda
                r5.setActionButtonState(r2)
            Lda:
                java.lang.String r5 = r1.getId()
                java.lang.Long r6 = r1.getPersistentId()
                if (r5 == 0) goto Lfb
                if (r6 == 0) goto Lfb
                long r0 = r6.longValue()
                t8.c r5 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getTrackDownloadProgressListener(r4, r5, r0)
                com.apple.android.music.download.controller.a.q(r5)
                goto Lfb
            Lf2:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Lfb
                r5.setActionButtonState(r2)
            Lfb:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getMAppSearchResultsResponse$p(r4)
                com.apple.android.music.common.U0 r6 = com.apple.android.music.common.U0.CACHED
                r4.setData(r5, r6)
            L104:
                return
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController f48975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f48976c;

        public d(com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1, java.lang.String r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f48974a = r2
                r0.f48975b = r1
                r0.f48976c = r3
                return
        }

        @Override // p398t8.c
        public final java.lang.String getIdForDownloadProgress() {
                r2 = this;
                long r0 = r2.f48976c
                java.lang.String r2 = java.lang.String.valueOf(r0)
                return r2
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float r4) {
                r3 = this;
                com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getTAG$cp()
                com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0 = r3.f48975b
                java.util.Map r1 = r0.getIdsToIndex()
                r2 = 0
                if (r1 == 0) goto L15
                java.lang.String r3 = r3.f48974a
                java.lang.Object r3 = r1.get(r3)
                java.lang.Integer r3 = (java.lang.Integer) r3
                goto L16
            L15:
                r3 = r2
            L16:
                if (r3 == 0) goto L2f
                int r3 = r3.intValue()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getMAppSearchResultsResponse$p(r0)
                if (r1 == 0) goto L2f
                java.util.List r1 = r1.getData()
                if (r1 == 0) goto L2f
                java.lang.Object r3 = r1.get(r3)
                r2 = r3
                com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            L2f:
                if (r2 == 0) goto L6d
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
                if (r3 == 0) goto L4d
                boolean r3 = r3.isDownloaded()
                r1 = 1
                if (r3 != r1) goto L4d
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
                if (r3 == 0) goto L64
                r4 = 0
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r3.setDownloadProgress(r4)
                goto L64
            L4d:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
                if (r3 == 0) goto L57
                r1 = 2
                r3.setActionButtonState(r1)
            L57:
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
                if (r3 == 0) goto L64
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r3.setDownloadProgress(r4)
            L64:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r3 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.access$getMAppSearchResultsResponse$p(r0)
                com.apple.android.music.common.U0 r4 = com.apple.android.music.common.U0.CACHED
                r0.setData(r3, r4)
            L6d:
                return
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b r1, p398t8.d r2) {
                r0 = this;
                return
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    static {
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController$a r0 = new com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController$a
            r0.<init>()
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.Companion = r0
            return
    }

    public SearchResultsEpoxyController(Ha.b r2, Ha.c r3, Ga.a r4, boolean r5, androidx.lifecycle.C r6) {
            r1 = this;
            java.lang.String r0 = "mViewCtrl"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.mSearchItemClickListener = r2
            r1.mSearchPlaylistEditListener = r3
            r1.mViewCtrl = r4
            r1.mIsLibrarySearchResult = r5
            r1.viewLifecycleOwner = r6
            r2 = 5
            r1.socialItemOffset = r2
            r2 = 1
            r1.isFirstLoad = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.idsToIndex = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.idsVisible = r2
            com.apple.android.music.player.a r2 = com.apple.android.music.player.C3882a.f46318g
            r1.playbackState = r2
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController$c r2 = new com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController$c
            r2.<init>(r1)
            r1.containerDownloadProgressListener = r2
            java.util.HashMap r2 = new java.util.HashMap
            r3 = 10
            r2.<init>(r3)
            r1.trackProgressListenerMap = r2
            return
    }

    public static /* synthetic */ boolean a(com.airbnb.epoxy.AbstractC3245w r0, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1, int r2, android.view.View r3) {
            boolean r0 = onModelBound$lambda$21(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse access$getMAppSearchResultsResponse$p(com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0) {
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.mAppSearchResultsResponse
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.TAG
            return r0
    }

    public static final /* synthetic */ p398t8.c access$getTrackDownloadProgressListener(com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0, java.lang.String r1, long r2) {
            t8.c r0 = r0.getTrackDownloadProgressListener(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.util.HashMap access$getTrackProgressListenerMap$p(com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0) {
            java.util.HashMap<java.lang.String, t8.c> r0 = r0.trackProgressListenerMap
            return r0
    }

    public static /* synthetic */ void b(android.view.View r0) {
            buildModels$lambda$18$lambda$9$lambda$6(r0)
            return
    }

    private static final void buildModels$lambda$18$lambda$17(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r2, Fa.n r3, Fa.c r4, int r5) {
            com.apple.android.music.common.views.TintableImageView r3 = r4.n()
            com.apple.android.music.search.fragments.viewpager.C r0 = new com.apple.android.music.search.fragments.viewpager.C
            r0.<init>()
            r3.setOnClickListener(r0)
            com.apple.android.music.common.views.CustomCheckBox r3 = r4.d()
            com.apple.android.music.search.fragments.viewpager.D r0 = new com.apple.android.music.search.fragments.viewpager.D
            r0.<init>(r5, r1, r2)
            r3.setOnCheckedChangeListener(r0)
            android.widget.ImageView r3 = r4.i()
            com.apple.android.music.search.fragments.viewpager.E r4 = new com.apple.android.music.search.fragments.viewpager.E
            r0 = 0
            r4.<init>(r2, r1, r5, r0)
            r3.setOnClickListener(r4)
            return
    }

    private static final void buildModels$lambda$18$lambda$17$lambda$14(android.view.View r0) {
            return
    }

    private static final void buildModels$lambda$18$lambda$17$lambda$15(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r2, int r3, android.widget.CompoundButton r4, boolean r5) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.getTitle()
            r1.getId()
            r1.getPersistentId()
            if (r5 == 0) goto L18
            Ha.c r2 = r2.mSearchPlaylistEditListener
            if (r2 == 0) goto L1f
            r2.C0(r1, r3)
            return
        L18:
            Ha.c r2 = r2.mSearchPlaylistEditListener
            if (r2 == 0) goto L1f
            r2.U0(r1)
        L1f:
            return
    }

    private static final void buildModels$lambda$18$lambda$17$lambda$16(com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            Ga.a r1 = r1.mViewCtrl
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.q(r2, r4, r3, r0)
            return
    }

    private static final void buildModels$lambda$18$lambda$9(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r3, Fa.g r4, Fa.c r5, int r6) {
            com.apple.android.music.common.views.TintableImageView r4 = r5.n()
            com.apple.android.music.search.fragments.viewpager.w r0 = new com.apple.android.music.search.fragments.viewpager.w
            r1 = 0
            r0.<init>(r1)
            r4.setOnClickListener(r0)
            com.apple.android.music.common.views.CustomCheckBox r4 = r5.d()
            com.apple.android.music.search.fragments.viewpager.x r0 = new com.apple.android.music.search.fragments.viewpager.x
            r0.<init>(r6, r2, r3)
            r4.setOnCheckedChangeListener(r0)
            android.widget.ImageView r4 = r5.i()
            com.apple.android.music.search.fragments.viewpager.y r5 = new com.apple.android.music.search.fragments.viewpager.y
            r5.<init>(r6, r2, r3)
            r4.setOnClickListener(r5)
            return
    }

    private static final void buildModels$lambda$18$lambda$9$lambda$6(android.view.View r0) {
            return
    }

    private static final void buildModels$lambda$18$lambda$9$lambda$7(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r2, int r3, android.widget.CompoundButton r4, boolean r5) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.getTitle()
            r1.getId()
            r1.getPersistentId()
            if (r5 == 0) goto L18
            Ha.c r2 = r2.mSearchPlaylistEditListener
            if (r2 == 0) goto L1f
            r2.C0(r1, r3)
            return
        L18:
            Ha.c r2 = r2.mSearchPlaylistEditListener
            if (r2 == 0) goto L1f
            r2.U0(r1)
        L1f:
            return
    }

    private static final void buildModels$lambda$18$lambda$9$lambda$8(com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            Ga.a r1 = r1.mViewCtrl
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.q(r2, r4, r3, r0)
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1, Fa.g r2, Fa.c r3, int r4) {
            buildModels$lambda$18$lambda$9(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void d(com.airbnb.epoxy.AbstractC3245w r0, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1, int r2, android.view.View r3) {
            onModelBound$lambda$19(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            buildModels$lambda$18$lambda$9$lambda$8(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1, int r2, android.widget.CompoundButton r3, boolean r4) {
            buildModels$lambda$18$lambda$9$lambda$7(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void g(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1, Fa.n r2, Fa.c r3, int r4) {
            buildModels$lambda$18$lambda$17(r0, r1, r2, r3, r4)
            return
    }

    private final p398t8.c getTrackDownloadProgressListener(java.lang.String r2, long r3) {
            r1 = this;
            java.util.HashMap<java.lang.String, t8.c> r0 = r1.trackProgressListenerMap
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L14
            java.util.HashMap<java.lang.String, t8.c> r1 = r1.trackProgressListenerMap
            java.lang.Object r1 = r1.get(r2)
            kotlin.jvm.internal.l.d(r1)
            t8.c r1 = (p398t8.c) r1
            return r1
        L14:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController$d r0 = new com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController$d
            r0.<init>(r1, r2, r3)
            java.util.HashMap<java.lang.String, t8.c> r1 = r1.trackProgressListenerMap
            r1.put(r2, r0)
            return r0
    }

    public static /* synthetic */ void h(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1, int r2, android.widget.CompoundButton r3, boolean r4) {
            buildModels$lambda$18$lambda$17$lambda$15(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void i(android.view.View r0) {
            buildModels$lambda$18$lambda$17$lambda$14(r0)
            return
    }

    private final boolean isItemTitleNull(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            int r1 = r2.getContentType()
            r0 = 15
            if (r1 == r0) goto Le
            java.lang.String r1 = r2.getTitle()
            if (r1 == 0) goto L28
        Le:
            int r1 = r2.getContentType()
            if (r1 != r0) goto L2a
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
            if (r1 == 0) goto L25
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r1 = r1.getEditorialNotes()
            if (r1 == 0) goto L25
            java.lang.String r1 = r1.getName()
            goto L26
        L25:
            r1 = 0
        L26:
            if (r1 != 0) goto L2a
        L28:
            r1 = 1
            return r1
        L2a:
            r1 = 0
            return r1
    }

    private final int itemsCount() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.mAppSearchResultsResponse
            if (r0 == 0) goto Lf
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto Lf
            int r0 = r0.size()
            return r0
        Lf:
            r0 = 0
            return r0
    }

    public static /* synthetic */ void j(com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            buildModels$lambda$18$lambda$17$lambda$16(r0, r1, r2, r3)
            return
    }

    private static final void onModelBound$lambda$19(com.airbnb.epoxy.AbstractC3245w r3, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r4, int r5, android.view.View r6) {
            boolean r0 = r3 instanceof Fa.n
            r1 = 0
            if (r0 == 0) goto L12
            Ga.a r0 = r4.mViewCtrl
            r2 = r3
            Fa.n r2 = (Fa.n) r2
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f4200x
            kotlin.jvm.internal.l.d(r6)
            r0.j(r2, r6, r5, r1)
        L12:
            boolean r0 = r3 instanceof Fa.g
            if (r0 == 0) goto L32
            Fa.g r3 = (Fa.g) r3
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f4171x
            boolean r0 = r4.mIsLibrarySearchResult
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r3.setFromLibrary(r0)
            Ha.b r0 = r4.mSearchItemClickListener
            if (r0 == 0) goto L2a
            r0.o(r3)
        L2a:
            Ga.a r4 = r4.mViewCtrl
            kotlin.jvm.internal.l.d(r6)
            r4.j(r3, r6, r5, r1)
        L32:
            return
    }

    private static final boolean onModelBound$lambda$21(com.airbnb.epoxy.AbstractC3245w r3, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r4, int r5, android.view.View r6) {
            boolean r0 = r3 instanceof Fa.n
            r1 = 0
            if (r0 == 0) goto L12
            Ga.a r0 = r4.mViewCtrl
            r2 = r3
            Fa.n r2 = (Fa.n) r2
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f4200x
            kotlin.jvm.internal.l.d(r6)
            r0.q(r2, r6, r5, r1)
        L12:
            boolean r0 = r3 instanceof Fa.g
            if (r0 == 0) goto L22
            Fa.g r3 = (Fa.g) r3
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f4171x
            Ga.a r4 = r4.mViewCtrl
            kotlin.jvm.internal.l.d(r6)
            r4.q(r3, r6, r5, r1)
        L22:
            r3 = 1
            return r3
    }

    private final void onSwipeAction(com.apple.android.music.mediaapi.models.MediaEntity r6, int r7) {
            r5 = this;
            if (r6 == 0) goto L5
            r6.getTitle()
        L5:
            if (r6 == 0) goto La
            r6.getId()
        La:
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r5.idsToIndex
            r1 = 0
            if (r0 == 0) goto L1e
            if (r6 == 0) goto L16
            java.lang.String r2 = r6.getId()
            goto L17
        L16:
            r2 = r1
        L17:
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L1f
        L1e:
            r0 = r1
        L1f:
            if (r0 == 0) goto L36
            int r0 = r0.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r5.mAppSearchResultsResponse
            if (r2 == 0) goto L36
            java.util.List r2 = r2.getData()
            if (r2 == 0) goto L36
            java.lang.Object r0 = r2.get(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            goto L37
        L36:
            r0 = r1
        L37:
            r5.putBackSwipedItem(r7)
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            if (r7 == 0) goto La4
            com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
            boolean r7 = r7.isReady()
            r2 = 1
            if (r7 != r2) goto La4
            Ga.a r7 = r5.mViewCtrl
            r7.getClass()
            r2 = 0
            if (r0 == 0) goto L5c
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r0.getLibraryAttributes()
            if (r3 == 0) goto L5c
            boolean r3 = r3.getInMyLibrary()
            goto L5d
        L5c:
            r3 = r2
        L5d:
            if (r3 == 0) goto L8a
            com.apple.android.music.common.activity.BaseActivity r3 = r7.K()
            if (r0 == 0) goto L6a
            com.apple.android.music.model.CollectionItemView r4 = r0.toCollectionItemView(r1)
            goto L6b
        L6a:
            r4 = r1
        L6b:
            com.apple.android.music.metrics.b.O(r3, r4)
            com.apple.android.music.common.activity.BaseActivity r7 = r7.K()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.l.f(r7, r3)
            if (r0 == 0) goto L7d
            com.apple.android.music.model.CollectionItemView r1 = r0.toCollectionItemView(r1)
        L7d:
            java.lang.String r3 = "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem"
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.model.BaseContentItem r1 = (com.apple.android.music.model.BaseContentItem) r1
            r3 = 28
            com.apple.android.music.download.controller.a.d(r7, r1, r2, r3)
            goto L93
        L8a:
            if (r0 == 0) goto L90
            com.apple.android.music.model.CollectionItemView r1 = r0.toCollectionItemView(r1)
        L90:
            r7.w0(r1)
        L93:
            if (r6 == 0) goto L9c
            int r6 = r6.getContentType()
            com.apple.android.music.search.fragments.viewpager.F.a.n(r0, r6)
        L9c:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r6 = r5.mAppSearchResultsResponse
            com.apple.android.music.common.U0 r7 = com.apple.android.music.common.U0.CACHED
            r5.setData(r6, r7)
            return
        La4:
            Ha.b r5 = r5.mSearchItemClickListener
            if (r5 == 0) goto Lab
            r5.c0()
        Lab:
            return
    }

    private final void putBackSwipedItem(int r2) {
            r1 = this;
            com.airbnb.epoxy.s r0 = r1.getAdapter()
            int r0 = r0.l
            r1.isBuildingModels()
            r1.hasPendingModelBuild()
            if (r2 < 0) goto L25
            com.airbnb.epoxy.s r0 = r1.getAdapter()
            int r0 = r0.l
            if (r2 >= r0) goto L25
            boolean r0 = r1.isBuildingModels()
            if (r0 != 0) goto L25
            boolean r0 = r1.hasPendingModelBuild()
            if (r0 != 0) goto L25
            r1.notifyModelChanged(r2)
        L25:
            return
    }

    public final void addSocialItems(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r4) {
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            r0 = 1
            r3.isSocialItemsAdded = r0
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            r1 = 100
            if (r0 == 0) goto L18
            int r2 = r0.getSearchSocialResultLimit()
            if (r2 <= 0) goto L18
            int r1 = r0.getSearchSocialResultLimit()
        L18:
            r3.socialItemsLimit = r1
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
            r3.setData(r4, r0)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r9, com.apple.android.music.common.U0 r10) {
            r8 = this;
            r0 = 1
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r8.mAppSearchResultsResponse
            if (r1 == 0) goto Le
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto Le
            r1.size()
        Le:
            z9.f r1 = r8.getMSearchSectionType()
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r10)
            if (r10 != 0) goto L1c
            r1 = -1
            goto L24
        L1c:
            int[] r1 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.b.f48970a
            int r2 = r10.ordinal()
            r1 = r1[r2]
        L24:
            r2 = 0
            r3 = 2
            if (r1 == r0) goto L7d
            if (r1 == r3) goto L2e
            java.util.Objects.toString(r10)
            return
        L2e:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r10 = r8.mAppSearchResultsResponse
            if (r10 == 0) goto L70
            if (r9 == 0) goto L3a
            java.util.List r10 = r9.getData()
            if (r10 != 0) goto L3c
        L3a:
            bi.x r10 = p042bi.x.f36258a
        L3c:
            r1 = r10
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L60
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r8.mAppSearchResultsResponse
            if (r1 == 0) goto L60
            java.util.List r4 = r1.getData()
            if (r4 == 0) goto L5c
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r10 = p042bi.v.u0(r10, r4)
            java.util.List r10 = p042bi.v.U(r10)
            goto L5d
        L5c:
            r10 = r2
        L5d:
            r1.setData(r10)
        L60:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r10 = r8.mAppSearchResultsResponse
            if (r10 == 0) goto L72
            if (r9 == 0) goto L6b
            java.lang.String r1 = r9.getNext()
            goto L6c
        L6b:
            r1 = r2
        L6c:
            r10.setNext(r1)
            goto L72
        L70:
            r8.mAppSearchResultsResponse = r9
        L72:
            if (r9 == 0) goto L79
            java.lang.String r9 = r9.getNext()
            goto L7a
        L79:
            r9 = r2
        L7a:
            r8.nextPageUrl = r9
            goto L7f
        L7d:
            r8.mAppSearchResultsResponse = r9
        L7f:
            z9.f r9 = r8.getMSearchSectionType()
            r9.getClass()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = r8.mAppSearchResultsResponse
            if (r9 == 0) goto L8f
            java.util.List r9 = r9.getData()
            goto L90
        L8f:
            r9 = r2
        L90:
            z9.f r10 = r8.getMSearchSectionType()
            z9.f r1 = p515z9.f.TOP_RESULTS
            if (r10 != r1) goto Ldf
            boolean r10 = r8.isAddMusicMode
            if (r10 == 0) goto Ldf
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = r8.mAppSearchResultsResponse
            if (r9 == 0) goto Lde
            java.util.List r9 = r9.getData()
            if (r9 == 0) goto Lde
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r9.iterator()
        Lb1:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto Ldc
            java.lang.Object r1 = r9.next()
            r4 = r1
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            int r5 = r4.getContentType()
            r6 = 4
            if (r5 == r6) goto Ld8
            int r5 = r4.getContentType()
            r6 = 3
            if (r5 == r6) goto Ld8
            int r5 = r4.getContentType()
            if (r5 == r0) goto Ld8
            int r4 = r4.getContentType()
            if (r4 != r3) goto Lb1
        Ld8:
            r10.add(r1)
            goto Lb1
        Ldc:
            r9 = r10
            goto Ldf
        Lde:
            r9 = r2
        Ldf:
            if (r9 == 0) goto L2ce
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            r10 = 0
            r1 = r10
        Le9:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L2ce
            java.lang.Object r3 = r9.next()
            int r4 = r1 + 1
            if (r1 < 0) goto L2ca
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            if (r3 == 0) goto L100
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r3.getAttributes()
            goto L101
        L100:
            r5 = r2
        L101:
            if (r5 == 0) goto L2c7
            boolean r5 = r8.isItemTitleNull(r3)
            if (r5 != 0) goto L2c7
            java.lang.String r5 = r3.getId()
            if (r5 == 0) goto L11a
            java.util.Map<java.lang.String, java.lang.Integer> r6 = r8.idsToIndex
            if (r6 == 0) goto L11a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            r6.put(r5, r7)
        L11a:
            z9.f r5 = r8.getMSearchSectionType()
            int[] r6 = com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.b.f48971b
            int r5 = r5.ordinal()
            r5 = r6[r5]
            r6 = 0
            if (r5 != r0) goto L200
            Fa.g r5 = new Fa.g
            r5.<init>(r3)
            androidx.lifecycle.C r7 = r8.viewLifecycleOwner
            r5.l = r7
            Ha.c r7 = r8.mSearchPlaylistEditListener
            if (r7 == 0) goto L145
            java.lang.Boolean r7 = r7.isItemInSession(r3)
            if (r7 == 0) goto L145
            boolean r7 = r7.booleanValue()
            r5.t()
            r5.f4165Q = r7
        L145:
            com.apple.android.music.mediaapi.models.internals.Meta r7 = r3.getMeta()
            if (r7 == 0) goto L15e
            java.util.List r7 = r7.getSnippets()
            if (r7 == 0) goto L15e
            java.lang.Object r7 = p042bi.v.d0(r7)
            com.apple.android.music.mediaapi.models.internals.Snippet r7 = (com.apple.android.music.mediaapi.models.internals.Snippet) r7
            if (r7 == 0) goto L15e
            java.lang.String r7 = r7.getText()
            goto L15f
        L15e:
            r7 = r2
        L15f:
            r5.f4169W = r7
            boolean r7 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r3)
            r5.f4168V = r7
            boolean r7 = r8.isAddMusicMode
            r5.f4163L = r7
            com.apple.android.music.player.a r7 = r8.playbackState
            boolean r7 = r7.c(r3)
            r5.t()
            r5.f4170X = r7
            boolean r7 = r3.isAvailable()
            if (r7 == 0) goto L1a3
            Ha.c r7 = r8.mSearchPlaylistEditListener
            if (r7 == 0) goto L185
            boolean r7 = r7.Y0(r3)
            goto L186
        L185:
            r7 = r10
        L186:
            r7 = r7 ^ r0
            r5.f4164M = r7
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r3.getLibraryAttributes()
            if (r7 == 0) goto L19f
            com.apple.android.music.download.controller.a r7 = com.apple.android.music.download.controller.a.f43025a
            r7.getClass()
            int r7 = com.apple.android.music.download.controller.a.i(r3)
            r3.getTitle()
            r5.O(r7)
            goto L1a9
        L19f:
            r5.O(r10)
            goto L1a9
        L1a3:
            r3.getTitle()
            r5.O(r10)
        L1a9:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r3.getLibraryAttributes()
            if (r7 == 0) goto L1c3
            boolean r7 = r7.isDownloaded()
            if (r7 != r0) goto L1c3
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r3.getAttributes()
            if (r7 == 0) goto L1d8
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r7.setDownloadProgress(r6)
            goto L1d8
        L1c3:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r3.getAttributes()
            if (r6 == 0) goto L1d8
            java.lang.Float r6 = r6.getDownloadProgress()
            if (r6 == 0) goto L1d8
            float r6 = r6.floatValue()
            r5.t()
            r5.f4166T = r6
        L1d8:
            androidx.car.app.m r6 = new androidx.car.app.m
            r6.<init>(r3, r8)
            r5.t()
            r5.f4173Y = r6
            java.lang.String r3 = r3.getId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            r5.p(r1)
            r8.addInternal(r5)
            r5.e(r8)
            goto L2c7
        L200:
            Fa.n r5 = new Fa.n
            r5.<init>()
            r5.f4200x = r3
            java.lang.String r7 = r3.getId()
            r5.f4201y = r7
            androidx.lifecycle.C r7 = r8.viewLifecycleOwner
            r5.l = r7
            boolean r7 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r3)
            r5.f4197T = r7
            Ha.c r7 = r8.mSearchPlaylistEditListener
            if (r7 == 0) goto L22a
            java.lang.Boolean r7 = r7.isItemInSession(r3)
            if (r7 == 0) goto L22a
            boolean r7 = r7.booleanValue()
            r5.t()
            r5.f4195M = r7
        L22a:
            boolean r7 = r8.isAddMusicMode
            r5.f4194L = r7
            com.apple.android.music.player.a r7 = r8.playbackState
            boolean r7 = r7.c(r3)
            r5.t()
            r5.f4199V = r7
            boolean r7 = r3.isAvailable()
            if (r7 == 0) goto L26a
            Ha.c r7 = r8.mSearchPlaylistEditListener
            if (r7 == 0) goto L248
            boolean r7 = r7.Y0(r3)
            goto L249
        L248:
            r7 = r10
        L249:
            r7 = r7 ^ r0
            r5.f4198U = r7
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r3.getLibraryAttributes()
            if (r7 == 0) goto L264
            com.apple.android.music.download.controller.a r7 = com.apple.android.music.download.controller.a.f43025a
            r7.getClass()
            int r7 = com.apple.android.music.download.controller.a.i(r3)
            r3.getTitle()
            r5.t()
            r5.f4193H = r7
            goto L272
        L264:
            r5.t()
            r5.f4193H = r10
            goto L272
        L26a:
            r3.getTitle()
            r5.t()
            r5.f4193H = r10
        L272:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r3.getLibraryAttributes()
            if (r7 == 0) goto L28c
            boolean r7 = r7.isDownloaded()
            if (r7 != r0) goto L28c
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r3.getAttributes()
            if (r7 == 0) goto L2a1
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r7.setDownloadProgress(r6)
            goto L2a1
        L28c:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r3.getAttributes()
            if (r6 == 0) goto L2a1
            java.lang.Float r6 = r6.getDownloadProgress()
            if (r6 == 0) goto L2a1
            float r6 = r6.floatValue()
            r5.t()
            r5.f4196Q = r6
        L2a1:
            com.apple.android.music.search.fragments.viewpager.B r6 = new com.apple.android.music.search.fragments.viewpager.B
            r6.<init>(r3, r8)
            r5.t()
            r5.f4202W = r6
            java.lang.String r3 = r3.getId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            r5.p(r1)
            r8.addInternal(r5)
            r5.e(r8)
        L2c7:
            r1 = r4
            goto Le9
        L2ca:
            p042bi.o.z()
            throw r2
        L2ce:
            return
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1, com.apple.android.music.common.U0 r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r1
            com.apple.android.music.common.U0 r2 = (com.apple.android.music.common.U0) r2
            r0.buildModels2(r1, r2)
            return
    }

    public final p398t8.c getContainerDownloadProgressListener() {
            r0 = this;
            t8.c r0 = r0.containerDownloadProgressListener
            return r0
    }

    public final java.lang.String getCurrentPageUrl() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.mAppSearchResultsResponse
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getHref()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Integer> getIdsToIndex() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r0.idsToIndex
            return r0
    }

    public final N8.d getImpressionLogger() {
            r0 = this;
            N8.d r0 = r0.impressionLogger
            return r0
    }

    public final java.lang.String getMParentId() {
            r0 = this;
            java.lang.String r0 = r0.mParentId
            return r0
    }

    public final p515z9.f getMSearchSectionType() {
            r0 = this;
            z9.f r0 = r0.mSearchSectionType
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "mSearchSectionType"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final java.lang.String getNextPageUrl() {
            r0 = this;
            java.lang.String r0 = r0.nextPageUrl
            return r0
    }

    public final boolean hasMoreItems() {
            r3 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L11
            int r1 = r0.getSearchResultsLimit()
            if (r1 <= 0) goto L11
            int r0 = r0.getSearchResultsLimit()
            goto L13
        L11:
            r0 = 38
        L13:
            java.lang.String r1 = r3.nextPageUrl
            if (r1 == 0) goto L2e
            if (r1 == 0) goto L2e
            int r1 = r1.length()
            if (r1 != 0) goto L20
            goto L2e
        L20:
            int r1 = r3.itemsCount()
            int r2 = r3.socialItemsLimit
            int r0 = r0 + r2
            int r3 = r3.socialItemOffset
            int r0 = r0 + r3
            if (r1 >= r0) goto L2e
            r3 = 1
            return r3
        L2e:
            r3 = 0
            return r3
    }

    public final boolean hasResults() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.mAppSearchResultsResponse
            if (r1 == 0) goto L9
            java.util.List r1 = r1.getData()
            goto La
        L9:
            r1 = 0
        La:
            java.util.Collection r1 = (java.util.Collection) r1
            r0 = 1
            if (r1 == 0) goto L18
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L16
            goto L18
        L16:
            r1 = 0
            goto L19
        L18:
            r1 = r0
        L19:
            r1 = r1 ^ r0
            return r1
    }

    public final boolean isFirstLoad() {
            r0 = this;
            boolean r0 = r0.isFirstLoad
            return r0
    }

    public final boolean isSocialItemsAdded() {
            r0 = this;
            boolean r0 = r0.isSocialItemsAdded
            return r0
    }

    @Override // Ha.a
    public void onAddToLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
            r0.onSwipeAction(r1, r2)
            return
    }

    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.idsToIndex
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String r3 = r3.f3287a
            java.lang.Object r3 = r0.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            goto L14
        L13:
            r3 = r1
        L14:
            if (r3 == 0) goto L2b
            int r3 = r3.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r2.mAppSearchResultsResponse
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L2b
            java.lang.Object r3 = r0.get(r3)
            r1 = r3
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L2b:
            if (r1 == 0) goto L34
            Ha.b r2 = r2.mSearchItemClickListener
            if (r2 == 0) goto L34
            r2.Y(r1)
        L34:
            return
    }

    @Override // Ha.a
    public void onAddToQueueItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r1 = this;
            if (r2 == 0) goto L5
            r2.getTitle()
        L5:
            if (r2 == 0) goto Ld
            Ga.a r0 = r1.mViewCtrl
            r0.X(r2)
            goto L14
        Ld:
            Ha.b r2 = r1.mSearchItemClickListener
            if (r2 == 0) goto L14
            r2.c0()
        L14:
            r1.putBackSwipedItem(r3)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onAttachedToRecyclerView(r2)
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            boolean r2 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r2 == 0) goto L13
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            goto L14
        L13:
            r1 = 0
        L14:
            if (r1 == 0) goto L19
            r2 = 1
            r1.f33095b0 = r2
        L19:
            return
    }

    @Override // Ha.a
    public void onDeleteFromLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r5, int r6) {
            r4 = this;
            if (r5 == 0) goto L5
            r5.getTitle()
        L5:
            if (r5 == 0) goto La
            r5.getId()
        La:
            if (r5 == 0) goto Lf
            r5.getPersistentId()
        Lf:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L2f
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L2f
            Ga.a r0 = r4.mViewCtrl
            boolean r1 = r0.f41691H
            if (r5 != 0) goto L25
            goto L36
        L25:
            r2 = 0
            r3 = 0
            com.apple.android.music.model.CollectionItemView r5 = r5.toCollectionItemView(r2, r3)
            r0.v0(r5, r1)
            goto L36
        L2f:
            Ha.b r5 = r4.mSearchItemClickListener
            if (r5 == 0) goto L36
            r5.c0()
        L36:
            r4.putBackSwipedItem(r6)
            return
    }

    @Override // Ha.a
    public void onDownloadItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
            r0.onSwipeAction(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(com.airbnb.epoxy.J r17, com.airbnb.epoxy.AbstractC3245w<?> r18, int r19, com.airbnb.epoxy.AbstractC3245w<?> r20) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            java.lang.String r4 = "holder"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "boundModel"
            kotlin.jvm.internal.l.g(r2, r4)
            com.apple.android.music.search.fragments.viewpager.z r4 = new com.apple.android.music.search.fragments.viewpager.z
            r5 = 0
            r4.<init>(r3, r5, r2, r0)
            android.view.View r1 = r1.f33215a
            r1.setOnClickListener(r4)
            com.apple.android.music.search.fragments.viewpager.A r4 = new com.apple.android.music.search.fragments.viewpager.A
            r4.<init>(r3, r5, r2, r0)
            r1.setOnLongClickListener(r4)
            boolean r1 = r2 instanceof Fa.n
            if (r1 == 0) goto L2f
            r1 = r2
            Fa.n r1 = (Fa.n) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f4200x
            goto L30
        L2f:
            r1 = 0
        L30:
            boolean r5 = r2 instanceof Fa.g
            if (r5 == 0) goto L39
            r1 = r2
            Fa.g r1 = (Fa.g) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f4171x
        L39:
            if (r1 == 0) goto L4a
            java.lang.String r2 = r1.getId()
            if (r2 == 0) goto L4a
            java.util.Map<java.lang.String, java.lang.Boolean> r5 = r0.idsVisible
            if (r5 == 0) goto L4a
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r5.put(r2, r6)
        L4a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 1
            r5.<init>(r6)
            if (r1 == 0) goto L5c
            java.lang.String r6 = r1.getId()
            goto L5d
        L5c:
            r6 = 0
        L5d:
            boolean r7 = r0.mIsLibrarySearchResult
            java.lang.String r8 = ""
            java.lang.String r9 = "libraryItem"
            if (r7 == 0) goto L69
            r7 = r9
            r10 = r7
            r11 = r10
            goto Lab
        L69:
            if (r1 == 0) goto L74
            int r7 = r1.getContentType()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto L75
        L74:
            r7 = 0
        L75:
            if (r7 == 0) goto L85
            int r7 = r7.intValue()
            N8.c$c r10 = N8.c.Companion
            r10.getClass()
            java.lang.String r7 = N8.c.C0128c.a(r7)
            goto L86
        L85:
            r7 = 0
        L86:
            if (r1 == 0) goto L8d
            java.lang.String r10 = r1.getTitle()
            goto L8e
        L8d:
            r10 = 0
        L8e:
            if (r1 == 0) goto Laa
            com.apple.android.music.mediaapi.models.internals.Meta r11 = r1.getMeta()
            if (r11 == 0) goto Laa
            java.util.List r11 = r11.getSnippets()
            if (r11 == 0) goto Laa
            java.lang.Object r11 = p042bi.v.d0(r11)
            com.apple.android.music.mediaapi.models.internals.Snippet r11 = (com.apple.android.music.mediaapi.models.internals.Snippet) r11
            if (r11 == 0) goto Laa
            java.lang.String r11 = r11.getText()
            if (r11 != 0) goto Lab
        Laa:
            r11 = r8
        Lab:
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            boolean r13 = r0.mIsLibrarySearchResult
            java.lang.String r14 = "playType"
            java.lang.String r15 = "artistName"
            java.lang.String r4 = "name"
            r18 = r1
            java.lang.String r1 = "lyricSnippet"
            r20 = r8
            r8 = 0
            if (r13 != 0) goto L10d
            if (r18 == 0) goto Ld6
            com.apple.android.music.mediaapi.models.internals.Meta r9 = r18.getMeta()
            if (r9 == 0) goto Ld6
            java.util.List r9 = r9.getSnippets()
            if (r9 == 0) goto Ld6
            java.lang.Object r9 = p042bi.v.e0(r8, r9)
            com.apple.android.music.mediaapi.models.internals.Snippet r9 = (com.apple.android.music.mediaapi.models.internals.Snippet) r9
            goto Ld7
        Ld6:
            r9 = 0
        Ld7:
            if (r9 == 0) goto Ldf
            java.lang.String r9 = r9.getText()
            if (r9 != 0) goto Le1
        Ldf:
            r9 = r20
        Le1:
            r12.put(r1, r9)
            if (r18 == 0) goto Lec
            java.lang.String r1 = r18.getTitle()
            if (r1 != 0) goto Lee
        Lec:
            r1 = r20
        Lee:
            r12.put(r4, r1)
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            java.lang.String r1 = N8.c.C0128c.b(r18)
            if (r1 != 0) goto Lfe
            r1 = r20
        Lfe:
            r12.put(r15, r1)
            boolean r1 = N8.c.C0128c.c(r18)
            if (r1 == 0) goto L124
            java.lang.String r1 = "trackSelection"
            r12.put(r14, r1)
            goto L124
        L10d:
            r12.put(r1, r9)
            r12.put(r4, r9)
            r12.put(r15, r9)
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            boolean r1 = N8.c.C0128c.c(r18)
            if (r1 == 0) goto L124
            r12.put(r14, r9)
        L124:
            N8.c r1 = new N8.c
            r1.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r1.f13212a = r6
            r1.f13213b = r8
            java.lang.String r4 = "ContentListItem"
            r1.f13214c = r4
            r4 = 0
            r1.f13215d = r4
            r1.f13216e = r3
            r1.f13217f = r2
            r1.f13218g = r4
            r1.f13220i = r12
            r1.f13221j = r4
            r1.f13224n = r10
            r1.f13225o = r7
            r1.f13222k = r5
            r1.f13226p = r4
            r1.f13227q = r11
            r1.f13228r = r8
            r1.f13229s = r8
            r1.l = r4
            r1.f13223m = r4
            r1.f13219h = r4
            r1.f13230t = r4
            boolean r2 = r0.mIsLibrarySearchResult
            r1.f13231u = r2
            N8.d r2 = r0.impressionLogger
            if (r2 == 0) goto L166
            java.lang.String r0 = r0.mParentId
            r2.h(r1, r0)
        L166:
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onModelUnbound(com.airbnb.epoxy.J r4, com.airbnb.epoxy.AbstractC3245w<?> r5) {
            r3 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r5 instanceof Fa.n
            r1 = 0
            if (r0 == 0) goto L15
            r0 = r5
            Fa.n r0 = (Fa.n) r0
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f4200x
            goto L16
        L15:
            r0 = r1
        L16:
            boolean r2 = r5 instanceof Fa.g
            if (r2 == 0) goto L1f
            r0 = r5
            Fa.g r0 = (Fa.g) r0
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f4171x
        L1f:
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L31
            java.util.Map<java.lang.String, java.lang.Boolean> r2 = r3.idsVisible
            if (r2 == 0) goto L31
            java.lang.Object r0 = r2.remove(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L31:
            android.view.View r0 = r4.f33215a
            r0.setOnClickListener(r1)
            super.onModelUnbound(r4, r5)
            return
    }

    public final void onPersistentIdUpdated(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r5, r0)
            r5.getId()
            r5.getPersistentId()
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r4.idsToIndex
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.String r5 = r5.getId()
            java.lang.Object r5 = r0.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L1c
        L1b:
            r5 = r1
        L1c:
            if (r5 == 0) goto L33
            int r5 = r5.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r4.mAppSearchResultsResponse
            if (r0 == 0) goto L33
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L33
            java.lang.Object r5 = r0.get(r5)
            r1 = r5
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L33:
            if (r1 == 0) goto L6b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            if (r5 != 0) goto L4d
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r5 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r0 = r1.getPersistentId()
            if (r0 == 0) goto L48
            long r2 = r0.longValue()
            goto L4a
        L48:
            r2 = 0
        L4a:
            r5.<init>(r2)
        L4d:
            java.lang.Long r0 = r1.getPersistentId()
            if (r0 == 0) goto L5a
            long r2 = r0.longValue()
            r5.setPersistentId(r2)
        L5a:
            r0 = 1
            r5.setInMyLibrary(r0)
            r5.setActionButtonState(r0)
            r1.setLibraryAttributes(r5)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r4.mAppSearchResultsResponse
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.CACHED
            r4.setData(r5, r0)
        L6b:
            return
    }

    @Override // Ha.a
    public void onPlayNextItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r1 = this;
            if (r2 == 0) goto L5
            r2.getTitle()
        L5:
            if (r2 == 0) goto La
            r2.getId()
        La:
            if (r2 == 0) goto Lf
            r2.getPersistentId()
        Lf:
            if (r2 == 0) goto L17
            Ga.a r0 = r1.mViewCtrl
            r0.d0(r2)
            goto L1e
        L17:
            Ha.b r2 = r1.mSearchItemClickListener
            if (r2 == 0) goto L1e
            r2.c0()
        L1e:
            r1.putBackSwipedItem(r3)
            return
    }

    public final void onRemoveFromLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r7) {
            r6 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r7, r0)
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r6.idsToIndex
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String r2 = r7.f3287a
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 == 0) goto L2b
            int r0 = r0.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r6.mAppSearchResultsResponse
            if (r2 == 0) goto L2b
            java.util.List r2 = r2.getData()
            if (r2 == 0) goto L2b
            java.lang.Object r0 = r2.get(r0)
            r1 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L2b:
            if (r1 == 0) goto L6b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            r2 = 1
            if (r0 == 0) goto L37
            r0.setInMyLibrary(r2)
        L37:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            if (r0 == 0) goto L40
            r0.setDownloaded(r2)
        L40:
            java.lang.Long r0 = r1.getPersistentId()
            if (r0 != 0) goto L47
            goto L5a
        L47:
            long r2 = r0.longValue()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L5a
            long r2 = r7.f3288b
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 == 0) goto L5a
            r1.setPersistentId(r2)
        L5a:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r1.getLibraryAttributes()
            if (r7 == 0) goto L64
            r0 = 0
            r7.setActionButtonState(r0)
        L64:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r7 = r6.mAppSearchResultsResponse
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.CACHED
            r6.setData(r7, r0)
        L6b:
            return
    }

    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r5) {
            r4 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r4.idsToIndex
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String r5 = r5.f3287a
            java.lang.Object r5 = r0.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L14
        L13:
            r5 = r1
        L14:
            if (r5 == 0) goto L2b
            int r5 = r5.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r4.mAppSearchResultsResponse
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L2b
            java.lang.Object r5 = r0.get(r5)
            r1 = r5
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L2b:
            if (r1 == 0) goto L55
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            r0 = 0
            if (r5 == 0) goto L37
            r5.setInMyLibrary(r0)
        L37:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            if (r5 == 0) goto L40
            r5.setDownloaded(r0)
        L40:
            r2 = 0
            r1.setPersistentId(r2)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            if (r5 == 0) goto L4e
            r5.setActionButtonState(r0)
        L4e:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r4.mAppSearchResultsResponse
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.CACHED
            r4.setData(r5, r0)
        L55:
            return
    }

    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.idsToIndex
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String r3 = r3.f3287a
            java.lang.Object r3 = r0.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            goto L14
        L13:
            r3 = r1
        L14:
            if (r3 == 0) goto L2b
            int r3 = r3.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r2.mAppSearchResultsResponse
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L2b
            java.lang.Object r3 = r0.get(r3)
            r1 = r3
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L2b:
            if (r1 == 0) goto L48
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r1.getLibraryAttributes()
            if (r3 == 0) goto L37
            r0 = 0
            r3.setDownloaded(r0)
        L37:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r1.getLibraryAttributes()
            if (r3 == 0) goto L41
            r0 = 1
            r3.setActionButtonState(r0)
        L41:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r3 = r2.mAppSearchResultsResponse
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.CACHED
            r2.setData(r3, r0)
        L48:
            return
    }

    public final void setAddMusicMode(boolean r1) {
            r0 = this;
            r0.isAddMusicMode = r1
            return
    }

    public final void setCurrentSearchingTerm(java.lang.String r1) {
            r0 = this;
            r0.mCurrentlySearchingTerm = r1
            return
    }

    public final void setFirstLoad(boolean r1) {
            r0 = this;
            r0.isFirstLoad = r1
            return
    }

    public final void setIdsToIndex(java.util.Map<java.lang.String, java.lang.Integer> r1) {
            r0 = this;
            r0.idsToIndex = r1
            return
    }

    public final void setImpressionLogger(N8.d r1) {
            r0 = this;
            r0.impressionLogger = r1
            return
    }

    public final void setMParentId(java.lang.String r1) {
            r0 = this;
            r0.mParentId = r1
            return
    }

    public final void setMSearchSectionType(p515z9.f r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.mSearchSectionType = r2
            return
    }

    public final void setPlaybackState(com.apple.android.music.player.C3882a r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.player.a r0 = r1.playbackState
            r1.playbackState = r2
            boolean r2 = r2.e(r0)
            if (r2 == 0) goto L19
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r1.mAppSearchResultsResponse
            if (r2 != 0) goto L14
            goto L19
        L14:
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.CACHED
            r1.setData(r2, r0)
        L19:
            return
    }
}
