.class public LX1/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX1/c$a;
    }
.end annotation


# static fields
.field public static final b:LX1/c;

.field public static final c:[Ljava/lang/String;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LX1/c;

    .line 2
    .line 3
    invoke-direct {v0}, LX1/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LX1/c;->b:LX1/c;

    .line 7
    .line 8
    const-string v0, "decelerate"

    .line 9
    .line 10
    const-string v1, "linear"

    .line 11
    .line 12
    const-string v2, "standard"

    .line 13
    .line 14
    const-string v3, "accelerate"

    .line 15
    .line 16
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, LX1/c;->c:[Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "identity"

    .line 5
    .line 6
    iput-object v0, p0, LX1/c;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static c(Ljava/lang/String;)LX1/c;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, -0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x2

    .line 7
    const/4 v5, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    return-object v0

    .line 12
    :cond_0
    const-string v6, "cubic"

    .line 13
    .line 14
    invoke-virtual {v0, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v6

    .line 18
    if-eqz v6, :cond_1

    .line 19
    .line 20
    new-instance v1, LX1/c$a;

    .line 21
    .line 22
    invoke-direct {v1, v0}, LX1/c$a;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    const-string v6, "spline"

    .line 27
    .line 28
    invoke-virtual {v0, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    const/16 v7, 0x2c

    .line 33
    .line 34
    const/16 v8, 0x28

    .line 35
    .line 36
    if-eqz v6, :cond_5

    .line 37
    .line 38
    new-instance v6, LX1/l;

    .line 39
    .line 40
    invoke-direct {v6}, LX1/c;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v0, v6, LX1/c;->a:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result v9

    .line 49
    div-int/2addr v9, v4

    .line 50
    new-array v9, v9, [D

    .line 51
    .line 52
    invoke-virtual {v0, v8}, Ljava/lang/String;->indexOf(I)I

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    add-int/2addr v8, v5

    .line 57
    invoke-virtual {v0, v7, v8}, Ljava/lang/String;->indexOf(II)I

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    move v11, v3

    .line 62
    :goto_0
    if-eq v10, v2, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0, v8, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    add-int/lit8 v12, v11, 0x1

    .line 73
    .line 74
    invoke-static {v8}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 75
    .line 76
    .line 77
    move-result-wide v13

    .line 78
    aput-wide v13, v9, v11

    .line 79
    .line 80
    add-int/lit8 v8, v10, 0x1

    .line 81
    .line 82
    invoke-virtual {v0, v7, v8}, Ljava/lang/String;->indexOf(II)I

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    move v11, v12

    .line 87
    goto :goto_0

    .line 88
    :cond_2
    const/16 v2, 0x29

    .line 89
    .line 90
    invoke-virtual {v0, v2, v8}, Ljava/lang/String;->indexOf(II)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    invoke-virtual {v0, v8, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    add-int/lit8 v2, v11, 0x1

    .line 103
    .line 104
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 105
    .line 106
    .line 107
    move-result-wide v7

    .line 108
    aput-wide v7, v9, v11

    .line 109
    .line 110
    invoke-static {v9, v2}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    array-length v2, v0

    .line 115
    mul-int/2addr v2, v1

    .line 116
    sub-int/2addr v2, v4

    .line 117
    array-length v1, v0

    .line 118
    sub-int/2addr v1, v5

    .line 119
    int-to-double v7, v1

    .line 120
    const-wide/high16 v9, 0x3ff0000000000000L    # 1.0

    .line 121
    .line 122
    div-double v7, v9, v7

    .line 123
    .line 124
    new-array v11, v4, [I

    .line 125
    .line 126
    aput v5, v11, v5

    .line 127
    .line 128
    aput v2, v11, v3

    .line 129
    .line 130
    sget-object v12, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 131
    .line 132
    invoke-static {v12, v11}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v11

    .line 136
    check-cast v11, [[D

    .line 137
    .line 138
    new-array v2, v2, [D

    .line 139
    .line 140
    move v12, v3

    .line 141
    :goto_1
    array-length v13, v0

    .line 142
    if-ge v12, v13, :cond_4

    .line 143
    .line 144
    aget-wide v13, v0, v12

    .line 145
    .line 146
    add-int v15, v12, v1

    .line 147
    .line 148
    aget-object v16, v11, v15

    .line 149
    .line 150
    aput-wide v13, v16, v3

    .line 151
    .line 152
    move/from16 v16, v3

    .line 153
    .line 154
    move/from16 v17, v4

    .line 155
    .line 156
    int-to-double v3, v12

    .line 157
    mul-double/2addr v3, v7

    .line 158
    aput-wide v3, v2, v15

    .line 159
    .line 160
    if-lez v12, :cond_3

    .line 161
    .line 162
    mul-int/lit8 v15, v1, 0x2

    .line 163
    .line 164
    add-int/2addr v15, v12

    .line 165
    aget-object v18, v11, v15

    .line 166
    .line 167
    add-double v19, v13, v9

    .line 168
    .line 169
    aput-wide v19, v18, v16

    .line 170
    .line 171
    add-double v18, v3, v9

    .line 172
    .line 173
    aput-wide v18, v2, v15

    .line 174
    .line 175
    add-int/lit8 v15, v12, -0x1

    .line 176
    .line 177
    aget-object v18, v11, v15

    .line 178
    .line 179
    sub-double/2addr v13, v9

    .line 180
    sub-double/2addr v13, v7

    .line 181
    aput-wide v13, v18, v16

    .line 182
    .line 183
    const-wide/high16 v13, -0x4010000000000000L    # -1.0

    .line 184
    .line 185
    add-double/2addr v3, v13

    .line 186
    sub-double/2addr v3, v7

    .line 187
    aput-wide v3, v2, v15

    .line 188
    .line 189
    :cond_3
    add-int/2addr v12, v5

    .line 190
    move/from16 v3, v16

    .line 191
    .line 192
    move/from16 v4, v17

    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_4
    new-instance v0, LX1/g;

    .line 196
    .line 197
    invoke-direct {v0, v2, v11}, LX1/g;-><init>([D[[D)V

    .line 198
    .line 199
    .line 200
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 201
    .line 202
    new-instance v2, Ljava/lang/StringBuilder;

    .line 203
    .line 204
    const-string v3, " 0 "

    .line 205
    .line 206
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    const-wide/16 v3, 0x0

    .line 210
    .line 211
    invoke-virtual {v0, v3, v4}, LX1/g;->b(D)D

    .line 212
    .line 213
    .line 214
    move-result-wide v3

    .line 215
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 226
    .line 227
    new-instance v2, Ljava/lang/StringBuilder;

    .line 228
    .line 229
    const-string v3, " 1 "

    .line 230
    .line 231
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v9, v10}, LX1/g;->b(D)D

    .line 235
    .line 236
    .line 237
    move-result-wide v3

    .line 238
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    iput-object v0, v6, LX1/l;->d:LX1/g;

    .line 249
    .line 250
    return-object v6

    .line 251
    :cond_5
    move/from16 v16, v3

    .line 252
    .line 253
    move/from16 v17, v4

    .line 254
    .line 255
    const-string v3, "Schlick"

    .line 256
    .line 257
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    if-eqz v3, :cond_6

    .line 262
    .line 263
    new-instance v1, LX1/i;

    .line 264
    .line 265
    invoke-direct {v1}, LX1/c;-><init>()V

    .line 266
    .line 267
    .line 268
    iput-object v0, v1, LX1/c;->a:Ljava/lang/String;

    .line 269
    .line 270
    invoke-virtual {v0, v8}, Ljava/lang/String;->indexOf(I)I

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    invoke-virtual {v0, v7, v2}, Ljava/lang/String;->indexOf(II)I

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    add-int/2addr v2, v5

    .line 279
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 288
    .line 289
    .line 290
    move-result-wide v8

    .line 291
    iput-wide v8, v1, LX1/i;->d:D

    .line 292
    .line 293
    add-int/2addr v3, v5

    .line 294
    invoke-virtual {v0, v7, v3}, Ljava/lang/String;->indexOf(II)I

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 307
    .line 308
    .line 309
    move-result-wide v2

    .line 310
    iput-wide v2, v1, LX1/i;->e:D

    .line 311
    .line 312
    return-object v1

    .line 313
    :cond_6
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 314
    .line 315
    .line 316
    move-result v3

    .line 317
    sparse-switch v3, :sswitch_data_0

    .line 318
    .line 319
    .line 320
    :goto_2
    move v1, v2

    .line 321
    goto :goto_3

    .line 322
    :sswitch_0
    const-string v1, "standard"

    .line 323
    .line 324
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    if-nez v0, :cond_7

    .line 329
    .line 330
    goto :goto_2

    .line 331
    :cond_7
    const/4 v1, 0x5

    .line 332
    goto :goto_3

    .line 333
    :sswitch_1
    const-string v1, "overshoot"

    .line 334
    .line 335
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    if-nez v0, :cond_8

    .line 340
    .line 341
    goto :goto_2

    .line 342
    :cond_8
    const/4 v1, 0x4

    .line 343
    goto :goto_3

    .line 344
    :sswitch_2
    const-string v3, "linear"

    .line 345
    .line 346
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v0

    .line 350
    if-nez v0, :cond_c

    .line 351
    .line 352
    goto :goto_2

    .line 353
    :sswitch_3
    const-string v1, "anticipate"

    .line 354
    .line 355
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    if-nez v0, :cond_9

    .line 360
    .line 361
    goto :goto_2

    .line 362
    :cond_9
    move/from16 v1, v17

    .line 363
    .line 364
    goto :goto_3

    .line 365
    :sswitch_4
    const-string v1, "decelerate"

    .line 366
    .line 367
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    if-nez v0, :cond_a

    .line 372
    .line 373
    goto :goto_2

    .line 374
    :cond_a
    move v1, v5

    .line 375
    goto :goto_3

    .line 376
    :sswitch_5
    const-string v1, "accelerate"

    .line 377
    .line 378
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    if-nez v0, :cond_b

    .line 383
    .line 384
    goto :goto_2

    .line 385
    :cond_b
    move/from16 v1, v16

    .line 386
    .line 387
    :cond_c
    :goto_3
    packed-switch v1, :pswitch_data_0

    .line 388
    .line 389
    .line 390
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 391
    .line 392
    new-instance v1, Ljava/lang/StringBuilder;

    .line 393
    .line 394
    const-string v2, "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or "

    .line 395
    .line 396
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    sget-object v2, LX1/c;->c:[Ljava/lang/String;

    .line 400
    .line 401
    invoke-static {v2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 406
    .line 407
    .line 408
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    sget-object v0, LX1/c;->b:LX1/c;

    .line 416
    .line 417
    return-object v0

    .line 418
    :pswitch_0
    new-instance v0, LX1/c$a;

    .line 419
    .line 420
    const-string v1, "cubic(0.4, 0.0, 0.2, 1)"

    .line 421
    .line 422
    invoke-direct {v0, v1}, LX1/c$a;-><init>(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    return-object v0

    .line 426
    :pswitch_1
    new-instance v0, LX1/c$a;

    .line 427
    .line 428
    const-string v1, "cubic(0.34, 1.56, 0.64, 1)"

    .line 429
    .line 430
    invoke-direct {v0, v1}, LX1/c$a;-><init>(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    return-object v0

    .line 434
    :pswitch_2
    new-instance v0, LX1/c$a;

    .line 435
    .line 436
    const-string v1, "cubic(1, 1, 0, 0)"

    .line 437
    .line 438
    invoke-direct {v0, v1}, LX1/c$a;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    return-object v0

    .line 442
    :pswitch_3
    new-instance v0, LX1/c$a;

    .line 443
    .line 444
    const-string v1, "cubic(0.36, 0, 0.66, -0.56)"

    .line 445
    .line 446
    invoke-direct {v0, v1}, LX1/c$a;-><init>(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    return-object v0

    .line 450
    :pswitch_4
    new-instance v0, LX1/c$a;

    .line 451
    .line 452
    const-string v1, "cubic(0.0, 0.0, 0.2, 0.95)"

    .line 453
    .line 454
    invoke-direct {v0, v1}, LX1/c$a;-><init>(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    return-object v0

    .line 458
    :pswitch_5
    new-instance v0, LX1/c$a;

    .line 459
    .line 460
    const-string v1, "cubic(0.4, 0.05, 0.8, 0.7)"

    .line 461
    .line 462
    invoke-direct {v0, v1}, LX1/c$a;-><init>(Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    return-object v0

    .line 466
    nop

    .line 467
    :sswitch_data_0
    .sparse-switch
        -0x50bb8523 -> :sswitch_5
        -0x4b5653c4 -> :sswitch_4
        -0x47620096 -> :sswitch_3
        -0x41b970db -> :sswitch_2
        -0x2ca5d435 -> :sswitch_1
        0x4e3d1ebd -> :sswitch_0
    .end sparse-switch

    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(D)D
    .locals 0

    .line 1
    return-wide p1
.end method

.method public b(D)D
    .locals 0

    .line 1
    const-wide/high16 p0, 0x3ff0000000000000L    # 1.0

    .line 2
    .line 3
    return-wide p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LX1/c;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
