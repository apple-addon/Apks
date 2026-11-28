.class public final Lcom/apple/android/music/player/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/A1$b$b;


# static fields
.field public static final synthetic d:I


# instance fields
.field public final a:Lcom/apple/android/music/player/m0;

.field public final b:Lai/t;

.field public final c:LUj/d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/m0;)V
    .locals 3

    .line 1
    const-string v0, "sessionManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 10
    .line 11
    new-instance p1, LSa/h;

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    invoke-direct {p1, v0}, LSa/h;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/apple/android/music/player/e0;->b:Lai/t;

    .line 22
    .line 23
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 28
    .line 29
    sget-object v0, LXj/b;->b:LXj/b;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    sget-object v0, LXj/j;->b:LXj/j;

    .line 35
    .line 36
    const-string v1, "MediaSessionCallback"

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-virtual {v0, v2, v1}, LXj/j;->v0(ILjava/lang/String;)LNj/C;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {p1, v0}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 48
    .line 49
    new-instance v1, Lcom/apple/android/music/player/e0$c;

    .line 50
    .line 51
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Lcom/apple/android/music/player/e0;->c:LUj/d;

    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final a(LJ4/q2;LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/o;
    .locals 22

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v0, p4

    .line 6
    .line 7
    const-string v2, "session"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "controller"

    .line 13
    .line 14
    move-object/from16 v3, p2

    .line 15
    .line 16
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v2, "args"

    .line 20
    .line 21
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v2, v1, LJ4/q2;->a:LJ4/G2;

    .line 25
    .line 26
    iget-object v2, v2, LJ4/G2;->i:Ljava/lang/String;

    .line 27
    .line 28
    move-object/from16 v2, p3

    .line 29
    .line 30
    iget-object v4, v2, LJ4/r4;->b:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    const/4 v7, 0x3

    .line 37
    const/4 v8, 0x0

    .line 38
    const-string v9, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ID"

    .line 39
    .line 40
    iget-object v10, v5, Lcom/apple/android/music/player/e0;->c:LUj/d;

    .line 41
    .line 42
    const-string v11, "getItem(...)"

    .line 43
    .line 44
    const/4 v12, 0x2

    .line 45
    const/4 v13, 0x1

    .line 46
    const/4 v14, 0x0

    .line 47
    iget-object v15, v5, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 48
    .line 49
    sparse-switch v6, :sswitch_data_0

    .line 50
    .line 51
    .line 52
    goto/16 :goto_8

    .line 53
    .line 54
    :sswitch_0
    const-string v6, "com.apple.android.music.playback.action.REPEAT"

    .line 55
    .line 56
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-nez v4, :cond_0

    .line 61
    .line 62
    goto/16 :goto_8

    .line 63
    .line 64
    :cond_0
    invoke-virtual {v1}, LJ4/q2;->c()Lz3/F;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v1}, LJ4/q2;->c()Lz3/F;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-interface {v6}, Lz3/F;->getRepeatMode()I

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-eqz v6, :cond_1

    .line 77
    .line 78
    if-eq v6, v13, :cond_2

    .line 79
    .line 80
    move v12, v14

    .line 81
    goto :goto_0

    .line 82
    :cond_1
    move v12, v13

    .line 83
    :cond_2
    :goto_0
    invoke-interface {v4, v12}, Lz3/F;->setRepeatMode(I)V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_8

    .line 87
    .line 88
    :sswitch_1
    const-string v6, "com.apple.android.music.playback.command.COMMAND_LYRICS_DISPLAYED"

    .line 89
    .line 90
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-nez v4, :cond_3

    .line 95
    .line 96
    goto/16 :goto_8

    .line 97
    .line 98
    :cond_3
    const-string v4, "com.apple.android.music.playback.command.COMMAND_ARGUMENT_LYRICS_DISPLAYED"

    .line 99
    .line 100
    invoke-virtual {v0, v4, v14}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    iget-object v6, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 105
    .line 106
    instance-of v7, v6, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 107
    .line 108
    if-eqz v7, :cond_4

    .line 109
    .line 110
    move-object v8, v6

    .line 111
    check-cast v8, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 112
    .line 113
    :cond_4
    if-eqz v8, :cond_2c

    .line 114
    .line 115
    invoke-virtual {v8, v4}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->setLyricsDisplayed(Z)V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_8

    .line 119
    .line 120
    :sswitch_2
    const-string v6, "com.apple.android.music.playback.action.ACTION_CLEAR_QUEUE_SECTION"

    .line 121
    .line 122
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    if-nez v4, :cond_5

    .line 127
    .line 128
    goto/16 :goto_8

    .line 129
    .line 130
    :cond_5
    iget-object v4, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 131
    .line 132
    invoke-interface {v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->clearQueueSection()V

    .line 133
    .line 134
    .line 135
    goto/16 :goto_8

    .line 136
    .line 137
    :sswitch_3
    const-string v6, "com.apple.android.music.playback.action.CREATE_STATION"

    .line 138
    .line 139
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    if-nez v4, :cond_6

    .line 144
    .line 145
    goto/16 :goto_8

    .line 146
    .line 147
    :cond_6
    iget-object v4, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 148
    .line 149
    invoke-interface {v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    if-nez v4, :cond_7

    .line 154
    .line 155
    goto/16 :goto_8

    .line 156
    .line 157
    :cond_7
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    if-nez v4, :cond_8

    .line 169
    .line 170
    goto/16 :goto_8

    .line 171
    .line 172
    :cond_8
    invoke-virtual {v1}, LJ4/q2;->c()Lz3/F;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-interface {v4}, Lz3/F;->i0()Lz3/y;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    const-string v6, "getMediaMetadata(...)"

    .line 181
    .line 182
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-static {v4}, Lcom/apple/android/music/player/P;->b(Lz3/y;)Lcom/apple/android/music/model/PlaybackItem;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    new-instance v6, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 190
    .line 191
    invoke-direct {v6}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v6, v4}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    invoke-virtual {v4, v13}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->continuePlayback(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    const-string v6, "build(...)"

    .line 207
    .line 208
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    iget-object v6, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 212
    .line 213
    const/4 v7, 0x7

    .line 214
    invoke-interface {v6, v4, v7, v13}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V

    .line 215
    .line 216
    .line 217
    goto/16 :goto_8

    .line 218
    .line 219
    :sswitch_4
    const-string v6, "com.apple.android.music.playback.command.SET_TEXT_TRACK"

    .line 220
    .line 221
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v4

    .line 225
    if-nez v4, :cond_9

    .line 226
    .line 227
    goto/16 :goto_8

    .line 228
    .line 229
    :cond_9
    const-class v4, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 230
    .line 231
    invoke-virtual {v4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    invoke-virtual {v0, v4}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 236
    .line 237
    .line 238
    const-string v4, "com.apple.android.music.playback.command.COMMAND_ARGUMENT_SET_TEXT_TRACK"

    .line 239
    .line 240
    invoke-virtual {v0, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    check-cast v4, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 245
    .line 246
    iget-object v6, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 247
    .line 248
    invoke-interface {v6, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setTimedTextTrackSelection(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 249
    .line 250
    .line 251
    goto/16 :goto_8

    .line 252
    .line 253
    :sswitch_5
    const-string v6, "com.apple.android.music.playback.command.COMMAND_SET_RADIO_LIKE_STATE"

    .line 254
    .line 255
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    if-nez v4, :cond_a

    .line 260
    .line 261
    goto/16 :goto_8

    .line 262
    .line 263
    :cond_a
    const-string v4, "com.apple.android.music.playback.command.COMMAND_ARGUMENT_RADIO_LIKE_STATE"

    .line 264
    .line 265
    invoke-virtual {v0, v4, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 266
    .line 267
    .line 268
    move-result v4

    .line 269
    iget-object v6, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 270
    .line 271
    invoke-interface {v6, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setRadioLikeState(I)V

    .line 272
    .line 273
    .line 274
    new-instance v6, Lcom/apple/android/music/player/Z;

    .line 275
    .line 276
    invoke-direct {v6, v4}, Lcom/apple/android/music/player/Z;-><init>(I)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v5, v1, v6}, Lcom/apple/android/music/player/e0;->t(LJ4/q2;Loi/l;)V

    .line 280
    .line 281
    .line 282
    goto/16 :goto_8

    .line 283
    .line 284
    :sswitch_6
    const-string v6, "com.apple.android.music.playback.action.ADD_TO_LIBRARY"

    .line 285
    .line 286
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v4

    .line 290
    if-nez v4, :cond_b

    .line 291
    .line 292
    goto/16 :goto_8

    .line 293
    .line 294
    :cond_b
    iget-object v0, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 295
    .line 296
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    if-nez v0, :cond_c

    .line 301
    .line 302
    goto :goto_1

    .line 303
    :cond_c
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 304
    .line 305
    .line 306
    move-result-object v4

    .line 307
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    if-nez v0, :cond_d

    .line 315
    .line 316
    goto :goto_1

    .line 317
    :cond_d
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 318
    .line 319
    .line 320
    move-result-object v3

    .line 321
    if-nez v3, :cond_e

    .line 322
    .line 323
    goto :goto_1

    .line 324
    :cond_e
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 325
    .line 326
    sget-object v2, LM6/d$b;->ID_TYPE_SUBSCRIPTION_STORE_ID:LM6/d$b;

    .line 327
    .line 328
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v6

    .line 332
    if-eqz v6, :cond_f

    .line 333
    .line 334
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 335
    .line 336
    .line 337
    move-result-wide v11

    .line 338
    new-instance v6, LM6/d;

    .line 339
    .line 340
    invoke-direct {v6, v0, v2, v11, v12}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 341
    .line 342
    .line 343
    new-instance v0, Lcom/apple/android/music/player/a0;

    .line 344
    .line 345
    move-object v2, v6

    .line 346
    const/4 v6, 0x0

    .line 347
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player/a0;-><init>(LJ4/q2;LM6/d;Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/player/e0;Lkotlin/coroutines/Continuation;)V

    .line 348
    .line 349
    .line 350
    invoke-static {v10, v8, v8, v0, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 351
    .line 352
    .line 353
    :cond_f
    :goto_1
    invoke-static {v14}, LF9/i;->e(I)LZf/o;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    return-object v0

    .line 358
    :sswitch_7
    const-string v1, "com.apple.android.music.playback.action.REMOVE_FROM_LIBRARY"

    .line 359
    .line 360
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    if-nez v1, :cond_10

    .line 365
    .line 366
    move-object/from16 v5, p0

    .line 367
    .line 368
    goto/16 :goto_8

    .line 369
    .line 370
    :cond_10
    iget-object v0, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 371
    .line 372
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    if-nez v0, :cond_11

    .line 377
    .line 378
    goto :goto_4

    .line 379
    :cond_11
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 380
    .line 381
    .line 382
    move-result-object v4

    .line 383
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 387
    .line 388
    .line 389
    move-result-wide v0

    .line 390
    const-wide/16 v2, 0x0

    .line 391
    .line 392
    cmp-long v0, v0, v2

    .line 393
    .line 394
    if-nez v0, :cond_12

    .line 395
    .line 396
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    :cond_12
    move-wide v0, v2

    .line 400
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    if-nez v3, :cond_13

    .line 405
    .line 406
    goto :goto_4

    .line 407
    :cond_13
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 408
    .line 409
    .line 410
    move-result-wide v5

    .line 411
    cmp-long v0, v5, v0

    .line 412
    .line 413
    if-eqz v0, :cond_14

    .line 414
    .line 415
    sget-object v0, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 416
    .line 417
    goto :goto_2

    .line 418
    :cond_14
    sget-object v0, LM6/d$b;->ID_TYPE_SUBSCRIPTION_STORE_ID:LM6/d$b;

    .line 419
    .line 420
    :goto_2
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 421
    .line 422
    if-ne v0, v1, :cond_15

    .line 423
    .line 424
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 425
    .line 426
    .line 427
    move-result-wide v1

    .line 428
    goto :goto_3

    .line 429
    :cond_15
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    if-eqz v1, :cond_16

    .line 434
    .line 435
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 436
    .line 437
    .line 438
    move-result-wide v1

    .line 439
    goto :goto_3

    .line 440
    :cond_16
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 441
    .line 442
    .line 443
    move-result-wide v1

    .line 444
    :goto_3
    sget-object v5, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 445
    .line 446
    new-instance v6, LM6/d;

    .line 447
    .line 448
    invoke-direct {v6, v5, v0, v1, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 449
    .line 450
    .line 451
    new-instance v0, Lcom/apple/android/music/player/h0;

    .line 452
    .line 453
    move-object v2, v6

    .line 454
    const/4 v6, 0x0

    .line 455
    move-object/from16 v5, p0

    .line 456
    .line 457
    move-object/from16 v1, p1

    .line 458
    .line 459
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player/h0;-><init>(LJ4/q2;LM6/d;Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/player/e0;Lkotlin/coroutines/Continuation;)V

    .line 460
    .line 461
    .line 462
    invoke-static {v10, v8, v8, v0, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 463
    .line 464
    .line 465
    :goto_4
    invoke-static {v14}, LF9/i;->e(I)LZf/o;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    return-object v0

    .line 470
    :sswitch_8
    const-string v1, "com.apple.android.music.playback.action.ACTION_SET_CROSSFADE_DURATION"

    .line 471
    .line 472
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    if-nez v1, :cond_17

    .line 477
    .line 478
    goto/16 :goto_8

    .line 479
    .line 480
    :cond_17
    iget-object v1, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 481
    .line 482
    const-string v4, "com.apple.android.music.playback.action.ACTION_SET_CROSSFADE_DURATION_ARG_ENABLED"

    .line 483
    .line 484
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 485
    .line 486
    .line 487
    move-result v4

    .line 488
    invoke-interface {v1, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setCrossFadeDuration(I)V

    .line 489
    .line 490
    .line 491
    goto/16 :goto_8

    .line 492
    .line 493
    :sswitch_9
    const-string v1, "com.apple.android.music.playback.command.REMOVE_QUEUE_ITEM"

    .line 494
    .line 495
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 496
    .line 497
    .line 498
    move-result v1

    .line 499
    if-nez v1, :cond_18

    .line 500
    .line 501
    goto/16 :goto_8

    .line 502
    .line 503
    :cond_18
    iget-object v1, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 504
    .line 505
    invoke-virtual {v0, v9}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 506
    .line 507
    .line 508
    move-result-wide v6

    .line 509
    invoke-interface {v1, v6, v7}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->removeQueueItemWithId(J)V

    .line 510
    .line 511
    .line 512
    goto/16 :goto_8

    .line 513
    .line 514
    :sswitch_a
    const-string v1, "com.apple.android.music.playback.command.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE"

    .line 515
    .line 516
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    if-nez v1, :cond_19

    .line 521
    .line 522
    goto/16 :goto_8

    .line 523
    .line 524
    :cond_19
    const-string v1, "com.apple.android.music.playback.command.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE"

    .line 525
    .line 526
    invoke-virtual {v0, v1, v14}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 527
    .line 528
    .line 529
    move-result v1

    .line 530
    iget-object v4, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 531
    .line 532
    instance-of v6, v4, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 533
    .line 534
    if-eqz v6, :cond_1a

    .line 535
    .line 536
    check-cast v4, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 537
    .line 538
    goto :goto_5

    .line 539
    :cond_1a
    move-object v4, v8

    .line 540
    :goto_5
    if-eqz v4, :cond_2c

    .line 541
    .line 542
    if-eqz v1, :cond_1b

    .line 543
    .line 544
    invoke-virtual {v4, v14, v14}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->restoreState(ZZ)V

    .line 545
    .line 546
    .line 547
    goto/16 :goto_8

    .line 548
    .line 549
    :cond_1b
    new-instance v1, Lcom/apple/android/music/player/n0;

    .line 550
    .line 551
    invoke-direct {v1, v15, v14, v8}, Lcom/apple/android/music/player/n0;-><init>(Lcom/apple/android/music/player/m0;ZLkotlin/coroutines/Continuation;)V

    .line 552
    .line 553
    .line 554
    iget-object v4, v15, Lcom/apple/android/music/player/m0;->x:LUj/d;

    .line 555
    .line 556
    invoke-static {v4, v8, v8, v1, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 557
    .line 558
    .line 559
    goto/16 :goto_8

    .line 560
    .line 561
    :sswitch_b
    const-string v1, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION"

    .line 562
    .line 563
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 564
    .line 565
    .line 566
    move-result v1

    .line 567
    if-nez v1, :cond_1c

    .line 568
    .line 569
    goto/16 :goto_8

    .line 570
    .line 571
    :cond_1c
    iget-object v1, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 572
    .line 573
    const-string v4, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE"

    .line 574
    .line 575
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 576
    .line 577
    .line 578
    move-result v4

    .line 579
    invoke-interface {v1, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVocalAttenuationMode(I)V

    .line 580
    .line 581
    .line 582
    goto/16 :goto_8

    .line 583
    .line 584
    :sswitch_c
    const-string v1, "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK"

    .line 585
    .line 586
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 587
    .line 588
    .line 589
    move-result v1

    .line 590
    if-nez v1, :cond_1d

    .line 591
    .line 592
    goto/16 :goto_8

    .line 593
    .line 594
    :cond_1d
    const-string v1, "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED"

    .line 595
    .line 596
    invoke-virtual {v0, v1, v14}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 597
    .line 598
    .line 599
    move-result v1

    .line 600
    if-eqz v1, :cond_1e

    .line 601
    .line 602
    move v1, v12

    .line 603
    goto :goto_6

    .line 604
    :cond_1e
    move v1, v13

    .line 605
    :goto_6
    iget-object v4, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 606
    .line 607
    if-ne v1, v12, :cond_1f

    .line 608
    .line 609
    goto :goto_7

    .line 610
    :cond_1f
    move v13, v14

    .line 611
    :goto_7
    invoke-interface {v4, v13}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setContinuousPlaybackState(Z)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v15}, Lcom/apple/android/music/player/m0;->g()V

    .line 615
    .line 616
    .line 617
    new-instance v4, Lcom/apple/android/music/player/d0;

    .line 618
    .line 619
    invoke-direct {v4, v1, v5, v8}, Lcom/apple/android/music/player/d0;-><init>(ILcom/apple/android/music/player/e0;Lkotlin/coroutines/Continuation;)V

    .line 620
    .line 621
    .line 622
    iget-object v1, v15, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 623
    .line 624
    invoke-static {v1, v8, v8, v4, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 625
    .line 626
    .line 627
    goto/16 :goto_8

    .line 628
    .line 629
    :sswitch_d
    const-string v1, "com.apple.android.music.playback.command.MOVE_QUEUE_ITEM"

    .line 630
    .line 631
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 632
    .line 633
    .line 634
    move-result v1

    .line 635
    if-nez v1, :cond_20

    .line 636
    .line 637
    goto/16 :goto_8

    .line 638
    .line 639
    :cond_20
    invoke-virtual {v0, v9}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 640
    .line 641
    .line 642
    move-result-wide v17

    .line 643
    const-string v1, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ID_TARGET"

    .line 644
    .line 645
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 646
    .line 647
    .line 648
    move-result-wide v19

    .line 649
    const-string v1, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_MOVE_TARGET_TYPE"

    .line 650
    .line 651
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 652
    .line 653
    .line 654
    move-result v21

    .line 655
    iget-object v1, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 656
    .line 657
    move-object/from16 v16, v1

    .line 658
    .line 659
    invoke-interface/range {v16 .. v21}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->moveQueueItemWithId(JJI)V

    .line 660
    .line 661
    .line 662
    goto/16 :goto_8

    .line 663
    .line 664
    :sswitch_e
    const-string v1, "com.apple.android.music.playback.action.FAVORITE"

    .line 665
    .line 666
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 667
    .line 668
    .line 669
    move-result v1

    .line 670
    if-nez v1, :cond_21

    .line 671
    .line 672
    goto/16 :goto_8

    .line 673
    .line 674
    :cond_21
    invoke-virtual/range {p0 .. p1}, Lcom/apple/android/music/player/e0;->s(LJ4/q2;)V

    .line 675
    .line 676
    .line 677
    new-instance v0, LJ4/v4;

    .line 678
    .line 679
    invoke-direct {v0, v14}, LJ4/v4;-><init>(I)V

    .line 680
    .line 681
    .line 682
    invoke-static {v0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 683
    .line 684
    .line 685
    move-result-object v0

    .line 686
    return-object v0

    .line 687
    :sswitch_f
    const-string v1, "com.apple.android.music.playback.command.COMMAND_SET_PAUSE_REASON"

    .line 688
    .line 689
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 690
    .line 691
    .line 692
    move-result v1

    .line 693
    if-nez v1, :cond_22

    .line 694
    .line 695
    goto/16 :goto_8

    .line 696
    .line 697
    :cond_22
    const-string v1, "com.apple.android.music.playback.command.COMMAND_SET_PAUSE_REASON_ARGUMENT1"

    .line 698
    .line 699
    invoke-virtual {v0, v1, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 700
    .line 701
    .line 702
    move-result v1

    .line 703
    iget-object v4, v15, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 704
    .line 705
    invoke-interface {v4, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setPauseReason(I)V

    .line 706
    .line 707
    .line 708
    goto/16 :goto_8

    .line 709
    .line 710
    :sswitch_10
    const-string v1, "com.apple.android.music.playback.action.PLAY_PROVIDER"

    .line 711
    .line 712
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    move-result v1

    .line 716
    if-nez v1, :cond_23

    .line 717
    .line 718
    goto/16 :goto_8

    .line 719
    .line 720
    :cond_23
    const-string v1, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 721
    .line 722
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 723
    .line 724
    .line 725
    move-result-object v1

    .line 726
    move-object/from16 v18, v1

    .line 727
    .line 728
    check-cast v18, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 729
    .line 730
    const-string v1, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 731
    .line 732
    invoke-virtual {v0, v1, v13}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 733
    .line 734
    .line 735
    move-result v20

    .line 736
    const-string v1, "com.apple.android.music.playback.action.ACTION_ARGUMENT_START_PLAYBACK_POSITION"

    .line 737
    .line 738
    const/4 v4, -0x1

    .line 739
    invoke-virtual {v0, v1, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 740
    .line 741
    .line 742
    move-result v19

    .line 743
    const-string v1, "com.apple.android.music.playback.action.ARGUMENT_FORCE_PLAY_LOCALLY"

    .line 744
    .line 745
    invoke-virtual {v0, v1, v14}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 746
    .line 747
    .line 748
    move-result v1

    .line 749
    if-eqz v18, :cond_24

    .line 750
    .line 751
    invoke-interface/range {v18 .. v18}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 752
    .line 753
    .line 754
    :cond_24
    if-eqz v1, :cond_25

    .line 755
    .line 756
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 757
    .line 758
    .line 759
    new-instance v1, Lcom/apple/android/music/player/n0;

    .line 760
    .line 761
    invoke-direct {v1, v15, v13, v8}, Lcom/apple/android/music/player/n0;-><init>(Lcom/apple/android/music/player/m0;ZLkotlin/coroutines/Continuation;)V

    .line 762
    .line 763
    .line 764
    iget-object v4, v15, Lcom/apple/android/music/player/m0;->x:LUj/d;

    .line 765
    .line 766
    invoke-static {v4, v8, v8, v1, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 767
    .line 768
    .line 769
    move-object/from16 v17, v15

    .line 770
    .line 771
    new-instance v15, Lcom/apple/android/music/player/t0;

    .line 772
    .line 773
    const/16 v21, 0x0

    .line 774
    .line 775
    const/16 v16, 0x0

    .line 776
    .line 777
    invoke-direct/range {v15 .. v21}, Lcom/apple/android/music/player/t0;-><init>(ZLcom/apple/android/music/player/m0;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IILkotlin/coroutines/Continuation;)V

    .line 778
    .line 779
    .line 780
    move-object/from16 v1, v17

    .line 781
    .line 782
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 783
    .line 784
    invoke-static {v1, v8, v8, v15, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 785
    .line 786
    .line 787
    goto/16 :goto_8

    .line 788
    .line 789
    :cond_25
    move-object v1, v15

    .line 790
    move-object/from16 v6, v18

    .line 791
    .line 792
    move/from16 v8, v19

    .line 793
    .line 794
    move/from16 v7, v20

    .line 795
    .line 796
    if-eqz v6, :cond_2c

    .line 797
    .line 798
    if-eq v8, v4, :cond_26

    .line 799
    .line 800
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 801
    .line 802
    invoke-interface {v1, v6, v7, v13, v8}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V

    .line 803
    .line 804
    .line 805
    goto/16 :goto_8

    .line 806
    .line 807
    :cond_26
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 808
    .line 809
    invoke-interface {v1, v6, v7, v13}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V

    .line 810
    .line 811
    .line 812
    goto/16 :goto_8

    .line 813
    .line 814
    :sswitch_11
    move-object v1, v15

    .line 815
    const-string v6, "com.apple.android.music.playback.command.ADD_QUEUE_ITEMS"

    .line 816
    .line 817
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 818
    .line 819
    .line 820
    move-result v4

    .line 821
    if-nez v4, :cond_27

    .line 822
    .line 823
    goto :goto_8

    .line 824
    :cond_27
    const-string v4, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 825
    .line 826
    invoke-virtual {v0, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 827
    .line 828
    .line 829
    move-result-object v4

    .line 830
    check-cast v4, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 831
    .line 832
    const-string v6, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 833
    .line 834
    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 835
    .line 836
    .line 837
    move-result v6

    .line 838
    if-eqz v4, :cond_2c

    .line 839
    .line 840
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 841
    .line 842
    invoke-interface {v1, v4, v6}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->addQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 843
    .line 844
    .line 845
    goto :goto_8

    .line 846
    :sswitch_12
    move-object v1, v15

    .line 847
    const-string v6, "com.apple.android.music.playback.action.ACTION_CROSSFADE_STATE"

    .line 848
    .line 849
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 850
    .line 851
    .line 852
    move-result v4

    .line 853
    if-nez v4, :cond_28

    .line 854
    .line 855
    goto :goto_8

    .line 856
    :cond_28
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 857
    .line 858
    const-string v4, "com.apple.android.music.playback.action.ACTION_CROSSFADE_STATE_ARG"

    .line 859
    .line 860
    invoke-virtual {v0, v4, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 861
    .line 862
    .line 863
    move-result v4

    .line 864
    invoke-interface {v1, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setCrossFadeState(I)V

    .line 865
    .line 866
    .line 867
    goto :goto_8

    .line 868
    :sswitch_13
    move-object v1, v15

    .line 869
    const-string v6, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL"

    .line 870
    .line 871
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 872
    .line 873
    .line 874
    move-result v4

    .line 875
    if-nez v4, :cond_29

    .line 876
    .line 877
    goto :goto_8

    .line 878
    :cond_29
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 879
    .line 880
    const-string v4, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL"

    .line 881
    .line 882
    invoke-virtual {v0, v4}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 883
    .line 884
    .line 885
    move-result v4

    .line 886
    invoke-interface {v1, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVocalAttenuationLevel(F)V

    .line 887
    .line 888
    .line 889
    goto :goto_8

    .line 890
    :sswitch_14
    const-string v1, "com.apple.android.music.playback.action.SHUFFLE"

    .line 891
    .line 892
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 893
    .line 894
    .line 895
    move-result v1

    .line 896
    if-nez v1, :cond_2a

    .line 897
    .line 898
    goto :goto_8

    .line 899
    :cond_2a
    invoke-virtual/range {p1 .. p1}, LJ4/q2;->c()Lz3/F;

    .line 900
    .line 901
    .line 902
    move-result-object v1

    .line 903
    invoke-interface {v1}, Lz3/F;->getShuffleModeEnabled()Z

    .line 904
    .line 905
    .line 906
    move-result v1

    .line 907
    if-nez v1, :cond_2b

    .line 908
    .line 909
    invoke-virtual/range {p1 .. p1}, LJ4/q2;->c()Lz3/F;

    .line 910
    .line 911
    .line 912
    move-result-object v1

    .line 913
    invoke-interface {v1, v13}, Lz3/F;->setShuffleModeEnabled(Z)V

    .line 914
    .line 915
    .line 916
    goto :goto_8

    .line 917
    :cond_2b
    invoke-virtual/range {p1 .. p1}, LJ4/q2;->c()Lz3/F;

    .line 918
    .line 919
    .line 920
    move-result-object v1

    .line 921
    invoke-interface {v1, v14}, Lz3/F;->setShuffleModeEnabled(Z)V

    .line 922
    .line 923
    .line 924
    :cond_2c
    :goto_8
    invoke-super/range {p0 .. p4}, LJ4/q2$b;->a(LJ4/q2;LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/o;

    .line 925
    .line 926
    .line 927
    move-result-object v0

    .line 928
    return-object v0

    .line 929
    :sswitch_data_0
    .sparse-switch
        -0x6fe4e935 -> :sswitch_14
        -0x5f19089c -> :sswitch_13
        -0x52b3212d -> :sswitch_12
        -0x502328f9 -> :sswitch_11
        -0x4c17faf2 -> :sswitch_10
        -0x4476a955 -> :sswitch_f
        -0x433a0c16 -> :sswitch_e
        -0x2b5fc63e -> :sswitch_d
        -0x224a1256 -> :sswitch_c
        -0x1638a3c1 -> :sswitch_b
        0x18d3943 -> :sswitch_a
        0x947326f -> :sswitch_9
        0xefc3d8f -> :sswitch_8
        0x23cdf9d3 -> :sswitch_7
        0x2b37ad23 -> :sswitch_6
        0x30dc5b8b -> :sswitch_5
        0x32f55663 -> :sswitch_4
        0x4959d49f -> :sswitch_3
        0x5b785a2a -> :sswitch_2
        0x63507b37 -> :sswitch_1
        0x7ea39769 -> :sswitch_0
    .end sparse-switch
.end method

.method public final b(LJ4/q2;LJ4/q2$e;)LZf/o$a;
    .locals 1

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "controller"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, LJ4/q2;->a:LJ4/G2;

    .line 12
    .line 13
    iget-object v0, v0, LJ4/G2;->i:Ljava/lang/String;

    .line 14
    .line 15
    invoke-super {p0, p1, p2}, LJ4/q2$b;->b(LJ4/q2;LJ4/q2$e;)LZf/o$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final c(LJ4/q2;LJ4/q2$e;LUf/l0;)LZf/q;
    .locals 3

    .line 1
    const-string v0, "mediaSession"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "controller"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "mediaItems"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    iget-object v0, v0, LJ4/G2;->i:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {p3}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lz3/w;

    .line 25
    .line 26
    if-eqz v0, :cond_4

    .line 27
    .line 28
    iget-object v0, v0, Lz3/w;->f:Lz3/w$h;

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object v1, v0, Lz3/w$h;->a:Landroid/net/Uri;

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    new-instance v2, Lcom/apple/android/music/player/b0;

    .line 41
    .line 42
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/player/b0;-><init>(Lcom/apple/android/music/player/e0;Landroid/net/Uri;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v1, v2}, LEa/b;->i(Landroid/net/Uri;LEa/b$a;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object v0, v0, Lz3/w$h;->b:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-static {p3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lz3/w;

    .line 64
    .line 65
    iget-object p1, p1, Lz3/w;->f:Lz3/w$h;

    .line 66
    .line 67
    iget-object p1, p1, Lz3/w$h;->c:Landroid/os/Bundle;

    .line 68
    .line 69
    new-instance p2, Lcom/apple/android/music/player/c0;

    .line 70
    .line 71
    const/4 p3, 0x0

    .line 72
    invoke-direct {p2, v0, p1, p0, p3}, Lcom/apple/android/music/player/c0;-><init>(Ljava/lang/String;Landroid/os/Bundle;Lcom/apple/android/music/player/e0;Lkotlin/coroutines/Continuation;)V

    .line 73
    .line 74
    .line 75
    const/4 p1, 0x3

    .line 76
    iget-object p0, p0, Lcom/apple/android/music/player/e0;->c:LUj/d;

    .line 77
    .line 78
    invoke-static {p0, p3, p3, p2, p1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-static {p0}, Ls7/x;->b(LNj/O;)LTj/b;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :cond_3
    :goto_0
    invoke-super {p0, p1, p2, p3}, LJ4/q2$b;->c(LJ4/q2;LJ4/q2$e;LUf/l0;)LZf/q;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_4
    :goto_1
    invoke-super {p0, p1, p2, p3}, LJ4/q2$b;->c(LJ4/q2;LJ4/q2$e;LUf/l0;)LZf/q;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method

.method public final d(LJ4/q2;LJ4/q2$e;Ljava/lang/String;Lz3/G;)LZf/o;
    .locals 1

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "controller"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "mediaId"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "rating"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p1, LJ4/q2;->a:LJ4/G2;

    .line 22
    .line 23
    iget-object v0, v0, LJ4/G2;->i:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1}, LJ4/q2;->c()Lz3/F;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Lz3/F;->c()Lz3/w;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    iget-object v0, v0, Lz3/w;->a:Ljava/lang/String;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    :goto_0
    invoke-static {v0, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e0;->s(LJ4/q2;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, LJ4/q2$b;->d(LJ4/q2;LJ4/q2$e;Ljava/lang/String;Lz3/G;)LZf/o;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public final e(LJ4/q2;LJ4/q2$e;Lz3/G;)LZf/o;
    .locals 1

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "controller"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "rating"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    iget-object v0, v0, LJ4/G2;->i:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e0;->s(LJ4/q2;)V

    .line 21
    .line 22
    .line 23
    invoke-super {p0, p1, p2, p3}, LJ4/q2$b;->e(LJ4/q2;LJ4/q2$e;Lz3/G;)LZf/o;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public final f(LJ4/q2;LJ4/q2$e;)LJ4/q2$c;
    .locals 5

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "controller"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, LJ4/q2;->a:LJ4/G2;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v1, p2, LJ4/q2$e;->a:LK4/B$b;

    .line 17
    .line 18
    iget-object v1, v1, LK4/B$b;->a:LK4/B$c;

    .line 19
    .line 20
    iget-object v1, v1, LK4/B$d;->a:Ljava/lang/String;

    .line 21
    .line 22
    const-string v2, "com.google.android.projection.gearhead"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-virtual {v0, p2}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    iget-object p0, p0, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->d()Lz3/F$a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->c()Ljava/util/ArrayList;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const/4 v3, 0x0

    .line 43
    iget-object v4, p0, Lcom/apple/android/music/player/m0;->v:LJ4/s4;

    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    sget-object p0, LJ4/q2$c;->e:LJ4/s4;

    .line 48
    .line 49
    instance-of p0, p1, LJ4/A1$b;

    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-static {v2}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    new-instance p1, LJ4/q2$c;

    .line 59
    .line 60
    invoke-direct {p1, v4, v0, v3, p0}, LJ4/q2$c;-><init>(LJ4/s4;Lz3/F$a;LUf/E;LUf/E;)V

    .line 61
    .line 62
    .line 63
    return-object p1

    .line 64
    :cond_0
    if-eqz p2, :cond_3

    .line 65
    .line 66
    sget-object p2, LJ4/q2$c;->g:Lz3/F$a;

    .line 67
    .line 68
    instance-of p1, p1, LJ4/A1$b;

    .line 69
    .line 70
    if-eqz p1, :cond_1

    .line 71
    .line 72
    sget-object p1, LJ4/q2$c;->f:LJ4/s4;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    sget-object p1, LJ4/q2$c;->e:LJ4/s4;

    .line 76
    .line 77
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->f()Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-nez p0, :cond_2

    .line 82
    .line 83
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-static {v2}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    move-object v4, p1

    .line 92
    move-object v0, p2

    .line 93
    move-object p0, v3

    .line 94
    :goto_1
    new-instance p1, LJ4/q2$c;

    .line 95
    .line 96
    invoke-direct {p1, v4, v0, v3, p0}, LJ4/q2$c;-><init>(LJ4/s4;Lz3/F$a;LUf/E;LUf/E;)V

    .line 97
    .line 98
    .line 99
    return-object p1

    .line 100
    :cond_3
    sget-object p2, LJ4/q2$c;->e:LJ4/s4;

    .line 101
    .line 102
    instance-of p1, p1, LJ4/A1$b;

    .line 103
    .line 104
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->w:LJ4/s4;

    .line 105
    .line 106
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    new-instance p1, LJ4/q2$c;

    .line 110
    .line 111
    invoke-direct {p1, p0, v0, v3, v3}, LJ4/q2$c;-><init>(LJ4/s4;Lz3/F$a;LUf/E;LUf/E;)V

    .line 112
    .line 113
    .line 114
    return-object p1
.end method

.method public final g(LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/v;
    .locals 1

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "browser"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "parentId"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p2, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    iget-object v0, v0, LJ4/G2;->i:Ljava/lang/String;

    .line 19
    .line 20
    invoke-super {p0, p1, p2, p3, p4}, LJ4/A1$b$b;->g(LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/v;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final h(LJ4/q2;LJ4/q2$e;LUf/l0;IJ)LZf/q;
    .locals 9

    .line 1
    const-string v0, "mediaSession"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "controller"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "mediaItems"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    iget-object v0, v0, LJ4/G2;->i:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {p3}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    move-object v3, v0

    .line 25
    check-cast v3, Lz3/w;

    .line 26
    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    iget-object v0, v3, Lz3/w;->a:Ljava/lang/String;

    .line 30
    .line 31
    const-string v1, "mediaId"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-lez v0, :cond_1

    .line 41
    .line 42
    iget-object p1, v3, Lz3/w;->d:Lz3/y;

    .line 43
    .line 44
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 45
    .line 46
    const/4 p2, 0x1

    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    const-string p3, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 50
    .line 51
    invoke-virtual {p1, p3, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    :cond_0
    move v4, p2

    .line 56
    new-instance v1, Lcom/apple/android/music/player/g0;

    .line 57
    .line 58
    const/4 v8, 0x0

    .line 59
    move-object v2, p0

    .line 60
    move v5, p4

    .line 61
    move-wide v6, p5

    .line 62
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/player/g0;-><init>(Lcom/apple/android/music/player/e0;Lz3/w;IIJLkotlin/coroutines/Continuation;)V

    .line 63
    .line 64
    .line 65
    const/4 p1, 0x3

    .line 66
    iget-object p0, p0, Lcom/apple/android/music/player/e0;->c:LUj/d;

    .line 67
    .line 68
    const/4 p2, 0x0

    .line 69
    invoke-static {p0, p2, p2, v1, p1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {p0}, Ls7/x;->b(LNj/O;)LTj/b;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :cond_1
    invoke-super/range {p0 .. p6}, LJ4/q2$b;->h(LJ4/q2;LJ4/q2$e;LUf/l0;IJ)LZf/q;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
.end method

.method public final i(LJ4/q2;LJ4/q2$e;Landroid/content/Intent;)V
    .locals 0

    .line 1
    const-string p0, "session"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "intent"

    .line 7
    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p1, LJ4/q2;->a:LJ4/G2;

    .line 12
    .line 13
    iget-object p0, p0, LJ4/G2;->i:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final j(LJ4/q2;LJ4/q2$e;)V
    .locals 0

    .line 1
    const-string p0, "session"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "controller"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p1, LJ4/q2;->a:LJ4/G2;

    .line 12
    .line 13
    iget-object p0, p0, LJ4/G2;->i:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public final k(LJ4/q2;LJ4/q2$e;Lz3/F$a;)V
    .locals 0

    .line 1
    const-string p0, "session"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "controllerInfo"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "playerCommands"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p1, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    iget-object p0, p0, LJ4/G2;->i:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method

.method public final l(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;ILJ4/A1$a;)LZf/q;
    .locals 6

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "browser"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "query"

    .line 12
    .line 13
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p1, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    iget-object p2, p2, LJ4/G2;->i:Ljava/lang/String;

    .line 19
    .line 20
    new-instance v0, Lcom/apple/android/music/player/f0;

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    move-object v3, p1

    .line 24
    move-object v1, p3

    .line 25
    move v4, p4

    .line 26
    move-object v2, p5

    .line 27
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/f0;-><init>(Ljava/lang/String;LJ4/A1$a;LJ4/A1$b;ILkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x3

    .line 31
    iget-object p0, p0, Lcom/apple/android/music/player/e0;->c:LUj/d;

    .line 32
    .line 33
    const/4 p2, 0x0

    .line 34
    invoke-static {p0, p2, p2, v0, p1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {p0}, Ls7/x;->b(LNj/O;)LTj/b;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public final m(LJ4/A1$b;LJ4/q2$e;LJ4/A1$a;)LZf/o;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const-string v4, "session"

    .line 10
    .line 11
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "browser"

    .line 15
    .line 16
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, v1, LJ4/q2;->a:LJ4/G2;

    .line 20
    .line 21
    iget-object v4, v1, LJ4/G2;->i:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v4, v2, LJ4/q2$e;->a:LK4/B$b;

    .line 24
    .line 25
    iget-object v5, v4, LK4/B$b;->a:LK4/B$c;

    .line 26
    .line 27
    iget-object v6, v5, LK4/B$d;->a:Ljava/lang/String;

    .line 28
    .line 29
    iget v5, v5, LK4/B$d;->c:I

    .line 30
    .line 31
    new-instance v5, Landroid/os/Bundle;

    .line 32
    .line 33
    iget-object v2, v2, LJ4/q2$e;->e:Landroid/os/Bundle;

    .line 34
    .line 35
    invoke-direct {v5, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    iget-object v2, v0, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 45
    .line 46
    iget-object v5, v2, Lcom/apple/android/music/player/m0;->c:Lcom/apple/android/music/utils/u0;

    .line 47
    .line 48
    iget-object v6, v4, LK4/B$b;->a:LK4/B$c;

    .line 49
    .line 50
    iget-object v6, v6, LK4/B$d;->a:Ljava/lang/String;

    .line 51
    .line 52
    const-string v7, "getPackageName(...)"

    .line 53
    .line 54
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v8, v4, LK4/B$b;->a:LK4/B$c;

    .line 58
    .line 59
    iget v8, v8, LK4/B$d;->c:I

    .line 60
    .line 61
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget-object v9, v5, Lcom/apple/android/music/utils/u0;->d:Ljava/util/LinkedHashMap;

    .line 65
    .line 66
    invoke-virtual {v9, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v10

    .line 70
    check-cast v10, Lkotlin/Pair;

    .line 71
    .line 72
    const/4 v11, 0x0

    .line 73
    if-nez v10, :cond_0

    .line 74
    .line 75
    new-instance v10, Lkotlin/Pair;

    .line 76
    .line 77
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v12

    .line 81
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-direct {v10, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_0
    invoke-virtual {v10}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v12

    .line 90
    check-cast v12, Ljava/lang/Number;

    .line 91
    .line 92
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 93
    .line 94
    .line 95
    move-result v12

    .line 96
    invoke-virtual {v10}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    check-cast v10, Ljava/lang/Boolean;

    .line 101
    .line 102
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    if-ne v12, v8, :cond_1

    .line 107
    .line 108
    goto/16 :goto_4

    .line 109
    .line 110
    :cond_1
    invoke-virtual {v5, v6}, Lcom/apple/android/music/utils/u0;->a(Ljava/lang/String;)Lcom/apple/android/music/utils/u0$a;

    .line 111
    .line 112
    .line 113
    move-result-object v10

    .line 114
    if-eqz v10, :cond_13

    .line 115
    .line 116
    iget v12, v10, Lcom/apple/android/music/utils/u0$a;->c:I

    .line 117
    .line 118
    if-ne v12, v8, :cond_12

    .line 119
    .line 120
    iget-object v12, v5, Lcom/apple/android/music/utils/u0;->b:Ljava/util/LinkedHashMap;

    .line 121
    .line 122
    invoke-virtual {v12, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v12

    .line 126
    check-cast v12, Lcom/apple/android/music/utils/u0$b;

    .line 127
    .line 128
    iget-object v14, v10, Lcom/apple/android/music/utils/u0$a;->d:Ljava/lang/String;

    .line 129
    .line 130
    if-eqz v12, :cond_4

    .line 131
    .line 132
    iget-object v12, v12, Lcom/apple/android/music/utils/u0$b;->c:Ljava/util/Set;

    .line 133
    .line 134
    check-cast v12, Ljava/lang/Iterable;

    .line 135
    .line 136
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    :cond_2
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result v15

    .line 144
    if-eqz v15, :cond_3

    .line 145
    .line 146
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v15

    .line 150
    check-cast v15, Lcom/apple/android/music/utils/u0$c;

    .line 151
    .line 152
    iget-object v13, v15, Lcom/apple/android/music/utils/u0$c;->a:Ljava/lang/String;

    .line 153
    .line 154
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    if-eqz v13, :cond_2

    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_3
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 162
    .line 163
    const-string v1, "Collection contains no element matching the predicate."

    .line 164
    .line 165
    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw v0

    .line 169
    :cond_4
    const/4 v15, 0x0

    .line 170
    :goto_0
    if-eqz v15, :cond_5

    .line 171
    .line 172
    const/4 v12, 0x1

    .line 173
    goto :goto_1

    .line 174
    :cond_5
    move v12, v11

    .line 175
    :goto_1
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 176
    .line 177
    .line 178
    move-result v13

    .line 179
    if-ne v8, v13, :cond_6

    .line 180
    .line 181
    :goto_2
    const/4 v10, 0x1

    .line 182
    goto :goto_3

    .line 183
    :cond_6
    if-eqz v12, :cond_7

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    const/16 v12, 0x3e8

    .line 187
    .line 188
    if-ne v8, v12, :cond_8

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_8
    iget-object v5, v5, Lcom/apple/android/music/utils/u0;->c:Ljava/lang/String;

    .line 192
    .line 193
    invoke-static {v14, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    if-eqz v5, :cond_9

    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_9
    iget-object v5, v10, Lcom/apple/android/music/utils/u0$a;->e:Ljava/util/Set;

    .line 201
    .line 202
    const-string v10, "android.permission.MEDIA_CONTENT_CONTROL"

    .line 203
    .line 204
    invoke-interface {v5, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v10

    .line 208
    if-eqz v10, :cond_a

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_a
    const-string v10, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE"

    .line 212
    .line 213
    invoke-interface {v5, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    if-eqz v5, :cond_b

    .line 218
    .line 219
    goto :goto_2

    .line 220
    :cond_b
    move v10, v11

    .line 221
    :goto_3
    new-instance v5, Lkotlin/Pair;

    .line 222
    .line 223
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    .line 226
    move-result-object v8

    .line 227
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 228
    .line 229
    .line 230
    move-result-object v12

    .line 231
    invoke-direct {v5, v8, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    invoke-interface {v9, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    :goto_4
    if-nez v10, :cond_c

    .line 238
    .line 239
    iget-object v0, v4, LK4/B$b;->a:LK4/B$c;

    .line 240
    .line 241
    iget-object v0, v0, LK4/B$d;->a:Ljava/lang/String;

    .line 242
    .line 243
    const/4 v0, -0x4

    .line 244
    invoke-static {v0}, LJ4/u;->b(I)LJ4/u;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-static {v0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    return-object v0

    .line 253
    :cond_c
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    iget-object v1, v4, LK4/B$b;->a:LK4/B$c;

    .line 257
    .line 258
    iget-object v1, v1, LK4/B$d;->a:Ljava/lang/String;

    .line 259
    .line 260
    const-string v5, "com.google.android.projection.gearhead"

    .line 261
    .line 262
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    if-eqz v1, :cond_e

    .line 267
    .line 268
    iget-object v0, v4, LK4/B$b;->a:LK4/B$c;

    .line 269
    .line 270
    iget-object v0, v0, LK4/B$d;->a:Ljava/lang/String;

    .line 271
    .line 272
    new-instance v0, Lz3/y$a;

    .line 273
    .line 274
    invoke-direct {v0}, Lz3/y$a;-><init>()V

    .line 275
    .line 276
    .line 277
    if-nez v3, :cond_d

    .line 278
    .line 279
    sget-object v1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 280
    .line 281
    new-instance v2, LJ4/A1$a;

    .line 282
    .line 283
    invoke-direct {v2, v1, v11, v11, v11}, LJ4/A1$a;-><init>(Landroid/os/Bundle;ZZZ)V

    .line 284
    .line 285
    .line 286
    goto :goto_5

    .line 287
    :cond_d
    move-object v2, v3

    .line 288
    :goto_5
    iget-object v1, v2, LJ4/A1$a;->a:Landroid/os/Bundle;

    .line 289
    .line 290
    const-string v3, "android.media.browse.SEARCH_SUPPORTED"

    .line 291
    .line 292
    invoke-virtual {v1, v3, v11}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 293
    .line 294
    .line 295
    const-string v3, "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"

    .line 296
    .line 297
    const/4 v4, 0x2

    .line 298
    invoke-virtual {v1, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 299
    .line 300
    .line 301
    const-string v3, "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"

    .line 302
    .line 303
    const/4 v4, 0x1

    .line 304
    invoke-virtual {v1, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 305
    .line 306
    .line 307
    iput-object v1, v0, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 308
    .line 309
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 310
    .line 311
    iput-object v1, v0, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 312
    .line 313
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 314
    .line 315
    iput-object v1, v0, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 316
    .line 317
    new-instance v1, Lz3/w$c$a;

    .line 318
    .line 319
    invoke-direct {v1}, Lz3/w$c$a;-><init>()V

    .line 320
    .line 321
    .line 322
    sget-object v3, LUf/m0;->g:LUf/m0;

    .line 323
    .line 324
    sget-object v3, LUf/E;->b:LUf/E$b;

    .line 325
    .line 326
    sget-object v3, LUf/l0;->e:LUf/l0;

    .line 327
    .line 328
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 329
    .line 330
    sget-object v3, LUf/l0;->e:LUf/l0;

    .line 331
    .line 332
    new-instance v3, Lz3/w$f$a;

    .line 333
    .line 334
    invoke-direct {v3}, Lz3/w$f$a;-><init>()V

    .line 335
    .line 336
    .line 337
    sget-object v10, Lz3/w$h;->d:Lz3/w$h;

    .line 338
    .line 339
    new-instance v9, Lz3/y;

    .line 340
    .line 341
    invoke-direct {v9, v0}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 342
    .line 343
    .line 344
    new-instance v4, Lz3/w;

    .line 345
    .line 346
    new-instance v6, Lz3/w$d;

    .line 347
    .line 348
    invoke-direct {v6, v1}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 349
    .line 350
    .line 351
    new-instance v8, Lz3/w$f;

    .line 352
    .line 353
    invoke-direct {v8, v3}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 354
    .line 355
    .line 356
    const-string v5, "__AUTO_ROOT__"

    .line 357
    .line 358
    const/4 v7, 0x0

    .line 359
    invoke-direct/range {v4 .. v10}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 360
    .line 361
    .line 362
    invoke-static {v4, v2}, LJ4/u;->c(Lz3/w;LJ4/A1$a;)LJ4/u;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    invoke-static {v0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    return-object v0

    .line 371
    :cond_e
    iget-object v1, v4, LK4/B$b;->a:LK4/B$c;

    .line 372
    .line 373
    iget-object v1, v1, LK4/B$d;->a:Ljava/lang/String;

    .line 374
    .line 375
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    iget-object v4, v4, LK4/B$b;->a:LK4/B$c;

    .line 379
    .line 380
    iget v4, v4, LK4/B$d;->c:I

    .line 381
    .line 382
    iget-object v2, v2, Lcom/apple/android/music/player/m0;->c:Lcom/apple/android/music/utils/u0;

    .line 383
    .line 384
    invoke-virtual {v2, v4, v1}, Lcom/apple/android/music/utils/u0;->d(ILjava/lang/String;)Z

    .line 385
    .line 386
    .line 387
    move-result v1

    .line 388
    if-eqz v1, :cond_11

    .line 389
    .line 390
    if-eqz v3, :cond_f

    .line 391
    .line 392
    iget-boolean v1, v3, LJ4/A1$a;->b:Z

    .line 393
    .line 394
    const/4 v4, 0x1

    .line 395
    if-ne v1, v4, :cond_10

    .line 396
    .line 397
    move v11, v4

    .line 398
    goto :goto_6

    .line 399
    :cond_f
    const/4 v4, 0x1

    .line 400
    :cond_10
    :goto_6
    if-eqz v11, :cond_11

    .line 401
    .line 402
    new-instance v0, Landroid/os/Bundle;

    .line 403
    .line 404
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 405
    .line 406
    .line 407
    const-string v1, "android.service.media.extra.RECENT"

    .line 408
    .line 409
    invoke-virtual {v0, v1, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 410
    .line 411
    .line 412
    new-instance v1, Lz3/w$c$a;

    .line 413
    .line 414
    invoke-direct {v1}, Lz3/w$c$a;-><init>()V

    .line 415
    .line 416
    .line 417
    sget-object v2, LUf/m0;->g:LUf/m0;

    .line 418
    .line 419
    sget-object v2, LUf/E;->b:LUf/E$b;

    .line 420
    .line 421
    sget-object v2, LUf/l0;->e:LUf/l0;

    .line 422
    .line 423
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 424
    .line 425
    sget-object v2, LUf/l0;->e:LUf/l0;

    .line 426
    .line 427
    new-instance v2, Lz3/w$f$a;

    .line 428
    .line 429
    invoke-direct {v2}, Lz3/w$f$a;-><init>()V

    .line 430
    .line 431
    .line 432
    sget-object v10, Lz3/w$h;->d:Lz3/w$h;

    .line 433
    .line 434
    new-instance v4, Lz3/y$a;

    .line 435
    .line 436
    invoke-direct {v4}, Lz3/y$a;-><init>()V

    .line 437
    .line 438
    .line 439
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 440
    .line 441
    iput-object v5, v4, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 442
    .line 443
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 444
    .line 445
    iput-object v5, v4, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 446
    .line 447
    iput-object v0, v4, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 448
    .line 449
    new-instance v9, Lz3/y;

    .line 450
    .line 451
    invoke-direct {v9, v4}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 452
    .line 453
    .line 454
    new-instance v4, Lz3/w;

    .line 455
    .line 456
    new-instance v6, Lz3/w$d;

    .line 457
    .line 458
    invoke-direct {v6, v1}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 459
    .line 460
    .line 461
    new-instance v8, Lz3/w$f;

    .line 462
    .line 463
    invoke-direct {v8, v2}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 464
    .line 465
    .line 466
    const-string v5, "__RECENTS_ROOT__"

    .line 467
    .line 468
    const/4 v7, 0x0

    .line 469
    invoke-direct/range {v4 .. v10}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 470
    .line 471
    .line 472
    invoke-static {v4, v3}, LJ4/u;->c(Lz3/w;LJ4/A1$a;)LJ4/u;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    invoke-static {v0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    return-object v0

    .line 481
    :cond_11
    iget-object v0, v0, Lcom/apple/android/music/player/e0;->b:Lai/t;

    .line 482
    .line 483
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    check-cast v0, Lz3/w;

    .line 488
    .line 489
    invoke-static {v0, v3}, LJ4/u;->c(Lz3/w;LJ4/A1$a;)LJ4/u;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    invoke-static {v0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 494
    .line 495
    .line 496
    move-result-object v0

    .line 497
    return-object v0

    .line 498
    :cond_12
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 499
    .line 500
    const-string v1, "Caller\'s package UID doesn\'t match caller\'s actual UID?"

    .line 501
    .line 502
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    throw v0

    .line 506
    :cond_13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 507
    .line 508
    const-string v1, "Caller wasn\'t found in the system?"

    .line 509
    .line 510
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    throw v0
.end method

.method public final n(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;IILJ4/A1$a;)LZf/q;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/A1$b;",
            "LJ4/q2$e;",
            "Ljava/lang/String;",
            "II",
            "LJ4/A1$a;",
            ")",
            "LZf/q<",
            "LJ4/u<",
            "LUf/E<",
            "Lz3/w;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "browser"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "parentId"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 17
    .line 18
    iget-object v1, v0, Lcom/apple/android/music/player/m0;->l:[Lcom/apple/android/music/playback/BrowserMediaProvider;

    .line 19
    .line 20
    array-length v2, v1

    .line 21
    const/4 v3, 0x0

    .line 22
    move v4, v3

    .line 23
    :goto_0
    if-ge v4, v2, :cond_3

    .line 24
    .line 25
    aget-object v5, v1, v4

    .line 26
    .line 27
    invoke-interface {v5, p3}, Lcom/apple/android/music/playback/BrowserMediaProvider;->canProvideMediaForParentId(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-eqz v6, :cond_2

    .line 32
    .line 33
    iget-object v6, p1, LJ4/q2;->a:LJ4/G2;

    .line 34
    .line 35
    iget-object v6, v6, LJ4/G2;->i:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    instance-of v6, v5, Lb7/b;

    .line 41
    .line 42
    if-eqz v6, :cond_0

    .line 43
    .line 44
    const/4 v6, 0x1

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    instance-of v6, v5, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;

    .line 47
    .line 48
    if-eqz v6, :cond_1

    .line 49
    .line 50
    iget-object v6, p2, LJ4/q2$e;->a:LK4/B$b;

    .line 51
    .line 52
    iget-object v7, v6, LK4/B$b;->a:LK4/B$c;

    .line 53
    .line 54
    iget-object v7, v7, LK4/B$d;->a:Ljava/lang/String;

    .line 55
    .line 56
    const-string v8, "getPackageName(...)"

    .line 57
    .line 58
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget-object v6, v6, LK4/B$b;->a:LK4/B$c;

    .line 62
    .line 63
    iget v6, v6, LK4/B$d;->c:I

    .line 64
    .line 65
    iget-object v8, v0, Lcom/apple/android/music/player/m0;->c:Lcom/apple/android/music/utils/u0;

    .line 66
    .line 67
    invoke-virtual {v8, v6, v7}, Lcom/apple/android/music/utils/u0;->d(ILjava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    move v6, v3

    .line 73
    :goto_1
    if-eqz v6, :cond_2

    .line 74
    .line 75
    new-instance p1, Lcom/apple/android/music/player/e0$a;

    .line 76
    .line 77
    const/4 p2, 0x0

    .line 78
    invoke-direct {p1, v5, p3, p6, p2}, Lcom/apple/android/music/player/e0$a;-><init>(Lcom/apple/android/music/playback/BrowserMediaProvider;Ljava/lang/String;LJ4/A1$a;Lkotlin/coroutines/Continuation;)V

    .line 79
    .line 80
    .line 81
    const/4 p3, 0x3

    .line 82
    iget-object p0, p0, Lcom/apple/android/music/player/e0;->c:LUj/d;

    .line 83
    .line 84
    invoke-static {p0, p2, p2, p1, p3}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0}, Ls7/x;->b(LNj/O;)LTj/b;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    invoke-super/range {p0 .. p6}, LJ4/A1$b$b;->n(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;IILJ4/A1$a;)LZf/q;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0
.end method

.method public final o(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/o;
    .locals 1

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "browser"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "mediaId"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    iget-object v0, v0, LJ4/G2;->i:Ljava/lang/String;

    .line 19
    .line 20
    invoke-super {p0, p1, p2, p3}, LJ4/A1$b$b;->o(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/o;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final p(LJ4/q2;LJ4/q2$e;)V
    .locals 0

    .line 1
    const-string p0, "session"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, LJ4/q2;->a:LJ4/G2;

    .line 7
    .line 8
    iget-object p0, p0, LJ4/G2;->i:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method

.method public final q(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/o;
    .locals 1

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "browser"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "parentId"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    iget-object v0, v0, LJ4/G2;->i:Ljava/lang/String;

    .line 19
    .line 20
    invoke-super {p0, p1, p2, p3}, LJ4/A1$b$b;->q(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/o;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final r(LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/q;
    .locals 8

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "browser"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "query"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p2, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    iget-object v0, v0, LJ4/G2;->i:Ljava/lang/String;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget-object v1, p1, LJ4/A1$a;->a:Landroid/os/Bundle;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v1, v0

    .line 27
    :goto_0
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    new-instance v2, Lcom/apple/android/music/player/e0$b;

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    move-object v4, p1

    .line 34
    move-object v5, p2

    .line 35
    move-object v6, p3

    .line 36
    move-object v3, p4

    .line 37
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/player/e0$b;-><init>(Ljava/lang/String;LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x3

    .line 41
    iget-object p0, p0, Lcom/apple/android/music/player/e0;->c:LUj/d;

    .line 42
    .line 43
    invoke-static {p0, v0, v0, v2, p1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0}, Ls7/x;->b(LNj/O;)LTj/b;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method

.method public final s(LJ4/q2;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "getItem(...)"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    if-nez v4, :cond_2

    .line 35
    .line 36
    goto/16 :goto_2

    .line 37
    .line 38
    :cond_2
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 45
    .line 46
    .line 47
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/4 v3, 0x1

    .line 52
    if-eq v2, v3, :cond_3

    .line 53
    .line 54
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    const/4 v5, 0x2

    .line 59
    if-eq v2, v5, :cond_3

    .line 60
    .line 61
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_3
    const-string v2, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 66
    .line 67
    invoke-virtual {v0, v2}, Lcom/apple/android/music/player/m0;->e(Ljava/lang/String;)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v9

    .line 71
    sget-object v5, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->Liked:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 72
    .line 73
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->e()I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    if-nez v9, :cond_4

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    if-ne v7, v6, :cond_5

    .line 85
    .line 86
    sget-object v6, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->None:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 87
    .line 88
    move-object v10, v6

    .line 89
    goto :goto_1

    .line 90
    :cond_5
    :goto_0
    move-object v10, v5

    .line 91
    :goto_1
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    sget-object v6, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 95
    .line 96
    sget-object v7, LM6/d$b;->ID_TYPE_SUBSCRIPTION_STORE_ID:LM6/d$b;

    .line 97
    .line 98
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    if-eqz v8, :cond_9

    .line 103
    .line 104
    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 105
    .line 106
    .line 107
    move-result-wide v11

    .line 108
    move-object v8, v5

    .line 109
    new-instance v5, LM6/d;

    .line 110
    .line 111
    invoke-direct {v5, v6, v7, v11, v12}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v10}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->e()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    iget-object v7, v5, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 119
    .line 120
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    invoke-virtual {v7, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;->setLikeState(I)V

    .line 125
    .line 126
    .line 127
    sget-object v6, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 128
    .line 129
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 130
    .line 131
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumTitle()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumArtistName()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    invoke-static {v1, v0}, Lcom/apple/android/music/player/P;->c(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/controller/MediaPlayerController;)Landroid/os/Bundle;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    const/4 v6, 0x0

    .line 148
    invoke-virtual {v0, v2, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    invoke-virtual {v8}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->e()I

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    if-ne v2, v7, :cond_6

    .line 157
    .line 158
    move v6, v3

    .line 159
    :cond_6
    new-instance v2, Lz3/y$a;

    .line 160
    .line 161
    invoke-direct {v2}, Lz3/y$a;-><init>()V

    .line 162
    .line 163
    .line 164
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    iput-object v7, v2, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 169
    .line 170
    iput-object v0, v2, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 171
    .line 172
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iput-object v0, v2, Lz3/y$a;->H:Ljava/lang/Integer;

    .line 177
    .line 178
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumTitle()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    iput-object v0, v2, Lz3/y$a;->c:Ljava/lang/CharSequence;

    .line 183
    .line 184
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getArtworkUrl()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    if-eqz v0, :cond_7

    .line 189
    .line 190
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    if-nez v0, :cond_8

    .line 195
    .line 196
    :cond_7
    sget-object v0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 197
    .line 198
    :cond_8
    iput-object v0, v2, Lz3/y$a;->n:Landroid/net/Uri;

    .line 199
    .line 200
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumArtistName()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    iput-object v0, v2, Lz3/y$a;->d:Ljava/lang/CharSequence;

    .line 205
    .line 206
    new-instance v0, Lz3/t;

    .line 207
    .line 208
    invoke-direct {v0, v6}, Lz3/t;-><init>(Z)V

    .line 209
    .line 210
    .line 211
    iput-object v0, v2, Lz3/y$a;->i:Lz3/G;

    .line 212
    .line 213
    new-instance v0, Lz3/y;

    .line 214
    .line 215
    invoke-direct {v0, v2}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 216
    .line 217
    .line 218
    invoke-static {v0}, Lcom/apple/android/music/player/P;->b(Lz3/y;)Lcom/apple/android/music/model/PlaybackItem;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    new-instance v3, Lcom/apple/android/music/player/e0$d;

    .line 223
    .line 224
    const/4 v11, 0x0

    .line 225
    move-object v7, p0

    .line 226
    move-object v8, p1

    .line 227
    invoke-direct/range {v3 .. v11}, Lcom/apple/android/music/player/e0$d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;LM6/d;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/player/e0;LJ4/q2;Ljava/lang/Integer;Lcom/apple/android/medialibrary/library/MediaLibrary$f;Lkotlin/coroutines/Continuation;)V

    .line 228
    .line 229
    .line 230
    const/4 p0, 0x3

    .line 231
    iget-object p1, v7, Lcom/apple/android/music/player/e0;->c:LUj/d;

    .line 232
    .line 233
    const/4 v0, 0x0

    .line 234
    invoke-static {p1, v0, v0, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 235
    .line 236
    .line 237
    :cond_9
    :goto_2
    return-void
.end method

.method public final t(LJ4/q2;Loi/l;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/q2;",
            "Loi/l<",
            "-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LJ4/q2;->c()Lz3/F;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lz3/F;->c()Lz3/w;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v1, v0, Lz3/w;->d:Lz3/y;

    .line 12
    .line 13
    iget-object v2, v1, Lz3/y;->J:Landroid/os/Bundle;

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    new-instance v2, Landroid/os/Bundle;

    .line 18
    .line 19
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 20
    .line 21
    .line 22
    :cond_0
    new-instance v3, Landroid/os/Bundle;

    .line 23
    .line 24
    invoke-direct {v3, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p2, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    const-string p2, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 31
    .line 32
    const/16 v2, -0x3e7

    .line 33
    .line 34
    invoke-virtual {v3, p2, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 35
    .line 36
    .line 37
    const-string v4, "com.apple.android.music.playback.metadata.IN_LIBRARY"

    .line 38
    .line 39
    invoke-virtual {v3, v4, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 40
    .line 41
    .line 42
    iget-object v2, v1, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 43
    .line 44
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 48
    .line 49
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/m0;->e(Ljava/lang/String;)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->Liked:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->e()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez p2, :cond_1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    if-ne p2, v2, :cond_2

    .line 67
    .line 68
    const/4 p2, 0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    :goto_0
    const/4 p2, 0x0

    .line 71
    :goto_1
    invoke-virtual {v1}, Lz3/y;->a()Lz3/y$a;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iput-object v3, v1, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 76
    .line 77
    new-instance v2, Lz3/t;

    .line 78
    .line 79
    invoke-direct {v2, p2}, Lz3/t;-><init>(Z)V

    .line 80
    .line 81
    .line 82
    iput-object v2, v1, Lz3/y$a;->i:Lz3/G;

    .line 83
    .line 84
    new-instance p2, Lz3/y;

    .line 85
    .line 86
    invoke-direct {p2, v1}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Lz3/w;->a()Lz3/w$b;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iput-object p2, v0, Lz3/w$b;->k:Lz3/y;

    .line 94
    .line 95
    invoke-virtual {v0}, Lz3/w$b;->a()Lz3/w;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-virtual {p1}, LJ4/q2;->c()Lz3/F;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p1}, LJ4/q2;->c()Lz3/F;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-interface {p1}, Lz3/F;->Z()I

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    invoke-interface {v0, p2, p1}, Lz3/F;->P(Lz3/w;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->g()V

    .line 115
    .line 116
    .line 117
    :cond_3
    return-void
.end method
