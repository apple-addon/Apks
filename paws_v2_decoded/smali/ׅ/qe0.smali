.class public final synthetic Lׅ/qe0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Lׅ/se0;

.field public final synthetic B:Lׅ/s;

.field public final synthetic X:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic x:Landroid/database/sqlite/SQLiteDatabase;


# direct methods
.method public synthetic constructor <init>(Lׅ/s;Lׅ/se0;Lkotlin/jvm/internal/Ref$BooleanRef;Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/qe0;->B:Lׅ/s;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/qe0;->A:Lׅ/se0;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/qe0;->X:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/qe0;->x:Landroid/database/sqlite/SQLiteDatabase;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lׅ/qe0;->B:Lׅ/s;

    .line 4
    .line 5
    iget-object v0, v2, Lׅ/s;->х:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lׅ/k10;

    .line 8
    .line 9
    move-object/from16 v3, p1

    .line 10
    .line 11
    check-cast v3, Landroid/database/sqlite/SQLiteDatabase;

    .line 12
    .line 13
    if-eqz v3, :cond_3c

    .line 14
    .line 15
    iget-boolean v4, v0, Lׅ/k10;->A:Z

    .line 16
    .line 17
    const/4 v5, 0x6

    .line 18
    iget-object v6, v1, Lׅ/qe0;->A:Lׅ/se0;

    .line 19
    .line 20
    iget-object v7, v1, Lׅ/qe0;->X:Lkotlin/jvm/internal/Ref$BooleanRef;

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
    sget-object v4, Lׅ/p20;->Н:Lׅ/p20;

    .line 28
    .line 29
    new-instance v11, Lׅ/jc;

    .line 30
    .line 31
    const/16 v12, 0x14

    .line 32
    .line 33
    invoke-direct {v11, v12}, Lׅ/jc;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-static {v3, v10, v4, v11}, Lׅ/se0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 40
    .line 41
    .line 42
    sget-object v4, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 43
    .line 44
    invoke-static {v3, v10, v4, v9}, Lׅ/se0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 45
    .line 46
    .line 47
    sget-object v4, Lׅ/a20;->Н:Lׅ/a20;

    .line 48
    .line 49
    new-instance v11, Lׅ/o10;

    .line 50
    .line 51
    invoke-direct {v11, v2, v8, v6}, Lׅ/o10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v3, v10, v4, v11}, Lׅ/se0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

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
    check-cast v4, Lׅ/k10;

    .line 63
    .line 64
    iget-boolean v4, v4, Lׅ/k10;->A:Z

    .line 65
    .line 66
    if-eqz v4, :cond_1

    .line 67
    .line 68
    sget-object v4, Lׅ/a20;->Н:Lׅ/a20;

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
    invoke-static {v3, v10, v4, v11}, Lׅ/se0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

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
    check-cast v4, Lׅ/k10;

    .line 86
    .line 87
    iget-boolean v4, v4, Lׅ/k10;->A:Z

    .line 88
    .line 89
    const/4 v12, 0x0

    .line 90
    if-eqz v4, :cond_d

    .line 91
    .line 92
    sget-object v4, Lׅ/z10;->Н:Lׅ/z10;

    .line 93
    .line 94
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    invoke-static {v3, v10, v4, v9}, Lׅ/se0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    invoke-static {v12}, Lׅ/qz0;->Х(Z)Ljava/util/ArrayList;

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
    const/4 v15, 0x0

    .line 118
    :goto_1
    if-ge v14, v13, :cond_3

    .line 119
    .line 120
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v16

    .line 124
    add-int/lit8 v14, v14, 0x1

    .line 125
    .line 126
    move-object/from16 v9, v16

    .line 127
    .line 128
    check-cast v9, Ljava/lang/String;

    .line 129
    .line 130
    invoke-static {v9}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    new-instance v5, Lׅ/o10;

    .line 135
    .line 136
    invoke-direct {v5, v9, v10, v11}, Lׅ/o10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    invoke-static {v3, v10, v8, v5}, Lׅ/se0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 140
    .line 141
    .line 142
    iget-object v5, v8, Lׅ/x10;->F:Lׅ/zh0;

    .line 143
    .line 144
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 145
    .line 146
    if-ne v5, v10, :cond_2

    .line 147
    .line 148
    const/4 v15, 0x1

    .line 149
    :cond_2
    const/4 v5, 0x6

    .line 150
    const/4 v8, 0x2

    .line 151
    const/4 v9, 0x0

    .line 152
    goto :goto_1

    .line 153
    :cond_3
    invoke-virtual {v11}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    :cond_4
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 162
    .line 163
    .line 164
    move-result v7

    .line 165
    if-eqz v7, :cond_c

    .line 166
    .line 167
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    check-cast v7, Ljava/util/Map$Entry;

    .line 172
    .line 173
    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v8

    .line 177
    check-cast v8, Ljava/lang/String;

    .line 178
    .line 179
    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    check-cast v7, Ljava/lang/String;

    .line 184
    .line 185
    invoke-static {v7, v12}, Lׅ/qz0;->H(Ljava/lang/String;Z)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    invoke-static {v7, v12}, Lׅ/qz0;->Н(Ljava/lang/String;Z)I

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    if-ltz v7, :cond_6

    .line 194
    .line 195
    const/4 v11, 0x6

    .line 196
    if-ge v7, v11, :cond_6

    .line 197
    .line 198
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 199
    .line 200
    .line 201
    move-result v11

    .line 202
    if-nez v11, :cond_5

    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_5
    invoke-static {v7}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v11

    .line 209
    const-string v13, "_"

    .line 210
    .line 211
    invoke-static {v11, v13, v8}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v11

    .line 215
    goto :goto_4

    .line 216
    :cond_6
    :goto_3
    const/4 v11, 0x0

    .line 217
    :goto_4
    if-eqz v11, :cond_4

    .line 218
    .line 219
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 220
    .line 221
    .line 222
    move-result v13

    .line 223
    if-nez v13, :cond_7

    .line 224
    .line 225
    goto :goto_2

    .line 226
    :cond_7
    if-eqz v9, :cond_4

    .line 227
    .line 228
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 229
    .line 230
    .line 231
    move-result v13

    .line 232
    if-nez v13, :cond_8

    .line 233
    .line 234
    goto :goto_2

    .line 235
    :cond_8
    invoke-static {v7}, Lׅ/cz0;->у(I)Z

    .line 236
    .line 237
    .line 238
    move-result v13

    .line 239
    if-nez v13, :cond_9

    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_9
    sget-object v13, Lׅ/z10;->Н:Lׅ/z10;

    .line 243
    .line 244
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 248
    .line 249
    .line 250
    move-result-object v13

    .line 251
    invoke-virtual {v13, v11, v9}, Lׅ/l20;->x(Ljava/lang/String;Ljava/lang/String;)Lׅ/i20;

    .line 252
    .line 253
    .line 254
    invoke-static {v7}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    if-eqz v8, :cond_b

    .line 259
    .line 260
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 261
    .line 262
    .line 263
    move-result v11

    .line 264
    if-nez v11, :cond_a

    .line 265
    .line 266
    goto :goto_5

    .line 267
    :cond_a
    invoke-static {v9, v7, v8}, Lׅ/qz0;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    goto :goto_6

    .line 272
    :cond_b
    :goto_5
    invoke-static {v9, v7}, Lׅ/qz0;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    :goto_6
    invoke-static {v7}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 277
    .line 278
    .line 279
    move-result-object v9

    .line 280
    new-instance v11, Lׅ/n10;

    .line 281
    .line 282
    invoke-direct {v11, v7, v8}, Lׅ/n10;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    invoke-static {v3, v10, v9, v11}, Lׅ/se0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 286
    .line 287
    .line 288
    iget-object v7, v9, Lׅ/x10;->F:Lׅ/zh0;

    .line 289
    .line 290
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 291
    .line 292
    if-ne v7, v10, :cond_4

    .line 293
    .line 294
    const/4 v15, 0x1

    .line 295
    goto/16 :goto_2

    .line 296
    .line 297
    :cond_c
    invoke-virtual {v4, v12, v12}, Lׅ/m30;->С(ZZ)Z

    .line 298
    .line 299
    .line 300
    if-eqz v15, :cond_d

    .line 301
    .line 302
    invoke-static {}, Lׅ/mr;->m()Z

    .line 303
    .line 304
    .line 305
    move-result v4

    .line 306
    if-eqz v4, :cond_d

    .line 307
    .line 308
    iget-object v4, v6, Lׅ/r10;->B:Landroid/content/Context;

    .line 309
    .line 310
    invoke-static {v4}, Lׅ/mr;->C(Landroid/content/Context;)V

    .line 311
    .line 312
    .line 313
    :cond_d
    iget-boolean v0, v0, Lׅ/k10;->A:Z

    .line 314
    .line 315
    iget-object v4, v2, Lׅ/s;->у:Ljava/lang/Object;

    .line 316
    .line 317
    check-cast v4, Lׅ/k10;

    .line 318
    .line 319
    iget-boolean v4, v4, Lׅ/k10;->A:Z

    .line 320
    .line 321
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    const/4 v7, 0x4

    .line 325
    const/4 v13, -0x1

    .line 326
    const-string v8, "ImporterImpl"

    .line 327
    .line 328
    if-nez v0, :cond_f

    .line 329
    .line 330
    if-nez v4, :cond_f

    .line 331
    .line 332
    :cond_e
    const/16 v19, 0x4

    .line 333
    .line 334
    const/16 v27, 0x1

    .line 335
    .line 336
    goto/16 :goto_11

    .line 337
    .line 338
    :cond_f
    new-instance v9, Lׅ/ka1;

    .line 339
    .line 340
    iget-object v6, v6, Lׅ/r10;->B:Landroid/content/Context;

    .line 341
    .line 342
    const/4 v11, 0x6

    .line 343
    invoke-direct {v9, v6, v11}, Lׅ/ka1;-><init>(Landroid/content/Context;I)V

    .line 344
    .line 345
    .line 346
    new-instance v6, Ljava/util/ArrayList;

    .line 347
    .line 348
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 349
    .line 350
    .line 351
    if-eqz v0, :cond_10

    .line 352
    .line 353
    invoke-virtual {v9, v7, v6}, Lׅ/ka1;->О(ILjava/util/ArrayList;)V

    .line 354
    .line 355
    .line 356
    :cond_10
    if-eqz v4, :cond_11

    .line 357
    .line 358
    invoke-virtual {v9, v7, v6}, Lׅ/ka1;->p(ILjava/util/ArrayList;)V

    .line 359
    .line 360
    .line 361
    :cond_11
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    const/4 v0, 0x0

    .line 366
    :goto_7
    if-ge v0, v4, :cond_e

    .line 367
    .line 368
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v9

    .line 372
    add-int/lit8 v18, v0, 0x1

    .line 373
    .line 374
    check-cast v9, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 375
    .line 376
    invoke-virtual {v9}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->X()Z

    .line 377
    .line 378
    .line 379
    move-result v0

    .line 380
    if-eqz v0, :cond_12

    .line 381
    .line 382
    move/from16 v0, v18

    .line 383
    .line 384
    goto :goto_7

    .line 385
    :cond_12
    iget-object v9, v9, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->d:Ljava/lang/String;

    .line 386
    .line 387
    sget-object v0, Lׅ/zu1;->B:Lׅ/zu1;

    .line 388
    .line 389
    invoke-virtual {v0, v9}, Lׅ/ps;->А(Ljava/lang/String;)Lׅ/c20;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    new-instance v11, Lׅ/d20;

    .line 394
    .line 395
    invoke-direct {v11, v0}, Lׅ/d20;-><init>(Lׅ/l20;)V

    .line 396
    .line 397
    .line 398
    :try_start_0
    const-string v0, "SELECT name, type, value FROM prefs  WHERE file=? AND name LIKE ? ESCAPE \'\\\'"

    .line 399
    .line 400
    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v14

    .line 404
    invoke-static {v9}, Lׅ/i2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 408
    const/16 v19, 0x4

    .line 409
    .line 410
    :try_start_1
    new-instance v7, Ljava/lang/StringBuilder;

    .line 411
    .line 412
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    const-string v15, "%"

    .line 419
    .line 420
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v7

    .line 427
    filled-new-array {v14, v7}, [Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v7

    .line 431
    invoke-virtual {v3, v0, v7}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 432
    .line 433
    .line 434
    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 435
    if-eqz v7, :cond_20

    .line 436
    .line 437
    :goto_8
    :try_start_2
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 438
    .line 439
    .line 440
    move-result v0

    .line 441
    if-eqz v0, :cond_20

    .line 442
    .line 443
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v14
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 451
    const/4 v15, 0x2

    .line 452
    const/16 v27, 0x1

    .line 453
    .line 454
    :try_start_3
    invoke-interface {v7, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v10

    .line 458
    if-eqz v0, :cond_13

    .line 459
    .line 460
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 461
    .line 462
    .line 463
    move-result v15

    .line 464
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 465
    .line 466
    .line 467
    move-result v5

    .line 468
    if-gt v15, v5, :cond_14

    .line 469
    .line 470
    :cond_13
    move-object v5, v11

    .line 471
    goto/16 :goto_a

    .line 472
    .line 473
    :cond_14
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 474
    .line 475
    .line 476
    move-result v5

    .line 477
    invoke-virtual {v0, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    if-eqz v14, :cond_16

    .line 482
    .line 483
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 484
    .line 485
    .line 486
    move-result v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 487
    const/16 v15, 0x62

    .line 488
    .line 489
    if-eq v5, v15, :cond_1e

    .line 490
    .line 491
    const/16 v15, 0x66

    .line 492
    .line 493
    if-eq v5, v15, :cond_1c

    .line 494
    .line 495
    const/16 v15, 0x69

    .line 496
    .line 497
    if-eq v5, v15, :cond_1a

    .line 498
    .line 499
    const/16 v15, 0x6c

    .line 500
    .line 501
    if-eq v5, v15, :cond_18

    .line 502
    .line 503
    const/16 v15, 0x73

    .line 504
    .line 505
    if-eq v5, v15, :cond_15

    .line 506
    .line 507
    goto :goto_9

    .line 508
    :cond_15
    :try_start_4
    const-string v5, "s"

    .line 509
    .line 510
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 511
    .line 512
    .line 513
    move-result v5

    .line 514
    if-nez v5, :cond_17

    .line 515
    .line 516
    :cond_16
    :goto_9
    const/4 v10, 0x1

    .line 517
    goto :goto_8

    .line 518
    :cond_17
    invoke-virtual {v11, v0, v10}, Lׅ/d20;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 519
    .line 520
    .line 521
    goto :goto_9

    .line 522
    :catchall_0
    move-exception v0

    .line 523
    move-object v10, v0

    .line 524
    move-object v5, v11

    .line 525
    goto/16 :goto_c

    .line 526
    .line 527
    :cond_18
    const-string v5, "l"

    .line 528
    .line 529
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v5

    .line 533
    if-nez v5, :cond_19

    .line 534
    .line 535
    goto :goto_9

    .line 536
    :cond_19
    const-wide/16 v24, 0x0

    .line 537
    .line 538
    const/16 v26, 0x0

    .line 539
    .line 540
    const/16 v21, 0x0

    .line 541
    .line 542
    const/16 v22, -0x1

    .line 543
    .line 544
    const/16 v23, 0xa

    .line 545
    .line 546
    move-object/from16 v20, v10

    .line 547
    .line 548
    invoke-static/range {v20 .. v26}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 549
    .line 550
    .line 551
    move-result-wide v14

    .line 552
    invoke-virtual {v11, v0, v14, v15}, Lׅ/d20;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 553
    .line 554
    .line 555
    goto :goto_9

    .line 556
    :cond_1a
    move-object v5, v10

    .line 557
    const-string v10, "i"

    .line 558
    .line 559
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 560
    .line 561
    .line 562
    move-result v10

    .line 563
    if-nez v10, :cond_1b

    .line 564
    .line 565
    goto :goto_9

    .line 566
    :cond_1b
    const/16 v10, 0xa

    .line 567
    .line 568
    invoke-static {v5, v12, v13, v10, v12}, Lcom/maxmpz/utils/ParseUtils;->parseInt(Ljava/lang/String;IIII)I

    .line 569
    .line 570
    .line 571
    move-result v5

    .line 572
    invoke-virtual {v11, v0, v5}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 573
    .line 574
    .line 575
    goto :goto_9

    .line 576
    :cond_1c
    move-object v5, v10

    .line 577
    :try_start_5
    const-string v10, "f"

    .line 578
    .line 579
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 580
    .line 581
    .line 582
    move-result v10
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 583
    if-nez v10, :cond_1d

    .line 584
    .line 585
    goto :goto_9

    .line 586
    :cond_1d
    const/4 v10, 0x0

    .line 587
    float-to-double v14, v10

    .line 588
    const/16 v16, 0x0

    .line 589
    .line 590
    move-object/from16 v31, v11

    .line 591
    .line 592
    move-object v11, v5

    .line 593
    move-object/from16 v5, v31

    .line 594
    .line 595
    :try_start_6
    invoke-static/range {v11 .. v16}, Lcom/maxmpz/utils/ParseUtils;->А(Ljava/lang/String;IID[I)D

    .line 596
    .line 597
    .line 598
    move-result-wide v10

    .line 599
    double-to-float v10, v10

    .line 600
    invoke-virtual {v5, v0, v10}, Lׅ/d20;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 601
    .line 602
    .line 603
    :goto_a
    move-object v11, v5

    .line 604
    goto :goto_9

    .line 605
    :catchall_1
    move-exception v0

    .line 606
    :goto_b
    move-object v10, v0

    .line 607
    goto :goto_c

    .line 608
    :catchall_2
    move-exception v0

    .line 609
    move-object v5, v11

    .line 610
    goto :goto_b

    .line 611
    :cond_1e
    move-object v5, v11

    .line 612
    move-object v11, v10

    .line 613
    const-string v10, "b"

    .line 614
    .line 615
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 616
    .line 617
    .line 618
    move-result v10

    .line 619
    if-nez v10, :cond_1f

    .line 620
    .line 621
    goto :goto_a

    .line 622
    :cond_1f
    const-string v10, "1"

    .line 623
    .line 624
    invoke-virtual {v10, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    move-result v10

    .line 628
    invoke-virtual {v5, v0, v10}, Lׅ/d20;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 629
    .line 630
    .line 631
    goto :goto_a

    .line 632
    :catchall_3
    move-exception v0

    .line 633
    move-object v5, v11

    .line 634
    const/16 v27, 0x1

    .line 635
    .line 636
    goto :goto_b

    .line 637
    :cond_20
    move-object v5, v11

    .line 638
    const/16 v27, 0x1

    .line 639
    .line 640
    const/4 v10, 0x0

    .line 641
    goto :goto_d

    .line 642
    :goto_c
    :try_start_7
    throw v10
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 643
    :catchall_4
    move-exception v0

    .line 644
    :try_start_8
    invoke-static {v7, v10}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 645
    .line 646
    .line 647
    throw v0

    .line 648
    :catchall_5
    move-exception v0

    .line 649
    goto :goto_10

    .line 650
    :goto_d
    invoke-static {v7, v10}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 651
    .line 652
    .line 653
    :goto_e
    invoke-virtual {v5}, Lׅ/d20;->apply()V

    .line 654
    .line 655
    .line 656
    move/from16 v0, v18

    .line 657
    .line 658
    const/4 v7, 0x4

    .line 659
    const/4 v10, 0x1

    .line 660
    goto/16 :goto_7

    .line 661
    .line 662
    :catchall_6
    move-exception v0

    .line 663
    move-object v5, v11

    .line 664
    :goto_f
    const/16 v27, 0x1

    .line 665
    .line 666
    goto :goto_10

    .line 667
    :catchall_7
    move-exception v0

    .line 668
    move-object v5, v11

    .line 669
    const/16 v19, 0x4

    .line 670
    .line 671
    goto :goto_f

    .line 672
    :goto_10
    :try_start_9
    invoke-static {v8, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_8

    .line 673
    .line 674
    .line 675
    goto :goto_e

    .line 676
    :catchall_8
    move-exception v0

    .line 677
    invoke-virtual {v5}, Lׅ/d20;->apply()V

    .line 678
    .line 679
    .line 680
    throw v0

    .line 681
    :goto_11
    iget-object v0, v2, Lׅ/s;->x:Ljava/lang/Object;

    .line 682
    .line 683
    check-cast v0, Lׅ/k10;

    .line 684
    .line 685
    iget-boolean v0, v0, Lׅ/k10;->A:Z

    .line 686
    .line 687
    if-eqz v0, :cond_21

    .line 688
    .line 689
    sget-object v0, Lׅ/kq;->Н:Lׅ/kq;

    .line 690
    .line 691
    const/4 v10, 0x0

    .line 692
    const/4 v15, 0x2

    .line 693
    invoke-static {v3, v15, v0, v10}, Lׅ/se0;->Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 694
    .line 695
    .line 696
    :cond_21
    iget-object v0, v2, Lׅ/s;->А:Ljava/lang/Object;

    .line 697
    .line 698
    check-cast v0, Lׅ/k10;

    .line 699
    .line 700
    iget-boolean v0, v0, Lׅ/k10;->A:Z

    .line 701
    .line 702
    iget-object v4, v1, Lׅ/qe0;->x:Landroid/database/sqlite/SQLiteDatabase;

    .line 703
    .line 704
    const-string v5, " FROM "

    .line 705
    .line 706
    const-string v6, "SELECT "

    .line 707
    .line 708
    const-string v7, "VALUES"

    .line 709
    .line 710
    const-string v9, "REPLACE INTO "

    .line 711
    .line 712
    const/4 v14, 0x3

    .line 713
    if-eqz v0, :cond_34

    .line 714
    .line 715
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 716
    .line 717
    .line 718
    move-result v0

    .line 719
    const/16 v15, 0x40b

    .line 720
    .line 721
    if-ge v0, v15, :cond_22

    .line 722
    .line 723
    const/4 v15, 0x1

    .line 724
    :goto_12
    const/4 v10, 0x6

    .line 725
    const-wide/16 v20, 0x0

    .line 726
    .line 727
    goto :goto_13

    .line 728
    :cond_22
    const/4 v15, 0x0

    .line 729
    goto :goto_12

    .line 730
    :goto_13
    new-array v0, v10, [Ljava/lang/CharSequence;

    .line 731
    .line 732
    const-string v10, "REPLACE INTO"

    .line 733
    .line 734
    const/4 v11, 0x0

    .line 735
    aput-object v10, v0, v11

    .line 736
    .line 737
    const-string v10, "eq_presets"

    .line 738
    .line 739
    aput-object v10, v0, v27

    .line 740
    .line 741
    const-string v11, "(_id, preset, _data, name, bind_to_speaker, bind_to_wired, bind_to_bt, bind_to_usb, bind_to_other, "

    .line 742
    .line 743
    const/16 v17, 0x2

    .line 744
    .line 745
    aput-object v11, v0, v17

    .line 746
    .line 747
    const-string v11, "data_blob, parametric, sort)"

    .line 748
    .line 749
    aput-object v11, v0, v14

    .line 750
    .line 751
    aput-object v7, v0, v19

    .line 752
    .line 753
    const-string v11, "(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"

    .line 754
    .line 755
    const/4 v13, 0x5

    .line 756
    aput-object v11, v0, v13

    .line 757
    .line 758
    invoke-static {v0}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    invoke-virtual {v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 763
    .line 764
    .line 765
    move-result-object v11

    .line 766
    const-string v0, "(preset_id, device, device_name, device_address)"

    .line 767
    .line 768
    const-string v13, "(?, ?, ?, ?)"

    .line 769
    .line 770
    const-string v14, "eq_preset_devices"

    .line 771
    .line 772
    filled-new-array {v9, v14, v0, v7, v13}, [Ljava/lang/String;

    .line 773
    .line 774
    .line 775
    move-result-object v0

    .line 776
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 777
    .line 778
    .line 779
    move-result-object v0

    .line 780
    invoke-virtual {v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 781
    .line 782
    .line 783
    move-result-object v13

    .line 784
    const/4 v14, 0x1

    .line 785
    new-array v12, v14, [Ljava/lang/String;

    .line 786
    .line 787
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 788
    .line 789
    .line 790
    :try_start_a
    const-string v0, "_id, preset, _data, name, bind_flags"

    .line 791
    .line 792
    filled-new-array {v6, v0, v5, v10}, [Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v0

    .line 796
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    const/4 v10, 0x0

    .line 801
    invoke-virtual {v3, v0, v10}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 802
    .line 803
    .line 804
    move-result-object v14
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1e

    .line 805
    if-eqz v14, :cond_33

    .line 806
    .line 807
    const/4 v10, 0x0

    .line 808
    :goto_14
    :try_start_b
    invoke-interface {v14}, Landroid/database/Cursor;->moveToNext()Z

    .line 809
    .line 810
    .line 811
    move-result v0

    .line 812
    if-eqz v0, :cond_32

    .line 813
    .line 814
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 815
    .line 816
    .line 817
    move-object/from16 v24, v5

    .line 818
    .line 819
    move-object/from16 v25, v6

    .line 820
    .line 821
    const/4 v1, 0x0

    .line 822
    invoke-interface {v14, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 823
    .line 824
    .line 825
    move-result-wide v5

    .line 826
    const/4 v1, 0x1

    .line 827
    invoke-interface {v14, v1}, Landroid/database/Cursor;->isNull(I)Z

    .line 828
    .line 829
    .line 830
    move-result v0

    .line 831
    if-eqz v0, :cond_23

    .line 832
    .line 833
    const/16 v26, -0x1

    .line 834
    .line 835
    goto :goto_15

    .line 836
    :cond_23
    invoke-interface {v14, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 837
    .line 838
    .line 839
    move-result v0

    .line 840
    move/from16 v26, v0

    .line 841
    .line 842
    :goto_15
    invoke-virtual {v11, v1, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 843
    .line 844
    .line 845
    const/4 v1, 0x2

    .line 846
    invoke-interface {v14, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 847
    .line 848
    .line 849
    move-result-object v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1a

    .line 850
    if-nez v0, :cond_24

    .line 851
    .line 852
    const/4 v1, 0x3

    .line 853
    :try_start_c
    invoke-virtual {v11, v1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    .line 854
    .line 855
    .line 856
    goto :goto_17

    .line 857
    :catchall_9
    move-exception v0

    .line 858
    move-object v1, v0

    .line 859
    move-object v15, v4

    .line 860
    :goto_16
    move-object/from16 v26, v11

    .line 861
    .line 862
    goto/16 :goto_34

    .line 863
    .line 864
    :cond_24
    const/4 v1, 0x3

    .line 865
    :try_start_d
    invoke-virtual {v11, v1, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 866
    .line 867
    .line 868
    :goto_17
    invoke-interface {v14, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1a

    .line 872
    if-nez v0, :cond_25

    .line 873
    .line 874
    const/4 v1, 0x4

    .line 875
    :try_start_e
    invoke-virtual {v11, v1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 876
    .line 877
    .line 878
    goto :goto_18

    .line 879
    :cond_25
    const/4 v1, 0x4

    .line 880
    :try_start_f
    invoke-virtual {v11, v1, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 881
    .line 882
    .line 883
    :goto_18
    invoke-interface {v14, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 884
    .line 885
    .line 886
    move-result v0

    .line 887
    and-int/lit8 v1, v0, 0x1

    .line 888
    .line 889
    const-wide/16 v28, 0x1

    .line 890
    .line 891
    move/from16 v30, v0

    .line 892
    .line 893
    if-eqz v1, :cond_26

    .line 894
    .line 895
    move-wide/from16 v0, v28

    .line 896
    .line 897
    :goto_19
    move/from16 v18, v10

    .line 898
    .line 899
    const/4 v10, 0x5

    .line 900
    goto :goto_1a

    .line 901
    :cond_26
    move-wide/from16 v0, v20

    .line 902
    .line 903
    goto :goto_19

    .line 904
    :goto_1a
    invoke-virtual {v11, v10, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 905
    .line 906
    .line 907
    and-int/lit8 v0, v30, 0x2

    .line 908
    .line 909
    if-eqz v0, :cond_27

    .line 910
    .line 911
    move-wide/from16 v0, v28

    .line 912
    .line 913
    :goto_1b
    const/4 v10, 0x6

    .line 914
    goto :goto_1c

    .line 915
    :cond_27
    move-wide/from16 v0, v20

    .line 916
    .line 917
    goto :goto_1b

    .line 918
    :goto_1c
    invoke-virtual {v11, v10, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 919
    .line 920
    .line 921
    and-int/lit8 v0, v30, 0x4

    .line 922
    .line 923
    if-eqz v0, :cond_28

    .line 924
    .line 925
    move-wide/from16 v0, v28

    .line 926
    .line 927
    goto :goto_1d

    .line 928
    :cond_28
    move-wide/from16 v0, v20

    .line 929
    .line 930
    :goto_1d
    const/4 v10, 0x7

    .line 931
    invoke-virtual {v11, v10, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 932
    .line 933
    .line 934
    and-int/lit8 v0, v30, 0x8

    .line 935
    .line 936
    if-eqz v0, :cond_29

    .line 937
    .line 938
    move-wide/from16 v0, v28

    .line 939
    .line 940
    goto :goto_1e

    .line 941
    :cond_29
    move-wide/from16 v0, v20

    .line 942
    .line 943
    :goto_1e
    const/16 v10, 0x8

    .line 944
    .line 945
    invoke-virtual {v11, v10, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 946
    .line 947
    .line 948
    and-int/lit8 v0, v30, 0x10

    .line 949
    .line 950
    if-eqz v0, :cond_2a

    .line 951
    .line 952
    move-wide/from16 v0, v28

    .line 953
    .line 954
    goto :goto_1f

    .line 955
    :cond_2a
    move-wide/from16 v0, v20

    .line 956
    .line 957
    :goto_1f
    const/16 v10, 0x9

    .line 958
    .line 959
    invoke-virtual {v11, v10, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 960
    .line 961
    .line 962
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v0

    .line 966
    const/4 v1, 0x0

    .line 967
    aput-object v0, v12, v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1a

    .line 968
    .line 969
    :try_start_10
    const-string v0, "SELECT data_blob, parametric, sort FROM eq_presets WHERE _id=?"

    .line 970
    .line 971
    invoke-virtual {v3, v0, v12}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 972
    .line 973
    .line 974
    move-result-object v10
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_10

    .line 975
    if-eqz v10, :cond_2b

    .line 976
    .line 977
    :try_start_11
    invoke-interface {v10}, Landroid/database/Cursor;->moveToFirst()Z

    .line 978
    .line 979
    .line 980
    move-result v0

    .line 981
    if-eqz v0, :cond_2b

    .line 982
    .line 983
    invoke-interface {v10, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 984
    .line 985
    .line 986
    move-result-object v28
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_c

    .line 987
    const/4 v1, 0x1

    .line 988
    :try_start_12
    invoke-interface {v10, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 989
    .line 990
    .line 991
    move-result v29
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    .line 992
    const/4 v1, 0x2

    .line 993
    :try_start_13
    invoke-interface {v10, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 994
    .line 995
    .line 996
    move-result v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_a

    .line 997
    :goto_20
    const/4 v1, 0x0

    .line 998
    goto :goto_23

    .line 999
    :catchall_a
    move-exception v0

    .line 1000
    move-object v1, v0

    .line 1001
    goto :goto_22

    .line 1002
    :catchall_b
    move-exception v0

    .line 1003
    move-object v1, v0

    .line 1004
    :goto_21
    const/16 v29, 0x0

    .line 1005
    .line 1006
    goto :goto_22

    .line 1007
    :catchall_c
    move-exception v0

    .line 1008
    move-object v1, v0

    .line 1009
    const/16 v28, 0x0

    .line 1010
    .line 1011
    goto :goto_21

    .line 1012
    :goto_22
    :try_start_14
    throw v1
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_d

    .line 1013
    :catchall_d
    move-exception v0

    .line 1014
    :try_start_15
    invoke-static {v10, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1015
    .line 1016
    .line 1017
    throw v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_e

    .line 1018
    :catchall_e
    nop

    .line 1019
    const/4 v0, 0x0

    .line 1020
    goto :goto_24

    .line 1021
    :cond_2b
    const/4 v0, 0x0

    .line 1022
    const/16 v28, 0x0

    .line 1023
    .line 1024
    const/16 v29, 0x0

    .line 1025
    .line 1026
    goto :goto_20

    .line 1027
    :goto_23
    :try_start_16
    invoke-static {v10, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_f

    .line 1028
    .line 1029
    .line 1030
    :goto_24
    move-object/from16 v1, v28

    .line 1031
    .line 1032
    move/from16 v10, v29

    .line 1033
    .line 1034
    goto :goto_25

    .line 1035
    :catchall_f
    nop

    .line 1036
    goto :goto_24

    .line 1037
    :catchall_10
    nop

    .line 1038
    const/4 v0, 0x0

    .line 1039
    const/16 v28, 0x0

    .line 1040
    .line 1041
    const/16 v29, 0x0

    .line 1042
    .line 1043
    goto :goto_24

    .line 1044
    :goto_25
    move/from16 v28, v15

    .line 1045
    .line 1046
    if-eqz v15, :cond_2c

    .line 1047
    .line 1048
    const/4 v15, 0x1

    .line 1049
    if-ne v10, v15, :cond_2c

    .line 1050
    .line 1051
    :try_start_17
    invoke-static {v5, v6, v1}, Lׅ/vp0;->G(J[B)Lׅ/ln0;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v1

    .line 1055
    iget-object v1, v1, Lׅ/ln0;->В:[B

    .line 1056
    .line 1057
    :cond_2c
    if-eqz v1, :cond_2d

    .line 1058
    .line 1059
    const/16 v5, 0xa

    .line 1060
    .line 1061
    invoke-virtual {v11, v5, v1}, Landroid/database/sqlite/SQLiteProgram;->bindBlob(I[B)V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_9

    .line 1062
    .line 1063
    .line 1064
    goto :goto_26

    .line 1065
    :cond_2d
    const/16 v5, 0xa

    .line 1066
    .line 1067
    :try_start_18
    invoke-virtual {v11, v5}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_1a

    .line 1068
    .line 1069
    .line 1070
    if-nez v26, :cond_2e

    .line 1071
    .line 1072
    const/4 v1, -0x1

    .line 1073
    goto :goto_27

    .line 1074
    :cond_2e
    :goto_26
    move/from16 v1, v26

    .line 1075
    .line 1076
    :goto_27
    const/16 v6, 0xb

    .line 1077
    .line 1078
    move-object v15, v4

    .line 1079
    int-to-long v4, v10

    .line 1080
    :try_start_19
    invoke-virtual {v11, v6, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1081
    .line 1082
    .line 1083
    const/16 v4, 0xc

    .line 1084
    .line 1085
    int-to-long v5, v0

    .line 1086
    invoke-virtual {v11, v4, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_19

    .line 1087
    .line 1088
    .line 1089
    if-ltz v1, :cond_2f

    .line 1090
    .line 1091
    int-to-long v0, v1

    .line 1092
    const/4 v4, 0x2

    .line 1093
    :try_start_1a
    invoke-virtual {v11, v4, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_11

    .line 1094
    .line 1095
    .line 1096
    goto :goto_28

    .line 1097
    :catchall_11
    move-exception v0

    .line 1098
    move-object v1, v0

    .line 1099
    goto/16 :goto_16

    .line 1100
    .line 1101
    :cond_2f
    const/4 v4, 0x2

    .line 1102
    :try_start_1b
    invoke-virtual {v11, v4}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 1103
    .line 1104
    .line 1105
    :goto_28
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 1106
    .line 1107
    .line 1108
    move-result-wide v0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_19

    .line 1109
    cmp-long v4, v0, v20

    .line 1110
    .line 1111
    if-ltz v4, :cond_31

    .line 1112
    .line 1113
    :try_start_1c
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v0

    .line 1117
    const/4 v1, 0x0

    .line 1118
    aput-object v0, v12, v1

    .line 1119
    .line 1120
    const-string v0, "SELECT preset_id, device, device_name, device_address FROM eq_preset_devices WHERE _id=?"

    .line 1121
    .line 1122
    invoke-virtual {v3, v0, v12}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v4
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_17

    .line 1126
    :goto_29
    :try_start_1d
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 1127
    .line 1128
    .line 1129
    move-result v0

    .line 1130
    if-eqz v0, :cond_30

    .line 1131
    .line 1132
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 1133
    .line 1134
    .line 1135
    move-result-wide v5
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_15

    .line 1136
    move-object/from16 v26, v11

    .line 1137
    .line 1138
    const/4 v1, 0x1

    .line 1139
    :try_start_1e
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 1140
    .line 1141
    .line 1142
    move-result-wide v10

    .line 1143
    const/4 v1, 0x2

    .line 1144
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_14

    .line 1148
    move-object/from16 v29, v12

    .line 1149
    .line 1150
    const/4 v1, 0x3

    .line 1151
    :try_start_1f
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v12

    .line 1155
    const/4 v1, 0x1

    .line 1156
    invoke-virtual {v13, v1, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1157
    .line 1158
    .line 1159
    const/4 v1, 0x2

    .line 1160
    invoke-virtual {v13, v1, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1161
    .line 1162
    .line 1163
    const/4 v1, 0x3

    .line 1164
    invoke-virtual {v13, v1, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_13

    .line 1165
    .line 1166
    .line 1167
    const/4 v1, 0x4

    .line 1168
    :try_start_20
    invoke-virtual {v13, v1, v12}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1169
    .line 1170
    .line 1171
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_12

    .line 1172
    .line 1173
    .line 1174
    move-object/from16 v11, v26

    .line 1175
    .line 1176
    move-object/from16 v12, v29

    .line 1177
    .line 1178
    const/4 v1, 0x0

    .line 1179
    goto :goto_29

    .line 1180
    :catchall_12
    move-exception v0

    .line 1181
    :goto_2a
    move-object v5, v0

    .line 1182
    goto :goto_2d

    .line 1183
    :catchall_13
    move-exception v0

    .line 1184
    :goto_2b
    const/4 v1, 0x4

    .line 1185
    goto :goto_2a

    .line 1186
    :catchall_14
    move-exception v0

    .line 1187
    :goto_2c
    move-object/from16 v29, v12

    .line 1188
    .line 1189
    goto :goto_2b

    .line 1190
    :catchall_15
    move-exception v0

    .line 1191
    move-object/from16 v26, v11

    .line 1192
    .line 1193
    goto :goto_2c

    .line 1194
    :cond_30
    move-object/from16 v26, v11

    .line 1195
    .line 1196
    move-object/from16 v29, v12

    .line 1197
    .line 1198
    const/4 v1, 0x4

    .line 1199
    :try_start_21
    invoke-interface {v4}, Ljava/io/Closeable;->close()V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_18

    .line 1200
    .line 1201
    .line 1202
    goto :goto_2e

    .line 1203
    :goto_2d
    :try_start_22
    throw v5
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_16

    .line 1204
    :catchall_16
    move-exception v0

    .line 1205
    :try_start_23
    invoke-static {v4, v5}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1206
    .line 1207
    .line 1208
    throw v0
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_18

    .line 1209
    :catchall_17
    move-object/from16 v26, v11

    .line 1210
    .line 1211
    move-object/from16 v29, v12

    .line 1212
    .line 1213
    const/4 v1, 0x4

    .line 1214
    :catchall_18
    :goto_2e
    add-int/lit8 v10, v18, 0x1

    .line 1215
    .line 1216
    move-object/from16 v1, p0

    .line 1217
    .line 1218
    move-object v4, v15

    .line 1219
    move-object/from16 v5, v24

    .line 1220
    .line 1221
    move-object/from16 v6, v25

    .line 1222
    .line 1223
    move-object/from16 v11, v26

    .line 1224
    .line 1225
    move/from16 v15, v28

    .line 1226
    .line 1227
    move-object/from16 v12, v29

    .line 1228
    .line 1229
    :goto_2f
    const/16 v19, 0x4

    .line 1230
    .line 1231
    goto/16 :goto_14

    .line 1232
    .line 1233
    :cond_31
    move-object/from16 v1, p0

    .line 1234
    .line 1235
    move-object v4, v15

    .line 1236
    move/from16 v10, v18

    .line 1237
    .line 1238
    move-object/from16 v5, v24

    .line 1239
    .line 1240
    move-object/from16 v6, v25

    .line 1241
    .line 1242
    move/from16 v15, v28

    .line 1243
    .line 1244
    goto :goto_2f

    .line 1245
    :catchall_19
    move-exception v0

    .line 1246
    :goto_30
    move-object/from16 v26, v11

    .line 1247
    .line 1248
    :goto_31
    move-object v1, v0

    .line 1249
    goto :goto_34

    .line 1250
    :catchall_1a
    move-exception v0

    .line 1251
    move-object v15, v4

    .line 1252
    goto :goto_30

    .line 1253
    :cond_32
    move/from16 v18, v10

    .line 1254
    .line 1255
    move/from16 v12, v18

    .line 1256
    .line 1257
    :goto_32
    move-object v15, v4

    .line 1258
    move-object/from16 v24, v5

    .line 1259
    .line 1260
    move-object/from16 v25, v6

    .line 1261
    .line 1262
    move-object/from16 v26, v11

    .line 1263
    .line 1264
    goto :goto_33

    .line 1265
    :cond_33
    const/4 v12, 0x0

    .line 1266
    goto :goto_32

    .line 1267
    :goto_33
    :try_start_24
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_1c

    .line 1268
    .line 1269
    .line 1270
    const/4 v10, 0x0

    .line 1271
    :try_start_25
    invoke-static {v14, v10}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_1b

    .line 1272
    .line 1273
    .line 1274
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1275
    .line 1276
    .line 1277
    invoke-virtual/range {v26 .. v26}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1278
    .line 1279
    .line 1280
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1281
    .line 1282
    .line 1283
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1284
    .line 1285
    const-string v1, "Imported Eq presets="

    .line 1286
    .line 1287
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1288
    .line 1289
    .line 1290
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1291
    .line 1292
    .line 1293
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1294
    .line 1295
    .line 1296
    move-result-object v0

    .line 1297
    invoke-static {v8, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1298
    .line 1299
    .line 1300
    goto :goto_36

    .line 1301
    :catchall_1b
    move-exception v0

    .line 1302
    goto :goto_35

    .line 1303
    :catchall_1c
    move-exception v0

    .line 1304
    goto :goto_31

    .line 1305
    :goto_34
    :try_start_26
    throw v1
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_1d

    .line 1306
    :catchall_1d
    move-exception v0

    .line 1307
    :try_start_27
    invoke-static {v14, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1308
    .line 1309
    .line 1310
    throw v0
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_1b

    .line 1311
    :catchall_1e
    move-exception v0

    .line 1312
    move-object v15, v4

    .line 1313
    move-object/from16 v26, v11

    .line 1314
    .line 1315
    :goto_35
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1316
    .line 1317
    .line 1318
    invoke-virtual/range {v26 .. v26}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1319
    .line 1320
    .line 1321
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1322
    .line 1323
    .line 1324
    throw v0

    .line 1325
    :cond_34
    move-object v15, v4

    .line 1326
    move-object/from16 v24, v5

    .line 1327
    .line 1328
    move-object/from16 v25, v6

    .line 1329
    .line 1330
    const-wide/16 v20, 0x0

    .line 1331
    .line 1332
    :goto_36
    iget-object v0, v2, Lׅ/s;->X:Ljava/lang/Object;

    .line 1333
    .line 1334
    check-cast v0, Lׅ/k10;

    .line 1335
    .line 1336
    iget-boolean v0, v0, Lׅ/k10;->A:Z

    .line 1337
    .line 1338
    if-eqz v0, :cond_3c

    .line 1339
    .line 1340
    const-string v0, "(_id, _data, name)"

    .line 1341
    .line 1342
    const-string v1, "(?, ?, ?)"

    .line 1343
    .line 1344
    const-string v2, "reverb_presets"

    .line 1345
    .line 1346
    filled-new-array {v9, v2, v0, v7, v1}, [Ljava/lang/String;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v0

    .line 1350
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v0

    .line 1354
    invoke-virtual {v15, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v1

    .line 1358
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 1359
    .line 1360
    .line 1361
    :try_start_28
    const-string v0, "_id, _data, name"

    .line 1362
    .line 1363
    move-object/from16 v4, v24

    .line 1364
    .line 1365
    move-object/from16 v5, v25

    .line 1366
    .line 1367
    filled-new-array {v5, v0, v4, v2}, [Ljava/lang/String;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v0

    .line 1371
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v0
    :try_end_28
    .catch Ljava/lang/Exception; {:try_start_28 .. :try_end_28} :catch_2
    .catchall {:try_start_28 .. :try_end_28} :catchall_21

    .line 1375
    const/4 v10, 0x0

    .line 1376
    :try_start_29
    invoke-virtual {v3, v0, v10}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 1377
    .line 1378
    .line 1379
    move-result-object v9
    :try_end_29
    .catch Ljava/lang/Exception; {:try_start_29 .. :try_end_29} :catch_1
    .catchall {:try_start_29 .. :try_end_29} :catchall_20

    .line 1380
    if-eqz v9, :cond_38

    .line 1381
    .line 1382
    const/4 v12, 0x0

    .line 1383
    :cond_35
    :goto_37
    :try_start_2a
    invoke-interface {v9}, Landroid/database/Cursor;->moveToNext()Z

    .line 1384
    .line 1385
    .line 1386
    move-result v0

    .line 1387
    if-eqz v0, :cond_39

    .line 1388
    .line 1389
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 1390
    .line 1391
    .line 1392
    const/4 v2, 0x0

    .line 1393
    invoke-interface {v9, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 1394
    .line 1395
    .line 1396
    move-result-wide v3

    .line 1397
    const/4 v14, 0x1

    .line 1398
    invoke-virtual {v1, v14, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1399
    .line 1400
    .line 1401
    invoke-interface {v9, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v0

    .line 1405
    if-nez v0, :cond_36

    .line 1406
    .line 1407
    const/4 v4, 0x2

    .line 1408
    invoke-virtual {v1, v4}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 1409
    .line 1410
    .line 1411
    goto :goto_38

    .line 1412
    :catchall_1f
    move-exception v0

    .line 1413
    goto :goto_3f

    .line 1414
    :catch_0
    move-exception v0

    .line 1415
    goto :goto_3d

    .line 1416
    :cond_36
    const/4 v4, 0x2

    .line 1417
    invoke-virtual {v1, v4, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1418
    .line 1419
    .line 1420
    :goto_38
    invoke-interface {v9, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1421
    .line 1422
    .line 1423
    move-result-object v0

    .line 1424
    if-nez v0, :cond_37

    .line 1425
    .line 1426
    const/4 v3, 0x3

    .line 1427
    invoke-virtual {v1, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 1428
    .line 1429
    .line 1430
    goto :goto_39

    .line 1431
    :cond_37
    const/4 v3, 0x3

    .line 1432
    invoke-virtual {v1, v3, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1433
    .line 1434
    .line 1435
    :goto_39
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 1436
    .line 1437
    .line 1438
    move-result-wide v5

    .line 1439
    cmp-long v0, v5, v20

    .line 1440
    .line 1441
    if-ltz v0, :cond_35

    .line 1442
    .line 1443
    add-int/lit8 v12, v12, 0x1

    .line 1444
    .line 1445
    goto :goto_37

    .line 1446
    :cond_38
    const/4 v2, 0x0

    .line 1447
    const/4 v12, 0x0

    .line 1448
    :cond_39
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_2a
    .catch Ljava/lang/Exception; {:try_start_2a .. :try_end_2a} :catch_0
    .catchall {:try_start_2a .. :try_end_2a} :catchall_1f

    .line 1449
    .line 1450
    .line 1451
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1452
    .line 1453
    .line 1454
    if-eqz v9, :cond_3a

    .line 1455
    .line 1456
    :goto_3a
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 1457
    .line 1458
    .line 1459
    :cond_3a
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1460
    .line 1461
    .line 1462
    goto :goto_3e

    .line 1463
    :catchall_20
    move-exception v0

    .line 1464
    :goto_3b
    move-object v9, v10

    .line 1465
    goto :goto_3f

    .line 1466
    :catch_1
    move-exception v0

    .line 1467
    const/4 v2, 0x0

    .line 1468
    :goto_3c
    move-object v9, v10

    .line 1469
    const/4 v12, 0x0

    .line 1470
    goto :goto_3d

    .line 1471
    :catchall_21
    move-exception v0

    .line 1472
    const/4 v10, 0x0

    .line 1473
    goto :goto_3b

    .line 1474
    :catch_2
    move-exception v0

    .line 1475
    const/4 v2, 0x0

    .line 1476
    const/4 v10, 0x0

    .line 1477
    goto :goto_3c

    .line 1478
    :goto_3d
    :try_start_2b
    const-string v2, ""

    .line 1479
    .line 1480
    invoke-static {v8, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_1f

    .line 1481
    .line 1482
    .line 1483
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1484
    .line 1485
    .line 1486
    if-eqz v9, :cond_3a

    .line 1487
    .line 1488
    goto :goto_3a

    .line 1489
    :goto_3e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1490
    .line 1491
    const-string v1, "Imported Reverb presets="

    .line 1492
    .line 1493
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1494
    .line 1495
    .line 1496
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1497
    .line 1498
    .line 1499
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v0

    .line 1503
    invoke-static {v8, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1504
    .line 1505
    .line 1506
    goto :goto_40

    .line 1507
    :goto_3f
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1508
    .line 1509
    .line 1510
    if-eqz v9, :cond_3b

    .line 1511
    .line 1512
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 1513
    .line 1514
    .line 1515
    :cond_3b
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1516
    .line 1517
    .line 1518
    throw v0

    .line 1519
    :cond_3c
    :goto_40
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 1520
    .line 1521
    return-object v0
.end method
