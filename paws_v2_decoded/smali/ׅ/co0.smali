.class public final synthetic Lׅ/co0;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/co0;->B:I

    .line 2
    .line 3
    move p2, p1

    .line 4
    move-object p1, p0

    .line 5
    invoke-direct/range {p1 .. p6}, Lkotlin/jvm/internal/FunctionReference;-><init>(ILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 41

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/co0;->B:I

    .line 4
    .line 5
    const-string v6, "_id"

    .line 6
    .line 7
    sget-object v7, Lׅ/dr;->A:Lׅ/dr;

    .line 8
    .line 9
    iget-object v9, v1, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 10
    .line 11
    const-string v12, "WHERE"

    .line 12
    .line 13
    const-string v13, "=?"

    .line 14
    .line 15
    const/16 v16, 0x3

    .line 16
    .line 17
    const/16 v17, 0xa

    .line 18
    .line 19
    const/16 v18, 0x9

    .line 20
    .line 21
    const/16 v19, 0x7

    .line 22
    .line 23
    const/16 v20, 0x6

    .line 24
    .line 25
    packed-switch v0, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    const/16 v21, 0x4

    .line 29
    .line 30
    move-object/from16 v15, p1

    .line 31
    .line 32
    check-cast v15, Landroid/database/sqlite/SQLiteDatabase;

    .line 33
    .line 34
    move-object/from16 v0, p2

    .line 35
    .line 36
    check-cast v0, Lׅ/fo0;

    .line 37
    .line 38
    const/16 v22, 0x5

    .line 39
    .line 40
    move-object/from16 v14, p3

    .line 41
    .line 42
    check-cast v14, Lׅ/bo0;

    .line 43
    .line 44
    check-cast v9, Lׅ/do0;

    .line 45
    .line 46
    const/16 v23, 0x1

    .line 47
    .line 48
    const-string v10, ""

    .line 49
    .line 50
    const/16 v24, 0x2

    .line 51
    .line 52
    iget-object v4, v9, Lׅ/nc;->H:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v4, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 55
    .line 56
    const-string v5, "LyricsChain2"

    .line 57
    .line 58
    iget-object v3, v14, Lׅ/bo0;->у:Ljava/lang/String;

    .line 59
    .line 60
    move-object/from16 v27, v12

    .line 61
    .line 62
    iget-wide v11, v14, Lׅ/bo0;->В:J

    .line 63
    .line 64
    if-eqz v3, :cond_2

    .line 65
    .line 66
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 67
    .line 68
    .line 69
    move-result v29

    .line 70
    if-nez v29, :cond_0

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    const/16 v2, 0x20

    .line 78
    .line 79
    if-lt v8, v2, :cond_2

    .line 80
    .line 81
    iget v2, v14, Lׅ/bo0;->Х:I

    .line 82
    .line 83
    const/16 v8, 0x17

    .line 84
    .line 85
    if-eq v2, v8, :cond_1

    .line 86
    .line 87
    const-wide/16 v31, -0x2

    .line 88
    .line 89
    cmp-long v2, v11, v31

    .line 90
    .line 91
    if-nez v2, :cond_3

    .line 92
    .line 93
    :cond_1
    iget-wide v1, v14, Lׅ/bo0;->р:J

    .line 94
    .line 95
    move-wide/from16 v31, v1

    .line 96
    .line 97
    iget-wide v1, v14, Lׅ/bo0;->p:J

    .line 98
    .line 99
    cmp-long v8, v31, v1

    .line 100
    .line 101
    if-lez v8, :cond_3

    .line 102
    .line 103
    :cond_2
    :goto_0
    const/4 v3, 0x0

    .line 104
    :cond_3
    iget-wide v1, v14, Lׅ/bo0;->х:J

    .line 105
    .line 106
    const-wide/16 v31, 0x0

    .line 107
    .line 108
    cmp-long v8, v1, v31

    .line 109
    .line 110
    if-eqz v8, :cond_9

    .line 111
    .line 112
    if-nez v3, :cond_4

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_4
    new-instance v0, Lׅ/sn0;

    .line 116
    .line 117
    invoke-direct {v0}, Lׅ/sn0;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v9, v14}, Lׅ/do0;->H(Lׅ/bo0;)Lׅ/wo0;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iget v2, v14, Lׅ/bo0;->Х:I

    .line 125
    .line 126
    const/16 v8, 0x17

    .line 127
    .line 128
    if-ne v2, v8, :cond_5

    .line 129
    .line 130
    const/4 v10, 0x1

    .line 131
    goto :goto_1

    .line 132
    :cond_5
    const/4 v10, 0x0

    .line 133
    :goto_1
    new-instance v2, Ljava/io/BufferedReader;

    .line 134
    .line 135
    new-instance v4, Ljava/io/StringReader;

    .line 136
    .line 137
    invoke-direct {v4, v3}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-direct {v2, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 141
    .line 142
    .line 143
    const/4 v4, 0x0

    .line 144
    invoke-virtual {v0, v2, v4, v1, v10}, Lׅ/sn0;->A(Ljava/io/BufferedReader;ZLׅ/yo0;Z)Lׅ/rn0;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    instance-of v1, v0, Lׅ/pn0;

    .line 149
    .line 150
    if-eqz v1, :cond_6

    .line 151
    .line 152
    check-cast v0, Lׅ/pn0;

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_6
    const/4 v0, 0x0

    .line 156
    :goto_2
    if-eqz v0, :cond_7

    .line 157
    .line 158
    iget-object v8, v0, Lׅ/pn0;->В:Lׅ/yn0;

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_7
    const/4 v8, 0x0

    .line 162
    :goto_3
    iput-object v8, v14, Lׅ/bo0;->О:Lׅ/yn0;

    .line 163
    .line 164
    if-eqz v8, :cond_8

    .line 165
    .line 166
    goto/16 :goto_d

    .line 167
    .line 168
    :cond_8
    invoke-virtual {v9, v14}, Lׅ/do0;->H(Lׅ/bo0;)Lׅ/wo0;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-static {v3, v0}, Lׅ/do0;->Р(Ljava/lang/String;Lׅ/yo0;)Lׅ/yn0;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iput-object v0, v14, Lׅ/bo0;->О:Lׅ/yn0;

    .line 177
    .line 178
    goto/16 :goto_d

    .line 179
    .line 180
    :cond_9
    :goto_4
    iget-wide v1, v14, Lׅ/bo0;->К:J

    .line 181
    .line 182
    sget-object v7, Lׅ/dr;->x:Lׅ/dr;

    .line 183
    .line 184
    cmp-long v3, v1, v31

    .line 185
    .line 186
    if-lez v3, :cond_a

    .line 187
    .line 188
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 189
    .line 190
    .line 191
    move-result-wide v1

    .line 192
    iget-wide v8, v14, Lׅ/bo0;->К:J

    .line 193
    .line 194
    sub-long/2addr v1, v8

    .line 195
    const-wide/16 v8, 0x1388

    .line 196
    .line 197
    cmp-long v3, v1, v8

    .line 198
    .line 199
    if-gez v3, :cond_a

    .line 200
    .line 201
    goto/16 :goto_d

    .line 202
    .line 203
    :cond_a
    iget-boolean v0, v0, Lׅ/fo0;->a:Z

    .line 204
    .line 205
    sget-object v1, Lׅ/dr;->X:Lׅ/dr;

    .line 206
    .line 207
    if-eqz v0, :cond_14

    .line 208
    .line 209
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 210
    .line 211
    const-string v2, "com.maxmpz.audioplayer.ACTION_NEED_LYRICS"

    .line 212
    .line 213
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v4}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    const/4 v3, 0x0

    .line 228
    invoke-virtual {v2, v0, v3}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    :cond_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    if-eqz v3, :cond_c

    .line 241
    .line 242
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    check-cast v3, Landroid/content/pm/ResolveInfo;

    .line 247
    .line 248
    iget-object v8, v3, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 249
    .line 250
    if-eqz v8, :cond_b

    .line 251
    .line 252
    iget-object v8, v8, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 253
    .line 254
    if-eqz v8, :cond_b

    .line 255
    .line 256
    new-instance v2, Landroid/content/ComponentName;

    .line 257
    .line 258
    iget-object v3, v3, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 259
    .line 260
    iget-object v8, v3, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 261
    .line 262
    iget-object v3, v3, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 263
    .line 264
    invoke-direct {v2, v8, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 268
    .line 269
    .line 270
    goto :goto_5

    .line 271
    :catchall_0
    move-exception v0

    .line 272
    goto :goto_8

    .line 273
    :cond_c
    :goto_5
    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    if-eqz v2, :cond_f

    .line 278
    .line 279
    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    if-eqz v2, :cond_d

    .line 284
    .line 285
    invoke-virtual {v2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    goto :goto_6

    .line 290
    :cond_d
    const/4 v2, 0x0

    .line 291
    :goto_6
    if-nez v2, :cond_e

    .line 292
    .line 293
    goto :goto_7

    .line 294
    :cond_e
    invoke-static {v4, v11, v12}, Lׅ/tt0;->d(Lcom/maxmpz/audioplayer/rest/RestProvider;J)Lׅ/m22;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    if-nez v2, :cond_10

    .line 299
    .line 300
    :cond_f
    :goto_7
    const/4 v0, 0x0

    .line 301
    goto :goto_9

    .line 302
    :cond_10
    new-instance v3, Landroid/os/Bundle;

    .line 303
    .line 304
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 305
    .line 306
    .line 307
    sget-boolean v8, Lׅ/u10;->t:Z

    .line 308
    .line 309
    iget-object v8, v2, Lׅ/m22;->f0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 310
    .line 311
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 312
    .line 313
    .line 314
    move-result v8

    .line 315
    const/4 v9, 0x0

    .line 316
    invoke-static {v2, v9, v3, v8}, Lׅ/vp0;->e(Lׅ/m22;Ljava/lang/String;Landroid/os/Bundle;I)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v0, v3}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 320
    .line 321
    .line 322
    goto :goto_9

    .line 323
    :goto_8
    invoke-static {v5, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 324
    .line 325
    .line 326
    goto :goto_7

    .line 327
    :goto_9
    if-eqz v0, :cond_14

    .line 328
    .line 329
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 330
    .line 331
    .line 332
    move-result-wide v1

    .line 333
    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 334
    .line 335
    .line 336
    move-result-object v3

    .line 337
    if-eqz v3, :cond_11

    .line 338
    .line 339
    invoke-virtual {v3}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v8

    .line 343
    goto :goto_a

    .line 344
    :cond_11
    const/4 v8, 0x0

    .line 345
    :goto_a
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    iget-object v3, v14, Lׅ/bo0;->B:Lׅ/ie1;

    .line 349
    .line 350
    invoke-virtual {v3}, Lׅ/je1;->l()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v3

    .line 354
    move-object/from16 p2, v3

    .line 355
    .line 356
    move-object/from16 p1, v4

    .line 357
    .line 358
    iget-wide v3, v14, Lׅ/bo0;->х:J

    .line 359
    .line 360
    const-string v9, ","

    .line 361
    .line 362
    const-string v29, "SET"

    .line 363
    .line 364
    const-string v30, "UPDATE"

    .line 365
    .line 366
    const-string v33, "cached_lyrics.updated_at"

    .line 367
    .line 368
    const-string v34, "cached_lyrics.created_by_pak"

    .line 369
    .line 370
    const-string v35, "cached_lyrics_loading_started_at"

    .line 371
    .line 372
    cmp-long v36, v3, v31

    .line 373
    .line 374
    if-eqz v36, :cond_12

    .line 375
    .line 376
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 377
    .line 378
    .line 379
    :try_start_1
    invoke-static/range {v35 .. v35}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v31

    .line 383
    move-wide/from16 v37, v3

    .line 384
    .line 385
    const/16 v3, 0x8

    .line 386
    .line 387
    new-array v4, v3, [Ljava/lang/CharSequence;

    .line 388
    .line 389
    const/16 v28, 0x0

    .line 390
    .line 391
    aput-object v30, v4, v28

    .line 392
    .line 393
    aput-object p2, v4, v23

    .line 394
    .line 395
    aput-object v29, v4, v24

    .line 396
    .line 397
    aput-object v31, v4, v16

    .line 398
    .line 399
    aput-object v13, v4, v21

    .line 400
    .line 401
    aput-object v27, v4, v22

    .line 402
    .line 403
    aput-object v6, v4, v20

    .line 404
    .line 405
    aput-object v13, v4, v19

    .line 406
    .line 407
    invoke-static {v4}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v3

    .line 411
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v4

    .line 415
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v11

    .line 419
    filled-new-array {v4, v11}, [Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    invoke-virtual {v15, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    invoke-static/range {v34 .. v34}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v3

    .line 430
    invoke-static/range {v33 .. v33}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    const/16 v11, 0xb

    .line 435
    .line 436
    new-array v11, v11, [Ljava/lang/CharSequence;

    .line 437
    .line 438
    const/16 v28, 0x0

    .line 439
    .line 440
    aput-object v30, v11, v28

    .line 441
    .line 442
    const-string v12, "cached_lyrics"

    .line 443
    .line 444
    aput-object v12, v11, v23

    .line 445
    .line 446
    aput-object v29, v11, v24

    .line 447
    .line 448
    aput-object v3, v11, v16

    .line 449
    .line 450
    aput-object v13, v11, v21

    .line 451
    .line 452
    aput-object v9, v11, v22

    .line 453
    .line 454
    aput-object v4, v11, v20

    .line 455
    .line 456
    aput-object v13, v11, v19

    .line 457
    .line 458
    const/16 v26, 0x8

    .line 459
    .line 460
    aput-object v27, v11, v26

    .line 461
    .line 462
    aput-object v6, v11, v18

    .line 463
    .line 464
    aput-object v13, v11, v17

    .line 465
    .line 466
    invoke-static {v11}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v3

    .line 470
    invoke-static/range {v37 .. v38}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v4

    .line 474
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v6

    .line 478
    filled-new-array {v4, v6, v8}, [Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v4

    .line 482
    invoke-virtual {v15, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 486
    .line 487
    .line 488
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 489
    .line 490
    .line 491
    goto/16 :goto_c

    .line 492
    .line 493
    :catchall_1
    move-exception v0

    .line 494
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 495
    .line 496
    .line 497
    throw v0

    .line 498
    :cond_12
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 499
    .line 500
    .line 501
    :try_start_2
    const-string v3, "cached_lyrics.created_at"

    .line 502
    .line 503
    invoke-static {v3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    invoke-static/range {v33 .. v33}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v4

    .line 511
    invoke-static/range {v34 .. v34}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v33

    .line 515
    move-object/from16 p3, v3

    .line 516
    .line 517
    const/16 v3, 0x11

    .line 518
    .line 519
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 520
    .line 521
    const-string v34, "INSERT INTO"

    .line 522
    .line 523
    const/16 v28, 0x0

    .line 524
    .line 525
    aput-object v34, v3, v28

    .line 526
    .line 527
    const-string v34, "cached_lyrics"

    .line 528
    .line 529
    aput-object v34, v3, v23

    .line 530
    .line 531
    const-string v34, "("

    .line 532
    .line 533
    aput-object v34, v3, v24

    .line 534
    .line 535
    aput-object p3, v3, v16

    .line 536
    .line 537
    aput-object v9, v3, v21

    .line 538
    .line 539
    aput-object v4, v3, v22

    .line 540
    .line 541
    aput-object v9, v3, v20

    .line 542
    .line 543
    aput-object v33, v3, v19

    .line 544
    .line 545
    const-string v4, ")"

    .line 546
    .line 547
    const/16 v26, 0x8

    .line 548
    .line 549
    aput-object v4, v3, v26

    .line 550
    .line 551
    const-string v33, "VALUES"

    .line 552
    .line 553
    aput-object v33, v3, v18

    .line 554
    .line 555
    aput-object v34, v3, v17

    .line 556
    .line 557
    const-string v33, "?"

    .line 558
    .line 559
    const/16 v25, 0xb

    .line 560
    .line 561
    aput-object v33, v3, v25

    .line 562
    .line 563
    const/16 v34, 0xc

    .line 564
    .line 565
    aput-object v9, v3, v34

    .line 566
    .line 567
    const/16 v34, 0xd

    .line 568
    .line 569
    aput-object v33, v3, v34

    .line 570
    .line 571
    const/16 v34, 0xe

    .line 572
    .line 573
    aput-object v9, v3, v34

    .line 574
    .line 575
    const/16 v34, 0xf

    .line 576
    .line 577
    aput-object v33, v3, v34

    .line 578
    .line 579
    const/16 v33, 0x10

    .line 580
    .line 581
    aput-object v4, v3, v33

    .line 582
    .line 583
    invoke-static {v3}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v3

    .line 587
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v4

    .line 591
    move-object/from16 v33, v6

    .line 592
    .line 593
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v6

    .line 597
    filled-new-array {v4, v6, v8}, [Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v4

    .line 601
    invoke-static {v15, v5, v3, v4}, Lׅ/vp0;->a(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)J

    .line 602
    .line 603
    .line 604
    move-result-wide v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 605
    cmp-long v6, v3, v31

    .line 606
    .line 607
    if-gtz v6, :cond_13

    .line 608
    .line 609
    :goto_b
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 610
    .line 611
    .line 612
    goto :goto_c

    .line 613
    :cond_13
    :try_start_3
    const-string v6, "cached_lyrics_id"

    .line 614
    .line 615
    invoke-static {v6}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v6

    .line 619
    invoke-static/range {v35 .. v35}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v8

    .line 623
    move-wide/from16 v31, v3

    .line 624
    .line 625
    const/16 v3, 0xb

    .line 626
    .line 627
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 628
    .line 629
    const/16 v28, 0x0

    .line 630
    .line 631
    aput-object v30, v3, v28

    .line 632
    .line 633
    aput-object p2, v3, v23

    .line 634
    .line 635
    aput-object v29, v3, v24

    .line 636
    .line 637
    aput-object v6, v3, v16

    .line 638
    .line 639
    aput-object v13, v3, v21

    .line 640
    .line 641
    aput-object v9, v3, v22

    .line 642
    .line 643
    aput-object v8, v3, v20

    .line 644
    .line 645
    aput-object v13, v3, v19

    .line 646
    .line 647
    const/16 v26, 0x8

    .line 648
    .line 649
    aput-object v27, v3, v26

    .line 650
    .line 651
    aput-object v33, v3, v18

    .line 652
    .line 653
    aput-object v13, v3, v17

    .line 654
    .line 655
    invoke-static {v3}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 656
    .line 657
    .line 658
    move-result-object v3

    .line 659
    invoke-static/range {v31 .. v32}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    move-result-object v4

    .line 663
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 664
    .line 665
    .line 666
    move-result-object v6

    .line 667
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v8

    .line 671
    filled-new-array {v4, v6, v8}, [Ljava/lang/String;

    .line 672
    .line 673
    .line 674
    move-result-object v4

    .line 675
    invoke-virtual {v15, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 676
    .line 677
    .line 678
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 679
    .line 680
    .line 681
    goto :goto_b

    .line 682
    :goto_c
    iput-wide v1, v14, Lׅ/bo0;->К:J

    .line 683
    .line 684
    :try_start_4
    invoke-virtual/range {p1 .. p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 685
    .line 686
    .line 687
    move-result-object v1

    .line 688
    if-eqz v1, :cond_15

    .line 689
    .line 690
    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 691
    .line 692
    .line 693
    goto :goto_d

    .line 694
    :catchall_2
    move-exception v0

    .line 695
    invoke-static {v5, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 696
    .line 697
    .line 698
    goto :goto_d

    .line 699
    :catchall_3
    move-exception v0

    .line 700
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 701
    .line 702
    .line 703
    throw v0

    .line 704
    :cond_14
    move-object v7, v1

    .line 705
    :cond_15
    :goto_d
    return-object v7

    .line 706
    :pswitch_0
    move-object/from16 v27, v12

    .line 707
    .line 708
    const/16 v21, 0x4

    .line 709
    .line 710
    const/16 v22, 0x5

    .line 711
    .line 712
    const/16 v23, 0x1

    .line 713
    .line 714
    const/16 v24, 0x2

    .line 715
    .line 716
    move-object/from16 v0, p1

    .line 717
    .line 718
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 719
    .line 720
    move-object/from16 v1, p2

    .line 721
    .line 722
    check-cast v1, Lׅ/fo0;

    .line 723
    .line 724
    move-object/from16 v1, p3

    .line 725
    .line 726
    check-cast v1, Lׅ/bo0;

    .line 727
    .line 728
    check-cast v9, Lׅ/do0;

    .line 729
    .line 730
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 731
    .line 732
    .line 733
    iget-object v2, v1, Lׅ/bo0;->H:Ljava/lang/String;

    .line 734
    .line 735
    if-eqz v2, :cond_1f

    .line 736
    .line 737
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 738
    .line 739
    .line 740
    move-result v2

    .line 741
    if-eqz v2, :cond_16

    .line 742
    .line 743
    goto/16 :goto_17

    .line 744
    .line 745
    :cond_16
    iget-object v2, v1, Lׅ/bo0;->P:Ljava/lang/String;

    .line 746
    .line 747
    if-eqz v2, :cond_1f

    .line 748
    .line 749
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 750
    .line 751
    .line 752
    move-result v2

    .line 753
    if-eqz v2, :cond_17

    .line 754
    .line 755
    goto/16 :goto_17

    .line 756
    .line 757
    :cond_17
    const/4 v2, 0x2

    .line 758
    new-array v3, v2, [Ljava/lang/CharSequence;

    .line 759
    .line 760
    const-string v2, "lrc_files.folder_path||lrc_files.simple_filename||lrc_files.extension"

    .line 761
    .line 762
    const/16 v28, 0x0

    .line 763
    .line 764
    aput-object v2, v3, v28

    .line 765
    .line 766
    const-string v2, "lrc_files.is_utf8"

    .line 767
    .line 768
    aput-object v2, v3, v23

    .line 769
    .line 770
    invoke-static {v3}, Lׅ/mr;->B([Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 771
    .line 772
    .line 773
    move-result-object v2

    .line 774
    const/16 v3, 0x16

    .line 775
    .line 776
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 777
    .line 778
    aput-object v2, v3, v28

    .line 779
    .line 780
    const-string v2, "FROM"

    .line 781
    .line 782
    aput-object v2, v3, v23

    .line 783
    .line 784
    const-string v2, "lrc_files"

    .line 785
    .line 786
    const/16 v24, 0x2

    .line 787
    .line 788
    aput-object v2, v3, v24

    .line 789
    .line 790
    aput-object v27, v3, v16

    .line 791
    .line 792
    const-string v2, "lrc_files.title"

    .line 793
    .line 794
    aput-object v2, v3, v21

    .line 795
    .line 796
    aput-object v13, v3, v22

    .line 797
    .line 798
    const-string v2, "COLLATE NOCASE"

    .line 799
    .line 800
    aput-object v2, v3, v20

    .line 801
    .line 802
    const-string v4, "AND"

    .line 803
    .line 804
    aput-object v4, v3, v19

    .line 805
    .line 806
    const-string v5, "lrc_files.artist"

    .line 807
    .line 808
    const/16 v26, 0x8

    .line 809
    .line 810
    aput-object v5, v3, v26

    .line 811
    .line 812
    aput-object v13, v3, v18

    .line 813
    .line 814
    aput-object v2, v3, v17

    .line 815
    .line 816
    const/16 v25, 0xb

    .line 817
    .line 818
    aput-object v4, v3, v25

    .line 819
    .line 820
    const-string v2, "("

    .line 821
    .line 822
    const/16 v4, 0xc

    .line 823
    .line 824
    aput-object v2, v3, v4

    .line 825
    .line 826
    const/16 v2, 0xd

    .line 827
    .line 828
    const-string v4, "lrc_files.album"

    .line 829
    .line 830
    aput-object v4, v3, v2

    .line 831
    .line 832
    const-string v2, "IS"

    .line 833
    .line 834
    const/16 v5, 0xe

    .line 835
    .line 836
    aput-object v2, v3, v5

    .line 837
    .line 838
    const-string v2, "NULL"

    .line 839
    .line 840
    const/16 v5, 0xf

    .line 841
    .line 842
    aput-object v2, v3, v5

    .line 843
    .line 844
    const-string v2, "OR"

    .line 845
    .line 846
    const/16 v5, 0x10

    .line 847
    .line 848
    aput-object v2, v3, v5

    .line 849
    .line 850
    const/16 v2, 0x11

    .line 851
    .line 852
    aput-object v4, v3, v2

    .line 853
    .line 854
    const/16 v2, 0x12

    .line 855
    .line 856
    aput-object v13, v3, v2

    .line 857
    .line 858
    const-string v2, ")"

    .line 859
    .line 860
    const/16 v4, 0x13

    .line 861
    .line 862
    aput-object v2, v3, v4

    .line 863
    .line 864
    const-string v2, "LIMIT"

    .line 865
    .line 866
    const/16 v4, 0x14

    .line 867
    .line 868
    aput-object v2, v3, v4

    .line 869
    .line 870
    const-string v2, "1"

    .line 871
    .line 872
    const/16 v4, 0x15

    .line 873
    .line 874
    aput-object v2, v3, v4

    .line 875
    .line 876
    iget-object v2, v1, Lׅ/bo0;->H:Ljava/lang/String;

    .line 877
    .line 878
    iget-object v4, v1, Lׅ/bo0;->P:Ljava/lang/String;

    .line 879
    .line 880
    filled-new-array {v2, v4}, [Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v2

    .line 884
    const/16 v4, 0x16

    .line 885
    .line 886
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    move-result-object v3

    .line 890
    check-cast v3, [Ljava/lang/CharSequence;

    .line 891
    .line 892
    invoke-static {v3}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 893
    .line 894
    .line 895
    move-result-object v3

    .line 896
    invoke-virtual {v0, v3, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 897
    .line 898
    .line 899
    move-result-object v2

    .line 900
    if-eqz v2, :cond_1f

    .line 901
    .line 902
    :try_start_5
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 903
    .line 904
    .line 905
    move-result v0

    .line 906
    if-eqz v0, :cond_1e

    .line 907
    .line 908
    const/4 v3, 0x0

    .line 909
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 910
    .line 911
    .line 912
    move-result-object v13

    .line 913
    const/4 v3, 0x1

    .line 914
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 915
    .line 916
    .line 917
    move-result v0

    .line 918
    if-eqz v0, :cond_18

    .line 919
    .line 920
    const/4 v0, 0x1

    .line 921
    goto :goto_e

    .line 922
    :cond_18
    const/4 v0, 0x0

    .line 923
    :goto_e
    if-eqz v13, :cond_1e

    .line 924
    .line 925
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 926
    .line 927
    .line 928
    move-result v3

    .line 929
    if-nez v3, :cond_19

    .line 930
    .line 931
    goto :goto_16

    .line 932
    :cond_19
    iget v3, v1, Lׅ/bo0;->Х:I

    .line 933
    .line 934
    const/16 v8, 0x17

    .line 935
    .line 936
    if-ne v3, v8, :cond_1a

    .line 937
    .line 938
    const/16 v16, 0x1

    .line 939
    .line 940
    goto :goto_f

    .line 941
    :cond_1a
    const/16 v16, 0x0

    .line 942
    .line 943
    :goto_f
    new-instance v10, Lׅ/sn0;

    .line 944
    .line 945
    invoke-direct {v10}, Lׅ/sn0;-><init>()V

    .line 946
    .line 947
    .line 948
    new-instance v12, Lׅ/gk1;

    .line 949
    .line 950
    invoke-direct {v12}, Lׅ/gk1;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 951
    .line 952
    .line 953
    if-nez v0, :cond_1c

    .line 954
    .line 955
    :try_start_6
    sget-object v0, Lׅ/p20;->d2:Lׅ/mt1;

    .line 956
    .line 957
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 958
    .line 959
    if-eqz v0, :cond_1b

    .line 960
    .line 961
    goto :goto_12

    .line 962
    :cond_1b
    const/4 v14, 0x0

    .line 963
    :goto_10
    const/4 v3, 0x0

    .line 964
    goto :goto_13

    .line 965
    :goto_11
    move-object v1, v0

    .line 966
    goto :goto_15

    .line 967
    :cond_1c
    :goto_12
    const/4 v14, 0x1

    .line 968
    goto :goto_10

    .line 969
    :goto_13
    iput-object v3, v1, Lׅ/bo0;->О:Lׅ/yn0;

    .line 970
    .line 971
    iget-object v0, v9, Lׅ/nc;->H:Ljava/lang/Object;

    .line 972
    .line 973
    check-cast v0, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 974
    .line 975
    invoke-virtual {v0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 976
    .line 977
    .line 978
    move-result-object v11

    .line 979
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 980
    .line 981
    .line 982
    const/4 v15, 0x0

    .line 983
    invoke-virtual/range {v10 .. v16}, Lׅ/sn0;->А(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;ZZZ)Lׅ/rn0;

    .line 984
    .line 985
    .line 986
    move-result-object v0

    .line 987
    instance-of v3, v0, Lׅ/pn0;

    .line 988
    .line 989
    if-eqz v3, :cond_1d

    .line 990
    .line 991
    check-cast v0, Lׅ/pn0;

    .line 992
    .line 993
    iget-object v0, v0, Lׅ/pn0;->В:Lׅ/yn0;

    .line 994
    .line 995
    iput-object v0, v1, Lׅ/bo0;->О:Lׅ/yn0;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 996
    .line 997
    :cond_1d
    const/4 v3, 0x0

    .line 998
    goto :goto_14

    .line 999
    :catchall_4
    move-exception v0

    .line 1000
    goto :goto_11

    .line 1001
    :goto_14
    :try_start_7
    invoke-static {v12, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1002
    .line 1003
    .line 1004
    iget-object v0, v1, Lׅ/bo0;->О:Lׅ/yn0;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 1005
    .line 1006
    if-eqz v0, :cond_1e

    .line 1007
    .line 1008
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    .line 1009
    .line 1010
    .line 1011
    goto :goto_19

    .line 1012
    :catchall_5
    move-exception v0

    .line 1013
    move-object v1, v0

    .line 1014
    goto :goto_18

    .line 1015
    :goto_15
    :try_start_8
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 1016
    :catchall_6
    move-exception v0

    .line 1017
    :try_start_9
    invoke-static {v12, v1}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1018
    .line 1019
    .line 1020
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 1021
    :cond_1e
    :goto_16
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    .line 1022
    .line 1023
    .line 1024
    :cond_1f
    :goto_17
    const/4 v7, 0x0

    .line 1025
    goto :goto_19

    .line 1026
    :goto_18
    :try_start_a
    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 1027
    :catchall_7
    move-exception v0

    .line 1028
    invoke-static {v2, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1029
    .line 1030
    .line 1031
    throw v0

    .line 1032
    :goto_19
    return-object v7

    .line 1033
    :pswitch_1
    move-object/from16 v0, p1

    .line 1034
    .line 1035
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 1036
    .line 1037
    move-object/from16 v1, p2

    .line 1038
    .line 1039
    check-cast v1, Lׅ/fo0;

    .line 1040
    .line 1041
    move-object/from16 v1, p3

    .line 1042
    .line 1043
    check-cast v1, Lׅ/bo0;

    .line 1044
    .line 1045
    check-cast v9, Lׅ/do0;

    .line 1046
    .line 1047
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1048
    .line 1049
    .line 1050
    iget-object v2, v1, Lׅ/bo0;->X:Ljava/lang/String;

    .line 1051
    .line 1052
    if-eqz v2, :cond_2b

    .line 1053
    .line 1054
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1055
    .line 1056
    .line 1057
    move-result v3

    .line 1058
    if-nez v3, :cond_20

    .line 1059
    .line 1060
    goto/16 :goto_1e

    .line 1061
    .line 1062
    :cond_20
    new-instance v3, Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 1063
    .line 1064
    iget-object v4, v9, Lׅ/nc;->H:Ljava/lang/Object;

    .line 1065
    .line 1066
    check-cast v4, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 1067
    .line 1068
    invoke-virtual {v4}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v4

    .line 1072
    invoke-direct {v3, v4}, Lcom/maxmpz/audioplayer/scanner/TagReader;-><init>(Landroid/content/Context;)V

    .line 1073
    .line 1074
    .line 1075
    iget v4, v1, Lׅ/bo0;->Х:I

    .line 1076
    .line 1077
    const/16 v5, 0x2000

    .line 1078
    .line 1079
    invoke-virtual {v3, v2, v4, v5}, Lcom/maxmpz/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

    .line 1080
    .line 1081
    .line 1082
    iget-object v3, v3, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 1083
    .line 1084
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->hasLyrics()Z

    .line 1085
    .line 1086
    .line 1087
    move-result v4

    .line 1088
    if-eqz v4, :cond_2a

    .line 1089
    .line 1090
    iget-object v4, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->syncLyricsLines:[Ljava/lang/String;

    .line 1091
    .line 1092
    iget-object v5, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->syncLyricsTimestamps:[I

    .line 1093
    .line 1094
    if-eqz v4, :cond_24

    .line 1095
    .line 1096
    if-eqz v5, :cond_24

    .line 1097
    .line 1098
    array-length v6, v4

    .line 1099
    if-lez v6, :cond_24

    .line 1100
    .line 1101
    array-length v6, v4

    .line 1102
    array-length v8, v5

    .line 1103
    if-ne v6, v8, :cond_24

    .line 1104
    .line 1105
    iget-boolean v3, v1, Lׅ/bo0;->А:Z

    .line 1106
    .line 1107
    if-nez v3, :cond_21

    .line 1108
    .line 1109
    const/4 v3, 0x1

    .line 1110
    invoke-static {v0, v1, v3}, Lׅ/do0;->P(Landroid/database/sqlite/SQLiteDatabase;Lׅ/bo0;Z)V

    .line 1111
    .line 1112
    .line 1113
    :cond_21
    array-length v0, v4

    .line 1114
    const/16 v3, 0x7d0

    .line 1115
    .line 1116
    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    .line 1117
    .line 1118
    .line 1119
    move-result v0

    .line 1120
    new-instance v3, Ljava/util/ArrayList;

    .line 1121
    .line 1122
    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 1123
    .line 1124
    .line 1125
    const/4 v11, 0x0

    .line 1126
    :goto_1a
    if-ge v11, v0, :cond_22

    .line 1127
    .line 1128
    new-instance v6, Lׅ/ko0;

    .line 1129
    .line 1130
    aget v8, v5, v11

    .line 1131
    .line 1132
    aget-object v9, v4, v11

    .line 1133
    .line 1134
    invoke-direct {v6, v8, v9}, Lׅ/ko0;-><init>(ILjava/lang/String;)V

    .line 1135
    .line 1136
    .line 1137
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1138
    .line 1139
    .line 1140
    add-int/lit8 v11, v11, 0x1

    .line 1141
    .line 1142
    goto :goto_1a

    .line 1143
    :cond_22
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1144
    .line 1145
    .line 1146
    move-result v0

    .line 1147
    const/4 v4, 0x1

    .line 1148
    if-le v0, v4, :cond_23

    .line 1149
    .line 1150
    new-instance v0, Lׅ/lw;

    .line 1151
    .line 1152
    const/16 v5, 0x8

    .line 1153
    .line 1154
    invoke-direct {v0, v5}, Lׅ/lw;-><init>(I)V

    .line 1155
    .line 1156
    .line 1157
    invoke-static {v3, v0}, Lkotlin/collections/CollectionsKt;->с(Ljava/util/ArrayList;Ljava/util/Comparator;)V

    .line 1158
    .line 1159
    .line 1160
    :cond_23
    new-instance v0, Lׅ/xo0;

    .line 1161
    .line 1162
    invoke-direct {v0, v2}, Lׅ/xo0;-><init>(Ljava/lang/String;)V

    .line 1163
    .line 1164
    .line 1165
    new-instance v2, Lׅ/yn0;

    .line 1166
    .line 1167
    invoke-direct {v2, v3, v4, v0}, Lׅ/yn0;-><init>(Ljava/util/ArrayList;ZLׅ/yo0;)V

    .line 1168
    .line 1169
    .line 1170
    iput-object v2, v1, Lׅ/bo0;->О:Lׅ/yn0;

    .line 1171
    .line 1172
    goto :goto_1f

    .line 1173
    :cond_24
    iget-object v3, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->lyrics:Ljava/lang/String;

    .line 1174
    .line 1175
    if-eqz v3, :cond_2a

    .line 1176
    .line 1177
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1178
    .line 1179
    .line 1180
    move-result v4

    .line 1181
    if-nez v4, :cond_25

    .line 1182
    .line 1183
    goto :goto_1d

    .line 1184
    :cond_25
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1185
    .line 1186
    .line 1187
    move-result v4

    .line 1188
    const/16 v5, 0x20

    .line 1189
    .line 1190
    if-lt v4, v5, :cond_2a

    .line 1191
    .line 1192
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1193
    .line 1194
    .line 1195
    move-result v4

    .line 1196
    const/high16 v5, 0x100000

    .line 1197
    .line 1198
    if-gt v4, v5, :cond_2a

    .line 1199
    .line 1200
    iget-boolean v4, v1, Lׅ/bo0;->А:Z

    .line 1201
    .line 1202
    if-nez v4, :cond_26

    .line 1203
    .line 1204
    const/4 v4, 0x1

    .line 1205
    invoke-static {v0, v1, v4}, Lׅ/do0;->P(Landroid/database/sqlite/SQLiteDatabase;Lׅ/bo0;Z)V

    .line 1206
    .line 1207
    .line 1208
    :cond_26
    new-instance v0, Lׅ/sn0;

    .line 1209
    .line 1210
    invoke-direct {v0}, Lׅ/sn0;-><init>()V

    .line 1211
    .line 1212
    .line 1213
    new-instance v4, Lׅ/xo0;

    .line 1214
    .line 1215
    invoke-direct {v4, v2}, Lׅ/xo0;-><init>(Ljava/lang/String;)V

    .line 1216
    .line 1217
    .line 1218
    new-instance v5, Ljava/io/BufferedReader;

    .line 1219
    .line 1220
    new-instance v6, Ljava/io/StringReader;

    .line 1221
    .line 1222
    invoke-direct {v6, v3}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 1223
    .line 1224
    .line 1225
    invoke-direct {v5, v6}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 1226
    .line 1227
    .line 1228
    const/4 v6, 0x0

    .line 1229
    invoke-virtual {v0, v5, v6, v4, v6}, Lׅ/sn0;->A(Ljava/io/BufferedReader;ZLׅ/yo0;Z)Lׅ/rn0;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v0

    .line 1233
    instance-of v4, v0, Lׅ/pn0;

    .line 1234
    .line 1235
    if-eqz v4, :cond_27

    .line 1236
    .line 1237
    check-cast v0, Lׅ/pn0;

    .line 1238
    .line 1239
    goto :goto_1b

    .line 1240
    :cond_27
    const/4 v0, 0x0

    .line 1241
    :goto_1b
    if-eqz v0, :cond_28

    .line 1242
    .line 1243
    iget-object v8, v0, Lׅ/pn0;->В:Lׅ/yn0;

    .line 1244
    .line 1245
    goto :goto_1c

    .line 1246
    :cond_28
    const/4 v8, 0x0

    .line 1247
    :goto_1c
    iput-object v8, v1, Lׅ/bo0;->О:Lׅ/yn0;

    .line 1248
    .line 1249
    if-eqz v8, :cond_29

    .line 1250
    .line 1251
    goto :goto_1f

    .line 1252
    :cond_29
    new-instance v0, Lׅ/xo0;

    .line 1253
    .line 1254
    invoke-direct {v0, v2}, Lׅ/xo0;-><init>(Ljava/lang/String;)V

    .line 1255
    .line 1256
    .line 1257
    invoke-static {v3, v0}, Lׅ/do0;->Р(Ljava/lang/String;Lׅ/yo0;)Lׅ/yn0;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v0

    .line 1261
    iput-object v0, v1, Lׅ/bo0;->О:Lׅ/yn0;

    .line 1262
    .line 1263
    goto :goto_1f

    .line 1264
    :cond_2a
    :goto_1d
    iget-boolean v2, v1, Lׅ/bo0;->А:Z

    .line 1265
    .line 1266
    if-eqz v2, :cond_2b

    .line 1267
    .line 1268
    const/4 v3, 0x0

    .line 1269
    invoke-static {v0, v1, v3}, Lׅ/do0;->P(Landroid/database/sqlite/SQLiteDatabase;Lׅ/bo0;Z)V

    .line 1270
    .line 1271
    .line 1272
    :cond_2b
    :goto_1e
    const/4 v7, 0x0

    .line 1273
    :goto_1f
    return-object v7

    .line 1274
    :pswitch_2
    move-object/from16 v33, v6

    .line 1275
    .line 1276
    move-object/from16 v27, v12

    .line 1277
    .line 1278
    const/16 v21, 0x4

    .line 1279
    .line 1280
    const/16 v22, 0x5

    .line 1281
    .line 1282
    move-object/from16 v0, p1

    .line 1283
    .line 1284
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 1285
    .line 1286
    move-object/from16 v1, p2

    .line 1287
    .line 1288
    check-cast v1, Lׅ/fo0;

    .line 1289
    .line 1290
    move-object/from16 v1, p3

    .line 1291
    .line 1292
    check-cast v1, Lׅ/bo0;

    .line 1293
    .line 1294
    check-cast v9, Lׅ/do0;

    .line 1295
    .line 1296
    const-string v2, "resolveLrcFile plain-text parser failed lrcPath="

    .line 1297
    .line 1298
    const-string v3, "resolveLrcFile parser failed lrcPath="

    .line 1299
    .line 1300
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1301
    .line 1302
    .line 1303
    iget-object v4, v1, Lׅ/bo0;->y:Ljava/lang/String;

    .line 1304
    .line 1305
    iget-wide v5, v1, Lׅ/bo0;->A:J

    .line 1306
    .line 1307
    const-wide/16 v10, 0x0

    .line 1308
    .line 1309
    cmp-long v8, v5, v10

    .line 1310
    .line 1311
    if-eqz v8, :cond_2c

    .line 1312
    .line 1313
    if-eqz v4, :cond_2c

    .line 1314
    .line 1315
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1316
    .line 1317
    .line 1318
    move-result v5

    .line 1319
    if-nez v5, :cond_2d

    .line 1320
    .line 1321
    :cond_2c
    const/4 v3, 0x0

    .line 1322
    goto/16 :goto_28

    .line 1323
    .line 1324
    :cond_2d
    new-instance v34, Lׅ/sn0;

    .line 1325
    .line 1326
    invoke-direct/range {v34 .. v34}, Lׅ/sn0;-><init>()V

    .line 1327
    .line 1328
    .line 1329
    new-instance v36, Lׅ/gk1;

    .line 1330
    .line 1331
    invoke-direct/range {v36 .. v36}, Lׅ/gk1;-><init>()V

    .line 1332
    .line 1333
    .line 1334
    :try_start_b
    iget-object v5, v9, Lׅ/nc;->H:Ljava/lang/Object;

    .line 1335
    .line 1336
    check-cast v5, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 1337
    .line 1338
    invoke-virtual {v5}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v35

    .line 1342
    invoke-static/range {v35 .. v35}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 1343
    .line 1344
    .line 1345
    iget-boolean v5, v1, Lׅ/bo0;->x:Z
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_a

    .line 1346
    .line 1347
    if-nez v5, :cond_2f

    .line 1348
    .line 1349
    :try_start_c
    sget-object v5, Lׅ/p20;->d2:Lׅ/mt1;

    .line 1350
    .line 1351
    iget-boolean v5, v5, Lׅ/hh;->А:Z
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 1352
    .line 1353
    if-eqz v5, :cond_2e

    .line 1354
    .line 1355
    goto :goto_21

    .line 1356
    :cond_2e
    const/16 v38, 0x0

    .line 1357
    .line 1358
    :goto_20
    const/4 v9, 0x0

    .line 1359
    goto :goto_22

    .line 1360
    :catchall_8
    move-exception v0

    .line 1361
    move-object v1, v0

    .line 1362
    move-object/from16 v6, v36

    .line 1363
    .line 1364
    goto/16 :goto_29

    .line 1365
    .line 1366
    :cond_2f
    :goto_21
    const/16 v38, 0x1

    .line 1367
    .line 1368
    goto :goto_20

    .line 1369
    :goto_22
    :try_start_d
    iput-object v9, v1, Lׅ/bo0;->О:Lׅ/yn0;

    .line 1370
    .line 1371
    const/16 v39, 0x0

    .line 1372
    .line 1373
    const/16 v40, 0x0

    .line 1374
    .line 1375
    move-object/from16 v37, v4

    .line 1376
    .line 1377
    invoke-virtual/range {v34 .. v40}, Lׅ/sn0;->А(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;ZZZ)Lׅ/rn0;

    .line 1378
    .line 1379
    .line 1380
    move-result-object v4
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    .line 1381
    move-object/from16 v8, v35

    .line 1382
    .line 1383
    move-object/from16 v6, v36

    .line 1384
    .line 1385
    move-object/from16 v5, v37

    .line 1386
    .line 1387
    move/from16 v9, v38

    .line 1388
    .line 1389
    :try_start_e
    instance-of v10, v4, Lׅ/pn0;

    .line 1390
    .line 1391
    if-eqz v10, :cond_30

    .line 1392
    .line 1393
    check-cast v4, Lׅ/pn0;

    .line 1394
    .line 1395
    iget-object v0, v4, Lׅ/pn0;->В:Lׅ/yn0;

    .line 1396
    .line 1397
    iput-object v0, v1, Lׅ/bo0;->О:Lׅ/yn0;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 1398
    .line 1399
    const/4 v3, 0x0

    .line 1400
    :goto_23
    invoke-static {v6, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1401
    .line 1402
    .line 1403
    goto/16 :goto_2a

    .line 1404
    .line 1405
    :catchall_9
    move-exception v0

    .line 1406
    :goto_24
    move-object v1, v0

    .line 1407
    goto/16 :goto_29

    .line 1408
    .line 1409
    :cond_30
    :try_start_f
    sget-object v10, Lׅ/ya0;->В:Lׅ/ya0;

    .line 1410
    .line 1411
    invoke-virtual {v4, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1412
    .line 1413
    .line 1414
    move-result v11
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    .line 1415
    const-string v12, "LyricsChain2"

    .line 1416
    .line 1417
    if-nez v11, :cond_33

    .line 1418
    .line 1419
    :try_start_10
    instance-of v0, v4, Lׅ/on0;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    .line 1420
    .line 1421
    if-eqz v0, :cond_31

    .line 1422
    .line 1423
    :goto_25
    const/4 v9, 0x0

    .line 1424
    invoke-static {v6, v9}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1425
    .line 1426
    .line 1427
    :goto_26
    const/4 v7, 0x0

    .line 1428
    goto/16 :goto_2a

    .line 1429
    .line 1430
    :cond_31
    :try_start_11
    instance-of v0, v4, Lׅ/qn0;

    .line 1431
    .line 1432
    if-eqz v0, :cond_32

    .line 1433
    .line 1434
    invoke-virtual {v3, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1435
    .line 1436
    .line 1437
    move-result-object v0

    .line 1438
    check-cast v4, Lׅ/qn0;

    .line 1439
    .line 1440
    iget-object v1, v4, Lׅ/qn0;->В:Ljava/lang/Exception;

    .line 1441
    .line 1442
    invoke-static {v12, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_9

    .line 1443
    .line 1444
    .line 1445
    const/4 v3, 0x0

    .line 1446
    :goto_27
    invoke-static {v6, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1447
    .line 1448
    .line 1449
    goto :goto_26

    .line 1450
    :cond_32
    :try_start_12
    new-instance v0, Lׅ/zm;

    .line 1451
    .line 1452
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1453
    .line 1454
    .line 1455
    throw v0

    .line 1456
    :cond_33
    invoke-static {v8, v6, v5, v9}, Lׅ/do0;->Н(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;Z)Lׅ/rn0;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v3

    .line 1460
    instance-of v4, v3, Lׅ/pn0;

    .line 1461
    .line 1462
    if-eqz v4, :cond_34

    .line 1463
    .line 1464
    check-cast v3, Lׅ/pn0;

    .line 1465
    .line 1466
    iget-object v0, v3, Lׅ/pn0;->В:Lׅ/yn0;

    .line 1467
    .line 1468
    iput-object v0, v1, Lׅ/bo0;->О:Lׅ/yn0;

    .line 1469
    .line 1470
    const/4 v3, 0x0

    .line 1471
    goto :goto_23

    .line 1472
    :cond_34
    invoke-virtual {v3, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1473
    .line 1474
    .line 1475
    move-result v4

    .line 1476
    if-nez v4, :cond_37

    .line 1477
    .line 1478
    instance-of v0, v3, Lׅ/on0;

    .line 1479
    .line 1480
    if-eqz v0, :cond_35

    .line 1481
    .line 1482
    goto :goto_25

    .line 1483
    :cond_35
    instance-of v0, v3, Lׅ/qn0;

    .line 1484
    .line 1485
    if-eqz v0, :cond_36

    .line 1486
    .line 1487
    invoke-virtual {v2, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v0

    .line 1491
    check-cast v3, Lׅ/qn0;

    .line 1492
    .line 1493
    iget-object v1, v3, Lׅ/qn0;->В:Ljava/lang/Exception;

    .line 1494
    .line 1495
    invoke-static {v12, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1496
    .line 1497
    .line 1498
    const/4 v3, 0x0

    .line 1499
    goto :goto_27

    .line 1500
    :cond_36
    new-instance v0, Lׅ/zm;

    .line 1501
    .line 1502
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1503
    .line 1504
    .line 1505
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 1506
    :cond_37
    const/4 v3, 0x0

    .line 1507
    invoke-static {v6, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1508
    .line 1509
    .line 1510
    const/4 v2, 0x5

    .line 1511
    new-array v2, v2, [Ljava/lang/CharSequence;

    .line 1512
    .line 1513
    const-string v4, "DELETE FROM"

    .line 1514
    .line 1515
    const/16 v28, 0x0

    .line 1516
    .line 1517
    aput-object v4, v2, v28

    .line 1518
    .line 1519
    const-string v4, "lrc_files"

    .line 1520
    .line 1521
    const/16 v23, 0x1

    .line 1522
    .line 1523
    aput-object v4, v2, v23

    .line 1524
    .line 1525
    const/16 v24, 0x2

    .line 1526
    .line 1527
    aput-object v27, v2, v24

    .line 1528
    .line 1529
    aput-object v33, v2, v16

    .line 1530
    .line 1531
    aput-object v13, v2, v21

    .line 1532
    .line 1533
    invoke-static {v2}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 1534
    .line 1535
    .line 1536
    move-result-object v2

    .line 1537
    iget-wide v4, v1, Lׅ/bo0;->A:J

    .line 1538
    .line 1539
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 1540
    .line 1541
    .line 1542
    move-result-object v1

    .line 1543
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1544
    .line 1545
    .line 1546
    move-result-object v1

    .line 1547
    invoke-virtual {v0, v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 1548
    .line 1549
    .line 1550
    :goto_28
    move-object v7, v3

    .line 1551
    goto :goto_2a

    .line 1552
    :catchall_a
    move-exception v0

    .line 1553
    move-object/from16 v6, v36

    .line 1554
    .line 1555
    goto/16 :goto_24

    .line 1556
    .line 1557
    :goto_29
    :try_start_13
    throw v1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_b

    .line 1558
    :catchall_b
    move-exception v0

    .line 1559
    invoke-static {v6, v1}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1560
    .line 1561
    .line 1562
    throw v0

    .line 1563
    :goto_2a
    return-object v7

    .line 1564
    nop

    .line 1565
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
