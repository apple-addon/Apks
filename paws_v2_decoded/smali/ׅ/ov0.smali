.class public final Lׅ/ov0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Lׅ/je0;

.field public final B:Lׅ/gk1;

.field public final А:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final В:Landroid/content/Context;

.field public volatile х:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/atomic/AtomicInteger;Lׅ/je0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/gk1;

    .line 5
    .line 6
    invoke-direct {v0}, Lׅ/gk1;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/ov0;->B:Lׅ/gk1;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lׅ/ov0;->В:Landroid/content/Context;

    .line 16
    .line 17
    iput-object p2, p0, Lׅ/ov0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 18
    .line 19
    iput-object p3, p0, Lׅ/ov0;->A:Lׅ/je0;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final B(Lׅ/jm;)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    iget-object v0, v1, Lׅ/ov0;->В:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, Lׅ/jp;->B(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    iget-object v0, v1, Lׅ/ov0;->В:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {v0}, Lׅ/jp;->y(Landroid/content/Context;)Z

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
    invoke-static {v0}, Lׅ/jp;->x(Landroid/content/Context;)Ljava/util/TreeSet;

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
    invoke-static {v0}, Lׅ/jp;->B(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    const/16 v6, 0x16

    .line 31
    .line 32
    const-string v7, "/storage/"

    .line 33
    .line 34
    const-string v8, "null cannot be cast to non-null type com.maxmpz.audioplayer.data.DataHostUtils"

    .line 35
    .line 36
    const-string v9, "DataHostUtils"

    .line 37
    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    invoke-static {v0}, Lׅ/jp;->x(Landroid/content/Context;)Ljava/util/TreeSet;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-static {}, Lkotlin/text/StringsKt;->Н()Ljava/util/Comparator;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    new-array v11, v5, [Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v10, v11}, Lkotlin/collections/SetsKt;->B(Ljava/util/Comparator;[Ljava/lang/Object;)Ljava/util/TreeSet;

    .line 51
    .line 52
    .line 53
    move-result-object v10

    .line 54
    invoke-virtual {v0, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    check-cast v0, Lׅ/br;

    .line 62
    .line 63
    new-instance v0, Lׅ/ul0;

    .line 64
    .line 65
    invoke-direct {v0, v6, v10}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance v6, Lׅ/cu;

    .line 69
    .line 70
    invoke-direct {v6, v0}, Lׅ/cu;-><init>(Lׅ/ul0;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v6, v7}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->В(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v4, v10}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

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
    new-array v10, v5, [Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v4, v10}, Lkotlin/collections/SetsKt;->B(Ljava/util/Comparator;[Ljava/lang/Object;)Ljava/util/TreeSet;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v0, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    check-cast v0, Lׅ/br;

    .line 98
    .line 99
    new-instance v0, Lׅ/ul0;

    .line 100
    .line 101
    invoke-direct {v0, v6, v4}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    new-instance v6, Lׅ/cu;

    .line 105
    .line 106
    invoke-direct {v6, v0}, Lׅ/cu;-><init>(Lׅ/ul0;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v6, v7}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->В(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    :goto_0
    iget-object v0, v1, Lׅ/ov0;->В:Landroid/content/Context;

    .line 113
    .line 114
    invoke-static {v0}, Lׅ/jp;->Х(Landroid/content/Context;)[Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    new-instance v6, Ljava/util/ArrayList;

    .line 119
    .line 120
    const/16 v7, 0x10

    .line 121
    .line 122
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 123
    .line 124
    .line 125
    const-string v7, "/storage/emulated/legacy"

    .line 126
    .line 127
    invoke-static {v7}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    array-length v7, v0

    .line 132
    const/4 v14, 0x0

    .line 133
    :goto_1
    if-ge v14, v7, :cond_5

    .line 134
    .line 135
    aget-object v15, v0, v14

    .line 136
    .line 137
    invoke-virtual {v11, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    if-eqz v8, :cond_3

    .line 142
    .line 143
    iget-object v8, v2, Lׅ/jm;->X:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v8, Ljava/util/TreeSet;

    .line 146
    .line 147
    invoke-virtual {v8}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object v16

    .line 151
    :cond_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    if-eqz v8, :cond_4

    .line 156
    .line 157
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    check-cast v8, Ljava/lang/String;

    .line 162
    .line 163
    const/4 v12, 0x0

    .line 164
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 165
    .line 166
    .line 167
    move-result v13

    .line 168
    const/4 v9, 0x0

    .line 169
    const/4 v10, 0x0

    .line 170
    invoke-virtual/range {v8 .. v13}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 171
    .line 172
    .line 173
    move-result v8

    .line 174
    if-eqz v8, :cond_2

    .line 175
    .line 176
    :cond_3
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    :cond_4
    add-int/lit8 v14, v14, 0x1

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_5
    iget-object v0, v2, Lׅ/jm;->X:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v0, Ljava/util/TreeSet;

    .line 185
    .line 186
    invoke-virtual {v0}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    :cond_6
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_7

    .line 195
    .line 196
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    move-object v9, v0

    .line 201
    check-cast v9, Ljava/lang/String;

    .line 202
    .line 203
    invoke-static {v9}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-eqz v0, :cond_6

    .line 208
    .line 209
    :try_start_0
    iget-object v0, v1, Lׅ/ov0;->B:Lׅ/gk1;

    .line 210
    .line 211
    iget-object v10, v1, Lׅ/ov0;->В:Landroid/content/Context;

    .line 212
    .line 213
    invoke-virtual {v0, v10, v9}, Lׅ/gk1;->К(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 217
    goto :goto_3

    .line 218
    :catchall_0
    move-exception v0

    .line 219
    const-string v10, "MusicFoldersLoaderJob"

    .line 220
    .line 221
    invoke-static {v10, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 222
    .line 223
    .line 224
    const/4 v8, 0x0

    .line 225
    :goto_3
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    if-eqz v0, :cond_6

    .line 230
    .line 231
    invoke-interface {v7}, Ljava/util/Iterator;->remove()V

    .line 232
    .line 233
    .line 234
    goto :goto_2

    .line 235
    :cond_7
    iget-boolean v0, v1, Lׅ/ov0;->х:Z

    .line 236
    .line 237
    if-eqz v0, :cond_8

    .line 238
    .line 239
    goto/16 :goto_17

    .line 240
    .line 241
    :cond_8
    const/4 v0, 0x0

    .line 242
    :goto_4
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 243
    .line 244
    .line 245
    move-result v7

    .line 246
    const/4 v9, 0x1

    .line 247
    if-ge v0, v7, :cond_1e

    .line 248
    .line 249
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    move-object v12, v7

    .line 254
    check-cast v12, Ljava/lang/String;

    .line 255
    .line 256
    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 257
    .line 258
    invoke-virtual {v12, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v10

    .line 262
    iget-object v11, v1, Lׅ/ov0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 263
    .line 264
    invoke-virtual {v11}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 265
    .line 266
    .line 267
    move-result v11

    .line 268
    iget-object v13, v1, Lׅ/ov0;->B:Lׅ/gk1;

    .line 269
    .line 270
    iget-object v14, v1, Lׅ/ov0;->В:Landroid/content/Context;

    .line 271
    .line 272
    const v15, 0x7f080351

    .line 273
    .line 274
    .line 275
    invoke-virtual {v14, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v15

    .line 279
    const-string v20, ""

    .line 280
    .line 281
    if-eqz v15, :cond_9

    .line 282
    .line 283
    goto :goto_5

    .line 284
    :cond_9
    move-object/from16 v15, v20

    .line 285
    .line 286
    :goto_5
    invoke-virtual {v13, v14, v12, v15}, Lׅ/gk1;->y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lׅ/qx1;

    .line 287
    .line 288
    .line 289
    move-result-object v13

    .line 290
    invoke-static {v12}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 291
    .line 292
    .line 293
    move-result v15

    .line 294
    invoke-static {v12}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 295
    .line 296
    .line 297
    move-result v14

    .line 298
    invoke-static {v12}, Lׅ/fk1;->o(Ljava/lang/String;)Z

    .line 299
    .line 300
    .line 301
    move-result v16

    .line 302
    if-eqz v14, :cond_b

    .line 303
    .line 304
    if-nez v15, :cond_a

    .line 305
    .line 306
    iget-object v14, v1, Lׅ/ov0;->B:Lׅ/gk1;

    .line 307
    .line 308
    iget-object v8, v1, Lׅ/ov0;->В:Landroid/content/Context;

    .line 309
    .line 310
    invoke-virtual {v14, v8, v12}, Lׅ/gk1;->A(Landroid/content/Context;Ljava/lang/String;)Lׅ/e4;

    .line 311
    .line 312
    .line 313
    move-result-object v8

    .line 314
    if-eqz v8, :cond_b

    .line 315
    .line 316
    :cond_a
    move/from16 v8, v16

    .line 317
    .line 318
    const/16 v16, 0x1

    .line 319
    .line 320
    goto :goto_6

    .line 321
    :cond_b
    move/from16 v8, v16

    .line 322
    .line 323
    const/16 v16, 0x0

    .line 324
    .line 325
    :goto_6
    if-eqz v3, :cond_c

    .line 326
    .line 327
    if-eqz v8, :cond_c

    .line 328
    .line 329
    const/4 v8, 0x1

    .line 330
    goto :goto_7

    .line 331
    :cond_c
    const/4 v8, 0x0

    .line 332
    :goto_7
    invoke-static {v12}, Lׅ/fk1;->с(Ljava/lang/String;)Z

    .line 333
    .line 334
    .line 335
    move-result v14

    .line 336
    if-eqz v14, :cond_d

    .line 337
    .line 338
    if-eqz v16, :cond_e

    .line 339
    .line 340
    :cond_d
    if-eqz v8, :cond_f

    .line 341
    .line 342
    iget-object v14, v1, Lׅ/ov0;->В:Landroid/content/Context;

    .line 343
    .line 344
    invoke-static {v14}, Lׅ/ip0;->А(Landroid/content/Context;)Z

    .line 345
    .line 346
    .line 347
    move-result v14

    .line 348
    if-eqz v14, :cond_f

    .line 349
    .line 350
    :cond_e
    const/16 v17, 0x1

    .line 351
    .line 352
    goto :goto_8

    .line 353
    :cond_f
    const/16 v17, 0x0

    .line 354
    .line 355
    :goto_8
    if-eqz v8, :cond_10

    .line 356
    .line 357
    iget-object v8, v1, Lׅ/ov0;->В:Landroid/content/Context;

    .line 358
    .line 359
    const v14, 0x7f0805d0

    .line 360
    .line 361
    .line 362
    invoke-virtual {v8, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v8

    .line 366
    :goto_9
    move-object v14, v8

    .line 367
    goto :goto_a

    .line 368
    :cond_10
    iget-object v8, v13, Lׅ/qx1;->B:Ljava/lang/String;

    .line 369
    .line 370
    goto :goto_9

    .line 371
    :goto_a
    if-eqz v15, :cond_12

    .line 372
    .line 373
    iget v8, v13, Lׅ/qx1;->A:I

    .line 374
    .line 375
    if-eqz v8, :cond_12

    .line 376
    .line 377
    and-int/lit8 v18, v8, 0x2

    .line 378
    .line 379
    if-eqz v18, :cond_11

    .line 380
    .line 381
    goto :goto_c

    .line 382
    :cond_11
    and-int/lit8 v8, v8, 0x1

    .line 383
    .line 384
    if-eqz v8, :cond_12

    .line 385
    .line 386
    const/16 v19, 0x0

    .line 387
    .line 388
    :goto_b
    move-object v8, v10

    .line 389
    goto :goto_d

    .line 390
    :cond_12
    :goto_c
    const/16 v19, 0x1

    .line 391
    .line 392
    goto :goto_b

    .line 393
    :goto_d
    new-instance v10, Lׅ/l40;

    .line 394
    .line 395
    iget-object v13, v13, Lׅ/qx1;->В:Ljava/lang/String;

    .line 396
    .line 397
    const/16 v18, 0x0

    .line 398
    .line 399
    invoke-direct/range {v10 .. v19}, Lׅ/l40;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZ)V

    .line 400
    .line 401
    .line 402
    iget-object v11, v2, Lׅ/jm;->X:Ljava/lang/Object;

    .line 403
    .line 404
    check-cast v11, Ljava/util/TreeSet;

    .line 405
    .line 406
    invoke-static {v12, v11}, Lׅ/s21;->о(Ljava/lang/String;Ljava/util/Set;)I

    .line 407
    .line 408
    .line 409
    move-result v11

    .line 410
    const/4 v13, -0x1

    .line 411
    if-eq v11, v13, :cond_14

    .line 412
    .line 413
    if-eq v11, v9, :cond_13

    .line 414
    .line 415
    iput-boolean v5, v10, Lׅ/m40;->р:Z

    .line 416
    .line 417
    iput-boolean v5, v10, Lׅ/m40;->P:Z

    .line 418
    .line 419
    goto :goto_e

    .line 420
    :cond_13
    iput-boolean v9, v10, Lׅ/m40;->р:Z

    .line 421
    .line 422
    iput-boolean v5, v10, Lׅ/m40;->P:Z

    .line 423
    .line 424
    goto :goto_e

    .line 425
    :cond_14
    iput-boolean v5, v10, Lׅ/m40;->р:Z

    .line 426
    .line 427
    iput-boolean v9, v10, Lׅ/m40;->P:Z

    .line 428
    .line 429
    :goto_e
    iget-object v9, v1, Lׅ/ov0;->В:Landroid/content/Context;

    .line 430
    .line 431
    iget-object v11, v1, Lׅ/ov0;->A:Lׅ/je0;

    .line 432
    .line 433
    invoke-static {v12}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 434
    .line 435
    .line 436
    move-result v13

    .line 437
    if-eqz v13, :cond_16

    .line 438
    .line 439
    invoke-static {v9, v12}, Lׅ/fk1;->H(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ApplicationInfo;

    .line 440
    .line 441
    .line 442
    move-result-object v7

    .line 443
    if-eqz v7, :cond_15

    .line 444
    .line 445
    invoke-virtual {v9}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 446
    .line 447
    .line 448
    move-result-object v8

    .line 449
    invoke-static {v8, v7}, Lcom/maxmpz/utils/AUtils;->n(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;)Landroid/graphics/drawable/Drawable;

    .line 450
    .line 451
    .line 452
    move-result-object v7

    .line 453
    iput-object v7, v10, Lׅ/m40;->О:Landroid/graphics/drawable/Drawable;

    .line 454
    .line 455
    :cond_15
    iput v5, v10, Lׅ/m40;->p:I

    .line 456
    .line 457
    const/4 v13, 0x0

    .line 458
    goto :goto_12

    .line 459
    :cond_16
    const/4 v13, 0x0

    .line 460
    iput-object v13, v10, Lׅ/m40;->О:Landroid/graphics/drawable/Drawable;

    .line 461
    .line 462
    invoke-virtual {v12, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v9

    .line 466
    const-string v15, "usb"

    .line 467
    .line 468
    invoke-virtual {v9, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 469
    .line 470
    .line 471
    move-result v9

    .line 472
    if-nez v9, :cond_1b

    .line 473
    .line 474
    if-eqz v14, :cond_17

    .line 475
    .line 476
    goto :goto_f

    .line 477
    :cond_17
    move-object/from16 v14, v20

    .line 478
    .line 479
    :goto_f
    invoke-virtual {v14, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v7

    .line 483
    invoke-virtual {v7, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 484
    .line 485
    .line 486
    move-result v7

    .line 487
    if-eqz v7, :cond_18

    .line 488
    .line 489
    goto :goto_11

    .line 490
    :cond_18
    invoke-static {v12}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 491
    .line 492
    .line 493
    move-result v7

    .line 494
    if-eqz v7, :cond_19

    .line 495
    .line 496
    iget v7, v11, Lׅ/je0;->A:I

    .line 497
    .line 498
    iput v7, v10, Lׅ/m40;->p:I

    .line 499
    .line 500
    goto :goto_12

    .line 501
    :cond_19
    invoke-interface {v4, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    move-result v7

    .line 505
    if-eqz v7, :cond_1a

    .line 506
    .line 507
    iget v7, v11, Lׅ/je0;->B:I

    .line 508
    .line 509
    goto :goto_10

    .line 510
    :cond_1a
    iget v7, v11, Lׅ/je0;->В:I

    .line 511
    .line 512
    :goto_10
    iput v7, v10, Lׅ/m40;->p:I

    .line 513
    .line 514
    goto :goto_12

    .line 515
    :cond_1b
    :goto_11
    iget v7, v11, Lׅ/je0;->А:I

    .line 516
    .line 517
    iput v7, v10, Lׅ/m40;->p:I

    .line 518
    .line 519
    :goto_12
    invoke-virtual {v2, v10}, Lׅ/jm;->A(Lׅ/m40;)V

    .line 520
    .line 521
    .line 522
    if-eqz v19, :cond_1c

    .line 523
    .line 524
    iget-object v7, v1, Lׅ/ov0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 525
    .line 526
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 527
    .line 528
    .line 529
    move-result v15

    .line 530
    new-instance v14, Lׅ/k40;

    .line 531
    .line 532
    const/16 v19, 0x0

    .line 533
    .line 534
    const/16 v21, 0x0

    .line 535
    .line 536
    const-string v16, ""

    .line 537
    .line 538
    const-string v17, ""

    .line 539
    .line 540
    const/16 v18, 0x0

    .line 541
    .line 542
    const/16 v20, 0x1

    .line 543
    .line 544
    invoke-direct/range {v14 .. v21}, Lׅ/m40;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIZ)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v2, v14}, Lׅ/jm;->A(Lׅ/m40;)V

    .line 548
    .line 549
    .line 550
    :cond_1c
    iget-boolean v7, v1, Lׅ/ov0;->х:Z

    .line 551
    .line 552
    if-eqz v7, :cond_1d

    .line 553
    .line 554
    goto/16 :goto_17

    .line 555
    .line 556
    :cond_1d
    add-int/lit8 v0, v0, 0x1

    .line 557
    .line 558
    goto/16 :goto_4

    .line 559
    .line 560
    :cond_1e
    iget-object v0, v1, Lׅ/ov0;->В:Landroid/content/Context;

    .line 561
    .line 562
    const v3, 0x7f080496

    .line 563
    .line 564
    .line 565
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v14

    .line 569
    iget-object v0, v2, Lׅ/jm;->X:Ljava/lang/Object;

    .line 570
    .line 571
    check-cast v0, Ljava/util/TreeSet;

    .line 572
    .line 573
    invoke-virtual {v0}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 574
    .line 575
    .line 576
    move-result-object v0

    .line 577
    :cond_1f
    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 578
    .line 579
    .line 580
    move-result v3

    .line 581
    if-eqz v3, :cond_24

    .line 582
    .line 583
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    move-result-object v3

    .line 587
    move-object v12, v3

    .line 588
    check-cast v12, Ljava/lang/String;

    .line 589
    .line 590
    const/4 v3, 0x0

    .line 591
    :goto_14
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 592
    .line 593
    .line 594
    move-result v4

    .line 595
    if-ge v3, v4, :cond_21

    .line 596
    .line 597
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v4

    .line 601
    check-cast v4, Ljava/lang/String;

    .line 602
    .line 603
    invoke-virtual {v12, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 604
    .line 605
    .line 606
    move-result v7

    .line 607
    if-nez v7, :cond_1f

    .line 608
    .line 609
    invoke-static {v12, v4}, Lׅ/s21;->z(Ljava/lang/String;Ljava/lang/String;)Z

    .line 610
    .line 611
    .line 612
    move-result v4

    .line 613
    if-eqz v4, :cond_20

    .line 614
    .line 615
    goto :goto_13

    .line 616
    :cond_20
    add-int/lit8 v3, v3, 0x1

    .line 617
    .line 618
    goto :goto_14

    .line 619
    :cond_21
    iget-object v3, v1, Lׅ/ov0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 620
    .line 621
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 622
    .line 623
    .line 624
    move-result v11

    .line 625
    new-instance v10, Lׅ/l40;

    .line 626
    .line 627
    const-string v3, "primary/"

    .line 628
    .line 629
    invoke-virtual {v12, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 630
    .line 631
    .line 632
    move-result v3

    .line 633
    if-eqz v3, :cond_22

    .line 634
    .line 635
    const/16 v3, 0x8

    .line 636
    .line 637
    invoke-virtual {v12, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v3

    .line 641
    goto :goto_15

    .line 642
    :cond_22
    move-object v3, v12

    .line 643
    :goto_15
    invoke-static {v3}, Lׅ/vp0;->C(Ljava/lang/String;)Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v3

    .line 647
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 648
    .line 649
    .line 650
    move-result v4

    .line 651
    if-eqz v4, :cond_23

    .line 652
    .line 653
    move-object v13, v12

    .line 654
    goto :goto_16

    .line 655
    :cond_23
    move-object v13, v3

    .line 656
    :goto_16
    const/16 v18, 0x1

    .line 657
    .line 658
    const/16 v19, 0x0

    .line 659
    .line 660
    const/4 v15, 0x0

    .line 661
    const/16 v16, 0x1

    .line 662
    .line 663
    const/16 v17, 0x0

    .line 664
    .line 665
    invoke-direct/range {v10 .. v19}, Lׅ/l40;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZ)V

    .line 666
    .line 667
    .line 668
    iput-boolean v9, v10, Lׅ/m40;->р:Z

    .line 669
    .line 670
    invoke-virtual {v2, v10}, Lׅ/jm;->A(Lׅ/m40;)V

    .line 671
    .line 672
    .line 673
    goto :goto_13

    .line 674
    :cond_24
    :goto_17
    return-void
.end method

.method public final В(Lׅ/jv0;Lׅ/jm;Lׅ/m40;)V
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
    iget-boolean v4, v0, Lׅ/ov0;->х:Z

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    goto/16 :goto_5

    .line 14
    .line 15
    :cond_0
    iget v4, v3, Lׅ/m40;->A:I

    .line 16
    .line 17
    add-int/lit8 v11, v4, 0x1

    .line 18
    .line 19
    iget-object v5, v3, Lׅ/m40;->X:Ljava/lang/String;

    .line 20
    .line 21
    const/4 v13, 0x0

    .line 22
    invoke-virtual {v1, v5, v13}, Lׅ/jv0;->A(Ljava/lang/String;Z)V

    .line 23
    .line 24
    .line 25
    iget-object v14, v1, Lׅ/jv0;->C:Ljava/util/ArrayList;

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
    iput-object v5, v1, Lׅ/jv0;->C:Ljava/util/ArrayList;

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
    iget-boolean v6, v0, Lׅ/ov0;->х:Z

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
    check-cast v6, Lׅ/au;

    .line 60
    .line 61
    iget-object v7, v0, Lׅ/ov0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 62
    .line 63
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    iget-object v8, v6, Lׅ/au;->B:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v8}, Lׅ/fk1;->c(Ljava/lang/String;)Z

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
    iget-boolean v8, v3, Lׅ/m40;->K:Z

    .line 77
    .line 78
    if-eqz v8, :cond_2

    .line 79
    .line 80
    iget v8, v6, Lׅ/au;->X:I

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
    iget-object v8, v6, Lׅ/au;->B:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v1, v8, v9}, Lׅ/jv0;->A(Ljava/lang/String;Z)V

    .line 105
    .line 106
    .line 107
    iget-object v8, v1, Lׅ/jv0;->C:Ljava/util/ArrayList;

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
    new-instance v5, Lׅ/m40;

    .line 121
    .line 122
    move v10, v7

    .line 123
    iget-object v7, v6, Lׅ/au;->B:Ljava/lang/String;

    .line 124
    .line 125
    iget-object v6, v6, Lׅ/au;->A:Ljava/lang/String;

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
    iget-boolean v10, v3, Lׅ/m40;->K:Z

    .line 135
    .line 136
    const/4 v13, 0x1

    .line 137
    invoke-direct/range {v5 .. v12}, Lׅ/m40;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIZ)V

    .line 138
    .line 139
    .line 140
    iget-object v6, v2, Lׅ/jm;->X:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v6, Ljava/util/TreeSet;

    .line 143
    .line 144
    invoke-static {v7, v6}, Lׅ/s21;->о(Ljava/lang/String;Ljava/util/Set;)I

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
    iput-boolean v6, v5, Lׅ/m40;->р:Z

    .line 155
    .line 156
    iput-boolean v6, v5, Lׅ/m40;->P:Z

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_7
    const/4 v6, 0x0

    .line 160
    iput-boolean v13, v5, Lׅ/m40;->р:Z

    .line 161
    .line 162
    iput-boolean v6, v5, Lׅ/m40;->P:Z

    .line 163
    .line 164
    goto :goto_4

    .line 165
    :cond_8
    const/4 v6, 0x0

    .line 166
    iput-boolean v6, v5, Lׅ/m40;->р:Z

    .line 167
    .line 168
    iput-boolean v13, v5, Lׅ/m40;->P:Z

    .line 169
    .line 170
    :goto_4
    invoke-virtual {v2, v5}, Lׅ/jm;->A(Lׅ/m40;)V

    .line 171
    .line 172
    .line 173
    if-eqz v12, :cond_9

    .line 174
    .line 175
    iget-object v5, v0, Lׅ/ov0;->А:Ljava/util/concurrent/atomic/AtomicInteger;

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
    new-instance v18, Lׅ/k40;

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
    invoke-direct/range {v18 .. v25}, Lׅ/m40;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIZ)V

    .line 196
    .line 197
    .line 198
    move-object/from16 v5, v18

    .line 199
    .line 200
    invoke-virtual {v2, v5}, Lׅ/jm;->A(Lׅ/m40;)V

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
