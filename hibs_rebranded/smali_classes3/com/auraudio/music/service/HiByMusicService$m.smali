.class public Lcom/auraudio/music/service/HiByMusicService$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/AudioManager$OnAudioFocusChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/service/HiByMusicService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "m"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/service/HiByMusicService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioFocusChange(I)V
    .locals 5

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 14
    .line 15
    invoke-static {v2}, Lcom/auraudio/music/service/HiByMusicService;->b(Lcom/auraudio/music/service/HiByMusicService;)Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "audio_focus_other"

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-virtual {v1, v3, v2, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v0, :cond_c

    .line 27
    .line 28
    const/4 v2, -0x3

    .line 29
    if-eq p1, v2, :cond_b

    .line 30
    .line 31
    const/4 v2, -0x2

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eq p1, v2, :cond_8

    .line 34
    .line 35
    const/4 v2, -0x1

    .line 36
    if-eq p1, v2, :cond_3

    .line 37
    .line 38
    if-eq p1, v3, :cond_0

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/service/HiByMusicService;->D()Lorg/apache/log4j/Logger;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v2, "onAudioFocusChange: "

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_2

    .line 65
    .line 66
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 67
    .line 68
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->o(Lcom/auraudio/music/service/HiByMusicService;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_1

    .line 73
    .line 74
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-nez p1, :cond_1

    .line 79
    .line 80
    invoke-interface {v0, v3}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playOrPause(Z)Z

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 84
    .line 85
    invoke-static {p1, v4}, Lcom/auraudio/music/service/HiByMusicService;->r(Lcom/auraudio/music/service/HiByMusicService;Z)Z

    .line 86
    .line 87
    .line 88
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_2

    .line 93
    .line 94
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 99
    .line 100
    invoke-static {v0}, Lcom/auraudio/music/service/HiByMusicService;->z(Lcom/auraudio/music/service/HiByMusicService;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    invoke-virtual {p1, v0}, LR4/i;->x(Z)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, LR4/i;->w()V

    .line 113
    .line 114
    .line 115
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 116
    .line 117
    invoke-static {p1, v3}, Lcom/auraudio/music/service/HiByMusicService;->A(Lcom/auraudio/music/service/HiByMusicService;Z)Z

    .line 118
    .line 119
    .line 120
    goto/16 :goto_2

    .line 121
    .line 122
    :cond_3
    new-instance p1, Ljava/lang/Exception;

    .line 123
    .line 124
    const-string v2, "###onAudioFocusChange:AUDIOFOCUS_LOSS"

    .line 125
    .line 126
    invoke-direct {p1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 130
    .line 131
    .line 132
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-eqz p1, :cond_5

    .line 137
    .line 138
    if-eqz v1, :cond_4

    .line 139
    .line 140
    return-void

    .line 141
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 142
    .line 143
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->B(Lcom/auraudio/music/service/HiByMusicService;)Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-nez p1, :cond_5

    .line 148
    .line 149
    invoke-interface {v0, v4}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playOrPause(Z)Z

    .line 150
    .line 151
    .line 152
    new-instance p1, Ljava/lang/Exception;

    .line 153
    .line 154
    const-string v0, "###onAudioFocusChange:AUDIOFOCUS_LOSS playOrPause false"

    .line 155
    .line 156
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 160
    .line 161
    .line 162
    :cond_5
    new-instance p1, Ljava/lang/Exception;

    .line 163
    .line 164
    const-string v0, "##onAudioFocusChange:AUDIOFOCUS_LOSS pause"

    .line 165
    .line 166
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 170
    .line 171
    .line 172
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 173
    .line 174
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->C(Lcom/auraudio/music/service/HiByMusicService;)Landroid/media/AudioTrack;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    if-eqz p1, :cond_6

    .line 179
    .line 180
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 181
    .line 182
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->C(Lcom/auraudio/music/service/HiByMusicService;)Landroid/media/AudioTrack;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-virtual {p1}, Landroid/media/AudioTrack;->pause()V

    .line 187
    .line 188
    .line 189
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    if-eqz p1, :cond_7

    .line 194
    .line 195
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->pause()V

    .line 196
    .line 197
    .line 198
    goto :goto_1

    .line 199
    :cond_7
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtils;->pause()V

    .line 200
    .line 201
    .line 202
    :goto_1
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-virtual {p1}, LR4/i;->t()V

    .line 207
    .line 208
    .line 209
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 210
    .line 211
    invoke-static {p1, v4}, Lcom/auraudio/music/service/HiByMusicService;->A(Lcom/auraudio/music/service/HiByMusicService;Z)Z

    .line 212
    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_8
    invoke-static {}, Lcom/auraudio/music/service/HiByMusicService;->D()Lorg/apache/log4j/Logger;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    const-string v2, "12-19-log onAudioFocusChange:AUDIOFOCUS_LOSS_TRANSIENT "

    .line 220
    .line 221
    invoke-virtual {p1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 225
    .line 226
    .line 227
    move-result p1

    .line 228
    if-eqz p1, :cond_c

    .line 229
    .line 230
    if-eqz v1, :cond_9

    .line 231
    .line 232
    return-void

    .line 233
    :cond_9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    if-eqz p1, :cond_a

    .line 238
    .line 239
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-virtual {p1, v4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setMmqFlagForSystemAudioManger(I)V

    .line 244
    .line 245
    .line 246
    :cond_a
    invoke-interface {v0, v4}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playOrPause(Z)Z

    .line 247
    .line 248
    .line 249
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$m;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 250
    .line 251
    invoke-static {p1, v3}, Lcom/auraudio/music/service/HiByMusicService;->r(Lcom/auraudio/music/service/HiByMusicService;Z)Z

    .line 252
    .line 253
    .line 254
    goto :goto_2

    .line 255
    :cond_b
    invoke-static {}, Lcom/auraudio/music/service/HiByMusicService;->D()Lorg/apache/log4j/Logger;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    const-string v0, "12-19-log onAudioFocusChange: AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK "

    .line 260
    .line 261
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    :cond_c
    :goto_2
    return-void
.end method
