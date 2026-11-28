.class Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;
.super Landroid/os/HandlerThread;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "BackgroundWorker"
.end annotation


# instance fields
.field mRunning:Z

.field mSelf:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->name()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;->mRunning:Z

    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;->mSelf:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;I)V
    .locals 1

    .line 4
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->name()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    const/4 p2, 0x0

    .line 5
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;->mRunning:Z

    .line 6
    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;->mSelf:Ljava/lang/ref/WeakReference;

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;->mSelf:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->onCommand(Landroid/os/Message;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1
.end method

.method public onLooperPrepared()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;->mSelf:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mH:Landroid/os/Handler;

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    new-instance v1, Landroid/os/Handler;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {v1, v2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mH:Landroid/os/Handler;

    .line 26
    .line 27
    :cond_1
    const/4 v1, 0x1

    .line 28
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;->mRunning:Z

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->onFirstRun()V

    .line 34
    .line 35
    .line 36
    return-void
.end method
