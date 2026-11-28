.class public final Lׅ/nk0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public final B:F

.field public final C:I

.field public final D:I

.field public final E:I

.field public final F:I

.field public final G:I

.field public final H:I

.field public final I:I

.field public final J:I

.field public final K:I

.field public final L:Z

.field public final M:I

.field public final N:I

.field public final O:I

.field public final P:I

.field public final Q:I

.field public final R:I

.field public final S:I

.field public final T:I

.field public final U:F

.field public final V:I

.field public final W:I

.field public final X:I

.field public final Y:I

.field public final Z:I

.field public final a:F

.field public final a0:I

.field public final b:F

.field public final b0:I

.field public final c:I

.field public final c0:I

.field public final d:F

.field public final d0:I

.field public final e:Z

.field public final e0:I

.field public final f:Z

.field public final f0:I

.field public final g:Z

.field public final g0:F

.field public final h:F

.field public final h0:F

.field public final i:F

.field public final i0:F

.field public final j:I

.field public final j0:F

.field public final k:I

.field public final k0:F

.field public final l:I

.field public final l0:F

.field public final m:I

.field public final m0:F

.field public final n:I

.field public final n0:F

.field public final o:F

.field public final o0:F

.field public final p:Z

.field public final p0:F

.field public final q:I

.field public final q0:F

.field public final r:F

.field public final r0:F

.field public final s:F

.field public final t:Z

.field public u:I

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

.field public С:Lׅ/ep0;

.field public final Х:I

.field public final о:I

.field public final р:I

.field public final с:I

.field public final у:I

