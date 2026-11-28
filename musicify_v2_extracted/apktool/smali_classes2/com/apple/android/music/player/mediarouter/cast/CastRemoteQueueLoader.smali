.class public final Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;
.super Lde/d$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;,
        Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;,
        Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;,
        Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0015\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010#\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001:\u0003cdeB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u00082\u0006\u0010\u001c\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008 \u0010\u0019J\u000f\u0010!\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008!\u0010\u0019J\u001f\u0010%\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010)\u001a\u00020\u00082\u0006\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010+\u001a\u00020\u00082\u0006\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008+\u0010*J\u0019\u0010-\u001a\u00020\u00082\u0008\u0008\u0002\u0010,\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008/\u0010\u0019J\u000f\u00100\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00080\u0010\u0019J\u000f\u00101\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u00081\u0010\u000eJ\u000f\u00102\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00082\u0010\u0019J\u0019\u00105\u001a\u00020\u00082\u0008\u0008\u0002\u00104\u001a\u000203H\u0002\u00a2\u0006\u0004\u00085\u00106J\u0019\u00107\u001a\u00020\u00082\u0008\u0010(\u001a\u0004\u0018\u00010\'H\u0002\u00a2\u0006\u0004\u00087\u0010*J\u0019\u00108\u001a\u00020\u00082\u0008\u0010(\u001a\u0004\u0018\u00010\'H\u0002\u00a2\u0006\u0004\u00088\u0010*J\u000f\u0010:\u001a\u000209H\u0002\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008<\u0010\u000eJ\u000f\u0010=\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008=\u0010>J\u000f\u0010?\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008?\u0010\u0019J\u000f\u0010@\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008@\u0010\u0019J\u000f\u0010A\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008A\u0010\u0019J\u000f\u0010B\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008B\u0010\u0019J\u000f\u0010C\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008C\u0010\u0019J\u000f\u0010D\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008D\u0010\u0019J\u0017\u0010E\u001a\u00020\u00082\u0006\u0010\u001c\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008E\u0010\u001eJ\u0017\u0010F\u001a\u00020\u00082\u0006\u0010$\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008F\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008I\u0010JR\u0016\u0010K\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010OR \u0010P\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR\u0014\u0010X\u001a\u00020\"8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010JR\u0016\u0010^\u001a\u00020\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008^\u0010YR\u0016\u0010_\u001a\u00020\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008_\u0010YR\u001a\u0010a\u001a\u0008\u0012\u0004\u0012\u00020\u00060`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010b\u00a8\u0006f"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;",
        "Lde/d$a;",
        "Lde/d;",
        "mediaQueue",
        "<init>",
        "(Lde/d;)V",
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;",
        "listener",
        "",
        "addListener",
        "(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V",
        "removeListener",
        "",
        "isLoadingInProgress",
        "()Z",
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;",
        "loadState",
        "()Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;",
        "",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "queueItems",
        "()[Lcom/apple/android/music/model/CollectionItemView;",
        "container",
        "()Lcom/apple/android/music/model/CollectionItemView;",
        "startLoading",
        "()V",
        "stopLoading",
        "reset",
        "enabled",
        "onContinuousPlaybackChanged",
        "(Z)V",
        "mediaQueueWillChange",
        "mediaQueueChanged",
        "itemsReloaded",
        "",
        "insertIndex",
        "insertCount",
        "itemsInsertedInRange",
        "(II)V",
        "",
        "indexes",
        "itemsUpdatedAtIndexes",
        "([I)V",
        "itemsRemovedAtIndexes",
        "initialIndex",
        "loadInitialPage",
        "(I)V",
        "handleCurrentPageLoadResult",
        "loadNextPageIfNeeded",
        "canLoadMorePages",
        "appendPageToItems",
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;",
        "reason",
        "loadNextPage",
        "(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V",
        "loadResourcesFromIndexes",
        "removeResourcesAtIndexes",
        "LNj/r0;",
        "handlePageChanges",
        "()LNj/r0;",
        "isMediaQueueReady",
        "getRemoteQueueItemCount",
        "()I",
        "resetInternalState",
        "notifyMediaQueueLoadFailed",
        "notifyMediaQueueLoadCompleted",
        "notifyQueueItemsInserted",
        "notifyMediaQueueWasCleared",
        "notifyMediaQueueContainsAutoplay",
        "notifyContinuousPlaybackChanged",
        "adjustQueueToInsertedItems",
        "Lde/d;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "state",
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;",
        "mediaQueueIds",
        "[I",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "items",
        "[Lcom/apple/android/music/model/CollectionItemView;",
        "LNj/G;",
        "scope",
        "LNj/G;",
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;",
        "currentPage",
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;",
        "PAGE_SIZE",
        "I",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "loadInProgress",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "deviceSessionId",
        "numOfItemsLoaded",
        "numOfItemsToBeLoaded",
        "",
        "listeners",
        "Ljava/util/Set;",
        "State",
        "Listener",
        "CastRemoteItemPage",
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
.field private final PAGE_SIZE:I

