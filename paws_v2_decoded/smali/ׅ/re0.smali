.class public final synthetic Lׅ/re0;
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
    iput p4, p0, Lׅ/re0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/re0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/re0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/re0;->x:Ljava/lang/Object;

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
    iget v0, v1, Lׅ/re0;->B:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const-string v3, ""

    .line 7
    .line 8
    const/16 v4, 0x8

    .line 9
    .line 10
    sget-object v5, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 11
    .line 12
    const/4 v6, 0x2

    .line 13
    const/4 v7, 0x1

    .line 14
    const/4 v10, 0x4

    .line 15
    iget-object v11, v1, Lׅ/re0;->x:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v12, v1, Lׅ/re0;->X:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v13, v1, Lׅ/re0;->A:Ljava/lang/Object;

    .line 20
    .line 21
    packed-switch v0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    check-cast v13, Lׅ/l30;

    .line 25
    .line 26
    check-cast v12, Lׅ/xx1;

    .line 27
    .line 28
    check-cast v11, Lׅ/b0;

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
    if-ge v2, v4, :cond_0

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
    move-result v4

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
    if-ge v4, v5, :cond_2

    .line 66
    .line 67
    iget v2, v13, Lׅ/l30;->X:I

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
    invoke-static {v2, v0, v14, v3, v10}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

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
    new-array v4, v2, [Ljava/lang/String;

    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    :goto_1
    if-ge v5, v2, :cond_3

    .line 101
    .line 102
    aput-object v3, v4, v5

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
    const/4 v3, 0x0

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
    iget v2, v13, Lׅ/l30;->X:I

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
    const-string v4, ") FAIL remaining="

    .line 138
    .line 139
    invoke-static {v2, v0, v14, v4, v10}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-static {v0, v8, v7, v3, v6}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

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
    iget-object v7, v13, Lׅ/l30;->y:[B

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
    iput-object v7, v13, Lׅ/l30;->y:[B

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
    aput-object v9, v4, v3

    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_8
    if-gez v5, :cond_9

    .line 202
    .line 203
    iget v1, v13, Lׅ/l30;->X:I

    .line 204
    .line 205
    add-int/lit8 v1, v1, -0x1

    .line 206
    .line 207
    const-string v8, ") FAIL numBytes="

    .line 208
    .line 209
    invoke-static {v1, v5, v14, v8, v7}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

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
    if-eq v3, v2, :cond_a

    .line 224
    .line 225
    add-int/lit8 v3, v3, 0x1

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
    move-object v9, v4

    .line 232
    :goto_7
    return-object v9

    .line 233
    :pswitch_0
    check-cast v13, Lׅ/zp1;

    .line 234
    .line 235
    check-cast v12, Lׅ/x10;

    .line 236
    .line 237
    check-cast v11, Lׅ/m31;

    .line 238
    .line 239
    move-object/from16 v0, p1

    .line 240
    .line 241
    check-cast v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 242
    .line 243
    iget-object v1, v13, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 244
    .line 245
    iget-object v2, v12, Lׅ/x10;->F:Lׅ/zh0;

    .line 246
    .line 247
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 248
    .line 249
    if-nez v2, :cond_b

    .line 250
    .line 251
    const v2, 0x7f080969

    .line 252
    .line 253
    .line 254
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    goto :goto_8

    .line 259
    :cond_b
    iget-object v2, v13, Lׅ/yq1;->O:Lcom/maxmpz/widget/StateBus;

    .line 260
    .line 261
    const v3, 0x7f0d081d

    .line 262
    .line 263
    .line 264
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    if-eqz v11, :cond_c

    .line 269
    .line 270
    if-eqz v2, :cond_c

    .line 271
    .line 272
    iget-object v3, v11, Lׅ/m31;->Н:Lׅ/pz0;

    .line 273
    .line 274
    invoke-static {v3}, Lׅ/mr;->G(Lׅ/pz0;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    if-eqz v2, :cond_c

    .line 283
    .line 284
    const v2, 0x7f080965

    .line 285
    .line 286
    .line 287
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    goto :goto_8

    .line 292
    :cond_c
    iget-object v1, v13, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 293
    .line 294
    invoke-static {v1}, Lׅ/th;->h(Landroid/content/Context;)I

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    invoke-static {v1, v2}, Lׅ/th;->i(Landroid/content/Context;I)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    :goto_8
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 303
    .line 304
    .line 305
    return-object v5

    .line 306
    :pswitch_1
    const/16 v16, 0x1

    .line 307
    .line 308
    check-cast v13, Ljava/util/regex/Pattern;

    .line 309
    .line 310
    check-cast v12, Ljava/util/regex/Pattern;

    .line 311
    .line 312
    check-cast v11, Ljava/util/ArrayList;

    .line 313
    .line 314
    move-object/from16 v0, p1

    .line 315
    .line 316
    check-cast v0, Ljava/lang/String;

    .line 317
    .line 318
    invoke-virtual {v13, v0, v10}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;I)[Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    invoke-virtual {v12, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    array-length v3, v0

    .line 327
    if-lt v3, v10, :cond_14

    .line 328
    .line 329
    const/16 v17, 0x0

    .line 330
    .line 331
    aget-object v3, v0, v17

    .line 332
    .line 333
    aget-object v4, v0, v16

    .line 334
    .line 335
    aget-object v6, v0, v6

    .line 336
    .line 337
    aget-object v0, v0, v2

    .line 338
    .line 339
    if-eqz v3, :cond_12

    .line 340
    .line 341
    const-string v2, "vold"

    .line 342
    .line 343
    invoke-static {v2, v3}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    if-nez v2, :cond_d

    .line 348
    .line 349
    const-string v2, "fuse"

    .line 350
    .line 351
    invoke-static {v2, v3}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    if-nez v2, :cond_d

    .line 356
    .line 357
    const-string v2, "/"

    .line 358
    .line 359
    invoke-static {v3, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 360
    .line 361
    .line 362
    move-result v2

    .line 363
    if-nez v2, :cond_d

    .line 364
    .line 365
    const-string v2, "passthrough"

    .line 366
    .line 367
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    if-eqz v2, :cond_12

    .line 372
    .line 373
    :cond_d
    if-eqz v4, :cond_12

    .line 374
    .line 375
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 376
    .line 377
    .line 378
    move-result v2

    .line 379
    if-nez v2, :cond_e

    .line 380
    .line 381
    goto :goto_9

    .line 382
    :cond_e
    const-string v2, "tmpfs"

    .line 383
    .line 384
    invoke-virtual {v2, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result v2

    .line 388
    if-nez v2, :cond_12

    .line 389
    .line 390
    const-string v2, "vfat"

    .line 391
    .line 392
    invoke-virtual {v2, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    if-nez v2, :cond_10

    .line 397
    .line 398
    const-string v2, "nfs"

    .line 399
    .line 400
    invoke-virtual {v2, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    if-nez v2, :cond_10

    .line 405
    .line 406
    const-string v2, "sdcardfs"

    .line 407
    .line 408
    invoke-virtual {v2, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result v2

    .line 412
    if-nez v2, :cond_10

    .line 413
    .line 414
    if-eqz v6, :cond_f

    .line 415
    .line 416
    const-string v2, "ext"

    .line 417
    .line 418
    invoke-static {v6, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 419
    .line 420
    .line 421
    move-result v2

    .line 422
    if-nez v2, :cond_10

    .line 423
    .line 424
    :cond_f
    if-eqz v0, :cond_12

    .line 425
    .line 426
    const-string v2, "rw,"

    .line 427
    .line 428
    invoke-static {v0, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    if-eqz v0, :cond_12

    .line 433
    .line 434
    :cond_10
    if-eqz v6, :cond_11

    .line 435
    .line 436
    const-string v0, "fuse.hwvefs"

    .line 437
    .line 438
    invoke-static {v6, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 439
    .line 440
    .line 441
    move-result v0

    .line 442
    if-nez v0, :cond_12

    .line 443
    .line 444
    :cond_11
    invoke-virtual {v1, v4}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 449
    .line 450
    .line 451
    move-result v0

    .line 452
    if-nez v0, :cond_12

    .line 453
    .line 454
    const/4 v0, 0x1

    .line 455
    goto :goto_a

    .line 456
    :cond_12
    :goto_9
    const/4 v0, 0x0

    .line 457
    :goto_a
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 458
    .line 459
    const/16 v2, 0x1d

    .line 460
    .line 461
    if-lt v1, v2, :cond_13

    .line 462
    .line 463
    const-string v1, "/storage/emulated"

    .line 464
    .line 465
    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result v1

    .line 469
    if-eqz v1, :cond_13

    .line 470
    .line 471
    const/4 v7, 0x1

    .line 472
    goto :goto_b

    .line 473
    :cond_13
    const/4 v7, 0x0

    .line 474
    :goto_b
    if-eqz v0, :cond_14

    .line 475
    .line 476
    if-nez v7, :cond_14

    .line 477
    .line 478
    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    :cond_14
    return-object v5

    .line 482
    :pswitch_2
    const/16 v16, 0x1

    .line 483
    .line 484
    check-cast v13, Lׅ/se0;

    .line 485
    .line 486
    move-object/from16 v18, v12

    .line 487
    .line 488
    check-cast v18, Landroid/database/sqlite/SQLiteDatabase;

    .line 489
    .line 490
    check-cast v11, Lׅ/s;

    .line 491
    .line 492
    move-object/from16 v1, p1

    .line 493
    .line 494
    check-cast v1, Landroid/database/sqlite/SQLiteDatabase;

    .line 495
    .line 496
    new-instance v19, Lׅ/u41;

    .line 497
    .line 498
    iget-object v0, v13, Lׅ/r10;->B:Landroid/content/Context;

    .line 499
    .line 500
    iget-object v3, v13, Lׅ/r10;->А:Lׅ/bf1;

    .line 501
    .line 502
    new-instance v21, Lׅ/gk1;

    .line 503
    .line 504
    invoke-direct/range {v21 .. v21}, Lׅ/gk1;-><init>()V

    .line 505
    .line 506
    .line 507
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 508
    .line 509
    .line 510
    move-result-wide v7

    .line 511
    const-wide/16 v14, 0x3e8

    .line 512
    .line 513
    div-long v22, v7, v14

    .line 514
    .line 515
    move-object/from16 v20, v18

    .line 516
    .line 517
    move-object/from16 v18, v19

    .line 518
    .line 519
    move-object/from16 v19, v0

    .line 520
    .line 521
    invoke-direct/range {v18 .. v23}, Lׅ/u41;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/gk1;J)V

    .line 522
    .line 523
    .line 524
    move-object/from16 v7, v18

    .line 525
    .line 526
    move-object/from16 v18, v20

    .line 527
    .line 528
    if-eqz v1, :cond_49

    .line 529
    .line 530
    iget-object v0, v11, Lׅ/s;->А:Ljava/lang/Object;

    .line 531
    .line 532
    check-cast v0, Lׅ/k10;

    .line 533
    .line 534
    iget-object v8, v11, Lׅ/s;->Р:Ljava/lang/Object;

    .line 535
    .line 536
    check-cast v8, Lׅ/k10;

    .line 537
    .line 538
    iget-boolean v0, v0, Lׅ/k10;->A:Z

    .line 539
    .line 540
    if-eqz v0, :cond_16

    .line 541
    .line 542
    :try_start_0
    const-string v0, "SELECT preset_id FROM tracks LIMIT 1"

    .line 543
    .line 544
    const/4 v9, 0x0

    .line 545
    invoke-virtual {v1, v0, v9}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    if-eqz v0, :cond_15

    .line 550
    .line 551
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 552
    .line 553
    .line 554
    goto :goto_c

    .line 555
    :catchall_0
    nop

    .line 556
    goto :goto_d

    .line 557
    :cond_15
    :goto_c
    const/16 v25, 0x1

    .line 558
    .line 559
    goto :goto_e

    .line 560
    :cond_16
    :goto_d
    const/16 v25, 0x0

    .line 561
    .line 562
    :goto_e
    iget-object v0, v11, Lׅ/s;->K:Ljava/lang/Object;

    .line 563
    .line 564
    check-cast v0, Lׅ/k10;

    .line 565
    .line 566
    invoke-virtual {v0}, Lׅ/k10;->В()Z

    .line 567
    .line 568
    .line 569
    move-result v0

    .line 570
    if-eqz v0, :cond_1c

    .line 571
    .line 572
    iget-boolean v0, v8, Lׅ/k10;->A:Z

    .line 573
    .line 574
    const-string v12, "SELECT _id, name, keep_list_pos, keep_track_pos FROM playlists"

    .line 575
    .line 576
    const/4 v4, 0x0

    .line 577
    invoke-virtual {v1, v12, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 578
    .line 579
    .line 580
    move-result-object v12

    .line 581
    const/4 v4, 0x0

    .line 582
    if-eqz v12, :cond_1a

    .line 583
    .line 584
    :goto_f
    :try_start_1
    invoke-interface {v12}, Landroid/database/Cursor;->moveToNext()Z

    .line 585
    .line 586
    .line 587
    move-result v19

    .line 588
    if-eqz v19, :cond_1a

    .line 589
    .line 590
    const/4 v14, 0x0

    .line 591
    const-wide/16 v33, 0x0

    .line 592
    .line 593
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 594
    .line 595
    .line 596
    move-result-wide v21

    .line 597
    const/4 v14, 0x1

    .line 598
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v15

    .line 602
    invoke-interface {v12, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 603
    .line 604
    .line 605
    move-result v14

    .line 606
    invoke-interface {v12, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 607
    .line 608
    .line 609
    move-result v9

    .line 610
    move-object/from16 v35, v11

    .line 611
    .line 612
    iget-wide v10, v7, Lׅ/s41;->A:J

    .line 613
    .line 614
    if-eqz v0, :cond_17

    .line 615
    .line 616
    iget-object v2, v7, Lׅ/u41;->о:Lׅ/ka1;

    .line 617
    .line 618
    invoke-virtual {v2}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    move-result-object v2

    .line 622
    check-cast v2, Landroid/database/sqlite/SQLiteStatement;

    .line 623
    .line 624
    :goto_10
    move/from16 v26, v0

    .line 625
    .line 626
    const/4 v6, 0x0

    .line 627
    goto :goto_11

    .line 628
    :cond_17
    iget-object v2, v7, Lׅ/u41;->o:Lׅ/ka1;

    .line 629
    .line 630
    invoke-virtual {v2}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 631
    .line 632
    .line 633
    move-result-object v2

    .line 634
    check-cast v2, Landroid/database/sqlite/SQLiteStatement;

    .line 635
    .line 636
    goto :goto_10

    .line 637
    :goto_11
    invoke-virtual {v7, v6, v15}, Lׅ/s41;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v0

    .line 641
    const/4 v6, 0x1

    .line 642
    invoke-virtual {v2, v6, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 643
    .line 644
    .line 645
    const/4 v6, 0x2

    .line 646
    invoke-virtual {v2, v6, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 647
    .line 648
    .line 649
    const/4 v6, 0x3

    .line 650
    invoke-virtual {v2, v6, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 651
    .line 652
    .line 653
    if-eqz v26, :cond_18

    .line 654
    .line 655
    int-to-long v10, v14

    .line 656
    const/4 v6, 0x4

    .line 657
    invoke-virtual {v2, v6, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 658
    .line 659
    .line 660
    int-to-long v9, v9

    .line 661
    const/4 v6, 0x5

    .line 662
    invoke-virtual {v2, v6, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 663
    .line 664
    .line 665
    :cond_18
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 666
    .line 667
    .line 668
    move-result-wide v23

    .line 669
    cmp-long v0, v23, v33

    .line 670
    .line 671
    if-eqz v0, :cond_19

    .line 672
    .line 673
    move-object/from16 v20, v7

    .line 674
    .line 675
    move-object/from16 v19, v18

    .line 676
    .line 677
    move-object/from16 v18, v1

    .line 678
    .line 679
    invoke-static/range {v18 .. v25}, Lׅ/se0;->х(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Lׅ/u41;JJZ)V

    .line 680
    .line 681
    .line 682
    move-object/from16 v2, v18

    .line 683
    .line 684
    move-object/from16 v1, v19

    .line 685
    .line 686
    move-object/from16 v19, v20

    .line 687
    .line 688
    move/from16 v0, v25

    .line 689
    .line 690
    move/from16 v25, v0

    .line 691
    .line 692
    move-object/from16 v18, v1

    .line 693
    .line 694
    move-object v1, v2

    .line 695
    move-object/from16 v7, v19

    .line 696
    .line 697
    move/from16 v0, v26

    .line 698
    .line 699
    move-object/from16 v11, v35

    .line 700
    .line 701
    const/4 v2, 0x3

    .line 702
    const/4 v4, 0x1

    .line 703
    :goto_12
    const/4 v6, 0x2

    .line 704
    const/4 v10, 0x4

    .line 705
    const/16 v16, 0x1

    .line 706
    .line 707
    goto :goto_f

    .line 708
    :catchall_1
    move-exception v0

    .line 709
    move-object v1, v0

    .line 710
    goto :goto_13

    .line 711
    :cond_19
    move-object v2, v1

    .line 712
    move-object/from16 v19, v7

    .line 713
    .line 714
    move-object/from16 v1, v18

    .line 715
    .line 716
    move/from16 v0, v25

    .line 717
    .line 718
    const-string v6, "ImporterImpl"

    .line 719
    .line 720
    new-instance v7, Ljava/lang/StringBuilder;

    .line 721
    .line 722
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 723
    .line 724
    .line 725
    const-string v9, "FAIL name="

    .line 726
    .line 727
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 728
    .line 729
    .line 730
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 731
    .line 732
    .line 733
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 734
    .line 735
    .line 736
    move-result-object v7

    .line 737
    new-instance v9, Ljava/lang/Exception;

    .line 738
    .line 739
    invoke-direct {v9}, Ljava/lang/Exception;-><init>()V

    .line 740
    .line 741
    .line 742
    invoke-static {v6, v7, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 743
    .line 744
    .line 745
    move/from16 v25, v0

    .line 746
    .line 747
    move-object/from16 v18, v1

    .line 748
    .line 749
    move-object v1, v2

    .line 750
    move-object/from16 v7, v19

    .line 751
    .line 752
    move/from16 v0, v26

    .line 753
    .line 754
    move-object/from16 v11, v35

    .line 755
    .line 756
    const/4 v2, 0x3

    .line 757
    goto :goto_12

    .line 758
    :cond_1a
    move-object v2, v1

    .line 759
    move-object/from16 v19, v7

    .line 760
    .line 761
    move-object/from16 v35, v11

    .line 762
    .line 763
    move-object/from16 v1, v18

    .line 764
    .line 765
    move/from16 v0, v25

    .line 766
    .line 767
    const-wide/16 v33, 0x0

    .line 768
    .line 769
    const/4 v6, 0x0

    .line 770
    goto :goto_14

    .line 771
    :goto_13
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 772
    :catchall_2
    move-exception v0

    .line 773
    invoke-static {v12, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 774
    .line 775
    .line 776
    throw v0

    .line 777
    :goto_14
    invoke-static {v12, v6}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 778
    .line 779
    .line 780
    if-eqz v4, :cond_1b

    .line 781
    .line 782
    invoke-virtual {v3}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 783
    .line 784
    .line 785
    move-result-object v4

    .line 786
    sget-object v6, Lׅ/gh1;->Р:[Ljava/lang/String;

    .line 787
    .line 788
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 789
    .line 790
    .line 791
    move-wide/from16 v6, v33

    .line 792
    .line 793
    invoke-static {v1, v6, v7}, Lׅ/ta0;->Х(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 794
    .line 795
    .line 796
    :cond_1b
    move-object/from16 v11, v35

    .line 797
    .line 798
    goto :goto_15

    .line 799
    :cond_1c
    move-object v2, v1

    .line 800
    move-object/from16 v19, v7

    .line 801
    .line 802
    move-object/from16 v1, v18

    .line 803
    .line 804
    move/from16 v0, v25

    .line 805
    .line 806
    :goto_15
    iget-object v4, v11, Lׅ/s;->Н:Ljava/lang/Object;

    .line 807
    .line 808
    check-cast v4, Lׅ/k10;

    .line 809
    .line 810
    invoke-virtual {v4}, Lׅ/k10;->В()Z

    .line 811
    .line 812
    .line 813
    move-result v4

    .line 814
    const/16 v6, 0x3e7

    .line 815
    .line 816
    const/16 v7, 0xa

    .line 817
    .line 818
    const/16 v9, 0x9

    .line 819
    .line 820
    const/4 v10, 0x7

    .line 821
    const/4 v12, 0x6

    .line 822
    const-wide/16 v37, -0x1

    .line 823
    .line 824
    if-eqz v4, :cond_2d

    .line 825
    .line 826
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 827
    .line 828
    .line 829
    move-result v4

    .line 830
    invoke-static {v4, v0}, Lׅ/se0;->A(IZ)Ljava/lang/String;

    .line 831
    .line 832
    .line 833
    move-result-object v15

    .line 834
    const-string v14, " WHERE export_type=?"

    .line 835
    .line 836
    invoke-static {v15, v14}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 837
    .line 838
    .line 839
    move-result-object v14

    .line 840
    const-string v15, "2"

    .line 841
    .line 842
    filled-new-array {v15}, [Ljava/lang/String;

    .line 843
    .line 844
    .line 845
    move-result-object v15

    .line 846
    invoke-virtual {v2, v14, v15}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 847
    .line 848
    .line 849
    move-result-object v14

    .line 850
    if-eqz v14, :cond_2c

    .line 851
    .line 852
    :try_start_3
    invoke-interface {v14}, Landroid/database/Cursor;->getCount()I

    .line 853
    .line 854
    .line 855
    move-result v15

    .line 856
    if-lez v15, :cond_2c

    .line 857
    .line 858
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 859
    .line 860
    .line 861
    :goto_16
    :try_start_4
    invoke-interface {v14}, Landroid/database/Cursor;->moveToNext()Z

    .line 862
    .line 863
    .line 864
    move-result v15

    .line 865
    if-eqz v15, :cond_2b

    .line 866
    .line 867
    const/4 v15, 0x0

    .line 868
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v20

    .line 872
    const/4 v15, 0x1

    .line 873
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 874
    .line 875
    .line 876
    move-result-object v22

    .line 877
    const/4 v15, 0x2

    .line 878
    invoke-interface {v14, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 879
    .line 880
    .line 881
    move-result v21

    .line 882
    if-eqz v21, :cond_1d

    .line 883
    .line 884
    :goto_17
    const/4 v15, 0x3

    .line 885
    goto :goto_18

    .line 886
    :cond_1d
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 887
    .line 888
    .line 889
    goto :goto_17

    .line 890
    :goto_18
    invoke-interface {v14, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 891
    .line 892
    .line 893
    move-result v21

    .line 894
    if-eqz v21, :cond_1e

    .line 895
    .line 896
    :goto_19
    const/4 v15, 0x4

    .line 897
    goto :goto_1a

    .line 898
    :cond_1e
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 899
    .line 900
    .line 901
    goto :goto_19

    .line 902
    :goto_1a
    invoke-interface {v14, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 903
    .line 904
    .line 905
    move-result v21

    .line 906
    if-eqz v21, :cond_1f

    .line 907
    .line 908
    const/16 v25, -0x1

    .line 909
    .line 910
    :goto_1b
    const/4 v15, 0x5

    .line 911
    goto :goto_1c

    .line 912
    :cond_1f
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 913
    .line 914
    .line 915
    move-result v21

    .line 916
    move/from16 v25, v21

    .line 917
    .line 918
    goto :goto_1b

    .line 919
    :goto_1c
    invoke-interface {v14, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 920
    .line 921
    .line 922
    move-result v21

    .line 923
    if-eqz v21, :cond_20

    .line 924
    .line 925
    move-wide/from16 v28, v37

    .line 926
    .line 927
    goto :goto_1d

    .line 928
    :cond_20
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 929
    .line 930
    .line 931
    move-result-wide v23

    .line 932
    move-wide/from16 v28, v23

    .line 933
    .line 934
    :goto_1d
    invoke-interface {v14, v12}, Landroid/database/Cursor;->isNull(I)Z

    .line 935
    .line 936
    .line 937
    move-result v15

    .line 938
    if-eqz v15, :cond_21

    .line 939
    .line 940
    move-wide/from16 v30, v37

    .line 941
    .line 942
    goto :goto_1e

    .line 943
    :cond_21
    invoke-interface {v14, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 944
    .line 945
    .line 946
    move-result-wide v23

    .line 947
    move-wide/from16 v30, v23

    .line 948
    .line 949
    :goto_1e
    invoke-interface {v14, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 950
    .line 951
    .line 952
    move-result v15

    .line 953
    if-eqz v15, :cond_22

    .line 954
    .line 955
    move-wide/from16 v39, v37

    .line 956
    .line 957
    :goto_1f
    const/16 v15, 0x8

    .line 958
    .line 959
    goto :goto_20

    .line 960
    :cond_22
    invoke-interface {v14, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 961
    .line 962
    .line 963
    move-result-wide v23

    .line 964
    move-wide/from16 v39, v23

    .line 965
    .line 966
    goto :goto_1f

    .line 967
    :goto_20
    invoke-interface {v14, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 968
    .line 969
    .line 970
    move-result v21

    .line 971
    if-eqz v21, :cond_23

    .line 972
    .line 973
    move-wide/from16 v41, v37

    .line 974
    .line 975
    goto :goto_21

    .line 976
    :cond_23
    invoke-interface {v14, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 977
    .line 978
    .line 979
    move-result-wide v23

    .line 980
    move-wide/from16 v41, v23

    .line 981
    .line 982
    :goto_21
    invoke-interface {v14, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 983
    .line 984
    .line 985
    move-result v15

    .line 986
    if-eqz v15, :cond_24

    .line 987
    .line 988
    const-wide/16 v9, 0x0

    .line 989
    .line 990
    goto :goto_22

    .line 991
    :cond_24
    invoke-interface {v14, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 992
    .line 993
    .line 994
    move-result-wide v23

    .line 995
    move-wide/from16 v9, v23

    .line 996
    .line 997
    :goto_22
    if-lt v4, v6, :cond_26

    .line 998
    .line 999
    invoke-interface {v14, v7}, Landroid/database/Cursor;->isNull(I)Z

    .line 1000
    .line 1001
    .line 1002
    move-result v21

    .line 1003
    if-eqz v21, :cond_25

    .line 1004
    .line 1005
    move-wide/from16 v23, v39

    .line 1006
    .line 1007
    goto :goto_23

    .line 1008
    :cond_25
    invoke-interface {v14, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 1009
    .line 1010
    .line 1011
    move-result-wide v23

    .line 1012
    :goto_23
    move-wide/from16 v43, v28

    .line 1013
    .line 1014
    move-wide/from16 v28, v23

    .line 1015
    .line 1016
    goto :goto_24

    .line 1017
    :cond_26
    move-wide/from16 v43, v28

    .line 1018
    .line 1019
    move-wide/from16 v28, v39

    .line 1020
    .line 1021
    :goto_24
    if-eqz v22, :cond_28

    .line 1022
    .line 1023
    invoke-virtual/range {v22 .. v22}, Ljava/lang/String;->length()I

    .line 1024
    .line 1025
    .line 1026
    move-result v21

    .line 1027
    if-nez v21, :cond_27

    .line 1028
    .line 1029
    goto :goto_25

    .line 1030
    :cond_27
    move-object/from16 v21, v22

    .line 1031
    .line 1032
    goto :goto_26

    .line 1033
    :cond_28
    :goto_25
    invoke-static/range {v20 .. v20}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v21

    .line 1037
    invoke-static/range {v21 .. v21}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v21

    .line 1041
    :goto_26
    const/16 v26, 0x1

    .line 1042
    .line 1043
    const/16 v27, 0x1

    .line 1044
    .line 1045
    const-wide/16 v23, 0x0

    .line 1046
    .line 1047
    invoke-virtual/range {v19 .. v27}, Lׅ/s41;->K(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZZ)J

    .line 1048
    .line 1049
    .line 1050
    move-result-wide v20

    .line 1051
    const-wide/16 v33, 0x0

    .line 1052
    .line 1053
    cmp-long v22, v20, v33

    .line 1054
    .line 1055
    if-eqz v22, :cond_29

    .line 1056
    .line 1057
    const/16 v32, -0x1

    .line 1058
    .line 1059
    move-wide/from16 v24, v30

    .line 1060
    .line 1061
    move-wide/from16 v26, v39

    .line 1062
    .line 1063
    move-wide/from16 v30, v41

    .line 1064
    .line 1065
    move-wide/from16 v22, v43

    .line 1066
    .line 1067
    invoke-virtual/range {v19 .. v32}, Lׅ/u41;->O(JJJJJJI)Z

    .line 1068
    .line 1069
    .line 1070
    move-object/from16 v39, v8

    .line 1071
    .line 1072
    move-object/from16 v15, v19

    .line 1073
    .line 1074
    move-wide/from16 v7, v20

    .line 1075
    .line 1076
    cmp-long v19, v9, v33

    .line 1077
    .line 1078
    if-eqz v19, :cond_2a

    .line 1079
    .line 1080
    invoke-virtual {v15, v7, v8, v9, v10}, Lׅ/u41;->О(JJ)V

    .line 1081
    .line 1082
    .line 1083
    goto :goto_27

    .line 1084
    :cond_29
    move-object/from16 v39, v8

    .line 1085
    .line 1086
    move-object/from16 v15, v19

    .line 1087
    .line 1088
    :cond_2a
    :goto_27
    move-object/from16 v19, v15

    .line 1089
    .line 1090
    move-object/from16 v8, v39

    .line 1091
    .line 1092
    const/16 v7, 0xa

    .line 1093
    .line 1094
    const/16 v9, 0x9

    .line 1095
    .line 1096
    const/4 v10, 0x7

    .line 1097
    goto/16 :goto_16

    .line 1098
    .line 1099
    :catchall_3
    move-exception v0

    .line 1100
    goto :goto_29

    .line 1101
    :cond_2b
    move-object/from16 v39, v8

    .line 1102
    .line 1103
    move-object/from16 v15, v19

    .line 1104
    .line 1105
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 1106
    .line 1107
    .line 1108
    :try_start_5
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1109
    .line 1110
    .line 1111
    :goto_28
    const/4 v4, 0x0

    .line 1112
    goto :goto_2b

    .line 1113
    :catchall_4
    move-exception v0

    .line 1114
    move-object v1, v0

    .line 1115
    goto :goto_2a

    .line 1116
    :goto_29
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1117
    .line 1118
    .line 1119
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 1120
    :cond_2c
    move-object/from16 v39, v8

    .line 1121
    .line 1122
    move-object/from16 v15, v19

    .line 1123
    .line 1124
    goto :goto_28

    .line 1125
    :goto_2a
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 1126
    :catchall_5
    move-exception v0

    .line 1127
    invoke-static {v14, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1128
    .line 1129
    .line 1130
    throw v0

    .line 1131
    :goto_2b
    invoke-static {v14, v4}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1132
    .line 1133
    .line 1134
    goto :goto_2c

    .line 1135
    :cond_2d
    move-object/from16 v39, v8

    .line 1136
    .line 1137
    move-object/from16 v15, v19

    .line 1138
    .line 1139
    :goto_2c
    iget-object v4, v11, Lׅ/s;->H:Ljava/lang/Object;

    .line 1140
    .line 1141
    check-cast v4, Lׅ/k10;

    .line 1142
    .line 1143
    invoke-virtual {v4}, Lׅ/k10;->В()Z

    .line 1144
    .line 1145
    .line 1146
    move-result v4

    .line 1147
    if-eqz v4, :cond_3b

    .line 1148
    .line 1149
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 1150
    .line 1151
    .line 1152
    move-result v4

    .line 1153
    invoke-static {v4, v0}, Lׅ/se0;->A(IZ)Ljava/lang/String;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v0

    .line 1157
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1158
    .line 1159
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 1160
    .line 1161
    .line 1162
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1163
    .line 1164
    .line 1165
    const-string v0, " WHERE export_type=3"

    .line 1166
    .line 1167
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1168
    .line 1169
    .line 1170
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v0

    .line 1174
    const/4 v9, 0x0

    .line 1175
    invoke-virtual {v2, v0, v9}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v7

    .line 1179
    if-eqz v7, :cond_3b

    .line 1180
    .line 1181
    :goto_2d
    :try_start_7
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 1182
    .line 1183
    .line 1184
    move-result v0

    .line 1185
    if-eqz v0, :cond_3a

    .line 1186
    .line 1187
    const/4 v14, 0x0

    .line 1188
    invoke-interface {v7, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v8

    .line 1192
    const/4 v14, 0x1

    .line 1193
    invoke-interface {v7, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1194
    .line 1195
    .line 1196
    const/4 v9, 0x2

    .line 1197
    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 1198
    .line 1199
    .line 1200
    move-result v0

    .line 1201
    if-eqz v0, :cond_2e

    .line 1202
    .line 1203
    const/4 v0, -0x1

    .line 1204
    :goto_2e
    const/4 v9, 0x4

    .line 1205
    goto :goto_2f

    .line 1206
    :cond_2e
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 1207
    .line 1208
    .line 1209
    move-result v0

    .line 1210
    goto :goto_2e

    .line 1211
    :goto_2f
    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 1212
    .line 1213
    .line 1214
    move-result v10

    .line 1215
    if-eqz v10, :cond_2f

    .line 1216
    .line 1217
    const/16 v32, -0x1

    .line 1218
    .line 1219
    :goto_30
    const/4 v10, 0x5

    .line 1220
    goto :goto_31

    .line 1221
    :cond_2f
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 1222
    .line 1223
    .line 1224
    move-result v10

    .line 1225
    move/from16 v32, v10

    .line 1226
    .line 1227
    goto :goto_30

    .line 1228
    :goto_31
    invoke-interface {v7, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 1229
    .line 1230
    .line 1231
    move-result v14

    .line 1232
    if-eqz v14, :cond_30

    .line 1233
    .line 1234
    move-wide/from16 v19, v37

    .line 1235
    .line 1236
    goto :goto_32

    .line 1237
    :cond_30
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 1238
    .line 1239
    .line 1240
    move-result-wide v19

    .line 1241
    :goto_32
    invoke-interface {v7, v12}, Landroid/database/Cursor;->isNull(I)Z

    .line 1242
    .line 1243
    .line 1244
    move-result v14

    .line 1245
    if-eqz v14, :cond_31

    .line 1246
    .line 1247
    move-wide/from16 v24, v37

    .line 1248
    .line 1249
    :goto_33
    const/4 v14, 0x7

    .line 1250
    goto :goto_34

    .line 1251
    :cond_31
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 1252
    .line 1253
    .line 1254
    move-result-wide v23

    .line 1255
    move-wide/from16 v24, v23

    .line 1256
    .line 1257
    goto :goto_33

    .line 1258
    :goto_34
    invoke-interface {v7, v14}, Landroid/database/Cursor;->isNull(I)Z

    .line 1259
    .line 1260
    .line 1261
    move-result v21

    .line 1262
    if-eqz v21, :cond_32

    .line 1263
    .line 1264
    move-wide/from16 v26, v37

    .line 1265
    .line 1266
    :goto_35
    const/16 v9, 0x8

    .line 1267
    .line 1268
    goto :goto_36

    .line 1269
    :cond_32
    invoke-interface {v7, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 1270
    .line 1271
    .line 1272
    move-result-wide v26

    .line 1273
    goto :goto_35

    .line 1274
    :goto_36
    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 1275
    .line 1276
    .line 1277
    move-result v21

    .line 1278
    if-eqz v21, :cond_33

    .line 1279
    .line 1280
    move-wide/from16 v30, v37

    .line 1281
    .line 1282
    :goto_37
    const/16 v9, 0x9

    .line 1283
    .line 1284
    goto :goto_38

    .line 1285
    :cond_33
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 1286
    .line 1287
    .line 1288
    move-result-wide v28

    .line 1289
    move-wide/from16 v30, v28

    .line 1290
    .line 1291
    goto :goto_37

    .line 1292
    :goto_38
    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 1293
    .line 1294
    .line 1295
    move-result v21

    .line 1296
    if-eqz v21, :cond_34

    .line 1297
    .line 1298
    const-wide/16 v9, 0x0

    .line 1299
    .line 1300
    goto :goto_39

    .line 1301
    :cond_34
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 1302
    .line 1303
    .line 1304
    move-result-wide v21

    .line 1305
    move-wide/from16 v9, v21

    .line 1306
    .line 1307
    :goto_39
    if-lt v4, v6, :cond_36

    .line 1308
    .line 1309
    const/16 v6, 0xa

    .line 1310
    .line 1311
    invoke-interface {v7, v6}, Landroid/database/Cursor;->isNull(I)Z

    .line 1312
    .line 1313
    .line 1314
    move-result v21

    .line 1315
    if-eqz v21, :cond_35

    .line 1316
    .line 1317
    move-wide/from16 v21, v26

    .line 1318
    .line 1319
    goto :goto_3a

    .line 1320
    :cond_35
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 1321
    .line 1322
    .line 1323
    move-result-wide v21
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_9

    .line 1324
    :goto_3a
    move-wide/from16 v28, v21

    .line 1325
    .line 1326
    goto :goto_3c

    .line 1327
    :goto_3b
    move-object v1, v0

    .line 1328
    goto/16 :goto_43

    .line 1329
    .line 1330
    :cond_36
    move-wide/from16 v28, v26

    .line 1331
    .line 1332
    :goto_3c
    const/16 v6, 0x17

    .line 1333
    .line 1334
    if-eq v0, v6, :cond_37

    .line 1335
    .line 1336
    const/4 v6, 0x0

    .line 1337
    :try_start_8
    invoke-virtual {v15, v8, v6}, Lׅ/s41;->H(Ljava/lang/String;[Ljava/lang/String;)J

    .line 1338
    .line 1339
    .line 1340
    move-result-wide v21

    .line 1341
    :goto_3d
    move-object v6, v13

    .line 1342
    move-wide/from16 v12, v21

    .line 1343
    .line 1344
    const-wide/16 v33, 0x0

    .line 1345
    .line 1346
    goto :goto_3f

    .line 1347
    :catchall_6
    move-exception v0

    .line 1348
    move-object v6, v13

    .line 1349
    :goto_3e
    move-object/from16 v19, v15

    .line 1350
    .line 1351
    goto :goto_41

    .line 1352
    :cond_37
    iget-object v0, v15, Lׅ/s41;->H:Lׅ/ka1;

    .line 1353
    .line 1354
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v0

    .line 1358
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 1359
    .line 1360
    const/4 v6, 0x1

    .line 1361
    invoke-virtual {v0, v6, v8}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1362
    .line 1363
    .line 1364
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 1365
    .line 1366
    .line 1367
    move-result-wide v21
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 1368
    goto :goto_3d

    .line 1369
    :goto_3f
    cmp-long v0, v12, v33

    .line 1370
    .line 1371
    if-nez v0, :cond_38

    .line 1372
    .line 1373
    move-object/from16 v19, v15

    .line 1374
    .line 1375
    goto :goto_42

    .line 1376
    :cond_38
    cmp-long v0, v9, v33

    .line 1377
    .line 1378
    if-eqz v0, :cond_39

    .line 1379
    .line 1380
    :try_start_9
    invoke-virtual {v15, v12, v13, v9, v10}, Lׅ/u41;->О(JJ)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 1381
    .line 1382
    .line 1383
    :cond_39
    move-wide/from16 v22, v19

    .line 1384
    .line 1385
    move-wide/from16 v20, v12

    .line 1386
    .line 1387
    move-object/from16 v19, v15

    .line 1388
    .line 1389
    goto :goto_40

    .line 1390
    :catchall_7
    move-exception v0

    .line 1391
    goto :goto_3e

    .line 1392
    :goto_40
    :try_start_a
    invoke-virtual/range {v19 .. v32}, Lׅ/u41;->O(JJJJJJI)Z

    .line 1393
    .line 1394
    .line 1395
    move-result v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    .line 1396
    goto :goto_42

    .line 1397
    :catchall_8
    move-exception v0

    .line 1398
    :goto_41
    :try_start_b
    const-string v9, "PlaylistProcessorEx"

    .line 1399
    .line 1400
    invoke-static {v9, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_9

    .line 1401
    .line 1402
    .line 1403
    :goto_42
    move-object v13, v6

    .line 1404
    move-object/from16 v15, v19

    .line 1405
    .line 1406
    const/16 v6, 0x3e7

    .line 1407
    .line 1408
    const/4 v12, 0x6

    .line 1409
    goto/16 :goto_2d

    .line 1410
    .line 1411
    :catchall_9
    move-exception v0

    .line 1412
    goto :goto_3b

    .line 1413
    :cond_3a
    move-object v6, v13

    .line 1414
    invoke-interface {v7}, Ljava/io/Closeable;->close()V

    .line 1415
    .line 1416
    .line 1417
    goto :goto_44

    .line 1418
    :goto_43
    :try_start_c
    throw v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_a

    .line 1419
    :catchall_a
    move-exception v0

    .line 1420
    invoke-static {v7, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1421
    .line 1422
    .line 1423
    throw v0

    .line 1424
    :cond_3b
    move-object v6, v13

    .line 1425
    :goto_44
    iget-object v0, v11, Lׅ/s;->B:Ljava/lang/Object;

    .line 1426
    .line 1427
    check-cast v0, Lׅ/k10;

    .line 1428
    .line 1429
    invoke-virtual {v0}, Lׅ/k10;->В()Z

    .line 1430
    .line 1431
    .line 1432
    move-result v0

    .line 1433
    if-eqz v0, :cond_42

    .line 1434
    .line 1435
    const/4 v15, 0x3

    .line 1436
    new-array v0, v15, [Ljava/lang/String;

    .line 1437
    .line 1438
    iget-object v4, v6, Lׅ/r10;->B:Landroid/content/Context;

    .line 1439
    .line 1440
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1441
    .line 1442
    .line 1443
    move-result-object v4

    .line 1444
    const-string v6, "__RestProvider"

    .line 1445
    .line 1446
    invoke-virtual {v4, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v4

    .line 1450
    const-string v6, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.RestProvider"

    .line 1451
    .line 1452
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1453
    .line 1454
    .line 1455
    check-cast v4, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 1456
    .line 1457
    new-instance v10, Landroid/os/Bundle;

    .line 1458
    .line 1459
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 1460
    .line 1461
    .line 1462
    const/4 v14, 0x1

    .line 1463
    new-array v8, v14, [J

    .line 1464
    .line 1465
    const/4 v14, 0x0

    .line 1466
    const-wide/16 v33, 0x0

    .line 1467
    .line 1468
    aput-wide v33, v8, v14

    .line 1469
    .line 1470
    const-string v6, "SELECT path, cue_offset_ms, last_pos FROM tracks WHERE export_type=4 ORDER BY _id"

    .line 1471
    .line 1472
    const/4 v9, 0x0

    .line 1473
    invoke-virtual {v2, v6, v9}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 1474
    .line 1475
    .line 1476
    move-result-object v12

    .line 1477
    if-eqz v12, :cond_42

    .line 1478
    .line 1479
    :try_start_d
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_e

    .line 1480
    .line 1481
    .line 1482
    :goto_45
    :try_start_e
    invoke-interface {v12}, Landroid/database/Cursor;->moveToNext()Z

    .line 1483
    .line 1484
    .line 1485
    move-result v6

    .line 1486
    if-eqz v6, :cond_41

    .line 1487
    .line 1488
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1489
    .line 1490
    .line 1491
    move-result-object v6

    .line 1492
    if-eqz v6, :cond_3d

    .line 1493
    .line 1494
    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1495
    .line 1496
    .line 1497
    move-result v7

    .line 1498
    if-eqz v7, :cond_3c

    .line 1499
    .line 1500
    goto :goto_46

    .line 1501
    :cond_3c
    const/4 v14, 0x1

    .line 1502
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 1503
    .line 1504
    .line 1505
    move-result-wide v18

    .line 1506
    const/4 v15, 0x2

    .line 1507
    invoke-interface {v12, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 1508
    .line 1509
    .line 1510
    move-result v7

    .line 1511
    invoke-static {v6}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v9

    .line 1515
    invoke-static {v6}, Lׅ/vp0;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1516
    .line 1517
    .line 1518
    move-result-object v6

    .line 1519
    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1520
    .line 1521
    .line 1522
    move-result v11

    .line 1523
    if-nez v11, :cond_40

    .line 1524
    .line 1525
    if-eqz v6, :cond_3d

    .line 1526
    .line 1527
    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1528
    .line 1529
    .line 1530
    move-result v11

    .line 1531
    if-eqz v11, :cond_3e

    .line 1532
    .line 1533
    :cond_3d
    :goto_46
    move-object/from16 v21, v0

    .line 1534
    .line 1535
    move-object v13, v1

    .line 1536
    goto :goto_47

    .line 1537
    :cond_3e
    if-ltz v7, :cond_40

    .line 1538
    .line 1539
    const/16 v17, 0x0

    .line 1540
    .line 1541
    aput-object v9, v0, v17

    .line 1542
    .line 1543
    const/16 v16, 0x1

    .line 1544
    .line 1545
    aput-object v6, v0, v16

    .line 1546
    .line 1547
    invoke-static/range {v18 .. v19}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 1548
    .line 1549
    .line 1550
    move-result-object v6

    .line 1551
    const/16 v36, 0x2

    .line 1552
    .line 1553
    aput-object v6, v0, v36

    .line 1554
    .line 1555
    const-string v19, "ImporterImpl"

    .line 1556
    .line 1557
    const-string v20, "SELECT folder_files._id FROM folder_files INNER JOIN folders ON folders._id=folder_id WHERE folder_files.name=? AND folders.short_name=? AND folder_files.offset_ms=?"
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_d

    .line 1558
    .line 1559
    const-wide/16 v22, 0x0

    .line 1560
    .line 1561
    move-object/from16 v21, v0

    .line 1562
    .line 1563
    move-object/from16 v18, v1

    .line 1564
    .line 1565
    :try_start_f
    invoke-static/range {v18 .. v23}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 1566
    .line 1567
    .line 1568
    move-result-wide v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_c

    .line 1569
    move-object/from16 v13, v18

    .line 1570
    .line 1571
    const-wide/16 v33, 0x0

    .line 1572
    .line 1573
    cmp-long v6, v0, v33

    .line 1574
    .line 1575
    if-eqz v6, :cond_3f

    .line 1576
    .line 1577
    :try_start_10
    const-string v6, "pos_ms"

    .line 1578
    .line 1579
    invoke-virtual {v10, v6, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 1580
    .line 1581
    .line 1582
    const/16 v17, 0x0

    .line 1583
    .line 1584
    aput-wide v0, v8, v17

    .line 1585
    .line 1586
    new-instance v6, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 1587
    .line 1588
    invoke-virtual {v3}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 1589
    .line 1590
    .line 1591
    move-result-object v0

    .line 1592
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 1593
    .line 1594
    .line 1595
    move-result-object v7

    .line 1596
    invoke-virtual {v3}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 1597
    .line 1598
    .line 1599
    move-result-object v11

    .line 1600
    const/4 v9, 0x0

    .line 1601
    invoke-direct/range {v6 .. v11}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;Lׅ/ie1;)V

    .line 1602
    .line 1603
    .line 1604
    invoke-virtual {v3}, Lׅ/bf1;->getBookmarks()Lׅ/td1;

    .line 1605
    .line 1606
    .line 1607
    move-result-object v0

    .line 1608
    invoke-virtual {v3}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v1

    .line 1612
    invoke-virtual {v0, v4, v1, v6}, Lׅ/td1;->v1(Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/bg1;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)I

    .line 1613
    .line 1614
    .line 1615
    :cond_3f
    :goto_47
    move-object v1, v13

    .line 1616
    move-object/from16 v0, v21

    .line 1617
    .line 1618
    :cond_40
    const/4 v14, 0x0

    .line 1619
    goto/16 :goto_45

    .line 1620
    .line 1621
    :catchall_b
    move-exception v0

    .line 1622
    goto :goto_48

    .line 1623
    :catchall_c
    move-exception v0

    .line 1624
    move-object/from16 v13, v18

    .line 1625
    .line 1626
    goto :goto_48

    .line 1627
    :catchall_d
    move-exception v0

    .line 1628
    move-object v13, v1

    .line 1629
    goto :goto_48

    .line 1630
    :cond_41
    move-object v13, v1

    .line 1631
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_b

    .line 1632
    .line 1633
    .line 1634
    :try_start_11
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_e

    .line 1635
    .line 1636
    .line 1637
    invoke-interface {v12}, Ljava/io/Closeable;->close()V

    .line 1638
    .line 1639
    .line 1640
    goto :goto_4a

    .line 1641
    :catchall_e
    move-exception v0

    .line 1642
    move-object v1, v0

    .line 1643
    goto :goto_49

    .line 1644
    :goto_48
    :try_start_12
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1645
    .line 1646
    .line 1647
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_e

    .line 1648
    :goto_49
    :try_start_13
    throw v1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_f

    .line 1649
    :catchall_f
    move-exception v0

    .line 1650
    invoke-static {v12, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1651
    .line 1652
    .line 1653
    throw v0

    .line 1654
    :cond_42
    move-object v13, v1

    .line 1655
    :goto_4a
    invoke-virtual/range {v39 .. v39}, Lׅ/k10;->В()Z

    .line 1656
    .line 1657
    .line 1658
    move-result v0

    .line 1659
    if-eqz v0, :cond_49

    .line 1660
    .line 1661
    const/4 v15, 0x2

    .line 1662
    new-array v0, v15, [Ljava/lang/String;

    .line 1663
    .line 1664
    const-string v1, "UPDATE folders SET keep_list_pos=?, keep_track_pos=? WHERE _id=?"

    .line 1665
    .line 1666
    invoke-virtual {v13, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 1667
    .line 1668
    .line 1669
    move-result-object v1

    .line 1670
    :try_start_14
    const-string v6, "SELECT "

    .line 1671
    .line 1672
    const-string v7, "name, "

    .line 1673
    .line 1674
    const-string v8, "parent_name, "

    .line 1675
    .line 1676
    const-string v9, "keep_list_pos, "

    .line 1677
    .line 1678
    const-string v10, "keep_track_pos "

    .line 1679
    .line 1680
    const-string v11, "FROM "

    .line 1681
    .line 1682
    const-string v12, "folders"

    .line 1683
    .line 1684
    filled-new-array/range {v6 .. v12}, [Ljava/lang/String;

    .line 1685
    .line 1686
    .line 1687
    move-result-object v3

    .line 1688
    invoke-static {v3}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1689
    .line 1690
    .line 1691
    move-result-object v3

    .line 1692
    const/4 v6, 0x0

    .line 1693
    invoke-virtual {v2, v3, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 1694
    .line 1695
    .line 1696
    move-result-object v2
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_12

    .line 1697
    if-eqz v2, :cond_48

    .line 1698
    .line 1699
    :try_start_15
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_13

    .line 1700
    .line 1701
    .line 1702
    :goto_4b
    :try_start_16
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 1703
    .line 1704
    .line 1705
    move-result v3

    .line 1706
    if-eqz v3, :cond_47

    .line 1707
    .line 1708
    const/4 v14, 0x0

    .line 1709
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1710
    .line 1711
    .line 1712
    move-result-object v3

    .line 1713
    const/4 v14, 0x1

    .line 1714
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1715
    .line 1716
    .line 1717
    move-result-object v4

    .line 1718
    if-eqz v3, :cond_44

    .line 1719
    .line 1720
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1721
    .line 1722
    .line 1723
    move-result v6

    .line 1724
    if-eqz v6, :cond_43

    .line 1725
    .line 1726
    goto :goto_4c

    .line 1727
    :cond_43
    if-eqz v4, :cond_44

    .line 1728
    .line 1729
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1730
    .line 1731
    .line 1732
    move-result v6

    .line 1733
    if-eqz v6, :cond_45

    .line 1734
    .line 1735
    :cond_44
    :goto_4c
    move-object/from16 v21, v0

    .line 1736
    .line 1737
    move-object/from16 v18, v13

    .line 1738
    .line 1739
    const/4 v6, 0x3

    .line 1740
    const/4 v14, 0x1

    .line 1741
    const/4 v15, 0x2

    .line 1742
    const/16 v17, 0x0

    .line 1743
    .line 1744
    const-wide/16 v33, 0x0

    .line 1745
    .line 1746
    goto :goto_4d

    .line 1747
    :cond_45
    const/16 v17, 0x0

    .line 1748
    .line 1749
    aput-object v3, v0, v17

    .line 1750
    .line 1751
    const/16 v16, 0x1

    .line 1752
    .line 1753
    aput-object v4, v0, v16

    .line 1754
    .line 1755
    const-string v19, "ImporterImpl"

    .line 1756
    .line 1757
    const-string v20, "SELECT _id FROM folders WHERE name=? AND parent_name=?"
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_11

    .line 1758
    .line 1759
    const-wide/16 v22, 0x0

    .line 1760
    .line 1761
    move-object/from16 v21, v0

    .line 1762
    .line 1763
    move-object/from16 v18, v13

    .line 1764
    .line 1765
    :try_start_17
    invoke-static/range {v18 .. v23}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 1766
    .line 1767
    .line 1768
    move-result-wide v3

    .line 1769
    const-wide/16 v33, 0x0

    .line 1770
    .line 1771
    cmp-long v0, v3, v33

    .line 1772
    .line 1773
    if-eqz v0, :cond_46

    .line 1774
    .line 1775
    const/4 v15, 0x2

    .line 1776
    invoke-interface {v2, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 1777
    .line 1778
    .line 1779
    move-result-wide v6

    .line 1780
    const/4 v14, 0x1

    .line 1781
    invoke-virtual {v1, v14, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1782
    .line 1783
    .line 1784
    const/4 v6, 0x3

    .line 1785
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 1786
    .line 1787
    .line 1788
    move-result-wide v7

    .line 1789
    invoke-virtual {v1, v15, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1790
    .line 1791
    .line 1792
    invoke-virtual {v1, v6, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1793
    .line 1794
    .line 1795
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 1796
    .line 1797
    .line 1798
    move-result v0

    .line 1799
    :goto_4d
    move-object/from16 v13, v18

    .line 1800
    .line 1801
    move-object/from16 v0, v21

    .line 1802
    .line 1803
    goto :goto_4b

    .line 1804
    :catchall_10
    move-exception v0

    .line 1805
    goto :goto_4e

    .line 1806
    :cond_46
    const/4 v6, 0x3

    .line 1807
    const/4 v14, 0x1

    .line 1808
    const/4 v15, 0x2

    .line 1809
    goto :goto_4d

    .line 1810
    :catchall_11
    move-exception v0

    .line 1811
    move-object/from16 v18, v13

    .line 1812
    .line 1813
    goto :goto_4e

    .line 1814
    :cond_47
    move-object/from16 v18, v13

    .line 1815
    .line 1816
    invoke-virtual/range {v18 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_10

    .line 1817
    .line 1818
    .line 1819
    :try_start_18
    invoke-virtual/range {v18 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_13

    .line 1820
    .line 1821
    .line 1822
    :try_start_19
    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_12

    .line 1823
    .line 1824
    .line 1825
    :cond_48
    const/4 v6, 0x0

    .line 1826
    goto :goto_50

    .line 1827
    :catchall_12
    move-exception v0

    .line 1828
    move-object v2, v0

    .line 1829
    goto :goto_51

    .line 1830
    :catchall_13
    move-exception v0

    .line 1831
    move-object v3, v0

    .line 1832
    goto :goto_4f

    .line 1833
    :goto_4e
    :try_start_1a
    invoke-virtual/range {v18 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1834
    .line 1835
    .line 1836
    throw v0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_13

    .line 1837
    :goto_4f
    :try_start_1b
    throw v3
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_14

    .line 1838
    :catchall_14
    move-exception v0

    .line 1839
    :try_start_1c
    invoke-static {v2, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1840
    .line 1841
    .line 1842
    throw v0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_12

    .line 1843
    :goto_50
    invoke-static {v1, v6}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1844
    .line 1845
    .line 1846
    goto :goto_52

    .line 1847
    :goto_51
    :try_start_1d
    throw v2
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_15

    .line 1848
    :catchall_15
    move-exception v0

    .line 1849
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1850
    .line 1851
    .line 1852
    throw v0

    .line 1853
    :cond_49
    :goto_52
    return-object v5

    .line 1854
    nop

    .line 1855
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
