.class public final Lcom/maxmpz/widget/player/Help;
.super Lcom/maxmpz/widget/base/TextView;
.source "_"


# instance fields
.field public final A:F

.field public final H:Landroid/graphics/Path;

.field public final K:F

.field public final P:F

.field public final p:Ljava/util/ArrayList;

.field public final x:Landroid/graphics/Paint;

.field public final y:F

.field public final О:[I

.field public final Р:Landroid/graphics/Paint;

.field public final р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 10

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/widget/player/Help;->p:Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    new-array v2, v1, [I

    .line 13
    .line 14
    iput-object v2, p0, Lcom/maxmpz/widget/player/Help;->О:[I

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {p0, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 18
    .line 19
    .line 20
    sget-object v3, Lׅ/m91;->z:[I

    .line 21
    .line 22
    invoke-virtual {p1, p2, v3, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    const/4 v3, 0x1

    .line 27
    const/16 v4, 0x20

    .line 28
    .line 29
    invoke-virtual {p2, v3, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    int-to-float v5, v5

    .line 34
    iput v5, p0, Lcom/maxmpz/widget/player/Help;->y:F

    .line 35
    .line 36
    invoke-virtual {p2, v1, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    int-to-float v4, v4

    .line 41
    iput v4, p0, Lcom/maxmpz/widget/player/Help;->K:F

    .line 42
    .line 43
    const/4 v4, 0x3

    .line 44
    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    int-to-float v4, v4

    .line 49
    iput v4, p0, Lcom/maxmpz/widget/player/Help;->P:F

    .line 50
    .line 51
    const/4 v4, 0x5

    .line 52
    const/16 v5, 0x8

    .line 53
    .line 54
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    int-to-float v4, v4

    .line 59
    iput v4, p0, Lcom/maxmpz/widget/player/Help;->A:F

    .line 60
    .line 61
    const/16 v4, 0x9

    .line 62
    .line 63
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    const/4 v6, 0x6

    .line 68
    const/4 v7, -0x1

    .line 69
    invoke-virtual {p2, v6, v7}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    iput v6, p0, Lcom/maxmpz/widget/player/Help;->р:I

    .line 74
    .line 75
    const/16 v6, 0x10

    .line 76
    .line 77
    invoke-virtual {p2, v6, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_0

    .line 82
    .line 83
    new-instance v7, Lׅ/ea0;

    .line 84
    .line 85
    invoke-direct {v7, v6}, Lׅ/ea0;-><init>(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    :cond_0
    const/16 v6, 0x11

    .line 92
    .line 93
    invoke-virtual {p2, v6, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_1

    .line 98
    .line 99
    new-instance v7, Lׅ/ea0;

    .line 100
    .line 101
    invoke-direct {v7, v6}, Lׅ/ea0;-><init>(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_1
    const/4 v0, 0x4

    .line 108
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    const/4 v1, 0x7

    .line 113
    const/high16 v6, -0x10000

    .line 114
    .line 115
    invoke-virtual {p2, v1, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    new-instance v6, Landroid/graphics/Paint;

    .line 120
    .line 121
    invoke-direct {v6}, Landroid/graphics/Paint;-><init>()V

    .line 122
    .line 123
    .line 124
    iput-object v6, p0, Lcom/maxmpz/widget/player/Help;->Р:Landroid/graphics/Paint;

    .line 125
    .line 126
    sget-object v7, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 127
    .line 128
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v6, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 135
    .line 136
    .line 137
    const v1, -0xffff01

    .line 138
    .line 139
    .line 140
    invoke-virtual {p2, v5, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    new-instance v5, Landroid/graphics/Paint;

    .line 145
    .line 146
    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    .line 147
    .line 148
    .line 149
    iput-object v5, p0, Lcom/maxmpz/widget/player/Help;->x:Landroid/graphics/Paint;

    .line 150
    .line 151
    sget-object v6, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 152
    .line 153
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 154
    .line 155
    .line 156
    int-to-float v0, v0

    .line 157
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p2, v2, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    new-instance v1, Landroid/graphics/Path;

    .line 171
    .line 172
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 173
    .line 174
    .line 175
    iput-object v1, p0, Lcom/maxmpz/widget/player/Help;->H:Landroid/graphics/Path;

    .line 176
    .line 177
    const/4 v1, 0x0

    .line 178
    if-eqz v4, :cond_3

    .line 179
    .line 180
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->A(Ljava/lang/String;)Z

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    if-eqz v5, :cond_2

    .line 185
    .line 186
    new-instance v5, Lׅ/hc1;

    .line 187
    .line 188
    invoke-direct {v5, p1, v0}, Lׅ/hc1;-><init>(Landroid/content/Context;I)V

    .line 189
    .line 190
    .line 191
    invoke-static {p1, v4, v2, v5, v1}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    :cond_2
    invoke-virtual {p0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 196
    .line 197
    .line 198
    :cond_3
    const/16 p1, 0xf

    .line 199
    .line 200
    const v0, 0x7f0e0168

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    const/16 v4, 0xa

    .line 212
    .line 213
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    const/16 v5, 0xb

    .line 218
    .line 219
    invoke-virtual {p2, v5}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    const/16 v6, 0xc

    .line 224
    .line 225
    invoke-virtual {p2, v6}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    const/16 v7, 0xd

    .line 230
    .line 231
    invoke-virtual {p2, v7}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 232
    .line 233
    .line 234
    move-result-object v7

    .line 235
    if-nez v4, :cond_4

    .line 236
    .line 237
    if-nez v5, :cond_4

    .line 238
    .line 239
    if-nez v6, :cond_4

    .line 240
    .line 241
    if-eqz v7, :cond_11

    .line 242
    .line 243
    :cond_4
    new-instance v1, Lׅ/dw1;

    .line 244
    .line 245
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 246
    .line 247
    .line 248
    if-eqz v0, :cond_5

    .line 249
    .line 250
    invoke-virtual {v1, v0}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v1}, Landroid/text/SpannableStringBuilder;->length()I

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-lez v0, :cond_5

    .line 258
    .line 259
    const/4 v2, 0x1

    .line 260
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    const-string v8, "\n"

    .line 265
    .line 266
    if-eqz v4, :cond_8

    .line 267
    .line 268
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 269
    .line 270
    .line 271
    move-result v9

    .line 272
    if-nez v9, :cond_6

    .line 273
    .line 274
    goto :goto_0

    .line 275
    :cond_6
    if-eqz v2, :cond_7

    .line 276
    .line 277
    invoke-virtual {v1, v8}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 278
    .line 279
    .line 280
    :cond_7
    invoke-virtual {v1, v4, v0, p1}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 281
    .line 282
    .line 283
    const/4 v2, 0x1

    .line 284
    :cond_8
    :goto_0
    if-eqz v5, :cond_b

    .line 285
    .line 286
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 287
    .line 288
    .line 289
    move-result v4

    .line 290
    if-nez v4, :cond_9

    .line 291
    .line 292
    goto :goto_1

    .line 293
    :cond_9
    if-eqz v2, :cond_a

    .line 294
    .line 295
    invoke-virtual {v1, v8}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 296
    .line 297
    .line 298
    :cond_a
    invoke-virtual {v1, v5, v0, p1}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 299
    .line 300
    .line 301
    const/4 v2, 0x1

    .line 302
    :cond_b
    :goto_1
    if-eqz v6, :cond_e

    .line 303
    .line 304
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    if-nez v4, :cond_c

    .line 309
    .line 310
    goto :goto_2

    .line 311
    :cond_c
    if-eqz v2, :cond_d

    .line 312
    .line 313
    invoke-virtual {v1, v8}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 314
    .line 315
    .line 316
    :cond_d
    invoke-virtual {v1, v6, v0, p1}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 317
    .line 318
    .line 319
    goto :goto_3

    .line 320
    :cond_e
    :goto_2
    move v3, v2

    .line 321
    :goto_3
    if-eqz v7, :cond_11

    .line 322
    .line 323
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 324
    .line 325
    .line 326
    move-result v2

    .line 327
    if-nez v2, :cond_f

    .line 328
    .line 329
    goto :goto_4

    .line 330
    :cond_f
    if-eqz v3, :cond_10

    .line 331
    .line 332
    invoke-virtual {v1, v8}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 333
    .line 334
    .line 335
    :cond_10
    invoke-virtual {v1, v7, v0, p1}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 336
    .line 337
    .line 338
    :cond_11
    :goto_4
    if-eqz v1, :cond_12

    .line 339
    .line 340
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 341
    .line 342
    .line 343
    :cond_12
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 344
    .line 345
    const/16 v0, 0x1c

    .line 346
    .line 347
    if-lt p1, v0, :cond_13

    .line 348
    .line 349
    sget-object p1, Lׅ/iz0;->В:Lׅ/у;

    .line 350
    .line 351
    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 352
    .line 353
    .line 354
    :cond_13
    const/16 p1, 0xe

    .line 355
    .line 356
    const/high16 v0, 0x3f800000    # 1.0f

    .line 357
    .line 358
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 359
    .line 360
    .line 361
    move-result p1

    .line 362
    cmpg-float v0, p1, v0

    .line 363
    .line 364
    if-nez v0, :cond_14

    .line 365
    .line 366
    goto :goto_5

    .line 367
    :cond_14
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    if-eqz v0, :cond_15

    .line 372
    .line 373
    const/high16 v1, 0x437f0000    # 255.0f

    .line 374
    .line 375
    mul-float p1, p1, v1

    .line 376
    .line 377
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 378
    .line 379
    .line 380
    move-result p1

    .line 381
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 382
    .line 383
    .line 384
    :cond_15
    :goto_5
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 385
    .line 386
    .line 387
    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Landroid/widget/TextView;->draw(Landroid/graphics/Canvas;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    int-to-float v1, v1

    .line 11
    const/high16 v2, 0x40000000    # 2.0f

    .line 12
    .line 13
    div-float v4, v1, v2

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    int-to-float v1, v1

    .line 20
    div-float v5, v1, v2

    .line 21
    .line 22
    iget-object v1, v0, Lcom/maxmpz/widget/player/Help;->p:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    :goto_0
    if-ge v3, v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    add-int/lit8 v18, v3, 0x1

    .line 36
    .line 37
    check-cast v6, Lׅ/ea0;

    .line 38
    .line 39
    iget-object v3, v6, Lׅ/ea0;->А:Landroid/view/View;

    .line 40
    .line 41
    if-eqz v3, :cond_0

    .line 42
    .line 43
    iget-object v3, v6, Lׅ/ea0;->х:Landroid/graphics/PointF;

    .line 44
    .line 45
    iget v6, v3, Landroid/graphics/PointF;->x:F

    .line 46
    .line 47
    iget v7, v3, Landroid/graphics/PointF;->y:F

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 50
    .line 51
    .line 52
    move-result v12

    .line 53
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 54
    .line 55
    .line 56
    move-result v13

    .line 57
    iget-object v3, v0, Lcom/maxmpz/widget/player/Help;->x:Landroid/graphics/Paint;

    .line 58
    .line 59
    invoke-virtual {v3}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    float-to-int v8, v8

    .line 64
    move/from16 v17, v8

    .line 65
    .line 66
    iget v8, v0, Lcom/maxmpz/widget/player/Help;->A:F

    .line 67
    .line 68
    iget v9, v0, Lcom/maxmpz/widget/player/Help;->y:F

    .line 69
    .line 70
    iget v10, v0, Lcom/maxmpz/widget/player/Help;->K:F

    .line 71
    .line 72
    iget v11, v0, Lcom/maxmpz/widget/player/Help;->P:F

    .line 73
    .line 74
    iget-object v14, v0, Lcom/maxmpz/widget/player/Help;->H:Landroid/graphics/Path;

    .line 75
    .line 76
    iget-object v15, v0, Lcom/maxmpz/widget/player/Help;->Р:Landroid/graphics/Paint;

    .line 77
    .line 78
    move-object/from16 v16, v3

    .line 79
    .line 80
    move-object/from16 v3, p1

    .line 81
    .line 82
    invoke-static/range {v3 .. v17}, Lׅ/qf0;->A(Landroid/graphics/Canvas;FFFFFFFFIILandroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Paint;I)V

    .line 83
    .line 84
    .line 85
    :cond_0
    move/from16 v3, v18

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/widget/TextView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/Help;->p:Ljava/util/ArrayList;

    .line 5
    .line 6
    iget v1, p0, Lcom/maxmpz/widget/player/Help;->р:I

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    instance-of v3, v2, Lׅ/fa0;

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    check-cast v2, Lׅ/fa0;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x0

    .line 22
    :goto_0
    if-eqz v2, :cond_1

    .line 23
    .line 24
    new-instance v3, Lׅ/ea0;

    .line 25
    .line 26
    iget v4, v2, Lׅ/fa0;->s:I

    .line 27
    .line 28
    iget-object v2, v2, Lׅ/fa0;->w:Landroid/view/View;

    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    invoke-direct {v3, v4, v1, v2, v5}, Lׅ/ea0;-><init>(IILandroid/view/View;Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/4 v3, 0x0

    .line 46
    :cond_2
    :goto_1
    if-ge v3, v2, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    add-int/lit8 v3, v3, 0x1

    .line 53
    .line 54
    check-cast v4, Lׅ/ea0;

    .line 55
    .line 56
    iget-object v5, v4, Lׅ/ea0;->А:Landroid/view/View;

    .line 57
    .line 58
    if-nez v5, :cond_2

    .line 59
    .line 60
    iget v5, v4, Lׅ/ea0;->В:I

    .line 61
    .line 62
    invoke-virtual {v1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    iput-object v5, v4, Lׅ/ea0;->А:Landroid/view/View;

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 10

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/TextView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Lcom/maxmpz/widget/player/Help;->p:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    goto/16 :goto_5

    .line 14
    .line 15
    :cond_0
    iget-object p3, p1, Lcom/maxmpz/widget/player/Help;->О:[I

    .line 16
    .line 17
    invoke-static {p0, p3}, Lcom/maxmpz/utils/AUtils;->f(Landroid/view/View;[I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result p4

    .line 24
    const/4 p5, 0x0

    .line 25
    const/4 v0, 0x0

    .line 26
    :cond_1
    :goto_0
    if-ge v0, p4, :cond_a

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    check-cast v1, Lׅ/ea0;

    .line 35
    .line 36
    iget-object v2, v1, Lׅ/ea0;->А:Landroid/view/View;

    .line 37
    .line 38
    iget-object v3, v1, Lׅ/ea0;->х:Landroid/graphics/PointF;

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    invoke-static {v2, v3}, Lcom/maxmpz/utils/AUtils;->e(Landroid/view/View;Landroid/graphics/PointF;)V

    .line 43
    .line 44
    .line 45
    aget v4, p3, p5

    .line 46
    .line 47
    int-to-float v4, v4

    .line 48
    neg-float v4, v4

    .line 49
    const/4 v5, 0x1

    .line 50
    aget v6, p3, v5

    .line 51
    .line 52
    int-to-float v6, v6

    .line 53
    neg-float v6, v6

    .line 54
    invoke-virtual {v3, v4, v6}, Landroid/graphics/PointF;->offset(FF)V

    .line 55
    .line 56
    .line 57
    iget-boolean v4, v1, Lׅ/ea0;->B:Z

    .line 58
    .line 59
    iget v6, v3, Landroid/graphics/PointF;->x:F

    .line 60
    .line 61
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    int-to-float v7, v7

    .line 66
    const/high16 v8, 0x40000000    # 2.0f

    .line 67
    .line 68
    div-float/2addr v7, v8

    .line 69
    add-float/2addr v7, v6

    .line 70
    iput v7, v3, Landroid/graphics/PointF;->x:F

    .line 71
    .line 72
    iget v6, v3, Landroid/graphics/PointF;->y:F

    .line 73
    .line 74
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    int-to-float v7, v7

    .line 79
    div-float/2addr v7, v8

    .line 80
    add-float/2addr v7, v6

    .line 81
    iput v7, v3, Landroid/graphics/PointF;->y:F

    .line 82
    .line 83
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    instance-of v7, v6, Lׅ/fa0;

    .line 88
    .line 89
    if-eqz v7, :cond_2

    .line 90
    .line 91
    check-cast v6, Lׅ/fa0;

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_2
    const/4 v6, 0x0

    .line 95
    :goto_1
    if-eqz v6, :cond_3

    .line 96
    .line 97
    iget v6, v6, Lׅ/fa0;->t:I

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_3
    const/4 v6, 0x0

    .line 101
    :goto_2
    const/4 v7, 0x3

    .line 102
    const/4 v9, 0x2

    .line 103
    if-eq v6, v5, :cond_6

    .line 104
    .line 105
    if-eq v6, v9, :cond_5

    .line 106
    .line 107
    if-eq v6, v7, :cond_4

    .line 108
    .line 109
    const/4 v5, 0x4

    .line 110
    if-eq v6, v5, :cond_7

    .line 111
    .line 112
    iget v5, v3, Landroid/graphics/PointF;->y:F

    .line 113
    .line 114
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    int-to-float v6, v6

    .line 119
    div-float/2addr v6, v8

    .line 120
    sub-float/2addr v5, v6

    .line 121
    iput v5, v3, Landroid/graphics/PointF;->y:F

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_4
    iget v4, v3, Landroid/graphics/PointF;->x:F

    .line 125
    .line 126
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    int-to-float v5, v5

    .line 131
    div-float/2addr v5, v8

    .line 132
    sub-float/2addr v4, v5

    .line 133
    iput v4, v3, Landroid/graphics/PointF;->x:F

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_5
    iget v5, v3, Landroid/graphics/PointF;->y:F

    .line 137
    .line 138
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    int-to-float v6, v6

    .line 143
    div-float/2addr v6, v8

    .line 144
    add-float/2addr v6, v5

    .line 145
    iput v6, v3, Landroid/graphics/PointF;->y:F

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_6
    iget v4, v3, Landroid/graphics/PointF;->x:F

    .line 149
    .line 150
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    int-to-float v5, v5

    .line 155
    div-float/2addr v5, v8

    .line 156
    add-float/2addr v5, v4

    .line 157
    iput v5, v3, Landroid/graphics/PointF;->x:F

    .line 158
    .line 159
    :cond_7
    :goto_3
    const/4 v4, 0x0

    .line 160
    :goto_4
    if-eqz v4, :cond_1

    .line 161
    .line 162
    iget v1, v1, Lׅ/ea0;->A:I

    .line 163
    .line 164
    const/high16 v4, 0x40800000    # 4.0f

    .line 165
    .line 166
    if-eq v1, v9, :cond_9

    .line 167
    .line 168
    if-eq v1, v7, :cond_8

    .line 169
    .line 170
    goto/16 :goto_0

    .line 171
    .line 172
    :cond_8
    iget v1, v3, Landroid/graphics/PointF;->x:F

    .line 173
    .line 174
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    int-to-float v2, v2

    .line 179
    div-float/2addr v2, v4

    .line 180
    add-float/2addr v2, v1

    .line 181
    iput v2, v3, Landroid/graphics/PointF;->x:F

    .line 182
    .line 183
    goto/16 :goto_0

    .line 184
    .line 185
    :cond_9
    iget v1, v3, Landroid/graphics/PointF;->x:F

    .line 186
    .line 187
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    int-to-float v2, v2

    .line 192
    div-float/2addr v2, v4

    .line 193
    sub-float/2addr v1, v2

    .line 194
    iput v1, v3, Landroid/graphics/PointF;->x:F

    .line 195
    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :cond_a
    :goto_5
    return-void
.end method