.field private final TAG:Ljava/lang/String;

.field private container:Lcom/apple/android/music/model/CollectionItemView;

.field private currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

.field private deviceSessionId:Ljava/lang/String;

.field private items:[Lcom/apple/android/music/model/CollectionItemView;

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private loadInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final mediaQueue:Lde/d;

.field private mediaQueueIds:[I

.field private numOfItemsLoaded:I

.field private numOfItemsToBeLoaded:I

.field private scope:LNj/G;

.field private state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;


# direct methods
.method public constructor <init>(Lde/d;)V
    .locals 2

    .line 1
    const-string v0, "mediaQueue"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lde/d$a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 10
    .line 11
    const-string v0, "CastRemoteQueueLoader"

    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->TAG:Ljava/lang/String;

    .line 14
    .line 15
    sget-object v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->IDLE:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 16
    .line 17
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 18
    .line 19
    invoke-static {v0}, LGj/r;->h(Ljava/lang/String;)LNj/j0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->scope:LNj/G;

    .line 28
    .line 29
    const/16 v0, 0xf

    .line 30
    .line 31
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->PAGE_SIZE:I

    .line 32
    .line 33
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 40
    .line 41
    const-string v0, "Must be called from the main thread."

    .line 42
    .line 43
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p1, Lde/d;->n:Ljava/util/Set;

    .line 47
    .line 48
    invoke-interface {p1, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 52
    .line 53
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->listeners:Ljava/util/Set;

    .line 57
    .line 58
    return-void
.end method

.method public static final synthetic access$appendPageToItems(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->appendPageToItems()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getContainer$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->container:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCurrentPage$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getDeviceSessionId$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->deviceSessionId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getItems$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)[Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getListeners$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getScope$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$loadNextPageIfNeeded(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadNextPageIfNeeded()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final adjustQueueToInsertedItems(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lde/d;->c()[I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 10
    .line 11
    add-int/2addr v0, p1

    .line 12
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    array-length v1, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    :goto_0
    add-int/2addr v1, p1

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, "copyOf(...)"

    .line 29
    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast p1, [Lcom/apple/android/music/model/CollectionItemView;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    :goto_1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 38
    .line 39
    return-void
.end method

.method private final appendPageToItems()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getStartIndex()I

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getSize()I

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 16
    .line 17
    if-eqz v0, :cond_12

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getPageData()[Lorg/json/JSONObject;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_12

    .line 24
    .line 25
    array-length v1, v0

    .line 26
    const/4 v2, 0x0

    .line 27
    move v3, v2

    .line 28
    :goto_0
    if-ge v2, v1, :cond_12

    .line 29
    .line 30
    aget-object v4, v0, v2

    .line 31
    .line 32
    add-int/lit8 v5, v3, 0x1

    .line 33
    .line 34
    iget-object v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 35
    .line 36
    const/4 v7, 0x0

    .line 37
    if-eqz v6, :cond_2

    .line 38
    .line 39
    invoke-virtual {v6}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getStartIndex()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move-object v6, v7

    .line 49
    :goto_1
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    add-int/2addr v6, v3

    .line 57
    sget-object v3, Lx9/a2;->a:Lgk/r;

    .line 58
    .line 59
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    sget-object v8, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;->Companion:Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource$Companion;

    .line 67
    .line 68
    invoke-virtual {v8}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource$Companion;->serializer()Lbk/c;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    invoke-virtual {v3, v8, v4}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;

    .line 77
    .line 78
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 82
    .line 83
    if-eqz v4, :cond_3

    .line 84
    .line 85
    aget v4, v4, v6

    .line 86
    .line 87
    :cond_3
    if-eqz v3, :cond_4

    .line 88
    .line 89
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    if-eqz v4, :cond_4

    .line 94
    .line 95
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    :cond_4
    if-eqz v3, :cond_5

    .line 99
    .line 100
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    if-eqz v4, :cond_5

    .line 105
    .line 106
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    :cond_5
    if-eqz v3, :cond_6

    .line 110
    .line 111
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    if-eqz v4, :cond_6

    .line 116
    .line 117
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContinuousPlayback()Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    :cond_6
    if-eqz v3, :cond_7

    .line 121
    .line 122
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    if-eqz v4, :cond_7

    .line 127
    .line 128
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    if-eqz v4, :cond_7

    .line 133
    .line 134
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    :cond_7
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->container:Lcom/apple/android/music/model/CollectionItemView;

    .line 138
    .line 139
    const/4 v8, 0x1

    .line 140
    if-nez v4, :cond_a

    .line 141
    .line 142
    if-eqz v3, :cond_8

    .line 143
    .line 144
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;->getContainerResource()Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    if-eqz v4, :cond_8

    .line 149
    .line 150
    invoke-virtual {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    goto :goto_2

    .line 155
    :cond_8
    move-object v4, v7

    .line 156
    :goto_2
    if-eqz v4, :cond_a

    .line 157
    .line 158
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;->getContainerResource()Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    if-eqz v4, :cond_9

    .line 163
    .line 164
    invoke-virtual {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    if-eqz v4, :cond_9

    .line 169
    .line 170
    invoke-static {v4, v7, v8, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    goto :goto_3

    .line 175
    :cond_9
    move-object v4, v7

    .line 176
    :goto_3
    iput-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->container:Lcom/apple/android/music/model/CollectionItemView;

    .line 177
    .line 178
    :cond_a
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->deviceSessionId:Ljava/lang/String;

    .line 179
    .line 180
    if-eqz v4, :cond_b

    .line 181
    .line 182
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    if-nez v4, :cond_d

    .line 187
    .line 188
    :cond_b
    if-eqz v3, :cond_c

    .line 189
    .line 190
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;->getDeviceId()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    goto :goto_4

    .line 195
    :cond_c
    move-object v4, v7

    .line 196
    :goto_4
    iput-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->deviceSessionId:Ljava/lang/String;

    .line 197
    .line 198
    :cond_d
    if-eqz v3, :cond_e

    .line 199
    .line 200
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    goto :goto_5

    .line 205
    :cond_e
    move-object v4, v7

    .line 206
    :goto_5
    if-eqz v4, :cond_f

    .line 207
    .line 208
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    if-eqz v3, :cond_11

    .line 213
    .line 214
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 215
    .line 216
    if-eqz v4, :cond_11

    .line 217
    .line 218
    invoke-static {v3, v7, v8, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    aput-object v3, v4, v6

    .line 223
    .line 224
    goto :goto_6

    .line 225
    :cond_f
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 226
    .line 227
    if-eqz v3, :cond_10

    .line 228
    .line 229
    aget v3, v3, v6

    .line 230
    .line 231
    :cond_10
    sget-object v3, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->ABORT_LOAD:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 232
    .line 233
    iput-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 234
    .line 235
    :cond_11
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 236
    .line 237
    move v3, v5

    .line 238
    goto/16 :goto_0

    .line 239
    .line 240
    :cond_12
    return-void
.end method

.method private final canLoadMorePages()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->isPageComplete()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getStartIndex()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 v2, -0x1

    .line 22
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 23
    .line 24
    if-eqz v3, :cond_2

    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getSize()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move v3, v1

    .line 32
    :goto_2
    add-int/2addr v2, v3

    .line 33
    iget v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    if-ge v2, v3, :cond_3

    .line 37
    .line 38
    move v2, v4

    .line 39
    goto :goto_3

    .line 40
    :cond_3
    move v2, v1

    .line 41
    :goto_3
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->getRemoteQueueItemCount()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    iget v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 46
    .line 47
    if-ge v5, v3, :cond_4

    .line 48
    .line 49
    move v6, v4

    .line 50
    goto :goto_4

    .line 51
    :cond_4
    move v6, v1

    .line 52
    :goto_4
    if-eqz v6, :cond_6

    .line 53
    .line 54
    sub-int/2addr v3, v5

    .line 55
    if-gez v3, :cond_5

    .line 56
    .line 57
    move v3, v1

    .line 58
    :cond_5
    invoke-direct {p0, v3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->adjustQueueToInsertedItems(I)V

    .line 59
    .line 60
    .line 61
    :cond_6
    if-eqz v0, :cond_8

    .line 62
    .line 63
    if-nez v2, :cond_7

    .line 64
    .line 65
    if-eqz v6, :cond_8

    .line 66
    .line 67
    :cond_7
    return v4

    .line 68
    :cond_8
    return v1
.end method

.method private final getRemoteQueueItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lde/d;->b()I

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 7
    .line 8
    invoke-virtual {p0}, Lde/d;->b()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method private final handleCurrentPageLoadResult()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->isPageComplete()Z

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->isPageComplete()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x1

    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->appendPageToItems()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadNextPageIfNeeded()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method private final handlePageChanges()LNj/r0;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->scope:LNj/G;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x3

    .line 10
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private final isMediaQueueReady()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->getRemoteQueueItemCount()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-lez p0, :cond_0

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

.method private final loadInitialPage(I)V
    .locals 8

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->getRemoteQueueItemCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sub-int/2addr v0, p1

    .line 6
    iget v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->PAGE_SIZE:I

    .line 7
    .line 8
    add-int/2addr v1, p1

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, p1

    .line 14
    if-gez v1, :cond_0

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyMediaQueueLoadFailed()V

    .line 17
    .line 18
    .line 19
    :cond_0
    sub-int v4, v1, p1

    .line 20
    .line 21
    if-gez v4, :cond_1

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyMediaQueueLoadFailed()V

    .line 24
    .line 25
    .line 26
    :cond_1
    new-instance v2, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x4

    .line 31
    move v3, p1

    .line 32
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;-><init>(IILcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;ILkotlin/jvm/internal/g;)V

    .line 33
    .line 34
    .line 35
    iput-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 38
    .line 39
    invoke-virtual {p1}, Lde/d;->c()[I

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 44
    .line 45
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 46
    .line 47
    if-gez v0, :cond_2

    .line 48
    .line 49
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyMediaQueueLoadFailed()V

    .line 50
    .line 51
    .line 52
    :cond_2
    iget p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 53
    .line 54
    new-array p1, p1, [Lcom/apple/android/music/model/CollectionItemView;

    .line 55
    .line 56
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    move v0, p1

    .line 60
    move p1, v3

    .line 61
    :goto_0
    if-ge p1, v1, :cond_9

    .line 62
    .line 63
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 64
    .line 65
    invoke-virtual {v2, p1}, Lde/d;->a(I)Lbe/n;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-nez v2, :cond_3

    .line 70
    .line 71
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 72
    .line 73
    if-eqz v3, :cond_3

    .line 74
    .line 75
    aget v3, v3, p1

    .line 76
    .line 77
    :cond_3
    const/4 v3, 0x0

    .line 78
    if-eqz v2, :cond_4

    .line 79
    .line 80
    iget-object v2, v2, Lbe/n;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    move-object v2, v3

    .line 84
    :goto_1
    if-nez v2, :cond_5

    .line 85
    .line 86
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 87
    .line 88
    if-eqz v4, :cond_5

    .line 89
    .line 90
    aget v4, v4, p1

    .line 91
    .line 92
    :cond_5
    if-eqz v2, :cond_6

    .line 93
    .line 94
    iget-object v3, v2, Lcom/google/android/gms/cast/MediaInfo;->T:Lorg/json/JSONObject;

    .line 95
    .line 96
    :cond_6
    if-eqz v3, :cond_8

    .line 97
    .line 98
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 99
    .line 100
    if-eqz v2, :cond_7

    .line 101
    .line 102
    invoke-virtual {v2, p1, v3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->addJSONAtIndex(ILorg/json/JSONObject;)V

    .line 103
    .line 104
    .line 105
    :cond_7
    add-int/lit8 v0, v0, 0x1

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_8
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 109
    .line 110
    invoke-virtual {v2, p1}, Lde/d;->d(I)I

    .line 111
    .line 112
    .line 113
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_9
    iget p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 117
    .line 118
    add-int/2addr p1, v0

    .line 119
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 120
    .line 121
    return-void
.end method

.method public static synthetic loadInitialPage$default(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;IILjava/lang/Object;)V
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
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadInitialPage(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final loadNextPage(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getStartIndex()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getSize()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    :goto_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    add-int/2addr v1, v0

    .line 39
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 40
    .line 41
    sub-int/2addr v0, v1

    .line 42
    iget v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->PAGE_SIZE:I

    .line 43
    .line 44
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    add-int/2addr v0, v1

    .line 49
    sub-int v2, v0, v1

    .line 50
    .line 51
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 52
    .line 53
    invoke-virtual {v3}, Lde/d;->b()I

    .line 54
    .line 55
    .line 56
    new-instance v3, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 57
    .line 58
    invoke-direct {v3, v1, v2, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;-><init>(IILcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V

    .line 59
    .line 60
    .line 61
    iput-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    :goto_1
    if-ge v1, v0, :cond_5

    .line 65
    .line 66
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 67
    .line 68
    invoke-virtual {v2, v1}, Lde/d;->a(I)Lbe/n;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    if-eqz v2, :cond_4

    .line 73
    .line 74
    iget-object v2, v2, Lbe/n;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 75
    .line 76
    if-eqz v2, :cond_4

    .line 77
    .line 78
    iget-object v2, v2, Lcom/google/android/gms/cast/MediaInfo;->T:Lorg/json/JSONObject;

    .line 79
    .line 80
    if-eqz v2, :cond_1

    .line 81
    .line 82
    const/4 v3, 0x2

    .line 83
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->toString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    :cond_1
    if-eqz v2, :cond_3

    .line 87
    .line 88
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 89
    .line 90
    invoke-virtual {v3, v1}, Lde/d;->d(I)I

    .line 91
    .line 92
    .line 93
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 94
    .line 95
    if-eqz v3, :cond_2

    .line 96
    .line 97
    invoke-virtual {v3, v1, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->addJSONAtIndex(ILorg/json/JSONObject;)V

    .line 98
    .line 99
    .line 100
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_3
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 104
    .line 105
    invoke-virtual {v2, v1}, Lde/d;->d(I)I

    .line 106
    .line 107
    .line 108
    :cond_4
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_5
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 112
    .line 113
    add-int/2addr v0, p1

    .line 114
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 115
    .line 116
    :cond_6
    return-void
.end method

.method public static synthetic loadNextPage$default(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;->RemoteQueueLoad:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;

    .line 6
    .line 7
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadNextPage(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final loadNextPageIfNeeded()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->ABORT_LOAD:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->resetInternalState()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->canLoadMorePages()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->LOADING_SUBSEQUENT_PAGES:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    invoke-static {p0, v1, v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadNextPage$default(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->LOAD_COMPLETE:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 27
    .line 28
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 34
    .line 35
    .line 36
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 37
    .line 38
    iget v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 39
    .line 40
    if-ne v0, v2, :cond_4

    .line 41
    .line 42
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 43
    .line 44
    if-eqz v2, :cond_4

    .line 45
    .line 46
    array-length v2, v2

    .line 47
    if-ne v0, v2, :cond_4

    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getType()Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    :cond_2
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;->RemoteQueueLoad:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;

    .line 58
    .line 59
    if-ne v1, v0, :cond_3

    .line 60
    .line 61
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyMediaQueueLoadCompleted()V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyQueueItemsInserted()V

    .line 66
    .line 67
    .line 68
    :cond_4
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 69
    .line 70
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private final loadResourcesFromIndexes([I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getSize()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p1, :cond_7

    .line 11
    .line 12
    array-length v2, p1

    .line 13
    move v3, v1

    .line 14
    :goto_0
    if-ge v1, v2, :cond_6

    .line 15
    .line 16
    aget v4, p1, v1

    .line 17
    .line 18
    iget-object v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 19
    .line 20
    invoke-virtual {v5, v4}, Lde/d;->a(I)Lbe/n;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    if-eqz v5, :cond_5

    .line 25
    .line 26
    iget-object v5, v5, Lbe/n;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 27
    .line 28
    if-eqz v5, :cond_5

    .line 29
    .line 30
    iget-object v5, v5, Lcom/google/android/gms/cast/MediaInfo;->T:Lorg/json/JSONObject;

    .line 31
    .line 32
    if-eqz v5, :cond_0

    .line 33
    .line 34
    const/4 v6, 0x2

    .line 35
    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->toString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    :cond_0
    if-eqz v5, :cond_4

    .line 39
    .line 40
    iget-object v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 41
    .line 42
    if-eqz v6, :cond_1

    .line 43
    .line 44
    invoke-virtual {v6}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getStartIndex()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 v6, 0x0

    .line 54
    :goto_1
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    sub-int v6, v4, v6

    .line 62
    .line 63
    if-ltz v6, :cond_3

    .line 64
    .line 65
    if-ge v6, v0, :cond_3

    .line 66
    .line 67
    iget-object v7, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 68
    .line 69
    invoke-virtual {v7}, Lde/d;->c()[I

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    aget v4, v7, v4

    .line 74
    .line 75
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 76
    .line 77
    if-eqz v4, :cond_2

    .line 78
    .line 79
    invoke-virtual {v4, v6, v5}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->addJSONAtIndex(ILorg/json/JSONObject;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    iget-object v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 86
    .line 87
    invoke-virtual {v5}, Lde/d;->c()[I

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    aget v4, v5, v4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    iget-object v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 95
    .line 96
    invoke-virtual {v5, v4}, Lde/d;->d(I)I

    .line 97
    .line 98
    .line 99
    :cond_5
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_6
    move v1, v3

    .line 103
    :cond_7
    iget p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 104
    .line 105
    add-int/2addr p1, v1

    .line 106
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 107
    .line 108
    :cond_8
    return-void
.end method

.method private final notifyContinuousPlaybackChanged(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->scope:LNj/G;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;ZLkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x3

    .line 10
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final notifyMediaQueueContainsAutoplay()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->scope:LNj/G;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x3

    .line 10
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final notifyMediaQueueLoadCompleted()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->scope:LNj/G;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x3

    .line 10
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final notifyMediaQueueLoadFailed()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->reset()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->scope:LNj/G;

    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x3

    .line 13
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private final notifyMediaQueueWasCleared()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->scope:LNj/G;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyMediaQueueWasCleared$1;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyMediaQueueWasCleared$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x3

    .line 10
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final notifyQueueItemsInserted()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getStartIndex()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-gez v0, :cond_1

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyMediaQueueLoadFailed()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 19
    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->getSize()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    :cond_2
    add-int/2addr v1, v0

    .line 27
    if-ge v1, v0, :cond_3

    .line 28
    .line 29
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyMediaQueueLoadFailed()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_3
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    invoke-static {v2, v0, v1}, Lla/f0;->n([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, [Lcom/apple/android/music/model/CollectionItemView;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_4
    move-object v0, v3

    .line 46
    :goto_1
    if-eqz v0, :cond_7

    .line 47
    .line 48
    array-length v1, v0

    .line 49
    const/4 v2, 0x0

    .line 50
    move v4, v2

    .line 51
    :goto_2
    if-ge v4, v1, :cond_6

    .line 52
    .line 53
    aget-object v5, v0, v4

    .line 54
    .line 55
    instance-of v6, v5, Lcom/apple/android/music/model/PlaybackItem;

    .line 56
    .line 57
    if-eqz v6, :cond_5

    .line 58
    .line 59
    check-cast v5, Lcom/apple/android/music/model/PlaybackItem;

    .line 60
    .line 61
    invoke-interface {v5}, Lcom/apple/android/music/model/PlaybackItem;->isContinuousPlayback()Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_5

    .line 66
    .line 67
    const/4 v2, 0x1

    .line 68
    goto :goto_3

    .line 69
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_6
    :goto_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    goto :goto_4

    .line 77
    :cond_7
    move-object v1, v3

    .line 78
    :goto_4
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_8

    .line 85
    .line 86
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyMediaQueueContainsAutoplay()V

    .line 87
    .line 88
    .line 89
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->scope:LNj/G;

    .line 90
    .line 91
    new-instance v2, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;

    .line 92
    .line 93
    invoke-direct {v2, p0, v0, v3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;[Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V

    .line 94
    .line 95
    .line 96
    const/4 p0, 0x3

    .line 97
    invoke-static {v1, v3, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method private final removeResourcesAtIndexes([I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-nez p1, :cond_1

    .line 7
    .line 8
    return-void

    .line 9
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    return-void

    .line 14
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->getRemoteQueueItemCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 19
    .line 20
    const/4 v5, 0x4

    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;-><init>(IILcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;ILkotlin/jvm/internal/g;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 28
    .line 29
    array-length v0, p1

    .line 30
    const/4 v1, 0x0

    .line 31
    move v2, v1

    .line 32
    :goto_0
    const/4 v3, 0x0

    .line 33
    if-ge v1, v0, :cond_5

    .line 34
    .line 35
    aget v4, p1, v1

    .line 36
    .line 37
    iget-object v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 38
    .line 39
    if-eqz v5, :cond_3

    .line 40
    .line 41
    array-length v3, v5

    .line 42
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-ge v4, v3, :cond_4

    .line 54
    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 61
    .line 62
    if-eqz p1, :cond_6

    .line 63
    .line 64
    array-length p1, p1

    .line 65
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    :cond_6
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 73
    .line 74
    invoke-virtual {p1}, Lde/d;->c()[I

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 79
    .line 80
    iget p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 81
    .line 82
    sub-int/2addr p1, v2

    .line 83
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 84
    .line 85
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 86
    .line 87
    sub-int/2addr v0, v2

    .line 88
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 89
    .line 90
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 91
    .line 92
    sget-object v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->LOADING_SUBSEQUENT_PAGES:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 93
    .line 94
    if-ne v0, v1, :cond_7

    .line 95
    .line 96
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 97
    .line 98
    sget-object p1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->LOAD_COMPLETE:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 99
    .line 100
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 101
    .line 102
    :cond_7
    return-void
.end method

.method private final resetInternalState()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->container:Lcom/apple/android/music/model/CollectionItemView;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsLoaded:I

    .line 6
    .line 7
    iput v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->numOfItemsToBeLoaded:I

    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueueIds:[I

    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    sget-object v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->IDLE:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 16
    .line 17
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->deviceSessionId:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final addListener(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->listeners:Ljava/util/Set;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit p0

    .line 16
    throw p1
.end method

.method public final container()Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->container:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isLoadingInProgress()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public itemsInsertedInRange(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    add-int v0, p1, p2

    .line 7
    .line 8
    :goto_0
    if-ge p1, v0, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 11
    .line 12
    invoke-virtual {v1, p1}, Lde/d;->d(I)I

    .line 13
    .line 14
    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->LOAD_COMPLETE:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 21
    .line 22
    if-eq p1, v0, :cond_2

    .line 23
    .line 24
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->IDLE:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 25
    .line 26
    if-ne p1, v0, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    return-void

    .line 30
    :cond_2
    :goto_1
    invoke-direct {p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->adjustQueueToInsertedItems(I)V

    .line 31
    .line 32
    .line 33
    sget-object p1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;->ItemsInserted:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;

    .line 34
    .line 35
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadNextPage(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V

    .line 36
    .line 37
    .line 38
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->handleCurrentPageLoadResult()V

    .line 39
    .line 40
    .line 41
    sget-object p1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->LOADING_SUBSEQUENT_PAGES:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 44
    .line 45
    return-void
.end method

.method public itemsReloaded()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lde/d;->b()I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lde/d;->c()[I

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 17
    .line 18
    invoke-virtual {v0}, Lde/d;->b()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 25
    .line 26
    invoke-virtual {v0}, Lde/d;->c()[I

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    array-length v0, v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 35
    .line 36
    sget-object v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->IDLE:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 37
    .line 38
    if-ne v0, v1, :cond_1

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    const/4 v1, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-static {p0, v2, v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadInitialPage$default(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;IILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->handleCurrentPageLoadResult()V

    .line 47
    .line 48
    .line 49
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->LOADING_INITIAL_PAGE:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 52
    .line 53
    :cond_1
    return-void

    .line 54
    :cond_2
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->resetInternalState()V

    .line 55
    .line 56
    .line 57
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyMediaQueueWasCleared()V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public itemsRemovedAtIndexes([I)V
    .locals 3

    .line 1
    const-string v0, "indexes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    array-length v0, p1

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_0

    .line 14
    .line 15
    aget v2, p1, v1

    .line 16
    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->removeResourcesAtIndexes([I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public itemsUpdatedAtIndexes([I)V
    .locals 2

    .line 1
    const-string v0, "indexes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 12
    .line 13
    sget-object v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    aget v0, v1, v0

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    if-eq v0, v1, :cond_0

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 28
    .line 29
    new-instance p1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v0, "MQCBK itemsUpdatedAtIndexes() state is not loading. state: "

    .line 32
    .line 33
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadResourcesFromIndexes([I)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->handlePageChanges()LNj/r0;

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final loadState()Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 2
    .line 3
    return-object p0
.end method

.method public mediaQueueChanged()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lde/d;->b()I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lde/d;->c()[I

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 12
    .line 13
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public mediaQueueWillChange()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onContinuousPlaybackChanged(Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyContinuousPlaybackChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final queueItems()[Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, [Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final removeListener(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->listeners:Ljava/util/Set;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit p0

    .line 16
    throw p1
.end method

.method public final reset()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->stopLoading()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->resetInternalState()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final startLoading()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 10
    .line 11
    invoke-virtual {v0}, Lde/d;->b()I

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->mediaQueue:Lde/d;

    .line 15
    .line 16
    invoke-virtual {v0}, Lde/d;->b()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->PAGE_SIZE:I

    .line 21
    .line 22
    div-int/2addr v0, v1

    .line 23
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->isMediaQueueReady()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->LOADING_INITIAL_PAGE:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 36
    .line 37
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->state:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-static {p0, v0, v1, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadInitialPage$default(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;IILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->handleCurrentPageLoadResult()V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method public final stopLoading()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->currentPage:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->scope:LNj/G;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {p0, v0}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
