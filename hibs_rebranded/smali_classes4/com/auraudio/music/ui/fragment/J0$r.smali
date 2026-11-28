.class public Lcom/auraudio/music/ui/fragment/J0$r;
.super LH4/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/J0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "r"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/J0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-direct {p0}, LH4/v;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioComplete(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    return-void
.end method

.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 8
    .line 9
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const/4 v0, 0x5

    .line 14
    invoke-virtual {p2, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->A1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lcom/auraudio/music/ui/fragment/J0$r$b;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/J0$r$b;-><init>(Lcom/auraudio/music/ui/fragment/J0$r;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    const-wide/16 v0, -0x1

    .line 4
    .line 5
    iput-wide v0, p1, Lcom/auraudio/music/ui/fragment/J0;->z:J

    .line 6
    .line 7
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->z1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 p2, 0x1

    .line 12
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setStart(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/16 v0, 0x9

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v1, 0x3

    .line 39
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const/4 v1, 0x2

    .line 59
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 67
    .line 68
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 76
    .line 77
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 82
    .line 83
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x3

    .line 24
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onPlayModeChanged(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 8
    .line 9
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const/4 v0, 0x4

    .line 14
    invoke-virtual {p2, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 12
    .line 13
    const-wide/16 v0, -0x1

    .line 14
    .line 15
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/fragment/J0;->N1(Lcom/auraudio/music/ui/fragment/J0;J)J

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/Util;->checkIsPlayCloud()Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/J0;->V1(Lcom/auraudio/music/ui/fragment/J0;Z)Z

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->A1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/app/Activity;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance p2, Lcom/auraudio/music/ui/fragment/J0$r$a;

    .line 34
    .line 35
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/J0$r$a;-><init>(Lcom/auraudio/music/ui/fragment/J0$r;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public onRenderChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->A1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance p2, Lcom/auraudio/music/ui/fragment/J0$r$c;

    .line 8
    .line 9
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/J0$r$c;-><init>(Lcom/auraudio/music/ui/fragment/J0$r;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/J0;->g2(Lcom/auraudio/music/ui/fragment/J0;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x3

    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method
