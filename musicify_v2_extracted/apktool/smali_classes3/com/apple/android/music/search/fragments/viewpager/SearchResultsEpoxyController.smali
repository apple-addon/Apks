.class public final Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;
.super Lcom/airbnb/epoxy/Typed2EpoxyController;
.source "MusicApp"

# interfaces
.implements LHa/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$a;,
        Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed2EpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "Lcom/apple/android/music/common/U0;",
        ">;",
        "LHa/a;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010%\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \u0093\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002\u0094\u0001B3\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000b\u00a2\u0006\u0004\u0008 \u0010!J\r\u0010\"\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\"\u0010!J\u0015\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u000b\u00a2\u0006\u0004\u0008$\u0010\u0018J\r\u0010%\u001a\u00020\u000b\u00a2\u0006\u0004\u0008%\u0010!J\r\u0010&\u001a\u00020\u000b\u00a2\u0006\u0004\u0008&\u0010!J\u000f\u0010\'\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008)\u0010(J#\u0010+\u001a\u00020\u00132\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0008\u0010*\u001a\u0004\u0018\u00010\u0003H\u0014\u00a2\u0006\u0004\u0008+\u0010,J9\u00104\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\n\u00100\u001a\u0006\u0012\u0002\u0008\u00030/2\u0006\u00102\u001a\u0002012\u000c\u00103\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010/H\u0014\u00a2\u0006\u0004\u00084\u00105J#\u00107\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\n\u00106\u001a\u0006\u0012\u0002\u0008\u00030/H\u0014\u00a2\u0006\u0004\u00087\u00108J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0014\u00a2\u0006\u0004\u0008;\u0010<J\u0015\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=\u00a2\u0006\u0004\u0008?\u0010@J\u0015\u0010C\u001a\u00020\u00132\u0006\u0010B\u001a\u00020A\u00a2\u0006\u0004\u0008C\u0010DJ\u0015\u0010F\u001a\u00020\u00132\u0006\u0010B\u001a\u00020E\u00a2\u0006\u0004\u0008F\u0010GJ\u0015\u0010I\u001a\u00020\u00132\u0006\u0010B\u001a\u00020H\u00a2\u0006\u0004\u0008I\u0010JJ\u0015\u0010L\u001a\u00020\u00132\u0006\u0010B\u001a\u00020K\u00a2\u0006\u0004\u0008L\u0010MJ!\u0010O\u001a\u00020\u00132\u0008\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u0008O\u0010PJ!\u0010Q\u001a\u00020\u00132\u0008\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u0008Q\u0010PJ!\u0010R\u001a\u00020\u00132\u0008\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u0008R\u0010PJ!\u0010S\u001a\u00020\u00132\u0008\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u0008S\u0010PJ!\u0010T\u001a\u00020\u00132\u0008\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u0008T\u0010PJ\u000f\u0010U\u001a\u000201H\u0002\u00a2\u0006\u0004\u0008U\u0010VJ\u0017\u0010W\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020=H\u0002\u00a2\u0006\u0004\u0008W\u0010XJ\u001f\u0010]\u001a\u00020\\2\u0006\u0010Y\u001a\u00020\u00112\u0006\u0010[\u001a\u00020ZH\u0002\u00a2\u0006\u0004\u0008]\u0010^J!\u0010`\u001a\u00020\u00132\u0008\u0010N\u001a\u0004\u0018\u00010=2\u0006\u0010_\u001a\u000201H\u0002\u00a2\u0006\u0004\u0008`\u0010PJ\u0017\u0010a\u001a\u00020\u00132\u0006\u00102\u001a\u000201H\u0002\u00a2\u0006\u0004\u0008a\u0010bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010cR\u0016\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010eR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010gR\u0018\u0010h\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010iR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008k\u0010l\u001a\u0004\u0008m\u0010n\"\u0004\u0008o\u0010pR\u0018\u0010q\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008q\u0010rR\u0016\u0010s\u001a\u0002018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008s\u0010tR\u0016\u0010\"\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010fR\u0018\u0010u\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008u\u0010rR\u0016\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010fR\u0016\u0010v\u001a\u0002018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008v\u0010tR\u0016\u0010 \u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010fR$\u0010x\u001a\u0004\u0018\u00010w8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008x\u0010y\u001a\u0004\u0008z\u0010{\"\u0004\u0008|\u0010}R%\u0010~\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0013\n\u0004\u0008~\u0010r\u001a\u0004\u0008\u007f\u0010(\"\u0005\u0008\u0080\u0001\u0010\u0015R8\u0010\u0082\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u000201\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0082\u0001\u0010\u0083\u0001\u001a\u0006\u0008\u0084\u0001\u0010\u0085\u0001\"\u0006\u0008\u0086\u0001\u0010\u0087\u0001R(\u0010\u0088\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0088\u0001\u0010\u0083\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008b\u0001\u001a\u00020\\8\u0006\u00a2\u0006\u0010\n\u0006\u0008\u008b\u0001\u0010\u008c\u0001\u001a\u0006\u0008\u008d\u0001\u0010\u008e\u0001R5\u0010\u0091\u0001\u001a \u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\\0\u008f\u0001j\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\\`\u0090\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0091\u0001\u0010\u0092\u0001\u00a8\u0006\u0095\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;",
        "Lcom/airbnb/epoxy/Typed2EpoxyController;",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "Lcom/apple/android/music/common/U0;",
        "LHa/a;",
        "LHa/b;",
        "mSearchItemClickListener",
        "LHa/c;",
        "mSearchPlaylistEditListener",
        "LGa/a;",
        "mViewCtrl",
        "",
        "mIsLibrarySearchResult",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "<init>",
        "(LHa/b;LHa/c;LGa/a;ZLandroidx/lifecycle/C;)V",
        "",
        "currentSearchingTerm",
        "",
        "setCurrentSearchingTerm",
        "(Ljava/lang/String;)V",
        "isAddMusicMode",
        "setAddMusicMode",
        "(Z)V",
        "Lcom/apple/android/music/player/a;",
        "state",
        "setPlaybackState",
        "(Lcom/apple/android/music/player/a;)V",
        "appSearchResultsResponse",
        "addSocialItems",
        "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V",
        "isFirstLoad",
        "()Z",
        "isSocialItemsAdded",
        "firstLoad",
        "setFirstLoad",
        "hasResults",
        "hasMoreItems",
        "getNextPageUrl",
        "()Ljava/lang/String;",
        "getCurrentPageUrl",
        "viewState",
        "buildModels",
        "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/common/U0;)V",
        "Lcom/airbnb/epoxy/J;",
        "holder",
        "Lcom/airbnb/epoxy/w;",
        "boundModel",
        "",
        "position",
        "previouslyBoundModel",
        "onModelBound",
        "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V",
        "model",
        "onModelUnbound",
        "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "onPersistentIdUpdated",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;",
        "e",
        "onAddToLibrarySuccessMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;",
        "onRemoveFromLibrarySuccessMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;",
        "onRemoveFromLibraryFailedMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;",
        "onRemoveOfflineAvailableSuccessMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V",
        "item",
        "onAddToLibraryItemActionSwiped",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V",
        "onDownloadItemActionSwiped",
        "onDeleteFromLibraryItemActionSwiped",
        "onPlayNextItemActionSwiped",
        "onAddToQueueItemActionSwiped",
        "itemsCount",
        "()I",
        "isItemTitleNull",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "trackId",
        "",
        "trackPid",
        "Lt8/c;",
        "getTrackDownloadProgressListener",
        "(Ljava/lang/String;J)Lt8/c;",
        "uiItemPosition",
        "onSwipeAction",
        "putBackSwipedItem",
        "(I)V",
        "LHa/b;",
        "LHa/c;",
        "LGa/a;",
        "Z",
        "Landroidx/lifecycle/C;",
        "mAppSearchResultsResponse",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "Lz9/f;",
        "mSearchSectionType",
        "Lz9/f;",
        "getMSearchSectionType",
        "()Lz9/f;",
        "setMSearchSectionType",
        "(Lz9/f;)V",
        "nextPageUrl",
        "Ljava/lang/String;",
        "socialItemsLimit",
        "I",
        "mCurrentlySearchingTerm",
        "socialItemOffset",
        "LN8/d;",
        "impressionLogger",
        "LN8/d;",
        "getImpressionLogger",
        "()LN8/d;",
        "setImpressionLogger",
        "(LN8/d;)V",
        "mParentId",
        "getMParentId",
        "setMParentId",
        "",
        "idsToIndex",
        "Ljava/util/Map;",
        "getIdsToIndex",
        "()Ljava/util/Map;",
        "setIdsToIndex",
        "(Ljava/util/Map;)V",
        "idsVisible",
        "playbackState",
        "Lcom/apple/android/music/player/a;",
        "containerDownloadProgressListener",
        "Lt8/c;",
        "getContainerDownloadProgressListener",
        "()Lt8/c;",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "trackProgressListenerMap",
        "Ljava/util/HashMap;",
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

