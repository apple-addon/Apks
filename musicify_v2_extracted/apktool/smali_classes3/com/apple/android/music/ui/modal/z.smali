.class public final Lcom/apple/android/music/ui/modal/z;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLoi/a;Loi/a;Loi/a;Lz0/n;II)V
    .locals 31

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    move-object/from16 v7, p6

    .line 10
    .line 11
    move/from16 v9, p9

    .line 12
    .line 13
    const-string v0, "onDismissRequest"

    .line 14
    .line 15
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "onPositiveClick"

    .line 19
    .line 20
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const v0, -0x2588e956

    .line 24
    .line 25
    .line 26
    move-object/from16 v1, p8

    .line 27
    .line 28
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    and-int/lit8 v1, p10, 0x1

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    or-int/lit8 v5, v9, 0x6

    .line 37
    .line 38
    move v8, v5

    .line 39
    move-object/from16 v5, p0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    and-int/lit8 v5, v9, 0x6

    .line 43
    .line 44
    if-nez v5, :cond_2

    .line 45
    .line 46
    move-object/from16 v5, p0

    .line 47
    .line 48
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    if-eqz v8, :cond_1

    .line 53
    .line 54
    const/4 v8, 0x4

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const/4 v8, 0x2

    .line 57
    :goto_0
    or-int/2addr v8, v9

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move-object/from16 v5, p0

    .line 60
    .line 61
    move v8, v9

    .line 62
    :goto_1
    and-int/lit8 v10, v9, 0x30

    .line 63
    .line 64
    const/16 v11, 0x10

    .line 65
    .line 66
    if-nez v10, :cond_4

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v10

    .line 72
    if-eqz v10, :cond_3

    .line 73
    .line 74
    const/16 v10, 0x20

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    move v10, v11

    .line 78
    :goto_2
    or-int/2addr v8, v10

    .line 79
    :cond_4
    and-int/lit16 v10, v9, 0x180

    .line 80
    .line 81
    if-nez v10, :cond_6

    .line 82
    .line 83
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    if-eqz v10, :cond_5

    .line 88
    .line 89
    const/16 v10, 0x100

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_5
    const/16 v10, 0x80

    .line 93
    .line 94
    :goto_3
    or-int/2addr v8, v10

    .line 95
    :cond_6
    or-int/lit16 v8, v8, 0xc00

    .line 96
    .line 97
    and-int/lit16 v10, v9, 0x6000

    .line 98
    .line 99
    if-nez v10, :cond_8

    .line 100
    .line 101
    invoke-virtual {v0, v4}, Lz0/q;->c(Z)Z

    .line 102
    .line 103
    .line 104
    move-result v10

    .line 105
    if-eqz v10, :cond_7

    .line 106
    .line 107
    const/16 v10, 0x4000

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_7
    const/16 v10, 0x2000

    .line 111
    .line 112
    :goto_4
    or-int/2addr v8, v10

    .line 113
    :cond_8
    and-int/lit8 v10, p10, 0x20

    .line 114
    .line 115
    const/high16 v12, 0x30000

    .line 116
    .line 117
    if-eqz v10, :cond_a

    .line 118
    .line 119
    or-int/2addr v8, v12

    .line 120
    :cond_9
    move/from16 v12, p4

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_a
    and-int/2addr v12, v9

    .line 124
    if-nez v12, :cond_9

    .line 125
    .line 126
    move/from16 v12, p4

    .line 127
    .line 128
    invoke-virtual {v0, v12}, Lz0/q;->c(Z)Z

    .line 129
    .line 130
    .line 131
    move-result v13

    .line 132
    if-eqz v13, :cond_b

    .line 133
    .line 134
    const/high16 v13, 0x20000

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_b
    const/high16 v13, 0x10000

    .line 138
    .line 139
    :goto_5
    or-int/2addr v8, v13

    .line 140
    :goto_6
    const/high16 v13, 0x180000

    .line 141
    .line 142
    and-int/2addr v13, v9

    .line 143
    if-nez v13, :cond_d

    .line 144
    .line 145
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v13

    .line 149
    if-eqz v13, :cond_c

    .line 150
    .line 151
    const/high16 v13, 0x100000

    .line 152
    .line 153
    goto :goto_7

    .line 154
    :cond_c
    const/high16 v13, 0x80000

    .line 155
    .line 156
    :goto_7
    or-int/2addr v8, v13

    .line 157
    :cond_d
    const/high16 v13, 0xc00000

    .line 158
    .line 159
    and-int/2addr v13, v9

    .line 160
    if-nez v13, :cond_f

    .line 161
    .line 162
    invoke-virtual {v0, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v13

    .line 166
    if-eqz v13, :cond_e

    .line 167
    .line 168
    const/high16 v13, 0x800000

    .line 169
    .line 170
    goto :goto_8

    .line 171
    :cond_e
    const/high16 v13, 0x400000

    .line 172
    .line 173
    :goto_8
    or-int/2addr v8, v13

    .line 174
    :cond_f
    const/high16 v13, 0x6000000

    .line 175
    .line 176
    or-int/2addr v8, v13

    .line 177
    const v13, 0x2492493

    .line 178
    .line 179
    .line 180
    and-int/2addr v13, v8

    .line 181
    const v15, 0x2492492

    .line 182
    .line 183
    .line 184
    if-ne v13, v15, :cond_11

    .line 185
    .line 186
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 187
    .line 188
    .line 189
    move-result v13

    .line 190
    if-nez v13, :cond_10

    .line 191
    .line 192
    goto :goto_9

    .line 193
    :cond_10
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 194
    .line 195
    .line 196
    move-object/from16 v8, p7

    .line 197
    .line 198
    move-object/from16 v27, v0

    .line 199
    .line 200
    move-object v1, v5

    .line 201
    move v5, v12

    .line 202
    goto/16 :goto_c

    .line 203
    .line 204
    :cond_11
    :goto_9
    if-eqz v1, :cond_12

    .line 205
    .line 206
    const/4 v1, 0x0

    .line 207
    move-object v5, v1

    .line 208
    :cond_12
    const/4 v1, 0x0

    .line 209
    if-eqz v10, :cond_13

    .line 210
    .line 211
    move v10, v1

    .line 212
    goto :goto_a

    .line 213
    :cond_13
    move v10, v12

    .line 214
    :goto_a
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 215
    .line 216
    const v13, 0x7ce9eca6

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v13

    .line 226
    if-ne v13, v12, :cond_14

    .line 227
    .line 228
    new-instance v13, LY9/e;

    .line 229
    .line 230
    const/4 v15, 0x3

    .line 231
    invoke-direct {v13, v15}, LY9/e;-><init>(I)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    :cond_14
    check-cast v13, Loi/a;

    .line 238
    .line 239
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 240
    .line 241
    .line 242
    sget-object v15, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 243
    .line 244
    invoke-virtual {v0, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v15

    .line 248
    check-cast v15, Landroid/content/Context;

    .line 249
    .line 250
    int-to-float v11, v11

    .line 251
    invoke-static {v11}, La0/h;->a(F)La0/g;

    .line 252
    .line 253
    .line 254
    move-result-object v16

    .line 255
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 256
    .line 257
    const v14, 0x3f4ccccd    # 0.8f

    .line 258
    .line 259
    .line 260
    invoke-static {v1, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-static {v11}, La0/h;->a(F)La0/g;

    .line 265
    .line 266
    .line 267
    move-result-object v14

    .line 268
    invoke-static {v1, v14}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    move v14, v8

    .line 273
    sget-wide v8, LV0/y;->h:J

    .line 274
    .line 275
    invoke-static {v11}, La0/h;->a(F)La0/g;

    .line 276
    .line 277
    .line 278
    move-result-object v11

    .line 279
    invoke-static {v1, v8, v9, v11}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    sget-object v8, LRb/n;->c:Lz0/E1;

    .line 284
    .line 285
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v8

    .line 289
    check-cast v8, Lbc/l;

    .line 290
    .line 291
    iget-boolean v8, v8, Lbc/l;->d:Z

    .line 292
    .line 293
    new-instance v9, LS1/H;

    .line 294
    .line 295
    const/4 v11, 0x1

    .line 296
    invoke-direct {v9, v11, v11, v8}, LS1/H;-><init>(ZZZ)V

    .line 297
    .line 298
    .line 299
    const v8, 0x7cea302e

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0, v8}, Lz0/q;->P(I)V

    .line 303
    .line 304
    .line 305
    const/high16 v8, 0x380000

    .line 306
    .line 307
    and-int/2addr v8, v14

    .line 308
    const/high16 v14, 0x100000

    .line 309
    .line 310
    if-ne v8, v14, :cond_15

    .line 311
    .line 312
    move v8, v11

    .line 313
    goto :goto_b

    .line 314
    :cond_15
    const/4 v8, 0x0

    .line 315
    :goto_b
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v14

    .line 319
    if-nez v8, :cond_16

    .line 320
    .line 321
    if-ne v14, v12, :cond_17

    .line 322
    .line 323
    :cond_16
    new-instance v14, Lcb/v0;

    .line 324
    .line 325
    const/4 v8, 0x1

    .line 326
    invoke-direct {v14, v8, v6}, Lcb/v0;-><init>(ILoi/a;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    :cond_17
    check-cast v14, Loi/a;

    .line 333
    .line 334
    const/4 v8, 0x0

    .line 335
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 336
    .line 337
    .line 338
    new-instance v8, Lcom/apple/android/music/ui/modal/t;

    .line 339
    .line 340
    invoke-direct {v8, v7, v3, v15, v10}, Lcom/apple/android/music/ui/modal/t;-><init>(Loi/a;Ljava/lang/String;Landroid/content/Context;Z)V

    .line 341
    .line 342
    .line 343
    const v12, -0x21d6e69e

    .line 344
    .line 345
    .line 346
    invoke-static {v12, v11, v8, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 347
    .line 348
    .line 349
    move-result-object v8

    .line 350
    new-instance v12, Lcom/apple/android/music/ui/modal/w;

    .line 351
    .line 352
    invoke-direct {v12, v4, v13, v6, v15}, Lcom/apple/android/music/ui/modal/w;-><init>(ZLoi/a;Loi/a;Landroid/content/Context;)V

    .line 353
    .line 354
    .line 355
    const v15, -0x7b6e5c60

    .line 356
    .line 357
    .line 358
    invoke-static {v15, v11, v12, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 359
    .line 360
    .line 361
    move-result-object v12

    .line 362
    new-instance v15, Lcom/apple/android/music/ui/modal/x;

    .line 363
    .line 364
    const/4 v11, 0x0

    .line 365
    invoke-direct {v15, v5, v11}, Lcom/apple/android/music/ui/modal/x;-><init>(Ljava/lang/String;I)V

    .line 366
    .line 367
    .line 368
    const v11, 0x2afa2dde

    .line 369
    .line 370
    .line 371
    move-object/from16 p4, v1

    .line 372
    .line 373
    const/4 v1, 0x1

    .line 374
    invoke-static {v11, v1, v15, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 375
    .line 376
    .line 377
    move-result-object v11

    .line 378
    new-instance v15, Lcom/apple/android/music/ui/modal/y;

    .line 379
    .line 380
    invoke-direct {v15, v2}, Lcom/apple/android/music/ui/modal/y;-><init>(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    const v2, -0x1d18d03

    .line 384
    .line 385
    .line 386
    invoke-static {v2, v1, v15, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 387
    .line 388
    .line 389
    move-result-object v15

    .line 390
    const/16 v25, 0x0

    .line 391
    .line 392
    const v28, 0x1b0c30

    .line 393
    .line 394
    .line 395
    const-wide/16 v17, 0x0

    .line 396
    .line 397
    const-wide/16 v19, 0x0

    .line 398
    .line 399
    const-wide/16 v21, 0x0

    .line 400
    .line 401
    const-wide/16 v23, 0x0

    .line 402
    .line 403
    const/16 v29, 0x0

    .line 404
    .line 405
    const/16 v30, 0x1f10

    .line 406
    .line 407
    move-object/from16 v27, v0

    .line 408
    .line 409
    move-object/from16 v26, v9

    .line 410
    .line 411
    move v1, v10

    .line 412
    move-object v0, v13

    .line 413
    move-object v10, v14

    .line 414
    move-object v14, v11

    .line 415
    move-object v13, v12

    .line 416
    move-object/from16 v12, p4

    .line 417
    .line 418
    move-object v11, v8

    .line 419
    invoke-static/range {v10 .. v30}, Lw0/n;->a(Loi/a;LH0/h;LO0/i;Loi/p;Loi/p;LH0/h;LV0/f0;JJJJFLS1/H;Lz0/n;III)V

    .line 420
    .line 421
    .line 422
    move-object v8, v5

    .line 423
    move v5, v1

    .line 424
    move-object v1, v8

    .line 425
    move-object v8, v0

    .line 426
    :goto_c
    invoke-virtual/range {v27 .. v27}, Lz0/q;->a0()Lz0/S0;

    .line 427
    .line 428
    .line 429
    move-result-object v11

    .line 430
    if-eqz v11, :cond_18

    .line 431
    .line 432
    new-instance v0, Lcom/apple/android/music/ui/modal/q;

    .line 433
    .line 434
    move-object/from16 v2, p1

    .line 435
    .line 436
    move/from16 v9, p9

    .line 437
    .line 438
    move/from16 v10, p10

    .line 439
    .line 440
    invoke-direct/range {v0 .. v10}, Lcom/apple/android/music/ui/modal/q;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLoi/a;Loi/a;Loi/a;II)V

    .line 441
    .line 442
    .line 443
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 444
    .line 445
    :cond_18
    return-void
.end method
