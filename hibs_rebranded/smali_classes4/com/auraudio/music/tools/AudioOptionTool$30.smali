.class Lcom/auraudio/music/tools/AudioOptionTool$30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/AudioOptionTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(II)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool$30;->lambda$run$0(II)V

    return-void
.end method

.method public static synthetic b(II)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool$30;->lambda$run$1(II)V

    return-void
.end method

.method private static synthetic lambda$run$0(II)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->showSortDialog(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$run$1(II)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/i0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/tools/i0;-><init>(II)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$2800()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$2800()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$2800()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$2800()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 34
    .line 35
    .line 36
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    new-instance v0, Lcom/auraudio/music/tools/g0;

    .line 44
    .line 45
    invoke-direct {v0}, Lcom/auraudio/music/tools/g0;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->setOnSortListener(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$OnSortListener;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->sortAudiosFromDownload(Landroid/content/Context;Ljava/util/List;)V

    .line 56
    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->setOnSortListener(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$OnSortListener;)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->invalidCountOfAudioItems()V

    .line 67
    .line 68
    .line 69
    new-instance v0, Lcom/auraudio/music/tools/h0;

    .line 70
    .line 71
    invoke-direct {v0}, Lcom/auraudio/music/tools/h0;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$2900()Ljava/lang/Runnable;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$2900()Ljava/lang/Runnable;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const-wide/16 v2, 0x3e8

    .line 105
    .line 106
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 107
    .line 108
    .line 109
    :cond_1
    return-void

    .line 110
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 111
    throw v1
.end method
