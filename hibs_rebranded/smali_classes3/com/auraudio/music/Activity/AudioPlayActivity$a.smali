.class public Lcom/auraudio/music/Activity/AudioPlayActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/AudioPlayActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$a;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/AudioPlayActivity$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayActivity$a;->d()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/AudioPlayActivity$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayActivity$a;->e()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Activity/AudioPlayActivity$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayActivity$a;->f()V

    return-void
.end method


# virtual methods
.method public final synthetic d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$a;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->Z3(Lcom/auraudio/music/Activity/AudioPlayActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic e()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/dlna/DlnaManager;->getInstance()Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dispose()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/media/dlna/DlnaManager;->getInstance()Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/media/dlna/DlnaManager;->startDmc(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$a;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 20
    .line 21
    new-instance v1, Lcom/auraudio/music/Activity/u0;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/u0;-><init>(Lcom/auraudio/music/Activity/AudioPlayActivity$a;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final synthetic f()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$a;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 10
    .line 11
    invoke-static {v1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->X3(Lcom/auraudio/music/Activity/AudioPlayActivity;)Ljava/lang/Runnable;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$a;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->Y3(Lcom/auraudio/music/Activity/AudioPlayActivity;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lcom/auraudio/music/Activity/s0;

    .line 36
    .line 37
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/s0;-><init>(Lcom/auraudio/music/Activity/AudioPlayActivity$a;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public run()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$a;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 13
    .line 14
    const v1, 0x7f130206

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lcom/auraudio/music/Activity/t0;

    .line 22
    .line 23
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/t0;-><init>(Lcom/auraudio/music/Activity/AudioPlayActivity$a;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/AudioPlayActivity;->W3(Lcom/auraudio/music/Activity/AudioPlayActivity;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
