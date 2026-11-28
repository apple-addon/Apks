.class public Lcom/auraudio/music/smartplayer/queue/Cooker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/queue/IQueueTask;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/queue/Cooker$InstanceHolder;,
        Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;
    }
.end annotation


# instance fields
.field private cookTaskQueue:Ljava/util/concurrent/ArrayBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ArrayBlockingQueue<",
            "Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;",
            ">;"
        }
    .end annotation
.end field

.field private isTaskLooping:Z

.field private thread:Ljava/lang/Thread;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/queue/Cooker$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/queue/Cooker;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/queue/Cooker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/queue/Cooker;->lambda$doLoopQueue$0()V

    return-void
.end method

.method private doLoopQueue()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->thread:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->isTaskLooping:Z

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->thread:Ljava/lang/Thread;

    .line 13
    .line 14
    :cond_0
    new-instance v0, Ljava/lang/Thread;

    .line 15
    .line 16
    new-instance v1, Lcom/auraudio/music/smartplayer/queue/a;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/queue/a;-><init>(Lcom/auraudio/music/smartplayer/queue/Cooker;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->thread:Ljava/lang/Thread;

    .line 25
    .line 26
    const-string v1, "cooker_thread"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->thread:Ljava/lang/Thread;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/queue/Cooker;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/queue/Cooker$InstanceHolder;->access$100()Lcom/auraudio/music/smartplayer/queue/Cooker;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private synthetic lambda$doLoopQueue$0()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->isTaskLooping:Z

    .line 3
    .line 4
    :goto_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->isTaskLooping:Z

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/Thread;->isInterrupted()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->cookTaskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->take()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->access$200(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->access$200(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->access$300(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->access$400(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->access$500(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->access$600(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v1, v2, v3, v4, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->execCook(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    .line 56
    .line 57
    .line 58
    const-wide/16 v0, 0x1f4

    .line 59
    .line 60
    invoke-static {v0, v1}, Landroid/os/SystemClock;->sleep(J)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catch_0
    move-exception v0

    .line 65
    goto :goto_1

    .line 66
    :catch_1
    move-exception v0

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    new-instance v0, Ljava/lang/NullPointerException;

    .line 69
    .line 70
    const-string v1, "genenicPlaylist must not be null"

    .line 71
    .line 72
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->isTaskLooping:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->thread:Ljava/lang/Thread;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->thread:Ljava/lang/Thread;

    .line 13
    .line 14
    return-void
.end method

.method public init()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->cookTaskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/queue/Cooker;->doLoopQueue()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public put(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;IILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 6

    .line 1
    invoke-virtual {p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->newPlayIndexArg(IILjava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;

    move-result-object p3

    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->newPlayIndexCookCallback(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;

    move-result-object v3

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/queue/Cooker;->put(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public put(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 8

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->cookTaskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->clear()V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker;->cookTaskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    new-instance v7, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;

    move-object v1, v7

    move-object v2, p1

    move v3, p2

    move-object v4, p3

    move v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    invoke-virtual {v0, v7}, Ljava/util/concurrent/ArrayBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 4
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
