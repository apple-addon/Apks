.class public final LVa/B;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;Loi/a;FLoi/a;Lz0/n;I)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;F",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "mainSheetContainerWidth"

    .line 2
    .line 3
    move-object/from16 v2, p0

    .line 4
    .line 5
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "mainSheetContainerHeight"

    .line 9
    .line 10
    move-object/from16 v3, p1

    .line 11
    .line 12
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "lazyColumnTopY"

    .line 16
    .line 17
    move-object/from16 v5, p3

    .line 18
    .line 19
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const v0, -0x47c0163

    .line 23
    .line 24
    .line 25
    move-object/from16 v1, p4

    .line 26
    .line 27
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    move/from16 v4, p2

    .line 32
    .line 33
    invoke-virtual {v10, v4}, Lz0/q;->d(F)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const/16 v0, 0x100

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/16 v0, 0x80

    .line 43
    .line 44
    :goto_0
    or-int v0, p5, v0

    .line 45
    .line 46
    and-int/lit16 v1, v0, 0x493

    .line 47
    .line 48
    const/16 v6, 0x492

    .line 49
    .line 50
    if-ne v1, v6, :cond_2

    .line 51
    .line 52
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-nez v1, :cond_1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_6

    .line 63
    .line 64
    :cond_2
    :goto_1
    sget v1, LTa/l0;->c:F

    .line 65
    .line 66
    new-instance v6, LO1/f;

    .line 67
    .line 68
    invoke-direct {v6, v1}, LO1/f;-><init>(F)V

    .line 69
    .line 70
    .line 71
    sget v1, LTa/l0;->d:F

    .line 72
    .line 73
    new-instance v7, LO1/f;

    .line 74
    .line 75
    invoke-direct {v7, v1}, LO1/f;-><init>(F)V

    .line 76
    .line 77
    .line 78
    filled-new-array {v6, v7}, [LO1/f;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    const v6, -0x411383ef

    .line 87
    .line 88
    .line 89
    invoke-virtual {v10, v6}, Lz0/q;->P(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 97
    .line 98
    if-ne v6, v7, :cond_3

    .line 99
    .line 100
    new-instance v6, LI/c;

    .line 101
    .line 102
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    sget-object v9, LI/i1;->c:LI/T0;

    .line 107
    .line 108
    const/16 v11, 0xc

    .line 109
    .line 110
    const/4 v12, 0x0

    .line 111
    invoke-direct {v6, v8, v9, v12, v11}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v10, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    move-object v15, v6

    .line 118
    check-cast v15, LI/c;

    .line 119
    .line 120
    const/4 v6, 0x0

    .line 121
    const v8, -0x411378c0

    .line 122
    .line 123
    .line 124
    invoke-static {v8, v10, v6}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    if-ne v8, v7, :cond_4

    .line 129
    .line 130
    sget-object v8, LTa/l0;->a:Ljava/util/List;

    .line 131
    .line 132
    invoke-static {v8}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    check-cast v8, Ljava/lang/Number;

    .line 137
    .line 138
    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    invoke-static {v8}, LI/e;->a(F)LI/c;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    invoke-virtual {v10, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_4
    move-object v14, v8

    .line 150
    check-cast v14, LI/c;

    .line 151
    .line 152
    const v8, -0x41136fca

    .line 153
    .line 154
    .line 155
    invoke-static {v8, v10, v6}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    if-ne v8, v7, :cond_5

    .line 160
    .line 161
    const/4 v8, 0x0

    .line 162
    invoke-static {v8}, LI/e;->a(F)LI/c;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    invoke-virtual {v10, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    :cond_5
    move-object v13, v8

    .line 170
    check-cast v13, LI/c;

    .line 171
    .line 172
    invoke-virtual {v10, v6}, Lz0/q;->Y(Z)V

    .line 173
    .line 174
    .line 175
    sget-object v8, LTa/s;->a:LTa/s;

    .line 176
    .line 177
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    sget-object v8, LTa/s;->d:LQj/l0;

    .line 181
    .line 182
    invoke-static {v8, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 183
    .line 184
    .line 185
    move-result-object v8

    .line 186
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v9

    .line 190
    check-cast v9, LTa/a;

    .line 191
    .line 192
    iget-object v9, v9, LTa/a;->a:Ljava/lang/Enum;

    .line 193
    .line 194
    sget-object v11, LTa/g;->REFINEMENT:LTa/g;

    .line 195
    .line 196
    const/4 v12, 0x1

    .line 197
    if-ne v9, v11, :cond_6

    .line 198
    .line 199
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v8

    .line 203
    check-cast v8, LTa/a;

    .line 204
    .line 205
    iget-object v8, v8, LTa/a;->b:LTa/c;

    .line 206
    .line 207
    sget-object v9, LTa/c;->RUNNING:LTa/c;

    .line 208
    .line 209
    if-ne v8, v9, :cond_6

    .line 210
    .line 211
    move v8, v12

    .line 212
    goto :goto_2

    .line 213
    :cond_6
    move v8, v12

    .line 214
    move v12, v6

    .line 215
    :goto_2
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 216
    .line 217
    .line 218
    move-result-object v9

    .line 219
    const v11, -0x41133e36

    .line 220
    .line 221
    .line 222
    invoke-virtual {v10, v11}, Lz0/q;->P(I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v10, v12}, Lz0/q;->c(Z)Z

    .line 226
    .line 227
    .line 228
    move-result v11

    .line 229
    invoke-virtual {v10, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v16

    .line 233
    or-int v11, v11, v16

    .line 234
    .line 235
    invoke-virtual {v10, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v16

    .line 239
    or-int v11, v11, v16

    .line 240
    .line 241
    invoke-virtual {v10, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v16

    .line 245
    or-int v11, v11, v16

    .line 246
    .line 247
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v16

    .line 251
    or-int v11, v11, v16

    .line 252
    .line 253
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v8

    .line 257
    if-nez v11, :cond_8

    .line 258
    .line 259
    if-ne v8, v7, :cond_7

    .line 260
    .line 261
    goto :goto_3

    .line 262
    :cond_7
    move-object v11, v8

    .line 263
    const/4 v8, 0x1

    .line 264
    goto :goto_4

    .line 265
    :cond_8
    :goto_3
    new-instance v11, LVa/B$a;

    .line 266
    .line 267
    const/16 v17, 0x0

    .line 268
    .line 269
    move-object/from16 v16, v1

    .line 270
    .line 271
    const/4 v8, 0x1

    .line 272
    invoke-direct/range {v11 .. v17}, LVa/B$a;-><init>(ZLI/c;LI/c;LI/c;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v10, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    :goto_4
    check-cast v11, Loi/p;

    .line 279
    .line 280
    invoke-virtual {v10, v6}, Lz0/q;->Y(Z)V

    .line 281
    .line 282
    .line 283
    invoke-static {v9, v11, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 284
    .line 285
    .line 286
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 287
    .line 288
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v7

    .line 292
    check-cast v7, Ljava/lang/Number;

    .line 293
    .line 294
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 295
    .line 296
    .line 297
    move-result v7

    .line 298
    invoke-static {v1, v7}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    const/high16 v7, 0x3f800000    # 1.0f

    .line 303
    .line 304
    invoke-static {v1, v7}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    invoke-static {v1}, LKf/f;->g(LO0/i;)LO0/i;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    sget-object v7, LO0/c$a;->b:LO0/e;

    .line 313
    .line 314
    invoke-static {v7, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 315
    .line 316
    .line 317
    move-result-object v6

    .line 318
    iget-wide v11, v10, Lz0/q;->T:J

    .line 319
    .line 320
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 321
    .line 322
    .line 323
    move-result v7

    .line 324
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 325
    .line 326
    .line 327
    move-result-object v9

    .line 328
    invoke-static {v1, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 333
    .line 334
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 335
    .line 336
    .line 337
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 338
    .line 339
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 340
    .line 341
    .line 342
    iget-boolean v12, v10, Lz0/q;->S:Z

    .line 343
    .line 344
    if-eqz v12, :cond_9

    .line 345
    .line 346
    invoke-virtual {v10, v11}, Lz0/q;->H(Loi/a;)V

    .line 347
    .line 348
    .line 349
    goto :goto_5

    .line 350
    :cond_9
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 351
    .line 352
    .line 353
    :goto_5
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 354
    .line 355
    invoke-static {v6, v11, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 356
    .line 357
    .line 358
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 359
    .line 360
    invoke-static {v9, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 361
    .line 362
    .line 363
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 364
    .line 365
    .line 366
    move-result-object v6

    .line 367
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 368
    .line 369
    invoke-static {v10, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 370
    .line 371
    .line 372
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 373
    .line 374
    invoke-static {v10, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 375
    .line 376
    .line 377
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 378
    .line 379
    invoke-static {v1, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 380
    .line 381
    .line 382
    sget-object v4, LTa/l0;->b:Ljava/util/List;

    .line 383
    .line 384
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    check-cast v1, Ljava/lang/Number;

    .line 389
    .line 390
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 391
    .line 392
    .line 393
    move-result v7

    .line 394
    shl-int/lit8 v0, v0, 0xf

    .line 395
    .line 396
    const/high16 v1, 0x1c00000

    .line 397
    .line 398
    and-int/2addr v0, v1

    .line 399
    const v1, 0x6036248

    .line 400
    .line 401
    .line 402
    or-int v11, v0, v1

    .line 403
    .line 404
    move-object v6, v3

    .line 405
    move-object v9, v5

    .line 406
    move v0, v8

    .line 407
    move-object v3, v14

    .line 408
    move-object v1, v15

    .line 409
    move/from16 v8, p2

    .line 410
    .line 411
    move-object v5, v2

    .line 412
    move-object v2, v13

    .line 413
    invoke-static/range {v1 .. v11}, LVa/B;->b(LI/c;LI/c;LI/c;Ljava/util/List;Loi/a;Loi/a;FFLoi/a;Lz0/n;I)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 417
    .line 418
    .line 419
    :goto_6
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    if-eqz v0, :cond_a

    .line 424
    .line 425
    new-instance v1, LVa/w;

    .line 426
    .line 427
    move-object/from16 v2, p0

    .line 428
    .line 429
    move-object/from16 v3, p1

    .line 430
    .line 431
    move/from16 v4, p2

    .line 432
    .line 433
    move-object/from16 v5, p3

    .line 434
    .line 435
    move/from16 v6, p5

    .line 436
    .line 437
    invoke-direct/range {v1 .. v6}, LVa/w;-><init>(Loi/a;Loi/a;FLoi/a;I)V

    .line 438
    .line 439
    .line 440
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 441
    .line 442
    :cond_a
    return-void
.end method

.method public static final b(LI/c;LI/c;LI/c;Ljava/util/List;Loi/a;Loi/a;FFLoi/a;Lz0/n;I)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/c<",
            "LO1/f;",
            "LI/o;",
            ">;",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;FF",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move-object/from16 v5, p2

    .line 6
    .line 7
    move-object/from16 v7, p3

    .line 8
    .line 9
    move/from16 v0, p7

    .line 10
    .line 11
    move-object/from16 v9, p8

    .line 12
    .line 13
    move/from16 v10, p10

    .line 14
    .line 15
    const v2, -0x50ab047d

    .line 16
    .line 17
    .line 18
    move-object/from16 v3, p9

    .line 19
    .line 20
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v11

    .line 24
    and-int/lit8 v2, v10, 0x6

    .line 25
    .line 26
    if-nez v2, :cond_2

    .line 27
    .line 28
    and-int/lit8 v2, v10, 0x8

    .line 29
    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    :goto_0
    if-eqz v2, :cond_1

    .line 42
    .line 43
    const/4 v2, 0x4

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/4 v2, 0x2

    .line 46
    :goto_1
    or-int/2addr v2, v10

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move v2, v10

    .line 49
    :goto_2
    and-int/lit8 v4, v10, 0x30

    .line 50
    .line 51
    if-nez v4, :cond_5

    .line 52
    .line 53
    and-int/lit8 v4, v10, 0x40

    .line 54
    .line 55
    if-nez v4, :cond_3

    .line 56
    .line 57
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    :goto_3
    if-eqz v4, :cond_4

    .line 67
    .line 68
    const/16 v4, 0x20

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_4
    const/16 v4, 0x10

    .line 72
    .line 73
    :goto_4
    or-int/2addr v2, v4

    .line 74
    :cond_5
    and-int/lit16 v4, v10, 0x180

    .line 75
    .line 76
    if-nez v4, :cond_8

    .line 77
    .line 78
    and-int/lit16 v4, v10, 0x200

    .line 79
    .line 80
    if-nez v4, :cond_6

    .line 81
    .line 82
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    goto :goto_5

    .line 87
    :cond_6
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    :goto_5
    if-eqz v4, :cond_7

    .line 92
    .line 93
    const/16 v4, 0x100

    .line 94
    .line 95
    goto :goto_6

    .line 96
    :cond_7
    const/16 v4, 0x80

    .line 97
    .line 98
    :goto_6
    or-int/2addr v2, v4

    .line 99
    :cond_8
    and-int/lit16 v4, v10, 0xc00

    .line 100
    .line 101
    if-nez v4, :cond_a

    .line 102
    .line 103
    invoke-virtual {v11, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_9

    .line 108
    .line 109
    const/16 v4, 0x800

    .line 110
    .line 111
    goto :goto_7

    .line 112
    :cond_9
    const/16 v4, 0x400

    .line 113
    .line 114
    :goto_7
    or-int/2addr v2, v4

    .line 115
    :cond_a
    and-int/lit16 v4, v10, 0x6000

    .line 116
    .line 117
    move-object/from16 v13, p4

    .line 118
    .line 119
    if-nez v4, :cond_c

    .line 120
    .line 121
    invoke-virtual {v11, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-eqz v4, :cond_b

    .line 126
    .line 127
    const/16 v4, 0x4000

    .line 128
    .line 129
    goto :goto_8

    .line 130
    :cond_b
    const/16 v4, 0x2000

    .line 131
    .line 132
    :goto_8
    or-int/2addr v2, v4

    .line 133
    :cond_c
    const/high16 v4, 0xc00000

    .line 134
    .line 135
    and-int/2addr v4, v10

    .line 136
    if-nez v4, :cond_e

    .line 137
    .line 138
    invoke-virtual {v11, v0}, Lz0/q;->d(F)Z

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    if-eqz v4, :cond_d

    .line 143
    .line 144
    const/high16 v4, 0x800000

    .line 145
    .line 146
    goto :goto_9

    .line 147
    :cond_d
    const/high16 v4, 0x400000

    .line 148
    .line 149
    :goto_9
    or-int/2addr v2, v4

    .line 150
    :cond_e
    const/high16 v4, 0x6000000

    .line 151
    .line 152
    and-int/2addr v4, v10

    .line 153
    if-nez v4, :cond_10

    .line 154
    .line 155
    invoke-virtual {v11, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    if-eqz v4, :cond_f

    .line 160
    .line 161
    const/high16 v4, 0x4000000

    .line 162
    .line 163
    goto :goto_a

    .line 164
    :cond_f
    const/high16 v4, 0x2000000

    .line 165
    .line 166
    :goto_a
    or-int/2addr v2, v4

    .line 167
    :cond_10
    const v4, 0x2402493

    .line 168
    .line 169
    .line 170
    and-int/2addr v4, v2

    .line 171
    const v15, 0x2402492

    .line 172
    .line 173
    .line 174
    if-ne v4, v15, :cond_12

    .line 175
    .line 176
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    if-nez v4, :cond_11

    .line 181
    .line 182
    goto :goto_b

    .line 183
    :cond_11
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 184
    .line 185
    .line 186
    goto/16 :goto_15

    .line 187
    .line 188
    :cond_12
    :goto_b
    sget-object v4, Lp1/o0;->h:Lz0/E1;

    .line 189
    .line 190
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    check-cast v4, LO1/c;

    .line 195
    .line 196
    invoke-interface {v13}, Loi/a;->invoke()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v15

    .line 200
    check-cast v15, Ljava/lang/Number;

    .line 201
    .line 202
    invoke-virtual {v15}, Ljava/lang/Number;->floatValue()F

    .line 203
    .line 204
    .line 205
    move-result v15

    .line 206
    const/high16 v16, 0x3fc00000    # 1.5f

    .line 207
    .line 208
    mul-float v15, v15, v16

    .line 209
    .line 210
    invoke-interface {v13}, Loi/a;->invoke()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v17

    .line 214
    check-cast v17, Ljava/lang/Number;

    .line 215
    .line 216
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Number;->floatValue()F

    .line 217
    .line 218
    .line 219
    move-result v17

    .line 220
    mul-float v12, v17, v16

    .line 221
    .line 222
    new-instance v8, Lkotlin/Pair;

    .line 223
    .line 224
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 225
    .line 226
    .line 227
    move-result-object v14

    .line 228
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    invoke-direct {v8, v14, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    add-float v3, v15, v0

    .line 236
    .line 237
    div-float/2addr v3, v15

    .line 238
    const/high16 v14, 0x3f800000    # 1.0f

    .line 239
    .line 240
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 241
    .line 242
    .line 243
    move-result-object v14

    .line 244
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    filled-new-array {v14, v3}, [Ljava/lang/Float;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    const v14, 0x7da2587c

    .line 257
    .line 258
    .line 259
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 260
    .line 261
    .line 262
    and-int/lit8 v14, v2, 0xe

    .line 263
    .line 264
    const/4 v0, 0x4

    .line 265
    if-eq v14, v0, :cond_14

    .line 266
    .line 267
    and-int/lit8 v0, v2, 0x8

    .line 268
    .line 269
    if-eqz v0, :cond_13

    .line 270
    .line 271
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_13

    .line 276
    .line 277
    goto :goto_c

    .line 278
    :cond_13
    const/4 v0, 0x0

    .line 279
    goto :goto_d

    .line 280
    :cond_14
    :goto_c
    const/4 v0, 0x1

    .line 281
    :goto_d
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v14

    .line 285
    move/from16 v18, v0

    .line 286
    .line 287
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 288
    .line 289
    if-nez v18, :cond_15

    .line 290
    .line 291
    if-ne v14, v0, :cond_16

    .line 292
    .line 293
    :cond_15
    new-instance v14, LSa/o;

    .line 294
    .line 295
    const/4 v10, 0x1

    .line 296
    invoke-direct {v14, v1, v10}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v11, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    :cond_16
    check-cast v14, Loi/a;

    .line 303
    .line 304
    const/4 v10, 0x0

    .line 305
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 306
    .line 307
    .line 308
    sget-object v10, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 309
    .line 310
    invoke-static {v14, v4, v11}, LTa/a0;->f(Loi/a;LO1/c;Lz0/n;)LV0/b0;

    .line 311
    .line 312
    .line 313
    move-result-object v10

    .line 314
    const v14, 0x7da2712c

    .line 315
    .line 316
    .line 317
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v14

    .line 324
    if-ne v14, v0, :cond_17

    .line 325
    .line 326
    new-instance v14, Lz0/z0;

    .line 327
    .line 328
    const/4 v1, 0x0

    .line 329
    invoke-direct {v14, v1}, Lz0/z0;-><init>(F)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v11, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    :cond_17
    check-cast v14, Lz0/q0;

    .line 336
    .line 337
    const/4 v1, 0x0

    .line 338
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 339
    .line 340
    .line 341
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 342
    .line 343
    const/4 v13, 0x0

    .line 344
    move-object/from16 v18, v8

    .line 345
    .line 346
    const/4 v8, 0x1

    .line 347
    invoke-static {v1, v13, v8}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    invoke-static {v1, v15, v12}, LS/f1;->p(LO0/i;FF)LO0/i;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    const v13, 0x7da28b9e

    .line 356
    .line 357
    .line 358
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v13

    .line 365
    if-ne v13, v0, :cond_18

    .line 366
    .line 367
    new-instance v13, LVa/x;

    .line 368
    .line 369
    const/4 v8, 0x0

    .line 370
    invoke-direct {v13, v14, v8}, LVa/x;-><init>(Lz0/q0;I)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    :cond_18
    check-cast v13, Loi/l;

    .line 377
    .line 378
    const/4 v8, 0x0

    .line 379
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 380
    .line 381
    .line 382
    invoke-static {v1, v13}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    const v8, 0x7da2a5a3

    .line 387
    .line 388
    .line 389
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v8

    .line 396
    const/high16 v13, 0xe000000

    .line 397
    .line 398
    and-int/2addr v13, v2

    .line 399
    move/from16 v20, v8

    .line 400
    .line 401
    const/high16 v8, 0x4000000

    .line 402
    .line 403
    if-ne v13, v8, :cond_19

    .line 404
    .line 405
    const/4 v8, 0x1

    .line 406
    goto :goto_e

    .line 407
    :cond_19
    const/4 v8, 0x0

    .line 408
    :goto_e
    or-int v8, v20, v8

    .line 409
    .line 410
    invoke-virtual {v11, v12}, Lz0/q;->d(F)Z

    .line 411
    .line 412
    .line 413
    move-result v13

    .line 414
    or-int/2addr v8, v13

    .line 415
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v13

    .line 419
    if-nez v8, :cond_1a

    .line 420
    .line 421
    if-ne v13, v0, :cond_1b

    .line 422
    .line 423
    :cond_1a
    new-instance v13, LVa/y;

    .line 424
    .line 425
    invoke-direct {v13, v4, v9, v12, v14}, LVa/y;-><init>(LO1/c;Loi/a;FLz0/q0;)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    :cond_1b
    check-cast v13, Loi/l;

    .line 432
    .line 433
    const/4 v8, 0x0

    .line 434
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 435
    .line 436
    .line 437
    invoke-static {v1, v13}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    const v4, 0x7da2d592

    .line 442
    .line 443
    .line 444
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v11, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 448
    .line 449
    .line 450
    move-result v4

    .line 451
    and-int/lit8 v8, v2, 0x70

    .line 452
    .line 453
    const/16 v13, 0x20

    .line 454
    .line 455
    if-eq v8, v13, :cond_1d

    .line 456
    .line 457
    and-int/lit8 v13, v2, 0x40

    .line 458
    .line 459
    if-eqz v13, :cond_1c

    .line 460
    .line 461
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    move-result v13

    .line 465
    if-eqz v13, :cond_1c

    .line 466
    .line 467
    goto :goto_f

    .line 468
    :cond_1c
    const/4 v13, 0x0

    .line 469
    goto :goto_10

    .line 470
    :cond_1d
    :goto_f
    const/4 v13, 0x1

    .line 471
    :goto_10
    or-int/2addr v4, v13

    .line 472
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v13

    .line 476
    or-int/2addr v4, v13

    .line 477
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v13

    .line 481
    if-nez v4, :cond_1e

    .line 482
    .line 483
    if-ne v13, v0, :cond_1f

    .line 484
    .line 485
    :cond_1e
    new-instance v13, LI0/a;

    .line 486
    .line 487
    const/4 v4, 0x1

    .line 488
    invoke-direct {v13, v10, v6, v3, v4}, LI0/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    :cond_1f
    check-cast v13, Loi/l;

    .line 495
    .line 496
    const/4 v10, 0x0

    .line 497
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 498
    .line 499
    .line 500
    invoke-static {v1, v13}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 501
    .line 502
    .line 503
    move-result-object v1

    .line 504
    const v3, 0x7da32818

    .line 505
    .line 506
    .line 507
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v11, v15}, Lz0/q;->d(F)Z

    .line 511
    .line 512
    .line 513
    move-result v3

    .line 514
    invoke-virtual {v11, v12}, Lz0/q;->d(F)Z

    .line 515
    .line 516
    .line 517
    move-result v4

    .line 518
    or-int/2addr v3, v4

    .line 519
    and-int/lit16 v4, v2, 0x380

    .line 520
    .line 521
    const/16 v10, 0x100

    .line 522
    .line 523
    if-eq v4, v10, :cond_21

    .line 524
    .line 525
    and-int/lit16 v4, v2, 0x200

    .line 526
    .line 527
    if-eqz v4, :cond_20

    .line 528
    .line 529
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v4

    .line 533
    if-eqz v4, :cond_20

    .line 534
    .line 535
    goto :goto_11

    .line 536
    :cond_20
    const/4 v10, 0x0

    .line 537
    goto :goto_12

    .line 538
    :cond_21
    :goto_11
    const/4 v10, 0x1

    .line 539
    :goto_12
    or-int/2addr v3, v10

    .line 540
    const/16 v13, 0x20

    .line 541
    .line 542
    if-eq v8, v13, :cond_23

    .line 543
    .line 544
    and-int/lit8 v2, v2, 0x40

    .line 545
    .line 546
    if-eqz v2, :cond_22

    .line 547
    .line 548
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 549
    .line 550
    .line 551
    move-result v2

    .line 552
    if-eqz v2, :cond_22

    .line 553
    .line 554
    goto :goto_13

    .line 555
    :cond_22
    const/16 v19, 0x0

    .line 556
    .line 557
    goto :goto_14

    .line 558
    :cond_23
    :goto_13
    const/16 v19, 0x1

    .line 559
    .line 560
    :goto_14
    or-int v2, v3, v19

    .line 561
    .line 562
    invoke-virtual {v11, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    move-result v3

    .line 566
    or-int/2addr v2, v3

    .line 567
    move-object/from16 v8, v18

    .line 568
    .line 569
    invoke-virtual {v11, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 570
    .line 571
    .line 572
    move-result v3

    .line 573
    or-int/2addr v2, v3

    .line 574
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v3

    .line 578
    if-nez v2, :cond_24

    .line 579
    .line 580
    if-ne v3, v0, :cond_25

    .line 581
    .line 582
    :cond_24
    new-instance v2, LVa/z;

    .line 583
    .line 584
    move v4, v12

    .line 585
    move v3, v15

    .line 586
    invoke-direct/range {v2 .. v8}, LVa/z;-><init>(FFLI/c;LI/c;Ljava/util/List;Lkotlin/Pair;)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v11, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 590
    .line 591
    .line 592
    move-object v3, v2

    .line 593
    :cond_25
    check-cast v3, Loi/l;

    .line 594
    .line 595
    const/4 v8, 0x0

    .line 596
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 597
    .line 598
    .line 599
    invoke-static {v1, v3}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 600
    .line 601
    .line 602
    move-result-object v0

    .line 603
    invoke-static {v0, v11, v8}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 604
    .line 605
    .line 606
    :goto_15
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 607
    .line 608
    .line 609
    move-result-object v11

    .line 610
    if-eqz v11, :cond_26

    .line 611
    .line 612
    new-instance v0, LVa/A;

    .line 613
    .line 614
    move-object/from16 v1, p0

    .line 615
    .line 616
    move-object/from16 v2, p1

    .line 617
    .line 618
    move-object/from16 v3, p2

    .line 619
    .line 620
    move-object/from16 v4, p3

    .line 621
    .line 622
    move-object/from16 v5, p4

    .line 623
    .line 624
    move-object/from16 v6, p5

    .line 625
    .line 626
    move/from16 v7, p6

    .line 627
    .line 628
    move/from16 v8, p7

    .line 629
    .line 630
    move/from16 v10, p10

    .line 631
    .line 632
    invoke-direct/range {v0 .. v10}, LVa/A;-><init>(LI/c;LI/c;LI/c;Ljava/util/List;Loi/a;Loi/a;FFLoi/a;I)V

    .line 633
    .line 634
    .line 635
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 636
    .line 637
    :cond_26
    return-void
.end method

.method public static final c(LX0/c;JLI/c;Ljava/util/List;Lkotlin/Pair;J)V
    .locals 18

    .line 1
    invoke-virtual/range {p5 .. p5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual/range {p5 .. p5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    int-to-long v2, v0

    .line 26
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    int-to-long v0, v0

    .line 31
    const/16 v4, 0x20

    .line 32
    .line 33
    shl-long/2addr v2, v4

    .line 34
    const-wide v4, 0xffffffffL

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long/2addr v0, v4

    .line 40
    or-long v12, v2, v0

    .line 41
    .line 42
    new-instance v15, LX0/j;

    .line 43
    .line 44
    invoke-virtual/range {p3 .. p3}, LI/c;->d()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Ljava/lang/Number;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const/high16 v1, 0x3f800000    # 1.0f

    .line 55
    .line 56
    move-object/from16 v2, p4

    .line 57
    .line 58
    invoke-static {v0, v2, v1}, LL0/a;->m(FLjava/util/List;F)F

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    const/4 v1, 0x0

    .line 63
    const/4 v2, 0x0

    .line 64
    const/4 v4, 0x0

    .line 65
    const/16 v5, 0x1e

    .line 66
    .line 67
    move-object v0, v15

    .line 68
    invoke-direct/range {v0 .. v5}, LX0/j;-><init>(IIFFI)V

    .line 69
    .line 70
    .line 71
    const/4 v14, 0x0

    .line 72
    const/16 v16, 0xf

    .line 73
    .line 74
    const/4 v7, 0x0

    .line 75
    const/high16 v8, 0x43340000    # 180.0f

    .line 76
    .line 77
    const/4 v9, 0x0

    .line 78
    const/16 v17, 0x140

    .line 79
    .line 80
    move-object/from16 v4, p0

    .line 81
    .line 82
    move-wide/from16 v5, p1

    .line 83
    .line 84
    move-wide/from16 v10, p6

    .line 85
    .line 86
    invoke-static/range {v4 .. v17}, LX0/e;->w1(LX0/e;JFFZJJFLX0/f;II)V

    .line 87
    .line 88
    .line 89
    return-void
.end method
