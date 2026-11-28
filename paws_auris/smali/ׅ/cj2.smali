.class public abstract Lׅ/cj2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/util/Map;
.implements Ljava/io/Serializable;
.implements Lj$/util/Map;


# instance fields
.field public transient A:Ljava/util/AbstractCollection;

.field public final synthetic B:I

.field public transient X:Ljava/util/AbstractCollection;

.field public transient x:Ljava/util/AbstractCollection;


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static В(Ljava/util/Set;)V
    .locals 18

    .line 1
    invoke-static/range {p0 .. p0}, Lׅ/fw1;->o(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface/range {p0 .. p0}, Ljava/util/Collection;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x4

    .line 13
    :goto_0
    add-int/2addr v1, v1

    .line 14
    new-array v2, v1, [Ljava/lang/Object;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface/range {p0 .. p0}, Ljava/util/Collection;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    add-int/2addr v0, v0

    .line 23
    if-le v0, v1, :cond_1

    .line 24
    .line 25
    invoke-static {v1, v0}, Lׅ/b02;->Р(II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    :cond_1
    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v1, 0x0

    .line 38
    const/4 v3, 0x0

    .line 39
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    const/4 v5, 0x1

    .line 44
    if-eqz v4, :cond_5

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Ljava/util/Map$Entry;

    .line 51
    .line 52
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    add-int/lit8 v7, v3, 0x1

    .line 61
    .line 62
    array-length v8, v2

    .line 63
    add-int v9, v7, v7

    .line 64
    .line 65
    if-le v9, v8, :cond_2

    .line 66
    .line 67
    invoke-static {v8, v9}, Lׅ/b02;->Р(II)I

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    invoke-static {v2, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    :cond_2
    if-eqz v6, :cond_4

    .line 76
    .line 77
    if-eqz v4, :cond_3

    .line 78
    .line 79
    add-int/2addr v3, v3

    .line 80
    aput-object v6, v2, v3

    .line 81
    .line 82
    add-int/2addr v3, v5

    .line 83
    aput-object v4, v2, v3

    .line 84
    .line 85
    move v3, v7

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    new-instance v0, Ljava/lang/NullPointerException;

    .line 88
    .line 89
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    const-string v2, "null value in entry: "

    .line 94
    .line 95
    const-string v3, "=null"

    .line 96
    .line 97
    invoke-static {v2, v1, v3}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw v0

    .line 105
    :cond_4
    new-instance v0, Ljava/lang/NullPointerException;

    .line 106
    .line 107
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    const-string v2, "null key in entry: null="

    .line 112
    .line 113
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v0

    .line 121
    :cond_5
    if-nez v3, :cond_7

    .line 122
    .line 123
    :cond_6
    :goto_2
    const/4 v0, 0x0

    .line 124
    goto/16 :goto_10

    .line 125
    .line 126
    :cond_7
    if-ne v3, v5, :cond_8

    .line 127
    .line 128
    aget-object v1, v2, v1

    .line 129
    .line 130
    aget-object v1, v2, v5

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_8
    array-length v4, v2

    .line 134
    shr-int/2addr v4, v5

    .line 135
    invoke-static {v3, v4}, Lׅ/u12;->у(II)V

    .line 136
    .line 137
    .line 138
    invoke-static {v3}, Lׅ/zn2;->y(I)I

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    const/4 v6, 0x2

    .line 143
    if-ne v3, v5, :cond_9

    .line 144
    .line 145
    aget-object v3, v2, v1

    .line 146
    .line 147
    aget-object v3, v2, v5

    .line 148
    .line 149
    const/4 v4, 0x0

    .line 150
    const/16 v16, 0x0

    .line 151
    .line 152
    :goto_3
    const/16 v17, 0x1

    .line 153
    .line 154
    goto/16 :goto_f

    .line 155
    .line 156
    :cond_9
    add-int/lit8 v7, v4, -0x1

    .line 157
    .line 158
    const/16 v8, 0x80

    .line 159
    .line 160
    const/4 v9, 0x3

    .line 161
    const/4 v10, -0x1

    .line 162
    if-gt v4, v8, :cond_f

    .line 163
    .line 164
    new-array v4, v4, [B

    .line 165
    .line 166
    invoke-static {v4, v10}, Ljava/util/Arrays;->fill([BB)V

    .line 167
    .line 168
    .line 169
    const/4 v8, 0x0

    .line 170
    const/4 v10, 0x0

    .line 171
    const/4 v11, 0x0

    .line 172
    :goto_4
    if-ge v8, v3, :cond_d

    .line 173
    .line 174
    add-int v12, v10, v10

    .line 175
    .line 176
    add-int v13, v8, v8

    .line 177
    .line 178
    aget-object v14, v2, v13

    .line 179
    .line 180
    xor-int/2addr v13, v5

    .line 181
    aget-object v13, v2, v13

    .line 182
    .line 183
    invoke-virtual {v14}, Ljava/lang/Object;->hashCode()I

    .line 184
    .line 185
    .line 186
    move-result v15

    .line 187
    invoke-static {v15}, Lׅ/yz1;->р(I)I

    .line 188
    .line 189
    .line 190
    move-result v15

    .line 191
    :goto_5
    and-int/2addr v15, v7

    .line 192
    aget-byte v0, v4, v15

    .line 193
    .line 194
    const/16 v16, 0x0

    .line 195
    .line 196
    const/16 v1, 0xff

    .line 197
    .line 198
    and-int/2addr v0, v1

    .line 199
    if-ne v0, v1, :cond_b

    .line 200
    .line 201
    int-to-byte v0, v12

    .line 202
    aput-byte v0, v4, v15

    .line 203
    .line 204
    if-ge v10, v8, :cond_a

    .line 205
    .line 206
    aput-object v14, v2, v12

    .line 207
    .line 208
    xor-int/lit8 v0, v12, 0x1

    .line 209
    .line 210
    aput-object v13, v2, v0

    .line 211
    .line 212
    :cond_a
    add-int/lit8 v10, v10, 0x1

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_b
    aget-object v1, v2, v0

    .line 216
    .line 217
    invoke-virtual {v14, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    if-eqz v1, :cond_c

    .line 222
    .line 223
    xor-int/lit8 v0, v0, 0x1

    .line 224
    .line 225
    new-instance v11, Lׅ/wn2;

    .line 226
    .line 227
    aget-object v1, v2, v0

    .line 228
    .line 229
    invoke-direct {v11, v14, v13, v1}, Lׅ/wn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    aput-object v13, v2, v0

    .line 233
    .line 234
    :goto_6
    add-int/lit8 v8, v8, 0x1

    .line 235
    .line 236
    const/4 v1, 0x0

    .line 237
    goto :goto_4

    .line 238
    :cond_c
    add-int/lit8 v15, v15, 0x1

    .line 239
    .line 240
    const/4 v1, 0x0

    .line 241
    goto :goto_5

    .line 242
    :cond_d
    const/16 v16, 0x0

    .line 243
    .line 244
    if-ne v10, v3, :cond_e

    .line 245
    .line 246
    :goto_7
    goto :goto_3

    .line 247
    :cond_e
    new-array v0, v9, [Ljava/lang/Object;

    .line 248
    .line 249
    aput-object v4, v0, v16

    .line 250
    .line 251
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    aput-object v1, v0, v5

    .line 256
    .line 257
    aput-object v11, v0, v6

    .line 258
    .line 259
    :goto_8
    move-object v4, v0

    .line 260
    goto :goto_3

    .line 261
    :cond_f
    const/16 v16, 0x0

    .line 262
    .line 263
    const v0, 0x8000

    .line 264
    .line 265
    .line 266
    if-gt v4, v0, :cond_15

    .line 267
    .line 268
    new-array v4, v4, [S

    .line 269
    .line 270
    invoke-static {v4, v10}, Ljava/util/Arrays;->fill([SS)V

    .line 271
    .line 272
    .line 273
    const/4 v0, 0x0

    .line 274
    const/4 v1, 0x0

    .line 275
    const/4 v8, 0x0

    .line 276
    :goto_9
    if-ge v0, v3, :cond_13

    .line 277
    .line 278
    add-int v10, v1, v1

    .line 279
    .line 280
    add-int v11, v0, v0

    .line 281
    .line 282
    aget-object v12, v2, v11

    .line 283
    .line 284
    xor-int/2addr v11, v5

    .line 285
    aget-object v11, v2, v11

    .line 286
    .line 287
    invoke-virtual {v12}, Ljava/lang/Object;->hashCode()I

    .line 288
    .line 289
    .line 290
    move-result v13

    .line 291
    invoke-static {v13}, Lׅ/yz1;->р(I)I

    .line 292
    .line 293
    .line 294
    move-result v13

    .line 295
    :goto_a
    and-int/2addr v13, v7

    .line 296
    aget-short v14, v4, v13

    .line 297
    .line 298
    int-to-char v14, v14

    .line 299
    const v15, 0xffff

    .line 300
    .line 301
    .line 302
    if-ne v14, v15, :cond_11

    .line 303
    .line 304
    int-to-short v14, v10

    .line 305
    aput-short v14, v4, v13

    .line 306
    .line 307
    if-ge v1, v0, :cond_10

    .line 308
    .line 309
    aput-object v12, v2, v10

    .line 310
    .line 311
    xor-int/lit8 v10, v10, 0x1

    .line 312
    .line 313
    aput-object v11, v2, v10

    .line 314
    .line 315
    :cond_10
    add-int/lit8 v1, v1, 0x1

    .line 316
    .line 317
    goto :goto_b

    .line 318
    :cond_11
    aget-object v15, v2, v14

    .line 319
    .line 320
    invoke-virtual {v12, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v15

    .line 324
    if-eqz v15, :cond_12

    .line 325
    .line 326
    xor-int/lit8 v8, v14, 0x1

    .line 327
    .line 328
    new-instance v10, Lׅ/wn2;

    .line 329
    .line 330
    aget-object v13, v2, v8

    .line 331
    .line 332
    invoke-direct {v10, v12, v11, v13}, Lׅ/wn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    aput-object v11, v2, v8

    .line 336
    .line 337
    move-object v8, v10

    .line 338
    :goto_b
    add-int/lit8 v0, v0, 0x1

    .line 339
    .line 340
    goto :goto_9

    .line 341
    :cond_12
    add-int/lit8 v13, v13, 0x1

    .line 342
    .line 343
    goto :goto_a

    .line 344
    :cond_13
    if-ne v1, v3, :cond_14

    .line 345
    .line 346
    goto :goto_7

    .line 347
    :cond_14
    new-array v0, v9, [Ljava/lang/Object;

    .line 348
    .line 349
    aput-object v4, v0, v16

    .line 350
    .line 351
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    aput-object v1, v0, v5

    .line 356
    .line 357
    aput-object v8, v0, v6

    .line 358
    .line 359
    goto :goto_8

    .line 360
    :cond_15
    new-array v4, v4, [I

    .line 361
    .line 362
    invoke-static {v4, v10}, Ljava/util/Arrays;->fill([II)V

    .line 363
    .line 364
    .line 365
    const/4 v0, 0x0

    .line 366
    const/4 v1, 0x0

    .line 367
    const/4 v8, 0x0

    .line 368
    :goto_c
    if-ge v0, v3, :cond_19

    .line 369
    .line 370
    add-int v11, v1, v1

    .line 371
    .line 372
    add-int v12, v0, v0

    .line 373
    .line 374
    aget-object v13, v2, v12

    .line 375
    .line 376
    xor-int/2addr v12, v5

    .line 377
    aget-object v12, v2, v12

    .line 378
    .line 379
    invoke-virtual {v13}, Ljava/lang/Object;->hashCode()I

    .line 380
    .line 381
    .line 382
    move-result v14

    .line 383
    invoke-static {v14}, Lׅ/yz1;->р(I)I

    .line 384
    .line 385
    .line 386
    move-result v14

    .line 387
    :goto_d
    and-int/2addr v14, v7

    .line 388
    aget v15, v4, v14

    .line 389
    .line 390
    if-ne v15, v10, :cond_17

    .line 391
    .line 392
    aput v11, v4, v14

    .line 393
    .line 394
    if-ge v1, v0, :cond_16

    .line 395
    .line 396
    aput-object v13, v2, v11

    .line 397
    .line 398
    xor-int/lit8 v11, v11, 0x1

    .line 399
    .line 400
    aput-object v12, v2, v11

    .line 401
    .line 402
    :cond_16
    add-int/lit8 v1, v1, 0x1

    .line 403
    .line 404
    const/16 v17, 0x1

    .line 405
    .line 406
    goto :goto_e

    .line 407
    :cond_17
    const/16 v17, 0x1

    .line 408
    .line 409
    aget-object v5, v2, v15

    .line 410
    .line 411
    invoke-virtual {v13, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    move-result v5

    .line 415
    if-eqz v5, :cond_18

    .line 416
    .line 417
    xor-int/lit8 v5, v15, 0x1

    .line 418
    .line 419
    new-instance v8, Lׅ/wn2;

    .line 420
    .line 421
    aget-object v11, v2, v5

    .line 422
    .line 423
    invoke-direct {v8, v13, v12, v11}, Lׅ/wn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    aput-object v12, v2, v5

    .line 427
    .line 428
    :goto_e
    add-int/lit8 v0, v0, 0x1

    .line 429
    .line 430
    const/4 v5, 0x1

    .line 431
    goto :goto_c

    .line 432
    :cond_18
    add-int/lit8 v14, v14, 0x1

    .line 433
    .line 434
    const/4 v5, 0x1

    .line 435
    goto :goto_d

    .line 436
    :cond_19
    const/16 v17, 0x1

    .line 437
    .line 438
    if-ne v1, v3, :cond_1a

    .line 439
    .line 440
    goto :goto_f

    .line 441
    :cond_1a
    new-array v0, v9, [Ljava/lang/Object;

    .line 442
    .line 443
    aput-object v4, v0, v16

    .line 444
    .line 445
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 446
    .line 447
    .line 448
    move-result-object v1

    .line 449
    aput-object v1, v0, v17

    .line 450
    .line 451
    aput-object v8, v0, v6

    .line 452
    .line 453
    move-object v4, v0

    .line 454
    :goto_f
    nop

    .line 455
    instance-of v0, v4, [Ljava/lang/Object;

    .line 456
    .line 457
    if-eqz v0, :cond_6

    .line 458
    .line 459
    check-cast v4, [Ljava/lang/Object;

    .line 460
    .line 461
    aget-object v0, v4, v6

    .line 462
    .line 463
    check-cast v0, Lׅ/wn2;

    .line 464
    .line 465
    aget-object v1, v4, v16

    .line 466
    .line 467
    aget-object v1, v4, v17

    .line 468
    .line 469
    check-cast v1, Ljava/lang/Integer;

    .line 470
    .line 471
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    add-int/2addr v1, v1

    .line 476
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    :goto_10
    if-nez v0, :cond_1b

    .line 480
    .line 481
    return-void

    .line 482
    :cond_1b
    iget-object v1, v0, Lׅ/wn2;->А:Ljava/lang/Object;

    .line 483
    .line 484
    iget-object v2, v0, Lׅ/wn2;->B:Ljava/lang/Object;

    .line 485
    .line 486
    iget-object v0, v0, Lׅ/wn2;->В:Ljava/lang/Object;

    .line 487
    .line 488
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 489
    .line 490
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v4

    .line 494
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    const-string v5, " and "

    .line 507
    .line 508
    const-string v6, "Multiple entries with same key: "

    .line 509
    .line 510
    const-string v7, "="

    .line 511
    .line 512
    invoke-static {v6, v4, v7, v2, v5}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    invoke-static {v2, v0, v7, v1}, Lׅ/fw1;->Р(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    invoke-direct {v3, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    throw v3
.end method


# virtual methods
.method public final clear()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 9
    .line 10
    .line 11
    throw v0

    .line 12
    :pswitch_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lj$/util/Map$-CC;->$default$compute(Ljava/util/Map;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public synthetic computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lj$/util/Map$-CC;->$default$computeIfAbsent(Ljava/util/Map;Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public synthetic computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lj$/util/Map$-CC;->$default$computeIfPresent(Ljava/util/Map;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final containsKey(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lׅ/cj2;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    return p1

    .line 16
    :pswitch_0
    invoke-virtual {p0, p1}, Lׅ/cj2;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    :goto_1
    return p1

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final containsValue(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/cj2;->x:Ljava/util/AbstractCollection;

    .line 7
    .line 8
    check-cast v0, Lׅ/lo2;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    move-object v0, p0

    .line 13
    check-cast v0, Lׅ/mo2;

    .line 14
    .line 15
    new-instance v1, Lׅ/lo2;

    .line 16
    .line 17
    iget-object v2, v0, Lׅ/mo2;->K:[Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    iget v0, v0, Lׅ/mo2;->H:I

    .line 21
    .line 22
    invoke-direct {v1, v3, v0, v2}, Lׅ/lo2;-><init>(II[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lׅ/cj2;->x:Ljava/util/AbstractCollection;

    .line 26
    .line 27
    move-object v0, v1

    .line 28
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/vn2;->contains(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1

    .line 33
    :pswitch_0
    iget-object v0, p0, Lׅ/cj2;->x:Ljava/util/AbstractCollection;

    .line 34
    .line 35
    check-cast v0, Lׅ/sj2;

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    move-object v0, p0

    .line 40
    check-cast v0, Lׅ/tj2;

    .line 41
    .line 42
    new-instance v1, Lׅ/sj2;

    .line 43
    .line 44
    iget-object v2, v0, Lׅ/tj2;->K:[Ljava/lang/Object;

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    iget v0, v0, Lׅ/tj2;->H:I

    .line 48
    .line 49
    invoke-direct {v1, v3, v0, v2}, Lׅ/sj2;-><init>(II[Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lׅ/cj2;->x:Ljava/util/AbstractCollection;

    .line 53
    .line 54
    move-object v0, v1

    .line 55
    :cond_1
    invoke-virtual {v0, p1}, Lׅ/zi2;->contains(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final entrySet()Ljava/util/Set;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/cj2;->A:Ljava/util/AbstractCollection;

    .line 7
    .line 8
    check-cast v0, Lׅ/ho2;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    move-object v0, p0

    .line 13
    check-cast v0, Lׅ/mo2;

    .line 14
    .line 15
    new-instance v1, Lׅ/ho2;

    .line 16
    .line 17
    iget-object v2, v0, Lׅ/mo2;->K:[Ljava/lang/Object;

    .line 18
    .line 19
    iget v3, v0, Lׅ/mo2;->H:I

    .line 20
    .line 21
    invoke-direct {v1, v0, v2, v3}, Lׅ/ho2;-><init>(Lׅ/cj2;[Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lׅ/cj2;->A:Ljava/util/AbstractCollection;

    .line 25
    .line 26
    move-object v0, v1

    .line 27
    :cond_0
    return-object v0

    .line 28
    :pswitch_0
    iget-object v0, p0, Lׅ/cj2;->A:Ljava/util/AbstractCollection;

    .line 29
    .line 30
    check-cast v0, Lׅ/qj2;

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    move-object v0, p0

    .line 35
    check-cast v0, Lׅ/tj2;

    .line 36
    .line 37
    new-instance v1, Lׅ/qj2;

    .line 38
    .line 39
    iget-object v2, v0, Lׅ/tj2;->K:[Ljava/lang/Object;

    .line 40
    .line 41
    iget v3, v0, Lׅ/tj2;->H:I

    .line 42
    .line 43
    invoke-direct {v1, v0, v2, v3}, Lׅ/qj2;-><init>(Lׅ/cj2;[Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, Lׅ/cj2;->A:Ljava/util/AbstractCollection;

    .line 47
    .line 48
    move-object v0, v1

    .line 49
    :cond_1
    return-object v0

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    if-ne p0, p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    instance-of v0, p1, Ljava/util/Map;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    check-cast p1, Ljava/util/Map;

    .line 17
    .line 18
    invoke-virtual {p0}, Lׅ/cj2;->entrySet()Ljava/util/Set;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    :goto_0
    return p1

    .line 31
    :pswitch_0
    if-ne p0, p1, :cond_2

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    instance-of v0, p1, Ljava/util/Map;

    .line 36
    .line 37
    if-nez v0, :cond_3

    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    check-cast p1, Ljava/util/Map;

    .line 42
    .line 43
    invoke-virtual {p0}, Lׅ/cj2;->entrySet()Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    :goto_1
    return p1

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic forEach(Ljava/util/function/BiConsumer;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    invoke-static {p0, p1}, Lj$/util/Map$-CC;->$default$forEach(Ljava/util/Map;Ljava/util/function/BiConsumer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public abstract get(Ljava/lang/Object;)Ljava/lang/Object;
.end method

.method public final getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lׅ/cj2;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    move-object p2, p1

    .line 13
    :cond_0
    return-object p2

    .line 14
    :pswitch_0
    invoke-virtual {p0, p1}, Lׅ/cj2;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    move-object p2, p1

    .line 21
    :cond_1
    return-object p2

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/cj2;->A:Ljava/util/AbstractCollection;

    .line 7
    .line 8
    check-cast v0, Lׅ/ho2;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    move-object v0, p0

    .line 13
    check-cast v0, Lׅ/mo2;

    .line 14
    .line 15
    new-instance v1, Lׅ/ho2;

    .line 16
    .line 17
    iget-object v2, v0, Lׅ/mo2;->K:[Ljava/lang/Object;

    .line 18
    .line 19
    iget v3, v0, Lׅ/mo2;->H:I

    .line 20
    .line 21
    invoke-direct {v1, v0, v2, v3}, Lׅ/ho2;-><init>(Lׅ/cj2;[Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lׅ/cj2;->A:Ljava/util/AbstractCollection;

    .line 25
    .line 26
    move-object v0, v1

    .line 27
    :cond_0
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x0

    .line 32
    const/4 v2, 0x0

    .line 33
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const/4 v3, 0x0

    .line 51
    :goto_1
    add-int/2addr v2, v3

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return v2

    .line 54
    :pswitch_0
    iget-object v0, p0, Lׅ/cj2;->A:Ljava/util/AbstractCollection;

    .line 55
    .line 56
    check-cast v0, Lׅ/qj2;

    .line 57
    .line 58
    if-nez v0, :cond_3

    .line 59
    .line 60
    move-object v0, p0

    .line 61
    check-cast v0, Lׅ/tj2;

    .line 62
    .line 63
    new-instance v1, Lׅ/qj2;

    .line 64
    .line 65
    iget-object v2, v0, Lׅ/tj2;->K:[Ljava/lang/Object;

    .line 66
    .line 67
    iget v3, v0, Lׅ/tj2;->H:I

    .line 68
    .line 69
    invoke-direct {v1, v0, v2, v3}, Lׅ/qj2;-><init>(Lׅ/cj2;[Ljava/lang/Object;I)V

    .line 70
    .line 71
    .line 72
    iput-object v1, p0, Lׅ/cj2;->A:Ljava/util/AbstractCollection;

    .line 73
    .line 74
    move-object v0, v1

    .line 75
    :cond_3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const/4 v1, 0x0

    .line 80
    const/4 v2, 0x0

    .line 81
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_5

    .line 86
    .line 87
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    if-eqz v3, :cond_4

    .line 92
    .line 93
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    goto :goto_3

    .line 98
    :cond_4
    const/4 v3, 0x0

    .line 99
    :goto_3
    add-int/2addr v2, v3

    .line 100
    goto :goto_2

    .line 101
    :cond_5
    return v2

    .line 102
    nop

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final isEmpty()Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v0, p0

    .line 7
    check-cast v0, Lׅ/mo2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/mo2;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0

    .line 19
    :pswitch_0
    move-object v0, p0

    .line 20
    check-cast v0, Lׅ/tj2;

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/tj2;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    :goto_1
    return v0

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final keySet()Ljava/util/Set;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/cj2;->X:Ljava/util/AbstractCollection;

    .line 7
    .line 8
    check-cast v0, Lׅ/jo2;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    move-object v0, p0

    .line 13
    check-cast v0, Lׅ/mo2;

    .line 14
    .line 15
    new-instance v1, Lׅ/lo2;

    .line 16
    .line 17
    iget-object v2, v0, Lׅ/mo2;->K:[Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    iget v4, v0, Lׅ/mo2;->H:I

    .line 21
    .line 22
    invoke-direct {v1, v3, v4, v2}, Lׅ/lo2;-><init>(II[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Lׅ/jo2;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, Lׅ/jo2;-><init>(Lׅ/mo2;Lׅ/lo2;)V

    .line 28
    .line 29
    .line 30
    iput-object v2, p0, Lׅ/cj2;->X:Ljava/util/AbstractCollection;

    .line 31
    .line 32
    move-object v0, v2

    .line 33
    :cond_0
    return-object v0

    .line 34
    :pswitch_0
    iget-object v0, p0, Lׅ/cj2;->X:Ljava/util/AbstractCollection;

    .line 35
    .line 36
    check-cast v0, Lׅ/rj2;

    .line 37
    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    move-object v0, p0

    .line 41
    check-cast v0, Lׅ/tj2;

    .line 42
    .line 43
    new-instance v1, Lׅ/sj2;

    .line 44
    .line 45
    iget-object v2, v0, Lׅ/tj2;->K:[Ljava/lang/Object;

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    iget v4, v0, Lׅ/tj2;->H:I

    .line 49
    .line 50
    invoke-direct {v1, v3, v4, v2}, Lׅ/sj2;-><init>(II[Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance v2, Lׅ/rj2;

    .line 54
    .line 55
    invoke-direct {v2, v0, v1}, Lׅ/rj2;-><init>(Lׅ/tj2;Lׅ/sj2;)V

    .line 56
    .line 57
    .line 58
    iput-object v2, p0, Lׅ/cj2;->X:Ljava/util/AbstractCollection;

    .line 59
    .line 60
    move-object v0, v2

    .line 61
    :cond_1
    return-object v0

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3}, Lj$/util/Map$-CC;->$default$merge(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget p1, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 9
    .line 10
    .line 11
    throw p1

    .line 12
    :pswitch_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final putAll(Ljava/util/Map;)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 9
    .line 10
    .line 11
    throw p1

    .line 12
    :pswitch_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lj$/util/Map$-CC;->$default$putIfAbsent(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    iget p1, p0, Lׅ/cj2;->B:I

    packed-switch p1, :pswitch_data_0

    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    .line 3
    :pswitch_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    invoke-static {p0, p1, p2}, Lj$/util/Map$-CC;->$default$remove(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public synthetic replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    invoke-static {p0, p1, p2}, Lj$/util/Map$-CC;->$default$replace(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public synthetic replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    .line 2
    iget v0, p0, Lׅ/cj2;->B:I

    invoke-static {p0, p1, p2, p3}, Lj$/util/Map$-CC;->$default$replace(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public synthetic replaceAll(Ljava/util/function/BiFunction;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    invoke-static {p0, p1}, Lj$/util/Map$-CC;->$default$replaceAll(Ljava/util/Map;Ljava/util/function/BiFunction;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v0, p0

    .line 7
    check-cast v0, Lׅ/mo2;

    .line 8
    .line 9
    iget v0, v0, Lׅ/mo2;->H:I

    .line 10
    .line 11
    if-ltz v0, :cond_2

    .line 12
    .line 13
    int-to-long v0, v0

    .line 14
    const-wide/16 v2, 0x8

    .line 15
    .line 16
    mul-long v0, v0, v2

    .line 17
    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-wide/32 v3, 0x40000000

    .line 21
    .line 22
    .line 23
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    long-to-int v1, v0

    .line 28
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 29
    .line 30
    .line 31
    const/16 v0, 0x7b

    .line 32
    .line 33
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lׅ/cj2;->entrySet()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lׅ/ho2;

    .line 41
    .line 42
    invoke-virtual {v0}, Lׅ/ho2;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const/4 v1, 0x1

    .line 47
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_1

    .line 52
    .line 53
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Ljava/util/Map$Entry;

    .line 58
    .line 59
    if-nez v1, :cond_0

    .line 60
    .line 61
    const-string v1, ", "

    .line 62
    .line 63
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    :cond_0
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const/16 v1, 0x3d

    .line 74
    .line 75
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    const/16 v0, 0x7d

    .line 88
    .line 89
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    return-object v0

    .line 97
    :cond_2
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 98
    .line 99
    const-string v2, "size cannot be negative but was: "

    .line 100
    .line 101
    invoke-static {v0, v2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw v1

    .line 109
    :pswitch_0
    move-object v0, p0

    .line 110
    check-cast v0, Lׅ/tj2;

    .line 111
    .line 112
    iget v0, v0, Lׅ/tj2;->H:I

    .line 113
    .line 114
    if-ltz v0, :cond_5

    .line 115
    .line 116
    int-to-long v0, v0

    .line 117
    const-wide/16 v2, 0x8

    .line 118
    .line 119
    mul-long v0, v0, v2

    .line 120
    .line 121
    new-instance v2, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-wide/32 v3, 0x40000000

    .line 124
    .line 125
    .line 126
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 127
    .line 128
    .line 129
    move-result-wide v0

    .line 130
    long-to-int v1, v0

    .line 131
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 132
    .line 133
    .line 134
    const/16 v0, 0x7b

    .line 135
    .line 136
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0}, Lׅ/cj2;->entrySet()Ljava/util/Set;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Lׅ/qj2;

    .line 144
    .line 145
    invoke-virtual {v0}, Lׅ/qj2;->iterator()Ljava/util/Iterator;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const/4 v1, 0x1

    .line 150
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-eqz v3, :cond_4

    .line 155
    .line 156
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    check-cast v3, Ljava/util/Map$Entry;

    .line 161
    .line 162
    if-nez v1, :cond_3

    .line 163
    .line 164
    const-string v1, ", "

    .line 165
    .line 166
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    :cond_3
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const/16 v1, 0x3d

    .line 177
    .line 178
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const/4 v1, 0x0

    .line 189
    goto :goto_1

    .line 190
    :cond_4
    const/16 v0, 0x7d

    .line 191
    .line 192
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    return-object v0

    .line 200
    :cond_5
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 201
    .line 202
    const-string v2, "size cannot be negative but was: "

    .line 203
    .line 204
    invoke-static {v0, v2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw v1

    .line 212
    nop

    .line 213
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final values()Ljava/util/Collection;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/cj2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/cj2;->x:Ljava/util/AbstractCollection;

    .line 7
    .line 8
    check-cast v0, Lׅ/lo2;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    move-object v0, p0

    .line 13
    check-cast v0, Lׅ/mo2;

    .line 14
    .line 15
    new-instance v1, Lׅ/lo2;

    .line 16
    .line 17
    iget-object v2, v0, Lׅ/mo2;->K:[Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    iget v0, v0, Lׅ/mo2;->H:I

    .line 21
    .line 22
    invoke-direct {v1, v3, v0, v2}, Lׅ/lo2;-><init>(II[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lׅ/cj2;->x:Ljava/util/AbstractCollection;

    .line 26
    .line 27
    move-object v0, v1

    .line 28
    :cond_0
    return-object v0

    .line 29
    :pswitch_0
    iget-object v0, p0, Lׅ/cj2;->x:Ljava/util/AbstractCollection;

    .line 30
    .line 31
    check-cast v0, Lׅ/sj2;

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    move-object v0, p0

    .line 36
    check-cast v0, Lׅ/tj2;

    .line 37
    .line 38
    new-instance v1, Lׅ/sj2;

    .line 39
    .line 40
    iget-object v2, v0, Lׅ/tj2;->K:[Ljava/lang/Object;

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    iget v0, v0, Lׅ/tj2;->H:I

    .line 44
    .line 45
    invoke-direct {v1, v3, v0, v2}, Lׅ/sj2;-><init>(II[Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iput-object v1, p0, Lׅ/cj2;->x:Ljava/util/AbstractCollection;

    .line 49
    .line 50
    move-object v0, v1

    .line 51
    :cond_1
    return-object v0

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
