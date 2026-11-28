.class Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;
.super Landroid/os/HandlerThread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/util/AudioUtilsHiRes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MyThread"
.end annotation


# instance fields
.field mRunning:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "AudioUtilsMonitor"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;->mRunning:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public onLooperPrepared()V
    .locals 2

    .line 1
    new-instance v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyHandler;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyHandler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->access$102(Landroid/os/Handler;)Landroid/os/Handler;

    .line 11
    .line 12
    .line 13
    monitor-enter p0

    .line 14
    const/4 v0, 0x1

    .line 15
    :try_start_0
    iput-boolean v0, p0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;->mRunning:Z

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 18
    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw v0
.end method