.field public static final Companion:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$a;

.field private static final SEARCH_RESULTS_LIMIT:I = 0x26

.field private static final SOCIAL_ITEMS_LIMIT:I = 0x64

.field private static final TAG:Ljava/lang/String; = "SearchResultsEpoxyController"


# instance fields
.field private final containerDownloadProgressListener:Lt8/c;

.field private idsToIndex:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private idsVisible:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private impressionLogger:LN8/d;

.field private isAddMusicMode:Z

.field private isFirstLoad:Z

.field private isSocialItemsAdded:Z

.field private mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private mCurrentlySearchingTerm:Ljava/lang/String;

.field private final mIsLibrarySearchResult:Z

.field private mParentId:Ljava/lang/String;

.field private final mSearchItemClickListener:LHa/b;

.field private final mSearchPlaylistEditListener:LHa/c;

.field public mSearchSectionType:Lz9/f;

.field private final mViewCtrl:LGa/a;

.field private nextPageUrl:Ljava/lang/String;

.field private playbackState:Lcom/apple/android/music/player/a;

.field private socialItemOffset:I

.field private socialItemsLimit:I

.field private final trackProgressListenerMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lt8/c;",
            ">;"
        }
    .end annotation
.end field

.field private final viewLifecycleOwner:Landroidx/lifecycle/C;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->Companion:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LHa/b;LHa/c;LGa/a;ZLandroidx/lifecycle/C;)V
    .locals 1

    .line 1
    const-string v0, "mViewCtrl"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewLifecycleOwner"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/airbnb/epoxy/Typed2EpoxyController;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 19
    .line 20
    iput-boolean p4, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mIsLibrarySearchResult:Z

    .line 21
    .line 22
    iput-object p5, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 23
    .line 24
    const/4 p1, 0x5

    .line 25
    iput p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->socialItemOffset:I

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    iput-boolean p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isFirstLoad:Z

    .line 29
    .line 30
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 36
    .line 37
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsVisible:Ljava/util/Map;

    .line 43
    .line 44
    sget-object p1, Lcom/apple/android/music/player/a;->g:Lcom/apple/android/music/player/a;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->playbackState:Lcom/apple/android/music/player/a;

    .line 47
    .line 48
    new-instance p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$c;

    .line 49
    .line 50
    invoke-direct {p1, p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$c;-><init>(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;)V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->containerDownloadProgressListener:Lt8/c;

    .line 54
    .line 55
    new-instance p1, Ljava/util/HashMap;

    .line 56
    .line 57
    const/16 p2, 0xa

    .line 58
    .line 59
    invoke-direct {p1, p2}, Ljava/util/HashMap;-><init>(I)V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->trackProgressListenerMap:Ljava/util/HashMap;

    .line 63
    .line 64
    return-void
.end method

.method public static synthetic a(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->onModelBound$lambda$21(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$getMAppSearchResultsResponse$p(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getTrackDownloadProgressListener(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;Ljava/lang/String;J)Lt8/c;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->getTrackDownloadProgressListener(Ljava/lang/String;J)Lt8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTrackProgressListenerMap$p(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->trackProgressListenerMap:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->buildModels$lambda$18$lambda$9$lambda$6(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$18$lambda$17(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;LFa/n;LFa/c;I)V
    .locals 1

    .line 1
    invoke-virtual {p3}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/C;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p3}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/D;

    .line 18
    .line 19
    invoke-direct {v0, p4, p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/D;-><init>(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, v0}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p3}, LFa/c;->i()Landroid/widget/ImageView;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    new-instance p3, Lcom/apple/android/music/search/fragments/viewpager/E;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-direct {p3, p1, p0, p4, v0}, Lcom/apple/android/music/search/fragments/viewpager/E;-><init>(Lcom/airbnb/epoxy/r;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private static final buildModels$lambda$18$lambda$17$lambda$14(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private static final buildModels$lambda$18$lambda$17$lambda$15(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    if-eqz p4, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-interface {p1, p0, p2}, LHa/c;->C0(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object p1, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-interface {p1, p0}, LHa/c;->U0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$18$lambda$17$lambda$16(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 2
    .line 3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, p3, p2, v0}, LGa/a;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final buildModels$lambda$18$lambda$9(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;LFa/g;LFa/c;I)V
    .locals 2

    .line 1
    invoke-virtual {p3}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/w;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lcom/apple/android/music/search/fragments/viewpager/w;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p3}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/x;

    .line 19
    .line 20
    invoke-direct {v0, p4, p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/x;-><init>(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, v0}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p3}, LFa/c;->i()Landroid/widget/ImageView;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    new-instance p3, Lcom/apple/android/music/search/fragments/viewpager/y;

    .line 31
    .line 32
    invoke-direct {p3, p4, p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/y;-><init>(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private static final buildModels$lambda$18$lambda$9$lambda$6(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private static final buildModels$lambda$18$lambda$9$lambda$7(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    if-eqz p4, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-interface {p1, p0, p2}, LHa/c;->C0(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object p1, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-interface {p1, p0}, LHa/c;->U0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$18$lambda$9$lambda$8(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 2
    .line 3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, p3, p2, v0}, LGa/a;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;LFa/g;LFa/c;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->buildModels$lambda$18$lambda$9(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;LFa/g;LFa/c;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->onModelBound$lambda$19(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->buildModels$lambda$18$lambda$9$lambda$8(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->buildModels$lambda$18$lambda$9$lambda$7(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;LFa/n;LFa/c;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->buildModels$lambda$18$lambda$17(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;LFa/n;LFa/c;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getTrackDownloadProgressListener(Ljava/lang/String;J)Lt8/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->trackProgressListenerMap:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->trackProgressListenerMap:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    check-cast p0, Lt8/c;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$d;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$d;-><init>(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;Ljava/lang/String;J)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->trackProgressListenerMap:Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method public static synthetic h(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->buildModels$lambda$18$lambda$17$lambda$15(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->buildModels$lambda$18$lambda$17$lambda$14(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final isItemTitleNull(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/16 v0, 0xf

    .line 6
    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_2

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-ne p0, v0, :cond_3

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 p0, 0x0

    .line 39
    :goto_0
    if-nez p0, :cond_3

    .line 40
    .line 41
    :cond_2
    const/4 p0, 0x1

    .line 42
    return p0

    .line 43
    :cond_3
    const/4 p0, 0x0

    .line 44
    return p0
.end method

.method private final itemsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public static synthetic j(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->buildModels$lambda$18$lambda$17$lambda$16(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final onModelBound$lambda$19(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/view/View;)V
    .locals 3

    .line 1
    instance-of v0, p0, LFa/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 7
    .line 8
    move-object v2, p0

    .line 9
    check-cast v2, LFa/n;

    .line 10
    .line 11
    iget-object v2, v2, LFa/m;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v2, p3, p2, v1}, LGa/a;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    instance-of v0, p0, LFa/g;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    check-cast p0, LFa/g;

    .line 24
    .line 25
    iget-object p0, p0, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    iget-boolean v0, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mIsLibrarySearchResult:Z

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setFromLibrary(Ljava/lang/Boolean;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-interface {v0, p0}, LHa/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object p1, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 44
    .line 45
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p0, p3, p2, v1}, LGa/a;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    return-void
.end method

.method private static final onModelBound$lambda$21(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/view/View;)Z
    .locals 3

    .line 1
    instance-of v0, p0, LFa/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 7
    .line 8
    move-object v2, p0

    .line 9
    check-cast v2, LFa/n;

    .line 10
    .line 11
    iget-object v2, v2, LFa/m;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v2, p3, p2, v1}, LGa/a;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    instance-of v0, p0, LFa/g;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    check-cast p0, LFa/g;

    .line 24
    .line 25
    iget-object p0, p0, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 28
    .line 29
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p0, p3, p2, v1}, LGa/a;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 33
    .line 34
    .line 35
    :cond_1
    const/4 p0, 0x1

    .line 36
    return p0
.end method

.method private final onSwipeAction(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 5

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    goto :goto_0

    .line 23
    :cond_2
    move-object v2, v1

    .line 24
    :goto_0
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/Integer;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_3
    move-object v0, v1

    .line 32
    :goto_1
    if-eqz v0, :cond_4

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 39
    .line 40
    if-eqz v2, :cond_4

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    if-eqz v2, :cond_4

    .line 47
    .line 48
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_4
    move-object v0, v1

    .line 56
    :goto_2
    invoke-direct {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->putBackSwipedItem(I)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    if-eqz p2, :cond_b

    .line 64
    .line 65
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 66
    .line 67
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    const/4 v2, 0x1

    .line 72
    if-ne p2, v2, :cond_b

    .line 73
    .line 74
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    if-eqz v3, :cond_5

    .line 87
    .line 88
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    goto :goto_3

    .line 93
    :cond_5
    move v3, v2

    .line 94
    :goto_3
    if-eqz v3, :cond_8

    .line 95
    .line 96
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    if-eqz v0, :cond_6

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    goto :goto_4

    .line 107
    :cond_6
    move-object v4, v1

    .line 108
    :goto_4
    invoke-static {v3, v4}, Lcom/apple/android/music/metrics/b;->O(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    const-string v3, "getContext(...)"

    .line 116
    .line 117
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    if-eqz v0, :cond_7

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    :cond_7
    const-string v3, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem"

    .line 127
    .line 128
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    check-cast v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 132
    .line 133
    const/16 v3, 0x1c

    .line 134
    .line 135
    invoke-static {p2, v1, v2, v3}, Lcom/apple/android/music/download/controller/a;->d(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZI)V

    .line 136
    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_8
    if-eqz v0, :cond_9

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    :cond_9
    invoke-virtual {p2, v1}, LGa/e;->w0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 146
    .line 147
    .line 148
    :goto_5
    if-eqz p1, :cond_a

    .line 149
    .line 150
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    invoke-static {v0, p1}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 155
    .line 156
    .line 157
    :cond_a
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 158
    .line 159
    sget-object p2, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 160
    .line 161
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :cond_b
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 166
    .line 167
    if-eqz p0, :cond_c

    .line 168
    .line 169
    invoke-interface {p0}, LHa/b;->c0()V

    .line 170
    .line 171
    .line 172
    :cond_c
    return-void
.end method

.method private final putBackSwipedItem(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->hasPendingModelBuild()Z

    .line 11
    .line 12
    .line 13
    if-ltz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 20
    .line 21
    if-ge p1, v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->hasPendingModelBuild()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->notifyModelChanged(I)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method


# virtual methods
.method public final addSocialItems(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isSocialItemsAdded:Z

    .line 6
    .line 7
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x64

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getSearchSocialResultLimit()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-lez v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getSearchSocialResultLimit()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    :cond_1
    iput v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->socialItemsLimit:I

    .line 26
    .line 27
    sget-object v0, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 28
    .line 29
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public buildModels(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/common/U0;)V
    .locals 8

    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-interface {v1}, Ljava/util/List;->size()I

    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->getMSearchSectionType()Lz9/f;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    if-nez p2, :cond_1

    const/4 v1, -0x1

    goto :goto_0

    .line 3
    :cond_1
    sget-object v1, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$b;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    :goto_0
    const/4 v2, 0x0

    const/4 v3, 0x2

    if-eq v1, v0, :cond_b

    if-eq v1, v3, :cond_2

    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    return-void

    .line 5
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    if-eqz p2, :cond_8

    if-eqz p1, :cond_3

    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    move-result-object p2

    if-nez p2, :cond_4

    :cond_3
    sget-object p2, Lbi/x;->a:Lbi/x;

    .line 7
    :cond_4
    move-object v1, p2

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6

    .line 8
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    move-result-object v4

    if-eqz v4, :cond_5

    check-cast v4, Ljava/util/Collection;

    check-cast p2, Ljava/lang/Iterable;

    invoke-static {p2, v4}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-static {p2}, Lbi/v;->U(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p2

    goto :goto_1

    :cond_5
    move-object p2, v2

    :goto_1
    invoke-virtual {v1, p2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 9
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    if-eqz p2, :cond_9

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getNext()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_7
    move-object v1, v2

    :goto_2
    invoke-virtual {p2, v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setNext(Ljava/lang/String;)V

    goto :goto_3

    .line 10
    :cond_8
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :cond_9
    :goto_3
    if-eqz p1, :cond_a

    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getNext()Ljava/lang/String;

    move-result-object p1

    goto :goto_4

    :cond_a
    move-object p1, v2

    :goto_4
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->nextPageUrl:Ljava/lang/String;

    goto :goto_5

    .line 12
    :cond_b
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 13
    :goto_5
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->getMSearchSectionType()Lz9/f;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    if-eqz p1, :cond_c

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    move-result-object p1

    goto :goto_6

    :cond_c
    move-object p1, v2

    .line 15
    :goto_6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->getMSearchSectionType()Lz9/f;

    move-result-object p2

    sget-object v1, Lz9/f;->TOP_RESULTS:Lz9/f;

    if-ne p2, v1, :cond_11

    iget-boolean p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isAddMusicMode:Z

    if-eqz p2, :cond_11

    .line 16
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    if-eqz p1, :cond_10

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_10

    check-cast p1, Ljava/lang/Iterable;

    .line 17
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 18
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_d
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v5

    const/4 v6, 0x4

    if-eq v5, v6, :cond_e

    .line 20
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v5

    const/4 v6, 0x3

    if-eq v5, v6, :cond_e

    .line 21
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v5

    if-eq v5, v0, :cond_e

    .line 22
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v4

    if-ne v4, v3, :cond_d

    .line 23
    :cond_e
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_f
    move-object p1, p2

    goto :goto_8

    :cond_10
    move-object p1, v2

    :cond_11
    :goto_8
    if-eqz p1, :cond_24

    .line 24
    check-cast p1, Ljava/lang/Iterable;

    .line 25
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 p2, 0x0

    move v1, p2

    :goto_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_24

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v1, 0x1

    if-ltz v1, :cond_23

    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz v3, :cond_12

    .line 26
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v5

    goto :goto_a

    :cond_12
    move-object v5, v2

    :goto_a
    if-eqz v5, :cond_22

    invoke-direct {p0, v3}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isItemTitleNull(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v5

    if-nez v5, :cond_22

    .line 27
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_13

    .line 28
    iget-object v6, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsToIndex:Ljava/util/Map;

    if-eqz v6, :cond_13

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v6, v5, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->getMSearchSectionType()Lz9/f;

    move-result-object v5

    sget-object v6, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController$b;->b:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    const/4 v6, 0x0

    if-ne v5, v0, :cond_1b

    .line 30
    new-instance v5, LFa/g;

    invoke-direct {v5, v3}, LFa/g;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 31
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 32
    iput-object v7, v5, Lc8/h;->l:Landroidx/lifecycle/C;

    .line 33
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    if-eqz v7, :cond_14

    invoke-interface {v7, v3}, LHa/c;->isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;

    move-result-object v7

    if-eqz v7, :cond_14

    .line 34
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    .line 35
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 36
    iput-boolean v7, v5, LFa/f;->Q:Z

    .line 37
    :cond_14
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object v7

    if-eqz v7, :cond_15

    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getSnippets()Ljava/util/List;

    move-result-object v7

    if-eqz v7, :cond_15

    invoke-static {v7}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    if-eqz v7, :cond_15

    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    move-result-object v7

    goto :goto_b

    :cond_15
    move-object v7, v2

    .line 38
    :goto_b
    iput-object v7, v5, LFa/f;->W:Ljava/lang/String;

    .line 39
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v7

    .line 40
    iput-boolean v7, v5, LFa/f;->V:Z

    .line 41
    iget-boolean v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isAddMusicMode:Z

    .line 42
    iput-boolean v7, v5, LFa/f;->L:Z

    .line 43
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->playbackState:Lcom/apple/android/music/player/a;

    invoke-virtual {v7, v3}, Lcom/apple/android/music/player/a;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v7

    .line 44
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 45
    iput-boolean v7, v5, LFa/f;->X:Z

    .line 46
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    move-result v7

    if-eqz v7, :cond_18

    .line 47
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    if-eqz v7, :cond_16

    invoke-interface {v7, v3}, LHa/c;->Y0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v7

    goto :goto_c

    :cond_16
    move v7, p2

    :goto_c
    xor-int/2addr v7, v0

    .line 48
    iput-boolean v7, v5, LFa/f;->M:Z

    .line 49
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v7

    if-eqz v7, :cond_17

    .line 50
    sget-object v7, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    move-result v7

    .line 51
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 52
    invoke-virtual {v5, v7}, LFa/g;->O(I)V

    goto :goto_d

    .line 53
    :cond_17
    invoke-virtual {v5, p2}, LFa/g;->O(I)V

    goto :goto_d

    .line 54
    :cond_18
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 55
    invoke-virtual {v5, p2}, LFa/g;->O(I)V

    .line 56
    :goto_d
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v7

    if-eqz v7, :cond_19

    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    move-result v7

    if-ne v7, v0, :cond_19

    .line 57
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v7

    if-eqz v7, :cond_1a

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v7, v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    goto :goto_e

    .line 58
    :cond_19
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v6

    if-eqz v6, :cond_1a

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDownloadProgress()Ljava/lang/Float;

    move-result-object v6

    if-eqz v6, :cond_1a

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    .line 59
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 60
    iput v6, v5, LFa/f;->T:F

    .line 61
    :cond_1a
    :goto_e
    new-instance v6, Landroidx/car/app/m;

    invoke-direct {v6, v3, p0}, Landroidx/car/app/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 62
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 63
    iput-object v6, v5, LFa/g;->Y:Lcom/airbnb/epoxy/b0;

    .line 64
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v3

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 65
    invoke-virtual {v5, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 66
    invoke-virtual {p0, v5}, Lcom/airbnb/epoxy/r;->addInternal(Lcom/airbnb/epoxy/w;)V

    .line 67
    invoke-virtual {v5, p0}, Lcom/airbnb/epoxy/w;->e(Lcom/airbnb/epoxy/r;)V

    goto/16 :goto_12

    .line 68
    :cond_1b
    new-instance v5, LFa/n;

    .line 69
    invoke-direct {v5}, Lc8/h;-><init>()V

    .line 70
    iput-object v3, v5, LFa/m;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 71
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v5, LFa/m;->y:Ljava/lang/String;

    .line 72
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 73
    iput-object v7, v5, Lc8/h;->l:Landroidx/lifecycle/C;

    .line 74
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v7

    .line 75
    iput-boolean v7, v5, LFa/m;->T:Z

    .line 76
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    if-eqz v7, :cond_1c

    invoke-interface {v7, v3}, LHa/c;->isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;

    move-result-object v7

    if-eqz v7, :cond_1c

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    .line 77
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 78
    iput-boolean v7, v5, LFa/m;->M:Z

    .line 79
    :cond_1c
    iget-boolean v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isAddMusicMode:Z

    .line 80
    iput-boolean v7, v5, LFa/m;->L:Z

    .line 81
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->playbackState:Lcom/apple/android/music/player/a;

    invoke-virtual {v7, v3}, Lcom/apple/android/music/player/a;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v7

    .line 82
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 83
    iput-boolean v7, v5, LFa/m;->V:Z

    .line 84
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    move-result v7

    if-eqz v7, :cond_1f

    .line 85
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    if-eqz v7, :cond_1d

    invoke-interface {v7, v3}, LHa/c;->Y0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v7

    goto :goto_f

    :cond_1d
    move v7, p2

    :goto_f
    xor-int/2addr v7, v0

    .line 86
    iput-boolean v7, v5, LFa/m;->U:Z

    .line 87
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v7

    if-eqz v7, :cond_1e

    .line 88
    sget-object v7, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    move-result v7

    .line 89
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 90
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 91
    iput v7, v5, LFa/m;->H:I

    goto :goto_10

    .line 92
    :cond_1e
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 93
    iput p2, v5, LFa/m;->H:I

    goto :goto_10

    .line 94
    :cond_1f
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 95
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 96
    iput p2, v5, LFa/m;->H:I

    .line 97
    :goto_10
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v7

    if-eqz v7, :cond_20

    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    move-result v7

    if-ne v7, v0, :cond_20

    .line 98
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v7

    if-eqz v7, :cond_21

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v7, v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    goto :goto_11

    .line 99
    :cond_20
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v6

    if-eqz v6, :cond_21

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDownloadProgress()Ljava/lang/Float;

    move-result-object v6

    if-eqz v6, :cond_21

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    .line 100
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 101
    iput v6, v5, LFa/m;->Q:F

    .line 102
    :cond_21
    :goto_11
    new-instance v6, Lcom/apple/android/music/search/fragments/viewpager/B;

    invoke-direct {v6, v3, p0}, Lcom/apple/android/music/search/fragments/viewpager/B;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;)V

    .line 103
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 104
    iput-object v6, v5, LFa/n;->W:Lcom/apple/android/music/search/fragments/viewpager/B;

    .line 105
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v3

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 106
    invoke-virtual {v5, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 107
    invoke-virtual {p0, v5}, Lcom/airbnb/epoxy/r;->addInternal(Lcom/airbnb/epoxy/w;)V

    .line 108
    invoke-virtual {v5, p0}, Lcom/airbnb/epoxy/w;->e(Lcom/airbnb/epoxy/r;)V

    :cond_22
    :goto_12
    move v1, v4

    goto/16 :goto_9

    .line 109
    :cond_23
    invoke-static {}, Lbi/o;->z()V

    throw v2

    :cond_24
    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    check-cast p2, Lcom/apple/android/music/common/U0;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->buildModels(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/common/U0;)V

    return-void
.end method

.method public final getContainerDownloadProgressListener()Lt8/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->containerDownloadProgressListener:Lt8/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurrentPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getHref()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getIdsToIndex()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMParentId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mParentId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMSearchSectionType()Lz9/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchSectionType:Lz9/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "mSearchSectionType"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getNextPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->nextPageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasMoreItems()Z
    .locals 3

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getSearchResultsLimit()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-lez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getSearchResultsLimit()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 v0, 0x26

    .line 19
    .line 20
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->nextPageUrl:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->itemsCount()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iget v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->socialItemsLimit:I

    .line 38
    .line 39
    add-int/2addr v0, v2

    .line 40
    iget p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->socialItemOffset:I

    .line 41
    .line 42
    add-int/2addr v0, p0

    .line 43
    if-ge v1, v0, :cond_2

    .line 44
    .line 45
    const/4 p0, 0x1

    .line 46
    return p0

    .line 47
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 48
    return p0
.end method

.method public final hasResults()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    check-cast p0, Ljava/util/Collection;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    if-eqz p0, :cond_2

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    :goto_1
    move p0, v0

    .line 26
    :goto_2
    xor-int/2addr p0, v0

    .line 27
    return p0
.end method

.method public final isFirstLoad()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isFirstLoad:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isSocialItemsAdded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isSocialItemsAdded:Z

    .line 2
    .line 3
    return p0
.end method

.method public onAddToLibraryItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->onSwipeAction(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/lang/Integer;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p1, v1

    .line 21
    :goto_0
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    move-object v1, p1

    .line 42
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    :cond_1
    if-eqz v1, :cond_2

    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 47
    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    invoke-interface {p0, v1}, LHa/b;->Y(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method

.method public onAddToQueueItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/r;->X(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 15
    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    invoke-interface {p1}, LHa/b;->c0()V

    .line 19
    .line 20
    .line 21
    :cond_2
    :goto_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->putBackSwipedItem(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/r;->onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    instance-of p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    check-cast p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    :goto_0
    if-eqz p0, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->b0:Z

    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public onDeleteFromLibraryItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_4

    .line 21
    .line 22
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x1

    .line 29
    if-ne v0, v1, :cond_4

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 32
    .line 33
    iget-boolean v1, v0, Lcom/apple/android/music/common/r;->H:Z

    .line 34
    .line 35
    if-nez p1, :cond_3

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    const/4 v2, 0x0

    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/music/common/r;->v0(Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 49
    .line 50
    if-eqz p1, :cond_5

    .line 51
    .line 52
    invoke-interface {p1}, LHa/b;->c0()V

    .line 53
    .line 54
    .line 55
    :cond_5
    :goto_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->putBackSwipedItem(I)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public onDownloadItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->onSwipeAction(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;I",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    const-string v4, "holder"

    .line 10
    .line 11
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "boundModel"

    .line 15
    .line 16
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v4, Lcom/apple/android/music/search/fragments/viewpager/z;

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    invoke-direct {v4, v3, v5, v2, v0}, Lcom/apple/android/music/search/fragments/viewpager/z;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 26
    .line 27
    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    new-instance v4, Lcom/apple/android/music/search/fragments/viewpager/A;

    .line 31
    .line 32
    invoke-direct {v4, v3, v5, v2, v0}, Lcom/apple/android/music/search/fragments/viewpager/A;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v4}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 36
    .line 37
    .line 38
    instance-of v1, v2, LFa/n;

    .line 39
    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    move-object v1, v2

    .line 43
    check-cast v1, LFa/n;

    .line 44
    .line 45
    iget-object v1, v1, LFa/m;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 v1, 0x0

    .line 49
    :goto_0
    instance-of v5, v2, LFa/g;

    .line 50
    .line 51
    if-eqz v5, :cond_1

    .line 52
    .line 53
    move-object v1, v2

    .line 54
    check-cast v1, LFa/g;

    .line 55
    .line 56
    iget-object v1, v1, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    :cond_1
    if-eqz v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    iget-object v5, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsVisible:Ljava/util/Map;

    .line 67
    .line 68
    if-eqz v5, :cond_2

    .line 69
    .line 70
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-interface {v5, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    :cond_2
    new-instance v2, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    new-instance v5, Ljava/util/ArrayList;

    .line 81
    .line 82
    const/4 v6, 0x1

    .line 83
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 84
    .line 85
    .line 86
    if-eqz v1, :cond_3

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    const/4 v6, 0x0

    .line 94
    :goto_1
    iget-boolean v7, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mIsLibrarySearchResult:Z

    .line 95
    .line 96
    const-string v8, ""

    .line 97
    .line 98
    const-string v9, "libraryItem"

    .line 99
    .line 100
    if-eqz v7, :cond_4

    .line 101
    .line 102
    move-object v7, v9

    .line 103
    move-object v10, v7

    .line 104
    move-object v11, v10

    .line 105
    goto :goto_5

    .line 106
    :cond_4
    if-eqz v1, :cond_5

    .line 107
    .line 108
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    goto :goto_2

    .line 117
    :cond_5
    const/4 v7, 0x0

    .line 118
    :goto_2
    if-eqz v7, :cond_6

    .line 119
    .line 120
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    sget-object v10, LN8/c;->Companion:LN8/c$c;

    .line 125
    .line 126
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    invoke-static {v7}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    goto :goto_3

    .line 134
    :cond_6
    const/4 v7, 0x0

    .line 135
    :goto_3
    if-eqz v1, :cond_7

    .line 136
    .line 137
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    goto :goto_4

    .line 142
    :cond_7
    const/4 v10, 0x0

    .line 143
    :goto_4
    if-eqz v1, :cond_8

    .line 144
    .line 145
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 146
    .line 147
    .line 148
    move-result-object v11

    .line 149
    if-eqz v11, :cond_8

    .line 150
    .line 151
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getSnippets()Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    if-eqz v11, :cond_8

    .line 156
    .line 157
    invoke-static {v11}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    check-cast v11, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 162
    .line 163
    if-eqz v11, :cond_8

    .line 164
    .line 165
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v11

    .line 169
    if-nez v11, :cond_9

    .line 170
    .line 171
    :cond_8
    move-object v11, v8

    .line 172
    :cond_9
    :goto_5
    new-instance v12, Ljava/util/HashMap;

    .line 173
    .line 174
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 175
    .line 176
    .line 177
    iget-boolean v13, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mIsLibrarySearchResult:Z

    .line 178
    .line 179
    const-string v14, "playType"

    .line 180
    .line 181
    const-string v15, "artistName"

    .line 182
    .line 183
    const-string v4, "name"

    .line 184
    .line 185
    move-object/from16 p2, v1

    .line 186
    .line 187
    const-string v1, "lyricSnippet"

    .line 188
    .line 189
    move-object/from16 p4, v8

    .line 190
    .line 191
    const/4 v8, 0x0

    .line 192
    if-nez v13, :cond_10

    .line 193
    .line 194
    if-eqz p2, :cond_a

    .line 195
    .line 196
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 197
    .line 198
    .line 199
    move-result-object v9

    .line 200
    if-eqz v9, :cond_a

    .line 201
    .line 202
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getSnippets()Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object v9

    .line 206
    if-eqz v9, :cond_a

    .line 207
    .line 208
    invoke-static {v8, v9}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_a
    const/4 v9, 0x0

    .line 216
    :goto_6
    if-eqz v9, :cond_b

    .line 217
    .line 218
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v9

    .line 222
    if-nez v9, :cond_c

    .line 223
    .line 224
    :cond_b
    move-object/from16 v9, p4

    .line 225
    .line 226
    :cond_c
    invoke-virtual {v12, v1, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    if-eqz p2, :cond_d

    .line 230
    .line 231
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    if-nez v1, :cond_e

    .line 236
    .line 237
    :cond_d
    move-object/from16 v1, p4

    .line 238
    .line 239
    :cond_e
    invoke-virtual {v12, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    sget-object v1, LN8/c;->Companion:LN8/c$c;

    .line 243
    .line 244
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    invoke-static/range {p2 .. p2}, LN8/c$c;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    if-nez v1, :cond_f

    .line 252
    .line 253
    move-object/from16 v1, p4

    .line 254
    .line 255
    :cond_f
    invoke-virtual {v12, v15, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    invoke-static/range {p2 .. p2}, LN8/c$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-eqz v1, :cond_11

    .line 263
    .line 264
    const-string v1, "trackSelection"

    .line 265
    .line 266
    invoke-virtual {v12, v14, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    goto :goto_7

    .line 270
    :cond_10
    invoke-virtual {v12, v1, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v12, v4, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v12, v15, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    sget-object v1, LN8/c;->Companion:LN8/c$c;

    .line 280
    .line 281
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 282
    .line 283
    .line 284
    invoke-static/range {p2 .. p2}, LN8/c$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    if-eqz v1, :cond_11

    .line 289
    .line 290
    invoke-virtual {v12, v14, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    :cond_11
    :goto_7
    new-instance v1, LN8/c;

    .line 294
    .line 295
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 296
    .line 297
    .line 298
    new-instance v4, Ljava/util/ArrayList;

    .line 299
    .line 300
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 301
    .line 302
    .line 303
    iput-object v6, v1, LN8/c;->a:Ljava/lang/String;

    .line 304
    .line 305
    iput v8, v1, LN8/c;->b:I

    .line 306
    .line 307
    const-string v4, "ContentListItem"

    .line 308
    .line 309
    iput-object v4, v1, LN8/c;->c:Ljava/lang/String;

    .line 310
    .line 311
    const/4 v4, 0x0

    .line 312
    iput-object v4, v1, LN8/c;->d:Ljava/lang/String;

    .line 313
    .line 314
    iput v3, v1, LN8/c;->e:I

    .line 315
    .line 316
    iput-object v2, v1, LN8/c;->f:Ljava/util/List;

    .line 317
    .line 318
    iput-object v4, v1, LN8/c;->g:Ljava/lang/Integer;

    .line 319
    .line 320
    iput-object v12, v1, LN8/c;->i:Ljava/util/Map;

    .line 321
    .line 322
    iput-object v4, v1, LN8/c;->j:Ljava/util/Map;

    .line 323
    .line 324
    iput-object v10, v1, LN8/c;->n:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v7, v1, LN8/c;->o:Ljava/lang/String;

    .line 327
    .line 328
    iput-object v5, v1, LN8/c;->k:Ljava/util/List;

    .line 329
    .line 330
    iput-object v4, v1, LN8/c;->p:Ljava/lang/String;

    .line 331
    .line 332
    iput-object v11, v1, LN8/c;->q:Ljava/lang/String;

    .line 333
    .line 334
    iput-boolean v8, v1, LN8/c;->r:Z

    .line 335
    .line 336
    iput-boolean v8, v1, LN8/c;->s:Z

    .line 337
    .line 338
    iput-object v4, v1, LN8/c;->l:LN8/c$d;

    .line 339
    .line 340
    iput-object v4, v1, LN8/c;->m:Ljava/lang/String;

    .line 341
    .line 342
    iput-object v4, v1, LN8/c;->h:Ljava/lang/String;

    .line 343
    .line 344
    iput-object v4, v1, LN8/c;->t:Ljava/lang/String;

    .line 345
    .line 346
    iget-boolean v2, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mIsLibrarySearchResult:Z

    .line 347
    .line 348
    iput-boolean v2, v1, LN8/c;->u:Z

    .line 349
    .line 350
    iget-object v2, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->impressionLogger:LN8/d;

    .line 351
    .line 352
    if-eqz v2, :cond_12

    .line 353
    .line 354
    iget-object v0, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mParentId:Ljava/lang/String;

    .line 355
    .line 356
    invoke-virtual {v2, v1, v0}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    :cond_12
    return-void
.end method

.method public onModelUnbound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "model"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p2, LFa/n;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    move-object v0, p2

    .line 17
    check-cast v0, LFa/n;

    .line 18
    .line 19
    iget-object v0, v0, LFa/m;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v0, v1

    .line 23
    :goto_0
    instance-of v2, p2, LFa/g;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    move-object v0, p2

    .line 28
    check-cast v0, LFa/g;

    .line 29
    .line 30
    iget-object v0, v0, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    :cond_1
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsVisible:Ljava/util/Map;

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-interface {v2, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Ljava/lang/Boolean;

    .line 49
    .line 50
    :cond_2
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    invoke-super {p0, p1, p2}, Lcom/airbnb/epoxy/r;->onModelUnbound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final onPersistentIdUpdated(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Integer;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object p1, v1

    .line 29
    :goto_0
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    move-object v1, p1

    .line 50
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 51
    .line 52
    :cond_1
    if-eqz v1, :cond_5

    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-nez p1, :cond_3

    .line 59
    .line 60
    new-instance p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 69
    .line 70
    .line 71
    move-result-wide v2

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    const-wide/16 v2, 0x0

    .line 74
    .line 75
    :goto_1
    invoke-direct {p1, v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 76
    .line 77
    .line 78
    :cond_3
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 85
    .line 86
    .line 87
    move-result-wide v2

    .line 88
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 89
    .line 90
    .line 91
    :cond_4
    const/4 v0, 0x1

    .line 92
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 102
    .line 103
    sget-object v0, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 104
    .line 105
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    return-void
.end method

.method public onPlayNextItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_2
    if-eqz p1, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mViewCtrl:LGa/a;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/r;->d0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 25
    .line 26
    if-eqz p1, :cond_4

    .line 27
    .line 28
    invoke-interface {p1}, LHa/b;->c0()V

    .line 29
    .line 30
    .line 31
    :cond_4
    :goto_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->putBackSwipedItem(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V
    .locals 6

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v2, p1, LE9/b;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/Integer;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, v1

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    move-object v1, v0

    .line 42
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    :cond_1
    if-eqz v1, :cond_7

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const/4 v2, 0x1

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 54
    .line 55
    .line 56
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 63
    .line 64
    .line 65
    :cond_3
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-nez v0, :cond_4

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    const-wide/16 v4, 0x0

    .line 77
    .line 78
    cmp-long v0, v2, v4

    .line 79
    .line 80
    if-nez v0, :cond_5

    .line 81
    .line 82
    iget-wide v2, p1, LE9/b;->b:J

    .line 83
    .line 84
    cmp-long p1, v2, v4

    .line 85
    .line 86
    if-eqz p1, :cond_5

    .line 87
    .line 88
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 89
    .line 90
    .line 91
    :cond_5
    :goto_1
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-eqz p1, :cond_6

    .line 96
    .line 97
    const/4 v0, 0x0

    .line 98
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 99
    .line 100
    .line 101
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 102
    .line 103
    sget-object v0, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 104
    .line 105
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_7
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 4

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/lang/Integer;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p1, v1

    .line 21
    :goto_0
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    move-object v1, p1

    .line 42
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    :cond_1
    if-eqz v1, :cond_5

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const/4 v0, 0x0

    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 54
    .line 55
    .line 56
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 63
    .line 64
    .line 65
    :cond_3
    const-wide/16 v2, 0x0

    .line 66
    .line 67
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 77
    .line 78
    .line 79
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 80
    .line 81
    sget-object v0, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 82
    .line 83
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_5
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/lang/Integer;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p1, v1

    .line 21
    :goto_0
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    move-object v1, p1

    .line 42
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    :cond_1
    if-eqz v1, :cond_4

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 54
    .line 55
    .line 56
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 64
    .line 65
    .line 66
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 67
    .line 68
    sget-object v0, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 69
    .line 70
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_4
    return-void
.end method

.method public final setAddMusicMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isAddMusicMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setCurrentSearchingTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mCurrentlySearchingTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setFirstLoad(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isFirstLoad:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setIdsToIndex(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public final setImpressionLogger(LN8/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    return-void
.end method

.method public final setMParentId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mParentId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setMSearchSectionType(Lz9/f;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mSearchSectionType:Lz9/f;

    .line 7
    .line 8
    return-void
.end method

.method public final setPlaybackState(Lcom/apple/android/music/player/a;)V
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->playbackState:Lcom/apple/android/music/player/a;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->playbackState:Lcom/apple/android/music/player/a;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/apple/android/music/player/a;->e(Lcom/apple/android/music/player/a;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->mAppSearchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object v0, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 22
    .line 23
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method
