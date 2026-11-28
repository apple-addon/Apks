package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000  \u00012\u00020\u0001:\u0002¡\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u0013\u0010\u000fJ\u001b\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u0014\u0010\u000fJ\u001b\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u0015\u0010\u000fJ?\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b¢\u0006\u0004\b!\u0010\u000fJ\r\u0010\"\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u001e¢\u0006\u0004\b(\u0010#J\u000f\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b,\u0010#J\r\u0010-\u001a\u00020\u001e¢\u0006\u0004\b-\u0010#J\u0011\u0010.\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b.\u0010\u0012J\u001d\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b2\u00101J\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\r052\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b8\u00101J0\u0010=\u001a\b\u0012\u0004\u0012\u00020\r052\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001092\b\u0010<\u001a\u0004\u0018\u00010;H\u0082@¢\u0006\u0004\b=\u0010>J\u001d\u0010?\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b?\u00101J&\u0010A\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001092\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\r09H\u0082@¢\u0006\u0004\bA\u0010BR\"\u0010C\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020I0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010[\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010+\"\u0004\b^\u0010_R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010`R\u0016\u0010\u001d\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010DR$\u0010b\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010h\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010`\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010l\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010`\u001a\u0004\bl\u0010i\"\u0004\bm\u0010kR$\u0010o\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010w\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010VR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020x0/8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u00101R\u0016\u0010}\u001a\u00020|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R&\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180\u007f8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R-\u0010\u0087\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0081\u0001\u001a\u0005\b\u0086\u0001\u00101R-\u0010\u008a\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0088\u0001\u0010\u0081\u0001\u001a\u0005\b\u0089\u0001\u00101R-\u0010\u008d\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u0081\u0001\u001a\u0005\b\u008c\u0001\u00101R-\u0010\u0090\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008e\u0001\u0010\u0081\u0001\u001a\u0005\b\u008f\u0001\u00101R%\u0010\u0091\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R%\u0010\u0093\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0092\u0001R%\u0010\u0094\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R%\u0010\u0095\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0092\u0001R&\u0010\u0096\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010`\u001a\u0005\b\u0096\u0001\u0010i\"\u0005\b\u0097\u0001\u0010kR&\u0010\u0098\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010`\u001a\u0005\b\u0098\u0001\u0010i\"\u0005\b\u0099\u0001\u0010kR&\u0010\u009a\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010`\u001a\u0005\b\u009a\u0001\u0010i\"\u0005\b\u009b\u0001\u0010kR&\u0010\u009c\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010`\u001a\u0005\b\u009c\u0001\u0010i\"\u0005\b\u009d\u0001\u0010kR&\u0010\u009e\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010`\u001a\u0005\b\u009e\u0001\u0010i\"\u0005\b\u009f\u0001\u0010k¨\u0006¢\u0001"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Landroidx/lifecycle/H;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getLikedTracksResult", "()Landroidx/lifecycle/H;", "LJ9/a;", "getEditPlaylistSession", "()LJ9/a;", "getRecentlyPlayedTracksResult", "getSuggestedTracksResult", "getReplayTracksResult", "", "pid", "", "isLibraryContext", "Landroid/os/Bundle;", "extra", "existingEntity", "parentPid", "", "setArgs", "(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V", "createEditSessionForPlaylist", "saveSuggestedItemsImpressions", "()V", "", "progress", "updatePreviewPlayProgress", "(F)V", "refreshTrackModels", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "reloadFromCloudServiceEvent", "updateLibrarySectionsEmptyStatus", "getExistingPlaylistSession", "Landroidx/lifecycle/MutableLiveData;", "getSuggestedSongsForPlaylist", "()Landroidx/lifecycle/MutableLiveData;", "getRecentlyPlayedTracks", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "recentlyPlayedResponse", "", "processRecentlyPlayedResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/List;", "getRecentReplayedTracks", "", "data", "", "latestYear", "getLatestReplayMixPlaylist", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserFavoriteTracks", "entities", "queryEntitiesFromServer", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "persistentId", "J", "getPersistentId", "()J", "setPersistentId", "(J)V", "", "playlistItemId", "Ljava/lang/String;", "getPlaylistItemId", "()Ljava/lang/String;", "setPlaylistItemId", "(Ljava/lang/String;)V", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "itemPreviewed", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemPreviewed", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setItemPreviewed", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "suggestionsDataImpressions", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestionsDataImpressions", "setSuggestionsDataImpressions", "(Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;)V", "Z", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "setFilterByEntity", "(LF9/a;)V", "isShowOfflineContentOnly", "()Z", "setShowOfflineContentOnly", "(Z)V", "isAddItemToPlaylist", "setAddItemToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "getItemToAddToPlaylist", "()Lcom/apple/android/music/model/CollectionItemView;", "setItemToAddToPlaylist", "(Lcom/apple/android/music/model/CollectionItemView;)V", "playlistSession", "LJ9/a;", "existingPlaylist", "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "getErrorLiveData", "Lw9/a;", "mediaApi", "Lw9/a;", "Landroidx/lifecycle/MediatorLiveData;", "mEditSessionForPlaylistLiveData$delegate", "Lai/k;", "getMEditSessionForPlaylistLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "mEditSessionForPlaylistLiveData", "mTrackSuggestionsResult$delegate", "getMTrackSuggestionsResult", "mTrackSuggestionsResult", "mLikedTracksResult$delegate", "getMLikedTracksResult", "mLikedTracksResult", "mRecentlyPlayedTracksResult$delegate", "getMRecentlyPlayedTracksResult", "mRecentlyPlayedTracksResult", "mReplayTracksResult$delegate", "getMReplayTracksResult", "mReplayTracksResult", "suggestedTracksResult", "Landroidx/lifecycle/H;", "likedTracksResult", "recentlyPlayedResult", "replayTracksResult", "isArtistSectionEmpty", "setArtistSectionEmpty", "isAlbumsSectionEmpty", "setAlbumsSectionEmpty", "isSongsSectionEmpty", "setSongsSectionEmpty", "isPlaylistSectionEmpty", "setPlaylistSectionEmpty", "isRecentlyAddedSectionEmpty", "setRecentlyAddedSectionEmpty", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMusicSuggestionsViewModel extends com.apple.android.music.common.BaseViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.a Companion = null;
    private static final java.lang.String TAG = null;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> errorLiveData;
    private com.apple.android.music.mediaapi.models.MediaEntity existingPlaylist;
    private F9.a filterByEntity;
    private boolean isAddItemToPlaylist;
    private boolean isAlbumsSectionEmpty;
    private boolean isArtistSectionEmpty;
    private boolean isLibraryContext;
    private boolean isPlaylistSectionEmpty;
    private boolean isRecentlyAddedSectionEmpty;
    private boolean isShowOfflineContentOnly;
    private boolean isSongsSectionEmpty;
    private com.apple.android.music.mediaapi.models.MediaEntity itemPreviewed;
    private com.apple.android.music.model.CollectionItemView itemToAddToPlaylist;
    private final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> likedTracksResult;
    private final p020ai.k mEditSessionForPlaylistLiveData$delegate;
    private final p020ai.k mLikedTracksResult$delegate;
    private final p020ai.k mRecentlyPlayedTracksResult$delegate;
    private final p020ai.k mReplayTracksResult$delegate;
    private final p020ai.k mTrackSuggestionsResult$delegate;
    private p455w9.InterfaceC6589a mediaApi;
    private long parentPid;
    private long persistentId;
    private java.lang.String playlistItemId;
    private J9.a playlistSession;
    private final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> recentlyPlayedResult;
    private final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> replayTracksResult;
    private final java.util.Set<java.lang.String> selectedItemIds;
    private final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> suggestedTracksResult;
    private com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData suggestionsDataImpressions;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel", f = "AddMusicSuggestionsViewModel.kt", l = {314}, m = "getLatestReplayMixPlaylist")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel f39349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39350c;

        public b(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.b> r2) {
                r0 = this;
                r0.f39349b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39348a = r2
                int r2 = r1.f39350c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39350c = r2
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r1.f39349b
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getLatestReplayMixPlaylist(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getRecentReplayedTracks$1", f = "AddMusicSuggestionsViewModel.kt", l = {286, 290}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.lifecycle.MutableLiveData f39351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel f39353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f39354d;

        public c(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1, java.util.Map<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.c> r3) {
                r0 = this;
                r0.f39353c = r1
                r0.f39354d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$c r2 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$c
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r1.f39353c
                java.lang.Object r1 = r1.f39354d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$c r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39352b
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r5.f39353c
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                androidx.lifecycle.MutableLiveData r5 = r5.f39351a
                p020ai.r.b(r6)
                goto L63
            L14:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1c:
                p020ai.r.b(r6)
                goto L32
            L20:
                p020ai.r.b(r6)
                w9.a r6 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getMediaApi$p(r2)
                r5.f39352b = r4
                java.lang.Object r1 = r5.f39354d
                java.lang.Object r6 = r6.j(r1, r5)
                if (r6 != r0) goto L32
                goto L61
            L32:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
                if (r6 == 0) goto L6c
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r6.getData()
                if (r1 == 0) goto L6c
                int r1 = r1.length
                if (r1 != 0) goto L43
                goto L6c
            L43:
                androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getMReplayTracksResult(r2)
                com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r6.getData()
                com.apple.android.music.mediaapi.models.internals.Meta r6 = r6.getMeta()
                if (r6 == 0) goto L56
                java.lang.Integer r6 = r6.getLatestYear()
                goto L57
            L56:
                r6 = 0
            L57:
                r5.f39351a = r1
                r5.f39352b = r3
                java.lang.Object r6 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getLatestReplayMixPlaylist(r2, r4, r6, r5)
                if (r6 != r0) goto L62
            L61:
                return r0
            L62:
                r5 = r1
            L63:
                java.util.Collection r6 = (java.util.Collection) r6
                java.util.ArrayList r6 = p042bi.v.O0(r6)
                r5.postValue(r6)
            L6c:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getRecentlyPlayedTracks$1", f = "AddMusicSuggestionsViewModel.kt", l = {252}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel f39356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f39357c;

        public d(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1, java.util.Map<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.d> r3) {
                r0 = this;
                r0.f39356b = r1
                r0.f39357c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$d r2 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$d
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r1.f39356b
                java.lang.Object r1 = r1.f39357c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$d r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39355a
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r4.f39356b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L29
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                w9.a r5 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getMediaApi$p(r2)
                r4.f39355a = r3
                java.lang.Object r1 = r4.f39357c
                java.lang.Object r5 = r5.k(r1, r4)
                if (r5 != r0) goto L29
                return r0
            L29:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                if (r5 == 0) goto L47
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getTAG$cp()
                java.util.List r4 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$processRecentlyPlayedResponse(r2, r5)
                java.util.Collection r4 = (java.util.Collection) r4
                boolean r5 = r4.isEmpty()
                if (r5 != 0) goto L47
                androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getMRecentlyPlayedTracksResult(r2)
                java.util.ArrayList r4 = p042bi.v.O0(r4)
                r5.postValue(r4)
            L47:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getSuggestedSongsForPlaylist$1", f = "AddMusicSuggestionsViewModel.kt", l = {205}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ jk.B f39359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel f39360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.util.LinkedHashMap f39361d;

        public e(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1, java.util.LinkedHashMap r2, jk.B r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f39359b = r3
                r0.f39360c = r1
                r0.f39361d = r2
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$e r3 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$e
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r2.f39360c
                java.util.LinkedHashMap r1 = r2.f39361d
                jk.B r2 = r2.f39359b
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$e r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39358a
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r4.f39360c
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L2b
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                jk.B r5 = r4.f39359b
                w9.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getMediaApi$p(r2)
                r4.f39358a = r3
                java.util.LinkedHashMap r3 = r4.f39361d
                java.lang.Object r5 = r1.p(r3, r5, r4)
                if (r5 != r0) goto L2b
                return r0
            L2b:
                com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse) r5
                if (r5 == 0) goto L5a
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = r5.getSuggestedEntities()
                if (r4 == 0) goto L5a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = r5.getSuggestedEntities()
                androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getMTrackSuggestionsResult(r2)
                if (r4 == 0) goto L4d
                com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
                if (r4 == 0) goto L4d
                java.util.ArrayList r4 = p042bi.n.p0(r4)
                goto L4e
            L4d:
                r4 = 0
            L4e:
                r5.postValue(r4)
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r4 = r2.getSuggestionsDataImpressions()
                if (r4 == 0) goto L5a
                r4.clearSuggestionsData()
            L5a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getUserFavoriteTracks$2", f = "AddMusicSuggestionsViewModel.kt", l = {340, 355}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N6.f.a f39363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel f39364c;

        public g(N6.f.a r1, com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.g> r3) {
                r0 = this;
                r0.f39363b = r1
                r0.f39364c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$g r2 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$g
                N6.f$a r0 = r1.f39363b
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = r1.f39364c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$g r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f39362a
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r8.f39364c
                N6.f$a r3 = r8.f39363b
                r4 = 0
                r5 = 1
                r6 = 2
                if (r1 == 0) goto L22
                if (r1 == r5) goto L1e
                if (r1 != r6) goto L16
                p020ai.r.b(r9)
                goto Lb7
            L16:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1e:
                p020ai.r.b(r9)
                goto L4f
            L22:
                p020ai.r.b(r9)
                com.apple.android.medialibrary.library.MediaLibrary r9 = com.apple.android.medialibrary.library.a.d0()
                if (r9 != 0) goto L3b
                N6.l r8 = r3.f13176a
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r9 = r8.f13206a
                if (r9 == 0) goto L36
                r9.deallocate()
                r8.f13206a = r4
            L36:
                r3.f13176a = r4
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L3b:
                N6.f r1 = new N6.f
                r1.<init>(r3)
                com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
                zh.m r9 = r9.g(r1)
                r8.f39362a = r5
                java.lang.Object r9 = com.apple.android.music.utils.P0.a(r9, r8)
                if (r9 != r0) goto L4f
                goto Lb6
            L4f:
                java.lang.String r1 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r9, r1)
                com.apple.android.medialibrary.results.l r9 = (com.apple.android.medialibrary.results.l) r9
                com.apple.android.music.mediaapi.repository.MediaApiPage r1 = new com.apple.android.music.mediaapi.repository.MediaApiPage
                r5 = 0
                r7 = 20
                r1.<init>(r5, r7)
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = C9.G.p(r9, r5, r1, r6)
                r9.release()
                N6.l r9 = r3.f13176a
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r5 = r9.f13206a
                if (r5 == 0) goto L70
                r5.deallocate()
                r9.f13206a = r4
            L70:
                r3.f13176a = r4
                if (r1 == 0) goto Lc6
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r1.getData()
                if (r9 == 0) goto Lc6
                int r9 = r9.length
                if (r9 != 0) goto L81
                goto Lc6
            L81:
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r1.getData()
                if (r9 == 0) goto L8e
                int r9 = r9.length
                java.lang.Integer r3 = new java.lang.Integer
                r3.<init>(r9)
                goto L8f
            L8e:
                r3 = r4
            L8f:
                kotlin.jvm.internal.l.d(r3)
                int r9 = r3.intValue()
                r3 = 4
                if (r9 <= r3) goto Lc6
                androidx.lifecycle.MutableLiveData r9 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getMLikedTracksResult(r2)
                com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r1.getData()
                if (r3 == 0) goto La7
                java.util.ArrayList r4 = p042bi.n.p0(r3)
            La7:
                r9.postValue(r4)
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r1.getData()
                r8.f39362a = r6
                java.lang.Object r9 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$queryEntitiesFromServer(r2, r9, r8)
                if (r9 != r0) goto Lb7
            Lb6:
                return r0
            Lb7:
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r9
                if (r9 == 0) goto Lc6
                androidx.lifecycle.MutableLiveData r8 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getMLikedTracksResult(r2)
                java.util.ArrayList r9 = p042bi.n.p0(r9)
                r8.postValue(r9)
            Lc6:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel", f = "AddMusicSuggestionsViewModel.kt", l = {367}, m = "queryEntitiesFromServer")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel f39366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39367c;

        public h(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.h> r2) {
                r0 = this;
                r0.f39366b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39365a = r2
                int r2 = r1.f39367c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39367c = r2
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r1.f39366b
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$queryEntitiesFromServer(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$saveSuggestedItemsImpressions$1", f = "AddMusicSuggestionsViewModel.kt", l = {235}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel f39369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.LinkedHashMap f39370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ jk.B f39371d;

        public i(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1, java.util.LinkedHashMap r2, jk.B r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f39369b = r1
                r0.f39370c = r2
                r0.f39371d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$i r3 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$i
                java.util.LinkedHashMap r0 = r2.f39370c
                jk.B r1 = r2.f39371d
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r2.f39369b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$i r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39368a
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r4.f39369b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L2b
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                w9.a r5 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getMediaApi$p(r2)
                r4.f39368a = r3
                java.util.LinkedHashMap r1 = r4.f39370c
                jk.B r3 = r4.f39371d
                java.lang.Object r5 = r5.p(r1, r3, r4)
                if (r5 != r0) goto L2b
                return r0
            L2b:
                com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse) r5
                if (r5 == 0) goto L3b
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r4 = r2.getSuggestionsDataImpressions()
                if (r4 == 0) goto L3b
                r4.clearSuggestionsData()
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$updateLibrarySectionsEmptyStatus$2", f = "AddMusicSuggestionsViewModel.kt", l = {413, 414, 415, 416, 417}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel f39372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel f39374c;

        public k(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.k> r2) {
                r0 = this;
                r0.f39374c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$k r1 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$k
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r0.f39374c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$k r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f39373b
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r9.f39374c
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 0
                r8 = 1
                if (r1 == 0) goto L40
                if (r1 == r8) goto L3a
                if (r1 == r6) goto L34
                if (r1 == r5) goto L2e
                if (r1 == r4) goto L27
                if (r1 != r3) goto L1f
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r9 = r9.f39372a
                p020ai.r.b(r10)
                goto Lbf
            L1f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L27:
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = r9.f39372a
                p020ai.r.b(r10)
                goto La6
            L2e:
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = r9.f39372a
                p020ai.r.b(r10)
                goto L8b
            L34:
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = r9.f39372a
                p020ai.r.b(r10)
                goto L70
            L3a:
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = r9.f39372a
                p020ai.r.b(r10)
                goto L55
            L40:
                p020ai.r.b(r10)
                com.apple.android.music.library.model.LibrarySections r10 = com.apple.android.music.library.model.LibrarySections.ARTISTS
                zh.m r10 = com.apple.android.music.library.model.LibraryQueryHelper.isEntityEmpty(r10, r7, r8, r8, r8)
                r9.f39372a = r2
                r9.f39373b = r8
                java.lang.Object r10 = com.apple.android.music.utils.P0.a(r10, r9)
                if (r10 != r0) goto L54
                goto Lbd
            L54:
                r1 = r2
            L55:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                r1.setArtistSectionEmpty(r10)
                com.apple.android.music.library.model.LibrarySections r10 = com.apple.android.music.library.model.LibrarySections.ALBUMS
                zh.m r10 = com.apple.android.music.library.model.LibraryQueryHelper.isEntityEmpty(r10, r7, r8, r8, r8)
                r9.f39372a = r2
                r9.f39373b = r6
                java.lang.Object r10 = com.apple.android.music.utils.P0.a(r10, r9)
                if (r10 != r0) goto L6f
                goto Lbd
            L6f:
                r1 = r2
            L70:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                r1.setAlbumsSectionEmpty(r10)
                com.apple.android.music.library.model.LibrarySections r10 = com.apple.android.music.library.model.LibrarySections.SONGS
                zh.m r10 = com.apple.android.music.library.model.LibraryQueryHelper.isEntityEmpty(r10, r7, r8, r8, r8)
                r9.f39372a = r2
                r9.f39373b = r5
                java.lang.Object r10 = com.apple.android.music.utils.P0.a(r10, r9)
                if (r10 != r0) goto L8a
                goto Lbd
            L8a:
                r1 = r2
            L8b:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                r1.setSongsSectionEmpty(r10)
                com.apple.android.music.library.model.LibrarySections r10 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
                zh.m r10 = com.apple.android.music.library.model.LibraryQueryHelper.isEntityEmpty(r10, r7, r7, r8, r8)
                r9.f39372a = r2
                r9.f39373b = r4
                java.lang.Object r10 = com.apple.android.music.utils.P0.a(r10, r9)
                if (r10 != r0) goto La5
                goto Lbd
            La5:
                r1 = r2
            La6:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                r1.setPlaylistSectionEmpty(r10)
                zh.m r10 = com.apple.android.music.library.model.LibraryQueryHelper.isRecentlyAddedEmpty()
                r9.f39372a = r2
                r9.f39373b = r3
                java.lang.Object r10 = com.apple.android.music.utils.P0.a(r10, r9)
                if (r10 != r0) goto Lbe
            Lbd:
                return r0
            Lbe:
                r9 = r2
            Lbf:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                r9.setRecentlyAddedSectionEmpty(r10)
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.access$getTAG$cp()
                r2.isArtistSectionEmpty()
                r2.isAlbumsSectionEmpty()
                r2.isSongsSectionEmpty()
                r2.isPlaylistSectionEmpty()
                r2.isRecentlyAddedSectionEmpty()
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.Companion = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel> r1 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.i()
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.TAG = r0
            return
    }

    public AddMusicSuggestionsViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
            r1 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>(r2, r3, r4, r5)
            java.lang.String r2 = ""
            r1.playlistItemId = r2
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.selectedItemIds = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.errorLiveData = r2
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r2 = r2.getMediaApiWithHTTPCache()
            r1.mediaApi = r2
            Q7.f r2 = new Q7.f
            r3 = 3
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.mEditSessionForPlaylistLiveData$delegate = r2
            cb.F r2 = new cb.F
            r3 = 1
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.mTrackSuggestionsResult$delegate = r2
            com.apple.android.music.collection.mediaapi.viewmodel.c r2 = new com.apple.android.music.collection.mediaapi.viewmodel.c
            r3 = 0
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.mLikedTracksResult$delegate = r2
            com.apple.android.music.collection.mediaapi.viewmodel.d r2 = new com.apple.android.music.collection.mediaapi.viewmodel.d
            r3 = 0
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.mRecentlyPlayedTracksResult$delegate = r2
            Ba.k0 r2 = new Ba.k0
            r3 = 2
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.mReplayTracksResult$delegate = r2
            androidx.lifecycle.MediatorLiveData r2 = r1.getMEditSessionForPlaylistLiveData()
            bi.d r3 = new bi.d
            r4 = 1
            r3.<init>(r1, r4)
            androidx.lifecycle.MediatorLiveData r2 = androidx.lifecycle.Transformations.b(r2, r3)
            r1.suggestedTracksResult = r2
            androidx.lifecycle.MediatorLiveData r2 = r1.getMEditSessionForPlaylistLiveData()
            M0.s r3 = new M0.s
            r4 = 5
            r3.<init>(r1, r4)
            androidx.lifecycle.MediatorLiveData r2 = androidx.lifecycle.Transformations.b(r2, r3)
            r1.likedTracksResult = r2
            androidx.lifecycle.MutableLiveData r2 = r1.getMReplayTracksResult()
            Y9.i r3 = new Y9.i
            r4 = 3
            r3.<init>(r1, r4)
            androidx.lifecycle.MediatorLiveData r2 = androidx.lifecycle.Transformations.b(r2, r3)
            r1.recentlyPlayedResult = r2
            androidx.lifecycle.MediatorLiveData r2 = r1.getMEditSessionForPlaylistLiveData()
            Sb.N2 r3 = new Sb.N2
            r4 = 4
            r3.<init>(r1, r4)
            androidx.lifecycle.MediatorLiveData r2 = androidx.lifecycle.Transformations.b(r2, r3)
            r1.replayTracksResult = r2
            return
    }

    public static final /* synthetic */ java.lang.Object access$getLatestReplayMixPlaylist(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity[] r1, java.lang.Integer r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.getLatestReplayMixPlaylist(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMLikedTracksResult(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMLikedTracksResult()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMRecentlyPlayedTracksResult(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMRecentlyPlayedTracksResult()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMReplayTracksResult(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMReplayTracksResult()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMTrackSuggestionsResult(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMTrackSuggestionsResult()
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi$p(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0) {
            w9.a r0 = r0.mediaApi
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ java.util.List access$processRecentlyPlayedResponse(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            java.util.List r0 = r0.processRecentlyPlayedResponse(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryEntitiesFromServer(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity[] r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.queryEntitiesFromServer(r1, r2)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.H b(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, java.lang.Boolean r1) {
            androidx.lifecycle.H r0 = suggestedTracksResult$lambda$5(r0, r1)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData c() {
            androidx.lifecycle.MutableLiveData r0 = mReplayTracksResult_delegate$lambda$4()
            return r0
    }

    private static final kotlin.Unit createEditSessionForPlaylist$lambda$9(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r10, androidx.lifecycle.H r11, com.apple.android.music.mediaapi.repository.MediaApiResponse r12) {
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            if (r12 == 0) goto L55
            if (r8 == 0) goto L55
            r0 = r8
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 == 0) goto L55
            I9.d r0 = new I9.d
            J9.a$b r1 = J9.a.b.EXISTING
            Nj.L0 r2 = Gj.p.c()
            Xj.c r3 = Nj.Y.f13596a
            Oj.e r3 = Uj.q.f22955a
            Oj.e r3 = r3.z0()
            ei.e r2 = ei.e.a.C0675a.c(r2, r3)
            Uj.d r2 = Nj.H.a(r2)
            long r4 = r10.persistentId
            r6 = 0
            r7 = 0
            r9 = 48
            r3 = r12
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            r10.playlistSession = r0
            androidx.lifecycle.MediatorLiveData r12 = r10.getMEditSessionForPlaylistLiveData()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r12.postValue(r0)
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r3.getData()
            if (r12 == 0) goto L51
            java.lang.Object r12 = p042bi.n.S(r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            if (r12 == 0) goto L51
            java.lang.String r12 = r12.getId()
            goto L52
        L51:
            r12 = 0
        L52:
            r10.playlistItemId = r12
            goto L66
        L55:
            r3 = r12
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> r12 = r10.errorLiveData
            com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITHOUT_RETRY
            r12.postValue(r0)
            androidx.lifecycle.MediatorLiveData r12 = r10.getMEditSessionForPlaylistLiveData()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r12.postValue(r0)
        L66:
            if (r3 == 0) goto L76
            boolean r12 = r3.isCommandCompleted()
            r0 = 1
            if (r12 != r0) goto L76
            androidx.lifecycle.MediatorLiveData r10 = r10.getMEditSessionForPlaylistLiveData()
            r10.removeSource(r11)
        L76:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData d() {
            androidx.lifecycle.MutableLiveData r0 = mRecentlyPlayedTracksResult_delegate$lambda$3()
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.H e(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, java.lang.Boolean r1) {
            androidx.lifecycle.H r0 = replayTracksResult$lambda$8(r0, r1)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MediatorLiveData f() {
            androidx.lifecycle.MediatorLiveData r0 = mEditSessionForPlaylistLiveData_delegate$lambda$0()
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData g() {
            androidx.lifecycle.MutableLiveData r0 = mTrackSuggestionsResult_delegate$lambda$1()
            return r0
    }

    private final J9.a getExistingPlaylistSession() {
            r0 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            J9.a r0 = r0.f37876H
            return r0
    }

    private final java.lang.Object getLatestReplayMixPlaylist(com.apple.android.music.mediaapi.models.MediaEntity[] r10, java.lang.Integer r11, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>> r12) {
            r9 = this;
            boolean r0 = r12 instanceof com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.b
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$b r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.b) r0
            int r1 = r0.f39350c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39350c = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$b r0 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$b
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.f39348a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39350c
            bi.x r3 = p042bi.x.f36258a
            r4 = 1
            java.lang.String r5 = "tracks"
            r6 = 0
            r7 = 0
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            p020ai.r.b(r12)
            goto Lab
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            p020ai.r.b(r12)
            if (r10 == 0) goto Lda
            int r12 = r10.length
            if (r12 != 0) goto L40
            goto Lda
        L40:
            int r12 = r10.length
            int r12 = r12 - r4
        L42:
            r2 = -1
            if (r2 >= r12) goto L79
            r2 = r10[r12]
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r2.getAttributes()
            if (r8 == 0) goto L52
            java.lang.Integer r8 = r8.getYear()
            goto L53
        L52:
            r8 = r7
        L53:
            boolean r8 = kotlin.jvm.internal.l.c(r8, r11)
            if (r8 == 0) goto L76
            java.util.Map r10 = r2.getRelationships()
            if (r10 == 0) goto L79
            java.lang.String r11 = "playlist"
            java.lang.Object r10 = r10.get(r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10
            if (r10 == 0) goto L79
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getEntities()
            if (r10 == 0) goto L79
            java.lang.Object r10 = p042bi.n.W(r6, r10)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            goto L7a
        L76:
            int r12 = r12 + (-1)
            goto L42
        L79:
            r10 = r7
        L7a:
            if (r10 == 0) goto Lda
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "extend[songs]"
            java.lang.String r2 = "preview"
            r11.<init>(r12, r2)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r2 = "include"
            r12.<init>(r2, r5)
            kotlin.Pair[] r11 = new kotlin.Pair[]{r11, r12}
            java.util.Map r11 = p042bi.H.s(r11)
            java.lang.String r10 = r10.getId()
            if (r10 == 0) goto Lae
            w9.a r9 = r9.mediaApi
            com.apple.android.music.mediaapi.models.Type r12 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r12 = r12.getType()
            r0.f39350c = r4
            java.lang.Object r12 = r9.b0(r0, r12, r10, r11)
            if (r12 != r1) goto Lab
            return r1
        Lab:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
            goto Laf
        Lae:
            r12 = r7
        Laf:
            if (r12 == 0) goto Lbe
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r12.getData()
            if (r9 == 0) goto Lbe
            java.lang.Object r9 = p042bi.n.W(r6, r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            goto Lbf
        Lbe:
            r9 = r7
        Lbf:
            if (r9 == 0) goto Lce
            java.util.Map r9 = r9.getRelationships()
            if (r9 == 0) goto Lce
            java.lang.Object r9 = r9.get(r5)
            r7 = r9
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
        Lce:
            if (r7 == 0) goto Lda
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r7.getEntities()
            if (r9 == 0) goto Lda
            java.util.List r3 = p042bi.n.m0(r9)
        Lda:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r9 = p042bi.v.P0(r3)
            java.util.Collections.shuffle(r9)
            return r9
    }

    private final androidx.lifecycle.MediatorLiveData<java.lang.Boolean> getMEditSessionForPlaylistLiveData() {
            r0 = this;
            ai.k r0 = r0.mEditSessionForPlaylistLiveData$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MediatorLiveData r0 = (androidx.lifecycle.MediatorLiveData) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getMLikedTracksResult() {
            r0 = this;
            ai.k r0 = r0.mLikedTracksResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getMRecentlyPlayedTracksResult() {
            r0 = this;
            ai.k r0 = r0.mRecentlyPlayedTracksResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getMReplayTracksResult() {
            r0 = this;
            ai.k r0 = r0.mReplayTracksResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getMTrackSuggestionsResult() {
            r0 = this;
            ai.k r0 = r0.mTrackSuggestionsResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getRecentReplayedTracks() {
            r5 = this;
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "fields[music-summaries]"
            java.lang.String r2 = "year,period"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "period"
            java.lang.String r3 = "year"
            r1.<init>(r2, r3)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1}
            java.util.Map r0 = p042bi.H.s(r0)
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$c r3 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$c
            r4 = 0
            r3.<init>(r5, r0, r4)
            r0 = 2
            Nj.C1699g.c(r1, r2, r4, r3, r0)
            androidx.lifecycle.MutableLiveData r5 = r5.getMReplayTracksResult()
            return r5
    }

    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getRecentlyPlayedTracks() {
            r6 = this;
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "limit"
            java.lang.String r2 = "20"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "types"
            java.lang.String r3 = "songs,library-songs"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "extend[songs]"
            java.lang.String r4 = "previews"
            r2.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "include[library-songs]"
            java.lang.String r5 = "catalog"
            r3.<init>(r4, r5)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2, r3}
            java.util.Map r0 = p042bi.H.s(r0)
            u3.a r1 = androidx.lifecycle.c0.a(r6)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$d r3 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$d
            r4 = 0
            r3.<init>(r6, r0, r4)
            r0 = 2
            Nj.C1699g.c(r1, r2, r4, r3, r0)
            androidx.lifecycle.MutableLiveData r6 = r6.getMRecentlyPlayedTracksResult()
            return r6
    }

    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getSuggestedSongsForPlaylist() {
            r7 = this;
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "limit"
            java.lang.String r2 = "25"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "types"
            java.lang.String r3 = "songs"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "contexts"
            java.lang.String r4 = "playlist-suggested-songs"
            r2.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "platform"
            java.lang.String r5 = "android"
            r3.<init>(r4, r5)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2, r3}
            java.util.LinkedHashMap r0 = p042bi.H.t(r0)
            androidx.lifecycle.MutableLiveData r1 = r7.getMTrackSuggestionsResult()
            java.lang.Object r1 = r1.getValue()
            if (r1 == 0) goto L3b
            androidx.lifecycle.MutableLiveData r7 = r7.getMTrackSuggestionsResult()
            return r7
        L3b:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r7.existingPlaylist
            r2 = 0
            if (r1 == 0) goto L45
            java.lang.String r1 = r1.getUniversalCloudLibraryId()
            goto L46
        L45:
            r1 = r2
        L46:
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r3 = r7.suggestionsDataImpressions
            if (r3 != 0) goto L68
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r3 = new com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r7.existingPlaylist
            if (r4 == 0) goto L5b
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L5b
            java.lang.String r4 = r4.getName()
            goto L5c
        L5b:
            r4 = r2
        L5c:
            com.apple.android.music.mediaapi.network.adapters.TargetContent r5 = new com.apple.android.music.mediaapi.network.adapters.TargetContent
            java.lang.String r6 = "playlists"
            r5.<init>(r1, r6)
            r3.<init>(r4, r5)
            r7.suggestionsDataImpressions = r3
        L68:
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r1 = r7.suggestionsDataImpressions
            if (r1 == 0) goto L94
            java.lang.String r1 = r1.getRequestBodyWithImpressions()
            if (r1 == 0) goto L94
            java.util.regex.Pattern r3 = jk.w.f61470e
            java.lang.String r3 = "application/json"
            jk.w r3 = jk.w.a.b(r3)
            jk.B r1 = jk.C.a.b(r1, r3)
            u3.a r3 = androidx.lifecycle.c0.a(r7)
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$e r5 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$e
            r5.<init>(r7, r0, r1, r2)
            r0 = 2
            Nj.C1699g.c(r3, r4, r2, r5, r0)
            androidx.lifecycle.MutableLiveData r7 = r7.getMTrackSuggestionsResult()
            return r7
        L94:
            androidx.lifecycle.MutableLiveData r7 = r7.getMTrackSuggestionsResult()
            return r7
    }

    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getUserFavoriteTracks() {
            r5 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.g$b r1 = N6.g.b.Liked
            r0.f13179d = r1
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r0.c(r1)
            r1 = 0
            r0.f13181f = r1
            N6.l$a r1 = N6.l.a.BY_ENTITY_LIKE_DATE
            N6.l$b r2 = N6.l.b.DESCENDING_ORDER
            N6.l r3 = new N6.l
            r3.<init>(r1, r2)
            r0.f13176a = r3
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.D$a r3 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$f r4 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$f
            r4.<init>(r3)
            ei.e r2 = r2.plus(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$g r3 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$g
            r4 = 0
            r3.<init>(r0, r5, r4)
            r0 = 2
            Nj.C1699g.c(r1, r2, r4, r3, r0)
            androidx.lifecycle.MutableLiveData r5 = r5.getMLikedTracksResult()
            return r5
    }

    public static /* synthetic */ androidx.lifecycle.H h(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, java.util.List r1) {
            androidx.lifecycle.H r0 = recentlyPlayedResult$lambda$7(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit i(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, androidx.lifecycle.H r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2) {
            kotlin.Unit r0 = createEditSessionForPlaylist$lambda$9(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.H j(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, java.lang.Boolean r1) {
            androidx.lifecycle.H r0 = likedTracksResult$lambda$6(r0, r1)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData k() {
            androidx.lifecycle.MutableLiveData r0 = mLikedTracksResult_delegate$lambda$2()
            return r0
    }

    private static final androidx.lifecycle.H likedTracksResult$lambda$6(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, java.lang.Boolean r1) {
            androidx.lifecycle.MutableLiveData r0 = r0.getUserFavoriteTracks()
            return r0
    }

    private static final androidx.lifecycle.MediatorLiveData mEditSessionForPlaylistLiveData_delegate$lambda$0() {
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mLikedTracksResult_delegate$lambda$2() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mRecentlyPlayedTracksResult_delegate$lambda$3() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mReplayTracksResult_delegate$lambda$4() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mTrackSuggestionsResult_delegate$lambda$1() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> processRecentlyPlayedResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r6) {
            r5 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getData()
            if (r6 == 0) goto L40
            int r0 = r6.length
            r1 = 0
            r2 = r1
        Le:
            if (r2 >= r0) goto L40
            r3 = r6[r2]
            boolean r4 = r3 instanceof com.apple.android.music.mediaapi.models.LibrarySong
            if (r4 == 0) goto L3a
            java.util.Map r3 = r3.getRelationships()
            if (r3 == 0) goto L33
            java.lang.String r4 = "catalog"
            java.lang.Object r3 = r3.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto L33
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto L33
            java.lang.Object r3 = p042bi.n.W(r1, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            goto L34
        L33:
            r3 = 0
        L34:
            if (r3 == 0) goto L3d
            r5.add(r3)
            goto L3d
        L3a:
            r5.add(r3)
        L3d:
            int r2 = r2 + 1
            goto Le
        L40:
            return r5
    }

    private final java.lang.Object queryEntitiesFromServer(com.apple.android.music.mediaapi.models.MediaEntity[] r7, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.MediaEntity[]> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.h
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$h r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.h) r0
            int r1 = r0.f39367c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39367c = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$h r0 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$h
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f39365a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39367c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r8)
            goto L65
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            p020ai.r.b(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            int r2 = r7.length
            r8.<init>(r2)
            int r2 = r7.length
            r4 = 0
        L3a:
            if (r4 >= r2) goto L48
            r5 = r7[r4]
            java.lang.String r5 = r5.getId()
            r8.add(r5)
            int r4 = r4 + 1
            goto L3a
        L48:
            java.util.List r7 = p042bi.v.M0(r8)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r7 = p042bi.v.Z(r7)
            w9.a r6 = r6.mediaApi
            com.apple.android.music.mediaapi.models.Type r8 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r8 = r8.getType()
            r0.f39367c = r3
            bi.y r2 = p042bi.y.f36259a
            java.lang.Object r8 = r6.H(r8, r7, r2, r0)
            if (r8 != r1) goto L65
            return r1
        L65:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto L6e
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r8.getData()
            return r6
        L6e:
            r6 = 0
            return r6
    }

    private static final androidx.lifecycle.H recentlyPlayedResult$lambda$7(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, java.util.List r1) {
            androidx.lifecycle.MutableLiveData r0 = r0.getRecentlyPlayedTracks()
            return r0
    }

    private static final androidx.lifecycle.H replayTracksResult$lambda$8(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, java.lang.Boolean r1) {
            androidx.lifecycle.MutableLiveData r0 = r0.getRecentReplayedTracks()
            return r0
    }

    public static /* synthetic */ void setArgs$default(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7, java.lang.Long r8, boolean r9, android.os.Bundle r10, com.apple.android.music.mediaapi.models.MediaEntity r11, long r12, int r14, java.lang.Object r15) {
            r15 = r14 & 2
            if (r15 == 0) goto L5
            r9 = 0
        L5:
            r2 = r9
            r9 = r14 & 16
            if (r9 == 0) goto Lc
            r12 = 0
        Lc:
            r0 = r7
            r1 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r0.setArgs(r1, r2, r3, r4, r5)
            return
    }

    private static final androidx.lifecycle.H suggestedTracksResult$lambda$5(com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0, java.lang.Boolean r1) {
            androidx.lifecycle.MutableLiveData r0 = r0.getSuggestedSongsForPlaylist()
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> createEditSessionForPlaylist() {
            r4 = this;
            J9.a r0 = r4.getExistingPlaylistSession()
            r4.playlistSession = r0
            if (r0 != 0) goto L6a
            com.apple.android.music.mediaapi.models.LibraryPlaylist r0 = new com.apple.android.music.mediaapi.models.LibraryPlaylist
            long r1 = r4.persistentId
            r0.<init>(r1)
            N6.f$a r1 = new N6.f$a
            r1.<init>()
            r2 = 0
            r1.f13181f = r2
            r2 = 1
            r1.f13160r = r2
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r3 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r3.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r3.forEntity(r0)
            N6.f r3 = new N6.f
            r3.<init>(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.withMediaLibraryQueryParams(r3)
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.util.Set r1 = G.b.m(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.withSources(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.util.Set r1 = G.b.m(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.withMergeStrategy(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.withQueryResults(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r0 = r0.build()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
            androidx.lifecycle.H r0 = r1.queryEntity(r0)
            androidx.lifecycle.MediatorLiveData r1 = r4.getMEditSessionForPlaylistLiveData()
            M0.m r2 = new M0.m
            r3 = 1
            r2.<init>(r4, r3, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r1.addSource(r0, r3)
            goto L73
        L6a:
            androidx.lifecycle.MediatorLiveData r0 = r4.getMEditSessionForPlaylistLiveData()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.postValue(r1)
        L73:
            androidx.lifecycle.MediatorLiveData r4 = r4.getMEditSessionForPlaylistLiveData()
            return r4
    }

    public final J9.a getEditPlaylistSession() {
            r0 = this;
            J9.a r0 = r0.playlistSession
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> getErrorLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> r0 = r0.errorLiveData
            return r0
    }

    public final F9.a getFilterByEntity() {
            r0 = this;
            F9.a r0 = r0.filterByEntity
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getItemPreviewed() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.itemPreviewed
            return r0
    }

    public final com.apple.android.music.model.CollectionItemView getItemToAddToPlaylist() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.itemToAddToPlaylist
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getLikedTracksResult() {
            r0 = this;
            androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.likedTracksResult
            return r0
    }

    public final long getPersistentId() {
            r2 = this;
            long r0 = r2.persistentId
            return r0
    }

    public final java.lang.String getPlaylistItemId() {
            r0 = this;
            java.lang.String r0 = r0.playlistItemId
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getRecentlyPlayedTracksResult() {
            r0 = this;
            androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.recentlyPlayedResult
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getReplayTracksResult() {
            r0 = this;
            androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.replayTracksResult
            return r0
    }

    public final java.util.Set<java.lang.String> getSelectedItemIds() {
            r0 = this;
            java.util.Set<java.lang.String> r0 = r0.selectedItemIds
            return r0
    }

    public final com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData getSuggestedSongsImpressionData() {
            r0 = this;
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r0 = r0.suggestionsDataImpressions
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getSuggestedTracksResult() {
            r0 = this;
            androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.suggestedTracksResult
            return r0
    }

    public final com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData getSuggestionsDataImpressions() {
            r0 = this;
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r0 = r0.suggestionsDataImpressions
            return r0
    }

    public final boolean isAddItemToPlaylist() {
            r0 = this;
            boolean r0 = r0.isAddItemToPlaylist
            return r0
    }

    public final boolean isAlbumsSectionEmpty() {
            r0 = this;
            boolean r0 = r0.isAlbumsSectionEmpty
            return r0
    }

    public final boolean isArtistSectionEmpty() {
            r0 = this;
            boolean r0 = r0.isArtistSectionEmpty
            return r0
    }

    public final boolean isPlaylistSectionEmpty() {
            r0 = this;
            boolean r0 = r0.isPlaylistSectionEmpty
            return r0
    }

    public final boolean isRecentlyAddedSectionEmpty() {
            r0 = this;
            boolean r0 = r0.isRecentlyAddedSectionEmpty
            return r0
    }

    public final boolean isShowOfflineContentOnly() {
            r0 = this;
            boolean r0 = r0.isShowOfflineContentOnly
            return r0
    }

    public final boolean isSongsSectionEmpty() {
            r0 = this;
            boolean r0 = r0.isSongsSectionEmpty
            return r0
    }

    public final void refreshTrackModels() {
            r2 = this;
            androidx.lifecycle.MutableLiveData r0 = r2.getMTrackSuggestionsResult()
            androidx.lifecycle.MutableLiveData r1 = r2.getMTrackSuggestionsResult()
            java.lang.Object r1 = r1.getValue()
            r0.postValue(r1)
            androidx.lifecycle.MutableLiveData r0 = r2.getMLikedTracksResult()
            androidx.lifecycle.MutableLiveData r1 = r2.getMLikedTracksResult()
            java.lang.Object r1 = r1.getValue()
            r0.postValue(r1)
            androidx.lifecycle.MutableLiveData r0 = r2.getMRecentlyPlayedTracksResult()
            androidx.lifecycle.MutableLiveData r2 = r2.getMRecentlyPlayedTracksResult()
            java.lang.Object r2 = r2.getValue()
            r0.postValue(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
            r1 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r1)
            Nj.H.g(r0)
            u3.a r0 = androidx.lifecycle.c0.a(r1)
            boolean r0 = Nj.H.g(r0)
            if (r0 == 0) goto L14
            r1.updateLibrarySectionsEmptyStatus()
        L14:
            return
    }

    public final void saveSuggestedItemsImpressions() {
            r6 = this;
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r0 = r6.suggestionsDataImpressions
            if (r0 == 0) goto L60
            boolean r0 = r0.isSuggestionsDataEmpty()
            r1 = 1
            if (r0 != r1) goto Lc
            goto L60
        Lc:
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "types"
            java.lang.String r2 = "songs"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "action"
            java.lang.String r3 = "save"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "contexts"
            java.lang.String r4 = "playlist-suggested-songs"
            r2.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "platform"
            java.lang.String r5 = "android"
            r3.<init>(r4, r5)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2, r3}
            java.util.LinkedHashMap r0 = p042bi.H.t(r0)
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r1 = r6.suggestionsDataImpressions
            if (r1 == 0) goto L60
            java.lang.String r1 = r1.getRequestBodyWithImpressions()
            if (r1 == 0) goto L60
            java.util.regex.Pattern r2 = jk.w.f61470e
            java.lang.String r2 = "application/json"
            jk.w r2 = jk.w.a.b(r2)
            jk.B r1 = jk.C.a.b(r1, r2)
            u3.a r2 = androidx.lifecycle.c0.a(r6)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$i r4 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$i
            r5 = 0
            r4.<init>(r6, r0, r1, r5)
            r6 = 2
            Nj.C1699g.c(r2, r3, r5, r4, r6)
        L60:
            return
    }

    public final void setAddItemToPlaylist(boolean r1) {
            r0 = this;
            r0.isAddItemToPlaylist = r1
            return
    }

    public final void setAlbumsSectionEmpty(boolean r1) {
            r0 = this;
            r0.isAlbumsSectionEmpty = r1
            return
    }

    public final void setArgs(java.lang.Long r3, boolean r4, android.os.Bundle r5, com.apple.android.music.mediaapi.models.MediaEntity r6, long r7) {
            r2 = this;
            if (r3 == 0) goto L7
            long r0 = r3.longValue()
            goto L9
        L7:
            r0 = 0
        L9:
            r2.persistentId = r0
            r2.existingPlaylist = r6
            r2.isAddItemToPlaylist = r4
            if (r5 == 0) goto L4e
            r2.isLibraryContext = r4
            java.lang.String r3 = "intent_key_add_item_to_playlist_in_mode"
            r4 = 0
            boolean r3 = r5.getBoolean(r3, r4)
            r2.isAddItemToPlaylist = r3
            java.lang.String r3 = "intent_key_add_item_to_playlist"
            java.io.Serializable r3 = r5.getSerializable(r3)
            boolean r4 = r3 instanceof com.apple.android.music.model.CollectionItemView
            r6 = 0
            if (r4 == 0) goto L2a
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            goto L2b
        L2a:
            r3 = r6
        L2b:
            r2.itemToAddToPlaylist = r3
            java.lang.String r3 = "intent_key_filter_by_entity"
            android.os.Parcelable r3 = r5.getParcelable(r3)
            F9.a r3 = (F9.a) r3
            r2.filterByEntity = r3
            java.lang.String r3 = "intent_key_library_downloaded_music"
            boolean r3 = r5.getBoolean(r3)
            r2.isShowOfflineContentOnly = r3
            java.lang.String r3 = "intent_key_suggested_tracks_impressions"
            java.io.Serializable r3 = r5.getSerializable(r3)
            boolean r4 = r3 instanceof com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData
            if (r4 == 0) goto L4c
            r6 = r3
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r6 = (com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData) r6
        L4c:
            r2.suggestionsDataImpressions = r6
        L4e:
            r2.parentPid = r7
            return
    }

    public final void setArtistSectionEmpty(boolean r1) {
            r0 = this;
            r0.isArtistSectionEmpty = r1
            return
    }

    public final void setFilterByEntity(F9.a r1) {
            r0 = this;
            r0.filterByEntity = r1
            return
    }

    public final void setItemPreviewed(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.itemPreviewed = r1
            return
    }

    public final void setItemToAddToPlaylist(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0.itemToAddToPlaylist = r1
            return
    }

    public final void setPersistentId(long r1) {
            r0 = this;
            r0.persistentId = r1
            return
    }

    public final void setPlaylistItemId(java.lang.String r1) {
            r0 = this;
            r0.playlistItemId = r1
            return
    }

    public final void setPlaylistSectionEmpty(boolean r1) {
            r0 = this;
            r0.isPlaylistSectionEmpty = r1
            return
    }

    public final void setRecentlyAddedSectionEmpty(boolean r1) {
            r0 = this;
            r0.isRecentlyAddedSectionEmpty = r1
            return
    }

    public final void setShowOfflineContentOnly(boolean r1) {
            r0 = this;
            r0.isShowOfflineContentOnly = r1
            return
    }

    public final void setSongsSectionEmpty(boolean r1) {
            r0 = this;
            r0.isSongsSectionEmpty = r1
            return
    }

    public final void setSuggestionsDataImpressions(com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r1) {
            r0 = this;
            r0.suggestionsDataImpressions = r1
            return
    }

    public final void updateLibrarySectionsEmptyStatus() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L2c
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.r()
            r1 = 1
            if (r0 != r1) goto L2c
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D$a r2 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$j r3 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$j
            r3.<init>(r2)
            ei.e r1 = r1.plus(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$k r2 = new com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$k
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
        L2c:
            return
    }

    public final void updatePreviewPlayProgress(float r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.itemPreviewed
            if (r0 == 0) goto L4e
            if (r0 == 0) goto L18
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L18
            r1 = 100
            float r1 = (float) r1
            float r1 = r3 / r1
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.setPreviewProgress(r1)
        L18:
            r0 = 1120403456(0x42c80000, float:100.0)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 < 0) goto L3f
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r2.itemPreviewed
            if (r3 == 0) goto L2d
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L2d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.setPreviewPlaying(r0)
        L2d:
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r2.itemPreviewed
            if (r3 == 0) goto L3f
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L3f
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r3.setPreviewProgress(r0)
        L3f:
            androidx.lifecycle.MutableLiveData r3 = r2.getMTrackSuggestionsResult()
            androidx.lifecycle.MutableLiveData r2 = r2.getMTrackSuggestionsResult()
            java.lang.Object r2 = r2.getValue()
            r3.postValue(r2)
        L4e:
            return
    }
}
