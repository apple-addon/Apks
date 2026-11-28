.class public Lcom/auraudio/music/service/HiByMusicService$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/service/HiByMusicService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/service/HiByMusicService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$a;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 4

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_6

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-eq p1, v1, :cond_5

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    if-eq p1, v1, :cond_4

    .line 11
    .line 12
    const/4 v1, 0x5

    .line 13
    if-eq p1, v1, :cond_2

    .line 14
    .line 15
    const/4 v1, 0x6

    .line 16
    if-eq p1, v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x7

    .line 19
    if-eq p1, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, LJ4/p;->b0()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$a;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->k(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstanceWithoutCheckNull()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-nez p1, :cond_3

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$a;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->c(Lcom/auraudio/music/service/HiByMusicService;)Landroid/os/Handler;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-wide/16 v2, 0xc8

    .line 49
    .line 50
    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 51
    .line 52
    .line 53
    return v0

    .line 54
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$a;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->i(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$a;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->j(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_4
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-virtual {p1, v1}, LR4/i;->H(Z)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_5
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, LR4/i;->u()V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$a;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 90
    .line 91
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-static {p1, v1}, Lcom/auraudio/music/service/HiByMusicService;->f(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 100
    .line 101
    .line 102
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService$a;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 107
    .line 108
    invoke-static {v1}, Lcom/auraudio/music/service/HiByMusicService;->e(Lcom/auraudio/music/service/HiByMusicService;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-static {v1, v2}, Lcom/auraudio/music/service/HiByMusicService;->g(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Landroid/media/MediaMetadata;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {p1, v1}, LR4/i;->z(Landroid/media/MediaMetadata;)V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$a;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 120
    .line 121
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->e(Lcom/auraudio/music/service/HiByMusicService;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-static {p1, v1}, Lcom/auraudio/music/service/HiByMusicService;->h(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 126
    .line 127
    .line 128
    :goto_0
    return v0
.end method
