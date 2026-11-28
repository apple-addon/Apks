.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;
.super Lcom/apple/android/music/common/BaseViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00be\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010#\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008#\u0008\u0007\u0018\u0000 \u00a0\u00012\u00020\u0001:\u0002\u00a1\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001b\u0010\u000e\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b\u00a2\u0006\u0004\u0008\u0013\u0010\u000fJ\u001b\u0010\u0014\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b\u00a2\u0006\u0004\u0008\u0014\u0010\u000fJ\u001b\u0010\u0015\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b\u00a2\u0006\u0004\u0008\u0015\u0010\u000fJ?\u0010\u001f\u001a\u00020\u001e2\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0013\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u000b\u00a2\u0006\u0004\u0008!\u0010\u000fJ\r\u0010\"\u001a\u00020\u001e\u00a2\u0006\u0004\u0008\"\u0010#J\u0015\u0010&\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020$\u00a2\u0006\u0004\u0008&\u0010\'J\r\u0010(\u001a\u00020\u001e\u00a2\u0006\u0004\u0008(\u0010#J\u000f\u0010*\u001a\u0004\u0018\u00010)\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008,\u0010#J\r\u0010-\u001a\u00020\u001e\u00a2\u0006\u0004\u0008-\u0010#J\u0011\u0010.\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0004\u0008.\u0010\u0012J\u001d\u00100\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0/H\u0002\u00a2\u0006\u0004\u00080\u00101J\u001d\u00102\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0/H\u0002\u00a2\u0006\u0004\u00082\u00101J\u001d\u00106\u001a\u0008\u0012\u0004\u0012\u00020\r052\u0006\u00104\u001a\u000203H\u0002\u00a2\u0006\u0004\u00086\u00107J\u001d\u00108\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0/H\u0002\u00a2\u0006\u0004\u00088\u00101J0\u0010=\u001a\u0008\u0012\u0004\u0012\u00020\r052\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001092\u0008\u0010<\u001a\u0004\u0018\u00010;H\u0082@\u00a2\u0006\u0004\u0008=\u0010>J\u001d\u0010?\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0/H\u0002\u00a2\u0006\u0004\u0008?\u00101J&\u0010A\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001092\u000c\u0010@\u001a\u0008\u0012\u0004\u0012\u00020\r09H\u0082@\u00a2\u0006\u0004\u0008A\u0010BR\"\u0010C\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010HR$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010M\"\u0004\u0008N\u0010OR\u001d\u0010Q\u001a\u0008\u0012\u0004\u0012\u00020I0P8\u0006\u00a2\u0006\u000c\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010TR$\u0010U\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008U\u0010V\u001a\u0004\u0008W\u0010X\"\u0004\u0008Y\u0010ZR$\u0010[\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008[\u0010\\\u001a\u0004\u0008]\u0010+\"\u0004\u0008^\u0010_R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010`R\u0016\u0010\u001d\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010DR$\u0010b\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010c\u001a\u0004\u0008d\u0010e\"\u0004\u0008f\u0010gR\"\u0010h\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008h\u0010`\u001a\u0004\u0008h\u0010i\"\u0004\u0008j\u0010kR\"\u0010l\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008l\u0010`\u001a\u0004\u0008l\u0010i\"\u0004\u0008m\u0010kR$\u0010o\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008o\u0010p\u001a\u0004\u0008q\u0010r\"\u0004\u0008s\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008u\u0010vR\u0018\u0010w\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010VR\u001d\u0010y\u001a\u0008\u0012\u0004\u0012\u00020x0/8\u0006\u00a2\u0006\u000c\n\u0004\u0008y\u0010z\u001a\u0004\u0008{\u00101R\u0016\u0010}\u001a\u00020|8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008}\u0010~R&\u0010\u0084\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u007f8BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u0080\u0001\u0010\u0081\u0001\u001a\u0006\u0008\u0082\u0001\u0010\u0083\u0001R-\u0010\u0087\u0001\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0/8BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0006\u0008\u0085\u0001\u0010\u0081\u0001\u001a\u0005\u0008\u0086\u0001\u00101R-\u0010\u008a\u0001\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0/8BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0006\u0008\u0088\u0001\u0010\u0081\u0001\u001a\u0005\u0008\u0089\u0001\u00101R-\u0010\u008d\u0001\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0/8BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0006\u0008\u008b\u0001\u0010\u0081\u0001\u001a\u0005\u0008\u008c\u0001\u00101R-\u0010\u0090\u0001\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0/8BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0006\u0008\u008e\u0001\u0010\u0081\u0001\u001a\u0005\u0008\u008f\u0001\u00101R%\u0010\u0091\u0001\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0091\u0001\u0010\u0092\u0001R%\u0010\u0093\u0001\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0093\u0001\u0010\u0092\u0001R%\u0010\u0094\u0001\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0094\u0001\u0010\u0092\u0001R%\u0010\u0095\u0001\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0095\u0001\u0010\u0092\u0001R&\u0010\u0096\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0096\u0001\u0010`\u001a\u0005\u0008\u0096\u0001\u0010i\"\u0005\u0008\u0097\u0001\u0010kR&\u0010\u0098\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0098\u0001\u0010`\u001a\u0005\u0008\u0098\u0001\u0010i\"\u0005\u0008\u0099\u0001\u0010kR&\u0010\u009a\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u009a\u0001\u0010`\u001a\u0005\u0008\u009a\u0001\u0010i\"\u0005\u0008\u009b\u0001\u0010kR&\u0010\u009c\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u009c\u0001\u0010`\u001a\u0005\u0008\u009c\u0001\u0010i\"\u0005\u0008\u009d\u0001\u0010kR&\u0010\u009e\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u009e\u0001\u0010`\u001a\u0005\u0008\u009e\u0001\u0010i\"\u0005\u0008\u009f\u0001\u0010k\u00a8\u0006\u00a2\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;",
        "Lcom/apple/android/music/common/BaseViewModel;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V",
        "Landroidx/lifecycle/H;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getLikedTracksResult",
        "()Landroidx/lifecycle/H;",
        "LJ9/a;",
        "getEditPlaylistSession",
        "()LJ9/a;",
        "getRecentlyPlayedTracksResult",
        "getSuggestedTracksResult",
        "getReplayTracksResult",
        "",
        "pid",
        "",
        "isLibraryContext",
        "Landroid/os/Bundle;",
        "extra",
        "existingEntity",
        "parentPid",
        "",
        "setArgs",
        "(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V",
        "createEditSessionForPlaylist",
        "saveSuggestedItemsImpressions",
        "()V",
        "",
        "progress",
        "updatePreviewPlayProgress",
        "(F)V",
        "refreshTrackModels",
        "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "getSuggestedSongsImpressionData",
        "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "reloadFromCloudServiceEvent",
        "updateLibrarySectionsEmptyStatus",
        "getExistingPlaylistSession",
        "Landroidx/lifecycle/MutableLiveData;",
        "getSuggestedSongsForPlaylist",
        "()Landroidx/lifecycle/MutableLiveData;",
        "getRecentlyPlayedTracks",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "recentlyPlayedResponse",
        "",
        "processRecentlyPlayedResponse",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/List;",
        "getRecentReplayedTracks",
        "",
        "data",
        "",
        "latestYear",
        "getLatestReplayMixPlaylist",
        "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getUserFavoriteTracks",
        "entities",
        "queryEntitiesFromServer",
        "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "persistentId",
        "J",
        "getPersistentId",
        "()J",
        "setPersistentId",
        "(J)V",
        "",
        "playlistItemId",
        "Ljava/lang/String;",
        "getPlaylistItemId",
        "()Ljava/lang/String;",
        "setPlaylistItemId",
        "(Ljava/lang/String;)V",
        "",
        "selectedItemIds",
        "Ljava/util/Set;",
        "getSelectedItemIds",
        "()Ljava/util/Set;",
        "itemPreviewed",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getItemPreviewed",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setItemPreviewed",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "suggestionsDataImpressions",
        "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "getSuggestionsDataImpressions",
        "setSuggestionsDataImpressions",
        "(Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;)V",
        "Z",
        "LF9/a;",
        "filterByEntity",
        "LF9/a;",
        "getFilterByEntity",
        "()LF9/a;",
        "setFilterByEntity",
        "(LF9/a;)V",
        "isShowOfflineContentOnly",
        "()Z",
        "setShowOfflineContentOnly",
        "(Z)V",
        "isAddItemToPlaylist",
        "setAddItemToPlaylist",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "itemToAddToPlaylist",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "getItemToAddToPlaylist",
        "()Lcom/apple/android/music/model/CollectionItemView;",
        "setItemToAddToPlaylist",
        "(Lcom/apple/android/music/model/CollectionItemView;)V",
        "playlistSession",
        "LJ9/a;",
        "existingPlaylist",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;",
        "errorLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "getErrorLiveData",
        "Lw9/a;",
        "mediaApi",
        "Lw9/a;",
        "Landroidx/lifecycle/MediatorLiveData;",
        "mEditSessionForPlaylistLiveData$delegate",
        "Lai/k;",
        "getMEditSessionForPlaylistLiveData",
        "()Landroidx/lifecycle/MediatorLiveData;",
        "mEditSessionForPlaylistLiveData",
        "mTrackSuggestionsResult$delegate",
        "getMTrackSuggestionsResult",
        "mTrackSuggestionsResult",
        "mLikedTracksResult$delegate",
        "getMLikedTracksResult",
        "mLikedTracksResult",
        "mRecentlyPlayedTracksResult$delegate",
        "getMRecentlyPlayedTracksResult",
        "mRecentlyPlayedTracksResult",
        "mReplayTracksResult$delegate",
        "getMReplayTracksResult",
        "mReplayTracksResult",
        "suggestedTracksResult",
        "Landroidx/lifecycle/H;",
        "likedTracksResult",
        "recentlyPlayedResult",
        "replayTracksResult",
        "isArtistSectionEmpty",
        "setArtistSectionEmpty",
        "isAlbumsSectionEmpty",
        "setAlbumsSectionEmpty",
        "isSongsSectionEmpty",
        "setSongsSectionEmpty",
        "isPlaylistSectionEmpty",
        "setPlaylistSectionEmpty",
        "isRecentlyAddedSectionEmpty",
        "setRecentlyAddedSectionEmpty",
        "Companion",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$a;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final errorLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;",
            ">;"
        }
    .end annotation
