.class public Lcom/auraudio/music/tools/LineHandler;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/LineHandler$UpDataCount;,
        Lcom/auraudio/music/tools/LineHandler$InstanceHolder;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "LineHandler"


# instance fields
.field private mUpDataCount:Lcom/auraudio/music/tools/LineHandler$UpDataCount;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/tools/LineHandler$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/LineHandler;-><init>()V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/LineHandler;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/LineHandler$InstanceHolder;->access$100()Lcom/auraudio/music/tools/LineHandler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private playFastForward()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->position()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 28
    .line 29
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 30
    .line 31
    sub-int v4, v2, v1

    .line 32
    .line 33
    sub-int v4, v3, v4

    .line 34
    .line 35
    const/16 v5, 0x1388

    .line 36
    .line 37
    if-le v4, v5, :cond_0

    .line 38
    .line 39
    add-int/2addr v2, v5

    .line 40
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->seek(I)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    add-int/2addr v1, v3

    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->seek(I)V

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_0
    return-void
.end method

.method private playNext()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playNext()Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private playOrPause(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->playpause()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-object v2, Lcom/auraudio/music/tools/LineHandler$1;->$SwitchMap$com$hiby$music$sdk$MediaPlayer$PlayerState:[I

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    aget v1, v2, v1

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    if-eq v1, v2, :cond_5

    .line 43
    .line 44
    const/4 v2, 0x2

    .line 45
    if-eq v1, v2, :cond_4

    .line 46
    .line 47
    const/4 v2, 0x3

    .line 48
    if-eq v1, v2, :cond_3

    .line 49
    .line 50
    const/4 v2, 0x4

    .line 51
    if-eq v1, v2, :cond_3

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-eqz v1, :cond_6

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_6

    .line 65
    .line 66
    if-eqz p1, :cond_6

    .line 67
    .line 68
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->playIndex(I)Z

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    if-eqz p1, :cond_6

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play()V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    .line 83
    .line 84
    .line 85
    :cond_6
    :goto_0
    return-void
.end method

.method private playPrevious()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playPrevious()Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private playRewind()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->position()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 28
    .line 29
    sub-int v3, v2, v1

    .line 30
    .line 31
    const/16 v4, 0x1388

    .line 32
    .line 33
    if-le v3, v4, :cond_0

    .line 34
    .line 35
    sub-int/2addr v2, v4

    .line 36
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->seek(I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->seek(I)V

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "LineHandler handleMessage msg:"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget v0, p1, Landroid/os/Message;->what:I

    .line 26
    .line 27
    const/16 v1, 0x64

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    if-eq v0, v1, :cond_4

    .line 31
    .line 32
    const/16 v1, 0xc8

    .line 33
    .line 34
    const-string v3, "key_count"

    .line 35
    .line 36
    if-eq v0, v1, :cond_3

    .line 37
    .line 38
    const/16 v1, 0xc9

    .line 39
    .line 40
    if-eq v0, v1, :cond_0

    .line 41
    .line 42
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_0

    .line 46
    .line 47
    :cond_0
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    new-instance v0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v1, "keycount  : "

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    if-ne p1, v2, :cond_1

    .line 76
    .line 77
    invoke-direct {p0, v2}, Lcom/auraudio/music/tools/LineHandler;->playOrPause(Z)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_0

    .line 81
    .line 82
    :cond_1
    const/4 v0, 0x2

    .line 83
    if-ne p1, v0, :cond_2

    .line 84
    .line 85
    invoke-direct {p0}, Lcom/auraudio/music/tools/LineHandler;->playNext()V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    const/4 v0, 0x3

    .line 90
    if-ne p1, v0, :cond_7

    .line 91
    .line 92
    invoke-direct {p0}, Lcom/auraudio/music/tools/LineHandler;->playPrevious()V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    iget-object v0, p0, Lcom/auraudio/music/tools/LineHandler;->mUpDataCount:Lcom/auraudio/music/tools/LineHandler$UpDataCount;

    .line 105
    .line 106
    if-eqz v0, :cond_7

    .line 107
    .line 108
    invoke-interface {v0, p1}, Lcom/auraudio/music/tools/LineHandler$UpDataCount;->updataCount(I)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_4
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    const-string v0, "key_code"

    .line 117
    .line 118
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    const/16 v0, 0x4f

    .line 123
    .line 124
    if-eq p1, v0, :cond_6

    .line 125
    .line 126
    const/16 v0, 0x7e

    .line 127
    .line 128
    if-eq p1, v0, :cond_6

    .line 129
    .line 130
    const/16 v0, 0x7f

    .line 131
    .line 132
    const/4 v1, 0x0

    .line 133
    if-eq p1, v0, :cond_5

    .line 134
    .line 135
    packed-switch p1, :pswitch_data_0

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :pswitch_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/LineHandler;->playFastForward()V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :pswitch_1
    invoke-direct {p0}, Lcom/auraudio/music/tools/LineHandler;->playRewind()V

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :pswitch_2
    invoke-direct {p0}, Lcom/auraudio/music/tools/LineHandler;->playPrevious()V

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :pswitch_3
    invoke-direct {p0}, Lcom/auraudio/music/tools/LineHandler;->playNext()V

    .line 152
    .line 153
    .line 154
    goto :goto_0

    .line 155
    :pswitch_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    if-eqz p1, :cond_7

    .line 164
    .line 165
    invoke-direct {p0, v1}, Lcom/auraudio/music/tools/LineHandler;->playOrPause(Z)V

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_5
    invoke-direct {p0, v1}, Lcom/auraudio/music/tools/LineHandler;->playOrPause(Z)V

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_6
    :pswitch_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    xor-int/2addr p1, v2

    .line 182
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/LineHandler;->playOrPause(Z)V

    .line 183
    .line 184
    .line 185
    :cond_7
    :goto_0
    return-void

    .line 186
    nop

    .line 187
    :pswitch_data_0
    .packed-switch 0x55
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public setupdataCountListener(Lcom/auraudio/music/tools/LineHandler$UpDataCount;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/LineHandler;->mUpDataCount:Lcom/auraudio/music/tools/LineHandler$UpDataCount;

    .line 2
    .line 3
    return-void
.end method
