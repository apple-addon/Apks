.class public final Lcom/apple/android/music/storeapi/bplist/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/logging/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "BPlistParser"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/bplist/b;->a:Ljava/util/logging/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public static a([B)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {v0, p0}, Lcom/apple/android/music/storeapi/bplist/b;->d(I[B)J

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    const/4 v3, 0x4

    .line 7
    invoke-static {v3, p0}, Lcom/apple/android/music/storeapi/bplist/b;->d(I[B)J

    .line 8
    .line 9
    .line 10
    move-result-wide v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    const-wide/16 v5, -0x100

    .line 12
    .line 13
    and-long/2addr v3, v5

    .line 14
    const-wide/32 v5, 0x62706c69

    .line 15
    .line 16
    .line 17
    cmp-long p0, v1, v5

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    const-wide/32 v1, 0x73743000

    .line 22
    .line 23
    .line 24
    cmp-long p0, v3, v1

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :catch_0
    :cond_1
    :goto_0
    return v0
.end method

.method public static b([B)Lcom/apple/android/music/storeapi/bplist/a;
    .locals 33
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/storeapi/bplist/b;->a([B)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    if-nez v1, :cond_2

    .line 11
    .line 12
    new-instance v1, Ljava/util/zip/Inflater;

    .line 13
    .line 14
    invoke-direct {v1, v4}, Ljava/util/zip/Inflater;-><init>(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/util/zip/Inflater;->setInput([B)V

    .line 18
    .line 19
    .line 20
    :try_start_0
    new-instance v5, Ljava/io/ByteArrayOutputStream;

    .line 21
    .line 22
    array-length v0, v0

    .line 23
    mul-int/2addr v0, v2

    .line 24
    invoke-direct {v5, v0}, Ljava/io/ByteArrayOutputStream;-><init>(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 25
    .line 26
    .line 27
    const/16 v0, 0x4000

    .line 28
    .line 29
    :try_start_1
    new-array v0, v0, [B

    .line 30
    .line 31
    :goto_0
    invoke-virtual {v1}, Ljava/util/zip/Inflater;->finished()Z

    .line 32
    .line 33
    .line 34
    move-result v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    if-nez v6, :cond_1

    .line 36
    .line 37
    :try_start_2
    invoke-virtual {v1, v0}, Ljava/util/zip/Inflater;->inflate([B)I

    .line 38
    .line 39
    .line 40
    move-result v6
    :try_end_2
    .catch Ljava/util/zip/DataFormatException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    if-nez v6, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :try_start_3
    invoke-virtual {v5, v0, v3, v6}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception v0

    .line 49
    move-object v2, v0

    .line 50
    goto :goto_2

    .line 51
    :catch_0
    move-exception v0

    .line 52
    new-instance v2, Ljava/io/IOException;

    .line 53
    .line 54
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    throw v2

    .line 58
    :cond_1
    :goto_1
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 59
    .line 60
    .line 61
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 62
    :try_start_4
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/util/zip/Inflater;->end()V

    .line 66
    .line 67
    .line 68
    goto :goto_5

    .line 69
    :catchall_1
    move-exception v0

    .line 70
    goto :goto_4

    .line 71
    :goto_2
    :try_start_5
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 72
    .line 73
    .line 74
    goto :goto_3

    .line 75
    :catchall_2
    move-exception v0

    .line 76
    :try_start_6
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    :goto_3
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 80
    :goto_4
    invoke-virtual {v1}, Ljava/util/zip/Inflater;->end()V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :cond_2
    :goto_5
    array-length v1, v0

    .line 85
    invoke-static {v0}, Lcom/apple/android/music/storeapi/bplist/b;->a([B)Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-eqz v5, :cond_34

    .line 90
    .line 91
    add-int/lit8 v5, v1, -0x1b

    .line 92
    .line 93
    invoke-static {v5, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 94
    .line 95
    .line 96
    add-int/lit8 v5, v1, -0x1a

    .line 97
    .line 98
    invoke-static {v5, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 99
    .line 100
    .line 101
    move-result-wide v5

    .line 102
    add-int/lit8 v7, v1, -0x19

    .line 103
    .line 104
    invoke-static {v7, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 105
    .line 106
    .line 107
    move-result-wide v7

    .line 108
    add-int/lit8 v9, v1, -0x18

    .line 109
    .line 110
    invoke-static {v9, v0}, Lcom/apple/android/music/storeapi/bplist/b;->e(I[B)J

    .line 111
    .line 112
    .line 113
    move-result-wide v9

    .line 114
    add-int/lit8 v11, v1, -0x10

    .line 115
    .line 116
    invoke-static {v11, v0}, Lcom/apple/android/music/storeapi/bplist/b;->e(I[B)J

    .line 117
    .line 118
    .line 119
    add-int/lit8 v11, v1, -0x8

    .line 120
    .line 121
    invoke-static {v11, v0}, Lcom/apple/android/music/storeapi/bplist/b;->e(I[B)J

    .line 122
    .line 123
    .line 124
    move-result-wide v11

    .line 125
    const-wide/16 v13, 0x1

    .line 126
    .line 127
    cmp-long v15, v9, v13

    .line 128
    .line 129
    move-wide/from16 v16, v13

    .line 130
    .line 131
    sget-object v13, Lcom/apple/android/music/storeapi/bplist/a;->c:Lcom/apple/android/music/storeapi/bplist/a$d;

    .line 132
    .line 133
    sget-object v14, Lcom/apple/android/music/storeapi/bplist/a;->b:Lcom/apple/android/music/storeapi/bplist/a$c;

    .line 134
    .line 135
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/b;->a:Ljava/util/logging/Logger;

    .line 136
    .line 137
    if-gez v15, :cond_3

    .line 138
    .line 139
    sget-object v0, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 140
    .line 141
    const-string v1, "numObjects < 1"

    .line 142
    .line 143
    invoke-virtual {v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    :goto_6
    const/4 v4, 0x0

    .line 147
    goto/16 :goto_21

    .line 148
    .line 149
    :cond_3
    const-wide/16 v18, 0x9

    .line 150
    .line 151
    cmp-long v15, v11, v18

    .line 152
    .line 153
    if-gez v15, :cond_4

    .line 154
    .line 155
    sget-object v0, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 156
    .line 157
    const-string v1, "offsetTableOffset < 9"

    .line 158
    .line 159
    invoke-virtual {v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    goto :goto_6

    .line 163
    :cond_4
    cmp-long v15, v5, v16

    .line 164
    .line 165
    if-gez v15, :cond_5

    .line 166
    .line 167
    sget-object v0, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 168
    .line 169
    const-string v1, "offsetIntSize < 1"

    .line 170
    .line 171
    invoke-virtual {v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    goto :goto_6

    .line 175
    :cond_5
    cmp-long v18, v7, v16

    .line 176
    .line 177
    if-gez v18, :cond_6

    .line 178
    .line 179
    sget-object v0, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 180
    .line 181
    const-string v1, "objectRefSize < 1"

    .line 182
    .line 183
    invoke-virtual {v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    goto :goto_6

    .line 187
    :cond_6
    cmp-long v16, v11, v16

    .line 188
    .line 189
    if-gez v16, :cond_7

    .line 190
    .line 191
    sget-object v0, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 192
    .line 193
    const-string v1, "offsetTableOffset < 1"

    .line 194
    .line 195
    invoke-virtual {v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    goto :goto_6

    .line 199
    :cond_7
    move/from16 v16, v4

    .line 200
    .line 201
    long-to-int v4, v5

    .line 202
    move/from16 v19, v2

    .line 203
    .line 204
    move-object/from16 v17, v3

    .line 205
    .line 206
    int-to-long v2, v4

    .line 207
    mul-long/2addr v2, v9

    .line 208
    add-long/2addr v2, v11

    .line 209
    const-wide/16 v20, 0x20

    .line 210
    .line 211
    add-long v2, v2, v20

    .line 212
    .line 213
    long-to-int v2, v2

    .line 214
    if-eq v1, v2, :cond_8

    .line 215
    .line 216
    sget-object v0, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 217
    .line 218
    const-string v3, "bytes read do not correspond to the expected: "

    .line 219
    .line 220
    const-string v4, " got: "

    .line 221
    .line 222
    invoke-static {v2, v1, v3, v4}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    move-object/from16 v2, v17

    .line 227
    .line 228
    invoke-virtual {v2, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    goto :goto_6

    .line 232
    :cond_8
    move-object/from16 v2, v17

    .line 233
    .line 234
    new-instance v1, Ljava/util/ArrayList;

    .line 235
    .line 236
    long-to-int v3, v9

    .line 237
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 238
    .line 239
    .line 240
    move/from16 v17, v4

    .line 241
    .line 242
    move-wide/from16 v20, v5

    .line 243
    .line 244
    const/4 v4, 0x0

    .line 245
    :goto_7
    int-to-long v5, v4

    .line 246
    cmp-long v5, v5, v9

    .line 247
    .line 248
    const-wide/16 v22, 0x4

    .line 249
    .line 250
    const-wide/16 v24, 0x2

    .line 251
    .line 252
    if-gez v5, :cond_c

    .line 253
    .line 254
    if-nez v15, :cond_9

    .line 255
    .line 256
    mul-int v5, v4, v17

    .line 257
    .line 258
    int-to-long v5, v5

    .line 259
    add-long/2addr v5, v11

    .line 260
    long-to-int v5, v5

    .line 261
    invoke-static {v5, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 262
    .line 263
    .line 264
    move-result-wide v5

    .line 265
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    goto :goto_8

    .line 273
    :cond_9
    cmp-long v5, v20, v24

    .line 274
    .line 275
    if-nez v5, :cond_a

    .line 276
    .line 277
    mul-int v5, v4, v17

    .line 278
    .line 279
    int-to-long v5, v5

    .line 280
    add-long/2addr v5, v11

    .line 281
    long-to-int v5, v5

    .line 282
    invoke-static {v5, v0}, Lcom/apple/android/music/storeapi/bplist/b;->f(I[B)J

    .line 283
    .line 284
    .line 285
    move-result-wide v5

    .line 286
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    goto :goto_8

    .line 294
    :cond_a
    cmp-long v5, v20, v22

    .line 295
    .line 296
    if-nez v5, :cond_b

    .line 297
    .line 298
    mul-int v5, v4, v17

    .line 299
    .line 300
    int-to-long v5, v5

    .line 301
    add-long/2addr v5, v11

    .line 302
    long-to-int v5, v5

    .line 303
    invoke-static {v5, v0}, Lcom/apple/android/music/storeapi/bplist/b;->d(I[B)J

    .line 304
    .line 305
    .line 306
    move-result-wide v5

    .line 307
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    goto :goto_8

    .line 315
    :cond_b
    mul-int v5, v4, v17

    .line 316
    .line 317
    int-to-long v5, v5

    .line 318
    add-long/2addr v5, v11

    .line 319
    long-to-int v5, v5

    .line 320
    invoke-static {v5, v0}, Lcom/apple/android/music/storeapi/bplist/b;->e(I[B)J

    .line 321
    .line 322
    .line 323
    move-result-wide v5

    .line 324
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 325
    .line 326
    .line 327
    move-result-object v5

    .line 328
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    :goto_8
    add-int/lit8 v4, v4, 0x1

    .line 332
    .line 333
    goto :goto_7

    .line 334
    :cond_c
    new-instance v4, Ljava/util/ArrayList;

    .line 335
    .line 336
    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 337
    .line 338
    .line 339
    const/4 v3, 0x0

    .line 340
    :goto_9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 341
    .line 342
    .line 343
    move-result v5

    .line 344
    if-ge v3, v5, :cond_2c

    .line 345
    .line 346
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v5

    .line 350
    check-cast v5, Ljava/lang/Long;

    .line 351
    .line 352
    invoke-virtual {v5}, Ljava/lang/Long;->intValue()I

    .line 353
    .line 354
    .line 355
    move-result v5

    .line 356
    invoke-static {v5, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 357
    .line 358
    .line 359
    move-result-wide v9

    .line 360
    long-to-int v6, v9

    .line 361
    and-int/lit16 v9, v6, 0xf0

    .line 362
    .line 363
    const/4 v10, -0x1

    .line 364
    if-le v9, v10, :cond_e

    .line 365
    .line 366
    invoke-static {}, Lcom/apple/android/music/storeapi/bplist/d;->values()[Lcom/apple/android/music/storeapi/bplist/d;

    .line 367
    .line 368
    .line 369
    move-result-object v11

    .line 370
    const/4 v12, 0x0

    .line 371
    :goto_a
    array-length v15, v11

    .line 372
    if-ge v12, v15, :cond_e

    .line 373
    .line 374
    aget-object v15, v11, v12

    .line 375
    .line 376
    iget v10, v15, Lcom/apple/android/music/storeapi/bplist/d;->_value:I

    .line 377
    .line 378
    if-ne v10, v9, :cond_d

    .line 379
    .line 380
    goto :goto_b

    .line 381
    :cond_d
    add-int/lit8 v12, v12, 0x1

    .line 382
    .line 383
    const/4 v10, -0x1

    .line 384
    goto :goto_a

    .line 385
    :cond_e
    const/4 v15, 0x0

    .line 386
    :goto_b
    const-string v9, "Failed to translate binary plist marker "

    .line 387
    .line 388
    if-nez v15, :cond_f

    .line 389
    .line 390
    sget-object v5, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 391
    .line 392
    new-instance v10, Ljava/lang/StringBuilder;

    .line 393
    .line 394
    invoke-direct {v10, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v6

    .line 404
    invoke-virtual {v2, v5, v6}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 405
    .line 406
    .line 407
    move-object/from16 v20, v1

    .line 408
    .line 409
    move/from16 v21, v3

    .line 410
    .line 411
    :goto_c
    move-object v15, v4

    .line 412
    move/from16 v9, v19

    .line 413
    .line 414
    const/4 v5, 0x0

    .line 415
    goto/16 :goto_20

    .line 416
    .line 417
    :cond_f
    and-int/lit8 v10, v6, 0xf

    .line 418
    .line 419
    int-to-long v11, v10

    .line 420
    move-object/from16 v20, v1

    .line 421
    .line 422
    add-int/lit8 v1, v5, 0x1

    .line 423
    .line 424
    move/from16 v21, v3

    .line 425
    .line 426
    iget-boolean v3, v15, Lcom/apple/android/music/storeapi/bplist/d;->_fixedLength:Z

    .line 427
    .line 428
    move/from16 v26, v3

    .line 429
    .line 430
    const/16 v3, 0x8

    .line 431
    .line 432
    const-wide/16 v27, 0x0

    .line 433
    .line 434
    if-nez v26, :cond_13

    .line 435
    .line 436
    const-wide/16 v29, 0xf

    .line 437
    .line 438
    cmp-long v26, v11, v29

    .line 439
    .line 440
    if-nez v26, :cond_13

    .line 441
    .line 442
    invoke-static {v1, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 443
    .line 444
    .line 445
    move-result-wide v11

    .line 446
    long-to-int v1, v11

    .line 447
    add-int/lit8 v5, v5, 0x2

    .line 448
    .line 449
    and-int/lit16 v11, v1, 0xf0

    .line 450
    .line 451
    sget-object v12, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 452
    .line 453
    iget v12, v12, Lcom/apple/android/music/storeapi/bplist/d;->_value:I

    .line 454
    .line 455
    if-ne v11, v12, :cond_12

    .line 456
    .line 457
    and-int/lit8 v1, v1, 0xf

    .line 458
    .line 459
    shl-int v1, v16, v1

    .line 460
    .line 461
    add-int v11, v1, v5

    .line 462
    .line 463
    array-length v12, v0

    .line 464
    if-gt v11, v12, :cond_11

    .line 465
    .line 466
    move v1, v5

    .line 467
    move-wide/from16 v29, v27

    .line 468
    .line 469
    :goto_d
    if-ge v1, v11, :cond_10

    .line 470
    .line 471
    shl-long v29, v29, v3

    .line 472
    .line 473
    invoke-static {v1, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 474
    .line 475
    .line 476
    move-result-wide v31

    .line 477
    or-long v29, v29, v31

    .line 478
    .line 479
    add-int/lit8 v1, v1, 0x1

    .line 480
    .line 481
    goto :goto_d

    .line 482
    :cond_10
    move-wide/from16 v11, v29

    .line 483
    .line 484
    goto :goto_e

    .line 485
    :cond_11
    new-instance v0, Ljava/io/IOException;

    .line 486
    .line 487
    const-string v2, "variableLengthInt: Illegal count "

    .line 488
    .line 489
    const-string v3, " for marker: "

    .line 490
    .line 491
    const-string v4, " of type: "

    .line 492
    .line 493
    invoke-static {v2, v1, v3, v6, v4}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 498
    .line 499
    .line 500
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v1

    .line 504
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    throw v0

    .line 508
    :cond_12
    new-instance v0, Ljava/io/IOException;

    .line 509
    .line 510
    new-instance v1, Ljava/lang/StringBuilder;

    .line 511
    .line 512
    const-string v2, "variableLengthInt: Illegal marker "

    .line 513
    .line 514
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 515
    .line 516
    .line 517
    invoke-static {v6}, Ljava/lang/Integer;->toBinaryString(I)Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v2

    .line 521
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 522
    .line 523
    .line 524
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v1

    .line 528
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    throw v0

    .line 532
    :cond_13
    :goto_e
    sget-object v5, Lcom/apple/android/music/storeapi/bplist/b$a;->a:[I

    .line 533
    .line 534
    invoke-virtual {v15}, Ljava/lang/Enum;->ordinal()I

    .line 535
    .line 536
    .line 537
    move-result v26

    .line 538
    aget v26, v5, v26

    .line 539
    .line 540
    const-string v29, "UTF-8"

    .line 541
    .line 542
    packed-switch v26, :pswitch_data_0

    .line 543
    .line 544
    .line 545
    sget-object v1, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 546
    .line 547
    new-instance v3, Ljava/lang/StringBuilder;

    .line 548
    .line 549
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    .line 555
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v3

    .line 559
    invoke-virtual {v2, v1, v3}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    goto/16 :goto_c

    .line 563
    .line 564
    :pswitch_0
    long-to-int v3, v11

    .line 565
    new-instance v5, Lcom/apple/android/music/storeapi/bplist/a$b;

    .line 566
    .line 567
    invoke-direct {v5, v3}, Lcom/apple/android/music/storeapi/bplist/a$b;-><init>(I)V

    .line 568
    .line 569
    .line 570
    long-to-int v6, v7

    .line 571
    const/4 v9, 0x0

    .line 572
    :goto_f
    if-ge v9, v3, :cond_17

    .line 573
    .line 574
    if-nez v18, :cond_14

    .line 575
    .line 576
    mul-int v10, v9, v6

    .line 577
    .line 578
    add-int/2addr v10, v1

    .line 579
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 580
    .line 581
    .line 582
    move-result-wide v10

    .line 583
    goto :goto_10

    .line 584
    :cond_14
    cmp-long v10, v7, v24

    .line 585
    .line 586
    if-nez v10, :cond_15

    .line 587
    .line 588
    mul-int v10, v9, v6

    .line 589
    .line 590
    add-int/2addr v10, v1

    .line 591
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->f(I[B)J

    .line 592
    .line 593
    .line 594
    move-result-wide v10

    .line 595
    goto :goto_10

    .line 596
    :cond_15
    cmp-long v10, v7, v22

    .line 597
    .line 598
    if-nez v10, :cond_16

    .line 599
    .line 600
    mul-int v10, v9, v6

    .line 601
    .line 602
    add-int/2addr v10, v1

    .line 603
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->d(I[B)J

    .line 604
    .line 605
    .line 606
    move-result-wide v10

    .line 607
    goto :goto_10

    .line 608
    :cond_16
    mul-int v10, v9, v6

    .line 609
    .line 610
    add-int/2addr v10, v1

    .line 611
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->e(I[B)J

    .line 612
    .line 613
    .line 614
    move-result-wide v10

    .line 615
    :goto_10
    long-to-int v10, v10

    .line 616
    iget-object v11, v5, Lcom/apple/android/music/storeapi/bplist/a$b;->a:[I

    .line 617
    .line 618
    aput v10, v11, v9

    .line 619
    .line 620
    add-int/lit8 v9, v9, 0x1

    .line 621
    .line 622
    goto :goto_f

    .line 623
    :cond_17
    mul-int v9, v3, v6

    .line 624
    .line 625
    add-int/2addr v9, v1

    .line 626
    const/4 v1, 0x0

    .line 627
    :goto_11
    if-ge v1, v3, :cond_1b

    .line 628
    .line 629
    if-nez v18, :cond_18

    .line 630
    .line 631
    mul-int v10, v1, v6

    .line 632
    .line 633
    add-int/2addr v10, v9

    .line 634
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 635
    .line 636
    .line 637
    move-result-wide v10

    .line 638
    goto :goto_12

    .line 639
    :cond_18
    cmp-long v10, v7, v24

    .line 640
    .line 641
    if-nez v10, :cond_19

    .line 642
    .line 643
    mul-int v10, v1, v6

    .line 644
    .line 645
    add-int/2addr v10, v9

    .line 646
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->f(I[B)J

    .line 647
    .line 648
    .line 649
    move-result-wide v10

    .line 650
    goto :goto_12

    .line 651
    :cond_19
    cmp-long v10, v7, v22

    .line 652
    .line 653
    if-nez v10, :cond_1a

    .line 654
    .line 655
    mul-int v10, v1, v6

    .line 656
    .line 657
    add-int/2addr v10, v9

    .line 658
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->d(I[B)J

    .line 659
    .line 660
    .line 661
    move-result-wide v10

    .line 662
    goto :goto_12

    .line 663
    :cond_1a
    mul-int v10, v1, v6

    .line 664
    .line 665
    add-int/2addr v10, v9

    .line 666
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->e(I[B)J

    .line 667
    .line 668
    .line 669
    move-result-wide v10

    .line 670
    :goto_12
    long-to-int v10, v10

    .line 671
    iget-object v11, v5, Lcom/apple/android/music/storeapi/bplist/a$b;->b:[I

    .line 672
    .line 673
    aput v10, v11, v1

    .line 674
    .line 675
    add-int/lit8 v1, v1, 0x1

    .line 676
    .line 677
    goto :goto_11

    .line 678
    :cond_1b
    :goto_13
    move-object v15, v4

    .line 679
    :goto_14
    move/from16 v9, v19

    .line 680
    .line 681
    goto/16 :goto_20

    .line 682
    .line 683
    :pswitch_1
    long-to-int v3, v11

    .line 684
    new-instance v5, Lcom/apple/android/music/storeapi/bplist/a$e;

    .line 685
    .line 686
    invoke-direct {v5, v3}, Lcom/apple/android/music/storeapi/bplist/a$e;-><init>(I)V

    .line 687
    .line 688
    .line 689
    long-to-int v6, v7

    .line 690
    const/4 v9, 0x0

    .line 691
    :goto_15
    if-ge v9, v3, :cond_1b

    .line 692
    .line 693
    if-nez v18, :cond_1c

    .line 694
    .line 695
    mul-int v10, v9, v6

    .line 696
    .line 697
    add-int/2addr v10, v1

    .line 698
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 699
    .line 700
    .line 701
    move-result-wide v10

    .line 702
    goto :goto_16

    .line 703
    :cond_1c
    cmp-long v10, v7, v24

    .line 704
    .line 705
    if-nez v10, :cond_1d

    .line 706
    .line 707
    mul-int v10, v9, v6

    .line 708
    .line 709
    add-int/2addr v10, v1

    .line 710
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->f(I[B)J

    .line 711
    .line 712
    .line 713
    move-result-wide v10

    .line 714
    goto :goto_16

    .line 715
    :cond_1d
    cmp-long v10, v7, v22

    .line 716
    .line 717
    if-nez v10, :cond_1e

    .line 718
    .line 719
    mul-int v10, v9, v6

    .line 720
    .line 721
    add-int/2addr v10, v1

    .line 722
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->d(I[B)J

    .line 723
    .line 724
    .line 725
    move-result-wide v10

    .line 726
    goto :goto_16

    .line 727
    :cond_1e
    mul-int v10, v9, v6

    .line 728
    .line 729
    add-int/2addr v10, v1

    .line 730
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->e(I[B)J

    .line 731
    .line 732
    .line 733
    move-result-wide v10

    .line 734
    :goto_16
    long-to-int v10, v10

    .line 735
    iget-object v11, v5, Lcom/apple/android/music/storeapi/bplist/a$e;->a:[I

    .line 736
    .line 737
    aput v10, v11, v9

    .line 738
    .line 739
    add-int/lit8 v9, v9, 0x1

    .line 740
    .line 741
    goto :goto_15

    .line 742
    :pswitch_2
    long-to-int v3, v11

    .line 743
    new-instance v5, Lcom/apple/android/music/storeapi/bplist/a$a;

    .line 744
    .line 745
    invoke-direct {v5, v3}, Lcom/apple/android/music/storeapi/bplist/a$a;-><init>(I)V

    .line 746
    .line 747
    .line 748
    long-to-int v6, v7

    .line 749
    const/4 v9, 0x0

    .line 750
    :goto_17
    if-ge v9, v3, :cond_1b

    .line 751
    .line 752
    if-nez v18, :cond_1f

    .line 753
    .line 754
    mul-int v10, v9, v6

    .line 755
    .line 756
    add-int/2addr v10, v1

    .line 757
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->c(I[B)J

    .line 758
    .line 759
    .line 760
    move-result-wide v10

    .line 761
    goto :goto_18

    .line 762
    :cond_1f
    cmp-long v10, v7, v24

    .line 763
    .line 764
    if-nez v10, :cond_20

    .line 765
    .line 766
    mul-int v10, v9, v6

    .line 767
    .line 768
    add-int/2addr v10, v1

    .line 769
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->f(I[B)J

    .line 770
    .line 771
    .line 772
    move-result-wide v10

    .line 773
    goto :goto_18

    .line 774
    :cond_20
    mul-int v10, v9, v6

    .line 775
    .line 776
    add-int/2addr v10, v1

    .line 777
    invoke-static {v10, v0}, Lcom/apple/android/music/storeapi/bplist/b;->d(I[B)J

    .line 778
    .line 779
    .line 780
    move-result-wide v10

    .line 781
    :goto_18
    long-to-int v10, v10

    .line 782
    iget-object v11, v5, Lcom/apple/android/music/storeapi/bplist/a$a;->a:[I

    .line 783
    .line 784
    aput v10, v11, v9

    .line 785
    .line 786
    add-int/lit8 v9, v9, 0x1

    .line 787
    .line 788
    goto :goto_17

    .line 789
    :pswitch_3
    add-int/lit8 v10, v10, 0x1

    .line 790
    .line 791
    const/4 v3, 0x0

    .line 792
    const/4 v5, 0x0

    .line 793
    :goto_19
    if-ge v3, v10, :cond_21

    .line 794
    .line 795
    add-int v6, v1, v3

    .line 796
    .line 797
    aget-byte v6, v0, v6

    .line 798
    .line 799
    shl-int/lit8 v5, v5, 0x8

    .line 800
    .line 801
    and-int/lit16 v6, v6, 0xff

    .line 802
    .line 803
    or-int/2addr v5, v6

    .line 804
    add-int/lit8 v3, v3, 0x1

    .line 805
    .line 806
    goto :goto_19

    .line 807
    :cond_21
    new-instance v1, Lcom/apple/android/music/storeapi/bplist/f;

    .line 808
    .line 809
    invoke-direct {v1, v5}, Lcom/apple/android/music/storeapi/bplist/f;-><init>(I)V

    .line 810
    .line 811
    .line 812
    :goto_1a
    move-object v5, v1

    .line 813
    goto/16 :goto_13

    .line 814
    .line 815
    :pswitch_4
    long-to-int v3, v11

    .line 816
    invoke-static/range {v29 .. v29}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 817
    .line 818
    .line 819
    move-result-object v5

    .line 820
    const-string v6, "UTF-16BE"

    .line 821
    .line 822
    invoke-static {v6}, Ljava/nio/charset/Charset;->isSupported(Ljava/lang/String;)Z

    .line 823
    .line 824
    .line 825
    move-result v9

    .line 826
    if-eqz v9, :cond_22

    .line 827
    .line 828
    invoke-static {v6}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 829
    .line 830
    .line 831
    move-result-object v5

    .line 832
    :cond_22
    new-instance v6, Ljava/lang/String;

    .line 833
    .line 834
    mul-int/lit8 v3, v3, 0x2

    .line 835
    .line 836
    invoke-direct {v6, v0, v1, v3, v5}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 837
    .line 838
    .line 839
    :goto_1b
    move-object v15, v4

    .line 840
    move-object v5, v6

    .line 841
    goto/16 :goto_14

    .line 842
    .line 843
    :pswitch_5
    long-to-int v3, v11

    .line 844
    invoke-static/range {v29 .. v29}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 845
    .line 846
    .line 847
    move-result-object v5

    .line 848
    const-string v6, "ASCII"

    .line 849
    .line 850
    invoke-static {v6}, Ljava/nio/charset/Charset;->isSupported(Ljava/lang/String;)Z

    .line 851
    .line 852
    .line 853
    move-result v9

    .line 854
    if-eqz v9, :cond_23

    .line 855
    .line 856
    invoke-static {v6}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 857
    .line 858
    .line 859
    move-result-object v5

    .line 860
    :cond_23
    new-instance v6, Ljava/lang/String;

    .line 861
    .line 862
    invoke-direct {v6, v0, v1, v3, v5}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 863
    .line 864
    .line 865
    goto :goto_1b

    .line 866
    :pswitch_6
    long-to-int v3, v11

    .line 867
    add-int/2addr v3, v1

    .line 868
    invoke-static {v0, v1, v3}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 869
    .line 870
    .line 871
    move-result-object v5

    .line 872
    goto/16 :goto_13

    .line 873
    .line 874
    :pswitch_7
    invoke-static {v1, v0}, Lcom/apple/android/music/storeapi/bplist/b;->e(I[B)J

    .line 875
    .line 876
    .line 877
    move-result-wide v5

    .line 878
    invoke-static {v5, v6}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 879
    .line 880
    .line 881
    move-result-wide v5

    .line 882
    const-wide v9, 0x41cd27e440000000L    # 9.783072E8

    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    add-double/2addr v9, v5

    .line 888
    const-wide v11, 0x408f400000000000L    # 1000.0

    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    mul-double/2addr v9, v11

    .line 894
    double-to-long v9, v9

    .line 895
    new-instance v1, Ljava/util/Date;

    .line 896
    .line 897
    invoke-direct {v1, v9, v10}, Ljava/util/Date;-><init>(J)V

    .line 898
    .line 899
    .line 900
    sget-object v3, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 901
    .line 902
    new-instance v9, Ljava/lang/StringBuilder;

    .line 903
    .line 904
    const-string v10, "parseDate double="

    .line 905
    .line 906
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 907
    .line 908
    .line 909
    invoke-virtual {v9, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 910
    .line 911
    .line 912
    const-string v10, " long date="

    .line 913
    .line 914
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 915
    .line 916
    .line 917
    double-to-long v5, v5

    .line 918
    invoke-virtual {v9, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 919
    .line 920
    .line 921
    const-string v5, " converted="

    .line 922
    .line 923
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 924
    .line 925
    .line 926
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 927
    .line 928
    .line 929
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 930
    .line 931
    .line 932
    move-result-object v5

    .line 933
    invoke-virtual {v2, v3, v5}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 934
    .line 935
    .line 936
    goto :goto_1a

    .line 937
    :pswitch_8
    move/from16 v9, v19

    .line 938
    .line 939
    if-eq v10, v9, :cond_25

    .line 940
    .line 941
    const/4 v3, 0x3

    .line 942
    if-ne v10, v3, :cond_24

    .line 943
    .line 944
    invoke-static {v1, v0}, Lcom/apple/android/music/storeapi/bplist/b;->e(I[B)J

    .line 945
    .line 946
    .line 947
    move-result-wide v5

    .line 948
    invoke-static {v5, v6}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 949
    .line 950
    .line 951
    move-result-wide v5

    .line 952
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 953
    .line 954
    .line 955
    move-result-object v5

    .line 956
    :goto_1c
    move-object v15, v4

    .line 957
    goto/16 :goto_20

    .line 958
    .line 959
    :cond_24
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 960
    .line 961
    const-string v1, "parseReal: unsupported byte count:"

    .line 962
    .line 963
    invoke-static {v10, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 964
    .line 965
    .line 966
    move-result-object v1

    .line 967
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 968
    .line 969
    .line 970
    throw v0

    .line 971
    :cond_25
    invoke-static {v1, v0}, Lcom/apple/android/music/storeapi/bplist/b;->d(I[B)J

    .line 972
    .line 973
    .line 974
    move-result-wide v5

    .line 975
    long-to-int v1, v5

    .line 976
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 977
    .line 978
    .line 979
    move-result v1

    .line 980
    float-to-double v5, v1

    .line 981
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 982
    .line 983
    .line 984
    move-result-object v5

    .line 985
    goto :goto_1c

    .line 986
    :pswitch_9
    move/from16 v9, v19

    .line 987
    .line 988
    shl-int v5, v16, v10

    .line 989
    .line 990
    if-gt v5, v3, :cond_27

    .line 991
    .line 992
    move-wide/from16 v10, v27

    .line 993
    .line 994
    const/4 v6, 0x0

    .line 995
    :goto_1d
    if-ge v6, v5, :cond_26

    .line 996
    .line 997
    add-int v12, v1, v6

    .line 998
    .line 999
    aget-byte v12, v0, v12

    .line 1000
    .line 1001
    move/from16 v17, v3

    .line 1002
    .line 1003
    move-object v15, v4

    .line 1004
    int-to-long v3, v12

    .line 1005
    shl-long v10, v10, v17

    .line 1006
    .line 1007
    const-wide/16 v26, 0xff

    .line 1008
    .line 1009
    and-long v3, v3, v26

    .line 1010
    .line 1011
    or-long/2addr v10, v3

    .line 1012
    add-int/lit8 v6, v6, 0x1

    .line 1013
    .line 1014
    move-object v4, v15

    .line 1015
    move/from16 v3, v17

    .line 1016
    .line 1017
    goto :goto_1d

    .line 1018
    :cond_26
    move-object v15, v4

    .line 1019
    new-instance v5, Ljava/lang/Long;

    .line 1020
    .line 1021
    invoke-direct {v5, v10, v11}, Ljava/lang/Long;-><init>(J)V

    .line 1022
    .line 1023
    .line 1024
    goto :goto_20

    .line 1025
    :cond_27
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1026
    .line 1027
    const-string v1, "parseInt: unsupported byte count:"

    .line 1028
    .line 1029
    invoke-static {v5, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v1

    .line 1033
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1034
    .line 1035
    .line 1036
    throw v0

    .line 1037
    :pswitch_a
    move-object v15, v4

    .line 1038
    move/from16 v9, v19

    .line 1039
    .line 1040
    const/4 v1, -0x1

    .line 1041
    if-le v6, v1, :cond_29

    .line 1042
    .line 1043
    invoke-static {}, Lcom/apple/android/music/storeapi/bplist/d;->values()[Lcom/apple/android/music/storeapi/bplist/d;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v1

    .line 1047
    const/4 v3, 0x0

    .line 1048
    :goto_1e
    array-length v4, v1

    .line 1049
    if-ge v3, v4, :cond_29

    .line 1050
    .line 1051
    aget-object v4, v1, v3

    .line 1052
    .line 1053
    iget v10, v4, Lcom/apple/android/music/storeapi/bplist/d;->_value:I

    .line 1054
    .line 1055
    if-ne v10, v6, :cond_28

    .line 1056
    .line 1057
    goto :goto_1f

    .line 1058
    :cond_28
    add-int/lit8 v3, v3, 0x1

    .line 1059
    .line 1060
    goto :goto_1e

    .line 1061
    :cond_29
    const/4 v4, 0x0

    .line 1062
    :goto_1f
    const-string v1, "parsePrimitive: illegal primitive "

    .line 1063
    .line 1064
    if-eqz v4, :cond_2b

    .line 1065
    .line 1066
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 1067
    .line 1068
    .line 1069
    move-result v3

    .line 1070
    aget v3, v5, v3

    .line 1071
    .line 1072
    move/from16 v4, v16

    .line 1073
    .line 1074
    if-eq v3, v4, :cond_2a

    .line 1075
    .line 1076
    packed-switch v3, :pswitch_data_1

    .line 1077
    .line 1078
    .line 1079
    new-instance v0, Ljava/io/IOException;

    .line 1080
    .line 1081
    invoke-static {v6, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v1

    .line 1085
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    throw v0

    .line 1089
    :pswitch_b
    move-object v5, v14

    .line 1090
    goto :goto_20

    .line 1091
    :pswitch_c
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1092
    .line 1093
    goto :goto_20

    .line 1094
    :pswitch_d
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1095
    .line 1096
    goto :goto_20

    .line 1097
    :cond_2a
    move-object v5, v13

    .line 1098
    :goto_20
    invoke-virtual {v15, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1099
    .line 1100
    .line 1101
    add-int/lit8 v3, v21, 0x1

    .line 1102
    .line 1103
    move/from16 v19, v9

    .line 1104
    .line 1105
    move-object v4, v15

    .line 1106
    move-object/from16 v1, v20

    .line 1107
    .line 1108
    const/16 v16, 0x1

    .line 1109
    .line 1110
    goto/16 :goto_9

    .line 1111
    .line 1112
    :cond_2b
    new-instance v0, Ljava/io/IOException;

    .line 1113
    .line 1114
    invoke-static {v6, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v1

    .line 1118
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1119
    .line 1120
    .line 1121
    throw v0

    .line 1122
    :cond_2c
    move-object v15, v4

    .line 1123
    :goto_21
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1124
    .line 1125
    .line 1126
    move-result v0

    .line 1127
    new-array v0, v0, [Z

    .line 1128
    .line 1129
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1130
    .line 1131
    .line 1132
    move-result v1

    .line 1133
    const/16 v16, 0x1

    .line 1134
    .line 1135
    add-int/lit8 v1, v1, -0x1

    .line 1136
    .line 1137
    :goto_22
    if-ltz v1, :cond_2e

    .line 1138
    .line 1139
    aget-boolean v2, v0, v1

    .line 1140
    .line 1141
    if-eqz v2, :cond_2d

    .line 1142
    .line 1143
    goto :goto_23

    .line 1144
    :cond_2d
    invoke-static {v1, v4, v0}, Lcom/apple/android/music/storeapi/bplist/b;->g(ILjava/util/ArrayList;[Z)Ljava/lang/Object;

    .line 1145
    .line 1146
    .line 1147
    :goto_23
    add-int/lit8 v1, v1, -0x1

    .line 1148
    .line 1149
    goto :goto_22

    .line 1150
    :cond_2e
    new-instance v1, Lcom/apple/android/music/storeapi/bplist/a;

    .line 1151
    .line 1152
    const/4 v2, 0x0

    .line 1153
    invoke-direct {v1, v2}, Lcom/apple/android/music/storeapi/bplist/a;-><init>(I)V

    .line 1154
    .line 1155
    .line 1156
    move v3, v2

    .line 1157
    :goto_24
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1158
    .line 1159
    .line 1160
    move-result v2

    .line 1161
    if-ge v3, v2, :cond_33

    .line 1162
    .line 1163
    if-eqz v3, :cond_30

    .line 1164
    .line 1165
    aget-boolean v2, v0, v3

    .line 1166
    .line 1167
    if-eqz v2, :cond_30

    .line 1168
    .line 1169
    :cond_2f
    :goto_25
    const/4 v5, 0x0

    .line 1170
    goto :goto_26

    .line 1171
    :cond_30
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v2

    .line 1175
    if-eqz v2, :cond_2f

    .line 1176
    .line 1177
    if-ne v2, v14, :cond_31

    .line 1178
    .line 1179
    goto :goto_25

    .line 1180
    :cond_31
    if-ne v2, v13, :cond_32

    .line 1181
    .line 1182
    const/4 v5, 0x0

    .line 1183
    invoke-virtual {v1, v5}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 1184
    .line 1185
    .line 1186
    goto :goto_26

    .line 1187
    :cond_32
    const/4 v5, 0x0

    .line 1188
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 1189
    .line 1190
    .line 1191
    :goto_26
    add-int/lit8 v3, v3, 0x1

    .line 1192
    .line 1193
    goto :goto_24

    .line 1194
    :cond_33
    return-object v1

    .line 1195
    :cond_34
    new-instance v0, Ljava/io/IOException;

    .line 1196
    .line 1197
    const-string v1, "Cannot parse binary property list.  Data does not start with \'bplist00\' magic."

    .line 1198
    .line 1199
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1200
    .line 1201
    .line 1202
    throw v0

    .line 1203
    :pswitch_data_0
    .packed-switch 0x1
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

    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    :pswitch_data_1
    .packed-switch 0xc
        :pswitch_d
        :pswitch_c
        :pswitch_b
    .end packed-switch
.end method

.method public static c(I[B)J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    add-int/lit8 v0, p0, 0x1

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    .line 6
    aget-byte p0, p1, p0

    .line 7
    .line 8
    int-to-long p0, p0

    .line 9
    const-wide/16 v0, 0xff

    .line 10
    .line 11
    and-long/2addr p0, v0

    .line 12
    return-wide p0

    .line 13
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 14
    .line 15
    const-string v0, "Premature end of file starting at byte index "

    .line 16
    .line 17
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-direct {p1, p0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method

.method public static d(I[B)J
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    add-int/lit8 v0, p0, 0x4

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    .line 6
    aget-byte v0, p1, p0

    .line 7
    .line 8
    int-to-long v0, v0

    .line 9
    const-wide/16 v2, 0xff

    .line 10
    .line 11
    and-long/2addr v0, v2

    .line 12
    add-int/lit8 v4, p0, 0x1

    .line 13
    .line 14
    aget-byte v4, p1, v4

    .line 15
    .line 16
    int-to-long v4, v4

    .line 17
    and-long/2addr v4, v2

    .line 18
    add-int/lit8 v6, p0, 0x2

    .line 19
    .line 20
    aget-byte v6, p1, v6

    .line 21
    .line 22
    int-to-long v6, v6

    .line 23
    and-long/2addr v6, v2

    .line 24
    add-int/lit8 p0, p0, 0x3

    .line 25
    .line 26
    aget-byte p0, p1, p0

    .line 27
    .line 28
    int-to-long p0, p0

    .line 29
    and-long/2addr p0, v2

    .line 30
    const/16 v2, 0x18

    .line 31
    .line 32
    shl-long/2addr v0, v2

    .line 33
    const/16 v2, 0x10

    .line 34
    .line 35
    shl-long v2, v4, v2

    .line 36
    .line 37
    or-long/2addr v0, v2

    .line 38
    const/16 v2, 0x8

    .line 39
    .line 40
    shl-long v2, v6, v2

    .line 41
    .line 42
    or-long/2addr v0, v2

    .line 43
    or-long/2addr p0, v0

    .line 44
    return-wide p0

    .line 45
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 46
    .line 47
    const-string v0, "Premature end of file starting at byte index "

    .line 48
    .line 49
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-direct {p1, p0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public static e(I[B)J
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    add-int/lit8 v0, p0, 0x8

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/apple/android/music/storeapi/bplist/b;->d(I[B)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const/16 v2, 0x20

    .line 11
    .line 12
    shl-long/2addr v0, v2

    .line 13
    add-int/lit8 p0, p0, 0x4

    .line 14
    .line 15
    invoke-static {p0, p1}, Lcom/apple/android/music/storeapi/bplist/b;->d(I[B)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    const-wide v2, 0xffffffffL

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    and-long/2addr p0, v2

    .line 25
    or-long/2addr p0, v0

    .line 26
    return-wide p0

    .line 27
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 28
    .line 29
    const-string v0, "Premature end of file starting at byte index "

    .line 30
    .line 31
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-direct {p1, p0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1
.end method

.method public static f(I[B)J
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    add-int/lit8 v0, p0, 0x2

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    .line 6
    aget-byte v0, p1, p0

    .line 7
    .line 8
    int-to-long v0, v0

    .line 9
    const-wide/16 v2, 0xff

    .line 10
    .line 11
    and-long/2addr v0, v2

    .line 12
    add-int/lit8 p0, p0, 0x1

    .line 13
    .line 14
    aget-byte p0, p1, p0

    .line 15
    .line 16
    int-to-long p0, p0

    .line 17
    and-long/2addr p0, v2

    .line 18
    const/16 v2, 0x8

    .line 19
    .line 20
    shl-long/2addr v0, v2

    .line 21
    or-long/2addr p0, v0

    .line 22
    return-wide p0

    .line 23
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 24
    .line 25
    const-string v0, "Premature end of file starting at byte index "

    .line 26
    .line 27
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-direct {p1, p0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method

.method public static g(ILjava/util/ArrayList;[Z)Ljava/lang/Object;
    .locals 12

    .line 1
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/storeapi/bplist/a;->c:Lcom/apple/android/music/storeapi/bplist/a$d;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-interface {p1, p0, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-object p2

    .line 14
    :cond_0
    instance-of v2, v0, Lcom/apple/android/music/storeapi/bplist/a$a;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    const/4 v4, 0x0

    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/storeapi/bplist/a$a;

    .line 21
    .line 22
    iget-object v1, v0, Lcom/apple/android/music/storeapi/bplist/a$a;->a:[I

    .line 23
    .line 24
    array-length v1, v1

    .line 25
    new-instance v2, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, p0, v2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    :goto_0
    if-ge v4, v1, :cond_1

    .line 34
    .line 35
    iget-object p0, v0, Lcom/apple/android/music/storeapi/bplist/a$a;->a:[I

    .line 36
    .line 37
    aget p0, p0, v4

    .line 38
    .line 39
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/storeapi/bplist/b;->g(ILjava/util/ArrayList;[Z)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    aput-boolean v3, p2, p0

    .line 44
    .line 45
    invoke-interface {p1, p0, v5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    add-int/lit8 v4, v4, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    return-object v2

    .line 55
    :cond_2
    instance-of v2, v0, Lcom/apple/android/music/storeapi/bplist/a$e;

    .line 56
    .line 57
    if-eqz v2, :cond_4

    .line 58
    .line 59
    check-cast v0, Lcom/apple/android/music/storeapi/bplist/a$e;

    .line 60
    .line 61
    iget-object v1, v0, Lcom/apple/android/music/storeapi/bplist/a$e;->a:[I

    .line 62
    .line 63
    array-length v1, v1

    .line 64
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 65
    .line 66
    invoke-direct {v2, v1}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1, p0, v2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    :goto_1
    if-ge v4, v1, :cond_3

    .line 73
    .line 74
    iget-object p0, v0, Lcom/apple/android/music/storeapi/bplist/a$e;->a:[I

    .line 75
    .line 76
    aget p0, p0, v4

    .line 77
    .line 78
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/storeapi/bplist/b;->g(ILjava/util/ArrayList;[Z)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    aput-boolean v3, p2, p0

    .line 83
    .line 84
    invoke-interface {p1, p0, v5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    invoke-interface {v2, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    add-int/lit8 v4, v4, 0x1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    return-object v2

    .line 94
    :cond_4
    instance-of v2, v0, Lcom/apple/android/music/storeapi/bplist/a$b;

    .line 95
    .line 96
    if-eqz v2, :cond_8

    .line 97
    .line 98
    check-cast v0, Lcom/apple/android/music/storeapi/bplist/a$b;

    .line 99
    .line 100
    iget-object v2, v0, Lcom/apple/android/music/storeapi/bplist/a$b;->a:[I

    .line 101
    .line 102
    array-length v2, v2

    .line 103
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 104
    .line 105
    invoke-direct {v5, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 106
    .line 107
    .line 108
    invoke-interface {p1, p0, v5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    :goto_2
    if-ge v4, v2, :cond_7

    .line 112
    .line 113
    iget-object p0, v0, Lcom/apple/android/music/storeapi/bplist/a$b;->a:[I

    .line 114
    .line 115
    aget p0, p0, v4

    .line 116
    .line 117
    iget-object v6, v0, Lcom/apple/android/music/storeapi/bplist/a$b;->b:[I

    .line 118
    .line 119
    aget v6, v6, v4

    .line 120
    .line 121
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/storeapi/bplist/b;->g(ILjava/util/ArrayList;[Z)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    aput-boolean v3, p2, p0

    .line 126
    .line 127
    invoke-interface {p1, p0, v7}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    invoke-static {v6, p1, p2}, Lcom/apple/android/music/storeapi/bplist/b;->g(ILjava/util/ArrayList;[Z)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    aput-boolean v3, p2, v6

    .line 135
    .line 136
    invoke-interface {p1, v6, v8}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    if-eqz v7, :cond_6

    .line 140
    .line 141
    if-ne v7, v1, :cond_5

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_5
    invoke-interface {v5, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_6
    :goto_3
    sget-object v9, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 149
    .line 150
    new-instance v10, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    const-string v11, "key cannot be null, ignoring dictionary entry: key["

    .line 153
    .line 154
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v10, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    const-string p0, "]="

    .line 161
    .line 162
    invoke-virtual {v10, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    const-string v7, ", value["

    .line 169
    .line 170
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v10, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    sget-object v6, Lcom/apple/android/music/storeapi/bplist/b;->a:Ljava/util/logging/Logger;

    .line 187
    .line 188
    invoke-virtual {v6, v9, p0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    :goto_4
    add-int/lit8 v4, v4, 0x1

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_7
    return-object v5

    .line 195
    :cond_8
    return-object v0
.end method
