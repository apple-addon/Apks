.class public final synthetic Lׅ/gf0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/gf0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/gf0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/gf0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/gf0;->x:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 45

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/gf0;->B:I

    .line 4
    .line 5
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const-string v4, ""

    .line 9
    .line 10
    const/16 v5, 0x8

    .line 11
    .line 12
    const/4 v6, 0x2

    .line 13
    const/4 v7, 0x1

    .line 14
    const/4 v10, 0x4

    .line 15
    iget-object v11, v1, Lׅ/gf0;->x:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v12, v1, Lׅ/gf0;->X:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v13, v1, Lׅ/gf0;->A:Ljava/lang/Object;

    .line 20
    .line 21
    packed-switch v0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    check-cast v13, Lׅ/x40;

    .line 25
    .line 26
    check-cast v12, Lׅ/dy1;

    .line 27
    .line 28
    check-cast v11, Lׅ/rb;

    .line 29
    .line 30
    move-object/from16 v0, p1

    .line 31
    .line 32
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-ge v2, v5, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-gez v2, :cond_1

    .line 46
    .line 47
    :goto_0
    const/4 v9, 0x0

    .line 48
    goto/16 :goto_7

    .line 49
    .line 50
    :cond_1
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    mul-int/lit8 v5, v2, 0x4

    .line 55
    .line 56
    add-int/2addr v5, v10

    .line 57
    const-string v6, " me="

    .line 58
    .line 59
    const-string v10, " needed="

    .line 60
    .line 61
    const-string v14, "parseImpl("

    .line 62
    .line 63
    const-string v15, "StringArrayPref"

    .line 64
    .line 65
    if-ge v3, v5, :cond_2

    .line 66
    .line 67
    iget v2, v13, Lׅ/x40;->X:I

    .line 68
    .line 69
    sub-int/2addr v2, v7

    .line 70
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    const-string v3, ") null remaining="

    .line 75
    .line 76
    invoke-static {v14, v2, v3, v0, v10}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    new-array v3, v2, [Ljava/lang/String;

    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    :goto_1
    if-ge v5, v2, :cond_3

    .line 101
    .line 102
    aput-object v4, v3, v5

    .line 103
    .line 104
    add-int/lit8 v5, v5, 0x1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    sub-int/2addr v2, v7

    .line 108
    if-ltz v2, :cond_a

    .line 109
    .line 110
    const/4 v4, 0x0

    .line 111
    :goto_2
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    const/16 v16, 0x1

    .line 116
    .line 117
    const-string v7, " i="

    .line 118
    .line 119
    if-lez v5, :cond_8

    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    add-int/lit8 v8, v5, 0x4

    .line 126
    .line 127
    if-ge v9, v8, :cond_4

    .line 128
    .line 129
    iget v2, v13, Lׅ/x40;->X:I

    .line 130
    .line 131
    add-int/lit8 v2, v2, -0x1

    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    const-string v3, ") FAIL remaining="

    .line 138
    .line 139
    invoke-static {v14, v2, v3, v0, v10}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-static {v0, v8, v7, v4, v6}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 154
    .line 155
    .line 156
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_4
    iget-object v7, v13, Lׅ/x40;->y:[B

    .line 161
    .line 162
    const/high16 v8, 0x100000

    .line 163
    .line 164
    if-eqz v7, :cond_6

    .line 165
    .line 166
    array-length v9, v7

    .line 167
    if-ge v9, v5, :cond_5

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_5
    :goto_3
    const/4 v9, 0x0

    .line 171
    goto :goto_5

    .line 172
    :cond_6
    :goto_4
    mul-int/lit8 v7, v5, 0x2

    .line 173
    .line 174
    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    new-array v7, v7, [B

    .line 179
    .line 180
    iput-object v7, v13, Lׅ/x40;->y:[B

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :goto_5
    invoke-virtual {v0, v7, v9, v5}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 184
    .line 185
    .line 186
    new-instance v9, Ljava/lang/String;

    .line 187
    .line 188
    if-le v5, v8, :cond_7

    .line 189
    .line 190
    const/high16 v5, 0x100000

    .line 191
    .line 192
    :cond_7
    sget-object v8, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 193
    .line 194
    const/4 v1, 0x0

    .line 195
    invoke-direct {v9, v7, v1, v5, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 196
    .line 197
    .line 198
    aput-object v9, v3, v4

    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_8
    if-gez v5, :cond_9

    .line 202
    .line 203
    iget v1, v13, Lׅ/x40;->X:I

    .line 204
    .line 205
    add-int/lit8 v1, v1, -0x1

    .line 206
    .line 207
    const-string v8, ") FAIL numBytes="

    .line 208
    .line 209
    invoke-static {v14, v1, v8, v5, v7}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-static {v15, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 221
    .line 222
    .line 223
    :cond_9
    :goto_6
    if-eq v4, v2, :cond_a

    .line 224
    .line 225
    add-int/lit8 v4, v4, 0x1

    .line 226
    .line 227
    move-object/from16 v1, p0

    .line 228
    .line 229
    const/4 v7, 0x1

    .line 230
    goto :goto_2

    .line 231
    :cond_a
    move-object v9, v3

    .line 232
    :goto_7
    return-object v9

    .line 233
    :pswitch_0
    const/16 v16, 0x1

    .line 234
    .line 235
    check-cast v13, Ljava/util/regex/Pattern;

    .line 236
    .line 237
    check-cast v12, Ljava/util/regex/Pattern;

    .line 238
    .line 239
    check-cast v11, Ljava/util/ArrayList;

    .line 240
    .line 241
    move-object/from16 v0, p1

    .line 242
    .line 243
    check-cast v0, Ljava/lang/String;

    .line 244
    .line 245
    invoke-virtual {v13, v0, v10}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;I)[Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-virtual {v12, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    array-length v4, v0

    .line 254
    if-lt v4, v10, :cond_12

    .line 255
    .line 256
    const/16 v17, 0x0

    .line 257
    .line 258
    aget-object v4, v0, v17

    .line 259
    .line 260
    aget-object v5, v0, v16

    .line 261
    .line 262
    aget-object v6, v0, v6

    .line 263
    .line 264
    aget-object v0, v0, v3

    .line 265
    .line 266
    if-eqz v4, :cond_10

    .line 267
    .line 268
    const-string v3, "vold"

    .line 269
    .line 270
    invoke-static {v3, v4}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    if-nez v3, :cond_b

    .line 275
    .line 276
    const-string v3, "fuse"

    .line 277
    .line 278
    invoke-static {v3, v4}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 279
    .line 280
    .line 281
    move-result v3

    .line 282
    if-nez v3, :cond_b

    .line 283
    .line 284
    const-string v3, "/"

    .line 285
    .line 286
    invoke-static {v4, v3}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 287
    .line 288
    .line 289
    move-result v3

    .line 290
    if-nez v3, :cond_b

    .line 291
    .line 292
    const-string v3, "passthrough"

    .line 293
    .line 294
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    if-eqz v3, :cond_10

    .line 299
    .line 300
    :cond_b
    if-eqz v5, :cond_10

    .line 301
    .line 302
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 303
    .line 304
    .line 305
    move-result v3

    .line 306
    if-nez v3, :cond_c

    .line 307
    .line 308
    goto :goto_8

    .line 309
    :cond_c
    const-string v3, "tmpfs"

    .line 310
    .line 311
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v3

    .line 315
    if-nez v3, :cond_10

    .line 316
    .line 317
    const-string v3, "vfat"

    .line 318
    .line 319
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v3

    .line 323
    if-nez v3, :cond_e

    .line 324
    .line 325
    const-string v3, "nfs"

    .line 326
    .line 327
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v3

    .line 331
    if-nez v3, :cond_e

    .line 332
    .line 333
    const-string v3, "sdcardfs"

    .line 334
    .line 335
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v3

    .line 339
    if-nez v3, :cond_e

    .line 340
    .line 341
    if-eqz v6, :cond_d

    .line 342
    .line 343
    const-string v3, "ext"

    .line 344
    .line 345
    invoke-static {v6, v3}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 346
    .line 347
    .line 348
    move-result v3

    .line 349
    if-nez v3, :cond_e

    .line 350
    .line 351
    :cond_d
    if-eqz v0, :cond_10

    .line 352
    .line 353
    const-string v3, "rw,"

    .line 354
    .line 355
    invoke-static {v0, v3}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    if-eqz v0, :cond_10

    .line 360
    .line 361
    :cond_e
    if-eqz v6, :cond_f

    .line 362
    .line 363
    const-string v0, "fuse.hwvefs"

    .line 364
    .line 365
    invoke-static {v6, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-nez v0, :cond_10

    .line 370
    .line 371
    :cond_f
    invoke-virtual {v1, v5}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    if-nez v0, :cond_10

    .line 380
    .line 381
    const/4 v0, 0x1

    .line 382
    goto :goto_9

    .line 383
    :cond_10
    :goto_8
    const/4 v0, 0x0

    .line 384
    :goto_9
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 385
    .line 386
    const/16 v3, 0x1d

    .line 387
    .line 388
    if-lt v1, v3, :cond_11

    .line 389
    .line 390
    const-string v1, "/storage/emulated"

    .line 391
    .line 392
    invoke-virtual {v1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    if-eqz v1, :cond_11

    .line 397
    .line 398
    const/4 v7, 0x1

    .line 399
    goto :goto_a

    .line 400
    :cond_11
    const/4 v7, 0x0

    .line 401
    :goto_a
    if-eqz v0, :cond_12

    .line 402
    .line 403
    if-nez v7, :cond_12

    .line 404
    .line 405
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    :cond_12
    return-object v2

    .line 409
    :pswitch_1
    const/16 v16, 0x1

    .line 410
    .line 411
    check-cast v13, Lׅ/hf0;

    .line 412
    .line 413
    move-object/from16 v18, v12

    .line 414
    .line 415
    check-cast v18, Landroid/database/sqlite/SQLiteDatabase;

    .line 416
    .line 417
    check-cast v11, Lׅ/s;

    .line 418
    .line 419
    move-object/from16 v1, p1

    .line 420
    .line 421
    check-cast v1, Landroid/database/sqlite/SQLiteDatabase;

    .line 422
    .line 423
    new-instance v19, Lׅ/x51;

    .line 424
    .line 425
    iget-object v0, v13, Lׅ/d30;->B:Landroid/content/Context;

    .line 426
    .line 427
    iget-object v4, v13, Lׅ/d30;->А:Lׅ/mg1;

    .line 428
    .line 429
    new-instance v21, Lׅ/sl1;

    .line 430
    .line 431
    invoke-direct/range {v21 .. v21}, Lׅ/sl1;-><init>()V

    .line 432
    .line 433
    .line 434
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 435
    .line 436
    .line 437
    move-result-wide v7

    .line 438
    const-wide/16 v14, 0x3e8

    .line 439
    .line 440
    div-long v22, v7, v14

    .line 441
    .line 442
    move-object/from16 v20, v18

    .line 443
    .line 444
    move-object/from16 v18, v19

    .line 445
    .line 446
    move-object/from16 v19, v0

    .line 447
    .line 448
    invoke-direct/range {v18 .. v23}, Lׅ/x51;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;J)V

    .line 449
    .line 450
    .line 451
    move-object/from16 v7, v18

    .line 452
    .line 453
    move-object/from16 v18, v20

    .line 454
    .line 455
    if-eqz v1, :cond_47

    .line 456
    .line 457
    iget-object v0, v11, Lׅ/s;->А:Ljava/lang/Object;

    .line 458
    .line 459
    check-cast v0, Lׅ/w20;

    .line 460
    .line 461
    iget-object v8, v11, Lׅ/s;->Р:Ljava/lang/Object;

    .line 462
    .line 463
    check-cast v8, Lׅ/w20;

    .line 464
    .line 465
    iget-boolean v0, v0, Lׅ/w20;->A:Z

    .line 466
    .line 467
    if-eqz v0, :cond_14

    .line 468
    .line 469
    :try_start_0
    const-string v0, "SELECT preset_id FROM tracks LIMIT 1"

    .line 470
    .line 471
    const/4 v9, 0x0

    .line 472
    invoke-virtual {v1, v0, v9}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    if-eqz v0, :cond_13

    .line 477
    .line 478
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 479
    .line 480
    .line 481
    goto :goto_b

    .line 482
    :catchall_0
    nop

    .line 483
    goto :goto_c

    .line 484
    :cond_13
    :goto_b
    const/16 v25, 0x1

    .line 485
    .line 486
    goto :goto_d

    .line 487
    :cond_14
    :goto_c
    const/16 v25, 0x0

    .line 488
    .line 489
    :goto_d
    iget-object v0, v11, Lׅ/s;->K:Ljava/lang/Object;

    .line 490
    .line 491
    check-cast v0, Lׅ/w20;

    .line 492
    .line 493
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    if-eqz v0, :cond_1a

    .line 498
    .line 499
    iget-boolean v0, v8, Lׅ/w20;->A:Z

    .line 500
    .line 501
    const-string v12, "SELECT _id, name, keep_list_pos, keep_track_pos FROM playlists"

    .line 502
    .line 503
    const/4 v5, 0x0

    .line 504
    invoke-virtual {v1, v12, v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 505
    .line 506
    .line 507
    move-result-object v12

    .line 508
    const/4 v5, 0x0

    .line 509
    if-eqz v12, :cond_18

    .line 510
    .line 511
    :goto_e
    :try_start_1
    invoke-interface {v12}, Landroid/database/Cursor;->moveToNext()Z

    .line 512
    .line 513
    .line 514
    move-result v19

    .line 515
    if-eqz v19, :cond_18

    .line 516
    .line 517
    const/4 v14, 0x0

    .line 518
    const-wide/16 v33, 0x0

    .line 519
    .line 520
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 521
    .line 522
    .line 523
    move-result-wide v21

    .line 524
    const/4 v14, 0x1

    .line 525
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v15

    .line 529
    invoke-interface {v12, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 530
    .line 531
    .line 532
    move-result v14

    .line 533
    invoke-interface {v12, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 534
    .line 535
    .line 536
    move-result v9

    .line 537
    move-object/from16 v35, v11

    .line 538
    .line 539
    iget-wide v10, v7, Lׅ/v51;->A:J

    .line 540
    .line 541
    if-eqz v0, :cond_15

    .line 542
    .line 543
    iget-object v3, v7, Lׅ/x51;->о:Lׅ/vb1;

    .line 544
    .line 545
    invoke-virtual {v3}, Lׅ/vb1;->getValue()Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v3

    .line 549
    check-cast v3, Landroid/database/sqlite/SQLiteStatement;

    .line 550
    .line 551
    :goto_f
    move/from16 v26, v0

    .line 552
    .line 553
    const/4 v6, 0x0

    .line 554
    goto :goto_10

    .line 555
    :cond_15
    iget-object v3, v7, Lׅ/x51;->o:Lׅ/vb1;

    .line 556
    .line 557
    invoke-virtual {v3}, Lׅ/vb1;->getValue()Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v3

    .line 561
    check-cast v3, Landroid/database/sqlite/SQLiteStatement;

    .line 562
    .line 563
    goto :goto_f

    .line 564
    :goto_10
    invoke-virtual {v7, v6, v15}, Lׅ/v51;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    const/4 v6, 0x1

    .line 569
    invoke-virtual {v3, v6, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 570
    .line 571
    .line 572
    const/4 v6, 0x2

    .line 573
    invoke-virtual {v3, v6, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 574
    .line 575
    .line 576
    const/4 v6, 0x3

    .line 577
    invoke-virtual {v3, v6, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 578
    .line 579
    .line 580
    if-eqz v26, :cond_16

    .line 581
    .line 582
    int-to-long v10, v14

    .line 583
    const/4 v6, 0x4

    .line 584
    invoke-virtual {v3, v6, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 585
    .line 586
    .line 587
    int-to-long v9, v9

    .line 588
    const/4 v6, 0x5

    .line 589
    invoke-virtual {v3, v6, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 590
    .line 591
    .line 592
    :cond_16
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 593
    .line 594
    .line 595
    move-result-wide v23

    .line 596
    cmp-long v0, v23, v33

    .line 597
    .line 598
    if-eqz v0, :cond_17

    .line 599
    .line 600
    move-object/from16 v20, v7

    .line 601
    .line 602
    move-object/from16 v19, v18

    .line 603
    .line 604
    move-object/from16 v18, v1

    .line 605
    .line 606
    invoke-static/range {v18 .. v25}, Lׅ/hf0;->х(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Lׅ/x51;JJZ)V

    .line 607
    .line 608
    .line 609
    move-object/from16 v3, v18

    .line 610
    .line 611
    move-object/from16 v1, v19

    .line 612
    .line 613
    move-object/from16 v19, v20

    .line 614
    .line 615
    move/from16 v0, v25

    .line 616
    .line 617
    move/from16 v25, v0

    .line 618
    .line 619
    move-object/from16 v18, v1

    .line 620
    .line 621
    move-object v1, v3

    .line 622
    move-object/from16 v7, v19

    .line 623
    .line 624
    move/from16 v0, v26

    .line 625
    .line 626
    move-object/from16 v11, v35

    .line 627
    .line 628
    const/4 v3, 0x3

    .line 629
    const/4 v5, 0x1

    .line 630
    :goto_11
    const/4 v6, 0x2

    .line 631
    const/4 v10, 0x4

    .line 632
    const/16 v16, 0x1

    .line 633
    .line 634
    goto :goto_e

    .line 635
    :catchall_1
    move-exception v0

    .line 636
    move-object v1, v0

    .line 637
    goto :goto_12

    .line 638
    :cond_17
    move-object v3, v1

    .line 639
    move-object/from16 v19, v7

    .line 640
    .line 641
    move-object/from16 v1, v18

    .line 642
    .line 643
    move/from16 v0, v25

    .line 644
    .line 645
    const-string v6, "ImporterImpl"

    .line 646
    .line 647
    new-instance v7, Ljava/lang/StringBuilder;

    .line 648
    .line 649
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 650
    .line 651
    .line 652
    const-string v9, "FAIL name="

    .line 653
    .line 654
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 655
    .line 656
    .line 657
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 658
    .line 659
    .line 660
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v7

    .line 664
    new-instance v9, Ljava/lang/Exception;

    .line 665
    .line 666
    invoke-direct {v9}, Ljava/lang/Exception;-><init>()V

    .line 667
    .line 668
    .line 669
    invoke-static {v6, v7, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 670
    .line 671
    .line 672
    move/from16 v25, v0

    .line 673
    .line 674
    move-object/from16 v18, v1

    .line 675
    .line 676
    move-object v1, v3

    .line 677
    move-object/from16 v7, v19

    .line 678
    .line 679
    move/from16 v0, v26

    .line 680
    .line 681
    move-object/from16 v11, v35

    .line 682
    .line 683
    const/4 v3, 0x3

    .line 684
    goto :goto_11

    .line 685
    :cond_18
    move-object v3, v1

    .line 686
    move-object/from16 v19, v7

    .line 687
    .line 688
    move-object/from16 v35, v11

    .line 689
    .line 690
    move-object/from16 v1, v18

    .line 691
    .line 692
    move/from16 v0, v25

    .line 693
    .line 694
    const-wide/16 v33, 0x0

    .line 695
    .line 696
    const/4 v6, 0x0

    .line 697
    goto :goto_13

    .line 698
    :goto_12
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 699
    :catchall_2
    move-exception v0

    .line 700
    invoke-static {v12, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 701
    .line 702
    .line 703
    throw v0

    .line 704
    :goto_13
    invoke-static {v12, v6}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 705
    .line 706
    .line 707
    if-eqz v5, :cond_19

    .line 708
    .line 709
    invoke-virtual {v4}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 710
    .line 711
    .line 712
    move-result-object v5

    .line 713
    sget-object v6, Lׅ/ri1;->x:[Ljava/lang/String;

    .line 714
    .line 715
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 716
    .line 717
    .line 718
    move-wide/from16 v5, v33

    .line 719
    .line 720
    invoke-static {v1, v5, v6}, Lׅ/kc0;->Х(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 721
    .line 722
    .line 723
    :cond_19
    move-object/from16 v11, v35

    .line 724
    .line 725
    goto :goto_14

    .line 726
    :cond_1a
    move-object v3, v1

    .line 727
    move-object/from16 v19, v7

    .line 728
    .line 729
    move-object/from16 v1, v18

    .line 730
    .line 731
    move/from16 v0, v25

    .line 732
    .line 733
    :goto_14
    iget-object v5, v11, Lׅ/s;->Н:Ljava/lang/Object;

    .line 734
    .line 735
    check-cast v5, Lׅ/w20;

    .line 736
    .line 737
    invoke-virtual {v5}, Lׅ/w20;->В()Z

    .line 738
    .line 739
    .line 740
    move-result v5

    .line 741
    const/16 v6, 0x3e7

    .line 742
    .line 743
    const/16 v7, 0xa

    .line 744
    .line 745
    const/16 v9, 0x9

    .line 746
    .line 747
    const/4 v10, 0x7

    .line 748
    const/4 v12, 0x6

    .line 749
    const-wide/16 v37, -0x1

    .line 750
    .line 751
    if-eqz v5, :cond_2b

    .line 752
    .line 753
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 754
    .line 755
    .line 756
    move-result v5

    .line 757
    invoke-static {v5, v0}, Lׅ/hf0;->A(IZ)Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v15

    .line 761
    const-string v14, " WHERE export_type=?"

    .line 762
    .line 763
    invoke-static {v15, v14}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v14

    .line 767
    const-string v15, "2"

    .line 768
    .line 769
    filled-new-array {v15}, [Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v15

    .line 773
    invoke-virtual {v3, v14, v15}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 774
    .line 775
    .line 776
    move-result-object v14

    .line 777
    if-eqz v14, :cond_2a

    .line 778
    .line 779
    :try_start_3
    invoke-interface {v14}, Landroid/database/Cursor;->getCount()I

    .line 780
    .line 781
    .line 782
    move-result v15

    .line 783
    if-lez v15, :cond_2a

    .line 784
    .line 785
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 786
    .line 787
    .line 788
    :goto_15
    :try_start_4
    invoke-interface {v14}, Landroid/database/Cursor;->moveToNext()Z

    .line 789
    .line 790
    .line 791
    move-result v15

    .line 792
    if-eqz v15, :cond_29

    .line 793
    .line 794
    const/4 v15, 0x0

    .line 795
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v20

    .line 799
    const/4 v15, 0x1

    .line 800
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 801
    .line 802
    .line 803
    move-result-object v22

    .line 804
    const/4 v15, 0x2

    .line 805
    invoke-interface {v14, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 806
    .line 807
    .line 808
    move-result v21

    .line 809
    if-eqz v21, :cond_1b

    .line 810
    .line 811
    :goto_16
    const/4 v15, 0x3

    .line 812
    goto :goto_17

    .line 813
    :cond_1b
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 814
    .line 815
    .line 816
    goto :goto_16

    .line 817
    :goto_17
    invoke-interface {v14, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 818
    .line 819
    .line 820
    move-result v21

    .line 821
    if-eqz v21, :cond_1c

    .line 822
    .line 823
    :goto_18
    const/4 v15, 0x4

    .line 824
    goto :goto_19

    .line 825
    :cond_1c
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 826
    .line 827
    .line 828
    goto :goto_18

    .line 829
    :goto_19
    invoke-interface {v14, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 830
    .line 831
    .line 832
    move-result v21

    .line 833
    if-eqz v21, :cond_1d

    .line 834
    .line 835
    const/16 v25, -0x1

    .line 836
    .line 837
    :goto_1a
    const/4 v15, 0x5

    .line 838
    goto :goto_1b

    .line 839
    :cond_1d
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 840
    .line 841
    .line 842
    move-result v21

    .line 843
    move/from16 v25, v21

    .line 844
    .line 845
    goto :goto_1a

    .line 846
    :goto_1b
    invoke-interface {v14, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 847
    .line 848
    .line 849
    move-result v21

    .line 850
    if-eqz v21, :cond_1e

    .line 851
    .line 852
    move-wide/from16 v28, v37

    .line 853
    .line 854
    goto :goto_1c

    .line 855
    :cond_1e
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 856
    .line 857
    .line 858
    move-result-wide v23

    .line 859
    move-wide/from16 v28, v23

    .line 860
    .line 861
    :goto_1c
    invoke-interface {v14, v12}, Landroid/database/Cursor;->isNull(I)Z

    .line 862
    .line 863
    .line 864
    move-result v15

    .line 865
    if-eqz v15, :cond_1f

    .line 866
    .line 867
    move-wide/from16 v30, v37

    .line 868
    .line 869
    goto :goto_1d

    .line 870
    :cond_1f
    invoke-interface {v14, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 871
    .line 872
    .line 873
    move-result-wide v23

    .line 874
    move-wide/from16 v30, v23

    .line 875
    .line 876
    :goto_1d
    invoke-interface {v14, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 877
    .line 878
    .line 879
    move-result v15

    .line 880
    if-eqz v15, :cond_20

    .line 881
    .line 882
    move-wide/from16 v39, v37

    .line 883
    .line 884
    :goto_1e
    const/16 v15, 0x8

    .line 885
    .line 886
    goto :goto_1f

    .line 887
    :cond_20
    invoke-interface {v14, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 888
    .line 889
    .line 890
    move-result-wide v23

    .line 891
    move-wide/from16 v39, v23

    .line 892
    .line 893
    goto :goto_1e

    .line 894
    :goto_1f
    invoke-interface {v14, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 895
    .line 896
    .line 897
    move-result v21

    .line 898
    if-eqz v21, :cond_21

    .line 899
    .line 900
    move-wide/from16 v41, v37

    .line 901
    .line 902
    goto :goto_20

    .line 903
    :cond_21
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 904
    .line 905
    .line 906
    move-result-wide v23

    .line 907
    move-wide/from16 v41, v23

    .line 908
    .line 909
    :goto_20
    invoke-interface {v14, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 910
    .line 911
    .line 912
    move-result v15

    .line 913
    if-eqz v15, :cond_22

    .line 914
    .line 915
    const-wide/16 v9, 0x0

    .line 916
    .line 917
    goto :goto_21

    .line 918
    :cond_22
    invoke-interface {v14, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 919
    .line 920
    .line 921
    move-result-wide v23

    .line 922
    move-wide/from16 v9, v23

    .line 923
    .line 924
    :goto_21
    if-lt v5, v6, :cond_24

    .line 925
    .line 926
    invoke-interface {v14, v7}, Landroid/database/Cursor;->isNull(I)Z

    .line 927
    .line 928
    .line 929
    move-result v21

    .line 930
    if-eqz v21, :cond_23

    .line 931
    .line 932
    move-wide/from16 v23, v39

    .line 933
    .line 934
    goto :goto_22

    .line 935
    :cond_23
    invoke-interface {v14, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 936
    .line 937
    .line 938
    move-result-wide v23

    .line 939
    :goto_22
    move-wide/from16 v43, v28

    .line 940
    .line 941
    move-wide/from16 v28, v23

    .line 942
    .line 943
    goto :goto_23

    .line 944
    :cond_24
    move-wide/from16 v43, v28

    .line 945
    .line 946
    move-wide/from16 v28, v39

    .line 947
    .line 948
    :goto_23
    if-eqz v22, :cond_26

    .line 949
    .line 950
    invoke-virtual/range {v22 .. v22}, Ljava/lang/String;->length()I

    .line 951
    .line 952
    .line 953
    move-result v21

    .line 954
    if-nez v21, :cond_25

    .line 955
    .line 956
    goto :goto_24

    .line 957
    :cond_25
    move-object/from16 v21, v22

    .line 958
    .line 959
    goto :goto_25

    .line 960
    :cond_26
    :goto_24
    invoke-static/range {v20 .. v20}, Lׅ/uh;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 961
    .line 962
    .line 963
    move-result-object v21

    .line 964
    invoke-static/range {v21 .. v21}, Lׅ/uh;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 965
    .line 966
    .line 967
    move-result-object v21

    .line 968
    :goto_25
    const/16 v26, 0x1

    .line 969
    .line 970
    const/16 v27, 0x1

    .line 971
    .line 972
    const-wide/16 v23, 0x0

    .line 973
    .line 974
    invoke-virtual/range {v19 .. v27}, Lׅ/v51;->K(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZZ)J

    .line 975
    .line 976
    .line 977
    move-result-wide v20

    .line 978
    const-wide/16 v33, 0x0

    .line 979
    .line 980
    cmp-long v22, v20, v33

    .line 981
    .line 982
    if-eqz v22, :cond_27

    .line 983
    .line 984
    const/16 v32, -0x1

    .line 985
    .line 986
    move-wide/from16 v24, v30

    .line 987
    .line 988
    move-wide/from16 v26, v39

    .line 989
    .line 990
    move-wide/from16 v30, v41

    .line 991
    .line 992
    move-wide/from16 v22, v43

    .line 993
    .line 994
    invoke-virtual/range {v19 .. v32}, Lׅ/x51;->O(JJJJJJI)Z

    .line 995
    .line 996
    .line 997
    move-object/from16 v39, v8

    .line 998
    .line 999
    move-object/from16 v15, v19

    .line 1000
    .line 1001
    move-wide/from16 v7, v20

    .line 1002
    .line 1003
    cmp-long v19, v9, v33

    .line 1004
    .line 1005
    if-eqz v19, :cond_28

    .line 1006
    .line 1007
    invoke-virtual {v15, v7, v8, v9, v10}, Lׅ/x51;->О(JJ)V

    .line 1008
    .line 1009
    .line 1010
    goto :goto_26

    .line 1011
    :cond_27
    move-object/from16 v39, v8

    .line 1012
    .line 1013
    move-object/from16 v15, v19

    .line 1014
    .line 1015
    :cond_28
    :goto_26
    move-object/from16 v19, v15

    .line 1016
    .line 1017
    move-object/from16 v8, v39

    .line 1018
    .line 1019
    const/16 v7, 0xa

    .line 1020
    .line 1021
    const/16 v9, 0x9

    .line 1022
    .line 1023
    const/4 v10, 0x7

    .line 1024
    goto/16 :goto_15

    .line 1025
    .line 1026
    :catchall_3
    move-exception v0

    .line 1027
    goto :goto_28

    .line 1028
    :cond_29
    move-object/from16 v39, v8

    .line 1029
    .line 1030
    move-object/from16 v15, v19

    .line 1031
    .line 1032
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 1033
    .line 1034
    .line 1035
    :try_start_5
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1036
    .line 1037
    .line 1038
    :goto_27
    const/4 v5, 0x0

    .line 1039
    goto :goto_2a

    .line 1040
    :catchall_4
    move-exception v0

    .line 1041
    move-object v1, v0

    .line 1042
    goto :goto_29

    .line 1043
    :goto_28
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1044
    .line 1045
    .line 1046
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 1047
    :cond_2a
    move-object/from16 v39, v8

    .line 1048
    .line 1049
    move-object/from16 v15, v19

    .line 1050
    .line 1051
    goto :goto_27

    .line 1052
    :goto_29
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 1053
    :catchall_5
    move-exception v0

    .line 1054
    invoke-static {v14, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1055
    .line 1056
    .line 1057
    throw v0

    .line 1058
    :goto_2a
    invoke-static {v14, v5}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1059
    .line 1060
    .line 1061
    goto :goto_2b

    .line 1062
    :cond_2b
    move-object/from16 v39, v8

    .line 1063
    .line 1064
    move-object/from16 v15, v19

    .line 1065
    .line 1066
    :goto_2b
    iget-object v5, v11, Lׅ/s;->H:Ljava/lang/Object;

    .line 1067
    .line 1068
    check-cast v5, Lׅ/w20;

    .line 1069
    .line 1070
    invoke-virtual {v5}, Lׅ/w20;->В()Z

    .line 1071
    .line 1072
    .line 1073
    move-result v5

    .line 1074
    if-eqz v5, :cond_39

    .line 1075
    .line 1076
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 1077
    .line 1078
    .line 1079
    move-result v5

    .line 1080
    invoke-static {v5, v0}, Lׅ/hf0;->A(IZ)Ljava/lang/String;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v0

    .line 1084
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1085
    .line 1086
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 1087
    .line 1088
    .line 1089
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1090
    .line 1091
    .line 1092
    const-string v0, " WHERE export_type=3"

    .line 1093
    .line 1094
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1095
    .line 1096
    .line 1097
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v0

    .line 1101
    const/4 v9, 0x0

    .line 1102
    invoke-virtual {v3, v0, v9}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v7

    .line 1106
    if-eqz v7, :cond_39

    .line 1107
    .line 1108
    :goto_2c
    :try_start_7
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 1109
    .line 1110
    .line 1111
    move-result v0

    .line 1112
    if-eqz v0, :cond_38

    .line 1113
    .line 1114
    const/4 v14, 0x0

    .line 1115
    invoke-interface {v7, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v8

    .line 1119
    const/4 v14, 0x1

    .line 1120
    invoke-interface {v7, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1121
    .line 1122
    .line 1123
    const/4 v9, 0x2

    .line 1124
    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 1125
    .line 1126
    .line 1127
    move-result v0

    .line 1128
    if-eqz v0, :cond_2c

    .line 1129
    .line 1130
    const/4 v0, -0x1

    .line 1131
    :goto_2d
    const/4 v9, 0x4

    .line 1132
    goto :goto_2e

    .line 1133
    :cond_2c
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 1134
    .line 1135
    .line 1136
    move-result v0

    .line 1137
    goto :goto_2d

    .line 1138
    :goto_2e
    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 1139
    .line 1140
    .line 1141
    move-result v10

    .line 1142
    if-eqz v10, :cond_2d

    .line 1143
    .line 1144
    const/16 v32, -0x1

    .line 1145
    .line 1146
    :goto_2f
    const/4 v10, 0x5

    .line 1147
    goto :goto_30

    .line 1148
    :cond_2d
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 1149
    .line 1150
    .line 1151
    move-result v10

    .line 1152
    move/from16 v32, v10

    .line 1153
    .line 1154
    goto :goto_2f

    .line 1155
    :goto_30
    invoke-interface {v7, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 1156
    .line 1157
    .line 1158
    move-result v14

    .line 1159
    if-eqz v14, :cond_2e

    .line 1160
    .line 1161
    move-wide/from16 v19, v37

    .line 1162
    .line 1163
    goto :goto_31

    .line 1164
    :cond_2e
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 1165
    .line 1166
    .line 1167
    move-result-wide v19

    .line 1168
    :goto_31
    invoke-interface {v7, v12}, Landroid/database/Cursor;->isNull(I)Z

    .line 1169
    .line 1170
    .line 1171
    move-result v14

    .line 1172
    if-eqz v14, :cond_2f

    .line 1173
    .line 1174
    move-wide/from16 v24, v37

    .line 1175
    .line 1176
    :goto_32
    const/4 v14, 0x7

    .line 1177
    goto :goto_33

    .line 1178
    :cond_2f
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 1179
    .line 1180
    .line 1181
    move-result-wide v23

    .line 1182
    move-wide/from16 v24, v23

    .line 1183
    .line 1184
    goto :goto_32

    .line 1185
    :goto_33
    invoke-interface {v7, v14}, Landroid/database/Cursor;->isNull(I)Z

    .line 1186
    .line 1187
    .line 1188
    move-result v21

    .line 1189
    if-eqz v21, :cond_30

    .line 1190
    .line 1191
    move-wide/from16 v26, v37

    .line 1192
    .line 1193
    :goto_34
    const/16 v9, 0x8

    .line 1194
    .line 1195
    goto :goto_35

    .line 1196
    :cond_30
    invoke-interface {v7, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 1197
    .line 1198
    .line 1199
    move-result-wide v26

    .line 1200
    goto :goto_34

    .line 1201
    :goto_35
    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 1202
    .line 1203
    .line 1204
    move-result v21

    .line 1205
    if-eqz v21, :cond_31

    .line 1206
    .line 1207
    move-wide/from16 v30, v37

    .line 1208
    .line 1209
    :goto_36
    const/16 v9, 0x9

    .line 1210
    .line 1211
    goto :goto_37

    .line 1212
    :cond_31
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 1213
    .line 1214
    .line 1215
    move-result-wide v28

    .line 1216
    move-wide/from16 v30, v28

    .line 1217
    .line 1218
    goto :goto_36

    .line 1219
    :goto_37
    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 1220
    .line 1221
    .line 1222
    move-result v21

    .line 1223
    if-eqz v21, :cond_32

    .line 1224
    .line 1225
    const-wide/16 v9, 0x0

    .line 1226
    .line 1227
    goto :goto_38

    .line 1228
    :cond_32
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 1229
    .line 1230
    .line 1231
    move-result-wide v21

    .line 1232
    move-wide/from16 v9, v21

    .line 1233
    .line 1234
    :goto_38
    if-lt v5, v6, :cond_34

    .line 1235
    .line 1236
    const/16 v6, 0xa

    .line 1237
    .line 1238
    invoke-interface {v7, v6}, Landroid/database/Cursor;->isNull(I)Z

    .line 1239
    .line 1240
    .line 1241
    move-result v21

    .line 1242
    if-eqz v21, :cond_33

    .line 1243
    .line 1244
    move-wide/from16 v21, v26

    .line 1245
    .line 1246
    goto :goto_39

    .line 1247
    :cond_33
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 1248
    .line 1249
    .line 1250
    move-result-wide v21
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_9

    .line 1251
    :goto_39
    move-wide/from16 v28, v21

    .line 1252
    .line 1253
    goto :goto_3b

    .line 1254
    :goto_3a
    move-object v1, v0

    .line 1255
    goto/16 :goto_42

    .line 1256
    .line 1257
    :cond_34
    move-wide/from16 v28, v26

    .line 1258
    .line 1259
    :goto_3b
    const/16 v6, 0x17

    .line 1260
    .line 1261
    if-eq v0, v6, :cond_35

    .line 1262
    .line 1263
    const/4 v6, 0x0

    .line 1264
    :try_start_8
    invoke-virtual {v15, v8, v6}, Lׅ/v51;->H(Ljava/lang/String;[Ljava/lang/String;)J

    .line 1265
    .line 1266
    .line 1267
    move-result-wide v21

    .line 1268
    :goto_3c
    move-object v6, v13

    .line 1269
    move-wide/from16 v12, v21

    .line 1270
    .line 1271
    const-wide/16 v33, 0x0

    .line 1272
    .line 1273
    goto :goto_3e

    .line 1274
    :catchall_6
    move-exception v0

    .line 1275
    move-object v6, v13

    .line 1276
    :goto_3d
    move-object/from16 v19, v15

    .line 1277
    .line 1278
    goto :goto_40

    .line 1279
    :cond_35
    iget-object v0, v15, Lׅ/v51;->H:Lׅ/vb1;

    .line 1280
    .line 1281
    invoke-virtual {v0}, Lׅ/vb1;->getValue()Ljava/lang/Object;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v0

    .line 1285
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 1286
    .line 1287
    const/4 v6, 0x1

    .line 1288
    invoke-virtual {v0, v6, v8}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1289
    .line 1290
    .line 1291
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 1292
    .line 1293
    .line 1294
    move-result-wide v21
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 1295
    goto :goto_3c

    .line 1296
    :goto_3e
    cmp-long v0, v12, v33

    .line 1297
    .line 1298
    if-nez v0, :cond_36

    .line 1299
    .line 1300
    move-object/from16 v19, v15

    .line 1301
    .line 1302
    goto :goto_41

    .line 1303
    :cond_36
    cmp-long v0, v9, v33

    .line 1304
    .line 1305
    if-eqz v0, :cond_37

    .line 1306
    .line 1307
    :try_start_9
    invoke-virtual {v15, v12, v13, v9, v10}, Lׅ/x51;->О(JJ)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 1308
    .line 1309
    .line 1310
    :cond_37
    move-wide/from16 v22, v19

    .line 1311
    .line 1312
    move-wide/from16 v20, v12

    .line 1313
    .line 1314
    move-object/from16 v19, v15

    .line 1315
    .line 1316
    goto :goto_3f

    .line 1317
    :catchall_7
    move-exception v0

    .line 1318
    goto :goto_3d

    .line 1319
    :goto_3f
    :try_start_a
    invoke-virtual/range {v19 .. v32}, Lׅ/x51;->O(JJJJJJI)Z

    .line 1320
    .line 1321
    .line 1322
    move-result v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    .line 1323
    goto :goto_41

    .line 1324
    :catchall_8
    move-exception v0

    .line 1325
    :goto_40
    :try_start_b
    const-string v9, "PlaylistProcessorEx"

    .line 1326
    .line 1327
    invoke-static {v9, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_9

    .line 1328
    .line 1329
    .line 1330
    :goto_41
    move-object v13, v6

    .line 1331
    move-object/from16 v15, v19

    .line 1332
    .line 1333
    const/16 v6, 0x3e7

    .line 1334
    .line 1335
    const/4 v12, 0x6

    .line 1336
    goto/16 :goto_2c

    .line 1337
    .line 1338
    :catchall_9
    move-exception v0

    .line 1339
    goto :goto_3a

    .line 1340
    :cond_38
    move-object v6, v13

    .line 1341
    invoke-interface {v7}, Ljava/io/Closeable;->close()V

    .line 1342
    .line 1343
    .line 1344
    goto :goto_43

    .line 1345
    :goto_42
    :try_start_c
    throw v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_a

    .line 1346
    :catchall_a
    move-exception v0

    .line 1347
    invoke-static {v7, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1348
    .line 1349
    .line 1350
    throw v0

    .line 1351
    :cond_39
    move-object v6, v13

    .line 1352
    :goto_43
    iget-object v0, v11, Lׅ/s;->B:Ljava/lang/Object;

    .line 1353
    .line 1354
    check-cast v0, Lׅ/w20;

    .line 1355
    .line 1356
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 1357
    .line 1358
    .line 1359
    move-result v0

    .line 1360
    if-eqz v0, :cond_40

    .line 1361
    .line 1362
    const/4 v15, 0x3

    .line 1363
    new-array v0, v15, [Ljava/lang/String;

    .line 1364
    .line 1365
    iget-object v5, v6, Lׅ/d30;->B:Landroid/content/Context;

    .line 1366
    .line 1367
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v5

    .line 1371
    const-string v6, "__RestProvider"

    .line 1372
    .line 1373
    invoke-virtual {v5, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1374
    .line 1375
    .line 1376
    move-result-object v5

    .line 1377
    const-string v6, "null cannot be cast to non-null type com.auris.audioplayer.rest.RestProvider"

    .line 1378
    .line 1379
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1380
    .line 1381
    .line 1382
    check-cast v5, Lcom/auris/audioplayer/rest/RestProvider;

    .line 1383
    .line 1384
    new-instance v10, Landroid/os/Bundle;

    .line 1385
    .line 1386
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 1387
    .line 1388
    .line 1389
    const/4 v14, 0x1

    .line 1390
    new-array v8, v14, [J

    .line 1391
    .line 1392
    const/4 v14, 0x0

    .line 1393
    const-wide/16 v33, 0x0

    .line 1394
    .line 1395
    aput-wide v33, v8, v14

    .line 1396
    .line 1397
    const-string v6, "SELECT path, cue_offset_ms, last_pos FROM tracks WHERE export_type=4 ORDER BY _id"

    .line 1398
    .line 1399
    const/4 v9, 0x0

    .line 1400
    invoke-virtual {v3, v6, v9}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 1401
    .line 1402
    .line 1403
    move-result-object v12

    .line 1404
    if-eqz v12, :cond_40

    .line 1405
    .line 1406
    :try_start_d
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_e

    .line 1407
    .line 1408
    .line 1409
    :goto_44
    :try_start_e
    invoke-interface {v12}, Landroid/database/Cursor;->moveToNext()Z

    .line 1410
    .line 1411
    .line 1412
    move-result v6

    .line 1413
    if-eqz v6, :cond_3f

    .line 1414
    .line 1415
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1416
    .line 1417
    .line 1418
    move-result-object v6

    .line 1419
    if-eqz v6, :cond_3b

    .line 1420
    .line 1421
    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1422
    .line 1423
    .line 1424
    move-result v7

    .line 1425
    if-eqz v7, :cond_3a

    .line 1426
    .line 1427
    goto :goto_45

    .line 1428
    :cond_3a
    const/4 v14, 0x1

    .line 1429
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 1430
    .line 1431
    .line 1432
    move-result-wide v18

    .line 1433
    const/4 v15, 0x2

    .line 1434
    invoke-interface {v12, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 1435
    .line 1436
    .line 1437
    move-result v7

    .line 1438
    invoke-static {v6}, Lׅ/uh;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 1439
    .line 1440
    .line 1441
    move-result-object v9

    .line 1442
    invoke-static {v6}, Lׅ/uh;->z(Ljava/lang/String;)Ljava/lang/String;

    .line 1443
    .line 1444
    .line 1445
    move-result-object v6

    .line 1446
    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1447
    .line 1448
    .line 1449
    move-result v11

    .line 1450
    if-nez v11, :cond_3e

    .line 1451
    .line 1452
    if-eqz v6, :cond_3b

    .line 1453
    .line 1454
    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1455
    .line 1456
    .line 1457
    move-result v11

    .line 1458
    if-eqz v11, :cond_3c

    .line 1459
    .line 1460
    :cond_3b
    :goto_45
    move-object/from16 v21, v0

    .line 1461
    .line 1462
    move-object v13, v1

    .line 1463
    goto :goto_46

    .line 1464
    :cond_3c
    if-ltz v7, :cond_3e

    .line 1465
    .line 1466
    const/16 v17, 0x0

    .line 1467
    .line 1468
    aput-object v9, v0, v17

    .line 1469
    .line 1470
    const/16 v16, 0x1

    .line 1471
    .line 1472
    aput-object v6, v0, v16

    .line 1473
    .line 1474
    invoke-static/range {v18 .. v19}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v6

    .line 1478
    const/16 v36, 0x2

    .line 1479
    .line 1480
    aput-object v6, v0, v36

    .line 1481
    .line 1482
    const-string v19, "ImporterImpl"

    .line 1483
    .line 1484
    const-string v20, "SELECT folder_files._id FROM folder_files INNER JOIN folders ON folders._id=folder_id WHERE folder_files.name=? AND folders.short_name=? AND folder_files.offset_ms=?"
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_d

    .line 1485
    .line 1486
    const-wide/16 v22, 0x0

    .line 1487
    .line 1488
    move-object/from16 v21, v0

    .line 1489
    .line 1490
    move-object/from16 v18, v1

    .line 1491
    .line 1492
    :try_start_f
    invoke-static/range {v18 .. v23}, Lׅ/qq0;->p(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 1493
    .line 1494
    .line 1495
    move-result-wide v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_c

    .line 1496
    move-object/from16 v13, v18

    .line 1497
    .line 1498
    const-wide/16 v33, 0x0

    .line 1499
    .line 1500
    cmp-long v6, v0, v33

    .line 1501
    .line 1502
    if-eqz v6, :cond_3d

    .line 1503
    .line 1504
    :try_start_10
    const-string v6, "pos_ms"

    .line 1505
    .line 1506
    invoke-virtual {v10, v6, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 1507
    .line 1508
    .line 1509
    const/16 v17, 0x0

    .line 1510
    .line 1511
    aput-wide v0, v8, v17

    .line 1512
    .line 1513
    new-instance v6, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 1514
    .line 1515
    invoke-virtual {v4}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 1516
    .line 1517
    .line 1518
    move-result-object v0

    .line 1519
    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v7

    .line 1523
    invoke-virtual {v4}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 1524
    .line 1525
    .line 1526
    move-result-object v11

    .line 1527
    const/4 v9, 0x0

    .line 1528
    invoke-direct/range {v6 .. v11}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;Lׅ/tf1;)V

    .line 1529
    .line 1530
    .line 1531
    invoke-virtual {v4}, Lׅ/mg1;->getBookmarks()Lׅ/ef1;

    .line 1532
    .line 1533
    .line 1534
    move-result-object v0

    .line 1535
    invoke-virtual {v4}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 1536
    .line 1537
    .line 1538
    move-result-object v1

    .line 1539
    invoke-virtual {v0, v5, v1, v6}, Lׅ/ef1;->u1(Lcom/auris/audioplayer/rest/RestProvider;Lׅ/mh1;Lcom/auris/audioplayer/rest/library/UriAndIds;)I

    .line 1540
    .line 1541
    .line 1542
    :cond_3d
    :goto_46
    move-object v1, v13

    .line 1543
    move-object/from16 v0, v21

    .line 1544
    .line 1545
    :cond_3e
    const/4 v14, 0x0

    .line 1546
    goto/16 :goto_44

    .line 1547
    .line 1548
    :catchall_b
    move-exception v0

    .line 1549
    goto :goto_47

    .line 1550
    :catchall_c
    move-exception v0

    .line 1551
    move-object/from16 v13, v18

    .line 1552
    .line 1553
    goto :goto_47

    .line 1554
    :catchall_d
    move-exception v0

    .line 1555
    move-object v13, v1

    .line 1556
    goto :goto_47

    .line 1557
    :cond_3f
    move-object v13, v1

    .line 1558
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_b

    .line 1559
    .line 1560
    .line 1561
    :try_start_11
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_e

    .line 1562
    .line 1563
    .line 1564
    invoke-interface {v12}, Ljava/io/Closeable;->close()V

    .line 1565
    .line 1566
    .line 1567
    goto :goto_49

    .line 1568
    :catchall_e
    move-exception v0

    .line 1569
    move-object v1, v0

    .line 1570
    goto :goto_48

    .line 1571
    :goto_47
    :try_start_12
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1572
    .line 1573
    .line 1574
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_e

    .line 1575
    :goto_48
    :try_start_13
    throw v1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_f

    .line 1576
    :catchall_f
    move-exception v0

    .line 1577
    invoke-static {v12, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1578
    .line 1579
    .line 1580
    throw v0

    .line 1581
    :cond_40
    move-object v13, v1

    .line 1582
    :goto_49
    invoke-virtual/range {v39 .. v39}, Lׅ/w20;->В()Z

    .line 1583
    .line 1584
    .line 1585
    move-result v0

    .line 1586
    if-eqz v0, :cond_47

    .line 1587
    .line 1588
    const/4 v15, 0x2

    .line 1589
    new-array v0, v15, [Ljava/lang/String;

    .line 1590
    .line 1591
    const-string v1, "UPDATE folders SET keep_list_pos=?, keep_track_pos=? WHERE _id=?"

    .line 1592
    .line 1593
    invoke-virtual {v13, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 1594
    .line 1595
    .line 1596
    move-result-object v1

    .line 1597
    :try_start_14
    const-string v4, "SELECT "

    .line 1598
    .line 1599
    const-string v5, "name, "

    .line 1600
    .line 1601
    const-string v6, "parent_name, "

    .line 1602
    .line 1603
    const-string v7, "keep_list_pos, "

    .line 1604
    .line 1605
    const-string v8, "keep_track_pos "

    .line 1606
    .line 1607
    const-string v9, "FROM "

    .line 1608
    .line 1609
    const-string v10, "folders"

    .line 1610
    .line 1611
    filled-new-array/range {v4 .. v10}, [Ljava/lang/String;

    .line 1612
    .line 1613
    .line 1614
    move-result-object v4

    .line 1615
    invoke-static {v4}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1616
    .line 1617
    .line 1618
    move-result-object v4

    .line 1619
    const/4 v6, 0x0

    .line 1620
    invoke-virtual {v3, v4, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 1621
    .line 1622
    .line 1623
    move-result-object v3
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_12

    .line 1624
    if-eqz v3, :cond_46

    .line 1625
    .line 1626
    :try_start_15
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_13

    .line 1627
    .line 1628
    .line 1629
    :goto_4a
    :try_start_16
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 1630
    .line 1631
    .line 1632
    move-result v4

    .line 1633
    if-eqz v4, :cond_45

    .line 1634
    .line 1635
    const/4 v14, 0x0

    .line 1636
    invoke-interface {v3, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v4

    .line 1640
    const/4 v14, 0x1

    .line 1641
    invoke-interface {v3, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1642
    .line 1643
    .line 1644
    move-result-object v5

    .line 1645
    if-eqz v4, :cond_42

    .line 1646
    .line 1647
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1648
    .line 1649
    .line 1650
    move-result v6

    .line 1651
    if-eqz v6, :cond_41

    .line 1652
    .line 1653
    goto :goto_4b

    .line 1654
    :cond_41
    if-eqz v5, :cond_42

    .line 1655
    .line 1656
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1657
    .line 1658
    .line 1659
    move-result v6

    .line 1660
    if-eqz v6, :cond_43

    .line 1661
    .line 1662
    :cond_42
    :goto_4b
    move-object/from16 v21, v0

    .line 1663
    .line 1664
    move-object/from16 v18, v13

    .line 1665
    .line 1666
    const/4 v6, 0x3

    .line 1667
    const/4 v14, 0x1

    .line 1668
    const/4 v15, 0x2

    .line 1669
    const/16 v17, 0x0

    .line 1670
    .line 1671
    const-wide/16 v33, 0x0

    .line 1672
    .line 1673
    goto :goto_4c

    .line 1674
    :cond_43
    const/16 v17, 0x0

    .line 1675
    .line 1676
    aput-object v4, v0, v17

    .line 1677
    .line 1678
    const/16 v16, 0x1

    .line 1679
    .line 1680
    aput-object v5, v0, v16

    .line 1681
    .line 1682
    const-string v19, "ImporterImpl"

    .line 1683
    .line 1684
    const-string v20, "SELECT _id FROM folders WHERE name=? AND parent_name=?"
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_11

    .line 1685
    .line 1686
    const-wide/16 v22, 0x0

    .line 1687
    .line 1688
    move-object/from16 v21, v0

    .line 1689
    .line 1690
    move-object/from16 v18, v13

    .line 1691
    .line 1692
    :try_start_17
    invoke-static/range {v18 .. v23}, Lׅ/qq0;->p(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 1693
    .line 1694
    .line 1695
    move-result-wide v4

    .line 1696
    const-wide/16 v33, 0x0

    .line 1697
    .line 1698
    cmp-long v0, v4, v33

    .line 1699
    .line 1700
    if-eqz v0, :cond_44

    .line 1701
    .line 1702
    const/4 v15, 0x2

    .line 1703
    invoke-interface {v3, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 1704
    .line 1705
    .line 1706
    move-result-wide v6

    .line 1707
    const/4 v14, 0x1

    .line 1708
    invoke-virtual {v1, v14, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1709
    .line 1710
    .line 1711
    const/4 v6, 0x3

    .line 1712
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 1713
    .line 1714
    .line 1715
    move-result-wide v7

    .line 1716
    invoke-virtual {v1, v15, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1717
    .line 1718
    .line 1719
    invoke-virtual {v1, v6, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1720
    .line 1721
    .line 1722
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 1723
    .line 1724
    .line 1725
    move-result v0

    .line 1726
    :goto_4c
    move-object/from16 v13, v18

    .line 1727
    .line 1728
    move-object/from16 v0, v21

    .line 1729
    .line 1730
    goto :goto_4a

    .line 1731
    :catchall_10
    move-exception v0

    .line 1732
    goto :goto_4d

    .line 1733
    :cond_44
    const/4 v6, 0x3

    .line 1734
    const/4 v14, 0x1

    .line 1735
    const/4 v15, 0x2

    .line 1736
    goto :goto_4c

    .line 1737
    :catchall_11
    move-exception v0

    .line 1738
    move-object/from16 v18, v13

    .line 1739
    .line 1740
    goto :goto_4d

    .line 1741
    :cond_45
    move-object/from16 v18, v13

    .line 1742
    .line 1743
    invoke-virtual/range {v18 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_10

    .line 1744
    .line 1745
    .line 1746
    :try_start_18
    invoke-virtual/range {v18 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_13

    .line 1747
    .line 1748
    .line 1749
    :try_start_19
    invoke-interface {v3}, Ljava/io/Closeable;->close()V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_12

    .line 1750
    .line 1751
    .line 1752
    :cond_46
    const/4 v6, 0x0

    .line 1753
    goto :goto_4f

    .line 1754
    :catchall_12
    move-exception v0

    .line 1755
    move-object v2, v0

    .line 1756
    goto :goto_50

    .line 1757
    :catchall_13
    move-exception v0

    .line 1758
    move-object v2, v0

    .line 1759
    goto :goto_4e

    .line 1760
    :goto_4d
    :try_start_1a
    invoke-virtual/range {v18 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1761
    .line 1762
    .line 1763
    throw v0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_13

    .line 1764
    :goto_4e
    :try_start_1b
    throw v2
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_14

    .line 1765
    :catchall_14
    move-exception v0

    .line 1766
    :try_start_1c
    invoke-static {v3, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1767
    .line 1768
    .line 1769
    throw v0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_12

    .line 1770
    :goto_4f
    invoke-static {v1, v6}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1771
    .line 1772
    .line 1773
    goto :goto_51

    .line 1774
    :goto_50
    :try_start_1d
    throw v2
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_15

    .line 1775
    :catchall_15
    move-exception v0

    .line 1776
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1777
    .line 1778
    .line 1779
    throw v0

    .line 1780
    :cond_47
    :goto_51
    return-object v2

    .line 1781
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
