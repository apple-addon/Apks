.class public abstract Lׅ/m92;
.super Landroid/view/ViewGroup;
.source "_"

# interfaces
.implements Lׅ/qo1;
.implements Lׅ/t71;


# static fields
.field public static final V:Z


# instance fields
.field public final A:F

.field public final B:F

.field public C:Landroid/view/View;

.field public final D:Landroid/graphics/RectF;

.field public final E:Landroid/graphics/Paint;

.field public final F:Landroid/graphics/Bitmap;

.field public final G:Landroid/graphics/Bitmap;

.field public H:F

.field public final I:Landroid/graphics/Bitmap;

.field public final J:Landroid/graphics/Bitmap;

.field public final K:I

.field public L:F

.field public M:F

.field public N:F

.field public final O:I

.field public final P:F

.field public final Q:F

.field public R:I

.field public S:F

.field public final T:I

.field public final U:Lׅ/q0;

.field public a:Lׅ/К;

.field public b:F

.field public c:F

.field public d:F

.field public e:Z

.field public f:Z

.field public g:I

.field public h:I

.field public i:[F

.field public j:[F

.field public final k:F

.field public l:Lׅ/gh0;

.field public m:F

.field public n:Z

.field public final o:I

.field public final p:F

.field public final q:Z

.field public final r:Z

.field public s:Z

.field public t:Z

.field public final u:Lׅ/i41;

.field public v:F

.field public w:F

.field public final x:Lׅ/m22;

.field public final y:Landroid/graphics/PointF;

.field public final z:Landroid/graphics/Rect;

.field public О:F

.field public Р:F

.field public С:Z

.field public final о:F

.field public final р:Z

.field public с:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    sput-boolean v0, Lׅ/m92;->V:Z

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    new-instance v1, Landroid/graphics/PointF;

    .line 6
    .line 7
    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, Lׅ/m92;->y:Landroid/graphics/PointF;

    .line 11
    .line 12
    const/16 v1, 0x11

    .line 13
    .line 14
    iput v1, p0, Lׅ/m92;->g:I

    .line 15
    .line 16
    new-instance v1, Lׅ/q0;

    .line 17
    .line 18
    const/16 v2, 0x1c

    .line 19
    .line 20
    invoke-direct {v1, v2, p0}, Lׅ/q0;-><init>(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lׅ/m92;->U:Lׅ/q0;

    .line 24
    .line 25
    sget-object v1, Lׅ/wa1;->R0:[I

    .line 26
    .line 27
    invoke-virtual {p1, p2, v1, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 40
    .line 41
    const/high16 v1, 0x41a00000    # 20.0f

    .line 42
    .line 43
    mul-float v1, v1, p1

    .line 44
    .line 45
    const/high16 v2, 0x3f000000    # 0.5f

    .line 46
    .line 47
    add-float/2addr v1, v2

    .line 48
    float-to-int v1, v1

    .line 49
    iput v1, p0, Lׅ/m92;->T:I

    .line 50
    .line 51
    const/high16 v1, -0x40800000    # -1.0f

    .line 52
    .line 53
    const/4 v3, 0x6

    .line 54
    const/4 v4, 0x1

    .line 55
    invoke-virtual {p2, v3, v4, v4, v1}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    iput v1, p0, Lׅ/m92;->p:F

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    cmpl-float v6, v1, v5

    .line 63
    .line 64
    if-ltz v6, :cond_1

    .line 65
    .line 66
    const/high16 v6, 0x3f800000    # 1.0f

    .line 67
    .line 68
    cmpl-float v1, v1, v6

    .line 69
    .line 70
    if-lez v1, :cond_0

    .line 71
    .line 72
    iput v6, p0, Lׅ/m92;->p:F

    .line 73
    .line 74
    :cond_0
    iput-boolean v4, p0, Lׅ/m92;->q:Z

    .line 75
    .line 76
    :cond_1
    const/4 v1, 0x7

    .line 77
    invoke-virtual {p2, v1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    int-to-float v1, v1

    .line 82
    const/high16 v6, 0x40000000    # 2.0f

    .line 83
    .line 84
    div-float/2addr v1, v6

    .line 85
    iput v1, p0, Lׅ/m92;->О:F

    .line 86
    .line 87
    invoke-virtual {p2, v4, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    iput v1, p0, Lׅ/m92;->O:I

    .line 92
    .line 93
    const/16 v7, 0x18

    .line 94
    .line 95
    invoke-virtual {p2, v7, v4, v4, v2}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    iput v7, p0, Lׅ/m92;->о:F

    .line 100
    .line 101
    const/16 v7, 0x19

    .line 102
    .line 103
    invoke-virtual {p2, v7, v0}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    iput v7, p0, Lׅ/m92;->o:I

    .line 108
    .line 109
    const/4 v7, 0x4

    .line 110
    const/16 v8, 0x64

    .line 111
    .line 112
    invoke-virtual {p2, v7, v8}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    iput v7, p0, Lׅ/m92;->K:I

    .line 117
    .line 118
    if-ge v7, v4, :cond_2

    .line 119
    .line 120
    iput v4, p0, Lׅ/m92;->K:I

    .line 121
    .line 122
    :cond_2
    const/4 v7, 0x5

    .line 123
    if-ne v1, v4, :cond_3

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_3
    if-nez v1, :cond_5

    .line 127
    .line 128
    const/4 v8, 0x2

    .line 129
    invoke-virtual {p2, v8}, Landroid/content/res/TypedArray;->getType(I)I

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    if-ne v9, v7, :cond_4

    .line 134
    .line 135
    const/high16 v9, 0x40800000    # 4.0f

    .line 136
    .line 137
    mul-float v9, v9, p1

    .line 138
    .line 139
    add-float/2addr v9, v2

    .line 140
    float-to-int v9, v9

    .line 141
    invoke-virtual {p2, v8, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    int-to-float v8, v8

    .line 146
    iput v8, p0, Lׅ/m92;->H:F

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_4
    const/4 v8, 0x1

    .line 150
    goto :goto_1

    .line 151
    :cond_5
    :goto_0
    const/4 v8, 0x0

    .line 152
    :goto_1
    const/4 v9, 0x3

    .line 153
    invoke-virtual {p2, v9}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    if-eqz v10, :cond_7

    .line 158
    .line 159
    iget v10, v10, Landroid/util/TypedValue;->type:I

    .line 160
    .line 161
    if-ne v10, v7, :cond_6

    .line 162
    .line 163
    mul-float v6, v6, p1

    .line 164
    .line 165
    add-float/2addr v6, v2

    .line 166
    float-to-int v3, v6

    .line 167
    invoke-virtual {p2, v9, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    int-to-float v3, v3

    .line 172
    iput v3, p0, Lׅ/m92;->Р:F

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_6
    if-ne v10, v3, :cond_8

    .line 176
    .line 177
    invoke-virtual {p2, v9, v4, v4, v5}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    iput v3, p0, Lׅ/m92;->P:F

    .line 182
    .line 183
    iput-boolean v4, p0, Lׅ/m92;->р:Z

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    mul-float v6, v6, p1

    .line 187
    .line 188
    add-float/2addr v6, v2

    .line 189
    float-to-int v3, v6

    .line 190
    int-to-float v3, v3

    .line 191
    iput v3, p0, Lׅ/m92;->Р:F

    .line 192
    .line 193
    :cond_8
    :goto_2
    const/high16 v3, 0x40a00000    # 5.0f

    .line 194
    .line 195
    mul-float p1, p1, v3

    .line 196
    .line 197
    add-float/2addr p1, v2

    .line 198
    float-to-int p1, p1

    .line 199
    invoke-virtual {p2, v7, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    int-to-float p1, p1

    .line 204
    iput p1, p0, Lׅ/m92;->k:F

    .line 205
    .line 206
    const/16 v2, 0x1d

    .line 207
    .line 208
    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    iput-boolean v2, p0, Lׅ/m92;->r:Z

    .line 213
    .line 214
    if-nez v1, :cond_9

    .line 215
    .line 216
    new-instance v2, Lׅ/m22;

    .line 217
    .line 218
    new-instance v3, Lׅ/hc;

    .line 219
    .line 220
    new-instance v6, Lׅ/xp;

    .line 221
    .line 222
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    invoke-direct {v6, v7}, Lׅ/xp;-><init>(Landroid/content/Context;)V

    .line 227
    .line 228
    .line 229
    const v7, 0x46ea6000    # 30000.0f

    .line 230
    .line 231
    .line 232
    invoke-direct {v3, v6, v7, v5, v4}, Lׅ/hc;-><init>(Lׅ/xp;FFZ)V

    .line 233
    .line 234
    .line 235
    invoke-direct {v2, v3}, Lׅ/m22;-><init>(Lׅ/hc;)V

    .line 236
    .line 237
    .line 238
    iput-object v2, p0, Lׅ/m92;->x:Lׅ/m22;

    .line 239
    .line 240
    :cond_9
    invoke-virtual {p0, v4}, Landroid/view/View;->setClickable(Z)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 250
    .line 251
    .line 252
    const/4 v2, 0x0

    .line 253
    invoke-virtual {p0, v2}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 254
    .line 255
    .line 256
    new-instance v2, Landroid/graphics/Rect;

    .line 257
    .line 258
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 259
    .line 260
    .line 261
    iput-object v2, p0, Lׅ/m92;->z:Landroid/graphics/Rect;

    .line 262
    .line 263
    new-instance v2, Landroid/graphics/RectF;

    .line 264
    .line 265
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 266
    .line 267
    .line 268
    iput-object v2, p0, Lׅ/m92;->D:Landroid/graphics/RectF;

    .line 269
    .line 270
    new-instance v2, Landroid/graphics/Paint;

    .line 271
    .line 272
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 273
    .line 274
    .line 275
    iput-object v2, p0, Lׅ/m92;->E:Landroid/graphics/Paint;

    .line 276
    .line 277
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 278
    .line 279
    .line 280
    const/16 v3, 0x14

    .line 281
    .line 282
    invoke-virtual {p2, v3, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 283
    .line 284
    .line 285
    move-result v3

    .line 286
    if-eqz v3, :cond_19

    .line 287
    .line 288
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 289
    .line 290
    .line 291
    move-result-object v5

    .line 292
    invoke-static {v5, v3}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    iput-object v3, p0, Lׅ/m92;->F:Landroid/graphics/Bitmap;

    .line 297
    .line 298
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 303
    .line 304
    .line 305
    move-result v6

    .line 306
    if-gt v5, v6, :cond_18

    .line 307
    .line 308
    int-to-float v5, v5

    .line 309
    cmpl-float p1, v5, p1

    .line 310
    .line 311
    if-lez p1, :cond_a

    .line 312
    .line 313
    iput v5, p0, Lׅ/m92;->k:F

    .line 314
    .line 315
    :cond_a
    if-eqz v8, :cond_b

    .line 316
    .line 317
    iput v5, p0, Lׅ/m92;->H:F

    .line 318
    .line 319
    :cond_b
    const/16 p1, 0x16

    .line 320
    .line 321
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 322
    .line 323
    .line 324
    move-result p1

    .line 325
    if-eqz p1, :cond_d

    .line 326
    .line 327
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    invoke-static {v5, p1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    iput-object p1, p0, Lׅ/m92;->G:Landroid/graphics/Bitmap;

    .line 336
    .line 337
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    if-gt v5, p1, :cond_c

    .line 346
    .line 347
    int-to-float p1, v5

    .line 348
    iget v5, p0, Lׅ/m92;->k:F

    .line 349
    .line 350
    cmpl-float v5, p1, v5

    .line 351
    .line 352
    if-lez v5, :cond_e

    .line 353
    .line 354
    iput p1, p0, Lׅ/m92;->k:F

    .line 355
    .line 356
    goto :goto_3

    .line 357
    :cond_c
    new-instance p1, Ljava/lang/RuntimeException;

    .line 358
    .line 359
    const-string p2, "mBarBitmap2 height should be >= width"

    .line 360
    .line 361
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    throw p1

    .line 365
    :cond_d
    iput-object v3, p0, Lׅ/m92;->G:Landroid/graphics/Bitmap;

    .line 366
    .line 367
    :cond_e
    :goto_3
    const/16 p1, 0x15

    .line 368
    .line 369
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 370
    .line 371
    .line 372
    move-result p1

    .line 373
    if-eqz p1, :cond_10

    .line 374
    .line 375
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    invoke-static {v3, p1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    iput-object p1, p0, Lׅ/m92;->I:Landroid/graphics/Bitmap;

    .line 384
    .line 385
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 386
    .line 387
    .line 388
    move-result v3

    .line 389
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 390
    .line 391
    .line 392
    move-result p1

    .line 393
    if-gt v3, p1, :cond_f

    .line 394
    .line 395
    int-to-float p1, v3

    .line 396
    iget v3, p0, Lׅ/m92;->k:F

    .line 397
    .line 398
    cmpl-float v3, p1, v3

    .line 399
    .line 400
    if-lez v3, :cond_11

    .line 401
    .line 402
    iput p1, p0, Lׅ/m92;->k:F

    .line 403
    .line 404
    goto :goto_4

    .line 405
    :cond_f
    new-instance p1, Ljava/lang/RuntimeException;

    .line 406
    .line 407
    const-string p2, "mElapsedBarBitmap height should be >= width"

    .line 408
    .line 409
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    throw p1

    .line 413
    :cond_10
    iput-object v3, p0, Lׅ/m92;->I:Landroid/graphics/Bitmap;

    .line 414
    .line 415
    :cond_11
    :goto_4
    const/16 p1, 0x17

    .line 416
    .line 417
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 418
    .line 419
    .line 420
    move-result p1

    .line 421
    if-eqz p1, :cond_13

    .line 422
    .line 423
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 424
    .line 425
    .line 426
    move-result-object v3

    .line 427
    invoke-static {v3, p1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 428
    .line 429
    .line 430
    move-result-object p1

    .line 431
    iput-object p1, p0, Lׅ/m92;->J:Landroid/graphics/Bitmap;

    .line 432
    .line 433
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 434
    .line 435
    .line 436
    move-result v3

    .line 437
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 438
    .line 439
    .line 440
    move-result p1

    .line 441
    if-gt v3, p1, :cond_12

    .line 442
    .line 443
    int-to-float p1, v3

    .line 444
    iget v3, p0, Lׅ/m92;->k:F

    .line 445
    .line 446
    cmpl-float v3, p1, v3

    .line 447
    .line 448
    if-lez v3, :cond_14

    .line 449
    .line 450
    iput p1, p0, Lׅ/m92;->k:F

    .line 451
    .line 452
    goto :goto_5

    .line 453
    :cond_12
    new-instance p1, Ljava/lang/RuntimeException;

    .line 454
    .line 455
    const-string p2, "mElapsedBarBitmap2 height should be >= width"

    .line 456
    .line 457
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    throw p1

    .line 461
    :cond_13
    iget-object p1, p0, Lׅ/m92;->I:Landroid/graphics/Bitmap;

    .line 462
    .line 463
    iput-object p1, p0, Lׅ/m92;->J:Landroid/graphics/Bitmap;

    .line 464
    .line 465
    :cond_14
    :goto_5
    const/16 p1, 0x1e

    .line 466
    .line 467
    const/16 v3, 0x190

    .line 468
    .line 469
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 470
    .line 471
    .line 472
    move-result p1

    .line 473
    int-to-float p1, p1

    .line 474
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 475
    .line 476
    div-float/2addr p1, v3

    .line 477
    iput p1, p0, Lׅ/m92;->B:F

    .line 478
    .line 479
    const/16 p1, 0x1f

    .line 480
    .line 481
    const/16 v5, 0x96

    .line 482
    .line 483
    invoke-virtual {p2, p1, v5}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 484
    .line 485
    .line 486
    move-result p1

    .line 487
    int-to-float p1, p1

    .line 488
    div-float/2addr p1, v3

    .line 489
    iput p1, p0, Lׅ/m92;->A:F

    .line 490
    .line 491
    invoke-virtual {p2, v0, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 492
    .line 493
    .line 494
    move-result p1

    .line 495
    if-nez p1, :cond_15

    .line 496
    .line 497
    invoke-virtual {p0, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 498
    .line 499
    .line 500
    :cond_15
    const/16 p1, 0x20

    .line 501
    .line 502
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 503
    .line 504
    .line 505
    move-result p1

    .line 506
    if-eqz p1, :cond_16

    .line 507
    .line 508
    const/16 v3, 0x21

    .line 509
    .line 510
    invoke-virtual {p2, v3, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 511
    .line 512
    .line 513
    move-result v0

    .line 514
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 515
    .line 516
    invoke-static {v0, v3}, Lcom/auris/utils/AUtils;->r(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    new-instance v3, Landroid/graphics/PorterDuffColorFilter;

    .line 521
    .line 522
    invoke-direct {v3, p1, v0}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 526
    .line 527
    .line 528
    :cond_16
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 529
    .line 530
    .line 531
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 532
    .line 533
    .line 534
    move-result-object p1

    .line 535
    invoke-static {p1}, Lׅ/i41;->B(Landroid/content/Context;)Lׅ/i41;

    .line 536
    .line 537
    .line 538
    move-result-object p1

    .line 539
    iput-object p1, p0, Lׅ/m92;->u:Lׅ/i41;

    .line 540
    .line 541
    if-ne v1, v4, :cond_17

    .line 542
    .line 543
    const/high16 p1, 0x42480000    # 50.0f

    .line 544
    .line 545
    goto :goto_6

    .line 546
    :cond_17
    const/high16 p1, 0x3fa00000    # 1.25f

    .line 547
    .line 548
    :goto_6
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 549
    .line 550
    .line 551
    move-result-object p2

    .line 552
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 553
    .line 554
    .line 555
    move-result-object p2

    .line 556
    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    .line 557
    .line 558
    mul-float p1, p1, p2

    .line 559
    .line 560
    iput p1, p0, Lׅ/m92;->Q:F

    .line 561
    .line 562
    return-void

    .line 563
    :cond_18
    new-instance p1, Ljava/lang/RuntimeException;

    .line 564
    .line 565
    const-string p2, "barBitmap height should be >= width"

    .line 566
    .line 567
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 568
    .line 569
    .line 570
    throw p1

    .line 571
    :cond_19
    new-instance p1, Ljava/lang/RuntimeException;

    .line 572
    .line 573
    const-string p2, "barBitmap attribute is required"

    .line 574
    .line 575
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    throw p1
.end method


# virtual methods
.method public final B()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/m92;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public final C()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/m92;->s:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "Waveseek3"

    .line 6
    .line 7
    const-string v1, "queueDataAnimFrame already queued!"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lׅ/m92;->s:Z

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/m92;->U:Lׅ/q0;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final D0()Lׅ/w71;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/m92;->x:Lׅ/m22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/j0;->B:Lׅ/w71;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public final H()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/m92;->y:Landroid/graphics/PointF;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/PointF;->x:F

    .line 4
    .line 5
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v1, p0, Lׅ/m92;->v:F

    .line 10
    .line 11
    float-to-int v1, v1

    .line 12
    invoke-virtual {p0, v0, v1}, Lׅ/m92;->Р(II)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-gez v0, :cond_0

    .line 17
    .line 18
    neg-int v0, v0

    .line 19
    iput v0, p0, Lׅ/m92;->h:I

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/high16 v3, 0x3f800000    # 1.0f

    .line 24
    .line 25
    if-le v0, v1, :cond_1

    .line 26
    .line 27
    sub-int/2addr v1, v0

    .line 28
    iput v1, p0, Lׅ/m92;->h:I

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v4, 0x0

    .line 32
    iput v4, p0, Lׅ/m92;->h:I

    .line 33
    .line 34
    invoke-virtual {p0, v3}, Landroid/view/View;->setScaleX(F)V

    .line 35
    .line 36
    .line 37
    int-to-float v0, v0

    .line 38
    int-to-float v1, v1

    .line 39
    div-float v3, v0, v1

    .line 40
    .line 41
    :goto_0
    iget v0, p0, Lׅ/m92;->T:I

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget v1, p0, Lׅ/m92;->h:I

    .line 46
    .line 47
    int-to-float v1, v1

    .line 48
    int-to-float v0, v0

    .line 49
    div-float/2addr v1, v0

    .line 50
    iput v1, p0, Lׅ/m92;->S:F

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    iput v2, p0, Lׅ/m92;->S:F

    .line 54
    .line 55
    :goto_1
    iget v0, p0, Lׅ/m92;->с:F

    .line 56
    .line 57
    cmpl-float v0, v3, v0

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iput v3, p0, Lׅ/m92;->с:F

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    invoke-virtual {p0, v3, v0}, Lׅ/m92;->P(FZ)V

    .line 65
    .line 66
    .line 67
    :cond_3
    return-void
.end method

.method public final J()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/m92;->H()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lׅ/m92;->f:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Lׅ/m92;->setPressed(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lׅ/m92;->u:Lׅ/i41;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/i41;->В()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final K()F
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    if-gtz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    return v0

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    int-to-float v1, v1

    .line 24
    int-to-float v0, v0

    .line 25
    iget v2, p0, Lׅ/m92;->с:F

    .line 26
    .line 27
    mul-float v0, v0, v2

    .line 28
    .line 29
    add-float/2addr v0, v1

    .line 30
    return v0
.end method

.method public final M0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final O(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;FFFF)V
    .locals 4

    .line 1
    invoke-static {p4}, Ljava/lang/Math;->round(F)I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    int-to-float p4, p4

    .line 6
    invoke-static {p6}, Ljava/lang/Math;->round(F)I

    .line 7
    .line 8
    .line 9
    move-result p6

    .line 10
    int-to-float p6, p6

    .line 11
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    div-int/lit8 v0, v0, 0x2

    .line 16
    .line 17
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Lׅ/m92;->D:Landroid/graphics/RectF;

    .line 22
    .line 23
    iput p4, v2, Landroid/graphics/RectF;->top:F

    .line 24
    .line 25
    iput p3, v2, Landroid/graphics/RectF;->left:F

    .line 26
    .line 27
    iput p5, v2, Landroid/graphics/RectF;->right:F

    .line 28
    .line 29
    int-to-float p3, v0

    .line 30
    add-float/2addr p4, p3

    .line 31
    iput p4, v2, Landroid/graphics/RectF;->bottom:F

    .line 32
    .line 33
    iget-object p4, p0, Lׅ/m92;->z:Landroid/graphics/Rect;

    .line 34
    .line 35
    const/4 p5, 0x0

    .line 36
    iput p5, p4, Landroid/graphics/Rect;->top:I

    .line 37
    .line 38
    iput p5, p4, Landroid/graphics/Rect;->left:I

    .line 39
    .line 40
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result p5

    .line 44
    iput p5, p4, Landroid/graphics/Rect;->right:I

    .line 45
    .line 46
    iput v0, p4, Landroid/graphics/Rect;->bottom:I

    .line 47
    .line 48
    iget-object p5, p0, Lׅ/m92;->E:Landroid/graphics/Paint;

    .line 49
    .line 50
    invoke-virtual {p1, p2, p4, v2, p5}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 51
    .line 52
    .line 53
    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    .line 54
    .line 55
    iput v3, v2, Landroid/graphics/RectF;->top:F

    .line 56
    .line 57
    sub-float p3, p6, p3

    .line 58
    .line 59
    iput p3, v2, Landroid/graphics/RectF;->bottom:F

    .line 60
    .line 61
    iput v0, p4, Landroid/graphics/Rect;->top:I

    .line 62
    .line 63
    sub-int p3, v1, v0

    .line 64
    .line 65
    iput p3, p4, Landroid/graphics/Rect;->bottom:I

    .line 66
    .line 67
    invoke-virtual {p1, p2, p4, v2, p5}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 68
    .line 69
    .line 70
    iget p3, v2, Landroid/graphics/RectF;->bottom:F

    .line 71
    .line 72
    iput p3, v2, Landroid/graphics/RectF;->top:F

    .line 73
    .line 74
    iput p6, v2, Landroid/graphics/RectF;->bottom:F

    .line 75
    .line 76
    iget p3, p4, Landroid/graphics/Rect;->bottom:I

    .line 77
    .line 78
    iput p3, p4, Landroid/graphics/Rect;->top:I

    .line 79
    .line 80
    iput v1, p4, Landroid/graphics/Rect;->bottom:I

    .line 81
    .line 82
    invoke-virtual {p1, p2, p4, v2, p5}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final P(FZ)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/m92;->O:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/m92;->y:Landroid/graphics/PointF;

    .line 6
    .line 7
    iget v0, v0, Landroid/graphics/PointF;->x:F

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v0, p0, Lׅ/m92;->d:F

    .line 15
    .line 16
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    if-nez p2, :cond_1

    .line 21
    .line 22
    iget v1, p0, Lׅ/m92;->R:I

    .line 23
    .line 24
    if-eq v1, v0, :cond_2

    .line 25
    .line 26
    :cond_1
    iput v0, p0, Lׅ/m92;->R:I

    .line 27
    .line 28
    move-object v0, p0

    .line 29
    check-cast v0, Lcom/auris/widget/player/Waveseek;

    .line 30
    .line 31
    iget-object v0, v0, Lcom/auris/widget/player/Waveseek;->W:Lׅ/i51;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2}, Lׅ/i51;->Х(FZ)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method public final a(FZZ)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/m92;->O:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/m92;->K()F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget v1, p0, Lׅ/m92;->d:F

    .line 11
    .line 12
    invoke-virtual {p0, v1, v0, p2}, Lׅ/m92;->о(FFZ)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lׅ/m92;->С(F)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget v0, p0, Lׅ/m92;->v:F

    .line 23
    .line 24
    mul-float v0, v0, p1

    .line 25
    .line 26
    iget-object v1, p0, Lׅ/m92;->y:Landroid/graphics/PointF;

    .line 27
    .line 28
    iget v1, v1, Landroid/graphics/PointF;->x:F

    .line 29
    .line 30
    invoke-virtual {p0, v1, v0, p2}, Lׅ/m92;->о(FFZ)Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-nez p2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lׅ/m92;->b(F)Z

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p3}, Lׅ/m92;->P(FZ)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final b(F)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/m92;->y:Landroid/graphics/PointF;

    .line 2
    .line 3
    iget v1, v0, Landroid/graphics/PointF;->x:F

    .line 4
    .line 5
    iput p1, v0, Landroid/graphics/PointF;->x:F

    .line 6
    .line 7
    cmpl-float v0, p1, v1

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    sget-boolean v0, Lׅ/m92;->V:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sub-float v0, p1, v1

    .line 16
    .line 17
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const v2, 0x3d4ccccd    # 0.05f

    .line 22
    .line 23
    .line 24
    cmpl-float v0, v0, v2

    .line 25
    .line 26
    if-gez v0, :cond_1

    .line 27
    .line 28
    :cond_0
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eq v0, v1, :cond_2

    .line 37
    .line 38
    :cond_1
    iget v0, p0, Lׅ/m92;->v:F

    .line 39
    .line 40
    float-to-int v0, v0

    .line 41
    const/high16 v1, 0x3f000000    # 0.5f

    .line 42
    .line 43
    add-float/2addr p1, v1

    .line 44
    float-to-int p1, p1

    .line 45
    invoke-virtual {p0, p1, v0}, Lׅ/m92;->Р(II)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    return p1

    .line 53
    :cond_2
    const/4 p1, 0x0

    .line 54
    return p1
.end method

.method public final c([FZ)V
    .locals 9

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-boolean v0, p0, Lׅ/m92;->n:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_4

    .line 8
    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_3

    .line 11
    .line 12
    array-length v1, p1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    array-length v1, p1

    .line 17
    iget v2, p0, Lׅ/m92;->K:I

    .line 18
    .line 19
    if-eq v1, v2, :cond_2

    .line 20
    .line 21
    iput-boolean v0, p0, Lׅ/m92;->n:Z

    .line 22
    .line 23
    invoke-static {v2, p1}, Lׅ/c22;->х(I[F)[F

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    iput-boolean v0, p0, Lׅ/m92;->n:Z

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_3
    :goto_0
    const/4 p1, 0x1

    .line 32
    iput-boolean p1, p0, Lׅ/m92;->n:Z

    .line 33
    .line 34
    iget p1, p0, Lׅ/m92;->K:I

    .line 35
    .line 36
    new-array p1, p1, [F

    .line 37
    .line 38
    :goto_1
    if-eqz p2, :cond_b

    .line 39
    .line 40
    iget p2, p0, Lׅ/m92;->B:F

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    cmpl-float v2, p2, v1

    .line 44
    .line 45
    if-lez v2, :cond_b

    .line 46
    .line 47
    iget-boolean v2, p0, Lׅ/m92;->s:Z

    .line 48
    .line 49
    if-eqz v2, :cond_4

    .line 50
    .line 51
    iget-object v2, p0, Lׅ/m92;->U:Lׅ/q0;

    .line 52
    .line 53
    invoke-virtual {p0, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 54
    .line 55
    .line 56
    iput-boolean v0, p0, Lׅ/m92;->s:Z

    .line 57
    .line 58
    :cond_4
    iget-object v2, p0, Lׅ/m92;->i:[F

    .line 59
    .line 60
    const/high16 v3, 0x3f800000    # 1.0f

    .line 61
    .line 62
    if-nez v2, :cond_5

    .line 63
    .line 64
    iget v2, p0, Lׅ/m92;->K:I

    .line 65
    .line 66
    new-array v2, v2, [F

    .line 67
    .line 68
    iput-object v2, p0, Lׅ/m92;->i:[F

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_5
    array-length v4, v2

    .line 72
    iget v5, p0, Lׅ/m92;->K:I

    .line 73
    .line 74
    if-ge v4, v5, :cond_6

    .line 75
    .line 76
    new-array v4, v5, [F

    .line 77
    .line 78
    array-length v5, v2

    .line 79
    invoke-static {v2, v0, v4, v0, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 80
    .line 81
    .line 82
    iput-object v4, p0, Lׅ/m92;->i:[F

    .line 83
    .line 84
    :cond_6
    iget-object v4, p0, Lׅ/m92;->j:[F

    .line 85
    .line 86
    if-eqz v4, :cond_7

    .line 87
    .line 88
    const/4 v5, 0x0

    .line 89
    :goto_2
    iget v6, p0, Lׅ/m92;->K:I

    .line 90
    .line 91
    if-ge v5, v6, :cond_7

    .line 92
    .line 93
    aget v6, v2, v5

    .line 94
    .line 95
    iget v7, p0, Lׅ/m92;->m:F

    .line 96
    .line 97
    sub-float v8, v3, v7

    .line 98
    .line 99
    mul-float v8, v8, v6

    .line 100
    .line 101
    aget v6, v4, v5

    .line 102
    .line 103
    mul-float v6, v6, v7

    .line 104
    .line 105
    add-float/2addr v6, v8

    .line 106
    aput v6, v2, v5

    .line 107
    .line 108
    add-int/lit8 v5, v5, 0x1

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_7
    :goto_3
    iput-object p1, p0, Lׅ/m92;->j:[F

    .line 112
    .line 113
    iput v1, p0, Lׅ/m92;->m:F

    .line 114
    .line 115
    iget-object p1, p0, Lׅ/m92;->l:Lׅ/gh0;

    .line 116
    .line 117
    if-nez p1, :cond_8

    .line 118
    .line 119
    new-instance p1, Lׅ/gh0;

    .line 120
    .line 121
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 122
    .line 123
    .line 124
    iput-object p1, p0, Lׅ/m92;->l:Lׅ/gh0;

    .line 125
    .line 126
    :cond_8
    iget-boolean v2, p0, Lׅ/m92;->n:Z

    .line 127
    .line 128
    if-eqz v2, :cond_9

    .line 129
    .line 130
    iget p2, p0, Lׅ/m92;->A:F

    .line 131
    .line 132
    :cond_9
    invoke-virtual {p1, v3, p2, v1, v0}, Lׅ/gh0;->B(FFFZ)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-eqz p1, :cond_a

    .line 140
    .line 141
    invoke-virtual {p0}, Lׅ/m92;->C()V

    .line 142
    .line 143
    .line 144
    :cond_a
    :goto_4
    return-void

    .line 145
    :cond_b
    const/4 p2, 0x0

    .line 146
    iput-object p2, p0, Lׅ/m92;->j:[F

    .line 147
    .line 148
    iput-object p1, p0, Lׅ/m92;->i:[F

    .line 149
    .line 150
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 151
    .line 152
    .line 153
    return-void
.end method

.method public final checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 2
    .line 3
    return p1
.end method

.method public final d(F)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int v1, v0, v1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    sub-int/2addr v1, v2

    .line 16
    if-gtz v1, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    const/high16 v2, 0x3f000000    # 0.5f

    .line 20
    .line 21
    add-float/2addr v2, p1

    .line 22
    float-to-int v2, v2

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-gt v2, v3, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    int-to-float p1, p1

    .line 34
    const/4 v0, 0x0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    sub-int v3, v0, v3

    .line 41
    .line 42
    if-lt v2, v3, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    sub-int/2addr v0, p1

    .line 49
    int-to-float p1, v0

    .line 50
    const/high16 v0, 0x3f800000    # 1.0f

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    int-to-float v0, v0

    .line 58
    sub-float v0, p1, v0

    .line 59
    .line 60
    int-to-float v1, v1

    .line 61
    div-float/2addr v0, v1

    .line 62
    :goto_0
    iput v0, p0, Lׅ/m92;->с:F

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    iget v2, p0, Lׅ/m92;->d:F

    .line 66
    .line 67
    invoke-virtual {p0, v2, p1, v1}, Lׅ/m92;->о(FFZ)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_3

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Lׅ/m92;->С(F)V

    .line 74
    .line 75
    .line 76
    :cond_3
    const/4 p1, 0x1

    .line 77
    invoke-virtual {p0, v0, p1}, Lׅ/m92;->P(FZ)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final e(FFZ)Z
    .locals 2

    .line 1
    iget-object p3, p0, Lׅ/m92;->y:Landroid/graphics/PointF;

    .line 2
    .line 3
    iget v0, p3, Landroid/graphics/PointF;->x:F

    .line 4
    .line 5
    const/high16 v1, 0x3f000000    # 0.5f

    .line 6
    .line 7
    add-float/2addr v0, v1

    .line 8
    float-to-int v0, v0

    .line 9
    neg-float p1, p1

    .line 10
    neg-float p2, p2

    .line 11
    invoke-virtual {p3, p1, p2}, Landroid/graphics/PointF;->offset(FF)V

    .line 12
    .line 13
    .line 14
    iget p1, p3, Landroid/graphics/PointF;->x:F

    .line 15
    .line 16
    add-float/2addr p1, v1

    .line 17
    float-to-int p1, p1

    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lׅ/m92;->H()V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public final generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 2

    .line 1
    new-instance v0, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public final generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 2
    new-instance v0, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-direct {v0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public final getBaseline()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    div-int/lit8 v0, v0, 0x2

    .line 6
    .line 7
    return v0
.end method

.method public final getDrawingRect(Landroid/graphics/Rect;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    float-to-int v0, v0

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    float-to-int v1, v1

    .line 14
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Rect;->offset(II)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/m92;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final j(FFZ)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final measureChild(Landroid/view/View;II)V
    .locals 6

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move v2, p2

    .line 6
    move v4, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final o()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/m92;->O:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/m92;->K()F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, v0}, Lׅ/m92;->С(F)V

    .line 11
    .line 12
    .line 13
    iget v0, p0, Lׅ/m92;->с:F

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Lׅ/m92;->P(FZ)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/m92;->x:Lׅ/m22;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lׅ/j0;->Х(Lׅ/o22;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/m92;->j:[F

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-boolean v0, p0, Lׅ/m92;->s:Z

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Lׅ/m92;->C()V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/m92;->x:Lׅ/m22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/j0;->B()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-boolean v0, p0, Lׅ/m92;->s:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/m92;->U:Lׅ/q0;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Lׅ/m92;->s:Z

    .line 19
    .line 20
    :cond_1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v8

    .line 9
    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    .line 10
    .line 11
    .line 12
    move-result v9

    .line 13
    const/4 v10, 0x1

    .line 14
    iput-boolean v10, v0, Lׅ/m92;->e:Z

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    sub-int v6, v5, v1

    .line 37
    .line 38
    sub-int/2addr v6, v2

    .line 39
    int-to-float v6, v6

    .line 40
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 41
    .line 42
    .line 43
    move-result v11

    .line 44
    iget v13, v0, Lׅ/m92;->O:I

    .line 45
    .line 46
    if-nez v13, :cond_0

    .line 47
    .line 48
    iget-object v14, v0, Lׅ/m92;->y:Landroid/graphics/PointF;

    .line 49
    .line 50
    iget v14, v14, Landroid/graphics/PointF;->x:F

    .line 51
    .line 52
    iget v15, v0, Lׅ/m92;->о:F

    .line 53
    .line 54
    mul-float v15, v15, v6

    .line 55
    .line 56
    const/16 v16, 0x1

    .line 57
    .line 58
    iget v10, v0, Lׅ/m92;->o:I

    .line 59
    .line 60
    int-to-float v10, v10

    .line 61
    add-float/2addr v15, v10

    .line 62
    sub-float v10, v6, v15

    .line 63
    .line 64
    const/16 v17, 0x0

    .line 65
    .line 66
    int-to-float v12, v1

    .line 67
    add-float/2addr v12, v15

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    const/16 v16, 0x1

    .line 70
    .line 71
    const/16 v17, 0x0

    .line 72
    .line 73
    int-to-float v12, v1

    .line 74
    move v10, v6

    .line 75
    const/4 v14, 0x0

    .line 76
    const/4 v15, 0x0

    .line 77
    :goto_0
    if-nez v1, :cond_1

    .line 78
    .line 79
    if-nez v2, :cond_1

    .line 80
    .line 81
    if-nez v4, :cond_1

    .line 82
    .line 83
    if-eqz v3, :cond_2

    .line 84
    .line 85
    :cond_1
    sub-int/2addr v5, v2

    .line 86
    sub-int/2addr v11, v3

    .line 87
    invoke-virtual {v7, v1, v4, v5, v11}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    .line 88
    .line 89
    .line 90
    :cond_2
    sub-float/2addr v12, v14

    .line 91
    int-to-float v2, v4

    .line 92
    invoke-virtual {v7, v12, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 93
    .line 94
    .line 95
    iget v2, v0, Lׅ/m92;->Р:F

    .line 96
    .line 97
    iget v3, v0, Lׅ/m92;->S:F

    .line 98
    .line 99
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    const/high16 v11, 0x3f800000    # 1.0f

    .line 104
    .line 105
    add-float/2addr v3, v11

    .line 106
    mul-float v3, v3, v2

    .line 107
    .line 108
    iget v4, v0, Lׅ/m92;->H:F

    .line 109
    .line 110
    add-float v12, v4, v2

    .line 111
    .line 112
    if-nez v13, :cond_c

    .line 113
    .line 114
    div-float v1, v14, v12

    .line 115
    .line 116
    float-to-int v1, v1

    .line 117
    sub-float v6, v14, v15

    .line 118
    .line 119
    add-float/2addr v2, v6

    .line 120
    div-float/2addr v2, v12

    .line 121
    float-to-int v2, v2

    .line 122
    iget v13, v0, Lׅ/m92;->K:I

    .line 123
    .line 124
    if-lt v2, v13, :cond_3

    .line 125
    .line 126
    add-int/lit8 v2, v13, -0x1

    .line 127
    .line 128
    :cond_3
    if-gez v2, :cond_4

    .line 129
    .line 130
    const/4 v2, 0x0

    .line 131
    :cond_4
    sub-int/2addr v1, v2

    .line 132
    if-gez v1, :cond_5

    .line 133
    .line 134
    const/4 v1, 0x0

    .line 135
    :cond_5
    add-float v13, v14, v10

    .line 136
    .line 137
    div-float v15, v13, v12

    .line 138
    .line 139
    move/from16 v19, v12

    .line 140
    .line 141
    const/high16 v18, 0x3f800000    # 1.0f

    .line 142
    .line 143
    float-to-double v11, v15

    .line 144
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 145
    .line 146
    .line 147
    move-result-wide v11

    .line 148
    double-to-int v11, v11

    .line 149
    add-int/lit8 v11, v11, -0x1

    .line 150
    .line 151
    iget v12, v0, Lׅ/m92;->K:I

    .line 152
    .line 153
    if-lt v11, v12, :cond_6

    .line 154
    .line 155
    add-int/lit8 v11, v12, -0x1

    .line 156
    .line 157
    :cond_6
    if-gez v11, :cond_7

    .line 158
    .line 159
    const/4 v11, 0x0

    .line 160
    :cond_7
    iget-boolean v12, v0, Lׅ/m92;->r:Z

    .line 161
    .line 162
    if-eqz v12, :cond_b

    .line 163
    .line 164
    int-to-float v12, v2

    .line 165
    mul-float v12, v12, v19

    .line 166
    .line 167
    iget v15, v0, Lׅ/m92;->H:F

    .line 168
    .line 169
    add-float/2addr v12, v15

    .line 170
    sub-float/2addr v12, v6

    .line 171
    const/high16 v6, 0x437f0000    # 255.0f

    .line 172
    .line 173
    cmpl-float v20, v12, v15

    .line 174
    .line 175
    if-ltz v20, :cond_8

    .line 176
    .line 177
    const/16 v12, 0xff

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_8
    div-float/2addr v12, v15

    .line 181
    mul-float v12, v12, v6

    .line 182
    .line 183
    float-to-int v12, v12

    .line 184
    :goto_1
    int-to-float v4, v11

    .line 185
    mul-float v4, v4, v19

    .line 186
    .line 187
    add-float/2addr v4, v15

    .line 188
    sub-float/2addr v4, v13

    .line 189
    cmpl-float v13, v4, v15

    .line 190
    .line 191
    if-gez v13, :cond_a

    .line 192
    .line 193
    cmpg-float v13, v4, v17

    .line 194
    .line 195
    if-gez v13, :cond_9

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_9
    div-float/2addr v4, v15

    .line 199
    sub-float v4, v18, v4

    .line 200
    .line 201
    mul-float v4, v4, v6

    .line 202
    .line 203
    float-to-int v4, v4

    .line 204
    goto :goto_3

    .line 205
    :cond_a
    :goto_2
    const/16 v4, 0xff

    .line 206
    .line 207
    goto :goto_3

    .line 208
    :cond_b
    const/16 v4, 0xff

    .line 209
    .line 210
    const/16 v12, 0xff

    .line 211
    .line 212
    :goto_3
    move/from16 v27, v11

    .line 213
    .line 214
    move v11, v4

    .line 215
    move v4, v12

    .line 216
    move/from16 v12, v27

    .line 217
    .line 218
    goto :goto_4

    .line 219
    :cond_c
    move/from16 v19, v12

    .line 220
    .line 221
    const/high16 v18, 0x3f800000    # 1.0f

    .line 222
    .line 223
    iget v2, v0, Lׅ/m92;->d:F

    .line 224
    .line 225
    int-to-float v1, v1

    .line 226
    sub-float v14, v2, v1

    .line 227
    .line 228
    div-float v1, v14, v19

    .line 229
    .line 230
    float-to-int v1, v1

    .line 231
    div-float v6, v6, v19

    .line 232
    .line 233
    float-to-double v11, v6

    .line 234
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 235
    .line 236
    .line 237
    move-result-wide v11

    .line 238
    double-to-int v2, v11

    .line 239
    add-int/lit8 v11, v2, -0x1

    .line 240
    .line 241
    move v12, v11

    .line 242
    const/4 v2, 0x0

    .line 243
    const/16 v4, 0xff

    .line 244
    .line 245
    const/16 v11, 0xff

    .line 246
    .line 247
    :goto_4
    add-int/lit8 v13, v1, 0x1

    .line 248
    .line 249
    int-to-float v1, v2

    .line 250
    mul-float v1, v1, v19

    .line 251
    .line 252
    iget v15, v0, Lׅ/m92;->p:F

    .line 253
    .line 254
    iget-boolean v6, v0, Lׅ/m92;->q:Z

    .line 255
    .line 256
    if-lez v13, :cond_13

    .line 257
    .line 258
    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    .line 259
    .line 260
    .line 261
    iget v5, v0, Lׅ/m92;->M:F

    .line 262
    .line 263
    move/from16 v22, v1

    .line 264
    .line 265
    const/4 v1, 0x0

    .line 266
    invoke-virtual {v7, v1, v1, v14, v5}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 267
    .line 268
    .line 269
    add-int v5, v2, v13

    .line 270
    .line 271
    add-int/lit8 v23, v5, -0x1

    .line 272
    .line 273
    if-eqz v6, :cond_d

    .line 274
    .line 275
    cmpl-float v5, v15, v1

    .line 276
    .line 277
    if-lez v5, :cond_e

    .line 278
    .line 279
    :cond_d
    const/16 v1, 0xff

    .line 280
    .line 281
    goto :goto_5

    .line 282
    :cond_e
    move/from16 v25, v2

    .line 283
    .line 284
    move v2, v3

    .line 285
    move/from16 v21, v6

    .line 286
    .line 287
    move/from16 v20, v8

    .line 288
    .line 289
    move/from16 v1, v22

    .line 290
    .line 291
    move/from16 v24, v1

    .line 292
    .line 293
    move/from16 v26, v23

    .line 294
    .line 295
    const/16 v8, 0xff

    .line 296
    .line 297
    move/from16 v23, v10

    .line 298
    .line 299
    move v10, v4

    .line 300
    goto :goto_7

    .line 301
    :goto_5
    if-eq v4, v1, :cond_f

    .line 302
    .line 303
    iget v5, v0, Lׅ/m92;->K:I

    .line 304
    .line 305
    if-ge v2, v5, :cond_f

    .line 306
    .line 307
    iget-object v5, v0, Lׅ/m92;->I:Landroid/graphics/Bitmap;

    .line 308
    .line 309
    move/from16 v21, v6

    .line 310
    .line 311
    const/4 v6, 0x0

    .line 312
    move v1, v3

    .line 313
    move v3, v2

    .line 314
    move v2, v1

    .line 315
    move/from16 v20, v8

    .line 316
    .line 317
    move/from16 v1, v22

    .line 318
    .line 319
    const/16 v8, 0xff

    .line 320
    .line 321
    invoke-virtual/range {v0 .. v7}, Lׅ/m92;->p(FFIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)F

    .line 322
    .line 323
    .line 324
    move-result v5

    .line 325
    move/from16 v24, v1

    .line 326
    .line 327
    add-int/lit8 v1, v3, 0x1

    .line 328
    .line 329
    move/from16 v27, v3

    .line 330
    .line 331
    move v3, v1

    .line 332
    move v1, v5

    .line 333
    move/from16 v5, v27

    .line 334
    .line 335
    goto :goto_6

    .line 336
    :cond_f
    move/from16 v20, v3

    .line 337
    .line 338
    move v3, v2

    .line 339
    move/from16 v2, v20

    .line 340
    .line 341
    move/from16 v21, v6

    .line 342
    .line 343
    move/from16 v20, v8

    .line 344
    .line 345
    move/from16 v24, v22

    .line 346
    .line 347
    const/16 v8, 0xff

    .line 348
    .line 349
    move v5, v3

    .line 350
    move/from16 v1, v24

    .line 351
    .line 352
    :goto_6
    iget-object v6, v0, Lׅ/m92;->I:Landroid/graphics/Bitmap;

    .line 353
    .line 354
    move v7, v5

    .line 355
    move-object v5, v6

    .line 356
    const/4 v6, 0x0

    .line 357
    move/from16 v25, v10

    .line 358
    .line 359
    move v10, v4

    .line 360
    move/from16 v4, v23

    .line 361
    .line 362
    move/from16 v23, v25

    .line 363
    .line 364
    move/from16 v25, v7

    .line 365
    .line 366
    move-object/from16 v7, p1

    .line 367
    .line 368
    invoke-virtual/range {v0 .. v7}, Lׅ/m92;->О(FFIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)F

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    move/from16 v26, v4

    .line 373
    .line 374
    :goto_7
    if-eqz v21, :cond_12

    .line 375
    .line 376
    cmpg-float v3, v15, v18

    .line 377
    .line 378
    if-gez v3, :cond_12

    .line 379
    .line 380
    invoke-virtual {v7}, Landroid/graphics/Canvas;->restore()V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    .line 384
    .line 385
    .line 386
    iget v1, v0, Lׅ/m92;->M:F

    .line 387
    .line 388
    iget v3, v0, Lׅ/m92;->w:F

    .line 389
    .line 390
    const/4 v4, 0x0

    .line 391
    invoke-virtual {v7, v4, v1, v14, v3}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 392
    .line 393
    .line 394
    if-eq v10, v8, :cond_11

    .line 395
    .line 396
    iget v1, v0, Lׅ/m92;->K:I

    .line 397
    .line 398
    move/from16 v3, v25

    .line 399
    .line 400
    if-ge v3, v1, :cond_10

    .line 401
    .line 402
    const/4 v5, 0x0

    .line 403
    iget-object v6, v0, Lׅ/m92;->J:Landroid/graphics/Bitmap;

    .line 404
    .line 405
    move v4, v10

    .line 406
    move/from16 v1, v24

    .line 407
    .line 408
    invoke-virtual/range {v0 .. v7}, Lׅ/m92;->p(FFIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)F

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    move/from16 v25, v3

    .line 413
    .line 414
    add-int/lit8 v3, v25, 0x1

    .line 415
    .line 416
    goto :goto_8

    .line 417
    :cond_10
    move/from16 v25, v3

    .line 418
    .line 419
    :cond_11
    move/from16 v1, v24

    .line 420
    .line 421
    move/from16 v3, v25

    .line 422
    .line 423
    :goto_8
    const/4 v5, 0x0

    .line 424
    iget-object v6, v0, Lׅ/m92;->J:Landroid/graphics/Bitmap;

    .line 425
    .line 426
    move-object/from16 v7, p1

    .line 427
    .line 428
    move/from16 v4, v26

    .line 429
    .line 430
    invoke-virtual/range {v0 .. v7}, Lׅ/m92;->О(FFIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)F

    .line 431
    .line 432
    .line 433
    move-result v1

    .line 434
    :cond_12
    invoke-virtual {v7}, Landroid/graphics/Canvas;->restore()V

    .line 435
    .line 436
    .line 437
    sub-float v1, v1, v19

    .line 438
    .line 439
    goto :goto_9

    .line 440
    :cond_13
    move/from16 v25, v2

    .line 441
    .line 442
    move v2, v3

    .line 443
    move/from16 v21, v6

    .line 444
    .line 445
    move/from16 v20, v8

    .line 446
    .line 447
    move/from16 v23, v10

    .line 448
    .line 449
    const/16 v8, 0xff

    .line 450
    .line 451
    :goto_9
    if-eq v11, v8, :cond_14

    .line 452
    .line 453
    add-int/lit8 v3, v12, -0x1

    .line 454
    .line 455
    move v4, v3

    .line 456
    goto :goto_a

    .line 457
    :cond_14
    move v4, v12

    .line 458
    :goto_a
    add-int v3, v25, v13

    .line 459
    .line 460
    add-int/lit8 v3, v3, -0x1

    .line 461
    .line 462
    if-ltz v3, :cond_1c

    .line 463
    .line 464
    iget v5, v0, Lׅ/m92;->K:I

    .line 465
    .line 466
    if-ge v3, v5, :cond_1c

    .line 467
    .line 468
    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    .line 469
    .line 470
    .line 471
    add-float v10, v14, v23

    .line 472
    .line 473
    iget v5, v0, Lׅ/m92;->M:F

    .line 474
    .line 475
    const/4 v6, 0x0

    .line 476
    invoke-virtual {v7, v14, v6, v10, v5}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 477
    .line 478
    .line 479
    if-eqz v21, :cond_16

    .line 480
    .line 481
    cmpl-float v5, v15, v6

    .line 482
    .line 483
    if-lez v5, :cond_15

    .line 484
    .line 485
    goto :goto_b

    .line 486
    :cond_15
    move v13, v1

    .line 487
    move/from16 v17, v3

    .line 488
    .line 489
    move/from16 v16, v4

    .line 490
    .line 491
    goto :goto_d

    .line 492
    :cond_16
    :goto_b
    if-eqz v20, :cond_17

    .line 493
    .line 494
    iget-object v5, v0, Lׅ/m92;->F:Landroid/graphics/Bitmap;

    .line 495
    .line 496
    goto :goto_c

    .line 497
    :cond_17
    iget-object v5, v0, Lׅ/m92;->I:Landroid/graphics/Bitmap;

    .line 498
    .line 499
    :goto_c
    const/4 v6, 0x0

    .line 500
    invoke-virtual/range {v0 .. v7}, Lׅ/m92;->О(FFIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)F

    .line 501
    .line 502
    .line 503
    move-result v6

    .line 504
    move v13, v1

    .line 505
    move/from16 v17, v3

    .line 506
    .line 507
    move/from16 v16, v4

    .line 508
    .line 509
    if-eq v11, v8, :cond_18

    .line 510
    .line 511
    iget v1, v0, Lׅ/m92;->K:I

    .line 512
    .line 513
    if-ge v12, v1, :cond_18

    .line 514
    .line 515
    move v1, v6

    .line 516
    const/4 v6, 0x0

    .line 517
    move-object/from16 v7, p1

    .line 518
    .line 519
    move v4, v11

    .line 520
    move v3, v12

    .line 521
    invoke-virtual/range {v0 .. v7}, Lׅ/m92;->p(FFIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)F

    .line 522
    .line 523
    .line 524
    goto :goto_d

    .line 525
    :cond_18
    move-object/from16 v7, p1

    .line 526
    .line 527
    :goto_d
    if-eqz v21, :cond_1b

    .line 528
    .line 529
    cmpg-float v1, v15, v18

    .line 530
    .line 531
    if-gez v1, :cond_1b

    .line 532
    .line 533
    invoke-virtual {v7}, Landroid/graphics/Canvas;->restore()V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    .line 537
    .line 538
    .line 539
    iget v1, v0, Lׅ/m92;->M:F

    .line 540
    .line 541
    iget v3, v0, Lׅ/m92;->w:F

    .line 542
    .line 543
    invoke-virtual {v7, v14, v1, v10, v3}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 544
    .line 545
    .line 546
    if-eqz v20, :cond_19

    .line 547
    .line 548
    iget-object v1, v0, Lׅ/m92;->G:Landroid/graphics/Bitmap;

    .line 549
    .line 550
    :goto_e
    move-object v6, v1

    .line 551
    goto :goto_f

    .line 552
    :cond_19
    iget-object v1, v0, Lׅ/m92;->J:Landroid/graphics/Bitmap;

    .line 553
    .line 554
    goto :goto_e

    .line 555
    :goto_f
    const/4 v5, 0x0

    .line 556
    move v1, v13

    .line 557
    move/from16 v4, v16

    .line 558
    .line 559
    move/from16 v3, v17

    .line 560
    .line 561
    invoke-virtual/range {v0 .. v7}, Lׅ/m92;->О(FFIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)F

    .line 562
    .line 563
    .line 564
    move-result v1

    .line 565
    if-eq v11, v8, :cond_1a

    .line 566
    .line 567
    iget v3, v0, Lׅ/m92;->K:I

    .line 568
    .line 569
    if-ge v12, v3, :cond_1a

    .line 570
    .line 571
    const/4 v5, 0x0

    .line 572
    move-object/from16 v7, p1

    .line 573
    .line 574
    move v4, v11

    .line 575
    move v3, v12

    .line 576
    invoke-virtual/range {v0 .. v7}, Lׅ/m92;->p(FFIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)F

    .line 577
    .line 578
    .line 579
    goto :goto_10

    .line 580
    :cond_1a
    move-object/from16 v7, p1

    .line 581
    .line 582
    :cond_1b
    :goto_10
    invoke-virtual {v7}, Landroid/graphics/Canvas;->restore()V

    .line 583
    .line 584
    .line 585
    :cond_1c
    invoke-virtual {v7, v9}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 586
    .line 587
    .line 588
    const/4 v1, 0x0

    .line 589
    iput-boolean v1, v0, Lׅ/m92;->e:Z

    .line 590
    .line 591
    return-void
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 3

    .line 1
    const/16 v0, 0x15

    .line 2
    .line 3
    const v1, 0x3ccccccd    # 0.025f

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    const/16 v0, 0x16

    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v0, p0, Lׅ/m92;->с:F

    .line 15
    .line 16
    add-float/2addr v0, v1

    .line 17
    invoke-virtual {p0, v0, v2, v2}, Lׅ/m92;->с(FZZ)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget v0, p0, Lׅ/m92;->с:F

    .line 22
    .line 23
    sub-float/2addr v0, v1

    .line 24
    invoke-virtual {p0, v0, v2, v2}, Lׅ/m92;->с(FZZ)V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method public final onLayout(ZIIII)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_2

    .line 4
    .line 5
    :cond_0
    sub-int/2addr p5, p3

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    sub-int/2addr p5, p3

    .line 19
    sub-int/2addr p5, p1

    .line 20
    int-to-float p1, p5

    .line 21
    iput p1, p0, Lׅ/m92;->w:F

    .line 22
    .line 23
    iget-boolean p3, p0, Lׅ/m92;->q:Z

    .line 24
    .line 25
    const/4 p5, 0x0

    .line 26
    if-eqz p3, :cond_3

    .line 27
    .line 28
    iget p3, p0, Lׅ/m92;->p:F

    .line 29
    .line 30
    cmpl-float v1, p3, p5

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const/high16 v1, 0x3f800000    # 1.0f

    .line 35
    .line 36
    cmpl-float v1, p3, v1

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    :cond_1
    iput p5, p0, Lׅ/m92;->О:F

    .line 41
    .line 42
    :cond_2
    mul-float p3, p3, p1

    .line 43
    .line 44
    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    int-to-float p3, p3

    .line 49
    iput p3, p0, Lׅ/m92;->L:F

    .line 50
    .line 51
    iget v1, p0, Lׅ/m92;->О:F

    .line 52
    .line 53
    sub-float v2, p3, v1

    .line 54
    .line 55
    iput v2, p0, Lׅ/m92;->M:F

    .line 56
    .line 57
    iget v2, p0, Lׅ/m92;->w:F

    .line 58
    .line 59
    sub-float/2addr v2, p3

    .line 60
    sub-float/2addr v2, v1

    .line 61
    iput v2, p0, Lׅ/m92;->N:F

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    iput p1, p0, Lׅ/m92;->N:F

    .line 65
    .line 66
    iput p1, p0, Lׅ/m92;->M:F

    .line 67
    .line 68
    :goto_0
    iget p3, p0, Lׅ/m92;->O:I

    .line 69
    .line 70
    const/4 v1, 0x1

    .line 71
    iget v2, p0, Lׅ/m92;->P:F

    .line 72
    .line 73
    iget-boolean v3, p0, Lׅ/m92;->р:Z

    .line 74
    .line 75
    if-ne p3, v1, :cond_6

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 78
    .line 79
    .line 80
    move-result p3

    .line 81
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    sub-int/2addr p3, v1

    .line 86
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    sub-int/2addr p3, v1

    .line 91
    if-gez p3, :cond_4

    .line 92
    .line 93
    const/4 p3, 0x0

    .line 94
    :cond_4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 95
    .line 96
    if-eqz v3, :cond_5

    .line 97
    .line 98
    int-to-float p3, p3

    .line 99
    iget v3, p0, Lׅ/m92;->K:I

    .line 100
    .line 101
    int-to-float v3, v3

    .line 102
    div-float/2addr p3, v3

    .line 103
    sub-float/2addr v1, v2

    .line 104
    mul-float v1, v1, p3

    .line 105
    .line 106
    iput v1, p0, Lׅ/m92;->H:F

    .line 107
    .line 108
    iput v1, p0, Lׅ/m92;->Р:F

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_5
    int-to-float p3, p3

    .line 112
    iget v2, p0, Lׅ/m92;->Р:F

    .line 113
    .line 114
    add-float/2addr p3, v2

    .line 115
    iget v3, p0, Lׅ/m92;->K:I

    .line 116
    .line 117
    int-to-float v3, v3

    .line 118
    div-float/2addr p3, v3

    .line 119
    sub-float v2, p3, v2

    .line 120
    .line 121
    iput v2, p0, Lׅ/m92;->H:F

    .line 122
    .line 123
    cmpg-float v2, v2, v1

    .line 124
    .line 125
    if-gez v2, :cond_7

    .line 126
    .line 127
    iput v1, p0, Lׅ/m92;->H:F

    .line 128
    .line 129
    sub-float/2addr p3, v1

    .line 130
    iput p3, p0, Lׅ/m92;->Р:F

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_6
    if-eqz v3, :cond_7

    .line 134
    .line 135
    iget p3, p0, Lׅ/m92;->H:F

    .line 136
    .line 137
    mul-float p3, p3, v2

    .line 138
    .line 139
    iput p3, p0, Lׅ/m92;->Р:F

    .line 140
    .line 141
    :cond_7
    :goto_1
    iget p3, p0, Lׅ/m92;->Р:F

    .line 142
    .line 143
    iget v1, p0, Lׅ/m92;->H:F

    .line 144
    .line 145
    add-float/2addr v1, p3

    .line 146
    iget v2, p0, Lׅ/m92;->K:I

    .line 147
    .line 148
    int-to-float v2, v2

    .line 149
    mul-float v1, v1, v2

    .line 150
    .line 151
    sub-float/2addr v1, p3

    .line 152
    float-to-double v1, v1

    .line 153
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 154
    .line 155
    .line 156
    move-result-wide v1

    .line 157
    double-to-float p3, v1

    .line 158
    iput p3, p0, Lׅ/m92;->v:F

    .line 159
    .line 160
    iget-object p3, p0, Lׅ/m92;->C:Landroid/view/View;

    .line 161
    .line 162
    if-nez p3, :cond_8

    .line 163
    .line 164
    const p3, 0x7f0d0025

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 168
    .line 169
    .line 170
    move-result-object p3

    .line 171
    iput-object p3, p0, Lׅ/m92;->C:Landroid/view/View;

    .line 172
    .line 173
    :cond_8
    const/4 v1, 0x0

    .line 174
    if-eqz p3, :cond_b

    .line 175
    .line 176
    invoke-virtual {p3}, Landroid/view/View;->getMeasuredWidth()I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    int-to-float v2, v2

    .line 181
    const/high16 v3, 0x40000000    # 2.0f

    .line 182
    .line 183
    div-float/2addr v2, v3

    .line 184
    iget v3, p0, Lׅ/m92;->O:I

    .line 185
    .line 186
    if-nez v3, :cond_a

    .line 187
    .line 188
    sub-int/2addr p4, p2

    .line 189
    sub-int/2addr p4, v0

    .line 190
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 191
    .line 192
    .line 193
    move-result p2

    .line 194
    sub-int/2addr p4, p2

    .line 195
    if-gez p4, :cond_9

    .line 196
    .line 197
    const/4 p4, 0x0

    .line 198
    :cond_9
    int-to-float p2, p4

    .line 199
    iget p4, p0, Lׅ/m92;->о:F

    .line 200
    .line 201
    mul-float p2, p2, p4

    .line 202
    .line 203
    iget p4, p0, Lׅ/m92;->o:I

    .line 204
    .line 205
    int-to-float p4, p4

    .line 206
    add-float/2addr p2, p4

    .line 207
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 208
    .line 209
    .line 210
    move-result p4

    .line 211
    int-to-float p4, p4

    .line 212
    add-float p5, p2, p4

    .line 213
    .line 214
    :cond_a
    sub-float p2, p5, v2

    .line 215
    .line 216
    const/high16 p4, 0x3f000000    # 0.5f

    .line 217
    .line 218
    sub-float/2addr p2, p4

    .line 219
    float-to-int p2, p2

    .line 220
    add-float/2addr p5, v2

    .line 221
    add-float/2addr p5, p4

    .line 222
    float-to-int p5, p5

    .line 223
    add-float/2addr p1, p4

    .line 224
    float-to-int p1, p1

    .line 225
    invoke-virtual {p3, p2, v1, p5, p1}, Landroid/view/View;->layout(IIII)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0}, Lׅ/m92;->o()V

    .line 229
    .line 230
    .line 231
    :cond_b
    iget-boolean p1, p0, Lׅ/m92;->t:Z

    .line 232
    .line 233
    if-nez p1, :cond_c

    .line 234
    .line 235
    const/4 p1, 0x1

    .line 236
    iput-boolean p1, p0, Lׅ/m92;->t:Z

    .line 237
    .line 238
    iget p1, p0, Lׅ/m92;->с:F

    .line 239
    .line 240
    invoke-virtual {p0, p1, v1, v1}, Lׅ/m92;->a(FZZ)V

    .line 241
    .line 242
    .line 243
    :cond_c
    :goto_2
    return-void
.end method

.method public final onMeasure(II)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->measureChildren(II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x3

    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x0

    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    if-eq v1, v4, :cond_1

    .line 16
    .line 17
    if-eq v1, v2, :cond_0

    .line 18
    .line 19
    if-eq v1, v3, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-boolean v1, p0, Lׅ/m92;->f:Z

    .line 23
    .line 24
    if-nez v1, :cond_5

    .line 25
    .line 26
    goto/16 :goto_4

    .line 27
    .line 28
    :cond_1
    iget-boolean v1, p0, Lׅ/m92;->f:Z

    .line 29
    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :cond_2
    iput-boolean v5, p0, Lׅ/m92;->f:Z

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/high16 v6, 0x3f000000    # 0.5f

    .line 42
    .line 43
    add-float/2addr v1, v6

    .line 44
    float-to-int v1, v1

    .line 45
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    add-float/2addr v7, v6

    .line 50
    float-to-int v6, v7

    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    if-lt v1, v7, :cond_12

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-lt v6, v7, :cond_12

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    sub-int/2addr v7, v8

    .line 72
    if-gt v1, v7, :cond_12

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    sub-int/2addr v1, v7

    .line 83
    if-le v6, v1, :cond_4

    .line 84
    .line 85
    goto/16 :goto_4

    .line 86
    .line 87
    :cond_4
    if-eqz v0, :cond_5

    .line 88
    .line 89
    iput-boolean v4, p0, Lׅ/m92;->f:Z

    .line 90
    .line 91
    :cond_5
    :goto_0
    iget-object v1, p0, Lׅ/m92;->x:Lׅ/m22;

    .line 92
    .line 93
    if-eqz v1, :cond_7

    .line 94
    .line 95
    if-eqz v0, :cond_6

    .line 96
    .line 97
    invoke-virtual {v1, p1}, Lׅ/j0;->х(Landroid/view/MotionEvent;)I

    .line 98
    .line 99
    .line 100
    :cond_6
    const/4 v6, 0x1

    .line 101
    goto :goto_1

    .line 102
    :cond_7
    const/4 v6, 0x0

    .line 103
    :goto_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    if-eqz v7, :cond_a

    .line 108
    .line 109
    if-eq v7, v4, :cond_8

    .line 110
    .line 111
    if-eq v7, v3, :cond_8

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_8
    if-eqz v1, :cond_9

    .line 115
    .line 116
    iget-object v7, v1, Lׅ/j0;->B:Lׅ/w71;

    .line 117
    .line 118
    check-cast v7, Lׅ/hc;

    .line 119
    .line 120
    invoke-virtual {v7, v5}, Lׅ/hc;->h(Z)Z

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    if-nez v7, :cond_b

    .line 125
    .line 126
    :cond_9
    invoke-virtual {p0, v5}, Lׅ/m92;->setPressed(Z)V

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_a
    if-eqz v0, :cond_b

    .line 131
    .line 132
    invoke-virtual {p0, v4}, Lׅ/m92;->setPressed(Z)V

    .line 133
    .line 134
    .line 135
    :cond_b
    :goto_2
    if-nez v1, :cond_10

    .line 136
    .line 137
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_e

    .line 142
    .line 143
    if-eq v1, v4, :cond_d

    .line 144
    .line 145
    if-eq v1, v2, :cond_c

    .line 146
    .line 147
    if-eq v1, v3, :cond_d

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_c
    if-eqz v0, :cond_f

    .line 151
    .line 152
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    invoke-virtual {p0, v0}, Lׅ/m92;->d(F)V

    .line 157
    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_d
    invoke-virtual {p0}, Lׅ/m92;->o()V

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_e
    if-eqz v0, :cond_f

    .line 165
    .line 166
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    invoke-virtual {p0, v0}, Lׅ/m92;->d(F)V

    .line 171
    .line 172
    .line 173
    :cond_f
    :goto_3
    const/4 v6, 0x1

    .line 174
    :cond_10
    if-eqz v6, :cond_12

    .line 175
    .line 176
    if-eq v6, v4, :cond_11

    .line 177
    .line 178
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    return p1

    .line 183
    :cond_11
    return v4

    .line 184
    :cond_12
    :goto_4
    return v5
.end method

.method public onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/m92;->j:[F

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-boolean p1, p0, Lׅ/m92;->s:Z

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Lׅ/m92;->C()V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final p(FFIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)F
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/m92;->E:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p4}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 4
    .line 5
    .line 6
    move-object p4, p7

    .line 7
    move p7, p2

    .line 8
    move-object p2, p4

    .line 9
    move p4, p1

    .line 10
    move-object p1, p0

    .line 11
    invoke-virtual/range {p1 .. p7}, Lׅ/m92;->р(Landroid/graphics/Canvas;IFLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;F)F

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    const/16 p1, 0xff

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 18
    .line 19
    .line 20
    return p2
.end method

.method public final setPressed(Z)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setPressed(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lׅ/m92;->C:Landroid/view/View;

    .line 16
    .line 17
    if-eqz v3, :cond_2

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-static {p0}, Lׅ/yu0;->P(Landroid/view/ViewGroup;)Lׅ/yn1;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-eqz v4, :cond_2

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    new-array v2, v2, [I

    .line 30
    .line 31
    const v5, 0x7f0d002b

    .line 32
    .line 33
    .line 34
    aput v5, v2, v1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v2, 0x0

    .line 38
    :goto_1
    const/high16 v1, 0x3e800000    # 0.25f

    .line 39
    .line 40
    check-cast v4, Lׅ/do1;

    .line 41
    .line 42
    invoke-virtual {v4, v3, v2, v1}, Lׅ/do1;->К(Landroid/view/View;[IF)Z

    .line 43
    .line 44
    .line 45
    :cond_2
    if-eqz v0, :cond_4

    .line 46
    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    move-object p1, p0

    .line 50
    check-cast p1, Lcom/auris/widget/player/Waveseek;

    .line 51
    .line 52
    iget-object v1, p1, Lcom/auris/widget/player/Waveseek;->W:Lׅ/i51;

    .line 53
    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    const/16 p1, 0x40

    .line 57
    .line 58
    invoke-virtual {v1, p1}, Lׅ/i51;->у(I)V

    .line 59
    .line 60
    .line 61
    const/4 p1, -0x1

    .line 62
    iput p1, v1, Lׅ/i51;->x:I

    .line 63
    .line 64
    iget-object v0, v1, Lׅ/i51;->о:Lcom/auris/widget/MsgBus;

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    const/4 v5, 0x0

    .line 68
    const v2, 0x7f0d00ed

    .line 69
    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_3
    move-object p1, p0

    .line 77
    check-cast p1, Lcom/auris/widget/player/Waveseek;

    .line 78
    .line 79
    iget-object p1, p1, Lcom/auris/widget/player/Waveseek;->W:Lׅ/i51;

    .line 80
    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    invoke-virtual {p1}, Lׅ/i51;->X()V

    .line 84
    .line 85
    .line 86
    :cond_4
    return-void
.end method

.method public final u()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final v()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/m92;->u:Lׅ/i41;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/i41;->А()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final В(FFZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lׅ/m92;->e(FFZ)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final synthetic Н(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final О(FFIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)F
    .locals 7

    .line 1
    if-gez p4, :cond_0

    .line 2
    .line 3
    const/4 p4, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget v0, p0, Lׅ/m92;->K:I

    .line 6
    .line 7
    if-lt p4, v0, :cond_1

    .line 8
    .line 9
    add-int/lit8 p4, v0, -0x1

    .line 10
    .line 11
    :cond_1
    :goto_0
    move v3, p1

    .line 12
    move v2, p3

    .line 13
    :goto_1
    if-gt v2, p4, :cond_2

    .line 14
    .line 15
    move-object v0, p0

    .line 16
    move v6, p2

    .line 17
    move-object v4, p5

    .line 18
    move-object v5, p6

    .line 19
    move-object v1, p7

    .line 20
    invoke-virtual/range {v0 .. v6}, Lׅ/m92;->р(Landroid/graphics/Canvas;IFLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;F)F

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    return v3
.end method

.method public final Р(II)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    if-gez p1, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    goto :goto_0

    .line 9
    :cond_1
    const/4 v0, 0x4

    .line 10
    :goto_0
    if-ne p1, p2, :cond_2

    .line 11
    .line 12
    or-int/lit8 p1, v0, 0x10

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_2
    if-le p1, p2, :cond_3

    .line 16
    .line 17
    or-int/lit8 p1, v0, 0x20

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_3
    or-int/lit8 p1, v0, 0x40

    .line 21
    .line 22
    :goto_1
    iput p1, p0, Lׅ/m92;->g:I

    .line 23
    .line 24
    return-void
.end method

.method public final С(F)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/m92;->d:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput p1, p0, Lׅ/m92;->d:F

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eq v1, v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lׅ/m92;->C:Landroid/view/View;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final Х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/m92;->T:I

    .line 2
    .line 3
    return v0
.end method

.method public final о(FFZ)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/m92;->a:Lׅ/К;

    .line 2
    .line 3
    iget v1, p0, Lׅ/m92;->Q:F

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz p3, :cond_1

    .line 7
    .line 8
    iget-boolean v3, p0, Lׅ/m92;->С:Z

    .line 9
    .line 10
    if-nez v3, :cond_1

    .line 11
    .line 12
    sub-float v3, p1, p2

    .line 13
    .line 14
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    cmpl-float v3, v3, v1

    .line 19
    .line 20
    if-lez v3, :cond_1

    .line 21
    .line 22
    iput-boolean v2, p0, Lׅ/m92;->С:Z

    .line 23
    .line 24
    iput p2, p0, Lׅ/m92;->c:F

    .line 25
    .line 26
    iput p1, p0, Lׅ/m92;->b:F

    .line 27
    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    new-instance v0, Lׅ/К;

    .line 31
    .line 32
    const/4 p1, 0x7

    .line 33
    invoke-direct {v0, p1, p0}, Lׅ/К;-><init>(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lׅ/m92;->a:Lׅ/К;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v0}, Lׅ/h5;->B()Lׅ/h5;

    .line 40
    .line 41
    .line 42
    :goto_0
    const-wide/16 p1, 0x96

    .line 43
    .line 44
    invoke-virtual {v0, p1, p2}, Lׅ/h5;->X(J)V

    .line 45
    .line 46
    .line 47
    return v2

    .line 48
    :cond_1
    if-eqz p3, :cond_2

    .line 49
    .line 50
    iget-boolean p1, p0, Lׅ/m92;->С:Z

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    iget p1, p0, Lׅ/m92;->c:F

    .line 55
    .line 56
    sub-float/2addr p1, p2

    .line 57
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    cmpg-float p1, p1, v1

    .line 62
    .line 63
    if-gez p1, :cond_2

    .line 64
    .line 65
    iput p2, p0, Lׅ/m92;->c:F

    .line 66
    .line 67
    return v2

    .line 68
    :cond_2
    iget-boolean p1, p0, Lׅ/m92;->С:Z

    .line 69
    .line 70
    const/4 p2, 0x0

    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    iput-boolean p2, p0, Lׅ/m92;->С:Z

    .line 74
    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    invoke-virtual {v0}, Lׅ/h5;->B()Lׅ/h5;

    .line 78
    .line 79
    .line 80
    :cond_3
    return p2
.end method

.method public final р(Landroid/graphics/Canvas;IFLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;F)F
    .locals 9

    .line 1
    iget v0, p0, Lׅ/m92;->H:F

    .line 2
    .line 3
    add-float v6, p3, v0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/m92;->i:[F

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/m92;->j:[F

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    aget v0, v0, p2

    .line 14
    .line 15
    iget v2, p0, Lׅ/m92;->m:F

    .line 16
    .line 17
    const/high16 v3, 0x3f800000    # 1.0f

    .line 18
    .line 19
    sub-float/2addr v3, v2

    .line 20
    mul-float v3, v3, v0

    .line 21
    .line 22
    aget p2, v1, p2

    .line 23
    .line 24
    mul-float p2, p2, v2

    .line 25
    .line 26
    add-float/2addr p2, v3

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    if-eqz v0, :cond_1

    .line 29
    .line 30
    aget p2, v0, p2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p2, 0x0

    .line 34
    :goto_0
    iget-boolean v0, p0, Lׅ/m92;->q:Z

    .line 35
    .line 36
    iget v8, p0, Lׅ/m92;->k:F

    .line 37
    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    if-eqz p4, :cond_3

    .line 41
    .line 42
    iget v0, p0, Lׅ/m92;->M:F

    .line 43
    .line 44
    mul-float v1, v0, p2

    .line 45
    .line 46
    sub-float/2addr v0, v1

    .line 47
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    int-to-float v0, v0

    .line 52
    iget v7, p0, Lׅ/m92;->M:F

    .line 53
    .line 54
    sub-float v1, v7, v0

    .line 55
    .line 56
    cmpg-float v1, v1, v8

    .line 57
    .line 58
    if-gez v1, :cond_2

    .line 59
    .line 60
    sub-float v0, v7, v8

    .line 61
    .line 62
    :cond_2
    move-object v1, p0

    .line 63
    move-object v2, p1

    .line 64
    move v4, p3

    .line 65
    move-object v3, p4

    .line 66
    move v5, v0

    .line 67
    invoke-virtual/range {v1 .. v7}, Lׅ/m92;->O(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;FFFF)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    move-object v1, p0

    .line 72
    move-object v2, p1

    .line 73
    move v4, p3

    .line 74
    :goto_1
    if-eqz p5, :cond_7

    .line 75
    .line 76
    iget p1, v1, Lׅ/m92;->N:F

    .line 77
    .line 78
    mul-float p1, p1, p2

    .line 79
    .line 80
    iget p2, v1, Lׅ/m92;->L:F

    .line 81
    .line 82
    iget p3, v1, Lׅ/m92;->О:F

    .line 83
    .line 84
    add-float v5, p2, p3

    .line 85
    .line 86
    add-float/2addr p1, v5

    .line 87
    sub-float p2, p1, v5

    .line 88
    .line 89
    cmpg-float p2, p2, v8

    .line 90
    .line 91
    if-gez p2, :cond_4

    .line 92
    .line 93
    add-float p1, v5, v8

    .line 94
    .line 95
    :cond_4
    move v7, p1

    .line 96
    move-object v3, p5

    .line 97
    invoke-virtual/range {v1 .. v7}, Lׅ/m92;->O(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;FFFF)V

    .line 98
    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_5
    move-object v1, p0

    .line 102
    move-object v2, p1

    .line 103
    move v4, p3

    .line 104
    move-object v3, p4

    .line 105
    iget p1, v1, Lׅ/m92;->w:F

    .line 106
    .line 107
    mul-float p2, p2, p1

    .line 108
    .line 109
    cmpg-float p3, p2, v8

    .line 110
    .line 111
    if-gez p3, :cond_6

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_6
    move v8, p2

    .line 115
    :goto_2
    sub-float/2addr p1, v8

    .line 116
    const/high16 p2, 0x40000000    # 2.0f

    .line 117
    .line 118
    div-float v5, p1, p2

    .line 119
    .line 120
    add-float v7, v5, v8

    .line 121
    .line 122
    invoke-virtual/range {v1 .. v7}, Lׅ/m92;->O(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;FFFF)V

    .line 123
    .line 124
    .line 125
    :cond_7
    :goto_3
    add-float/2addr v6, p6

    .line 126
    return v6
.end method

.method public final с(FZZ)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 3
    .line 4
    if-ltz v1, :cond_2

    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 14
    .line 15
    cmpl-float v1, p1, v0

    .line 16
    .line 17
    if-gtz v1, :cond_1

    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    :cond_1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 29
    :cond_3
    :goto_1
    iget v0, p0, Lׅ/m92;->с:F

    .line 30
    .line 31
    cmpl-float v0, p1, v0

    .line 32
    .line 33
    if-nez v0, :cond_4

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_4
    iput p1, p0, Lׅ/m92;->с:F

    .line 37
    .line 38
    iget-boolean v0, p0, Lׅ/m92;->t:Z

    .line 39
    .line 40
    if-nez v0, :cond_5

    .line 41
    .line 42
    :goto_2
    return-void

    .line 43
    :cond_5
    invoke-virtual {p0, p1, p2, p3}, Lׅ/m92;->a(FZZ)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final у(FFI)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p3, v0

    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0, p1, p2, v0}, Lׅ/m92;->В(FFZ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/m92;->h:I

    .line 2
    .line 3
    return v0
.end method
