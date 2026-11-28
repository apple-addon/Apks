.class public final Lcom/auris/widget/list/ListScrollerView;
.super Lcom/auris/widget/base/NonOverlappingView;
.source "_"

# interfaces
.implements Lׅ/hm0;


# static fields
.field public static final synthetic I:I


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public D:J

.field public final E:Lׅ/vb1;

.field public final F:Lׅ/vb1;

.field public final G:Lׅ/u70;

.field public final H:Landroid/graphics/PointF;

.field public final K:Landroid/graphics/drawable/Drawable;

.field public final O:F

.field public P:F

.field public final a:Landroid/graphics/Paint;

.field public final b:Landroid/graphics/Paint;

.field public final c:Landroid/content/res/ColorStateList;

.field public final d:[C

.field public e:F

.field public f:F

.field public final g:I

.field public final h:I

.field public final i:Landroid/graphics/drawable/Drawable;

.field public final j:F

.field public final k:I

.field public final l:I

.field public final m:I

.field public final n:F

.field public o:Lׅ/il0;

.field public p:I

.field public q:I

.field public r:I

.field public s:Z

.field public final t:Landroid/graphics/drawable/Drawable;

.field public u:Z

.field public v:Z

.field public w:I

.field public x:Lׅ/ro1;

.field public final y:Landroid/graphics/drawable/Drawable;

.field public z:Ljava/lang/String;

.field public О:Lׅ/qo1;

.field public Р:F

.field public final С:Landroid/graphics/drawable/Drawable;

.field public final о:F

.field public р:I

.field public с:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    move-object/from16 v4, p1

    .line 7
    .line 8
    invoke-direct {v1, v4, v2, v3, v3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroid/graphics/PointF;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, v1, Lcom/auris/widget/list/ListScrollerView;->H:Landroid/graphics/PointF;

    .line 17
    .line 18
    const/high16 v5, -0x80000000

    .line 19
    .line 20
    iput v5, v1, Lcom/auris/widget/list/ListScrollerView;->C:I

    .line 21
    .line 22
    new-instance v0, Landroid/graphics/Paint;

    .line 23
    .line 24
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, v1, Lcom/auris/widget/list/ListScrollerView;->a:Landroid/graphics/Paint;

    .line 28
    .line 29
    new-instance v0, Landroid/graphics/Paint;

    .line 30
    .line 31
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, v1, Lcom/auris/widget/list/ListScrollerView;->b:Landroid/graphics/Paint;

    .line 35
    .line 36
    const/4 v6, 0x1

    .line 37
    new-array v0, v6, [C

    .line 38
    .line 39
    iput-object v0, v1, Lcom/auris/widget/list/ListScrollerView;->d:[C

    .line 40
    .line 41
    new-instance v0, Lׅ/fm0;

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    invoke-direct {v0, v1, v7}, Lׅ/fm0;-><init>(Lcom/auris/widget/list/ListScrollerView;I)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0}, Lׅ/c62;->В(Lkotlin/jvm/functions/Function0;)Lׅ/vb1;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, v1, Lcom/auris/widget/list/ListScrollerView;->E:Lׅ/vb1;

    .line 52
    .line 53
    new-instance v0, Lׅ/fm0;

    .line 54
    .line 55
    const/4 v7, 0x1

    .line 56
    invoke-direct {v0, v1, v7}, Lׅ/fm0;-><init>(Lcom/auris/widget/list/ListScrollerView;I)V

    .line 57
    .line 58
    .line 59
    invoke-static {v0}, Lׅ/c62;->В(Lkotlin/jvm/functions/Function0;)Lׅ/vb1;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, v1, Lcom/auris/widget/list/ListScrollerView;->F:Lׅ/vb1;

    .line 64
    .line 65
    new-instance v0, Lׅ/u70;

    .line 66
    .line 67
    const/4 v7, 0x6

    .line 68
    invoke-direct {v0, v7, v1}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iput-object v0, v1, Lcom/auris/widget/list/ListScrollerView;->G:Lׅ/u70;

    .line 72
    .line 73
    invoke-virtual {v1, v3}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, v3}, Landroid/view/View;->setScrollBarStyle(I)V

    .line 77
    .line 78
    .line 79
    :try_start_0
    invoke-virtual {v1, v3}, Landroid/view/View;->setOverScrollMode(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :catchall_0
    move-exception v0

    .line 84
    const-string v7, "ListScrollerView"

    .line 85
    .line 86
    const-string v8, ""

    .line 87
    .line 88
    invoke-static {v7, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 89
    .line 90
    .line 91
    :goto_0
    invoke-virtual {v4}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sget-object v7, Lׅ/wa1;->Q:[I

    .line 96
    .line 97
    invoke-virtual {v0, v2, v7, v3, v3}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    const/4 v7, 0x5

    .line 102
    invoke-virtual {v2, v7}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    const/4 v9, 0x6

    .line 107
    invoke-virtual {v2, v9}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 108
    .line 109
    .line 110
    move-result-object v10

    .line 111
    iput-object v10, v1, Lcom/auris/widget/list/ListScrollerView;->K:Landroid/graphics/drawable/Drawable;

    .line 112
    .line 113
    const/16 v11, 0x8

    .line 114
    .line 115
    const/high16 v12, 0x3f000000    # 0.5f

    .line 116
    .line 117
    invoke-virtual {v2, v11, v6, v6, v12}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 118
    .line 119
    .line 120
    move-result v11

    .line 121
    iput v11, v1, Lcom/auris/widget/list/ListScrollerView;->O:F

    .line 122
    .line 123
    const/16 v11, 0x9

    .line 124
    .line 125
    invoke-virtual {v2, v11, v6, v6, v12}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 126
    .line 127
    .line 128
    move-result v11

    .line 129
    iput v11, v1, Lcom/auris/widget/list/ListScrollerView;->о:F

    .line 130
    .line 131
    const/16 v11, 0xb

    .line 132
    .line 133
    invoke-virtual {v2, v11}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 134
    .line 135
    .line 136
    move-result-object v11

    .line 137
    iput-object v11, v1, Lcom/auris/widget/list/ListScrollerView;->С:Landroid/graphics/drawable/Drawable;

    .line 138
    .line 139
    const/16 v11, 0x11

    .line 140
    .line 141
    invoke-virtual {v2, v11, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 142
    .line 143
    .line 144
    move-result v11

    .line 145
    iput v11, v1, Lcom/auris/widget/list/ListScrollerView;->g:I

    .line 146
    .line 147
    const/16 v11, 0x12

    .line 148
    .line 149
    invoke-virtual {v2, v11, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 150
    .line 151
    .line 152
    move-result v11

    .line 153
    iput v11, v1, Lcom/auris/widget/list/ListScrollerView;->h:I

    .line 154
    .line 155
    const/16 v11, 0xf

    .line 156
    .line 157
    invoke-virtual {v2, v11, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    iput v11, v1, Lcom/auris/widget/list/ListScrollerView;->l:I

    .line 162
    .line 163
    const/16 v11, 0x10

    .line 164
    .line 165
    invoke-virtual {v2, v11, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 166
    .line 167
    .line 168
    move-result v11

    .line 169
    iput v11, v1, Lcom/auris/widget/list/ListScrollerView;->k:I

    .line 170
    .line 171
    const/16 v11, 0xa

    .line 172
    .line 173
    invoke-virtual {v2, v11}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 174
    .line 175
    .line 176
    move-result-object v11

    .line 177
    iput-object v11, v1, Lcom/auris/widget/list/ListScrollerView;->i:Landroid/graphics/drawable/Drawable;

    .line 178
    .line 179
    const/16 v13, 0xc

    .line 180
    .line 181
    const/high16 v14, 0x3f800000    # 1.0f

    .line 182
    .line 183
    invoke-virtual {v2, v13, v14}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 184
    .line 185
    .line 186
    move-result v13

    .line 187
    iput v13, v1, Lcom/auris/widget/list/ListScrollerView;->j:F

    .line 188
    .line 189
    const-string v13, "0ABCDEFGHIJKLMNOPQRSTUVWXYZ#"

    .line 190
    .line 191
    iput-object v13, v1, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 192
    .line 193
    const/16 v13, 0x13

    .line 194
    .line 195
    invoke-virtual {v2, v13}, Landroid/content/res/TypedArray;->getType(I)I

    .line 196
    .line 197
    .line 198
    move-result v15

    .line 199
    if-eq v15, v7, :cond_1

    .line 200
    .line 201
    if-eq v15, v9, :cond_0

    .line 202
    .line 203
    const v5, 0x7fffffff

    .line 204
    .line 205
    .line 206
    iput v5, v1, Lcom/auris/widget/list/ListScrollerView;->m:I

    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_0
    invoke-virtual {v2, v13, v6, v6, v14}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 210
    .line 211
    .line 212
    move-result v7

    .line 213
    iput v7, v1, Lcom/auris/widget/list/ListScrollerView;->n:F

    .line 214
    .line 215
    iput v5, v1, Lcom/auris/widget/list/ListScrollerView;->m:I

    .line 216
    .line 217
    goto :goto_1

    .line 218
    :cond_1
    invoke-virtual {v2, v13, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 219
    .line 220
    .line 221
    move-result v5

    .line 222
    iput v5, v1, Lcom/auris/widget/list/ListScrollerView;->m:I

    .line 223
    .line 224
    :goto_1
    const/16 v5, 0xd

    .line 225
    .line 226
    invoke-virtual {v2, v5}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    if-eqz v5, :cond_2

    .line 231
    .line 232
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    iput-object v7, v1, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 237
    .line 238
    invoke-virtual {v5, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 239
    .line 240
    .line 241
    :cond_2
    if-nez v8, :cond_3

    .line 242
    .line 243
    new-instance v7, Landroid/graphics/drawable/ColorDrawable;

    .line 244
    .line 245
    const v8, -0xff01

    .line 246
    .line 247
    .line 248
    invoke-direct {v7, v8}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 249
    .line 250
    .line 251
    iput-object v7, v1, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 252
    .line 253
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 254
    .line 255
    .line 256
    move-result-object v8

    .line 257
    invoke-virtual {v8}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 258
    .line 259
    .line 260
    move-result-object v8

    .line 261
    iget v8, v8, Landroid/util/DisplayMetrics;->density:F

    .line 262
    .line 263
    const/high16 v9, 0x41800000    # 16.0f

    .line 264
    .line 265
    mul-float v9, v9, v8

    .line 266
    .line 267
    add-float/2addr v9, v12

    .line 268
    float-to-int v9, v9

    .line 269
    iput v9, v1, Lcom/auris/widget/list/ListScrollerView;->р:I

    .line 270
    .line 271
    const/high16 v9, 0x42800000    # 64.0f

    .line 272
    .line 273
    mul-float v8, v8, v9

    .line 274
    .line 275
    add-float/2addr v8, v12

    .line 276
    float-to-int v8, v8

    .line 277
    iput v8, v1, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 278
    .line 279
    goto :goto_2

    .line 280
    :cond_3
    invoke-virtual {v8}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 281
    .line 282
    .line 283
    move-result-object v7

    .line 284
    if-eqz v7, :cond_7

    .line 285
    .line 286
    iput-object v7, v1, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 287
    .line 288
    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 289
    .line 290
    .line 291
    move-result v8

    .line 292
    iput v8, v1, Lcom/auris/widget/list/ListScrollerView;->р:I

    .line 293
    .line 294
    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 295
    .line 296
    .line 297
    move-result v8

    .line 298
    iput v8, v1, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 299
    .line 300
    :goto_2
    iget v8, v1, Lcom/auris/widget/list/ListScrollerView;->р:I

    .line 301
    .line 302
    iget v9, v1, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 303
    .line 304
    invoke-virtual {v7, v3, v3, v8, v9}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v7, v3}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v7, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 311
    .line 312
    .line 313
    if-eqz v10, :cond_4

    .line 314
    .line 315
    invoke-virtual {v10}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 316
    .line 317
    .line 318
    move-result-object v7

    .line 319
    iput-object v7, v1, Lcom/auris/widget/list/ListScrollerView;->K:Landroid/graphics/drawable/Drawable;

    .line 320
    .line 321
    invoke-virtual {v7, v3}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v7, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 325
    .line 326
    .line 327
    :cond_4
    if-eqz v11, :cond_5

    .line 328
    .line 329
    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    iput-object v7, v1, Lcom/auris/widget/list/ListScrollerView;->i:Landroid/graphics/drawable/Drawable;

    .line 334
    .line 335
    invoke-virtual {v7, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 336
    .line 337
    .line 338
    :cond_5
    invoke-virtual {v1, v6}, Landroid/view/View;->setClickable(Z)V

    .line 339
    .line 340
    .line 341
    iget-object v6, v1, Lcom/auris/widget/list/ListScrollerView;->a:Landroid/graphics/Paint;

    .line 342
    .line 343
    const/16 v7, 0x16

    .line 344
    .line 345
    const/high16 v8, -0x1000000

    .line 346
    .line 347
    invoke-virtual {v2, v7, v8}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 348
    .line 349
    .line 350
    move-result v7

    .line 351
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v6, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v6, v14}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 358
    .line 359
    .line 360
    iget-object v6, v1, Lcom/auris/widget/list/ListScrollerView;->b:Landroid/graphics/Paint;

    .line 361
    .line 362
    invoke-virtual {v6, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 363
    .line 364
    .line 365
    sget-object v7, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 366
    .line 367
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 368
    .line 369
    .line 370
    iget-object v7, v1, Lcom/auris/widget/list/ListScrollerView;->b:Landroid/graphics/Paint;

    .line 371
    .line 372
    const/4 v15, -0x1

    .line 373
    const/16 v16, 0x14

    .line 374
    .line 375
    const/4 v8, 0x0

    .line 376
    const/4 v9, 0x0

    .line 377
    const/4 v10, 0x1

    .line 378
    const/4 v11, 0x3

    .line 379
    const/4 v12, 0x2

    .line 380
    const/4 v13, 0x7

    .line 381
    const/4 v14, 0x4

    .line 382
    move-object/from16 v17, v5

    .line 383
    .line 384
    move-object v5, v0

    .line 385
    move-object/from16 v0, v17

    .line 386
    .line 387
    move-object/from16 v17, v6

    .line 388
    .line 389
    move-object v6, v2

    .line 390
    move-object/from16 v2, v17

    .line 391
    .line 392
    invoke-static/range {v4 .. v16}, Lׅ/w02;->y(Landroid/content/Context;Landroid/content/res/Resources$Theme;Landroid/content/res/TypedArray;Landroid/graphics/Paint;Lׅ/v02;IIIIIIII)Landroid/content/res/ColorStateList;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    iput-object v4, v1, Lcom/auris/widget/list/ListScrollerView;->c:Landroid/content/res/ColorStateList;

    .line 397
    .line 398
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v4}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 402
    .line 403
    .line 404
    move-result v5

    .line 405
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 409
    .line 410
    .line 411
    const/high16 v2, -0x10000

    .line 412
    .line 413
    iput v2, v1, Lcom/auris/widget/list/ListScrollerView;->с:I

    .line 414
    .line 415
    if-eqz v0, :cond_6

    .line 416
    .line 417
    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 418
    .line 419
    .line 420
    :cond_6
    return-void

    .line 421
    :cond_7
    new-instance v0, Ljava/lang/AssertionError;

    .line 422
    .line 423
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 424
    .line 425
    .line 426
    throw v0
.end method

.method public static о(Lcom/auris/widget/list/ListScrollerView;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_3

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/auris/widget/list/ListScrollerView;->u:Z

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    sget-object v2, Landroid/view/View;->ENABLED_STATE_SET:[I

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    iput-boolean v0, p0, Lcom/auris/widget/list/ListScrollerView;->u:Z

    .line 23
    .line 24
    :cond_1
    iget-object v1, p0, Lcom/auris/widget/list/ListScrollerView;->О:Lׅ/qo1;

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-interface {v1}, Lׅ/qo1;->J()V

    .line 29
    .line 30
    .line 31
    :cond_2
    const/high16 v1, -0x80000000

    .line 32
    .line 33
    iput v1, p0, Lcom/auris/widget/list/ListScrollerView;->C:I

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lcom/auris/widget/list/ListScrollerView;->setPressed(Z)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 39
    .line 40
    .line 41
    :cond_3
    return-void
.end method

.method public static с(Lׅ/h5;ZI)Z
    .locals 11

    .line 1
    invoke-virtual {p0}, Lׅ/h5;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget v3, p0, Lׅ/h5;->K:I

    .line 10
    .line 11
    and-int/2addr v3, v2

    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v3, 0x0

    .line 17
    :goto_0
    if-eq v3, p1, :cond_3

    .line 18
    .line 19
    :cond_1
    if-nez v0, :cond_4

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    const/16 v1, 0xff

    .line 24
    .line 25
    :cond_2
    if-ne p2, v1, :cond_4

    .line 26
    .line 27
    :cond_3
    invoke-virtual {p0}, Lׅ/h5;->A()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0

    .line 32
    :cond_4
    invoke-virtual {p0}, Lׅ/h5;->B()Lׅ/h5;

    .line 33
    .line 34
    .line 35
    int-to-double v0, p2

    .line 36
    const-wide v3, 0x406fe00000000000L    # 255.0

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    div-double v9, v0, v3

    .line 42
    .line 43
    const-wide/16 v6, 0xfa

    .line 44
    .line 45
    move-object v5, p0

    .line 46
    move v8, p1

    .line 47
    invoke-virtual/range {v5 .. v10}, Lׅ/h5;->y(JZD)V

    .line 48
    .line 49
    .line 50
    return v2
.end method


# virtual methods
.method public final O()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auris/widget/list/ListScrollerView;->D:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final awakenScrollBars()Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x1

    if-eq v0, v2, :cond_3

    const/4 v3, 0x3

    if-eq v0, v3, :cond_3

    .line 2
    iget v2, p0, Lcom/auris/widget/list/ListScrollerView;->w:I

    if-lez v2, :cond_1

    return v1

    :cond_1
    const/4 v2, 0x2

    if-ne v0, v2, :cond_2

    :goto_0
    return v1

    .line 3
    :cond_2
    invoke-super {p0}, Landroid/view/View;->awakenScrollBars()Z

    move-result v0

    return v0

    .line 4
    :cond_3
    invoke-virtual {p0}, Lcom/auris/widget/list/ListScrollerView;->o()Z

    move-result v0

    if-nez v0, :cond_4

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return v1

    :cond_4
    return v2
.end method

.method public final awakenScrollBars(IZ)Z
    .locals 4

    .line 6
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x1

    if-eq v0, v2, :cond_3

    const/4 v3, 0x3

    if-eq v0, v3, :cond_3

    .line 7
    iget v2, p0, Lcom/auris/widget/list/ListScrollerView;->w:I

    if-lez v2, :cond_1

    return v1

    :cond_1
    const/4 v2, 0x2

    if-ne v0, v2, :cond_2

    :goto_0
    return v1

    .line 8
    :cond_2
    invoke-super {p0, p1, p2}, Landroid/view/View;->awakenScrollBars(IZ)Z

    move-result p1

    return p1

    .line 9
    :cond_3
    invoke-virtual {p0}, Lcom/auris/widget/list/ListScrollerView;->o()Z

    move-result p1

    if-nez p1, :cond_4

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return v1

    :cond_4
    return v2
.end method

.method public final b(Z)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->E:Lׅ/vb1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/vb1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/h5;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-static {v0, p1, v1}, Lcom/auris/widget/list/ListScrollerView;->с(Lׅ/h5;ZI)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1
.end method

.method public final c(Z)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->F:Lׅ/vb1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/vb1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/h5;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auris/widget/list/ListScrollerView;->b:Landroid/graphics/Paint;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/graphics/Paint;->getAlpha()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v0, p1, v1}, Lcom/auris/widget/list/ListScrollerView;->с(Lׅ/h5;ZI)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public final computeHorizontalScrollExtent()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->x:Lׅ/ro1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/ro1;->х:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final computeHorizontalScrollOffset()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->x:Lׅ/ro1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/ro1;->Х:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final computeHorizontalScrollRange()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->x:Lׅ/ro1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/ro1;->A:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final computeVerticalScrollExtent()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->x:Lׅ/ro1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/ro1;->B:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final computeVerticalScrollOffset()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->x:Lׅ/ro1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/ro1;->А:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final computeVerticalScrollRange()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->x:Lׅ/ro1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/ro1;->В:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final d()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget-object v3, p0, Lcom/auris/widget/list/ListScrollerView;->x:Lׅ/ro1;

    .line 14
    .line 15
    if-eqz v3, :cond_4

    .line 16
    .line 17
    iget v4, v3, Lׅ/ro1;->В:I

    .line 18
    .line 19
    if-lez v4, :cond_4

    .line 20
    .line 21
    iget v5, v3, Lׅ/ro1;->А:I

    .line 22
    .line 23
    int-to-float v5, v5

    .line 24
    iget v3, v3, Lׅ/ro1;->B:I

    .line 25
    .line 26
    sub-int/2addr v4, v3

    .line 27
    int-to-float v3, v4

    .line 28
    div-float/2addr v5, v3

    .line 29
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    cmpg-float v3, v5, v4

    .line 37
    .line 38
    if-gez v3, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {v5}, Ljava/lang/Float;->isInfinite(F)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    const/high16 v4, 0x3f800000    # 1.0f

    .line 46
    .line 47
    if-nez v3, :cond_1

    .line 48
    .line 49
    cmpl-float v3, v5, v4

    .line 50
    .line 51
    if-lez v3, :cond_3

    .line 52
    .line 53
    :cond_1
    const/high16 v5, 0x3f800000    # 1.0f

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    :goto_0
    const/4 v5, 0x0

    .line 57
    :cond_3
    :goto_1
    iget v3, p0, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 58
    .line 59
    sub-int/2addr v0, v3

    .line 60
    sub-int/2addr v0, v1

    .line 61
    sub-int/2addr v0, v2

    .line 62
    int-to-float v0, v0

    .line 63
    mul-float v0, v0, v5

    .line 64
    .line 65
    int-to-float v1, v1

    .line 66
    add-float/2addr v0, v1

    .line 67
    iput v0, p0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 68
    .line 69
    :cond_4
    return-void
.end method

.method public final drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->drawableHotspotChanged(FF)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->С:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/view/View;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget v1, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq v1, v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v2, p0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    const/4 v2, 0x2

    .line 31
    if-ne v1, v2, :cond_3

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auris/widget/list/ListScrollerView;->i:Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object v1, p0, Lcom/auris/widget/list/ListScrollerView;->С:Landroid/graphics/drawable/Drawable;

    .line 47
    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_3

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 57
    .line 58
    .line 59
    :cond_3
    iget-object v1, p0, Lcom/auris/widget/list/ListScrollerView;->c:Landroid/content/res/ColorStateList;

    .line 60
    .line 61
    const/high16 v2, -0x10000

    .line 62
    .line 63
    invoke-virtual {v1, v0, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    iput v0, p0, Lcom/auris/widget/list/ListScrollerView;->с:I

    .line 68
    .line 69
    return-void
.end method

.method public final e()V
    .locals 10

    .line 1
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_b

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_a

    .line 9
    .line 10
    if-eq v0, v2, :cond_8

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    if-eq v0, v3, :cond_0

    .line 14
    .line 15
    const/4 v3, 0x3

    .line 16
    if-eq v0, v3, :cond_8

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v4, p0, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    :cond_1
    iput-boolean v2, p0, Lcom/auris/widget/list/ListScrollerView;->s:Z

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    iget v5, p0, Lcom/auris/widget/list/ListScrollerView;->g:I

    .line 41
    .line 42
    sub-int v6, v2, v5

    .line 43
    .line 44
    iget v7, p0, Lcom/auris/widget/list/ListScrollerView;->h:I

    .line 45
    .line 46
    sub-int/2addr v6, v7

    .line 47
    const/high16 v7, -0x80000000

    .line 48
    .line 49
    const/high16 v8, 0x3f000000    # 0.5f

    .line 50
    .line 51
    iget v9, p0, Lcom/auris/widget/list/ListScrollerView;->m:I

    .line 52
    .line 53
    if-ne v9, v7, :cond_2

    .line 54
    .line 55
    int-to-float v5, v2

    .line 56
    iget v6, p0, Lcom/auris/widget/list/ListScrollerView;->n:F

    .line 57
    .line 58
    mul-float v5, v5, v6

    .line 59
    .line 60
    add-float/2addr v5, v8

    .line 61
    float-to-int v6, v5

    .line 62
    sub-int/2addr v2, v6

    .line 63
    div-int/2addr v2, v3

    .line 64
    iput v2, p0, Lcom/auris/widget/list/ListScrollerView;->r:I

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const v7, 0x7fffffff

    .line 68
    .line 69
    .line 70
    if-eq v9, v7, :cond_4

    .line 71
    .line 72
    if-gtz v9, :cond_3

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    sub-int/2addr v2, v9

    .line 76
    div-int/2addr v2, v3

    .line 77
    iput v2, p0, Lcom/auris/widget/list/ListScrollerView;->r:I

    .line 78
    .line 79
    move v6, v9

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    :goto_0
    iput v5, p0, Lcom/auris/widget/list/ListScrollerView;->r:I

    .line 82
    .line 83
    :goto_1
    int-to-float v2, v6

    .line 84
    int-to-float v0, v0

    .line 85
    div-float/2addr v2, v0

    .line 86
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->j:F

    .line 87
    .line 88
    mul-float v0, v0, v2

    .line 89
    .line 90
    iget-object v5, p0, Lcom/auris/widget/list/ListScrollerView;->b:Landroid/graphics/Paint;

    .line 91
    .line 92
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5}, Landroid/graphics/Paint;->ascent()F

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    neg-float v0, v0

    .line 100
    invoke-virtual {v5}, Landroid/graphics/Paint;->descent()F

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    sub-float/2addr v0, v5

    .line 105
    iput v6, p0, Lcom/auris/widget/list/ListScrollerView;->q:I

    .line 106
    .line 107
    sub-float v0, v2, v0

    .line 108
    .line 109
    const/high16 v5, 0x40000000    # 2.0f

    .line 110
    .line 111
    div-float/2addr v0, v5

    .line 112
    sub-float v0, v2, v0

    .line 113
    .line 114
    iput v0, p0, Lcom/auris/widget/list/ListScrollerView;->e:F

    .line 115
    .line 116
    iput v2, p0, Lcom/auris/widget/list/ListScrollerView;->f:F

    .line 117
    .line 118
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    iget v5, p0, Lcom/auris/widget/list/ListScrollerView;->k:I

    .line 123
    .line 124
    sub-int/2addr v0, v5

    .line 125
    iget v5, p0, Lcom/auris/widget/list/ListScrollerView;->l:I

    .line 126
    .line 127
    sub-int/2addr v0, v5

    .line 128
    iget-object v5, p0, Lcom/auris/widget/list/ListScrollerView;->i:Landroid/graphics/drawable/Drawable;

    .line 129
    .line 130
    if-eqz v5, :cond_5

    .line 131
    .line 132
    invoke-virtual {v5, v1, v1, v0, v6}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 133
    .line 134
    .line 135
    :cond_5
    if-eqz v4, :cond_7

    .line 136
    .line 137
    add-float/2addr v2, v8

    .line 138
    float-to-int v2, v2

    .line 139
    if-gt v0, v2, :cond_6

    .line 140
    .line 141
    move v5, v0

    .line 142
    goto :goto_2

    .line 143
    :cond_6
    move v5, v2

    .line 144
    :goto_2
    sub-int/2addr v0, v5

    .line 145
    div-int/2addr v0, v3

    .line 146
    sub-int/2addr v2, v5

    .line 147
    div-int/2addr v2, v3

    .line 148
    add-int v3, v0, v5

    .line 149
    .line 150
    add-int/2addr v5, v2

    .line 151
    invoke-virtual {v4, v0, v2, v3, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 152
    .line 153
    .line 154
    :cond_7
    iput-boolean v1, p0, Lcom/auris/widget/list/ListScrollerView;->s:Z

    .line 155
    .line 156
    return-void

    .line 157
    :cond_8
    iput-boolean v2, p0, Lcom/auris/widget/list/ListScrollerView;->s:Z

    .line 158
    .line 159
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    invoke-virtual {p0}, Lcom/auris/widget/list/ListScrollerView;->getSuggestedMinimumWidth()I

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 176
    .line 177
    .line 178
    move-result v6

    .line 179
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 180
    .line 181
    .line 182
    move-result v7

    .line 183
    sub-int v5, v6, v5

    .line 184
    .line 185
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    add-int/2addr v8, v5

    .line 190
    iget-object v5, p0, Lcom/auris/widget/list/ListScrollerView;->K:Landroid/graphics/drawable/Drawable;

    .line 191
    .line 192
    if-eqz v5, :cond_9

    .line 193
    .line 194
    sub-int/2addr v6, v4

    .line 195
    sub-int/2addr v7, v3

    .line 196
    invoke-virtual {v5, v8, v0, v6, v7}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 197
    .line 198
    .line 199
    :cond_9
    invoke-virtual {p0}, Lcom/auris/widget/list/ListScrollerView;->d()V

    .line 200
    .line 201
    .line 202
    iput-boolean v1, p0, Lcom/auris/widget/list/ListScrollerView;->s:Z

    .line 203
    .line 204
    invoke-virtual {p0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :cond_a
    invoke-virtual {p0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :cond_b
    invoke-virtual {p0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 213
    .line 214
    .line 215
    return-void
.end method

.method public final f(F)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->r:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sub-float/2addr p1, v0

    .line 5
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->f:F

    .line 6
    .line 7
    div-float/2addr p1, v0

    .line 8
    float-to-double v0, p1

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    double-to-float p1, v0

    .line 14
    float-to-int p1, p1

    .line 15
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 v0, -0x1

    .line 20
    add-int/2addr p1, v0

    .line 21
    if-ge p1, v0, :cond_0

    .line 22
    .line 23
    return v0

    .line 24
    :cond_0
    return p1

    .line 25
    :cond_1
    if-gez p1, :cond_2

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    :cond_2
    return p1
.end method

.method public final g(Lׅ/qo1;)Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    invoke-virtual {p0, v1}, Lcom/auris/widget/list/ListScrollerView;->setPressed(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    if-ne v0, v2, :cond_2

    .line 22
    .line 23
    iput v1, p0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-interface {p1}, Lׅ/qo1;->J()V

    .line 28
    .line 29
    .line 30
    :cond_1
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_2
    return v1
.end method

.method public final getSuggestedMinimumHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 2
    .line 3
    return v0
.end method

.method public final getSuggestedMinimumWidth()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getMinimumWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auris/widget/list/ListScrollerView;->р:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    add-int/2addr v2, v1

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    add-int/2addr v1, v2

    .line 17
    if-le v0, v1, :cond_0

    .line 18
    .line 19
    return v0

    .line 20
    :cond_0
    return v1
.end method

.method public final h(I)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->o:Lׅ/il0;

    .line 2
    .line 3
    if-eqz v0, :cond_16

    .line 4
    .line 5
    iget v1, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 6
    .line 7
    iget v2, p0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getY()F

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    add-float/2addr v3, v2

    .line 14
    const/4 v2, 0x2

    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    iget v4, p0, Lcom/auris/widget/list/ListScrollerView;->f:F

    .line 18
    .line 19
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget v4, p0, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 25
    .line 26
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    :goto_0
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 34
    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    if-eq v1, v4, :cond_1

    .line 38
    .line 39
    const/4 v5, 0x3

    .line 40
    if-eq v1, v5, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    iget-object v5, p0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 44
    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getScaleX()F

    .line 51
    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    if-ne v1, v2, :cond_3

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    const/4 v1, 0x0

    .line 59
    :goto_2
    check-cast v0, Lcom/auris/widget/list/ListIndexerPopupView;

    .line 60
    .line 61
    iget v2, v0, Lcom/auris/widget/list/ListIndexerPopupView;->A0:I

    .line 62
    .line 63
    if-ne v2, v4, :cond_7

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    const/high16 v6, 0x3f000000    # 0.5f

    .line 70
    .line 71
    if-eqz v1, :cond_4

    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-float/2addr v3, v6

    .line 78
    float-to-int v3, v3

    .line 79
    add-int/2addr v1, v3

    .line 80
    div-int/lit8 v3, v2, 0x2

    .line 81
    .line 82
    sub-int/2addr v1, v3

    .line 83
    int-to-float v3, v1

    .line 84
    :cond_4
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    add-float/2addr v6, v3

    .line 89
    float-to-int v6, v6

    .line 90
    add-int/2addr v1, v6

    .line 91
    if-gez v1, :cond_5

    .line 92
    .line 93
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    int-to-float v1, v1

    .line 98
    neg-float v3, v1

    .line 99
    goto :goto_3

    .line 100
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    const-string v7, "null cannot be cast to non-null type android.view.View"

    .line 105
    .line 106
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    check-cast v6, Landroid/view/View;

    .line 110
    .line 111
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    add-int/2addr v1, v2

    .line 116
    if-le v1, v6, :cond_6

    .line 117
    .line 118
    sub-int/2addr v6, v2

    .line 119
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    sub-int/2addr v6, v1

    .line 124
    int-to-float v3, v6

    .line 125
    :cond_6
    :goto_3
    invoke-virtual {v0, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_7
    if-gez p1, :cond_8

    .line 130
    .line 131
    iget p1, v0, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 132
    .line 133
    if-eqz p1, :cond_16

    .line 134
    .line 135
    invoke-virtual {v0, v5}, Lcom/auris/widget/list/ListIndexerPopupView;->V(Z)V

    .line 136
    .line 137
    .line 138
    iput v5, v0, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 139
    .line 140
    return-void

    .line 141
    :cond_8
    :goto_4
    iget-object v1, v0, Lcom/auris/widget/list/ListIndexerPopupView;->x0:Lcom/auris/widget/list/PowerList;

    .line 142
    .line 143
    if-nez v1, :cond_9

    .line 144
    .line 145
    goto/16 :goto_9

    .line 146
    .line 147
    :cond_9
    iget-object v1, v1, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 148
    .line 149
    invoke-virtual {v1}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    iget-object v2, v1, Lׅ/rj0;->B:Lׅ/u9;

    .line 154
    .line 155
    check-cast v2, Lׅ/bj0;

    .line 156
    .line 157
    iget v2, v2, Lׅ/bj0;->А:I

    .line 158
    .line 159
    iget-object v3, v0, Lcom/auris/widget/list/ListIndexerPopupView;->z0:Landroid/database/CharArrayBuffer;

    .line 160
    .line 161
    iget v6, v3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 162
    .line 163
    if-lez v6, :cond_a

    .line 164
    .line 165
    iget-object v7, v3, Landroid/database/CharArrayBuffer;->data:[C

    .line 166
    .line 167
    aget-char v7, v7, v5

    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_a
    const/16 v7, 0x20

    .line 171
    .line 172
    :goto_5
    iget v8, v0, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 173
    .line 174
    if-nez v8, :cond_b

    .line 175
    .line 176
    if-eq v8, v4, :cond_b

    .line 177
    .line 178
    invoke-virtual {v0, v4}, Lcom/auris/widget/list/ListIndexerPopupView;->V(Z)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 182
    .line 183
    .line 184
    iput v4, v0, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 185
    .line 186
    :cond_b
    if-nez p1, :cond_13

    .line 187
    .line 188
    iget p1, v0, Lcom/auris/widget/list/ListIndexerPopupView;->y0:I

    .line 189
    .line 190
    if-eq v2, p1, :cond_16

    .line 191
    .line 192
    iput v2, v0, Lcom/auris/widget/list/ListIndexerPopupView;->y0:I

    .line 193
    .line 194
    invoke-static {v1}, Lׅ/yu0;->С(Lׅ/rj0;)Lׅ/f71;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    instance-of v1, p1, Lׅ/xc;

    .line 199
    .line 200
    if-eqz v1, :cond_11

    .line 201
    .line 202
    check-cast p1, Lׅ/xc;

    .line 203
    .line 204
    iget v1, p1, Lׅ/xc;->d:I

    .line 205
    .line 206
    const/4 v8, -0x1

    .line 207
    if-ne v1, v8, :cond_c

    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_c
    iget-object v8, p1, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 211
    .line 212
    if-gez v2, :cond_d

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_d
    if-eqz v8, :cond_10

    .line 216
    .line 217
    iget p1, p1, Lׅ/f71;->x:I

    .line 218
    .line 219
    if-nez p1, :cond_e

    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_e
    invoke-interface {v8, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    if-nez p1, :cond_f

    .line 227
    .line 228
    goto :goto_6

    .line 229
    :cond_f
    invoke-interface {v8, v1, v3}, Landroid/database/Cursor;->copyStringToBuffer(ILandroid/database/CharArrayBuffer;)V

    .line 230
    .line 231
    .line 232
    :cond_10
    :goto_6
    iget p1, v3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 233
    .line 234
    if-lt p1, v4, :cond_12

    .line 235
    .line 236
    iput v4, v3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 237
    .line 238
    iget-object p1, v3, Landroid/database/CharArrayBuffer;->data:[C

    .line 239
    .line 240
    aget-char v1, p1, v5

    .line 241
    .line 242
    invoke-static {v1}, Ljava/lang/Character;->toUpperCase(C)C

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    aput-char v1, p1, v5

    .line 247
    .line 248
    goto :goto_7

    .line 249
    :cond_11
    iput v5, v3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 250
    .line 251
    :cond_12
    :goto_7
    iget p1, v3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 252
    .line 253
    if-ne v6, p1, :cond_15

    .line 254
    .line 255
    if-eqz v6, :cond_16

    .line 256
    .line 257
    iget-object p1, v3, Landroid/database/CharArrayBuffer;->data:[C

    .line 258
    .line 259
    aget-char p1, p1, v5

    .line 260
    .line 261
    if-ne v7, p1, :cond_15

    .line 262
    .line 263
    goto :goto_9

    .line 264
    :cond_13
    if-lez p1, :cond_14

    .line 265
    .line 266
    const v1, 0xffff

    .line 267
    .line 268
    .line 269
    if-ge p1, v1, :cond_14

    .line 270
    .line 271
    int-to-char p1, p1

    .line 272
    invoke-static {p1}, Ljava/lang/Character;->toUpperCase(C)C

    .line 273
    .line 274
    .line 275
    move-result p1

    .line 276
    if-eq v7, p1, :cond_16

    .line 277
    .line 278
    iput v4, v3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 279
    .line 280
    iget-object v1, v3, Landroid/database/CharArrayBuffer;->data:[C

    .line 281
    .line 282
    aput-char p1, v1, v5

    .line 283
    .line 284
    goto :goto_8

    .line 285
    :cond_14
    if-gez p1, :cond_15

    .line 286
    .line 287
    iget p1, v0, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 288
    .line 289
    if-eqz p1, :cond_16

    .line 290
    .line 291
    invoke-virtual {v0, v5}, Lcom/auris/widget/list/ListIndexerPopupView;->V(Z)V

    .line 292
    .line 293
    .line 294
    iput v5, v0, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 295
    .line 296
    return-void

    .line 297
    :cond_15
    :goto_8
    invoke-virtual {v0, v3, v5}, Lcom/auris/widget/base/FastTextView;->T(Landroid/database/CharArrayBuffer;I)V

    .line 298
    .line 299
    .line 300
    :cond_16
    :goto_9
    return-void
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/list/ListScrollerView;->s:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    if-ne p1, v0, :cond_3

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget v2, p0, Lcom/auris/widget/list/ListScrollerView;->р:I

    .line 19
    .line 20
    if-ne v0, v2, :cond_1

    .line 21
    .line 22
    iget v2, p0, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 23
    .line 24
    if-eq v1, v2, :cond_2

    .line 25
    .line 26
    :cond_1
    iput v0, p0, Lcom/auris/widget/list/ListScrollerView;->р:I

    .line 27
    .line 28
    iput v1, p0, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    iput-boolean v2, p0, Lcom/auris/widget/list/ListScrollerView;->s:Z

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {p1, v2, v2, v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 35
    .line 36
    .line 37
    iput-boolean v2, p0, Lcom/auris/widget/list/ListScrollerView;->s:Z

    .line 38
    .line 39
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_3
    invoke-super {p0, p1}, Landroid/view/View;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final jumpDrawablesToCurrentState()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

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
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->С:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auris/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auris/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 23
    .line 24
    .line 25
    :cond_2
    return-void
.end method

.method public final o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->x:Lׅ/ro1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, v0, Lׅ/ro1;->B:I

    .line 6
    .line 7
    iget v0, v0, Lׅ/ro1;->В:I

    .line 8
    .line 9
    if-lt v1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p0, v0}, Lcom/auris/widget/list/ListScrollerView;->b(Z)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, v0}, Lcom/auris/widget/list/ListScrollerView;->b(Z)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    iget-object v3, p0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    if-eqz v3, :cond_1

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v4, 0x0

    .line 19
    :goto_0
    invoke-virtual {v3, v4, v2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v3, p0, Lcom/auris/widget/list/ListScrollerView;->С:Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    if-eqz v3, :cond_3

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    const/4 v4, 0x1

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    const/4 v4, 0x0

    .line 31
    :goto_1
    invoke-virtual {v3, v4, v2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 32
    .line 33
    .line 34
    :cond_3
    iget-object v3, p0, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    if-eqz v3, :cond_5

    .line 37
    .line 38
    if-nez v0, :cond_4

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_4
    const/4 v1, 0x0

    .line 42
    :goto_2
    invoke-virtual {v3, v1, v2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 43
    .line 44
    .line 45
    :cond_5
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iget-object v1, p0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v0, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v1, p0, Lcom/auris/widget/list/ListScrollerView;->С:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, v0, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v1, p0, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {v1, v0, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 24
    .line 25
    .line 26
    :cond_2
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 6
    .line 7
    const/4 v3, -0x1

    .line 8
    if-eq v2, v3, :cond_0

    .line 9
    .line 10
    if-nez v2, :cond_1

    .line 11
    .line 12
    :cond_0
    iget v2, v0, Lcom/auris/widget/list/ListScrollerView;->w:I

    .line 13
    .line 14
    if-lez v2, :cond_10

    .line 15
    .line 16
    :cond_1
    const/high16 v8, 0x3f000000    # 0.5f

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    iget-object v4, v0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    if-eqz v4, :cond_2

    .line 22
    .line 23
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-nez v5, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v5, v0, Lcom/auris/widget/list/ListScrollerView;->K:Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    if-eqz v5, :cond_3

    .line 33
    .line 34
    invoke-virtual {v5, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 35
    .line 36
    .line 37
    :cond_3
    iget v5, v0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 38
    .line 39
    const/4 v6, 0x2

    .line 40
    if-eq v5, v6, :cond_5

    .line 41
    .line 42
    iget v5, v0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 43
    .line 44
    if-eq v5, v2, :cond_4

    .line 45
    .line 46
    const/4 v6, 0x3

    .line 47
    if-ne v5, v6, :cond_5

    .line 48
    .line 49
    :cond_4
    iget-boolean v5, v0, Lcom/auris/widget/list/ListScrollerView;->v:Z

    .line 50
    .line 51
    if-nez v5, :cond_5

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/auris/widget/list/ListScrollerView;->d()V

    .line 54
    .line 55
    .line 56
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    iget v7, v0, Lcom/auris/widget/list/ListScrollerView;->р:I

    .line 65
    .line 66
    sub-int/2addr v6, v7

    .line 67
    sub-int/2addr v6, v5

    .line 68
    iget v5, v0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 69
    .line 70
    add-float/2addr v5, v8

    .line 71
    float-to-int v5, v5

    .line 72
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 73
    .line 74
    .line 75
    int-to-float v6, v6

    .line 76
    int-to-float v5, v5

    .line 77
    invoke-virtual {v1, v6, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 78
    .line 79
    .line 80
    if-eqz v4, :cond_6

    .line 81
    .line 82
    invoke-virtual {v4, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 83
    .line 84
    .line 85
    :cond_6
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 86
    .line 87
    .line 88
    :goto_0
    iget-object v7, v0, Lcom/auris/widget/list/ListScrollerView;->b:Landroid/graphics/Paint;

    .line 89
    .line 90
    invoke-virtual {v7}, Landroid/graphics/Paint;->getAlpha()I

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_10

    .line 95
    .line 96
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 97
    .line 98
    .line 99
    move-result v9

    .line 100
    iget v4, v0, Lcom/auris/widget/list/ListScrollerView;->l:I

    .line 101
    .line 102
    int-to-float v5, v4

    .line 103
    iget v6, v0, Lcom/auris/widget/list/ListScrollerView;->r:I

    .line 104
    .line 105
    int-to-float v6, v6

    .line 106
    invoke-virtual {v1, v5, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    sub-int/2addr v5, v4

    .line 114
    iget v4, v0, Lcom/auris/widget/list/ListScrollerView;->k:I

    .line 115
    .line 116
    sub-int v10, v5, v4

    .line 117
    .line 118
    int-to-float v4, v10

    .line 119
    iget-object v5, v0, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result v11

    .line 125
    div-int/lit8 v5, v10, 0x2

    .line 126
    .line 127
    int-to-float v12, v5

    .line 128
    iget v13, v0, Lcom/auris/widget/list/ListScrollerView;->e:F

    .line 129
    .line 130
    iget v14, v0, Lcom/auris/widget/list/ListScrollerView;->f:F

    .line 131
    .line 132
    invoke-virtual {v7}, Landroid/graphics/Paint;->getColor()I

    .line 133
    .line 134
    .line 135
    move-result v15

    .line 136
    iget v5, v0, Lcom/auris/widget/list/ListScrollerView;->C:I

    .line 137
    .line 138
    iget-object v6, v0, Lcom/auris/widget/list/ListScrollerView;->i:Landroid/graphics/drawable/Drawable;

    .line 139
    .line 140
    if-eqz v6, :cond_7

    .line 141
    .line 142
    invoke-virtual {v6, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 143
    .line 144
    .line 145
    :cond_7
    iput-boolean v2, v0, Lcom/auris/widget/list/ListScrollerView;->s:Z

    .line 146
    .line 147
    iget-object v2, v0, Lcom/auris/widget/list/ListScrollerView;->С:Landroid/graphics/drawable/Drawable;

    .line 148
    .line 149
    iget-object v8, v0, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 150
    .line 151
    if-eqz v8, :cond_9

    .line 152
    .line 153
    if-ne v5, v3, :cond_8

    .line 154
    .line 155
    if-eqz v2, :cond_8

    .line 156
    .line 157
    const/high16 v3, 0x3f000000    # 0.5f

    .line 158
    .line 159
    const/16 v18, 0x0

    .line 160
    .line 161
    float-to-int v6, v3

    .line 162
    add-float v17, v14, v18

    .line 163
    .line 164
    const/high16 v19, 0x3f000000    # 0.5f

    .line 165
    .line 166
    add-float v3, v17, v19

    .line 167
    .line 168
    float-to-int v3, v3

    .line 169
    move/from16 v19, v4

    .line 170
    .line 171
    const/4 v4, 0x0

    .line 172
    invoke-virtual {v2, v4, v6, v10, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 176
    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_8
    move/from16 v19, v4

    .line 180
    .line 181
    const/16 v18, 0x0

    .line 182
    .line 183
    :goto_1
    invoke-virtual {v8, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 184
    .line 185
    .line 186
    add-float v6, v18, v14

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_9
    move/from16 v19, v4

    .line 190
    .line 191
    const/16 v18, 0x0

    .line 192
    .line 193
    const/4 v6, 0x0

    .line 194
    :goto_2
    const/4 v3, 0x0

    .line 195
    :goto_3
    if-ge v3, v11, :cond_f

    .line 196
    .line 197
    iget-object v4, v0, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    move/from16 v18, v4

    .line 204
    .line 205
    iget-object v4, v0, Lcom/auris/widget/list/ListScrollerView;->d:[C

    .line 206
    .line 207
    move-object/from16 v20, v4

    .line 208
    .line 209
    const/4 v4, 0x0

    .line 210
    aput-char v18, v20, v4

    .line 211
    .line 212
    if-ne v3, v5, :cond_a

    .line 213
    .line 214
    iget v4, v0, Lcom/auris/widget/list/ListScrollerView;->с:I

    .line 215
    .line 216
    invoke-virtual {v7, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 217
    .line 218
    .line 219
    if-eqz v2, :cond_a

    .line 220
    .line 221
    const/high16 v17, 0x3f000000    # 0.5f

    .line 222
    .line 223
    add-float v4, v6, v17

    .line 224
    .line 225
    float-to-int v4, v4

    .line 226
    add-float v18, v6, v14

    .line 227
    .line 228
    move/from16 v20, v3

    .line 229
    .line 230
    add-float v3, v18, v17

    .line 231
    .line 232
    float-to-int v3, v3

    .line 233
    move/from16 v18, v5

    .line 234
    .line 235
    const/4 v5, 0x0

    .line 236
    invoke-virtual {v2, v5, v4, v10, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 240
    .line 241
    .line 242
    goto :goto_4

    .line 243
    :cond_a
    move/from16 v20, v3

    .line 244
    .line 245
    move/from16 v18, v5

    .line 246
    .line 247
    const/4 v5, 0x0

    .line 248
    const/high16 v17, 0x3f000000    # 0.5f

    .line 249
    .line 250
    :goto_4
    if-nez v20, :cond_b

    .line 251
    .line 252
    if-eqz v8, :cond_c

    .line 253
    .line 254
    :cond_b
    move v3, v6

    .line 255
    goto :goto_6

    .line 256
    :cond_c
    move/from16 v22, v6

    .line 257
    .line 258
    :goto_5
    move-object/from16 v21, v8

    .line 259
    .line 260
    move/from16 v16, v10

    .line 261
    .line 262
    move/from16 v8, v18

    .line 263
    .line 264
    move/from16 v10, v20

    .line 265
    .line 266
    move/from16 v18, v11

    .line 267
    .line 268
    move/from16 v20, v19

    .line 269
    .line 270
    const/4 v11, 0x0

    .line 271
    move-object/from16 v19, v2

    .line 272
    .line 273
    goto :goto_7

    .line 274
    :goto_6
    iget-object v6, v0, Lcom/auris/widget/list/ListScrollerView;->a:Landroid/graphics/Paint;

    .line 275
    .line 276
    invoke-virtual {v6}, Landroid/graphics/Paint;->getColor()I

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    if-eqz v4, :cond_d

    .line 281
    .line 282
    move-object v4, v2

    .line 283
    const/4 v2, 0x0

    .line 284
    const/16 v16, 0x0

    .line 285
    .line 286
    move v5, v3

    .line 287
    move/from16 v16, v19

    .line 288
    .line 289
    move-object/from16 v19, v4

    .line 290
    .line 291
    move/from16 v4, v16

    .line 292
    .line 293
    move-object/from16 v21, v8

    .line 294
    .line 295
    move/from16 v16, v10

    .line 296
    .line 297
    move/from16 v8, v18

    .line 298
    .line 299
    move/from16 v10, v20

    .line 300
    .line 301
    move/from16 v18, v11

    .line 302
    .line 303
    const/4 v11, 0x0

    .line 304
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 305
    .line 306
    .line 307
    move/from16 v22, v3

    .line 308
    .line 309
    move/from16 v20, v4

    .line 310
    .line 311
    goto :goto_7

    .line 312
    :cond_d
    move/from16 v22, v3

    .line 313
    .line 314
    goto :goto_5

    .line 315
    :goto_7
    const/4 v4, 0x1

    .line 316
    add-float v6, v22, v13

    .line 317
    .line 318
    iget-object v2, v0, Lcom/auris/widget/list/ListScrollerView;->d:[C

    .line 319
    .line 320
    const/4 v3, 0x0

    .line 321
    move-object/from16 v1, p1

    .line 322
    .line 323
    move v5, v12

    .line 324
    invoke-virtual/range {v1 .. v7}, Landroid/graphics/Canvas;->drawText([CIIFFLandroid/graphics/Paint;)V

    .line 325
    .line 326
    .line 327
    if-ne v10, v8, :cond_e

    .line 328
    .line 329
    invoke-virtual {v7, v15}, Landroid/graphics/Paint;->setColor(I)V

    .line 330
    .line 331
    .line 332
    :cond_e
    add-float v6, v22, v14

    .line 333
    .line 334
    add-int/lit8 v3, v10, 0x1

    .line 335
    .line 336
    move v12, v5

    .line 337
    move v5, v8

    .line 338
    move/from16 v10, v16

    .line 339
    .line 340
    move/from16 v11, v18

    .line 341
    .line 342
    move-object/from16 v2, v19

    .line 343
    .line 344
    move/from16 v19, v20

    .line 345
    .line 346
    move-object/from16 v8, v21

    .line 347
    .line 348
    goto/16 :goto_3

    .line 349
    .line 350
    :cond_f
    const/4 v11, 0x0

    .line 351
    iput-boolean v11, v0, Lcom/auris/widget/list/ListScrollerView;->s:Z

    .line 352
    .line 353
    invoke-virtual {v1, v9}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 354
    .line 355
    .line 356
    :cond_10
    return-void
.end method

.method public final onDrawForeground(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/view/View;->onDrawForeground(Landroid/graphics/Canvas;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sub-int/2addr p4, p2

    .line 4
    int-to-float p1, p4

    .line 5
    iget p2, p0, Lcom/auris/widget/list/ListScrollerView;->O:F

    .line 6
    .line 7
    mul-float p2, p2, p1

    .line 8
    .line 9
    const/high16 p1, 0x3f000000    # 0.5f

    .line 10
    .line 11
    add-float/2addr p2, p1

    .line 12
    invoke-virtual {p0, p2}, Landroid/view/View;->setPivotX(F)V

    .line 13
    .line 14
    .line 15
    sub-int/2addr p5, p3

    .line 16
    int-to-float p2, p5

    .line 17
    iget p3, p0, Lcom/auris/widget/list/ListScrollerView;->о:F

    .line 18
    .line 19
    mul-float p3, p3, p2

    .line 20
    .line 21
    add-float/2addr p3, p1

    .line 22
    invoke-virtual {p0, p3}, Landroid/view/View;->setPivotY(F)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/auris/widget/list/ListScrollerView;->e()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final onMeasure(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auris/widget/list/ListScrollerView;->getSuggestedMinimumWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0, p1}, Landroid/view/View;->resolveSize(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 10
    .line 11
    invoke-static {v0, p2}, Landroid/view/View;->getDefaultSize(II)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, -0x1

    .line 7
    if-eq v1, v3, :cond_31

    .line 8
    .line 9
    if-eqz v1, :cond_31

    .line 10
    .line 11
    const/4 v4, 0x2

    .line 12
    const/4 v5, 0x3

    .line 13
    const/4 v6, 0x1

    .line 14
    if-eq v1, v6, :cond_1d

    .line 15
    .line 16
    if-eq v1, v5, :cond_1d

    .line 17
    .line 18
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget v7, v0, Lcom/auris/widget/list/ListScrollerView;->r:I

    .line 23
    .line 24
    iget v8, v0, Lcom/auris/widget/list/ListScrollerView;->q:I

    .line 25
    .line 26
    add-int/2addr v8, v7

    .line 27
    iget-object v9, v0, Lcom/auris/widget/list/ListScrollerView;->О:Lׅ/qo1;

    .line 28
    .line 29
    if-nez v9, :cond_0

    .line 30
    .line 31
    goto/16 :goto_9

    .line 32
    .line 33
    :cond_0
    instance-of v10, v9, Lׅ/oo1;

    .line 34
    .line 35
    iget-object v11, v0, Lcom/auris/widget/list/ListScrollerView;->G:Lׅ/u70;

    .line 36
    .line 37
    if-eqz v10, :cond_2

    .line 38
    .line 39
    move-object v10, v9

    .line 40
    check-cast v10, Lׅ/oo1;

    .line 41
    .line 42
    check-cast v10, Lcom/auris/widget/list/PowerList;

    .line 43
    .line 44
    iget v10, v10, Lcom/auris/widget/list/PowerList;->О:I

    .line 45
    .line 46
    and-int/lit8 v10, v10, 0x8

    .line 47
    .line 48
    if-nez v10, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget v1, v0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 52
    .line 53
    if-ne v1, v4, :cond_31

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-interface {v1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Landroid/view/ViewConfiguration;->getPressedStateDuration()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    int-to-long v3, v1

    .line 67
    invoke-virtual {v0, v11, v3, v4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 68
    .line 69
    .line 70
    return v2

    .line 71
    :cond_2
    :goto_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    const/4 v12, 0x0

    .line 76
    sget-object v13, Landroid/view/View;->ENABLED_STATE_SET:[I

    .line 77
    .line 78
    sget-object v14, Landroid/view/View;->PRESSED_ENABLED_STATE_SET:[I

    .line 79
    .line 80
    iget-object v15, v0, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 81
    .line 82
    if-eqz v10, :cond_10

    .line 83
    .line 84
    if-eq v10, v6, :cond_e

    .line 85
    .line 86
    if-eq v10, v4, :cond_3

    .line 87
    .line 88
    if-eq v10, v5, :cond_e

    .line 89
    .line 90
    goto/16 :goto_9

    .line 91
    .line 92
    :cond_3
    iget v10, v0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 93
    .line 94
    if-eq v10, v4, :cond_4

    .line 95
    .line 96
    goto/16 :goto_9

    .line 97
    .line 98
    :cond_4
    int-to-float v4, v7

    .line 99
    cmpl-float v4, v1, v4

    .line 100
    .line 101
    if-lez v4, :cond_29

    .line 102
    .line 103
    int-to-float v4, v8

    .line 104
    cmpg-float v4, v1, v4

    .line 105
    .line 106
    if-gez v4, :cond_29

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Lcom/auris/widget/list/ListScrollerView;->f(F)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    iget v7, v0, Lcom/auris/widget/list/ListScrollerView;->C:I

    .line 113
    .line 114
    if-eq v4, v7, :cond_7

    .line 115
    .line 116
    if-eqz v15, :cond_6

    .line 117
    .line 118
    if-ne v4, v3, :cond_5

    .line 119
    .line 120
    iget-boolean v7, v0, Lcom/auris/widget/list/ListScrollerView;->u:Z

    .line 121
    .line 122
    if-nez v7, :cond_6

    .line 123
    .line 124
    invoke-virtual {v15, v14}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 125
    .line 126
    .line 127
    iput-boolean v6, v0, Lcom/auris/widget/list/ListScrollerView;->u:Z

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_5
    iget-boolean v7, v0, Lcom/auris/widget/list/ListScrollerView;->u:Z

    .line 131
    .line 132
    if-eqz v7, :cond_6

    .line 133
    .line 134
    invoke-virtual {v15, v13}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 135
    .line 136
    .line 137
    iput-boolean v2, v0, Lcom/auris/widget/list/ListScrollerView;->u:Z

    .line 138
    .line 139
    :cond_6
    :goto_1
    invoke-static {v0, v5}, Lׅ/e0;->р(Landroid/view/View;I)V

    .line 140
    .line 141
    .line 142
    :cond_7
    iput v1, v0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 143
    .line 144
    iput v4, v0, Lcom/auris/widget/list/ListScrollerView;->C:I

    .line 145
    .line 146
    iget-object v1, v0, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-lt v4, v1, :cond_8

    .line 153
    .line 154
    iget-object v1, v0, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    add-int/lit8 v4, v1, -0x1

    .line 161
    .line 162
    :cond_8
    if-ne v4, v3, :cond_a

    .line 163
    .line 164
    instance-of v1, v9, Lׅ/u61;

    .line 165
    .line 166
    if-eqz v1, :cond_9

    .line 167
    .line 168
    check-cast v9, Lׅ/u61;

    .line 169
    .line 170
    invoke-interface {v9, v2}, Lׅ/u61;->A(I)V

    .line 171
    .line 172
    .line 173
    const/4 v2, -0x1

    .line 174
    goto :goto_2

    .line 175
    :cond_9
    new-instance v1, Ljava/lang/AssertionError;

    .line 176
    .line 177
    invoke-direct {v1, v9}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    throw v1

    .line 181
    :cond_a
    instance-of v1, v9, Lׅ/c71;

    .line 182
    .line 183
    if-eqz v1, :cond_d

    .line 184
    .line 185
    move-object v1, v9

    .line 186
    check-cast v1, Lׅ/c71;

    .line 187
    .line 188
    check-cast v1, Lcom/auris/widget/list/PowerList;

    .line 189
    .line 190
    iget-object v1, v1, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 191
    .line 192
    invoke-virtual {v1}, Lׅ/vj0;->K()Lׅ/f71;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    instance-of v5, v1, Lׅ/xc;

    .line 197
    .line 198
    if-eqz v5, :cond_b

    .line 199
    .line 200
    move-object v12, v1

    .line 201
    check-cast v12, Lׅ/xc;

    .line 202
    .line 203
    :cond_b
    if-eqz v12, :cond_d

    .line 204
    .line 205
    invoke-virtual {v12, v4}, Lׅ/xc;->n(I)I

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    if-eq v1, v3, :cond_d

    .line 210
    .line 211
    instance-of v2, v9, Lׅ/u61;

    .line 212
    .line 213
    if-eqz v2, :cond_c

    .line 214
    .line 215
    check-cast v9, Lׅ/u61;

    .line 216
    .line 217
    invoke-interface {v9, v1}, Lׅ/u61;->A(I)V

    .line 218
    .line 219
    .line 220
    iget-object v1, v0, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 221
    .line 222
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    goto :goto_2

    .line 227
    :cond_c
    new-instance v1, Ljava/lang/AssertionError;

    .line 228
    .line 229
    invoke-direct {v1, v9}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    throw v1

    .line 233
    :cond_d
    :goto_2
    invoke-virtual {v0, v2}, Lcom/auris/widget/list/ListScrollerView;->h(I)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 237
    .line 238
    .line 239
    return v6

    .line 240
    :cond_e
    iget v1, v0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 241
    .line 242
    if-ne v1, v4, :cond_f

    .line 243
    .line 244
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-interface {v1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 249
    .line 250
    .line 251
    invoke-static {}, Landroid/view/ViewConfiguration;->getPressedStateDuration()I

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    int-to-long v1, v1

    .line 256
    invoke-virtual {v0, v11, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 257
    .line 258
    .line 259
    return v6

    .line 260
    :cond_f
    return v2

    .line 261
    :cond_10
    invoke-virtual {v0, v11}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 262
    .line 263
    .line 264
    int-to-float v7, v7

    .line 265
    cmpl-float v7, v1, v7

    .line 266
    .line 267
    if-lez v7, :cond_12

    .line 268
    .line 269
    int-to-float v10, v8

    .line 270
    cmpg-float v10, v1, v10

    .line 271
    .line 272
    if-gez v10, :cond_12

    .line 273
    .line 274
    iput v4, v0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 275
    .line 276
    invoke-interface {v9}, Lׅ/qo1;->D0()Lׅ/w71;

    .line 277
    .line 278
    .line 279
    move-result-object v10

    .line 280
    instance-of v11, v10, Lׅ/hc;

    .line 281
    .line 282
    if-eqz v11, :cond_11

    .line 283
    .line 284
    check-cast v10, Lׅ/hc;

    .line 285
    .line 286
    invoke-virtual {v10}, Lׅ/hc;->x()V

    .line 287
    .line 288
    .line 289
    :cond_11
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 290
    .line 291
    .line 292
    move-result-object v10

    .line 293
    invoke-interface {v10, v6}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 294
    .line 295
    .line 296
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 297
    .line 298
    .line 299
    move-result v10

    .line 300
    invoke-virtual {v0, v10, v1}, Lcom/auris/widget/list/ListScrollerView;->drawableHotspotChanged(FF)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v6}, Lcom/auris/widget/list/ListScrollerView;->setPressed(Z)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 307
    .line 308
    .line 309
    :cond_12
    iget v10, v0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 310
    .line 311
    if-eq v10, v4, :cond_13

    .line 312
    .line 313
    goto/16 :goto_9

    .line 314
    .line 315
    :cond_13
    if-lez v7, :cond_29

    .line 316
    .line 317
    int-to-float v4, v8

    .line 318
    cmpg-float v4, v1, v4

    .line 319
    .line 320
    if-gez v4, :cond_29

    .line 321
    .line 322
    invoke-virtual {v0, v1}, Lcom/auris/widget/list/ListScrollerView;->f(F)I

    .line 323
    .line 324
    .line 325
    move-result v4

    .line 326
    iget v7, v0, Lcom/auris/widget/list/ListScrollerView;->C:I

    .line 327
    .line 328
    if-eq v4, v7, :cond_16

    .line 329
    .line 330
    if-eqz v15, :cond_15

    .line 331
    .line 332
    if-ne v4, v3, :cond_14

    .line 333
    .line 334
    iget-boolean v7, v0, Lcom/auris/widget/list/ListScrollerView;->u:Z

    .line 335
    .line 336
    if-nez v7, :cond_15

    .line 337
    .line 338
    invoke-virtual {v15, v14}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 339
    .line 340
    .line 341
    iput-boolean v6, v0, Lcom/auris/widget/list/ListScrollerView;->u:Z

    .line 342
    .line 343
    goto :goto_3

    .line 344
    :cond_14
    iget-boolean v7, v0, Lcom/auris/widget/list/ListScrollerView;->u:Z

    .line 345
    .line 346
    if-eqz v7, :cond_15

    .line 347
    .line 348
    invoke-virtual {v15, v13}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 349
    .line 350
    .line 351
    iput-boolean v2, v0, Lcom/auris/widget/list/ListScrollerView;->u:Z

    .line 352
    .line 353
    :cond_15
    :goto_3
    invoke-static {v0, v5}, Lׅ/e0;->р(Landroid/view/View;I)V

    .line 354
    .line 355
    .line 356
    :cond_16
    iput v1, v0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 357
    .line 358
    iput v4, v0, Lcom/auris/widget/list/ListScrollerView;->C:I

    .line 359
    .line 360
    iget-object v1, v0, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 361
    .line 362
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    if-lt v4, v1, :cond_17

    .line 367
    .line 368
    iget-object v1, v0, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 369
    .line 370
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    add-int/lit8 v4, v1, -0x1

    .line 375
    .line 376
    :cond_17
    if-ne v4, v3, :cond_19

    .line 377
    .line 378
    instance-of v1, v9, Lׅ/u61;

    .line 379
    .line 380
    if-eqz v1, :cond_18

    .line 381
    .line 382
    check-cast v9, Lׅ/u61;

    .line 383
    .line 384
    invoke-interface {v9, v2}, Lׅ/u61;->A(I)V

    .line 385
    .line 386
    .line 387
    const/4 v2, -0x1

    .line 388
    goto :goto_4

    .line 389
    :cond_18
    new-instance v1, Ljava/lang/AssertionError;

    .line 390
    .line 391
    invoke-direct {v1, v9}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    throw v1

    .line 395
    :cond_19
    instance-of v1, v9, Lׅ/c71;

    .line 396
    .line 397
    if-eqz v1, :cond_1c

    .line 398
    .line 399
    move-object v1, v9

    .line 400
    check-cast v1, Lׅ/c71;

    .line 401
    .line 402
    check-cast v1, Lcom/auris/widget/list/PowerList;

    .line 403
    .line 404
    iget-object v1, v1, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 405
    .line 406
    invoke-virtual {v1}, Lׅ/vj0;->K()Lׅ/f71;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    instance-of v5, v1, Lׅ/xc;

    .line 411
    .line 412
    if-eqz v5, :cond_1a

    .line 413
    .line 414
    move-object v12, v1

    .line 415
    check-cast v12, Lׅ/xc;

    .line 416
    .line 417
    :cond_1a
    if-eqz v12, :cond_1c

    .line 418
    .line 419
    invoke-virtual {v12, v4}, Lׅ/xc;->n(I)I

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    if-eq v1, v3, :cond_1c

    .line 424
    .line 425
    instance-of v2, v9, Lׅ/u61;

    .line 426
    .line 427
    if-eqz v2, :cond_1b

    .line 428
    .line 429
    check-cast v9, Lׅ/u61;

    .line 430
    .line 431
    invoke-interface {v9, v1}, Lׅ/u61;->A(I)V

    .line 432
    .line 433
    .line 434
    iget-object v1, v0, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 435
    .line 436
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 437
    .line 438
    .line 439
    move-result v2

    .line 440
    goto :goto_4

    .line 441
    :cond_1b
    new-instance v1, Ljava/lang/AssertionError;

    .line 442
    .line 443
    invoke-direct {v1, v9}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    throw v1

    .line 447
    :cond_1c
    :goto_4
    invoke-virtual {v0, v2}, Lcom/auris/widget/list/ListScrollerView;->h(I)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 451
    .line 452
    .line 453
    return v6

    .line 454
    :cond_1d
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 455
    .line 456
    .line 457
    move-result v1

    .line 458
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 459
    .line 460
    .line 461
    move-result v3

    .line 462
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 463
    .line 464
    .line 465
    move-result-wide v7

    .line 466
    iput-wide v7, v0, Lcom/auris/widget/list/ListScrollerView;->D:J

    .line 467
    .line 468
    iget-object v7, v0, Lcom/auris/widget/list/ListScrollerView;->О:Lׅ/qo1;

    .line 469
    .line 470
    if-nez v7, :cond_1e

    .line 471
    .line 472
    goto/16 :goto_9

    .line 473
    .line 474
    :cond_1e
    instance-of v8, v7, Lׅ/oo1;

    .line 475
    .line 476
    if-eqz v8, :cond_20

    .line 477
    .line 478
    move-object v8, v7

    .line 479
    check-cast v8, Lׅ/oo1;

    .line 480
    .line 481
    check-cast v8, Lcom/auris/widget/list/PowerList;

    .line 482
    .line 483
    iget v8, v8, Lcom/auris/widget/list/PowerList;->О:I

    .line 484
    .line 485
    and-int/lit8 v8, v8, 0x8

    .line 486
    .line 487
    if-nez v8, :cond_1f

    .line 488
    .line 489
    goto :goto_5

    .line 490
    :cond_1f
    invoke-virtual {v0, v7}, Lcom/auris/widget/list/ListScrollerView;->g(Lׅ/qo1;)Z

    .line 491
    .line 492
    .line 493
    return v2

    .line 494
    :cond_20
    :goto_5
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 495
    .line 496
    .line 497
    move-result v8

    .line 498
    iget-object v9, v0, Lcom/auris/widget/list/ListScrollerView;->H:Landroid/graphics/PointF;

    .line 499
    .line 500
    if-eqz v8, :cond_30

    .line 501
    .line 502
    if-eq v8, v6, :cond_2f

    .line 503
    .line 504
    if-eq v8, v4, :cond_21

    .line 505
    .line 506
    if-eq v8, v5, :cond_2f

    .line 507
    .line 508
    goto/16 :goto_9

    .line 509
    .line 510
    :cond_21
    iget v8, v0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 511
    .line 512
    if-nez v8, :cond_22

    .line 513
    .line 514
    goto/16 :goto_9

    .line 515
    .line 516
    :cond_22
    const/4 v10, 0x0

    .line 517
    if-ne v8, v6, :cond_2a

    .line 518
    .line 519
    iget v8, v9, Landroid/graphics/PointF;->x:F

    .line 520
    .line 521
    sub-float/2addr v3, v8

    .line 522
    iget v8, v9, Landroid/graphics/PointF;->y:F

    .line 523
    .line 524
    sub-float/2addr v1, v8

    .line 525
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 526
    .line 527
    .line 528
    move-result-object v8

    .line 529
    invoke-static {v8}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 530
    .line 531
    .line 532
    move-result-object v8

    .line 533
    invoke-virtual {v8}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 534
    .line 535
    .line 536
    move-result v8

    .line 537
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 538
    .line 539
    .line 540
    move-result v11

    .line 541
    int-to-float v8, v8

    .line 542
    cmpl-float v11, v11, v8

    .line 543
    .line 544
    if-gez v11, :cond_23

    .line 545
    .line 546
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 547
    .line 548
    .line 549
    move-result v11

    .line 550
    cmpl-float v11, v11, v8

    .line 551
    .line 552
    if-ltz v11, :cond_28

    .line 553
    .line 554
    :cond_23
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 555
    .line 556
    .line 557
    move-result v11

    .line 558
    cmpl-float v11, v11, v8

    .line 559
    .line 560
    if-ltz v11, :cond_25

    .line 561
    .line 562
    cmpl-float v3, v3, v10

    .line 563
    .line 564
    if-lez v3, :cond_24

    .line 565
    .line 566
    iget v3, v9, Landroid/graphics/PointF;->x:F

    .line 567
    .line 568
    add-float/2addr v3, v8

    .line 569
    iput v3, v9, Landroid/graphics/PointF;->x:F

    .line 570
    .line 571
    goto :goto_6

    .line 572
    :cond_24
    iget v3, v9, Landroid/graphics/PointF;->x:F

    .line 573
    .line 574
    sub-float/2addr v3, v8

    .line 575
    iput v3, v9, Landroid/graphics/PointF;->x:F

    .line 576
    .line 577
    :cond_25
    :goto_6
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 578
    .line 579
    .line 580
    move-result v3

    .line 581
    cmpl-float v3, v3, v8

    .line 582
    .line 583
    if-ltz v3, :cond_27

    .line 584
    .line 585
    cmpl-float v1, v1, v10

    .line 586
    .line 587
    if-lez v1, :cond_26

    .line 588
    .line 589
    iget v1, v9, Landroid/graphics/PointF;->y:F

    .line 590
    .line 591
    add-float/2addr v1, v8

    .line 592
    iput v1, v9, Landroid/graphics/PointF;->y:F

    .line 593
    .line 594
    goto :goto_7

    .line 595
    :cond_26
    iget v1, v9, Landroid/graphics/PointF;->y:F

    .line 596
    .line 597
    sub-float/2addr v1, v8

    .line 598
    iput v1, v9, Landroid/graphics/PointF;->y:F

    .line 599
    .line 600
    :cond_27
    :goto_7
    invoke-interface {v7}, Lׅ/o22;->u()Z

    .line 601
    .line 602
    .line 603
    move-result v1

    .line 604
    if-eqz v1, :cond_28

    .line 605
    .line 606
    iput v4, v0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 607
    .line 608
    iget v1, v9, Landroid/graphics/PointF;->y:F

    .line 609
    .line 610
    iput v1, v0, Lcom/auris/widget/list/ListScrollerView;->Р:F

    .line 611
    .line 612
    invoke-interface {v7}, Lׅ/qo1;->D0()Lׅ/w71;

    .line 613
    .line 614
    .line 615
    move-result-object v1

    .line 616
    instance-of v3, v1, Lׅ/hc;

    .line 617
    .line 618
    if-eqz v3, :cond_28

    .line 619
    .line 620
    check-cast v1, Lׅ/hc;

    .line 621
    .line 622
    invoke-virtual {v1}, Lׅ/hc;->x()V

    .line 623
    .line 624
    .line 625
    :cond_28
    iget v1, v0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 626
    .line 627
    if-ne v1, v5, :cond_29

    .line 628
    .line 629
    invoke-virtual {v0, v2}, Lcom/auris/widget/list/ListScrollerView;->h(I)V

    .line 630
    .line 631
    .line 632
    :cond_29
    return v6

    .line 633
    :cond_2a
    if-ne v8, v4, :cond_31

    .line 634
    .line 635
    iget v3, v0, Lcom/auris/widget/list/ListScrollerView;->Р:F

    .line 636
    .line 637
    sub-float v3, v1, v3

    .line 638
    .line 639
    iget v4, v0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 640
    .line 641
    add-float/2addr v4, v3

    .line 642
    iput v4, v0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 643
    .line 644
    iput v1, v0, Lcom/auris/widget/list/ListScrollerView;->Р:F

    .line 645
    .line 646
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 647
    .line 648
    .line 649
    move-result v1

    .line 650
    int-to-float v1, v1

    .line 651
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 652
    .line 653
    .line 654
    move-result v4

    .line 655
    iget v8, v0, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 656
    .line 657
    sub-int/2addr v4, v8

    .line 658
    int-to-float v4, v4

    .line 659
    sub-float/2addr v4, v1

    .line 660
    iget v8, v0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 661
    .line 662
    cmpg-float v9, v8, v1

    .line 663
    .line 664
    if-gez v9, :cond_2b

    .line 665
    .line 666
    sub-float v8, v1, v8

    .line 667
    .line 668
    add-float/2addr v3, v8

    .line 669
    iput v1, v0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 670
    .line 671
    goto :goto_8

    .line 672
    :cond_2b
    cmpl-float v1, v8, v4

    .line 673
    .line 674
    if-lez v1, :cond_2c

    .line 675
    .line 676
    sub-float v1, v4, v8

    .line 677
    .line 678
    add-float/2addr v3, v1

    .line 679
    iput v4, v0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 680
    .line 681
    :cond_2c
    :goto_8
    iget-object v1, v0, Lcom/auris/widget/list/ListScrollerView;->x:Lׅ/ro1;

    .line 682
    .line 683
    if-eqz v1, :cond_2d

    .line 684
    .line 685
    iget v8, v1, Lׅ/ro1;->В:I

    .line 686
    .line 687
    iget v1, v1, Lׅ/ro1;->B:I

    .line 688
    .line 689
    sub-int/2addr v8, v1

    .line 690
    int-to-float v1, v8

    .line 691
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 692
    .line 693
    .line 694
    move-result v8

    .line 695
    int-to-float v8, v8

    .line 696
    sub-float/2addr v4, v8

    .line 697
    div-float/2addr v1, v4

    .line 698
    neg-float v3, v3

    .line 699
    mul-float v3, v3, v1

    .line 700
    .line 701
    invoke-interface {v7, v10, v3, v6}, Lׅ/qo1;->В(FFZ)V

    .line 702
    .line 703
    .line 704
    :cond_2d
    iget v1, v0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 705
    .line 706
    if-ne v1, v5, :cond_2e

    .line 707
    .line 708
    invoke-virtual {v0, v2}, Lcom/auris/widget/list/ListScrollerView;->h(I)V

    .line 709
    .line 710
    .line 711
    :cond_2e
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 712
    .line 713
    .line 714
    return v6

    .line 715
    :cond_2f
    invoke-virtual {v0, v7}, Lcom/auris/widget/list/ListScrollerView;->g(Lׅ/qo1;)Z

    .line 716
    .line 717
    .line 718
    move-result v1

    .line 719
    return v1

    .line 720
    :cond_30
    iget v3, v0, Lcom/auris/widget/list/ListScrollerView;->P:F

    .line 721
    .line 722
    cmpl-float v4, v1, v3

    .line 723
    .line 724
    if-ltz v4, :cond_31

    .line 725
    .line 726
    iget v4, v0, Lcom/auris/widget/list/ListScrollerView;->p:I

    .line 727
    .line 728
    int-to-float v4, v4

    .line 729
    add-float/2addr v3, v4

    .line 730
    cmpg-float v3, v1, v3

    .line 731
    .line 732
    if-gtz v3, :cond_31

    .line 733
    .line 734
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 735
    .line 736
    .line 737
    move-result v2

    .line 738
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 739
    .line 740
    .line 741
    move-result v3

    .line 742
    invoke-virtual {v9, v2, v3}, Landroid/graphics/PointF;->set(FF)V

    .line 743
    .line 744
    .line 745
    iput v6, v0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 746
    .line 747
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 748
    .line 749
    .line 750
    move-result-object v2

    .line 751
    invoke-interface {v2, v6}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 752
    .line 753
    .line 754
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 755
    .line 756
    .line 757
    move-result v2

    .line 758
    invoke-virtual {v0, v2, v1}, Lcom/auris/widget/list/ListScrollerView;->drawableHotspotChanged(FF)V

    .line 759
    .line 760
    .line 761
    invoke-virtual {v0, v6}, Lcom/auris/widget/list/ListScrollerView;->setPressed(Z)V

    .line 762
    .line 763
    .line 764
    return v6

    .line 765
    :cond_31
    :goto_9
    return v2
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setPressed(Z)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setPressed(Z)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v0, v3, :cond_0

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-static {p0}, Lׅ/yu0;->Р(Landroid/view/View;)Lׅ/yn1;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    if-eqz v4, :cond_8

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    new-array v5, v3, [I

    .line 23
    .line 24
    const v6, 0x7f0d0146

    .line 25
    .line 26
    .line 27
    aput v6, v5, v2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v5, 0x0

    .line 31
    :goto_0
    const/high16 v6, 0x3e800000    # 0.25f

    .line 32
    .line 33
    check-cast v4, Lׅ/do1;

    .line 34
    .line 35
    invoke-virtual {v4, p0, v5, v6}, Lׅ/do1;->К(Landroid/view/View;[IF)Z

    .line 36
    .line 37
    .line 38
    :goto_1
    iget-object v4, p0, Lcom/auris/widget/list/ListScrollerView;->o:Lׅ/il0;

    .line 39
    .line 40
    if-eqz v4, :cond_7

    .line 41
    .line 42
    const/4 v5, 0x2

    .line 43
    if-eq v0, v5, :cond_2

    .line 44
    .line 45
    if-eq v0, v1, :cond_2

    .line 46
    .line 47
    check-cast v4, Lcom/auris/widget/list/ListIndexerPopupView;

    .line 48
    .line 49
    iget p1, v4, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 50
    .line 51
    if-eqz p1, :cond_7

    .line 52
    .line 53
    invoke-virtual {v4, v2}, Lcom/auris/widget/list/ListIndexerPopupView;->V(Z)V

    .line 54
    .line 55
    .line 56
    iput v2, v4, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    if-eqz p1, :cond_6

    .line 60
    .line 61
    const/4 p1, -0x1

    .line 62
    invoke-virtual {p0, p1}, Lcom/auris/widget/list/ListScrollerView;->h(I)V

    .line 63
    .line 64
    .line 65
    if-ne v0, v5, :cond_3

    .line 66
    .line 67
    const/4 p1, 0x1

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    const/4 p1, 0x0

    .line 70
    :goto_2
    check-cast v4, Lcom/auris/widget/list/ListIndexerPopupView;

    .line 71
    .line 72
    iget v0, v4, Lcom/auris/widget/list/ListIndexerPopupView;->B0:I

    .line 73
    .line 74
    iget-object v1, v4, Lcom/auris/widget/list/ListIndexerPopupView;->x0:Lcom/auris/widget/list/PowerList;

    .line 75
    .line 76
    if-nez v1, :cond_4

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    iget-object v1, v1, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 80
    .line 81
    invoke-virtual {v1}, Lׅ/vj0;->K()Lׅ/f71;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    instance-of v1, v1, Lׅ/xc;

    .line 86
    .line 87
    if-eqz v1, :cond_7

    .line 88
    .line 89
    iget v1, v4, Lcom/auris/widget/list/ListIndexerPopupView;->A0:I

    .line 90
    .line 91
    if-ne v1, v3, :cond_5

    .line 92
    .line 93
    if-nez p1, :cond_5

    .line 94
    .line 95
    iget-boolean p1, v4, Lcom/auris/widget/list/ListIndexerPopupView;->C0:Z

    .line 96
    .line 97
    if-nez p1, :cond_7

    .line 98
    .line 99
    invoke-virtual {v4}, Landroid/view/View;->getTranslationX()F

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    int-to-float v0, v0

    .line 104
    add-float/2addr p1, v0

    .line 105
    invoke-virtual {v4, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 106
    .line 107
    .line 108
    iput-boolean v3, v4, Lcom/auris/widget/list/ListIndexerPopupView;->C0:Z

    .line 109
    .line 110
    return-void

    .line 111
    :cond_5
    iget-boolean p1, v4, Lcom/auris/widget/list/ListIndexerPopupView;->C0:Z

    .line 112
    .line 113
    if-eqz p1, :cond_7

    .line 114
    .line 115
    invoke-virtual {v4}, Landroid/view/View;->getTranslationX()F

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    int-to-float v0, v0

    .line 120
    sub-float/2addr p1, v0

    .line 121
    invoke-virtual {v4, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 122
    .line 123
    .line 124
    iput-boolean v2, v4, Lcom/auris/widget/list/ListIndexerPopupView;->C0:Z

    .line 125
    .line 126
    return-void

    .line 127
    :cond_6
    check-cast v4, Lcom/auris/widget/list/ListIndexerPopupView;

    .line 128
    .line 129
    iget p1, v4, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 130
    .line 131
    if-eqz p1, :cond_7

    .line 132
    .line 133
    invoke-virtual {v4, v2}, Lcom/auris/widget/list/ListIndexerPopupView;->V(Z)V

    .line 134
    .line 135
    .line 136
    iput v2, v4, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 137
    .line 138
    :cond_7
    :goto_3
    return-void

    .line 139
    :cond_8
    new-instance p1, Ljava/lang/AssertionError;

    .line 140
    .line 141
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    throw p1
.end method

.method public final setVisibility(I)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v3, 0x0

    .line 15
    :goto_0
    invoke-virtual {v2, v3, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v2, p0, Lcom/auris/widget/list/ListScrollerView;->С:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    if-eqz v2, :cond_3

    .line 21
    .line 22
    if-nez p1, :cond_2

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    const/4 v3, 0x0

    .line 27
    :goto_1
    invoke-virtual {v2, v3, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 28
    .line 29
    .line 30
    :cond_3
    iget-object v2, p0, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    if-eqz v2, :cond_5

    .line 33
    .line 34
    if-nez p1, :cond_4

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_4
    const/4 v0, 0x0

    .line 38
    :goto_2
    invoke-virtual {v2, v0, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 39
    .line 40
    .line 41
    :cond_5
    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->С:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    if-eq v0, p1, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->i:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    if-eq v0, p1, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auris/widget/list/ListScrollerView;->t:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    if-eq v0, p1, :cond_1

    .line 16
    .line 17
    invoke-super {p0, p1}, Landroid/view/View;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return p1

    .line 26
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 27
    return p1
.end method

.method public final y(I)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_6

    .line 4
    .line 5
    iput p1, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    if-eq p1, v1, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-eq p1, v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-virtual {p0, v1}, Lcom/auris/widget/list/ListScrollerView;->c(Z)Z

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v2}, Lcom/auris/widget/list/ListScrollerView;->b(Z)Z

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {p0, v2}, Lcom/auris/widget/list/ListScrollerView;->c(Z)Z

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/auris/widget/list/ListScrollerView;->o()Z

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    invoke-virtual {p0, v2}, Lcom/auris/widget/list/ListScrollerView;->c(Z)Z

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v2}, Lcom/auris/widget/list/ListScrollerView;->b(Z)Z

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    invoke-virtual {p0, v2}, Lcom/auris/widget/list/ListScrollerView;->c(Z)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_5

    .line 49
    .line 50
    invoke-virtual {p0, v2}, Lcom/auris/widget/list/ListScrollerView;->b(Z)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_5

    .line 55
    .line 56
    iget p1, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 57
    .line 58
    if-ne p1, v0, :cond_4

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_4
    const/4 v1, 0x0

    .line 62
    :goto_0
    invoke-virtual {p0, v1}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 63
    .line 64
    .line 65
    :cond_5
    :goto_1
    invoke-virtual {p0}, Lcom/auris/widget/list/ListScrollerView;->e()V

    .line 66
    .line 67
    .line 68
    :cond_6
    return-void
.end method

.method public final К(Lׅ/ro1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/widget/list/ListScrollerView;->x:Lׅ/ro1;

    .line 2
    .line 3
    return-void
.end method

.method public final Н(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/widget/list/ListScrollerView;->z:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final О(Lׅ/qo1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/widget/list/ListScrollerView;->О:Lׅ/qo1;

    .line 2
    .line 3
    return-void
.end method

.method public final Х()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->A:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    return v1
.end method

.method public final у()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auris/widget/list/ListScrollerView;->B:I

    .line 2
    .line 3
    return v0
.end method

.method public final х(Lׅ/il0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/widget/list/ListScrollerView;->o:Lׅ/il0;

    .line 2
    .line 3
    return-void
.end method
