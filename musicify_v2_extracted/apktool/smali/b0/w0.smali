.class public final Lb0/w0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final synthetic a:Lb0/U0;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lz1/Q;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LE1/L;

.field public final synthetic d:LE1/B;

.field public final synthetic e:LO1/c;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Lb0/U0;Loi/l;LE1/L;LE1/B;LO1/c;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb0/U0;",
            "Loi/l<",
            "-",
            "Lz1/Q;",
            "Lkotlin/Unit;",
            ">;",
            "LE1/L;",
            "LE1/B;",
            "LO1/c;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/w0;->a:Lb0/U0;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/w0;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/w0;->c:LE1/L;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/w0;->d:LE1/B;

    .line 11
    .line 12
    iput-object p5, p0, Lb0/w0;->e:LO1/c;

    .line 13
    .line 14
    iput p6, p0, Lb0/w0;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v13, v0, Lb0/w0;->a:Lb0/U0;

    .line 4
    .line 5
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, LM0/g;->e()Loi/l;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    :goto_0
    invoke-static {v1}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    :try_start_0
    invoke-virtual {v13}, Lb0/U0;->d()Lb0/O1;

    .line 22
    .line 23
    .line 24
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-static {v1, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 26
    .line 27
    .line 28
    if-eqz v15, :cond_1

    .line 29
    .line 30
    iget-object v1, v15, Lb0/O1;->a:Lz1/Q;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v1, 0x0

    .line 34
    :goto_1
    iget-object v2, v13, Lb0/U0;->a:Lb0/k1;

    .line 35
    .line 36
    invoke-interface/range {p1 .. p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 37
    .line 38
    .line 39
    move-result-object v9

    .line 40
    iget v3, v2, Lb0/k1;->f:I

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    const/16 v16, 0x20

    .line 44
    .line 45
    const-wide v17, 0xffffffffL

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    const/4 v6, 0x2

    .line 51
    iget-boolean v7, v2, Lb0/k1;->e:Z

    .line 52
    .line 53
    iget v8, v2, Lb0/k1;->c:I

    .line 54
    .line 55
    if-eqz v1, :cond_8

    .line 56
    .line 57
    iget-object v10, v1, Lz1/Q;->b:Lz1/s;

    .line 58
    .line 59
    iget-object v11, v10, Lz1/s;->a:Lz1/t;

    .line 60
    .line 61
    invoke-virtual {v11}, Lz1/t;->a()Z

    .line 62
    .line 63
    .line 64
    move-result v11

    .line 65
    if-eqz v11, :cond_2

    .line 66
    .line 67
    goto/16 :goto_6

    .line 68
    .line 69
    :cond_2
    iget-object v11, v1, Lz1/Q;->a:Lz1/P;

    .line 70
    .line 71
    iget-object v12, v2, Lb0/k1;->a:Lz1/c;

    .line 72
    .line 73
    iget-object v4, v11, Lz1/P;->a:Lz1/c;

    .line 74
    .line 75
    invoke-static {v4, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-eqz v4, :cond_8

    .line 80
    .line 81
    iget-object v4, v11, Lz1/P;->b:Lz1/X;

    .line 82
    .line 83
    iget-object v12, v2, Lb0/k1;->b:Lz1/X;

    .line 84
    .line 85
    invoke-virtual {v4, v12}, Lz1/X;->c(Lz1/X;)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_8

    .line 90
    .line 91
    iget-object v4, v11, Lz1/P;->c:Ljava/util/List;

    .line 92
    .line 93
    iget-object v12, v2, Lb0/k1;->i:Ljava/util/List;

    .line 94
    .line 95
    invoke-static {v4, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-eqz v4, :cond_8

    .line 100
    .line 101
    iget v4, v11, Lz1/P;->d:I

    .line 102
    .line 103
    if-ne v4, v8, :cond_8

    .line 104
    .line 105
    iget-boolean v4, v11, Lz1/P;->e:Z

    .line 106
    .line 107
    if-ne v4, v7, :cond_8

    .line 108
    .line 109
    iget v4, v11, Lz1/P;->f:I

    .line 110
    .line 111
    if-ne v4, v3, :cond_8

    .line 112
    .line 113
    iget-object v4, v11, Lz1/P;->g:LO1/c;

    .line 114
    .line 115
    iget-object v12, v2, Lb0/k1;->g:LO1/c;

    .line 116
    .line 117
    invoke-static {v4, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_8

    .line 122
    .line 123
    iget-object v4, v11, Lz1/P;->h:LO1/n;

    .line 124
    .line 125
    if-ne v4, v9, :cond_8

    .line 126
    .line 127
    iget-object v4, v11, Lz1/P;->i:LD1/f$a;

    .line 128
    .line 129
    iget-object v12, v2, Lb0/k1;->h:LD1/f$a;

    .line 130
    .line 131
    invoke-static {v4, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    if-nez v4, :cond_3

    .line 136
    .line 137
    goto/16 :goto_6

    .line 138
    .line 139
    :cond_3
    invoke-static/range {p3 .. p4}, LO1/a;->j(J)I

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    move-object/from16 v19, v15

    .line 144
    .line 145
    iget-wide v14, v11, Lz1/P;->j:J

    .line 146
    .line 147
    invoke-static {v14, v15}, LO1/a;->j(J)I

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    if-eq v4, v12, :cond_4

    .line 152
    .line 153
    goto :goto_5

    .line 154
    :cond_4
    if-nez v7, :cond_6

    .line 155
    .line 156
    if-ne v3, v6, :cond_5

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_5
    :goto_2
    move-object v14, v1

    .line 160
    goto :goto_4

    .line 161
    :cond_6
    :goto_3
    invoke-static/range {p3 .. p4}, LO1/a;->h(J)I

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    invoke-static {v14, v15}, LO1/a;->h(J)I

    .line 166
    .line 167
    .line 168
    move-result v12

    .line 169
    if-ne v4, v12, :cond_7

    .line 170
    .line 171
    invoke-static/range {p3 .. p4}, LO1/a;->g(J)I

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    invoke-static {v14, v15}, LO1/a;->g(J)I

    .line 176
    .line 177
    .line 178
    move-result v12

    .line 179
    if-ne v4, v12, :cond_7

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :goto_4
    new-instance v1, Lz1/P;

    .line 183
    .line 184
    iget v7, v11, Lz1/P;->f:I

    .line 185
    .line 186
    iget-object v8, v11, Lz1/P;->g:LO1/c;

    .line 187
    .line 188
    iget-object v3, v11, Lz1/P;->a:Lz1/c;

    .line 189
    .line 190
    move-object v4, v3

    .line 191
    iget-object v3, v2, Lb0/k1;->b:Lz1/X;

    .line 192
    .line 193
    move-object v2, v4

    .line 194
    iget-object v4, v11, Lz1/P;->c:Ljava/util/List;

    .line 195
    .line 196
    move v6, v5

    .line 197
    iget v5, v11, Lz1/P;->d:I

    .line 198
    .line 199
    move v9, v6

    .line 200
    iget-boolean v6, v11, Lz1/P;->e:Z

    .line 201
    .line 202
    move v12, v9

    .line 203
    iget-object v9, v11, Lz1/P;->h:LO1/n;

    .line 204
    .line 205
    iget-object v11, v11, Lz1/P;->i:LD1/f$a;

    .line 206
    .line 207
    move-object v15, v10

    .line 208
    move-object v10, v11

    .line 209
    move-wide/from16 v11, p3

    .line 210
    .line 211
    invoke-direct/range {v1 .. v12}, Lz1/P;-><init>(Lz1/c;Lz1/X;Ljava/util/List;IZILO1/c;LO1/n;LD1/f$a;J)V

    .line 212
    .line 213
    .line 214
    iget v2, v15, Lz1/s;->d:F

    .line 215
    .line 216
    invoke-static {v2}, Lb0/l1;->a(F)I

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    iget v3, v15, Lz1/s;->e:F

    .line 221
    .line 222
    invoke-static {v3}, Lb0/l1;->a(F)I

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    int-to-long v4, v2

    .line 227
    shl-long v4, v4, v16

    .line 228
    .line 229
    int-to-long v2, v3

    .line 230
    and-long v2, v2, v17

    .line 231
    .line 232
    or-long/2addr v2, v4

    .line 233
    invoke-static {v11, v12, v2, v3}, LO1/b;->d(JJ)J

    .line 234
    .line 235
    .line 236
    move-result-wide v2

    .line 237
    new-instance v4, Lz1/Q;

    .line 238
    .line 239
    invoke-direct {v4, v1, v15, v2, v3}, Lz1/Q;-><init>(Lz1/P;Lz1/s;J)V

    .line 240
    .line 241
    .line 242
    move-object/from16 v23, v13

    .line 243
    .line 244
    move-object/from16 v24, v14

    .line 245
    .line 246
    goto/16 :goto_b

    .line 247
    .line 248
    :cond_7
    :goto_5
    move-wide/from16 v11, p3

    .line 249
    .line 250
    move-object v14, v1

    .line 251
    goto :goto_7

    .line 252
    :cond_8
    :goto_6
    move-wide/from16 v11, p3

    .line 253
    .line 254
    move-object v14, v1

    .line 255
    move-object/from16 v19, v15

    .line 256
    .line 257
    :goto_7
    invoke-virtual {v2, v9}, Lb0/k1;->a(LO1/n;)V

    .line 258
    .line 259
    .line 260
    invoke-static {v11, v12}, LO1/a;->j(J)I

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    if-nez v7, :cond_9

    .line 265
    .line 266
    if-ne v3, v6, :cond_a

    .line 267
    .line 268
    :cond_9
    invoke-static {v11, v12}, LO1/a;->d(J)Z

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    if-eqz v4, :cond_a

    .line 273
    .line 274
    invoke-static {v11, v12}, LO1/a;->h(J)I

    .line 275
    .line 276
    .line 277
    move-result v4

    .line 278
    goto :goto_8

    .line 279
    :cond_a
    const v4, 0x7fffffff

    .line 280
    .line 281
    .line 282
    :goto_8
    if-nez v7, :cond_b

    .line 283
    .line 284
    if-ne v3, v6, :cond_b

    .line 285
    .line 286
    const/16 v24, 0x1

    .line 287
    .line 288
    goto :goto_9

    .line 289
    :cond_b
    move/from16 v24, v8

    .line 290
    .line 291
    :goto_9
    const-string v3, "layoutIntrinsics must be called first"

    .line 292
    .line 293
    if-ne v1, v4, :cond_c

    .line 294
    .line 295
    goto :goto_a

    .line 296
    :cond_c
    iget-object v5, v2, Lb0/k1;->j:Lz1/t;

    .line 297
    .line 298
    if-eqz v5, :cond_11

    .line 299
    .line 300
    invoke-virtual {v5}, Lz1/t;->b()F

    .line 301
    .line 302
    .line 303
    move-result v5

    .line 304
    invoke-static {v5}, Lb0/l1;->a(F)I

    .line 305
    .line 306
    .line 307
    move-result v5

    .line 308
    invoke-static {v5, v1, v4}, Lui/j;->h(III)I

    .line 309
    .line 310
    .line 311
    move-result v4

    .line 312
    :goto_a
    new-instance v20, Lz1/s;

    .line 313
    .line 314
    iget-object v1, v2, Lb0/k1;->j:Lz1/t;

    .line 315
    .line 316
    if-eqz v1, :cond_10

    .line 317
    .line 318
    invoke-static {v11, v12}, LO1/a;->g(J)I

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    const/4 v6, 0x0

    .line 323
    invoke-static {v6, v4, v6, v3}, LO1/a$a;->b(IIII)J

    .line 324
    .line 325
    .line 326
    move-result-wide v22

    .line 327
    iget v3, v2, Lb0/k1;->f:I

    .line 328
    .line 329
    move-object/from16 v21, v1

    .line 330
    .line 331
    move/from16 v25, v3

    .line 332
    .line 333
    invoke-direct/range {v20 .. v25}, Lz1/s;-><init>(Lz1/t;JII)V

    .line 334
    .line 335
    .line 336
    move-object/from16 v15, v20

    .line 337
    .line 338
    iget v1, v15, Lz1/s;->d:F

    .line 339
    .line 340
    invoke-static {v1}, Lb0/l1;->a(F)I

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    iget v3, v15, Lz1/s;->e:F

    .line 345
    .line 346
    invoke-static {v3}, Lb0/l1;->a(F)I

    .line 347
    .line 348
    .line 349
    move-result v3

    .line 350
    int-to-long v4, v1

    .line 351
    shl-long v4, v4, v16

    .line 352
    .line 353
    int-to-long v6, v3

    .line 354
    and-long v6, v6, v17

    .line 355
    .line 356
    or-long v3, v4, v6

    .line 357
    .line 358
    invoke-static {v11, v12, v3, v4}, LO1/b;->d(JJ)J

    .line 359
    .line 360
    .line 361
    move-result-wide v3

    .line 362
    new-instance v1, Lz1/Q;

    .line 363
    .line 364
    move-object v5, v1

    .line 365
    new-instance v1, Lz1/P;

    .line 366
    .line 367
    iget v7, v2, Lb0/k1;->f:I

    .line 368
    .line 369
    iget-object v8, v2, Lb0/k1;->g:LO1/c;

    .line 370
    .line 371
    iget-object v6, v2, Lb0/k1;->a:Lz1/c;

    .line 372
    .line 373
    move-wide/from16 v20, v3

    .line 374
    .line 375
    iget-object v3, v2, Lb0/k1;->b:Lz1/X;

    .line 376
    .line 377
    iget-object v4, v2, Lb0/k1;->i:Ljava/util/List;

    .line 378
    .line 379
    move-object v10, v5

    .line 380
    iget v5, v2, Lb0/k1;->c:I

    .line 381
    .line 382
    move-object/from16 v22, v6

    .line 383
    .line 384
    iget-boolean v6, v2, Lb0/k1;->e:Z

    .line 385
    .line 386
    iget-object v2, v2, Lb0/k1;->h:LD1/f$a;

    .line 387
    .line 388
    move-object v0, v10

    .line 389
    move-object/from16 v23, v13

    .line 390
    .line 391
    move-object/from16 v24, v14

    .line 392
    .line 393
    move-wide/from16 v13, v20

    .line 394
    .line 395
    move-object v10, v2

    .line 396
    move-object/from16 v2, v22

    .line 397
    .line 398
    invoke-direct/range {v1 .. v12}, Lz1/P;-><init>(Lz1/c;Lz1/X;Ljava/util/List;IZILO1/c;LO1/n;LD1/f$a;J)V

    .line 399
    .line 400
    .line 401
    invoke-direct {v0, v1, v15, v13, v14}, Lz1/Q;-><init>(Lz1/P;Lz1/s;J)V

    .line 402
    .line 403
    .line 404
    move-object v4, v0

    .line 405
    :goto_b
    iget-wide v0, v4, Lz1/Q;->c:J

    .line 406
    .line 407
    shr-long v2, v0, v16

    .line 408
    .line 409
    long-to-int v2, v2

    .line 410
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    and-long v0, v0, v17

    .line 415
    .line 416
    long-to-int v0, v0

    .line 417
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 422
    .line 423
    .line 424
    move-result v1

    .line 425
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    move-object/from16 v14, v24

    .line 430
    .line 431
    invoke-static {v14, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    if-nez v2, :cond_e

    .line 436
    .line 437
    new-instance v2, Lb0/O1;

    .line 438
    .line 439
    if-eqz v19, :cond_d

    .line 440
    .line 441
    move-object/from16 v3, v19

    .line 442
    .line 443
    iget-object v14, v3, Lb0/O1;->c:Lm1/A;

    .line 444
    .line 445
    goto :goto_c

    .line 446
    :cond_d
    const/4 v14, 0x0

    .line 447
    :goto_c
    invoke-direct {v2, v14, v4}, Lb0/O1;-><init>(Lm1/A;Lz1/Q;)V

    .line 448
    .line 449
    .line 450
    move-object/from16 v3, v23

    .line 451
    .line 452
    iget-object v5, v3, Lb0/U0;->i:Lz0/C0;

    .line 453
    .line 454
    invoke-virtual {v5, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 455
    .line 456
    .line 457
    const/4 v6, 0x0

    .line 458
    iput-boolean v6, v3, Lb0/U0;->p:Z

    .line 459
    .line 460
    move-object/from16 v2, p0

    .line 461
    .line 462
    iget-object v5, v2, Lb0/w0;->b:Loi/l;

    .line 463
    .line 464
    invoke-interface {v5, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    iget-object v5, v2, Lb0/w0;->c:LE1/L;

    .line 468
    .line 469
    iget-object v6, v2, Lb0/w0;->d:LE1/B;

    .line 470
    .line 471
    invoke-static {v3, v5, v6}, Lb0/B0;->f(Lb0/U0;LE1/L;LE1/B;)V

    .line 472
    .line 473
    .line 474
    goto :goto_d

    .line 475
    :cond_e
    move-object/from16 v2, p0

    .line 476
    .line 477
    move-object/from16 v3, v23

    .line 478
    .line 479
    :goto_d
    iget v5, v2, Lb0/w0;->f:I

    .line 480
    .line 481
    const/4 v6, 0x1

    .line 482
    if-ne v5, v6, :cond_f

    .line 483
    .line 484
    iget-object v5, v4, Lz1/Q;->b:Lz1/s;

    .line 485
    .line 486
    const/4 v6, 0x0

    .line 487
    invoke-virtual {v5, v6}, Lz1/s;->b(I)F

    .line 488
    .line 489
    .line 490
    move-result v5

    .line 491
    invoke-static {v5}, Lb0/l1;->a(F)I

    .line 492
    .line 493
    .line 494
    move-result v5

    .line 495
    goto :goto_e

    .line 496
    :cond_f
    const/4 v6, 0x0

    .line 497
    move v5, v6

    .line 498
    :goto_e
    iget-object v2, v2, Lb0/w0;->e:LO1/c;

    .line 499
    .line 500
    invoke-interface {v2, v5}, LO1/c;->q1(I)F

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    new-instance v5, LO1/f;

    .line 505
    .line 506
    invoke-direct {v5, v2}, LO1/f;-><init>(F)V

    .line 507
    .line 508
    .line 509
    iget-object v2, v3, Lb0/U0;->g:Lz0/C0;

    .line 510
    .line 511
    invoke-virtual {v2, v5}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 512
    .line 513
    .line 514
    sget-object v2, Lm1/b;->a:Lm1/o;

    .line 515
    .line 516
    iget v3, v4, Lz1/Q;->d:F

    .line 517
    .line 518
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 519
    .line 520
    .line 521
    move-result v3

    .line 522
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 523
    .line 524
    .line 525
    move-result-object v3

    .line 526
    new-instance v5, Lkotlin/Pair;

    .line 527
    .line 528
    invoke-direct {v5, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 529
    .line 530
    .line 531
    sget-object v2, Lm1/b;->b:Lm1/o;

    .line 532
    .line 533
    iget v3, v4, Lz1/Q;->e:F

    .line 534
    .line 535
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 536
    .line 537
    .line 538
    move-result v3

    .line 539
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 540
    .line 541
    .line 542
    move-result-object v3

    .line 543
    new-instance v4, Lkotlin/Pair;

    .line 544
    .line 545
    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 546
    .line 547
    .line 548
    filled-new-array {v5, v4}, [Lkotlin/Pair;

    .line 549
    .line 550
    .line 551
    move-result-object v2

    .line 552
    invoke-static {v2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 553
    .line 554
    .line 555
    move-result-object v2

    .line 556
    new-instance v3, LI/a1;

    .line 557
    .line 558
    const/4 v4, 0x5

    .line 559
    invoke-direct {v3, v4}, LI/a1;-><init>(I)V

    .line 560
    .line 561
    .line 562
    move-object/from16 v4, p1

    .line 563
    .line 564
    invoke-interface {v4, v1, v0, v2, v3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    return-object v0

    .line 569
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 570
    .line 571
    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    throw v0

    .line 575
    :cond_11
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 576
    .line 577
    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    throw v0

    .line 581
    :catchall_0
    move-exception v0

    .line 582
    invoke-static {v1, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 583
    .line 584
    .line 585
    throw v0
.end method

.method public final l(Lm1/v;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lb0/w0;->a:Lb0/U0;

    .line 2
    .line 3
    iget-object p2, p0, Lb0/U0;->a:Lb0/k1;

    .line 4
    .line 5
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Lb0/k1;->a(LO1/n;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lb0/U0;->a:Lb0/k1;

    .line 13
    .line 14
    iget-object p0, p0, Lb0/k1;->j:Lz1/t;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lz1/t;->b()F

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-static {p0}, Lb0/l1;->a(F)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "layoutIntrinsics must be called first"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0
.end method
