.class public final LU2/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU2/a$b;,
        LU2/a$f;,
        LU2/a$d;,
        LU2/a$c;,
        LU2/a$e;
    }
.end annotation


# static fields
.field public static final A:[B

.field public static final B:[B

.field public static final C:[B

.field public static final D:[Ljava/lang/String;

.field public static final E:[I

.field public static final F:[B

.field public static final G:LU2/a$d;

.field public static final H:[[LU2/a$d;

.field public static final I:[LU2/a$d;

.field public static final J:[Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "LU2/a$d;",
            ">;"
        }
    .end annotation
.end field

.field public static final K:[Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LU2/a$d;",
            ">;"
        }
    .end annotation
.end field

.field public static final L:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final M:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final N:Ljava/nio/charset/Charset;

.field public static final O:[B

.field public static final P:[B

.field public static final l:Z

.field public static final m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final o:[I

.field public static final p:[I

.field public static final q:[B

.field public static final r:[B

.field public static final s:[B

.field public static final t:[B

.field public static final u:[B

.field public static final v:[B

.field public static final w:[B

.field public static final x:[B

.field public static final y:[B

.field public static final z:[B


# instance fields
.field public final a:Ljava/io/FileDescriptor;

.field public final b:Landroid/content/res/AssetManager$AssetInputStream;

.field public c:I

.field public final d:[Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LU2/a$c;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/HashSet;

.field public f:Ljava/nio/ByteOrder;

.field public g:Z

.field public h:I

.field public i:I

.field public j:I

.field public k:I


# direct methods
.method static constructor <clinit>()V
    .locals 145

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "ExifInterface"

    .line 7
    .line 8
    invoke-static {v2, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    sput-boolean v2, LU2/a;->l:Z

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/4 v4, 0x6

    .line 20
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    const/16 v6, 0x8

    .line 25
    .line 26
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    filled-new-array {v3, v5, v1, v7}, [Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    sput-object v5, LU2/a;->m:Ljava/util/List;

    .line 39
    .line 40
    const/4 v5, 0x2

    .line 41
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    const/4 v9, 0x7

    .line 46
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v10

    .line 50
    const/4 v11, 0x4

    .line 51
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v12

    .line 55
    const/4 v13, 0x5

    .line 56
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v14

    .line 60
    filled-new-array {v8, v10, v12, v14}, [Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v12

    .line 64
    invoke-static {v12}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v12

    .line 68
    sput-object v12, LU2/a;->n:Ljava/util/List;

    .line 69
    .line 70
    filled-new-array {v6, v6, v6}, [I

    .line 71
    .line 72
    .line 73
    move-result-object v12

    .line 74
    sput-object v12, LU2/a;->o:[I

    .line 75
    .line 76
    filled-new-array {v6}, [I

    .line 77
    .line 78
    .line 79
    move-result-object v12

    .line 80
    sput-object v12, LU2/a;->p:[I

    .line 81
    .line 82
    new-array v12, v0, [B

    .line 83
    .line 84
    fill-array-data v12, :array_0

    .line 85
    .line 86
    .line 87
    sput-object v12, LU2/a;->q:[B

    .line 88
    .line 89
    new-array v12, v11, [B

    .line 90
    .line 91
    fill-array-data v12, :array_1

    .line 92
    .line 93
    .line 94
    sput-object v12, LU2/a;->r:[B

    .line 95
    .line 96
    new-array v12, v11, [B

    .line 97
    .line 98
    fill-array-data v12, :array_2

    .line 99
    .line 100
    .line 101
    sput-object v12, LU2/a;->s:[B

    .line 102
    .line 103
    new-array v12, v11, [B

    .line 104
    .line 105
    fill-array-data v12, :array_3

    .line 106
    .line 107
    .line 108
    sput-object v12, LU2/a;->t:[B

    .line 109
    .line 110
    new-array v15, v4, [B

    .line 111
    .line 112
    fill-array-data v15, :array_4

    .line 113
    .line 114
    .line 115
    sput-object v15, LU2/a;->u:[B

    .line 116
    .line 117
    const/16 v15, 0xa

    .line 118
    .line 119
    new-array v12, v15, [B

    .line 120
    .line 121
    fill-array-data v12, :array_5

    .line 122
    .line 123
    .line 124
    sput-object v12, LU2/a;->v:[B

    .line 125
    .line 126
    new-array v12, v6, [B

    .line 127
    .line 128
    fill-array-data v12, :array_6

    .line 129
    .line 130
    .line 131
    sput-object v12, LU2/a;->w:[B

    .line 132
    .line 133
    new-array v12, v11, [B

    .line 134
    .line 135
    fill-array-data v12, :array_7

    .line 136
    .line 137
    .line 138
    sput-object v12, LU2/a;->x:[B

    .line 139
    .line 140
    new-array v12, v11, [B

    .line 141
    .line 142
    fill-array-data v12, :array_8

    .line 143
    .line 144
    .line 145
    sput-object v12, LU2/a;->y:[B

    .line 146
    .line 147
    new-array v12, v11, [B

    .line 148
    .line 149
    fill-array-data v12, :array_9

    .line 150
    .line 151
    .line 152
    sput-object v12, LU2/a;->z:[B

    .line 153
    .line 154
    new-array v12, v11, [B

    .line 155
    .line 156
    fill-array-data v12, :array_a

    .line 157
    .line 158
    .line 159
    sput-object v12, LU2/a;->A:[B

    .line 160
    .line 161
    new-array v12, v11, [B

    .line 162
    .line 163
    fill-array-data v12, :array_b

    .line 164
    .line 165
    .line 166
    sput-object v12, LU2/a;->B:[B

    .line 167
    .line 168
    new-array v12, v11, [B

    .line 169
    .line 170
    fill-array-data v12, :array_c

    .line 171
    .line 172
    .line 173
    sput-object v12, LU2/a;->C:[B

    .line 174
    .line 175
    const-string v12, "VP8X"

    .line 176
    .line 177
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 178
    .line 179
    .line 180
    move-result-object v15

    .line 181
    invoke-virtual {v12, v15}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 182
    .line 183
    .line 184
    const-string v12, "VP8L"

    .line 185
    .line 186
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 187
    .line 188
    .line 189
    move-result-object v15

    .line 190
    invoke-virtual {v12, v15}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 191
    .line 192
    .line 193
    const-string v12, "VP8 "

    .line 194
    .line 195
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 196
    .line 197
    .line 198
    move-result-object v15

    .line 199
    invoke-virtual {v12, v15}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 200
    .line 201
    .line 202
    const-string v12, "ANIM"

    .line 203
    .line 204
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 205
    .line 206
    .line 207
    move-result-object v15

    .line 208
    invoke-virtual {v12, v15}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 209
    .line 210
    .line 211
    const-string v12, "ANMF"

    .line 212
    .line 213
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 214
    .line 215
    .line 216
    move-result-object v15

    .line 217
    invoke-virtual {v12, v15}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 218
    .line 219
    .line 220
    const-string v27, "SRATIONAL"

    .line 221
    .line 222
    const-string v28, "SINGLE"

    .line 223
    .line 224
    const-string v17, ""

    .line 225
    .line 226
    const-string v18, "BYTE"

    .line 227
    .line 228
    const-string v19, "STRING"

    .line 229
    .line 230
    const-string v20, "USHORT"

    .line 231
    .line 232
    const-string v21, "ULONG"

    .line 233
    .line 234
    const-string v22, "URATIONAL"

    .line 235
    .line 236
    const-string v23, "SBYTE"

    .line 237
    .line 238
    const-string v24, "UNDEFINED"

    .line 239
    .line 240
    const-string v25, "SSHORT"

    .line 241
    .line 242
    const-string v26, "SLONG"

    .line 243
    .line 244
    const-string v29, "DOUBLE"

    .line 245
    .line 246
    const-string v30, "IFD"

    .line 247
    .line 248
    filled-new-array/range {v17 .. v30}, [Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v12

    .line 252
    sput-object v12, LU2/a;->D:[Ljava/lang/String;

    .line 253
    .line 254
    const/16 v12, 0xe

    .line 255
    .line 256
    new-array v15, v12, [I

    .line 257
    .line 258
    fill-array-data v15, :array_d

    .line 259
    .line 260
    .line 261
    sput-object v15, LU2/a;->E:[I

    .line 262
    .line 263
    new-array v15, v6, [B

    .line 264
    .line 265
    fill-array-data v15, :array_e

    .line 266
    .line 267
    .line 268
    sput-object v15, LU2/a;->F:[B

    .line 269
    .line 270
    new-instance v15, LU2/a$d;

    .line 271
    .line 272
    const-string v12, "NewSubfileType"

    .line 273
    .line 274
    const/16 v6, 0xfe

    .line 275
    .line 276
    invoke-direct {v15, v12, v6, v11}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 277
    .line 278
    .line 279
    new-instance v6, LU2/a$d;

    .line 280
    .line 281
    const-string v2, "SubfileType"

    .line 282
    .line 283
    const/16 v9, 0xff

    .line 284
    .line 285
    invoke-direct {v6, v2, v9, v11}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 286
    .line 287
    .line 288
    new-instance v9, LU2/a$d;

    .line 289
    .line 290
    const-string v4, "ImageWidth"

    .line 291
    .line 292
    const/16 v13, 0x100

    .line 293
    .line 294
    invoke-direct {v9, v13, v0, v4, v11}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 295
    .line 296
    .line 297
    new-instance v4, LU2/a$d;

    .line 298
    .line 299
    const-string v13, "ImageLength"

    .line 300
    .line 301
    const/16 v5, 0x101

    .line 302
    .line 303
    invoke-direct {v4, v5, v0, v13, v11}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 304
    .line 305
    .line 306
    new-instance v13, LU2/a$d;

    .line 307
    .line 308
    const-string v5, "BitsPerSample"

    .line 309
    .line 310
    const/16 v11, 0x102

    .line 311
    .line 312
    invoke-direct {v13, v5, v11, v0}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 313
    .line 314
    .line 315
    new-instance v11, LU2/a$d;

    .line 316
    .line 317
    move-object/from16 v20, v4

    .line 318
    .line 319
    const-string v4, "Compression"

    .line 320
    .line 321
    move-object/from16 v18, v6

    .line 322
    .line 323
    const/16 v6, 0x103

    .line 324
    .line 325
    invoke-direct {v11, v4, v6, v0}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 326
    .line 327
    .line 328
    new-instance v6, LU2/a$d;

    .line 329
    .line 330
    move-object/from16 v19, v9

    .line 331
    .line 332
    const-string v9, "PhotometricInterpretation"

    .line 333
    .line 334
    move-object/from16 v22, v11

    .line 335
    .line 336
    const/16 v11, 0x106

    .line 337
    .line 338
    invoke-direct {v6, v9, v11, v0}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 339
    .line 340
    .line 341
    new-instance v11, LU2/a$d;

    .line 342
    .line 343
    const-string v0, "ImageDescription"

    .line 344
    .line 345
    move-object/from16 v23, v6

    .line 346
    .line 347
    const/16 v6, 0x10e

    .line 348
    .line 349
    move-object/from16 v21, v13

    .line 350
    .line 351
    const/4 v13, 0x2

    .line 352
    invoke-direct {v11, v0, v6, v13}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 353
    .line 354
    .line 355
    new-instance v6, LU2/a$d;

    .line 356
    .line 357
    move-object/from16 v24, v11

    .line 358
    .line 359
    const-string v11, "Make"

    .line 360
    .line 361
    move-object/from16 v17, v15

    .line 362
    .line 363
    const/16 v15, 0x10f

    .line 364
    .line 365
    invoke-direct {v6, v11, v15, v13}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 366
    .line 367
    .line 368
    new-instance v15, LU2/a$d;

    .line 369
    .line 370
    move-object/from16 v25, v6

    .line 371
    .line 372
    const-string v6, "Model"

    .line 373
    .line 374
    move-object/from16 v64, v7

    .line 375
    .line 376
    const/16 v7, 0x110

    .line 377
    .line 378
    invoke-direct {v15, v6, v7, v13}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 379
    .line 380
    .line 381
    new-instance v7, LU2/a$d;

    .line 382
    .line 383
    const-string v13, "StripOffsets"

    .line 384
    .line 385
    move-object/from16 v26, v15

    .line 386
    .line 387
    const/16 v15, 0x111

    .line 388
    .line 389
    move-object/from16 v66, v1

    .line 390
    .line 391
    move-object/from16 v65, v10

    .line 392
    .line 393
    const/4 v1, 0x4

    .line 394
    const/4 v10, 0x3

    .line 395
    invoke-direct {v7, v15, v10, v13, v1}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 396
    .line 397
    .line 398
    new-instance v1, LU2/a$d;

    .line 399
    .line 400
    const-string v15, "Orientation"

    .line 401
    .line 402
    move-object/from16 v27, v7

    .line 403
    .line 404
    const/16 v7, 0x112

    .line 405
    .line 406
    invoke-direct {v1, v15, v7, v10}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 407
    .line 408
    .line 409
    new-instance v7, LU2/a$d;

    .line 410
    .line 411
    const-string v15, "SamplesPerPixel"

    .line 412
    .line 413
    move-object/from16 v28, v1

    .line 414
    .line 415
    const/16 v1, 0x115

    .line 416
    .line 417
    invoke-direct {v7, v15, v1, v10}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 418
    .line 419
    .line 420
    new-instance v1, LU2/a$d;

    .line 421
    .line 422
    const-string v15, "RowsPerStrip"

    .line 423
    .line 424
    move-object/from16 v29, v7

    .line 425
    .line 426
    const/16 v7, 0x116

    .line 427
    .line 428
    move-object/from16 v67, v8

    .line 429
    .line 430
    const/4 v8, 0x4

    .line 431
    invoke-direct {v1, v7, v10, v15, v8}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 432
    .line 433
    .line 434
    new-instance v7, LU2/a$d;

    .line 435
    .line 436
    const-string v15, "StripByteCounts"

    .line 437
    .line 438
    move-object/from16 v30, v1

    .line 439
    .line 440
    const/16 v1, 0x117

    .line 441
    .line 442
    invoke-direct {v7, v1, v10, v15, v8}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 443
    .line 444
    .line 445
    new-instance v1, LU2/a$d;

    .line 446
    .line 447
    const-string v8, "XResolution"

    .line 448
    .line 449
    const/16 v10, 0x11a

    .line 450
    .line 451
    const/4 v15, 0x5

    .line 452
    invoke-direct {v1, v8, v10, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 453
    .line 454
    .line 455
    new-instance v8, LU2/a$d;

    .line 456
    .line 457
    const-string v10, "YResolution"

    .line 458
    .line 459
    move-object/from16 v32, v1

    .line 460
    .line 461
    const/16 v1, 0x11b

    .line 462
    .line 463
    invoke-direct {v8, v10, v1, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 464
    .line 465
    .line 466
    new-instance v1, LU2/a$d;

    .line 467
    .line 468
    const-string v10, "PlanarConfiguration"

    .line 469
    .line 470
    const/16 v15, 0x11c

    .line 471
    .line 472
    move-object/from16 v31, v7

    .line 473
    .line 474
    const/4 v7, 0x3

    .line 475
    invoke-direct {v1, v10, v15, v7}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 476
    .line 477
    .line 478
    new-instance v10, LU2/a$d;

    .line 479
    .line 480
    const-string v15, "ResolutionUnit"

    .line 481
    .line 482
    move-object/from16 v34, v1

    .line 483
    .line 484
    const/16 v1, 0x128

    .line 485
    .line 486
    invoke-direct {v10, v15, v1, v7}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 487
    .line 488
    .line 489
    new-instance v1, LU2/a$d;

    .line 490
    .line 491
    const-string v15, "TransferFunction"

    .line 492
    .line 493
    move-object/from16 v33, v8

    .line 494
    .line 495
    const/16 v8, 0x12d

    .line 496
    .line 497
    invoke-direct {v1, v15, v8, v7}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 498
    .line 499
    .line 500
    new-instance v7, LU2/a$d;

    .line 501
    .line 502
    const-string v8, "Software"

    .line 503
    .line 504
    const/16 v15, 0x131

    .line 505
    .line 506
    move-object/from16 v36, v1

    .line 507
    .line 508
    const/4 v1, 0x2

    .line 509
    invoke-direct {v7, v8, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 510
    .line 511
    .line 512
    new-instance v8, LU2/a$d;

    .line 513
    .line 514
    const-string v15, "DateTime"

    .line 515
    .line 516
    move-object/from16 v37, v7

    .line 517
    .line 518
    const/16 v7, 0x132

    .line 519
    .line 520
    invoke-direct {v8, v15, v7, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 521
    .line 522
    .line 523
    new-instance v7, LU2/a$d;

    .line 524
    .line 525
    const-string v15, "Artist"

    .line 526
    .line 527
    move-object/from16 v38, v8

    .line 528
    .line 529
    const/16 v8, 0x13b

    .line 530
    .line 531
    invoke-direct {v7, v15, v8, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 532
    .line 533
    .line 534
    new-instance v1, LU2/a$d;

    .line 535
    .line 536
    const-string v8, "WhitePoint"

    .line 537
    .line 538
    const/16 v15, 0x13e

    .line 539
    .line 540
    move-object/from16 v39, v7

    .line 541
    .line 542
    const/4 v7, 0x5

    .line 543
    invoke-direct {v1, v8, v15, v7}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 544
    .line 545
    .line 546
    new-instance v8, LU2/a$d;

    .line 547
    .line 548
    const-string v15, "PrimaryChromaticities"

    .line 549
    .line 550
    move-object/from16 v40, v1

    .line 551
    .line 552
    const/16 v1, 0x13f

    .line 553
    .line 554
    invoke-direct {v8, v15, v1, v7}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 555
    .line 556
    .line 557
    new-instance v1, LU2/a$d;

    .line 558
    .line 559
    const-string v7, "SubIFDPointer"

    .line 560
    .line 561
    const/16 v15, 0x14a

    .line 562
    .line 563
    move-object/from16 v41, v8

    .line 564
    .line 565
    const/4 v8, 0x4

    .line 566
    invoke-direct {v1, v7, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 567
    .line 568
    .line 569
    new-instance v15, LU2/a$d;

    .line 570
    .line 571
    move-object/from16 v42, v1

    .line 572
    .line 573
    const-string v1, "JPEGInterchangeFormat"

    .line 574
    .line 575
    move-object/from16 v35, v10

    .line 576
    .line 577
    const/16 v10, 0x201

    .line 578
    .line 579
    invoke-direct {v15, v1, v10, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 580
    .line 581
    .line 582
    new-instance v1, LU2/a$d;

    .line 583
    .line 584
    const-string v10, "JPEGInterchangeFormatLength"

    .line 585
    .line 586
    move-object/from16 v43, v15

    .line 587
    .line 588
    const/16 v15, 0x202

    .line 589
    .line 590
    invoke-direct {v1, v10, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 591
    .line 592
    .line 593
    new-instance v8, LU2/a$d;

    .line 594
    .line 595
    const-string v10, "YCbCrCoefficients"

    .line 596
    .line 597
    const/16 v15, 0x211

    .line 598
    .line 599
    move-object/from16 v44, v1

    .line 600
    .line 601
    const/4 v1, 0x5

    .line 602
    invoke-direct {v8, v10, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 603
    .line 604
    .line 605
    new-instance v1, LU2/a$d;

    .line 606
    .line 607
    const-string v10, "YCbCrSubSampling"

    .line 608
    .line 609
    const/16 v15, 0x212

    .line 610
    .line 611
    move-object/from16 v45, v8

    .line 612
    .line 613
    const/4 v8, 0x3

    .line 614
    invoke-direct {v1, v10, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 615
    .line 616
    .line 617
    new-instance v10, LU2/a$d;

    .line 618
    .line 619
    const-string v15, "YCbCrPositioning"

    .line 620
    .line 621
    move-object/from16 v46, v1

    .line 622
    .line 623
    const/16 v1, 0x213

    .line 624
    .line 625
    invoke-direct {v10, v15, v1, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 626
    .line 627
    .line 628
    new-instance v1, LU2/a$d;

    .line 629
    .line 630
    const-string v8, "ReferenceBlackWhite"

    .line 631
    .line 632
    const/16 v15, 0x214

    .line 633
    .line 634
    move-object/from16 v47, v10

    .line 635
    .line 636
    const/4 v10, 0x5

    .line 637
    invoke-direct {v1, v8, v15, v10}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 638
    .line 639
    .line 640
    new-instance v8, LU2/a$d;

    .line 641
    .line 642
    const-string v10, "Copyright"

    .line 643
    .line 644
    const v15, 0x8298

    .line 645
    .line 646
    .line 647
    move-object/from16 v48, v1

    .line 648
    .line 649
    const/4 v1, 0x2

    .line 650
    invoke-direct {v8, v10, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 651
    .line 652
    .line 653
    new-instance v1, LU2/a$d;

    .line 654
    .line 655
    const-string v10, "ExifIFDPointer"

    .line 656
    .line 657
    const v15, 0x8769

    .line 658
    .line 659
    .line 660
    move-object/from16 v49, v8

    .line 661
    .line 662
    const/4 v8, 0x4

    .line 663
    invoke-direct {v1, v10, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 664
    .line 665
    .line 666
    new-instance v15, LU2/a$d;

    .line 667
    .line 668
    move-object/from16 v50, v1

    .line 669
    .line 670
    const-string v1, "GPSInfoIFDPointer"

    .line 671
    .line 672
    move-object/from16 v68, v3

    .line 673
    .line 674
    const v3, 0x8825

    .line 675
    .line 676
    .line 677
    invoke-direct {v15, v1, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 678
    .line 679
    .line 680
    new-instance v3, LU2/a$d;

    .line 681
    .line 682
    move-object/from16 v51, v15

    .line 683
    .line 684
    const-string v15, "SensorTopBorder"

    .line 685
    .line 686
    invoke-direct {v3, v15, v8, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 687
    .line 688
    .line 689
    new-instance v15, LU2/a$d;

    .line 690
    .line 691
    move-object/from16 v52, v3

    .line 692
    .line 693
    const-string v3, "SensorLeftBorder"

    .line 694
    .line 695
    move-object/from16 v69, v14

    .line 696
    .line 697
    const/4 v14, 0x5

    .line 698
    invoke-direct {v15, v3, v14, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 699
    .line 700
    .line 701
    new-instance v3, LU2/a$d;

    .line 702
    .line 703
    const-string v14, "SensorBottomBorder"

    .line 704
    .line 705
    move-object/from16 v53, v15

    .line 706
    .line 707
    const/4 v15, 0x6

    .line 708
    invoke-direct {v3, v14, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 709
    .line 710
    .line 711
    new-instance v14, LU2/a$d;

    .line 712
    .line 713
    const-string v15, "SensorRightBorder"

    .line 714
    .line 715
    move-object/from16 v54, v3

    .line 716
    .line 717
    const/4 v3, 0x7

    .line 718
    invoke-direct {v14, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 719
    .line 720
    .line 721
    new-instance v8, LU2/a$d;

    .line 722
    .line 723
    const-string v15, "ISO"

    .line 724
    .line 725
    const/16 v3, 0x17

    .line 726
    .line 727
    move-object/from16 v55, v14

    .line 728
    .line 729
    const/4 v14, 0x3

    .line 730
    invoke-direct {v8, v15, v3, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 731
    .line 732
    .line 733
    new-instance v3, LU2/a$d;

    .line 734
    .line 735
    const-string v14, "JpgFromRaw"

    .line 736
    .line 737
    const/16 v15, 0x2e

    .line 738
    .line 739
    move-object/from16 v56, v8

    .line 740
    .line 741
    const/4 v8, 0x7

    .line 742
    invoke-direct {v3, v14, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 743
    .line 744
    .line 745
    new-instance v8, LU2/a$d;

    .line 746
    .line 747
    const-string v14, "Xmp"

    .line 748
    .line 749
    const/16 v15, 0x2bc

    .line 750
    .line 751
    move-object/from16 v57, v3

    .line 752
    .line 753
    const/4 v3, 0x1

    .line 754
    invoke-direct {v8, v14, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 755
    .line 756
    .line 757
    move-object/from16 v58, v8

    .line 758
    .line 759
    filled-new-array/range {v17 .. v58}, [LU2/a$d;

    .line 760
    .line 761
    .line 762
    move-result-object v70

    .line 763
    new-instance v3, LU2/a$d;

    .line 764
    .line 765
    const-string v8, "ExposureTime"

    .line 766
    .line 767
    const v14, 0x829a

    .line 768
    .line 769
    .line 770
    const/4 v15, 0x5

    .line 771
    invoke-direct {v3, v8, v14, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 772
    .line 773
    .line 774
    new-instance v8, LU2/a$d;

    .line 775
    .line 776
    const-string v14, "FNumber"

    .line 777
    .line 778
    move-object/from16 v71, v3

    .line 779
    .line 780
    const v3, 0x829d

    .line 781
    .line 782
    .line 783
    invoke-direct {v8, v14, v3, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 784
    .line 785
    .line 786
    new-instance v3, LU2/a$d;

    .line 787
    .line 788
    const-string v14, "ExposureProgram"

    .line 789
    .line 790
    const v15, 0x8822

    .line 791
    .line 792
    .line 793
    move-object/from16 v72, v8

    .line 794
    .line 795
    const/4 v8, 0x3

    .line 796
    invoke-direct {v3, v14, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 797
    .line 798
    .line 799
    new-instance v14, LU2/a$d;

    .line 800
    .line 801
    const-string v15, "SpectralSensitivity"

    .line 802
    .line 803
    const v8, 0x8824

    .line 804
    .line 805
    .line 806
    move-object/from16 v73, v3

    .line 807
    .line 808
    const/4 v3, 0x2

    .line 809
    invoke-direct {v14, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 810
    .line 811
    .line 812
    new-instance v3, LU2/a$d;

    .line 813
    .line 814
    const-string v8, "PhotographicSensitivity"

    .line 815
    .line 816
    const v15, 0x8827

    .line 817
    .line 818
    .line 819
    move-object/from16 v74, v14

    .line 820
    .line 821
    const/4 v14, 0x3

    .line 822
    invoke-direct {v3, v8, v15, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 823
    .line 824
    .line 825
    new-instance v8, LU2/a$d;

    .line 826
    .line 827
    const-string v15, "OECF"

    .line 828
    .line 829
    const v14, 0x8828

    .line 830
    .line 831
    .line 832
    move-object/from16 v75, v3

    .line 833
    .line 834
    const/4 v3, 0x7

    .line 835
    invoke-direct {v8, v15, v14, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 836
    .line 837
    .line 838
    new-instance v3, LU2/a$d;

    .line 839
    .line 840
    const-string v14, "SensitivityType"

    .line 841
    .line 842
    const v15, 0x8830

    .line 843
    .line 844
    .line 845
    move-object/from16 v76, v8

    .line 846
    .line 847
    const/4 v8, 0x3

    .line 848
    invoke-direct {v3, v14, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 849
    .line 850
    .line 851
    new-instance v8, LU2/a$d;

    .line 852
    .line 853
    const-string v14, "StandardOutputSensitivity"

    .line 854
    .line 855
    const v15, 0x8831

    .line 856
    .line 857
    .line 858
    move-object/from16 v77, v3

    .line 859
    .line 860
    const/4 v3, 0x4

    .line 861
    invoke-direct {v8, v14, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 862
    .line 863
    .line 864
    new-instance v14, LU2/a$d;

    .line 865
    .line 866
    const-string v15, "RecommendedExposureIndex"

    .line 867
    .line 868
    move-object/from16 v78, v8

    .line 869
    .line 870
    const v8, 0x8832

    .line 871
    .line 872
    .line 873
    invoke-direct {v14, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 874
    .line 875
    .line 876
    new-instance v8, LU2/a$d;

    .line 877
    .line 878
    const-string v15, "ISOSpeed"

    .line 879
    .line 880
    move-object/from16 v79, v14

    .line 881
    .line 882
    const v14, 0x8833

    .line 883
    .line 884
    .line 885
    invoke-direct {v8, v15, v14, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 886
    .line 887
    .line 888
    new-instance v14, LU2/a$d;

    .line 889
    .line 890
    const-string v15, "ISOSpeedLatitudeyyy"

    .line 891
    .line 892
    move-object/from16 v80, v8

    .line 893
    .line 894
    const v8, 0x8834

    .line 895
    .line 896
    .line 897
    invoke-direct {v14, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 898
    .line 899
    .line 900
    new-instance v8, LU2/a$d;

    .line 901
    .line 902
    const-string v15, "ISOSpeedLatitudezzz"

    .line 903
    .line 904
    move-object/from16 v81, v14

    .line 905
    .line 906
    const v14, 0x8835

    .line 907
    .line 908
    .line 909
    invoke-direct {v8, v15, v14, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 910
    .line 911
    .line 912
    new-instance v3, LU2/a$d;

    .line 913
    .line 914
    const-string v14, "ExifVersion"

    .line 915
    .line 916
    const v15, 0x9000

    .line 917
    .line 918
    .line 919
    move-object/from16 v82, v8

    .line 920
    .line 921
    const/4 v8, 0x2

    .line 922
    invoke-direct {v3, v14, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 923
    .line 924
    .line 925
    new-instance v14, LU2/a$d;

    .line 926
    .line 927
    const-string v15, "DateTimeOriginal"

    .line 928
    .line 929
    move-object/from16 v83, v3

    .line 930
    .line 931
    const v3, 0x9003

    .line 932
    .line 933
    .line 934
    invoke-direct {v14, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 935
    .line 936
    .line 937
    new-instance v3, LU2/a$d;

    .line 938
    .line 939
    const-string v15, "DateTimeDigitized"

    .line 940
    .line 941
    move-object/from16 v84, v14

    .line 942
    .line 943
    const v14, 0x9004

    .line 944
    .line 945
    .line 946
    invoke-direct {v3, v15, v14, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 947
    .line 948
    .line 949
    new-instance v14, LU2/a$d;

    .line 950
    .line 951
    const-string v15, "OffsetTime"

    .line 952
    .line 953
    move-object/from16 v85, v3

    .line 954
    .line 955
    const v3, 0x9010

    .line 956
    .line 957
    .line 958
    invoke-direct {v14, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 959
    .line 960
    .line 961
    new-instance v3, LU2/a$d;

    .line 962
    .line 963
    const-string v15, "OffsetTimeOriginal"

    .line 964
    .line 965
    move-object/from16 v86, v14

    .line 966
    .line 967
    const v14, 0x9011

    .line 968
    .line 969
    .line 970
    invoke-direct {v3, v15, v14, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 971
    .line 972
    .line 973
    new-instance v14, LU2/a$d;

    .line 974
    .line 975
    const-string v15, "OffsetTimeDigitized"

    .line 976
    .line 977
    move-object/from16 v87, v3

    .line 978
    .line 979
    const v3, 0x9012

    .line 980
    .line 981
    .line 982
    invoke-direct {v14, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 983
    .line 984
    .line 985
    new-instance v3, LU2/a$d;

    .line 986
    .line 987
    const-string v8, "ComponentsConfiguration"

    .line 988
    .line 989
    const v15, 0x9101

    .line 990
    .line 991
    .line 992
    move-object/from16 v88, v14

    .line 993
    .line 994
    const/4 v14, 0x7

    .line 995
    invoke-direct {v3, v8, v15, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 996
    .line 997
    .line 998
    new-instance v8, LU2/a$d;

    .line 999
    .line 1000
    const-string v14, "CompressedBitsPerPixel"

    .line 1001
    .line 1002
    const v15, 0x9102

    .line 1003
    .line 1004
    .line 1005
    move-object/from16 v89, v3

    .line 1006
    .line 1007
    const/4 v3, 0x5

    .line 1008
    invoke-direct {v8, v14, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1009
    .line 1010
    .line 1011
    new-instance v14, LU2/a$d;

    .line 1012
    .line 1013
    const-string v15, "ShutterSpeedValue"

    .line 1014
    .line 1015
    const v3, 0x9201

    .line 1016
    .line 1017
    .line 1018
    move-object/from16 v90, v8

    .line 1019
    .line 1020
    const/16 v8, 0xa

    .line 1021
    .line 1022
    invoke-direct {v14, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1023
    .line 1024
    .line 1025
    new-instance v3, LU2/a$d;

    .line 1026
    .line 1027
    const-string v15, "ApertureValue"

    .line 1028
    .line 1029
    const v8, 0x9202

    .line 1030
    .line 1031
    .line 1032
    move-object/from16 v91, v14

    .line 1033
    .line 1034
    const/4 v14, 0x5

    .line 1035
    invoke-direct {v3, v15, v8, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1036
    .line 1037
    .line 1038
    new-instance v8, LU2/a$d;

    .line 1039
    .line 1040
    const-string v14, "BrightnessValue"

    .line 1041
    .line 1042
    const v15, 0x9203

    .line 1043
    .line 1044
    .line 1045
    move-object/from16 v92, v3

    .line 1046
    .line 1047
    const/16 v3, 0xa

    .line 1048
    .line 1049
    invoke-direct {v8, v14, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1050
    .line 1051
    .line 1052
    new-instance v14, LU2/a$d;

    .line 1053
    .line 1054
    const-string v15, "ExposureBiasValue"

    .line 1055
    .line 1056
    move-object/from16 v93, v8

    .line 1057
    .line 1058
    const v8, 0x9204

    .line 1059
    .line 1060
    .line 1061
    invoke-direct {v14, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1062
    .line 1063
    .line 1064
    new-instance v3, LU2/a$d;

    .line 1065
    .line 1066
    const-string v8, "MaxApertureValue"

    .line 1067
    .line 1068
    const v15, 0x9205

    .line 1069
    .line 1070
    .line 1071
    move-object/from16 v94, v14

    .line 1072
    .line 1073
    const/4 v14, 0x5

    .line 1074
    invoke-direct {v3, v8, v15, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1075
    .line 1076
    .line 1077
    new-instance v8, LU2/a$d;

    .line 1078
    .line 1079
    const-string v15, "SubjectDistance"

    .line 1080
    .line 1081
    move-object/from16 v95, v3

    .line 1082
    .line 1083
    const v3, 0x9206

    .line 1084
    .line 1085
    .line 1086
    invoke-direct {v8, v15, v3, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1087
    .line 1088
    .line 1089
    new-instance v3, LU2/a$d;

    .line 1090
    .line 1091
    const-string v14, "MeteringMode"

    .line 1092
    .line 1093
    const v15, 0x9207

    .line 1094
    .line 1095
    .line 1096
    move-object/from16 v96, v8

    .line 1097
    .line 1098
    const/4 v8, 0x3

    .line 1099
    invoke-direct {v3, v14, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1100
    .line 1101
    .line 1102
    new-instance v14, LU2/a$d;

    .line 1103
    .line 1104
    const-string v15, "LightSource"

    .line 1105
    .line 1106
    move-object/from16 v97, v3

    .line 1107
    .line 1108
    const v3, 0x9208

    .line 1109
    .line 1110
    .line 1111
    invoke-direct {v14, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1112
    .line 1113
    .line 1114
    new-instance v3, LU2/a$d;

    .line 1115
    .line 1116
    const-string v15, "Flash"

    .line 1117
    .line 1118
    move-object/from16 v98, v14

    .line 1119
    .line 1120
    const v14, 0x9209

    .line 1121
    .line 1122
    .line 1123
    invoke-direct {v3, v15, v14, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1124
    .line 1125
    .line 1126
    new-instance v14, LU2/a$d;

    .line 1127
    .line 1128
    const-string v15, "FocalLength"

    .line 1129
    .line 1130
    const v8, 0x920a

    .line 1131
    .line 1132
    .line 1133
    move-object/from16 v99, v3

    .line 1134
    .line 1135
    const/4 v3, 0x5

    .line 1136
    invoke-direct {v14, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1137
    .line 1138
    .line 1139
    new-instance v3, LU2/a$d;

    .line 1140
    .line 1141
    const-string v8, "SubjectArea"

    .line 1142
    .line 1143
    const v15, 0x9214

    .line 1144
    .line 1145
    .line 1146
    move-object/from16 v100, v14

    .line 1147
    .line 1148
    const/4 v14, 0x3

    .line 1149
    invoke-direct {v3, v8, v15, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1150
    .line 1151
    .line 1152
    new-instance v8, LU2/a$d;

    .line 1153
    .line 1154
    const-string v14, "MakerNote"

    .line 1155
    .line 1156
    const v15, 0x927c

    .line 1157
    .line 1158
    .line 1159
    move-object/from16 v101, v3

    .line 1160
    .line 1161
    const/4 v3, 0x7

    .line 1162
    invoke-direct {v8, v14, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1163
    .line 1164
    .line 1165
    new-instance v14, LU2/a$d;

    .line 1166
    .line 1167
    const-string v15, "UserComment"

    .line 1168
    .line 1169
    move-object/from16 v102, v8

    .line 1170
    .line 1171
    const v8, 0x9286

    .line 1172
    .line 1173
    .line 1174
    invoke-direct {v14, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1175
    .line 1176
    .line 1177
    new-instance v3, LU2/a$d;

    .line 1178
    .line 1179
    const-string v8, "SubSecTime"

    .line 1180
    .line 1181
    const v15, 0x9290

    .line 1182
    .line 1183
    .line 1184
    move-object/from16 v103, v14

    .line 1185
    .line 1186
    const/4 v14, 0x2

    .line 1187
    invoke-direct {v3, v8, v15, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1188
    .line 1189
    .line 1190
    new-instance v8, LU2/a$d;

    .line 1191
    .line 1192
    const-string v15, "SubSecTimeOriginal"

    .line 1193
    .line 1194
    move-object/from16 v104, v3

    .line 1195
    .line 1196
    const v3, 0x9291

    .line 1197
    .line 1198
    .line 1199
    invoke-direct {v8, v15, v3, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1200
    .line 1201
    .line 1202
    new-instance v3, LU2/a$d;

    .line 1203
    .line 1204
    const-string v15, "SubSecTimeDigitized"

    .line 1205
    .line 1206
    move-object/from16 v105, v8

    .line 1207
    .line 1208
    const v8, 0x9292

    .line 1209
    .line 1210
    .line 1211
    invoke-direct {v3, v15, v8, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1212
    .line 1213
    .line 1214
    new-instance v8, LU2/a$d;

    .line 1215
    .line 1216
    const-string v14, "FlashpixVersion"

    .line 1217
    .line 1218
    const v15, 0xa000

    .line 1219
    .line 1220
    .line 1221
    move-object/from16 v106, v3

    .line 1222
    .line 1223
    const/4 v3, 0x7

    .line 1224
    invoke-direct {v8, v14, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1225
    .line 1226
    .line 1227
    new-instance v3, LU2/a$d;

    .line 1228
    .line 1229
    const-string v14, "ColorSpace"

    .line 1230
    .line 1231
    const v15, 0xa001

    .line 1232
    .line 1233
    .line 1234
    move-object/from16 v107, v8

    .line 1235
    .line 1236
    const/4 v8, 0x3

    .line 1237
    invoke-direct {v3, v14, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1238
    .line 1239
    .line 1240
    new-instance v14, LU2/a$d;

    .line 1241
    .line 1242
    const-string v15, "PixelXDimension"

    .line 1243
    .line 1244
    move-object/from16 v108, v3

    .line 1245
    .line 1246
    const v3, 0xa002

    .line 1247
    .line 1248
    .line 1249
    move-object/from16 v17, v1

    .line 1250
    .line 1251
    const/4 v1, 0x4

    .line 1252
    invoke-direct {v14, v3, v8, v15, v1}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 1253
    .line 1254
    .line 1255
    new-instance v3, LU2/a$d;

    .line 1256
    .line 1257
    const-string v15, "PixelYDimension"

    .line 1258
    .line 1259
    move-object/from16 v109, v14

    .line 1260
    .line 1261
    const v14, 0xa003

    .line 1262
    .line 1263
    .line 1264
    invoke-direct {v3, v14, v8, v15, v1}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 1265
    .line 1266
    .line 1267
    new-instance v8, LU2/a$d;

    .line 1268
    .line 1269
    const-string v14, "RelatedSoundFile"

    .line 1270
    .line 1271
    const v15, 0xa004

    .line 1272
    .line 1273
    .line 1274
    const/4 v1, 0x2

    .line 1275
    invoke-direct {v8, v14, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1276
    .line 1277
    .line 1278
    new-instance v1, LU2/a$d;

    .line 1279
    .line 1280
    const-string v14, "InteroperabilityIFDPointer"

    .line 1281
    .line 1282
    const v15, 0xa005

    .line 1283
    .line 1284
    .line 1285
    move-object/from16 v110, v3

    .line 1286
    .line 1287
    const/4 v3, 0x4

    .line 1288
    invoke-direct {v1, v14, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1289
    .line 1290
    .line 1291
    new-instance v3, LU2/a$d;

    .line 1292
    .line 1293
    const-string v14, "FlashEnergy"

    .line 1294
    .line 1295
    const v15, 0xa20b

    .line 1296
    .line 1297
    .line 1298
    move-object/from16 v112, v1

    .line 1299
    .line 1300
    const/4 v1, 0x5

    .line 1301
    invoke-direct {v3, v14, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1302
    .line 1303
    .line 1304
    new-instance v14, LU2/a$d;

    .line 1305
    .line 1306
    const-string v15, "SpatialFrequencyResponse"

    .line 1307
    .line 1308
    const v1, 0xa20c

    .line 1309
    .line 1310
    .line 1311
    move-object/from16 v113, v3

    .line 1312
    .line 1313
    const/4 v3, 0x7

    .line 1314
    invoke-direct {v14, v15, v1, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1315
    .line 1316
    .line 1317
    new-instance v1, LU2/a$d;

    .line 1318
    .line 1319
    const-string v3, "FocalPlaneXResolution"

    .line 1320
    .line 1321
    const v15, 0xa20e

    .line 1322
    .line 1323
    .line 1324
    move-object/from16 v111, v8

    .line 1325
    .line 1326
    const/4 v8, 0x5

    .line 1327
    invoke-direct {v1, v3, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1328
    .line 1329
    .line 1330
    new-instance v3, LU2/a$d;

    .line 1331
    .line 1332
    const-string v15, "FocalPlaneYResolution"

    .line 1333
    .line 1334
    move-object/from16 v115, v1

    .line 1335
    .line 1336
    const v1, 0xa20f

    .line 1337
    .line 1338
    .line 1339
    invoke-direct {v3, v15, v1, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1340
    .line 1341
    .line 1342
    new-instance v1, LU2/a$d;

    .line 1343
    .line 1344
    const-string v8, "FocalPlaneResolutionUnit"

    .line 1345
    .line 1346
    const v15, 0xa210

    .line 1347
    .line 1348
    .line 1349
    move-object/from16 v116, v3

    .line 1350
    .line 1351
    const/4 v3, 0x3

    .line 1352
    invoke-direct {v1, v8, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1353
    .line 1354
    .line 1355
    new-instance v8, LU2/a$d;

    .line 1356
    .line 1357
    const-string v15, "SubjectLocation"

    .line 1358
    .line 1359
    move-object/from16 v117, v1

    .line 1360
    .line 1361
    const v1, 0xa214

    .line 1362
    .line 1363
    .line 1364
    invoke-direct {v8, v15, v1, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1365
    .line 1366
    .line 1367
    new-instance v1, LU2/a$d;

    .line 1368
    .line 1369
    const-string v15, "ExposureIndex"

    .line 1370
    .line 1371
    const v3, 0xa215

    .line 1372
    .line 1373
    .line 1374
    move-object/from16 v118, v8

    .line 1375
    .line 1376
    const/4 v8, 0x5

    .line 1377
    invoke-direct {v1, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1378
    .line 1379
    .line 1380
    new-instance v3, LU2/a$d;

    .line 1381
    .line 1382
    const-string v8, "SensingMethod"

    .line 1383
    .line 1384
    const v15, 0xa217

    .line 1385
    .line 1386
    .line 1387
    move-object/from16 v119, v1

    .line 1388
    .line 1389
    const/4 v1, 0x3

    .line 1390
    invoke-direct {v3, v8, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1391
    .line 1392
    .line 1393
    new-instance v1, LU2/a$d;

    .line 1394
    .line 1395
    const-string v8, "FileSource"

    .line 1396
    .line 1397
    const v15, 0xa300

    .line 1398
    .line 1399
    .line 1400
    move-object/from16 v120, v3

    .line 1401
    .line 1402
    const/4 v3, 0x7

    .line 1403
    invoke-direct {v1, v8, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1404
    .line 1405
    .line 1406
    new-instance v8, LU2/a$d;

    .line 1407
    .line 1408
    const-string v15, "SceneType"

    .line 1409
    .line 1410
    move-object/from16 v121, v1

    .line 1411
    .line 1412
    const v1, 0xa301

    .line 1413
    .line 1414
    .line 1415
    invoke-direct {v8, v15, v1, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1416
    .line 1417
    .line 1418
    new-instance v1, LU2/a$d;

    .line 1419
    .line 1420
    const-string v15, "CFAPattern"

    .line 1421
    .line 1422
    move-object/from16 v122, v8

    .line 1423
    .line 1424
    const v8, 0xa302

    .line 1425
    .line 1426
    .line 1427
    invoke-direct {v1, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1428
    .line 1429
    .line 1430
    new-instance v3, LU2/a$d;

    .line 1431
    .line 1432
    const-string v8, "CustomRendered"

    .line 1433
    .line 1434
    const v15, 0xa401

    .line 1435
    .line 1436
    .line 1437
    move-object/from16 v123, v1

    .line 1438
    .line 1439
    const/4 v1, 0x3

    .line 1440
    invoke-direct {v3, v8, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1441
    .line 1442
    .line 1443
    new-instance v8, LU2/a$d;

    .line 1444
    .line 1445
    const-string v15, "ExposureMode"

    .line 1446
    .line 1447
    move-object/from16 v124, v3

    .line 1448
    .line 1449
    const v3, 0xa402

    .line 1450
    .line 1451
    .line 1452
    invoke-direct {v8, v15, v3, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1453
    .line 1454
    .line 1455
    new-instance v3, LU2/a$d;

    .line 1456
    .line 1457
    const-string v15, "WhiteBalance"

    .line 1458
    .line 1459
    move-object/from16 v125, v8

    .line 1460
    .line 1461
    const v8, 0xa403

    .line 1462
    .line 1463
    .line 1464
    invoke-direct {v3, v15, v8, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1465
    .line 1466
    .line 1467
    new-instance v8, LU2/a$d;

    .line 1468
    .line 1469
    const-string v15, "DigitalZoomRatio"

    .line 1470
    .line 1471
    const v1, 0xa404

    .line 1472
    .line 1473
    .line 1474
    move-object/from16 v126, v3

    .line 1475
    .line 1476
    const/4 v3, 0x5

    .line 1477
    invoke-direct {v8, v15, v1, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1478
    .line 1479
    .line 1480
    new-instance v1, LU2/a$d;

    .line 1481
    .line 1482
    const-string v3, "FocalLengthIn35mmFilm"

    .line 1483
    .line 1484
    const v15, 0xa405

    .line 1485
    .line 1486
    .line 1487
    move-object/from16 v127, v8

    .line 1488
    .line 1489
    const/4 v8, 0x3

    .line 1490
    invoke-direct {v1, v3, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1491
    .line 1492
    .line 1493
    new-instance v3, LU2/a$d;

    .line 1494
    .line 1495
    const-string v15, "SceneCaptureType"

    .line 1496
    .line 1497
    move-object/from16 v128, v1

    .line 1498
    .line 1499
    const v1, 0xa406

    .line 1500
    .line 1501
    .line 1502
    invoke-direct {v3, v15, v1, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1503
    .line 1504
    .line 1505
    new-instance v1, LU2/a$d;

    .line 1506
    .line 1507
    const-string v15, "GainControl"

    .line 1508
    .line 1509
    move-object/from16 v129, v3

    .line 1510
    .line 1511
    const v3, 0xa407

    .line 1512
    .line 1513
    .line 1514
    invoke-direct {v1, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1515
    .line 1516
    .line 1517
    new-instance v3, LU2/a$d;

    .line 1518
    .line 1519
    const-string v15, "Contrast"

    .line 1520
    .line 1521
    move-object/from16 v130, v1

    .line 1522
    .line 1523
    const v1, 0xa408

    .line 1524
    .line 1525
    .line 1526
    invoke-direct {v3, v15, v1, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1527
    .line 1528
    .line 1529
    new-instance v1, LU2/a$d;

    .line 1530
    .line 1531
    const-string v15, "Saturation"

    .line 1532
    .line 1533
    move-object/from16 v131, v3

    .line 1534
    .line 1535
    const v3, 0xa409

    .line 1536
    .line 1537
    .line 1538
    invoke-direct {v1, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1539
    .line 1540
    .line 1541
    new-instance v3, LU2/a$d;

    .line 1542
    .line 1543
    const-string v15, "Sharpness"

    .line 1544
    .line 1545
    move-object/from16 v132, v1

    .line 1546
    .line 1547
    const v1, 0xa40a

    .line 1548
    .line 1549
    .line 1550
    invoke-direct {v3, v15, v1, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1551
    .line 1552
    .line 1553
    new-instance v1, LU2/a$d;

    .line 1554
    .line 1555
    const-string v15, "DeviceSettingDescription"

    .line 1556
    .line 1557
    const v8, 0xa40b

    .line 1558
    .line 1559
    .line 1560
    move-object/from16 v133, v3

    .line 1561
    .line 1562
    const/4 v3, 0x7

    .line 1563
    invoke-direct {v1, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1564
    .line 1565
    .line 1566
    new-instance v3, LU2/a$d;

    .line 1567
    .line 1568
    const-string v8, "SubjectDistanceRange"

    .line 1569
    .line 1570
    const v15, 0xa40c

    .line 1571
    .line 1572
    .line 1573
    move-object/from16 v134, v1

    .line 1574
    .line 1575
    const/4 v1, 0x3

    .line 1576
    invoke-direct {v3, v8, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1577
    .line 1578
    .line 1579
    new-instance v1, LU2/a$d;

    .line 1580
    .line 1581
    const-string v8, "ImageUniqueID"

    .line 1582
    .line 1583
    const v15, 0xa420

    .line 1584
    .line 1585
    .line 1586
    move-object/from16 v135, v3

    .line 1587
    .line 1588
    const/4 v3, 0x2

    .line 1589
    invoke-direct {v1, v8, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1590
    .line 1591
    .line 1592
    new-instance v8, LU2/a$d;

    .line 1593
    .line 1594
    const-string v15, "CameraOwnerName"

    .line 1595
    .line 1596
    move-object/from16 v136, v1

    .line 1597
    .line 1598
    const v1, 0xa430

    .line 1599
    .line 1600
    .line 1601
    invoke-direct {v8, v15, v1, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1602
    .line 1603
    .line 1604
    new-instance v1, LU2/a$d;

    .line 1605
    .line 1606
    const-string v15, "BodySerialNumber"

    .line 1607
    .line 1608
    move-object/from16 v137, v8

    .line 1609
    .line 1610
    const v8, 0xa431

    .line 1611
    .line 1612
    .line 1613
    invoke-direct {v1, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1614
    .line 1615
    .line 1616
    new-instance v8, LU2/a$d;

    .line 1617
    .line 1618
    const-string v15, "LensSpecification"

    .line 1619
    .line 1620
    const v3, 0xa432

    .line 1621
    .line 1622
    .line 1623
    move-object/from16 v138, v1

    .line 1624
    .line 1625
    const/4 v1, 0x5

    .line 1626
    invoke-direct {v8, v15, v3, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1627
    .line 1628
    .line 1629
    new-instance v1, LU2/a$d;

    .line 1630
    .line 1631
    const-string v3, "LensMake"

    .line 1632
    .line 1633
    const v15, 0xa433

    .line 1634
    .line 1635
    .line 1636
    move-object/from16 v139, v8

    .line 1637
    .line 1638
    const/4 v8, 0x2

    .line 1639
    invoke-direct {v1, v3, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1640
    .line 1641
    .line 1642
    new-instance v3, LU2/a$d;

    .line 1643
    .line 1644
    const-string v15, "LensModel"

    .line 1645
    .line 1646
    move-object/from16 v140, v1

    .line 1647
    .line 1648
    const v1, 0xa434

    .line 1649
    .line 1650
    .line 1651
    invoke-direct {v3, v15, v1, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1652
    .line 1653
    .line 1654
    new-instance v1, LU2/a$d;

    .line 1655
    .line 1656
    const-string v8, "Gamma"

    .line 1657
    .line 1658
    const v15, 0xa500

    .line 1659
    .line 1660
    .line 1661
    move-object/from16 v141, v3

    .line 1662
    .line 1663
    const/4 v3, 0x5

    .line 1664
    invoke-direct {v1, v8, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1665
    .line 1666
    .line 1667
    new-instance v3, LU2/a$d;

    .line 1668
    .line 1669
    const-string v8, "DNGVersion"

    .line 1670
    .line 1671
    const v15, 0xc612

    .line 1672
    .line 1673
    .line 1674
    move-object/from16 v142, v1

    .line 1675
    .line 1676
    const/4 v1, 0x1

    .line 1677
    invoke-direct {v3, v8, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1678
    .line 1679
    .line 1680
    new-instance v8, LU2/a$d;

    .line 1681
    .line 1682
    const-string v15, "DefaultCropSize"

    .line 1683
    .line 1684
    const v1, 0xc620

    .line 1685
    .line 1686
    .line 1687
    move-object/from16 v143, v3

    .line 1688
    .line 1689
    move-object/from16 v114, v14

    .line 1690
    .line 1691
    const/4 v3, 0x3

    .line 1692
    const/4 v14, 0x4

    .line 1693
    invoke-direct {v8, v1, v3, v15, v14}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 1694
    .line 1695
    .line 1696
    move-object/from16 v144, v8

    .line 1697
    .line 1698
    filled-new-array/range {v71 .. v144}, [LU2/a$d;

    .line 1699
    .line 1700
    .line 1701
    move-result-object v71

    .line 1702
    new-instance v1, LU2/a$d;

    .line 1703
    .line 1704
    const-string v3, "GPSVersionID"

    .line 1705
    .line 1706
    const/4 v8, 0x1

    .line 1707
    const/4 v14, 0x0

    .line 1708
    invoke-direct {v1, v3, v14, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1709
    .line 1710
    .line 1711
    new-instance v3, LU2/a$d;

    .line 1712
    .line 1713
    const-string v14, "GPSLatitudeRef"

    .line 1714
    .line 1715
    const/4 v15, 0x2

    .line 1716
    invoke-direct {v3, v14, v8, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1717
    .line 1718
    .line 1719
    new-instance v8, LU2/a$d;

    .line 1720
    .line 1721
    const-string v14, "GPSLatitude"

    .line 1722
    .line 1723
    move-object/from16 v18, v1

    .line 1724
    .line 1725
    move-object/from16 v19, v3

    .line 1726
    .line 1727
    const/4 v1, 0x5

    .line 1728
    const/16 v3, 0xa

    .line 1729
    .line 1730
    invoke-direct {v8, v15, v1, v14, v3}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 1731
    .line 1732
    .line 1733
    new-instance v14, LU2/a$d;

    .line 1734
    .line 1735
    const-string v1, "GPSLongitudeRef"

    .line 1736
    .line 1737
    const/4 v3, 0x3

    .line 1738
    invoke-direct {v14, v1, v3, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1739
    .line 1740
    .line 1741
    new-instance v1, LU2/a$d;

    .line 1742
    .line 1743
    const-string v3, "GPSLongitude"

    .line 1744
    .line 1745
    move-object/from16 v20, v8

    .line 1746
    .line 1747
    move-object/from16 v21, v14

    .line 1748
    .line 1749
    const/4 v8, 0x5

    .line 1750
    const/16 v14, 0xa

    .line 1751
    .line 1752
    const/4 v15, 0x4

    .line 1753
    invoke-direct {v1, v15, v8, v3, v14}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 1754
    .line 1755
    .line 1756
    new-instance v3, LU2/a$d;

    .line 1757
    .line 1758
    const-string v14, "GPSAltitudeRef"

    .line 1759
    .line 1760
    const/4 v15, 0x1

    .line 1761
    invoke-direct {v3, v14, v8, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1762
    .line 1763
    .line 1764
    new-instance v14, LU2/a$d;

    .line 1765
    .line 1766
    const-string v15, "GPSAltitude"

    .line 1767
    .line 1768
    move-object/from16 v22, v1

    .line 1769
    .line 1770
    const/4 v1, 0x6

    .line 1771
    invoke-direct {v14, v15, v1, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1772
    .line 1773
    .line 1774
    new-instance v1, LU2/a$d;

    .line 1775
    .line 1776
    const-string v15, "GPSTimeStamp"

    .line 1777
    .line 1778
    move-object/from16 v23, v3

    .line 1779
    .line 1780
    const/4 v3, 0x7

    .line 1781
    invoke-direct {v1, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1782
    .line 1783
    .line 1784
    new-instance v3, LU2/a$d;

    .line 1785
    .line 1786
    const-string v8, "GPSSatellites"

    .line 1787
    .line 1788
    move-object/from16 v25, v1

    .line 1789
    .line 1790
    const/4 v1, 0x2

    .line 1791
    const/16 v15, 0x8

    .line 1792
    .line 1793
    invoke-direct {v3, v8, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1794
    .line 1795
    .line 1796
    new-instance v8, LU2/a$d;

    .line 1797
    .line 1798
    const-string v15, "GPSStatus"

    .line 1799
    .line 1800
    move-object/from16 v26, v3

    .line 1801
    .line 1802
    const/16 v3, 0x9

    .line 1803
    .line 1804
    invoke-direct {v8, v15, v3, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1805
    .line 1806
    .line 1807
    new-instance v3, LU2/a$d;

    .line 1808
    .line 1809
    const-string v15, "GPSMeasureMode"

    .line 1810
    .line 1811
    move-object/from16 v27, v8

    .line 1812
    .line 1813
    const/16 v8, 0xa

    .line 1814
    .line 1815
    invoke-direct {v3, v15, v8, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1816
    .line 1817
    .line 1818
    new-instance v8, LU2/a$d;

    .line 1819
    .line 1820
    const-string v15, "GPSDOP"

    .line 1821
    .line 1822
    const/16 v1, 0xb

    .line 1823
    .line 1824
    move-object/from16 v28, v3

    .line 1825
    .line 1826
    const/4 v3, 0x5

    .line 1827
    invoke-direct {v8, v15, v1, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1828
    .line 1829
    .line 1830
    new-instance v1, LU2/a$d;

    .line 1831
    .line 1832
    const-string v15, "GPSSpeedRef"

    .line 1833
    .line 1834
    const/16 v3, 0xc

    .line 1835
    .line 1836
    move-object/from16 v29, v8

    .line 1837
    .line 1838
    const/4 v8, 0x2

    .line 1839
    invoke-direct {v1, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1840
    .line 1841
    .line 1842
    new-instance v3, LU2/a$d;

    .line 1843
    .line 1844
    const-string v15, "GPSSpeed"

    .line 1845
    .line 1846
    move-object/from16 v30, v1

    .line 1847
    .line 1848
    const/16 v1, 0xd

    .line 1849
    .line 1850
    const/4 v8, 0x5

    .line 1851
    invoke-direct {v3, v15, v1, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1852
    .line 1853
    .line 1854
    new-instance v1, LU2/a$d;

    .line 1855
    .line 1856
    const-string v15, "GPSTrackRef"

    .line 1857
    .line 1858
    move-object/from16 v31, v3

    .line 1859
    .line 1860
    const/16 v3, 0xe

    .line 1861
    .line 1862
    const/4 v8, 0x2

    .line 1863
    invoke-direct {v1, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1864
    .line 1865
    .line 1866
    new-instance v3, LU2/a$d;

    .line 1867
    .line 1868
    const-string v15, "GPSTrack"

    .line 1869
    .line 1870
    const/16 v8, 0xf

    .line 1871
    .line 1872
    move-object/from16 v32, v1

    .line 1873
    .line 1874
    const/4 v1, 0x5

    .line 1875
    invoke-direct {v3, v15, v8, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1876
    .line 1877
    .line 1878
    new-instance v8, LU2/a$d;

    .line 1879
    .line 1880
    const-string v15, "GPSImgDirectionRef"

    .line 1881
    .line 1882
    const/16 v1, 0x10

    .line 1883
    .line 1884
    move-object/from16 v33, v3

    .line 1885
    .line 1886
    const/4 v3, 0x2

    .line 1887
    invoke-direct {v8, v15, v1, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1888
    .line 1889
    .line 1890
    new-instance v1, LU2/a$d;

    .line 1891
    .line 1892
    const-string v15, "GPSImgDirection"

    .line 1893
    .line 1894
    const/16 v3, 0x11

    .line 1895
    .line 1896
    move-object/from16 v34, v8

    .line 1897
    .line 1898
    const/4 v8, 0x5

    .line 1899
    invoke-direct {v1, v15, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1900
    .line 1901
    .line 1902
    new-instance v3, LU2/a$d;

    .line 1903
    .line 1904
    const-string v8, "GPSMapDatum"

    .line 1905
    .line 1906
    const/16 v15, 0x12

    .line 1907
    .line 1908
    move-object/from16 v35, v1

    .line 1909
    .line 1910
    const/4 v1, 0x2

    .line 1911
    invoke-direct {v3, v8, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1912
    .line 1913
    .line 1914
    new-instance v8, LU2/a$d;

    .line 1915
    .line 1916
    const-string v15, "GPSDestLatitudeRef"

    .line 1917
    .line 1918
    move-object/from16 v36, v3

    .line 1919
    .line 1920
    const/16 v3, 0x13

    .line 1921
    .line 1922
    invoke-direct {v8, v15, v3, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1923
    .line 1924
    .line 1925
    new-instance v3, LU2/a$d;

    .line 1926
    .line 1927
    const-string v15, "GPSDestLatitude"

    .line 1928
    .line 1929
    const/16 v1, 0x14

    .line 1930
    .line 1931
    move-object/from16 v37, v8

    .line 1932
    .line 1933
    const/4 v8, 0x5

    .line 1934
    invoke-direct {v3, v15, v1, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1935
    .line 1936
    .line 1937
    new-instance v1, LU2/a$d;

    .line 1938
    .line 1939
    const-string v15, "GPSDestLongitudeRef"

    .line 1940
    .line 1941
    const/16 v8, 0x15

    .line 1942
    .line 1943
    move-object/from16 v38, v3

    .line 1944
    .line 1945
    const/4 v3, 0x2

    .line 1946
    invoke-direct {v1, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1947
    .line 1948
    .line 1949
    new-instance v8, LU2/a$d;

    .line 1950
    .line 1951
    const-string v15, "GPSDestLongitude"

    .line 1952
    .line 1953
    const/16 v3, 0x16

    .line 1954
    .line 1955
    move-object/from16 v39, v1

    .line 1956
    .line 1957
    const/4 v1, 0x5

    .line 1958
    invoke-direct {v8, v15, v3, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1959
    .line 1960
    .line 1961
    new-instance v3, LU2/a$d;

    .line 1962
    .line 1963
    const-string v15, "GPSDestBearingRef"

    .line 1964
    .line 1965
    const/16 v1, 0x17

    .line 1966
    .line 1967
    move-object/from16 v40, v8

    .line 1968
    .line 1969
    const/4 v8, 0x2

    .line 1970
    invoke-direct {v3, v15, v1, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1971
    .line 1972
    .line 1973
    new-instance v1, LU2/a$d;

    .line 1974
    .line 1975
    const-string v15, "GPSDestBearing"

    .line 1976
    .line 1977
    const/16 v8, 0x18

    .line 1978
    .line 1979
    move-object/from16 v41, v3

    .line 1980
    .line 1981
    const/4 v3, 0x5

    .line 1982
    invoke-direct {v1, v15, v8, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1983
    .line 1984
    .line 1985
    new-instance v8, LU2/a$d;

    .line 1986
    .line 1987
    const-string v15, "GPSDestDistanceRef"

    .line 1988
    .line 1989
    const/16 v3, 0x19

    .line 1990
    .line 1991
    move-object/from16 v42, v1

    .line 1992
    .line 1993
    const/4 v1, 0x2

    .line 1994
    invoke-direct {v8, v15, v3, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 1995
    .line 1996
    .line 1997
    new-instance v1, LU2/a$d;

    .line 1998
    .line 1999
    const-string v3, "GPSDestDistance"

    .line 2000
    .line 2001
    move-object/from16 v43, v8

    .line 2002
    .line 2003
    const/16 v8, 0x1a

    .line 2004
    .line 2005
    const/4 v15, 0x5

    .line 2006
    invoke-direct {v1, v3, v8, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2007
    .line 2008
    .line 2009
    new-instance v3, LU2/a$d;

    .line 2010
    .line 2011
    const-string v8, "GPSProcessingMethod"

    .line 2012
    .line 2013
    const/16 v15, 0x1b

    .line 2014
    .line 2015
    move-object/from16 v44, v1

    .line 2016
    .line 2017
    const/4 v1, 0x7

    .line 2018
    invoke-direct {v3, v8, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2019
    .line 2020
    .line 2021
    new-instance v8, LU2/a$d;

    .line 2022
    .line 2023
    const-string v15, "GPSAreaInformation"

    .line 2024
    .line 2025
    move-object/from16 v45, v3

    .line 2026
    .line 2027
    const/16 v3, 0x1c

    .line 2028
    .line 2029
    invoke-direct {v8, v15, v3, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2030
    .line 2031
    .line 2032
    new-instance v1, LU2/a$d;

    .line 2033
    .line 2034
    const-string v3, "GPSDateStamp"

    .line 2035
    .line 2036
    const/16 v15, 0x1d

    .line 2037
    .line 2038
    move-object/from16 v46, v8

    .line 2039
    .line 2040
    const/4 v8, 0x2

    .line 2041
    invoke-direct {v1, v3, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2042
    .line 2043
    .line 2044
    new-instance v3, LU2/a$d;

    .line 2045
    .line 2046
    const-string v8, "GPSDifferential"

    .line 2047
    .line 2048
    const/16 v15, 0x1e

    .line 2049
    .line 2050
    move-object/from16 v47, v1

    .line 2051
    .line 2052
    const/4 v1, 0x3

    .line 2053
    invoke-direct {v3, v8, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2054
    .line 2055
    .line 2056
    new-instance v1, LU2/a$d;

    .line 2057
    .line 2058
    const-string v8, "GPSHPositioningError"

    .line 2059
    .line 2060
    const/16 v15, 0x1f

    .line 2061
    .line 2062
    move-object/from16 v48, v3

    .line 2063
    .line 2064
    const/4 v3, 0x5

    .line 2065
    invoke-direct {v1, v8, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2066
    .line 2067
    .line 2068
    move-object/from16 v49, v1

    .line 2069
    .line 2070
    move-object/from16 v24, v14

    .line 2071
    .line 2072
    filled-new-array/range {v18 .. v49}, [LU2/a$d;

    .line 2073
    .line 2074
    .line 2075
    move-result-object v72

    .line 2076
    new-instance v1, LU2/a$d;

    .line 2077
    .line 2078
    const-string v3, "InteroperabilityIndex"

    .line 2079
    .line 2080
    const/4 v8, 0x1

    .line 2081
    const/4 v14, 0x2

    .line 2082
    invoke-direct {v1, v3, v8, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2083
    .line 2084
    .line 2085
    filled-new-array {v1}, [LU2/a$d;

    .line 2086
    .line 2087
    .line 2088
    move-result-object v73

    .line 2089
    new-instance v1, LU2/a$d;

    .line 2090
    .line 2091
    const/16 v3, 0xfe

    .line 2092
    .line 2093
    const/4 v8, 0x4

    .line 2094
    invoke-direct {v1, v12, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2095
    .line 2096
    .line 2097
    new-instance v3, LU2/a$d;

    .line 2098
    .line 2099
    const/16 v12, 0xff

    .line 2100
    .line 2101
    invoke-direct {v3, v2, v12, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2102
    .line 2103
    .line 2104
    new-instance v2, LU2/a$d;

    .line 2105
    .line 2106
    const-string v12, "ThumbnailImageWidth"

    .line 2107
    .line 2108
    const/4 v14, 0x3

    .line 2109
    const/16 v15, 0x100

    .line 2110
    .line 2111
    invoke-direct {v2, v15, v14, v12, v8}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 2112
    .line 2113
    .line 2114
    new-instance v12, LU2/a$d;

    .line 2115
    .line 2116
    const-string v15, "ThumbnailImageLength"

    .line 2117
    .line 2118
    move-object/from16 v18, v1

    .line 2119
    .line 2120
    const/16 v1, 0x101

    .line 2121
    .line 2122
    invoke-direct {v12, v1, v14, v15, v8}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 2123
    .line 2124
    .line 2125
    new-instance v1, LU2/a$d;

    .line 2126
    .line 2127
    const/16 v8, 0x102

    .line 2128
    .line 2129
    invoke-direct {v1, v5, v8, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2130
    .line 2131
    .line 2132
    new-instance v5, LU2/a$d;

    .line 2133
    .line 2134
    const/16 v8, 0x103

    .line 2135
    .line 2136
    invoke-direct {v5, v4, v8, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2137
    .line 2138
    .line 2139
    new-instance v4, LU2/a$d;

    .line 2140
    .line 2141
    const/16 v8, 0x106

    .line 2142
    .line 2143
    invoke-direct {v4, v9, v8, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2144
    .line 2145
    .line 2146
    new-instance v8, LU2/a$d;

    .line 2147
    .line 2148
    const/16 v9, 0x10e

    .line 2149
    .line 2150
    const/4 v15, 0x2

    .line 2151
    invoke-direct {v8, v0, v9, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2152
    .line 2153
    .line 2154
    new-instance v0, LU2/a$d;

    .line 2155
    .line 2156
    const/16 v9, 0x10f

    .line 2157
    .line 2158
    invoke-direct {v0, v11, v9, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2159
    .line 2160
    .line 2161
    new-instance v9, LU2/a$d;

    .line 2162
    .line 2163
    const/16 v11, 0x110

    .line 2164
    .line 2165
    invoke-direct {v9, v6, v11, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2166
    .line 2167
    .line 2168
    new-instance v6, LU2/a$d;

    .line 2169
    .line 2170
    const/16 v11, 0x111

    .line 2171
    .line 2172
    const/4 v15, 0x4

    .line 2173
    invoke-direct {v6, v11, v14, v13, v15}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 2174
    .line 2175
    .line 2176
    new-instance v11, LU2/a$d;

    .line 2177
    .line 2178
    const-string v15, "ThumbnailOrientation"

    .line 2179
    .line 2180
    move-object/from16 v26, v0

    .line 2181
    .line 2182
    const/16 v0, 0x112

    .line 2183
    .line 2184
    invoke-direct {v11, v15, v0, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2185
    .line 2186
    .line 2187
    new-instance v0, LU2/a$d;

    .line 2188
    .line 2189
    const-string v15, "SamplesPerPixel"

    .line 2190
    .line 2191
    move-object/from16 v22, v1

    .line 2192
    .line 2193
    const/16 v1, 0x115

    .line 2194
    .line 2195
    invoke-direct {v0, v15, v1, v14}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2196
    .line 2197
    .line 2198
    new-instance v1, LU2/a$d;

    .line 2199
    .line 2200
    const-string v15, "RowsPerStrip"

    .line 2201
    .line 2202
    move-object/from16 v30, v0

    .line 2203
    .line 2204
    const/16 v0, 0x116

    .line 2205
    .line 2206
    move-object/from16 v20, v2

    .line 2207
    .line 2208
    const/4 v2, 0x4

    .line 2209
    invoke-direct {v1, v0, v14, v15, v2}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 2210
    .line 2211
    .line 2212
    new-instance v0, LU2/a$d;

    .line 2213
    .line 2214
    const-string v15, "StripByteCounts"

    .line 2215
    .line 2216
    move-object/from16 v31, v1

    .line 2217
    .line 2218
    const/16 v1, 0x117

    .line 2219
    .line 2220
    invoke-direct {v0, v1, v14, v15, v2}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 2221
    .line 2222
    .line 2223
    new-instance v1, LU2/a$d;

    .line 2224
    .line 2225
    const-string v2, "XResolution"

    .line 2226
    .line 2227
    const/16 v14, 0x11a

    .line 2228
    .line 2229
    const/4 v15, 0x5

    .line 2230
    invoke-direct {v1, v2, v14, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2231
    .line 2232
    .line 2233
    new-instance v2, LU2/a$d;

    .line 2234
    .line 2235
    const-string v14, "YResolution"

    .line 2236
    .line 2237
    move-object/from16 v32, v0

    .line 2238
    .line 2239
    const/16 v0, 0x11b

    .line 2240
    .line 2241
    invoke-direct {v2, v14, v0, v15}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2242
    .line 2243
    .line 2244
    new-instance v0, LU2/a$d;

    .line 2245
    .line 2246
    const-string v14, "PlanarConfiguration"

    .line 2247
    .line 2248
    const/16 v15, 0x11c

    .line 2249
    .line 2250
    move-object/from16 v33, v1

    .line 2251
    .line 2252
    const/4 v1, 0x3

    .line 2253
    invoke-direct {v0, v14, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2254
    .line 2255
    .line 2256
    new-instance v14, LU2/a$d;

    .line 2257
    .line 2258
    const-string v15, "ResolutionUnit"

    .line 2259
    .line 2260
    move-object/from16 v35, v0

    .line 2261
    .line 2262
    const/16 v0, 0x128

    .line 2263
    .line 2264
    invoke-direct {v14, v15, v0, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2265
    .line 2266
    .line 2267
    new-instance v0, LU2/a$d;

    .line 2268
    .line 2269
    const-string v15, "TransferFunction"

    .line 2270
    .line 2271
    move-object/from16 v34, v2

    .line 2272
    .line 2273
    const/16 v2, 0x12d

    .line 2274
    .line 2275
    invoke-direct {v0, v15, v2, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2276
    .line 2277
    .line 2278
    new-instance v1, LU2/a$d;

    .line 2279
    .line 2280
    const-string v2, "Software"

    .line 2281
    .line 2282
    const/16 v15, 0x131

    .line 2283
    .line 2284
    move-object/from16 v37, v0

    .line 2285
    .line 2286
    const/4 v0, 0x2

    .line 2287
    invoke-direct {v1, v2, v15, v0}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2288
    .line 2289
    .line 2290
    new-instance v2, LU2/a$d;

    .line 2291
    .line 2292
    const-string v15, "DateTime"

    .line 2293
    .line 2294
    move-object/from16 v38, v1

    .line 2295
    .line 2296
    const/16 v1, 0x132

    .line 2297
    .line 2298
    invoke-direct {v2, v15, v1, v0}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2299
    .line 2300
    .line 2301
    new-instance v1, LU2/a$d;

    .line 2302
    .line 2303
    const-string v15, "Artist"

    .line 2304
    .line 2305
    move-object/from16 v39, v2

    .line 2306
    .line 2307
    const/16 v2, 0x13b

    .line 2308
    .line 2309
    invoke-direct {v1, v15, v2, v0}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2310
    .line 2311
    .line 2312
    new-instance v0, LU2/a$d;

    .line 2313
    .line 2314
    const-string v2, "WhitePoint"

    .line 2315
    .line 2316
    const/16 v15, 0x13e

    .line 2317
    .line 2318
    move-object/from16 v40, v1

    .line 2319
    .line 2320
    const/4 v1, 0x5

    .line 2321
    invoke-direct {v0, v2, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2322
    .line 2323
    .line 2324
    new-instance v2, LU2/a$d;

    .line 2325
    .line 2326
    const-string v15, "PrimaryChromaticities"

    .line 2327
    .line 2328
    move-object/from16 v41, v0

    .line 2329
    .line 2330
    const/16 v0, 0x13f

    .line 2331
    .line 2332
    invoke-direct {v2, v15, v0, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2333
    .line 2334
    .line 2335
    new-instance v0, LU2/a$d;

    .line 2336
    .line 2337
    const/4 v1, 0x4

    .line 2338
    const/16 v15, 0x14a

    .line 2339
    .line 2340
    invoke-direct {v0, v7, v15, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2341
    .line 2342
    .line 2343
    new-instance v15, LU2/a$d;

    .line 2344
    .line 2345
    move-object/from16 v43, v0

    .line 2346
    .line 2347
    const-string v0, "JPEGInterchangeFormat"

    .line 2348
    .line 2349
    move-object/from16 v42, v2

    .line 2350
    .line 2351
    const/16 v2, 0x201

    .line 2352
    .line 2353
    invoke-direct {v15, v0, v2, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2354
    .line 2355
    .line 2356
    new-instance v0, LU2/a$d;

    .line 2357
    .line 2358
    const-string v2, "JPEGInterchangeFormatLength"

    .line 2359
    .line 2360
    move-object/from16 v19, v3

    .line 2361
    .line 2362
    const/16 v3, 0x202

    .line 2363
    .line 2364
    invoke-direct {v0, v2, v3, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2365
    .line 2366
    .line 2367
    new-instance v1, LU2/a$d;

    .line 2368
    .line 2369
    const-string v2, "YCbCrCoefficients"

    .line 2370
    .line 2371
    const/16 v3, 0x211

    .line 2372
    .line 2373
    move-object/from16 v45, v0

    .line 2374
    .line 2375
    const/4 v0, 0x5

    .line 2376
    invoke-direct {v1, v2, v3, v0}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2377
    .line 2378
    .line 2379
    new-instance v0, LU2/a$d;

    .line 2380
    .line 2381
    const-string v2, "YCbCrSubSampling"

    .line 2382
    .line 2383
    const/16 v3, 0x212

    .line 2384
    .line 2385
    move-object/from16 v46, v1

    .line 2386
    .line 2387
    const/4 v1, 0x3

    .line 2388
    invoke-direct {v0, v2, v3, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2389
    .line 2390
    .line 2391
    new-instance v2, LU2/a$d;

    .line 2392
    .line 2393
    const-string v3, "YCbCrPositioning"

    .line 2394
    .line 2395
    move-object/from16 v47, v0

    .line 2396
    .line 2397
    const/16 v0, 0x213

    .line 2398
    .line 2399
    invoke-direct {v2, v3, v0, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2400
    .line 2401
    .line 2402
    new-instance v0, LU2/a$d;

    .line 2403
    .line 2404
    const-string v1, "ReferenceBlackWhite"

    .line 2405
    .line 2406
    const/16 v3, 0x214

    .line 2407
    .line 2408
    move-object/from16 v48, v2

    .line 2409
    .line 2410
    const/4 v2, 0x5

    .line 2411
    invoke-direct {v0, v1, v3, v2}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2412
    .line 2413
    .line 2414
    new-instance v1, LU2/a$d;

    .line 2415
    .line 2416
    const-string v2, "Copyright"

    .line 2417
    .line 2418
    const v3, 0x8298

    .line 2419
    .line 2420
    .line 2421
    move-object/from16 v49, v0

    .line 2422
    .line 2423
    const/4 v0, 0x2

    .line 2424
    invoke-direct {v1, v2, v3, v0}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2425
    .line 2426
    .line 2427
    new-instance v0, LU2/a$d;

    .line 2428
    .line 2429
    const v2, 0x8769

    .line 2430
    .line 2431
    .line 2432
    const/4 v3, 0x4

    .line 2433
    invoke-direct {v0, v10, v2, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2434
    .line 2435
    .line 2436
    new-instance v2, LU2/a$d;

    .line 2437
    .line 2438
    move-object/from16 v51, v0

    .line 2439
    .line 2440
    move-object/from16 v50, v1

    .line 2441
    .line 2442
    move-object/from16 v0, v17

    .line 2443
    .line 2444
    const v1, 0x8825

    .line 2445
    .line 2446
    .line 2447
    invoke-direct {v2, v0, v1, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2448
    .line 2449
    .line 2450
    new-instance v1, LU2/a$d;

    .line 2451
    .line 2452
    const-string v3, "DNGVersion"

    .line 2453
    .line 2454
    move-object/from16 v52, v2

    .line 2455
    .line 2456
    const v2, 0xc612

    .line 2457
    .line 2458
    .line 2459
    move-object/from16 v24, v4

    .line 2460
    .line 2461
    const/4 v4, 0x1

    .line 2462
    invoke-direct {v1, v3, v2, v4}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2463
    .line 2464
    .line 2465
    new-instance v2, LU2/a$d;

    .line 2466
    .line 2467
    const-string v3, "DefaultCropSize"

    .line 2468
    .line 2469
    const v4, 0xc620

    .line 2470
    .line 2471
    .line 2472
    move-object/from16 v53, v1

    .line 2473
    .line 2474
    move-object/from16 v23, v5

    .line 2475
    .line 2476
    const/4 v1, 0x3

    .line 2477
    const/4 v5, 0x4

    .line 2478
    invoke-direct {v2, v4, v1, v3, v5}, LU2/a$d;-><init>(IILjava/lang/String;I)V

    .line 2479
    .line 2480
    .line 2481
    move-object/from16 v54, v2

    .line 2482
    .line 2483
    move-object/from16 v28, v6

    .line 2484
    .line 2485
    move-object/from16 v25, v8

    .line 2486
    .line 2487
    move-object/from16 v27, v9

    .line 2488
    .line 2489
    move-object/from16 v29, v11

    .line 2490
    .line 2491
    move-object/from16 v21, v12

    .line 2492
    .line 2493
    move-object/from16 v36, v14

    .line 2494
    .line 2495
    move-object/from16 v44, v15

    .line 2496
    .line 2497
    filled-new-array/range {v18 .. v54}, [LU2/a$d;

    .line 2498
    .line 2499
    .line 2500
    move-result-object v74

    .line 2501
    new-instance v2, LU2/a$d;

    .line 2502
    .line 2503
    const/16 v11, 0x111

    .line 2504
    .line 2505
    invoke-direct {v2, v13, v11, v1}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2506
    .line 2507
    .line 2508
    sput-object v2, LU2/a;->G:LU2/a$d;

    .line 2509
    .line 2510
    new-instance v1, LU2/a$d;

    .line 2511
    .line 2512
    const-string v2, "ThumbnailImage"

    .line 2513
    .line 2514
    const/4 v3, 0x7

    .line 2515
    const/16 v15, 0x100

    .line 2516
    .line 2517
    invoke-direct {v1, v2, v15, v3}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2518
    .line 2519
    .line 2520
    new-instance v2, LU2/a$d;

    .line 2521
    .line 2522
    const-string v3, "CameraSettingsIFDPointer"

    .line 2523
    .line 2524
    const/16 v4, 0x2020

    .line 2525
    .line 2526
    invoke-direct {v2, v3, v4, v5}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2527
    .line 2528
    .line 2529
    new-instance v3, LU2/a$d;

    .line 2530
    .line 2531
    const-string v4, "ImageProcessingIFDPointer"

    .line 2532
    .line 2533
    const/16 v6, 0x2040

    .line 2534
    .line 2535
    invoke-direct {v3, v4, v6, v5}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2536
    .line 2537
    .line 2538
    filled-new-array {v1, v2, v3}, [LU2/a$d;

    .line 2539
    .line 2540
    .line 2541
    move-result-object v76

    .line 2542
    new-instance v1, LU2/a$d;

    .line 2543
    .line 2544
    const-string v2, "PreviewImageStart"

    .line 2545
    .line 2546
    const/16 v3, 0x101

    .line 2547
    .line 2548
    invoke-direct {v1, v2, v3, v5}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2549
    .line 2550
    .line 2551
    new-instance v2, LU2/a$d;

    .line 2552
    .line 2553
    const-string v3, "PreviewImageLength"

    .line 2554
    .line 2555
    const/16 v8, 0x102

    .line 2556
    .line 2557
    invoke-direct {v2, v3, v8, v5}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2558
    .line 2559
    .line 2560
    filled-new-array {v1, v2}, [LU2/a$d;

    .line 2561
    .line 2562
    .line 2563
    move-result-object v77

    .line 2564
    new-instance v1, LU2/a$d;

    .line 2565
    .line 2566
    const-string v2, "AspectFrame"

    .line 2567
    .line 2568
    const/16 v3, 0x1113

    .line 2569
    .line 2570
    const/4 v8, 0x3

    .line 2571
    invoke-direct {v1, v2, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2572
    .line 2573
    .line 2574
    filled-new-array {v1}, [LU2/a$d;

    .line 2575
    .line 2576
    .line 2577
    move-result-object v78

    .line 2578
    new-instance v1, LU2/a$d;

    .line 2579
    .line 2580
    const-string v2, "ColorSpace"

    .line 2581
    .line 2582
    const/16 v3, 0x37

    .line 2583
    .line 2584
    invoke-direct {v1, v2, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2585
    .line 2586
    .line 2587
    filled-new-array {v1}, [LU2/a$d;

    .line 2588
    .line 2589
    .line 2590
    move-result-object v79

    .line 2591
    move-object/from16 v75, v70

    .line 2592
    .line 2593
    filled-new-array/range {v70 .. v79}, [[LU2/a$d;

    .line 2594
    .line 2595
    .line 2596
    move-result-object v1

    .line 2597
    sput-object v1, LU2/a;->H:[[LU2/a$d;

    .line 2598
    .line 2599
    new-instance v1, LU2/a$d;

    .line 2600
    .line 2601
    const/4 v8, 0x4

    .line 2602
    const/16 v15, 0x14a

    .line 2603
    .line 2604
    invoke-direct {v1, v7, v15, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2605
    .line 2606
    .line 2607
    new-instance v2, LU2/a$d;

    .line 2608
    .line 2609
    const v3, 0x8769

    .line 2610
    .line 2611
    .line 2612
    invoke-direct {v2, v10, v3, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2613
    .line 2614
    .line 2615
    new-instance v3, LU2/a$d;

    .line 2616
    .line 2617
    const v4, 0x8825

    .line 2618
    .line 2619
    .line 2620
    invoke-direct {v3, v0, v4, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2621
    .line 2622
    .line 2623
    new-instance v0, LU2/a$d;

    .line 2624
    .line 2625
    const-string v4, "InteroperabilityIFDPointer"

    .line 2626
    .line 2627
    const v5, 0xa005

    .line 2628
    .line 2629
    .line 2630
    invoke-direct {v0, v4, v5, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2631
    .line 2632
    .line 2633
    new-instance v4, LU2/a$d;

    .line 2634
    .line 2635
    const-string v5, "CameraSettingsIFDPointer"

    .line 2636
    .line 2637
    const/16 v6, 0x2020

    .line 2638
    .line 2639
    const/4 v8, 0x1

    .line 2640
    invoke-direct {v4, v5, v6, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2641
    .line 2642
    .line 2643
    new-instance v5, LU2/a$d;

    .line 2644
    .line 2645
    const-string v6, "ImageProcessingIFDPointer"

    .line 2646
    .line 2647
    const/16 v7, 0x2040

    .line 2648
    .line 2649
    invoke-direct {v5, v6, v7, v8}, LU2/a$d;-><init>(Ljava/lang/String;II)V

    .line 2650
    .line 2651
    .line 2652
    move-object/from16 v20, v0

    .line 2653
    .line 2654
    move-object/from16 v17, v1

    .line 2655
    .line 2656
    move-object/from16 v18, v2

    .line 2657
    .line 2658
    move-object/from16 v19, v3

    .line 2659
    .line 2660
    move-object/from16 v21, v4

    .line 2661
    .line 2662
    move-object/from16 v22, v5

    .line 2663
    .line 2664
    filled-new-array/range {v17 .. v22}, [LU2/a$d;

    .line 2665
    .line 2666
    .line 2667
    move-result-object v0

    .line 2668
    sput-object v0, LU2/a;->I:[LU2/a$d;

    .line 2669
    .line 2670
    const/16 v3, 0xa

    .line 2671
    .line 2672
    new-array v0, v3, [Ljava/util/HashMap;

    .line 2673
    .line 2674
    sput-object v0, LU2/a;->J:[Ljava/util/HashMap;

    .line 2675
    .line 2676
    new-array v0, v3, [Ljava/util/HashMap;

    .line 2677
    .line 2678
    sput-object v0, LU2/a;->K:[Ljava/util/HashMap;

    .line 2679
    .line 2680
    new-instance v0, Ljava/util/HashSet;

    .line 2681
    .line 2682
    const-string v1, "DigitalZoomRatio"

    .line 2683
    .line 2684
    const-string v2, "ExposureTime"

    .line 2685
    .line 2686
    const-string v3, "FNumber"

    .line 2687
    .line 2688
    const-string v4, "SubjectDistance"

    .line 2689
    .line 2690
    const-string v5, "GPSTimeStamp"

    .line 2691
    .line 2692
    filled-new-array {v3, v1, v2, v4, v5}, [Ljava/lang/String;

    .line 2693
    .line 2694
    .line 2695
    move-result-object v1

    .line 2696
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 2697
    .line 2698
    .line 2699
    move-result-object v1

    .line 2700
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 2701
    .line 2702
    .line 2703
    sput-object v0, LU2/a;->L:Ljava/util/HashSet;

    .line 2704
    .line 2705
    new-instance v0, Ljava/util/HashMap;

    .line 2706
    .line 2707
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 2708
    .line 2709
    .line 2710
    sput-object v0, LU2/a;->M:Ljava/util/HashMap;

    .line 2711
    .line 2712
    const-string v0, "US-ASCII"

    .line 2713
    .line 2714
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 2715
    .line 2716
    .line 2717
    move-result-object v0

    .line 2718
    sput-object v0, LU2/a;->N:Ljava/nio/charset/Charset;

    .line 2719
    .line 2720
    const-string v1, "Exif\u0000\u0000"

    .line 2721
    .line 2722
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 2723
    .line 2724
    .line 2725
    move-result-object v1

    .line 2726
    sput-object v1, LU2/a;->O:[B

    .line 2727
    .line 2728
    const-string v1, "http://ns.adobe.com/xap/1.0/\u0000"

    .line 2729
    .line 2730
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 2731
    .line 2732
    .line 2733
    move-result-object v0

    .line 2734
    sput-object v0, LU2/a;->P:[B

    .line 2735
    .line 2736
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2737
    .line 2738
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 2739
    .line 2740
    const-string v2, "yyyy:MM:dd HH:mm:ss"

    .line 2741
    .line 2742
    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 2743
    .line 2744
    .line 2745
    const-string v2, "UTC"

    .line 2746
    .line 2747
    invoke-static {v2}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 2748
    .line 2749
    .line 2750
    move-result-object v2

    .line 2751
    invoke-virtual {v0, v2}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 2752
    .line 2753
    .line 2754
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2755
    .line 2756
    const-string v2, "yyyy-MM-dd HH:mm:ss"

    .line 2757
    .line 2758
    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 2759
    .line 2760
    .line 2761
    const-string v1, "UTC"

    .line 2762
    .line 2763
    invoke-static {v1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 2764
    .line 2765
    .line 2766
    move-result-object v1

    .line 2767
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 2768
    .line 2769
    .line 2770
    const/4 v14, 0x0

    .line 2771
    :goto_0
    sget-object v0, LU2/a;->H:[[LU2/a$d;

    .line 2772
    .line 2773
    array-length v1, v0

    .line 2774
    if-ge v14, v1, :cond_1

    .line 2775
    .line 2776
    sget-object v1, LU2/a;->J:[Ljava/util/HashMap;

    .line 2777
    .line 2778
    new-instance v2, Ljava/util/HashMap;

    .line 2779
    .line 2780
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 2781
    .line 2782
    .line 2783
    aput-object v2, v1, v14

    .line 2784
    .line 2785
    sget-object v1, LU2/a;->K:[Ljava/util/HashMap;

    .line 2786
    .line 2787
    new-instance v2, Ljava/util/HashMap;

    .line 2788
    .line 2789
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 2790
    .line 2791
    .line 2792
    aput-object v2, v1, v14

    .line 2793
    .line 2794
    aget-object v0, v0, v14

    .line 2795
    .line 2796
    array-length v1, v0

    .line 2797
    const/4 v2, 0x0

    .line 2798
    :goto_1
    if-ge v2, v1, :cond_0

    .line 2799
    .line 2800
    aget-object v3, v0, v2

    .line 2801
    .line 2802
    sget-object v4, LU2/a;->J:[Ljava/util/HashMap;

    .line 2803
    .line 2804
    aget-object v4, v4, v14

    .line 2805
    .line 2806
    iget v5, v3, LU2/a$d;->a:I

    .line 2807
    .line 2808
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2809
    .line 2810
    .line 2811
    move-result-object v5

    .line 2812
    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2813
    .line 2814
    .line 2815
    sget-object v4, LU2/a;->K:[Ljava/util/HashMap;

    .line 2816
    .line 2817
    aget-object v4, v4, v14

    .line 2818
    .line 2819
    iget-object v5, v3, LU2/a$d;->b:Ljava/lang/String;

    .line 2820
    .line 2821
    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2822
    .line 2823
    .line 2824
    const/16 v59, 0x1

    .line 2825
    .line 2826
    add-int/lit8 v2, v2, 0x1

    .line 2827
    .line 2828
    goto :goto_1

    .line 2829
    :cond_0
    const/16 v59, 0x1

    .line 2830
    .line 2831
    add-int/lit8 v14, v14, 0x1

    .line 2832
    .line 2833
    goto :goto_0

    .line 2834
    :cond_1
    const/16 v59, 0x1

    .line 2835
    .line 2836
    sget-object v0, LU2/a;->M:Ljava/util/HashMap;

    .line 2837
    .line 2838
    sget-object v1, LU2/a;->I:[LU2/a$d;

    .line 2839
    .line 2840
    const/16 v16, 0x0

    .line 2841
    .line 2842
    aget-object v2, v1, v16

    .line 2843
    .line 2844
    iget v2, v2, LU2/a$d;->a:I

    .line 2845
    .line 2846
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2847
    .line 2848
    .line 2849
    move-result-object v2

    .line 2850
    move-object/from16 v3, v69

    .line 2851
    .line 2852
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2853
    .line 2854
    .line 2855
    aget-object v2, v1, v59

    .line 2856
    .line 2857
    iget v2, v2, LU2/a$d;->a:I

    .line 2858
    .line 2859
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2860
    .line 2861
    .line 2862
    move-result-object v2

    .line 2863
    move-object/from16 v3, v68

    .line 2864
    .line 2865
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2866
    .line 2867
    .line 2868
    const/16 v61, 0x2

    .line 2869
    .line 2870
    aget-object v2, v1, v61

    .line 2871
    .line 2872
    iget v2, v2, LU2/a$d;->a:I

    .line 2873
    .line 2874
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2875
    .line 2876
    .line 2877
    move-result-object v2

    .line 2878
    move-object/from16 v3, v67

    .line 2879
    .line 2880
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2881
    .line 2882
    .line 2883
    const/16 v63, 0x3

    .line 2884
    .line 2885
    aget-object v2, v1, v63

    .line 2886
    .line 2887
    iget v2, v2, LU2/a$d;->a:I

    .line 2888
    .line 2889
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2890
    .line 2891
    .line 2892
    move-result-object v2

    .line 2893
    move-object/from16 v3, v66

    .line 2894
    .line 2895
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2896
    .line 2897
    .line 2898
    const/16 v62, 0x4

    .line 2899
    .line 2900
    aget-object v2, v1, v62

    .line 2901
    .line 2902
    iget v2, v2, LU2/a$d;->a:I

    .line 2903
    .line 2904
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2905
    .line 2906
    .line 2907
    move-result-object v2

    .line 2908
    move-object/from16 v3, v65

    .line 2909
    .line 2910
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2911
    .line 2912
    .line 2913
    const/16 v60, 0x5

    .line 2914
    .line 2915
    aget-object v1, v1, v60

    .line 2916
    .line 2917
    iget v1, v1, LU2/a$d;->a:I

    .line 2918
    .line 2919
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2920
    .line 2921
    .line 2922
    move-result-object v1

    .line 2923
    move-object/from16 v2, v64

    .line 2924
    .line 2925
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2926
    .line 2927
    .line 2928
    const-string v0, ".*[1-9].*"

    .line 2929
    .line 2930
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 2931
    .line 2932
    .line 2933
    const-string v0, "^(\\d{2}):(\\d{2}):(\\d{2})$"

    .line 2934
    .line 2935
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 2936
    .line 2937
    .line 2938
    const-string v0, "^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$"

    .line 2939
    .line 2940
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 2941
    .line 2942
    .line 2943
    const-string v0, "^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$"

    .line 2944
    .line 2945
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 2946
    .line 2947
    .line 2948
    return-void

    .line 2949
    :array_0
    .array-data 1
        -0x1t
        -0x28t
        -0x1t
    .end array-data

    .line 2950
    .line 2951
    .line 2952
    .line 2953
    .line 2954
    .line 2955
    :array_1
    .array-data 1
        0x66t
        0x74t
        0x79t
        0x70t
    .end array-data

    .line 2956
    .line 2957
    .line 2958
    .line 2959
    .line 2960
    .line 2961
    :array_2
    .array-data 1
        0x6dt
        0x69t
        0x66t
        0x31t
    .end array-data

    .line 2962
    .line 2963
    .line 2964
    .line 2965
    .line 2966
    .line 2967
    :array_3
    .array-data 1
        0x68t
        0x65t
        0x69t
        0x63t
    .end array-data

    .line 2968
    .line 2969
    .line 2970
    .line 2971
    .line 2972
    .line 2973
    :array_4
    .array-data 1
        0x4ft
        0x4ct
        0x59t
        0x4dt
        0x50t
        0x0t
    .end array-data

    .line 2974
    .line 2975
    .line 2976
    .line 2977
    .line 2978
    .line 2979
    .line 2980
    nop

    .line 2981
    :array_5
    .array-data 1
        0x4ft
        0x4ct
        0x59t
        0x4dt
        0x50t
        0x55t
        0x53t
        0x0t
        0x49t
        0x49t
    .end array-data

    .line 2982
    .line 2983
    .line 2984
    .line 2985
    .line 2986
    .line 2987
    .line 2988
    .line 2989
    .line 2990
    nop

    .line 2991
    :array_6
    .array-data 1
        -0x77t
        0x50t
        0x4et
        0x47t
        0xdt
        0xat
        0x1at
        0xat
    .end array-data

    .line 2992
    .line 2993
    .line 2994
    .line 2995
    .line 2996
    .line 2997
    .line 2998
    .line 2999
    :array_7
    .array-data 1
        0x65t
        0x58t
        0x49t
        0x66t
    .end array-data

    .line 3000
    .line 3001
    .line 3002
    .line 3003
    .line 3004
    .line 3005
    :array_8
    .array-data 1
        0x49t
        0x48t
        0x44t
        0x52t
    .end array-data

    .line 3006
    .line 3007
    .line 3008
    .line 3009
    .line 3010
    .line 3011
    :array_9
    .array-data 1
        0x49t
        0x45t
        0x4et
        0x44t
    .end array-data

    .line 3012
    .line 3013
    .line 3014
    .line 3015
    .line 3016
    .line 3017
    :array_a
    .array-data 1
        0x52t
        0x49t
        0x46t
        0x46t
    .end array-data

    .line 3018
    .line 3019
    .line 3020
    .line 3021
    .line 3022
    .line 3023
    :array_b
    .array-data 1
        0x57t
        0x45t
        0x42t
        0x50t
    .end array-data

    .line 3024
    .line 3025
    .line 3026
    .line 3027
    .line 3028
    .line 3029
    :array_c
    .array-data 1
        0x45t
        0x58t
        0x49t
        0x46t
    .end array-data

    .line 3030
    .line 3031
    .line 3032
    .line 3033
    .line 3034
    .line 3035
    :array_d
    .array-data 4
        0x0
        0x1
        0x1
        0x2
        0x4
        0x8
        0x1
        0x1
        0x2
        0x4
        0x8
        0x4
        0x8
        0x1
    .end array-data

    .line 3036
    .line 3037
    .line 3038
    .line 3039
    .line 3040
    .line 3041
    .line 3042
    .line 3043
    .line 3044
    .line 3045
    .line 3046
    .line 3047
    .line 3048
    .line 3049
    .line 3050
    .line 3051
    .line 3052
    .line 3053
    .line 3054
    .line 3055
    .line 3056
    .line 3057
    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    :array_e
    .array-data 1
        0x41t
        0x53t
        0x43t
        0x49t
        0x49t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LU2/a;->H:[[LU2/a$d;

    .line 5
    .line 6
    array-length v1, v0

    .line 7
    new-array v1, v1, [Ljava/util/HashMap;

    .line 8
    .line 9
    iput-object v1, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v1, Ljava/util/HashSet;

    .line 12
    .line 13
    array-length v2, v0

    .line 14
    invoke-direct {v1, v2}, Ljava/util/HashSet;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, LU2/a;->e:Ljava/util/HashSet;

    .line 18
    .line 19
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 20
    .line 21
    iput-object v1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 22
    .line 23
    if-eqz p1, :cond_e

    .line 24
    .line 25
    instance-of v1, p1, Landroid/content/res/AssetManager$AssetInputStream;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    move-object v1, p1

    .line 31
    check-cast v1, Landroid/content/res/AssetManager$AssetInputStream;

    .line 32
    .line 33
    iput-object v1, p0, LU2/a;->b:Landroid/content/res/AssetManager$AssetInputStream;

    .line 34
    .line 35
    iput-object v2, p0, LU2/a;->a:Ljava/io/FileDescriptor;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    instance-of v1, p1, Ljava/io/FileInputStream;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    move-object v1, p1

    .line 43
    check-cast v1, Ljava/io/FileInputStream;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/io/FileInputStream;->getFD()Ljava/io/FileDescriptor;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    :try_start_0
    sget v4, Landroid/system/OsConstants;->SEEK_CUR:I

    .line 50
    .line 51
    const-wide/16 v5, 0x0

    .line 52
    .line 53
    invoke-static {v3, v5, v6, v4}, LU2/b$a;->c(Ljava/io/FileDescriptor;JI)J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    iput-object v2, p0, LU2/a;->b:Landroid/content/res/AssetManager$AssetInputStream;

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/io/FileInputStream;->getFD()Ljava/io/FileDescriptor;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iput-object v1, p0, LU2/a;->a:Ljava/io/FileDescriptor;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catch_0
    :cond_1
    iput-object v2, p0, LU2/a;->b:Landroid/content/res/AssetManager$AssetInputStream;

    .line 66
    .line 67
    iput-object v2, p0, LU2/a;->a:Ljava/io/FileDescriptor;

    .line 68
    .line 69
    :goto_0
    sget-boolean v1, LU2/a;->l:Z

    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    move v3, v2

    .line 73
    :goto_1
    :try_start_1
    array-length v4, v0

    .line 74
    if-ge v3, v4, :cond_2

    .line 75
    .line 76
    iget-object v4, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 77
    .line 78
    new-instance v5, Ljava/util/HashMap;

    .line 79
    .line 80
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 81
    .line 82
    .line 83
    aput-object v5, v4, v3

    .line 84
    .line 85
    add-int/lit8 v3, v3, 0x1

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    goto/16 :goto_6

    .line 90
    .line 91
    :cond_2
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 92
    .line 93
    const/16 v3, 0x1388

    .line 94
    .line 95
    invoke-direct {v0, p1, v3}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v0}, LU2/a;->g(Ljava/io/BufferedInputStream;)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    iput p1, p0, LU2/a;->c:I

    .line 103
    .line 104
    const/16 v3, 0xe

    .line 105
    .line 106
    const/16 v4, 0xd

    .line 107
    .line 108
    const/16 v5, 0x9

    .line 109
    .line 110
    const/4 v6, 0x4

    .line 111
    if-eq p1, v6, :cond_7

    .line 112
    .line 113
    if-eq p1, v5, :cond_7

    .line 114
    .line 115
    if-eq p1, v4, :cond_7

    .line 116
    .line 117
    if-ne p1, v3, :cond_3

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_3
    new-instance p1, LU2/a$f;

    .line 121
    .line 122
    invoke-direct {p1, v0}, LU2/a$f;-><init>(Ljava/io/InputStream;)V

    .line 123
    .line 124
    .line 125
    iget v0, p0, LU2/a;->c:I

    .line 126
    .line 127
    const/16 v2, 0xc

    .line 128
    .line 129
    if-ne v0, v2, :cond_4

    .line 130
    .line 131
    invoke-virtual {p0, p1}, LU2/a;->e(LU2/a$f;)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_4
    const/4 v2, 0x7

    .line 136
    if-ne v0, v2, :cond_5

    .line 137
    .line 138
    invoke-virtual {p0, p1}, LU2/a;->h(LU2/a$f;)V

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_5
    const/16 v2, 0xa

    .line 143
    .line 144
    if-ne v0, v2, :cond_6

    .line 145
    .line 146
    invoke-virtual {p0, p1}, LU2/a;->l(LU2/a$f;)V

    .line 147
    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_6
    invoke-virtual {p0, p1}, LU2/a;->k(LU2/a$f;)V

    .line 151
    .line 152
    .line 153
    :goto_2
    iget v0, p0, LU2/a;->h:I

    .line 154
    .line 155
    int-to-long v2, v0

    .line 156
    invoke-virtual {p1, v2, v3}, LU2/a$f;->b(J)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, p1}, LU2/a;->v(LU2/a$b;)V

    .line 160
    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_7
    :goto_3
    new-instance p1, LU2/a$b;

    .line 164
    .line 165
    invoke-direct {p1, v0}, LU2/a$b;-><init>(Ljava/io/InputStream;)V

    .line 166
    .line 167
    .line 168
    iget v0, p0, LU2/a;->c:I

    .line 169
    .line 170
    if-ne v0, v6, :cond_8

    .line 171
    .line 172
    invoke-virtual {p0, p1, v2, v2}, LU2/a;->f(LU2/a$b;II)V

    .line 173
    .line 174
    .line 175
    goto :goto_4

    .line 176
    :cond_8
    if-ne v0, v4, :cond_9

    .line 177
    .line 178
    invoke-virtual {p0, p1}, LU2/a;->i(LU2/a$b;)V

    .line 179
    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_9
    if-ne v0, v5, :cond_a

    .line 183
    .line 184
    invoke-virtual {p0, p1}, LU2/a;->j(LU2/a$b;)V

    .line 185
    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_a
    if-ne v0, v3, :cond_b

    .line 189
    .line 190
    invoke-virtual {p0, p1}, LU2/a;->m(LU2/a$b;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 191
    .line 192
    .line 193
    :cond_b
    :goto_4
    invoke-virtual {p0}, LU2/a;->a()V

    .line 194
    .line 195
    .line 196
    if-eqz v1, :cond_d

    .line 197
    .line 198
    :goto_5
    invoke-virtual {p0}, LU2/a;->q()V

    .line 199
    .line 200
    .line 201
    goto :goto_7

    .line 202
    :goto_6
    invoke-virtual {p0}, LU2/a;->a()V

    .line 203
    .line 204
    .line 205
    if-eqz v1, :cond_c

    .line 206
    .line 207
    invoke-virtual {p0}, LU2/a;->q()V

    .line 208
    .line 209
    .line 210
    :cond_c
    throw p1

    .line 211
    :catch_1
    invoke-virtual {p0}, LU2/a;->a()V

    .line 212
    .line 213
    .line 214
    if-eqz v1, :cond_d

    .line 215
    .line 216
    goto :goto_5

    .line 217
    :cond_d
    :goto_7
    return-void

    .line 218
    :cond_e
    new-instance p0, Ljava/lang/NullPointerException;

    .line 219
    .line 220
    const-string p1, "inputStream cannot be null"

    .line 221
    .line 222
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    throw p0
.end method

.method public static r(LU2/a$b;)Ljava/nio/ByteOrder;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LU2/a$b;->readShort()S

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/16 v0, 0x4949

    .line 6
    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    const/16 v0, 0x4d4d

    .line 10
    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    .line 13
    sget-object p0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v2, "Invalid byte order: "

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0

    .line 40
    :cond_1
    sget-object p0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 41
    .line 42
    return-object p0
.end method


# virtual methods
.method public final a()V
    .locals 8

    .line 1
    const-string v0, "DateTimeOriginal"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LU2/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-string v3, "DateTime"

    .line 13
    .line 14
    invoke-virtual {p0, v3}, LU2/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    aget-object v4, v1, v2

    .line 21
    .line 22
    const-string v5, "\u0000"

    .line 23
    .line 24
    invoke-virtual {v0, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v5, LU2/a;->N:Ljava/nio/charset/Charset;

    .line 29
    .line 30
    invoke-virtual {v0, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v5, LU2/a$c;

    .line 35
    .line 36
    array-length v6, v0

    .line 37
    const/4 v7, 0x2

    .line 38
    invoke-direct {v5, v0, v7, v6}, LU2/a$c;-><init>([BII)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v4, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    :cond_0
    const-string v0, "ImageWidth"

    .line 45
    .line 46
    invoke-virtual {p0, v0}, LU2/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const-wide/16 v4, 0x0

    .line 51
    .line 52
    if-nez v3, :cond_1

    .line 53
    .line 54
    aget-object v3, v1, v2

    .line 55
    .line 56
    iget-object v6, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 57
    .line 58
    invoke-static {v4, v5, v6}, LU2/a$c;->a(JLjava/nio/ByteOrder;)LU2/a$c;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v3, v0, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    :cond_1
    const-string v0, "ImageLength"

    .line 66
    .line 67
    invoke-virtual {p0, v0}, LU2/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    if-nez v3, :cond_2

    .line 72
    .line 73
    aget-object v3, v1, v2

    .line 74
    .line 75
    iget-object v6, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 76
    .line 77
    invoke-static {v4, v5, v6}, LU2/a$c;->a(JLjava/nio/ByteOrder;)LU2/a$c;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-virtual {v3, v0, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    :cond_2
    const-string v0, "Orientation"

    .line 85
    .line 86
    invoke-virtual {p0, v0}, LU2/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    if-nez v3, :cond_3

    .line 91
    .line 92
    aget-object v2, v1, v2

    .line 93
    .line 94
    iget-object v3, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 95
    .line 96
    invoke-static {v4, v5, v3}, LU2/a$c;->a(JLjava/nio/ByteOrder;)LU2/a$c;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v2, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    :cond_3
    const-string v0, "LightSource"

    .line 104
    .line 105
    invoke-virtual {p0, v0}, LU2/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    if-nez v2, :cond_4

    .line 110
    .line 111
    const/4 v2, 0x1

    .line 112
    aget-object v1, v1, v2

    .line 113
    .line 114
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 115
    .line 116
    invoke-static {v4, v5, p0}, LU2/a$c;->a(JLjava/nio/ByteOrder;)LU2/a$c;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {v1, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    :cond_4
    return-void
.end method

.method public final b(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, LU2/a;->d(Ljava/lang/String;)LU2/a$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    sget-object v2, LU2/a;->L:Ljava/util/HashSet;

    .line 9
    .line 10
    invoke-virtual {v2, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, LU2/a$c;->f(Ljava/nio/ByteOrder;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const-string v2, "GPSTimeStamp"

    .line 24
    .line 25
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_4

    .line 30
    .line 31
    const/4 p1, 0x5

    .line 32
    iget v2, v0, LU2/a$c;->a:I

    .line 33
    .line 34
    if-eq v2, p1, :cond_1

    .line 35
    .line 36
    const/16 p1, 0xa

    .line 37
    .line 38
    if-eq v2, p1, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 42
    .line 43
    invoke-virtual {v0, p0}, LU2/a$c;->g(Ljava/nio/ByteOrder;)Ljava/io/Serializable;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, [LU2/a$e;

    .line 48
    .line 49
    if-eqz p0, :cond_3

    .line 50
    .line 51
    array-length p1, p0

    .line 52
    const/4 v0, 0x3

    .line 53
    if-eq p1, v0, :cond_2

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    const/4 p1, 0x0

    .line 57
    aget-object p1, p0, p1

    .line 58
    .line 59
    iget-wide v0, p1, LU2/a$e;->a:J

    .line 60
    .line 61
    long-to-float v0, v0

    .line 62
    iget-wide v1, p1, LU2/a$e;->b:J

    .line 63
    .line 64
    long-to-float p1, v1

    .line 65
    div-float/2addr v0, p1

    .line 66
    float-to-int p1, v0

    .line 67
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const/4 v0, 0x1

    .line 72
    aget-object v0, p0, v0

    .line 73
    .line 74
    iget-wide v1, v0, LU2/a$e;->a:J

    .line 75
    .line 76
    long-to-float v1, v1

    .line 77
    iget-wide v2, v0, LU2/a$e;->b:J

    .line 78
    .line 79
    long-to-float v0, v2

    .line 80
    div-float/2addr v1, v0

    .line 81
    float-to-int v0, v1

    .line 82
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const/4 v1, 0x2

    .line 87
    aget-object p0, p0, v1

    .line 88
    .line 89
    iget-wide v1, p0, LU2/a$e;->a:J

    .line 90
    .line 91
    long-to-float v1, v1

    .line 92
    iget-wide v2, p0, LU2/a$e;->b:J

    .line 93
    .line 94
    long-to-float p0, v2

    .line 95
    div-float/2addr v1, p0

    .line 96
    float-to-int p0, v1

    .line 97
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    filled-new-array {p1, v0, p0}, [Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    const-string p1, "%02d:%02d:%02d"

    .line 106
    .line 107
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0

    .line 112
    :cond_3
    :goto_0
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    return-object v1

    .line 116
    :cond_4
    :try_start_0
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 117
    .line 118
    invoke-virtual {v0, p0}, LU2/a$c;->d(Ljava/nio/ByteOrder;)D

    .line 119
    .line 120
    .line 121
    move-result-wide p0

    .line 122
    invoke-static {p0, p1}, Ljava/lang/Double;->toString(D)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    return-object p0

    .line 127
    :catch_0
    :cond_5
    :goto_1
    return-object v1
.end method

.method public final c()I
    .locals 1

    .line 1
    const-string v0, "Orientation"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LU2/a;->d(Ljava/lang/String;)LU2/a$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    :try_start_0
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 11
    .line 12
    invoke-virtual {v0, p0}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 13
    .line 14
    .line 15
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return p0

    .line 17
    :catch_0
    :goto_0
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public final d(Ljava/lang/String;)LU2/a$c;
    .locals 2

    .line 1
    const-string v0, "ISOSpeedRatings"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string p1, "PhotographicSensitivity"

    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    sget-object v1, LU2/a;->H:[[LU2/a$d;

    .line 13
    .line 14
    array-length v1, v1

    .line 15
    if-ge v0, v1, :cond_2

    .line 16
    .line 17
    iget-object v1, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 18
    .line 19
    aget-object v1, v1, v0

    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, LU2/a$c;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method public final e(LU2/a$f;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "yes"

    .line 2
    .line 3
    new-instance v1, Landroid/media/MediaMetadataRetriever;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/media/MediaMetadataRetriever;-><init>()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    new-instance v2, LU2/a$a;

    .line 9
    .line 10
    invoke-direct {v2, p1}, LU2/a$a;-><init>(LU2/a$f;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v1, v2}, LU2/b$b;->a(Landroid/media/MediaMetadataRetriever;Landroid/media/MediaDataSource;)V

    .line 14
    .line 15
    .line 16
    const/16 v2, 0x21

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/16 v3, 0x22

    .line 23
    .line 24
    invoke-virtual {v1, v3}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/16 v4, 0x1a

    .line 29
    .line 30
    invoke-virtual {v1, v4}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    const/16 v5, 0x11

    .line 35
    .line 36
    invoke-virtual {v1, v5}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_0

    .line 45
    .line 46
    const/16 v0, 0x1d

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/16 v4, 0x1e

    .line 53
    .line 54
    invoke-virtual {v1, v4}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    const/16 v5, 0x1f

    .line 59
    .line 60
    invoke-virtual {v1, v5}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception p0

    .line 66
    goto/16 :goto_3

    .line 67
    .line 68
    :cond_0
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    const/16 v0, 0x12

    .line 75
    .line 76
    invoke-virtual {v1, v0}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/16 v4, 0x13

    .line 81
    .line 82
    invoke-virtual {v1, v4}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    const/16 v5, 0x18

    .line 87
    .line 88
    invoke-virtual {v1, v5}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    goto :goto_0

    .line 93
    :cond_1
    const/4 v0, 0x0

    .line 94
    move-object v4, v0

    .line 95
    move-object v5, v4

    .line 96
    :goto_0
    iget-object v6, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 97
    .line 98
    const/4 v7, 0x0

    .line 99
    if-eqz v0, :cond_2

    .line 100
    .line 101
    :try_start_1
    aget-object v8, v6, v7

    .line 102
    .line 103
    const-string v9, "ImageWidth"

    .line 104
    .line 105
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iget-object v10, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 110
    .line 111
    invoke-static {v0, v10}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v8, v9, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    :cond_2
    if-eqz v4, :cond_3

    .line 119
    .line 120
    aget-object v0, v6, v7

    .line 121
    .line 122
    const-string v8, "ImageLength"

    .line 123
    .line 124
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    iget-object v9, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 129
    .line 130
    invoke-static {v4, v9}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-virtual {v0, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    :cond_3
    const/4 v0, 0x6

    .line 138
    if-eqz v5, :cond_7

    .line 139
    .line 140
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    const/16 v5, 0x5a

    .line 145
    .line 146
    if-eq v4, v5, :cond_6

    .line 147
    .line 148
    const/16 v5, 0xb4

    .line 149
    .line 150
    if-eq v4, v5, :cond_5

    .line 151
    .line 152
    const/16 v5, 0x10e

    .line 153
    .line 154
    if-eq v4, v5, :cond_4

    .line 155
    .line 156
    const/4 v4, 0x1

    .line 157
    goto :goto_1

    .line 158
    :cond_4
    const/16 v4, 0x8

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_5
    const/4 v4, 0x3

    .line 162
    goto :goto_1

    .line 163
    :cond_6
    move v4, v0

    .line 164
    :goto_1
    aget-object v5, v6, v7

    .line 165
    .line 166
    const-string v6, "Orientation"

    .line 167
    .line 168
    iget-object v8, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 169
    .line 170
    invoke-static {v4, v8}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-virtual {v5, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    :cond_7
    if-eqz v2, :cond_a

    .line 178
    .line 179
    if-eqz v3, :cond_a

    .line 180
    .line 181
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-le v3, v0, :cond_9

    .line 190
    .line 191
    int-to-long v4, v2

    .line 192
    invoke-virtual {p1, v4, v5}, LU2/a$f;->b(J)V

    .line 193
    .line 194
    .line 195
    new-array v4, v0, [B

    .line 196
    .line 197
    invoke-virtual {p1, v4}, LU2/a$b;->readFully([B)V

    .line 198
    .line 199
    .line 200
    add-int/2addr v2, v0

    .line 201
    add-int/lit8 v3, v3, -0x6

    .line 202
    .line 203
    sget-object v0, LU2/a;->O:[B

    .line 204
    .line 205
    invoke-static {v4, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_8

    .line 210
    .line 211
    new-array v0, v3, [B

    .line 212
    .line 213
    invoke-virtual {p1, v0}, LU2/a$b;->readFully([B)V

    .line 214
    .line 215
    .line 216
    iput v2, p0, LU2/a;->h:I

    .line 217
    .line 218
    invoke-virtual {p0, v7, v0}, LU2/a;->s(I[B)V

    .line 219
    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_8
    new-instance p0, Ljava/io/IOException;

    .line 223
    .line 224
    const-string p1, "Invalid identifier"

    .line 225
    .line 226
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw p0

    .line 230
    :cond_9
    new-instance p0, Ljava/io/IOException;

    .line 231
    .line 232
    const-string p1, "Invalid exif length"

    .line 233
    .line 234
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p0
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 238
    :cond_a
    :goto_2
    invoke-virtual {v1}, Landroid/media/MediaMetadataRetriever;->release()V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :catch_0
    :try_start_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 243
    .line 244
    const-string p1, "Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported."

    .line 245
    .line 246
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 250
    :goto_3
    invoke-virtual {v1}, Landroid/media/MediaMetadataRetriever;->release()V

    .line 251
    .line 252
    .line 253
    throw p0
.end method

.method public final f(LU2/a$b;II)V
    .locals 22
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    sget-boolean v3, LU2/a;->l:Z

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object v4, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 15
    .line 16
    iput-object v4, v1, LU2/a$b;->c:Ljava/nio/ByteOrder;

    .line 17
    .line 18
    invoke-virtual {v1}, LU2/a$b;->readByte()B

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const-string v5, "Invalid marker: "

    .line 23
    .line 24
    const/4 v6, -0x1

    .line 25
    if-ne v4, v6, :cond_17

    .line 26
    .line 27
    invoke-virtual {v1}, LU2/a$b;->readByte()B

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    const/16 v8, -0x28

    .line 32
    .line 33
    if-ne v7, v8, :cond_16

    .line 34
    .line 35
    const/4 v4, 0x2

    .line 36
    move v5, v4

    .line 37
    :goto_0
    invoke-virtual {v1}, LU2/a$b;->readByte()B

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-ne v7, v6, :cond_15

    .line 42
    .line 43
    invoke-virtual {v1}, LU2/a$b;->readByte()B

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    and-int/lit16 v8, v7, 0xff

    .line 50
    .line 51
    invoke-static {v8}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    :cond_1
    const/16 v8, -0x27

    .line 55
    .line 56
    if-eq v7, v8, :cond_14

    .line 57
    .line 58
    const/16 v8, -0x26

    .line 59
    .line 60
    if-ne v7, v8, :cond_2

    .line 61
    .line 62
    goto/16 :goto_9

    .line 63
    .line 64
    :cond_2
    invoke-virtual {v1}, LU2/a$b;->readUnsignedShort()I

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    add-int/lit8 v9, v8, -0x2

    .line 69
    .line 70
    const/4 v10, 0x4

    .line 71
    add-int/2addr v5, v10

    .line 72
    if-eqz v3, :cond_3

    .line 73
    .line 74
    and-int/lit16 v11, v7, 0xff

    .line 75
    .line 76
    invoke-static {v11}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    :cond_3
    const-string v11, "Invalid length"

    .line 80
    .line 81
    if-ltz v9, :cond_13

    .line 82
    .line 83
    iget-object v12, v0, LU2/a;->d:[Ljava/util/HashMap;

    .line 84
    .line 85
    const/4 v13, 0x0

    .line 86
    const/16 v14, -0x1f

    .line 87
    .line 88
    if-eq v7, v14, :cond_8

    .line 89
    .line 90
    const/4 v14, -0x2

    .line 91
    const/4 v15, 0x1

    .line 92
    if-eq v7, v14, :cond_6

    .line 93
    .line 94
    packed-switch v7, :pswitch_data_0

    .line 95
    .line 96
    .line 97
    packed-switch v7, :pswitch_data_1

    .line 98
    .line 99
    .line 100
    packed-switch v7, :pswitch_data_2

    .line 101
    .line 102
    .line 103
    packed-switch v7, :pswitch_data_3

    .line 104
    .line 105
    .line 106
    goto/16 :goto_8

    .line 107
    .line 108
    :pswitch_0
    invoke-virtual {v1, v15}, LU2/a$b;->a(I)V

    .line 109
    .line 110
    .line 111
    aget-object v7, v12, v2

    .line 112
    .line 113
    if-eq v2, v10, :cond_4

    .line 114
    .line 115
    const-string v9, "ImageLength"

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_4
    const-string v9, "ThumbnailImageLength"

    .line 119
    .line 120
    :goto_1
    invoke-virtual {v1}, LU2/a$b;->readUnsignedShort()I

    .line 121
    .line 122
    .line 123
    move-result v13

    .line 124
    int-to-long v13, v13

    .line 125
    iget-object v15, v0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 126
    .line 127
    invoke-static {v13, v14, v15}, LU2/a$c;->a(JLjava/nio/ByteOrder;)LU2/a$c;

    .line 128
    .line 129
    .line 130
    move-result-object v13

    .line 131
    invoke-virtual {v7, v9, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    aget-object v7, v12, v2

    .line 135
    .line 136
    if-eq v2, v10, :cond_5

    .line 137
    .line 138
    const-string v9, "ImageWidth"

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_5
    const-string v9, "ThumbnailImageWidth"

    .line 142
    .line 143
    :goto_2
    invoke-virtual {v1}, LU2/a$b;->readUnsignedShort()I

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    int-to-long v12, v10

    .line 148
    iget-object v10, v0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 149
    .line 150
    invoke-static {v12, v13, v10}, LU2/a$c;->a(JLjava/nio/ByteOrder;)LU2/a$c;

    .line 151
    .line 152
    .line 153
    move-result-object v10

    .line 154
    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    add-int/lit8 v9, v8, -0x7

    .line 158
    .line 159
    goto/16 :goto_8

    .line 160
    .line 161
    :cond_6
    new-array v7, v9, [B

    .line 162
    .line 163
    invoke-virtual {v1, v7}, LU2/a$b;->readFully([B)V

    .line 164
    .line 165
    .line 166
    const-string v8, "UserComment"

    .line 167
    .line 168
    invoke-virtual {v0, v8}, LU2/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v9

    .line 172
    if-nez v9, :cond_7

    .line 173
    .line 174
    aget-object v9, v12, v15

    .line 175
    .line 176
    new-instance v10, Ljava/lang/String;

    .line 177
    .line 178
    sget-object v12, LU2/a;->N:Ljava/nio/charset/Charset;

    .line 179
    .line 180
    invoke-direct {v10, v7, v12}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 181
    .line 182
    .line 183
    const-string v7, "\u0000"

    .line 184
    .line 185
    invoke-virtual {v10, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v7

    .line 189
    invoke-virtual {v7, v12}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 190
    .line 191
    .line 192
    move-result-object v7

    .line 193
    new-instance v10, LU2/a$c;

    .line 194
    .line 195
    array-length v12, v7

    .line 196
    invoke-direct {v10, v7, v4, v12}, LU2/a$c;-><init>([BII)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v9, v8, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    :cond_7
    :goto_3
    move v9, v13

    .line 203
    goto/16 :goto_8

    .line 204
    .line 205
    :cond_8
    new-array v7, v9, [B

    .line 206
    .line 207
    invoke-virtual {v1, v7}, LU2/a$b;->readFully([B)V

    .line 208
    .line 209
    .line 210
    add-int v8, v5, v9

    .line 211
    .line 212
    sget-object v10, LU2/a;->O:[B

    .line 213
    .line 214
    if-nez v10, :cond_9

    .line 215
    .line 216
    goto :goto_5

    .line 217
    :cond_9
    array-length v14, v10

    .line 218
    if-ge v9, v14, :cond_a

    .line 219
    .line 220
    goto :goto_5

    .line 221
    :cond_a
    move v14, v13

    .line 222
    :goto_4
    array-length v15, v10

    .line 223
    if-ge v14, v15, :cond_10

    .line 224
    .line 225
    aget-byte v15, v7, v14

    .line 226
    .line 227
    aget-byte v4, v10, v14

    .line 228
    .line 229
    if-eq v15, v4, :cond_f

    .line 230
    .line 231
    :goto_5
    sget-object v4, LU2/a;->P:[B

    .line 232
    .line 233
    if-nez v4, :cond_b

    .line 234
    .line 235
    goto :goto_7

    .line 236
    :cond_b
    array-length v10, v4

    .line 237
    if-ge v9, v10, :cond_c

    .line 238
    .line 239
    goto :goto_7

    .line 240
    :cond_c
    move v10, v13

    .line 241
    :goto_6
    array-length v14, v4

    .line 242
    if-ge v10, v14, :cond_e

    .line 243
    .line 244
    aget-byte v14, v7, v10

    .line 245
    .line 246
    aget-byte v15, v4, v10

    .line 247
    .line 248
    if-eq v14, v15, :cond_d

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_d
    add-int/lit8 v10, v10, 0x1

    .line 252
    .line 253
    goto :goto_6

    .line 254
    :cond_e
    array-length v10, v4

    .line 255
    add-int/2addr v5, v10

    .line 256
    array-length v4, v4

    .line 257
    invoke-static {v7, v4, v9}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    const-string v7, "Xmp"

    .line 262
    .line 263
    invoke-virtual {v0, v7}, LU2/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v9

    .line 267
    if-nez v9, :cond_11

    .line 268
    .line 269
    aget-object v9, v12, v13

    .line 270
    .line 271
    new-instance v16, LU2/a$c;

    .line 272
    .line 273
    array-length v10, v4

    .line 274
    int-to-long v14, v5

    .line 275
    const/16 v20, 0x1

    .line 276
    .line 277
    move-object/from16 v19, v4

    .line 278
    .line 279
    move/from16 v21, v10

    .line 280
    .line 281
    move-wide/from16 v17, v14

    .line 282
    .line 283
    invoke-direct/range {v16 .. v21}, LU2/a$c;-><init>(J[BII)V

    .line 284
    .line 285
    .line 286
    move-object/from16 v4, v16

    .line 287
    .line 288
    invoke-virtual {v9, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    goto :goto_7

    .line 292
    :cond_f
    add-int/lit8 v14, v14, 0x1

    .line 293
    .line 294
    const/4 v4, 0x2

    .line 295
    goto :goto_4

    .line 296
    :cond_10
    array-length v4, v10

    .line 297
    invoke-static {v7, v4, v9}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 298
    .line 299
    .line 300
    move-result-object v4

    .line 301
    add-int v5, p2, v5

    .line 302
    .line 303
    array-length v7, v10

    .line 304
    add-int/2addr v5, v7

    .line 305
    iput v5, v0, LU2/a;->h:I

    .line 306
    .line 307
    invoke-virtual {v0, v2, v4}, LU2/a;->s(I[B)V

    .line 308
    .line 309
    .line 310
    new-instance v5, LU2/a$b;

    .line 311
    .line 312
    invoke-direct {v5, v4}, LU2/a$b;-><init>([B)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v0, v5}, LU2/a;->v(LU2/a$b;)V

    .line 316
    .line 317
    .line 318
    :cond_11
    :goto_7
    move v5, v8

    .line 319
    goto :goto_3

    .line 320
    :goto_8
    if-ltz v9, :cond_12

    .line 321
    .line 322
    invoke-virtual {v1, v9}, LU2/a$b;->a(I)V

    .line 323
    .line 324
    .line 325
    add-int/2addr v5, v9

    .line 326
    const/4 v4, 0x2

    .line 327
    goto/16 :goto_0

    .line 328
    .line 329
    :cond_12
    new-instance v0, Ljava/io/IOException;

    .line 330
    .line 331
    invoke-direct {v0, v11}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    throw v0

    .line 335
    :cond_13
    new-instance v0, Ljava/io/IOException;

    .line 336
    .line 337
    invoke-direct {v0, v11}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    throw v0

    .line 341
    :cond_14
    :goto_9
    iget-object v0, v0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 342
    .line 343
    iput-object v0, v1, LU2/a$b;->c:Ljava/nio/ByteOrder;

    .line 344
    .line 345
    return-void

    .line 346
    :cond_15
    new-instance v0, Ljava/io/IOException;

    .line 347
    .line 348
    new-instance v1, Ljava/lang/StringBuilder;

    .line 349
    .line 350
    const-string v2, "Invalid marker:"

    .line 351
    .line 352
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    and-int/lit16 v2, v7, 0xff

    .line 356
    .line 357
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v2

    .line 361
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw v0

    .line 372
    :cond_16
    new-instance v0, Ljava/io/IOException;

    .line 373
    .line 374
    new-instance v1, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    and-int/lit16 v2, v4, 0xff

    .line 380
    .line 381
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v2

    .line 385
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    throw v0

    .line 396
    :cond_17
    new-instance v0, Ljava/io/IOException;

    .line 397
    .line 398
    new-instance v1, Ljava/lang/StringBuilder;

    .line 399
    .line 400
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    and-int/lit16 v2, v4, 0xff

    .line 404
    .line 405
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 410
    .line 411
    .line 412
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    throw v0

    .line 420
    nop

    .line 421
    :pswitch_data_0
    .packed-switch -0x40
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    :pswitch_data_1
    .packed-switch -0x3b
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    :pswitch_data_2
    .packed-switch -0x37
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    :pswitch_data_3
    .packed-switch -0x33
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Ljava/io/BufferedInputStream;)I
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/16 v2, 0x1388

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Ljava/io/BufferedInputStream;->mark(I)V

    .line 8
    .line 9
    .line 10
    new-array v3, v2, [B

    .line 11
    .line 12
    invoke-virtual {v1, v3}, Ljava/io/InputStream;->read([B)I

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/io/BufferedInputStream;->reset()V

    .line 16
    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_0
    sget-object v5, LU2/a;->q:[B

    .line 20
    .line 21
    array-length v6, v5

    .line 22
    const/4 v7, 0x4

    .line 23
    if-ge v4, v6, :cond_20

    .line 24
    .line 25
    aget-byte v6, v3, v4

    .line 26
    .line 27
    aget-byte v5, v5, v4

    .line 28
    .line 29
    if-eq v6, v5, :cond_1f

    .line 30
    .line 31
    const-string v4, "FUJIFILMCCD-RAW"

    .line 32
    .line 33
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-virtual {v4, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const/4 v5, 0x0

    .line 42
    :goto_1
    array-length v6, v4

    .line 43
    if-ge v5, v6, :cond_1e

    .line 44
    .line 45
    aget-byte v6, v3, v5

    .line 46
    .line 47
    aget-byte v8, v4, v5

    .line 48
    .line 49
    if-eq v6, v8, :cond_1d

    .line 50
    .line 51
    const/4 v4, 0x1

    .line 52
    const/4 v5, 0x0

    .line 53
    :try_start_0
    new-instance v6, LU2/a$b;

    .line 54
    .line 55
    invoke-direct {v6, v3}, LU2/a$b;-><init>([B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 56
    .line 57
    .line 58
    :try_start_1
    invoke-virtual {v6}, LU2/a$b;->readInt()I

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    int-to-long v8, v8

    .line 63
    new-array v10, v7, [B

    .line 64
    .line 65
    invoke-virtual {v6, v10}, LU2/a$b;->readFully([B)V

    .line 66
    .line 67
    .line 68
    sget-object v11, LU2/a;->r:[B

    .line 69
    .line 70
    invoke-static {v10, v11}, Ljava/util/Arrays;->equals([B[B)Z

    .line 71
    .line 72
    .line 73
    move-result v10
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    if-nez v10, :cond_0

    .line 75
    .line 76
    :goto_2
    invoke-virtual {v6}, Ljava/io/InputStream;->close()V

    .line 77
    .line 78
    .line 79
    const/16 p1, 0x0

    .line 80
    .line 81
    goto/16 :goto_b

    .line 82
    .line 83
    :cond_0
    const-wide/16 v10, 0x1

    .line 84
    .line 85
    cmp-long v12, v8, v10

    .line 86
    .line 87
    const-wide/16 v13, 0x8

    .line 88
    .line 89
    if-nez v12, :cond_2

    .line 90
    .line 91
    :try_start_2
    invoke-virtual {v6}, LU2/a$b;->readLong()J

    .line 92
    .line 93
    .line 94
    move-result-wide v8
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 95
    const-wide/16 v15, 0x10

    .line 96
    .line 97
    cmp-long v12, v8, v15

    .line 98
    .line 99
    if-gez v12, :cond_1

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_1
    :goto_3
    const/16 p1, 0x0

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :catchall_0
    move-exception v0

    .line 106
    move-object v5, v6

    .line 107
    goto :goto_9

    .line 108
    :catch_0
    const/16 p1, 0x0

    .line 109
    .line 110
    goto :goto_a

    .line 111
    :cond_2
    move-wide v15, v13

    .line 112
    goto :goto_3

    .line 113
    :goto_4
    int-to-long v1, v2

    .line 114
    cmp-long v12, v8, v1

    .line 115
    .line 116
    if-lez v12, :cond_3

    .line 117
    .line 118
    move-wide v8, v1

    .line 119
    :cond_3
    sub-long/2addr v8, v15

    .line 120
    cmp-long v1, v8, v13

    .line 121
    .line 122
    if-gez v1, :cond_5

    .line 123
    .line 124
    :catch_1
    :cond_4
    :goto_5
    invoke-virtual {v6}, Ljava/io/InputStream;->close()V

    .line 125
    .line 126
    .line 127
    goto :goto_b

    .line 128
    :cond_5
    :try_start_3
    new-array v1, v7, [B

    .line 129
    .line 130
    const-wide/16 v12, 0x0

    .line 131
    .line 132
    move/from16 v2, p1

    .line 133
    .line 134
    move v14, v2

    .line 135
    :goto_6
    const-wide/16 v15, 0x4

    .line 136
    .line 137
    div-long v15, v8, v15
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 138
    .line 139
    cmp-long v15, v12, v15

    .line 140
    .line 141
    if-gez v15, :cond_4

    .line 142
    .line 143
    :try_start_4
    invoke-virtual {v6, v1}, LU2/a$b;->readFully([B)V
    :try_end_4
    .catch Ljava/io/EOFException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 144
    .line 145
    .line 146
    cmp-long v15, v12, v10

    .line 147
    .line 148
    if-nez v15, :cond_6

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_6
    :try_start_5
    sget-object v15, LU2/a;->s:[B

    .line 152
    .line 153
    invoke-static {v1, v15}, Ljava/util/Arrays;->equals([B[B)Z

    .line 154
    .line 155
    .line 156
    move-result v15

    .line 157
    if-eqz v15, :cond_7

    .line 158
    .line 159
    move v2, v4

    .line 160
    goto :goto_7

    .line 161
    :cond_7
    sget-object v15, LU2/a;->t:[B

    .line 162
    .line 163
    invoke-static {v1, v15}, Ljava/util/Arrays;->equals([B[B)Z

    .line 164
    .line 165
    .line 166
    move-result v15
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 167
    if-eqz v15, :cond_8

    .line 168
    .line 169
    move v14, v4

    .line 170
    :cond_8
    :goto_7
    if-eqz v2, :cond_9

    .line 171
    .line 172
    if-eqz v14, :cond_9

    .line 173
    .line 174
    invoke-virtual {v6}, Ljava/io/InputStream;->close()V

    .line 175
    .line 176
    .line 177
    const/16 v0, 0xc

    .line 178
    .line 179
    return v0

    .line 180
    :cond_9
    :goto_8
    add-long/2addr v12, v10

    .line 181
    goto :goto_6

    .line 182
    :catchall_1
    move-exception v0

    .line 183
    goto :goto_9

    .line 184
    :catch_2
    const/16 p1, 0x0

    .line 185
    .line 186
    move-object v6, v5

    .line 187
    goto :goto_a

    .line 188
    :goto_9
    if-eqz v5, :cond_a

    .line 189
    .line 190
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V

    .line 191
    .line 192
    .line 193
    :cond_a
    throw v0

    .line 194
    :catch_3
    :goto_a
    if-eqz v6, :cond_b

    .line 195
    .line 196
    goto :goto_5

    .line 197
    :cond_b
    :goto_b
    :try_start_6
    new-instance v1, LU2/a$b;

    .line 198
    .line 199
    invoke-direct {v1, v3}, LU2/a$b;-><init>([B)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 200
    .line 201
    .line 202
    :try_start_7
    invoke-static {v1}, LU2/a;->r(LU2/a$b;)Ljava/nio/ByteOrder;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    iput-object v2, v0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 207
    .line 208
    iput-object v2, v1, LU2/a$b;->c:Ljava/nio/ByteOrder;

    .line 209
    .line 210
    invoke-virtual {v1}, LU2/a$b;->readShort()S

    .line 211
    .line 212
    .line 213
    move-result v2
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_5
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 214
    const/16 v6, 0x4f52

    .line 215
    .line 216
    if-eq v2, v6, :cond_d

    .line 217
    .line 218
    const/16 v6, 0x5352

    .line 219
    .line 220
    if-ne v2, v6, :cond_c

    .line 221
    .line 222
    goto :goto_c

    .line 223
    :cond_c
    move/from16 v2, p1

    .line 224
    .line 225
    goto :goto_d

    .line 226
    :cond_d
    :goto_c
    move v2, v4

    .line 227
    :goto_d
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 228
    .line 229
    .line 230
    goto :goto_10

    .line 231
    :catchall_2
    move-exception v0

    .line 232
    move-object v5, v1

    .line 233
    goto :goto_e

    .line 234
    :catchall_3
    move-exception v0

    .line 235
    goto :goto_e

    .line 236
    :catch_4
    move-object v1, v5

    .line 237
    goto :goto_f

    .line 238
    :goto_e
    if-eqz v5, :cond_e

    .line 239
    .line 240
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V

    .line 241
    .line 242
    .line 243
    :cond_e
    throw v0

    .line 244
    :catch_5
    :goto_f
    if-eqz v1, :cond_f

    .line 245
    .line 246
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 247
    .line 248
    .line 249
    :cond_f
    move/from16 v2, p1

    .line 250
    .line 251
    :goto_10
    if-eqz v2, :cond_10

    .line 252
    .line 253
    const/4 v0, 0x7

    .line 254
    return v0

    .line 255
    :cond_10
    :try_start_8
    new-instance v1, LU2/a$b;

    .line 256
    .line 257
    invoke-direct {v1, v3}, LU2/a$b;-><init>([B)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_7
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 258
    .line 259
    .line 260
    :try_start_9
    invoke-static {v1}, LU2/a;->r(LU2/a$b;)Ljava/nio/ByteOrder;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    iput-object v2, v0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 265
    .line 266
    iput-object v2, v1, LU2/a$b;->c:Ljava/nio/ByteOrder;

    .line 267
    .line 268
    invoke-virtual {v1}, LU2/a$b;->readShort()S

    .line 269
    .line 270
    .line 271
    move-result v0
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_6
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 272
    const/16 v2, 0x55

    .line 273
    .line 274
    if-ne v0, v2, :cond_11

    .line 275
    .line 276
    move v0, v4

    .line 277
    goto :goto_11

    .line 278
    :cond_11
    move/from16 v0, p1

    .line 279
    .line 280
    :goto_11
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 281
    .line 282
    .line 283
    goto :goto_14

    .line 284
    :catchall_4
    move-exception v0

    .line 285
    move-object v5, v1

    .line 286
    goto :goto_12

    .line 287
    :catch_6
    move-object v5, v1

    .line 288
    goto :goto_13

    .line 289
    :catchall_5
    move-exception v0

    .line 290
    :goto_12
    if-eqz v5, :cond_12

    .line 291
    .line 292
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V

    .line 293
    .line 294
    .line 295
    :cond_12
    throw v0

    .line 296
    :catch_7
    :goto_13
    if-eqz v5, :cond_13

    .line 297
    .line 298
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V

    .line 299
    .line 300
    .line 301
    :cond_13
    move/from16 v0, p1

    .line 302
    .line 303
    :goto_14
    if-eqz v0, :cond_14

    .line 304
    .line 305
    const/16 v0, 0xa

    .line 306
    .line 307
    return v0

    .line 308
    :cond_14
    move/from16 v0, p1

    .line 309
    .line 310
    :goto_15
    sget-object v1, LU2/a;->w:[B

    .line 311
    .line 312
    array-length v2, v1

    .line 313
    if-ge v0, v2, :cond_16

    .line 314
    .line 315
    aget-byte v2, v3, v0

    .line 316
    .line 317
    aget-byte v1, v1, v0

    .line 318
    .line 319
    if-eq v2, v1, :cond_15

    .line 320
    .line 321
    move/from16 v0, p1

    .line 322
    .line 323
    goto :goto_16

    .line 324
    :cond_15
    add-int/lit8 v0, v0, 0x1

    .line 325
    .line 326
    goto :goto_15

    .line 327
    :cond_16
    move v0, v4

    .line 328
    :goto_16
    if-eqz v0, :cond_17

    .line 329
    .line 330
    const/16 v0, 0xd

    .line 331
    .line 332
    return v0

    .line 333
    :cond_17
    move/from16 v0, p1

    .line 334
    .line 335
    :goto_17
    sget-object v1, LU2/a;->A:[B

    .line 336
    .line 337
    array-length v2, v1

    .line 338
    if-ge v0, v2, :cond_19

    .line 339
    .line 340
    aget-byte v2, v3, v0

    .line 341
    .line 342
    aget-byte v1, v1, v0

    .line 343
    .line 344
    if-eq v2, v1, :cond_18

    .line 345
    .line 346
    :goto_18
    move/from16 v4, p1

    .line 347
    .line 348
    goto :goto_1a

    .line 349
    :cond_18
    add-int/lit8 v0, v0, 0x1

    .line 350
    .line 351
    goto :goto_17

    .line 352
    :cond_19
    move/from16 v0, p1

    .line 353
    .line 354
    :goto_19
    sget-object v2, LU2/a;->B:[B

    .line 355
    .line 356
    array-length v5, v2

    .line 357
    if-ge v0, v5, :cond_1b

    .line 358
    .line 359
    array-length v5, v1

    .line 360
    add-int/2addr v5, v0

    .line 361
    add-int/2addr v5, v7

    .line 362
    aget-byte v5, v3, v5

    .line 363
    .line 364
    aget-byte v2, v2, v0

    .line 365
    .line 366
    if-eq v5, v2, :cond_1a

    .line 367
    .line 368
    goto :goto_18

    .line 369
    :cond_1a
    add-int/lit8 v0, v0, 0x1

    .line 370
    .line 371
    goto :goto_19

    .line 372
    :cond_1b
    :goto_1a
    if-eqz v4, :cond_1c

    .line 373
    .line 374
    const/16 v0, 0xe

    .line 375
    .line 376
    return v0

    .line 377
    :cond_1c
    return p1

    .line 378
    :cond_1d
    const/16 p1, 0x0

    .line 379
    .line 380
    add-int/lit8 v5, v5, 0x1

    .line 381
    .line 382
    goto/16 :goto_1

    .line 383
    .line 384
    :cond_1e
    const/16 v0, 0x9

    .line 385
    .line 386
    return v0

    .line 387
    :cond_1f
    const/16 p1, 0x0

    .line 388
    .line 389
    add-int/lit8 v4, v4, 0x1

    .line 390
    .line 391
    goto/16 :goto_0

    .line 392
    .line 393
    :cond_20
    return v7
.end method

.method public final h(LU2/a$f;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LU2/a;->k(LU2/a$f;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    aget-object v1, p1, v0

    .line 8
    .line 9
    const-string v2, "MakerNote"

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, LU2/a$c;

    .line 16
    .line 17
    if-eqz v1, :cond_6

    .line 18
    .line 19
    new-instance v2, LU2/a$f;

    .line 20
    .line 21
    iget-object v1, v1, LU2/a$c;->d:[B

    .line 22
    .line 23
    invoke-direct {v2, v1}, LU2/a$f;-><init>([B)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 27
    .line 28
    iput-object v1, v2, LU2/a$b;->c:Ljava/nio/ByteOrder;

    .line 29
    .line 30
    sget-object v1, LU2/a;->u:[B

    .line 31
    .line 32
    array-length v3, v1

    .line 33
    new-array v3, v3, [B

    .line 34
    .line 35
    invoke-virtual {v2, v3}, LU2/a$b;->readFully([B)V

    .line 36
    .line 37
    .line 38
    const-wide/16 v4, 0x0

    .line 39
    .line 40
    invoke-virtual {v2, v4, v5}, LU2/a$f;->b(J)V

    .line 41
    .line 42
    .line 43
    sget-object v4, LU2/a;->v:[B

    .line 44
    .line 45
    array-length v5, v4

    .line 46
    new-array v5, v5, [B

    .line 47
    .line 48
    invoke-virtual {v2, v5}, LU2/a$b;->readFully([B)V

    .line 49
    .line 50
    .line 51
    invoke-static {v3, v1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_0

    .line 56
    .line 57
    const-wide/16 v3, 0x8

    .line 58
    .line 59
    invoke-virtual {v2, v3, v4}, LU2/a$f;->b(J)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-static {v5, v4}, Ljava/util/Arrays;->equals([B[B)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_1

    .line 68
    .line 69
    const-wide/16 v3, 0xc

    .line 70
    .line 71
    invoke-virtual {v2, v3, v4}, LU2/a$f;->b(J)V

    .line 72
    .line 73
    .line 74
    :cond_1
    :goto_0
    const/4 v1, 0x6

    .line 75
    invoke-virtual {p0, v2, v1}, LU2/a;->t(LU2/a$f;I)V

    .line 76
    .line 77
    .line 78
    const/4 v1, 0x7

    .line 79
    aget-object v2, p1, v1

    .line 80
    .line 81
    const-string v3, "PreviewImageStart"

    .line 82
    .line 83
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, LU2/a$c;

    .line 88
    .line 89
    aget-object v1, p1, v1

    .line 90
    .line 91
    const-string v3, "PreviewImageLength"

    .line 92
    .line 93
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, LU2/a$c;

    .line 98
    .line 99
    if-eqz v2, :cond_2

    .line 100
    .line 101
    if-eqz v1, :cond_2

    .line 102
    .line 103
    const/4 v3, 0x5

    .line 104
    aget-object v4, p1, v3

    .line 105
    .line 106
    const-string v5, "JPEGInterchangeFormat"

    .line 107
    .line 108
    invoke-virtual {v4, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    aget-object v2, p1, v3

    .line 112
    .line 113
    const-string v3, "JPEGInterchangeFormatLength"

    .line 114
    .line 115
    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    :cond_2
    const/16 v1, 0x8

    .line 119
    .line 120
    aget-object v1, p1, v1

    .line 121
    .line 122
    const-string v2, "AspectFrame"

    .line 123
    .line 124
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, LU2/a$c;

    .line 129
    .line 130
    if-eqz v1, :cond_6

    .line 131
    .line 132
    iget-object v2, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 133
    .line 134
    invoke-virtual {v1, v2}, LU2/a$c;->g(Ljava/nio/ByteOrder;)Ljava/io/Serializable;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    check-cast v1, [I

    .line 139
    .line 140
    if-eqz v1, :cond_5

    .line 141
    .line 142
    array-length v2, v1

    .line 143
    const/4 v3, 0x4

    .line 144
    if-eq v2, v3, :cond_3

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_3
    const/4 v2, 0x2

    .line 148
    aget v2, v1, v2

    .line 149
    .line 150
    const/4 v3, 0x0

    .line 151
    aget v4, v1, v3

    .line 152
    .line 153
    if-le v2, v4, :cond_6

    .line 154
    .line 155
    const/4 v5, 0x3

    .line 156
    aget v5, v1, v5

    .line 157
    .line 158
    aget v1, v1, v0

    .line 159
    .line 160
    if-le v5, v1, :cond_6

    .line 161
    .line 162
    sub-int/2addr v2, v4

    .line 163
    add-int/2addr v2, v0

    .line 164
    sub-int/2addr v5, v1

    .line 165
    add-int/2addr v5, v0

    .line 166
    if-ge v2, v5, :cond_4

    .line 167
    .line 168
    add-int/2addr v2, v5

    .line 169
    sub-int v5, v2, v5

    .line 170
    .line 171
    sub-int/2addr v2, v5

    .line 172
    :cond_4
    iget-object v0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 173
    .line 174
    invoke-static {v2, v0}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 179
    .line 180
    invoke-static {v5, p0}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    aget-object v1, p1, v3

    .line 185
    .line 186
    const-string v2, "ImageWidth"

    .line 187
    .line 188
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    aget-object p1, p1, v3

    .line 192
    .line 193
    const-string v0, "ImageLength"

    .line 194
    .line 195
    invoke-virtual {p1, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :cond_5
    :goto_1
    invoke-static {v1}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    :cond_6
    return-void
.end method

.method public final i(LU2/a$b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-boolean v0, LU2/a;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 9
    .line 10
    iput-object v0, p1, LU2/a$b;->c:Ljava/nio/ByteOrder;

    .line 11
    .line 12
    sget-object v0, LU2/a;->w:[B

    .line 13
    .line 14
    array-length v1, v0

    .line 15
    invoke-virtual {p1, v1}, LU2/a$b;->a(I)V

    .line 16
    .line 17
    .line 18
    array-length v0, v0

    .line 19
    :goto_0
    :try_start_0
    invoke-virtual {p1}, LU2/a$b;->readInt()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x4

    .line 24
    new-array v2, v2, [B

    .line 25
    .line 26
    invoke-virtual {p1, v2}, LU2/a$b;->readFully([B)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 v0, v0, 0x8

    .line 30
    .line 31
    const/16 v3, 0x10

    .line 32
    .line 33
    if-ne v0, v3, :cond_2

    .line 34
    .line 35
    sget-object v3, LU2/a;->y:[B

    .line 36
    .line 37
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/io/IOException;

    .line 45
    .line 46
    const-string p1, "Encountered invalid PNG file--IHDR chunk should appearas the first chunk"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    :goto_1
    sget-object v3, LU2/a;->z:[B

    .line 53
    .line 54
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_3

    .line 59
    .line 60
    return-void

    .line 61
    :cond_3
    sget-object v3, LU2/a;->x:[B

    .line 62
    .line 63
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_5

    .line 68
    .line 69
    new-array v1, v1, [B

    .line 70
    .line 71
    invoke-virtual {p1, v1}, LU2/a$b;->readFully([B)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, LU2/a$b;->readInt()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    new-instance v3, Ljava/util/zip/CRC32;

    .line 79
    .line 80
    invoke-direct {v3}, Ljava/util/zip/CRC32;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, v2}, Ljava/util/zip/CRC32;->update([B)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3, v1}, Ljava/util/zip/CRC32;->update([B)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/util/zip/CRC32;->getValue()J

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    long-to-int v2, v4

    .line 94
    if-ne v2, p1, :cond_4

    .line 95
    .line 96
    iput v0, p0, LU2/a;->h:I

    .line 97
    .line 98
    const/4 p1, 0x0

    .line 99
    invoke-virtual {p0, p1, v1}, LU2/a;->s(I[B)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0}, LU2/a;->y()V

    .line 103
    .line 104
    .line 105
    new-instance p1, LU2/a$b;

    .line 106
    .line 107
    invoke-direct {p1, v1}, LU2/a$b;-><init>([B)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, p1}, LU2/a;->v(LU2/a$b;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_4
    new-instance p0, Ljava/io/IOException;

    .line 115
    .line 116
    new-instance v0, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v1, "Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: "

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string p1, ", calculated CRC value: "

    .line 130
    .line 131
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v3}, Ljava/util/zip/CRC32;->getValue()J

    .line 135
    .line 136
    .line 137
    move-result-wide v1

    .line 138
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p0

    .line 149
    :cond_5
    add-int/lit8 v1, v1, 0x4

    .line 150
    .line 151
    invoke-virtual {p1, v1}, LU2/a$b;->a(I)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 152
    .line 153
    .line 154
    add-int/2addr v0, v1

    .line 155
    goto/16 :goto_0

    .line 156
    .line 157
    :catch_0
    new-instance p0, Ljava/io/IOException;

    .line 158
    .line 159
    const-string p1, "Encountered corrupt PNG file."

    .line 160
    .line 161
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw p0
.end method

.method public final j(LU2/a$b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-boolean v0, LU2/a;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    const/16 v0, 0x54

    .line 9
    .line 10
    invoke-virtual {p1, v0}, LU2/a$b;->a(I)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x4

    .line 14
    new-array v1, v0, [B

    .line 15
    .line 16
    new-array v2, v0, [B

    .line 17
    .line 18
    new-array v0, v0, [B

    .line 19
    .line 20
    invoke-virtual {p1, v1}, LU2/a$b;->readFully([B)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v2}, LU2/a$b;->readFully([B)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, LU2/a$b;->readFully([B)V

    .line 27
    .line 28
    .line 29
    invoke-static {v1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-static {v2}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    new-array v2, v2, [B

    .line 54
    .line 55
    iget v3, p1, LU2/a$b;->b:I

    .line 56
    .line 57
    sub-int v3, v1, v3

    .line 58
    .line 59
    invoke-virtual {p1, v3}, LU2/a$b;->a(I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v2}, LU2/a$b;->readFully([B)V

    .line 63
    .line 64
    .line 65
    new-instance v3, LU2/a$b;

    .line 66
    .line 67
    invoke-direct {v3, v2}, LU2/a$b;-><init>([B)V

    .line 68
    .line 69
    .line 70
    const/4 v2, 0x5

    .line 71
    invoke-virtual {p0, v3, v1, v2}, LU2/a;->f(LU2/a$b;II)V

    .line 72
    .line 73
    .line 74
    iget v1, p1, LU2/a$b;->b:I

    .line 75
    .line 76
    sub-int/2addr v0, v1

    .line 77
    invoke-virtual {p1, v0}, LU2/a$b;->a(I)V

    .line 78
    .line 79
    .line 80
    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 81
    .line 82
    iput-object v0, p1, LU2/a$b;->c:Ljava/nio/ByteOrder;

    .line 83
    .line 84
    invoke-virtual {p1}, LU2/a$b;->readInt()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    const/4 v1, 0x0

    .line 89
    move v2, v1

    .line 90
    :goto_0
    if-ge v2, v0, :cond_2

    .line 91
    .line 92
    invoke-virtual {p1}, LU2/a$b;->readUnsignedShort()I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    invoke-virtual {p1}, LU2/a$b;->readUnsignedShort()I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    sget-object v5, LU2/a;->G:LU2/a$d;

    .line 101
    .line 102
    iget v5, v5, LU2/a$d;->a:I

    .line 103
    .line 104
    if-ne v3, v5, :cond_1

    .line 105
    .line 106
    invoke-virtual {p1}, LU2/a$b;->readShort()S

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    invoke-virtual {p1}, LU2/a$b;->readShort()S

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    iget-object v2, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 115
    .line 116
    invoke-static {v0, v2}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iget-object v2, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 121
    .line 122
    invoke-static {p1, v2}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iget-object p0, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 127
    .line 128
    aget-object v2, p0, v1

    .line 129
    .line 130
    const-string v3, "ImageLength"

    .line 131
    .line 132
    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    aget-object p0, p0, v1

    .line 136
    .line 137
    const-string v0, "ImageWidth"

    .line 138
    .line 139
    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_1
    invoke-virtual {p1, v4}, LU2/a$b;->a(I)V

    .line 144
    .line 145
    .line 146
    add-int/lit8 v2, v2, 0x1

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_2
    return-void
.end method

.method public final k(LU2/a$f;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LU2/a;->p(LU2/a$f;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, p1, v0}, LU2/a;->t(LU2/a$f;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, LU2/a;->x(LU2/a$f;I)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x5

    .line 12
    invoke-virtual {p0, p1, v0}, LU2/a;->x(LU2/a$f;I)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    invoke-virtual {p0, p1, v0}, LU2/a;->x(LU2/a$f;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LU2/a;->y()V

    .line 20
    .line 21
    .line 22
    iget p1, p0, LU2/a;->c:I

    .line 23
    .line 24
    const/16 v0, 0x8

    .line 25
    .line 26
    if-ne p1, v0, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    aget-object v1, p1, v0

    .line 32
    .line 33
    const-string v2, "MakerNote"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, LU2/a$c;

    .line 40
    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    new-instance v2, LU2/a$f;

    .line 44
    .line 45
    iget-object v1, v1, LU2/a$c;->d:[B

    .line 46
    .line 47
    invoke-direct {v2, v1}, LU2/a$f;-><init>([B)V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 51
    .line 52
    iput-object v1, v2, LU2/a$b;->c:Ljava/nio/ByteOrder;

    .line 53
    .line 54
    const/4 v1, 0x6

    .line 55
    invoke-virtual {v2, v1}, LU2/a$b;->a(I)V

    .line 56
    .line 57
    .line 58
    const/16 v1, 0x9

    .line 59
    .line 60
    invoke-virtual {p0, v2, v1}, LU2/a;->t(LU2/a$f;I)V

    .line 61
    .line 62
    .line 63
    aget-object p0, p1, v1

    .line 64
    .line 65
    const-string v1, "ColorSpace"

    .line 66
    .line 67
    invoke-virtual {p0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, LU2/a$c;

    .line 72
    .line 73
    if-eqz p0, :cond_0

    .line 74
    .line 75
    aget-object p1, p1, v0

    .line 76
    .line 77
    invoke-virtual {p1, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    :cond_0
    return-void
.end method

.method public final l(LU2/a$f;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-boolean v0, LU2/a;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0, p1}, LU2/a;->k(LU2/a$f;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aget-object v1, p1, v0

    .line 15
    .line 16
    const-string v2, "JpgFromRaw"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LU2/a$c;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    new-instance v2, LU2/a$b;

    .line 27
    .line 28
    iget-object v3, v1, LU2/a$c;->d:[B

    .line 29
    .line 30
    invoke-direct {v2, v3}, LU2/a$b;-><init>([B)V

    .line 31
    .line 32
    .line 33
    iget-wide v3, v1, LU2/a$c;->c:J

    .line 34
    .line 35
    long-to-int v1, v3

    .line 36
    const/4 v3, 0x5

    .line 37
    invoke-virtual {p0, v2, v1, v3}, LU2/a;->f(LU2/a$b;II)V

    .line 38
    .line 39
    .line 40
    :cond_1
    aget-object p0, p1, v0

    .line 41
    .line 42
    const-string v0, "ISO"

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, LU2/a$c;

    .line 49
    .line 50
    const/4 v0, 0x1

    .line 51
    aget-object v1, p1, v0

    .line 52
    .line 53
    const-string v2, "PhotographicSensitivity"

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, LU2/a$c;

    .line 60
    .line 61
    if-eqz p0, :cond_2

    .line 62
    .line 63
    if-nez v1, :cond_2

    .line 64
    .line 65
    aget-object p1, p1, v0

    .line 66
    .line 67
    invoke-virtual {p1, v2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    :cond_2
    return-void
.end method

.method public final m(LU2/a$b;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-boolean v0, LU2/a;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 9
    .line 10
    iput-object v0, p1, LU2/a$b;->c:Ljava/nio/ByteOrder;

    .line 11
    .line 12
    sget-object v0, LU2/a;->A:[B

    .line 13
    .line 14
    array-length v0, v0

    .line 15
    invoke-virtual {p1, v0}, LU2/a$b;->a(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, LU2/a$b;->readInt()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    add-int/lit8 v0, v0, 0x8

    .line 23
    .line 24
    sget-object v1, LU2/a;->B:[B

    .line 25
    .line 26
    array-length v2, v1

    .line 27
    invoke-virtual {p1, v2}, LU2/a$b;->a(I)V

    .line 28
    .line 29
    .line 30
    array-length v1, v1

    .line 31
    add-int/lit8 v1, v1, 0x8

    .line 32
    .line 33
    :goto_0
    const/4 v2, 0x4

    .line 34
    :try_start_0
    new-array v2, v2, [B

    .line 35
    .line 36
    invoke-virtual {p1, v2}, LU2/a$b;->readFully([B)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, LU2/a$b;->readInt()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    add-int/lit8 v1, v1, 0x8

    .line 44
    .line 45
    sget-object v4, LU2/a;->C:[B

    .line 46
    .line 47
    invoke-static {v4, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_1

    .line 52
    .line 53
    new-array v0, v3, [B

    .line 54
    .line 55
    invoke-virtual {p1, v0}, LU2/a$b;->readFully([B)V

    .line 56
    .line 57
    .line 58
    iput v1, p0, LU2/a;->h:I

    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    invoke-virtual {p0, p1, v0}, LU2/a;->s(I[B)V

    .line 62
    .line 63
    .line 64
    new-instance p1, LU2/a$b;

    .line 65
    .line 66
    invoke-direct {p1, v0}, LU2/a$b;-><init>([B)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1}, LU2/a;->v(LU2/a$b;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_1
    rem-int/lit8 v2, v3, 0x2

    .line 74
    .line 75
    const/4 v4, 0x1

    .line 76
    if-ne v2, v4, :cond_2

    .line 77
    .line 78
    add-int/lit8 v3, v3, 0x1

    .line 79
    .line 80
    :cond_2
    add-int/2addr v1, v3

    .line 81
    if-ne v1, v0, :cond_3

    .line 82
    .line 83
    return-void

    .line 84
    :cond_3
    if-gt v1, v0, :cond_4

    .line 85
    .line 86
    invoke-virtual {p1, v3}, LU2/a$b;->a(I)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    new-instance p0, Ljava/io/IOException;

    .line 91
    .line 92
    const-string p1, "Encountered WebP file with invalid chunk size"

    .line 93
    .line 94
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p0
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    :catch_0
    new-instance p0, Ljava/io/IOException;

    .line 99
    .line 100
    const-string p1, "Encountered corrupt WebP file."

    .line 101
    .line 102
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p0
.end method

.method public final n(LU2/a$b;Ljava/util/HashMap;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "JPEGInterchangeFormat"

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU2/a$c;

    .line 8
    .line 9
    const-string v1, "JPEGInterchangeFormatLength"

    .line 10
    .line 11
    invoke-virtual {p2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, LU2/a$c;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 28
    .line 29
    invoke-virtual {p2, v1}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    iget v1, p0, LU2/a;->c:I

    .line 34
    .line 35
    const/4 v2, 0x7

    .line 36
    if-ne v1, v2, :cond_0

    .line 37
    .line 38
    iget v1, p0, LU2/a;->i:I

    .line 39
    .line 40
    add-int/2addr v0, v1

    .line 41
    :cond_0
    if-lez v0, :cond_1

    .line 42
    .line 43
    if-lez p2, :cond_1

    .line 44
    .line 45
    iget-object v1, p0, LU2/a;->b:Landroid/content/res/AssetManager$AssetInputStream;

    .line 46
    .line 47
    if-nez v1, :cond_1

    .line 48
    .line 49
    iget-object p0, p0, LU2/a;->a:Ljava/io/FileDescriptor;

    .line 50
    .line 51
    if-nez p0, :cond_1

    .line 52
    .line 53
    new-array p0, p2, [B

    .line 54
    .line 55
    invoke-virtual {p1, v0}, LU2/a$b;->a(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p0}, LU2/a$b;->readFully([B)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method

.method public final o(Ljava/util/HashMap;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "ImageLength"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU2/a$c;

    .line 8
    .line 9
    const-string v1, "ImageWidth"

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, LU2/a$c;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 28
    .line 29
    invoke-virtual {p1, p0}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    const/16 p1, 0x200

    .line 34
    .line 35
    if-gt v0, p1, :cond_0

    .line 36
    .line 37
    if-gt p0, p1, :cond_0

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_0
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final p(LU2/a$f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, LU2/a;->r(LU2/a$b;)Ljava/nio/ByteOrder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 6
    .line 7
    iput-object v0, p1, LU2/a$b;->c:Ljava/nio/ByteOrder;

    .line 8
    .line 9
    invoke-virtual {p1}, LU2/a$b;->readUnsignedShort()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget p0, p0, LU2/a;->c:I

    .line 14
    .line 15
    const/4 v1, 0x7

    .line 16
    if-eq p0, v1, :cond_1

    .line 17
    .line 18
    const/16 v1, 0xa

    .line 19
    .line 20
    if-eq p0, v1, :cond_1

    .line 21
    .line 22
    const/16 p0, 0x2a

    .line 23
    .line 24
    if-ne v0, p0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 28
    .line 29
    new-instance p1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v1, "Invalid start code: "

    .line 32
    .line 33
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_1
    :goto_0
    invoke-virtual {p1}, LU2/a$b;->readInt()I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    const/16 v0, 0x8

    .line 56
    .line 57
    if-lt p0, v0, :cond_3

    .line 58
    .line 59
    add-int/lit8 p0, p0, -0x8

    .line 60
    .line 61
    if-lez p0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p1, p0}, LU2/a$b;->a(I)V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void

    .line 67
    :cond_3
    new-instance p1, Ljava/io/IOException;

    .line 68
    .line 69
    const-string v0, "Invalid first Ifd offset: "

    .line 70
    .line 71
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p1
.end method

.method public final q()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_1

    .line 6
    .line 7
    aget-object v2, v1, v0

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/util/HashMap;->size()I

    .line 10
    .line 11
    .line 12
    aget-object v1, v1, v0

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/util/Map$Entry;

    .line 33
    .line 34
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, LU2/a$c;

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v3}, LU2/a$c;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 50
    .line 51
    invoke-virtual {v3, v2}, LU2/a$c;->f(Ljava/nio/ByteOrder;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    return-void
.end method

.method public final s(I[B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LU2/a$f;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LU2/a$f;-><init>([B)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LU2/a;->p(LU2/a$f;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, LU2/a;->t(LU2/a$f;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final t(LU2/a$f;I)V
    .locals 26
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    iget v3, v1, LU2/a$b;->b:I

    .line 8
    .line 9
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v4, v0, LU2/a;->e:Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-virtual {v4, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, LU2/a$b;->readShort()S

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-gtz v3, :cond_0

    .line 23
    .line 24
    goto/16 :goto_13

    .line 25
    .line 26
    :cond_0
    const/4 v6, 0x0

    .line 27
    :goto_0
    iget-object v7, v0, LU2/a;->d:[Ljava/util/HashMap;

    .line 28
    .line 29
    sget-boolean v8, LU2/a;->l:Z

    .line 30
    .line 31
    if-ge v6, v3, :cond_25

    .line 32
    .line 33
    invoke-virtual {v1}, LU2/a$b;->readUnsignedShort()I

    .line 34
    .line 35
    .line 36
    move-result v12

    .line 37
    invoke-virtual {v1}, LU2/a$b;->readUnsignedShort()I

    .line 38
    .line 39
    .line 40
    move-result v13

    .line 41
    invoke-virtual {v1}, LU2/a$b;->readInt()I

    .line 42
    .line 43
    .line 44
    move-result v14

    .line 45
    iget v15, v1, LU2/a$b;->b:I

    .line 46
    .line 47
    move/from16 v20, v6

    .line 48
    .line 49
    int-to-long v5, v15

    .line 50
    const-wide/16 v15, 0x4

    .line 51
    .line 52
    add-long/2addr v5, v15

    .line 53
    sget-object v17, LU2/a;->J:[Ljava/util/HashMap;

    .line 54
    .line 55
    const-wide/16 v18, 0x0

    .line 56
    .line 57
    aget-object v9, v17, v2

    .line 58
    .line 59
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    check-cast v9, LU2/a$d;

    .line 68
    .line 69
    if-eqz v8, :cond_2

    .line 70
    .line 71
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    move-wide/from16 v21, v15

    .line 76
    .line 77
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v15

    .line 81
    if-eqz v9, :cond_1

    .line 82
    .line 83
    iget-object v11, v9, LU2/a$d;->b:Ljava/lang/String;

    .line 84
    .line 85
    :goto_1
    move/from16 v23, v3

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_1
    const/4 v11, 0x0

    .line 89
    goto :goto_1

    .line 90
    :goto_2
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    move-object/from16 v24, v7

    .line 95
    .line 96
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    filled-new-array {v10, v15, v11, v3, v7}, [Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    const-string v7, "ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d"

    .line 105
    .line 106
    invoke-static {v7, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_2
    move/from16 v23, v3

    .line 111
    .line 112
    move-object/from16 v24, v7

    .line 113
    .line 114
    move-wide/from16 v21, v15

    .line 115
    .line 116
    :goto_3
    const/4 v10, 0x3

    .line 117
    const/4 v11, 0x7

    .line 118
    if-nez v9, :cond_4

    .line 119
    .line 120
    :cond_3
    :goto_4
    move-object/from16 v25, v4

    .line 121
    .line 122
    goto/16 :goto_a

    .line 123
    .line 124
    :cond_4
    if-lez v13, :cond_3

    .line 125
    .line 126
    sget-object v15, LU2/a;->E:[I

    .line 127
    .line 128
    array-length v7, v15

    .line 129
    if-lt v13, v7, :cond_5

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_5
    iget v7, v9, LU2/a$d;->c:I

    .line 133
    .line 134
    if-eq v7, v11, :cond_a

    .line 135
    .line 136
    if-ne v13, v11, :cond_6

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_6
    if-eq v7, v13, :cond_a

    .line 140
    .line 141
    iget v11, v9, LU2/a$d;->d:I

    .line 142
    .line 143
    if-ne v11, v13, :cond_7

    .line 144
    .line 145
    goto :goto_6

    .line 146
    :cond_7
    const/4 v3, 0x4

    .line 147
    if-eq v7, v3, :cond_9

    .line 148
    .line 149
    if-ne v11, v3, :cond_8

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_8
    const/16 v3, 0x9

    .line 153
    .line 154
    goto :goto_7

    .line 155
    :cond_9
    :goto_5
    if-ne v13, v10, :cond_8

    .line 156
    .line 157
    :cond_a
    :goto_6
    const/4 v3, 0x7

    .line 158
    goto :goto_8

    .line 159
    :goto_7
    if-eq v7, v3, :cond_b

    .line 160
    .line 161
    if-ne v11, v3, :cond_c

    .line 162
    .line 163
    :cond_b
    const/16 v3, 0x8

    .line 164
    .line 165
    if-ne v13, v3, :cond_c

    .line 166
    .line 167
    goto :goto_6

    .line 168
    :cond_c
    const/16 v3, 0xc

    .line 169
    .line 170
    if-eq v7, v3, :cond_d

    .line 171
    .line 172
    if-ne v11, v3, :cond_e

    .line 173
    .line 174
    :cond_d
    const/16 v3, 0xb

    .line 175
    .line 176
    if-ne v13, v3, :cond_e

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :cond_e
    if-eqz v8, :cond_3

    .line 180
    .line 181
    sget-object v3, LU2/a;->D:[Ljava/lang/String;

    .line 182
    .line 183
    aget-object v3, v3, v13

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :goto_8
    if-ne v13, v3, :cond_f

    .line 187
    .line 188
    move v13, v7

    .line 189
    :cond_f
    int-to-long v10, v14

    .line 190
    aget v7, v15, v13

    .line 191
    .line 192
    move-object/from16 v25, v4

    .line 193
    .line 194
    int-to-long v3, v7

    .line 195
    mul-long/2addr v10, v3

    .line 196
    cmp-long v3, v10, v18

    .line 197
    .line 198
    if-ltz v3, :cond_11

    .line 199
    .line 200
    const-wide/32 v3, 0x7fffffff

    .line 201
    .line 202
    .line 203
    cmp-long v3, v10, v3

    .line 204
    .line 205
    if-lez v3, :cond_10

    .line 206
    .line 207
    goto :goto_9

    .line 208
    :cond_10
    const/4 v3, 0x1

    .line 209
    goto :goto_b

    .line 210
    :cond_11
    :goto_9
    const/4 v3, 0x0

    .line 211
    goto :goto_b

    .line 212
    :goto_a
    move-wide/from16 v10, v18

    .line 213
    .line 214
    goto :goto_9

    .line 215
    :goto_b
    if-nez v3, :cond_12

    .line 216
    .line 217
    invoke-virtual {v1, v5, v6}, LU2/a$f;->b(J)V

    .line 218
    .line 219
    .line 220
    move-object/from16 v8, v25

    .line 221
    .line 222
    goto/16 :goto_12

    .line 223
    .line 224
    :cond_12
    cmp-long v3, v10, v21

    .line 225
    .line 226
    const-string v4, "Compression"

    .line 227
    .line 228
    if-lez v3, :cond_15

    .line 229
    .line 230
    invoke-virtual {v1}, LU2/a$b;->readInt()I

    .line 231
    .line 232
    .line 233
    move-result v3

    .line 234
    iget v7, v0, LU2/a;->c:I

    .line 235
    .line 236
    const/4 v15, 0x7

    .line 237
    if-ne v7, v15, :cond_13

    .line 238
    .line 239
    iget-object v7, v9, LU2/a$d;->b:Ljava/lang/String;

    .line 240
    .line 241
    const-string v15, "MakerNote"

    .line 242
    .line 243
    invoke-virtual {v15, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v7

    .line 247
    if-eqz v7, :cond_14

    .line 248
    .line 249
    iput v3, v0, LU2/a;->i:I

    .line 250
    .line 251
    :cond_13
    move/from16 v22, v8

    .line 252
    .line 253
    move/from16 v17, v14

    .line 254
    .line 255
    goto :goto_c

    .line 256
    :cond_14
    const/4 v7, 0x6

    .line 257
    if-ne v2, v7, :cond_13

    .line 258
    .line 259
    iget-object v15, v9, LU2/a$d;->b:Ljava/lang/String;

    .line 260
    .line 261
    const-string v7, "ThumbnailImage"

    .line 262
    .line 263
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v7

    .line 267
    if-eqz v7, :cond_13

    .line 268
    .line 269
    iput v3, v0, LU2/a;->j:I

    .line 270
    .line 271
    iput v14, v0, LU2/a;->k:I

    .line 272
    .line 273
    iget-object v7, v0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 274
    .line 275
    const/4 v15, 0x6

    .line 276
    invoke-static {v15, v7}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 277
    .line 278
    .line 279
    move-result-object v7

    .line 280
    iget v15, v0, LU2/a;->j:I

    .line 281
    .line 282
    move/from16 v17, v14

    .line 283
    .line 284
    int-to-long v14, v15

    .line 285
    iget-object v2, v0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 286
    .line 287
    invoke-static {v14, v15, v2}, LU2/a$c;->a(JLjava/nio/ByteOrder;)LU2/a$c;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    iget v14, v0, LU2/a;->k:I

    .line 292
    .line 293
    int-to-long v14, v14

    .line 294
    move/from16 v22, v8

    .line 295
    .line 296
    iget-object v8, v0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 297
    .line 298
    invoke-static {v14, v15, v8}, LU2/a$c;->a(JLjava/nio/ByteOrder;)LU2/a$c;

    .line 299
    .line 300
    .line 301
    move-result-object v8

    .line 302
    const/16 v16, 0x4

    .line 303
    .line 304
    aget-object v14, v24, v16

    .line 305
    .line 306
    invoke-virtual {v14, v4, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    aget-object v7, v24, v16

    .line 310
    .line 311
    const-string v14, "JPEGInterchangeFormat"

    .line 312
    .line 313
    invoke-virtual {v7, v14, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    aget-object v2, v24, v16

    .line 317
    .line 318
    const-string v7, "JPEGInterchangeFormatLength"

    .line 319
    .line 320
    invoke-virtual {v2, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    :goto_c
    int-to-long v2, v3

    .line 324
    invoke-virtual {v1, v2, v3}, LU2/a$f;->b(J)V

    .line 325
    .line 326
    .line 327
    goto :goto_d

    .line 328
    :cond_15
    move/from16 v22, v8

    .line 329
    .line 330
    move/from16 v17, v14

    .line 331
    .line 332
    :goto_d
    sget-object v2, LU2/a;->M:Ljava/util/HashMap;

    .line 333
    .line 334
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    check-cast v2, Ljava/lang/Integer;

    .line 343
    .line 344
    if-eqz v2, :cond_1e

    .line 345
    .line 346
    const/4 v3, 0x3

    .line 347
    if-eq v13, v3, :cond_19

    .line 348
    .line 349
    const/4 v3, 0x4

    .line 350
    if-eq v13, v3, :cond_18

    .line 351
    .line 352
    const/16 v3, 0x8

    .line 353
    .line 354
    if-eq v13, v3, :cond_17

    .line 355
    .line 356
    const/16 v3, 0x9

    .line 357
    .line 358
    if-eq v13, v3, :cond_16

    .line 359
    .line 360
    const/16 v3, 0xd

    .line 361
    .line 362
    if-eq v13, v3, :cond_16

    .line 363
    .line 364
    const-wide/16 v3, -0x1

    .line 365
    .line 366
    goto :goto_f

    .line 367
    :cond_16
    invoke-virtual {v1}, LU2/a$b;->readInt()I

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    :goto_e
    int-to-long v3, v3

    .line 372
    goto :goto_f

    .line 373
    :cond_17
    invoke-virtual {v1}, LU2/a$b;->readShort()S

    .line 374
    .line 375
    .line 376
    move-result v3

    .line 377
    goto :goto_e

    .line 378
    :cond_18
    invoke-virtual {v1}, LU2/a$b;->readInt()I

    .line 379
    .line 380
    .line 381
    move-result v3

    .line 382
    int-to-long v3, v3

    .line 383
    const-wide v7, 0xffffffffL

    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    and-long/2addr v3, v7

    .line 389
    goto :goto_f

    .line 390
    :cond_19
    invoke-virtual {v1}, LU2/a$b;->readUnsignedShort()I

    .line 391
    .line 392
    .line 393
    move-result v3

    .line 394
    goto :goto_e

    .line 395
    :goto_f
    if-eqz v22, :cond_1a

    .line 396
    .line 397
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 398
    .line 399
    .line 400
    move-result-object v7

    .line 401
    iget-object v8, v9, LU2/a$d;->b:Ljava/lang/String;

    .line 402
    .line 403
    filled-new-array {v7, v8}, [Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    const-string v8, "Offset: %d, tagName: %s"

    .line 408
    .line 409
    invoke-static {v8, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    :cond_1a
    cmp-long v7, v3, v18

    .line 413
    .line 414
    if-lez v7, :cond_1b

    .line 415
    .line 416
    iget v7, v1, LU2/a$b;->e:I

    .line 417
    .line 418
    const/4 v8, -0x1

    .line 419
    if-eq v7, v8, :cond_1c

    .line 420
    .line 421
    int-to-long v7, v7

    .line 422
    cmp-long v7, v3, v7

    .line 423
    .line 424
    if-gez v7, :cond_1b

    .line 425
    .line 426
    goto :goto_10

    .line 427
    :cond_1b
    move-object/from16 v8, v25

    .line 428
    .line 429
    goto :goto_11

    .line 430
    :cond_1c
    :goto_10
    long-to-int v7, v3

    .line 431
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 432
    .line 433
    .line 434
    move-result-object v7

    .line 435
    move-object/from16 v8, v25

    .line 436
    .line 437
    invoke-virtual {v8, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result v7

    .line 441
    if-nez v7, :cond_1d

    .line 442
    .line 443
    invoke-virtual {v1, v3, v4}, LU2/a$f;->b(J)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 447
    .line 448
    .line 449
    move-result v2

    .line 450
    invoke-virtual {v0, v1, v2}, LU2/a;->t(LU2/a$f;I)V

    .line 451
    .line 452
    .line 453
    :cond_1d
    :goto_11
    invoke-virtual {v1, v5, v6}, LU2/a$f;->b(J)V

    .line 454
    .line 455
    .line 456
    goto :goto_12

    .line 457
    :cond_1e
    move-object/from16 v8, v25

    .line 458
    .line 459
    iget v2, v1, LU2/a$b;->b:I

    .line 460
    .line 461
    iget v7, v0, LU2/a;->h:I

    .line 462
    .line 463
    add-int/2addr v2, v7

    .line 464
    long-to-int v7, v10

    .line 465
    new-array v7, v7, [B

    .line 466
    .line 467
    invoke-virtual {v1, v7}, LU2/a$b;->readFully([B)V

    .line 468
    .line 469
    .line 470
    new-instance v14, LU2/a$c;

    .line 471
    .line 472
    int-to-long v10, v2

    .line 473
    move-wide v15, v10

    .line 474
    move/from16 v18, v13

    .line 475
    .line 476
    move/from16 v19, v17

    .line 477
    .line 478
    move-object/from16 v17, v7

    .line 479
    .line 480
    invoke-direct/range {v14 .. v19}, LU2/a$c;-><init>(J[BII)V

    .line 481
    .line 482
    .line 483
    aget-object v2, v24, p2

    .line 484
    .line 485
    iget-object v7, v9, LU2/a$d;->b:Ljava/lang/String;

    .line 486
    .line 487
    invoke-virtual {v2, v7, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    iget-object v2, v9, LU2/a$d;->b:Ljava/lang/String;

    .line 491
    .line 492
    const-string v7, "DNGVersion"

    .line 493
    .line 494
    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 495
    .line 496
    .line 497
    move-result v7

    .line 498
    if-eqz v7, :cond_1f

    .line 499
    .line 500
    const/4 v3, 0x3

    .line 501
    iput v3, v0, LU2/a;->c:I

    .line 502
    .line 503
    :cond_1f
    const-string v3, "Make"

    .line 504
    .line 505
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 506
    .line 507
    .line 508
    move-result v3

    .line 509
    if-nez v3, :cond_20

    .line 510
    .line 511
    const-string v3, "Model"

    .line 512
    .line 513
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    move-result v3

    .line 517
    if-eqz v3, :cond_21

    .line 518
    .line 519
    :cond_20
    iget-object v3, v0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 520
    .line 521
    invoke-virtual {v14, v3}, LU2/a$c;->f(Ljava/nio/ByteOrder;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v3

    .line 525
    const-string v7, "PENTAX"

    .line 526
    .line 527
    invoke-virtual {v3, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 528
    .line 529
    .line 530
    move-result v3

    .line 531
    if-nez v3, :cond_22

    .line 532
    .line 533
    :cond_21
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v2

    .line 537
    if-eqz v2, :cond_23

    .line 538
    .line 539
    iget-object v2, v0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 540
    .line 541
    invoke-virtual {v14, v2}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 542
    .line 543
    .line 544
    move-result v2

    .line 545
    const v3, 0xffff

    .line 546
    .line 547
    .line 548
    if-ne v2, v3, :cond_23

    .line 549
    .line 550
    :cond_22
    const/16 v3, 0x8

    .line 551
    .line 552
    iput v3, v0, LU2/a;->c:I

    .line 553
    .line 554
    :cond_23
    iget v2, v1, LU2/a$b;->b:I

    .line 555
    .line 556
    int-to-long v2, v2

    .line 557
    cmp-long v2, v2, v5

    .line 558
    .line 559
    if-eqz v2, :cond_24

    .line 560
    .line 561
    invoke-virtual {v1, v5, v6}, LU2/a$f;->b(J)V

    .line 562
    .line 563
    .line 564
    :cond_24
    :goto_12
    add-int/lit8 v6, v20, 0x1

    .line 565
    .line 566
    int-to-short v6, v6

    .line 567
    move/from16 v2, p2

    .line 568
    .line 569
    move-object v4, v8

    .line 570
    move/from16 v3, v23

    .line 571
    .line 572
    goto/16 :goto_0

    .line 573
    .line 574
    :cond_25
    move-object/from16 v24, v7

    .line 575
    .line 576
    move/from16 v22, v8

    .line 577
    .line 578
    const-wide/16 v18, 0x0

    .line 579
    .line 580
    move-object v8, v4

    .line 581
    invoke-virtual {v1}, LU2/a$b;->readInt()I

    .line 582
    .line 583
    .line 584
    move-result v2

    .line 585
    if-eqz v22, :cond_26

    .line 586
    .line 587
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 588
    .line 589
    .line 590
    move-result-object v3

    .line 591
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object v3

    .line 595
    const-string v4, "nextIfdOffset: %d"

    .line 596
    .line 597
    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    :cond_26
    int-to-long v3, v2

    .line 601
    cmp-long v5, v3, v18

    .line 602
    .line 603
    if-lez v5, :cond_28

    .line 604
    .line 605
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 606
    .line 607
    .line 608
    move-result-object v2

    .line 609
    invoke-virtual {v8, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 610
    .line 611
    .line 612
    move-result v2

    .line 613
    if-nez v2, :cond_28

    .line 614
    .line 615
    invoke-virtual {v1, v3, v4}, LU2/a$f;->b(J)V

    .line 616
    .line 617
    .line 618
    const/4 v3, 0x4

    .line 619
    aget-object v2, v24, v3

    .line 620
    .line 621
    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    .line 622
    .line 623
    .line 624
    move-result v2

    .line 625
    if-eqz v2, :cond_27

    .line 626
    .line 627
    invoke-virtual {v0, v1, v3}, LU2/a;->t(LU2/a$f;I)V

    .line 628
    .line 629
    .line 630
    return-void

    .line 631
    :cond_27
    const/4 v2, 0x5

    .line 632
    aget-object v3, v24, v2

    .line 633
    .line 634
    invoke-virtual {v3}, Ljava/util/HashMap;->isEmpty()Z

    .line 635
    .line 636
    .line 637
    move-result v3

    .line 638
    if-eqz v3, :cond_28

    .line 639
    .line 640
    invoke-virtual {v0, v1, v2}, LU2/a;->t(LU2/a$f;I)V

    .line 641
    .line 642
    .line 643
    :cond_28
    :goto_13
    return-void
.end method

.method public final u(ILjava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p0, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 2
    .line 3
    aget-object v0, p0, p1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    aget-object v0, p0, p1

    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    aget-object v0, p0, p1

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, p3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    aget-object p0, p0, p1

    .line 29
    .line 30
    invoke-virtual {p0, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final v(LU2/a$b;)V
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    const-string v1, "Compression"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LU2/a$c;

    .line 13
    .line 14
    if-eqz v1, :cond_d

    .line 15
    .line 16
    iget-object v2, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 17
    .line 18
    invoke-virtual {v1, v2}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, 0x6

    .line 24
    if-eq v1, v2, :cond_1

    .line 25
    .line 26
    if-eq v1, v3, :cond_0

    .line 27
    .line 28
    const/4 v4, 0x7

    .line 29
    if-eq v1, v4, :cond_1

    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_0
    invoke-virtual {p0, p1, v0}, LU2/a;->n(LU2/a$b;Ljava/util/HashMap;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    const-string v1, "BitsPerSample"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, LU2/a$c;

    .line 44
    .line 45
    if-eqz v1, :cond_c

    .line 46
    .line 47
    iget-object v4, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 48
    .line 49
    invoke-virtual {v1, v4}, LU2/a$c;->g(Ljava/nio/ByteOrder;)Ljava/io/Serializable;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, [I

    .line 54
    .line 55
    sget-object v4, LU2/a;->o:[I

    .line 56
    .line 57
    invoke-static {v4, v1}, Ljava/util/Arrays;->equals([I[I)Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    iget v5, p0, LU2/a;->c:I

    .line 65
    .line 66
    const/4 v6, 0x3

    .line 67
    if-ne v5, v6, :cond_c

    .line 68
    .line 69
    const-string v5, "PhotometricInterpretation"

    .line 70
    .line 71
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    check-cast v5, LU2/a$c;

    .line 76
    .line 77
    if-eqz v5, :cond_c

    .line 78
    .line 79
    iget-object v6, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 80
    .line 81
    invoke-virtual {v5, v6}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-ne v5, v2, :cond_3

    .line 86
    .line 87
    sget-object v6, LU2/a;->p:[I

    .line 88
    .line 89
    invoke-static {v1, v6}, Ljava/util/Arrays;->equals([I[I)Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-nez v6, :cond_4

    .line 94
    .line 95
    :cond_3
    if-ne v5, v3, :cond_c

    .line 96
    .line 97
    invoke-static {v1, v4}, Ljava/util/Arrays;->equals([I[I)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_c

    .line 102
    .line 103
    :cond_4
    :goto_0
    const-string v1, "StripOffsets"

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, LU2/a$c;

    .line 110
    .line 111
    const-string v3, "StripByteCounts"

    .line 112
    .line 113
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, LU2/a$c;

    .line 118
    .line 119
    if-eqz v1, :cond_c

    .line 120
    .line 121
    if-eqz v0, :cond_c

    .line 122
    .line 123
    iget-object v3, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 124
    .line 125
    invoke-virtual {v1, v3}, LU2/a$c;->g(Ljava/nio/ByteOrder;)Ljava/io/Serializable;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-static {v1}, LU2/b;->a(Ljava/io/Serializable;)[J

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    iget-object v3, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 134
    .line 135
    invoke-virtual {v0, v3}, LU2/a$c;->g(Ljava/nio/ByteOrder;)Ljava/io/Serializable;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-static {v0}, LU2/b;->a(Ljava/io/Serializable;)[J

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-eqz v1, :cond_c

    .line 144
    .line 145
    array-length v3, v1

    .line 146
    if-nez v3, :cond_5

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_5
    if-eqz v0, :cond_c

    .line 150
    .line 151
    array-length v3, v0

    .line 152
    if-nez v3, :cond_6

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_6
    array-length v3, v1

    .line 156
    array-length v4, v0

    .line 157
    if-eq v3, v4, :cond_7

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_7
    array-length v3, v0

    .line 161
    const/4 v4, 0x0

    .line 162
    const-wide/16 v5, 0x0

    .line 163
    .line 164
    move v7, v4

    .line 165
    :goto_1
    if-ge v7, v3, :cond_8

    .line 166
    .line 167
    aget-wide v8, v0, v7

    .line 168
    .line 169
    add-long/2addr v5, v8

    .line 170
    add-int/lit8 v7, v7, 0x1

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_8
    long-to-int v3, v5

    .line 174
    new-array v3, v3, [B

    .line 175
    .line 176
    iput-boolean v2, p0, LU2/a;->g:Z

    .line 177
    .line 178
    move v5, v4

    .line 179
    move v6, v5

    .line 180
    move v7, v6

    .line 181
    :goto_2
    array-length v8, v1

    .line 182
    if-ge v5, v8, :cond_b

    .line 183
    .line 184
    aget-wide v8, v1, v5

    .line 185
    .line 186
    long-to-int v8, v8

    .line 187
    aget-wide v9, v0, v5

    .line 188
    .line 189
    long-to-int v9, v9

    .line 190
    array-length v10, v1

    .line 191
    sub-int/2addr v10, v2

    .line 192
    if-ge v5, v10, :cond_9

    .line 193
    .line 194
    add-int v10, v8, v9

    .line 195
    .line 196
    int-to-long v10, v10

    .line 197
    add-int/lit8 v12, v5, 0x1

    .line 198
    .line 199
    aget-wide v12, v1, v12

    .line 200
    .line 201
    cmp-long v10, v10, v12

    .line 202
    .line 203
    if-eqz v10, :cond_9

    .line 204
    .line 205
    iput-boolean v4, p0, LU2/a;->g:Z

    .line 206
    .line 207
    :cond_9
    sub-int/2addr v8, v6

    .line 208
    if-gez v8, :cond_a

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_a
    :try_start_0
    invoke-virtual {p1, v8}, LU2/a$b;->a(I)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 212
    .line 213
    .line 214
    add-int/2addr v6, v8

    .line 215
    new-array v8, v9, [B

    .line 216
    .line 217
    :try_start_1
    invoke-virtual {p1, v8}, LU2/a$b;->readFully([B)V
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0

    .line 218
    .line 219
    .line 220
    add-int/2addr v6, v9

    .line 221
    invoke-static {v8, v4, v3, v7, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 222
    .line 223
    .line 224
    add-int/2addr v7, v9

    .line 225
    add-int/lit8 v5, v5, 0x1

    .line 226
    .line 227
    goto :goto_2

    .line 228
    :cond_b
    iget-boolean p0, p0, LU2/a;->g:Z

    .line 229
    .line 230
    if-eqz p0, :cond_c

    .line 231
    .line 232
    aget-wide p0, v1, v4

    .line 233
    .line 234
    :catch_0
    :cond_c
    :goto_3
    return-void

    .line 235
    :cond_d
    invoke-virtual {p0, p1, v0}, LU2/a;->n(LU2/a$b;Ljava/util/HashMap;)V

    .line 236
    .line 237
    .line 238
    return-void
.end method

.method public final w(II)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 2
    .line 3
    aget-object v1, v0, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_3

    .line 10
    .line 11
    aget-object v1, v0, p2

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    aget-object v1, v0, p1

    .line 21
    .line 22
    const-string v2, "ImageLength"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, LU2/a$c;

    .line 29
    .line 30
    aget-object v3, v0, p1

    .line 31
    .line 32
    const-string v4, "ImageWidth"

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, LU2/a$c;

    .line 39
    .line 40
    aget-object v5, v0, p2

    .line 41
    .line 42
    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, LU2/a$c;

    .line 47
    .line 48
    aget-object v5, v0, p2

    .line 49
    .line 50
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, LU2/a$c;

    .line 55
    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    if-nez v3, :cond_1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    if-eqz v2, :cond_3

    .line 62
    .line 63
    if-nez v4, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object v5, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 67
    .line 68
    invoke-virtual {v1, v5}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    iget-object v5, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 73
    .line 74
    invoke-virtual {v3, v5}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    iget-object v5, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 79
    .line 80
    invoke-virtual {v2, v5}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 85
    .line 86
    invoke-virtual {v4, p0}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    if-ge v1, v2, :cond_3

    .line 91
    .line 92
    if-ge v3, p0, :cond_3

    .line 93
    .line 94
    aget-object p0, v0, p1

    .line 95
    .line 96
    aget-object v1, v0, p2

    .line 97
    .line 98
    aput-object v1, v0, p1

    .line 99
    .line 100
    aput-object p0, v0, p2

    .line 101
    .line 102
    :cond_3
    :goto_0
    return-void
.end method

.method public final x(LU2/a$f;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 2
    .line 3
    aget-object v1, v0, p2

    .line 4
    .line 5
    const-string v2, "DefaultCropSize"

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, LU2/a$c;

    .line 12
    .line 13
    aget-object v2, v0, p2

    .line 14
    .line 15
    const-string v3, "SensorTopBorder"

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, LU2/a$c;

    .line 22
    .line 23
    aget-object v3, v0, p2

    .line 24
    .line 25
    const-string v4, "SensorLeftBorder"

    .line 26
    .line 27
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, LU2/a$c;

    .line 32
    .line 33
    aget-object v4, v0, p2

    .line 34
    .line 35
    const-string v5, "SensorBottomBorder"

    .line 36
    .line 37
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, LU2/a$c;

    .line 42
    .line 43
    aget-object v5, v0, p2

    .line 44
    .line 45
    const-string v6, "SensorRightBorder"

    .line 46
    .line 47
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    check-cast v5, LU2/a$c;

    .line 52
    .line 53
    const-string v6, "ImageLength"

    .line 54
    .line 55
    const-string v7, "ImageWidth"

    .line 56
    .line 57
    if-eqz v1, :cond_5

    .line 58
    .line 59
    iget p1, v1, LU2/a$c;->a:I

    .line 60
    .line 61
    const/4 v2, 0x5

    .line 62
    const/4 v3, 0x1

    .line 63
    const/4 v4, 0x0

    .line 64
    const/4 v5, 0x2

    .line 65
    if-ne p1, v2, :cond_2

    .line 66
    .line 67
    iget-object p1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 68
    .line 69
    invoke-virtual {v1, p1}, LU2/a$c;->g(Ljava/nio/ByteOrder;)Ljava/io/Serializable;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, [LU2/a$e;

    .line 74
    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    array-length v1, p1

    .line 78
    if-eq v1, v5, :cond_0

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    aget-object v1, p1, v4

    .line 82
    .line 83
    iget-object v2, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 84
    .line 85
    invoke-static {v1, v2}, LU2/a$c;->b(LU2/a$e;Ljava/nio/ByteOrder;)LU2/a$c;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    aget-object p1, p1, v3

    .line 90
    .line 91
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 92
    .line 93
    invoke-static {p1, p0}, LU2/a$c;->b(LU2/a$e;Ljava/nio/ByteOrder;)LU2/a$c;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    :goto_0
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_2
    iget-object p1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 103
    .line 104
    invoke-virtual {v1, p1}, LU2/a$c;->g(Ljava/nio/ByteOrder;)Ljava/io/Serializable;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    check-cast p1, [I

    .line 109
    .line 110
    if-eqz p1, :cond_4

    .line 111
    .line 112
    array-length v1, p1

    .line 113
    if-eq v1, v5, :cond_3

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_3
    aget v1, p1, v4

    .line 117
    .line 118
    iget-object v2, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 119
    .line 120
    invoke-static {v1, v2}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    aget p1, p1, v3

    .line 125
    .line 126
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 127
    .line 128
    invoke-static {p1, p0}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    :goto_1
    aget-object p1, v0, p2

    .line 133
    .line 134
    invoke-virtual {p1, v7, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    aget-object p1, v0, p2

    .line 138
    .line 139
    invoke-virtual {p1, v6, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_4
    :goto_2
    invoke-static {p1}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :cond_5
    if-eqz v2, :cond_6

    .line 148
    .line 149
    if-eqz v3, :cond_6

    .line 150
    .line 151
    if-eqz v4, :cond_6

    .line 152
    .line 153
    if-eqz v5, :cond_6

    .line 154
    .line 155
    iget-object p1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 156
    .line 157
    invoke-virtual {v2, p1}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    iget-object v1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 162
    .line 163
    invoke-virtual {v4, v1}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    iget-object v2, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 168
    .line 169
    invoke-virtual {v5, v2}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    iget-object v4, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 174
    .line 175
    invoke-virtual {v3, v4}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    if-le v1, p1, :cond_8

    .line 180
    .line 181
    if-le v2, v3, :cond_8

    .line 182
    .line 183
    sub-int/2addr v1, p1

    .line 184
    sub-int/2addr v2, v3

    .line 185
    iget-object p1, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 186
    .line 187
    invoke-static {v1, p1}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    iget-object p0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 192
    .line 193
    invoke-static {v2, p0}, LU2/a$c;->c(ILjava/nio/ByteOrder;)LU2/a$c;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    aget-object v1, v0, p2

    .line 198
    .line 199
    invoke-virtual {v1, v6, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    aget-object p1, v0, p2

    .line 203
    .line 204
    invoke-virtual {p1, v7, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :cond_6
    aget-object v1, v0, p2

    .line 209
    .line 210
    invoke-virtual {v1, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    check-cast v1, LU2/a$c;

    .line 215
    .line 216
    aget-object v2, v0, p2

    .line 217
    .line 218
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    check-cast v2, LU2/a$c;

    .line 223
    .line 224
    if-eqz v1, :cond_7

    .line 225
    .line 226
    if-nez v2, :cond_8

    .line 227
    .line 228
    :cond_7
    aget-object v1, v0, p2

    .line 229
    .line 230
    const-string v2, "JPEGInterchangeFormat"

    .line 231
    .line 232
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    check-cast v1, LU2/a$c;

    .line 237
    .line 238
    aget-object v0, v0, p2

    .line 239
    .line 240
    const-string v2, "JPEGInterchangeFormatLength"

    .line 241
    .line 242
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    check-cast v0, LU2/a$c;

    .line 247
    .line 248
    if-eqz v1, :cond_8

    .line 249
    .line 250
    if-eqz v0, :cond_8

    .line 251
    .line 252
    iget-object v0, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 253
    .line 254
    invoke-virtual {v1, v0}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    iget-object v2, p0, LU2/a;->f:Ljava/nio/ByteOrder;

    .line 259
    .line 260
    invoke-virtual {v1, v2}, LU2/a$c;->e(Ljava/nio/ByteOrder;)I

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    int-to-long v2, v0

    .line 265
    invoke-virtual {p1, v2, v3}, LU2/a$f;->b(J)V

    .line 266
    .line 267
    .line 268
    new-array v1, v1, [B

    .line 269
    .line 270
    invoke-virtual {p1, v1}, LU2/a$b;->readFully([B)V

    .line 271
    .line 272
    .line 273
    new-instance p1, LU2/a$b;

    .line 274
    .line 275
    invoke-direct {p1, v1}, LU2/a$b;-><init>([B)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p0, p1, v0, p2}, LU2/a;->f(LU2/a$b;II)V

    .line 279
    .line 280
    .line 281
    :cond_8
    return-void
.end method

.method public final y()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x5

    .line 3
    invoke-virtual {p0, v0, v1}, LU2/a;->w(II)V

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x4

    .line 7
    invoke-virtual {p0, v0, v2}, LU2/a;->w(II)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v1, v2}, LU2/a;->w(II)V

    .line 11
    .line 12
    .line 13
    iget-object v3, p0, LU2/a;->d:[Ljava/util/HashMap;

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    aget-object v5, v3, v4

    .line 17
    .line 18
    const-string v6, "PixelXDimension"

    .line 19
    .line 20
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    check-cast v5, LU2/a$c;

    .line 25
    .line 26
    aget-object v4, v3, v4

    .line 27
    .line 28
    const-string v6, "PixelYDimension"

    .line 29
    .line 30
    invoke-virtual {v4, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    check-cast v4, LU2/a$c;

    .line 35
    .line 36
    const-string v6, "ImageLength"

    .line 37
    .line 38
    const-string v7, "ImageWidth"

    .line 39
    .line 40
    if-eqz v5, :cond_0

    .line 41
    .line 42
    if-eqz v4, :cond_0

    .line 43
    .line 44
    aget-object v8, v3, v0

    .line 45
    .line 46
    invoke-virtual {v8, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    aget-object v5, v3, v0

    .line 50
    .line 51
    invoke-virtual {v5, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    :cond_0
    aget-object v4, v3, v2

    .line 55
    .line 56
    invoke-virtual {v4}, Ljava/util/HashMap;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_1

    .line 61
    .line 62
    aget-object v4, v3, v1

    .line 63
    .line 64
    invoke-virtual {p0, v4}, LU2/a;->o(Ljava/util/HashMap;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_1

    .line 69
    .line 70
    aget-object v4, v3, v1

    .line 71
    .line 72
    aput-object v4, v3, v2

    .line 73
    .line 74
    new-instance v4, Ljava/util/HashMap;

    .line 75
    .line 76
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 77
    .line 78
    .line 79
    aput-object v4, v3, v1

    .line 80
    .line 81
    :cond_1
    aget-object v3, v3, v2

    .line 82
    .line 83
    invoke-virtual {p0, v3}, LU2/a;->o(Ljava/util/HashMap;)Z

    .line 84
    .line 85
    .line 86
    const-string v3, "ThumbnailOrientation"

    .line 87
    .line 88
    const-string v4, "Orientation"

    .line 89
    .line 90
    invoke-virtual {p0, v0, v3, v4}, LU2/a;->u(ILjava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const-string v5, "ThumbnailImageLength"

    .line 94
    .line 95
    invoke-virtual {p0, v0, v5, v6}, LU2/a;->u(ILjava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    const-string v8, "ThumbnailImageWidth"

    .line 99
    .line 100
    invoke-virtual {p0, v0, v8, v7}, LU2/a;->u(ILjava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v1, v3, v4}, LU2/a;->u(ILjava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v1, v5, v6}, LU2/a;->u(ILjava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v1, v8, v7}, LU2/a;->u(ILjava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v2, v4, v3}, LU2/a;->u(ILjava/lang/String;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v2, v6, v5}, LU2/a;->u(ILjava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v2, v7, v8}, LU2/a;->u(ILjava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    return-void
.end method
