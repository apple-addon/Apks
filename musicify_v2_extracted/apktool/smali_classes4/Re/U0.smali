.class public final synthetic LRe/U0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/V0;

.field public synthetic b:LRe/k4;

.field public synthetic c:LRe/g;


# virtual methods
.method public final run()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LRe/U0;->a:LRe/V0;

    .line 4
    .line 5
    iget-object v2, v1, LRe/V0;->f:LRe/c4;

    .line 6
    .line 7
    invoke-virtual {v2}, LRe/c4;->i0()V

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, LRe/U0;->b:LRe/k4;

    .line 11
    .line 12
    iget-object v2, v2, LRe/k4;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v1, LRe/V0;->f:LRe/c4;

    .line 18
    .line 19
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    sget-object v4, LRe/I;->O0:LRe/S;

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    invoke-virtual {v3, v5, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    goto/16 :goto_8

    .line 33
    .line 34
    :cond_0
    invoke-static {v1}, LF9/k;->f(LRe/c4;)V

    .line 35
    .line 36
    .line 37
    iget-object v6, v1, LRe/c4;->c:LRe/o;

    .line 38
    .line 39
    invoke-static {v6}, LRe/c4;->t(LRe/Y3;)V

    .line 40
    .line 41
    .line 42
    iget-object v3, v0, LRe/U0;->c:LRe/g;

    .line 43
    .line 44
    iget-wide v8, v3, LRe/g;->a:J

    .line 45
    .line 46
    iget-object v0, v6, LRe/u1;->a:LRe/R0;

    .line 47
    .line 48
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 49
    .line 50
    invoke-virtual {v0, v5, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const/4 v4, 0x1

    .line 55
    if-nez v0, :cond_2

    .line 56
    .line 57
    :goto_0
    move/from16 p0, v4

    .line 58
    .line 59
    :cond_1
    :goto_1
    move-object v0, v5

    .line 60
    goto/16 :goto_5

    .line 61
    .line 62
    :cond_2
    invoke-virtual {v6}, LRe/u1;->g()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6}, LRe/Y3;->m()V

    .line 66
    .line 67
    .line 68
    :try_start_0
    invoke-virtual {v6}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 69
    .line 70
    .line 71
    move-result-object v10

    .line 72
    const-string v11, "upload_queue"

    .line 73
    .line 74
    const-string v12, "rowId"

    .line 75
    .line 76
    const-string v13, "app_id"

    .line 77
    .line 78
    const-string v14, "measurement_batch"

    .line 79
    .line 80
    const-string v15, "upload_uri"

    .line 81
    .line 82
    const-string v16, "upload_headers"

    .line 83
    .line 84
    const-string v17, "upload_type"

    .line 85
    .line 86
    const-string v18, "retry_count"

    .line 87
    .line 88
    const-string v19, "creation_timestamp"

    .line 89
    .line 90
    const-string v20, "associated_row_id"

    .line 91
    .line 92
    const-string v21, "last_upload_timestamp"

    .line 93
    .line 94
    filled-new-array/range {v12 .. v21}, [Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v12

    .line 98
    const-string v13, "rowId=?"

    .line 99
    .line 100
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    filled-new-array {v0}, [Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v14

    .line 108
    const-string v18, "1"

    .line 109
    .line 110
    const/16 v16, 0x0

    .line 111
    .line 112
    const/16 v17, 0x0

    .line 113
    .line 114
    const/4 v15, 0x0

    .line 115
    invoke-virtual/range {v10 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 116
    .line 117
    .line 118
    move-result-object v7
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 119
    :try_start_1
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    .line 120
    .line 121
    .line 122
    move-result v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 123
    if-nez v0, :cond_3

    .line 124
    .line 125
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_3
    :try_start_2
    invoke-interface {v7, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    const/4 v10, 0x2

    .line 137
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    const/4 v11, 0x3

    .line 142
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v11

    .line 146
    const/4 v12, 0x4

    .line 147
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v12

    .line 151
    const/4 v13, 0x5

    .line 152
    invoke-interface {v7, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 153
    .line 154
    .line 155
    move-result v13

    .line 156
    const/4 v14, 0x6

    .line 157
    invoke-interface {v7, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 158
    .line 159
    .line 160
    move-result v14

    .line 161
    const/4 v15, 0x7

    .line 162
    invoke-interface {v7, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 163
    .line 164
    .line 165
    const/16 v15, 0x8

    .line 166
    .line 167
    invoke-interface {v7, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 168
    .line 169
    .line 170
    move-result-wide v15
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 171
    move/from16 p0, v4

    .line 172
    .line 173
    const/16 v4, 0x9

    .line 174
    .line 175
    :try_start_3
    invoke-interface {v7, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 176
    .line 177
    .line 178
    move-result-wide v17
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 179
    move-object v4, v7

    .line 180
    move-object v7, v0

    .line 181
    :try_start_4
    invoke-virtual/range {v6 .. v18}, LRe/o;->x(Ljava/lang/String;J[BLjava/lang/String;Ljava/lang/String;IIJJ)LRe/h4;

    .line 182
    .line 183
    .line 184
    move-result-object v0
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 185
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 186
    .line 187
    .line 188
    goto :goto_5

    .line 189
    :catchall_0
    move-exception v0

    .line 190
    :goto_2
    move-object v5, v4

    .line 191
    goto/16 :goto_9

    .line 192
    .line 193
    :catch_0
    move-exception v0

    .line 194
    move-object v7, v4

    .line 195
    goto :goto_4

    .line 196
    :catchall_1
    move-exception v0

    .line 197
    move-object v4, v7

    .line 198
    goto :goto_2

    .line 199
    :catch_1
    move-exception v0

    .line 200
    :goto_3
    move-object v4, v7

    .line 201
    goto :goto_4

    .line 202
    :catch_2
    move-exception v0

    .line 203
    move/from16 p0, v4

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :catchall_2
    move-exception v0

    .line 207
    goto/16 :goto_9

    .line 208
    .line 209
    :catch_3
    move-exception v0

    .line 210
    move/from16 p0, v4

    .line 211
    .line 212
    move-object v7, v5

    .line 213
    :goto_4
    :try_start_5
    invoke-virtual {v6}, LRe/u1;->j()LRe/m0;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 218
    .line 219
    const-string v6, "Error to querying MeasurementBatch from upload_queue. rowId"

    .line 220
    .line 221
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 222
    .line 223
    .line 224
    move-result-object v8

    .line 225
    invoke-virtual {v4, v6, v8, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 226
    .line 227
    .line 228
    if-eqz v7, :cond_1

    .line 229
    .line 230
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 231
    .line 232
    .line 233
    goto/16 :goto_1

    .line 234
    .line 235
    :goto_5
    iget-wide v6, v3, LRe/g;->a:J

    .line 236
    .line 237
    if-nez v0, :cond_4

    .line 238
    .line 239
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 248
    .line 249
    const-string v3, "[sgtm] Queued batch doesn\'t exist. appId, rowId"

    .line 250
    .line 251
    invoke-virtual {v0, v3, v2, v1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    goto/16 :goto_8

    .line 255
    .line 256
    :cond_4
    sget-object v4, LRe/C2;->zzb:LRe/C2;

    .line 257
    .line 258
    invoke-virtual {v4}, LRe/C2;->a()I

    .line 259
    .line 260
    .line 261
    move-result v4

    .line 262
    iget-object v8, v1, LRe/c4;->g0:Ljava/util/HashMap;

    .line 263
    .line 264
    iget-object v0, v0, LRe/h4;->c:Ljava/lang/String;

    .line 265
    .line 266
    iget v9, v3, LRe/g;->b:I

    .line 267
    .line 268
    if-ne v9, v4, :cond_7

    .line 269
    .line 270
    invoke-virtual {v8, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v4

    .line 274
    if-eqz v4, :cond_5

    .line 275
    .line 276
    invoke-virtual {v8, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    :cond_5
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 280
    .line 281
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 282
    .line 283
    .line 284
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 285
    .line 286
    .line 287
    move-result-object v4

    .line 288
    invoke-virtual {v0, v4}, LRe/o;->H(Ljava/lang/Long;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 300
    .line 301
    const-string v6, "[sgtm] queued batch deleted after successful client upload. appId, rowId"

    .line 302
    .line 303
    invoke-virtual {v0, v6, v2, v4}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    iget-wide v3, v3, LRe/g;->c:J

    .line 307
    .line 308
    const-wide/16 v6, 0x0

    .line 309
    .line 310
    cmp-long v0, v3, v6

    .line 311
    .line 312
    if-lez v0, :cond_a

    .line 313
    .line 314
    iget-object v6, v1, LRe/c4;->c:LRe/o;

    .line 315
    .line 316
    invoke-static {v6}, LRe/c4;->t(LRe/Y3;)V

    .line 317
    .line 318
    .line 319
    iget-object v0, v6, LRe/u1;->a:LRe/R0;

    .line 320
    .line 321
    iget-object v7, v0, LRe/R0;->g:LRe/j;

    .line 322
    .line 323
    sget-object v8, LRe/I;->O0:LRe/S;

    .line 324
    .line 325
    invoke-virtual {v7, v5, v8}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    if-eqz v5, :cond_6

    .line 330
    .line 331
    invoke-virtual {v6}, LRe/u1;->g()V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v6}, LRe/Y3;->m()V

    .line 335
    .line 336
    .line 337
    new-instance v5, Landroid/content/ContentValues;

    .line 338
    .line 339
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 340
    .line 341
    .line 342
    sget-object v7, LRe/B2;->zzb:LRe/B2;

    .line 343
    .line 344
    invoke-virtual {v7}, LRe/B2;->a()I

    .line 345
    .line 346
    .line 347
    move-result v7

    .line 348
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 349
    .line 350
    .line 351
    move-result-object v7

    .line 352
    const-string v8, "upload_type"

    .line 353
    .line 354
    invoke-virtual {v5, v8, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 355
    .line 356
    .line 357
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 358
    .line 359
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 360
    .line 361
    .line 362
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 363
    .line 364
    .line 365
    move-result-wide v7

    .line 366
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    const-string v7, "creation_timestamp"

    .line 371
    .line 372
    invoke-virtual {v5, v7, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 373
    .line 374
    .line 375
    :try_start_6
    invoke-virtual {v6}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    const-string v7, "upload_queue"

    .line 380
    .line 381
    const-string v8, "rowid=? AND app_id=? AND upload_type=?"

    .line 382
    .line 383
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v9

    .line 387
    sget-object v10, LRe/B2;->zze:LRe/B2;

    .line 388
    .line 389
    invoke-virtual {v10}, LRe/B2;->a()I

    .line 390
    .line 391
    .line 392
    move-result v10

    .line 393
    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v10

    .line 397
    filled-new-array {v9, v2, v10}, [Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v9

    .line 401
    invoke-virtual {v0, v7, v5, v8, v9}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 402
    .line 403
    .line 404
    move-result v0

    .line 405
    int-to-long v7, v0

    .line 406
    const-wide/16 v9, 0x1

    .line 407
    .line 408
    cmp-long v0, v7, v9

    .line 409
    .line 410
    if-eqz v0, :cond_6

    .line 411
    .line 412
    invoke-virtual {v6}, LRe/u1;->j()LRe/m0;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 417
    .line 418
    const-string v5, "Google Signal pending batch not updated. appId, rowId"

    .line 419
    .line 420
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 421
    .line 422
    .line 423
    move-result-object v7

    .line 424
    invoke-virtual {v0, v5, v2, v7}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_4

    .line 425
    .line 426
    .line 427
    goto :goto_6

    .line 428
    :catch_4
    move-exception v0

    .line 429
    invoke-virtual {v6}, LRe/u1;->j()LRe/m0;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 434
    .line 435
    .line 436
    move-result-object v3

    .line 437
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 438
    .line 439
    const-string v4, "Failed to update google Signal pending batch. appid, rowId"

    .line 440
    .line 441
    invoke-virtual {v1, v4, v2, v3, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    throw v0

    .line 445
    :cond_6
    :goto_6
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 450
    .line 451
    .line 452
    move-result-object v3

    .line 453
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 454
    .line 455
    const-string v4, "[sgtm] queued Google Signal batch updated. appId, signalRowId"

    .line 456
    .line 457
    invoke-virtual {v0, v4, v2, v3}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v1, v2}, LRe/c4;->Z(Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    goto :goto_8

    .line 464
    :cond_7
    sget-object v3, LRe/C2;->zzd:LRe/C2;

    .line 465
    .line 466
    invoke-virtual {v3}, LRe/C2;->a()I

    .line 467
    .line 468
    .line 469
    move-result v3

    .line 470
    if-ne v9, v3, :cond_9

    .line 471
    .line 472
    invoke-virtual {v8, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    check-cast v3, LRe/c4$c;

    .line 477
    .line 478
    if-nez v3, :cond_8

    .line 479
    .line 480
    new-instance v3, LRe/c4$c;

    .line 481
    .line 482
    invoke-direct {v3, v1}, LRe/c4$c;-><init>(LRe/c4;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v8, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    goto :goto_7

    .line 489
    :cond_8
    iget v4, v3, LRe/c4$c;->b:I

    .line 490
    .line 491
    add-int/lit8 v4, v4, 0x1

    .line 492
    .line 493
    iput v4, v3, LRe/c4$c;->b:I

    .line 494
    .line 495
    invoke-virtual {v3}, LRe/c4$c;->a()J

    .line 496
    .line 497
    .line 498
    move-result-wide v4

    .line 499
    iput-wide v4, v3, LRe/c4$c;->c:J

    .line 500
    .line 501
    :goto_7
    iget-wide v3, v3, LRe/c4$c;->c:J

    .line 502
    .line 503
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 504
    .line 505
    .line 506
    move-result-object v5

    .line 507
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 508
    .line 509
    .line 510
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 511
    .line 512
    .line 513
    move-result-wide v8

    .line 514
    sub-long/2addr v3, v8

    .line 515
    const-wide/16 v8, 0x3e8

    .line 516
    .line 517
    div-long/2addr v3, v8

    .line 518
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 519
    .line 520
    .line 521
    move-result-object v5

    .line 522
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 523
    .line 524
    .line 525
    move-result-object v3

    .line 526
    iget-object v4, v5, LRe/m0;->H:LRe/o0;

    .line 527
    .line 528
    const-string v5, "[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds"

    .line 529
    .line 530
    invoke-virtual {v4, v5, v2, v0, v3}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 531
    .line 532
    .line 533
    :cond_9
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 534
    .line 535
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 536
    .line 537
    .line 538
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 539
    .line 540
    .line 541
    move-result-object v3

    .line 542
    invoke-virtual {v0, v3}, LRe/o;->b0(Ljava/lang/Long;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 550
    .line 551
    .line 552
    move-result-object v1

    .line 553
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 554
    .line 555
    const-string v3, "[sgtm] increased batch retry count after failed client upload. appId, rowId"

    .line 556
    .line 557
    invoke-virtual {v0, v3, v2, v1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 558
    .line 559
    .line 560
    :cond_a
    :goto_8
    return-void

    .line 561
    :catchall_3
    move-exception v0

    .line 562
    move-object v5, v7

    .line 563
    :goto_9
    if-eqz v5, :cond_b

    .line 564
    .line 565
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 566
    .line 567
    .line 568
    :cond_b
    throw v0
.end method
