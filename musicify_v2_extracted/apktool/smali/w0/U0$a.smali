.class public final Lw0/U0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw0/U0;->d(LO0/i;ILoi/l;Lw0/F0;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field public final synthetic a:I

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lw0/y1;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LO0/i;


# direct methods
.method public constructor <init>(ILoi/l;LO0/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Loi/l<",
            "-",
            "Lw0/y1;",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lw0/U0$a;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lw0/U0$a;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/U0$a;->c:LO0/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    check-cast v5, Lz0/n;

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
    and-int/lit8 v2, v1, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eq v2, v3, :cond_0

    .line 20
    .line 21
    move v2, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_0
    and-int/2addr v1, v4

    .line 25
    invoke-interface {v5, v1, v2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_8

    .line 30
    .line 31
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 32
    .line 33
    iget v2, v0, Lw0/U0$a;->a:I

    .line 34
    .line 35
    const/high16 v3, 0x41a80000    # 21.0f

    .line 36
    .line 37
    const/high16 v4, 0x40400000    # 3.0f

    .line 38
    .line 39
    iget-object v6, v0, Lw0/U0$a;->b:Loi/l;

    .line 40
    .line 41
    if-nez v2, :cond_4

    .line 42
    .line 43
    const v2, -0x6092e1f

    .line 44
    .line 45
    .line 46
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 47
    .line 48
    .line 49
    sget-object v2, Lx0/b0;->b:Lb1/d;

    .line 50
    .line 51
    if-eqz v2, :cond_1

    .line 52
    .line 53
    goto/16 :goto_1

    .line 54
    .line 55
    :cond_1
    new-instance v7, Lb1/d$a;

    .line 56
    .line 57
    const/4 v15, 0x0

    .line 58
    const/16 v16, 0x0

    .line 59
    .line 60
    const-string v8, "Filled.Edit"

    .line 61
    .line 62
    const/high16 v9, 0x41c00000    # 24.0f

    .line 63
    .line 64
    const/high16 v10, 0x41c00000    # 24.0f

    .line 65
    .line 66
    const/high16 v11, 0x41c00000    # 24.0f

    .line 67
    .line 68
    const/high16 v12, 0x41c00000    # 24.0f

    .line 69
    .line 70
    const-wide/16 v13, 0x0

    .line 71
    .line 72
    const/16 v17, 0xe0

    .line 73
    .line 74
    invoke-direct/range {v7 .. v17}, Lb1/d$a;-><init>(Ljava/lang/String;FFFFJIZI)V

    .line 75
    .line 76
    .line 77
    sget v2, Lb1/l;->a:I

    .line 78
    .line 79
    new-instance v2, LV0/i0;

    .line 80
    .line 81
    sget-wide v8, LV0/y;->b:J

    .line 82
    .line 83
    invoke-direct {v2, v8, v9}, LV0/i0;-><init>(J)V

    .line 84
    .line 85
    .line 86
    new-instance v10, Lb1/e;

    .line 87
    .line 88
    invoke-direct {v10}, Lb1/e;-><init>()V

    .line 89
    .line 90
    .line 91
    const/high16 v8, 0x418a0000    # 17.25f

    .line 92
    .line 93
    invoke-virtual {v10, v4, v8}, Lb1/e;->f(FF)V

    .line 94
    .line 95
    .line 96
    iget-object v9, v10, Lb1/e;->a:Ljava/util/ArrayList;

    .line 97
    .line 98
    new-instance v11, Lb1/g$s;

    .line 99
    .line 100
    invoke-direct {v11, v3}, Lb1/g$s;-><init>(F)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    const/high16 v3, 0x40700000    # 3.75f

    .line 107
    .line 108
    invoke-virtual {v10, v3}, Lb1/e;->c(F)V

    .line 109
    .line 110
    .line 111
    const v11, 0x418e7ae1    # 17.81f

    .line 112
    .line 113
    .line 114
    const v12, 0x411f0a3d    # 9.94f

    .line 115
    .line 116
    .line 117
    invoke-virtual {v10, v11, v12}, Lb1/e;->d(FF)V

    .line 118
    .line 119
    .line 120
    const/high16 v11, -0x3f900000    # -3.75f

    .line 121
    .line 122
    invoke-virtual {v10, v11, v11}, Lb1/e;->e(FF)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v10, v4, v8}, Lb1/e;->d(FF)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v10}, Lb1/e;->a()V

    .line 129
    .line 130
    .line 131
    const v4, 0x41a5ae14    # 20.71f

    .line 132
    .line 133
    .line 134
    const v8, 0x40e147ae    # 7.04f

    .line 135
    .line 136
    .line 137
    invoke-virtual {v10, v4, v8}, Lb1/e;->f(FF)V

    .line 138
    .line 139
    .line 140
    const v13, 0x3ec7ae14    # 0.39f

    .line 141
    .line 142
    .line 143
    const v14, -0x407d70a4    # -1.02f

    .line 144
    .line 145
    .line 146
    const v11, 0x3ec7ae14    # 0.39f

    .line 147
    .line 148
    .line 149
    const v12, -0x413851ec    # -0.39f

    .line 150
    .line 151
    .line 152
    const/4 v15, 0x0

    .line 153
    const v16, -0x404b851f    # -1.41f

    .line 154
    .line 155
    .line 156
    invoke-virtual/range {v10 .. v16}, Lb1/e;->b(FFFFFF)V

    .line 157
    .line 158
    .line 159
    const v4, -0x3fea3d71    # -2.34f

    .line 160
    .line 161
    .line 162
    invoke-virtual {v10, v4, v4}, Lb1/e;->e(FF)V

    .line 163
    .line 164
    .line 165
    const v13, -0x407d70a4    # -1.02f

    .line 166
    .line 167
    .line 168
    const v14, -0x413851ec    # -0.39f

    .line 169
    .line 170
    .line 171
    const v11, -0x413851ec    # -0.39f

    .line 172
    .line 173
    .line 174
    const v15, -0x404b851f    # -1.41f

    .line 175
    .line 176
    .line 177
    const/16 v16, 0x0

    .line 178
    .line 179
    invoke-virtual/range {v10 .. v16}, Lb1/e;->b(FFFFFF)V

    .line 180
    .line 181
    .line 182
    const v4, -0x4015c28f    # -1.83f

    .line 183
    .line 184
    .line 185
    const v8, 0x3fea3d71    # 1.83f

    .line 186
    .line 187
    .line 188
    invoke-virtual {v10, v4, v8}, Lb1/e;->e(FF)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v10, v3, v3}, Lb1/e;->e(FF)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v10, v8, v4}, Lb1/e;->e(FF)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v10}, Lb1/e;->a()V

    .line 198
    .line 199
    .line 200
    invoke-static {v7, v9, v2}, Lb1/d$a;->a(Lb1/d$a;Ljava/util/ArrayList;LV0/i0;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v7}, Lb1/d$a;->b()Lb1/d;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    sput-object v2, Lx0/b0;->b:Lb1/d;

    .line 208
    .line 209
    :goto_1
    const v3, 0x7f14067d

    .line 210
    .line 211
    .line 212
    invoke-static {v5, v3}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    invoke-interface {v5, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v4

    .line 220
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    if-nez v4, :cond_2

    .line 225
    .line 226
    if-ne v7, v1, :cond_3

    .line 227
    .line 228
    :cond_2
    new-instance v7, LSa/p;

    .line 229
    .line 230
    const/16 v1, 0xb

    .line 231
    .line 232
    invoke-direct {v7, v6, v1}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 233
    .line 234
    .line 235
    invoke-interface {v5, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    :cond_3
    check-cast v7, Loi/a;

    .line 239
    .line 240
    move-object v1, v2

    .line 241
    move-object v2, v3

    .line 242
    iget-object v3, v0, Lw0/U0$a;->c:LO0/i;

    .line 243
    .line 244
    const/4 v4, 0x0

    .line 245
    const/4 v6, 0x0

    .line 246
    move-object v0, v7

    .line 247
    invoke-static/range {v0 .. v6}, Lw0/U0;->e(Loi/a;Lb1/d;Ljava/lang/String;LO0/i;ZLz0/n;I)V

    .line 248
    .line 249
    .line 250
    invoke-interface {v5}, Lz0/n;->J()V

    .line 251
    .line 252
    .line 253
    goto/16 :goto_3

    .line 254
    .line 255
    :cond_4
    const v2, -0x604a288

    .line 256
    .line 257
    .line 258
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 259
    .line 260
    .line 261
    sget-object v2, Lx0/b0;->c:Lb1/d;

    .line 262
    .line 263
    if-eqz v2, :cond_5

    .line 264
    .line 265
    goto/16 :goto_2

    .line 266
    .line 267
    :cond_5
    new-instance v7, Lb1/d$a;

    .line 268
    .line 269
    const/4 v15, 0x0

    .line 270
    const/16 v16, 0x0

    .line 271
    .line 272
    const-string v8, "Filled.DateRange"

    .line 273
    .line 274
    const/high16 v9, 0x41c00000    # 24.0f

    .line 275
    .line 276
    const/high16 v10, 0x41c00000    # 24.0f

    .line 277
    .line 278
    const/high16 v11, 0x41c00000    # 24.0f

    .line 279
    .line 280
    const/high16 v12, 0x41c00000    # 24.0f

    .line 281
    .line 282
    const-wide/16 v13, 0x0

    .line 283
    .line 284
    const/16 v17, 0xe0

    .line 285
    .line 286
    invoke-direct/range {v7 .. v17}, Lb1/d$a;-><init>(Ljava/lang/String;FFFFJIZI)V

    .line 287
    .line 288
    .line 289
    sget v2, Lb1/l;->a:I

    .line 290
    .line 291
    new-instance v2, LV0/i0;

    .line 292
    .line 293
    sget-wide v8, LV0/y;->b:J

    .line 294
    .line 295
    invoke-direct {v2, v8, v9}, LV0/i0;-><init>(J)V

    .line 296
    .line 297
    .line 298
    new-instance v10, Lb1/e;

    .line 299
    .line 300
    invoke-direct {v10}, Lb1/e;-><init>()V

    .line 301
    .line 302
    .line 303
    const/high16 v8, 0x41100000    # 9.0f

    .line 304
    .line 305
    const/high16 v9, 0x41300000    # 11.0f

    .line 306
    .line 307
    invoke-virtual {v10, v8, v9}, Lb1/e;->f(FF)V

    .line 308
    .line 309
    .line 310
    const/high16 v11, 0x40e00000    # 7.0f

    .line 311
    .line 312
    invoke-virtual {v10, v11, v9}, Lb1/e;->d(FF)V

    .line 313
    .line 314
    .line 315
    const/high16 v11, 0x40000000    # 2.0f

    .line 316
    .line 317
    invoke-virtual {v10, v11}, Lb1/e;->i(F)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v10, v11}, Lb1/e;->c(F)V

    .line 321
    .line 322
    .line 323
    const/high16 v12, -0x40000000    # -2.0f

    .line 324
    .line 325
    invoke-virtual {v10, v12}, Lb1/e;->i(F)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v10}, Lb1/e;->a()V

    .line 329
    .line 330
    .line 331
    const/high16 v13, 0x41500000    # 13.0f

    .line 332
    .line 333
    invoke-virtual {v10, v13, v9}, Lb1/e;->f(FF)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v10, v12}, Lb1/e;->c(F)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v10, v11}, Lb1/e;->i(F)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v10, v11}, Lb1/e;->c(F)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v10, v12}, Lb1/e;->i(F)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v10}, Lb1/e;->a()V

    .line 349
    .line 350
    .line 351
    const/high16 v13, 0x41880000    # 17.0f

    .line 352
    .line 353
    invoke-virtual {v10, v13, v9}, Lb1/e;->f(FF)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v10, v12}, Lb1/e;->c(F)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v10, v11}, Lb1/e;->i(F)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v10, v11}, Lb1/e;->c(F)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v10, v12}, Lb1/e;->i(F)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v10}, Lb1/e;->a()V

    .line 369
    .line 370
    .line 371
    const/high16 v13, 0x41980000    # 19.0f

    .line 372
    .line 373
    const/high16 v14, 0x40800000    # 4.0f

    .line 374
    .line 375
    invoke-virtual {v10, v13, v14}, Lb1/e;->f(FF)V

    .line 376
    .line 377
    .line 378
    const/high16 v15, -0x40800000    # -1.0f

    .line 379
    .line 380
    invoke-virtual {v10, v15}, Lb1/e;->c(F)V

    .line 381
    .line 382
    .line 383
    const/high16 v15, 0x41900000    # 18.0f

    .line 384
    .line 385
    invoke-virtual {v10, v15, v11}, Lb1/e;->d(FF)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v10, v12}, Lb1/e;->c(F)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v10, v11}, Lb1/e;->i(F)V

    .line 392
    .line 393
    .line 394
    const/high16 v12, 0x41000000    # 8.0f

    .line 395
    .line 396
    invoke-virtual {v10, v12, v14}, Lb1/e;->d(FF)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v10, v12, v11}, Lb1/e;->d(FF)V

    .line 400
    .line 401
    .line 402
    const/high16 v12, 0x40c00000    # 6.0f

    .line 403
    .line 404
    invoke-virtual {v10, v12, v11}, Lb1/e;->d(FF)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v10, v11}, Lb1/e;->i(F)V

    .line 408
    .line 409
    .line 410
    const/high16 v11, 0x40a00000    # 5.0f

    .line 411
    .line 412
    invoke-virtual {v10, v11, v14}, Lb1/e;->d(FF)V

    .line 413
    .line 414
    .line 415
    move v14, v13

    .line 416
    const v13, -0x400147ae    # -1.99f

    .line 417
    .line 418
    .line 419
    move v15, v14

    .line 420
    const v14, 0x3f666666    # 0.9f

    .line 421
    .line 422
    .line 423
    move/from16 v16, v11

    .line 424
    .line 425
    const v11, -0x4071eb85    # -1.11f

    .line 426
    .line 427
    .line 428
    move/from16 v17, v12

    .line 429
    .line 430
    const/4 v12, 0x0

    .line 431
    move/from16 v18, v15

    .line 432
    .line 433
    const v15, -0x400147ae    # -1.99f

    .line 434
    .line 435
    .line 436
    move/from16 v19, v16

    .line 437
    .line 438
    const/high16 v16, 0x40000000    # 2.0f

    .line 439
    .line 440
    move/from16 v8, v17

    .line 441
    .line 442
    move/from16 v9, v18

    .line 443
    .line 444
    invoke-virtual/range {v10 .. v16}, Lb1/e;->b(FFFFFF)V

    .line 445
    .line 446
    .line 447
    const/high16 v11, 0x41a00000    # 20.0f

    .line 448
    .line 449
    invoke-virtual {v10, v4, v11}, Lb1/e;->d(FF)V

    .line 450
    .line 451
    .line 452
    const v13, 0x3f63d70a    # 0.89f

    .line 453
    .line 454
    .line 455
    const/high16 v14, 0x40000000    # 2.0f

    .line 456
    .line 457
    move v4, v11

    .line 458
    const/4 v11, 0x0

    .line 459
    const v12, 0x3f8ccccd    # 1.1f

    .line 460
    .line 461
    .line 462
    const/high16 v15, 0x40000000    # 2.0f

    .line 463
    .line 464
    invoke-virtual/range {v10 .. v16}, Lb1/e;->b(FFFFFF)V

    .line 465
    .line 466
    .line 467
    const/high16 v11, 0x41600000    # 14.0f

    .line 468
    .line 469
    invoke-virtual {v10, v11}, Lb1/e;->c(F)V

    .line 470
    .line 471
    .line 472
    const/high16 v13, 0x40000000    # 2.0f

    .line 473
    .line 474
    const v14, -0x4099999a    # -0.9f

    .line 475
    .line 476
    .line 477
    move v12, v11

    .line 478
    const v11, 0x3f8ccccd    # 1.1f

    .line 479
    .line 480
    .line 481
    move v15, v12

    .line 482
    const/4 v12, 0x0

    .line 483
    move/from16 v16, v15

    .line 484
    .line 485
    const/high16 v15, 0x40000000    # 2.0f

    .line 486
    .line 487
    move/from16 v17, v16

    .line 488
    .line 489
    const/high16 v16, -0x40000000    # -2.0f

    .line 490
    .line 491
    invoke-virtual/range {v10 .. v16}, Lb1/e;->b(FFFFFF)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v10, v3, v8}, Lb1/e;->d(FF)V

    .line 495
    .line 496
    .line 497
    const v13, -0x4099999a    # -0.9f

    .line 498
    .line 499
    .line 500
    const/high16 v14, -0x40000000    # -2.0f

    .line 501
    .line 502
    const/4 v11, 0x0

    .line 503
    const v12, -0x40733333    # -1.1f

    .line 504
    .line 505
    .line 506
    const/high16 v15, -0x40000000    # -2.0f

    .line 507
    .line 508
    invoke-virtual/range {v10 .. v16}, Lb1/e;->b(FFFFFF)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v10}, Lb1/e;->a()V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v10, v9, v4}, Lb1/e;->f(FF)V

    .line 515
    .line 516
    .line 517
    const/high16 v3, 0x40a00000    # 5.0f

    .line 518
    .line 519
    invoke-virtual {v10, v3, v4}, Lb1/e;->d(FF)V

    .line 520
    .line 521
    .line 522
    const/high16 v4, 0x41100000    # 9.0f

    .line 523
    .line 524
    invoke-virtual {v10, v3, v4}, Lb1/e;->d(FF)V

    .line 525
    .line 526
    .line 527
    const/high16 v15, 0x41600000    # 14.0f

    .line 528
    .line 529
    invoke-virtual {v10, v15}, Lb1/e;->c(F)V

    .line 530
    .line 531
    .line 532
    const/high16 v3, 0x41300000    # 11.0f

    .line 533
    .line 534
    invoke-virtual {v10, v3}, Lb1/e;->i(F)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v10}, Lb1/e;->a()V

    .line 538
    .line 539
    .line 540
    iget-object v3, v10, Lb1/e;->a:Ljava/util/ArrayList;

    .line 541
    .line 542
    invoke-static {v7, v3, v2}, Lb1/d$a;->a(Lb1/d$a;Ljava/util/ArrayList;LV0/i0;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v7}, Lb1/d$a;->b()Lb1/d;

    .line 546
    .line 547
    .line 548
    move-result-object v2

    .line 549
    sput-object v2, Lx0/b0;->c:Lb1/d;

    .line 550
    .line 551
    :goto_2
    const v3, 0x7f14067b

    .line 552
    .line 553
    .line 554
    invoke-static {v5, v3}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v3

    .line 558
    invoke-interface {v5, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 559
    .line 560
    .line 561
    move-result v4

    .line 562
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v7

    .line 566
    if-nez v4, :cond_6

    .line 567
    .line 568
    if-ne v7, v1, :cond_7

    .line 569
    .line 570
    :cond_6
    new-instance v7, LCk/V;

    .line 571
    .line 572
    const/16 v1, 0x9

    .line 573
    .line 574
    invoke-direct {v7, v6, v1}, LCk/V;-><init>(Ljava/lang/Object;I)V

    .line 575
    .line 576
    .line 577
    invoke-interface {v5, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 578
    .line 579
    .line 580
    :cond_7
    check-cast v7, Loi/a;

    .line 581
    .line 582
    iget-object v0, v0, Lw0/U0$a;->c:LO0/i;

    .line 583
    .line 584
    const/4 v4, 0x0

    .line 585
    const/4 v6, 0x0

    .line 586
    move-object v1, v2

    .line 587
    move-object v2, v3

    .line 588
    move-object v3, v0

    .line 589
    move-object v0, v7

    .line 590
    invoke-static/range {v0 .. v6}, Lw0/U0;->e(Loi/a;Lb1/d;Ljava/lang/String;LO0/i;ZLz0/n;I)V

    .line 591
    .line 592
    .line 593
    invoke-interface {v5}, Lz0/n;->J()V

    .line 594
    .line 595
    .line 596
    goto :goto_3

    .line 597
    :cond_8
    invoke-interface {v5}, Lz0/n;->I()V

    .line 598
    .line 599
    .line 600
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 601
    .line 602
    return-object v0
.end method
