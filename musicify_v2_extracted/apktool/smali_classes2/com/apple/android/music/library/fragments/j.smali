.class public final Lcom/apple/android/music/library/fragments/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:[Ljava/lang/Integer;

.field public final synthetic b:LAa/l;

.field public final synthetic c:I


# direct methods
.method public constructor <init>([Ljava/lang/Integer;LAa/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/j;->a:[Ljava/lang/Integer;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/j;->b:LAa/l;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/library/fragments/j;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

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
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    move-object/from16 v8, p3

    .line 16
    .line 17
    check-cast v8, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v3, p4

    .line 20
    .line 21
    check-cast v3, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const-string v4, "$this$items"

    .line 28
    .line 29
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    and-int/lit8 v1, v3, 0x30

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    invoke-interface {v8, v2}, Lz0/n;->e(I)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    const/16 v1, 0x20

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/16 v1, 0x10

    .line 46
    .line 47
    :goto_0
    or-int/2addr v3, v1

    .line 48
    :cond_1
    and-int/lit16 v1, v3, 0x91

    .line 49
    .line 50
    const/16 v3, 0x90

    .line 51
    .line 52
    if-ne v1, v3, :cond_3

    .line 53
    .line 54
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-interface {v8}, Lz0/n;->I()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_c

    .line 65
    .line 66
    :cond_3
    :goto_1
    invoke-static {v8}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-eqz v1, :cond_10

    .line 71
    .line 72
    instance-of v3, v1, Landroidx/lifecycle/q;

    .line 73
    .line 74
    if-eqz v3, :cond_4

    .line 75
    .line 76
    move-object v3, v1

    .line 77
    check-cast v3, Landroidx/lifecycle/q;

    .line 78
    .line 79
    invoke-interface {v3}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    sget-object v3, Ls3/a$a;->b:Ls3/a$a;

    .line 85
    .line 86
    :goto_2
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 87
    .line 88
    const-class v5, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 89
    .line 90
    invoke-virtual {v4, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-static {v4, v1, v3, v8}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 99
    .line 100
    iget-object v3, v0, Lcom/apple/android/music/library/fragments/j;->a:[Ljava/lang/Integer;

    .line 101
    .line 102
    aget-object v2, v3, v2

    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 109
    .line 110
    const/high16 v12, 0x3f800000    # 1.0f

    .line 111
    .line 112
    invoke-static {v11, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    sget v4, Lcom/apple/android/music/ui/modal/H;->b:F

    .line 117
    .line 118
    invoke-static {v3, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object v13

    .line 122
    const v3, -0x1b1ec1fb

    .line 123
    .line 124
    .line 125
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 126
    .line 127
    .line 128
    iget-object v3, v0, Lcom/apple/android/music/library/fragments/j;->b:LAa/l;

    .line 129
    .line 130
    invoke-interface {v8, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    invoke-interface {v8, v2}, Lz0/n;->e(I)Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    or-int/2addr v4, v5

    .line 139
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    if-nez v4, :cond_5

    .line 144
    .line 145
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 146
    .line 147
    if-ne v5, v4, :cond_6

    .line 148
    .line 149
    :cond_5
    new-instance v5, Lcom/apple/android/music/library/fragments/i;

    .line 150
    .line 151
    invoke-direct {v5, v3, v2}, Lcom/apple/android/music/library/fragments/i;-><init>(LAa/l;I)V

    .line 152
    .line 153
    .line 154
    invoke-interface {v8, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_6
    move-object/from16 v17, v5

    .line 158
    .line 159
    check-cast v17, Loi/a;

    .line 160
    .line 161
    invoke-interface {v8}, Lz0/n;->J()V

    .line 162
    .line 163
    .line 164
    const/4 v15, 0x0

    .line 165
    const/16 v18, 0xf

    .line 166
    .line 167
    const/4 v14, 0x0

    .line 168
    const/16 v16, 0x0

    .line 169
    .line 170
    invoke-static/range {v13 .. v18}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    sget-object v4, LS/e;->a:LS/e$k;

    .line 175
    .line 176
    sget-object v5, LO0/c$a;->k:LO0/e$b;

    .line 177
    .line 178
    const/16 v6, 0x36

    .line 179
    .line 180
    invoke-static {v4, v5, v8, v6}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    invoke-interface {v8}, Lz0/n;->m()J

    .line 185
    .line 186
    .line 187
    move-result-wide v9

    .line 188
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    invoke-static {v3, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 201
    .line 202
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 206
    .line 207
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    const/4 v13, 0x0

    .line 212
    if-eqz v10, :cond_f

    .line 213
    .line 214
    invoke-interface {v8}, Lz0/n;->G()V

    .line 215
    .line 216
    .line 217
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 218
    .line 219
    .line 220
    move-result v10

    .line 221
    if-eqz v10, :cond_7

    .line 222
    .line 223
    invoke-interface {v8, v9}, Lz0/n;->H(Loi/a;)V

    .line 224
    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_7
    invoke-interface {v8}, Lz0/n;->r()V

    .line 228
    .line 229
    .line 230
    :goto_3
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 231
    .line 232
    invoke-static {v4, v9, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 233
    .line 234
    .line 235
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 236
    .line 237
    invoke-static {v7, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 238
    .line 239
    .line 240
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 245
    .line 246
    invoke-static {v8, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 247
    .line 248
    .line 249
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 250
    .line 251
    invoke-static {v8, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 252
    .line 253
    .line 254
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 255
    .line 256
    invoke-static {v3, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 257
    .line 258
    .line 259
    sget-object v3, Lp1/o0;->h:Lz0/E1;

    .line 260
    .line 261
    invoke-interface {v8, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    check-cast v3, LO1/c;

    .line 266
    .line 267
    invoke-interface {v3}, LO1/c;->y1()F

    .line 268
    .line 269
    .line 270
    move-result v3

    .line 271
    const/16 v14, 0x64

    .line 272
    .line 273
    if-ne v2, v14, :cond_9

    .line 274
    .line 275
    const v4, 0x282c6119

    .line 276
    .line 277
    .line 278
    invoke-interface {v8, v4}, Lz0/n;->P(I)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getAllItemsMenuItemTitle()Ljava/lang/Integer;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    if-nez v4, :cond_8

    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_8
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 289
    .line 290
    .line 291
    move-result v4

    .line 292
    invoke-static {v8, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v13

    .line 296
    :goto_4
    invoke-interface {v8}, Lz0/n;->J()V

    .line 297
    .line 298
    .line 299
    :goto_5
    move-object v4, v13

    .line 300
    goto :goto_6

    .line 301
    :cond_9
    const v4, 0x282e23cf

    .line 302
    .line 303
    .line 304
    const v5, 0x7f1405f2

    .line 305
    .line 306
    .line 307
    invoke-static {v8, v4, v5, v8}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v13

    .line 311
    goto :goto_5

    .line 312
    :goto_6
    iget v0, v0, Lcom/apple/android/music/library/fragments/j;->c:I

    .line 313
    .line 314
    const/4 v13, 0x0

    .line 315
    if-ne v0, v2, :cond_a

    .line 316
    .line 317
    const/4 v0, 0x1

    .line 318
    goto :goto_7

    .line 319
    :cond_a
    move v0, v13

    .line 320
    :goto_7
    sget v5, Lcom/apple/android/music/ui/modal/H;->g:F

    .line 321
    .line 322
    mul-float v15, v5, v3

    .line 323
    .line 324
    invoke-static {v11, v15}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 325
    .line 326
    .line 327
    move-result-object v16

    .line 328
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 329
    .line 330
    invoke-interface {v8, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v5

    .line 334
    check-cast v5, Lbc/l;

    .line 335
    .line 336
    iget v5, v5, Lbc/l;->g:F

    .line 337
    .line 338
    const/16 v17, 0x0

    .line 339
    .line 340
    const/16 v21, 0xb

    .line 341
    .line 342
    const/16 v18, 0x0

    .line 343
    .line 344
    const/16 v20, 0x0

    .line 345
    .line 346
    move/from16 v19, v5

    .line 347
    .line 348
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 349
    .line 350
    .line 351
    move-result-object v5

    .line 352
    const v7, 0x7f0804c9

    .line 353
    .line 354
    .line 355
    invoke-static {v7, v8, v6}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 356
    .line 357
    .line 358
    move-result-object v6

    .line 359
    const v7, -0xf380aff

    .line 360
    .line 361
    .line 362
    invoke-interface {v8, v7}, Lz0/n;->P(I)V

    .line 363
    .line 364
    .line 365
    if-eqz v0, :cond_b

    .line 366
    .line 367
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 368
    .line 369
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    check-cast v0, Lbc/a;

    .line 374
    .line 375
    iget-wide v9, v0, Lbc/a;->z:J

    .line 376
    .line 377
    goto :goto_8

    .line 378
    :cond_b
    sget-wide v9, LV0/y;->h:J

    .line 379
    .line 380
    :goto_8
    invoke-interface {v8}, Lz0/n;->J()V

    .line 381
    .line 382
    .line 383
    move-object v0, v3

    .line 384
    move-object v3, v6

    .line 385
    move-wide v6, v9

    .line 386
    const/4 v9, 0x0

    .line 387
    const/4 v10, 0x0

    .line 388
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 389
    .line 390
    .line 391
    invoke-static {v11, v15}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 392
    .line 393
    .line 394
    move-result-object v16

    .line 395
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    check-cast v0, Lbc/l;

    .line 400
    .line 401
    iget v0, v0, Lbc/l;->g:F

    .line 402
    .line 403
    const/16 v17, 0x0

    .line 404
    .line 405
    const/16 v21, 0xb

    .line 406
    .line 407
    const/16 v18, 0x0

    .line 408
    .line 409
    const/16 v20, 0x0

    .line 410
    .line 411
    move/from16 v19, v0

    .line 412
    .line 413
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 414
    .line 415
    .line 416
    move-result-object v5

    .line 417
    if-ne v2, v14, :cond_c

    .line 418
    .line 419
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getAllItemsMenuItemIcon()I

    .line 420
    .line 421
    .line 422
    move-result v0

    .line 423
    goto :goto_9

    .line 424
    :cond_c
    const v0, 0x7f080674

    .line 425
    .line 426
    .line 427
    :goto_9
    const/4 v1, 0x6

    .line 428
    invoke-static {v0, v8, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 429
    .line 430
    .line 431
    move-result-object v3

    .line 432
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 433
    .line 434
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v1

    .line 438
    check-cast v1, Lbc/a;

    .line 439
    .line 440
    iget-wide v6, v1, Lbc/a;->z:J

    .line 441
    .line 442
    const/4 v9, 0x0

    .line 443
    const/4 v10, 0x0

    .line 444
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 445
    .line 446
    .line 447
    float-to-double v1, v12

    .line 448
    const-wide/16 v5, 0x0

    .line 449
    .line 450
    cmpl-double v1, v1, v5

    .line 451
    .line 452
    if-lez v1, :cond_d

    .line 453
    .line 454
    :goto_a
    move-object v1, v4

    .line 455
    goto :goto_b

    .line 456
    :cond_d
    const-string v1, "invalid weight; must be greater than zero"

    .line 457
    .line 458
    invoke-static {v1}, LT/a;->a(Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    goto :goto_a

    .line 462
    :goto_b
    new-instance v4, LS/x0;

    .line 463
    .line 464
    invoke-direct {v4, v12, v13}, LS/x0;-><init>(FZ)V

    .line 465
    .line 466
    .line 467
    if-nez v1, :cond_e

    .line 468
    .line 469
    const-string v1, ""

    .line 470
    .line 471
    :cond_e
    move-object v3, v1

    .line 472
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 473
    .line 474
    invoke-interface {v8, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v1

    .line 478
    check-cast v1, Lbc/g;

    .line 479
    .line 480
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 481
    .line 482
    invoke-virtual {v1, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 483
    .line 484
    .line 485
    move-result-object v23

    .line 486
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    check-cast v0, Lbc/a;

    .line 491
    .line 492
    iget-wide v5, v0, Lbc/a;->z:J

    .line 493
    .line 494
    const/16 v26, 0x0

    .line 495
    .line 496
    const v27, 0x1fff8

    .line 497
    .line 498
    .line 499
    move-object/from16 v24, v8

    .line 500
    .line 501
    const-wide/16 v7, 0x0

    .line 502
    .line 503
    const/4 v9, 0x0

    .line 504
    const/4 v10, 0x0

    .line 505
    const/4 v11, 0x0

    .line 506
    const-wide/16 v12, 0x0

    .line 507
    .line 508
    const/4 v14, 0x0

    .line 509
    const/4 v15, 0x0

    .line 510
    const-wide/16 v16, 0x0

    .line 511
    .line 512
    const/16 v18, 0x0

    .line 513
    .line 514
    const/16 v19, 0x0

    .line 515
    .line 516
    const/16 v20, 0x0

    .line 517
    .line 518
    const/16 v21, 0x0

    .line 519
    .line 520
    const/16 v22, 0x0

    .line 521
    .line 522
    const/16 v25, 0x0

    .line 523
    .line 524
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 525
    .line 526
    .line 527
    move-object/from16 v8, v24

    .line 528
    .line 529
    invoke-interface {v8}, Lz0/n;->u()V

    .line 530
    .line 531
    .line 532
    :goto_c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 533
    .line 534
    return-object v0

    .line 535
    :cond_f
    invoke-static {}, LNj/K;->g()V

    .line 536
    .line 537
    .line 538
    throw v13

    .line 539
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 540
    .line 541
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 542
    .line 543
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 544
    .line 545
    .line 546
    throw v0
.end method
