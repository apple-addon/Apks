.class public final Lz8/d;
.super LA8/a;
.source "MusicApp"


# instance fields
.field public final y:Lz8/a;


# direct methods
.method public constructor <init>(LH8/b;Lz8/a;Lz8/e;)V
    .locals 9

    .line 1
    const-string v0, "assetData"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v2, Lz8/f$e;->ASSET:Lz8/f$e;

    .line 7
    .line 8
    iget-object v0, p2, Lz8/a;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    iget-object v0, p2, Lz8/a;->g:Ljava/lang/String;

    .line 15
    .line 16
    const-string v1, ""

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    move-object v5, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v5, v0

    .line 23
    :goto_0
    iget-object v0, p2, Lz8/a;->i:Ljava/lang/String;

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    move-object v6, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object v6, v0

    .line 30
    :goto_1
    iget-object v0, p2, Lz8/a;->j:Ljava/lang/String;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    move-object v7, v1

    .line 35
    move-object v3, p1

    .line 36
    move-object v8, p3

    .line 37
    move-object v1, p0

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object v7, v0

    .line 40
    move-object v1, p0

    .line 41
    move-object v3, p1

    .line 42
    move-object v8, p3

    .line 43
    :goto_2
    invoke-direct/range {v1 .. v8}, LA8/a;-><init>(Lz8/f$e;LH8/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz8/e;)V

    .line 44
    .line 45
    .line 46
    iput-object p2, v1, Lz8/d;->y:Lz8/a;

    .line 47
    .line 48
    return-void
.end method

