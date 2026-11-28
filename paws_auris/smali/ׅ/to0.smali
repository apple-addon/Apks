.class public final synthetic Lׅ/to0;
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
    iput p2, p0, Lׅ/to0;->B:I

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
    .locals 40

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/to0;->B:I

    .line 4
    .line 5
    const-string v6, "_id"

    .line 6
    .line 7
    sget-object v7, Lׅ/ks;->A:Lׅ/ks;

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
    check-cast v0, Lׅ/wo0;

    .line 37
    .line 38
    const/16 v22, 0x5

    .line 39
    .line 40
    move-object/from16 v14, p3

    .line 41
    .line 42
    check-cast v14, Lׅ/so0;

    .line 43
    .line 44
    check-cast v9, Lׅ/uo0;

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
    iget-object v4, v9, Lׅ/oc;->H:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v4, Lcom/auris/audioplayer/rest/RestProvider;

    .line 55
    .line 56
    const-string v5, "LyricsChain2"

    .line 57
    .line 58
    iget-object v3, v14, Lׅ/so0;->у:Ljava/lang/String;

    .line 59
    .line 60
    move-object/from16 v27, v12

    .line 61
    .line 62
    iget-wide v11, v14, Lׅ/so0;->В:J

    .line 63
    .line 64
    const-wide/16 v29, -0x2

    .line 65
    .line 66
    if-eqz v3, :cond_2

    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result v31

    .line 72
    if-nez v31, :cond_0

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    const/16 v2, 0x20

    .line 80
    .line 81
    if-lt v8, v2, :cond_2

    .line 82
    .line 83
    iget v2, v14, Lׅ/so0;->Х:I

    .line 84
    .line 85
    const/16 v8, 0x17

    .line 86
    .line 87
    if-eq v2, v8, :cond_1

    .line 88
    .line 89
    cmp-long v2, v11, v29

    .line 90
    .line 91
    if-nez v2, :cond_3

    .line 92
    .line 93
    :cond_1
    iget-wide v1, v14, Lׅ/so0;->р:J

    .line 94
    .line 95
    move-wide/from16 p1, v1

    .line 96
    .line 97
    iget-wide v1, v14, Lׅ/so0;->p:J

    .line 98
    .line 99
    cmp-long v8, p1, v1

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
    iget-wide v1, v14, Lׅ/so0;->х:J

    .line 105
    .line 106
    const-wide/16 v33, 0x0

    .line 107
    .line 108
    cmp-long v8, v1, v33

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
    new-instance v0, Lׅ/jo0;

    .line 116
    .line 117
    invoke-direct {v0}, Lׅ/jo0;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v9, v14}, Lׅ/uo0;->H(Lׅ/so0;)Lׅ/np0;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iget v2, v14, Lׅ/so0;->Х:I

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
    invoke-virtual {v0, v2, v4, v1, v10}, Lׅ/jo0;->A(Ljava/io/BufferedReader;ZLׅ/pp0;Z)Lׅ/io0;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    instance-of v1, v0, Lׅ/go0;

    .line 149
    .line 150
    if-eqz v1, :cond_6

    .line 151
    .line 152
    check-cast v0, Lׅ/go0;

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
    iget-object v8, v0, Lׅ/go0;->B:Lׅ/po0;

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_7
    const/4 v8, 0x0

    .line 162
    :goto_3
    iput-object v8, v14, Lׅ/so0;->О:Lׅ/po0;

    .line 163
    .line 164
    if-eqz v8, :cond_8

    .line 165
    .line 166
    goto/16 :goto_e

    .line 167
    .line 168
    :cond_8
    invoke-virtual {v9, v14}, Lׅ/uo0;->H(Lׅ/so0;)Lׅ/np0;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-static {v3, v0}, Lׅ/uo0;->Р(Ljava/lang/String;Lׅ/pp0;)Lׅ/po0;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iput-object v0, v14, Lׅ/so0;->О:Lׅ/po0;

    .line 177
    .line 178
    goto/16 :goto_e

    .line 179
    .line 180
    :cond_9
    :goto_4
    iget-wide v1, v14, Lׅ/so0;->К:J

    .line 181
    .line 182
    sget-object v7, Lׅ/ks;->x:Lׅ/ks;

    .line 183
    .line 184
    cmp-long v3, v1, v33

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
    iget-wide v8, v14, Lׅ/so0;->К:J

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
    goto/16 :goto_e

    .line 202
    .line 203
    :cond_a
    iget-boolean v0, v0, Lׅ/wo0;->a:Z

    .line 204
    .line 205
    sget-object v1, Lׅ/ks;->X:Lׅ/ks;

    .line 206
    .line 207
    if-eqz v0, :cond_16

    .line 208
    .line 209
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 210
    .line 211
    const-string v2, "com.auris.audioplayer.ACTION_NEED_LYRICS"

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
    goto :goto_9

    .line 273
    :cond_c
    :goto_5
    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    if-eqz v2, :cond_11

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
    goto :goto_8

    .line 294
    :cond_e
    cmp-long v2, v11, v29

    .line 295
    .line 296
    if-nez v2, :cond_f

    .line 297
    .line 298
    invoke-virtual {v4}, Lcom/auris/audioplayer/rest/RestProvider;->B()Lׅ/mg1;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    invoke-virtual {v2}, Lׅ/mg1;->getRawFiles()Lׅ/xi1;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    invoke-static {v4, v11, v12, v2}, Lׅ/qq0;->D(Lcom/auris/audioplayer/rest/RestProvider;JLׅ/tf1;)Lׅ/z22;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    goto :goto_7

    .line 311
    :cond_f
    cmp-long v2, v11, v33

    .line 312
    .line 313
    if-gtz v2, :cond_10

    .line 314
    .line 315
    const/4 v2, 0x0

    .line 316
    goto :goto_7

    .line 317
    :cond_10
    invoke-virtual {v4}, Lcom/auris/audioplayer/rest/RestProvider;->B()Lׅ/mg1;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    invoke-virtual {v2}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    invoke-static {v4, v11, v12, v2}, Lׅ/qq0;->D(Lcom/auris/audioplayer/rest/RestProvider;JLׅ/tf1;)Lׅ/z22;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    :goto_7
    if-nez v2, :cond_12

    .line 330
    .line 331
    :cond_11
    :goto_8
    const/4 v0, 0x0

    .line 332
    goto :goto_a

    .line 333
    :cond_12
    new-instance v3, Landroid/os/Bundle;

    .line 334
    .line 335
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 336
    .line 337
    .line 338
    sget-boolean v8, Lׅ/g30;->t:Z

    .line 339
    .line 340
    iget-object v8, v2, Lׅ/z22;->e0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 341
    .line 342
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 343
    .line 344
    .line 345
    move-result v8

    .line 346
    const/4 v9, 0x0

    .line 347
    invoke-static {v2, v9, v3, v8}, Lׅ/yu0;->H(Lׅ/z22;Ljava/lang/String;Landroid/os/Bundle;I)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v0, v3}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 351
    .line 352
    .line 353
    goto :goto_a

    .line 354
    :goto_9
    invoke-static {v5, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 355
    .line 356
    .line 357
    goto :goto_8

    .line 358
    :goto_a
    if-eqz v0, :cond_16

    .line 359
    .line 360
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 361
    .line 362
    .line 363
    move-result-wide v1

    .line 364
    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    if-eqz v3, :cond_13

    .line 369
    .line 370
    invoke-virtual {v3}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v8

    .line 374
    goto :goto_b

    .line 375
    :cond_13
    const/4 v8, 0x0

    .line 376
    :goto_b
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    iget-object v3, v14, Lׅ/so0;->B:Lׅ/tf1;

    .line 380
    .line 381
    invoke-virtual {v3}, Lׅ/uf1;->l()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    move-object/from16 p2, v3

    .line 386
    .line 387
    move-object/from16 p1, v4

    .line 388
    .line 389
    iget-wide v3, v14, Lׅ/so0;->х:J

    .line 390
    .line 391
    const-string v9, ","

    .line 392
    .line 393
    const-string v29, "SET"

    .line 394
    .line 395
    const-string v30, "UPDATE"

    .line 396
    .line 397
    const-string v31, "cached_lyrics.updated_at"

    .line 398
    .line 399
    const-string v32, "cached_lyrics.created_by_pak"

    .line 400
    .line 401
    const-string v35, "cached_lyrics_loading_started_at"

    .line 402
    .line 403
    cmp-long v36, v3, v33

    .line 404
    .line 405
    if-eqz v36, :cond_14

    .line 406
    .line 407
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 408
    .line 409
    .line 410
    :try_start_1
    invoke-static/range {v35 .. v35}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v33

    .line 414
    move-wide/from16 v37, v3

    .line 415
    .line 416
    const/16 v3, 0x8

    .line 417
    .line 418
    new-array v4, v3, [Ljava/lang/CharSequence;

    .line 419
    .line 420
    const/16 v28, 0x0

    .line 421
    .line 422
    aput-object v30, v4, v28

    .line 423
    .line 424
    aput-object p2, v4, v23

    .line 425
    .line 426
    aput-object v29, v4, v24

    .line 427
    .line 428
    aput-object v33, v4, v16

    .line 429
    .line 430
    aput-object v13, v4, v21

    .line 431
    .line 432
    aput-object v27, v4, v22

    .line 433
    .line 434
    aput-object v6, v4, v20

    .line 435
    .line 436
    aput-object v13, v4, v19

    .line 437
    .line 438
    invoke-static {v4}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v3

    .line 442
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v11

    .line 450
    filled-new-array {v4, v11}, [Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v4

    .line 454
    invoke-virtual {v15, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 455
    .line 456
    .line 457
    invoke-static/range {v32 .. v32}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v3

    .line 461
    invoke-static/range {v31 .. v31}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v4

    .line 465
    const/16 v11, 0xb

    .line 466
    .line 467
    new-array v11, v11, [Ljava/lang/CharSequence;

    .line 468
    .line 469
    const/16 v28, 0x0

    .line 470
    .line 471
    aput-object v30, v11, v28

    .line 472
    .line 473
    const-string v12, "cached_lyrics"

    .line 474
    .line 475
    aput-object v12, v11, v23

    .line 476
    .line 477
    aput-object v29, v11, v24

    .line 478
    .line 479
    aput-object v3, v11, v16

    .line 480
    .line 481
    aput-object v13, v11, v21

    .line 482
    .line 483
    aput-object v9, v11, v22

    .line 484
    .line 485
    aput-object v4, v11, v20

    .line 486
    .line 487
    aput-object v13, v11, v19

    .line 488
    .line 489
    const/16 v26, 0x8

    .line 490
    .line 491
    aput-object v27, v11, v26

    .line 492
    .line 493
    aput-object v6, v11, v18

    .line 494
    .line 495
    aput-object v13, v11, v17

    .line 496
    .line 497
    invoke-static {v11}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v3

    .line 501
    invoke-static/range {v37 .. v38}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v4

    .line 505
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v6

    .line 509
    filled-new-array {v4, v6, v8}, [Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v4

    .line 513
    invoke-virtual {v15, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 517
    .line 518
    .line 519
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 520
    .line 521
    .line 522
    goto/16 :goto_d

    .line 523
    .line 524
    :catchall_1
    move-exception v0

    .line 525
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 526
    .line 527
    .line 528
    throw v0

    .line 529
    :cond_14
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 530
    .line 531
    .line 532
    :try_start_2
    const-string v3, "cached_lyrics.created_at"

    .line 533
    .line 534
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v3

    .line 538
    invoke-static/range {v31 .. v31}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v4

    .line 542
    invoke-static/range {v32 .. v32}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v31

    .line 546
    move-object/from16 p3, v3

    .line 547
    .line 548
    const/16 v3, 0x11

    .line 549
    .line 550
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 551
    .line 552
    const-string v32, "INSERT INTO"

    .line 553
    .line 554
    const/16 v28, 0x0

    .line 555
    .line 556
    aput-object v32, v3, v28

    .line 557
    .line 558
    const-string v32, "cached_lyrics"

    .line 559
    .line 560
    aput-object v32, v3, v23

    .line 561
    .line 562
    const-string v32, "("

    .line 563
    .line 564
    aput-object v32, v3, v24

    .line 565
    .line 566
    aput-object p3, v3, v16

    .line 567
    .line 568
    aput-object v9, v3, v21

    .line 569
    .line 570
    aput-object v4, v3, v22

    .line 571
    .line 572
    aput-object v9, v3, v20

    .line 573
    .line 574
    aput-object v31, v3, v19

    .line 575
    .line 576
    const-string v4, ")"

    .line 577
    .line 578
    const/16 v26, 0x8

    .line 579
    .line 580
    aput-object v4, v3, v26

    .line 581
    .line 582
    const-string v31, "VALUES"

    .line 583
    .line 584
    aput-object v31, v3, v18

    .line 585
    .line 586
    aput-object v32, v3, v17

    .line 587
    .line 588
    const-string v31, "?"

    .line 589
    .line 590
    const/16 v25, 0xb

    .line 591
    .line 592
    aput-object v31, v3, v25

    .line 593
    .line 594
    const/16 v32, 0xc

    .line 595
    .line 596
    aput-object v9, v3, v32

    .line 597
    .line 598
    const/16 v32, 0xd

    .line 599
    .line 600
    aput-object v31, v3, v32

    .line 601
    .line 602
    const/16 v32, 0xe

    .line 603
    .line 604
    aput-object v9, v3, v32

    .line 605
    .line 606
    const/16 v32, 0xf

    .line 607
    .line 608
    aput-object v31, v3, v32

    .line 609
    .line 610
    const/16 v31, 0x10

    .line 611
    .line 612
    aput-object v4, v3, v31

    .line 613
    .line 614
    invoke-static {v3}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v3

    .line 618
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 619
    .line 620
    .line 621
    move-result-object v4

    .line 622
    move-object/from16 v32, v6

    .line 623
    .line 624
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v6

    .line 628
    filled-new-array {v4, v6, v8}, [Ljava/lang/String;

    .line 629
    .line 630
    .line 631
    move-result-object v4

    .line 632
    invoke-static {v15, v5, v3, v4}, Lׅ/qq0;->р(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)J

    .line 633
    .line 634
    .line 635
    move-result-wide v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 636
    cmp-long v6, v3, v33

    .line 637
    .line 638
    if-gtz v6, :cond_15

    .line 639
    .line 640
    :goto_c
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 641
    .line 642
    .line 643
    goto :goto_d

    .line 644
    :cond_15
    :try_start_3
    const-string v6, "cached_lyrics_id"

    .line 645
    .line 646
    invoke-static {v6}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v6

    .line 650
    invoke-static/range {v35 .. v35}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v8

    .line 654
    move-wide/from16 v33, v3

    .line 655
    .line 656
    const/16 v3, 0xb

    .line 657
    .line 658
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 659
    .line 660
    const/16 v28, 0x0

    .line 661
    .line 662
    aput-object v30, v3, v28

    .line 663
    .line 664
    aput-object p2, v3, v23

    .line 665
    .line 666
    aput-object v29, v3, v24

    .line 667
    .line 668
    aput-object v6, v3, v16

    .line 669
    .line 670
    aput-object v13, v3, v21

    .line 671
    .line 672
    aput-object v9, v3, v22

    .line 673
    .line 674
    aput-object v8, v3, v20

    .line 675
    .line 676
    aput-object v13, v3, v19

    .line 677
    .line 678
    const/16 v26, 0x8

    .line 679
    .line 680
    aput-object v27, v3, v26

    .line 681
    .line 682
    aput-object v32, v3, v18

    .line 683
    .line 684
    aput-object v13, v3, v17

    .line 685
    .line 686
    invoke-static {v3}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v3

    .line 690
    invoke-static/range {v33 .. v34}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 691
    .line 692
    .line 693
    move-result-object v4

    .line 694
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 695
    .line 696
    .line 697
    move-result-object v6

    .line 698
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 699
    .line 700
    .line 701
    move-result-object v8

    .line 702
    filled-new-array {v4, v6, v8}, [Ljava/lang/String;

    .line 703
    .line 704
    .line 705
    move-result-object v4

    .line 706
    invoke-virtual {v15, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 707
    .line 708
    .line 709
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 710
    .line 711
    .line 712
    goto :goto_c

    .line 713
    :goto_d
    iput-wide v1, v14, Lׅ/so0;->К:J

    .line 714
    .line 715
    :try_start_4
    invoke-virtual/range {p1 .. p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 716
    .line 717
    .line 718
    move-result-object v1

    .line 719
    if-eqz v1, :cond_17

    .line 720
    .line 721
    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 722
    .line 723
    .line 724
    goto :goto_e

    .line 725
    :catchall_2
    move-exception v0

    .line 726
    invoke-static {v5, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 727
    .line 728
    .line 729
    goto :goto_e

    .line 730
    :catchall_3
    move-exception v0

    .line 731
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 732
    .line 733
    .line 734
    throw v0

    .line 735
    :cond_16
    move-object v7, v1

    .line 736
    :cond_17
    :goto_e
    return-object v7

    .line 737
    :pswitch_0
    move-object/from16 v27, v12

    .line 738
    .line 739
    const/16 v21, 0x4

    .line 740
    .line 741
    const/16 v22, 0x5

    .line 742
    .line 743
    const/16 v23, 0x1

    .line 744
    .line 745
    const/16 v24, 0x2

    .line 746
    .line 747
    move-object/from16 v0, p1

    .line 748
    .line 749
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 750
    .line 751
    move-object/from16 v1, p2

    .line 752
    .line 753
    check-cast v1, Lׅ/wo0;

    .line 754
    .line 755
    move-object/from16 v1, p3

    .line 756
    .line 757
    check-cast v1, Lׅ/so0;

    .line 758
    .line 759
    check-cast v9, Lׅ/uo0;

    .line 760
    .line 761
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 762
    .line 763
    .line 764
    iget-object v2, v1, Lׅ/so0;->H:Ljava/lang/String;

    .line 765
    .line 766
    if-eqz v2, :cond_21

    .line 767
    .line 768
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 769
    .line 770
    .line 771
    move-result v2

    .line 772
    if-eqz v2, :cond_18

    .line 773
    .line 774
    goto/16 :goto_18

    .line 775
    .line 776
    :cond_18
    iget-object v2, v1, Lׅ/so0;->P:Ljava/lang/String;

    .line 777
    .line 778
    if-eqz v2, :cond_21

    .line 779
    .line 780
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 781
    .line 782
    .line 783
    move-result v2

    .line 784
    if-eqz v2, :cond_19

    .line 785
    .line 786
    goto/16 :goto_18

    .line 787
    .line 788
    :cond_19
    const/4 v2, 0x2

    .line 789
    new-array v3, v2, [Ljava/lang/CharSequence;

    .line 790
    .line 791
    const-string v2, "lrc_files.folder_path||lrc_files.simple_filename||lrc_files.extension"

    .line 792
    .line 793
    const/16 v28, 0x0

    .line 794
    .line 795
    aput-object v2, v3, v28

    .line 796
    .line 797
    const-string v2, "lrc_files.is_utf8"

    .line 798
    .line 799
    aput-object v2, v3, v23

    .line 800
    .line 801
    invoke-static {v3}, Lׅ/vs;->В([Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 802
    .line 803
    .line 804
    move-result-object v2

    .line 805
    const/16 v3, 0x16

    .line 806
    .line 807
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 808
    .line 809
    aput-object v2, v3, v28

    .line 810
    .line 811
    const-string v2, "FROM"

    .line 812
    .line 813
    aput-object v2, v3, v23

    .line 814
    .line 815
    const-string v2, "lrc_files"

    .line 816
    .line 817
    const/16 v24, 0x2

    .line 818
    .line 819
    aput-object v2, v3, v24

    .line 820
    .line 821
    aput-object v27, v3, v16

    .line 822
    .line 823
    const-string v2, "lrc_files.title"

    .line 824
    .line 825
    aput-object v2, v3, v21

    .line 826
    .line 827
    aput-object v13, v3, v22

    .line 828
    .line 829
    const-string v2, "COLLATE NOCASE"

    .line 830
    .line 831
    aput-object v2, v3, v20

    .line 832
    .line 833
    const-string v4, "AND"

    .line 834
    .line 835
    aput-object v4, v3, v19

    .line 836
    .line 837
    const-string v5, "lrc_files.artist"

    .line 838
    .line 839
    const/16 v26, 0x8

    .line 840
    .line 841
    aput-object v5, v3, v26

    .line 842
    .line 843
    aput-object v13, v3, v18

    .line 844
    .line 845
    aput-object v2, v3, v17

    .line 846
    .line 847
    const/16 v25, 0xb

    .line 848
    .line 849
    aput-object v4, v3, v25

    .line 850
    .line 851
    const-string v2, "("

    .line 852
    .line 853
    const/16 v4, 0xc

    .line 854
    .line 855
    aput-object v2, v3, v4

    .line 856
    .line 857
    const/16 v2, 0xd

    .line 858
    .line 859
    const-string v4, "lrc_files.album"

    .line 860
    .line 861
    aput-object v4, v3, v2

    .line 862
    .line 863
    const-string v2, "IS"

    .line 864
    .line 865
    const/16 v5, 0xe

    .line 866
    .line 867
    aput-object v2, v3, v5

    .line 868
    .line 869
    const-string v2, "NULL"

    .line 870
    .line 871
    const/16 v5, 0xf

    .line 872
    .line 873
    aput-object v2, v3, v5

    .line 874
    .line 875
    const-string v2, "OR"

    .line 876
    .line 877
    const/16 v5, 0x10

    .line 878
    .line 879
    aput-object v2, v3, v5

    .line 880
    .line 881
    const/16 v2, 0x11

    .line 882
    .line 883
    aput-object v4, v3, v2

    .line 884
    .line 885
    const/16 v2, 0x12

    .line 886
    .line 887
    aput-object v13, v3, v2

    .line 888
    .line 889
    const-string v2, ")"

    .line 890
    .line 891
    const/16 v4, 0x13

    .line 892
    .line 893
    aput-object v2, v3, v4

    .line 894
    .line 895
    const-string v2, "LIMIT"

    .line 896
    .line 897
    const/16 v4, 0x14

    .line 898
    .line 899
    aput-object v2, v3, v4

    .line 900
    .line 901
    const-string v2, "1"

    .line 902
    .line 903
    const/16 v4, 0x15

    .line 904
    .line 905
    aput-object v2, v3, v4

    .line 906
    .line 907
    iget-object v2, v1, Lׅ/so0;->H:Ljava/lang/String;

    .line 908
    .line 909
    iget-object v4, v1, Lׅ/so0;->P:Ljava/lang/String;

    .line 910
    .line 911
    filled-new-array {v2, v4}, [Ljava/lang/String;

    .line 912
    .line 913
    .line 914
    move-result-object v2

    .line 915
    const/16 v4, 0x16

    .line 916
    .line 917
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 918
    .line 919
    .line 920
    move-result-object v3

    .line 921
    check-cast v3, [Ljava/lang/CharSequence;

    .line 922
    .line 923
    invoke-static {v3}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v3

    .line 927
    invoke-virtual {v0, v3, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 928
    .line 929
    .line 930
    move-result-object v2

    .line 931
    if-eqz v2, :cond_21

    .line 932
    .line 933
    :try_start_5
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 934
    .line 935
    .line 936
    move-result v0

    .line 937
    if-eqz v0, :cond_20

    .line 938
    .line 939
    const/4 v3, 0x0

    .line 940
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 941
    .line 942
    .line 943
    move-result-object v13

    .line 944
    const/4 v3, 0x1

    .line 945
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 946
    .line 947
    .line 948
    move-result v0

    .line 949
    if-eqz v0, :cond_1a

    .line 950
    .line 951
    const/4 v0, 0x1

    .line 952
    goto :goto_f

    .line 953
    :cond_1a
    const/4 v0, 0x0

    .line 954
    :goto_f
    if-eqz v13, :cond_20

    .line 955
    .line 956
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 957
    .line 958
    .line 959
    move-result v3

    .line 960
    if-nez v3, :cond_1b

    .line 961
    .line 962
    goto :goto_17

    .line 963
    :cond_1b
    iget v3, v1, Lׅ/so0;->Х:I

    .line 964
    .line 965
    const/16 v8, 0x17

    .line 966
    .line 967
    if-ne v3, v8, :cond_1c

    .line 968
    .line 969
    const/16 v16, 0x1

    .line 970
    .line 971
    goto :goto_10

    .line 972
    :cond_1c
    const/16 v16, 0x0

    .line 973
    .line 974
    :goto_10
    new-instance v10, Lׅ/jo0;

    .line 975
    .line 976
    invoke-direct {v10}, Lׅ/jo0;-><init>()V

    .line 977
    .line 978
    .line 979
    new-instance v12, Lׅ/sl1;

    .line 980
    .line 981
    invoke-direct {v12}, Lׅ/sl1;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 982
    .line 983
    .line 984
    if-nez v0, :cond_1e

    .line 985
    .line 986
    :try_start_6
    sget-object v0, Lׅ/b40;->c2:Lׅ/xu1;

    .line 987
    .line 988
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 989
    .line 990
    if-eqz v0, :cond_1d

    .line 991
    .line 992
    goto :goto_13

    .line 993
    :cond_1d
    const/4 v14, 0x0

    .line 994
    :goto_11
    const/4 v3, 0x0

    .line 995
    goto :goto_14

    .line 996
    :goto_12
    move-object v1, v0

    .line 997
    goto :goto_16

    .line 998
    :cond_1e
    :goto_13
    const/4 v14, 0x1

    .line 999
    goto :goto_11

    .line 1000
    :goto_14
    iput-object v3, v1, Lׅ/so0;->О:Lׅ/po0;

    .line 1001
    .line 1002
    iget-object v0, v9, Lׅ/oc;->H:Ljava/lang/Object;

    .line 1003
    .line 1004
    check-cast v0, Lcom/auris/audioplayer/rest/RestProvider;

    .line 1005
    .line 1006
    invoke-virtual {v0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v11

    .line 1010
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 1011
    .line 1012
    .line 1013
    const/4 v15, 0x0

    .line 1014
    invoke-virtual/range {v10 .. v16}, Lׅ/jo0;->А(Landroid/content/Context;Lׅ/sl1;Ljava/lang/String;ZZZ)Lׅ/io0;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v0

    .line 1018
    instance-of v3, v0, Lׅ/go0;

    .line 1019
    .line 1020
    if-eqz v3, :cond_1f

    .line 1021
    .line 1022
    check-cast v0, Lׅ/go0;

    .line 1023
    .line 1024
    iget-object v0, v0, Lׅ/go0;->B:Lׅ/po0;

    .line 1025
    .line 1026
    iput-object v0, v1, Lׅ/so0;->О:Lׅ/po0;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 1027
    .line 1028
    :cond_1f
    const/4 v3, 0x0

    .line 1029
    goto :goto_15

    .line 1030
    :catchall_4
    move-exception v0

    .line 1031
    goto :goto_12

    .line 1032
    :goto_15
    :try_start_7
    invoke-static {v12, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1033
    .line 1034
    .line 1035
    iget-object v0, v1, Lׅ/so0;->О:Lׅ/po0;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 1036
    .line 1037
    if-eqz v0, :cond_20

    .line 1038
    .line 1039
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    .line 1040
    .line 1041
    .line 1042
    goto :goto_1a

    .line 1043
    :catchall_5
    move-exception v0

    .line 1044
    move-object v1, v0

    .line 1045
    goto :goto_19

    .line 1046
    :goto_16
    :try_start_8
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 1047
    :catchall_6
    move-exception v0

    .line 1048
    :try_start_9
    invoke-static {v12, v1}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1049
    .line 1050
    .line 1051
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 1052
    :cond_20
    :goto_17
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    .line 1053
    .line 1054
    .line 1055
    :cond_21
    :goto_18
    const/4 v7, 0x0

    .line 1056
    goto :goto_1a

    .line 1057
    :goto_19
    :try_start_a
    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 1058
    :catchall_7
    move-exception v0

    .line 1059
    invoke-static {v2, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1060
    .line 1061
    .line 1062
    throw v0

    .line 1063
    :goto_1a
    return-object v7

    .line 1064
    :pswitch_1
    move-object/from16 v0, p1

    .line 1065
    .line 1066
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 1067
    .line 1068
    move-object/from16 v1, p2

    .line 1069
    .line 1070
    check-cast v1, Lׅ/wo0;

    .line 1071
    .line 1072
    move-object/from16 v1, p3

    .line 1073
    .line 1074
    check-cast v1, Lׅ/so0;

    .line 1075
    .line 1076
    check-cast v9, Lׅ/uo0;

    .line 1077
    .line 1078
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1079
    .line 1080
    .line 1081
    iget-object v2, v1, Lׅ/so0;->X:Ljava/lang/String;

    .line 1082
    .line 1083
    if-eqz v2, :cond_2d

    .line 1084
    .line 1085
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1086
    .line 1087
    .line 1088
    move-result v3

    .line 1089
    if-nez v3, :cond_22

    .line 1090
    .line 1091
    goto/16 :goto_1f

    .line 1092
    .line 1093
    :cond_22
    new-instance v3, Lcom/auris/audioplayer/scanner/TagReader;

    .line 1094
    .line 1095
    iget-object v4, v9, Lׅ/oc;->H:Ljava/lang/Object;

    .line 1096
    .line 1097
    check-cast v4, Lcom/auris/audioplayer/rest/RestProvider;

    .line 1098
    .line 1099
    invoke-virtual {v4}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v4

    .line 1103
    invoke-direct {v3, v4}, Lcom/auris/audioplayer/scanner/TagReader;-><init>(Landroid/content/Context;)V

    .line 1104
    .line 1105
    .line 1106
    iget v4, v1, Lׅ/so0;->Х:I

    .line 1107
    .line 1108
    const/16 v5, 0x2000

    .line 1109
    .line 1110
    invoke-virtual {v3, v2, v4, v5}, Lcom/auris/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

    .line 1111
    .line 1112
    .line 1113
    iget-object v3, v3, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 1114
    .line 1115
    invoke-virtual {v3}, Lcom/auris/audioplayer/scanner/TagAndMeta;->hasLyrics()Z

    .line 1116
    .line 1117
    .line 1118
    move-result v4

    .line 1119
    if-eqz v4, :cond_2c

    .line 1120
    .line 1121
    iget-object v4, v3, Lcom/auris/audioplayer/scanner/TagAndMeta;->syncLyricsLines:[Ljava/lang/String;

    .line 1122
    .line 1123
    iget-object v5, v3, Lcom/auris/audioplayer/scanner/TagAndMeta;->syncLyricsTimestamps:[I

    .line 1124
    .line 1125
    if-eqz v4, :cond_26

    .line 1126
    .line 1127
    if-eqz v5, :cond_26

    .line 1128
    .line 1129
    array-length v6, v4

    .line 1130
    if-lez v6, :cond_26

    .line 1131
    .line 1132
    array-length v6, v4

    .line 1133
    array-length v8, v5

    .line 1134
    if-ne v6, v8, :cond_26

    .line 1135
    .line 1136
    iget-boolean v3, v1, Lׅ/so0;->А:Z

    .line 1137
    .line 1138
    if-nez v3, :cond_23

    .line 1139
    .line 1140
    const/4 v3, 0x1

    .line 1141
    invoke-static {v0, v1, v3}, Lׅ/uo0;->P(Landroid/database/sqlite/SQLiteDatabase;Lׅ/so0;Z)V

    .line 1142
    .line 1143
    .line 1144
    :cond_23
    array-length v0, v4

    .line 1145
    const/16 v3, 0x7d0

    .line 1146
    .line 1147
    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    .line 1148
    .line 1149
    .line 1150
    move-result v0

    .line 1151
    new-instance v3, Ljava/util/ArrayList;

    .line 1152
    .line 1153
    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 1154
    .line 1155
    .line 1156
    const/4 v11, 0x0

    .line 1157
    :goto_1b
    if-ge v11, v0, :cond_24

    .line 1158
    .line 1159
    new-instance v6, Lׅ/bp0;

    .line 1160
    .line 1161
    aget v8, v5, v11

    .line 1162
    .line 1163
    aget-object v9, v4, v11

    .line 1164
    .line 1165
    invoke-direct {v6, v8, v9}, Lׅ/bp0;-><init>(ILjava/lang/String;)V

    .line 1166
    .line 1167
    .line 1168
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1169
    .line 1170
    .line 1171
    add-int/lit8 v11, v11, 0x1

    .line 1172
    .line 1173
    goto :goto_1b

    .line 1174
    :cond_24
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1175
    .line 1176
    .line 1177
    move-result v0

    .line 1178
    const/4 v4, 0x1

    .line 1179
    if-le v0, v4, :cond_25

    .line 1180
    .line 1181
    new-instance v0, Lׅ/xx;

    .line 1182
    .line 1183
    const/16 v5, 0x8

    .line 1184
    .line 1185
    invoke-direct {v0, v5}, Lׅ/xx;-><init>(I)V

    .line 1186
    .line 1187
    .line 1188
    invoke-static {v3, v0}, Lkotlin/collections/CollectionsKt;->с(Ljava/util/ArrayList;Ljava/util/Comparator;)V

    .line 1189
    .line 1190
    .line 1191
    :cond_25
    new-instance v0, Lׅ/op0;

    .line 1192
    .line 1193
    invoke-direct {v0, v2}, Lׅ/op0;-><init>(Ljava/lang/String;)V

    .line 1194
    .line 1195
    .line 1196
    new-instance v2, Lׅ/po0;

    .line 1197
    .line 1198
    invoke-direct {v2, v3, v4, v0}, Lׅ/po0;-><init>(Ljava/util/ArrayList;ZLׅ/pp0;)V

    .line 1199
    .line 1200
    .line 1201
    iput-object v2, v1, Lׅ/so0;->О:Lׅ/po0;

    .line 1202
    .line 1203
    goto :goto_20

    .line 1204
    :cond_26
    iget-object v3, v3, Lcom/auris/audioplayer/scanner/TagAndMeta;->lyrics:Ljava/lang/String;

    .line 1205
    .line 1206
    if-eqz v3, :cond_2c

    .line 1207
    .line 1208
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1209
    .line 1210
    .line 1211
    move-result v4

    .line 1212
    if-nez v4, :cond_27

    .line 1213
    .line 1214
    goto :goto_1e

    .line 1215
    :cond_27
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1216
    .line 1217
    .line 1218
    move-result v4

    .line 1219
    const/16 v5, 0x20

    .line 1220
    .line 1221
    if-lt v4, v5, :cond_2c

    .line 1222
    .line 1223
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1224
    .line 1225
    .line 1226
    move-result v4

    .line 1227
    const/high16 v5, 0x100000

    .line 1228
    .line 1229
    if-gt v4, v5, :cond_2c

    .line 1230
    .line 1231
    iget-boolean v4, v1, Lׅ/so0;->А:Z

    .line 1232
    .line 1233
    if-nez v4, :cond_28

    .line 1234
    .line 1235
    const/4 v4, 0x1

    .line 1236
    invoke-static {v0, v1, v4}, Lׅ/uo0;->P(Landroid/database/sqlite/SQLiteDatabase;Lׅ/so0;Z)V

    .line 1237
    .line 1238
    .line 1239
    :cond_28
    new-instance v0, Lׅ/jo0;

    .line 1240
    .line 1241
    invoke-direct {v0}, Lׅ/jo0;-><init>()V

    .line 1242
    .line 1243
    .line 1244
    new-instance v4, Lׅ/op0;

    .line 1245
    .line 1246
    invoke-direct {v4, v2}, Lׅ/op0;-><init>(Ljava/lang/String;)V

    .line 1247
    .line 1248
    .line 1249
    new-instance v5, Ljava/io/BufferedReader;

    .line 1250
    .line 1251
    new-instance v6, Ljava/io/StringReader;

    .line 1252
    .line 1253
    invoke-direct {v6, v3}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 1254
    .line 1255
    .line 1256
    invoke-direct {v5, v6}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 1257
    .line 1258
    .line 1259
    const/4 v6, 0x0

    .line 1260
    invoke-virtual {v0, v5, v6, v4, v6}, Lׅ/jo0;->A(Ljava/io/BufferedReader;ZLׅ/pp0;Z)Lׅ/io0;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v0

    .line 1264
    instance-of v4, v0, Lׅ/go0;

    .line 1265
    .line 1266
    if-eqz v4, :cond_29

    .line 1267
    .line 1268
    check-cast v0, Lׅ/go0;

    .line 1269
    .line 1270
    goto :goto_1c

    .line 1271
    :cond_29
    const/4 v0, 0x0

    .line 1272
    :goto_1c
    if-eqz v0, :cond_2a

    .line 1273
    .line 1274
    iget-object v8, v0, Lׅ/go0;->B:Lׅ/po0;

    .line 1275
    .line 1276
    goto :goto_1d

    .line 1277
    :cond_2a
    const/4 v8, 0x0

    .line 1278
    :goto_1d
    iput-object v8, v1, Lׅ/so0;->О:Lׅ/po0;

    .line 1279
    .line 1280
    if-eqz v8, :cond_2b

    .line 1281
    .line 1282
    goto :goto_20

    .line 1283
    :cond_2b
    new-instance v0, Lׅ/op0;

    .line 1284
    .line 1285
    invoke-direct {v0, v2}, Lׅ/op0;-><init>(Ljava/lang/String;)V

    .line 1286
    .line 1287
    .line 1288
    invoke-static {v3, v0}, Lׅ/uo0;->Р(Ljava/lang/String;Lׅ/pp0;)Lׅ/po0;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v0

    .line 1292
    iput-object v0, v1, Lׅ/so0;->О:Lׅ/po0;

    .line 1293
    .line 1294
    goto :goto_20

    .line 1295
    :cond_2c
    :goto_1e
    iget-boolean v2, v1, Lׅ/so0;->А:Z

    .line 1296
    .line 1297
    if-eqz v2, :cond_2d

    .line 1298
    .line 1299
    const/4 v3, 0x0

    .line 1300
    invoke-static {v0, v1, v3}, Lׅ/uo0;->P(Landroid/database/sqlite/SQLiteDatabase;Lׅ/so0;Z)V

    .line 1301
    .line 1302
    .line 1303
    :cond_2d
    :goto_1f
    const/4 v7, 0x0

    .line 1304
    :goto_20
    return-object v7

    .line 1305
    :pswitch_2
    move-object/from16 v32, v6

    .line 1306
    .line 1307
    move-object/from16 v27, v12

    .line 1308
    .line 1309
    const/16 v21, 0x4

    .line 1310
    .line 1311
    const/16 v22, 0x5

    .line 1312
    .line 1313
    move-object/from16 v0, p1

    .line 1314
    .line 1315
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 1316
    .line 1317
    move-object/from16 v1, p2

    .line 1318
    .line 1319
    check-cast v1, Lׅ/wo0;

    .line 1320
    .line 1321
    move-object/from16 v1, p3

    .line 1322
    .line 1323
    check-cast v1, Lׅ/so0;

    .line 1324
    .line 1325
    check-cast v9, Lׅ/uo0;

    .line 1326
    .line 1327
    const-string v2, "resolveLrcFile plain-text parser failed lrcPath="

    .line 1328
    .line 1329
    const-string v3, "resolveLrcFile parser failed lrcPath="

    .line 1330
    .line 1331
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1332
    .line 1333
    .line 1334
    iget-object v4, v1, Lׅ/so0;->y:Ljava/lang/String;

    .line 1335
    .line 1336
    iget-wide v5, v1, Lׅ/so0;->A:J

    .line 1337
    .line 1338
    const-wide/16 v10, 0x0

    .line 1339
    .line 1340
    cmp-long v8, v5, v10

    .line 1341
    .line 1342
    if-eqz v8, :cond_2e

    .line 1343
    .line 1344
    if-eqz v4, :cond_2e

    .line 1345
    .line 1346
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1347
    .line 1348
    .line 1349
    move-result v5

    .line 1350
    if-nez v5, :cond_2f

    .line 1351
    .line 1352
    :cond_2e
    const/4 v3, 0x0

    .line 1353
    goto/16 :goto_29

    .line 1354
    .line 1355
    :cond_2f
    new-instance v33, Lׅ/jo0;

    .line 1356
    .line 1357
    invoke-direct/range {v33 .. v33}, Lׅ/jo0;-><init>()V

    .line 1358
    .line 1359
    .line 1360
    new-instance v35, Lׅ/sl1;

    .line 1361
    .line 1362
    invoke-direct/range {v35 .. v35}, Lׅ/sl1;-><init>()V

    .line 1363
    .line 1364
    .line 1365
    :try_start_b
    iget-object v5, v9, Lׅ/oc;->H:Ljava/lang/Object;

    .line 1366
    .line 1367
    check-cast v5, Lcom/auris/audioplayer/rest/RestProvider;

    .line 1368
    .line 1369
    invoke-virtual {v5}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v34

    .line 1373
    invoke-static/range {v34 .. v34}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 1374
    .line 1375
    .line 1376
    iget-boolean v5, v1, Lׅ/so0;->x:Z
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_a

    .line 1377
    .line 1378
    if-nez v5, :cond_31

    .line 1379
    .line 1380
    :try_start_c
    sget-object v5, Lׅ/b40;->c2:Lׅ/xu1;

    .line 1381
    .line 1382
    iget-boolean v5, v5, Lׅ/ih;->А:Z
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 1383
    .line 1384
    if-eqz v5, :cond_30

    .line 1385
    .line 1386
    goto :goto_22

    .line 1387
    :cond_30
    const/16 v37, 0x0

    .line 1388
    .line 1389
    :goto_21
    const/4 v9, 0x0

    .line 1390
    goto :goto_23

    .line 1391
    :catchall_8
    move-exception v0

    .line 1392
    move-object v1, v0

    .line 1393
    move-object/from16 v6, v35

    .line 1394
    .line 1395
    goto/16 :goto_2a

    .line 1396
    .line 1397
    :cond_31
    :goto_22
    const/16 v37, 0x1

    .line 1398
    .line 1399
    goto :goto_21

    .line 1400
    :goto_23
    :try_start_d
    iput-object v9, v1, Lׅ/so0;->О:Lׅ/po0;

    .line 1401
    .line 1402
    const/16 v38, 0x0

    .line 1403
    .line 1404
    const/16 v39, 0x0

    .line 1405
    .line 1406
    move-object/from16 v36, v4

    .line 1407
    .line 1408
    invoke-virtual/range {v33 .. v39}, Lׅ/jo0;->А(Landroid/content/Context;Lׅ/sl1;Ljava/lang/String;ZZZ)Lׅ/io0;

    .line 1409
    .line 1410
    .line 1411
    move-result-object v4
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    .line 1412
    move-object/from16 v8, v34

    .line 1413
    .line 1414
    move-object/from16 v6, v35

    .line 1415
    .line 1416
    move-object/from16 v5, v36

    .line 1417
    .line 1418
    move/from16 v9, v37

    .line 1419
    .line 1420
    :try_start_e
    instance-of v10, v4, Lׅ/go0;

    .line 1421
    .line 1422
    if-eqz v10, :cond_32

    .line 1423
    .line 1424
    check-cast v4, Lׅ/go0;

    .line 1425
    .line 1426
    iget-object v0, v4, Lׅ/go0;->B:Lׅ/po0;

    .line 1427
    .line 1428
    iput-object v0, v1, Lׅ/so0;->О:Lׅ/po0;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 1429
    .line 1430
    const/4 v3, 0x0

    .line 1431
    :goto_24
    invoke-static {v6, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1432
    .line 1433
    .line 1434
    goto/16 :goto_2b

    .line 1435
    .line 1436
    :catchall_9
    move-exception v0

    .line 1437
    :goto_25
    move-object v1, v0

    .line 1438
    goto/16 :goto_2a

    .line 1439
    .line 1440
    :cond_32
    :try_start_f
    sget-object v10, Lׅ/kc0;->B:Lׅ/kc0;

    .line 1441
    .line 1442
    invoke-virtual {v4, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1443
    .line 1444
    .line 1445
    move-result v11
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    .line 1446
    const-string v12, "LyricsChain2"

    .line 1447
    .line 1448
    if-nez v11, :cond_35

    .line 1449
    .line 1450
    :try_start_10
    instance-of v0, v4, Lׅ/fo0;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    .line 1451
    .line 1452
    if-eqz v0, :cond_33

    .line 1453
    .line 1454
    :goto_26
    const/4 v9, 0x0

    .line 1455
    invoke-static {v6, v9}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1456
    .line 1457
    .line 1458
    :goto_27
    const/4 v7, 0x0

    .line 1459
    goto/16 :goto_2b

    .line 1460
    .line 1461
    :cond_33
    :try_start_11
    instance-of v0, v4, Lׅ/ho0;

    .line 1462
    .line 1463
    if-eqz v0, :cond_34

    .line 1464
    .line 1465
    invoke-virtual {v3, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1466
    .line 1467
    .line 1468
    move-result-object v0

    .line 1469
    check-cast v4, Lׅ/ho0;

    .line 1470
    .line 1471
    iget-object v1, v4, Lׅ/ho0;->B:Ljava/lang/Exception;

    .line 1472
    .line 1473
    invoke-static {v12, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_9

    .line 1474
    .line 1475
    .line 1476
    const/4 v3, 0x0

    .line 1477
    :goto_28
    invoke-static {v6, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1478
    .line 1479
    .line 1480
    goto :goto_27

    .line 1481
    :cond_34
    :try_start_12
    new-instance v0, Lׅ/qn;

    .line 1482
    .line 1483
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1484
    .line 1485
    .line 1486
    throw v0

    .line 1487
    :cond_35
    invoke-static {v8, v6, v5, v9}, Lׅ/uo0;->Н(Landroid/content/Context;Lׅ/sl1;Ljava/lang/String;Z)Lׅ/io0;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v3

    .line 1491
    instance-of v4, v3, Lׅ/go0;

    .line 1492
    .line 1493
    if-eqz v4, :cond_36

    .line 1494
    .line 1495
    check-cast v3, Lׅ/go0;

    .line 1496
    .line 1497
    iget-object v0, v3, Lׅ/go0;->B:Lׅ/po0;

    .line 1498
    .line 1499
    iput-object v0, v1, Lׅ/so0;->О:Lׅ/po0;

    .line 1500
    .line 1501
    const/4 v3, 0x0

    .line 1502
    goto :goto_24

    .line 1503
    :cond_36
    invoke-virtual {v3, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1504
    .line 1505
    .line 1506
    move-result v4

    .line 1507
    if-nez v4, :cond_39

    .line 1508
    .line 1509
    instance-of v0, v3, Lׅ/fo0;

    .line 1510
    .line 1511
    if-eqz v0, :cond_37

    .line 1512
    .line 1513
    goto :goto_26

    .line 1514
    :cond_37
    instance-of v0, v3, Lׅ/ho0;

    .line 1515
    .line 1516
    if-eqz v0, :cond_38

    .line 1517
    .line 1518
    invoke-virtual {v2, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v0

    .line 1522
    check-cast v3, Lׅ/ho0;

    .line 1523
    .line 1524
    iget-object v1, v3, Lׅ/ho0;->B:Ljava/lang/Exception;

    .line 1525
    .line 1526
    invoke-static {v12, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1527
    .line 1528
    .line 1529
    const/4 v3, 0x0

    .line 1530
    goto :goto_28

    .line 1531
    :cond_38
    new-instance v0, Lׅ/qn;

    .line 1532
    .line 1533
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1534
    .line 1535
    .line 1536
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 1537
    :cond_39
    const/4 v3, 0x0

    .line 1538
    invoke-static {v6, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1539
    .line 1540
    .line 1541
    const/4 v2, 0x5

    .line 1542
    new-array v2, v2, [Ljava/lang/CharSequence;

    .line 1543
    .line 1544
    const-string v4, "DELETE FROM"

    .line 1545
    .line 1546
    const/16 v28, 0x0

    .line 1547
    .line 1548
    aput-object v4, v2, v28

    .line 1549
    .line 1550
    const-string v4, "lrc_files"

    .line 1551
    .line 1552
    const/16 v23, 0x1

    .line 1553
    .line 1554
    aput-object v4, v2, v23

    .line 1555
    .line 1556
    const/16 v24, 0x2

    .line 1557
    .line 1558
    aput-object v27, v2, v24

    .line 1559
    .line 1560
    aput-object v32, v2, v16

    .line 1561
    .line 1562
    aput-object v13, v2, v21

    .line 1563
    .line 1564
    invoke-static {v2}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 1565
    .line 1566
    .line 1567
    move-result-object v2

    .line 1568
    iget-wide v4, v1, Lׅ/so0;->A:J

    .line 1569
    .line 1570
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 1571
    .line 1572
    .line 1573
    move-result-object v1

    .line 1574
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1575
    .line 1576
    .line 1577
    move-result-object v1

    .line 1578
    invoke-virtual {v0, v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 1579
    .line 1580
    .line 1581
    :goto_29
    move-object v7, v3

    .line 1582
    goto :goto_2b

    .line 1583
    :catchall_a
    move-exception v0

    .line 1584
    move-object/from16 v6, v35

    .line 1585
    .line 1586
    goto/16 :goto_25

    .line 1587
    .line 1588
    :goto_2a
    :try_start_13
    throw v1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_b

    .line 1589
    :catchall_b
    move-exception v0

    .line 1590
    invoke-static {v6, v1}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 1591
    .line 1592
    .line 1593
    throw v0

    .line 1594
    :goto_2b
    return-object v7

    .line 1595
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