.field public final х:I


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->P:I

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    const-class v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 15
    .line 16
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    check-cast v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 24
    .line 25
    :goto_0
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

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
    iput v2, p0, Lׅ/nk0;->В:F

    .line 40
    .line 41
    sget-object v2, Lׅ/m91;->V:[I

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
    sget-object p2, Lׅ/ra0;->B:Lׅ/ra0;

    .line 58
    .line 59
    const/16 v2, 0x49

    .line 60
    .line 61
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    iput-boolean v2, p0, Lׅ/nk0;->p:Z

    .line 66
    .line 67
    const/16 v2, 0x4a

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    const/4 v6, 0x0

    .line 74
    const/high16 v7, 0x3f800000    # 1.0f

    .line 75
    .line 76
    const/4 v8, 0x1

    .line 77
    if-nez v5, :cond_2

    .line 78
    .line 79
    const/high16 v2, 0x3f800000    # 1.0f

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    invoke-virtual {p1, v2, v8, v8, v7}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    invoke-static {v2, v6, v7}, Lkotlin/text/CharsKt;->B(FFF)F

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    :goto_2
    iput v2, p0, Lׅ/nk0;->О:F

    .line 91
    .line 92
    const/16 v2, 0x4b

    .line 93
    .line 94
    invoke-virtual {p2, p1, v2}, Lׅ/ra0;->H(Landroid/content/res/TypedArray;I)I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    iput v5, p0, Lׅ/nk0;->O:I

    .line 99
    .line 100
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    const/4 v9, 0x5

    .line 105
    if-eqz v5, :cond_3

    .line 106
    .line 107
    if-eq v5, v9, :cond_3

    .line 108
    .line 109
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    goto :goto_3

    .line 114
    :cond_3
    const/4 v2, 0x0

    .line 115
    :goto_3
    iput v2, p0, Lׅ/nk0;->о:I

    .line 116
    .line 117
    const/16 v2, 0x4c

    .line 118
    .line 119
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-nez v5, :cond_4

    .line 124
    .line 125
    const/high16 v2, 0x3f800000    # 1.0f

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_4
    invoke-virtual {p1, v2, v8, v8, v7}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    invoke-static {v2, v6, v7}, Lkotlin/text/CharsKt;->B(FFF)F

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    :goto_4
    iput v2, p0, Lׅ/nk0;->o:F

    .line 137
    .line 138
    const/16 v2, 0x4d

    .line 139
    .line 140
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    iput v2, p0, Lׅ/nk0;->C:I

    .line 145
    .line 146
    invoke-virtual {p1, v3, v8, v8, v7}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    iput v2, p0, Lׅ/nk0;->B:F

    .line 151
    .line 152
    invoke-virtual {p1, v8, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    iput v2, p0, Lׅ/nk0;->А:I

    .line 157
    .line 158
    const/16 v2, 0x20

    .line 159
    .line 160
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    iput v2, p0, Lׅ/nk0;->A:I

    .line 165
    .line 166
    const/16 v2, 0x30

    .line 167
    .line 168
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    iput v2, p0, Lׅ/nk0;->х:I

    .line 173
    .line 174
    const/16 v2, 0x22

    .line 175
    .line 176
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    iput v2, p0, Lׅ/nk0;->Х:I

    .line 181
    .line 182
    const/16 v2, 0x21

    .line 183
    .line 184
    const/4 v5, 0x2

    .line 185
    invoke-virtual {p1, v2, v5}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    iput v2, p0, Lׅ/nk0;->X:I

    .line 190
    .line 191
    const/16 v2, 0x23

    .line 192
    .line 193
    invoke-virtual {p2, p1, v2}, Lׅ/ra0;->H(Landroid/content/res/TypedArray;I)I

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    iput v2, p0, Lׅ/nk0;->у:I

    .line 198
    .line 199
    const/16 v2, 0x24

    .line 200
    .line 201
    invoke-virtual {p2, p1, v2}, Lׅ/ra0;->H(Landroid/content/res/TypedArray;I)I

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    iput v2, p0, Lׅ/nk0;->К:I

    .line 206
    .line 207
    const/16 v2, 0x25

    .line 208
    .line 209
    invoke-virtual {p2, p1, v2}, Lׅ/ra0;->H(Landroid/content/res/TypedArray;I)I

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    iput v2, p0, Lׅ/nk0;->K:I

    .line 214
    .line 215
    const/16 v2, 0x26

    .line 216
    .line 217
    invoke-virtual {p2, p1, v2}, Lׅ/ra0;->H(Landroid/content/res/TypedArray;I)I

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    iput v6, p0, Lׅ/nk0;->Н:I

    .line 222
    .line 223
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    if-eqz v6, :cond_5

    .line 228
    .line 229
    if-eq v6, v9, :cond_5

    .line 230
    .line 231
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    goto :goto_5

    .line 236
    :cond_5
    const/4 v2, 0x0

    .line 237
    :goto_5
    iput v2, p0, Lׅ/nk0;->H:I

    .line 238
    .line 239
    const/16 v2, 0x1c

    .line 240
    .line 241
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    iput v2, p0, Lׅ/nk0;->Р:I

    .line 246
    .line 247
    const/16 v2, 0x1d

    .line 248
    .line 249
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 250
    .line 251
    .line 252
    move-result v2

    .line 253
    iput v2, p0, Lׅ/nk0;->P:I

    .line 254
    .line 255
    const/16 v2, 0x1e

    .line 256
    .line 257
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    iput v2, p0, Lׅ/nk0;->р:I

    .line 262
    .line 263
    const/16 v2, 0x1f

    .line 264
    .line 265
    invoke-virtual {p2, p1, v2}, Lׅ/ra0;->H(Landroid/content/res/TypedArray;I)I

    .line 266
    .line 267
    .line 268
    move-result p2

    .line 269
    iput p2, p0, Lׅ/nk0;->c:I

    .line 270
    .line 271
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 272
    .line 273
    .line 274
    move-result p2

    .line 275
    if-eqz p2, :cond_6

    .line 276
    .line 277
    if-eq p2, v9, :cond_6

    .line 278
    .line 279
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 280
    .line 281
    .line 282
    move-result p2

    .line 283
    goto :goto_6

    .line 284
    :cond_6
    const/4 p2, 0x0

    .line 285
    :goto_6
    iput p2, p0, Lׅ/nk0;->с:I

    .line 286
    .line 287
    const/16 p2, 0x3c

    .line 288
    .line 289
    const/high16 v2, 0x40a00000    # 5.0f

    .line 290
    .line 291
    invoke-virtual {v0, p1, p2, v2}, Lׅ/v02;->А(Landroid/content/res/TypedArray;IF)F

    .line 292
    .line 293
    .line 294
    move-result p2

    .line 295
    iput p2, p0, Lׅ/nk0;->a:F

    .line 296
    .line 297
    const/16 p2, 0x2b

    .line 298
    .line 299
    const/high16 v2, -0x3ee00000    # -10.0f

    .line 300
    .line 301
    invoke-virtual {v0, p1, p2, v2}, Lׅ/v02;->А(Landroid/content/res/TypedArray;IF)F

    .line 302
    .line 303
    .line 304
    move-result p2

    .line 305
    iput p2, p0, Lׅ/nk0;->b:F

    .line 306
    .line 307
    const/16 p2, 0x2c

    .line 308
    .line 309
    const/high16 v2, 0x40b00000    # 5.5f

    .line 310
    .line 311
    invoke-virtual {v0, p1, p2, v2}, Lׅ/v02;->А(Landroid/content/res/TypedArray;IF)F

    .line 312
    .line 313
    .line 314
    move-result p2

    .line 315
    iput p2, p0, Lׅ/nk0;->d:F

    .line 316
    .line 317
    const/16 p2, 0x3e

    .line 318
    .line 319
    invoke-virtual {p1, p2, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 320
    .line 321
    .line 322
    move-result p2

    .line 323
    iput-boolean p2, p0, Lׅ/nk0;->e:Z

    .line 324
    .line 325
    const/16 p2, 0x3f

    .line 326
    .line 327
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 328
    .line 329
    .line 330
    move-result p2

    .line 331
    iput-boolean p2, p0, Lׅ/nk0;->f:Z

    .line 332
    .line 333
    const/16 p2, 0x40

    .line 334
    .line 335
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 336
    .line 337
    .line 338
    move-result p2

    .line 339
    iput-boolean p2, p0, Lׅ/nk0;->g:Z

    .line 340
    .line 341
    const/16 p2, 0x2d

    .line 342
    .line 343
    const/high16 v2, 0x3f400000    # 0.75f

    .line 344
    .line 345
    invoke-virtual {v0, p1, p2, v2}, Lׅ/v02;->А(Landroid/content/res/TypedArray;IF)F

    .line 346
    .line 347
    .line 348
    move-result p2

    .line 349
    iput p2, p0, Lׅ/nk0;->h:F

    .line 350
    .line 351
    const/16 p2, 0x2e

    .line 352
    .line 353
    const/high16 v2, 0x3f000000    # 0.5f

    .line 354
    .line 355
    invoke-virtual {v0, p1, p2, v2}, Lׅ/v02;->А(Landroid/content/res/TypedArray;IF)F

    .line 356
    .line 357
    .line 358
    move-result p2

    .line 359
    iput p2, p0, Lׅ/nk0;->i:F

    .line 360
    .line 361
    const/16 p2, 0x1b

    .line 362
    .line 363
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 364
    .line 365
    .line 366
    move-result p2

    .line 367
    iput-boolean p2, p0, Lׅ/nk0;->t:Z

    .line 368
    .line 369
    const/16 p2, 0x64

    .line 370
    .line 371
    invoke-virtual {p1, v5, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    iput v0, p0, Lׅ/nk0;->j:I

    .line 376
    .line 377
    const/4 v0, 0x4

    .line 378
    const/16 v2, 0xc8

    .line 379
    .line 380
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 381
    .line 382
    .line 383
    move-result v0

    .line 384
    iput v0, p0, Lׅ/nk0;->q:I

    .line 385
    .line 386
    const/4 v0, 0x3

    .line 387
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    iput v0, p0, Lׅ/nk0;->k:I

    .line 392
    .line 393
    const/16 v0, 0x31

    .line 394
    .line 395
    const/16 v2, 0xb4

    .line 396
    .line 397
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 398
    .line 399
    .line 400
    move-result v0

    .line 401
    iput v0, p0, Lׅ/nk0;->l:I

    .line 402
    .line 403
    const/16 v0, 0x32

    .line 404
    .line 405
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    iput v0, p0, Lׅ/nk0;->m:I

    .line 410
    .line 411
    const/16 v0, 0x33

    .line 412
    .line 413
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    iput v0, p0, Lׅ/nk0;->n:I

    .line 418
    .line 419
    invoke-virtual {p1, v9, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 420
    .line 421
    .line 422
    move-result v0

    .line 423
    iput v0, p0, Lׅ/nk0;->v:I

    .line 424
    .line 425
    const/16 v0, 0x46

    .line 426
    .line 427
    invoke-virtual {p1, v0, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    iput v0, p0, Lׅ/nk0;->w:I

    .line 432
    .line 433
    const/16 v0, 0x34

    .line 434
    .line 435
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 436
    .line 437
    .line 438
    move-result v0

    .line 439
    iput v0, p0, Lׅ/nk0;->M:I

    .line 440
    .line 441
    const/16 v0, 0x35

    .line 442
    .line 443
    const v2, 0x3fa66666    # 1.3f

    .line 444
    .line 445
    .line 446
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    iget v2, v1, Landroid/util/DisplayMetrics;->scaledDensity:F

    .line 451
    .line 452
    iget v5, v1, Landroid/util/DisplayMetrics;->density:F

    .line 453
    .line 454
    div-float/2addr v2, v5

    .line 455
    cmpg-float v0, v2, v0

    .line 456
    .line 457
    if-gtz v0, :cond_7

    .line 458
    .line 459
    goto :goto_7

    .line 460
    :cond_7
    const/4 v8, 0x0

    .line 461
    :goto_7
    iput-boolean v8, p0, Lׅ/nk0;->L:Z

    .line 462
    .line 463
    const/4 v0, 0x6

    .line 464
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 465
    .line 466
    .line 467
    move-result v0

    .line 468
    iget v2, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 469
    .line 470
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 471
    .line 472
    .line 473
    move-result v0

    .line 474
    iput v0, p0, Lׅ/nk0;->z:I

    .line 475
    .line 476
    const/16 v0, 0x36

    .line 477
    .line 478
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 479
    .line 480
    .line 481
    move-result v0

    .line 482
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 483
    .line 484
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 485
    .line 486
    .line 487
    move-result v0

    .line 488
    iput v0, p0, Lׅ/nk0;->N:I

    .line 489
    .line 490
    const/4 v0, 0x7

    .line 491
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 492
    .line 493
    .line 494
    move-result v0

    .line 495
    iput v0, p0, Lׅ/nk0;->D:I

    .line 496
    .line 497
    const/16 v0, 0x2f

    .line 498
    .line 499
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 500
    .line 501
    .line 502
    move-result v0

    .line 503
    iput v0, p0, Lׅ/nk0;->E:I

    .line 504
    .line 505
    const/16 v0, 0x8

    .line 506
    .line 507
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 508
    .line 509
    .line 510
    move-result v0

    .line 511
    iput v0, p0, Lׅ/nk0;->V:I

    .line 512
    .line 513
    const/16 v0, 0x3a

    .line 514
    .line 515
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 516
    .line 517
    .line 518
    move-result v0

    .line 519
    iput v0, p0, Lׅ/nk0;->W:I

    .line 520
    .line 521
    const/16 v0, 0x9

    .line 522
    .line 523
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 524
    .line 525
    .line 526
    move-result v0

    .line 527
    iput v0, p0, Lׅ/nk0;->I:I

    .line 528
    .line 529
    const/16 v0, 0x37

    .line 530
    .line 531
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 532
    .line 533
    .line 534
    move-result v0

    .line 535
    iput v0, p0, Lׅ/nk0;->J:I

    .line 536
    .line 537
    const/16 v0, 0xa

    .line 538
    .line 539
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 540
    .line 541
    .line 542
    move-result v0

    .line 543
    iput v0, p0, Lׅ/nk0;->F:I

    .line 544
    .line 545
    const/16 v0, 0x38

    .line 546
    .line 547
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    iput v0, p0, Lׅ/nk0;->Q:I

    .line 552
    .line 553
    const/16 v0, 0xb

    .line 554
    .line 555
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 556
    .line 557
    .line 558
    move-result v0

    .line 559
    iput v0, p0, Lׅ/nk0;->G:I

    .line 560
    .line 561
    const/16 v0, 0x42

    .line 562
    .line 563
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 564
    .line 565
    .line 566
    move-result v0

    .line 567
    iput v0, p0, Lׅ/nk0;->R:I

    .line 568
    .line 569
    const/16 v0, 0x48

    .line 570
    .line 571
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 572
    .line 573
    .line 574
    move-result v0

    .line 575
    iput v0, p0, Lׅ/nk0;->S:I

    .line 576
    .line 577
    const/16 v0, 0xc

    .line 578
    .line 579
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 580
    .line 581
    .line 582
    move-result v0

    .line 583
    iput v0, p0, Lׅ/nk0;->Y:I

    .line 584
    .line 585
    const/16 v0, 0xd

    .line 586
    .line 587
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 588
    .line 589
    .line 590
    const/16 v0, 0x44

    .line 591
    .line 592
    invoke-virtual {p1, v0, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 593
    .line 594
    .line 595
    move-result v0

    .line 596
    iput v0, p0, Lׅ/nk0;->r:F

    .line 597
    .line 598
    const/16 v0, 0x43

    .line 599
    .line 600
    invoke-virtual {p1, v0, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 601
    .line 602
    .line 603
    move-result v0

    .line 604
    iput v0, p0, Lׅ/nk0;->s:F

    .line 605
    .line 606
    const/16 v0, 0x39

    .line 607
    .line 608
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 609
    .line 610
    .line 611
    move-result p2

    .line 612
    iput p2, p0, Lׅ/nk0;->T:I

    .line 613
    .line 614
    const/16 p2, 0x3b

    .line 615
    .line 616
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 617
    .line 618
    .line 619
    move-result p2

    .line 620
    int-to-float p2, p2

    .line 621
    iput p2, p0, Lׅ/nk0;->U:F

    .line 622
    .line 623
    const/16 p2, 0xe

    .line 624
    .line 625
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 626
    .line 627
    .line 628
    move-result p2

    .line 629
    iput p2, p0, Lׅ/nk0;->Z:I

    .line 630
    .line 631
    const/16 p2, 0xf

    .line 632
    .line 633
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 634
    .line 635
    .line 636
    move-result p2

    .line 637
    iput p2, p0, Lׅ/nk0;->a0:I

    .line 638
    .line 639
    const/16 p2, 0x29

    .line 640
    .line 641
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 642
    .line 643
    .line 644
    move-result p2

    .line 645
    iput p2, p0, Lׅ/nk0;->d0:I

    .line 646
    .line 647
    const/16 p2, 0x2a

    .line 648
    .line 649
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 650
    .line 651
    .line 652
    move-result p2

    .line 653
    iput p2, p0, Lׅ/nk0;->e0:I

    .line 654
    .line 655
    const/16 p2, 0x27

    .line 656
    .line 657
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 658
    .line 659
    .line 660
    move-result p2

    .line 661
    iput p2, p0, Lׅ/nk0;->b0:I

    .line 662
    .line 663
    const/16 p2, 0x28

    .line 664
    .line 665
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 666
    .line 667
    .line 668
    move-result p2

    .line 669
    iput p2, p0, Lׅ/nk0;->c0:I

    .line 670
    .line 671
    const/16 p2, 0x10

    .line 672
    .line 673
    invoke-virtual {p1, p2, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 674
    .line 675
    .line 676
    move-result p2

    .line 677
    iput p2, p0, Lׅ/nk0;->f0:I

    .line 678
    .line 679
    const/16 p2, 0x11

    .line 680
    .line 681
    const/16 v0, 0xfa

    .line 682
    .line 683
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 684
    .line 685
    .line 686
    move-result p2

    .line 687
    int-to-float p2, p2

    .line 688
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 689
    .line 690
    div-float/2addr p2, v1

    .line 691
    iput p2, p0, Lׅ/nk0;->g0:F

    .line 692
    .line 693
    const/16 p2, 0x12

    .line 694
    .line 695
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 696
    .line 697
    .line 698
    move-result p2

    .line 699
    int-to-float p2, p2

    .line 700
    div-float/2addr p2, v1

    .line 701
    iput p2, p0, Lׅ/nk0;->h0:F

    .line 702
    .line 703
    const/16 p2, 0x13

    .line 704
    .line 705
    const/16 v2, 0x1f4

    .line 706
    .line 707
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 708
    .line 709
    .line 710
    move-result p2

    .line 711
    int-to-float p2, p2

    .line 712
    div-float/2addr p2, v1

    .line 713
    iput p2, p0, Lׅ/nk0;->i0:F

    .line 714
    .line 715
    const/16 p2, 0x16

    .line 716
    .line 717
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 718
    .line 719
    .line 720
    move-result p2

    .line 721
    int-to-float p2, p2

    .line 722
    div-float/2addr p2, v1

    .line 723
    iput p2, p0, Lׅ/nk0;->l0:F

    .line 724
    .line 725
    const/16 p2, 0x17

    .line 726
    .line 727
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 728
    .line 729
    .line 730
    move-result p2

    .line 731
    int-to-float p2, p2

    .line 732
    div-float/2addr p2, v1

    .line 733
    iput p2, p0, Lׅ/nk0;->m0:F

    .line 734
    .line 735
    const/16 p2, 0x18

    .line 736
    .line 737
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 738
    .line 739
    .line 740
    move-result p2

    .line 741
    int-to-float p2, p2

    .line 742
    div-float/2addr p2, v1

    .line 743
    iput p2, p0, Lׅ/nk0;->n0:F

    .line 744
    .line 745
    const/16 p2, 0x19

    .line 746
    .line 747
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 748
    .line 749
    .line 750
    move-result p2

    .line 751
    int-to-float p2, p2

    .line 752
    div-float/2addr p2, v1

    .line 753
    iput p2, p0, Lׅ/nk0;->o0:F

    .line 754
    .line 755
    const/16 p2, 0x1a

    .line 756
    .line 757
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 758
    .line 759
    .line 760
    move-result p2

    .line 761
    int-to-float p2, p2

    .line 762
    div-float/2addr p2, v1

    .line 763
    iput p2, p0, Lׅ/nk0;->p0:F

    .line 764
    .line 765
    const/16 p2, 0x3d

    .line 766
    .line 767
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 768
    .line 769
    .line 770
    move-result p2

    .line 771
    int-to-float p2, p2

    .line 772
    div-float/2addr p2, v1

    .line 773
    iput p2, p0, Lׅ/nk0;->q0:F

    .line 774
    .line 775
    const/16 p2, 0x45

    .line 776
    .line 777
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 778
    .line 779
    .line 780
    move-result p2

    .line 781
    int-to-float p2, p2

    .line 782
    div-float/2addr p2, v1

    .line 783
    iput p2, p0, Lׅ/nk0;->r0:F

    .line 784
    .line 785
    const/16 p2, 0x14

    .line 786
    .line 787
    const/16 v0, 0x226

    .line 788
    .line 789
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 790
    .line 791
    .line 792
    move-result p2

    .line 793
    int-to-float p2, p2

    .line 794
    div-float/2addr p2, v1

    .line 795
    iput p2, p0, Lׅ/nk0;->j0:F

    .line 796
    .line 797
    const/16 p2, 0x15

    .line 798
    .line 799
    const/16 v0, 0x28a

    .line 800
    .line 801
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 802
    .line 803
    .line 804
    move-result p2

    .line 805
    int-to-float p2, p2

    .line 806
    div-float/2addr p2, v1

    .line 807
    iput p2, p0, Lׅ/nk0;->k0:F

    .line 808
    .line 809
    const/16 p2, 0x41

    .line 810
    .line 811
    const/high16 v0, 0x3fe00000    # 1.75f

    .line 812
    .line 813
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 814
    .line 815
    .line 816
    move-result p2

    .line 817
    iput p2, p0, Lׅ/nk0;->x:F

    .line 818
    .line 819
    const/16 p2, 0x47

    .line 820
    .line 821
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 822
    .line 823
    .line 824
    move-result p2

    .line 825
    int-to-float p2, p2

    .line 826
    iput p2, p0, Lׅ/nk0;->y:F

    .line 827
    .line 828
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 829
    .line 830
    .line 831
    return-void
.end method
