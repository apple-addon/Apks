.class public final Lׅ/s40;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Z

.field public final B:Lׅ/sx1;

.field public final X:Ljava/lang/String;

.field public final x:Lׅ/gk1;

.field public final А:Z

.field public final В:Landroid/database/sqlite/SQLiteDatabase;

.field public final Х:J

.field public final х:Z


# direct methods
.method public constructor <init>(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sx1;ZZZJLjava/lang/String;Lׅ/gk1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/s40;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/s40;->B:Lׅ/sx1;

    .line 7
    .line 8
    iput-boolean p3, p0, Lׅ/s40;->А:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lׅ/s40;->A:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lׅ/s40;->х:Z

    .line 13
    .line 14
    iput-wide p6, p0, Lׅ/s40;->Х:J

    .line 15
    .line 16
    iput-object p8, p0, Lׅ/s40;->X:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p9, p0, Lׅ/s40;->x:Lׅ/gk1;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final В(Z)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "_id IN "

    .line 4
    .line 5
    const-string v3, ","

    .line 6
    .line 7
    iget-object v6, v1, Lׅ/s40;->x:Lׅ/gk1;

    .line 8
    .line 9
    iget-object v7, v1, Lׅ/s40;->B:Lׅ/sx1;

    .line 10
    .line 11
    const/16 v8, 0x28

    .line 12
    .line 13
    iget-boolean v9, v1, Lׅ/s40;->А:Z

    .line 14
    .line 15
    const/4 v10, 0x2

    .line 16
    iget-object v11, v1, Lׅ/s40;->X:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v12, 0x1

    .line 19
    const/4 v13, 0x0

    .line 20
    iget-wide v14, v1, Lׅ/s40;->Х:J

    .line 21
    .line 22
    iget-object v2, v1, Lׅ/s40;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 23
    .line 24
    if-nez p1, :cond_7

    .line 25
    .line 26
    if-eqz v11, :cond_0

    .line 27
    .line 28
    new-array v5, v10, [Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v17

    .line 34
    aput-object v17, v5, v13

    .line 35
    .line 36
    aput-object v11, v5, v12

    .line 37
    .line 38
    const-string v17, "SELECT _id, path FROM folders WHERE updated_at >= 0 AND updated_at < ? AND is_cue!=2 AND path LIKE ? ESCAPE \'\\\' COLLATE NOCASE"

    .line 39
    .line 40
    :goto_0
    move-object/from16 v10, v17

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    if-nez v9, :cond_1

    .line 44
    .line 45
    new-array v5, v12, [Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v17

    .line 51
    aput-object v17, v5, v13

    .line 52
    .line 53
    const-string v17, "SELECT _id, path FROM folders WHERE updated_at >= 0 AND updated_at < ? AND is_cue!=2 AND path NOT GLOB \'@*\'"

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    new-array v5, v12, [Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v17

    .line 62
    aput-object v17, v5, v13

    .line 63
    .line 64
    const-string v17, "SELECT _id, path FROM folders WHERE updated_at >= 0 AND updated_at < ? AND is_cue!=2"

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, v10, v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-eqz v5, :cond_6

    .line 77
    .line 78
    :try_start_0
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    :goto_2
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-eqz v10, :cond_5

    .line 86
    .line 87
    move/from16 v18, v9

    .line 88
    .line 89
    invoke-interface {v5, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 90
    .line 91
    .line 92
    move-result-wide v8

    .line 93
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v10

    .line 97
    if-eqz v10, :cond_2

    .line 98
    .line 99
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 100
    .line 101
    .line 102
    move-result v19

    .line 103
    if-nez v19, :cond_3

    .line 104
    .line 105
    :cond_2
    move-wide/from16 v20, v14

    .line 106
    .line 107
    const/16 v19, 0x0

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_3
    move-wide/from16 v20, v14

    .line 111
    .line 112
    const-wide/high16 v13, -0x8000000000000000L

    .line 113
    .line 114
    const/16 v19, 0x0

    .line 115
    .line 116
    invoke-virtual {v7, v10, v6, v13, v14}, Lׅ/sx1;->A(Ljava/lang/String;Lׅ/gk1;J)Z

    .line 117
    .line 118
    .line 119
    move-result v10

    .line 120
    if-eqz v10, :cond_4

    .line 121
    .line 122
    :goto_3
    move/from16 v9, v18

    .line 123
    .line 124
    move-wide/from16 v14, v20

    .line 125
    .line 126
    const/16 v8, 0x28

    .line 127
    .line 128
    const/4 v13, 0x0

    .line 129
    goto :goto_2

    .line 130
    :cond_4
    invoke-virtual {v4, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 134
    .line 135
    .line 136
    goto :goto_3

    .line 137
    :catchall_0
    move-exception v0

    .line 138
    move-object v2, v0

    .line 139
    goto :goto_4

    .line 140
    :cond_5
    move/from16 v18, v9

    .line 141
    .line 142
    move-wide/from16 v20, v14

    .line 143
    .line 144
    const/16 v19, 0x0

    .line 145
    .line 146
    invoke-interface {v5}, Ljava/io/Closeable;->close()V

    .line 147
    .line 148
    .line 149
    goto :goto_5

    .line 150
    :goto_4
    :try_start_1
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 151
    :catchall_1
    move-exception v0

    .line 152
    invoke-static {v5, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 153
    .line 154
    .line 155
    throw v0

    .line 156
    :cond_6
    move/from16 v18, v9

    .line 157
    .line 158
    move-wide/from16 v20, v14

    .line 159
    .line 160
    const/16 v19, 0x0

    .line 161
    .line 162
    :goto_5
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    if-le v5, v12, :cond_8

    .line 167
    .line 168
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    sub-int/2addr v5, v12

    .line 173
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 174
    .line 175
    .line 176
    const/16 v5, 0x29

    .line 177
    .line 178
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    new-instance v5, Ljava/lang/StringBuilder;

    .line 182
    .line 183
    const-string v8, "folder_id IN "

    .line 184
    .line 185
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    const-string v8, "folder_files"

    .line 196
    .line 197
    const/4 v9, 0x0

    .line 198
    invoke-virtual {v2, v8, v5, v9}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 199
    .line 200
    .line 201
    new-instance v5, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    const-string v5, "folders"

    .line 214
    .line 215
    invoke-virtual {v2, v5, v4, v9}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 216
    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_7
    move/from16 v18, v9

    .line 220
    .line 221
    move-wide/from16 v20, v14

    .line 222
    .line 223
    const/16 v19, 0x0

    .line 224
    .line 225
    :cond_8
    :goto_6
    if-eqz v11, :cond_9

    .line 226
    .line 227
    const/4 v4, 0x2

    .line 228
    new-array v5, v4, [Ljava/lang/String;

    .line 229
    .line 230
    invoke-static/range {v20 .. v21}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    aput-object v4, v5, v19

    .line 235
    .line 236
    aput-object v11, v5, v12

    .line 237
    .line 238
    const-string v4, "SELECT _id, playlists.playlist_path FROM playlists WHERE playlists.playlist_path IS NOT NULL AND updated_at < ? AND playlists.playlist_path LIKE ? ESCAPE \'\\\' COLLATE NOCASE"

    .line 239
    .line 240
    goto :goto_7

    .line 241
    :cond_9
    if-nez v18, :cond_a

    .line 242
    .line 243
    new-array v5, v12, [Ljava/lang/String;

    .line 244
    .line 245
    invoke-static/range {v20 .. v21}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    aput-object v4, v5, v19

    .line 250
    .line 251
    const-string v4, "SELECT _id, playlists.playlist_path FROM playlists WHERE playlists.playlist_path IS NOT NULL AND updated_at < ? AND playlists.playlist_path NOT GLOB \'@*\'"

    .line 252
    .line 253
    goto :goto_7

    .line 254
    :cond_a
    new-array v5, v12, [Ljava/lang/String;

    .line 255
    .line 256
    invoke-static/range {v20 .. v21}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v4

    .line 260
    aput-object v4, v5, v19

    .line 261
    .line 262
    const-string v4, "SELECT _id, playlists.playlist_path FROM playlists WHERE playlists.playlist_path IS NOT NULL AND updated_at < ?"

    .line 263
    .line 264
    :goto_7
    new-instance v8, Ljava/lang/StringBuilder;

    .line 265
    .line 266
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 267
    .line 268
    .line 269
    const/16 v10, 0x28

    .line 270
    .line 271
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2, v4, v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    const-string v5, " id="

    .line 279
    .line 280
    const-string v9, "FolderScannerDbOps"

    .line 281
    .line 282
    if-eqz v4, :cond_f

    .line 283
    .line 284
    :goto_8
    :try_start_2
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 285
    .line 286
    .line 287
    move-result v13

    .line 288
    if-eqz v13, :cond_e

    .line 289
    .line 290
    const/4 v13, 0x0

    .line 291
    invoke-interface {v4, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 292
    .line 293
    .line 294
    move-result-wide v14

    .line 295
    invoke-interface {v4, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v13

    .line 299
    if-eqz v13, :cond_b

    .line 300
    .line 301
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 302
    .line 303
    .line 304
    move-result v22

    .line 305
    if-nez v22, :cond_c

    .line 306
    .line 307
    :cond_b
    move-object/from16 v22, v11

    .line 308
    .line 309
    goto :goto_a

    .line 310
    :cond_c
    move-object/from16 v22, v11

    .line 311
    .line 312
    const-wide/high16 v10, -0x8000000000000000L

    .line 313
    .line 314
    invoke-virtual {v7, v13, v6, v10, v11}, Lׅ/sx1;->A(Ljava/lang/String;Lׅ/gk1;J)Z

    .line 315
    .line 316
    .line 317
    move-result v23

    .line 318
    if-eqz v23, :cond_d

    .line 319
    .line 320
    new-instance v10, Ljava/lang/StringBuilder;

    .line 321
    .line 322
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 323
    .line 324
    .line 325
    const-string v11, "playlist: got INACCESSIBLE path="

    .line 326
    .line 327
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v10, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v10

    .line 343
    invoke-static {v9, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 344
    .line 345
    .line 346
    :goto_9
    move-object/from16 v11, v22

    .line 347
    .line 348
    const/16 v19, 0x0

    .line 349
    .line 350
    goto :goto_8

    .line 351
    :catchall_2
    move-exception v0

    .line 352
    move-object v2, v0

    .line 353
    goto :goto_b

    .line 354
    :cond_d
    invoke-virtual {v8, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    goto :goto_9

    .line 361
    :goto_a
    new-instance v10, Ljava/lang/StringBuilder;

    .line 362
    .line 363
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 364
    .line 365
    .line 366
    const-string v11, "playlist: got empty path for id="

    .line 367
    .line 368
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    invoke-virtual {v10, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v10

    .line 378
    invoke-static {v9, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 379
    .line 380
    .line 381
    goto :goto_9

    .line 382
    :cond_e
    move-object/from16 v22, v11

    .line 383
    .line 384
    invoke-interface {v4}, Ljava/io/Closeable;->close()V

    .line 385
    .line 386
    .line 387
    goto :goto_c

    .line 388
    :goto_b
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 389
    :catchall_3
    move-exception v0

    .line 390
    invoke-static {v4, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 391
    .line 392
    .line 393
    throw v0

    .line 394
    :cond_f
    move-object/from16 v22, v11

    .line 395
    .line 396
    :goto_c
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->length()I

    .line 397
    .line 398
    .line 399
    move-result v4

    .line 400
    if-le v4, v12, :cond_10

    .line 401
    .line 402
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->length()I

    .line 403
    .line 404
    .line 405
    move-result v4

    .line 406
    sub-int/2addr v4, v12

    .line 407
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 408
    .line 409
    .line 410
    const/16 v4, 0x29

    .line 411
    .line 412
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    new-instance v4, Ljava/lang/StringBuilder;

    .line 416
    .line 417
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v4

    .line 427
    const-string v8, "playlists"

    .line 428
    .line 429
    const/4 v10, 0x0

    .line 430
    invoke-virtual {v2, v8, v4, v10}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 431
    .line 432
    .line 433
    :cond_10
    iget-boolean v4, v1, Lׅ/s40;->A:Z

    .line 434
    .line 435
    if-eqz v4, :cond_14

    .line 436
    .line 437
    if-eqz v22, :cond_11

    .line 438
    .line 439
    new-array v4, v12, [Ljava/lang/String;

    .line 440
    .line 441
    const/16 v19, 0x0

    .line 442
    .line 443
    aput-object v22, v4, v19

    .line 444
    .line 445
    const-string v8, "UPDATE playlists SET mtime=0 WHERE playlist_path IS NOT NULL AND playlists.playlist_path LIKE ? ESCAPE \'\\\' COLLATE NOCASE"

    .line 446
    .line 447
    goto :goto_e

    .line 448
    :cond_11
    if-nez v18, :cond_12

    .line 449
    .line 450
    const-string v8, "UPDATE playlists SET mtime=0 WHERE playlist_path IS NOT NULL AND playlists.playlist_path NOT GLOB \'@*\'"

    .line 451
    .line 452
    :goto_d
    const/4 v4, 0x0

    .line 453
    goto :goto_e

    .line 454
    :cond_12
    const-string v8, "UPDATE playlists SET mtime=0 WHERE playlist_path IS NOT NULL"

    .line 455
    .line 456
    goto :goto_d

    .line 457
    :goto_e
    if-nez v4, :cond_13

    .line 458
    .line 459
    invoke-virtual {v2, v8}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    goto :goto_f

    .line 463
    :cond_13
    invoke-virtual {v2, v8, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    :cond_14
    :goto_f
    if-eqz v22, :cond_15

    .line 467
    .line 468
    const/4 v4, 0x2

    .line 469
    new-array v4, v4, [Ljava/lang/String;

    .line 470
    .line 471
    invoke-static/range {v20 .. v21}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v8

    .line 475
    const/16 v19, 0x0

    .line 476
    .line 477
    aput-object v8, v4, v19

    .line 478
    .line 479
    aput-object v22, v4, v12

    .line 480
    .line 481
    const-string v8, "SELECT _id, lrc_files.folder_path FROM lrc_files WHERE updated_at < ? AND lrc_files.folder_path LIKE ? ESCAPE \'\\\' COLLATE NOCASE"

    .line 482
    .line 483
    goto :goto_10

    .line 484
    :cond_15
    const/16 v19, 0x0

    .line 485
    .line 486
    if-nez v18, :cond_16

    .line 487
    .line 488
    new-array v4, v12, [Ljava/lang/String;

    .line 489
    .line 490
    invoke-static/range {v20 .. v21}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v8

    .line 494
    aput-object v8, v4, v19

    .line 495
    .line 496
    const-string v8, "SELECT _id, lrc_files.folder_path FROM lrc_files WHERE updated_at < ? AND lrc_files.folder_path NOT GLOB \'@*\'"

    .line 497
    .line 498
    goto :goto_10

    .line 499
    :cond_16
    new-array v4, v12, [Ljava/lang/String;

    .line 500
    .line 501
    invoke-static/range {v20 .. v21}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v8

    .line 505
    aput-object v8, v4, v19

    .line 506
    .line 507
    const-string v8, "SELECT _id, lrc_files.folder_path FROM lrc_files WHERE updated_at < ?"

    .line 508
    .line 509
    :goto_10
    new-instance v10, Ljava/lang/StringBuilder;

    .line 510
    .line 511
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 512
    .line 513
    .line 514
    const/16 v11, 0x28

    .line 515
    .line 516
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 517
    .line 518
    .line 519
    invoke-virtual {v2, v8, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 520
    .line 521
    .line 522
    move-result-object v4

    .line 523
    if-eqz v4, :cond_1b

    .line 524
    .line 525
    :goto_11
    :try_start_4
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 526
    .line 527
    .line 528
    move-result v8

    .line 529
    if-eqz v8, :cond_1a

    .line 530
    .line 531
    const/4 v13, 0x0

    .line 532
    invoke-interface {v4, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 533
    .line 534
    .line 535
    move-result-wide v14

    .line 536
    invoke-interface {v4, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v8

    .line 540
    if-eqz v8, :cond_19

    .line 541
    .line 542
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 543
    .line 544
    .line 545
    move-result v11

    .line 546
    if-nez v11, :cond_17

    .line 547
    .line 548
    goto :goto_13

    .line 549
    :cond_17
    const-wide/high16 v12, -0x8000000000000000L

    .line 550
    .line 551
    invoke-virtual {v7, v8, v6, v12, v13}, Lׅ/sx1;->A(Ljava/lang/String;Lׅ/gk1;J)Z

    .line 552
    .line 553
    .line 554
    move-result v16

    .line 555
    if-eqz v16, :cond_18

    .line 556
    .line 557
    new-instance v11, Ljava/lang/StringBuilder;

    .line 558
    .line 559
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 560
    .line 561
    .line 562
    const-string v12, "deleteLrcFiles got INACCESSIBLE path="

    .line 563
    .line 564
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 565
    .line 566
    .line 567
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 568
    .line 569
    .line 570
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 571
    .line 572
    .line 573
    invoke-virtual {v11, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 574
    .line 575
    .line 576
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v8

    .line 580
    invoke-static {v9, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 581
    .line 582
    .line 583
    :goto_12
    const/4 v12, 0x1

    .line 584
    goto :goto_11

    .line 585
    :catchall_4
    move-exception v0

    .line 586
    move-object v2, v0

    .line 587
    goto :goto_14

    .line 588
    :cond_18
    invoke-virtual {v10, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 589
    .line 590
    .line 591
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 592
    .line 593
    .line 594
    goto :goto_12

    .line 595
    :cond_19
    :goto_13
    new-instance v8, Ljava/lang/StringBuilder;

    .line 596
    .line 597
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 598
    .line 599
    .line 600
    const-string v11, "deleteLrcFiles got empty path for id="

    .line 601
    .line 602
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 603
    .line 604
    .line 605
    invoke-virtual {v8, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 606
    .line 607
    .line 608
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v8

    .line 612
    invoke-static {v9, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 613
    .line 614
    .line 615
    goto :goto_12

    .line 616
    :cond_1a
    invoke-interface {v4}, Ljava/io/Closeable;->close()V

    .line 617
    .line 618
    .line 619
    goto :goto_15

    .line 620
    :goto_14
    :try_start_5
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 621
    :catchall_5
    move-exception v0

    .line 622
    invoke-static {v4, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 623
    .line 624
    .line 625
    throw v0

    .line 626
    :cond_1b
    :goto_15
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->length()I

    .line 627
    .line 628
    .line 629
    move-result v3

    .line 630
    const/4 v11, 0x1

    .line 631
    if-le v3, v11, :cond_1c

    .line 632
    .line 633
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->length()I

    .line 634
    .line 635
    .line 636
    move-result v3

    .line 637
    sub-int/2addr v3, v11

    .line 638
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 639
    .line 640
    .line 641
    const/16 v4, 0x29

    .line 642
    .line 643
    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 644
    .line 645
    .line 646
    new-instance v3, Ljava/lang/StringBuilder;

    .line 647
    .line 648
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 649
    .line 650
    .line 651
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 652
    .line 653
    .line 654
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object v0

    .line 658
    const-string v3, "lrc_files"

    .line 659
    .line 660
    const/4 v10, 0x0

    .line 661
    invoke-virtual {v2, v3, v0, v10}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 662
    .line 663
    .line 664
    goto :goto_16

    .line 665
    :cond_1c
    const/4 v10, 0x0

    .line 666
    :goto_16
    iget-boolean v0, v1, Lׅ/s40;->х:Z

    .line 667
    .line 668
    if-nez v0, :cond_1d

    .line 669
    .line 670
    const-string v0, "UPDATE folder_files SET cue_folder_id=NULL WHERE cue_folder_id IS NOT NULL"

    .line 671
    .line 672
    invoke-static {v2, v9, v0, v10}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 673
    .line 674
    .line 675
    const-string v0, "cue_parse_states"

    .line 676
    .line 677
    invoke-virtual {v2, v0, v10, v10}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 678
    .line 679
    .line 680
    :cond_1d
    return-void
.end method
