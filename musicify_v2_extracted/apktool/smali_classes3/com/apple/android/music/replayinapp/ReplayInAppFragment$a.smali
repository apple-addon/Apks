.class public final Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a$a;
    }
.end annotation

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
.field public final synthetic a:Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/replayinapp/ReplayInAppFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->a:Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->f:Lz0/t0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v15}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v15}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget v1, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 33
    .line 34
    iget-object v1, v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->b:Lz0/t0;

    .line 35
    .line 36
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/apple/android/music/replayinapp/s;

    .line 41
    .line 42
    iget-object v2, v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->c:Lz0/t0;

    .line 43
    .line 44
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lcom/apple/android/music/replayinapp/r;

    .line 49
    .line 50
    iget-object v3, v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->d:Lz0/t0;

    .line 51
    .line 52
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lcom/apple/android/music/replayinapp/b;

    .line 57
    .line 58
    iget-object v4, v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->e:Lz0/t0;

    .line 59
    .line 60
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 65
    .line 66
    iget-object v5, v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->f:Lz0/t0;

    .line 67
    .line 68
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    check-cast v5, Lwa/B0;

    .line 73
    .line 74
    iget-object v8, v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;->a:Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 75
    .line 76
    iget-object v0, v8, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->d:Lai/t;

    .line 77
    .line 78
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lwa/E0;

    .line 83
    .line 84
    const v6, 0x630f70ed

    .line 85
    .line 86
    .line 87
    invoke-interface {v15, v6}, Lz0/n;->P(I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v15, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 99
    .line 100
    if-nez v6, :cond_2

    .line 101
    .line 102
    if-ne v7, v13, :cond_3

    .line 103
    .line 104
    :cond_2
    new-instance v7, LSb/p5;

    .line 105
    .line 106
    const/16 v6, 0x9

    .line 107
    .line 108
    invoke-direct {v7, v8, v6}, LSb/p5;-><init>(Ljava/lang/Object;I)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v15, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_3
    move-object v14, v7

    .line 115
    check-cast v14, Loi/l;

    .line 116
    .line 117
    invoke-interface {v15}, Lz0/n;->J()V

    .line 118
    .line 119
    .line 120
    const v6, 0x630fa6f9

    .line 121
    .line 122
    .line 123
    invoke-interface {v15, v6}, Lz0/n;->P(I)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v15, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    if-nez v6, :cond_4

    .line 135
    .line 136
    if-ne v7, v13, :cond_5

    .line 137
    .line 138
    :cond_4
    new-instance v7, Lbb/a;

    .line 139
    .line 140
    const/16 v6, 0x8

    .line 141
    .line 142
    invoke-direct {v7, v8, v6}, Lbb/a;-><init>(Ljava/lang/Object;I)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v15, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_5
    move-object/from16 v16, v7

    .line 149
    .line 150
    check-cast v16, Loi/l;

    .line 151
    .line 152
    invoke-interface {v15}, Lz0/n;->J()V

    .line 153
    .line 154
    .line 155
    const v6, 0x630fd973

    .line 156
    .line 157
    .line 158
    invoke-interface {v15, v6}, Lz0/n;->P(I)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v15, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v6

    .line 165
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    if-nez v6, :cond_6

    .line 170
    .line 171
    if-ne v7, v13, :cond_7

    .line 172
    .line 173
    :cond_6
    new-instance v6, Lcom/apple/android/music/replayinapp/f;

    .line 174
    .line 175
    const-class v9, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 176
    .line 177
    const-string v10, "onHeaderClicked"

    .line 178
    .line 179
    const/4 v7, 0x1

    .line 180
    const-string v11, "onHeaderClicked(Lcom/apple/android/music/replayinapp/data/ReplayRoomData;)V"

    .line 181
    .line 182
    const/4 v12, 0x0

    .line 183
    invoke-direct/range {v6 .. v12}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v15, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    move-object v7, v6

    .line 190
    :cond_7
    check-cast v7, Lvi/g;

    .line 191
    .line 192
    invoke-interface {v15}, Lz0/n;->J()V

    .line 193
    .line 194
    .line 195
    move-object/from16 v17, v7

    .line 196
    .line 197
    check-cast v17, Loi/l;

    .line 198
    .line 199
    const v6, 0x630fe399

    .line 200
    .line 201
    .line 202
    invoke-interface {v15, v6}, Lz0/n;->P(I)V

    .line 203
    .line 204
    .line 205
    invoke-interface {v15, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    if-nez v6, :cond_8

    .line 214
    .line 215
    if-ne v7, v13, :cond_9

    .line 216
    .line 217
    :cond_8
    new-instance v7, Ll0/Z0;

    .line 218
    .line 219
    const/4 v6, 0x1

    .line 220
    invoke-direct {v7, v8, v6}, Ll0/Z0;-><init>(Ljava/lang/Object;I)V

    .line 221
    .line 222
    .line 223
    invoke-interface {v15, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_9
    move-object/from16 v18, v7

    .line 227
    .line 228
    check-cast v18, Loi/q;

    .line 229
    .line 230
    invoke-interface {v15}, Lz0/n;->J()V

    .line 231
    .line 232
    .line 233
    const v6, 0x631048f7

    .line 234
    .line 235
    .line 236
    invoke-interface {v15, v6}, Lz0/n;->P(I)V

    .line 237
    .line 238
    .line 239
    invoke-interface {v15, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v6

    .line 243
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    if-nez v6, :cond_a

    .line 248
    .line 249
    if-ne v7, v13, :cond_b

    .line 250
    .line 251
    :cond_a
    new-instance v6, Lcom/apple/android/music/replayinapp/g;

    .line 252
    .line 253
    const-class v9, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 254
    .line 255
    const-string v10, "onLockupLongClicked"

    .line 256
    .line 257
    const/4 v7, 0x3

    .line 258
    const-string v11, "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"

    .line 259
    .line 260
    const/4 v12, 0x0

    .line 261
    invoke-direct/range {v6 .. v12}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 262
    .line 263
    .line 264
    invoke-interface {v15, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    move-object v7, v6

    .line 268
    :cond_b
    check-cast v7, Lvi/g;

    .line 269
    .line 270
    invoke-interface {v15}, Lz0/n;->J()V

    .line 271
    .line 272
    .line 273
    move-object/from16 v19, v7

    .line 274
    .line 275
    check-cast v19, Loi/q;

    .line 276
    .line 277
    const v6, 0x6310517a

    .line 278
    .line 279
    .line 280
    invoke-interface {v15, v6}, Lz0/n;->P(I)V

    .line 281
    .line 282
    .line 283
    invoke-interface {v15, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v6

    .line 287
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v7

    .line 291
    if-nez v6, :cond_c

    .line 292
    .line 293
    if-ne v7, v13, :cond_d

    .line 294
    .line 295
    :cond_c
    new-instance v6, Lcom/apple/android/music/replayinapp/h;

    .line 296
    .line 297
    const-class v9, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 298
    .line 299
    const-string v10, "onHighlightReelClicked"

    .line 300
    .line 301
    const/4 v7, 0x2

    .line 302
    const-string v11, "onHighlightReelClicked(Ljava/lang/String;Ljava/lang/String;)V"

    .line 303
    .line 304
    const/4 v12, 0x0

    .line 305
    invoke-direct/range {v6 .. v12}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 306
    .line 307
    .line 308
    invoke-interface {v15, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    move-object v7, v6

    .line 312
    :cond_d
    check-cast v7, Lvi/g;

    .line 313
    .line 314
    invoke-interface {v15}, Lz0/n;->J()V

    .line 315
    .line 316
    .line 317
    move-object v11, v7

    .line 318
    check-cast v11, Loi/p;

    .line 319
    .line 320
    const v6, 0x631061c0

    .line 321
    .line 322
    .line 323
    invoke-interface {v15, v6}, Lz0/n;->P(I)V

    .line 324
    .line 325
    .line 326
    invoke-interface {v15, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v6

    .line 330
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v7

    .line 334
    if-nez v6, :cond_e

    .line 335
    .line 336
    if-ne v7, v13, :cond_f

    .line 337
    .line 338
    :cond_e
    new-instance v7, Lcom/apple/android/music/commerce/fragments/Z;

    .line 339
    .line 340
    const/4 v6, 0x5

    .line 341
    invoke-direct {v7, v8, v6}, Lcom/apple/android/music/commerce/fragments/Z;-><init>(Landroidx/fragment/app/o;I)V

    .line 342
    .line 343
    .line 344
    invoke-interface {v15, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    :cond_f
    move-object v12, v7

    .line 348
    check-cast v12, Loi/p;

    .line 349
    .line 350
    invoke-interface {v15}, Lz0/n;->J()V

    .line 351
    .line 352
    .line 353
    const v6, 0x63115798

    .line 354
    .line 355
    .line 356
    invoke-interface {v15, v6}, Lz0/n;->P(I)V

    .line 357
    .line 358
    .line 359
    invoke-interface {v15, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v6

    .line 363
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v7

    .line 367
    if-nez v6, :cond_10

    .line 368
    .line 369
    if-ne v7, v13, :cond_11

    .line 370
    .line 371
    :cond_10
    new-instance v7, LF7/f;

    .line 372
    .line 373
    const/16 v6, 0xe

    .line 374
    .line 375
    invoke-direct {v7, v8, v6}, LF7/f;-><init>(Ljava/lang/Object;I)V

    .line 376
    .line 377
    .line 378
    invoke-interface {v15, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    :cond_11
    check-cast v7, Loi/a;

    .line 382
    .line 383
    invoke-interface {v15}, Lz0/n;->J()V

    .line 384
    .line 385
    .line 386
    const v6, 0x631164bb

    .line 387
    .line 388
    .line 389
    invoke-interface {v15, v6}, Lz0/n;->P(I)V

    .line 390
    .line 391
    .line 392
    invoke-interface {v15, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v6

    .line 396
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v9

    .line 400
    if-nez v6, :cond_12

    .line 401
    .line 402
    if-ne v9, v13, :cond_13

    .line 403
    .line 404
    :cond_12
    new-instance v9, LI/E0;

    .line 405
    .line 406
    const/16 v6, 0xc

    .line 407
    .line 408
    invoke-direct {v9, v8, v6}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 409
    .line 410
    .line 411
    invoke-interface {v15, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    :cond_13
    check-cast v9, Loi/l;

    .line 415
    .line 416
    invoke-interface {v15}, Lz0/n;->J()V

    .line 417
    .line 418
    .line 419
    move-object v13, v7

    .line 420
    move-object/from16 v7, v16

    .line 421
    .line 422
    const/16 v16, 0x0

    .line 423
    .line 424
    move-object v6, v5

    .line 425
    move-object v5, v0

    .line 426
    move-object v0, v1

    .line 427
    move-object v1, v2

    .line 428
    move-object v2, v3

    .line 429
    move-object v3, v4

    .line 430
    move-object v4, v6

    .line 431
    move-object v6, v14

    .line 432
    move-object/from16 v8, v17

    .line 433
    .line 434
    move-object/from16 v10, v19

    .line 435
    .line 436
    move-object v14, v9

    .line 437
    move-object/from16 v9, v18

    .line 438
    .line 439
    invoke-static/range {v0 .. v16}, Lcom/apple/android/music/replayinapp/o;->a(Lcom/apple/android/music/replayinapp/s;Lcom/apple/android/music/replayinapp/r;Lcom/apple/android/music/replayinapp/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lwa/B0;Lwa/E0;Loi/l;Loi/l;Loi/l;Loi/q;Loi/q;Loi/p;Loi/p;Loi/a;Loi/l;Lz0/n;I)V

    .line 440
    .line 441
    .line 442
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 443
    .line 444
    return-object v0
.end method
