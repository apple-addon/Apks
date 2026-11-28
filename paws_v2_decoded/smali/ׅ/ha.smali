.class public final Lׅ/ha;
.super Lׅ/na;
.source "_"


# instance fields
.field public final А:Landroid/database/sqlite/SQLiteDatabase;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lׅ/na;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Lׅ/ha;->А:Landroid/database/sqlite/SQLiteDatabase;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "parametric"

    .line 4
    .line 5
    const-string v2, "eq_presets.meta"

    .line 6
    .line 7
    const-string v3, "eq_presets.name"

    .line 8
    .line 9
    const-string v8, "PRAGMA synchronous=1"

    .line 10
    .line 11
    const-string v4, "auto_eq.db"

    .line 12
    .line 13
    iget-object v5, v1, Lׅ/na;->В:Landroid/content/Context;

    .line 14
    .line 15
    const-string v9, "AutoEqDbImporter"

    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 18
    .line 19
    .line 20
    move-result-wide v10

    .line 21
    iget-object v12, v1, Lׅ/ha;->А:Landroid/database/sqlite/SQLiteDatabase;

    .line 22
    .line 23
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 24
    .line 25
    .line 26
    move-result v13

    .line 27
    if-eqz v13, :cond_0

    .line 28
    .line 29
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 33
    .line 34
    .line 35
    :cond_0
    :try_start_0
    invoke-virtual {v5, v4}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v14}, Ljava/io/File;->delete()Z

    .line 40
    .line 41
    .line 42
    invoke-static {v5, v14}, Lcom/maxmpz/utils/AUtils;->x(Landroid/content/Context;Ljava/io/File;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v14}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    sget v6, Lׅ/ir;->X:I

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v15, 0x0

    .line 53
    invoke-virtual {v5, v4, v15, v6}, Landroid/content/Context;->openOrCreateDatabase(Ljava/lang/String;ILandroid/database/sqlite/SQLiteDatabase$CursorFactory;)Landroid/database/sqlite/SQLiteDatabase;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    if-eqz p1, :cond_1

    .line 58
    .line 59
    invoke-virtual {v1, v12}, Lׅ/na;->B(Landroid/database/sqlite/SQLiteDatabase;)Landroid/database/sqlite/SQLiteStatement;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    goto/16 :goto_a

    .line 66
    .line 67
    :cond_1
    move-object v5, v6

    .line 68
    :goto_0
    const/4 v7, 0x1

    .line 69
    move-object/from16 v16, v3

    .line 70
    .line 71
    invoke-virtual {v1, v12, v7}, Lׅ/na;->В(Landroid/database/sqlite/SQLiteDatabase;Z)Landroid/database/sqlite/SQLiteStatement;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    const/16 p1, 0x1

    .line 76
    .line 77
    const-string v7, "PRAGMA synchronous=0"

    .line 78
    .line 79
    invoke-static {v12, v9, v7}, Lׅ/i2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .line 84
    .line 85
    const/4 v7, 0x4

    .line 86
    const/16 v17, 0x0

    .line 87
    .line 88
    :try_start_1
    new-array v15, v7, [Ljava/lang/CharSequence;

    .line 89
    .line 90
    aput-object v16, v15, v17

    .line 91
    .line 92
    aput-object v2, v15, p1

    .line 93
    .line 94
    const/4 v6, 0x2

    .line 95
    aput-object v0, v15, v6

    .line 96
    .line 97
    const-string v19, "eq_presets.data_blob"

    .line 98
    .line 99
    const/16 v20, 0x2

    .line 100
    .line 101
    const/4 v6, 0x3

    .line 102
    aput-object v19, v15, v6

    .line 103
    .line 104
    invoke-static {v15}, Lׅ/i2;->A([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v15

    .line 108
    const/16 v19, 0x4

    .line 109
    .line 110
    const/16 v7, 0xa

    .line 111
    .line 112
    new-array v7, v7, [Ljava/lang/CharSequence;

    .line 113
    .line 114
    const-string v21, "SELECT"

    .line 115
    .line 116
    aput-object v21, v7, v17

    .line 117
    .line 118
    aput-object v15, v7, p1

    .line 119
    .line 120
    const-string v15, "FROM"

    .line 121
    .line 122
    aput-object v15, v7, v20

    .line 123
    .line 124
    const-string v15, "eq_presets"

    .line 125
    .line 126
    aput-object v15, v7, v6

    .line 127
    .line 128
    const-string v15, "ORDER BY"

    .line 129
    .line 130
    aput-object v15, v7, v19

    .line 131
    .line 132
    const/4 v15, 0x5

    .line 133
    aput-object v16, v7, v15

    .line 134
    .line 135
    const-string v15, ","

    .line 136
    .line 137
    const/16 v16, 0x6

    .line 138
    .line 139
    aput-object v15, v7, v16

    .line 140
    .line 141
    const/16 v16, 0x7

    .line 142
    .line 143
    aput-object v0, v7, v16

    .line 144
    .line 145
    const/16 v0, 0x8

    .line 146
    .line 147
    aput-object v15, v7, v0

    .line 148
    .line 149
    const/16 v0, 0x9

    .line 150
    .line 151
    aput-object v2, v7, v0

    .line 152
    .line 153
    invoke-static {v7}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    const/4 v2, 0x0

    .line 158
    invoke-virtual {v4, v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 159
    .line 160
    .line 161
    move-result-object v15
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 162
    if-eqz v15, :cond_a

    .line 163
    .line 164
    const/4 v0, 0x0

    .line 165
    :goto_1
    :try_start_2
    invoke-interface {v15}, Landroid/database/Cursor;->moveToNext()Z

    .line 166
    .line 167
    .line 168
    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 169
    if-eqz v2, :cond_9

    .line 170
    .line 171
    move-object v7, v4

    .line 172
    const/4 v2, 0x0

    .line 173
    :try_start_3
    invoke-interface {v15, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    move-object/from16 v16, v5

    .line 178
    .line 179
    const/4 v2, 0x1

    .line 180
    invoke-interface {v15, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    const/4 v2, 0x2

    .line 185
    invoke-interface {v15, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 186
    .line 187
    .line 188
    move-result v18

    .line 189
    if-eqz v18, :cond_3

    .line 190
    .line 191
    :cond_2
    move-object/from16 v19, v7

    .line 192
    .line 193
    const/16 v18, 0x0

    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_3
    invoke-interface {v15, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 197
    .line 198
    .line 199
    move-result v18
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 200
    if-eqz v18, :cond_2

    .line 201
    .line 202
    move-object/from16 v19, v7

    .line 203
    .line 204
    const/16 v18, 0x1

    .line 205
    .line 206
    :goto_2
    :try_start_4
    invoke-interface {v15, v6}, Landroid/database/Cursor;->getBlob(I)[B

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    if-eqz v4, :cond_6

    .line 211
    .line 212
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 213
    .line 214
    .line 215
    move-result v20

    .line 216
    if-eqz v20, :cond_4

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_4
    if-eqz v5, :cond_6

    .line 220
    .line 221
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 222
    .line 223
    .line 224
    move-result v20

    .line 225
    if-eqz v20, :cond_5

    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_5
    if-eqz v7, :cond_6

    .line 229
    .line 230
    array-length v2, v7

    .line 231
    if-nez v2, :cond_7

    .line 232
    .line 233
    :cond_6
    :goto_3
    move-object/from16 v2, v16

    .line 234
    .line 235
    move/from16 v6, v18

    .line 236
    .line 237
    const/16 v16, 0x3

    .line 238
    .line 239
    const/16 v17, 0x1

    .line 240
    .line 241
    const/16 v18, 0x0

    .line 242
    .line 243
    const/16 v20, 0x2

    .line 244
    .line 245
    goto :goto_6

    .line 246
    :cond_7
    move-object/from16 v2, v16

    .line 247
    .line 248
    move/from16 v6, v18

    .line 249
    .line 250
    const/16 v16, 0x3

    .line 251
    .line 252
    const/16 v17, 0x1

    .line 253
    .line 254
    const/16 v18, 0x0

    .line 255
    .line 256
    const/16 v20, 0x2

    .line 257
    .line 258
    invoke-virtual/range {v1 .. v7}, Lׅ/na;->А(Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;Ljava/lang/String;Z[B)Z

    .line 259
    .line 260
    .line 261
    move-result v4

    .line 262
    if-eqz v4, :cond_8

    .line 263
    .line 264
    add-int/lit8 v0, v0, 0x1

    .line 265
    .line 266
    :cond_8
    move-object/from16 v1, p0

    .line 267
    .line 268
    :goto_4
    move-object v5, v2

    .line 269
    move-object/from16 v4, v19

    .line 270
    .line 271
    const/16 p1, 0x1

    .line 272
    .line 273
    const/4 v6, 0x3

    .line 274
    const/16 v17, 0x0

    .line 275
    .line 276
    goto :goto_1

    .line 277
    :catchall_1
    move-exception v0

    .line 278
    :goto_5
    move-object v1, v0

    .line 279
    goto :goto_7

    .line 280
    :goto_6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 281
    .line 282
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 283
    .line 284
    .line 285
    move/from16 p1, v0

    .line 286
    .line 287
    const-string v0, "importAutoEq BAD entry deviceName="

    .line 288
    .line 289
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    const-string v0, " meta="

    .line 296
    .line 297
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    const-string v0, " parametric="

    .line 304
    .line 305
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    const-string v0, " blob="

    .line 312
    .line 313
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-static {v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 324
    .line 325
    .line 326
    move-object/from16 v1, p0

    .line 327
    .line 328
    move/from16 v0, p1

    .line 329
    .line 330
    goto :goto_4

    .line 331
    :catchall_2
    move-exception v0

    .line 332
    move-object/from16 v19, v7

    .line 333
    .line 334
    goto :goto_5

    .line 335
    :cond_9
    move/from16 p1, v0

    .line 336
    .line 337
    move-object/from16 v19, v4

    .line 338
    .line 339
    :try_start_5
    invoke-interface {v15}, Ljava/io/Closeable;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 340
    .line 341
    .line 342
    move/from16 v15, p1

    .line 343
    .line 344
    goto :goto_8

    .line 345
    :catchall_3
    move-exception v0

    .line 346
    goto :goto_9

    .line 347
    :catchall_4
    move-exception v0

    .line 348
    move-object/from16 v19, v4

    .line 349
    .line 350
    goto :goto_5

    .line 351
    :goto_7
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 352
    :catchall_5
    move-exception v0

    .line 353
    :try_start_7
    invoke-static {v15, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 354
    .line 355
    .line 356
    throw v0

    .line 357
    :cond_a
    move-object/from16 v19, v4

    .line 358
    .line 359
    const/16 v18, 0x0

    .line 360
    .line 361
    const/4 v15, 0x0

    .line 362
    :goto_8
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 363
    .line 364
    .line 365
    :try_start_8
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 366
    .line 367
    .line 368
    invoke-static {v12, v9, v8}, Lׅ/i2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    invoke-static/range {v19 .. v19}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v14}, Ljava/io/File;->delete()Z

    .line 375
    .line 376
    .line 377
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 378
    .line 379
    .line 380
    move-result-wide v0

    .line 381
    sub-long/2addr v0, v10

    .line 382
    const/16 v2, 0x3e8

    .line 383
    .line 384
    int-to-long v2, v2

    .line 385
    div-long/2addr v0, v2

    .line 386
    new-instance v2, Ljava/lang/StringBuilder;

    .line 387
    .line 388
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 389
    .line 390
    .line 391
    const-string v3, "importAutoEq DONE in="

    .line 392
    .line 393
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 394
    .line 395
    .line 396
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    const-string v0, " presets="

    .line 400
    .line 401
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    invoke-static {v9, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 412
    .line 413
    .line 414
    if-eqz v13, :cond_b

    .line 415
    .line 416
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 417
    .line 418
    .line 419
    return-void

    .line 420
    :catchall_6
    move-exception v0

    .line 421
    move-object/from16 v19, v4

    .line 422
    .line 423
    :goto_9
    :try_start_9
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 424
    .line 425
    .line 426
    invoke-static {v12, v9, v8}, Lׅ/i2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    invoke-static/range {v19 .. v19}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 430
    .line 431
    .line 432
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 433
    :goto_a
    :try_start_a
    const-string v1, ""

    .line 434
    .line 435
    invoke-static {v9, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 436
    .line 437
    .line 438
    if-eqz v13, :cond_b

    .line 439
    .line 440
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 441
    .line 442
    .line 443
    :cond_b
    return-void

    .line 444
    :catchall_7
    move-exception v0

    .line 445
    if-eqz v13, :cond_c

    .line 446
    .line 447
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 448
    .line 449
    .line 450
    :cond_c
    throw v0
.end method
