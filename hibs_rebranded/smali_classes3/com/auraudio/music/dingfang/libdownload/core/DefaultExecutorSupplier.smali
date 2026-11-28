.class public Lcom/auraudio/music/dingfang/libdownload/core/DefaultExecutorSupplier;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;


# static fields
.field private static final DEFAULT_MAX_NUM_THREADS:I = 0x5


# instance fields
.field private final backgroundExecutor:Ljava/util/concurrent/Executor;

.field private final mainThreadExecutor:Ljava/util/concurrent/Executor;

.field private final networkExecutor:Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;

    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/core/PriorityThreadFactory;

    .line 7
    .line 8
    const/16 v2, 0xa

    .line 9
    .line 10
    invoke-direct {v1, v2}, Lcom/auraudio/music/dingfang/libdownload/core/PriorityThreadFactory;-><init>(I)V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x5

    .line 14
    invoke-direct {v0, v2, v1}, Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;-><init>(ILjava/util/concurrent/ThreadFactory;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/core/DefaultExecutorSupplier;->networkExecutor:Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;

    .line 18
    .line 19
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/core/DefaultExecutorSupplier;->backgroundExecutor:Ljava/util/concurrent/Executor;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/core/MainThreadExecutor;

    .line 26
    .line 27
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/core/MainThreadExecutor;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/core/DefaultExecutorSupplier;->mainThreadExecutor:Ljava/util/concurrent/Executor;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public forBackgroundTasks()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/core/DefaultExecutorSupplier;->backgroundExecutor:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public forDownloadTasks()Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/core/DefaultExecutorSupplier;->networkExecutor:Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;

    .line 2
    .line 3
    return-object v0
.end method

.method public forMainThreadTasks()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/core/DefaultExecutorSupplier;->mainThreadExecutor:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method
