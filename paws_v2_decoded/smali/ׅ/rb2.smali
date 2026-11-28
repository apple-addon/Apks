.class public abstract Lׅ/rb2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:Lkotlin/text/Regex;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lkotlin/text/Regex;

    .line 2
    .line 3
    const-string v1, "([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/rb2;->В:Lkotlin/text/Regex;

    .line 9
    .line 10
    return-void
.end method

.method public static final B(Ljava/lang/String;)Ljava/lang/String;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "<this>"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, ":"

    .line 9
    .line 10
    invoke-static {v1, v0}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/16 v2, 0x2e

    .line 15
    .line 16
    const/16 v3, 0x3a

    .line 17
    .line 18
    const/16 v4, 0xa

    .line 19
    .line 20
    const/4 v5, 0x4

    .line 21
    const/4 v6, -0x1

    .line 22
    const/4 v7, 0x1

    .line 23
    const/4 v8, 0x0

    .line 24
    if-eqz v1, :cond_12

    .line 25
    .line 26
    const-string v1, "["

    .line 27
    .line 28
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const-string v1, "]"

    .line 35
    .line 36
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    sub-int/2addr v1, v7

    .line 47
    invoke-static {v0, v7, v1}, Lׅ/rb2;->В(Ljava/lang/String;II)[B

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-static {v0, v8, v1}, Lׅ/rb2;->В(Ljava/lang/String;II)[B

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    :goto_0
    if-nez v1, :cond_1

    .line 61
    .line 62
    const/16 v18, 0x0

    .line 63
    .line 64
    goto/16 :goto_2b

    .line 65
    .line 66
    :cond_1
    array-length v9, v1

    .line 67
    const/16 v10, 0x10

    .line 68
    .line 69
    if-eq v9, v10, :cond_2

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    const/4 v9, 0x0

    .line 73
    :goto_1
    if-ge v9, v4, :cond_4

    .line 74
    .line 75
    aget-byte v11, v1, v9

    .line 76
    .line 77
    if-eqz v11, :cond_3

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    add-int/lit8 v9, v9, 0x1

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    aget-byte v4, v1, v4

    .line 84
    .line 85
    if-eq v4, v6, :cond_5

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_5
    const/16 v4, 0xb

    .line 89
    .line 90
    aget-byte v4, v1, v4

    .line 91
    .line 92
    if-eq v4, v6, :cond_6

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_6
    const/16 v4, 0xc

    .line 96
    .line 97
    invoke-static {v4, v10}, Lkotlin/text/CharsKt;->у(II)Lkotlin/ranges/IntRange;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    const-string v9, "indices"

    .line 102
    .line 103
    invoke-static {v4, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v4}, Lkotlin/ranges/IntRange;->isEmpty()Z

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    if-eqz v9, :cond_7

    .line 111
    .line 112
    new-array v1, v8, [B

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_7
    invoke-virtual {v4}, Lkotlin/ranges/IntRange;->getStart()Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 120
    .line 121
    .line 122
    move-result v9

    .line 123
    invoke-virtual {v4}, Lkotlin/ranges/IntRange;->getEndInclusive()Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    add-int/2addr v4, v7

    .line 132
    invoke-static {v9, v4, v1}, Lkotlin/collections/ArraysKt;->у(II[B)[B

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    :goto_2
    array-length v4, v1

    .line 137
    if-ne v4, v10, :cond_f

    .line 138
    .line 139
    const/4 v0, 0x0

    .line 140
    const/4 v2, 0x0

    .line 141
    :goto_3
    array-length v4, v1

    .line 142
    if-ge v0, v4, :cond_a

    .line 143
    .line 144
    move v4, v0

    .line 145
    :goto_4
    if-ge v4, v10, :cond_8

    .line 146
    .line 147
    aget-byte v7, v1, v4

    .line 148
    .line 149
    if-nez v7, :cond_8

    .line 150
    .line 151
    add-int/lit8 v7, v4, 0x1

    .line 152
    .line 153
    aget-byte v7, v1, v7

    .line 154
    .line 155
    if-nez v7, :cond_8

    .line 156
    .line 157
    add-int/lit8 v4, v4, 0x2

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_8
    sub-int v7, v4, v0

    .line 161
    .line 162
    if-le v7, v2, :cond_9

    .line 163
    .line 164
    if-lt v7, v5, :cond_9

    .line 165
    .line 166
    move v6, v0

    .line 167
    move v2, v7

    .line 168
    :cond_9
    add-int/lit8 v0, v4, 0x2

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_a
    new-instance v0, Lokio/Buffer;

    .line 172
    .line 173
    invoke-direct {v0}, Lokio/Buffer;-><init>()V

    .line 174
    .line 175
    .line 176
    :cond_b
    :goto_5
    array-length v4, v1

    .line 177
    if-ge v8, v4, :cond_e

    .line 178
    .line 179
    if-ne v8, v6, :cond_c

    .line 180
    .line 181
    invoke-virtual {v0, v3}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 182
    .line 183
    .line 184
    add-int/2addr v8, v2

    .line 185
    if-ne v8, v10, :cond_b

    .line 186
    .line 187
    invoke-virtual {v0, v3}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 188
    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_c
    if-lez v8, :cond_d

    .line 192
    .line 193
    invoke-virtual {v0, v3}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 194
    .line 195
    .line 196
    :cond_d
    aget-byte v4, v1, v8

    .line 197
    .line 198
    sget-object v5, Lׅ/tb2;->В:[B

    .line 199
    .line 200
    and-int/lit16 v4, v4, 0xff

    .line 201
    .line 202
    shl-int/lit8 v4, v4, 0x8

    .line 203
    .line 204
    add-int/lit8 v5, v8, 0x1

    .line 205
    .line 206
    aget-byte v5, v1, v5

    .line 207
    .line 208
    and-int/lit16 v5, v5, 0xff

    .line 209
    .line 210
    or-int/2addr v4, v5

    .line 211
    int-to-long v4, v4

    .line 212
    invoke-virtual {v0, v4, v5}, Lokio/Buffer;->writeHexadecimalUnsignedLong(J)Lokio/Buffer;

    .line 213
    .line 214
    .line 215
    add-int/lit8 v8, v8, 0x2

    .line 216
    .line 217
    goto :goto_5

    .line 218
    :cond_e
    invoke-virtual {v0}, Lokio/Buffer;->readUtf8()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    return-object v0

    .line 223
    :cond_f
    array-length v3, v1

    .line 224
    if-ne v3, v5, :cond_11

    .line 225
    .line 226
    array-length v0, v1

    .line 227
    if-ne v0, v5, :cond_10

    .line 228
    .line 229
    new-instance v0, Lokio/Buffer;

    .line 230
    .line 231
    invoke-direct {v0}, Lokio/Buffer;-><init>()V

    .line 232
    .line 233
    .line 234
    aget-byte v3, v1, v8

    .line 235
    .line 236
    sget-object v4, Lׅ/tb2;->В:[B

    .line 237
    .line 238
    and-int/lit16 v3, v3, 0xff

    .line 239
    .line 240
    int-to-long v3, v3

    .line 241
    invoke-virtual {v0, v3, v4}, Lokio/Buffer;->writeDecimalLong(J)Lokio/Buffer;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-virtual {v0, v2}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    aget-byte v3, v1, v7

    .line 250
    .line 251
    and-int/lit16 v3, v3, 0xff

    .line 252
    .line 253
    int-to-long v3, v3

    .line 254
    invoke-virtual {v0, v3, v4}, Lokio/Buffer;->writeDecimalLong(J)Lokio/Buffer;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {v0, v2}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    const/4 v3, 0x2

    .line 263
    aget-byte v3, v1, v3

    .line 264
    .line 265
    and-int/lit16 v3, v3, 0xff

    .line 266
    .line 267
    int-to-long v3, v3

    .line 268
    invoke-virtual {v0, v3, v4}, Lokio/Buffer;->writeDecimalLong(J)Lokio/Buffer;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {v0, v2}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    const/4 v2, 0x3

    .line 277
    aget-byte v1, v1, v2

    .line 278
    .line 279
    and-int/lit16 v1, v1, 0xff

    .line 280
    .line 281
    int-to-long v1, v1

    .line 282
    invoke-virtual {v0, v1, v2}, Lokio/Buffer;->writeDecimalLong(J)Lokio/Buffer;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-virtual {v0}, Lokio/Buffer;->readUtf8()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    return-object v0

    .line 291
    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 292
    .line 293
    const-string v1, "Failed requirement."

    .line 294
    .line 295
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    throw v0

    .line 299
    :cond_11
    new-instance v1, Ljava/lang/AssertionError;

    .line 300
    .line 301
    new-instance v2, Ljava/lang/StringBuilder;

    .line 302
    .line 303
    const-string v3, "Invalid IPv6 address: \'"

    .line 304
    .line 305
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    const/16 v0, 0x27

    .line 312
    .line 313
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    throw v1

    .line 324
    :cond_12
    new-instance v1, Lokio/Buffer;

    .line 325
    .line 326
    invoke-direct {v1}, Lokio/Buffer;-><init>()V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v1, v0}, Lokio/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/Buffer;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    new-instance v1, Lokio/Buffer;

    .line 334
    .line 335
    invoke-direct {v1}, Lokio/Buffer;-><init>()V

    .line 336
    .line 337
    .line 338
    :cond_13
    invoke-virtual {v0}, Lokio/Buffer;->exhausted()Z

    .line 339
    .line 340
    .line 341
    move-result v10

    .line 342
    if-nez v10, :cond_14

    .line 343
    .line 344
    invoke-virtual {v0}, Lokio/Buffer;->readUtf8CodePoint()I

    .line 345
    .line 346
    .line 347
    move-result v10

    .line 348
    invoke-static {}, Lokhttp3/internal/idn/IdnaMappingTableInstanceKt;->getIDNA_MAPPING_TABLE()Lokhttp3/internal/idn/IdnaMappingTable;

    .line 349
    .line 350
    .line 351
    move-result-object v11

    .line 352
    invoke-virtual {v11, v10, v1}, Lokhttp3/internal/idn/IdnaMappingTable;->map(ILokio/BufferedSink;)Z

    .line 353
    .line 354
    .line 355
    move-result v10

    .line 356
    if-nez v10, :cond_13

    .line 357
    .line 358
    const/4 v0, 0x0

    .line 359
    const/16 v18, 0x0

    .line 360
    .line 361
    const/16 v19, 0x1

    .line 362
    .line 363
    goto/16 :goto_27

    .line 364
    .line 365
    :cond_14
    invoke-virtual {v1}, Lokio/Buffer;->readUtf8()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    const-string v10, "string"

    .line 370
    .line 371
    invoke-static {v1, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    sget-object v11, Ljava/text/Normalizer$Form;->NFC:Ljava/text/Normalizer$Form;

    .line 375
    .line 376
    invoke-static {v1, v11}, Ljava/text/Normalizer;->normalize(Ljava/lang/CharSequence;Ljava/text/Normalizer$Form;)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    invoke-virtual {v0, v1}, Lokio/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/Buffer;

    .line 381
    .line 382
    .line 383
    sget-object v1, Lׅ/y81;->В:Lokio/ByteString;

    .line 384
    .line 385
    invoke-virtual {v0}, Lokio/Buffer;->readUtf8()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    invoke-static {v0, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    new-instance v10, Lokio/Buffer;

    .line 397
    .line 398
    invoke-direct {v10}, Lokio/Buffer;-><init>()V

    .line 399
    .line 400
    .line 401
    const/4 v11, 0x0

    .line 402
    :goto_6
    const/16 v12, 0x2d

    .line 403
    .line 404
    const v15, 0x7fffffff

    .line 405
    .line 406
    .line 407
    const/16 v16, 0xa

    .line 408
    .line 409
    const/16 v4, 0x24

    .line 410
    .line 411
    const/16 v17, 0x1a

    .line 412
    .line 413
    const/16 v18, 0x0

    .line 414
    .line 415
    if-ge v11, v1, :cond_2e

    .line 416
    .line 417
    invoke-static {v0, v2, v11, v5}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 418
    .line 419
    .line 420
    move-result v9

    .line 421
    if-ne v9, v6, :cond_15

    .line 422
    .line 423
    move v9, v1

    .line 424
    :cond_15
    const-string v13, "xn--"

    .line 425
    .line 426
    invoke-static {v11, v0, v5, v13}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 427
    .line 428
    .line 429
    move-result v13

    .line 430
    if-nez v13, :cond_16

    .line 431
    .line 432
    invoke-virtual {v10, v0, v11, v9}, Lokio/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/Buffer;

    .line 433
    .line 434
    .line 435
    const/16 v19, 0x1

    .line 436
    .line 437
    const v24, 0x7fffffff

    .line 438
    .line 439
    .line 440
    goto/16 :goto_12

    .line 441
    .line 442
    :cond_16
    add-int/lit8 v11, v11, 0x4

    .line 443
    .line 444
    new-instance v13, Ljava/util/ArrayList;

    .line 445
    .line 446
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 447
    .line 448
    .line 449
    const/16 v19, 0x1

    .line 450
    .line 451
    invoke-static {v0, v12, v9, v5}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 452
    .line 453
    .line 454
    move-result v7

    .line 455
    const/16 v8, 0x30

    .line 456
    .line 457
    const/16 v14, 0x5b

    .line 458
    .line 459
    const/16 v6, 0x7b

    .line 460
    .line 461
    const/16 v5, 0x41

    .line 462
    .line 463
    const/16 v2, 0x61

    .line 464
    .line 465
    if-lt v7, v11, :cond_1c

    .line 466
    .line 467
    :goto_7
    if-ge v11, v7, :cond_1b

    .line 468
    .line 469
    add-int/lit8 v21, v11, 0x1

    .line 470
    .line 471
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    .line 472
    .line 473
    .line 474
    move-result v11

    .line 475
    if-gt v2, v11, :cond_17

    .line 476
    .line 477
    if-ge v11, v6, :cond_17

    .line 478
    .line 479
    goto :goto_8

    .line 480
    :cond_17
    if-gt v5, v11, :cond_18

    .line 481
    .line 482
    if-ge v11, v14, :cond_18

    .line 483
    .line 484
    goto :goto_8

    .line 485
    :cond_18
    if-gt v8, v11, :cond_19

    .line 486
    .line 487
    if-ge v11, v3, :cond_19

    .line 488
    .line 489
    goto :goto_8

    .line 490
    :cond_19
    if-ne v11, v12, :cond_1a

    .line 491
    .line 492
    :goto_8
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 493
    .line 494
    .line 495
    move-result-object v11

    .line 496
    invoke-virtual {v13, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    move/from16 v11, v21

    .line 500
    .line 501
    goto :goto_7

    .line 502
    :cond_1a
    const v24, 0x7fffffff

    .line 503
    .line 504
    .line 505
    goto/16 :goto_10

    .line 506
    .line 507
    :cond_1b
    add-int/lit8 v11, v11, 0x1

    .line 508
    .line 509
    :cond_1c
    const/16 v7, 0x80

    .line 510
    .line 511
    const/16 v12, 0x48

    .line 512
    .line 513
    const/16 v21, 0x0

    .line 514
    .line 515
    :goto_9
    if-ge v11, v9, :cond_2c

    .line 516
    .line 517
    invoke-static {v4, v15}, Lkotlin/text/CharsKt;->у(II)Lkotlin/ranges/IntRange;

    .line 518
    .line 519
    .line 520
    move-result-object v3

    .line 521
    invoke-static {v3, v4}, Lkotlin/text/CharsKt;->x(Lkotlin/ranges/IntRange;I)Lkotlin/ranges/IntProgression;

    .line 522
    .line 523
    .line 524
    move-result-object v3

    .line 525
    invoke-virtual {v3}, Lkotlin/ranges/IntProgression;->getFirst()I

    .line 526
    .line 527
    .line 528
    move-result v4

    .line 529
    const v24, 0x7fffffff

    .line 530
    .line 531
    .line 532
    invoke-virtual {v3}, Lkotlin/ranges/IntProgression;->getLast()I

    .line 533
    .line 534
    .line 535
    move-result v15

    .line 536
    invoke-virtual {v3}, Lkotlin/ranges/IntProgression;->getStep()I

    .line 537
    .line 538
    .line 539
    move-result v3

    .line 540
    if-lez v3, :cond_1d

    .line 541
    .line 542
    if-le v4, v15, :cond_1e

    .line 543
    .line 544
    :cond_1d
    if-gez v3, :cond_27

    .line 545
    .line 546
    if-gt v15, v4, :cond_27

    .line 547
    .line 548
    :cond_1e
    move/from16 v25, v21

    .line 549
    .line 550
    const/16 v26, 0x1

    .line 551
    .line 552
    :goto_a
    if-ne v11, v9, :cond_1f

    .line 553
    .line 554
    goto/16 :goto_10

    .line 555
    .line 556
    :cond_1f
    add-int/lit8 v27, v11, 0x1

    .line 557
    .line 558
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    .line 559
    .line 560
    .line 561
    move-result v11

    .line 562
    if-gt v2, v11, :cond_20

    .line 563
    .line 564
    if-ge v11, v6, :cond_20

    .line 565
    .line 566
    add-int/lit8 v11, v11, -0x61

    .line 567
    .line 568
    :goto_b
    move/from16 v2, v26

    .line 569
    .line 570
    goto :goto_c

    .line 571
    :cond_20
    if-gt v5, v11, :cond_21

    .line 572
    .line 573
    if-ge v11, v14, :cond_21

    .line 574
    .line 575
    add-int/lit8 v11, v11, -0x41

    .line 576
    .line 577
    goto :goto_b

    .line 578
    :cond_21
    if-gt v8, v11, :cond_2a

    .line 579
    .line 580
    const/16 v2, 0x3a

    .line 581
    .line 582
    if-ge v11, v2, :cond_2a

    .line 583
    .line 584
    add-int/lit8 v11, v11, -0x16

    .line 585
    .line 586
    goto :goto_b

    .line 587
    :goto_c
    mul-int v26, v11, v2

    .line 588
    .line 589
    sub-int v5, v24, v26

    .line 590
    .line 591
    move/from16 v6, v25

    .line 592
    .line 593
    if-le v6, v5, :cond_22

    .line 594
    .line 595
    goto :goto_10

    .line 596
    :cond_22
    add-int v25, v6, v26

    .line 597
    .line 598
    if-gt v4, v12, :cond_23

    .line 599
    .line 600
    const/4 v5, 0x1

    .line 601
    goto :goto_d

    .line 602
    :cond_23
    add-int/lit8 v5, v12, 0x1a

    .line 603
    .line 604
    if-lt v4, v5, :cond_24

    .line 605
    .line 606
    const/16 v5, 0x1a

    .line 607
    .line 608
    goto :goto_d

    .line 609
    :cond_24
    sub-int v5, v4, v12

    .line 610
    .line 611
    :goto_d
    if-lt v11, v5, :cond_26

    .line 612
    .line 613
    rsub-int/lit8 v5, v5, 0x24

    .line 614
    .line 615
    div-int v6, v24, v5

    .line 616
    .line 617
    if-le v2, v6, :cond_25

    .line 618
    .line 619
    goto :goto_10

    .line 620
    :cond_25
    mul-int v26, v2, v5

    .line 621
    .line 622
    if-eq v4, v15, :cond_26

    .line 623
    .line 624
    add-int/2addr v4, v3

    .line 625
    move/from16 v11, v27

    .line 626
    .line 627
    const/16 v2, 0x61

    .line 628
    .line 629
    const/16 v5, 0x41

    .line 630
    .line 631
    const/16 v6, 0x7b

    .line 632
    .line 633
    goto :goto_a

    .line 634
    :cond_26
    move/from16 v11, v27

    .line 635
    .line 636
    goto :goto_e

    .line 637
    :cond_27
    move/from16 v25, v21

    .line 638
    .line 639
    :goto_e
    sub-int v2, v25, v21

    .line 640
    .line 641
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 642
    .line 643
    .line 644
    move-result v3

    .line 645
    add-int/lit8 v3, v3, 0x1

    .line 646
    .line 647
    if-nez v21, :cond_28

    .line 648
    .line 649
    const/4 v4, 0x1

    .line 650
    goto :goto_f

    .line 651
    :cond_28
    const/4 v4, 0x0

    .line 652
    :goto_f
    invoke-static {v2, v3, v4}, Lׅ/y81;->В(IIZ)I

    .line 653
    .line 654
    .line 655
    move-result v12

    .line 656
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 657
    .line 658
    .line 659
    move-result v2

    .line 660
    add-int/lit8 v2, v2, 0x1

    .line 661
    .line 662
    div-int v2, v25, v2

    .line 663
    .line 664
    sub-int v15, v24, v2

    .line 665
    .line 666
    if-le v7, v15, :cond_29

    .line 667
    .line 668
    goto :goto_10

    .line 669
    :cond_29
    add-int/2addr v7, v2

    .line 670
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 671
    .line 672
    .line 673
    move-result v2

    .line 674
    add-int/lit8 v2, v2, 0x1

    .line 675
    .line 676
    rem-int v2, v25, v2

    .line 677
    .line 678
    const v3, 0x10ffff

    .line 679
    .line 680
    .line 681
    if-le v7, v3, :cond_2b

    .line 682
    .line 683
    :cond_2a
    :goto_10
    move-object/from16 v0, v18

    .line 684
    .line 685
    goto :goto_13

    .line 686
    :cond_2b
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 687
    .line 688
    .line 689
    move-result-object v3

    .line 690
    invoke-virtual {v13, v2, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 691
    .line 692
    .line 693
    add-int/lit8 v21, v2, 0x1

    .line 694
    .line 695
    const/16 v2, 0x61

    .line 696
    .line 697
    const/16 v3, 0x3a

    .line 698
    .line 699
    const/16 v4, 0x24

    .line 700
    .line 701
    const/16 v5, 0x41

    .line 702
    .line 703
    const/16 v6, 0x7b

    .line 704
    .line 705
    const v15, 0x7fffffff

    .line 706
    .line 707
    .line 708
    goto/16 :goto_9

    .line 709
    .line 710
    :cond_2c
    const v24, 0x7fffffff

    .line 711
    .line 712
    .line 713
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 714
    .line 715
    .line 716
    move-result v2

    .line 717
    const/4 v3, 0x0

    .line 718
    :goto_11
    if-ge v3, v2, :cond_2d

    .line 719
    .line 720
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object v4

    .line 724
    add-int/lit8 v3, v3, 0x1

    .line 725
    .line 726
    check-cast v4, Ljava/lang/Number;

    .line 727
    .line 728
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 729
    .line 730
    .line 731
    move-result v4

    .line 732
    invoke-virtual {v10, v4}, Lokio/Buffer;->writeUtf8CodePoint(I)Lokio/Buffer;

    .line 733
    .line 734
    .line 735
    goto :goto_11

    .line 736
    :cond_2d
    :goto_12
    if-ge v9, v1, :cond_2f

    .line 737
    .line 738
    const/16 v2, 0x2e

    .line 739
    .line 740
    invoke-virtual {v10, v2}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 741
    .line 742
    .line 743
    add-int/lit8 v11, v9, 0x1

    .line 744
    .line 745
    const/16 v2, 0x2e

    .line 746
    .line 747
    const/16 v3, 0x3a

    .line 748
    .line 749
    const/16 v4, 0xa

    .line 750
    .line 751
    const/4 v5, 0x4

    .line 752
    const/4 v6, -0x1

    .line 753
    const/4 v7, 0x1

    .line 754
    const/4 v8, 0x0

    .line 755
    goto/16 :goto_6

    .line 756
    .line 757
    :cond_2e
    const/16 v19, 0x1

    .line 758
    .line 759
    const v24, 0x7fffffff

    .line 760
    .line 761
    .line 762
    :cond_2f
    invoke-virtual {v10}, Lokio/Buffer;->readUtf8()Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v0

    .line 766
    :goto_13
    if-nez v0, :cond_30

    .line 767
    .line 768
    :goto_14
    move-object/from16 v0, v18

    .line 769
    .line 770
    goto/16 :goto_27

    .line 771
    .line 772
    :cond_30
    sget-object v1, Ljava/text/Normalizer$Form;->NFC:Ljava/text/Normalizer$Form;

    .line 773
    .line 774
    invoke-static {v0, v1}, Ljava/text/Normalizer;->normalize(Ljava/lang/CharSequence;Ljava/text/Normalizer$Form;)Ljava/lang/String;

    .line 775
    .line 776
    .line 777
    move-result-object v1

    .line 778
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 779
    .line 780
    .line 781
    move-result v1

    .line 782
    if-nez v1, :cond_31

    .line 783
    .line 784
    goto :goto_14

    .line 785
    :cond_31
    sget-object v1, Lׅ/y81;->В:Lokio/ByteString;

    .line 786
    .line 787
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 788
    .line 789
    .line 790
    move-result v1

    .line 791
    new-instance v2, Lokio/Buffer;

    .line 792
    .line 793
    invoke-direct {v2}, Lokio/Buffer;-><init>()V

    .line 794
    .line 795
    .line 796
    const/4 v3, 0x0

    .line 797
    :goto_15
    if-ge v3, v1, :cond_50

    .line 798
    .line 799
    const/16 v4, 0x2e

    .line 800
    .line 801
    const/4 v5, 0x4

    .line 802
    invoke-static {v0, v4, v3, v5}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 803
    .line 804
    .line 805
    move-result v6

    .line 806
    const/4 v4, -0x1

    .line 807
    if-ne v6, v4, :cond_32

    .line 808
    .line 809
    move v6, v1

    .line 810
    :cond_32
    move v4, v3

    .line 811
    :goto_16
    if-ge v4, v6, :cond_4f

    .line 812
    .line 813
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 814
    .line 815
    .line 816
    move-result v5

    .line 817
    const/16 v7, 0x80

    .line 818
    .line 819
    if-lt v5, v7, :cond_4e

    .line 820
    .line 821
    sget-object v4, Lׅ/y81;->В:Lokio/ByteString;

    .line 822
    .line 823
    invoke-virtual {v2, v4}, Lokio/Buffer;->write(Lokio/ByteString;)Lokio/Buffer;

    .line 824
    .line 825
    .line 826
    new-instance v4, Ljava/util/ArrayList;

    .line 827
    .line 828
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 829
    .line 830
    .line 831
    :goto_17
    if-ge v3, v6, :cond_37

    .line 832
    .line 833
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 834
    .line 835
    .line 836
    move-result v5

    .line 837
    const v7, 0xd800

    .line 838
    .line 839
    .line 840
    if-gt v7, v5, :cond_36

    .line 841
    .line 842
    const v7, 0xe000

    .line 843
    .line 844
    .line 845
    if-ge v5, v7, :cond_36

    .line 846
    .line 847
    add-int/lit8 v7, v3, 0x1

    .line 848
    .line 849
    if-ge v7, v6, :cond_33

    .line 850
    .line 851
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 852
    .line 853
    .line 854
    move-result v8

    .line 855
    goto :goto_18

    .line 856
    :cond_33
    const/4 v8, 0x0

    .line 857
    :goto_18
    invoke-static {v5}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 858
    .line 859
    .line 860
    move-result v9

    .line 861
    if-nez v9, :cond_35

    .line 862
    .line 863
    invoke-static {v8}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 864
    .line 865
    .line 866
    move-result v9

    .line 867
    if-nez v9, :cond_34

    .line 868
    .line 869
    goto :goto_19

    .line 870
    :cond_34
    and-int/lit16 v3, v5, 0x3ff

    .line 871
    .line 872
    shl-int/lit8 v3, v3, 0xa

    .line 873
    .line 874
    and-int/lit16 v5, v8, 0x3ff

    .line 875
    .line 876
    or-int/2addr v3, v5

    .line 877
    const/high16 v5, 0x10000

    .line 878
    .line 879
    add-int/2addr v5, v3

    .line 880
    move v3, v7

    .line 881
    goto :goto_1a

    .line 882
    :cond_35
    :goto_19
    const/16 v5, 0x3f

    .line 883
    .line 884
    :cond_36
    :goto_1a
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 885
    .line 886
    .line 887
    move-result-object v5

    .line 888
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 889
    .line 890
    .line 891
    add-int/lit8 v3, v3, 0x1

    .line 892
    .line 893
    goto :goto_17

    .line 894
    :cond_37
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 895
    .line 896
    .line 897
    move-result v3

    .line 898
    const/4 v5, 0x0

    .line 899
    const/4 v7, 0x0

    .line 900
    :cond_38
    :goto_1b
    if-ge v7, v3, :cond_39

    .line 901
    .line 902
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 903
    .line 904
    .line 905
    move-result-object v8

    .line 906
    add-int/lit8 v7, v7, 0x1

    .line 907
    .line 908
    check-cast v8, Ljava/lang/Number;

    .line 909
    .line 910
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 911
    .line 912
    .line 913
    move-result v8

    .line 914
    const/16 v9, 0x80

    .line 915
    .line 916
    if-ge v8, v9, :cond_38

    .line 917
    .line 918
    invoke-virtual {v2, v8}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 919
    .line 920
    .line 921
    add-int/lit8 v5, v5, 0x1

    .line 922
    .line 923
    goto :goto_1b

    .line 924
    :cond_39
    const/16 v9, 0x80

    .line 925
    .line 926
    const/16 v7, 0x2d

    .line 927
    .line 928
    if-lez v5, :cond_3a

    .line 929
    .line 930
    invoke-virtual {v2, v7}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 931
    .line 932
    .line 933
    :cond_3a
    move v8, v5

    .line 934
    const/16 v3, 0x80

    .line 935
    .line 936
    const/4 v10, 0x0

    .line 937
    const/16 v11, 0x48

    .line 938
    .line 939
    :goto_1c
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 940
    .line 941
    .line 942
    move-result v12

    .line 943
    if-ge v8, v12, :cond_4d

    .line 944
    .line 945
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 946
    .line 947
    .line 948
    move-result-object v12

    .line 949
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 950
    .line 951
    .line 952
    move-result v13

    .line 953
    if-eqz v13, :cond_4c

    .line 954
    .line 955
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 956
    .line 957
    .line 958
    move-result-object v13

    .line 959
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 960
    .line 961
    .line 962
    move-result v14

    .line 963
    if-nez v14, :cond_3b

    .line 964
    .line 965
    goto :goto_1f

    .line 966
    :cond_3b
    move-object v14, v13

    .line 967
    check-cast v14, Ljava/lang/Number;

    .line 968
    .line 969
    invoke-virtual {v14}, Ljava/lang/Number;->intValue()I

    .line 970
    .line 971
    .line 972
    move-result v14

    .line 973
    if-lt v14, v3, :cond_3c

    .line 974
    .line 975
    goto :goto_1d

    .line 976
    :cond_3c
    const v14, 0x7fffffff

    .line 977
    .line 978
    .line 979
    :goto_1d
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 980
    .line 981
    .line 982
    move-result-object v15

    .line 983
    move-object/from16 v20, v15

    .line 984
    .line 985
    check-cast v20, Ljava/lang/Number;

    .line 986
    .line 987
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Number;->intValue()I

    .line 988
    .line 989
    .line 990
    move-result v7

    .line 991
    if-lt v7, v3, :cond_3d

    .line 992
    .line 993
    goto :goto_1e

    .line 994
    :cond_3d
    const v7, 0x7fffffff

    .line 995
    .line 996
    .line 997
    :goto_1e
    if-le v14, v7, :cond_3e

    .line 998
    .line 999
    move v14, v7

    .line 1000
    move-object v13, v15

    .line 1001
    :cond_3e
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v7

    .line 1005
    if-nez v7, :cond_4b

    .line 1006
    .line 1007
    :goto_1f
    check-cast v13, Ljava/lang/Number;

    .line 1008
    .line 1009
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 1010
    .line 1011
    .line 1012
    move-result v7

    .line 1013
    sub-int v3, v7, v3

    .line 1014
    .line 1015
    add-int/lit8 v12, v8, 0x1

    .line 1016
    .line 1017
    mul-int v12, v12, v3

    .line 1018
    .line 1019
    sub-int v15, v24, v12

    .line 1020
    .line 1021
    if-le v10, v15, :cond_3f

    .line 1022
    .line 1023
    goto :goto_21

    .line 1024
    :cond_3f
    add-int/2addr v10, v12

    .line 1025
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 1026
    .line 1027
    .line 1028
    move-result v3

    .line 1029
    const/4 v12, 0x0

    .line 1030
    :goto_20
    if-ge v12, v3, :cond_4a

    .line 1031
    .line 1032
    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v13

    .line 1036
    add-int/lit8 v12, v12, 0x1

    .line 1037
    .line 1038
    check-cast v13, Ljava/lang/Number;

    .line 1039
    .line 1040
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 1041
    .line 1042
    .line 1043
    move-result v13

    .line 1044
    if-ge v13, v7, :cond_42

    .line 1045
    .line 1046
    const v15, 0x7fffffff

    .line 1047
    .line 1048
    .line 1049
    if-ne v10, v15, :cond_40

    .line 1050
    .line 1051
    :goto_21
    goto/16 :goto_14

    .line 1052
    .line 1053
    :cond_40
    add-int/lit8 v10, v10, 0x1

    .line 1054
    .line 1055
    :cond_41
    :goto_22
    const v24, 0x7fffffff

    .line 1056
    .line 1057
    .line 1058
    goto :goto_20

    .line 1059
    :cond_42
    const v15, 0x7fffffff

    .line 1060
    .line 1061
    .line 1062
    if-ne v13, v7, :cond_41

    .line 1063
    .line 1064
    const/16 v13, 0x24

    .line 1065
    .line 1066
    invoke-static {v13, v15}, Lkotlin/text/CharsKt;->у(II)Lkotlin/ranges/IntRange;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v14

    .line 1070
    invoke-static {v14, v13}, Lkotlin/text/CharsKt;->x(Lkotlin/ranges/IntRange;I)Lkotlin/ranges/IntProgression;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v14

    .line 1074
    invoke-virtual {v14}, Lkotlin/ranges/IntProgression;->getFirst()I

    .line 1075
    .line 1076
    .line 1077
    move-result v9

    .line 1078
    invoke-virtual {v14}, Lkotlin/ranges/IntProgression;->getLast()I

    .line 1079
    .line 1080
    .line 1081
    move-result v13

    .line 1082
    invoke-virtual {v14}, Lkotlin/ranges/IntProgression;->getStep()I

    .line 1083
    .line 1084
    .line 1085
    move-result v14

    .line 1086
    if-lez v14, :cond_43

    .line 1087
    .line 1088
    if-le v9, v13, :cond_44

    .line 1089
    .line 1090
    :cond_43
    if-gez v14, :cond_47

    .line 1091
    .line 1092
    if-gt v13, v9, :cond_47

    .line 1093
    .line 1094
    :cond_44
    move v15, v10

    .line 1095
    :goto_23
    if-gt v9, v11, :cond_45

    .line 1096
    .line 1097
    move/from16 v21, v3

    .line 1098
    .line 1099
    const/4 v3, 0x1

    .line 1100
    goto :goto_24

    .line 1101
    :cond_45
    move/from16 v21, v3

    .line 1102
    .line 1103
    add-int/lit8 v3, v11, 0x1a

    .line 1104
    .line 1105
    if-lt v9, v3, :cond_46

    .line 1106
    .line 1107
    const/16 v3, 0x1a

    .line 1108
    .line 1109
    goto :goto_24

    .line 1110
    :cond_46
    sub-int v3, v9, v11

    .line 1111
    .line 1112
    :goto_24
    if-lt v15, v3, :cond_48

    .line 1113
    .line 1114
    sub-int/2addr v15, v3

    .line 1115
    rsub-int/lit8 v22, v3, 0x24

    .line 1116
    .line 1117
    rem-int v25, v15, v22

    .line 1118
    .line 1119
    add-int v25, v25, v3

    .line 1120
    .line 1121
    invoke-static/range {v25 .. v25}, Lׅ/y81;->B(I)I

    .line 1122
    .line 1123
    .line 1124
    move-result v3

    .line 1125
    invoke-virtual {v2, v3}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 1126
    .line 1127
    .line 1128
    div-int v15, v15, v22

    .line 1129
    .line 1130
    if-eq v9, v13, :cond_48

    .line 1131
    .line 1132
    add-int/2addr v9, v14

    .line 1133
    move/from16 v3, v21

    .line 1134
    .line 1135
    goto :goto_23

    .line 1136
    :cond_47
    move/from16 v21, v3

    .line 1137
    .line 1138
    move v15, v10

    .line 1139
    :cond_48
    invoke-static {v15}, Lׅ/y81;->B(I)I

    .line 1140
    .line 1141
    .line 1142
    move-result v3

    .line 1143
    invoke-virtual {v2, v3}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 1144
    .line 1145
    .line 1146
    add-int/lit8 v3, v8, 0x1

    .line 1147
    .line 1148
    if-ne v8, v5, :cond_49

    .line 1149
    .line 1150
    const/4 v8, 0x1

    .line 1151
    goto :goto_25

    .line 1152
    :cond_49
    const/4 v8, 0x0

    .line 1153
    :goto_25
    invoke-static {v10, v3, v8}, Lׅ/y81;->В(IIZ)I

    .line 1154
    .line 1155
    .line 1156
    move-result v11

    .line 1157
    move v8, v3

    .line 1158
    move/from16 v3, v21

    .line 1159
    .line 1160
    const/16 v9, 0x80

    .line 1161
    .line 1162
    const/4 v10, 0x0

    .line 1163
    goto :goto_22

    .line 1164
    :cond_4a
    add-int/lit8 v10, v10, 0x1

    .line 1165
    .line 1166
    add-int/lit8 v3, v7, 0x1

    .line 1167
    .line 1168
    const/16 v7, 0x2d

    .line 1169
    .line 1170
    const/16 v9, 0x80

    .line 1171
    .line 1172
    const v24, 0x7fffffff

    .line 1173
    .line 1174
    .line 1175
    goto/16 :goto_1c

    .line 1176
    .line 1177
    :cond_4b
    const/16 v23, 0x24

    .line 1178
    .line 1179
    const/16 v7, 0x2d

    .line 1180
    .line 1181
    const v24, 0x7fffffff

    .line 1182
    .line 1183
    .line 1184
    goto/16 :goto_1d

    .line 1185
    .line 1186
    :cond_4c
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1187
    .line 1188
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1189
    .line 1190
    .line 1191
    throw v0

    .line 1192
    :cond_4d
    const/16 v23, 0x24

    .line 1193
    .line 1194
    goto :goto_26

    .line 1195
    :cond_4e
    const/16 v23, 0x24

    .line 1196
    .line 1197
    add-int/lit8 v4, v4, 0x1

    .line 1198
    .line 1199
    const v24, 0x7fffffff

    .line 1200
    .line 1201
    .line 1202
    goto/16 :goto_16

    .line 1203
    .line 1204
    :cond_4f
    const/16 v23, 0x24

    .line 1205
    .line 1206
    invoke-virtual {v2, v0, v3, v6}, Lokio/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/Buffer;

    .line 1207
    .line 1208
    .line 1209
    :goto_26
    if-ge v6, v1, :cond_50

    .line 1210
    .line 1211
    const/16 v4, 0x2e

    .line 1212
    .line 1213
    invoke-virtual {v2, v4}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 1214
    .line 1215
    .line 1216
    add-int/lit8 v3, v6, 0x1

    .line 1217
    .line 1218
    const v24, 0x7fffffff

    .line 1219
    .line 1220
    .line 1221
    goto/16 :goto_15

    .line 1222
    .line 1223
    :cond_50
    invoke-virtual {v2}, Lokio/Buffer;->readUtf8()Ljava/lang/String;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v0

    .line 1227
    :goto_27
    if-nez v0, :cond_51

    .line 1228
    .line 1229
    goto :goto_2b

    .line 1230
    :cond_51
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1231
    .line 1232
    .line 1233
    move-result v1

    .line 1234
    if-nez v1, :cond_52

    .line 1235
    .line 1236
    goto :goto_2b

    .line 1237
    :cond_52
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1238
    .line 1239
    .line 1240
    move-result v1

    .line 1241
    const/4 v2, 0x0

    .line 1242
    :goto_28
    if-ge v2, v1, :cond_55

    .line 1243
    .line 1244
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 1245
    .line 1246
    .line 1247
    move-result v3

    .line 1248
    const/16 v4, 0x1f

    .line 1249
    .line 1250
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 1251
    .line 1252
    .line 1253
    move-result v4

    .line 1254
    if-lez v4, :cond_58

    .line 1255
    .line 1256
    const/16 v4, 0x7f

    .line 1257
    .line 1258
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 1259
    .line 1260
    .line 1261
    move-result v4

    .line 1262
    if-ltz v4, :cond_53

    .line 1263
    .line 1264
    goto :goto_2b

    .line 1265
    :cond_53
    const-string v4, " #%/:?@[\\]"

    .line 1266
    .line 1267
    const/4 v5, 0x6

    .line 1268
    const/4 v6, 0x0

    .line 1269
    invoke-static {v4, v3, v6, v5}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 1270
    .line 1271
    .line 1272
    move-result v3

    .line 1273
    const/4 v4, -0x1

    .line 1274
    if-eq v3, v4, :cond_54

    .line 1275
    .line 1276
    goto :goto_2b

    .line 1277
    :cond_54
    add-int/lit8 v2, v2, 0x1

    .line 1278
    .line 1279
    goto :goto_28

    .line 1280
    :cond_55
    const/4 v6, 0x0

    .line 1281
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1282
    .line 1283
    .line 1284
    move-result v1

    .line 1285
    const/4 v2, 0x1

    .line 1286
    if-gt v2, v1, :cond_58

    .line 1287
    .line 1288
    const/16 v3, 0xfe

    .line 1289
    .line 1290
    if-ge v1, v3, :cond_58

    .line 1291
    .line 1292
    const/16 v4, 0x2e

    .line 1293
    .line 1294
    const/4 v5, 0x4

    .line 1295
    const/4 v8, 0x0

    .line 1296
    :goto_29
    invoke-static {v0, v4, v8, v5}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 1297
    .line 1298
    .line 1299
    move-result v1

    .line 1300
    const/4 v3, -0x1

    .line 1301
    if-ne v1, v3, :cond_56

    .line 1302
    .line 1303
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1304
    .line 1305
    .line 1306
    move-result v6

    .line 1307
    sub-int/2addr v6, v8

    .line 1308
    goto :goto_2a

    .line 1309
    :cond_56
    sub-int v6, v1, v8

    .line 1310
    .line 1311
    :goto_2a
    if-gt v2, v6, :cond_58

    .line 1312
    .line 1313
    const/16 v7, 0x40

    .line 1314
    .line 1315
    if-ge v6, v7, :cond_58

    .line 1316
    .line 1317
    if-eq v1, v3, :cond_57

    .line 1318
    .line 1319
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1320
    .line 1321
    .line 1322
    move-result v6

    .line 1323
    sub-int/2addr v6, v2

    .line 1324
    if-eq v1, v6, :cond_57

    .line 1325
    .line 1326
    add-int/lit8 v8, v1, 0x1

    .line 1327
    .line 1328
    goto :goto_29

    .line 1329
    :cond_57
    return-object v0

    .line 1330
    :cond_58
    :goto_2b
    return-object v18
.end method

.method public static final В(Ljava/lang/String;II)[B
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "input"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/16 v2, 0x10

    .line 11
    .line 12
    new-array v3, v2, [B

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, -0x1

    .line 16
    move/from16 v6, p1

    .line 17
    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v8, -0x1

    .line 20
    const/4 v9, -0x1

    .line 21
    :goto_0
    if-ge v6, v1, :cond_11

    .line 22
    .line 23
    if-ne v7, v2, :cond_0

    .line 24
    .line 25
    goto/16 :goto_7

    .line 26
    .line 27
    :cond_0
    add-int/lit8 v10, v6, 0x2

    .line 28
    .line 29
    const/16 v11, 0xff

    .line 30
    .line 31
    if-gt v10, v1, :cond_3

    .line 32
    .line 33
    const-string v12, "::"

    .line 34
    .line 35
    invoke-static {v6, v0, v12}, Lkotlin/text/StringsKt;->k(ILjava/lang/String;Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v12

    .line 39
    if-eqz v12, :cond_3

    .line 40
    .line 41
    if-eq v8, v5, :cond_1

    .line 42
    .line 43
    goto/16 :goto_7

    .line 44
    .line 45
    :cond_1
    add-int/lit8 v7, v7, 0x2

    .line 46
    .line 47
    move v8, v7

    .line 48
    if-ne v10, v1, :cond_2

    .line 49
    .line 50
    goto/16 :goto_6

    .line 51
    .line 52
    :cond_2
    move v9, v10

    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_3
    if-eqz v7, :cond_4

    .line 56
    .line 57
    const-string v10, ":"

    .line 58
    .line 59
    invoke-static {v6, v0, v10}, Lkotlin/text/StringsKt;->k(ILjava/lang/String;Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v10

    .line 63
    if-eqz v10, :cond_5

    .line 64
    .line 65
    add-int/lit8 v6, v6, 0x1

    .line 66
    .line 67
    :cond_4
    move v9, v6

    .line 68
    goto/16 :goto_4

    .line 69
    .line 70
    :cond_5
    const-string v10, "."

    .line 71
    .line 72
    invoke-static {v6, v0, v10}, Lkotlin/text/StringsKt;->k(ILjava/lang/String;Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-eqz v6, :cond_12

    .line 77
    .line 78
    add-int/lit8 v6, v7, -0x2

    .line 79
    .line 80
    move v10, v6

    .line 81
    :goto_1
    if-ge v9, v1, :cond_e

    .line 82
    .line 83
    if-ne v10, v2, :cond_6

    .line 84
    .line 85
    goto/16 :goto_7

    .line 86
    .line 87
    :cond_6
    if-eq v10, v6, :cond_8

    .line 88
    .line 89
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 90
    .line 91
    .line 92
    move-result v12

    .line 93
    const/16 v13, 0x2e

    .line 94
    .line 95
    if-eq v12, v13, :cond_7

    .line 96
    .line 97
    goto/16 :goto_7

    .line 98
    .line 99
    :cond_7
    add-int/lit8 v9, v9, 0x1

    .line 100
    .line 101
    :cond_8
    move v12, v9

    .line 102
    const/4 v13, 0x0

    .line 103
    :goto_2
    if-ge v12, v1, :cond_c

    .line 104
    .line 105
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    const/16 v15, 0x30

    .line 110
    .line 111
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 112
    .line 113
    .line 114
    move-result v16

    .line 115
    if-ltz v16, :cond_c

    .line 116
    .line 117
    const/16 p1, 0x30

    .line 118
    .line 119
    const/16 v15, 0x39

    .line 120
    .line 121
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 122
    .line 123
    .line 124
    move-result v15

    .line 125
    if-lez v15, :cond_9

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_9
    if-nez v13, :cond_a

    .line 129
    .line 130
    if-eq v9, v12, :cond_a

    .line 131
    .line 132
    goto :goto_7

    .line 133
    :cond_a
    mul-int/lit8 v13, v13, 0xa

    .line 134
    .line 135
    add-int/2addr v13, v14

    .line 136
    add-int/lit8 v13, v13, -0x30

    .line 137
    .line 138
    if-le v13, v11, :cond_b

    .line 139
    .line 140
    goto :goto_7

    .line 141
    :cond_b
    add-int/lit8 v12, v12, 0x1

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_c
    :goto_3
    sub-int v9, v12, v9

    .line 145
    .line 146
    if-nez v9, :cond_d

    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_d
    add-int/lit8 v9, v10, 0x1

    .line 150
    .line 151
    int-to-byte v13, v13

    .line 152
    aput-byte v13, v3, v10

    .line 153
    .line 154
    move v10, v9

    .line 155
    move v9, v12

    .line 156
    goto :goto_1

    .line 157
    :cond_e
    add-int/lit8 v0, v7, 0x2

    .line 158
    .line 159
    if-ne v10, v0, :cond_12

    .line 160
    .line 161
    add-int/lit8 v7, v7, 0x2

    .line 162
    .line 163
    goto :goto_6

    .line 164
    :goto_4
    move v6, v9

    .line 165
    const/4 v10, 0x0

    .line 166
    :goto_5
    if-ge v6, v1, :cond_f

    .line 167
    .line 168
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 169
    .line 170
    .line 171
    move-result v12

    .line 172
    invoke-static {v12}, Lׅ/tb2;->H(C)I

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    if-eq v12, v5, :cond_f

    .line 177
    .line 178
    shl-int/lit8 v10, v10, 0x4

    .line 179
    .line 180
    add-int/2addr v10, v12

    .line 181
    add-int/lit8 v6, v6, 0x1

    .line 182
    .line 183
    goto :goto_5

    .line 184
    :cond_f
    sub-int v12, v6, v9

    .line 185
    .line 186
    if-eqz v12, :cond_12

    .line 187
    .line 188
    const/4 v13, 0x4

    .line 189
    if-le v12, v13, :cond_10

    .line 190
    .line 191
    goto :goto_7

    .line 192
    :cond_10
    add-int/lit8 v12, v7, 0x1

    .line 193
    .line 194
    ushr-int/lit8 v13, v10, 0x8

    .line 195
    .line 196
    and-int/2addr v11, v13

    .line 197
    int-to-byte v11, v11

    .line 198
    aput-byte v11, v3, v7

    .line 199
    .line 200
    add-int/lit8 v7, v7, 0x2

    .line 201
    .line 202
    and-int/lit16 v10, v10, 0xff

    .line 203
    .line 204
    int-to-byte v10, v10

    .line 205
    aput-byte v10, v3, v12

    .line 206
    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :cond_11
    :goto_6
    if-eq v7, v2, :cond_14

    .line 210
    .line 211
    if-ne v8, v5, :cond_13

    .line 212
    .line 213
    :cond_12
    :goto_7
    const/4 v0, 0x0

    .line 214
    return-object v0

    .line 215
    :cond_13
    sub-int v0, v7, v8

    .line 216
    .line 217
    rsub-int/lit8 v0, v0, 0x10

    .line 218
    .line 219
    invoke-static {v3, v0, v3, v8, v7}, Lkotlin/collections/ArraysKt;->x([BI[BII)V

    .line 220
    .line 221
    .line 222
    sub-int/2addr v2, v7

    .line 223
    add-int/2addr v2, v8

    .line 224
    invoke-static {v3, v8, v2, v4}, Ljava/util/Arrays;->fill([BIIB)V

    .line 225
    .line 226
    .line 227
    :cond_14
    return-object v3
.end method
