.class public abstract Lׅ/p31;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Z

.field public static final B:Z

.field public static C:Z

.field public static final H:Z

.field public static final K:Z

.field public static final O:Z

.field public static final P:I

.field public static final X:Z

.field public static a:Ljava/lang/reflect/Method;

.field public static c:Z

.field public static o:Z

.field public static final p:Z

.field public static final x:Z

.field public static final y:Z

.field public static final А:Z

.field public static final В:Z

.field public static final К:Z

.field public static final Н:Z

.field public static final О:Z

.field public static final Р:Z

.field public static С:Z

.field public static final Х:Z

.field public static final о:I

.field public static final р:I

.field public static с:Ljava/lang/Boolean;

.field public static final у:Z

.field public static final х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 18

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/16 v3, 0x1d

    .line 6
    .line 7
    if-ge v0, v3, :cond_1

    .line 8
    .line 9
    const/16 v4, 0x1c

    .line 10
    .line 11
    if-ne v0, v4, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lׅ/jc;->A()I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-lez v4, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v4, 0x0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    const/4 v4, 0x1

    .line 23
    :goto_1
    sput-boolean v4, Lׅ/p31;->О:Z

    .line 24
    .line 25
    const/16 v4, 0x1e

    .line 26
    .line 27
    if-ge v0, v4, :cond_3

    .line 28
    .line 29
    if-ne v0, v3, :cond_2

    .line 30
    .line 31
    invoke-static {}, Lׅ/jc;->A()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-lez v0, :cond_2

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/4 v0, 0x0

    .line 39
    goto :goto_3

    .line 40
    :cond_3
    :goto_2
    const/4 v0, 0x1

    .line 41
    :goto_3
    sput-boolean v0, Lׅ/p31;->O:Z

    .line 42
    .line 43
    sget-object v0, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 44
    .line 45
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 46
    .line 47
    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 48
    .line 49
    const-string v5, ""

    .line 50
    .line 51
    if-eqz v4, :cond_4

    .line 52
    .line 53
    move-object v6, v4

    .line 54
    goto :goto_4

    .line 55
    :cond_4
    move-object v6, v5

    .line 56
    :goto_4
    const-string v4, "samsung"

    .line 57
    .line 58
    invoke-virtual {v4, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_5

    .line 63
    .line 64
    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_11

    .line 71
    .line 72
    const/4 v0, 0x0

    .line 73
    const/4 v4, 0x0

    .line 74
    const/4 v6, 0x1

    .line 75
    :goto_5
    const/4 v7, 0x0

    .line 76
    :goto_6
    const/4 v8, 0x0

    .line 77
    :goto_7
    const/4 v9, 0x0

    .line 78
    :goto_8
    const/4 v10, 0x0

    .line 79
    :goto_9
    const/4 v11, 0x0

    .line 80
    :goto_a
    const/4 v12, 0x0

    .line 81
    :goto_b
    const/4 v13, 0x0

    .line 82
    :goto_c
    const/4 v14, 0x0

    .line 83
    :goto_d
    const/4 v15, 0x0

    .line 84
    :goto_e
    const/16 v16, 0x0

    .line 85
    .line 86
    :goto_f
    const/16 v17, 0x0

    .line 87
    .line 88
    goto/16 :goto_14

    .line 89
    .line 90
    :cond_5
    const-string v4, "sony"

    .line 91
    .line 92
    invoke-virtual {v4, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_6

    .line 97
    .line 98
    const/4 v0, 0x0

    .line 99
    const/4 v4, 0x0

    .line 100
    const/4 v6, 0x0

    .line 101
    const/4 v7, 0x1

    .line 102
    goto :goto_6

    .line 103
    :cond_6
    const-string v4, "FiiO"

    .line 104
    .line 105
    invoke-virtual {v4, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-nez v4, :cond_14

    .line 110
    .line 111
    const/4 v10, 0x0

    .line 112
    const/4 v11, 0x4

    .line 113
    const/4 v7, 0x1

    .line 114
    const/4 v8, 0x0

    .line 115
    const-string v9, "FiiO"

    .line 116
    .line 117
    invoke-virtual/range {v6 .. v11}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_7

    .line 122
    .line 123
    goto/16 :goto_13

    .line 124
    .line 125
    :cond_7
    sget-object v4, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 126
    .line 127
    const-string v6, "google"

    .line 128
    .line 129
    invoke-virtual {v6, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    if-eqz v6, :cond_8

    .line 134
    .line 135
    const/4 v0, 0x0

    .line 136
    const/4 v4, 0x1

    .line 137
    :goto_10
    const/4 v6, 0x0

    .line 138
    goto :goto_5

    .line 139
    :cond_8
    const-string v6, "huawei"

    .line 140
    .line 141
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    if-eqz v6, :cond_9

    .line 146
    .line 147
    const/4 v0, 0x0

    .line 148
    const/4 v4, 0x0

    .line 149
    const/4 v6, 0x0

    .line 150
    const/4 v7, 0x0

    .line 151
    const/4 v8, 0x1

    .line 152
    goto :goto_7

    .line 153
    :cond_9
    const-string v6, "meizu"

    .line 154
    .line 155
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    if-eqz v6, :cond_a

    .line 160
    .line 161
    const/4 v0, 0x0

    .line 162
    const/4 v4, 0x0

    .line 163
    const/4 v6, 0x0

    .line 164
    const/4 v7, 0x0

    .line 165
    const/4 v8, 0x0

    .line 166
    const/4 v9, 0x1

    .line 167
    goto :goto_8

    .line 168
    :cond_a
    const-string v6, "xiaomi"

    .line 169
    .line 170
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    if-eqz v6, :cond_b

    .line 175
    .line 176
    const-string v0, "ro.miui.ui.version.name"

    .line 177
    .line 178
    invoke-static {v0}, Lׅ/p31;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    const/4 v4, 0x0

    .line 187
    const/4 v6, 0x0

    .line 188
    const/4 v7, 0x0

    .line 189
    const/4 v8, 0x0

    .line 190
    const/4 v9, 0x0

    .line 191
    const/4 v10, 0x1

    .line 192
    goto :goto_9

    .line 193
    :cond_b
    const-string v6, "vivo"

    .line 194
    .line 195
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    if-eqz v6, :cond_c

    .line 200
    .line 201
    const/4 v0, 0x0

    .line 202
    const/4 v4, 0x0

    .line 203
    const/4 v6, 0x0

    .line 204
    const/4 v7, 0x0

    .line 205
    const/4 v8, 0x0

    .line 206
    const/4 v9, 0x0

    .line 207
    const/4 v10, 0x0

    .line 208
    const/4 v11, 0x1

    .line 209
    goto/16 :goto_a

    .line 210
    .line 211
    :cond_c
    const-string v6, "lge"

    .line 212
    .line 213
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    if-eqz v6, :cond_d

    .line 218
    .line 219
    const/4 v0, 0x0

    .line 220
    const/4 v4, 0x0

    .line 221
    const/4 v6, 0x0

    .line 222
    const/4 v7, 0x0

    .line 223
    const/4 v8, 0x0

    .line 224
    const/4 v9, 0x0

    .line 225
    const/4 v10, 0x0

    .line 226
    const/4 v11, 0x0

    .line 227
    const/4 v12, 0x1

    .line 228
    goto/16 :goto_b

    .line 229
    .line 230
    :cond_d
    const-string v6, "oneplus"

    .line 231
    .line 232
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    if-eqz v6, :cond_e

    .line 237
    .line 238
    const/4 v0, 0x0

    .line 239
    const/4 v4, 0x0

    .line 240
    const/4 v6, 0x0

    .line 241
    const/4 v7, 0x0

    .line 242
    const/4 v8, 0x0

    .line 243
    const/4 v9, 0x0

    .line 244
    const/4 v10, 0x0

    .line 245
    const/4 v11, 0x0

    .line 246
    const/4 v12, 0x0

    .line 247
    const/4 v13, 0x1

    .line 248
    goto/16 :goto_c

    .line 249
    .line 250
    :cond_e
    const-string v6, "oppo"

    .line 251
    .line 252
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 253
    .line 254
    .line 255
    move-result v6

    .line 256
    if-nez v6, :cond_13

    .line 257
    .line 258
    const-string v6, "realme"

    .line 259
    .line 260
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 261
    .line 262
    .line 263
    move-result v6

    .line 264
    if-eqz v6, :cond_f

    .line 265
    .line 266
    goto :goto_12

    .line 267
    :cond_f
    const-string v6, "AstellnKern"

    .line 268
    .line 269
    invoke-virtual {v6, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 270
    .line 271
    .line 272
    move-result v6

    .line 273
    if-nez v6, :cond_12

    .line 274
    .line 275
    const-string v6, "Astell&Kern"

    .line 276
    .line 277
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v4

    .line 281
    if-eqz v4, :cond_10

    .line 282
    .line 283
    goto :goto_11

    .line 284
    :cond_10
    const-string v4, "TECNO"

    .line 285
    .line 286
    invoke-virtual {v4, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    if-eqz v0, :cond_11

    .line 291
    .line 292
    const/4 v0, 0x0

    .line 293
    const/4 v4, 0x0

    .line 294
    const/4 v6, 0x0

    .line 295
    const/4 v7, 0x0

    .line 296
    const/4 v8, 0x0

    .line 297
    const/4 v9, 0x0

    .line 298
    const/4 v10, 0x0

    .line 299
    const/4 v11, 0x0

    .line 300
    const/4 v12, 0x0

    .line 301
    const/4 v13, 0x0

    .line 302
    const/4 v14, 0x0

    .line 303
    const/4 v15, 0x0

    .line 304
    const/16 v16, 0x0

    .line 305
    .line 306
    const/16 v17, 0x1

    .line 307
    .line 308
    goto :goto_14

    .line 309
    :cond_11
    const/4 v0, 0x0

    .line 310
    const/4 v4, 0x0

    .line 311
    goto/16 :goto_10

    .line 312
    .line 313
    :cond_12
    :goto_11
    const/4 v0, 0x0

    .line 314
    const/4 v4, 0x0

    .line 315
    const/4 v6, 0x0

    .line 316
    const/4 v7, 0x0

    .line 317
    const/4 v8, 0x0

    .line 318
    const/4 v9, 0x0

    .line 319
    const/4 v10, 0x0

    .line 320
    const/4 v11, 0x0

    .line 321
    const/4 v12, 0x0

    .line 322
    const/4 v13, 0x0

    .line 323
    const/4 v14, 0x0

    .line 324
    const/4 v15, 0x0

    .line 325
    const/16 v16, 0x1

    .line 326
    .line 327
    goto/16 :goto_f

    .line 328
    .line 329
    :cond_13
    :goto_12
    const/4 v0, 0x0

    .line 330
    const/4 v4, 0x0

    .line 331
    const/4 v6, 0x0

    .line 332
    const/4 v7, 0x0

    .line 333
    const/4 v8, 0x0

    .line 334
    const/4 v9, 0x0

    .line 335
    const/4 v10, 0x0

    .line 336
    const/4 v11, 0x0

    .line 337
    const/4 v12, 0x0

    .line 338
    const/4 v13, 0x0

    .line 339
    const/4 v14, 0x1

    .line 340
    goto/16 :goto_d

    .line 341
    .line 342
    :cond_14
    :goto_13
    const/4 v0, 0x0

    .line 343
    const/4 v4, 0x0

    .line 344
    const/4 v6, 0x0

    .line 345
    const/4 v7, 0x0

    .line 346
    const/4 v8, 0x0

    .line 347
    const/4 v9, 0x0

    .line 348
    const/4 v10, 0x0

    .line 349
    const/4 v11, 0x0

    .line 350
    const/4 v12, 0x0

    .line 351
    const/4 v13, 0x0

    .line 352
    const/4 v14, 0x0

    .line 353
    const/4 v15, 0x1

    .line 354
    goto/16 :goto_e

    .line 355
    .line 356
    :goto_14
    sput-boolean v4, Lׅ/p31;->A:Z

    .line 357
    .line 358
    sput-boolean v6, Lׅ/p31;->В:Z

    .line 359
    .line 360
    sput-boolean v7, Lׅ/p31;->B:Z

    .line 361
    .line 362
    sput-boolean v8, Lׅ/p31;->А:Z

    .line 363
    .line 364
    sput-boolean v9, Lׅ/p31;->х:Z

    .line 365
    .line 366
    sput-boolean v10, Lׅ/p31;->Х:Z

    .line 367
    .line 368
    sput-boolean v0, Lׅ/p31;->x:Z

    .line 369
    .line 370
    sput-boolean v11, Lׅ/p31;->y:Z

    .line 371
    .line 372
    sput-boolean v12, Lׅ/p31;->у:Z

    .line 373
    .line 374
    sput-boolean v13, Lׅ/p31;->К:Z

    .line 375
    .line 376
    sput-boolean v14, Lׅ/p31;->K:Z

    .line 377
    .line 378
    sput-boolean v15, Lׅ/p31;->Н:Z

    .line 379
    .line 380
    sget-object v4, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 381
    .line 382
    const-string v6, "_cheets"

    .line 383
    .line 384
    invoke-virtual {v4, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 385
    .line 386
    .line 387
    move-result v6

    .line 388
    if-nez v6, :cond_16

    .line 389
    .line 390
    const-string v6, "cheets_"

    .line 391
    .line 392
    invoke-virtual {v4, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 393
    .line 394
    .line 395
    move-result v4

    .line 396
    if-eqz v4, :cond_15

    .line 397
    .line 398
    goto :goto_15

    .line 399
    :cond_15
    const/4 v4, 0x0

    .line 400
    goto :goto_16

    .line 401
    :cond_16
    :goto_15
    const/4 v4, 0x1

    .line 402
    :goto_16
    sput-boolean v4, Lׅ/p31;->H:Z

    .line 403
    .line 404
    sput-boolean v16, Lׅ/p31;->Р:Z

    .line 405
    .line 406
    sput-boolean v17, Lׅ/p31;->X:Z

    .line 407
    .line 408
    if-eqz v0, :cond_19

    .line 409
    .line 410
    :try_start_0
    const-string v0, "ro.miui.ui.version.code"

    .line 411
    .line 412
    invoke-static {v0}, Lׅ/p31;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    if-eqz v0, :cond_17

    .line 417
    .line 418
    goto :goto_17

    .line 419
    :cond_17
    move-object v0, v5

    .line 420
    :goto_17
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 421
    .line 422
    .line 423
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 424
    :try_start_1
    const-string v4, "ro.build.date.utc"

    .line 425
    .line 426
    invoke-static {v4}, Lׅ/p31;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v4

    .line 430
    if-eqz v4, :cond_18

    .line 431
    .line 432
    goto :goto_18

    .line 433
    :cond_18
    move-object v4, v5

    .line 434
    :goto_18
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 435
    .line 436
    .line 437
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 438
    goto :goto_1b

    .line 439
    :catchall_0
    nop

    .line 440
    goto :goto_19

    .line 441
    :catchall_1
    nop

    .line 442
    goto :goto_1a

    .line 443
    :goto_19
    const/4 v4, 0x0

    .line 444
    goto :goto_1b

    .line 445
    :cond_19
    :goto_1a
    const/4 v0, 0x0

    .line 446
    goto :goto_19

    .line 447
    :goto_1b
    sput v0, Lׅ/p31;->P:I

    .line 448
    .line 449
    sput v4, Lׅ/p31;->р:I

    .line 450
    .line 451
    sget-object v0, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 452
    .line 453
    if-eqz v0, :cond_1a

    .line 454
    .line 455
    move-object v5, v0

    .line 456
    :cond_1a
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 457
    .line 458
    invoke-virtual {v5, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v0

    .line 462
    const-string v4, "sdm"

    .line 463
    .line 464
    invoke-virtual {v0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 465
    .line 466
    .line 467
    move-result v4

    .line 468
    if-nez v4, :cond_1d

    .line 469
    .line 470
    const-string v4, "msm"

    .line 471
    .line 472
    invoke-virtual {v0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 473
    .line 474
    .line 475
    move-result v0

    .line 476
    if-nez v0, :cond_1d

    .line 477
    .line 478
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 479
    .line 480
    if-lt v0, v3, :cond_1b

    .line 481
    .line 482
    const-string v3, "qcom"

    .line 483
    .line 484
    sget-object v4, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 485
    .line 486
    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 487
    .line 488
    .line 489
    move-result v3

    .line 490
    if-nez v3, :cond_1d

    .line 491
    .line 492
    :cond_1b
    const/16 v3, 0x1f

    .line 493
    .line 494
    if-lt v0, v3, :cond_1c

    .line 495
    .line 496
    const-string v0, "QTI"

    .line 497
    .line 498
    sget-object v3, Landroid/os/Build;->SOC_MANUFACTURER:Ljava/lang/String;

    .line 499
    .line 500
    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 501
    .line 502
    .line 503
    move-result v0

    .line 504
    if-eqz v0, :cond_1c

    .line 505
    .line 506
    goto :goto_1c

    .line 507
    :cond_1c
    const/4 v1, 0x0

    .line 508
    :cond_1d
    :goto_1c
    sput-boolean v1, Lׅ/p31;->p:Z

    .line 509
    .line 510
    if-eqz v1, :cond_1e

    .line 511
    .line 512
    sget-boolean v0, Lׅ/p31;->В:Z

    .line 513
    .line 514
    if-nez v0, :cond_1e

    .line 515
    .line 516
    sget-boolean v0, Lׅ/p31;->A:Z

    .line 517
    .line 518
    if-nez v0, :cond_1e

    .line 519
    .line 520
    sget-boolean v0, Lׅ/p31;->А:Z

    .line 521
    .line 522
    if-nez v0, :cond_1e

    .line 523
    .line 524
    sget-boolean v0, Lׅ/p31;->x:Z

    .line 525
    .line 526
    :cond_1e
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    .line 531
    .line 532
    .line 533
    move-result-wide v0

    .line 534
    const-wide/16 v2, 0x400

    .line 535
    .line 536
    div-long/2addr v0, v2

    .line 537
    long-to-int v1, v0

    .line 538
    div-int/lit16 v1, v1, 0x400

    .line 539
    .line 540
    sput v1, Lׅ/p31;->о:I

    .line 541
    .line 542
    return-void
.end method

.method public static B()Z
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Process;->is64Bit()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    sget-object v0, Landroid/os/Build;->SUPPORTED_64_BIT_ABIS:[Ljava/lang/String;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    array-length v2, v0

    .line 18
    if-lez v2, :cond_1

    .line 19
    .line 20
    sget-object v2, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 21
    .line 22
    aget-object v0, v0, v1

    .line 23
    .line 24
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const-string v0, "arm64-v8a"

    .line 31
    .line 32
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    return v0

    .line 40
    :cond_1
    return v1
.end method

.method public static А(Landroid/content/Context;)Z
    .locals 2

    .line 1
    sget-object v0, Lׅ/p31;->с:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const-string v1, "haptic_feedback_enabled"

    .line 13
    .line 14
    invoke-static {p0, v1, v0}, Landroid/provider/Settings$System;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    :cond_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lׅ/p31;->с:Ljava/lang/Boolean;

    .line 26
    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0
.end method

.method public static В(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lׅ/p31;->a:Ljava/lang/reflect/Method;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    const-string v1, "android.os.SystemProperties"

    .line 9
    .line 10
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v4, "get"

    .line 15
    .line 16
    new-array v5, v3, [Ljava/lang/Class;

    .line 17
    .line 18
    const-class v6, Ljava/lang/String;

    .line 19
    .line 20
    aput-object v6, v5, v2

    .line 21
    .line 22
    invoke-virtual {v1, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sput-object v1, Lׅ/p31;->a:Ljava/lang/reflect/Method;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    sget-object v1, Lׅ/p31;->a:Ljava/lang/reflect/Method;

    .line 32
    .line 33
    new-array v3, v3, [Ljava/lang/Object;

    .line 34
    .line 35
    aput-object p0, v3, v2

    .line 36
    .line 37
    invoke-virtual {v1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    return-object p0

    .line 44
    :goto_1
    const-string v1, "Platform"

    .line 45
    .line 46
    const-string v2, ""

    .line 47
    .line 48
    invoke-static {v1, v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 49
    .line 50
    .line 51
    return-object v0
.end method
