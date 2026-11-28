.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateMusicInfoWhenMetaAuailable()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 12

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 17
    .line 18
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 19
    .line 20
    invoke-interface {v1, v2}, Lt5/k$a;->X0(Z)V

    .line 21
    .line 22
    .line 23
    goto/16 :goto_5

    .line 24
    .line 25
    :cond_0
    new-instance v3, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    invoke-direct {v3, v1, v4}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 29
    .line 30
    .line 31
    iget-object v5, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v6, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v7, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 36
    .line 37
    iget-object v7, v7, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 38
    .line 39
    invoke-interface {v7, v5, v6}, Lt5/l$a;->k1(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    sget-object v6, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 47
    .line 48
    invoke-virtual {v5, v6}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_1

    .line 53
    .line 54
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 55
    .line 56
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurrentCover()Landroid/graphics/Bitmap;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-virtual {v3, v5}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateCover(Landroid/graphics/Bitmap;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget-object v5, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 65
    .line 66
    invoke-virtual {v5, v3}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateCover(Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 67
    .line 68
    .line 69
    :goto_0
    instance-of v3, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 70
    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    move-object v3, v1

    .line 74
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 75
    .line 76
    iget-object v5, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 77
    .line 78
    iget-object v5, v5, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-ne v6, v4, :cond_2

    .line 85
    .line 86
    const/4 v6, 0x1

    .line 87
    goto :goto_1

    .line 88
    :cond_2
    const/4 v6, 0x0

    .line 89
    :goto_1
    invoke-interface {v5, v6}, Lt5/l$a;->M(Z)V

    .line 90
    .line 91
    .line 92
    iget-object v5, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 93
    .line 94
    iget-object v5, v5, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 95
    .line 96
    iget-wide v6, v3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleRate:J

    .line 97
    .line 98
    long-to-int v7, v6

    .line 99
    iget v6, v3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleSize:I

    .line 100
    .line 101
    iget-object v8, v3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    .line 102
    .line 103
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 104
    .line 105
    .line 106
    move-result-wide v8

    .line 107
    const-wide/16 v10, 0x8

    .line 108
    .line 109
    mul-long v8, v8, v10

    .line 110
    .line 111
    iget v3, v3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    .line 112
    .line 113
    div-int/lit16 v3, v3, 0x3e8

    .line 114
    .line 115
    int-to-long v10, v3

    .line 116
    div-long/2addr v8, v10

    .line 117
    invoke-interface {v5, v7, v6, v8, v9}, Lt5/l$a;->L1(IIJ)V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_3
    instance-of v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 122
    .line 123
    if-eqz v3, :cond_4

    .line 124
    .line 125
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 126
    .line 127
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    :cond_4
    :goto_2
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    const-wide/16 v5, 0x0

    .line 136
    .line 137
    if-nez v3, :cond_7

    .line 138
    .line 139
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    if-nez v3, :cond_5

    .line 148
    .line 149
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->bitRate()J

    .line 154
    .line 155
    .line 156
    move-result-wide v7

    .line 157
    const-wide/16 v9, 0x3e8

    .line 158
    .line 159
    div-long/2addr v7, v9

    .line 160
    goto :goto_3

    .line 161
    :cond_5
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-virtual {v3}, Lcom/hiby/music/sdk/SmartAv;->native_getRoonSampleBit()I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    move-wide v7, v5

    .line 170
    :goto_3
    iget-object v9, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 171
    .line 172
    iget-object v9, v9, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 173
    .line 174
    if-ne v3, v4, :cond_6

    .line 175
    .line 176
    const/4 v10, 0x1

    .line 177
    goto :goto_4

    .line 178
    :cond_6
    const/4 v10, 0x0

    .line 179
    :goto_4
    invoke-interface {v9, v10}, Lt5/l$a;->M(Z)V

    .line 180
    .line 181
    .line 182
    iget-object v9, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 183
    .line 184
    iget-object v9, v9, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 185
    .line 186
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleRate()J

    .line 187
    .line 188
    .line 189
    move-result-wide v10

    .line 190
    long-to-int v11, v10

    .line 191
    invoke-interface {v9, v11, v3, v7, v8}, Lt5/l$a;->L1(IIJ)V

    .line 192
    .line 193
    .line 194
    :cond_7
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 195
    .line 196
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleRate()J

    .line 197
    .line 198
    .line 199
    move-result-wide v7

    .line 200
    invoke-static {v3, v7, v8}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1102(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;J)J

    .line 201
    .line 202
    .line 203
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 204
    .line 205
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    invoke-static {v3, v7}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1202(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)I

    .line 210
    .line 211
    .line 212
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 213
    .line 214
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->bitRate()J

    .line 215
    .line 216
    .line 217
    move-result-wide v7

    .line 218
    invoke-static {v3, v7, v8}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1302(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;J)J

    .line 219
    .line 220
    .line 221
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 222
    .line 223
    sget-object v7, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 224
    .line 225
    invoke-virtual {v1, v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    check-cast v1, Ljava/lang/Integer;

    .line 230
    .line 231
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    invoke-static {v3, v1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1402(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)I

    .line 236
    .line 237
    .line 238
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 239
    .line 240
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 241
    .line 242
    invoke-static {v5, v6}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    invoke-interface {v1, v3}, Lt5/l$a;->R(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 250
    .line 251
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 252
    .line 253
    .line 254
    move-result v3

    .line 255
    invoke-static {v1, v3}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1502(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)I

    .line 256
    .line 257
    .line 258
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 259
    .line 260
    new-instance v3, Ljava/math/BigInteger;

    .line 261
    .line 262
    new-instance v5, Ljava/lang/StringBuilder;

    .line 263
    .line 264
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 265
    .line 266
    .line 267
    iget-object v6, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 268
    .line 269
    invoke-static {v6}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1500(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)I

    .line 270
    .line 271
    .line 272
    move-result v6

    .line 273
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    const-string v6, ""

    .line 277
    .line 278
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    invoke-direct {v3, v5}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    invoke-static {v1, v3}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1602(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 289
    .line 290
    .line 291
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 292
    .line 293
    iget-object v3, v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 294
    .line 295
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1500(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)I

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    int-to-long v5, v1

    .line 300
    invoke-static {v5, v6}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    invoke-interface {v3, v1}, Lt5/l$a;->O(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 308
    .line 309
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 310
    .line 311
    .line 312
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 313
    .line 314
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 315
    .line 316
    invoke-interface {v1, v4}, Lt5/k$a;->e0(Z)V

    .line 317
    .line 318
    .line 319
    :goto_5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 320
    .line 321
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 322
    .line 323
    invoke-interface {v1}, Lt5/k$a;->b1()V

    .line 324
    .line 325
    .line 326
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 327
    .line 328
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 329
    .line 330
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-interface {v1, v0, v2}, Lt5/l$a;->W(Lcom/auraudio/music/smartplayer/meta/PlayMode;Z)V

    .line 335
    .line 336
    .line 337
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getOnDataChangedListener()Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    if-eqz v0, :cond_8

    .line 346
    .line 347
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getAudioUnitItems()Ljava/util/List;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    invoke-interface {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;->onUpdated(Ljava/util/List;)V

    .line 356
    .line 357
    .line 358
    :cond_8
    return-void
.end method
