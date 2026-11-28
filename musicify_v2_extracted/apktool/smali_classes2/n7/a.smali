.class public final Ln7/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln7/a$a;,
        Ln7/a$b;,
        Ln7/a$c;,
        Ln7/a$d;
    }
.end annotation


# static fields
.field public static final a:Ln7/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ln7/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ln7/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ln7/a;->a:Ln7/a;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Ln7/a;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(I)Ljava/lang/String;
    .locals 1

    .line 1
    const v0, 0xffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p0, v0

    .line 5
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "#%06X"

    .line 19
    .line 20
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static final b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;
    .locals 14
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceType"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x1

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkJoeColors()[Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    sget-object v5, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    sget-object v7, Ln7/a;->a:Ln7/a;

    .line 20
    .line 21
    if-eqz v6, :cond_a

    .line 22
    .line 23
    array-length v6, v4

    .line 24
    if-ge v6, v2, :cond_0

    .line 25
    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string v5, "#"

    .line 33
    .line 34
    invoke-static {v5, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    aget-object v6, v4, v1

    .line 39
    .line 40
    invoke-static {v5, v6}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    aget-object v8, v4, v3

    .line 45
    .line 46
    invoke-static {v5, v8}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    aget-object v4, v4, v0

    .line 51
    .line 52
    invoke-static {v5, v4}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    filled-new-array {p0, v6, v8, v4}, [Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    new-instance v4, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_1

    .line 78
    .line 79
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    check-cast v5, Ljava/lang/String;

    .line 84
    .line 85
    new-array v6, v2, [F

    .line 86
    .line 87
    invoke-static {v5}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    invoke-static {v5, v6}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 92
    .line 93
    .line 94
    new-instance v5, Ln7/a$c;

    .line 95
    .line 96
    aget v8, v6, v1

    .line 97
    .line 98
    aget v9, v6, v3

    .line 99
    .line 100
    aget v6, v6, v0

    .line 101
    .line 102
    invoke-direct {v5, v8, v9, v6}, Ln7/a$c;-><init>(FFF)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_1
    new-instance p0, Ln7/a$c;

    .line 110
    .line 111
    const/4 v5, 0x0

    .line 112
    const v6, 0x3f6e147b    # 0.93f

    .line 113
    .line 114
    .line 115
    invoke-direct {p0, v5, v5, v6}, Ln7/a$c;-><init>(FFF)V

    .line 116
    .line 117
    .line 118
    new-instance v6, Ln7/a$c;

    .line 119
    .line 120
    const v8, 0x3f3ae148    # 0.73f

    .line 121
    .line 122
    .line 123
    invoke-direct {v6, v5, v5, v8}, Ln7/a$c;-><init>(FFF)V

    .line 124
    .line 125
    .line 126
    new-instance v8, Ln7/a$c;

    .line 127
    .line 128
    const v9, 0x3e6b851f    # 0.23f

    .line 129
    .line 130
    .line 131
    invoke-direct {v8, v5, v5, v9}, Ln7/a$c;-><init>(FFF)V

    .line 132
    .line 133
    .line 134
    new-instance v9, Ln7/a$c;

    .line 135
    .line 136
    const v10, 0x3d8f5c29    # 0.07f

    .line 137
    .line 138
    .line 139
    invoke-direct {v9, v5, v5, v10}, Ln7/a$c;-><init>(FFF)V

    .line 140
    .line 141
    .line 142
    filled-new-array {p0, v6, v8, v9}, [Ln7/a$c;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    new-instance v6, Ln7/a$c;

    .line 151
    .line 152
    const v8, 0x3eb33333    # 0.35f

    .line 153
    .line 154
    .line 155
    const v9, 0x3f733333    # 0.95f

    .line 156
    .line 157
    .line 158
    invoke-direct {v6, v5, v8, v9}, Ln7/a$c;-><init>(FFF)V

    .line 159
    .line 160
    .line 161
    new-instance v8, Ln7/a$c;

    .line 162
    .line 163
    const/high16 v9, 0x3f400000    # 0.75f

    .line 164
    .line 165
    const/high16 v10, 0x3f800000    # 1.0f

    .line 166
    .line 167
    invoke-direct {v8, v5, v9, v10}, Ln7/a$c;-><init>(FFF)V

    .line 168
    .line 169
    .line 170
    new-instance v11, Ln7/a$c;

    .line 171
    .line 172
    const v12, 0x3f333333    # 0.7f

    .line 173
    .line 174
    .line 175
    invoke-direct {v11, v5, v10, v12}, Ln7/a$c;-><init>(FFF)V

    .line 176
    .line 177
    .line 178
    new-instance v12, Ln7/a$c;

    .line 179
    .line 180
    const/high16 v13, 0x3e800000    # 0.25f

    .line 181
    .line 182
    invoke-direct {v12, v5, v10, v13}, Ln7/a$c;-><init>(FFF)V

    .line 183
    .line 184
    .line 185
    filled-new-array {v6, v8, v11, v12}, [Ln7/a$c;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    invoke-static {v5}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    if-eqz v6, :cond_2

    .line 198
    .line 199
    goto/16 :goto_3

    .line 200
    .line 201
    :cond_2
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    :cond_3
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 206
    .line 207
    .line 208
    move-result v8

    .line 209
    if-eqz v8, :cond_8

    .line 210
    .line 211
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v8

    .line 215
    check-cast v8, Ln7/a$c;

    .line 216
    .line 217
    iget v10, v8, Ln7/a$c;->b:F

    .line 218
    .line 219
    const v11, 0x3cf5c28f    # 0.03f

    .line 220
    .line 221
    .line 222
    cmpg-float v11, v10, v11

    .line 223
    .line 224
    if-lez v11, :cond_3

    .line 225
    .line 226
    const v11, 0x3dcccccd    # 0.1f

    .line 227
    .line 228
    .line 229
    cmpg-float v10, v10, v11

    .line 230
    .line 231
    iget v8, v8, Ln7/a$c;->c:F

    .line 232
    .line 233
    if-gtz v10, :cond_4

    .line 234
    .line 235
    cmpg-float v10, v8, v13

    .line 236
    .line 237
    if-lez v10, :cond_3

    .line 238
    .line 239
    cmpl-float v10, v8, v9

    .line 240
    .line 241
    if-gez v10, :cond_3

    .line 242
    .line 243
    :cond_4
    const v10, 0x3d75c28f    # 0.06f

    .line 244
    .line 245
    .line 246
    cmpg-float v8, v8, v10

    .line 247
    .line 248
    if-gtz v8, :cond_5

    .line 249
    .line 250
    goto :goto_1

    .line 251
    :cond_5
    new-instance p0, Ln7/a$e;

    .line 252
    .line 253
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 254
    .line 255
    .line 256
    invoke-static {v4, p0}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    check-cast p0, Ljava/lang/Iterable;

    .line 261
    .line 262
    new-instance v4, Ljava/util/ArrayList;

    .line 263
    .line 264
    const/16 v6, 0xa

    .line 265
    .line 266
    invoke-static {p0, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 267
    .line 268
    .line 269
    move-result v6

    .line 270
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 271
    .line 272
    .line 273
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    move v6, v1

    .line 278
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 279
    .line 280
    .line 281
    move-result v8

    .line 282
    if-eqz v8, :cond_7

    .line 283
    .line 284
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v8

    .line 288
    add-int/lit8 v9, v6, 0x1

    .line 289
    .line 290
    if-ltz v6, :cond_6

    .line 291
    .line 292
    check-cast v8, Ln7/a$c;

    .line 293
    .line 294
    new-instance v10, Ln7/a$c;

    .line 295
    .line 296
    iget v8, v8, Ln7/a$c;->a:F

    .line 297
    .line 298
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v11

    .line 302
    check-cast v11, Ln7/a$c;

    .line 303
    .line 304
    iget v11, v11, Ln7/a$c;->b:F

    .line 305
    .line 306
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v6

    .line 310
    check-cast v6, Ln7/a$c;

    .line 311
    .line 312
    iget v6, v6, Ln7/a$c;->c:F

    .line 313
    .line 314
    invoke-direct {v10, v8, v11, v6}, Ln7/a$c;-><init>(FFF)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move v6, v9

    .line 321
    goto :goto_2

    .line 322
    :cond_6
    invoke-static {}, Lbi/o;->z()V

    .line 323
    .line 324
    .line 325
    const/4 p0, 0x0

    .line 326
    throw p0

    .line 327
    :cond_7
    move-object p0, v4

    .line 328
    :cond_8
    :goto_3
    new-instance v4, Ljava/util/ArrayList;

    .line 329
    .line 330
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 331
    .line 332
    .line 333
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 334
    .line 335
    .line 336
    move-result-object p0

    .line 337
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    if-eqz v5, :cond_9

    .line 342
    .line 343
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v5

    .line 347
    check-cast v5, Ln7/a$c;

    .line 348
    .line 349
    iget v6, v5, Ln7/a$c;->a:F

    .line 350
    .line 351
    invoke-static {v6}, Lqi/a;->b(F)I

    .line 352
    .line 353
    .line 354
    move-result v6

    .line 355
    int-to-float v6, v6

    .line 356
    iget v8, v5, Ln7/a$c;->b:F

    .line 357
    .line 358
    iget v5, v5, Ln7/a$c;->c:F

    .line 359
    .line 360
    new-array v9, v2, [F

    .line 361
    .line 362
    aput v6, v9, v1

    .line 363
    .line 364
    aput v8, v9, v3

    .line 365
    .line 366
    aput v5, v9, v0

    .line 367
    .line 368
    invoke-static {v9}, Landroid/graphics/Color;->HSVToColor([F)I

    .line 369
    .line 370
    .line 371
    move-result v5

    .line 372
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 373
    .line 374
    .line 375
    invoke-static {v5}, Ln7/a;->a(I)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v5

    .line 379
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 380
    .line 381
    .line 382
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    goto :goto_4

    .line 386
    :cond_9
    return-object v4

    .line 387
    :cond_a
    :goto_5
    const p0, 0x7f0603d4

    .line 388
    .line 389
    .line 390
    invoke-virtual {v5, p0}, Landroid/content/Context;->getColor(I)I

    .line 391
    .line 392
    .line 393
    move-result p0

    .line 394
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    invoke-static {p0}, Ln7/a;->a(I)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object p0

    .line 401
    const v0, 0x7f0603d5

    .line 402
    .line 403
    .line 404
    invoke-virtual {v5, v0}, Landroid/content/Context;->getColor(I)I

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    invoke-static {v0}, Ln7/a;->a(I)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    const v1, 0x7f0603d6

    .line 413
    .line 414
    .line 415
    invoke-virtual {v5, v1}, Landroid/content/Context;->getColor(I)I

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    invoke-static {v1}, Ln7/a;->a(I)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    const v2, 0x7f0603d7

    .line 424
    .line 425
    .line 426
    invoke-virtual {v5, v2}, Landroid/content/Context;->getColor(I)I

    .line 427
    .line 428
    .line 429
    move-result v2

    .line 430
    invoke-static {v2}, Ln7/a;->a(I)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    filled-new-array {p0, v0, v1, v2}, [Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object p0

    .line 438
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 439
    .line 440
    .line 441
    move-result-object p0

    .line 442
    return-object p0
.end method

.method public static c(ILjava/util/List;)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    move-object v1, p1

    .line 5
    check-cast v1, Ljava/lang/Iterable;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    move-object v3, v2

    .line 22
    check-cast v3, Ln7/a$a;

    .line 23
    .line 24
    iget v3, v3, Ln7/a$a;->b:I

    .line 25
    .line 26
    if-ne v3, p0, :cond_0

    .line 27
    .line 28
    move-object v0, v2

    .line 29
    :cond_1
    check-cast v0, Ln7/a$a;

    .line 30
    .line 31
    :cond_2
    if-nez v0, :cond_3

    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    return p0

    .line 35
    :cond_3
    invoke-interface {p1, v0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0
.end method

.method public static d(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;LJ9/a;Ln7/a$d;Ljava/lang/String;Ljava/util/List;Z)Ljava/util/ArrayList;
    .locals 57

    move-object/from16 v0, p0

    move-object/from16 v4, p2

    move-object/from16 v12, p4

    const/4 v14, 0x0

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x2

    const/4 v7, 0x3

    const-string v8, "colors"

    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "initState"

    invoke-static {v12, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 2
    sget-object v9, Ln7/a$d;->CUSTOM_ARTWORK:Ln7/a$d;

    const/4 v10, 0x0

    if-ne v12, v9, :cond_1

    if-eqz p5, :cond_0

    .line 3
    invoke-static/range {p5 .. p5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    goto :goto_0

    :cond_0
    move-object v11, v10

    :goto_0
    if-nez v11, :cond_2

    move-object/from16 v11, p6

    goto :goto_1

    :cond_1
    move-object v11, v10

    :cond_2
    :goto_1
    if-eqz v11, :cond_3

    move-object v1, v10

    goto :goto_2

    :cond_3
    const v1, 0x7f0603d8

    .line 4
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 5
    :goto_2
    sget-object v17, Ln7/a$b;->EXPRESSION_0:Ln7/a$b;

    invoke-virtual/range {v17 .. v17}, Ln7/a$b;->a()I

    move-result v17

    move/from16 v18, v6

    move-object v6, v1

    .line 6
    new-instance v1, Ln7/a$a;

    move-object/from16 v19, v8

    const/4 v8, 0x0

    move-object/from16 v20, v9

    const/4 v9, 0x0

    move/from16 v21, v2

    const/4 v2, 0x0

    move/from16 v22, v5

    const/4 v5, 0x0

    move/from16 v23, v7

    const/4 v7, 0x0

    move-object/from16 v24, v10

    move-object v10, v11

    const/16 v11, 0xe1

    move/from16 v3, v17

    move-object/from16 v15, v19

    move-object/from16 v13, v20

    invoke-direct/range {v1 .. v11}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    if-eqz p7, :cond_4

    if-ne v12, v13, :cond_5

    .line 7
    :cond_4
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    :cond_5
    sget-object v1, Ln7/a$d;->FOUR_UP:Ln7/a$d;

    if-ne v12, v1, :cond_8

    if-nez p6, :cond_7

    if-eqz p5, :cond_6

    .line 9
    invoke-static/range {p5 .. p5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    move-object v10, v1

    goto :goto_3

    :cond_6
    const/4 v10, 0x0

    goto :goto_3

    :cond_7
    move-object/from16 v10, p6

    .line 10
    :goto_3
    new-instance v1, Ln7/a$a;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v2, 0x0

    const/4 v3, -0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v11, 0x2f1

    move-object/from16 v4, p2

    invoke-direct/range {v1 .. v11}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    .line 11
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_8
    move-object/from16 v4, p2

    .line 12
    :goto_4
    move-object v1, v4

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_e

    .line 13
    new-array v1, v14, [Landroid/graphics/drawable/Drawable;

    .line 14
    new-instance v9, Lfc/d;

    const/4 v2, 0x0

    invoke-direct {v9, v0, v2, v14}, Lfc/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 15
    invoke-virtual {v9, v4}, Lfc/d;->setIncomingColors(Ljava/util/List;)V

    .line 16
    new-instance v13, Lfc/a;

    .line 17
    invoke-direct {v13, v1}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f070069

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v1

    float-to-int v3, v1

    .line 19
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 20
    invoke-static {v3, v3, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v6

    .line 21
    invoke-static {v3, v3, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v7

    .line 22
    invoke-static {v3, v3, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v8

    .line 23
    invoke-static {v3, v3, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    const/high16 v10, 0x40000000    # 2.0f

    div-float v10, v1, v10

    .line 24
    new-instance v11, Landroid/graphics/Canvas;

    invoke-direct {v11, v7}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 25
    new-instance v2, Landroid/graphics/Canvas;

    invoke-direct {v2, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 26
    new-instance v14, Landroid/graphics/Canvas;

    invoke-direct {v14, v8}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    move-object/from16 p6, v5

    const/16 v5, -0x1e

    int-to-float v5, v5

    .line 27
    invoke-virtual {v14, v5, v10, v10}, Landroid/graphics/Canvas;->rotate(FFF)V

    move-object/from16 v18, v9

    .line 28
    new-instance v9, Landroid/graphics/Canvas;

    invoke-direct {v9, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    move-object/from16 v19, v3

    .line 29
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    move-object/from16 v20, v15

    const v15, 0x7f07016b

    invoke-virtual {v3, v15}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v3

    .line 30
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v15

    move/from16 v21, v3

    const v3, 0x7f07016a

    invoke-virtual {v15, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v3

    const/4 v15, 0x2

    .line 31
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 32
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v29

    .line 33
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 34
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v30

    const/4 v15, 0x3

    .line 35
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 36
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v31

    .line 37
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 38
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v32

    const/4 v15, 0x0

    .line 39
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Ljava/lang/String;

    .line 40
    invoke-static/range {v17 .. v17}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v33

    .line 41
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 42
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v34

    const/4 v15, 0x3

    .line 43
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 44
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v35

    .line 45
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 46
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v36

    const/4 v15, 0x2

    .line 47
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 48
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v37

    .line 49
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 50
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v38

    const/4 v15, 0x3

    .line 51
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 52
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v39

    .line 53
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/String;

    .line 54
    invoke-static/range {v22 .. v22}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v15

    move/from16 v22, v3

    const/16 v3, 0x50

    .line 55
    invoke-static {v15, v3}, Lfc/b;->a(II)I

    move-result v40

    const/4 v15, 0x3

    .line 56
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Ljava/lang/String;

    .line 57
    invoke-static/range {v23 .. v23}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    const/16 v12, 0x32

    .line 58
    invoke-static {v3, v12}, Lfc/b;->a(II)I

    move-result v41

    .line 59
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 60
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    .line 61
    invoke-static {v3, v12}, Lfc/b;->a(II)I

    move-result v42

    .line 62
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 63
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    const/16 v12, 0x50

    .line 64
    invoke-static {v3, v12}, Lfc/b;->a(II)I

    move-result v43

    .line 65
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 66
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v44

    const/4 v15, 0x2

    .line 67
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 68
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v45

    .line 69
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 70
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v46

    .line 71
    filled-new-array/range {v29 .. v46}, [I

    move-result-object v3

    const/16 v12, 0x12

    .line 72
    new-array v12, v12, [F

    fill-array-data v12, :array_0

    .line 73
    new-instance v15, Landroid/graphics/SweepGradient;

    invoke-direct {v15, v10, v10, v3, v12}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 74
    new-instance v3, Landroid/graphics/Paint;

    const/4 v12, 0x4

    invoke-direct {v3, v12}, Landroid/graphics/Paint;-><init>(I)V

    .line 75
    invoke-virtual {v3, v15}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    const/4 v15, 0x2

    int-to-float v12, v15

    move/from16 v26, v15

    div-float v15, v1, v12

    .line 76
    invoke-virtual {v2, v15, v15, v1, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 77
    new-instance v1, Landroid/graphics/RectF;

    div-int/lit8 v3, v21, 0x2

    int-to-float v2, v3

    sub-float v3, v10, v2

    div-int/lit8 v15, v22, 0x2

    int-to-float v15, v15

    move/from16 v21, v2

    sub-float v2, v10, v15

    move/from16 v22, v12

    add-float v12, v10, v21

    add-float/2addr v15, v10

    invoke-direct {v1, v3, v2, v12, v15}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 78
    invoke-virtual {v11, v5, v10, v10}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 79
    new-instance v2, Landroid/graphics/Paint;

    const/4 v12, 0x1

    invoke-direct {v2, v12}, Landroid/graphics/Paint;-><init>(I)V

    const/high16 v15, -0x1000000

    .line 80
    invoke-virtual {v2, v15}, Landroid/graphics/Paint;->setColor(I)V

    .line 81
    invoke-virtual {v11, v1, v2}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 82
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1, v12}, Landroid/graphics/Paint;-><init>(I)V

    .line 83
    invoke-virtual {v1, v15}, Landroid/graphics/Paint;->setColor(I)V

    const/4 v2, 0x0

    .line 84
    invoke-virtual {v9, v7, v2, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 85
    new-instance v3, Landroid/graphics/PorterDuffXfermode;

    sget-object v5, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v3, v5}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 86
    invoke-virtual {v9, v6, v2, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    const/4 v3, 0x0

    .line 87
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 88
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f07016d

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    .line 89
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v5, 0x7f07016c

    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v3

    .line 90
    new-instance v5, Landroid/graphics/RectF;

    const/16 v26, 0x2

    div-int/lit8 v1, v1, 0x2

    int-to-float v1, v1

    sub-float v11, v10, v1

    div-int/lit8 v3, v3, 0x2

    int-to-float v3, v3

    move/from16 v21, v15

    sub-float v15, v10, v3

    add-float/2addr v1, v10

    add-float/2addr v10, v3

    invoke-direct {v5, v11, v15, v1, v10}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 91
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1, v12}, Landroid/graphics/Paint;-><init>(I)V

    const/4 v15, 0x3

    .line 92
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 93
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    const/16 v10, 0x37

    .line 94
    invoke-static {v3, v10}, Lfc/b;->a(II)I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 95
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 96
    new-instance v10, Landroid/graphics/BlurMaskFilter;

    const/high16 v11, 0x432a0000    # 170.0f

    sget-object v15, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    invoke-direct {v10, v11, v15}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    invoke-virtual {v1, v10}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 97
    invoke-virtual {v14, v5, v1}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 98
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1, v12}, Landroid/graphics/Paint;-><init>(I)V

    const/4 v15, 0x0

    .line 99
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    .line 100
    invoke-static {v10}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v10

    .line 101
    invoke-virtual {v1, v10}, Landroid/graphics/Paint;->setColor(I)V

    .line 102
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 103
    invoke-virtual {v14, v5, v1}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 104
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f070069

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    .line 105
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v5

    const/4 v15, 0x3

    .line 106
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    .line 107
    invoke-static {v10}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v10

    const/4 v15, 0x0

    .line 108
    filled-new-array {v10, v15}, [I

    move-result-object v32

    .line 109
    new-instance v28, Landroid/graphics/RadialGradient;

    const/16 v26, 0x2

    .line 110
    div-int/lit8 v10, v1, 0x2

    int-to-float v10, v10

    sget-object v39, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/16 v30, 0x0

    const/16 v33, 0x0

    move/from16 v31, v10

    move/from16 v29, v10

    move-object/from16 v34, v39

    .line 111
    invoke-direct/range {v28 .. v34}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v10, v28

    .line 112
    new-instance v11, Landroid/graphics/Paint;

    invoke-direct {v11, v12}, Landroid/graphics/Paint;-><init>(I)V

    .line 113
    invoke-virtual {v11, v12}, Landroid/graphics/Paint;->setDither(Z)V

    .line 114
    invoke-virtual {v11, v10}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 115
    new-instance v10, Landroid/graphics/RectF;

    int-to-float v1, v1

    int-to-float v5, v5

    invoke-direct {v10, v2, v2, v1, v5}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 116
    invoke-virtual {v14, v10, v11}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/4 v1, 0x0

    .line 117
    invoke-virtual {v9, v8, v2, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 118
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->recycle()V

    .line 119
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->recycle()V

    .line 120
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->recycle()V

    .line 121
    new-instance v14, Lfc/c;

    invoke-direct {v14, v0, v4}, Lfc/c;-><init>(Landroid/content/Context;Ljava/util/List;)V

    const/4 v15, 0x3

    .line 122
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 123
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    .line 124
    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-static {v5}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v5

    const/4 v15, 0x0

    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    filled-new-array {v1, v5, v6, v7}, [I

    move-result-object v1

    const/4 v5, 0x4

    .line 125
    new-array v6, v5, [F

    fill-array-data v6, :array_1

    .line 126
    new-instance v5, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v5}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 127
    sget-object v7, Landroid/graphics/drawable/GradientDrawable$Orientation;->TL_BR:Landroid/graphics/drawable/GradientDrawable$Orientation;

    invoke-virtual {v5, v7}, Landroid/graphics/drawable/GradientDrawable;->setOrientation(Landroid/graphics/drawable/GradientDrawable$Orientation;)V

    .line 128
    invoke-virtual {v5, v1, v6}, Landroid/graphics/drawable/GradientDrawable;->setColors([I[F)V

    .line 129
    invoke-virtual {v13, v5}, Landroid/graphics/drawable/LayerDrawable;->addLayer(Landroid/graphics/drawable/Drawable;)I

    .line 130
    sget-object v1, Ln7/a$b;->EXPRESSION_9:Ln7/a$b;

    invoke-virtual {v1}, Ln7/a$b;->a()I

    move-result v1

    .line 131
    new-instance v28, Ln7/a$a;

    const/4 v15, -0x1

    .line 132
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v11, 0x370

    move-object/from16 v2, p1

    move-object/from16 v12, p6

    move/from16 p5, v15

    move-object/from16 v9, v18

    move-object/from16 v47, v19

    move v15, v3

    move v3, v1

    move-object/from16 v1, v28

    .line 133
    invoke-direct/range {v1 .. v11}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    const/4 v1, 0x0

    .line 134
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 135
    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    .line 136
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v15}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    float-to-int v3, v2

    .line 137
    invoke-static {v3, v3, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    .line 138
    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    const/4 v6, 0x3

    .line 139
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 140
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    const/4 v7, 0x0

    .line 141
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 142
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    filled-new-array {v6, v7}, [I

    move-result-object v34

    const/4 v6, 0x2

    .line 143
    new-array v7, v6, [F

    fill-array-data v7, :array_2

    const-wide v8, 0x4060e00000000000L    # 135.0

    .line 144
    invoke-static {v8, v9}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v8

    .line 145
    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    move-result-wide v10

    move-object/from16 v35, v7

    float-to-double v6, v2

    mul-double/2addr v10, v6

    double-to-float v10, v10

    .line 146
    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    move-result-wide v8

    mul-double/2addr v8, v6

    double-to-float v6, v8

    .line 147
    new-instance v29, Landroid/graphics/LinearGradient;

    sget-object v56, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    move/from16 v31, v2

    move/from16 v30, v2

    move/from16 v33, v6

    move/from16 v32, v10

    move-object/from16 v36, v56

    invoke-direct/range {v29 .. v36}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v6, v29

    .line 148
    new-instance v7, Landroid/graphics/Paint;

    invoke-direct {v7}, Landroid/graphics/Paint;-><init>()V

    .line 149
    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 150
    new-instance v6, Landroid/graphics/RectF;

    const/4 v8, 0x0

    invoke-direct {v6, v8, v8, v2, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 151
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/4 v6, 0x3

    .line 152
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 153
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    .line 154
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 155
    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v9

    const/4 v10, 0x0

    .line 156
    filled-new-array {v7, v9, v10}, [I

    move-result-object v37

    .line 157
    new-array v7, v6, [F

    fill-array-data v7, :array_3

    .line 158
    new-instance v33, Landroid/graphics/RadialGradient;

    move/from16 v35, v2

    move/from16 v36, v2

    move/from16 v34, v2

    move-object/from16 v38, v7

    invoke-direct/range {v33 .. v39}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v6, v33

    .line 159
    new-instance v7, Landroid/graphics/Paint;

    invoke-direct {v7}, Landroid/graphics/Paint;-><init>()V

    .line 160
    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 161
    new-instance v6, Landroid/graphics/RectF;

    invoke-direct {v6, v8, v8, v2, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 162
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/4 v6, 0x1

    .line 163
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 164
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    const/4 v10, 0x0

    .line 165
    filled-new-array {v6, v10, v10}, [I

    move-result-object v37

    const/4 v6, 0x3

    .line 166
    new-array v7, v6, [F

    fill-array-data v7, :array_4

    .line 167
    new-instance v33, Landroid/graphics/RadialGradient;

    const/16 v34, 0x0

    move-object/from16 v38, v7

    invoke-direct/range {v33 .. v39}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v6, v33

    .line 168
    new-instance v7, Landroid/graphics/Paint;

    invoke-direct {v7}, Landroid/graphics/Paint;-><init>()V

    .line 169
    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 170
    new-instance v6, Landroid/graphics/RectF;

    invoke-direct {v6, v8, v8, v2, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 171
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/4 v6, 0x1

    .line 172
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 173
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    const/4 v10, 0x0

    .line 174
    filled-new-array {v6, v10, v10}, [I

    move-result-object v37

    const/4 v6, 0x3

    .line 175
    new-array v7, v6, [F

    fill-array-data v7, :array_5

    .line 176
    new-instance v33, Landroid/graphics/RadialGradient;

    const/16 v35, 0x0

    move/from16 v34, v2

    move-object/from16 v38, v7

    invoke-direct/range {v33 .. v39}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v6, v33

    .line 177
    new-instance v7, Landroid/graphics/Paint;

    invoke-direct {v7}, Landroid/graphics/Paint;-><init>()V

    .line 178
    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 179
    new-instance v6, Landroid/graphics/RectF;

    invoke-direct {v6, v8, v8, v2, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 180
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/4 v10, 0x0

    .line 181
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 182
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    .line 183
    filled-new-array {v6, v10}, [I

    move-result-object v37

    const/4 v6, 0x2

    .line 184
    new-array v7, v6, [F

    fill-array-data v7, :array_6

    .line 185
    new-instance v33, Landroid/graphics/RadialGradient;

    const/16 v34, 0x0

    move-object/from16 v38, v7

    invoke-direct/range {v33 .. v39}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v6, v33

    .line 186
    new-instance v7, Landroid/graphics/Paint;

    invoke-direct {v7}, Landroid/graphics/Paint;-><init>()V

    .line 187
    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 188
    new-instance v6, Landroid/graphics/RectF;

    invoke-direct {v6, v8, v8, v2, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 189
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 190
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const-string v5, "getResources(...)"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    move/from16 v27, v8

    .line 191
    new-instance v8, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v8, v2, v3}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 192
    sget-object v2, Ln7/a$b;->EXPRESSION_1:Ln7/a$b;

    invoke-virtual {v2}, Ln7/a$b;->a()I

    move-result v3

    .line 193
    new-instance v29, Ln7/a$a;

    move-object v2, v5

    .line 194
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 195
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/16 v11, 0x3a0

    move-object v15, v2

    move-object/from16 p6, v13

    move/from16 v13, v27

    move-object/from16 v1, v29

    move-object/from16 v2, p1

    .line 196
    invoke-direct/range {v1 .. v11}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    .line 197
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 198
    new-instance v8, Landroid/graphics/drawable/BitmapDrawable;

    move-object/from16 v2, v47

    invoke-direct {v8, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 199
    sget-object v1, Ln7/a$b;->EXPRESSION_2:Ln7/a$b;

    invoke-virtual {v1}, Ln7/a$b;->a()I

    move-result v3

    .line 200
    new-instance v1, Ln7/a$a;

    .line 201
    invoke-static/range {p5 .. p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v6, 0x0

    const/16 v11, 0x390

    move-object/from16 v2, p1

    move-object/from16 v4, p2

    move-object/from16 v7, p6

    .line 202
    invoke-direct/range {v1 .. v11}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    move-object/from16 v30, v1

    const/4 v6, 0x3

    .line 203
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 204
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    .line 205
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f070069

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    float-to-int v3, v2

    .line 206
    invoke-static {v3, v3, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    .line 207
    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    div-float v6, v2, v22

    const/4 v10, 0x0

    .line 208
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 209
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v31

    .line 210
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 211
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v32

    const/4 v7, 0x1

    .line 212
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 213
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v33

    const/4 v8, 0x2

    .line 214
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 215
    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v34

    .line 216
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 217
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v35

    .line 218
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 219
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v36

    filled-new-array/range {v31 .. v36}, [I

    move-result-object v54

    .line 220
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 221
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v31

    .line 222
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 223
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v32

    const/4 v8, 0x2

    .line 224
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 225
    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v33

    .line 226
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 227
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v34

    const/4 v10, 0x0

    .line 228
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 229
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v35

    .line 230
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 231
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v36

    filled-new-array/range {v31 .. v36}, [I

    move-result-object v7

    const/4 v8, 0x6

    .line 232
    new-array v9, v8, [F

    fill-array-data v9, :array_7

    .line 233
    new-array v10, v8, [F

    fill-array-data v10, :array_8

    .line 234
    new-instance v49, Landroid/graphics/LinearGradient;

    const/16 v52, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    move/from16 v53, v2

    move-object/from16 v55, v9

    invoke-direct/range {v49 .. v56}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v8, v49

    .line 235
    new-instance v9, Landroid/graphics/Paint;

    invoke-direct {v9}, Landroid/graphics/Paint;-><init>()V

    .line 236
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 237
    new-instance v8, Landroid/graphics/RectF;

    invoke-direct {v8, v13, v13, v6, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 238
    invoke-virtual {v5, v8, v9}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 239
    new-instance v49, Landroid/graphics/LinearGradient;

    move-object/from16 v54, v7

    move-object/from16 v55, v10

    invoke-direct/range {v49 .. v56}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v7, v49

    .line 240
    new-instance v8, Landroid/graphics/Paint;

    invoke-direct {v8}, Landroid/graphics/Paint;-><init>()V

    .line 241
    invoke-virtual {v8, v7}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 242
    new-instance v7, Landroid/graphics/RectF;

    invoke-direct {v7, v6, v13, v2, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 243
    invoke-virtual {v5, v7, v8}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/4 v10, 0x0

    .line 244
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 245
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    .line 246
    filled-new-array {v7, v10}, [I

    move-result-object v54

    const/4 v8, 0x2

    .line 247
    new-array v7, v8, [F

    fill-array-data v7, :array_9

    .line 248
    new-instance v49, Landroid/graphics/LinearGradient;

    move/from16 v53, v6

    move-object/from16 v55, v7

    invoke-direct/range {v49 .. v56}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v7, v49

    .line 249
    new-instance v8, Landroid/graphics/Paint;

    invoke-direct {v8}, Landroid/graphics/Paint;-><init>()V

    .line 250
    invoke-virtual {v8, v7}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 251
    new-instance v7, Landroid/graphics/RectF;

    invoke-direct {v7, v13, v13, v2, v6}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 252
    invoke-virtual {v5, v7, v8}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 253
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-static {v2, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 254
    new-instance v8, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v8, v2, v3}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 255
    sget-object v2, Ln7/a$b;->EXPRESSION_3:Ln7/a$b;

    invoke-virtual {v2}, Ln7/a$b;->a()I

    move-result v3

    .line 256
    new-instance v31, Ln7/a$a;

    .line 257
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 258
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/16 v11, 0x3a0

    move-object/from16 v2, p1

    move-object/from16 v1, v31

    .line 259
    invoke-direct/range {v1 .. v11}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    const/4 v6, 0x3

    .line 260
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 261
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    .line 262
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f070069

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    float-to-int v3, v2

    .line 263
    invoke-static {v3, v3, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    .line 264
    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 265
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f070177

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v6

    .line 266
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f07016e

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v32

    .line 267
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f07016f

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v33

    .line 268
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070170

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v34

    .line 269
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070171

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v35

    .line 270
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070172

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v36

    .line 271
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070173

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v37

    .line 272
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070174

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v38

    .line 273
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070175

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v39

    .line 274
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070176

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v40

    filled-new-array/range {v32 .. v40}, [Ljava/lang/Float;

    move-result-object v7

    const/4 v8, 0x3

    .line 275
    new-array v9, v8, [F

    fill-array-data v9, :array_a

    .line 276
    new-array v10, v8, [F

    fill-array-data v10, :array_b

    .line 277
    new-array v11, v8, [F

    fill-array-data v11, :array_c

    .line 278
    new-array v12, v8, [F

    fill-array-data v12, :array_d

    .line 279
    new-array v13, v8, [F

    fill-array-data v13, :array_e

    move/from16 p6, v1

    .line 280
    new-array v1, v8, [F

    fill-array-data v1, :array_f

    move-object/from16 v37, v1

    .line 281
    new-array v1, v8, [F

    fill-array-data v1, :array_10

    move-object/from16 v38, v1

    .line 282
    new-array v1, v8, [F

    fill-array-data v1, :array_11

    move-object/from16 v39, v1

    .line 283
    new-array v1, v8, [F

    fill-array-data v1, :array_12

    move-object/from16 v40, v1

    move-object/from16 v32, v9

    move-object/from16 v33, v10

    move-object/from16 v34, v11

    move-object/from16 v35, v12

    move-object/from16 v36, v13

    filled-new-array/range {v32 .. v40}, [[F

    move-result-object v1

    const/4 v10, 0x0

    .line 284
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 285
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const/4 v12, 0x1

    .line 286
    invoke-interface {v4, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 287
    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v9

    .line 288
    filled-new-array {v8, v9, v10}, [I

    move-result-object v37

    const/4 v8, 0x0

    :goto_5
    const/16 v9, 0x9

    if-ge v8, v9, :cond_9

    .line 289
    aget-object v9, v7, v8

    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    move-result v9

    .line 290
    new-instance v32, Landroid/graphics/LinearGradient;

    sub-float v36, v2, v9

    aget-object v38, v1, v8

    sget-object v39, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    const/16 v33, 0x0

    const/16 v35, 0x0

    move/from16 v34, v2

    invoke-direct/range {v32 .. v39}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v9, v32

    move/from16 v10, v36

    .line 291
    new-instance v11, Landroid/graphics/Paint;

    invoke-direct {v11}, Landroid/graphics/Paint;-><init>()V

    .line 292
    invoke-virtual {v11, v9}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 293
    new-instance v9, Landroid/graphics/RectF;

    int-to-float v12, v8

    mul-float/2addr v12, v6

    add-float v13, v12, v6

    invoke-direct {v9, v12, v10, v13, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 294
    invoke-virtual {v5, v9, v11}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/16 v18, 0x1

    add-int/lit8 v8, v8, 0x1

    goto :goto_5

    .line 295
    :cond_9
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 296
    new-instance v8, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v8, v1, v3}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 297
    sget-object v1, Ln7/a$b;->EXPRESSION_4:Ln7/a$b;

    invoke-virtual {v1}, Ln7/a$b;->a()I

    move-result v3

    .line 298
    new-instance v1, Ln7/a$a;

    .line 299
    invoke-static/range {p5 .. p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 300
    invoke-static/range {p6 .. p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/16 v11, 0x3a0

    move-object/from16 v2, p1

    .line 301
    invoke-direct/range {v1 .. v11}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    move-object/from16 v32, v1

    .line 302
    iget v1, v14, Lfc/c;->c:F

    float-to-int v2, v1

    .line 303
    sget-object v12, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 304
    invoke-static {v2, v2, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    .line 305
    new-instance v3, Landroid/graphics/Canvas;

    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 306
    new-instance v4, Landroid/graphics/Paint;

    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    .line 307
    iget-object v5, v14, Lfc/c;->b:Ljava/util/List;

    const/4 v10, 0x0

    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 308
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v33

    const/4 v8, 0x2

    .line 309
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 310
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v34

    const/4 v6, 0x3

    .line 311
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 312
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v35

    .line 313
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 314
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v36

    .line 315
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 316
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v37

    .line 317
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 318
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v38

    filled-new-array/range {v33 .. v38}, [I

    move-result-object v6

    const/4 v8, 0x6

    .line 319
    new-array v7, v8, [F

    fill-array-data v7, :array_13

    .line 320
    new-instance v8, Landroid/graphics/SweepGradient;

    div-float v9, v1, v22

    invoke-direct {v8, v9, v9, v6, v7}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 321
    new-instance v6, Landroid/graphics/Matrix;

    invoke-direct {v6}, Landroid/graphics/Matrix;-><init>()V

    const v7, -0x3dce3d71    # -44.44f

    .line 322
    invoke-virtual {v6, v7, v9, v9}, Landroid/graphics/Matrix;->preRotate(FFF)Z

    .line 323
    invoke-virtual {v8, v6}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 324
    invoke-virtual {v4, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 325
    new-instance v6, Landroid/graphics/RectF;

    iget v7, v14, Lfc/c;->e:F

    neg-float v7, v7

    iget v8, v14, Lfc/c;->d:F

    invoke-direct {v6, v7, v7, v8, v8}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 326
    invoke-virtual {v3, v6, v4}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/4 v10, 0x0

    .line 327
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 328
    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v4

    .line 329
    filled-new-array {v4, v10}, [I

    move-result-object v38

    const/4 v8, 0x2

    .line 330
    new-array v4, v8, [F

    fill-array-data v4, :array_14

    .line 331
    new-instance v33, Landroid/graphics/LinearGradient;

    sget-object v46, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    const/16 v36, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    move-object/from16 v39, v4

    move/from16 v37, v9

    move-object/from16 v40, v46

    invoke-direct/range {v33 .. v40}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v5, v33

    move/from16 v4, v37

    .line 332
    new-instance v6, Landroid/graphics/Paint;

    invoke-direct {v6}, Landroid/graphics/Paint;-><init>()V

    .line 333
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 334
    new-instance v5, Landroid/graphics/RectF;

    const/4 v8, 0x0

    invoke-direct {v5, v8, v8, v1, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 335
    invoke-virtual {v3, v5, v6}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 336
    iget-object v1, v14, Lfc/c;->a:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 337
    new-instance v7, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v7, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 338
    sget-object v1, Ln7/a$b;->EXPRESSION_5:Ln7/a$b;

    invoke-virtual {v1}, Ln7/a$b;->a()I

    move-result v3

    .line 339
    new-instance v1, Ln7/a$a;

    .line 340
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/16 v11, 0x3d0

    move-object/from16 v2, p1

    move-object/from16 v4, p2

    .line 341
    invoke-direct/range {v1 .. v11}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    move-object/from16 v33, v1

    .line 342
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f070069

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v1

    .line 343
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    float-to-int v3, v2

    .line 344
    invoke-static {v3, v3, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    .line 345
    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    const/4 v6, 0x3

    .line 346
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 347
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    const/4 v10, 0x0

    .line 348
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 349
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const/4 v9, 0x1

    .line 350
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    .line 351
    invoke-static {v10}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v9

    filled-new-array {v7, v8, v9}, [I

    move-result-object v44

    .line 352
    new-array v7, v6, [F

    fill-array-data v7, :array_15

    .line 353
    new-instance v39, Landroid/graphics/LinearGradient;

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v40, 0x0

    move/from16 v43, v2

    move-object/from16 v45, v7

    invoke-direct/range {v39 .. v46}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v6, v39

    .line 354
    new-instance v7, Landroid/graphics/Paint;

    invoke-direct {v7}, Landroid/graphics/Paint;-><init>()V

    .line 355
    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 356
    new-instance v6, Landroid/graphics/RectF;

    const/4 v8, 0x0

    invoke-direct {v6, v8, v8, v2, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 357
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 358
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x1f

    if-lt v6, v7, :cond_a

    .line 359
    new-instance v6, Landroid/graphics/Paint;

    invoke-direct {v6}, Landroid/graphics/Paint;-><init>()V

    const/4 v8, 0x3

    .line 360
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 361
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    .line 362
    invoke-static {v7}, Landroid/graphics/Color;->valueOf(I)Landroid/graphics/Color;

    move-result-object v7

    const-string v9, "valueOf(...)"

    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 363
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    .line 364
    invoke-static {v10}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v10

    .line 365
    invoke-static {v10}, Landroid/graphics/Color;->valueOf(I)Landroid/graphics/Color;

    move-result-object v10

    invoke-static {v10, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 366
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    .line 367
    invoke-static {v11}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    .line 368
    invoke-static {v8}, Landroid/graphics/Color;->valueOf(I)Landroid/graphics/Color;

    move-result-object v8

    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 369
    sget-object v11, Landroid/graphics/ColorSpace$Named;->SRGB:Landroid/graphics/ColorSpace$Named;

    invoke-static {v11}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    move-result-object v14

    const-string v13, "get(...)"

    invoke-static {v14, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 370
    invoke-virtual {v7}, Landroid/graphics/Color;->red()F

    move-result v13

    move/from16 v25, v1

    invoke-virtual {v7}, Landroid/graphics/Color;->green()F

    move-result v1

    invoke-virtual {v7}, Landroid/graphics/Color;->blue()F

    move-result v7

    move-object/from16 v34, v8

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v13, v1, v7, v8, v14}, Landroid/graphics/Color;->pack(FFFFLandroid/graphics/ColorSpace;)J

    move-result-wide v35

    .line 371
    invoke-virtual {v10}, Landroid/graphics/Color;->red()F

    move-result v1

    invoke-virtual {v10}, Landroid/graphics/Color;->green()F

    move-result v7

    invoke-virtual {v10}, Landroid/graphics/Color;->blue()F

    move-result v10

    invoke-static {v1, v7, v10, v8, v14}, Landroid/graphics/Color;->pack(FFFFLandroid/graphics/ColorSpace;)J

    move-result-wide v37

    .line 372
    invoke-virtual/range {v34 .. v34}, Landroid/graphics/Color;->red()F

    move-result v1

    invoke-virtual/range {v34 .. v34}, Landroid/graphics/Color;->green()F

    move-result v7

    invoke-virtual/range {v34 .. v34}, Landroid/graphics/Color;->blue()F

    move-result v10

    const/4 v13, 0x0

    invoke-static {v1, v7, v10, v13, v14}, Landroid/graphics/Color;->pack(FFFFLandroid/graphics/ColorSpace;)J

    move-result-wide v39

    const/4 v1, 0x3

    .line 373
    new-array v7, v1, [J

    const/16 v17, 0x0

    aput-wide v35, v7, v17

    const/16 v18, 0x1

    aput-wide v37, v7, v18

    const/16 v26, 0x2

    aput-wide v39, v7, v26

    .line 374
    new-array v10, v1, [F

    fill-array-data v10, :array_16

    .line 375
    new-instance v1, Landroid/graphics/RadialGradient;

    .line 376
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v13, 0x7f070165

    invoke-virtual {v1, v13}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v47

    .line 377
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v13, 0x7f070166

    invoke-virtual {v1, v13}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v48

    .line 378
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v13, 0x7f070164

    invoke-virtual {v1, v13}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v49

    .line 379
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v13, 0x7f07017a

    invoke-virtual {v1, v13}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v1

    sub-float v50, v25, v1

    .line 380
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v13, 0x7f07017b

    invoke-virtual {v1, v13}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v51

    .line 381
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v13, 0x7f070179

    invoke-virtual {v1, v13}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v52

    .line 382
    sget-object v1, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move-object/from16 v53, v7

    move-object/from16 v54, v10

    .line 383
    invoke-static/range {v47 .. v54}, LJ3/T;->a(FFFFFF[J[F)Landroid/graphics/RadialGradient;

    move-result-object v1

    .line 384
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    div-float v2, v2, v22

    .line 385
    invoke-virtual {v5, v2, v2, v2, v6}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 386
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    const/4 v10, 0x0

    .line 387
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 388
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    .line 389
    invoke-static {v6}, Landroid/graphics/Color;->valueOf(I)Landroid/graphics/Color;

    move-result-object v6

    .line 390
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 391
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    .line 392
    invoke-static {v7}, Landroid/graphics/Color;->valueOf(I)Landroid/graphics/Color;

    move-result-object v7

    const/4 v10, 0x3

    .line 393
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    .line 394
    invoke-static {v13}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v13

    .line 395
    invoke-static {v13}, Landroid/graphics/Color;->valueOf(I)Landroid/graphics/Color;

    move-result-object v13

    .line 396
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    .line 397
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v10

    .line 398
    invoke-static {v10}, Landroid/graphics/Color;->valueOf(I)Landroid/graphics/Color;

    move-result-object v10

    invoke-static {v10, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 399
    invoke-static {v11}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    move-result-object v9

    .line 400
    invoke-virtual {v6}, Landroid/graphics/Color;->red()F

    move-result v11

    invoke-virtual {v6}, Landroid/graphics/Color;->green()F

    move-result v14

    invoke-virtual {v6}, Landroid/graphics/Color;->blue()F

    move-result v6

    invoke-static {v11, v14, v6, v8, v9}, Landroid/graphics/Color;->pack(FFFFLandroid/graphics/ColorSpace;)J

    move-result-wide v34

    .line 401
    invoke-virtual {v7}, Landroid/graphics/Color;->red()F

    move-result v6

    invoke-virtual {v7}, Landroid/graphics/Color;->green()F

    move-result v11

    invoke-virtual {v7}, Landroid/graphics/Color;->blue()F

    move-result v7

    invoke-static {v6, v11, v7, v8, v9}, Landroid/graphics/Color;->pack(FFFFLandroid/graphics/ColorSpace;)J

    move-result-wide v6

    .line 402
    invoke-virtual {v13}, Landroid/graphics/Color;->red()F

    move-result v8

    invoke-virtual {v13}, Landroid/graphics/Color;->green()F

    move-result v11

    invoke-virtual {v13}, Landroid/graphics/Color;->blue()F

    move-result v13

    const/4 v14, 0x0

    invoke-static {v8, v11, v13, v14, v9}, Landroid/graphics/Color;->pack(FFFFLandroid/graphics/ColorSpace;)J

    move-result-wide v36

    .line 403
    invoke-virtual {v10}, Landroid/graphics/Color;->red()F

    move-result v8

    invoke-virtual {v10}, Landroid/graphics/Color;->green()F

    move-result v11

    invoke-virtual {v10}, Landroid/graphics/Color;->blue()F

    move-result v10

    invoke-static {v8, v11, v10, v14, v9}, Landroid/graphics/Color;->pack(FFFFLandroid/graphics/ColorSpace;)J

    move-result-wide v8

    const/4 v10, 0x4

    .line 404
    new-array v11, v10, [J

    const/16 v17, 0x0

    aput-wide v34, v11, v17

    const/16 v18, 0x1

    aput-wide v6, v11, v18

    const/16 v26, 0x2

    aput-wide v36, v11, v26

    const/16 v23, 0x3

    aput-wide v8, v11, v23

    .line 405
    new-array v6, v10, [F

    fill-array-data v6, :array_17

    .line 406
    new-instance v7, Landroid/graphics/RadialGradient;

    .line 407
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070168

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v38

    .line 408
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070169

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v39

    .line 409
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070167

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v40

    .line 410
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070189

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    sub-float v41, v25, v7

    .line 411
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f07018a

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v42

    .line 412
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070188

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v43

    move-object/from16 v45, v6

    move-object/from16 v44, v11

    .line 413
    invoke-static/range {v38 .. v45}, LJ3/T;->a(FFFFFF[J[F)Landroid/graphics/RadialGradient;

    move-result-object v6

    .line 414
    invoke-virtual {v1, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 415
    invoke-virtual {v5, v2, v2, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    goto/16 :goto_6

    :cond_a
    const/4 v6, 0x3

    .line 416
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 417
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    .line 418
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    move-result v6

    invoke-static {v1}, Landroid/graphics/Color;->green(I)I

    move-result v7

    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    move-result v8

    const/16 v9, 0xff

    invoke-static {v9, v6, v7, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v6

    .line 419
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    move-result v7

    invoke-static {v1}, Landroid/graphics/Color;->green(I)I

    move-result v8

    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    move-result v1

    const/4 v10, 0x0

    invoke-static {v10, v7, v8, v1}, Landroid/graphics/Color;->argb(IIII)I

    move-result v1

    .line 420
    filled-new-array {v6, v6, v1}, [I

    move-result-object v38

    .line 421
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 422
    new-instance v34, Landroid/graphics/RadialGradient;

    .line 423
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f07017d

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v35

    .line 424
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v36

    .line 425
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f07017c

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v37

    const/4 v8, 0x3

    .line 426
    new-array v7, v8, [F

    fill-array-data v7, :array_18

    .line 427
    sget-object v40, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move-object/from16 v39, v7

    .line 428
    invoke-direct/range {v34 .. v40}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v7, v34

    .line 429
    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    div-float v7, v2, v22

    .line 430
    invoke-virtual {v5, v7, v7, v7, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 431
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 432
    invoke-virtual {v1, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 433
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f07017f

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v6

    .line 434
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070180

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    .line 435
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const v9, 0x7f07017e

    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v8

    .line 436
    invoke-virtual {v5, v6, v7, v8, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    const/4 v10, 0x0

    .line 437
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 438
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    .line 439
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    move-result v6

    invoke-static {v1}, Landroid/graphics/Color;->green(I)I

    move-result v7

    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    move-result v8

    const/16 v9, 0xff

    invoke-static {v9, v6, v7, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v6

    .line 440
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    move-result v7

    invoke-static {v1}, Landroid/graphics/Color;->green(I)I

    move-result v8

    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    move-result v1

    invoke-static {v10, v7, v8, v1}, Landroid/graphics/Color;->argb(IIII)I

    move-result v1

    .line 441
    filled-new-array {v6, v6, v1}, [I

    move-result-object v43

    .line 442
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 443
    new-instance v39, Landroid/graphics/RadialGradient;

    .line 444
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070183

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    .line 445
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const v9, 0x7f070184

    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v41

    .line 446
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const v10, 0x7f070182

    invoke-virtual {v8, v10}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v42

    const/4 v8, 0x3

    .line 447
    new-array v11, v8, [F

    fill-array-data v11, :array_19

    move-object/from16 v44, v11

    move-object/from16 v45, v40

    move/from16 v40, v7

    .line 448
    invoke-direct/range {v39 .. v45}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v7, v39

    .line 449
    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 450
    new-instance v7, Landroid/graphics/RectF;

    .line 451
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const v11, 0x7f070181

    invoke-virtual {v8, v11}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v8

    .line 452
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    invoke-virtual {v11, v9}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v9

    .line 453
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    invoke-virtual {v11, v10}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v10

    add-float/2addr v10, v9

    const/4 v13, 0x0

    .line 454
    invoke-direct {v7, v13, v8, v2, v10}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 455
    invoke-virtual {v5, v7, v1}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 456
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 457
    invoke-virtual {v1, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 458
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v6, 0x7f070186

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    .line 459
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f070187

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v6

    .line 460
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f070185

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    .line 461
    invoke-virtual {v5, v2, v6, v7, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 462
    :goto_6
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 463
    new-instance v7, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v7, v1, v3}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 464
    sget-object v1, Ln7/a$b;->EXPRESSION_6:Ln7/a$b;

    invoke-virtual {v1}, Ln7/a$b;->a()I

    move-result v3

    .line 465
    new-instance v1, Ln7/a$a;

    .line 466
    invoke-static/range {p5 .. p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/16 v11, 0x3d0

    move-object/from16 v2, p1

    .line 467
    invoke-direct/range {v1 .. v11}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    move-object/from16 v34, v1

    .line 468
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f070069

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v1

    float-to-int v2, v1

    .line 469
    invoke-static {v2, v2, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    .line 470
    new-instance v3, Landroid/graphics/Canvas;

    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    const/4 v10, 0x0

    .line 471
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 472
    invoke-static {v5}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v5

    .line 473
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 474
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    const/4 v9, 0x1

    .line 475
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 476
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    const/4 v8, 0x3

    .line 477
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 478
    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    filled-new-array {v5, v6, v7, v8}, [I

    move-result-object v44

    const/4 v10, 0x4

    .line 479
    new-array v5, v10, [F

    fill-array-data v5, :array_1a

    const/16 v6, 0x6f

    .line 480
    invoke-static {v1, v1, v6}, Lcom/apple/android/music/utils/i1;->w(FFI)Landroid/util/Pair;

    move-result-object v6

    .line 481
    new-instance v39, Landroid/graphics/LinearGradient;

    .line 482
    iget-object v7, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v7, Landroid/util/Pair;

    iget-object v7, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    const-string v8, "first"

    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v40

    iget-object v7, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v7, Landroid/util/Pair;

    iget-object v7, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    const-string v9, "second"

    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v41

    iget-object v7, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v7, Landroid/util/Pair;

    iget-object v7, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v42

    iget-object v6, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v6, Landroid/util/Pair;

    iget-object v6, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v43

    move-object/from16 v45, v5

    .line 483
    invoke-direct/range {v39 .. v46}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v5, v39

    .line 484
    new-instance v6, Landroid/graphics/Paint;

    const/4 v7, 0x1

    invoke-direct {v6, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 485
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 486
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setDither(Z)V

    .line 487
    new-instance v5, Landroid/graphics/RectF;

    const/4 v13, 0x0

    invoke-direct {v5, v13, v13, v1, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 488
    invoke-virtual {v3, v5, v6}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 489
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 490
    new-instance v7, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v7, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 491
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f070069

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v1

    const v2, 0x7f080487

    .line 492
    invoke-virtual {v0, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    if-eqz v2, :cond_b

    .line 493
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v3

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v5

    .line 494
    invoke-static {v3, v5, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    .line 495
    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 496
    invoke-virtual {v5}, Landroid/graphics/Canvas;->getWidth()I

    move-result v6

    invoke-virtual {v5}, Landroid/graphics/Canvas;->getHeight()I

    move-result v10

    const/4 v11, 0x0

    invoke-virtual {v2, v11, v11, v6, v10}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 497
    invoke-virtual {v2, v5}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 498
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    .line 499
    invoke-static {v2, v5, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    .line 500
    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    const/4 v6, 0x0

    const/4 v13, 0x0

    .line 501
    invoke-virtual {v5, v3, v13, v13, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 502
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 503
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    .line 504
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    .line 505
    invoke-static {v10}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v10

    const/4 v11, 0x1

    .line 506
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    .line 507
    invoke-static {v13}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v11

    const/4 v13, 0x3

    .line 508
    invoke-interface {v4, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    .line 509
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v13

    filled-new-array {v6, v10, v11, v13}, [I

    move-result-object v44

    const/4 v10, 0x4

    .line 510
    new-array v6, v10, [F

    fill-array-data v6, :array_1b

    const/16 v10, 0x87

    .line 511
    invoke-static {v1, v1, v10}, Lcom/apple/android/music/utils/i1;->w(FFI)Landroid/util/Pair;

    move-result-object v10

    .line 512
    new-instance v39, Landroid/graphics/LinearGradient;

    .line 513
    iget-object v11, v10, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v11, Landroid/util/Pair;

    iget-object v11, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-static {v11, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v40

    .line 514
    iget-object v11, v10, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v11, Landroid/util/Pair;

    iget-object v11, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    invoke-static {v11, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v41

    .line 515
    iget-object v11, v10, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v11, Landroid/util/Pair;

    iget-object v11, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-static {v11, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v42

    .line 516
    iget-object v8, v10, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v8, Landroid/util/Pair;

    iget-object v8, v8, Landroid/util/Pair;->second:Ljava/lang/Object;

    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v43

    move-object/from16 v45, v6

    .line 517
    invoke-direct/range {v39 .. v46}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v6, v39

    .line 518
    new-instance v8, Landroid/graphics/Paint;

    const/4 v9, 0x1

    invoke-direct {v8, v9}, Landroid/graphics/Paint;-><init>(I)V

    .line 519
    invoke-virtual {v8, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 520
    new-instance v6, Landroid/graphics/PorterDuffXfermode;

    sget-object v10, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v6, v10}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v8, v6}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 521
    invoke-virtual {v8, v9}, Landroid/graphics/Paint;->setDither(Z)V

    .line 522
    new-instance v6, Landroid/graphics/RectF;

    const/4 v13, 0x0

    invoke-direct {v6, v13, v13, v1, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 523
    invoke-virtual {v5, v6, v8}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/4 v6, 0x0

    .line 524
    invoke-virtual {v8, v6}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 525
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 526
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    shr-int/lit8 v8, v6, 0x10

    const/16 v9, 0xff

    and-int/2addr v8, v9

    shr-int/lit8 v10, v6, 0x8

    and-int/2addr v10, v9

    and-int/2addr v6, v9

    const/4 v11, 0x0

    .line 527
    invoke-static {v11, v8, v10, v6}, Landroid/graphics/Color;->argb(IIII)I

    move-result v6

    .line 528
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 529
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    .line 530
    filled-new-array {v8, v6}, [I

    move-result-object v44

    const/4 v8, 0x2

    .line 531
    new-array v6, v8, [F

    fill-array-data v6, :array_1c

    .line 532
    new-instance v39, Landroid/graphics/LinearGradient;

    div-float v43, v1, v22

    const/16 v42, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    move-object/from16 v45, v6

    invoke-direct/range {v39 .. v46}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v6, v39

    move/from16 v8, v43

    .line 533
    new-instance v9, Landroid/graphics/Paint;

    invoke-direct {v9}, Landroid/graphics/Paint;-><init>()V

    .line 534
    invoke-virtual {v9, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 535
    new-instance v6, Landroid/graphics/RectF;

    const/4 v13, 0x0

    invoke-direct {v6, v13, v13, v1, v8}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 536
    invoke-virtual {v5, v6, v9}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 537
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    .line 538
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 539
    new-instance v3, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v3, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    :goto_7
    move-object v8, v3

    goto :goto_8

    .line 540
    :cond_b
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    const/4 v10, 0x0

    invoke-direct {v3, v10}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    goto :goto_7

    .line 541
    :goto_8
    sget-object v1, Ln7/a$b;->EXPRESSION_7:Ln7/a$b;

    invoke-virtual {v1}, Ln7/a$b;->a()I

    move-result v3

    .line 542
    new-instance v1, Ln7/a$a;

    .line 543
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/16 v11, 0x390

    move-object/from16 v2, p1

    .line 544
    invoke-direct/range {v1 .. v11}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    move-object/from16 v35, v1

    .line 545
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f070069

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v1

    float-to-int v2, v1

    .line 546
    invoke-static {v2, v2, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    .line 547
    new-instance v3, Landroid/graphics/Canvas;

    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    const/4 v6, 0x3

    .line 548
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 549
    invoke-static {v5}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v5

    shr-int/lit8 v6, v5, 0x18

    const/16 v9, 0xff

    and-int/2addr v6, v9

    shr-int/lit8 v7, v5, 0x10

    and-int/2addr v7, v9

    shr-int/lit8 v8, v5, 0x8

    and-int/2addr v8, v9

    and-int/2addr v5, v9

    mul-int/lit8 v6, v6, 0x5a

    .line 550
    invoke-static {v6, v7, v8, v5}, Landroid/graphics/Color;->argb(IIII)I

    move-result v5

    const/4 v10, 0x0

    .line 551
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 552
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    .line 553
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 554
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    const/4 v8, 0x2

    .line 555
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 556
    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const/4 v10, 0x3

    .line 557
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 558
    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v9

    filled-new-array {v6, v7, v8, v5, v9}, [I

    move-result-object v44

    const/4 v5, 0x5

    .line 559
    new-array v6, v5, [F

    fill-array-data v6, :array_1d

    .line 560
    new-instance v39, Landroid/graphics/LinearGradient;

    const/16 v42, 0x0

    const/16 v43, 0x0

    move/from16 v41, v1

    move/from16 v40, v1

    move-object/from16 v45, v6

    invoke-direct/range {v39 .. v46}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v5, v39

    .line 561
    new-instance v6, Landroid/graphics/Paint;

    invoke-direct {v6}, Landroid/graphics/Paint;-><init>()V

    .line 562
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 563
    new-instance v5, Landroid/graphics/RectF;

    const/4 v13, 0x0

    invoke-direct {v5, v13, v13, v1, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 564
    invoke-virtual {v3, v5, v6}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/4 v6, 0x3

    .line 565
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 566
    invoke-static {v5}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v5

    const/4 v10, 0x0

    .line 567
    filled-new-array {v5, v10}, [I

    move-result-object v44

    const/4 v8, 0x2

    .line 568
    new-array v5, v8, [F

    fill-array-data v5, :array_1e

    .line 569
    new-instance v39, Landroid/graphics/LinearGradient;

    const/16 v40, 0x0

    const/16 v41, 0x0

    move/from16 v43, v1

    move-object/from16 v45, v5

    invoke-direct/range {v39 .. v46}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object/from16 v5, v39

    .line 570
    new-instance v6, Landroid/graphics/Paint;

    invoke-direct {v6}, Landroid/graphics/Paint;-><init>()V

    .line 571
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 572
    new-instance v5, Landroid/graphics/RectF;

    const/4 v13, 0x0

    invoke-direct {v5, v13, v13, v1, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 573
    invoke-virtual {v3, v5, v6}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 574
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 575
    new-instance v6, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v6, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    const/4 v8, 0x3

    .line 576
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "color"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 577
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f070069

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    float-to-int v2, v2

    .line 578
    invoke-static {v2, v2, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    const/4 v10, 0x0

    .line 579
    invoke-virtual {v3, v10}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 580
    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 581
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    .line 582
    invoke-virtual {v5, v1}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 583
    new-instance v1, Landroid/graphics/Paint;

    const/4 v9, 0x1

    invoke-direct {v1, v9}, Landroid/graphics/Paint;-><init>(I)V

    .line 584
    sget-object v7, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    move/from16 v7, p5

    .line 585
    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 586
    new-instance v7, Landroid/graphics/PorterDuffXfermode;

    sget-object v8, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v7, v8}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    const/16 v16, 0x6

    .line 587
    div-int/lit8 v2, v2, 0x6

    int-to-float v2, v2

    .line 588
    invoke-virtual {v5, v2, v2, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    const/4 v8, 0x3

    int-to-float v7, v8

    mul-float/2addr v7, v2

    .line 589
    invoke-virtual {v5, v2, v7, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    const/4 v8, 0x5

    int-to-float v8, v8

    mul-float/2addr v8, v2

    .line 590
    invoke-virtual {v5, v2, v8, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 591
    invoke-virtual {v5, v7, v2, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 592
    invoke-virtual {v5, v7, v7, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 593
    invoke-virtual {v5, v7, v8, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 594
    invoke-virtual {v5, v8, v2, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 595
    invoke-virtual {v5, v8, v7, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 596
    invoke-virtual {v5, v8, v8, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    const/4 v11, 0x0

    .line 597
    invoke-virtual {v1, v11}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 598
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {v0, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 599
    new-instance v7, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v7, v0, v3}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 600
    sget-object v0, Ln7/a$b;->EXPRESSION_8:Ln7/a$b;

    invoke-virtual {v0}, Ln7/a$b;->a()I

    move-result v2

    .line 601
    new-instance v0, Ln7/a$a;

    const/4 v1, -0x1

    .line 602
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/16 v10, 0x390

    move-object v3, v4

    move-object v4, v1

    move-object/from16 v1, p1

    .line 603
    invoke-direct/range {v0 .. v10}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    move-object/from16 v36, v0

    filled-new-array/range {v28 .. v36}, [Ln7/a$a;

    move-result-object v0

    .line 604
    invoke-static {v0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    if-eqz p3, :cond_c

    .line 605
    invoke-interface/range {p3 .. p3}, LJ9/a;->v()Lcom/apple/android/music/model/CoverArtworkRecipe;

    move-result-object v1

    if-eqz v1, :cond_c

    invoke-virtual {v1}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getId()Ljava/lang/Integer;

    move-result-object v10

    goto :goto_9

    :cond_c
    move-object v10, v11

    :goto_9
    if-eqz v10, :cond_d

    if-eqz p7, :cond_d

    .line 606
    sget-object v1, Ln7/a$d;->GENERATED_ARTWORK:Ln7/a$d;

    move-object/from16 v12, p4

    if-ne v12, v1, :cond_d

    .line 607
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const/16 v18, 0x1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v15, v20

    invoke-virtual {v15, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v15

    :cond_d
    move-object/from16 v15, v20

    if-nez p7, :cond_e

    .line 608
    invoke-virtual {v15, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_e
    return-object v15

    :array_0
    .array-data 4
        0x0
        0x3ca3d70a    # 0.02f
        0x3da3d70a    # 0.08f
        0x3e0f5c29    # 0.14f
        0x3e9eb852    # 0.31f
        0x3eae147b    # 0.34f
        0x3ed1eb85    # 0.41f
        0x3edc28f6    # 0.43f
        0x3ef5c28f    # 0.48f
        0x3f07ae14    # 0.53f
        0x3f11eb85    # 0.57f
        0x3f1eb852    # 0.62f
        0x3f4f5c29    # 0.81f
        0x3f570a3d    # 0.84f
        0x3f68f5c3    # 0.91f
        0x3f6e147b    # 0.93f
        0x3f7ae148    # 0.98f
        0x3f800000    # 1.0f
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x3e800000    # 0.25f
        0x3f400000    # 0.75f
        0x3f800000    # 1.0f
    .end array-data

    :array_2
    .array-data 4
        0x3dcccccd    # 0.1f
        0x3f800000    # 1.0f
    .end array-data

    :array_3
    .array-data 4
        0x0
        0x3dcccccd    # 0.1f
        0x3f800000    # 1.0f
    .end array-data

    :array_4
    .array-data 4
        0x0
        0x3f666666    # 0.9f
        0x3f800000    # 1.0f
    .end array-data

    :array_5
    .array-data 4
        0x0
        0x3f666666    # 0.9f
        0x3f800000    # 1.0f
    .end array-data

    :array_6
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_7
    .array-data 4
        0x0
        0x3e23d70a    # 0.16f
        0x3e9eb852    # 0.31f
        0x3f000000    # 0.5f
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
    .end array-data

    :array_8
    .array-data 4
        0x0
        0x3e4ccccd    # 0.2f
        0x3f000000    # 0.5f
        0x3f30a3d7    # 0.69f
        0x3f570a3d    # 0.84f
        0x3f800000    # 1.0f
    .end array-data

    :array_9
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_a
    .array-data 4
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data

    :array_b
    .array-data 4
        0x0
        0x3efae148    # 0.49f
        0x3f7d70a4    # 0.99f
    .end array-data

    :array_c
    .array-data 4
        0x0
        0x3ee66666    # 0.45f
        0x3f800000    # 1.0f
    .end array-data

    :array_d
    .array-data 4
        0x0
        0x3efae148    # 0.49f
        0x3f7ae148    # 0.98f
    .end array-data

    :array_e
    .array-data 4
        0x0
        0x3f170a3d    # 0.59f
        0x3f7ae148    # 0.98f
    .end array-data

    :array_f
    .array-data 4
        0x0
        0x3f170a3d    # 0.59f
        0x3f7ae148    # 0.98f
    .end array-data

    :array_10
    .array-data 4
        0x0
        0x3f23d70a    # 0.64f
        0x3f7ae148    # 0.98f
    .end array-data

    :array_11
    .array-data 4
        0x0
        0x3f170a3d    # 0.59f
        0x3f7ae148    # 0.98f
    .end array-data

    :array_12
    .array-data 4
        0x0
        0x3f170a3d    # 0.59f
        0x3f7ae148    # 0.98f
    .end array-data

    :array_13
    .array-data 4
        0x0
        0x3e7ae148    # 0.245f
        0x3eff559b    # 0.4987f
        0x3eff6fd2    # 0.4989f
        0x3f3ff972    # 0.7499f
        0x3f7fff58    # 0.99999f
    .end array-data

    :array_14
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_15
    .array-data 4
        0x0
        0x3f333333    # 0.7f
        0x3f800000    # 1.0f
    .end array-data

    :array_16
    .array-data 4
        0x0
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
    .end array-data

    :array_17
    .array-data 4
        0x0
        0x3ee66666    # 0.45f
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
    .end array-data

    :array_18
    .array-data 4
        0x0
        0x3f400000    # 0.75f
        0x3f800000    # 1.0f
    .end array-data

    :array_19
    .array-data 4
        0x0
        0x3eb33333    # 0.35f
        0x3f800000    # 1.0f
    .end array-data

    :array_1a
    .array-data 4
        0x0
        0x3e428f5c    # 0.19f
        0x3f30a3d7    # 0.69f
        0x3f800000    # 1.0f
    .end array-data

    :array_1b
    .array-data 4
        0x0
        0x3e19999a    # 0.15f
        0x3ec7ae14    # 0.39f
        0x3f800000    # 1.0f
    .end array-data

    :array_1c
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_1d
    .array-data 4
        0x0
        0x3e4ccccd    # 0.2f
        0x3f000000    # 0.5f
        0x3f400000    # 0.75f
        0x3f800000    # 1.0f
    .end array-data

    :array_1e
    .array-data 4
        0x3d23d70a    # 0.04f
        0x3f000000    # 0.5f
    .end array-data
.end method
