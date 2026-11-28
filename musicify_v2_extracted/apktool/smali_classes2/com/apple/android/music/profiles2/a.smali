.class public final Lcom/apple/android/music/profiles2/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic b:Lla/d;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/controller/b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lla/d;Lcom/apple/android/music/collection/mediaapi/controller/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles2/a;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles2/a;->b:Lla/d;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles2/a;->c:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    check-cast v3, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    and-int/lit8 v3, v3, 0x3

    .line 17
    .line 18
    if-ne v3, v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v2}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_6

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object v3, v0, Lcom/apple/android/music/profiles2/a;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 33
    .line 34
    invoke-virtual {v3}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getUiStateFlow()LQj/x0;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-static {v4, v2}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Lcom/apple/android/music/profiles2/d;

    .line 47
    .line 48
    instance-of v5, v4, Lcom/apple/android/music/profiles2/d$b;

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    if-eqz v5, :cond_2

    .line 52
    .line 53
    const v0, 0x1fb29581

    .line 54
    .line 55
    .line 56
    invoke-interface {v2, v0}, Lz0/n;->P(I)V

    .line 57
    .line 58
    .line 59
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 60
    .line 61
    const-string v1, "artist_details_loading_state"

    .line 62
    .line 63
    invoke-static {v0, v1, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0, v2, v6, v6}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v2}, Lz0/n;->J()V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_6

    .line 74
    .line 75
    :cond_2
    instance-of v5, v4, Lcom/apple/android/music/profiles2/d$a;

    .line 76
    .line 77
    const/4 v7, 0x0

    .line 78
    if-eqz v5, :cond_3

    .line 79
    .line 80
    const v0, 0x1fb6c33f

    .line 81
    .line 82
    .line 83
    invoke-interface {v2, v0}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    check-cast v4, Lcom/apple/android/music/profiles2/d$a;

    .line 87
    .line 88
    iget-object v0, v4, Lcom/apple/android/music/profiles2/d$a;->a:Ljava/util/List;

    .line 89
    .line 90
    invoke-static {v0, v7, v2, v6, v1}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v2}, Lz0/n;->J()V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_6

    .line 97
    .line 98
    :cond_3
    instance-of v5, v4, Lcom/apple/android/music/profiles2/d$c;

    .line 99
    .line 100
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 101
    .line 102
    iget-object v9, v0, Lcom/apple/android/music/profiles2/a;->b:Lla/d;

    .line 103
    .line 104
    if-eqz v5, :cond_6

    .line 105
    .line 106
    const v0, 0x1fba10b9

    .line 107
    .line 108
    .line 109
    invoke-interface {v2, v0}, Lz0/n;->P(I)V

    .line 110
    .line 111
    .line 112
    check-cast v4, Lcom/apple/android/music/profiles2/d$c;

    .line 113
    .line 114
    iget-object v0, v4, Lcom/apple/android/music/profiles2/d$c;->a:Ljava/util/List;

    .line 115
    .line 116
    const v1, -0x410a74a6

    .line 117
    .line 118
    .line 119
    invoke-interface {v2, v1}, Lz0/n;->P(I)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v2, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    if-nez v1, :cond_4

    .line 131
    .line 132
    if-ne v3, v8, :cond_5

    .line 133
    .line 134
    :cond_4
    new-instance v3, LN5/Y;

    .line 135
    .line 136
    const/16 v1, 0x9

    .line 137
    .line 138
    invoke-direct {v3, v9, v1}, LN5/Y;-><init>(Ljava/lang/Object;I)V

    .line 139
    .line 140
    .line 141
    invoke-interface {v2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_5
    check-cast v3, Loi/a;

    .line 145
    .line 146
    invoke-interface {v2}, Lz0/n;->J()V

    .line 147
    .line 148
    .line 149
    invoke-static {v0, v3, v2, v6, v6}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v2}, Lz0/n;->J()V

    .line 153
    .line 154
    .line 155
    goto/16 :goto_6

    .line 156
    .line 157
    :cond_6
    instance-of v5, v4, Lcom/apple/android/music/profiles2/d$d;

    .line 158
    .line 159
    if-eqz v5, :cond_17

    .line 160
    .line 161
    const v5, 0x1fc2f0af

    .line 162
    .line 163
    .line 164
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 165
    .line 166
    .line 167
    check-cast v4, Lcom/apple/android/music/profiles2/d$d;

    .line 168
    .line 169
    iget-object v14, v4, Lcom/apple/android/music/profiles2/d$d;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 170
    .line 171
    iget-object v4, v0, Lcom/apple/android/music/profiles2/a;->c:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 172
    .line 173
    invoke-virtual {v4, v14}, Lcom/apple/android/music/collection/mediaapi/controller/b;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/controller/b$a;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    if-eqz v5, :cond_7

    .line 178
    .line 179
    iget-object v6, v5, Lcom/apple/android/music/collection/mediaapi/controller/b$a;->a:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 180
    .line 181
    if-eqz v6, :cond_7

    .line 182
    .line 183
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    goto :goto_1

    .line 188
    :cond_7
    move-object v6, v7

    .line 189
    :goto_1
    new-instance v10, Lla/m2;

    .line 190
    .line 191
    if-eqz v5, :cond_8

    .line 192
    .line 193
    iget-object v11, v5, Lcom/apple/android/music/collection/mediaapi/controller/b$a;->c:Ljava/lang/String;

    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_8
    move-object v11, v7

    .line 197
    :goto_2
    invoke-direct {v10, v6, v11}, Lla/m2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v11

    .line 204
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 205
    .line 206
    .line 207
    move-result-object v12

    .line 208
    const v13, -0x410a04bc

    .line 209
    .line 210
    .line 211
    invoke-interface {v2, v13}, Lz0/n;->P(I)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v2, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v13

    .line 218
    invoke-interface {v2, v14}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v15

    .line 222
    or-int/2addr v13, v15

    .line 223
    invoke-interface {v2, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v15

    .line 227
    or-int/2addr v13, v15

    .line 228
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v15

    .line 232
    if-nez v13, :cond_9

    .line 233
    .line 234
    if-ne v15, v8, :cond_a

    .line 235
    .line 236
    :cond_9
    new-instance v15, Lla/B;

    .line 237
    .line 238
    invoke-direct {v15, v4, v14, v3, v7}, Lla/B;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles2/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 239
    .line 240
    .line 241
    invoke-interface {v2, v15}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    :cond_a
    check-cast v15, Loi/p;

    .line 245
    .line 246
    invoke-interface {v2}, Lz0/n;->J()V

    .line 247
    .line 248
    .line 249
    invoke-static {v11, v12, v6, v15, v2}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v4

    .line 256
    const v11, -0x4109eafa

    .line 257
    .line 258
    .line 259
    invoke-interface {v2, v11}, Lz0/n;->P(I)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v2, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v11

    .line 266
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v12

    .line 270
    if-nez v11, :cond_b

    .line 271
    .line 272
    if-ne v12, v8, :cond_c

    .line 273
    .line 274
    :cond_b
    new-instance v12, LD0/g;

    .line 275
    .line 276
    const/16 v11, 0x8

    .line 277
    .line 278
    invoke-direct {v12, v9, v11}, LD0/g;-><init>(Ljava/lang/Object;I)V

    .line 279
    .line 280
    .line 281
    invoke-interface {v2, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    :cond_c
    check-cast v12, Loi/l;

    .line 285
    .line 286
    invoke-interface {v2}, Lz0/n;->J()V

    .line 287
    .line 288
    .line 289
    invoke-static {v4, v12, v2}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v3}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getArtworkColorSchemeState()LQj/x0;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    invoke-static {v3, v2}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    move-object v12, v3

    .line 305
    check-cast v12, Lla/a;

    .line 306
    .line 307
    if-nez v12, :cond_d

    .line 308
    .line 309
    invoke-interface {v2}, Lz0/n;->J()V

    .line 310
    .line 311
    .line 312
    goto/16 :goto_6

    .line 313
    .line 314
    :cond_d
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 319
    .line 320
    .line 321
    move-result-object v4

    .line 322
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 323
    .line 324
    .line 325
    move-result-object v11

    .line 326
    if-eqz v11, :cond_e

    .line 327
    .line 328
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialArtwork()Ljava/util/Map;

    .line 329
    .line 330
    .line 331
    move-result-object v11

    .line 332
    goto :goto_3

    .line 333
    :cond_e
    move-object v11, v7

    .line 334
    :goto_3
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 335
    .line 336
    .line 337
    move-result-object v13

    .line 338
    if-eqz v13, :cond_f

    .line 339
    .line 340
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHero()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 341
    .line 342
    .line 343
    move-result-object v13

    .line 344
    goto :goto_4

    .line 345
    :cond_f
    move-object v13, v7

    .line 346
    :goto_4
    const v15, -0x4109c33e

    .line 347
    .line 348
    .line 349
    invoke-interface {v2, v15}, Lz0/n;->P(I)V

    .line 350
    .line 351
    .line 352
    invoke-interface {v2, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v3

    .line 356
    invoke-interface {v2, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    move-result v4

    .line 360
    or-int/2addr v3, v4

    .line 361
    invoke-interface {v2, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    or-int/2addr v3, v4

    .line 366
    invoke-interface {v2, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v4

    .line 370
    or-int/2addr v3, v4

    .line 371
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v4

    .line 375
    if-nez v3, :cond_10

    .line 376
    .line 377
    if-ne v4, v8, :cond_12

    .line 378
    .line 379
    :cond_10
    sget-object v3, Lka/d;->a:Lai/t;

    .line 380
    .line 381
    const-string v3, "musicContentColorLogoTrimmed"

    .line 382
    .line 383
    invoke-static {v14, v3}, Lka/d$a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    if-eqz v3, :cond_11

    .line 388
    .line 389
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v7

    .line 393
    :cond_11
    invoke-interface {v2, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 394
    .line 395
    .line 396
    move-object v4, v7

    .line 397
    :cond_12
    move-object/from16 v21, v4

    .line 398
    .line 399
    check-cast v21, Ljava/lang/String;

    .line 400
    .line 401
    invoke-interface {v2}, Lz0/n;->J()V

    .line 402
    .line 403
    .line 404
    invoke-static {v2}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 405
    .line 406
    .line 407
    move-result-object v11

    .line 408
    invoke-static {v2}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 409
    .line 410
    .line 411
    move-result-object v15

    .line 412
    invoke-static {v2}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    if-eqz v3, :cond_16

    .line 417
    .line 418
    instance-of v4, v3, Landroidx/lifecycle/q;

    .line 419
    .line 420
    if-eqz v4, :cond_13

    .line 421
    .line 422
    move-object v4, v3

    .line 423
    check-cast v4, Landroidx/lifecycle/q;

    .line 424
    .line 425
    invoke-interface {v4}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    goto :goto_5

    .line 430
    :cond_13
    sget-object v4, Ls3/a$a;->b:Ls3/a$a;

    .line 431
    .line 432
    :goto_5
    sget-object v7, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 433
    .line 434
    const-class v13, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 435
    .line 436
    invoke-virtual {v7, v13}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 437
    .line 438
    .line 439
    move-result-object v7

    .line 440
    invoke-static {v7, v3, v4, v2}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 441
    .line 442
    .line 443
    move-result-object v3

    .line 444
    check-cast v3, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 445
    .line 446
    const v4, -0x41098004

    .line 447
    .line 448
    .line 449
    invoke-interface {v2, v4}, Lz0/n;->P(I)V

    .line 450
    .line 451
    .line 452
    invoke-interface {v2, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 453
    .line 454
    .line 455
    move-result v4

    .line 456
    invoke-interface {v2, v12}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v7

    .line 460
    or-int/2addr v4, v7

    .line 461
    invoke-interface {v2, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    move-result v7

    .line 465
    or-int/2addr v4, v7

    .line 466
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v7

    .line 470
    if-nez v4, :cond_14

    .line 471
    .line 472
    if-ne v7, v8, :cond_15

    .line 473
    .line 474
    :cond_14
    new-instance v7, Lcom/apple/android/music/social/fragments/onboarding/v;

    .line 475
    .line 476
    invoke-direct {v7, v3, v12, v9, v1}, Lcom/apple/android/music/social/fragments/onboarding/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 477
    .line 478
    .line 479
    invoke-interface {v2, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 480
    .line 481
    .line 482
    :cond_15
    check-cast v7, Loi/l;

    .line 483
    .line 484
    invoke-interface {v2}, Lz0/n;->J()V

    .line 485
    .line 486
    .line 487
    invoke-static {v12, v7, v2}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 488
    .line 489
    .line 490
    sget-object v1, LRb/n;->l:Lz0/E1;

    .line 491
    .line 492
    invoke-static {v12, v2}, LRb/c;->c(Lla/a;Lz0/n;)LRb/b;

    .line 493
    .line 494
    .line 495
    move-result-object v3

    .line 496
    invoke-virtual {v1, v3}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    move-object/from16 v20, v10

    .line 501
    .line 502
    new-instance v10, Lla/E;

    .line 503
    .line 504
    iget-object v3, v0, Lcom/apple/android/music/profiles2/a;->c:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 505
    .line 506
    iget-object v4, v0, Lcom/apple/android/music/profiles2/a;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 507
    .line 508
    iget-object v13, v0, Lcom/apple/android/music/profiles2/a;->b:Lla/d;

    .line 509
    .line 510
    move-object/from16 v16, v3

    .line 511
    .line 512
    move-object/from16 v19, v4

    .line 513
    .line 514
    move-object/from16 v18, v5

    .line 515
    .line 516
    move-object/from16 v17, v6

    .line 517
    .line 518
    invoke-direct/range {v10 .. v21}, Lla/E;-><init>(Lmh/w;Lla/a;Lla/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lmh/w;Lcom/apple/android/music/collection/mediaapi/controller/b;Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/controller/b$a;Lcom/apple/android/music/profiles2/ArtistViewModel;Lla/m2;Ljava/lang/String;)V

    .line 519
    .line 520
    .line 521
    const v0, -0x1cd95993

    .line 522
    .line 523
    .line 524
    const/4 v3, 0x1

    .line 525
    invoke-static {v0, v3, v10, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    const/16 v3, 0x38

    .line 530
    .line 531
    invoke-static {v1, v0, v2, v3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 532
    .line 533
    .line 534
    invoke-interface {v2}, Lz0/n;->J()V

    .line 535
    .line 536
    .line 537
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 538
    .line 539
    return-object v0

    .line 540
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 541
    .line 542
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 543
    .line 544
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    throw v0

    .line 548
    :cond_17
    const v0, -0x410aa229

    .line 549
    .line 550
    .line 551
    invoke-interface {v2, v0}, Lz0/n;->P(I)V

    .line 552
    .line 553
    .line 554
    invoke-interface {v2}, Lz0/n;->J()V

    .line 555
    .line 556
    .line 557
    new-instance v0, Lai/n;

    .line 558
    .line 559
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 560
    .line 561
    .line 562
    throw v0
.end method
