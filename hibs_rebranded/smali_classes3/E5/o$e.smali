.class public LE5/o$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE5/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public a:Lcom/huawei/hmsauto/intelligence/appmanager/MediaPlayerManager;

.field public final synthetic b:LE5/o;


# direct methods
.method public constructor <init>(LE5/o;Lcom/huawei/hmsauto/intelligence/appmanager/MediaPlayerManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE5/o$e;->b:LE5/o;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LE5/o$e;->a:Lcom/huawei/hmsauto/intelligence/appmanager/MediaPlayerManager;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(LE5/o$e;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LE5/o$e;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LE5/o$e;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LE5/o$e;->d(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LE5/o$e;)Lcom/huawei/hmsauto/intelligence/appmanager/MediaPlayerManager;
    .locals 0

    .line 1
    iget-object p0, p0, LE5/o$e;->a:Lcom/huawei/hmsauto/intelligence/appmanager/MediaPlayerManager;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public Dragchange()V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic d(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-eqz p3, :cond_1

    .line 12
    .line 13
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-eqz p3, :cond_1

    .line 26
    .line 27
    iget-object p3, p0, LE5/o$e;->b:LE5/o;

    .line 28
    .line 29
    invoke-static {p3}, LE5/o;->h(LE5/o;)V

    .line 30
    .line 31
    .line 32
    iget-object p3, p0, LE5/o$e;->b:LE5/o;

    .line 33
    .line 34
    invoke-static {p3}, LE5/o;->i(LE5/o;)Lcom/huawei/hmsauto/intelligence/utils/MediaInfo;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p3, v0}, Lcom/huawei/hmsauto/intelligence/utils/MediaInfo;->setNowPlayingInfoPropertyItemName(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p3, p0, LE5/o$e;->b:LE5/o;

    .line 46
    .line 47
    invoke-static {p3}, LE5/o;->i(LE5/o;)Lcom/huawei/hmsauto/intelligence/utils/MediaInfo;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p3, p1}, Lcom/huawei/hmsauto/intelligence/utils/MediaInfo;->setNowPlayingInfoPropertyArtist(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, LE5/o$e;->b:LE5/o;

    .line 59
    .line 60
    invoke-static {p1}, LE5/o;->i(LE5/o;)Lcom/huawei/hmsauto/intelligence/utils/MediaInfo;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1, p2}, Lcom/huawei/hmsauto/intelligence/utils/MediaInfo;->setNowPlayingInfoPropertyArtwork(Landroid/graphics/Bitmap;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, LE5/o$e;->b:LE5/o;

    .line 68
    .line 69
    invoke-static {p1}, LE5/o;->j(LE5/o;)Landroid/graphics/Bitmap;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_0

    .line 74
    .line 75
    :try_start_0
    iget-object p1, p0, LE5/o$e;->b:LE5/o;

    .line 76
    .line 77
    invoke-static {p1}, LE5/o;->j(LE5/o;)Landroid/graphics/Bitmap;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 87
    .line 88
    .line 89
    :cond_0
    :goto_0
    iget-object p1, p0, LE5/o$e;->b:LE5/o;

    .line 90
    .line 91
    invoke-static {p1, p2}, LE5/o;->k(LE5/o;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, LE5/o$e;->b:LE5/o;

    .line 95
    .line 96
    iget-object p2, p0, LE5/o$e;->a:Lcom/huawei/hmsauto/intelligence/appmanager/MediaPlayerManager;

    .line 97
    .line 98
    invoke-static {p1, p2}, LE5/o;->o(LE5/o;Lcom/huawei/hmsauto/intelligence/appmanager/MediaPlayerManager;)V

    .line 99
    .line 100
    .line 101
    :cond_1
    return-void
.end method

.method public final synthetic e()V
    .locals 3

    .line 1
    iget-object v0, p0, LE5/o$e;->b:LE5/o;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {v0, v1}, LE5/o;->n(LE5/o;Z)Z

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object v0, p0, LE5/o$e;->a:Lcom/huawei/hmsauto/intelligence/appmanager/MediaPlayerManager;

    .line 15
    .line 16
    iget-object v1, p0, LE5/o$e;->b:LE5/o;

    .line 17
    .line 18
    invoke-static {v1}, LE5/o;->m(LE5/o;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    sget-object v1, Lcom/huawei/hmsauto/intelligence/utils/PlayStatusType;->PLAYING:Lcom/huawei/hmsauto/intelligence/utils/PlayStatusType;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception v0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    sget-object v1, Lcom/huawei/hmsauto/intelligence/utils/PlayStatusType;->STOP:Lcom/huawei/hmsauto/intelligence/utils/PlayStatusType;

    .line 30
    .line 31
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v1, v2}, Lcom/huawei/hmsauto/intelligence/appmanager/MediaPlayerManager;->notifyPlayStatusInfo(Lcom/huawei/hmsauto/intelligence/utils/PlayStatusType;Ljava/lang/String;)I
    :try_end_0
    .catch Lcom/huawei/hmsauto/intelligence/exception/DteRemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 44
    .line 45
    .line 46
    :goto_2
    return-void
.end method

.method public playMusicwillChange()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, LE5/o$e;->b:LE5/o;

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, LE5/p;

    .line 18
    .line 19
    invoke-direct {v3, p0, v0}, LE5/p;-><init>(LE5/o$e;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v2, v0, v3}, LE5/o;->l(LE5/o;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LE5/o$b;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public playStateChange(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, LE5/q;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LE5/q;-><init>(LE5/o$e;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
