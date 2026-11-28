.class public final LX3/o;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX3/o$a;
    }
.end annotation


# instance fields
.field public final a:LX3/i;

.field public final b:LX3/q;

.field public final c:J

.field public d:Z

.field public e:I

.field public f:J

.field public g:J

.field public h:J

.field public i:J

.field public j:Z

.field public k:F

.field public l:LC3/Q;

.field public m:Z

.field public n:Z

.field public final o:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;LX3/i;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LX3/o;->a:LX3/i;

    .line 5
    .line 6
    iput-wide p3, p0, LX3/o;->c:J

    .line 7
    .line 8
    new-instance p2, LX3/q;

    .line 9
    .line 10
    invoke-direct {p2, p1}, LX3/q;-><init>(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, LX3/o;->b:LX3/q;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput p1, p0, LX3/o;->e:I

    .line 17
    .line 18
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    iput-wide p1, p0, LX3/o;->f:J

    .line 24
    .line 25
    iput-wide p1, p0, LX3/o;->h:J

    .line 26
    .line 27
    iput-wide p1, p0, LX3/o;->i:J

    .line 28
    .line 29
    const/high16 p1, 0x3f800000    # 1.0f

    .line 30
    .line 31
    iput p1, p0, LX3/o;->k:F

    .line 32
    .line 33
    sget-object p1, LC3/j;->a:LC3/Q;

    .line 34
    .line 35
    iput-object p1, p0, LX3/o;->l:LC3/Q;

    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, LX3/o;->o:Z

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final a(JJJJZZLX3/o$a;)I
    .locals 30
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v8, p11

    .line 8
    .line 9
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    iput-wide v6, v8, LX3/o$a;->a:J

    .line 15
    .line 16
    iput-wide v6, v8, LX3/o$a;->b:J

    .line 17
    .line 18
    iget-boolean v3, v0, LX3/o;->d:Z

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    iget-wide v9, v0, LX3/o;->f:J

    .line 23
    .line 24
    cmp-long v3, v9, v6

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    iput-wide v4, v0, LX3/o;->f:J

    .line 29
    .line 30
    :cond_0
    iget-wide v9, v0, LX3/o;->h:J

    .line 31
    .line 32
    cmp-long v3, v9, v1

    .line 33
    .line 34
    const-wide/16 v13, 0x3e8

    .line 35
    .line 36
    const/4 v15, 0x0

    .line 37
    const-wide/16 v16, -0x1

    .line 38
    .line 39
    const/4 v11, 0x1

    .line 40
    if-eqz v3, :cond_9

    .line 41
    .line 42
    iget-object v3, v0, LX3/o;->b:LX3/q;

    .line 43
    .line 44
    move-wide/from16 v18, v6

    .line 45
    .line 46
    iget-wide v6, v3, LX3/q;->n:J

    .line 47
    .line 48
    cmp-long v12, v6, v16

    .line 49
    .line 50
    if-eqz v12, :cond_1

    .line 51
    .line 52
    iput-wide v6, v3, LX3/q;->q:J

    .line 53
    .line 54
    iget-wide v6, v3, LX3/q;->o:J

    .line 55
    .line 56
    iput-wide v6, v3, LX3/q;->r:J

    .line 57
    .line 58
    iget-wide v6, v3, LX3/q;->p:J

    .line 59
    .line 60
    iput-wide v6, v3, LX3/q;->s:J

    .line 61
    .line 62
    iget-wide v6, v3, LX3/q;->l:J

    .line 63
    .line 64
    iput-wide v6, v3, LX3/q;->k:J

    .line 65
    .line 66
    :cond_1
    iget-wide v6, v3, LX3/q;->m:J

    .line 67
    .line 68
    const-wide/16 v20, 0x1

    .line 69
    .line 70
    add-long v6, v6, v20

    .line 71
    .line 72
    iput-wide v6, v3, LX3/q;->m:J

    .line 73
    .line 74
    mul-long v6, v1, v13

    .line 75
    .line 76
    iget-object v12, v3, LX3/q;->a:LX3/f;

    .line 77
    .line 78
    move-wide/from16 v22, v13

    .line 79
    .line 80
    iget-object v13, v12, LX3/f;->a:LX3/f$a;

    .line 81
    .line 82
    invoke-virtual {v13, v6, v7}, LX3/f$a;->b(J)V

    .line 83
    .line 84
    .line 85
    iget-object v13, v12, LX3/f;->a:LX3/f$a;

    .line 86
    .line 87
    invoke-virtual {v13}, LX3/f$a;->a()Z

    .line 88
    .line 89
    .line 90
    move-result v13

    .line 91
    if-eqz v13, :cond_3

    .line 92
    .line 93
    iput-boolean v15, v12, LX3/f;->c:Z

    .line 94
    .line 95
    :cond_2
    const-wide/16 v24, 0x0

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_3
    iget-wide v13, v12, LX3/f;->d:J

    .line 99
    .line 100
    cmp-long v13, v13, v18

    .line 101
    .line 102
    if-eqz v13, :cond_2

    .line 103
    .line 104
    iget-boolean v13, v12, LX3/f;->c:Z

    .line 105
    .line 106
    if-eqz v13, :cond_5

    .line 107
    .line 108
    iget-object v13, v12, LX3/f;->b:LX3/f$a;

    .line 109
    .line 110
    const-wide/16 v24, 0x0

    .line 111
    .line 112
    iget-wide v9, v13, LX3/f$a;->d:J

    .line 113
    .line 114
    cmp-long v14, v9, v24

    .line 115
    .line 116
    if-nez v14, :cond_4

    .line 117
    .line 118
    move v9, v15

    .line 119
    goto :goto_0

    .line 120
    :cond_4
    sub-long v9, v9, v20

    .line 121
    .line 122
    const-wide/16 v20, 0xf

    .line 123
    .line 124
    rem-long v9, v9, v20

    .line 125
    .line 126
    long-to-int v9, v9

    .line 127
    iget-object v10, v13, LX3/f$a;->g:[Z

    .line 128
    .line 129
    aget-boolean v9, v10, v9

    .line 130
    .line 131
    :goto_0
    if-eqz v9, :cond_6

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_5
    const-wide/16 v24, 0x0

    .line 135
    .line 136
    :goto_1
    iget-object v9, v12, LX3/f;->b:LX3/f$a;

    .line 137
    .line 138
    invoke-virtual {v9}, LX3/f$a;->c()V

    .line 139
    .line 140
    .line 141
    iget-object v9, v12, LX3/f;->b:LX3/f$a;

    .line 142
    .line 143
    iget-wide v13, v12, LX3/f;->d:J

    .line 144
    .line 145
    invoke-virtual {v9, v13, v14}, LX3/f$a;->b(J)V

    .line 146
    .line 147
    .line 148
    :cond_6
    iput-boolean v11, v12, LX3/f;->c:Z

    .line 149
    .line 150
    iget-object v9, v12, LX3/f;->b:LX3/f$a;

    .line 151
    .line 152
    invoke-virtual {v9, v6, v7}, LX3/f$a;->b(J)V

    .line 153
    .line 154
    .line 155
    :goto_2
    iget-boolean v9, v12, LX3/f;->c:Z

    .line 156
    .line 157
    if-eqz v9, :cond_7

    .line 158
    .line 159
    iget-object v9, v12, LX3/f;->b:LX3/f$a;

    .line 160
    .line 161
    invoke-virtual {v9}, LX3/f$a;->a()Z

    .line 162
    .line 163
    .line 164
    move-result v9

    .line 165
    if-eqz v9, :cond_7

    .line 166
    .line 167
    iget-object v9, v12, LX3/f;->a:LX3/f$a;

    .line 168
    .line 169
    iget-object v10, v12, LX3/f;->b:LX3/f$a;

    .line 170
    .line 171
    iput-object v10, v12, LX3/f;->a:LX3/f$a;

    .line 172
    .line 173
    iput-object v9, v12, LX3/f;->b:LX3/f$a;

    .line 174
    .line 175
    iput-boolean v15, v12, LX3/f;->c:Z

    .line 176
    .line 177
    :cond_7
    iput-wide v6, v12, LX3/f;->d:J

    .line 178
    .line 179
    iget-object v6, v12, LX3/f;->a:LX3/f$a;

    .line 180
    .line 181
    invoke-virtual {v6}, LX3/f$a;->a()Z

    .line 182
    .line 183
    .line 184
    move-result v6

    .line 185
    if-eqz v6, :cond_8

    .line 186
    .line 187
    move v6, v15

    .line 188
    goto :goto_3

    .line 189
    :cond_8
    iget v6, v12, LX3/f;->e:I

    .line 190
    .line 191
    add-int/2addr v6, v11

    .line 192
    :goto_3
    iput v6, v12, LX3/f;->e:I

    .line 193
    .line 194
    invoke-virtual {v3}, LX3/q;->c()V

    .line 195
    .line 196
    .line 197
    iput-wide v1, v0, LX3/o;->h:J

    .line 198
    .line 199
    goto :goto_4

    .line 200
    :cond_9
    move-wide/from16 v18, v6

    .line 201
    .line 202
    move-wide/from16 v22, v13

    .line 203
    .line 204
    const-wide/16 v24, 0x0

    .line 205
    .line 206
    :goto_4
    sub-long v6, v1, v4

    .line 207
    .line 208
    long-to-double v6, v6

    .line 209
    iget v3, v0, LX3/o;->k:F

    .line 210
    .line 211
    float-to-double v9, v3

    .line 212
    div-double/2addr v6, v9

    .line 213
    double-to-long v6, v6

    .line 214
    iget-boolean v3, v0, LX3/o;->d:Z

    .line 215
    .line 216
    if-eqz v3, :cond_a

    .line 217
    .line 218
    iget-object v3, v0, LX3/o;->l:LC3/Q;

    .line 219
    .line 220
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 224
    .line 225
    .line 226
    move-result-wide v9

    .line 227
    invoke-static {v9, v10}, LC3/d0;->N(J)J

    .line 228
    .line 229
    .line 230
    move-result-wide v9

    .line 231
    sub-long v9, v9, p5

    .line 232
    .line 233
    sub-long/2addr v6, v9

    .line 234
    :cond_a
    iput-wide v6, v8, LX3/o$a;->a:J

    .line 235
    .line 236
    const/4 v9, 0x3

    .line 237
    if-eqz p9, :cond_b

    .line 238
    .line 239
    if-nez p10, :cond_b

    .line 240
    .line 241
    :goto_5
    move/from16 p5, v9

    .line 242
    .line 243
    goto/16 :goto_13

    .line 244
    .line 245
    :cond_b
    iget-boolean v3, v0, LX3/o;->m:Z

    .line 246
    .line 247
    const/4 v10, 0x5

    .line 248
    if-nez v3, :cond_e

    .line 249
    .line 250
    iget-boolean v3, v0, LX3/o;->o:Z

    .line 251
    .line 252
    if-eqz v3, :cond_e

    .line 253
    .line 254
    iget-object v1, v0, LX3/o;->a:LX3/i;

    .line 255
    .line 256
    move-wide v2, v6

    .line 257
    const/4 v7, 0x1

    .line 258
    move/from16 v6, p10

    .line 259
    .line 260
    invoke-virtual/range {v1 .. v7}, LX3/i;->L0(JJZZ)Z

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    if-eqz v1, :cond_c

    .line 265
    .line 266
    goto/16 :goto_11

    .line 267
    .line 268
    :cond_c
    iget-boolean v1, v0, LX3/o;->d:Z

    .line 269
    .line 270
    if-eqz v1, :cond_d

    .line 271
    .line 272
    iget-wide v1, v8, LX3/o$a;->a:J

    .line 273
    .line 274
    const-wide/16 v3, 0x7530

    .line 275
    .line 276
    cmp-long v1, v1, v3

    .line 277
    .line 278
    if-gez v1, :cond_d

    .line 279
    .line 280
    goto :goto_5

    .line 281
    :cond_d
    iput-boolean v11, v0, LX3/o;->n:Z

    .line 282
    .line 283
    return v10

    .line 284
    :cond_e
    iget-boolean v3, v0, LX3/o;->o:Z

    .line 285
    .line 286
    if-nez v3, :cond_f

    .line 287
    .line 288
    iput-boolean v11, v0, LX3/o;->n:Z

    .line 289
    .line 290
    :cond_f
    iget-wide v3, v0, LX3/o;->i:J

    .line 291
    .line 292
    cmp-long v3, v3, v18

    .line 293
    .line 294
    const-wide/16 v12, -0x7530

    .line 295
    .line 296
    const/4 v14, 0x2

    .line 297
    if-eqz v3, :cond_11

    .line 298
    .line 299
    iget-boolean v3, v0, LX3/o;->j:Z

    .line 300
    .line 301
    if-nez v3, :cond_11

    .line 302
    .line 303
    move/from16 p5, v9

    .line 304
    .line 305
    move/from16 p6, v10

    .line 306
    .line 307
    :cond_10
    move v3, v15

    .line 308
    goto :goto_7

    .line 309
    :cond_11
    iget v3, v0, LX3/o;->e:I

    .line 310
    .line 311
    if-eqz v3, :cond_15

    .line 312
    .line 313
    if-eq v3, v11, :cond_14

    .line 314
    .line 315
    if-eq v3, v14, :cond_13

    .line 316
    .line 317
    if-ne v3, v9, :cond_12

    .line 318
    .line 319
    iget-object v3, v0, LX3/o;->l:LC3/Q;

    .line 320
    .line 321
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 325
    .line 326
    .line 327
    move-result-wide v3

    .line 328
    invoke-static {v3, v4}, LC3/d0;->N(J)J

    .line 329
    .line 330
    .line 331
    move-result-wide v3

    .line 332
    move/from16 p5, v9

    .line 333
    .line 334
    move/from16 p6, v10

    .line 335
    .line 336
    iget-wide v9, v0, LX3/o;->g:J

    .line 337
    .line 338
    sub-long/2addr v3, v9

    .line 339
    iget-boolean v5, v0, LX3/o;->d:Z

    .line 340
    .line 341
    if-eqz v5, :cond_10

    .line 342
    .line 343
    iget-wide v9, v0, LX3/o;->f:J

    .line 344
    .line 345
    cmp-long v5, v9, v18

    .line 346
    .line 347
    if-eqz v5, :cond_10

    .line 348
    .line 349
    cmp-long v5, v9, p3

    .line 350
    .line 351
    if-eqz v5, :cond_10

    .line 352
    .line 353
    cmp-long v5, v6, v12

    .line 354
    .line 355
    if-gez v5, :cond_10

    .line 356
    .line 357
    const-wide/32 v5, 0x186a0

    .line 358
    .line 359
    .line 360
    cmp-long v3, v3, v5

    .line 361
    .line 362
    if-lez v3, :cond_10

    .line 363
    .line 364
    :goto_6
    move v3, v11

    .line 365
    goto :goto_7

    .line 366
    :cond_12
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 367
    .line 368
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 369
    .line 370
    .line 371
    throw v0

    .line 372
    :cond_13
    move/from16 p5, v9

    .line 373
    .line 374
    move/from16 p6, v10

    .line 375
    .line 376
    cmp-long v3, p3, p7

    .line 377
    .line 378
    if-ltz v3, :cond_10

    .line 379
    .line 380
    goto :goto_6

    .line 381
    :cond_14
    move/from16 p5, v9

    .line 382
    .line 383
    move/from16 p6, v10

    .line 384
    .line 385
    goto :goto_6

    .line 386
    :cond_15
    move/from16 p5, v9

    .line 387
    .line 388
    move/from16 p6, v10

    .line 389
    .line 390
    iget-boolean v3, v0, LX3/o;->d:Z

    .line 391
    .line 392
    :goto_7
    if-eqz v3, :cond_16

    .line 393
    .line 394
    return v15

    .line 395
    :cond_16
    iget-boolean v3, v0, LX3/o;->d:Z

    .line 396
    .line 397
    if-eqz v3, :cond_2c

    .line 398
    .line 399
    iget-wide v3, v0, LX3/o;->f:J

    .line 400
    .line 401
    cmp-long v3, p3, v3

    .line 402
    .line 403
    if-nez v3, :cond_17

    .line 404
    .line 405
    goto/16 :goto_14

    .line 406
    .line 407
    :cond_17
    iget-object v3, v0, LX3/o;->l:LC3/Q;

    .line 408
    .line 409
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 410
    .line 411
    .line 412
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 413
    .line 414
    .line 415
    move-result-wide v3

    .line 416
    iget-object v5, v0, LX3/o;->b:LX3/q;

    .line 417
    .line 418
    iget-wide v6, v8, LX3/o$a;->a:J

    .line 419
    .line 420
    mul-long v6, v6, v22

    .line 421
    .line 422
    add-long/2addr v6, v3

    .line 423
    iget-wide v9, v5, LX3/q;->q:J

    .line 424
    .line 425
    cmp-long v9, v9, v16

    .line 426
    .line 427
    if-eqz v9, :cond_1c

    .line 428
    .line 429
    iget-object v9, v5, LX3/q;->a:LX3/f;

    .line 430
    .line 431
    iget-object v9, v9, LX3/f;->a:LX3/f$a;

    .line 432
    .line 433
    invoke-virtual {v9}, LX3/f$a;->a()Z

    .line 434
    .line 435
    .line 436
    move-result v9

    .line 437
    if-eqz v9, :cond_1a

    .line 438
    .line 439
    iget-object v9, v5, LX3/q;->a:LX3/f;

    .line 440
    .line 441
    iget-object v10, v9, LX3/f;->a:LX3/f$a;

    .line 442
    .line 443
    invoke-virtual {v10}, LX3/f$a;->a()Z

    .line 444
    .line 445
    .line 446
    move-result v10

    .line 447
    if-eqz v10, :cond_19

    .line 448
    .line 449
    iget-object v9, v9, LX3/f;->a:LX3/f$a;

    .line 450
    .line 451
    move v10, v11

    .line 452
    move-wide/from16 v16, v12

    .line 453
    .line 454
    iget-wide v11, v9, LX3/f$a;->e:J

    .line 455
    .line 456
    cmp-long v13, v11, v24

    .line 457
    .line 458
    move/from16 p7, v10

    .line 459
    .line 460
    if-nez v13, :cond_18

    .line 461
    .line 462
    move-wide/from16 v10, v24

    .line 463
    .line 464
    goto :goto_8

    .line 465
    :cond_18
    move-wide/from16 v20, v11

    .line 466
    .line 467
    iget-wide v10, v9, LX3/f$a;->f:J

    .line 468
    .line 469
    div-long v10, v10, v20

    .line 470
    .line 471
    goto :goto_8

    .line 472
    :cond_19
    move/from16 p7, v11

    .line 473
    .line 474
    move-wide/from16 v16, v12

    .line 475
    .line 476
    move-wide/from16 v10, v18

    .line 477
    .line 478
    :goto_8
    iget-wide v12, v5, LX3/q;->m:J

    .line 479
    .line 480
    move/from16 p9, v14

    .line 481
    .line 482
    iget-wide v14, v5, LX3/q;->q:J

    .line 483
    .line 484
    sub-long/2addr v12, v14

    .line 485
    mul-long/2addr v12, v10

    .line 486
    long-to-float v10, v12

    .line 487
    iget v11, v5, LX3/q;->i:F

    .line 488
    .line 489
    :goto_9
    div-float/2addr v10, v11

    .line 490
    float-to-long v10, v10

    .line 491
    goto :goto_a

    .line 492
    :cond_1a
    move/from16 p7, v11

    .line 493
    .line 494
    move-wide/from16 v16, v12

    .line 495
    .line 496
    move/from16 p9, v14

    .line 497
    .line 498
    iget-wide v10, v5, LX3/q;->s:J

    .line 499
    .line 500
    sub-long v10, v1, v10

    .line 501
    .line 502
    mul-long v10, v10, v22

    .line 503
    .line 504
    long-to-float v10, v10

    .line 505
    iget v11, v5, LX3/q;->i:F

    .line 506
    .line 507
    goto :goto_9

    .line 508
    :goto_a
    iget-wide v12, v5, LX3/q;->r:J

    .line 509
    .line 510
    add-long/2addr v12, v10

    .line 511
    sub-long v10, v6, v12

    .line 512
    .line 513
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(J)J

    .line 514
    .line 515
    .line 516
    move-result-wide v10

    .line 517
    const-wide/32 v14, 0x1312d00

    .line 518
    .line 519
    .line 520
    cmp-long v10, v10, v14

    .line 521
    .line 522
    if-gtz v10, :cond_1b

    .line 523
    .line 524
    move-wide v6, v12

    .line 525
    goto :goto_b

    .line 526
    :cond_1b
    invoke-virtual {v5}, LX3/q;->b()V

    .line 527
    .line 528
    .line 529
    goto :goto_b

    .line 530
    :cond_1c
    move/from16 p7, v11

    .line 531
    .line 532
    move-wide/from16 v16, v12

    .line 533
    .line 534
    move/from16 p9, v14

    .line 535
    .line 536
    :goto_b
    iget-wide v10, v5, LX3/q;->m:J

    .line 537
    .line 538
    iput-wide v10, v5, LX3/q;->n:J

    .line 539
    .line 540
    iput-wide v6, v5, LX3/q;->o:J

    .line 541
    .line 542
    iput-wide v1, v5, LX3/q;->p:J

    .line 543
    .line 544
    iget-object v1, v5, LX3/q;->c:LX3/q$a;

    .line 545
    .line 546
    if-nez v1, :cond_1d

    .line 547
    .line 548
    goto/16 :goto_f

    .line 549
    .line 550
    :cond_1d
    iget-wide v1, v1, LX3/q$a;->c:J

    .line 551
    .line 552
    iget-object v10, v5, LX3/q;->c:LX3/q$a;

    .line 553
    .line 554
    iget-wide v10, v10, LX3/q$a;->d:J

    .line 555
    .line 556
    cmp-long v12, v1, v18

    .line 557
    .line 558
    if-eqz v12, :cond_25

    .line 559
    .line 560
    cmp-long v12, v10, v18

    .line 561
    .line 562
    if-nez v12, :cond_1e

    .line 563
    .line 564
    goto/16 :goto_f

    .line 565
    .line 566
    :cond_1e
    sub-long v12, v6, v1

    .line 567
    .line 568
    div-long/2addr v12, v10

    .line 569
    mul-long/2addr v12, v10

    .line 570
    add-long/2addr v12, v1

    .line 571
    cmp-long v1, v6, v12

    .line 572
    .line 573
    if-gtz v1, :cond_1f

    .line 574
    .line 575
    sub-long v1, v12, v10

    .line 576
    .line 577
    goto :goto_c

    .line 578
    :cond_1f
    add-long v1, v12, v10

    .line 579
    .line 580
    move-wide/from16 v28, v12

    .line 581
    .line 582
    move-wide v12, v1

    .line 583
    move-wide/from16 v1, v28

    .line 584
    .line 585
    :goto_c
    sub-long v14, v12, v6

    .line 586
    .line 587
    sub-long/2addr v6, v1

    .line 588
    sub-long v20, v14, v6

    .line 589
    .line 590
    invoke-static/range {v20 .. v21}, Ljava/lang/Math;->abs(J)J

    .line 591
    .line 592
    .line 593
    move-result-wide v20

    .line 594
    const-wide/16 v26, 0x2

    .line 595
    .line 596
    div-long v26, v10, v26

    .line 597
    .line 598
    cmp-long v26, v20, v26

    .line 599
    .line 600
    if-gez v26, :cond_23

    .line 601
    .line 602
    const-wide/16 v26, 0x4

    .line 603
    .line 604
    move-wide/from16 p1, v10

    .line 605
    .line 606
    div-long v9, p1, v26

    .line 607
    .line 608
    cmp-long v11, v20, v9

    .line 609
    .line 610
    if-gez v11, :cond_22

    .line 611
    .line 612
    move-wide/from16 v20, v1

    .line 613
    .line 614
    iget-wide v1, v5, LX3/q;->k:J

    .line 615
    .line 616
    cmp-long v11, v1, v24

    .line 617
    .line 618
    if-eqz v11, :cond_20

    .line 619
    .line 620
    iput-wide v1, v5, LX3/q;->l:J

    .line 621
    .line 622
    goto :goto_d

    .line 623
    :cond_20
    cmp-long v1, v14, v6

    .line 624
    .line 625
    if-gez v1, :cond_21

    .line 626
    .line 627
    neg-long v9, v9

    .line 628
    :cond_21
    iput-wide v9, v5, LX3/q;->l:J

    .line 629
    .line 630
    goto :goto_d

    .line 631
    :cond_22
    move-wide/from16 v20, v1

    .line 632
    .line 633
    move-wide/from16 v1, v24

    .line 634
    .line 635
    iput-wide v1, v5, LX3/q;->l:J

    .line 636
    .line 637
    goto :goto_d

    .line 638
    :cond_23
    move-wide/from16 v20, v1

    .line 639
    .line 640
    move-wide/from16 p1, v10

    .line 641
    .line 642
    iget-wide v1, v5, LX3/q;->k:J

    .line 643
    .line 644
    iput-wide v1, v5, LX3/q;->l:J

    .line 645
    .line 646
    :goto_d
    iget-wide v1, v5, LX3/q;->l:J

    .line 647
    .line 648
    add-long/2addr v14, v1

    .line 649
    cmp-long v1, v14, v6

    .line 650
    .line 651
    if-gez v1, :cond_24

    .line 652
    .line 653
    goto :goto_e

    .line 654
    :cond_24
    move-wide/from16 v12, v20

    .line 655
    .line 656
    :goto_e
    const-wide/16 v1, 0x50

    .line 657
    .line 658
    mul-long v10, p1, v1

    .line 659
    .line 660
    const-wide/16 v1, 0x64

    .line 661
    .line 662
    div-long/2addr v10, v1

    .line 663
    sub-long v6, v12, v10

    .line 664
    .line 665
    :cond_25
    :goto_f
    iput-wide v6, v8, LX3/o$a;->b:J

    .line 666
    .line 667
    sub-long/2addr v6, v3

    .line 668
    div-long v1, v6, v22

    .line 669
    .line 670
    iput-wide v1, v8, LX3/o$a;->a:J

    .line 671
    .line 672
    iget-wide v3, v0, LX3/o;->i:J

    .line 673
    .line 674
    cmp-long v3, v3, v18

    .line 675
    .line 676
    if-eqz v3, :cond_26

    .line 677
    .line 678
    iget-boolean v3, v0, LX3/o;->j:Z

    .line 679
    .line 680
    if-nez v3, :cond_26

    .line 681
    .line 682
    move/from16 v6, p7

    .line 683
    .line 684
    goto :goto_10

    .line 685
    :cond_26
    const/4 v6, 0x0

    .line 686
    :goto_10
    iget-object v0, v0, LX3/o;->a:LX3/i;

    .line 687
    .line 688
    move-wide/from16 v3, p3

    .line 689
    .line 690
    move/from16 v5, p10

    .line 691
    .line 692
    invoke-virtual/range {v0 .. v6}, LX3/i;->L0(JJZZ)Z

    .line 693
    .line 694
    .line 695
    move-result v0

    .line 696
    if-eqz v0, :cond_27

    .line 697
    .line 698
    :goto_11
    const/4 v0, 0x4

    .line 699
    return v0

    .line 700
    :cond_27
    iget-wide v0, v8, LX3/o$a;->a:J

    .line 701
    .line 702
    cmp-long v2, v0, v16

    .line 703
    .line 704
    if-gez v2, :cond_28

    .line 705
    .line 706
    if-nez p10, :cond_28

    .line 707
    .line 708
    move/from16 v15, p7

    .line 709
    .line 710
    goto :goto_12

    .line 711
    :cond_28
    const/4 v15, 0x0

    .line 712
    :goto_12
    if-eqz v15, :cond_2a

    .line 713
    .line 714
    if-eqz v6, :cond_29

    .line 715
    .line 716
    :goto_13
    return p5

    .line 717
    :cond_29
    return p9

    .line 718
    :cond_2a
    const-wide/32 v2, 0xc350

    .line 719
    .line 720
    .line 721
    cmp-long v0, v0, v2

    .line 722
    .line 723
    if-lez v0, :cond_2b

    .line 724
    .line 725
    goto :goto_14

    .line 726
    :cond_2b
    return p7

    .line 727
    :cond_2c
    :goto_14
    return p6
.end method

.method public final b(Z)Z
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget p1, p0, LX3/o;->e:I

    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    if-eq p1, v3, :cond_0

    .line 13
    .line 14
    iget-boolean p1, p0, LX3/o;->n:Z

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-boolean p1, p0, LX3/o;->m:Z

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget-boolean p1, p0, LX3/o;->o:Z

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    :cond_0
    iput-wide v1, p0, LX3/o;->i:J

    .line 27
    .line 28
    return v0

    .line 29
    :cond_1
    iget-wide v3, p0, LX3/o;->i:J

    .line 30
    .line 31
    cmp-long p1, v3, v1

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    return v3

    .line 37
    :cond_2
    iget-object p1, p0, LX3/o;->l:LC3/Q;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 43
    .line 44
    .line 45
    move-result-wide v4

    .line 46
    iget-wide v6, p0, LX3/o;->i:J

    .line 47
    .line 48
    cmp-long p1, v4, v6

    .line 49
    .line 50
    if-gez p1, :cond_3

    .line 51
    .line 52
    return v0

    .line 53
    :cond_3
    iput-wide v1, p0, LX3/o;->i:J

    .line 54
    .line 55
    return v3
.end method

.method public final c(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, LX3/o;->j:Z

    .line 2
    .line 3
    iget-wide v0, p0, LX3/o;->c:J

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long p1, v0, v2

    .line 8
    .line 9
    if-lez p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LX3/o;->l:LC3/Q;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    add-long/2addr v2, v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    :goto_0
    iput-wide v2, p0, LX3/o;->i:J

    .line 28
    .line 29
    return-void
.end method

.method public final d()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LX3/o;->d:Z

    .line 3
    .line 4
    iget-object v1, p0, LX3/o;->l:LC3/Q;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-static {v1, v2}, LC3/d0;->N(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    iput-wide v1, p0, LX3/o;->g:J

    .line 18
    .line 19
    iget-object p0, p0, LX3/o;->b:LX3/q;

    .line 20
    .line 21
    iput-boolean v0, p0, LX3/q;->d:Z

    .line 22
    .line 23
    invoke-virtual {p0}, LX3/q;->b()V

    .line 24
    .line 25
    .line 26
    const-string v0, "display"

    .line 27
    .line 28
    iget-object v1, p0, LX3/q;->b:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroid/hardware/display/DisplayManager;

    .line 35
    .line 36
    if-nez v0, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    :try_start_0
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 40
    .line 41
    .line 42
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 44
    .line 45
    const/16 v3, 0x21

    .line 46
    .line 47
    if-lt v2, v3, :cond_1

    .line 48
    .line 49
    new-instance v2, LX3/q$c;

    .line 50
    .line 51
    invoke-direct {v2, v1, v0}, LX3/q$c;-><init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    new-instance v2, LX3/q$b;

    .line 56
    .line 57
    invoke-direct {v2, v1, v0}, LX3/q$a;-><init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catch_0
    move-exception v0

    .line 62
    const-string v1, "Vsync sampling disabled due to platform error"

    .line 63
    .line 64
    invoke-static {v1, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    const/4 v2, 0x0

    .line 68
    :goto_1
    iput-object v2, p0, LX3/q;->c:LX3/q$a;

    .line 69
    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    invoke-virtual {v2}, LX3/q$a;->a()V

    .line 73
    .line 74
    .line 75
    :cond_2
    const/4 v0, 0x0

    .line 76
    invoke-virtual {p0, v0}, LX3/q;->d(Z)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final e(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    iget p1, p0, LX3/o;->e:I

    .line 10
    .line 11
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, LX3/o;->e:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    iput p1, p0, LX3/o;->e:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iput v0, p0, LX3/o;->e:I

    .line 29
    .line 30
    :goto_0
    iget-object p0, p0, LX3/o;->b:LX3/q;

    .line 31
    .line 32
    invoke-virtual {p0}, LX3/q;->b()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final f(F)V
    .locals 3

    .line 1
    iget-object p0, p0, LX3/o;->b:LX3/q;

    .line 2
    .line 3
    iput p1, p0, LX3/q;->f:F

    .line 4
    .line 5
    iget-object p1, p0, LX3/q;->a:LX3/f;

    .line 6
    .line 7
    iget-object v0, p1, LX3/f;->a:LX3/f$a;

    .line 8
    .line 9
    invoke-virtual {v0}, LX3/f$a;->c()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, LX3/f;->b:LX3/f$a;

    .line 13
    .line 14
    invoke-virtual {v0}, LX3/f$a;->c()V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p1, LX3/f;->c:Z

    .line 19
    .line 20
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    iput-wide v1, p1, LX3/f;->d:J

    .line 26
    .line 27
    iput v0, p1, LX3/f;->e:I

    .line 28
    .line 29
    invoke-virtual {p0}, LX3/q;->c()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final g(Landroid/view/Surface;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    iput-boolean v2, p0, LX3/o;->m:Z

    .line 9
    .line 10
    iput-boolean v0, p0, LX3/o;->n:Z

    .line 11
    .line 12
    iget-object v0, p0, LX3/o;->b:LX3/q;

    .line 13
    .line 14
    iget-object v2, v0, LX3/q;->e:Landroid/view/Surface;

    .line 15
    .line 16
    if-ne v2, p1, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {v0}, LX3/q;->a()V

    .line 20
    .line 21
    .line 22
    iput-object p1, v0, LX3/q;->e:Landroid/view/Surface;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, LX3/q;->d(Z)V

    .line 25
    .line 26
    .line 27
    :goto_1
    iget p1, p0, LX3/o;->e:I

    .line 28
    .line 29
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iput p1, p0, LX3/o;->e:I

    .line 34
    .line 35
    return-void
.end method

.method public final h(F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 11
    .line 12
    .line 13
    iget v0, p0, LX3/o;->k:F

    .line 14
    .line 15
    cmpl-float v0, p1, v0

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iput p1, p0, LX3/o;->k:F

    .line 21
    .line 22
    iget-object p0, p0, LX3/o;->b:LX3/q;

    .line 23
    .line 24
    iput p1, p0, LX3/q;->i:F

    .line 25
    .line 26
    invoke-virtual {p0, v1}, LX3/q;->d(Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
