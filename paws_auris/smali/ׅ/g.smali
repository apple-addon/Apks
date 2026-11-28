.class public final Lׅ/g;
.super Landroid/os/Handler;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/c6;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/c6;Landroid/os/Looper;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/g;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/g;->B:Lׅ/c6;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final В(Landroid/os/Message;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/g;->B:Lׅ/c6;

    .line 6
    .line 7
    iget-object v3, v2, Lׅ/c6;->m:Lׅ/zi;

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    new-instance v3, Lׅ/zi;

    .line 12
    .line 13
    iget-object v4, v2, Lׅ/i;->o:Landroid/content/Context;

    .line 14
    .line 15
    invoke-direct {v3, v4, v2}, Lׅ/zi;-><init>(Landroid/content/Context;Lׅ/n;)V

    .line 16
    .line 17
    .line 18
    iput-object v3, v2, Lׅ/c6;->m:Lׅ/zi;

    .line 19
    .line 20
    :cond_0
    iget v2, v0, Landroid/os/Message;->what:I

    .line 21
    .line 22
    const/4 v4, -0x1

    .line 23
    if-eq v2, v4, :cond_1d

    .line 24
    .line 25
    if-eqz v2, :cond_1b

    .line 26
    .line 27
    iget-object v5, v1, Lׅ/g;->B:Lׅ/c6;

    .line 28
    .line 29
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v9, v0

    .line 32
    check-cast v9, Lׅ/q;

    .line 33
    .line 34
    iget-object v2, v5, Lׅ/c6;->t:Ljava/lang/Object;

    .line 35
    .line 36
    monitor-enter v2

    .line 37
    :try_start_0
    iget v0, v9, Lׅ/q;->O:I

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget v4, v5, Lׅ/c6;->u:I

    .line 42
    .line 43
    sub-int/2addr v4, v0

    .line 44
    const/16 v0, 0x20

    .line 45
    .line 46
    if-lt v4, v0, :cond_1

    .line 47
    .line 48
    monitor-exit v2

    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    goto/16 :goto_f

    .line 52
    .line 53
    :cond_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    iget-object v8, v5, Lׅ/c6;->q:Lׅ/wg;

    .line 55
    .line 56
    invoke-virtual {v9}, Lׅ/q;->В()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-virtual {v5, v8, v0}, Lׅ/i;->H(Lׅ/wg;Z)V

    .line 61
    .line 62
    .line 63
    iget-object v0, v9, Lׅ/q;->H:Lׅ/qg1;

    .line 64
    .line 65
    instance-of v2, v0, Lׅ/gh1;

    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    const/16 v6, 0x600

    .line 69
    .line 70
    const/16 v13, 0x400

    .line 71
    .line 72
    if-eqz v2, :cond_3

    .line 73
    .line 74
    iget-object v2, v5, Lׅ/c6;->r:Lׅ/wg;

    .line 75
    .line 76
    const/4 v7, 0x5

    .line 77
    iput v7, v2, Lׅ/wg;->A:I

    .line 78
    .line 79
    sget-object v10, Lׅ/b40;->J:Lׅ/xu1;

    .line 80
    .line 81
    iget-boolean v10, v10, Lׅ/ih;->А:Z

    .line 82
    .line 83
    if-eqz v10, :cond_2

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    const/16 v6, 0x400

    .line 87
    .line 88
    :goto_0
    iput v6, v2, Lׅ/wg;->А:I

    .line 89
    .line 90
    iput v6, v2, Lׅ/wg;->B:I

    .line 91
    .line 92
    iput v7, v8, Lׅ/wg;->A:I

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_3
    iget-object v2, v5, Lׅ/c6;->r:Lׅ/wg;

    .line 96
    .line 97
    iput v4, v2, Lׅ/wg;->A:I

    .line 98
    .line 99
    sget-object v7, Lׅ/b40;->F:Lׅ/xu1;

    .line 100
    .line 101
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 102
    .line 103
    if-eqz v7, :cond_5

    .line 104
    .line 105
    sget-object v7, Lׅ/b40;->J:Lׅ/xu1;

    .line 106
    .line 107
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 108
    .line 109
    if-eqz v7, :cond_4

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_4
    const/16 v6, 0x400

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_5
    const/16 v6, 0x200

    .line 116
    .line 117
    :goto_1
    iput v6, v2, Lׅ/wg;->А:I

    .line 118
    .line 119
    iput v6, v2, Lׅ/wg;->B:I

    .line 120
    .line 121
    iget v2, v5, Lׅ/c6;->s:I

    .line 122
    .line 123
    iput v2, v8, Lׅ/wg;->A:I

    .line 124
    .line 125
    :goto_2
    iget-object v2, v5, Lׅ/c6;->r:Lׅ/wg;

    .line 126
    .line 127
    iget-object v6, v3, Lׅ/zi;->B:Ljava/lang/Object;

    .line 128
    .line 129
    move-object v14, v6

    .line 130
    check-cast v14, Lcom/auris/audioplayer/rest/RestProvider;

    .line 131
    .line 132
    instance-of v6, v0, Lׅ/xg1;

    .line 133
    .line 134
    const/4 v7, 0x1

    .line 135
    if-nez v6, :cond_6

    .line 136
    .line 137
    :goto_3
    const/16 v16, 0x1

    .line 138
    .line 139
    goto/16 :goto_d

    .line 140
    .line 141
    :cond_6
    check-cast v0, Lׅ/xg1;

    .line 142
    .line 143
    iget-object v6, v3, Lׅ/zi;->х:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v6, Landroid/database/CharArrayBuffer;

    .line 146
    .line 147
    iget-object v10, v3, Lׅ/zi;->А:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast v10, Landroid/content/Context;

    .line 150
    .line 151
    iget-object v11, v3, Lׅ/zi;->В:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v11, Lׅ/n;

    .line 154
    .line 155
    iget-object v12, v9, Lׅ/q;->p:Ljava/lang/String;

    .line 156
    .line 157
    move-object v4, v8

    .line 158
    move-object v8, v6

    .line 159
    move-object v6, v10

    .line 160
    move-object v10, v4

    .line 161
    move-object v7, v0

    .line 162
    const/4 v4, 0x1

    .line 163
    invoke-static/range {v6 .. v12}, Lׅ/s;->n(Landroid/content/Context;Lׅ/eh1;Landroid/database/CharArrayBuffer;Lׅ/q;Lׅ/wg;Lׅ/n;Ljava/lang/CharSequence;)I

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    move-object v6, v8

    .line 168
    move-object v8, v10

    .line 169
    if-eqz v7, :cond_7

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_7
    iget-object v0, v3, Lׅ/zi;->X:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v0, Lׅ/oa0;

    .line 175
    .line 176
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    invoke-static {v6}, Lׅ/uh;->х(Landroid/database/CharArrayBuffer;)Z

    .line 180
    .line 181
    .line 182
    move-result v7

    .line 183
    if-eqz v7, :cond_8

    .line 184
    .line 185
    :goto_4
    const/16 v16, 0x1

    .line 186
    .line 187
    goto/16 :goto_b

    .line 188
    .line 189
    :cond_8
    iget-object v7, v0, Lׅ/oa0;->у:Lׅ/iz0;

    .line 190
    .line 191
    iget-object v10, v9, Lׅ/q;->H:Lׅ/qg1;

    .line 192
    .line 193
    instance-of v11, v10, Lׅ/eh1;

    .line 194
    .line 195
    if-nez v11, :cond_9

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_9
    check-cast v10, Lׅ/eh1;

    .line 199
    .line 200
    invoke-virtual {v0, v9, v10}, Lׅ/oa0;->В(Lׅ/q;Lׅ/eh1;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v10

    .line 204
    invoke-static {v10}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 205
    .line 206
    .line 207
    move-result v11

    .line 208
    if-eqz v11, :cond_a

    .line 209
    .line 210
    goto :goto_4

    .line 211
    :cond_a
    invoke-virtual {v7, v10}, Lׅ/iz0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v11

    .line 215
    check-cast v11, Ljava/lang/Integer;

    .line 216
    .line 217
    if-eqz v11, :cond_b

    .line 218
    .line 219
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 220
    .line 221
    .line 222
    move-result v11

    .line 223
    goto :goto_5

    .line 224
    :cond_b
    const/4 v11, 0x0

    .line 225
    :goto_5
    const/4 v12, 0x2

    .line 226
    if-lt v11, v12, :cond_c

    .line 227
    .line 228
    goto :goto_4

    .line 229
    :cond_c
    :try_start_1
    iget v12, v2, Lׅ/wg;->B:I

    .line 230
    .line 231
    if-lt v12, v13, :cond_d

    .line 232
    .line 233
    const/4 v12, 0x1

    .line 234
    goto :goto_6

    .line 235
    :cond_d
    const/4 v12, 0x0

    .line 236
    :goto_6
    invoke-virtual {v0, v9, v10, v12}, Lׅ/oa0;->А(Lׅ/q;Ljava/lang/String;Z)[Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v12

    .line 240
    if-eqz v12, :cond_12

    .line 241
    .line 242
    array-length v13, v12
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_1

    .line 243
    const/4 v4, 0x0

    .line 244
    const/16 v16, 0x1

    .line 245
    .line 246
    :goto_7
    if-ge v4, v13, :cond_14

    .line 247
    .line 248
    :try_start_2
    aget-object v15, v12, v4

    .line 249
    .line 250
    if-nez v15, :cond_e

    .line 251
    .line 252
    goto :goto_a

    .line 253
    :cond_e
    invoke-static {v15}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 254
    .line 255
    .line 256
    move-result v17

    .line 257
    if-eqz v17, :cond_f

    .line 258
    .line 259
    move-object/from16 v17, v0

    .line 260
    .line 261
    goto :goto_8

    .line 262
    :cond_f
    invoke-virtual {v0, v15, v6, v2, v8}, Lׅ/oa0;->х(Ljava/lang/String;Landroid/database/CharArrayBuffer;Lׅ/wg;Lׅ/wg;)Landroid/graphics/Bitmap;

    .line 263
    .line 264
    .line 265
    move-result-object v15

    .line 266
    move-object/from16 v17, v0

    .line 267
    .line 268
    sget-object v0, Lׅ/xg;->В:Landroid/graphics/Bitmap;

    .line 269
    .line 270
    if-ne v15, v0, :cond_10

    .line 271
    .line 272
    goto/16 :goto_c

    .line 273
    .line 274
    :cond_10
    if-eqz v15, :cond_11

    .line 275
    .line 276
    invoke-virtual {v15}, Landroid/graphics/Bitmap;->getWidth()I

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    if-lez v0, :cond_11

    .line 281
    .line 282
    invoke-virtual {v15}, Landroid/graphics/Bitmap;->getHeight()I

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-lez v0, :cond_11

    .line 287
    .line 288
    iput-object v15, v9, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 289
    .line 290
    invoke-static {v6}, Lׅ/uh;->Х(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    iput-object v0, v9, Lׅ/q;->о:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_0

    .line 295
    .line 296
    const/4 v7, 0x1

    .line 297
    goto/16 :goto_d

    .line 298
    .line 299
    :catch_0
    move-exception v0

    .line 300
    goto :goto_9

    .line 301
    :cond_11
    :goto_8
    add-int/lit8 v4, v4, 0x1

    .line 302
    .line 303
    move-object/from16 v0, v17

    .line 304
    .line 305
    goto :goto_7

    .line 306
    :catch_1
    move-exception v0

    .line 307
    const/16 v16, 0x1

    .line 308
    .line 309
    goto :goto_9

    .line 310
    :cond_12
    const/16 v16, 0x1

    .line 311
    .line 312
    goto :goto_a

    .line 313
    :goto_9
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 314
    .line 315
    const/16 v4, 0x19

    .line 316
    .line 317
    if-gt v2, v4, :cond_13

    .line 318
    .line 319
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 320
    .line 321
    .line 322
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 323
    .line 324
    .line 325
    :cond_13
    const-string v2, "GoogleArtDownloader"

    .line 326
    .line 327
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    const/4 v4, 0x0

    .line 332
    invoke-static {v2, v0, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 333
    .line 334
    .line 335
    :cond_14
    :goto_a
    add-int/lit8 v11, v11, 0x1

    .line 336
    .line 337
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    invoke-virtual {v7, v10, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    iget v0, v7, Lׅ/iz0;->B:I

    .line 345
    .line 346
    const/16 v2, 0x2ee

    .line 347
    .line 348
    if-le v0, v2, :cond_16

    .line 349
    .line 350
    const v0, 0x3f4ccccd    # 0.8f

    .line 351
    .line 352
    .line 353
    invoke-static {v2, v0}, Lׅ/jz0;->B(IF)I

    .line 354
    .line 355
    .line 356
    move-result v0

    .line 357
    iget-object v2, v7, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 358
    .line 359
    array-length v2, v2

    .line 360
    if-gt v2, v0, :cond_15

    .line 361
    .line 362
    invoke-virtual {v7}, Lׅ/iz0;->B()V

    .line 363
    .line 364
    .line 365
    goto :goto_b

    .line 366
    :cond_15
    const/4 v2, 0x0

    .line 367
    iput v2, v7, Lׅ/iz0;->B:I

    .line 368
    .line 369
    invoke-virtual {v7, v0}, Lׅ/iz0;->Х(I)V

    .line 370
    .line 371
    .line 372
    :cond_16
    :goto_b
    iget-object v0, v9, Lׅ/q;->H:Lׅ/qg1;

    .line 373
    .line 374
    if-eqz v0, :cond_17

    .line 375
    .line 376
    invoke-virtual {v14}, Lcom/auris/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    iget-wide v6, v9, Lׅ/q;->B:J

    .line 381
    .line 382
    check-cast v0, Lׅ/ie;

    .line 383
    .line 384
    invoke-virtual {v0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    new-instance v4, Ljava/lang/StringBuilder;

    .line 389
    .line 390
    const-string v10, "UPDATE "

    .line 391
    .line 392
    invoke-direct {v4, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    const-string v0, " SET aa_status=(aa_status&~2)|2 WHERE _id="

    .line 399
    .line 400
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {v4, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    :try_start_3
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 415
    .line 416
    .line 417
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 418
    .line 419
    .line 420
    goto :goto_c

    .line 421
    :catch_2
    move-exception v0

    .line 422
    const-string v2, "BaseRestLibraryEntity"

    .line 423
    .line 424
    const-string v4, ""

    .line 425
    .line 426
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 427
    .line 428
    .line 429
    :cond_17
    :goto_c
    invoke-virtual {v14}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 430
    .line 431
    .line 432
    move-result-object v6

    .line 433
    iget-object v0, v3, Lׅ/zi;->x:Ljava/lang/Object;

    .line 434
    .line 435
    check-cast v0, Lׅ/sl1;

    .line 436
    .line 437
    iget-object v2, v3, Lׅ/zi;->Х:Ljava/lang/Object;

    .line 438
    .line 439
    move-object v10, v2

    .line 440
    check-cast v10, Lׅ/h12;

    .line 441
    .line 442
    iget-object v2, v3, Lׅ/zi;->A:Ljava/lang/Object;

    .line 443
    .line 444
    move-object v11, v2

    .line 445
    check-cast v11, Ljava/lang/StringBuilder;

    .line 446
    .line 447
    iget-object v2, v3, Lׅ/zi;->В:Ljava/lang/Object;

    .line 448
    .line 449
    move-object v12, v2

    .line 450
    check-cast v12, Lׅ/n;

    .line 451
    .line 452
    move-object v7, v9

    .line 453
    move-object v9, v0

    .line 454
    invoke-static/range {v6 .. v12}, Lׅ/s;->y(Landroid/content/Context;Lׅ/q;Lׅ/wg;Lׅ/sl1;Lׅ/h12;Ljava/lang/StringBuilder;Lׅ/n;)I

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    move-object v9, v7

    .line 459
    move v7, v0

    .line 460
    :goto_d
    if-eqz v7, :cond_1a

    .line 461
    .line 462
    const/4 v4, 0x1

    .line 463
    if-eq v7, v4, :cond_19

    .line 464
    .line 465
    const/4 v0, 0x3

    .line 466
    if-eq v7, v0, :cond_1a

    .line 467
    .line 468
    const/4 v0, 0x4

    .line 469
    if-ne v7, v0, :cond_18

    .line 470
    .line 471
    goto :goto_e

    .line 472
    :cond_18
    new-instance v0, Ljava/lang/RuntimeException;

    .line 473
    .line 474
    const-string v2, "bad res="

    .line 475
    .line 476
    invoke-static {v7, v2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v2

    .line 480
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    throw v0

    .line 484
    :cond_19
    iget-object v6, v9, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 485
    .line 486
    const/4 v4, 0x0

    .line 487
    iput-object v4, v9, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 488
    .line 489
    iget v7, v8, Lׅ/wg;->X:I

    .line 490
    .line 491
    iget v8, v8, Lׅ/wg;->x:I

    .line 492
    .line 493
    iget-object v10, v9, Lׅ/q;->о:Ljava/lang/String;

    .line 494
    .line 495
    invoke-virtual/range {v5 .. v10}, Lׅ/i;->Р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    goto :goto_e

    .line 499
    :cond_1a
    const/4 v8, 0x0

    .line 500
    const-string v10, "__://AA_NOT_FOUND"

    .line 501
    .line 502
    const/4 v6, 0x0

    .line 503
    const/4 v7, 0x0

    .line 504
    invoke-virtual/range {v5 .. v10}, Lׅ/i;->Р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    :goto_e
    return-void

    .line 508
    :goto_f
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 509
    throw v0

    .line 510
    :cond_1b
    iget-object v0, v3, Lׅ/zi;->X:Ljava/lang/Object;

    .line 511
    .line 512
    check-cast v0, Lׅ/oa0;

    .line 513
    .line 514
    iget-object v0, v0, Lׅ/oa0;->K:Lokhttp3/OkHttpClient;

    .line 515
    .line 516
    if-eqz v0, :cond_1c

    .line 517
    .line 518
    invoke-virtual {v0}, Lokhttp3/OkHttpClient;->connectionPool()Lokhttp3/ConnectionPool;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    invoke-virtual {v0}, Lokhttp3/ConnectionPool;->evictAll()V

    .line 523
    .line 524
    .line 525
    :cond_1c
    iget-object v0, v3, Lׅ/zi;->Х:Ljava/lang/Object;

    .line 526
    .line 527
    check-cast v0, Lׅ/h12;

    .line 528
    .line 529
    invoke-virtual {v0}, Lcom/auris/audioplayer/scanner/folder/DirAndSAFScanner;->close()V

    .line 530
    .line 531
    .line 532
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    check-cast v0, Landroid/os/HandlerThread;

    .line 541
    .line 542
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 543
    .line 544
    .line 545
    return-void

    .line 546
    :cond_1d
    iget-object v0, v3, Lׅ/zi;->X:Ljava/lang/Object;

    .line 547
    .line 548
    check-cast v0, Lׅ/oa0;

    .line 549
    .line 550
    iget-object v2, v0, Lׅ/oa0;->у:Lׅ/iz0;

    .line 551
    .line 552
    invoke-virtual {v2}, Lׅ/iz0;->B()V

    .line 553
    .line 554
    .line 555
    iget-object v0, v0, Lׅ/oa0;->К:Lׅ/iz0;

    .line 556
    .line 557
    invoke-virtual {v0}, Lׅ/iz0;->B()V

    .line 558
    .line 559
    .line 560
    return-void
.end method


# virtual methods
.method public dispatchMessage(Landroid/os/Message;)V
    .locals 14

    .line 1
    iget v0, p0, Lׅ/g;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/os/Handler;->dispatchMessage(Landroid/os/Message;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    invoke-direct {p0, p1}, Lׅ/g;->В(Landroid/os/Message;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    if-eq v0, v1, :cond_10

    .line 18
    .line 19
    if-eqz v0, :cond_f

    .line 20
    .line 21
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 22
    .line 23
    move-object v6, p1

    .line 24
    check-cast v6, Lׅ/q;

    .line 25
    .line 26
    if-eqz v6, :cond_12

    .line 27
    .line 28
    iget-object v2, p0, Lׅ/g;->B:Lׅ/c6;

    .line 29
    .line 30
    iget-object p1, v2, Lׅ/i;->y:Ljava/lang/Object;

    .line 31
    .line 32
    monitor-enter p1

    .line 33
    :try_start_0
    iget v3, v6, Lׅ/q;->X:I

    .line 34
    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    iget v4, v2, Lׅ/i;->e:I

    .line 38
    .line 39
    sub-int/2addr v4, v3

    .line 40
    const/16 v3, 0x20

    .line 41
    .line 42
    if-lt v4, v3, :cond_0

    .line 43
    .line 44
    monitor-exit p1

    .line 45
    goto/16 :goto_7

    .line 46
    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto/16 :goto_6

    .line 49
    .line 50
    :cond_0
    iget v3, v6, Lׅ/q;->В:I

    .line 51
    .line 52
    and-int/lit16 v3, v3, 0x80

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    :cond_1
    move-object v3, v4

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget-object v3, v6, Lׅ/q;->x:Lׅ/qv0;

    .line 60
    .line 61
    if-nez v3, :cond_3

    .line 62
    .line 63
    iget v3, v6, Lׅ/q;->А:I

    .line 64
    .line 65
    iget-wide v7, v6, Lׅ/q;->B:J

    .line 66
    .line 67
    iget-object v5, v2, Lׅ/i;->с:[Lׅ/xn0;

    .line 68
    .line 69
    aget-object v3, v5, v3

    .line 70
    .line 71
    if-eqz v3, :cond_1

    .line 72
    .line 73
    invoke-virtual {v3, v7, v8}, Lׅ/xn0;->B(J)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Lׅ/qv0;

    .line 78
    .line 79
    :cond_3
    :goto_0
    iput-object v4, v6, Lׅ/q;->x:Lׅ/qv0;

    .line 80
    .line 81
    invoke-virtual {v6}, Lׅ/q;->В()Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    invoke-static {v3, v5}, Lׅ/qv0;->В(Lׅ/qv0;Z)I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    packed-switch v5, :pswitch_data_1

    .line 90
    .line 91
    .line 92
    iput-object v4, v6, Lׅ/q;->x:Lׅ/qv0;

    .line 93
    .line 94
    move-object v5, v4

    .line 95
    move-object v7, v5

    .line 96
    goto :goto_2

    .line 97
    :pswitch_2
    iput-object v3, v6, Lׅ/q;->x:Lׅ/qv0;

    .line 98
    .line 99
    invoke-virtual {v3}, Lׅ/qv0;->А()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    iget-object v5, v2, Lׅ/i;->c:Ljava/util/HashMap;

    .line 104
    .line 105
    invoke-virtual {v5, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    check-cast v5, Lׅ/qv0;

    .line 110
    .line 111
    if-eqz v5, :cond_5

    .line 112
    .line 113
    iget-object v5, v5, Lׅ/qv0;->х:Lׅ/bh;

    .line 114
    .line 115
    if-eqz v5, :cond_4

    .line 116
    .line 117
    invoke-virtual {v5}, Lׅ/bh;->х()V

    .line 118
    .line 119
    .line 120
    :cond_4
    move-object v7, v3

    .line 121
    goto :goto_2

    .line 122
    :cond_5
    :goto_1
    move-object v7, v3

    .line 123
    move-object v5, v4

    .line 124
    goto :goto_2

    .line 125
    :pswitch_3
    iput-object v3, v6, Lׅ/q;->x:Lׅ/qv0;

    .line 126
    .line 127
    invoke-virtual {v3}, Lׅ/qv0;->А()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    goto :goto_1

    .line 132
    :goto_2
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 133
    if-eqz v7, :cond_e

    .line 134
    .line 135
    if-eqz v5, :cond_a

    .line 136
    .line 137
    iget-object p1, v5, Lׅ/bh;->В:Landroid/graphics/Bitmap;

    .line 138
    .line 139
    if-eqz p1, :cond_8

    .line 140
    .line 141
    iget-object v0, v2, Lׅ/i;->K:Lׅ/wg;

    .line 142
    .line 143
    invoke-virtual {v6}, Lׅ/q;->В()Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    invoke-virtual {v2, v0, v1}, Lׅ/i;->H(Lׅ/wg;Z)V

    .line 148
    .line 149
    .line 150
    iget-object v0, v2, Lׅ/i;->K:Lׅ/wg;

    .line 151
    .line 152
    iget-object v0, v0, Lׅ/wg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 153
    .line 154
    iget-object v1, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 155
    .line 156
    sget-object v0, Lׅ/xg;->В:Landroid/graphics/Bitmap;

    .line 157
    .line 158
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-static {v0}, Lׅ/xg;->Х(Landroid/graphics/Bitmap$Config;)Z

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    if-eqz v0, :cond_6

    .line 167
    .line 168
    iget-object p1, v2, Lׅ/i;->K:Lׅ/wg;

    .line 169
    .line 170
    iget-object p1, p1, Lׅ/wg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 171
    .line 172
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 173
    .line 174
    iput-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 175
    .line 176
    invoke-virtual {v5}, Lׅ/bh;->A()Landroid/graphics/Bitmap;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    :cond_6
    move-object v8, p1

    .line 181
    if-eqz v8, :cond_7

    .line 182
    .line 183
    :try_start_1
    iget-object v11, v2, Lׅ/i;->K:Lׅ/wg;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 184
    .line 185
    :try_start_2
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getWidth()I

    .line 186
    .line 187
    .line 188
    move-result v9

    .line 189
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getHeight()I

    .line 190
    .line 191
    .line 192
    move-result v10

    .line 193
    iget-object p1, v11, Lׅ/wg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 194
    .line 195
    iget-object v12, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 196
    .line 197
    const/4 v13, 0x0

    .line 198
    invoke-static/range {v8 .. v13}, Lׅ/xg;->К(Landroid/graphics/Bitmap;IILׅ/wg;Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 199
    .line 200
    .line 201
    move-result-object v4
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 202
    goto :goto_3

    .line 203
    :catch_0
    move-exception v0

    .line 204
    move-object p1, v0

    .line 205
    :try_start_3
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 206
    .line 207
    .line 208
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 209
    .line 210
    .line 211
    const-string v0, "BitmapUtils"

    .line 212
    .line 213
    const-string v3, ""

    .line 214
    .line 215
    invoke-static {v0, v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 216
    .line 217
    .line 218
    goto :goto_3

    .line 219
    :catchall_1
    move-exception v0

    .line 220
    move-object p1, v0

    .line 221
    iget-object v0, v2, Lׅ/i;->K:Lׅ/wg;

    .line 222
    .line 223
    iget-object v0, v0, Lׅ/wg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 224
    .line 225
    iput-object v1, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 226
    .line 227
    throw p1

    .line 228
    :cond_7
    :goto_3
    iget-object p1, v2, Lׅ/i;->K:Lׅ/wg;

    .line 229
    .line 230
    iget-object p1, p1, Lׅ/wg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 231
    .line 232
    iput-object v1, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 233
    .line 234
    :cond_8
    invoke-virtual {v2, v5}, Lׅ/i;->р(Lׅ/bh;)V

    .line 235
    .line 236
    .line 237
    :cond_9
    :goto_4
    move-object v3, v4

    .line 238
    goto :goto_5

    .line 239
    :cond_a
    iget-object p1, v2, Lׅ/i;->K:Lׅ/wg;

    .line 240
    .line 241
    invoke-virtual {v6}, Lׅ/q;->В()Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    invoke-virtual {v2, p1, v0}, Lׅ/i;->H(Lׅ/wg;Z)V

    .line 246
    .line 247
    .line 248
    iget-object v0, v2, Lׅ/c6;->l:Lׅ/s;

    .line 249
    .line 250
    if-nez v0, :cond_b

    .line 251
    .line 252
    new-instance v0, Lׅ/s;

    .line 253
    .line 254
    iget-object v3, v2, Lׅ/i;->o:Landroid/content/Context;

    .line 255
    .line 256
    iget-object v5, v2, Lׅ/c6;->z:Lׅ/mg1;

    .line 257
    .line 258
    invoke-direct {v0, v3, v5, v2}, Lׅ/s;-><init>(Landroid/content/Context;Lׅ/mg1;Lׅ/n;)V

    .line 259
    .line 260
    .line 261
    iput-object v0, v2, Lׅ/c6;->l:Lׅ/s;

    .line 262
    .line 263
    :cond_b
    invoke-static {v7}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 264
    .line 265
    .line 266
    move-result v3

    .line 267
    if-eqz v3, :cond_c

    .line 268
    .line 269
    goto :goto_4

    .line 270
    :cond_c
    invoke-static {v7}, Lׅ/u31;->Р(Ljava/lang/String;)I

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    if-eq v3, v1, :cond_d

    .line 275
    .line 276
    invoke-virtual {v0, v7, v3, p1}, Lׅ/s;->о(Ljava/lang/String;ILׅ/wg;)Landroid/graphics/Bitmap;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    goto :goto_4

    .line 281
    :cond_d
    iget-object v1, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 282
    .line 283
    check-cast v1, Landroid/content/Context;

    .line 284
    .line 285
    iget-object v0, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 286
    .line 287
    check-cast v0, Lׅ/sl1;

    .line 288
    .line 289
    invoke-static {v1, v7, p1, v0}, Lׅ/cy0;->d(Landroid/content/Context;Ljava/lang/String;Lׅ/wg;Lׅ/sl1;)Landroid/graphics/Bitmap;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    sget-object v0, Lׅ/xg;->В:Landroid/graphics/Bitmap;

    .line 294
    .line 295
    if-eq p1, v0, :cond_9

    .line 296
    .line 297
    move-object v4, p1

    .line 298
    goto :goto_4

    .line 299
    :goto_5
    iget-object p1, v2, Lׅ/i;->K:Lׅ/wg;

    .line 300
    .line 301
    iget v4, p1, Lׅ/wg;->X:I

    .line 302
    .line 303
    iget v5, p1, Lׅ/wg;->x:I

    .line 304
    .line 305
    invoke-virtual/range {v2 .. v7}, Lׅ/i;->Р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    goto :goto_7

    .line 309
    :cond_e
    invoke-virtual {v2, v6, v0}, Lׅ/c6;->С(Lׅ/q;I)V

    .line 310
    .line 311
    .line 312
    goto :goto_7

    .line 313
    :pswitch_4
    :try_start_4
    iget-object v0, v3, Lׅ/qv0;->х:Lׅ/bh;

    .line 314
    .line 315
    invoke-virtual {v2, v0, v6}, Lׅ/i;->Н(Lׅ/bh;Lׅ/q;)V

    .line 316
    .line 317
    .line 318
    monitor-exit p1

    .line 319
    goto :goto_7

    .line 320
    :pswitch_5
    iget-object v0, v3, Lׅ/qv0;->A:Lׅ/bh;

    .line 321
    .line 322
    invoke-virtual {v2, v0, v6}, Lׅ/i;->Н(Lׅ/bh;Lׅ/q;)V

    .line 323
    .line 324
    .line 325
    monitor-exit p1

    .line 326
    goto :goto_7

    .line 327
    :goto_6
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 328
    throw v0

    .line 329
    :cond_f
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    invoke-virtual {p1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    check-cast p1, Landroid/os/HandlerThread;

    .line 338
    .line 339
    invoke-virtual {p1}, Landroid/os/HandlerThread;->quit()Z

    .line 340
    .line 341
    .line 342
    goto :goto_7

    .line 343
    :cond_10
    iget-object p1, p0, Lׅ/g;->B:Lׅ/c6;

    .line 344
    .line 345
    iget-object v0, p1, Lׅ/i;->A:Lׅ/ah;

    .line 346
    .line 347
    iget-object v0, v0, Lׅ/bh;->В:Landroid/graphics/Bitmap;

    .line 348
    .line 349
    if-nez v0, :cond_11

    .line 350
    .line 351
    iget v0, p1, Lׅ/i;->O:I

    .line 352
    .line 353
    iget v1, p1, Lׅ/i;->о:I

    .line 354
    .line 355
    invoke-virtual {p1, v0, v1}, Lׅ/i;->K(II)V

    .line 356
    .line 357
    .line 358
    :cond_11
    iget-object p1, p1, Lׅ/c6;->l:Lׅ/s;

    .line 359
    .line 360
    if-eqz p1, :cond_12

    .line 361
    .line 362
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 363
    .line 364
    .line 365
    :cond_12
    :goto_7
    return-void

    .line 366
    nop

    .line 367
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 368
    .line 369
    .line 370
    .line 371
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_5
        :pswitch_2
        :pswitch_5
    .end packed-switch
.end method

.method public handleMessage(Landroid/os/Message;)V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/g;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget v0, p1, Landroid/os/Message;->what:I

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    check-cast p1, Lׅ/q;

    .line 21
    .line 22
    iget-object v7, p1, Lׅ/q;->Х:Lׅ/bh;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move-object v2, v0

    .line 29
    check-cast v2, Lׅ/t;

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    if-eqz v7, :cond_1

    .line 34
    .line 35
    iget-wide v3, p1, Lׅ/q;->B:J

    .line 36
    .line 37
    iget v5, p1, Lׅ/q;->А:I

    .line 38
    .line 39
    iget v6, p1, Lׅ/q;->A:I

    .line 40
    .line 41
    iget-object v8, p1, Lׅ/q;->х:Ljava/lang/Object;

    .line 42
    .line 43
    iget-object v0, p0, Lׅ/g;->B:Lׅ/c6;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-virtual/range {v0 .. v8}, Lׅ/i;->A(ZLׅ/t;JIILׅ/bh;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_0
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
