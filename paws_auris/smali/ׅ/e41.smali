.class public final Lׅ/e41;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final х:Ljava/util/UUID;


# instance fields
.field public final A:Ljava/nio/ByteBuffer;

.field public final B:I

.field public final А:Ljava/nio/ByteBuffer;

.field public В:Landroid/media/audiofx/AudioEffect;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "ec7178ec-e5e1-4432-a3f4-4657e6795210"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/e41;->х:Ljava/util/UUID;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(ILandroid/media/audiofx/DynamicsProcessing$Config;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iput-object v2, v1, Lׅ/e41;->А:Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    const/16 v3, 0x10

    .line 22
    .line 23
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    const/16 v5, 0x14

    .line 36
    .line 37
    invoke-static {v5}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    const/16 v7, 0x18

    .line 50
    .line 51
    invoke-static {v7}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    invoke-virtual {v8, v9}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    iput-object v8, v1, Lׅ/e41;->A:Ljava/nio/ByteBuffer;

    .line 64
    .line 65
    const/16 v8, 0x20

    .line 66
    .line 67
    invoke-static {v8}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 68
    .line 69
    .line 70
    move-result-object v9

    .line 71
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    invoke-virtual {v9, v10}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 76
    .line 77
    .line 78
    const/16 v9, 0x34

    .line 79
    .line 80
    invoke-static {v9}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 85
    .line 86
    .line 87
    move-result-object v10

    .line 88
    invoke-virtual {v9, v10}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    const/16 v10, 0x44

    .line 93
    .line 94
    invoke-static {v10}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 99
    .line 100
    .line 101
    move-result-object v11

    .line 102
    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 103
    .line 104
    .line 105
    :try_start_0
    const-class v10, Landroid/media/audiofx/AudioEffect;

    .line 106
    .line 107
    new-array v11, v0, [Ljava/lang/Class;

    .line 108
    .line 109
    const-class v12, Ljava/util/UUID;

    .line 110
    .line 111
    const/4 v13, 0x0

    .line 112
    aput-object v12, v11, v13

    .line 113
    .line 114
    const/4 v14, 0x1

    .line 115
    aput-object v12, v11, v14

    .line 116
    .line 117
    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 118
    .line 119
    const/4 v15, 0x2

    .line 120
    aput-object v12, v11, v15

    .line 121
    .line 122
    const/16 v16, 0x3

    .line 123
    .line 124
    aput-object v12, v11, v16

    .line 125
    .line 126
    invoke-virtual {v10, v11}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 127
    .line 128
    .line 129
    move-result-object v10

    .line 130
    const/16 v11, 0x53a

    .line 131
    .line 132
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v11

    .line 136
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    const/16 v17, 0x1

    .line 141
    .line 142
    new-array v14, v0, [Ljava/lang/Object;

    .line 143
    .line 144
    sget-object v18, Landroid/media/audiofx/AudioEffect;->EFFECT_TYPE_DYNAMICS_PROCESSING:Ljava/util/UUID;

    .line 145
    .line 146
    aput-object v18, v14, v13

    .line 147
    .line 148
    sget-object v18, Lׅ/e41;->х:Ljava/util/UUID;

    .line 149
    .line 150
    aput-object v18, v14, v17

    .line 151
    .line 152
    aput-object v11, v14, v15

    .line 153
    .line 154
    aput-object v12, v14, v16

    .line 155
    .line 156
    invoke-virtual {v10, v14}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    check-cast v10, Landroid/media/audiofx/AudioEffect;

    .line 161
    .line 162
    iput-object v10, v1, Lׅ/e41;->В:Landroid/media/audiofx/AudioEffect;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 163
    .line 164
    if-eqz v10, :cond_3

    .line 165
    .line 166
    iget v11, v1, Lׅ/e41;->B:I

    .line 167
    .line 168
    const/16 v12, 0x8

    .line 169
    .line 170
    const/16 v14, 0xc

    .line 171
    .line 172
    if-nez v11, :cond_0

    .line 173
    .line 174
    invoke-virtual {v4, v13, v13}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4, v0, v0}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v4, v12, v0}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4, v14, v3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v6, v13, v13}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v6, v0, v0}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v6, v12, v0}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v6, v14, v3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v6, v3, v13}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->array()[B

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->array()[B

    .line 206
    .line 207
    .line 208
    move-result-object v11

    .line 209
    invoke-static {v10, v12, v4, v11}, Lcom/auris/equalizer/eq/PeqNativeUtils;->command(Ljava/lang/Object;I[B[B)I

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    invoke-static {v4}, Lׅ/e41;->В(I)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v6, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 217
    .line 218
    .line 219
    move-result v4

    .line 220
    iput v4, v1, Lׅ/e41;->B:I

    .line 221
    .line 222
    :cond_0
    iget v4, v1, Lׅ/e41;->B:I

    .line 223
    .line 224
    iput v4, v1, Lׅ/e41;->B:I

    .line 225
    .line 226
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->getVariant()I

    .line 227
    .line 228
    .line 229
    move-result v4

    .line 230
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->getPreferredFrameDuration()F

    .line 231
    .line 232
    .line 233
    move-result v6

    .line 234
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->isPreEqInUse()Z

    .line 235
    .line 236
    .line 237
    move-result v10

    .line 238
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->getPreEqBandCount()I

    .line 239
    .line 240
    .line 241
    move-result v11

    .line 242
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->isMbcInUse()Z

    .line 243
    .line 244
    .line 245
    move-result v15

    .line 246
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->getMbcBandCount()I

    .line 247
    .line 248
    .line 249
    move-result v8

    .line 250
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->isPostEqInUse()Z

    .line 251
    .line 252
    .line 253
    move-result v7

    .line 254
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->getPostEqBandCount()I

    .line 255
    .line 256
    .line 257
    move-result v5

    .line 258
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->isLimiterInUse()Z

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    iget-object v14, v1, Lׅ/e41;->В:Landroid/media/audiofx/AudioEffect;

    .line 263
    .line 264
    if-nez v14, :cond_1

    .line 265
    .line 266
    goto :goto_0

    .line 267
    :cond_1
    invoke-virtual {v9, v13, v13}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v9, v0, v0}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 271
    .line 272
    .line 273
    const/16 v0, 0x24

    .line 274
    .line 275
    invoke-virtual {v9, v12, v0}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 276
    .line 277
    .line 278
    const/16 v12, 0x30

    .line 279
    .line 280
    const/16 v14, 0xc

    .line 281
    .line 282
    invoke-virtual {v9, v14, v12}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 283
    .line 284
    .line 285
    const/16 v14, 0x10

    .line 286
    .line 287
    invoke-virtual {v9, v14, v4}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 288
    .line 289
    .line 290
    const/16 v4, 0x14

    .line 291
    .line 292
    invoke-virtual {v9, v4, v6}, Ljava/nio/ByteBuffer;->putFloat(IF)Ljava/nio/ByteBuffer;

    .line 293
    .line 294
    .line 295
    const/16 v4, 0x18

    .line 296
    .line 297
    invoke-virtual {v9, v4, v10}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 298
    .line 299
    .line 300
    const/16 v4, 0x1c

    .line 301
    .line 302
    invoke-virtual {v9, v4, v11}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 303
    .line 304
    .line 305
    const/16 v4, 0x20

    .line 306
    .line 307
    invoke-virtual {v9, v4, v15}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v9, v0, v8}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 311
    .line 312
    .line 313
    const/16 v0, 0x28

    .line 314
    .line 315
    invoke-virtual {v9, v0, v7}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 316
    .line 317
    .line 318
    const/16 v0, 0x2c

    .line 319
    .line 320
    invoke-virtual {v9, v0, v5}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v9, v12, v3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v2, v13, v13}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 327
    .line 328
    .line 329
    iget-object v0, v1, Lׅ/e41;->В:Landroid/media/audiofx/AudioEffect;

    .line 330
    .line 331
    invoke-virtual {v9}, Ljava/nio/ByteBuffer;->array()[B

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    const/4 v4, 0x5

    .line 340
    invoke-static {v0, v4, v3, v2}, Lcom/auris/equalizer/eq/PeqNativeUtils;->command(Ljava/lang/Object;I[B[B)I

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    invoke-static {v0}, Lׅ/e41;->В(I)V

    .line 345
    .line 346
    .line 347
    :goto_0
    iget v0, v1, Lׅ/e41;->B:I

    .line 348
    .line 349
    if-ge v13, v0, :cond_2

    .line 350
    .line 351
    move-object/from16 v2, p2

    .line 352
    .line 353
    :try_start_1
    invoke-virtual {v2, v13}, Landroid/media/audiofx/DynamicsProcessing$Config;->getInputGainByChannelIndex(I)F

    .line 354
    .line 355
    .line 356
    move-result v0

    .line 357
    invoke-virtual {v1, v13, v0}, Lׅ/e41;->B(IF)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 358
    .line 359
    .line 360
    goto :goto_1

    .line 361
    :catchall_0
    move-exception v0

    .line 362
    const-string v3, "i="

    .line 363
    .line 364
    const-string v4, " err="

    .line 365
    .line 366
    invoke-static {v13, v3, v4}, Lׅ/fw1;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 375
    .line 376
    .line 377
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    const/4 v3, 0x0

    .line 382
    const-string v4, "PeqDynamicsProcessing"

    .line 383
    .line 384
    invoke-static {v4, v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 385
    .line 386
    .line 387
    :goto_1
    add-int/lit8 v13, v13, 0x1

    .line 388
    .line 389
    goto :goto_0

    .line 390
    :cond_2
    return-void

    .line 391
    :cond_3
    new-instance v0, Ljava/lang/RuntimeException;

    .line 392
    .line 393
    const-string v2, "!mFx"

    .line 394
    .line 395
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    throw v0

    .line 399
    :catch_0
    move-exception v0

    .line 400
    goto :goto_2

    .line 401
    :catch_1
    move-exception v0

    .line 402
    goto :goto_2

    .line 403
    :catch_2
    move-exception v0

    .line 404
    goto :goto_2

    .line 405
    :catch_3
    move-exception v0

    .line 406
    goto :goto_2

    .line 407
    :catch_4
    move-exception v0

    .line 408
    goto :goto_2

    .line 409
    :catch_5
    move-exception v0

    .line 410
    :goto_2
    new-instance v2, Ljava/lang/RuntimeException;

    .line 411
    .line 412
    invoke-direct {v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 413
    .line 414
    .line 415
    throw v2
.end method

.method public static В(I)V
    .locals 1

    .line 1
    if-gez p0, :cond_2

    .line 2
    .line 3
    const/4 v0, -0x5

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, -0x4

    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    new-instance p0, Ljava/lang/RuntimeException;

    .line 10
    .line 11
    const-string v0, "AudioEffect: set/get parameter error"

    .line 12
    .line 13
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string v0, "AudioEffect: bad parameter value"

    .line 20
    .line 21
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 26
    .line 27
    const-string v0, "AudioEffect: invalid parameter operation"

    .line 28
    .line 29
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_2
    return-void
.end method


# virtual methods
.method public final B(IF)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/e41;->В:Landroid/media/audiofx/AudioEffect;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/e41;->A:Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1, v1}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x4

    .line 13
    const/16 v3, 0x8

    .line 14
    .line 15
    invoke-virtual {v0, v2, v3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v3, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    const/16 v2, 0xc

    .line 22
    .line 23
    const/16 v3, 0x20

    .line 24
    .line 25
    invoke-virtual {v0, v2, v3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    .line 28
    const/16 v2, 0x10

    .line 29
    .line 30
    invoke-virtual {v0, v2, p1}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    .line 33
    const/16 p1, 0x14

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2}, Ljava/nio/ByteBuffer;->putFloat(IF)Ljava/nio/ByteBuffer;

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lׅ/e41;->А:Ljava/nio/ByteBuffer;

    .line 39
    .line 40
    invoke-virtual {p1, v1, v1}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 41
    .line 42
    .line 43
    iget-object p2, p0, Lׅ/e41;->В:Landroid/media/audiofx/AudioEffect;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const/4 v1, 0x5

    .line 54
    invoke-static {p2, v1, v0, p1}, Lcom/auris/equalizer/eq/PeqNativeUtils;->command(Ljava/lang/Object;I[B[B)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-static {p1}, Lׅ/e41;->В(I)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
