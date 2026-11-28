.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;
.super Lcom/apple/android/music/common/BaseViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u000f2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u0015J\u0019\u0010 \u001a\u00020\u001f2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010%\u001a\u00020\u000f2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u001b\u0010*\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020)0(0\'H\u0002\u00a2\u0006\u0004\u0008*\u0010+J \u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0004\u00080\u00101R\u001a\u00104\u001a\u0008\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u001d\u00107\u001a\u0008\u0012\u0004\u0012\u000203068\u0006\u00a2\u0006\u000c\n\u0004\u00087\u00108\u001a\u0004\u00089\u0010:R\'\u0010@\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020<0;0\'8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008=\u0010>\u001a\u0004\u0008?\u0010+R!\u0010C\u001a\u0008\u0012\u0004\u0012\u00020#0\'8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008A\u0010>\u001a\u0004\u0008B\u0010+R\'\u0010F\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020)0(0\'8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008D\u0010>\u001a\u0004\u0008E\u0010+R1\u0010I\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020) H*\n\u0012\u0004\u0012\u00020)\u0018\u00010(0(0G8\u0006\u00a2\u0006\u000c\n\u0004\u0008I\u0010J\u001a\u0004\u0008K\u0010LR\"\u0010M\u001a\u00020)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008M\u0010N\u001a\u0004\u0008O\u0010P\"\u0004\u0008Q\u0010RR\u0016\u0010S\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR$\u0010U\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008U\u0010V\u001a\u0004\u0008W\u0010X\"\u0004\u0008Y\u0010ZR\"\u0010[\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008[\u0010T\u001a\u0004\u0008[\u0010\\\"\u0004\u0008]\u0010^R\"\u0010_\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008_\u0010T\u001a\u0004\u0008_\u0010\\\"\u0004\u0008`\u0010^R\u001e\u0010a\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008a\u0010b\u0012\u0004\u0008c\u0010\u001bR$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010f\u001a\u0004\u0008g\u0010h\"\u0004\u0008i\u0010jR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010T\u001a\u0004\u0008\u000e\u0010\\\"\u0004\u0008k\u0010^R\u0016\u0010l\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008l\u0010TR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010oR.\u0010q\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00160p0\'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008q\u0010r\u001a\u0004\u0008s\u0010+\"\u0004\u0008t\u0010uR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0v8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008x\u0010y\u00a8\u0006|"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;",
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
        "Landroid/os/Bundle;",
        "extra",
        "",
        "isLibraryContext",
        "",
        "setArgs",
        "(Landroid/os/Bundle;Z)V",
        "",
        "searchTerm",
        "getRecentAndUserPlaylistFromLibrary",
        "(Ljava/lang/String;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "playlist",
        "addSelectedItemToPlaylist",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "createSearchSession",
        "()V",
        "getUserPlaylistFromLibraryBySearchTerm",
        "LN6/g;",
        "libraryQueryParams",
        "LN6/g$a;",
        "getSearchDownloadState",
        "(LN6/g;)LN6/g$a;",
        "Lzh/m;",
        "Lcom/apple/android/medialibrary/results/l;",
        "queryResult",
        "subscribeAndHandleQueryResult",
        "(Lzh/m;)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "",
        "getPlaylistContainersWithItemToAdd",
        "()Landroidx/lifecycle/MutableLiveData;",
        "LM6/d;",
        "playlistItemInfo",
        "params",
        "",
        "queryItemCount",
        "(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LQj/i0;",
        "Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;",
        "_duplicatesDialogEvents",
        "LQj/i0;",
        "LQj/n0;",
        "duplicatesDialogEvents",
        "LQj/n0;",
        "getDuplicatesDialogEvents",
        "()LQj/n0;",
        "",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "suggestedPlaylistResultLiveData$delegate",
        "Lai/k;",
        "getSuggestedPlaylistResultLiveData",
        "suggestedPlaylistResultLiveData",
        "libraryUserPlaylistResultLiveData$delegate",
        "getLibraryUserPlaylistResultLiveData",
        "libraryUserPlaylistResultLiveData",
        "libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate",
        "getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData",
        "libraryUserPlaylistWithAddToPlaylistItemResultLiveData",
        "Landroidx/lifecycle/H;",
        "kotlin.jvm.PlatformType",
        "libraryUserPlaylistWithAddToPlaylistItem",
        "Landroidx/lifecycle/H;",
        "getLibraryUserPlaylistWithAddToPlaylistItem",
        "()Landroidx/lifecycle/H;",
        "parentPidForNewPlaylists",
        "J",
        "getParentPidForNewPlaylists",
        "()J",
        "setParentPidForNewPlaylists",
        "(J)V",
        "isAddItemToPlaylist",
        "Z",
        "itemToAddToPlaylist",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "getItemToAddToPlaylist",
        "()Lcom/apple/android/music/model/CollectionItemView;",
        "setItemToAddToPlaylist",
        "(Lcom/apple/android/music/model/CollectionItemView;)V",
        "isAddingMultipleItems",
        "()Z",
        "setAddingMultipleItems",
        "(Z)V",
        "isShowOfflineContentOnly",
        "setShowOfflineContentOnly",
        "launchMode",
        "Ljava/lang/Integer;",
        "getLaunchMode$annotations",
        "LF9/a;",
        "filterByEntity",
        "LF9/a;",
        "getFilterByEntity",
        "()LF9/a;",
        "setFilterByEntity",
        "(LF9/a;)V",
        "setLibraryContext",
        "isFolderPlaylist",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "searchSession",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "",
        "searchResultsLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "getSearchResultsLiveData",
        "setSearchResultsLiveData",
        "(Landroidx/lifecycle/MutableLiveData;)V",
        "Landroidx/lifecycle/K;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
        "liveDataObserver",
        "Landroidx/lifecycle/K;",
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

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$a;

.field private static final MOST_RECENT_PLAYLIST_COUNT_TO_DISPLAY:I = 0x3

.field private static final MOST_RECENT_PLAYLIST_COUNT_TO_QUERY:I = 0x4

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final _duplicatesDialogEvents:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;",
            ">;"
        }
    .end annotation
