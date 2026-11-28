.class public final Lׅ/hl0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public final B:F

.field public final C:Z

.field public final D:I

.field public final E:I

.field public final F:I

.field public final G:F

.field public final H:I

.field public final I:I

.field public final J:I

.field public final K:I

.field public final L:I

.field public final M:I

.field public final N:I

.field public final O:F

.field public final P:I

.field public final Q:I

.field public final R:I

.field public final S:I

.field public final T:I

.field public final U:I

.field public final V:F

.field public final W:F

.field public final X:I

.field public final Y:F

.field public final Z:F

.field public final a:I

.field public final a0:F

.field public final b:I

.field public final b0:F

.field public final c:F

.field public final c0:F

.field public final d:I

.field public final d0:F

.field public final e:I

.field public final e0:F

.field public final f:I

.field public final f0:F

.field public final g:F

.field public final g0:F

.field public final h:F

.field public final h0:F

.field public final i:Z

.field public j:I

.field public final k:I

.field public final l:I

.field public final m:I

.field public final n:I

.field public final o:Z

.field public final p:F

.field public final q:I

.field public final r:I

.field public final s:I

.field public final t:I

.field public final u:Z

.field public final v:I

.field public final w:I

.field public final x:F

.field public final y:F

.field public final z:I

.field public final А:I

.field public final В:F

.field public final К:I

.field public final Н:I

.field public final О:F

.field public final Р:I

.field public final С:F

.field public final Х:I

.field public final о:Z

.field public final р:I

.field public final с:I

.field public final у:I

