.class public final Lcom/google/android/gms/internal/play_billing/O;
.super Lcom/google/android/gms/internal/play_billing/G;
.source "MusicApp"


# static fields
.field public static final g:Lcom/google/android/gms/internal/play_billing/O;


# instance fields
.field public final transient d:Ljava/lang/Object;

.field public final transient e:[Ljava/lang/Object;

.field public final transient f:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/play_billing/O;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v1, v3, v2}, Lcom/google/android/gms/internal/play_billing/O;-><init>(ILjava/lang/Object;[Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/google/android/gms/internal/play_billing/O;->g:Lcom/google/android/gms/internal/play_billing/O;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(ILjava/lang/Object;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/google/android/gms/internal/play_billing/O;->d:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/google/android/gms/internal/play_billing/O;->e:[Ljava/lang/Object;

    .line 7
    .line 8
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/O;->f:I

    .line 9
    .line 10
    return-void
.end method

.method public static a(I[Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/F;)Lcom/google/android/gms/internal/play_billing/O;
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
    sget-object v0, Lcom/google/android/gms/internal/play_billing/O;->g:Lcom/google/android/gms/internal/play_billing/O;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v3, 0x1

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    if-ne v0, v3, :cond_1

    .line 16
    .line 17
    aget-object v0, v1, v5

    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    aget-object v0, v1, v3

    .line 23
    .line 24
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    new-instance v0, Lcom/google/android/gms/internal/play_billing/O;

    .line 28
    .line 29
    invoke-direct {v0, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/O;-><init>(ILjava/lang/Object;[Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    array-length v6, v1

    .line 34
    shr-int/2addr v6, v3

    .line 35
    invoke-static {v0, v6}, Lcom/google/android/gms/internal/play_billing/r;->b(II)V

    .line 36
    .line 37
    .line 38
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/H;->s(I)I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    const/4 v7, 0x2

    .line 43
    if-ne v0, v3, :cond_2

    .line 44
    .line 45
    aget-object v0, v1, v5

    .line 46
    .line 47
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    aget-object v0, v1, v3

    .line 51
    .line 52
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move v0, v3

    .line 56
    move/from16 v16, v0

    .line 57
    .line 58
    move/from16 v17, v5

    .line 59
    .line 60
    :goto_0
    move/from16 v18, v7

    .line 61
    .line 62
    goto/16 :goto_b

    .line 63
    .line 64
    :cond_2
    add-int/lit8 v8, v6, -0x1

    .line 65
    .line 66
    const/4 v9, -0x1

    .line 67
    const/16 v10, 0x80

    .line 68
    .line 69
    const/4 v11, 0x3

    .line 70
    if-gt v6, v10, :cond_8

    .line 71
    .line 72
    new-array v6, v6, [B

    .line 73
    .line 74
    invoke-static {v6, v9}, Ljava/util/Arrays;->fill([BB)V

    .line 75
    .line 76
    .line 77
    move v9, v5

    .line 78
    move v10, v9

    .line 79
    :goto_1
    if-ge v9, v0, :cond_6

    .line 80
    .line 81
    add-int v12, v10, v10

    .line 82
    .line 83
    add-int v13, v9, v9

    .line 84
    .line 85
    aget-object v14, v1, v13

    .line 86
    .line 87
    invoke-static {v14}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    xor-int/2addr v13, v3

    .line 91
    aget-object v13, v1, v13

    .line 92
    .line 93
    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v14}, Ljava/lang/Object;->hashCode()I

    .line 97
    .line 98
    .line 99
    move-result v15

    .line 100
    invoke-static {v15}, LD1/c;->y(I)I

    .line 101
    .line 102
    .line 103
    move-result v15

    .line 104
    :goto_2
    and-int/2addr v15, v8

    .line 105
    move/from16 v16, v3

    .line 106
    .line 107
    aget-byte v3, v6, v15

    .line 108
    .line 109
    move/from16 v17, v5

    .line 110
    .line 111
    const/16 v5, 0xff

    .line 112
    .line 113
    and-int/2addr v3, v5

    .line 114
    if-ne v3, v5, :cond_4

    .line 115
    .line 116
    int-to-byte v3, v12

    .line 117
    aput-byte v3, v6, v15

    .line 118
    .line 119
    if-ge v10, v9, :cond_3

    .line 120
    .line 121
    aput-object v14, v1, v12

    .line 122
    .line 123
    xor-int/lit8 v3, v12, 0x1

    .line 124
    .line 125
    aput-object v13, v1, v3

    .line 126
    .line 127
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_4
    aget-object v5, v1, v3

    .line 131
    .line 132
    invoke-virtual {v14, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    if-eqz v5, :cond_5

    .line 137
    .line 138
    xor-int/lit8 v3, v3, 0x1

    .line 139
    .line 140
    new-instance v4, Lcom/google/android/gms/internal/play_billing/E;

    .line 141
    .line 142
    aget-object v5, v1, v3

    .line 143
    .line 144
    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    invoke-direct {v4, v14, v13, v5}, Lcom/google/android/gms/internal/play_billing/E;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    aput-object v13, v1, v3

    .line 151
    .line 152
    :goto_3
    add-int/lit8 v9, v9, 0x1

    .line 153
    .line 154
    move/from16 v3, v16

    .line 155
    .line 156
    move/from16 v5, v17

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_5
    add-int/lit8 v15, v15, 0x1

    .line 160
    .line 161
    move/from16 v3, v16

    .line 162
    .line 163
    move/from16 v5, v17

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_6
    move/from16 v16, v3

    .line 167
    .line 168
    move/from16 v17, v5

    .line 169
    .line 170
    if-ne v10, v0, :cond_7

    .line 171
    .line 172
    move-object v4, v6

    .line 173
    goto :goto_0

    .line 174
    :cond_7
    new-array v3, v11, [Ljava/lang/Object;

    .line 175
    .line 176
    aput-object v6, v3, v17

    .line 177
    .line 178
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    aput-object v5, v3, v16

    .line 183
    .line 184
    aput-object v4, v3, v7

    .line 185
    .line 186
    :goto_4
    move-object v4, v3

    .line 187
    goto :goto_0

    .line 188
    :cond_8
    move/from16 v16, v3

    .line 189
    .line 190
    move/from16 v17, v5

    .line 191
    .line 192
    const v3, 0x8000

    .line 193
    .line 194
    .line 195
    if-gt v6, v3, :cond_e

    .line 196
    .line 197
    new-array v3, v6, [S

    .line 198
    .line 199
    invoke-static {v3, v9}, Ljava/util/Arrays;->fill([SS)V

    .line 200
    .line 201
    .line 202
    move/from16 v5, v17

    .line 203
    .line 204
    move v6, v5

    .line 205
    :goto_5
    if-ge v5, v0, :cond_c

    .line 206
    .line 207
    add-int v9, v6, v6

    .line 208
    .line 209
    add-int v10, v5, v5

    .line 210
    .line 211
    aget-object v12, v1, v10

    .line 212
    .line 213
    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    xor-int/lit8 v10, v10, 0x1

    .line 217
    .line 218
    aget-object v10, v1, v10

    .line 219
    .line 220
    invoke-static {v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v12}, Ljava/lang/Object;->hashCode()I

    .line 224
    .line 225
    .line 226
    move-result v13

    .line 227
    invoke-static {v13}, LD1/c;->y(I)I

    .line 228
    .line 229
    .line 230
    move-result v13

    .line 231
    :goto_6
    and-int/2addr v13, v8

    .line 232
    aget-short v14, v3, v13

    .line 233
    .line 234
    int-to-char v14, v14

    .line 235
    const v15, 0xffff

    .line 236
    .line 237
    .line 238
    if-ne v14, v15, :cond_a

    .line 239
    .line 240
    int-to-short v14, v9

    .line 241
    aput-short v14, v3, v13

    .line 242
    .line 243
    if-ge v6, v5, :cond_9

    .line 244
    .line 245
    aput-object v12, v1, v9

    .line 246
    .line 247
    xor-int/lit8 v9, v9, 0x1

    .line 248
    .line 249
    aput-object v10, v1, v9

    .line 250
    .line 251
    :cond_9
    add-int/lit8 v6, v6, 0x1

    .line 252
    .line 253
    goto :goto_7

    .line 254
    :cond_a
    aget-object v15, v1, v14

    .line 255
    .line 256
    invoke-virtual {v12, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v15

    .line 260
    if-eqz v15, :cond_b

    .line 261
    .line 262
    xor-int/lit8 v4, v14, 0x1

    .line 263
    .line 264
    new-instance v9, Lcom/google/android/gms/internal/play_billing/E;

    .line 265
    .line 266
    aget-object v13, v1, v4

    .line 267
    .line 268
    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    invoke-direct {v9, v12, v10, v13}, Lcom/google/android/gms/internal/play_billing/E;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    aput-object v10, v1, v4

    .line 275
    .line 276
    move-object v4, v9

    .line 277
    :goto_7
    add-int/lit8 v5, v5, 0x1

    .line 278
    .line 279
    goto :goto_5

    .line 280
    :cond_b
    add-int/lit8 v13, v13, 0x1

    .line 281
    .line 282
    goto :goto_6

    .line 283
    :cond_c
    if-ne v6, v0, :cond_d

    .line 284
    .line 285
    goto :goto_4

    .line 286
    :cond_d
    new-array v5, v11, [Ljava/lang/Object;

    .line 287
    .line 288
    aput-object v3, v5, v17

    .line 289
    .line 290
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    aput-object v3, v5, v16

    .line 295
    .line 296
    aput-object v4, v5, v7

    .line 297
    .line 298
    move-object v4, v5

    .line 299
    goto/16 :goto_0

    .line 300
    .line 301
    :cond_e
    new-array v3, v6, [I

    .line 302
    .line 303
    invoke-static {v3, v9}, Ljava/util/Arrays;->fill([II)V

    .line 304
    .line 305
    .line 306
    move/from16 v5, v17

    .line 307
    .line 308
    move v6, v5

    .line 309
    :goto_8
    if-ge v5, v0, :cond_12

    .line 310
    .line 311
    add-int v10, v6, v6

    .line 312
    .line 313
    add-int v12, v5, v5

    .line 314
    .line 315
    aget-object v13, v1, v12

    .line 316
    .line 317
    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    xor-int/lit8 v12, v12, 0x1

    .line 321
    .line 322
    aget-object v12, v1, v12

    .line 323
    .line 324
    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v13}, Ljava/lang/Object;->hashCode()I

    .line 328
    .line 329
    .line 330
    move-result v14

    .line 331
    invoke-static {v14}, LD1/c;->y(I)I

    .line 332
    .line 333
    .line 334
    move-result v14

    .line 335
    :goto_9
    and-int/2addr v14, v8

    .line 336
    aget v15, v3, v14

    .line 337
    .line 338
    if-ne v15, v9, :cond_10

    .line 339
    .line 340
    aput v10, v3, v14

    .line 341
    .line 342
    if-ge v6, v5, :cond_f

    .line 343
    .line 344
    aput-object v13, v1, v10

    .line 345
    .line 346
    xor-int/lit8 v10, v10, 0x1

    .line 347
    .line 348
    aput-object v12, v1, v10

    .line 349
    .line 350
    :cond_f
    add-int/lit8 v6, v6, 0x1

    .line 351
    .line 352
    move/from16 v18, v7

    .line 353
    .line 354
    goto :goto_a

    .line 355
    :cond_10
    move/from16 v18, v7

    .line 356
    .line 357
    aget-object v7, v1, v15

    .line 358
    .line 359
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v7

    .line 363
    if-eqz v7, :cond_11

    .line 364
    .line 365
    xor-int/lit8 v4, v15, 0x1

    .line 366
    .line 367
    new-instance v7, Lcom/google/android/gms/internal/play_billing/E;

    .line 368
    .line 369
    aget-object v10, v1, v4

    .line 370
    .line 371
    invoke-static {v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    invoke-direct {v7, v13, v12, v10}, Lcom/google/android/gms/internal/play_billing/E;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 375
    .line 376
    .line 377
    aput-object v12, v1, v4

    .line 378
    .line 379
    move-object v4, v7

    .line 380
    :goto_a
    add-int/lit8 v5, v5, 0x1

    .line 381
    .line 382
    move/from16 v7, v18

    .line 383
    .line 384
    goto :goto_8

    .line 385
    :cond_11
    add-int/lit8 v14, v14, 0x1

    .line 386
    .line 387
    move/from16 v7, v18

    .line 388
    .line 389
    goto :goto_9

    .line 390
    :cond_12
    move/from16 v18, v7

    .line 391
    .line 392
    if-ne v6, v0, :cond_13

    .line 393
    .line 394
    move-object v4, v3

    .line 395
    goto :goto_b

    .line 396
    :cond_13
    new-array v5, v11, [Ljava/lang/Object;

    .line 397
    .line 398
    aput-object v3, v5, v17

    .line 399
    .line 400
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    aput-object v3, v5, v16

    .line 405
    .line 406
    aput-object v4, v5, v18

    .line 407
    .line 408
    move-object v4, v5

    .line 409
    :goto_b
    instance-of v3, v4, [Ljava/lang/Object;

    .line 410
    .line 411
    if-eqz v3, :cond_15

    .line 412
    .line 413
    check-cast v4, [Ljava/lang/Object;

    .line 414
    .line 415
    aget-object v0, v4, v18

    .line 416
    .line 417
    check-cast v0, Lcom/google/android/gms/internal/play_billing/E;

    .line 418
    .line 419
    if-eqz v2, :cond_14

    .line 420
    .line 421
    iput-object v0, v2, Lcom/google/android/gms/internal/play_billing/F;->c:Lcom/google/android/gms/internal/play_billing/E;

    .line 422
    .line 423
    aget-object v0, v4, v17

    .line 424
    .line 425
    aget-object v2, v4, v16

    .line 426
    .line 427
    check-cast v2, Ljava/lang/Integer;

    .line 428
    .line 429
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 430
    .line 431
    .line 432
    move-result v2

    .line 433
    add-int v3, v2, v2

    .line 434
    .line 435
    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    move-object v4, v0

    .line 440
    move v0, v2

    .line 441
    goto :goto_c

    .line 442
    :cond_14
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/E;->a()Ljava/lang/IllegalArgumentException;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    throw v0

    .line 447
    :cond_15
    :goto_c
    new-instance v2, Lcom/google/android/gms/internal/play_billing/O;

    .line 448
    .line 449
    invoke-direct {v2, v0, v4, v1}, Lcom/google/android/gms/internal/play_billing/O;-><init>(ILjava/lang/Object;[Ljava/lang/Object;)V

    .line 450
    .line 451
    .line 452
    return-object v2
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_1

    .line 3
    .line 4
    :cond_0
    :goto_0
    move-object p0, v0

    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_1
    const/4 v1, 0x1

    .line 8
    iget v2, p0, Lcom/google/android/gms/internal/play_billing/O;->f:I

    .line 9
    .line 10
    iget-object v3, p0, Lcom/google/android/gms/internal/play_billing/O;->e:[Ljava/lang/Object;

    .line 11
    .line 12
    if-ne v2, v1, :cond_2

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    aget-object p0, v3, p0

    .line 16
    .line 17
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    aget-object p0, v3, v1

    .line 27
    .line 28
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    goto/16 :goto_4

    .line 32
    .line 33
    :cond_2
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/O;->d:Ljava/lang/Object;

    .line 34
    .line 35
    if-nez p0, :cond_3

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    instance-of v2, p0, [B

    .line 39
    .line 40
    const/4 v4, -0x1

    .line 41
    if-eqz v2, :cond_6

    .line 42
    .line 43
    move-object v2, p0

    .line 44
    check-cast v2, [B

    .line 45
    .line 46
    array-length p0, v2

    .line 47
    add-int/lit8 v5, p0, -0x1

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    invoke-static {p0}, LD1/c;->y(I)I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    :goto_1
    and-int/2addr p0, v5

    .line 58
    aget-byte v4, v2, p0

    .line 59
    .line 60
    const/16 v6, 0xff

    .line 61
    .line 62
    and-int/2addr v4, v6

    .line 63
    if-ne v4, v6, :cond_4

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    aget-object v6, v3, v4

    .line 67
    .line 68
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_5

    .line 73
    .line 74
    xor-int/lit8 p0, v4, 0x1

    .line 75
    .line 76
    aget-object p0, v3, p0

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_5
    add-int/lit8 p0, p0, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_6
    instance-of v2, p0, [S

    .line 83
    .line 84
    if-eqz v2, :cond_9

    .line 85
    .line 86
    move-object v2, p0

    .line 87
    check-cast v2, [S

    .line 88
    .line 89
    array-length p0, v2

    .line 90
    add-int/lit8 v5, p0, -0x1

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    invoke-static {p0}, LD1/c;->y(I)I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    :goto_2
    and-int/2addr p0, v5

    .line 101
    aget-short v4, v2, p0

    .line 102
    .line 103
    int-to-char v4, v4

    .line 104
    const v6, 0xffff

    .line 105
    .line 106
    .line 107
    if-ne v4, v6, :cond_7

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_7
    aget-object v6, v3, v4

    .line 111
    .line 112
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    if-eqz v6, :cond_8

    .line 117
    .line 118
    xor-int/lit8 p0, v4, 0x1

    .line 119
    .line 120
    aget-object p0, v3, p0

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_8
    add-int/lit8 p0, p0, 0x1

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_9
    check-cast p0, [I

    .line 127
    .line 128
    array-length v2, p0

    .line 129
    add-int/2addr v2, v4

    .line 130
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    invoke-static {v5}, LD1/c;->y(I)I

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    :goto_3
    and-int/2addr v5, v2

    .line 139
    aget v6, p0, v5

    .line 140
    .line 141
    if-ne v6, v4, :cond_a

    .line 142
    .line 143
    goto/16 :goto_0

    .line 144
    .line 145
    :cond_a
    aget-object v7, v3, v6

    .line 146
    .line 147
    invoke-virtual {p1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-eqz v7, :cond_c

    .line 152
    .line 153
    xor-int/lit8 p0, v6, 0x1

    .line 154
    .line 155
    aget-object p0, v3, p0

    .line 156
    .line 157
    :goto_4
    if-nez p0, :cond_b

    .line 158
    .line 159
    return-object v0

    .line 160
    :cond_b
    return-object p0

    .line 161
    :cond_c
    add-int/lit8 v5, v5, 0x1

    .line 162
    .line 163
    goto :goto_3
.end method

.method public final size()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/gms/internal/play_billing/O;->f:I

    .line 2
    .line 3
    return p0
.end method
