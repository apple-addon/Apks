.class public final Lׅ/vw0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Lׅ/ye0;

.field public final B:Lׅ/sl1;

.field public final А:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final В:Landroid/content/Context;

.field public volatile х:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/atomic/AtomicInteger;Lׅ/ye0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/sl1;

    .line 5
    .line 6
    invoke-direct {v0}, Lׅ/sl1;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/vw0;->B:Lׅ/sl1;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lׅ/vw0;->В:Landroid/content/Context;

    .line 16
    .line 17
    iput-object p2, p0, Lׅ/vw0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 18
    .line 19
    iput-object p3, p0, Lׅ/vw0;->A:Lׅ/ye0;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final B(Lׅ/an;)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    iget-object v0, v1, Lׅ/vw0;->В:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, Lׅ/qq;->B(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    iget-object v0, v1, Lׅ/vw0;->В:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {v0}, Lׅ/qq;->y(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    const/4 v5, 0x0

    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    invoke-static {v0}, Lׅ/qq;->x(Landroid/content/Context;)Ljava/util/TreeSet;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    move-object v4, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {v0}, Lׅ/qq;->B(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    const-string v6, "/storage/"

    .line 31
    .line 32
    const-string v7, "null cannot be cast to non-null type com.auris.audioplayer.data.DataHostUtils"

    .line 33
    .line 34
    const-string v8, "DataHostUtils"

    .line 35
    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    invoke-static {v0}, Lׅ/qq;->x(Landroid/content/Context;)Ljava/util/TreeSet;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-static {}, Lkotlin/text/StringsKt;->Н()Ljava/util/Comparator;

    .line 43
    .line 44
    .line 45
    move-result-object v9

    .line 46
    new-array v10, v5, [Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {v9, v10}, Lkotlin/collections/SetsKt;->B(Ljava/util/Comparator;[Ljava/lang/Object;)Ljava/util/TreeSet;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    invoke-virtual {v0, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    check-cast v0, Lׅ/is;

    .line 60
    .line 61
    new-instance v0, Lׅ/yf0;

    .line 62
    .line 63
    const/16 v7, 0x1b

    .line 64
    .line 65
    invoke-direct {v0, v7, v9}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance v7, Lׅ/qv;

    .line 69
    .line 70
    invoke-direct {v7, v0}, Lׅ/qv;-><init>(Lׅ/yf0;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v7, v6}, Lcom/auris/audioplayer/scanner/folder/DirScanner;->В(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v4, v9}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    invoke-static {}, Lkotlin/text/StringsKt;->Н()Ljava/util/Comparator;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    new-array v9, v5, [Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v4, v9}, Lkotlin/collections/SetsKt;->B(Ljava/util/Comparator;[Ljava/lang/Object;)Ljava/util/TreeSet;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v0, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    check-cast v0, Lׅ/is;

    .line 98
    .line 99
    new-instance v0, Lׅ/yf0;

    .line 100
    .line 101
    const/16 v7, 0x1b

    .line 102
    .line 103
    invoke-direct {v0, v7, v4}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    new-instance v7, Lׅ/qv;

    .line 107
    .line 108
    invoke-direct {v7, v0}, Lׅ/qv;-><init>(Lׅ/yf0;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v7, v6}, Lcom/auris/audioplayer/scanner/folder/DirScanner;->В(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :goto_0
    iget-object v0, v1, Lׅ/vw0;->В:Landroid/content/Context;

    .line 115
    .line 116
    invoke-static {v0}, Lׅ/qq;->X(Landroid/content/Context;)[Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    new-instance v6, Ljava/util/ArrayList;

    .line 121
    .line 122
    const/16 v7, 0x10

    .line 123
    .line 124
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 125
    .line 126
    .line 127
    const-string v7, "/storage/emulated/legacy"

    .line 128
    .line 129
    invoke-static {v7}, Lׅ/uh;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v11

    .line 133
    array-length v7, v0

    .line 134
    const/4 v14, 0x0

    .line 135
    :goto_1
    if-ge v14, v7, :cond_5

    .line 136
    .line 137
    aget-object v15, v0, v14

    .line 138
    .line 139
    invoke-virtual {v11, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    if-eqz v8, :cond_3

    .line 144
    .line 145
    iget-object v8, v2, Lׅ/an;->X:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v8, Ljava/util/TreeSet;

    .line 148
    .line 149
    invoke-virtual {v8}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object v16

    .line 153
    :cond_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    if-eqz v8, :cond_4

    .line 158
    .line 159
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    check-cast v8, Ljava/lang/String;

    .line 164
    .line 165
    const/4 v12, 0x0

    .line 166
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 167
    .line 168
    .line 169
    move-result v13

    .line 170
    const/4 v9, 0x0

    .line 171
    const/4 v10, 0x0

    .line 172
    invoke-virtual/range {v8 .. v13}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 173
    .line 174
    .line 175
    move-result v8

    .line 176
    if-eqz v8, :cond_2

    .line 177
    .line 178
    :cond_3
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    :cond_4
    add-int/lit8 v14, v14, 0x1

    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_5
    iget-object v0, v2, Lׅ/an;->X:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v0, Ljava/util/TreeSet;

    .line 187
    .line 188
    invoke-virtual {v0}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    :cond_6
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_7

    .line 197
    .line 198
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    move-object v9, v0

    .line 203
    check-cast v9, Ljava/lang/String;

    .line 204
    .line 205
    invoke-static {v9}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_6

    .line 210
    .line 211
    :try_start_0
    iget-object v0, v1, Lׅ/vw0;->B:Lׅ/sl1;

    .line 212
    .line 213
    iget-object v10, v1, Lׅ/vw0;->В:Landroid/content/Context;

    .line 214
    .line 215
    invoke-virtual {v0, v10, v9}, Lׅ/sl1;->y(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 219
    goto :goto_3

    .line 220
    :catchall_0
    move-exception v0

    .line 221
    const-string v10, "MusicFoldersLoaderJob"

    .line 222
    .line 223
    invoke-static {v10, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 224
    .line 225
    .line 226
    const/4 v8, 0x0

    .line 227
    :goto_3
    invoke-static {v8}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-eqz v0, :cond_6

    .line 232
    .line 233
    invoke-interface {v7}, Ljava/util/Iterator;->remove()V

    .line 234
    .line 235
    .line 236
    goto :goto_2

    .line 237
    :cond_7
    iget-boolean v0, v1, Lׅ/vw0;->х:Z

    .line 238
    .line 239
    if-eqz v0, :cond_8

    .line 240
    .line 241
    goto/16 :goto_17

    .line 242
    .line 243
    :cond_8
    const/4 v0, 0x0

    .line 244
    :goto_4
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    const/4 v9, 0x1

    .line 249
    if-ge v0, v7, :cond_1e

    .line 250
    .line 251
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    move-object v12, v7

    .line 256
    check-cast v12, Ljava/lang/String;

    .line 257
    .line 258
    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 259
    .line 260
    invoke-virtual {v12, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v10

    .line 264
    iget-object v11, v1, Lׅ/vw0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 265
    .line 266
    invoke-virtual {v11}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 267
    .line 268
    .line 269
    move-result v11

    .line 270
    iget-object v13, v1, Lׅ/vw0;->B:Lׅ/sl1;

    .line 271
    .line 272
    iget-object v14, v1, Lׅ/vw0;->В:Landroid/content/Context;

    .line 273
    .line 274
    const v15, 0x7f0802c1

    .line 275
    .line 276
    .line 277
    invoke-virtual {v14, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v15

    .line 281
    const-string v20, ""

    .line 282
    .line 283
    if-eqz v15, :cond_9

    .line 284
    .line 285
    goto :goto_5

    .line 286
    :cond_9
    move-object/from16 v15, v20

    .line 287
    .line 288
    :goto_5
    invoke-virtual {v13, v14, v12, v15}, Lׅ/sl1;->x(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lׅ/xx1;

    .line 289
    .line 290
    .line 291
    move-result-object v13

    .line 292
    invoke-static {v12}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 293
    .line 294
    .line 295
    move-result v15

    .line 296
    invoke-static {v12}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 297
    .line 298
    .line 299
    move-result v14

    .line 300
    invoke-static {v12}, Lׅ/rl1;->b(Ljava/lang/String;)Z

    .line 301
    .line 302
    .line 303
    move-result v16

    .line 304
    if-eqz v14, :cond_b

    .line 305
    .line 306
    if-nez v15, :cond_a

    .line 307
    .line 308
    iget-object v14, v1, Lׅ/vw0;->B:Lׅ/sl1;

    .line 309
    .line 310
    iget-object v8, v1, Lׅ/vw0;->В:Landroid/content/Context;

    .line 311
    .line 312
    invoke-virtual {v14, v8, v12}, Lׅ/sl1;->А(Landroid/content/Context;Ljava/lang/String;)Lׅ/g4;

    .line 313
    .line 314
    .line 315
    move-result-object v8

    .line 316
    if-eqz v8, :cond_b

    .line 317
    .line 318
    :cond_a
    move/from16 v8, v16

    .line 319
    .line 320
    const/16 v16, 0x1

    .line 321
    .line 322
    goto :goto_6

    .line 323
    :cond_b
    move/from16 v8, v16

    .line 324
    .line 325
    const/16 v16, 0x0

    .line 326
    .line 327
    :goto_6
    if-eqz v3, :cond_c

    .line 328
    .line 329
    if-eqz v8, :cond_c

    .line 330
    .line 331
    const/4 v8, 0x1

    .line 332
    goto :goto_7

    .line 333
    :cond_c
    const/4 v8, 0x0

    .line 334
    :goto_7
    invoke-static {v12}, Lׅ/rl1;->g(Ljava/lang/String;)Z

    .line 335
    .line 336
    .line 337
    move-result v14

    .line 338
    if-eqz v14, :cond_d

    .line 339
    .line 340
    if-eqz v16, :cond_e

    .line 341
    .line 342
    :cond_d
    if-eqz v8, :cond_f

    .line 343
    .line 344
    iget-object v14, v1, Lׅ/vw0;->В:Landroid/content/Context;

    .line 345
    .line 346
    invoke-static {v14}, Lׅ/wp0;->А(Landroid/content/Context;)Z

    .line 347
    .line 348
    .line 349
    move-result v14

    .line 350
    if-eqz v14, :cond_f

    .line 351
    .line 352
    :cond_e
    const/16 v17, 0x1

    .line 353
    .line 354
    goto :goto_8

    .line 355
    :cond_f
    const/16 v17, 0x0

    .line 356
    .line 357
    :goto_8
    if-eqz v8, :cond_10

    .line 358
    .line 359
    iget-object v8, v1, Lׅ/vw0;->В:Landroid/content/Context;

    .line 360
    .line 361
    const v14, 0x7f080545

    .line 362
    .line 363
    .line 364
    invoke-virtual {v8, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v8

    .line 368
    :goto_9
    move-object v14, v8

    .line 369
    goto :goto_a

    .line 370
    :cond_10
    iget-object v8, v13, Lׅ/xx1;->B:Ljava/lang/String;

    .line 371
    .line 372
    goto :goto_9

    .line 373
    :goto_a
    if-eqz v15, :cond_12

    .line 374
    .line 375
    iget v8, v13, Lׅ/xx1;->A:I

    .line 376
    .line 377
    if-eqz v8, :cond_12

    .line 378
    .line 379
    and-int/lit8 v18, v8, 0x2

    .line 380
    .line 381
    if-eqz v18, :cond_11

    .line 382
    .line 383
    goto :goto_c

    .line 384
    :cond_11
    and-int/lit8 v8, v8, 0x1

    .line 385
    .line 386
    if-eqz v8, :cond_12

    .line 387
    .line 388
    const/16 v19, 0x0

    .line 389
    .line 390
    :goto_b
    move-object v8, v10

    .line 391
    goto :goto_d

    .line 392
    :cond_12
    :goto_c
    const/16 v19, 0x1

    .line 393
    .line 394
    goto :goto_b

    .line 395
    :goto_d
    new-instance v10, Lׅ/w50;

    .line 396
    .line 397
    iget-object v13, v13, Lׅ/xx1;->В:Ljava/lang/String;

    .line 398
    .line 399
    const/16 v18, 0x0

    .line 400
    .line 401
    invoke-direct/range {v10 .. v19}, Lׅ/w50;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZ)V

    .line 402
    .line 403
    .line 404
    iget-object v11, v2, Lׅ/an;->X:Ljava/lang/Object;

    .line 405
    .line 406
    check-cast v11, Ljava/util/TreeSet;

    .line 407
    .line 408
    invoke-static {v12, v11}, Lׅ/yu0;->p(Ljava/lang/String;Ljava/util/Set;)I

    .line 409
    .line 410
    .line 411
    move-result v11

    .line 412
    const/4 v13, -0x1

    .line 413
    if-eq v11, v13, :cond_14

    .line 414
    .line 415
    if-eq v11, v9, :cond_13

    .line 416
    .line 417
    iput-boolean v5, v10, Lׅ/x50;->р:Z

    .line 418
    .line 419
    iput-boolean v5, v10, Lׅ/x50;->P:Z

    .line 420
    .line 421
    goto :goto_e

    .line 422
    :cond_13
    iput-boolean v9, v10, Lׅ/x50;->р:Z

    .line 423
    .line 424
    iput-boolean v5, v10, Lׅ/x50;->P:Z

    .line 425
    .line 426
    goto :goto_e

    .line 427
    :cond_14
    iput-boolean v5, v10, Lׅ/x50;->р:Z

    .line 428
    .line 429
    iput-boolean v9, v10, Lׅ/x50;->P:Z

    .line 430
    .line 431
    :goto_e
    iget-object v9, v1, Lׅ/vw0;->В:Landroid/content/Context;

    .line 432
    .line 433
    iget-object v11, v1, Lׅ/vw0;->A:Lׅ/ye0;

    .line 434
    .line 435
    invoke-static {v12}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 436
    .line 437
    .line 438
    move-result v13

    .line 439
    if-eqz v13, :cond_16

    .line 440
    .line 441
    invoke-static {v9, v12}, Lׅ/rl1;->О(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ApplicationInfo;

    .line 442
    .line 443
    .line 444
    move-result-object v7

    .line 445
    if-eqz v7, :cond_15

    .line 446
    .line 447
    invoke-virtual {v9}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 448
    .line 449
    .line 450
    move-result-object v8

    .line 451
    invoke-static {v8, v7}, Lcom/auris/utils/AUtils;->n(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;)Landroid/graphics/drawable/Drawable;

    .line 452
    .line 453
    .line 454
    move-result-object v7

    .line 455
    iput-object v7, v10, Lׅ/x50;->О:Landroid/graphics/drawable/Drawable;

    .line 456
    .line 457
    :cond_15
    iput v5, v10, Lׅ/x50;->p:I

    .line 458
    .line 459
    const/4 v13, 0x0

    .line 460
    goto :goto_12

    .line 461
    :cond_16
    const/4 v13, 0x0

    .line 462
    iput-object v13, v10, Lׅ/x50;->О:Landroid/graphics/drawable/Drawable;

    .line 463
    .line 464
    invoke-virtual {v12, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v9

    .line 468
    const-string v15, "usb"

    .line 469
    .line 470
    invoke-virtual {v9, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 471
    .line 472
    .line 473
    move-result v9

    .line 474
    if-nez v9, :cond_1b

    .line 475
    .line 476
    if-eqz v14, :cond_17

    .line 477
    .line 478
    goto :goto_f

    .line 479
    :cond_17
    move-object/from16 v14, v20

    .line 480
    .line 481
    :goto_f
    invoke-virtual {v14, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v7

    .line 485
    invoke-virtual {v7, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 486
    .line 487
    .line 488
    move-result v7

    .line 489
    if-eqz v7, :cond_18

    .line 490
    .line 491
    goto :goto_11

    .line 492
    :cond_18
    invoke-static {v12}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 493
    .line 494
    .line 495
    move-result v7

    .line 496
    if-eqz v7, :cond_19

    .line 497
    .line 498
    iget v7, v11, Lׅ/ye0;->A:I

    .line 499
    .line 500
    iput v7, v10, Lׅ/x50;->p:I

    .line 501
    .line 502
    goto :goto_12

    .line 503
    :cond_19
    invoke-interface {v4, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 504
    .line 505
    .line 506
    move-result v7

    .line 507
    if-eqz v7, :cond_1a

    .line 508
    .line 509
    iget v7, v11, Lׅ/ye0;->B:I

    .line 510
    .line 511
    goto :goto_10

    .line 512
    :cond_1a
    iget v7, v11, Lׅ/ye0;->В:I

    .line 513
    .line 514
    :goto_10
    iput v7, v10, Lׅ/x50;->p:I

    .line 515
    .line 516
    goto :goto_12

    .line 517
    :cond_1b
    :goto_11
    iget v7, v11, Lׅ/ye0;->А:I

    .line 518
    .line 519
    iput v7, v10, Lׅ/x50;->p:I

    .line 520
    .line 521
    :goto_12
    invoke-virtual {v2, v10}, Lׅ/an;->A(Lׅ/x50;)V

    .line 522
    .line 523
    .line 524
    if-eqz v19, :cond_1c

    .line 525
    .line 526
    iget-object v7, v1, Lׅ/vw0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 527
    .line 528
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 529
    .line 530
    .line 531
    move-result v15

    .line 532
    new-instance v14, Lׅ/v50;

    .line 533
    .line 534
    const/16 v19, 0x0

    .line 535
    .line 536
    const/16 v21, 0x0

    .line 537
    .line 538
    const-string v16, ""

    .line 539
    .line 540
    const-string v17, ""

    .line 541
    .line 542
    const/16 v18, 0x0

    .line 543
    .line 544
    const/16 v20, 0x1

    .line 545
    .line 546
    invoke-direct/range {v14 .. v21}, Lׅ/x50;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIZ)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v2, v14}, Lׅ/an;->A(Lׅ/x50;)V

    .line 550
    .line 551
    .line 552
    :cond_1c
    iget-boolean v7, v1, Lׅ/vw0;->х:Z

    .line 553
    .line 554
    if-eqz v7, :cond_1d

    .line 555
    .line 556
    goto/16 :goto_17

    .line 557
    .line 558
    :cond_1d
    add-int/lit8 v0, v0, 0x1

    .line 559
    .line 560
    goto/16 :goto_4

    .line 561
    .line 562
    :cond_1e
    iget-object v0, v1, Lׅ/vw0;->В:Landroid/content/Context;

    .line 563
    .line 564
    const v3, 0x7f08040d

    .line 565
    .line 566
    .line 567
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v14

    .line 571
    iget-object v0, v2, Lׅ/an;->X:Ljava/lang/Object;

    .line 572
    .line 573
    check-cast v0, Ljava/util/TreeSet;

    .line 574
    .line 575
    invoke-virtual {v0}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    :cond_1f
    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 580
    .line 581
    .line 582
    move-result v3

    .line 583
    if-eqz v3, :cond_24

    .line 584
    .line 585
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v3

    .line 589
    move-object v12, v3

    .line 590
    check-cast v12, Ljava/lang/String;

    .line 591
    .line 592
    const/4 v3, 0x0

    .line 593
    :goto_14
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 594
    .line 595
    .line 596
    move-result v4

    .line 597
    if-ge v3, v4, :cond_21

    .line 598
    .line 599
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v4

    .line 603
    check-cast v4, Ljava/lang/String;

    .line 604
    .line 605
    invoke-virtual {v12, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 606
    .line 607
    .line 608
    move-result v7

    .line 609
    if-nez v7, :cond_1f

    .line 610
    .line 611
    invoke-static {v12, v4}, Lׅ/yu0;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 612
    .line 613
    .line 614
    move-result v4

    .line 615
    if-eqz v4, :cond_20

    .line 616
    .line 617
    goto :goto_13

    .line 618
    :cond_20
    add-int/lit8 v3, v3, 0x1

    .line 619
    .line 620
    goto :goto_14

    .line 621
    :cond_21
    iget-object v3, v1, Lׅ/vw0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 622
    .line 623
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 624
    .line 625
    .line 626
    move-result v11

    .line 627
    new-instance v10, Lׅ/w50;

    .line 628
    .line 629
    const-string v3, "primary/"

    .line 630
    .line 631
    invoke-virtual {v12, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 632
    .line 633
    .line 634
    move-result v3

    .line 635
    if-eqz v3, :cond_22

    .line 636
    .line 637
    const/16 v3, 0x8

    .line 638
    .line 639
    invoke-virtual {v12, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 640
    .line 641
    .line 642
    move-result-object v3

    .line 643
    goto :goto_15

    .line 644
    :cond_22
    move-object v3, v12

    .line 645
    :goto_15
    invoke-static {v3}, Lׅ/uh;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 646
    .line 647
    .line 648
    move-result-object v3

    .line 649
    invoke-static {v3}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 650
    .line 651
    .line 652
    move-result v4

    .line 653
    if-eqz v4, :cond_23

    .line 654
    .line 655
    move-object v13, v12

    .line 656
    goto :goto_16

    .line 657
    :cond_23
    move-object v13, v3

    .line 658
    :goto_16
    const/16 v18, 0x1

    .line 659
    .line 660
    const/16 v19, 0x0

    .line 661
    .line 662
    const/4 v15, 0x0

    .line 663
    const/16 v16, 0x1

    .line 664
    .line 665
    const/16 v17, 0x0

    .line 666
    .line 667
    invoke-direct/range {v10 .. v19}, Lׅ/w50;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZ)V

    .line 668
    .line 669
    .line 670
    iput-boolean v9, v10, Lׅ/x50;->р:Z

    .line 671
    .line 672
    invoke-virtual {v2, v10}, Lׅ/an;->A(Lׅ/x50;)V

    .line 673
    .line 674
    .line 675
    goto :goto_13

    .line 676
    :cond_24
    :goto_17
    return-void
.end method

.method public final В(Lׅ/qw0;Lׅ/an;Lׅ/x50;)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget-boolean v4, v0, Lׅ/vw0;->х:Z

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    goto/16 :goto_5

    .line 14
    .line 15
    :cond_0
    iget v4, v3, Lׅ/x50;->A:I

    .line 16
    .line 17
    add-int/lit8 v11, v4, 0x1

    .line 18
    .line 19
    iget-object v5, v3, Lׅ/x50;->X:Ljava/lang/String;

    .line 20
    .line 21
    const/4 v13, 0x0

    .line 22
    invoke-virtual {v1, v5, v13}, Lׅ/qw0;->A(Ljava/lang/String;Z)V

    .line 23
    .line 24
    .line 25
    iget-object v14, v1, Lׅ/qw0;->C:Ljava/util/ArrayList;

    .line 26
    .line 27
    new-instance v5, Ljava/util/ArrayList;

    .line 28
    .line 29
    const/16 v6, 0x32

    .line 30
    .line 31
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iput-object v5, v1, Lׅ/qw0;->C:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v15

    .line 40
    if-lez v15, :cond_a

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    invoke-static {v14, v5}, Lj$/util/List$-EL;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 44
    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    :goto_0
    if-ge v5, v15, :cond_a

    .line 48
    .line 49
    iget-boolean v6, v0, Lׅ/vw0;->х:Z

    .line 50
    .line 51
    if-eqz v6, :cond_1

    .line 52
    .line 53
    goto/16 :goto_5

    .line 54
    .line 55
    :cond_1
    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    check-cast v6, Lׅ/ov;

    .line 60
    .line 61
    iget-object v7, v0, Lׅ/vw0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 62
    .line 63
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    iget-object v8, v6, Lׅ/ov;->B:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v8}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    const/4 v9, 0x1

    .line 74
    if-eqz v8, :cond_4

    .line 75
    .line 76
    iget-boolean v8, v3, Lׅ/x50;->K:Z

    .line 77
    .line 78
    if-eqz v8, :cond_2

    .line 79
    .line 80
    iget v8, v6, Lׅ/ov;->X:I

    .line 81
    .line 82
    if-eqz v8, :cond_2

    .line 83
    .line 84
    and-int/lit8 v10, v8, 0x2

    .line 85
    .line 86
    if-eqz v10, :cond_3

    .line 87
    .line 88
    :cond_2
    const/4 v8, 0x0

    .line 89
    const/4 v10, 0x1

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    and-int/lit8 v8, v8, 0x1

    .line 92
    .line 93
    if-eqz v8, :cond_2

    .line 94
    .line 95
    const/4 v8, 0x0

    .line 96
    :goto_1
    const/4 v10, 0x0

    .line 97
    goto :goto_2

    .line 98
    :cond_4
    const/4 v8, 0x1

    .line 99
    goto :goto_1

    .line 100
    :goto_2
    if-eqz v8, :cond_6

    .line 101
    .line 102
    iget-object v8, v6, Lׅ/ov;->B:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v1, v8, v9}, Lׅ/qw0;->A(Ljava/lang/String;Z)V

    .line 105
    .line 106
    .line 107
    iget-object v8, v1, Lׅ/qw0;->C:Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-lez v8, :cond_5

    .line 114
    .line 115
    const/4 v10, 0x1

    .line 116
    goto :goto_3

    .line 117
    :cond_5
    const/4 v10, 0x0

    .line 118
    :cond_6
    :goto_3
    move v8, v5

    .line 119
    move v12, v10

    .line 120
    new-instance v5, Lׅ/x50;

    .line 121
    .line 122
    move v10, v7

    .line 123
    iget-object v7, v6, Lׅ/ov;->B:Ljava/lang/String;

    .line 124
    .line 125
    iget-object v6, v6, Lׅ/ov;->A:Ljava/lang/String;

    .line 126
    .line 127
    const/16 v16, 0x1

    .line 128
    .line 129
    const/4 v9, 0x0

    .line 130
    move/from16 v17, v8

    .line 131
    .line 132
    move-object v8, v6

    .line 133
    move v6, v10

    .line 134
    iget-boolean v10, v3, Lׅ/x50;->K:Z

    .line 135
    .line 136
    const/4 v13, 0x1

    .line 137
    invoke-direct/range {v5 .. v12}, Lׅ/x50;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIZ)V

    .line 138
    .line 139
    .line 140
    iget-object v6, v2, Lׅ/an;->X:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v6, Ljava/util/TreeSet;

    .line 143
    .line 144
    invoke-static {v7, v6}, Lׅ/yu0;->p(Ljava/lang/String;Ljava/util/Set;)I

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    const/4 v7, -0x1

    .line 149
    if-eq v6, v7, :cond_8

    .line 150
    .line 151
    if-eq v6, v13, :cond_7

    .line 152
    .line 153
    const/4 v6, 0x0

    .line 154
    iput-boolean v6, v5, Lׅ/x50;->р:Z

    .line 155
    .line 156
    iput-boolean v6, v5, Lׅ/x50;->P:Z

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_7
    const/4 v6, 0x0

    .line 160
    iput-boolean v13, v5, Lׅ/x50;->р:Z

    .line 161
    .line 162
    iput-boolean v6, v5, Lׅ/x50;->P:Z

    .line 163
    .line 164
    goto :goto_4

    .line 165
    :cond_8
    const/4 v6, 0x0

    .line 166
    iput-boolean v6, v5, Lׅ/x50;->р:Z

    .line 167
    .line 168
    iput-boolean v13, v5, Lׅ/x50;->P:Z

    .line 169
    .line 170
    :goto_4
    invoke-virtual {v2, v5}, Lׅ/an;->A(Lׅ/x50;)V

    .line 171
    .line 172
    .line 173
    if-eqz v12, :cond_9

    .line 174
    .line 175
    iget-object v5, v0, Lׅ/vw0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 176
    .line 177
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 178
    .line 179
    .line 180
    move-result v19

    .line 181
    add-int/lit8 v24, v4, 0x2

    .line 182
    .line 183
    new-instance v18, Lׅ/v50;

    .line 184
    .line 185
    const/16 v23, 0x0

    .line 186
    .line 187
    const/16 v25, 0x0

    .line 188
    .line 189
    const-string v20, ""

    .line 190
    .line 191
    const-string v21, ""

    .line 192
    .line 193
    const/16 v22, 0x0

    .line 194
    .line 195
    invoke-direct/range {v18 .. v25}, Lׅ/x50;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIZ)V

    .line 196
    .line 197
    .line 198
    move-object/from16 v5, v18

    .line 199
    .line 200
    invoke-virtual {v2, v5}, Lׅ/an;->A(Lׅ/x50;)V

    .line 201
    .line 202
    .line 203
    :cond_9
    add-int/lit8 v5, v17, 0x1

    .line 204
    .line 205
    const/4 v13, 0x0

    .line 206
    goto/16 :goto_0

    .line 207
    .line 208
    :cond_a
    :goto_5
    return-void
.end method