.method public static o(Ljava/io/File;Lz8/a;)V
    .locals 12

    .line 1
    iget-object v0, p1, Lz8/a;->k:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "HLS"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_c

    .line 10
    .line 11
    iget v0, p1, Lz8/a;->c:I

    .line 12
    .line 13
    iget-object v1, p1, Lz8/a;->e:Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    iget-object v2, p1, Lz8/a;->d:Ljava/util/LinkedHashMap;

    .line 16
    .line 17
    const/4 v3, 0x3

    .line 18
    if-ne v0, v3, :cond_a

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Iterable;

    .line 25
    .line 26
    invoke-static {v0}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, [B

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/lang/Iterable;

    .line 41
    .line 42
    invoke-static {v0}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, [B

    .line 51
    .line 52
    new-instance v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;

    .line 53
    .line 54
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;-><init>(Ljava/io/File;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->processAsset(Ljava/util/Map;Ljava/util/Map;)V

    .line 58
    .line 59
    .line 60
    new-instance v0, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 61
    .line 62
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>()V

    .line 63
    .line 64
    .line 65
    new-instance v4, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;

    .line 66
    .line 67
    invoke-direct {v4, p0}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;-><init>(Ljava/io/File;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v4, v0}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->extractSinfs(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    const-string v5, " trackId: "

    .line 86
    .line 87
    const-string v6, " url: "

    .line 88
    .line 89
    const-string v7, "adamId: "

    .line 90
    .line 91
    const/4 v8, 0x0

    .line 92
    if-eqz v4, :cond_3

    .line 93
    .line 94
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    check-cast v4, Ljava/util/Map$Entry;

    .line 99
    .line 100
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    check-cast v4, Ljava/lang/Number;

    .line 105
    .line 106
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    invoke-virtual {v2, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    check-cast v9, [B

    .line 119
    .line 120
    invoke-virtual {v0, v4}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getSinf1(I)[B

    .line 121
    .line 122
    .line 123
    move-result-object v10

    .line 124
    invoke-static {v9, v10}, Ljava/util/Arrays;->equals([B[B)Z

    .line 125
    .line 126
    .line 127
    move-result v11

    .line 128
    if-nez v11, :cond_0

    .line 129
    .line 130
    iget-object p0, p1, Lz8/a;->b:Ljava/lang/String;

    .line 131
    .line 132
    iget-object p1, p1, Lz8/a;->g:Ljava/lang/String;

    .line 133
    .line 134
    if-eqz v9, :cond_1

    .line 135
    .line 136
    array-length v0, v9

    .line 137
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    goto :goto_0

    .line 142
    :cond_1
    move-object v0, v8

    .line 143
    :goto_0
    if-eqz v10, :cond_2

    .line 144
    .line 145
    array-length v1, v10

    .line 146
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    :cond_2
    invoke-static {v7, v4, p0, v5, v6}, LJ3/G;->c(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const-string p1, " inSinf1Size: "

    .line 158
    .line 159
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    const-string p1, " outSinf1Size: "

    .line 166
    .line 167
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    new-instance p1, LB8/d;

    .line 178
    .line 179
    invoke-direct {p1, p0}, LB8/d;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw p1

    .line 183
    :cond_3
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 192
    .line 193
    .line 194
    move-result v4

    .line 195
    if-eqz v4, :cond_7

    .line 196
    .line 197
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    check-cast v4, Ljava/util/Map$Entry;

    .line 202
    .line 203
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    check-cast v4, Ljava/lang/Number;

    .line 208
    .line 209
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    .line 215
    .line 216
    move-result-object v9

    .line 217
    invoke-virtual {v1, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v9

    .line 221
    check-cast v9, [B

    .line 222
    .line 223
    invoke-virtual {v0, v4}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getSinf2(I)[B

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    invoke-static {v9, v4}, Ljava/util/Arrays;->equals([B[B)Z

    .line 228
    .line 229
    .line 230
    move-result v10

    .line 231
    if-nez v10, :cond_4

    .line 232
    .line 233
    iget-object p0, p1, Lz8/a;->b:Ljava/lang/String;

    .line 234
    .line 235
    iget-object p1, p1, Lz8/a;->g:Ljava/lang/String;

    .line 236
    .line 237
    if-eqz v9, :cond_5

    .line 238
    .line 239
    array-length v0, v9

    .line 240
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    goto :goto_1

    .line 245
    :cond_5
    move-object v0, v8

    .line 246
    :goto_1
    if-eqz v4, :cond_6

    .line 247
    .line 248
    array-length v1, v4

    .line 249
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 250
    .line 251
    .line 252
    move-result-object v8

    .line 253
    :cond_6
    const-string v1, " inSinf2Size: "

    .line 254
    .line 255
    invoke-static {v7, p0, v6, p1, v1}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    const-string p1, " outSinf2Size: "

    .line 263
    .line 264
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {p0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object p0

    .line 274
    new-instance p1, LB8/d;

    .line 275
    .line 276
    invoke-direct {p1, p0}, LB8/d;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    throw p1

    .line 280
    :cond_7
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    check-cast p0, Ljava/lang/Iterable;

    .line 285
    .line 286
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    if-eqz v1, :cond_c

    .line 295
    .line 296
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    check-cast v1, Ljava/lang/Number;

    .line 301
    .line 302
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    :try_start_0
    new-instance v2, Lta/b;

    .line 307
    .line 308
    const/4 v4, 0x0

    .line 309
    invoke-direct {v2, v4}, Lta/b;-><init>(I)V

    .line 310
    .line 311
    .line 312
    new-instance v4, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 313
    .line 314
    invoke-direct {v4}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;-><init>()V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getSinf1(I)[B

    .line 318
    .line 319
    .line 320
    move-result-object v9

    .line 321
    iput-object v9, v4, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 322
    .line 323
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getSinf2(I)[B

    .line 324
    .line 325
    .line 326
    move-result-object v9

    .line 327
    iput-object v9, v4, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 328
    .line 329
    iput v3, v4, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 330
    .line 331
    invoke-virtual {v2, v4}, Lta/b;->createDecryptoProxy(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v2}, Lta/b;->destroyDecryptoProxy()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 335
    .line 336
    .line 337
    goto :goto_2

    .line 338
    :catch_0
    move-exception p0

    .line 339
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    iget-object v2, p1, Lz8/a;->b:Ljava/lang/String;

    .line 343
    .line 344
    iget-object p1, p1, Lz8/a;->g:Ljava/lang/String;

    .line 345
    .line 346
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getSinf1(I)[B

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    if-eqz v3, :cond_8

    .line 351
    .line 352
    array-length v3, v3

    .line 353
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    goto :goto_3

    .line 358
    :cond_8
    move-object v3, v8

    .line 359
    :goto_3
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getSinf2(I)[B

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    if-eqz v0, :cond_9

    .line 364
    .line 365
    array-length v0, v0

    .line 366
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 367
    .line 368
    .line 369
    move-result-object v8

    .line 370
    :cond_9
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object p0

    .line 374
    invoke-static {v7, v1, v2, v5, v6}, LJ3/G;->c(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    const-string p1, " sinf1: "

    .line 382
    .line 383
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    const-string p1, " sinf2: "

    .line 390
    .line 391
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    const-string p1, " msg: "

    .line 398
    .line 399
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object p0

    .line 409
    new-instance p1, LB8/c;

    .line 410
    .line 411
    const-string v0, "msg"

    .line 412
    .line 413
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    throw p1

    .line 420
    :cond_a
    iget-object p1, p1, Lz8/a;->f:Ljava/util/LinkedHashMap;

    .line 421
    .line 422
    if-eqz p1, :cond_b

    .line 423
    .line 424
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 425
    .line 426
    .line 427
    move-result v0

    .line 428
    if-nez v0, :cond_b

    .line 429
    .line 430
    invoke-virtual {p1}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    check-cast v0, Ljava/lang/Iterable;

    .line 435
    .line 436
    invoke-static {v0}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v0

    .line 440
    invoke-virtual {p1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    check-cast v0, [B

    .line 445
    .line 446
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    check-cast v0, Ljava/lang/Iterable;

    .line 451
    .line 452
    invoke-static {v0}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    invoke-virtual {v2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    check-cast v0, [B

    .line 461
    .line 462
    new-instance v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;

    .line 463
    .line 464
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;-><init>(Ljava/io/File;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v0, p1, v2}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->processAsset(Ljava/util/Map;Ljava/util/Map;)V

    .line 468
    .line 469
    .line 470
    return-void

    .line 471
    :cond_b
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 472
    .line 473
    .line 474
    move-result p1

    .line 475
    if-nez p1, :cond_c

    .line 476
    .line 477
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 478
    .line 479
    .line 480
    move-result p1

    .line 481
    if-eqz p1, :cond_c

    .line 482
    .line 483
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 484
    .line 485
    .line 486
    move-result-object p1

    .line 487
    check-cast p1, Ljava/lang/Iterable;

    .line 488
    .line 489
    invoke-static {p1}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object p1

    .line 493
    invoke-virtual {v2, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object p1

    .line 497
    check-cast p1, [B

    .line 498
    .line 499
    new-instance p1, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;

    .line 500
    .line 501
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;-><init>(Ljava/io/File;)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {p1, v2, v1}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->processAsset(Ljava/util/Map;Ljava/util/Map;)V

    .line 505
    .line 506
    .line 507
    :cond_c
    return-void
.end method


# virtual methods
.method public final d()J
    .locals 3

    .line 1
    iget-object v0, p0, LA8/a;->b:LH8/b;

    .line 2
    .line 3
    iget-object v0, v0, LH8/b;->e:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, p0, Lz8/d;->y:Lz8/a;

    .line 6
    .line 7
    iget-wide v1, v0, Lz8/a;->h:J

    .line 8
    .line 9
    iget-object v0, v0, Lz8/a;->k:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, LA8/a;->f:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, LA8/a;->e:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance v0, Ljava/io/File;

    .line 36
    .line 37
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    return-wide v0

    .line 51
    :cond_0
    const-wide/16 v0, 0x0

    .line 52
    .line 53
    return-wide v0
.end method

.method public final e()J
    .locals 2

    .line 1
    iget-object p0, p0, Lz8/d;->y:Lz8/a;

    .line 2
    .line 3
    iget-wide v0, p0, Lz8/a;->h:J

    .line 4
    .line 5
    return-wide v0
.end method

.method public final h()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lz8/d;->y:Lz8/a;

    .line 2
    .line 3
    iget-object p0, p0, Lz8/a;->k:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public final j(Ljava/io/File;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "reason"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lz8/d;->y:Lz8/a;

    .line 7
    .line 8
    iget-object p2, p0, Lz8/a;->k:Ljava/lang/String;

    .line 9
    .line 10
    const-string v0, "HLS"

    .line 11
    .line 12
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    new-instance p1, Ljava/io/File;

    .line 19
    .line 20
    iget-object p0, p0, Lz8/a;->j:Ljava/lang/String;

    .line 21
    .line 22
    invoke-direct {p1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1}, LH1/a;->h(Ljava/io/File;)Z

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-static {p1}, LH1/a;->h(Ljava/io/File;)Z

    .line 30
    .line 31
    .line 32
    return-void
.end method
