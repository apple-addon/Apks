.class public final Lpc/A;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lmc/a;FZLz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v3, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v6, p4

    .line 8
    .line 9
    const v0, -0x6b3f9ab9

    .line 10
    .line 11
    .line 12
    move-object/from16 v4, p3

    .line 13
    .line 14
    invoke-interface {v4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v11

    .line 18
    and-int/lit8 v0, v6, 0x6

    .line 19
    .line 20
    const/4 v4, 0x4

    .line 21
    const/4 v5, 0x2

    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    and-int/lit8 v0, v6, 0x8

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    :goto_0
    if-eqz v0, :cond_1

    .line 38
    .line 39
    move v0, v4

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v0, v5

    .line 42
    :goto_1
    or-int/2addr v0, v6

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move v0, v6

    .line 45
    :goto_2
    and-int/lit8 v7, v6, 0x30

    .line 46
    .line 47
    if-nez v7, :cond_4

    .line 48
    .line 49
    invoke-virtual {v11, v1}, Lz0/q;->d(F)Z

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_3

    .line 54
    .line 55
    const/16 v7, 0x20

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_3
    const/16 v7, 0x10

    .line 59
    .line 60
    :goto_3
    or-int/2addr v0, v7

    .line 61
    :cond_4
    and-int/lit16 v7, v6, 0x180

    .line 62
    .line 63
    if-nez v7, :cond_6

    .line 64
    .line 65
    invoke-virtual {v11, v2}, Lz0/q;->c(Z)Z

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    if-eqz v7, :cond_5

    .line 70
    .line 71
    const/16 v7, 0x100

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    const/16 v7, 0x80

    .line 75
    .line 76
    :goto_4
    or-int/2addr v0, v7

    .line 77
    :cond_6
    and-int/lit16 v7, v0, 0x93

    .line 78
    .line 79
    const/16 v8, 0x92

    .line 80
    .line 81
    if-ne v7, v8, :cond_8

    .line 82
    .line 83
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-nez v7, :cond_7

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_11

    .line 94
    .line 95
    :cond_8
    :goto_5
    sget-object v7, Lmc/O;->a:Lmc/O;

    .line 96
    .line 97
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    sget-object v7, Lmc/O;->m:LQj/l0;

    .line 101
    .line 102
    invoke-static {v7, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    sget-object v8, LX2/j;->b:Lz0/E1;

    .line 107
    .line 108
    invoke-virtual {v11, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    check-cast v8, Landroid/content/Context;

    .line 113
    .line 114
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    invoke-virtual {v8}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    iget v8, v8, Landroid/content/res/Configuration;->fontScale:F

    .line 123
    .line 124
    const/4 v14, 0x0

    .line 125
    if-eqz v3, :cond_18

    .line 126
    .line 127
    const v9, 0x1b03e41c

    .line 128
    .line 129
    .line 130
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 131
    .line 132
    .line 133
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    check-cast v7, Ljava/lang/Boolean;

    .line 138
    .line 139
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    const/4 v9, 0x1

    .line 144
    if-eqz v7, :cond_9

    .line 145
    .line 146
    invoke-interface {v3}, Lmc/a;->isActive()Z

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    if-eqz v7, :cond_9

    .line 151
    .line 152
    move v7, v9

    .line 153
    goto :goto_6

    .line 154
    :cond_9
    move v7, v14

    .line 155
    :goto_6
    instance-of v10, v3, Lmc/F;

    .line 156
    .line 157
    if-eqz v10, :cond_a

    .line 158
    .line 159
    move-object v13, v3

    .line 160
    check-cast v13, Lmc/F;

    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_a
    const/4 v13, 0x0

    .line 164
    :goto_7
    if-eqz v13, :cond_b

    .line 165
    .line 166
    iget-object v13, v13, Lmc/F;->h:Ljava/lang/Integer;

    .line 167
    .line 168
    goto :goto_8

    .line 169
    :cond_b
    const/4 v13, 0x0

    .line 170
    :goto_8
    if-eqz v13, :cond_c

    .line 171
    .line 172
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v15

    .line 176
    invoke-virtual {v13, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v15

    .line 180
    goto :goto_9

    .line 181
    :cond_c
    move v15, v14

    .line 182
    :goto_9
    if-eqz v13, :cond_d

    .line 183
    .line 184
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v12

    .line 188
    invoke-virtual {v13, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v12

    .line 192
    goto :goto_a

    .line 193
    :cond_d
    move v12, v14

    .line 194
    :goto_a
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 195
    .line 196
    if-eqz v7, :cond_f

    .line 197
    .line 198
    const v0, 0x1b06f450

    .line 199
    .line 200
    .line 201
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 202
    .line 203
    .line 204
    const v0, -0x72bdb38d

    .line 205
    .line 206
    .line 207
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    if-ne v0, v9, :cond_e

    .line 215
    .line 216
    new-instance v0, LL0/m;

    .line 217
    .line 218
    const/4 v4, 0x7

    .line 219
    invoke-direct {v0, v4}, LL0/m;-><init>(I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v11, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    :cond_e
    check-cast v0, Loi/a;

    .line 226
    .line 227
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 228
    .line 229
    .line 230
    invoke-static {v0, v11}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 235
    .line 236
    .line 237
    goto/16 :goto_10

    .line 238
    .line 239
    :cond_f
    if-eqz v13, :cond_13

    .line 240
    .line 241
    if-nez v12, :cond_13

    .line 242
    .line 243
    if-eqz v15, :cond_10

    .line 244
    .line 245
    goto :goto_d

    .line 246
    :cond_10
    const v0, 0x1b0df0fd

    .line 247
    .line 248
    .line 249
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 253
    .line 254
    .line 255
    move-object v0, v3

    .line 256
    check-cast v0, Lmc/F;

    .line 257
    .line 258
    if-eqz v10, :cond_11

    .line 259
    .line 260
    move-object v4, v0

    .line 261
    goto :goto_b

    .line 262
    :cond_11
    const/4 v4, 0x0

    .line 263
    :goto_b
    if-eqz v4, :cond_12

    .line 264
    .line 265
    iget-object v12, v4, Lmc/F;->i:Ljava/lang/String;

    .line 266
    .line 267
    goto :goto_c

    .line 268
    :cond_12
    const/4 v12, 0x0

    .line 269
    :goto_c
    iget-object v0, v0, Lmc/F;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 270
    .line 271
    invoke-static {v0, v12}, Lmc/O;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Landroid/content/Intent;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-static {v0}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    goto :goto_10

    .line 280
    :cond_13
    :goto_d
    const v7, 0x1b0a9387

    .line 281
    .line 282
    .line 283
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 284
    .line 285
    .line 286
    const v7, -0x72bd95a4

    .line 287
    .line 288
    .line 289
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 290
    .line 291
    .line 292
    and-int/lit8 v7, v0, 0xe

    .line 293
    .line 294
    if-eq v7, v4, :cond_15

    .line 295
    .line 296
    and-int/lit8 v0, v0, 0x8

    .line 297
    .line 298
    if-eqz v0, :cond_14

    .line 299
    .line 300
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    if-eqz v0, :cond_14

    .line 305
    .line 306
    goto :goto_e

    .line 307
    :cond_14
    move v0, v14

    .line 308
    goto :goto_f

    .line 309
    :cond_15
    :goto_e
    const/4 v0, 0x1

    .line 310
    :goto_f
    invoke-virtual {v11, v15}, Lz0/q;->c(Z)Z

    .line 311
    .line 312
    .line 313
    move-result v4

    .line 314
    or-int/2addr v0, v4

    .line 315
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    if-nez v0, :cond_16

    .line 320
    .line 321
    if-ne v4, v9, :cond_17

    .line 322
    .line 323
    :cond_16
    new-instance v4, Lpc/w;

    .line 324
    .line 325
    invoke-direct {v4, v3, v15}, Lpc/w;-><init>(Lmc/a;Z)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v11, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    :cond_17
    check-cast v4, Loi/a;

    .line 332
    .line 333
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 334
    .line 335
    .line 336
    invoke-static {v4, v11}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 341
    .line 342
    .line 343
    :goto_10
    sget-object v4, LX2/s$a;->a:LX2/s$a;

    .line 344
    .line 345
    sget v7, Loc/b;->m:F

    .line 346
    .line 347
    int-to-float v5, v5

    .line 348
    mul-float/2addr v5, v7

    .line 349
    add-float/2addr v5, v1

    .line 350
    invoke-static {v4, v5}, Lg3/B;->f(LX2/s;F)LX2/s;

    .line 351
    .line 352
    .line 353
    move-result-object v4

    .line 354
    invoke-static {v4, v7}, Lg3/t;->b(LX2/s;F)LX2/s;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    sget v5, Loc/b;->k:F

    .line 359
    .line 360
    invoke-static {v4, v5}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    invoke-static {v4, v0}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 365
    .line 366
    .line 367
    move-result-object v7

    .line 368
    new-instance v0, Lpc/z;

    .line 369
    .line 370
    move v4, v8

    .line 371
    move-object v5, v13

    .line 372
    invoke-direct/range {v0 .. v5}, Lpc/z;-><init>(FZLmc/a;FLjava/lang/Integer;)V

    .line 373
    .line 374
    .line 375
    const v4, 0x29ce14d6

    .line 376
    .line 377
    .line 378
    const/4 v5, 0x1

    .line 379
    invoke-static {v4, v5, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 380
    .line 381
    .line 382
    move-result-object v10

    .line 383
    const/4 v8, 0x0

    .line 384
    const/4 v9, 0x0

    .line 385
    const/16 v12, 0xc00

    .line 386
    .line 387
    const/4 v13, 0x6

    .line 388
    invoke-static/range {v7 .. v13}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 392
    .line 393
    .line 394
    goto :goto_11

    .line 395
    :cond_18
    const v0, 0x1b3a8005

    .line 396
    .line 397
    .line 398
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 399
    .line 400
    .line 401
    invoke-static {v11, v14}, Lpc/m;->a(Lz0/n;I)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 405
    .line 406
    .line 407
    :goto_11
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    if-eqz v0, :cond_19

    .line 412
    .line 413
    new-instance v4, Lpc/x;

    .line 414
    .line 415
    invoke-direct {v4, v3, v1, v2, v6}, Lpc/x;-><init>(Lmc/a;FZI)V

    .line 416
    .line 417
    .line 418
    iput-object v4, v0, Lz0/S0;->d:Loi/p;

    .line 419
    .line 420
    :cond_19
    return-void
.end method
