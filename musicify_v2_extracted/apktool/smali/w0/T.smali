.class public final Lw0/T;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V
    .locals 21

    .line 1
    move-object/from16 v6, p5

    .line 2
    .line 3
    move/from16 v7, p7

    .line 4
    .line 5
    const v0, 0x510b47de

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p6

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    and-int/lit8 v1, p8, 0x1

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    or-int/lit8 v2, v7, 0x6

    .line 19
    .line 20
    move v3, v2

    .line 21
    move-object/from16 v2, p0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v2, v7, 0x6

    .line 25
    .line 26
    if-nez v2, :cond_2

    .line 27
    .line 28
    move-object/from16 v2, p0

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    const/4 v3, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x2

    .line 39
    :goto_0
    or-int/2addr v3, v7

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v2, p0

    .line 42
    .line 43
    move v3, v7

    .line 44
    :goto_1
    and-int/lit8 v4, v7, 0x30

    .line 45
    .line 46
    if-nez v4, :cond_5

    .line 47
    .line 48
    and-int/lit8 v4, p8, 0x2

    .line 49
    .line 50
    if-nez v4, :cond_3

    .line 51
    .line 52
    move-object/from16 v4, p1

    .line 53
    .line 54
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_4

    .line 59
    .line 60
    const/16 v5, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    move-object/from16 v4, p1

    .line 64
    .line 65
    :cond_4
    const/16 v5, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v3, v5

    .line 68
    goto :goto_3

    .line 69
    :cond_5
    move-object/from16 v4, p1

    .line 70
    .line 71
    :goto_3
    and-int/lit16 v5, v7, 0x180

    .line 72
    .line 73
    if-nez v5, :cond_8

    .line 74
    .line 75
    and-int/lit8 v5, p8, 0x4

    .line 76
    .line 77
    if-nez v5, :cond_6

    .line 78
    .line 79
    move-object/from16 v5, p2

    .line 80
    .line 81
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    if-eqz v8, :cond_7

    .line 86
    .line 87
    const/16 v8, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_6
    move-object/from16 v5, p2

    .line 91
    .line 92
    :cond_7
    const/16 v8, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v3, v8

    .line 95
    goto :goto_5

    .line 96
    :cond_8
    move-object/from16 v5, p2

    .line 97
    .line 98
    :goto_5
    and-int/lit16 v8, v7, 0xc00

    .line 99
    .line 100
    if-nez v8, :cond_b

    .line 101
    .line 102
    and-int/lit8 v8, p8, 0x8

    .line 103
    .line 104
    if-nez v8, :cond_9

    .line 105
    .line 106
    move-object/from16 v8, p3

    .line 107
    .line 108
    invoke-virtual {v0, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v9

    .line 112
    if-eqz v9, :cond_a

    .line 113
    .line 114
    const/16 v9, 0x800

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_9
    move-object/from16 v8, p3

    .line 118
    .line 119
    :cond_a
    const/16 v9, 0x400

    .line 120
    .line 121
    :goto_6
    or-int/2addr v3, v9

    .line 122
    goto :goto_7

    .line 123
    :cond_b
    move-object/from16 v8, p3

    .line 124
    .line 125
    :goto_7
    and-int/lit8 v9, p8, 0x10

    .line 126
    .line 127
    if-eqz v9, :cond_d

    .line 128
    .line 129
    or-int/lit16 v3, v3, 0x6000

    .line 130
    .line 131
    :cond_c
    move-object/from16 v10, p4

    .line 132
    .line 133
    goto :goto_9

    .line 134
    :cond_d
    and-int/lit16 v10, v7, 0x6000

    .line 135
    .line 136
    if-nez v10, :cond_c

    .line 137
    .line 138
    move-object/from16 v10, p4

    .line 139
    .line 140
    invoke-virtual {v0, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v11

    .line 144
    if-eqz v11, :cond_e

    .line 145
    .line 146
    const/16 v11, 0x4000

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_e
    const/16 v11, 0x2000

    .line 150
    .line 151
    :goto_8
    or-int/2addr v3, v11

    .line 152
    :goto_9
    const/high16 v11, 0x30000

    .line 153
    .line 154
    and-int/2addr v11, v7

    .line 155
    if-nez v11, :cond_10

    .line 156
    .line 157
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    if-eqz v11, :cond_f

    .line 162
    .line 163
    const/high16 v11, 0x20000

    .line 164
    .line 165
    goto :goto_a

    .line 166
    :cond_f
    const/high16 v11, 0x10000

    .line 167
    .line 168
    :goto_a
    or-int/2addr v3, v11

    .line 169
    :cond_10
    const v11, 0x12493

    .line 170
    .line 171
    .line 172
    and-int/2addr v11, v3

    .line 173
    const v12, 0x12492

    .line 174
    .line 175
    .line 176
    const/4 v13, 0x0

    .line 177
    const/4 v14, 0x1

    .line 178
    if-eq v11, v12, :cond_11

    .line 179
    .line 180
    move v11, v14

    .line 181
    goto :goto_b

    .line 182
    :cond_11
    move v11, v13

    .line 183
    :goto_b
    and-int/lit8 v12, v3, 0x1

    .line 184
    .line 185
    invoke-virtual {v0, v12, v11}, Lz0/q;->s(IZ)Z

    .line 186
    .line 187
    .line 188
    move-result v11

    .line 189
    if-eqz v11, :cond_1d

    .line 190
    .line 191
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 192
    .line 193
    .line 194
    and-int/lit8 v11, v7, 0x1

    .line 195
    .line 196
    if-eqz v11, :cond_16

    .line 197
    .line 198
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 199
    .line 200
    .line 201
    move-result v11

    .line 202
    if-eqz v11, :cond_12

    .line 203
    .line 204
    goto :goto_c

    .line 205
    :cond_12
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 206
    .line 207
    .line 208
    and-int/lit8 v1, p8, 0x2

    .line 209
    .line 210
    if-eqz v1, :cond_13

    .line 211
    .line 212
    and-int/lit8 v3, v3, -0x71

    .line 213
    .line 214
    :cond_13
    and-int/lit8 v1, p8, 0x4

    .line 215
    .line 216
    if-eqz v1, :cond_14

    .line 217
    .line 218
    and-int/lit16 v3, v3, -0x381

    .line 219
    .line 220
    :cond_14
    and-int/lit8 v1, p8, 0x8

    .line 221
    .line 222
    if-eqz v1, :cond_15

    .line 223
    .line 224
    and-int/lit16 v3, v3, -0x1c01

    .line 225
    .line 226
    :cond_15
    move-object v9, v4

    .line 227
    move-object v4, v5

    .line 228
    move-object v1, v8

    .line 229
    move-object/from16 v16, v10

    .line 230
    .line 231
    move-object v8, v2

    .line 232
    goto :goto_10

    .line 233
    :cond_16
    :goto_c
    if-eqz v1, :cond_17

    .line 234
    .line 235
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 236
    .line 237
    goto :goto_d

    .line 238
    :cond_17
    move-object v1, v2

    .line 239
    :goto_d
    and-int/lit8 v2, p8, 0x2

    .line 240
    .line 241
    if-eqz v2, :cond_18

    .line 242
    .line 243
    sget-object v2, Ly0/s;->c:Ly0/J;

    .line 244
    .line 245
    invoke-static {v2, v0}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    and-int/lit8 v3, v3, -0x71

    .line 250
    .line 251
    goto :goto_e

    .line 252
    :cond_18
    move-object v2, v4

    .line 253
    :goto_e
    and-int/lit8 v4, p8, 0x4

    .line 254
    .line 255
    if-eqz v4, :cond_19

    .line 256
    .line 257
    sget-object v4, Lw0/q0;->a:Lz0/E1;

    .line 258
    .line 259
    invoke-virtual {v0, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    check-cast v4, Lw0/o0;

    .line 264
    .line 265
    invoke-static {v4}, Lw0/O;->c(Lw0/o0;)Lw0/N;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    and-int/lit16 v3, v3, -0x381

    .line 270
    .line 271
    goto :goto_f

    .line 272
    :cond_19
    move-object v4, v5

    .line 273
    :goto_f
    and-int/lit8 v5, p8, 0x8

    .line 274
    .line 275
    if-eqz v5, :cond_1a

    .line 276
    .line 277
    const/16 v5, 0x3f

    .line 278
    .line 279
    const/4 v8, 0x0

    .line 280
    invoke-static {v8, v5}, Lw0/O;->b(FI)Lw0/P;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    and-int/lit16 v3, v3, -0x1c01

    .line 285
    .line 286
    move-object v8, v5

    .line 287
    :cond_1a
    if-eqz v9, :cond_1b

    .line 288
    .line 289
    const/4 v5, 0x0

    .line 290
    move-object v9, v8

    .line 291
    move-object v8, v1

    .line 292
    move-object v1, v9

    .line 293
    move-object v9, v2

    .line 294
    move-object/from16 v16, v5

    .line 295
    .line 296
    goto :goto_10

    .line 297
    :cond_1b
    move-object v9, v8

    .line 298
    move-object v8, v1

    .line 299
    move-object v1, v9

    .line 300
    move-object v9, v2

    .line 301
    move-object/from16 v16, v10

    .line 302
    .line 303
    :goto_10
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 304
    .line 305
    .line 306
    iget-wide v10, v4, Lw0/N;->a:J

    .line 307
    .line 308
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    const v2, -0x691c96f5

    .line 312
    .line 313
    .line 314
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 315
    .line 316
    .line 317
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 318
    .line 319
    const v5, 0x9ffae2b

    .line 320
    .line 321
    .line 322
    invoke-virtual {v0, v5}, Lz0/q;->P(I)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    if-ne v5, v2, :cond_1c

    .line 330
    .line 331
    new-instance v2, LO1/f;

    .line 332
    .line 333
    iget v5, v1, Lw0/P;->a:F

    .line 334
    .line 335
    invoke-direct {v2, v5}, LO1/f;-><init>(F)V

    .line 336
    .line 337
    .line 338
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 339
    .line 340
    .line 341
    move-result-object v5

    .line 342
    invoke-virtual {v0, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    :cond_1c
    check-cast v5, Lz0/t0;

    .line 346
    .line 347
    invoke-virtual {v0, v13}, Lz0/q;->Y(Z)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v0, v13}, Lz0/q;->Y(Z)V

    .line 351
    .line 352
    .line 353
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    check-cast v2, LO1/f;

    .line 358
    .line 359
    iget v15, v2, LO1/f;->a:F

    .line 360
    .line 361
    new-instance v2, Lw0/S;

    .line 362
    .line 363
    invoke-direct {v2, v6}, Lw0/S;-><init>(LH0/h;)V

    .line 364
    .line 365
    .line 366
    const v5, -0x5c9c6dd

    .line 367
    .line 368
    .line 369
    invoke-static {v5, v14, v2, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 370
    .line 371
    .line 372
    move-result-object v17

    .line 373
    and-int/lit8 v2, v3, 0xe

    .line 374
    .line 375
    const/high16 v5, 0xc00000

    .line 376
    .line 377
    or-int/2addr v2, v5

    .line 378
    and-int/lit8 v5, v3, 0x70

    .line 379
    .line 380
    or-int/2addr v2, v5

    .line 381
    const/high16 v5, 0x380000

    .line 382
    .line 383
    shl-int/lit8 v3, v3, 0x6

    .line 384
    .line 385
    and-int/2addr v3, v5

    .line 386
    or-int v19, v2, v3

    .line 387
    .line 388
    iget-wide v12, v4, Lw0/N;->b:J

    .line 389
    .line 390
    const/4 v14, 0x0

    .line 391
    const/16 v20, 0x10

    .line 392
    .line 393
    move-object/from16 v18, v0

    .line 394
    .line 395
    invoke-static/range {v8 .. v20}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 396
    .line 397
    .line 398
    move-object v3, v4

    .line 399
    move-object v2, v9

    .line 400
    move-object/from16 v5, v16

    .line 401
    .line 402
    move-object v4, v1

    .line 403
    move-object v1, v8

    .line 404
    goto :goto_11

    .line 405
    :cond_1d
    move-object/from16 v18, v0

    .line 406
    .line 407
    invoke-virtual/range {v18 .. v18}, Lz0/q;->I()V

    .line 408
    .line 409
    .line 410
    move-object v1, v2

    .line 411
    move-object v2, v4

    .line 412
    move-object v3, v5

    .line 413
    move-object v4, v8

    .line 414
    move-object v5, v10

    .line 415
    :goto_11
    invoke-virtual/range {v18 .. v18}, Lz0/q;->a0()Lz0/S0;

    .line 416
    .line 417
    .line 418
    move-result-object v9

    .line 419
    if-eqz v9, :cond_1e

    .line 420
    .line 421
    new-instance v0, Lw0/Q;

    .line 422
    .line 423
    move/from16 v8, p8

    .line 424
    .line 425
    invoke-direct/range {v0 .. v8}, Lw0/Q;-><init>(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;II)V

    .line 426
    .line 427
    .line 428
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 429
    .line 430
    :cond_1e
    return-void
.end method
