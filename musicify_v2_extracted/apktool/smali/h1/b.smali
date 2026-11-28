.class public final Lh1/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Lh1/g;

.field public b:Lh1/g;

.field public c:Lkotlin/jvm/internal/n;

.field public d:LNj/G;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lh1/b$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lh1/b$a;-><init>(Lh1/b;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lh1/b;->c:Lkotlin/jvm/internal/n;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(JJLgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    instance-of v2, v1, Lh1/c;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lh1/c;

    .line 11
    .line 12
    iget v3, v2, Lh1/c;->c:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lh1/c;->c:I

    .line 22
    .line 23
    :goto_0
    move-object v8, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Lh1/c;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, Lh1/c;-><init>(Lh1/b;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v8, Lh1/c;->a:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v3, v8, Lh1/c;->c:I

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    const/4 v5, 0x2

    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    if-eq v3, v4, :cond_2

    .line 42
    .line 43
    if-ne v3, v5, :cond_1

    .line 44
    .line 45
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_14

    .line 49
    .line 50
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0

    .line 58
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_b

    .line 62
    .line 63
    :cond_3
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, v0, Lh1/b;->a:Lh1/g;

    .line 67
    .line 68
    const/16 v3, 0x10

    .line 69
    .line 70
    const/4 v6, 0x0

    .line 71
    const-class v7, Lh1/g;

    .line 72
    .line 73
    const/high16 v9, 0x40000

    .line 74
    .line 75
    const-string v10, "visitAncestors called on an unattached node"

    .line 76
    .line 77
    if-eqz v1, :cond_10

    .line 78
    .line 79
    iget-boolean v12, v1, LO0/i$c;->H:Z

    .line 80
    .line 81
    if-eqz v12, :cond_10

    .line 82
    .line 83
    iget-object v12, v1, LO0/i$c;->a:LO0/i$c;

    .line 84
    .line 85
    iget-boolean v12, v12, LO0/i$c;->H:Z

    .line 86
    .line 87
    if-nez v12, :cond_4

    .line 88
    .line 89
    invoke-static {v10}, Ll1/a;->b(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    iget-object v12, v1, LO0/i$c;->a:LO0/i$c;

    .line 93
    .line 94
    iget-object v12, v12, LO0/i$c;->e:LO0/i$c;

    .line 95
    .line 96
    invoke-static {v1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 97
    .line 98
    .line 99
    move-result-object v13

    .line 100
    :goto_2
    if-eqz v13, :cond_f

    .line 101
    .line 102
    iget-object v14, v13, Lo1/E;->i0:Lo1/b0;

    .line 103
    .line 104
    iget-object v14, v14, Lo1/b0;->f:LO0/i$c;

    .line 105
    .line 106
    iget v14, v14, LO0/i$c;->d:I

    .line 107
    .line 108
    and-int/2addr v14, v9

    .line 109
    if-eqz v14, :cond_d

    .line 110
    .line 111
    :goto_3
    if-eqz v12, :cond_d

    .line 112
    .line 113
    iget v14, v12, LO0/i$c;->c:I

    .line 114
    .line 115
    and-int/2addr v14, v9

    .line 116
    if-eqz v14, :cond_c

    .line 117
    .line 118
    move-object v14, v12

    .line 119
    const/4 v15, 0x0

    .line 120
    :goto_4
    if-eqz v14, :cond_c

    .line 121
    .line 122
    move/from16 p5, v9

    .line 123
    .line 124
    instance-of v9, v14, Lo1/L0;

    .line 125
    .line 126
    if-eqz v9, :cond_5

    .line 127
    .line 128
    check-cast v14, Lo1/L0;

    .line 129
    .line 130
    invoke-virtual {v1}, Lh1/g;->x()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    invoke-interface {v14}, Lo1/L0;->x()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v11

    .line 138
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v9

    .line 142
    if-eqz v9, :cond_b

    .line 143
    .line 144
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    if-ne v7, v9, :cond_b

    .line 149
    .line 150
    goto/16 :goto_9

    .line 151
    .line 152
    :cond_5
    iget v9, v14, LO0/i$c;->c:I

    .line 153
    .line 154
    and-int v9, v9, p5

    .line 155
    .line 156
    if-eqz v9, :cond_b

    .line 157
    .line 158
    instance-of v9, v14, Lo1/m;

    .line 159
    .line 160
    if-eqz v9, :cond_b

    .line 161
    .line 162
    move-object v9, v14

    .line 163
    check-cast v9, Lo1/m;

    .line 164
    .line 165
    iget-object v9, v9, Lo1/m;->M:LO0/i$c;

    .line 166
    .line 167
    move v11, v6

    .line 168
    :goto_5
    if-eqz v9, :cond_a

    .line 169
    .line 170
    iget v5, v9, LO0/i$c;->c:I

    .line 171
    .line 172
    and-int v5, v5, p5

    .line 173
    .line 174
    if-eqz v5, :cond_9

    .line 175
    .line 176
    add-int/lit8 v11, v11, 0x1

    .line 177
    .line 178
    if-ne v11, v4, :cond_6

    .line 179
    .line 180
    move-object v14, v9

    .line 181
    goto :goto_6

    .line 182
    :cond_6
    if-nez v15, :cond_7

    .line 183
    .line 184
    new-instance v15, LB0/c;

    .line 185
    .line 186
    new-array v5, v3, [LO0/i$c;

    .line 187
    .line 188
    invoke-direct {v15, v6, v5}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    :cond_7
    if-eqz v14, :cond_8

    .line 192
    .line 193
    invoke-virtual {v15, v14}, LB0/c;->e(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    const/4 v14, 0x0

    .line 197
    :cond_8
    invoke-virtual {v15, v9}, LB0/c;->e(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    :cond_9
    :goto_6
    iget-object v9, v9, LO0/i$c;->f:LO0/i$c;

    .line 201
    .line 202
    const/4 v5, 0x2

    .line 203
    goto :goto_5

    .line 204
    :cond_a
    if-ne v11, v4, :cond_b

    .line 205
    .line 206
    :goto_7
    move/from16 v9, p5

    .line 207
    .line 208
    const/4 v5, 0x2

    .line 209
    goto :goto_4

    .line 210
    :cond_b
    invoke-static {v15}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 211
    .line 212
    .line 213
    move-result-object v14

    .line 214
    goto :goto_7

    .line 215
    :cond_c
    move/from16 p5, v9

    .line 216
    .line 217
    iget-object v12, v12, LO0/i$c;->e:LO0/i$c;

    .line 218
    .line 219
    move/from16 v9, p5

    .line 220
    .line 221
    const/4 v5, 0x2

    .line 222
    goto :goto_3

    .line 223
    :cond_d
    move/from16 p5, v9

    .line 224
    .line 225
    invoke-virtual {v13}, Lo1/E;->H()Lo1/E;

    .line 226
    .line 227
    .line 228
    move-result-object v13

    .line 229
    if-eqz v13, :cond_e

    .line 230
    .line 231
    iget-object v5, v13, Lo1/E;->i0:Lo1/b0;

    .line 232
    .line 233
    if-eqz v5, :cond_e

    .line 234
    .line 235
    iget-object v5, v5, Lo1/b0;->e:Lo1/I0;

    .line 236
    .line 237
    move-object v12, v5

    .line 238
    goto :goto_8

    .line 239
    :cond_e
    const/4 v12, 0x0

    .line 240
    :goto_8
    move/from16 v9, p5

    .line 241
    .line 242
    const/4 v5, 0x2

    .line 243
    goto/16 :goto_2

    .line 244
    .line 245
    :cond_f
    move/from16 p5, v9

    .line 246
    .line 247
    const/4 v14, 0x0

    .line 248
    :goto_9
    check-cast v14, Lh1/g;

    .line 249
    .line 250
    goto :goto_a

    .line 251
    :cond_10
    move/from16 p5, v9

    .line 252
    .line 253
    const/4 v14, 0x0

    .line 254
    :goto_a
    const-wide/16 v11, 0x0

    .line 255
    .line 256
    if-nez v14, :cond_12

    .line 257
    .line 258
    iget-object v3, v0, Lh1/b;->b:Lh1/g;

    .line 259
    .line 260
    if-eqz v3, :cond_21

    .line 261
    .line 262
    iput v4, v8, Lh1/c;->c:I

    .line 263
    .line 264
    move-wide/from16 v4, p1

    .line 265
    .line 266
    move-wide/from16 v6, p3

    .line 267
    .line 268
    invoke-virtual/range {v3 .. v8}, Lh1/g;->z(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    if-ne v1, v2, :cond_11

    .line 273
    .line 274
    goto/16 :goto_13

    .line 275
    .line 276
    :cond_11
    :goto_b
    check-cast v1, LO1/s;

    .line 277
    .line 278
    iget-wide v11, v1, LO1/s;->a:J

    .line 279
    .line 280
    goto/16 :goto_15

    .line 281
    .line 282
    :cond_12
    iget-object v0, v0, Lh1/b;->a:Lh1/g;

    .line 283
    .line 284
    if-eqz v0, :cond_1f

    .line 285
    .line 286
    iget-boolean v1, v0, LO0/i$c;->H:Z

    .line 287
    .line 288
    if-eqz v1, :cond_1f

    .line 289
    .line 290
    iget-object v1, v0, LO0/i$c;->a:LO0/i$c;

    .line 291
    .line 292
    iget-boolean v1, v1, LO0/i$c;->H:Z

    .line 293
    .line 294
    if-nez v1, :cond_13

    .line 295
    .line 296
    invoke-static {v10}, Ll1/a;->b(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    :cond_13
    iget-object v1, v0, LO0/i$c;->a:LO0/i$c;

    .line 300
    .line 301
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 302
    .line 303
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    :goto_c
    if-eqz v5, :cond_1e

    .line 308
    .line 309
    iget-object v9, v5, Lo1/E;->i0:Lo1/b0;

    .line 310
    .line 311
    iget-object v9, v9, Lo1/b0;->f:LO0/i$c;

    .line 312
    .line 313
    iget v9, v9, LO0/i$c;->d:I

    .line 314
    .line 315
    and-int v9, v9, p5

    .line 316
    .line 317
    if-eqz v9, :cond_1c

    .line 318
    .line 319
    :goto_d
    if-eqz v1, :cond_1c

    .line 320
    .line 321
    iget v9, v1, LO0/i$c;->c:I

    .line 322
    .line 323
    and-int v9, v9, p5

    .line 324
    .line 325
    if-eqz v9, :cond_1b

    .line 326
    .line 327
    move-object v9, v1

    .line 328
    const/4 v10, 0x0

    .line 329
    :goto_e
    if-eqz v9, :cond_1b

    .line 330
    .line 331
    instance-of v13, v9, Lo1/L0;

    .line 332
    .line 333
    if-eqz v13, :cond_14

    .line 334
    .line 335
    check-cast v9, Lo1/L0;

    .line 336
    .line 337
    invoke-virtual {v0}, Lh1/g;->x()Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v13

    .line 341
    invoke-interface {v9}, Lo1/L0;->x()Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v14

    .line 345
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result v13

    .line 349
    if-eqz v13, :cond_1a

    .line 350
    .line 351
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 352
    .line 353
    .line 354
    move-result-object v13

    .line 355
    if-ne v7, v13, :cond_1a

    .line 356
    .line 357
    move-object/from16 v16, v9

    .line 358
    .line 359
    goto :goto_11

    .line 360
    :cond_14
    iget v13, v9, LO0/i$c;->c:I

    .line 361
    .line 362
    and-int v13, v13, p5

    .line 363
    .line 364
    if-eqz v13, :cond_1a

    .line 365
    .line 366
    instance-of v13, v9, Lo1/m;

    .line 367
    .line 368
    if-eqz v13, :cond_1a

    .line 369
    .line 370
    move-object v13, v9

    .line 371
    check-cast v13, Lo1/m;

    .line 372
    .line 373
    iget-object v13, v13, Lo1/m;->M:LO0/i$c;

    .line 374
    .line 375
    move v14, v6

    .line 376
    :goto_f
    if-eqz v13, :cond_19

    .line 377
    .line 378
    iget v15, v13, LO0/i$c;->c:I

    .line 379
    .line 380
    and-int v15, v15, p5

    .line 381
    .line 382
    if-eqz v15, :cond_18

    .line 383
    .line 384
    add-int/lit8 v14, v14, 0x1

    .line 385
    .line 386
    if-ne v14, v4, :cond_15

    .line 387
    .line 388
    move-object v9, v13

    .line 389
    goto :goto_10

    .line 390
    :cond_15
    if-nez v10, :cond_16

    .line 391
    .line 392
    new-instance v10, LB0/c;

    .line 393
    .line 394
    new-array v15, v3, [LO0/i$c;

    .line 395
    .line 396
    invoke-direct {v10, v6, v15}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    :cond_16
    if-eqz v9, :cond_17

    .line 400
    .line 401
    invoke-virtual {v10, v9}, LB0/c;->e(Ljava/lang/Object;)V

    .line 402
    .line 403
    .line 404
    const/4 v9, 0x0

    .line 405
    :cond_17
    invoke-virtual {v10, v13}, LB0/c;->e(Ljava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    :cond_18
    :goto_10
    iget-object v13, v13, LO0/i$c;->f:LO0/i$c;

    .line 409
    .line 410
    goto :goto_f

    .line 411
    :cond_19
    if-ne v14, v4, :cond_1a

    .line 412
    .line 413
    goto :goto_e

    .line 414
    :cond_1a
    invoke-static {v10}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 415
    .line 416
    .line 417
    move-result-object v9

    .line 418
    goto :goto_e

    .line 419
    :cond_1b
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 420
    .line 421
    goto :goto_d

    .line 422
    :cond_1c
    invoke-virtual {v5}, Lo1/E;->H()Lo1/E;

    .line 423
    .line 424
    .line 425
    move-result-object v5

    .line 426
    if-eqz v5, :cond_1d

    .line 427
    .line 428
    iget-object v1, v5, Lo1/E;->i0:Lo1/b0;

    .line 429
    .line 430
    if-eqz v1, :cond_1d

    .line 431
    .line 432
    iget-object v1, v1, Lo1/b0;->e:Lo1/I0;

    .line 433
    .line 434
    goto :goto_c

    .line 435
    :cond_1d
    const/4 v1, 0x0

    .line 436
    goto/16 :goto_c

    .line 437
    .line 438
    :cond_1e
    const/16 v16, 0x0

    .line 439
    .line 440
    :goto_11
    move-object/from16 v0, v16

    .line 441
    .line 442
    check-cast v0, Lh1/g;

    .line 443
    .line 444
    move-object v3, v0

    .line 445
    goto :goto_12

    .line 446
    :cond_1f
    const/4 v3, 0x0

    .line 447
    :goto_12
    if-eqz v3, :cond_21

    .line 448
    .line 449
    const/4 v0, 0x2

    .line 450
    iput v0, v8, Lh1/c;->c:I

    .line 451
    .line 452
    move-wide/from16 v4, p1

    .line 453
    .line 454
    move-wide/from16 v6, p3

    .line 455
    .line 456
    invoke-virtual/range {v3 .. v8}, Lh1/g;->z(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    if-ne v1, v2, :cond_20

    .line 461
    .line 462
    :goto_13
    return-object v2

    .line 463
    :cond_20
    :goto_14
    check-cast v1, LO1/s;

    .line 464
    .line 465
    iget-wide v11, v1, LO1/s;->a:J

    .line 466
    .line 467
    :cond_21
    :goto_15
    new-instance v0, LO1/s;

    .line 468
    .line 469
    invoke-direct {v0, v11, v12}, LO1/s;-><init>(J)V

    .line 470
    .line 471
    .line 472
    return-object v0
.end method

.method public final b(JLgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p3, Lh1/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lh1/d;

    .line 7
    .line 8
    iget v1, v0, Lh1/d;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lh1/d;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lh1/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lh1/d;-><init>(Lh1/b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lh1/d;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lh1/d;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_7

    .line 40
    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lh1/b;->a:Lh1/g;

    .line 53
    .line 54
    const/4 p3, 0x0

    .line 55
    if-eqz p0, :cond_f

    .line 56
    .line 57
    iget-boolean v2, p0, LO0/i$c;->H:Z

    .line 58
    .line 59
    if-eqz v2, :cond_f

    .line 60
    .line 61
    iget-object v2, p0, LO0/i$c;->a:LO0/i$c;

    .line 62
    .line 63
    iget-boolean v2, v2, LO0/i$c;->H:Z

    .line 64
    .line 65
    if-nez v2, :cond_3

    .line 66
    .line 67
    const-string v2, "visitAncestors called on an unattached node"

    .line 68
    .line 69
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :cond_3
    iget-object v2, p0, LO0/i$c;->a:LO0/i$c;

    .line 73
    .line 74
    iget-object v2, v2, LO0/i$c;->e:LO0/i$c;

    .line 75
    .line 76
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    :goto_1
    if-eqz v4, :cond_e

    .line 81
    .line 82
    iget-object v5, v4, Lo1/E;->i0:Lo1/b0;

    .line 83
    .line 84
    iget-object v5, v5, Lo1/b0;->f:LO0/i$c;

    .line 85
    .line 86
    iget v5, v5, LO0/i$c;->d:I

    .line 87
    .line 88
    const/high16 v6, 0x40000

    .line 89
    .line 90
    and-int/2addr v5, v6

    .line 91
    if-eqz v5, :cond_c

    .line 92
    .line 93
    :goto_2
    if-eqz v2, :cond_c

    .line 94
    .line 95
    iget v5, v2, LO0/i$c;->c:I

    .line 96
    .line 97
    and-int/2addr v5, v6

    .line 98
    if-eqz v5, :cond_b

    .line 99
    .line 100
    move-object v7, p3

    .line 101
    move-object v5, v2

    .line 102
    :goto_3
    if-eqz v5, :cond_b

    .line 103
    .line 104
    instance-of v8, v5, Lo1/L0;

    .line 105
    .line 106
    if-eqz v8, :cond_4

    .line 107
    .line 108
    check-cast v5, Lo1/L0;

    .line 109
    .line 110
    invoke-virtual {p0}, Lh1/g;->x()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    invoke-interface {v5}, Lo1/L0;->x()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    if-eqz v8, :cond_a

    .line 123
    .line 124
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    const-class v9, Lh1/g;

    .line 129
    .line 130
    if-ne v9, v8, :cond_a

    .line 131
    .line 132
    move-object p3, v5

    .line 133
    goto :goto_6

    .line 134
    :cond_4
    iget v8, v5, LO0/i$c;->c:I

    .line 135
    .line 136
    and-int/2addr v8, v6

    .line 137
    if-eqz v8, :cond_a

    .line 138
    .line 139
    instance-of v8, v5, Lo1/m;

    .line 140
    .line 141
    if-eqz v8, :cond_a

    .line 142
    .line 143
    move-object v8, v5

    .line 144
    check-cast v8, Lo1/m;

    .line 145
    .line 146
    iget-object v8, v8, Lo1/m;->M:LO0/i$c;

    .line 147
    .line 148
    const/4 v9, 0x0

    .line 149
    move v10, v9

    .line 150
    :goto_4
    if-eqz v8, :cond_9

    .line 151
    .line 152
    iget v11, v8, LO0/i$c;->c:I

    .line 153
    .line 154
    and-int/2addr v11, v6

    .line 155
    if-eqz v11, :cond_8

    .line 156
    .line 157
    add-int/lit8 v10, v10, 0x1

    .line 158
    .line 159
    if-ne v10, v3, :cond_5

    .line 160
    .line 161
    move-object v5, v8

    .line 162
    goto :goto_5

    .line 163
    :cond_5
    if-nez v7, :cond_6

    .line 164
    .line 165
    new-instance v7, LB0/c;

    .line 166
    .line 167
    const/16 v11, 0x10

    .line 168
    .line 169
    new-array v11, v11, [LO0/i$c;

    .line 170
    .line 171
    invoke-direct {v7, v9, v11}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    :cond_6
    if-eqz v5, :cond_7

    .line 175
    .line 176
    invoke-virtual {v7, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    move-object v5, p3

    .line 180
    :cond_7
    invoke-virtual {v7, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :cond_8
    :goto_5
    iget-object v8, v8, LO0/i$c;->f:LO0/i$c;

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_9
    if-ne v10, v3, :cond_a

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_a
    invoke-static {v7}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    goto :goto_3

    .line 194
    :cond_b
    iget-object v2, v2, LO0/i$c;->e:LO0/i$c;

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_c
    invoke-virtual {v4}, Lo1/E;->H()Lo1/E;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    if-eqz v4, :cond_d

    .line 202
    .line 203
    iget-object v2, v4, Lo1/E;->i0:Lo1/b0;

    .line 204
    .line 205
    if-eqz v2, :cond_d

    .line 206
    .line 207
    iget-object v2, v2, Lo1/b0;->e:Lo1/I0;

    .line 208
    .line 209
    goto/16 :goto_1

    .line 210
    .line 211
    :cond_d
    move-object v2, p3

    .line 212
    goto/16 :goto_1

    .line 213
    .line 214
    :cond_e
    :goto_6
    check-cast p3, Lh1/g;

    .line 215
    .line 216
    :cond_f
    if-eqz p3, :cond_11

    .line 217
    .line 218
    iput v3, v0, Lh1/d;->c:I

    .line 219
    .line 220
    invoke-virtual {p3, p1, p2, v0}, Lh1/g;->F1(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object p3

    .line 224
    if-ne p3, v1, :cond_10

    .line 225
    .line 226
    return-object v1

    .line 227
    :cond_10
    :goto_7
    check-cast p3, LO1/s;

    .line 228
    .line 229
    iget-wide p0, p3, LO1/s;->a:J

    .line 230
    .line 231
    goto :goto_8

    .line 232
    :cond_11
    const-wide/16 p0, 0x0

    .line 233
    .line 234
    :goto_8
    new-instance p2, LO1/s;

    .line 235
    .line 236
    invoke-direct {p2, p0, p1}, LO1/s;-><init>(J)V

    .line 237
    .line 238
    .line 239
    return-object p2
.end method

.method public final c()LNj/G;
    .locals 1

    .line 1
    iget-object p0, p0, Lh1/b;->c:Lkotlin/jvm/internal/n;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LNj/G;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v0, "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."

    .line 15
    .line 16
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method
