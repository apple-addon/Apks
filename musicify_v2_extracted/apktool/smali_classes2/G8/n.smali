.class public final synthetic LG8/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:LG8/x;

.field public final synthetic b:LC8/c;


# direct methods
.method public synthetic constructor <init>(LG8/x;LC8/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG8/n;->a:LG8/x;

    .line 5
    .line 6
    iput-object p2, p0, LG8/n;->b:LC8/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LG8/n;->a:LG8/x;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_12

    .line 14
    .line 15
    iget-object v0, v0, LG8/n;->b:LC8/c;

    .line 16
    .line 17
    iget-object v2, v0, LC8/c;->a:LC8/c$a;

    .line 18
    .line 19
    sget-object v3, LG8/x$a;->a:[I

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    aget v2, v3, v2

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    const-string v4, ""

    .line 29
    .line 30
    const-string v5, " WHERE persistent_id = "

    .line 31
    .line 32
    const-string v6, "UPDATE downloadable_item SET download_state = "

    .line 33
    .line 34
    const/4 v7, 0x0

    .line 35
    iget-object v8, v0, LC8/c;->a:LC8/c$a;

    .line 36
    .line 37
    iget-object v13, v0, LC8/c;->b:LH8/b;

    .line 38
    .line 39
    packed-switch v2, :pswitch_data_0

    .line 40
    .line 41
    .line 42
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    goto/16 :goto_b

    .line 46
    .line 47
    :pswitch_0
    if-eqz v13, :cond_0

    .line 48
    .line 49
    iget-wide v7, v13, LH8/b;->a:J

    .line 50
    .line 51
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    :cond_0
    if-eqz v7, :cond_13

    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sget-object v2, LG8/A;->IDLE:LG8/A;

    .line 62
    .line 63
    invoke-virtual {v2}, LG8/A;->a()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    new-instance v4, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v1, v0, v3}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1}, LG8/x;->r()V

    .line 96
    .line 97
    .line 98
    goto/16 :goto_b

    .line 99
    .line 100
    :pswitch_1
    if-eqz v13, :cond_1

    .line 101
    .line 102
    iget-wide v7, v13, LH8/b;->a:J

    .line 103
    .line 104
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    :cond_1
    if-eqz v7, :cond_13

    .line 109
    .line 110
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    sget-object v2, LG8/A;->PAUSED:LG8/A;

    .line 115
    .line 116
    invoke-virtual {v2}, LG8/A;->a()I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    new-instance v4, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v1, v0, v3}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 146
    .line 147
    .line 148
    new-instance v9, LC8/h;

    .line 149
    .line 150
    sget-object v10, LC8/h$a;->ON_ITEM_PAUSED:LC8/h$a;

    .line 151
    .line 152
    const/4 v12, 0x0

    .line 153
    const/4 v14, 0x6

    .line 154
    const/4 v11, 0x0

    .line 155
    invoke-direct/range {v9 .. v14}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 156
    .line 157
    .line 158
    iget-object v0, v1, LG8/x;->a:LXh/b;

    .line 159
    .line 160
    invoke-virtual {v0, v9}, LXh/b;->c(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    goto/16 :goto_b

    .line 164
    .line 165
    :pswitch_2
    if-eqz v13, :cond_2

    .line 166
    .line 167
    iget v0, v13, LH8/b;->x:I

    .line 168
    .line 169
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    :cond_2
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    add-int/lit8 v0, v0, 0x1

    .line 181
    .line 182
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    sget-object v4, LG8/A;->IDLE:LG8/A;

    .line 187
    .line 188
    invoke-virtual {v4}, LG8/A;->a()I

    .line 189
    .line 190
    .line 191
    move-result v4

    .line 192
    iget-wide v5, v13, LH8/b;->a:J

    .line 193
    .line 194
    const-string v7, "UPDATE downloadable_item SET retry_count ="

    .line 195
    .line 196
    const-string v8, ",download_progress = 0, download_state = "

    .line 197
    .line 198
    const-string v9, ", file_size = 0 WHERE persistent_id = "

    .line 199
    .line 200
    invoke-static {v7, v0, v8, v4, v9}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    invoke-virtual {v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    invoke-virtual {v1, v2, v3}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    if-eqz v2, :cond_13

    .line 223
    .line 224
    invoke-virtual {v1}, LG8/x;->r()V

    .line 225
    .line 226
    .line 227
    const/4 v2, 0x3

    .line 228
    if-lt v0, v2, :cond_13

    .line 229
    .line 230
    invoke-virtual {v1, v13}, LG8/x;->o(LH8/b;)V

    .line 231
    .line 232
    .line 233
    goto/16 :goto_b

    .line 234
    .line 235
    :pswitch_3
    instance-of v2, v0, LC8/a;

    .line 236
    .line 237
    if-eqz v2, :cond_3

    .line 238
    .line 239
    move-object v3, v0

    .line 240
    check-cast v3, LC8/a;

    .line 241
    .line 242
    goto :goto_0

    .line 243
    :cond_3
    move-object v3, v7

    .line 244
    :goto_0
    if-eqz v3, :cond_4

    .line 245
    .line 246
    iget-object v3, v3, LC8/a;->c:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 247
    .line 248
    goto :goto_1

    .line 249
    :cond_4
    move-object v3, v7

    .line 250
    :goto_1
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    if-eqz v13, :cond_5

    .line 261
    .line 262
    iget-wide v5, v13, LH8/b;->a:J

    .line 263
    .line 264
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 265
    .line 266
    .line 267
    move-result-object v5

    .line 268
    goto :goto_2

    .line 269
    :cond_5
    move-object v5, v7

    .line 270
    :goto_2
    new-instance v6, Ljava/lang/StringBuilder;

    .line 271
    .line 272
    const-string v8, "DELETE FROM  downloadable_item WHERE persistent_id = "

    .line 273
    .line 274
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    invoke-virtual {v3, v5}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    const-wide/16 v5, 0x0

    .line 288
    .line 289
    if-eqz v13, :cond_6

    .line 290
    .line 291
    iget-wide v8, v13, LH8/b;->a:J

    .line 292
    .line 293
    goto :goto_3

    .line 294
    :cond_6
    move-wide v8, v5

    .line 295
    :goto_3
    cmp-long v3, v8, v5

    .line 296
    .line 297
    if-eqz v3, :cond_13

    .line 298
    .line 299
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 300
    .line 301
    sget-object v10, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 302
    .line 303
    new-instance v15, LM6/d;

    .line 304
    .line 305
    invoke-direct {v15, v3, v10, v8, v9}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 306
    .line 307
    .line 308
    if-eqz v13, :cond_7

    .line 309
    .line 310
    invoke-virtual {v13}, Lcom/apple/android/music/model/BasePlaybackItem;->getFileSize()J

    .line 311
    .line 312
    .line 313
    move-result-wide v8

    .line 314
    move-wide/from16 v17, v8

    .line 315
    .line 316
    goto :goto_4

    .line 317
    :cond_7
    move-wide/from16 v17, v5

    .line 318
    .line 319
    :goto_4
    if-eqz v13, :cond_9

    .line 320
    .line 321
    iget-object v3, v13, LH8/b;->y:Ljava/lang/String;

    .line 322
    .line 323
    if-nez v3, :cond_8

    .line 324
    .line 325
    goto :goto_5

    .line 326
    :cond_8
    move-object/from16 v16, v3

    .line 327
    .line 328
    goto :goto_6

    .line 329
    :cond_9
    :goto_5
    move-object/from16 v16, v4

    .line 330
    .line 331
    :goto_6
    if-eqz v13, :cond_a

    .line 332
    .line 333
    iget-wide v5, v13, LH8/b;->g:J

    .line 334
    .line 335
    :cond_a
    move-wide/from16 v19, v5

    .line 336
    .line 337
    if-eqz v2, :cond_b

    .line 338
    .line 339
    move-object v2, v0

    .line 340
    check-cast v2, LC8/a;

    .line 341
    .line 342
    goto :goto_7

    .line 343
    :cond_b
    move-object v2, v7

    .line 344
    :goto_7
    if-eqz v2, :cond_c

    .line 345
    .line 346
    iget-object v7, v2, LC8/a;->c:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 347
    .line 348
    :cond_c
    if-nez v7, :cond_d

    .line 349
    .line 350
    const/4 v2, -0x1

    .line 351
    goto :goto_8

    .line 352
    :cond_d
    sget-object v2, LJ8/a;->a:[I

    .line 353
    .line 354
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    aget v2, v2, v3

    .line 359
    .line 360
    :goto_8
    packed-switch v2, :pswitch_data_1

    .line 361
    .line 362
    .line 363
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    .line 364
    .line 365
    :goto_9
    move-object/from16 v21, v2

    .line 366
    .line 367
    goto :goto_a

    .line 368
    :pswitch_4
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    .line 369
    .line 370
    goto :goto_9

    .line 371
    :pswitch_5
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->Surround:Lcom/apple/android/music/model/AudioCapability;

    .line 372
    .line 373
    goto :goto_9

    .line 374
    :pswitch_6
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->DolbyAtmos:Lcom/apple/android/music/model/AudioCapability;

    .line 375
    .line 376
    goto :goto_9

    .line 377
    :pswitch_7
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->HiResLossless:Lcom/apple/android/music/model/AudioCapability;

    .line 378
    .line 379
    goto :goto_9

    .line 380
    :pswitch_8
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->Lossless:Lcom/apple/android/music/model/AudioCapability;

    .line 381
    .line 382
    goto :goto_9

    .line 383
    :pswitch_9
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->StereoLossy:Lcom/apple/android/music/model/AudioCapability;

    .line 384
    .line 385
    goto :goto_9

    .line 386
    :goto_a
    invoke-virtual {v15}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    .line 391
    .line 392
    .line 393
    move-result v3

    .line 394
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    if-eqz v2, :cond_13

    .line 405
    .line 406
    new-instance v14, LM6/a;

    .line 407
    .line 408
    const/16 v22, 0x0

    .line 409
    .line 410
    const-wide/16 v23, 0x0

    .line 411
    .line 412
    const/16 v25, 0x60

    .line 413
    .line 414
    invoke-direct/range {v14 .. v25}, LM6/a;-><init>(LM6/d;Ljava/lang/String;JJLcom/apple/android/music/model/AudioCapability;LM6/b;JI)V

    .line 415
    .line 416
    .line 417
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 418
    .line 419
    invoke-virtual {v2, v14}, Lcom/apple/android/medialibrary/library/a;->s0(LM6/a;)Lzh/m;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    new-instance v3, LG8/x$d;

    .line 424
    .line 425
    invoke-direct {v3, v1, v0}, LG8/x$d;-><init>(LG8/x;LC8/c;)V

    .line 426
    .line 427
    .line 428
    new-instance v0, LHh/d;

    .line 429
    .line 430
    invoke-direct {v0, v3}, LHh/d;-><init>(LG8/x$d;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v2, v0}, Lzh/m;->b(Lzh/o;)V

    .line 434
    .line 435
    .line 436
    goto/16 :goto_b

    .line 437
    .line 438
    :pswitch_a
    check-cast v0, LC8/g;

    .line 439
    .line 440
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 444
    .line 445
    .line 446
    move-result-object v1

    .line 447
    if-eqz v13, :cond_e

    .line 448
    .line 449
    iget-wide v2, v13, LH8/b;->a:J

    .line 450
    .line 451
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 452
    .line 453
    .line 454
    move-result-object v7

    .line 455
    :cond_e
    new-instance v2, Ljava/lang/StringBuilder;

    .line 456
    .line 457
    const-string v3, "UPDATE downloadable_item SET download_progress = "

    .line 458
    .line 459
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    iget-wide v3, v0, LC8/g;->c:J

    .line 463
    .line 464
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 465
    .line 466
    .line 467
    const-string v3, ", file_size = "

    .line 468
    .line 469
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    iget-wide v3, v0, LC8/g;->d:J

    .line 473
    .line 474
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 481
    .line 482
    .line 483
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    goto/16 :goto_b

    .line 491
    .line 492
    :pswitch_b
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 493
    .line 494
    .line 495
    move-result-object v2

    .line 496
    sget-object v5, LG8/A;->DOWNLOADING:LG8/A;

    .line 497
    .line 498
    invoke-virtual {v5}, LG8/A;->a()I

    .line 499
    .line 500
    .line 501
    move-result v5

    .line 502
    instance-of v8, v0, LC8/i;

    .line 503
    .line 504
    if-eqz v8, :cond_f

    .line 505
    .line 506
    check-cast v0, LC8/i;

    .line 507
    .line 508
    const-string v4, ", file_size = 0 "

    .line 509
    .line 510
    :cond_f
    if-eqz v13, :cond_10

    .line 511
    .line 512
    iget-wide v7, v13, LH8/b;->a:J

    .line 513
    .line 514
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 515
    .line 516
    .line 517
    move-result-object v7

    .line 518
    :cond_10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 519
    .line 520
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    const-string v5, " "

    .line 527
    .line 528
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    const-string v4, "WHERE persistent_id = "

    .line 535
    .line 536
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 537
    .line 538
    .line 539
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 540
    .line 541
    .line 542
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v0

    .line 546
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    invoke-virtual {v1, v0, v3}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 554
    .line 555
    .line 556
    invoke-virtual {v1}, LG8/x;->r()V

    .line 557
    .line 558
    .line 559
    goto :goto_b

    .line 560
    :pswitch_c
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    sget-object v2, LG8/A;->PREPARED:LG8/A;

    .line 565
    .line 566
    invoke-virtual {v2}, LG8/A;->a()I

    .line 567
    .line 568
    .line 569
    move-result v2

    .line 570
    if-eqz v13, :cond_11

    .line 571
    .line 572
    iget-wide v7, v13, LH8/b;->a:J

    .line 573
    .line 574
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 575
    .line 576
    .line 577
    move-result-object v7

    .line 578
    :cond_11
    new-instance v4, Ljava/lang/StringBuilder;

    .line 579
    .line 580
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 584
    .line 585
    .line 586
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 587
    .line 588
    .line 589
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 590
    .line 591
    .line 592
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v2

    .line 596
    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 597
    .line 598
    .line 599
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 600
    .line 601
    .line 602
    move-result-object v0

    .line 603
    invoke-virtual {v1, v0, v3}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 604
    .line 605
    .line 606
    invoke-virtual {v1}, LG8/x;->r()V

    .line 607
    .line 608
    .line 609
    goto :goto_b

    .line 610
    :cond_12
    const-string v0, "handleDownloadableStatusEvent() ERROR writableDatabase is not opened"

    .line 611
    .line 612
    invoke-virtual {v1, v0}, LG8/x;->k(Ljava/lang/String;)V

    .line 613
    .line 614
    .line 615
    :cond_13
    :goto_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 616
    .line 617
    return-object v0

    .line 618
    nop

    .line 619
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch
.end method
