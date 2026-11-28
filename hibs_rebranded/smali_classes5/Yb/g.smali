.class public LYb/g;
.super Ljava/security/MessageDigest;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field public static final e:I = 0x40


# instance fields
.field public a:[I

.field public b:J

.field public c:[B

.field public d:[I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "MD4"

    invoke-direct {p0, v0}, Ljava/security/MessageDigest;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [I

    iput-object v0, p0, LYb/g;->a:[I

    const/16 v0, 0x40

    .line 3
    new-array v0, v0, [B

    iput-object v0, p0, LYb/g;->c:[B

    const/16 v0, 0x10

    .line 4
    new-array v0, v0, [I

    iput-object v0, p0, LYb/g;->d:[I

    .line 5
    invoke-virtual {p0}, LYb/g;->engineReset()V

    return-void
.end method

.method public constructor <init>(LYb/g;)V
    .locals 2

    .line 6
    invoke-direct {p0}, LYb/g;-><init>()V

    .line 7
    iget-object v0, p1, LYb/g;->a:[I

    invoke-virtual {v0}, [I->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [I

    iput-object v0, p0, LYb/g;->a:[I

    .line 8
    iget-object v0, p1, LYb/g;->c:[B

    invoke-virtual {v0}, [B->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    iput-object v0, p0, LYb/g;->c:[B

    .line 9
    iget-wide v0, p1, LYb/g;->b:J

    iput-wide v0, p0, LYb/g;->b:J

    return-void
.end method


# virtual methods
.method public final a(IIIIII)I
    .locals 0

    .line 1
    and-int/2addr p3, p2

    .line 2
    not-int p2, p2

    .line 3
    and-int/2addr p2, p4

    .line 4
    or-int/2addr p2, p3

    .line 5
    add-int/2addr p1, p2

    .line 6
    add-int/2addr p1, p5

    .line 7
    shl-int p2, p1, p6

    .line 8
    .line 9
    rsub-int/lit8 p3, p6, 0x20

    .line 10
    .line 11
    ushr-int/2addr p1, p3

    .line 12
    or-int/2addr p1, p2

    .line 13
    return p1
.end method

.method public final b(IIIIII)I
    .locals 1

    .line 1
    or-int v0, p3, p4

    .line 2
    .line 3
    and-int/2addr p2, v0

    .line 4
    and-int/2addr p3, p4

    .line 5
    or-int/2addr p2, p3

    .line 6
    add-int/2addr p1, p2

    .line 7
    add-int/2addr p1, p5

    .line 8
    const p2, 0x5a827999

    .line 9
    .line 10
    .line 11
    add-int/2addr p1, p2

    .line 12
    shl-int p2, p1, p6

    .line 13
    .line 14
    rsub-int/lit8 p3, p6, 0x20

    .line 15
    .line 16
    ushr-int/2addr p1, p3

    .line 17
    or-int/2addr p1, p2

    .line 18
    return p1
.end method

.method public final c(IIIIII)I
    .locals 0

    .line 1
    xor-int/2addr p2, p3

    .line 2
    xor-int/2addr p2, p4

    .line 3
    add-int/2addr p1, p2

    .line 4
    add-int/2addr p1, p5

    .line 5
    const p2, 0x6ed9eba1

    .line 6
    .line 7
    .line 8
    add-int/2addr p1, p2

    .line 9
    shl-int p2, p1, p6

    .line 10
    .line 11
    rsub-int/lit8 p3, p6, 0x20

    .line 12
    .line 13
    ushr-int/2addr p1, p3

    .line 14
    or-int/2addr p1, p2

    .line 15
    return p1
.end method

.method public clone()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, LYb/g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LYb/g;-><init>(LYb/g;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final d([BI)V
    .locals 28

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    const/4 v8, 0x0

    .line 4
    move/from16 v0, p2

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    const/16 v2, 0x10

    .line 8
    .line 9
    const/4 v9, 0x4

    .line 10
    const/16 v10, 0x8

    .line 11
    .line 12
    if-ge v1, v2, :cond_0

    .line 13
    .line 14
    iget-object v3, v7, LYb/g;->d:[I

    .line 15
    .line 16
    add-int/lit8 v4, v0, 0x1

    .line 17
    .line 18
    aget-byte v5, p1, v0

    .line 19
    .line 20
    and-int/lit16 v5, v5, 0xff

    .line 21
    .line 22
    add-int/lit8 v6, v0, 0x2

    .line 23
    .line 24
    aget-byte v4, p1, v4

    .line 25
    .line 26
    and-int/lit16 v4, v4, 0xff

    .line 27
    .line 28
    shl-int/2addr v4, v10

    .line 29
    or-int/2addr v4, v5

    .line 30
    add-int/lit8 v5, v0, 0x3

    .line 31
    .line 32
    aget-byte v6, p1, v6

    .line 33
    .line 34
    and-int/lit16 v6, v6, 0xff

    .line 35
    .line 36
    shl-int/lit8 v2, v6, 0x10

    .line 37
    .line 38
    or-int/2addr v2, v4

    .line 39
    add-int/2addr v0, v9

    .line 40
    aget-byte v4, p1, v5

    .line 41
    .line 42
    and-int/lit16 v4, v4, 0xff

    .line 43
    .line 44
    shl-int/lit8 v4, v4, 0x18

    .line 45
    .line 46
    or-int/2addr v2, v4

    .line 47
    aput v2, v3, v1

    .line 48
    .line 49
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object v0, v7, LYb/g;->a:[I

    .line 53
    .line 54
    aget v1, v0, v8

    .line 55
    .line 56
    const/4 v11, 0x1

    .line 57
    aget v12, v0, v11

    .line 58
    .line 59
    const/4 v13, 0x2

    .line 60
    aget v14, v0, v13

    .line 61
    .line 62
    const/4 v15, 0x3

    .line 63
    aget v16, v0, v15

    .line 64
    .line 65
    iget-object v0, v7, LYb/g;->d:[I

    .line 66
    .line 67
    aget v5, v0, v8

    .line 68
    .line 69
    const/4 v6, 0x3

    .line 70
    move-object/from16 v0, p0

    .line 71
    .line 72
    move v2, v12

    .line 73
    move v3, v14

    .line 74
    move/from16 v4, v16

    .line 75
    .line 76
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 77
    .line 78
    .line 79
    move-result v17

    .line 80
    iget-object v0, v7, LYb/g;->d:[I

    .line 81
    .line 82
    aget v5, v0, v11

    .line 83
    .line 84
    const/4 v6, 0x7

    .line 85
    move-object/from16 v0, p0

    .line 86
    .line 87
    move/from16 v1, v16

    .line 88
    .line 89
    move/from16 v2, v17

    .line 90
    .line 91
    move v3, v12

    .line 92
    move v4, v14

    .line 93
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 94
    .line 95
    .line 96
    move-result v16

    .line 97
    iget-object v0, v7, LYb/g;->d:[I

    .line 98
    .line 99
    aget v5, v0, v13

    .line 100
    .line 101
    const/16 v6, 0xb

    .line 102
    .line 103
    move-object/from16 v0, p0

    .line 104
    .line 105
    move v1, v14

    .line 106
    move/from16 v2, v16

    .line 107
    .line 108
    move/from16 v3, v17

    .line 109
    .line 110
    move v4, v12

    .line 111
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 112
    .line 113
    .line 114
    move-result v14

    .line 115
    iget-object v0, v7, LYb/g;->d:[I

    .line 116
    .line 117
    aget v5, v0, v15

    .line 118
    .line 119
    const/16 v6, 0x13

    .line 120
    .line 121
    move-object/from16 v0, p0

    .line 122
    .line 123
    move v1, v12

    .line 124
    move v2, v14

    .line 125
    move/from16 v3, v16

    .line 126
    .line 127
    move/from16 v4, v17

    .line 128
    .line 129
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 130
    .line 131
    .line 132
    move-result v12

    .line 133
    iget-object v0, v7, LYb/g;->d:[I

    .line 134
    .line 135
    aget v5, v0, v9

    .line 136
    .line 137
    const/4 v6, 0x3

    .line 138
    move-object/from16 v0, p0

    .line 139
    .line 140
    move/from16 v1, v17

    .line 141
    .line 142
    move v2, v12

    .line 143
    move v3, v14

    .line 144
    move/from16 v4, v16

    .line 145
    .line 146
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 147
    .line 148
    .line 149
    move-result v17

    .line 150
    iget-object v0, v7, LYb/g;->d:[I

    .line 151
    .line 152
    const/16 v18, 0x5

    .line 153
    .line 154
    aget v5, v0, v18

    .line 155
    .line 156
    const/4 v6, 0x7

    .line 157
    move-object/from16 v0, p0

    .line 158
    .line 159
    move/from16 v1, v16

    .line 160
    .line 161
    move/from16 v2, v17

    .line 162
    .line 163
    move v3, v12

    .line 164
    move v4, v14

    .line 165
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 166
    .line 167
    .line 168
    move-result v16

    .line 169
    iget-object v0, v7, LYb/g;->d:[I

    .line 170
    .line 171
    const/16 v19, 0x6

    .line 172
    .line 173
    aget v5, v0, v19

    .line 174
    .line 175
    const/16 v6, 0xb

    .line 176
    .line 177
    move-object/from16 v0, p0

    .line 178
    .line 179
    move v1, v14

    .line 180
    move/from16 v2, v16

    .line 181
    .line 182
    move/from16 v3, v17

    .line 183
    .line 184
    move v4, v12

    .line 185
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 186
    .line 187
    .line 188
    move-result v14

    .line 189
    iget-object v0, v7, LYb/g;->d:[I

    .line 190
    .line 191
    const/16 v20, 0x7

    .line 192
    .line 193
    aget v5, v0, v20

    .line 194
    .line 195
    const/16 v6, 0x13

    .line 196
    .line 197
    move-object/from16 v0, p0

    .line 198
    .line 199
    move v1, v12

    .line 200
    move v2, v14

    .line 201
    move/from16 v3, v16

    .line 202
    .line 203
    move/from16 v4, v17

    .line 204
    .line 205
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 206
    .line 207
    .line 208
    move-result v12

    .line 209
    iget-object v0, v7, LYb/g;->d:[I

    .line 210
    .line 211
    aget v5, v0, v10

    .line 212
    .line 213
    const/4 v6, 0x3

    .line 214
    move-object/from16 v0, p0

    .line 215
    .line 216
    move/from16 v1, v17

    .line 217
    .line 218
    move v2, v12

    .line 219
    move v3, v14

    .line 220
    move/from16 v4, v16

    .line 221
    .line 222
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 223
    .line 224
    .line 225
    move-result v17

    .line 226
    iget-object v0, v7, LYb/g;->d:[I

    .line 227
    .line 228
    const/16 v21, 0x9

    .line 229
    .line 230
    aget v5, v0, v21

    .line 231
    .line 232
    const/4 v6, 0x7

    .line 233
    move-object/from16 v0, p0

    .line 234
    .line 235
    move/from16 v1, v16

    .line 236
    .line 237
    move/from16 v2, v17

    .line 238
    .line 239
    move v3, v12

    .line 240
    move v4, v14

    .line 241
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 242
    .line 243
    .line 244
    move-result v16

    .line 245
    iget-object v0, v7, LYb/g;->d:[I

    .line 246
    .line 247
    const/16 v22, 0xa

    .line 248
    .line 249
    aget v5, v0, v22

    .line 250
    .line 251
    const/16 v6, 0xb

    .line 252
    .line 253
    move-object/from16 v0, p0

    .line 254
    .line 255
    move v1, v14

    .line 256
    move/from16 v2, v16

    .line 257
    .line 258
    move/from16 v3, v17

    .line 259
    .line 260
    move v4, v12

    .line 261
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 262
    .line 263
    .line 264
    move-result v14

    .line 265
    iget-object v0, v7, LYb/g;->d:[I

    .line 266
    .line 267
    const/16 v23, 0xb

    .line 268
    .line 269
    aget v5, v0, v23

    .line 270
    .line 271
    const/16 v6, 0x13

    .line 272
    .line 273
    move-object/from16 v0, p0

    .line 274
    .line 275
    move v1, v12

    .line 276
    move v2, v14

    .line 277
    move/from16 v3, v16

    .line 278
    .line 279
    move/from16 v4, v17

    .line 280
    .line 281
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 282
    .line 283
    .line 284
    move-result v12

    .line 285
    iget-object v0, v7, LYb/g;->d:[I

    .line 286
    .line 287
    const/16 v24, 0xc

    .line 288
    .line 289
    aget v5, v0, v24

    .line 290
    .line 291
    const/4 v6, 0x3

    .line 292
    move-object/from16 v0, p0

    .line 293
    .line 294
    move/from16 v1, v17

    .line 295
    .line 296
    move v2, v12

    .line 297
    move v3, v14

    .line 298
    move/from16 v4, v16

    .line 299
    .line 300
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 301
    .line 302
    .line 303
    move-result v17

    .line 304
    iget-object v0, v7, LYb/g;->d:[I

    .line 305
    .line 306
    const/16 v25, 0xd

    .line 307
    .line 308
    aget v5, v0, v25

    .line 309
    .line 310
    const/4 v6, 0x7

    .line 311
    move-object/from16 v0, p0

    .line 312
    .line 313
    move/from16 v1, v16

    .line 314
    .line 315
    move/from16 v2, v17

    .line 316
    .line 317
    move v3, v12

    .line 318
    move v4, v14

    .line 319
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 320
    .line 321
    .line 322
    move-result v16

    .line 323
    iget-object v0, v7, LYb/g;->d:[I

    .line 324
    .line 325
    const/16 v26, 0xe

    .line 326
    .line 327
    aget v5, v0, v26

    .line 328
    .line 329
    const/16 v6, 0xb

    .line 330
    .line 331
    move-object/from16 v0, p0

    .line 332
    .line 333
    move v1, v14

    .line 334
    move/from16 v2, v16

    .line 335
    .line 336
    move/from16 v3, v17

    .line 337
    .line 338
    move v4, v12

    .line 339
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 340
    .line 341
    .line 342
    move-result v14

    .line 343
    iget-object v0, v7, LYb/g;->d:[I

    .line 344
    .line 345
    const/16 v27, 0xf

    .line 346
    .line 347
    aget v5, v0, v27

    .line 348
    .line 349
    const/16 v6, 0x13

    .line 350
    .line 351
    move-object/from16 v0, p0

    .line 352
    .line 353
    move v1, v12

    .line 354
    move v2, v14

    .line 355
    move/from16 v3, v16

    .line 356
    .line 357
    move/from16 v4, v17

    .line 358
    .line 359
    invoke-virtual/range {v0 .. v6}, LYb/g;->a(IIIIII)I

    .line 360
    .line 361
    .line 362
    move-result v12

    .line 363
    iget-object v0, v7, LYb/g;->d:[I

    .line 364
    .line 365
    aget v5, v0, v8

    .line 366
    .line 367
    const/4 v6, 0x3

    .line 368
    move-object/from16 v0, p0

    .line 369
    .line 370
    move/from16 v1, v17

    .line 371
    .line 372
    move v2, v12

    .line 373
    move v3, v14

    .line 374
    move/from16 v4, v16

    .line 375
    .line 376
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 377
    .line 378
    .line 379
    move-result v17

    .line 380
    iget-object v0, v7, LYb/g;->d:[I

    .line 381
    .line 382
    aget v5, v0, v9

    .line 383
    .line 384
    const/4 v6, 0x5

    .line 385
    move-object/from16 v0, p0

    .line 386
    .line 387
    move/from16 v1, v16

    .line 388
    .line 389
    move/from16 v2, v17

    .line 390
    .line 391
    move v3, v12

    .line 392
    move v4, v14

    .line 393
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 394
    .line 395
    .line 396
    move-result v16

    .line 397
    iget-object v0, v7, LYb/g;->d:[I

    .line 398
    .line 399
    aget v5, v0, v10

    .line 400
    .line 401
    const/16 v6, 0x9

    .line 402
    .line 403
    move-object/from16 v0, p0

    .line 404
    .line 405
    move v1, v14

    .line 406
    move/from16 v2, v16

    .line 407
    .line 408
    move/from16 v3, v17

    .line 409
    .line 410
    move v4, v12

    .line 411
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 412
    .line 413
    .line 414
    move-result v14

    .line 415
    iget-object v0, v7, LYb/g;->d:[I

    .line 416
    .line 417
    aget v5, v0, v24

    .line 418
    .line 419
    const/16 v6, 0xd

    .line 420
    .line 421
    move-object/from16 v0, p0

    .line 422
    .line 423
    move v1, v12

    .line 424
    move v2, v14

    .line 425
    move/from16 v3, v16

    .line 426
    .line 427
    move/from16 v4, v17

    .line 428
    .line 429
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 430
    .line 431
    .line 432
    move-result v12

    .line 433
    iget-object v0, v7, LYb/g;->d:[I

    .line 434
    .line 435
    aget v5, v0, v11

    .line 436
    .line 437
    const/4 v6, 0x3

    .line 438
    move-object/from16 v0, p0

    .line 439
    .line 440
    move/from16 v1, v17

    .line 441
    .line 442
    move v2, v12

    .line 443
    move v3, v14

    .line 444
    move/from16 v4, v16

    .line 445
    .line 446
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 447
    .line 448
    .line 449
    move-result v17

    .line 450
    iget-object v0, v7, LYb/g;->d:[I

    .line 451
    .line 452
    aget v5, v0, v18

    .line 453
    .line 454
    const/4 v6, 0x5

    .line 455
    move-object/from16 v0, p0

    .line 456
    .line 457
    move/from16 v1, v16

    .line 458
    .line 459
    move/from16 v2, v17

    .line 460
    .line 461
    move v3, v12

    .line 462
    move v4, v14

    .line 463
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 464
    .line 465
    .line 466
    move-result v16

    .line 467
    iget-object v0, v7, LYb/g;->d:[I

    .line 468
    .line 469
    aget v5, v0, v21

    .line 470
    .line 471
    const/16 v6, 0x9

    .line 472
    .line 473
    move-object/from16 v0, p0

    .line 474
    .line 475
    move v1, v14

    .line 476
    move/from16 v2, v16

    .line 477
    .line 478
    move/from16 v3, v17

    .line 479
    .line 480
    move v4, v12

    .line 481
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 482
    .line 483
    .line 484
    move-result v14

    .line 485
    iget-object v0, v7, LYb/g;->d:[I

    .line 486
    .line 487
    aget v5, v0, v25

    .line 488
    .line 489
    const/16 v6, 0xd

    .line 490
    .line 491
    move-object/from16 v0, p0

    .line 492
    .line 493
    move v1, v12

    .line 494
    move v2, v14

    .line 495
    move/from16 v3, v16

    .line 496
    .line 497
    move/from16 v4, v17

    .line 498
    .line 499
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 500
    .line 501
    .line 502
    move-result v12

    .line 503
    iget-object v0, v7, LYb/g;->d:[I

    .line 504
    .line 505
    aget v5, v0, v13

    .line 506
    .line 507
    const/4 v6, 0x3

    .line 508
    move-object/from16 v0, p0

    .line 509
    .line 510
    move/from16 v1, v17

    .line 511
    .line 512
    move v2, v12

    .line 513
    move v3, v14

    .line 514
    move/from16 v4, v16

    .line 515
    .line 516
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 517
    .line 518
    .line 519
    move-result v17

    .line 520
    iget-object v0, v7, LYb/g;->d:[I

    .line 521
    .line 522
    aget v5, v0, v19

    .line 523
    .line 524
    const/4 v6, 0x5

    .line 525
    move-object/from16 v0, p0

    .line 526
    .line 527
    move/from16 v1, v16

    .line 528
    .line 529
    move/from16 v2, v17

    .line 530
    .line 531
    move v3, v12

    .line 532
    move v4, v14

    .line 533
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 534
    .line 535
    .line 536
    move-result v16

    .line 537
    iget-object v0, v7, LYb/g;->d:[I

    .line 538
    .line 539
    aget v5, v0, v22

    .line 540
    .line 541
    const/16 v6, 0x9

    .line 542
    .line 543
    move-object/from16 v0, p0

    .line 544
    .line 545
    move v1, v14

    .line 546
    move/from16 v2, v16

    .line 547
    .line 548
    move/from16 v3, v17

    .line 549
    .line 550
    move v4, v12

    .line 551
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 552
    .line 553
    .line 554
    move-result v14

    .line 555
    iget-object v0, v7, LYb/g;->d:[I

    .line 556
    .line 557
    aget v5, v0, v26

    .line 558
    .line 559
    const/16 v6, 0xd

    .line 560
    .line 561
    move-object/from16 v0, p0

    .line 562
    .line 563
    move v1, v12

    .line 564
    move v2, v14

    .line 565
    move/from16 v3, v16

    .line 566
    .line 567
    move/from16 v4, v17

    .line 568
    .line 569
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 570
    .line 571
    .line 572
    move-result v12

    .line 573
    iget-object v0, v7, LYb/g;->d:[I

    .line 574
    .line 575
    aget v5, v0, v15

    .line 576
    .line 577
    const/4 v6, 0x3

    .line 578
    move-object/from16 v0, p0

    .line 579
    .line 580
    move/from16 v1, v17

    .line 581
    .line 582
    move v2, v12

    .line 583
    move v3, v14

    .line 584
    move/from16 v4, v16

    .line 585
    .line 586
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 587
    .line 588
    .line 589
    move-result v17

    .line 590
    iget-object v0, v7, LYb/g;->d:[I

    .line 591
    .line 592
    aget v5, v0, v20

    .line 593
    .line 594
    const/4 v6, 0x5

    .line 595
    move-object/from16 v0, p0

    .line 596
    .line 597
    move/from16 v1, v16

    .line 598
    .line 599
    move/from16 v2, v17

    .line 600
    .line 601
    move v3, v12

    .line 602
    move v4, v14

    .line 603
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 604
    .line 605
    .line 606
    move-result v16

    .line 607
    iget-object v0, v7, LYb/g;->d:[I

    .line 608
    .line 609
    aget v5, v0, v23

    .line 610
    .line 611
    const/16 v6, 0x9

    .line 612
    .line 613
    move-object/from16 v0, p0

    .line 614
    .line 615
    move v1, v14

    .line 616
    move/from16 v2, v16

    .line 617
    .line 618
    move/from16 v3, v17

    .line 619
    .line 620
    move v4, v12

    .line 621
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 622
    .line 623
    .line 624
    move-result v14

    .line 625
    iget-object v0, v7, LYb/g;->d:[I

    .line 626
    .line 627
    aget v5, v0, v27

    .line 628
    .line 629
    const/16 v6, 0xd

    .line 630
    .line 631
    move-object/from16 v0, p0

    .line 632
    .line 633
    move v1, v12

    .line 634
    move v2, v14

    .line 635
    move/from16 v3, v16

    .line 636
    .line 637
    move/from16 v4, v17

    .line 638
    .line 639
    invoke-virtual/range {v0 .. v6}, LYb/g;->b(IIIIII)I

    .line 640
    .line 641
    .line 642
    move-result v12

    .line 643
    iget-object v0, v7, LYb/g;->d:[I

    .line 644
    .line 645
    aget v5, v0, v8

    .line 646
    .line 647
    const/4 v6, 0x3

    .line 648
    move-object/from16 v0, p0

    .line 649
    .line 650
    move/from16 v1, v17

    .line 651
    .line 652
    move v2, v12

    .line 653
    move v3, v14

    .line 654
    move/from16 v4, v16

    .line 655
    .line 656
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 657
    .line 658
    .line 659
    move-result v17

    .line 660
    iget-object v0, v7, LYb/g;->d:[I

    .line 661
    .line 662
    aget v5, v0, v10

    .line 663
    .line 664
    const/16 v6, 0x9

    .line 665
    .line 666
    move-object/from16 v0, p0

    .line 667
    .line 668
    move/from16 v1, v16

    .line 669
    .line 670
    move/from16 v2, v17

    .line 671
    .line 672
    move v3, v12

    .line 673
    move v4, v14

    .line 674
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 675
    .line 676
    .line 677
    move-result v10

    .line 678
    iget-object v0, v7, LYb/g;->d:[I

    .line 679
    .line 680
    aget v5, v0, v9

    .line 681
    .line 682
    const/16 v6, 0xb

    .line 683
    .line 684
    move-object/from16 v0, p0

    .line 685
    .line 686
    move v1, v14

    .line 687
    move v2, v10

    .line 688
    move/from16 v3, v17

    .line 689
    .line 690
    move v4, v12

    .line 691
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 692
    .line 693
    .line 694
    move-result v9

    .line 695
    iget-object v0, v7, LYb/g;->d:[I

    .line 696
    .line 697
    aget v5, v0, v24

    .line 698
    .line 699
    const/16 v6, 0xf

    .line 700
    .line 701
    move-object/from16 v0, p0

    .line 702
    .line 703
    move v1, v12

    .line 704
    move v2, v9

    .line 705
    move v3, v10

    .line 706
    move/from16 v4, v17

    .line 707
    .line 708
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 709
    .line 710
    .line 711
    move-result v12

    .line 712
    iget-object v0, v7, LYb/g;->d:[I

    .line 713
    .line 714
    aget v5, v0, v13

    .line 715
    .line 716
    const/4 v6, 0x3

    .line 717
    move-object/from16 v0, p0

    .line 718
    .line 719
    move/from16 v1, v17

    .line 720
    .line 721
    move v2, v12

    .line 722
    move v3, v9

    .line 723
    move v4, v10

    .line 724
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 725
    .line 726
    .line 727
    move-result v14

    .line 728
    iget-object v0, v7, LYb/g;->d:[I

    .line 729
    .line 730
    aget v5, v0, v22

    .line 731
    .line 732
    const/16 v6, 0x9

    .line 733
    .line 734
    move-object/from16 v0, p0

    .line 735
    .line 736
    move v1, v10

    .line 737
    move v2, v14

    .line 738
    move v3, v12

    .line 739
    move v4, v9

    .line 740
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 741
    .line 742
    .line 743
    move-result v10

    .line 744
    iget-object v0, v7, LYb/g;->d:[I

    .line 745
    .line 746
    aget v5, v0, v19

    .line 747
    .line 748
    const/16 v6, 0xb

    .line 749
    .line 750
    move-object/from16 v0, p0

    .line 751
    .line 752
    move v1, v9

    .line 753
    move v2, v10

    .line 754
    move v3, v14

    .line 755
    move v4, v12

    .line 756
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 757
    .line 758
    .line 759
    move-result v9

    .line 760
    iget-object v0, v7, LYb/g;->d:[I

    .line 761
    .line 762
    aget v5, v0, v26

    .line 763
    .line 764
    const/16 v6, 0xf

    .line 765
    .line 766
    move-object/from16 v0, p0

    .line 767
    .line 768
    move v1, v12

    .line 769
    move v2, v9

    .line 770
    move v3, v10

    .line 771
    move v4, v14

    .line 772
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 773
    .line 774
    .line 775
    move-result v12

    .line 776
    iget-object v0, v7, LYb/g;->d:[I

    .line 777
    .line 778
    aget v5, v0, v11

    .line 779
    .line 780
    const/4 v6, 0x3

    .line 781
    move-object/from16 v0, p0

    .line 782
    .line 783
    move v1, v14

    .line 784
    move v2, v12

    .line 785
    move v3, v9

    .line 786
    move v4, v10

    .line 787
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 788
    .line 789
    .line 790
    move-result v14

    .line 791
    iget-object v0, v7, LYb/g;->d:[I

    .line 792
    .line 793
    aget v5, v0, v21

    .line 794
    .line 795
    const/16 v6, 0x9

    .line 796
    .line 797
    move-object/from16 v0, p0

    .line 798
    .line 799
    move v1, v10

    .line 800
    move v2, v14

    .line 801
    move v3, v12

    .line 802
    move v4, v9

    .line 803
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 804
    .line 805
    .line 806
    move-result v10

    .line 807
    iget-object v0, v7, LYb/g;->d:[I

    .line 808
    .line 809
    aget v5, v0, v18

    .line 810
    .line 811
    const/16 v6, 0xb

    .line 812
    .line 813
    move-object/from16 v0, p0

    .line 814
    .line 815
    move v1, v9

    .line 816
    move v2, v10

    .line 817
    move v3, v14

    .line 818
    move v4, v12

    .line 819
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 820
    .line 821
    .line 822
    move-result v9

    .line 823
    iget-object v0, v7, LYb/g;->d:[I

    .line 824
    .line 825
    aget v5, v0, v25

    .line 826
    .line 827
    const/16 v6, 0xf

    .line 828
    .line 829
    move-object/from16 v0, p0

    .line 830
    .line 831
    move v1, v12

    .line 832
    move v2, v9

    .line 833
    move v3, v10

    .line 834
    move v4, v14

    .line 835
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 836
    .line 837
    .line 838
    move-result v12

    .line 839
    iget-object v0, v7, LYb/g;->d:[I

    .line 840
    .line 841
    aget v5, v0, v15

    .line 842
    .line 843
    const/4 v6, 0x3

    .line 844
    move-object/from16 v0, p0

    .line 845
    .line 846
    move v1, v14

    .line 847
    move v2, v12

    .line 848
    move v3, v9

    .line 849
    move v4, v10

    .line 850
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 851
    .line 852
    .line 853
    move-result v14

    .line 854
    iget-object v0, v7, LYb/g;->d:[I

    .line 855
    .line 856
    aget v5, v0, v23

    .line 857
    .line 858
    const/16 v6, 0x9

    .line 859
    .line 860
    move-object/from16 v0, p0

    .line 861
    .line 862
    move v1, v10

    .line 863
    move v2, v14

    .line 864
    move v3, v12

    .line 865
    move v4, v9

    .line 866
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 867
    .line 868
    .line 869
    move-result v10

    .line 870
    iget-object v0, v7, LYb/g;->d:[I

    .line 871
    .line 872
    aget v5, v0, v20

    .line 873
    .line 874
    const/16 v6, 0xb

    .line 875
    .line 876
    move-object/from16 v0, p0

    .line 877
    .line 878
    move v1, v9

    .line 879
    move v2, v10

    .line 880
    move v3, v14

    .line 881
    move v4, v12

    .line 882
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 883
    .line 884
    .line 885
    move-result v9

    .line 886
    iget-object v0, v7, LYb/g;->d:[I

    .line 887
    .line 888
    aget v5, v0, v27

    .line 889
    .line 890
    const/16 v6, 0xf

    .line 891
    .line 892
    move-object/from16 v0, p0

    .line 893
    .line 894
    move v1, v12

    .line 895
    move v2, v9

    .line 896
    move v3, v10

    .line 897
    move v4, v14

    .line 898
    invoke-virtual/range {v0 .. v6}, LYb/g;->c(IIIIII)I

    .line 899
    .line 900
    .line 901
    move-result v0

    .line 902
    iget-object v1, v7, LYb/g;->a:[I

    .line 903
    .line 904
    aget v2, v1, v8

    .line 905
    .line 906
    add-int/2addr v2, v14

    .line 907
    aput v2, v1, v8

    .line 908
    .line 909
    aget v2, v1, v11

    .line 910
    .line 911
    add-int/2addr v2, v0

    .line 912
    aput v2, v1, v11

    .line 913
    .line 914
    aget v0, v1, v13

    .line 915
    .line 916
    add-int/2addr v0, v9

    .line 917
    aput v0, v1, v13

    .line 918
    .line 919
    aget v0, v1, v15

    .line 920
    .line 921
    add-int/2addr v0, v10

    .line 922
    aput v0, v1, v15

    .line 923
    .line 924
    return-void
.end method

.method public engineDigest()[B
    .locals 10

    .line 1
    iget-wide v0, p0, LYb/g;->b:J

    .line 2
    .line 3
    const-wide/16 v2, 0x40

    .line 4
    .line 5
    rem-long/2addr v0, v2

    .line 6
    long-to-int v1, v0

    .line 7
    const/16 v0, 0x38

    .line 8
    .line 9
    if-ge v1, v0, :cond_0

    .line 10
    .line 11
    sub-int/2addr v0, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    rsub-int/lit8 v0, v1, 0x78

    .line 14
    .line 15
    :goto_0
    add-int/lit8 v1, v0, 0x8

    .line 16
    .line 17
    new-array v2, v1, [B

    .line 18
    .line 19
    const/16 v3, -0x80

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    aput-byte v3, v2, v4

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_1
    const/16 v5, 0x8

    .line 26
    .line 27
    if-ge v3, v5, :cond_1

    .line 28
    .line 29
    add-int v5, v0, v3

    .line 30
    .line 31
    iget-wide v6, p0, LYb/g;->b:J

    .line 32
    .line 33
    const-wide/16 v8, 0x8

    .line 34
    .line 35
    mul-long v6, v6, v8

    .line 36
    .line 37
    mul-int/lit8 v8, v3, 0x8

    .line 38
    .line 39
    ushr-long/2addr v6, v8

    .line 40
    long-to-int v7, v6

    .line 41
    int-to-byte v6, v7

    .line 42
    aput-byte v6, v2, v5

    .line 43
    .line 44
    add-int/lit8 v3, v3, 0x1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-virtual {p0, v2, v4, v1}, LYb/g;->engineUpdate([BII)V

    .line 48
    .line 49
    .line 50
    const/16 v0, 0x10

    .line 51
    .line 52
    new-array v0, v0, [B

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    :goto_2
    const/4 v2, 0x4

    .line 56
    if-ge v1, v2, :cond_3

    .line 57
    .line 58
    const/4 v3, 0x0

    .line 59
    :goto_3
    if-ge v3, v2, :cond_2

    .line 60
    .line 61
    mul-int/lit8 v5, v1, 0x4

    .line 62
    .line 63
    add-int/2addr v5, v3

    .line 64
    iget-object v6, p0, LYb/g;->a:[I

    .line 65
    .line 66
    aget v6, v6, v1

    .line 67
    .line 68
    mul-int/lit8 v7, v3, 0x8

    .line 69
    .line 70
    ushr-int/2addr v6, v7

    .line 71
    int-to-byte v6, v6

    .line 72
    aput-byte v6, v0, v5

    .line 73
    .line 74
    add-int/lit8 v3, v3, 0x1

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    invoke-virtual {p0}, LYb/g;->engineReset()V

    .line 81
    .line 82
    .line 83
    return-object v0
.end method

.method public engineReset()V
    .locals 4

    .line 1
    iget-object v0, p0, LYb/g;->a:[I

    .line 2
    .line 3
    const v1, 0x67452301

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput v1, v0, v2

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const v3, -0x10325477

    .line 11
    .line 12
    .line 13
    aput v3, v0, v1

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    const v3, -0x67452302

    .line 17
    .line 18
    .line 19
    aput v3, v0, v1

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    const v3, 0x10325476

    .line 23
    .line 24
    .line 25
    aput v3, v0, v1

    .line 26
    .line 27
    const-wide/16 v0, 0x0

    .line 28
    .line 29
    iput-wide v0, p0, LYb/g;->b:J

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    :goto_0
    const/16 v1, 0x40

    .line 33
    .line 34
    if-ge v0, v1, :cond_0

    .line 35
    .line 36
    iget-object v1, p0, LYb/g;->c:[B

    .line 37
    .line 38
    aput-byte v2, v1, v0

    .line 39
    .line 40
    add-int/lit8 v0, v0, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-void
.end method

.method public engineUpdate(B)V
    .locals 6

    .line 10
    iget-wide v0, p0, LYb/g;->b:J

    const-wide/16 v2, 0x40

    rem-long v2, v0, v2

    long-to-int v3, v2

    const-wide/16 v4, 0x1

    add-long/2addr v0, v4

    .line 11
    iput-wide v0, p0, LYb/g;->b:J

    .line 12
    iget-object v0, p0, LYb/g;->c:[B

    aput-byte p1, v0, v3

    const/16 p1, 0x3f

    if-ne v3, p1, :cond_0

    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, v0, p1}, LYb/g;->d([BI)V

    :cond_0
    return-void
.end method

.method public engineUpdate([BII)V
    .locals 7

    .line 1
    if-ltz p2, :cond_3

    if-ltz p3, :cond_3

    int-to-long v0, p2

    int-to-long v2, p3

    add-long/2addr v0, v2

    .line 2
    array-length v4, p1

    int-to-long v4, v4

    cmp-long v6, v0, v4

    if-gtz v6, :cond_3

    .line 3
    iget-wide v0, p0, LYb/g;->b:J

    const-wide/16 v4, 0x40

    rem-long v4, v0, v4

    long-to-int v5, v4

    add-long/2addr v0, v2

    .line 4
    iput-wide v0, p0, LYb/g;->b:J

    rsub-int/lit8 v0, v5, 0x40

    const/4 v1, 0x0

    if-lt p3, v0, :cond_1

    .line 5
    iget-object v2, p0, LYb/g;->c:[B

    invoke-static {p1, p2, v2, v5, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 6
    iget-object v2, p0, LYb/g;->c:[B

    invoke-virtual {p0, v2, v1}, LYb/g;->d([BI)V

    :goto_0
    add-int/lit8 v2, v0, 0x40

    add-int/lit8 v3, v0, 0x3f

    if-ge v3, p3, :cond_0

    add-int/2addr v0, p2

    .line 7
    invoke-virtual {p0, p1, v0}, LYb/g;->d([BI)V

    move v0, v2

    goto :goto_0

    :cond_0
    move v1, v0

    const/4 v5, 0x0

    :cond_1
    if-ge v1, p3, :cond_2

    add-int/2addr p2, v1

    .line 8
    iget-object v0, p0, LYb/g;->c:[B

    sub-int/2addr p3, v1

    invoke-static {p1, p2, v0, v5, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_2
    return-void

    .line 9
    :cond_3
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    throw p1
.end method