.field public final х:I


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/auris/widget/app/BasePowerWidgetApplication;->P:I

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Lcom/auris/widget/app/BasePowerWidgetApplication;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    const-class v0, Lcom/auris/widget/app/BasePowerWidgetApplication;

    .line 15
    .line 16
    invoke-static {p1, v0}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/auris/widget/app/BasePowerWidgetApplication;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    check-cast v0, Lcom/auris/widget/app/BasePowerWidgetApplication;

    .line 24
    .line 25
    :goto_0
    check-cast v0, Lcom/auris/app/base/BaseApplication;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auris/app/base/BaseApplication;->d:Lׅ/wv1;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget v2, v1, Landroid/util/DisplayMetrics;->density:F

    .line 38
    .line 39
    iput v2, p0, Lׅ/hl0;->В:F

    .line 40
    .line 41
    sget-object v2, Lׅ/wa1;->T:[I

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    const/4 v4, -0x1

    .line 45
    if-eq p2, v4, :cond_1

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    invoke-virtual {p1, v5, v2, v3, p2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-virtual {p1, v2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :goto_1
    sget-object p2, Lׅ/dc0;->B:Lׅ/dc0;

    .line 58
    .line 59
    const/4 v2, 0x1

    .line 60
    const/high16 v5, 0x3f800000    # 1.0f

    .line 61
    .line 62
    invoke-virtual {p1, v3, v2, v2, v5}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    iput v6, p0, Lׅ/hl0;->B:F

    .line 67
    .line 68
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    iput v6, p0, Lׅ/hl0;->А:I

    .line 73
    .line 74
    const/16 v6, 0x20

    .line 75
    .line 76
    invoke-virtual {p1, v6, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    iput v6, p0, Lׅ/hl0;->A:I

    .line 81
    .line 82
    const/16 v6, 0x30

    .line 83
    .line 84
    invoke-virtual {p1, v6, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    iput v6, p0, Lׅ/hl0;->х:I

    .line 89
    .line 90
    const/16 v6, 0x22

    .line 91
    .line 92
    invoke-virtual {p1, v6, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    iput v6, p0, Lׅ/hl0;->Х:I

    .line 97
    .line 98
    const/16 v6, 0x21

    .line 99
    .line 100
    const/4 v7, 0x2

    .line 101
    invoke-virtual {p1, v6, v7}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    iput v6, p0, Lׅ/hl0;->X:I

    .line 106
    .line 107
    const/16 v6, 0x23

    .line 108
    .line 109
    invoke-virtual {p2, p1, v6}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    iput v6, p0, Lׅ/hl0;->у:I

    .line 114
    .line 115
    const/16 v6, 0x24

    .line 116
    .line 117
    invoke-virtual {p2, p1, v6}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    iput v6, p0, Lׅ/hl0;->К:I

    .line 122
    .line 123
    const/16 v6, 0x25

    .line 124
    .line 125
    invoke-virtual {p2, p1, v6}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    iput v6, p0, Lׅ/hl0;->K:I

    .line 130
    .line 131
    const/16 v6, 0x26

    .line 132
    .line 133
    invoke-virtual {p2, p1, v6}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    iput p2, p0, Lׅ/hl0;->Н:I

    .line 138
    .line 139
    const/16 p2, 0x1c

    .line 140
    .line 141
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    iput p2, p0, Lׅ/hl0;->H:I

    .line 146
    .line 147
    const/16 p2, 0x1d

    .line 148
    .line 149
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    iput p2, p0, Lׅ/hl0;->Р:I

    .line 154
    .line 155
    const/16 p2, 0x1e

    .line 156
    .line 157
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 158
    .line 159
    .line 160
    move-result p2

    .line 161
    iput p2, p0, Lׅ/hl0;->P:I

    .line 162
    .line 163
    const/16 p2, 0x1f

    .line 164
    .line 165
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    iput p2, p0, Lׅ/hl0;->р:I

    .line 170
    .line 171
    const/16 p2, 0x3c

    .line 172
    .line 173
    const/high16 v6, 0x40a00000    # 5.0f

    .line 174
    .line 175
    invoke-virtual {v0, p1, p2, v6}, Lׅ/y02;->А(Landroid/content/res/TypedArray;IF)F

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    iput p2, p0, Lׅ/hl0;->p:F

    .line 180
    .line 181
    const/16 p2, 0x2b

    .line 182
    .line 183
    const/high16 v6, -0x3ee00000    # -10.0f

    .line 184
    .line 185
    invoke-virtual {v0, p1, p2, v6}, Lׅ/y02;->А(Landroid/content/res/TypedArray;IF)F

    .line 186
    .line 187
    .line 188
    move-result p2

    .line 189
    iput p2, p0, Lׅ/hl0;->О:F

    .line 190
    .line 191
    const/16 p2, 0x2c

    .line 192
    .line 193
    const/high16 v6, 0x40b00000    # 5.5f

    .line 194
    .line 195
    invoke-virtual {v0, p1, p2, v6}, Lׅ/y02;->А(Landroid/content/res/TypedArray;IF)F

    .line 196
    .line 197
    .line 198
    move-result p2

    .line 199
    iput p2, p0, Lׅ/hl0;->O:F

    .line 200
    .line 201
    const/16 p2, 0x3e

    .line 202
    .line 203
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 204
    .line 205
    .line 206
    move-result p2

    .line 207
    iput-boolean p2, p0, Lׅ/hl0;->о:Z

    .line 208
    .line 209
    const/16 p2, 0x3f

    .line 210
    .line 211
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 212
    .line 213
    .line 214
    move-result p2

    .line 215
    iput-boolean p2, p0, Lׅ/hl0;->o:Z

    .line 216
    .line 217
    const/16 p2, 0x40

    .line 218
    .line 219
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 220
    .line 221
    .line 222
    move-result p2

    .line 223
    iput-boolean p2, p0, Lׅ/hl0;->C:Z

    .line 224
    .line 225
    const/16 p2, 0x2d

    .line 226
    .line 227
    const/high16 v6, 0x3f400000    # 0.75f

    .line 228
    .line 229
    invoke-virtual {v0, p1, p2, v6}, Lׅ/y02;->А(Landroid/content/res/TypedArray;IF)F

    .line 230
    .line 231
    .line 232
    move-result p2

    .line 233
    iput p2, p0, Lׅ/hl0;->С:F

    .line 234
    .line 235
    const/16 p2, 0x2e

    .line 236
    .line 237
    const/high16 v6, 0x3f000000    # 0.5f

    .line 238
    .line 239
    invoke-virtual {v0, p1, p2, v6}, Lׅ/y02;->А(Landroid/content/res/TypedArray;IF)F

    .line 240
    .line 241
    .line 242
    move-result p2

    .line 243
    iput p2, p0, Lׅ/hl0;->c:F

    .line 244
    .line 245
    const/16 p2, 0x1b

    .line 246
    .line 247
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 248
    .line 249
    .line 250
    move-result p2

    .line 251
    iput-boolean p2, p0, Lׅ/hl0;->i:Z

    .line 252
    .line 253
    const/16 p2, 0x64

    .line 254
    .line 255
    invoke-virtual {p1, v7, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    iput v0, p0, Lׅ/hl0;->с:I

    .line 260
    .line 261
    const/4 v0, 0x4

    .line 262
    const/16 v6, 0xc8

    .line 263
    .line 264
    invoke-virtual {p1, v0, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    iput v0, p0, Lׅ/hl0;->f:I

    .line 269
    .line 270
    const/4 v0, 0x3

    .line 271
    invoke-virtual {p1, v0, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    iput v0, p0, Lׅ/hl0;->a:I

    .line 276
    .line 277
    const/16 v0, 0x31

    .line 278
    .line 279
    const/16 v6, 0xb4

    .line 280
    .line 281
    invoke-virtual {p1, v0, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    iput v0, p0, Lׅ/hl0;->b:I

    .line 286
    .line 287
    const/16 v0, 0x32

    .line 288
    .line 289
    invoke-virtual {p1, v0, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    iput v0, p0, Lׅ/hl0;->d:I

    .line 294
    .line 295
    const/16 v0, 0x33

    .line 296
    .line 297
    invoke-virtual {p1, v0, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 298
    .line 299
    .line 300
    move-result v0

    .line 301
    iput v0, p0, Lׅ/hl0;->e:I

    .line 302
    .line 303
    const/4 v0, 0x5

    .line 304
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    iput v0, p0, Lׅ/hl0;->k:I

    .line 309
    .line 310
    const/16 v0, 0x34

    .line 311
    .line 312
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    iput v0, p0, Lׅ/hl0;->v:I

    .line 317
    .line 318
    const/16 v0, 0x35

    .line 319
    .line 320
    const v6, 0x3fa66666    # 1.3f

    .line 321
    .line 322
    .line 323
    invoke-virtual {p1, v0, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 324
    .line 325
    .line 326
    move-result v0

    .line 327
    iget v6, v1, Landroid/util/DisplayMetrics;->scaledDensity:F

    .line 328
    .line 329
    iget v7, v1, Landroid/util/DisplayMetrics;->density:F

    .line 330
    .line 331
    div-float/2addr v6, v7

    .line 332
    cmpg-float v0, v6, v0

    .line 333
    .line 334
    if-gtz v0, :cond_2

    .line 335
    .line 336
    goto :goto_2

    .line 337
    :cond_2
    const/4 v2, 0x0

    .line 338
    :goto_2
    iput-boolean v2, p0, Lׅ/hl0;->u:Z

    .line 339
    .line 340
    const/4 v0, 0x6

    .line 341
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    iget v2, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 346
    .line 347
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    iput v0, p0, Lׅ/hl0;->l:I

    .line 352
    .line 353
    const/16 v0, 0x36

    .line 354
    .line 355
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 360
    .line 361
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    iput v0, p0, Lׅ/hl0;->w:I

    .line 366
    .line 367
    const/4 v0, 0x7

    .line 368
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    iput v0, p0, Lׅ/hl0;->m:I

    .line 373
    .line 374
    const/16 v0, 0x2f

    .line 375
    .line 376
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 377
    .line 378
    .line 379
    move-result v0

    .line 380
    iput v0, p0, Lׅ/hl0;->n:I

    .line 381
    .line 382
    const/16 v0, 0x8

    .line 383
    .line 384
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 385
    .line 386
    .line 387
    move-result v0

    .line 388
    iput v0, p0, Lׅ/hl0;->I:I

    .line 389
    .line 390
    const/16 v0, 0x3a

    .line 391
    .line 392
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    iput v0, p0, Lׅ/hl0;->J:I

    .line 397
    .line 398
    const/16 v0, 0x9

    .line 399
    .line 400
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    iput v0, p0, Lׅ/hl0;->s:I

    .line 405
    .line 406
    const/16 v0, 0x37

    .line 407
    .line 408
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 409
    .line 410
    .line 411
    move-result v0

    .line 412
    iput v0, p0, Lׅ/hl0;->t:I

    .line 413
    .line 414
    const/16 v0, 0xa

    .line 415
    .line 416
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    iput v0, p0, Lׅ/hl0;->q:I

    .line 421
    .line 422
    const/16 v0, 0x38

    .line 423
    .line 424
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 425
    .line 426
    .line 427
    move-result v0

    .line 428
    iput v0, p0, Lׅ/hl0;->z:I

    .line 429
    .line 430
    const/16 v0, 0xb

    .line 431
    .line 432
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 433
    .line 434
    .line 435
    move-result v0

    .line 436
    iput v0, p0, Lׅ/hl0;->r:I

    .line 437
    .line 438
    const/16 v0, 0x42

    .line 439
    .line 440
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 441
    .line 442
    .line 443
    move-result v0

    .line 444
    iput v0, p0, Lׅ/hl0;->D:I

    .line 445
    .line 446
    const/16 v0, 0x47

    .line 447
    .line 448
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 449
    .line 450
    .line 451
    move-result v0

    .line 452
    iput v0, p0, Lׅ/hl0;->E:I

    .line 453
    .line 454
    const/16 v0, 0xc

    .line 455
    .line 456
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    iput v0, p0, Lׅ/hl0;->L:I

    .line 461
    .line 462
    const/16 v0, 0xd

    .line 463
    .line 464
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 465
    .line 466
    .line 467
    const/16 v0, 0x44

    .line 468
    .line 469
    invoke-virtual {p1, v0, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    iput v0, p0, Lׅ/hl0;->g:F

    .line 474
    .line 475
    const/16 v0, 0x43

    .line 476
    .line 477
    invoke-virtual {p1, v0, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    iput v0, p0, Lׅ/hl0;->h:F

    .line 482
    .line 483
    const/16 v0, 0x39

    .line 484
    .line 485
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 486
    .line 487
    .line 488
    move-result p2

    .line 489
    iput p2, p0, Lׅ/hl0;->F:I

    .line 490
    .line 491
    const/16 p2, 0x3b

    .line 492
    .line 493
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 494
    .line 495
    .line 496
    move-result p2

    .line 497
    int-to-float p2, p2

    .line 498
    iput p2, p0, Lׅ/hl0;->G:F

    .line 499
    .line 500
    const/16 p2, 0xe

    .line 501
    .line 502
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 503
    .line 504
    .line 505
    move-result p2

    .line 506
    iput p2, p0, Lׅ/hl0;->M:I

    .line 507
    .line 508
    const/16 p2, 0xf

    .line 509
    .line 510
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 511
    .line 512
    .line 513
    move-result p2

    .line 514
    iput p2, p0, Lׅ/hl0;->N:I

    .line 515
    .line 516
    const/16 p2, 0x29

    .line 517
    .line 518
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 519
    .line 520
    .line 521
    move-result p2

    .line 522
    iput p2, p0, Lׅ/hl0;->S:I

    .line 523
    .line 524
    const/16 p2, 0x2a

    .line 525
    .line 526
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 527
    .line 528
    .line 529
    move-result p2

    .line 530
    iput p2, p0, Lׅ/hl0;->T:I

    .line 531
    .line 532
    const/16 p2, 0x27

    .line 533
    .line 534
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 535
    .line 536
    .line 537
    move-result p2

    .line 538
    iput p2, p0, Lׅ/hl0;->Q:I

    .line 539
    .line 540
    const/16 p2, 0x28

    .line 541
    .line 542
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 543
    .line 544
    .line 545
    move-result p2

    .line 546
    iput p2, p0, Lׅ/hl0;->R:I

    .line 547
    .line 548
    const/16 p2, 0x10

    .line 549
    .line 550
    invoke-virtual {p1, p2, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 551
    .line 552
    .line 553
    move-result p2

    .line 554
    iput p2, p0, Lׅ/hl0;->U:I

    .line 555
    .line 556
    const/16 p2, 0x11

    .line 557
    .line 558
    const/16 v0, 0xfa

    .line 559
    .line 560
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 561
    .line 562
    .line 563
    move-result p2

    .line 564
    int-to-float p2, p2

    .line 565
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 566
    .line 567
    div-float/2addr p2, v1

    .line 568
    iput p2, p0, Lׅ/hl0;->V:F

    .line 569
    .line 570
    const/16 p2, 0x12

    .line 571
    .line 572
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 573
    .line 574
    .line 575
    move-result p2

    .line 576
    int-to-float p2, p2

    .line 577
    div-float/2addr p2, v1

    .line 578
    iput p2, p0, Lׅ/hl0;->W:F

    .line 579
    .line 580
    const/16 p2, 0x13

    .line 581
    .line 582
    const/16 v2, 0x1f4

    .line 583
    .line 584
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 585
    .line 586
    .line 587
    move-result p2

    .line 588
    int-to-float p2, p2

    .line 589
    div-float/2addr p2, v1

    .line 590
    iput p2, p0, Lׅ/hl0;->Y:F

    .line 591
    .line 592
    const/16 p2, 0x16

    .line 593
    .line 594
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 595
    .line 596
    .line 597
    move-result p2

    .line 598
    int-to-float p2, p2

    .line 599
    div-float/2addr p2, v1

    .line 600
    iput p2, p0, Lׅ/hl0;->b0:F

    .line 601
    .line 602
    const/16 p2, 0x17

    .line 603
    .line 604
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 605
    .line 606
    .line 607
    move-result p2

    .line 608
    int-to-float p2, p2

    .line 609
    div-float/2addr p2, v1

    .line 610
    iput p2, p0, Lׅ/hl0;->c0:F

    .line 611
    .line 612
    const/16 p2, 0x18

    .line 613
    .line 614
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 615
    .line 616
    .line 617
    move-result p2

    .line 618
    int-to-float p2, p2

    .line 619
    div-float/2addr p2, v1

    .line 620
    iput p2, p0, Lׅ/hl0;->d0:F

    .line 621
    .line 622
    const/16 p2, 0x19

    .line 623
    .line 624
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 625
    .line 626
    .line 627
    move-result p2

    .line 628
    int-to-float p2, p2

    .line 629
    div-float/2addr p2, v1

    .line 630
    iput p2, p0, Lׅ/hl0;->e0:F

    .line 631
    .line 632
    const/16 p2, 0x1a

    .line 633
    .line 634
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 635
    .line 636
    .line 637
    move-result p2

    .line 638
    int-to-float p2, p2

    .line 639
    div-float/2addr p2, v1

    .line 640
    iput p2, p0, Lׅ/hl0;->f0:F

    .line 641
    .line 642
    const/16 p2, 0x3d

    .line 643
    .line 644
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 645
    .line 646
    .line 647
    move-result p2

    .line 648
    int-to-float p2, p2

    .line 649
    div-float/2addr p2, v1

    .line 650
    iput p2, p0, Lׅ/hl0;->g0:F

    .line 651
    .line 652
    const/16 p2, 0x45

    .line 653
    .line 654
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 655
    .line 656
    .line 657
    move-result p2

    .line 658
    int-to-float p2, p2

    .line 659
    div-float/2addr p2, v1

    .line 660
    iput p2, p0, Lׅ/hl0;->h0:F

    .line 661
    .line 662
    const/16 p2, 0x14

    .line 663
    .line 664
    const/16 v0, 0x226

    .line 665
    .line 666
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 667
    .line 668
    .line 669
    move-result p2

    .line 670
    int-to-float p2, p2

    .line 671
    div-float/2addr p2, v1

    .line 672
    iput p2, p0, Lׅ/hl0;->Z:F

    .line 673
    .line 674
    const/16 p2, 0x15

    .line 675
    .line 676
    const/16 v0, 0x28a

    .line 677
    .line 678
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 679
    .line 680
    .line 681
    move-result p2

    .line 682
    int-to-float p2, p2

    .line 683
    div-float/2addr p2, v1

    .line 684
    iput p2, p0, Lׅ/hl0;->a0:F

    .line 685
    .line 686
    const/16 p2, 0x41

    .line 687
    .line 688
    const/high16 v0, 0x3fe00000    # 1.75f

    .line 689
    .line 690
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 691
    .line 692
    .line 693
    move-result p2

    .line 694
    iput p2, p0, Lׅ/hl0;->x:F

    .line 695
    .line 696
    const/16 p2, 0x46

    .line 697
    .line 698
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 699
    .line 700
    .line 701
    move-result p2

    .line 702
    int-to-float p2, p2

    .line 703
    iput p2, p0, Lׅ/hl0;->y:F

    .line 704
    .line 705
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 706
    .line 707
    .line 708
    return-void
.end method
