.class public final Lcom/apple/android/music/player2/r;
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
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lcom/apple/android/music/player2/l0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/r;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/r;->b:Loi/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 39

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
    goto/16 :goto_15

    .line 65
    .line 66
    :cond_3
    :goto_1
    iget-object v1, v0, Lcom/apple/android/music/player2/r;->a:Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Lcom/apple/android/music/player2/p;

    .line 73
    .line 74
    sget-object v2, Lp1/o0;->h:Lz0/E1;

    .line 75
    .line 76
    invoke-interface {v8, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, LO1/c;

    .line 81
    .line 82
    invoke-interface {v2}, LO1/c;->y1()F

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 87
    .line 88
    const/high16 v12, 0x3f800000    # 1.0f

    .line 89
    .line 90
    invoke-static {v11, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    const/4 v13, 0x0

    .line 95
    const/4 v14, 0x3

    .line 96
    invoke-static {v3, v13, v14}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 97
    .line 98
    .line 99
    move-result-object v15

    .line 100
    const v3, 0x794544c3

    .line 101
    .line 102
    .line 103
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 104
    .line 105
    .line 106
    iget-object v0, v0, Lcom/apple/android/music/player2/r;->b:Loi/p;

    .line 107
    .line 108
    invoke-interface {v8, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    invoke-interface {v8, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    or-int/2addr v3, v4

    .line 117
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    if-nez v3, :cond_4

    .line 122
    .line 123
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 124
    .line 125
    if-ne v4, v3, :cond_5

    .line 126
    .line 127
    :cond_4
    new-instance v4, LGj/m;

    .line 128
    .line 129
    const/4 v3, 0x4

    .line 130
    invoke-direct {v4, v0, v3, v1}, LGj/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-interface {v8, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    move-object/from16 v19, v4

    .line 137
    .line 138
    check-cast v19, Loi/a;

    .line 139
    .line 140
    invoke-interface {v8}, Lz0/n;->J()V

    .line 141
    .line 142
    .line 143
    const/16 v17, 0x0

    .line 144
    .line 145
    const/16 v20, 0xf

    .line 146
    .line 147
    const/16 v16, 0x0

    .line 148
    .line 149
    const/16 v18, 0x0

    .line 150
    .line 151
    invoke-static/range {v15 .. v20}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    sget-object v3, LS/e;->a:LS/e$k;

    .line 156
    .line 157
    sget-object v4, LO0/c$a;->k:LO0/e$b;

    .line 158
    .line 159
    const/16 v15, 0x36

    .line 160
    .line 161
    invoke-static {v3, v4, v8, v15}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-interface {v8}, Lz0/n;->m()J

    .line 166
    .line 167
    .line 168
    move-result-wide v4

    .line 169
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    invoke-static {v0, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 182
    .line 183
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 187
    .line 188
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    if-eqz v7, :cond_20

    .line 193
    .line 194
    invoke-interface {v8}, Lz0/n;->G()V

    .line 195
    .line 196
    .line 197
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    if-eqz v7, :cond_6

    .line 202
    .line 203
    invoke-interface {v8, v6}, Lz0/n;->H(Loi/a;)V

    .line 204
    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_6
    invoke-interface {v8}, Lz0/n;->r()V

    .line 208
    .line 209
    .line 210
    :goto_2
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 211
    .line 212
    invoke-static {v3, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 213
    .line 214
    .line 215
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 216
    .line 217
    invoke-static {v5, v3, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 218
    .line 219
    .line 220
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 225
    .line 226
    invoke-static {v8, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 227
    .line 228
    .line 229
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 230
    .line 231
    invoke-static {v8, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 232
    .line 233
    .line 234
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 235
    .line 236
    invoke-static {v0, v9, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v1}, Lcom/apple/android/music/player2/p;->getTitle()I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    invoke-static {v8, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    sget v10, Lcom/apple/android/music/ui/modal/H;->g:F

    .line 248
    .line 249
    mul-float/2addr v10, v2

    .line 250
    invoke-static {v11, v10}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 251
    .line 252
    .line 253
    move-result-object v16

    .line 254
    sget-object v10, LRb/n;->c:Lz0/E1;

    .line 255
    .line 256
    invoke-interface {v8, v10}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v17

    .line 260
    move-object/from16 v13, v17

    .line 261
    .line 262
    check-cast v13, Lbc/l;

    .line 263
    .line 264
    iget v13, v13, Lbc/l;->g:F

    .line 265
    .line 266
    const/16 v17, 0x0

    .line 267
    .line 268
    const/16 v21, 0xb

    .line 269
    .line 270
    const/16 v18, 0x0

    .line 271
    .line 272
    const/16 v20, 0x0

    .line 273
    .line 274
    move/from16 v19, v13

    .line 275
    .line 276
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 277
    .line 278
    .line 279
    move-result-object v13

    .line 280
    const v14, 0x7f0804c9

    .line 281
    .line 282
    .line 283
    invoke-static {v14, v8, v15}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 284
    .line 285
    .line 286
    move-result-object v14

    .line 287
    const v15, 0x367ad70c

    .line 288
    .line 289
    .line 290
    invoke-interface {v8, v15}, Lz0/n;->P(I)V

    .line 291
    .line 292
    .line 293
    const v15, 0x4fb9a0ad

    .line 294
    .line 295
    .line 296
    invoke-interface {v8, v15}, Lz0/n;->P(I)V

    .line 297
    .line 298
    .line 299
    invoke-static {v8}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 300
    .line 301
    .line 302
    move-result-object v15

    .line 303
    move-object/from16 p3, v11

    .line 304
    .line 305
    const-string v11, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 306
    .line 307
    if-eqz v15, :cond_1f

    .line 308
    .line 309
    instance-of v12, v15, Landroidx/lifecycle/q;

    .line 310
    .line 311
    if-eqz v12, :cond_7

    .line 312
    .line 313
    move-object v12, v15

    .line 314
    check-cast v12, Landroidx/lifecycle/q;

    .line 315
    .line 316
    invoke-interface {v12}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 317
    .line 318
    .line 319
    move-result-object v12

    .line 320
    :goto_3
    move-object/from16 v16, v11

    .line 321
    .line 322
    goto :goto_4

    .line 323
    :cond_7
    sget-object v12, Ls3/a$a;->b:Ls3/a$a;

    .line 324
    .line 325
    goto :goto_3

    .line 326
    :goto_4
    sget-object v11, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 327
    .line 328
    move-object/from16 v17, v13

    .line 329
    .line 330
    const-class v13, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 331
    .line 332
    move-object/from16 v18, v0

    .line 333
    .line 334
    invoke-virtual {v11, v13}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-static {v0, v15, v12, v8}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    check-cast v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 343
    .line 344
    invoke-virtual {v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSelectedSubtitleTrack()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    if-eqz v0, :cond_8

    .line 349
    .line 350
    const/4 v0, 0x1

    .line 351
    goto :goto_5

    .line 352
    :cond_8
    const/4 v0, 0x0

    .line 353
    :goto_5
    sget-object v15, Lcom/apple/android/music/player2/p;->ON:Lcom/apple/android/music/player2/p;

    .line 354
    .line 355
    if-ne v1, v15, :cond_9

    .line 356
    .line 357
    goto :goto_6

    .line 358
    :cond_9
    sget-object v15, Lcom/apple/android/music/player2/p;->OFF:Lcom/apple/android/music/player2/p;

    .line 359
    .line 360
    if-ne v1, v15, :cond_a

    .line 361
    .line 362
    if-nez v0, :cond_a

    .line 363
    .line 364
    const/4 v0, 0x1

    .line 365
    goto :goto_6

    .line 366
    :cond_a
    const/4 v0, 0x0

    .line 367
    :goto_6
    invoke-interface {v8}, Lz0/n;->J()V

    .line 368
    .line 369
    .line 370
    if-eqz v0, :cond_b

    .line 371
    .line 372
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 373
    .line 374
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    check-cast v0, Lbc/a;

    .line 379
    .line 380
    move-object v15, v13

    .line 381
    iget-wide v12, v0, Lbc/a;->z:J

    .line 382
    .line 383
    goto :goto_7

    .line 384
    :cond_b
    move-object v15, v13

    .line 385
    sget-wide v12, LV0/y;->h:J

    .line 386
    .line 387
    :goto_7
    invoke-interface {v8}, Lz0/n;->J()V

    .line 388
    .line 389
    .line 390
    move-object v0, v9

    .line 391
    const/4 v9, 0x0

    .line 392
    move-object/from16 v21, v10

    .line 393
    .line 394
    const/4 v10, 0x0

    .line 395
    move-object/from16 v28, v1

    .line 396
    .line 397
    move/from16 v29, v2

    .line 398
    .line 399
    move-object v1, v4

    .line 400
    move-object/from16 v4, v18

    .line 401
    .line 402
    move-object/from16 v30, v21

    .line 403
    .line 404
    move-object v2, v0

    .line 405
    move-object v0, v6

    .line 406
    move-wide/from16 v37, v12

    .line 407
    .line 408
    move-object v13, v3

    .line 409
    move-object v12, v7

    .line 410
    move-wide/from16 v6, v37

    .line 411
    .line 412
    move-object v3, v14

    .line 413
    move-object v14, v5

    .line 414
    move-object/from16 v5, v17

    .line 415
    .line 416
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 417
    .line 418
    .line 419
    const/high16 v3, 0x3f800000    # 1.0f

    .line 420
    .line 421
    float-to-double v4, v3

    .line 422
    const-wide/16 v6, 0x0

    .line 423
    .line 424
    cmpl-double v4, v4, v6

    .line 425
    .line 426
    if-lez v4, :cond_c

    .line 427
    .line 428
    goto :goto_8

    .line 429
    :cond_c
    const-string v4, "invalid weight; must be greater than zero"

    .line 430
    .line 431
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    :goto_8
    new-instance v4, LS/x0;

    .line 435
    .line 436
    const/4 v5, 0x1

    .line 437
    invoke-direct {v4, v3, v5}, LS/x0;-><init>(FZ)V

    .line 438
    .line 439
    .line 440
    const/4 v3, 0x0

    .line 441
    const/4 v6, 0x3

    .line 442
    invoke-static {v4, v3, v6}, LH/W;->a(LO0/i;LI/l0;I)LO0/i;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    sget-object v6, LO0/c$a;->d:LO0/e;

    .line 447
    .line 448
    const/4 v7, 0x2

    .line 449
    invoke-static {v4, v6, v7}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 450
    .line 451
    .line 452
    move-result-object v4

    .line 453
    int-to-float v6, v7

    .line 454
    invoke-static {v6}, LS/e;->g(F)LS/e$j;

    .line 455
    .line 456
    .line 457
    move-result-object v6

    .line 458
    sget-object v9, LO0/c$a;->m:LO0/e$a;

    .line 459
    .line 460
    const/4 v10, 0x6

    .line 461
    invoke-static {v6, v9, v8, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 462
    .line 463
    .line 464
    move-result-object v6

    .line 465
    invoke-interface {v8}, Lz0/n;->m()J

    .line 466
    .line 467
    .line 468
    move-result-wide v9

    .line 469
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 470
    .line 471
    .line 472
    move-result v9

    .line 473
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 474
    .line 475
    .line 476
    move-result-object v10

    .line 477
    invoke-static {v4, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 478
    .line 479
    .line 480
    move-result-object v4

    .line 481
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 482
    .line 483
    .line 484
    move-result-object v17

    .line 485
    if-eqz v17, :cond_1e

    .line 486
    .line 487
    invoke-interface {v8}, Lz0/n;->G()V

    .line 488
    .line 489
    .line 490
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 491
    .line 492
    .line 493
    move-result v17

    .line 494
    if-eqz v17, :cond_d

    .line 495
    .line 496
    invoke-interface {v8, v0}, Lz0/n;->H(Loi/a;)V

    .line 497
    .line 498
    .line 499
    goto :goto_9

    .line 500
    :cond_d
    invoke-interface {v8}, Lz0/n;->r()V

    .line 501
    .line 502
    .line 503
    :goto_9
    invoke-static {v6, v12, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 504
    .line 505
    .line 506
    invoke-static {v10, v13, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 507
    .line 508
    .line 509
    invoke-static {v9, v8, v14, v8, v1}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 510
    .line 511
    .line 512
    invoke-static {v4, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 513
    .line 514
    .line 515
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 516
    .line 517
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    check-cast v1, Lbc/g;

    .line 522
    .line 523
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 524
    .line 525
    invoke-virtual {v1, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 526
    .line 527
    .line 528
    move-result-object v23

    .line 529
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 530
    .line 531
    invoke-interface {v8, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    check-cast v2, Lbc/a;

    .line 536
    .line 537
    iget-wide v9, v2, Lbc/a;->z:J

    .line 538
    .line 539
    const/16 v26, 0x180

    .line 540
    .line 541
    const v27, 0x1effa

    .line 542
    .line 543
    .line 544
    const/4 v4, 0x0

    .line 545
    move v2, v7

    .line 546
    move-object/from16 v24, v8

    .line 547
    .line 548
    const-wide/16 v7, 0x0

    .line 549
    .line 550
    move/from16 v20, v5

    .line 551
    .line 552
    move-wide v5, v9

    .line 553
    const/4 v9, 0x0

    .line 554
    const/4 v10, 0x0

    .line 555
    move-object v12, v11

    .line 556
    const/4 v11, 0x0

    .line 557
    move-object v14, v12

    .line 558
    const-wide/16 v12, 0x0

    .line 559
    .line 560
    move-object/from16 v17, v14

    .line 561
    .line 562
    const/4 v14, 0x0

    .line 563
    move-object/from16 v21, v15

    .line 564
    .line 565
    const/4 v15, 0x0

    .line 566
    move-object/from16 v22, v16

    .line 567
    .line 568
    move-object/from16 v25, v17

    .line 569
    .line 570
    const-wide/16 v16, 0x0

    .line 571
    .line 572
    move-object/from16 v31, v3

    .line 573
    .line 574
    move-object/from16 v3, v18

    .line 575
    .line 576
    const/16 v18, 0x2

    .line 577
    .line 578
    const/16 v32, 0x0

    .line 579
    .line 580
    const/16 v19, 0x0

    .line 581
    .line 582
    move/from16 v33, v20

    .line 583
    .line 584
    const/16 v20, 0x0

    .line 585
    .line 586
    move-object/from16 v34, v21

    .line 587
    .line 588
    const/16 v21, 0x0

    .line 589
    .line 590
    move-object/from16 v35, v22

    .line 591
    .line 592
    const/16 v22, 0x0

    .line 593
    .line 594
    move-object/from16 v36, v25

    .line 595
    .line 596
    const/16 v25, 0x0

    .line 597
    .line 598
    move-object/from16 p4, v0

    .line 599
    .line 600
    move-object/from16 p2, v1

    .line 601
    .line 602
    move/from16 v2, v33

    .line 603
    .line 604
    move-object/from16 v0, v34

    .line 605
    .line 606
    move-object/from16 v1, v36

    .line 607
    .line 608
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 609
    .line 610
    .line 611
    move-object/from16 v8, v24

    .line 612
    .line 613
    const v3, -0x50fa9e9d

    .line 614
    .line 615
    .line 616
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 617
    .line 618
    .line 619
    sget-object v3, Lcom/apple/android/music/player2/q;->a:[I

    .line 620
    .line 621
    invoke-virtual/range {v28 .. v28}, Ljava/lang/Enum;->ordinal()I

    .line 622
    .line 623
    .line 624
    move-result v4

    .line 625
    aget v3, v3, v4

    .line 626
    .line 627
    if-eq v3, v2, :cond_17

    .line 628
    .line 629
    const/4 v2, 0x2

    .line 630
    if-eq v3, v2, :cond_e

    .line 631
    .line 632
    const v0, -0x2d04071a

    .line 633
    .line 634
    .line 635
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 636
    .line 637
    .line 638
    invoke-interface {v8}, Lz0/n;->J()V

    .line 639
    .line 640
    .line 641
    const/4 v3, 0x0

    .line 642
    goto/16 :goto_11

    .line 643
    .line 644
    :cond_e
    const v2, -0x2d211929

    .line 645
    .line 646
    .line 647
    invoke-interface {v8, v2}, Lz0/n;->P(I)V

    .line 648
    .line 649
    .line 650
    invoke-static {v8}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 651
    .line 652
    .line 653
    move-result-object v2

    .line 654
    if-eqz v2, :cond_16

    .line 655
    .line 656
    instance-of v3, v2, Landroidx/lifecycle/q;

    .line 657
    .line 658
    if-eqz v3, :cond_f

    .line 659
    .line 660
    move-object v3, v2

    .line 661
    check-cast v3, Landroidx/lifecycle/q;

    .line 662
    .line 663
    invoke-interface {v3}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 664
    .line 665
    .line 666
    move-result-object v3

    .line 667
    goto :goto_a

    .line 668
    :cond_f
    sget-object v3, Ls3/a$a;->b:Ls3/a$a;

    .line 669
    .line 670
    :goto_a
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    invoke-static {v0, v2, v3, v8}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 675
    .line 676
    .line 677
    move-result-object v0

    .line 678
    check-cast v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 679
    .line 680
    invoke-virtual {v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSelectedSubtitleStyle()LQj/x0;

    .line 681
    .line 682
    .line 683
    move-result-object v0

    .line 684
    invoke-static {v0, v8}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 685
    .line 686
    .line 687
    move-result-object v0

    .line 688
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 689
    .line 690
    .line 691
    move-result-object v0

    .line 692
    check-cast v0, Lcom/apple/android/music/player2/a;

    .line 693
    .line 694
    if-eqz v0, :cond_15

    .line 695
    .line 696
    invoke-virtual {v0}, Lcom/apple/android/music/player2/a;->a()Z

    .line 697
    .line 698
    .line 699
    move-result v1

    .line 700
    if-eqz v1, :cond_10

    .line 701
    .line 702
    goto/16 :goto_c

    .line 703
    .line 704
    :cond_10
    const/4 v1, -0x1

    .line 705
    const/high16 v2, -0x1000000

    .line 706
    .line 707
    iget v3, v0, Lcom/apple/android/music/player2/a;->c:I

    .line 708
    .line 709
    iget v4, v0, Lcom/apple/android/music/player2/a;->a:I

    .line 710
    .line 711
    iget-boolean v5, v0, Lcom/apple/android/music/player2/a;->d:Z

    .line 712
    .line 713
    iget-boolean v0, v0, Lcom/apple/android/music/player2/a;->b:Z

    .line 714
    .line 715
    if-eqz v0, :cond_11

    .line 716
    .line 717
    if-eqz v5, :cond_11

    .line 718
    .line 719
    if-ne v4, v1, :cond_11

    .line 720
    .line 721
    if-ne v3, v2, :cond_11

    .line 722
    .line 723
    const v0, -0x2d18eca9

    .line 724
    .line 725
    .line 726
    const v1, 0x7f140bd6

    .line 727
    .line 728
    .line 729
    invoke-static {v8, v0, v1, v8}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v0

    .line 733
    :goto_b
    move-object v13, v0

    .line 734
    goto :goto_d

    .line 735
    :cond_11
    if-eqz v0, :cond_12

    .line 736
    .line 737
    if-eqz v5, :cond_12

    .line 738
    .line 739
    if-ne v4, v2, :cond_12

    .line 740
    .line 741
    if-ne v3, v1, :cond_12

    .line 742
    .line 743
    const v0, -0x2d1356c9

    .line 744
    .line 745
    .line 746
    const v1, 0x7f140bd1

    .line 747
    .line 748
    .line 749
    invoke-static {v8, v0, v1, v8}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    move-result-object v0

    .line 753
    goto :goto_b

    .line 754
    :cond_12
    const/16 v1, -0x100

    .line 755
    .line 756
    if-eqz v0, :cond_13

    .line 757
    .line 758
    if-eqz v5, :cond_13

    .line 759
    .line 760
    if-ne v4, v1, :cond_13

    .line 761
    .line 762
    if-ne v3, v2, :cond_13

    .line 763
    .line 764
    const v0, -0x2d0dbcea

    .line 765
    .line 766
    .line 767
    const v1, 0x7f140bd7

    .line 768
    .line 769
    .line 770
    invoke-static {v8, v0, v1, v8}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 771
    .line 772
    .line 773
    move-result-object v0

    .line 774
    goto :goto_b

    .line 775
    :cond_13
    if-eqz v0, :cond_14

    .line 776
    .line 777
    if-eqz v5, :cond_14

    .line 778
    .line 779
    if-ne v4, v1, :cond_14

    .line 780
    .line 781
    const v0, -0xffff01

    .line 782
    .line 783
    .line 784
    if-ne v3, v0, :cond_14

    .line 785
    .line 786
    const v0, -0x2d082349

    .line 787
    .line 788
    .line 789
    const v1, 0x7f140bd8

    .line 790
    .line 791
    .line 792
    invoke-static {v8, v0, v1, v8}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v0

    .line 796
    goto :goto_b

    .line 797
    :cond_14
    const v0, -0x2d0620e1

    .line 798
    .line 799
    .line 800
    const v1, 0x7f140bd2

    .line 801
    .line 802
    .line 803
    invoke-static {v8, v0, v1, v8}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 804
    .line 805
    .line 806
    move-result-object v0

    .line 807
    goto :goto_b

    .line 808
    :cond_15
    :goto_c
    const v0, -0x2d1e6842

    .line 809
    .line 810
    .line 811
    const v1, 0x7f140bd3

    .line 812
    .line 813
    .line 814
    invoke-static {v8, v0, v1, v8}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 815
    .line 816
    .line 817
    move-result-object v0

    .line 818
    goto :goto_b

    .line 819
    :goto_d
    invoke-interface {v8}, Lz0/n;->J()V

    .line 820
    .line 821
    .line 822
    :goto_e
    move-object v3, v13

    .line 823
    goto :goto_11

    .line 824
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 825
    .line 826
    move-object/from16 v2, v35

    .line 827
    .line 828
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 829
    .line 830
    .line 831
    throw v0

    .line 832
    :cond_17
    move-object/from16 v2, v35

    .line 833
    .line 834
    const v3, -0x2d2481a4

    .line 835
    .line 836
    .line 837
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 838
    .line 839
    .line 840
    invoke-static {v8}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 841
    .line 842
    .line 843
    move-result-object v3

    .line 844
    if-eqz v3, :cond_1d

    .line 845
    .line 846
    instance-of v2, v3, Landroidx/lifecycle/q;

    .line 847
    .line 848
    if-eqz v2, :cond_18

    .line 849
    .line 850
    move-object v2, v3

    .line 851
    check-cast v2, Landroidx/lifecycle/q;

    .line 852
    .line 853
    invoke-interface {v2}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 854
    .line 855
    .line 856
    move-result-object v2

    .line 857
    goto :goto_f

    .line 858
    :cond_18
    sget-object v2, Ls3/a$a;->b:Ls3/a$a;

    .line 859
    .line 860
    :goto_f
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    invoke-static {v0, v3, v2, v8}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 865
    .line 866
    .line 867
    move-result-object v0

    .line 868
    check-cast v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 869
    .line 870
    invoke-virtual {v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSelectedSubtitleTrack()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 871
    .line 872
    .line 873
    move-result-object v0

    .line 874
    if-eqz v0, :cond_19

    .line 875
    .line 876
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getDisplayName()Ljava/lang/String;

    .line 877
    .line 878
    .line 879
    move-result-object v13

    .line 880
    goto :goto_10

    .line 881
    :cond_19
    const/4 v13, 0x0

    .line 882
    :goto_10
    invoke-interface {v8}, Lz0/n;->J()V

    .line 883
    .line 884
    .line 885
    goto :goto_e

    .line 886
    :goto_11
    invoke-interface {v8}, Lz0/n;->J()V

    .line 887
    .line 888
    .line 889
    const v0, -0x60b27c98

    .line 890
    .line 891
    .line 892
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 893
    .line 894
    .line 895
    if-nez v3, :cond_1a

    .line 896
    .line 897
    move-object/from16 v0, p2

    .line 898
    .line 899
    goto :goto_12

    .line 900
    :cond_1a
    move-object/from16 v0, p4

    .line 901
    .line 902
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 903
    .line 904
    .line 905
    move-result-object v0

    .line 906
    check-cast v0, Lbc/g;

    .line 907
    .line 908
    iget-object v0, v0, Lbc/g;->w:Lg8/a;

    .line 909
    .line 910
    invoke-virtual {v0, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 911
    .line 912
    .line 913
    move-result-object v23

    .line 914
    move-object/from16 v0, p2

    .line 915
    .line 916
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 917
    .line 918
    .line 919
    move-result-object v1

    .line 920
    check-cast v1, Lbc/a;

    .line 921
    .line 922
    iget-wide v5, v1, Lbc/a;->B:J

    .line 923
    .line 924
    const/16 v26, 0x180

    .line 925
    .line 926
    const v27, 0x1effa

    .line 927
    .line 928
    .line 929
    const/4 v4, 0x0

    .line 930
    move-object/from16 v24, v8

    .line 931
    .line 932
    const-wide/16 v7, 0x0

    .line 933
    .line 934
    const/4 v9, 0x0

    .line 935
    const/4 v10, 0x0

    .line 936
    const/4 v11, 0x0

    .line 937
    const-wide/16 v12, 0x0

    .line 938
    .line 939
    const/4 v14, 0x0

    .line 940
    const/4 v15, 0x0

    .line 941
    const-wide/16 v16, 0x0

    .line 942
    .line 943
    const/16 v18, 0x2

    .line 944
    .line 945
    const/16 v19, 0x0

    .line 946
    .line 947
    const/16 v20, 0x0

    .line 948
    .line 949
    const/16 v21, 0x0

    .line 950
    .line 951
    const/16 v22, 0x0

    .line 952
    .line 953
    const/16 v25, 0x0

    .line 954
    .line 955
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 956
    .line 957
    .line 958
    move-object/from16 v8, v24

    .line 959
    .line 960
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 961
    .line 962
    :goto_12
    invoke-interface {v8}, Lz0/n;->J()V

    .line 963
    .line 964
    .line 965
    invoke-interface {v8}, Lz0/n;->u()V

    .line 966
    .line 967
    .line 968
    const v1, 0x7f0804f2

    .line 969
    .line 970
    .line 971
    const/16 v2, 0x36

    .line 972
    .line 973
    invoke-static {v1, v8, v2}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 974
    .line 975
    .line 976
    move-result-object v3

    .line 977
    iget v2, v3, Lb1/d;->c:F

    .line 978
    .line 979
    mul-float v2, v2, v29

    .line 980
    .line 981
    move-object/from16 v11, p3

    .line 982
    .line 983
    invoke-static {v11, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 984
    .line 985
    .line 986
    move-result-object v12

    .line 987
    move-object/from16 v2, v30

    .line 988
    .line 989
    invoke-interface {v8, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 990
    .line 991
    .line 992
    move-result-object v2

    .line 993
    check-cast v2, Lbc/l;

    .line 994
    .line 995
    iget v15, v2, Lbc/l;->g:F

    .line 996
    .line 997
    const/4 v13, 0x0

    .line 998
    const/16 v17, 0xb

    .line 999
    .line 1000
    const/4 v14, 0x0

    .line 1001
    const/16 v16, 0x0

    .line 1002
    .line 1003
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v5

    .line 1007
    const/16 v2, 0x36

    .line 1008
    .line 1009
    invoke-static {v1, v8, v2}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v3

    .line 1013
    const v1, 0x367bb186

    .line 1014
    .line 1015
    .line 1016
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 1017
    .line 1018
    .line 1019
    invoke-virtual/range {v28 .. v28}, Lcom/apple/android/music/player2/p;->e()Z

    .line 1020
    .line 1021
    .line 1022
    move-result v1

    .line 1023
    if-eqz v1, :cond_1b

    .line 1024
    .line 1025
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v0

    .line 1029
    check-cast v0, Lbc/a;

    .line 1030
    .line 1031
    iget-wide v0, v0, Lbc/a;->z:J

    .line 1032
    .line 1033
    :goto_13
    move-wide v6, v0

    .line 1034
    goto :goto_14

    .line 1035
    :cond_1b
    sget-wide v0, LV0/y;->h:J

    .line 1036
    .line 1037
    goto :goto_13

    .line 1038
    :goto_14
    invoke-interface {v8}, Lz0/n;->J()V

    .line 1039
    .line 1040
    .line 1041
    const/4 v4, 0x0

    .line 1042
    const/16 v9, 0x30

    .line 1043
    .line 1044
    const/4 v10, 0x0

    .line 1045
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 1046
    .line 1047
    .line 1048
    invoke-interface {v8}, Lz0/n;->u()V

    .line 1049
    .line 1050
    .line 1051
    invoke-virtual/range {v28 .. v28}, Lcom/apple/android/music/player2/p;->a()Z

    .line 1052
    .line 1053
    .line 1054
    move-result v0

    .line 1055
    if-eqz v0, :cond_1c

    .line 1056
    .line 1057
    sget v0, Lcom/apple/android/music/player2/s;->b:F

    .line 1058
    .line 1059
    invoke-static {v11, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v0

    .line 1063
    invoke-static {v0, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 1064
    .line 1065
    .line 1066
    const/4 v0, 0x0

    .line 1067
    const/4 v3, 0x0

    .line 1068
    invoke-static {v3, v8, v0}, Lcom/apple/android/music/ui/modal/J;->a(LO0/i$a;Lz0/n;I)V

    .line 1069
    .line 1070
    .line 1071
    :cond_1c
    :goto_15
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1072
    .line 1073
    return-object v0

    .line 1074
    :cond_1d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1075
    .line 1076
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1077
    .line 1078
    .line 1079
    throw v0

    .line 1080
    :cond_1e
    invoke-static {}, LNj/K;->g()V

    .line 1081
    .line 1082
    .line 1083
    throw v3

    .line 1084
    :cond_1f
    move-object v2, v11

    .line 1085
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1086
    .line 1087
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1088
    .line 1089
    .line 1090
    throw v0

    .line 1091
    :cond_20
    move-object v3, v13

    .line 1092
    invoke-static {}, LNj/K;->g()V

    .line 1093
    .line 1094
    .line 1095
    throw v3
.end method
