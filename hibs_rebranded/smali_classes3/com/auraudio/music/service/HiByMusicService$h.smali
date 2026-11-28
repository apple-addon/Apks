.class public Lcom/auraudio/music/service/HiByMusicService$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR4/i$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/service/HiByMusicService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/service/HiByMusicService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCustomAction(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    const-string p2, "com.auraudio.music.timing.stop"

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_2

    .line 8
    .line 9
    invoke-static {}, LE5/r;->j()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    rem-int/lit8 p2, p1, 0xf

    .line 14
    .line 15
    div-int/lit8 p1, p1, 0xf

    .line 16
    .line 17
    if-lez p2, :cond_0

    .line 18
    .line 19
    add-int/lit8 p1, p1, 0x2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 23
    .line 24
    :goto_0
    const/16 p2, 0x8

    .line 25
    .line 26
    if-le p1, p2, :cond_1

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    mul-int/lit8 p1, p1, 0xf

    .line 31
    .line 32
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 33
    .line 34
    invoke-static {p2, p1}, Lcom/auraudio/music/service/HiByMusicService;->u(Lcom/auraudio/music/service/HiByMusicService;I)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, LR4/i;->u()V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const-string p2, "com.auraudio.music.play.mode"

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->nextPlayMode()V

    .line 58
    .line 59
    .line 60
    :cond_3
    :goto_2
    return-void
.end method

.method public onPlay()V
    .locals 0

    return-void
.end method

.method public onPlayFromMediaId(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/service/HiByMusicService;->t(Lcom/auraudio/music/service/HiByMusicService;)LR4/e;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    new-instance v0, Lcom/auraudio/music/service/HiByMusicService$h$a;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/auraudio/music/service/HiByMusicService$h$a;-><init>(Lcom/auraudio/music/service/HiByMusicService$h;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2, p1, v0}, LR4/e;->I(Ljava/lang/String;LR4/e$f;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onPlayFromSearch(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f130475

    .line 6
    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    const/4 v0, 0x1

    .line 43
    if-le p2, v0, :cond_0

    .line 44
    .line 45
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playNext()Z

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAllMusic()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    if-lez p2, :cond_1

    .line 62
    .line 63
    const/4 p2, 0x0

    .line 64
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 79
    .line 80
    invoke-static {p2}, Lcom/auraudio/music/service/HiByMusicService;->b(Lcom/auraudio/music/service/HiByMusicService;)Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p1, p2}, LR4/i;->D(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 93
    .line 94
    invoke-static {v0}, Lcom/auraudio/music/service/HiByMusicService;->v(Lcom/auraudio/music/service/HiByMusicService;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-nez v0, :cond_3

    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 101
    .line 102
    new-instance v2, Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-static {v0, v2}, Lcom/auraudio/music/service/HiByMusicService;->w(Lcom/auraudio/music/service/HiByMusicService;Ljava/util/List;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 111
    .line 112
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/service/HiByMusicService;->x(Lcom/auraudio/music/service/HiByMusicService;Ljava/lang/String;Landroid/os/Bundle;)Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    if-eqz p1, :cond_5

    .line 117
    .line 118
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    if-nez p2, :cond_4

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_4
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-virtual {p2, p1}, LR4/i;->B(Ljava/util/List;)V

    .line 130
    .line 131
    .line 132
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 133
    .line 134
    invoke-static {p2, p1}, Lcom/auraudio/music/service/HiByMusicService;->y(Lcom/auraudio/music/service/HiByMusicService;Ljava/util/List;)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_5
    :goto_0
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 143
    .line 144
    invoke-static {p2}, Lcom/auraudio/music/service/HiByMusicService;->b(Lcom/auraudio/music/service/HiByMusicService;)Landroid/content/Context;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-virtual {p1, p2}, LR4/i;->D(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    :goto_1
    return-void
.end method

.method public onSkipToQueueItem(J)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->c(Lcom/auraudio/music/service/HiByMusicService;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x1

    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
