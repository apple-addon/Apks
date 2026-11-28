.class public Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public c:Lcom/auraudio/music/smartplayer/SmartPlayer;

.field public d:Landroid/os/Handler;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "HandlerLeak"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x6f

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->a:I

    .line 7
    .line 8
    const/16 v0, 0x70

    .line 9
    .line 10
    iput v0, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->b:I

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver$a;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver$a;-><init>(Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->d:Landroid/os/Handler;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 4

    .line 1
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-virtual {v0, v1}, Landroid/bluetooth/BluetoothAdapter;->getProfileConnectionState(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v2}, Landroid/bluetooth/BluetoothAdapter;->getProfileConnectionState(I)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v2, 0x0

    .line 25
    :cond_1
    :goto_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 26
    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v3, "tag-n debug 12-28 checkIsBluetoothConnected : "

    .line 33
    .line 34
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return v2
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 6

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "AudioBecomingNoisyIntentReceiver onReceive "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "android.media.AUDIO_BECOMING_NOISY"

    .line 30
    .line 31
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const-wide/16 v1, 0x258

    .line 36
    .line 37
    const/16 v3, 0x70

    .line 38
    .line 39
    if-eqz v0, :cond_6

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const-string v0, "isUsbConnected"

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    invoke-virtual {p2, v0, p1, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-eqz p1, :cond_4

    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_0

    .line 69
    .line 70
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/SmartPlayer;->isUsbConnected:Z

    .line 75
    .line 76
    if-eqz p1, :cond_1

    .line 77
    .line 78
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_4

    .line 87
    .line 88
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    const/16 p2, 0xdf

    .line 101
    .line 102
    if-ne p1, p2, :cond_2

    .line 103
    .line 104
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const/4 p2, 0x0

    .line 109
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playOrPause(Z)Z

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->a()Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-eqz p1, :cond_3

    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->d:Landroid/os/Handler;

    .line 120
    .line 121
    const/16 p2, 0x6f

    .line 122
    .line 123
    const-wide/16 v4, 0x7d0

    .line 124
    .line 125
    invoke-virtual {p1, p2, v4, v5}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    .line 134
    .line 135
    .line 136
    :cond_4
    :goto_0
    const-string p1, "RS8II"

    .line 137
    .line 138
    sget-object p2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-eqz p1, :cond_b

    .line 145
    .line 146
    iget-object p1, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->d:Landroid/os/Handler;

    .line 147
    .line 148
    invoke-virtual {p1, v3}, Landroid/os/Handler;->hasMessages(I)Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_5

    .line 153
    .line 154
    iget-object p1, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->d:Landroid/os/Handler;

    .line 155
    .line 156
    invoke-virtual {p1, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 157
    .line 158
    .line 159
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->d:Landroid/os/Handler;

    .line 160
    .line 161
    invoke-virtual {p1, v3, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_6
    const-string p1, "broadcast_headset"

    .line 166
    .line 167
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-nez p1, :cond_9

    .line 172
    .line 173
    const-string p1, "broadcast_headset_settings"

    .line 174
    .line 175
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    if-eqz p1, :cond_7

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_7
    const-string p1, "android.media.CARD_CHANGED_ACTION"

    .line 183
    .line 184
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-eqz p1, :cond_8

    .line 189
    .line 190
    invoke-static {}, Lcom/hiby/music/sdk/Util;->updateDevicesMmqRate()V

    .line 191
    .line 192
    .line 193
    iget-object p1, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->d:Landroid/os/Handler;

    .line 194
    .line 195
    const-wide/16 v0, 0xc8

    .line 196
    .line 197
    invoke-virtual {p1, v3, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 198
    .line 199
    .line 200
    goto :goto_2

    .line 201
    :cond_8
    const-string p1, "stop_play_music_from_windomanger"

    .line 202
    .line 203
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    if-eqz p1, :cond_b

    .line 208
    .line 209
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    new-instance p2, Ljava/lang/StringBuilder;

    .line 218
    .line 219
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 220
    .line 221
    .line 222
    const-string v0, "onReceive: stop_play_music_from_windomanger playing "

    .line 223
    .line 224
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    const-string v0, ""

    .line 235
    .line 236
    invoke-static {v0, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 237
    .line 238
    .line 239
    if-eqz p1, :cond_b

    .line 240
    .line 241
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    .line 246
    .line 247
    .line 248
    goto :goto_2

    .line 249
    :cond_9
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 250
    .line 251
    .line 252
    move-result p1

    .line 253
    if-eqz p1, :cond_b

    .line 254
    .line 255
    iget-object p1, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->d:Landroid/os/Handler;

    .line 256
    .line 257
    invoke-virtual {p1, v3}, Landroid/os/Handler;->hasMessages(I)Z

    .line 258
    .line 259
    .line 260
    move-result p1

    .line 261
    if-eqz p1, :cond_a

    .line 262
    .line 263
    iget-object p1, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->d:Landroid/os/Handler;

    .line 264
    .line 265
    invoke-virtual {p1, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 266
    .line 267
    .line 268
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;->d:Landroid/os/Handler;

    .line 269
    .line 270
    invoke-virtual {p1, v3, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 271
    .line 272
    .line 273
    :cond_b
    :goto_2
    return-void
.end method
