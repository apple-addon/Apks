.class public final Lcom/google/android/gms/internal/cast/l7;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/cast/r7;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/android/gms/internal/cast/r7<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final i:[I

.field public static final j:Lsun/misc/Unsafe;


# instance fields
.field public final a:[I

.field public final b:[Ljava/lang/Object;

.field public final c:Lcom/google/android/gms/internal/cast/i7;

.field public final d:Z

.field public final e:[I

.field public final f:I

.field public final g:Lcom/google/android/gms/internal/cast/B1;

.field public final h:Lcom/google/android/gms/internal/cast/z6;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/google/android/gms/internal/cast/l7;->i:[I

    .line 5
    .line 6
    invoke-static {}, Lcom/google/android/gms/internal/cast/i;->k()Lsun/misc/Unsafe;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/google/android/gms/internal/cast/l7;->j:Lsun/misc/Unsafe;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>([I[Ljava/lang/Object;Lcom/google/android/gms/internal/cast/i7;[IILcom/google/android/gms/internal/cast/B1;Lcom/google/android/gms/internal/cast/z6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/l7;->b:[Ljava/lang/Object;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    if-eqz p7, :cond_0

    .line 10
    .line 11
    instance-of p2, p3, Lcom/google/android/gms/internal/cast/I6;

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    :cond_0
    iput-boolean p1, p0, Lcom/google/android/gms/internal/cast/l7;->d:Z

    .line 17
    .line 18
    iput-object p4, p0, Lcom/google/android/gms/internal/cast/l7;->e:[I

    .line 19
    .line 20
    iput p5, p0, Lcom/google/android/gms/internal/cast/l7;->f:I

    .line 21
    .line 22
    iput-object p6, p0, Lcom/google/android/gms/internal/cast/l7;->g:Lcom/google/android/gms/internal/cast/B1;

    .line 23
    .line 24
    iput-object p7, p0, Lcom/google/android/gms/internal/cast/l7;->h:Lcom/google/android/gms/internal/cast/z6;

    .line 25
    .line 26
    iput-object p3, p0, Lcom/google/android/gms/internal/cast/l7;->c:Lcom/google/android/gms/internal/cast/i7;

    .line 27
    .line 28
    return-void
.end method

.method public static l(Lcom/google/android/gms/internal/cast/g7;Lcom/google/android/gms/internal/cast/B1;Lcom/google/android/gms/internal/cast/z6;)Lcom/google/android/gms/internal/cast/l7;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    instance-of v1, v0, Lcom/google/android/gms/internal/cast/q7;

    .line 4
    .line 5
    if-eqz v1, :cond_37

    .line 6
    .line 7
    check-cast v0, Lcom/google/android/gms/internal/cast/q7;

    .line 8
    .line 9
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/q7;->b:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const v6, 0xd800

    .line 21
    .line 22
    .line 23
    if-lt v4, v6, :cond_0

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    :goto_0
    add-int/lit8 v7, v4, 0x1

    .line 27
    .line 28
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-lt v4, v6, :cond_1

    .line 33
    .line 34
    move v4, v7

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v7, 0x1

    .line 37
    :cond_1
    add-int/lit8 v4, v7, 0x1

    .line 38
    .line 39
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-lt v7, v6, :cond_3

    .line 44
    .line 45
    and-int/lit16 v7, v7, 0x1fff

    .line 46
    .line 47
    const/16 v9, 0xd

    .line 48
    .line 49
    :goto_1
    add-int/lit8 v10, v4, 0x1

    .line 50
    .line 51
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-lt v4, v6, :cond_2

    .line 56
    .line 57
    and-int/lit16 v4, v4, 0x1fff

    .line 58
    .line 59
    shl-int/2addr v4, v9

    .line 60
    or-int/2addr v7, v4

    .line 61
    add-int/lit8 v9, v9, 0xd

    .line 62
    .line 63
    move v4, v10

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    shl-int/2addr v4, v9

    .line 66
    or-int/2addr v7, v4

    .line 67
    move v4, v10

    .line 68
    :cond_3
    if-nez v7, :cond_4

    .line 69
    .line 70
    sget-object v7, Lcom/google/android/gms/internal/cast/l7;->i:[I

    .line 71
    .line 72
    move v9, v3

    .line 73
    move v10, v9

    .line 74
    move v11, v10

    .line 75
    move v14, v11

    .line 76
    move-object v13, v7

    .line 77
    move v7, v14

    .line 78
    goto/16 :goto_a

    .line 79
    .line 80
    :cond_4
    add-int/lit8 v7, v4, 0x1

    .line 81
    .line 82
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-lt v4, v6, :cond_6

    .line 87
    .line 88
    and-int/lit16 v4, v4, 0x1fff

    .line 89
    .line 90
    const/16 v9, 0xd

    .line 91
    .line 92
    :goto_2
    add-int/lit8 v10, v7, 0x1

    .line 93
    .line 94
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-lt v7, v6, :cond_5

    .line 99
    .line 100
    and-int/lit16 v7, v7, 0x1fff

    .line 101
    .line 102
    shl-int/2addr v7, v9

    .line 103
    or-int/2addr v4, v7

    .line 104
    add-int/lit8 v9, v9, 0xd

    .line 105
    .line 106
    move v7, v10

    .line 107
    goto :goto_2

    .line 108
    :cond_5
    shl-int/2addr v7, v9

    .line 109
    or-int/2addr v4, v7

    .line 110
    move v7, v10

    .line 111
    :cond_6
    add-int/lit8 v9, v7, 0x1

    .line 112
    .line 113
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 114
    .line 115
    .line 116
    move-result v7

    .line 117
    if-lt v7, v6, :cond_8

    .line 118
    .line 119
    and-int/lit16 v7, v7, 0x1fff

    .line 120
    .line 121
    const/16 v10, 0xd

    .line 122
    .line 123
    :goto_3
    add-int/lit8 v11, v9, 0x1

    .line 124
    .line 125
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 126
    .line 127
    .line 128
    move-result v9

    .line 129
    if-lt v9, v6, :cond_7

    .line 130
    .line 131
    and-int/lit16 v9, v9, 0x1fff

    .line 132
    .line 133
    shl-int/2addr v9, v10

    .line 134
    or-int/2addr v7, v9

    .line 135
    add-int/lit8 v10, v10, 0xd

    .line 136
    .line 137
    move v9, v11

    .line 138
    goto :goto_3

    .line 139
    :cond_7
    shl-int/2addr v9, v10

    .line 140
    or-int/2addr v7, v9

    .line 141
    move v9, v11

    .line 142
    :cond_8
    add-int/lit8 v10, v9, 0x1

    .line 143
    .line 144
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 145
    .line 146
    .line 147
    move-result v9

    .line 148
    if-lt v9, v6, :cond_a

    .line 149
    .line 150
    :goto_4
    add-int/lit8 v9, v10, 0x1

    .line 151
    .line 152
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 153
    .line 154
    .line 155
    move-result v10

    .line 156
    if-lt v10, v6, :cond_9

    .line 157
    .line 158
    move v10, v9

    .line 159
    goto :goto_4

    .line 160
    :cond_9
    move v10, v9

    .line 161
    :cond_a
    add-int/lit8 v9, v10, 0x1

    .line 162
    .line 163
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 164
    .line 165
    .line 166
    move-result v10

    .line 167
    if-lt v10, v6, :cond_c

    .line 168
    .line 169
    :goto_5
    add-int/lit8 v10, v9, 0x1

    .line 170
    .line 171
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 172
    .line 173
    .line 174
    move-result v9

    .line 175
    if-lt v9, v6, :cond_b

    .line 176
    .line 177
    move v9, v10

    .line 178
    goto :goto_5

    .line 179
    :cond_b
    move v9, v10

    .line 180
    :cond_c
    add-int/lit8 v10, v9, 0x1

    .line 181
    .line 182
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 183
    .line 184
    .line 185
    move-result v9

    .line 186
    if-lt v9, v6, :cond_e

    .line 187
    .line 188
    and-int/lit16 v9, v9, 0x1fff

    .line 189
    .line 190
    const/16 v11, 0xd

    .line 191
    .line 192
    :goto_6
    add-int/lit8 v12, v10, 0x1

    .line 193
    .line 194
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 195
    .line 196
    .line 197
    move-result v10

    .line 198
    if-lt v10, v6, :cond_d

    .line 199
    .line 200
    and-int/lit16 v10, v10, 0x1fff

    .line 201
    .line 202
    shl-int/2addr v10, v11

    .line 203
    or-int/2addr v9, v10

    .line 204
    add-int/lit8 v11, v11, 0xd

    .line 205
    .line 206
    move v10, v12

    .line 207
    goto :goto_6

    .line 208
    :cond_d
    shl-int/2addr v10, v11

    .line 209
    or-int/2addr v9, v10

    .line 210
    move v10, v12

    .line 211
    :cond_e
    add-int/lit8 v11, v10, 0x1

    .line 212
    .line 213
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 214
    .line 215
    .line 216
    move-result v10

    .line 217
    if-lt v10, v6, :cond_10

    .line 218
    .line 219
    and-int/lit16 v10, v10, 0x1fff

    .line 220
    .line 221
    const/16 v12, 0xd

    .line 222
    .line 223
    :goto_7
    add-int/lit8 v13, v11, 0x1

    .line 224
    .line 225
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 226
    .line 227
    .line 228
    move-result v11

    .line 229
    if-lt v11, v6, :cond_f

    .line 230
    .line 231
    and-int/lit16 v11, v11, 0x1fff

    .line 232
    .line 233
    shl-int/2addr v11, v12

    .line 234
    or-int/2addr v10, v11

    .line 235
    add-int/lit8 v12, v12, 0xd

    .line 236
    .line 237
    move v11, v13

    .line 238
    goto :goto_7

    .line 239
    :cond_f
    shl-int/2addr v11, v12

    .line 240
    or-int/2addr v10, v11

    .line 241
    move v11, v13

    .line 242
    :cond_10
    add-int/lit8 v12, v11, 0x1

    .line 243
    .line 244
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 245
    .line 246
    .line 247
    move-result v11

    .line 248
    if-lt v11, v6, :cond_12

    .line 249
    .line 250
    and-int/lit16 v11, v11, 0x1fff

    .line 251
    .line 252
    const/16 v13, 0xd

    .line 253
    .line 254
    :goto_8
    add-int/lit8 v14, v12, 0x1

    .line 255
    .line 256
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    .line 257
    .line 258
    .line 259
    move-result v12

    .line 260
    if-lt v12, v6, :cond_11

    .line 261
    .line 262
    and-int/lit16 v12, v12, 0x1fff

    .line 263
    .line 264
    shl-int/2addr v12, v13

    .line 265
    or-int/2addr v11, v12

    .line 266
    add-int/lit8 v13, v13, 0xd

    .line 267
    .line 268
    move v12, v14

    .line 269
    goto :goto_8

    .line 270
    :cond_11
    shl-int/2addr v12, v13

    .line 271
    or-int/2addr v11, v12

    .line 272
    move v12, v14

    .line 273
    :cond_12
    add-int/lit8 v13, v12, 0x1

    .line 274
    .line 275
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    .line 276
    .line 277
    .line 278
    move-result v12

    .line 279
    if-lt v12, v6, :cond_14

    .line 280
    .line 281
    and-int/lit16 v12, v12, 0x1fff

    .line 282
    .line 283
    const/16 v14, 0xd

    .line 284
    .line 285
    :goto_9
    add-int/lit8 v15, v13, 0x1

    .line 286
    .line 287
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    .line 288
    .line 289
    .line 290
    move-result v13

    .line 291
    if-lt v13, v6, :cond_13

    .line 292
    .line 293
    and-int/lit16 v13, v13, 0x1fff

    .line 294
    .line 295
    shl-int/2addr v13, v14

    .line 296
    or-int/2addr v12, v13

    .line 297
    add-int/lit8 v14, v14, 0xd

    .line 298
    .line 299
    move v13, v15

    .line 300
    goto :goto_9

    .line 301
    :cond_13
    shl-int/2addr v13, v14

    .line 302
    or-int/2addr v12, v13

    .line 303
    move v13, v15

    .line 304
    :cond_14
    add-int v14, v12, v10

    .line 305
    .line 306
    add-int/2addr v14, v11

    .line 307
    add-int v11, v4, v4

    .line 308
    .line 309
    add-int/2addr v11, v7

    .line 310
    new-array v7, v14, [I

    .line 311
    .line 312
    move-object v14, v7

    .line 313
    move v7, v4

    .line 314
    move v4, v13

    .line 315
    move-object v13, v14

    .line 316
    move v14, v12

    .line 317
    :goto_a
    sget-object v12, Lcom/google/android/gms/internal/cast/l7;->j:Lsun/misc/Unsafe;

    .line 318
    .line 319
    iget-object v15, v0, Lcom/google/android/gms/internal/cast/q7;->a:Lcom/google/android/gms/internal/cast/i7;

    .line 320
    .line 321
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    move-result-object v15

    .line 325
    add-int/2addr v10, v14

    .line 326
    add-int v3, v9, v9

    .line 327
    .line 328
    mul-int/lit8 v9, v9, 0x3

    .line 329
    .line 330
    new-array v9, v9, [I

    .line 331
    .line 332
    new-array v3, v3, [Ljava/lang/Object;

    .line 333
    .line 334
    move/from16 v18, v14

    .line 335
    .line 336
    const/16 v16, 0x0

    .line 337
    .line 338
    const/16 v17, 0x0

    .line 339
    .line 340
    :goto_b
    if-ge v4, v2, :cond_36

    .line 341
    .line 342
    add-int/lit8 v19, v4, 0x1

    .line 343
    .line 344
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 345
    .line 346
    .line 347
    move-result v4

    .line 348
    if-lt v4, v6, :cond_16

    .line 349
    .line 350
    and-int/lit16 v4, v4, 0x1fff

    .line 351
    .line 352
    move/from16 v8, v19

    .line 353
    .line 354
    const/16 v19, 0xd

    .line 355
    .line 356
    :goto_c
    add-int/lit8 v20, v8, 0x1

    .line 357
    .line 358
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 359
    .line 360
    .line 361
    move-result v8

    .line 362
    if-lt v8, v6, :cond_15

    .line 363
    .line 364
    and-int/lit16 v8, v8, 0x1fff

    .line 365
    .line 366
    shl-int v8, v8, v19

    .line 367
    .line 368
    or-int/2addr v4, v8

    .line 369
    add-int/lit8 v19, v19, 0xd

    .line 370
    .line 371
    move/from16 v8, v20

    .line 372
    .line 373
    goto :goto_c

    .line 374
    :cond_15
    shl-int v8, v8, v19

    .line 375
    .line 376
    or-int/2addr v4, v8

    .line 377
    move/from16 v8, v20

    .line 378
    .line 379
    goto :goto_d

    .line 380
    :cond_16
    move/from16 v8, v19

    .line 381
    .line 382
    :goto_d
    add-int/lit8 v19, v8, 0x1

    .line 383
    .line 384
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 385
    .line 386
    .line 387
    move-result v8

    .line 388
    if-lt v8, v6, :cond_18

    .line 389
    .line 390
    and-int/lit16 v8, v8, 0x1fff

    .line 391
    .line 392
    move/from16 v5, v19

    .line 393
    .line 394
    const/16 v19, 0xd

    .line 395
    .line 396
    :goto_e
    add-int/lit8 v21, v5, 0x1

    .line 397
    .line 398
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    if-lt v5, v6, :cond_17

    .line 403
    .line 404
    and-int/lit16 v5, v5, 0x1fff

    .line 405
    .line 406
    shl-int v5, v5, v19

    .line 407
    .line 408
    or-int/2addr v8, v5

    .line 409
    add-int/lit8 v19, v19, 0xd

    .line 410
    .line 411
    move/from16 v5, v21

    .line 412
    .line 413
    goto :goto_e

    .line 414
    :cond_17
    shl-int v5, v5, v19

    .line 415
    .line 416
    or-int/2addr v8, v5

    .line 417
    move/from16 v5, v21

    .line 418
    .line 419
    goto :goto_f

    .line 420
    :cond_18
    move/from16 v5, v19

    .line 421
    .line 422
    :goto_f
    and-int/lit16 v6, v8, 0x400

    .line 423
    .line 424
    if-eqz v6, :cond_19

    .line 425
    .line 426
    add-int/lit8 v6, v16, 0x1

    .line 427
    .line 428
    aput v17, v13, v16

    .line 429
    .line 430
    move/from16 v16, v6

    .line 431
    .line 432
    :cond_19
    and-int/lit16 v6, v8, 0xff

    .line 433
    .line 434
    move/from16 v21, v2

    .line 435
    .line 436
    and-int/lit16 v2, v8, 0x800

    .line 437
    .line 438
    move/from16 v22, v2

    .line 439
    .line 440
    iget-object v2, v0, Lcom/google/android/gms/internal/cast/q7;->c:[Ljava/lang/Object;

    .line 441
    .line 442
    move-object/from16 v23, v2

    .line 443
    .line 444
    const/16 v2, 0x33

    .line 445
    .line 446
    if-lt v6, v2, :cond_23

    .line 447
    .line 448
    add-int/lit8 v2, v5, 0x1

    .line 449
    .line 450
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 451
    .line 452
    .line 453
    move-result v5

    .line 454
    move/from16 v24, v2

    .line 455
    .line 456
    const v2, 0xd800

    .line 457
    .line 458
    .line 459
    if-lt v5, v2, :cond_1b

    .line 460
    .line 461
    and-int/lit16 v5, v5, 0x1fff

    .line 462
    .line 463
    move/from16 v27, v24

    .line 464
    .line 465
    move/from16 v24, v5

    .line 466
    .line 467
    move/from16 v5, v27

    .line 468
    .line 469
    const/16 v27, 0xd

    .line 470
    .line 471
    :goto_10
    add-int/lit8 v28, v5, 0x1

    .line 472
    .line 473
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 474
    .line 475
    .line 476
    move-result v5

    .line 477
    if-lt v5, v2, :cond_1a

    .line 478
    .line 479
    and-int/lit16 v2, v5, 0x1fff

    .line 480
    .line 481
    shl-int v2, v2, v27

    .line 482
    .line 483
    or-int v24, v24, v2

    .line 484
    .line 485
    add-int/lit8 v27, v27, 0xd

    .line 486
    .line 487
    move/from16 v5, v28

    .line 488
    .line 489
    const v2, 0xd800

    .line 490
    .line 491
    .line 492
    goto :goto_10

    .line 493
    :cond_1a
    shl-int v2, v5, v27

    .line 494
    .line 495
    or-int v5, v24, v2

    .line 496
    .line 497
    move/from16 v2, v28

    .line 498
    .line 499
    goto :goto_11

    .line 500
    :cond_1b
    move/from16 v2, v24

    .line 501
    .line 502
    :goto_11
    move/from16 v24, v2

    .line 503
    .line 504
    add-int/lit8 v2, v6, -0x33

    .line 505
    .line 506
    move-object/from16 v27, v3

    .line 507
    .line 508
    const/16 v3, 0x9

    .line 509
    .line 510
    if-eq v2, v3, :cond_1c

    .line 511
    .line 512
    const/16 v3, 0x11

    .line 513
    .line 514
    if-ne v2, v3, :cond_1d

    .line 515
    .line 516
    :cond_1c
    const/4 v3, 0x1

    .line 517
    goto :goto_14

    .line 518
    :cond_1d
    const/16 v3, 0xc

    .line 519
    .line 520
    if-ne v2, v3, :cond_20

    .line 521
    .line 522
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/q7;->c()I

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    const/4 v3, 0x1

    .line 527
    if-eq v2, v3, :cond_1f

    .line 528
    .line 529
    if-eqz v22, :cond_1e

    .line 530
    .line 531
    goto :goto_12

    .line 532
    :cond_1e
    const/4 v2, 0x0

    .line 533
    goto :goto_15

    .line 534
    :cond_1f
    :goto_12
    add-int/lit8 v2, v11, 0x1

    .line 535
    .line 536
    div-int/lit8 v20, v17, 0x3

    .line 537
    .line 538
    add-int v20, v20, v20

    .line 539
    .line 540
    add-int/lit8 v20, v20, 0x1

    .line 541
    .line 542
    aget-object v11, v23, v11

    .line 543
    .line 544
    aput-object v11, v27, v20

    .line 545
    .line 546
    :goto_13
    move v11, v2

    .line 547
    :cond_20
    move/from16 v2, v22

    .line 548
    .line 549
    goto :goto_15

    .line 550
    :goto_14
    add-int/lit8 v2, v11, 0x1

    .line 551
    .line 552
    div-int/lit8 v20, v17, 0x3

    .line 553
    .line 554
    add-int v20, v20, v20

    .line 555
    .line 556
    add-int/lit8 v25, v20, 0x1

    .line 557
    .line 558
    aget-object v3, v23, v11

    .line 559
    .line 560
    aput-object v3, v27, v25

    .line 561
    .line 562
    goto :goto_13

    .line 563
    :goto_15
    add-int/2addr v5, v5

    .line 564
    aget-object v3, v23, v5

    .line 565
    .line 566
    move/from16 v22, v2

    .line 567
    .line 568
    instance-of v2, v3, Ljava/lang/reflect/Field;

    .line 569
    .line 570
    if-eqz v2, :cond_21

    .line 571
    .line 572
    check-cast v3, Ljava/lang/reflect/Field;

    .line 573
    .line 574
    goto :goto_16

    .line 575
    :cond_21
    check-cast v3, Ljava/lang/String;

    .line 576
    .line 577
    invoke-static {v15, v3}, Lcom/google/android/gms/internal/cast/l7;->m(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 578
    .line 579
    .line 580
    move-result-object v3

    .line 581
    aput-object v3, v23, v5

    .line 582
    .line 583
    :goto_16
    invoke-virtual {v12, v3}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 584
    .line 585
    .line 586
    move-result-wide v2

    .line 587
    long-to-int v2, v2

    .line 588
    add-int/lit8 v5, v5, 0x1

    .line 589
    .line 590
    aget-object v3, v23, v5

    .line 591
    .line 592
    move/from16 v25, v2

    .line 593
    .line 594
    instance-of v2, v3, Ljava/lang/reflect/Field;

    .line 595
    .line 596
    if-eqz v2, :cond_22

    .line 597
    .line 598
    check-cast v3, Ljava/lang/reflect/Field;

    .line 599
    .line 600
    goto :goto_17

    .line 601
    :cond_22
    check-cast v3, Ljava/lang/String;

    .line 602
    .line 603
    invoke-static {v15, v3}, Lcom/google/android/gms/internal/cast/l7;->m(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 604
    .line 605
    .line 606
    move-result-object v3

    .line 607
    aput-object v3, v23, v5

    .line 608
    .line 609
    :goto_17
    invoke-virtual {v12, v3}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 610
    .line 611
    .line 612
    move-result-wide v2

    .line 613
    long-to-int v2, v2

    .line 614
    move-object/from16 v26, v1

    .line 615
    .line 616
    move v1, v2

    .line 617
    move/from16 v2, v22

    .line 618
    .line 619
    move/from16 v5, v24

    .line 620
    .line 621
    move/from16 v3, v25

    .line 622
    .line 623
    move/from16 v25, v4

    .line 624
    .line 625
    const/4 v4, 0x0

    .line 626
    goto/16 :goto_23

    .line 627
    .line 628
    :cond_23
    move-object/from16 v27, v3

    .line 629
    .line 630
    add-int/lit8 v2, v11, 0x1

    .line 631
    .line 632
    aget-object v3, v23, v11

    .line 633
    .line 634
    check-cast v3, Ljava/lang/String;

    .line 635
    .line 636
    invoke-static {v15, v3}, Lcom/google/android/gms/internal/cast/l7;->m(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 637
    .line 638
    .line 639
    move-result-object v3

    .line 640
    move/from16 v24, v2

    .line 641
    .line 642
    const/16 v2, 0x9

    .line 643
    .line 644
    if-eq v6, v2, :cond_24

    .line 645
    .line 646
    const/16 v2, 0x11

    .line 647
    .line 648
    if-ne v6, v2, :cond_25

    .line 649
    .line 650
    :cond_24
    move/from16 v25, v4

    .line 651
    .line 652
    const/4 v4, 0x1

    .line 653
    goto/16 :goto_1d

    .line 654
    .line 655
    :cond_25
    const/16 v2, 0x1b

    .line 656
    .line 657
    if-eq v6, v2, :cond_2d

    .line 658
    .line 659
    const/16 v2, 0x31

    .line 660
    .line 661
    if-ne v6, v2, :cond_26

    .line 662
    .line 663
    add-int/lit8 v11, v11, 0x2

    .line 664
    .line 665
    move/from16 v25, v4

    .line 666
    .line 667
    const/4 v4, 0x1

    .line 668
    goto/16 :goto_1c

    .line 669
    .line 670
    :cond_26
    const/16 v2, 0xc

    .line 671
    .line 672
    if-eq v6, v2, :cond_2a

    .line 673
    .line 674
    const/16 v2, 0x1e

    .line 675
    .line 676
    if-eq v6, v2, :cond_2a

    .line 677
    .line 678
    const/16 v2, 0x2c

    .line 679
    .line 680
    if-ne v6, v2, :cond_27

    .line 681
    .line 682
    goto :goto_19

    .line 683
    :cond_27
    const/16 v2, 0x32

    .line 684
    .line 685
    if-ne v6, v2, :cond_29

    .line 686
    .line 687
    add-int/lit8 v2, v11, 0x2

    .line 688
    .line 689
    add-int/lit8 v25, v18, 0x1

    .line 690
    .line 691
    aput v17, v13, v18

    .line 692
    .line 693
    div-int/lit8 v18, v17, 0x3

    .line 694
    .line 695
    aget-object v24, v23, v24

    .line 696
    .line 697
    add-int v18, v18, v18

    .line 698
    .line 699
    aput-object v24, v27, v18

    .line 700
    .line 701
    if-eqz v22, :cond_28

    .line 702
    .line 703
    add-int/lit8 v18, v18, 0x1

    .line 704
    .line 705
    add-int/lit8 v11, v11, 0x3

    .line 706
    .line 707
    aget-object v2, v23, v2

    .line 708
    .line 709
    aput-object v2, v27, v18

    .line 710
    .line 711
    move/from16 v20, v5

    .line 712
    .line 713
    move/from16 v2, v22

    .line 714
    .line 715
    move/from16 v18, v25

    .line 716
    .line 717
    :goto_18
    move/from16 v25, v4

    .line 718
    .line 719
    goto :goto_1f

    .line 720
    :cond_28
    move v11, v2

    .line 721
    move/from16 v20, v5

    .line 722
    .line 723
    move/from16 v18, v25

    .line 724
    .line 725
    const/4 v2, 0x0

    .line 726
    goto :goto_18

    .line 727
    :cond_29
    move/from16 v25, v4

    .line 728
    .line 729
    const/4 v4, 0x1

    .line 730
    goto :goto_1e

    .line 731
    :cond_2a
    :goto_19
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/q7;->c()I

    .line 732
    .line 733
    .line 734
    move-result v2

    .line 735
    move/from16 v25, v4

    .line 736
    .line 737
    const/4 v4, 0x1

    .line 738
    if-eq v2, v4, :cond_2c

    .line 739
    .line 740
    if-eqz v22, :cond_2b

    .line 741
    .line 742
    goto :goto_1a

    .line 743
    :cond_2b
    move/from16 v20, v5

    .line 744
    .line 745
    move/from16 v11, v24

    .line 746
    .line 747
    const/4 v2, 0x0

    .line 748
    goto :goto_1f

    .line 749
    :cond_2c
    :goto_1a
    add-int/lit8 v11, v11, 0x2

    .line 750
    .line 751
    div-int/lit8 v2, v17, 0x3

    .line 752
    .line 753
    add-int/2addr v2, v2

    .line 754
    add-int/2addr v2, v4

    .line 755
    aget-object v20, v23, v24

    .line 756
    .line 757
    aput-object v20, v27, v2

    .line 758
    .line 759
    :goto_1b
    move/from16 v20, v5

    .line 760
    .line 761
    move/from16 v2, v22

    .line 762
    .line 763
    goto :goto_1f

    .line 764
    :cond_2d
    move/from16 v25, v4

    .line 765
    .line 766
    const/4 v4, 0x1

    .line 767
    add-int/lit8 v11, v11, 0x2

    .line 768
    .line 769
    :goto_1c
    div-int/lit8 v2, v17, 0x3

    .line 770
    .line 771
    add-int/2addr v2, v2

    .line 772
    add-int/2addr v2, v4

    .line 773
    aget-object v20, v23, v24

    .line 774
    .line 775
    aput-object v20, v27, v2

    .line 776
    .line 777
    goto :goto_1b

    .line 778
    :goto_1d
    div-int/lit8 v2, v17, 0x3

    .line 779
    .line 780
    add-int/2addr v2, v2

    .line 781
    add-int/2addr v2, v4

    .line 782
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 783
    .line 784
    .line 785
    move-result-object v11

    .line 786
    aput-object v11, v27, v2

    .line 787
    .line 788
    :goto_1e
    move/from16 v20, v5

    .line 789
    .line 790
    move/from16 v2, v22

    .line 791
    .line 792
    move/from16 v11, v24

    .line 793
    .line 794
    :goto_1f
    invoke-virtual {v12, v3}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 795
    .line 796
    .line 797
    move-result-wide v4

    .line 798
    long-to-int v3, v4

    .line 799
    and-int/lit16 v4, v8, 0x1000

    .line 800
    .line 801
    const v5, 0xfffff

    .line 802
    .line 803
    .line 804
    if-eqz v4, :cond_31

    .line 805
    .line 806
    const/16 v4, 0x11

    .line 807
    .line 808
    if-gt v6, v4, :cond_31

    .line 809
    .line 810
    add-int/lit8 v5, v20, 0x1

    .line 811
    .line 812
    move/from16 v4, v20

    .line 813
    .line 814
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 815
    .line 816
    .line 817
    move-result v4

    .line 818
    move/from16 v20, v2

    .line 819
    .line 820
    const v2, 0xd800

    .line 821
    .line 822
    .line 823
    if-lt v4, v2, :cond_2f

    .line 824
    .line 825
    and-int/lit16 v4, v4, 0x1fff

    .line 826
    .line 827
    const/16 v19, 0xd

    .line 828
    .line 829
    :goto_20
    add-int/lit8 v24, v5, 0x1

    .line 830
    .line 831
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 832
    .line 833
    .line 834
    move-result v5

    .line 835
    if-lt v5, v2, :cond_2e

    .line 836
    .line 837
    and-int/lit16 v5, v5, 0x1fff

    .line 838
    .line 839
    shl-int v5, v5, v19

    .line 840
    .line 841
    or-int/2addr v4, v5

    .line 842
    add-int/lit8 v19, v19, 0xd

    .line 843
    .line 844
    move/from16 v5, v24

    .line 845
    .line 846
    goto :goto_20

    .line 847
    :cond_2e
    shl-int v5, v5, v19

    .line 848
    .line 849
    or-int/2addr v4, v5

    .line 850
    move/from16 v5, v24

    .line 851
    .line 852
    :cond_2f
    add-int v19, v7, v7

    .line 853
    .line 854
    div-int/lit8 v24, v4, 0x20

    .line 855
    .line 856
    add-int v24, v24, v19

    .line 857
    .line 858
    aget-object v2, v23, v24

    .line 859
    .line 860
    move-object/from16 v26, v1

    .line 861
    .line 862
    instance-of v1, v2, Ljava/lang/reflect/Field;

    .line 863
    .line 864
    if-eqz v1, :cond_30

    .line 865
    .line 866
    check-cast v2, Ljava/lang/reflect/Field;

    .line 867
    .line 868
    goto :goto_21

    .line 869
    :cond_30
    check-cast v2, Ljava/lang/String;

    .line 870
    .line 871
    invoke-static {v15, v2}, Lcom/google/android/gms/internal/cast/l7;->m(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 872
    .line 873
    .line 874
    move-result-object v2

    .line 875
    aput-object v2, v23, v24

    .line 876
    .line 877
    :goto_21
    invoke-virtual {v12, v2}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 878
    .line 879
    .line 880
    move-result-wide v1

    .line 881
    long-to-int v1, v1

    .line 882
    rem-int/lit8 v4, v4, 0x20

    .line 883
    .line 884
    move v2, v1

    .line 885
    goto :goto_22

    .line 886
    :cond_31
    move-object/from16 v26, v1

    .line 887
    .line 888
    move/from16 v4, v20

    .line 889
    .line 890
    move/from16 v20, v2

    .line 891
    .line 892
    move v2, v5

    .line 893
    move v5, v4

    .line 894
    const/4 v4, 0x0

    .line 895
    :goto_22
    const/16 v1, 0x12

    .line 896
    .line 897
    if-lt v6, v1, :cond_32

    .line 898
    .line 899
    const/16 v1, 0x31

    .line 900
    .line 901
    if-gt v6, v1, :cond_32

    .line 902
    .line 903
    add-int/lit8 v1, v10, 0x1

    .line 904
    .line 905
    aput v3, v13, v10

    .line 906
    .line 907
    move v10, v1

    .line 908
    :cond_32
    move v1, v2

    .line 909
    move/from16 v2, v20

    .line 910
    .line 911
    :goto_23
    add-int/lit8 v20, v17, 0x1

    .line 912
    .line 913
    aput v25, v9, v17

    .line 914
    .line 915
    add-int/lit8 v23, v17, 0x2

    .line 916
    .line 917
    move/from16 v24, v1

    .line 918
    .line 919
    and-int/lit16 v1, v8, 0x200

    .line 920
    .line 921
    if-eqz v1, :cond_33

    .line 922
    .line 923
    const/high16 v1, 0x20000000

    .line 924
    .line 925
    goto :goto_24

    .line 926
    :cond_33
    const/4 v1, 0x0

    .line 927
    :goto_24
    and-int/lit16 v8, v8, 0x100

    .line 928
    .line 929
    if-eqz v8, :cond_34

    .line 930
    .line 931
    const/high16 v8, 0x10000000

    .line 932
    .line 933
    goto :goto_25

    .line 934
    :cond_34
    const/4 v8, 0x0

    .line 935
    :goto_25
    if-eqz v2, :cond_35

    .line 936
    .line 937
    const/high16 v2, -0x80000000

    .line 938
    .line 939
    goto :goto_26

    .line 940
    :cond_35
    const/4 v2, 0x0

    .line 941
    :goto_26
    shl-int/lit8 v6, v6, 0x14

    .line 942
    .line 943
    or-int/2addr v1, v8

    .line 944
    or-int/2addr v1, v2

    .line 945
    or-int/2addr v1, v6

    .line 946
    or-int/2addr v1, v3

    .line 947
    aput v1, v9, v20

    .line 948
    .line 949
    add-int/lit8 v17, v17, 0x3

    .line 950
    .line 951
    shl-int/lit8 v1, v4, 0x14

    .line 952
    .line 953
    or-int v1, v1, v24

    .line 954
    .line 955
    aput v1, v9, v23

    .line 956
    .line 957
    move v4, v5

    .line 958
    move/from16 v2, v21

    .line 959
    .line 960
    move-object/from16 v1, v26

    .line 961
    .line 962
    move-object/from16 v3, v27

    .line 963
    .line 964
    const v6, 0xd800

    .line 965
    .line 966
    .line 967
    goto/16 :goto_b

    .line 968
    .line 969
    :cond_36
    move-object/from16 v27, v3

    .line 970
    .line 971
    new-instance v1, Lcom/google/android/gms/internal/cast/l7;

    .line 972
    .line 973
    iget-object v12, v0, Lcom/google/android/gms/internal/cast/q7;->a:Lcom/google/android/gms/internal/cast/i7;

    .line 974
    .line 975
    move-object/from16 v15, p1

    .line 976
    .line 977
    move-object/from16 v16, p2

    .line 978
    .line 979
    move-object v10, v9

    .line 980
    move-object/from16 v11, v27

    .line 981
    .line 982
    move-object v9, v1

    .line 983
    invoke-direct/range {v9 .. v16}, Lcom/google/android/gms/internal/cast/l7;-><init>([I[Ljava/lang/Object;Lcom/google/android/gms/internal/cast/i7;[IILcom/google/android/gms/internal/cast/B1;Lcom/google/android/gms/internal/cast/z6;)V

    .line 984
    .line 985
    .line 986
    return-object v9

    .line 987
    :cond_37
    check-cast v0, Lcom/google/android/gms/internal/cast/c;

    .line 988
    .line 989
    const/4 v0, 0x0

    .line 990
    throw v0
.end method

.method public static m(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 6

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    array-length v2, v1

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_1

    .line 14
    .line 15
    aget-object v4, v1, v3

    .line 16
    .line 17
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    return-object v4

    .line 28
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance v2, Ljava/lang/RuntimeException;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/16 v3, 0xb

    .line 42
    .line 43
    invoke-static {v3, p1}, LA/c;->c(ILjava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    add-int/2addr v3, v4

    .line 56
    add-int/lit8 v3, v3, 0x1d

    .line 57
    .line 58
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    new-instance v5, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    add-int/2addr v3, v4

    .line 65
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 66
    .line 67
    .line 68
    const-string v3, "Field "

    .line 69
    .line 70
    const-string v4, " for "

    .line 71
    .line 72
    invoke-static {v5, v3, p1, v4, p0}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-string p0, " not found. Known fields are "

    .line 76
    .line 77
    invoke-static {v5, p0, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-direct {v2, p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    throw v2
.end method

.method public static r(I)I
    .locals 0

    .line 1
    ushr-int/lit8 p0, p0, 0x14

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0xff

    .line 4
    .line 5
    return p0
.end method

.method public static s(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p0, Lcom/google/android/gms/internal/cast/K6;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Lcom/google/android/gms/internal/cast/K6;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/K6;->m()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static t(JLjava/lang/Object;)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static u(JLjava/lang/Object;)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Long;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method


# virtual methods
.method public final a()Lcom/google/android/gms/internal/cast/K6;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/l7;->c:Lcom/google/android/gms/internal/cast/i7;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/gms/internal/cast/K6;

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/android/gms/internal/cast/K6;->l(ILcom/google/android/gms/internal/cast/K6;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/google/android/gms/internal/cast/K6;

    .line 12
    .line 13
    return-object p0
.end method

.method public final b(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-ge v1, v3, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/cast/l7;->q(I)I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const v4, 0xfffff

    .line 13
    .line 14
    .line 15
    and-int v5, v3, v4

    .line 16
    .line 17
    invoke-static {v3}, Lcom/google/android/gms/internal/cast/l7;->r(I)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    int-to-long v5, v5

    .line 22
    packed-switch v3, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :pswitch_0
    add-int/lit8 v3, v1, 0x2

    .line 28
    .line 29
    aget v2, v2, v3

    .line 30
    .line 31
    and-int/2addr v2, v4

    .line 32
    int-to-long v2, v2

    .line 33
    invoke-static {v2, v3, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-static {v2, v3, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-ne v4, v2, :cond_2

    .line 42
    .line 43
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/cast/s7;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_0

    .line 56
    .line 57
    goto/16 :goto_3

    .line 58
    .line 59
    :pswitch_1
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/cast/s7;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    goto :goto_1

    .line 72
    :pswitch_2
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/cast/s7;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    :goto_1
    if-nez v2, :cond_0

    .line 85
    .line 86
    goto/16 :goto_3

    .line 87
    .line 88
    :pswitch_3
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_2

    .line 93
    .line 94
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/cast/s7;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_2

    .line 107
    .line 108
    goto/16 :goto_2

    .line 109
    .line 110
    :pswitch_4
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_2

    .line 115
    .line 116
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 117
    .line 118
    .line 119
    move-result-wide v2

    .line 120
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v4

    .line 124
    cmp-long v2, v2, v4

    .line 125
    .line 126
    if-nez v2, :cond_2

    .line 127
    .line 128
    goto/16 :goto_2

    .line 129
    .line 130
    :pswitch_5
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_2

    .line 135
    .line 136
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    if-ne v2, v3, :cond_2

    .line 145
    .line 146
    goto/16 :goto_2

    .line 147
    .line 148
    :pswitch_6
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-eqz v2, :cond_2

    .line 153
    .line 154
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 155
    .line 156
    .line 157
    move-result-wide v2

    .line 158
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 159
    .line 160
    .line 161
    move-result-wide v4

    .line 162
    cmp-long v2, v2, v4

    .line 163
    .line 164
    if-nez v2, :cond_2

    .line 165
    .line 166
    goto/16 :goto_2

    .line 167
    .line 168
    :pswitch_7
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-eqz v2, :cond_2

    .line 173
    .line 174
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-ne v2, v3, :cond_2

    .line 183
    .line 184
    goto/16 :goto_2

    .line 185
    .line 186
    :pswitch_8
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_2

    .line 191
    .line 192
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    if-ne v2, v3, :cond_2

    .line 201
    .line 202
    goto/16 :goto_2

    .line 203
    .line 204
    :pswitch_9
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_2

    .line 209
    .line 210
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    if-ne v2, v3, :cond_2

    .line 219
    .line 220
    goto/16 :goto_2

    .line 221
    .line 222
    :pswitch_a
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-eqz v2, :cond_2

    .line 227
    .line 228
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/cast/s7;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    if-eqz v2, :cond_2

    .line 241
    .line 242
    goto/16 :goto_2

    .line 243
    .line 244
    :pswitch_b
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-eqz v2, :cond_2

    .line 249
    .line 250
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/cast/s7;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    if-eqz v2, :cond_2

    .line 263
    .line 264
    goto/16 :goto_2

    .line 265
    .line 266
    :pswitch_c
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    if-eqz v2, :cond_2

    .line 271
    .line 272
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/cast/s7;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    if-eqz v2, :cond_2

    .line 285
    .line 286
    goto/16 :goto_2

    .line 287
    .line 288
    :pswitch_d
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_2

    .line 293
    .line 294
    sget-object v2, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 295
    .line 296
    invoke-virtual {v2, v5, v6, p1}, Lcom/google/android/gms/internal/cast/h;->b(JLjava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v3

    .line 300
    invoke-virtual {v2, v5, v6, p2}, Lcom/google/android/gms/internal/cast/h;->b(JLjava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    if-ne v3, v2, :cond_2

    .line 305
    .line 306
    goto/16 :goto_2

    .line 307
    .line 308
    :pswitch_e
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    if-eqz v2, :cond_2

    .line 313
    .line 314
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    if-ne v2, v3, :cond_2

    .line 323
    .line 324
    goto/16 :goto_2

    .line 325
    .line 326
    :pswitch_f
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 327
    .line 328
    .line 329
    move-result v2

    .line 330
    if-eqz v2, :cond_2

    .line 331
    .line 332
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 333
    .line 334
    .line 335
    move-result-wide v2

    .line 336
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 337
    .line 338
    .line 339
    move-result-wide v4

    .line 340
    cmp-long v2, v2, v4

    .line 341
    .line 342
    if-nez v2, :cond_2

    .line 343
    .line 344
    goto/16 :goto_2

    .line 345
    .line 346
    :pswitch_10
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_2

    .line 351
    .line 352
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 357
    .line 358
    .line 359
    move-result v3

    .line 360
    if-ne v2, v3, :cond_2

    .line 361
    .line 362
    goto :goto_2

    .line 363
    :pswitch_11
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    if-eqz v2, :cond_2

    .line 368
    .line 369
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 370
    .line 371
    .line 372
    move-result-wide v2

    .line 373
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 374
    .line 375
    .line 376
    move-result-wide v4

    .line 377
    cmp-long v2, v2, v4

    .line 378
    .line 379
    if-nez v2, :cond_2

    .line 380
    .line 381
    goto :goto_2

    .line 382
    :pswitch_12
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    if-eqz v2, :cond_2

    .line 387
    .line 388
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 389
    .line 390
    .line 391
    move-result-wide v2

    .line 392
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 393
    .line 394
    .line 395
    move-result-wide v4

    .line 396
    cmp-long v2, v2, v4

    .line 397
    .line 398
    if-nez v2, :cond_2

    .line 399
    .line 400
    goto :goto_2

    .line 401
    :pswitch_13
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    if-eqz v2, :cond_2

    .line 406
    .line 407
    sget-object v2, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 408
    .line 409
    invoke-virtual {v2, v5, v6, p1}, Lcom/google/android/gms/internal/cast/h;->d(JLjava/lang/Object;)F

    .line 410
    .line 411
    .line 412
    move-result v3

    .line 413
    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 414
    .line 415
    .line 416
    move-result v3

    .line 417
    invoke-virtual {v2, v5, v6, p2}, Lcom/google/android/gms/internal/cast/h;->d(JLjava/lang/Object;)F

    .line 418
    .line 419
    .line 420
    move-result v2

    .line 421
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    if-ne v3, v2, :cond_2

    .line 426
    .line 427
    goto :goto_2

    .line 428
    :pswitch_14
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/cast/l7;->v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    if-eqz v2, :cond_2

    .line 433
    .line 434
    sget-object v2, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 435
    .line 436
    invoke-virtual {v2, v5, v6, p1}, Lcom/google/android/gms/internal/cast/h;->f(JLjava/lang/Object;)D

    .line 437
    .line 438
    .line 439
    move-result-wide v3

    .line 440
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 441
    .line 442
    .line 443
    move-result-wide v3

    .line 444
    invoke-virtual {v2, v5, v6, p2}, Lcom/google/android/gms/internal/cast/h;->f(JLjava/lang/Object;)D

    .line 445
    .line 446
    .line 447
    move-result-wide v5

    .line 448
    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 449
    .line 450
    .line 451
    move-result-wide v5

    .line 452
    cmp-long v2, v3, v5

    .line 453
    .line 454
    if-nez v2, :cond_2

    .line 455
    .line 456
    :cond_0
    :goto_2
    add-int/lit8 v1, v1, 0x3

    .line 457
    .line 458
    goto/16 :goto_0

    .line 459
    .line 460
    :cond_1
    iget-object v1, p1, Lcom/google/android/gms/internal/cast/K6;->zzc:Lcom/google/android/gms/internal/cast/d;

    .line 461
    .line 462
    iget-object v2, p2, Lcom/google/android/gms/internal/cast/K6;->zzc:Lcom/google/android/gms/internal/cast/d;

    .line 463
    .line 464
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/cast/d;->equals(Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result v1

    .line 468
    if-nez v1, :cond_3

    .line 469
    .line 470
    :cond_2
    :goto_3
    return v0

    .line 471
    :cond_3
    iget-boolean p0, p0, Lcom/google/android/gms/internal/cast/l7;->d:Z

    .line 472
    .line 473
    if-eqz p0, :cond_4

    .line 474
    .line 475
    check-cast p1, Lcom/google/android/gms/internal/cast/I6;

    .line 476
    .line 477
    iget-object p0, p1, Lcom/google/android/gms/internal/cast/I6;->zzb:Lcom/google/android/gms/internal/cast/C6;

    .line 478
    .line 479
    check-cast p2, Lcom/google/android/gms/internal/cast/I6;

    .line 480
    .line 481
    iget-object p1, p2, Lcom/google/android/gms/internal/cast/I6;->zzb:Lcom/google/android/gms/internal/cast/C6;

    .line 482
    .line 483
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/C6;->equals(Ljava/lang/Object;)Z

    .line 484
    .line 485
    .line 486
    move-result p0

    .line 487
    return p0

    .line 488
    :cond_4
    const/4 p0, 0x1

    .line 489
    return p0

    .line 490
    nop

    .line 491
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 12

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/cast/l7;->s(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_a

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 12
    .line 13
    array-length v2, v1

    .line 14
    if-ge v0, v2, :cond_7

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/cast/l7;->q(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const v3, 0xfffff

    .line 21
    .line 22
    .line 23
    and-int v4, v2, v3

    .line 24
    .line 25
    invoke-static {v2}, Lcom/google/android/gms/internal/cast/l7;->r(I)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    aget v5, v1, v0

    .line 30
    .line 31
    int-to-long v8, v4

    .line 32
    packed-switch v2, :pswitch_data_0

    .line 33
    .line 34
    .line 35
    :cond_0
    :goto_1
    move-object v7, p1

    .line 36
    goto/16 :goto_4

    .line 37
    .line 38
    :pswitch_0
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->o(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :pswitch_1
    invoke-virtual {p0, v5, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v8, v9, p1, v2}, Lcom/google/android/gms/internal/cast/i;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v2, v0, 0x2

    .line 56
    .line 57
    aget v1, v1, v2

    .line 58
    .line 59
    and-int/2addr v1, v3

    .line 60
    int-to-long v1, v1

    .line 61
    invoke-static {v5, v1, v2, p1}, Lcom/google/android/gms/internal/cast/i;->f(IJLjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :pswitch_2
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->o(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :pswitch_3
    invoke-virtual {p0, v5, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_0

    .line 74
    .line 75
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v8, v9, p1, v2}, Lcom/google/android/gms/internal/cast/i;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    add-int/lit8 v2, v0, 0x2

    .line 83
    .line 84
    aget v1, v1, v2

    .line 85
    .line 86
    and-int/2addr v1, v3

    .line 87
    int-to-long v1, v1

    .line 88
    invoke-static {v5, v1, v2, p1}, Lcom/google/android/gms/internal/cast/i;->f(IJLjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :pswitch_4
    sget-object v1, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 93
    .line 94
    invoke-static {v8, v9, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v1, Lcom/google/android/gms/internal/cast/d7;

    .line 103
    .line 104
    check-cast v2, Lcom/google/android/gms/internal/cast/d7;

    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-nez v3, :cond_3

    .line 111
    .line 112
    iget-boolean v3, v1, Lcom/google/android/gms/internal/cast/d7;->a:Z

    .line 113
    .line 114
    if-nez v3, :cond_2

    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-eqz v3, :cond_1

    .line 121
    .line 122
    new-instance v1, Lcom/google/android/gms/internal/cast/d7;

    .line 123
    .line 124
    invoke-direct {v1}, Lcom/google/android/gms/internal/cast/d7;-><init>()V

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_1
    new-instance v3, Lcom/google/android/gms/internal/cast/d7;

    .line 129
    .line 130
    invoke-direct {v3, v1}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    .line 131
    .line 132
    .line 133
    const/4 v1, 0x1

    .line 134
    iput-boolean v1, v3, Lcom/google/android/gms/internal/cast/d7;->a:Z

    .line 135
    .line 136
    move-object v1, v3

    .line 137
    :cond_2
    :goto_2
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/d7;->b()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    if-nez v3, :cond_3

    .line 145
    .line 146
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/cast/d7;->putAll(Ljava/util/Map;)V

    .line 147
    .line 148
    .line 149
    :cond_3
    invoke-static {v8, v9, p1, v1}, Lcom/google/android/gms/internal/cast/i;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :pswitch_5
    invoke-static {v8, v9, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    check-cast v1, Lcom/google/android/gms/internal/cast/P6;

    .line 158
    .line 159
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    check-cast v2, Lcom/google/android/gms/internal/cast/P6;

    .line 164
    .line 165
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    if-lez v3, :cond_5

    .line 174
    .line 175
    if-lez v4, :cond_5

    .line 176
    .line 177
    invoke-interface {v1}, Lcom/google/android/gms/internal/cast/P6;->a()Z

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    if-nez v5, :cond_4

    .line 182
    .line 183
    add-int/2addr v4, v3

    .line 184
    invoke-interface {v1, v4}, Lcom/google/android/gms/internal/cast/P6;->m(I)Lcom/google/android/gms/internal/cast/P6;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    :cond_4
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 189
    .line 190
    .line 191
    :cond_5
    if-gtz v3, :cond_6

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_6
    move-object v2, v1

    .line 195
    :goto_3
    invoke-static {v8, v9, p1, v2}, Lcom/google/android/gms/internal/cast/i;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    goto/16 :goto_1

    .line 199
    .line 200
    :pswitch_6
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->n(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    goto/16 :goto_1

    .line 204
    .line 205
    :pswitch_7
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    if-eqz v1, :cond_0

    .line 210
    .line 211
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 212
    .line 213
    .line 214
    move-result-wide v1

    .line 215
    invoke-static {p1, v8, v9, v1, v2}, Lcom/google/android/gms/internal/cast/i;->h(Ljava/lang/Object;JJ)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    goto/16 :goto_1

    .line 222
    .line 223
    :pswitch_8
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-eqz v1, :cond_0

    .line 228
    .line 229
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/cast/i;->f(IJLjava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    goto/16 :goto_1

    .line 240
    .line 241
    :pswitch_9
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    if-eqz v1, :cond_0

    .line 246
    .line 247
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 248
    .line 249
    .line 250
    move-result-wide v1

    .line 251
    invoke-static {p1, v8, v9, v1, v2}, Lcom/google/android/gms/internal/cast/i;->h(Ljava/lang/Object;JJ)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    goto/16 :goto_1

    .line 258
    .line 259
    :pswitch_a
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    if-eqz v1, :cond_0

    .line 264
    .line 265
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/cast/i;->f(IJLjava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    goto/16 :goto_1

    .line 276
    .line 277
    :pswitch_b
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v1

    .line 281
    if-eqz v1, :cond_0

    .line 282
    .line 283
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/cast/i;->f(IJLjava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    goto/16 :goto_1

    .line 294
    .line 295
    :pswitch_c
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    if-eqz v1, :cond_0

    .line 300
    .line 301
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/cast/i;->f(IJLjava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    goto/16 :goto_1

    .line 312
    .line 313
    :pswitch_d
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    if-eqz v1, :cond_0

    .line 318
    .line 319
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    invoke-static {v8, v9, p1, v1}, Lcom/google/android/gms/internal/cast/i;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    goto/16 :goto_1

    .line 330
    .line 331
    :pswitch_e
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->n(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    goto/16 :goto_1

    .line 335
    .line 336
    :pswitch_f
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    if-eqz v1, :cond_0

    .line 341
    .line 342
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-static {v8, v9, p1, v1}, Lcom/google/android/gms/internal/cast/i;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    goto/16 :goto_1

    .line 353
    .line 354
    :pswitch_10
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v1

    .line 358
    if-eqz v1, :cond_0

    .line 359
    .line 360
    sget-object v1, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 361
    .line 362
    invoke-virtual {v1, v8, v9, p2}, Lcom/google/android/gms/internal/cast/h;->b(JLjava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    invoke-virtual {v1, v2, v8, v9, p1}, Lcom/google/android/gms/internal/cast/h;->c(ZJLjava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    goto/16 :goto_1

    .line 373
    .line 374
    :pswitch_11
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v1

    .line 378
    if-eqz v1, :cond_0

    .line 379
    .line 380
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/cast/i;->f(IJLjava/lang/Object;)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    goto/16 :goto_1

    .line 391
    .line 392
    :pswitch_12
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    if-eqz v1, :cond_0

    .line 397
    .line 398
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 399
    .line 400
    .line 401
    move-result-wide v1

    .line 402
    invoke-static {p1, v8, v9, v1, v2}, Lcom/google/android/gms/internal/cast/i;->h(Ljava/lang/Object;JJ)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    goto/16 :goto_1

    .line 409
    .line 410
    :pswitch_13
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    if-eqz v1, :cond_0

    .line 415
    .line 416
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 417
    .line 418
    .line 419
    move-result v1

    .line 420
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/cast/i;->f(IJLjava/lang/Object;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    goto/16 :goto_1

    .line 427
    .line 428
    :pswitch_14
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-result v1

    .line 432
    if-eqz v1, :cond_0

    .line 433
    .line 434
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 435
    .line 436
    .line 437
    move-result-wide v1

    .line 438
    invoke-static {p1, v8, v9, v1, v2}, Lcom/google/android/gms/internal/cast/i;->h(Ljava/lang/Object;JJ)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    goto/16 :goto_1

    .line 445
    .line 446
    :pswitch_15
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    move-result v1

    .line 450
    if-eqz v1, :cond_0

    .line 451
    .line 452
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 453
    .line 454
    .line 455
    move-result-wide v1

    .line 456
    invoke-static {p1, v8, v9, v1, v2}, Lcom/google/android/gms/internal/cast/i;->h(Ljava/lang/Object;JJ)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    goto/16 :goto_1

    .line 463
    .line 464
    :pswitch_16
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result v1

    .line 468
    if-eqz v1, :cond_0

    .line 469
    .line 470
    sget-object v1, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 471
    .line 472
    invoke-virtual {v1, v8, v9, p2}, Lcom/google/android/gms/internal/cast/h;->d(JLjava/lang/Object;)F

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    invoke-virtual {v1, p1, v8, v9, v2}, Lcom/google/android/gms/internal/cast/h;->e(Ljava/lang/Object;JF)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 480
    .line 481
    .line 482
    goto/16 :goto_1

    .line 483
    .line 484
    :pswitch_17
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    move-result v1

    .line 488
    if-eqz v1, :cond_0

    .line 489
    .line 490
    sget-object v6, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 491
    .line 492
    invoke-virtual {v6, v8, v9, p2}, Lcom/google/android/gms/internal/cast/h;->f(JLjava/lang/Object;)D

    .line 493
    .line 494
    .line 495
    move-result-wide v10

    .line 496
    move-object v7, p1

    .line 497
    invoke-virtual/range {v6 .. v11}, Lcom/google/android/gms/internal/cast/h;->g(Ljava/lang/Object;JD)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {p0, v0, v7}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 501
    .line 502
    .line 503
    :goto_4
    add-int/lit8 v0, v0, 0x3

    .line 504
    .line 505
    move-object p1, v7

    .line 506
    goto/16 :goto_0

    .line 507
    .line 508
    :cond_7
    move-object v7, p1

    .line 509
    invoke-static {v7, p2}, Lcom/google/android/gms/internal/cast/s7;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 510
    .line 511
    .line 512
    iget-boolean p0, p0, Lcom/google/android/gms/internal/cast/l7;->d:Z

    .line 513
    .line 514
    if-eqz p0, :cond_9

    .line 515
    .line 516
    check-cast p2, Lcom/google/android/gms/internal/cast/I6;

    .line 517
    .line 518
    iget-object p0, p2, Lcom/google/android/gms/internal/cast/I6;->zzb:Lcom/google/android/gms/internal/cast/C6;

    .line 519
    .line 520
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/C6;->a:Lcom/google/android/gms/internal/cast/t7;

    .line 521
    .line 522
    invoke-virtual {p0}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 523
    .line 524
    .line 525
    move-result p0

    .line 526
    if-eqz p0, :cond_8

    .line 527
    .line 528
    goto :goto_5

    .line 529
    :cond_8
    move-object p1, v7

    .line 530
    check-cast p1, Lcom/google/android/gms/internal/cast/I6;

    .line 531
    .line 532
    const/4 p0, 0x0

    .line 533
    throw p0

    .line 534
    :cond_9
    :goto_5
    return-void

    .line 535
    :cond_a
    move-object v7, p1

    .line 536
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 537
    .line 538
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object p1

    .line 542
    const-string p2, "Mutating immutable message: "

    .line 543
    .line 544
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object p1

    .line 548
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 549
    .line 550
    .line 551
    throw p0

    .line 552
    nop

    .line 553
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Lcom/google/android/gms/internal/cast/K6;)I
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v6, 0x1

    .line 6
    sget-object v7, Lcom/google/android/gms/internal/cast/l7;->j:Lsun/misc/Unsafe;

    .line 7
    .line 8
    const/4 v8, 0x0

    .line 9
    const v9, 0xfffff

    .line 10
    .line 11
    .line 12
    move v2, v8

    .line 13
    move v4, v2

    .line 14
    move v10, v4

    .line 15
    move v3, v9

    .line 16
    :goto_0
    iget-object v5, v0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 17
    .line 18
    array-length v11, v5

    .line 19
    if-ge v2, v11, :cond_1d

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->q(I)I

    .line 22
    .line 23
    .line 24
    move-result v11

    .line 25
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/l7;->r(I)I

    .line 26
    .line 27
    .line 28
    move-result v13

    .line 29
    aget v14, v5, v2

    .line 30
    .line 31
    add-int/lit8 v15, v2, 0x2

    .line 32
    .line 33
    aget v5, v5, v15

    .line 34
    .line 35
    and-int v15, v5, v9

    .line 36
    .line 37
    const/16 v16, 0x0

    .line 38
    .line 39
    const/16 v12, 0x11

    .line 40
    .line 41
    if-gt v13, v12, :cond_2

    .line 42
    .line 43
    if-eq v15, v3, :cond_1

    .line 44
    .line 45
    if-ne v15, v9, :cond_0

    .line 46
    .line 47
    move v4, v8

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    int-to-long v3, v15

    .line 50
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    move v4, v3

    .line 55
    :goto_1
    move v3, v15

    .line 56
    :cond_1
    ushr-int/lit8 v5, v5, 0x14

    .line 57
    .line 58
    shl-int v5, v6, v5

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    move v5, v8

    .line 62
    :goto_2
    and-int/2addr v11, v9

    .line 63
    sget-object v12, Lcom/google/android/gms/internal/cast/D6;->zzJ:Lcom/google/android/gms/internal/cast/D6;

    .line 64
    .line 65
    invoke-virtual {v12}, Lcom/google/android/gms/internal/cast/D6;->a()I

    .line 66
    .line 67
    .line 68
    move-result v12

    .line 69
    if-lt v13, v12, :cond_3

    .line 70
    .line 71
    sget-object v12, Lcom/google/android/gms/internal/cast/D6;->zzW:Lcom/google/android/gms/internal/cast/D6;

    .line 72
    .line 73
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    :cond_3
    int-to-long v11, v11

    .line 77
    const/16 v15, 0x8

    .line 78
    .line 79
    const/4 v9, 0x4

    .line 80
    const/16 v17, 0x3f

    .line 81
    .line 82
    packed-switch v13, :pswitch_data_0

    .line 83
    .line 84
    .line 85
    goto/16 :goto_1a

    .line 86
    .line 87
    :pswitch_0
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-eqz v5, :cond_1c

    .line 92
    .line 93
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    check-cast v5, Lcom/google/android/gms/internal/cast/i7;

    .line 98
    .line 99
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 100
    .line 101
    .line 102
    move-result-object v9

    .line 103
    sget-object v11, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 104
    .line 105
    shl-int/lit8 v11, v14, 0x3

    .line 106
    .line 107
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 108
    .line 109
    .line 110
    move-result v11

    .line 111
    add-int/2addr v11, v11

    .line 112
    check-cast v5, Lcom/google/android/gms/internal/cast/j6;

    .line 113
    .line 114
    invoke-virtual {v5, v9}, Lcom/google/android/gms/internal/cast/j6;->d(Lcom/google/android/gms/internal/cast/r7;)I

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    :goto_3
    add-int/2addr v5, v11

    .line 119
    :goto_4
    add-int/2addr v10, v5

    .line 120
    goto/16 :goto_1a

    .line 121
    .line 122
    :pswitch_1
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-eqz v5, :cond_1c

    .line 127
    .line 128
    shl-int/lit8 v5, v14, 0x3

    .line 129
    .line 130
    invoke-static {v11, v12, v1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 131
    .line 132
    .line 133
    move-result-wide v11

    .line 134
    add-long v13, v11, v11

    .line 135
    .line 136
    shr-long v11, v11, v17

    .line 137
    .line 138
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    xor-long/2addr v11, v13

    .line 143
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/cast/v6;->c(J)I

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    :goto_5
    add-int/2addr v9, v5

    .line 148
    add-int/2addr v10, v9

    .line 149
    goto/16 :goto_1a

    .line 150
    .line 151
    :pswitch_2
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    if-eqz v5, :cond_1c

    .line 156
    .line 157
    shl-int/lit8 v5, v14, 0x3

    .line 158
    .line 159
    invoke-static {v11, v12, v1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    add-int v11, v9, v9

    .line 164
    .line 165
    shr-int/lit8 v9, v9, 0x1f

    .line 166
    .line 167
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 168
    .line 169
    .line 170
    move-result v5

    .line 171
    xor-int/2addr v9, v11

    .line 172
    invoke-static {v9, v5, v10}, LJ3/t;->c(III)I

    .line 173
    .line 174
    .line 175
    move-result v10

    .line 176
    goto/16 :goto_1a

    .line 177
    .line 178
    :pswitch_3
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_1c

    .line 183
    .line 184
    shl-int/lit8 v5, v14, 0x3

    .line 185
    .line 186
    invoke-static {v5, v15, v10}, LJ3/t;->c(III)I

    .line 187
    .line 188
    .line 189
    move-result v10

    .line 190
    goto/16 :goto_1a

    .line 191
    .line 192
    :pswitch_4
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    if-eqz v5, :cond_1c

    .line 197
    .line 198
    shl-int/lit8 v5, v14, 0x3

    .line 199
    .line 200
    invoke-static {v5, v9, v10}, LJ3/t;->c(III)I

    .line 201
    .line 202
    .line 203
    move-result v10

    .line 204
    goto/16 :goto_1a

    .line 205
    .line 206
    :pswitch_5
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    if-eqz v5, :cond_1c

    .line 211
    .line 212
    shl-int/lit8 v5, v14, 0x3

    .line 213
    .line 214
    invoke-static {v11, v12, v1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 215
    .line 216
    .line 217
    move-result v9

    .line 218
    int-to-long v11, v9

    .line 219
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 220
    .line 221
    .line 222
    move-result v5

    .line 223
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/cast/v6;->c(J)I

    .line 224
    .line 225
    .line 226
    move-result v9

    .line 227
    goto :goto_5

    .line 228
    :pswitch_6
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    if-eqz v5, :cond_1c

    .line 233
    .line 234
    shl-int/lit8 v5, v14, 0x3

    .line 235
    .line 236
    invoke-static {v11, v12, v1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 237
    .line 238
    .line 239
    move-result v9

    .line 240
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    invoke-static {v9, v5, v10}, LJ3/t;->c(III)I

    .line 245
    .line 246
    .line 247
    move-result v10

    .line 248
    goto/16 :goto_1a

    .line 249
    .line 250
    :pswitch_7
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    if-eqz v5, :cond_1c

    .line 255
    .line 256
    shl-int/lit8 v5, v14, 0x3

    .line 257
    .line 258
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v9

    .line 262
    check-cast v9, Lcom/google/android/gms/internal/cast/s6;

    .line 263
    .line 264
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    invoke-virtual {v9}, Lcom/google/android/gms/internal/cast/s6;->f()I

    .line 269
    .line 270
    .line 271
    move-result v9

    .line 272
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 273
    .line 274
    .line 275
    move-result v11

    .line 276
    :goto_6
    add-int/2addr v11, v9

    .line 277
    add-int/2addr v11, v5

    .line 278
    add-int/2addr v10, v11

    .line 279
    goto/16 :goto_1a

    .line 280
    .line 281
    :pswitch_8
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v5

    .line 285
    if-eqz v5, :cond_1c

    .line 286
    .line 287
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 292
    .line 293
    .line 294
    move-result-object v9

    .line 295
    invoke-static {v14, v5, v9}, Lcom/google/android/gms/internal/cast/s7;->z(ILjava/lang/Object;Lcom/google/android/gms/internal/cast/r7;)I

    .line 296
    .line 297
    .line 298
    move-result v5

    .line 299
    goto/16 :goto_4

    .line 300
    .line 301
    :pswitch_9
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    if-eqz v5, :cond_1c

    .line 306
    .line 307
    shl-int/lit8 v5, v14, 0x3

    .line 308
    .line 309
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    instance-of v11, v9, Lcom/google/android/gms/internal/cast/s6;

    .line 314
    .line 315
    if-eqz v11, :cond_4

    .line 316
    .line 317
    check-cast v9, Lcom/google/android/gms/internal/cast/s6;

    .line 318
    .line 319
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 320
    .line 321
    .line 322
    move-result v5

    .line 323
    invoke-virtual {v9}, Lcom/google/android/gms/internal/cast/s6;->f()I

    .line 324
    .line 325
    .line 326
    move-result v9

    .line 327
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 328
    .line 329
    .line 330
    move-result v11

    .line 331
    goto :goto_6

    .line 332
    :cond_4
    check-cast v9, Ljava/lang/String;

    .line 333
    .line 334
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->d(Ljava/lang/String;)I

    .line 339
    .line 340
    .line 341
    move-result v9

    .line 342
    goto/16 :goto_5

    .line 343
    .line 344
    :pswitch_a
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v5

    .line 348
    if-eqz v5, :cond_1c

    .line 349
    .line 350
    shl-int/lit8 v5, v14, 0x3

    .line 351
    .line 352
    invoke-static {v5, v6, v10}, LJ3/t;->c(III)I

    .line 353
    .line 354
    .line 355
    move-result v10

    .line 356
    goto/16 :goto_1a

    .line 357
    .line 358
    :pswitch_b
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v5

    .line 362
    if-eqz v5, :cond_1c

    .line 363
    .line 364
    shl-int/lit8 v5, v14, 0x3

    .line 365
    .line 366
    invoke-static {v5, v9, v10}, LJ3/t;->c(III)I

    .line 367
    .line 368
    .line 369
    move-result v10

    .line 370
    goto/16 :goto_1a

    .line 371
    .line 372
    :pswitch_c
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v5

    .line 376
    if-eqz v5, :cond_1c

    .line 377
    .line 378
    shl-int/lit8 v5, v14, 0x3

    .line 379
    .line 380
    invoke-static {v5, v15, v10}, LJ3/t;->c(III)I

    .line 381
    .line 382
    .line 383
    move-result v10

    .line 384
    goto/16 :goto_1a

    .line 385
    .line 386
    :pswitch_d
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v5

    .line 390
    if-eqz v5, :cond_1c

    .line 391
    .line 392
    shl-int/lit8 v5, v14, 0x3

    .line 393
    .line 394
    invoke-static {v11, v12, v1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 395
    .line 396
    .line 397
    move-result v9

    .line 398
    int-to-long v11, v9

    .line 399
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 400
    .line 401
    .line 402
    move-result v5

    .line 403
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/cast/v6;->c(J)I

    .line 404
    .line 405
    .line 406
    move-result v9

    .line 407
    goto/16 :goto_5

    .line 408
    .line 409
    :pswitch_e
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v5

    .line 413
    if-eqz v5, :cond_1c

    .line 414
    .line 415
    shl-int/lit8 v5, v14, 0x3

    .line 416
    .line 417
    invoke-static {v11, v12, v1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 418
    .line 419
    .line 420
    move-result-wide v11

    .line 421
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 422
    .line 423
    .line 424
    move-result v5

    .line 425
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/cast/v6;->c(J)I

    .line 426
    .line 427
    .line 428
    move-result v9

    .line 429
    goto/16 :goto_5

    .line 430
    .line 431
    :pswitch_f
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    move-result v5

    .line 435
    if-eqz v5, :cond_1c

    .line 436
    .line 437
    shl-int/lit8 v5, v14, 0x3

    .line 438
    .line 439
    invoke-static {v11, v12, v1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 440
    .line 441
    .line 442
    move-result-wide v11

    .line 443
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 444
    .line 445
    .line 446
    move-result v5

    .line 447
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/cast/v6;->c(J)I

    .line 448
    .line 449
    .line 450
    move-result v9

    .line 451
    goto/16 :goto_5

    .line 452
    .line 453
    :pswitch_10
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move-result v5

    .line 457
    if-eqz v5, :cond_1c

    .line 458
    .line 459
    shl-int/lit8 v5, v14, 0x3

    .line 460
    .line 461
    invoke-static {v5, v9, v10}, LJ3/t;->c(III)I

    .line 462
    .line 463
    .line 464
    move-result v10

    .line 465
    goto/16 :goto_1a

    .line 466
    .line 467
    :pswitch_11
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    move-result v5

    .line 471
    if-eqz v5, :cond_1c

    .line 472
    .line 473
    shl-int/lit8 v5, v14, 0x3

    .line 474
    .line 475
    invoke-static {v5, v15, v10}, LJ3/t;->c(III)I

    .line 476
    .line 477
    .line 478
    move-result v10

    .line 479
    goto/16 :goto_1a

    .line 480
    .line 481
    :pswitch_12
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v5

    .line 485
    div-int/lit8 v9, v2, 0x3

    .line 486
    .line 487
    iget-object v11, v0, Lcom/google/android/gms/internal/cast/l7;->b:[Ljava/lang/Object;

    .line 488
    .line 489
    add-int/2addr v9, v9

    .line 490
    aget-object v9, v11, v9

    .line 491
    .line 492
    check-cast v5, Lcom/google/android/gms/internal/cast/d7;

    .line 493
    .line 494
    check-cast v9, Lcom/google/android/gms/internal/cast/c7;

    .line 495
    .line 496
    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 497
    .line 498
    .line 499
    move-result v9

    .line 500
    if-nez v9, :cond_1c

    .line 501
    .line 502
    invoke-virtual {v5}, Lcom/google/android/gms/internal/cast/d7;->entrySet()Ljava/util/Set;

    .line 503
    .line 504
    .line 505
    move-result-object v5

    .line 506
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 507
    .line 508
    .line 509
    move-result-object v5

    .line 510
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 511
    .line 512
    .line 513
    move-result v9

    .line 514
    if-nez v9, :cond_5

    .line 515
    .line 516
    goto/16 :goto_1a

    .line 517
    .line 518
    :cond_5
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    check-cast v0, Ljava/util/Map$Entry;

    .line 523
    .line 524
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    throw v16

    .line 531
    :pswitch_13
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v5

    .line 535
    check-cast v5, Ljava/util/List;

    .line 536
    .line 537
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 538
    .line 539
    .line 540
    move-result-object v9

    .line 541
    sget-object v11, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 542
    .line 543
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 544
    .line 545
    .line 546
    move-result v11

    .line 547
    if-nez v11, :cond_6

    .line 548
    .line 549
    move v13, v8

    .line 550
    goto :goto_8

    .line 551
    :cond_6
    move v12, v8

    .line 552
    move v13, v12

    .line 553
    :goto_7
    if-ge v12, v11, :cond_7

    .line 554
    .line 555
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v15

    .line 559
    check-cast v15, Lcom/google/android/gms/internal/cast/i7;

    .line 560
    .line 561
    shl-int/lit8 v16, v14, 0x3

    .line 562
    .line 563
    invoke-static/range {v16 .. v16}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 564
    .line 565
    .line 566
    move-result v16

    .line 567
    add-int v16, v16, v16

    .line 568
    .line 569
    check-cast v15, Lcom/google/android/gms/internal/cast/j6;

    .line 570
    .line 571
    invoke-virtual {v15, v9}, Lcom/google/android/gms/internal/cast/j6;->d(Lcom/google/android/gms/internal/cast/r7;)I

    .line 572
    .line 573
    .line 574
    move-result v15

    .line 575
    add-int v15, v15, v16

    .line 576
    .line 577
    add-int/2addr v13, v15

    .line 578
    add-int/2addr v12, v6

    .line 579
    goto :goto_7

    .line 580
    :cond_7
    :goto_8
    add-int/2addr v10, v13

    .line 581
    goto/16 :goto_1a

    .line 582
    .line 583
    :pswitch_14
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    move-result-object v5

    .line 587
    check-cast v5, Ljava/util/List;

    .line 588
    .line 589
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->s(Ljava/util/List;)I

    .line 590
    .line 591
    .line 592
    move-result v5

    .line 593
    if-lez v5, :cond_1c

    .line 594
    .line 595
    shl-int/lit8 v9, v14, 0x3

    .line 596
    .line 597
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 598
    .line 599
    .line 600
    move-result v9

    .line 601
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 602
    .line 603
    .line 604
    move-result v11

    .line 605
    goto/16 :goto_6

    .line 606
    .line 607
    :pswitch_15
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object v5

    .line 611
    check-cast v5, Ljava/util/List;

    .line 612
    .line 613
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->w(Ljava/util/List;)I

    .line 614
    .line 615
    .line 616
    move-result v5

    .line 617
    if-lez v5, :cond_1c

    .line 618
    .line 619
    shl-int/lit8 v9, v14, 0x3

    .line 620
    .line 621
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 622
    .line 623
    .line 624
    move-result v9

    .line 625
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 626
    .line 627
    .line 628
    move-result v11

    .line 629
    goto/16 :goto_6

    .line 630
    .line 631
    :pswitch_16
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v5

    .line 635
    check-cast v5, Ljava/util/List;

    .line 636
    .line 637
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 638
    .line 639
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 640
    .line 641
    .line 642
    move-result v5

    .line 643
    mul-int/2addr v5, v15

    .line 644
    if-lez v5, :cond_1c

    .line 645
    .line 646
    shl-int/lit8 v9, v14, 0x3

    .line 647
    .line 648
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 649
    .line 650
    .line 651
    move-result v9

    .line 652
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 653
    .line 654
    .line 655
    move-result v11

    .line 656
    goto/16 :goto_6

    .line 657
    .line 658
    :pswitch_17
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 659
    .line 660
    .line 661
    move-result-object v5

    .line 662
    check-cast v5, Ljava/util/List;

    .line 663
    .line 664
    sget-object v11, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 665
    .line 666
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 667
    .line 668
    .line 669
    move-result v5

    .line 670
    mul-int/2addr v5, v9

    .line 671
    if-lez v5, :cond_1c

    .line 672
    .line 673
    shl-int/lit8 v9, v14, 0x3

    .line 674
    .line 675
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 676
    .line 677
    .line 678
    move-result v9

    .line 679
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 680
    .line 681
    .line 682
    move-result v11

    .line 683
    goto/16 :goto_6

    .line 684
    .line 685
    :pswitch_18
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 686
    .line 687
    .line 688
    move-result-object v5

    .line 689
    check-cast v5, Ljava/util/List;

    .line 690
    .line 691
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->t(Ljava/util/List;)I

    .line 692
    .line 693
    .line 694
    move-result v5

    .line 695
    if-lez v5, :cond_1c

    .line 696
    .line 697
    shl-int/lit8 v9, v14, 0x3

    .line 698
    .line 699
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 700
    .line 701
    .line 702
    move-result v9

    .line 703
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 704
    .line 705
    .line 706
    move-result v11

    .line 707
    goto/16 :goto_6

    .line 708
    .line 709
    :pswitch_19
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 710
    .line 711
    .line 712
    move-result-object v5

    .line 713
    check-cast v5, Ljava/util/List;

    .line 714
    .line 715
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->v(Ljava/util/List;)I

    .line 716
    .line 717
    .line 718
    move-result v5

    .line 719
    if-lez v5, :cond_1c

    .line 720
    .line 721
    shl-int/lit8 v9, v14, 0x3

    .line 722
    .line 723
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 724
    .line 725
    .line 726
    move-result v9

    .line 727
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 728
    .line 729
    .line 730
    move-result v11

    .line 731
    goto/16 :goto_6

    .line 732
    .line 733
    :pswitch_1a
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v5

    .line 737
    check-cast v5, Ljava/util/List;

    .line 738
    .line 739
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 740
    .line 741
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 742
    .line 743
    .line 744
    move-result v5

    .line 745
    if-lez v5, :cond_1c

    .line 746
    .line 747
    shl-int/lit8 v9, v14, 0x3

    .line 748
    .line 749
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 750
    .line 751
    .line 752
    move-result v9

    .line 753
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 754
    .line 755
    .line 756
    move-result v11

    .line 757
    goto/16 :goto_6

    .line 758
    .line 759
    :pswitch_1b
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 760
    .line 761
    .line 762
    move-result-object v5

    .line 763
    check-cast v5, Ljava/util/List;

    .line 764
    .line 765
    sget-object v11, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 766
    .line 767
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 768
    .line 769
    .line 770
    move-result v5

    .line 771
    mul-int/2addr v5, v9

    .line 772
    if-lez v5, :cond_1c

    .line 773
    .line 774
    shl-int/lit8 v9, v14, 0x3

    .line 775
    .line 776
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 777
    .line 778
    .line 779
    move-result v9

    .line 780
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 781
    .line 782
    .line 783
    move-result v11

    .line 784
    goto/16 :goto_6

    .line 785
    .line 786
    :pswitch_1c
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 787
    .line 788
    .line 789
    move-result-object v5

    .line 790
    check-cast v5, Ljava/util/List;

    .line 791
    .line 792
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 793
    .line 794
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 795
    .line 796
    .line 797
    move-result v5

    .line 798
    mul-int/2addr v5, v15

    .line 799
    if-lez v5, :cond_1c

    .line 800
    .line 801
    shl-int/lit8 v9, v14, 0x3

    .line 802
    .line 803
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 804
    .line 805
    .line 806
    move-result v9

    .line 807
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 808
    .line 809
    .line 810
    move-result v11

    .line 811
    goto/16 :goto_6

    .line 812
    .line 813
    :pswitch_1d
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v5

    .line 817
    check-cast v5, Ljava/util/List;

    .line 818
    .line 819
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->u(Ljava/util/List;)I

    .line 820
    .line 821
    .line 822
    move-result v5

    .line 823
    if-lez v5, :cond_1c

    .line 824
    .line 825
    shl-int/lit8 v9, v14, 0x3

    .line 826
    .line 827
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 828
    .line 829
    .line 830
    move-result v9

    .line 831
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 832
    .line 833
    .line 834
    move-result v11

    .line 835
    goto/16 :goto_6

    .line 836
    .line 837
    :pswitch_1e
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 838
    .line 839
    .line 840
    move-result-object v5

    .line 841
    check-cast v5, Ljava/util/List;

    .line 842
    .line 843
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->r(Ljava/util/List;)I

    .line 844
    .line 845
    .line 846
    move-result v5

    .line 847
    if-lez v5, :cond_1c

    .line 848
    .line 849
    shl-int/lit8 v9, v14, 0x3

    .line 850
    .line 851
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 852
    .line 853
    .line 854
    move-result v9

    .line 855
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 856
    .line 857
    .line 858
    move-result v11

    .line 859
    goto/16 :goto_6

    .line 860
    .line 861
    :pswitch_1f
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 862
    .line 863
    .line 864
    move-result-object v5

    .line 865
    check-cast v5, Ljava/util/List;

    .line 866
    .line 867
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->q(Ljava/util/List;)I

    .line 868
    .line 869
    .line 870
    move-result v5

    .line 871
    if-lez v5, :cond_1c

    .line 872
    .line 873
    shl-int/lit8 v9, v14, 0x3

    .line 874
    .line 875
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 876
    .line 877
    .line 878
    move-result v9

    .line 879
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 880
    .line 881
    .line 882
    move-result v11

    .line 883
    goto/16 :goto_6

    .line 884
    .line 885
    :pswitch_20
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 886
    .line 887
    .line 888
    move-result-object v5

    .line 889
    check-cast v5, Ljava/util/List;

    .line 890
    .line 891
    sget-object v11, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 892
    .line 893
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 894
    .line 895
    .line 896
    move-result v5

    .line 897
    mul-int/2addr v5, v9

    .line 898
    if-lez v5, :cond_1c

    .line 899
    .line 900
    shl-int/lit8 v9, v14, 0x3

    .line 901
    .line 902
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 903
    .line 904
    .line 905
    move-result v9

    .line 906
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 907
    .line 908
    .line 909
    move-result v11

    .line 910
    goto/16 :goto_6

    .line 911
    .line 912
    :pswitch_21
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 913
    .line 914
    .line 915
    move-result-object v5

    .line 916
    check-cast v5, Ljava/util/List;

    .line 917
    .line 918
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 919
    .line 920
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 921
    .line 922
    .line 923
    move-result v5

    .line 924
    mul-int/2addr v5, v15

    .line 925
    if-lez v5, :cond_1c

    .line 926
    .line 927
    shl-int/lit8 v9, v14, 0x3

    .line 928
    .line 929
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 930
    .line 931
    .line 932
    move-result v9

    .line 933
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 934
    .line 935
    .line 936
    move-result v11

    .line 937
    goto/16 :goto_6

    .line 938
    .line 939
    :pswitch_22
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 940
    .line 941
    .line 942
    move-result-object v5

    .line 943
    check-cast v5, Ljava/util/List;

    .line 944
    .line 945
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 946
    .line 947
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 948
    .line 949
    .line 950
    move-result v9

    .line 951
    if-nez v9, :cond_8

    .line 952
    .line 953
    :goto_9
    move v11, v8

    .line 954
    goto :goto_b

    .line 955
    :cond_8
    shl-int/lit8 v11, v14, 0x3

    .line 956
    .line 957
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->s(Ljava/util/List;)I

    .line 958
    .line 959
    .line 960
    move-result v5

    .line 961
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 962
    .line 963
    .line 964
    move-result v11

    .line 965
    :goto_a
    mul-int/2addr v11, v9

    .line 966
    add-int/2addr v11, v5

    .line 967
    :cond_9
    :goto_b
    add-int/2addr v10, v11

    .line 968
    goto/16 :goto_1a

    .line 969
    .line 970
    :pswitch_23
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 971
    .line 972
    .line 973
    move-result-object v5

    .line 974
    check-cast v5, Ljava/util/List;

    .line 975
    .line 976
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 977
    .line 978
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 979
    .line 980
    .line 981
    move-result v9

    .line 982
    if-nez v9, :cond_a

    .line 983
    .line 984
    goto :goto_9

    .line 985
    :cond_a
    shl-int/lit8 v11, v14, 0x3

    .line 986
    .line 987
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->w(Ljava/util/List;)I

    .line 988
    .line 989
    .line 990
    move-result v5

    .line 991
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 992
    .line 993
    .line 994
    move-result v11

    .line 995
    goto :goto_a

    .line 996
    :pswitch_24
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 997
    .line 998
    .line 999
    move-result-object v5

    .line 1000
    check-cast v5, Ljava/util/List;

    .line 1001
    .line 1002
    invoke-static {v14, v5}, Lcom/google/android/gms/internal/cast/s7;->y(ILjava/util/List;)I

    .line 1003
    .line 1004
    .line 1005
    move-result v5

    .line 1006
    goto/16 :goto_4

    .line 1007
    .line 1008
    :pswitch_25
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v5

    .line 1012
    check-cast v5, Ljava/util/List;

    .line 1013
    .line 1014
    invoke-static {v14, v5}, Lcom/google/android/gms/internal/cast/s7;->x(ILjava/util/List;)I

    .line 1015
    .line 1016
    .line 1017
    move-result v5

    .line 1018
    goto/16 :goto_4

    .line 1019
    .line 1020
    :pswitch_26
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v5

    .line 1024
    check-cast v5, Ljava/util/List;

    .line 1025
    .line 1026
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 1027
    .line 1028
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1029
    .line 1030
    .line 1031
    move-result v9

    .line 1032
    if-nez v9, :cond_b

    .line 1033
    .line 1034
    goto :goto_9

    .line 1035
    :cond_b
    shl-int/lit8 v11, v14, 0x3

    .line 1036
    .line 1037
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->t(Ljava/util/List;)I

    .line 1038
    .line 1039
    .line 1040
    move-result v5

    .line 1041
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1042
    .line 1043
    .line 1044
    move-result v11

    .line 1045
    goto :goto_a

    .line 1046
    :pswitch_27
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v5

    .line 1050
    check-cast v5, Ljava/util/List;

    .line 1051
    .line 1052
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 1053
    .line 1054
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1055
    .line 1056
    .line 1057
    move-result v9

    .line 1058
    if-nez v9, :cond_c

    .line 1059
    .line 1060
    goto :goto_9

    .line 1061
    :cond_c
    shl-int/lit8 v11, v14, 0x3

    .line 1062
    .line 1063
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->v(Ljava/util/List;)I

    .line 1064
    .line 1065
    .line 1066
    move-result v5

    .line 1067
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1068
    .line 1069
    .line 1070
    move-result v11

    .line 1071
    goto :goto_a

    .line 1072
    :pswitch_28
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v5

    .line 1076
    check-cast v5, Ljava/util/List;

    .line 1077
    .line 1078
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 1079
    .line 1080
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1081
    .line 1082
    .line 1083
    move-result v9

    .line 1084
    if-nez v9, :cond_d

    .line 1085
    .line 1086
    goto/16 :goto_9

    .line 1087
    .line 1088
    :cond_d
    shl-int/lit8 v11, v14, 0x3

    .line 1089
    .line 1090
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1091
    .line 1092
    .line 1093
    move-result v11

    .line 1094
    mul-int/2addr v11, v9

    .line 1095
    move v9, v8

    .line 1096
    :goto_c
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1097
    .line 1098
    .line 1099
    move-result v12

    .line 1100
    if-ge v9, v12, :cond_9

    .line 1101
    .line 1102
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v12

    .line 1106
    check-cast v12, Lcom/google/android/gms/internal/cast/s6;

    .line 1107
    .line 1108
    invoke-virtual {v12}, Lcom/google/android/gms/internal/cast/s6;->f()I

    .line 1109
    .line 1110
    .line 1111
    move-result v12

    .line 1112
    invoke-static {v12, v12, v11}, LJ3/t;->c(III)I

    .line 1113
    .line 1114
    .line 1115
    move-result v11

    .line 1116
    add-int/2addr v9, v6

    .line 1117
    goto :goto_c

    .line 1118
    :pswitch_29
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v5

    .line 1122
    check-cast v5, Ljava/util/List;

    .line 1123
    .line 1124
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 1125
    .line 1126
    .line 1127
    move-result-object v9

    .line 1128
    sget-object v11, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 1129
    .line 1130
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1131
    .line 1132
    .line 1133
    move-result v11

    .line 1134
    if-nez v11, :cond_e

    .line 1135
    .line 1136
    move v12, v8

    .line 1137
    goto :goto_f

    .line 1138
    :cond_e
    shl-int/lit8 v12, v14, 0x3

    .line 1139
    .line 1140
    invoke-static {v12}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1141
    .line 1142
    .line 1143
    move-result v12

    .line 1144
    mul-int/2addr v12, v11

    .line 1145
    move v13, v8

    .line 1146
    :goto_d
    if-ge v13, v11, :cond_10

    .line 1147
    .line 1148
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v14

    .line 1152
    instance-of v15, v14, Lcom/google/android/gms/internal/cast/W6;

    .line 1153
    .line 1154
    if-eqz v15, :cond_f

    .line 1155
    .line 1156
    check-cast v14, Lcom/google/android/gms/internal/cast/W6;

    .line 1157
    .line 1158
    invoke-virtual {v14}, Lcom/google/android/gms/internal/cast/W6;->a()I

    .line 1159
    .line 1160
    .line 1161
    move-result v14

    .line 1162
    invoke-static {v14, v14, v12}, LJ3/t;->c(III)I

    .line 1163
    .line 1164
    .line 1165
    move-result v12

    .line 1166
    goto :goto_e

    .line 1167
    :cond_f
    check-cast v14, Lcom/google/android/gms/internal/cast/j6;

    .line 1168
    .line 1169
    invoke-virtual {v14, v9}, Lcom/google/android/gms/internal/cast/j6;->d(Lcom/google/android/gms/internal/cast/r7;)I

    .line 1170
    .line 1171
    .line 1172
    move-result v14

    .line 1173
    invoke-static {v14, v14, v12}, LJ3/t;->c(III)I

    .line 1174
    .line 1175
    .line 1176
    move-result v12

    .line 1177
    :goto_e
    add-int/2addr v13, v6

    .line 1178
    goto :goto_d

    .line 1179
    :cond_10
    :goto_f
    add-int/2addr v10, v12

    .line 1180
    goto/16 :goto_1a

    .line 1181
    .line 1182
    :pswitch_2a
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v5

    .line 1186
    check-cast v5, Ljava/util/List;

    .line 1187
    .line 1188
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 1189
    .line 1190
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1191
    .line 1192
    .line 1193
    move-result v9

    .line 1194
    if-nez v9, :cond_11

    .line 1195
    .line 1196
    goto/16 :goto_9

    .line 1197
    .line 1198
    :cond_11
    shl-int/lit8 v11, v14, 0x3

    .line 1199
    .line 1200
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1201
    .line 1202
    .line 1203
    move-result v11

    .line 1204
    mul-int/2addr v11, v9

    .line 1205
    instance-of v12, v5, Lcom/google/android/gms/internal/cast/X6;

    .line 1206
    .line 1207
    if-eqz v12, :cond_13

    .line 1208
    .line 1209
    check-cast v5, Lcom/google/android/gms/internal/cast/X6;

    .line 1210
    .line 1211
    move v12, v8

    .line 1212
    :goto_10
    if-ge v12, v9, :cond_9

    .line 1213
    .line 1214
    invoke-interface {v5}, Lcom/google/android/gms/internal/cast/X6;->a()Ljava/lang/Object;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v13

    .line 1218
    instance-of v14, v13, Lcom/google/android/gms/internal/cast/s6;

    .line 1219
    .line 1220
    if-eqz v14, :cond_12

    .line 1221
    .line 1222
    check-cast v13, Lcom/google/android/gms/internal/cast/s6;

    .line 1223
    .line 1224
    invoke-virtual {v13}, Lcom/google/android/gms/internal/cast/s6;->f()I

    .line 1225
    .line 1226
    .line 1227
    move-result v13

    .line 1228
    invoke-static {v13, v13, v11}, LJ3/t;->c(III)I

    .line 1229
    .line 1230
    .line 1231
    move-result v11

    .line 1232
    goto :goto_11

    .line 1233
    :cond_12
    check-cast v13, Ljava/lang/String;

    .line 1234
    .line 1235
    invoke-static {v13}, Lcom/google/android/gms/internal/cast/v6;->d(Ljava/lang/String;)I

    .line 1236
    .line 1237
    .line 1238
    move-result v13

    .line 1239
    add-int/2addr v13, v11

    .line 1240
    move v11, v13

    .line 1241
    :goto_11
    add-int/2addr v12, v6

    .line 1242
    goto :goto_10

    .line 1243
    :cond_13
    move v12, v8

    .line 1244
    :goto_12
    if-ge v12, v9, :cond_9

    .line 1245
    .line 1246
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1247
    .line 1248
    .line 1249
    move-result-object v13

    .line 1250
    instance-of v14, v13, Lcom/google/android/gms/internal/cast/s6;

    .line 1251
    .line 1252
    if-eqz v14, :cond_14

    .line 1253
    .line 1254
    check-cast v13, Lcom/google/android/gms/internal/cast/s6;

    .line 1255
    .line 1256
    invoke-virtual {v13}, Lcom/google/android/gms/internal/cast/s6;->f()I

    .line 1257
    .line 1258
    .line 1259
    move-result v13

    .line 1260
    invoke-static {v13, v13, v11}, LJ3/t;->c(III)I

    .line 1261
    .line 1262
    .line 1263
    move-result v11

    .line 1264
    goto :goto_13

    .line 1265
    :cond_14
    check-cast v13, Ljava/lang/String;

    .line 1266
    .line 1267
    invoke-static {v13}, Lcom/google/android/gms/internal/cast/v6;->d(Ljava/lang/String;)I

    .line 1268
    .line 1269
    .line 1270
    move-result v13

    .line 1271
    add-int/2addr v13, v11

    .line 1272
    move v11, v13

    .line 1273
    :goto_13
    add-int/2addr v12, v6

    .line 1274
    goto :goto_12

    .line 1275
    :pswitch_2b
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v5

    .line 1279
    check-cast v5, Ljava/util/List;

    .line 1280
    .line 1281
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 1282
    .line 1283
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1284
    .line 1285
    .line 1286
    move-result v5

    .line 1287
    if-nez v5, :cond_15

    .line 1288
    .line 1289
    :goto_14
    move v9, v8

    .line 1290
    goto :goto_15

    .line 1291
    :cond_15
    shl-int/lit8 v9, v14, 0x3

    .line 1292
    .line 1293
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1294
    .line 1295
    .line 1296
    move-result v9

    .line 1297
    add-int/2addr v9, v6

    .line 1298
    mul-int/2addr v9, v5

    .line 1299
    :goto_15
    add-int/2addr v10, v9

    .line 1300
    goto/16 :goto_1a

    .line 1301
    .line 1302
    :pswitch_2c
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v5

    .line 1306
    check-cast v5, Ljava/util/List;

    .line 1307
    .line 1308
    invoke-static {v14, v5}, Lcom/google/android/gms/internal/cast/s7;->x(ILjava/util/List;)I

    .line 1309
    .line 1310
    .line 1311
    move-result v5

    .line 1312
    goto/16 :goto_4

    .line 1313
    .line 1314
    :pswitch_2d
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v5

    .line 1318
    check-cast v5, Ljava/util/List;

    .line 1319
    .line 1320
    invoke-static {v14, v5}, Lcom/google/android/gms/internal/cast/s7;->y(ILjava/util/List;)I

    .line 1321
    .line 1322
    .line 1323
    move-result v5

    .line 1324
    goto/16 :goto_4

    .line 1325
    .line 1326
    :pswitch_2e
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v5

    .line 1330
    check-cast v5, Ljava/util/List;

    .line 1331
    .line 1332
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 1333
    .line 1334
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1335
    .line 1336
    .line 1337
    move-result v9

    .line 1338
    if-nez v9, :cond_16

    .line 1339
    .line 1340
    goto/16 :goto_9

    .line 1341
    .line 1342
    :cond_16
    shl-int/lit8 v11, v14, 0x3

    .line 1343
    .line 1344
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->u(Ljava/util/List;)I

    .line 1345
    .line 1346
    .line 1347
    move-result v5

    .line 1348
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1349
    .line 1350
    .line 1351
    move-result v11

    .line 1352
    goto/16 :goto_a

    .line 1353
    .line 1354
    :pswitch_2f
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v5

    .line 1358
    check-cast v5, Ljava/util/List;

    .line 1359
    .line 1360
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 1361
    .line 1362
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1363
    .line 1364
    .line 1365
    move-result v9

    .line 1366
    if-nez v9, :cond_17

    .line 1367
    .line 1368
    goto/16 :goto_9

    .line 1369
    .line 1370
    :cond_17
    shl-int/lit8 v11, v14, 0x3

    .line 1371
    .line 1372
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->r(Ljava/util/List;)I

    .line 1373
    .line 1374
    .line 1375
    move-result v5

    .line 1376
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1377
    .line 1378
    .line 1379
    move-result v11

    .line 1380
    goto/16 :goto_a

    .line 1381
    .line 1382
    :pswitch_30
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1383
    .line 1384
    .line 1385
    move-result-object v5

    .line 1386
    check-cast v5, Ljava/util/List;

    .line 1387
    .line 1388
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 1389
    .line 1390
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1391
    .line 1392
    .line 1393
    move-result v9

    .line 1394
    if-nez v9, :cond_18

    .line 1395
    .line 1396
    goto :goto_14

    .line 1397
    :cond_18
    shl-int/lit8 v9, v14, 0x3

    .line 1398
    .line 1399
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/s7;->q(Ljava/util/List;)I

    .line 1400
    .line 1401
    .line 1402
    move-result v11

    .line 1403
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1404
    .line 1405
    .line 1406
    move-result v5

    .line 1407
    invoke-static {v9}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1408
    .line 1409
    .line 1410
    move-result v9

    .line 1411
    mul-int/2addr v9, v5

    .line 1412
    add-int/2addr v9, v11

    .line 1413
    goto :goto_15

    .line 1414
    :pswitch_31
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1415
    .line 1416
    .line 1417
    move-result-object v5

    .line 1418
    check-cast v5, Ljava/util/List;

    .line 1419
    .line 1420
    invoke-static {v14, v5}, Lcom/google/android/gms/internal/cast/s7;->x(ILjava/util/List;)I

    .line 1421
    .line 1422
    .line 1423
    move-result v5

    .line 1424
    goto/16 :goto_4

    .line 1425
    .line 1426
    :pswitch_32
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1427
    .line 1428
    .line 1429
    move-result-object v5

    .line 1430
    check-cast v5, Ljava/util/List;

    .line 1431
    .line 1432
    invoke-static {v14, v5}, Lcom/google/android/gms/internal/cast/s7;->y(ILjava/util/List;)I

    .line 1433
    .line 1434
    .line 1435
    move-result v5

    .line 1436
    goto/16 :goto_4

    .line 1437
    .line 1438
    :pswitch_33
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1439
    .line 1440
    .line 1441
    move-result v5

    .line 1442
    if-eqz v5, :cond_1c

    .line 1443
    .line 1444
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v5

    .line 1448
    check-cast v5, Lcom/google/android/gms/internal/cast/i7;

    .line 1449
    .line 1450
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 1451
    .line 1452
    .line 1453
    move-result-object v9

    .line 1454
    sget-object v11, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 1455
    .line 1456
    shl-int/lit8 v11, v14, 0x3

    .line 1457
    .line 1458
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1459
    .line 1460
    .line 1461
    move-result v11

    .line 1462
    add-int/2addr v11, v11

    .line 1463
    check-cast v5, Lcom/google/android/gms/internal/cast/j6;

    .line 1464
    .line 1465
    invoke-virtual {v5, v9}, Lcom/google/android/gms/internal/cast/j6;->d(Lcom/google/android/gms/internal/cast/r7;)I

    .line 1466
    .line 1467
    .line 1468
    move-result v5

    .line 1469
    goto/16 :goto_3

    .line 1470
    .line 1471
    :pswitch_34
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1472
    .line 1473
    .line 1474
    move-result v5

    .line 1475
    if-eqz v5, :cond_19

    .line 1476
    .line 1477
    shl-int/lit8 v0, v14, 0x3

    .line 1478
    .line 1479
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1480
    .line 1481
    .line 1482
    move-result-wide v11

    .line 1483
    add-long v13, v11, v11

    .line 1484
    .line 1485
    shr-long v11, v11, v17

    .line 1486
    .line 1487
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1488
    .line 1489
    .line 1490
    move-result v0

    .line 1491
    xor-long/2addr v11, v13

    .line 1492
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/cast/v6;->c(J)I

    .line 1493
    .line 1494
    .line 1495
    move-result v5

    .line 1496
    :goto_16
    add-int/2addr v5, v0

    .line 1497
    add-int/2addr v10, v5

    .line 1498
    :cond_19
    :goto_17
    move-object/from16 v0, p0

    .line 1499
    .line 1500
    goto/16 :goto_1a

    .line 1501
    .line 1502
    :pswitch_35
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1503
    .line 1504
    .line 1505
    move-result v5

    .line 1506
    if-eqz v5, :cond_19

    .line 1507
    .line 1508
    shl-int/lit8 v0, v14, 0x3

    .line 1509
    .line 1510
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1511
    .line 1512
    .line 1513
    move-result v5

    .line 1514
    add-int v9, v5, v5

    .line 1515
    .line 1516
    shr-int/lit8 v5, v5, 0x1f

    .line 1517
    .line 1518
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1519
    .line 1520
    .line 1521
    move-result v0

    .line 1522
    xor-int/2addr v5, v9

    .line 1523
    invoke-static {v5, v0, v10}, LJ3/t;->c(III)I

    .line 1524
    .line 1525
    .line 1526
    move-result v10

    .line 1527
    goto :goto_17

    .line 1528
    :pswitch_36
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1529
    .line 1530
    .line 1531
    move-result v5

    .line 1532
    if-eqz v5, :cond_1a

    .line 1533
    .line 1534
    shl-int/lit8 v0, v14, 0x3

    .line 1535
    .line 1536
    invoke-static {v0, v15, v10}, LJ3/t;->c(III)I

    .line 1537
    .line 1538
    .line 1539
    move-result v10

    .line 1540
    :cond_1a
    :goto_18
    move-object/from16 v0, p0

    .line 1541
    .line 1542
    move-object/from16 v1, p1

    .line 1543
    .line 1544
    goto/16 :goto_1a

    .line 1545
    .line 1546
    :pswitch_37
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1547
    .line 1548
    .line 1549
    move-result v5

    .line 1550
    if-eqz v5, :cond_1a

    .line 1551
    .line 1552
    shl-int/lit8 v0, v14, 0x3

    .line 1553
    .line 1554
    invoke-static {v0, v9, v10}, LJ3/t;->c(III)I

    .line 1555
    .line 1556
    .line 1557
    move-result v10

    .line 1558
    goto :goto_18

    .line 1559
    :pswitch_38
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1560
    .line 1561
    .line 1562
    move-result v5

    .line 1563
    if-eqz v5, :cond_19

    .line 1564
    .line 1565
    shl-int/lit8 v0, v14, 0x3

    .line 1566
    .line 1567
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1568
    .line 1569
    .line 1570
    move-result v5

    .line 1571
    int-to-long v11, v5

    .line 1572
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1573
    .line 1574
    .line 1575
    move-result v0

    .line 1576
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/cast/v6;->c(J)I

    .line 1577
    .line 1578
    .line 1579
    move-result v5

    .line 1580
    goto :goto_16

    .line 1581
    :pswitch_39
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1582
    .line 1583
    .line 1584
    move-result v5

    .line 1585
    if-eqz v5, :cond_19

    .line 1586
    .line 1587
    shl-int/lit8 v0, v14, 0x3

    .line 1588
    .line 1589
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1590
    .line 1591
    .line 1592
    move-result v5

    .line 1593
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1594
    .line 1595
    .line 1596
    move-result v0

    .line 1597
    invoke-static {v5, v0, v10}, LJ3/t;->c(III)I

    .line 1598
    .line 1599
    .line 1600
    move-result v10

    .line 1601
    goto :goto_17

    .line 1602
    :pswitch_3a
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1603
    .line 1604
    .line 1605
    move-result v5

    .line 1606
    if-eqz v5, :cond_19

    .line 1607
    .line 1608
    shl-int/lit8 v0, v14, 0x3

    .line 1609
    .line 1610
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1611
    .line 1612
    .line 1613
    move-result-object v5

    .line 1614
    check-cast v5, Lcom/google/android/gms/internal/cast/s6;

    .line 1615
    .line 1616
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1617
    .line 1618
    .line 1619
    move-result v0

    .line 1620
    invoke-virtual {v5}, Lcom/google/android/gms/internal/cast/s6;->f()I

    .line 1621
    .line 1622
    .line 1623
    move-result v5

    .line 1624
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1625
    .line 1626
    .line 1627
    move-result v9

    .line 1628
    :goto_19
    add-int/2addr v9, v5

    .line 1629
    add-int/2addr v9, v0

    .line 1630
    add-int/2addr v10, v9

    .line 1631
    goto/16 :goto_17

    .line 1632
    .line 1633
    :pswitch_3b
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1634
    .line 1635
    .line 1636
    move-result v5

    .line 1637
    if-eqz v5, :cond_1c

    .line 1638
    .line 1639
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1640
    .line 1641
    .line 1642
    move-result-object v5

    .line 1643
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 1644
    .line 1645
    .line 1646
    move-result-object v9

    .line 1647
    invoke-static {v14, v5, v9}, Lcom/google/android/gms/internal/cast/s7;->z(ILjava/lang/Object;Lcom/google/android/gms/internal/cast/r7;)I

    .line 1648
    .line 1649
    .line 1650
    move-result v5

    .line 1651
    goto/16 :goto_4

    .line 1652
    .line 1653
    :pswitch_3c
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1654
    .line 1655
    .line 1656
    move-result v5

    .line 1657
    if-eqz v5, :cond_19

    .line 1658
    .line 1659
    shl-int/lit8 v0, v14, 0x3

    .line 1660
    .line 1661
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1662
    .line 1663
    .line 1664
    move-result-object v5

    .line 1665
    instance-of v9, v5, Lcom/google/android/gms/internal/cast/s6;

    .line 1666
    .line 1667
    if-eqz v9, :cond_1b

    .line 1668
    .line 1669
    check-cast v5, Lcom/google/android/gms/internal/cast/s6;

    .line 1670
    .line 1671
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1672
    .line 1673
    .line 1674
    move-result v0

    .line 1675
    invoke-virtual {v5}, Lcom/google/android/gms/internal/cast/s6;->f()I

    .line 1676
    .line 1677
    .line 1678
    move-result v5

    .line 1679
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1680
    .line 1681
    .line 1682
    move-result v9

    .line 1683
    goto :goto_19

    .line 1684
    :cond_1b
    check-cast v5, Ljava/lang/String;

    .line 1685
    .line 1686
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1687
    .line 1688
    .line 1689
    move-result v0

    .line 1690
    invoke-static {v5}, Lcom/google/android/gms/internal/cast/v6;->d(Ljava/lang/String;)I

    .line 1691
    .line 1692
    .line 1693
    move-result v5

    .line 1694
    goto/16 :goto_16

    .line 1695
    .line 1696
    :pswitch_3d
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1697
    .line 1698
    .line 1699
    move-result v5

    .line 1700
    if-eqz v5, :cond_1a

    .line 1701
    .line 1702
    shl-int/lit8 v0, v14, 0x3

    .line 1703
    .line 1704
    invoke-static {v0, v6, v10}, LJ3/t;->c(III)I

    .line 1705
    .line 1706
    .line 1707
    move-result v10

    .line 1708
    goto/16 :goto_18

    .line 1709
    .line 1710
    :pswitch_3e
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1711
    .line 1712
    .line 1713
    move-result v5

    .line 1714
    if-eqz v5, :cond_1a

    .line 1715
    .line 1716
    shl-int/lit8 v0, v14, 0x3

    .line 1717
    .line 1718
    invoke-static {v0, v9, v10}, LJ3/t;->c(III)I

    .line 1719
    .line 1720
    .line 1721
    move-result v10

    .line 1722
    goto/16 :goto_18

    .line 1723
    .line 1724
    :pswitch_3f
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1725
    .line 1726
    .line 1727
    move-result v5

    .line 1728
    if-eqz v5, :cond_1a

    .line 1729
    .line 1730
    shl-int/lit8 v0, v14, 0x3

    .line 1731
    .line 1732
    invoke-static {v0, v15, v10}, LJ3/t;->c(III)I

    .line 1733
    .line 1734
    .line 1735
    move-result v10

    .line 1736
    goto/16 :goto_18

    .line 1737
    .line 1738
    :pswitch_40
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1739
    .line 1740
    .line 1741
    move-result v5

    .line 1742
    if-eqz v5, :cond_19

    .line 1743
    .line 1744
    shl-int/lit8 v0, v14, 0x3

    .line 1745
    .line 1746
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1747
    .line 1748
    .line 1749
    move-result v5

    .line 1750
    int-to-long v11, v5

    .line 1751
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1752
    .line 1753
    .line 1754
    move-result v0

    .line 1755
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/cast/v6;->c(J)I

    .line 1756
    .line 1757
    .line 1758
    move-result v5

    .line 1759
    goto/16 :goto_16

    .line 1760
    .line 1761
    :pswitch_41
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1762
    .line 1763
    .line 1764
    move-result v5

    .line 1765
    if-eqz v5, :cond_19

    .line 1766
    .line 1767
    shl-int/lit8 v0, v14, 0x3

    .line 1768
    .line 1769
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1770
    .line 1771
    .line 1772
    move-result-wide v11

    .line 1773
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1774
    .line 1775
    .line 1776
    move-result v0

    .line 1777
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/cast/v6;->c(J)I

    .line 1778
    .line 1779
    .line 1780
    move-result v5

    .line 1781
    goto/16 :goto_16

    .line 1782
    .line 1783
    :pswitch_42
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1784
    .line 1785
    .line 1786
    move-result v5

    .line 1787
    if-eqz v5, :cond_19

    .line 1788
    .line 1789
    shl-int/lit8 v0, v14, 0x3

    .line 1790
    .line 1791
    invoke-virtual {v7, v1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1792
    .line 1793
    .line 1794
    move-result-wide v11

    .line 1795
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/v6;->b(I)I

    .line 1796
    .line 1797
    .line 1798
    move-result v0

    .line 1799
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/cast/v6;->c(J)I

    .line 1800
    .line 1801
    .line 1802
    move-result v5

    .line 1803
    goto/16 :goto_16

    .line 1804
    .line 1805
    :pswitch_43
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1806
    .line 1807
    .line 1808
    move-result v5

    .line 1809
    if-eqz v5, :cond_1a

    .line 1810
    .line 1811
    shl-int/lit8 v0, v14, 0x3

    .line 1812
    .line 1813
    invoke-static {v0, v9, v10}, LJ3/t;->c(III)I

    .line 1814
    .line 1815
    .line 1816
    move-result v10

    .line 1817
    goto/16 :goto_18

    .line 1818
    .line 1819
    :pswitch_44
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1820
    .line 1821
    .line 1822
    move-result v5

    .line 1823
    if-eqz v5, :cond_1c

    .line 1824
    .line 1825
    shl-int/lit8 v5, v14, 0x3

    .line 1826
    .line 1827
    invoke-static {v5, v15, v10}, LJ3/t;->c(III)I

    .line 1828
    .line 1829
    .line 1830
    move-result v10

    .line 1831
    :cond_1c
    :goto_1a
    add-int/lit8 v2, v2, 0x3

    .line 1832
    .line 1833
    const v9, 0xfffff

    .line 1834
    .line 1835
    .line 1836
    goto/16 :goto_0

    .line 1837
    .line 1838
    :cond_1d
    const/16 v16, 0x0

    .line 1839
    .line 1840
    iget-object v2, v1, Lcom/google/android/gms/internal/cast/K6;->zzc:Lcom/google/android/gms/internal/cast/d;

    .line 1841
    .line 1842
    iget v3, v2, Lcom/google/android/gms/internal/cast/d;->c:I

    .line 1843
    .line 1844
    const/4 v4, -0x1

    .line 1845
    if-ne v3, v4, :cond_1e

    .line 1846
    .line 1847
    iput v8, v2, Lcom/google/android/gms/internal/cast/d;->c:I

    .line 1848
    .line 1849
    move v3, v8

    .line 1850
    :cond_1e
    add-int/2addr v3, v10

    .line 1851
    iget-boolean v0, v0, Lcom/google/android/gms/internal/cast/l7;->d:Z

    .line 1852
    .line 1853
    if-eqz v0, :cond_21

    .line 1854
    .line 1855
    move-object v0, v1

    .line 1856
    check-cast v0, Lcom/google/android/gms/internal/cast/I6;

    .line 1857
    .line 1858
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/I6;->zzb:Lcom/google/android/gms/internal/cast/C6;

    .line 1859
    .line 1860
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/C6;->a:Lcom/google/android/gms/internal/cast/t7;

    .line 1861
    .line 1862
    iget v1, v0, Lcom/google/android/gms/internal/cast/x7;->b:I

    .line 1863
    .line 1864
    if-gtz v1, :cond_20

    .line 1865
    .line 1866
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/x7;->c()Ljava/util/Set;

    .line 1867
    .line 1868
    .line 1869
    move-result-object v0

    .line 1870
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1871
    .line 1872
    .line 1873
    move-result-object v0

    .line 1874
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1875
    .line 1876
    .line 1877
    move-result v1

    .line 1878
    if-nez v1, :cond_1f

    .line 1879
    .line 1880
    goto :goto_1b

    .line 1881
    :cond_1f
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1882
    .line 1883
    .line 1884
    move-result-object v0

    .line 1885
    check-cast v0, Ljava/util/Map$Entry;

    .line 1886
    .line 1887
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1888
    .line 1889
    .line 1890
    move-result-object v1

    .line 1891
    check-cast v1, Lcom/google/android/gms/internal/cast/B6;

    .line 1892
    .line 1893
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1894
    .line 1895
    .line 1896
    invoke-interface {v1}, Lcom/google/android/gms/internal/cast/B6;->b()Lcom/google/android/gms/internal/cast/l;

    .line 1897
    .line 1898
    .line 1899
    throw v16

    .line 1900
    :cond_20
    invoke-virtual {v0, v8}, Lcom/google/android/gms/internal/cast/x7;->b(I)Lcom/google/android/gms/internal/cast/u7;

    .line 1901
    .line 1902
    .line 1903
    move-result-object v0

    .line 1904
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/u7;->a:Ljava/lang/Comparable;

    .line 1905
    .line 1906
    check-cast v1, Lcom/google/android/gms/internal/cast/B6;

    .line 1907
    .line 1908
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/u7;->b:Ljava/lang/Object;

    .line 1909
    .line 1910
    invoke-interface {v1}, Lcom/google/android/gms/internal/cast/B6;->b()Lcom/google/android/gms/internal/cast/l;

    .line 1911
    .line 1912
    .line 1913
    throw v16

    .line 1914
    :cond_21
    :goto_1b
    return v3

    .line 1915
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e(Lcom/google/android/gms/internal/cast/K6;)I
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-ge v0, v3, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/cast/l7;->q(I)I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const v4, 0xfffff

    .line 13
    .line 14
    .line 15
    and-int/2addr v4, v3

    .line 16
    invoke-static {v3}, Lcom/google/android/gms/internal/cast/l7;->r(I)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    aget v2, v2, v0

    .line 21
    .line 22
    int-to-long v4, v4

    .line 23
    const/16 v6, 0x4d5

    .line 24
    .line 25
    const/16 v7, 0x4cf

    .line 26
    .line 27
    const/16 v8, 0x25

    .line 28
    .line 29
    const/16 v9, 0x20

    .line 30
    .line 31
    packed-switch v3, :pswitch_data_0

    .line 32
    .line 33
    .line 34
    goto/16 :goto_5

    .line 35
    .line 36
    :pswitch_0
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    mul-int/lit8 v1, v1, 0x35

    .line 43
    .line 44
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    :goto_1
    add-int/2addr v2, v1

    .line 53
    move v1, v2

    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :pswitch_1
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    mul-int/lit8 v1, v1, 0x35

    .line 63
    .line 64
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v2

    .line 68
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 69
    .line 70
    :goto_2
    ushr-long v4, v2, v9

    .line 71
    .line 72
    xor-long/2addr v2, v4

    .line 73
    long-to-int v2, v2

    .line 74
    add-int/2addr v1, v2

    .line 75
    goto/16 :goto_5

    .line 76
    .line 77
    :pswitch_2
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_2

    .line 82
    .line 83
    mul-int/lit8 v1, v1, 0x35

    .line 84
    .line 85
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    goto :goto_1

    .line 90
    :pswitch_3
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_2

    .line 95
    .line 96
    mul-int/lit8 v1, v1, 0x35

    .line 97
    .line 98
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 99
    .line 100
    .line 101
    move-result-wide v2

    .line 102
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :pswitch_4
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_2

    .line 110
    .line 111
    mul-int/lit8 v1, v1, 0x35

    .line 112
    .line 113
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    goto :goto_1

    .line 118
    :pswitch_5
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-eqz v2, :cond_2

    .line 123
    .line 124
    mul-int/lit8 v1, v1, 0x35

    .line 125
    .line 126
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    goto :goto_1

    .line 131
    :pswitch_6
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_2

    .line 136
    .line 137
    mul-int/lit8 v1, v1, 0x35

    .line 138
    .line 139
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    goto :goto_1

    .line 144
    :pswitch_7
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-eqz v2, :cond_2

    .line 149
    .line 150
    mul-int/lit8 v1, v1, 0x35

    .line 151
    .line 152
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    goto :goto_1

    .line 161
    :pswitch_8
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_2

    .line 166
    .line 167
    mul-int/lit8 v1, v1, 0x35

    .line 168
    .line 169
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    goto :goto_1

    .line 178
    :pswitch_9
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    if-eqz v2, :cond_2

    .line 183
    .line 184
    mul-int/lit8 v1, v1, 0x35

    .line 185
    .line 186
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    check-cast v2, Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    goto/16 :goto_1

    .line 197
    .line 198
    :pswitch_a
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    if-eqz v2, :cond_2

    .line 203
    .line 204
    mul-int/lit8 v1, v1, 0x35

    .line 205
    .line 206
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    check-cast v2, Ljava/lang/Boolean;

    .line 211
    .line 212
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    sget-object v3, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 217
    .line 218
    if-eqz v2, :cond_0

    .line 219
    .line 220
    :goto_3
    move v6, v7

    .line 221
    :cond_0
    add-int/2addr v6, v1

    .line 222
    move v1, v6

    .line 223
    goto/16 :goto_5

    .line 224
    .line 225
    :pswitch_b
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v2

    .line 229
    if-eqz v2, :cond_2

    .line 230
    .line 231
    mul-int/lit8 v1, v1, 0x35

    .line 232
    .line 233
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    goto/16 :goto_1

    .line 238
    .line 239
    :pswitch_c
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-eqz v2, :cond_2

    .line 244
    .line 245
    mul-int/lit8 v1, v1, 0x35

    .line 246
    .line 247
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 248
    .line 249
    .line 250
    move-result-wide v2

    .line 251
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 252
    .line 253
    goto/16 :goto_2

    .line 254
    .line 255
    :pswitch_d
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    if-eqz v2, :cond_2

    .line 260
    .line 261
    mul-int/lit8 v1, v1, 0x35

    .line 262
    .line 263
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    goto/16 :goto_1

    .line 268
    .line 269
    :pswitch_e
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    if-eqz v2, :cond_2

    .line 274
    .line 275
    mul-int/lit8 v1, v1, 0x35

    .line 276
    .line 277
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 278
    .line 279
    .line 280
    move-result-wide v2

    .line 281
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 282
    .line 283
    goto/16 :goto_2

    .line 284
    .line 285
    :pswitch_f
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    if-eqz v2, :cond_2

    .line 290
    .line 291
    mul-int/lit8 v1, v1, 0x35

    .line 292
    .line 293
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 294
    .line 295
    .line 296
    move-result-wide v2

    .line 297
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 298
    .line 299
    goto/16 :goto_2

    .line 300
    .line 301
    :pswitch_10
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    if-eqz v2, :cond_2

    .line 306
    .line 307
    mul-int/lit8 v1, v1, 0x35

    .line 308
    .line 309
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    check-cast v2, Ljava/lang/Float;

    .line 314
    .line 315
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    goto/16 :goto_1

    .line 324
    .line 325
    :pswitch_11
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    if-eqz v2, :cond_2

    .line 330
    .line 331
    mul-int/lit8 v1, v1, 0x35

    .line 332
    .line 333
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    check-cast v2, Ljava/lang/Double;

    .line 338
    .line 339
    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    .line 340
    .line 341
    .line 342
    move-result-wide v2

    .line 343
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 344
    .line 345
    .line 346
    move-result-wide v2

    .line 347
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 348
    .line 349
    goto/16 :goto_2

    .line 350
    .line 351
    :pswitch_12
    mul-int/lit8 v1, v1, 0x35

    .line 352
    .line 353
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    goto/16 :goto_1

    .line 362
    .line 363
    :pswitch_13
    mul-int/lit8 v1, v1, 0x35

    .line 364
    .line 365
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 370
    .line 371
    .line 372
    move-result v2

    .line 373
    goto/16 :goto_1

    .line 374
    .line 375
    :pswitch_14
    mul-int/lit8 v1, v1, 0x35

    .line 376
    .line 377
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    if-eqz v2, :cond_1

    .line 382
    .line 383
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 384
    .line 385
    .line 386
    move-result v8

    .line 387
    :cond_1
    :goto_4
    add-int/2addr v1, v8

    .line 388
    goto/16 :goto_5

    .line 389
    .line 390
    :pswitch_15
    mul-int/lit8 v1, v1, 0x35

    .line 391
    .line 392
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 393
    .line 394
    .line 395
    move-result-wide v2

    .line 396
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 397
    .line 398
    goto/16 :goto_2

    .line 399
    .line 400
    :pswitch_16
    mul-int/lit8 v1, v1, 0x35

    .line 401
    .line 402
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 403
    .line 404
    .line 405
    move-result v2

    .line 406
    goto/16 :goto_1

    .line 407
    .line 408
    :pswitch_17
    mul-int/lit8 v1, v1, 0x35

    .line 409
    .line 410
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 411
    .line 412
    .line 413
    move-result-wide v2

    .line 414
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 415
    .line 416
    goto/16 :goto_2

    .line 417
    .line 418
    :pswitch_18
    mul-int/lit8 v1, v1, 0x35

    .line 419
    .line 420
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 421
    .line 422
    .line 423
    move-result v2

    .line 424
    goto/16 :goto_1

    .line 425
    .line 426
    :pswitch_19
    mul-int/lit8 v1, v1, 0x35

    .line 427
    .line 428
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    goto/16 :goto_1

    .line 433
    .line 434
    :pswitch_1a
    mul-int/lit8 v1, v1, 0x35

    .line 435
    .line 436
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 437
    .line 438
    .line 439
    move-result v2

    .line 440
    goto/16 :goto_1

    .line 441
    .line 442
    :pswitch_1b
    mul-int/lit8 v1, v1, 0x35

    .line 443
    .line 444
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v2

    .line 448
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    goto/16 :goto_1

    .line 453
    .line 454
    :pswitch_1c
    mul-int/lit8 v1, v1, 0x35

    .line 455
    .line 456
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v2

    .line 460
    if-eqz v2, :cond_1

    .line 461
    .line 462
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 463
    .line 464
    .line 465
    move-result v8

    .line 466
    goto :goto_4

    .line 467
    :pswitch_1d
    mul-int/lit8 v1, v1, 0x35

    .line 468
    .line 469
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v2

    .line 473
    check-cast v2, Ljava/lang/String;

    .line 474
    .line 475
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    goto/16 :goto_1

    .line 480
    .line 481
    :pswitch_1e
    mul-int/lit8 v1, v1, 0x35

    .line 482
    .line 483
    sget-object v2, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 484
    .line 485
    invoke-virtual {v2, v4, v5, p1}, Lcom/google/android/gms/internal/cast/h;->b(JLjava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    move-result v2

    .line 489
    sget-object v3, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 490
    .line 491
    if-eqz v2, :cond_0

    .line 492
    .line 493
    goto/16 :goto_3

    .line 494
    .line 495
    :pswitch_1f
    mul-int/lit8 v1, v1, 0x35

    .line 496
    .line 497
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 498
    .line 499
    .line 500
    move-result v2

    .line 501
    goto/16 :goto_1

    .line 502
    .line 503
    :pswitch_20
    mul-int/lit8 v1, v1, 0x35

    .line 504
    .line 505
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 506
    .line 507
    .line 508
    move-result-wide v2

    .line 509
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 510
    .line 511
    goto/16 :goto_2

    .line 512
    .line 513
    :pswitch_21
    mul-int/lit8 v1, v1, 0x35

    .line 514
    .line 515
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 516
    .line 517
    .line 518
    move-result v2

    .line 519
    goto/16 :goto_1

    .line 520
    .line 521
    :pswitch_22
    mul-int/lit8 v1, v1, 0x35

    .line 522
    .line 523
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 524
    .line 525
    .line 526
    move-result-wide v2

    .line 527
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 528
    .line 529
    goto/16 :goto_2

    .line 530
    .line 531
    :pswitch_23
    mul-int/lit8 v1, v1, 0x35

    .line 532
    .line 533
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 534
    .line 535
    .line 536
    move-result-wide v2

    .line 537
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 538
    .line 539
    goto/16 :goto_2

    .line 540
    .line 541
    :pswitch_24
    mul-int/lit8 v1, v1, 0x35

    .line 542
    .line 543
    sget-object v2, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 544
    .line 545
    invoke-virtual {v2, v4, v5, p1}, Lcom/google/android/gms/internal/cast/h;->d(JLjava/lang/Object;)F

    .line 546
    .line 547
    .line 548
    move-result v2

    .line 549
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 550
    .line 551
    .line 552
    move-result v2

    .line 553
    goto/16 :goto_1

    .line 554
    .line 555
    :pswitch_25
    mul-int/lit8 v1, v1, 0x35

    .line 556
    .line 557
    sget-object v2, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 558
    .line 559
    invoke-virtual {v2, v4, v5, p1}, Lcom/google/android/gms/internal/cast/h;->f(JLjava/lang/Object;)D

    .line 560
    .line 561
    .line 562
    move-result-wide v2

    .line 563
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 564
    .line 565
    .line 566
    move-result-wide v2

    .line 567
    sget-object v4, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 568
    .line 569
    goto/16 :goto_2

    .line 570
    .line 571
    :cond_2
    :goto_5
    add-int/lit8 v0, v0, 0x3

    .line 572
    .line 573
    goto/16 :goto_0

    .line 574
    .line 575
    :cond_3
    mul-int/lit8 v1, v1, 0x35

    .line 576
    .line 577
    iget-object v0, p1, Lcom/google/android/gms/internal/cast/K6;->zzc:Lcom/google/android/gms/internal/cast/d;

    .line 578
    .line 579
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 580
    .line 581
    .line 582
    const v0, 0x7bc6f

    .line 583
    .line 584
    .line 585
    add-int/2addr v1, v0

    .line 586
    iget-boolean p0, p0, Lcom/google/android/gms/internal/cast/l7;->d:Z

    .line 587
    .line 588
    if-eqz p0, :cond_4

    .line 589
    .line 590
    mul-int/lit8 v1, v1, 0x35

    .line 591
    .line 592
    check-cast p1, Lcom/google/android/gms/internal/cast/I6;

    .line 593
    .line 594
    iget-object p0, p1, Lcom/google/android/gms/internal/cast/I6;->zzb:Lcom/google/android/gms/internal/cast/C6;

    .line 595
    .line 596
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/C6;->a:Lcom/google/android/gms/internal/cast/t7;

    .line 597
    .line 598
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/x7;->hashCode()I

    .line 599
    .line 600
    .line 601
    move-result p0

    .line 602
    add-int/2addr p0, v1

    .line 603
    return p0

    .line 604
    :cond_4
    return v1

    .line 605
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final f(Ljava/lang/Object;Lcom/google/android/gms/internal/cast/w6;)V
    .locals 22
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    const/4 v7, 0x3

    .line 8
    iget-boolean v2, v0, Lcom/google/android/gms/internal/cast/l7;->d:Z

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move-object v2, v1

    .line 13
    check-cast v2, Lcom/google/android/gms/internal/cast/I6;

    .line 14
    .line 15
    iget-object v2, v2, Lcom/google/android/gms/internal/cast/I6;->zzb:Lcom/google/android/gms/internal/cast/C6;

    .line 16
    .line 17
    iget-object v3, v2, Lcom/google/android/gms/internal/cast/C6;->a:Lcom/google/android/gms/internal/cast/t7;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/google/android/gms/internal/cast/C6;->b()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ljava/util/Map$Entry;

    .line 34
    .line 35
    move-object v10, v2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v10, 0x0

    .line 38
    :goto_0
    sget-object v11, Lcom/google/android/gms/internal/cast/l7;->j:Lsun/misc/Unsafe;

    .line 39
    .line 40
    const v12, 0xfffff

    .line 41
    .line 42
    .line 43
    move v3, v12

    .line 44
    const/4 v2, 0x0

    .line 45
    const/4 v4, 0x0

    .line 46
    :goto_1
    iget-object v5, v0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 47
    .line 48
    array-length v14, v5

    .line 49
    if-ge v2, v14, :cond_e

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->q(I)I

    .line 52
    .line 53
    .line 54
    move-result v14

    .line 55
    invoke-static {v14}, Lcom/google/android/gms/internal/cast/l7;->r(I)I

    .line 56
    .line 57
    .line 58
    move-result v15

    .line 59
    const/16 v16, 0x0

    .line 60
    .line 61
    aget v9, v5, v2

    .line 62
    .line 63
    const/16 v13, 0x11

    .line 64
    .line 65
    if-gt v15, v13, :cond_3

    .line 66
    .line 67
    add-int/lit8 v13, v2, 0x2

    .line 68
    .line 69
    aget v13, v5, v13

    .line 70
    .line 71
    const/16 v17, 0x1

    .line 72
    .line 73
    and-int v8, v13, v12

    .line 74
    .line 75
    if-eq v8, v3, :cond_2

    .line 76
    .line 77
    if-ne v8, v12, :cond_1

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    goto :goto_2

    .line 81
    :cond_1
    int-to-long v3, v8

    .line 82
    invoke-virtual {v11, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    move v4, v3

    .line 87
    :goto_2
    move v3, v8

    .line 88
    :cond_2
    ushr-int/lit8 v8, v13, 0x14

    .line 89
    .line 90
    shl-int v8, v17, v8

    .line 91
    .line 92
    move/from16 v21, v8

    .line 93
    .line 94
    move-object v8, v5

    .line 95
    move/from16 v5, v21

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_3
    const/16 v17, 0x1

    .line 99
    .line 100
    move-object v8, v5

    .line 101
    const/4 v5, 0x0

    .line 102
    :goto_3
    if-nez v10, :cond_d

    .line 103
    .line 104
    and-int v13, v14, v12

    .line 105
    .line 106
    int-to-long v13, v13

    .line 107
    const/16 v18, 0x3f

    .line 108
    .line 109
    iget-object v12, v6, Lcom/google/android/gms/internal/cast/w6;->a:Lcom/google/android/gms/internal/cast/t6;

    .line 110
    .line 111
    packed-switch v15, :pswitch_data_0

    .line 112
    .line 113
    .line 114
    :cond_4
    :goto_4
    const/4 v15, 0x0

    .line 115
    goto/16 :goto_e

    .line 116
    .line 117
    :pswitch_0
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    if-eqz v5, :cond_4

    .line 122
    .line 123
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    check-cast v5, Lcom/google/android/gms/internal/cast/j6;

    .line 132
    .line 133
    invoke-virtual {v12, v9, v7}, Lcom/google/android/gms/internal/cast/t6;->e(II)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v8, v5, v6}, Lcom/google/android/gms/internal/cast/r7;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/cast/w6;)V

    .line 137
    .line 138
    .line 139
    const/4 v5, 0x4

    .line 140
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->e(II)V

    .line 141
    .line 142
    .line 143
    goto :goto_4

    .line 144
    :pswitch_1
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-eqz v5, :cond_4

    .line 149
    .line 150
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 151
    .line 152
    .line 153
    move-result-wide v13

    .line 154
    add-long v19, v13, v13

    .line 155
    .line 156
    shr-long v13, v13, v18

    .line 157
    .line 158
    xor-long v13, v19, v13

    .line 159
    .line 160
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->i(IJ)V

    .line 161
    .line 162
    .line 163
    goto :goto_4

    .line 164
    :pswitch_2
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-eqz v5, :cond_4

    .line 169
    .line 170
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 171
    .line 172
    .line 173
    move-result v5

    .line 174
    add-int v8, v5, v5

    .line 175
    .line 176
    shr-int/lit8 v5, v5, 0x1f

    .line 177
    .line 178
    xor-int/2addr v5, v8

    .line 179
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->g(II)V

    .line 180
    .line 181
    .line 182
    goto :goto_4

    .line 183
    :pswitch_3
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    if-eqz v5, :cond_4

    .line 188
    .line 189
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 190
    .line 191
    .line 192
    move-result-wide v13

    .line 193
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->j(IJ)V

    .line 194
    .line 195
    .line 196
    goto :goto_4

    .line 197
    :pswitch_4
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-eqz v5, :cond_4

    .line 202
    .line 203
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->h(II)V

    .line 208
    .line 209
    .line 210
    goto :goto_4

    .line 211
    :pswitch_5
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    if-eqz v5, :cond_4

    .line 216
    .line 217
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->f(II)V

    .line 222
    .line 223
    .line 224
    goto :goto_4

    .line 225
    :pswitch_6
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    if-eqz v5, :cond_4

    .line 230
    .line 231
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->g(II)V

    .line 236
    .line 237
    .line 238
    goto :goto_4

    .line 239
    :pswitch_7
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v5

    .line 243
    if-eqz v5, :cond_4

    .line 244
    .line 245
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    check-cast v5, Lcom/google/android/gms/internal/cast/s6;

    .line 250
    .line 251
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->m(ILcom/google/android/gms/internal/cast/s6;)V

    .line 252
    .line 253
    .line 254
    goto/16 :goto_4

    .line 255
    .line 256
    :pswitch_8
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v5

    .line 260
    if-eqz v5, :cond_4

    .line 261
    .line 262
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 267
    .line 268
    .line 269
    move-result-object v8

    .line 270
    invoke-virtual {v6, v9, v5, v8}, Lcom/google/android/gms/internal/cast/w6;->a(ILjava/lang/Object;Lcom/google/android/gms/internal/cast/r7;)V

    .line 271
    .line 272
    .line 273
    goto/16 :goto_4

    .line 274
    .line 275
    :pswitch_9
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    if-eqz v5, :cond_4

    .line 280
    .line 281
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    instance-of v8, v5, Ljava/lang/String;

    .line 286
    .line 287
    if-eqz v8, :cond_5

    .line 288
    .line 289
    check-cast v5, Ljava/lang/String;

    .line 290
    .line 291
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->l(ILjava/lang/String;)V

    .line 292
    .line 293
    .line 294
    goto/16 :goto_4

    .line 295
    .line 296
    :cond_5
    check-cast v5, Lcom/google/android/gms/internal/cast/s6;

    .line 297
    .line 298
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->m(ILcom/google/android/gms/internal/cast/s6;)V

    .line 299
    .line 300
    .line 301
    goto/16 :goto_4

    .line 302
    .line 303
    :pswitch_a
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v5

    .line 307
    if-eqz v5, :cond_4

    .line 308
    .line 309
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v5

    .line 313
    check-cast v5, Ljava/lang/Boolean;

    .line 314
    .line 315
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 316
    .line 317
    .line 318
    move-result v5

    .line 319
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->k(IZ)V

    .line 320
    .line 321
    .line 322
    goto/16 :goto_4

    .line 323
    .line 324
    :pswitch_b
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v5

    .line 328
    if-eqz v5, :cond_4

    .line 329
    .line 330
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 331
    .line 332
    .line 333
    move-result v5

    .line 334
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->h(II)V

    .line 335
    .line 336
    .line 337
    goto/16 :goto_4

    .line 338
    .line 339
    :pswitch_c
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result v5

    .line 343
    if-eqz v5, :cond_4

    .line 344
    .line 345
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 346
    .line 347
    .line 348
    move-result-wide v13

    .line 349
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->j(IJ)V

    .line 350
    .line 351
    .line 352
    goto/16 :goto_4

    .line 353
    .line 354
    :pswitch_d
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v5

    .line 358
    if-eqz v5, :cond_4

    .line 359
    .line 360
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->t(JLjava/lang/Object;)I

    .line 361
    .line 362
    .line 363
    move-result v5

    .line 364
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->f(II)V

    .line 365
    .line 366
    .line 367
    goto/16 :goto_4

    .line 368
    .line 369
    :pswitch_e
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v5

    .line 373
    if-eqz v5, :cond_4

    .line 374
    .line 375
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 376
    .line 377
    .line 378
    move-result-wide v13

    .line 379
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->i(IJ)V

    .line 380
    .line 381
    .line 382
    goto/16 :goto_4

    .line 383
    .line 384
    :pswitch_f
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result v5

    .line 388
    if-eqz v5, :cond_4

    .line 389
    .line 390
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/l7;->u(JLjava/lang/Object;)J

    .line 391
    .line 392
    .line 393
    move-result-wide v13

    .line 394
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->i(IJ)V

    .line 395
    .line 396
    .line 397
    goto/16 :goto_4

    .line 398
    .line 399
    :pswitch_10
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v5

    .line 403
    if-eqz v5, :cond_4

    .line 404
    .line 405
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v5

    .line 409
    check-cast v5, Ljava/lang/Float;

    .line 410
    .line 411
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 412
    .line 413
    .line 414
    move-result v5

    .line 415
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 416
    .line 417
    .line 418
    move-result v5

    .line 419
    invoke-virtual {v12, v9, v5}, Lcom/google/android/gms/internal/cast/t6;->h(II)V

    .line 420
    .line 421
    .line 422
    goto/16 :goto_4

    .line 423
    .line 424
    :pswitch_11
    invoke-virtual {v0, v9, v2, v1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    move-result v5

    .line 428
    if-eqz v5, :cond_4

    .line 429
    .line 430
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v5

    .line 434
    check-cast v5, Ljava/lang/Double;

    .line 435
    .line 436
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 437
    .line 438
    .line 439
    move-result-wide v13

    .line 440
    invoke-static {v13, v14}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 441
    .line 442
    .line 443
    move-result-wide v13

    .line 444
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->j(IJ)V

    .line 445
    .line 446
    .line 447
    goto/16 :goto_4

    .line 448
    .line 449
    :pswitch_12
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v5

    .line 453
    if-nez v5, :cond_6

    .line 454
    .line 455
    goto/16 :goto_4

    .line 456
    .line 457
    :cond_6
    div-int/2addr v2, v7

    .line 458
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/l7;->b:[Ljava/lang/Object;

    .line 459
    .line 460
    add-int/2addr v2, v2

    .line 461
    aget-object v0, v0, v2

    .line 462
    .line 463
    check-cast v0, Lcom/google/android/gms/internal/cast/c7;

    .line 464
    .line 465
    throw v16

    .line 466
    :pswitch_13
    aget v5, v8, v2

    .line 467
    .line 468
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v8

    .line 472
    check-cast v8, Ljava/util/List;

    .line 473
    .line 474
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 475
    .line 476
    .line 477
    move-result-object v9

    .line 478
    sget-object v13, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 479
    .line 480
    if-eqz v8, :cond_4

    .line 481
    .line 482
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 483
    .line 484
    .line 485
    move-result v13

    .line 486
    if-nez v13, :cond_4

    .line 487
    .line 488
    const/4 v13, 0x0

    .line 489
    :goto_5
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 490
    .line 491
    .line 492
    move-result v14

    .line 493
    if-ge v13, v14, :cond_4

    .line 494
    .line 495
    invoke-interface {v8, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v14

    .line 499
    check-cast v14, Lcom/google/android/gms/internal/cast/j6;

    .line 500
    .line 501
    invoke-virtual {v12, v5, v7}, Lcom/google/android/gms/internal/cast/t6;->e(II)V

    .line 502
    .line 503
    .line 504
    invoke-interface {v9, v14, v6}, Lcom/google/android/gms/internal/cast/r7;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/cast/w6;)V

    .line 505
    .line 506
    .line 507
    const/4 v14, 0x4

    .line 508
    invoke-virtual {v12, v5, v14}, Lcom/google/android/gms/internal/cast/t6;->e(II)V

    .line 509
    .line 510
    .line 511
    add-int/lit8 v13, v13, 0x1

    .line 512
    .line 513
    goto :goto_5

    .line 514
    :pswitch_14
    aget v5, v8, v2

    .line 515
    .line 516
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v8

    .line 520
    check-cast v8, Ljava/util/List;

    .line 521
    .line 522
    move/from16 v9, v17

    .line 523
    .line 524
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->g(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 525
    .line 526
    .line 527
    goto/16 :goto_4

    .line 528
    .line 529
    :pswitch_15
    move/from16 v9, v17

    .line 530
    .line 531
    aget v5, v8, v2

    .line 532
    .line 533
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v8

    .line 537
    check-cast v8, Ljava/util/List;

    .line 538
    .line 539
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->l(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 540
    .line 541
    .line 542
    goto/16 :goto_4

    .line 543
    .line 544
    :pswitch_16
    move/from16 v9, v17

    .line 545
    .line 546
    aget v5, v8, v2

    .line 547
    .line 548
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v8

    .line 552
    check-cast v8, Ljava/util/List;

    .line 553
    .line 554
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->i(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 555
    .line 556
    .line 557
    goto/16 :goto_4

    .line 558
    .line 559
    :pswitch_17
    move/from16 v9, v17

    .line 560
    .line 561
    aget v5, v8, v2

    .line 562
    .line 563
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v8

    .line 567
    check-cast v8, Ljava/util/List;

    .line 568
    .line 569
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->n(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 570
    .line 571
    .line 572
    goto/16 :goto_4

    .line 573
    .line 574
    :pswitch_18
    move/from16 v9, v17

    .line 575
    .line 576
    aget v5, v8, v2

    .line 577
    .line 578
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v8

    .line 582
    check-cast v8, Ljava/util/List;

    .line 583
    .line 584
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->o(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 585
    .line 586
    .line 587
    goto/16 :goto_4

    .line 588
    .line 589
    :pswitch_19
    move/from16 v9, v17

    .line 590
    .line 591
    aget v5, v8, v2

    .line 592
    .line 593
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v8

    .line 597
    check-cast v8, Ljava/util/List;

    .line 598
    .line 599
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->k(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 600
    .line 601
    .line 602
    goto/16 :goto_4

    .line 603
    .line 604
    :pswitch_1a
    move/from16 v9, v17

    .line 605
    .line 606
    aget v5, v8, v2

    .line 607
    .line 608
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v8

    .line 612
    check-cast v8, Ljava/util/List;

    .line 613
    .line 614
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->p(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 615
    .line 616
    .line 617
    goto/16 :goto_4

    .line 618
    .line 619
    :pswitch_1b
    move/from16 v9, v17

    .line 620
    .line 621
    aget v5, v8, v2

    .line 622
    .line 623
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object v8

    .line 627
    check-cast v8, Ljava/util/List;

    .line 628
    .line 629
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->m(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 630
    .line 631
    .line 632
    goto/16 :goto_4

    .line 633
    .line 634
    :pswitch_1c
    move/from16 v9, v17

    .line 635
    .line 636
    aget v5, v8, v2

    .line 637
    .line 638
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 639
    .line 640
    .line 641
    move-result-object v8

    .line 642
    check-cast v8, Ljava/util/List;

    .line 643
    .line 644
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->h(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 645
    .line 646
    .line 647
    goto/16 :goto_4

    .line 648
    .line 649
    :pswitch_1d
    move/from16 v9, v17

    .line 650
    .line 651
    aget v5, v8, v2

    .line 652
    .line 653
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 654
    .line 655
    .line 656
    move-result-object v8

    .line 657
    check-cast v8, Ljava/util/List;

    .line 658
    .line 659
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->j(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 660
    .line 661
    .line 662
    goto/16 :goto_4

    .line 663
    .line 664
    :pswitch_1e
    move/from16 v9, v17

    .line 665
    .line 666
    aget v5, v8, v2

    .line 667
    .line 668
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 669
    .line 670
    .line 671
    move-result-object v8

    .line 672
    check-cast v8, Ljava/util/List;

    .line 673
    .line 674
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->f(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 675
    .line 676
    .line 677
    goto/16 :goto_4

    .line 678
    .line 679
    :pswitch_1f
    move/from16 v9, v17

    .line 680
    .line 681
    aget v5, v8, v2

    .line 682
    .line 683
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v8

    .line 687
    check-cast v8, Ljava/util/List;

    .line 688
    .line 689
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->e(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 690
    .line 691
    .line 692
    goto/16 :goto_4

    .line 693
    .line 694
    :pswitch_20
    move/from16 v9, v17

    .line 695
    .line 696
    aget v5, v8, v2

    .line 697
    .line 698
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 699
    .line 700
    .line 701
    move-result-object v8

    .line 702
    check-cast v8, Ljava/util/List;

    .line 703
    .line 704
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->d(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 705
    .line 706
    .line 707
    goto/16 :goto_4

    .line 708
    .line 709
    :pswitch_21
    move/from16 v9, v17

    .line 710
    .line 711
    aget v5, v8, v2

    .line 712
    .line 713
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 714
    .line 715
    .line 716
    move-result-object v8

    .line 717
    check-cast v8, Ljava/util/List;

    .line 718
    .line 719
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->c(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 720
    .line 721
    .line 722
    goto/16 :goto_4

    .line 723
    .line 724
    :pswitch_22
    aget v5, v8, v2

    .line 725
    .line 726
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 727
    .line 728
    .line 729
    move-result-object v8

    .line 730
    check-cast v8, Ljava/util/List;

    .line 731
    .line 732
    const/4 v9, 0x0

    .line 733
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->g(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 734
    .line 735
    .line 736
    :goto_6
    move v15, v9

    .line 737
    :goto_7
    const/16 v17, 0x1

    .line 738
    .line 739
    goto/16 :goto_e

    .line 740
    .line 741
    :pswitch_23
    const/4 v9, 0x0

    .line 742
    aget v5, v8, v2

    .line 743
    .line 744
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object v8

    .line 748
    check-cast v8, Ljava/util/List;

    .line 749
    .line 750
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->l(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 751
    .line 752
    .line 753
    goto :goto_6

    .line 754
    :pswitch_24
    const/4 v9, 0x0

    .line 755
    aget v5, v8, v2

    .line 756
    .line 757
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 758
    .line 759
    .line 760
    move-result-object v8

    .line 761
    check-cast v8, Ljava/util/List;

    .line 762
    .line 763
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->i(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 764
    .line 765
    .line 766
    goto :goto_6

    .line 767
    :pswitch_25
    const/4 v9, 0x0

    .line 768
    aget v5, v8, v2

    .line 769
    .line 770
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 771
    .line 772
    .line 773
    move-result-object v8

    .line 774
    check-cast v8, Ljava/util/List;

    .line 775
    .line 776
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->n(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 777
    .line 778
    .line 779
    goto :goto_6

    .line 780
    :pswitch_26
    const/4 v9, 0x0

    .line 781
    aget v5, v8, v2

    .line 782
    .line 783
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v8

    .line 787
    check-cast v8, Ljava/util/List;

    .line 788
    .line 789
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->o(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 790
    .line 791
    .line 792
    goto :goto_6

    .line 793
    :pswitch_27
    const/4 v9, 0x0

    .line 794
    aget v5, v8, v2

    .line 795
    .line 796
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 797
    .line 798
    .line 799
    move-result-object v8

    .line 800
    check-cast v8, Ljava/util/List;

    .line 801
    .line 802
    invoke-static {v5, v8, v6, v9}, Lcom/google/android/gms/internal/cast/s7;->k(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 803
    .line 804
    .line 805
    goto :goto_6

    .line 806
    :pswitch_28
    aget v5, v8, v2

    .line 807
    .line 808
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 809
    .line 810
    .line 811
    move-result-object v8

    .line 812
    check-cast v8, Ljava/util/List;

    .line 813
    .line 814
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 815
    .line 816
    if-eqz v8, :cond_7

    .line 817
    .line 818
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 819
    .line 820
    .line 821
    move-result v9

    .line 822
    if-nez v9, :cond_7

    .line 823
    .line 824
    const/4 v9, 0x0

    .line 825
    :goto_8
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 826
    .line 827
    .line 828
    move-result v13

    .line 829
    if-ge v9, v13, :cond_7

    .line 830
    .line 831
    invoke-interface {v8, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 832
    .line 833
    .line 834
    move-result-object v13

    .line 835
    check-cast v13, Lcom/google/android/gms/internal/cast/s6;

    .line 836
    .line 837
    invoke-virtual {v12, v5, v13}, Lcom/google/android/gms/internal/cast/t6;->m(ILcom/google/android/gms/internal/cast/s6;)V

    .line 838
    .line 839
    .line 840
    const/16 v17, 0x1

    .line 841
    .line 842
    add-int/lit8 v9, v9, 0x1

    .line 843
    .line 844
    goto :goto_8

    .line 845
    :cond_7
    const/4 v15, 0x0

    .line 846
    goto :goto_7

    .line 847
    :pswitch_29
    aget v5, v8, v2

    .line 848
    .line 849
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 850
    .line 851
    .line 852
    move-result-object v8

    .line 853
    check-cast v8, Ljava/util/List;

    .line 854
    .line 855
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 856
    .line 857
    .line 858
    move-result-object v9

    .line 859
    sget-object v12, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 860
    .line 861
    if-eqz v8, :cond_7

    .line 862
    .line 863
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 864
    .line 865
    .line 866
    move-result v12

    .line 867
    if-nez v12, :cond_7

    .line 868
    .line 869
    const/4 v12, 0x0

    .line 870
    :goto_9
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 871
    .line 872
    .line 873
    move-result v13

    .line 874
    if-ge v12, v13, :cond_7

    .line 875
    .line 876
    invoke-interface {v8, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 877
    .line 878
    .line 879
    move-result-object v13

    .line 880
    invoke-virtual {v6, v5, v13, v9}, Lcom/google/android/gms/internal/cast/w6;->a(ILjava/lang/Object;Lcom/google/android/gms/internal/cast/r7;)V

    .line 881
    .line 882
    .line 883
    const/16 v17, 0x1

    .line 884
    .line 885
    add-int/lit8 v12, v12, 0x1

    .line 886
    .line 887
    goto :goto_9

    .line 888
    :pswitch_2a
    aget v5, v8, v2

    .line 889
    .line 890
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 891
    .line 892
    .line 893
    move-result-object v8

    .line 894
    check-cast v8, Ljava/util/List;

    .line 895
    .line 896
    sget-object v9, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 897
    .line 898
    if-eqz v8, :cond_a

    .line 899
    .line 900
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 901
    .line 902
    .line 903
    move-result v9

    .line 904
    if-nez v9, :cond_a

    .line 905
    .line 906
    instance-of v9, v8, Lcom/google/android/gms/internal/cast/X6;

    .line 907
    .line 908
    if-eqz v9, :cond_9

    .line 909
    .line 910
    move-object v9, v8

    .line 911
    check-cast v9, Lcom/google/android/gms/internal/cast/X6;

    .line 912
    .line 913
    const/4 v13, 0x0

    .line 914
    :goto_a
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 915
    .line 916
    .line 917
    move-result v14

    .line 918
    if-ge v13, v14, :cond_a

    .line 919
    .line 920
    invoke-interface {v9}, Lcom/google/android/gms/internal/cast/X6;->a()Ljava/lang/Object;

    .line 921
    .line 922
    .line 923
    move-result-object v14

    .line 924
    instance-of v15, v14, Ljava/lang/String;

    .line 925
    .line 926
    if-eqz v15, :cond_8

    .line 927
    .line 928
    check-cast v14, Ljava/lang/String;

    .line 929
    .line 930
    invoke-virtual {v12, v5, v14}, Lcom/google/android/gms/internal/cast/t6;->l(ILjava/lang/String;)V

    .line 931
    .line 932
    .line 933
    :goto_b
    const/16 v17, 0x1

    .line 934
    .line 935
    goto :goto_c

    .line 936
    :cond_8
    check-cast v14, Lcom/google/android/gms/internal/cast/s6;

    .line 937
    .line 938
    invoke-virtual {v12, v5, v14}, Lcom/google/android/gms/internal/cast/t6;->m(ILcom/google/android/gms/internal/cast/s6;)V

    .line 939
    .line 940
    .line 941
    goto :goto_b

    .line 942
    :goto_c
    add-int/lit8 v13, v13, 0x1

    .line 943
    .line 944
    goto :goto_a

    .line 945
    :cond_9
    const/16 v17, 0x1

    .line 946
    .line 947
    const/4 v9, 0x0

    .line 948
    :goto_d
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 949
    .line 950
    .line 951
    move-result v13

    .line 952
    if-ge v9, v13, :cond_4

    .line 953
    .line 954
    invoke-interface {v8, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    move-result-object v13

    .line 958
    check-cast v13, Ljava/lang/String;

    .line 959
    .line 960
    invoke-virtual {v12, v5, v13}, Lcom/google/android/gms/internal/cast/t6;->l(ILjava/lang/String;)V

    .line 961
    .line 962
    .line 963
    add-int/lit8 v9, v9, 0x1

    .line 964
    .line 965
    goto :goto_d

    .line 966
    :cond_a
    const/16 v17, 0x1

    .line 967
    .line 968
    goto/16 :goto_4

    .line 969
    .line 970
    :pswitch_2b
    aget v5, v8, v2

    .line 971
    .line 972
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 973
    .line 974
    .line 975
    move-result-object v8

    .line 976
    check-cast v8, Ljava/util/List;

    .line 977
    .line 978
    const/4 v15, 0x0

    .line 979
    invoke-static {v5, v8, v6, v15}, Lcom/google/android/gms/internal/cast/s7;->p(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 980
    .line 981
    .line 982
    goto/16 :goto_e

    .line 983
    .line 984
    :pswitch_2c
    const/4 v15, 0x0

    .line 985
    aget v5, v8, v2

    .line 986
    .line 987
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 988
    .line 989
    .line 990
    move-result-object v8

    .line 991
    check-cast v8, Ljava/util/List;

    .line 992
    .line 993
    invoke-static {v5, v8, v6, v15}, Lcom/google/android/gms/internal/cast/s7;->m(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 994
    .line 995
    .line 996
    goto/16 :goto_e

    .line 997
    .line 998
    :pswitch_2d
    const/4 v15, 0x0

    .line 999
    aget v5, v8, v2

    .line 1000
    .line 1001
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v8

    .line 1005
    check-cast v8, Ljava/util/List;

    .line 1006
    .line 1007
    invoke-static {v5, v8, v6, v15}, Lcom/google/android/gms/internal/cast/s7;->h(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 1008
    .line 1009
    .line 1010
    goto/16 :goto_e

    .line 1011
    .line 1012
    :pswitch_2e
    const/4 v15, 0x0

    .line 1013
    aget v5, v8, v2

    .line 1014
    .line 1015
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v8

    .line 1019
    check-cast v8, Ljava/util/List;

    .line 1020
    .line 1021
    invoke-static {v5, v8, v6, v15}, Lcom/google/android/gms/internal/cast/s7;->j(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 1022
    .line 1023
    .line 1024
    goto/16 :goto_e

    .line 1025
    .line 1026
    :pswitch_2f
    const/4 v15, 0x0

    .line 1027
    aget v5, v8, v2

    .line 1028
    .line 1029
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v8

    .line 1033
    check-cast v8, Ljava/util/List;

    .line 1034
    .line 1035
    invoke-static {v5, v8, v6, v15}, Lcom/google/android/gms/internal/cast/s7;->f(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 1036
    .line 1037
    .line 1038
    goto/16 :goto_e

    .line 1039
    .line 1040
    :pswitch_30
    const/4 v15, 0x0

    .line 1041
    aget v5, v8, v2

    .line 1042
    .line 1043
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v8

    .line 1047
    check-cast v8, Ljava/util/List;

    .line 1048
    .line 1049
    invoke-static {v5, v8, v6, v15}, Lcom/google/android/gms/internal/cast/s7;->e(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 1050
    .line 1051
    .line 1052
    goto/16 :goto_e

    .line 1053
    .line 1054
    :pswitch_31
    const/4 v15, 0x0

    .line 1055
    aget v5, v8, v2

    .line 1056
    .line 1057
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v8

    .line 1061
    check-cast v8, Ljava/util/List;

    .line 1062
    .line 1063
    invoke-static {v5, v8, v6, v15}, Lcom/google/android/gms/internal/cast/s7;->d(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 1064
    .line 1065
    .line 1066
    goto/16 :goto_e

    .line 1067
    .line 1068
    :pswitch_32
    const/4 v15, 0x0

    .line 1069
    aget v5, v8, v2

    .line 1070
    .line 1071
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v8

    .line 1075
    check-cast v8, Ljava/util/List;

    .line 1076
    .line 1077
    invoke-static {v5, v8, v6, v15}, Lcom/google/android/gms/internal/cast/s7;->c(ILjava/util/List;Lcom/google/android/gms/internal/cast/w6;Z)V

    .line 1078
    .line 1079
    .line 1080
    goto/16 :goto_e

    .line 1081
    .line 1082
    :pswitch_33
    const/4 v15, 0x0

    .line 1083
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1084
    .line 1085
    .line 1086
    move-result v5

    .line 1087
    if-eqz v5, :cond_c

    .line 1088
    .line 1089
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v5

    .line 1093
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v8

    .line 1097
    check-cast v5, Lcom/google/android/gms/internal/cast/j6;

    .line 1098
    .line 1099
    invoke-virtual {v12, v9, v7}, Lcom/google/android/gms/internal/cast/t6;->e(II)V

    .line 1100
    .line 1101
    .line 1102
    invoke-interface {v8, v5, v6}, Lcom/google/android/gms/internal/cast/r7;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/cast/w6;)V

    .line 1103
    .line 1104
    .line 1105
    const/4 v14, 0x4

    .line 1106
    invoke-virtual {v12, v9, v14}, Lcom/google/android/gms/internal/cast/t6;->e(II)V

    .line 1107
    .line 1108
    .line 1109
    goto/16 :goto_e

    .line 1110
    .line 1111
    :pswitch_34
    const/4 v15, 0x0

    .line 1112
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1113
    .line 1114
    .line 1115
    move-result v5

    .line 1116
    if-eqz v5, :cond_c

    .line 1117
    .line 1118
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1119
    .line 1120
    .line 1121
    move-result-wide v13

    .line 1122
    add-long v19, v13, v13

    .line 1123
    .line 1124
    shr-long v13, v13, v18

    .line 1125
    .line 1126
    xor-long v13, v19, v13

    .line 1127
    .line 1128
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->i(IJ)V

    .line 1129
    .line 1130
    .line 1131
    goto/16 :goto_e

    .line 1132
    .line 1133
    :pswitch_35
    const/4 v15, 0x0

    .line 1134
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1135
    .line 1136
    .line 1137
    move-result v5

    .line 1138
    if-eqz v5, :cond_c

    .line 1139
    .line 1140
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1141
    .line 1142
    .line 1143
    move-result v0

    .line 1144
    add-int v5, v0, v0

    .line 1145
    .line 1146
    shr-int/lit8 v0, v0, 0x1f

    .line 1147
    .line 1148
    xor-int/2addr v0, v5

    .line 1149
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->g(II)V

    .line 1150
    .line 1151
    .line 1152
    goto/16 :goto_e

    .line 1153
    .line 1154
    :pswitch_36
    const/4 v15, 0x0

    .line 1155
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1156
    .line 1157
    .line 1158
    move-result v5

    .line 1159
    if-eqz v5, :cond_c

    .line 1160
    .line 1161
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1162
    .line 1163
    .line 1164
    move-result-wide v13

    .line 1165
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->j(IJ)V

    .line 1166
    .line 1167
    .line 1168
    goto/16 :goto_e

    .line 1169
    .line 1170
    :pswitch_37
    const/4 v15, 0x0

    .line 1171
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1172
    .line 1173
    .line 1174
    move-result v5

    .line 1175
    if-eqz v5, :cond_c

    .line 1176
    .line 1177
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1178
    .line 1179
    .line 1180
    move-result v0

    .line 1181
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->h(II)V

    .line 1182
    .line 1183
    .line 1184
    goto/16 :goto_e

    .line 1185
    .line 1186
    :pswitch_38
    const/4 v15, 0x0

    .line 1187
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1188
    .line 1189
    .line 1190
    move-result v5

    .line 1191
    if-eqz v5, :cond_c

    .line 1192
    .line 1193
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1194
    .line 1195
    .line 1196
    move-result v0

    .line 1197
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->f(II)V

    .line 1198
    .line 1199
    .line 1200
    goto/16 :goto_e

    .line 1201
    .line 1202
    :pswitch_39
    const/4 v15, 0x0

    .line 1203
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1204
    .line 1205
    .line 1206
    move-result v5

    .line 1207
    if-eqz v5, :cond_c

    .line 1208
    .line 1209
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1210
    .line 1211
    .line 1212
    move-result v0

    .line 1213
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->g(II)V

    .line 1214
    .line 1215
    .line 1216
    goto/16 :goto_e

    .line 1217
    .line 1218
    :pswitch_3a
    const/4 v15, 0x0

    .line 1219
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1220
    .line 1221
    .line 1222
    move-result v5

    .line 1223
    if-eqz v5, :cond_c

    .line 1224
    .line 1225
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v0

    .line 1229
    check-cast v0, Lcom/google/android/gms/internal/cast/s6;

    .line 1230
    .line 1231
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->m(ILcom/google/android/gms/internal/cast/s6;)V

    .line 1232
    .line 1233
    .line 1234
    goto/16 :goto_e

    .line 1235
    .line 1236
    :pswitch_3b
    const/4 v15, 0x0

    .line 1237
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1238
    .line 1239
    .line 1240
    move-result v5

    .line 1241
    if-eqz v5, :cond_c

    .line 1242
    .line 1243
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v5

    .line 1247
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v8

    .line 1251
    invoke-virtual {v6, v9, v5, v8}, Lcom/google/android/gms/internal/cast/w6;->a(ILjava/lang/Object;Lcom/google/android/gms/internal/cast/r7;)V

    .line 1252
    .line 1253
    .line 1254
    goto/16 :goto_e

    .line 1255
    .line 1256
    :pswitch_3c
    const/4 v15, 0x0

    .line 1257
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1258
    .line 1259
    .line 1260
    move-result v5

    .line 1261
    if-eqz v5, :cond_c

    .line 1262
    .line 1263
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v0

    .line 1267
    instance-of v5, v0, Ljava/lang/String;

    .line 1268
    .line 1269
    if-eqz v5, :cond_b

    .line 1270
    .line 1271
    check-cast v0, Ljava/lang/String;

    .line 1272
    .line 1273
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->l(ILjava/lang/String;)V

    .line 1274
    .line 1275
    .line 1276
    goto/16 :goto_e

    .line 1277
    .line 1278
    :cond_b
    check-cast v0, Lcom/google/android/gms/internal/cast/s6;

    .line 1279
    .line 1280
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->m(ILcom/google/android/gms/internal/cast/s6;)V

    .line 1281
    .line 1282
    .line 1283
    goto/16 :goto_e

    .line 1284
    .line 1285
    :pswitch_3d
    const/4 v15, 0x0

    .line 1286
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1287
    .line 1288
    .line 1289
    move-result v5

    .line 1290
    if-eqz v5, :cond_c

    .line 1291
    .line 1292
    sget-object v0, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 1293
    .line 1294
    invoke-virtual {v0, v13, v14, v1}, Lcom/google/android/gms/internal/cast/h;->b(JLjava/lang/Object;)Z

    .line 1295
    .line 1296
    .line 1297
    move-result v0

    .line 1298
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->k(IZ)V

    .line 1299
    .line 1300
    .line 1301
    goto/16 :goto_e

    .line 1302
    .line 1303
    :pswitch_3e
    const/4 v15, 0x0

    .line 1304
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1305
    .line 1306
    .line 1307
    move-result v5

    .line 1308
    if-eqz v5, :cond_c

    .line 1309
    .line 1310
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1311
    .line 1312
    .line 1313
    move-result v0

    .line 1314
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->h(II)V

    .line 1315
    .line 1316
    .line 1317
    goto :goto_e

    .line 1318
    :pswitch_3f
    const/4 v15, 0x0

    .line 1319
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1320
    .line 1321
    .line 1322
    move-result v5

    .line 1323
    if-eqz v5, :cond_c

    .line 1324
    .line 1325
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1326
    .line 1327
    .line 1328
    move-result-wide v13

    .line 1329
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->j(IJ)V

    .line 1330
    .line 1331
    .line 1332
    goto :goto_e

    .line 1333
    :pswitch_40
    const/4 v15, 0x0

    .line 1334
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1335
    .line 1336
    .line 1337
    move-result v5

    .line 1338
    if-eqz v5, :cond_c

    .line 1339
    .line 1340
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1341
    .line 1342
    .line 1343
    move-result v0

    .line 1344
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->f(II)V

    .line 1345
    .line 1346
    .line 1347
    goto :goto_e

    .line 1348
    :pswitch_41
    const/4 v15, 0x0

    .line 1349
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1350
    .line 1351
    .line 1352
    move-result v5

    .line 1353
    if-eqz v5, :cond_c

    .line 1354
    .line 1355
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1356
    .line 1357
    .line 1358
    move-result-wide v13

    .line 1359
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->i(IJ)V

    .line 1360
    .line 1361
    .line 1362
    goto :goto_e

    .line 1363
    :pswitch_42
    const/4 v15, 0x0

    .line 1364
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1365
    .line 1366
    .line 1367
    move-result v5

    .line 1368
    if-eqz v5, :cond_c

    .line 1369
    .line 1370
    invoke-virtual {v11, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1371
    .line 1372
    .line 1373
    move-result-wide v13

    .line 1374
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->i(IJ)V

    .line 1375
    .line 1376
    .line 1377
    goto :goto_e

    .line 1378
    :pswitch_43
    const/4 v15, 0x0

    .line 1379
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1380
    .line 1381
    .line 1382
    move-result v5

    .line 1383
    if-eqz v5, :cond_c

    .line 1384
    .line 1385
    sget-object v0, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 1386
    .line 1387
    invoke-virtual {v0, v13, v14, v1}, Lcom/google/android/gms/internal/cast/h;->d(JLjava/lang/Object;)F

    .line 1388
    .line 1389
    .line 1390
    move-result v0

    .line 1391
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 1392
    .line 1393
    .line 1394
    move-result v0

    .line 1395
    invoke-virtual {v12, v9, v0}, Lcom/google/android/gms/internal/cast/t6;->h(II)V

    .line 1396
    .line 1397
    .line 1398
    goto :goto_e

    .line 1399
    :pswitch_44
    const/4 v15, 0x0

    .line 1400
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 1401
    .line 1402
    .line 1403
    move-result v5

    .line 1404
    if-eqz v5, :cond_c

    .line 1405
    .line 1406
    sget-object v0, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 1407
    .line 1408
    invoke-virtual {v0, v13, v14, v1}, Lcom/google/android/gms/internal/cast/h;->f(JLjava/lang/Object;)D

    .line 1409
    .line 1410
    .line 1411
    move-result-wide v13

    .line 1412
    invoke-static {v13, v14}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 1413
    .line 1414
    .line 1415
    move-result-wide v13

    .line 1416
    invoke-virtual {v12, v9, v13, v14}, Lcom/google/android/gms/internal/cast/t6;->j(IJ)V

    .line 1417
    .line 1418
    .line 1419
    :cond_c
    :goto_e
    add-int/2addr v2, v7

    .line 1420
    const v12, 0xfffff

    .line 1421
    .line 1422
    .line 1423
    move-object/from16 v0, p0

    .line 1424
    .line 1425
    goto/16 :goto_1

    .line 1426
    .line 1427
    :cond_d
    invoke-interface {v10}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1428
    .line 1429
    .line 1430
    move-result-object v0

    .line 1431
    check-cast v0, Lcom/google/android/gms/internal/cast/J6;

    .line 1432
    .line 1433
    throw v16

    .line 1434
    :cond_e
    const/16 v16, 0x0

    .line 1435
    .line 1436
    if-nez v10, :cond_f

    .line 1437
    .line 1438
    move-object v0, v1

    .line 1439
    check-cast v0, Lcom/google/android/gms/internal/cast/K6;

    .line 1440
    .line 1441
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/K6;->zzc:Lcom/google/android/gms/internal/cast/d;

    .line 1442
    .line 1443
    return-void

    .line 1444
    :cond_f
    invoke-interface {v10}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v0

    .line 1448
    check-cast v0, Lcom/google/android/gms/internal/cast/J6;

    .line 1449
    .line 1450
    throw v16

    .line 1451
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Ljava/lang/Object;)Z
    .locals 14

    .line 1
    const/4 v6, 0x0

    .line 2
    const v7, 0xfffff

    .line 3
    .line 4
    .line 5
    move v3, v6

    .line 6
    move v8, v3

    .line 7
    move v2, v7

    .line 8
    :goto_0
    iget v4, p0, Lcom/google/android/gms/internal/cast/l7;->f:I

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    if-ge v8, v4, :cond_b

    .line 12
    .line 13
    iget-object v4, p0, Lcom/google/android/gms/internal/cast/l7;->e:[I

    .line 14
    .line 15
    aget v4, v4, v8

    .line 16
    .line 17
    iget-object v9, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 18
    .line 19
    aget v10, v9, v4

    .line 20
    .line 21
    invoke-virtual {p0, v4}, Lcom/google/android/gms/internal/cast/l7;->q(I)I

    .line 22
    .line 23
    .line 24
    move-result v11

    .line 25
    add-int/lit8 v12, v4, 0x2

    .line 26
    .line 27
    aget v9, v9, v12

    .line 28
    .line 29
    and-int v12, v9, v7

    .line 30
    .line 31
    ushr-int/lit8 v9, v9, 0x14

    .line 32
    .line 33
    shl-int/2addr v5, v9

    .line 34
    if-eq v12, v2, :cond_1

    .line 35
    .line 36
    if-eq v12, v7, :cond_0

    .line 37
    .line 38
    int-to-long v2, v12

    .line 39
    sget-object v9, Lcom/google/android/gms/internal/cast/l7;->j:Lsun/misc/Unsafe;

    .line 40
    .line 41
    invoke-virtual {v9, p1, v2, v3}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    :cond_0
    move v2, v4

    .line 46
    move v4, v3

    .line 47
    move v3, v12

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move v13, v3

    .line 50
    move v3, v2

    .line 51
    move v2, v4

    .line 52
    move v4, v13

    .line 53
    :goto_1
    const/high16 v9, 0x10000000

    .line 54
    .line 55
    and-int/2addr v9, v11

    .line 56
    if-eqz v9, :cond_2

    .line 57
    .line 58
    move-object v0, p0

    .line 59
    move-object v1, p1

    .line 60
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 61
    .line 62
    .line 63
    move-result v9

    .line 64
    if-eqz v9, :cond_9

    .line 65
    .line 66
    :cond_2
    invoke-static {v11}, Lcom/google/android/gms/internal/cast/l7;->r(I)I

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    const/16 v12, 0x9

    .line 71
    .line 72
    if-eq v9, v12, :cond_8

    .line 73
    .line 74
    const/16 v12, 0x11

    .line 75
    .line 76
    if-eq v9, v12, :cond_8

    .line 77
    .line 78
    const/16 v5, 0x1b

    .line 79
    .line 80
    if-eq v9, v5, :cond_6

    .line 81
    .line 82
    const/16 v5, 0x3c

    .line 83
    .line 84
    if-eq v9, v5, :cond_5

    .line 85
    .line 86
    const/16 v5, 0x44

    .line 87
    .line 88
    if-eq v9, v5, :cond_5

    .line 89
    .line 90
    const/16 v5, 0x31

    .line 91
    .line 92
    if-eq v9, v5, :cond_6

    .line 93
    .line 94
    const/16 v5, 0x32

    .line 95
    .line 96
    if-eq v9, v5, :cond_3

    .line 97
    .line 98
    goto/16 :goto_4

    .line 99
    .line 100
    :cond_3
    and-int v5, v11, v7

    .line 101
    .line 102
    int-to-long v9, v5

    .line 103
    invoke-static {v9, v10, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    check-cast v5, Lcom/google/android/gms/internal/cast/d7;

    .line 108
    .line 109
    invoke-virtual {v5}, Ljava/util/HashMap;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-eqz v5, :cond_4

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_4
    div-int/lit8 v4, v2, 0x3

    .line 117
    .line 118
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/l7;->b:[Ljava/lang/Object;

    .line 119
    .line 120
    add-int/2addr v4, v4

    .line 121
    aget-object v0, v0, v4

    .line 122
    .line 123
    check-cast v0, Lcom/google/android/gms/internal/cast/c7;

    .line 124
    .line 125
    const/4 v0, 0x0

    .line 126
    throw v0

    .line 127
    :cond_5
    invoke-virtual {p0, v10, v2, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-eqz v5, :cond_a

    .line 132
    .line 133
    invoke-virtual {p0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    and-int v5, v11, v7

    .line 138
    .line 139
    int-to-long v9, v5

    .line 140
    invoke-static {v9, v10, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-interface {v2, v5}, Lcom/google/android/gms/internal/cast/r7;->g(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-nez v2, :cond_a

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_6
    and-int v5, v11, v7

    .line 152
    .line 153
    int-to-long v9, v5

    .line 154
    invoke-static {v9, v10, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    check-cast v5, Ljava/util/List;

    .line 159
    .line 160
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 161
    .line 162
    .line 163
    move-result v9

    .line 164
    if-nez v9, :cond_a

    .line 165
    .line 166
    invoke-virtual {p0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    move v9, v6

    .line 171
    :goto_2
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 172
    .line 173
    .line 174
    move-result v10

    .line 175
    if-ge v9, v10, :cond_a

    .line 176
    .line 177
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v10

    .line 181
    invoke-interface {v2, v10}, Lcom/google/android/gms/internal/cast/r7;->g(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v10

    .line 185
    if-nez v10, :cond_7

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_7
    add-int/lit8 v9, v9, 0x1

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_8
    move-object v0, p0

    .line 192
    move-object v1, p1

    .line 193
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/l7;->w(Ljava/lang/Object;IIII)Z

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    if-eqz v5, :cond_a

    .line 198
    .line 199
    invoke-virtual {p0, v2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    and-int v5, v11, v7

    .line 204
    .line 205
    int-to-long v9, v5

    .line 206
    invoke-static {v9, v10, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    invoke-interface {v2, v5}, Lcom/google/android/gms/internal/cast/r7;->g(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    if-nez v2, :cond_a

    .line 215
    .line 216
    :cond_9
    :goto_3
    return v6

    .line 217
    :cond_a
    :goto_4
    add-int/lit8 v8, v8, 0x1

    .line 218
    .line 219
    move v2, v3

    .line 220
    move v3, v4

    .line 221
    goto/16 :goto_0

    .line 222
    .line 223
    :cond_b
    iget-boolean v0, p0, Lcom/google/android/gms/internal/cast/l7;->d:Z

    .line 224
    .line 225
    if-eqz v0, :cond_c

    .line 226
    .line 227
    move-object v0, p1

    .line 228
    check-cast v0, Lcom/google/android/gms/internal/cast/I6;

    .line 229
    .line 230
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/I6;->zzb:Lcom/google/android/gms/internal/cast/C6;

    .line 231
    .line 232
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/C6;->c()Z

    .line 233
    .line 234
    .line 235
    :cond_c
    return v5
.end method

.method public final h(Ljava/lang/Object;)V
    .locals 7

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/cast/l7;->s(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    instance-of v0, p1, Lcom/google/android/gms/internal/cast/K6;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lcom/google/android/gms/internal/cast/K6;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/K6;->g()V

    .line 18
    .line 19
    .line 20
    iput v1, v0, Lcom/google/android/gms/internal/cast/j6;->zza:I

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/K6;->n()V

    .line 23
    .line 24
    .line 25
    :cond_1
    move v0, v1

    .line 26
    :goto_0
    iget-object v2, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 27
    .line 28
    array-length v3, v2

    .line 29
    if-ge v0, v3, :cond_5

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/cast/l7;->q(I)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    const v4, 0xfffff

    .line 36
    .line 37
    .line 38
    and-int/2addr v4, v3

    .line 39
    invoke-static {v3}, Lcom/google/android/gms/internal/cast/l7;->r(I)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    int-to-long v4, v4

    .line 44
    const/16 v6, 0x9

    .line 45
    .line 46
    if-eq v3, v6, :cond_3

    .line 47
    .line 48
    const/16 v6, 0x3c

    .line 49
    .line 50
    if-eq v3, v6, :cond_2

    .line 51
    .line 52
    const/16 v6, 0x44

    .line 53
    .line 54
    if-eq v3, v6, :cond_2

    .line 55
    .line 56
    packed-switch v3, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :pswitch_0
    sget-object v2, Lcom/google/android/gms/internal/cast/l7;->j:Lsun/misc/Unsafe;

    .line 61
    .line 62
    invoke-virtual {v2, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    if-eqz v3, :cond_4

    .line 67
    .line 68
    move-object v6, v3

    .line 69
    check-cast v6, Lcom/google/android/gms/internal/cast/d7;

    .line 70
    .line 71
    iput-boolean v1, v6, Lcom/google/android/gms/internal/cast/d7;->a:Z

    .line 72
    .line 73
    invoke-virtual {v2, p1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :pswitch_1
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Lcom/google/android/gms/internal/cast/P6;

    .line 82
    .line 83
    invoke-interface {v2}, Lcom/google/android/gms/internal/cast/P6;->b()V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    aget v2, v2, v0

    .line 88
    .line 89
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_4

    .line 94
    .line 95
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    sget-object v3, Lcom/google/android/gms/internal/cast/l7;->j:Lsun/misc/Unsafe;

    .line 100
    .line 101
    invoke-virtual {v3, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/cast/r7;->h(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_3
    :pswitch_2
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_4

    .line 114
    .line 115
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    sget-object v3, Lcom/google/android/gms/internal/cast/l7;->j:Lsun/misc/Unsafe;

    .line 120
    .line 121
    invoke-virtual {v3, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/cast/r7;->h(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    :cond_4
    :goto_1
    add-int/lit8 v0, v0, 0x3

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_5
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/l7;->g:Lcom/google/android/gms/internal/cast/B1;

    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    move-object v0, p1

    .line 137
    check-cast v0, Lcom/google/android/gms/internal/cast/K6;

    .line 138
    .line 139
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/K6;->zzc:Lcom/google/android/gms/internal/cast/d;

    .line 140
    .line 141
    iget-boolean v2, v0, Lcom/google/android/gms/internal/cast/d;->d:Z

    .line 142
    .line 143
    if-eqz v2, :cond_6

    .line 144
    .line 145
    iput-boolean v1, v0, Lcom/google/android/gms/internal/cast/d;->d:Z

    .line 146
    .line 147
    :cond_6
    iget-boolean v0, p0, Lcom/google/android/gms/internal/cast/l7;->d:Z

    .line 148
    .line 149
    if-eqz v0, :cond_7

    .line 150
    .line 151
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/l7;->h:Lcom/google/android/gms/internal/cast/z6;

    .line 152
    .line 153
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    check-cast p1, Lcom/google/android/gms/internal/cast/I6;

    .line 157
    .line 158
    iget-object p0, p1, Lcom/google/android/gms/internal/cast/I6;->zzb:Lcom/google/android/gms/internal/cast/C6;

    .line 159
    .line 160
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/C6;->a()V

    .line 161
    .line 162
    .line 163
    :cond_7
    :goto_2
    return-void

    .line 164
    nop

    .line 165
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final i(ILjava/lang/Object;)Z
    .locals 6

    .line 1
    add-int/lit8 v0, p1, 0x2

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 4
    .line 5
    aget v0, v1, v0

    .line 6
    .line 7
    const v1, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int v2, v0, v1

    .line 11
    .line 12
    int-to-long v2, v2

    .line 13
    const-wide/32 v4, 0xfffff

    .line 14
    .line 15
    .line 16
    cmp-long v4, v2, v4

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    if-nez v4, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/l7;->q(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    and-int p1, p0, v1

    .line 26
    .line 27
    invoke-static {p0}, Lcom/google/android/gms/internal/cast/l7;->r(I)I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    int-to-long v0, p1

    .line 32
    const-wide/16 v2, 0x0

    .line 33
    .line 34
    packed-switch p0, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :pswitch_0
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-eqz p0, :cond_3

    .line 48
    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :pswitch_1
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 52
    .line 53
    .line 54
    move-result-wide p0

    .line 55
    cmp-long p0, p0, v2

    .line 56
    .line 57
    if-eqz p0, :cond_3

    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :pswitch_2
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-eqz p0, :cond_3

    .line 66
    .line 67
    goto/16 :goto_0

    .line 68
    .line 69
    :pswitch_3
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 70
    .line 71
    .line 72
    move-result-wide p0

    .line 73
    cmp-long p0, p0, v2

    .line 74
    .line 75
    if-eqz p0, :cond_3

    .line 76
    .line 77
    goto/16 :goto_0

    .line 78
    .line 79
    :pswitch_4
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_3

    .line 84
    .line 85
    goto/16 :goto_0

    .line 86
    .line 87
    :pswitch_5
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-eqz p0, :cond_3

    .line 92
    .line 93
    goto/16 :goto_0

    .line 94
    .line 95
    :pswitch_6
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    if-eqz p0, :cond_3

    .line 100
    .line 101
    goto/16 :goto_0

    .line 102
    .line 103
    :pswitch_7
    sget-object p0, Lcom/google/android/gms/internal/cast/s6;->b:Lcom/google/android/gms/internal/cast/r6;

    .line 104
    .line 105
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/r6;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    if-nez p0, :cond_3

    .line 114
    .line 115
    goto/16 :goto_0

    .line 116
    .line 117
    :pswitch_8
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-eqz p0, :cond_3

    .line 122
    .line 123
    goto/16 :goto_0

    .line 124
    .line 125
    :pswitch_9
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    instance-of p1, p0, Ljava/lang/String;

    .line 130
    .line 131
    if-eqz p1, :cond_0

    .line 132
    .line 133
    check-cast p0, Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    if-nez p0, :cond_3

    .line 140
    .line 141
    goto/16 :goto_0

    .line 142
    .line 143
    :cond_0
    instance-of p1, p0, Lcom/google/android/gms/internal/cast/s6;

    .line 144
    .line 145
    if-eqz p1, :cond_1

    .line 146
    .line 147
    sget-object p1, Lcom/google/android/gms/internal/cast/s6;->b:Lcom/google/android/gms/internal/cast/r6;

    .line 148
    .line 149
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/cast/r6;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    if-nez p0, :cond_3

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 157
    .line 158
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 159
    .line 160
    .line 161
    throw p0

    .line 162
    :pswitch_a
    sget-object p0, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 163
    .line 164
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/cast/h;->b(JLjava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    return p0

    .line 169
    :pswitch_b
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    if-eqz p0, :cond_3

    .line 174
    .line 175
    goto :goto_0

    .line 176
    :pswitch_c
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 177
    .line 178
    .line 179
    move-result-wide p0

    .line 180
    cmp-long p0, p0, v2

    .line 181
    .line 182
    if-eqz p0, :cond_3

    .line 183
    .line 184
    goto :goto_0

    .line 185
    :pswitch_d
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 186
    .line 187
    .line 188
    move-result p0

    .line 189
    if-eqz p0, :cond_3

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :pswitch_e
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 193
    .line 194
    .line 195
    move-result-wide p0

    .line 196
    cmp-long p0, p0, v2

    .line 197
    .line 198
    if-eqz p0, :cond_3

    .line 199
    .line 200
    goto :goto_0

    .line 201
    :pswitch_f
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->g(JLjava/lang/Object;)J

    .line 202
    .line 203
    .line 204
    move-result-wide p0

    .line 205
    cmp-long p0, p0, v2

    .line 206
    .line 207
    if-eqz p0, :cond_3

    .line 208
    .line 209
    goto :goto_0

    .line 210
    :pswitch_10
    sget-object p0, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 211
    .line 212
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/cast/h;->d(JLjava/lang/Object;)F

    .line 213
    .line 214
    .line 215
    move-result p0

    .line 216
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 217
    .line 218
    .line 219
    move-result p0

    .line 220
    if-eqz p0, :cond_3

    .line 221
    .line 222
    goto :goto_0

    .line 223
    :pswitch_11
    sget-object p0, Lcom/google/android/gms/internal/cast/i;->c:Lcom/google/android/gms/internal/cast/h;

    .line 224
    .line 225
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/cast/h;->f(JLjava/lang/Object;)D

    .line 226
    .line 227
    .line 228
    move-result-wide p0

    .line 229
    invoke-static {p0, p1}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 230
    .line 231
    .line 232
    move-result-wide p0

    .line 233
    cmp-long p0, p0, v2

    .line 234
    .line 235
    if-eqz p0, :cond_3

    .line 236
    .line 237
    goto :goto_0

    .line 238
    :cond_2
    ushr-int/lit8 p0, v0, 0x14

    .line 239
    .line 240
    shl-int p0, v5, p0

    .line 241
    .line 242
    invoke-static {v2, v3, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    and-int/2addr p0, p1

    .line 247
    if-eqz p0, :cond_3

    .line 248
    .line 249
    :goto_0
    return v5

    .line 250
    :cond_3
    const/4 p0, 0x0

    .line 251
    return p0

    .line 252
    nop

    .line 253
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final j(ILjava/lang/Object;)V
    .locals 4

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 4
    .line 5
    aget p0, p0, p1

    .line 6
    .line 7
    const p1, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p1, p0

    .line 11
    int-to-long v0, p1

    .line 12
    const-wide/32 v2, 0xfffff

    .line 13
    .line 14
    .line 15
    cmp-long p1, v0, v2

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    ushr-int/lit8 p0, p0, 0x14

    .line 21
    .line 22
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/4 v2, 0x1

    .line 27
    shl-int p0, v2, p0

    .line 28
    .line 29
    or-int/2addr p0, p1

    .line 30
    invoke-static {p0, v0, v1, p2}, Lcom/google/android/gms/internal/cast/i;->f(IJLjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final k(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    add-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 4
    .line 5
    aget p0, p0, p2

    .line 6
    .line 7
    const p2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p0, p2

    .line 11
    int-to-long v0, p0

    .line 12
    invoke-static {v0, v1, p3}, Lcom/google/android/gms/internal/cast/i;->e(JLjava/lang/Object;)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-ne p0, p1, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final n(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p2, p3}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/l7;->q(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0xfffff

    .line 13
    .line 14
    .line 15
    and-int/2addr v0, v1

    .line 16
    sget-object v1, Lcom/google/android/gms/internal/cast/l7;->j:Lsun/misc/Unsafe;

    .line 17
    .line 18
    int-to-long v2, v0

    .line 19
    invoke-virtual {v1, p3, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_4

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/l7;->s(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {p3}, Lcom/google/android/gms/internal/cast/r7;->a()Lcom/google/android/gms/internal/cast/K6;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p3, v4, v0}, Lcom/google/android/gms/internal/cast/r7;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/cast/l7;->j(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {v1, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, Lcom/google/android/gms/internal/cast/l7;->s(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-nez p2, :cond_3

    .line 68
    .line 69
    invoke-interface {p3}, Lcom/google/android/gms/internal/cast/r7;->a()Lcom/google/android/gms/internal/cast/K6;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-interface {p3, p2, p0}, Lcom/google/android/gms/internal/cast/r7;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, p1, v2, v3, p2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object p0, p2

    .line 80
    :cond_3
    invoke-interface {p3, p0, v0}, Lcom/google/android/gms/internal/cast/r7;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 87
    .line 88
    aget p0, p0, p2

    .line 89
    .line 90
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 99
    .line 100
    .line 101
    move-result p3

    .line 102
    add-int/lit8 p3, p3, 0x26

    .line 103
    .line 104
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    new-instance v1, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    add-int/2addr p3, v0

    .line 111
    invoke-direct {v1, p3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 112
    .line 113
    .line 114
    const-string p3, "Source subfield "

    .line 115
    .line 116
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string p0, " is present but null: "

    .line 123
    .line 124
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw p1
.end method

.method public final o(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 2
    .line 3
    aget v1, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, v1, p2, p3}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/l7;->q(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const v3, 0xfffff

    .line 17
    .line 18
    .line 19
    and-int/2addr v2, v3

    .line 20
    sget-object v4, Lcom/google/android/gms/internal/cast/l7;->j:Lsun/misc/Unsafe;

    .line 21
    .line 22
    int-to-long v5, v2

    .line 23
    invoke-virtual {v4, p3, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_4

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/l7;->p(I)Lcom/google/android/gms/internal/cast/r7;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p0, v1, p2, p1}, Lcom/google/android/gms/internal/cast/l7;->k(IILjava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_2

    .line 38
    .line 39
    invoke-static {v2}, Lcom/google/android/gms/internal/cast/l7;->s(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v4, p1, v5, v6, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p3}, Lcom/google/android/gms/internal/cast/r7;->a()Lcom/google/android/gms/internal/cast/K6;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-interface {p3, p0, v2}, Lcom/google/android/gms/internal/cast/r7;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, p1, v5, v6, p0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    add-int/lit8 p2, p2, 0x2

    .line 60
    .line 61
    aget p0, v0, p2

    .line 62
    .line 63
    and-int/2addr p0, v3

    .line 64
    int-to-long p2, p0

    .line 65
    invoke-static {v1, p2, p3, p1}, Lcom/google/android/gms/internal/cast/i;->f(IJLjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    invoke-virtual {v4, p1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {p0}, Lcom/google/android/gms/internal/cast/l7;->s(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-nez p2, :cond_3

    .line 78
    .line 79
    invoke-interface {p3}, Lcom/google/android/gms/internal/cast/r7;->a()Lcom/google/android/gms/internal/cast/K6;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-interface {p3, p2, p0}, Lcom/google/android/gms/internal/cast/r7;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v4, p1, v5, v6, p2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object p0, p2

    .line 90
    :cond_3
    invoke-interface {p3, p0, v2}, Lcom/google/android/gms/internal/cast/r7;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 95
    .line 96
    aget p1, v0, p2

    .line 97
    .line 98
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 107
    .line 108
    .line 109
    move-result p3

    .line 110
    add-int/lit8 p3, p3, 0x26

    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    new-instance v1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    add-int/2addr p3, v0

    .line 119
    invoke-direct {v1, p3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 120
    .line 121
    .line 122
    const-string p3, "Source subfield "

    .line 123
    .line 124
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string p1, " is present but null: "

    .line 131
    .line 132
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw p0
.end method

.method public final p(I)Lcom/google/android/gms/internal/cast/r7;
    .locals 2

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    add-int/2addr p1, p1

    .line 4
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/l7;->b:[Ljava/lang/Object;

    .line 5
    .line 6
    aget-object v0, p0, p1

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/gms/internal/cast/r7;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    add-int/lit8 v0, p1, 0x1

    .line 14
    .line 15
    sget-object v1, Lcom/google/android/gms/internal/cast/o7;->c:Lcom/google/android/gms/internal/cast/o7;

    .line 16
    .line 17
    aget-object v0, p0, v0

    .line 18
    .line 19
    check-cast v0, Ljava/lang/Class;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/cast/o7;->a(Ljava/lang/Class;)Lcom/google/android/gms/internal/cast/r7;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    aput-object v0, p0, p1

    .line 26
    .line 27
    return-object v0
.end method

.method public final q(I)I
    .locals 0

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/l7;->a:[I

    .line 4
    .line 5
    aget p0, p0, p1

    .line 6
    .line 7
    return p0
.end method

.method public final v(Lcom/google/android/gms/internal/cast/K6;Lcom/google/android/gms/internal/cast/K6;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p3, p1}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p3, p2}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-ne p1, p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final w(Ljava/lang/Object;IIII)Z
    .locals 1

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    if-ne p3, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/cast/l7;->i(ILjava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0

    .line 11
    :cond_0
    and-int p0, p4, p5

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return p0
.end method
