.class public final enum Lfh/c;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lfh/c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lfh/c;

.field public static final enum ASCII:Lfh/c;

.field public static final enum Big5:Lfh/c;

.field public static final enum Cp1250:Lfh/c;

.field public static final enum Cp1251:Lfh/c;

.field public static final enum Cp1252:Lfh/c;

.field public static final enum Cp1256:Lfh/c;

.field public static final enum Cp437:Lfh/c;

.field public static final enum EUC_KR:Lfh/c;

.field public static final enum GB18030:Lfh/c;

.field public static final enum ISO8859_1:Lfh/c;

.field public static final enum ISO8859_13:Lfh/c;

.field public static final enum ISO8859_15:Lfh/c;

.field public static final enum ISO8859_16:Lfh/c;

.field public static final enum ISO8859_2:Lfh/c;

.field public static final enum ISO8859_3:Lfh/c;

.field public static final enum ISO8859_4:Lfh/c;

.field public static final enum ISO8859_5:Lfh/c;

.field public static final enum ISO8859_7:Lfh/c;

.field public static final enum ISO8859_9:Lfh/c;

.field private static final NAME_TO_ECI:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lfh/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum SJIS:Lfh/c;

.field public static final enum UTF8:Lfh/c;

.field public static final enum UnicodeBigUnmarked:Lfh/c;

