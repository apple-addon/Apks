.class public final Lׅ/tj2;
.super Lׅ/cj2;
.source "_"


# static fields
.field public static final Р:Lׅ/tj2;


# instance fields
.field public final transient H:I

.field public final transient K:[Ljava/lang/Object;

.field public final transient y:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/tj2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v3, v2, v1}, Lׅ/tj2;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lׅ/tj2;->Р:Lׅ/tj2;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;[Ljava/lang/Object;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lׅ/cj2;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lׅ/tj2;->y:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p2, p0, Lׅ/tj2;->K:[Ljava/lang/Object;

    .line 8
    .line 9
    iput p3, p0, Lׅ/tj2;->H:I

    .line 10
    .line 11
    return-void
.end method

.method public static B(I[Ljava/lang/Object;Lׅ/e7;)Lׅ/tj2;
    .locals 19

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lׅ/tj2;->Р:Lׅ/tj2;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x1

    .line 15
    if-ne v0, v5, :cond_1

    .line 16
    .line 17
    aget-object v0, v1, v4

    .line 18
    .line 19
    aget-object v0, v1, v5

    .line 20
    .line 21
    new-instance v0, Lׅ/tj2;

    .line 22
    .line 23
    invoke-direct {v0, v3, v1, v5}, Lׅ/tj2;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    array-length v6, v1

    .line 28
    shr-int/2addr v6, v5

    .line 29
    invoke-static {v0, v6}, Lׅ/v80;->x(II)V

    .line 30
    .line 31
    .line 32
    const/4 v6, 0x2

    .line 33
    invoke-static {v0, v6}, Ljava/lang/Math;->max(II)I

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    const v8, 0x2ccccccc

    .line 38
    .line 39
    .line 40
    if-ge v7, v8, :cond_2

    .line 41
    .line 42
    add-int/lit8 v8, v7, -0x1

    .line 43
    .line 44
    invoke-static {v8}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    :goto_0
    add-int/2addr v8, v8

    .line 49
    int-to-double v9, v8

    .line 50
    const-wide v11, 0x3fe6666666666666L    # 0.7

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    mul-double v9, v9, v11

    .line 56
    .line 57
    int-to-double v11, v7

    .line 58
    cmpg-double v13, v9, v11

    .line 59
    .line 60
    if-gez v13, :cond_3

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/high16 v8, 0x40000000    # 2.0f

    .line 64
    .line 65
    if-ge v7, v8, :cond_18

    .line 66
    .line 67
    :cond_3
    if-ne v0, v5, :cond_4

    .line 68
    .line 69
    aget-object v0, v1, v4

    .line 70
    .line 71
    aget-object v0, v1, v5

    .line 72
    .line 73
    const/4 v0, 0x1

    .line 74
    const/16 v16, 0x0

    .line 75
    .line 76
    const/16 v17, 0x1

    .line 77
    .line 78
    :goto_1
    const/16 v18, 0x2

    .line 79
    .line 80
    goto/16 :goto_c

    .line 81
    .line 82
    :cond_4
    add-int/lit8 v7, v8, -0x1

    .line 83
    .line 84
    const/16 v9, 0x80

    .line 85
    .line 86
    const/4 v10, 0x3

    .line 87
    const/4 v11, -0x1

    .line 88
    if-gt v8, v9, :cond_a

    .line 89
    .line 90
    new-array v8, v8, [B

    .line 91
    .line 92
    invoke-static {v8, v11}, Ljava/util/Arrays;->fill([BB)V

    .line 93
    .line 94
    .line 95
    const/4 v9, 0x0

    .line 96
    const/4 v11, 0x0

    .line 97
    :goto_2
    if-ge v9, v0, :cond_8

    .line 98
    .line 99
    add-int v12, v11, v11

    .line 100
    .line 101
    add-int v13, v9, v9

    .line 102
    .line 103
    aget-object v14, v1, v13

    .line 104
    .line 105
    xor-int/2addr v13, v5

    .line 106
    aget-object v13, v1, v13

    .line 107
    .line 108
    invoke-virtual {v14}, Ljava/lang/Object;->hashCode()I

    .line 109
    .line 110
    .line 111
    move-result v15

    .line 112
    invoke-static {v15}, Lׅ/g12;->H(I)I

    .line 113
    .line 114
    .line 115
    move-result v15

    .line 116
    :goto_3
    and-int/2addr v15, v7

    .line 117
    const/16 v16, 0x0

    .line 118
    .line 119
    aget-byte v4, v8, v15

    .line 120
    .line 121
    const/16 v17, 0x1

    .line 122
    .line 123
    const/16 v5, 0xff

    .line 124
    .line 125
    and-int/2addr v4, v5

    .line 126
    if-ne v4, v5, :cond_6

    .line 127
    .line 128
    int-to-byte v4, v12

    .line 129
    aput-byte v4, v8, v15

    .line 130
    .line 131
    if-ge v11, v9, :cond_5

    .line 132
    .line 133
    aput-object v14, v1, v12

    .line 134
    .line 135
    xor-int/lit8 v4, v12, 0x1

    .line 136
    .line 137
    aput-object v13, v1, v4

    .line 138
    .line 139
    :cond_5
    add-int/lit8 v11, v11, 0x1

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_6
    aget-object v5, v1, v4

    .line 143
    .line 144
    invoke-virtual {v14, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-eqz v5, :cond_7

    .line 149
    .line 150
    xor-int/lit8 v3, v4, 0x1

    .line 151
    .line 152
    new-instance v4, Lׅ/aj2;

    .line 153
    .line 154
    aget-object v5, v1, v3

    .line 155
    .line 156
    invoke-direct {v4, v14, v13, v5}, Lׅ/aj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    aput-object v13, v1, v3

    .line 160
    .line 161
    move-object v3, v4

    .line 162
    :goto_4
    add-int/lit8 v9, v9, 0x1

    .line 163
    .line 164
    const/4 v4, 0x0

    .line 165
    const/4 v5, 0x1

    .line 166
    goto :goto_2

    .line 167
    :cond_7
    add-int/lit8 v15, v15, 0x1

    .line 168
    .line 169
    const/4 v4, 0x0

    .line 170
    const/4 v5, 0x1

    .line 171
    goto :goto_3

    .line 172
    :cond_8
    const/16 v16, 0x0

    .line 173
    .line 174
    const/16 v17, 0x1

    .line 175
    .line 176
    if-ne v11, v0, :cond_9

    .line 177
    .line 178
    move-object v3, v8

    .line 179
    goto :goto_1

    .line 180
    :cond_9
    new-array v4, v10, [Ljava/lang/Object;

    .line 181
    .line 182
    aput-object v8, v4, v16

    .line 183
    .line 184
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    aput-object v5, v4, v17

    .line 189
    .line 190
    aput-object v3, v4, v6

    .line 191
    .line 192
    :goto_5
    move-object v3, v4

    .line 193
    goto :goto_1

    .line 194
    :cond_a
    const/16 v16, 0x0

    .line 195
    .line 196
    const/16 v17, 0x1

    .line 197
    .line 198
    const v4, 0x8000

    .line 199
    .line 200
    .line 201
    if-gt v8, v4, :cond_10

    .line 202
    .line 203
    new-array v4, v8, [S

    .line 204
    .line 205
    invoke-static {v4, v11}, Ljava/util/Arrays;->fill([SS)V

    .line 206
    .line 207
    .line 208
    const/4 v5, 0x0

    .line 209
    const/4 v8, 0x0

    .line 210
    :goto_6
    if-ge v5, v0, :cond_e

    .line 211
    .line 212
    add-int v9, v8, v8

    .line 213
    .line 214
    add-int v11, v5, v5

    .line 215
    .line 216
    aget-object v12, v1, v11

    .line 217
    .line 218
    xor-int/lit8 v11, v11, 0x1

    .line 219
    .line 220
    aget-object v11, v1, v11

    .line 221
    .line 222
    invoke-virtual {v12}, Ljava/lang/Object;->hashCode()I

    .line 223
    .line 224
    .line 225
    move-result v13

    .line 226
    invoke-static {v13}, Lׅ/g12;->H(I)I

    .line 227
    .line 228
    .line 229
    move-result v13

    .line 230
    :goto_7
    and-int/2addr v13, v7

    .line 231
    aget-short v14, v4, v13

    .line 232
    .line 233
    int-to-char v14, v14

    .line 234
    const v15, 0xffff

    .line 235
    .line 236
    .line 237
    if-ne v14, v15, :cond_c

    .line 238
    .line 239
    int-to-short v14, v9

    .line 240
    aput-short v14, v4, v13

    .line 241
    .line 242
    if-ge v8, v5, :cond_b

    .line 243
    .line 244
    aput-object v12, v1, v9

    .line 245
    .line 246
    xor-int/lit8 v9, v9, 0x1

    .line 247
    .line 248
    aput-object v11, v1, v9

    .line 249
    .line 250
    :cond_b
    add-int/lit8 v8, v8, 0x1

    .line 251
    .line 252
    goto :goto_8

    .line 253
    :cond_c
    aget-object v15, v1, v14

    .line 254
    .line 255
    invoke-virtual {v12, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v15

    .line 259
    if-eqz v15, :cond_d

    .line 260
    .line 261
    xor-int/lit8 v3, v14, 0x1

    .line 262
    .line 263
    new-instance v9, Lׅ/aj2;

    .line 264
    .line 265
    aget-object v13, v1, v3

    .line 266
    .line 267
    invoke-direct {v9, v12, v11, v13}, Lׅ/aj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    aput-object v11, v1, v3

    .line 271
    .line 272
    move-object v3, v9

    .line 273
    :goto_8
    add-int/lit8 v5, v5, 0x1

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_d
    add-int/lit8 v13, v13, 0x1

    .line 277
    .line 278
    goto :goto_7

    .line 279
    :cond_e
    if-ne v8, v0, :cond_f

    .line 280
    .line 281
    goto :goto_5

    .line 282
    :cond_f
    new-array v5, v10, [Ljava/lang/Object;

    .line 283
    .line 284
    aput-object v4, v5, v16

    .line 285
    .line 286
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    aput-object v4, v5, v17

    .line 291
    .line 292
    aput-object v3, v5, v6

    .line 293
    .line 294
    move-object v3, v5

    .line 295
    goto/16 :goto_1

    .line 296
    .line 297
    :cond_10
    new-array v4, v8, [I

    .line 298
    .line 299
    invoke-static {v4, v11}, Ljava/util/Arrays;->fill([II)V

    .line 300
    .line 301
    .line 302
    const/4 v5, 0x0

    .line 303
    const/4 v8, 0x0

    .line 304
    :goto_9
    if-ge v5, v0, :cond_14

    .line 305
    .line 306
    add-int v9, v8, v8

    .line 307
    .line 308
    add-int v12, v5, v5

    .line 309
    .line 310
    aget-object v13, v1, v12

    .line 311
    .line 312
    xor-int/lit8 v12, v12, 0x1

    .line 313
    .line 314
    aget-object v12, v1, v12

    .line 315
    .line 316
    invoke-virtual {v13}, Ljava/lang/Object;->hashCode()I

    .line 317
    .line 318
    .line 319
    move-result v14

    .line 320
    invoke-static {v14}, Lׅ/g12;->H(I)I

    .line 321
    .line 322
    .line 323
    move-result v14

    .line 324
    :goto_a
    and-int/2addr v14, v7

    .line 325
    aget v15, v4, v14

    .line 326
    .line 327
    if-ne v15, v11, :cond_12

    .line 328
    .line 329
    aput v9, v4, v14

    .line 330
    .line 331
    if-ge v8, v5, :cond_11

    .line 332
    .line 333
    aput-object v13, v1, v9

    .line 334
    .line 335
    xor-int/lit8 v9, v9, 0x1

    .line 336
    .line 337
    aput-object v12, v1, v9

    .line 338
    .line 339
    :cond_11
    add-int/lit8 v8, v8, 0x1

    .line 340
    .line 341
    const/16 v18, 0x2

    .line 342
    .line 343
    goto :goto_b

    .line 344
    :cond_12
    const/16 v18, 0x2

    .line 345
    .line 346
    aget-object v6, v1, v15

    .line 347
    .line 348
    invoke-virtual {v13, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result v6

    .line 352
    if-eqz v6, :cond_13

    .line 353
    .line 354
    xor-int/lit8 v3, v15, 0x1

    .line 355
    .line 356
    new-instance v6, Lׅ/aj2;

    .line 357
    .line 358
    aget-object v9, v1, v3

    .line 359
    .line 360
    invoke-direct {v6, v13, v12, v9}, Lׅ/aj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    aput-object v12, v1, v3

    .line 364
    .line 365
    move-object v3, v6

    .line 366
    :goto_b
    add-int/lit8 v5, v5, 0x1

    .line 367
    .line 368
    const/4 v6, 0x2

    .line 369
    goto :goto_9

    .line 370
    :cond_13
    add-int/lit8 v14, v14, 0x1

    .line 371
    .line 372
    const/4 v6, 0x2

    .line 373
    goto :goto_a

    .line 374
    :cond_14
    const/16 v18, 0x2

    .line 375
    .line 376
    if-ne v8, v0, :cond_15

    .line 377
    .line 378
    move-object v3, v4

    .line 379
    goto :goto_c

    .line 380
    :cond_15
    new-array v5, v10, [Ljava/lang/Object;

    .line 381
    .line 382
    aput-object v4, v5, v16

    .line 383
    .line 384
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    aput-object v4, v5, v17

    .line 389
    .line 390
    aput-object v3, v5, v18

    .line 391
    .line 392
    move-object v3, v5

    .line 393
    :goto_c
    instance-of v4, v3, [Ljava/lang/Object;

    .line 394
    .line 395
    if-eqz v4, :cond_17

    .line 396
    .line 397
    check-cast v3, [Ljava/lang/Object;

    .line 398
    .line 399
    aget-object v0, v3, v18

    .line 400
    .line 401
    check-cast v0, Lׅ/aj2;

    .line 402
    .line 403
    if-eqz v2, :cond_16

    .line 404
    .line 405
    iput-object v0, v2, Lׅ/e7;->A:Ljava/lang/Object;

    .line 406
    .line 407
    aget-object v0, v3, v16

    .line 408
    .line 409
    aget-object v2, v3, v17

    .line 410
    .line 411
    check-cast v2, Ljava/lang/Integer;

    .line 412
    .line 413
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 414
    .line 415
    .line 416
    move-result v2

    .line 417
    add-int v3, v2, v2

    .line 418
    .line 419
    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    move-object v3, v0

    .line 424
    move v0, v2

    .line 425
    goto :goto_d

    .line 426
    :cond_16
    invoke-virtual {v0}, Lׅ/aj2;->В()Ljava/lang/IllegalArgumentException;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    throw v0

    .line 431
    :cond_17
    :goto_d
    new-instance v2, Lׅ/tj2;

    .line 432
    .line 433
    invoke-direct {v2, v3, v1, v0}, Lׅ/tj2;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    .line 434
    .line 435
    .line 436
    return-object v2

    .line 437
    :cond_18
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 438
    .line 439
    const-string v1, "collection too large"

    .line 440
    .line 441
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    throw v0
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_1

    .line 3
    .line 4
    :cond_0
    :goto_0
    move-object p1, v0

    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_1
    const/4 v1, 0x1

    .line 8
    iget v2, p0, Lׅ/tj2;->H:I

    .line 9
    .line 10
    iget-object v3, p0, Lׅ/tj2;->K:[Ljava/lang/Object;

    .line 11
    .line 12
    if-ne v2, v1, :cond_2

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aget-object v2, v3, v2

    .line 16
    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    aget-object p1, v3, v1

    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_2
    iget-object v2, p0, Lׅ/tj2;->y:Ljava/lang/Object;

    .line 28
    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_3
    instance-of v4, v2, [B

    .line 33
    .line 34
    const/4 v5, -0x1

    .line 35
    if-eqz v4, :cond_6

    .line 36
    .line 37
    move-object v4, v2

    .line 38
    check-cast v4, [B

    .line 39
    .line 40
    array-length v2, v4

    .line 41
    add-int/lit8 v6, v2, -0x1

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    invoke-static {v2}, Lׅ/g12;->H(I)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    :goto_1
    and-int/2addr v2, v6

    .line 52
    aget-byte v5, v4, v2

    .line 53
    .line 54
    const/16 v7, 0xff

    .line 55
    .line 56
    and-int/2addr v5, v7

    .line 57
    if-ne v5, v7, :cond_4

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_4
    aget-object v7, v3, v5

    .line 61
    .line 62
    invoke-virtual {p1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-eqz v7, :cond_5

    .line 67
    .line 68
    xor-int/lit8 p1, v5, 0x1

    .line 69
    .line 70
    aget-object p1, v3, p1

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_6
    instance-of v4, v2, [S

    .line 77
    .line 78
    if-eqz v4, :cond_9

    .line 79
    .line 80
    move-object v4, v2

    .line 81
    check-cast v4, [S

    .line 82
    .line 83
    array-length v2, v4

    .line 84
    add-int/lit8 v6, v2, -0x1

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-static {v2}, Lׅ/g12;->H(I)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    :goto_2
    and-int/2addr v2, v6

    .line 95
    aget-short v5, v4, v2

    .line 96
    .line 97
    int-to-char v5, v5

    .line 98
    const v7, 0xffff

    .line 99
    .line 100
    .line 101
    if-ne v5, v7, :cond_7

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_7
    aget-object v7, v3, v5

    .line 105
    .line 106
    invoke-virtual {p1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-eqz v7, :cond_8

    .line 111
    .line 112
    xor-int/lit8 p1, v5, 0x1

    .line 113
    .line 114
    aget-object p1, v3, p1

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_8
    add-int/lit8 v2, v2, 0x1

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_9
    check-cast v2, [I

    .line 121
    .line 122
    array-length v4, v2

    .line 123
    add-int/2addr v4, v5

    .line 124
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    invoke-static {v6}, Lׅ/g12;->H(I)I

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    :goto_3
    and-int/2addr v6, v4

    .line 133
    aget v7, v2, v6

    .line 134
    .line 135
    if-ne v7, v5, :cond_a

    .line 136
    .line 137
    goto/16 :goto_0

    .line 138
    .line 139
    :cond_a
    aget-object v8, v3, v7

    .line 140
    .line 141
    invoke-virtual {p1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    if-eqz v8, :cond_c

    .line 146
    .line 147
    xor-int/lit8 p1, v7, 0x1

    .line 148
    .line 149
    aget-object p1, v3, p1

    .line 150
    .line 151
    :goto_4
    if-nez p1, :cond_b

    .line 152
    .line 153
    return-object v0

    .line 154
    :cond_b
    return-object p1

    .line 155
    :cond_c
    add-int/lit8 v6, v6, 0x1

    .line 156
    .line 157
    goto :goto_3
.end method

.method public final size()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/tj2;->H:I

    .line 2
    .line 3
    return v0
.end method
