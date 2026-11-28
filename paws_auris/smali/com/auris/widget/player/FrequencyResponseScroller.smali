.class public Lcom/auris/widget/player/FrequencyResponseScroller;
.super Landroid/view/ViewGroup;
.source "_"

# interfaces
.implements Lׅ/e01;
.implements Landroid/view/View$OnLayoutChangeListener;
.implements Lׅ/hm0;
.implements Lcom/auris/widget/MsgBusSubscriber;


# static fields
.field public static h0:Lׅ/pr;

.field public static i0:[I

.field public static j0:[F


# instance fields
.field public A:[F

.field public B:[F

.field public C:I

.field public D:Lcom/auris/widget/MsgBus;

.field public E:Lcom/auris/widget/StateBus;

.field public F:Lׅ/d90;

.field public final G:I

.field public final H:Landroid/graphics/Paint;

.field public final I:I

.field public final J:I

.field public final K:Landroid/graphics/Paint;

.field public final L:Lׅ/i41;

.field public M:Lׅ/e01;

.field public final N:Landroid/graphics/Path;

.field public final O:Landroid/graphics/Rect;

.field public final P:Landroid/graphics/Path;

.field public final Q:I

.field public final R:I

.field public S:Z

.field public T:[Lcom/auris/dsp/data/Band;

.field public final U:I

.field public final V:[F

.field public final W:Lׅ/e90;

.field public a:Lcom/auris/widget/base/FastLayout;

.field public final a0:Lׅ/b90;

.field public b:Lׅ/ro1;

.field public final b0:I

.field public final c:Landroid/graphics/drawable/Drawable;

.field public final c0:I

.field public d:Z

.field public final d0:I

.field public e:Z

.field public final e0:I

.field public f:F

.field public f0:Landroid/graphics/LinearGradient;

.field public g:F

.field public final g0:Lׅ/К;

.field public h:I

.field public i:I

.field public j:I

.field public k:F

.field public final l:Z

.field public final m:I

.field public n:F

.field public o:I

.field public final p:Landroid/graphics/Paint;

.field public q:I

.field public final r:I

.field public final s:I

.field public t:Z

.field public u:Z

.field public final v:I

.field public final w:Z

.field public final x:Lׅ/oy;

.field public final y:Landroid/graphics/Paint;

.field public z:Z

.field public final О:Landroid/graphics/Paint;

.field public final Р:Landroid/graphics/Paint;

.field public С:I

.field public о:I

.field public final р:Landroid/graphics/Path;

.field public с:Lׅ/qo1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 9
    .line 10
    .line 11
    new-array v4, v3, [F

    .line 12
    .line 13
    iput-object v4, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->A:[F

    .line 14
    .line 15
    new-instance v4, Lׅ/oy;

    .line 16
    .line 17
    const-class v5, Lׅ/c90;

    .line 18
    .line 19
    const/4 v6, 0x1

    .line 20
    const/16 v7, 0x10

    .line 21
    .line 22
    invoke-direct {v4, v6, v7, v5}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    iput-object v4, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->x:Lׅ/oy;

    .line 26
    .line 27
    new-instance v4, Landroid/graphics/Paint;

    .line 28
    .line 29
    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v4, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->y:Landroid/graphics/Paint;

    .line 33
    .line 34
    new-instance v5, Landroid/graphics/Paint;

    .line 35
    .line 36
    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v5, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->K:Landroid/graphics/Paint;

    .line 40
    .line 41
    new-instance v8, Landroid/graphics/Paint;

    .line 42
    .line 43
    invoke-direct {v8}, Landroid/graphics/Paint;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v8, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->H:Landroid/graphics/Paint;

    .line 47
    .line 48
    new-instance v9, Landroid/graphics/Paint;

    .line 49
    .line 50
    invoke-direct {v9}, Landroid/graphics/Paint;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v9, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->Р:Landroid/graphics/Paint;

    .line 54
    .line 55
    new-instance v10, Landroid/graphics/Path;

    .line 56
    .line 57
    invoke-direct {v10}, Landroid/graphics/Path;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object v10, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->P:Landroid/graphics/Path;

    .line 61
    .line 62
    new-instance v10, Landroid/graphics/Path;

    .line 63
    .line 64
    invoke-direct {v10}, Landroid/graphics/Path;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v10, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->р:Landroid/graphics/Path;

    .line 68
    .line 69
    new-instance v10, Landroid/graphics/Paint;

    .line 70
    .line 71
    invoke-direct {v10}, Landroid/graphics/Paint;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object v10, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->p:Landroid/graphics/Paint;

    .line 75
    .line 76
    new-instance v11, Landroid/graphics/Paint;

    .line 77
    .line 78
    invoke-direct {v11}, Landroid/graphics/Paint;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object v11, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->О:Landroid/graphics/Paint;

    .line 82
    .line 83
    new-instance v12, Landroid/graphics/Rect;

    .line 84
    .line 85
    invoke-direct {v12}, Landroid/graphics/Rect;-><init>()V

    .line 86
    .line 87
    .line 88
    iput-object v12, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 89
    .line 90
    iput-boolean v6, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->d:Z

    .line 91
    .line 92
    iput-boolean v6, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->e:Z

    .line 93
    .line 94
    sget-object v12, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 95
    .line 96
    iput-object v12, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->D:Lcom/auris/widget/MsgBus;

    .line 97
    .line 98
    sget-object v12, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 99
    .line 100
    iput-object v12, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->E:Lcom/auris/widget/StateBus;

    .line 101
    .line 102
    new-array v12, v3, [Lcom/auris/dsp/data/Band;

    .line 103
    .line 104
    iput-object v12, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 105
    .line 106
    const/4 v12, 0x4

    .line 107
    new-array v13, v12, [F

    .line 108
    .line 109
    iput-object v13, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->V:[F

    .line 110
    .line 111
    new-instance v13, Lׅ/К;

    .line 112
    .line 113
    const/4 v14, 0x4

    .line 114
    invoke-direct {v13, v14, v0}, Lׅ/К;-><init>(ILjava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    iput-object v13, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->g0:Lׅ/К;

    .line 118
    .line 119
    sget-object v13, Lׅ/wa1;->t:[I

    .line 120
    .line 121
    invoke-virtual {v1, v2, v13, v3, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    const/4 v2, 0x2

    .line 126
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 127
    .line 128
    .line 129
    move-result-object v13

    .line 130
    const/4 v14, 0x3

    .line 131
    const/high16 v15, -0x10000

    .line 132
    .line 133
    invoke-virtual {v1, v14, v15}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 134
    .line 135
    .line 136
    move-result v14

    .line 137
    iput v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->R:I

    .line 138
    .line 139
    invoke-virtual {v1, v12, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 140
    .line 141
    .line 142
    move-result v12

    .line 143
    iput v12, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->r:I

    .line 144
    .line 145
    const/4 v12, 0x5

    .line 146
    invoke-virtual {v1, v12, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 147
    .line 148
    .line 149
    move-result v12

    .line 150
    iput v12, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->I:I

    .line 151
    .line 152
    const/16 v14, 0x11

    .line 153
    .line 154
    invoke-virtual {v1, v14, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 155
    .line 156
    .line 157
    move-result v14

    .line 158
    invoke-static {v14, v6}, Ljava/lang/Math;->max(II)I

    .line 159
    .line 160
    .line 161
    move-result v14

    .line 162
    iput v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->J:I

    .line 163
    .line 164
    const/16 v14, 0xa

    .line 165
    .line 166
    invoke-virtual {v1, v14, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 167
    .line 168
    .line 169
    move-result v14

    .line 170
    const/16 v2, 0xb

    .line 171
    .line 172
    const/4 v7, 0x0

    .line 173
    invoke-virtual {v1, v2, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    const/16 p2, 0x0

    .line 178
    .line 179
    const/16 v7, 0xc

    .line 180
    .line 181
    const v15, -0x888889

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v7, v15}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 185
    .line 186
    .line 187
    move-result v7

    .line 188
    const/4 v15, 0x7

    .line 189
    const/high16 v6, 0x20ff0000

    .line 190
    .line 191
    invoke-virtual {v1, v15, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 192
    .line 193
    .line 194
    move-result v6

    .line 195
    iput v6, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->U:I

    .line 196
    .line 197
    const/16 v15, 0x12

    .line 198
    .line 199
    invoke-virtual {v1, v15, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 200
    .line 201
    .line 202
    move-result v15

    .line 203
    const/high16 v17, -0x1000000

    .line 204
    .line 205
    const v18, 0xffffff

    .line 206
    .line 207
    .line 208
    if-eqz v15, :cond_0

    .line 209
    .line 210
    and-int v6, v6, v18

    .line 211
    .line 212
    and-int v15, v15, v17

    .line 213
    .line 214
    or-int/2addr v6, v15

    .line 215
    iput v6, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->U:I

    .line 216
    .line 217
    :cond_0
    const/16 v15, 0x8

    .line 218
    .line 219
    const/high16 v3, -0x77010000

    .line 220
    .line 221
    invoke-virtual {v1, v15, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 222
    .line 223
    .line 224
    move-result v3

    .line 225
    const/16 v15, 0x13

    .line 226
    .line 227
    move/from16 v20, v3

    .line 228
    .line 229
    const/4 v3, 0x0

    .line 230
    invoke-virtual {v1, v15, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 231
    .line 232
    .line 233
    move-result v15

    .line 234
    if-eqz v15, :cond_1

    .line 235
    .line 236
    and-int v3, v20, v18

    .line 237
    .line 238
    and-int v15, v15, v17

    .line 239
    .line 240
    or-int/2addr v3, v15

    .line 241
    goto :goto_0

    .line 242
    :cond_1
    move/from16 v3, v20

    .line 243
    .line 244
    :goto_0
    const/4 v15, 0x6

    .line 245
    move/from16 v17, v7

    .line 246
    .line 247
    const/4 v7, 0x1

    .line 248
    invoke-virtual {v1, v15, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 249
    .line 250
    .line 251
    move-result v15

    .line 252
    iput v15, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->G:I

    .line 253
    .line 254
    const/16 v7, 0x9

    .line 255
    .line 256
    move-object/from16 v18, v9

    .line 257
    .line 258
    const/high16 v9, -0x10000

    .line 259
    .line 260
    invoke-virtual {v1, v7, v9}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 261
    .line 262
    .line 263
    move-result v7

    .line 264
    iput v7, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->s:I

    .line 265
    .line 266
    move/from16 v16, v14

    .line 267
    .line 268
    const/4 v7, 0x0

    .line 269
    const/4 v9, 0x1

    .line 270
    invoke-virtual {v1, v9, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 271
    .line 272
    .line 273
    move-result v14

    .line 274
    if-lez v14, :cond_2

    .line 275
    .line 276
    new-instance v9, Landroid/graphics/Path;

    .line 277
    .line 278
    invoke-direct {v9}, Landroid/graphics/Path;-><init>()V

    .line 279
    .line 280
    .line 281
    iput-object v9, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->N:Landroid/graphics/Path;

    .line 282
    .line 283
    iput v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->Q:I

    .line 284
    .line 285
    :cond_2
    const/16 v9, 0xd

    .line 286
    .line 287
    invoke-virtual {v1, v9, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 288
    .line 289
    .line 290
    move-result v9

    .line 291
    iput-boolean v9, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->l:Z

    .line 292
    .line 293
    invoke-virtual {v1, v7, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 294
    .line 295
    .line 296
    move-result v14

    .line 297
    iput v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->m:I

    .line 298
    .line 299
    if-eqz v13, :cond_7

    .line 300
    .line 301
    iget-object v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 302
    .line 303
    if-eq v13, v14, :cond_7

    .line 304
    .line 305
    if-eqz v14, :cond_4

    .line 306
    .line 307
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 308
    .line 309
    .line 310
    move-result v19

    .line 311
    if-eqz v19, :cond_3

    .line 312
    .line 313
    invoke-virtual {v14, v7, v7}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 314
    .line 315
    .line 316
    :cond_3
    const/4 v7, 0x0

    .line 317
    invoke-virtual {v14, v7}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v0, v14}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 321
    .line 322
    .line 323
    :cond_4
    iput-object v13, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 324
    .line 325
    invoke-virtual {v13, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 332
    .line 333
    .line 334
    move-result v7

    .line 335
    if-eqz v7, :cond_5

    .line 336
    .line 337
    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    .line 338
    .line 339
    .line 340
    move-result-object v7

    .line 341
    invoke-virtual {v13, v7}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 342
    .line 343
    .line 344
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 345
    .line 346
    .line 347
    move-result v7

    .line 348
    if-eqz v7, :cond_7

    .line 349
    .line 350
    invoke-virtual {v0}, Landroid/view/View;->getWindowVisibility()I

    .line 351
    .line 352
    .line 353
    move-result v7

    .line 354
    if-nez v7, :cond_6

    .line 355
    .line 356
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    .line 357
    .line 358
    .line 359
    move-result v7

    .line 360
    if-eqz v7, :cond_6

    .line 361
    .line 362
    const/4 v7, 0x1

    .line 363
    :goto_1
    const/4 v14, 0x0

    .line 364
    goto :goto_2

    .line 365
    :cond_6
    const/4 v7, 0x0

    .line 366
    goto :goto_1

    .line 367
    :goto_2
    invoke-virtual {v13, v7, v14}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 368
    .line 369
    .line 370
    :cond_7
    const/4 v7, 0x1

    .line 371
    invoke-virtual {v4, v7}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 372
    .line 373
    .line 374
    sget-object v13, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 375
    .line 376
    invoke-virtual {v4, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 377
    .line 378
    .line 379
    int-to-float v12, v12

    .line 380
    invoke-virtual {v4, v12}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 381
    .line 382
    .line 383
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 384
    .line 385
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v11, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v11, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v10, v7}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v10, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 398
    .line 399
    .line 400
    int-to-float v4, v15

    .line 401
    invoke-virtual {v10, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v10, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v8, v7}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v8, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 411
    .line 412
    .line 413
    cmpl-float v3, v2, p2

    .line 414
    .line 415
    if-eqz v3, :cond_8

    .line 416
    .line 417
    new-instance v3, Landroid/graphics/BlurMaskFilter;

    .line 418
    .line 419
    sget-object v4, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    .line 420
    .line 421
    invoke-direct {v3, v2, v4}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v8, v3}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 425
    .line 426
    .line 427
    :cond_8
    move/from16 v2, v16

    .line 428
    .line 429
    int-to-float v2, v2

    .line 430
    invoke-virtual {v8, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 431
    .line 432
    .line 433
    move-object/from16 v2, v18

    .line 434
    .line 435
    invoke-virtual {v2, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 436
    .line 437
    .line 438
    const/high16 v3, 0x3f800000    # 1.0f

    .line 439
    .line 440
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 441
    .line 442
    .line 443
    move/from16 v3, v17

    .line 444
    .line 445
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 446
    .line 447
    .line 448
    const/16 v2, 0xf

    .line 449
    .line 450
    const/4 v14, 0x0

    .line 451
    invoke-virtual {v1, v2, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 452
    .line 453
    .line 454
    move-result v2

    .line 455
    iput v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->v:I

    .line 456
    .line 457
    const/16 v2, 0x10

    .line 458
    .line 459
    invoke-virtual {v1, v2, v14}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    iput-boolean v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->w:Z

    .line 464
    .line 465
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    invoke-static {v2}, Lׅ/i41;->B(Landroid/content/Context;)Lׅ/i41;

    .line 470
    .line 471
    .line 472
    move-result-object v2

    .line 473
    iput-object v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->L:Lׅ/i41;

    .line 474
    .line 475
    const/16 v2, 0x16

    .line 476
    .line 477
    invoke-virtual {v1, v2, v14}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 478
    .line 479
    .line 480
    move-result v2

    .line 481
    iput v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->b0:I

    .line 482
    .line 483
    if-eqz v2, :cond_9

    .line 484
    .line 485
    const/16 v2, 0x15

    .line 486
    .line 487
    invoke-virtual {v1, v2, v14}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 488
    .line 489
    .line 490
    move-result v2

    .line 491
    iput v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->c0:I

    .line 492
    .line 493
    const/16 v2, 0x14

    .line 494
    .line 495
    invoke-virtual {v1, v2, v14}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 496
    .line 497
    .line 498
    move-result v2

    .line 499
    iput v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->d0:I

    .line 500
    .line 501
    const/16 v2, 0x17

    .line 502
    .line 503
    invoke-virtual {v1, v2, v14}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 504
    .line 505
    .line 506
    move-result v2

    .line 507
    iput v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->e0:I

    .line 508
    .line 509
    goto :goto_3

    .line 510
    :cond_9
    iput v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->e0:I

    .line 511
    .line 512
    iput v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->d0:I

    .line 513
    .line 514
    iput v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->c0:I

    .line 515
    .line 516
    :goto_3
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 517
    .line 518
    .line 519
    const/4 v7, 0x1

    .line 520
    invoke-virtual {v0, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 521
    .line 522
    .line 523
    if-nez v9, :cond_a

    .line 524
    .line 525
    iget-object v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 526
    .line 527
    if-eqz v1, :cond_a

    .line 528
    .line 529
    new-instance v1, Lׅ/e90;

    .line 530
    .line 531
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    invoke-direct {v1, v2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 536
    .line 537
    .line 538
    iput-object v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->W:Lׅ/e90;

    .line 539
    .line 540
    iget-object v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 541
    .line 542
    invoke-virtual {v1, v2}, Lcom/auris/widget/base/NonOverlappingView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 546
    .line 547
    .line 548
    :cond_a
    if-nez v9, :cond_b

    .line 549
    .line 550
    const/4 v7, 0x1

    .line 551
    invoke-virtual {v0, v7}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 552
    .line 553
    .line 554
    new-instance v1, Lׅ/b90;

    .line 555
    .line 556
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 557
    .line 558
    .line 559
    move-result-object v2

    .line 560
    invoke-direct {v1, v0, v2}, Lׅ/b90;-><init>(Lcom/auris/widget/player/FrequencyResponseScroller;Landroid/content/Context;)V

    .line 561
    .line 562
    .line 563
    iput-object v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->a0:Lׅ/b90;

    .line 564
    .line 565
    const/4 v2, 0x0

    .line 566
    invoke-virtual {v1, v7, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 567
    .line 568
    .line 569
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 570
    .line 571
    .line 572
    return-void

    .line 573
    :cond_b
    const/4 v2, 0x0

    .line 574
    const/4 v14, 0x0

    .line 575
    invoke-virtual {v0, v14}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 576
    .line 577
    .line 578
    const/4 v1, 0x2

    .line 579
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 580
    .line 581
    .line 582
    return-void
.end method

.method public static X(Ljava/lang/String;)[[F
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_6

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_3

    .line 11
    :cond_0
    const-string v1, ";"

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    array-length v1, p0

    .line 18
    const/4 v2, 0x4

    .line 19
    if-ge v1, v2, :cond_1

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_1
    new-array v0, v1, [F

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    new-array v3, v2, [F

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    :goto_0
    const/4 v7, 0x1

    .line 31
    if-ge v5, v1, :cond_5

    .line 32
    .line 33
    aget-object v8, p0, v5

    .line 34
    .line 35
    const-string v9, "="

    .line 36
    .line 37
    invoke-virtual {v8, v9, v2}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    array-length v9, v8

    .line 42
    if-ne v9, v2, :cond_4

    .line 43
    .line 44
    :try_start_0
    aget-object v9, v8, v7

    .line 45
    .line 46
    invoke-static {v9}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 47
    .line 48
    .line 49
    move-result v9
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    goto :goto_1

    .line 51
    :catch_0
    move-exception v9

    .line 52
    const-string v10, "FrequencyResponseScroller"

    .line 53
    .line 54
    const-string v11, ""

    .line 55
    .line 56
    invoke-static {v10, v11, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 57
    .line 58
    .line 59
    const/4 v9, 0x0

    .line 60
    :goto_1
    aget-object v8, v8, v4

    .line 61
    .line 62
    const-string v10, "bass"

    .line 63
    .line 64
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-eqz v10, :cond_2

    .line 69
    .line 70
    aput v9, v3, v4

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    const-string v10, "treble"

    .line 74
    .line 75
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v10

    .line 79
    if-eqz v10, :cond_3

    .line 80
    .line 81
    aput v9, v3, v7

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    const-string v7, "preamp"

    .line 85
    .line 86
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-nez v7, :cond_4

    .line 91
    .line 92
    add-int/lit8 v7, v6, 0x1

    .line 93
    .line 94
    aput v9, v0, v6

    .line 95
    .line 96
    move v6, v7

    .line 97
    :cond_4
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_5
    new-array p0, v6, [F

    .line 101
    .line 102
    invoke-static {v0, v4, p0, v4, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 103
    .line 104
    .line 105
    new-array v0, v2, [[F

    .line 106
    .line 107
    aput-object p0, v0, v4

    .line 108
    .line 109
    aput-object v3, v0, v7

    .line 110
    .line 111
    :cond_6
    :goto_3
    return-object v0
.end method


# virtual methods
.method public final A()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->a0:Lׅ/b90;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->invalidate()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final B(I)V
    .locals 3

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->i:I

    .line 6
    .line 7
    iget v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->j:I

    .line 8
    .line 9
    sub-int/2addr v0, v1

    .line 10
    if-le p1, v0, :cond_1

    .line 11
    .line 12
    move p1, v0

    .line 13
    :cond_1
    :goto_0
    iget v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 14
    .line 15
    sub-int/2addr v0, p1

    .line 16
    iput p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->a:Lcom/auris/widget/base/FastLayout;

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {v1, p1, v0}, Landroid/view/View;->scrollTo(II)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->с:Lׅ/qo1;

    .line 31
    .line 32
    if-eqz p1, :cond_3

    .line 33
    .line 34
    int-to-float v0, v0

    .line 35
    const/4 v1, 0x0

    .line 36
    const/4 v2, 0x1

    .line 37
    invoke-interface {p1, v0, v1, v2}, Lׅ/qo1;->В(FFZ)V

    .line 38
    .line 39
    .line 40
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->В()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final C(FZ)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 3
    .line 4
    invoke-static {p1, v0, v1}, Lcom/auris/utils/Utils;->y(FFF)F

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iput p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->f:F

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iput p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->g:F

    .line 14
    .line 15
    :goto_0
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->e:Z

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final H(I)I
    .locals 3

    .line 1
    const v0, 0xffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->R:I

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->V:[F

    .line 11
    .line 12
    invoke-static {p1, v0}, Lcom/auris/utils/AUtils;->Х(I[F)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    aget v1, v0, p1

    .line 17
    .line 18
    const/high16 v2, 0x40000000    # 2.0f

    .line 19
    .line 20
    mul-float v1, v1, v2

    .line 21
    .line 22
    aput v1, v0, p1

    .line 23
    .line 24
    const/4 p1, 0x2

    .line 25
    aget v1, v0, p1

    .line 26
    .line 27
    mul-float v1, v1, v2

    .line 28
    .line 29
    aput v1, v0, p1

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auris/utils/AUtils;->j([F)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1
.end method

.method public final K(I)I
    .locals 3

    .line 1
    const v0, 0xffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->U:I

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->V:[F

    .line 11
    .line 12
    invoke-static {p1, v0}, Lcom/auris/utils/AUtils;->Х(I[F)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    aget v1, v0, p1

    .line 17
    .line 18
    const/high16 v2, 0x40000000    # 2.0f

    .line 19
    .line 20
    mul-float v1, v1, v2

    .line 21
    .line 22
    aput v1, v0, p1

    .line 23
    .line 24
    const/4 p1, 0x2

    .line 25
    aget v1, v0, p1

    .line 26
    .line 27
    mul-float v1, v1, v2

    .line 28
    .line 29
    aput v1, v0, p1

    .line 30
    .line 31
    const/4 p1, 0x3

    .line 32
    const/high16 v1, 0x3f000000    # 0.5f

    .line 33
    .line 34
    aput v1, v0, p1

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auris/utils/AUtils;->j([F)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    return p1
.end method

.method public final O()J
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final P([Lcom/auris/dsp/data/Band;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_9

    .line 4
    .line 5
    array-length v2, p1

    .line 6
    const/4 v3, 0x2

    .line 7
    if-lt v2, v3, :cond_9

    .line 8
    .line 9
    aget-object v2, p1, v0

    .line 10
    .line 11
    iget v2, v2, Lcom/auris/dsp/data/Band;->X:F

    .line 12
    .line 13
    invoke-virtual {p0, v2, v1}, Lcom/auris/widget/player/FrequencyResponseScroller;->C(FZ)V

    .line 14
    .line 15
    .line 16
    aget-object v2, p1, v1

    .line 17
    .line 18
    iget v2, v2, Lcom/auris/dsp/data/Band;->X:F

    .line 19
    .line 20
    invoke-virtual {p0, v2, v0}, Lcom/auris/widget/player/FrequencyResponseScroller;->C(FZ)V

    .line 21
    .line 22
    .line 23
    iget v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->f:F

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    cmpl-float v2, v2, v4

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    iget v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->g:F

    .line 31
    .line 32
    cmpl-float v2, v2, v4

    .line 33
    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v2, 0x0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 40
    :goto_1
    invoke-virtual {p0, v2}, Lcom/auris/widget/player/FrequencyResponseScroller;->o(Z)V

    .line 41
    .line 42
    .line 43
    iget-boolean v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->u:Z

    .line 44
    .line 45
    if-eq v2, v1, :cond_2

    .line 46
    .line 47
    iput-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->u:Z

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 50
    .line 51
    .line 52
    :cond_2
    iget-boolean v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->l:Z

    .line 53
    .line 54
    if-eqz v2, :cond_8

    .line 55
    .line 56
    array-length v2, p1

    .line 57
    sub-int/2addr v2, v3

    .line 58
    const/16 v4, 0x20

    .line 59
    .line 60
    if-le v2, v4, :cond_8

    .line 61
    .line 62
    array-length v2, p1

    .line 63
    sub-int/2addr v2, v3

    .line 64
    if-le v2, v4, :cond_8

    .line 65
    .line 66
    sget-object v2, Lcom/auris/widget/player/FrequencyResponseScroller;->h0:Lׅ/pr;

    .line 67
    .line 68
    if-nez v2, :cond_3

    .line 69
    .line 70
    new-instance v2, Lׅ/pr;

    .line 71
    .line 72
    const/4 v5, -0x1

    .line 73
    invoke-direct {v2, v4, v5, v5}, Lׅ/pr;-><init>(III)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v4, v5, v5, v1}, Lׅ/pr;->А(IIIZ)[Lcom/auris/dsp/data/Band;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iput-object v1, v2, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 81
    .line 82
    sput-object v2, Lcom/auris/widget/player/FrequencyResponseScroller;->h0:Lׅ/pr;

    .line 83
    .line 84
    :cond_3
    sget-object v1, Lcom/auris/widget/player/FrequencyResponseScroller;->i0:[I

    .line 85
    .line 86
    if-nez v1, :cond_4

    .line 87
    .line 88
    new-array v1, v4, [I

    .line 89
    .line 90
    sput-object v1, Lcom/auris/widget/player/FrequencyResponseScroller;->i0:[I

    .line 91
    .line 92
    :cond_4
    sget-object v1, Lcom/auris/widget/player/FrequencyResponseScroller;->j0:[F

    .line 93
    .line 94
    if-nez v1, :cond_5

    .line 95
    .line 96
    new-array v1, v4, [F

    .line 97
    .line 98
    sput-object v1, Lcom/auris/widget/player/FrequencyResponseScroller;->j0:[F

    .line 99
    .line 100
    :cond_5
    array-length v1, p1

    .line 101
    sub-int/2addr v1, v3

    .line 102
    sget-object v2, Lcom/auris/widget/player/FrequencyResponseScroller;->j0:[F

    .line 103
    .line 104
    array-length v2, v2

    .line 105
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    const/4 v2, 0x0

    .line 110
    :goto_2
    if-ge v2, v1, :cond_7

    .line 111
    .line 112
    add-int/lit8 v4, v2, 0x2

    .line 113
    .line 114
    aget-object v4, p1, v4

    .line 115
    .line 116
    if-eqz v4, :cond_6

    .line 117
    .line 118
    sget-object v5, Lcom/auris/widget/player/FrequencyResponseScroller;->i0:[I

    .line 119
    .line 120
    invoke-virtual {v4}, Lcom/auris/dsp/data/Band;->B()I

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    aput v6, v5, v2

    .line 125
    .line 126
    sget-object v5, Lcom/auris/widget/player/FrequencyResponseScroller;->j0:[F

    .line 127
    .line 128
    iget v4, v4, Lcom/auris/dsp/data/Band;->X:F

    .line 129
    .line 130
    aput v4, v5, v2

    .line 131
    .line 132
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_7
    sget-object v2, Lcom/auris/widget/player/FrequencyResponseScroller;->h0:Lׅ/pr;

    .line 136
    .line 137
    iget-object v2, v2, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 138
    .line 139
    sget-object v4, Lcom/auris/widget/player/FrequencyResponseScroller;->i0:[I

    .line 140
    .line 141
    sget-object v5, Lcom/auris/widget/player/FrequencyResponseScroller;->j0:[F

    .line 142
    .line 143
    invoke-static {v4, v5, v1, v2}, Lׅ/vs;->C([I[FI[Lcom/auris/dsp/data/Band;)Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    if-eqz v1, :cond_8

    .line 148
    .line 149
    array-length p1, v2

    .line 150
    sub-int/2addr p1, v3

    .line 151
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 152
    .line 153
    .line 154
    move-object p1, v2

    .line 155
    :cond_8
    invoke-virtual {p0, p1, v3}, Lcom/auris/widget/player/FrequencyResponseScroller;->р([Lcom/auris/dsp/data/Band;I)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_9
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/FrequencyResponseScroller;->o(Z)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/FrequencyResponseScroller;->С(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->В()V

    .line 166
    .line 167
    .line 168
    iput-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->d:Z

    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 171
    .line 172
    .line 173
    return-void
.end method

.method public final awakenScrollBars()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->с:Lׅ/qo1;

    .line 2
    iget-object v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->b:Lׅ/ro1;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    if-eqz v0, :cond_3

    .line 3
    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget v3, v1, Lׅ/ro1;->A:I

    if-gez v0, :cond_0

    const/4 v0, 0x0

    :cond_0
    if-gez v3, :cond_1

    const/4 v3, 0x0

    .line 4
    :cond_1
    iput v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->j:I

    .line 5
    iput v3, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->i:I

    .line 6
    iget v0, v1, Lׅ/ro1;->Х:I

    .line 7
    iget v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    if-eq v1, v0, :cond_3

    .line 8
    iget-object v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->F:Lׅ/d90;

    if-eqz v1, :cond_2

    .line 9
    invoke-virtual {v1}, Lׅ/h5;->B()Lׅ/h5;

    .line 10
    :cond_2
    iput v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 12
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->В()V

    :cond_3
    return v2
.end method

.method public final awakenScrollBars(IZ)Z
    .locals 0

    .line 13
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->awakenScrollBars()Z

    const/4 p1, 0x0

    return p1
.end method

.method public final c(Lcom/auris/widget/StateBus;)V
    .locals 2

    .line 1
    const v0, 0x7f0d0106

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lcom/auris/widget/StateBus;->getFloatState(I)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const v1, 0x7f0d0107

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, v1}, Lcom/auris/widget/StateBus;->getFloatState(I)F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->f:F

    .line 16
    .line 17
    iput v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->g:F

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->e:Z

    .line 21
    .line 22
    const v0, 0x7f0d0108

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, v0}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->u:Z

    .line 30
    .line 31
    const v0, 0x7f0d0109

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v0}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iput-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->t:Z

    .line 39
    .line 40
    const v0, 0x7f0d047a

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v0}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, [Lcom/auris/dsp/data/Band;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-virtual {p0, p1, v0}, Lcom/auris/widget/player/FrequencyResponseScroller;->р([Lcom/auris/dsp/data/Band;I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->drawableHotspotChanged(FF)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-class v0, Lcom/auris/widget/player/FrequencyResponseScroller;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final jumpDrawablesToCurrentState()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auris/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final o(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->t:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->t:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->v:I

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v1, v0, Lcom/auris/widget/base/FastLayout;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    check-cast v0, Lcom/auris/widget/base/FastLayout;

    .line 22
    .line 23
    iget-object v1, v0, Lcom/auris/widget/base/FastLayout;->i:Ljava/lang/Object;

    .line 24
    .line 25
    iput-object v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->M:Lׅ/e01;

    .line 26
    .line 27
    if-ne v1, p0, :cond_0

    .line 28
    .line 29
    iput-object v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->M:Lׅ/e01;

    .line 30
    .line 31
    :cond_0
    iput-object p0, v0, Lcom/auris/widget/base/FastLayout;->i:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->a:Lcom/auris/widget/base/FastLayout;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iput-object v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->a:Lcom/auris/widget/base/FastLayout;

    .line 40
    .line 41
    :cond_2
    :goto_0
    iget-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->w:Z

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const v1, 0x7f0d0035

    .line 50
    .line 51
    .line 52
    invoke-static {v0, v1, p0}, Lcom/auris/widget/MsgBusHelper;->B(Landroid/content/Context;ILcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iput-object v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->D:Lcom/auris/widget/MsgBus;

    .line 57
    .line 58
    invoke-static {v0, v1}, Lcom/auris/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->E:Lcom/auris/widget/StateBus;

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/FrequencyResponseScroller;->c(Lcom/auris/widget/StateBus;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 2

    .line 1
    const p1, 0x7f0d00f1

    .line 2
    .line 3
    .line 4
    if-eq p2, p1, :cond_d

    .line 5
    .line 6
    const p1, 0x7f0d00f3

    .line 7
    .line 8
    .line 9
    if-ne p2, p1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_0
    const p1, 0x7f0d00f8

    .line 14
    .line 15
    .line 16
    const/4 p5, 0x0

    .line 17
    const/high16 v0, 0x3f800000    # 1.0f

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-ne p2, p1, :cond_3

    .line 21
    .line 22
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iget-boolean p2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->S:Z

    .line 27
    .line 28
    if-eqz p2, :cond_1

    .line 29
    .line 30
    if-ltz p3, :cond_2

    .line 31
    .line 32
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 33
    .line 34
    array-length p1, p1

    .line 35
    if-ge p3, p1, :cond_2

    .line 36
    .line 37
    iput-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->d:Z

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object p2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->A:[F

    .line 41
    .line 42
    if-ltz p3, :cond_2

    .line 43
    .line 44
    array-length p4, p2

    .line 45
    if-ge p3, p4, :cond_2

    .line 46
    .line 47
    invoke-static {p1, p5, v0}, Lcom/auris/utils/Utils;->y(FFF)F

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    sub-float/2addr v0, p1

    .line 52
    aput v0, p2, p3

    .line 53
    .line 54
    iput-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->d:Z

    .line 55
    .line 56
    :cond_2
    :goto_0
    iget-boolean p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->d:Z

    .line 57
    .line 58
    if-eqz p1, :cond_c

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    const p1, 0x7f0d046d

    .line 65
    .line 66
    .line 67
    if-ne p2, p1, :cond_4

    .line 68
    .line 69
    iget-boolean p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->S:Z

    .line 70
    .line 71
    if-eqz p1, :cond_c

    .line 72
    .line 73
    if-ltz p3, :cond_c

    .line 74
    .line 75
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 76
    .line 77
    array-length p1, p1

    .line 78
    if-ge p3, p1, :cond_c

    .line 79
    .line 80
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->x:Lׅ/oy;

    .line 81
    .line 82
    iget-object p2, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p2, [Lׅ/c90;

    .line 85
    .line 86
    aget-object p2, p2, p3

    .line 87
    .line 88
    invoke-virtual {p0, p4}, Lcom/auris/widget/player/FrequencyResponseScroller;->H(I)I

    .line 89
    .line 90
    .line 91
    move-result p5

    .line 92
    iput p5, p2, Lׅ/c90;->А:I

    .line 93
    .line 94
    iget-object p1, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p1, [Lׅ/c90;

    .line 97
    .line 98
    aget-object p1, p1, p3

    .line 99
    .line 100
    invoke-virtual {p0, p4}, Lcom/auris/widget/player/FrequencyResponseScroller;->K(I)I

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    iput p2, p1, Lׅ/c90;->A:I

    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_4
    const p1, 0x7f0d046e

    .line 111
    .line 112
    .line 113
    if-eq p2, p1, :cond_b

    .line 114
    .line 115
    const p1, 0x7f0d046c

    .line 116
    .line 117
    .line 118
    if-eq p2, p1, :cond_b

    .line 119
    .line 120
    const p1, 0x7f0d046b

    .line 121
    .line 122
    .line 123
    if-ne p2, p1, :cond_5

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_5
    const p1, 0x7f0d00f6

    .line 127
    .line 128
    .line 129
    if-ne p2, p1, :cond_7

    .line 130
    .line 131
    const p1, 0x7f0d0106

    .line 132
    .line 133
    .line 134
    if-ne p3, p1, :cond_6

    .line 135
    .line 136
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    invoke-static {p1, p5, v0}, Lcom/auris/utils/Utils;->y(FFF)F

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    iput p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->f:F

    .line 145
    .line 146
    iput-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->e:Z

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_6
    const p1, 0x7f0d0107

    .line 153
    .line 154
    .line 155
    if-ne p3, p1, :cond_c

    .line 156
    .line 157
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    invoke-static {p1, p5, v0}, Lcom/auris/utils/Utils;->y(FFF)F

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    iput p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->g:F

    .line 166
    .line 167
    iput-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->e:Z

    .line 168
    .line 169
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_7
    const p1, 0x7f0d00f7

    .line 174
    .line 175
    .line 176
    if-ne p2, p1, :cond_c

    .line 177
    .line 178
    const p1, 0x7f0d0108

    .line 179
    .line 180
    .line 181
    const/4 p2, 0x0

    .line 182
    if-ne p3, p1, :cond_9

    .line 183
    .line 184
    if-ne p4, v1, :cond_8

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_8
    const/4 v1, 0x0

    .line 188
    :goto_1
    iget-boolean p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->u:Z

    .line 189
    .line 190
    if-eq p1, v1, :cond_c

    .line 191
    .line 192
    iput-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->u:Z

    .line 193
    .line 194
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_9
    const p1, 0x7f0d0109

    .line 199
    .line 200
    .line 201
    if-ne p3, p1, :cond_c

    .line 202
    .line 203
    if-ne p4, v1, :cond_a

    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_a
    const/4 v1, 0x0

    .line 207
    :goto_2
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/FrequencyResponseScroller;->o(Z)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :cond_b
    :goto_3
    iget-boolean p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->S:Z

    .line 212
    .line 213
    if-eqz p1, :cond_c

    .line 214
    .line 215
    if-ltz p3, :cond_c

    .line 216
    .line 217
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 218
    .line 219
    array-length p1, p1

    .line 220
    if-ge p3, p1, :cond_c

    .line 221
    .line 222
    iput-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->d:Z

    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 225
    .line 226
    .line 227
    :cond_c
    return-void

    .line 228
    :cond_d
    :goto_4
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->E:Lcom/auris/widget/StateBus;

    .line 229
    .line 230
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/FrequencyResponseScroller;->c(Lcom/auris/widget/StateBus;)V

    .line 231
    .line 232
    .line 233
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->w:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->D:Lcom/auris/widget/MsgBus;

    .line 6
    .line 7
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->D:Lcom/auris/widget/MsgBus;

    .line 13
    .line 14
    sget-object v0, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->E:Lcom/auris/widget/StateBus;

    .line 17
    .line 18
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->a0:Lׅ/b90;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/FrequencyResponseScroller;->А(Landroid/graphics/Canvas;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->l:Z

    .line 5
    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x17

    .line 11
    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    const-class v0, Lcom/auris/widget/player/FrequencyResponseScroller;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->i:I

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    if-lez v0, :cond_1

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v2, 0x0

    .line 31
    :goto_0
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setScrollable(Z)V

    .line 32
    .line 33
    .line 34
    iget v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setScrollX(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityRecord;->setScrollY(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollX(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollY(I)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x17

    .line 7
    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    const-class v2, Lcom/auris/widget/player/FrequencyResponseScroller;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->i:I

    .line 20
    .line 21
    iget-boolean v3, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->l:Z

    .line 22
    .line 23
    if-nez v3, :cond_2

    .line 24
    .line 25
    if-lez v2, :cond_2

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    invoke-virtual {p1, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    iget v4, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 38
    .line 39
    if-lez v4, :cond_1

    .line 40
    .line 41
    sget-object v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_BACKWARD:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 42
    .line 43
    invoke-virtual {p1, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 44
    .line 45
    .line 46
    if-lt v0, v1, :cond_1

    .line 47
    .line 48
    invoke-static {}, Lׅ/l;->x()Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {p1, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    if-eqz v3, :cond_2

    .line 56
    .line 57
    iget v3, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 58
    .line 59
    if-ge v3, v2, :cond_2

    .line 60
    .line 61
    sget-object v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_FORWARD:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 62
    .line 63
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 64
    .line 65
    .line 66
    if-lt v0, v1, :cond_2

    .line 67
    .line 68
    invoke-static {}, Lׅ/l;->y()Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->a0:Lׅ/b90;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sub-int/2addr p4, p2

    .line 6
    sub-int/2addr p5, p3

    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p1, p2, p2, p4, p5}, Landroid/view/View;->layout(IIII)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->a:Lcom/auris/widget/base/FastLayout;

    .line 2
    .line 3
    if-eqz p2, :cond_5

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    if-ne p1, p2, :cond_2

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-lez p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    iget p2, p2, Lcom/auris/widget/base/FastLayout;->B:I

    .line 17
    .line 18
    if-lez p2, :cond_1

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_1
    :goto_1
    const/4 p2, 0x0

    .line 22
    goto :goto_2

    .line 23
    :cond_2
    const/4 p1, 0x0

    .line 24
    goto :goto_1

    .line 25
    :goto_2
    if-gez p1, :cond_3

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    :cond_3
    if-gez p2, :cond_4

    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_4
    move p3, p2

    .line 32
    :goto_3
    iput p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->j:I

    .line 33
    .line 34
    iput p3, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->i:I

    .line 35
    .line 36
    :cond_5
    return-void
.end method

.method public final onMeasure(II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    add-int/2addr v2, v0

    .line 19
    invoke-static {v1, p1}, Landroid/view/View;->resolveSize(II)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-static {v2, p2}, Landroid/view/View;->resolveSize(II)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 8

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->N:Landroid/graphics/Path;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 9
    .line 10
    .line 11
    int-to-float v3, p1

    .line 12
    int-to-float v4, p2

    .line 13
    iget p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->Q:I

    .line 14
    .line 15
    int-to-float v5, p1

    .line 16
    sget-object v7, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    move v6, v5

    .line 21
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Path;->addRoundRect(FFFFFFLandroid/graphics/Path$Direction;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    iput-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->В()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->l:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-super/range {p0 .. p1}, Landroid/view/ViewGroup;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    return v1

    .line 12
    :cond_0
    iget-boolean v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->z:Z

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    invoke-super/range {p0 .. p1}, Landroid/view/ViewGroup;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    return v1

    .line 21
    :cond_1
    iget-object v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->F:Lׅ/d90;

    .line 22
    .line 23
    iget-object v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->с:Lׅ/qo1;

    .line 24
    .line 25
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    iget-object v4, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->L:Lׅ/i41;

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v6, 0x1

    .line 33
    if-eqz v3, :cond_9

    .line 34
    .line 35
    if-eq v3, v6, :cond_6

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    if-eq v3, v2, :cond_2

    .line 39
    .line 40
    const/4 v1, 0x3

    .line 41
    if-eq v3, v1, :cond_6

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->isPressed()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_5

    .line 49
    .line 50
    if-eqz v1, :cond_4

    .line 51
    .line 52
    invoke-virtual {v1}, Lׅ/h5;->A()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_4

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 67
    .line 68
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    iget v4, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->n:F

    .line 73
    .line 74
    sub-float/2addr v3, v4

    .line 75
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    const/high16 v4, 0x40800000    # 4.0f

    .line 80
    .line 81
    mul-float v2, v2, v4

    .line 82
    .line 83
    cmpg-float v2, v3, v2

    .line 84
    .line 85
    if-gez v2, :cond_3

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    invoke-virtual {v1, v6, v6}, Lׅ/h5;->Н(ZZ)Lׅ/h5;

    .line 89
    .line 90
    .line 91
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    iput v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->n:F

    .line 96
    .line 97
    iget v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 98
    .line 99
    iput v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->q:I

    .line 100
    .line 101
    return v6

    .line 102
    :cond_4
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    invoke-virtual {v0, v1, v2}, Lcom/auris/widget/player/FrequencyResponseScroller;->drawableHotspotChanged(FF)V

    .line 111
    .line 112
    .line 113
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    iget v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->n:F

    .line 118
    .line 119
    sub-float/2addr v1, v2

    .line 120
    iget v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->q:I

    .line 121
    .line 122
    iget v3, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->k:F

    .line 123
    .line 124
    div-float/2addr v1, v3

    .line 125
    float-to-int v1, v1

    .line 126
    add-int/2addr v2, v1

    .line 127
    invoke-virtual {v0, v2}, Lcom/auris/widget/player/FrequencyResponseScroller;->B(I)V

    .line 128
    .line 129
    .line 130
    :cond_5
    :goto_0
    return v6

    .line 131
    :cond_6
    invoke-virtual {v0}, Landroid/view/View;->isPressed()Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-eqz v1, :cond_7

    .line 136
    .line 137
    invoke-virtual {v0, v5}, Landroid/view/View;->setPressed(Z)V

    .line 138
    .line 139
    .line 140
    :cond_7
    if-eqz v4, :cond_8

    .line 141
    .line 142
    invoke-virtual {v4}, Lׅ/i41;->В()V

    .line 143
    .line 144
    .line 145
    :cond_8
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-interface {v1, v5}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 150
    .line 151
    .line 152
    return v6

    .line 153
    :cond_9
    if-eqz v1, :cond_a

    .line 154
    .line 155
    invoke-virtual {v1}, Lׅ/h5;->B()Lׅ/h5;

    .line 156
    .line 157
    .line 158
    :cond_a
    if-eqz v4, :cond_b

    .line 159
    .line 160
    invoke-virtual {v4}, Lׅ/i41;->А()V

    .line 161
    .line 162
    .line 163
    :cond_b
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-interface {v1, v6}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 168
    .line 169
    .line 170
    if-eqz v2, :cond_c

    .line 171
    .line 172
    invoke-interface {v2}, Lׅ/qo1;->D0()Lׅ/w71;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    instance-of v2, v1, Lׅ/hc;

    .line 177
    .line 178
    if-eqz v2, :cond_c

    .line 179
    .line 180
    check-cast v1, Lׅ/hc;

    .line 181
    .line 182
    invoke-virtual {v1}, Lׅ/hc;->x()V

    .line 183
    .line 184
    .line 185
    :cond_c
    iget-boolean v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->z:Z

    .line 186
    .line 187
    if-eqz v1, :cond_d

    .line 188
    .line 189
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    float-to-int v1, v1

    .line 194
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    float-to-int v2, v2

    .line 199
    iget-object v3, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 200
    .line 201
    invoke-virtual {v3, v1, v2}, Landroid/graphics/Rect;->contains(II)Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    goto :goto_1

    .line 206
    :cond_d
    const/4 v1, 0x0

    .line 207
    :goto_1
    if-eqz v1, :cond_e

    .line 208
    .line 209
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    invoke-virtual {v0, v1, v2}, Lcom/auris/widget/player/FrequencyResponseScroller;->drawableHotspotChanged(FF)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0, v6}, Landroid/view/View;->setPressed(Z)V

    .line 221
    .line 222
    .line 223
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    iput v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->n:F

    .line 228
    .line 229
    iget v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 230
    .line 231
    iput v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->q:I

    .line 232
    .line 233
    return v6

    .line 234
    :cond_e
    iget-boolean v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->z:Z

    .line 235
    .line 236
    if-eqz v1, :cond_13

    .line 237
    .line 238
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    int-to-float v2, v2

    .line 247
    const/4 v3, 0x0

    .line 248
    invoke-static {v1, v3, v2}, Lcom/auris/utils/Utils;->H(FFF)F

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    const/high16 v2, 0x3f800000    # 1.0f

    .line 253
    .line 254
    invoke-static {v1, v3, v2}, Lcom/auris/utils/Utils;->y(FFF)F

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    const v4, 0x3dcccccd    # 0.1f

    .line 259
    .line 260
    .line 261
    cmpg-float v4, v1, v4

    .line 262
    .line 263
    if-gez v4, :cond_f

    .line 264
    .line 265
    const/4 v2, 0x0

    .line 266
    goto :goto_2

    .line 267
    :cond_f
    const v4, 0x3f666666    # 0.9f

    .line 268
    .line 269
    .line 270
    cmpl-float v4, v1, v4

    .line 271
    .line 272
    if-lez v4, :cond_10

    .line 273
    .line 274
    goto :goto_2

    .line 275
    :cond_10
    move v2, v1

    .line 276
    :goto_2
    iget v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->i:I

    .line 277
    .line 278
    iget v4, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->j:I

    .line 279
    .line 280
    sub-int/2addr v1, v4

    .line 281
    int-to-float v1, v1

    .line 282
    invoke-static {v2, v3, v1}, Lcom/auris/utils/Utils;->p(FFF)F

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    iget-object v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->F:Lׅ/d90;

    .line 291
    .line 292
    if-nez v2, :cond_11

    .line 293
    .line 294
    new-instance v2, Lׅ/d90;

    .line 295
    .line 296
    invoke-direct {v2, v0}, Lׅ/d90;-><init>(Lcom/auris/widget/player/FrequencyResponseScroller;)V

    .line 297
    .line 298
    .line 299
    iput-object v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->F:Lׅ/d90;

    .line 300
    .line 301
    new-instance v3, Landroid/view/animation/DecelerateInterpolator;

    .line 302
    .line 303
    const/high16 v4, 0x40000000    # 2.0f

    .line 304
    .line 305
    invoke-direct {v3, v4}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 306
    .line 307
    .line 308
    iput-object v3, v2, Lׅ/h5;->B:Landroid/animation/TimeInterpolator;

    .line 309
    .line 310
    :cond_11
    move-object v7, v2

    .line 311
    iput-boolean v5, v7, Lׅ/d90;->p:Z

    .line 312
    .line 313
    invoke-virtual {v7}, Lׅ/h5;->A()Z

    .line 314
    .line 315
    .line 316
    move-result v2

    .line 317
    if-eqz v2, :cond_12

    .line 318
    .line 319
    invoke-virtual {v7}, Lׅ/h5;->B()Lׅ/h5;

    .line 320
    .line 321
    .line 322
    :cond_12
    iput-boolean v6, v7, Lׅ/d90;->p:Z

    .line 323
    .line 324
    iget v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 325
    .line 326
    int-to-float v3, v2

    .line 327
    iput v3, v7, Lׅ/d90;->P:F

    .line 328
    .line 329
    sub-int/2addr v1, v2

    .line 330
    int-to-float v1, v1

    .line 331
    iput v1, v7, Lׅ/d90;->р:F

    .line 332
    .line 333
    const/16 v16, 0x0

    .line 334
    .line 335
    const-wide/16 v17, 0x0

    .line 336
    .line 337
    const-wide/16 v8, 0x15e

    .line 338
    .line 339
    const/4 v10, 0x1

    .line 340
    const/4 v11, 0x1

    .line 341
    const-wide/16 v12, 0x0

    .line 342
    .line 343
    const-wide/high16 v14, 0x3ff0000000000000L    # 1.0

    .line 344
    .line 345
    invoke-virtual/range {v7 .. v18}, Lׅ/h5;->Х(JZZDDZJ)Lׅ/h5;

    .line 346
    .line 347
    .line 348
    :cond_13
    invoke-virtual {v0, v6}, Landroid/view/View;->setPressed(Z)V

    .line 349
    .line 350
    .line 351
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 352
    .line 353
    .line 354
    move-result v1

    .line 355
    iput v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->n:F

    .line 356
    .line 357
    iget v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 358
    .line 359
    iput v1, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->q:I

    .line 360
    .line 361
    return v6
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :goto_0
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, p2, p1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final p([F[F)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    array-length v1, p1

    .line 5
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/FrequencyResponseScroller;->С(I)V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->A:[F

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    if-ge v3, v1, :cond_1

    .line 12
    .line 13
    aget v4, p1, v3

    .line 14
    .line 15
    const/high16 v5, 0x3f800000    # 1.0f

    .line 16
    .line 17
    add-float/2addr v4, v5

    .line 18
    const/high16 v6, 0x40000000    # 2.0f

    .line 19
    .line 20
    div-float/2addr v4, v6

    .line 21
    sub-float/2addr v5, v4

    .line 22
    aput v5, v2, v3

    .line 23
    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/FrequencyResponseScroller;->С(I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    const/4 p1, 0x1

    .line 31
    iput-boolean p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->d:Z

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 34
    .line 35
    .line 36
    array-length v1, p2

    .line 37
    const/4 v2, 0x2

    .line 38
    if-lt v1, v2, :cond_3

    .line 39
    .line 40
    aget v1, p2, v0

    .line 41
    .line 42
    invoke-virtual {p0, v1, p1}, Lcom/auris/widget/player/FrequencyResponseScroller;->C(FZ)V

    .line 43
    .line 44
    .line 45
    aget v1, p2, p1

    .line 46
    .line 47
    invoke-virtual {p0, v1, v0}, Lcom/auris/widget/player/FrequencyResponseScroller;->C(FZ)V

    .line 48
    .line 49
    .line 50
    aget v1, p2, v0

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    cmpl-float v1, v1, v2

    .line 54
    .line 55
    if-lez v1, :cond_2

    .line 56
    .line 57
    aget p2, p2, p1

    .line 58
    .line 59
    cmpl-float p2, p2, v2

    .line 60
    .line 61
    if-lez p2, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/FrequencyResponseScroller;->o(Z)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/FrequencyResponseScroller;->o(Z)V

    .line 68
    .line 69
    .line 70
    :cond_3
    :goto_1
    iget-boolean p2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->u:Z

    .line 71
    .line 72
    if-eq p2, p1, :cond_4

    .line 73
    .line 74
    iput-boolean p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->u:Z

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 77
    .line 78
    .line 79
    :cond_4
    return-void
.end method

.method public final performAccessibilityAction(ILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->performAccessibilityAction(ILandroid/os/Bundle;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public final setHorizontalScrollBarEnabled(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setVerticalScrollBarEnabled(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method public final x(Lcom/auris/widget/base/FastLayout;IIII)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->M:Lׅ/e01;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v3, p3

    .line 8
    move v4, p4

    .line 9
    move v5, p5

    .line 10
    invoke-interface/range {v0 .. v5}, Lׅ/e01;->x(Lcom/auris/widget/base/FastLayout;IIII)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->a:Lcom/auris/widget/base/FastLayout;

    .line 14
    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    if-ne v1, p1, :cond_2

    .line 18
    .line 19
    iget p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 20
    .line 21
    if-eq p1, v2, :cond_2

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->F:Lׅ/d90;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Lׅ/h5;->B()Lׅ/h5;

    .line 28
    .line 29
    .line 30
    :cond_1
    iput v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->В()V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method public final y(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final А(Landroid/graphics/Canvas;)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-boolean v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->d:Z

    .line 6
    .line 7
    iget-boolean v3, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->l:Z

    .line 8
    .line 9
    iget v7, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->I:I

    .line 10
    .line 11
    iget v4, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->m:I

    .line 12
    .line 13
    iget-object v8, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->x:Lׅ/oy;

    .line 14
    .line 15
    iget-object v9, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->y:Landroid/graphics/Paint;

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    const/4 v12, 0x0

    .line 19
    if-eqz v2, :cond_d

    .line 20
    .line 21
    iget-boolean v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->S:Z

    .line 22
    .line 23
    const/4 v6, 0x0

    .line 24
    if-eqz v2, :cond_7

    .line 25
    .line 26
    iget-object v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 27
    .line 28
    array-length v2, v2

    .line 29
    if-eqz v3, :cond_4

    .line 30
    .line 31
    const/16 v13, 0xa

    .line 32
    .line 33
    if-le v2, v13, :cond_4

    .line 34
    .line 35
    const/4 v14, 0x0

    .line 36
    const/4 v15, 0x0

    .line 37
    :goto_0
    if-ge v14, v2, :cond_2

    .line 38
    .line 39
    const/high16 v16, 0x40000000    # 2.0f

    .line 40
    .line 41
    iget-object v11, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 42
    .line 43
    aget-object v11, v11, v14

    .line 44
    .line 45
    iget v11, v11, Lcom/auris/dsp/data/Band;->X:F

    .line 46
    .line 47
    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    .line 48
    .line 49
    .line 50
    move-result v11

    .line 51
    cmpl-float v11, v11, v16

    .line 52
    .line 53
    if-ltz v11, :cond_0

    .line 54
    .line 55
    iget-object v11, v8, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v11, [Lׅ/c90;

    .line 58
    .line 59
    aget-object v11, v11, v14

    .line 60
    .line 61
    const/16 v17, 0x0

    .line 62
    .line 63
    iget-object v10, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 64
    .line 65
    aget-object v10, v10, v14

    .line 66
    .line 67
    invoke-virtual {v0, v11, v10}, Lcom/auris/widget/player/FrequencyResponseScroller;->Р(Lׅ/c90;Lcom/auris/dsp/data/Band;)Z

    .line 68
    .line 69
    .line 70
    move-result v10

    .line 71
    if-eqz v10, :cond_1

    .line 72
    .line 73
    add-int/lit8 v15, v15, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_0
    const/16 v17, 0x0

    .line 77
    .line 78
    :cond_1
    :goto_1
    add-int/lit8 v14, v14, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    const/high16 v16, 0x40000000    # 2.0f

    .line 82
    .line 83
    const/16 v17, 0x0

    .line 84
    .line 85
    if-ge v15, v13, :cond_5

    .line 86
    .line 87
    const/4 v10, 0x0

    .line 88
    :goto_2
    if-ge v10, v2, :cond_5

    .line 89
    .line 90
    iget-object v11, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 91
    .line 92
    aget-object v11, v11, v10

    .line 93
    .line 94
    iget v11, v11, Lcom/auris/dsp/data/Band;->X:F

    .line 95
    .line 96
    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    cmpg-float v11, v11, v16

    .line 101
    .line 102
    if-gez v11, :cond_3

    .line 103
    .line 104
    iget-object v11, v8, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v11, [Lׅ/c90;

    .line 107
    .line 108
    aget-object v11, v11, v10

    .line 109
    .line 110
    iget-object v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 111
    .line 112
    aget-object v14, v14, v10

    .line 113
    .line 114
    invoke-virtual {v0, v11, v14}, Lcom/auris/widget/player/FrequencyResponseScroller;->Р(Lׅ/c90;Lcom/auris/dsp/data/Band;)Z

    .line 115
    .line 116
    .line 117
    move-result v11

    .line 118
    if-eqz v11, :cond_3

    .line 119
    .line 120
    add-int/lit8 v15, v15, 0x1

    .line 121
    .line 122
    if-lt v15, v13, :cond_3

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_4
    const/high16 v16, 0x40000000    # 2.0f

    .line 129
    .line 130
    const/16 v17, 0x0

    .line 131
    .line 132
    const/4 v10, 0x0

    .line 133
    :goto_3
    if-ge v10, v2, :cond_5

    .line 134
    .line 135
    iget-object v11, v8, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v11, [Lׅ/c90;

    .line 138
    .line 139
    aget-object v11, v11, v10

    .line 140
    .line 141
    iget-object v13, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 142
    .line 143
    aget-object v13, v13, v10

    .line 144
    .line 145
    invoke-virtual {v0, v11, v13}, Lcom/auris/widget/player/FrequencyResponseScroller;->Р(Lׅ/c90;Lcom/auris/dsp/data/Band;)Z

    .line 146
    .line 147
    .line 148
    add-int/lit8 v10, v10, 0x1

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_5
    :goto_4
    iput-object v6, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 152
    .line 153
    invoke-virtual {v9, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 154
    .line 155
    .line 156
    :cond_6
    :goto_5
    const/4 v2, 0x0

    .line 157
    goto/16 :goto_9

    .line 158
    .line 159
    :cond_7
    const/high16 v16, 0x40000000    # 2.0f

    .line 160
    .line 161
    const/16 v17, 0x0

    .line 162
    .line 163
    iget v2, v8, Lׅ/oy;->A:I

    .line 164
    .line 165
    if-eq v2, v5, :cond_8

    .line 166
    .line 167
    goto/16 :goto_8

    .line 168
    .line 169
    :cond_8
    iget-object v2, v8, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 170
    .line 171
    check-cast v2, [Lׅ/c90;

    .line 172
    .line 173
    aget-object v2, v2, v17

    .line 174
    .line 175
    iget-object v2, v2, Lׅ/c90;->В:Landroid/graphics/Path;

    .line 176
    .line 177
    iget-object v10, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->A:[F

    .line 178
    .line 179
    array-length v11, v10

    .line 180
    if-gt v11, v5, :cond_9

    .line 181
    .line 182
    goto/16 :goto_8

    .line 183
    .line 184
    :cond_9
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 185
    .line 186
    .line 187
    move-result v13

    .line 188
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 189
    .line 190
    .line 191
    move-result v14

    .line 192
    sub-int/2addr v13, v14

    .line 193
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 194
    .line 195
    .line 196
    move-result v14

    .line 197
    sub-int/2addr v13, v14

    .line 198
    int-to-float v13, v13

    .line 199
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 200
    .line 201
    .line 202
    move-result v14

    .line 203
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 204
    .line 205
    .line 206
    move-result v15

    .line 207
    sub-int/2addr v14, v15

    .line 208
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 209
    .line 210
    .line 211
    move-result v15

    .line 212
    sub-int/2addr v14, v15

    .line 213
    sub-int/2addr v14, v7

    .line 214
    int-to-float v14, v14

    .line 215
    invoke-virtual {v2}, Landroid/graphics/Path;->rewind()V

    .line 216
    .line 217
    .line 218
    if-eq v4, v5, :cond_a

    .line 219
    .line 220
    add-int/lit8 v15, v11, -0x1

    .line 221
    .line 222
    int-to-float v15, v15

    .line 223
    div-float/2addr v13, v15

    .line 224
    aget v15, v10, v17

    .line 225
    .line 226
    mul-float v15, v15, v14

    .line 227
    .line 228
    invoke-virtual {v2, v12, v15}, Landroid/graphics/Path;->moveTo(FF)V

    .line 229
    .line 230
    .line 231
    add-float v18, v13, v12

    .line 232
    .line 233
    move/from16 v20, v15

    .line 234
    .line 235
    move/from16 v23, v18

    .line 236
    .line 237
    const/4 v15, 0x1

    .line 238
    :goto_6
    if-ge v15, v11, :cond_b

    .line 239
    .line 240
    aget v18, v10, v15

    .line 241
    .line 242
    mul-float v22, v18, v14

    .line 243
    .line 244
    div-float v18, v13, v16

    .line 245
    .line 246
    sub-float v18, v23, v18

    .line 247
    .line 248
    sub-float v19, v18, v12

    .line 249
    .line 250
    add-float v21, v18, v12

    .line 251
    .line 252
    move/from16 v24, v22

    .line 253
    .line 254
    move-object/from16 v18, v2

    .line 255
    .line 256
    invoke-virtual/range {v18 .. v24}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 257
    .line 258
    .line 259
    add-float v23, v23, v13

    .line 260
    .line 261
    add-int/lit8 v15, v15, 0x1

    .line 262
    .line 263
    move/from16 v20, v22

    .line 264
    .line 265
    goto :goto_6

    .line 266
    :cond_a
    add-int/lit8 v15, v11, -0x1

    .line 267
    .line 268
    int-to-float v15, v15

    .line 269
    div-float/2addr v14, v15

    .line 270
    aget v15, v10, v17

    .line 271
    .line 272
    mul-float v15, v15, v13

    .line 273
    .line 274
    sub-float v15, v13, v15

    .line 275
    .line 276
    invoke-virtual {v2, v15, v12}, Landroid/graphics/Path;->moveTo(FF)V

    .line 277
    .line 278
    .line 279
    add-float v18, v14, v12

    .line 280
    .line 281
    move/from16 v19, v15

    .line 282
    .line 283
    move/from16 v24, v18

    .line 284
    .line 285
    const/4 v15, 0x1

    .line 286
    :goto_7
    if-ge v15, v11, :cond_b

    .line 287
    .line 288
    aget v18, v10, v15

    .line 289
    .line 290
    mul-float v18, v18, v13

    .line 291
    .line 292
    sub-float v21, v13, v18

    .line 293
    .line 294
    div-float v18, v14, v16

    .line 295
    .line 296
    sub-float v18, v24, v18

    .line 297
    .line 298
    sub-float v20, v18, v12

    .line 299
    .line 300
    add-float v22, v18, v12

    .line 301
    .line 302
    move/from16 v23, v21

    .line 303
    .line 304
    move-object/from16 v18, v2

    .line 305
    .line 306
    invoke-virtual/range {v18 .. v24}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 307
    .line 308
    .line 309
    add-float v24, v24, v14

    .line 310
    .line 311
    add-int/lit8 v15, v15, 0x1

    .line 312
    .line 313
    move/from16 v19, v21

    .line 314
    .line 315
    goto :goto_7

    .line 316
    :cond_b
    :goto_8
    iget-object v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 317
    .line 318
    iget v10, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->b0:I

    .line 319
    .line 320
    if-nez v2, :cond_c

    .line 321
    .line 322
    if-eqz v10, :cond_c

    .line 323
    .line 324
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 329
    .line 330
    .line 331
    move-result v6

    .line 332
    sub-int/2addr v2, v6

    .line 333
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 334
    .line 335
    .line 336
    move-result v6

    .line 337
    sub-int/2addr v2, v6

    .line 338
    sub-int/2addr v2, v7

    .line 339
    new-instance v18, Landroid/graphics/LinearGradient;

    .line 340
    .line 341
    int-to-float v2, v2

    .line 342
    iget v6, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->d0:I

    .line 343
    .line 344
    iget v11, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->e0:I

    .line 345
    .line 346
    iget v13, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->c0:I

    .line 347
    .line 348
    iget v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->R:I

    .line 349
    .line 350
    filled-new-array {v10, v13, v14, v6, v11}, [I

    .line 351
    .line 352
    .line 353
    move-result-object v23

    .line 354
    const/4 v6, 0x5

    .line 355
    new-array v6, v6, [F

    .line 356
    .line 357
    fill-array-data v6, :array_0

    .line 358
    .line 359
    .line 360
    sget-object v25, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 361
    .line 362
    const/16 v19, 0x0

    .line 363
    .line 364
    const/16 v20, 0x0

    .line 365
    .line 366
    const/16 v21, 0x0

    .line 367
    .line 368
    move/from16 v22, v2

    .line 369
    .line 370
    move-object/from16 v24, v6

    .line 371
    .line 372
    invoke-direct/range {v18 .. v25}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 373
    .line 374
    .line 375
    move-object/from16 v2, v18

    .line 376
    .line 377
    iput-object v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 378
    .line 379
    invoke-virtual {v9, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 380
    .line 381
    .line 382
    goto/16 :goto_5

    .line 383
    .line 384
    :cond_c
    if-nez v10, :cond_6

    .line 385
    .line 386
    if-eqz v2, :cond_6

    .line 387
    .line 388
    iput-object v6, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 389
    .line 390
    invoke-virtual {v9, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 391
    .line 392
    .line 393
    goto/16 :goto_5

    .line 394
    .line 395
    :goto_9
    iput-boolean v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->d:Z

    .line 396
    .line 397
    goto :goto_a

    .line 398
    :cond_d
    const/high16 v16, 0x40000000    # 2.0f

    .line 399
    .line 400
    :goto_a
    iget-boolean v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->e:Z

    .line 401
    .line 402
    iget-object v6, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->р:Landroid/graphics/Path;

    .line 403
    .line 404
    iget-object v10, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->P:Landroid/graphics/Path;

    .line 405
    .line 406
    iget v11, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->G:I

    .line 407
    .line 408
    if-eqz v2, :cond_12

    .line 409
    .line 410
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 411
    .line 412
    .line 413
    move-result v2

    .line 414
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 415
    .line 416
    .line 417
    move-result v13

    .line 418
    sub-int/2addr v2, v13

    .line 419
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 420
    .line 421
    .line 422
    move-result v13

    .line 423
    sub-int/2addr v2, v13

    .line 424
    int-to-float v2, v2

    .line 425
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 426
    .line 427
    .line 428
    move-result v13

    .line 429
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 430
    .line 431
    .line 432
    move-result v14

    .line 433
    sub-int/2addr v13, v14

    .line 434
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 435
    .line 436
    .line 437
    move-result v14

    .line 438
    sub-int/2addr v13, v14

    .line 439
    sub-int/2addr v13, v11

    .line 440
    int-to-float v13, v13

    .line 441
    invoke-virtual {v6}, Landroid/graphics/Path;->rewind()V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v10}, Landroid/graphics/Path;->rewind()V

    .line 445
    .line 446
    .line 447
    if-eq v4, v5, :cond_11

    .line 448
    .line 449
    if-eqz v3, :cond_e

    .line 450
    .line 451
    const v3, 0x3ecccccd    # 0.4f

    .line 452
    .line 453
    .line 454
    goto :goto_b

    .line 455
    :cond_e
    const v3, 0x3e99999a    # 0.3f

    .line 456
    .line 457
    .line 458
    :goto_b
    mul-float v3, v3, v2

    .line 459
    .line 460
    iget v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->f:F

    .line 461
    .line 462
    const/high16 v15, 0x3f800000    # 1.0f

    .line 463
    .line 464
    cmpl-float v18, v14, v12

    .line 465
    .line 466
    if-lez v18, :cond_f

    .line 467
    .line 468
    sub-float v14, v15, v14

    .line 469
    .line 470
    mul-float v14, v14, v13

    .line 471
    .line 472
    invoke-virtual {v6, v12, v14}, Landroid/graphics/Path;->moveTo(FF)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v10, v12, v14}, Landroid/graphics/Path;->moveTo(FF)V

    .line 476
    .line 477
    .line 478
    add-float v19, v3, v12

    .line 479
    .line 480
    move/from16 v21, v19

    .line 481
    .line 482
    move/from16 v23, v19

    .line 483
    .line 484
    move/from16 v24, v13

    .line 485
    .line 486
    move-object/from16 v18, v6

    .line 487
    .line 488
    move/from16 v22, v13

    .line 489
    .line 490
    move/from16 v20, v14

    .line 491
    .line 492
    invoke-virtual/range {v18 .. v24}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 493
    .line 494
    .line 495
    move/from16 v24, v22

    .line 496
    .line 497
    move-object/from16 v18, v10

    .line 498
    .line 499
    invoke-virtual/range {v18 .. v24}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 500
    .line 501
    .line 502
    move-object/from16 v13, v18

    .line 503
    .line 504
    move/from16 v10, v22

    .line 505
    .line 506
    invoke-virtual {v6, v12, v10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 507
    .line 508
    .line 509
    goto :goto_c

    .line 510
    :cond_f
    move/from16 v26, v13

    .line 511
    .line 512
    move-object v13, v10

    .line 513
    move/from16 v10, v26

    .line 514
    .line 515
    :goto_c
    iget v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->g:F

    .line 516
    .line 517
    cmpl-float v18, v14, v12

    .line 518
    .line 519
    if-lez v18, :cond_10

    .line 520
    .line 521
    sub-float/2addr v15, v14

    .line 522
    mul-float v15, v15, v10

    .line 523
    .line 524
    invoke-virtual {v6, v2, v15}, Landroid/graphics/Path;->moveTo(FF)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v13, v2, v15}, Landroid/graphics/Path;->moveTo(FF)V

    .line 528
    .line 529
    .line 530
    sub-float v19, v2, v3

    .line 531
    .line 532
    move/from16 v21, v19

    .line 533
    .line 534
    move/from16 v23, v19

    .line 535
    .line 536
    move/from16 v24, v10

    .line 537
    .line 538
    move-object/from16 v18, v6

    .line 539
    .line 540
    move/from16 v22, v10

    .line 541
    .line 542
    move/from16 v20, v15

    .line 543
    .line 544
    invoke-virtual/range {v18 .. v24}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 545
    .line 546
    .line 547
    move-object/from16 v10, v18

    .line 548
    .line 549
    move/from16 v24, v22

    .line 550
    .line 551
    move-object/from16 v18, v13

    .line 552
    .line 553
    invoke-virtual/range {v18 .. v24}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 554
    .line 555
    .line 556
    move/from16 v3, v22

    .line 557
    .line 558
    invoke-virtual {v10, v2, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 559
    .line 560
    .line 561
    :goto_d
    const/4 v14, 0x0

    .line 562
    goto :goto_f

    .line 563
    :cond_10
    :goto_e
    move-object v10, v6

    .line 564
    goto :goto_d

    .line 565
    :cond_11
    move-object v13, v10

    .line 566
    goto :goto_e

    .line 567
    :goto_f
    iput-boolean v14, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->e:Z

    .line 568
    .line 569
    goto :goto_10

    .line 570
    :cond_12
    move-object v13, v10

    .line 571
    const/4 v14, 0x0

    .line 572
    move-object v10, v6

    .line 573
    :goto_10
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 574
    .line 575
    .line 576
    iget-object v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->N:Landroid/graphics/Path;

    .line 577
    .line 578
    if-eqz v2, :cond_13

    .line 579
    .line 580
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 581
    .line 582
    .line 583
    :cond_13
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 584
    .line 585
    .line 586
    move-result v2

    .line 587
    int-to-float v2, v2

    .line 588
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 589
    .line 590
    .line 591
    move-result v3

    .line 592
    int-to-float v3, v3

    .line 593
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 601
    .line 602
    .line 603
    move-result v3

    .line 604
    sub-int/2addr v2, v3

    .line 605
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 606
    .line 607
    .line 608
    move-result v3

    .line 609
    sub-int/2addr v2, v3

    .line 610
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 611
    .line 612
    .line 613
    move-result v3

    .line 614
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 615
    .line 616
    .line 617
    move-result v6

    .line 618
    sub-int/2addr v3, v6

    .line 619
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 620
    .line 621
    .line 622
    move-result v6

    .line 623
    sub-int/2addr v3, v6

    .line 624
    iget-object v6, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->Р:Landroid/graphics/Paint;

    .line 625
    .line 626
    if-eq v4, v5, :cond_14

    .line 627
    .line 628
    int-to-float v3, v3

    .line 629
    div-float v3, v3, v16

    .line 630
    .line 631
    const/4 v4, 0x0

    .line 632
    const/4 v5, 0x0

    .line 633
    int-to-float v4, v2

    .line 634
    const/4 v2, 0x0

    .line 635
    move v5, v3

    .line 636
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 637
    .line 638
    .line 639
    move-object/from16 v1, p1

    .line 640
    .line 641
    goto :goto_11

    .line 642
    :cond_14
    int-to-float v1, v2

    .line 643
    div-float v2, v1, v16

    .line 644
    .line 645
    const/4 v1, 0x0

    .line 646
    int-to-float v5, v3

    .line 647
    move v4, v2

    .line 648
    move-object/from16 v1, p1

    .line 649
    .line 650
    const/4 v3, 0x0

    .line 651
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 652
    .line 653
    .line 654
    :goto_11
    iget-boolean v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->t:Z

    .line 655
    .line 656
    iget-object v3, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->H:Landroid/graphics/Paint;

    .line 657
    .line 658
    if-eqz v2, :cond_17

    .line 659
    .line 660
    int-to-float v2, v11

    .line 661
    div-float v4, v2, v16

    .line 662
    .line 663
    invoke-virtual {v1, v12, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 664
    .line 665
    .line 666
    iget-object v5, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->О:Landroid/graphics/Paint;

    .line 667
    .line 668
    invoke-virtual {v1, v10, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 669
    .line 670
    .line 671
    iget v5, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->s:I

    .line 672
    .line 673
    if-eqz v5, :cond_15

    .line 674
    .line 675
    if-lez v11, :cond_15

    .line 676
    .line 677
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 678
    .line 679
    .line 680
    invoke-virtual {v3, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v1, v13, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 684
    .line 685
    .line 686
    :cond_15
    iget-object v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->p:Landroid/graphics/Paint;

    .line 687
    .line 688
    invoke-virtual {v2}, Landroid/graphics/Paint;->getColor()I

    .line 689
    .line 690
    .line 691
    move-result v5

    .line 692
    if-eqz v5, :cond_16

    .line 693
    .line 694
    invoke-virtual {v1, v13, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 695
    .line 696
    .line 697
    :cond_16
    neg-float v2, v4

    .line 698
    invoke-virtual {v1, v12, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 699
    .line 700
    .line 701
    :cond_17
    iget-boolean v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->u:Z

    .line 702
    .line 703
    if-eqz v2, :cond_1c

    .line 704
    .line 705
    iget-boolean v2, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->S:Z

    .line 706
    .line 707
    if-eqz v2, :cond_18

    .line 708
    .line 709
    iget v7, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->J:I

    .line 710
    .line 711
    :cond_18
    int-to-float v2, v7

    .line 712
    div-float v2, v2, v16

    .line 713
    .line 714
    invoke-virtual {v1, v12, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 715
    .line 716
    .line 717
    iget v4, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->r:I

    .line 718
    .line 719
    if-eqz v4, :cond_19

    .line 720
    .line 721
    iget-boolean v5, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->S:Z

    .line 722
    .line 723
    if-nez v5, :cond_19

    .line 724
    .line 725
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 726
    .line 727
    .line 728
    const/4 v4, 0x0

    .line 729
    :goto_12
    iget v5, v8, Lׅ/oy;->A:I

    .line 730
    .line 731
    if-ge v4, v5, :cond_19

    .line 732
    .line 733
    iget-object v5, v8, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 734
    .line 735
    check-cast v5, [Lׅ/c90;

    .line 736
    .line 737
    aget-object v5, v5, v4

    .line 738
    .line 739
    iget-object v5, v5, Lׅ/c90;->В:Landroid/graphics/Path;

    .line 740
    .line 741
    invoke-virtual {v1, v5, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 742
    .line 743
    .line 744
    add-int/lit8 v4, v4, 0x1

    .line 745
    .line 746
    goto :goto_12

    .line 747
    :cond_19
    const/4 v10, 0x0

    .line 748
    :goto_13
    iget v3, v8, Lׅ/oy;->A:I

    .line 749
    .line 750
    if-ge v10, v3, :cond_1b

    .line 751
    .line 752
    iget-object v3, v8, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 753
    .line 754
    check-cast v3, [Lׅ/c90;

    .line 755
    .line 756
    aget-object v3, v3, v10

    .line 757
    .line 758
    iget-boolean v4, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->S:Z

    .line 759
    .line 760
    if-eqz v4, :cond_1a

    .line 761
    .line 762
    iget v4, v3, Lׅ/c90;->A:I

    .line 763
    .line 764
    iget-object v5, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->K:Landroid/graphics/Paint;

    .line 765
    .line 766
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 767
    .line 768
    .line 769
    iget-object v4, v3, Lׅ/c90;->В:Landroid/graphics/Path;

    .line 770
    .line 771
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 772
    .line 773
    .line 774
    :cond_1a
    iget v4, v3, Lׅ/c90;->А:I

    .line 775
    .line 776
    invoke-virtual {v9, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 777
    .line 778
    .line 779
    iget-object v3, v3, Lׅ/c90;->В:Landroid/graphics/Path;

    .line 780
    .line 781
    invoke-virtual {v1, v3, v9}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 782
    .line 783
    .line 784
    add-int/lit8 v10, v10, 0x1

    .line 785
    .line 786
    goto :goto_13

    .line 787
    :cond_1b
    neg-float v2, v2

    .line 788
    invoke-virtual {v1, v12, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 789
    .line 790
    .line 791
    :cond_1c
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 792
    .line 793
    .line 794
    return-void

    .line 795
    :array_0
    .array-data 4
        0x0
        0x3e800000    # 0.25f
        0x3f000000    # 0.5f
        0x3f400000    # 0.75f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final В()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_8

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-gtz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->о()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->i:I

    .line 22
    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->о()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    iget v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->j:I

    .line 30
    .line 31
    int-to-float v2, v2

    .line 32
    int-to-float v3, v1

    .line 33
    div-float/2addr v2, v3

    .line 34
    const/high16 v4, 0x3f800000    # 1.0f

    .line 35
    .line 36
    cmpg-float v4, v2, v4

    .line 37
    .line 38
    if-gez v4, :cond_7

    .line 39
    .line 40
    iget-object v4, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    iput v5, v4, Landroid/graphics/Rect;->top:I

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    iput v6, v4, Landroid/graphics/Rect;->bottom:I

    .line 50
    .line 51
    int-to-float v0, v0

    .line 52
    mul-float v2, v2, v0

    .line 53
    .line 54
    float-to-int v2, v2

    .line 55
    div-float/2addr v0, v3

    .line 56
    iput v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->k:F

    .line 57
    .line 58
    iget v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->j:I

    .line 59
    .line 60
    sub-int/2addr v1, v0

    .line 61
    iget v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->h:I

    .line 62
    .line 63
    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    int-to-float v0, v0

    .line 72
    iget v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->k:F

    .line 73
    .line 74
    mul-float v0, v0, v1

    .line 75
    .line 76
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    add-int/2addr v2, v0

    .line 81
    iget-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->z:Z

    .line 82
    .line 83
    const/4 v3, 0x1

    .line 84
    if-eqz v1, :cond_6

    .line 85
    .line 86
    iget-object v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->g0:Lׅ/К;

    .line 87
    .line 88
    invoke-virtual {v1}, Lׅ/h5;->A()Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_5

    .line 93
    .line 94
    iget v5, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->C:I

    .line 95
    .line 96
    if-ne v5, v0, :cond_4

    .line 97
    .line 98
    iget v5, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->С:I

    .line 99
    .line 100
    if-eq v5, v2, :cond_3

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    return-void

    .line 104
    :cond_4
    :goto_0
    invoke-virtual {v1}, Lׅ/h5;->B()Lׅ/h5;

    .line 105
    .line 106
    .line 107
    :cond_5
    sub-int v5, v2, v0

    .line 108
    .line 109
    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    sub-int/2addr v5, v6

    .line 114
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-le v5, v3, :cond_6

    .line 119
    .line 120
    invoke-virtual {v1}, Lׅ/h5;->B()Lׅ/h5;

    .line 121
    .line 122
    .line 123
    iput v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->C:I

    .line 124
    .line 125
    iput v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->С:I

    .line 126
    .line 127
    iget v0, v4, Landroid/graphics/Rect;->left:I

    .line 128
    .line 129
    iput v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->о:I

    .line 130
    .line 131
    iget v0, v4, Landroid/graphics/Rect;->right:I

    .line 132
    .line 133
    iput v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->o:I

    .line 134
    .line 135
    const-wide/16 v4, 0xfa

    .line 136
    .line 137
    invoke-virtual {v1, v4, v5, v3}, Lׅ/h5;->x(JZ)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_6
    iput v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->C:I

    .line 142
    .line 143
    iput v0, v4, Landroid/graphics/Rect;->left:I

    .line 144
    .line 145
    iput v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->С:I

    .line 146
    .line 147
    iput v2, v4, Landroid/graphics/Rect;->right:I

    .line 148
    .line 149
    iput-boolean v3, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->z:Z

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->с()V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_7
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->о()V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_8
    :goto_1
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->о()V

    .line 160
    .line 161
    .line 162
    return-void
.end method

.method public final К(Lׅ/ro1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->b:Lׅ/ro1;

    .line 2
    .line 3
    return-void
.end method

.method public final Н(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final О(Lׅ/qo1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->с:Lׅ/qo1;

    .line 2
    .line 3
    return-void
.end method

.method public final Р(Lׅ/c90;Lcom/auris/dsp/data/Band;)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v2, Lcom/auris/dsp/data/Band;->K:I

    .line 8
    .line 9
    iget v4, v1, Lׅ/c90;->х:I

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    if-le v3, v4, :cond_7

    .line 13
    .line 14
    iput v3, v1, Lׅ/c90;->х:I

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    sub-int/2addr v3, v4

    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    sub-int/2addr v3, v4

    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    sub-int/2addr v4, v6

    .line 39
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    sub-int/2addr v4, v6

    .line 44
    iget v6, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->J:I

    .line 45
    .line 46
    sub-int/2addr v4, v6

    .line 47
    int-to-float v4, v4

    .line 48
    const/high16 v7, 0x40000000    # 2.0f

    .line 49
    .line 50
    div-float v7, v4, v7

    .line 51
    .line 52
    const/high16 v8, 0x41f00000    # 30.0f

    .line 53
    .line 54
    div-float/2addr v4, v8

    .line 55
    neg-float v4, v4

    .line 56
    neg-int v8, v6

    .line 57
    int-to-float v8, v8

    .line 58
    iget-object v1, v1, Lׅ/c90;->В:Landroid/graphics/Path;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/graphics/Path;->rewind()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v8, v7}, Landroid/graphics/Path;->moveTo(FF)V

    .line 64
    .line 65
    .line 66
    iget-boolean v9, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->l:Z

    .line 67
    .line 68
    if-eqz v9, :cond_0

    .line 69
    .line 70
    const/4 v9, 0x4

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    const/4 v9, 0x2

    .line 73
    :goto_0
    div-int v10, v3, v9

    .line 74
    .line 75
    iget-object v11, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->B:[F

    .line 76
    .line 77
    iget v12, v2, Lcom/auris/dsp/data/Band;->X:F

    .line 78
    .line 79
    const/high16 v13, 0x41700000    # 15.0f

    .line 80
    .line 81
    mul-float v17, v12, v13

    .line 82
    .line 83
    if-eqz v11, :cond_2

    .line 84
    .line 85
    array-length v12, v11

    .line 86
    if-ge v12, v10, :cond_1

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_1
    :goto_1
    move-object/from16 v18, v11

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_2
    :goto_2
    new-array v11, v10, [F

    .line 93
    .line 94
    iput-object v11, v0, Lcom/auris/widget/player/FrequencyResponseScroller;->B:[F

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :goto_3
    invoke-virtual {v2}, Lcom/auris/dsp/data/Band;->B()I

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    invoke-virtual {v2}, Lcom/auris/dsp/data/Band;->A()I

    .line 102
    .line 103
    .line 104
    move-result v12

    .line 105
    invoke-virtual {v2}, Lcom/auris/dsp/data/Band;->А()F

    .line 106
    .line 107
    .line 108
    move-result v13

    .line 109
    const/high16 v14, 0x41a00000    # 20.0f

    .line 110
    .line 111
    const v15, 0x46bb8000    # 24000.0f

    .line 112
    .line 113
    .line 114
    move/from16 v16, v10

    .line 115
    .line 116
    const v10, 0xbb80

    .line 117
    .line 118
    .line 119
    invoke-static/range {v10 .. v18}, Lcom/auris/audioplayer/equalizer/Coefs;->native_filter_evaluate_freqs(IIIFFFIF[F)V

    .line 120
    .line 121
    .line 122
    move/from16 v2, v16

    .line 123
    .line 124
    const/4 v10, 0x1

    .line 125
    move v12, v7

    .line 126
    const/4 v11, 0x0

    .line 127
    const/4 v13, 0x1

    .line 128
    :goto_4
    if-ge v11, v2, :cond_6

    .line 129
    .line 130
    aget v12, v18, v11

    .line 131
    .line 132
    mul-int v14, v11, v9

    .line 133
    .line 134
    int-to-float v14, v14

    .line 135
    if-nez v11, :cond_3

    .line 136
    .line 137
    mul-float v12, v12, v4

    .line 138
    .line 139
    add-float/2addr v12, v7

    .line 140
    invoke-virtual {v1, v8, v12}, Landroid/graphics/Path;->lineTo(FF)V

    .line 141
    .line 142
    .line 143
    goto :goto_5

    .line 144
    :cond_3
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 145
    .line 146
    .line 147
    move-result v15

    .line 148
    const v16, 0x3da3d70a    # 0.08f

    .line 149
    .line 150
    .line 151
    cmpl-float v15, v15, v16

    .line 152
    .line 153
    if-lez v15, :cond_4

    .line 154
    .line 155
    mul-float v12, v12, v4

    .line 156
    .line 157
    add-float/2addr v12, v7

    .line 158
    invoke-virtual {v1, v14, v12}, Landroid/graphics/Path;->lineTo(FF)V

    .line 159
    .line 160
    .line 161
    const/4 v13, 0x1

    .line 162
    goto :goto_5

    .line 163
    :cond_4
    if-eqz v13, :cond_5

    .line 164
    .line 165
    invoke-virtual {v1, v14, v7}, Landroid/graphics/Path;->lineTo(FF)V

    .line 166
    .line 167
    .line 168
    move v12, v7

    .line 169
    const/4 v13, 0x0

    .line 170
    goto :goto_5

    .line 171
    :cond_5
    invoke-virtual {v1, v14, v7}, Landroid/graphics/Path;->moveTo(FF)V

    .line 172
    .line 173
    .line 174
    move v12, v7

    .line 175
    :goto_5
    add-int/lit8 v11, v11, 0x1

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_6
    add-int/2addr v3, v6

    .line 179
    int-to-float v2, v3

    .line 180
    invoke-virtual {v1, v2, v12}, Landroid/graphics/Path;->lineTo(FF)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1, v2, v7}, Landroid/graphics/Path;->lineTo(FF)V

    .line 184
    .line 185
    .line 186
    return v10

    .line 187
    :cond_7
    return v5
.end method

.method public final С(I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->S:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->A:[F

    .line 5
    .line 6
    array-length v1, v1

    .line 7
    if-eq v1, p1, :cond_0

    .line 8
    .line 9
    new-array p1, p1, [F

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->A:[F

    .line 12
    .line 13
    :cond_0
    new-instance p1, Lׅ/c90;

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    invoke-direct {p1, v1}, Lׅ/c90;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iget v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->R:I

    .line 20
    .line 21
    iput v1, p1, Lׅ/c90;->А:I

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->x:Lׅ/oy;

    .line 24
    .line 25
    invoke-virtual {v1}, Lׅ/oy;->clear()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 32
    .line 33
    array-length p1, p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    new-array p1, v0, [Lcom/auris/dsp/data/Band;

    .line 37
    .line 38
    iput-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 39
    .line 40
    :cond_1
    iget p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->I:I

    .line 41
    .line 42
    int-to-float p1, p1

    .line 43
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->y:Landroid/graphics/Paint;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final Х()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final о()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->z:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->g0:Lׅ/К;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/h5;->B()Lׅ/h5;

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->z:Z

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->W:Lׅ/e90;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/16 v1, 0x8

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final р([Lcom/auris/dsp/data/Band;I)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_b

    .line 4
    .line 5
    array-length v2, p1

    .line 6
    sub-int v3, v2, p2

    .line 7
    .line 8
    if-lez v3, :cond_b

    .line 9
    .line 10
    aget-object v4, p1, p2

    .line 11
    .line 12
    iget-boolean v4, v4, Lcom/auris/dsp/data/Band;->х:Z

    .line 13
    .line 14
    if-eqz v4, :cond_a

    .line 15
    .line 16
    if-lez p2, :cond_0

    .line 17
    .line 18
    array-length v2, p1

    .line 19
    if-ge p2, v2, :cond_0

    .line 20
    .line 21
    array-length v2, p1

    .line 22
    invoke-static {p1, p2, v2}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, [Lcom/auris/dsp/data/Band;

    .line 27
    .line 28
    :cond_0
    iput-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->T:[Lcom/auris/dsp/data/Band;

    .line 29
    .line 30
    iput-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->S:Z

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    iput-object p2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->y:Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 38
    .line 39
    .line 40
    array-length v3, p1

    .line 41
    iget-object v4, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->x:Lׅ/oy;

    .line 42
    .line 43
    iget v5, v4, Lׅ/oy;->A:I

    .line 44
    .line 45
    if-le v5, v3, :cond_4

    .line 46
    .line 47
    if-gt v5, v3, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move v5, v3

    .line 51
    :goto_0
    iget v6, v4, Lׅ/oy;->A:I

    .line 52
    .line 53
    if-ge v5, v6, :cond_2

    .line 54
    .line 55
    iget-object v6, v4, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 56
    .line 57
    aput-object p2, v6, v5

    .line 58
    .line 59
    add-int/lit8 v5, v5, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    iput v3, v4, Lׅ/oy;->A:I

    .line 63
    .line 64
    :goto_1
    iget-object p2, v4, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 65
    .line 66
    array-length p2, p2

    .line 67
    if-le v3, p2, :cond_3

    .line 68
    .line 69
    const/16 p2, 0x8

    .line 70
    .line 71
    invoke-static {p2, v3}, Ljava/lang/Math;->max(II)I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    invoke-virtual {v4, p2}, Lׅ/oy;->x(I)[Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    :cond_3
    iput v3, v4, Lׅ/oy;->A:I

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_4
    :goto_2
    if-ge v5, v3, :cond_5

    .line 82
    .line 83
    new-instance p2, Lׅ/c90;

    .line 84
    .line 85
    aget-object v6, p1, v5

    .line 86
    .line 87
    iget v6, v6, Lcom/auris/dsp/data/Band;->Х:I

    .line 88
    .line 89
    invoke-direct {p2, v6}, Lׅ/c90;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, p2}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    add-int/lit8 v5, v5, 0x1

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    :goto_3
    const/4 p2, 0x0

    .line 99
    :goto_4
    if-ge p2, v3, :cond_8

    .line 100
    .line 101
    aget-object v5, p1, p2

    .line 102
    .line 103
    iget-object v6, v4, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v6, [Lׅ/c90;

    .line 106
    .line 107
    aget-object v7, v6, p2

    .line 108
    .line 109
    iget v8, v5, Lcom/auris/dsp/data/Band;->Х:I

    .line 110
    .line 111
    iget v9, v7, Lׅ/c90;->B:I

    .line 112
    .line 113
    if-ne v8, v9, :cond_6

    .line 114
    .line 115
    iget v9, v5, Lcom/auris/dsp/data/Band;->K:I

    .line 116
    .line 117
    iget v7, v7, Lׅ/c90;->х:I

    .line 118
    .line 119
    if-le v9, v7, :cond_7

    .line 120
    .line 121
    :cond_6
    new-instance v7, Lׅ/c90;

    .line 122
    .line 123
    invoke-direct {v7, v8}, Lׅ/c90;-><init>(I)V

    .line 124
    .line 125
    .line 126
    aput-object v7, v6, p2

    .line 127
    .line 128
    iget v5, v5, Lcom/auris/dsp/data/Band;->у:I

    .line 129
    .line 130
    invoke-virtual {p0, v5}, Lcom/auris/widget/player/FrequencyResponseScroller;->H(I)I

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    iput v6, v7, Lׅ/c90;->А:I

    .line 135
    .line 136
    invoke-virtual {p0, v5}, Lcom/auris/widget/player/FrequencyResponseScroller;->K(I)I

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    iput v5, v7, Lׅ/c90;->A:I

    .line 141
    .line 142
    :cond_7
    add-int/lit8 p2, p2, 0x1

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_8
    iget-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->A:[F

    .line 146
    .line 147
    array-length p1, p1

    .line 148
    if-eqz p1, :cond_9

    .line 149
    .line 150
    new-array p1, v0, [F

    .line 151
    .line 152
    iput-object p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->A:[F

    .line 153
    .line 154
    :cond_9
    iget p1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->J:I

    .line 155
    .line 156
    int-to-float p1, p1

    .line 157
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 158
    .line 159
    .line 160
    goto :goto_6

    .line 161
    :cond_a
    invoke-virtual {p0, v3}, Lcom/auris/widget/player/FrequencyResponseScroller;->С(I)V

    .line 162
    .line 163
    .line 164
    move v0, p2

    .line 165
    :goto_5
    if-ge v0, v2, :cond_c

    .line 166
    .line 167
    iget-object v3, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->A:[F

    .line 168
    .line 169
    sub-int v4, v0, p2

    .line 170
    .line 171
    aget-object v5, p1, v0

    .line 172
    .line 173
    iget v5, v5, Lcom/auris/dsp/data/Band;->X:F

    .line 174
    .line 175
    const/high16 v6, -0x40800000    # -1.0f

    .line 176
    .line 177
    const/high16 v7, 0x3f800000    # 1.0f

    .line 178
    .line 179
    invoke-static {v5, v6, v7}, Lcom/auris/utils/Utils;->H(FFF)F

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    sub-float/2addr v7, v5

    .line 184
    aput v7, v3, v4

    .line 185
    .line 186
    add-int/lit8 v0, v0, 0x1

    .line 187
    .line 188
    goto :goto_5

    .line 189
    :cond_b
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/FrequencyResponseScroller;->С(I)V

    .line 190
    .line 191
    .line 192
    :cond_c
    :goto_6
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->В()V

    .line 193
    .line 194
    .line 195
    iput-boolean v1, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->d:Z

    .line 196
    .line 197
    invoke-virtual {p0}, Lcom/auris/widget/player/FrequencyResponseScroller;->A()V

    .line 198
    .line 199
    .line 200
    return-void
.end method

.method public final с()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->W:Lׅ/e90;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/auris/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 14
    .line 15
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 16
    .line 17
    add-int/2addr v1, v3

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    iget v4, v2, Landroid/graphics/Rect;->top:I

    .line 23
    .line 24
    add-int/2addr v3, v4

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    iget v5, v2, Landroid/graphics/Rect;->right:I

    .line 30
    .line 31
    add-int/2addr v4, v5

    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 37
    .line 38
    add-int/2addr v5, v2

    .line 39
    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/view/View;->layout(IIII)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final у()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final х(Lׅ/il0;)V
    .locals 0

    .line 1
    return-void
.end method
