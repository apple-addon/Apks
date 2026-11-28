.class public Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mExtPlaylistDir:Ljava/io/File;

.field private mIntPlaylistDir:Ljava/io/File;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageUtils;->getCacheDirectory(Landroid/content/Context;Z)Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const-string v4, "playlist"

    .line 14
    .line 15
    invoke-virtual {v1, v4}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    invoke-virtual {v1, v4, v2}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    invoke-virtual {v5}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    if-nez v6, :cond_0

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    move-object v5, v3

    .line 33
    :cond_0
    const-string v6, " success."

    .line 34
    .line 35
    const-string v7, " failed."

    .line 36
    .line 37
    const-string v8, " to "

    .line 38
    .line 39
    const-string v9, "copy "

    .line 40
    .line 41
    if-eqz v3, :cond_4

    .line 42
    .line 43
    new-instance v10, Ljava/io/File;

    .line 44
    .line 45
    invoke-direct {v10, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v10}, Ljava/io/File;->exists()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_4

    .line 53
    .line 54
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 55
    .line 56
    const-string v4, "has cache playlist dir, move it to internal playlist dir"

    .line 57
    .line 58
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v10}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    array-length v4, v3

    .line 66
    const/4 v11, 0x0

    .line 67
    :goto_0
    if-ge v11, v4, :cond_2

    .line 68
    .line 69
    aget-object v12, v3, v11

    .line 70
    .line 71
    invoke-virtual {v12}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v13

    .line 75
    new-instance v14, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    sget-object v15, Ljava/io/File;->separator:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v12}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const/4 v14, 0x0

    .line 100
    invoke-static {v13, v2, v14}, Lcom/auraudio/music/smartplayer/utils/Util;->copyFile(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_1

    .line 105
    .line 106
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 107
    .line 108
    new-instance v13, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v12}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v14

    .line 120
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v12}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v14

    .line 136
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v13

    .line 146
    invoke-virtual {v2, v13}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v12}, Ljava/io/File;->delete()Z

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_1
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 154
    .line 155
    new-instance v13, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v12}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v14

    .line 167
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v12}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v12

    .line 183
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v12

    .line 193
    invoke-virtual {v2, v12}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    :goto_1
    add-int/lit8 v11, v11, 0x1

    .line 197
    .line 198
    const/4 v2, 0x0

    .line 199
    goto/16 :goto_0

    .line 200
    .line 201
    :cond_2
    invoke-virtual {v10}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    array-length v2, v2

    .line 206
    if-nez v2, :cond_3

    .line 207
    .line 208
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 209
    .line 210
    const-string v3, "cache dir is null, delete it."

    .line 211
    .line 212
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v10}, Ljava/io/File;->delete()Z

    .line 216
    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_3
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 220
    .line 221
    const-string v3, "cache dir not null."

    .line 222
    .line 223
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_4
    :goto_2
    if-eqz v5, :cond_7

    .line 227
    .line 228
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    if-eqz v2, :cond_7

    .line 233
    .line 234
    invoke-virtual {v5}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 239
    .line 240
    new-instance v4, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    const-string v10, "has ext playlist dir, move it to internal playlist dir, file count : "

    .line 246
    .line 247
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    array-length v10, v2

    .line 251
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    array-length v3, v2

    .line 262
    if-lez v3, :cond_5

    .line 263
    .line 264
    array-length v3, v2

    .line 265
    const/4 v14, 0x0

    .line 266
    :goto_3
    if-ge v14, v3, :cond_5

    .line 267
    .line 268
    aget-object v4, v2, v14

    .line 269
    .line 270
    sget-object v10, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 271
    .line 272
    new-instance v11, Ljava/lang/StringBuilder;

    .line 273
    .line 274
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 275
    .line 276
    .line 277
    const-string v12, "    "

    .line 278
    .line 279
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v4

    .line 289
    invoke-virtual {v10, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    add-int/lit8 v14, v14, 0x1

    .line 293
    .line 294
    goto :goto_3

    .line 295
    :cond_5
    invoke-virtual {v5}, Ljava/io/File;->isDirectory()Z

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-eqz v2, :cond_7

    .line 300
    .line 301
    invoke-virtual {v5}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    array-length v3, v2

    .line 306
    const/4 v14, 0x0

    .line 307
    :goto_4
    if-ge v14, v3, :cond_7

    .line 308
    .line 309
    aget-object v4, v2, v14

    .line 310
    .line 311
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v10

    .line 315
    new-instance v11, Ljava/lang/StringBuilder;

    .line 316
    .line 317
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    sget-object v12, Ljava/io/File;->separator:Ljava/lang/String;

    .line 324
    .line 325
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v13

    .line 332
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v11

    .line 339
    const/4 v13, 0x0

    .line 340
    invoke-static {v10, v11, v13}, Lcom/auraudio/music/smartplayer/utils/Util;->copyFile(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 341
    .line 342
    .line 343
    move-result v10

    .line 344
    if-eqz v10, :cond_6

    .line 345
    .line 346
    sget-object v10, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 347
    .line 348
    new-instance v11, Ljava/lang/StringBuilder;

    .line 349
    .line 350
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v15

    .line 360
    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v12

    .line 376
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 377
    .line 378
    .line 379
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 380
    .line 381
    .line 382
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v11

    .line 386
    invoke-virtual {v10, v11}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v4}, Ljava/io/File;->delete()Z

    .line 390
    .line 391
    .line 392
    goto :goto_5

    .line 393
    :cond_6
    sget-object v10, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 394
    .line 395
    new-instance v11, Ljava/lang/StringBuilder;

    .line 396
    .line 397
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v15

    .line 407
    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 414
    .line 415
    .line 416
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v4

    .line 433
    invoke-virtual {v10, v4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 434
    .line 435
    .line 436
    :goto_5
    add-int/lit8 v14, v14, 0x1

    .line 437
    .line 438
    goto/16 :goto_4

    .line 439
    .line 440
    :cond_7
    if-eqz v1, :cond_a

    .line 441
    .line 442
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 443
    .line 444
    .line 445
    move-result v2

    .line 446
    if-eqz v2, :cond_a

    .line 447
    .line 448
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->mIntPlaylistDir:Ljava/io/File;

    .line 449
    .line 450
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->mExtPlaylistDir:Ljava/io/File;

    .line 451
    .line 452
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    if-nez v1, :cond_9

    .line 457
    .line 458
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->mIntPlaylistDir:Ljava/io/File;

    .line 459
    .line 460
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 461
    .line 462
    .line 463
    move-result v1

    .line 464
    if-nez v1, :cond_9

    .line 465
    .line 466
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->mExtPlaylistDir:Ljava/io/File;

    .line 467
    .line 468
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 469
    .line 470
    .line 471
    move-result v1

    .line 472
    if-nez v1, :cond_9

    .line 473
    .line 474
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->mExtPlaylistDir:Ljava/io/File;

    .line 475
    .line 476
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 477
    .line 478
    .line 479
    move-result v1

    .line 480
    if-eqz v1, :cond_8

    .line 481
    .line 482
    goto :goto_6

    .line 483
    :cond_8
    new-instance v1, Ljava/io/FileNotFoundException;

    .line 484
    .line 485
    const-string v2, "Cann\'t create playlist dir."

    .line 486
    .line 487
    invoke-direct {v1, v2}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    throw v1

    .line 491
    :cond_9
    :goto_6
    return-void

    .line 492
    :cond_a
    new-instance v1, Ljava/io/FileNotFoundException;

    .line 493
    .line 494
    const-string v2, "Cann\'t create files dir."

    .line 495
    .line 496
    invoke-direct {v1, v2}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    throw v1
.end method

.method private isOldPlaylist(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p1, p1, La9/b;

    .line 2
    .line 3
    return p1
.end method

.method private restorePlaylistImpl(Ljava/lang/Object;Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->isOldPlaylist(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "Transform Old Playlist to New : "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    check-cast p1, La9/b;

    .line 34
    .line 35
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->tranformOldPlaylistToNewPlaylist(La9/b;)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-nez p2, :cond_0

    .line 44
    .line 45
    const-string v1, "!!!delete old playlist error!!!"

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    if-eqz p2, :cond_2

    .line 51
    .line 52
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->save()Z

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 57
    .line 58
    :cond_2
    :goto_0
    return-object p1
.end method

.method private selectFile(Ljava/lang/String;)Ljava/io/File;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->mIntPlaylistDir:Ljava/io/File;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/io/File;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->mIntPlaylistDir:Ljava/io/File;

    .line 14
    .line 15
    invoke-direct {v0, v1, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->mExtPlaylistDir:Ljava/io/File;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    new-instance v0, Ljava/io/File;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->mExtPlaylistDir:Ljava/io/File;

    .line 32
    .line 33
    invoke-direct {v0, v1, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_1
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 38
    .line 39
    const-string v0, "!!!no playlist dir!!!"

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    return-object p1
.end method

.method private tranformOldPlaylistToNewPlaylist(La9/b;)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;
    .locals 8

    .line 1
    invoke-virtual {p1}, La9/b;->items()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->transformOldAudioItemListToNew(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;

    .line 10
    .line 11
    invoke-virtual {p1}, La9/b;->name()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v7, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    move-object v1, v0

    .line 20
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZZ)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method


# virtual methods
.method public beginTransaction()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public delete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->name()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->selectFile(Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    .line 2
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    return-void
.end method

.method public delete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;I)Z
    .locals 0

    .line 3
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "delete(IPlaylist playlist, int position)"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public endTransaction()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public hasTransactionSupport()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public rename(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->selectFile(Ljava/lang/String;)Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->save(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->selectFile(Ljava/lang/String;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    :try_start_0
    new-instance v1, Ljava/io/FileInputStream;

    .line 7
    .line 8
    invoke-direct {v1, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, Ljava/io/ObjectInputStream;

    .line 12
    .line 13
    invoke-direct {v2, v1}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-direct {p0, v3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->restorePlaylistImpl(Ljava/lang/Object;Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->close()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/io/FileInputStream;->close()V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_3

    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto :goto_0

    .line 33
    :catch_1
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :catch_2
    move-exception p1

    .line 36
    goto :goto_2

    .line 37
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    goto :goto_3

    .line 41
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :goto_3
    return-object v0
.end method

.method public save(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;->selectFile(Ljava/lang/String;)Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    :try_start_0
    new-instance v3, Ljava/io/RandomAccessFile;

    .line 21
    .line 22
    const-string v4, "rw"

    .line 23
    .line 24
    invoke-direct {v3, v0, v4}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_5
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 25
    .line 26
    .line 27
    :try_start_1
    new-instance v0, Ljava/io/FileOutputStream;

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-direct {v0, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 34
    .line 35
    .line 36
    new-instance v4, Ljava/io/ObjectOutputStream;

    .line 37
    .line 38
    invoke-direct {v4, v0}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    .line 40
    .line 41
    :try_start_2
    invoke-virtual {v4, p1}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4}, Ljava/io/ObjectOutputStream;->flush()V
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    .line 46
    .line 47
    :try_start_3
    invoke-virtual {v4}, Ljava/io/ObjectOutputStream;->close()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception p1

    .line 55
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :goto_0
    const/4 v1, 0x1

    .line 59
    goto :goto_5

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    move-object v2, v4

    .line 62
    goto :goto_6

    .line 63
    :catch_1
    move-exception p1

    .line 64
    move-object v2, v4

    .line 65
    goto :goto_1

    .line 66
    :catch_2
    move-exception p1

    .line 67
    move-object v2, v4

    .line 68
    goto :goto_4

    .line 69
    :catchall_1
    move-exception p1

    .line 70
    goto :goto_6

    .line 71
    :catch_3
    move-exception p1

    .line 72
    goto :goto_1

    .line 73
    :catch_4
    move-exception p1

    .line 74
    goto :goto_4

    .line 75
    :catchall_2
    move-exception p1

    .line 76
    move-object v3, v2

    .line 77
    goto :goto_6

    .line 78
    :catch_5
    move-exception p1

    .line 79
    move-object v3, v2

    .line 80
    goto :goto_1

    .line 81
    :catch_6
    move-exception p1

    .line 82
    move-object v3, v2

    .line 83
    goto :goto_4

    .line 84
    :goto_1
    :try_start_4
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 85
    .line 86
    .line 87
    if-eqz v2, :cond_1

    .line 88
    .line 89
    :try_start_5
    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->close()V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :catch_7
    move-exception p1

    .line 94
    goto :goto_3

    .line 95
    :cond_1
    :goto_2
    if-eqz v3, :cond_3

    .line 96
    .line 97
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_7

    .line 98
    .line 99
    .line 100
    goto :goto_5

    .line 101
    :goto_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    goto :goto_5

    .line 105
    :goto_4
    :try_start_6
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 106
    .line 107
    .line 108
    if-eqz v2, :cond_2

    .line 109
    .line 110
    :try_start_7
    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->close()V

    .line 111
    .line 112
    .line 113
    :cond_2
    if-eqz v3, :cond_3

    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_7

    .line 116
    .line 117
    .line 118
    :cond_3
    :goto_5
    return v1

    .line 119
    :goto_6
    if-eqz v2, :cond_4

    .line 120
    .line 121
    :try_start_8
    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->close()V

    .line 122
    .line 123
    .line 124
    goto :goto_7

    .line 125
    :catch_8
    move-exception v0

    .line 126
    goto :goto_8

    .line 127
    :cond_4
    :goto_7
    if-eqz v3, :cond_5

    .line 128
    .line 129
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_8

    .line 130
    .line 131
    .line 132
    goto :goto_9

    .line 133
    :goto_8
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    :goto_9
    throw p1
.end method

.method public saveAudioInfoList(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p2, "saveAudioInfoList(IPlaylist playlist, List<AudioInfo> items)"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public saveAudioItemList(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p2, "saveAudioItemList(IPlaylist playlist, List<AudioItem> items)"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public saveItem(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "saveItem(IPlaylist playlist, AudioItem item)"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public saveItem(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "saveItem(IPlaylist playlist, AudioInfo item)"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setTransactionSuccessful()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public timestamp(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method
