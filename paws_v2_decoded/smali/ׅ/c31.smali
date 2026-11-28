.class public final Lׅ/c31;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final x:Ljava/util/UUID;


# instance fields
.field public final A:Ljava/nio/ByteBuffer;

.field public B:I

.field public final X:Ljava/nio/ByteBuffer;

.field public final А:Ljava/nio/ByteBuffer;

.field public В:Landroid/media/audiofx/AudioEffect;

.field public final Х:Ljava/nio/ByteBuffer;

.field public final х:Ljava/nio/ByteBuffer;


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
    sput-object v0, Lׅ/c31;->x:Ljava/util/UUID;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(ILandroid/media/audiofx/DynamicsProcessing$Config;)V
    .locals 14

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v13, 0x0

    .line 5
    new-instance v2, Landroid/media/audiofx/DynamicsProcessing$MbcBand;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    const/high16 v5, 0x3f800000    # 1.0f

    .line 10
    .line 11
    const/high16 v6, 0x42700000    # 60.0f

    .line 12
    .line 13
    const/high16 v7, 0x3f800000    # 1.0f

    .line 14
    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v9, 0x0

    .line 17
    const/high16 v10, -0x3cb80000    # -200.0f

    .line 18
    .line 19
    const/high16 v11, 0x3f800000    # 1.0f

    .line 20
    .line 21
    const/4 v12, 0x0

    .line 22
    invoke-direct/range {v2 .. v13}, Landroid/media/audiofx/DynamicsProcessing$MbcBand;-><init>(ZFFFFFFFFFF)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iput-object v2, p0, Lׅ/c31;->А:Ljava/nio/ByteBuffer;

    .line 39
    .line 40
    const/16 v2, 0x10

    .line 41
    .line 42
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iput-object v2, p0, Lׅ/c31;->A:Ljava/nio/ByteBuffer;

    .line 55
    .line 56
    const/16 v2, 0x14

    .line 57
    .line 58
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    iput-object v2, p0, Lׅ/c31;->х:Ljava/nio/ByteBuffer;

    .line 71
    .line 72
    const/16 v2, 0x18

    .line 73
    .line 74
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    iput-object v2, p0, Lׅ/c31;->Х:Ljava/nio/ByteBuffer;

    .line 87
    .line 88
    const/16 v2, 0x20

    .line 89
    .line 90
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 99
    .line 100
    .line 101
    const/16 v2, 0x34

    .line 102
    .line 103
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    iput-object v2, p0, Lׅ/c31;->X:Ljava/nio/ByteBuffer;

    .line 116
    .line 117
    const/16 v2, 0x44

    .line 118
    .line 119
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 128
    .line 129
    .line 130
    :try_start_0
    const-class v2, Landroid/media/audiofx/AudioEffect;

    .line 131
    .line 132
    new-array v3, v0, [Ljava/lang/Class;

    .line 133
    .line 134
    const-class v4, Ljava/util/UUID;

    .line 135
    .line 136
    const/4 v11, 0x0

    .line 137
    aput-object v4, v3, v11

    .line 138
    .line 139
    const/4 v5, 0x1

    .line 140
    aput-object v4, v3, v5

    .line 141
    .line 142
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 143
    .line 144
    const/4 v6, 0x2

    .line 145
    aput-object v4, v3, v6

    .line 146
    .line 147
    const/4 v7, 0x3

    .line 148
    aput-object v4, v3, v7

    .line 149
    .line 150
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    const/16 v3, 0x53a

    .line 155
    .line 156
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    new-array v0, v0, [Ljava/lang/Object;

    .line 165
    .line 166
    sget-object v8, Landroid/media/audiofx/AudioEffect;->EFFECT_TYPE_DYNAMICS_PROCESSING:Ljava/util/UUID;

    .line 167
    .line 168
    aput-object v8, v0, v11

    .line 169
    .line 170
    sget-object v8, Lׅ/c31;->x:Ljava/util/UUID;

    .line 171
    .line 172
    aput-object v8, v0, v5

    .line 173
    .line 174
    aput-object v3, v0, v6

    .line 175
    .line 176
    aput-object v4, v0, v7

    .line 177
    .line 178
    invoke-virtual {v2, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Landroid/media/audiofx/AudioEffect;

    .line 183
    .line 184
    iput-object v0, p0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 185
    .line 186
    if-eqz v0, :cond_4

    .line 187
    .line 188
    invoke-virtual {v0}, Landroid/media/audiofx/AudioEffect;->hasControl()Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    const/4 v12, 0x0

    .line 193
    if-eqz v0, :cond_2

    .line 194
    .line 195
    :try_start_1
    invoke-virtual {p0}, Lׅ/c31;->B()I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    iput v0, p0, Lׅ/c31;->B:I

    .line 200
    .line 201
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->getVariant()I

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->getPreferredFrameDuration()F

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->isPreEqInUse()Z

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->getPreEqBandCount()I

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->isMbcInUse()Z

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->getMbcBandCount()I

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->isPostEqInUse()Z

    .line 226
    .line 227
    .line 228
    move-result v8

    .line 229
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->getPostEqBandCount()I

    .line 230
    .line 231
    .line 232
    move-result v9

    .line 233
    invoke-virtual/range {p2 .. p2}, Landroid/media/audiofx/DynamicsProcessing$Config;->isLimiterInUse()Z

    .line 234
    .line 235
    .line 236
    move-result v10

    .line 237
    move-object v1, p0

    .line 238
    invoke-virtual/range {v1 .. v10}, Lׅ/c31;->А(IFZIZIZIZ)V

    .line 239
    .line 240
    .line 241
    :goto_0
    iget v0, p0, Lׅ/c31;->B:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 242
    .line 243
    if-ge v11, v0, :cond_0

    .line 244
    .line 245
    move-object/from16 v2, p2

    .line 246
    .line 247
    :try_start_2
    invoke-virtual {v2, v11}, Landroid/media/audiofx/DynamicsProcessing$Config;->getInputGainByChannelIndex(I)F

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    invoke-virtual {p0, v11, v0}, Lׅ/c31;->A(IF)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 252
    .line 253
    .line 254
    goto :goto_1

    .line 255
    :catchall_0
    move-exception v0

    .line 256
    :try_start_3
    const-string v3, "PeqDynamicsProcessing"

    .line 257
    .line 258
    new-instance v4, Ljava/lang/StringBuilder;

    .line 259
    .line 260
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 261
    .line 262
    .line 263
    const-string v5, "i="

    .line 264
    .line 265
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    const-string v5, " err="

    .line 272
    .line 273
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-static {v3, v0, v12}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 288
    .line 289
    .line 290
    :goto_1
    add-int/lit8 v11, v11, 0x1

    .line 291
    .line 292
    goto :goto_0

    .line 293
    :catchall_1
    move-exception v0

    .line 294
    goto :goto_2

    .line 295
    :cond_0
    return-void

    .line 296
    :goto_2
    iget-object v2, p0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

    .line 297
    .line 298
    if-eqz v2, :cond_1

    .line 299
    .line 300
    invoke-virtual {v2}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 301
    .line 302
    .line 303
    iput-object v12, p0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

    .line 304
    .line 305
    :cond_1
    throw v0

    .line 306
    :cond_2
    iget-object v0, p0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

    .line 307
    .line 308
    if-eqz v0, :cond_3

    .line 309
    .line 310
    invoke-virtual {v0}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 311
    .line 312
    .line 313
    iput-object v12, p0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

    .line 314
    .line 315
    :cond_3
    new-instance v0, Lׅ/zm;

    .line 316
    .line 317
    const-string v2, "no control sessionId="

    .line 318
    .line 319
    invoke-static {p1, v2}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    throw v0

    .line 327
    :cond_4
    new-instance v0, Ljava/lang/RuntimeException;

    .line 328
    .line 329
    const-string v2, "!mFx"

    .line 330
    .line 331
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    throw v0

    .line 335
    :catch_0
    move-exception v0

    .line 336
    goto :goto_3

    .line 337
    :catch_1
    move-exception v0

    .line 338
    goto :goto_3

    .line 339
    :catch_2
    move-exception v0

    .line 340
    goto :goto_3

    .line 341
    :catch_3
    move-exception v0

    .line 342
    goto :goto_3

    .line 343
    :catch_4
    move-exception v0

    .line 344
    goto :goto_3

    .line 345
    :catch_5
    move-exception v0

    .line 346
    :goto_3
    new-instance v2, Ljava/lang/RuntimeException;

    .line 347
    .line 348
    invoke-direct {v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 349
    .line 350
    .line 351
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
.method public final A(IF)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/c31;->Х:Ljava/nio/ByteBuffer;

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
    iget-object p1, p0, Lׅ/c31;->А:Ljava/nio/ByteBuffer;

    .line 39
    .line 40
    invoke-virtual {p1, v1, v1}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 41
    .line 42
    .line 43
    iget-object p2, p0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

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
    invoke-static {p2, v1, v0, p1}, Lcom/maxmpz/equalizer/eq/PeqNativeUtils;->command(Ljava/lang/Object;I[B[B)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-static {p1}, Lׅ/c31;->В(I)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final B()I
    .locals 8

    .line 1
    iget v0, p0, Lׅ/c31;->B:I

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v1, p0, Lׅ/c31;->A:Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v1, v2, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x4

    .line 18
    invoke-virtual {v1, v3, v3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    const/16 v4, 0x8

    .line 22
    .line 23
    invoke-virtual {v1, v4, v3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 24
    .line 25
    .line 26
    const/16 v5, 0xc

    .line 27
    .line 28
    const/16 v6, 0x10

    .line 29
    .line 30
    invoke-virtual {v1, v5, v6}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    .line 33
    iget-object v7, p0, Lׅ/c31;->х:Ljava/nio/ByteBuffer;

    .line 34
    .line 35
    invoke-virtual {v7, v2, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v7, v3, v3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v7, v4, v3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v7, v5, v6}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v7, v6, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->array()[B

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v0, v4, v1, v2}, Lcom/maxmpz/equalizer/eq/PeqNativeUtils;->command(Ljava/lang/Object;I[B[B)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-static {v0}, Lׅ/c31;->В(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v7, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    :goto_0
    iput v0, p0, Lׅ/c31;->B:I

    .line 70
    .line 71
    :cond_1
    iget v0, p0, Lׅ/c31;->B:I

    .line 72
    .line 73
    return v0
.end method

.method public final А(IFZIZIZIZ)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/c31;->X:Ljava/nio/ByteBuffer;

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
    invoke-virtual {v0, v2, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    .line 16
    const/16 v2, 0x8

    .line 17
    .line 18
    const/16 v3, 0x24

    .line 19
    .line 20
    invoke-virtual {v0, v2, v3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    .line 23
    const/16 v2, 0xc

    .line 24
    .line 25
    const/16 v4, 0x30

    .line 26
    .line 27
    invoke-virtual {v0, v2, v4}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 28
    .line 29
    .line 30
    const/16 v2, 0x10

    .line 31
    .line 32
    invoke-virtual {v0, v2, p1}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 33
    .line 34
    .line 35
    const/16 p1, 0x14

    .line 36
    .line 37
    invoke-virtual {v0, p1, p2}, Ljava/nio/ByteBuffer;->putFloat(IF)Ljava/nio/ByteBuffer;

    .line 38
    .line 39
    .line 40
    const/16 p1, 0x18

    .line 41
    .line 42
    invoke-virtual {v0, p1, p3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 43
    .line 44
    .line 45
    const/16 p1, 0x1c

    .line 46
    .line 47
    invoke-virtual {v0, p1, p4}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 48
    .line 49
    .line 50
    const/16 p1, 0x20

    .line 51
    .line 52
    invoke-virtual {v0, p1, p5}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v3, p6}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 56
    .line 57
    .line 58
    const/16 p1, 0x28

    .line 59
    .line 60
    invoke-virtual {v0, p1, p7}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 61
    .line 62
    .line 63
    const/16 p1, 0x2c

    .line 64
    .line 65
    invoke-virtual {v0, p1, p8}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v4, p9}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lׅ/c31;->А:Ljava/nio/ByteBuffer;

    .line 72
    .line 73
    invoke-virtual {p1, v1, v1}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 74
    .line 75
    .line 76
    iget-object p2, p0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    const/4 p4, 0x5

    .line 87
    invoke-static {p2, p4, p3, p1}, Lcom/maxmpz/equalizer/eq/PeqNativeUtils;->command(Ljava/lang/Object;I[B[B)I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-static {p1}, Lׅ/c31;->В(I)V

    .line 92
    .line 93
    .line 94
    return-void
.end method
