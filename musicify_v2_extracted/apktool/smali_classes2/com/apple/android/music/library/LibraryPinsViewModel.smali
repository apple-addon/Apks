.class public final Lcom/apple/android/music/library/LibraryPinsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/LibraryPinsViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 p2\u00020\u0001:\u0001qB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\r\u0010\u0008J\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0004\u0008\r\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0008J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001e\u0010\u0008J\r\u0010\u001f\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001f\u0010\u0008J\r\u0010 \u001a\u00020\u0006\u00a2\u0006\u0004\u0008 \u0010\u0008J\u001b\u0010#\u001a\u00020\u00062\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u000e0!\u00a2\u0006\u0004\u0008#\u0010$J\r\u0010%\u001a\u00020\u0006\u00a2\u0006\u0004\u0008%\u0010\u0008J\u0015\u0010\'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\'\u0010\u0019J\r\u0010(\u001a\u00020\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u001d\u0010-\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*\u00a2\u0006\u0004\u0008-\u0010.J\u0010\u0010/\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008/\u00100J\u0019\u00103\u001a\u00020\u00062\u0008\u00102\u001a\u0004\u0018\u000101H\u0002\u00a2\u0006\u0004\u00083\u00104J\u0017\u00107\u001a\u00020*2\u0006\u00106\u001a\u000205H\u0002\u00a2\u0006\u0004\u00087\u00108J\u000f\u00109\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u00089\u0010\u0008R \u0010;\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000e0!0:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R#\u0010>\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000e0!0=8\u0006\u00a2\u0006\u000c\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010AR\u001a\u0010B\u001a\u0008\u0012\u0004\u0012\u00020*0:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010<R\u001d\u0010C\u001a\u0008\u0012\u0004\u0012\u00020*0=8\u0006\u00a2\u0006\u000c\n\u0004\u0008C\u0010?\u001a\u0004\u0008D\u0010AR\u001a\u0010E\u001a\u0008\u0012\u0004\u0012\u00020*0:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010<R\u001d\u0010F\u001a\u0008\u0012\u0004\u0012\u00020*0=8\u0006\u00a2\u0006\u000c\n\u0004\u0008F\u0010?\u001a\u0004\u0008G\u0010AR\u001a\u0010H\u001a\u0008\u0012\u0004\u0012\u00020\u00160:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010<R\u001d\u0010I\u001a\u0008\u0012\u0004\u0012\u00020\u00160=8\u0006\u00a2\u0006\u000c\n\u0004\u0008I\u0010?\u001a\u0004\u0008J\u0010AR\u001a\u0010K\u001a\u0008\u0012\u0004\u0012\u00020\u00160:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010<R\u001d\u0010L\u001a\u0008\u0012\u0004\u0012\u00020\u00160=8\u0006\u00a2\u0006\u000c\n\u0004\u0008L\u0010?\u001a\u0004\u0008M\u0010AR\u0016\u0010N\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0016\u0010P\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010OR\u0016\u0010Q\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010OR\u0016\u0010R\u001a\u0002058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\u0016\u0010T\u001a\u0002058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010SR\u0016\u0010U\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010OR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R$\u0010]\u001a\u0002052\u0006\u0010\\\u001a\u0002058\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008]\u0010S\u001a\u0004\u0008^\u0010_R\u0016\u0010`\u001a\u0002058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010SR\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR$\u0010f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0dj\u0008\u0012\u0004\u0012\u00020\u000e`e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008f\u0010gR(\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\\\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010h\u001a\u0004\u0008i\u0010jR\u0014\u0010n\u001a\u00020k8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008l\u0010mR\u0014\u0010o\u001a\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008o\u0010)\u00a8\u0006r"
    }
    d2 = {
        "Lcom/apple/android/music/library/LibraryPinsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "onStart",
        "()V",
        "Landroid/os/Bundle;",
        "bundle",
        "parseArguments",
        "(Landroid/os/Bundle;)V",
        "loadData",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "removePinItemFromCache",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Lcom/apple/android/medialibrary/results/l;",
        "queryResults",
        "(Lcom/apple/android/medialibrary/results/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "onCleared",
        "",
        "isRefreshing",
        "updatePullToRefreshState",
        "(Z)V",
        "Lcom/apple/android/music/library/model/LibraryState;",
        "currentLibraryState",
        "setCurrentLibraryState",
        "(Lcom/apple/android/music/library/model/LibraryState;)V",
        "onDownloadedLibraryStateChanged",
        "createView",
        "onRefresh",
        "",
        "newLibItemPositions",
        "cacheNewItemPositions",
        "(Ljava/util/List;)V",
        "updatePinItemNewPositions",
        "editMode",
        "setEditMode",
        "isEditMode",
        "()Z",
        "",
        "title",
        "description",
        "setError",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "observeCloudServiceUpdates",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lw6/c;",
        "cloudServiceEvent",
        "onCloudServiceUpdate",
        "(Lw6/c;)V",
        "",
        "id",
        "getString",
        "(I)Ljava/lang/String;",
        "swipeRefreshLibraryUpdateCallback",
        "LQj/j0;",
        "_pinItems",
        "LQj/j0;",
        "LQj/x0;",
        "pinItems",
        "LQj/x0;",
        "getPinItems",
        "()LQj/x0;",
        "_errorTitle",
        "errorTitle",
        "getErrorTitle",
        "_errorDescription",
        "errorDescription",
        "getErrorDescription",
        "_libraryPinsState",
        "libraryPinsState",
        "getLibraryPinsState",
        "_libraryRefreshingSate",
        "libraryRefreshingState",
        "getLibraryRefreshingState",
        "hasLoadedOnce",
        "Z",
        "isLoadInProgress",
        "fullReload",
        "svQueryResultVersionNumber",
        "I",
        "downloadsSvQueryResultVersionNumber",
        "priorShowDownloaded",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "isCommitingEditChanges",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "LNj/r0;",
        "mediaLibraryCreationJob",
        "LNj/r0;",
        "value",
        "playlistTrackCount",
        "getPlaylistTrackCount",
        "()I",
        "playlistSessionId",
        "LAh/a;",
        "compositeDisposable",
        "LAh/a;",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "originalPinnedItemList",
        "Ljava/util/ArrayList;",
        "Lcom/apple/android/music/library/model/LibraryState;",
        "getCurrentLibraryState",
        "()Lcom/apple/android/music/library/model/LibraryState;",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "context",
        "isDownloadedMusicMode",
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

.field public static final Companion:Lcom/apple/android/music/library/LibraryPinsViewModel$a;

.field private static final TAG:Ljava/lang/String; = "LibraryPinsViewModel"


# instance fields
.field private final _errorDescription:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final _errorTitle:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final _libraryPinsState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _libraryRefreshingSate:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _pinItems:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final compositeDisposable:LAh/a;

.field private currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

.field private downloadsSvQueryResultVersionNumber:I

.field private final errorDescription:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final errorTitle:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private fullReload:Z

.field private hasLoadedOnce:Z

.field private final isCommitingEditChanges:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private isLoadInProgress:Z

.field private final libraryPinsState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final libraryRefreshingState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private mediaLibraryCreationJob:LNj/r0;

.field private final originalPinnedItemList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private final pinItems:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private playlistSessionId:I

.field private playlistTrackCount:I

.field private priorShowDownloaded:Z

.field private svQueryResultVersionNumber:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library/LibraryPinsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/library/LibraryPinsViewModel;->Companion:Lcom/apple/android/music/library/LibraryPinsViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 10
    .line 11
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_pinItems:LQj/j0;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->pinItems:LQj/x0;

    .line 22
    .line 23
    const-string p1, ""

    .line 24
    .line 25
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_errorTitle:LQj/j0;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->errorTitle:LQj/x0;

    .line 36
    .line 37
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_errorDescription:LQj/j0;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->errorDescription:LQj/x0;

    .line 48
    .line 49
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 50
    .line 51
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_libraryPinsState:LQj/j0;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->libraryPinsState:LQj/x0;

    .line 62
    .line 63
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_libraryRefreshingSate:LQj/j0;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->libraryRefreshingState:LQj/x0;

    .line 74
    .line 75
    const/4 p1, -0x1

    .line 76
    iput p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 77
    .line 78
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->isCommitingEditChanges:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 85
    .line 86
    new-instance p1, LAh/a;

    .line 87
    .line 88
    invoke-direct {p1}, LAh/a;-><init>()V

    .line 89
    .line 90
    .line 91
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->compositeDisposable:LAh/a;

    .line 92
    .line 93
    new-instance p1, Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 96
    .line 97
    .line 98
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->originalPinnedItemList:Ljava/util/ArrayList;

    .line 99
    .line 100
    sget-object p1, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 101
    .line 102
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    .line 103
    .line 104
    return-void
.end method

.method public static final synthetic access$getContext(Lcom/apple/android/music/library/LibraryPinsViewModel;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->originalPinnedItemList:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getString(Lcom/apple/android/music/library/LibraryPinsViewModel;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->getString(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/library/LibraryPinsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_pinItems$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_pinItems:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isCommitingEditChanges$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->isCommitingEditChanges:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isDownloadedMusicMode(Lcom/apple/android/music/library/LibraryPinsViewModel;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$observeCloudServiceUpdates(Lcom/apple/android/music/library/LibraryPinsViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->observeCloudServiceUpdates(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$onCloudServiceUpdate(Lcom/apple/android/music/library/LibraryPinsViewModel;Lw6/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->onCloudServiceUpdate(Lw6/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setHasLoadedOnce$p(Lcom/apple/android/music/library/LibraryPinsViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->hasLoadedOnce:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setLoadInProgress$p(Lcom/apple/android/music/library/LibraryPinsViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->isLoadInProgress:Z

    .line 2
    .line 3
    return-void
.end method

.method private final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final getString(I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string p1, "getString(...)"

    .line 10
    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method private final isDownloadedMusicMode()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 4
    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method private final observeCloudServiceUpdates(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 11
    .line 12
    const-string v1, "cloudServiceObservable(...)"

    .line 13
    .line 14
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->r:LXh/b;

    .line 15
    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Lz9/j;->a(Lzh/i;)LQj/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lcom/apple/android/music/library/LibraryPinsViewModel$d;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/LibraryPinsViewModel$d;-><init>(Lcom/apple/android/music/library/LibraryPinsViewModel;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, p1}, LRj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    if-ne p0, p1, :cond_1

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method

.method private final onCloudServiceUpdate(Lw6/c;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p1, Lw6/c;->a:Lw6/c$a;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    iget-object p1, p1, Lw6/c;->a:Lw6/c$a;

    .line 14
    .line 15
    sget-object v0, Lw6/c$a;->REVISION_NUMBER_UPDATE:Lw6/c$a;

    .line 16
    .line 17
    if-eq p1, v0, :cond_3

    .line 18
    .line 19
    sget-object v0, Lw6/c$a;->ENTITY_CHANGE_EVENT:Lw6/c$a;

    .line 20
    .line 21
    if-ne p1, v0, :cond_2

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_2
    :goto_1
    return-void

    .line 25
    :cond_3
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->loadData()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private final swipeRefreshLibraryUpdateCallback()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->updatePullToRefreshState(Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    long-to-int v2, v2

    .line 19
    iget v3, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->svQueryResultVersionNumber:I

    .line 20
    .line 21
    if-eqz v3, :cond_3

    .line 22
    .line 23
    if-eq v3, v2, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->isDownloadedMusicMode()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iget v2, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 33
    .line 34
    const/4 v3, -0x1

    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->a0()J

    .line 38
    .line 39
    .line 40
    move-result-wide v3

    .line 41
    long-to-int v0, v3

    .line 42
    if-eq v2, v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->loadData()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->updatePullToRefreshState(Z)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->loadData()V

    .line 53
    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public final cacheNewItemPositions(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "newLibItemPositions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_pinItems:LQj/j0;

    .line 10
    .line 11
    check-cast p1, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-static {p1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final createView()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->isDownloadedMusicMode()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget-boolean v3, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->priorShowDownloaded:Z

    .line 14
    .line 15
    if-eq v2, v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->loadData()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-boolean v2, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->hasLoadedOnce:Z

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->loadData()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    if-eqz v1, :cond_3

    .line 30
    .line 31
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 34
    .line 35
    .line 36
    move-result-wide v2

    .line 37
    long-to-int v2, v2

    .line 38
    iget v3, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->svQueryResultVersionNumber:I

    .line 39
    .line 40
    if-eq v3, v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->loadData()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->isDownloadedMusicMode()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    iget v2, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 53
    .line 54
    const/4 v3, -0x1

    .line 55
    if-eq v2, v3, :cond_3

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->a0()J

    .line 58
    .line 59
    .line 60
    move-result-wide v3

    .line 61
    long-to-int v1, v3

    .line 62
    if-eq v2, v1, :cond_3

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->loadData()V

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_0
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->priorShowDownloaded:Z

    .line 68
    .line 69
    return-void
.end method

.method public final getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorDescription()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->errorDescription:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorTitle()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->errorTitle:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryPinsState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->libraryPinsState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryRefreshingState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->libraryRefreshingState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPinItems()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->pinItems:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->playlistTrackCount:I

    .line 2
    .line 3
    return p0
.end method

.method public final isEditMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_libraryPinsState:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final loadData(Lcom/apple/android/medialibrary/results/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/results/l;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/apple/android/music/library/LibraryPinsViewModel$c;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;

    iget v1, v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;

    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/library/LibraryPinsViewModel$c;-><init>(Lcom/apple/android/music/library/LibraryPinsViewModel;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;->c:Ljava/lang/Object;

    .line 1
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v2, v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;->e:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;->b:Ljava/util/ArrayList;

    iget-object p1, v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;->a:Lcom/apple/android/music/library/LibraryPinsViewModel;

    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    move-object p2, p0

    move-object p0, p1

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->l()I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->svQueryResultVersionNumber:I

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->k()I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 5
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result v2

    if-lez v2, :cond_4

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result v2

    sub-int/2addr v2, v3

    if-ltz v2, :cond_4

    move v5, v4

    .line 8
    :goto_1
    invoke-virtual {p1, v5}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v6

    .line 9
    invoke-static {v6}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v6

    .line 10
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v7

    if-eqz v7, :cond_3

    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    move-result v7

    .line 11
    new-instance v8, Ljava/lang/Integer;

    invoke-direct {v8, v7}, Ljava/lang/Integer;-><init>(I)V

    .line 12
    :cond_3
    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eq v5, v2, :cond_4

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    .line 13
    :cond_4
    sget-object p1, Lcom/apple/android/music/library2/LibraryViewModel;->Companion:Lcom/apple/android/music/library2/LibraryViewModel$a;

    iput-object p0, v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;->a:Lcom/apple/android/music/library/LibraryPinsViewModel;

    iput-object p2, v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;->b:Ljava/util/ArrayList;

    iput v3, v0, Lcom/apple/android/music/library/LibraryPinsViewModel$c;->e:I

    invoke-virtual {p1, p2, v0}, Lcom/apple/android/music/library2/LibraryViewModel$a;->a(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    .line 14
    :cond_5
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_pinItems:LQj/j0;

    invoke-interface {p1, p2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 15
    iput-boolean v4, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->fullReload:Z

    .line 16
    iput-boolean v4, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->isLoadInProgress:Z

    .line 17
    invoke-virtual {p0, v4}, Lcom/apple/android/music/library/LibraryPinsViewModel;->updatePullToRefreshState(Z)V

    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final loadData()V
    .locals 3

    .line 19
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->isCommitingEditChanges:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->isEditMode()Z

    .line 20
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object v0

    new-instance v1, Lcom/apple/android/music/library/LibraryPinsViewModel$b;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/library/LibraryPinsViewModel$b;-><init>(Lcom/apple/android/music/library/LibraryPinsViewModel;Lkotlin/coroutines/Continuation;)V

    const/4 p0, 0x3

    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    return-void
.end method

.method public onCleared()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->mediaLibraryCreationJob:LNj/r0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->mediaLibraryCreationJob:LNj/r0;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->compositeDisposable:LAh/a;

    .line 15
    .line 16
    invoke-virtual {p0}, LAh/a;->d()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onDownloadedLibraryStateChanged()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->fullReload:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onRefresh()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->swipeRefreshLibraryUpdateCallback()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onStart()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->mediaLibraryCreationJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->mediaLibraryCreationJob:LNj/r0;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v2, 0x3

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v3, Lcom/apple/android/music/library/LibraryPinsViewModel$e;

    .line 32
    .line 33
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/library/LibraryPinsViewModel$e;-><init>(Lcom/apple/android/music/library/LibraryPinsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v1, v1, v3, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->mediaLibraryCreationJob:LNj/r0;

    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v3, Lcom/apple/android/music/library/LibraryPinsViewModel$f;

    .line 48
    .line 49
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/library/LibraryPinsViewModel$f;-><init>(Lcom/apple/android/music/library/LibraryPinsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0, v1, v1, v3, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->mediaLibraryCreationJob:LNj/r0;

    .line 57
    .line 58
    return-void
.end method

.method public final parseArguments(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "bundle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "intent_key_playlist_edit_ongoing"

    .line 7
    .line 8
    const/4 v1, -0x1

    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->playlistSessionId:I

    .line 14
    .line 15
    const-string v0, "intent_key_playlist_track_count"

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->playlistTrackCount:I

    .line 23
    .line 24
    return-void
.end method

.method public final removePinItemFromCache(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_pinItems:LQj/j0;

    .line 7
    .line 8
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Collection;

    .line 13
    .line 14
    invoke-static {v0}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final setCurrentLibraryState(Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    return-void
.end method

.method public final setEditMode(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_libraryPinsState:LQj/j0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->originalPinnedItemList:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->originalPinnedItemList:Ljava/util/ArrayList;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_pinItems:LQj/j0;

    .line 20
    .line 21
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Ljava/util/Collection;

    .line 26
    .line 27
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final setError(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "description"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_errorTitle:LQj/j0;

    .line 12
    .line 13
    invoke-interface {v0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_errorDescription:LQj/j0;

    .line 17
    .line 18
    invoke-interface {p0, p2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final updatePinItemNewPositions()V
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
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/library/LibraryPinsViewModel$g;

    .line 23
    .line 24
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lcom/apple/android/music/library/LibraryPinsViewModel$h;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-direct {v1, p0, v3}, Lcom/apple/android/music/library/LibraryPinsViewModel$h;-><init>(Lcom/apple/android/music/library/LibraryPinsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x2

    .line 34
    invoke-static {v0, v2, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final updatePullToRefreshState(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel;->_libraryRefreshingSate:LQj/j0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