.field private static final VALUE_TO_ECI:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lfh/c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final otherEncodingNames:[Ljava/lang/String;

.field private final values:[I


# direct methods
.method static constructor <clinit>()V
    .locals 28

    .line 1
    new-instance v1, Lfh/c;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    filled-new-array {v0, v2}, [I

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    new-array v4, v0, [Ljava/lang/String;

    .line 10
    .line 11
    const-string v5, "Cp437"

    .line 12
    .line 13
    invoke-direct {v1, v5, v0, v3, v4}, Lfh/c;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sput-object v1, Lfh/c;->Cp437:Lfh/c;

    .line 17
    .line 18
    new-instance v3, Lfh/c;

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    const/4 v5, 0x3

    .line 22
    filled-new-array {v4, v5}, [I

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    const-string v7, "ISO-8859-1"

    .line 27
    .line 28
    filled-new-array {v7}, [Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    const-string v8, "ISO8859_1"

    .line 33
    .line 34
    invoke-direct {v3, v8, v4, v6, v7}, Lfh/c;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sput-object v3, Lfh/c;->ISO8859_1:Lfh/c;

    .line 38
    .line 39
    move-object v4, v3

    .line 40
    new-instance v3, Lfh/c;

    .line 41
    .line 42
    const-string v6, "ISO-8859-2"

    .line 43
    .line 44
    filled-new-array {v6}, [Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    const-string v7, "ISO8859_2"

    .line 49
    .line 50
    const/4 v8, 0x4

    .line 51
    invoke-direct {v3, v7, v2, v8, v6}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    sput-object v3, Lfh/c;->ISO8859_2:Lfh/c;

    .line 55
    .line 56
    move-object v2, v4

    .line 57
    new-instance v4, Lfh/c;

    .line 58
    .line 59
    const-string v6, "ISO-8859-3"

    .line 60
    .line 61
    filled-new-array {v6}, [Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    const-string v7, "ISO8859_3"

    .line 66
    .line 67
    const/4 v9, 0x5

    .line 68
    invoke-direct {v4, v7, v5, v9, v6}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v4, Lfh/c;->ISO8859_3:Lfh/c;

    .line 72
    .line 73
    new-instance v5, Lfh/c;

    .line 74
    .line 75
    const-string v6, "ISO-8859-4"

    .line 76
    .line 77
    filled-new-array {v6}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    const-string v7, "ISO8859_4"

    .line 82
    .line 83
    const/4 v10, 0x6

    .line 84
    invoke-direct {v5, v7, v8, v10, v6}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    sput-object v5, Lfh/c;->ISO8859_4:Lfh/c;

    .line 88
    .line 89
    new-instance v6, Lfh/c;

    .line 90
    .line 91
    const-string v7, "ISO-8859-5"

    .line 92
    .line 93
    filled-new-array {v7}, [Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    const-string v8, "ISO8859_5"

    .line 98
    .line 99
    const/4 v11, 0x7

    .line 100
    invoke-direct {v6, v8, v9, v11, v7}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    sput-object v6, Lfh/c;->ISO8859_5:Lfh/c;

    .line 104
    .line 105
    new-instance v7, Lfh/c;

    .line 106
    .line 107
    const-string v8, "ISO-8859-7"

    .line 108
    .line 109
    filled-new-array {v8}, [Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    const-string v9, "ISO8859_7"

    .line 114
    .line 115
    const/16 v12, 0x9

    .line 116
    .line 117
    invoke-direct {v7, v9, v10, v12, v8}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sput-object v7, Lfh/c;->ISO8859_7:Lfh/c;

    .line 121
    .line 122
    new-instance v8, Lfh/c;

    .line 123
    .line 124
    const-string v9, "ISO-8859-9"

    .line 125
    .line 126
    filled-new-array {v9}, [Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    const-string v10, "ISO8859_9"

    .line 131
    .line 132
    const/16 v13, 0xb

    .line 133
    .line 134
    invoke-direct {v8, v10, v11, v13, v9}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    sput-object v8, Lfh/c;->ISO8859_9:Lfh/c;

    .line 138
    .line 139
    new-instance v9, Lfh/c;

    .line 140
    .line 141
    const-string v10, "ISO-8859-13"

    .line 142
    .line 143
    filled-new-array {v10}, [Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    const-string v11, "ISO8859_13"

    .line 148
    .line 149
    const/16 v14, 0x8

    .line 150
    .line 151
    const/16 v15, 0xf

    .line 152
    .line 153
    invoke-direct {v9, v11, v14, v15, v10}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    sput-object v9, Lfh/c;->ISO8859_13:Lfh/c;

    .line 157
    .line 158
    new-instance v10, Lfh/c;

    .line 159
    .line 160
    const-string v11, "ISO-8859-15"

    .line 161
    .line 162
    filled-new-array {v11}, [Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v11

    .line 166
    const-string v14, "ISO8859_15"

    .line 167
    .line 168
    const/16 v0, 0x11

    .line 169
    .line 170
    invoke-direct {v10, v14, v12, v0, v11}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    sput-object v10, Lfh/c;->ISO8859_15:Lfh/c;

    .line 174
    .line 175
    new-instance v11, Lfh/c;

    .line 176
    .line 177
    const-string v12, "ISO-8859-16"

    .line 178
    .line 179
    filled-new-array {v12}, [Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v12

    .line 183
    const-string v14, "ISO8859_16"

    .line 184
    .line 185
    const/16 v0, 0xa

    .line 186
    .line 187
    const/16 v15, 0x12

    .line 188
    .line 189
    invoke-direct {v11, v14, v0, v15, v12}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    sput-object v11, Lfh/c;->ISO8859_16:Lfh/c;

    .line 193
    .line 194
    new-instance v12, Lfh/c;

    .line 195
    .line 196
    const-string v0, "Shift_JIS"

    .line 197
    .line 198
    filled-new-array {v0}, [Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    const-string v14, "SJIS"

    .line 203
    .line 204
    const/16 v15, 0x14

    .line 205
    .line 206
    invoke-direct {v12, v14, v13, v15, v0}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    sput-object v12, Lfh/c;->SJIS:Lfh/c;

    .line 210
    .line 211
    new-instance v13, Lfh/c;

    .line 212
    .line 213
    const-string v0, "windows-1250"

    .line 214
    .line 215
    filled-new-array {v0}, [Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    const-string v14, "Cp1250"

    .line 220
    .line 221
    const/16 v15, 0xc

    .line 222
    .line 223
    move-object/from16 v20, v1

    .line 224
    .line 225
    const/16 v1, 0x15

    .line 226
    .line 227
    invoke-direct {v13, v14, v15, v1, v0}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    sput-object v13, Lfh/c;->Cp1250:Lfh/c;

    .line 231
    .line 232
    new-instance v14, Lfh/c;

    .line 233
    .line 234
    const-string v0, "windows-1251"

    .line 235
    .line 236
    filled-new-array {v0}, [Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    const-string v15, "Cp1251"

    .line 241
    .line 242
    const/16 v1, 0xd

    .line 243
    .line 244
    move-object/from16 v22, v2

    .line 245
    .line 246
    const/16 v2, 0x16

    .line 247
    .line 248
    invoke-direct {v14, v15, v1, v2, v0}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    sput-object v14, Lfh/c;->Cp1251:Lfh/c;

    .line 252
    .line 253
    new-instance v15, Lfh/c;

    .line 254
    .line 255
    const-string v0, "windows-1252"

    .line 256
    .line 257
    filled-new-array {v0}, [Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    const-string v1, "Cp1252"

    .line 262
    .line 263
    const/16 v2, 0xe

    .line 264
    .line 265
    move-object/from16 v24, v3

    .line 266
    .line 267
    const/16 v3, 0x17

    .line 268
    .line 269
    invoke-direct {v15, v1, v2, v3, v0}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    sput-object v15, Lfh/c;->Cp1252:Lfh/c;

    .line 273
    .line 274
    new-instance v0, Lfh/c;

    .line 275
    .line 276
    const-string v1, "windows-1256"

    .line 277
    .line 278
    filled-new-array {v1}, [Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    const-string v2, "Cp1256"

    .line 283
    .line 284
    const/16 v3, 0x18

    .line 285
    .line 286
    move-object/from16 v25, v4

    .line 287
    .line 288
    const/16 v4, 0xf

    .line 289
    .line 290
    invoke-direct {v0, v2, v4, v3, v1}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    sput-object v0, Lfh/c;->Cp1256:Lfh/c;

    .line 294
    .line 295
    new-instance v1, Lfh/c;

    .line 296
    .line 297
    const-string v2, "UTF-16BE"

    .line 298
    .line 299
    const-string v3, "UnicodeBig"

    .line 300
    .line 301
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    const-string v3, "UnicodeBigUnmarked"

    .line 306
    .line 307
    const/16 v4, 0x10

    .line 308
    .line 309
    move-object/from16 v17, v0

    .line 310
    .line 311
    const/16 v0, 0x19

    .line 312
    .line 313
    invoke-direct {v1, v3, v4, v0, v2}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    sput-object v1, Lfh/c;->UnicodeBigUnmarked:Lfh/c;

    .line 317
    .line 318
    new-instance v0, Lfh/c;

    .line 319
    .line 320
    const-string v2, "UTF-8"

    .line 321
    .line 322
    filled-new-array {v2}, [Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    const-string v3, "UTF8"

    .line 327
    .line 328
    const/16 v4, 0x1a

    .line 329
    .line 330
    move-object/from16 v26, v1

    .line 331
    .line 332
    const/16 v1, 0x11

    .line 333
    .line 334
    invoke-direct {v0, v3, v1, v4, v2}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    sput-object v0, Lfh/c;->UTF8:Lfh/c;

    .line 338
    .line 339
    new-instance v1, Lfh/c;

    .line 340
    .line 341
    const/16 v2, 0x1b

    .line 342
    .line 343
    const/16 v3, 0xaa

    .line 344
    .line 345
    filled-new-array {v2, v3}, [I

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    const-string v3, "US-ASCII"

    .line 350
    .line 351
    filled-new-array {v3}, [Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    const-string v4, "ASCII"

    .line 356
    .line 357
    move-object/from16 v16, v0

    .line 358
    .line 359
    const/16 v0, 0x12

    .line 360
    .line 361
    invoke-direct {v1, v4, v0, v2, v3}, Lfh/c;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    sput-object v1, Lfh/c;->ASCII:Lfh/c;

    .line 365
    .line 366
    new-instance v0, Lfh/c;

    .line 367
    .line 368
    const/16 v2, 0x1c

    .line 369
    .line 370
    filled-new-array {v2}, [I

    .line 371
    .line 372
    .line 373
    move-result-object v2

    .line 374
    const/4 v3, 0x0

    .line 375
    new-array v4, v3, [Ljava/lang/String;

    .line 376
    .line 377
    const-string v3, "Big5"

    .line 378
    .line 379
    move-object/from16 v18, v1

    .line 380
    .line 381
    const/16 v1, 0x13

    .line 382
    .line 383
    invoke-direct {v0, v3, v1, v2, v4}, Lfh/c;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    sput-object v0, Lfh/c;->Big5:Lfh/c;

    .line 387
    .line 388
    new-instance v1, Lfh/c;

    .line 389
    .line 390
    const-string v2, "EUC_CN"

    .line 391
    .line 392
    const-string v3, "GBK"

    .line 393
    .line 394
    const-string v4, "GB2312"

    .line 395
    .line 396
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v2

    .line 400
    const-string v3, "GB18030"

    .line 401
    .line 402
    const/16 v4, 0x1d

    .line 403
    .line 404
    move-object/from16 v27, v0

    .line 405
    .line 406
    const/16 v0, 0x14

    .line 407
    .line 408
    invoke-direct {v1, v3, v0, v4, v2}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    sput-object v1, Lfh/c;->GB18030:Lfh/c;

    .line 412
    .line 413
    new-instance v0, Lfh/c;

    .line 414
    .line 415
    const-string v2, "EUC-KR"

    .line 416
    .line 417
    filled-new-array {v2}, [Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v2

    .line 421
    const-string v3, "EUC_KR"

    .line 422
    .line 423
    const/16 v4, 0x1e

    .line 424
    .line 425
    move-object/from16 v19, v1

    .line 426
    .line 427
    const/16 v1, 0x15

    .line 428
    .line 429
    invoke-direct {v0, v3, v1, v4, v2}, Lfh/c;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    sput-object v0, Lfh/c;->EUC_KR:Lfh/c;

    .line 433
    .line 434
    move-object/from16 v21, v19

    .line 435
    .line 436
    move-object/from16 v1, v20

    .line 437
    .line 438
    move-object/from16 v2, v22

    .line 439
    .line 440
    move-object/from16 v3, v24

    .line 441
    .line 442
    move-object/from16 v4, v25

    .line 443
    .line 444
    move-object/from16 v20, v27

    .line 445
    .line 446
    const/16 v23, 0x0

    .line 447
    .line 448
    move-object/from16 v22, v0

    .line 449
    .line 450
    move-object/from16 v19, v18

    .line 451
    .line 452
    move-object/from16 v18, v16

    .line 453
    .line 454
    move-object/from16 v16, v17

    .line 455
    .line 456
    move-object/from16 v17, v26

    .line 457
    .line 458
    filled-new-array/range {v1 .. v22}, [Lfh/c;

    .line 459
    .line 460
    .line 461
    move-result-object v0

    .line 462
    sput-object v0, Lfh/c;->$VALUES:[Lfh/c;

    .line 463
    .line 464
    new-instance v0, Ljava/util/HashMap;

    .line 465
    .line 466
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 467
    .line 468
    .line 469
    sput-object v0, Lfh/c;->VALUE_TO_ECI:Ljava/util/Map;

    .line 470
    .line 471
    new-instance v0, Ljava/util/HashMap;

    .line 472
    .line 473
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 474
    .line 475
    .line 476
    sput-object v0, Lfh/c;->NAME_TO_ECI:Ljava/util/Map;

    .line 477
    .line 478
    invoke-static {}, Lfh/c;->values()[Lfh/c;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    array-length v1, v0

    .line 483
    move/from16 v3, v23

    .line 484
    .line 485
    :goto_0
    if-ge v3, v1, :cond_2

    .line 486
    .line 487
    aget-object v2, v0, v3

    .line 488
    .line 489
    iget-object v4, v2, Lfh/c;->values:[I

    .line 490
    .line 491
    array-length v5, v4

    .line 492
    move/from16 v6, v23

    .line 493
    .line 494
    :goto_1
    if-ge v6, v5, :cond_0

    .line 495
    .line 496
    aget v7, v4, v6

    .line 497
    .line 498
    sget-object v8, Lfh/c;->VALUE_TO_ECI:Ljava/util/Map;

    .line 499
    .line 500
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 501
    .line 502
    .line 503
    move-result-object v7

    .line 504
    invoke-interface {v8, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    add-int/lit8 v6, v6, 0x1

    .line 508
    .line 509
    goto :goto_1

    .line 510
    :cond_0
    sget-object v4, Lfh/c;->NAME_TO_ECI:Ljava/util/Map;

    .line 511
    .line 512
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v5

    .line 516
    invoke-interface {v4, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    iget-object v4, v2, Lfh/c;->otherEncodingNames:[Ljava/lang/String;

    .line 520
    .line 521
    array-length v5, v4

    .line 522
    move/from16 v6, v23

    .line 523
    .line 524
    :goto_2
    if-ge v6, v5, :cond_1

    .line 525
    .line 526
    aget-object v7, v4, v6

    .line 527
    .line 528
    sget-object v8, Lfh/c;->NAME_TO_ECI:Ljava/util/Map;

    .line 529
    .line 530
    invoke-interface {v8, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    add-int/lit8 v6, v6, 0x1

    .line 534
    .line 535
    goto :goto_2

    .line 536
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 537
    .line 538
    goto :goto_0

    .line 539
    :cond_2
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public varargs constructor <init>(Ljava/lang/String;II[Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I[",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    filled-new-array {p3}, [I

    move-result-object p1

    iput-object p1, p0, Lfh/c;->values:[I

    .line 3
    iput-object p4, p0, Lfh/c;->otherEncodingNames:[Ljava/lang/String;

    return-void
.end method

.method public varargs constructor <init>(Ljava/lang/String;I[I[Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I[",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 5
    iput-object p3, p0, Lfh/c;->values:[I

    .line 6
    iput-object p4, p0, Lfh/c;->otherEncodingNames:[Ljava/lang/String;

    return-void
.end method

.method public static a(Ljava/nio/charset/Charset;)Lfh/c;
    .locals 1

    .line 1
    sget-object v0, Lfh/c;->NAME_TO_ECI:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lfh/c;

    .line 12
    .line 13
    return-object p0
.end method

.method public static e(Ljava/lang/String;)Lfh/c;
    .locals 1

    .line 1
    sget-object v0, Lfh/c;->NAME_TO_ECI:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lfh/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lfh/c;
    .locals 1

    .line 1
    const-class v0, Lfh/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lfh/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lfh/c;
    .locals 1

    .line 1
    sget-object v0, Lfh/c;->$VALUES:[Lfh/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lfh/c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lfh/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final g()I
    .locals 1

    .line 1
    iget-object p0, p0, Lfh/c;->values:[I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    aget p0, p0, v0

    .line 5
    .line 6
    return p0
.end method
