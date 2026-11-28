.class public Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayOpEventHandlerThread"
.end annotation


# instance fields
.field private eventsQueue:Ljava/util/concurrent/ArrayBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ArrayBlockingQueue<",
            "Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;",
            ">;"
        }
    .end annotation
.end field

.field private isRunning:Z

.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 7
    .line 8
    const/16 v0, 0x64

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->eventsQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 14
    .line 15
    return-void
.end method

.method private _doLoopEventQueue()V
    .locals 2

    .line 1
    :goto_0
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->isRunning:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Thread;->isInterrupted()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->eventsQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->take()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;->handle()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    const-wide/16 v0, 0x32

    .line 26
    .line 27
    invoke-static {v0, v1}, Landroid/os/SystemClock;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception v0

    .line 32
    goto :goto_1

    .line 33
    :catch_1
    move-exception v0

    .line 34
    goto :goto_2

    .line 35
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 43
    .line 44
    .line 45
    const-string v0, "###playeropEvent interrupted###"

    .line 46
    .line 47
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/4 v0, 0x0

    .line 52
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->isRunning:Z

    .line 53
    .line 54
    return-void
.end method

.method public static synthetic access$1900(Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->isRunning:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public clearEvents()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->eventsQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->clear()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 9
    .line 10
    .line 11
    :goto_0
    return-void
.end method

.method public dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->isRunning:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public put(Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->isRunning:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->eventsQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->eventsQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception p1

    .line 18
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public run()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->isRunning:Z

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->_doLoopEventQueue()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
