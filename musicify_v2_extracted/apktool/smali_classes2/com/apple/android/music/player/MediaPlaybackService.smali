.class public final Lcom/apple/android/music/player/MediaPlaybackService;
.super LJ4/A1;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/MediaPlaybackService$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/android/music/player/MediaPlaybackService;",
        "LJ4/A1;",
        "Landroid/os/Handler$Callback;",
        "<init>",
        "()V",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic U:I


# instance fields
.field public final H:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public L:Lcom/apple/android/music/player/e0;

.field public M:Lcom/apple/android/music/player/Q;

.field public Q:Lcom/apple/android/music/player/m0;

.field public final T:LUj/d;

.field public final l:Landroid/os/HandlerThread;

.field public x:Landroid/os/Handler;

.field public volatile y:LJ4/A1$b;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, LJ4/A1;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/HandlerThread;

    .line 5
    .line 6
    const-string v1, "MediaPlaybackService:Handler"

    .line 7
    .line 8
    const/16 v2, 0xa

    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->l:Landroid/os/HandlerThread;

    .line 14
    .line 15
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->H:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    .line 23
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 28
    .line 29
    sget-object v1, LXj/b;->b:LXj/b;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    sget-object v1, LXj/j;->b:LXj/j;

    .line 35
    .line 36
    const-string v2, "MediaPlaybackService"

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-virtual {v1, v3, v2}, LXj/j;->v0(ILjava/lang/String;)LNj/C;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 48
    .line 49
    new-instance v2, Lcom/apple/android/music/player/MediaPlaybackService$b;

    .line 50
    .line 51
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v0, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->T:LUj/d;

    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final f(LJ4/q2$e;)LJ4/A1$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "msg"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v2, v1, Landroid/os/Message;->what:I

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    if-eq v2, v3, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eq v2, v0, :cond_0

    .line 18
    .line 19
    return v4

    .line 20
    :cond_0
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 21
    .line 22
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.playback.controller.MediaPlayerController"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 28
    .line 29
    invoke-interface {v0, v4, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->restoreState(ZZ)V

    .line 30
    .line 31
    .line 32
    return v3

    .line 33
    :cond_1
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 34
    .line 35
    instance-of v2, v1, Landroid/content/Intent;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    check-cast v1, Landroid/content/Intent;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    move-object v1, v4

    .line 44
    :goto_0
    if-eqz v1, :cond_3

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    :cond_3
    if-nez v1, :cond_4

    .line 50
    .line 51
    goto/16 :goto_3

    .line 52
    .line 53
    :cond_4
    invoke-virtual {v1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    if-eqz v2, :cond_19

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    const/4 v6, 0x3

    .line 64
    const/16 v7, 0x7530

    .line 65
    .line 66
    const-string v8, "mediaSessionManager"

    .line 67
    .line 68
    sparse-switch v5, :sswitch_data_0

    .line 69
    .line 70
    .line 71
    goto/16 :goto_3

    .line 72
    .line 73
    :sswitch_0
    const-string v1, "KILL_SERVICE"

    .line 74
    .line 75
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_5

    .line 80
    .line 81
    goto/16 :goto_3

    .line 82
    .line 83
    :cond_5
    iget-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 84
    .line 85
    if-eqz v1, :cond_6

    .line 86
    .line 87
    invoke-virtual {v1}, LJ4/q2;->c()Lz3/F;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v1, :cond_6

    .line 92
    .line 93
    invoke-interface {v1}, Lz3/F;->stop()V

    .line 94
    .line 95
    .line 96
    :cond_6
    new-instance v1, Landroid/os/Handler;

    .line 97
    .line 98
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 103
    .line 104
    .line 105
    new-instance v2, LJ4/k1;

    .line 106
    .line 107
    const/4 v4, 0x1

    .line 108
    invoke-direct {v2, v0, v4}, LJ4/k1;-><init>(Ljava/lang/Object;I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 112
    .line 113
    .line 114
    return v3

    .line 115
    :sswitch_1
    const-string v1, "com.apple.android.music.playback.service.ACTION_FAST_FORWARD_30"

    .line 116
    .line 117
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-nez v1, :cond_7

    .line 122
    .line 123
    goto/16 :goto_3

    .line 124
    .line 125
    :cond_7
    iget-object v0, v0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 126
    .line 127
    if-eqz v0, :cond_19

    .line 128
    .line 129
    invoke-virtual {v0}, LJ4/q2;->c()Lz3/F;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-eqz v0, :cond_19

    .line 134
    .line 135
    invoke-interface {v0}, Lz3/F;->getCurrentPosition()J

    .line 136
    .line 137
    .line 138
    move-result-wide v1

    .line 139
    int-to-long v4, v7

    .line 140
    add-long/2addr v1, v4

    .line 141
    invoke-interface {v0, v1, v2}, Lz3/F;->seekTo(J)V

    .line 142
    .line 143
    .line 144
    return v3

    .line 145
    :sswitch_2
    const-string v1, "com.apple.android.music.playback.service.ACTION_STOP"

    .line 146
    .line 147
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-nez v1, :cond_8

    .line 152
    .line 153
    goto/16 :goto_3

    .line 154
    .line 155
    :cond_8
    iget-object v0, v0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 156
    .line 157
    if-eqz v0, :cond_19

    .line 158
    .line 159
    invoke-virtual {v0}, LJ4/q2;->c()Lz3/F;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    if-eqz v0, :cond_19

    .line 164
    .line 165
    invoke-interface {v0}, Lz3/F;->stop()V

    .line 166
    .line 167
    .line 168
    return v3

    .line 169
    :sswitch_3
    const-string v1, "com.apple.android.music.playback.service.ACTION_REWIND_30"

    .line 170
    .line 171
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-nez v1, :cond_9

    .line 176
    .line 177
    goto/16 :goto_3

    .line 178
    .line 179
    :cond_9
    iget-object v0, v0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 180
    .line 181
    if-eqz v0, :cond_19

    .line 182
    .line 183
    invoke-virtual {v0}, LJ4/q2;->c()Lz3/F;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    if-eqz v0, :cond_19

    .line 188
    .line 189
    invoke-interface {v0}, Lz3/F;->getCurrentPosition()J

    .line 190
    .line 191
    .line 192
    move-result-wide v1

    .line 193
    int-to-long v4, v7

    .line 194
    sub-long/2addr v1, v4

    .line 195
    const-wide/16 v4, 0x0

    .line 196
    .line 197
    cmp-long v6, v4, v1

    .line 198
    .line 199
    if-gez v6, :cond_a

    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_a
    move-wide v1, v4

    .line 203
    :goto_1
    invoke-interface {v0, v1, v2}, Lz3/F;->seekTo(J)V

    .line 204
    .line 205
    .line 206
    return v3

    .line 207
    :sswitch_4
    const-string v1, "com.apple.android.music.playback.service.ACTION_RESET_CONTROLLER"

    .line 208
    .line 209
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    if-nez v1, :cond_b

    .line 214
    .line 215
    goto/16 :goto_3

    .line 216
    .line 217
    :cond_b
    iget-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 218
    .line 219
    if-eqz v1, :cond_c

    .line 220
    .line 221
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 222
    .line 223
    new-instance v2, Lcom/apple/android/music/player/V;

    .line 224
    .line 225
    invoke-direct {v2, v0, v4}, Lcom/apple/android/music/player/V;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;Lkotlin/coroutines/Continuation;)V

    .line 226
    .line 227
    .line 228
    invoke-static {v1, v4, v4, v2, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 229
    .line 230
    .line 231
    return v3

    .line 232
    :cond_c
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw v4

    .line 236
    :sswitch_5
    const-string v5, "com.apple.android.music.playback.service.ACTION_CONNECT_TO_MEDIA_REMOTE"

    .line 237
    .line 238
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    if-nez v2, :cond_d

    .line 243
    .line 244
    goto/16 :goto_3

    .line 245
    .line 246
    :cond_d
    const-string v2, "com.apple.android.music.playback.service.ACTION_CONNECT_TO_MEDIA_REMOTE_EXTRA_INFO_BUNDLE"

    .line 247
    .line 248
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    if-nez v1, :cond_e

    .line 253
    .line 254
    sget-object v1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 255
    .line 256
    :cond_e
    const-string v2, "PUBLIC_KEY_DATA"

    .line 257
    .line 258
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v11

    .line 262
    const-string v2, "HANDLE"

    .line 263
    .line 264
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v10

    .line 268
    if-eqz v10, :cond_19

    .line 269
    .line 270
    if-eqz v11, :cond_19

    .line 271
    .line 272
    const-string v2, "SOCIAL_PROFILE_ID"

    .line 273
    .line 274
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v12

    .line 278
    const-string v2, "SOCIAL_PROFILE_NAME"

    .line 279
    .line 280
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v13

    .line 284
    const-string v2, "ROUTE_TYPE"

    .line 285
    .line 286
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v14

    .line 290
    const-string v2, "ENTRY_URL"

    .line 291
    .line 292
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v16

    .line 296
    const-string v2, "HOST_DISPLAY_NAME"

    .line 297
    .line 298
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    iget-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 302
    .line 303
    if-eqz v1, :cond_12

    .line 304
    .line 305
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->i:LY9/f;

    .line 306
    .line 307
    if-eqz v1, :cond_10

    .line 308
    .line 309
    iget-object v2, v0, Lcom/apple/android/music/player/MediaPlaybackService;->M:Lcom/apple/android/music/player/Q;

    .line 310
    .line 311
    if-eqz v2, :cond_f

    .line 312
    .line 313
    invoke-virtual {v1, v2}, LY9/f;->removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 314
    .line 315
    .line 316
    goto :goto_2

    .line 317
    :cond_f
    const-string v0, "mediaPlaybackManager"

    .line 318
    .line 319
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    throw v4

    .line 323
    :cond_10
    :goto_2
    iget-object v15, v0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 324
    .line 325
    if-eqz v15, :cond_11

    .line 326
    .line 327
    iget-object v0, v15, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 328
    .line 329
    new-instance v9, Lcom/apple/android/music/player/o0;

    .line 330
    .line 331
    const/16 v17, 0x0

    .line 332
    .line 333
    invoke-direct/range {v9 .. v17}, Lcom/apple/android/music/player/o0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/player/m0;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 334
    .line 335
    .line 336
    invoke-static {v0, v4, v4, v9, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 337
    .line 338
    .line 339
    return v3

    .line 340
    :cond_11
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    throw v4

    .line 344
    :cond_12
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    throw v4

    .line 348
    :sswitch_6
    const-string v1, "com.apple.android.music.playback.service.ACTION_LOGOUT"

    .line 349
    .line 350
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v1

    .line 354
    if-nez v1, :cond_13

    .line 355
    .line 356
    goto :goto_3

    .line 357
    :cond_13
    iget-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 358
    .line 359
    if-eqz v1, :cond_14

    .line 360
    .line 361
    invoke-virtual {v1}, LJ4/q2;->c()Lz3/F;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    if-eqz v1, :cond_14

    .line 366
    .line 367
    invoke-interface {v1}, Lz3/F;->stop()V

    .line 368
    .line 369
    .line 370
    :cond_14
    iget-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 371
    .line 372
    if-eqz v1, :cond_15

    .line 373
    .line 374
    invoke-virtual {v1}, LJ4/q2;->c()Lz3/F;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    if-eqz v1, :cond_15

    .line 379
    .line 380
    invoke-interface {v1}, Lz3/F;->l()V

    .line 381
    .line 382
    .line 383
    :cond_15
    invoke-static {}, Lcom/apple/android/music/playback/player/MediaPlayerContextFactory;->createPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->clearData()V

    .line 388
    .line 389
    .line 390
    iget-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->x:Landroid/os/Handler;

    .line 391
    .line 392
    if-eqz v1, :cond_18

    .line 393
    .line 394
    invoke-static {v1}, Lcom/apple/android/music/playback/controller/MediaPlayerControllerFactory;->createLocalController(Landroid/os/Handler;)Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 395
    .line 396
    .line 397
    move-result-object v1

    .line 398
    const-string v2, "createLocalController(...)"

    .line 399
    .line 400
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    iget-object v2, v0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 404
    .line 405
    if-eqz v2, :cond_16

    .line 406
    .line 407
    sget-object v5, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 408
    .line 409
    invoke-virtual {v2, v5}, LJ4/q2;->e(Landroid/os/Bundle;)V

    .line 410
    .line 411
    .line 412
    :cond_16
    iget-object v2, v0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 413
    .line 414
    if-eqz v2, :cond_17

    .line 415
    .line 416
    iget-object v2, v2, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 417
    .line 418
    new-instance v5, Lcom/apple/android/music/player/W;

    .line 419
    .line 420
    invoke-direct {v5, v0, v1, v4}, Lcom/apple/android/music/player/W;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

    .line 421
    .line 422
    .line 423
    invoke-static {v2, v4, v4, v5, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 424
    .line 425
    .line 426
    return v3

    .line 427
    :cond_17
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    throw v4

    .line 431
    :cond_18
    const-string v0, "serviceHandler"

    .line 432
    .line 433
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    throw v4

    .line 437
    :cond_19
    :goto_3
    return v3

    .line 438
    nop

    .line 439
    :sswitch_data_0
    .sparse-switch
        -0x788472b0 -> :sswitch_6
        -0x41004c16 -> :sswitch_5
        -0x2b2e3f0e -> :sswitch_4
        -0xe915525 -> :sswitch_3
        0x1931bd48 -> :sswitch_2
        0x4673dcf4 -> :sswitch_1
        0x6dffeeb4 -> :sswitch_0
    .end sparse-switch
.end method

.method public final j(LJ4/q2$e;)LJ4/A1$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onCreate()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super {v0}, LJ4/k3;->onCreate()V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->l:Landroid/os/HandlerThread;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Landroid/os/Handler;

    .line 12
    .line 13
    iget-object v2, v0, Lcom/apple/android/music/player/MediaPlaybackService;->l:Landroid/os/HandlerThread;

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-direct {v1, v2, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->x:Landroid/os/Handler;

    .line 23
    .line 24
    new-instance v1, Lcom/apple/android/music/player/m0;

    .line 25
    .line 26
    iget-object v2, v0, Lcom/apple/android/music/player/MediaPlaybackService;->x:Landroid/os/Handler;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    if-eqz v2, :cond_c

    .line 30
    .line 31
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/player/m0;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;Landroid/os/Handler;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 35
    .line 36
    new-instance v1, Lcom/apple/android/music/player/e0;

    .line 37
    .line 38
    iget-object v2, v0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 39
    .line 40
    if-eqz v2, :cond_b

    .line 41
    .line 42
    invoke-direct {v1, v2}, Lcom/apple/android/music/player/e0;-><init>(Lcom/apple/android/music/player/m0;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->L:Lcom/apple/android/music/player/e0;

    .line 46
    .line 47
    new-instance v1, Lcom/apple/android/music/player/Q;

    .line 48
    .line 49
    iget-object v2, v0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 50
    .line 51
    if-eqz v2, :cond_a

    .line 52
    .line 53
    iget-object v4, v0, Lcom/apple/android/music/player/MediaPlaybackService;->x:Landroid/os/Handler;

    .line 54
    .line 55
    if-eqz v4, :cond_9

    .line 56
    .line 57
    invoke-direct {v1, v2, v4}, Lcom/apple/android/music/player/Q;-><init>(Lcom/apple/android/music/player/m0;Landroid/os/Handler;)V

    .line 58
    .line 59
    .line 60
    iput-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->M:Lcom/apple/android/music/player/Q;

    .line 61
    .line 62
    new-instance v1, LJ4/A1$b$a;

    .line 63
    .line 64
    iget-object v2, v0, Lcom/apple/android/music/player/MediaPlaybackService;->M:Lcom/apple/android/music/player/Q;

    .line 65
    .line 66
    if-eqz v2, :cond_8

    .line 67
    .line 68
    iget-object v4, v0, Lcom/apple/android/music/player/MediaPlaybackService;->L:Lcom/apple/android/music/player/e0;

    .line 69
    .line 70
    if-eqz v4, :cond_7

    .line 71
    .line 72
    invoke-direct {v1, v0, v2, v4}, LJ4/q2$a;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;Lz3/F;LJ4/q2$b;)V

    .line 73
    .line 74
    .line 75
    const-string v2, "com.apple.android.music"

    .line 76
    .line 77
    iput-object v2, v1, LJ4/q2$a;->c:Ljava/lang/String;

    .line 78
    .line 79
    new-instance v2, Landroid/content/Intent;

    .line 80
    .line 81
    const-class v4, Lcom/apple/android/music/common/MainActivity;

    .line 82
    .line 83
    invoke-direct {v2, v0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 84
    .line 85
    .line 86
    const-string v4, "com.apple.android.music.intent.showfullplayer"

    .line 87
    .line 88
    const/4 v5, 0x1

    .line 89
    invoke-virtual {v2, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    const/4 v4, 0x0

    .line 93
    const/high16 v6, 0xc000000

    .line 94
    .line 95
    invoke-static {v0, v4, v2, v6}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const-string v4, "getActivity(...)"

    .line 100
    .line 101
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 105
    .line 106
    const/16 v6, 0x1f

    .line 107
    .line 108
    if-lt v4, v6, :cond_0

    .line 109
    .line 110
    invoke-static {v2}, LJ4/p2;->d(Landroid/app/PendingIntent;)Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    invoke-static {v4}, LF3/m;->n(Z)V

    .line 115
    .line 116
    .line 117
    :cond_0
    iput-object v2, v1, LJ4/q2$a;->e:Landroid/app/PendingIntent;

    .line 118
    .line 119
    iget-boolean v2, v1, LJ4/A1$b$a;->n:Z

    .line 120
    .line 121
    xor-int/2addr v2, v5

    .line 122
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 123
    .line 124
    .line 125
    iput-boolean v5, v1, LJ4/A1$b$a;->n:Z

    .line 126
    .line 127
    sget-object v2, LJ4/q2;->b:Ljava/lang/Object;

    .line 128
    .line 129
    sget-object v2, LJ4/G2;->F:LTf/r;

    .line 130
    .line 131
    invoke-interface {v2}, LTf/r;->get()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    check-cast v2, Ljava/lang/Integer;

    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    iget-object v4, v1, LJ4/q2$a;->h:LC3/g;

    .line 142
    .line 143
    if-nez v4, :cond_1

    .line 144
    .line 145
    new-instance v4, LF3/j$a;

    .line 146
    .line 147
    iget-object v6, v1, LJ4/q2$a;->a:Landroid/content/Context;

    .line 148
    .line 149
    invoke-direct {v4, v6}, LF3/j$a;-><init>(Landroid/content/Context;)V

    .line 150
    .line 151
    .line 152
    iput v2, v4, LF3/j$a;->b:I

    .line 153
    .line 154
    iput-boolean v5, v4, LF3/j$a;->c:Z

    .line 155
    .line 156
    new-instance v2, LF3/j;

    .line 157
    .line 158
    invoke-direct {v2, v4}, LF3/j;-><init>(LF3/j$a;)V

    .line 159
    .line 160
    .line 161
    iput-object v2, v1, LJ4/q2$a;->h:LC3/g;

    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_1
    new-instance v5, LJ4/z4;

    .line 165
    .line 166
    invoke-direct {v5, v4, v2}, LJ4/z4;-><init>(LC3/g;I)V

    .line 167
    .line 168
    .line 169
    iput-object v5, v1, LJ4/q2$a;->h:LC3/g;

    .line 170
    .line 171
    :goto_0
    new-instance v2, LJ4/e;

    .line 172
    .line 173
    iget-object v4, v1, LJ4/q2$a;->h:LC3/g;

    .line 174
    .line 175
    invoke-direct {v2, v4}, LJ4/e;-><init>(LC3/g;)V

    .line 176
    .line 177
    .line 178
    iput-object v2, v1, LJ4/q2$a;->h:LC3/g;

    .line 179
    .line 180
    new-instance v5, LJ4/A1$b;

    .line 181
    .line 182
    iget-object v7, v1, LJ4/q2$a;->c:Ljava/lang/String;

    .line 183
    .line 184
    iget-object v9, v1, LJ4/q2$a;->e:Landroid/app/PendingIntent;

    .line 185
    .line 186
    iget-object v10, v1, LJ4/q2$a;->j:LUf/l0;

    .line 187
    .line 188
    iget-object v11, v1, LJ4/q2$a;->k:LUf/l0;

    .line 189
    .line 190
    iget-object v12, v1, LJ4/q2$a;->l:LUf/l0;

    .line 191
    .line 192
    iget-object v2, v1, LJ4/q2$a;->h:LC3/g;

    .line 193
    .line 194
    iget-object v6, v1, LJ4/q2$a;->a:Landroid/content/Context;

    .line 195
    .line 196
    iget-object v8, v1, LJ4/q2$a;->b:Lz3/F;

    .line 197
    .line 198
    iget-object v13, v1, LJ4/q2$a;->d:LJ4/q2$b;

    .line 199
    .line 200
    iget-object v14, v1, LJ4/q2$a;->f:Landroid/os/Bundle;

    .line 201
    .line 202
    iget-object v15, v1, LJ4/q2$a;->g:Landroid/os/Bundle;

    .line 203
    .line 204
    iget-boolean v4, v1, LJ4/q2$a;->i:Z

    .line 205
    .line 206
    iget-boolean v1, v1, LJ4/q2$a;->m:Z

    .line 207
    .line 208
    move/from16 v18, v1

    .line 209
    .line 210
    move-object/from16 v16, v2

    .line 211
    .line 212
    move/from16 v17, v4

    .line 213
    .line 214
    invoke-direct/range {v5 .. v18}, LJ4/q2;-><init>(Landroid/content/Context;Ljava/lang/String;Lz3/F;Landroid/app/PendingIntent;LUf/l0;LUf/l0;LUf/l0;LJ4/q2$b;Landroid/os/Bundle;Landroid/os/Bundle;LC3/g;ZZ)V

    .line 215
    .line 216
    .line 217
    const-string v1, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"

    .line 218
    .line 219
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 220
    .line 221
    new-instance v4, Lkotlin/Pair;

    .line 222
    .line 223
    invoke-direct {v4, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    const-string v1, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"

    .line 227
    .line 228
    new-instance v6, Lkotlin/Pair;

    .line 229
    .line 230
    invoke-direct {v6, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    filled-new-array {v4, v6}, [Lkotlin/Pair;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-static {v1}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    invoke-virtual {v5, v1}, LJ4/q2;->e(Landroid/os/Bundle;)V

    .line 242
    .line 243
    .line 244
    iput-object v5, v0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 245
    .line 246
    new-instance v1, Lcom/apple/android/music/player/MediaPlaybackService$a;

    .line 247
    .line 248
    invoke-direct {v1, v0}, Lcom/apple/android/music/player/MediaPlaybackService$a;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;)V

    .line 249
    .line 250
    .line 251
    iget-object v2, v0, LJ4/k3;->b:Ljava/lang/Object;

    .line 252
    .line 253
    monitor-enter v2

    .line 254
    :try_start_0
    iput-object v1, v0, LJ4/k3;->h:Lcom/apple/android/music/player/MediaPlaybackService$a;

    .line 255
    .line 256
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 257
    iget-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 258
    .line 259
    if-eqz v1, :cond_6

    .line 260
    .line 261
    iget-object v2, v0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 262
    .line 263
    iput-object v2, v1, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 264
    .line 265
    iget-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->M:Lcom/apple/android/music/player/Q;

    .line 266
    .line 267
    if-eqz v1, :cond_5

    .line 268
    .line 269
    iget-object v2, v1, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 270
    .line 271
    iget-object v4, v2, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 272
    .line 273
    invoke-interface {v4, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 274
    .line 275
    .line 276
    iget-object v2, v2, Lcom/apple/android/music/player/m0;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 277
    .line 278
    invoke-virtual {v2, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    iget-object v1, v0, Lcom/apple/android/music/player/MediaPlaybackService;->x:Landroid/os/Handler;

    .line 282
    .line 283
    if-eqz v1, :cond_4

    .line 284
    .line 285
    iget-object v0, v0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 286
    .line 287
    if-eqz v0, :cond_3

    .line 288
    .line 289
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 290
    .line 291
    const/4 v2, 0x4

    .line 292
    invoke-virtual {v1, v2, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 297
    .line 298
    .line 299
    sget-object v0, LQb/a;->a:LQb/a;

    .line 300
    .line 301
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    .line 303
    .line 304
    invoke-static {}, LQb/a;->h()Z

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_2

    .line 309
    .line 310
    invoke-static {}, LU9/d;->b()V

    .line 311
    .line 312
    .line 313
    :cond_2
    return-void

    .line 314
    :cond_3
    const-string v0, "mediaSessionManager"

    .line 315
    .line 316
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    throw v3

    .line 320
    :cond_4
    const-string v0, "serviceHandler"

    .line 321
    .line 322
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    throw v3

    .line 326
    :cond_5
    const-string v0, "mediaPlaybackManager"

    .line 327
    .line 328
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    throw v3

    .line 332
    :cond_6
    const-string v0, "mediaSessionManager"

    .line 333
    .line 334
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    throw v3

    .line 338
    :catchall_0
    move-exception v0

    .line 339
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 340
    throw v0

    .line 341
    :cond_7
    const-string v0, "mediaSessionCallbacks"

    .line 342
    .line 343
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    throw v3

    .line 347
    :cond_8
    const-string v0, "mediaPlaybackManager"

    .line 348
    .line 349
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    throw v3

    .line 353
    :cond_9
    const-string v0, "serviceHandler"

    .line 354
    .line 355
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    throw v3

    .line 359
    :cond_a
    const-string v0, "mediaSessionManager"

    .line 360
    .line 361
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    throw v3

    .line 365
    :cond_b
    const-string v0, "mediaSessionManager"

    .line 366
    .line 367
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    throw v3

    .line 371
    :cond_c
    const-string v0, "serviceHandler"

    .line 372
    .line 373
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    throw v3
.end method

.method public final onDestroy()V
    .locals 5

    .line 1
    invoke-super {p0}, LJ4/k3;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->H:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto/16 :goto_2

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->T:LUj/d;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {v0, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    :try_start_0
    sget-object v2, LJ4/q2;->b:Ljava/lang/Object;

    .line 27
    .line 28
    monitor-enter v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    :try_start_1
    sget-object v3, LJ4/q2;->c:Ljava/util/HashMap;

    .line 30
    .line 31
    iget-object v4, v0, LJ4/q2;->a:LJ4/G2;

    .line 32
    .line 33
    iget-object v4, v4, LJ4/G2;->i:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    :try_start_2
    iget-object v0, v0, LJ4/q2;->a:LJ4/G2;

    .line 40
    .line 41
    invoke-virtual {v0}, LJ4/G2;->y()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 47
    :try_start_4
    throw v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 48
    :catch_0
    :cond_1
    :goto_0
    iput-object v1, p0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 51
    .line 52
    if-eqz v0, :cond_5

    .line 53
    .line 54
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2, v1}, Lcom/apple/android/music/player/X;->c(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 59
    .line 60
    .line 61
    iget-object v2, v0, Lcom/apple/android/music/player/m0;->j:LMf/f;

    .line 62
    .line 63
    iget-object v2, v2, LMf/f;->b:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v2, Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_2

    .line 76
    .line 77
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Lcom/apple/android/music/player/F0;

    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    iget-object v2, v0, Lcom/apple/android/music/player/m0;->e:Lce/b;

    .line 88
    .line 89
    if-eqz v2, :cond_4

    .line 90
    .line 91
    iget-object v3, v0, Lcom/apple/android/music/player/m0;->f:Lcom/apple/android/music/player/m0$b;

    .line 92
    .line 93
    if-eqz v3, :cond_3

    .line 94
    .line 95
    invoke-virtual {v2, v3}, Lce/b;->f(Lce/m;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    iget-object v3, v0, Lcom/apple/android/music/player/m0;->g:Lcom/apple/android/music/player/m0$a;

    .line 99
    .line 100
    if-eqz v3, :cond_4

    .line 101
    .line 102
    invoke-virtual {v2}, Lce/b;->c()Lce/j;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    const-class v4, Lce/e;

    .line 107
    .line 108
    invoke-virtual {v2, v3, v4}, Lce/j;->e(Lce/k;Ljava/lang/Class;)V

    .line 109
    .line 110
    .line 111
    :cond_4
    iget-object v2, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 112
    .line 113
    iget-object v3, v0, Lcom/apple/android/music/player/m0;->k:Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;

    .line 114
    .line 115
    invoke-interface {v2, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 116
    .line 117
    .line 118
    iget-object v2, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 119
    .line 120
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->stop()V

    .line 121
    .line 122
    .line 123
    iget-object v2, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 124
    .line 125
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->release()V

    .line 126
    .line 127
    .line 128
    iget-object v2, v0, Lcom/apple/android/music/player/m0;->n:LAh/a;

    .line 129
    .line 130
    invoke-virtual {v2}, LAh/a;->d()V

    .line 131
    .line 132
    .line 133
    iget-object v2, v0, Lcom/apple/android/music/player/m0;->x:LUj/d;

    .line 134
    .line 135
    invoke-static {v2, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 136
    .line 137
    .line 138
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 139
    .line 140
    invoke-static {v0, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 141
    .line 142
    .line 143
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->M:Lcom/apple/android/music/player/Q;

    .line 144
    .line 145
    if-eqz v0, :cond_6

    .line 146
    .line 147
    iget-object v2, v0, Lcom/apple/android/music/player/Q;->i:LUj/d;

    .line 148
    .line 149
    invoke-static {v2, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 150
    .line 151
    .line 152
    iget-object v2, v0, Lcom/apple/android/music/player/Q;->h:LUj/d;

    .line 153
    .line 154
    invoke-static {v2, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 155
    .line 156
    .line 157
    iget-object v2, v0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 158
    .line 159
    iget-object v3, v2, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 160
    .line 161
    invoke-interface {v3, v1, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V

    .line 162
    .line 163
    .line 164
    iget-object v3, v2, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 165
    .line 166
    invoke-interface {v3, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 167
    .line 168
    .line 169
    iget-object v2, v2, Lcom/apple/android/music/player/m0;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 170
    .line 171
    invoke-virtual {v2, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->L:Lcom/apple/android/music/player/e0;

    .line 175
    .line 176
    if-eqz v0, :cond_7

    .line 177
    .line 178
    iget-object v0, v0, Lcom/apple/android/music/player/e0;->c:LUj/d;

    .line 179
    .line 180
    invoke-static {v0, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 181
    .line 182
    .line 183
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->l:Landroid/os/HandlerThread;

    .line 184
    .line 185
    invoke-virtual {p0}, Landroid/os/HandlerThread;->quitSafely()Z

    .line 186
    .line 187
    .line 188
    :goto_2
    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, LJ4/k3;->onStartCommand(Landroid/content/Intent;II)I

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->x:Landroid/os/Handler;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    invoke-virtual {p0, p2, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 17
    .line 18
    .line 19
    return p2

    .line 20
    :cond_0
    const-string p0, "serviceHandler"

    .line 21
    .line 22
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    throw p0
.end method

.method public final onTaskRemoved(Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/player/MediaPlaybackService;->Q:Lcom/apple/android/music/player/m0;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    iget-object p1, p1, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 10
    .line 11
    instance-of p1, p1, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 12
    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/player/MediaPlaybackService;->x:Landroid/os/Handler;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    new-instance v0, LK3/L;

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    invoke-direct {v0, p0, v1}, LK3/L;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const-string p0, "serviceHandler"

    .line 30
    .line 31
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0

    .line 35
    :cond_1
    return-void

    .line 36
    :cond_2
    const-string p0, "mediaSessionManager"

    .line 37
    .line 38
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0
.end method
