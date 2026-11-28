.class public final LF/F;
.super LF/s;
.source "MusicApp"


# instance fields
.field public e:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, LF/s;-><init>()V

    .line 2
    .line 3
    .line 4
    if-ltz p1, :cond_0

    .line 5
    .line 6
    invoke-static {p1}, LF/W;->e(I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0, p1}, LF/F;->c(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const-string p0, "Capacity must be a positive value."

    .line 15
    .line 16
    invoke-static {p0}, LE/a;->l(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    throw p0
.end method


# virtual methods
.method public final b(I)I
    .locals 9

    .line 1
    iget v0, p0, LF/s;->c:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    iget-object v2, p0, LF/s;->a:[J

    .line 6
    .line 7
    shr-int/lit8 v3, p1, 0x3

    .line 8
    .line 9
    and-int/lit8 v4, p1, 0x7

    .line 10
    .line 11
    shl-int/lit8 v4, v4, 0x3

    .line 12
    .line 13
    aget-wide v5, v2, v3

    .line 14
    .line 15
    ushr-long/2addr v5, v4

    .line 16
    add-int/lit8 v3, v3, 0x1

    .line 17
    .line 18
    aget-wide v2, v2, v3

    .line 19
    .line 20
    rsub-int/lit8 v7, v4, 0x40

    .line 21
    .line 22
    shl-long/2addr v2, v7

    .line 23
    int-to-long v7, v4

    .line 24
    neg-long v7, v7

    .line 25
    const/16 v4, 0x3f

    .line 26
    .line 27
    shr-long/2addr v7, v4

    .line 28
    and-long/2addr v2, v7

    .line 29
    or-long/2addr v2, v5

    .line 30
    not-long v4, v2

    .line 31
    const/4 v6, 0x7

    .line 32
    shl-long/2addr v4, v6

    .line 33
    and-long/2addr v2, v4

    .line 34
    const-wide v4, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long/2addr v2, v4

    .line 40
    const-wide/16 v4, 0x0

    .line 41
    .line 42
    cmp-long v4, v2, v4

    .line 43
    .line 44
    if-eqz v4, :cond_0

    .line 45
    .line 46
    invoke-static {v2, v3}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    shr-int/lit8 p0, p0, 0x3

    .line 51
    .line 52
    add-int/2addr p1, p0

    .line 53
    and-int p0, p1, v0

    .line 54
    .line 55
    return p0

    .line 56
    :cond_0
    add-int/lit8 v1, v1, 0x8

    .line 57
    .line 58
    add-int/2addr p1, v1

    .line 59
    and-int/2addr p1, v0

    .line 60
    goto :goto_0
.end method

.method public final c(I)V
    .locals 9

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, LF/W;->d(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x7

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    iput p1, p0, LF/s;->c:I

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    sget-object v0, LF/W;->a:[J

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    add-int/lit8 v0, p1, 0xf

    .line 22
    .line 23
    and-int/lit8 v0, v0, -0x8

    .line 24
    .line 25
    shr-int/lit8 v0, v0, 0x3

    .line 26
    .line 27
    new-array v0, v0, [J

    .line 28
    .line 29
    const-wide v1, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1, v2}, Lla/f0;->x([JJ)V

    .line 35
    .line 36
    .line 37
    :goto_1
    iput-object v0, p0, LF/s;->a:[J

    .line 38
    .line 39
    shr-int/lit8 v1, p1, 0x3

    .line 40
    .line 41
    and-int/lit8 v2, p1, 0x7

    .line 42
    .line 43
    shl-int/lit8 v2, v2, 0x3

    .line 44
    .line 45
    aget-wide v3, v0, v1

    .line 46
    .line 47
    const-wide/16 v5, 0xff

    .line 48
    .line 49
    shl-long/2addr v5, v2

    .line 50
    not-long v7, v5

    .line 51
    and-long v2, v3, v7

    .line 52
    .line 53
    or-long/2addr v2, v5

    .line 54
    aput-wide v2, v0, v1

    .line 55
    .line 56
    iget v0, p0, LF/s;->c:I

    .line 57
    .line 58
    invoke-static {v0}, LF/W;->a(I)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    iget v1, p0, LF/s;->d:I

    .line 63
    .line 64
    sub-int/2addr v0, v1

    .line 65
    iput v0, p0, LF/F;->e:I

    .line 66
    .line 67
    new-array p1, p1, [J

    .line 68
    .line 69
    iput-object p1, p0, LF/s;->b:[J

    .line 70
    .line 71
    return-void
.end method

.method public final d(J)V
    .locals 38

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->hashCode(J)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, -0x3361d2af    # -8.293031E7f

    .line 8
    .line 9
    .line 10
    mul-int/2addr v1, v2

    .line 11
    shl-int/lit8 v3, v1, 0x10

    .line 12
    .line 13
    xor-int/2addr v1, v3

    .line 14
    ushr-int/lit8 v3, v1, 0x7

    .line 15
    .line 16
    and-int/lit8 v1, v1, 0x7f

    .line 17
    .line 18
    iget v4, v0, LF/s;->c:I

    .line 19
    .line 20
    and-int v5, v3, v4

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    :goto_0
    iget-object v8, v0, LF/s;->a:[J

    .line 24
    .line 25
    shr-int/lit8 v9, v5, 0x3

    .line 26
    .line 27
    and-int/lit8 v10, v5, 0x7

    .line 28
    .line 29
    shl-int/lit8 v10, v10, 0x3

    .line 30
    .line 31
    aget-wide v11, v8, v9

    .line 32
    .line 33
    ushr-long/2addr v11, v10

    .line 34
    const/4 v13, 0x1

    .line 35
    add-int/2addr v9, v13

    .line 36
    aget-wide v8, v8, v9

    .line 37
    .line 38
    rsub-int/lit8 v14, v10, 0x40

    .line 39
    .line 40
    shl-long/2addr v8, v14

    .line 41
    int-to-long v14, v10

    .line 42
    neg-long v14, v14

    .line 43
    const/16 v10, 0x3f

    .line 44
    .line 45
    shr-long/2addr v14, v10

    .line 46
    and-long/2addr v8, v14

    .line 47
    or-long/2addr v8, v11

    .line 48
    int-to-long v10, v1

    .line 49
    const-wide v14, 0x101010101010101L

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    mul-long v16, v10, v14

    .line 55
    .line 56
    move/from16 v18, v7

    .line 57
    .line 58
    const/4 v12, 0x0

    .line 59
    xor-long v6, v8, v16

    .line 60
    .line 61
    sub-long v14, v6, v14

    .line 62
    .line 63
    not-long v6, v6

    .line 64
    and-long/2addr v6, v14

    .line 65
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    and-long/2addr v6, v14

    .line 71
    :goto_1
    const-wide/16 v16, 0x0

    .line 72
    .line 73
    cmp-long v19, v6, v16

    .line 74
    .line 75
    if-eqz v19, :cond_1

    .line 76
    .line 77
    invoke-static {v6, v7}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 78
    .line 79
    .line 80
    move-result v16

    .line 81
    shr-int/lit8 v16, v16, 0x3

    .line 82
    .line 83
    add-int v16, v5, v16

    .line 84
    .line 85
    and-int v16, v16, v4

    .line 86
    .line 87
    move/from16 v19, v2

    .line 88
    .line 89
    iget-object v2, v0, LF/s;->b:[J

    .line 90
    .line 91
    aget-wide v20, v2, v16

    .line 92
    .line 93
    cmp-long v2, v20, p1

    .line 94
    .line 95
    if-nez v2, :cond_0

    .line 96
    .line 97
    goto/16 :goto_d

    .line 98
    .line 99
    :cond_0
    const-wide/16 v16, 0x1

    .line 100
    .line 101
    sub-long v16, v6, v16

    .line 102
    .line 103
    and-long v6, v6, v16

    .line 104
    .line 105
    move/from16 v2, v19

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_1
    move/from16 v19, v2

    .line 109
    .line 110
    not-long v6, v8

    .line 111
    const/4 v2, 0x6

    .line 112
    shl-long/2addr v6, v2

    .line 113
    and-long/2addr v6, v8

    .line 114
    and-long/2addr v6, v14

    .line 115
    cmp-long v2, v6, v16

    .line 116
    .line 117
    const/16 v6, 0x8

    .line 118
    .line 119
    if-eqz v2, :cond_f

    .line 120
    .line 121
    invoke-virtual {v0, v3}, LF/F;->b(I)I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    iget v2, v0, LF/F;->e:I

    .line 126
    .line 127
    const-wide/16 v20, 0xff

    .line 128
    .line 129
    if-nez v2, :cond_2

    .line 130
    .line 131
    iget-object v2, v0, LF/s;->a:[J

    .line 132
    .line 133
    shr-int/lit8 v5, v1, 0x3

    .line 134
    .line 135
    aget-wide v22, v2, v5

    .line 136
    .line 137
    and-int/lit8 v2, v1, 0x7

    .line 138
    .line 139
    shl-int/lit8 v2, v2, 0x3

    .line 140
    .line 141
    shr-long v22, v22, v2

    .line 142
    .line 143
    and-long v22, v22, v20

    .line 144
    .line 145
    const-wide/16 v24, 0xfe

    .line 146
    .line 147
    cmp-long v2, v22, v24

    .line 148
    .line 149
    if-nez v2, :cond_3

    .line 150
    .line 151
    :cond_2
    move-wide/from16 v26, v10

    .line 152
    .line 153
    move/from16 v23, v12

    .line 154
    .line 155
    move/from16 v35, v13

    .line 156
    .line 157
    const/16 v18, 0x7

    .line 158
    .line 159
    const-wide/16 v28, 0x80

    .line 160
    .line 161
    goto/16 :goto_b

    .line 162
    .line 163
    :cond_3
    iget v1, v0, LF/s;->c:I

    .line 164
    .line 165
    if-le v1, v6, :cond_b

    .line 166
    .line 167
    iget v2, v0, LF/s;->d:I

    .line 168
    .line 169
    const/4 v9, 0x7

    .line 170
    int-to-long v4, v2

    .line 171
    const-wide/16 v22, 0x20

    .line 172
    .line 173
    mul-long v4, v4, v22

    .line 174
    .line 175
    int-to-long v1, v1

    .line 176
    const-wide/16 v22, 0x19

    .line 177
    .line 178
    mul-long v1, v1, v22

    .line 179
    .line 180
    invoke-static {v4, v5, v1, v2}, Ljava/lang/Long;->compareUnsigned(JJ)I

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-gtz v1, :cond_a

    .line 185
    .line 186
    iget-object v1, v0, LF/s;->a:[J

    .line 187
    .line 188
    iget v2, v0, LF/s;->c:I

    .line 189
    .line 190
    iget-object v4, v0, LF/s;->b:[J

    .line 191
    .line 192
    add-int/lit8 v5, v2, 0x7

    .line 193
    .line 194
    shr-int/lit8 v5, v5, 0x3

    .line 195
    .line 196
    move/from16 v22, v6

    .line 197
    .line 198
    move v6, v12

    .line 199
    :goto_2
    if-ge v6, v5, :cond_4

    .line 200
    .line 201
    aget-wide v26, v1, v6

    .line 202
    .line 203
    const-wide/16 v28, 0x80

    .line 204
    .line 205
    and-long v7, v26, v14

    .line 206
    .line 207
    move-wide/from16 v26, v10

    .line 208
    .line 209
    move v11, v9

    .line 210
    not-long v9, v7

    .line 211
    ushr-long/2addr v7, v11

    .line 212
    add-long/2addr v9, v7

    .line 213
    const-wide v7, -0x101010101010102L

    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    and-long/2addr v7, v9

    .line 219
    aput-wide v7, v1, v6

    .line 220
    .line 221
    add-int/lit8 v6, v6, 0x1

    .line 222
    .line 223
    move v9, v11

    .line 224
    move-wide/from16 v10, v26

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_4
    move-wide/from16 v26, v10

    .line 228
    .line 229
    const-wide/16 v28, 0x80

    .line 230
    .line 231
    move v11, v9

    .line 232
    invoke-static {v1}, Lbi/n;->U([J)I

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    add-int/lit8 v6, v5, -0x1

    .line 237
    .line 238
    aget-wide v7, v1, v6

    .line 239
    .line 240
    const-wide v9, 0xffffffffffffffL

    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    and-long/2addr v7, v9

    .line 246
    const-wide/high16 v14, -0x100000000000000L

    .line 247
    .line 248
    or-long/2addr v7, v14

    .line 249
    aput-wide v7, v1, v6

    .line 250
    .line 251
    aget-wide v6, v1, v12

    .line 252
    .line 253
    aput-wide v6, v1, v5

    .line 254
    .line 255
    move v5, v12

    .line 256
    :goto_3
    if-eq v5, v2, :cond_9

    .line 257
    .line 258
    shr-int/lit8 v6, v5, 0x3

    .line 259
    .line 260
    aget-wide v7, v1, v6

    .line 261
    .line 262
    and-int/lit8 v14, v5, 0x7

    .line 263
    .line 264
    shl-int/lit8 v14, v14, 0x3

    .line 265
    .line 266
    shr-long/2addr v7, v14

    .line 267
    and-long v7, v7, v20

    .line 268
    .line 269
    cmp-long v15, v7, v28

    .line 270
    .line 271
    if-nez v15, :cond_5

    .line 272
    .line 273
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 274
    .line 275
    goto :goto_3

    .line 276
    :cond_5
    cmp-long v7, v7, v24

    .line 277
    .line 278
    if-eqz v7, :cond_6

    .line 279
    .line 280
    goto :goto_4

    .line 281
    :cond_6
    aget-wide v7, v4, v5

    .line 282
    .line 283
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 284
    .line 285
    .line 286
    move-result v7

    .line 287
    mul-int v7, v7, v19

    .line 288
    .line 289
    shl-int/lit8 v8, v7, 0x10

    .line 290
    .line 291
    xor-int/2addr v7, v8

    .line 292
    ushr-int/lit8 v8, v7, 0x7

    .line 293
    .line 294
    invoke-virtual {v0, v8}, LF/F;->b(I)I

    .line 295
    .line 296
    .line 297
    move-result v15

    .line 298
    and-int/2addr v8, v2

    .line 299
    sub-int v18, v15, v8

    .line 300
    .line 301
    and-int v18, v18, v2

    .line 302
    .line 303
    move-wide/from16 v30, v9

    .line 304
    .line 305
    div-int/lit8 v9, v18, 0x8

    .line 306
    .line 307
    sub-int v8, v5, v8

    .line 308
    .line 309
    and-int/2addr v8, v2

    .line 310
    div-int/lit8 v8, v8, 0x8

    .line 311
    .line 312
    const-wide/high16 v32, -0x8000000000000000L

    .line 313
    .line 314
    if-ne v9, v8, :cond_7

    .line 315
    .line 316
    and-int/lit8 v7, v7, 0x7f

    .line 317
    .line 318
    int-to-long v7, v7

    .line 319
    aget-wide v9, v1, v6

    .line 320
    .line 321
    move/from16 v18, v11

    .line 322
    .line 323
    move/from16 v23, v12

    .line 324
    .line 325
    shl-long v11, v20, v14

    .line 326
    .line 327
    not-long v11, v11

    .line 328
    and-long/2addr v9, v11

    .line 329
    shl-long/2addr v7, v14

    .line 330
    or-long/2addr v7, v9

    .line 331
    aput-wide v7, v1, v6

    .line 332
    .line 333
    array-length v6, v1

    .line 334
    sub-int/2addr v6, v13

    .line 335
    aget-wide v7, v1, v23

    .line 336
    .line 337
    and-long v7, v7, v30

    .line 338
    .line 339
    or-long v7, v7, v32

    .line 340
    .line 341
    aput-wide v7, v1, v6

    .line 342
    .line 343
    add-int/lit8 v5, v5, 0x1

    .line 344
    .line 345
    move/from16 v11, v18

    .line 346
    .line 347
    move/from16 v12, v23

    .line 348
    .line 349
    move-wide/from16 v9, v30

    .line 350
    .line 351
    goto :goto_3

    .line 352
    :cond_7
    move/from16 v18, v11

    .line 353
    .line 354
    move/from16 v23, v12

    .line 355
    .line 356
    shr-int/lit8 v8, v15, 0x3

    .line 357
    .line 358
    aget-wide v9, v1, v8

    .line 359
    .line 360
    and-int/lit8 v11, v15, 0x7

    .line 361
    .line 362
    shl-int/lit8 v11, v11, 0x3

    .line 363
    .line 364
    shr-long v34, v9, v11

    .line 365
    .line 366
    and-long v34, v34, v20

    .line 367
    .line 368
    cmp-long v12, v34, v28

    .line 369
    .line 370
    if-nez v12, :cond_8

    .line 371
    .line 372
    and-int/lit8 v7, v7, 0x7f

    .line 373
    .line 374
    move v12, v13

    .line 375
    move/from16 v34, v14

    .line 376
    .line 377
    int-to-long v13, v7

    .line 378
    move/from16 v35, v12

    .line 379
    .line 380
    move-wide/from16 v36, v13

    .line 381
    .line 382
    shl-long v12, v20, v11

    .line 383
    .line 384
    not-long v12, v12

    .line 385
    and-long/2addr v9, v12

    .line 386
    shl-long v11, v36, v11

    .line 387
    .line 388
    or-long/2addr v9, v11

    .line 389
    aput-wide v9, v1, v8

    .line 390
    .line 391
    aget-wide v7, v1, v6

    .line 392
    .line 393
    shl-long v9, v20, v34

    .line 394
    .line 395
    not-long v9, v9

    .line 396
    and-long/2addr v7, v9

    .line 397
    shl-long v9, v28, v34

    .line 398
    .line 399
    or-long/2addr v7, v9

    .line 400
    aput-wide v7, v1, v6

    .line 401
    .line 402
    aget-wide v6, v4, v5

    .line 403
    .line 404
    aput-wide v6, v4, v15

    .line 405
    .line 406
    aput-wide v16, v4, v5

    .line 407
    .line 408
    goto :goto_5

    .line 409
    :cond_8
    move/from16 v35, v13

    .line 410
    .line 411
    and-int/lit8 v6, v7, 0x7f

    .line 412
    .line 413
    int-to-long v6, v6

    .line 414
    shl-long v12, v20, v11

    .line 415
    .line 416
    not-long v12, v12

    .line 417
    and-long/2addr v9, v12

    .line 418
    shl-long/2addr v6, v11

    .line 419
    or-long/2addr v6, v9

    .line 420
    aput-wide v6, v1, v8

    .line 421
    .line 422
    aget-wide v6, v4, v15

    .line 423
    .line 424
    aget-wide v8, v4, v5

    .line 425
    .line 426
    aput-wide v8, v4, v15

    .line 427
    .line 428
    aput-wide v6, v4, v5

    .line 429
    .line 430
    add-int/lit8 v5, v5, -0x1

    .line 431
    .line 432
    :goto_5
    array-length v6, v1

    .line 433
    add-int/lit8 v6, v6, -0x1

    .line 434
    .line 435
    aget-wide v7, v1, v23

    .line 436
    .line 437
    and-long v7, v7, v30

    .line 438
    .line 439
    or-long v7, v7, v32

    .line 440
    .line 441
    aput-wide v7, v1, v6

    .line 442
    .line 443
    add-int/lit8 v5, v5, 0x1

    .line 444
    .line 445
    move/from16 v11, v18

    .line 446
    .line 447
    move/from16 v12, v23

    .line 448
    .line 449
    move-wide/from16 v9, v30

    .line 450
    .line 451
    move/from16 v13, v35

    .line 452
    .line 453
    goto/16 :goto_3

    .line 454
    .line 455
    :cond_9
    move/from16 v18, v11

    .line 456
    .line 457
    move/from16 v23, v12

    .line 458
    .line 459
    move/from16 v35, v13

    .line 460
    .line 461
    iget v1, v0, LF/s;->c:I

    .line 462
    .line 463
    invoke-static {v1}, LF/W;->a(I)I

    .line 464
    .line 465
    .line 466
    move-result v1

    .line 467
    iget v2, v0, LF/s;->d:I

    .line 468
    .line 469
    sub-int/2addr v1, v2

    .line 470
    iput v1, v0, LF/F;->e:I

    .line 471
    .line 472
    goto/16 :goto_a

    .line 473
    .line 474
    :cond_a
    move/from16 v18, v9

    .line 475
    .line 476
    :goto_6
    move-wide/from16 v26, v10

    .line 477
    .line 478
    move/from16 v23, v12

    .line 479
    .line 480
    move/from16 v35, v13

    .line 481
    .line 482
    const-wide/16 v28, 0x80

    .line 483
    .line 484
    goto :goto_7

    .line 485
    :cond_b
    const/16 v18, 0x7

    .line 486
    .line 487
    goto :goto_6

    .line 488
    :goto_7
    iget v1, v0, LF/s;->c:I

    .line 489
    .line 490
    invoke-static {v1}, LF/W;->c(I)I

    .line 491
    .line 492
    .line 493
    move-result v1

    .line 494
    iget-object v2, v0, LF/s;->a:[J

    .line 495
    .line 496
    iget-object v4, v0, LF/s;->b:[J

    .line 497
    .line 498
    iget v5, v0, LF/s;->c:I

    .line 499
    .line 500
    invoke-virtual {v0, v1}, LF/F;->c(I)V

    .line 501
    .line 502
    .line 503
    iget-object v1, v0, LF/s;->a:[J

    .line 504
    .line 505
    iget-object v6, v0, LF/s;->b:[J

    .line 506
    .line 507
    iget v7, v0, LF/s;->c:I

    .line 508
    .line 509
    move/from16 v8, v23

    .line 510
    .line 511
    :goto_8
    if-ge v8, v5, :cond_d

    .line 512
    .line 513
    shr-int/lit8 v9, v8, 0x3

    .line 514
    .line 515
    aget-wide v9, v2, v9

    .line 516
    .line 517
    and-int/lit8 v11, v8, 0x7

    .line 518
    .line 519
    shl-int/lit8 v11, v11, 0x3

    .line 520
    .line 521
    shr-long/2addr v9, v11

    .line 522
    and-long v9, v9, v20

    .line 523
    .line 524
    cmp-long v9, v9, v28

    .line 525
    .line 526
    if-gez v9, :cond_c

    .line 527
    .line 528
    aget-wide v9, v4, v8

    .line 529
    .line 530
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 531
    .line 532
    .line 533
    move-result v11

    .line 534
    mul-int v11, v11, v19

    .line 535
    .line 536
    shl-int/lit8 v12, v11, 0x10

    .line 537
    .line 538
    xor-int/2addr v11, v12

    .line 539
    ushr-int/lit8 v12, v11, 0x7

    .line 540
    .line 541
    invoke-virtual {v0, v12}, LF/F;->b(I)I

    .line 542
    .line 543
    .line 544
    move-result v12

    .line 545
    and-int/lit8 v11, v11, 0x7f

    .line 546
    .line 547
    int-to-long v13, v11

    .line 548
    shr-int/lit8 v11, v12, 0x3

    .line 549
    .line 550
    and-int/lit8 v15, v12, 0x7

    .line 551
    .line 552
    shl-int/lit8 v15, v15, 0x3

    .line 553
    .line 554
    aget-wide v16, v1, v11

    .line 555
    .line 556
    move-object/from16 v24, v1

    .line 557
    .line 558
    move-object/from16 v22, v2

    .line 559
    .line 560
    shl-long v1, v20, v15

    .line 561
    .line 562
    not-long v1, v1

    .line 563
    and-long v1, v16, v1

    .line 564
    .line 565
    shl-long/2addr v13, v15

    .line 566
    or-long/2addr v1, v13

    .line 567
    aput-wide v1, v24, v11

    .line 568
    .line 569
    add-int/lit8 v11, v12, -0x7

    .line 570
    .line 571
    and-int/2addr v11, v7

    .line 572
    and-int/lit8 v13, v7, 0x7

    .line 573
    .line 574
    add-int/2addr v11, v13

    .line 575
    shr-int/lit8 v11, v11, 0x3

    .line 576
    .line 577
    aput-wide v1, v24, v11

    .line 578
    .line 579
    aput-wide v9, v6, v12

    .line 580
    .line 581
    goto :goto_9

    .line 582
    :cond_c
    move-object/from16 v24, v1

    .line 583
    .line 584
    move-object/from16 v22, v2

    .line 585
    .line 586
    :goto_9
    add-int/lit8 v8, v8, 0x1

    .line 587
    .line 588
    move-object/from16 v2, v22

    .line 589
    .line 590
    move-object/from16 v1, v24

    .line 591
    .line 592
    goto :goto_8

    .line 593
    :cond_d
    :goto_a
    invoke-virtual {v0, v3}, LF/F;->b(I)I

    .line 594
    .line 595
    .line 596
    move-result v1

    .line 597
    :goto_b
    move/from16 v16, v1

    .line 598
    .line 599
    iget v1, v0, LF/s;->d:I

    .line 600
    .line 601
    add-int/lit8 v1, v1, 0x1

    .line 602
    .line 603
    iput v1, v0, LF/s;->d:I

    .line 604
    .line 605
    iget v1, v0, LF/F;->e:I

    .line 606
    .line 607
    iget-object v2, v0, LF/s;->a:[J

    .line 608
    .line 609
    shr-int/lit8 v3, v16, 0x3

    .line 610
    .line 611
    aget-wide v4, v2, v3

    .line 612
    .line 613
    and-int/lit8 v6, v16, 0x7

    .line 614
    .line 615
    shl-int/lit8 v6, v6, 0x3

    .line 616
    .line 617
    shr-long v7, v4, v6

    .line 618
    .line 619
    and-long v7, v7, v20

    .line 620
    .line 621
    cmp-long v7, v7, v28

    .line 622
    .line 623
    if-nez v7, :cond_e

    .line 624
    .line 625
    goto :goto_c

    .line 626
    :cond_e
    move/from16 v35, v23

    .line 627
    .line 628
    :goto_c
    sub-int v1, v1, v35

    .line 629
    .line 630
    iput v1, v0, LF/F;->e:I

    .line 631
    .line 632
    iget v1, v0, LF/s;->c:I

    .line 633
    .line 634
    shl-long v7, v20, v6

    .line 635
    .line 636
    not-long v7, v7

    .line 637
    and-long/2addr v4, v7

    .line 638
    shl-long v6, v26, v6

    .line 639
    .line 640
    or-long/2addr v4, v6

    .line 641
    aput-wide v4, v2, v3

    .line 642
    .line 643
    add-int/lit8 v3, v16, -0x7

    .line 644
    .line 645
    and-int/2addr v3, v1

    .line 646
    and-int/lit8 v1, v1, 0x7

    .line 647
    .line 648
    add-int/2addr v3, v1

    .line 649
    shr-int/lit8 v1, v3, 0x3

    .line 650
    .line 651
    aput-wide v4, v2, v1

    .line 652
    .line 653
    :goto_d
    iget-object v0, v0, LF/s;->b:[J

    .line 654
    .line 655
    aput-wide p1, v0, v16

    .line 656
    .line 657
    return-void

    .line 658
    :cond_f
    move/from16 v22, v6

    .line 659
    .line 660
    move/from16 v23, v12

    .line 661
    .line 662
    add-int/lit8 v7, v18, 0x8

    .line 663
    .line 664
    add-int/2addr v5, v7

    .line 665
    and-int/2addr v5, v4

    .line 666
    move/from16 v2, v19

    .line 667
    .line 668
    goto/16 :goto_0
.end method

.method public final e(J)V
    .locals 13

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->hashCode(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, -0x3361d2af    # -8.293031E7f

    .line 6
    .line 7
    .line 8
    mul-int/2addr v0, v1

    .line 9
    shl-int/lit8 v1, v0, 0x10

    .line 10
    .line 11
    xor-int/2addr v0, v1

    .line 12
    and-int/lit8 v1, v0, 0x7f

    .line 13
    .line 14
    iget v2, p0, LF/s;->c:I

    .line 15
    .line 16
    ushr-int/lit8 v0, v0, 0x7

    .line 17
    .line 18
    and-int/2addr v0, v2

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    iget-object v4, p0, LF/s;->a:[J

    .line 21
    .line 22
    shr-int/lit8 v5, v0, 0x3

    .line 23
    .line 24
    and-int/lit8 v6, v0, 0x7

    .line 25
    .line 26
    shl-int/lit8 v6, v6, 0x3

    .line 27
    .line 28
    aget-wide v7, v4, v5

    .line 29
    .line 30
    ushr-long/2addr v7, v6

    .line 31
    add-int/lit8 v5, v5, 0x1

    .line 32
    .line 33
    aget-wide v4, v4, v5

    .line 34
    .line 35
    rsub-int/lit8 v9, v6, 0x40

    .line 36
    .line 37
    shl-long/2addr v4, v9

    .line 38
    int-to-long v9, v6

    .line 39
    neg-long v9, v9

    .line 40
    const/16 v6, 0x3f

    .line 41
    .line 42
    shr-long/2addr v9, v6

    .line 43
    and-long/2addr v4, v9

    .line 44
    or-long/2addr v4, v7

    .line 45
    int-to-long v6, v1

    .line 46
    const-wide v8, 0x101010101010101L

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    mul-long/2addr v6, v8

    .line 52
    xor-long/2addr v6, v4

    .line 53
    sub-long v8, v6, v8

    .line 54
    .line 55
    not-long v6, v6

    .line 56
    and-long/2addr v6, v8

    .line 57
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    and-long/2addr v6, v8

    .line 63
    :goto_1
    const-wide/16 v10, 0x0

    .line 64
    .line 65
    cmp-long v12, v6, v10

    .line 66
    .line 67
    if-eqz v12, :cond_1

    .line 68
    .line 69
    invoke-static {v6, v7}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    shr-int/lit8 v10, v10, 0x3

    .line 74
    .line 75
    add-int/2addr v10, v0

    .line 76
    and-int/2addr v10, v2

    .line 77
    iget-object v11, p0, LF/s;->b:[J

    .line 78
    .line 79
    aget-wide v11, v11, v10

    .line 80
    .line 81
    cmp-long v11, v11, p1

    .line 82
    .line 83
    if-nez v11, :cond_0

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_0
    const-wide/16 v10, 0x1

    .line 87
    .line 88
    sub-long v10, v6, v10

    .line 89
    .line 90
    and-long/2addr v6, v10

    .line 91
    goto :goto_1

    .line 92
    :cond_1
    not-long v6, v4

    .line 93
    const/4 v12, 0x6

    .line 94
    shl-long/2addr v6, v12

    .line 95
    and-long/2addr v4, v6

    .line 96
    and-long/2addr v4, v8

    .line 97
    cmp-long v4, v4, v10

    .line 98
    .line 99
    if-eqz v4, :cond_3

    .line 100
    .line 101
    const/4 v10, -0x1

    .line 102
    :goto_2
    if-ltz v10, :cond_2

    .line 103
    .line 104
    iget p1, p0, LF/s;->d:I

    .line 105
    .line 106
    add-int/lit8 p1, p1, -0x1

    .line 107
    .line 108
    iput p1, p0, LF/s;->d:I

    .line 109
    .line 110
    iget-object p1, p0, LF/s;->a:[J

    .line 111
    .line 112
    iget p0, p0, LF/s;->c:I

    .line 113
    .line 114
    shr-int/lit8 p2, v10, 0x3

    .line 115
    .line 116
    and-int/lit8 v0, v10, 0x7

    .line 117
    .line 118
    shl-int/lit8 v0, v0, 0x3

    .line 119
    .line 120
    aget-wide v1, p1, p2

    .line 121
    .line 122
    const-wide/16 v3, 0xff

    .line 123
    .line 124
    shl-long/2addr v3, v0

    .line 125
    not-long v3, v3

    .line 126
    and-long/2addr v1, v3

    .line 127
    const-wide/16 v3, 0xfe

    .line 128
    .line 129
    shl-long/2addr v3, v0

    .line 130
    or-long v0, v1, v3

    .line 131
    .line 132
    aput-wide v0, p1, p2

    .line 133
    .line 134
    add-int/lit8 v10, v10, -0x7

    .line 135
    .line 136
    and-int p2, v10, p0

    .line 137
    .line 138
    and-int/lit8 p0, p0, 0x7

    .line 139
    .line 140
    add-int/2addr p2, p0

    .line 141
    shr-int/lit8 p0, p2, 0x3

    .line 142
    .line 143
    aput-wide v0, p1, p0

    .line 144
    .line 145
    :cond_2
    return-void

    .line 146
    :cond_3
    add-int/lit8 v3, v3, 0x8

    .line 147
    .line 148
    add-int/2addr v0, v3

    .line 149
    and-int/2addr v0, v2

    .line 150
    goto/16 :goto_0
.end method
