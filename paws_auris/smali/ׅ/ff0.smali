.class public final synthetic Lׅ/ff0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Lׅ/hf0;

.field public final synthetic B:Lׅ/s;

.field public final synthetic X:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic x:Landroid/database/sqlite/SQLiteDatabase;


# direct methods
.method public synthetic constructor <init>(Lׅ/s;Lׅ/hf0;Lkotlin/jvm/internal/Ref$BooleanRef;Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ff0;->B:Lׅ/s;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ff0;->A:Lׅ/hf0;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/ff0;->X:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/ff0;->x:Landroid/database/sqlite/SQLiteDatabase;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lׅ/ff0;->B:Lׅ/s;

    .line 4
    .line 5
    iget-object v0, v2, Lׅ/s;->х:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lׅ/w20;

    .line 8
    .line 9
    move-object/from16 v3, p1

    .line 10
    .line 11
    check-cast v3, Landroid/database/sqlite/SQLiteDatabase;

    .line 12
    .line 13
    if-eqz v3, :cond_39

    .line 14
    .line 15
    iget-boolean v4, v0, Lׅ/w20;->A:Z

    .line 16
    .line 17
    const/4 v5, 0x6

    .line 18
    iget-object v6, v1, Lׅ/ff0;->A:Lׅ/hf0;

    .line 19
    .line 20
    iget-object v7, v1, Lׅ/ff0;->X:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 21
    .line 22
    const/4 v8, 0x2

    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v10, 0x1

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    sget-object v4, Lׅ/b40;->K:Lׅ/b40;

    .line 28
    .line 29
    new-instance v11, Lׅ/ug;

    .line 30
    .line 31
    const/16 v12, 0x12

    .line 32
    .line 33
    invoke-direct {v11, v12}, Lׅ/ug;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-static {v3, v10, v4, v11}, Lׅ/hf0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 40
    .line 41
    .line 42
    sget-object v4, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 43
    .line 44
    invoke-static {v3, v10, v4, v9}, Lׅ/hf0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 45
    .line 46
    .line 47
    sget-object v4, Lׅ/m30;->K:Lׅ/m30;

    .line 48
    .line 49
    new-instance v11, Lׅ/a30;

    .line 50
    .line 51
    invoke-direct {v11, v2, v8, v6}, Lׅ/a30;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v3, v10, v4, v11}, Lׅ/hf0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 55
    .line 56
    .line 57
    iput-boolean v10, v7, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    iget-object v4, v2, Lׅ/s;->Х:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v4, Lׅ/w20;

    .line 63
    .line 64
    iget-boolean v4, v4, Lׅ/w20;->A:Z

    .line 65
    .line 66
    if-eqz v4, :cond_1

    .line 67
    .line 68
    sget-object v4, Lׅ/m30;->K:Lׅ/m30;

    .line 69
    .line 70
    new-instance v11, Lׅ/X;

    .line 71
    .line 72
    invoke-direct {v11, v5, v6}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    invoke-static {v3, v10, v4, v11}, Lׅ/hf0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 79
    .line 80
    .line 81
    iput-boolean v10, v7, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 82
    .line 83
    :cond_1
    :goto_0
    iget-object v4, v2, Lׅ/s;->y:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v4, Lׅ/w20;

    .line 86
    .line 87
    iget-boolean v4, v4, Lׅ/w20;->A:Z

    .line 88
    .line 89
    const/4 v12, 0x0

    .line 90
    if-eqz v4, :cond_c

    .line 91
    .line 92
    sget-object v4, Lׅ/l30;->K:Lׅ/l30;

    .line 93
    .line 94
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    invoke-static {v3, v10, v4, v9}, Lׅ/hf0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    invoke-static {v12}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    new-instance v11, Ljava/util/LinkedHashMap;

    .line 108
    .line 109
    invoke-direct {v11}, Ljava/util/LinkedHashMap;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 113
    .line 114
    .line 115
    move-result v13

    .line 116
    const/4 v14, 0x0

    .line 117
    :goto_1
    if-ge v14, v13, :cond_2

    .line 118
    .line 119
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v15

    .line 123
    add-int/lit8 v14, v14, 0x1

    .line 124
    .line 125
    check-cast v15, Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {v15}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    new-instance v8, Lׅ/a30;

    .line 132
    .line 133
    invoke-direct {v8, v15, v10, v11}, Lׅ/a30;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    invoke-static {v3, v10, v9, v8}, Lׅ/hf0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 137
    .line 138
    .line 139
    const/4 v8, 0x2

    .line 140
    const/4 v9, 0x0

    .line 141
    goto :goto_1

    .line 142
    :cond_2
    invoke-virtual {v11}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    :cond_3
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    if-eqz v8, :cond_b

    .line 155
    .line 156
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v8

    .line 160
    check-cast v8, Ljava/util/Map$Entry;

    .line 161
    .line 162
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    check-cast v9, Ljava/lang/String;

    .line 167
    .line 168
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    check-cast v8, Ljava/lang/String;

    .line 173
    .line 174
    invoke-static {v8, v12}, Lׅ/u01;->K(Ljava/lang/String;Z)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v11

    .line 178
    invoke-static {v8, v12}, Lׅ/u01;->К(Ljava/lang/String;Z)I

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    if-ltz v8, :cond_5

    .line 183
    .line 184
    if-ge v8, v5, :cond_5

    .line 185
    .line 186
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 187
    .line 188
    .line 189
    move-result v13

    .line 190
    if-nez v13, :cond_4

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_4
    invoke-static {v8}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v13

    .line 197
    const-string v14, "_"

    .line 198
    .line 199
    invoke-static {v13, v14, v9}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v13

    .line 203
    goto :goto_4

    .line 204
    :cond_5
    :goto_3
    const/4 v13, 0x0

    .line 205
    :goto_4
    if-eqz v13, :cond_3

    .line 206
    .line 207
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 208
    .line 209
    .line 210
    move-result v14

    .line 211
    if-nez v14, :cond_6

    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_6
    if-eqz v11, :cond_3

    .line 215
    .line 216
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 217
    .line 218
    .line 219
    move-result v14

    .line 220
    if-nez v14, :cond_7

    .line 221
    .line 222
    goto :goto_2

    .line 223
    :cond_7
    invoke-static {v8}, Lׅ/su0;->H(I)Z

    .line 224
    .line 225
    .line 226
    move-result v14

    .line 227
    if-nez v14, :cond_8

    .line 228
    .line 229
    goto :goto_2

    .line 230
    :cond_8
    sget-object v14, Lׅ/l30;->K:Lׅ/l30;

    .line 231
    .line 232
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    invoke-static {}, Lׅ/l30;->g()Lׅ/y30;

    .line 236
    .line 237
    .line 238
    move-result-object v14

    .line 239
    invoke-virtual {v14, v13, v11}, Lׅ/x30;->x(Ljava/lang/String;Ljava/lang/String;)Lׅ/u30;

    .line 240
    .line 241
    .line 242
    invoke-static {v8}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v8

    .line 246
    if-eqz v9, :cond_a

    .line 247
    .line 248
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 249
    .line 250
    .line 251
    move-result v13

    .line 252
    if-nez v13, :cond_9

    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_9
    invoke-static {v11, v8, v9}, Lׅ/u01;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    goto :goto_6

    .line 260
    :cond_a
    :goto_5
    invoke-static {v11, v8}, Lׅ/u01;->X(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v8

    .line 264
    :goto_6
    invoke-static {v8}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 265
    .line 266
    .line 267
    move-result-object v11

    .line 268
    new-instance v13, Lׅ/z20;

    .line 269
    .line 270
    invoke-direct {v13, v8, v9}, Lׅ/z20;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    invoke-static {v3, v10, v11, v13}, Lׅ/hf0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 274
    .line 275
    .line 276
    goto :goto_2

    .line 277
    :cond_b
    invoke-virtual {v4, v12, v12}, Lׅ/y40;->C(ZZ)Z

    .line 278
    .line 279
    .line 280
    :cond_c
    iget-boolean v0, v0, Lׅ/w20;->A:Z

    .line 281
    .line 282
    iget-object v4, v2, Lׅ/s;->у:Ljava/lang/Object;

    .line 283
    .line 284
    check-cast v4, Lׅ/w20;

    .line 285
    .line 286
    iget-boolean v4, v4, Lׅ/w20;->A:Z

    .line 287
    .line 288
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 289
    .line 290
    .line 291
    const/4 v8, 0x4

    .line 292
    const/4 v13, -0x1

    .line 293
    const-string v9, "ImporterImpl"

    .line 294
    .line 295
    if-nez v0, :cond_e

    .line 296
    .line 297
    if-nez v4, :cond_e

    .line 298
    .line 299
    :cond_d
    const/16 v19, 0x4

    .line 300
    .line 301
    const/16 v27, 0x1

    .line 302
    .line 303
    goto/16 :goto_11

    .line 304
    .line 305
    :cond_e
    new-instance v11, Lׅ/vb1;

    .line 306
    .line 307
    iget-object v6, v6, Lׅ/d30;->B:Landroid/content/Context;

    .line 308
    .line 309
    invoke-direct {v11, v6, v5}, Lׅ/vb1;-><init>(Landroid/content/Context;I)V

    .line 310
    .line 311
    .line 312
    new-instance v6, Ljava/util/ArrayList;

    .line 313
    .line 314
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 315
    .line 316
    .line 317
    if-eqz v0, :cond_f

    .line 318
    .line 319
    invoke-virtual {v11, v8, v6}, Lׅ/vb1;->О(ILjava/util/ArrayList;)V

    .line 320
    .line 321
    .line 322
    :cond_f
    if-eqz v4, :cond_10

    .line 323
    .line 324
    invoke-virtual {v11, v8, v6}, Lׅ/vb1;->p(ILjava/util/ArrayList;)V

    .line 325
    .line 326
    .line 327
    :cond_10
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 328
    .line 329
    .line 330
    move-result v4

    .line 331
    const/4 v0, 0x0

    .line 332
    :goto_7
    if-ge v0, v4, :cond_d

    .line 333
    .line 334
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v11

    .line 338
    add-int/lit8 v18, v0, 0x1

    .line 339
    .line 340
    check-cast v11, Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 341
    .line 342
    invoke-virtual {v11}, Lcom/auris/audioplayer/plugin/SkinInfo;->X()Z

    .line 343
    .line 344
    .line 345
    move-result v0

    .line 346
    if-eqz v0, :cond_11

    .line 347
    .line 348
    move/from16 v0, v18

    .line 349
    .line 350
    goto :goto_7

    .line 351
    :cond_11
    iget-object v11, v11, Lcom/auris/audioplayer/plugin/SkinInfo;->d:Ljava/lang/String;

    .line 352
    .line 353
    sget-object v0, Lׅ/pv1;->B:Lׅ/pv1;

    .line 354
    .line 355
    invoke-virtual {v0, v11}, Lׅ/zt;->А(Ljava/lang/String;)Lׅ/o30;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    new-instance v14, Lׅ/p30;

    .line 360
    .line 361
    invoke-direct {v14, v0}, Lׅ/p30;-><init>(Lׅ/x30;)V

    .line 362
    .line 363
    .line 364
    :try_start_0
    const-string v0, "SELECT name, type, value FROM prefs  WHERE file=? AND name LIKE ? ESCAPE \'\\\'"

    .line 365
    .line 366
    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 370
    const/16 v19, 0x4

    .line 371
    .line 372
    :try_start_1
    invoke-static {v11}, Lׅ/l2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v8

    .line 376
    new-instance v5, Ljava/lang/StringBuilder;

    .line 377
    .line 378
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    const-string v8, "%"

    .line 385
    .line 386
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v5

    .line 393
    filled-new-array {v15, v5}, [Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v5

    .line 397
    invoke-virtual {v3, v0, v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 398
    .line 399
    .line 400
    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 401
    if-eqz v5, :cond_1f

    .line 402
    .line 403
    :goto_8
    :try_start_2
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    if-eqz v0, :cond_1f

    .line 408
    .line 409
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 417
    const/4 v15, 0x2

    .line 418
    const/16 v27, 0x1

    .line 419
    .line 420
    :try_start_3
    invoke-interface {v5, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v10

    .line 424
    if-eqz v0, :cond_12

    .line 425
    .line 426
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 427
    .line 428
    .line 429
    move-result v15

    .line 430
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 431
    .line 432
    .line 433
    move-result v7

    .line 434
    if-gt v15, v7, :cond_13

    .line 435
    .line 436
    :cond_12
    move-object v7, v11

    .line 437
    move-object v10, v14

    .line 438
    goto/16 :goto_a

    .line 439
    .line 440
    :cond_13
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 441
    .line 442
    .line 443
    move-result v7

    .line 444
    invoke-virtual {v0, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    if-eqz v8, :cond_15

    .line 449
    .line 450
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 451
    .line 452
    .line 453
    move-result v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 454
    const/16 v15, 0x62

    .line 455
    .line 456
    if-eq v7, v15, :cond_1d

    .line 457
    .line 458
    const/16 v15, 0x66

    .line 459
    .line 460
    if-eq v7, v15, :cond_1b

    .line 461
    .line 462
    const/16 v15, 0x69

    .line 463
    .line 464
    if-eq v7, v15, :cond_19

    .line 465
    .line 466
    const/16 v15, 0x6c

    .line 467
    .line 468
    if-eq v7, v15, :cond_17

    .line 469
    .line 470
    const/16 v15, 0x73

    .line 471
    .line 472
    if-eq v7, v15, :cond_14

    .line 473
    .line 474
    goto :goto_9

    .line 475
    :cond_14
    :try_start_4
    const-string v7, "s"

    .line 476
    .line 477
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result v7

    .line 481
    if-nez v7, :cond_16

    .line 482
    .line 483
    :cond_15
    :goto_9
    const/4 v10, 0x1

    .line 484
    goto :goto_8

    .line 485
    :cond_16
    invoke-virtual {v14, v0, v10}, Lׅ/p30;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 486
    .line 487
    .line 488
    goto :goto_9

    .line 489
    :catchall_0
    move-exception v0

    .line 490
    move-object v8, v0

    .line 491
    move-object v7, v11

    .line 492
    move-object v10, v14

    .line 493
    goto/16 :goto_c

    .line 494
    .line 495
    :cond_17
    const-string v7, "l"

    .line 496
    .line 497
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 498
    .line 499
    .line 500
    move-result v7

    .line 501
    if-nez v7, :cond_18

    .line 502
    .line 503
    goto :goto_9

    .line 504
    :cond_18
    const-wide/16 v24, 0x0

    .line 505
    .line 506
    const/16 v26, 0x0

    .line 507
    .line 508
    const/16 v21, 0x0

    .line 509
    .line 510
    const/16 v22, -0x1

    .line 511
    .line 512
    const/16 v23, 0xa

    .line 513
    .line 514
    move-object/from16 v20, v10

    .line 515
    .line 516
    invoke-static/range {v20 .. v26}, Lcom/auris/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 517
    .line 518
    .line 519
    move-result-wide v7

    .line 520
    invoke-virtual {v14, v0, v7, v8}, Lׅ/p30;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 521
    .line 522
    .line 523
    goto :goto_9

    .line 524
    :cond_19
    move-object v7, v10

    .line 525
    const-string v10, "i"

    .line 526
    .line 527
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 528
    .line 529
    .line 530
    move-result v8

    .line 531
    if-nez v8, :cond_1a

    .line 532
    .line 533
    goto :goto_9

    .line 534
    :cond_1a
    const/16 v8, 0xa

    .line 535
    .line 536
    invoke-static {v7, v12, v13, v8, v12}, Lcom/auris/utils/ParseUtils;->parseInt(Ljava/lang/String;IIII)I

    .line 537
    .line 538
    .line 539
    move-result v7

    .line 540
    invoke-virtual {v14, v0, v7}, Lׅ/p30;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 541
    .line 542
    .line 543
    goto :goto_9

    .line 544
    :cond_1b
    move-object v7, v10

    .line 545
    :try_start_5
    const-string v10, "f"

    .line 546
    .line 547
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v8
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 551
    if-nez v8, :cond_1c

    .line 552
    .line 553
    goto :goto_9

    .line 554
    :cond_1c
    const/4 v8, 0x0

    .line 555
    float-to-double v12, v8

    .line 556
    const/16 v16, 0x0

    .line 557
    .line 558
    move-object v10, v11

    .line 559
    move-object v11, v7

    .line 560
    move-object v7, v10

    .line 561
    move-object v10, v14

    .line 562
    move-wide v14, v12

    .line 563
    const/4 v12, 0x0

    .line 564
    const/4 v13, -0x1

    .line 565
    :try_start_6
    invoke-static/range {v11 .. v16}, Lcom/auris/utils/ParseUtils;->А(Ljava/lang/String;IID[I)D

    .line 566
    .line 567
    .line 568
    move-result-wide v14

    .line 569
    double-to-float v8, v14

    .line 570
    invoke-virtual {v10, v0, v8}, Lׅ/p30;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 571
    .line 572
    .line 573
    :goto_a
    move-object v11, v7

    .line 574
    move-object v14, v10

    .line 575
    goto :goto_9

    .line 576
    :catchall_1
    move-exception v0

    .line 577
    :goto_b
    move-object v8, v0

    .line 578
    goto :goto_c

    .line 579
    :catchall_2
    move-exception v0

    .line 580
    move-object v7, v11

    .line 581
    move-object v10, v14

    .line 582
    goto :goto_b

    .line 583
    :cond_1d
    move-object v7, v11

    .line 584
    move-object v11, v10

    .line 585
    move-object v10, v14

    .line 586
    const-string v14, "b"

    .line 587
    .line 588
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 589
    .line 590
    .line 591
    move-result v8

    .line 592
    if-nez v8, :cond_1e

    .line 593
    .line 594
    goto :goto_a

    .line 595
    :cond_1e
    const-string v8, "1"

    .line 596
    .line 597
    invoke-virtual {v8, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 598
    .line 599
    .line 600
    move-result v8

    .line 601
    invoke-virtual {v10, v0, v8}, Lׅ/p30;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 602
    .line 603
    .line 604
    goto :goto_a

    .line 605
    :catchall_3
    move-exception v0

    .line 606
    move-object v7, v11

    .line 607
    move-object v10, v14

    .line 608
    const/16 v27, 0x1

    .line 609
    .line 610
    goto :goto_b

    .line 611
    :cond_1f
    move-object v7, v11

    .line 612
    move-object v10, v14

    .line 613
    const/16 v27, 0x1

    .line 614
    .line 615
    const/4 v8, 0x0

    .line 616
    goto :goto_d

    .line 617
    :goto_c
    :try_start_7
    throw v8
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 618
    :catchall_4
    move-exception v0

    .line 619
    :try_start_8
    invoke-static {v5, v8}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 620
    .line 621
    .line 622
    throw v0

    .line 623
    :catchall_5
    move-exception v0

    .line 624
    goto :goto_10

    .line 625
    :goto_d
    invoke-static {v5, v8}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 626
    .line 627
    .line 628
    :goto_e
    invoke-virtual {v10}, Lׅ/p30;->apply()V

    .line 629
    .line 630
    .line 631
    move/from16 v0, v18

    .line 632
    .line 633
    const/4 v5, 0x6

    .line 634
    const/4 v8, 0x4

    .line 635
    const/4 v10, 0x1

    .line 636
    goto/16 :goto_7

    .line 637
    .line 638
    :catchall_6
    move-exception v0

    .line 639
    move-object v7, v11

    .line 640
    move-object v10, v14

    .line 641
    :goto_f
    const/16 v27, 0x1

    .line 642
    .line 643
    goto :goto_10

    .line 644
    :catchall_7
    move-exception v0

    .line 645
    move-object v7, v11

    .line 646
    move-object v10, v14

    .line 647
    const/16 v19, 0x4

    .line 648
    .line 649
    goto :goto_f

    .line 650
    :goto_10
    :try_start_9
    invoke-static {v9, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_8

    .line 651
    .line 652
    .line 653
    goto :goto_e

    .line 654
    :catchall_8
    move-exception v0

    .line 655
    invoke-virtual {v10}, Lׅ/p30;->apply()V

    .line 656
    .line 657
    .line 658
    throw v0

    .line 659
    :goto_11
    iget-object v0, v2, Lׅ/s;->x:Ljava/lang/Object;

    .line 660
    .line 661
    check-cast v0, Lׅ/w20;

    .line 662
    .line 663
    iget-boolean v0, v0, Lׅ/w20;->A:Z

    .line 664
    .line 665
    if-eqz v0, :cond_20

    .line 666
    .line 667
    sget-object v0, Lׅ/rr;->K:Lׅ/rr;

    .line 668
    .line 669
    const/4 v8, 0x0

    .line 670
    const/4 v15, 0x2

    .line 671
    invoke-static {v3, v15, v0, v8}, Lׅ/hf0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 672
    .line 673
    .line 674
    :cond_20
    iget-object v0, v2, Lׅ/s;->А:Ljava/lang/Object;

    .line 675
    .line 676
    check-cast v0, Lׅ/w20;

    .line 677
    .line 678
    iget-boolean v0, v0, Lׅ/w20;->A:Z

    .line 679
    .line 680
    iget-object v4, v1, Lׅ/ff0;->x:Landroid/database/sqlite/SQLiteDatabase;

    .line 681
    .line 682
    const-string v5, " FROM "

    .line 683
    .line 684
    const-string v6, "SELECT "

    .line 685
    .line 686
    const-string v7, "VALUES"

    .line 687
    .line 688
    const-string v8, "REPLACE INTO "

    .line 689
    .line 690
    const/4 v14, 0x3

    .line 691
    if-eqz v0, :cond_31

    .line 692
    .line 693
    const/4 v15, 0x6

    .line 694
    new-array v0, v15, [Ljava/lang/CharSequence;

    .line 695
    .line 696
    const-string v15, "REPLACE INTO"

    .line 697
    .line 698
    const/16 v16, 0x0

    .line 699
    .line 700
    aput-object v15, v0, v16

    .line 701
    .line 702
    const-string v15, "eq_presets"

    .line 703
    .line 704
    aput-object v15, v0, v27

    .line 705
    .line 706
    const-string v16, "(_id, preset, _data, name, bind_to_speaker, bind_to_wired, bind_to_bt, bind_to_usb, bind_to_other, "

    .line 707
    .line 708
    const/16 v17, 0x2

    .line 709
    .line 710
    aput-object v16, v0, v17

    .line 711
    .line 712
    const-string v16, "data_blob, parametric, sort)"

    .line 713
    .line 714
    aput-object v16, v0, v14

    .line 715
    .line 716
    aput-object v7, v0, v19

    .line 717
    .line 718
    const-string v16, "(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"

    .line 719
    .line 720
    const-wide/16 v20, 0x0

    .line 721
    .line 722
    const/4 v10, 0x5

    .line 723
    aput-object v16, v0, v10

    .line 724
    .line 725
    invoke-static {v0}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object v0

    .line 729
    invoke-virtual {v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 730
    .line 731
    .line 732
    move-result-object v11

    .line 733
    const-string v0, "(preset_id, device, device_name, device_address)"

    .line 734
    .line 735
    const-string v13, "(?, ?, ?, ?)"

    .line 736
    .line 737
    const-string v10, "eq_preset_devices"

    .line 738
    .line 739
    filled-new-array {v8, v10, v0, v7, v13}, [Ljava/lang/String;

    .line 740
    .line 741
    .line 742
    move-result-object v0

    .line 743
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 744
    .line 745
    .line 746
    move-result-object v0

    .line 747
    invoke-virtual {v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 748
    .line 749
    .line 750
    move-result-object v10

    .line 751
    const/4 v13, 0x1

    .line 752
    new-array v14, v13, [Ljava/lang/String;

    .line 753
    .line 754
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 755
    .line 756
    .line 757
    :try_start_a
    const-string v0, "_id, preset, _data, name, bind_flags"

    .line 758
    .line 759
    filled-new-array {v6, v0, v5, v15}, [Ljava/lang/String;

    .line 760
    .line 761
    .line 762
    move-result-object v0

    .line 763
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v0

    .line 767
    const/4 v13, 0x0

    .line 768
    invoke-virtual {v3, v0, v13}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 769
    .line 770
    .line 771
    move-result-object v15
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1c

    .line 772
    if-eqz v15, :cond_30

    .line 773
    .line 774
    const/4 v13, 0x0

    .line 775
    :goto_12
    :try_start_b
    invoke-interface {v15}, Landroid/database/Cursor;->moveToNext()Z

    .line 776
    .line 777
    .line 778
    move-result v0

    .line 779
    if-eqz v0, :cond_2f

    .line 780
    .line 781
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 782
    .line 783
    .line 784
    invoke-interface {v15, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 785
    .line 786
    .line 787
    move-result-wide v0

    .line 788
    const/4 v12, 0x1

    .line 789
    const/16 v23, 0x0

    .line 790
    .line 791
    invoke-interface {v15, v12}, Landroid/database/Cursor;->isNull(I)Z

    .line 792
    .line 793
    .line 794
    move-result v24

    .line 795
    if-eqz v24, :cond_21

    .line 796
    .line 797
    const/16 v24, -0x1

    .line 798
    .line 799
    goto :goto_13

    .line 800
    :cond_21
    invoke-interface {v15, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 801
    .line 802
    .line 803
    move-result v24

    .line 804
    :goto_13
    invoke-virtual {v11, v12, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 805
    .line 806
    .line 807
    move-wide/from16 v25, v0

    .line 808
    .line 809
    const/4 v12, 0x2

    .line 810
    invoke-interface {v15, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_18

    .line 814
    if-nez v0, :cond_22

    .line 815
    .line 816
    const/4 v1, 0x3

    .line 817
    :try_start_c
    invoke-virtual {v11, v1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    .line 818
    .line 819
    .line 820
    goto :goto_14

    .line 821
    :catchall_9
    move-exception v0

    .line 822
    move-object v1, v0

    .line 823
    move-object/from16 v28, v11

    .line 824
    .line 825
    goto/16 :goto_30

    .line 826
    .line 827
    :cond_22
    const/4 v1, 0x3

    .line 828
    :try_start_d
    invoke-virtual {v11, v1, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 829
    .line 830
    .line 831
    :goto_14
    invoke-interface {v15, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 832
    .line 833
    .line 834
    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_18

    .line 835
    if-nez v0, :cond_23

    .line 836
    .line 837
    const/4 v1, 0x4

    .line 838
    :try_start_e
    invoke-virtual {v11, v1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 839
    .line 840
    .line 841
    goto :goto_15

    .line 842
    :cond_23
    const/4 v1, 0x4

    .line 843
    :try_start_f
    invoke-virtual {v11, v1, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 844
    .line 845
    .line 846
    :goto_15
    invoke-interface {v15, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 847
    .line 848
    .line 849
    move-result v0

    .line 850
    and-int/lit8 v1, v0, 0x1

    .line 851
    .line 852
    const-wide/16 v28, 0x1

    .line 853
    .line 854
    move/from16 v18, v0

    .line 855
    .line 856
    if-eqz v1, :cond_24

    .line 857
    .line 858
    move-wide/from16 v0, v28

    .line 859
    .line 860
    :goto_16
    const/4 v12, 0x5

    .line 861
    goto :goto_17

    .line 862
    :cond_24
    move-wide/from16 v0, v20

    .line 863
    .line 864
    goto :goto_16

    .line 865
    :goto_17
    invoke-virtual {v11, v12, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 866
    .line 867
    .line 868
    and-int/lit8 v0, v18, 0x2

    .line 869
    .line 870
    if-eqz v0, :cond_25

    .line 871
    .line 872
    move-wide/from16 v0, v28

    .line 873
    .line 874
    :goto_18
    const/4 v12, 0x6

    .line 875
    goto :goto_19

    .line 876
    :cond_25
    move-wide/from16 v0, v20

    .line 877
    .line 878
    goto :goto_18

    .line 879
    :goto_19
    invoke-virtual {v11, v12, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 880
    .line 881
    .line 882
    and-int/lit8 v0, v18, 0x4

    .line 883
    .line 884
    if-eqz v0, :cond_26

    .line 885
    .line 886
    move-wide/from16 v0, v28

    .line 887
    .line 888
    goto :goto_1a

    .line 889
    :cond_26
    move-wide/from16 v0, v20

    .line 890
    .line 891
    :goto_1a
    const/4 v12, 0x7

    .line 892
    invoke-virtual {v11, v12, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 893
    .line 894
    .line 895
    and-int/lit8 v0, v18, 0x8

    .line 896
    .line 897
    if-eqz v0, :cond_27

    .line 898
    .line 899
    move-wide/from16 v0, v28

    .line 900
    .line 901
    goto :goto_1b

    .line 902
    :cond_27
    move-wide/from16 v0, v20

    .line 903
    .line 904
    :goto_1b
    const/16 v12, 0x8

    .line 905
    .line 906
    invoke-virtual {v11, v12, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 907
    .line 908
    .line 909
    and-int/lit8 v0, v18, 0x10

    .line 910
    .line 911
    if-eqz v0, :cond_28

    .line 912
    .line 913
    move-wide/from16 v0, v28

    .line 914
    .line 915
    goto :goto_1c

    .line 916
    :cond_28
    move-wide/from16 v0, v20

    .line 917
    .line 918
    :goto_1c
    const/16 v12, 0x9

    .line 919
    .line 920
    invoke-virtual {v11, v12, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 921
    .line 922
    .line 923
    invoke-static/range {v25 .. v26}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v0

    .line 927
    aput-object v0, v14, v23
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_18

    .line 928
    .line 929
    :try_start_10
    const-string v0, "SELECT data_blob, parametric, sort FROM eq_presets WHERE _id=?"

    .line 930
    .line 931
    invoke-virtual {v3, v0, v14}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 932
    .line 933
    .line 934
    move-result-object v1
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_10

    .line 935
    if-eqz v1, :cond_29

    .line 936
    .line 937
    :try_start_11
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 938
    .line 939
    .line 940
    move-result v0

    .line 941
    if-eqz v0, :cond_29

    .line 942
    .line 943
    const/4 v12, 0x0

    .line 944
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getBlob(I)[B

    .line 945
    .line 946
    .line 947
    move-result-object v18
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_c

    .line 948
    const/4 v12, 0x1

    .line 949
    :try_start_12
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 950
    .line 951
    .line 952
    move-result v25
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    .line 953
    const/4 v12, 0x2

    .line 954
    :try_start_13
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 955
    .line 956
    .line 957
    move-result v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_a

    .line 958
    :goto_1d
    const/4 v12, 0x0

    .line 959
    goto :goto_20

    .line 960
    :catchall_a
    move-exception v0

    .line 961
    move-object v12, v0

    .line 962
    goto :goto_1f

    .line 963
    :catchall_b
    move-exception v0

    .line 964
    move-object v12, v0

    .line 965
    :goto_1e
    const/16 v25, 0x0

    .line 966
    .line 967
    goto :goto_1f

    .line 968
    :catchall_c
    move-exception v0

    .line 969
    move-object v12, v0

    .line 970
    const/16 v18, 0x0

    .line 971
    .line 972
    goto :goto_1e

    .line 973
    :goto_1f
    :try_start_14
    throw v12
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_d

    .line 974
    :catchall_d
    move-exception v0

    .line 975
    :try_start_15
    invoke-static {v1, v12}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 976
    .line 977
    .line 978
    throw v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_e

    .line 979
    :catchall_e
    nop

    .line 980
    move/from16 v12, v25

    .line 981
    .line 982
    const/4 v0, 0x0

    .line 983
    goto :goto_22

    .line 984
    :cond_29
    const/4 v0, 0x0

    .line 985
    const/16 v18, 0x0

    .line 986
    .line 987
    const/16 v25, 0x0

    .line 988
    .line 989
    goto :goto_1d

    .line 990
    :goto_20
    :try_start_16
    invoke-static {v1, v12}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_f

    .line 991
    .line 992
    .line 993
    :goto_21
    move/from16 v12, v25

    .line 994
    .line 995
    :goto_22
    move-object/from16 v1, v18

    .line 996
    .line 997
    goto :goto_23

    .line 998
    :catchall_f
    nop

    .line 999
    goto :goto_21

    .line 1000
    :catchall_10
    nop

    .line 1001
    const/4 v0, 0x0

    .line 1002
    const/4 v12, 0x0

    .line 1003
    const/16 v18, 0x0

    .line 1004
    .line 1005
    goto :goto_22

    .line 1006
    :goto_23
    if-eqz v1, :cond_2a

    .line 1007
    .line 1008
    move/from16 v18, v13

    .line 1009
    .line 1010
    const/16 v13, 0xa

    .line 1011
    .line 1012
    :try_start_17
    invoke-virtual {v11, v13, v1}, Landroid/database/sqlite/SQLiteProgram;->bindBlob(I[B)V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_9

    .line 1013
    .line 1014
    .line 1015
    goto :goto_24

    .line 1016
    :cond_2a
    move/from16 v18, v13

    .line 1017
    .line 1018
    const/16 v13, 0xa

    .line 1019
    .line 1020
    :try_start_18
    invoke-virtual {v11, v13}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 1021
    .line 1022
    .line 1023
    if-nez v24, :cond_2b

    .line 1024
    .line 1025
    const/4 v1, -0x1

    .line 1026
    goto :goto_25

    .line 1027
    :cond_2b
    :goto_24
    move/from16 v1, v24

    .line 1028
    .line 1029
    :goto_25
    const/16 v13, 0xb

    .line 1030
    .line 1031
    move-object/from16 v24, v5

    .line 1032
    .line 1033
    move-object/from16 v25, v6

    .line 1034
    .line 1035
    int-to-long v5, v12

    .line 1036
    invoke-virtual {v11, v13, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1037
    .line 1038
    .line 1039
    const/16 v5, 0xc

    .line 1040
    .line 1041
    int-to-long v12, v0

    .line 1042
    invoke-virtual {v11, v5, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_18

    .line 1043
    .line 1044
    .line 1045
    if-ltz v1, :cond_2c

    .line 1046
    .line 1047
    int-to-long v0, v1

    .line 1048
    const/4 v12, 0x2

    .line 1049
    :try_start_19
    invoke-virtual {v11, v12, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_9

    .line 1050
    .line 1051
    .line 1052
    goto :goto_26

    .line 1053
    :cond_2c
    const/4 v12, 0x2

    .line 1054
    :try_start_1a
    invoke-virtual {v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 1055
    .line 1056
    .line 1057
    :goto_26
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 1058
    .line 1059
    .line 1060
    move-result-wide v0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_18

    .line 1061
    cmp-long v5, v0, v20

    .line 1062
    .line 1063
    if-ltz v5, :cond_2e

    .line 1064
    .line 1065
    :try_start_1b
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v0

    .line 1069
    const/4 v12, 0x0

    .line 1070
    aput-object v0, v14, v12

    .line 1071
    .line 1072
    const-string v0, "SELECT preset_id, device, device_name, device_address FROM eq_preset_devices WHERE _id=?"

    .line 1073
    .line 1074
    invoke-virtual {v3, v0, v14}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v1
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_16

    .line 1078
    :goto_27
    :try_start_1c
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 1079
    .line 1080
    .line 1081
    move-result v0

    .line 1082
    if-eqz v0, :cond_2d

    .line 1083
    .line 1084
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 1085
    .line 1086
    .line 1087
    move-result-wide v5
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_14

    .line 1088
    move-object/from16 v26, v14

    .line 1089
    .line 1090
    const/4 v12, 0x1

    .line 1091
    :try_start_1d
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 1092
    .line 1093
    .line 1094
    move-result-wide v13

    .line 1095
    const/4 v12, 0x2

    .line 1096
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_13

    .line 1100
    move-object/from16 v28, v11

    .line 1101
    .line 1102
    const/4 v12, 0x3

    .line 1103
    :try_start_1e
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v11

    .line 1107
    const/4 v12, 0x1

    .line 1108
    invoke-virtual {v10, v12, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1109
    .line 1110
    .line 1111
    const/4 v12, 0x2

    .line 1112
    invoke-virtual {v10, v12, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1113
    .line 1114
    .line 1115
    const/4 v12, 0x3

    .line 1116
    invoke-virtual {v10, v12, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_12

    .line 1117
    .line 1118
    .line 1119
    const/4 v5, 0x4

    .line 1120
    :try_start_1f
    invoke-virtual {v10, v5, v11}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1121
    .line 1122
    .line 1123
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_11

    .line 1124
    .line 1125
    .line 1126
    move-object/from16 v14, v26

    .line 1127
    .line 1128
    move-object/from16 v11, v28

    .line 1129
    .line 1130
    const/4 v12, 0x0

    .line 1131
    goto :goto_27

    .line 1132
    :catchall_11
    move-exception v0

    .line 1133
    :goto_28
    move-object v6, v0

    .line 1134
    goto :goto_2a

    .line 1135
    :catchall_12
    move-exception v0

    .line 1136
    :goto_29
    const/4 v5, 0x4

    .line 1137
    goto :goto_28

    .line 1138
    :catchall_13
    move-exception v0

    .line 1139
    move-object/from16 v28, v11

    .line 1140
    .line 1141
    goto :goto_29

    .line 1142
    :catchall_14
    move-exception v0

    .line 1143
    move-object/from16 v28, v11

    .line 1144
    .line 1145
    move-object/from16 v26, v14

    .line 1146
    .line 1147
    goto :goto_29

    .line 1148
    :cond_2d
    move-object/from16 v28, v11

    .line 1149
    .line 1150
    move-object/from16 v26, v14

    .line 1151
    .line 1152
    const/4 v5, 0x4

    .line 1153
    :try_start_20
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_17

    .line 1154
    .line 1155
    .line 1156
    goto :goto_2b

    .line 1157
    :goto_2a
    :try_start_21
    throw v6
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_15

    .line 1158
    :catchall_15
    move-exception v0

    .line 1159
    :try_start_22
    invoke-static {v1, v6}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1160
    .line 1161
    .line 1162
    throw v0
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_17

    .line 1163
    :catchall_16
    move-object/from16 v28, v11

    .line 1164
    .line 1165
    move-object/from16 v26, v14

    .line 1166
    .line 1167
    const/4 v5, 0x4

    .line 1168
    :catchall_17
    :goto_2b
    add-int/lit8 v13, v18, 0x1

    .line 1169
    .line 1170
    move-object/from16 v1, p0

    .line 1171
    .line 1172
    move-object/from16 v5, v24

    .line 1173
    .line 1174
    move-object/from16 v6, v25

    .line 1175
    .line 1176
    move-object/from16 v14, v26

    .line 1177
    .line 1178
    move-object/from16 v11, v28

    .line 1179
    .line 1180
    :goto_2c
    const/4 v12, 0x0

    .line 1181
    const/16 v19, 0x4

    .line 1182
    .line 1183
    goto/16 :goto_12

    .line 1184
    .line 1185
    :cond_2e
    move-object/from16 v1, p0

    .line 1186
    .line 1187
    move/from16 v13, v18

    .line 1188
    .line 1189
    move-object/from16 v5, v24

    .line 1190
    .line 1191
    move-object/from16 v6, v25

    .line 1192
    .line 1193
    goto :goto_2c

    .line 1194
    :catchall_18
    move-exception v0

    .line 1195
    move-object/from16 v28, v11

    .line 1196
    .line 1197
    :goto_2d
    move-object v1, v0

    .line 1198
    goto :goto_30

    .line 1199
    :cond_2f
    move/from16 v18, v13

    .line 1200
    .line 1201
    move/from16 v12, v18

    .line 1202
    .line 1203
    :goto_2e
    move-object/from16 v24, v5

    .line 1204
    .line 1205
    move-object/from16 v25, v6

    .line 1206
    .line 1207
    move-object/from16 v28, v11

    .line 1208
    .line 1209
    goto :goto_2f

    .line 1210
    :cond_30
    const/4 v12, 0x0

    .line 1211
    goto :goto_2e

    .line 1212
    :goto_2f
    :try_start_23
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_1a

    .line 1213
    .line 1214
    .line 1215
    const/4 v13, 0x0

    .line 1216
    :try_start_24
    invoke-static {v15, v13}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_19

    .line 1217
    .line 1218
    .line 1219
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1220
    .line 1221
    .line 1222
    invoke-virtual/range {v28 .. v28}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1223
    .line 1224
    .line 1225
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1226
    .line 1227
    .line 1228
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1229
    .line 1230
    const-string v1, "Imported Eq presets="

    .line 1231
    .line 1232
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1233
    .line 1234
    .line 1235
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1236
    .line 1237
    .line 1238
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v0

    .line 1242
    invoke-static {v9, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1243
    .line 1244
    .line 1245
    goto :goto_32

    .line 1246
    :catchall_19
    move-exception v0

    .line 1247
    goto :goto_31

    .line 1248
    :catchall_1a
    move-exception v0

    .line 1249
    goto :goto_2d

    .line 1250
    :goto_30
    :try_start_25
    throw v1
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_1b

    .line 1251
    :catchall_1b
    move-exception v0

    .line 1252
    :try_start_26
    invoke-static {v15, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1253
    .line 1254
    .line 1255
    throw v0
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_19

    .line 1256
    :catchall_1c
    move-exception v0

    .line 1257
    move-object/from16 v28, v11

    .line 1258
    .line 1259
    :goto_31
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1260
    .line 1261
    .line 1262
    invoke-virtual/range {v28 .. v28}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1263
    .line 1264
    .line 1265
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1266
    .line 1267
    .line 1268
    throw v0

    .line 1269
    :cond_31
    move-object/from16 v24, v5

    .line 1270
    .line 1271
    move-object/from16 v25, v6

    .line 1272
    .line 1273
    const-wide/16 v20, 0x0

    .line 1274
    .line 1275
    :goto_32
    iget-object v0, v2, Lׅ/s;->X:Ljava/lang/Object;

    .line 1276
    .line 1277
    check-cast v0, Lׅ/w20;

    .line 1278
    .line 1279
    iget-boolean v0, v0, Lׅ/w20;->A:Z

    .line 1280
    .line 1281
    if-eqz v0, :cond_39

    .line 1282
    .line 1283
    const-string v0, "(_id, _data, name)"

    .line 1284
    .line 1285
    const-string v1, "(?, ?, ?)"

    .line 1286
    .line 1287
    const-string v2, "reverb_presets"

    .line 1288
    .line 1289
    filled-new-array {v8, v2, v0, v7, v1}, [Ljava/lang/String;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v0

    .line 1293
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1294
    .line 1295
    .line 1296
    move-result-object v0

    .line 1297
    invoke-virtual {v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v1

    .line 1301
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 1302
    .line 1303
    .line 1304
    :try_start_27
    const-string v0, "_id, _data, name"

    .line 1305
    .line 1306
    move-object/from16 v5, v24

    .line 1307
    .line 1308
    move-object/from16 v6, v25

    .line 1309
    .line 1310
    filled-new-array {v6, v0, v5, v2}, [Ljava/lang/String;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v0

    .line 1314
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v0
    :try_end_27
    .catch Ljava/lang/Exception; {:try_start_27 .. :try_end_27} :catch_2
    .catchall {:try_start_27 .. :try_end_27} :catchall_1f

    .line 1318
    const/4 v8, 0x0

    .line 1319
    :try_start_28
    invoke-virtual {v3, v0, v8}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 1320
    .line 1321
    .line 1322
    move-result-object v2
    :try_end_28
    .catch Ljava/lang/Exception; {:try_start_28 .. :try_end_28} :catch_1
    .catchall {:try_start_28 .. :try_end_28} :catchall_1e

    .line 1323
    if-eqz v2, :cond_35

    .line 1324
    .line 1325
    const/4 v12, 0x0

    .line 1326
    :cond_32
    :goto_33
    :try_start_29
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 1327
    .line 1328
    .line 1329
    move-result v0

    .line 1330
    if-eqz v0, :cond_36

    .line 1331
    .line 1332
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 1333
    .line 1334
    .line 1335
    const/4 v10, 0x0

    .line 1336
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 1337
    .line 1338
    .line 1339
    move-result-wide v5

    .line 1340
    const/4 v13, 0x1

    .line 1341
    invoke-virtual {v1, v13, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1342
    .line 1343
    .line 1344
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v0

    .line 1348
    if-nez v0, :cond_33

    .line 1349
    .line 1350
    const/4 v15, 0x2

    .line 1351
    invoke-virtual {v1, v15}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 1352
    .line 1353
    .line 1354
    goto :goto_34

    .line 1355
    :catchall_1d
    move-exception v0

    .line 1356
    move-object v9, v2

    .line 1357
    goto :goto_3b

    .line 1358
    :catch_0
    move-exception v0

    .line 1359
    goto :goto_39

    .line 1360
    :cond_33
    const/4 v15, 0x2

    .line 1361
    invoke-virtual {v1, v15, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1362
    .line 1363
    .line 1364
    :goto_34
    invoke-interface {v2, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v0

    .line 1368
    if-nez v0, :cond_34

    .line 1369
    .line 1370
    const/4 v3, 0x3

    .line 1371
    invoke-virtual {v1, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 1372
    .line 1373
    .line 1374
    goto :goto_35

    .line 1375
    :cond_34
    const/4 v3, 0x3

    .line 1376
    invoke-virtual {v1, v3, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1377
    .line 1378
    .line 1379
    :goto_35
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 1380
    .line 1381
    .line 1382
    move-result-wide v5

    .line 1383
    cmp-long v0, v5, v20

    .line 1384
    .line 1385
    if-ltz v0, :cond_32

    .line 1386
    .line 1387
    add-int/lit8 v12, v12, 0x1

    .line 1388
    .line 1389
    goto :goto_33

    .line 1390
    :cond_35
    const/4 v10, 0x0

    .line 1391
    const/4 v12, 0x0

    .line 1392
    :cond_36
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_29
    .catch Ljava/lang/Exception; {:try_start_29 .. :try_end_29} :catch_0
    .catchall {:try_start_29 .. :try_end_29} :catchall_1d

    .line 1393
    .line 1394
    .line 1395
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1396
    .line 1397
    .line 1398
    if-eqz v2, :cond_37

    .line 1399
    .line 1400
    :goto_36
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 1401
    .line 1402
    .line 1403
    :cond_37
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1404
    .line 1405
    .line 1406
    goto :goto_3a

    .line 1407
    :catchall_1e
    move-exception v0

    .line 1408
    :goto_37
    move-object v9, v8

    .line 1409
    goto :goto_3b

    .line 1410
    :catch_1
    move-exception v0

    .line 1411
    :goto_38
    const/4 v10, 0x0

    .line 1412
    move-object v2, v8

    .line 1413
    const/4 v12, 0x0

    .line 1414
    goto :goto_39

    .line 1415
    :catchall_1f
    move-exception v0

    .line 1416
    const/4 v8, 0x0

    .line 1417
    goto :goto_37

    .line 1418
    :catch_2
    move-exception v0

    .line 1419
    const/4 v8, 0x0

    .line 1420
    goto :goto_38

    .line 1421
    :goto_39
    :try_start_2a
    const-string v3, ""

    .line 1422
    .line 1423
    invoke-static {v9, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_1d

    .line 1424
    .line 1425
    .line 1426
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1427
    .line 1428
    .line 1429
    if-eqz v2, :cond_37

    .line 1430
    .line 1431
    goto :goto_36

    .line 1432
    :goto_3a
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1433
    .line 1434
    const-string v1, "Imported Reverb presets="

    .line 1435
    .line 1436
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1437
    .line 1438
    .line 1439
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1440
    .line 1441
    .line 1442
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1443
    .line 1444
    .line 1445
    move-result-object v0

    .line 1446
    invoke-static {v9, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1447
    .line 1448
    .line 1449
    goto :goto_3c

    .line 1450
    :goto_3b
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1451
    .line 1452
    .line 1453
    if-eqz v9, :cond_38

    .line 1454
    .line 1455
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 1456
    .line 1457
    .line 1458
    :cond_38
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1459
    .line 1460
    .line 1461
    throw v0

    .line 1462
    :cond_39
    :goto_3c
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 1463
    .line 1464
    return-object v0
.end method
