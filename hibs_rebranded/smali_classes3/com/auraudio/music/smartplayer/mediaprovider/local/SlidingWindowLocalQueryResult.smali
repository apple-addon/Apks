.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E::",
        "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
        ">",
        "Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult<",
        "TE;>;"
    }
.end annotation


# static fields
.field private static final MAX_CACHED_PAGES:I = 0xc8

.field private static final VIRTUAL_PAGE_SIZE:I = 0x14

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final sDbExecutor:Ljava/util/concurrent/ExecutorService;

.field private static final sDbScheduler:Lja/J;


# instance fields
.field private final loadingPages:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private volatile mCacheVersion:I

.field private final mHandler:Landroid/os/Handler;

.field private final mLastRequestedPage:Ljava/util/concurrent/atomic/AtomicInteger;

.field private volatile mTotalCount:I

.field private final notifyChangedRunnable:Ljava/lang/Runnable;

.field private final pageAccessTimes:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private final pageCache:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->sDbExecutor:Ljava/util/concurrent/ExecutorService;

    .line 15
    .line 16
    invoke-static {v0}, LNa/b;->b(Ljava/util/concurrent/Executor;)Lja/J;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->sDbScheduler:Lja/J;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 10
    .line 11
    new-instance p1, Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageAccessTimes:Landroid/util/SparseArray;

    .line 17
    .line 18
    new-instance p1, Landroid/util/SparseArray;

    .line 19
    .line 20
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadingPages:Landroid/util/SparseArray;

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mTotalCount:I

    .line 27
    .line 28
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mCacheVersion:I

    .line 29
    .line 30
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 31
    .line 32
    const/4 v0, -0x1

    .line 33
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mLastRequestedPage:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 37
    .line 38
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/o;

    .line 39
    .line 40
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/o;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->notifyChangedRunnable:Ljava/lang/Runnable;

    .line 44
    .line 45
    new-instance p1, Landroid/os/Handler;

    .line 46
    .line 47
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mHandler:Landroid/os/Handler;

    .line 55
    .line 56
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mTotalCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mTotalCount:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$100()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->doNotifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mLastRequestedPage:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mCacheVersion:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$308(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mCacheVersion:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mCacheVersion:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageAccessTimes:Landroid/util/SparseArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadingPages:Landroid/util/SparseArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->trimCache()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private doNotifyChanged()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->notifyChangedRunnable:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mHandler:Landroid/os/Handler;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->notifyChangedRunnable:Ljava/lang/Runnable;

    .line 11
    .line 12
    const-wide/16 v2, 0x50

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private executeRxLoad(II)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mCacheVersion:I

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v3, "Executing load for page: "

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v3, " ver:"

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 34
    .line 35
    invoke-static {v1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;

    .line 40
    .line 41
    invoke-direct {v2, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;II)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lja/B;->map(Lra/o;)Lja/B;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->sDbScheduler:Lja/J;

    .line 49
    .line 50
    invoke-virtual {p2, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p2, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$7;

    .line 63
    .line 64
    invoke-direct {v1, p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$7;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;II)V

    .line 65
    .line 66
    .line 67
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$8;

    .line 68
    .line 69
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$8;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v1, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method private getItemFromCache(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 2

    .line 1
    div-int/lit8 v0, p1, 0x14

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    rem-int/lit8 p1, p1, 0x14

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/List;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-ge p1, v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method private initSizeAsync()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$3;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$1;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$2;

    .line 32
    .line 33
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method private loadPageInternal(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadingPages:Landroid/util/SparseArray;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->get(ILjava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadingPages:Landroid/util/SparseArray;

    .line 19
    .line 20
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mLastRequestedPage:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->executeRxLoad(II)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private removeOrDeleteAudio(IZ)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ)TE;"
        }
    .end annotation

    .line 1
    div-int/lit8 v0, p1, 0x14

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    rem-int/lit8 v2, p1, 0x14

    .line 6
    .line 7
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 8
    .line 9
    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/List;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-ge v2, v4, :cond_0

    .line 23
    .line 24
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v0, v3

    .line 32
    :goto_0
    if-nez v0, :cond_1

    .line 33
    .line 34
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 35
    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v1, "Attempt to delete item at index "

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p1, " but it is not in cache."

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    return-object v3

    .line 62
    :cond_1
    :try_start_0
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 63
    .line 64
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 65
    .line 66
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-direct {p1, v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :catch_0
    move-exception p1

    .line 75
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 76
    .line 77
    const-string v4, "Error creating AudioInfo"

    .line 78
    .line 79
    invoke-virtual {v2, v4, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    move-object p1, v3

    .line 83
    :goto_1
    new-instance v2, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    if-eqz p2, :cond_2

    .line 92
    .line 93
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p2, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeAudioList(Ljava/util/List;)Z

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    goto :goto_2

    .line 102
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p2, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteAudioList(Ljava/util/List;)Z

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    :goto_2
    if-eqz p2, :cond_3

    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 113
    .line 114
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageAccessTimes:Landroid/util/SparseArray;

    .line 118
    .line 119
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadingPages:Landroid/util/SparseArray;

    .line 123
    .line 124
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 125
    .line 126
    .line 127
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mTotalCount:I

    .line 128
    .line 129
    sub-int/2addr v0, v1

    .line 130
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mTotalCount:I

    .line 131
    .line 132
    invoke-static {}, LG6/e;->f()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->notifyChanged()V

    .line 136
    .line 137
    .line 138
    move-object v3, p1

    .line 139
    :cond_3
    sget-object p1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 140
    .line 141
    invoke-static {p1, v1, p2}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    .line 142
    .line 143
    .line 144
    return-object v3
.end method

.method private removeOrDeleteAudioList(Ljava/util/List;Z)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)Z"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v2, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v2, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v2}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v4, 0x1

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Ljava/lang/Integer;

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    div-int/lit8 v6, v5, 0x14

    .line 50
    .line 51
    add-int/2addr v6, v4

    .line 52
    rem-int/lit8 v5, v5, 0x14

    .line 53
    .line 54
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 55
    .line 56
    invoke-virtual {v4, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Ljava/util/List;

    .line 61
    .line 62
    if-eqz v4, :cond_1

    .line 63
    .line 64
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-ge v5, v6, :cond_1

    .line 69
    .line 70
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 75
    .line 76
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$6;

    .line 85
    .line 86
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$6;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Ljava/util/List;Ljava/util/List;Z)V

    .line 87
    .line 88
    .line 89
    invoke-static {p1}, Lja/B;->create(Lja/E;)Lja/B;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$4;

    .line 110
    .line 111
    invoke-direct {p2, p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Ljava/util/List;)V

    .line 112
    .line 113
    .line 114
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$5;

    .line 115
    .line 116
    invoke-direct {v0, p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$5;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Ljava/util/List;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 120
    .line 121
    .line 122
    return v4

    .line 123
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 124
    return p1
.end method

.method private trimCache()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0xc8

    .line 8
    .line 9
    if-le v0, v1, :cond_2

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    const-wide v1, 0x7fffffffffffffffL

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, -0x1

    .line 19
    :goto_0
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 20
    .line 21
    invoke-virtual {v5}, Landroid/util/SparseArray;->size()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-ge v3, v5, :cond_1

    .line 26
    .line 27
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 28
    .line 29
    invoke-virtual {v5, v3}, Landroid/util/SparseArray;->keyAt(I)I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageAccessTimes:Landroid/util/SparseArray;

    .line 34
    .line 35
    const-wide/16 v7, 0x0

    .line 36
    .line 37
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    invoke-virtual {v6, v5, v7}, Landroid/util/SparseArray;->get(ILjava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Ljava/lang/Long;

    .line 46
    .line 47
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide v6

    .line 51
    cmp-long v8, v6, v1

    .line 52
    .line 53
    if-gez v8, :cond_0

    .line 54
    .line 55
    move v4, v5

    .line 56
    move-wide v1, v6

    .line 57
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    if-eq v4, v0, :cond_2

    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 63
    .line 64
    invoke-virtual {v0, v4}, Landroid/util/SparseArray;->remove(I)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageAccessTimes:Landroid/util/SparseArray;

    .line 68
    .line 69
    invoke-virtual {v0, v4}, Landroid/util/SparseArray;->delete(I)V

    .line 70
    .line 71
    .line 72
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 73
    .line 74
    new-instance v1, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v2, "Evicted page "

    .line 80
    .line 81
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v2, " from cache (LRU)."

    .line 88
    .line 89
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    return-void
.end method


# virtual methods
.method public checkCacheForAudioItems(Ljava/util/List;Ljava/util/List;)Landroid/util/SparseArray;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroid/util/SparseArray<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    new-instance v2, Ljava/util/HashSet;

    .line 18
    .line 19
    invoke-direct {v2, p1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Ljava/lang/Integer;

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->getItemFromCache(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    :try_start_0
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 55
    .line 56
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 57
    .line 58
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-direct {v1, v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 63
    .line 64
    .line 65
    const/4 v3, 0x1

    .line 66
    const/4 v4, 0x0

    .line 67
    invoke-virtual {v1, p0, v2, v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;IILjava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catch_0
    move-exception v1

    .line 75
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 76
    .line 77
    new-instance v4, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v5, "Error creating AudioInfo at index "

    .line 83
    .line 84
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v3, v2, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    if-eqz p2, :cond_1

    .line 99
    .line 100
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    :goto_1
    return-object v0
.end method

.method public clear()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->clear()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mCacheVersion:I

    .line 5
    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mCacheVersion:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageAccessTimes:Landroid/util/SparseArray;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadingPages:Landroid/util/SparseArray;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mTotalCount:I

    .line 27
    .line 28
    return-void
.end method

.method public clearAudioItems()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageAccessTimes:Landroid/util/SparseArray;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadingPages:Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 14
    .line 15
    .line 16
    const/4 v0, -0x1

    .line 17
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mTotalCount:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->notifyChanged()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public delete(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->removeOrDeleteAudio(IZ)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->delete(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public deleteAll(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->removeOrDeleteAudioList(Ljava/util/List;Z)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->deleteAll(Ljava/util/List;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public fetchAudioItemsByIndexes(Ljava/util/List;)Landroid/util/SparseArray;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroid/util/SparseArray<",
            "TE;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    new-instance v2, Landroid/util/SparseArray;

    .line 6
    .line 7
    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    .line 8
    .line 9
    .line 10
    if-eqz v0, :cond_6

    .line 11
    .line 12
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    goto/16 :goto_7

    .line 19
    .line 20
    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    const/4 v6, 0x1

    .line 37
    move v7, v5

    .line 38
    const/4 v8, 0x1

    .line 39
    const/4 v9, 0x1

    .line 40
    :goto_0
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    if-ge v8, v10, :cond_2

    .line 45
    .line 46
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v10

    .line 50
    check-cast v10, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result v10

    .line 56
    add-int/2addr v7, v6

    .line 57
    if-ne v10, v7, :cond_1

    .line 58
    .line 59
    add-int/lit8 v9, v9, 0x1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    filled-new-array {v5, v9}, [I

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move v5, v10

    .line 70
    const/4 v9, 0x1

    .line 71
    :goto_1
    add-int/lit8 v8, v8, 0x1

    .line 72
    .line 73
    move v7, v10

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    filled-new-array {v5, v9}, [I

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    :cond_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, [I

    .line 97
    .line 98
    aget v5, v0, v4

    .line 99
    .line 100
    aget v7, v0, v6

    .line 101
    .line 102
    const/4 v8, 0x0

    .line 103
    :goto_2
    if-ge v8, v7, :cond_3

    .line 104
    .line 105
    add-int v9, v5, v8

    .line 106
    .line 107
    sub-int v0, v7, v8

    .line 108
    .line 109
    const/16 v10, 0x2710

    .line 110
    .line 111
    invoke-static {v10, v0}, Ljava/lang/Math;->min(II)I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    :try_start_0
    iget-object v10, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 116
    .line 117
    instance-of v11, v10, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 118
    .line 119
    const/4 v12, 0x0

    .line 120
    if-eqz v11, :cond_4

    .line 121
    .line 122
    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->clone()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v10

    .line 126
    check-cast v10, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :catch_0
    move-exception v0

    .line 130
    goto :goto_6

    .line 131
    :cond_4
    move-object v10, v12

    .line 132
    :goto_3
    if-eqz v10, :cond_5

    .line 133
    .line 134
    invoke-virtual {v10, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setLimit(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v10, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setOffset(I)V

    .line 138
    .line 139
    .line 140
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    iget-object v11, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mSelf:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

    .line 145
    .line 146
    invoke-virtual {v0, v11, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->findAudioItem(Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    if-eqz v10, :cond_5

    .line 151
    .line 152
    const/4 v11, 0x0

    .line 153
    :goto_4
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-ge v11, v0, :cond_5

    .line 158
    .line 159
    add-int v13, v9, v11

    .line 160
    .line 161
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 166
    .line 167
    :try_start_1
    new-instance v14, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 168
    .line 169
    iget-object v15, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 170
    .line 171
    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 172
    .line 173
    .line 174
    move-result-object v15

    .line 175
    invoke-direct {v14, v0, v15}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v14, v1, v13, v6, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;IILjava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2, v13, v14}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 182
    .line 183
    .line 184
    goto :goto_5

    .line 185
    :catch_1
    move-exception v0

    .line 186
    :try_start_2
    sget-object v14, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 187
    .line 188
    new-instance v15, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    .line 192
    .line 193
    const-string v4, "Error creating AudioInfo at index "

    .line 194
    .line 195
    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-virtual {v14, v4, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 206
    .line 207
    .line 208
    :goto_5
    add-int/lit8 v11, v11, 0x1

    .line 209
    .line 210
    const/4 v4, 0x0

    .line 211
    goto :goto_4

    .line 212
    :goto_6
    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 213
    .line 214
    const-string v9, "Error fetching range for bulk get"

    .line 215
    .line 216
    invoke-virtual {v4, v9, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 217
    .line 218
    .line 219
    :cond_5
    add-int/lit16 v8, v8, 0x2710

    .line 220
    .line 221
    const/4 v4, 0x0

    .line 222
    goto :goto_2

    .line 223
    :cond_6
    :goto_7
    return-object v2
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v0

    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne v0, v1, :cond_7

    const/4 v0, 0x0

    if-ltz p1, :cond_6

    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->size()I

    move-result v1

    if-lt p1, v1, :cond_0

    goto/16 :goto_1

    .line 4
    :cond_0
    div-int/lit8 v1, p1, 0x14

    add-int/lit8 v2, v1, 0x1

    .line 5
    rem-int/lit8 v3, p1, 0x14

    .line 6
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageAccessTimes:Landroid/util/SparseArray;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v4, v2, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 7
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    invoke-virtual {v4, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    const/4 v5, 0x1

    const/16 v6, 0x14

    if-nez v4, :cond_3

    .line 8
    invoke-direct {p0, v2, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadPageInternal(II)V

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    add-int/lit8 v3, v1, 0x2

    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_1

    invoke-direct {p0, v3, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadPageInternal(II)V

    :cond_1
    if-le v2, v5, :cond_2

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_2

    invoke-direct {p0, v1, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadPageInternal(II)V

    :cond_2
    return-object v0

    :cond_3
    const/16 v7, 0xf

    if-le v3, v7, :cond_4

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    add-int/lit8 v1, v1, 0x2

    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_5

    .line 12
    invoke-direct {p0, v1, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadPageInternal(II)V

    goto :goto_0

    :cond_4
    const/4 v7, 0x5

    if-ge v3, v7, :cond_5

    if-le v2, v5, :cond_5

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_5

    .line 14
    invoke-direct {p0, v1, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadPageInternal(II)V

    .line 15
    :cond_5
    :goto_0
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v1

    if-ge v3, v1, :cond_6

    .line 16
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 17
    :try_start_0
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v3

    invoke-direct {v2, v1, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 18
    invoke-virtual {v2, p0, p1, v5, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;IILjava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    move-exception v1

    .line 19
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Error creating AudioInfo at index "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    :cond_6
    :goto_1
    return-object v0

    .line 20
    :cond_7
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public getAudioItemsByIndexes(Ljava/util/List;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "TE;>;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_b

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_8

    .line 10
    .line 11
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    .line 22
    new-instance v2, Ljava/util/HashSet;

    .line 23
    .line 24
    invoke-direct {v2, p1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    new-instance v2, Landroid/util/SparseArray;

    .line 34
    .line 35
    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v3, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Ljava/lang/Integer;

    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    invoke-direct {p0, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->getItemFromCache(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    if-nez v5, :cond_1

    .line 68
    .line 69
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    const/4 v4, 0x0

    .line 78
    const/4 v5, 0x1

    .line 79
    if-nez v1, :cond_7

    .line 80
    .line 81
    new-instance v1, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 84
    .line 85
    .line 86
    const/4 v6, 0x0

    .line 87
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    check-cast v7, Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    move v8, v7

    .line 98
    const/4 v9, 0x1

    .line 99
    const/4 v10, 0x1

    .line 100
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 101
    .line 102
    .line 103
    move-result v11

    .line 104
    if-ge v9, v11, :cond_4

    .line 105
    .line 106
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    check-cast v11, Ljava/lang/Integer;

    .line 111
    .line 112
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 113
    .line 114
    .line 115
    move-result v11

    .line 116
    add-int/2addr v8, v5

    .line 117
    if-ne v11, v8, :cond_3

    .line 118
    .line 119
    add-int/lit8 v10, v10, 0x1

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_3
    filled-new-array {v7, v10}, [I

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-interface {v1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move v7, v11

    .line 130
    const/4 v10, 0x1

    .line 131
    :goto_2
    add-int/lit8 v9, v9, 0x1

    .line 132
    .line 133
    move v8, v11

    .line 134
    goto :goto_1

    .line 135
    :cond_4
    filled-new-array {v7, v10}, [I

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    :cond_5
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-eqz v3, :cond_7

    .line 151
    .line 152
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    check-cast v3, [I

    .line 157
    .line 158
    aget v7, v3, v6

    .line 159
    .line 160
    aget v3, v3, v5

    .line 161
    .line 162
    :try_start_0
    iget-object v8, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 163
    .line 164
    instance-of v9, v8, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 165
    .line 166
    if-eqz v9, :cond_6

    .line 167
    .line 168
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->clone()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    check-cast v8, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :catch_0
    move-exception v3

    .line 176
    goto :goto_6

    .line 177
    :cond_6
    move-object v8, v4

    .line 178
    :goto_4
    if-eqz v8, :cond_5

    .line 179
    .line 180
    invoke-virtual {v8, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setLimit(I)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v8, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setOffset(I)V

    .line 184
    .line 185
    .line 186
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    iget-object v9, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mSelf:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

    .line 191
    .line 192
    invoke-virtual {v3, v9, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->findAudioItem(Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;)Ljava/util/List;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    if-eqz v3, :cond_5

    .line 197
    .line 198
    const/4 v8, 0x0

    .line 199
    :goto_5
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 200
    .line 201
    .line 202
    move-result v9

    .line 203
    if-ge v8, v9, :cond_5

    .line 204
    .line 205
    add-int v9, v7, v8

    .line 206
    .line 207
    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    check-cast v10, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 212
    .line 213
    invoke-virtual {v2, v9, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 214
    .line 215
    .line 216
    add-int/lit8 v8, v8, 0x1

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :goto_6
    sget-object v7, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 220
    .line 221
    const-string v8, "Error fetching range for bulk get"

    .line 222
    .line 223
    invoke-virtual {v7, v8, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 224
    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_7
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    :cond_8
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    if-eqz v1, :cond_a

    .line 236
    .line 237
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    check-cast v1, Ljava/lang/Integer;

    .line 242
    .line 243
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->getItemFromCache(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    if-nez v3, :cond_9

    .line 252
    .line 253
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 258
    .line 259
    :cond_9
    if-eqz v3, :cond_8

    .line 260
    .line 261
    :try_start_1
    new-instance v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 262
    .line 263
    iget-object v7, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 264
    .line 265
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    invoke-direct {v6, v3, v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v6, p0, v1, v5, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;IILjava/lang/String;)V

    .line 273
    .line 274
    .line 275
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 276
    .line 277
    .line 278
    goto :goto_7

    .line 279
    :catch_1
    move-exception v3

    .line 280
    sget-object v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 281
    .line 282
    new-instance v7, Ljava/lang/StringBuilder;

    .line 283
    .line 284
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 285
    .line 286
    .line 287
    const-string v8, "Error creating AudioInfo at index "

    .line 288
    .line 289
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-virtual {v6, v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 300
    .line 301
    .line 302
    goto :goto_7

    .line 303
    :cond_a
    return-object v0

    .line 304
    :cond_b
    :goto_8
    new-instance p1, Ljava/util/ArrayList;

    .line 305
    .line 306
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 307
    .line 308
    .line 309
    return-object p1
.end method

.method public indexOf(Ljava/lang/Object;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    return p1
.end method

.method public indexOf(Ljava/lang/String;)I
    .locals 0

    .line 2
    const/4 p1, -0x1

    return p1
.end method

.method public isVirtual()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public lastIndexOf(Ljava/lang/Object;)I
    .locals 0

    const/4 p1, -0x1

    return p1
.end method

.method public loadAsync()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mCacheVersion:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mCacheVersion:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageCache:Landroid/util/SparseArray;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->pageAccessTimes:Landroid/util/SparseArray;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadingPages:Landroid/util/SparseArray;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->initSizeAsync()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public loadAudioItem(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public notifyChanged()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mHandler:Landroid/os/Handler;

    .line 16
    .line 17
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/o;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/o;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method

.method public release()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->release()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mHandler:Landroid/os/Handler;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v0

    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->removeOrDeleteAudio(IZ)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic remove(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public removeAll(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->removeOrDeleteAudioList(Ljava/util/List;Z)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->removeAll(Ljava/util/List;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public size()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->mTotalCount:I

    .line 12
    .line 13
    return v0

    .line 14
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method
