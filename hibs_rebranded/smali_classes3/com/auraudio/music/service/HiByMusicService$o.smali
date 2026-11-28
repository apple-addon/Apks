.class public Lcom/auraudio/music/service/HiByMusicService$o;
.super Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/service/HiByMusicService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "o"
.end annotation


# instance fields
.field public final a:Ljava/lang/Runnable;

.field public final synthetic b:Lcom/auraudio/music/service/HiByMusicService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$o;->b:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lv6/a;

    .line 7
    .line 8
    invoke-direct {p1}, Lv6/a;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$o;->a:Ljava/lang/Runnable;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/service/HiByMusicService$o;->b()V

    return-void
.end method

.method public static synthetic b()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playNext()Z

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-static {p1}, LJ4/p;->R(Z)V

    .line 3
    .line 4
    .line 5
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService$o;->b:Lcom/auraudio/music/service/HiByMusicService;

    .line 6
    .line 7
    invoke-static {p2}, Lcom/auraudio/music/service/HiByMusicService;->F(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2, p1}, LJ4/p;->a0(Z)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$o;->b:Lcom/auraudio/music/service/HiByMusicService;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->G(Lcom/auraudio/music/service/HiByMusicService;)Z

    .line 20
    .line 21
    .line 22
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getTopActivity()Landroid/app/Activity;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p1, p2}, LJ4/p;->T(Landroid/app/Activity;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onCoverAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, LJ4/p;->Z(Landroid/graphics/Bitmap;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, LJ4/p;->a0(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onPlayModeChanged(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$o;->b:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->c(Lcom/auraudio/music/service/HiByMusicService;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x3

    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$o;->b:Lcom/auraudio/music/service/HiByMusicService;

    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/auraudio/music/service/HiByMusicService;->d(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;->onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-static {p1}, LJ4/p;->R(Z)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, LJ4/p;->a0(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$o;->b:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/service/HiByMusicService;->E(Lcom/auraudio/music/service/HiByMusicService;)LR4/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LR4/g;->b()V

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-virtual {p1, v0}, LJ4/p;->a0(Z)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-virtual {p1, v0}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 56
    .line 57
    .line 58
    :goto_1
    return-void
.end method
