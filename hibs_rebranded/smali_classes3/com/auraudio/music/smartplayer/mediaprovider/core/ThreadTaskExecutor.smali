.class public Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;
.super Ljava/util/concurrent/ThreadPoolExecutor;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;,
        Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;
    }
.end annotation


# static fields
.field private static instance:Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;


# direct methods
.method public constructor <init>(ILjava/util/concurrent/ThreadFactory;)V
    .locals 8

    .line 1
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MICROSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    new-instance v6, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 4
    .line 5
    invoke-direct {v6}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 6
    .line 7
    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    move v1, p1

    .line 12
    move v2, p1

    .line 13
    move-object v7, p2

    .line 14
    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic c(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->lambda$getInstance$0(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic e(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->lambda$getInstance$1(Ljava/lang/Runnable;)Ljava/lang/Thread;

    move-result-object p0

    return-object p0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->instance:Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/core/b;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/b;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x5

    .line 14
    invoke-direct {v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;-><init>(ILjava/util/concurrent/ThreadFactory;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->instance:Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;

    .line 18
    .line 19
    return-object v0
.end method

.method private static synthetic lambda$getInstance$0(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$getInstance$1(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/core/c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/c;-><init>(Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/lang/Thread;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method


# virtual methods
.method public shutdownPool()V
    .locals 1

    .line 1
    invoke-interface {p0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->instance:Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;

    .line 6
    .line 7
    return-void
.end method

.method public submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Runnable;",
            ")",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;

    .line 5
    .line 6
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
