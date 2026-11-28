.class public Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;,
        Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;
    }
.end annotation


# static fields
.field protected static final DEFAULT_TAG:Ljava/lang/String; = "#default_tag#"


# instance fields
.field isQuit:Z

.field protected mCommandQueue:Ljava/util/concurrent/ConcurrentLinkedQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentLinkedQueue<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Command;",
            ">;"
        }
    .end annotation
.end field

.field protected mCurrentProccessingCmd:Lcom/auraudio/music/smartplayer/meta/playlist/Command;

.field protected mExector:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;

.field mLock:Ljava/lang/Object;

.field protected mState:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mCommandQueue:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mLock:Ljava/lang/Object;

    .line 17
    .line 18
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mExector:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 26
    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public cancel(Ljava/lang/String;)Z
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "#default_tag#"

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mCommandQueue:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/Command;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->getTag()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->getTag()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->onCancel()V

    .line 40
    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/4 p1, 0x1

    .line 47
    return p1
.end method

.method public getCurrentProccessingCmd()Lcom/auraudio/music/smartplayer/meta/playlist/Command;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mCurrentProccessingCmd:Lcom/auraudio/music/smartplayer/meta/playlist/Command;

    .line 2
    .line 3
    return-object v0
.end method

.method public hasCommand(Ljava/lang/String;)Z
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "#default_tag#"

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mCommandQueue:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/Command;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->getTag()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_2
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public quit()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->isQuit:Z

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mExector:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mExector:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$ExecutorThread;

    .line 10
    .line 11
    const-wide/16 v1, 0x1f4

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/Thread;->join(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public sumbit(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->getTag()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mCommandQueue:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;->CMD_STATE_PENDING:Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->setState(Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mLock:Ljava/lang/Object;

    .line 20
    .line 21
    monitor-enter p1

    .line 22
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;

    .line 23
    .line 24
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;->STATE_WAITING:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;

    .line 25
    .line 26
    if-ne v0, v1, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mLock:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;->STATE_WORKING:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor$State;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    :goto_0
    monitor-exit p1

    .line 41
    goto :goto_2

    .line 42
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw v0

    .line 44
    :cond_1
    :goto_2
    return-void
.end method
