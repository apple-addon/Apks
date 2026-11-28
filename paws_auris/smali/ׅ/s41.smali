.class public abstract Lׅ/s41;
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

.field public static final Р:I

.field public static С:Z

.field public static final Х:Z

.field public static final о:I

.field public static final р:Z

.field public static с:Ljava/lang/Boolean;

.field public static final у:Z

.field public static final х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 17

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
    invoke-static {}, Lׅ/ug;->A()I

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
    sput-boolean v4, Lׅ/s41;->О:Z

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
    invoke-static {}, Lׅ/ug;->A()I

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
    sput-boolean v0, Lׅ/s41;->O:Z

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
    if-eqz v0, :cond_10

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
    goto/16 :goto_13

    .line 87
    .line 88
    :cond_5
    const-string v4, "sony"

    .line 89
    .line 90
    invoke-virtual {v4, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_6

    .line 95
    .line 96
    const/4 v0, 0x0

    .line 97
    const/4 v4, 0x0

    .line 98
    const/4 v6, 0x0

    .line 99
    const/4 v7, 0x1

    .line 100
    goto :goto_6

    .line 101
    :cond_6
    const-string v4, "FiiO"

    .line 102
    .line 103
    invoke-virtual {v4, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-nez v4, :cond_13

    .line 108
    .line 109
    const/4 v10, 0x0

    .line 110
    const/4 v11, 0x4

    .line 111
    const/4 v7, 0x1

    .line 112
    const/4 v8, 0x0

    .line 113
    const-string v9, "FiiO"

    .line 114
    .line 115
    invoke-virtual/range {v6 .. v11}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_7

    .line 120
    .line 121
    goto/16 :goto_12

    .line 122
    .line 123
    :cond_7
    sget-object v4, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 124
    .line 125
    const-string v6, "google"

    .line 126
    .line 127
    invoke-virtual {v6, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    if-eqz v6, :cond_8

    .line 132
    .line 133
    const/4 v0, 0x0

    .line 134
    const/4 v4, 0x1

    .line 135
    :goto_f
    const/4 v6, 0x0

    .line 136
    goto :goto_5

    .line 137
    :cond_8
    const-string v6, "huawei"

    .line 138
    .line 139
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 140
    .line 141
    .line 142
    move-result v6

    .line 143
    if-eqz v6, :cond_9

    .line 144
    .line 145
    const/4 v0, 0x0

    .line 146
    const/4 v4, 0x0

    .line 147
    const/4 v6, 0x0

    .line 148
    const/4 v7, 0x0

    .line 149
    const/4 v8, 0x1

    .line 150
    goto :goto_7

    .line 151
    :cond_9
    const-string v6, "meizu"

    .line 152
    .line 153
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    if-eqz v6, :cond_a

    .line 158
    .line 159
    const/4 v0, 0x0

    .line 160
    const/4 v4, 0x0

    .line 161
    const/4 v6, 0x0

    .line 162
    const/4 v7, 0x0

    .line 163
    const/4 v8, 0x0

    .line 164
    const/4 v9, 0x1

    .line 165
    goto :goto_8

    .line 166
    :cond_a
    const-string v6, "xiaomi"

    .line 167
    .line 168
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    if-eqz v6, :cond_b

    .line 173
    .line 174
    const-string v0, "ro.miui.ui.version.name"

    .line 175
    .line 176
    invoke-static {v0}, Lׅ/s41;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {v0}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    const/4 v4, 0x0

    .line 185
    const/4 v6, 0x0

    .line 186
    const/4 v7, 0x0

    .line 187
    const/4 v8, 0x0

    .line 188
    const/4 v9, 0x0

    .line 189
    const/4 v10, 0x1

    .line 190
    goto :goto_9

    .line 191
    :cond_b
    const-string v6, "vivo"

    .line 192
    .line 193
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    if-eqz v6, :cond_c

    .line 198
    .line 199
    const/4 v0, 0x0

    .line 200
    const/4 v4, 0x0

    .line 201
    const/4 v6, 0x0

    .line 202
    const/4 v7, 0x0

    .line 203
    const/4 v8, 0x0

    .line 204
    const/4 v9, 0x0

    .line 205
    const/4 v10, 0x0

    .line 206
    const/4 v11, 0x1

    .line 207
    goto :goto_a

    .line 208
    :cond_c
    const-string v6, "lge"

    .line 209
    .line 210
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    if-eqz v6, :cond_d

    .line 215
    .line 216
    const/4 v0, 0x0

    .line 217
    const/4 v4, 0x0

    .line 218
    const/4 v6, 0x0

    .line 219
    const/4 v7, 0x0

    .line 220
    const/4 v8, 0x0

    .line 221
    const/4 v9, 0x0

    .line 222
    const/4 v10, 0x0

    .line 223
    const/4 v11, 0x0

    .line 224
    const/4 v12, 0x1

    .line 225
    goto/16 :goto_b

    .line 226
    .line 227
    :cond_d
    const-string v6, "oneplus"

    .line 228
    .line 229
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 230
    .line 231
    .line 232
    move-result v6

    .line 233
    if-eqz v6, :cond_e

    .line 234
    .line 235
    const/4 v0, 0x0

    .line 236
    const/4 v4, 0x0

    .line 237
    const/4 v6, 0x0

    .line 238
    const/4 v7, 0x0

    .line 239
    const/4 v8, 0x0

    .line 240
    const/4 v9, 0x0

    .line 241
    const/4 v10, 0x0

    .line 242
    const/4 v11, 0x0

    .line 243
    const/4 v12, 0x0

    .line 244
    const/4 v13, 0x1

    .line 245
    goto/16 :goto_c

    .line 246
    .line 247
    :cond_e
    const-string v6, "oppo"

    .line 248
    .line 249
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 250
    .line 251
    .line 252
    move-result v6

    .line 253
    if-nez v6, :cond_12

    .line 254
    .line 255
    const-string v6, "realme"

    .line 256
    .line 257
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    if-eqz v0, :cond_f

    .line 262
    .line 263
    goto :goto_11

    .line 264
    :cond_f
    const-string v0, "AstellnKern"

    .line 265
    .line 266
    invoke-virtual {v0, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    if-nez v0, :cond_11

    .line 271
    .line 272
    const-string v0, "Astell&Kern"

    .line 273
    .line 274
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_10

    .line 279
    .line 280
    goto :goto_10

    .line 281
    :cond_10
    const/4 v0, 0x0

    .line 282
    const/4 v4, 0x0

    .line 283
    goto/16 :goto_f

    .line 284
    .line 285
    :cond_11
    :goto_10
    const/4 v0, 0x0

    .line 286
    const/4 v4, 0x0

    .line 287
    const/4 v6, 0x0

    .line 288
    const/4 v7, 0x0

    .line 289
    const/4 v8, 0x0

    .line 290
    const/4 v9, 0x0

    .line 291
    const/4 v10, 0x0

    .line 292
    const/4 v11, 0x0

    .line 293
    const/4 v12, 0x0

    .line 294
    const/4 v13, 0x0

    .line 295
    const/4 v14, 0x0

    .line 296
    const/4 v15, 0x0

    .line 297
    const/16 v16, 0x1

    .line 298
    .line 299
    goto :goto_13

    .line 300
    :cond_12
    :goto_11
    const/4 v0, 0x0

    .line 301
    const/4 v4, 0x0

    .line 302
    const/4 v6, 0x0

    .line 303
    const/4 v7, 0x0

    .line 304
    const/4 v8, 0x0

    .line 305
    const/4 v9, 0x0

    .line 306
    const/4 v10, 0x0

    .line 307
    const/4 v11, 0x0

    .line 308
    const/4 v12, 0x0

    .line 309
    const/4 v13, 0x0

    .line 310
    const/4 v14, 0x1

    .line 311
    goto/16 :goto_d

    .line 312
    .line 313
    :cond_13
    :goto_12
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
    const/4 v15, 0x1

    .line 325
    goto/16 :goto_e

    .line 326
    .line 327
    :goto_13
    sput-boolean v4, Lׅ/s41;->A:Z

    .line 328
    .line 329
    sput-boolean v6, Lׅ/s41;->В:Z

    .line 330
    .line 331
    sput-boolean v7, Lׅ/s41;->B:Z

    .line 332
    .line 333
    sput-boolean v8, Lׅ/s41;->А:Z

    .line 334
    .line 335
    sput-boolean v9, Lׅ/s41;->х:Z

    .line 336
    .line 337
    sput-boolean v10, Lׅ/s41;->Х:Z

    .line 338
    .line 339
    sput-boolean v0, Lׅ/s41;->X:Z

    .line 340
    .line 341
    sput-boolean v11, Lׅ/s41;->x:Z

    .line 342
    .line 343
    sput-boolean v12, Lׅ/s41;->y:Z

    .line 344
    .line 345
    sput-boolean v13, Lׅ/s41;->у:Z

    .line 346
    .line 347
    sput-boolean v14, Lׅ/s41;->К:Z

    .line 348
    .line 349
    sput-boolean v15, Lׅ/s41;->K:Z

    .line 350
    .line 351
    sget-object v4, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 352
    .line 353
    const-string v6, "_cheets"

    .line 354
    .line 355
    invoke-virtual {v4, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 356
    .line 357
    .line 358
    move-result v6

    .line 359
    if-nez v6, :cond_15

    .line 360
    .line 361
    const-string v6, "cheets_"

    .line 362
    .line 363
    invoke-virtual {v4, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 364
    .line 365
    .line 366
    move-result v4

    .line 367
    if-eqz v4, :cond_14

    .line 368
    .line 369
    goto :goto_14

    .line 370
    :cond_14
    const/4 v4, 0x0

    .line 371
    goto :goto_15

    .line 372
    :cond_15
    :goto_14
    const/4 v4, 0x1

    .line 373
    :goto_15
    sput-boolean v4, Lׅ/s41;->Н:Z

    .line 374
    .line 375
    sput-boolean v16, Lׅ/s41;->H:Z

    .line 376
    .line 377
    if-eqz v0, :cond_18

    .line 378
    .line 379
    :try_start_0
    const-string v0, "ro.miui.ui.version.code"

    .line 380
    .line 381
    invoke-static {v0}, Lׅ/s41;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    if-eqz v0, :cond_16

    .line 386
    .line 387
    goto :goto_16

    .line 388
    :cond_16
    move-object v0, v5

    .line 389
    :goto_16
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 390
    .line 391
    .line 392
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 393
    :try_start_1
    const-string v4, "ro.build.date.utc"

    .line 394
    .line 395
    invoke-static {v4}, Lׅ/s41;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v4

    .line 399
    if-eqz v4, :cond_17

    .line 400
    .line 401
    goto :goto_17

    .line 402
    :cond_17
    move-object v4, v5

    .line 403
    :goto_17
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 404
    .line 405
    .line 406
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 407
    goto :goto_1a

    .line 408
    :catchall_0
    nop

    .line 409
    goto :goto_18

    .line 410
    :catchall_1
    nop

    .line 411
    goto :goto_19

    .line 412
    :goto_18
    const/4 v4, 0x0

    .line 413
    goto :goto_1a

    .line 414
    :cond_18
    :goto_19
    const/4 v0, 0x0

    .line 415
    goto :goto_18

    .line 416
    :goto_1a
    sput v0, Lׅ/s41;->Р:I

    .line 417
    .line 418
    sput v4, Lׅ/s41;->P:I

    .line 419
    .line 420
    sget-object v0, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 421
    .line 422
    if-eqz v0, :cond_19

    .line 423
    .line 424
    move-object v5, v0

    .line 425
    :cond_19
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 426
    .line 427
    invoke-virtual {v5, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    const-string v4, "sdm"

    .line 432
    .line 433
    invoke-virtual {v0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 434
    .line 435
    .line 436
    move-result v4

    .line 437
    if-nez v4, :cond_1c

    .line 438
    .line 439
    const-string v4, "msm"

    .line 440
    .line 441
    invoke-virtual {v0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 442
    .line 443
    .line 444
    move-result v0

    .line 445
    if-nez v0, :cond_1c

    .line 446
    .line 447
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 448
    .line 449
    if-lt v0, v3, :cond_1a

    .line 450
    .line 451
    const-string v3, "qcom"

    .line 452
    .line 453
    sget-object v4, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 454
    .line 455
    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 456
    .line 457
    .line 458
    move-result v3

    .line 459
    if-nez v3, :cond_1c

    .line 460
    .line 461
    :cond_1a
    const/16 v3, 0x1f

    .line 462
    .line 463
    if-lt v0, v3, :cond_1b

    .line 464
    .line 465
    const-string v0, "QTI"

    .line 466
    .line 467
    sget-object v3, Landroid/os/Build;->SOC_MANUFACTURER:Ljava/lang/String;

    .line 468
    .line 469
    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    if-eqz v0, :cond_1b

    .line 474
    .line 475
    goto :goto_1b

    .line 476
    :cond_1b
    const/4 v0, 0x0

    .line 477
    goto :goto_1c

    .line 478
    :cond_1c
    :goto_1b
    const/4 v0, 0x1

    .line 479
    :goto_1c
    sput-boolean v0, Lׅ/s41;->р:Z

    .line 480
    .line 481
    if-eqz v0, :cond_1d

    .line 482
    .line 483
    sget-boolean v0, Lׅ/s41;->В:Z

    .line 484
    .line 485
    if-nez v0, :cond_1d

    .line 486
    .line 487
    sget-boolean v0, Lׅ/s41;->A:Z

    .line 488
    .line 489
    if-nez v0, :cond_1d

    .line 490
    .line 491
    sget-boolean v0, Lׅ/s41;->А:Z

    .line 492
    .line 493
    if-nez v0, :cond_1d

    .line 494
    .line 495
    sget-boolean v0, Lׅ/s41;->X:Z

    .line 496
    .line 497
    if-nez v0, :cond_1d

    .line 498
    .line 499
    goto :goto_1d

    .line 500
    :cond_1d
    const/4 v1, 0x0

    .line 501
    :goto_1d
    sput-boolean v1, Lׅ/s41;->p:Z

    .line 502
    .line 503
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    .line 508
    .line 509
    .line 510
    move-result-wide v0

    .line 511
    const-wide/16 v2, 0x400

    .line 512
    .line 513
    div-long/2addr v0, v2

    .line 514
    long-to-int v1, v0

    .line 515
    div-int/lit16 v1, v1, 0x400

    .line 516
    .line 517
    sput v1, Lׅ/s41;->о:I

    .line 518
    .line 519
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
    sget-object v0, Lׅ/s41;->с:Ljava/lang/Boolean;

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
    sput-object v0, Lׅ/s41;->с:Ljava/lang/Boolean;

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
    sget-object v1, Lׅ/s41;->a:Ljava/lang/reflect/Method;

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
    sput-object v1, Lׅ/s41;->a:Ljava/lang/reflect/Method;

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
    sget-object v1, Lׅ/s41;->a:Ljava/lang/reflect/Method;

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
