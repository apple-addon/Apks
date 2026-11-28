.class public final Lׅ/lw2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/rw2;


# static fields
.field public static final X:[I

.field public static final x:Lsun/misc/Unsafe;


# instance fields
.field public final A:[I

.field public final B:[Ljava/lang/Object;

.field public final А:Lׅ/kv2;

.field public final В:[I

.field public final Х:Lׅ/cc0;

.field public final х:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lׅ/lw2;->X:[I

    .line 5
    .line 6
    invoke-static {}, Lׅ/ax2;->y()Lsun/misc/Unsafe;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lׅ/lw2;->x:Lsun/misc/Unsafe;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>([I[Ljava/lang/Object;Lׅ/kv2;[IILׅ/cc0;Lׅ/oc0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/lw2;->В:[I

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/lw2;->B:[Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p4, p0, Lׅ/lw2;->A:[I

    .line 9
    .line 10
    iput p5, p0, Lׅ/lw2;->х:I

    .line 11
    .line 12
    iput-object p6, p0, Lׅ/lw2;->Х:Lׅ/cc0;

    .line 13
    .line 14
    iput-object p3, p0, Lׅ/lw2;->А:Lׅ/kv2;

    .line 15
    .line 16
    return-void
.end method

.method public static K(JLjava/lang/Object;)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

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

.method public static y(Ljava/lang/Object;)Z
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
    instance-of v0, p0, Lׅ/wv2;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Lׅ/wv2;

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/wv2;->X()Z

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

.method public static К(Lׅ/qw2;Lׅ/cc0;Lׅ/oc0;)Lׅ/lw2;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/qw2;

    .line 4
    .line 5
    if-eqz v1, :cond_37

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/qw2;->B:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    const v5, 0xd800

    .line 19
    .line 20
    .line 21
    if-lt v4, v5, :cond_0

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    :goto_0
    add-int/lit8 v7, v4, 0x1

    .line 25
    .line 26
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-lt v4, v5, :cond_1

    .line 31
    .line 32
    move v4, v7

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v7, 0x1

    .line 35
    :cond_1
    add-int/lit8 v4, v7, 0x1

    .line 36
    .line 37
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-lt v7, v5, :cond_3

    .line 42
    .line 43
    and-int/lit16 v7, v7, 0x1fff

    .line 44
    .line 45
    const/16 v9, 0xd

    .line 46
    .line 47
    :goto_1
    add-int/lit8 v10, v4, 0x1

    .line 48
    .line 49
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-lt v4, v5, :cond_2

    .line 54
    .line 55
    and-int/lit16 v4, v4, 0x1fff

    .line 56
    .line 57
    shl-int/2addr v4, v9

    .line 58
    or-int/2addr v7, v4

    .line 59
    add-int/lit8 v9, v9, 0xd

    .line 60
    .line 61
    move v4, v10

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    shl-int/2addr v4, v9

    .line 64
    or-int/2addr v7, v4

    .line 65
    move v4, v10

    .line 66
    :cond_3
    if-nez v7, :cond_4

    .line 67
    .line 68
    sget-object v7, Lׅ/lw2;->X:[I

    .line 69
    .line 70
    move-object v13, v7

    .line 71
    const/4 v7, 0x0

    .line 72
    const/4 v9, 0x0

    .line 73
    const/4 v10, 0x0

    .line 74
    const/4 v11, 0x0

    .line 75
    const/4 v14, 0x0

    .line 76
    goto/16 :goto_a

    .line 77
    .line 78
    :cond_4
    add-int/lit8 v7, v4, 0x1

    .line 79
    .line 80
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-lt v4, v5, :cond_6

    .line 85
    .line 86
    and-int/lit16 v4, v4, 0x1fff

    .line 87
    .line 88
    const/16 v9, 0xd

    .line 89
    .line 90
    :goto_2
    add-int/lit8 v10, v7, 0x1

    .line 91
    .line 92
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    if-lt v7, v5, :cond_5

    .line 97
    .line 98
    and-int/lit16 v7, v7, 0x1fff

    .line 99
    .line 100
    shl-int/2addr v7, v9

    .line 101
    or-int/2addr v4, v7

    .line 102
    add-int/lit8 v9, v9, 0xd

    .line 103
    .line 104
    move v7, v10

    .line 105
    goto :goto_2

    .line 106
    :cond_5
    shl-int/2addr v7, v9

    .line 107
    or-int/2addr v4, v7

    .line 108
    move v7, v10

    .line 109
    :cond_6
    add-int/lit8 v9, v7, 0x1

    .line 110
    .line 111
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    if-lt v7, v5, :cond_8

    .line 116
    .line 117
    and-int/lit16 v7, v7, 0x1fff

    .line 118
    .line 119
    const/16 v10, 0xd

    .line 120
    .line 121
    :goto_3
    add-int/lit8 v11, v9, 0x1

    .line 122
    .line 123
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 124
    .line 125
    .line 126
    move-result v9

    .line 127
    if-lt v9, v5, :cond_7

    .line 128
    .line 129
    and-int/lit16 v9, v9, 0x1fff

    .line 130
    .line 131
    shl-int/2addr v9, v10

    .line 132
    or-int/2addr v7, v9

    .line 133
    add-int/lit8 v10, v10, 0xd

    .line 134
    .line 135
    move v9, v11

    .line 136
    goto :goto_3

    .line 137
    :cond_7
    shl-int/2addr v9, v10

    .line 138
    or-int/2addr v7, v9

    .line 139
    move v9, v11

    .line 140
    :cond_8
    add-int/lit8 v10, v9, 0x1

    .line 141
    .line 142
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 143
    .line 144
    .line 145
    move-result v9

    .line 146
    if-lt v9, v5, :cond_a

    .line 147
    .line 148
    :goto_4
    add-int/lit8 v9, v10, 0x1

    .line 149
    .line 150
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    if-lt v10, v5, :cond_9

    .line 155
    .line 156
    move v10, v9

    .line 157
    goto :goto_4

    .line 158
    :cond_9
    move v10, v9

    .line 159
    :cond_a
    add-int/lit8 v9, v10, 0x1

    .line 160
    .line 161
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 162
    .line 163
    .line 164
    move-result v10

    .line 165
    if-lt v10, v5, :cond_c

    .line 166
    .line 167
    :goto_5
    add-int/lit8 v10, v9, 0x1

    .line 168
    .line 169
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 170
    .line 171
    .line 172
    move-result v9

    .line 173
    if-lt v9, v5, :cond_b

    .line 174
    .line 175
    move v9, v10

    .line 176
    goto :goto_5

    .line 177
    :cond_b
    move v9, v10

    .line 178
    :cond_c
    add-int/lit8 v10, v9, 0x1

    .line 179
    .line 180
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 181
    .line 182
    .line 183
    move-result v9

    .line 184
    if-lt v9, v5, :cond_e

    .line 185
    .line 186
    and-int/lit16 v9, v9, 0x1fff

    .line 187
    .line 188
    const/16 v11, 0xd

    .line 189
    .line 190
    :goto_6
    add-int/lit8 v12, v10, 0x1

    .line 191
    .line 192
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 193
    .line 194
    .line 195
    move-result v10

    .line 196
    if-lt v10, v5, :cond_d

    .line 197
    .line 198
    and-int/lit16 v10, v10, 0x1fff

    .line 199
    .line 200
    shl-int/2addr v10, v11

    .line 201
    or-int/2addr v9, v10

    .line 202
    add-int/lit8 v11, v11, 0xd

    .line 203
    .line 204
    move v10, v12

    .line 205
    goto :goto_6

    .line 206
    :cond_d
    shl-int/2addr v10, v11

    .line 207
    or-int/2addr v9, v10

    .line 208
    move v10, v12

    .line 209
    :cond_e
    add-int/lit8 v11, v10, 0x1

    .line 210
    .line 211
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 212
    .line 213
    .line 214
    move-result v10

    .line 215
    if-lt v10, v5, :cond_10

    .line 216
    .line 217
    and-int/lit16 v10, v10, 0x1fff

    .line 218
    .line 219
    const/16 v12, 0xd

    .line 220
    .line 221
    :goto_7
    add-int/lit8 v13, v11, 0x1

    .line 222
    .line 223
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 224
    .line 225
    .line 226
    move-result v11

    .line 227
    if-lt v11, v5, :cond_f

    .line 228
    .line 229
    and-int/lit16 v11, v11, 0x1fff

    .line 230
    .line 231
    shl-int/2addr v11, v12

    .line 232
    or-int/2addr v10, v11

    .line 233
    add-int/lit8 v12, v12, 0xd

    .line 234
    .line 235
    move v11, v13

    .line 236
    goto :goto_7

    .line 237
    :cond_f
    shl-int/2addr v11, v12

    .line 238
    or-int/2addr v10, v11

    .line 239
    move v11, v13

    .line 240
    :cond_10
    add-int/lit8 v12, v11, 0x1

    .line 241
    .line 242
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 243
    .line 244
    .line 245
    move-result v11

    .line 246
    if-lt v11, v5, :cond_12

    .line 247
    .line 248
    and-int/lit16 v11, v11, 0x1fff

    .line 249
    .line 250
    const/16 v13, 0xd

    .line 251
    .line 252
    :goto_8
    add-int/lit8 v14, v12, 0x1

    .line 253
    .line 254
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    .line 255
    .line 256
    .line 257
    move-result v12

    .line 258
    if-lt v12, v5, :cond_11

    .line 259
    .line 260
    and-int/lit16 v12, v12, 0x1fff

    .line 261
    .line 262
    shl-int/2addr v12, v13

    .line 263
    or-int/2addr v11, v12

    .line 264
    add-int/lit8 v13, v13, 0xd

    .line 265
    .line 266
    move v12, v14

    .line 267
    goto :goto_8

    .line 268
    :cond_11
    shl-int/2addr v12, v13

    .line 269
    or-int/2addr v11, v12

    .line 270
    move v12, v14

    .line 271
    :cond_12
    add-int/lit8 v13, v12, 0x1

    .line 272
    .line 273
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    .line 274
    .line 275
    .line 276
    move-result v12

    .line 277
    if-lt v12, v5, :cond_14

    .line 278
    .line 279
    and-int/lit16 v12, v12, 0x1fff

    .line 280
    .line 281
    const/16 v14, 0xd

    .line 282
    .line 283
    :goto_9
    add-int/lit8 v15, v13, 0x1

    .line 284
    .line 285
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    .line 286
    .line 287
    .line 288
    move-result v13

    .line 289
    if-lt v13, v5, :cond_13

    .line 290
    .line 291
    and-int/lit16 v13, v13, 0x1fff

    .line 292
    .line 293
    shl-int/2addr v13, v14

    .line 294
    or-int/2addr v12, v13

    .line 295
    add-int/lit8 v14, v14, 0xd

    .line 296
    .line 297
    move v13, v15

    .line 298
    goto :goto_9

    .line 299
    :cond_13
    shl-int/2addr v13, v14

    .line 300
    or-int/2addr v12, v13

    .line 301
    move v13, v15

    .line 302
    :cond_14
    add-int v14, v12, v10

    .line 303
    .line 304
    add-int/2addr v14, v11

    .line 305
    add-int v11, v4, v4

    .line 306
    .line 307
    add-int/2addr v11, v7

    .line 308
    new-array v7, v14, [I

    .line 309
    .line 310
    move-object v14, v7

    .line 311
    move v7, v4

    .line 312
    move v4, v13

    .line 313
    move-object v13, v14

    .line 314
    move v14, v12

    .line 315
    :goto_a
    sget-object v12, Lׅ/lw2;->x:Lsun/misc/Unsafe;

    .line 316
    .line 317
    iget-object v15, v0, Lׅ/qw2;->А:[Ljava/lang/Object;

    .line 318
    .line 319
    iget-object v3, v0, Lׅ/qw2;->В:Lׅ/kv2;

    .line 320
    .line 321
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    add-int/2addr v10, v14

    .line 326
    add-int v8, v9, v9

    .line 327
    .line 328
    mul-int/lit8 v9, v9, 0x3

    .line 329
    .line 330
    new-array v9, v9, [I

    .line 331
    .line 332
    new-array v8, v8, [Ljava/lang/Object;

    .line 333
    .line 334
    move/from16 v19, v14

    .line 335
    .line 336
    const/16 v17, 0x0

    .line 337
    .line 338
    const/16 v18, 0x0

    .line 339
    .line 340
    :goto_b
    if-ge v4, v2, :cond_36

    .line 341
    .line 342
    add-int/lit8 v20, v4, 0x1

    .line 343
    .line 344
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 345
    .line 346
    .line 347
    move-result v4

    .line 348
    if-lt v4, v5, :cond_16

    .line 349
    .line 350
    and-int/lit16 v4, v4, 0x1fff

    .line 351
    .line 352
    move/from16 v6, v20

    .line 353
    .line 354
    const/16 v20, 0xd

    .line 355
    .line 356
    :goto_c
    add-int/lit8 v22, v6, 0x1

    .line 357
    .line 358
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    .line 359
    .line 360
    .line 361
    move-result v6

    .line 362
    if-lt v6, v5, :cond_15

    .line 363
    .line 364
    and-int/lit16 v6, v6, 0x1fff

    .line 365
    .line 366
    shl-int v6, v6, v20

    .line 367
    .line 368
    or-int/2addr v4, v6

    .line 369
    add-int/lit8 v20, v20, 0xd

    .line 370
    .line 371
    move/from16 v6, v22

    .line 372
    .line 373
    goto :goto_c

    .line 374
    :cond_15
    shl-int v6, v6, v20

    .line 375
    .line 376
    or-int/2addr v4, v6

    .line 377
    move/from16 v6, v22

    .line 378
    .line 379
    goto :goto_d

    .line 380
    :cond_16
    move/from16 v6, v20

    .line 381
    .line 382
    :goto_d
    add-int/lit8 v20, v6, 0x1

    .line 383
    .line 384
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    .line 385
    .line 386
    .line 387
    move-result v6

    .line 388
    if-lt v6, v5, :cond_18

    .line 389
    .line 390
    and-int/lit16 v6, v6, 0x1fff

    .line 391
    .line 392
    move/from16 v5, v20

    .line 393
    .line 394
    const/16 v20, 0xd

    .line 395
    .line 396
    :goto_e
    add-int/lit8 v23, v5, 0x1

    .line 397
    .line 398
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    move/from16 v24, v2

    .line 403
    .line 404
    const v2, 0xd800

    .line 405
    .line 406
    .line 407
    if-lt v5, v2, :cond_17

    .line 408
    .line 409
    and-int/lit16 v2, v5, 0x1fff

    .line 410
    .line 411
    shl-int v2, v2, v20

    .line 412
    .line 413
    or-int/2addr v6, v2

    .line 414
    add-int/lit8 v20, v20, 0xd

    .line 415
    .line 416
    move/from16 v5, v23

    .line 417
    .line 418
    move/from16 v2, v24

    .line 419
    .line 420
    goto :goto_e

    .line 421
    :cond_17
    shl-int v2, v5, v20

    .line 422
    .line 423
    or-int/2addr v6, v2

    .line 424
    move/from16 v2, v23

    .line 425
    .line 426
    goto :goto_f

    .line 427
    :cond_18
    move/from16 v24, v2

    .line 428
    .line 429
    move/from16 v2, v20

    .line 430
    .line 431
    :goto_f
    and-int/lit16 v5, v6, 0x400

    .line 432
    .line 433
    if-eqz v5, :cond_19

    .line 434
    .line 435
    add-int/lit8 v5, v17, 0x1

    .line 436
    .line 437
    aput v18, v13, v17

    .line 438
    .line 439
    move/from16 v17, v5

    .line 440
    .line 441
    :cond_19
    and-int/lit16 v5, v6, 0xff

    .line 442
    .line 443
    move/from16 v20, v4

    .line 444
    .line 445
    and-int/lit16 v4, v6, 0x800

    .line 446
    .line 447
    move/from16 v23, v4

    .line 448
    .line 449
    const/16 v4, 0x33

    .line 450
    .line 451
    if-lt v5, v4, :cond_23

    .line 452
    .line 453
    add-int/lit8 v4, v2, 0x1

    .line 454
    .line 455
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 456
    .line 457
    .line 458
    move-result v2

    .line 459
    move/from16 v25, v4

    .line 460
    .line 461
    const v4, 0xd800

    .line 462
    .line 463
    .line 464
    if-lt v2, v4, :cond_1b

    .line 465
    .line 466
    and-int/lit16 v2, v2, 0x1fff

    .line 467
    .line 468
    move/from16 v4, v25

    .line 469
    .line 470
    const/16 v25, 0xd

    .line 471
    .line 472
    :goto_10
    add-int/lit8 v28, v4, 0x1

    .line 473
    .line 474
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 475
    .line 476
    .line 477
    move-result v4

    .line 478
    move/from16 v29, v2

    .line 479
    .line 480
    const v2, 0xd800

    .line 481
    .line 482
    .line 483
    if-lt v4, v2, :cond_1a

    .line 484
    .line 485
    and-int/lit16 v2, v4, 0x1fff

    .line 486
    .line 487
    shl-int v2, v2, v25

    .line 488
    .line 489
    or-int v2, v29, v2

    .line 490
    .line 491
    add-int/lit8 v25, v25, 0xd

    .line 492
    .line 493
    move/from16 v4, v28

    .line 494
    .line 495
    goto :goto_10

    .line 496
    :cond_1a
    shl-int v2, v4, v25

    .line 497
    .line 498
    or-int v2, v29, v2

    .line 499
    .line 500
    move/from16 v4, v28

    .line 501
    .line 502
    goto :goto_11

    .line 503
    :cond_1b
    move/from16 v4, v25

    .line 504
    .line 505
    :goto_11
    move/from16 v25, v2

    .line 506
    .line 507
    add-int/lit8 v2, v5, -0x33

    .line 508
    .line 509
    move/from16 v28, v4

    .line 510
    .line 511
    const/16 v4, 0x9

    .line 512
    .line 513
    if-eq v2, v4, :cond_1c

    .line 514
    .line 515
    const/16 v4, 0x11

    .line 516
    .line 517
    if-ne v2, v4, :cond_1d

    .line 518
    .line 519
    :cond_1c
    const/4 v4, 0x1

    .line 520
    goto :goto_14

    .line 521
    :cond_1d
    const/16 v4, 0xc

    .line 522
    .line 523
    if-ne v2, v4, :cond_20

    .line 524
    .line 525
    invoke-virtual {v0}, Lׅ/qw2;->В()I

    .line 526
    .line 527
    .line 528
    move-result v2

    .line 529
    const/4 v4, 0x1

    .line 530
    if-eq v2, v4, :cond_1f

    .line 531
    .line 532
    if-eqz v23, :cond_1e

    .line 533
    .line 534
    goto :goto_12

    .line 535
    :cond_1e
    const/4 v4, 0x0

    .line 536
    goto :goto_15

    .line 537
    :cond_1f
    :goto_12
    add-int/lit8 v2, v11, 0x1

    .line 538
    .line 539
    div-int/lit8 v21, v18, 0x3

    .line 540
    .line 541
    add-int v21, v21, v21

    .line 542
    .line 543
    add-int/lit8 v21, v21, 0x1

    .line 544
    .line 545
    aget-object v11, v15, v11

    .line 546
    .line 547
    aput-object v11, v8, v21

    .line 548
    .line 549
    :goto_13
    move v11, v2

    .line 550
    :cond_20
    move/from16 v4, v23

    .line 551
    .line 552
    goto :goto_15

    .line 553
    :goto_14
    add-int/lit8 v2, v11, 0x1

    .line 554
    .line 555
    div-int/lit8 v21, v18, 0x3

    .line 556
    .line 557
    add-int v21, v21, v21

    .line 558
    .line 559
    add-int/lit8 v26, v21, 0x1

    .line 560
    .line 561
    aget-object v4, v15, v11

    .line 562
    .line 563
    aput-object v4, v8, v26

    .line 564
    .line 565
    goto :goto_13

    .line 566
    :goto_15
    add-int v2, v25, v25

    .line 567
    .line 568
    move/from16 v23, v2

    .line 569
    .line 570
    aget-object v2, v15, v23

    .line 571
    .line 572
    move/from16 v25, v4

    .line 573
    .line 574
    instance-of v4, v2, Ljava/lang/reflect/Field;

    .line 575
    .line 576
    if-eqz v4, :cond_21

    .line 577
    .line 578
    check-cast v2, Ljava/lang/reflect/Field;

    .line 579
    .line 580
    :goto_16
    move v4, v7

    .line 581
    move-object/from16 v29, v8

    .line 582
    .line 583
    goto :goto_17

    .line 584
    :cond_21
    check-cast v2, Ljava/lang/String;

    .line 585
    .line 586
    invoke-static {v3, v2}, Lׅ/lw2;->р(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 587
    .line 588
    .line 589
    move-result-object v2

    .line 590
    aput-object v2, v15, v23

    .line 591
    .line 592
    goto :goto_16

    .line 593
    :goto_17
    invoke-virtual {v12, v2}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 594
    .line 595
    .line 596
    move-result-wide v7

    .line 597
    long-to-int v2, v7

    .line 598
    add-int/lit8 v7, v23, 0x1

    .line 599
    .line 600
    aget-object v8, v15, v7

    .line 601
    .line 602
    move/from16 v23, v2

    .line 603
    .line 604
    instance-of v2, v8, Ljava/lang/reflect/Field;

    .line 605
    .line 606
    if-eqz v2, :cond_22

    .line 607
    .line 608
    check-cast v8, Ljava/lang/reflect/Field;

    .line 609
    .line 610
    goto :goto_18

    .line 611
    :cond_22
    check-cast v8, Ljava/lang/String;

    .line 612
    .line 613
    invoke-static {v3, v8}, Lׅ/lw2;->р(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 614
    .line 615
    .line 616
    move-result-object v8

    .line 617
    aput-object v8, v15, v7

    .line 618
    .line 619
    :goto_18
    invoke-virtual {v12, v8}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 620
    .line 621
    .line 622
    move-result-wide v7

    .line 623
    long-to-int v2, v7

    .line 624
    move-object/from16 v27, v1

    .line 625
    .line 626
    move/from16 v7, v25

    .line 627
    .line 628
    const/4 v1, 0x0

    .line 629
    const v22, 0xd800

    .line 630
    .line 631
    .line 632
    move/from16 v25, v4

    .line 633
    .line 634
    move v4, v2

    .line 635
    move/from16 v2, v23

    .line 636
    .line 637
    goto/16 :goto_24

    .line 638
    .line 639
    :cond_23
    move v4, v7

    .line 640
    move-object/from16 v29, v8

    .line 641
    .line 642
    add-int/lit8 v7, v11, 0x1

    .line 643
    .line 644
    aget-object v8, v15, v11

    .line 645
    .line 646
    check-cast v8, Ljava/lang/String;

    .line 647
    .line 648
    invoke-static {v3, v8}, Lׅ/lw2;->р(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 649
    .line 650
    .line 651
    move-result-object v8

    .line 652
    move/from16 v25, v4

    .line 653
    .line 654
    const/16 v4, 0x9

    .line 655
    .line 656
    if-eq v5, v4, :cond_24

    .line 657
    .line 658
    const/16 v4, 0x11

    .line 659
    .line 660
    if-ne v5, v4, :cond_25

    .line 661
    .line 662
    :cond_24
    move/from16 v26, v7

    .line 663
    .line 664
    const/4 v7, 0x1

    .line 665
    goto/16 :goto_1d

    .line 666
    .line 667
    :cond_25
    const/16 v4, 0x1b

    .line 668
    .line 669
    if-eq v5, v4, :cond_2d

    .line 670
    .line 671
    const/16 v4, 0x31

    .line 672
    .line 673
    if-ne v5, v4, :cond_26

    .line 674
    .line 675
    add-int/lit8 v11, v11, 0x2

    .line 676
    .line 677
    move/from16 v26, v7

    .line 678
    .line 679
    const/4 v7, 0x1

    .line 680
    goto :goto_1c

    .line 681
    :cond_26
    const/16 v4, 0xc

    .line 682
    .line 683
    if-eq v5, v4, :cond_2b

    .line 684
    .line 685
    const/16 v4, 0x1e

    .line 686
    .line 687
    if-eq v5, v4, :cond_2b

    .line 688
    .line 689
    const/16 v4, 0x2c

    .line 690
    .line 691
    if-ne v5, v4, :cond_27

    .line 692
    .line 693
    goto :goto_19

    .line 694
    :cond_27
    const/16 v4, 0x32

    .line 695
    .line 696
    if-ne v5, v4, :cond_2a

    .line 697
    .line 698
    add-int/lit8 v4, v11, 0x2

    .line 699
    .line 700
    add-int/lit8 v26, v19, 0x1

    .line 701
    .line 702
    aput v18, v13, v19

    .line 703
    .line 704
    div-int/lit8 v19, v18, 0x3

    .line 705
    .line 706
    aget-object v7, v15, v7

    .line 707
    .line 708
    add-int v19, v19, v19

    .line 709
    .line 710
    aput-object v7, v29, v19

    .line 711
    .line 712
    if-eqz v23, :cond_28

    .line 713
    .line 714
    add-int/lit8 v19, v19, 0x1

    .line 715
    .line 716
    add-int/lit8 v7, v11, 0x3

    .line 717
    .line 718
    aget-object v4, v15, v4

    .line 719
    .line 720
    aput-object v4, v29, v19

    .line 721
    .line 722
    move/from16 v4, v23

    .line 723
    .line 724
    move/from16 v19, v26

    .line 725
    .line 726
    move/from16 v26, v7

    .line 727
    .line 728
    goto :goto_1e

    .line 729
    :cond_28
    move/from16 v19, v26

    .line 730
    .line 731
    move/from16 v26, v4

    .line 732
    .line 733
    :cond_29
    const/4 v4, 0x0

    .line 734
    goto :goto_1e

    .line 735
    :cond_2a
    move/from16 v26, v7

    .line 736
    .line 737
    const/4 v7, 0x1

    .line 738
    goto :goto_1b

    .line 739
    :cond_2b
    :goto_19
    invoke-virtual {v0}, Lׅ/qw2;->В()I

    .line 740
    .line 741
    .line 742
    move-result v4

    .line 743
    move/from16 v26, v7

    .line 744
    .line 745
    const/4 v7, 0x1

    .line 746
    if-eq v4, v7, :cond_2c

    .line 747
    .line 748
    if-eqz v23, :cond_29

    .line 749
    .line 750
    :cond_2c
    add-int/lit8 v11, v11, 0x2

    .line 751
    .line 752
    div-int/lit8 v4, v18, 0x3

    .line 753
    .line 754
    add-int/2addr v4, v4

    .line 755
    add-int/2addr v4, v7

    .line 756
    aget-object v21, v15, v26

    .line 757
    .line 758
    aput-object v21, v29, v4

    .line 759
    .line 760
    :goto_1a
    move/from16 v26, v11

    .line 761
    .line 762
    :goto_1b
    move/from16 v4, v23

    .line 763
    .line 764
    goto :goto_1e

    .line 765
    :cond_2d
    move/from16 v26, v7

    .line 766
    .line 767
    const/4 v7, 0x1

    .line 768
    add-int/lit8 v11, v11, 0x2

    .line 769
    .line 770
    :goto_1c
    div-int/lit8 v4, v18, 0x3

    .line 771
    .line 772
    add-int/2addr v4, v4

    .line 773
    add-int/2addr v4, v7

    .line 774
    aget-object v21, v15, v26

    .line 775
    .line 776
    aput-object v21, v29, v4

    .line 777
    .line 778
    goto :goto_1a

    .line 779
    :goto_1d
    div-int/lit8 v4, v18, 0x3

    .line 780
    .line 781
    add-int/2addr v4, v4

    .line 782
    add-int/2addr v4, v7

    .line 783
    invoke-virtual {v8}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 784
    .line 785
    .line 786
    move-result-object v11

    .line 787
    aput-object v11, v29, v4

    .line 788
    .line 789
    goto :goto_1b

    .line 790
    :goto_1e
    invoke-virtual {v12, v8}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 791
    .line 792
    .line 793
    move-result-wide v7

    .line 794
    long-to-int v8, v7

    .line 795
    and-int/lit16 v7, v6, 0x1000

    .line 796
    .line 797
    const v11, 0xfffff

    .line 798
    .line 799
    .line 800
    if-eqz v7, :cond_31

    .line 801
    .line 802
    const/16 v7, 0x11

    .line 803
    .line 804
    if-gt v5, v7, :cond_31

    .line 805
    .line 806
    add-int/lit8 v7, v2, 0x1

    .line 807
    .line 808
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 809
    .line 810
    .line 811
    move-result v2

    .line 812
    const v11, 0xd800

    .line 813
    .line 814
    .line 815
    if-lt v2, v11, :cond_2f

    .line 816
    .line 817
    and-int/lit16 v2, v2, 0x1fff

    .line 818
    .line 819
    const/16 v22, 0xd

    .line 820
    .line 821
    :goto_1f
    add-int/lit8 v23, v7, 0x1

    .line 822
    .line 823
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 824
    .line 825
    .line 826
    move-result v7

    .line 827
    if-lt v7, v11, :cond_2e

    .line 828
    .line 829
    and-int/lit16 v7, v7, 0x1fff

    .line 830
    .line 831
    shl-int v7, v7, v22

    .line 832
    .line 833
    or-int/2addr v2, v7

    .line 834
    add-int/lit8 v22, v22, 0xd

    .line 835
    .line 836
    move/from16 v7, v23

    .line 837
    .line 838
    goto :goto_1f

    .line 839
    :cond_2e
    shl-int v7, v7, v22

    .line 840
    .line 841
    or-int/2addr v2, v7

    .line 842
    move/from16 v7, v23

    .line 843
    .line 844
    :cond_2f
    add-int v22, v25, v25

    .line 845
    .line 846
    div-int/lit8 v23, v2, 0x20

    .line 847
    .line 848
    add-int v23, v23, v22

    .line 849
    .line 850
    aget-object v11, v15, v23

    .line 851
    .line 852
    move-object/from16 v27, v1

    .line 853
    .line 854
    instance-of v1, v11, Ljava/lang/reflect/Field;

    .line 855
    .line 856
    if-eqz v1, :cond_30

    .line 857
    .line 858
    check-cast v11, Ljava/lang/reflect/Field;

    .line 859
    .line 860
    :goto_20
    move/from16 v23, v2

    .line 861
    .line 862
    goto :goto_21

    .line 863
    :cond_30
    check-cast v11, Ljava/lang/String;

    .line 864
    .line 865
    invoke-static {v3, v11}, Lׅ/lw2;->р(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 866
    .line 867
    .line 868
    move-result-object v11

    .line 869
    aput-object v11, v15, v23

    .line 870
    .line 871
    goto :goto_20

    .line 872
    :goto_21
    invoke-virtual {v12, v11}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 873
    .line 874
    .line 875
    move-result-wide v1

    .line 876
    long-to-int v2, v1

    .line 877
    rem-int/lit8 v1, v23, 0x20

    .line 878
    .line 879
    const v22, 0xd800

    .line 880
    .line 881
    .line 882
    goto :goto_22

    .line 883
    :cond_31
    move-object/from16 v27, v1

    .line 884
    .line 885
    const v22, 0xd800

    .line 886
    .line 887
    .line 888
    move v7, v2

    .line 889
    const/4 v1, 0x0

    .line 890
    const v2, 0xfffff

    .line 891
    .line 892
    .line 893
    :goto_22
    const/16 v11, 0x12

    .line 894
    .line 895
    if-lt v5, v11, :cond_32

    .line 896
    .line 897
    const/16 v11, 0x31

    .line 898
    .line 899
    if-gt v5, v11, :cond_32

    .line 900
    .line 901
    add-int/lit8 v11, v10, 0x1

    .line 902
    .line 903
    aput v8, v13, v10

    .line 904
    .line 905
    move/from16 v28, v7

    .line 906
    .line 907
    move v10, v11

    .line 908
    :goto_23
    move/from16 v11, v26

    .line 909
    .line 910
    move v7, v4

    .line 911
    move v4, v2

    .line 912
    move v2, v8

    .line 913
    goto :goto_24

    .line 914
    :cond_32
    move/from16 v28, v7

    .line 915
    .line 916
    goto :goto_23

    .line 917
    :goto_24
    add-int/lit8 v8, v18, 0x1

    .line 918
    .line 919
    aput v20, v9, v18

    .line 920
    .line 921
    add-int/lit8 v20, v18, 0x2

    .line 922
    .line 923
    move/from16 v23, v1

    .line 924
    .line 925
    and-int/lit16 v1, v6, 0x200

    .line 926
    .line 927
    if-eqz v1, :cond_33

    .line 928
    .line 929
    const/high16 v1, 0x20000000

    .line 930
    .line 931
    goto :goto_25

    .line 932
    :cond_33
    const/4 v1, 0x0

    .line 933
    :goto_25
    and-int/lit16 v6, v6, 0x100

    .line 934
    .line 935
    if-eqz v6, :cond_34

    .line 936
    .line 937
    const/high16 v6, 0x10000000

    .line 938
    .line 939
    goto :goto_26

    .line 940
    :cond_34
    const/4 v6, 0x0

    .line 941
    :goto_26
    if-eqz v7, :cond_35

    .line 942
    .line 943
    const/high16 v7, -0x80000000

    .line 944
    .line 945
    goto :goto_27

    .line 946
    :cond_35
    const/4 v7, 0x0

    .line 947
    :goto_27
    shl-int/lit8 v5, v5, 0x14

    .line 948
    .line 949
    or-int/2addr v1, v6

    .line 950
    or-int/2addr v1, v7

    .line 951
    or-int/2addr v1, v5

    .line 952
    or-int/2addr v1, v2

    .line 953
    aput v1, v9, v8

    .line 954
    .line 955
    add-int/lit8 v18, v18, 0x3

    .line 956
    .line 957
    shl-int/lit8 v1, v23, 0x14

    .line 958
    .line 959
    or-int/2addr v1, v4

    .line 960
    aput v1, v9, v20

    .line 961
    .line 962
    move/from16 v2, v24

    .line 963
    .line 964
    move/from16 v7, v25

    .line 965
    .line 966
    move-object/from16 v1, v27

    .line 967
    .line 968
    move/from16 v4, v28

    .line 969
    .line 970
    move-object/from16 v8, v29

    .line 971
    .line 972
    const v5, 0xd800

    .line 973
    .line 974
    .line 975
    goto/16 :goto_b

    .line 976
    .line 977
    :cond_36
    move-object/from16 v29, v8

    .line 978
    .line 979
    new-instance v1, Lׅ/lw2;

    .line 980
    .line 981
    iget-object v12, v0, Lׅ/qw2;->В:Lׅ/kv2;

    .line 982
    .line 983
    move-object/from16 v15, p1

    .line 984
    .line 985
    move-object/from16 v16, p2

    .line 986
    .line 987
    move-object v10, v9

    .line 988
    move-object/from16 v11, v29

    .line 989
    .line 990
    move-object v9, v1

    .line 991
    invoke-direct/range {v9 .. v16}, Lׅ/lw2;-><init>([I[Ljava/lang/Object;Lׅ/kv2;[IILׅ/cc0;Lׅ/oc0;)V

    .line 992
    .line 993
    .line 994
    return-object v9

    .line 995
    :cond_37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 996
    .line 997
    .line 998
    new-instance v0, Ljava/lang/ClassCastException;

    .line 999
    .line 1000
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1001
    .line 1002
    .line 1003
    throw v0
.end method

.method public static Н(I)I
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

.method public static Р(JLjava/lang/Object;)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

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

.method public static р(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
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
    const-string v3, " for "

    .line 42
    .line 43
    const-string v4, " not found. Known fields are "

    .line 44
    .line 45
    const-string v5, "Field "

    .line 46
    .line 47
    invoke-static {v5, p1, v3, p0, v4}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v2, p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    throw v2
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)V
    .locals 7

    .line 1
    invoke-static {p1}, Lׅ/lw2;->y(Ljava/lang/Object;)Z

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
    instance-of v0, p1, Lׅ/wv2;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lׅ/wv2;

    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/wv2;->Х()V

    .line 18
    .line 19
    .line 20
    iput v1, v0, Lׅ/kv2;->zza:I

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/wv2;->A()V

    .line 23
    .line 24
    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_0
    iget-object v2, p0, Lׅ/lw2;->В:[I

    .line 27
    .line 28
    array-length v3, v2

    .line 29
    if-ge v0, v3, :cond_6

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lׅ/lw2;->H(I)I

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
    invoke-static {v3}, Lׅ/lw2;->Н(I)I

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
    if-eq v3, v6, :cond_4

    .line 47
    .line 48
    const/16 v6, 0x3c

    .line 49
    .line 50
    if-eq v3, v6, :cond_3

    .line 51
    .line 52
    const/16 v6, 0x44

    .line 53
    .line 54
    if-eq v3, v6, :cond_3

    .line 55
    .line 56
    packed-switch v3, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :pswitch_0
    sget-object v2, Lׅ/lw2;->x:Lsun/misc/Unsafe;

    .line 61
    .line 62
    invoke-virtual {v2, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-nez v2, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    .line 70
    .line 71
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 72
    .line 73
    .line 74
    throw p1

    .line 75
    :pswitch_1
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Lׅ/aw2;

    .line 80
    .line 81
    check-cast v2, Lׅ/lv2;

    .line 82
    .line 83
    iget-boolean v3, v2, Lׅ/lv2;->B:Z

    .line 84
    .line 85
    if-eqz v3, :cond_5

    .line 86
    .line 87
    iput-boolean v1, v2, Lׅ/lv2;->B:Z

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    aget v2, v2, v0

    .line 91
    .line 92
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_5

    .line 97
    .line 98
    invoke-virtual {p0, v0}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    sget-object v3, Lׅ/lw2;->x:Lsun/misc/Unsafe;

    .line 103
    .line 104
    invoke-virtual {v3, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-interface {v2, v3}, Lׅ/rw2;->A(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_4
    :pswitch_2
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_5

    .line 117
    .line 118
    invoke-virtual {p0, v0}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    sget-object v3, Lׅ/lw2;->x:Lsun/misc/Unsafe;

    .line 123
    .line 124
    invoke-virtual {v3, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-interface {v2, v3}, Lׅ/rw2;->A(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    :cond_5
    :goto_1
    add-int/lit8 v0, v0, 0x3

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_6
    iget-object v0, p0, Lׅ/lw2;->Х:Lׅ/cc0;

    .line 135
    .line 136
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    check-cast p1, Lׅ/wv2;

    .line 140
    .line 141
    iget-object p1, p1, Lׅ/wv2;->zzc:Lׅ/ww2;

    .line 142
    .line 143
    iget-boolean v0, p1, Lׅ/ww2;->A:Z

    .line 144
    .line 145
    if-eqz v0, :cond_7

    .line 146
    .line 147
    iput-boolean v1, p1, Lׅ/ww2;->A:Z

    .line 148
    .line 149
    :cond_7
    :goto_2
    return-void

    .line 150
    nop

    .line 151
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

.method public final B(Ljava/lang/Object;Lׅ/ip1;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    sget-object v7, Lׅ/lw2;->x:Lsun/misc/Unsafe;

    .line 8
    .line 9
    const/4 v8, 0x0

    .line 10
    const v9, 0xfffff

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const v3, 0xfffff

    .line 15
    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    iget-object v5, v1, Lׅ/lw2;->В:[I

    .line 19
    .line 20
    array-length v10, v5

    .line 21
    if-ge v2, v10, :cond_7

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lׅ/lw2;->H(I)I

    .line 24
    .line 25
    .line 26
    move-result v10

    .line 27
    invoke-static {v10}, Lׅ/lw2;->Н(I)I

    .line 28
    .line 29
    .line 30
    move-result v11

    .line 31
    aget v12, v5, v2

    .line 32
    .line 33
    const/16 v13, 0x11

    .line 34
    .line 35
    const/4 v14, 0x1

    .line 36
    if-gt v11, v13, :cond_2

    .line 37
    .line 38
    add-int/lit8 v13, v2, 0x2

    .line 39
    .line 40
    aget v13, v5, v13

    .line 41
    .line 42
    and-int v15, v13, v9

    .line 43
    .line 44
    if-eq v15, v3, :cond_1

    .line 45
    .line 46
    if-ne v15, v9, :cond_0

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    int-to-long v3, v15

    .line 51
    invoke-virtual {v7, v6, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    move v4, v3

    .line 56
    :goto_1
    move v3, v15

    .line 57
    :cond_1
    ushr-int/lit8 v13, v13, 0x14

    .line 58
    .line 59
    shl-int v13, v14, v13

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const/4 v13, 0x0

    .line 63
    :goto_2
    and-int/2addr v10, v9

    .line 64
    int-to-long v9, v10

    .line 65
    const/16 v16, 0x3f

    .line 66
    .line 67
    packed-switch v11, :pswitch_data_0

    .line 68
    .line 69
    .line 70
    goto/16 :goto_b

    .line 71
    .line 72
    :pswitch_0
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_6

    .line 77
    .line 78
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v1, v2}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    invoke-virtual {v0, v12, v5, v9}, Lׅ/ip1;->l(ILjava/lang/Object;Lׅ/rw2;)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_b

    .line 90
    .line 91
    :pswitch_1
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-eqz v5, :cond_6

    .line 96
    .line 97
    invoke-static {v9, v10, v6}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 98
    .line 99
    .line 100
    move-result-wide v9

    .line 101
    add-long v13, v9, v9

    .line 102
    .line 103
    shr-long v9, v9, v16

    .line 104
    .line 105
    xor-long/2addr v9, v13

    .line 106
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v5, Lׅ/pv2;

    .line 109
    .line 110
    invoke-virtual {v5, v12, v9, v10}, Lׅ/pv2;->b(IJ)V

    .line 111
    .line 112
    .line 113
    goto/16 :goto_b

    .line 114
    .line 115
    :pswitch_2
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-eqz v5, :cond_6

    .line 120
    .line 121
    invoke-static {v9, v10, v6}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    add-int v9, v5, v5

    .line 126
    .line 127
    shr-int/lit8 v5, v5, 0x1f

    .line 128
    .line 129
    xor-int/2addr v5, v9

    .line 130
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v9, Lׅ/pv2;

    .line 133
    .line 134
    invoke-virtual {v9, v12, v5}, Lׅ/pv2;->с(II)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_b

    .line 138
    .line 139
    :pswitch_3
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    if-eqz v5, :cond_6

    .line 144
    .line 145
    invoke-static {v9, v10, v6}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 146
    .line 147
    .line 148
    move-result-wide v9

    .line 149
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v5, Lׅ/pv2;

    .line 152
    .line 153
    invoke-virtual {v5, v12, v9, v10}, Lׅ/pv2;->O(IJ)V

    .line 154
    .line 155
    .line 156
    goto/16 :goto_b

    .line 157
    .line 158
    :pswitch_4
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-eqz v5, :cond_6

    .line 163
    .line 164
    invoke-static {v9, v10, v6}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v9, Lׅ/pv2;

    .line 171
    .line 172
    invoke-virtual {v9, v12, v5}, Lׅ/pv2;->p(II)V

    .line 173
    .line 174
    .line 175
    goto/16 :goto_b

    .line 176
    .line 177
    :pswitch_5
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    if-eqz v5, :cond_6

    .line 182
    .line 183
    invoke-static {v9, v10, v6}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v9, Lׅ/pv2;

    .line 190
    .line 191
    invoke-virtual {v9, v12, v5}, Lׅ/pv2;->o(II)V

    .line 192
    .line 193
    .line 194
    goto/16 :goto_b

    .line 195
    .line 196
    :pswitch_6
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    if-eqz v5, :cond_6

    .line 201
    .line 202
    invoke-static {v9, v10, v6}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 207
    .line 208
    check-cast v9, Lׅ/pv2;

    .line 209
    .line 210
    invoke-virtual {v9, v12, v5}, Lׅ/pv2;->с(II)V

    .line 211
    .line 212
    .line 213
    goto/16 :goto_b

    .line 214
    .line 215
    :pswitch_7
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    if-eqz v5, :cond_6

    .line 220
    .line 221
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    check-cast v5, Lׅ/ov2;

    .line 226
    .line 227
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 228
    .line 229
    check-cast v9, Lׅ/pv2;

    .line 230
    .line 231
    invoke-virtual {v9, v12, v5}, Lׅ/pv2;->р(ILׅ/ov2;)V

    .line 232
    .line 233
    .line 234
    goto/16 :goto_b

    .line 235
    .line 236
    :pswitch_8
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    if-eqz v5, :cond_6

    .line 241
    .line 242
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    invoke-virtual {v1, v2}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    invoke-virtual {v0, v12, v5, v9}, Lׅ/ip1;->n(ILjava/lang/Object;Lׅ/rw2;)V

    .line 251
    .line 252
    .line 253
    goto/16 :goto_b

    .line 254
    .line 255
    :pswitch_9
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v5

    .line 259
    if-eqz v5, :cond_6

    .line 260
    .line 261
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    instance-of v9, v5, Ljava/lang/String;

    .line 266
    .line 267
    if-eqz v9, :cond_3

    .line 268
    .line 269
    check-cast v5, Ljava/lang/String;

    .line 270
    .line 271
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 272
    .line 273
    check-cast v9, Lׅ/pv2;

    .line 274
    .line 275
    invoke-virtual {v9, v12, v5}, Lׅ/pv2;->С(ILjava/lang/String;)V

    .line 276
    .line 277
    .line 278
    goto/16 :goto_b

    .line 279
    .line 280
    :cond_3
    check-cast v5, Lׅ/ov2;

    .line 281
    .line 282
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 283
    .line 284
    check-cast v9, Lׅ/pv2;

    .line 285
    .line 286
    invoke-virtual {v9, v12, v5}, Lׅ/pv2;->р(ILׅ/ov2;)V

    .line 287
    .line 288
    .line 289
    goto/16 :goto_b

    .line 290
    .line 291
    :pswitch_a
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    if-eqz v5, :cond_6

    .line 296
    .line 297
    invoke-static {v9, v10, v6}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    check-cast v5, Ljava/lang/Boolean;

    .line 302
    .line 303
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 304
    .line 305
    .line 306
    move-result v5

    .line 307
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v9, Lׅ/pv2;

    .line 310
    .line 311
    shl-int/lit8 v10, v12, 0x3

    .line 312
    .line 313
    invoke-virtual {v9, v10}, Lׅ/pv2;->a(I)V

    .line 314
    .line 315
    .line 316
    iget v10, v9, Lׅ/pv2;->х:I

    .line 317
    .line 318
    :try_start_0
    iget-object v11, v9, Lׅ/pv2;->А:[B
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_1

    .line 319
    .line 320
    add-int/lit8 v12, v10, 0x1

    .line 321
    .line 322
    :try_start_1
    aput-byte v5, v11, v10
    :try_end_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_0

    .line 323
    .line 324
    iput v12, v9, Lׅ/pv2;->х:I

    .line 325
    .line 326
    goto/16 :goto_b

    .line 327
    .line 328
    :catch_0
    move-exception v0

    .line 329
    move v10, v12

    .line 330
    :goto_3
    move-object/from16 v17, v0

    .line 331
    .line 332
    goto :goto_4

    .line 333
    :catch_1
    move-exception v0

    .line 334
    goto :goto_3

    .line 335
    :goto_4
    iget v0, v9, Lׅ/pv2;->A:I

    .line 336
    .line 337
    new-instance v11, Lׅ/tl2;

    .line 338
    .line 339
    int-to-long v12, v10

    .line 340
    int-to-long v14, v0

    .line 341
    const/16 v16, 0x1

    .line 342
    .line 343
    const/16 v18, 0x1

    .line 344
    .line 345
    invoke-direct/range {v11 .. v18}, Lׅ/tl2;-><init>(JJILjava/lang/IndexOutOfBoundsException;I)V

    .line 346
    .line 347
    .line 348
    throw v11

    .line 349
    :pswitch_b
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v5

    .line 353
    if-eqz v5, :cond_6

    .line 354
    .line 355
    invoke-static {v9, v10, v6}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 356
    .line 357
    .line 358
    move-result v5

    .line 359
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 360
    .line 361
    check-cast v9, Lׅ/pv2;

    .line 362
    .line 363
    invoke-virtual {v9, v12, v5}, Lׅ/pv2;->p(II)V

    .line 364
    .line 365
    .line 366
    goto/16 :goto_b

    .line 367
    .line 368
    :pswitch_c
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v5

    .line 372
    if-eqz v5, :cond_6

    .line 373
    .line 374
    invoke-static {v9, v10, v6}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 375
    .line 376
    .line 377
    move-result-wide v9

    .line 378
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 379
    .line 380
    check-cast v5, Lׅ/pv2;

    .line 381
    .line 382
    invoke-virtual {v5, v12, v9, v10}, Lׅ/pv2;->O(IJ)V

    .line 383
    .line 384
    .line 385
    goto/16 :goto_b

    .line 386
    .line 387
    :pswitch_d
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    move-result v5

    .line 391
    if-eqz v5, :cond_6

    .line 392
    .line 393
    invoke-static {v9, v10, v6}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 394
    .line 395
    .line 396
    move-result v5

    .line 397
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 398
    .line 399
    check-cast v9, Lׅ/pv2;

    .line 400
    .line 401
    invoke-virtual {v9, v12, v5}, Lׅ/pv2;->o(II)V

    .line 402
    .line 403
    .line 404
    goto/16 :goto_b

    .line 405
    .line 406
    :pswitch_e
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v5

    .line 410
    if-eqz v5, :cond_6

    .line 411
    .line 412
    invoke-static {v9, v10, v6}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 413
    .line 414
    .line 415
    move-result-wide v9

    .line 416
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 417
    .line 418
    check-cast v5, Lׅ/pv2;

    .line 419
    .line 420
    invoke-virtual {v5, v12, v9, v10}, Lׅ/pv2;->b(IJ)V

    .line 421
    .line 422
    .line 423
    goto/16 :goto_b

    .line 424
    .line 425
    :pswitch_f
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result v5

    .line 429
    if-eqz v5, :cond_6

    .line 430
    .line 431
    invoke-static {v9, v10, v6}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 432
    .line 433
    .line 434
    move-result-wide v9

    .line 435
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 436
    .line 437
    check-cast v5, Lׅ/pv2;

    .line 438
    .line 439
    invoke-virtual {v5, v12, v9, v10}, Lׅ/pv2;->b(IJ)V

    .line 440
    .line 441
    .line 442
    goto/16 :goto_b

    .line 443
    .line 444
    :pswitch_10
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    move-result v5

    .line 448
    if-eqz v5, :cond_6

    .line 449
    .line 450
    invoke-static {v9, v10, v6}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v5

    .line 454
    check-cast v5, Ljava/lang/Float;

    .line 455
    .line 456
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 457
    .line 458
    .line 459
    move-result v5

    .line 460
    iget-object v9, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 461
    .line 462
    check-cast v9, Lׅ/pv2;

    .line 463
    .line 464
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 465
    .line 466
    .line 467
    move-result v5

    .line 468
    invoke-virtual {v9, v12, v5}, Lׅ/pv2;->p(II)V

    .line 469
    .line 470
    .line 471
    goto/16 :goto_b

    .line 472
    .line 473
    :pswitch_11
    invoke-virtual {v1, v12, v2, v6}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    move-result v5

    .line 477
    if-eqz v5, :cond_6

    .line 478
    .line 479
    invoke-static {v9, v10, v6}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v5

    .line 483
    check-cast v5, Ljava/lang/Double;

    .line 484
    .line 485
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 486
    .line 487
    .line 488
    move-result-wide v9

    .line 489
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 490
    .line 491
    check-cast v5, Lׅ/pv2;

    .line 492
    .line 493
    invoke-static {v9, v10}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 494
    .line 495
    .line 496
    move-result-wide v9

    .line 497
    invoke-virtual {v5, v12, v9, v10}, Lׅ/pv2;->O(IJ)V

    .line 498
    .line 499
    .line 500
    goto/16 :goto_b

    .line 501
    .line 502
    :pswitch_12
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v5

    .line 506
    if-nez v5, :cond_4

    .line 507
    .line 508
    goto/16 :goto_b

    .line 509
    .line 510
    :cond_4
    div-int/lit8 v2, v2, 0x3

    .line 511
    .line 512
    iget-object v0, v1, Lׅ/lw2;->B:[Ljava/lang/Object;

    .line 513
    .line 514
    add-int/2addr v2, v2

    .line 515
    aget-object v0, v0, v2

    .line 516
    .line 517
    invoke-static {v0}, Lׅ/fw1;->A(Ljava/lang/Object;)Ljava/lang/ClassCastException;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    throw v0

    .line 522
    :pswitch_13
    aget v5, v5, v2

    .line 523
    .line 524
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v9

    .line 528
    check-cast v9, Ljava/util/List;

    .line 529
    .line 530
    invoke-virtual {v1, v2}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 531
    .line 532
    .line 533
    move-result-object v10

    .line 534
    sget-object v11, Lׅ/sw2;->В:Lׅ/cc0;

    .line 535
    .line 536
    if-eqz v9, :cond_6

    .line 537
    .line 538
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 539
    .line 540
    .line 541
    move-result v11

    .line 542
    if-nez v11, :cond_6

    .line 543
    .line 544
    const/4 v11, 0x0

    .line 545
    :goto_5
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 546
    .line 547
    .line 548
    move-result v12

    .line 549
    if-ge v11, v12, :cond_6

    .line 550
    .line 551
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v12

    .line 555
    invoke-virtual {v0, v5, v12, v10}, Lׅ/ip1;->l(ILjava/lang/Object;Lׅ/rw2;)V

    .line 556
    .line 557
    .line 558
    add-int/lit8 v11, v11, 0x1

    .line 559
    .line 560
    goto :goto_5

    .line 561
    :pswitch_14
    aget v5, v5, v2

    .line 562
    .line 563
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v9

    .line 567
    check-cast v9, Ljava/util/List;

    .line 568
    .line 569
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->В(ILjava/util/List;Lׅ/ip1;Z)V

    .line 570
    .line 571
    .line 572
    goto/16 :goto_b

    .line 573
    .line 574
    :pswitch_15
    aget v5, v5, v2

    .line 575
    .line 576
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    move-result-object v9

    .line 580
    check-cast v9, Ljava/util/List;

    .line 581
    .line 582
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->c(ILjava/util/List;Lׅ/ip1;Z)V

    .line 583
    .line 584
    .line 585
    goto/16 :goto_b

    .line 586
    .line 587
    :pswitch_16
    aget v5, v5, v2

    .line 588
    .line 589
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v9

    .line 593
    check-cast v9, Ljava/util/List;

    .line 594
    .line 595
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->С(ILjava/util/List;Lׅ/ip1;Z)V

    .line 596
    .line 597
    .line 598
    goto/16 :goto_b

    .line 599
    .line 600
    :pswitch_17
    aget v5, v5, v2

    .line 601
    .line 602
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 603
    .line 604
    .line 605
    move-result-object v9

    .line 606
    check-cast v9, Ljava/util/List;

    .line 607
    .line 608
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->C(ILjava/util/List;Lׅ/ip1;Z)V

    .line 609
    .line 610
    .line 611
    goto/16 :goto_b

    .line 612
    .line 613
    :pswitch_18
    aget v5, v5, v2

    .line 614
    .line 615
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 616
    .line 617
    .line 618
    move-result-object v9

    .line 619
    check-cast v9, Ljava/util/List;

    .line 620
    .line 621
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->р(ILjava/util/List;Lׅ/ip1;Z)V

    .line 622
    .line 623
    .line 624
    goto/16 :goto_b

    .line 625
    .line 626
    :pswitch_19
    aget v5, v5, v2

    .line 627
    .line 628
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 629
    .line 630
    .line 631
    move-result-object v9

    .line 632
    check-cast v9, Ljava/util/List;

    .line 633
    .line 634
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->B(ILjava/util/List;Lׅ/ip1;Z)V

    .line 635
    .line 636
    .line 637
    goto/16 :goto_b

    .line 638
    .line 639
    :pswitch_1a
    aget v5, v5, v2

    .line 640
    .line 641
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 642
    .line 643
    .line 644
    move-result-object v9

    .line 645
    check-cast v9, Ljava/util/List;

    .line 646
    .line 647
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->Р(ILjava/util/List;Lׅ/ip1;Z)V

    .line 648
    .line 649
    .line 650
    goto/16 :goto_b

    .line 651
    .line 652
    :pswitch_1b
    aget v5, v5, v2

    .line 653
    .line 654
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object v9

    .line 658
    check-cast v9, Ljava/util/List;

    .line 659
    .line 660
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->p(ILjava/util/List;Lׅ/ip1;Z)V

    .line 661
    .line 662
    .line 663
    goto/16 :goto_b

    .line 664
    .line 665
    :pswitch_1c
    aget v5, v5, v2

    .line 666
    .line 667
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 668
    .line 669
    .line 670
    move-result-object v9

    .line 671
    check-cast v9, Ljava/util/List;

    .line 672
    .line 673
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->О(ILjava/util/List;Lׅ/ip1;Z)V

    .line 674
    .line 675
    .line 676
    goto/16 :goto_b

    .line 677
    .line 678
    :pswitch_1d
    aget v5, v5, v2

    .line 679
    .line 680
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 681
    .line 682
    .line 683
    move-result-object v9

    .line 684
    check-cast v9, Ljava/util/List;

    .line 685
    .line 686
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->о(ILjava/util/List;Lׅ/ip1;Z)V

    .line 687
    .line 688
    .line 689
    goto/16 :goto_b

    .line 690
    .line 691
    :pswitch_1e
    aget v5, v5, v2

    .line 692
    .line 693
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v9

    .line 697
    check-cast v9, Ljava/util/List;

    .line 698
    .line 699
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->А(ILjava/util/List;Lׅ/ip1;Z)V

    .line 700
    .line 701
    .line 702
    goto/16 :goto_b

    .line 703
    .line 704
    :pswitch_1f
    aget v5, v5, v2

    .line 705
    .line 706
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 707
    .line 708
    .line 709
    move-result-object v9

    .line 710
    check-cast v9, Ljava/util/List;

    .line 711
    .line 712
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->o(ILjava/util/List;Lׅ/ip1;Z)V

    .line 713
    .line 714
    .line 715
    goto/16 :goto_b

    .line 716
    .line 717
    :pswitch_20
    aget v5, v5, v2

    .line 718
    .line 719
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 720
    .line 721
    .line 722
    move-result-object v9

    .line 723
    check-cast v9, Ljava/util/List;

    .line 724
    .line 725
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->O(ILjava/util/List;Lׅ/ip1;Z)V

    .line 726
    .line 727
    .line 728
    goto/16 :goto_b

    .line 729
    .line 730
    :pswitch_21
    aget v5, v5, v2

    .line 731
    .line 732
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v9

    .line 736
    check-cast v9, Ljava/util/List;

    .line 737
    .line 738
    invoke-static {v5, v9, v0, v14}, Lׅ/sw2;->P(ILjava/util/List;Lׅ/ip1;Z)V

    .line 739
    .line 740
    .line 741
    goto/16 :goto_b

    .line 742
    .line 743
    :pswitch_22
    aget v5, v5, v2

    .line 744
    .line 745
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object v9

    .line 749
    check-cast v9, Ljava/util/List;

    .line 750
    .line 751
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->В(ILjava/util/List;Lׅ/ip1;Z)V

    .line 752
    .line 753
    .line 754
    goto/16 :goto_b

    .line 755
    .line 756
    :pswitch_23
    aget v5, v5, v2

    .line 757
    .line 758
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 759
    .line 760
    .line 761
    move-result-object v9

    .line 762
    check-cast v9, Ljava/util/List;

    .line 763
    .line 764
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->c(ILjava/util/List;Lׅ/ip1;Z)V

    .line 765
    .line 766
    .line 767
    goto/16 :goto_b

    .line 768
    .line 769
    :pswitch_24
    aget v5, v5, v2

    .line 770
    .line 771
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 772
    .line 773
    .line 774
    move-result-object v9

    .line 775
    check-cast v9, Ljava/util/List;

    .line 776
    .line 777
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->С(ILjava/util/List;Lׅ/ip1;Z)V

    .line 778
    .line 779
    .line 780
    goto/16 :goto_b

    .line 781
    .line 782
    :pswitch_25
    aget v5, v5, v2

    .line 783
    .line 784
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v9

    .line 788
    check-cast v9, Ljava/util/List;

    .line 789
    .line 790
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->C(ILjava/util/List;Lׅ/ip1;Z)V

    .line 791
    .line 792
    .line 793
    goto/16 :goto_b

    .line 794
    .line 795
    :pswitch_26
    aget v5, v5, v2

    .line 796
    .line 797
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 798
    .line 799
    .line 800
    move-result-object v9

    .line 801
    check-cast v9, Ljava/util/List;

    .line 802
    .line 803
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->р(ILjava/util/List;Lׅ/ip1;Z)V

    .line 804
    .line 805
    .line 806
    goto/16 :goto_b

    .line 807
    .line 808
    :pswitch_27
    aget v5, v5, v2

    .line 809
    .line 810
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 811
    .line 812
    .line 813
    move-result-object v9

    .line 814
    check-cast v9, Ljava/util/List;

    .line 815
    .line 816
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->B(ILjava/util/List;Lׅ/ip1;Z)V

    .line 817
    .line 818
    .line 819
    goto/16 :goto_b

    .line 820
    .line 821
    :pswitch_28
    aget v5, v5, v2

    .line 822
    .line 823
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 824
    .line 825
    .line 826
    move-result-object v9

    .line 827
    check-cast v9, Ljava/util/List;

    .line 828
    .line 829
    sget-object v10, Lׅ/sw2;->В:Lׅ/cc0;

    .line 830
    .line 831
    if-eqz v9, :cond_6

    .line 832
    .line 833
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 834
    .line 835
    .line 836
    move-result v10

    .line 837
    if-nez v10, :cond_6

    .line 838
    .line 839
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 840
    .line 841
    .line 842
    const/4 v10, 0x0

    .line 843
    :goto_6
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 844
    .line 845
    .line 846
    move-result v11

    .line 847
    if-ge v10, v11, :cond_6

    .line 848
    .line 849
    iget-object v11, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 850
    .line 851
    check-cast v11, Lׅ/pv2;

    .line 852
    .line 853
    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 854
    .line 855
    .line 856
    move-result-object v12

    .line 857
    check-cast v12, Lׅ/ov2;

    .line 858
    .line 859
    invoke-virtual {v11, v5, v12}, Lׅ/pv2;->р(ILׅ/ov2;)V

    .line 860
    .line 861
    .line 862
    add-int/lit8 v10, v10, 0x1

    .line 863
    .line 864
    goto :goto_6

    .line 865
    :pswitch_29
    aget v5, v5, v2

    .line 866
    .line 867
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 868
    .line 869
    .line 870
    move-result-object v9

    .line 871
    check-cast v9, Ljava/util/List;

    .line 872
    .line 873
    invoke-virtual {v1, v2}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 874
    .line 875
    .line 876
    move-result-object v10

    .line 877
    sget-object v11, Lׅ/sw2;->В:Lׅ/cc0;

    .line 878
    .line 879
    if-eqz v9, :cond_6

    .line 880
    .line 881
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 882
    .line 883
    .line 884
    move-result v11

    .line 885
    if-nez v11, :cond_6

    .line 886
    .line 887
    const/4 v11, 0x0

    .line 888
    :goto_7
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 889
    .line 890
    .line 891
    move-result v12

    .line 892
    if-ge v11, v12, :cond_6

    .line 893
    .line 894
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 895
    .line 896
    .line 897
    move-result-object v12

    .line 898
    invoke-virtual {v0, v5, v12, v10}, Lׅ/ip1;->n(ILjava/lang/Object;Lׅ/rw2;)V

    .line 899
    .line 900
    .line 901
    add-int/lit8 v11, v11, 0x1

    .line 902
    .line 903
    goto :goto_7

    .line 904
    :pswitch_2a
    aget v5, v5, v2

    .line 905
    .line 906
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 907
    .line 908
    .line 909
    move-result-object v9

    .line 910
    check-cast v9, Ljava/util/List;

    .line 911
    .line 912
    sget-object v10, Lׅ/sw2;->В:Lׅ/cc0;

    .line 913
    .line 914
    if-eqz v9, :cond_6

    .line 915
    .line 916
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 917
    .line 918
    .line 919
    move-result v10

    .line 920
    if-nez v10, :cond_6

    .line 921
    .line 922
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 923
    .line 924
    .line 925
    const/4 v10, 0x0

    .line 926
    :goto_8
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 927
    .line 928
    .line 929
    move-result v11

    .line 930
    if-ge v10, v11, :cond_6

    .line 931
    .line 932
    iget-object v11, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 933
    .line 934
    check-cast v11, Lׅ/pv2;

    .line 935
    .line 936
    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    move-result-object v12

    .line 940
    check-cast v12, Ljava/lang/String;

    .line 941
    .line 942
    invoke-virtual {v11, v5, v12}, Lׅ/pv2;->С(ILjava/lang/String;)V

    .line 943
    .line 944
    .line 945
    add-int/lit8 v10, v10, 0x1

    .line 946
    .line 947
    goto :goto_8

    .line 948
    :pswitch_2b
    aget v5, v5, v2

    .line 949
    .line 950
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 951
    .line 952
    .line 953
    move-result-object v9

    .line 954
    check-cast v9, Ljava/util/List;

    .line 955
    .line 956
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->Р(ILjava/util/List;Lׅ/ip1;Z)V

    .line 957
    .line 958
    .line 959
    goto/16 :goto_b

    .line 960
    .line 961
    :pswitch_2c
    aget v5, v5, v2

    .line 962
    .line 963
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 964
    .line 965
    .line 966
    move-result-object v9

    .line 967
    check-cast v9, Ljava/util/List;

    .line 968
    .line 969
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->p(ILjava/util/List;Lׅ/ip1;Z)V

    .line 970
    .line 971
    .line 972
    goto/16 :goto_b

    .line 973
    .line 974
    :pswitch_2d
    aget v5, v5, v2

    .line 975
    .line 976
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 977
    .line 978
    .line 979
    move-result-object v9

    .line 980
    check-cast v9, Ljava/util/List;

    .line 981
    .line 982
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->О(ILjava/util/List;Lׅ/ip1;Z)V

    .line 983
    .line 984
    .line 985
    goto/16 :goto_b

    .line 986
    .line 987
    :pswitch_2e
    aget v5, v5, v2

    .line 988
    .line 989
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 990
    .line 991
    .line 992
    move-result-object v9

    .line 993
    check-cast v9, Ljava/util/List;

    .line 994
    .line 995
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->о(ILjava/util/List;Lׅ/ip1;Z)V

    .line 996
    .line 997
    .line 998
    goto/16 :goto_b

    .line 999
    .line 1000
    :pswitch_2f
    aget v5, v5, v2

    .line 1001
    .line 1002
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v9

    .line 1006
    check-cast v9, Ljava/util/List;

    .line 1007
    .line 1008
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->А(ILjava/util/List;Lׅ/ip1;Z)V

    .line 1009
    .line 1010
    .line 1011
    goto/16 :goto_b

    .line 1012
    .line 1013
    :pswitch_30
    aget v5, v5, v2

    .line 1014
    .line 1015
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v9

    .line 1019
    check-cast v9, Ljava/util/List;

    .line 1020
    .line 1021
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->o(ILjava/util/List;Lׅ/ip1;Z)V

    .line 1022
    .line 1023
    .line 1024
    goto/16 :goto_b

    .line 1025
    .line 1026
    :pswitch_31
    aget v5, v5, v2

    .line 1027
    .line 1028
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v9

    .line 1032
    check-cast v9, Ljava/util/List;

    .line 1033
    .line 1034
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->O(ILjava/util/List;Lׅ/ip1;Z)V

    .line 1035
    .line 1036
    .line 1037
    goto/16 :goto_b

    .line 1038
    .line 1039
    :pswitch_32
    aget v5, v5, v2

    .line 1040
    .line 1041
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v9

    .line 1045
    check-cast v9, Ljava/util/List;

    .line 1046
    .line 1047
    invoke-static {v5, v9, v0, v8}, Lׅ/sw2;->P(ILjava/util/List;Lׅ/ip1;Z)V

    .line 1048
    .line 1049
    .line 1050
    goto/16 :goto_b

    .line 1051
    .line 1052
    :pswitch_33
    move v5, v13

    .line 1053
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1054
    .line 1055
    .line 1056
    move-result v5

    .line 1057
    if-eqz v5, :cond_6

    .line 1058
    .line 1059
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v5

    .line 1063
    invoke-virtual {v1, v2}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v9

    .line 1067
    invoke-virtual {v0, v12, v5, v9}, Lׅ/ip1;->l(ILjava/lang/Object;Lׅ/rw2;)V

    .line 1068
    .line 1069
    .line 1070
    goto/16 :goto_b

    .line 1071
    .line 1072
    :pswitch_34
    move v5, v13

    .line 1073
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1074
    .line 1075
    .line 1076
    move-result v5

    .line 1077
    if-eqz v5, :cond_6

    .line 1078
    .line 1079
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1080
    .line 1081
    .line 1082
    move-result-wide v9

    .line 1083
    add-long v13, v9, v9

    .line 1084
    .line 1085
    shr-long v9, v9, v16

    .line 1086
    .line 1087
    xor-long/2addr v9, v13

    .line 1088
    iget-object v1, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1089
    .line 1090
    check-cast v1, Lׅ/pv2;

    .line 1091
    .line 1092
    invoke-virtual {v1, v12, v9, v10}, Lׅ/pv2;->b(IJ)V

    .line 1093
    .line 1094
    .line 1095
    goto/16 :goto_b

    .line 1096
    .line 1097
    :pswitch_35
    move v5, v13

    .line 1098
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1099
    .line 1100
    .line 1101
    move-result v5

    .line 1102
    if-eqz v5, :cond_6

    .line 1103
    .line 1104
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1105
    .line 1106
    .line 1107
    move-result v1

    .line 1108
    add-int v5, v1, v1

    .line 1109
    .line 1110
    shr-int/lit8 v1, v1, 0x1f

    .line 1111
    .line 1112
    xor-int/2addr v1, v5

    .line 1113
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1114
    .line 1115
    check-cast v5, Lׅ/pv2;

    .line 1116
    .line 1117
    invoke-virtual {v5, v12, v1}, Lׅ/pv2;->с(II)V

    .line 1118
    .line 1119
    .line 1120
    goto/16 :goto_b

    .line 1121
    .line 1122
    :pswitch_36
    move v5, v13

    .line 1123
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1124
    .line 1125
    .line 1126
    move-result v5

    .line 1127
    if-eqz v5, :cond_6

    .line 1128
    .line 1129
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1130
    .line 1131
    .line 1132
    move-result-wide v9

    .line 1133
    iget-object v1, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1134
    .line 1135
    check-cast v1, Lׅ/pv2;

    .line 1136
    .line 1137
    invoke-virtual {v1, v12, v9, v10}, Lׅ/pv2;->O(IJ)V

    .line 1138
    .line 1139
    .line 1140
    goto/16 :goto_b

    .line 1141
    .line 1142
    :pswitch_37
    move v5, v13

    .line 1143
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1144
    .line 1145
    .line 1146
    move-result v5

    .line 1147
    if-eqz v5, :cond_6

    .line 1148
    .line 1149
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1150
    .line 1151
    .line 1152
    move-result v1

    .line 1153
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1154
    .line 1155
    check-cast v5, Lׅ/pv2;

    .line 1156
    .line 1157
    invoke-virtual {v5, v12, v1}, Lׅ/pv2;->p(II)V

    .line 1158
    .line 1159
    .line 1160
    goto/16 :goto_b

    .line 1161
    .line 1162
    :pswitch_38
    move v5, v13

    .line 1163
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1164
    .line 1165
    .line 1166
    move-result v5

    .line 1167
    if-eqz v5, :cond_6

    .line 1168
    .line 1169
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1170
    .line 1171
    .line 1172
    move-result v1

    .line 1173
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1174
    .line 1175
    check-cast v5, Lׅ/pv2;

    .line 1176
    .line 1177
    invoke-virtual {v5, v12, v1}, Lׅ/pv2;->o(II)V

    .line 1178
    .line 1179
    .line 1180
    goto/16 :goto_b

    .line 1181
    .line 1182
    :pswitch_39
    move v5, v13

    .line 1183
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1184
    .line 1185
    .line 1186
    move-result v5

    .line 1187
    if-eqz v5, :cond_6

    .line 1188
    .line 1189
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1190
    .line 1191
    .line 1192
    move-result v1

    .line 1193
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1194
    .line 1195
    check-cast v5, Lׅ/pv2;

    .line 1196
    .line 1197
    invoke-virtual {v5, v12, v1}, Lׅ/pv2;->с(II)V

    .line 1198
    .line 1199
    .line 1200
    goto/16 :goto_b

    .line 1201
    .line 1202
    :pswitch_3a
    move v5, v13

    .line 1203
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1204
    .line 1205
    .line 1206
    move-result v5

    .line 1207
    if-eqz v5, :cond_6

    .line 1208
    .line 1209
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v1

    .line 1213
    check-cast v1, Lׅ/ov2;

    .line 1214
    .line 1215
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1216
    .line 1217
    check-cast v5, Lׅ/pv2;

    .line 1218
    .line 1219
    invoke-virtual {v5, v12, v1}, Lׅ/pv2;->р(ILׅ/ov2;)V

    .line 1220
    .line 1221
    .line 1222
    goto/16 :goto_b

    .line 1223
    .line 1224
    :pswitch_3b
    move v5, v13

    .line 1225
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1226
    .line 1227
    .line 1228
    move-result v5

    .line 1229
    if-eqz v5, :cond_6

    .line 1230
    .line 1231
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v5

    .line 1235
    invoke-virtual {v1, v2}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v9

    .line 1239
    invoke-virtual {v0, v12, v5, v9}, Lׅ/ip1;->n(ILjava/lang/Object;Lׅ/rw2;)V

    .line 1240
    .line 1241
    .line 1242
    goto/16 :goto_b

    .line 1243
    .line 1244
    :pswitch_3c
    move v5, v13

    .line 1245
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1246
    .line 1247
    .line 1248
    move-result v5

    .line 1249
    if-eqz v5, :cond_6

    .line 1250
    .line 1251
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v1

    .line 1255
    instance-of v5, v1, Ljava/lang/String;

    .line 1256
    .line 1257
    if-eqz v5, :cond_5

    .line 1258
    .line 1259
    check-cast v1, Ljava/lang/String;

    .line 1260
    .line 1261
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1262
    .line 1263
    check-cast v5, Lׅ/pv2;

    .line 1264
    .line 1265
    invoke-virtual {v5, v12, v1}, Lׅ/pv2;->С(ILjava/lang/String;)V

    .line 1266
    .line 1267
    .line 1268
    goto/16 :goto_b

    .line 1269
    .line 1270
    :cond_5
    check-cast v1, Lׅ/ov2;

    .line 1271
    .line 1272
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1273
    .line 1274
    check-cast v5, Lׅ/pv2;

    .line 1275
    .line 1276
    invoke-virtual {v5, v12, v1}, Lׅ/pv2;->р(ILׅ/ov2;)V

    .line 1277
    .line 1278
    .line 1279
    goto/16 :goto_b

    .line 1280
    .line 1281
    :pswitch_3d
    move v5, v13

    .line 1282
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1283
    .line 1284
    .line 1285
    move-result v5

    .line 1286
    if-eqz v5, :cond_6

    .line 1287
    .line 1288
    sget-object v1, Lׅ/ax2;->А:Lׅ/do2;

    .line 1289
    .line 1290
    invoke-virtual {v1, v9, v10, v6}, Lׅ/do2;->X(JLjava/lang/Object;)Z

    .line 1291
    .line 1292
    .line 1293
    move-result v1

    .line 1294
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1295
    .line 1296
    check-cast v5, Lׅ/pv2;

    .line 1297
    .line 1298
    shl-int/lit8 v9, v12, 0x3

    .line 1299
    .line 1300
    invoke-virtual {v5, v9}, Lׅ/pv2;->a(I)V

    .line 1301
    .line 1302
    .line 1303
    iget v9, v5, Lׅ/pv2;->х:I

    .line 1304
    .line 1305
    :try_start_2
    iget-object v10, v5, Lׅ/pv2;->А:[B
    :try_end_2
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_3

    .line 1306
    .line 1307
    add-int/lit8 v11, v9, 0x1

    .line 1308
    .line 1309
    :try_start_3
    aput-byte v1, v10, v9
    :try_end_3
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_3 .. :try_end_3} :catch_2

    .line 1310
    .line 1311
    iput v11, v5, Lׅ/pv2;->х:I

    .line 1312
    .line 1313
    goto/16 :goto_b

    .line 1314
    .line 1315
    :catch_2
    move-exception v0

    .line 1316
    move v9, v11

    .line 1317
    :goto_9
    move-object/from16 v16, v0

    .line 1318
    .line 1319
    goto :goto_a

    .line 1320
    :catch_3
    move-exception v0

    .line 1321
    goto :goto_9

    .line 1322
    :goto_a
    iget v0, v5, Lׅ/pv2;->A:I

    .line 1323
    .line 1324
    new-instance v10, Lׅ/tl2;

    .line 1325
    .line 1326
    int-to-long v11, v9

    .line 1327
    int-to-long v13, v0

    .line 1328
    const/4 v15, 0x1

    .line 1329
    const/16 v17, 0x1

    .line 1330
    .line 1331
    invoke-direct/range {v10 .. v17}, Lׅ/tl2;-><init>(JJILjava/lang/IndexOutOfBoundsException;I)V

    .line 1332
    .line 1333
    .line 1334
    throw v10

    .line 1335
    :pswitch_3e
    move v5, v13

    .line 1336
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1337
    .line 1338
    .line 1339
    move-result v5

    .line 1340
    if-eqz v5, :cond_6

    .line 1341
    .line 1342
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1343
    .line 1344
    .line 1345
    move-result v1

    .line 1346
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1347
    .line 1348
    check-cast v5, Lׅ/pv2;

    .line 1349
    .line 1350
    invoke-virtual {v5, v12, v1}, Lׅ/pv2;->p(II)V

    .line 1351
    .line 1352
    .line 1353
    goto/16 :goto_b

    .line 1354
    .line 1355
    :pswitch_3f
    move v5, v13

    .line 1356
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1357
    .line 1358
    .line 1359
    move-result v5

    .line 1360
    if-eqz v5, :cond_6

    .line 1361
    .line 1362
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1363
    .line 1364
    .line 1365
    move-result-wide v9

    .line 1366
    iget-object v1, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1367
    .line 1368
    check-cast v1, Lׅ/pv2;

    .line 1369
    .line 1370
    invoke-virtual {v1, v12, v9, v10}, Lׅ/pv2;->O(IJ)V

    .line 1371
    .line 1372
    .line 1373
    goto/16 :goto_b

    .line 1374
    .line 1375
    :pswitch_40
    move v5, v13

    .line 1376
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1377
    .line 1378
    .line 1379
    move-result v5

    .line 1380
    if-eqz v5, :cond_6

    .line 1381
    .line 1382
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1383
    .line 1384
    .line 1385
    move-result v1

    .line 1386
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1387
    .line 1388
    check-cast v5, Lׅ/pv2;

    .line 1389
    .line 1390
    invoke-virtual {v5, v12, v1}, Lׅ/pv2;->o(II)V

    .line 1391
    .line 1392
    .line 1393
    goto :goto_b

    .line 1394
    :pswitch_41
    move v5, v13

    .line 1395
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1396
    .line 1397
    .line 1398
    move-result v5

    .line 1399
    if-eqz v5, :cond_6

    .line 1400
    .line 1401
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1402
    .line 1403
    .line 1404
    move-result-wide v9

    .line 1405
    iget-object v1, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1406
    .line 1407
    check-cast v1, Lׅ/pv2;

    .line 1408
    .line 1409
    invoke-virtual {v1, v12, v9, v10}, Lׅ/pv2;->b(IJ)V

    .line 1410
    .line 1411
    .line 1412
    goto :goto_b

    .line 1413
    :pswitch_42
    move v5, v13

    .line 1414
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1415
    .line 1416
    .line 1417
    move-result v5

    .line 1418
    if-eqz v5, :cond_6

    .line 1419
    .line 1420
    invoke-virtual {v7, v6, v9, v10}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1421
    .line 1422
    .line 1423
    move-result-wide v9

    .line 1424
    iget-object v1, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1425
    .line 1426
    check-cast v1, Lׅ/pv2;

    .line 1427
    .line 1428
    invoke-virtual {v1, v12, v9, v10}, Lׅ/pv2;->b(IJ)V

    .line 1429
    .line 1430
    .line 1431
    goto :goto_b

    .line 1432
    :pswitch_43
    move v5, v13

    .line 1433
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1434
    .line 1435
    .line 1436
    move-result v5

    .line 1437
    if-eqz v5, :cond_6

    .line 1438
    .line 1439
    sget-object v1, Lׅ/ax2;->А:Lׅ/do2;

    .line 1440
    .line 1441
    invoke-virtual {v1, v9, v10, v6}, Lׅ/do2;->B(JLjava/lang/Object;)F

    .line 1442
    .line 1443
    .line 1444
    move-result v1

    .line 1445
    iget-object v5, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1446
    .line 1447
    check-cast v5, Lׅ/pv2;

    .line 1448
    .line 1449
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 1450
    .line 1451
    .line 1452
    move-result v1

    .line 1453
    invoke-virtual {v5, v12, v1}, Lׅ/pv2;->p(II)V

    .line 1454
    .line 1455
    .line 1456
    goto :goto_b

    .line 1457
    :pswitch_44
    move v5, v13

    .line 1458
    invoke-virtual/range {v1 .. v6}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1459
    .line 1460
    .line 1461
    move-result v5

    .line 1462
    if-eqz v5, :cond_6

    .line 1463
    .line 1464
    sget-object v1, Lׅ/ax2;->А:Lׅ/do2;

    .line 1465
    .line 1466
    invoke-virtual {v1, v9, v10, v6}, Lׅ/do2;->В(JLjava/lang/Object;)D

    .line 1467
    .line 1468
    .line 1469
    move-result-wide v9

    .line 1470
    iget-object v1, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1471
    .line 1472
    check-cast v1, Lׅ/pv2;

    .line 1473
    .line 1474
    invoke-static {v9, v10}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 1475
    .line 1476
    .line 1477
    move-result-wide v9

    .line 1478
    invoke-virtual {v1, v12, v9, v10}, Lׅ/pv2;->O(IJ)V

    .line 1479
    .line 1480
    .line 1481
    :cond_6
    :goto_b
    add-int/lit8 v2, v2, 0x3

    .line 1482
    .line 1483
    const v9, 0xfffff

    .line 1484
    .line 1485
    .line 1486
    move-object/from16 v1, p0

    .line 1487
    .line 1488
    goto/16 :goto_0

    .line 1489
    .line 1490
    :cond_7
    move-object v0, v6

    .line 1491
    check-cast v0, Lׅ/wv2;

    .line 1492
    .line 1493
    iget-object v0, v0, Lׅ/wv2;->zzc:Lׅ/ww2;

    .line 1494
    .line 1495
    return-void

    .line 1496
    nop

    .line 1497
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

.method public final C(IIIILjava/lang/Object;)Z
    .locals 1

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p1, p5}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :cond_0
    and-int p1, p3, p4

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method public final H(I)I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/lw2;->В:[I

    .line 4
    .line 5
    aget p1, v0, p1

    .line 6
    .line 7
    return p1
.end method

.method public final O(ILjava/lang/Object;)V
    .locals 5

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/lw2;->В:[I

    .line 4
    .line 5
    aget p1, v0, p1

    .line 6
    .line 7
    const v0, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, p1

    .line 11
    int-to-long v0, v0

    .line 12
    const-wide/32 v2, 0xfffff

    .line 13
    .line 14
    .line 15
    cmp-long v4, v0, v2

    .line 16
    .line 17
    if-nez v4, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    ushr-int/lit8 p1, p1, 0x14

    .line 21
    .line 22
    invoke-static {v0, v1, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x1

    .line 27
    shl-int p1, v3, p1

    .line 28
    .line 29
    or-int/2addr p1, v2

    .line 30
    invoke-static {p2, v0, v1, p1}, Lׅ/ax2;->у(Ljava/lang/Object;JI)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final P(I)Lׅ/rw2;
    .locals 3

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    add-int/2addr p1, p1

    .line 4
    iget-object v0, p0, Lׅ/lw2;->B:[Ljava/lang/Object;

    .line 5
    .line 6
    aget-object v1, v0, p1

    .line 7
    .line 8
    check-cast v1, Lׅ/rw2;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    add-int/lit8 v1, p1, 0x1

    .line 14
    .line 15
    sget-object v2, Lׅ/ow2;->А:Lׅ/ow2;

    .line 16
    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    check-cast v1, Ljava/lang/Class;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Lׅ/ow2;->В(Ljava/lang/Class;)Lׅ/rw2;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    aput-object v1, v0, p1

    .line 26
    .line 27
    return-object v1
.end method

.method public final X(Lׅ/wv2;)I
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lׅ/lw2;->В:[I

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-ge v0, v3, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lׅ/lw2;->H(I)I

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
    invoke-static {v3}, Lׅ/lw2;->Н(I)I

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
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v2

    .line 68
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 69
    .line 70
    :goto_2
    ushr-long v4, v2, v9

    .line 71
    .line 72
    xor-long/2addr v2, v4

    .line 73
    long-to-int v3, v2

    .line 74
    add-int/2addr v1, v3

    .line 75
    goto/16 :goto_5

    .line 76
    .line 77
    :pswitch_2
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    goto :goto_1

    .line 90
    :pswitch_3
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 99
    .line 100
    .line 101
    move-result-wide v2

    .line 102
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :pswitch_4
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    goto :goto_1

    .line 118
    :pswitch_5
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    goto :goto_1

    .line 131
    :pswitch_6
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    goto :goto_1

    .line 144
    :pswitch_7
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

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
    sget-object v3, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 217
    .line 218
    if-eqz v2, :cond_0

    .line 219
    .line 220
    :goto_3
    const/16 v6, 0x4cf

    .line 221
    .line 222
    :cond_0
    add-int/2addr v6, v1

    .line 223
    move v1, v6

    .line 224
    goto/16 :goto_5

    .line 225
    .line 226
    :pswitch_b
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    if-eqz v2, :cond_2

    .line 231
    .line 232
    mul-int/lit8 v1, v1, 0x35

    .line 233
    .line 234
    invoke-static {v4, v5, p1}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    goto/16 :goto_1

    .line 239
    .line 240
    :pswitch_c
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    if-eqz v2, :cond_2

    .line 245
    .line 246
    mul-int/lit8 v1, v1, 0x35

    .line 247
    .line 248
    invoke-static {v4, v5, p1}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 249
    .line 250
    .line 251
    move-result-wide v2

    .line 252
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 253
    .line 254
    goto/16 :goto_2

    .line 255
    .line 256
    :pswitch_d
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-eqz v2, :cond_2

    .line 261
    .line 262
    mul-int/lit8 v1, v1, 0x35

    .line 263
    .line 264
    invoke-static {v4, v5, p1}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    goto/16 :goto_1

    .line 269
    .line 270
    :pswitch_e
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-eqz v2, :cond_2

    .line 275
    .line 276
    mul-int/lit8 v1, v1, 0x35

    .line 277
    .line 278
    invoke-static {v4, v5, p1}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 279
    .line 280
    .line 281
    move-result-wide v2

    .line 282
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 283
    .line 284
    goto/16 :goto_2

    .line 285
    .line 286
    :pswitch_f
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v2

    .line 290
    if-eqz v2, :cond_2

    .line 291
    .line 292
    mul-int/lit8 v1, v1, 0x35

    .line 293
    .line 294
    invoke-static {v4, v5, p1}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 295
    .line 296
    .line 297
    move-result-wide v2

    .line 298
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 299
    .line 300
    goto/16 :goto_2

    .line 301
    .line 302
    :pswitch_10
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v2

    .line 306
    if-eqz v2, :cond_2

    .line 307
    .line 308
    mul-int/lit8 v1, v1, 0x35

    .line 309
    .line 310
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    check-cast v2, Ljava/lang/Float;

    .line 315
    .line 316
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 321
    .line 322
    .line 323
    move-result v2

    .line 324
    goto/16 :goto_1

    .line 325
    .line 326
    :pswitch_11
    invoke-virtual {p0, v2, v0, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v2

    .line 330
    if-eqz v2, :cond_2

    .line 331
    .line 332
    mul-int/lit8 v1, v1, 0x35

    .line 333
    .line 334
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    check-cast v2, Ljava/lang/Double;

    .line 339
    .line 340
    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    .line 341
    .line 342
    .line 343
    move-result-wide v2

    .line 344
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 345
    .line 346
    .line 347
    move-result-wide v2

    .line 348
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 349
    .line 350
    goto/16 :goto_2

    .line 351
    .line 352
    :pswitch_12
    mul-int/lit8 v1, v1, 0x35

    .line 353
    .line 354
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 359
    .line 360
    .line 361
    move-result v2

    .line 362
    goto/16 :goto_1

    .line 363
    .line 364
    :pswitch_13
    mul-int/lit8 v1, v1, 0x35

    .line 365
    .line 366
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 371
    .line 372
    .line 373
    move-result v2

    .line 374
    goto/16 :goto_1

    .line 375
    .line 376
    :pswitch_14
    mul-int/lit8 v1, v1, 0x35

    .line 377
    .line 378
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    if-eqz v2, :cond_1

    .line 383
    .line 384
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 385
    .line 386
    .line 387
    move-result v8

    .line 388
    :cond_1
    :goto_4
    add-int/2addr v1, v8

    .line 389
    goto/16 :goto_5

    .line 390
    .line 391
    :pswitch_15
    mul-int/lit8 v1, v1, 0x35

    .line 392
    .line 393
    invoke-static {v4, v5, p1}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 394
    .line 395
    .line 396
    move-result-wide v2

    .line 397
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 398
    .line 399
    goto/16 :goto_2

    .line 400
    .line 401
    :pswitch_16
    mul-int/lit8 v1, v1, 0x35

    .line 402
    .line 403
    invoke-static {v4, v5, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    goto/16 :goto_1

    .line 408
    .line 409
    :pswitch_17
    mul-int/lit8 v1, v1, 0x35

    .line 410
    .line 411
    invoke-static {v4, v5, p1}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 412
    .line 413
    .line 414
    move-result-wide v2

    .line 415
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 416
    .line 417
    goto/16 :goto_2

    .line 418
    .line 419
    :pswitch_18
    mul-int/lit8 v1, v1, 0x35

    .line 420
    .line 421
    invoke-static {v4, v5, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    goto/16 :goto_1

    .line 426
    .line 427
    :pswitch_19
    mul-int/lit8 v1, v1, 0x35

    .line 428
    .line 429
    invoke-static {v4, v5, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 430
    .line 431
    .line 432
    move-result v2

    .line 433
    goto/16 :goto_1

    .line 434
    .line 435
    :pswitch_1a
    mul-int/lit8 v1, v1, 0x35

    .line 436
    .line 437
    invoke-static {v4, v5, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 438
    .line 439
    .line 440
    move-result v2

    .line 441
    goto/16 :goto_1

    .line 442
    .line 443
    :pswitch_1b
    mul-int/lit8 v1, v1, 0x35

    .line 444
    .line 445
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    goto/16 :goto_1

    .line 454
    .line 455
    :pswitch_1c
    mul-int/lit8 v1, v1, 0x35

    .line 456
    .line 457
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    if-eqz v2, :cond_1

    .line 462
    .line 463
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 464
    .line 465
    .line 466
    move-result v8

    .line 467
    goto :goto_4

    .line 468
    :pswitch_1d
    mul-int/lit8 v1, v1, 0x35

    .line 469
    .line 470
    invoke-static {v4, v5, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v2

    .line 474
    check-cast v2, Ljava/lang/String;

    .line 475
    .line 476
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 477
    .line 478
    .line 479
    move-result v2

    .line 480
    goto/16 :goto_1

    .line 481
    .line 482
    :pswitch_1e
    mul-int/lit8 v1, v1, 0x35

    .line 483
    .line 484
    sget-object v2, Lׅ/ax2;->А:Lׅ/do2;

    .line 485
    .line 486
    invoke-virtual {v2, v4, v5, p1}, Lׅ/do2;->X(JLjava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    move-result v2

    .line 490
    sget-object v3, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 491
    .line 492
    if-eqz v2, :cond_0

    .line 493
    .line 494
    goto/16 :goto_3

    .line 495
    .line 496
    :pswitch_1f
    mul-int/lit8 v1, v1, 0x35

    .line 497
    .line 498
    invoke-static {v4, v5, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 499
    .line 500
    .line 501
    move-result v2

    .line 502
    goto/16 :goto_1

    .line 503
    .line 504
    :pswitch_20
    mul-int/lit8 v1, v1, 0x35

    .line 505
    .line 506
    invoke-static {v4, v5, p1}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 507
    .line 508
    .line 509
    move-result-wide v2

    .line 510
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 511
    .line 512
    goto/16 :goto_2

    .line 513
    .line 514
    :pswitch_21
    mul-int/lit8 v1, v1, 0x35

    .line 515
    .line 516
    invoke-static {v4, v5, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 517
    .line 518
    .line 519
    move-result v2

    .line 520
    goto/16 :goto_1

    .line 521
    .line 522
    :pswitch_22
    mul-int/lit8 v1, v1, 0x35

    .line 523
    .line 524
    invoke-static {v4, v5, p1}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 525
    .line 526
    .line 527
    move-result-wide v2

    .line 528
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 529
    .line 530
    goto/16 :goto_2

    .line 531
    .line 532
    :pswitch_23
    mul-int/lit8 v1, v1, 0x35

    .line 533
    .line 534
    invoke-static {v4, v5, p1}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 535
    .line 536
    .line 537
    move-result-wide v2

    .line 538
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 539
    .line 540
    goto/16 :goto_2

    .line 541
    .line 542
    :pswitch_24
    mul-int/lit8 v1, v1, 0x35

    .line 543
    .line 544
    sget-object v2, Lׅ/ax2;->А:Lׅ/do2;

    .line 545
    .line 546
    invoke-virtual {v2, v4, v5, p1}, Lׅ/do2;->B(JLjava/lang/Object;)F

    .line 547
    .line 548
    .line 549
    move-result v2

    .line 550
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 551
    .line 552
    .line 553
    move-result v2

    .line 554
    goto/16 :goto_1

    .line 555
    .line 556
    :pswitch_25
    mul-int/lit8 v1, v1, 0x35

    .line 557
    .line 558
    sget-object v2, Lׅ/ax2;->А:Lׅ/do2;

    .line 559
    .line 560
    invoke-virtual {v2, v4, v5, p1}, Lׅ/do2;->В(JLjava/lang/Object;)D

    .line 561
    .line 562
    .line 563
    move-result-wide v2

    .line 564
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 565
    .line 566
    .line 567
    move-result-wide v2

    .line 568
    sget-object v4, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    .line 569
    .line 570
    goto/16 :goto_2

    .line 571
    .line 572
    :cond_2
    :goto_5
    add-int/lit8 v0, v0, 0x3

    .line 573
    .line 574
    goto/16 :goto_0

    .line 575
    .line 576
    :cond_3
    mul-int/lit8 v1, v1, 0x35

    .line 577
    .line 578
    iget-object p1, p1, Lׅ/wv2;->zzc:Lׅ/ww2;

    .line 579
    .line 580
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 581
    .line 582
    .line 583
    const p1, 0x7bc6f

    .line 584
    .line 585
    .line 586
    add-int/2addr v1, p1

    .line 587
    return v1

    .line 588
    nop

    .line 589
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

.method public final o(ILjava/lang/Object;)Z
    .locals 8

    .line 1
    add-int/lit8 v0, p1, 0x2

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/lw2;->В:[I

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
    const/4 v6, 0x1

    .line 17
    cmp-long v7, v2, v4

    .line 18
    .line 19
    if-nez v7, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lׅ/lw2;->H(I)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    and-int v0, p1, v1

    .line 26
    .line 27
    invoke-static {p1}, Lׅ/lw2;->Н(I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    int-to-long v0, v0

    .line 32
    const-wide/16 v2, 0x0

    .line 33
    .line 34
    packed-switch p1, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p1

    .line 43
    :pswitch_0
    invoke-static {v0, v1, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :pswitch_1
    invoke-static {v0, v1, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 52
    .line 53
    .line 54
    move-result-wide p1

    .line 55
    cmp-long v0, p1, v2

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :pswitch_2
    invoke-static {v0, v1, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    goto/16 :goto_0

    .line 68
    .line 69
    :pswitch_3
    invoke-static {v0, v1, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 70
    .line 71
    .line 72
    move-result-wide p1

    .line 73
    cmp-long v0, p1, v2

    .line 74
    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    goto/16 :goto_0

    .line 78
    .line 79
    :pswitch_4
    invoke-static {v0, v1, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_3

    .line 84
    .line 85
    goto/16 :goto_0

    .line 86
    .line 87
    :pswitch_5
    invoke-static {v0, v1, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_3

    .line 92
    .line 93
    goto/16 :goto_0

    .line 94
    .line 95
    :pswitch_6
    invoke-static {v0, v1, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_3

    .line 100
    .line 101
    goto/16 :goto_0

    .line 102
    .line 103
    :pswitch_7
    sget-object p1, Lׅ/ov2;->X:Lׅ/ov2;

    .line 104
    .line 105
    invoke-static {v0, v1, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p1, p2}, Lׅ/ov2;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-nez p1, :cond_3

    .line 114
    .line 115
    goto/16 :goto_0

    .line 116
    .line 117
    :pswitch_8
    invoke-static {v0, v1, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_3

    .line 122
    .line 123
    goto/16 :goto_0

    .line 124
    .line 125
    :pswitch_9
    invoke-static {v0, v1, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    instance-of p2, p1, Ljava/lang/String;

    .line 130
    .line 131
    if-eqz p2, :cond_0

    .line 132
    .line 133
    check-cast p1, Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-nez p1, :cond_3

    .line 140
    .line 141
    goto/16 :goto_0

    .line 142
    .line 143
    :cond_0
    instance-of p2, p1, Lׅ/ov2;

    .line 144
    .line 145
    if-eqz p2, :cond_1

    .line 146
    .line 147
    sget-object p2, Lׅ/ov2;->X:Lׅ/ov2;

    .line 148
    .line 149
    invoke-virtual {p2, p1}, Lׅ/ov2;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-nez p1, :cond_3

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 157
    .line 158
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 159
    .line 160
    .line 161
    throw p1

    .line 162
    :pswitch_a
    sget-object p1, Lׅ/ax2;->А:Lׅ/do2;

    .line 163
    .line 164
    invoke-virtual {p1, v0, v1, p2}, Lׅ/do2;->X(JLjava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    return p1

    .line 169
    :pswitch_b
    invoke-static {v0, v1, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    if-eqz p1, :cond_3

    .line 174
    .line 175
    goto :goto_0

    .line 176
    :pswitch_c
    invoke-static {v0, v1, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 177
    .line 178
    .line 179
    move-result-wide p1

    .line 180
    cmp-long v0, p1, v2

    .line 181
    .line 182
    if-eqz v0, :cond_3

    .line 183
    .line 184
    goto :goto_0

    .line 185
    :pswitch_d
    invoke-static {v0, v1, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    if-eqz p1, :cond_3

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :pswitch_e
    invoke-static {v0, v1, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 193
    .line 194
    .line 195
    move-result-wide p1

    .line 196
    cmp-long v0, p1, v2

    .line 197
    .line 198
    if-eqz v0, :cond_3

    .line 199
    .line 200
    goto :goto_0

    .line 201
    :pswitch_f
    invoke-static {v0, v1, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 202
    .line 203
    .line 204
    move-result-wide p1

    .line 205
    cmp-long v0, p1, v2

    .line 206
    .line 207
    if-eqz v0, :cond_3

    .line 208
    .line 209
    goto :goto_0

    .line 210
    :pswitch_10
    sget-object p1, Lׅ/ax2;->А:Lׅ/do2;

    .line 211
    .line 212
    invoke-virtual {p1, v0, v1, p2}, Lׅ/do2;->B(JLjava/lang/Object;)F

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_3

    .line 221
    .line 222
    goto :goto_0

    .line 223
    :pswitch_11
    sget-object p1, Lׅ/ax2;->А:Lׅ/do2;

    .line 224
    .line 225
    invoke-virtual {p1, v0, v1, p2}, Lׅ/do2;->В(JLjava/lang/Object;)D

    .line 226
    .line 227
    .line 228
    move-result-wide p1

    .line 229
    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 230
    .line 231
    .line 232
    move-result-wide p1

    .line 233
    cmp-long v0, p1, v2

    .line 234
    .line 235
    if-eqz v0, :cond_3

    .line 236
    .line 237
    goto :goto_0

    .line 238
    :cond_2
    ushr-int/lit8 p1, v0, 0x14

    .line 239
    .line 240
    shl-int p1, v6, p1

    .line 241
    .line 242
    invoke-static {v2, v3, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 243
    .line 244
    .line 245
    move-result p2

    .line 246
    and-int/2addr p1, p2

    .line 247
    if-eqz p1, :cond_3

    .line 248
    .line 249
    :goto_0
    return v6

    .line 250
    :cond_3
    const/4 p1, 0x0

    .line 251
    return p1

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

.method public final p(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p2, p3}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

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
    invoke-virtual {p0, p2}, Lׅ/lw2;->H(I)I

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
    sget-object v1, Lׅ/lw2;->x:Lsun/misc/Unsafe;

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
    invoke-virtual {p0, p2}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p0, p2, p1}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    invoke-static {v0}, Lׅ/lw2;->y(Ljava/lang/Object;)Z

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
    invoke-interface {p3}, Lׅ/rw2;->x()Lׅ/wv2;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p3, v4, v0}, Lׅ/rw2;->Х(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0, p2, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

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
    move-result-object p2

    .line 63
    invoke-static {p2}, Lׅ/lw2;->y(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-nez v4, :cond_3

    .line 68
    .line 69
    invoke-interface {p3}, Lׅ/rw2;->x()Lׅ/wv2;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p3, v4, p2}, Lׅ/rw2;->Х(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object p2, v4

    .line 80
    :cond_3
    invoke-interface {p3, p2, v0}, Lׅ/rw2;->Х(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    iget-object v0, p0, Lׅ/lw2;->В:[I

    .line 87
    .line 88
    aget p2, v0, p2

    .line 89
    .line 90
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    new-instance v0, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v1, "Source subfield "

    .line 97
    .line 98
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string p2, " is present but null: "

    .line 105
    .line 106
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p1
.end method

.method public final x()Lׅ/wv2;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/lw2;->А:Lׅ/kv2;

    .line 2
    .line 3
    check-cast v0, Lׅ/wv2;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2}, Lׅ/wv2;->x(ILׅ/wv2;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lׅ/wv2;

    .line 12
    .line 13
    return-object v0
.end method

.method public final А(Lׅ/kv2;)I
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    sget-object v6, Lׅ/lw2;->x:Lsun/misc/Unsafe;

    .line 6
    .line 7
    const/4 v7, 0x0

    .line 8
    const v8, 0xfffff

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const v2, 0xfffff

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v9, 0x0

    .line 17
    :goto_0
    iget-object v4, v0, Lׅ/lw2;->В:[I

    .line 18
    .line 19
    array-length v10, v4

    .line 20
    if-ge v1, v10, :cond_18

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lׅ/lw2;->H(I)I

    .line 23
    .line 24
    .line 25
    move-result v10

    .line 26
    invoke-static {v10}, Lׅ/lw2;->Н(I)I

    .line 27
    .line 28
    .line 29
    move-result v11

    .line 30
    aget v12, v4, v1

    .line 31
    .line 32
    add-int/lit8 v13, v1, 0x2

    .line 33
    .line 34
    aget v4, v4, v13

    .line 35
    .line 36
    and-int v13, v4, v8

    .line 37
    .line 38
    const/16 v14, 0x11

    .line 39
    .line 40
    const/4 v15, 0x1

    .line 41
    if-gt v11, v14, :cond_2

    .line 42
    .line 43
    if-eq v13, v2, :cond_1

    .line 44
    .line 45
    if-ne v13, v8, :cond_0

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    int-to-long v2, v13

    .line 50
    invoke-virtual {v6, v5, v2, v3}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    move v3, v2

    .line 55
    :goto_1
    move v2, v13

    .line 56
    :cond_1
    ushr-int/lit8 v4, v4, 0x14

    .line 57
    .line 58
    shl-int v4, v15, v4

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/4 v4, 0x0

    .line 62
    :goto_2
    and-int/2addr v10, v8

    .line 63
    sget-object v13, Lׅ/uv2;->A:Lׅ/uv2;

    .line 64
    .line 65
    iget v13, v13, Lׅ/uv2;->B:I

    .line 66
    .line 67
    if-lt v11, v13, :cond_3

    .line 68
    .line 69
    sget-object v13, Lׅ/uv2;->X:Lׅ/uv2;

    .line 70
    .line 71
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    :cond_3
    int-to-long v13, v10

    .line 75
    const/4 v8, 0x4

    .line 76
    const/16 v16, 0x3f

    .line 77
    .line 78
    const/16 v10, 0x8

    .line 79
    .line 80
    packed-switch v11, :pswitch_data_0

    .line 81
    .line 82
    .line 83
    goto/16 :goto_1d

    .line 84
    .line 85
    :pswitch_0
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_17

    .line 90
    .line 91
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    check-cast v4, Lׅ/kv2;

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    shl-int/lit8 v10, v12, 0x3

    .line 102
    .line 103
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    add-int/2addr v10, v10

    .line 108
    invoke-virtual {v4, v8}, Lׅ/kv2;->В(Lׅ/rw2;)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    :goto_3
    add-int/2addr v4, v10

    .line 113
    :goto_4
    add-int/2addr v9, v4

    .line 114
    goto/16 :goto_1d

    .line 115
    .line 116
    :pswitch_1
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    if-eqz v4, :cond_17

    .line 121
    .line 122
    shl-int/lit8 v4, v12, 0x3

    .line 123
    .line 124
    invoke-static {v13, v14, v5}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 125
    .line 126
    .line 127
    move-result-wide v10

    .line 128
    add-long v12, v10, v10

    .line 129
    .line 130
    shr-long v10, v10, v16

    .line 131
    .line 132
    invoke-static {v4}, Lׅ/pv2;->f(I)I

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    xor-long/2addr v10, v12

    .line 137
    invoke-static {v10, v11}, Lׅ/pv2;->Р(J)I

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    :goto_5
    add-int/2addr v8, v4

    .line 142
    add-int/2addr v9, v8

    .line 143
    goto/16 :goto_1d

    .line 144
    .line 145
    :pswitch_2
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    if-eqz v4, :cond_17

    .line 150
    .line 151
    shl-int/lit8 v4, v12, 0x3

    .line 152
    .line 153
    invoke-static {v13, v14, v5}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    add-int v10, v8, v8

    .line 158
    .line 159
    shr-int/lit8 v8, v8, 0x1f

    .line 160
    .line 161
    invoke-static {v4}, Lׅ/pv2;->f(I)I

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    xor-int/2addr v8, v10

    .line 166
    :goto_6
    invoke-static {v8, v4, v9}, Lׅ/su0;->f(III)I

    .line 167
    .line 168
    .line 169
    move-result v9

    .line 170
    goto/16 :goto_1d

    .line 171
    .line 172
    :pswitch_3
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    if-eqz v4, :cond_17

    .line 177
    .line 178
    :goto_7
    shl-int/lit8 v4, v12, 0x3

    .line 179
    .line 180
    invoke-static {v4, v10, v9}, Lׅ/su0;->f(III)I

    .line 181
    .line 182
    .line 183
    move-result v9

    .line 184
    goto/16 :goto_1d

    .line 185
    .line 186
    :pswitch_4
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    if-eqz v4, :cond_17

    .line 191
    .line 192
    :goto_8
    shl-int/lit8 v4, v12, 0x3

    .line 193
    .line 194
    invoke-static {v4, v8, v9}, Lׅ/su0;->f(III)I

    .line 195
    .line 196
    .line 197
    move-result v9

    .line 198
    goto/16 :goto_1d

    .line 199
    .line 200
    :pswitch_5
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v4

    .line 204
    if-eqz v4, :cond_17

    .line 205
    .line 206
    shl-int/lit8 v4, v12, 0x3

    .line 207
    .line 208
    invoke-static {v13, v14, v5}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 209
    .line 210
    .line 211
    move-result v8

    .line 212
    int-to-long v10, v8

    .line 213
    invoke-static {v4}, Lׅ/pv2;->f(I)I

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    invoke-static {v10, v11}, Lׅ/pv2;->Р(J)I

    .line 218
    .line 219
    .line 220
    move-result v8

    .line 221
    goto :goto_5

    .line 222
    :pswitch_6
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    if-eqz v4, :cond_17

    .line 227
    .line 228
    shl-int/lit8 v4, v12, 0x3

    .line 229
    .line 230
    invoke-static {v13, v14, v5}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 231
    .line 232
    .line 233
    move-result v8

    .line 234
    invoke-static {v4}, Lׅ/pv2;->f(I)I

    .line 235
    .line 236
    .line 237
    move-result v4

    .line 238
    goto :goto_6

    .line 239
    :pswitch_7
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    if-eqz v4, :cond_17

    .line 244
    .line 245
    shl-int/lit8 v4, v12, 0x3

    .line 246
    .line 247
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    check-cast v8, Lׅ/ov2;

    .line 252
    .line 253
    invoke-static {v4}, Lׅ/pv2;->f(I)I

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    invoke-virtual {v8}, Lׅ/ov2;->A()I

    .line 258
    .line 259
    .line 260
    move-result v8

    .line 261
    :goto_9
    invoke-static {v8, v8, v4, v9}, Lׅ/su0;->g(IIII)I

    .line 262
    .line 263
    .line 264
    move-result v9

    .line 265
    goto/16 :goto_1d

    .line 266
    .line 267
    :pswitch_8
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v4

    .line 271
    if-eqz v4, :cond_17

    .line 272
    .line 273
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    invoke-virtual {v0, v1}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 278
    .line 279
    .line 280
    move-result-object v8

    .line 281
    sget-object v10, Lׅ/sw2;->В:Lׅ/cc0;

    .line 282
    .line 283
    shl-int/lit8 v10, v12, 0x3

    .line 284
    .line 285
    check-cast v4, Lׅ/kv2;

    .line 286
    .line 287
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 288
    .line 289
    .line 290
    move-result v10

    .line 291
    invoke-virtual {v4, v8}, Lׅ/kv2;->В(Lׅ/rw2;)I

    .line 292
    .line 293
    .line 294
    move-result v4

    .line 295
    :goto_a
    invoke-static {v4, v4, v10, v9}, Lׅ/su0;->g(IIII)I

    .line 296
    .line 297
    .line 298
    move-result v9

    .line 299
    goto/16 :goto_1d

    .line 300
    .line 301
    :pswitch_9
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    if-eqz v4, :cond_17

    .line 306
    .line 307
    shl-int/lit8 v4, v12, 0x3

    .line 308
    .line 309
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v8

    .line 313
    instance-of v10, v8, Lׅ/ov2;

    .line 314
    .line 315
    if-eqz v10, :cond_4

    .line 316
    .line 317
    check-cast v8, Lׅ/ov2;

    .line 318
    .line 319
    invoke-static {v4}, Lׅ/pv2;->f(I)I

    .line 320
    .line 321
    .line 322
    move-result v4

    .line 323
    invoke-virtual {v8}, Lׅ/ov2;->A()I

    .line 324
    .line 325
    .line 326
    move-result v8

    .line 327
    goto :goto_9

    .line 328
    :cond_4
    check-cast v8, Ljava/lang/String;

    .line 329
    .line 330
    invoke-static {v4}, Lׅ/pv2;->f(I)I

    .line 331
    .line 332
    .line 333
    move-result v4

    .line 334
    invoke-static {v8}, Lׅ/pv2;->e(Ljava/lang/String;)I

    .line 335
    .line 336
    .line 337
    move-result v8

    .line 338
    goto/16 :goto_5

    .line 339
    .line 340
    :pswitch_a
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v4

    .line 344
    if-eqz v4, :cond_17

    .line 345
    .line 346
    shl-int/lit8 v4, v12, 0x3

    .line 347
    .line 348
    invoke-static {v4, v15, v9}, Lׅ/su0;->f(III)I

    .line 349
    .line 350
    .line 351
    move-result v9

    .line 352
    goto/16 :goto_1d

    .line 353
    .line 354
    :pswitch_b
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v4

    .line 358
    if-eqz v4, :cond_17

    .line 359
    .line 360
    goto/16 :goto_8

    .line 361
    .line 362
    :pswitch_c
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v4

    .line 366
    if-eqz v4, :cond_17

    .line 367
    .line 368
    goto/16 :goto_7

    .line 369
    .line 370
    :pswitch_d
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v4

    .line 374
    if-eqz v4, :cond_17

    .line 375
    .line 376
    shl-int/lit8 v4, v12, 0x3

    .line 377
    .line 378
    invoke-static {v13, v14, v5}, Lׅ/lw2;->K(JLjava/lang/Object;)I

    .line 379
    .line 380
    .line 381
    move-result v8

    .line 382
    int-to-long v10, v8

    .line 383
    invoke-static {v4}, Lׅ/pv2;->f(I)I

    .line 384
    .line 385
    .line 386
    move-result v4

    .line 387
    invoke-static {v10, v11}, Lׅ/pv2;->Р(J)I

    .line 388
    .line 389
    .line 390
    move-result v8

    .line 391
    goto/16 :goto_5

    .line 392
    .line 393
    :pswitch_e
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v4

    .line 397
    if-eqz v4, :cond_17

    .line 398
    .line 399
    shl-int/lit8 v4, v12, 0x3

    .line 400
    .line 401
    invoke-static {v13, v14, v5}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 402
    .line 403
    .line 404
    move-result-wide v10

    .line 405
    invoke-static {v4}, Lׅ/pv2;->f(I)I

    .line 406
    .line 407
    .line 408
    move-result v4

    .line 409
    invoke-static {v10, v11}, Lׅ/pv2;->Р(J)I

    .line 410
    .line 411
    .line 412
    move-result v8

    .line 413
    goto/16 :goto_5

    .line 414
    .line 415
    :pswitch_f
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v4

    .line 419
    if-eqz v4, :cond_17

    .line 420
    .line 421
    shl-int/lit8 v4, v12, 0x3

    .line 422
    .line 423
    invoke-static {v13, v14, v5}, Lׅ/lw2;->Р(JLjava/lang/Object;)J

    .line 424
    .line 425
    .line 426
    move-result-wide v10

    .line 427
    invoke-static {v4}, Lׅ/pv2;->f(I)I

    .line 428
    .line 429
    .line 430
    move-result v4

    .line 431
    invoke-static {v10, v11}, Lׅ/pv2;->Р(J)I

    .line 432
    .line 433
    .line 434
    move-result v8

    .line 435
    goto/16 :goto_5

    .line 436
    .line 437
    :pswitch_10
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result v4

    .line 441
    if-eqz v4, :cond_17

    .line 442
    .line 443
    goto/16 :goto_8

    .line 444
    .line 445
    :pswitch_11
    invoke-virtual {v0, v12, v1, v5}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v4

    .line 449
    if-eqz v4, :cond_17

    .line 450
    .line 451
    goto/16 :goto_7

    .line 452
    .line 453
    :pswitch_12
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v2

    .line 457
    div-int/lit8 v1, v1, 0x3

    .line 458
    .line 459
    iget-object v3, v0, Lׅ/lw2;->B:[Ljava/lang/Object;

    .line 460
    .line 461
    add-int/2addr v1, v1

    .line 462
    aget-object v1, v3, v1

    .line 463
    .line 464
    if-nez v2, :cond_5

    .line 465
    .line 466
    invoke-static {v1}, Lׅ/fw1;->A(Ljava/lang/Object;)Ljava/lang/ClassCastException;

    .line 467
    .line 468
    .line 469
    move-result-object v1

    .line 470
    throw v1

    .line 471
    :cond_5
    new-instance v1, Ljava/lang/ClassCastException;

    .line 472
    .line 473
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 474
    .line 475
    .line 476
    throw v1

    .line 477
    :pswitch_13
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v4

    .line 481
    check-cast v4, Ljava/util/List;

    .line 482
    .line 483
    invoke-virtual {v0, v1}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 484
    .line 485
    .line 486
    move-result-object v8

    .line 487
    sget-object v10, Lׅ/sw2;->В:Lׅ/cc0;

    .line 488
    .line 489
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 490
    .line 491
    .line 492
    move-result v10

    .line 493
    if-nez v10, :cond_6

    .line 494
    .line 495
    const/4 v13, 0x0

    .line 496
    goto :goto_c

    .line 497
    :cond_6
    const/4 v11, 0x0

    .line 498
    const/4 v13, 0x0

    .line 499
    :goto_b
    if-ge v11, v10, :cond_7

    .line 500
    .line 501
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v14

    .line 505
    check-cast v14, Lׅ/kv2;

    .line 506
    .line 507
    shl-int/lit8 v15, v12, 0x3

    .line 508
    .line 509
    invoke-static {v15}, Lׅ/pv2;->f(I)I

    .line 510
    .line 511
    .line 512
    move-result v15

    .line 513
    add-int/2addr v15, v15

    .line 514
    invoke-virtual {v14, v8}, Lׅ/kv2;->В(Lׅ/rw2;)I

    .line 515
    .line 516
    .line 517
    move-result v14

    .line 518
    add-int/2addr v14, v15

    .line 519
    add-int/2addr v13, v14

    .line 520
    add-int/lit8 v11, v11, 0x1

    .line 521
    .line 522
    goto :goto_b

    .line 523
    :cond_7
    :goto_c
    add-int/2addr v9, v13

    .line 524
    goto/16 :goto_1d

    .line 525
    .line 526
    :pswitch_14
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v4

    .line 530
    check-cast v4, Ljava/util/List;

    .line 531
    .line 532
    invoke-static {v4}, Lׅ/sw2;->К(Ljava/util/List;)I

    .line 533
    .line 534
    .line 535
    move-result v4

    .line 536
    if-lez v4, :cond_17

    .line 537
    .line 538
    shl-int/lit8 v8, v12, 0x3

    .line 539
    .line 540
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 541
    .line 542
    .line 543
    move-result v8

    .line 544
    :goto_d
    invoke-static {v4, v8, v4, v9}, Lׅ/su0;->g(IIII)I

    .line 545
    .line 546
    .line 547
    move-result v9

    .line 548
    goto/16 :goto_1d

    .line 549
    .line 550
    :pswitch_15
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object v4

    .line 554
    check-cast v4, Ljava/util/List;

    .line 555
    .line 556
    invoke-static {v4}, Lׅ/sw2;->у(Ljava/util/List;)I

    .line 557
    .line 558
    .line 559
    move-result v4

    .line 560
    if-lez v4, :cond_17

    .line 561
    .line 562
    shl-int/lit8 v8, v12, 0x3

    .line 563
    .line 564
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 565
    .line 566
    .line 567
    move-result v8

    .line 568
    goto :goto_d

    .line 569
    :pswitch_16
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v4

    .line 573
    check-cast v4, Ljava/util/List;

    .line 574
    .line 575
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 576
    .line 577
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 578
    .line 579
    .line 580
    move-result v4

    .line 581
    mul-int/lit8 v4, v4, 0x8

    .line 582
    .line 583
    if-lez v4, :cond_17

    .line 584
    .line 585
    shl-int/lit8 v8, v12, 0x3

    .line 586
    .line 587
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 588
    .line 589
    .line 590
    move-result v8

    .line 591
    goto :goto_d

    .line 592
    :pswitch_17
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v4

    .line 596
    check-cast v4, Ljava/util/List;

    .line 597
    .line 598
    sget-object v10, Lׅ/sw2;->В:Lׅ/cc0;

    .line 599
    .line 600
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 601
    .line 602
    .line 603
    move-result v4

    .line 604
    mul-int/lit8 v4, v4, 0x4

    .line 605
    .line 606
    if-lez v4, :cond_17

    .line 607
    .line 608
    shl-int/lit8 v8, v12, 0x3

    .line 609
    .line 610
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 611
    .line 612
    .line 613
    move-result v8

    .line 614
    goto :goto_d

    .line 615
    :pswitch_18
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 616
    .line 617
    .line 618
    move-result-object v4

    .line 619
    check-cast v4, Ljava/util/List;

    .line 620
    .line 621
    invoke-static {v4}, Lׅ/sw2;->х(Ljava/util/List;)I

    .line 622
    .line 623
    .line 624
    move-result v4

    .line 625
    if-lez v4, :cond_17

    .line 626
    .line 627
    shl-int/lit8 v8, v12, 0x3

    .line 628
    .line 629
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 630
    .line 631
    .line 632
    move-result v8

    .line 633
    goto :goto_d

    .line 634
    :pswitch_19
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v4

    .line 638
    check-cast v4, Ljava/util/List;

    .line 639
    .line 640
    invoke-static {v4}, Lׅ/sw2;->K(Ljava/util/List;)I

    .line 641
    .line 642
    .line 643
    move-result v4

    .line 644
    if-lez v4, :cond_17

    .line 645
    .line 646
    shl-int/lit8 v8, v12, 0x3

    .line 647
    .line 648
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 649
    .line 650
    .line 651
    move-result v8

    .line 652
    goto :goto_d

    .line 653
    :pswitch_1a
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 654
    .line 655
    .line 656
    move-result-object v4

    .line 657
    check-cast v4, Ljava/util/List;

    .line 658
    .line 659
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 660
    .line 661
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 662
    .line 663
    .line 664
    move-result v4

    .line 665
    if-lez v4, :cond_17

    .line 666
    .line 667
    shl-int/lit8 v8, v12, 0x3

    .line 668
    .line 669
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 670
    .line 671
    .line 672
    move-result v8

    .line 673
    goto/16 :goto_d

    .line 674
    .line 675
    :pswitch_1b
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v4

    .line 679
    check-cast v4, Ljava/util/List;

    .line 680
    .line 681
    sget-object v10, Lׅ/sw2;->В:Lׅ/cc0;

    .line 682
    .line 683
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 684
    .line 685
    .line 686
    move-result v4

    .line 687
    mul-int/lit8 v4, v4, 0x4

    .line 688
    .line 689
    if-lez v4, :cond_17

    .line 690
    .line 691
    shl-int/lit8 v8, v12, 0x3

    .line 692
    .line 693
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 694
    .line 695
    .line 696
    move-result v8

    .line 697
    goto/16 :goto_d

    .line 698
    .line 699
    :pswitch_1c
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 700
    .line 701
    .line 702
    move-result-object v4

    .line 703
    check-cast v4, Ljava/util/List;

    .line 704
    .line 705
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 706
    .line 707
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 708
    .line 709
    .line 710
    move-result v4

    .line 711
    mul-int/lit8 v4, v4, 0x8

    .line 712
    .line 713
    if-lez v4, :cond_17

    .line 714
    .line 715
    shl-int/lit8 v8, v12, 0x3

    .line 716
    .line 717
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 718
    .line 719
    .line 720
    move-result v8

    .line 721
    goto/16 :goto_d

    .line 722
    .line 723
    :pswitch_1d
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v4

    .line 727
    check-cast v4, Ljava/util/List;

    .line 728
    .line 729
    invoke-static {v4}, Lׅ/sw2;->x(Ljava/util/List;)I

    .line 730
    .line 731
    .line 732
    move-result v4

    .line 733
    if-lez v4, :cond_17

    .line 734
    .line 735
    shl-int/lit8 v8, v12, 0x3

    .line 736
    .line 737
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 738
    .line 739
    .line 740
    move-result v8

    .line 741
    goto/16 :goto_d

    .line 742
    .line 743
    :pswitch_1e
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 744
    .line 745
    .line 746
    move-result-object v4

    .line 747
    check-cast v4, Ljava/util/List;

    .line 748
    .line 749
    invoke-static {v4}, Lׅ/sw2;->Н(Ljava/util/List;)I

    .line 750
    .line 751
    .line 752
    move-result v4

    .line 753
    if-lez v4, :cond_17

    .line 754
    .line 755
    shl-int/lit8 v8, v12, 0x3

    .line 756
    .line 757
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 758
    .line 759
    .line 760
    move-result v8

    .line 761
    goto/16 :goto_d

    .line 762
    .line 763
    :pswitch_1f
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 764
    .line 765
    .line 766
    move-result-object v4

    .line 767
    check-cast v4, Ljava/util/List;

    .line 768
    .line 769
    invoke-static {v4}, Lׅ/sw2;->y(Ljava/util/List;)I

    .line 770
    .line 771
    .line 772
    move-result v4

    .line 773
    if-lez v4, :cond_17

    .line 774
    .line 775
    shl-int/lit8 v8, v12, 0x3

    .line 776
    .line 777
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 778
    .line 779
    .line 780
    move-result v8

    .line 781
    goto/16 :goto_d

    .line 782
    .line 783
    :pswitch_20
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v4

    .line 787
    check-cast v4, Ljava/util/List;

    .line 788
    .line 789
    sget-object v10, Lׅ/sw2;->В:Lׅ/cc0;

    .line 790
    .line 791
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 792
    .line 793
    .line 794
    move-result v4

    .line 795
    mul-int/lit8 v4, v4, 0x4

    .line 796
    .line 797
    if-lez v4, :cond_17

    .line 798
    .line 799
    shl-int/lit8 v8, v12, 0x3

    .line 800
    .line 801
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 802
    .line 803
    .line 804
    move-result v8

    .line 805
    goto/16 :goto_d

    .line 806
    .line 807
    :pswitch_21
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 808
    .line 809
    .line 810
    move-result-object v4

    .line 811
    check-cast v4, Ljava/util/List;

    .line 812
    .line 813
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 814
    .line 815
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 816
    .line 817
    .line 818
    move-result v4

    .line 819
    mul-int/lit8 v4, v4, 0x8

    .line 820
    .line 821
    if-lez v4, :cond_17

    .line 822
    .line 823
    shl-int/lit8 v8, v12, 0x3

    .line 824
    .line 825
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 826
    .line 827
    .line 828
    move-result v8

    .line 829
    goto/16 :goto_d

    .line 830
    .line 831
    :pswitch_22
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 832
    .line 833
    .line 834
    move-result-object v4

    .line 835
    check-cast v4, Ljava/util/List;

    .line 836
    .line 837
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 838
    .line 839
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 840
    .line 841
    .line 842
    move-result v8

    .line 843
    if-nez v8, :cond_8

    .line 844
    .line 845
    :goto_e
    const/4 v10, 0x0

    .line 846
    goto :goto_10

    .line 847
    :cond_8
    shl-int/lit8 v10, v12, 0x3

    .line 848
    .line 849
    invoke-static {v4}, Lׅ/sw2;->К(Ljava/util/List;)I

    .line 850
    .line 851
    .line 852
    move-result v4

    .line 853
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 854
    .line 855
    .line 856
    move-result v10

    .line 857
    :goto_f
    mul-int v10, v10, v8

    .line 858
    .line 859
    add-int/2addr v10, v4

    .line 860
    :cond_9
    :goto_10
    add-int/2addr v9, v10

    .line 861
    goto/16 :goto_1d

    .line 862
    .line 863
    :pswitch_23
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 864
    .line 865
    .line 866
    move-result-object v4

    .line 867
    check-cast v4, Ljava/util/List;

    .line 868
    .line 869
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 870
    .line 871
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 872
    .line 873
    .line 874
    move-result v8

    .line 875
    if-nez v8, :cond_a

    .line 876
    .line 877
    goto :goto_e

    .line 878
    :cond_a
    shl-int/lit8 v10, v12, 0x3

    .line 879
    .line 880
    invoke-static {v4}, Lׅ/sw2;->у(Ljava/util/List;)I

    .line 881
    .line 882
    .line 883
    move-result v4

    .line 884
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 885
    .line 886
    .line 887
    move-result v10

    .line 888
    goto :goto_f

    .line 889
    :pswitch_24
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 890
    .line 891
    .line 892
    move-result-object v4

    .line 893
    check-cast v4, Ljava/util/List;

    .line 894
    .line 895
    invoke-static {v12, v4}, Lׅ/sw2;->X(ILjava/util/List;)I

    .line 896
    .line 897
    .line 898
    move-result v4

    .line 899
    goto/16 :goto_4

    .line 900
    .line 901
    :pswitch_25
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 902
    .line 903
    .line 904
    move-result-object v4

    .line 905
    check-cast v4, Ljava/util/List;

    .line 906
    .line 907
    invoke-static {v12, v4}, Lׅ/sw2;->Х(ILjava/util/List;)I

    .line 908
    .line 909
    .line 910
    move-result v4

    .line 911
    goto/16 :goto_4

    .line 912
    .line 913
    :pswitch_26
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 914
    .line 915
    .line 916
    move-result-object v4

    .line 917
    check-cast v4, Ljava/util/List;

    .line 918
    .line 919
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 920
    .line 921
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 922
    .line 923
    .line 924
    move-result v8

    .line 925
    if-nez v8, :cond_b

    .line 926
    .line 927
    goto :goto_e

    .line 928
    :cond_b
    shl-int/lit8 v10, v12, 0x3

    .line 929
    .line 930
    invoke-static {v4}, Lׅ/sw2;->х(Ljava/util/List;)I

    .line 931
    .line 932
    .line 933
    move-result v4

    .line 934
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 935
    .line 936
    .line 937
    move-result v10

    .line 938
    goto :goto_f

    .line 939
    :pswitch_27
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 940
    .line 941
    .line 942
    move-result-object v4

    .line 943
    check-cast v4, Ljava/util/List;

    .line 944
    .line 945
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 946
    .line 947
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 948
    .line 949
    .line 950
    move-result v8

    .line 951
    if-nez v8, :cond_c

    .line 952
    .line 953
    goto :goto_e

    .line 954
    :cond_c
    shl-int/lit8 v10, v12, 0x3

    .line 955
    .line 956
    invoke-static {v4}, Lׅ/sw2;->K(Ljava/util/List;)I

    .line 957
    .line 958
    .line 959
    move-result v4

    .line 960
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 961
    .line 962
    .line 963
    move-result v10

    .line 964
    goto :goto_f

    .line 965
    :pswitch_28
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 966
    .line 967
    .line 968
    move-result-object v4

    .line 969
    check-cast v4, Ljava/util/List;

    .line 970
    .line 971
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 972
    .line 973
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 974
    .line 975
    .line 976
    move-result v8

    .line 977
    if-nez v8, :cond_d

    .line 978
    .line 979
    goto/16 :goto_e

    .line 980
    .line 981
    :cond_d
    shl-int/lit8 v10, v12, 0x3

    .line 982
    .line 983
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 984
    .line 985
    .line 986
    move-result v10

    .line 987
    mul-int v10, v10, v8

    .line 988
    .line 989
    const/4 v8, 0x0

    .line 990
    :goto_11
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 991
    .line 992
    .line 993
    move-result v11

    .line 994
    if-ge v8, v11, :cond_9

    .line 995
    .line 996
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 997
    .line 998
    .line 999
    move-result-object v11

    .line 1000
    check-cast v11, Lׅ/ov2;

    .line 1001
    .line 1002
    invoke-virtual {v11}, Lׅ/ov2;->A()I

    .line 1003
    .line 1004
    .line 1005
    move-result v11

    .line 1006
    invoke-static {v11, v11, v10}, Lׅ/su0;->f(III)I

    .line 1007
    .line 1008
    .line 1009
    move-result v10

    .line 1010
    add-int/lit8 v8, v8, 0x1

    .line 1011
    .line 1012
    goto :goto_11

    .line 1013
    :pswitch_29
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v4

    .line 1017
    check-cast v4, Ljava/util/List;

    .line 1018
    .line 1019
    invoke-virtual {v0, v1}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v8

    .line 1023
    sget-object v10, Lׅ/sw2;->В:Lׅ/cc0;

    .line 1024
    .line 1025
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1026
    .line 1027
    .line 1028
    move-result v10

    .line 1029
    if-nez v10, :cond_e

    .line 1030
    .line 1031
    const/4 v11, 0x0

    .line 1032
    goto :goto_13

    .line 1033
    :cond_e
    shl-int/lit8 v11, v12, 0x3

    .line 1034
    .line 1035
    invoke-static {v11}, Lׅ/pv2;->f(I)I

    .line 1036
    .line 1037
    .line 1038
    move-result v11

    .line 1039
    mul-int v11, v11, v10

    .line 1040
    .line 1041
    const/4 v12, 0x0

    .line 1042
    :goto_12
    if-ge v12, v10, :cond_f

    .line 1043
    .line 1044
    invoke-interface {v4, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v13

    .line 1048
    check-cast v13, Lׅ/kv2;

    .line 1049
    .line 1050
    invoke-virtual {v13, v8}, Lׅ/kv2;->В(Lׅ/rw2;)I

    .line 1051
    .line 1052
    .line 1053
    move-result v13

    .line 1054
    invoke-static {v13, v13, v11}, Lׅ/su0;->f(III)I

    .line 1055
    .line 1056
    .line 1057
    move-result v11

    .line 1058
    add-int/lit8 v12, v12, 0x1

    .line 1059
    .line 1060
    goto :goto_12

    .line 1061
    :cond_f
    :goto_13
    add-int/2addr v9, v11

    .line 1062
    goto/16 :goto_1d

    .line 1063
    .line 1064
    :pswitch_2a
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v4

    .line 1068
    check-cast v4, Ljava/util/List;

    .line 1069
    .line 1070
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 1071
    .line 1072
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1073
    .line 1074
    .line 1075
    move-result v8

    .line 1076
    if-nez v8, :cond_10

    .line 1077
    .line 1078
    goto/16 :goto_e

    .line 1079
    .line 1080
    :cond_10
    shl-int/lit8 v10, v12, 0x3

    .line 1081
    .line 1082
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 1083
    .line 1084
    .line 1085
    move-result v10

    .line 1086
    mul-int v10, v10, v8

    .line 1087
    .line 1088
    const/4 v11, 0x0

    .line 1089
    :goto_14
    if-ge v11, v8, :cond_9

    .line 1090
    .line 1091
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v12

    .line 1095
    instance-of v13, v12, Lׅ/ov2;

    .line 1096
    .line 1097
    if-eqz v13, :cond_11

    .line 1098
    .line 1099
    check-cast v12, Lׅ/ov2;

    .line 1100
    .line 1101
    invoke-virtual {v12}, Lׅ/ov2;->A()I

    .line 1102
    .line 1103
    .line 1104
    move-result v12

    .line 1105
    invoke-static {v12, v12, v10}, Lׅ/su0;->f(III)I

    .line 1106
    .line 1107
    .line 1108
    move-result v10

    .line 1109
    goto :goto_15

    .line 1110
    :cond_11
    check-cast v12, Ljava/lang/String;

    .line 1111
    .line 1112
    invoke-static {v12}, Lׅ/pv2;->e(Ljava/lang/String;)I

    .line 1113
    .line 1114
    .line 1115
    move-result v12

    .line 1116
    add-int/2addr v12, v10

    .line 1117
    move v10, v12

    .line 1118
    :goto_15
    add-int/lit8 v11, v11, 0x1

    .line 1119
    .line 1120
    goto :goto_14

    .line 1121
    :pswitch_2b
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1122
    .line 1123
    .line 1124
    move-result-object v4

    .line 1125
    check-cast v4, Ljava/util/List;

    .line 1126
    .line 1127
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 1128
    .line 1129
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1130
    .line 1131
    .line 1132
    move-result v4

    .line 1133
    if-nez v4, :cond_12

    .line 1134
    .line 1135
    :goto_16
    const/4 v8, 0x0

    .line 1136
    goto :goto_17

    .line 1137
    :cond_12
    shl-int/lit8 v8, v12, 0x3

    .line 1138
    .line 1139
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 1140
    .line 1141
    .line 1142
    move-result v8

    .line 1143
    add-int/2addr v8, v15

    .line 1144
    mul-int v8, v8, v4

    .line 1145
    .line 1146
    :goto_17
    add-int/2addr v9, v8

    .line 1147
    goto/16 :goto_1d

    .line 1148
    .line 1149
    :pswitch_2c
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v4

    .line 1153
    check-cast v4, Ljava/util/List;

    .line 1154
    .line 1155
    invoke-static {v12, v4}, Lׅ/sw2;->Х(ILjava/util/List;)I

    .line 1156
    .line 1157
    .line 1158
    move-result v4

    .line 1159
    goto/16 :goto_4

    .line 1160
    .line 1161
    :pswitch_2d
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v4

    .line 1165
    check-cast v4, Ljava/util/List;

    .line 1166
    .line 1167
    invoke-static {v12, v4}, Lׅ/sw2;->X(ILjava/util/List;)I

    .line 1168
    .line 1169
    .line 1170
    move-result v4

    .line 1171
    goto/16 :goto_4

    .line 1172
    .line 1173
    :pswitch_2e
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1174
    .line 1175
    .line 1176
    move-result-object v4

    .line 1177
    check-cast v4, Ljava/util/List;

    .line 1178
    .line 1179
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 1180
    .line 1181
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1182
    .line 1183
    .line 1184
    move-result v8

    .line 1185
    if-nez v8, :cond_13

    .line 1186
    .line 1187
    goto/16 :goto_e

    .line 1188
    .line 1189
    :cond_13
    shl-int/lit8 v10, v12, 0x3

    .line 1190
    .line 1191
    invoke-static {v4}, Lׅ/sw2;->x(Ljava/util/List;)I

    .line 1192
    .line 1193
    .line 1194
    move-result v4

    .line 1195
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 1196
    .line 1197
    .line 1198
    move-result v10

    .line 1199
    goto/16 :goto_f

    .line 1200
    .line 1201
    :pswitch_2f
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v4

    .line 1205
    check-cast v4, Ljava/util/List;

    .line 1206
    .line 1207
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 1208
    .line 1209
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1210
    .line 1211
    .line 1212
    move-result v8

    .line 1213
    if-nez v8, :cond_14

    .line 1214
    .line 1215
    goto/16 :goto_e

    .line 1216
    .line 1217
    :cond_14
    shl-int/lit8 v10, v12, 0x3

    .line 1218
    .line 1219
    invoke-static {v4}, Lׅ/sw2;->Н(Ljava/util/List;)I

    .line 1220
    .line 1221
    .line 1222
    move-result v4

    .line 1223
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 1224
    .line 1225
    .line 1226
    move-result v10

    .line 1227
    goto/16 :goto_f

    .line 1228
    .line 1229
    :pswitch_30
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v4

    .line 1233
    check-cast v4, Ljava/util/List;

    .line 1234
    .line 1235
    sget-object v8, Lׅ/sw2;->В:Lׅ/cc0;

    .line 1236
    .line 1237
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1238
    .line 1239
    .line 1240
    move-result v8

    .line 1241
    if-nez v8, :cond_15

    .line 1242
    .line 1243
    goto :goto_16

    .line 1244
    :cond_15
    shl-int/lit8 v8, v12, 0x3

    .line 1245
    .line 1246
    invoke-static {v4}, Lׅ/sw2;->y(Ljava/util/List;)I

    .line 1247
    .line 1248
    .line 1249
    move-result v10

    .line 1250
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1251
    .line 1252
    .line 1253
    move-result v4

    .line 1254
    invoke-static {v8}, Lׅ/pv2;->f(I)I

    .line 1255
    .line 1256
    .line 1257
    move-result v8

    .line 1258
    mul-int v8, v8, v4

    .line 1259
    .line 1260
    add-int/2addr v8, v10

    .line 1261
    goto :goto_17

    .line 1262
    :pswitch_31
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v4

    .line 1266
    check-cast v4, Ljava/util/List;

    .line 1267
    .line 1268
    invoke-static {v12, v4}, Lׅ/sw2;->Х(ILjava/util/List;)I

    .line 1269
    .line 1270
    .line 1271
    move-result v4

    .line 1272
    goto/16 :goto_4

    .line 1273
    .line 1274
    :pswitch_32
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v4

    .line 1278
    check-cast v4, Ljava/util/List;

    .line 1279
    .line 1280
    invoke-static {v12, v4}, Lׅ/sw2;->X(ILjava/util/List;)I

    .line 1281
    .line 1282
    .line 1283
    move-result v4

    .line 1284
    goto/16 :goto_4

    .line 1285
    .line 1286
    :pswitch_33
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1287
    .line 1288
    .line 1289
    move-result v4

    .line 1290
    if-eqz v4, :cond_17

    .line 1291
    .line 1292
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1293
    .line 1294
    .line 1295
    move-result-object v4

    .line 1296
    check-cast v4, Lׅ/kv2;

    .line 1297
    .line 1298
    invoke-virtual {v0, v1}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v8

    .line 1302
    shl-int/lit8 v10, v12, 0x3

    .line 1303
    .line 1304
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 1305
    .line 1306
    .line 1307
    move-result v10

    .line 1308
    add-int/2addr v10, v10

    .line 1309
    invoke-virtual {v4, v8}, Lׅ/kv2;->В(Lׅ/rw2;)I

    .line 1310
    .line 1311
    .line 1312
    move-result v4

    .line 1313
    goto/16 :goto_3

    .line 1314
    .line 1315
    :pswitch_34
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1316
    .line 1317
    .line 1318
    move-result v4

    .line 1319
    if-eqz v4, :cond_17

    .line 1320
    .line 1321
    shl-int/lit8 v0, v12, 0x3

    .line 1322
    .line 1323
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1324
    .line 1325
    .line 1326
    move-result-wide v10

    .line 1327
    add-long v12, v10, v10

    .line 1328
    .line 1329
    shr-long v10, v10, v16

    .line 1330
    .line 1331
    invoke-static {v0}, Lׅ/pv2;->f(I)I

    .line 1332
    .line 1333
    .line 1334
    move-result v0

    .line 1335
    xor-long/2addr v10, v12

    .line 1336
    invoke-static {v10, v11}, Lׅ/pv2;->Р(J)I

    .line 1337
    .line 1338
    .line 1339
    move-result v4

    .line 1340
    :goto_18
    add-int/2addr v4, v0

    .line 1341
    goto/16 :goto_4

    .line 1342
    .line 1343
    :pswitch_35
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1344
    .line 1345
    .line 1346
    move-result v4

    .line 1347
    if-eqz v4, :cond_17

    .line 1348
    .line 1349
    shl-int/lit8 v0, v12, 0x3

    .line 1350
    .line 1351
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1352
    .line 1353
    .line 1354
    move-result v4

    .line 1355
    add-int v8, v4, v4

    .line 1356
    .line 1357
    shr-int/lit8 v4, v4, 0x1f

    .line 1358
    .line 1359
    invoke-static {v0}, Lׅ/pv2;->f(I)I

    .line 1360
    .line 1361
    .line 1362
    move-result v0

    .line 1363
    xor-int/2addr v4, v8

    .line 1364
    :goto_19
    invoke-static {v4, v0, v9}, Lׅ/su0;->f(III)I

    .line 1365
    .line 1366
    .line 1367
    move-result v9

    .line 1368
    goto/16 :goto_1d

    .line 1369
    .line 1370
    :pswitch_36
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1371
    .line 1372
    .line 1373
    move-result v4

    .line 1374
    if-eqz v4, :cond_17

    .line 1375
    .line 1376
    :goto_1a
    shl-int/lit8 v0, v12, 0x3

    .line 1377
    .line 1378
    invoke-static {v0, v10, v9}, Lׅ/su0;->f(III)I

    .line 1379
    .line 1380
    .line 1381
    move-result v9

    .line 1382
    goto/16 :goto_1d

    .line 1383
    .line 1384
    :pswitch_37
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1385
    .line 1386
    .line 1387
    move-result v4

    .line 1388
    if-eqz v4, :cond_17

    .line 1389
    .line 1390
    :goto_1b
    shl-int/lit8 v0, v12, 0x3

    .line 1391
    .line 1392
    invoke-static {v0, v8, v9}, Lׅ/su0;->f(III)I

    .line 1393
    .line 1394
    .line 1395
    move-result v9

    .line 1396
    goto/16 :goto_1d

    .line 1397
    .line 1398
    :pswitch_38
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1399
    .line 1400
    .line 1401
    move-result v4

    .line 1402
    if-eqz v4, :cond_17

    .line 1403
    .line 1404
    shl-int/lit8 v0, v12, 0x3

    .line 1405
    .line 1406
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1407
    .line 1408
    .line 1409
    move-result v4

    .line 1410
    int-to-long v10, v4

    .line 1411
    invoke-static {v0}, Lׅ/pv2;->f(I)I

    .line 1412
    .line 1413
    .line 1414
    move-result v0

    .line 1415
    invoke-static {v10, v11}, Lׅ/pv2;->Р(J)I

    .line 1416
    .line 1417
    .line 1418
    move-result v4

    .line 1419
    goto :goto_18

    .line 1420
    :pswitch_39
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1421
    .line 1422
    .line 1423
    move-result v4

    .line 1424
    if-eqz v4, :cond_17

    .line 1425
    .line 1426
    shl-int/lit8 v0, v12, 0x3

    .line 1427
    .line 1428
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1429
    .line 1430
    .line 1431
    move-result v4

    .line 1432
    invoke-static {v0}, Lׅ/pv2;->f(I)I

    .line 1433
    .line 1434
    .line 1435
    move-result v0

    .line 1436
    goto :goto_19

    .line 1437
    :pswitch_3a
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1438
    .line 1439
    .line 1440
    move-result v4

    .line 1441
    if-eqz v4, :cond_17

    .line 1442
    .line 1443
    shl-int/lit8 v0, v12, 0x3

    .line 1444
    .line 1445
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v4

    .line 1449
    check-cast v4, Lׅ/ov2;

    .line 1450
    .line 1451
    invoke-static {v0}, Lׅ/pv2;->f(I)I

    .line 1452
    .line 1453
    .line 1454
    move-result v0

    .line 1455
    invoke-virtual {v4}, Lׅ/ov2;->A()I

    .line 1456
    .line 1457
    .line 1458
    move-result v4

    .line 1459
    :goto_1c
    invoke-static {v4, v4, v0, v9}, Lׅ/su0;->g(IIII)I

    .line 1460
    .line 1461
    .line 1462
    move-result v9

    .line 1463
    goto/16 :goto_1d

    .line 1464
    .line 1465
    :pswitch_3b
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1466
    .line 1467
    .line 1468
    move-result v4

    .line 1469
    if-eqz v4, :cond_17

    .line 1470
    .line 1471
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1472
    .line 1473
    .line 1474
    move-result-object v4

    .line 1475
    invoke-virtual {v0, v1}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v8

    .line 1479
    sget-object v10, Lׅ/sw2;->В:Lׅ/cc0;

    .line 1480
    .line 1481
    shl-int/lit8 v10, v12, 0x3

    .line 1482
    .line 1483
    check-cast v4, Lׅ/kv2;

    .line 1484
    .line 1485
    invoke-static {v10}, Lׅ/pv2;->f(I)I

    .line 1486
    .line 1487
    .line 1488
    move-result v10

    .line 1489
    invoke-virtual {v4, v8}, Lׅ/kv2;->В(Lׅ/rw2;)I

    .line 1490
    .line 1491
    .line 1492
    move-result v4

    .line 1493
    goto/16 :goto_a

    .line 1494
    .line 1495
    :pswitch_3c
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1496
    .line 1497
    .line 1498
    move-result v4

    .line 1499
    if-eqz v4, :cond_17

    .line 1500
    .line 1501
    shl-int/lit8 v0, v12, 0x3

    .line 1502
    .line 1503
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1504
    .line 1505
    .line 1506
    move-result-object v4

    .line 1507
    instance-of v8, v4, Lׅ/ov2;

    .line 1508
    .line 1509
    if-eqz v8, :cond_16

    .line 1510
    .line 1511
    check-cast v4, Lׅ/ov2;

    .line 1512
    .line 1513
    invoke-static {v0}, Lׅ/pv2;->f(I)I

    .line 1514
    .line 1515
    .line 1516
    move-result v0

    .line 1517
    invoke-virtual {v4}, Lׅ/ov2;->A()I

    .line 1518
    .line 1519
    .line 1520
    move-result v4

    .line 1521
    goto :goto_1c

    .line 1522
    :cond_16
    check-cast v4, Ljava/lang/String;

    .line 1523
    .line 1524
    invoke-static {v0}, Lׅ/pv2;->f(I)I

    .line 1525
    .line 1526
    .line 1527
    move-result v0

    .line 1528
    invoke-static {v4}, Lׅ/pv2;->e(Ljava/lang/String;)I

    .line 1529
    .line 1530
    .line 1531
    move-result v4

    .line 1532
    goto/16 :goto_18

    .line 1533
    .line 1534
    :pswitch_3d
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1535
    .line 1536
    .line 1537
    move-result v4

    .line 1538
    if-eqz v4, :cond_17

    .line 1539
    .line 1540
    shl-int/lit8 v0, v12, 0x3

    .line 1541
    .line 1542
    invoke-static {v0, v15, v9}, Lׅ/su0;->f(III)I

    .line 1543
    .line 1544
    .line 1545
    move-result v9

    .line 1546
    goto :goto_1d

    .line 1547
    :pswitch_3e
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1548
    .line 1549
    .line 1550
    move-result v4

    .line 1551
    if-eqz v4, :cond_17

    .line 1552
    .line 1553
    goto/16 :goto_1b

    .line 1554
    .line 1555
    :pswitch_3f
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1556
    .line 1557
    .line 1558
    move-result v4

    .line 1559
    if-eqz v4, :cond_17

    .line 1560
    .line 1561
    goto/16 :goto_1a

    .line 1562
    .line 1563
    :pswitch_40
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1564
    .line 1565
    .line 1566
    move-result v4

    .line 1567
    if-eqz v4, :cond_17

    .line 1568
    .line 1569
    shl-int/lit8 v0, v12, 0x3

    .line 1570
    .line 1571
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1572
    .line 1573
    .line 1574
    move-result v4

    .line 1575
    int-to-long v10, v4

    .line 1576
    invoke-static {v0}, Lׅ/pv2;->f(I)I

    .line 1577
    .line 1578
    .line 1579
    move-result v0

    .line 1580
    invoke-static {v10, v11}, Lׅ/pv2;->Р(J)I

    .line 1581
    .line 1582
    .line 1583
    move-result v4

    .line 1584
    goto/16 :goto_18

    .line 1585
    .line 1586
    :pswitch_41
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1587
    .line 1588
    .line 1589
    move-result v4

    .line 1590
    if-eqz v4, :cond_17

    .line 1591
    .line 1592
    shl-int/lit8 v0, v12, 0x3

    .line 1593
    .line 1594
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1595
    .line 1596
    .line 1597
    move-result-wide v10

    .line 1598
    invoke-static {v0}, Lׅ/pv2;->f(I)I

    .line 1599
    .line 1600
    .line 1601
    move-result v0

    .line 1602
    invoke-static {v10, v11}, Lׅ/pv2;->Р(J)I

    .line 1603
    .line 1604
    .line 1605
    move-result v4

    .line 1606
    goto/16 :goto_18

    .line 1607
    .line 1608
    :pswitch_42
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1609
    .line 1610
    .line 1611
    move-result v4

    .line 1612
    if-eqz v4, :cond_17

    .line 1613
    .line 1614
    shl-int/lit8 v0, v12, 0x3

    .line 1615
    .line 1616
    invoke-virtual {v6, v5, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1617
    .line 1618
    .line 1619
    move-result-wide v10

    .line 1620
    invoke-static {v0}, Lׅ/pv2;->f(I)I

    .line 1621
    .line 1622
    .line 1623
    move-result v0

    .line 1624
    invoke-static {v10, v11}, Lׅ/pv2;->Р(J)I

    .line 1625
    .line 1626
    .line 1627
    move-result v4

    .line 1628
    goto/16 :goto_18

    .line 1629
    .line 1630
    :pswitch_43
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1631
    .line 1632
    .line 1633
    move-result v4

    .line 1634
    if-eqz v4, :cond_17

    .line 1635
    .line 1636
    goto/16 :goto_1b

    .line 1637
    .line 1638
    :pswitch_44
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 1639
    .line 1640
    .line 1641
    move-result v4

    .line 1642
    if-eqz v4, :cond_17

    .line 1643
    .line 1644
    goto/16 :goto_1a

    .line 1645
    .line 1646
    :cond_17
    :goto_1d
    add-int/lit8 v1, v1, 0x3

    .line 1647
    .line 1648
    move-object/from16 v0, p0

    .line 1649
    .line 1650
    move-object/from16 v5, p1

    .line 1651
    .line 1652
    const v8, 0xfffff

    .line 1653
    .line 1654
    .line 1655
    goto/16 :goto_0

    .line 1656
    .line 1657
    :cond_18
    move-object/from16 v0, p1

    .line 1658
    .line 1659
    check-cast v0, Lׅ/wv2;

    .line 1660
    .line 1661
    iget-object v0, v0, Lׅ/wv2;->zzc:Lׅ/ww2;

    .line 1662
    .line 1663
    iget v1, v0, Lׅ/ww2;->А:I

    .line 1664
    .line 1665
    const/4 v2, -0x1

    .line 1666
    if-ne v1, v2, :cond_19

    .line 1667
    .line 1668
    iput v7, v0, Lׅ/ww2;->А:I

    .line 1669
    .line 1670
    goto :goto_1e

    .line 1671
    :cond_19
    move v7, v1

    .line 1672
    :goto_1e
    add-int/2addr v7, v9

    .line 1673
    return v7

    .line 1674
    nop

    .line 1675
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

.method public final В(Lׅ/wv2;Lׅ/wv2;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lׅ/lw2;->В:[I

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-ge v1, v3, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lׅ/lw2;->H(I)I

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
    invoke-static {v3}, Lׅ/lw2;->Н(I)I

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
    invoke-static {v2, v3, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-static {v2, v3, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-ne v4, v2, :cond_2

    .line 42
    .line 43
    invoke-static {v5, v6, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {v5, v6, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-static {v2, v3}, Lׅ/sw2;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-static {v5, v6, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v5, v6, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-static {v2, v3}, Lׅ/sw2;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    goto :goto_1

    .line 72
    :pswitch_2
    invoke-static {v5, v6, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-static {v5, v6, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v2, v3}, Lׅ/sw2;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_2

    .line 93
    .line 94
    invoke-static {v5, v6, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {v5, v6, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-static {v2, v3}, Lׅ/sw2;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_2

    .line 115
    .line 116
    invoke-static {v5, v6, p1}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 117
    .line 118
    .line 119
    move-result-wide v2

    .line 120
    invoke-static {v5, v6, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v4

    .line 124
    cmp-long v6, v2, v4

    .line 125
    .line 126
    if-nez v6, :cond_2

    .line 127
    .line 128
    goto/16 :goto_2

    .line 129
    .line 130
    :pswitch_5
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_2

    .line 135
    .line 136
    invoke-static {v5, v6, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    invoke-static {v5, v6, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-eqz v2, :cond_2

    .line 153
    .line 154
    invoke-static {v5, v6, p1}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 155
    .line 156
    .line 157
    move-result-wide v2

    .line 158
    invoke-static {v5, v6, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 159
    .line 160
    .line 161
    move-result-wide v4

    .line 162
    cmp-long v6, v2, v4

    .line 163
    .line 164
    if-nez v6, :cond_2

    .line 165
    .line 166
    goto/16 :goto_2

    .line 167
    .line 168
    :pswitch_7
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-eqz v2, :cond_2

    .line 173
    .line 174
    invoke-static {v5, v6, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    invoke-static {v5, v6, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_2

    .line 191
    .line 192
    invoke-static {v5, v6, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    invoke-static {v5, v6, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_2

    .line 209
    .line 210
    invoke-static {v5, v6, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    invoke-static {v5, v6, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-eqz v2, :cond_2

    .line 227
    .line 228
    invoke-static {v5, v6, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-static {v5, v6, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-static {v2, v3}, Lׅ/sw2;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-eqz v2, :cond_2

    .line 249
    .line 250
    invoke-static {v5, v6, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-static {v5, v6, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-static {v2, v3}, Lׅ/sw2;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    if-eqz v2, :cond_2

    .line 271
    .line 272
    invoke-static {v5, v6, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    invoke-static {v5, v6, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    invoke-static {v2, v3}, Lׅ/sw2;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_2

    .line 293
    .line 294
    sget-object v2, Lׅ/ax2;->А:Lׅ/do2;

    .line 295
    .line 296
    invoke-virtual {v2, v5, v6, p1}, Lׅ/do2;->X(JLjava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v3

    .line 300
    invoke-virtual {v2, v5, v6, p2}, Lׅ/do2;->X(JLjava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    if-eqz v2, :cond_2

    .line 313
    .line 314
    invoke-static {v5, v6, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    invoke-static {v5, v6, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 327
    .line 328
    .line 329
    move-result v2

    .line 330
    if-eqz v2, :cond_2

    .line 331
    .line 332
    invoke-static {v5, v6, p1}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 333
    .line 334
    .line 335
    move-result-wide v2

    .line 336
    invoke-static {v5, v6, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 337
    .line 338
    .line 339
    move-result-wide v4

    .line 340
    cmp-long v6, v2, v4

    .line 341
    .line 342
    if-nez v6, :cond_2

    .line 343
    .line 344
    goto/16 :goto_2

    .line 345
    .line 346
    :pswitch_10
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_2

    .line 351
    .line 352
    invoke-static {v5, v6, p1}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    invoke-static {v5, v6, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    if-eqz v2, :cond_2

    .line 368
    .line 369
    invoke-static {v5, v6, p1}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 370
    .line 371
    .line 372
    move-result-wide v2

    .line 373
    invoke-static {v5, v6, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 374
    .line 375
    .line 376
    move-result-wide v4

    .line 377
    cmp-long v6, v2, v4

    .line 378
    .line 379
    if-nez v6, :cond_2

    .line 380
    .line 381
    goto :goto_2

    .line 382
    :pswitch_12
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    if-eqz v2, :cond_2

    .line 387
    .line 388
    invoke-static {v5, v6, p1}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 389
    .line 390
    .line 391
    move-result-wide v2

    .line 392
    invoke-static {v5, v6, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 393
    .line 394
    .line 395
    move-result-wide v4

    .line 396
    cmp-long v6, v2, v4

    .line 397
    .line 398
    if-nez v6, :cond_2

    .line 399
    .line 400
    goto :goto_2

    .line 401
    :pswitch_13
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    if-eqz v2, :cond_2

    .line 406
    .line 407
    sget-object v2, Lׅ/ax2;->А:Lׅ/do2;

    .line 408
    .line 409
    invoke-virtual {v2, v5, v6, p1}, Lׅ/do2;->B(JLjava/lang/Object;)F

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
    invoke-virtual {v2, v5, v6, p2}, Lׅ/do2;->B(JLjava/lang/Object;)F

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
    invoke-virtual {p0, p1, p2, v1}, Lׅ/lw2;->о(Lׅ/wv2;Lׅ/wv2;I)Z

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    if-eqz v2, :cond_2

    .line 433
    .line 434
    sget-object v2, Lׅ/ax2;->А:Lׅ/do2;

    .line 435
    .line 436
    invoke-virtual {v2, v5, v6, p1}, Lׅ/do2;->В(JLjava/lang/Object;)D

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
    invoke-virtual {v2, v5, v6, p2}, Lׅ/do2;->В(JLjava/lang/Object;)D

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
    iget-object p1, p1, Lׅ/wv2;->zzc:Lׅ/ww2;

    .line 461
    .line 462
    iget-object p2, p2, Lׅ/wv2;->zzc:Lׅ/ww2;

    .line 463
    .line 464
    invoke-virtual {p1, p2}, Lׅ/ww2;->equals(Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result p1

    .line 468
    if-nez p1, :cond_3

    .line 469
    .line 470
    :cond_2
    :goto_3
    return v0

    .line 471
    :cond_3
    const/4 p1, 0x1

    .line 472
    return p1

    .line 473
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

.method public final О(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/lw2;->В:[I

    .line 2
    .line 3
    aget v1, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, v1, p2, p3}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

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
    invoke-virtual {p0, p2}, Lׅ/lw2;->H(I)I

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
    sget-object v4, Lׅ/lw2;->x:Lsun/misc/Unsafe;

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
    invoke-virtual {p0, p2}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p0, v1, p2, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    if-nez v7, :cond_2

    .line 38
    .line 39
    invoke-static {v2}, Lׅ/lw2;->y(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-nez v7, :cond_1

    .line 44
    .line 45
    invoke-virtual {v4, p1, v5, v6, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p3}, Lׅ/rw2;->x()Lׅ/wv2;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-interface {p3, v7, v2}, Lׅ/rw2;->Х(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    add-int/lit8 p2, p2, 0x2

    .line 60
    .line 61
    aget p2, v0, p2

    .line 62
    .line 63
    and-int/2addr p2, v3

    .line 64
    int-to-long p2, p2

    .line 65
    invoke-static {p1, p2, p3, v1}, Lׅ/ax2;->у(Ljava/lang/Object;JI)V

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
    move-result-object p2

    .line 73
    invoke-static {p2}, Lׅ/lw2;->y(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_3

    .line 78
    .line 79
    invoke-interface {p3}, Lׅ/rw2;->x()Lׅ/wv2;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {p3, v0, p2}, Lׅ/rw2;->Х(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v4, p1, v5, v6, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object p2, v0

    .line 90
    :cond_3
    invoke-interface {p3, p2, v2}, Lׅ/rw2;->Х(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 95
    .line 96
    aget p2, v0, p2

    .line 97
    .line 98
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p3

    .line 102
    new-instance v0, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    const-string v1, "Source subfield "

    .line 105
    .line 106
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string p2, " is present but null: "

    .line 113
    .line 114
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p1
.end method

.method public final Х(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 12

    .line 1
    invoke-static {p1}, Lׅ/lw2;->y(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_6

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lׅ/lw2;->В:[I

    .line 12
    .line 13
    array-length v2, v1

    .line 14
    if-ge v0, v2, :cond_5

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lׅ/lw2;->H(I)I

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
    invoke-static {v2}, Lׅ/lw2;->Н(I)I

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
    goto/16 :goto_3

    .line 37
    .line 38
    :pswitch_0
    invoke-virtual {p0, p1, v0, p2}, Lׅ/lw2;->О(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :pswitch_1
    invoke-virtual {p0, v5, v0, p2}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    invoke-static {v8, v9, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v8, v9, p1, v2}, Lׅ/ax2;->K(JLjava/lang/Object;Ljava/lang/Object;)V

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
    invoke-static {p1, v1, v2, v5}, Lׅ/ax2;->у(Ljava/lang/Object;JI)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :pswitch_2
    invoke-virtual {p0, p1, v0, p2}, Lׅ/lw2;->О(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :pswitch_3
    invoke-virtual {p0, v5, v0, p2}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_0

    .line 74
    .line 75
    invoke-static {v8, v9, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v8, v9, p1, v2}, Lׅ/ax2;->K(JLjava/lang/Object;Ljava/lang/Object;)V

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
    invoke-static {p1, v1, v2, v5}, Lׅ/ax2;->у(Ljava/lang/Object;JI)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :pswitch_4
    sget-object v0, Lׅ/sw2;->В:Lׅ/cc0;

    .line 93
    .line 94
    invoke-static {v8, v9, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {v8, v9, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    if-nez p1, :cond_1

    .line 103
    .line 104
    invoke-static {p2}, Lׅ/fw1;->A(Ljava/lang/Object;)Ljava/lang/ClassCastException;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    throw p1

    .line 109
    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    .line 110
    .line 111
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 112
    .line 113
    .line 114
    throw p1

    .line 115
    :pswitch_5
    invoke-static {v8, v9, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Lׅ/aw2;

    .line 120
    .line 121
    invoke-static {v8, v9, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    check-cast v2, Lׅ/aw2;

    .line 126
    .line 127
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    if-lez v3, :cond_3

    .line 136
    .line 137
    if-lez v4, :cond_3

    .line 138
    .line 139
    move-object v5, v1

    .line 140
    check-cast v5, Lׅ/lv2;

    .line 141
    .line 142
    iget-boolean v5, v5, Lׅ/lv2;->B:Z

    .line 143
    .line 144
    if-nez v5, :cond_2

    .line 145
    .line 146
    add-int/2addr v4, v3

    .line 147
    invoke-interface {v1, v4}, Lׅ/aw2;->В(I)Lׅ/aw2;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    :cond_2
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 152
    .line 153
    .line 154
    :cond_3
    if-gtz v3, :cond_4

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_4
    move-object v2, v1

    .line 158
    :goto_2
    invoke-static {v8, v9, p1, v2}, Lׅ/ax2;->K(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :pswitch_6
    invoke-virtual {p0, p1, v0, p2}, Lׅ/lw2;->p(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_1

    .line 166
    .line 167
    :pswitch_7
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-eqz v1, :cond_0

    .line 172
    .line 173
    invoke-static {v8, v9, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 174
    .line 175
    .line 176
    move-result-wide v1

    .line 177
    invoke-static {p1, v8, v9, v1, v2}, Lׅ/ax2;->К(Ljava/lang/Object;JJ)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    goto/16 :goto_1

    .line 184
    .line 185
    :pswitch_8
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    if-eqz v1, :cond_0

    .line 190
    .line 191
    invoke-static {v8, v9, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    invoke-static {p1, v8, v9, v1}, Lׅ/ax2;->у(Ljava/lang/Object;JI)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_1

    .line 202
    .line 203
    :pswitch_9
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    if-eqz v1, :cond_0

    .line 208
    .line 209
    invoke-static {v8, v9, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 210
    .line 211
    .line 212
    move-result-wide v1

    .line 213
    invoke-static {p1, v8, v9, v1, v2}, Lׅ/ax2;->К(Ljava/lang/Object;JJ)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    goto/16 :goto_1

    .line 220
    .line 221
    :pswitch_a
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_0

    .line 226
    .line 227
    invoke-static {v8, v9, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    invoke-static {p1, v8, v9, v1}, Lׅ/ax2;->у(Ljava/lang/Object;JI)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    goto/16 :goto_1

    .line 238
    .line 239
    :pswitch_b
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    if-eqz v1, :cond_0

    .line 244
    .line 245
    invoke-static {v8, v9, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    invoke-static {p1, v8, v9, v1}, Lׅ/ax2;->у(Ljava/lang/Object;JI)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :pswitch_c
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    if-eqz v1, :cond_0

    .line 262
    .line 263
    invoke-static {v8, v9, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    invoke-static {p1, v8, v9, v1}, Lׅ/ax2;->у(Ljava/lang/Object;JI)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    goto/16 :goto_1

    .line 274
    .line 275
    :pswitch_d
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-eqz v1, :cond_0

    .line 280
    .line 281
    invoke-static {v8, v9, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    invoke-static {v8, v9, p1, v1}, Lׅ/ax2;->K(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    goto/16 :goto_1

    .line 292
    .line 293
    :pswitch_e
    invoke-virtual {p0, p1, v0, p2}, Lׅ/lw2;->p(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    goto/16 :goto_1

    .line 297
    .line 298
    :pswitch_f
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    if-eqz v1, :cond_0

    .line 303
    .line 304
    invoke-static {v8, v9, p2}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    invoke-static {v8, v9, p1, v1}, Lׅ/ax2;->K(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    goto/16 :goto_1

    .line 315
    .line 316
    :pswitch_10
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v1

    .line 320
    if-eqz v1, :cond_0

    .line 321
    .line 322
    sget-object v1, Lׅ/ax2;->А:Lׅ/do2;

    .line 323
    .line 324
    invoke-virtual {v1, v8, v9, p2}, Lׅ/do2;->X(JLjava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    invoke-virtual {v1, p1, v8, v9, v2}, Lׅ/do2;->А(Ljava/lang/Object;JZ)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    goto/16 :goto_1

    .line 335
    .line 336
    :pswitch_11
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    if-eqz v1, :cond_0

    .line 341
    .line 342
    invoke-static {v8, v9, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 343
    .line 344
    .line 345
    move-result v1

    .line 346
    invoke-static {p1, v8, v9, v1}, Lׅ/ax2;->у(Ljava/lang/Object;JI)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    goto/16 :goto_1

    .line 353
    .line 354
    :pswitch_12
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v1

    .line 358
    if-eqz v1, :cond_0

    .line 359
    .line 360
    invoke-static {v8, v9, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 361
    .line 362
    .line 363
    move-result-wide v1

    .line 364
    invoke-static {p1, v8, v9, v1, v2}, Lׅ/ax2;->К(Ljava/lang/Object;JJ)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    goto/16 :goto_1

    .line 371
    .line 372
    :pswitch_13
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v1

    .line 376
    if-eqz v1, :cond_0

    .line 377
    .line 378
    invoke-static {v8, v9, p2}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 379
    .line 380
    .line 381
    move-result v1

    .line 382
    invoke-static {p1, v8, v9, v1}, Lׅ/ax2;->у(Ljava/lang/Object;JI)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 386
    .line 387
    .line 388
    goto/16 :goto_1

    .line 389
    .line 390
    :pswitch_14
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result v1

    .line 394
    if-eqz v1, :cond_0

    .line 395
    .line 396
    invoke-static {v8, v9, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 397
    .line 398
    .line 399
    move-result-wide v1

    .line 400
    invoke-static {p1, v8, v9, v1, v2}, Lׅ/ax2;->К(Ljava/lang/Object;JJ)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 404
    .line 405
    .line 406
    goto/16 :goto_1

    .line 407
    .line 408
    :pswitch_15
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    if-eqz v1, :cond_0

    .line 413
    .line 414
    invoke-static {v8, v9, p2}, Lׅ/ax2;->Х(JLjava/lang/Object;)J

    .line 415
    .line 416
    .line 417
    move-result-wide v1

    .line 418
    invoke-static {p1, v8, v9, v1, v2}, Lׅ/ax2;->К(Ljava/lang/Object;JJ)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    goto/16 :goto_1

    .line 425
    .line 426
    :pswitch_16
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-result v1

    .line 430
    if-eqz v1, :cond_0

    .line 431
    .line 432
    sget-object v1, Lׅ/ax2;->А:Lׅ/do2;

    .line 433
    .line 434
    invoke-virtual {v1, v8, v9, p2}, Lׅ/do2;->B(JLjava/lang/Object;)F

    .line 435
    .line 436
    .line 437
    move-result v2

    .line 438
    invoke-virtual {v1, p1, v8, v9, v2}, Lׅ/do2;->Х(Ljava/lang/Object;JF)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {p0, v0, p1}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    goto/16 :goto_1

    .line 445
    .line 446
    :pswitch_17
    invoke-virtual {p0, v0, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    move-result v1

    .line 450
    if-eqz v1, :cond_0

    .line 451
    .line 452
    sget-object v6, Lׅ/ax2;->А:Lׅ/do2;

    .line 453
    .line 454
    invoke-virtual {v6, v8, v9, p2}, Lׅ/do2;->В(JLjava/lang/Object;)D

    .line 455
    .line 456
    .line 457
    move-result-wide v10

    .line 458
    move-object v7, p1

    .line 459
    invoke-virtual/range {v6 .. v11}, Lׅ/do2;->х(Ljava/lang/Object;JD)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {p0, v0, v7}, Lׅ/lw2;->O(ILjava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    :goto_3
    add-int/lit8 v0, v0, 0x3

    .line 466
    .line 467
    move-object p1, v7

    .line 468
    goto/16 :goto_0

    .line 469
    .line 470
    :cond_5
    move-object v7, p1

    .line 471
    invoke-static {v7, p2}, Lׅ/sw2;->H(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 472
    .line 473
    .line 474
    return-void

    .line 475
    :cond_6
    move-object v7, p1

    .line 476
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 477
    .line 478
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object p2

    .line 482
    const-string v0, "Mutating immutable message: "

    .line 483
    .line 484
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object p2

    .line 488
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    throw p1

    .line 492
    nop

    .line 493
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

.method public final о(Lׅ/wv2;Lׅ/wv2;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p3, p1}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p3, p2}, Lׅ/lw2;->o(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final у(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    add-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/lw2;->В:[I

    .line 4
    .line 5
    aget p2, v0, p2

    .line 6
    .line 7
    const v0, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p2, v0

    .line 11
    int-to-long v0, p2

    .line 12
    invoke-static {v0, v1, p3}, Lׅ/ax2;->х(JLjava/lang/Object;)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-ne p2, p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public final х(Ljava/lang/Object;)Z
    .locals 14

    .line 1
    const/4 v6, 0x0

    .line 2
    const v7, 0xfffff

    .line 3
    .line 4
    .line 5
    const v1, 0xfffff

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v8, 0x0

    .line 10
    :goto_0
    iget v3, p0, Lׅ/lw2;->х:I

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    if-ge v8, v3, :cond_a

    .line 14
    .line 15
    iget-object v3, p0, Lׅ/lw2;->A:[I

    .line 16
    .line 17
    aget v3, v3, v8

    .line 18
    .line 19
    iget-object v9, p0, Lׅ/lw2;->В:[I

    .line 20
    .line 21
    aget v10, v9, v3

    .line 22
    .line 23
    invoke-virtual {p0, v3}, Lׅ/lw2;->H(I)I

    .line 24
    .line 25
    .line 26
    move-result v11

    .line 27
    add-int/lit8 v12, v3, 0x2

    .line 28
    .line 29
    aget v9, v9, v12

    .line 30
    .line 31
    and-int v12, v9, v7

    .line 32
    .line 33
    ushr-int/lit8 v9, v9, 0x14

    .line 34
    .line 35
    shl-int/2addr v4, v9

    .line 36
    if-eq v12, v1, :cond_1

    .line 37
    .line 38
    if-eq v12, v7, :cond_0

    .line 39
    .line 40
    int-to-long v1, v12

    .line 41
    sget-object v9, Lׅ/lw2;->x:Lsun/misc/Unsafe;

    .line 42
    .line 43
    invoke-virtual {v9, p1, v1, v2}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    :cond_0
    move v1, v3

    .line 48
    move v3, v2

    .line 49
    move v2, v12

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move v13, v2

    .line 52
    move v2, v1

    .line 53
    move v1, v3

    .line 54
    move v3, v13

    .line 55
    :goto_1
    const/high16 v9, 0x10000000

    .line 56
    .line 57
    and-int/2addr v9, v11

    .line 58
    if-eqz v9, :cond_2

    .line 59
    .line 60
    move-object v0, p0

    .line 61
    move-object v5, p1

    .line 62
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    if-eqz v9, :cond_8

    .line 67
    .line 68
    :cond_2
    invoke-static {v11}, Lׅ/lw2;->Н(I)I

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    const/16 v12, 0x9

    .line 73
    .line 74
    if-eq v9, v12, :cond_7

    .line 75
    .line 76
    const/16 v12, 0x11

    .line 77
    .line 78
    if-eq v9, v12, :cond_7

    .line 79
    .line 80
    const/16 v4, 0x1b

    .line 81
    .line 82
    if-eq v9, v4, :cond_5

    .line 83
    .line 84
    const/16 v4, 0x3c

    .line 85
    .line 86
    if-eq v9, v4, :cond_4

    .line 87
    .line 88
    const/16 v4, 0x44

    .line 89
    .line 90
    if-eq v9, v4, :cond_4

    .line 91
    .line 92
    const/16 v4, 0x31

    .line 93
    .line 94
    if-eq v9, v4, :cond_5

    .line 95
    .line 96
    const/16 v1, 0x32

    .line 97
    .line 98
    if-eq v9, v1, :cond_3

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_3
    and-int v1, v11, v7

    .line 102
    .line 103
    int-to-long v1, v1

    .line 104
    invoke-static {v1, v2, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    new-instance v1, Ljava/lang/ClassCastException;

    .line 112
    .line 113
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 114
    .line 115
    .line 116
    throw v1

    .line 117
    :cond_4
    invoke-virtual {p0, v10, v1, p1}, Lׅ/lw2;->у(IILjava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_9

    .line 122
    .line 123
    invoke-virtual {p0, v1}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    and-int v4, v11, v7

    .line 128
    .line 129
    int-to-long v9, v4

    .line 130
    invoke-static {v9, v10, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-interface {v1, v4}, Lׅ/rw2;->х(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-nez v1, :cond_9

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_5
    and-int v4, v11, v7

    .line 142
    .line 143
    int-to-long v9, v4

    .line 144
    invoke-static {v9, v10, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    check-cast v4, Ljava/util/List;

    .line 149
    .line 150
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    move-result v9

    .line 154
    if-nez v9, :cond_9

    .line 155
    .line 156
    invoke-virtual {p0, v1}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    const/4 v9, 0x0

    .line 161
    :goto_2
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 162
    .line 163
    .line 164
    move-result v10

    .line 165
    if-ge v9, v10, :cond_9

    .line 166
    .line 167
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    invoke-interface {v1, v10}, Lׅ/rw2;->х(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v10

    .line 175
    if-nez v10, :cond_6

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_6
    add-int/lit8 v9, v9, 0x1

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_7
    move-object v0, p0

    .line 182
    move-object v5, p1

    .line 183
    invoke-virtual/range {v0 .. v5}, Lׅ/lw2;->C(IIIILjava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v4

    .line 187
    if-eqz v4, :cond_9

    .line 188
    .line 189
    invoke-virtual {p0, v1}, Lׅ/lw2;->P(I)Lׅ/rw2;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    and-int v4, v11, v7

    .line 194
    .line 195
    int-to-long v9, v4

    .line 196
    invoke-static {v9, v10, p1}, Lׅ/ax2;->x(JLjava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    invoke-interface {v1, v4}, Lׅ/rw2;->х(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-nez v1, :cond_9

    .line 205
    .line 206
    :cond_8
    :goto_3
    return v6

    .line 207
    :cond_9
    :goto_4
    add-int/lit8 v8, v8, 0x1

    .line 208
    .line 209
    move v1, v2

    .line 210
    move v2, v3

    .line 211
    goto/16 :goto_0

    .line 212
    .line 213
    :cond_a
    return v4
.end method
