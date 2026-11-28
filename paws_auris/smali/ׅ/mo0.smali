.class public final Lׅ/mo0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static volatile y:Z


# instance fields
.field public final A:Lׅ/jo0;

.field public final B:Landroid/database/sqlite/SQLiteDatabase;

.field public X:I

.field public x:Ljava/util/concurrent/ExecutorService;

.field public final А:Lׅ/sl1;

.field public final В:Landroid/content/Context;

.field public final Х:Lׅ/vb1;

.field public final х:Lׅ/vb1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/mo0;->В:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/mo0;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/mo0;->А:Lׅ/sl1;

    .line 9
    .line 10
    new-instance p1, Lׅ/jo0;

    .line 11
    .line 12
    invoke-direct {p1}, Lׅ/jo0;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lׅ/mo0;->A:Lׅ/jo0;

    .line 16
    .line 17
    new-instance p1, Lׅ/lo0;

    .line 18
    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-direct {p1, p0, p2}, Lׅ/lo0;-><init>(Lׅ/mo0;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, Lׅ/c62;->В(Lkotlin/jvm/functions/Function0;)Lׅ/vb1;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lׅ/mo0;->х:Lׅ/vb1;

    .line 28
    .line 29
    new-instance p1, Lׅ/lo0;

    .line 30
    .line 31
    const/4 p2, 0x1

    .line 32
    invoke-direct {p1, p0, p2}, Lׅ/lo0;-><init>(Lׅ/mo0;I)V

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, Lׅ/c62;->В(Lkotlin/jvm/functions/Function0;)Lׅ/vb1;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lׅ/mo0;->Х:Lׅ/vb1;

    .line 40
    .line 41
    return-void
.end method

.method public static final В(Lׅ/mo0;ZLjava/lang/String;)I
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v6, v0, Lׅ/mo0;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    const/4 v7, 0x0

    .line 6
    const/4 v8, 0x1

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    sget v2, Lׅ/no0;->В:I

    .line 13
    .line 14
    const-string v2, "SELECT _id, lrc_files.folder_path, lrc_files.simple_filename, lrc_files.extension, lrc_files.is_utf8 FROM lrc_files WHERE "

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    const-string v3, "lrc_files.tag_status"

    .line 19
    .line 20
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const-string v4, "=0 AND "

    .line 25
    .line 26
    invoke-static {v2, v3, v4}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    :cond_1
    if-eqz v1, :cond_2

    .line 31
    .line 32
    const-string v1, "lrc_files.folder_path"

    .line 33
    .line 34
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v3, " LIKE ? ESCAPE \'\\\' COLLATE NOCASE AND "

    .line 39
    .line 40
    invoke-static {v2, v1, v3}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    :cond_2
    const-string v1, "_id>? ORDER BY _id LIMIT 512"

    .line 45
    .line 46
    invoke-static {v2, v1}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    sget-object v1, Lׅ/b40;->c2:Lׅ/xu1;

    .line 51
    .line 52
    iget-boolean v10, v1, Lׅ/ih;->А:Z

    .line 53
    .line 54
    new-instance v11, Ljava/util/ArrayList;

    .line 55
    .line 56
    const/16 v1, 0x200

    .line 57
    .line 58
    invoke-direct {v11, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 59
    .line 60
    .line 61
    const-wide/16 v1, 0x0

    .line 62
    .line 63
    const/4 v12, 0x0

    .line 64
    :goto_1
    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    .line 65
    .line 66
    .line 67
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const/4 v2, 0x2

    .line 72
    if-eqz p2, :cond_3

    .line 73
    .line 74
    new-array v3, v2, [Ljava/lang/String;

    .line 75
    .line 76
    aput-object p2, v3, v7

    .line 77
    .line 78
    aput-object v1, v3, v8

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    new-array v3, v8, [Ljava/lang/String;

    .line 82
    .line 83
    aput-object v1, v3, v7

    .line 84
    .line 85
    :goto_2
    invoke-virtual {v6, v9, v3}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    :goto_3
    :try_start_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_6

    .line 94
    .line 95
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    const/4 v5, 0x3

    .line 104
    invoke-interface {v1, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    new-instance v13, Lׅ/eo0;

    .line 109
    .line 110
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 111
    .line 112
    .line 113
    move-result-wide v14

    .line 114
    new-instance v2, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v16

    .line 132
    const/4 v2, 0x4

    .line 133
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-nez v2, :cond_5

    .line 138
    .line 139
    if-eqz v10, :cond_4

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :cond_4
    const/16 v18, 0x0

    .line 143
    .line 144
    :goto_4
    move-object/from16 v17, v4

    .line 145
    .line 146
    goto :goto_6

    .line 147
    :cond_5
    :goto_5
    const/16 v18, 0x1

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :goto_6
    invoke-direct/range {v13 .. v18}, Lׅ/eo0;-><init>(JLjava/lang/String;Ljava/lang/String;Z)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 154
    .line 155
    .line 156
    const/4 v2, 0x2

    .line 157
    goto :goto_3

    .line 158
    :catchall_0
    move-exception v0

    .line 159
    move-object v2, v0

    .line 160
    goto/16 :goto_d

    .line 161
    .line 162
    :cond_6
    invoke-interface {v1}, Ljava/io/Closeable;->close()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    if-nez v1, :cond_f

    .line 170
    .line 171
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 172
    .line 173
    .line 174
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    sub-int/2addr v1, v8

    .line 179
    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    check-cast v1, Lׅ/eo0;

    .line 184
    .line 185
    iget-wide v13, v1, Lׅ/eo0;->В:J

    .line 186
    .line 187
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-ne v1, v8, :cond_7

    .line 192
    .line 193
    invoke-virtual {v11, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    check-cast v1, Lׅ/eo0;

    .line 198
    .line 199
    iget-object v15, v0, Lׅ/mo0;->A:Lׅ/jo0;

    .line 200
    .line 201
    iget-object v2, v0, Lׅ/mo0;->В:Landroid/content/Context;

    .line 202
    .line 203
    iget-object v3, v0, Lׅ/mo0;->А:Lׅ/sl1;

    .line 204
    .line 205
    iget-object v4, v1, Lׅ/eo0;->B:Ljava/lang/String;

    .line 206
    .line 207
    iget-boolean v5, v1, Lׅ/eo0;->A:Z

    .line 208
    .line 209
    sget-object v16, Lׅ/jo0;->K:Ljava/util/regex/Pattern;

    .line 210
    .line 211
    const/16 v21, 0x0

    .line 212
    .line 213
    const/16 v20, 0x1

    .line 214
    .line 215
    move-object/from16 v16, v2

    .line 216
    .line 217
    move-object/from16 v17, v3

    .line 218
    .line 219
    move-object/from16 v18, v4

    .line 220
    .line 221
    move/from16 v19, v5

    .line 222
    .line 223
    invoke-virtual/range {v15 .. v21}, Lׅ/jo0;->А(Landroid/content/Context;Lׅ/sl1;Ljava/lang/String;ZZZ)Lׅ/io0;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    iput-object v2, v1, Lׅ/eo0;->х:Lׅ/io0;

    .line 228
    .line 229
    goto :goto_a

    .line 230
    :cond_7
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    iget-object v2, v0, Lׅ/mo0;->x:Ljava/util/concurrent/ExecutorService;

    .line 235
    .line 236
    if-eqz v2, :cond_8

    .line 237
    .line 238
    goto :goto_7

    .line 239
    :cond_8
    sget v2, Lׅ/no0;->В:I

    .line 240
    .line 241
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    iput v1, v0, Lׅ/mo0;->X:I

    .line 246
    .line 247
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 248
    .line 249
    invoke-direct {v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 250
    .line 251
    .line 252
    new-instance v3, Lׅ/ko0;

    .line 253
    .line 254
    invoke-direct {v3, v7, v2}, Lׅ/ko0;-><init>(ILjava/io/Serializable;)V

    .line 255
    .line 256
    .line 257
    invoke-static {v1, v3}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    iput-object v1, v0, Lׅ/mo0;->x:Ljava/util/concurrent/ExecutorService;

    .line 262
    .line 263
    :goto_7
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 264
    .line 265
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 266
    .line 267
    .line 268
    iget v2, v0, Lׅ/mo0;->X:I

    .line 269
    .line 270
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    new-instance v3, Ljava/util/ArrayList;

    .line 279
    .line 280
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 281
    .line 282
    .line 283
    const/4 v4, 0x0

    .line 284
    :goto_8
    if-ge v4, v2, :cond_9

    .line 285
    .line 286
    iget-object v5, v0, Lׅ/mo0;->x:Ljava/util/concurrent/ExecutorService;

    .line 287
    .line 288
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    new-instance v15, Lׅ/m;

    .line 292
    .line 293
    const/16 v7, 0x8

    .line 294
    .line 295
    invoke-direct {v15, v1, v11, v0, v7}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 296
    .line 297
    .line 298
    invoke-interface {v5, v15}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 299
    .line 300
    .line 301
    move-result-object v5

    .line 302
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    add-int/lit8 v4, v4, 0x1

    .line 306
    .line 307
    const/4 v7, 0x0

    .line 308
    goto :goto_8

    .line 309
    :cond_9
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 310
    .line 311
    .line 312
    move-result v1

    .line 313
    const/4 v2, 0x0

    .line 314
    :goto_9
    if-ge v2, v1, :cond_a

    .line 315
    .line 316
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    add-int/lit8 v2, v2, 0x1

    .line 321
    .line 322
    check-cast v4, Ljava/util/concurrent/Future;

    .line 323
    .line 324
    invoke-interface {v4}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    goto :goto_9

    .line 328
    :cond_a
    :goto_a
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 329
    .line 330
    .line 331
    :try_start_1
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 332
    .line 333
    .line 334
    move-result v7

    .line 335
    const/4 v1, 0x0

    .line 336
    const/4 v15, 0x0

    .line 337
    :goto_b
    if-ge v1, v7, :cond_d

    .line 338
    .line 339
    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    add-int/lit8 v17, v1, 0x1

    .line 344
    .line 345
    check-cast v2, Lׅ/eo0;

    .line 346
    .line 347
    iget-wide v3, v2, Lׅ/eo0;->В:J

    .line 348
    .line 349
    move-wide v4, v3

    .line 350
    iget-object v3, v2, Lׅ/eo0;->B:Ljava/lang/String;

    .line 351
    .line 352
    move-wide/from16 v18, v4

    .line 353
    .line 354
    iget-object v4, v2, Lׅ/eo0;->А:Ljava/lang/String;

    .line 355
    .line 356
    iget-object v5, v2, Lׅ/eo0;->х:Lׅ/io0;

    .line 357
    .line 358
    if-eqz v5, :cond_c

    .line 359
    .line 360
    move-wide/from16 v1, v18

    .line 361
    .line 362
    invoke-virtual/range {v0 .. v5}, Lׅ/mo0;->B(JLjava/lang/String;Ljava/lang/String;Lׅ/io0;)Z

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    if-eqz v1, :cond_b

    .line 367
    .line 368
    add-int/lit8 v15, v15, 0x1

    .line 369
    .line 370
    :cond_b
    move-object/from16 v0, p0

    .line 371
    .line 372
    move/from16 v1, v17

    .line 373
    .line 374
    goto :goto_b

    .line 375
    :catchall_1
    move-exception v0

    .line 376
    goto :goto_c

    .line 377
    :cond_c
    const-string v0, "result"

    .line 378
    .line 379
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    const/4 v0, 0x0

    .line 383
    throw v0

    .line 384
    :cond_d
    if-lez v15, :cond_e

    .line 385
    .line 386
    const-string v0, "INSERT OR IGNORE INTO lrc_resolve_state(_id) VALUES(1)"

    .line 387
    .line 388
    invoke-virtual {v6, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    :cond_e
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 392
    .line 393
    .line 394
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 395
    .line 396
    .line 397
    add-int/2addr v12, v15

    .line 398
    const/4 v7, 0x0

    .line 399
    move-object/from16 v0, p0

    .line 400
    .line 401
    move-wide v1, v13

    .line 402
    goto/16 :goto_1

    .line 403
    .line 404
    :goto_c
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 405
    .line 406
    .line 407
    throw v0

    .line 408
    :cond_f
    return v12

    .line 409
    :goto_d
    :try_start_2
    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 410
    :catchall_2
    move-exception v0

    .line 411
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 412
    .line 413
    .line 414
    throw v0
.end method


# virtual methods
.method public final B(JLjava/lang/String;Ljava/lang/String;Lׅ/io0;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p4

    .line 6
    .line 7
    move-object/from16 v4, p5

    .line 8
    .line 9
    instance-of v5, v4, Lׅ/go0;

    .line 10
    .line 11
    const/4 v6, 0x6

    .line 12
    const/4 v7, 0x2

    .line 13
    const/4 v8, 0x1

    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v10, 0x0

    .line 16
    if-eqz v5, :cond_7

    .line 17
    .line 18
    check-cast v4, Lׅ/go0;

    .line 19
    .line 20
    iget-object v4, v4, Lׅ/go0;->B:Lׅ/po0;

    .line 21
    .line 22
    iget-object v5, v4, Lׅ/po0;->A:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v11, v4, Lׅ/po0;->А:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v12, v4, Lׅ/po0;->B:Ljava/lang/String;

    .line 27
    .line 28
    iget v4, v4, Lׅ/po0;->х:I

    .line 29
    .line 30
    if-eqz v11, :cond_0

    .line 31
    .line 32
    if-nez v5, :cond_5

    .line 33
    .line 34
    :cond_0
    sget v13, Lׅ/no0;->В:I

    .line 35
    .line 36
    const-string v13, " - "

    .line 37
    .line 38
    invoke-static {v3, v13, v10, v6}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 39
    .line 40
    .line 41
    move-result v13

    .line 42
    if-lez v13, :cond_3

    .line 43
    .line 44
    add-int/lit8 v14, v13, 0x3

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result v15

    .line 50
    if-ge v14, v15, :cond_3

    .line 51
    .line 52
    invoke-virtual {v3, v10, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v13

    .line 56
    invoke-static {v13}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 57
    .line 58
    .line 59
    move-result-object v13

    .line 60
    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v13

    .line 64
    invoke-virtual {v3, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v14

    .line 68
    invoke-static {v14}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 69
    .line 70
    .line 71
    move-result-object v14

    .line 72
    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v14

    .line 76
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 77
    .line 78
    .line 79
    move-result v15

    .line 80
    if-nez v15, :cond_1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 84
    .line 85
    .line 86
    move-result v15

    .line 87
    if-nez v15, :cond_2

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    filled-new-array {v13, v14}, [Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v9

    .line 94
    :cond_3
    :goto_0
    if-eqz v9, :cond_6

    .line 95
    .line 96
    if-nez v11, :cond_4

    .line 97
    .line 98
    aget-object v3, v9, v10

    .line 99
    .line 100
    move-object v11, v3

    .line 101
    :cond_4
    if-nez v5, :cond_5

    .line 102
    .line 103
    aget-object v3, v9, v8

    .line 104
    .line 105
    :goto_1
    move-object v9, v11

    .line 106
    const/4 v5, 0x1

    .line 107
    goto :goto_3

    .line 108
    :cond_5
    move-object v3, v5

    .line 109
    goto :goto_1

    .line 110
    :cond_6
    if-nez v5, :cond_5

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_7
    sget-object v3, Lׅ/kc0;->B:Lׅ/kc0;

    .line 114
    .line 115
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-eqz v3, :cond_8

    .line 120
    .line 121
    :goto_2
    move-object v3, v9

    .line 122
    move-object v12, v3

    .line 123
    const/4 v4, 0x0

    .line 124
    const/4 v5, 0x2

    .line 125
    goto :goto_3

    .line 126
    :cond_8
    instance-of v3, v4, Lׅ/fo0;

    .line 127
    .line 128
    if-eqz v3, :cond_9

    .line 129
    .line 130
    return v10

    .line 131
    :cond_9
    instance-of v3, v4, Lׅ/ho0;

    .line 132
    .line 133
    if-eqz v3, :cond_1a

    .line 134
    .line 135
    const-string v3, "parseForTags parser failed, marking current file version failed path="

    .line 136
    .line 137
    move-object/from16 v5, p3

    .line 138
    .line 139
    invoke-static {v3, v5}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    check-cast v4, Lׅ/ho0;

    .line 144
    .line 145
    iget-object v4, v4, Lׅ/ho0;->B:Ljava/lang/Exception;

    .line 146
    .line 147
    const-string v5, "LrcProcessor"

    .line 148
    .line 149
    invoke-static {v5, v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :goto_3
    iget-object v11, v0, Lׅ/mo0;->х:Lׅ/vb1;

    .line 154
    .line 155
    invoke-virtual {v11}, Lׅ/vb1;->getValue()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v11

    .line 159
    check-cast v11, Landroid/database/sqlite/SQLiteStatement;

    .line 160
    .line 161
    if-eqz v3, :cond_b

    .line 162
    .line 163
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 164
    .line 165
    .line 166
    move-result v13

    .line 167
    if-nez v13, :cond_a

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_a
    invoke-virtual {v11, v8, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 171
    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_b
    :goto_4
    invoke-virtual {v11, v8}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 175
    .line 176
    .line 177
    :goto_5
    if-eqz v9, :cond_d

    .line 178
    .line 179
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 180
    .line 181
    .line 182
    move-result v13

    .line 183
    if-nez v13, :cond_c

    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_c
    invoke-virtual {v11, v7, v9}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 187
    .line 188
    .line 189
    goto :goto_7

    .line 190
    :cond_d
    :goto_6
    invoke-virtual {v11, v7}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 191
    .line 192
    .line 193
    :goto_7
    const/4 v13, 0x3

    .line 194
    if-eqz v12, :cond_f

    .line 195
    .line 196
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 197
    .line 198
    .line 199
    move-result v14

    .line 200
    if-nez v14, :cond_e

    .line 201
    .line 202
    goto :goto_8

    .line 203
    :cond_e
    invoke-virtual {v11, v13, v12}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 204
    .line 205
    .line 206
    goto :goto_9

    .line 207
    :cond_f
    :goto_8
    invoke-virtual {v11, v13}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 208
    .line 209
    .line 210
    :goto_9
    const/4 v14, 0x4

    .line 211
    if-gtz v4, :cond_10

    .line 212
    .line 213
    invoke-virtual {v11, v14}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 214
    .line 215
    .line 216
    goto :goto_a

    .line 217
    :cond_10
    int-to-long v7, v4

    .line 218
    invoke-virtual {v11, v14, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 219
    .line 220
    .line 221
    :goto_a
    int-to-long v7, v5

    .line 222
    const/4 v5, 0x5

    .line 223
    invoke-virtual {v11, v5, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v11, v6, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 227
    .line 228
    .line 229
    const/4 v5, 0x7

    .line 230
    if-eqz v3, :cond_12

    .line 231
    .line 232
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    if-nez v6, :cond_11

    .line 237
    .line 238
    goto :goto_b

    .line 239
    :cond_11
    invoke-virtual {v11, v5, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 240
    .line 241
    .line 242
    goto :goto_c

    .line 243
    :cond_12
    :goto_b
    invoke-virtual {v11, v5}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 244
    .line 245
    .line 246
    :goto_c
    const/16 v3, 0x8

    .line 247
    .line 248
    if-eqz v9, :cond_14

    .line 249
    .line 250
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    if-nez v5, :cond_13

    .line 255
    .line 256
    goto :goto_d

    .line 257
    :cond_13
    invoke-virtual {v11, v3, v9}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 258
    .line 259
    .line 260
    goto :goto_e

    .line 261
    :cond_14
    :goto_d
    invoke-virtual {v11, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 262
    .line 263
    .line 264
    :goto_e
    const/16 v3, 0x9

    .line 265
    .line 266
    if-eqz v12, :cond_16

    .line 267
    .line 268
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 269
    .line 270
    .line 271
    move-result v5

    .line 272
    if-nez v5, :cond_15

    .line 273
    .line 274
    goto :goto_f

    .line 275
    :cond_15
    invoke-virtual {v11, v3, v12}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 276
    .line 277
    .line 278
    goto :goto_10

    .line 279
    :cond_16
    :goto_f
    invoke-virtual {v11, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 280
    .line 281
    .line 282
    :goto_10
    const/16 v3, 0xa

    .line 283
    .line 284
    if-gtz v4, :cond_17

    .line 285
    .line 286
    invoke-virtual {v11, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 287
    .line 288
    .line 289
    goto :goto_11

    .line 290
    :cond_17
    int-to-long v4, v4

    .line 291
    invoke-virtual {v11, v3, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 292
    .line 293
    .line 294
    :goto_11
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    if-nez v3, :cond_18

    .line 299
    .line 300
    iget-object v4, v0, Lׅ/mo0;->Х:Lׅ/vb1;

    .line 301
    .line 302
    invoke-virtual {v4}, Lׅ/vb1;->getValue()Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    check-cast v4, Landroid/database/sqlite/SQLiteStatement;

    .line 307
    .line 308
    const/4 v5, 0x1

    .line 309
    invoke-virtual {v4, v5, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 310
    .line 311
    .line 312
    const/4 v15, 0x2

    .line 313
    invoke-virtual {v4, v15, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v4, v13, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 320
    .line 321
    .line 322
    goto :goto_12

    .line 323
    :cond_18
    const/4 v5, 0x1

    .line 324
    :goto_12
    if-eqz v3, :cond_19

    .line 325
    .line 326
    return v5

    .line 327
    :cond_19
    return v10

    .line 328
    :cond_1a
    new-instance v1, Lׅ/qn;

    .line 329
    .line 330
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 331
    .line 332
    .line 333
    throw v1
.end method
