.class public final Lokhttp3/CacheControl$Companion;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/CacheControl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final parse(Lokhttp3/Headers;)Lokhttp3/CacheControl;
    .locals 26

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "headers"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lokhttp3/Headers;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x1

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v10, 0x0

    .line 17
    const/4 v11, -0x1

    .line 18
    const/4 v12, -0x1

    .line 19
    const/4 v13, 0x0

    .line 20
    const/4 v14, 0x0

    .line 21
    const/4 v15, 0x0

    .line 22
    const/16 v16, -0x1

    .line 23
    .line 24
    const/16 v17, -0x1

    .line 25
    .line 26
    const/16 v18, 0x0

    .line 27
    .line 28
    const/16 v19, 0x0

    .line 29
    .line 30
    const/16 v20, 0x0

    .line 31
    .line 32
    :goto_0
    if-ge v6, v1, :cond_18

    .line 33
    .line 34
    invoke-virtual {v0, v6}, Lokhttp3/Headers;->name(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const/16 v22, 0x1

    .line 39
    .line 40
    invoke-virtual {v0, v6}, Lokhttp3/Headers;->value(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    const-string v5, "Cache-Control"

    .line 45
    .line 46
    invoke-static {v2, v5}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_1

    .line 51
    .line 52
    if-eqz v8, :cond_0

    .line 53
    .line 54
    :goto_1
    const/4 v7, 0x0

    .line 55
    goto :goto_2

    .line 56
    :cond_0
    move-object v8, v4

    .line 57
    goto :goto_2

    .line 58
    :cond_1
    const-string v5, "Pragma"

    .line 59
    .line 60
    invoke-static {v2, v5}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_17

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :goto_2
    const/4 v2, 0x0

    .line 68
    :goto_3
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-ge v2, v5, :cond_17

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    move v3, v2

    .line 79
    :goto_4
    if-ge v3, v5, :cond_3

    .line 80
    .line 81
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    move/from16 v23, v1

    .line 86
    .line 87
    const-string v1, "=,;"

    .line 88
    .line 89
    invoke-static {v1, v0}, Lkotlin/text/StringsKt;->х(Ljava/lang/CharSequence;C)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_2

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 97
    .line 98
    move-object/from16 v0, p1

    .line 99
    .line 100
    move/from16 v1, v23

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_3
    move/from16 v23, v1

    .line 104
    .line 105
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    :goto_5
    invoke-virtual {v4, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-eq v3, v1, :cond_a

    .line 126
    .line 127
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    const/16 v2, 0x2c

    .line 132
    .line 133
    if-eq v1, v2, :cond_a

    .line 134
    .line 135
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    const/16 v2, 0x3b

    .line 140
    .line 141
    if-ne v1, v2, :cond_4

    .line 142
    .line 143
    goto/16 :goto_a

    .line 144
    .line 145
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 146
    .line 147
    sget-object v1, Lׅ/fc2;->В:[B

    .line 148
    .line 149
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    :goto_6
    if-ge v3, v1, :cond_6

    .line 154
    .line 155
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    const/16 v5, 0x20

    .line 160
    .line 161
    if-eq v2, v5, :cond_5

    .line 162
    .line 163
    const/16 v5, 0x9

    .line 164
    .line 165
    if-eq v2, v5, :cond_5

    .line 166
    .line 167
    goto :goto_7

    .line 168
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 169
    .line 170
    goto :goto_6

    .line 171
    :cond_6
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    :goto_7
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-ge v3, v1, :cond_7

    .line 180
    .line 181
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    const/16 v2, 0x22

    .line 186
    .line 187
    if-ne v1, v2, :cond_7

    .line 188
    .line 189
    add-int/lit8 v3, v3, 0x1

    .line 190
    .line 191
    const/4 v1, 0x4

    .line 192
    invoke-static {v4, v2, v3, v1}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    invoke-virtual {v4, v3, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    add-int/lit8 v1, v1, 0x1

    .line 201
    .line 202
    goto :goto_b

    .line 203
    :cond_7
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    move v2, v3

    .line 208
    :goto_8
    if-ge v2, v1, :cond_9

    .line 209
    .line 210
    invoke-virtual {v4, v2}, Ljava/lang/String;->charAt(I)C

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    move/from16 v24, v1

    .line 215
    .line 216
    const-string v1, ",;"

    .line 217
    .line 218
    invoke-static {v1, v5}, Lkotlin/text/StringsKt;->х(Ljava/lang/CharSequence;C)Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    if-eqz v1, :cond_8

    .line 223
    .line 224
    goto :goto_9

    .line 225
    :cond_8
    add-int/lit8 v2, v2, 0x1

    .line 226
    .line 227
    move/from16 v1, v24

    .line 228
    .line 229
    goto :goto_8

    .line 230
    :cond_9
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 231
    .line 232
    .line 233
    move-result v2

    .line 234
    :goto_9
    invoke-virtual {v4, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    move/from16 v25, v2

    .line 247
    .line 248
    move-object v2, v1

    .line 249
    move/from16 v1, v25

    .line 250
    .line 251
    goto :goto_b

    .line 252
    :cond_a
    :goto_a
    add-int/lit8 v3, v3, 0x1

    .line 253
    .line 254
    move v1, v3

    .line 255
    const/4 v2, 0x0

    .line 256
    :goto_b
    const-string v3, "no-cache"

    .line 257
    .line 258
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    if-eqz v3, :cond_b

    .line 263
    .line 264
    move-object/from16 v0, p1

    .line 265
    .line 266
    move v2, v1

    .line 267
    move/from16 v1, v23

    .line 268
    .line 269
    const/4 v9, 0x1

    .line 270
    goto/16 :goto_3

    .line 271
    .line 272
    :cond_b
    const-string v3, "no-store"

    .line 273
    .line 274
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    if-eqz v3, :cond_c

    .line 279
    .line 280
    move-object/from16 v0, p1

    .line 281
    .line 282
    move v2, v1

    .line 283
    move/from16 v1, v23

    .line 284
    .line 285
    const/4 v10, 0x1

    .line 286
    goto/16 :goto_3

    .line 287
    .line 288
    :cond_c
    const-string v3, "max-age"

    .line 289
    .line 290
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 291
    .line 292
    .line 293
    move-result v3

    .line 294
    if-eqz v3, :cond_e

    .line 295
    .line 296
    const/4 v3, -0x1

    .line 297
    invoke-static {v3, v2}, Lׅ/fc2;->р(ILjava/lang/String;)I

    .line 298
    .line 299
    .line 300
    move-result v11

    .line 301
    :cond_d
    :goto_c
    move-object/from16 v0, p1

    .line 302
    .line 303
    move v2, v1

    .line 304
    move/from16 v1, v23

    .line 305
    .line 306
    goto/16 :goto_3

    .line 307
    .line 308
    :cond_e
    const/4 v3, -0x1

    .line 309
    const-string v5, "s-maxage"

    .line 310
    .line 311
    invoke-static {v5, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 312
    .line 313
    .line 314
    move-result v5

    .line 315
    if-eqz v5, :cond_f

    .line 316
    .line 317
    invoke-static {v3, v2}, Lׅ/fc2;->р(ILjava/lang/String;)I

    .line 318
    .line 319
    .line 320
    move-result v12

    .line 321
    goto :goto_c

    .line 322
    :cond_f
    const-string v3, "private"

    .line 323
    .line 324
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 325
    .line 326
    .line 327
    move-result v3

    .line 328
    if-eqz v3, :cond_10

    .line 329
    .line 330
    move-object/from16 v0, p1

    .line 331
    .line 332
    move v2, v1

    .line 333
    move/from16 v1, v23

    .line 334
    .line 335
    const/4 v13, 0x1

    .line 336
    goto/16 :goto_3

    .line 337
    .line 338
    :cond_10
    const-string v3, "public"

    .line 339
    .line 340
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 341
    .line 342
    .line 343
    move-result v3

    .line 344
    if-eqz v3, :cond_11

    .line 345
    .line 346
    move-object/from16 v0, p1

    .line 347
    .line 348
    move v2, v1

    .line 349
    move/from16 v1, v23

    .line 350
    .line 351
    const/4 v14, 0x1

    .line 352
    goto/16 :goto_3

    .line 353
    .line 354
    :cond_11
    const-string v3, "must-revalidate"

    .line 355
    .line 356
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 357
    .line 358
    .line 359
    move-result v3

    .line 360
    if-eqz v3, :cond_12

    .line 361
    .line 362
    move-object/from16 v0, p1

    .line 363
    .line 364
    move v2, v1

    .line 365
    move/from16 v1, v23

    .line 366
    .line 367
    const/4 v15, 0x1

    .line 368
    goto/16 :goto_3

    .line 369
    .line 370
    :cond_12
    const-string v3, "max-stale"

    .line 371
    .line 372
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 373
    .line 374
    .line 375
    move-result v3

    .line 376
    if-eqz v3, :cond_13

    .line 377
    .line 378
    const v0, 0x7fffffff

    .line 379
    .line 380
    .line 381
    invoke-static {v0, v2}, Lׅ/fc2;->р(ILjava/lang/String;)I

    .line 382
    .line 383
    .line 384
    move-result v16

    .line 385
    goto :goto_c

    .line 386
    :cond_13
    const-string v3, "min-fresh"

    .line 387
    .line 388
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 389
    .line 390
    .line 391
    move-result v3

    .line 392
    if-eqz v3, :cond_14

    .line 393
    .line 394
    const/4 v3, -0x1

    .line 395
    invoke-static {v3, v2}, Lׅ/fc2;->р(ILjava/lang/String;)I

    .line 396
    .line 397
    .line 398
    move-result v17

    .line 399
    goto :goto_c

    .line 400
    :cond_14
    const/4 v3, -0x1

    .line 401
    const-string v2, "only-if-cached"

    .line 402
    .line 403
    invoke-static {v2, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    if-eqz v2, :cond_15

    .line 408
    .line 409
    move-object/from16 v0, p1

    .line 410
    .line 411
    move v2, v1

    .line 412
    move/from16 v1, v23

    .line 413
    .line 414
    const/16 v18, 0x1

    .line 415
    .line 416
    goto/16 :goto_3

    .line 417
    .line 418
    :cond_15
    const-string v2, "no-transform"

    .line 419
    .line 420
    invoke-static {v2, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 421
    .line 422
    .line 423
    move-result v2

    .line 424
    if-eqz v2, :cond_16

    .line 425
    .line 426
    move-object/from16 v0, p1

    .line 427
    .line 428
    move v2, v1

    .line 429
    move/from16 v1, v23

    .line 430
    .line 431
    const/16 v19, 0x1

    .line 432
    .line 433
    goto/16 :goto_3

    .line 434
    .line 435
    :cond_16
    const-string v2, "immutable"

    .line 436
    .line 437
    invoke-static {v2, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 438
    .line 439
    .line 440
    move-result v0

    .line 441
    if-eqz v0, :cond_d

    .line 442
    .line 443
    move-object/from16 v0, p1

    .line 444
    .line 445
    move v2, v1

    .line 446
    move/from16 v1, v23

    .line 447
    .line 448
    const/16 v20, 0x1

    .line 449
    .line 450
    goto/16 :goto_3

    .line 451
    .line 452
    :cond_17
    move/from16 v23, v1

    .line 453
    .line 454
    const/4 v3, -0x1

    .line 455
    add-int/lit8 v6, v6, 0x1

    .line 456
    .line 457
    move-object/from16 v0, p1

    .line 458
    .line 459
    move/from16 v1, v23

    .line 460
    .line 461
    goto/16 :goto_0

    .line 462
    .line 463
    :cond_18
    if-nez v7, :cond_19

    .line 464
    .line 465
    const/16 v21, 0x0

    .line 466
    .line 467
    goto :goto_d

    .line 468
    :cond_19
    move-object/from16 v21, v8

    .line 469
    .line 470
    :goto_d
    new-instance v8, Lokhttp3/CacheControl;

    .line 471
    .line 472
    invoke-direct/range {v8 .. v21}, Lokhttp3/CacheControl;-><init>(ZZIIZZZIIZZZLjava/lang/String;)V

    .line 473
    .line 474
    .line 475
    return-object v8
.end method
