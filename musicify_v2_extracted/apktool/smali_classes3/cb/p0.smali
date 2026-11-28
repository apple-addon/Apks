.class public final Lcb/p0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move/from16 v9, p3

    .line 6
    .line 7
    const v1, 0x354c640a

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p2

    .line 11
    .line 12
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    invoke-virtual {v5, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x2

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v1, v2

    .line 26
    :goto_0
    or-int/2addr v1, v9

    .line 27
    invoke-virtual {v5, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    const/16 v3, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v3, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v1, v3

    .line 39
    and-int/lit8 v3, v1, 0x13

    .line 40
    .line 41
    const/16 v4, 0x12

    .line 42
    .line 43
    if-ne v3, v4, :cond_3

    .line 44
    .line 45
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_8

    .line 56
    .line 57
    :cond_3
    :goto_2
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 58
    .line 59
    const v4, 0x7f0705bc

    .line 60
    .line 61
    .line 62
    invoke-static {v5, v4}, LE1/M;->f(Lz0/n;I)F

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    invoke-static {v3, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    sget-object v6, La0/h;->a:La0/g;

    .line 71
    .line 72
    invoke-static {v4, v6}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    const v7, 0x7f060370

    .line 77
    .line 78
    .line 79
    invoke-static {v5, v7}, Lu1/a;->a(Lz0/n;I)J

    .line 80
    .line 81
    .line 82
    move-result-wide v10

    .line 83
    new-instance v7, LV0/y;

    .line 84
    .line 85
    invoke-direct {v7, v10, v11}, LV0/y;-><init>(J)V

    .line 86
    .line 87
    .line 88
    const v10, 0x7f060371

    .line 89
    .line 90
    .line 91
    invoke-static {v5, v10}, Lu1/a;->a(Lz0/n;I)J

    .line 92
    .line 93
    .line 94
    move-result-wide v10

    .line 95
    new-instance v12, LV0/y;

    .line 96
    .line 97
    invoke-direct {v12, v10, v11}, LV0/y;-><init>(J)V

    .line 98
    .line 99
    .line 100
    filled-new-array {v7, v12}, [LV0/y;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-static {v7}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    const/4 v10, 0x0

    .line 109
    const/16 v11, 0xe

    .line 110
    .line 111
    invoke-static {v7, v10, v10, v11}, LV0/v$a;->g(Ljava/util/List;FFI)LV0/S;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    const/4 v10, 0x0

    .line 116
    const/4 v12, 0x6

    .line 117
    invoke-static {v4, v7, v10, v12}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    sget-object v7, LO0/c$a;->e:LO0/e;

    .line 122
    .line 123
    const/4 v13, 0x0

    .line 124
    invoke-static {v7, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    iget-wide v14, v5, Lz0/q;->T:J

    .line 129
    .line 130
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 131
    .line 132
    .line 133
    move-result v14

    .line 134
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 135
    .line 136
    .line 137
    move-result-object v15

    .line 138
    invoke-static {v4, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 143
    .line 144
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 148
    .line 149
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 150
    .line 151
    .line 152
    move/from16 v16, v11

    .line 153
    .line 154
    iget-boolean v11, v5, Lz0/q;->S:Z

    .line 155
    .line 156
    if-eqz v11, :cond_4

    .line 157
    .line 158
    invoke-virtual {v5, v10}, Lz0/q;->H(Loi/a;)V

    .line 159
    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_4
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 163
    .line 164
    .line 165
    :goto_3
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 166
    .line 167
    invoke-static {v7, v10, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 171
    .line 172
    invoke-static {v15, v7, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 173
    .line 174
    .line 175
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 180
    .line 181
    invoke-static {v5, v7, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 182
    .line 183
    .line 184
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 185
    .line 186
    invoke-static {v5, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 187
    .line 188
    .line 189
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 190
    .line 191
    invoke-static {v4, v7, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 192
    .line 193
    .line 194
    const/4 v10, 0x1

    .line 195
    if-eqz v0, :cond_6

    .line 196
    .line 197
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    if-nez v4, :cond_5

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_5
    const v2, 0x702354ee

    .line 205
    .line 206
    .line 207
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 208
    .line 209
    .line 210
    sget-object v2, Lm1/k$a;->a:Lm1/k$a$a;

    .line 211
    .line 212
    const/high16 v4, 0x3f800000    # 1.0f

    .line 213
    .line 214
    invoke-static {v3, v4}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    invoke-static {v3, v6}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    and-int/lit8 v1, v1, 0xe

    .line 223
    .line 224
    const v4, 0x180030

    .line 225
    .line 226
    .line 227
    or-int v6, v1, v4

    .line 228
    .line 229
    const/4 v1, 0x0

    .line 230
    const/4 v4, 0x0

    .line 231
    const/16 v7, 0xfb8

    .line 232
    .line 233
    move-object/from16 v35, v3

    .line 234
    .line 235
    move-object v3, v2

    .line 236
    move-object/from16 v2, v35

    .line 237
    .line 238
    invoke-static/range {v0 .. v7}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 242
    .line 243
    .line 244
    move v1, v10

    .line 245
    goto/16 :goto_7

    .line 246
    .line 247
    :cond_6
    :goto_4
    const v1, 0x7027b8cd

    .line 248
    .line 249
    .line 250
    invoke-virtual {v5, v1}, Lz0/q;->P(I)V

    .line 251
    .line 252
    .line 253
    if-eqz v8, :cond_8

    .line 254
    .line 255
    invoke-static {v8}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    if-eqz v1, :cond_8

    .line 264
    .line 265
    const-string v3, " "

    .line 266
    .line 267
    filled-new-array {v3}, [Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    invoke-static {v1, v3, v12}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    check-cast v1, Ljava/lang/Iterable;

    .line 276
    .line 277
    new-instance v3, Ljava/util/ArrayList;

    .line 278
    .line 279
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 280
    .line 281
    .line 282
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    :cond_7
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 287
    .line 288
    .line 289
    move-result v4

    .line 290
    if-eqz v4, :cond_9

    .line 291
    .line 292
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    move-object v6, v4

    .line 297
    check-cast v6, Ljava/lang/String;

    .line 298
    .line 299
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 300
    .line 301
    .line 302
    move-result v6

    .line 303
    if-lez v6, :cond_7

    .line 304
    .line 305
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    goto :goto_5

    .line 309
    :cond_8
    const/4 v3, 0x0

    .line 310
    :cond_9
    if-nez v3, :cond_a

    .line 311
    .line 312
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 313
    .line 314
    :cond_a
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    if-lt v1, v2, :cond_b

    .line 319
    .line 320
    invoke-interface {v3, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    check-cast v1, Ljava/lang/CharSequence;

    .line 325
    .line 326
    invoke-static {v1}, LGj/B;->n0(Ljava/lang/CharSequence;)C

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    invoke-static {v1}, Ljava/lang/Character;->toUpperCase(C)C

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    check-cast v2, Ljava/lang/CharSequence;

    .line 339
    .line 340
    invoke-static {v2}, LGj/B;->n0(Ljava/lang/CharSequence;)C

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    invoke-static {v2}, Ljava/lang/Character;->toUpperCase(C)C

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    new-instance v3, Ljava/lang/StringBuilder;

    .line 349
    .line 350
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v1

    .line 363
    goto :goto_6

    .line 364
    :cond_b
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 365
    .line 366
    .line 367
    move-result v1

    .line 368
    if-ne v1, v10, :cond_c

    .line 369
    .line 370
    invoke-interface {v3, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    check-cast v1, Ljava/lang/CharSequence;

    .line 375
    .line 376
    invoke-static {v1}, LGj/B;->n0(Ljava/lang/CharSequence;)C

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    invoke-static {v1}, Ljava/lang/Character;->toUpperCase(C)C

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    invoke-static {v1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    goto :goto_6

    .line 389
    :cond_c
    const-string v1, ""

    .line 390
    .line 391
    :goto_6
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 392
    .line 393
    invoke-virtual {v5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    check-cast v2, Lbc/g;

    .line 398
    .line 399
    iget-object v2, v2, Lbc/g;->b:Lg8/a;

    .line 400
    .line 401
    invoke-virtual {v2, v5}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 402
    .line 403
    .line 404
    move-result-object v30

    .line 405
    move v2, v13

    .line 406
    sget-wide v12, LV0/y;->e:J

    .line 407
    .line 408
    const/16 v29, 0x0

    .line 409
    .line 410
    const/16 v32, 0x180

    .line 411
    .line 412
    const/4 v11, 0x0

    .line 413
    const-wide/16 v14, 0x0

    .line 414
    .line 415
    const/16 v16, 0x0

    .line 416
    .line 417
    const/16 v17, 0x0

    .line 418
    .line 419
    const/16 v18, 0x0

    .line 420
    .line 421
    const-wide/16 v19, 0x0

    .line 422
    .line 423
    const/16 v21, 0x0

    .line 424
    .line 425
    const/16 v22, 0x0

    .line 426
    .line 427
    const-wide/16 v23, 0x0

    .line 428
    .line 429
    const/16 v25, 0x0

    .line 430
    .line 431
    const/16 v26, 0x0

    .line 432
    .line 433
    const/16 v27, 0x0

    .line 434
    .line 435
    const/16 v28, 0x0

    .line 436
    .line 437
    const/16 v33, 0x0

    .line 438
    .line 439
    const v34, 0x1fffa

    .line 440
    .line 441
    .line 442
    move/from16 v31, v10

    .line 443
    .line 444
    move-object v10, v1

    .line 445
    move/from16 v1, v31

    .line 446
    .line 447
    move-object/from16 v31, v5

    .line 448
    .line 449
    invoke-static/range {v10 .. v34}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 453
    .line 454
    .line 455
    :goto_7
    invoke-virtual {v5, v1}, Lz0/q;->Y(Z)V

    .line 456
    .line 457
    .line 458
    :goto_8
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    if-eqz v1, :cond_d

    .line 463
    .line 464
    new-instance v2, LTa/b0;

    .line 465
    .line 466
    const/4 v3, 0x1

    .line 467
    invoke-direct {v2, v9, v3, v0, v8}, LTa/b0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 468
    .line 469
    .line 470
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 471
    .line 472
    :cond_d
    return-void
.end method

.method public static final b(Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V
    .locals 36
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    const-string v0, "onAllowClick"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onDismissClick"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, -0x75a278c1    # -1.06662E-32f

    move-object/from16 v5, p4

    .line 1
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v10

    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p5, v0

    invoke-virtual {v10, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/16 v5, 0x20

    goto :goto_1

    :cond_1
    const/16 v5, 0x10

    :goto_1
    or-int/2addr v0, v5

    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x100

    goto :goto_2

    :cond_2
    const/16 v5, 0x80

    :goto_2
    or-int/2addr v0, v5

    invoke-virtual {v10, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    const/16 v5, 0x800

    goto :goto_3

    :cond_3
    const/16 v5, 0x400

    :goto_3
    or-int/2addr v0, v5

    and-int/lit16 v5, v0, 0x493

    const/16 v6, 0x492

    if-ne v5, v6, :cond_5

    invoke-virtual {v10}, Lz0/q;->j()Z

    move-result v5

    if-nez v5, :cond_4

    goto :goto_4

    .line 2
    :cond_4
    invoke-virtual {v10}, Lz0/q;->I()V

    goto/16 :goto_a

    .line 3
    :cond_5
    :goto_4
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    const/high16 v5, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v14, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v6

    .line 5
    sget-object v7, LO0/c$a;->a:LO0/e;

    const/4 v8, 0x0

    .line 6
    invoke-static {v7, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v7

    .line 7
    iget-wide v11, v10, Lz0/q;->T:J

    .line 8
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    .line 9
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    move-result-object v11

    .line 10
    invoke-static {v6, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v6

    .line 11
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 13
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 14
    iget-boolean v15, v10, Lz0/q;->S:Z

    if-eqz v15, :cond_6

    .line 15
    invoke-virtual {v10, v12}, Lz0/q;->H(Loi/a;)V

    goto :goto_5

    .line 16
    :cond_6
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 17
    :goto_5
    sget-object v15, Lo1/g$a;->f:Lo1/g$a$c;

    .line 18
    invoke-static {v7, v15, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 19
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 20
    invoke-static {v11, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    .line 22
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 23
    invoke-static {v10, v9, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 24
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 25
    invoke-static {v10, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 26
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 27
    invoke-static {v6, v13, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 28
    invoke-static {v14, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v6

    move/from16 v29, v0

    .line 29
    sget-object v0, LS/e;->c:LS/e$l;

    .line 30
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 31
    invoke-static {v0, v5, v10, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v5

    .line 32
    iget-wide v3, v10, Lz0/q;->T:J

    .line 33
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 34
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    move-result-object v4

    .line 35
    invoke-static {v6, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v6

    .line 36
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 37
    iget-boolean v8, v10, Lz0/q;->S:Z

    if-eqz v8, :cond_7

    .line 38
    invoke-virtual {v10, v12}, Lz0/q;->H(Loi/a;)V

    goto :goto_6

    .line 39
    :cond_7
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 40
    :goto_6
    invoke-static {v5, v15, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 41
    invoke-static {v4, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 42
    invoke-static {v3, v10, v11, v10, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 43
    invoke-static {v6, v13, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v3, 0x7f0700e6

    move-object v4, v15

    .line 44
    invoke-static {v10, v3}, LE1/M;->f(Lz0/n;I)F

    move-result v15

    .line 45
    invoke-static {v10, v3}, LE1/M;->f(Lz0/n;I)F

    move-result v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0xc

    .line 46
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v5

    move-object v6, v9

    sget-object v9, Lcb/f;->a:LH0/h;

    shr-int/lit8 v8, v29, 0x9

    and-int/lit8 v8, v8, 0xe

    const/high16 v15, 0x180000

    or-int/2addr v8, v15

    move-object v15, v7

    const/4 v7, 0x0

    move-object/from16 v16, v11

    move v11, v8

    const/4 v8, 0x0

    move-object/from16 v17, v6

    const/4 v6, 0x0

    move-object/from16 v18, v12

    const/16 v12, 0x3c

    move-object/from16 v30, v4

    move-object/from16 v31, v15

    move-object/from16 v32, v16

    move-object/from16 v33, v17

    move-object/from16 v3, v18

    const/high16 v15, 0x3f800000    # 1.0f

    move-object/from16 v4, p3

    .line 47
    invoke-static/range {v4 .. v12}, Lw0/N1;->b(Loi/a;LO0/i;ZLw0/H1;LV0/f0;LH0/h;Lz0/n;II)V

    float-to-double v4, v15

    const-wide/16 v6, 0x0

    cmpl-double v4, v4, v6

    if-lez v4, :cond_8

    goto :goto_7

    .line 48
    :cond_8
    const-string v4, "invalid weight; must be greater than zero"

    .line 49
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 50
    :goto_7
    new-instance v4, LS/x0;

    const/4 v5, 0x1

    invoke-direct {v4, v15, v5}, LS/x0;-><init>(FZ)V

    .line 51
    invoke-static {v4, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v4

    .line 52
    invoke-static {v10}, LK/i1;->b(Lz0/n;)LK/p1;

    move-result-object v6

    .line 53
    invoke-static {v4, v6, v5, v5}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    move-result-object v4

    const v6, 0x7f0703c3

    .line 54
    invoke-static {v10, v6}, LE1/M;->f(Lz0/n;I)F

    move-result v6

    const/4 v7, 0x0

    const/4 v8, 0x2

    invoke-static {v4, v6, v7, v8}, LS/O0;->h(LO0/i;FFI)LO0/i;

    move-result-object v4

    .line 55
    sget-object v6, LO0/c$a;->n:LO0/e$a;

    const/16 v7, 0x30

    .line 56
    invoke-static {v0, v6, v10, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v0

    .line 57
    iget-wide v6, v10, Lz0/q;->T:J

    .line 58
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    .line 59
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    move-result-object v7

    .line 60
    invoke-static {v4, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v4

    .line 61
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 62
    iget-boolean v8, v10, Lz0/q;->S:Z

    if-eqz v8, :cond_9

    .line 63
    invoke-virtual {v10, v3}, Lz0/q;->H(Loi/a;)V

    :goto_8
    move-object/from16 v3, v30

    goto :goto_9

    .line 64
    :cond_9
    invoke-virtual {v10}, Lz0/q;->r()V

    goto :goto_8

    .line 65
    :goto_9
    invoke-static {v0, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v0, v31

    .line 66
    invoke-static {v7, v0, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v0, v32

    move-object/from16 v3, v33

    .line 67
    invoke-static {v6, v10, v0, v10, v3}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 68
    invoke-static {v4, v13, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    and-int/lit8 v0, v29, 0x7e

    .line 69
    invoke-static {v1, v2, v10, v0}, Lcb/p0;->a(Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    const v0, 0x7f140aa4

    .line 70
    invoke-static {v10, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v4

    .line 71
    invoke-static {v10}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v0

    .line 72
    iget-object v0, v0, Lbc/g;->b:Lg8/a;

    .line 73
    invoke-virtual {v0, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v24

    .line 74
    invoke-static {v10}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v0

    .line 75
    iget-wide v6, v0, Lbc/a;->z:J

    .line 76
    invoke-static {v14, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v16

    const v0, 0x7f0700e6

    .line 77
    invoke-static {v10, v0}, LE1/M;->f(Lz0/n;I)F

    move-result v18

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v17, 0x0

    const/16 v21, 0xd

    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v0

    .line 78
    new-instance v3, LK1/h;

    const/4 v8, 0x3

    invoke-direct {v3, v8}, LK1/h;-><init>(I)V

    const/16 v23, 0x0

    const/16 v26, 0x0

    move v11, v8

    const-wide/16 v8, 0x0

    move-object/from16 v25, v10

    const/4 v10, 0x0

    move v12, v11

    const/4 v11, 0x0

    move v13, v12

    const/4 v12, 0x0

    move/from16 v17, v13

    move-object/from16 v16, v14

    const-wide/16 v13, 0x0

    move/from16 v20, v15

    const/4 v15, 0x0

    move/from16 v19, v17

    const-wide/16 v17, 0x0

    move/from16 v21, v19

    const/16 v19, 0x0

    move/from16 v22, v20

    const/16 v20, 0x0

    move/from16 v27, v21

    const/16 v21, 0x0

    move/from16 v28, v22

    const/16 v22, 0x0

    move/from16 v30, v27

    const/16 v27, 0x0

    move/from16 v31, v28

    const v28, 0x1fbf8

    move-object v5, v0

    move-object/from16 v0, v16

    move-object/from16 v16, v3

    move/from16 v3, v31

    .line 79
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v10, v25

    const v4, 0x7f140aa2

    .line 80
    invoke-static {v10, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v4

    .line 81
    invoke-static {v10}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v5

    .line 82
    iget-object v5, v5, Lbc/g;->j:Lg8/a;

    .line 83
    invoke-virtual {v5, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v24

    .line 84
    invoke-static {v10}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v5

    .line 85
    iget-wide v6, v5, Lbc/a;->z:J

    .line 86
    invoke-static {v0, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v11

    .line 87
    sget v13, Lcb/n;->a:F

    sget v15, Lcb/n;->b:F

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x5

    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v5

    move/from16 v31, v15

    const/16 v23, 0x0

    const/16 v26, 0x30

    const-wide/16 v8, 0x0

    move-object/from16 v25, v10

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0x1fff8

    .line 88
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v10, v25

    const v4, 0x7f140aa1

    .line 89
    invoke-static {v10, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v4

    .line 90
    invoke-static {v10}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v5

    .line 91
    iget-object v5, v5, Lbc/g;->t:Lg8/a;

    .line 92
    invoke-virtual {v5, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v24

    .line 93
    invoke-static {v10}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v5

    .line 94
    iget-wide v6, v5, Lbc/a;->A:J

    .line 95
    invoke-static {v0, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v11

    .line 96
    sget v15, Lcb/n;->c:F

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x7

    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v5

    const/16 v23, 0x0

    const/16 v26, 0x30

    const-wide/16 v8, 0x0

    move-object/from16 v25, v10

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0x1fff8

    .line 97
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v10, v25

    const v4, 0x7f140aa3

    .line 98
    invoke-static {v10, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v4

    .line 99
    invoke-static {v10}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v5

    .line 100
    iget-object v5, v5, Lbc/g;->j:Lg8/a;

    .line 101
    invoke-virtual {v5, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v24

    .line 102
    invoke-static {v10}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v5

    .line 103
    iget-wide v6, v5, Lbc/a;->z:J

    .line 104
    invoke-static {v0, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v14

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/4 v15, 0x0

    const/16 v19, 0x7

    move/from16 v18, v31

    .line 105
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v5

    const/16 v23, 0x0

    const/16 v26, 0x30

    const-wide/16 v8, 0x0

    move-object/from16 v25, v10

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0x1fff8

    .line 106
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v10, v25

    const v4, 0x7f1401a6

    .line 107
    invoke-static {v10, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v4

    .line 108
    invoke-static {v10}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v5

    .line 109
    iget-object v5, v5, Lbc/g;->t:Lg8/a;

    .line 110
    invoke-virtual {v5, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v24

    .line 111
    invoke-static {v10}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v5

    .line 112
    iget-wide v6, v5, Lbc/a;->A:J

    .line 113
    invoke-static {v0, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v5

    const/16 v23, 0x0

    const/16 v26, 0x30

    const-wide/16 v8, 0x0

    move-object/from16 v25, v10

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0x1fff8

    .line 114
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v10, v25

    const v4, 0x7f140aa0

    .line 115
    invoke-static {v10, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v4

    .line 116
    invoke-static {v10}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v5

    .line 117
    iget-object v5, v5, Lbc/g;->y:Lg8/a;

    .line 118
    invoke-virtual {v5, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v24

    const v5, 0x7f06042c

    .line 119
    invoke-static {v10, v5}, Lu1/a;->a(Lz0/n;I)J

    move-result-wide v6

    .line 120
    invoke-static {v0, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v11

    const v5, 0x7f0701cf

    .line 121
    invoke-static {v10, v5}, LE1/M;->f(Lz0/n;I)F

    move-result v13

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/4 v12, 0x0

    const/16 v16, 0xd

    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v5

    const/16 v23, 0x0

    const/16 v26, 0x0

    const-wide/16 v8, 0x0

    move-object/from16 v25, v10

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0x1fff8

    .line 122
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v10, v25

    const v4, 0x7f0700e6

    .line 123
    invoke-static {v10, v4}, LE1/M;->f(Lz0/n;I)F

    move-result v5

    invoke-static {v0, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v4

    invoke-static {v4, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    const/4 v4, 0x1

    .line 124
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    const v5, 0x7f140524

    .line 125
    invoke-static {v10, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v5

    .line 126
    invoke-static {v10}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v6

    .line 127
    iget-wide v6, v6, Lbc/a;->J:J

    .line 128
    invoke-static {v10}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v8

    .line 129
    iget-object v11, v8, Lbc/g;->l:Lg8/a;

    .line 130
    invoke-static {v10}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v8

    .line 131
    iget-wide v8, v8, Lbc/a;->l:J

    const v12, 0x7f0700e6

    .line 132
    invoke-static {v10, v12}, LE1/M;->f(Lz0/n;I)F

    move-result v12

    invoke-static {v0, v12}, LS/O0;->f(LO0/i;F)LO0/i;

    move-result-object v0

    .line 133
    invoke-static {v0, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v0

    shr-int/lit8 v3, v29, 0x3

    and-int/lit8 v14, v3, 0x70

    move-object/from16 v25, v10

    move-wide/from16 v34, v8

    move-wide v9, v6

    move-wide/from16 v7, v34

    const/4 v6, 0x0

    const/4 v12, 0x0

    const/16 v15, 0x88

    move-object v3, v5

    move-object/from16 v13, v25

    move-object v5, v0

    move v0, v4

    move-object/from16 v4, p2

    .line 134
    invoke-static/range {v3 .. v15}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    move-object v10, v13

    .line 135
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 136
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 137
    :goto_a
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    move-result-object v6

    if-eqz v6, :cond_a

    new-instance v0, Lcb/o0;

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v5}, Lcb/o0;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;I)V

    .line 138
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    :cond_a
    return-void
.end method
