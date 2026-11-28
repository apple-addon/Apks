.class public final Lcom/apple/android/music/ui/modal/o1;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/o1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/o1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/o1;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    check-cast v13, Lz0/n;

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
    invoke-interface {v13}, Lz0/n;->j()Z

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
    invoke-interface {v13}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const/high16 v2, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    sget-object v4, LS/e;->c:LS/e$l;

    .line 41
    .line 42
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 43
    .line 44
    const/4 v6, 0x0

    .line 45
    invoke-static {v4, v5, v13, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {v13}, Lz0/n;->m()J

    .line 50
    .line 51
    .line 52
    move-result-wide v7

    .line 53
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-interface {v13}, Lz0/n;->q()Lz0/J0;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-static {v3, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 66
    .line 67
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 71
    .line 72
    invoke-interface {v13}, Lz0/n;->k()Lz0/c;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    const/16 v26, 0x0

    .line 77
    .line 78
    if-eqz v9, :cond_7

    .line 79
    .line 80
    invoke-interface {v13}, Lz0/n;->G()V

    .line 81
    .line 82
    .line 83
    invoke-interface {v13}, Lz0/n;->g()Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_2

    .line 88
    .line 89
    invoke-interface {v13, v8}, Lz0/n;->H(Loi/a;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    invoke-interface {v13}, Lz0/n;->r()V

    .line 94
    .line 95
    .line 96
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 97
    .line 98
    invoke-static {v4, v8, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 99
    .line 100
    .line 101
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 102
    .line 103
    invoke-static {v7, v4, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 111
    .line 112
    invoke-static {v13, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 113
    .line 114
    .line 115
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 116
    .line 117
    invoke-static {v13, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 118
    .line 119
    .line 120
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 121
    .line 122
    invoke-static {v3, v4, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 123
    .line 124
    .line 125
    const v3, 0x558839b0

    .line 126
    .line 127
    .line 128
    invoke-interface {v13, v3}, Lz0/n;->P(I)V

    .line 129
    .line 130
    .line 131
    const v3, 0x7f0705ab

    .line 132
    .line 133
    .line 134
    move-object v4, v1

    .line 135
    iget-object v1, v0, Lcom/apple/android/music/ui/modal/o1;->a:Ljava/lang/String;

    .line 136
    .line 137
    if-nez v1, :cond_3

    .line 138
    .line 139
    move v0, v3

    .line 140
    move-object v15, v4

    .line 141
    goto :goto_2

    .line 142
    :cond_3
    const/16 v24, 0x0

    .line 143
    .line 144
    const v25, 0x3fffe

    .line 145
    .line 146
    .line 147
    move v5, v2

    .line 148
    const/4 v2, 0x0

    .line 149
    move v8, v3

    .line 150
    move-object v7, v4

    .line 151
    const-wide/16 v3, 0x0

    .line 152
    .line 153
    move v9, v5

    .line 154
    move v10, v6

    .line 155
    const-wide/16 v5, 0x0

    .line 156
    .line 157
    move-object v11, v7

    .line 158
    const/4 v7, 0x0

    .line 159
    move v12, v8

    .line 160
    const/4 v8, 0x0

    .line 161
    move v14, v9

    .line 162
    const/4 v9, 0x0

    .line 163
    move/from16 v16, v10

    .line 164
    .line 165
    move-object v15, v11

    .line 166
    const-wide/16 v10, 0x0

    .line 167
    .line 168
    move/from16 v17, v12

    .line 169
    .line 170
    const/4 v12, 0x0

    .line 171
    move-object/from16 v22, v13

    .line 172
    .line 173
    const/4 v13, 0x0

    .line 174
    move/from16 v19, v14

    .line 175
    .line 176
    move-object/from16 v18, v15

    .line 177
    .line 178
    const-wide/16 v14, 0x0

    .line 179
    .line 180
    move/from16 v20, v16

    .line 181
    .line 182
    const/16 v16, 0x0

    .line 183
    .line 184
    move/from16 v21, v17

    .line 185
    .line 186
    const/16 v17, 0x0

    .line 187
    .line 188
    move-object/from16 v23, v18

    .line 189
    .line 190
    const/16 v18, 0x0

    .line 191
    .line 192
    move/from16 v27, v19

    .line 193
    .line 194
    const/16 v19, 0x0

    .line 195
    .line 196
    move/from16 v28, v20

    .line 197
    .line 198
    const/16 v20, 0x0

    .line 199
    .line 200
    move/from16 v29, v21

    .line 201
    .line 202
    const/16 v21, 0x0

    .line 203
    .line 204
    move-object/from16 v30, v23

    .line 205
    .line 206
    const/16 v23, 0x0

    .line 207
    .line 208
    move/from16 v0, v29

    .line 209
    .line 210
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 211
    .line 212
    .line 213
    move-object/from16 v13, v22

    .line 214
    .line 215
    invoke-static {v13, v0}, LE1/M;->f(Lz0/n;I)F

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    move-object/from16 v15, v30

    .line 220
    .line 221
    invoke-static {v15, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-static {v1, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 226
    .line 227
    .line 228
    :goto_2
    invoke-interface {v13}, Lz0/n;->J()V

    .line 229
    .line 230
    .line 231
    const v1, 0x5588577a

    .line 232
    .line 233
    .line 234
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 235
    .line 236
    .line 237
    const/4 v1, 0x1

    .line 238
    move-object/from16 v2, p0

    .line 239
    .line 240
    iget-object v3, v2, Lcom/apple/android/music/ui/modal/o1;->b:Ljava/lang/String;

    .line 241
    .line 242
    if-nez v3, :cond_4

    .line 243
    .line 244
    goto :goto_3

    .line 245
    :cond_4
    new-instance v4, Lcom/apple/android/music/ui/modal/n1;

    .line 246
    .line 247
    invoke-direct {v4, v3}, Lcom/apple/android/music/ui/modal/n1;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    const v3, -0x2ae1493f

    .line 251
    .line 252
    .line 253
    invoke-static {v3, v1, v4, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 254
    .line 255
    .line 256
    move-result-object v26

    .line 257
    :goto_3
    invoke-interface {v13}, Lz0/n;->J()V

    .line 258
    .line 259
    .line 260
    const/high16 v14, 0x3f800000    # 1.0f

    .line 261
    .line 262
    invoke-static {v15, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    const v4, 0x7f0700e6

    .line 267
    .line 268
    .line 269
    invoke-static {v13, v4}, LE1/M;->f(Lz0/n;I)F

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    invoke-static {v13, v0}, LE1/M;->f(Lz0/n;I)F

    .line 274
    .line 275
    .line 276
    move-result v7

    .line 277
    const/4 v6, 0x0

    .line 278
    const/4 v8, 0x5

    .line 279
    const/4 v4, 0x0

    .line 280
    invoke-static/range {v3 .. v8}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    iget-wide v3, v3, Lbc/a;->r:J

    .line 289
    .line 290
    sget-object v5, LRb/n;->f:Lz0/E1;

    .line 291
    .line 292
    invoke-interface {v13, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v6

    .line 296
    check-cast v6, Lbc/f;

    .line 297
    .line 298
    iget-object v6, v6, Lbc/f;->j:La0/g;

    .line 299
    .line 300
    invoke-static {v0, v3, v4, v6}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-static {v13}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 305
    .line 306
    .line 307
    move-result-object v3

    .line 308
    iget-object v3, v3, Lbc/g;->t:Lg8/a;

    .line 309
    .line 310
    invoke-virtual {v3, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 311
    .line 312
    .line 313
    move-result-object v19

    .line 314
    iget-object v2, v2, Lcom/apple/android/music/ui/modal/o1;->c:Lz0/t0;

    .line 315
    .line 316
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    move-object/from16 v20, v3

    .line 321
    .line 322
    check-cast v20, Ljava/lang/String;

    .line 323
    .line 324
    new-instance v3, Lb0/T0;

    .line 325
    .line 326
    const/16 v4, 0x7b

    .line 327
    .line 328
    const/4 v10, 0x0

    .line 329
    invoke-direct {v3, v10, v1, v10, v4}, Lb0/T0;-><init>(IIII)V

    .line 330
    .line 331
    .line 332
    sget-object v1, Lw0/Y2;->a:Lw0/Y2;

    .line 333
    .line 334
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    iget-wide v6, v1, Lbc/a;->z:J

    .line 339
    .line 340
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    iget-wide v8, v1, Lbc/a;->z:J

    .line 345
    .line 346
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    iget-wide v10, v1, Lbc/a;->f:J

    .line 351
    .line 352
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    iget-wide v14, v1, Lbc/a;->r:J

    .line 357
    .line 358
    move-wide/from16 v32, v6

    .line 359
    .line 360
    move-object v7, v5

    .line 361
    move-wide v5, v10

    .line 362
    move-wide/from16 v11, v32

    .line 363
    .line 364
    move-object v1, v3

    .line 365
    move-wide v3, v8

    .line 366
    sget-wide v9, LV0/y;->h:J

    .line 367
    .line 368
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 369
    .line 370
    .line 371
    move-result-object v8

    .line 372
    move-object/from16 p1, v0

    .line 373
    .line 374
    move-object/from16 p0, v1

    .line 375
    .line 376
    iget-wide v0, v8, Lbc/a;->A:J

    .line 377
    .line 378
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 379
    .line 380
    .line 381
    move-result-object v8

    .line 382
    move-wide/from16 v16, v0

    .line 383
    .line 384
    iget-wide v0, v8, Lbc/a;->A:J

    .line 385
    .line 386
    const v18, 0x67ffe7cc

    .line 387
    .line 388
    .line 389
    move-wide/from16 v32, v14

    .line 390
    .line 391
    move-object v15, v7

    .line 392
    move-wide/from16 v7, v32

    .line 393
    .line 394
    move-object/from16 v22, v13

    .line 395
    .line 396
    move-wide v13, v0

    .line 397
    move-object v0, v2

    .line 398
    move-wide v1, v11

    .line 399
    move-wide v11, v9

    .line 400
    move-object/from16 v21, p0

    .line 401
    .line 402
    move-object/from16 v31, v0

    .line 403
    .line 404
    move-object v0, v15

    .line 405
    move-wide/from16 v15, v16

    .line 406
    .line 407
    move-object/from16 v17, v22

    .line 408
    .line 409
    invoke-static/range {v1 .. v18}, Lw0/Y2;->c(JJJJJJJJLz0/n;I)Lw0/u5;

    .line 410
    .line 411
    .line 412
    move-result-object v12

    .line 413
    move-object/from16 v13, v17

    .line 414
    .line 415
    invoke-interface {v13, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    check-cast v0, Lbc/f;

    .line 420
    .line 421
    iget-object v11, v0, Lbc/f;->j:La0/g;

    .line 422
    .line 423
    const v0, 0x5588bbbe

    .line 424
    .line 425
    .line 426
    invoke-interface {v13, v0}, Lz0/n;->P(I)V

    .line 427
    .line 428
    .line 429
    move-object/from16 v0, v31

    .line 430
    .line 431
    invoke-interface {v13, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    move-result v1

    .line 435
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v2

    .line 439
    if-nez v1, :cond_5

    .line 440
    .line 441
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 442
    .line 443
    if-ne v2, v1, :cond_6

    .line 444
    .line 445
    :cond_5
    new-instance v2, LM0/s;

    .line 446
    .line 447
    const/16 v1, 0x9

    .line 448
    .line 449
    invoke-direct {v2, v0, v1}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 450
    .line 451
    .line 452
    invoke-interface {v13, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    :cond_6
    move-object v1, v2

    .line 456
    check-cast v1, Loi/l;

    .line 457
    .line 458
    invoke-interface {v13}, Lz0/n;->J()V

    .line 459
    .line 460
    .line 461
    const/4 v10, 0x0

    .line 462
    const v16, 0x1f7f58

    .line 463
    .line 464
    .line 465
    const/4 v3, 0x0

    .line 466
    const/4 v6, 0x0

    .line 467
    const/4 v8, 0x0

    .line 468
    const/4 v9, 0x0

    .line 469
    const/4 v14, 0x0

    .line 470
    const/4 v15, 0x0

    .line 471
    move-object/from16 v2, p1

    .line 472
    .line 473
    move-object/from16 v4, v19

    .line 474
    .line 475
    move-object/from16 v0, v20

    .line 476
    .line 477
    move-object/from16 v7, v21

    .line 478
    .line 479
    move-object/from16 v5, v26

    .line 480
    .line 481
    invoke-static/range {v0 .. v16}, Lw0/j3;->b(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;LH0/h;LA/c;Lb0/T0;Lb0/S0;IILV0/f0;Lw0/u5;Lz0/n;III)V

    .line 482
    .line 483
    .line 484
    invoke-interface {v13}, Lz0/n;->u()V

    .line 485
    .line 486
    .line 487
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 488
    .line 489
    return-object v0

    .line 490
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 491
    .line 492
    .line 493
    throw v26
.end method
