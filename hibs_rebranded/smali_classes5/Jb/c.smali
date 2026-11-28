.class public LJb/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Lorg/slf4j/Logger;


# instance fields
.field public a:LJb/h;

.field public b:LJb/e;

.field public c:LJb/k;

.field public d:LJb/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LJb/c;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LJb/c;->e:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>([BLjava/util/Map;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljavax/security/auth/kerberos/KerberosKey;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LJb/b;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const/4 v3, 0x3

    .line 6
    const/4 v4, 0x2

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x1

    .line 9
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual/range {p1 .. p1}, [B->clone()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v7

    .line 16
    check-cast v7, [B

    .line 17
    .line 18
    :try_start_0
    new-instance v8, LJb/f;

    .line 19
    .line 20
    new-instance v9, Ljava/io/DataInputStream;

    .line 21
    .line 22
    new-instance v10, Ljava/io/ByteArrayInputStream;

    .line 23
    .line 24
    invoke-direct {v10, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v9, v10}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v8, v9}, LJb/f;-><init>(Ljava/io/InputStream;)V

    .line 31
    .line 32
    .line 33
    array-length v9, v0

    .line 34
    const/16 v10, 0x8

    .line 35
    .line 36
    if-le v9, v10, :cond_f

    .line 37
    .line 38
    invoke-virtual {v8}, LJb/f;->i()I

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    invoke-virtual {v8}, LJb/f;->i()I

    .line 43
    .line 44
    .line 45
    move-result v10

    .line 46
    if-nez v10, :cond_e

    .line 47
    .line 48
    const/4 v10, 0x0

    .line 49
    :goto_0
    if-ge v10, v9, :cond_8

    .line 50
    .line 51
    invoke-virtual {v8}, LJb/f;->i()I

    .line 52
    .line 53
    .line 54
    move-result v11

    .line 55
    invoke-virtual {v8}, LJb/f;->i()I

    .line 56
    .line 57
    .line 58
    move-result v12

    .line 59
    invoke-virtual {v8}, LJb/f;->j()J

    .line 60
    .line 61
    .line 62
    move-result-wide v13

    .line 63
    const-wide/16 v15, 0x8

    .line 64
    .line 65
    rem-long v15, v13, v15

    .line 66
    .line 67
    const-wide/16 v17, 0x0

    .line 68
    .line 69
    cmp-long v19, v15, v17

    .line 70
    .line 71
    if-nez v19, :cond_7

    .line 72
    .line 73
    new-array v15, v12, [B

    .line 74
    .line 75
    long-to-int v2, v13

    .line 76
    invoke-static {v0, v2, v15, v5, v12}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 77
    .line 78
    .line 79
    if-eq v11, v6, :cond_5

    .line 80
    .line 81
    if-eq v11, v4, :cond_4

    .line 82
    .line 83
    const/4 v4, 0x6

    .line 84
    if-eq v11, v4, :cond_2

    .line 85
    .line 86
    const/4 v4, 0x7

    .line 87
    if-eq v11, v4, :cond_0

    .line 88
    .line 89
    sget-object v2, LJb/c;->e:Lorg/slf4j/Logger;

    .line 90
    .line 91
    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    if-eqz v4, :cond_6

    .line 96
    .line 97
    new-instance v4, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    const-string v12, "Found unhandled PAC buffer "

    .line 103
    .line 104
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-interface {v2, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    goto/16 :goto_3

    .line 118
    .line 119
    :catch_0
    move-exception v0

    .line 120
    goto/16 :goto_4

    .line 121
    .line 122
    :cond_0
    iget-object v4, v1, LJb/c;->d:LJb/k;

    .line 123
    .line 124
    if-nez v4, :cond_6

    .line 125
    .line 126
    new-instance v4, LJb/k;

    .line 127
    .line 128
    invoke-direct {v4, v15}, LJb/k;-><init>([B)V

    .line 129
    .line 130
    .line 131
    iput-object v4, v1, LJb/c;->d:LJb/k;

    .line 132
    .line 133
    sget-object v4, LJb/c;->e:Lorg/slf4j/Logger;

    .line 134
    .line 135
    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-eqz v11, :cond_1

    .line 140
    .line 141
    const-string v11, "KDC signature is type %d @ %d len %d"

    .line 142
    .line 143
    new-array v15, v3, [Ljava/lang/Object;

    .line 144
    .line 145
    iget-object v3, v1, LJb/c;->d:LJb/k;

    .line 146
    .line 147
    invoke-virtual {v3}, LJb/k;->b()I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    aput-object v3, v15, v5

    .line 156
    .line 157
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    aput-object v3, v15, v6

    .line 162
    .line 163
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    const/4 v12, 0x2

    .line 168
    aput-object v3, v15, v12

    .line 169
    .line 170
    invoke-static {v11, v15}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-interface {v4, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    :cond_1
    const/4 v3, 0x0

    .line 178
    :goto_1
    iget-object v4, v1, LJb/c;->d:LJb/k;

    .line 179
    .line 180
    invoke-virtual {v4}, LJb/k;->a()[B

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    array-length v4, v4

    .line 185
    if-ge v3, v4, :cond_6

    .line 186
    .line 187
    const/4 v4, 0x4

    .line 188
    add-int/lit8 v11, v2, 0x4

    .line 189
    .line 190
    add-int/2addr v11, v3

    .line 191
    aput-byte v5, v7, v11

    .line 192
    .line 193
    add-int/2addr v3, v6

    .line 194
    goto :goto_1

    .line 195
    :cond_2
    iget-object v3, v1, LJb/c;->c:LJb/k;

    .line 196
    .line 197
    if-nez v3, :cond_6

    .line 198
    .line 199
    new-instance v3, LJb/k;

    .line 200
    .line 201
    invoke-direct {v3, v15}, LJb/k;-><init>([B)V

    .line 202
    .line 203
    .line 204
    iput-object v3, v1, LJb/c;->c:LJb/k;

    .line 205
    .line 206
    sget-object v3, LJb/c;->e:Lorg/slf4j/Logger;

    .line 207
    .line 208
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    if-eqz v4, :cond_3

    .line 213
    .line 214
    const-string v4, "Server signature is type %d @ %d len %d"

    .line 215
    .line 216
    const/4 v11, 0x3

    .line 217
    new-array v15, v11, [Ljava/lang/Object;

    .line 218
    .line 219
    iget-object v11, v1, LJb/c;->c:LJb/k;

    .line 220
    .line 221
    invoke-virtual {v11}, LJb/k;->b()I

    .line 222
    .line 223
    .line 224
    move-result v11

    .line 225
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 226
    .line 227
    .line 228
    move-result-object v11

    .line 229
    aput-object v11, v15, v5

    .line 230
    .line 231
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 232
    .line 233
    .line 234
    move-result-object v11

    .line 235
    aput-object v11, v15, v6

    .line 236
    .line 237
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v11

    .line 241
    const/4 v12, 0x2

    .line 242
    aput-object v11, v15, v12

    .line 243
    .line 244
    invoke-static {v4, v15}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    :cond_3
    const/4 v3, 0x0

    .line 252
    :goto_2
    iget-object v4, v1, LJb/c;->c:LJb/k;

    .line 253
    .line 254
    invoke-virtual {v4}, LJb/k;->a()[B

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    array-length v4, v4

    .line 259
    if-ge v3, v4, :cond_6

    .line 260
    .line 261
    const/4 v4, 0x4

    .line 262
    add-int/lit8 v11, v2, 0x4

    .line 263
    .line 264
    add-int/2addr v11, v3

    .line 265
    aput-byte v5, v7, v11

    .line 266
    .line 267
    add-int/2addr v3, v6

    .line 268
    goto :goto_2

    .line 269
    :cond_4
    new-instance v2, LJb/e;

    .line 270
    .line 271
    invoke-direct {v2, v15}, LJb/e;-><init>([B)V

    .line 272
    .line 273
    .line 274
    iput-object v2, v1, LJb/c;->b:LJb/e;

    .line 275
    .line 276
    goto :goto_3

    .line 277
    :cond_5
    iget-object v2, v1, LJb/c;->a:LJb/h;

    .line 278
    .line 279
    if-nez v2, :cond_6

    .line 280
    .line 281
    new-instance v2, LJb/h;

    .line 282
    .line 283
    invoke-direct {v2, v15}, LJb/h;-><init>([B)V

    .line 284
    .line 285
    .line 286
    iput-object v2, v1, LJb/c;->a:LJb/h;

    .line 287
    .line 288
    :cond_6
    :goto_3
    add-int/2addr v10, v6

    .line 289
    const/4 v3, 0x3

    .line 290
    const/4 v4, 0x2

    .line 291
    goto/16 :goto_0

    .line 292
    .line 293
    :cond_7
    new-instance v0, LJb/b;

    .line 294
    .line 295
    new-instance v2, Ljava/lang/StringBuilder;

    .line 296
    .line 297
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 298
    .line 299
    .line 300
    const-string v3, "Unaligned buffer "

    .line 301
    .line 302
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    invoke-direct {v0, v2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    throw v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 316
    :cond_8
    iget-object v2, v1, LJb/c;->c:LJb/k;

    .line 317
    .line 318
    if-eqz v2, :cond_d

    .line 319
    .line 320
    iget-object v2, v1, LJb/c;->d:LJb/k;

    .line 321
    .line 322
    if-eqz v2, :cond_d

    .line 323
    .line 324
    iget-object v2, v1, LJb/c;->a:LJb/h;

    .line 325
    .line 326
    if-eqz v2, :cond_d

    .line 327
    .line 328
    sget-object v2, LJb/c;->e:Lorg/slf4j/Logger;

    .line 329
    .line 330
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 331
    .line 332
    .line 333
    move-result v3

    .line 334
    if-eqz v3, :cond_9

    .line 335
    .line 336
    invoke-static {v7}, LNb/e;->e([B)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    iget-object v4, v1, LJb/c;->c:LJb/k;

    .line 341
    .line 342
    invoke-virtual {v4}, LJb/k;->b()I

    .line 343
    .line 344
    .line 345
    move-result v4

    .line 346
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    .line 348
    .line 349
    move-result-object v4

    .line 350
    iget-object v8, v1, LJb/c;->c:LJb/k;

    .line 351
    .line 352
    invoke-virtual {v8}, LJb/k;->a()[B

    .line 353
    .line 354
    .line 355
    move-result-object v8

    .line 356
    invoke-static {v8}, LNb/e;->e([B)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v8

    .line 360
    const/4 v9, 0x3

    .line 361
    new-array v10, v9, [Ljava/lang/Object;

    .line 362
    .line 363
    aput-object v3, v10, v5

    .line 364
    .line 365
    aput-object v4, v10, v6

    .line 366
    .line 367
    const/4 v3, 0x2

    .line 368
    aput-object v8, v10, v3

    .line 369
    .line 370
    const-string v3, "Checksum data %s type %d signature %s"

    .line 371
    .line 372
    invoke-static {v3, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v3

    .line 376
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    :cond_9
    iget-object v3, v1, LJb/c;->c:LJb/k;

    .line 380
    .line 381
    invoke-virtual {v3}, LJb/k;->b()I

    .line 382
    .line 383
    .line 384
    move-result v3

    .line 385
    move-object/from16 v4, p2

    .line 386
    .line 387
    invoke-static {v3, v4, v7}, LJb/i;->a(ILjava/util/Map;[B)[B

    .line 388
    .line 389
    .line 390
    move-result-object v3

    .line 391
    iget-object v4, v1, LJb/c;->c:LJb/k;

    .line 392
    .line 393
    invoke-virtual {v4}, LJb/k;->a()[B

    .line 394
    .line 395
    .line 396
    move-result-object v4

    .line 397
    invoke-static {v4, v3}, Ljava/security/MessageDigest;->isEqual([B[B)Z

    .line 398
    .line 399
    .line 400
    move-result v4

    .line 401
    if-nez v4, :cond_c

    .line 402
    .line 403
    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 404
    .line 405
    .line 406
    move-result v4

    .line 407
    if-eqz v4, :cond_a

    .line 408
    .line 409
    invoke-static {v3}, LNb/e;->e([B)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v3

    .line 413
    iget-object v4, v1, LJb/c;->c:LJb/k;

    .line 414
    .line 415
    invoke-virtual {v4}, LJb/k;->a()[B

    .line 416
    .line 417
    .line 418
    move-result-object v4

    .line 419
    invoke-static {v4}, LNb/e;->e([B)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    iget-object v8, v1, LJb/c;->c:LJb/k;

    .line 424
    .line 425
    invoke-virtual {v8}, LJb/k;->b()I

    .line 426
    .line 427
    .line 428
    move-result v8

    .line 429
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 430
    .line 431
    .line 432
    move-result-object v8

    .line 433
    array-length v0, v0

    .line 434
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    const/4 v9, 0x4

    .line 439
    new-array v9, v9, [Ljava/lang/Object;

    .line 440
    .line 441
    aput-object v3, v9, v5

    .line 442
    .line 443
    aput-object v4, v9, v6

    .line 444
    .line 445
    const/4 v3, 0x2

    .line 446
    aput-object v8, v9, v3

    .line 447
    .line 448
    const/4 v3, 0x3

    .line 449
    aput-object v0, v9, v3

    .line 450
    .line 451
    const-string v0, "PAC signature validation failed, have: %s expected: %s type: %d len: %d"

    .line 452
    .line 453
    invoke-static {v0, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    :cond_a
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 461
    .line 462
    .line 463
    move-result v0

    .line 464
    if-eqz v0, :cond_b

    .line 465
    .line 466
    invoke-static {v7}, LNb/e;->e([B)Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    new-array v3, v6, [Ljava/lang/Object;

    .line 471
    .line 472
    aput-object v0, v3, v5

    .line 473
    .line 474
    const-string v0, "Checksum data %s"

    .line 475
    .line 476
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    :cond_b
    new-instance v0, LJb/b;

    .line 484
    .line 485
    const-string v2, "Invalid PAC signature"

    .line 486
    .line 487
    invoke-direct {v0, v2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    throw v0

    .line 491
    :cond_c
    return-void

    .line 492
    :cond_d
    new-instance v0, LJb/b;

    .line 493
    .line 494
    const-string v2, "Missing required buffers"

    .line 495
    .line 496
    invoke-direct {v0, v2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    throw v0

    .line 500
    :cond_e
    :try_start_1
    new-instance v0, LJb/b;

    .line 501
    .line 502
    new-instance v2, Ljava/lang/StringBuilder;

    .line 503
    .line 504
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 505
    .line 506
    .line 507
    const-string v3, "Unrecognized PAC version "

    .line 508
    .line 509
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 513
    .line 514
    .line 515
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    invoke-direct {v0, v2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    throw v0

    .line 523
    :cond_f
    new-instance v0, LJb/b;

    .line 524
    .line 525
    const-string v2, "Empty PAC"

    .line 526
    .line 527
    invoke-direct {v0, v2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    throw v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 531
    :goto_4
    new-instance v2, LJb/b;

    .line 532
    .line 533
    const-string v3, "Malformed PAC"

    .line 534
    .line 535
    invoke-direct {v2, v3, v0}, LJb/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 536
    .line 537
    .line 538
    throw v2
.end method


# virtual methods
.method public a()LJb/e;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/c;->b:LJb/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LJb/k;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/c;->d:LJb/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LJb/h;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/c;->a:LJb/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LJb/k;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/c;->c:LJb/k;

    .line 2
    .line 3
    return-object v0
.end method
