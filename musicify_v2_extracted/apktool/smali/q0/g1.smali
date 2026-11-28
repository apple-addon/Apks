.class public final Lq0/g1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LX2/i;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, LX2/i;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/T;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lq0/g1;->a:Lz0/T;

    .line 13
    .line 14
    return-void
.end method

.method public static final a(Lz1/X;LH0/h;Lz0/n;I)V
    .locals 4

    .line 1
    const v0, -0xcdfd31

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p3

    .line 18
    and-int/lit8 v1, v0, 0x13

    .line 19
    .line 20
    const/16 v2, 0x12

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    if-eq v1, v2, :cond_1

    .line 24
    .line 25
    move v1, v3

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v1, 0x0

    .line 28
    :goto_1
    and-int/2addr v0, v3

    .line 29
    invoke-virtual {p2, v0, v1}, Lz0/q;->s(IZ)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    sget-object v0, Lq0/g1;->a:Lz0/T;

    .line 36
    .line 37
    invoke-virtual {p2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lz1/X;

    .line 42
    .line 43
    invoke-virtual {v1, p0}, Lz1/X;->d(Lz1/X;)Lz1/X;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/16 v1, 0x38

    .line 52
    .line 53
    invoke-static {v0, p1, p2, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 58
    .line 59
    .line 60
    :goto_2
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-eqz p2, :cond_3

    .line 65
    .line 66
    new-instance v0, Li0/a;

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    invoke-direct {v0, p0, p1, p3, v1}, Li0/a;-><init>(Ljava/lang/Object;Lai/f;II)V

    .line 70
    .line 71
    .line 72
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 73
    .line 74
    :cond_3
    return-void
.end method

.method public static final b(Ljava/lang/String;LO0/i$a;JJJJIZIILoi/l;Lz1/X;Lz0/n;III)V
    .locals 39

    .line 1
    move/from16 v0, p17

    .line 2
    .line 3
    move/from16 v1, p18

    .line 4
    .line 5
    move/from16 v2, p19

    .line 6
    .line 7
    const v3, 0x3d476b43

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p16

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    and-int/lit8 v4, v0, 0x6

    .line 17
    .line 18
    if-nez v4, :cond_1

    .line 19
    .line 20
    move-object/from16 v4, p0

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    if-eqz v7, :cond_0

    .line 27
    .line 28
    const/4 v7, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v7, 0x2

    .line 31
    :goto_0
    or-int/2addr v7, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object/from16 v4, p0

    .line 34
    .line 35
    move v7, v0

    .line 36
    :goto_1
    and-int/lit8 v8, v2, 0x2

    .line 37
    .line 38
    if-eqz v8, :cond_3

    .line 39
    .line 40
    or-int/lit8 v7, v7, 0x30

    .line 41
    .line 42
    :cond_2
    move-object/from16 v11, p1

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_3
    and-int/lit8 v11, v0, 0x30

    .line 46
    .line 47
    if-nez v11, :cond_2

    .line 48
    .line 49
    move-object/from16 v11, p1

    .line 50
    .line 51
    invoke-virtual {v3, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v12

    .line 55
    if-eqz v12, :cond_4

    .line 56
    .line 57
    const/16 v12, 0x20

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    const/16 v12, 0x10

    .line 61
    .line 62
    :goto_2
    or-int/2addr v7, v12

    .line 63
    :goto_3
    and-int/lit8 v12, v2, 0x4

    .line 64
    .line 65
    if-eqz v12, :cond_5

    .line 66
    .line 67
    or-int/lit16 v7, v7, 0x180

    .line 68
    .line 69
    move-wide/from16 v5, p2

    .line 70
    .line 71
    goto :goto_5

    .line 72
    :cond_5
    and-int/lit16 v15, v0, 0x180

    .line 73
    .line 74
    move-wide/from16 v5, p2

    .line 75
    .line 76
    if-nez v15, :cond_7

    .line 77
    .line 78
    invoke-virtual {v3, v5, v6}, Lz0/q;->f(J)Z

    .line 79
    .line 80
    .line 81
    move-result v16

    .line 82
    if-eqz v16, :cond_6

    .line 83
    .line 84
    const/16 v16, 0x100

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_6
    const/16 v16, 0x80

    .line 88
    .line 89
    :goto_4
    or-int v7, v7, v16

    .line 90
    .line 91
    :cond_7
    :goto_5
    and-int/lit8 v16, v2, 0x8

    .line 92
    .line 93
    const/16 v17, 0x800

    .line 94
    .line 95
    const/16 v18, 0x400

    .line 96
    .line 97
    if-eqz v16, :cond_8

    .line 98
    .line 99
    or-int/lit16 v7, v7, 0xc00

    .line 100
    .line 101
    move-wide/from16 v10, p4

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_8
    and-int/lit16 v9, v0, 0xc00

    .line 105
    .line 106
    move-wide/from16 v10, p4

    .line 107
    .line 108
    if-nez v9, :cond_a

    .line 109
    .line 110
    invoke-virtual {v3, v10, v11}, Lz0/q;->f(J)Z

    .line 111
    .line 112
    .line 113
    move-result v20

    .line 114
    if-eqz v20, :cond_9

    .line 115
    .line 116
    move/from16 v20, v17

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_9
    move/from16 v20, v18

    .line 120
    .line 121
    :goto_6
    or-int v7, v7, v20

    .line 122
    .line 123
    :cond_a
    :goto_7
    and-int/lit8 v20, v2, 0x10

    .line 124
    .line 125
    const/16 v21, 0x4000

    .line 126
    .line 127
    const/16 v22, 0x2000

    .line 128
    .line 129
    const/4 v9, 0x0

    .line 130
    if-eqz v20, :cond_b

    .line 131
    .line 132
    or-int/lit16 v7, v7, 0x6000

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :cond_b
    and-int/lit16 v13, v0, 0x6000

    .line 136
    .line 137
    if-nez v13, :cond_d

    .line 138
    .line 139
    invoke-virtual {v3, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v13

    .line 143
    if-eqz v13, :cond_c

    .line 144
    .line 145
    move/from16 v13, v21

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_c
    move/from16 v13, v22

    .line 149
    .line 150
    :goto_8
    or-int/2addr v7, v13

    .line 151
    :cond_d
    :goto_9
    and-int/lit8 v13, v2, 0x20

    .line 152
    .line 153
    const/high16 v24, 0x20000

    .line 154
    .line 155
    const/high16 v25, 0x30000

    .line 156
    .line 157
    const/high16 v26, 0x10000

    .line 158
    .line 159
    if-eqz v13, :cond_e

    .line 160
    .line 161
    or-int v7, v7, v25

    .line 162
    .line 163
    goto :goto_b

    .line 164
    :cond_e
    and-int v13, v0, v25

    .line 165
    .line 166
    if-nez v13, :cond_10

    .line 167
    .line 168
    invoke-virtual {v3, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v13

    .line 172
    if-eqz v13, :cond_f

    .line 173
    .line 174
    move/from16 v13, v24

    .line 175
    .line 176
    goto :goto_a

    .line 177
    :cond_f
    move/from16 v13, v26

    .line 178
    .line 179
    :goto_a
    or-int/2addr v7, v13

    .line 180
    :cond_10
    :goto_b
    and-int/lit8 v13, v2, 0x40

    .line 181
    .line 182
    const/high16 v27, 0x80000

    .line 183
    .line 184
    const/high16 v28, 0x100000

    .line 185
    .line 186
    const/high16 v29, 0x180000

    .line 187
    .line 188
    if-eqz v13, :cond_11

    .line 189
    .line 190
    or-int v7, v7, v29

    .line 191
    .line 192
    goto :goto_d

    .line 193
    :cond_11
    and-int v13, v0, v29

    .line 194
    .line 195
    if-nez v13, :cond_13

    .line 196
    .line 197
    invoke-virtual {v3, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v13

    .line 201
    if-eqz v13, :cond_12

    .line 202
    .line 203
    move/from16 v13, v28

    .line 204
    .line 205
    goto :goto_c

    .line 206
    :cond_12
    move/from16 v13, v27

    .line 207
    .line 208
    :goto_c
    or-int/2addr v7, v13

    .line 209
    :cond_13
    :goto_d
    and-int/lit16 v13, v2, 0x80

    .line 210
    .line 211
    const/high16 v30, 0xc00000

    .line 212
    .line 213
    if-eqz v13, :cond_14

    .line 214
    .line 215
    or-int v7, v7, v30

    .line 216
    .line 217
    move-wide/from16 v14, p6

    .line 218
    .line 219
    goto :goto_f

    .line 220
    :cond_14
    and-int v30, v0, v30

    .line 221
    .line 222
    move-wide/from16 v14, p6

    .line 223
    .line 224
    if-nez v30, :cond_16

    .line 225
    .line 226
    invoke-virtual {v3, v14, v15}, Lz0/q;->f(J)Z

    .line 227
    .line 228
    .line 229
    move-result v32

    .line 230
    if-eqz v32, :cond_15

    .line 231
    .line 232
    const/high16 v32, 0x800000

    .line 233
    .line 234
    goto :goto_e

    .line 235
    :cond_15
    const/high16 v32, 0x400000

    .line 236
    .line 237
    :goto_e
    or-int v7, v7, v32

    .line 238
    .line 239
    :cond_16
    :goto_f
    and-int/lit16 v9, v2, 0x100

    .line 240
    .line 241
    const/high16 v33, 0x6000000

    .line 242
    .line 243
    if-eqz v9, :cond_17

    .line 244
    .line 245
    or-int v7, v7, v33

    .line 246
    .line 247
    goto :goto_11

    .line 248
    :cond_17
    and-int v9, v0, v33

    .line 249
    .line 250
    if-nez v9, :cond_19

    .line 251
    .line 252
    const/4 v9, 0x0

    .line 253
    invoke-virtual {v3, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v33

    .line 257
    if-eqz v33, :cond_18

    .line 258
    .line 259
    const/high16 v9, 0x4000000

    .line 260
    .line 261
    goto :goto_10

    .line 262
    :cond_18
    const/high16 v9, 0x2000000

    .line 263
    .line 264
    :goto_10
    or-int/2addr v7, v9

    .line 265
    :cond_19
    :goto_11
    and-int/lit16 v9, v2, 0x200

    .line 266
    .line 267
    const/high16 v33, 0x30000000

    .line 268
    .line 269
    if-eqz v9, :cond_1b

    .line 270
    .line 271
    or-int v7, v7, v33

    .line 272
    .line 273
    :cond_1a
    const/4 v9, 0x0

    .line 274
    goto :goto_13

    .line 275
    :cond_1b
    and-int v9, v0, v33

    .line 276
    .line 277
    if-nez v9, :cond_1a

    .line 278
    .line 279
    const/4 v9, 0x0

    .line 280
    invoke-virtual {v3, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v32

    .line 284
    if-eqz v32, :cond_1c

    .line 285
    .line 286
    const/high16 v32, 0x20000000

    .line 287
    .line 288
    goto :goto_12

    .line 289
    :cond_1c
    const/high16 v32, 0x10000000

    .line 290
    .line 291
    :goto_12
    or-int v7, v7, v32

    .line 292
    .line 293
    :goto_13
    and-int/lit16 v9, v2, 0x400

    .line 294
    .line 295
    if-eqz v9, :cond_1d

    .line 296
    .line 297
    or-int/lit8 v31, v1, 0x6

    .line 298
    .line 299
    move-wide/from16 v4, p8

    .line 300
    .line 301
    goto :goto_15

    .line 302
    :cond_1d
    and-int/lit8 v33, v1, 0x6

    .line 303
    .line 304
    move-wide/from16 v4, p8

    .line 305
    .line 306
    if-nez v33, :cond_1f

    .line 307
    .line 308
    invoke-virtual {v3, v4, v5}, Lz0/q;->f(J)Z

    .line 309
    .line 310
    .line 311
    move-result v6

    .line 312
    if-eqz v6, :cond_1e

    .line 313
    .line 314
    const/16 v31, 0x4

    .line 315
    .line 316
    goto :goto_14

    .line 317
    :cond_1e
    const/16 v31, 0x2

    .line 318
    .line 319
    :goto_14
    or-int v31, v1, v31

    .line 320
    .line 321
    goto :goto_15

    .line 322
    :cond_1f
    move/from16 v31, v1

    .line 323
    .line 324
    :goto_15
    and-int/lit16 v6, v2, 0x800

    .line 325
    .line 326
    if-eqz v6, :cond_21

    .line 327
    .line 328
    or-int/lit8 v31, v31, 0x30

    .line 329
    .line 330
    :cond_20
    :goto_16
    move/from16 v0, v31

    .line 331
    .line 332
    goto :goto_18

    .line 333
    :cond_21
    and-int/lit8 v33, v1, 0x30

    .line 334
    .line 335
    move/from16 v0, p10

    .line 336
    .line 337
    if-nez v33, :cond_20

    .line 338
    .line 339
    invoke-virtual {v3, v0}, Lz0/q;->e(I)Z

    .line 340
    .line 341
    .line 342
    move-result v33

    .line 343
    if-eqz v33, :cond_22

    .line 344
    .line 345
    const/16 v19, 0x20

    .line 346
    .line 347
    goto :goto_17

    .line 348
    :cond_22
    const/16 v19, 0x10

    .line 349
    .line 350
    :goto_17
    or-int v31, v31, v19

    .line 351
    .line 352
    goto :goto_16

    .line 353
    :goto_18
    and-int/lit16 v4, v2, 0x1000

    .line 354
    .line 355
    if-eqz v4, :cond_24

    .line 356
    .line 357
    or-int/lit16 v0, v0, 0x180

    .line 358
    .line 359
    :cond_23
    move/from16 v5, p11

    .line 360
    .line 361
    goto :goto_1a

    .line 362
    :cond_24
    and-int/lit16 v5, v1, 0x180

    .line 363
    .line 364
    if-nez v5, :cond_23

    .line 365
    .line 366
    move/from16 v5, p11

    .line 367
    .line 368
    invoke-virtual {v3, v5}, Lz0/q;->c(Z)Z

    .line 369
    .line 370
    .line 371
    move-result v19

    .line 372
    if-eqz v19, :cond_25

    .line 373
    .line 374
    const/16 v30, 0x100

    .line 375
    .line 376
    goto :goto_19

    .line 377
    :cond_25
    const/16 v30, 0x80

    .line 378
    .line 379
    :goto_19
    or-int v0, v0, v30

    .line 380
    .line 381
    :goto_1a
    move/from16 v19, v4

    .line 382
    .line 383
    and-int/lit16 v4, v2, 0x2000

    .line 384
    .line 385
    if-eqz v4, :cond_26

    .line 386
    .line 387
    or-int/lit16 v0, v0, 0xc00

    .line 388
    .line 389
    goto :goto_1c

    .line 390
    :cond_26
    move/from16 v20, v0

    .line 391
    .line 392
    and-int/lit16 v0, v1, 0xc00

    .line 393
    .line 394
    if-nez v0, :cond_28

    .line 395
    .line 396
    move/from16 v0, p12

    .line 397
    .line 398
    invoke-virtual {v3, v0}, Lz0/q;->e(I)Z

    .line 399
    .line 400
    .line 401
    move-result v23

    .line 402
    if-eqz v23, :cond_27

    .line 403
    .line 404
    goto :goto_1b

    .line 405
    :cond_27
    move/from16 v17, v18

    .line 406
    .line 407
    :goto_1b
    or-int v17, v20, v17

    .line 408
    .line 409
    move/from16 v0, v17

    .line 410
    .line 411
    goto :goto_1c

    .line 412
    :cond_28
    move/from16 v0, p12

    .line 413
    .line 414
    move/from16 v0, v20

    .line 415
    .line 416
    :goto_1c
    move/from16 v17, v4

    .line 417
    .line 418
    and-int/lit16 v4, v2, 0x4000

    .line 419
    .line 420
    if-eqz v4, :cond_2a

    .line 421
    .line 422
    or-int/lit16 v0, v0, 0x6000

    .line 423
    .line 424
    move/from16 v18, v0

    .line 425
    .line 426
    :cond_29
    move/from16 v0, p13

    .line 427
    .line 428
    goto :goto_1e

    .line 429
    :cond_2a
    move/from16 v18, v0

    .line 430
    .line 431
    and-int/lit16 v0, v1, 0x6000

    .line 432
    .line 433
    if-nez v0, :cond_29

    .line 434
    .line 435
    move/from16 v0, p13

    .line 436
    .line 437
    invoke-virtual {v3, v0}, Lz0/q;->e(I)Z

    .line 438
    .line 439
    .line 440
    move-result v20

    .line 441
    if-eqz v20, :cond_2b

    .line 442
    .line 443
    goto :goto_1d

    .line 444
    :cond_2b
    move/from16 v21, v22

    .line 445
    .line 446
    :goto_1d
    or-int v18, v18, v21

    .line 447
    .line 448
    :goto_1e
    const v20, 0x8000

    .line 449
    .line 450
    .line 451
    and-int v20, v2, v20

    .line 452
    .line 453
    if-eqz v20, :cond_2c

    .line 454
    .line 455
    or-int v18, v18, v25

    .line 456
    .line 457
    move-object/from16 v0, p14

    .line 458
    .line 459
    goto :goto_20

    .line 460
    :cond_2c
    and-int v21, v1, v25

    .line 461
    .line 462
    move-object/from16 v0, p14

    .line 463
    .line 464
    if-nez v21, :cond_2e

    .line 465
    .line 466
    invoke-virtual {v3, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 467
    .line 468
    .line 469
    move-result v21

    .line 470
    if-eqz v21, :cond_2d

    .line 471
    .line 472
    goto :goto_1f

    .line 473
    :cond_2d
    move/from16 v24, v26

    .line 474
    .line 475
    :goto_1f
    or-int v18, v18, v24

    .line 476
    .line 477
    :cond_2e
    :goto_20
    and-int v21, v1, v29

    .line 478
    .line 479
    if-nez v21, :cond_30

    .line 480
    .line 481
    and-int v21, v2, v26

    .line 482
    .line 483
    move-object/from16 v0, p15

    .line 484
    .line 485
    if-nez v21, :cond_2f

    .line 486
    .line 487
    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 488
    .line 489
    .line 490
    move-result v21

    .line 491
    if-eqz v21, :cond_2f

    .line 492
    .line 493
    move/from16 v27, v28

    .line 494
    .line 495
    :cond_2f
    or-int v18, v18, v27

    .line 496
    .line 497
    goto :goto_21

    .line 498
    :cond_30
    move-object/from16 v0, p15

    .line 499
    .line 500
    :goto_21
    const v21, 0x12492493

    .line 501
    .line 502
    .line 503
    and-int v0, v7, v21

    .line 504
    .line 505
    const v1, 0x12492492

    .line 506
    .line 507
    .line 508
    const/16 v21, 0x1

    .line 509
    .line 510
    if-ne v0, v1, :cond_32

    .line 511
    .line 512
    const v0, 0x92493

    .line 513
    .line 514
    .line 515
    and-int v0, v18, v0

    .line 516
    .line 517
    const v1, 0x92492

    .line 518
    .line 519
    .line 520
    if-eq v0, v1, :cond_31

    .line 521
    .line 522
    goto :goto_22

    .line 523
    :cond_31
    const/4 v0, 0x0

    .line 524
    goto :goto_23

    .line 525
    :cond_32
    :goto_22
    move/from16 v0, v21

    .line 526
    .line 527
    :goto_23
    and-int/lit8 v1, v7, 0x1

    .line 528
    .line 529
    invoke-virtual {v3, v1, v0}, Lz0/q;->s(IZ)Z

    .line 530
    .line 531
    .line 532
    move-result v0

    .line 533
    if-eqz v0, :cond_45

    .line 534
    .line 535
    invoke-virtual {v3}, Lz0/q;->z0()V

    .line 536
    .line 537
    .line 538
    and-int/lit8 v0, p17, 0x1

    .line 539
    .line 540
    const v1, -0x380001

    .line 541
    .line 542
    .line 543
    if-eqz v0, :cond_35

    .line 544
    .line 545
    invoke-virtual {v3}, Lz0/q;->g0()Z

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    if-eqz v0, :cond_33

    .line 550
    .line 551
    goto :goto_24

    .line 552
    :cond_33
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 553
    .line 554
    .line 555
    and-int v0, v2, v26

    .line 556
    .line 557
    if-eqz v0, :cond_34

    .line 558
    .line 559
    and-int v18, v18, v1

    .line 560
    .line 561
    :cond_34
    move-object/from16 v0, p1

    .line 562
    .line 563
    move-wide/from16 v22, p2

    .line 564
    .line 565
    move-wide/from16 v8, p8

    .line 566
    .line 567
    move/from16 v6, p10

    .line 568
    .line 569
    move/from16 v21, p13

    .line 570
    .line 571
    move-object/from16 v32, p14

    .line 572
    .line 573
    move-object/from16 v4, p15

    .line 574
    .line 575
    move-wide v12, v14

    .line 576
    move/from16 v14, p12

    .line 577
    .line 578
    goto :goto_2d

    .line 579
    :cond_35
    :goto_24
    if-eqz v8, :cond_36

    .line 580
    .line 581
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 582
    .line 583
    goto :goto_25

    .line 584
    :cond_36
    move-object/from16 v0, p1

    .line 585
    .line 586
    :goto_25
    if-eqz v12, :cond_37

    .line 587
    .line 588
    sget-wide v22, LV0/y;->i:J

    .line 589
    .line 590
    goto :goto_26

    .line 591
    :cond_37
    move-wide/from16 v22, p2

    .line 592
    .line 593
    :goto_26
    if-eqz v16, :cond_38

    .line 594
    .line 595
    sget-wide v10, LO1/p;->c:J

    .line 596
    .line 597
    :cond_38
    if-eqz v13, :cond_39

    .line 598
    .line 599
    sget-wide v12, LO1/p;->c:J

    .line 600
    .line 601
    goto :goto_27

    .line 602
    :cond_39
    move-wide v12, v14

    .line 603
    :goto_27
    if-eqz v9, :cond_3a

    .line 604
    .line 605
    sget-wide v8, LO1/p;->c:J

    .line 606
    .line 607
    goto :goto_28

    .line 608
    :cond_3a
    move-wide/from16 v8, p8

    .line 609
    .line 610
    :goto_28
    if-eqz v6, :cond_3b

    .line 611
    .line 612
    move/from16 v6, v21

    .line 613
    .line 614
    goto :goto_29

    .line 615
    :cond_3b
    move/from16 v6, p10

    .line 616
    .line 617
    :goto_29
    if-eqz v19, :cond_3c

    .line 618
    .line 619
    move/from16 v5, v21

    .line 620
    .line 621
    :cond_3c
    if-eqz v17, :cond_3d

    .line 622
    .line 623
    const v14, 0x7fffffff

    .line 624
    .line 625
    .line 626
    goto :goto_2a

    .line 627
    :cond_3d
    move/from16 v14, p12

    .line 628
    .line 629
    :goto_2a
    if-eqz v4, :cond_3e

    .line 630
    .line 631
    goto :goto_2b

    .line 632
    :cond_3e
    move/from16 v21, p13

    .line 633
    .line 634
    :goto_2b
    if-eqz v20, :cond_3f

    .line 635
    .line 636
    const/16 v32, 0x0

    .line 637
    .line 638
    goto :goto_2c

    .line 639
    :cond_3f
    move-object/from16 v32, p14

    .line 640
    .line 641
    :goto_2c
    and-int v4, v2, v26

    .line 642
    .line 643
    if-eqz v4, :cond_40

    .line 644
    .line 645
    sget-object v4, Lq0/g1;->a:Lz0/T;

    .line 646
    .line 647
    invoke-virtual {v3, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object v4

    .line 651
    check-cast v4, Lz1/X;

    .line 652
    .line 653
    and-int v18, v18, v1

    .line 654
    .line 655
    goto :goto_2d

    .line 656
    :cond_40
    move-object/from16 v4, p15

    .line 657
    .line 658
    :goto_2d
    invoke-virtual {v3}, Lz0/q;->Z()V

    .line 659
    .line 660
    .line 661
    sget-object v1, Lq0/x;->a:Lz0/T;

    .line 662
    .line 663
    invoke-virtual {v3, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v1

    .line 667
    check-cast v1, LV0/y;

    .line 668
    .line 669
    move-object/from16 p16, v0

    .line 670
    .line 671
    iget-wide v0, v1, LV0/y;->a:J

    .line 672
    .line 673
    sget-object v15, Lq0/w;->a:Lz0/T;

    .line 674
    .line 675
    invoke-virtual {v3, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v15

    .line 679
    check-cast v15, Ljava/lang/Number;

    .line 680
    .line 681
    invoke-virtual {v15}, Ljava/lang/Number;->floatValue()F

    .line 682
    .line 683
    .line 684
    move-result v15

    .line 685
    const-wide/16 v16, 0x10

    .line 686
    .line 687
    cmp-long v16, v22, v16

    .line 688
    .line 689
    if-eqz v16, :cond_41

    .line 690
    .line 691
    move-wide/from16 v0, v22

    .line 692
    .line 693
    goto :goto_2e

    .line 694
    :cond_41
    invoke-virtual {v4}, Lz1/X;->b()J

    .line 695
    .line 696
    .line 697
    move-result-wide v16

    .line 698
    const-wide/16 v19, 0x10

    .line 699
    .line 700
    cmp-long v16, v16, v19

    .line 701
    .line 702
    if-eqz v16, :cond_42

    .line 703
    .line 704
    invoke-virtual {v4}, Lz1/X;->b()J

    .line 705
    .line 706
    .line 707
    move-result-wide v0

    .line 708
    goto :goto_2e

    .line 709
    :cond_42
    invoke-static {v0, v1, v15}, LV0/y;->b(JF)J

    .line 710
    .line 711
    .line 712
    move-result-wide v0

    .line 713
    :goto_2e
    const v15, 0xfd6f51

    .line 714
    .line 715
    .line 716
    const-wide/16 v16, 0x0

    .line 717
    .line 718
    const/16 v19, 0x0

    .line 719
    .line 720
    const/16 v20, 0x0

    .line 721
    .line 722
    const/16 v24, 0x0

    .line 723
    .line 724
    const/16 v25, 0x0

    .line 725
    .line 726
    const/16 v26, 0x0

    .line 727
    .line 728
    move-object/from16 p1, v4

    .line 729
    .line 730
    move-wide/from16 p13, v8

    .line 731
    .line 732
    move-wide/from16 p4, v10

    .line 733
    .line 734
    move-wide/from16 p9, v12

    .line 735
    .line 736
    move/from16 p15, v15

    .line 737
    .line 738
    move-wide/from16 p2, v16

    .line 739
    .line 740
    move-object/from16 p6, v19

    .line 741
    .line 742
    move-object/from16 p7, v20

    .line 743
    .line 744
    move-object/from16 p8, v24

    .line 745
    .line 746
    move-object/from16 p11, v25

    .line 747
    .line 748
    move/from16 p12, v26

    .line 749
    .line 750
    invoke-static/range {p1 .. p15}, Lz1/X;->e(Lz1/X;JJLD1/p;LD1/n;LD1/f;JLK1/i;IJI)Lz1/X;

    .line 751
    .line 752
    .line 753
    move-result-object v4

    .line 754
    move-object/from16 v8, p1

    .line 755
    .line 756
    move-wide/from16 v15, p13

    .line 757
    .line 758
    invoke-virtual {v3, v0, v1}, Lz0/q;->f(J)Z

    .line 759
    .line 760
    .line 761
    move-result v9

    .line 762
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 763
    .line 764
    .line 765
    move-result-object v2

    .line 766
    if-nez v9, :cond_43

    .line 767
    .line 768
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 769
    .line 770
    if-ne v2, v9, :cond_44

    .line 771
    .line 772
    :cond_43
    new-instance v2, Lq0/f1;

    .line 773
    .line 774
    invoke-direct {v2, v0, v1}, Lq0/f1;-><init>(J)V

    .line 775
    .line 776
    .line 777
    invoke-virtual {v3, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 778
    .line 779
    .line 780
    :cond_44
    check-cast v2, LV0/C;

    .line 781
    .line 782
    and-int/lit8 v0, v7, 0x7e

    .line 783
    .line 784
    shr-int/lit8 v1, v18, 0x6

    .line 785
    .line 786
    and-int/lit16 v1, v1, 0x1c00

    .line 787
    .line 788
    or-int/2addr v0, v1

    .line 789
    shl-int/lit8 v1, v18, 0x9

    .line 790
    .line 791
    const v7, 0xe000

    .line 792
    .line 793
    .line 794
    and-int/2addr v7, v1

    .line 795
    or-int/2addr v0, v7

    .line 796
    const/high16 v7, 0x70000

    .line 797
    .line 798
    and-int/2addr v7, v1

    .line 799
    or-int/2addr v0, v7

    .line 800
    const/high16 v7, 0x380000

    .line 801
    .line 802
    and-int/2addr v7, v1

    .line 803
    or-int/2addr v0, v7

    .line 804
    const/high16 v7, 0x1c00000

    .line 805
    .line 806
    and-int/2addr v1, v7

    .line 807
    or-int/2addr v0, v1

    .line 808
    const/16 v1, 0x200

    .line 809
    .line 810
    move-object/from16 p1, p0

    .line 811
    .line 812
    move-object/from16 p2, p16

    .line 813
    .line 814
    move/from16 p11, v0

    .line 815
    .line 816
    move/from16 p12, v1

    .line 817
    .line 818
    move-object/from16 p9, v2

    .line 819
    .line 820
    move-object/from16 p10, v3

    .line 821
    .line 822
    move-object/from16 p3, v4

    .line 823
    .line 824
    move/from16 p6, v5

    .line 825
    .line 826
    move/from16 p5, v6

    .line 827
    .line 828
    move/from16 p7, v14

    .line 829
    .line 830
    move/from16 p8, v21

    .line 831
    .line 832
    move-object/from16 p4, v32

    .line 833
    .line 834
    invoke-static/range {p1 .. p12}, Lb0/S;->b(Ljava/lang/String;LO0/i;Lz1/X;Loi/l;IZIILV0/C;Lz0/n;II)V

    .line 835
    .line 836
    .line 837
    move-object/from16 v1, p2

    .line 838
    .line 839
    move-object/from16 v0, p10

    .line 840
    .line 841
    move-object v2, v1

    .line 842
    move-wide/from16 v3, v22

    .line 843
    .line 844
    move-wide/from16 v35, v12

    .line 845
    .line 846
    move v12, v5

    .line 847
    move v13, v14

    .line 848
    move/from16 v14, v21

    .line 849
    .line 850
    move-wide/from16 v37, v10

    .line 851
    .line 852
    move v11, v6

    .line 853
    move-wide/from16 v5, v37

    .line 854
    .line 855
    move-wide v9, v15

    .line 856
    move-object/from16 v15, v32

    .line 857
    .line 858
    move-object/from16 v16, v8

    .line 859
    .line 860
    move-wide/from16 v7, v35

    .line 861
    .line 862
    goto :goto_2f

    .line 863
    :cond_45
    move-object v0, v3

    .line 864
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 865
    .line 866
    .line 867
    move-object/from16 v2, p1

    .line 868
    .line 869
    move-wide/from16 v3, p2

    .line 870
    .line 871
    move/from16 v13, p12

    .line 872
    .line 873
    move-object/from16 v16, p15

    .line 874
    .line 875
    move v12, v5

    .line 876
    move-wide v5, v10

    .line 877
    move-wide v7, v14

    .line 878
    move-wide/from16 v9, p8

    .line 879
    .line 880
    move/from16 v11, p10

    .line 881
    .line 882
    move/from16 v14, p13

    .line 883
    .line 884
    move-object/from16 v15, p14

    .line 885
    .line 886
    :goto_2f
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 887
    .line 888
    .line 889
    move-result-object v0

    .line 890
    if-eqz v0, :cond_46

    .line 891
    .line 892
    move-object v1, v0

    .line 893
    new-instance v0, Lq0/e1;

    .line 894
    .line 895
    move/from16 v17, p17

    .line 896
    .line 897
    move/from16 v18, p18

    .line 898
    .line 899
    move/from16 v19, p19

    .line 900
    .line 901
    move-object/from16 v34, v1

    .line 902
    .line 903
    move-object/from16 v1, p0

    .line 904
    .line 905
    invoke-direct/range {v0 .. v19}, Lq0/e1;-><init>(Ljava/lang/String;LO0/i$a;JJJJIZIILoi/l;Lz1/X;III)V

    .line 906
    .line 907
    .line 908
    move-object/from16 v1, v34

    .line 909
    .line 910
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    .line 911
    .line 912
    :cond_46
    return-void
.end method

.method public static final c(LO0/i$a;JJJJIZILoi/l;Lz1/X;Lz0/n;I)V
    .locals 34
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const v0, -0x15d2a760

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p14

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const v1, 0x36db6db0

    .line 11
    .line 12
    .line 13
    or-int v1, p15, v1

    .line 14
    .line 15
    const v2, 0x12492493

    .line 16
    .line 17
    .line 18
    and-int/2addr v2, v1

    .line 19
    const v3, 0x12492492

    .line 20
    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    if-ne v2, v3, :cond_0

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v2, v4

    .line 28
    :goto_0
    and-int/2addr v1, v4

    .line 29
    invoke-virtual {v0, v1, v2}, Lz0/q;->s(IZ)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_4

    .line 34
    .line 35
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 36
    .line 37
    .line 38
    and-int/lit8 v1, p15, 0x1

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 50
    .line 51
    .line 52
    move-object/from16 v2, p0

    .line 53
    .line 54
    move-wide/from16 v3, p1

    .line 55
    .line 56
    move-wide/from16 v5, p3

    .line 57
    .line 58
    move-wide/from16 v7, p5

    .line 59
    .line 60
    move-wide/from16 v9, p7

    .line 61
    .line 62
    move/from16 v11, p9

    .line 63
    .line 64
    move/from16 v12, p10

    .line 65
    .line 66
    move/from16 v13, p11

    .line 67
    .line 68
    move-object/from16 v15, p12

    .line 69
    .line 70
    move-object/from16 v16, p13

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    :goto_1
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 74
    .line 75
    sget-wide v2, LV0/y;->i:J

    .line 76
    .line 77
    sget-wide v5, LO1/p;->c:J

    .line 78
    .line 79
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 84
    .line 85
    if-ne v7, v8, :cond_3

    .line 86
    .line 87
    new-instance v7, Lcom/apple/android/music/data/emoji/db/dao/d;

    .line 88
    .line 89
    const/4 v8, 0x4

    .line 90
    invoke-direct {v7, v8}, Lcom/apple/android/music/data/emoji/db/dao/d;-><init>(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    check-cast v7, Loi/l;

    .line 97
    .line 98
    sget-object v8, Lq0/g1;->a:Lz0/T;

    .line 99
    .line 100
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    check-cast v8, Lz1/X;

    .line 105
    .line 106
    const v9, 0x7fffffff

    .line 107
    .line 108
    .line 109
    move v11, v4

    .line 110
    move v12, v11

    .line 111
    move-object v15, v7

    .line 112
    move-object/from16 v16, v8

    .line 113
    .line 114
    move v13, v9

    .line 115
    move-wide v3, v2

    .line 116
    move-wide v7, v5

    .line 117
    move-wide v9, v7

    .line 118
    move-object v2, v1

    .line 119
    :goto_2
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 120
    .line 121
    .line 122
    const/16 v20, 0x0

    .line 123
    .line 124
    const/4 v14, 0x1

    .line 125
    const-string v1, "Next"

    .line 126
    .line 127
    const v18, 0x36db6db6

    .line 128
    .line 129
    .line 130
    const v19, 0x36db6

    .line 131
    .line 132
    .line 133
    move-object/from16 v17, v0

    .line 134
    .line 135
    invoke-static/range {v1 .. v20}, Lq0/g1;->b(Ljava/lang/String;LO0/i$a;JJJJIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 136
    .line 137
    .line 138
    move-object/from16 v19, v2

    .line 139
    .line 140
    move-wide/from16 v20, v3

    .line 141
    .line 142
    move-wide/from16 v22, v5

    .line 143
    .line 144
    move-wide/from16 v24, v7

    .line 145
    .line 146
    move-wide/from16 v26, v9

    .line 147
    .line 148
    move/from16 v28, v11

    .line 149
    .line 150
    move/from16 v29, v12

    .line 151
    .line 152
    move/from16 v30, v13

    .line 153
    .line 154
    move-object/from16 v31, v15

    .line 155
    .line 156
    move-object/from16 v32, v16

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_4
    move-object/from16 v17, v0

    .line 160
    .line 161
    invoke-virtual/range {v17 .. v17}, Lz0/q;->I()V

    .line 162
    .line 163
    .line 164
    move-object/from16 v19, p0

    .line 165
    .line 166
    move-wide/from16 v20, p1

    .line 167
    .line 168
    move-wide/from16 v22, p3

    .line 169
    .line 170
    move-wide/from16 v24, p5

    .line 171
    .line 172
    move-wide/from16 v26, p7

    .line 173
    .line 174
    move/from16 v28, p9

    .line 175
    .line 176
    move/from16 v29, p10

    .line 177
    .line 178
    move/from16 v30, p11

    .line 179
    .line 180
    move-object/from16 v31, p12

    .line 181
    .line 182
    move-object/from16 v32, p13

    .line 183
    .line 184
    :goto_3
    invoke-virtual/range {v17 .. v17}, Lz0/q;->a0()Lz0/S0;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    if-eqz v0, :cond_5

    .line 189
    .line 190
    new-instance v18, Lq0/d1;

    .line 191
    .line 192
    move/from16 v33, p15

    .line 193
    .line 194
    invoke-direct/range {v18 .. v33}, Lq0/d1;-><init>(LO0/i$a;JJJJIZILoi/l;Lz1/X;I)V

    .line 195
    .line 196
    .line 197
    move-object/from16 v1, v18

    .line 198
    .line 199
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 200
    .line 201
    :cond_5
    return-void
.end method
