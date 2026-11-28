.class public Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;
.super Ljava/util/concurrent/FutureTask;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "LoadFutureTask"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/FutureTask<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;",
        ">;",
        "Ljava/lang/Comparable<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;",
        ">;"
    }
.end annotation


# instance fields
.field private final loadRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;)V
    .locals 0
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p2, p1}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/lang/Runnable;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;->loadRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public compareTo(Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;)I
    .locals 4
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;->loadRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;)J

    move-result-wide v0

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;->loadRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;)J

    move-result-wide v2

    sub-long/2addr v0, v2

    long-to-int p1, v0

    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;->compareTo(Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadFutureTask;)I

    move-result p1

    return p1
.end method
