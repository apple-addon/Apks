.class public final Lcom/apple/android/music/player/m0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/m0$a;,
        Lcom/apple/android/music/player/m0$b;,
        Lcom/apple/android/music/player/m0$c;
    }
.end annotation


# static fields
.field public static final synthetic A:I


# instance fields
.field public final a:Landroid/os/Handler;

.field public b:LJ4/A1$b;

.field public final c:Lcom/apple/android/music/utils/u0;

.field public final d:Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

.field public e:Lce/b;

.field public f:Lcom/apple/android/music/player/m0$b;

.field public g:Lcom/apple/android/music/player/m0$a;

.field public h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

.field public i:LY9/f;

.field public final j:LMf/f;

.field public final k:Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;

.field public final l:[Lcom/apple/android/music/playback/BrowserMediaProvider;

.field public final m:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/apple/android/music/player/m0$c;",
            ">;"
        }
    .end annotation
.end field

.field public final n:LAh/a;

.field public final o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public final p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public final q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public final r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public final s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public final t:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public final u:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "LJ4/f;",
            ">;>;"
        }
    .end annotation
.end field

.field public final v:LJ4/s4;

.field public final w:LJ4/s4;

.field public final x:LUj/d;

.field public final y:LOj/d;

.field public final z:LUj/d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/MediaPlaybackService;Landroid/os/Handler;)V
    .locals 18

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
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    const-string v6, "serviceHandler"

    .line 11
    .line 12
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->a:Landroid/os/Handler;

    .line 19
    .line 20
    new-instance v6, Lcom/apple/android/music/utils/u0;

    .line 21
    .line 22
    invoke-direct {v6, v1}, Lcom/apple/android/music/utils/u0;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;)V

    .line 23
    .line 24
    .line 25
    iput-object v6, v0, Lcom/apple/android/music/player/m0;->c:Lcom/apple/android/music/utils/u0;

    .line 26
    .line 27
    new-instance v6, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

    .line 28
    .line 29
    invoke-direct {v6}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v6, v0, Lcom/apple/android/music/player/m0;->d:Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

    .line 33
    .line 34
    invoke-static {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerControllerFactory;->createLocalController(Landroid/os/Handler;)Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const-string v6, "createLocalController(...)"

    .line 39
    .line 40
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 44
    .line 45
    new-instance v2, LMf/f;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v6, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v6, v2, LMf/f;->b:Ljava/lang/Object;

    .line 56
    .line 57
    iget-object v7, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 58
    .line 59
    iput-object v7, v2, LMf/f;->a:Ljava/lang/Object;

    .line 60
    .line 61
    if-nez v7, :cond_0

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_0
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    if-eqz v8, :cond_1

    .line 73
    .line 74
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    check-cast v8, Lcom/apple/android/music/player/F0;

    .line 79
    .line 80
    iget-object v9, v2, LMf/f;->a:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v9, Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 83
    .line 84
    invoke-virtual {v8, v9}, Lcom/apple/android/music/player/F0;->a(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    :goto_1
    new-instance v7, Lcom/apple/android/music/player/B0;

    .line 89
    .line 90
    invoke-direct {v7}, Lcom/apple/android/music/player/F0;-><init>()V

    .line 91
    .line 92
    .line 93
    const-wide/16 v8, 0x0

    .line 94
    .line 95
    iput-wide v8, v7, Lcom/apple/android/music/player/B0;->a:J

    .line 96
    .line 97
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    iget-object v6, v2, LMf/f;->a:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v6, Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 103
    .line 104
    if-eqz v6, :cond_2

    .line 105
    .line 106
    invoke-interface {v6, v7}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v6, v7}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 110
    .line 111
    .line 112
    :cond_2
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->j:LMf/f;

    .line 113
    .line 114
    new-instance v2, Lb7/b;

    .line 115
    .line 116
    invoke-direct {v2, v1}, Lb7/b;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;)V

    .line 117
    .line 118
    .line 119
    new-instance v6, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;

    .line 120
    .line 121
    invoke-direct {v6, v1}, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;-><init>(Landroid/content/Context;)V

    .line 122
    .line 123
    .line 124
    iput-object v6, v0, Lcom/apple/android/music/player/m0;->k:Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;

    .line 125
    .line 126
    new-array v7, v3, [Lcom/apple/android/music/playback/BrowserMediaProvider;

    .line 127
    .line 128
    aput-object v6, v7, v5

    .line 129
    .line 130
    aput-object v2, v7, v4

    .line 131
    .line 132
    iput-object v7, v0, Lcom/apple/android/music/player/m0;->l:[Lcom/apple/android/music/playback/BrowserMediaProvider;

    .line 133
    .line 134
    new-instance v2, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 135
    .line 136
    invoke-direct {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 137
    .line 138
    .line 139
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 140
    .line 141
    new-instance v2, LAh/a;

    .line 142
    .line 143
    invoke-direct {v2}, LAh/a;-><init>()V

    .line 144
    .line 145
    .line 146
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->n:LAh/a;

    .line 147
    .line 148
    new-instance v2, LJ4/f$a;

    .line 149
    .line 150
    invoke-direct {v2, v5}, LJ4/f$a;-><init>(I)V

    .line 151
    .line 152
    .line 153
    const v6, 0x7f0806ed

    .line 154
    .line 155
    .line 156
    iput v6, v2, LJ4/f$a;->d:I

    .line 157
    .line 158
    const v6, 0x7f140a0e

    .line 159
    .line 160
    .line 161
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    iput-object v7, v2, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 166
    .line 167
    new-instance v7, LJ4/r4;

    .line 168
    .line 169
    sget-object v8, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 170
    .line 171
    const-string v9, "com.apple.android.music.playback.action.SHUFFLE"

    .line 172
    .line 173
    invoke-direct {v7, v9, v8}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v2, v7}, LJ4/f$a;->d(LJ4/r4;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v2}, LJ4/f$a;->a()LJ4/f;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    new-instance v7, LJ4/f$a;

    .line 184
    .line 185
    invoke-direct {v7, v5}, LJ4/f$a;-><init>(I)V

    .line 186
    .line 187
    .line 188
    const v10, 0x7f0806ee

    .line 189
    .line 190
    .line 191
    iput v10, v7, LJ4/f$a;->d:I

    .line 192
    .line 193
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    iput-object v6, v7, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 198
    .line 199
    new-instance v6, LJ4/r4;

    .line 200
    .line 201
    invoke-direct {v6, v9, v8}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v7, v6}, LJ4/f$a;->d(LJ4/r4;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v7}, LJ4/f$a;->a()LJ4/f;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    filled-new-array {v2, v6}, [LJ4/f;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->o:Ljava/util/List;

    .line 220
    .line 221
    new-instance v6, LJ4/f$a;

    .line 222
    .line 223
    invoke-direct {v6, v5}, LJ4/f$a;-><init>(I)V

    .line 224
    .line 225
    .line 226
    const v7, 0x7f08082d

    .line 227
    .line 228
    .line 229
    iput v7, v6, LJ4/f$a;->d:I

    .line 230
    .line 231
    const v7, 0x7f140558

    .line 232
    .line 233
    .line 234
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v9

    .line 238
    iput-object v9, v6, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 239
    .line 240
    new-instance v9, LJ4/r4;

    .line 241
    .line 242
    const-string v10, "com.apple.android.music.playback.action.FAVORITE"

    .line 243
    .line 244
    invoke-direct {v9, v10, v8}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v6, v9}, LJ4/f$a;->d(LJ4/r4;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v6}, LJ4/f$a;->a()LJ4/f;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    new-instance v9, LJ4/f$a;

    .line 255
    .line 256
    invoke-direct {v9, v5}, LJ4/f$a;-><init>(I)V

    .line 257
    .line 258
    .line 259
    const v11, 0x7f08082e

    .line 260
    .line 261
    .line 262
    iput v11, v9, LJ4/f$a;->d:I

    .line 263
    .line 264
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    iput-object v7, v9, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 269
    .line 270
    new-instance v7, LJ4/r4;

    .line 271
    .line 272
    invoke-direct {v7, v10, v8}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v9, v7}, LJ4/f$a;->d(LJ4/r4;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v9}, LJ4/f$a;->a()LJ4/f;

    .line 279
    .line 280
    .line 281
    move-result-object v7

    .line 282
    filled-new-array {v6, v7}, [LJ4/f;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    invoke-static {v6}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 287
    .line 288
    .line 289
    move-result-object v6

    .line 290
    iput-object v6, v0, Lcom/apple/android/music/player/m0;->p:Ljava/util/List;

    .line 291
    .line 292
    new-instance v7, LJ4/f$a;

    .line 293
    .line 294
    invoke-direct {v7, v5}, LJ4/f$a;-><init>(I)V

    .line 295
    .line 296
    .line 297
    const v9, 0x7f0806e8

    .line 298
    .line 299
    .line 300
    iput v9, v7, LJ4/f$a;->d:I

    .line 301
    .line 302
    const v9, 0x7f140220

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v10

    .line 309
    iput-object v10, v7, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 310
    .line 311
    new-instance v10, Landroid/os/Bundle;

    .line 312
    .line 313
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 314
    .line 315
    .line 316
    const-string v11, "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED"

    .line 317
    .line 318
    invoke-virtual {v10, v11, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 319
    .line 320
    .line 321
    sget-object v12, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 322
    .line 323
    new-instance v12, LJ4/r4;

    .line 324
    .line 325
    const-string v13, "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK"

    .line 326
    .line 327
    invoke-direct {v12, v13, v10}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v7, v12}, LJ4/f$a;->d(LJ4/r4;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v7}, LJ4/f$a;->a()LJ4/f;

    .line 334
    .line 335
    .line 336
    move-result-object v7

    .line 337
    new-instance v10, LJ4/f$a;

    .line 338
    .line 339
    invoke-direct {v10, v5}, LJ4/f$a;-><init>(I)V

    .line 340
    .line 341
    .line 342
    const v12, 0x7f0806e7

    .line 343
    .line 344
    .line 345
    iput v12, v10, LJ4/f$a;->d:I

    .line 346
    .line 347
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v9

    .line 351
    iput-object v9, v10, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 352
    .line 353
    new-instance v9, Landroid/os/Bundle;

    .line 354
    .line 355
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v9, v11, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 359
    .line 360
    .line 361
    new-instance v11, LJ4/r4;

    .line 362
    .line 363
    invoke-direct {v11, v13, v9}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v10, v11}, LJ4/f$a;->d(LJ4/r4;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v10}, LJ4/f$a;->a()LJ4/f;

    .line 370
    .line 371
    .line 372
    move-result-object v9

    .line 373
    filled-new-array {v7, v9}, [LJ4/f;

    .line 374
    .line 375
    .line 376
    move-result-object v7

    .line 377
    invoke-static {v7}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 378
    .line 379
    .line 380
    move-result-object v7

    .line 381
    iput-object v7, v0, Lcom/apple/android/music/player/m0;->q:Ljava/util/List;

    .line 382
    .line 383
    new-instance v9, LJ4/f$a;

    .line 384
    .line 385
    invoke-direct {v9, v5}, LJ4/f$a;-><init>(I)V

    .line 386
    .line 387
    .line 388
    const v10, 0x7f0806e6

    .line 389
    .line 390
    .line 391
    iput v10, v9, LJ4/f$a;->d:I

    .line 392
    .line 393
    const v10, 0x7f140182

    .line 394
    .line 395
    .line 396
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v10

    .line 400
    iput-object v10, v9, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 401
    .line 402
    new-instance v10, LJ4/r4;

    .line 403
    .line 404
    const-string v11, "com.apple.android.music.playback.action.ADD_TO_LIBRARY"

    .line 405
    .line 406
    invoke-direct {v10, v11, v8}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v9, v10}, LJ4/f$a;->d(LJ4/r4;)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v9}, LJ4/f$a;->a()LJ4/f;

    .line 413
    .line 414
    .line 415
    move-result-object v9

    .line 416
    new-instance v10, LJ4/f$a;

    .line 417
    .line 418
    invoke-direct {v10, v5}, LJ4/f$a;-><init>(I)V

    .line 419
    .line 420
    .line 421
    const v11, 0x7f08030b

    .line 422
    .line 423
    .line 424
    iput v11, v10, LJ4/f$a;->d:I

    .line 425
    .line 426
    const v11, 0x7f140433

    .line 427
    .line 428
    .line 429
    invoke-virtual {v1, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v11

    .line 433
    iput-object v11, v10, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 434
    .line 435
    new-instance v11, LJ4/r4;

    .line 436
    .line 437
    const-string v12, "com.apple.android.music.playback.action.REMOVE_FROM_LIBRARY"

    .line 438
    .line 439
    invoke-direct {v11, v12, v8}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v10, v11}, LJ4/f$a;->d(LJ4/r4;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v10}, LJ4/f$a;->a()LJ4/f;

    .line 446
    .line 447
    .line 448
    move-result-object v10

    .line 449
    filled-new-array {v9, v10}, [LJ4/f;

    .line 450
    .line 451
    .line 452
    move-result-object v9

    .line 453
    invoke-static {v9}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 454
    .line 455
    .line 456
    move-result-object v9

    .line 457
    iput-object v9, v0, Lcom/apple/android/music/player/m0;->r:Ljava/util/List;

    .line 458
    .line 459
    new-instance v10, LJ4/f$a;

    .line 460
    .line 461
    invoke-direct {v10, v5}, LJ4/f$a;-><init>(I)V

    .line 462
    .line 463
    .line 464
    const v11, 0x7f0806e9

    .line 465
    .line 466
    .line 467
    iput v11, v10, LJ4/f$a;->d:I

    .line 468
    .line 469
    const v11, 0x7f1403ab

    .line 470
    .line 471
    .line 472
    invoke-virtual {v1, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v11

    .line 476
    iput-object v11, v10, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 477
    .line 478
    new-instance v11, LJ4/r4;

    .line 479
    .line 480
    const-string v12, "com.apple.android.music.playback.action.CREATE_STATION"

    .line 481
    .line 482
    invoke-direct {v11, v12, v8}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v10, v11}, LJ4/f$a;->d(LJ4/r4;)V

    .line 486
    .line 487
    .line 488
    invoke-virtual {v10}, LJ4/f$a;->a()LJ4/f;

    .line 489
    .line 490
    .line 491
    move-result-object v10

    .line 492
    invoke-static {v10}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 493
    .line 494
    .line 495
    move-result-object v10

    .line 496
    iput-object v10, v0, Lcom/apple/android/music/player/m0;->s:Ljava/util/List;

    .line 497
    .line 498
    new-instance v11, LJ4/f$a;

    .line 499
    .line 500
    invoke-direct {v11, v5}, LJ4/f$a;-><init>(I)V

    .line 501
    .line 502
    .line 503
    const v12, 0x7f0806eb

    .line 504
    .line 505
    .line 506
    iput v12, v11, LJ4/f$a;->d:I

    .line 507
    .line 508
    const v12, 0x7f140883

    .line 509
    .line 510
    .line 511
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v14

    .line 515
    iput-object v14, v11, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 516
    .line 517
    new-instance v14, LJ4/r4;

    .line 518
    .line 519
    const-string v15, "com.apple.android.music.playback.action.REPEAT"

    .line 520
    .line 521
    invoke-direct {v14, v15, v8}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v11, v14}, LJ4/f$a;->d(LJ4/r4;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v11}, LJ4/f$a;->a()LJ4/f;

    .line 528
    .line 529
    .line 530
    move-result-object v11

    .line 531
    new-instance v14, LJ4/f$a;

    .line 532
    .line 533
    invoke-direct {v14, v5}, LJ4/f$a;-><init>(I)V

    .line 534
    .line 535
    .line 536
    move/from16 v16, v3

    .line 537
    .line 538
    const v3, 0x7f0806ea

    .line 539
    .line 540
    .line 541
    iput v3, v14, LJ4/f$a;->d:I

    .line 542
    .line 543
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v3

    .line 547
    iput-object v3, v14, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 548
    .line 549
    new-instance v3, LJ4/r4;

    .line 550
    .line 551
    invoke-direct {v3, v15, v8}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v14, v3}, LJ4/f$a;->d(LJ4/r4;)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {v14}, LJ4/f$a;->a()LJ4/f;

    .line 558
    .line 559
    .line 560
    move-result-object v3

    .line 561
    new-instance v14, LJ4/f$a;

    .line 562
    .line 563
    invoke-direct {v14, v5}, LJ4/f$a;-><init>(I)V

    .line 564
    .line 565
    .line 566
    move/from16 v17, v4

    .line 567
    .line 568
    const v4, 0x7f0806ec

    .line 569
    .line 570
    .line 571
    iput v4, v14, LJ4/f$a;->d:I

    .line 572
    .line 573
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v4

    .line 577
    iput-object v4, v14, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 578
    .line 579
    new-instance v4, LJ4/r4;

    .line 580
    .line 581
    invoke-direct {v4, v15, v8}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v14, v4}, LJ4/f$a;->d(LJ4/r4;)V

    .line 585
    .line 586
    .line 587
    invoke-virtual {v14}, LJ4/f$a;->a()LJ4/f;

    .line 588
    .line 589
    .line 590
    move-result-object v4

    .line 591
    filled-new-array {v11, v3, v4}, [LJ4/f;

    .line 592
    .line 593
    .line 594
    move-result-object v3

    .line 595
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 596
    .line 597
    .line 598
    move-result-object v3

    .line 599
    iput-object v3, v0, Lcom/apple/android/music/player/m0;->t:Ljava/util/List;

    .line 600
    .line 601
    const/4 v4, 0x6

    .line 602
    new-array v4, v4, [Ljava/util/List;

    .line 603
    .line 604
    aput-object v6, v4, v5

    .line 605
    .line 606
    aput-object v2, v4, v17

    .line 607
    .line 608
    aput-object v7, v4, v16

    .line 609
    .line 610
    const/4 v2, 0x3

    .line 611
    aput-object v9, v4, v2

    .line 612
    .line 613
    const/4 v2, 0x4

    .line 614
    aput-object v10, v4, v2

    .line 615
    .line 616
    const/4 v2, 0x5

    .line 617
    aput-object v3, v4, v2

    .line 618
    .line 619
    invoke-static {v4}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 620
    .line 621
    .line 622
    move-result-object v2

    .line 623
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->u:Ljava/util/List;

    .line 624
    .line 625
    sget-object v3, LJ4/q2$c;->f:LJ4/s4;

    .line 626
    .line 627
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 628
    .line 629
    .line 630
    new-instance v4, Ljava/util/HashSet;

    .line 631
    .line 632
    iget-object v3, v3, LJ4/s4;->a:LUf/L;

    .line 633
    .line 634
    invoke-direct {v4, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 635
    .line 636
    .line 637
    check-cast v2, Ljava/lang/Iterable;

    .line 638
    .line 639
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 640
    .line 641
    .line 642
    move-result-object v2

    .line 643
    :cond_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 644
    .line 645
    .line 646
    move-result v3

    .line 647
    if-eqz v3, :cond_5

    .line 648
    .line 649
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 650
    .line 651
    .line 652
    move-result-object v3

    .line 653
    check-cast v3, Ljava/util/List;

    .line 654
    .line 655
    check-cast v3, Ljava/lang/Iterable;

    .line 656
    .line 657
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 658
    .line 659
    .line 660
    move-result-object v3

    .line 661
    :cond_4
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 662
    .line 663
    .line 664
    move-result v6

    .line 665
    if-eqz v6, :cond_3

    .line 666
    .line 667
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 668
    .line 669
    .line 670
    move-result-object v6

    .line 671
    check-cast v6, LJ4/f;

    .line 672
    .line 673
    iget-object v6, v6, LJ4/f;->a:LJ4/r4;

    .line 674
    .line 675
    if-eqz v6, :cond_4

    .line 676
    .line 677
    invoke-virtual {v4, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 678
    .line 679
    .line 680
    goto :goto_2

    .line 681
    :cond_5
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 682
    .line 683
    .line 684
    move-result-object v2

    .line 685
    :cond_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 686
    .line 687
    .line 688
    move-result v3

    .line 689
    if-eqz v3, :cond_7

    .line 690
    .line 691
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 692
    .line 693
    .line 694
    move-result-object v3

    .line 695
    check-cast v3, LJ4/r4;

    .line 696
    .line 697
    iget v6, v3, LJ4/r4;->a:I

    .line 698
    .line 699
    const v7, 0xc355

    .line 700
    .line 701
    .line 702
    if-ne v6, v7, :cond_6

    .line 703
    .line 704
    invoke-virtual {v4, v3}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 705
    .line 706
    .line 707
    :cond_7
    new-instance v2, LJ4/s4;

    .line 708
    .line 709
    invoke-direct {v2, v4}, LJ4/s4;-><init>(Ljava/util/HashSet;)V

    .line 710
    .line 711
    .line 712
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->v:LJ4/s4;

    .line 713
    .line 714
    sget-object v2, LJ4/q2$c;->f:LJ4/s4;

    .line 715
    .line 716
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 717
    .line 718
    .line 719
    new-instance v3, Ljava/util/HashSet;

    .line 720
    .line 721
    iget-object v2, v2, LJ4/s4;->a:LUf/L;

    .line 722
    .line 723
    invoke-direct {v3, v2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 724
    .line 725
    .line 726
    new-instance v2, LJ4/r4;

    .line 727
    .line 728
    sget-object v4, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 729
    .line 730
    const-string v6, "com.apple.android.music.playback.action.PLAY_PROVIDER"

    .line 731
    .line 732
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 733
    .line 734
    .line 735
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 736
    .line 737
    .line 738
    new-instance v2, LJ4/r4;

    .line 739
    .line 740
    invoke-direct {v2, v13, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 741
    .line 742
    .line 743
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 744
    .line 745
    .line 746
    new-instance v2, LJ4/r4;

    .line 747
    .line 748
    const-string v6, "com.apple.android.music.playback.command.ADD_QUEUE_ITEMS"

    .line 749
    .line 750
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 751
    .line 752
    .line 753
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 754
    .line 755
    .line 756
    new-instance v2, LJ4/r4;

    .line 757
    .line 758
    const-string v6, "com.apple.android.music.playback.command.REMOVE_QUEUE_ITEM"

    .line 759
    .line 760
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 764
    .line 765
    .line 766
    new-instance v2, LJ4/r4;

    .line 767
    .line 768
    const-string v6, "com.apple.android.music.playback.command.MOVE_QUEUE_ITEM"

    .line 769
    .line 770
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 771
    .line 772
    .line 773
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 774
    .line 775
    .line 776
    new-instance v2, LJ4/r4;

    .line 777
    .line 778
    const-string v6, "com.apple.android.music.playback.action.ACTION_CLEAR_QUEUE_SECTION"

    .line 779
    .line 780
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 781
    .line 782
    .line 783
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 784
    .line 785
    .line 786
    new-instance v2, LJ4/r4;

    .line 787
    .line 788
    const-string v6, "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"

    .line 789
    .line 790
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 791
    .line 792
    .line 793
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 794
    .line 795
    .line 796
    new-instance v2, LJ4/r4;

    .line 797
    .line 798
    const-string v6, "com.apple.android.music.playback.event.EVENT_QUEUE_REPLACE_EXCEPTION"

    .line 799
    .line 800
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 801
    .line 802
    .line 803
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 804
    .line 805
    .line 806
    new-instance v2, LJ4/r4;

    .line 807
    .line 808
    const-string v6, "com.apple.android.music.playback.command.COMMAND_SET_PAUSE_REASON"

    .line 809
    .line 810
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 811
    .line 812
    .line 813
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 814
    .line 815
    .line 816
    new-instance v2, LJ4/r4;

    .line 817
    .line 818
    const-string v6, "com.apple.android.music.playback.command.COMMAND_SET_RADIO_LIKE_STATE"

    .line 819
    .line 820
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 821
    .line 822
    .line 823
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 824
    .line 825
    .line 826
    new-instance v2, LJ4/r4;

    .line 827
    .line 828
    const-string v6, "com.apple.android.music.playback.event.EVENT_WRANGLER_SESSION_CONNECTION_STATUS"

    .line 829
    .line 830
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 831
    .line 832
    .line 833
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 834
    .line 835
    .line 836
    new-instance v2, LJ4/r4;

    .line 837
    .line 838
    const-string v6, "com.apple.android.music.playback.command.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE"

    .line 839
    .line 840
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 841
    .line 842
    .line 843
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 844
    .line 845
    .line 846
    new-instance v2, LJ4/r4;

    .line 847
    .line 848
    const-string v6, "com.apple.android.music.playback.command.COMMAND_LYRICS_DISPLAYED"

    .line 849
    .line 850
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 851
    .line 852
    .line 853
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 854
    .line 855
    .line 856
    new-instance v2, LJ4/r4;

    .line 857
    .line 858
    const-string v6, "com.apple.android.music.playback.command.SET_TEXT_TRACK"

    .line 859
    .line 860
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 861
    .line 862
    .line 863
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 864
    .line 865
    .line 866
    new-instance v2, LJ4/r4;

    .line 867
    .line 868
    const-string v6, "com.apple.android.music.playback.event.EVENT_AUDIO_VARIANT_CHANGED"

    .line 869
    .line 870
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 871
    .line 872
    .line 873
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 874
    .line 875
    .line 876
    new-instance v2, LJ4/r4;

    .line 877
    .line 878
    const-string v6, "com.apple.android.music.playback.action.ACTION_CROSSFADE_STATE"

    .line 879
    .line 880
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 881
    .line 882
    .line 883
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 884
    .line 885
    .line 886
    new-instance v2, LJ4/r4;

    .line 887
    .line 888
    const-string v6, "com.apple.android.music.playback.action.ACTION_SET_CROSSFADE_DURATION"

    .line 889
    .line 890
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 891
    .line 892
    .line 893
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 894
    .line 895
    .line 896
    new-instance v2, LJ4/r4;

    .line 897
    .line 898
    const-string v6, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION"

    .line 899
    .line 900
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 901
    .line 902
    .line 903
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 904
    .line 905
    .line 906
    new-instance v2, LJ4/r4;

    .line 907
    .line 908
    const-string v6, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL"

    .line 909
    .line 910
    invoke-direct {v2, v6, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 911
    .line 912
    .line 913
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 914
    .line 915
    .line 916
    new-instance v2, LJ4/s4;

    .line 917
    .line 918
    invoke-direct {v2, v3}, LJ4/s4;-><init>(Ljava/util/HashSet;)V

    .line 919
    .line 920
    .line 921
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->w:LJ4/s4;

    .line 922
    .line 923
    invoke-static {}, LNj/H;->b()LUj/d;

    .line 924
    .line 925
    .line 926
    move-result-object v2

    .line 927
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->x:LUj/d;

    .line 928
    .line 929
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 930
    .line 931
    new-instance v3, Lcom/apple/android/music/player/p0;

    .line 932
    .line 933
    invoke-direct {v3, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 934
    .line 935
    .line 936
    iget-object v2, v0, Lcom/apple/android/music/player/m0;->a:Landroid/os/Handler;

    .line 937
    .line 938
    sget v4, LOj/f;->a:I

    .line 939
    .line 940
    new-instance v4, LOj/d;

    .line 941
    .line 942
    const/4 v6, 0x0

    .line 943
    invoke-direct {v4, v2, v6, v5}, LOj/d;-><init>(Landroid/os/Handler;Ljava/lang/String;Z)V

    .line 944
    .line 945
    .line 946
    iput-object v4, v0, Lcom/apple/android/music/player/m0;->y:LOj/d;

    .line 947
    .line 948
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 949
    .line 950
    .line 951
    move-result-object v2

    .line 952
    invoke-virtual {v4, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 953
    .line 954
    .line 955
    move-result-object v2

    .line 956
    invoke-interface {v2, v3}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 957
    .line 958
    .line 959
    move-result-object v2

    .line 960
    invoke-static {v2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 961
    .line 962
    .line 963
    move-result-object v2

    .line 964
    iput-object v2, v0, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 965
    .line 966
    iget-object v2, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 967
    .line 968
    iget-object v3, v0, Lcom/apple/android/music/player/m0;->k:Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;

    .line 969
    .line 970
    invoke-interface {v2, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 971
    .line 972
    .line 973
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 974
    .line 975
    .line 976
    move-result-object v2

    .line 977
    iget-object v3, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 978
    .line 979
    invoke-virtual {v2, v3}, Lcom/apple/android/music/player/X;->c(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 980
    .line 981
    .line 982
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 983
    .line 984
    .line 985
    move-result-object v1

    .line 986
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 987
    .line 988
    .line 989
    move-result-object v2

    .line 990
    invoke-static {v1, v2}, Lce/b;->d(Landroid/content/Context;Ljava/util/concurrent/ExecutorService;)LVe/F;

    .line 991
    .line 992
    .line 993
    move-result-object v1

    .line 994
    new-instance v2, LS/o1;

    .line 995
    .line 996
    const/4 v3, 0x7

    .line 997
    invoke-direct {v2, v0, v3}, LS/o1;-><init>(Ljava/lang/Object;I)V

    .line 998
    .line 999
    .line 1000
    new-instance v0, LJ4/n1;

    .line 1001
    .line 1002
    invoke-direct {v0, v2}, LJ4/n1;-><init>(Ljava/lang/Object;)V

    .line 1003
    .line 1004
    .line 1005
    invoke-virtual {v1, v0}, LVe/F;->f(LVe/g;)LVe/F;

    .line 1006
    .line 1007
    .line 1008
    return-void
.end method

.method public static final a(Lcom/apple/android/music/player/m0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/m0;->n:LAh/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LAh/a;->d()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/player/m0;->d:Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

    .line 7
    .line 8
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->fetchCastBag(Z)Lzh/m;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v2, LG5/m;

    .line 17
    .line 18
    invoke-direct {v2, p0}, LG5/m;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, LFh/a;->e:LFh/a$j;

    .line 22
    .line 23
    invoke-virtual {v1, v2, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {v0, p0}, LAh/a;->c(LAh/b;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catch_0
    move-exception p0

    .line 32
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    const-string p0, "com.apple.music.Chromecast"

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-static {p0, v0}, Lja/T;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public static i(Lcom/apple/android/music/player/m0;Z)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/player/t0;

    .line 5
    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, -0x1

    .line 9
    const/4 v5, 0x1

    .line 10
    move-object v2, p0

    .line 11
    move v1, p1

    .line 12
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player/t0;-><init>(ZLcom/apple/android/music/player/m0;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    iget-object p1, v2, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    invoke-static {p1, p0, p0, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->a:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string v0, "Called on wrong thread: "

    .line 27
    .line 28
    const-string v1, ", expected service handler looper"

    .line 29
    .line 30
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0
.end method

.method public final c()Ljava/util/ArrayList;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->f()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x2

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x1

    .line 27
    if-eqz v0, :cond_4

    .line 28
    .line 29
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eq v6, v5, :cond_1

    .line 34
    .line 35
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-ne v6, v3, :cond_4

    .line 40
    .line 41
    :cond_1
    const-string v6, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 42
    .line 43
    invoke-virtual {p0, v6}, Lcom/apple/android/music/player/m0;->e(Ljava/lang/String;)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    sget-object v7, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->Liked:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 48
    .line 49
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->e()I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    iget-object v8, p0, Lcom/apple/android/music/player/m0;->p:Ljava/util/List;

    .line 54
    .line 55
    if-nez v6, :cond_2

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-ne v6, v7, :cond_3

    .line 63
    .line 64
    invoke-interface {v8, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    :goto_1
    invoke-interface {v8, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    :cond_4
    :goto_2
    iget-object v6, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 80
    .line 81
    invoke-interface {v6}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSetShuffleMode()Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_6

    .line 86
    .line 87
    iget-object v6, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 88
    .line 89
    invoke-interface {v6}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getShuffleMode()I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    iget-object v7, p0, Lcom/apple/android/music/player/m0;->o:Ljava/util/List;

    .line 94
    .line 95
    if-ne v6, v5, :cond_5

    .line 96
    .line 97
    invoke-interface {v7, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_5
    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    :cond_6
    :goto_3
    iget-object v6, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 113
    .line 114
    invoke-interface {v6}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSetRepeatMode()Z

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    if-eqz v6, :cond_a

    .line 119
    .line 120
    iget-object v6, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 121
    .line 122
    invoke-interface {v6}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getRepeatMode()I

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    iget-object v7, p0, Lcom/apple/android/music/player/m0;->t:Ljava/util/List;

    .line 127
    .line 128
    if-eqz v6, :cond_9

    .line 129
    .line 130
    if-eq v6, v5, :cond_8

    .line 131
    .line 132
    if-eq v6, v3, :cond_7

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_7
    invoke-interface {v7, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_8
    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_9
    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    :cond_a
    :goto_4
    iget-object v6, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 159
    .line 160
    invoke-interface {v6}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSetContinuousPlaybackMode()Z

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    if-eqz v6, :cond_c

    .line 165
    .line 166
    iget-object v6, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 167
    .line 168
    invoke-interface {v6}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getContinuousPlaybackState()I

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    iget-object v7, p0, Lcom/apple/android/music/player/m0;->q:Ljava/util/List;

    .line 173
    .line 174
    if-ne v6, v3, :cond_b

    .line 175
    .line 176
    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    goto :goto_5

    .line 184
    :cond_b
    invoke-interface {v7, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    :cond_c
    :goto_5
    if-eqz v0, :cond_e

    .line 192
    .line 193
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    if-eqz v5, :cond_e

    .line 198
    .line 199
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    const/4 v6, 0x6

    .line 204
    if-eq v5, v6, :cond_e

    .line 205
    .line 206
    const-string v5, "com.apple.android.music.playback.metadata.IN_LIBRARY"

    .line 207
    .line 208
    invoke-virtual {p0, v5}, Lcom/apple/android/music/player/m0;->e(Ljava/lang/String;)Ljava/lang/Integer;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    if-nez v5, :cond_d

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_d
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    if-ne v5, v3, :cond_e

    .line 220
    .line 221
    iget-object v3, p0, Lcom/apple/android/music/player/m0;->r:Ljava/util/List;

    .line 222
    .line 223
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    :cond_e
    :goto_6
    if-eqz v2, :cond_f

    .line 231
    .line 232
    goto :goto_7

    .line 233
    :cond_f
    if-eqz v0, :cond_10

    .line 234
    .line 235
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    if-eqz v2, :cond_10

    .line 240
    .line 241
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->hasDynamicMetadata()Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-nez v0, :cond_10

    .line 246
    .line 247
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->s:Ljava/util/List;

    .line 248
    .line 249
    invoke-interface {p0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    :cond_10
    :goto_7
    return-object v1
.end method

.method public final d()Lz3/F$a;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 6
    .line 7
    invoke-interface {v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSkipToNextItem()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 12
    .line 13
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSkipToPreviousItem()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x1

    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 22
    .line 23
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSeek()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v2, v3

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    move v2, v4

    .line 33
    :goto_1
    new-instance v5, Lz3/F$a$a;

    .line 34
    .line 35
    invoke-direct {v5}, Lz3/F$a$a;-><init>()V

    .line 36
    .line 37
    .line 38
    sget-object v6, Lz3/F$a$a;->b:[I

    .line 39
    .line 40
    iget-object v7, v5, Lz3/F$a$a;->a:Lz3/q$a;

    .line 41
    .line 42
    invoke-virtual {v7, v6}, Lz3/q$a;->c([I)V

    .line 43
    .line 44
    .line 45
    if-nez v0, :cond_3

    .line 46
    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move v6, v3

    .line 51
    goto :goto_3

    .line 52
    :cond_3
    :goto_2
    move v6, v4

    .line 53
    :goto_3
    const/16 v7, 0x9

    .line 54
    .line 55
    invoke-virtual {v5, v7, v6}, Lz3/F$a$a;->c(IZ)V

    .line 56
    .line 57
    .line 58
    if-nez v0, :cond_5

    .line 59
    .line 60
    if-nez v1, :cond_4

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_4
    move v1, v3

    .line 64
    goto :goto_5

    .line 65
    :cond_5
    :goto_4
    move v1, v4

    .line 66
    :goto_5
    const/16 v6, 0x8

    .line 67
    .line 68
    invoke-virtual {v5, v6, v1}, Lz3/F$a$a;->c(IZ)V

    .line 69
    .line 70
    .line 71
    if-nez v0, :cond_7

    .line 72
    .line 73
    if-nez v2, :cond_6

    .line 74
    .line 75
    goto :goto_6

    .line 76
    :cond_6
    move v1, v3

    .line 77
    goto :goto_7

    .line 78
    :cond_7
    :goto_6
    move v1, v4

    .line 79
    :goto_7
    const/4 v6, 0x7

    .line 80
    invoke-virtual {v5, v6, v1}, Lz3/F$a$a;->c(IZ)V

    .line 81
    .line 82
    .line 83
    if-nez v0, :cond_8

    .line 84
    .line 85
    if-nez v2, :cond_9

    .line 86
    .line 87
    :cond_8
    move v3, v4

    .line 88
    :cond_9
    const/4 v1, 0x6

    .line 89
    invoke-virtual {v5, v1, v3}, Lz3/F$a$a;->c(IZ)V

    .line 90
    .line 91
    .line 92
    const/16 v1, 0xc

    .line 93
    .line 94
    invoke-virtual {v5, v1, v0}, Lz3/F$a$a;->c(IZ)V

    .line 95
    .line 96
    .line 97
    const/16 v1, 0xb

    .line 98
    .line 99
    invoke-virtual {v5, v1, v0}, Lz3/F$a$a;->c(IZ)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 103
    .line 104
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSetRepeatMode()Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    xor-int/2addr v0, v4

    .line 109
    const/16 v1, 0xf

    .line 110
    .line 111
    invoke-virtual {v5, v1, v0}, Lz3/F$a$a;->c(IZ)V

    .line 112
    .line 113
    .line 114
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 115
    .line 116
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSetShuffleMode()Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    xor-int/2addr p0, v4

    .line 121
    const/16 v0, 0xe

    .line 122
    .line 123
    invoke-virtual {v5, v0, p0}, Lz3/F$a$a;->c(IZ)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5}, Lz3/F$a$a;->b()Lz3/F$a;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0
.end method

.method public final e(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, LJ4/q2;->c()Lz3/F;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Lz3/F;->c()Lz3/w;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object p0, v0

    .line 26
    :goto_0
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v2, 0x1

    .line 33
    if-ne v1, v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_1
    return-object v0
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final g()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->d()Lz3/F$a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->c()Ljava/util/ArrayList;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object v3, v0, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    invoke-virtual {v3}, LJ4/G2;->h()LUf/l0;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    const-string v5, "getConnectedControllers(...)"

    .line 23
    .line 24
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_3

    .line 36
    .line 37
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    check-cast v5, LJ4/q2$e;

    .line 42
    .line 43
    invoke-virtual {v3, v5}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-nez v6, :cond_1

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    iget-object v6, v5, LJ4/q2$e;->a:LK4/B$b;

    .line 53
    .line 54
    iget-object v6, v6, LK4/B$b;->a:LK4/B$c;

    .line 55
    .line 56
    iget-object v6, v6, LK4/B$d;->a:Ljava/lang/String;

    .line 57
    .line 58
    const-string v7, "com.google.android.projection.gearhead"

    .line 59
    .line 60
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    if-eqz v6, :cond_0

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_0
    iget-object v6, p0, Lcom/apple/android/music/player/m0;->w:LJ4/s4;

    .line 68
    .line 69
    invoke-virtual {v0, v5, v6, v1}, LJ4/q2;->d(LJ4/q2$e;LJ4/s4;Lz3/F$a;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    :goto_1
    invoke-static {v2}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-virtual {v3, v5}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    if-eqz v7, :cond_2

    .line 82
    .line 83
    iget-object v7, v3, LJ4/G2;->h:LJ4/a3;

    .line 84
    .line 85
    iput-object v6, v7, LJ4/a3;->w:LUf/E;

    .line 86
    .line 87
    invoke-virtual {v7}, LJ4/a3;->M()V

    .line 88
    .line 89
    .line 90
    iget-object v8, v3, LJ4/G2;->t:LJ4/n4;

    .line 91
    .line 92
    invoke-virtual {v7, v8}, LJ4/a3;->N(LJ4/n4;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    new-instance v7, LJ3/n;

    .line 96
    .line 97
    const/4 v8, 0x3

    .line 98
    invoke-direct {v7, v6, v8}, LJ3/n;-><init>(Ljava/lang/Object;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3, v5, v7}, LJ4/G2;->e(LJ4/q2$e;LJ4/G2$e;)LZf/q;

    .line 102
    .line 103
    .line 104
    iget-object v6, p0, Lcom/apple/android/music/player/m0;->v:LJ4/s4;

    .line 105
    .line 106
    invoke-virtual {v0, v5, v6, v1}, LJ4/q2;->d(LJ4/q2$e;LJ4/s4;Lz3/F$a;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_3
    return-void
.end method

.method public final h(Lcom/apple/android/music/playback/controller/MediaPlayerController;ZLgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/player/q0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/player/q0;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/player/q0;->j:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/player/q0;->j:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/player/q0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/player/q0;-><init>(Lcom/apple/android/music/player/m0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/player/q0;->g:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/player/q0;->j:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-wide p0, v0, Lcom/apple/android/music/player/q0;->f:J

    .line 37
    .line 38
    iget p2, v0, Lcom/apple/android/music/player/q0;->e:I

    .line 39
    .line 40
    iget v1, v0, Lcom/apple/android/music/player/q0;->d:I

    .line 41
    .line 42
    iget-boolean v2, v0, Lcom/apple/android/music/player/q0;->c:Z

    .line 43
    .line 44
    iget-object v4, v0, Lcom/apple/android/music/player/q0;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 45
    .line 46
    iget-object v0, v0, Lcom/apple/android/music/player/q0;->a:Lcom/apple/android/music/player/m0;

    .line 47
    .line 48
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->b()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    iget-object p3, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    invoke-interface {p3, v2, v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V

    .line 73
    .line 74
    .line 75
    iget-object p3, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 76
    .line 77
    instance-of v4, p3, LY9/f;

    .line 78
    .line 79
    invoke-interface {p3}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackState()I

    .line 80
    .line 81
    .line 82
    move-result p3

    .line 83
    iget-object v5, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 84
    .line 85
    invoke-interface {v5}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentPosition()J

    .line 86
    .line 87
    .line 88
    move-result-wide v5

    .line 89
    sget-object v7, LNj/Y;->a:LXj/c;

    .line 90
    .line 91
    sget-object v7, LUj/q;->a:LOj/e;

    .line 92
    .line 93
    new-instance v8, Lcom/apple/android/music/player/r0;

    .line 94
    .line 95
    invoke-direct {v8, p0, v2}, Lcom/apple/android/music/player/r0;-><init>(Lcom/apple/android/music/player/m0;Lkotlin/coroutines/Continuation;)V

    .line 96
    .line 97
    .line 98
    iput-object p0, v0, Lcom/apple/android/music/player/q0;->a:Lcom/apple/android/music/player/m0;

    .line 99
    .line 100
    iput-object p1, v0, Lcom/apple/android/music/player/q0;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 101
    .line 102
    iput-boolean p2, v0, Lcom/apple/android/music/player/q0;->c:Z

    .line 103
    .line 104
    iput v4, v0, Lcom/apple/android/music/player/q0;->d:I

    .line 105
    .line 106
    iput p3, v0, Lcom/apple/android/music/player/q0;->e:I

    .line 107
    .line 108
    iput-wide v5, v0, Lcom/apple/android/music/player/q0;->f:J

    .line 109
    .line 110
    iput v3, v0, Lcom/apple/android/music/player/q0;->j:I

    .line 111
    .line 112
    invoke-static {v7, v8, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    if-ne v0, v1, :cond_3

    .line 117
    .line 118
    return-object v1

    .line 119
    :cond_3
    move-object v0, p0

    .line 120
    move v2, p2

    .line 121
    move p2, p3

    .line 122
    move v1, v4

    .line 123
    move-object v4, p1

    .line 124
    move-wide p0, v5

    .line 125
    :goto_1
    iget-object p3, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 126
    .line 127
    invoke-interface {p3}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->stop()V

    .line 128
    .line 129
    .line 130
    iget-object p3, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 131
    .line 132
    iput-object v4, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 133
    .line 134
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    iget-object v6, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 139
    .line 140
    invoke-virtual {v5, v6}, Lcom/apple/android/music/player/X;->c(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 141
    .line 142
    .line 143
    iget-object v5, v0, Lcom/apple/android/music/player/m0;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 144
    .line 145
    invoke-virtual {v5}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    .line 151
    .line 152
    move-result v6

    .line 153
    if-eqz v6, :cond_4

    .line 154
    .line 155
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    check-cast v6, Lcom/apple/android/music/player/m0$c;

    .line 160
    .line 161
    iget-object v7, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 162
    .line 163
    invoke-interface {v6, p3, v7}, Lcom/apple/android/music/player/m0$c;->d(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 164
    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_4
    iget-object p3, v0, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 168
    .line 169
    if-eqz p3, :cond_5

    .line 170
    .line 171
    new-instance v5, Landroid/os/Bundle;

    .line 172
    .line 173
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 174
    .line 175
    .line 176
    iget-object v6, p3, LJ4/q2;->a:LJ4/G2;

    .line 177
    .line 178
    iget-object v6, v6, LJ4/G2;->D:Landroid/os/Bundle;

    .line 179
    .line 180
    invoke-virtual {v5, v6}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 181
    .line 182
    .line 183
    iget-object v6, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 184
    .line 185
    instance-of v6, v6, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 186
    .line 187
    const-string v7, "com.apple.android.music.IS_REMOTE_PLAYBACK"

    .line 188
    .line 189
    invoke-virtual {v5, v7, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p3, v5}, LJ4/q2;->e(Landroid/os/Bundle;)V

    .line 193
    .line 194
    .line 195
    :cond_5
    iget-object p3, v0, Lcom/apple/android/music/player/m0;->j:LMf/f;

    .line 196
    .line 197
    iget-object v5, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 198
    .line 199
    iput-object v5, p3, LMf/f;->a:Ljava/lang/Object;

    .line 200
    .line 201
    if-nez v5, :cond_6

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_6
    iget-object v5, p3, LMf/f;->b:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v5, Ljava/util/ArrayList;

    .line 207
    .line 208
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 213
    .line 214
    .line 215
    move-result v6

    .line 216
    if-eqz v6, :cond_7

    .line 217
    .line 218
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    check-cast v6, Lcom/apple/android/music/player/F0;

    .line 223
    .line 224
    iget-object v7, p3, LMf/f;->a:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast v7, Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 227
    .line 228
    invoke-virtual {v6, v7}, Lcom/apple/android/music/player/F0;->a(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 229
    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_7
    :goto_4
    instance-of p3, v4, LY9/f;

    .line 233
    .line 234
    if-nez p3, :cond_8

    .line 235
    .line 236
    if-eqz v1, :cond_9

    .line 237
    .line 238
    :cond_8
    const/4 p2, 0x3

    .line 239
    :cond_9
    const-wide/16 v4, 0x0

    .line 240
    .line 241
    if-eqz p2, :cond_b

    .line 242
    .line 243
    if-eq p2, v3, :cond_a

    .line 244
    .line 245
    const/4 p3, 0x2

    .line 246
    if-eq p2, p3, :cond_b

    .line 247
    .line 248
    new-instance p0, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    const-string p1, "Default called. Old state is "

    .line 251
    .line 252
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    const-string p1, "m0"

    .line 263
    .line 264
    invoke-static {p1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 265
    .line 266
    .line 267
    move-result p0

    .line 268
    invoke-static {p0}, LNj/K;->c(I)V

    .line 269
    .line 270
    .line 271
    goto :goto_5

    .line 272
    :cond_a
    if-eqz v2, :cond_c

    .line 273
    .line 274
    iget-object p2, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 275
    .line 276
    invoke-interface {p2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->play()V

    .line 277
    .line 278
    .line 279
    iget-object p2, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 280
    .line 281
    invoke-static {v4, v5, p0, p1}, Ljava/lang/Math;->max(JJ)J

    .line 282
    .line 283
    .line 284
    move-result-wide p0

    .line 285
    invoke-interface {p2, p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->seekToPosition(J)V

    .line 286
    .line 287
    .line 288
    goto :goto_5

    .line 289
    :cond_b
    iget-object p2, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 290
    .line 291
    invoke-static {v4, v5, p0, p1}, Ljava/lang/Math;->max(JJ)J

    .line 292
    .line 293
    .line 294
    move-result-wide p0

    .line 295
    invoke-interface {p2, p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->seekToPosition(J)V

    .line 296
    .line 297
    .line 298
    iget-object p0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 299
    .line 300
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->pause()V

    .line 301
    .line 302
    .line 303
    :cond_c
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 304
    .line 305
    return-object p0
.end method

.method public final j(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v1, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v2, v0, LJ4/q2;->a:LJ4/G2;

    .line 14
    .line 15
    iget-object v2, v2, LJ4/G2;->D:Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 21
    .line 22
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canPrependToPlaybackQueue()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const-string v3, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"

    .line 27
    .line 28
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 32
    .line 33
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canAddToQueueSection()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const-string v3, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"

    .line 38
    .line 39
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 43
    .line 44
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canEditPlaybackQueue()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    const-string v3, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_EDIT_QUEUE"

    .line 49
    .line 50
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 54
    .line 55
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->isLiveStream()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    const-string v3, "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"

    .line 60
    .line 61
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 62
    .line 63
    .line 64
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 65
    .line 66
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSetRadioLikeState()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    const-string v3, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_SET_RADIO_LIKE_STATE"

    .line 71
    .line 72
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 76
    .line 77
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSetContinuousPlaybackMode()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    const-string v3, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_CAN_SET_CONTINUOUS_PLAYBACK"

    .line 82
    .line 83
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 87
    .line 88
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getContinuousPlaybackState()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    const-string v3, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON"

    .line 93
    .line 94
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 95
    .line 96
    .line 97
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 98
    .line 99
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getVocalAttenuationMode()I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    const-string v3, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_MODE"

    .line 104
    .line 105
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 109
    .line 110
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getVocalAttenuationState()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    const-string v3, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE"

    .line 115
    .line 116
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 117
    .line 118
    .line 119
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 120
    .line 121
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getVocalAttenuationLevel()F

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    const-string v3, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_LEVEL"

    .line 126
    .line 127
    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 128
    .line 129
    .line 130
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 131
    .line 132
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getQueueHasMultipleContainers()Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    const-string v3, "com.apple.android.music.playback.playbackstate.EXTRA_HAS_MULTIPLE_CONTAINERS"

    .line 137
    .line 138
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 139
    .line 140
    .line 141
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 142
    .line 143
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getSourceContainerTitle()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    const-string v3, "com.apple.android.music.playback.playbackstate.EXTRA_SOURCE_CONTAINER_TITLE"

    .line 148
    .line 149
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 153
    .line 154
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackQueueRepeatableItemCount()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    const-string v3, "com.apple.android.music.playback.playbackstate.EXTRA_NUM_REPEATABLE_TRACKS"

    .line 159
    .line 160
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 161
    .line 162
    .line 163
    iget-object v2, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 164
    .line 165
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getAudioVariant()I

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    const-string v3, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT"

    .line 170
    .line 171
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 172
    .line 173
    .line 174
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 175
    .line 176
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-static {v1, p0}, Lcom/apple/android/music/playback/PlaybackExtras;->putPlaybackFormat(Landroid/os/Bundle;Lcom/apple/android/music/playback/player/PlaybackFormat;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1, p1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v1}, LJ4/q2;->e(Landroid/os/Bundle;)V

    .line 187
    .line 188
    .line 189
    :cond_0
    return-void
.end method