.end field

.field private final duplicatesDialogEvents:LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/n0<",
            "Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;",
            ">;"
        }
    .end annotation
.end field

.field private filterByEntity:LF9/a;

.field private isAddItemToPlaylist:Z

.field private isAddingMultipleItems:Z

.field private isFolderPlaylist:Z

.field private isLibraryContext:Z

.field private isShowOfflineContentOnly:Z

.field private itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

.field private launchMode:Ljava/lang/Integer;

.field private final libraryUserPlaylistResultLiveData$delegate:Lai/k;

.field private final libraryUserPlaylistWithAddToPlaylistItem:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;>;"
        }
    .end annotation
.end field

.field private final libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate:Lai/k;

.field private final liveDataObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private parentPidForNewPlaylists:J

.field private searchResultsLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

.field private final suggestedPlaylistResultLiveData$delegate:Lai/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$a;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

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
    if-nez v0, :cond_0

    .line 21
    .line 22
    const-string v0, ""

    .line 23
    .line 24
    :cond_0
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->TAG:Ljava/lang/String;

    .line 25
    .line 26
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
    sget-object p1, LPj/a;->DROP_OLDEST:LPj/a;

    .line 20
    .line 21
    const/4 p2, 0x1

    .line 22
    const/4 p3, 0x0

    .line 23
    const/4 p4, 0x2

    .line 24
    invoke-static {p2, p3, p1, p4}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->_duplicatesDialogEvents:LQj/i0;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->duplicatesDialogEvents:LQj/n0;

    .line 35
    .line 36
    new-instance p1, LSa/F;

    .line 37
    .line 38
    const/4 p2, 0x1

    .line 39
    invoke-direct {p1, p2}, LSa/F;-><init>(I)V

    .line 40
    .line 41
    .line 42
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->suggestedPlaylistResultLiveData$delegate:Lai/k;

    .line 47
    .line 48
    new-instance p1, LSa/G;

    .line 49
    .line 50
    const/4 p2, 0x3

    .line 51
    invoke-direct {p1, p2}, LSa/G;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->libraryUserPlaylistResultLiveData$delegate:Lai/k;

    .line 59
    .line 60
    new-instance p1, LF7/i;

    .line 61
    .line 62
    const/4 p2, 0x2

    .line 63
    invoke-direct {p1, p2}, LF7/i;-><init>(I)V

    .line 64
    .line 65
    .line 66
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate:Lai/k;

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getLibraryUserPlaylistResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance p2, LZ/k;

    .line 77
    .line 78
    const/4 p4, 0x5

    .line 79
    invoke-direct {p2, p0, p4}, LZ/k;-><init>(Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    invoke-static {p1, p2}, Landroidx/lifecycle/Transformations;->b(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->libraryUserPlaylistWithAddToPlaylistItem:Landroidx/lifecycle/H;

    .line 87
    .line 88
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->launchMode:Ljava/lang/Integer;

    .line 93
    .line 94
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 95
    .line 96
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->searchResultsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 100
    .line 101
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/u;

    .line 102
    .line 103
    const/4 p2, 0x0

    .line 104
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/u;-><init>(Ljava/lang/Object;I)V

    .line 105
    .line 106
    .line 107
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->liveDataObserver:Landroidx/lifecycle/K;

    .line 108
    .line 109
    return-void
.end method

.method public static final synthetic access$getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getLiveDataObserver$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;)Landroidx/lifecycle/K;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->liveDataObserver:Landroidx/lifecycle/K;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSearchSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$isFolderPlaylist$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isFolderPlaylist:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$queryItemCount(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->queryItemCount(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final addSelectedItemToPlaylist$lambda$9(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;

    .line 2
    .line 3
    iget v1, p1, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;->b:I

    .line 4
    .line 5
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/w;

    .line 6
    .line 7
    invoke-direct {v2, p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget p1, p1, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;->c:I

    .line 11
    .line 12
    invoke-direct {v0, v1, p1, v2}, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;-><init>(IILcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->_duplicatesDialogEvents:LQj/i0;

    .line 16
    .line 17
    invoke-interface {p0, v0}, LQj/i0;->a(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private static final addSelectedItemToPlaylist$lambda$9$lambda$8(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;->d:Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;

    .line 2
    .line 3
    invoke-interface {p0, p2}, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;->a(Z)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->_duplicatesDialogEvents:LQj/i0;

    .line 7
    .line 8
    invoke-interface {p0}, LQj/i0;->h()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->addSelectedItemToPlaylist$lambda$9(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->addSelectedItemToPlaylist$lambda$9$lambda$8(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final createSearchSession()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->LIBRARY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 12
    .line 13
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x4

    .line 20
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$DefaultImpls;->createMediaApiSearchSession$default(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;LNj/G;LN6/g;ILjava/lang/Object;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 25
    .line 26
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$c;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$c;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    const/4 p0, 0x3

    .line 37
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->liveDataObserver$lambda$4(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/medialibrary/results/l;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->libraryUserPlaylistWithAddToPlaylistItem$lambda$3(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/medialibrary/results/l;)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->suggestedPlaylistResultLiveData_delegate$lambda$0()Landroidx/lifecycle/MutableLiveData;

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
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->libraryUserPlaylistWithAddToPlaylistItemResultLiveData_delegate$lambda$2()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static synthetic getLaunchMode$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate:Lai/k;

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

.method private final getPlaylistContainersWithItemToAdd()Landroidx/lifecycle/MutableLiveData;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/i$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/i$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/i$b;->USER_CREATED_PLAYLISTS:LN6/i$b;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/i$a;->b(LN6/i$b;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LN6/i$b;->COLLABORATIVE_PLAYLISTS:LN6/i$b;

    .line 12
    .line 13
    iget v2, v0, LN6/i$a;->o:I

    .line 14
    .line 15
    invoke-virtual {v1}, LN6/i$b;->a()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    or-int/2addr v1, v2

    .line 20
    iput v1, v0, LN6/i$a;->o:I

    .line 21
    .line 22
    sget-object v1, LN6/l$a;->BY_TITLE:LN6/l$a;

    .line 23
    .line 24
    invoke-static {v1}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iput-object v1, v0, LN6/h$a;->a:LN6/l;

    .line 29
    .line 30
    invoke-virtual {v0}, LN6/i$a;->a()LN6/g;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    const-wide/16 v3, 0x0

    .line 38
    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    cmp-long v1, v5, v3

    .line 46
    .line 47
    if-nez v1, :cond_3

    .line 48
    .line 49
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 50
    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_0

    .line 58
    .line 59
    invoke-static {v1}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    move-object v1, v2

    .line 65
    :goto_0
    if-nez v1, :cond_2

    .line 66
    .line 67
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 68
    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_2
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 80
    .line 81
    sget-object v4, LM6/d$b;->ID_TYPE_SUBSCRIPTION_STORE_ID:LM6/d$b;

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 84
    .line 85
    .line 86
    move-result-wide v5

    .line 87
    new-instance v1, LM6/d;

    .line 88
    .line 89
    invoke-direct {v1, v3, v4, v5, v6}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 90
    .line 91
    .line 92
    move-object v3, v0

    .line 93
    check-cast v3, LN6/h;

    .line 94
    .line 95
    iput-object v1, v3, LN6/h;->k:LM6/d;

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 99
    .line 100
    if-eqz v1, :cond_4

    .line 101
    .line 102
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 103
    .line 104
    .line 105
    move-result-wide v3

    .line 106
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 107
    .line 108
    if-eqz v1, :cond_5

    .line 109
    .line 110
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 111
    .line 112
    .line 113
    :cond_5
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 114
    .line 115
    sget-object v5, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 116
    .line 117
    new-instance v6, LM6/d;

    .line 118
    .line 119
    invoke-direct {v6, v1, v5, v3, v4}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 120
    .line 121
    .line 122
    move-object v1, v0

    .line 123
    check-cast v1, LN6/h;

    .line 124
    .line 125
    iput-object v6, v1, LN6/h;->k:LM6/d;

    .line 126
    .line 127
    :goto_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 132
    .line 133
    sget-object v3, LXj/b;->b:LXj/b;

    .line 134
    .line 135
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;

    .line 136
    .line 137
    check-cast v0, LN6/i;

    .line 138
    .line 139
    invoke-direct {v4, v0, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;-><init>(LN6/i;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 140
    .line 141
    .line 142
    const/4 v0, 0x2

    .line 143
    invoke-static {v1, v3, v2, v4, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 144
    .line 145
    .line 146
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0
.end method

.method public static synthetic getRecentAndUserPlaylistFromLibrary$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getRecentAndUserPlaylistFromLibrary(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final getSearchDownloadState(LN6/g;)LN6/g$a;
    .locals 0

    .line 1
    instance-of p0, p1, LN6/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, LN6/a;

    .line 6
    .line 7
    iget-object p0, p1, LN6/a;->r:LN6/g$a;

    .line 8
    .line 9
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    if-eqz p1, :cond_2

    .line 14
    .line 15
    invoke-interface {p1}, LN6/g;->getDownloadState()LN6/g$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return-object p0

    .line 23
    :cond_2
    :goto_0
    sget-object p0, LN6/g$a;->None:LN6/g$a;

    .line 24
    .line 25
    return-object p0
.end method

.method private final getUserPlaylistFromLibraryBySearchTerm(Ljava/lang/String;)V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->parentPidForNewPlaylists:J

    .line 2
    .line 3
    new-instance v2, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v2, v3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 7
    .line 8
    .line 9
    sget-object v3, LN6/i$b;->USER_CREATED_PLAYLISTS:LN6/i$b;

    .line 10
    .line 11
    sget-object v4, LN6/i$b;->COLLABORATIVE_PLAYLISTS:LN6/i$b;

    .line 12
    .line 13
    filled-new-array {v3, v4}, [LN6/i$b;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v2, v0, v1, v3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPlaylistsParams(JLjava/util/List;)LN6/g;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getSearchDownloadState(LN6/g;)LN6/g$a;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v0, v1}, LN6/g;->b(LN6/g$a;)V

    .line 30
    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 35
    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 39
    .line 40
    invoke-interface {p0, p1, v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;->searchLibrary(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public static synthetic h()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->libraryUserPlaylistResultLiveData_delegate$lambda$1()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final libraryUserPlaylistResultLiveData_delegate$lambda$1()Landroidx/lifecycle/MutableLiveData;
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

.method private static final libraryUserPlaylistWithAddToPlaylistItem$lambda$3(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/medialibrary/results/l;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getPlaylistContainersWithItemToAdd()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final libraryUserPlaylistWithAddToPlaylistItemResultLiveData_delegate$lambda$2()Landroidx/lifecycle/MutableLiveData;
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

.method private static final liveDataObserver$lambda$4(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getError()Lcom/apple/android/music/mediaapi/models/Error;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    if-eqz v1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    if-eqz p1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->searchResultsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 37
    .line 38
    if-eqz p1, :cond_3

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :cond_3
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private final queryItemCount(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$f;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$f;->c:I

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
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$f;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$f;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$f;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$f;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-nez p0, :cond_3

    .line 56
    .line 57
    new-instance p0, Ljava/lang/Integer;

    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    invoke-direct {p0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_3
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 65
    .line 66
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    iput v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$f;->c:I

    .line 71
    .line 72
    invoke-static {p0, v0}, LB3/h;->g(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-ne p0, p3, :cond_4

    .line 77
    .line 78
    return-object p3

    .line 79
    :cond_4
    :goto_1
    const-string p1, "await(...)"

    .line 80
    .line 81
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    check-cast p0, Lcom/apple/android/medialibrary/results/l;

    .line 85
    .line 86
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 87
    .line 88
    .line 89
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 91
    .line 92
    .line 93
    new-instance p0, Ljava/lang/Integer;

    .line 94
    .line 95
    invoke-direct {p0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 96
    .line 97
    .line 98
    return-object p0

    .line 99
    :catchall_0
    move-exception p1

    .line 100
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 101
    .line 102
    .line 103
    throw p1
.end method

.method private final subscribeAndHandleQueryResult(Lzh/m;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v1, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$g;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v2, p1, p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$g;-><init>(Lzh/m;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x2

    .line 19
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private static final suggestedPlaylistResultLiveData_delegate$lambda$0()Landroidx/lifecycle/MutableLiveData;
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


# virtual methods
.method public final addSelectedItemToPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->j:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->j:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->g:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->j:I

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    const/4 v6, 0x2

    .line 37
    const/4 v7, 0x3

    .line 38
    const/4 v8, 0x1

    .line 39
    const/4 v9, 0x0

    .line 40
    if-eqz v4, :cond_5

    .line 41
    .line 42
    if-eq v4, v8, :cond_4

    .line 43
    .line 44
    if-eq v4, v6, :cond_3

    .line 45
    .line 46
    if-eq v4, v7, :cond_2

    .line 47
    .line 48
    if-ne v4, v5, :cond_1

    .line 49
    .line 50
    iget-object v0, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 53
    .line 54
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    goto/16 :goto_e

    .line 58
    .line 59
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :cond_2
    iget v0, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->f:I

    .line 68
    .line 69
    iget-object v4, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->c:Ljava/io/Serializable;

    .line 70
    .line 71
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 72
    .line 73
    iget-object v6, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 74
    .line 75
    iget-object v10, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->a:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v10, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 78
    .line 79
    :try_start_1
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 80
    .line 81
    .line 82
    goto/16 :goto_c

    .line 83
    .line 84
    :cond_3
    iget v0, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->f:I

    .line 85
    .line 86
    iget-object v4, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->e:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 89
    .line 90
    iget-object v6, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->d:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v6, LN6/g;

    .line 93
    .line 94
    iget-object v10, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->c:Ljava/io/Serializable;

    .line 95
    .line 96
    check-cast v10, LM6/d;

    .line 97
    .line 98
    iget-object v11, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    iget-object v12, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->a:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v12, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 103
    .line 104
    :try_start_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 105
    .line 106
    .line 107
    move-object v15, v10

    .line 108
    move-object v10, v12

    .line 109
    goto/16 :goto_b

    .line 110
    .line 111
    :cond_4
    iget-object v0, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->e:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, LN6/g;

    .line 114
    .line 115
    iget-object v4, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->d:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v4, Ljava/lang/String;

    .line 118
    .line 119
    iget-object v10, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->c:Ljava/io/Serializable;

    .line 120
    .line 121
    check-cast v10, LM6/d;

    .line 122
    .line 123
    iget-object v11, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 124
    .line 125
    iget-object v12, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->a:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v12, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 128
    .line 129
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    move-object v15, v11

    .line 133
    move-object v11, v1

    .line 134
    move-object v1, v15

    .line 135
    move-object v15, v10

    .line 136
    move-object v10, v0

    .line 137
    move-object v0, v12

    .line 138
    :goto_1
    move-object/from16 v17, v4

    .line 139
    .line 140
    goto/16 :goto_7

    .line 141
    .line 142
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 146
    .line 147
    sget-object v4, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 148
    .line 149
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    if-eqz v10, :cond_6

    .line 154
    .line 155
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 156
    .line 157
    .line 158
    move-result-wide v10

    .line 159
    goto :goto_2

    .line 160
    :cond_6
    const-wide/16 v10, 0x0

    .line 161
    .line 162
    :goto_2
    new-instance v12, LM6/d;

    .line 163
    .line 164
    invoke-direct {v12, v1, v4, v10, v11}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 165
    .line 166
    .line 167
    iget-object v1, v12, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 168
    .line 169
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {v1, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;->setFromCollectionLibrary(Z)V

    .line 174
    .line 175
    .line 176
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->filterByEntity:LF9/a;

    .line 177
    .line 178
    if-eqz v1, :cond_8

    .line 179
    .line 180
    sget-object v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->TAG:Ljava/lang/String;

    .line 181
    .line 182
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->filterByEntity:LF9/a;

    .line 186
    .line 187
    invoke-static {v1}, LF9/o;->c(LF9/a;)LM6/d;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    if-eqz v1, :cond_7

    .line 192
    .line 193
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-virtual {v12, v1}, LM6/d;->e(Ljava/util/List;)V

    .line 198
    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_7
    const-string v1, "addItemToPlaylist filterByEntity is not supported "

    .line 202
    .line 203
    invoke-static {v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    invoke-static {v1}, LNj/K;->c(I)V

    .line 208
    .line 209
    .line 210
    :cond_8
    :goto_3
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 211
    .line 212
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 213
    .line 214
    .line 215
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    if-eqz v1, :cond_a

    .line 220
    .line 221
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    if-nez v1, :cond_9

    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_9
    :goto_4
    move-object v4, v1

    .line 229
    goto :goto_6

    .line 230
    :cond_a
    :goto_5
    const-string v1, ""

    .line 231
    .line 232
    goto :goto_4

    .line 233
    :goto_6
    new-instance v1, LN6/f$a;

    .line 234
    .line 235
    invoke-direct {v1}, LN6/f$a;-><init>()V

    .line 236
    .line 237
    .line 238
    const/4 v10, 0x0

    .line 239
    iput-boolean v10, v1, LN6/h$a;->f:Z

    .line 240
    .line 241
    new-instance v10, LN6/f;

    .line 242
    .line 243
    invoke-direct {v10, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 244
    .line 245
    .line 246
    iput-object v0, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->a:Ljava/lang/Object;

    .line 247
    .line 248
    move-object/from16 v1, p1

    .line 249
    .line 250
    iput-object v1, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 251
    .line 252
    iput-object v12, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->c:Ljava/io/Serializable;

    .line 253
    .line 254
    iput-object v4, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->d:Ljava/lang/Object;

    .line 255
    .line 256
    iput-object v10, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->e:Ljava/lang/Object;

    .line 257
    .line 258
    iput v8, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->j:I

    .line 259
    .line 260
    invoke-direct {v0, v12, v10, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->queryItemCount(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v11

    .line 264
    if-ne v11, v3, :cond_b

    .line 265
    .line 266
    goto/16 :goto_d

    .line 267
    .line 268
    :cond_b
    move-object v15, v12

    .line 269
    goto/16 :goto_1

    .line 270
    .line 271
    :goto_7
    check-cast v11, Ljava/lang/Number;

    .line 272
    .line 273
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 274
    .line 275
    .line 276
    move-result v4

    .line 277
    iget-object v11, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 278
    .line 279
    if-nez v11, :cond_c

    .line 280
    .line 281
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 282
    .line 283
    return-object v0

    .line 284
    :cond_c
    iget-boolean v12, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isAddingMultipleItems:Z

    .line 285
    .line 286
    if-eqz v12, :cond_d

    .line 287
    .line 288
    move-object v12, v11

    .line 289
    check-cast v12, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 290
    .line 291
    invoke-virtual {v12}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getChildren()Ljava/util/Map;

    .line 292
    .line 293
    .line 294
    move-result-object v12

    .line 295
    invoke-interface {v12}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 296
    .line 297
    .line 298
    move-result-object v12

    .line 299
    check-cast v12, Ljava/lang/Iterable;

    .line 300
    .line 301
    invoke-static {v12}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 302
    .line 303
    .line 304
    move-result-object v12

    .line 305
    :goto_8
    move-object/from16 v16, v12

    .line 306
    .line 307
    goto :goto_9

    .line 308
    :cond_d
    invoke-static {v11}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 309
    .line 310
    .line 311
    move-result-object v12

    .line 312
    goto :goto_8

    .line 313
    :goto_9
    new-instance v14, Lcom/apple/android/music/collection/mediaapi/viewmodel/v;

    .line 314
    .line 315
    invoke-direct {v14, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/v;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;)V

    .line 316
    .line 317
    .line 318
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 319
    .line 320
    .line 321
    move-result-object v12

    .line 322
    if-nez v12, :cond_e

    .line 323
    .line 324
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 325
    .line 326
    return-object v0

    .line 327
    :cond_e
    :try_start_3
    move-object v13, v12

    .line 328
    check-cast v13, Lcom/apple/android/medialibrary/library/a;

    .line 329
    .line 330
    invoke-virtual {v13}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 331
    .line 332
    .line 333
    move-result v12

    .line 334
    if-nez v12, :cond_f

    .line 335
    .line 336
    new-instance v12, LA6/b;

    .line 337
    .line 338
    new-instance v14, Ljava/lang/StringBuilder;

    .line 339
    .line 340
    const-string v8, "addItemsToPlaylist error, state = "

    .line 341
    .line 342
    invoke-direct {v14, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    iget-object v8, v13, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 346
    .line 347
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v8

    .line 354
    invoke-direct {v12, v8}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    invoke-static {v12}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 358
    .line 359
    .line 360
    move-result-object v8

    .line 361
    goto :goto_a

    .line 362
    :cond_f
    new-instance v12, LA6/h;

    .line 363
    .line 364
    invoke-direct/range {v12 .. v17}, LA6/h;-><init>(Lcom/apple/android/medialibrary/library/a;Lcom/apple/android/music/collection/mediaapi/viewmodel/v;LM6/d;Ljava/util/List;Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    new-instance v8, LMh/b;

    .line 368
    .line 369
    invoke-direct {v8, v12}, LMh/b;-><init>(LA6/h;)V

    .line 370
    .line 371
    .line 372
    :goto_a
    iput-object v0, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->a:Ljava/lang/Object;

    .line 373
    .line 374
    iput-object v1, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 375
    .line 376
    iput-object v15, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->c:Ljava/io/Serializable;

    .line 377
    .line 378
    iput-object v10, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->d:Ljava/lang/Object;

    .line 379
    .line 380
    iput-object v11, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->e:Ljava/lang/Object;

    .line 381
    .line 382
    iput v4, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->f:I

    .line 383
    .line 384
    iput v6, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->j:I

    .line 385
    .line 386
    invoke-static {v8, v2}, LB3/h;->g(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v6

    .line 390
    if-ne v6, v3, :cond_10

    .line 391
    .line 392
    goto :goto_d

    .line 393
    :cond_10
    move-object/from16 v18, v10

    .line 394
    .line 395
    move-object v10, v0

    .line 396
    move v0, v4

    .line 397
    move-object v4, v11

    .line 398
    move-object v11, v1

    .line 399
    move-object v1, v6

    .line 400
    move-object/from16 v6, v18

    .line 401
    .line 402
    :goto_b
    check-cast v1, Lcom/apple/android/medialibrary/results/SVMediaError;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 403
    .line 404
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 408
    .line 409
    .line 410
    move-result-object v8

    .line 411
    sget-object v12, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 412
    .line 413
    if-eq v8, v12, :cond_11

    .line 414
    .line 415
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 423
    .line 424
    return-object v0

    .line 425
    :cond_11
    :try_start_4
    invoke-static {v15}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    iput-object v10, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->a:Ljava/lang/Object;

    .line 429
    .line 430
    iput-object v11, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 431
    .line 432
    iput-object v4, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->c:Ljava/io/Serializable;

    .line 433
    .line 434
    iput-object v9, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->d:Ljava/lang/Object;

    .line 435
    .line 436
    iput-object v9, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->e:Ljava/lang/Object;

    .line 437
    .line 438
    iput v0, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->f:I

    .line 439
    .line 440
    iput v7, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->j:I

    .line 441
    .line 442
    invoke-direct {v10, v15, v6, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->queryItemCount(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v1

    .line 446
    if-ne v1, v3, :cond_12

    .line 447
    .line 448
    goto :goto_d

    .line 449
    :cond_12
    move-object v6, v11

    .line 450
    :goto_c
    check-cast v1, Ljava/lang/Number;

    .line 451
    .line 452
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 457
    .line 458
    .line 459
    move-result-object v8

    .line 460
    new-instance v11, Lcom/apple/android/music/events/SnackBarEvent;

    .line 461
    .line 462
    sget-object v12, LW7/d$c;->ADD_TO_PLAYLIST_SONGS:LW7/d$c;

    .line 463
    .line 464
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v6

    .line 468
    sub-int/2addr v1, v0

    .line 469
    invoke-direct {v11, v12, v6, v1}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;I)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {v8, v11}, Llh/b;->f(Ljava/lang/Object;)V

    .line 473
    .line 474
    .line 475
    iget-boolean v0, v10, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isAddingMultipleItems:Z

    .line 476
    .line 477
    if-nez v0, :cond_16

    .line 478
    .line 479
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 480
    .line 481
    iput-object v4, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->a:Ljava/lang/Object;

    .line 482
    .line 483
    iput-object v9, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 484
    .line 485
    iput-object v9, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->c:Ljava/io/Serializable;

    .line 486
    .line 487
    iput v5, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->j:I

    .line 488
    .line 489
    invoke-virtual {v0, v2}, Lja/Y;->d(Lgi/c;)Ljava/lang/Enum;

    .line 490
    .line 491
    .line 492
    move-result-object v1

    .line 493
    if-ne v1, v3, :cond_13

    .line 494
    .line 495
    :goto_d
    return-object v3

    .line 496
    :cond_13
    move-object v0, v4

    .line 497
    :goto_e
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorAddToLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 498
    .line 499
    if-ne v1, v2, :cond_16

    .line 500
    .line 501
    const/4 v1, 0x1

    .line 502
    invoke-interface {v0, v1}, Lcom/apple/android/music/model/CollectionItemView;->setInLibrary(Z)V

    .line 503
    .line 504
    .line 505
    new-instance v1, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 506
    .line 507
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v2

    .line 511
    invoke-direct {v1, v2, v7}, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;-><init>(Ljava/lang/String;I)V

    .line 512
    .line 513
    .line 514
    instance-of v2, v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 515
    .line 516
    if-eqz v2, :cond_14

    .line 517
    .line 518
    move-object v9, v0

    .line 519
    check-cast v9, Lcom/apple/android/music/model/BaseContentItem;

    .line 520
    .line 521
    :cond_14
    if-eqz v9, :cond_15

    .line 522
    .line 523
    invoke-virtual {v9}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    :cond_15
    new-instance v0, LP9/d;

    .line 527
    .line 528
    const/16 v2, 0x1b

    .line 529
    .line 530
    invoke-direct {v0, v2, v1}, LP9/d;-><init>(ILjava/lang/Object;)V

    .line 531
    .line 532
    .line 533
    invoke-static {v0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 534
    .line 535
    .line 536
    :catch_0
    :cond_16
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 537
    .line 538
    return-object v0

    .line 539
    :catch_1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 540
    .line 541
    return-object v0
.end method

.method public final getDuplicatesDialogEvents()LQj/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->duplicatesDialogEvents:LQj/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFilterByEntity()LF9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->filterByEntity:LF9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemToAddToPlaylist()Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryUserPlaylistResultLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->libraryUserPlaylistResultLiveData$delegate:Lai/k;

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

.method public final getLibraryUserPlaylistWithAddToPlaylistItem()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->libraryUserPlaylistWithAddToPlaylistItem:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParentPidForNewPlaylists()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->parentPidForNewPlaylists:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getRecentAndUserPlaylistFromLibrary(Ljava/lang/String;)V
    .locals 8

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    if-nez v0, :cond_1

    .line 17
    .line 18
    goto :goto_3

    .line 19
    :cond_1
    if-eqz p1, :cond_3

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    move v0, v1

    .line 29
    goto :goto_2

    .line 30
    :cond_3
    :goto_1
    const/4 v0, 0x1

    .line 31
    :goto_2
    if-nez v0, :cond_4

    .line 32
    .line 33
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getUserPlaylistFromLibraryBySearchTerm(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_4
    iget-wide v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->parentPidForNewPlaylists:J

    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 40
    .line 41
    invoke-direct {v4, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    if-nez v7, :cond_5

    .line 49
    .line 50
    :goto_3
    return-void

    .line 51
    :cond_5
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->parentPidForNewPlaylists:J

    .line 52
    .line 53
    const/4 p1, 0x4

    .line 54
    invoke-virtual {v4, v0, v1, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryRecentPlaylists(JI)Lzh/m;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-eqz p1, :cond_6

    .line 59
    .line 60
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;

    .line 61
    .line 62
    move-object v3, p0

    .line 63
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/music/library/model/LibraryQueryHelper;JLcom/apple/android/medialibrary/library/MediaLibrary;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v2}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    goto :goto_4

    .line 71
    :cond_6
    move-object v3, p0

    .line 72
    const/4 p0, 0x0

    .line 73
    :goto_4
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->subscribeAndHandleQueryResult(Lzh/m;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final getSearchResultsLiveData()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->searchResultsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSuggestedPlaylistResultLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->suggestedPlaylistResultLiveData$delegate:Lai/k;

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

.method public final isAddingMultipleItems()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isAddingMultipleItems:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isLibraryContext()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isLibraryContext:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isShowOfflineContentOnly()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setAddingMultipleItems(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isAddingMultipleItems:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setArgs(Landroid/os/Bundle;Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    const-string v0, "intent_key_add_item_to_playlist_in_mode"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isAddItemToPlaylist:Z

    .line 11
    .line 12
    const-string v0, "intent_key_add_item_to_playlist"

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    instance-of v2, v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 29
    .line 30
    :cond_1
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    const-string v0, "intent_key_is_adding_multiple_items_to_playlist"

    .line 33
    .line 34
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isAddingMultipleItems:Z

    .line 39
    .line 40
    const-string v0, "intent_key_library_downloaded_music"

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isShowOfflineContentOnly:Z

    .line 47
    .line 48
    const-string v0, "launchMode"

    .line 49
    .line 50
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->launchMode:Ljava/lang/Integer;

    .line 59
    .line 60
    const-string v0, "intent_key_filter_by_entity"

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, LF9/a;

    .line 67
    .line 68
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->filterByEntity:LF9/a;

    .line 69
    .line 70
    const-string v0, "intent_key_is_playlist_folder"

    .line 71
    .line 72
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isFolderPlaylist:Z

    .line 77
    .line 78
    if-eqz v0, :cond_2

    .line 79
    .line 80
    const-string v0, "medialibrary_pid"

    .line 81
    .line 82
    const-wide/16 v1, 0x0

    .line 83
    .line 84
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 85
    .line 86
    .line 87
    move-result-wide v0

    .line 88
    iput-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->parentPidForNewPlaylists:J

    .line 89
    .line 90
    :cond_2
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isLibraryContext:Z

    .line 91
    .line 92
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->createSearchSession()V

    .line 93
    .line 94
    .line 95
    :cond_3
    return-void
.end method

.method public final setFilterByEntity(LF9/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->filterByEntity:LF9/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setItemToAddToPlaylist(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-void
.end method

.method public final setLibraryContext(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isLibraryContext:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setParentPidForNewPlaylists(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->parentPidForNewPlaylists:J

    .line 2
    .line 3
    return-void
.end method

.method public final setSearchResultsLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->searchResultsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    return-void
.end method

.method public final setShowOfflineContentOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return-void
.end method
