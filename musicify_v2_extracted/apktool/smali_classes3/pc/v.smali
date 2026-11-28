.class public final Lpc/v;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lmc/a;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    sget v2, Loc/b;->z:F

    .line 6
    .line 7
    const-string v3, "entity"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v3, -0x353895d5    # -6534421.5f

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p1

    .line 16
    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    and-int/lit8 v3, v1, 0x6

    .line 22
    .line 23
    const/4 v4, 0x4

    .line 24
    const/4 v5, 0x2

    .line 25
    if-nez v3, :cond_2

    .line 26
    .line 27
    and-int/lit8 v3, v1, 0x8

    .line 28
    .line 29
    if-nez v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v8, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    :goto_0
    if-eqz v3, :cond_1

    .line 41
    .line 42
    move v3, v4

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move v3, v5

    .line 45
    :goto_1
    or-int/2addr v3, v1

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move v3, v1

    .line 48
    :goto_2
    and-int/lit8 v6, v1, 0x30

    .line 49
    .line 50
    if-nez v6, :cond_4

    .line 51
    .line 52
    invoke-virtual {v8, v2}, Lz0/q;->d(F)Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_3

    .line 57
    .line 58
    const/16 v6, 0x20

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    const/16 v6, 0x10

    .line 62
    .line 63
    :goto_3
    or-int/2addr v3, v6

    .line 64
    :cond_4
    and-int/lit8 v6, v3, 0x13

    .line 65
    .line 66
    const/16 v7, 0x12

    .line 67
    .line 68
    if-ne v6, v7, :cond_6

    .line 69
    .line 70
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-nez v6, :cond_5

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_5
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_11

    .line 81
    .line 82
    :cond_6
    :goto_4
    sget-object v6, LX2/j;->b:Lz0/E1;

    .line 83
    .line 84
    invoke-virtual {v8, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    check-cast v6, Landroid/content/Context;

    .line 89
    .line 90
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {v6}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    iget v6, v6, Landroid/content/res/Configuration;->fontScale:F

    .line 99
    .line 100
    sget-object v7, LX2/j;->a:Lz0/E1;

    .line 101
    .line 102
    invoke-virtual {v8, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    check-cast v7, LO1/h;

    .line 107
    .line 108
    iget-wide v9, v7, LO1/h;->a:J

    .line 109
    .line 110
    invoke-static {v9, v10}, LO1/h;->c(J)F

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    sget v9, Loc/b;->i:F

    .line 115
    .line 116
    invoke-static {v7, v9}, LO1/f;->a(FF)I

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    const/4 v9, 0x0

    .line 121
    const/4 v10, 0x1

    .line 122
    if-gtz v7, :cond_7

    .line 123
    .line 124
    move v7, v10

    .line 125
    goto :goto_5

    .line 126
    :cond_7
    move v7, v9

    .line 127
    :goto_5
    float-to-double v11, v6

    .line 128
    const-wide/high16 v13, 0x3ff8000000000000L    # 1.5

    .line 129
    .line 130
    cmpl-double v13, v11, v13

    .line 131
    .line 132
    if-ltz v13, :cond_8

    .line 133
    .line 134
    if-eqz v7, :cond_8

    .line 135
    .line 136
    goto :goto_6

    .line 137
    :cond_8
    const-wide v13, 0x3ff2666666666666L    # 1.15

    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    cmpl-double v11, v11, v13

    .line 143
    .line 144
    if-lez v11, :cond_9

    .line 145
    .line 146
    if-eqz v7, :cond_9

    .line 147
    .line 148
    sget v2, Loc/b;->x:F

    .line 149
    .line 150
    goto :goto_6

    .line 151
    :cond_9
    if-lez v11, :cond_a

    .line 152
    .line 153
    sget v2, Loc/b;->y:F

    .line 154
    .line 155
    :cond_a
    :goto_6
    sget-object v7, Lmc/O;->a:Lmc/O;

    .line 156
    .line 157
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    sget-object v7, Lmc/O;->m:LQj/l0;

    .line 161
    .line 162
    invoke-static {v7, v8}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    check-cast v7, Ljava/lang/Boolean;

    .line 171
    .line 172
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 173
    .line 174
    .line 175
    move-result v7

    .line 176
    if-eqz v7, :cond_b

    .line 177
    .line 178
    invoke-interface {v0}, Lmc/a;->isActive()Z

    .line 179
    .line 180
    .line 181
    move-result v7

    .line 182
    if-eqz v7, :cond_b

    .line 183
    .line 184
    move v7, v10

    .line 185
    goto :goto_7

    .line 186
    :cond_b
    move v7, v9

    .line 187
    :goto_7
    instance-of v11, v0, Lmc/F;

    .line 188
    .line 189
    const/4 v12, 0x0

    .line 190
    if-eqz v11, :cond_c

    .line 191
    .line 192
    move-object v13, v0

    .line 193
    check-cast v13, Lmc/F;

    .line 194
    .line 195
    goto :goto_8

    .line 196
    :cond_c
    move-object v13, v12

    .line 197
    :goto_8
    if-eqz v13, :cond_d

    .line 198
    .line 199
    iget-object v13, v13, Lmc/F;->h:Ljava/lang/Integer;

    .line 200
    .line 201
    goto :goto_9

    .line 202
    :cond_d
    move-object v13, v12

    .line 203
    :goto_9
    if-eqz v13, :cond_e

    .line 204
    .line 205
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    invoke-virtual {v13, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    goto :goto_a

    .line 214
    :cond_e
    move v5, v9

    .line 215
    :goto_a
    if-eqz v13, :cond_f

    .line 216
    .line 217
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 218
    .line 219
    .line 220
    move-result-object v14

    .line 221
    invoke-virtual {v13, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v14

    .line 225
    goto :goto_b

    .line 226
    :cond_f
    move v14, v9

    .line 227
    :goto_b
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 228
    .line 229
    if-eqz v7, :cond_11

    .line 230
    .line 231
    const v3, 0x6034b716

    .line 232
    .line 233
    .line 234
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 235
    .line 236
    .line 237
    const v3, -0x2e71e78b

    .line 238
    .line 239
    .line 240
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    if-ne v3, v15, :cond_10

    .line 248
    .line 249
    new-instance v3, LSa/i;

    .line 250
    .line 251
    const/4 v4, 0x5

    .line 252
    invoke-direct {v3, v4}, LSa/i;-><init>(I)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v8, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    :cond_10
    check-cast v3, Loi/a;

    .line 259
    .line 260
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 261
    .line 262
    .line 263
    invoke-static {v3, v8}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 268
    .line 269
    .line 270
    goto/16 :goto_10

    .line 271
    .line 272
    :cond_11
    if-eqz v13, :cond_15

    .line 273
    .line 274
    if-nez v14, :cond_15

    .line 275
    .line 276
    if-eqz v5, :cond_12

    .line 277
    .line 278
    goto :goto_d

    .line 279
    :cond_12
    const v3, 0x603b6cae

    .line 280
    .line 281
    .line 282
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 286
    .line 287
    .line 288
    move-object v3, v0

    .line 289
    check-cast v3, Lmc/F;

    .line 290
    .line 291
    if-eqz v11, :cond_13

    .line 292
    .line 293
    move-object v4, v3

    .line 294
    goto :goto_c

    .line 295
    :cond_13
    move-object v4, v12

    .line 296
    :goto_c
    if-eqz v4, :cond_14

    .line 297
    .line 298
    iget-object v12, v4, Lmc/F;->i:Ljava/lang/String;

    .line 299
    .line 300
    :cond_14
    iget-object v3, v3, Lmc/F;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 301
    .line 302
    invoke-static {v3, v12}, Lmc/O;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Landroid/content/Intent;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    invoke-static {v3}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    goto :goto_10

    .line 311
    :cond_15
    :goto_d
    const v7, 0x6038336d

    .line 312
    .line 313
    .line 314
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 315
    .line 316
    .line 317
    const v7, -0x2e71cac2

    .line 318
    .line 319
    .line 320
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 321
    .line 322
    .line 323
    and-int/lit8 v7, v3, 0xe

    .line 324
    .line 325
    if-eq v7, v4, :cond_17

    .line 326
    .line 327
    and-int/lit8 v3, v3, 0x8

    .line 328
    .line 329
    if-eqz v3, :cond_16

    .line 330
    .line 331
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    if-eqz v3, :cond_16

    .line 336
    .line 337
    goto :goto_e

    .line 338
    :cond_16
    move v3, v9

    .line 339
    goto :goto_f

    .line 340
    :cond_17
    :goto_e
    move v3, v10

    .line 341
    :goto_f
    invoke-virtual {v8, v5}, Lz0/q;->c(Z)Z

    .line 342
    .line 343
    .line 344
    move-result v4

    .line 345
    or-int/2addr v3, v4

    .line 346
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v4

    .line 350
    if-nez v3, :cond_18

    .line 351
    .line 352
    if-ne v4, v15, :cond_19

    .line 353
    .line 354
    :cond_18
    new-instance v4, Lpc/p;

    .line 355
    .line 356
    invoke-direct {v4, v0, v5}, Lpc/p;-><init>(Lmc/a;Z)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v8, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    :cond_19
    check-cast v4, Loi/a;

    .line 363
    .line 364
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 365
    .line 366
    .line 367
    invoke-static {v4, v8}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 372
    .line 373
    .line 374
    :goto_10
    sget-object v4, LX2/s$a;->a:LX2/s$a;

    .line 375
    .line 376
    invoke-static {v4}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    invoke-static {v4}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 381
    .line 382
    .line 383
    move-result-object v11

    .line 384
    sget v12, Loc/b;->m:F

    .line 385
    .line 386
    const/4 v13, 0x0

    .line 387
    const/4 v15, 0x0

    .line 388
    const/16 v16, 0xa

    .line 389
    .line 390
    move v14, v12

    .line 391
    invoke-static/range {v11 .. v16}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 392
    .line 393
    .line 394
    move-result-object v4

    .line 395
    new-instance v5, Lpc/u;

    .line 396
    .line 397
    invoke-direct {v5, v3, v2, v0, v6}, Lpc/u;-><init>(LY2/a;FLmc/a;F)V

    .line 398
    .line 399
    .line 400
    const v2, -0x2c901b9

    .line 401
    .line 402
    .line 403
    invoke-static {v2, v10, v5, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    const/4 v5, 0x0

    .line 408
    const/4 v6, 0x0

    .line 409
    const/16 v9, 0xc00

    .line 410
    .line 411
    const/4 v10, 0x6

    .line 412
    invoke-static/range {v4 .. v10}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 413
    .line 414
    .line 415
    :goto_11
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 416
    .line 417
    .line 418
    move-result-object v2

    .line 419
    if-eqz v2, :cond_1a

    .line 420
    .line 421
    new-instance v3, Lpc/q;

    .line 422
    .line 423
    invoke-direct {v3, v0, v1}, Lpc/q;-><init>(Lmc/a;I)V

    .line 424
    .line 425
    .line 426
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 427
    .line 428
    :cond_1a
    return-void
.end method
