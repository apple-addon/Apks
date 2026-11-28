.class public final Lx7/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LC7/a;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:LBa/f0;

.field public final synthetic e:Lcom/apple/android/music/collection2/fragment/k;

.field public final synthetic f:Lcom/apple/android/music/collection2/fragment/l;


# direct methods
.method public constructor <init>(LC7/a;ILjava/util/ArrayList;LBa/f0;Lcom/apple/android/music/collection2/fragment/k;Lcom/apple/android/music/collection2/fragment/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx7/b;->a:LC7/a;

    .line 5
    .line 6
    iput p2, p0, Lx7/b;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lx7/b;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    iput-object p4, p0, Lx7/b;->d:LBa/f0;

    .line 11
    .line 12
    iput-object p5, p0, Lx7/b;->e:Lcom/apple/android/music/collection2/fragment/k;

    .line 13
    .line 14
    iput-object p6, p0, Lx7/b;->f:Lcom/apple/android/music/collection2/fragment/l;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v7, p2

    .line 8
    .line 9
    check-cast v7, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$item"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_6

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, v0, Lx7/b;->a:LC7/a;

    .line 43
    .line 44
    new-instance v2, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    iget-object v11, v1, LC7/a;->a:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v3, "#"

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget v12, v0, Lx7/b;->b:I

    .line 60
    .line 61
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    sget-object v2, LRb/n;->i:Lz0/E1;

    .line 69
    .line 70
    invoke-interface {v7, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, LN8/q;

    .line 75
    .line 76
    invoke-interface {v2}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    const v5, -0x3f342947

    .line 85
    .line 86
    .line 87
    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v7, v12}, Lz0/n;->e(I)Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    invoke-interface {v7, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    or-int/2addr v5, v6

    .line 99
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 104
    .line 105
    if-nez v5, :cond_2

    .line 106
    .line 107
    if-ne v6, v13, :cond_3

    .line 108
    .line 109
    :cond_2
    new-instance v6, Lp0/F;

    .line 110
    .line 111
    invoke-direct {v6, v12, v1}, Lp0/F;-><init>(ILC7/a;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v7, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    move-object v5, v6

    .line 118
    check-cast v5, Loi/a;

    .line 119
    .line 120
    invoke-interface {v7}, Lz0/n;->J()V

    .line 121
    .line 122
    .line 123
    const v6, -0x3f341d7a

    .line 124
    .line 125
    .line 126
    invoke-interface {v7, v6}, Lz0/n;->P(I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    invoke-interface {v7, v12}, Lz0/n;->e(I)Z

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    or-int/2addr v6, v8

    .line 138
    invoke-interface {v7, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    or-int/2addr v6, v8

    .line 143
    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    or-int/2addr v6, v8

    .line 148
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    if-nez v6, :cond_4

    .line 153
    .line 154
    if-ne v8, v13, :cond_5

    .line 155
    .line 156
    :cond_4
    new-instance v8, Lx7/a;

    .line 157
    .line 158
    invoke-direct {v8, v3, v12, v1, v2}, Lx7/a;-><init>(Ljava/lang/String;ILC7/a;LN8/d;)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v7, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    :cond_5
    move-object v6, v8

    .line 165
    check-cast v6, Loi/a;

    .line 166
    .line 167
    invoke-interface {v7}, Lz0/n;->J()V

    .line 168
    .line 169
    .line 170
    move-object/from16 v17, v7

    .line 171
    .line 172
    const/4 v7, 0x0

    .line 173
    const/4 v9, 0x0

    .line 174
    const/16 v10, 0x20

    .line 175
    .line 176
    move-object/from16 v8, v17

    .line 177
    .line 178
    invoke-static/range {v2 .. v10}, LG/b;->b(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;Lz0/n;II)V

    .line 179
    .line 180
    .line 181
    move-object v9, v3

    .line 182
    move-object v7, v8

    .line 183
    const v2, -0x7138f14f

    .line 184
    .line 185
    .line 186
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    .line 187
    .line 188
    .line 189
    invoke-static {v7}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    const v3, 0x6f50dc32

    .line 194
    .line 195
    .line 196
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 197
    .line 198
    .line 199
    invoke-interface {v7, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    if-nez v3, :cond_6

    .line 208
    .line 209
    if-ne v4, v13, :cond_7

    .line 210
    .line 211
    :cond_6
    iget-wide v2, v2, LRb/b;->b:J

    .line 212
    .line 213
    invoke-static {v2, v3}, LF3/m;->L(J)I

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    sget-wide v3, LV0/y;->b:J

    .line 218
    .line 219
    invoke-static {v3, v4}, LF3/m;->L(J)I

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    const v4, 0x3d23d70a    # 0.04f

    .line 224
    .line 225
    .line 226
    invoke-static {v4, v2, v3}, Lcom/apple/android/music/utils/F;->l(FII)I

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    invoke-static {v2}, LF3/m;->c(I)J

    .line 231
    .line 232
    .line 233
    move-result-wide v2

    .line 234
    new-instance v4, LV0/y;

    .line 235
    .line 236
    invoke-direct {v4, v2, v3}, LV0/y;-><init>(J)V

    .line 237
    .line 238
    .line 239
    invoke-interface {v7, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    :cond_7
    check-cast v4, LV0/y;

    .line 243
    .line 244
    iget-wide v14, v4, LV0/y;->a:J

    .line 245
    .line 246
    invoke-interface {v7}, Lz0/n;->J()V

    .line 247
    .line 248
    .line 249
    invoke-interface {v7}, Lz0/n;->J()V

    .line 250
    .line 251
    .line 252
    iget-object v10, v1, LC7/a;->c:Ljava/util/ArrayList;

    .line 253
    .line 254
    invoke-static {v10}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 259
    .line 260
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    const/4 v3, 0x6

    .line 265
    if-eq v2, v3, :cond_8

    .line 266
    .line 267
    const/16 v3, 0x25

    .line 268
    .line 269
    if-eq v2, v3, :cond_8

    .line 270
    .line 271
    sget-object v2, LW8/c;->b:LW8/c;

    .line 272
    .line 273
    :goto_1
    move-object/from16 v16, v2

    .line 274
    .line 275
    goto :goto_2

    .line 276
    :cond_8
    sget-object v2, LW8/c;->c:LW8/c;

    .line 277
    .line 278
    goto :goto_1

    .line 279
    :goto_2
    iget-object v2, v0, Lx7/b;->c:Ljava/util/ArrayList;

    .line 280
    .line 281
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 282
    .line 283
    .line 284
    move-result v3

    .line 285
    const/4 v4, 0x0

    .line 286
    const/16 v5, 0x30

    .line 287
    .line 288
    const/4 v6, 0x1

    .line 289
    if-ne v3, v6, :cond_9

    .line 290
    .line 291
    const v2, 0x58c13e07

    .line 292
    .line 293
    .line 294
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    .line 295
    .line 296
    .line 297
    sget-object v2, LSb/v;->a:LSb/v;

    .line 298
    .line 299
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 300
    .line 301
    .line 302
    invoke-static {v4, v7, v5, v6}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    sget v4, Lx7/c;->b:F

    .line 307
    .line 308
    sget v3, Lx7/c;->a:F

    .line 309
    .line 310
    iget v5, v2, LS/T0;->e:F

    .line 311
    .line 312
    add-float v6, v3, v5

    .line 313
    .line 314
    const/4 v5, 0x0

    .line 315
    const/4 v8, 0x5

    .line 316
    const/4 v3, 0x0

    .line 317
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/utils/ExtensionsKt;->e(LS/R0;FFFFLz0/n;I)LS/T0;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    invoke-interface {v7}, Lz0/n;->J()V

    .line 322
    .line 323
    .line 324
    goto :goto_3

    .line 325
    :cond_9
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    const/4 v3, 0x0

    .line 330
    if-ne v12, v2, :cond_a

    .line 331
    .line 332
    const v2, 0x58c78700

    .line 333
    .line 334
    .line 335
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    .line 336
    .line 337
    .line 338
    sget-object v2, LSb/v;->a:LSb/v;

    .line 339
    .line 340
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 341
    .line 342
    .line 343
    invoke-static {v4, v7, v5, v6}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    int-to-float v4, v3

    .line 348
    sget v3, Lx7/c;->a:F

    .line 349
    .line 350
    iget v5, v2, LS/T0;->e:F

    .line 351
    .line 352
    add-float v6, v3, v5

    .line 353
    .line 354
    const/4 v5, 0x0

    .line 355
    const/4 v8, 0x5

    .line 356
    const/4 v3, 0x0

    .line 357
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/utils/ExtensionsKt;->e(LS/R0;FFFFLz0/n;I)LS/T0;

    .line 358
    .line 359
    .line 360
    move-result-object v2

    .line 361
    invoke-interface {v7}, Lz0/n;->J()V

    .line 362
    .line 363
    .line 364
    goto :goto_3

    .line 365
    :cond_a
    if-nez v12, :cond_b

    .line 366
    .line 367
    const v2, 0x58cc9bca

    .line 368
    .line 369
    .line 370
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    .line 371
    .line 372
    .line 373
    invoke-interface {v7}, Lz0/n;->J()V

    .line 374
    .line 375
    .line 376
    sget v2, Lx7/c;->b:F

    .line 377
    .line 378
    sget v3, Lx7/c;->a:F

    .line 379
    .line 380
    const/4 v5, 0x5

    .line 381
    invoke-static {v4, v2, v4, v3, v5}, LS/O0;->b(FFFFI)LS/T0;

    .line 382
    .line 383
    .line 384
    move-result-object v2

    .line 385
    goto :goto_3

    .line 386
    :cond_b
    const v2, 0x58d05947

    .line 387
    .line 388
    .line 389
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    .line 390
    .line 391
    .line 392
    sget-object v2, LSb/v;->a:LSb/v;

    .line 393
    .line 394
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    invoke-static {v4, v7, v5, v6}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    int-to-float v4, v3

    .line 402
    sget v6, Lx7/c;->a:F

    .line 403
    .line 404
    const/4 v5, 0x0

    .line 405
    const/4 v8, 0x5

    .line 406
    const/4 v3, 0x0

    .line 407
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/utils/ExtensionsKt;->e(LS/R0;FFFFLz0/n;I)LS/T0;

    .line 408
    .line 409
    .line 410
    move-result-object v2

    .line 411
    invoke-interface {v7}, Lz0/n;->J()V

    .line 412
    .line 413
    .line 414
    :goto_3
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 415
    .line 416
    const/high16 v4, 0x3f800000    # 1.0f

    .line 417
    .line 418
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 419
    .line 420
    .line 421
    move-result-object v3

    .line 422
    sget-object v4, LV0/a0;->a:LV0/a0$a;

    .line 423
    .line 424
    invoke-static {v3, v14, v15, v4}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    invoke-static {v3, v2}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 429
    .line 430
    .line 431
    move-result-object v2

    .line 432
    new-instance v12, LRb/A;

    .line 433
    .line 434
    const/4 v3, 0x2

    .line 435
    invoke-direct {v12, v11, v3}, LRb/A;-><init>(Ljava/lang/String;I)V

    .line 436
    .line 437
    .line 438
    const v3, -0x3f32c4b1

    .line 439
    .line 440
    .line 441
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 442
    .line 443
    .line 444
    iget-boolean v3, v1, LC7/a;->d:Z

    .line 445
    .line 446
    if-eqz v3, :cond_e

    .line 447
    .line 448
    const v3, -0x3f32bf5a

    .line 449
    .line 450
    .line 451
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 452
    .line 453
    .line 454
    iget-object v3, v0, Lx7/b;->d:LBa/f0;

    .line 455
    .line 456
    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v4

    .line 460
    invoke-interface {v7, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    move-result v5

    .line 464
    or-int/2addr v4, v5

    .line 465
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v5

    .line 469
    if-nez v4, :cond_c

    .line 470
    .line 471
    if-ne v5, v13, :cond_d

    .line 472
    .line 473
    :cond_c
    new-instance v5, LSa/Z;

    .line 474
    .line 475
    const/4 v4, 0x1

    .line 476
    invoke-direct {v5, v3, v1, v4}, LSa/Z;-><init>(Lai/f;Ljava/lang/Object;I)V

    .line 477
    .line 478
    .line 479
    invoke-interface {v7, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 480
    .line 481
    .line 482
    :cond_d
    check-cast v5, Loi/a;

    .line 483
    .line 484
    invoke-interface {v7}, Lz0/n;->J()V

    .line 485
    .line 486
    .line 487
    :goto_4
    move-object v13, v5

    .line 488
    goto :goto_5

    .line 489
    :cond_e
    const/4 v5, 0x0

    .line 490
    goto :goto_4

    .line 491
    :goto_5
    invoke-interface {v7}, Lz0/n;->J()V

    .line 492
    .line 493
    .line 494
    iget-object v14, v0, Lx7/b;->e:Lcom/apple/android/music/collection2/fragment/k;

    .line 495
    .line 496
    iget-object v15, v0, Lx7/b;->f:Lcom/apple/android/music/collection2/fragment/l;

    .line 497
    .line 498
    const/16 v19, 0x0

    .line 499
    .line 500
    const v20, 0x83cc

    .line 501
    .line 502
    .line 503
    iget-object v3, v1, LC7/a;->b:Ljava/lang/String;

    .line 504
    .line 505
    const/4 v4, 0x0

    .line 506
    move-object/from16 v17, v7

    .line 507
    .line 508
    const/4 v7, 0x0

    .line 509
    const/4 v8, 0x0

    .line 510
    move-object v11, v9

    .line 511
    const/4 v9, 0x0

    .line 512
    move-object v5, v10

    .line 513
    const/4 v10, 0x0

    .line 514
    move-object/from16 v6, v16

    .line 515
    .line 516
    const/16 v16, 0x0

    .line 517
    .line 518
    const/16 v18, 0x0

    .line 519
    .line 520
    invoke-static/range {v2 .. v20}, LSb/I4;->a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V

    .line 521
    .line 522
    .line 523
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 524
    .line 525
    return-object v0
.end method
