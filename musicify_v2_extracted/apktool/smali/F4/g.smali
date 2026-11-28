.class public final LF4/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw4/n;


# instance fields
.field public final a:LC3/K;

.field public final b:LF4/b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/K;

    .line 5
    .line 6
    invoke-direct {v0}, LC3/K;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LF4/g;->a:LC3/K;

    .line 10
    .line 11
    new-instance v0, LF4/b;

    .line 12
    .line 13
    invoke-direct {v0}, LF4/b;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LF4/g;->b:LF4/b;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final b([BIILw4/n$b;LC3/o;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lw4/n$b;",
            "LC3/o<",
            "Lw4/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, -0x1

    .line 8
    const/4 v5, 0x1

    .line 9
    add-int v6, v1, p3

    .line 10
    .line 11
    iget-object v7, v0, LF4/g;->a:LC3/K;

    .line 12
    .line 13
    move-object/from16 v8, p1

    .line 14
    .line 15
    invoke-virtual {v7, v8, v6}, LC3/K;->L([BI)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v7, v1}, LC3/K;->N(I)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    :try_start_0
    invoke-static {v7}, LF4/h;->d(LC3/K;)V
    :try_end_0
    .catch Lz3/B; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    :goto_0
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 30
    .line 31
    invoke-virtual {v7, v6}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-nez v6, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v6, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_1
    move v9, v3

    .line 48
    move v8, v4

    .line 49
    :goto_2
    if-ne v8, v4, :cond_5

    .line 50
    .line 51
    iget v9, v7, LC3/K;->b:I

    .line 52
    .line 53
    sget-object v8, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 54
    .line 55
    invoke-virtual {v7, v8}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    if-nez v8, :cond_2

    .line 60
    .line 61
    move v8, v3

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    const-string v11, "STYLE"

    .line 64
    .line 65
    invoke-virtual {v11, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v11

    .line 69
    if-eqz v11, :cond_3

    .line 70
    .line 71
    move v8, v2

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    const-string v11, "NOTE"

    .line 74
    .line 75
    invoke-virtual {v8, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_4

    .line 80
    .line 81
    move v8, v5

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    const/4 v8, 0x3

    .line 84
    goto :goto_2

    .line 85
    :cond_5
    invoke-virtual {v7, v9}, LC3/K;->N(I)V

    .line 86
    .line 87
    .line 88
    if-eqz v8, :cond_3d

    .line 89
    .line 90
    if-ne v8, v5, :cond_6

    .line 91
    .line 92
    :goto_3
    sget-object v8, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 93
    .line 94
    invoke-virtual {v7, v8}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    if-nez v8, :cond_1

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_6
    if-ne v8, v2, :cond_38

    .line 106
    .line 107
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-eqz v8, :cond_37

    .line 112
    .line 113
    sget-object v8, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 114
    .line 115
    invoke-virtual {v7, v8}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    iget-object v8, v0, LF4/g;->b:LF4/b;

    .line 119
    .line 120
    iget-object v11, v8, LF4/b;->b:Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 123
    .line 124
    .line 125
    iget v12, v7, LC3/K;->b:I

    .line 126
    .line 127
    :goto_4
    sget-object v13, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 128
    .line 129
    invoke-virtual {v7, v13}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v13

    .line 133
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 134
    .line 135
    .line 136
    move-result v13

    .line 137
    if-eqz v13, :cond_36

    .line 138
    .line 139
    iget-object v13, v7, LC3/K;->a:[B

    .line 140
    .line 141
    iget v14, v7, LC3/K;->b:I

    .line 142
    .line 143
    iget-object v8, v8, LF4/b;->a:LC3/K;

    .line 144
    .line 145
    invoke-virtual {v8, v13, v14}, LC3/K;->L([BI)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v8, v12}, LC3/K;->N(I)V

    .line 149
    .line 150
    .line 151
    new-instance v12, Ljava/util/ArrayList;

    .line 152
    .line 153
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 154
    .line 155
    .line 156
    :goto_5
    invoke-static {v8}, LF4/b;->c(LC3/K;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v8}, LC3/K;->a()I

    .line 160
    .line 161
    .line 162
    move-result v13

    .line 163
    const-string v14, "{"

    .line 164
    .line 165
    const/4 v15, 0x5

    .line 166
    if-ge v13, v15, :cond_7

    .line 167
    .line 168
    :goto_6
    const/4 v13, 0x0

    .line 169
    goto/16 :goto_a

    .line 170
    .line 171
    :cond_7
    sget-object v13, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 172
    .line 173
    invoke-virtual {v8, v15, v13}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v13

    .line 177
    const-string v15, "::cue"

    .line 178
    .line 179
    invoke-virtual {v15, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v13

    .line 183
    if-nez v13, :cond_8

    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_8
    iget v13, v8, LC3/K;->b:I

    .line 187
    .line 188
    invoke-static {v8, v11}, LF4/b;->b(LC3/K;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v15

    .line 192
    if-nez v15, :cond_9

    .line 193
    .line 194
    goto :goto_6

    .line 195
    :cond_9
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v16

    .line 199
    if-eqz v16, :cond_a

    .line 200
    .line 201
    invoke-virtual {v8, v13}, LC3/K;->N(I)V

    .line 202
    .line 203
    .line 204
    const-string v13, ""

    .line 205
    .line 206
    goto :goto_a

    .line 207
    :cond_a
    const-string v13, "("

    .line 208
    .line 209
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v13

    .line 213
    if-eqz v13, :cond_d

    .line 214
    .line 215
    iget v13, v8, LC3/K;->b:I

    .line 216
    .line 217
    iget v15, v8, LC3/K;->c:I

    .line 218
    .line 219
    move/from16 v16, v3

    .line 220
    .line 221
    :goto_7
    if-ge v13, v15, :cond_c

    .line 222
    .line 223
    if-nez v16, :cond_c

    .line 224
    .line 225
    iget-object v9, v8, LC3/K;->a:[B

    .line 226
    .line 227
    add-int/lit8 v16, v13, 0x1

    .line 228
    .line 229
    aget-byte v9, v9, v13

    .line 230
    .line 231
    int-to-char v9, v9

    .line 232
    const/16 v13, 0x29

    .line 233
    .line 234
    if-ne v9, v13, :cond_b

    .line 235
    .line 236
    move v9, v5

    .line 237
    goto :goto_8

    .line 238
    :cond_b
    move v9, v3

    .line 239
    :goto_8
    move/from16 v13, v16

    .line 240
    .line 241
    move/from16 v16, v9

    .line 242
    .line 243
    goto :goto_7

    .line 244
    :cond_c
    add-int/2addr v13, v4

    .line 245
    iget v9, v8, LC3/K;->b:I

    .line 246
    .line 247
    sub-int/2addr v13, v9

    .line 248
    sget-object v9, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 249
    .line 250
    invoke-virtual {v8, v13, v9}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v9

    .line 258
    move-object v13, v9

    .line 259
    goto :goto_9

    .line 260
    :cond_d
    const/4 v13, 0x0

    .line 261
    :goto_9
    invoke-static {v8, v11}, LF4/b;->b(LC3/K;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v9

    .line 265
    const-string v15, ")"

    .line 266
    .line 267
    invoke-virtual {v15, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v9

    .line 271
    if-nez v9, :cond_e

    .line 272
    .line 273
    goto :goto_6

    .line 274
    :cond_e
    :goto_a
    if-eqz v13, :cond_f

    .line 275
    .line 276
    invoke-static {v8, v11}, LF4/b;->b(LC3/K;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v9

    .line 280
    invoke-virtual {v14, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v9

    .line 284
    if-nez v9, :cond_10

    .line 285
    .line 286
    :cond_f
    move v3, v2

    .line 287
    move v0, v5

    .line 288
    goto/16 :goto_20

    .line 289
    .line 290
    :cond_10
    new-instance v9, LF4/c;

    .line 291
    .line 292
    invoke-direct {v9}, LF4/c;-><init>()V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v13}, Ljava/lang/String;->isEmpty()Z

    .line 296
    .line 297
    .line 298
    move-result v14

    .line 299
    if-eqz v14, :cond_11

    .line 300
    .line 301
    goto :goto_d

    .line 302
    :cond_11
    const/16 v14, 0x5b

    .line 303
    .line 304
    invoke-virtual {v13, v14}, Ljava/lang/String;->indexOf(I)I

    .line 305
    .line 306
    .line 307
    move-result v14

    .line 308
    if-eq v14, v4, :cond_13

    .line 309
    .line 310
    sget-object v15, LF4/b;->c:Ljava/util/regex/Pattern;

    .line 311
    .line 312
    invoke-virtual {v13, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v10

    .line 316
    invoke-virtual {v15, v10}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 317
    .line 318
    .line 319
    move-result-object v10

    .line 320
    invoke-virtual {v10}, Ljava/util/regex/Matcher;->matches()Z

    .line 321
    .line 322
    .line 323
    move-result v15

    .line 324
    if-eqz v15, :cond_12

    .line 325
    .line 326
    invoke-virtual {v10, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v10

    .line 330
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 331
    .line 332
    .line 333
    iput-object v10, v9, LF4/c;->d:Ljava/lang/String;

    .line 334
    .line 335
    :cond_12
    invoke-virtual {v13, v3, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v13

    .line 339
    :cond_13
    sget v10, LC3/d0;->a:I

    .line 340
    .line 341
    const-string v10, "\\."

    .line 342
    .line 343
    invoke-virtual {v13, v10, v4}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v10

    .line 347
    aget-object v13, v10, v3

    .line 348
    .line 349
    const/16 v14, 0x23

    .line 350
    .line 351
    invoke-virtual {v13, v14}, Ljava/lang/String;->indexOf(I)I

    .line 352
    .line 353
    .line 354
    move-result v14

    .line 355
    if-eq v14, v4, :cond_14

    .line 356
    .line 357
    invoke-virtual {v13, v3, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v15

    .line 361
    iput-object v15, v9, LF4/c;->b:Ljava/lang/String;

    .line 362
    .line 363
    add-int/2addr v14, v5

    .line 364
    invoke-virtual {v13, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v13

    .line 368
    iput-object v13, v9, LF4/c;->a:Ljava/lang/String;

    .line 369
    .line 370
    goto :goto_b

    .line 371
    :cond_14
    iput-object v13, v9, LF4/c;->b:Ljava/lang/String;

    .line 372
    .line 373
    :goto_b
    array-length v13, v10

    .line 374
    if-le v13, v5, :cond_16

    .line 375
    .line 376
    array-length v13, v10

    .line 377
    array-length v14, v10

    .line 378
    if-gt v13, v14, :cond_15

    .line 379
    .line 380
    move v14, v5

    .line 381
    goto :goto_c

    .line 382
    :cond_15
    move v14, v3

    .line 383
    :goto_c
    invoke-static {v14}, LF3/m;->n(Z)V

    .line 384
    .line 385
    .line 386
    invoke-static {v10, v5, v13}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v10

    .line 390
    check-cast v10, [Ljava/lang/String;

    .line 391
    .line 392
    new-instance v13, Ljava/util/HashSet;

    .line 393
    .line 394
    invoke-static {v10}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 395
    .line 396
    .line 397
    move-result-object v10

    .line 398
    invoke-direct {v13, v10}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 399
    .line 400
    .line 401
    iput-object v13, v9, LF4/c;->c:Ljava/util/Set;

    .line 402
    .line 403
    :cond_16
    :goto_d
    move v10, v3

    .line 404
    const/4 v13, 0x0

    .line 405
    :goto_e
    const-string v14, "}"

    .line 406
    .line 407
    if-nez v10, :cond_33

    .line 408
    .line 409
    iget v10, v8, LC3/K;->b:I

    .line 410
    .line 411
    invoke-static {v8, v11}, LF4/b;->b(LC3/K;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v13

    .line 415
    if-eqz v13, :cond_18

    .line 416
    .line 417
    invoke-virtual {v14, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v15

    .line 421
    if-eqz v15, :cond_17

    .line 422
    .line 423
    goto :goto_f

    .line 424
    :cond_17
    move v15, v3

    .line 425
    goto :goto_10

    .line 426
    :cond_18
    :goto_f
    move v15, v5

    .line 427
    :goto_10
    if-nez v15, :cond_32

    .line 428
    .line 429
    invoke-virtual {v8, v10}, LC3/K;->N(I)V

    .line 430
    .line 431
    .line 432
    invoke-static {v8}, LF4/b;->c(LC3/K;)V

    .line 433
    .line 434
    .line 435
    invoke-static {v8, v11}, LF4/b;->a(LC3/K;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v10

    .line 439
    invoke-virtual {v10}, Ljava/lang/String;->isEmpty()Z

    .line 440
    .line 441
    .line 442
    move-result v16

    .line 443
    if-eqz v16, :cond_19

    .line 444
    .line 445
    goto/16 :goto_1e

    .line 446
    .line 447
    :cond_19
    const-string v3, ":"

    .line 448
    .line 449
    invoke-static {v8, v11}, LF4/b;->b(LC3/K;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v4

    .line 453
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move-result v3

    .line 457
    if-nez v3, :cond_1a

    .line 458
    .line 459
    goto/16 :goto_1e

    .line 460
    .line 461
    :cond_1a
    invoke-static {v8}, LF4/b;->c(LC3/K;)V

    .line 462
    .line 463
    .line 464
    new-instance v3, Ljava/lang/StringBuilder;

    .line 465
    .line 466
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 467
    .line 468
    .line 469
    const/4 v4, 0x0

    .line 470
    :goto_11
    const-string v2, ";"

    .line 471
    .line 472
    if-nez v4, :cond_1e

    .line 473
    .line 474
    iget v5, v8, LC3/K;->b:I

    .line 475
    .line 476
    invoke-static {v8, v11}, LF4/b;->b(LC3/K;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    if-nez v0, :cond_1b

    .line 481
    .line 482
    const/4 v0, 0x0

    .line 483
    goto :goto_14

    .line 484
    :cond_1b
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    move-result v17

    .line 488
    if-nez v17, :cond_1d

    .line 489
    .line 490
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result v2

    .line 494
    if-eqz v2, :cond_1c

    .line 495
    .line 496
    goto :goto_13

    .line 497
    :cond_1c
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 498
    .line 499
    .line 500
    :goto_12
    move-object/from16 v0, p0

    .line 501
    .line 502
    const/4 v5, 0x1

    .line 503
    goto :goto_11

    .line 504
    :cond_1d
    :goto_13
    invoke-virtual {v8, v5}, LC3/K;->N(I)V

    .line 505
    .line 506
    .line 507
    const/4 v4, 0x1

    .line 508
    goto :goto_12

    .line 509
    :cond_1e
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    :goto_14
    if-eqz v0, :cond_1f

    .line 514
    .line 515
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 516
    .line 517
    .line 518
    move-result v3

    .line 519
    if-eqz v3, :cond_20

    .line 520
    .line 521
    :cond_1f
    :goto_15
    const/4 v0, 0x1

    .line 522
    :goto_16
    const/4 v3, 0x2

    .line 523
    goto/16 :goto_1f

    .line 524
    .line 525
    :cond_20
    iget v3, v8, LC3/K;->b:I

    .line 526
    .line 527
    invoke-static {v8, v11}, LF4/b;->b(LC3/K;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 528
    .line 529
    .line 530
    move-result-object v4

    .line 531
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 532
    .line 533
    .line 534
    move-result v2

    .line 535
    if-eqz v2, :cond_21

    .line 536
    .line 537
    goto :goto_17

    .line 538
    :cond_21
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    move-result v2

    .line 542
    if-eqz v2, :cond_1f

    .line 543
    .line 544
    invoke-virtual {v8, v3}, LC3/K;->N(I)V

    .line 545
    .line 546
    .line 547
    :goto_17
    const-string v2, "color"

    .line 548
    .line 549
    invoke-virtual {v2, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result v2

    .line 553
    if-eqz v2, :cond_22

    .line 554
    .line 555
    const/4 v2, 0x1

    .line 556
    invoke-static {v0, v2}, LC3/m;->a(Ljava/lang/String;Z)I

    .line 557
    .line 558
    .line 559
    move-result v0

    .line 560
    iput v0, v9, LF4/c;->f:I

    .line 561
    .line 562
    iput-boolean v2, v9, LF4/c;->g:Z

    .line 563
    .line 564
    goto/16 :goto_1a

    .line 565
    .line 566
    :cond_22
    const/4 v2, 0x1

    .line 567
    const-string v3, "background-color"

    .line 568
    .line 569
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 570
    .line 571
    .line 572
    move-result v3

    .line 573
    if-eqz v3, :cond_23

    .line 574
    .line 575
    invoke-static {v0, v2}, LC3/m;->a(Ljava/lang/String;Z)I

    .line 576
    .line 577
    .line 578
    move-result v0

    .line 579
    iput v0, v9, LF4/c;->h:I

    .line 580
    .line 581
    iput-boolean v2, v9, LF4/c;->i:Z

    .line 582
    .line 583
    goto/16 :goto_1a

    .line 584
    .line 585
    :cond_23
    const-string v3, "ruby-position"

    .line 586
    .line 587
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 588
    .line 589
    .line 590
    move-result v3

    .line 591
    if-eqz v3, :cond_25

    .line 592
    .line 593
    const-string v3, "over"

    .line 594
    .line 595
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 596
    .line 597
    .line 598
    move-result v3

    .line 599
    if-eqz v3, :cond_24

    .line 600
    .line 601
    iput v2, v9, LF4/c;->p:I

    .line 602
    .line 603
    goto/16 :goto_1a

    .line 604
    .line 605
    :cond_24
    const-string v2, "under"

    .line 606
    .line 607
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 608
    .line 609
    .line 610
    move-result v0

    .line 611
    if-eqz v0, :cond_1f

    .line 612
    .line 613
    const/4 v0, 0x2

    .line 614
    iput v0, v9, LF4/c;->p:I

    .line 615
    .line 616
    move v3, v0

    .line 617
    const/4 v0, 0x1

    .line 618
    goto/16 :goto_1f

    .line 619
    .line 620
    :cond_25
    const-string v2, "text-combine-upright"

    .line 621
    .line 622
    invoke-virtual {v2, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    move-result v2

    .line 626
    if-eqz v2, :cond_28

    .line 627
    .line 628
    const-string v2, "all"

    .line 629
    .line 630
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 631
    .line 632
    .line 633
    move-result v2

    .line 634
    if-nez v2, :cond_27

    .line 635
    .line 636
    const-string v2, "digits"

    .line 637
    .line 638
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 639
    .line 640
    .line 641
    move-result v0

    .line 642
    if-eqz v0, :cond_26

    .line 643
    .line 644
    goto :goto_18

    .line 645
    :cond_26
    const/4 v0, 0x0

    .line 646
    goto :goto_19

    .line 647
    :cond_27
    :goto_18
    const/4 v0, 0x1

    .line 648
    :goto_19
    iput-boolean v0, v9, LF4/c;->q:Z

    .line 649
    .line 650
    goto/16 :goto_15

    .line 651
    .line 652
    :cond_28
    const-string v2, "text-decoration"

    .line 653
    .line 654
    invoke-virtual {v2, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 655
    .line 656
    .line 657
    move-result v2

    .line 658
    if-eqz v2, :cond_29

    .line 659
    .line 660
    const-string v2, "underline"

    .line 661
    .line 662
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 663
    .line 664
    .line 665
    move-result v0

    .line 666
    if-eqz v0, :cond_1f

    .line 667
    .line 668
    const/4 v2, 0x1

    .line 669
    iput v2, v9, LF4/c;->k:I

    .line 670
    .line 671
    goto :goto_1a

    .line 672
    :cond_29
    const-string v2, "font-family"

    .line 673
    .line 674
    invoke-virtual {v2, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 675
    .line 676
    .line 677
    move-result v2

    .line 678
    if-eqz v2, :cond_2a

    .line 679
    .line 680
    invoke-static {v0}, LFi/i;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v0

    .line 684
    iput-object v0, v9, LF4/c;->e:Ljava/lang/String;

    .line 685
    .line 686
    goto/16 :goto_15

    .line 687
    .line 688
    :cond_2a
    const-string v2, "font-weight"

    .line 689
    .line 690
    invoke-virtual {v2, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 691
    .line 692
    .line 693
    move-result v2

    .line 694
    if-eqz v2, :cond_2b

    .line 695
    .line 696
    const-string v2, "bold"

    .line 697
    .line 698
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 699
    .line 700
    .line 701
    move-result v0

    .line 702
    if-eqz v0, :cond_1f

    .line 703
    .line 704
    const/4 v2, 0x1

    .line 705
    iput v2, v9, LF4/c;->l:I

    .line 706
    .line 707
    goto :goto_1a

    .line 708
    :cond_2b
    const/4 v2, 0x1

    .line 709
    const-string v3, "font-style"

    .line 710
    .line 711
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 712
    .line 713
    .line 714
    move-result v3

    .line 715
    if-eqz v3, :cond_2d

    .line 716
    .line 717
    const-string v3, "italic"

    .line 718
    .line 719
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 720
    .line 721
    .line 722
    move-result v0

    .line 723
    if-eqz v0, :cond_2c

    .line 724
    .line 725
    iput v2, v9, LF4/c;->m:I

    .line 726
    .line 727
    :cond_2c
    :goto_1a
    move v0, v2

    .line 728
    goto/16 :goto_16

    .line 729
    .line 730
    :cond_2d
    const-string v2, "font-size"

    .line 731
    .line 732
    invoke-virtual {v2, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 733
    .line 734
    .line 735
    move-result v2

    .line 736
    if-eqz v2, :cond_1f

    .line 737
    .line 738
    invoke-static {v0}, LFi/i;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 739
    .line 740
    .line 741
    move-result-object v2

    .line 742
    sget-object v3, LF4/b;->d:Ljava/util/regex/Pattern;

    .line 743
    .line 744
    invoke-virtual {v3, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 745
    .line 746
    .line 747
    move-result-object v2

    .line 748
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 749
    .line 750
    .line 751
    move-result v3

    .line 752
    if-nez v3, :cond_2e

    .line 753
    .line 754
    new-instance v2, Ljava/lang/StringBuilder;

    .line 755
    .line 756
    const-string v3, "Invalid font-size: \'"

    .line 757
    .line 758
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 759
    .line 760
    .line 761
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 762
    .line 763
    .line 764
    const-string v0, "\'."

    .line 765
    .line 766
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 767
    .line 768
    .line 769
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 774
    .line 775
    .line 776
    goto/16 :goto_15

    .line 777
    .line 778
    :cond_2e
    const/4 v0, 0x2

    .line 779
    invoke-virtual {v2, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v3

    .line 783
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 784
    .line 785
    .line 786
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 787
    .line 788
    .line 789
    move-result v0

    .line 790
    sparse-switch v0, :sswitch_data_0

    .line 791
    .line 792
    .line 793
    :goto_1b
    const/4 v0, -0x1

    .line 794
    goto :goto_1c

    .line 795
    :sswitch_0
    const-string v0, "px"

    .line 796
    .line 797
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 798
    .line 799
    .line 800
    move-result v0

    .line 801
    if-nez v0, :cond_2f

    .line 802
    .line 803
    goto :goto_1b

    .line 804
    :cond_2f
    const/4 v0, 0x2

    .line 805
    goto :goto_1c

    .line 806
    :sswitch_1
    const-string v0, "em"

    .line 807
    .line 808
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 809
    .line 810
    .line 811
    move-result v0

    .line 812
    if-nez v0, :cond_30

    .line 813
    .line 814
    goto :goto_1b

    .line 815
    :cond_30
    const/4 v0, 0x1

    .line 816
    goto :goto_1c

    .line 817
    :sswitch_2
    const-string v0, "%"

    .line 818
    .line 819
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 820
    .line 821
    .line 822
    move-result v0

    .line 823
    if-nez v0, :cond_31

    .line 824
    .line 825
    goto :goto_1b

    .line 826
    :cond_31
    const/4 v0, 0x0

    .line 827
    :goto_1c
    packed-switch v0, :pswitch_data_0

    .line 828
    .line 829
    .line 830
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 831
    .line 832
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 833
    .line 834
    .line 835
    throw v0

    .line 836
    :pswitch_0
    const/4 v0, 0x1

    .line 837
    iput v0, v9, LF4/c;->n:I

    .line 838
    .line 839
    const/4 v3, 0x2

    .line 840
    goto :goto_1d

    .line 841
    :pswitch_1
    const/4 v0, 0x1

    .line 842
    const/4 v3, 0x2

    .line 843
    iput v3, v9, LF4/c;->n:I

    .line 844
    .line 845
    goto :goto_1d

    .line 846
    :pswitch_2
    const/4 v0, 0x1

    .line 847
    const/4 v3, 0x2

    .line 848
    const/4 v4, 0x3

    .line 849
    iput v4, v9, LF4/c;->n:I

    .line 850
    .line 851
    :goto_1d
    invoke-virtual {v2, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 852
    .line 853
    .line 854
    move-result-object v2

    .line 855
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 856
    .line 857
    .line 858
    invoke-static {v2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 859
    .line 860
    .line 861
    move-result v2

    .line 862
    iput v2, v9, LF4/c;->o:F

    .line 863
    .line 864
    goto :goto_1f

    .line 865
    :cond_32
    :goto_1e
    move v3, v2

    .line 866
    move v0, v5

    .line 867
    :goto_1f
    move v5, v0

    .line 868
    move v2, v3

    .line 869
    move v10, v15

    .line 870
    const/4 v3, 0x0

    .line 871
    const/4 v4, -0x1

    .line 872
    move-object/from16 v0, p0

    .line 873
    .line 874
    goto/16 :goto_e

    .line 875
    .line 876
    :cond_33
    move v3, v2

    .line 877
    move v0, v5

    .line 878
    invoke-virtual {v14, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 879
    .line 880
    .line 881
    move-result v2

    .line 882
    if-eqz v2, :cond_34

    .line 883
    .line 884
    invoke-virtual {v12, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 885
    .line 886
    .line 887
    :cond_34
    move v5, v0

    .line 888
    move v2, v3

    .line 889
    const/4 v3, 0x0

    .line 890
    const/4 v4, -0x1

    .line 891
    move-object/from16 v0, p0

    .line 892
    .line 893
    goto/16 :goto_5

    .line 894
    .line 895
    :goto_20
    invoke-virtual {v1, v12}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 896
    .line 897
    .line 898
    :cond_35
    :goto_21
    move v5, v0

    .line 899
    move v2, v3

    .line 900
    const/4 v3, 0x0

    .line 901
    const/4 v4, -0x1

    .line 902
    move-object/from16 v0, p0

    .line 903
    .line 904
    goto/16 :goto_1

    .line 905
    .line 906
    :cond_36
    move-object/from16 v0, p0

    .line 907
    .line 908
    goto/16 :goto_4

    .line 909
    .line 910
    :cond_37
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 911
    .line 912
    const-string v1, "A style block was found after the first cue."

    .line 913
    .line 914
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 915
    .line 916
    .line 917
    throw v0

    .line 918
    :cond_38
    move v3, v2

    .line 919
    move v0, v5

    .line 920
    const/4 v4, 0x3

    .line 921
    if-ne v8, v4, :cond_35

    .line 922
    .line 923
    sget-object v2, LF4/f;->a:Ljava/util/regex/Pattern;

    .line 924
    .line 925
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 926
    .line 927
    invoke-virtual {v7, v2}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 928
    .line 929
    .line 930
    move-result-object v4

    .line 931
    if-nez v4, :cond_39

    .line 932
    .line 933
    const/4 v9, 0x0

    .line 934
    goto :goto_22

    .line 935
    :cond_39
    sget-object v5, LF4/f;->a:Ljava/util/regex/Pattern;

    .line 936
    .line 937
    invoke-virtual {v5, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 938
    .line 939
    .line 940
    move-result-object v8

    .line 941
    invoke-virtual {v8}, Ljava/util/regex/Matcher;->matches()Z

    .line 942
    .line 943
    .line 944
    move-result v9

    .line 945
    if-eqz v9, :cond_3a

    .line 946
    .line 947
    const/4 v9, 0x0

    .line 948
    invoke-static {v9, v8, v7, v1}, LF4/f;->d(Ljava/lang/String;Ljava/util/regex/Matcher;LC3/K;Ljava/util/ArrayList;)LF4/d;

    .line 949
    .line 950
    .line 951
    move-result-object v9

    .line 952
    goto :goto_22

    .line 953
    :cond_3a
    const/4 v9, 0x0

    .line 954
    invoke-virtual {v7, v2}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 955
    .line 956
    .line 957
    move-result-object v2

    .line 958
    if-nez v2, :cond_3b

    .line 959
    .line 960
    goto :goto_22

    .line 961
    :cond_3b
    invoke-virtual {v5, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 962
    .line 963
    .line 964
    move-result-object v2

    .line 965
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 966
    .line 967
    .line 968
    move-result v5

    .line 969
    if-eqz v5, :cond_3c

    .line 970
    .line 971
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 972
    .line 973
    .line 974
    move-result-object v4

    .line 975
    invoke-static {v4, v2, v7, v1}, LF4/f;->d(Ljava/lang/String;Ljava/util/regex/Matcher;LC3/K;Ljava/util/ArrayList;)LF4/d;

    .line 976
    .line 977
    .line 978
    move-result-object v9

    .line 979
    :cond_3c
    :goto_22
    if-eqz v9, :cond_35

    .line 980
    .line 981
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 982
    .line 983
    .line 984
    goto :goto_21

    .line 985
    :cond_3d
    new-instance v0, LF4/j;

    .line 986
    .line 987
    invoke-direct {v0, v6}, LF4/j;-><init>(Ljava/util/ArrayList;)V

    .line 988
    .line 989
    .line 990
    move-object/from16 v1, p4

    .line 991
    .line 992
    move-object/from16 v2, p5

    .line 993
    .line 994
    invoke-static {v0, v1, v2}, Lw4/f;->b(Lw4/h;Lw4/n$b;LC3/o;)V

    .line 995
    .line 996
    .line 997
    return-void

    .line 998
    :catch_0
    move-exception v0

    .line 999
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1000
    .line 1001
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 1002
    .line 1003
    .line 1004
    throw v1

    .line 1005
    :sswitch_data_0
    .sparse-switch
        0x25 -> :sswitch_2
        0xca8 -> :sswitch_1
        0xe08 -> :sswitch_0
    .end sparse-switch

    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