.end field

.field private existingPlaylist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private filterByEntity:LF9/a;

.field private isAddItemToPlaylist:Z

.field private isAlbumsSectionEmpty:Z

.field private isArtistSectionEmpty:Z

.field private isLibraryContext:Z

.field private isPlaylistSectionEmpty:Z

.field private isRecentlyAddedSectionEmpty:Z

.field private isShowOfflineContentOnly:Z

.field private isSongsSectionEmpty:Z

.field private itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

.field private final likedTracksResult:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mEditSessionForPlaylistLiveData$delegate:Lai/k;

.field private final mLikedTracksResult$delegate:Lai/k;

.field private final mRecentlyPlayedTracksResult$delegate:Lai/k;

.field private final mReplayTracksResult$delegate:Lai/k;

.field private final mTrackSuggestionsResult$delegate:Lai/k;

.field private mediaApi:Lw9/a;

.field private parentPid:J

.field private persistentId:J

.field private playlistItemId:Ljava/lang/String;

.field private playlistSession:LJ9/a;

.field private final recentlyPlayedResult:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final replayTracksResult:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final selectedItemIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final suggestedTracksResult:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$a;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 1

    .line 1
    const-string v0, "activityLevelAttributesReaderInterface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playerLevelAttributesReaderInterface"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "notifyActivityOfChanges"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 17
    .line 18
    .line 19
    const-string p1, ""

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->playlistItemId:Ljava/lang/String;

    .line 22
    .line 23
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->selectedItemIds:Ljava/util/Set;

    .line 29
    .line 30
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mediaApi:Lw9/a;

    .line 44
    .line 45
    new-instance p1, LQ7/f;

    .line 46
    .line 47
    const/4 p2, 0x3

    .line 48
    invoke-direct {p1, p2}, LQ7/f;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mEditSessionForPlaylistLiveData$delegate:Lai/k;

    .line 56
    .line 57
    new-instance p1, Lcb/F;

    .line 58
    .line 59
    const/4 p2, 0x1

    .line 60
    invoke-direct {p1, p2}, Lcb/F;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mTrackSuggestionsResult$delegate:Lai/k;

    .line 68
    .line 69
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/c;

    .line 70
    .line 71
    const/4 p2, 0x0

    .line 72
    invoke-direct {p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/c;-><init>(I)V

    .line 73
    .line 74
    .line 75
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mLikedTracksResult$delegate:Lai/k;

    .line 80
    .line 81
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/d;

    .line 82
    .line 83
    const/4 p2, 0x0

    .line 84
    invoke-direct {p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/d;-><init>(I)V

    .line 85
    .line 86
    .line 87
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mRecentlyPlayedTracksResult$delegate:Lai/k;

    .line 92
    .line 93
    new-instance p1, LBa/k0;

    .line 94
    .line 95
    const/4 p2, 0x2

    .line 96
    invoke-direct {p1, p2}, LBa/k0;-><init>(I)V

    .line 97
    .line 98
    .line 99
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mReplayTracksResult$delegate:Lai/k;

    .line 104
    .line 105
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMEditSessionForPlaylistLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    new-instance p2, Lbi/d;

    .line 110
    .line 111
    const/4 p3, 0x1

    .line 112
    invoke-direct {p2, p0, p3}, Lbi/d;-><init>(Ljava/lang/Object;I)V

    .line 113
    .line 114
    .line 115
    invoke-static {p1, p2}, Landroidx/lifecycle/Transformations;->b(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestedTracksResult:Landroidx/lifecycle/H;

    .line 120
    .line 121
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMEditSessionForPlaylistLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    new-instance p2, LM0/s;

    .line 126
    .line 127
    const/4 p3, 0x5

    .line 128
    invoke-direct {p2, p0, p3}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 129
    .line 130
    .line 131
    invoke-static {p1, p2}, Landroidx/lifecycle/Transformations;->b(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->likedTracksResult:Landroidx/lifecycle/H;

    .line 136
    .line 137
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMReplayTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    new-instance p2, LY9/i;

    .line 142
    .line 143
    const/4 p3, 0x3

    .line 144
    invoke-direct {p2, p0, p3}, LY9/i;-><init>(Ljava/lang/Object;I)V

    .line 145
    .line 146
    .line 147
    invoke-static {p1, p2}, Landroidx/lifecycle/Transformations;->b(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->recentlyPlayedResult:Landroidx/lifecycle/H;

    .line 152
    .line 153
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMEditSessionForPlaylistLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    new-instance p2, LSb/N2;

    .line 158
    .line 159
    const/4 p3, 0x4

    .line 160
    invoke-direct {p2, p0, p3}, LSb/N2;-><init>(Ljava/lang/Object;I)V

    .line 161
    .line 162
    .line 163
    invoke-static {p1, p2}, Landroidx/lifecycle/Transformations;->b(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->replayTracksResult:Landroidx/lifecycle/H;

    .line 168
    .line 169
    return-void
.end method

.method public static final synthetic access$getLatestReplayMixPlaylist(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getLatestReplayMixPlaylist([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMLikedTracksResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMLikedTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMRecentlyPlayedTracksResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMRecentlyPlayedTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMReplayTracksResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMReplayTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMTrackSuggestionsResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMediaApi$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;)Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mediaApi:Lw9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$processRecentlyPlayedResponse(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->processRecentlyPlayedResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryEntitiesFromServer(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->queryEntitiesFromServer([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestedTracksResult$lambda$5(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mReplayTracksResult_delegate$lambda$4()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final createEditSessionForPlaylist$lambda$9(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Landroidx/lifecycle/H;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;
    .locals 10

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v8

    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    if-eqz v8, :cond_1

    .line 8
    .line 9
    move-object v0, v8

    .line 10
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    new-instance v0, LI9/d;

    .line 19
    .line 20
    sget-object v1, LJ9/a$b;->EXISTING:LJ9/a$b;

    .line 21
    .line 22
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 27
    .line 28
    sget-object v3, LUj/q;->a:LOj/e;

    .line 29
    .line 30
    invoke-virtual {v3}, LOj/e;->z0()LOj/e;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-static {v2, v3}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {v2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget-wide v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->persistentId:J

    .line 43
    .line 44
    const/4 v6, 0x0

    .line 45
    const/4 v7, 0x0

    .line 46
    const/16 v9, 0x30

    .line 47
    .line 48
    move-object v3, p2

    .line 49
    invoke-direct/range {v0 .. v9}, LI9/d;-><init>(LJ9/a$b;LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;JLcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/MediaLibrary;I)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->playlistSession:LJ9/a;

    .line 53
    .line 54
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMEditSessionForPlaylistLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {p2, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    if-eqz p2, :cond_0

    .line 68
    .line 69
    invoke-static {p2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 74
    .line 75
    if-eqz p2, :cond_0

    .line 76
    .line 77
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    const/4 p2, 0x0

    .line 83
    :goto_0
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->playlistItemId:Ljava/lang/String;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    move-object v3, p2

    .line 87
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 88
    .line 89
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITHOUT_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 90
    .line 91
    invoke-virtual {p2, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMEditSessionForPlaylistLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {p2, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :goto_1
    if-eqz v3, :cond_2

    .line 104
    .line 105
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    const/4 v0, 0x1

    .line 110
    if-ne p2, v0, :cond_2

    .line 111
    .line 112
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMEditSessionForPlaylistLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 117
    .line 118
    .line 119
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    return-object p0
.end method

.method public static synthetic d()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mRecentlyPlayedTracksResult_delegate$lambda$3()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic e(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->replayTracksResult$lambda$8(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f()Landroidx/lifecycle/MediatorLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mEditSessionForPlaylistLiveData_delegate$lambda$0()Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic g()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mTrackSuggestionsResult_delegate$lambda$1()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final getExistingPlaylistSession()LJ9/a;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication;->H:LJ9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getLatestReplayMixPlaylist([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/lang/Integer;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$b;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$b;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$b;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$b;->c:I

    .line 30
    .line 31
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    const-string v5, "tracks"

    .line 35
    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    if-ne v2, v4, :cond_1

    .line 41
    .line 42
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_4

    .line 46
    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    if-eqz p1, :cond_b

    .line 59
    .line 60
    array-length p3, p1

    .line 61
    if-nez p3, :cond_3

    .line 62
    .line 63
    goto/16 :goto_7

    .line 64
    .line 65
    :cond_3
    array-length p3, p1

    .line 66
    sub-int/2addr p3, v4

    .line 67
    :goto_1
    const/4 v2, -0x1

    .line 68
    if-ge v2, p3, :cond_6

    .line 69
    .line 70
    aget-object v2, p1, p3

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    if-eqz v8, :cond_4

    .line 77
    .line 78
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    move-object v8, v7

    .line 84
    :goto_2
    invoke-static {v8, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    if-eqz v8, :cond_5

    .line 89
    .line 90
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_6

    .line 95
    .line 96
    const-string p2, "playlist"

    .line 97
    .line 98
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 103
    .line 104
    if-eqz p1, :cond_6

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-eqz p1, :cond_6

    .line 111
    .line 112
    invoke-static {v6, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_5
    add-int/lit8 p3, p3, -0x1

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_6
    move-object p1, v7

    .line 123
    :goto_3
    if-eqz p1, :cond_b

    .line 124
    .line 125
    new-instance p2, Lkotlin/Pair;

    .line 126
    .line 127
    const-string p3, "extend[songs]"

    .line 128
    .line 129
    const-string v2, "preview"

    .line 130
    .line 131
    invoke-direct {p2, p3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    new-instance p3, Lkotlin/Pair;

    .line 135
    .line 136
    const-string v2, "include"

    .line 137
    .line 138
    invoke-direct {p3, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    filled-new-array {p2, p3}, [Lkotlin/Pair;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-static {p2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    if-eqz p1, :cond_8

    .line 154
    .line 155
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mediaApi:Lw9/a;

    .line 156
    .line 157
    sget-object p3, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 158
    .line 159
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p3

    .line 163
    iput v4, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$b;->c:I

    .line 164
    .line 165
    invoke-interface {p0, v0, p3, p1, p2}, Lw9/a;->b0(Lgi/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    if-ne p3, v1, :cond_7

    .line 170
    .line 171
    return-object v1

    .line 172
    :cond_7
    :goto_4
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_8
    move-object p3, v7

    .line 176
    :goto_5
    if-eqz p3, :cond_9

    .line 177
    .line 178
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    if-eqz p0, :cond_9

    .line 183
    .line 184
    invoke-static {v6, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_9
    move-object p0, v7

    .line 192
    :goto_6
    if-eqz p0, :cond_a

    .line 193
    .line 194
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    if-eqz p0, :cond_a

    .line 199
    .line 200
    invoke-interface {p0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    move-object v7, p0

    .line 205
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 206
    .line 207
    :cond_a
    if-eqz v7, :cond_b

    .line 208
    .line 209
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    if-eqz p0, :cond_b

    .line 214
    .line 215
    invoke-static {p0}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    :cond_b
    :goto_7
    check-cast v3, Ljava/lang/Iterable;

    .line 220
    .line 221
    invoke-static {v3}, Lbi/v;->P0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-static {p0}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 226
    .line 227
    .line 228
    return-object p0
.end method

.method private final getMEditSessionForPlaylistLiveData()Landroidx/lifecycle/MediatorLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MediatorLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mEditSessionForPlaylistLiveData$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MediatorLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMLikedTracksResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mLikedTracksResult$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMRecentlyPlayedTracksResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mRecentlyPlayedTracksResult$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMReplayTracksResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mReplayTracksResult$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mTrackSuggestionsResult$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getRecentReplayedTracks()Landroidx/lifecycle/MutableLiveData;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "fields[music-summaries]"

    .line 4
    .line 5
    const-string v2, "year,period"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v2, "period"

    .line 13
    .line 14
    const-string v3, "year"

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    filled-new-array {v0, v1}, [Lkotlin/Pair;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 32
    .line 33
    sget-object v2, LXj/b;->b:LXj/b;

    .line 34
    .line 35
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$c;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-direct {v3, p0, v0, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$c;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x2

    .line 42
    invoke-static {v1, v2, v4, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 43
    .line 44
    .line 45
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMReplayTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method private final getRecentlyPlayedTracks()Landroidx/lifecycle/MutableLiveData;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "limit"

    .line 4
    .line 5
    const-string v2, "20"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v2, "types"

    .line 13
    .line 14
    const-string v3, "songs,library-songs"

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v3, "extend[songs]"

    .line 22
    .line 23
    const-string v4, "previews"

    .line 24
    .line 25
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance v3, Lkotlin/Pair;

    .line 29
    .line 30
    const-string v4, "include[library-songs]"

    .line 31
    .line 32
    const-string v5, "catalog"

    .line 33
    .line 34
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    filled-new-array {v0, v1, v2, v3}, [Lkotlin/Pair;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 50
    .line 51
    sget-object v2, LXj/b;->b:LXj/b;

    .line 52
    .line 53
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$d;

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-direct {v3, p0, v0, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$d;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    const/4 v0, 0x2

    .line 60
    invoke-static {v1, v2, v4, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 61
    .line 62
    .line 63
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMRecentlyPlayedTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method

.method private final getSuggestedSongsForPlaylist()Landroidx/lifecycle/MutableLiveData;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "limit"

    .line 4
    .line 5
    const-string v2, "25"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v2, "types"

    .line 13
    .line 14
    const-string v3, "songs"

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v3, "contexts"

    .line 22
    .line 23
    const-string v4, "playlist-suggested-songs"

    .line 24
    .line 25
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance v3, Lkotlin/Pair;

    .line 29
    .line 30
    const-string v4, "platform"

    .line 31
    .line 32
    const-string v5, "android"

    .line 33
    .line 34
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    filled-new-array {v0, v1, v2, v3}, [Lkotlin/Pair;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-eqz v1, :cond_0

    .line 54
    .line 55
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->existingPlaylist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    if-eqz v1, :cond_1

    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    move-object v1, v2

    .line 71
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 72
    .line 73
    if-nez v3, :cond_3

    .line 74
    .line 75
    new-instance v3, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 76
    .line 77
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->existingPlaylist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    if-eqz v4, :cond_2

    .line 80
    .line 81
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    if-eqz v4, :cond_2

    .line 86
    .line 87
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    move-object v4, v2

    .line 93
    :goto_1
    new-instance v5, Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;

    .line 94
    .line 95
    const-string v6, "playlists"

    .line 96
    .line 97
    invoke-direct {v5, v1, v6}, Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-direct {v3, v4, v5}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;)V

    .line 101
    .line 102
    .line 103
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 104
    .line 105
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 106
    .line 107
    if-eqz v1, :cond_4

    .line 108
    .line 109
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->getRequestBodyWithImpressions()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    if-eqz v1, :cond_4

    .line 114
    .line 115
    sget-object v3, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 116
    .line 117
    const-string v3, "application/json"

    .line 118
    .line 119
    invoke-static {v3}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-static {v1, v3}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 132
    .line 133
    sget-object v4, LXj/b;->b:LXj/b;

    .line 134
    .line 135
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;

    .line 136
    .line 137
    invoke-direct {v5, p0, v0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/util/LinkedHashMap;Ljk/B;Lkotlin/coroutines/Continuation;)V

    .line 138
    .line 139
    .line 140
    const/4 v0, 0x2

    .line 141
    invoke-static {v3, v4, v2, v5, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 142
    .line 143
    .line 144
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    return-object p0
.end method

.method private final getUserFavoriteTracks()Landroidx/lifecycle/MutableLiveData;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$b;->Liked:LN6/g$b;

    .line 7
    .line 8
    iput-object v1, v0, LN6/h$a;->d:LN6/g$b;

    .line 9
    .line 10
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput-boolean v1, v0, LN6/h$a;->f:Z

    .line 17
    .line 18
    sget-object v1, LN6/l$a;->BY_ENTITY_LIKE_DATE:LN6/l$a;

    .line 19
    .line 20
    sget-object v2, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 21
    .line 22
    new-instance v3, LN6/l;

    .line 23
    .line 24
    invoke-direct {v3, v1, v2}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 25
    .line 26
    .line 27
    iput-object v3, v0, LN6/h$a;->a:LN6/l;

    .line 28
    .line 29
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 34
    .line 35
    sget-object v2, LXj/b;->b:LXj/b;

    .line 36
    .line 37
    sget-object v3, LNj/D$a;->a:LNj/D$a;

    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$f;

    .line 40
    .line 41
    invoke-direct {v4, v3}, Lei/a;-><init>(Lei/e$b;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v4}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;

    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    invoke-direct {v3, v0, p0, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;-><init>(LN6/f$a;Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x2

    .line 55
    invoke-static {v1, v2, v4, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 56
    .line 57
    .line 58
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMLikedTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/util/List;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->recentlyPlayedResult$lambda$7(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/util/List;)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Landroidx/lifecycle/H;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->createEditSessionForPlaylist$lambda$9(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Landroidx/lifecycle/H;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->likedTracksResult$lambda$6(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mLikedTracksResult_delegate$lambda$2()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final likedTracksResult$lambda$6(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getUserFavoriteTracks()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final mEditSessionForPlaylistLiveData_delegate$lambda$0()Landroidx/lifecycle/MediatorLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final mLikedTracksResult_delegate$lambda$2()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final mRecentlyPlayedTracksResult_delegate$lambda$3()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final mReplayTracksResult_delegate$lambda$4()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final mTrackSuggestionsResult_delegate$lambda$1()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private final processRecentlyPlayedResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_3

    .line 11
    .line 12
    array-length v0, p1

    .line 13
    const/4 v1, 0x0

    .line 14
    move v2, v1

    .line 15
    :goto_0
    if-ge v2, v0, :cond_3

    .line 16
    .line 17
    aget-object v3, p1, v2

    .line 18
    .line 19
    instance-of v4, v3, Lcom/apple/android/music/mediaapi/models/LibrarySong;

    .line 20
    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    const-string v4, "catalog"

    .line 30
    .line 31
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 36
    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    invoke-static {v1, v3}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    const/4 v3, 0x0

    .line 53
    :goto_1
    if-eqz v3, :cond_2

    .line 54
    .line 55
    invoke-interface {p0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_1
    invoke-interface {p0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    return-object p0
.end method

.method private final queryEntitiesFromServer([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$h;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$h;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$h;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$h;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$h;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$h;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p2, Ljava/util/ArrayList;

    .line 52
    .line 53
    array-length v2, p1

    .line 54
    invoke-direct {p2, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 55
    .line 56
    .line 57
    array-length v2, p1

    .line 58
    const/4 v4, 0x0

    .line 59
    :goto_1
    if-ge v4, v2, :cond_3

    .line 60
    .line 61
    aget-object v5, p1, v4

    .line 62
    .line 63
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {p2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    add-int/lit8 v4, v4, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-static {p2}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Ljava/lang/Iterable;

    .line 78
    .line 79
    invoke-static {p1}, Lbi/v;->Z(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->mediaApi:Lw9/a;

    .line 84
    .line 85
    sget-object p2, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 86
    .line 87
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    iput v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$h;->c:I

    .line 92
    .line 93
    sget-object v2, Lbi/y;->a:Lbi/y;

    .line 94
    .line 95
    invoke-interface {p0, p2, p1, v2, v0}, Lw9/a;->H(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    if-ne p2, v1, :cond_4

    .line 100
    .line 101
    return-object v1

    .line 102
    :cond_4
    :goto_2
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 103
    .line 104
    if-eqz p2, :cond_5

    .line 105
    .line 106
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :cond_5
    const/4 p0, 0x0

    .line 112
    return-object p0
.end method

.method private static final recentlyPlayedResult$lambda$7(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/util/List;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getRecentlyPlayedTracks()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final replayTracksResult$lambda$8(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getRecentReplayedTracks()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic setArgs$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;JILjava/lang/Object;)V
    .locals 7

    .line 1
    and-int/lit8 p8, p7, 0x2

    .line 2
    .line 3
    if-eqz p8, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    move v2, p2

    .line 7
    and-int/lit8 p2, p7, 0x10

    .line 8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    const-wide/16 p5, 0x0

    .line 12
    .line 13
    :cond_1
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    move-object v3, p3

    .line 16
    move-object v4, p4

    .line 17
    move-wide v5, p5

    .line 18
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->setArgs(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private static final suggestedTracksResult$lambda$5(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedSongsForPlaylist()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final createEditSessionForPlaylist()Landroidx/lifecycle/H;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getExistingPlaylistSession()LJ9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->playlistSession:LJ9/a;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 10
    .line 11
    iget-wide v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->persistentId:J

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;-><init>(J)V

    .line 14
    .line 15
    .line 16
    new-instance v1, LN6/f$a;

    .line 17
    .line 18
    invoke-direct {v1}, LN6/f$a;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    iput-boolean v2, v1, LN6/h$a;->f:Z

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    iput-boolean v2, v1, LN6/f$a;->r:Z

    .line 26
    .line 27
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 28
    .line 29
    invoke-direct {v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v3, LN6/f;

    .line 37
    .line 38
    invoke-direct {v3, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v1, 0x2

    .line 46
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {v1}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMEditSessionForPlaylistLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    new-instance v2, LM0/m;

    .line 93
    .line 94
    const/4 v3, 0x1

    .line 95
    invoke-direct {v2, p0, v3, v0}, LM0/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$sam$androidx_lifecycle_Observer$0;

    .line 99
    .line 100
    invoke-direct {v3, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, v0, v3}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMEditSessionForPlaylistLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMEditSessionForPlaylistLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0
.end method

.method public final getEditPlaylistSession()LJ9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->playlistSession:LJ9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFilterByEntity()LF9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->filterByEntity:LF9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemToAddToPlaylist()Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLikedTracksResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->likedTracksResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->persistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaylistItemId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->playlistItemId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecentlyPlayedTracksResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->recentlyPlayedResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getReplayTracksResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->replayTracksResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedItemIds()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->selectedItemIds:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSuggestedSongsImpressionData()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSuggestedTracksResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestedTracksResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSuggestionsDataImpressions()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isAddItemToPlaylist()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isAddItemToPlaylist:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isAlbumsSectionEmpty()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isAlbumsSectionEmpty:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isArtistSectionEmpty()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isArtistSectionEmpty:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isPlaylistSectionEmpty()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isPlaylistSectionEmpty:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isRecentlyAddedSectionEmpty()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isRecentlyAddedSectionEmpty:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isShowOfflineContentOnly()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isSongsSectionEmpty()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isSongsSectionEmpty:Z

    .line 2
    .line 3
    return p0
.end method

.method public final refreshTrackModels()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMLikedTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMLikedTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMRecentlyPlayedTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMRecentlyPlayedTracksResult()Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public reloadFromCloudServiceEvent()V
    .locals 1

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->updateLibrarySectionsEmptyStatus()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final saveSuggestedItemsImpressions()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->isSuggestionsDataEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, Lkotlin/Pair;

    .line 14
    .line 15
    const-string v1, "types"

    .line 16
    .line 17
    const-string v2, "songs"

    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lkotlin/Pair;

    .line 23
    .line 24
    const-string v2, "action"

    .line 25
    .line 26
    const-string v3, "save"

    .line 27
    .line 28
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lkotlin/Pair;

    .line 32
    .line 33
    const-string v3, "contexts"

    .line 34
    .line 35
    const-string v4, "playlist-suggested-songs"

    .line 36
    .line 37
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v3, Lkotlin/Pair;

    .line 41
    .line 42
    const-string v4, "platform"

    .line 43
    .line 44
    const-string v5, "android"

    .line 45
    .line 46
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    filled-new-array {v0, v1, v2, v3}, [Lkotlin/Pair;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 58
    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->getRequestBodyWithImpressions()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    sget-object v2, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 68
    .line 69
    const-string v2, "application/json"

    .line 70
    .line 71
    invoke-static {v2}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-static {v1, v2}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 84
    .line 85
    sget-object v3, LXj/b;->b:LXj/b;

    .line 86
    .line 87
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$i;

    .line 88
    .line 89
    const/4 v5, 0x0

    .line 90
    invoke-direct {v4, p0, v0, v1, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/util/LinkedHashMap;Ljk/B;Lkotlin/coroutines/Continuation;)V

    .line 91
    .line 92
    .line 93
    const/4 p0, 0x2

    .line 94
    invoke-static {v2, v3, v5, v4, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 95
    .line 96
    .line 97
    :cond_1
    :goto_0
    return-void
.end method

.method public final setAddItemToPlaylist(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isAddItemToPlaylist:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setAlbumsSectionEmpty(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isAlbumsSectionEmpty:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setArgs(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    :goto_0
    iput-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->persistentId:J

    .line 11
    .line 12
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->existingPlaylist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isAddItemToPlaylist:Z

    .line 15
    .line 16
    if-eqz p3, :cond_3

    .line 17
    .line 18
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isLibraryContext:Z

    .line 19
    .line 20
    const-string p1, "intent_key_add_item_to_playlist_in_mode"

    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-virtual {p3, p1, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isAddItemToPlaylist:Z

    .line 28
    .line 29
    const-string p1, "intent_key_add_item_to_playlist"

    .line 30
    .line 31
    invoke-virtual {p3, p1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    instance-of p2, p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    const/4 p4, 0x0

    .line 38
    if-eqz p2, :cond_1

    .line 39
    .line 40
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move-object p1, p4

    .line 44
    :goto_1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 45
    .line 46
    const-string p1, "intent_key_filter_by_entity"

    .line 47
    .line 48
    invoke-virtual {p3, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, LF9/a;

    .line 53
    .line 54
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->filterByEntity:LF9/a;

    .line 55
    .line 56
    const-string p1, "intent_key_library_downloaded_music"

    .line 57
    .line 58
    invoke-virtual {p3, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isShowOfflineContentOnly:Z

    .line 63
    .line 64
    const-string p1, "intent_key_suggested_tracks_impressions"

    .line 65
    .line 66
    invoke-virtual {p3, p1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 71
    .line 72
    if-eqz p2, :cond_2

    .line 73
    .line 74
    move-object p4, p1

    .line 75
    check-cast p4, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 76
    .line 77
    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 78
    .line 79
    :cond_3
    iput-wide p5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->parentPid:J

    .line 80
    .line 81
    return-void
.end method

.method public final setArtistSectionEmpty(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isArtistSectionEmpty:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setFilterByEntity(LF9/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->filterByEntity:LF9/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setItemToAddToPlaylist(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-void
.end method

.method public final setPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->persistentId:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistItemId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->playlistItemId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistSectionEmpty(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isPlaylistSectionEmpty:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setRecentlyAddedSectionEmpty(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isRecentlyAddedSectionEmpty:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setShowOfflineContentOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setSongsSectionEmpty(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isSongsSectionEmpty:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setSuggestionsDataImpressions(Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 2
    .line 3
    return-void
.end method

.method public final updateLibrarySectionsEmptyStatus()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v1, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 25
    .line 26
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$j;

    .line 27
    .line 28
    invoke-direct {v3, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v3}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$k;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$k;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    const/4 p0, 0x2

    .line 42
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public final updatePreviewPlayProgress(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/16 v1, 0x64

    .line 14
    .line 15
    int-to-float v1, v1

    .line 16
    div-float v1, p1, v1

    .line 17
    .line 18
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    const/high16 v0, 0x42c80000    # 100.0f

    .line 26
    .line 27
    cmpl-float p1, p1, v0

    .line 28
    .line 29
    if-ltz p1, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
.end method
