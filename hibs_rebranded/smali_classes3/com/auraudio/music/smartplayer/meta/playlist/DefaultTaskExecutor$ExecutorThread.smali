.class Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ExecutorThread"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->isQuit:Z

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mCommandQueue:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/Command;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 18
    .line 19
    iput-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mCurrentProccessingCmd:Lcom/auraudio/music/smartplayer/meta/playlist/Command;

    .line 20
    .line 21
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;->CMD_STATE_RUNNING:Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->setState(Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 27
    .line 28
    .line 29
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;->CMD_STATE_FINISH:Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->setState(Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mCurrentProccessingCmd:Lcom/auraudio/music/smartplayer/meta/playlist/Command;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 41
    .line 42
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mLock:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter v0

    .line 45
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 46
    .line 47
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;->STATE_WAITING:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;

    .line 48
    .line 49
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    :try_start_1
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mLock:Ljava/lang/Object;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catchall_0
    move-exception v1

    .line 58
    goto :goto_2

    .line 59
    :catch_0
    move-exception v1

    .line 60
    :try_start_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :goto_1
    monitor-exit v0

    .line 64
    goto :goto_0

    .line 65
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 66
    throw v1

    .line 67
    :cond_1
    return-void
.end method
