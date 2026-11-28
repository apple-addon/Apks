.class public Lcom/hierynomus/security/jce/messagedigest/MD4;
.super Ljava/security/MessageDigest;
.source "SourceFile"


# static fields
.field private static final A:I = 0x67452301

.field private static final B:I = -0x10325477

.field public static final BYTE_BLOCK_LENGTH:I = 0x40

.field public static final BYTE_DIGEST_LENGTH:I = 0x10

.field private static final C:I = -0x67452302

.field private static final D:I = 0x10325476


# instance fields
.field private a:I

.field private b:I

.field private final buffer:[B

.field private c:I

.field private d:I

.field private msgLength:J


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "MD4"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Ljava/security/MessageDigest;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x67452301

    .line 7
    .line 8
    .line 9
    iput v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->a:I

    .line 10
    .line 11
    const v0, -0x10325477

    .line 12
    .line 13
    .line 14
    iput v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->b:I

    .line 15
    .line 16
    const v0, -0x67452302

    .line 17
    .line 18
    .line 19
    iput v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->c:I

    .line 20
    .line 21
    const v0, 0x10325476

    .line 22
    .line 23
    .line 24
    iput v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->d:I

    .line 25
    .line 26
    const/16 v0, 0x40

    .line 27
    .line 28
    new-array v0, v0, [B

    .line 29
    .line 30
    iput-object v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->buffer:[B

    .line 31
    .line 32
    return-void
.end method

.method private pad()[B
    .locals 9

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->msgLength:J

    .line 2
    .line 3
    const-wide/16 v2, 0x40

    .line 4
    .line 5
    rem-long v2, v0, v2

    .line 6
    .line 7
    long-to-int v3, v2

    .line 8
    const/16 v2, 0x38

    .line 9
    .line 10
    if-ge v3, v2, :cond_0

    .line 11
    .line 12
    rsub-int/lit8 v2, v3, 0x40

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    rsub-int v2, v3, 0x80

    .line 16
    .line 17
    :goto_0
    new-array v3, v2, [B

    .line 18
    .line 19
    const/16 v4, -0x80

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    aput-byte v4, v3, v5

    .line 23
    .line 24
    const/4 v4, 0x3

    .line 25
    shl-long/2addr v0, v4

    .line 26
    const/16 v4, 0x8

    .line 27
    .line 28
    sub-int/2addr v2, v4

    .line 29
    :goto_1
    if-ge v5, v4, :cond_1

    .line 30
    .line 31
    add-int/lit8 v6, v2, 0x1

    .line 32
    .line 33
    shl-int/lit8 v7, v5, 0x3

    .line 34
    .line 35
    ushr-long v7, v0, v7

    .line 36
    .line 37
    long-to-int v8, v7

    .line 38
    int-to-byte v7, v8

    .line 39
    aput-byte v7, v3, v2

    .line 40
    .line 41
    add-int/lit8 v5, v5, 0x1

    .line 42
    .line 43
    move v2, v6

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    return-object v3
.end method

.method private process([BI)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->a:I

    .line 4
    .line 5
    iget v2, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->b:I

    .line 6
    .line 7
    iget v3, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->c:I

    .line 8
    .line 9
    iget v4, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->d:I

    .line 10
    .line 11
    const/16 v5, 0x10

    .line 12
    .line 13
    new-array v6, v5, [I

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    move/from16 v8, p2

    .line 17
    .line 18
    const/4 v9, 0x0

    .line 19
    :goto_0
    const/16 v10, 0x8

    .line 20
    .line 21
    if-ge v9, v5, :cond_0

    .line 22
    .line 23
    add-int/lit8 v11, v8, 0x1

    .line 24
    .line 25
    aget-byte v12, p1, v8

    .line 26
    .line 27
    and-int/lit16 v12, v12, 0xff

    .line 28
    .line 29
    add-int/lit8 v13, v8, 0x2

    .line 30
    .line 31
    aget-byte v11, p1, v11

    .line 32
    .line 33
    and-int/lit16 v11, v11, 0xff

    .line 34
    .line 35
    shl-int/lit8 v10, v11, 0x8

    .line 36
    .line 37
    or-int/2addr v10, v12

    .line 38
    add-int/lit8 v11, v8, 0x3

    .line 39
    .line 40
    aget-byte v12, p1, v13

    .line 41
    .line 42
    and-int/lit16 v12, v12, 0xff

    .line 43
    .line 44
    shl-int/2addr v12, v5

    .line 45
    or-int/2addr v10, v12

    .line 46
    add-int/lit8 v8, v8, 0x4

    .line 47
    .line 48
    aget-byte v11, p1, v11

    .line 49
    .line 50
    and-int/lit16 v11, v11, 0xff

    .line 51
    .line 52
    shl-int/lit8 v11, v11, 0x18

    .line 53
    .line 54
    or-int/2addr v10, v11

    .line 55
    aput v10, v6, v9

    .line 56
    .line 57
    add-int/lit8 v9, v9, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    iget v5, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->a:I

    .line 61
    .line 62
    iget v8, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->b:I

    .line 63
    .line 64
    iget v9, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->c:I

    .line 65
    .line 66
    and-int v11, v8, v9

    .line 67
    .line 68
    not-int v12, v8

    .line 69
    iget v13, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->d:I

    .line 70
    .line 71
    and-int/2addr v12, v13

    .line 72
    or-int/2addr v11, v12

    .line 73
    aget v7, v6, v7

    .line 74
    .line 75
    add-int/2addr v11, v7

    .line 76
    add-int/2addr v5, v11

    .line 77
    shl-int/lit8 v11, v5, 0x3

    .line 78
    .line 79
    ushr-int/lit8 v5, v5, 0x1d

    .line 80
    .line 81
    or-int/2addr v5, v11

    .line 82
    and-int v11, v5, v8

    .line 83
    .line 84
    not-int v12, v5

    .line 85
    and-int/2addr v12, v9

    .line 86
    or-int/2addr v11, v12

    .line 87
    const/4 v12, 0x1

    .line 88
    aget v12, v6, v12

    .line 89
    .line 90
    add-int/2addr v11, v12

    .line 91
    add-int/2addr v13, v11

    .line 92
    shl-int/lit8 v11, v13, 0x7

    .line 93
    .line 94
    ushr-int/lit8 v13, v13, 0x19

    .line 95
    .line 96
    or-int/2addr v11, v13

    .line 97
    and-int v13, v11, v5

    .line 98
    .line 99
    not-int v14, v11

    .line 100
    and-int/2addr v14, v8

    .line 101
    or-int/2addr v13, v14

    .line 102
    const/4 v14, 0x2

    .line 103
    aget v14, v6, v14

    .line 104
    .line 105
    add-int/2addr v13, v14

    .line 106
    add-int/2addr v9, v13

    .line 107
    shl-int/lit8 v13, v9, 0xb

    .line 108
    .line 109
    ushr-int/lit8 v9, v9, 0x15

    .line 110
    .line 111
    or-int/2addr v9, v13

    .line 112
    and-int v13, v9, v11

    .line 113
    .line 114
    not-int v15, v9

    .line 115
    and-int/2addr v15, v5

    .line 116
    or-int/2addr v13, v15

    .line 117
    const/4 v15, 0x3

    .line 118
    aget v15, v6, v15

    .line 119
    .line 120
    add-int/2addr v13, v15

    .line 121
    add-int/2addr v8, v13

    .line 122
    shl-int/lit8 v13, v8, 0x13

    .line 123
    .line 124
    const/16 v16, 0xd

    .line 125
    .line 126
    ushr-int/lit8 v8, v8, 0xd

    .line 127
    .line 128
    or-int/2addr v8, v13

    .line 129
    and-int v13, v8, v9

    .line 130
    .line 131
    not-int v10, v8

    .line 132
    and-int/2addr v10, v11

    .line 133
    or-int/2addr v10, v13

    .line 134
    const/4 v13, 0x4

    .line 135
    aget v13, v6, v13

    .line 136
    .line 137
    add-int/2addr v10, v13

    .line 138
    add-int/2addr v5, v10

    .line 139
    shl-int/lit8 v10, v5, 0x3

    .line 140
    .line 141
    ushr-int/lit8 v5, v5, 0x1d

    .line 142
    .line 143
    or-int/2addr v5, v10

    .line 144
    and-int v10, v5, v8

    .line 145
    .line 146
    move/from16 v17, v4

    .line 147
    .line 148
    not-int v4, v5

    .line 149
    and-int/2addr v4, v9

    .line 150
    or-int/2addr v4, v10

    .line 151
    const/4 v10, 0x5

    .line 152
    aget v10, v6, v10

    .line 153
    .line 154
    add-int/2addr v4, v10

    .line 155
    add-int/2addr v11, v4

    .line 156
    shl-int/lit8 v4, v11, 0x7

    .line 157
    .line 158
    ushr-int/lit8 v11, v11, 0x19

    .line 159
    .line 160
    or-int/2addr v4, v11

    .line 161
    and-int v11, v4, v5

    .line 162
    .line 163
    move/from16 v18, v3

    .line 164
    .line 165
    not-int v3, v4

    .line 166
    and-int/2addr v3, v8

    .line 167
    or-int/2addr v3, v11

    .line 168
    const/4 v11, 0x6

    .line 169
    aget v11, v6, v11

    .line 170
    .line 171
    add-int/2addr v3, v11

    .line 172
    add-int/2addr v9, v3

    .line 173
    shl-int/lit8 v3, v9, 0xb

    .line 174
    .line 175
    ushr-int/lit8 v9, v9, 0x15

    .line 176
    .line 177
    or-int/2addr v3, v9

    .line 178
    and-int v9, v3, v4

    .line 179
    .line 180
    move/from16 v19, v2

    .line 181
    .line 182
    not-int v2, v3

    .line 183
    and-int/2addr v2, v5

    .line 184
    or-int/2addr v2, v9

    .line 185
    const/4 v9, 0x7

    .line 186
    aget v9, v6, v9

    .line 187
    .line 188
    add-int/2addr v2, v9

    .line 189
    add-int/2addr v8, v2

    .line 190
    shl-int/lit8 v2, v8, 0x13

    .line 191
    .line 192
    ushr-int/lit8 v8, v8, 0xd

    .line 193
    .line 194
    or-int/2addr v2, v8

    .line 195
    and-int v8, v2, v3

    .line 196
    .line 197
    not-int v0, v2

    .line 198
    and-int/2addr v0, v4

    .line 199
    or-int/2addr v0, v8

    .line 200
    const/16 v8, 0x8

    .line 201
    .line 202
    aget v8, v6, v8

    .line 203
    .line 204
    add-int/2addr v0, v8

    .line 205
    add-int/2addr v5, v0

    .line 206
    shl-int/lit8 v0, v5, 0x3

    .line 207
    .line 208
    ushr-int/lit8 v5, v5, 0x1d

    .line 209
    .line 210
    or-int/2addr v0, v5

    .line 211
    and-int v5, v0, v2

    .line 212
    .line 213
    move/from16 v20, v1

    .line 214
    .line 215
    not-int v1, v0

    .line 216
    and-int/2addr v1, v3

    .line 217
    or-int/2addr v1, v5

    .line 218
    const/16 v5, 0x9

    .line 219
    .line 220
    aget v5, v6, v5

    .line 221
    .line 222
    add-int/2addr v1, v5

    .line 223
    add-int/2addr v4, v1

    .line 224
    shl-int/lit8 v1, v4, 0x7

    .line 225
    .line 226
    ushr-int/lit8 v4, v4, 0x19

    .line 227
    .line 228
    or-int/2addr v1, v4

    .line 229
    and-int v4, v1, v0

    .line 230
    .line 231
    move/from16 p1, v9

    .line 232
    .line 233
    not-int v9, v1

    .line 234
    and-int/2addr v9, v2

    .line 235
    or-int/2addr v4, v9

    .line 236
    const/16 v9, 0xa

    .line 237
    .line 238
    aget v9, v6, v9

    .line 239
    .line 240
    add-int/2addr v4, v9

    .line 241
    add-int/2addr v3, v4

    .line 242
    shl-int/lit8 v4, v3, 0xb

    .line 243
    .line 244
    ushr-int/lit8 v3, v3, 0x15

    .line 245
    .line 246
    or-int/2addr v3, v4

    .line 247
    and-int v4, v3, v1

    .line 248
    .line 249
    move/from16 p2, v15

    .line 250
    .line 251
    not-int v15, v3

    .line 252
    and-int/2addr v15, v0

    .line 253
    or-int/2addr v4, v15

    .line 254
    const/16 v15, 0xb

    .line 255
    .line 256
    aget v15, v6, v15

    .line 257
    .line 258
    add-int/2addr v4, v15

    .line 259
    add-int/2addr v2, v4

    .line 260
    shl-int/lit8 v4, v2, 0x13

    .line 261
    .line 262
    ushr-int/lit8 v2, v2, 0xd

    .line 263
    .line 264
    or-int/2addr v2, v4

    .line 265
    and-int v4, v2, v3

    .line 266
    .line 267
    move/from16 v21, v15

    .line 268
    .line 269
    not-int v15, v2

    .line 270
    and-int/2addr v15, v1

    .line 271
    or-int/2addr v4, v15

    .line 272
    const/16 v15, 0xc

    .line 273
    .line 274
    aget v15, v6, v15

    .line 275
    .line 276
    add-int/2addr v4, v15

    .line 277
    add-int/2addr v0, v4

    .line 278
    shl-int/lit8 v4, v0, 0x3

    .line 279
    .line 280
    ushr-int/lit8 v0, v0, 0x1d

    .line 281
    .line 282
    or-int/2addr v0, v4

    .line 283
    and-int v4, v0, v2

    .line 284
    .line 285
    move/from16 v22, v9

    .line 286
    .line 287
    not-int v9, v0

    .line 288
    and-int/2addr v9, v3

    .line 289
    or-int/2addr v4, v9

    .line 290
    aget v9, v6, v16

    .line 291
    .line 292
    add-int/2addr v4, v9

    .line 293
    add-int/2addr v1, v4

    .line 294
    shl-int/lit8 v4, v1, 0x7

    .line 295
    .line 296
    ushr-int/lit8 v1, v1, 0x19

    .line 297
    .line 298
    or-int/2addr v1, v4

    .line 299
    and-int v4, v1, v0

    .line 300
    .line 301
    move/from16 v23, v11

    .line 302
    .line 303
    not-int v11, v1

    .line 304
    and-int/2addr v11, v2

    .line 305
    or-int/2addr v4, v11

    .line 306
    const/16 v11, 0xe

    .line 307
    .line 308
    aget v11, v6, v11

    .line 309
    .line 310
    add-int/2addr v4, v11

    .line 311
    add-int/2addr v3, v4

    .line 312
    shl-int/lit8 v4, v3, 0xb

    .line 313
    .line 314
    ushr-int/lit8 v3, v3, 0x15

    .line 315
    .line 316
    or-int/2addr v3, v4

    .line 317
    and-int v4, v3, v1

    .line 318
    .line 319
    move/from16 v24, v11

    .line 320
    .line 321
    not-int v11, v3

    .line 322
    and-int/2addr v11, v0

    .line 323
    or-int/2addr v4, v11

    .line 324
    const/16 v11, 0xf

    .line 325
    .line 326
    aget v6, v6, v11

    .line 327
    .line 328
    add-int/2addr v4, v6

    .line 329
    add-int/2addr v2, v4

    .line 330
    shl-int/lit8 v4, v2, 0x13

    .line 331
    .line 332
    ushr-int/lit8 v2, v2, 0xd

    .line 333
    .line 334
    or-int/2addr v2, v4

    .line 335
    or-int v4, v3, v1

    .line 336
    .line 337
    and-int/2addr v4, v2

    .line 338
    and-int v11, v3, v1

    .line 339
    .line 340
    or-int/2addr v4, v11

    .line 341
    add-int/2addr v4, v7

    .line 342
    const v11, 0x5a827999

    .line 343
    .line 344
    .line 345
    add-int/2addr v4, v11

    .line 346
    add-int/2addr v0, v4

    .line 347
    shl-int/lit8 v4, v0, 0x3

    .line 348
    .line 349
    ushr-int/lit8 v0, v0, 0x1d

    .line 350
    .line 351
    or-int/2addr v0, v4

    .line 352
    or-int v4, v2, v3

    .line 353
    .line 354
    and-int/2addr v4, v0

    .line 355
    and-int v16, v2, v3

    .line 356
    .line 357
    or-int v4, v4, v16

    .line 358
    .line 359
    add-int/2addr v4, v13

    .line 360
    add-int/2addr v4, v11

    .line 361
    add-int/2addr v1, v4

    .line 362
    shl-int/lit8 v4, v1, 0x5

    .line 363
    .line 364
    ushr-int/lit8 v1, v1, 0x1b

    .line 365
    .line 366
    or-int/2addr v1, v4

    .line 367
    or-int v4, v0, v2

    .line 368
    .line 369
    and-int/2addr v4, v1

    .line 370
    and-int v16, v0, v2

    .line 371
    .line 372
    or-int v4, v4, v16

    .line 373
    .line 374
    add-int/2addr v4, v8

    .line 375
    add-int/2addr v4, v11

    .line 376
    add-int/2addr v3, v4

    .line 377
    shl-int/lit8 v4, v3, 0x9

    .line 378
    .line 379
    ushr-int/lit8 v3, v3, 0x17

    .line 380
    .line 381
    or-int/2addr v3, v4

    .line 382
    or-int v4, v1, v0

    .line 383
    .line 384
    and-int/2addr v4, v3

    .line 385
    and-int v16, v1, v0

    .line 386
    .line 387
    or-int v4, v4, v16

    .line 388
    .line 389
    add-int/2addr v4, v15

    .line 390
    add-int/2addr v4, v11

    .line 391
    add-int/2addr v2, v4

    .line 392
    shl-int/lit8 v4, v2, 0xd

    .line 393
    .line 394
    ushr-int/lit8 v2, v2, 0x13

    .line 395
    .line 396
    or-int/2addr v2, v4

    .line 397
    or-int v4, v3, v1

    .line 398
    .line 399
    and-int/2addr v4, v2

    .line 400
    and-int v16, v3, v1

    .line 401
    .line 402
    or-int v4, v4, v16

    .line 403
    .line 404
    add-int/2addr v4, v12

    .line 405
    add-int/2addr v4, v11

    .line 406
    add-int/2addr v0, v4

    .line 407
    shl-int/lit8 v4, v0, 0x3

    .line 408
    .line 409
    ushr-int/lit8 v0, v0, 0x1d

    .line 410
    .line 411
    or-int/2addr v0, v4

    .line 412
    or-int v4, v2, v3

    .line 413
    .line 414
    and-int/2addr v4, v0

    .line 415
    and-int v16, v2, v3

    .line 416
    .line 417
    or-int v4, v4, v16

    .line 418
    .line 419
    add-int/2addr v4, v10

    .line 420
    add-int/2addr v4, v11

    .line 421
    add-int/2addr v1, v4

    .line 422
    shl-int/lit8 v4, v1, 0x5

    .line 423
    .line 424
    ushr-int/lit8 v1, v1, 0x1b

    .line 425
    .line 426
    or-int/2addr v1, v4

    .line 427
    or-int v4, v0, v2

    .line 428
    .line 429
    and-int/2addr v4, v1

    .line 430
    and-int v16, v0, v2

    .line 431
    .line 432
    or-int v4, v4, v16

    .line 433
    .line 434
    add-int/2addr v4, v5

    .line 435
    add-int/2addr v4, v11

    .line 436
    add-int/2addr v3, v4

    .line 437
    shl-int/lit8 v4, v3, 0x9

    .line 438
    .line 439
    ushr-int/lit8 v3, v3, 0x17

    .line 440
    .line 441
    or-int/2addr v3, v4

    .line 442
    or-int v4, v1, v0

    .line 443
    .line 444
    and-int/2addr v4, v3

    .line 445
    and-int v16, v1, v0

    .line 446
    .line 447
    or-int v4, v4, v16

    .line 448
    .line 449
    add-int/2addr v4, v9

    .line 450
    add-int/2addr v4, v11

    .line 451
    add-int/2addr v2, v4

    .line 452
    shl-int/lit8 v4, v2, 0xd

    .line 453
    .line 454
    ushr-int/lit8 v2, v2, 0x13

    .line 455
    .line 456
    or-int/2addr v2, v4

    .line 457
    or-int v4, v3, v1

    .line 458
    .line 459
    and-int/2addr v4, v2

    .line 460
    and-int v16, v3, v1

    .line 461
    .line 462
    or-int v4, v4, v16

    .line 463
    .line 464
    add-int/2addr v4, v14

    .line 465
    add-int/2addr v4, v11

    .line 466
    add-int/2addr v0, v4

    .line 467
    shl-int/lit8 v4, v0, 0x3

    .line 468
    .line 469
    ushr-int/lit8 v0, v0, 0x1d

    .line 470
    .line 471
    or-int/2addr v0, v4

    .line 472
    or-int v4, v2, v3

    .line 473
    .line 474
    and-int/2addr v4, v0

    .line 475
    and-int v16, v2, v3

    .line 476
    .line 477
    or-int v4, v4, v16

    .line 478
    .line 479
    add-int v4, v4, v23

    .line 480
    .line 481
    add-int/2addr v4, v11

    .line 482
    add-int/2addr v1, v4

    .line 483
    shl-int/lit8 v4, v1, 0x5

    .line 484
    .line 485
    ushr-int/lit8 v1, v1, 0x1b

    .line 486
    .line 487
    or-int/2addr v1, v4

    .line 488
    or-int v4, v0, v2

    .line 489
    .line 490
    and-int/2addr v4, v1

    .line 491
    and-int v16, v0, v2

    .line 492
    .line 493
    or-int v4, v4, v16

    .line 494
    .line 495
    add-int v4, v4, v22

    .line 496
    .line 497
    add-int/2addr v4, v11

    .line 498
    add-int/2addr v3, v4

    .line 499
    shl-int/lit8 v4, v3, 0x9

    .line 500
    .line 501
    ushr-int/lit8 v3, v3, 0x17

    .line 502
    .line 503
    or-int/2addr v3, v4

    .line 504
    or-int v4, v1, v0

    .line 505
    .line 506
    and-int/2addr v4, v3

    .line 507
    and-int v16, v1, v0

    .line 508
    .line 509
    or-int v4, v4, v16

    .line 510
    .line 511
    add-int v4, v4, v24

    .line 512
    .line 513
    add-int/2addr v4, v11

    .line 514
    add-int/2addr v2, v4

    .line 515
    shl-int/lit8 v4, v2, 0xd

    .line 516
    .line 517
    ushr-int/lit8 v2, v2, 0x13

    .line 518
    .line 519
    or-int/2addr v2, v4

    .line 520
    or-int v4, v3, v1

    .line 521
    .line 522
    and-int/2addr v4, v2

    .line 523
    and-int v16, v3, v1

    .line 524
    .line 525
    or-int v4, v4, v16

    .line 526
    .line 527
    add-int v4, v4, p2

    .line 528
    .line 529
    add-int/2addr v4, v11

    .line 530
    add-int/2addr v0, v4

    .line 531
    shl-int/lit8 v4, v0, 0x3

    .line 532
    .line 533
    ushr-int/lit8 v0, v0, 0x1d

    .line 534
    .line 535
    or-int/2addr v0, v4

    .line 536
    or-int v4, v2, v3

    .line 537
    .line 538
    and-int/2addr v4, v0

    .line 539
    and-int v16, v2, v3

    .line 540
    .line 541
    or-int v4, v4, v16

    .line 542
    .line 543
    add-int v4, v4, p1

    .line 544
    .line 545
    add-int/2addr v4, v11

    .line 546
    add-int/2addr v1, v4

    .line 547
    shl-int/lit8 v4, v1, 0x5

    .line 548
    .line 549
    ushr-int/lit8 v1, v1, 0x1b

    .line 550
    .line 551
    or-int/2addr v1, v4

    .line 552
    or-int v4, v0, v2

    .line 553
    .line 554
    and-int/2addr v4, v1

    .line 555
    and-int v16, v0, v2

    .line 556
    .line 557
    or-int v4, v4, v16

    .line 558
    .line 559
    add-int v4, v4, v21

    .line 560
    .line 561
    add-int/2addr v4, v11

    .line 562
    add-int/2addr v3, v4

    .line 563
    shl-int/lit8 v4, v3, 0x9

    .line 564
    .line 565
    ushr-int/lit8 v3, v3, 0x17

    .line 566
    .line 567
    or-int/2addr v3, v4

    .line 568
    or-int v4, v1, v0

    .line 569
    .line 570
    and-int/2addr v4, v3

    .line 571
    and-int v16, v1, v0

    .line 572
    .line 573
    or-int v4, v4, v16

    .line 574
    .line 575
    add-int/2addr v4, v6

    .line 576
    add-int/2addr v4, v11

    .line 577
    add-int/2addr v2, v4

    .line 578
    shl-int/lit8 v4, v2, 0xd

    .line 579
    .line 580
    ushr-int/lit8 v2, v2, 0x13

    .line 581
    .line 582
    or-int/2addr v2, v4

    .line 583
    xor-int v4, v2, v3

    .line 584
    .line 585
    xor-int/2addr v4, v1

    .line 586
    add-int/2addr v4, v7

    .line 587
    const v7, 0x6ed9eba1

    .line 588
    .line 589
    .line 590
    add-int/2addr v4, v7

    .line 591
    add-int/2addr v0, v4

    .line 592
    shl-int/lit8 v4, v0, 0x3

    .line 593
    .line 594
    ushr-int/lit8 v0, v0, 0x1d

    .line 595
    .line 596
    or-int/2addr v0, v4

    .line 597
    xor-int v4, v0, v2

    .line 598
    .line 599
    xor-int/2addr v4, v3

    .line 600
    add-int/2addr v4, v8

    .line 601
    add-int/2addr v4, v7

    .line 602
    add-int/2addr v1, v4

    .line 603
    shl-int/lit8 v4, v1, 0x9

    .line 604
    .line 605
    ushr-int/lit8 v1, v1, 0x17

    .line 606
    .line 607
    or-int/2addr v1, v4

    .line 608
    xor-int v4, v1, v0

    .line 609
    .line 610
    xor-int/2addr v4, v2

    .line 611
    add-int/2addr v4, v13

    .line 612
    add-int/2addr v4, v7

    .line 613
    add-int/2addr v3, v4

    .line 614
    shl-int/lit8 v4, v3, 0xb

    .line 615
    .line 616
    ushr-int/lit8 v3, v3, 0x15

    .line 617
    .line 618
    or-int/2addr v3, v4

    .line 619
    xor-int v4, v3, v1

    .line 620
    .line 621
    xor-int/2addr v4, v0

    .line 622
    add-int/2addr v4, v15

    .line 623
    add-int/2addr v4, v7

    .line 624
    add-int/2addr v2, v4

    .line 625
    shl-int/lit8 v4, v2, 0xf

    .line 626
    .line 627
    ushr-int/lit8 v2, v2, 0x11

    .line 628
    .line 629
    or-int/2addr v2, v4

    .line 630
    xor-int v4, v2, v3

    .line 631
    .line 632
    xor-int/2addr v4, v1

    .line 633
    add-int/2addr v4, v14

    .line 634
    add-int/2addr v4, v7

    .line 635
    add-int/2addr v0, v4

    .line 636
    shl-int/lit8 v4, v0, 0x3

    .line 637
    .line 638
    ushr-int/lit8 v0, v0, 0x1d

    .line 639
    .line 640
    or-int/2addr v0, v4

    .line 641
    xor-int v4, v0, v2

    .line 642
    .line 643
    xor-int/2addr v4, v3

    .line 644
    add-int v4, v4, v22

    .line 645
    .line 646
    add-int/2addr v4, v7

    .line 647
    add-int/2addr v1, v4

    .line 648
    shl-int/lit8 v4, v1, 0x9

    .line 649
    .line 650
    ushr-int/lit8 v1, v1, 0x17

    .line 651
    .line 652
    or-int/2addr v1, v4

    .line 653
    xor-int v4, v1, v0

    .line 654
    .line 655
    xor-int/2addr v4, v2

    .line 656
    add-int v4, v4, v23

    .line 657
    .line 658
    add-int/2addr v4, v7

    .line 659
    add-int/2addr v3, v4

    .line 660
    shl-int/lit8 v4, v3, 0xb

    .line 661
    .line 662
    ushr-int/lit8 v3, v3, 0x15

    .line 663
    .line 664
    or-int/2addr v3, v4

    .line 665
    xor-int v4, v3, v1

    .line 666
    .line 667
    xor-int/2addr v4, v0

    .line 668
    add-int v4, v4, v24

    .line 669
    .line 670
    add-int/2addr v4, v7

    .line 671
    add-int/2addr v2, v4

    .line 672
    shl-int/lit8 v4, v2, 0xf

    .line 673
    .line 674
    ushr-int/lit8 v2, v2, 0x11

    .line 675
    .line 676
    or-int/2addr v2, v4

    .line 677
    xor-int v4, v2, v3

    .line 678
    .line 679
    xor-int/2addr v4, v1

    .line 680
    add-int/2addr v4, v12

    .line 681
    add-int/2addr v4, v7

    .line 682
    add-int/2addr v0, v4

    .line 683
    shl-int/lit8 v4, v0, 0x3

    .line 684
    .line 685
    ushr-int/lit8 v0, v0, 0x1d

    .line 686
    .line 687
    or-int/2addr v0, v4

    .line 688
    xor-int v4, v0, v2

    .line 689
    .line 690
    xor-int/2addr v4, v3

    .line 691
    add-int/2addr v4, v5

    .line 692
    add-int/2addr v4, v7

    .line 693
    add-int/2addr v1, v4

    .line 694
    shl-int/lit8 v4, v1, 0x9

    .line 695
    .line 696
    ushr-int/lit8 v1, v1, 0x17

    .line 697
    .line 698
    or-int/2addr v1, v4

    .line 699
    xor-int v4, v1, v0

    .line 700
    .line 701
    xor-int/2addr v4, v2

    .line 702
    add-int/2addr v4, v10

    .line 703
    add-int/2addr v4, v7

    .line 704
    add-int/2addr v3, v4

    .line 705
    shl-int/lit8 v4, v3, 0xb

    .line 706
    .line 707
    ushr-int/lit8 v3, v3, 0x15

    .line 708
    .line 709
    or-int/2addr v3, v4

    .line 710
    xor-int v4, v3, v1

    .line 711
    .line 712
    xor-int/2addr v4, v0

    .line 713
    add-int/2addr v4, v9

    .line 714
    add-int/2addr v4, v7

    .line 715
    add-int/2addr v2, v4

    .line 716
    shl-int/lit8 v4, v2, 0xf

    .line 717
    .line 718
    ushr-int/lit8 v2, v2, 0x11

    .line 719
    .line 720
    or-int/2addr v2, v4

    .line 721
    xor-int v4, v2, v3

    .line 722
    .line 723
    xor-int/2addr v4, v1

    .line 724
    add-int v4, v4, p2

    .line 725
    .line 726
    add-int/2addr v4, v7

    .line 727
    add-int/2addr v0, v4

    .line 728
    shl-int/lit8 v4, v0, 0x3

    .line 729
    .line 730
    ushr-int/lit8 v0, v0, 0x1d

    .line 731
    .line 732
    or-int/2addr v0, v4

    .line 733
    xor-int v4, v0, v2

    .line 734
    .line 735
    xor-int/2addr v4, v3

    .line 736
    add-int v4, v4, v21

    .line 737
    .line 738
    add-int/2addr v4, v7

    .line 739
    add-int/2addr v1, v4

    .line 740
    shl-int/lit8 v4, v1, 0x9

    .line 741
    .line 742
    ushr-int/lit8 v1, v1, 0x17

    .line 743
    .line 744
    or-int/2addr v1, v4

    .line 745
    xor-int v4, v1, v0

    .line 746
    .line 747
    xor-int/2addr v4, v2

    .line 748
    add-int v4, v4, p1

    .line 749
    .line 750
    add-int/2addr v4, v7

    .line 751
    add-int/2addr v3, v4

    .line 752
    shl-int/lit8 v4, v3, 0xb

    .line 753
    .line 754
    ushr-int/lit8 v3, v3, 0x15

    .line 755
    .line 756
    or-int/2addr v3, v4

    .line 757
    xor-int v4, v3, v1

    .line 758
    .line 759
    xor-int/2addr v4, v0

    .line 760
    add-int/2addr v4, v6

    .line 761
    add-int/2addr v4, v7

    .line 762
    add-int/2addr v2, v4

    .line 763
    shl-int/lit8 v4, v2, 0xf

    .line 764
    .line 765
    ushr-int/lit8 v2, v2, 0x11

    .line 766
    .line 767
    or-int/2addr v2, v4

    .line 768
    add-int v0, v0, v20

    .line 769
    .line 770
    move-object/from16 v4, p0

    .line 771
    .line 772
    iput v0, v4, Lcom/hierynomus/security/jce/messagedigest/MD4;->a:I

    .line 773
    .line 774
    add-int v2, v2, v19

    .line 775
    .line 776
    iput v2, v4, Lcom/hierynomus/security/jce/messagedigest/MD4;->b:I

    .line 777
    .line 778
    add-int v3, v3, v18

    .line 779
    .line 780
    iput v3, v4, Lcom/hierynomus/security/jce/messagedigest/MD4;->c:I

    .line 781
    .line 782
    add-int v1, v1, v17

    .line 783
    .line 784
    iput v1, v4, Lcom/hierynomus/security/jce/messagedigest/MD4;->d:I

    .line 785
    .line 786
    return-void
.end method


# virtual methods
.method public engineDigest([BII)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/DigestException;
        }
    .end annotation

    if-ltz p2, :cond_0

    add-int v0, p2, p3

    .line 5
    array-length v1, p1

    if-ge v0, v1, :cond_0

    const/16 v0, 0x10

    .line 6
    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    move-result p3

    .line 7
    invoke-virtual {p0}, Lcom/hierynomus/security/jce/messagedigest/MD4;->engineDigest()[B

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return p3

    .line 8
    :cond_0
    new-instance p1, Ljava/security/DigestException;

    const-string p2, "Wrong offset or not enough space to store the digest"

    invoke-direct {p1, p2}, Ljava/security/DigestException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public engineDigest()[B
    .locals 18

    move-object/from16 v0, p0

    .line 1
    invoke-direct/range {p0 .. p0}, Lcom/hierynomus/security/jce/messagedigest/MD4;->pad()[B

    move-result-object v1

    .line 2
    array-length v2, v1

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, Lcom/hierynomus/security/jce/messagedigest/MD4;->engineUpdate([BII)V

    .line 3
    iget v1, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->a:I

    int-to-byte v2, v1

    const/16 v4, 0x8

    ushr-int/lit8 v5, v1, 0x8

    int-to-byte v5, v5

    const/16 v6, 0x10

    ushr-int/lit8 v7, v1, 0x10

    int-to-byte v7, v7

    ushr-int/lit8 v1, v1, 0x18

    int-to-byte v1, v1

    iget v8, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->b:I

    int-to-byte v9, v8

    ushr-int/lit8 v10, v8, 0x8

    int-to-byte v10, v10

    ushr-int/lit8 v11, v8, 0x10

    int-to-byte v11, v11

    ushr-int/lit8 v8, v8, 0x18

    int-to-byte v8, v8

    iget v12, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->c:I

    int-to-byte v13, v12

    ushr-int/lit8 v14, v12, 0x8

    int-to-byte v14, v14

    ushr-int/lit8 v15, v12, 0x10

    int-to-byte v15, v15

    ushr-int/lit8 v12, v12, 0x18

    int-to-byte v12, v12

    iget v3, v0, Lcom/hierynomus/security/jce/messagedigest/MD4;->d:I

    int-to-byte v6, v3

    ushr-int/lit8 v0, v3, 0x8

    int-to-byte v0, v0

    move/from16 v17, v0

    const/16 v4, 0x10

    ushr-int/lit8 v0, v3, 0x10

    int-to-byte v0, v0

    ushr-int/lit8 v3, v3, 0x18

    int-to-byte v3, v3

    new-array v4, v4, [B

    const/16 v16, 0x0

    aput-byte v2, v4, v16

    const/4 v2, 0x1

    aput-byte v5, v4, v2

    const/4 v2, 0x2

    aput-byte v7, v4, v2

    const/4 v2, 0x3

    aput-byte v1, v4, v2

    const/4 v1, 0x4

    aput-byte v9, v4, v1

    const/4 v1, 0x5

    aput-byte v10, v4, v1

    const/4 v1, 0x6

    aput-byte v11, v4, v1

    const/4 v1, 0x7

    aput-byte v8, v4, v1

    const/16 v1, 0x8

    aput-byte v13, v4, v1

    const/16 v1, 0x9

    aput-byte v14, v4, v1

    const/16 v1, 0xa

    aput-byte v15, v4, v1

    const/16 v1, 0xb

    aput-byte v12, v4, v1

    const/16 v1, 0xc

    aput-byte v6, v4, v1

    const/16 v1, 0xd

    aput-byte v17, v4, v1

    const/16 v1, 0xe

    aput-byte v0, v4, v1

    const/16 v0, 0xf

    aput-byte v3, v4, v0

    .line 4
    invoke-virtual/range {p0 .. p0}, Lcom/hierynomus/security/jce/messagedigest/MD4;->engineReset()V

    return-object v4
.end method

.method public engineGetDigestLength()I
    .locals 1

    const/16 v0, 0x10

    return v0
.end method

.method public engineReset()V
    .locals 2

    .line 1
    const v0, 0x67452301

    .line 2
    .line 3
    .line 4
    iput v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->a:I

    .line 5
    .line 6
    const v0, -0x10325477

    .line 7
    .line 8
    .line 9
    iput v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->b:I

    .line 10
    .line 11
    const v0, -0x67452302

    .line 12
    .line 13
    .line 14
    iput v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->c:I

    .line 15
    .line 16
    const v0, 0x10325476

    .line 17
    .line 18
    .line 19
    iput v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->d:I

    .line 20
    .line 21
    const-wide/16 v0, 0x0

    .line 22
    .line 23
    iput-wide v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->msgLength:J

    .line 24
    .line 25
    return-void
.end method

.method public engineUpdate(B)V
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->msgLength:J

    const-wide/16 v2, 0x40

    rem-long v2, v0, v2

    long-to-int v3, v2

    .line 2
    iget-object v2, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->buffer:[B

    aput-byte p1, v2, v3

    const-wide/16 v4, 0x1

    add-long/2addr v0, v4

    .line 3
    iput-wide v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->msgLength:J

    const/16 p1, 0x3f

    if-ne v3, p1, :cond_0

    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, v2, p1}, Lcom/hierynomus/security/jce/messagedigest/MD4;->process([BI)V

    :cond_0
    return-void
.end method

.method public engineUpdate([BII)V
    .locals 6

    .line 5
    iget-wide v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->msgLength:J

    const-wide/16 v2, 0x40

    rem-long v2, v0, v2

    long-to-int v3, v2

    rsub-int/lit8 v2, v3, 0x40

    int-to-long v4, p3

    add-long/2addr v0, v4

    .line 6
    iput-wide v0, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->msgLength:J

    const/4 v0, 0x0

    if-lt p3, v2, :cond_1

    .line 7
    iget-object v1, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->buffer:[B

    invoke-static {p1, p2, v1, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    iget-object v1, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->buffer:[B

    invoke-direct {p0, v1, v0}, Lcom/hierynomus/security/jce/messagedigest/MD4;->process([BI)V

    :goto_0
    add-int/lit8 v1, v2, 0x40

    add-int/lit8 v3, v2, 0x3f

    if-ge v3, p3, :cond_0

    add-int/2addr v2, p2

    .line 9
    invoke-direct {p0, p1, v2}, Lcom/hierynomus/security/jce/messagedigest/MD4;->process([BI)V

    move v2, v1

    goto :goto_0

    :cond_0
    move v0, v2

    const/4 v3, 0x0

    :cond_1
    if-ge v0, p3, :cond_2

    add-int/2addr p2, v0

    .line 10
    iget-object v1, p0, Lcom/hierynomus/security/jce/messagedigest/MD4;->buffer:[B

    sub-int/2addr p3, v0

    invoke-static {p1, p2, v1, v3, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_2
    return-void
.end method
