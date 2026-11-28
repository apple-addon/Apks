.class public final Lla/T0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lla/T0$a;
    }
.end annotation


# static fields
.field public static final a:Lla/j2;

.field public static final b:Lla/j2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lla/j2;

    .line 2
    .line 3
    const/16 v1, 0x12

    .line 4
    .line 5
    int-to-float v1, v1

    .line 6
    invoke-direct {v0, v1}, Lla/j2;-><init>(F)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lla/T0;->a:Lla/j2;

    .line 10
    .line 11
    new-instance v0, Lla/j2;

    .line 12
    .line 13
    const/16 v1, 0x10

    .line 14
    .line 15
    int-to-float v1, v1

    .line 16
    invoke-direct {v0, v1}, Lla/j2;-><init>(F)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lla/T0;->b:Lla/j2;

    .line 20
    .line 21
    return-void
.end method

.method public static final a(JLla/v0;Lz0/n;I)V
    .locals 26

    .line 1
    move-wide/from16 v3, p0

    .line 2
    .line 3
    move-object/from16 v13, p2

    .line 4
    .line 5
    const v0, -0x25b9ac49

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p3

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v10

    .line 14
    and-int/lit8 v0, p4, 0x6

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v10, v3, v4}, Lz0/q;->f(J)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int v0, p4, v0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move/from16 v0, p4

    .line 31
    .line 32
    :goto_1
    and-int/lit8 v1, p4, 0x30

    .line 33
    .line 34
    const/16 v15, 0x20

    .line 35
    .line 36
    if-nez v1, :cond_3

    .line 37
    .line 38
    invoke-virtual {v10, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    move v1, v15

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v1, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v0, v1

    .line 49
    :cond_3
    and-int/lit8 v1, v0, 0x13

    .line 50
    .line 51
    const/16 v2, 0x12

    .line 52
    .line 53
    if-ne v1, v2, :cond_5

    .line 54
    .line 55
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_4

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_4
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_f

    .line 66
    .line 67
    :cond_5
    :goto_3
    sget-wide v1, LV0/y;->e:J

    .line 68
    .line 69
    const v5, 0x3e19999a    # 0.15f

    .line 70
    .line 71
    .line 72
    invoke-static {v1, v2, v5}, LV0/y;->b(JF)J

    .line 73
    .line 74
    .line 75
    move-result-wide v1

    .line 76
    invoke-static {v3, v4, v5}, LV0/y;->b(JF)J

    .line 77
    .line 78
    .line 79
    move-result-wide v16

    .line 80
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 81
    .line 82
    const/high16 v6, 0x3f800000    # 1.0f

    .line 83
    .line 84
    invoke-static {v5, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    sget-object v7, LO0/c$a;->k:LO0/e$b;

    .line 89
    .line 90
    sget-object v8, LS/e;->e:LS/e$c;

    .line 91
    .line 92
    const/16 v9, 0x36

    .line 93
    .line 94
    invoke-static {v8, v7, v10, v9}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    iget-wide v8, v10, Lz0/q;->T:J

    .line 99
    .line 100
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    invoke-static {v6, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 113
    .line 114
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 118
    .line 119
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 120
    .line 121
    .line 122
    iget-boolean v12, v10, Lz0/q;->S:Z

    .line 123
    .line 124
    if-eqz v12, :cond_6

    .line 125
    .line 126
    invoke-virtual {v10, v11}, Lz0/q;->H(Loi/a;)V

    .line 127
    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_6
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 131
    .line 132
    .line 133
    :goto_4
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 134
    .line 135
    invoke-static {v7, v11, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 136
    .line 137
    .line 138
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 139
    .line 140
    invoke-static {v9, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 141
    .line 142
    .line 143
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 148
    .line 149
    invoke-static {v10, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 150
    .line 151
    .line 152
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 153
    .line 154
    invoke-static {v10, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 155
    .line 156
    .line 157
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 158
    .line 159
    invoke-static {v6, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 160
    .line 161
    .line 162
    const v6, 0x67f95ae1

    .line 163
    .line 164
    .line 165
    invoke-virtual {v10, v6}, Lz0/q;->P(I)V

    .line 166
    .line 167
    .line 168
    and-int/lit8 v6, v0, 0x70

    .line 169
    .line 170
    const/4 v7, 0x1

    .line 171
    const/4 v8, 0x0

    .line 172
    if-ne v6, v15, :cond_7

    .line 173
    .line 174
    move v9, v7

    .line 175
    goto :goto_5

    .line 176
    :cond_7
    move v9, v8

    .line 177
    :goto_5
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v11

    .line 181
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 182
    .line 183
    if-nez v9, :cond_8

    .line 184
    .line 185
    if-ne v11, v12, :cond_9

    .line 186
    .line 187
    :cond_8
    new-instance v11, LG5/d;

    .line 188
    .line 189
    const/4 v9, 0x7

    .line 190
    invoke-direct {v11, v13, v9}, LG5/d;-><init>(Ljava/lang/Object;I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v10, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    :cond_9
    check-cast v11, Loi/a;

    .line 197
    .line 198
    invoke-virtual {v10, v8}, Lz0/q;->Y(Z)V

    .line 199
    .line 200
    .line 201
    const v9, 0x7f14022f

    .line 202
    .line 203
    .line 204
    invoke-static {v10, v9}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v9

    .line 208
    move/from16 v18, v7

    .line 209
    .line 210
    sget v7, Lla/g2;->a:F

    .line 211
    .line 212
    shl-int/lit8 v0, v0, 0x9

    .line 213
    .line 214
    and-int/lit16 v0, v0, 0x1c00

    .line 215
    .line 216
    const v19, 0x30030

    .line 217
    .line 218
    .line 219
    or-int v19, v0, v19

    .line 220
    .line 221
    move/from16 v20, v8

    .line 222
    .line 223
    const/4 v8, 0x0

    .line 224
    move/from16 v21, v6

    .line 225
    .line 226
    move-wide/from16 v24, v1

    .line 227
    .line 228
    move-object v1, v5

    .line 229
    move-wide/from16 v5, v24

    .line 230
    .line 231
    move-object v2, v9

    .line 232
    iget-boolean v9, v13, Lla/v0;->l:Z

    .line 233
    .line 234
    move-object/from16 v22, v1

    .line 235
    .line 236
    const v1, 0x7f08036c

    .line 237
    .line 238
    .line 239
    move-object/from16 v23, v12

    .line 240
    .line 241
    const/16 v12, 0x40

    .line 242
    .line 243
    move/from16 v18, v0

    .line 244
    .line 245
    move-object v0, v11

    .line 246
    move/from16 v11, v19

    .line 247
    .line 248
    move/from16 v14, v21

    .line 249
    .line 250
    move-object/from16 v15, v22

    .line 251
    .line 252
    move-object/from16 v13, v23

    .line 253
    .line 254
    invoke-static/range {v0 .. v12}, Lla/t0;->a(Loi/a;ILjava/lang/String;JJFLO0/i;ZLz0/n;II)V

    .line 255
    .line 256
    .line 257
    move-wide/from16 v19, v5

    .line 258
    .line 259
    move/from16 v21, v7

    .line 260
    .line 261
    sget v0, Lla/g2;->c:F

    .line 262
    .line 263
    invoke-static {v15, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-static {v1, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 268
    .line 269
    .line 270
    const v1, 0x67f99801

    .line 271
    .line 272
    .line 273
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 274
    .line 275
    .line 276
    const/16 v1, 0x20

    .line 277
    .line 278
    if-ne v14, v1, :cond_a

    .line 279
    .line 280
    const/4 v7, 0x1

    .line 281
    goto :goto_6

    .line 282
    :cond_a
    const/4 v7, 0x0

    .line 283
    :goto_6
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    if-nez v7, :cond_c

    .line 288
    .line 289
    if-ne v1, v13, :cond_b

    .line 290
    .line 291
    goto :goto_7

    .line 292
    :cond_b
    move-object/from16 v3, p2

    .line 293
    .line 294
    goto :goto_8

    .line 295
    :cond_c
    :goto_7
    new-instance v1, LG5/e;

    .line 296
    .line 297
    const/16 v2, 0x8

    .line 298
    .line 299
    move-object/from16 v3, p2

    .line 300
    .line 301
    invoke-direct {v1, v3, v2}, LG5/e;-><init>(Ljava/lang/Object;I)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v10, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    :goto_8
    check-cast v1, Loi/a;

    .line 308
    .line 309
    const/4 v2, 0x0

    .line 310
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 311
    .line 312
    .line 313
    const v4, 0x7f1407d1

    .line 314
    .line 315
    .line 316
    invoke-static {v10, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    sget v7, Lla/g2;->b:F

    .line 321
    .line 322
    move v5, v0

    .line 323
    move-object v0, v1

    .line 324
    const v1, 0x7f08036d

    .line 325
    .line 326
    .line 327
    const/4 v8, 0x0

    .line 328
    const/4 v9, 0x0

    .line 329
    const/16 v12, 0xc0

    .line 330
    .line 331
    move-object v2, v4

    .line 332
    move-object/from16 v23, v13

    .line 333
    .line 334
    move-wide/from16 v3, p0

    .line 335
    .line 336
    move v13, v5

    .line 337
    move-wide/from16 v5, v16

    .line 338
    .line 339
    invoke-static/range {v0 .. v12}, Lla/t0;->a(Loi/a;ILjava/lang/String;JJFLO0/i;ZLz0/n;II)V

    .line 340
    .line 341
    .line 342
    invoke-static {v15, v13}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-static {v0, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 347
    .line 348
    .line 349
    const v0, 0x67f9cd45

    .line 350
    .line 351
    .line 352
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 353
    .line 354
    .line 355
    const/16 v1, 0x20

    .line 356
    .line 357
    if-ne v14, v1, :cond_d

    .line 358
    .line 359
    const/4 v7, 0x1

    .line 360
    goto :goto_9

    .line 361
    :cond_d
    const/4 v7, 0x0

    .line 362
    :goto_9
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    if-nez v7, :cond_f

    .line 367
    .line 368
    move-object/from16 v13, v23

    .line 369
    .line 370
    if-ne v0, v13, :cond_e

    .line 371
    .line 372
    goto :goto_a

    .line 373
    :cond_e
    move-object/from16 v13, p2

    .line 374
    .line 375
    goto :goto_b

    .line 376
    :cond_f
    :goto_a
    new-instance v0, LG5/f;

    .line 377
    .line 378
    const/16 v1, 0xa

    .line 379
    .line 380
    move-object/from16 v13, p2

    .line 381
    .line 382
    invoke-direct {v0, v13, v1}, LG5/f;-><init>(Ljava/lang/Object;I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 386
    .line 387
    .line 388
    :goto_b
    check-cast v0, Loi/a;

    .line 389
    .line 390
    const/4 v2, 0x0

    .line 391
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 392
    .line 393
    .line 394
    iget-boolean v1, v13, Lla/v0;->k:Z

    .line 395
    .line 396
    if-eqz v1, :cond_10

    .line 397
    .line 398
    const v3, 0x7f0805e6

    .line 399
    .line 400
    .line 401
    goto :goto_c

    .line 402
    :cond_10
    const v3, 0x7f0805e5

    .line 403
    .line 404
    .line 405
    :goto_c
    if-eqz v1, :cond_11

    .line 406
    .line 407
    const v1, -0x68bd3486

    .line 408
    .line 409
    .line 410
    const v4, 0x7f140b6e

    .line 411
    .line 412
    .line 413
    invoke-static {v10, v1, v4, v10, v2}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    :goto_d
    move-object v2, v1

    .line 418
    goto :goto_e

    .line 419
    :cond_11
    const v1, -0x68bbf381

    .line 420
    .line 421
    .line 422
    const v4, 0x7f140558

    .line 423
    .line 424
    .line 425
    invoke-static {v10, v1, v4, v10, v2}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    goto :goto_d

    .line 430
    :goto_e
    const/high16 v1, 0x30000

    .line 431
    .line 432
    or-int v11, v18, v1

    .line 433
    .line 434
    const/4 v8, 0x0

    .line 435
    iget-boolean v9, v13, Lla/v0;->m:Z

    .line 436
    .line 437
    const/16 v12, 0x40

    .line 438
    .line 439
    move v1, v3

    .line 440
    move-wide/from16 v5, v19

    .line 441
    .line 442
    move/from16 v7, v21

    .line 443
    .line 444
    move-wide/from16 v3, p0

    .line 445
    .line 446
    invoke-static/range {v0 .. v12}, Lla/t0;->a(Loi/a;ILjava/lang/String;JJFLO0/i;ZLz0/n;II)V

    .line 447
    .line 448
    .line 449
    const/4 v0, 0x1

    .line 450
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 451
    .line 452
    .line 453
    :goto_f
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    if-eqz v0, :cond_12

    .line 458
    .line 459
    new-instance v1, Lla/J0;

    .line 460
    .line 461
    move/from16 v14, p4

    .line 462
    .line 463
    invoke-direct {v1, v3, v4, v13, v14}, Lla/J0;-><init>(JLla/v0;I)V

    .line 464
    .line 465
    .line 466
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 467
    .line 468
    :cond_12
    return-void
.end method

.method public static final b(Lla/v0;Lla/i2;LO0/i$a;FLz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v8, p5

    .line 4
    .line 5
    const v1, 0x320a7432

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p4

    .line 9
    .line 10
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v6

    .line 14
    and-int/lit8 v1, v8, 0x6

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v6, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v1, v2

    .line 28
    :goto_0
    or-int/2addr v1, v8

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v1, v8

    .line 31
    :goto_1
    and-int/lit8 v3, v8, 0x30

    .line 32
    .line 33
    if-nez v3, :cond_3

    .line 34
    .line 35
    move-object/from16 v3, p1

    .line 36
    .line 37
    invoke-virtual {v6, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    const/16 v4, 0x20

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v4, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v1, v4

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    move-object/from16 v3, p1

    .line 51
    .line 52
    :goto_3
    or-int/lit16 v1, v1, 0x180

    .line 53
    .line 54
    and-int/lit16 v4, v8, 0xc00

    .line 55
    .line 56
    if-nez v4, :cond_5

    .line 57
    .line 58
    move/from16 v4, p3

    .line 59
    .line 60
    invoke-virtual {v6, v4}, Lz0/q;->d(F)Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_4

    .line 65
    .line 66
    const/16 v5, 0x800

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_4
    const/16 v5, 0x400

    .line 70
    .line 71
    :goto_4
    or-int/2addr v1, v5

    .line 72
    goto :goto_5

    .line 73
    :cond_5
    move/from16 v4, p3

    .line 74
    .line 75
    :goto_5
    and-int/lit16 v5, v1, 0x493

    .line 76
    .line 77
    const/16 v7, 0x492

    .line 78
    .line 79
    if-ne v5, v7, :cond_7

    .line 80
    .line 81
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-nez v5, :cond_6

    .line 86
    .line 87
    goto :goto_6

    .line 88
    :cond_6
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 89
    .line 90
    .line 91
    move-object/from16 v3, p2

    .line 92
    .line 93
    goto/16 :goto_b

    .line 94
    .line 95
    :cond_7
    :goto_6
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 96
    .line 97
    iget-object v5, v0, Lla/v0;->b:Ljava/lang/String;

    .line 98
    .line 99
    const/4 v10, 0x1

    .line 100
    const/4 v7, 0x0

    .line 101
    if-eqz v5, :cond_8

    .line 102
    .line 103
    invoke-static {v5}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    if-eqz v5, :cond_9

    .line 108
    .line 109
    :cond_8
    iget-object v5, v0, Lla/v0;->d:Ljava/lang/String;

    .line 110
    .line 111
    if-eqz v5, :cond_a

    .line 112
    .line 113
    invoke-static {v5}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_9

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_9
    move v5, v10

    .line 121
    goto :goto_8

    .line 122
    :cond_a
    :goto_7
    move v5, v7

    .line 123
    :goto_8
    const v11, 0x12056e0c

    .line 124
    .line 125
    .line 126
    invoke-virtual {v6, v11}, Lz0/q;->P(I)V

    .line 127
    .line 128
    .line 129
    if-eqz v5, :cond_b

    .line 130
    .line 131
    const-wide/16 v11, 0x0

    .line 132
    .line 133
    invoke-static {v11, v12, v6, v10}, LRb/a;->a(JLz0/n;I)J

    .line 134
    .line 135
    .line 136
    move-result-wide v11

    .line 137
    goto :goto_9

    .line 138
    :cond_b
    sget-wide v11, LV0/y;->h:J

    .line 139
    .line 140
    :goto_9
    invoke-virtual {v6, v7}, Lz0/q;->Y(Z)V

    .line 141
    .line 142
    .line 143
    const/high16 v5, 0x3f800000    # 1.0f

    .line 144
    .line 145
    invoke-static {v9, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 146
    .line 147
    .line 148
    move-result-object v13

    .line 149
    sget-object v14, LO0/c$a;->j:LO0/e$b;

    .line 150
    .line 151
    invoke-static {v13, v14, v2}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    const v13, 0x1205f539

    .line 156
    .line 157
    .line 158
    invoke-virtual {v6, v13}, Lz0/q;->P(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v13

    .line 165
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 166
    .line 167
    if-ne v13, v14, :cond_c

    .line 168
    .line 169
    new-instance v13, LI/e1;

    .line 170
    .line 171
    const/4 v14, 0x7

    .line 172
    invoke-direct {v13, v14}, LI/e1;-><init>(I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v6, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_c
    check-cast v13, Loi/l;

    .line 179
    .line 180
    invoke-virtual {v6, v7}, Lz0/q;->Y(Z)V

    .line 181
    .line 182
    .line 183
    invoke-static {v2, v13}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    sget-object v13, LO0/c$a;->a:LO0/e;

    .line 188
    .line 189
    invoke-static {v13, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 190
    .line 191
    .line 192
    move-result-object v7

    .line 193
    iget-wide v13, v6, Lz0/q;->T:J

    .line 194
    .line 195
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 196
    .line 197
    .line 198
    move-result v13

    .line 199
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 200
    .line 201
    .line 202
    move-result-object v14

    .line 203
    invoke-static {v2, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 208
    .line 209
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 213
    .line 214
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 215
    .line 216
    .line 217
    iget-boolean v10, v6, Lz0/q;->S:Z

    .line 218
    .line 219
    if-eqz v10, :cond_d

    .line 220
    .line 221
    invoke-virtual {v6, v15}, Lz0/q;->H(Loi/a;)V

    .line 222
    .line 223
    .line 224
    goto :goto_a

    .line 225
    :cond_d
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 226
    .line 227
    .line 228
    :goto_a
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 229
    .line 230
    invoke-static {v7, v10, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 231
    .line 232
    .line 233
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 234
    .line 235
    invoke-static {v14, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 236
    .line 237
    .line 238
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 243
    .line 244
    invoke-static {v6, v7, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 245
    .line 246
    .line 247
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 248
    .line 249
    invoke-static {v6, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 250
    .line 251
    .line 252
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 253
    .line 254
    invoke-static {v2, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 255
    .line 256
    .line 257
    sget-object v2, LV0/a0;->a:LV0/a0$a;

    .line 258
    .line 259
    invoke-static {v9, v11, v12, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    invoke-static {v2, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    and-int/lit8 v5, v1, 0xe

    .line 268
    .line 269
    shl-int/lit8 v1, v1, 0x3

    .line 270
    .line 271
    and-int/lit16 v7, v1, 0x380

    .line 272
    .line 273
    or-int/2addr v5, v7

    .line 274
    const v7, 0xe000

    .line 275
    .line 276
    .line 277
    and-int/2addr v1, v7

    .line 278
    or-int v7, v5, v1

    .line 279
    .line 280
    move v5, v4

    .line 281
    move-object v4, v2

    .line 282
    move-wide v1, v11

    .line 283
    invoke-static/range {v0 .. v7}, Lla/T0;->c(Lla/v0;JLla/i2;LO0/i;FLz0/n;I)V

    .line 284
    .line 285
    .line 286
    const/4 v0, 0x1

    .line 287
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 288
    .line 289
    .line 290
    move-object v3, v9

    .line 291
    :goto_b
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 292
    .line 293
    .line 294
    move-result-object v6

    .line 295
    if-eqz v6, :cond_e

    .line 296
    .line 297
    new-instance v0, Lla/L0;

    .line 298
    .line 299
    move-object/from16 v1, p0

    .line 300
    .line 301
    move-object/from16 v2, p1

    .line 302
    .line 303
    move/from16 v4, p3

    .line 304
    .line 305
    move v5, v8

    .line 306
    invoke-direct/range {v0 .. v5}, Lla/L0;-><init>(Lla/v0;Lla/i2;LO0/i$a;FI)V

    .line 307
    .line 308
    .line 309
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 310
    .line 311
    :cond_e
    return-void
.end method

.method public static final c(Lla/v0;JLla/i2;LO0/i;FLz0/n;I)V
    .locals 11

    .line 1
    move/from16 v7, p7

    .line 2
    .line 3
    const v0, -0x11c78bc1

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p6

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    and-int/lit8 v0, v7, 0x6

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v0, v1

    .line 26
    :goto_0
    or-int/2addr v0, v7

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v0, v7

    .line 29
    :goto_1
    and-int/lit8 v2, v7, 0x30

    .line 30
    .line 31
    if-nez v2, :cond_3

    .line 32
    .line 33
    invoke-virtual {v4, p1, p2}, Lz0/q;->f(J)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    const/16 v2, 0x20

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const/16 v2, 0x10

    .line 43
    .line 44
    :goto_2
    or-int/2addr v0, v2

    .line 45
    :cond_3
    and-int/lit16 v2, v7, 0x180

    .line 46
    .line 47
    if-nez v2, :cond_5

    .line 48
    .line 49
    invoke-virtual {v4, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_4

    .line 54
    .line 55
    const/16 v3, 0x100

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    const/16 v3, 0x80

    .line 59
    .line 60
    :goto_3
    or-int/2addr v0, v3

    .line 61
    :cond_5
    and-int/lit16 v3, v7, 0xc00

    .line 62
    .line 63
    if-nez v3, :cond_7

    .line 64
    .line 65
    invoke-virtual {v4, p4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_6

    .line 70
    .line 71
    const/16 v3, 0x800

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_6
    const/16 v3, 0x400

    .line 75
    .line 76
    :goto_4
    or-int/2addr v0, v3

    .line 77
    :cond_7
    and-int/lit16 v3, v7, 0x6000

    .line 78
    .line 79
    move/from16 v6, p5

    .line 80
    .line 81
    if-nez v3, :cond_9

    .line 82
    .line 83
    invoke-virtual {v4, v6}, Lz0/q;->d(F)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_8

    .line 88
    .line 89
    const/16 v3, 0x4000

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_8
    const/16 v3, 0x2000

    .line 93
    .line 94
    :goto_5
    or-int/2addr v0, v3

    .line 95
    :cond_9
    and-int/lit16 v0, v0, 0x2493

    .line 96
    .line 97
    const/16 v3, 0x2492

    .line 98
    .line 99
    if-ne v0, v3, :cond_b

    .line 100
    .line 101
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_a

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_a
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 109
    .line 110
    .line 111
    goto/16 :goto_b

    .line 112
    .line 113
    :cond_b
    :goto_6
    iget-object v0, p0, Lla/v0;->b:Ljava/lang/String;

    .line 114
    .line 115
    const/4 v3, 0x1

    .line 116
    const/4 v8, 0x0

    .line 117
    if-eqz v0, :cond_d

    .line 118
    .line 119
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_c

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_c
    move v0, v8

    .line 127
    goto :goto_8

    .line 128
    :cond_d
    :goto_7
    move v0, v3

    .line 129
    :goto_8
    iget-object v9, p0, Lla/v0;->d:Ljava/lang/String;

    .line 130
    .line 131
    if-eqz v9, :cond_e

    .line 132
    .line 133
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    if-eqz v9, :cond_f

    .line 138
    .line 139
    :cond_e
    move v8, v3

    .line 140
    :cond_f
    if-eqz v0, :cond_10

    .line 141
    .line 142
    if-eqz v8, :cond_10

    .line 143
    .line 144
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    if-eqz v8, :cond_13

    .line 149
    .line 150
    new-instance v0, Lla/E0;

    .line 151
    .line 152
    move-object v1, p0

    .line 153
    move-wide v2, p1

    .line 154
    move-object v4, p3

    .line 155
    move-object v5, p4

    .line 156
    invoke-direct/range {v0 .. v7}, Lla/E0;-><init>(Lla/v0;JLla/i2;LO0/i;FI)V

    .line 157
    .line 158
    .line 159
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 160
    .line 161
    return-void

    .line 162
    :cond_10
    sget-object v2, Lla/T0$a;->a:[I

    .line 163
    .line 164
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    aget v2, v2, v5

    .line 169
    .line 170
    if-eq v2, v3, :cond_12

    .line 171
    .line 172
    if-ne v2, v1, :cond_11

    .line 173
    .line 174
    sget-object v1, Lla/T0;->b:Lla/j2;

    .line 175
    .line 176
    :goto_9
    move-object v6, v1

    .line 177
    goto :goto_a

    .line 178
    :cond_11
    new-instance p0, Lai/n;

    .line 179
    .line 180
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 181
    .line 182
    .line 183
    throw p0

    .line 184
    :cond_12
    sget-object v1, Lla/T0;->a:Lla/j2;

    .line 185
    .line 186
    goto :goto_9

    .line 187
    :goto_a
    const/high16 v1, 0x3f800000    # 1.0f

    .line 188
    .line 189
    invoke-static {p4, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    sget-object v2, LO0/c$a;->j:LO0/e$b;

    .line 194
    .line 195
    invoke-static {v1, v2, v3}, LS/f1;->u(LO0/i;LO0/c$c;Z)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    new-instance v5, Lla/S0;

    .line 200
    .line 201
    move-object v8, p0

    .line 202
    move-wide v9, p1

    .line 203
    move/from16 v7, p5

    .line 204
    .line 205
    invoke-direct/range {v5 .. v10}, Lla/S0;-><init>(Lla/j2;FLla/v0;J)V

    .line 206
    .line 207
    .line 208
    const v2, 0x25429615

    .line 209
    .line 210
    .line 211
    invoke-static {v2, v3, v5, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    const/4 v6, 0x6

    .line 216
    const/4 v2, 0x0

    .line 217
    const/16 v5, 0xc00

    .line 218
    .line 219
    invoke-static/range {v1 .. v6}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 220
    .line 221
    .line 222
    :goto_b
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    if-eqz v8, :cond_13

    .line 227
    .line 228
    new-instance v0, Lla/K0;

    .line 229
    .line 230
    move-object v1, p0

    .line 231
    move-wide v2, p1

    .line 232
    move-object v4, p3

    .line 233
    move-object v5, p4

    .line 234
    move/from16 v6, p5

    .line 235
    .line 236
    move/from16 v7, p7

    .line 237
    .line 238
    invoke-direct/range {v0 .. v7}, Lla/K0;-><init>(Lla/v0;JLla/i2;LO0/i;FI)V

    .line 239
    .line 240
    .line 241
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 242
    .line 243
    :cond_13
    return-void
.end method

.method public static final d(Lla/v0;LO0/i$a;Lz0/n;I)V
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v2, 0x5868945b

    .line 4
    .line 5
    .line 6
    move-object/from16 v3, p2

    .line 7
    .line 8
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v7

    .line 12
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v2, 0x2

    .line 21
    :goto_0
    or-int v2, p3, v2

    .line 22
    .line 23
    const/16 v3, 0x30

    .line 24
    .line 25
    or-int/2addr v2, v3

    .line 26
    and-int/lit8 v4, v2, 0x13

    .line 27
    .line 28
    const/16 v5, 0x12

    .line 29
    .line 30
    if-ne v4, v5, :cond_2

    .line 31
    .line 32
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-nez v4, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 40
    .line 41
    .line 42
    move-object/from16 v2, p1

    .line 43
    .line 44
    goto/16 :goto_e

    .line 45
    .line 46
    :cond_2
    :goto_1
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 47
    .line 48
    invoke-static {v7}, LRb/a;->b(Lz0/n;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v5

    .line 52
    const/4 v9, 0x0

    .line 53
    iget-object v10, v0, Lla/v0;->e:Ljava/lang/String;

    .line 54
    .line 55
    if-eqz v10, :cond_4

    .line 56
    .line 57
    invoke-static {v10}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    if-eqz v10, :cond_3

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    move/from16 v20, v9

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    :goto_2
    const/16 v20, 0x1

    .line 68
    .line 69
    :goto_3
    iget-object v10, v0, Lla/v0;->b:Ljava/lang/String;

    .line 70
    .line 71
    if-eqz v10, :cond_6

    .line 72
    .line 73
    invoke-static {v10}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    if-eqz v10, :cond_5

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_5
    move v10, v9

    .line 81
    goto :goto_5

    .line 82
    :cond_6
    :goto_4
    const/4 v10, 0x1

    .line 83
    :goto_5
    invoke-static {v7}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 84
    .line 85
    .line 86
    move-result-object v21

    .line 87
    const/high16 v11, 0x3f800000    # 1.0f

    .line 88
    .line 89
    invoke-static {v4, v11}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 90
    .line 91
    .line 92
    move-result-object v12

    .line 93
    sget-object v13, LO0/c$a;->a:LO0/e;

    .line 94
    .line 95
    invoke-static {v13, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 96
    .line 97
    .line 98
    move-result-object v14

    .line 99
    iget-wide v8, v7, Lz0/q;->T:J

    .line 100
    .line 101
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    invoke-static {v12, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 110
    .line 111
    .line 112
    move-result-object v12

    .line 113
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 114
    .line 115
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 119
    .line 120
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 121
    .line 122
    .line 123
    iget-boolean v3, v7, Lz0/q;->S:Z

    .line 124
    .line 125
    if-eqz v3, :cond_7

    .line 126
    .line 127
    invoke-virtual {v7, v15}, Lz0/q;->H(Loi/a;)V

    .line 128
    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_7
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 132
    .line 133
    .line 134
    :goto_6
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 135
    .line 136
    invoke-static {v14, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    sget-object v14, Lo1/g$a;->e:Lo1/g$a$e;

    .line 140
    .line 141
    invoke-static {v9, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 142
    .line 143
    .line 144
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 149
    .line 150
    invoke-static {v7, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 151
    .line 152
    .line 153
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 154
    .line 155
    invoke-static {v7, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 156
    .line 157
    .line 158
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 159
    .line 160
    invoke-static {v12, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 161
    .line 162
    .line 163
    sget-object v12, LS/q;->a:LS/q;

    .line 164
    .line 165
    move/from16 v22, v2

    .line 166
    .line 167
    move-wide/from16 v18, v5

    .line 168
    .line 169
    const/high16 v2, 0x3f800000    # 1.0f

    .line 170
    .line 171
    invoke-static {v4, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    sget-object v2, LO0/c$a;->b:LO0/e;

    .line 176
    .line 177
    invoke-virtual {v12, v5, v2}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    sget-object v5, LO0/c$a;->n:LO0/e$a;

    .line 182
    .line 183
    sget-object v6, LS/e;->c:LS/e$l;

    .line 184
    .line 185
    const/16 v12, 0x30

    .line 186
    .line 187
    invoke-static {v6, v5, v7, v12}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    move-object v6, v13

    .line 192
    iget-wide v12, v7, Lz0/q;->T:J

    .line 193
    .line 194
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 195
    .line 196
    .line 197
    move-result v12

    .line 198
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 199
    .line 200
    .line 201
    move-result-object v13

    .line 202
    invoke-static {v2, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 207
    .line 208
    .line 209
    move-object/from16 v16, v6

    .line 210
    .line 211
    iget-boolean v6, v7, Lz0/q;->S:Z

    .line 212
    .line 213
    if-eqz v6, :cond_8

    .line 214
    .line 215
    invoke-virtual {v7, v15}, Lz0/q;->H(Loi/a;)V

    .line 216
    .line 217
    .line 218
    goto :goto_7

    .line 219
    :cond_8
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 220
    .line 221
    .line 222
    :goto_7
    invoke-static {v5, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 223
    .line 224
    .line 225
    invoke-static {v13, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 226
    .line 227
    .line 228
    invoke-static {v12, v7, v9, v7, v8}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 229
    .line 230
    .line 231
    invoke-static {v2, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 232
    .line 233
    .line 234
    sget v2, Lla/K1;->a:F

    .line 235
    .line 236
    invoke-static {v4, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-static {v2, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 241
    .line 242
    .line 243
    const v2, -0xc40ac93

    .line 244
    .line 245
    .line 246
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    .line 247
    .line 248
    .line 249
    iget-object v2, v0, Lla/v0;->n:Ljava/lang/String;

    .line 250
    .line 251
    if-nez v10, :cond_b

    .line 252
    .line 253
    sget v5, Lla/K1;->b:F

    .line 254
    .line 255
    invoke-static {v4, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 256
    .line 257
    .line 258
    move-result-object v5

    .line 259
    sget-object v6, La0/h;->a:La0/g;

    .line 260
    .line 261
    invoke-static {v5, v6}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    move-object/from16 v10, v16

    .line 266
    .line 267
    const/4 v6, 0x0

    .line 268
    invoke-static {v10, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 269
    .line 270
    .line 271
    move-result-object v10

    .line 272
    iget-wide v12, v7, Lz0/q;->T:J

    .line 273
    .line 274
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 275
    .line 276
    .line 277
    move-result v6

    .line 278
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 279
    .line 280
    .line 281
    move-result-object v12

    .line 282
    invoke-static {v5, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 283
    .line 284
    .line 285
    move-result-object v5

    .line 286
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 287
    .line 288
    .line 289
    iget-boolean v13, v7, Lz0/q;->S:Z

    .line 290
    .line 291
    if-eqz v13, :cond_9

    .line 292
    .line 293
    invoke-virtual {v7, v15}, Lz0/q;->H(Loi/a;)V

    .line 294
    .line 295
    .line 296
    goto :goto_8

    .line 297
    :cond_9
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 298
    .line 299
    .line 300
    :goto_8
    invoke-static {v10, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 301
    .line 302
    .line 303
    invoke-static {v12, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 304
    .line 305
    .line 306
    invoke-static {v6, v7, v9, v7, v8}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 307
    .line 308
    .line 309
    invoke-static {v5, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 310
    .line 311
    .line 312
    sget-object v8, Lm1/k$a;->a:Lm1/k$a$a;

    .line 313
    .line 314
    iget v3, v0, Lla/v0;->f:I

    .line 315
    .line 316
    const/4 v6, 0x0

    .line 317
    invoke-static {v3, v7, v6}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 318
    .line 319
    .line 320
    move-result-object v13

    .line 321
    const/high16 v3, 0x3f800000    # 1.0f

    .line 322
    .line 323
    invoke-static {v4, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    const/4 v15, 0x0

    .line 328
    const v17, 0x30006

    .line 329
    .line 330
    .line 331
    move-object v5, v4

    .line 332
    const/4 v4, 0x0

    .line 333
    move-object v9, v5

    .line 334
    iget-object v5, v0, Lla/v0;->b:Ljava/lang/String;

    .line 335
    .line 336
    move v10, v6

    .line 337
    const/4 v6, 0x0

    .line 338
    move-object/from16 v16, v7

    .line 339
    .line 340
    const/4 v7, 0x0

    .line 341
    move-object v11, v9

    .line 342
    const/4 v9, 0x0

    .line 343
    move v12, v10

    .line 344
    const/4 v10, 0x0

    .line 345
    move-object v14, v11

    .line 346
    const/4 v11, 0x0

    .line 347
    move/from16 v23, v12

    .line 348
    .line 349
    const/4 v12, 0x0

    .line 350
    move-object/from16 v24, v14

    .line 351
    .line 352
    const/4 v14, 0x0

    .line 353
    move-wide/from16 v25, v18

    .line 354
    .line 355
    const/16 v18, 0x8

    .line 356
    .line 357
    const/16 v19, 0x1bda

    .line 358
    .line 359
    move-object/from16 p2, v2

    .line 360
    .line 361
    move-object/from16 v2, v24

    .line 362
    .line 363
    move-wide/from16 v27, v25

    .line 364
    .line 365
    const/4 v1, 0x1

    .line 366
    invoke-static/range {v3 .. v19}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 367
    .line 368
    .line 369
    move-object/from16 v7, v16

    .line 370
    .line 371
    invoke-virtual {v7, v1}, Lz0/q;->Y(Z)V

    .line 372
    .line 373
    .line 374
    if-eqz p2, :cond_a

    .line 375
    .line 376
    sget v3, Lla/K1;->d:F

    .line 377
    .line 378
    goto :goto_9

    .line 379
    :cond_a
    sget v3, Lla/K1;->c:F

    .line 380
    .line 381
    :goto_9
    invoke-static {v2, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    invoke-static {v3, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 386
    .line 387
    .line 388
    :goto_a
    const/4 v9, 0x0

    .line 389
    goto :goto_b

    .line 390
    :cond_b
    move-object/from16 p2, v2

    .line 391
    .line 392
    move-object v2, v4

    .line 393
    move-wide/from16 v27, v18

    .line 394
    .line 395
    const/4 v1, 0x1

    .line 396
    goto :goto_a

    .line 397
    :goto_b
    invoke-virtual {v7, v9}, Lz0/q;->Y(Z)V

    .line 398
    .line 399
    .line 400
    const v3, -0xc403b9d

    .line 401
    .line 402
    .line 403
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 404
    .line 405
    .line 406
    if-eqz p2, :cond_c

    .line 407
    .line 408
    const/4 v3, 0x0

    .line 409
    iget-object v6, v0, Lla/v0;->o:Loi/a;

    .line 410
    .line 411
    const/4 v8, 0x0

    .line 412
    move-object/from16 v4, p2

    .line 413
    .line 414
    move-object/from16 v5, v21

    .line 415
    .line 416
    invoke-static/range {v3 .. v8}, Lla/t0;->c(LO0/i$a;Ljava/lang/String;Lmh/w;Loi/a;Lz0/n;I)V

    .line 417
    .line 418
    .line 419
    sget v3, Lla/K1;->e:F

    .line 420
    .line 421
    invoke-static {v2, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 422
    .line 423
    .line 424
    move-result-object v3

    .line 425
    invoke-static {v3, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 426
    .line 427
    .line 428
    :cond_c
    invoke-virtual {v7, v9}, Lz0/q;->Y(Z)V

    .line 429
    .line 430
    .line 431
    if-nez v20, :cond_d

    .line 432
    .line 433
    const v3, -0x7bc14068

    .line 434
    .line 435
    .line 436
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 437
    .line 438
    .line 439
    sget v3, Lla/g2;->d:F

    .line 440
    .line 441
    invoke-static {v2, v3}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    sget v4, Lla/g2;->e:F

    .line 446
    .line 447
    const/4 v5, 0x0

    .line 448
    invoke-static {v3, v5, v4, v1}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 449
    .line 450
    .line 451
    move-result-object v3

    .line 452
    sget-object v8, Lm1/k$a;->b:Lm1/k$a$e;

    .line 453
    .line 454
    sget-object v4, Lcom/apple/android/music/common/coil/a;->PNG:Lcom/apple/android/music/common/coil/a;

    .line 455
    .line 456
    invoke-virtual {v4}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    sget-object v5, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 461
    .line 462
    invoke-virtual {v5}, Lj7/a;->a()Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v6

    .line 466
    const/4 v15, 0x0

    .line 467
    const v17, 0x36036

    .line 468
    .line 469
    .line 470
    move-object/from16 v16, v7

    .line 471
    .line 472
    move-object v7, v4

    .line 473
    const/high16 v4, 0x40400000    # 3.0f

    .line 474
    .line 475
    iget-object v5, v0, Lla/v0;->e:Ljava/lang/String;

    .line 476
    .line 477
    move v12, v9

    .line 478
    const/4 v9, 0x0

    .line 479
    const/4 v10, 0x0

    .line 480
    const/4 v11, 0x0

    .line 481
    move/from16 v29, v12

    .line 482
    .line 483
    const/4 v12, 0x0

    .line 484
    const/4 v13, 0x0

    .line 485
    const/4 v14, 0x0

    .line 486
    const/16 v18, 0x0

    .line 487
    .line 488
    const/16 v19, 0x1fc0

    .line 489
    .line 490
    move/from16 v1, v29

    .line 491
    .line 492
    invoke-static/range {v3 .. v19}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 493
    .line 494
    .line 495
    move-object/from16 v7, v16

    .line 496
    .line 497
    invoke-virtual {v7, v1}, Lz0/q;->Y(Z)V

    .line 498
    .line 499
    .line 500
    goto :goto_d

    .line 501
    :cond_d
    move v1, v9

    .line 502
    iget-object v3, v0, Lla/v0;->g:Ljava/lang/String;

    .line 503
    .line 504
    if-eqz v3, :cond_f

    .line 505
    .line 506
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 507
    .line 508
    .line 509
    move-result v4

    .line 510
    if-eqz v4, :cond_e

    .line 511
    .line 512
    goto :goto_c

    .line 513
    :cond_e
    const v4, -0x7bb4980f

    .line 514
    .line 515
    .line 516
    invoke-virtual {v7, v4}, Lz0/q;->P(I)V

    .line 517
    .line 518
    .line 519
    const/4 v4, 0x0

    .line 520
    invoke-static {v1, v4, v3, v7}, Lla/t0;->b(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v7, v1}, Lz0/q;->Y(Z)V

    .line 524
    .line 525
    .line 526
    goto :goto_d

    .line 527
    :cond_f
    :goto_c
    const v3, -0x7bb36f80

    .line 528
    .line 529
    .line 530
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v7, v1}, Lz0/q;->Y(Z)V

    .line 534
    .line 535
    .line 536
    :goto_d
    sget v1, Lla/K1;->f:F

    .line 537
    .line 538
    invoke-static {v2, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 539
    .line 540
    .line 541
    move-result-object v1

    .line 542
    invoke-static {v1, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 543
    .line 544
    .line 545
    shl-int/lit8 v1, v22, 0x3

    .line 546
    .line 547
    and-int/lit8 v1, v1, 0x70

    .line 548
    .line 549
    move-wide/from16 v3, v27

    .line 550
    .line 551
    invoke-static {v3, v4, v0, v7, v1}, Lla/T0;->a(JLla/v0;Lz0/n;I)V

    .line 552
    .line 553
    .line 554
    const/4 v1, 0x1

    .line 555
    invoke-virtual {v7, v1}, Lz0/q;->Y(Z)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v7, v1}, Lz0/q;->Y(Z)V

    .line 559
    .line 560
    .line 561
    :goto_e
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 562
    .line 563
    .line 564
    move-result-object v1

    .line 565
    if-eqz v1, :cond_10

    .line 566
    .line 567
    new-instance v3, Lla/H0;

    .line 568
    .line 569
    move/from16 v4, p3

    .line 570
    .line 571
    invoke-direct {v3, v0, v2, v4}, Lla/H0;-><init>(Lla/v0;LO0/i$a;I)V

    .line 572
    .line 573
    .line 574
    iput-object v3, v1, Lz0/S0;->d:Loi/p;

    .line 575
    .line 576
    :cond_10
    return-void
.end method

.method public static final e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Loi/a;Loi/a;Loi/a;Loi/a;Lz0/n;I)V
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v11, p11

    .line 4
    .line 5
    const v0, -0x4c95616d

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p10

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    and-int/lit8 v2, v11, 0x6

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v11

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v11

    .line 30
    :goto_1
    and-int/lit8 v3, v11, 0x30

    .line 31
    .line 32
    move-object/from16 v14, p1

    .line 33
    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    const/16 v3, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v3, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v2, v3

    .line 48
    :cond_3
    and-int/lit16 v3, v11, 0x180

    .line 49
    .line 50
    if-nez v3, :cond_5

    .line 51
    .line 52
    move-object/from16 v3, p2

    .line 53
    .line 54
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_4

    .line 59
    .line 60
    const/16 v4, 0x100

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v4, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v2, v4

    .line 66
    goto :goto_4

    .line 67
    :cond_5
    move-object/from16 v3, p2

    .line 68
    .line 69
    :goto_4
    and-int/lit16 v4, v11, 0xc00

    .line 70
    .line 71
    if-nez v4, :cond_7

    .line 72
    .line 73
    move/from16 v4, p3

    .line 74
    .line 75
    invoke-virtual {v0, v4}, Lz0/q;->c(Z)Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-eqz v5, :cond_6

    .line 80
    .line 81
    const/16 v5, 0x800

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_6
    const/16 v5, 0x400

    .line 85
    .line 86
    :goto_5
    or-int/2addr v2, v5

    .line 87
    goto :goto_6

    .line 88
    :cond_7
    move/from16 v4, p3

    .line 89
    .line 90
    :goto_6
    and-int/lit16 v5, v11, 0x6000

    .line 91
    .line 92
    if-nez v5, :cond_9

    .line 93
    .line 94
    move/from16 v5, p4

    .line 95
    .line 96
    invoke-virtual {v0, v5}, Lz0/q;->c(Z)Z

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    if-eqz v6, :cond_8

    .line 101
    .line 102
    const/16 v6, 0x4000

    .line 103
    .line 104
    goto :goto_7

    .line 105
    :cond_8
    const/16 v6, 0x2000

    .line 106
    .line 107
    :goto_7
    or-int/2addr v2, v6

    .line 108
    goto :goto_8

    .line 109
    :cond_9
    move/from16 v5, p4

    .line 110
    .line 111
    :goto_8
    const/high16 v6, 0x30000

    .line 112
    .line 113
    and-int/2addr v6, v11

    .line 114
    if-nez v6, :cond_b

    .line 115
    .line 116
    move-object/from16 v6, p5

    .line 117
    .line 118
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    if-eqz v7, :cond_a

    .line 123
    .line 124
    const/high16 v7, 0x20000

    .line 125
    .line 126
    goto :goto_9

    .line 127
    :cond_a
    const/high16 v7, 0x10000

    .line 128
    .line 129
    :goto_9
    or-int/2addr v2, v7

    .line 130
    goto :goto_a

    .line 131
    :cond_b
    move-object/from16 v6, p5

    .line 132
    .line 133
    :goto_a
    const/high16 v7, 0x180000

    .line 134
    .line 135
    and-int/2addr v7, v11

    .line 136
    if-nez v7, :cond_d

    .line 137
    .line 138
    move-object/from16 v7, p6

    .line 139
    .line 140
    invoke-virtual {v0, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    if-eqz v8, :cond_c

    .line 145
    .line 146
    const/high16 v8, 0x100000

    .line 147
    .line 148
    goto :goto_b

    .line 149
    :cond_c
    const/high16 v8, 0x80000

    .line 150
    .line 151
    :goto_b
    or-int/2addr v2, v8

    .line 152
    goto :goto_c

    .line 153
    :cond_d
    move-object/from16 v7, p6

    .line 154
    .line 155
    :goto_c
    const/high16 v8, 0xc00000

    .line 156
    .line 157
    and-int/2addr v8, v11

    .line 158
    if-nez v8, :cond_f

    .line 159
    .line 160
    move-object/from16 v8, p7

    .line 161
    .line 162
    invoke-virtual {v0, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v9

    .line 166
    if-eqz v9, :cond_e

    .line 167
    .line 168
    const/high16 v9, 0x800000

    .line 169
    .line 170
    goto :goto_d

    .line 171
    :cond_e
    const/high16 v9, 0x400000

    .line 172
    .line 173
    :goto_d
    or-int/2addr v2, v9

    .line 174
    goto :goto_e

    .line 175
    :cond_f
    move-object/from16 v8, p7

    .line 176
    .line 177
    :goto_e
    const/high16 v9, 0x6000000

    .line 178
    .line 179
    and-int/2addr v9, v11

    .line 180
    if-nez v9, :cond_11

    .line 181
    .line 182
    move-object/from16 v9, p8

    .line 183
    .line 184
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v10

    .line 188
    if-eqz v10, :cond_10

    .line 189
    .line 190
    const/high16 v10, 0x4000000

    .line 191
    .line 192
    goto :goto_f

    .line 193
    :cond_10
    const/high16 v10, 0x2000000

    .line 194
    .line 195
    :goto_f
    or-int/2addr v2, v10

    .line 196
    goto :goto_10

    .line 197
    :cond_11
    move-object/from16 v9, p8

    .line 198
    .line 199
    :goto_10
    const/high16 v10, 0x30000000

    .line 200
    .line 201
    and-int/2addr v10, v11

    .line 202
    if-nez v10, :cond_13

    .line 203
    .line 204
    move-object/from16 v10, p9

    .line 205
    .line 206
    invoke-virtual {v0, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v12

    .line 210
    if-eqz v12, :cond_12

    .line 211
    .line 212
    const/high16 v12, 0x20000000

    .line 213
    .line 214
    goto :goto_11

    .line 215
    :cond_12
    const/high16 v12, 0x10000000

    .line 216
    .line 217
    :goto_11
    or-int/2addr v2, v12

    .line 218
    goto :goto_12

    .line 219
    :cond_13
    move-object/from16 v10, p9

    .line 220
    .line 221
    :goto_12
    const v12, 0x12492493

    .line 222
    .line 223
    .line 224
    and-int/2addr v2, v12

    .line 225
    const v12, 0x12492492

    .line 226
    .line 227
    .line 228
    if-ne v2, v12, :cond_15

    .line 229
    .line 230
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 231
    .line 232
    .line 233
    move-result v2

    .line 234
    if-nez v2, :cond_14

    .line 235
    .line 236
    goto :goto_13

    .line 237
    :cond_14
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 238
    .line 239
    .line 240
    goto :goto_18

    .line 241
    :cond_15
    :goto_13
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 242
    .line 243
    .line 244
    and-int/lit8 v2, v11, 0x1

    .line 245
    .line 246
    if-eqz v2, :cond_17

    .line 247
    .line 248
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    if-eqz v2, :cond_16

    .line 253
    .line 254
    goto :goto_14

    .line 255
    :cond_16
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 256
    .line 257
    .line 258
    :cond_17
    :goto_14
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 259
    .line 260
    .line 261
    const/4 v2, 0x0

    .line 262
    if-eqz v1, :cond_18

    .line 263
    .line 264
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v12

    .line 268
    move-object v13, v12

    .line 269
    goto :goto_15

    .line 270
    :cond_18
    move-object v13, v2

    .line 271
    :goto_15
    if-eqz v1, :cond_19

    .line 272
    .line 273
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v12

    .line 277
    move-object/from16 v18, v12

    .line 278
    .line 279
    goto :goto_16

    .line 280
    :cond_19
    move-object/from16 v18, v2

    .line 281
    .line 282
    :goto_16
    if-eqz v1, :cond_1a

    .line 283
    .line 284
    invoke-static {v1}, Lla/f0;->C(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 285
    .line 286
    .line 287
    move-result v15

    .line 288
    const/4 v12, 0x1

    .line 289
    if-ne v15, v12, :cond_1a

    .line 290
    .line 291
    move/from16 v23, v12

    .line 292
    .line 293
    goto :goto_17

    .line 294
    :cond_1a
    const/16 v23, 0x0

    .line 295
    .line 296
    :goto_17
    new-instance v12, Lla/v0;

    .line 297
    .line 298
    const/4 v15, 0x0

    .line 299
    const/16 v16, 0x0

    .line 300
    .line 301
    const/16 v27, 0xc

    .line 302
    .line 303
    move-object/from16 v17, v3

    .line 304
    .line 305
    move/from16 v22, v4

    .line 306
    .line 307
    move/from16 v24, v5

    .line 308
    .line 309
    move-object/from16 v25, v6

    .line 310
    .line 311
    move-object/from16 v19, v7

    .line 312
    .line 313
    move-object/from16 v20, v8

    .line 314
    .line 315
    move-object/from16 v21, v9

    .line 316
    .line 317
    move-object/from16 v26, v10

    .line 318
    .line 319
    const/4 v3, 0x0

    .line 320
    invoke-direct/range {v12 .. v27}, Lla/v0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Loi/a;ZZZLjava/lang/String;Loi/a;I)V

    .line 321
    .line 322
    .line 323
    invoke-static {v12, v2, v0, v3}, Lla/T0;->d(Lla/v0;LO0/i$a;Lz0/n;I)V

    .line 324
    .line 325
    .line 326
    :goto_18
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 327
    .line 328
    .line 329
    move-result-object v12

    .line 330
    if-eqz v12, :cond_1b

    .line 331
    .line 332
    new-instance v0, Lla/F0;

    .line 333
    .line 334
    move-object/from16 v2, p1

    .line 335
    .line 336
    move-object/from16 v3, p2

    .line 337
    .line 338
    move/from16 v4, p3

    .line 339
    .line 340
    move/from16 v5, p4

    .line 341
    .line 342
    move-object/from16 v6, p5

    .line 343
    .line 344
    move-object/from16 v7, p6

    .line 345
    .line 346
    move-object/from16 v8, p7

    .line 347
    .line 348
    move-object/from16 v9, p8

    .line 349
    .line 350
    move-object/from16 v10, p9

    .line 351
    .line 352
    invoke-direct/range {v0 .. v11}, Lla/F0;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Loi/a;Loi/a;Loi/a;Loi/a;I)V

    .line 353
    .line 354
    .line 355
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 356
    .line 357
    :cond_1b
    return-void
.end method

.method public static final f(Lmh/w;FFFJLz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    move/from16 v4, p3

    .line 8
    .line 9
    move-wide/from16 v5, p4

    .line 10
    .line 11
    const v7, 0x288ca7df

    .line 12
    .line 13
    .line 14
    move-object/from16 v8, p6

    .line 15
    .line 16
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v7

    .line 20
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v8

    .line 24
    if-eqz v8, :cond_0

    .line 25
    .line 26
    const/4 v8, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v8, 0x2

    .line 29
    :goto_0
    or-int v8, p7, v8

    .line 30
    .line 31
    invoke-virtual {v7, v2}, Lz0/q;->d(F)Z

    .line 32
    .line 33
    .line 34
    move-result v10

    .line 35
    const/16 v11, 0x20

    .line 36
    .line 37
    if-eqz v10, :cond_1

    .line 38
    .line 39
    move v10, v11

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/16 v10, 0x10

    .line 42
    .line 43
    :goto_1
    or-int/2addr v8, v10

    .line 44
    invoke-virtual {v7, v3}, Lz0/q;->d(F)Z

    .line 45
    .line 46
    .line 47
    move-result v10

    .line 48
    if-eqz v10, :cond_2

    .line 49
    .line 50
    const/16 v10, 0x100

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v10, 0x80

    .line 54
    .line 55
    :goto_2
    or-int/2addr v8, v10

    .line 56
    invoke-virtual {v7, v4}, Lz0/q;->d(F)Z

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    if-eqz v10, :cond_3

    .line 61
    .line 62
    const/16 v10, 0x800

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    const/16 v10, 0x400

    .line 66
    .line 67
    :goto_3
    or-int/2addr v8, v10

    .line 68
    invoke-virtual {v7, v5, v6}, Lz0/q;->f(J)Z

    .line 69
    .line 70
    .line 71
    move-result v10

    .line 72
    if-eqz v10, :cond_4

    .line 73
    .line 74
    const/16 v10, 0x4000

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    const/16 v10, 0x2000

    .line 78
    .line 79
    :goto_4
    or-int/2addr v8, v10

    .line 80
    and-int/lit16 v10, v8, 0x2493

    .line 81
    .line 82
    const/16 v14, 0x2492

    .line 83
    .line 84
    if-ne v10, v14, :cond_6

    .line 85
    .line 86
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 87
    .line 88
    .line 89
    move-result v10

    .line 90
    if-nez v10, :cond_5

    .line 91
    .line 92
    goto :goto_5

    .line 93
    :cond_5
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 94
    .line 95
    .line 96
    move v14, v3

    .line 97
    move v15, v4

    .line 98
    move-wide v10, v5

    .line 99
    move-object v3, v1

    .line 100
    goto/16 :goto_12

    .line 101
    .line 102
    :cond_6
    :goto_5
    invoke-static {v7}, LRb/I;->e(Lz0/n;)Z

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    if-nez v10, :cond_7

    .line 107
    .line 108
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    if-eqz v8, :cond_1b

    .line 113
    .line 114
    new-instance v0, Lla/O0;

    .line 115
    .line 116
    move/from16 v7, p7

    .line 117
    .line 118
    invoke-direct/range {v0 .. v7}, Lla/O0;-><init>(Lmh/w;FFFJI)V

    .line 119
    .line 120
    .line 121
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 122
    .line 123
    return-void

    .line 124
    :cond_7
    sget-object v1, Lp1/o0;->h:Lz0/E1;

    .line 125
    .line 126
    invoke-virtual {v7, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    check-cast v1, LO1/c;

    .line 131
    .line 132
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 133
    .line 134
    invoke-virtual {v7, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v2, Landroid/content/res/Configuration;

    .line 139
    .line 140
    iget v2, v2, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 141
    .line 142
    int-to-float v2, v2

    .line 143
    const/high16 v4, 0x40000000    # 2.0f

    .line 144
    .line 145
    mul-float v5, p1, v4

    .line 146
    .line 147
    invoke-interface {v1, v5}, LO1/c;->A1(F)F

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    invoke-interface {v1, v3}, LO1/c;->A1(F)F

    .line 152
    .line 153
    .line 154
    move-result v10

    .line 155
    sget v14, Lla/p0;->a:F

    .line 156
    .line 157
    const v14, 0x3ecccccd    # 0.4f

    .line 158
    .line 159
    .line 160
    mul-float/2addr v6, v14

    .line 161
    div-float/2addr v10, v4

    .line 162
    div-float/2addr v10, v4

    .line 163
    mul-float/2addr v6, v6

    .line 164
    mul-float/2addr v10, v10

    .line 165
    sub-float/2addr v6, v10

    .line 166
    const/4 v10, 0x0

    .line 167
    cmpl-float v14, v6, v10

    .line 168
    .line 169
    if-lez v14, :cond_8

    .line 170
    .line 171
    float-to-double v14, v6

    .line 172
    invoke-static {v14, v15}, Ljava/lang/Math;->sqrt(D)D

    .line 173
    .line 174
    .line 175
    move-result-wide v14

    .line 176
    double-to-float v6, v14

    .line 177
    goto :goto_6

    .line 178
    :cond_8
    move v6, v10

    .line 179
    :goto_6
    invoke-interface {v1, v6}, LO1/c;->r1(F)F

    .line 180
    .line 181
    .line 182
    move-result v6

    .line 183
    new-instance v14, LO1/f;

    .line 184
    .line 185
    invoke-direct {v14, v2}, LO1/f;-><init>(F)V

    .line 186
    .line 187
    .line 188
    sget v15, Lla/h2;->b:F

    .line 189
    .line 190
    add-float v15, p3, v15

    .line 191
    .line 192
    move/from16 p6, v4

    .line 193
    .line 194
    new-instance v4, LO1/f;

    .line 195
    .line 196
    invoke-direct {v4, v15}, LO1/f;-><init>(F)V

    .line 197
    .line 198
    .line 199
    invoke-static {v14, v4}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    check-cast v4, LO1/f;

    .line 204
    .line 205
    iget v4, v4, LO1/f;->a:F

    .line 206
    .line 207
    sub-float/2addr v4, v6

    .line 208
    new-instance v14, LO1/f;

    .line 209
    .line 210
    invoke-direct {v14, v4}, LO1/f;-><init>(F)V

    .line 211
    .line 212
    .line 213
    const/4 v4, 0x0

    .line 214
    int-to-float v15, v4

    .line 215
    new-instance v9, LO1/f;

    .line 216
    .line 217
    invoke-direct {v9, v15}, LO1/f;-><init>(F)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v14, v9}, LO1/f;->compareTo(Ljava/lang/Object;)I

    .line 221
    .line 222
    .line 223
    move-result v16

    .line 224
    if-gez v16, :cond_9

    .line 225
    .line 226
    move-object v14, v9

    .line 227
    :cond_9
    iget v9, v14, LO1/f;->a:F

    .line 228
    .line 229
    invoke-static {v9, v15}, LO1/f;->a(FF)I

    .line 230
    .line 231
    .line 232
    move-result v14

    .line 233
    if-gtz v14, :cond_a

    .line 234
    .line 235
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    if-eqz v8, :cond_1b

    .line 240
    .line 241
    new-instance v0, Lla/P0;

    .line 242
    .line 243
    move-object/from16 v1, p0

    .line 244
    .line 245
    move/from16 v2, p1

    .line 246
    .line 247
    move/from16 v4, p3

    .line 248
    .line 249
    move-wide/from16 v5, p4

    .line 250
    .line 251
    move/from16 v7, p7

    .line 252
    .line 253
    invoke-direct/range {v0 .. v7}, Lla/P0;-><init>(Lmh/w;FFFJI)V

    .line 254
    .line 255
    .line 256
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 257
    .line 258
    return-void

    .line 259
    :cond_a
    move/from16 v15, p3

    .line 260
    .line 261
    move v14, v3

    .line 262
    move-object/from16 v3, p0

    .line 263
    .line 264
    new-instance v0, LO1/f;

    .line 265
    .line 266
    invoke-direct {v0, v15}, LO1/f;-><init>(F)V

    .line 267
    .line 268
    .line 269
    move/from16 v17, v10

    .line 270
    .line 271
    new-instance v10, LO1/f;

    .line 272
    .line 273
    invoke-direct {v10, v2}, LO1/f;-><init>(F)V

    .line 274
    .line 275
    .line 276
    invoke-static {v0, v10}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    check-cast v0, LO1/f;

    .line 281
    .line 282
    const v2, -0x4f6b14c2

    .line 283
    .line 284
    .line 285
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    and-int/lit8 v10, v8, 0x70

    .line 293
    .line 294
    if-ne v10, v11, :cond_b

    .line 295
    .line 296
    const/16 v18, 0x1

    .line 297
    .line 298
    goto :goto_7

    .line 299
    :cond_b
    move/from16 v18, v4

    .line 300
    .line 301
    :goto_7
    or-int v2, v2, v18

    .line 302
    .line 303
    invoke-virtual {v7, v6}, Lz0/q;->d(F)Z

    .line 304
    .line 305
    .line 306
    move-result v18

    .line 307
    or-int v2, v2, v18

    .line 308
    .line 309
    invoke-virtual {v7, v9}, Lz0/q;->d(F)Z

    .line 310
    .line 311
    .line 312
    move-result v18

    .line 313
    or-int v2, v2, v18

    .line 314
    .line 315
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v13

    .line 319
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 320
    .line 321
    if-nez v2, :cond_c

    .line 322
    .line 323
    if-ne v13, v12, :cond_f

    .line 324
    .line 325
    :cond_c
    invoke-interface {v1, v9}, LO1/c;->A1(F)F

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    sget-object v13, Lla/h2;->a:Ljava/util/List;

    .line 330
    .line 331
    check-cast v13, Ljava/util/Collection;

    .line 332
    .line 333
    new-array v11, v4, [Lkotlin/Pair;

    .line 334
    .line 335
    invoke-interface {v13, v11}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v11

    .line 339
    check-cast v11, [Lkotlin/Pair;

    .line 340
    .line 341
    array-length v13, v11

    .line 342
    invoke-static {v11, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v11

    .line 346
    check-cast v11, [Lkotlin/Pair;

    .line 347
    .line 348
    cmpl-float v13, v2, v17

    .line 349
    .line 350
    if-lez v13, :cond_d

    .line 351
    .line 352
    invoke-interface {v1, v6}, LO1/c;->A1(F)F

    .line 353
    .line 354
    .line 355
    move-result v4

    .line 356
    neg-float v4, v4

    .line 357
    div-float/2addr v4, v2

    .line 358
    goto :goto_8

    .line 359
    :cond_d
    move/from16 v4, v17

    .line 360
    .line 361
    :goto_8
    if-lez v13, :cond_e

    .line 362
    .line 363
    invoke-interface {v1, v5}, LO1/c;->A1(F)F

    .line 364
    .line 365
    .line 366
    move-result v13

    .line 367
    div-float/2addr v13, v2

    .line 368
    goto :goto_9

    .line 369
    :cond_e
    move/from16 v13, v17

    .line 370
    .line 371
    :goto_9
    invoke-static {v11, v4, v13}, Lla/p0;->e([Lkotlin/Pair;FF)Lla/q0;

    .line 372
    .line 373
    .line 374
    move-result-object v13

    .line 375
    invoke-virtual {v7, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 376
    .line 377
    .line 378
    :cond_f
    check-cast v13, LV0/d0;

    .line 379
    .line 380
    const/4 v2, 0x0

    .line 381
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 382
    .line 383
    .line 384
    const v2, -0x4f6a3ab6

    .line 385
    .line 386
    .line 387
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result v2

    .line 394
    iget v0, v0, LO1/f;->a:F

    .line 395
    .line 396
    invoke-virtual {v7, v0}, Lz0/q;->d(F)Z

    .line 397
    .line 398
    .line 399
    move-result v4

    .line 400
    or-int/2addr v2, v4

    .line 401
    const/16 v4, 0x20

    .line 402
    .line 403
    if-ne v10, v4, :cond_10

    .line 404
    .line 405
    const/4 v4, 0x1

    .line 406
    goto :goto_a

    .line 407
    :cond_10
    const/4 v4, 0x0

    .line 408
    :goto_a
    or-int/2addr v2, v4

    .line 409
    and-int/lit16 v4, v8, 0x380

    .line 410
    .line 411
    const/16 v10, 0x100

    .line 412
    .line 413
    if-ne v4, v10, :cond_11

    .line 414
    .line 415
    const/4 v4, 0x1

    .line 416
    goto :goto_b

    .line 417
    :cond_11
    const/4 v4, 0x0

    .line 418
    :goto_b
    or-int/2addr v2, v4

    .line 419
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    if-nez v2, :cond_12

    .line 424
    .line 425
    if-ne v4, v12, :cond_14

    .line 426
    .line 427
    :cond_12
    sget-object v2, Lla/h2;->a:Ljava/util/List;

    .line 428
    .line 429
    invoke-interface {v1, v0}, LO1/c;->A1(F)F

    .line 430
    .line 431
    .line 432
    move-result v0

    .line 433
    invoke-interface {v1, v14}, LO1/c;->A1(F)F

    .line 434
    .line 435
    .line 436
    move-result v4

    .line 437
    invoke-interface {v1, v5}, LO1/c;->A1(F)F

    .line 438
    .line 439
    .line 440
    move-result v5

    .line 441
    cmpg-float v10, v5, v17

    .line 442
    .line 443
    if-gtz v10, :cond_13

    .line 444
    .line 445
    move/from16 v0, v17

    .line 446
    .line 447
    goto :goto_c

    .line 448
    :cond_13
    div-float v4, v4, p6

    .line 449
    .line 450
    div-float v4, v4, p6

    .line 451
    .line 452
    mul-float/2addr v0, v0

    .line 453
    mul-float/2addr v4, v4

    .line 454
    add-float/2addr v4, v0

    .line 455
    float-to-double v10, v4

    .line 456
    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    .line 457
    .line 458
    .line 459
    move-result-wide v10

    .line 460
    double-to-float v0, v10

    .line 461
    div-float/2addr v0, v5

    .line 462
    :goto_c
    invoke-static {v0, v2}, Lla/p0;->f(FLjava/util/List;)F

    .line 463
    .line 464
    .line 465
    move-result v0

    .line 466
    sget-object v2, Lla/b;->a:Ljava/util/List;

    .line 467
    .line 468
    const v2, 0x43a99999    # 339.19998f

    .line 469
    .line 470
    .line 471
    mul-float/2addr v2, v0

    .line 472
    invoke-interface {v1, v2}, LO1/c;->A1(F)F

    .line 473
    .line 474
    .line 475
    move-result v0

    .line 476
    invoke-static {v0}, Lla/p0;->g(F)Lmh/p;

    .line 477
    .line 478
    .line 479
    move-result-object v4

    .line 480
    invoke-virtual {v7, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 481
    .line 482
    .line 483
    :cond_14
    check-cast v4, Lmh/p;

    .line 484
    .line 485
    const/4 v2, 0x0

    .line 486
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 487
    .line 488
    .line 489
    const v0, -0x4f69ce87

    .line 490
    .line 491
    .line 492
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 493
    .line 494
    .line 495
    const v0, 0xe000

    .line 496
    .line 497
    .line 498
    and-int/2addr v0, v8

    .line 499
    const/16 v1, 0x4000

    .line 500
    .line 501
    if-ne v0, v1, :cond_15

    .line 502
    .line 503
    const/4 v0, 0x1

    .line 504
    goto :goto_d

    .line 505
    :cond_15
    const/4 v0, 0x0

    .line 506
    :goto_d
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object v1

    .line 510
    if-nez v0, :cond_17

    .line 511
    .line 512
    if-ne v1, v12, :cond_16

    .line 513
    .line 514
    goto :goto_e

    .line 515
    :cond_16
    move-wide/from16 v10, p4

    .line 516
    .line 517
    goto :goto_11

    .line 518
    :cond_17
    :goto_e
    sget-object v0, Lla/b;->a:Ljava/util/List;

    .line 519
    .line 520
    sget-wide v0, LV0/y;->h:J

    .line 521
    .line 522
    move-wide/from16 v10, p4

    .line 523
    .line 524
    invoke-static {v10, v11, v0, v1}, LV0/y;->c(JJ)Z

    .line 525
    .line 526
    .line 527
    move-result v0

    .line 528
    if-eqz v0, :cond_18

    .line 529
    .line 530
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 531
    .line 532
    :goto_f
    move-object v1, v0

    .line 533
    goto :goto_10

    .line 534
    :cond_18
    new-instance v0, Lmh/z;

    .line 535
    .line 536
    const v1, 0x3f266666    # 0.65f

    .line 537
    .line 538
    .line 539
    invoke-static {v10, v11, v1}, LV0/y;->b(JF)J

    .line 540
    .line 541
    .line 542
    move-result-wide v1

    .line 543
    invoke-direct {v0, v1, v2}, Lmh/z;-><init>(J)V

    .line 544
    .line 545
    .line 546
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    goto :goto_f

    .line 551
    :goto_10
    invoke-virtual {v7, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 552
    .line 553
    .line 554
    :goto_11
    check-cast v1, Ljava/util/List;

    .line 555
    .line 556
    const/4 v2, 0x0

    .line 557
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 558
    .line 559
    .line 560
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 561
    .line 562
    const/high16 v2, 0x3f800000    # 1.0f

    .line 563
    .line 564
    invoke-static {v0, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    move/from16 v2, v17

    .line 569
    .line 570
    const/4 v5, 0x1

    .line 571
    invoke-static {v0, v2, v6, v5}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    invoke-static {v0, v9}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    const v2, -0x4f696c9e

    .line 580
    .line 581
    .line 582
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v7, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 586
    .line 587
    .line 588
    move-result v2

    .line 589
    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result v5

    .line 593
    or-int/2addr v2, v5

    .line 594
    invoke-virtual {v7, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 595
    .line 596
    .line 597
    move-result v5

    .line 598
    or-int/2addr v2, v5

    .line 599
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v5

    .line 603
    if-nez v2, :cond_19

    .line 604
    .line 605
    if-ne v5, v12, :cond_1a

    .line 606
    .line 607
    :cond_19
    new-instance v5, Lk8/I;

    .line 608
    .line 609
    const/4 v2, 0x1

    .line 610
    invoke-direct {v5, v4, v1, v13, v2}, Lk8/I;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v7, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 614
    .line 615
    .line 616
    :cond_1a
    check-cast v5, Loi/l;

    .line 617
    .line 618
    const/4 v2, 0x0

    .line 619
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 620
    .line 621
    .line 622
    const/4 v1, 0x0

    .line 623
    const/4 v4, 0x2

    .line 624
    invoke-static {v0, v3, v1, v5, v4}, Lmh/h;->b(LO0/i;Lmh/w;Lmh/x;Loi/l;I)LO0/i;

    .line 625
    .line 626
    .line 627
    move-result-object v0

    .line 628
    invoke-static {v0, v7, v2}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 629
    .line 630
    .line 631
    :goto_12
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 632
    .line 633
    .line 634
    move-result-object v8

    .line 635
    if-eqz v8, :cond_1b

    .line 636
    .line 637
    new-instance v0, Lla/Q0;

    .line 638
    .line 639
    move/from16 v2, p1

    .line 640
    .line 641
    move/from16 v7, p7

    .line 642
    .line 643
    move-object v1, v3

    .line 644
    move-wide v5, v10

    .line 645
    move v3, v14

    .line 646
    move v4, v15

    .line 647
    invoke-direct/range {v0 .. v7}, Lla/Q0;-><init>(Lmh/w;FFFJI)V

    .line 648
    .line 649
    .line 650
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 651
    .line 652
    :cond_1b
    return-void
.end method

.method public static final g(FILcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/i2;Lla/m2;Lz0/n;)V
    .locals 26

    .line 1
    move/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    move-object/from16 v0, p5

    .line 8
    .line 9
    const-string v1, "orientation"

    .line 10
    .line 11
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v1, 0x52386831

    .line 15
    .line 16
    .line 17
    move-object/from16 v4, p6

    .line 18
    .line 19
    invoke-interface {v4, v1}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    and-int/lit8 v1, v2, 0x6

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    const/4 v1, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v1, 0x2

    .line 36
    :goto_0
    or-int/2addr v1, v2

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v1, v2

    .line 39
    :goto_1
    and-int/lit8 v4, v2, 0x30

    .line 40
    .line 41
    const/16 v6, 0x20

    .line 42
    .line 43
    if-nez v4, :cond_3

    .line 44
    .line 45
    invoke-virtual {v8, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_2

    .line 50
    .line 51
    move v4, v6

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v4, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v1, v4

    .line 56
    :cond_3
    and-int/lit16 v4, v2, 0x180

    .line 57
    .line 58
    if-nez v4, :cond_5

    .line 59
    .line 60
    invoke-virtual {v8, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_4

    .line 65
    .line 66
    const/16 v4, 0x100

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v4, 0x80

    .line 70
    .line 71
    :goto_3
    or-int/2addr v1, v4

    .line 72
    :cond_5
    and-int/lit16 v4, v2, 0xc00

    .line 73
    .line 74
    const/16 v7, 0x800

    .line 75
    .line 76
    move-object/from16 v13, p3

    .line 77
    .line 78
    if-nez v4, :cond_7

    .line 79
    .line 80
    invoke-virtual {v8, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_6

    .line 85
    .line 86
    move v4, v7

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const/16 v4, 0x400

    .line 89
    .line 90
    :goto_4
    or-int/2addr v1, v4

    .line 91
    :cond_7
    and-int/lit16 v4, v2, 0x6000

    .line 92
    .line 93
    if-nez v4, :cond_9

    .line 94
    .line 95
    move/from16 v4, p0

    .line 96
    .line 97
    invoke-virtual {v8, v4}, Lz0/q;->d(F)Z

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    if-eqz v9, :cond_8

    .line 102
    .line 103
    const/16 v9, 0x4000

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_8
    const/16 v9, 0x2000

    .line 107
    .line 108
    :goto_5
    or-int/2addr v1, v9

    .line 109
    goto :goto_6

    .line 110
    :cond_9
    move/from16 v4, p0

    .line 111
    .line 112
    :goto_6
    and-int/lit16 v9, v1, 0x2493

    .line 113
    .line 114
    const/16 v10, 0x2492

    .line 115
    .line 116
    if-ne v9, v10, :cond_b

    .line 117
    .line 118
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 119
    .line 120
    .line 121
    move-result v9

    .line 122
    if-nez v9, :cond_a

    .line 123
    .line 124
    goto :goto_7

    .line 125
    :cond_a
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 126
    .line 127
    .line 128
    goto/16 :goto_11

    .line 129
    .line 130
    :cond_b
    :goto_7
    const/4 v9, 0x0

    .line 131
    if-eqz v3, :cond_c

    .line 132
    .line 133
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    goto :goto_8

    .line 138
    :cond_c
    move-object v10, v9

    .line 139
    :goto_8
    if-eqz v3, :cond_d

    .line 140
    .line 141
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    goto :goto_9

    .line 146
    :cond_d
    move-object v11, v9

    .line 147
    :goto_9
    if-eqz v3, :cond_e

    .line 148
    .line 149
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 150
    .line 151
    .line 152
    move-result-object v12

    .line 153
    goto :goto_a

    .line 154
    :cond_e
    move-object v12, v9

    .line 155
    :goto_a
    const v14, -0x39336cf

    .line 156
    .line 157
    .line 158
    invoke-virtual {v8, v14}, Lz0/q;->P(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v8, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v10

    .line 165
    invoke-virtual {v8, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v11

    .line 169
    or-int/2addr v10, v11

    .line 170
    invoke-virtual {v8, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v11

    .line 174
    or-int/2addr v10, v11

    .line 175
    and-int/lit8 v11, v1, 0x70

    .line 176
    .line 177
    const/4 v12, 0x0

    .line 178
    const/4 v14, 0x1

    .line 179
    if-ne v11, v6, :cond_f

    .line 180
    .line 181
    move v6, v14

    .line 182
    goto :goto_b

    .line 183
    :cond_f
    move v6, v12

    .line 184
    :goto_b
    or-int/2addr v6, v10

    .line 185
    and-int/lit16 v10, v1, 0x1c00

    .line 186
    .line 187
    if-ne v10, v7, :cond_10

    .line 188
    .line 189
    move v7, v14

    .line 190
    goto :goto_c

    .line 191
    :cond_10
    move v7, v12

    .line 192
    :goto_c
    or-int/2addr v6, v7

    .line 193
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    if-nez v6, :cond_11

    .line 198
    .line 199
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 200
    .line 201
    if-ne v7, v6, :cond_12

    .line 202
    .line 203
    :cond_11
    move-object v6, v9

    .line 204
    goto :goto_d

    .line 205
    :cond_12
    move v6, v12

    .line 206
    goto :goto_10

    .line 207
    :goto_d
    new-instance v9, Lla/v0;

    .line 208
    .line 209
    if-eqz v3, :cond_13

    .line 210
    .line 211
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v7

    .line 215
    move-object v10, v7

    .line 216
    goto :goto_e

    .line 217
    :cond_13
    move-object v10, v6

    .line 218
    :goto_e
    if-eqz v3, :cond_14

    .line 219
    .line 220
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    :cond_14
    move-object v15, v6

    .line 225
    if-eqz v3, :cond_15

    .line 226
    .line 227
    invoke-static {v3}, Lla/f0;->C(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    if-ne v6, v14, :cond_15

    .line 232
    .line 233
    move/from16 v20, v14

    .line 234
    .line 235
    goto :goto_f

    .line 236
    :cond_15
    move/from16 v20, v12

    .line 237
    .line 238
    :goto_f
    const/16 v22, 0x0

    .line 239
    .line 240
    const/16 v23, 0x0

    .line 241
    .line 242
    iget-object v11, v0, Lla/m2;->a:Ljava/lang/String;

    .line 243
    .line 244
    move v6, v12

    .line 245
    iget-object v12, v0, Lla/m2;->b:Ljava/lang/String;

    .line 246
    .line 247
    const/4 v14, 0x0

    .line 248
    const/16 v16, 0x0

    .line 249
    .line 250
    const/16 v17, 0x0

    .line 251
    .line 252
    const/16 v18, 0x0

    .line 253
    .line 254
    const/16 v19, 0x0

    .line 255
    .line 256
    const/16 v21, 0x0

    .line 257
    .line 258
    const/16 v24, 0x7790

    .line 259
    .line 260
    invoke-direct/range {v9 .. v24}, Lla/v0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Loi/a;ZZZLjava/lang/String;Loi/a;I)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v8, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    move-object v7, v9

    .line 267
    :goto_10
    check-cast v7, Lla/v0;

    .line 268
    .line 269
    invoke-virtual {v8, v6}, Lz0/q;->Y(Z)V

    .line 270
    .line 271
    .line 272
    shr-int/lit8 v1, v1, 0x3

    .line 273
    .line 274
    and-int/lit16 v9, v1, 0x1c70

    .line 275
    .line 276
    const/4 v6, 0x0

    .line 277
    move-object/from16 v25, v7

    .line 278
    .line 279
    move v7, v4

    .line 280
    move-object/from16 v4, v25

    .line 281
    .line 282
    invoke-static/range {v4 .. v9}, Lla/T0;->b(Lla/v0;Lla/i2;LO0/i$a;FLz0/n;I)V

    .line 283
    .line 284
    .line 285
    :goto_11
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 286
    .line 287
    .line 288
    move-result-object v7

    .line 289
    if-eqz v7, :cond_16

    .line 290
    .line 291
    new-instance v0, Lla/I0;

    .line 292
    .line 293
    move/from16 v1, p0

    .line 294
    .line 295
    move-object/from16 v4, p3

    .line 296
    .line 297
    move-object/from16 v5, p4

    .line 298
    .line 299
    move-object/from16 v6, p5

    .line 300
    .line 301
    invoke-direct/range {v0 .. v6}, Lla/I0;-><init>(FILcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/i2;Lla/m2;)V

    .line 302
    .line 303
    .line 304
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 305
    .line 306
    :cond_16
    return-void
.end method

.method public static final h(Lmh/w;Lla/v0;FLla/i2;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move/from16 v3, p2

    .line 4
    .line 5
    const-string v0, "orientation"

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v0, 0x68bf1f78

    .line 13
    .line 14
    .line 15
    move-object/from16 v1, p4

    .line 16
    .line 17
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v9

    .line 21
    move-object/from16 v1, p0

    .line 22
    .line 23
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v11, 0x2

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v0, v11

    .line 33
    :goto_0
    or-int v0, p5, v0

    .line 34
    .line 35
    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-eqz v5, :cond_1

    .line 40
    .line 41
    const/16 v5, 0x20

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v5, 0x10

    .line 45
    .line 46
    :goto_1
    or-int/2addr v0, v5

    .line 47
    invoke-virtual {v9, v3}, Lz0/q;->d(F)Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_2

    .line 52
    .line 53
    const/16 v5, 0x100

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v5, 0x80

    .line 57
    .line 58
    :goto_2
    or-int/2addr v0, v5

    .line 59
    and-int/lit16 v5, v0, 0x493

    .line 60
    .line 61
    const/16 v6, 0x492

    .line 62
    .line 63
    if-ne v5, v6, :cond_4

    .line 64
    .line 65
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-nez v5, :cond_3

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_3
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 73
    .line 74
    .line 75
    goto/16 :goto_f

    .line 76
    .line 77
    :cond_4
    :goto_3
    const/4 v12, 0x1

    .line 78
    iget-object v5, v2, Lla/v0;->e:Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v5, :cond_6

    .line 81
    .line 82
    invoke-static {v5}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    if-eqz v5, :cond_5

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_5
    const/4 v14, 0x0

    .line 90
    goto :goto_5

    .line 91
    :cond_6
    :goto_4
    move v14, v12

    .line 92
    :goto_5
    invoke-static {v9}, LRb/a;->b(Lz0/n;)J

    .line 93
    .line 94
    .line 95
    move-result-wide v5

    .line 96
    sget-object v7, Lla/T0$a;->a:[I

    .line 97
    .line 98
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    aget v8, v7, v8

    .line 103
    .line 104
    if-eq v8, v12, :cond_8

    .line 105
    .line 106
    if-ne v8, v11, :cond_7

    .line 107
    .line 108
    sget-object v8, Lla/T0;->b:Lla/j2;

    .line 109
    .line 110
    :goto_6
    move-object v15, v8

    .line 111
    goto :goto_7

    .line 112
    :cond_7
    new-instance v0, Lai/n;

    .line 113
    .line 114
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 115
    .line 116
    .line 117
    throw v0

    .line 118
    :cond_8
    sget-object v8, Lla/T0;->a:Lla/j2;

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :goto_7
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    aget v7, v7, v8

    .line 126
    .line 127
    if-eq v7, v12, :cond_a

    .line 128
    .line 129
    if-ne v7, v11, :cond_9

    .line 130
    .line 131
    sget v7, Lla/g2;->h:F

    .line 132
    .line 133
    sub-float v7, v3, v7

    .line 134
    .line 135
    goto :goto_8

    .line 136
    :cond_9
    new-instance v0, Lai/n;

    .line 137
    .line 138
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 139
    .line 140
    .line 141
    throw v0

    .line 142
    :cond_a
    sget v7, Lla/g2;->f:F

    .line 143
    .line 144
    add-float/2addr v7, v3

    .line 145
    sget v8, Lla/g2;->b:F

    .line 146
    .line 147
    add-float/2addr v7, v8

    .line 148
    :goto_8
    new-instance v8, LO1/f;

    .line 149
    .line 150
    invoke-direct {v8, v7}, LO1/f;-><init>(F)V

    .line 151
    .line 152
    .line 153
    sget v7, Lla/g2;->i:F

    .line 154
    .line 155
    new-instance v10, LO1/f;

    .line 156
    .line 157
    invoke-direct {v10, v7}, LO1/f;-><init>(F)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v8, v10}, LO1/f;->compareTo(Ljava/lang/Object;)I

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    if-gez v7, :cond_b

    .line 165
    .line 166
    move-object v8, v10

    .line 167
    :cond_b
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 168
    .line 169
    const/high16 v10, 0x3f800000    # 1.0f

    .line 170
    .line 171
    invoke-static {v7, v10}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    iget v8, v8, LO1/f;->a:F

    .line 176
    .line 177
    invoke-static {v10, v8}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    sget-object v10, LO0/c$a;->n:LO0/e$a;

    .line 182
    .line 183
    sget-object v11, LS/e;->d:LS/e$b;

    .line 184
    .line 185
    const/16 v12, 0x36

    .line 186
    .line 187
    invoke-static {v11, v10, v9, v12}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 188
    .line 189
    .line 190
    move-result-object v10

    .line 191
    iget-wide v11, v9, Lz0/q;->T:J

    .line 192
    .line 193
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 198
    .line 199
    .line 200
    move-result-object v12

    .line 201
    invoke-static {v8, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 202
    .line 203
    .line 204
    move-result-object v8

    .line 205
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 206
    .line 207
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 211
    .line 212
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 213
    .line 214
    .line 215
    move/from16 v22, v0

    .line 216
    .line 217
    iget-boolean v0, v9, Lz0/q;->S:Z

    .line 218
    .line 219
    if-eqz v0, :cond_c

    .line 220
    .line 221
    invoke-virtual {v9, v13}, Lz0/q;->H(Loi/a;)V

    .line 222
    .line 223
    .line 224
    goto :goto_9

    .line 225
    :cond_c
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 226
    .line 227
    .line 228
    :goto_9
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 229
    .line 230
    invoke-static {v10, v0, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 231
    .line 232
    .line 233
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 234
    .line 235
    invoke-static {v12, v10, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 236
    .line 237
    .line 238
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v11

    .line 242
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 243
    .line 244
    invoke-static {v9, v11, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 245
    .line 246
    .line 247
    sget-object v11, Lo1/g$a;->h:Lo1/g$a$a;

    .line 248
    .line 249
    invoke-static {v9, v11}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 250
    .line 251
    .line 252
    move-wide/from16 v18, v5

    .line 253
    .line 254
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 255
    .line 256
    invoke-static {v8, v5, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 257
    .line 258
    .line 259
    const v6, 0x13f3db2c

    .line 260
    .line 261
    .line 262
    invoke-virtual {v9, v6}, Lz0/q;->P(I)V

    .line 263
    .line 264
    .line 265
    iget-object v6, v2, Lla/v0;->n:Ljava/lang/String;

    .line 266
    .line 267
    if-eqz v6, :cond_d

    .line 268
    .line 269
    shl-int/lit8 v8, v22, 0x6

    .line 270
    .line 271
    and-int/lit16 v8, v8, 0x380

    .line 272
    .line 273
    move-object/from16 v20, v5

    .line 274
    .line 275
    const/4 v5, 0x0

    .line 276
    move-object/from16 v21, v10

    .line 277
    .line 278
    move v10, v8

    .line 279
    iget-object v8, v2, Lla/v0;->o:Loi/a;

    .line 280
    .line 281
    move-object v3, v7

    .line 282
    move-object v7, v1

    .line 283
    move-object v1, v3

    .line 284
    move-wide/from16 v23, v18

    .line 285
    .line 286
    move-object/from16 v4, v20

    .line 287
    .line 288
    move-object/from16 v3, v21

    .line 289
    .line 290
    invoke-static/range {v5 .. v10}, Lla/t0;->c(LO0/i$a;Ljava/lang/String;Lmh/w;Loi/a;Lz0/n;I)V

    .line 291
    .line 292
    .line 293
    iget v5, v15, Lla/j2;->a:F

    .line 294
    .line 295
    invoke-static {v1, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    invoke-static {v5, v9}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 300
    .line 301
    .line 302
    :goto_a
    const/4 v5, 0x0

    .line 303
    goto :goto_b

    .line 304
    :cond_d
    move-object v4, v5

    .line 305
    move-object v1, v7

    .line 306
    move-object v3, v10

    .line 307
    move-wide/from16 v23, v18

    .line 308
    .line 309
    goto :goto_a

    .line 310
    :goto_b
    invoke-virtual {v9, v5}, Lz0/q;->Y(Z)V

    .line 311
    .line 312
    .line 313
    const/4 v6, 0x0

    .line 314
    if-nez v14, :cond_e

    .line 315
    .line 316
    const v0, 0x6a8cf748

    .line 317
    .line 318
    .line 319
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 320
    .line 321
    .line 322
    sget v0, Lla/g2;->d:F

    .line 323
    .line 324
    invoke-static {v1, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    sget v3, Lla/g2;->e:F

    .line 329
    .line 330
    const/4 v4, 0x1

    .line 331
    invoke-static {v0, v6, v3, v4}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    sget-object v10, Lm1/k$a;->b:Lm1/k$a$e;

    .line 336
    .line 337
    sget-object v3, Lcom/apple/android/music/common/coil/a;->PNG:Lcom/apple/android/music/common/coil/a;

    .line 338
    .line 339
    invoke-virtual {v3}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    sget-object v6, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 344
    .line 345
    invoke-virtual {v6}, Lj7/a;->a()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v8

    .line 349
    const/16 v17, 0x0

    .line 350
    .line 351
    const v19, 0x36036

    .line 352
    .line 353
    .line 354
    const/high16 v6, 0x40400000    # 3.0f

    .line 355
    .line 356
    iget-object v7, v2, Lla/v0;->e:Ljava/lang/String;

    .line 357
    .line 358
    const/4 v11, 0x0

    .line 359
    const/4 v12, 0x0

    .line 360
    const/4 v13, 0x0

    .line 361
    const/4 v14, 0x0

    .line 362
    const/4 v15, 0x0

    .line 363
    const/16 v16, 0x0

    .line 364
    .line 365
    const/16 v20, 0x0

    .line 366
    .line 367
    const/16 v21, 0x1fc0

    .line 368
    .line 369
    move/from16 v18, v5

    .line 370
    .line 371
    move-object v5, v0

    .line 372
    move/from16 v0, v18

    .line 373
    .line 374
    move-object/from16 v18, v9

    .line 375
    .line 376
    move-object v9, v3

    .line 377
    invoke-static/range {v5 .. v21}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 378
    .line 379
    .line 380
    move-object/from16 v9, v18

    .line 381
    .line 382
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 383
    .line 384
    .line 385
    goto :goto_e

    .line 386
    :cond_e
    move v7, v5

    .line 387
    const/4 v5, 0x1

    .line 388
    iget-object v8, v2, Lla/v0;->g:Ljava/lang/String;

    .line 389
    .line 390
    if-eqz v8, :cond_11

    .line 391
    .line 392
    invoke-static {v8}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 393
    .line 394
    .line 395
    move-result v10

    .line 396
    if-eqz v10, :cond_f

    .line 397
    .line 398
    goto :goto_d

    .line 399
    :cond_f
    const v10, 0x6a98e7cf

    .line 400
    .line 401
    .line 402
    invoke-virtual {v9, v10}, Lz0/q;->P(I)V

    .line 403
    .line 404
    .line 405
    sget-object v10, LRb/n;->c:Lz0/E1;

    .line 406
    .line 407
    invoke-virtual {v9, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v10

    .line 411
    check-cast v10, Lbc/l;

    .line 412
    .line 413
    iget v10, v10, Lbc/l;->b:F

    .line 414
    .line 415
    const/4 v14, 0x2

    .line 416
    invoke-static {v1, v10, v6, v14}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 417
    .line 418
    .line 419
    move-result-object v6

    .line 420
    sget-object v10, LO0/c$a;->e:LO0/e;

    .line 421
    .line 422
    invoke-static {v10, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 423
    .line 424
    .line 425
    move-result-object v10

    .line 426
    iget-wide v14, v9, Lz0/q;->T:J

    .line 427
    .line 428
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 429
    .line 430
    .line 431
    move-result v14

    .line 432
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 433
    .line 434
    .line 435
    move-result-object v15

    .line 436
    invoke-static {v6, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 437
    .line 438
    .line 439
    move-result-object v6

    .line 440
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 441
    .line 442
    .line 443
    iget-boolean v5, v9, Lz0/q;->S:Z

    .line 444
    .line 445
    if-eqz v5, :cond_10

    .line 446
    .line 447
    invoke-virtual {v9, v13}, Lz0/q;->H(Loi/a;)V

    .line 448
    .line 449
    .line 450
    goto :goto_c

    .line 451
    :cond_10
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 452
    .line 453
    .line 454
    :goto_c
    invoke-static {v10, v0, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 455
    .line 456
    .line 457
    invoke-static {v15, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 458
    .line 459
    .line 460
    invoke-static {v14, v9, v12, v9, v11}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 461
    .line 462
    .line 463
    invoke-static {v6, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 464
    .line 465
    .line 466
    const/4 v0, 0x0

    .line 467
    invoke-static {v7, v0, v8, v9}, Lla/t0;->b(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 468
    .line 469
    .line 470
    const/4 v4, 0x1

    .line 471
    invoke-virtual {v9, v4}, Lz0/q;->Y(Z)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v9, v7}, Lz0/q;->Y(Z)V

    .line 475
    .line 476
    .line 477
    goto :goto_e

    .line 478
    :cond_11
    :goto_d
    const v0, 0x6a9d42b8

    .line 479
    .line 480
    .line 481
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {v9, v7}, Lz0/q;->Y(Z)V

    .line 485
    .line 486
    .line 487
    :goto_e
    sget v0, Lla/g2;->g:F

    .line 488
    .line 489
    invoke-static {v1, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    invoke-static {v0, v9}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 494
    .line 495
    .line 496
    and-int/lit8 v0, v22, 0x70

    .line 497
    .line 498
    move-wide/from16 v3, v23

    .line 499
    .line 500
    invoke-static {v3, v4, v2, v9, v0}, Lla/T0;->a(JLla/v0;Lz0/n;I)V

    .line 501
    .line 502
    .line 503
    const/4 v4, 0x1

    .line 504
    invoke-virtual {v9, v4}, Lz0/q;->Y(Z)V

    .line 505
    .line 506
    .line 507
    :goto_f
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 508
    .line 509
    .line 510
    move-result-object v6

    .line 511
    if-eqz v6, :cond_12

    .line 512
    .line 513
    new-instance v0, Lla/G0;

    .line 514
    .line 515
    move-object/from16 v1, p0

    .line 516
    .line 517
    move/from16 v3, p2

    .line 518
    .line 519
    move-object/from16 v4, p3

    .line 520
    .line 521
    move/from16 v5, p5

    .line 522
    .line 523
    invoke-direct/range {v0 .. v5}, Lla/G0;-><init>(Lmh/w;Lla/v0;FLla/i2;I)V

    .line 524
    .line 525
    .line 526
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 527
    .line 528
    :cond_12
    return-void
.end method

.method public static final i(Lla/v0;Ljava/lang/String;FFFLmh/w;LSb/R2;Loi/a;Loi/l;FLY0/e;LY0/e;Loi/a;ZLm1/k;FLz0/n;I)V
    .locals 31

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v0, p2

    move-object/from16 v12, p5

    move/from16 v13, p9

    move-object/from16 v14, p10

    move-object/from16 v15, p11

    move-object/from16 v3, p12

    move/from16 v4, p13

    move/from16 v5, p15

    const v8, 0x46004df2

    move-object/from16 v9, p16

    .line 1
    invoke-interface {v9, v8}, Lz0/n;->i(I)Lz0/q;

    move-result-object v9

    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    const/4 v8, 0x4

    goto :goto_0

    :cond_0
    const/4 v8, 0x2

    :goto_0
    or-int v8, p17, v8

    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    const/16 v17, 0x10

    if-eqz v16, :cond_1

    const/16 v16, 0x20

    goto :goto_1

    :cond_1
    move/from16 v16, v17

    :goto_1
    or-int v8, v8, v16

    invoke-virtual {v9, v0}, Lz0/q;->d(F)Z

    move-result v16

    const/16 v18, 0x80

    if-eqz v16, :cond_2

    const/16 v16, 0x100

    goto :goto_2

    :cond_2
    move/from16 v16, v18

    :goto_2
    or-int v8, v8, v16

    move/from16 v6, p3

    invoke-virtual {v9, v6}, Lz0/q;->d(F)Z

    move-result v20

    const/16 v21, 0x400

    const/16 v22, 0x800

    if-eqz v20, :cond_3

    move/from16 v20, v22

    goto :goto_3

    :cond_3
    move/from16 v20, v21

    :goto_3
    or-int v8, v8, v20

    move/from16 v10, p4

    invoke-virtual {v9, v10}, Lz0/q;->d(F)Z

    move-result v23

    const/16 v24, 0x2000

    const/16 v25, 0x4000

    if-eqz v23, :cond_4

    move/from16 v23, v25

    goto :goto_4

    :cond_4
    move/from16 v23, v24

    :goto_4
    or-int v8, v8, v23

    invoke-virtual {v9, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v23

    const/high16 v26, 0x10000

    if-eqz v23, :cond_5

    const/high16 v23, 0x20000

    goto :goto_5

    :cond_5
    move/from16 v23, v26

    :goto_5
    or-int v8, v8, v23

    move-object/from16 v7, p6

    invoke-virtual {v9, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_6

    const/high16 v27, 0x100000

    goto :goto_6

    :cond_6
    const/high16 v27, 0x80000

    :goto_6
    or-int v8, v8, v27

    move-object/from16 v11, p7

    invoke-virtual {v9, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_7

    const/high16 v28, 0x800000

    goto :goto_7

    :cond_7
    const/high16 v28, 0x400000

    :goto_7
    or-int v8, v8, v28

    move-object/from16 v2, p8

    invoke-virtual {v9, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_8

    const/high16 v28, 0x4000000

    goto :goto_8

    :cond_8
    const/high16 v28, 0x2000000

    :goto_8
    or-int v8, v8, v28

    invoke-virtual {v9, v13}, Lz0/q;->d(F)Z

    move-result v28

    if-eqz v28, :cond_9

    const/high16 v28, 0x20000000

    goto :goto_9

    :cond_9
    const/high16 v28, 0x10000000

    :goto_9
    or-int v28, v8, v28

    invoke-virtual {v9, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_a

    const/4 v8, 0x4

    goto :goto_a

    :cond_a
    const/4 v8, 0x2

    :goto_a
    const/16 v29, 0x48

    or-int v8, v29, v8

    invoke-virtual {v9, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v29

    if-eqz v29, :cond_b

    const/16 v17, 0x20

    :cond_b
    or-int v8, v8, v17

    invoke-virtual {v9, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_c

    const/16 v18, 0x100

    :cond_c
    or-int v8, v8, v18

    invoke-virtual {v9, v4}, Lz0/q;->c(Z)Z

    move-result v17

    if-eqz v17, :cond_d

    move/from16 v21, v22

    :cond_d
    or-int v8, v8, v21

    move-object/from16 v11, p14

    invoke-virtual {v9, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_e

    move/from16 v24, v25

    :cond_e
    or-int v8, v8, v24

    invoke-virtual {v9, v5}, Lz0/q;->d(F)Z

    move-result v17

    if-eqz v17, :cond_f

    const/high16 v26, 0x20000

    :cond_f
    or-int v8, v8, v26

    const v17, 0x12492493

    and-int v2, v28, v17

    const v4, 0x12492492

    if-ne v2, v4, :cond_11

    const v2, 0x12493

    and-int/2addr v2, v8

    const v4, 0x12492

    if-ne v2, v4, :cond_11

    invoke-virtual {v9}, Lz0/q;->j()Z

    move-result v2

    if-nez v2, :cond_10

    goto :goto_b

    .line 2
    :cond_10
    invoke-virtual {v9}, Lz0/q;->I()V

    move-object v7, v9

    move-object v0, v12

    move-object v12, v1

    goto/16 :goto_19

    .line 3
    :cond_11
    :goto_b
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    const/high16 v4, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v2, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v6

    .line 5
    sget-object v4, LS/e;->c:LS/e$l;

    .line 6
    sget-object v7, LO0/c$a;->m:LO0/e$a;

    const/4 v11, 0x0

    .line 7
    invoke-static {v4, v7, v9, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v4

    .line 8
    iget-wide v11, v9, Lz0/q;->T:J

    .line 9
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    .line 10
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    move-result-object v12

    .line 11
    invoke-static {v6, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v6

    .line 12
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 14
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 15
    iget-boolean v10, v9, Lz0/q;->S:Z

    if-eqz v10, :cond_12

    .line 16
    invoke-virtual {v9, v7}, Lz0/q;->H(Loi/a;)V

    goto :goto_c

    .line 17
    :cond_12
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 18
    :goto_c
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 19
    invoke-static {v4, v10, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 20
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 21
    invoke-static {v12, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 22
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    .line 23
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 24
    invoke-static {v9, v11, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 25
    sget-object v11, Lo1/g$a;->h:Lo1/g$a$a;

    .line 26
    invoke-static {v9, v11}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 27
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 28
    invoke-static {v6, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const/high16 v6, 0x3f800000    # 1.0f

    .line 29
    invoke-static {v2, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v5

    .line 30
    invoke-static {v5, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v5

    const v6, 0x8a9d5f1

    invoke-virtual {v9, v6}, Lz0/q;->P(I)V

    .line 31
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    if-eqz p13, :cond_1a

    const v0, 0x8a9e041

    .line 32
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    and-int/lit8 v0, v8, 0xe

    const/4 v13, 0x4

    if-eq v0, v13, :cond_14

    invoke-virtual {v9, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    goto :goto_d

    :cond_13
    const/4 v0, 0x0

    goto :goto_e

    :cond_14
    :goto_d
    const/4 v0, 0x1

    :goto_e
    and-int/lit16 v13, v8, 0x380

    move/from16 v21, v0

    const/16 v0, 0x100

    if-ne v13, v0, :cond_15

    const/4 v0, 0x1

    goto :goto_f

    :cond_15
    const/4 v0, 0x0

    :goto_f
    or-int v0, v21, v0

    and-int/lit8 v13, v8, 0x70

    move/from16 v21, v0

    const/16 v0, 0x20

    if-eq v13, v0, :cond_17

    invoke-virtual {v9, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_16

    goto :goto_10

    :cond_16
    const/4 v0, 0x0

    goto :goto_11

    :cond_17
    :goto_10
    const/4 v0, 0x1

    :goto_11
    or-int v0, v21, v0

    .line 33
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_18

    if-ne v13, v6, :cond_19

    .line 34
    :cond_18
    new-instance v13, LCk/A;

    const/4 v0, 0x1

    invoke-direct {v13, v14, v3, v15, v0}, LCk/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 35
    invoke-virtual {v9, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 36
    :cond_19
    check-cast v13, Loi/l;

    const/4 v0, 0x0

    .line 37
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 38
    invoke-static {v2, v13}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    move-result-object v13

    move-object/from16 v0, p5

    move/from16 v18, v8

    const/4 v3, 0x0

    const/4 v8, 0x6

    .line 39
    invoke-static {v13, v0, v3, v8}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    move-result-object v13

    :goto_12
    const/4 v8, 0x0

    goto :goto_13

    :cond_1a
    move-object/from16 v0, p5

    move/from16 v18, v8

    const/4 v3, 0x0

    move-object v13, v2

    goto :goto_12

    .line 40
    :goto_13
    invoke-virtual {v9, v8}, Lz0/q;->Y(Z)V

    .line 41
    invoke-interface {v5, v13}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v5

    if-eqz p1, :cond_1f

    const v3, 0xca4087f

    .line 42
    invoke-virtual {v9, v3}, Lz0/q;->P(I)V

    .line 43
    invoke-static {v5}, LKf/f;->g(LO0/i;)LO0/i;

    move-result-object v3

    sget-object v5, LO0/c$a;->e:LO0/e;

    .line 44
    invoke-static {v5, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v5

    const v20, 0xe000

    .line 45
    iget-wide v13, v9, Lz0/q;->T:J

    .line 46
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v13

    .line 47
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    move-result-object v14

    .line 48
    invoke-static {v3, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v3

    .line 49
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 50
    iget-boolean v8, v9, Lz0/q;->S:Z

    if-eqz v8, :cond_1b

    .line 51
    invoke-virtual {v9, v7}, Lz0/q;->H(Loi/a;)V

    goto :goto_14

    .line 52
    :cond_1b
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 53
    :goto_14
    invoke-static {v5, v10, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 54
    invoke-static {v14, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 55
    invoke-static {v13, v9, v12, v9, v11}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 56
    invoke-static {v3, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move/from16 v13, p9

    .line 57
    invoke-static {v2, v13}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v1

    const/high16 v3, 0x40000000    # 2.0f

    const/4 v4, 0x1

    .line 58
    invoke-static {v1, v3, v4}, LS/J0;->a(LO0/i;FZ)LO0/i;

    move-result-object v1

    const v3, 0x3f33ede5

    invoke-virtual {v9, v3}, Lz0/q;->P(I)V

    const/high16 v3, 0x70000

    and-int v3, v18, v3

    const/high16 v5, 0x20000

    if-ne v3, v5, :cond_1c

    move v3, v4

    goto :goto_15

    :cond_1c
    const/4 v3, 0x0

    .line 59
    :goto_15
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_1e

    if-ne v5, v6, :cond_1d

    goto :goto_16

    :cond_1d
    move/from16 v3, p15

    goto :goto_17

    .line 60
    :cond_1e
    :goto_16
    new-instance v5, Lla/M0;

    move/from16 v3, p15

    invoke-direct {v5, v3}, Lla/M0;-><init>(F)V

    .line 61
    invoke-virtual {v9, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 62
    :goto_17
    check-cast v5, Loi/l;

    const/4 v8, 0x0

    .line 63
    invoke-virtual {v9, v8}, Lz0/q;->Y(Z)V

    .line 64
    invoke-static {v1, v5}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    move-result-object v1

    move-object/from16 v12, p0

    move/from16 v16, v4

    .line 65
    iget-object v4, v12, Lla/v0;->g:Ljava/lang/String;

    .line 66
    sget-object v7, LSb/O1;->PlainTexture:LSb/O1;

    and-int/lit8 v5, v28, 0x70

    const v6, 0x36000

    or-int/2addr v5, v6

    const/16 v19, 0x6

    shr-int/lit8 v6, v28, 0x6

    const/high16 v10, 0x380000

    and-int/2addr v6, v10

    or-int v10, v5, v6

    .line 67
    iget-object v5, v12, Lla/v0;->a:Ljava/lang/String;

    const-string v6, "EditorialHero"

    const/4 v11, 0x0

    move-object/from16 v3, p1

    move-object/from16 v8, p8

    move-object v14, v2

    move/from16 p16, v18

    move-object v2, v1

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static/range {v2 .. v11}, LSb/V1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSb/O1;Loi/l;Lz0/n;II)V

    move-object/from16 v21, v9

    .line 68
    invoke-static {v14, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v19

    shr-int/lit8 v2, v28, 0x12

    and-int/lit8 v2, v2, 0xe

    or-int/lit16 v2, v2, 0xc00

    const/4 v8, 0x6

    shr-int/lit8 v3, p16, 0x6

    and-int/lit16 v3, v3, 0x380

    or-int/2addr v2, v3

    shr-int/lit8 v3, v28, 0x9

    and-int v3, v3, v20

    or-int v22, v2, v3

    .line 69
    iget v2, v12, Lla/v0;->f:I

    move-object/from16 v16, p6

    move-object/from16 v20, p7

    move-object/from16 v18, p14

    move/from16 v17, v2

    invoke-static/range {v16 .. v22}, LSb/V2;->a(LSb/R2;ILm1/k;LO0/i;Loi/a;Lz0/n;I)V

    move-object/from16 v7, v21

    const/4 v9, 0x1

    .line 70
    invoke-virtual {v7, v9}, Lz0/q;->Y(Z)V

    const/4 v10, 0x0

    .line 71
    invoke-virtual {v7, v10}, Lz0/q;->Y(Z)V

    goto :goto_18

    :cond_1f
    move-object/from16 v12, p0

    move/from16 v13, p9

    move-object v14, v2

    move v10, v8

    move-object v7, v9

    move/from16 p16, v18

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v8, 0x6

    const/4 v9, 0x1

    const v20, 0xe000

    const v2, 0xccfd415

    .line 72
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    .line 73
    iget v2, v12, Lla/v0;->f:I

    shr-int/lit8 v3, v28, 0x12

    and-int/lit8 v3, v3, 0xe

    shr-int/lit8 v4, p16, 0x6

    and-int/lit16 v4, v4, 0x380

    or-int/2addr v3, v4

    shr-int/lit8 v4, v28, 0x9

    and-int v4, v4, v20

    or-int v22, v3, v4

    move-object/from16 v16, p6

    move-object/from16 v20, p7

    move-object/from16 v18, p14

    move/from16 v17, v2

    move-object/from16 v19, v5

    move-object/from16 v21, v7

    .line 74
    invoke-static/range {v16 .. v22}, LSb/V2;->a(LSb/R2;ILm1/k;LO0/i;Loi/a;Lz0/n;I)V

    .line 75
    invoke-virtual {v7, v10}, Lz0/q;->Y(Z)V

    :goto_18
    const v2, 0x8ac2f24

    .line 76
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    if-eqz p13, :cond_20

    .line 77
    invoke-static {v14, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v1

    const/4 v3, 0x0

    .line 78
    invoke-static {v1, v0, v3, v8}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    move-result-object v6

    sget-object v1, LY0/e;->y:LY0/i;

    shr-int/lit8 v1, p16, 0x3

    and-int/lit8 v1, v1, 0xe

    const/16 v2, 0x8

    or-int/2addr v1, v2

    shr-int/lit8 v2, v28, 0x3

    and-int/lit8 v3, v2, 0x70

    or-int/2addr v1, v3

    and-int/lit16 v3, v2, 0x380

    or-int/2addr v1, v3

    and-int/lit16 v2, v2, 0x1c00

    or-int v8, v1, v2

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move-object v2, v15

    .line 79
    invoke-static/range {v2 .. v8}, Lla/p0;->d(LY0/e;FFFLO0/i;Lz0/n;I)V

    .line 80
    :cond_20
    invoke-virtual {v7, v10}, Lz0/q;->Y(Z)V

    .line 81
    invoke-virtual {v7, v9}, Lz0/q;->Y(Z)V

    .line 82
    :goto_19
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    move-result-object v1

    if-eqz v1, :cond_21

    new-instance v0, Lla/N0;

    move-object/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v11, p10

    move/from16 v14, p13

    move-object/from16 v15, p14

    move/from16 v16, p15

    move/from16 v17, p17

    move-object/from16 v30, v1

    move-object v1, v12

    move v10, v13

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    invoke-direct/range {v0 .. v17}, Lla/N0;-><init>(Lla/v0;Ljava/lang/String;FFFLmh/w;LSb/R2;Loi/a;Loi/l;FLY0/e;LY0/e;Loi/a;ZLm1/k;FI)V

    move-object/from16 v1, v30

    .line 83
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_21
    return-void
.end method
