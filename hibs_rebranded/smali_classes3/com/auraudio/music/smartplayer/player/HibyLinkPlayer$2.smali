.class Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDeviceInfoDataUpdate(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$4;->$SwitchMap$com$hiby$music$smartlink$client$SmartLinkUI:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    if-eq p2, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/DeviceInfo;->getCurVolume()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyVolumeChange(I)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public onMediaInfoDataUpdate(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$4;->$SwitchMap$com$hiby$music$smartlink$client$SmartLinkUI:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    const/16 v2, 0x104

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    const/4 v4, 0x1

    .line 14
    packed-switch v0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    :pswitch_0
    goto/16 :goto_4

    .line 18
    .line 19
    :pswitch_1
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getLyricFileLength()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getLyric()[B

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    array-length p2, p2

    .line 28
    int-to-long v2, p2

    .line 29
    cmp-long p2, v0, v2

    .line 30
    .line 31
    if-nez p2, :cond_c

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getLyric()[B

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 38
    .line 39
    invoke-static {v0, p2}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$900(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;[B)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 50
    .line 51
    new-instance v0, Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getLyric()[B

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([B)V

    .line 58
    .line 59
    .line 60
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$1002(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catch_0
    move-exception p2

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 67
    .line 68
    new-instance v1, Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getLyric()[B

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-direct {v1, v2, p2}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$1002(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Ljava/lang/String;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :goto_0
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getLyricPath()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$1102(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 94
    .line 95
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$1100(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 100
    .line 101
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$1000(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyLyricAvailable(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto/16 :goto_4

    .line 109
    .line 110
    :pswitch_2
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getPlayErrorCode()I

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_3

    .line 115
    .line 116
    if-eq p1, v4, :cond_2

    .line 117
    .line 118
    if-eq p1, v3, :cond_1

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_1
    const/16 v2, 0x101

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_2
    const/16 v2, 0x100

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_3
    const/4 v2, 0x0

    .line 128
    :goto_2
    if-eqz v2, :cond_c

    .line 129
    .line 130
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 131
    .line 132
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyErr(I)V

    .line 133
    .line 134
    .line 135
    goto/16 :goto_4

    .line 136
    .line 137
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 138
    .line 139
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyErr(I)V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_4

    .line 143
    .line 144
    :pswitch_4
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getProgress()Ljava/lang/Long;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 151
    .line 152
    .line 153
    move-result-wide v0

    .line 154
    invoke-static {p2, v0, v1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$702(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;J)J

    .line 155
    .line 156
    .line 157
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 158
    .line 159
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$700(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)J

    .line 160
    .line 161
    .line 162
    move-result-wide v0

    .line 163
    long-to-int p2, v0

    .line 164
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$800(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;I)V

    .line 165
    .line 166
    .line 167
    goto/16 :goto_4

    .line 168
    .line 169
    :pswitch_5
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 170
    .line 171
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getCover()[B

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$600(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;[B)Landroid/graphics/Bitmap;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$502(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 180
    .line 181
    .line 182
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 183
    .line 184
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$500(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Landroid/graphics/Bitmap;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyCoverAvailable(Landroid/graphics/Bitmap;)V

    .line 189
    .line 190
    .line 191
    goto/16 :goto_4

    .line 192
    .line 193
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 194
    .line 195
    const/4 p2, 0x0

    .line 196
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPreparing(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 197
    .line 198
    .line 199
    goto/16 :goto_4

    .line 200
    .line 201
    :pswitch_7
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 202
    .line 203
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getPlayMode()I

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    if-eq p1, v4, :cond_7

    .line 208
    .line 209
    if-eq p1, v3, :cond_6

    .line 210
    .line 211
    if-eq p1, v1, :cond_5

    .line 212
    .line 213
    const/4 v0, 0x4

    .line 214
    if-eq p1, v0, :cond_4

    .line 215
    .line 216
    goto :goto_3

    .line 217
    :cond_4
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_5
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->SINGLE:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 221
    .line 222
    goto :goto_3

    .line 223
    :cond_6
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->LIST_LOOP:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 224
    .line 225
    :cond_7
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 226
    .line 227
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPlayModeChanged(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 228
    .line 229
    .line 230
    goto :goto_4

    .line 231
    :pswitch_8
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getPlayState()I

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-eq p1, v4, :cond_a

    .line 236
    .line 237
    if-eq p1, v3, :cond_9

    .line 238
    .line 239
    if-eq p1, v1, :cond_8

    .line 240
    .line 241
    goto :goto_4

    .line 242
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 243
    .line 244
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioStop()V

    .line 245
    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 249
    .line 250
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioPause()V

    .line 251
    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 255
    .line 256
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioResume()V

    .line 257
    .line 258
    .line 259
    goto :goto_4

    .line 260
    :pswitch_9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 261
    .line 262
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getMetaInfo()Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    invoke-static {v0, p1, v1, p2}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$000(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/source/BriefMetaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 267
    .line 268
    .line 269
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 270
    .line 271
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$100(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Z

    .line 272
    .line 273
    .line 274
    move-result p1

    .line 275
    if-eqz p1, :cond_c

    .line 276
    .line 277
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 278
    .line 279
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyMetaAvailable(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 284
    .line 285
    .line 286
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 287
    .line 288
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$200(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    if-eqz p1, :cond_c

    .line 293
    .line 294
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 295
    .line 296
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$200(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    if-nez p1, :cond_b

    .line 305
    .line 306
    goto :goto_4

    .line 307
    :cond_b
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 308
    .line 309
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$200(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 310
    .line 311
    .line 312
    move-result-object p2

    .line 313
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 314
    .line 315
    .line 316
    move-result-object p2

    .line 317
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$300(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)I

    .line 318
    .line 319
    .line 320
    move-result p2

    .line 321
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyMmqLightChanged(I)V

    .line 322
    .line 323
    .line 324
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 325
    .line 326
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$200(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 327
    .line 328
    .line 329
    move-result-object p2

    .line 330
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleRate()J

    .line 331
    .line 332
    .line 333
    move-result-wide v0

    .line 334
    long-to-int p2, v0

    .line 335
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$400(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;I)V

    .line 336
    .line 337
    .line 338
    :cond_c
    :goto_4
    return-void

    .line 339
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public onReconnect(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;->Reconnecting:Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyConnectionStateChange(Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 12
    .line 13
    sget-object v0, Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;->Connected:Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyConnectionStateChange(Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public onSendFileDatas(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mHLTransferFileHelper:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->onSendFileDatas(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public onSendFileInit(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mHLTransferFileHelper:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->onSendFileInit(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
