.class public final synthetic Lׅ/mt;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/yy1;
.implements Lׅ/xl1;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/mt;->B:I

    iput-object p1, p0, Lׅ/mt;->x:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/mt;->X:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/mt;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/zl1;Ljava/lang/Object;Lׅ/ob;I)V
    .locals 0

    .line 2
    iput p4, p0, Lׅ/mt;->B:I

    iput-object p1, p0, Lׅ/mt;->x:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/mt;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/mt;->X:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/mt;->B:I

    .line 4
    .line 5
    const-string v3, "bytes"

    .line 6
    .line 7
    const-string v4, "PRAGMA page_size"

    .line 8
    .line 9
    const-string v5, "PRAGMA page_count"

    .line 10
    .line 11
    const/4 v7, 0x5

    .line 12
    const/4 v8, 0x4

    .line 13
    const/4 v9, 0x3

    .line 14
    sget-object v10, Lׅ/nn0;->x:Lׅ/nn0;

    .line 15
    .line 16
    const/4 v11, 0x2

    .line 17
    const/4 v12, 0x1

    .line 18
    iget-object v13, v1, Lׅ/mt;->A:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v14, v1, Lׅ/mt;->X:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v15, v1, Lׅ/mt;->x:Ljava/lang/Object;

    .line 23
    .line 24
    const/16 v16, 0x0

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    check-cast v15, Lׅ/zl1;

    .line 28
    .line 29
    packed-switch v0, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    check-cast v14, Ljava/util/HashMap;

    .line 33
    .line 34
    check-cast v13, Lׅ/s11;

    .line 35
    .line 36
    iget-object v0, v13, Lׅ/s11;->x:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Ljava/util/ArrayList;

    .line 39
    .line 40
    move-object/from16 v3, p1

    .line 41
    .line 42
    check-cast v3, Landroid/database/Cursor;

    .line 43
    .line 44
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 48
    .line 49
    .line 50
    move-result v16

    .line 51
    if-eqz v16, :cond_8

    .line 52
    .line 53
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    invoke-interface {v3, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    sget-object v16, Lׅ/nn0;->A:Lׅ/nn0;

    .line 62
    .line 63
    if-nez v2, :cond_0

    .line 64
    .line 65
    :goto_1
    move-object/from16 v2, v16

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_0
    if-ne v2, v12, :cond_1

    .line 69
    .line 70
    sget-object v16, Lׅ/nn0;->X:Lׅ/nn0;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    if-ne v2, v11, :cond_2

    .line 74
    .line 75
    move-object v2, v10

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    if-ne v2, v9, :cond_3

    .line 78
    .line 79
    sget-object v16, Lׅ/nn0;->y:Lׅ/nn0;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    if-ne v2, v8, :cond_4

    .line 83
    .line 84
    sget-object v16, Lׅ/nn0;->K:Lׅ/nn0;

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    if-ne v2, v7, :cond_5

    .line 88
    .line 89
    sget-object v16, Lׅ/nn0;->H:Lׅ/nn0;

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    const/4 v7, 0x6

    .line 93
    if-ne v2, v7, :cond_6

    .line 94
    .line 95
    sget-object v16, Lׅ/nn0;->Р:Lׅ/nn0;

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_6
    const-string v7, "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN"

    .line 99
    .line 100
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    const-string v8, "SQLiteEventStore"

    .line 105
    .line 106
    invoke-static {v2, v8, v7}, Lׅ/lp1;->X(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :goto_2
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 111
    .line 112
    .line 113
    move-result-wide v7

    .line 114
    invoke-virtual {v14, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v16

    .line 118
    if-nez v16, :cond_7

    .line 119
    .line 120
    new-instance v9, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v14, v6, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    :cond_7
    invoke-virtual {v14, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    check-cast v6, Ljava/util/List;

    .line 133
    .line 134
    new-instance v9, Lׅ/on0;

    .line 135
    .line 136
    invoke-direct {v9, v7, v8, v2}, Lׅ/on0;-><init>(JLׅ/nn0;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v6, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    const/4 v2, 0x0

    .line 143
    const/4 v7, 0x5

    .line 144
    const/4 v8, 0x4

    .line 145
    const/4 v9, 0x3

    .line 146
    goto :goto_0

    .line 147
    :cond_8
    invoke-virtual {v14}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-eqz v3, :cond_9

    .line 160
    .line 161
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    check-cast v3, Ljava/util/Map$Entry;

    .line 166
    .line 167
    sget v6, Lׅ/qn0;->А:I

    .line 168
    .line 169
    new-instance v6, Ljava/util/ArrayList;

    .line 170
    .line 171
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 172
    .line 173
    .line 174
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    check-cast v6, Ljava/lang/String;

    .line 179
    .line 180
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    check-cast v3, Ljava/util/List;

    .line 185
    .line 186
    new-instance v7, Lׅ/qn0;

    .line 187
    .line 188
    invoke-static {v3}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    invoke-direct {v7, v6, v3}, Lׅ/qn0;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_9
    iget-object v2, v15, Lׅ/zl1;->A:Lׅ/om;

    .line 200
    .line 201
    invoke-interface {v2}, Lׅ/om;->x()J

    .line 202
    .line 203
    .line 204
    move-result-wide v2

    .line 205
    invoke-virtual {v15}, Lׅ/zl1;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 210
    .line 211
    .line 212
    :try_start_0
    const-string v7, "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1"

    .line 213
    .line 214
    const/4 v8, 0x0

    .line 215
    new-array v9, v8, [Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v6, v7, v9}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 218
    .line 219
    .line 220
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 221
    :try_start_1
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 222
    .line 223
    .line 224
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 225
    .line 226
    .line 227
    move-result-wide v8

    .line 228
    new-instance v10, Lׅ/k12;

    .line 229
    .line 230
    invoke-direct {v10, v8, v9, v2, v3}, Lׅ/k12;-><init>(JJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 231
    .line 232
    .line 233
    :try_start_2
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 237
    .line 238
    .line 239
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 240
    .line 241
    .line 242
    iput-object v10, v13, Lׅ/s11;->X:Ljava/lang/Object;

    .line 243
    .line 244
    invoke-virtual {v15}, Lׅ/zl1;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    invoke-virtual {v2, v5}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 253
    .line 254
    .line 255
    move-result-wide v2

    .line 256
    invoke-virtual {v15}, Lׅ/zl1;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    invoke-virtual {v5, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 265
    .line 266
    .line 267
    move-result-wide v4

    .line 268
    mul-long v4, v4, v2

    .line 269
    .line 270
    sget-object v2, Lׅ/gb;->Х:Lׅ/gb;

    .line 271
    .line 272
    iget-wide v2, v2, Lׅ/gb;->В:J

    .line 273
    .line 274
    new-instance v6, Lׅ/yx1;

    .line 275
    .line 276
    invoke-direct {v6, v4, v5, v2, v3}, Lׅ/yx1;-><init>(JJ)V

    .line 277
    .line 278
    .line 279
    new-instance v2, Lׅ/ba0;

    .line 280
    .line 281
    invoke-direct {v2, v6}, Lׅ/ba0;-><init>(Lׅ/yx1;)V

    .line 282
    .line 283
    .line 284
    iput-object v2, v13, Lׅ/s11;->y:Ljava/lang/Object;

    .line 285
    .line 286
    iget-object v2, v15, Lׅ/zl1;->y:Lׅ/q91;

    .line 287
    .line 288
    invoke-interface {v2}, Lׅ/q91;->get()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    check-cast v2, Ljava/lang/String;

    .line 293
    .line 294
    iput-object v2, v13, Lׅ/s11;->A:Ljava/lang/Object;

    .line 295
    .line 296
    new-instance v2, Lׅ/nm;

    .line 297
    .line 298
    iget-object v3, v13, Lׅ/s11;->X:Ljava/lang/Object;

    .line 299
    .line 300
    check-cast v3, Lׅ/k12;

    .line 301
    .line 302
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    iget-object v4, v13, Lׅ/s11;->y:Ljava/lang/Object;

    .line 307
    .line 308
    check-cast v4, Lׅ/ba0;

    .line 309
    .line 310
    iget-object v5, v13, Lׅ/s11;->A:Ljava/lang/Object;

    .line 311
    .line 312
    check-cast v5, Ljava/lang/String;

    .line 313
    .line 314
    invoke-direct {v2, v3, v0, v4, v5}, Lׅ/nm;-><init>(Lׅ/k12;Ljava/util/List;Lׅ/ba0;Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    return-object v2

    .line 318
    :catchall_0
    move-exception v0

    .line 319
    goto :goto_4

    .line 320
    :catchall_1
    move-exception v0

    .line 321
    :try_start_3
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 322
    .line 323
    .line 324
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 325
    :goto_4
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 326
    .line 327
    .line 328
    throw v0

    .line 329
    :pswitch_0
    check-cast v13, Ljava/util/ArrayList;

    .line 330
    .line 331
    check-cast v14, Lׅ/ob;

    .line 332
    .line 333
    move-object/from16 v0, p1

    .line 334
    .line 335
    check-cast v0, Landroid/database/Cursor;

    .line 336
    .line 337
    :goto_5
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 338
    .line 339
    .line 340
    move-result v2

    .line 341
    if-eqz v2, :cond_12

    .line 342
    .line 343
    const/4 v8, 0x0

    .line 344
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 345
    .line 346
    .line 347
    move-result-wide v4

    .line 348
    const/4 v2, 0x7

    .line 349
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 350
    .line 351
    .line 352
    move-result v2

    .line 353
    if-eqz v2, :cond_a

    .line 354
    .line 355
    const/4 v2, 0x1

    .line 356
    goto :goto_6

    .line 357
    :cond_a
    const/4 v2, 0x0

    .line 358
    :goto_6
    new-instance v6, Lׅ/l10;

    .line 359
    .line 360
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 361
    .line 362
    .line 363
    new-instance v7, Ljava/util/HashMap;

    .line 364
    .line 365
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 366
    .line 367
    .line 368
    iput-object v7, v6, Lׅ/l10;->Х:Ljava/io/Serializable;

    .line 369
    .line 370
    invoke-interface {v0, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v7

    .line 374
    if-eqz v7, :cond_11

    .line 375
    .line 376
    iput-object v7, v6, Lׅ/l10;->В:Ljava/lang/Object;

    .line 377
    .line 378
    invoke-interface {v0, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 379
    .line 380
    .line 381
    move-result-wide v7

    .line 382
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 383
    .line 384
    .line 385
    move-result-object v7

    .line 386
    iput-object v7, v6, Lׅ/l10;->A:Ljava/lang/Object;

    .line 387
    .line 388
    const/4 v7, 0x3

    .line 389
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 390
    .line 391
    .line 392
    move-result-wide v8

    .line 393
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 394
    .line 395
    .line 396
    move-result-object v8

    .line 397
    iput-object v8, v6, Lׅ/l10;->х:Ljava/lang/Object;

    .line 398
    .line 399
    if-eqz v2, :cond_c

    .line 400
    .line 401
    new-instance v2, Lׅ/s00;

    .line 402
    .line 403
    const/4 v8, 0x4

    .line 404
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v9

    .line 408
    if-nez v9, :cond_b

    .line 409
    .line 410
    sget-object v8, Lׅ/zl1;->K:Lׅ/v00;

    .line 411
    .line 412
    :goto_7
    const/4 v9, 0x5

    .line 413
    goto :goto_8

    .line 414
    :cond_b
    new-instance v8, Lׅ/v00;

    .line 415
    .line 416
    invoke-direct {v8, v9}, Lׅ/v00;-><init>(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    goto :goto_7

    .line 420
    :goto_8
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getBlob(I)[B

    .line 421
    .line 422
    .line 423
    move-result-object v10

    .line 424
    invoke-direct {v2, v8, v10}, Lׅ/s00;-><init>(Lׅ/v00;[B)V

    .line 425
    .line 426
    .line 427
    iput-object v2, v6, Lׅ/l10;->А:Ljava/lang/Object;

    .line 428
    .line 429
    :goto_9
    const/4 v7, 0x6

    .line 430
    goto/16 :goto_d

    .line 431
    .line 432
    :cond_c
    const/4 v9, 0x5

    .line 433
    new-instance v2, Lׅ/s00;

    .line 434
    .line 435
    const/4 v8, 0x4

    .line 436
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v10

    .line 440
    if-nez v10, :cond_d

    .line 441
    .line 442
    sget-object v10, Lׅ/zl1;->K:Lׅ/v00;

    .line 443
    .line 444
    goto :goto_a

    .line 445
    :cond_d
    new-instance v7, Lׅ/v00;

    .line 446
    .line 447
    invoke-direct {v7, v10}, Lׅ/v00;-><init>(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    move-object v10, v7

    .line 451
    :goto_a
    invoke-virtual {v15}, Lׅ/zl1;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 452
    .line 453
    .line 454
    move-result-object v18

    .line 455
    filled-new-array {v3}, [Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v20

    .line 459
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v7

    .line 463
    filled-new-array {v7}, [Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v22

    .line 467
    const/16 v24, 0x0

    .line 468
    .line 469
    const-string v25, "sequence_num"

    .line 470
    .line 471
    const-string v19, "event_payloads"

    .line 472
    .line 473
    const-string v21, "event_id = ?"

    .line 474
    .line 475
    const/16 v23, 0x0

    .line 476
    .line 477
    invoke-virtual/range {v18 .. v25}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 478
    .line 479
    .line 480
    move-result-object v7

    .line 481
    :try_start_4
    new-instance v8, Ljava/util/ArrayList;

    .line 482
    .line 483
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 484
    .line 485
    .line 486
    const/4 v9, 0x0

    .line 487
    :goto_b
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 488
    .line 489
    .line 490
    move-result v18

    .line 491
    if-eqz v18, :cond_e

    .line 492
    .line 493
    const/4 v11, 0x0

    .line 494
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getBlob(I)[B

    .line 495
    .line 496
    .line 497
    move-result-object v12

    .line 498
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    array-length v11, v12

    .line 502
    add-int/2addr v9, v11

    .line 503
    const/4 v11, 0x2

    .line 504
    const/4 v12, 0x1

    .line 505
    goto :goto_b

    .line 506
    :cond_e
    new-array v9, v9, [B

    .line 507
    .line 508
    const/4 v11, 0x0

    .line 509
    const/4 v12, 0x0

    .line 510
    :goto_c
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 511
    .line 512
    .line 513
    move-result v1

    .line 514
    if-ge v11, v1, :cond_f

    .line 515
    .line 516
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v1

    .line 520
    check-cast v1, [B
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 521
    .line 522
    move-object/from16 p1, v7

    .line 523
    .line 524
    :try_start_5
    array-length v7, v1

    .line 525
    move-object/from16 v20, v8

    .line 526
    .line 527
    const/4 v8, 0x0

    .line 528
    invoke-static {v1, v8, v9, v12, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 529
    .line 530
    .line 531
    array-length v1, v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 532
    add-int/2addr v12, v1

    .line 533
    add-int/lit8 v11, v11, 0x1

    .line 534
    .line 535
    move-object/from16 v7, p1

    .line 536
    .line 537
    move-object/from16 v8, v20

    .line 538
    .line 539
    goto :goto_c

    .line 540
    :catchall_2
    move-exception v0

    .line 541
    goto :goto_e

    .line 542
    :cond_f
    move-object/from16 p1, v7

    .line 543
    .line 544
    invoke-interface/range {p1 .. p1}, Landroid/database/Cursor;->close()V

    .line 545
    .line 546
    .line 547
    invoke-direct {v2, v10, v9}, Lׅ/s00;-><init>(Lׅ/v00;[B)V

    .line 548
    .line 549
    .line 550
    iput-object v2, v6, Lׅ/l10;->А:Ljava/lang/Object;

    .line 551
    .line 552
    goto :goto_9

    .line 553
    :goto_d
    invoke-interface {v0, v7}, Landroid/database/Cursor;->isNull(I)Z

    .line 554
    .line 555
    .line 556
    move-result v1

    .line 557
    if-nez v1, :cond_10

    .line 558
    .line 559
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 560
    .line 561
    .line 562
    move-result v1

    .line 563
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 564
    .line 565
    .line 566
    move-result-object v1

    .line 567
    iput-object v1, v6, Lׅ/l10;->B:Ljava/lang/Object;

    .line 568
    .line 569
    :cond_10
    invoke-virtual {v6}, Lׅ/l10;->А()Lׅ/fb;

    .line 570
    .line 571
    .line 572
    move-result-object v1

    .line 573
    new-instance v2, Lׅ/lb;

    .line 574
    .line 575
    invoke-direct {v2, v4, v5, v14, v1}, Lׅ/lb;-><init>(JLׅ/ob;Lׅ/fb;)V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 579
    .line 580
    .line 581
    move-object/from16 v1, p0

    .line 582
    .line 583
    const/4 v11, 0x2

    .line 584
    const/4 v12, 0x1

    .line 585
    goto/16 :goto_5

    .line 586
    .line 587
    :catchall_3
    move-exception v0

    .line 588
    move-object/from16 p1, v7

    .line 589
    .line 590
    :goto_e
    invoke-interface/range {p1 .. p1}, Landroid/database/Cursor;->close()V

    .line 591
    .line 592
    .line 593
    throw v0

    .line 594
    :cond_11
    new-instance v0, Ljava/lang/NullPointerException;

    .line 595
    .line 596
    const-string v1, "Null transportName"

    .line 597
    .line 598
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 599
    .line 600
    .line 601
    throw v0

    .line 602
    :cond_12
    return-object v16

    .line 603
    :pswitch_1
    check-cast v13, Lׅ/fb;

    .line 604
    .line 605
    iget-object v0, v13, Lׅ/fb;->А:Lׅ/s00;

    .line 606
    .line 607
    iget-object v1, v13, Lׅ/fb;->В:Ljava/lang/String;

    .line 608
    .line 609
    check-cast v14, Lׅ/ob;

    .line 610
    .line 611
    move-object/from16 v2, p1

    .line 612
    .line 613
    check-cast v2, Landroid/database/sqlite/SQLiteDatabase;

    .line 614
    .line 615
    const/16 v17, 0x0

    .line 616
    .line 617
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 618
    .line 619
    .line 620
    move-result-object v6

    .line 621
    invoke-virtual {v15}, Lׅ/zl1;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 622
    .line 623
    .line 624
    move-result-object v7

    .line 625
    invoke-virtual {v7, v5}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 626
    .line 627
    .line 628
    move-result-object v5

    .line 629
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 630
    .line 631
    .line 632
    move-result-wide v7

    .line 633
    invoke-virtual {v15}, Lׅ/zl1;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 634
    .line 635
    .line 636
    move-result-object v5

    .line 637
    invoke-virtual {v5, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 638
    .line 639
    .line 640
    move-result-object v4

    .line 641
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 642
    .line 643
    .line 644
    move-result-wide v4

    .line 645
    mul-long v4, v4, v7

    .line 646
    .line 647
    iget-object v7, v15, Lׅ/zl1;->x:Lׅ/gb;

    .line 648
    .line 649
    iget-wide v8, v7, Lׅ/gb;->В:J

    .line 650
    .line 651
    cmp-long v11, v4, v8

    .line 652
    .line 653
    if-ltz v11, :cond_13

    .line 654
    .line 655
    const-wide/16 v2, 0x1

    .line 656
    .line 657
    invoke-virtual {v15, v2, v3, v10, v1}, Lׅ/zl1;->х(JLׅ/nn0;Ljava/lang/String;)V

    .line 658
    .line 659
    .line 660
    const-wide/16 v0, -0x1

    .line 661
    .line 662
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    goto/16 :goto_14

    .line 667
    .line 668
    :cond_13
    invoke-static {v2, v14}, Lׅ/zl1;->B(Landroid/database/sqlite/SQLiteDatabase;Lׅ/ob;)Ljava/lang/Long;

    .line 669
    .line 670
    .line 671
    move-result-object v4

    .line 672
    if-eqz v4, :cond_14

    .line 673
    .line 674
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 675
    .line 676
    .line 677
    move-result-wide v4

    .line 678
    goto :goto_f

    .line 679
    :cond_14
    new-instance v4, Landroid/content/ContentValues;

    .line 680
    .line 681
    invoke-direct {v4}, Landroid/content/ContentValues;-><init>()V

    .line 682
    .line 683
    .line 684
    const-string v5, "backend_name"

    .line 685
    .line 686
    iget-object v8, v14, Lׅ/ob;->В:Ljava/lang/String;

    .line 687
    .line 688
    invoke-virtual {v4, v5, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 689
    .line 690
    .line 691
    iget-object v5, v14, Lׅ/ob;->А:Lׅ/y81;

    .line 692
    .line 693
    invoke-static {v5}, Lׅ/b91;->В(Lׅ/y81;)I

    .line 694
    .line 695
    .line 696
    move-result v5

    .line 697
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 698
    .line 699
    .line 700
    move-result-object v5

    .line 701
    const-string v8, "priority"

    .line 702
    .line 703
    invoke-virtual {v4, v8, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 704
    .line 705
    .line 706
    const-string v5, "next_request_ms"

    .line 707
    .line 708
    invoke-virtual {v4, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 709
    .line 710
    .line 711
    iget-object v5, v14, Lׅ/ob;->B:[B

    .line 712
    .line 713
    if-eqz v5, :cond_15

    .line 714
    .line 715
    const-string v8, "extras"

    .line 716
    .line 717
    const/4 v11, 0x0

    .line 718
    invoke-static {v5, v11}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    move-result-object v5

    .line 722
    invoke-virtual {v4, v8, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 723
    .line 724
    .line 725
    :cond_15
    const-string v5, "transport_contexts"

    .line 726
    .line 727
    move-object/from16 v8, v16

    .line 728
    .line 729
    invoke-virtual {v2, v5, v8, v4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 730
    .line 731
    .line 732
    move-result-wide v4

    .line 733
    :goto_f
    iget v7, v7, Lׅ/gb;->х:I

    .line 734
    .line 735
    iget-object v8, v0, Lׅ/s00;->B:[B

    .line 736
    .line 737
    array-length v9, v8

    .line 738
    if-gt v9, v7, :cond_16

    .line 739
    .line 740
    const/4 v9, 0x1

    .line 741
    goto :goto_10

    .line 742
    :cond_16
    const/4 v9, 0x0

    .line 743
    :goto_10
    new-instance v10, Landroid/content/ContentValues;

    .line 744
    .line 745
    invoke-direct {v10}, Landroid/content/ContentValues;-><init>()V

    .line 746
    .line 747
    .line 748
    const-string v11, "context_id"

    .line 749
    .line 750
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 751
    .line 752
    .line 753
    move-result-object v4

    .line 754
    invoke-virtual {v10, v11, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 755
    .line 756
    .line 757
    const-string v4, "transport_name"

    .line 758
    .line 759
    invoke-virtual {v10, v4, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    iget-wide v4, v13, Lׅ/fb;->A:J

    .line 763
    .line 764
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 765
    .line 766
    .line 767
    move-result-object v1

    .line 768
    const-string v4, "timestamp_ms"

    .line 769
    .line 770
    invoke-virtual {v10, v4, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 771
    .line 772
    .line 773
    iget-wide v4, v13, Lׅ/fb;->х:J

    .line 774
    .line 775
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 776
    .line 777
    .line 778
    move-result-object v1

    .line 779
    const-string v4, "uptime_ms"

    .line 780
    .line 781
    invoke-virtual {v10, v4, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 782
    .line 783
    .line 784
    iget-object v0, v0, Lׅ/s00;->В:Lׅ/v00;

    .line 785
    .line 786
    iget-object v0, v0, Lׅ/v00;->В:Ljava/lang/String;

    .line 787
    .line 788
    const-string v1, "payload_encoding"

    .line 789
    .line 790
    invoke-virtual {v10, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 791
    .line 792
    .line 793
    const-string v0, "code"

    .line 794
    .line 795
    iget-object v1, v13, Lׅ/fb;->B:Ljava/lang/Integer;

    .line 796
    .line 797
    invoke-virtual {v10, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 798
    .line 799
    .line 800
    const-string v0, "num_attempts"

    .line 801
    .line 802
    invoke-virtual {v10, v0, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 803
    .line 804
    .line 805
    const-string v0, "inline"

    .line 806
    .line 807
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 808
    .line 809
    .line 810
    move-result-object v1

    .line 811
    invoke-virtual {v10, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 812
    .line 813
    .line 814
    if-eqz v9, :cond_17

    .line 815
    .line 816
    move-object v0, v8

    .line 817
    goto :goto_11

    .line 818
    :cond_17
    const/4 v11, 0x0

    .line 819
    new-array v0, v11, [B

    .line 820
    .line 821
    :goto_11
    const-string v1, "payload"

    .line 822
    .line 823
    invoke-virtual {v10, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 824
    .line 825
    .line 826
    const-string v0, "events"

    .line 827
    .line 828
    const/4 v1, 0x0

    .line 829
    invoke-virtual {v2, v0, v1, v10}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 830
    .line 831
    .line 832
    move-result-wide v4

    .line 833
    const-string v0, "event_id"

    .line 834
    .line 835
    if-nez v9, :cond_18

    .line 836
    .line 837
    array-length v1, v8

    .line 838
    int-to-double v9, v1

    .line 839
    int-to-double v11, v7

    .line 840
    div-double/2addr v9, v11

    .line 841
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 842
    .line 843
    .line 844
    move-result-wide v9

    .line 845
    double-to-int v1, v9

    .line 846
    const/4 v12, 0x1

    .line 847
    :goto_12
    if-gt v12, v1, :cond_18

    .line 848
    .line 849
    add-int/lit8 v6, v12, -0x1

    .line 850
    .line 851
    mul-int v6, v6, v7

    .line 852
    .line 853
    mul-int v9, v12, v7

    .line 854
    .line 855
    array-length v10, v8

    .line 856
    invoke-static {v9, v10}, Ljava/lang/Math;->min(II)I

    .line 857
    .line 858
    .line 859
    move-result v9

    .line 860
    invoke-static {v8, v6, v9}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 861
    .line 862
    .line 863
    move-result-object v6

    .line 864
    new-instance v9, Landroid/content/ContentValues;

    .line 865
    .line 866
    invoke-direct {v9}, Landroid/content/ContentValues;-><init>()V

    .line 867
    .line 868
    .line 869
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 870
    .line 871
    .line 872
    move-result-object v10

    .line 873
    invoke-virtual {v9, v0, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 874
    .line 875
    .line 876
    const-string v10, "sequence_num"

    .line 877
    .line 878
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 879
    .line 880
    .line 881
    move-result-object v11

    .line 882
    invoke-virtual {v9, v10, v11}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 883
    .line 884
    .line 885
    invoke-virtual {v9, v3, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 886
    .line 887
    .line 888
    const-string v6, "event_payloads"

    .line 889
    .line 890
    const/4 v10, 0x0

    .line 891
    invoke-virtual {v2, v6, v10, v9}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 892
    .line 893
    .line 894
    add-int/lit8 v12, v12, 0x1

    .line 895
    .line 896
    goto :goto_12

    .line 897
    :cond_18
    iget-object v1, v13, Lׅ/fb;->Х:Ljava/util/Map;

    .line 898
    .line 899
    invoke-static {v1}, Lj$/util/DesugarCollections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 900
    .line 901
    .line 902
    move-result-object v1

    .line 903
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 904
    .line 905
    .line 906
    move-result-object v1

    .line 907
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 908
    .line 909
    .line 910
    move-result-object v1

    .line 911
    :goto_13
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 912
    .line 913
    .line 914
    move-result v3

    .line 915
    if-eqz v3, :cond_19

    .line 916
    .line 917
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 918
    .line 919
    .line 920
    move-result-object v3

    .line 921
    check-cast v3, Ljava/util/Map$Entry;

    .line 922
    .line 923
    new-instance v6, Landroid/content/ContentValues;

    .line 924
    .line 925
    invoke-direct {v6}, Landroid/content/ContentValues;-><init>()V

    .line 926
    .line 927
    .line 928
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 929
    .line 930
    .line 931
    move-result-object v7

    .line 932
    invoke-virtual {v6, v0, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 933
    .line 934
    .line 935
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 936
    .line 937
    .line 938
    move-result-object v7

    .line 939
    check-cast v7, Ljava/lang/String;

    .line 940
    .line 941
    const-string v8, "name"

    .line 942
    .line 943
    invoke-virtual {v6, v8, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 944
    .line 945
    .line 946
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 947
    .line 948
    .line 949
    move-result-object v3

    .line 950
    check-cast v3, Ljava/lang/String;

    .line 951
    .line 952
    const-string v7, "value"

    .line 953
    .line 954
    invoke-virtual {v6, v7, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 955
    .line 956
    .line 957
    const-string v3, "event_metadata"

    .line 958
    .line 959
    const/4 v8, 0x0

    .line 960
    invoke-virtual {v2, v3, v8, v6}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 961
    .line 962
    .line 963
    goto :goto_13

    .line 964
    :cond_19
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 965
    .line 966
    .line 967
    move-result-object v0

    .line 968
    :goto_14
    return-object v0

    .line 969
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public execute()Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/mt;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ot;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/mt;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/ob;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/mt;->A:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lׅ/fb;

    .line 12
    .line 13
    iget-object v3, v0, Lׅ/ot;->A:Lׅ/c20;

    .line 14
    .line 15
    check-cast v3, Lׅ/zl1;

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v4, v1, Lׅ/ob;->А:Lׅ/y81;

    .line 21
    .line 22
    iget-object v5, v2, Lׅ/fb;->В:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v6, v1, Lׅ/ob;->В:Ljava/lang/String;

    .line 25
    .line 26
    const-string v7, "SQLiteEventStore"

    .line 27
    .line 28
    invoke-static {v7}, Lׅ/lp1;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    const/4 v8, 0x3

    .line 33
    invoke-static {v7, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 34
    .line 35
    .line 36
    move-result v8

    .line 37
    if-eqz v8, :cond_0

    .line 38
    .line 39
    new-instance v8, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string v9, "Storing event with priority="

    .line 42
    .line 43
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v4, ", name="

    .line 50
    .line 51
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v4, " for destination "

    .line 58
    .line 59
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-static {v7, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    :cond_0
    new-instance v4, Lׅ/mt;

    .line 73
    .line 74
    const/4 v5, 0x1

    .line 75
    invoke-direct {v4, v3, v2, v1, v5}, Lׅ/mt;-><init>(Lׅ/zl1;Ljava/lang/Object;Lׅ/ob;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, v4}, Lׅ/zl1;->А(Lׅ/xl1;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Ljava/lang/Long;

    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    iget-object v0, v0, Lׅ/ot;->В:Lׅ/ft0;

    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    const/4 v3, 0x1

    .line 91
    invoke-virtual {v0, v1, v3, v2}, Lׅ/ft0;->w(Lׅ/ob;IZ)V

    .line 92
    .line 93
    .line 94
    const/4 v0, 0x0

    .line 95
    return-object v0
.end method
