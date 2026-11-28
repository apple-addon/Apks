.class public final Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;
.super Lcom/airbnb/epoxy/r;
.source "MusicApp"

# interfaces
.implements LHa/a;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010%\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ9\u0010%\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010!\u001a\u0006\u0012\u0002\u0008\u00030 2\u0006\u0010#\u001a\u00020\"2\u000c\u0010$\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010 H\u0014\u00a2\u0006\u0004\u0008%\u0010&J\u0015\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\'\u00a2\u0006\u0004\u0008)\u0010*J\u0015\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+\u00a2\u0006\u0004\u0008-\u0010.J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020/\u00a2\u0006\u0004\u00080\u00101J\u0015\u00103\u001a\u00020\u000f2\u0006\u0010,\u001a\u000202\u00a2\u0006\u0004\u00083\u00104J\u0015\u00106\u001a\u00020\u000f2\u0006\u0010,\u001a\u000205\u00a2\u0006\u0004\u00086\u00107J\u0017\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0014\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008<\u0010=J!\u0010>\u001a\u00020\u000f2\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0006\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008>\u0010?J!\u0010@\u001a\u00020\u000f2\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0006\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008@\u0010?J!\u0010A\u001a\u00020\u000f2\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0006\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008A\u0010?J!\u0010B\u001a\u00020\u000f2\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0006\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008B\u0010?J!\u0010C\u001a\u00020\u000f2\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0006\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008C\u0010?J\u0015\u0010D\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008D\u0010EJ\u001f\u0010K\u001a\u00020J2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0002\u00a2\u0006\u0004\u0008K\u0010LJ!\u0010M\u001a\u00020\u000f2\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0006\u0010#\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008M\u0010?R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010NR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010OR\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010TR$\u0010V\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008V\u0010W\u001a\u0004\u0008X\u0010Y\"\u0004\u0008Z\u0010[R0\u0010]\u001a\u0010\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\"\u0018\u00010\\8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008]\u0010^\u001a\u0004\u0008_\u0010`\"\u0004\u0008a\u0010bR\u0016\u0010c\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010dR\u0017\u0010e\u001a\u00020J8\u0006\u00a2\u0006\u000c\n\u0004\u0008e\u0010f\u001a\u0004\u0008g\u0010hR0\u0010k\u001a\u001e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020J0ij\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020J`j8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008k\u0010l\u00a8\u0006m"
    }
    d2 = {
        "Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;",
        "Lcom/airbnb/epoxy/r;",
        "LHa/a;",
        "LHa/b;",
        "mSearchItemClickListener",
        "LHa/c;",
        "mSearchPlaylistEditListener",
        "LGa/b;",
        "mViewCtrl",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "<init>",
        "(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V",
        "",
        "isAddMusicMode",
        "",
        "setAddMusicMode",
        "(Z)V",
        "Lcom/apple/android/music/player/a;",
        "state",
        "setPlaybackState",
        "(Lcom/apple/android/music/player/a;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "appSearchResultsResponse",
        "setData",
        "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V",
        "hasResults",
        "()Z",
        "buildModels",
        "()V",
        "Lcom/airbnb/epoxy/J;",
        "holder",
        "Lcom/airbnb/epoxy/w;",
        "boundModel",
        "",
        "position",
        "previouslyBoundModel",
        "onModelBound",
        "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "item",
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
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "isLibraryHintsEmpty",
        "()Ljava/lang/Boolean;",
        "onAddToLibraryItemActionSwiped",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V",
        "onDownloadItemActionSwiped",
        "onDeleteFromLibraryItemActionSwiped",
        "onPlayNextItemActionSwiped",
        "onAddToQueueItemActionSwiped",
        "putBackSwipedItem",
        "(I)V",
        "",
        "trackId",
        "",
        "trackPid",
        "Lt8/c;",
        "getTrackDownloadProgressListener",
        "(Ljava/lang/String;J)Lt8/c;",
        "onSwipeAction",
        "LHa/b;",
        "LHa/c;",
        "LGa/b;",
        "Landroidx/lifecycle/C;",
        "libraryTopHintsResponseApp",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "Z",
        "LN8/d;",
        "impressionLogger",
        "LN8/d;",
        "getImpressionLogger",
        "()LN8/d;",
        "setImpressionLogger",
        "(LN8/d;)V",
        "",
        "idsToIndex",
        "Ljava/util/Map;",
        "getIdsToIndex",
        "()Ljava/util/Map;",
        "setIdsToIndex",
        "(Ljava/util/Map;)V",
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

.field private impressionLogger:LN8/d;

.field private isAddMusicMode:Z

.field private libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private final mSearchItemClickListener:LHa/b;

.field private final mSearchPlaylistEditListener:LHa/c;

.field private final mViewCtrl:LGa/b;

.field private playbackState:Lcom/apple/android/music/player/a;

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
.method public constructor <init>(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V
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
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mViewCtrl:LGa/b;

    .line 19
    .line 20
    iput-object p4, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 21
    .line 22
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 28
    .line 29
    sget-object p1, Lcom/apple/android/music/player/a;->g:Lcom/apple/android/music/player/a;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->playbackState:Lcom/apple/android/music/player/a;

    .line 32
    .line 33
    new-instance p1, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController$a;

    .line 34
    .line 35
    invoke-direct {p1, p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController$a;-><init>(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->containerDownloadProgressListener:Lt8/c;

    .line 39
    .line 40
    new-instance p1, Ljava/util/HashMap;

    .line 41
    .line 42
    const/16 p2, 0xa

    .line 43
    .line 44
    invoke-direct {p1, p2}, Ljava/util/HashMap;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->trackProgressListenerMap:Ljava/util/HashMap;

    .line 48
    .line 49
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;LFa/g;LFa/c;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->buildModels$lambda$12$lambda$11(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;LFa/g;LFa/c;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getLibraryTopHintsResponseApp$p(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTrackDownloadProgressListener(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Ljava/lang/String;J)Lt8/c;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->getTrackDownloadProgressListener(Ljava/lang/String;J)Lt8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTrackProgressListenerMap$p(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->trackProgressListenerMap:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->buildModels$lambda$12$lambda$11$lambda$10(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 2

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x6

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x7

    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/16 v1, 0x1a

    .line 25
    .line 26
    if-eq v0, v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/16 v1, 0x1e

    .line 33
    .line 34
    if-eq v0, v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    const/16 v0, 0x1b

    .line 41
    .line 42
    if-eq p0, v0, :cond_0

    .line 43
    .line 44
    const/4 p0, 0x1

    .line 45
    return p0

    .line 46
    :cond_0
    const/4 p0, 0x0

    .line 47
    return p0
.end method

.method private static final buildModels$lambda$1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 2

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/16 v0, 0xe

    .line 18
    .line 19
    if-eq p0, v0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method private static final buildModels$lambda$12$lambda$11(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;LFa/g;LFa/c;I)V
    .locals 1

    .line 1
    invoke-virtual {p3}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/t;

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
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/u;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1, p4}, Lcom/apple/android/music/search/fragments/viewpager/u;-><init>(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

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
    new-instance p3, Lcom/apple/android/music/listennow/D;

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    invoke-direct {p3, p0, p1, p4, v0}, Lcom/apple/android/music/listennow/D;-><init>(Ljava/lang/Object;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private static final buildModels$lambda$12$lambda$11$lambda$10(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mViewCtrl:LGa/b;

    .line 2
    .line 3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, p3, p2, v0}, LGa/b;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final buildModels$lambda$12$lambda$11$lambda$8(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private static final buildModels$lambda$12$lambda$11$lambda$9(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p4, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-interface {p0, p1, p2}, LHa/c;->C0(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-interface {p0, p1}, LHa/c;->U0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public static synthetic c(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onModelBound$lambda$16(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onModelBound$lambda$14(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->buildModels$lambda$12$lambda$11$lambda$9(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->buildModels$lambda$12$lambda$11$lambda$8(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getTrackDownloadProgressListener(Ljava/lang/String;J)Lt8/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->trackProgressListenerMap:Ljava/util/HashMap;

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
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->trackProgressListenerMap:Ljava/util/HashMap;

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
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController$b;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController$b;-><init>(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Ljava/lang/String;J)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->trackProgressListenerMap:Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method private static final onModelBound$lambda$14(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;ILandroid/view/View;)V
    .locals 3

    .line 1
    instance-of v0, p0, LFa/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LFa/g;

    .line 6
    .line 7
    iget-object v0, p0, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget-object v1, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mViewCtrl:LGa/b;

    .line 10
    .line 11
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v1, v0, p3, p2, v2}, LGa/b;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setFromLibrary(Ljava/lang/Boolean;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1, p0}, LHa/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method private static final onModelBound$lambda$16(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;ILandroid/view/View;)Z
    .locals 1

    .line 1
    instance-of v0, p0, LFa/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LFa/g;

    .line 6
    .line 7
    iget-object p0, p0, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mViewCtrl:LGa/b;

    .line 10
    .line 11
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, p0, p3, p2, v0}, LGa/b;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p0, 0x1

    .line 19
    return p0
.end method

.method private final onSwipeAction(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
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
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->putBackSwipedItem(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_2

    .line 19
    .line 20
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    const/4 v0, 0x1

    .line 27
    if-ne p2, v0, :cond_2

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mViewCtrl:LGa/b;

    .line 30
    .line 31
    invoke-static {p0, p1}, LGa/b;->z0(LGa/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 32
    .line 33
    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-static {p1, p0}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 45
    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    invoke-interface {p0}, LHa/b;->c0()V

    .line 49
    .line 50
    .line 51
    :cond_3
    return-void
.end method


# virtual methods
.method public buildModels()V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 3
    .line 4
    if-eqz v1, :cond_e

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_e

    .line 11
    .line 12
    check-cast v1, Ljava/lang/Iterable;

    .line 13
    .line 14
    new-instance v2, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_3

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    move-object v4, v3

    .line 34
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    iget-boolean v5, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->isAddMusicMode:Z

    .line 37
    .line 38
    if-eqz v5, :cond_1

    .line 39
    .line 40
    invoke-static {v4}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->buildModels$lambda$0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_0

    .line 45
    .line 46
    :cond_1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v5}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-nez v5, :cond_2

    .line 55
    .line 56
    invoke-static {v4}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->buildModels$lambda$1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_0

    .line 61
    .line 62
    :cond_2
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    new-instance v1, Ljava/util/HashSet;

    .line 67
    .line 68
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 69
    .line 70
    .line 71
    new-instance v3, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    :cond_4
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_5

    .line 85
    .line 86
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    move-object v5, v4

    .line 91
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 92
    .line 93
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-virtual {v1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_4

    .line 102
    .line 103
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_5
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    const/4 v2, 0x0

    .line 112
    move v3, v2

    .line 113
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-eqz v4, :cond_e

    .line 118
    .line 119
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    add-int/lit8 v5, v3, 0x1

    .line 124
    .line 125
    if-ltz v3, :cond_d

    .line 126
    .line 127
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 128
    .line 129
    new-instance v6, LFa/g;

    .line 130
    .line 131
    invoke-direct {v6, v4}, LFa/g;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 132
    .line 133
    .line 134
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 135
    .line 136
    iput-object v7, v6, Lc8/h;->l:Landroidx/lifecycle/C;

    .line 137
    .line 138
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    if-eqz v7, :cond_6

    .line 143
    .line 144
    iget-object v8, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 145
    .line 146
    if-eqz v8, :cond_6

    .line 147
    .line 148
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    invoke-interface {v8, v7, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    :cond_6
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    .line 156
    .line 157
    if-eqz v7, :cond_7

    .line 158
    .line 159
    invoke-interface {v7, v4}, LHa/c;->isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    if-eqz v7, :cond_7

    .line 164
    .line 165
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 170
    .line 171
    .line 172
    iput-boolean v7, v6, LFa/f;->Q:Z

    .line 173
    .line 174
    :cond_7
    iget-boolean v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->isAddMusicMode:Z

    .line 175
    .line 176
    iput-boolean v7, v6, LFa/f;->L:Z

    .line 177
    .line 178
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 179
    .line 180
    .line 181
    move-result v7

    .line 182
    iput-boolean v7, v6, LFa/f;->V:Z

    .line 183
    .line 184
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->playbackState:Lcom/apple/android/music/player/a;

    .line 185
    .line 186
    invoke-virtual {v7, v4}, Lcom/apple/android/music/player/a;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 187
    .line 188
    .line 189
    move-result v7

    .line 190
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 191
    .line 192
    .line 193
    iput-boolean v7, v6, LFa/f;->X:Z

    .line 194
    .line 195
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 196
    .line 197
    .line 198
    move-result v7

    .line 199
    if-eqz v7, :cond_a

    .line 200
    .line 201
    iget-object v7, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchPlaylistEditListener:LHa/c;

    .line 202
    .line 203
    if-eqz v7, :cond_8

    .line 204
    .line 205
    invoke-interface {v7, v4}, LHa/c;->Y0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    goto :goto_3

    .line 210
    :cond_8
    move v7, v0

    .line 211
    :goto_3
    xor-int/2addr v7, v0

    .line 212
    iput-boolean v7, v6, LFa/f;->M:Z

    .line 213
    .line 214
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    if-eqz v7, :cond_9

    .line 219
    .line 220
    sget-object v7, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 221
    .line 222
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    invoke-static {v4}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 226
    .line 227
    .line 228
    move-result v7

    .line 229
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v6, v7}, LFa/g;->O(I)V

    .line 233
    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_9
    invoke-virtual {v6, v2}, LFa/g;->O(I)V

    .line 237
    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_a
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v6, v2}, LFa/g;->O(I)V

    .line 244
    .line 245
    .line 246
    :goto_4
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 247
    .line 248
    .line 249
    move-result-object v7

    .line 250
    if-eqz v7, :cond_b

    .line 251
    .line 252
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 253
    .line 254
    .line 255
    move-result v7

    .line 256
    if-ne v7, v0, :cond_b

    .line 257
    .line 258
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 259
    .line 260
    .line 261
    move-result-object v7

    .line 262
    if-eqz v7, :cond_c

    .line 263
    .line 264
    const/4 v8, 0x0

    .line 265
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 266
    .line 267
    .line 268
    move-result-object v8

    .line 269
    invoke-virtual {v7, v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 270
    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_b
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 274
    .line 275
    .line 276
    move-result-object v7

    .line 277
    if-eqz v7, :cond_c

    .line 278
    .line 279
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDownloadProgress()Ljava/lang/Float;

    .line 280
    .line 281
    .line 282
    move-result-object v7

    .line 283
    if-eqz v7, :cond_c

    .line 284
    .line 285
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 286
    .line 287
    .line 288
    move-result v7

    .line 289
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 290
    .line 291
    .line 292
    iput v7, v6, LFa/f;->T:F

    .line 293
    .line 294
    :cond_c
    :goto_5
    new-instance v7, LJ4/X3;

    .line 295
    .line 296
    invoke-direct {v7, p0, v4}, LJ4/X3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 300
    .line 301
    .line 302
    iput-object v7, v6, LFa/g;->Y:Lcom/airbnb/epoxy/b0;

    .line 303
    .line 304
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v4

    .line 308
    new-instance v7, Ljava/lang/StringBuilder;

    .line 309
    .line 310
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    invoke-virtual {v6, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {p0, v6}, Lcom/airbnb/epoxy/r;->addInternal(Lcom/airbnb/epoxy/w;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v6, p0}, Lcom/airbnb/epoxy/w;->e(Lcom/airbnb/epoxy/r;)V

    .line 330
    .line 331
    .line 332
    move v3, v5

    .line 333
    goto/16 :goto_2

    .line 334
    .line 335
    :cond_d
    invoke-static {}, Lbi/o;->z()V

    .line 336
    .line 337
    .line 338
    const/4 p0, 0x0

    .line 339
    throw p0

    .line 340
    :cond_e
    return-void
.end method

.method public final getContainerDownloadProgressListener()Lt8/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->containerDownloadProgressListener:Lt8/c;

    .line 2
    .line 3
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
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasResults()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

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

.method public final isLibraryHintsEmpty()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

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
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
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
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onSwipeAction(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 12
    .line 13
    .line 14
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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->idsToIndex:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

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
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchItemClickListener:LHa/b;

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
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->putBackSwipedItem(I)V

    .line 12
    .line 13
    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mViewCtrl:LGa/b;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/r;->X(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 23
    .line 24
    if-eqz p0, :cond_3

    .line 25
    .line 26
    invoke-interface {p0}, LHa/b;->c0()V

    .line 27
    .line 28
    .line 29
    :cond_3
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
    .locals 2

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
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->putBackSwipedItem(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_3

    .line 19
    .line 20
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    const/4 v0, 0x1

    .line 27
    if-ne p2, v0, :cond_3

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mViewCtrl:LGa/b;

    .line 30
    .line 31
    iget-boolean p2, p0, Lcom/apple/android/music/common/r;->H:Z

    .line 32
    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 v0, 0x0

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/r;->v0(Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 47
    .line 48
    if-eqz p0, :cond_4

    .line 49
    .line 50
    invoke-interface {p0}, LHa/b;->c0()V

    .line 51
    .line 52
    .line 53
    :cond_4
    :goto_0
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
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onSwipeAction(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V
    .locals 7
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
    const-string p4, "holder"

    .line 2
    .line 3
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "boundModel"

    .line 7
    .line 8
    invoke-static {p2, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p4, Lcom/apple/android/music/search/fragments/viewpager/s;

    .line 12
    .line 13
    invoke-direct {p4, p2, p0, p3}, Lcom/apple/android/music/search/fragments/viewpager/s;-><init>(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {p1, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    new-instance p4, Lcom/apple/android/music/listennow/B;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-direct {p4, p3, v0, p2, p0}, Lcom/apple/android/music/listennow/B;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p4}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 28
    .line 29
    .line 30
    instance-of p1, p2, LFa/g;

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    check-cast p2, LFa/g;

    .line 35
    .line 36
    new-instance p1, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance p4, Ljava/util/ArrayList;

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    invoke-direct {p4, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iget-object p2, p2, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    new-instance v2, Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v3, "lyricSnippet"

    .line 59
    .line 60
    const-string v4, "libraryItem"

    .line 61
    .line 62
    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    const-string v3, "artistName"

    .line 66
    .line 67
    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    sget-object v3, LN8/c;->Companion:LN8/c$c;

    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    invoke-static {p2}, LN8/c$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_0

    .line 80
    .line 81
    const-string v3, "playType"

    .line 82
    .line 83
    const-string v5, "trackSelection"

    .line 84
    .line 85
    invoke-virtual {v2, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    :cond_0
    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    const/4 v5, 0x0

    .line 93
    if-nez v3, :cond_1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    move-object v2, v5

    .line 97
    :goto_0
    new-instance v3, LN8/c;

    .line 98
    .line 99
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    new-instance v6, Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 105
    .line 106
    .line 107
    iput-object v1, v3, LN8/c;->a:Ljava/lang/String;

    .line 108
    .line 109
    const/4 v1, 0x0

    .line 110
    iput v1, v3, LN8/c;->b:I

    .line 111
    .line 112
    const-string v6, "ContentListItem"

    .line 113
    .line 114
    iput-object v6, v3, LN8/c;->c:Ljava/lang/String;

    .line 115
    .line 116
    iput-object v5, v3, LN8/c;->d:Ljava/lang/String;

    .line 117
    .line 118
    iput p3, v3, LN8/c;->e:I

    .line 119
    .line 120
    iput-object p1, v3, LN8/c;->f:Ljava/util/List;

    .line 121
    .line 122
    iput-object v5, v3, LN8/c;->g:Ljava/lang/Integer;

    .line 123
    .line 124
    iput-object v2, v3, LN8/c;->i:Ljava/util/Map;

    .line 125
    .line 126
    iput-object v5, v3, LN8/c;->j:Ljava/util/Map;

    .line 127
    .line 128
    iput-object v4, v3, LN8/c;->n:Ljava/lang/String;

    .line 129
    .line 130
    iput-object v4, v3, LN8/c;->o:Ljava/lang/String;

    .line 131
    .line 132
    iput-object p4, v3, LN8/c;->k:Ljava/util/List;

    .line 133
    .line 134
    iput-object v5, v3, LN8/c;->p:Ljava/lang/String;

    .line 135
    .line 136
    iput-object v4, v3, LN8/c;->q:Ljava/lang/String;

    .line 137
    .line 138
    iput-boolean v1, v3, LN8/c;->r:Z

    .line 139
    .line 140
    iput-boolean v1, v3, LN8/c;->s:Z

    .line 141
    .line 142
    iput-object v5, v3, LN8/c;->l:LN8/c$d;

    .line 143
    .line 144
    iput-object v5, v3, LN8/c;->m:Ljava/lang/String;

    .line 145
    .line 146
    iput-object v5, v3, LN8/c;->h:Ljava/lang/String;

    .line 147
    .line 148
    iput-object v5, v3, LN8/c;->t:Ljava/lang/String;

    .line 149
    .line 150
    iput-boolean v0, v3, LN8/c;->u:Z

    .line 151
    .line 152
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->impressionLogger:LN8/d;

    .line 153
    .line 154
    if-eqz p0, :cond_2

    .line 155
    .line 156
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {p0, v3, p1}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    :cond_2
    return-void
.end method

.method public final onPersistentIdUpdated(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    const-string v0, "item"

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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->idsToIndex:Ljava/util/Map;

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
    move-result-object v2

    .line 21
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Integer;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v0, v1

    .line 29
    :goto_0
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 36
    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    move-object v1, v0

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
    move-result-object v0

    .line 58
    if-nez v0, :cond_3

    .line 59
    .line 60
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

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
    invoke-direct {v0, v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 76
    .line 77
    .line 78
    :cond_3
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_4

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 85
    .line 86
    .line 87
    move-result-wide v2

    .line 88
    invoke-virtual {v0, v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 89
    .line 90
    .line 91
    :cond_4
    const/4 p1, 0x1

    .line 92
    invoke-virtual {v0, p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 102
    .line 103
    .line 104
    :cond_5
    return-void
.end method

.method public onPlayNextItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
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
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->putBackSwipedItem(I)V

    .line 12
    .line 13
    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mViewCtrl:LGa/b;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/r;->d0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->mSearchItemClickListener:LHa/b;

    .line 23
    .line 24
    if-eqz p0, :cond_3

    .line 25
    .line 26
    invoke-interface {p0}, LHa/b;->c0()V

    .line 27
    .line 28
    .line 29
    :cond_3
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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->idsToIndex:Ljava/util/Map;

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
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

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
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 102
    .line 103
    .line 104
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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->idsToIndex:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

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
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 80
    .line 81
    .line 82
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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->idsToIndex:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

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
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 67
    .line 68
    .line 69
    :cond_4
    return-void
.end method

.method public final putBackSwipedItem(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->notifyModelChanged(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final setAddMusicMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->isAddMusicMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setData(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->libraryTopHintsResponseApp:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 4
    .line 5
    .line 6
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
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public final setImpressionLogger(LN8/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->playbackState:Lcom/apple/android/music/player/a;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->playbackState:Lcom/apple/android/music/player/a;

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
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->hasResults()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method
