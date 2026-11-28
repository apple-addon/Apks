.class public final Lcom/apple/android/music/player/g1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/g1$a;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/player/g1;

.field public static final b:[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

.field public static final c:Landroid/graphics/Paint;

.field public static final d:Landroid/graphics/Paint;

.field public static final e:Landroid/graphics/Canvas;

.field public static final f:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/player/g1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player/g1;->a:Lcom/apple/android/music/player/g1;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 9
    .line 10
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 11
    .line 12
    filled-new-array {v0, v1}, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/apple/android/music/player/g1;->b:[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/Paint;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 31
    .line 32
    .line 33
    new-instance v2, Landroid/graphics/ColorMatrix;

    .line 34
    .line 35
    invoke-direct {v2}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 36
    .line 37
    .line 38
    const v3, 0x3fb33333    # 1.4f

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Landroid/graphics/ColorMatrixColorFilter;

    .line 45
    .line 46
    invoke-direct {v3, v2}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 50
    .line 51
    .line 52
    sput-object v0, Lcom/apple/android/music/player/g1;->c:Landroid/graphics/Paint;

    .line 53
    .line 54
    new-instance v0, Landroid/graphics/Paint;

    .line 55
    .line 56
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 63
    .line 64
    .line 65
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 68
    .line 69
    .line 70
    sput-object v0, Lcom/apple/android/music/player/g1;->d:Landroid/graphics/Paint;

    .line 71
    .line 72
    new-instance v0, Landroid/graphics/Canvas;

    .line 73
    .line 74
    invoke-direct {v0}, Landroid/graphics/Canvas;-><init>()V

    .line 75
    .line 76
    .line 77
    sput-object v0, Lcom/apple/android/music/player/g1;->e:Landroid/graphics/Canvas;

    .line 78
    .line 79
    new-instance v0, Landroid/graphics/Matrix;

    .line 80
    .line 81
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 82
    .line 83
    .line 84
    sput-object v0, Lcom/apple/android/music/player/g1;->f:Landroid/graphics/Matrix;

    .line 85
    .line 86
    return-void
.end method

.method public static final a(Landroid/view/TextureView;Landroid/view/View;Landroid/view/View;Landroid/graphics/Bitmap;)V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_5

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto/16 :goto_4

    .line 7
    .line 8
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/high16 v2, 0x41800000    # 16.0f

    .line 13
    .line 14
    const/high16 v3, 0x41000000    # 8.0f

    .line 15
    .line 16
    const/16 v4, 0xa

    .line 17
    .line 18
    if-eqz p3, :cond_1

    .line 19
    .line 20
    sget-object v5, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    int-to-float v5, v5

    .line 27
    div-float/2addr v5, v3

    .line 28
    int-to-float v6, v4

    .line 29
    div-float/2addr v5, v6

    .line 30
    float-to-double v5, v5

    .line 31
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 32
    .line 33
    .line 34
    move-result-wide v5

    .line 35
    double-to-float v5, v5

    .line 36
    float-to-int v5, v5

    .line 37
    mul-int/2addr v5, v4

    .line 38
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    int-to-float v5, v5

    .line 47
    div-float/2addr v5, v2

    .line 48
    invoke-static {v5}, Lqi/a;->b(F)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-static {p3, v4, v2}, Lcom/google/android/renderscript/Toolkit;->b(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 62
    .line 63
    .line 64
    move-result p3

    .line 65
    int-to-float p3, p3

    .line 66
    div-float/2addr p3, v3

    .line 67
    int-to-float v5, v4

    .line 68
    div-float/2addr p3, v5

    .line 69
    float-to-double v5, p3

    .line 70
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 71
    .line 72
    .line 73
    move-result-wide v5

    .line 74
    double-to-float p3, v5

    .line 75
    float-to-int p3, p3

    .line 76
    mul-int/2addr p3, v4

    .line 77
    invoke-static {p3, v1}, Ljava/lang/Math;->max(II)I

    .line 78
    .line 79
    .line 80
    move-result p3

    .line 81
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    int-to-float v4, v4

    .line 86
    div-float/2addr v4, v2

    .line 87
    invoke-static {v4}, Lqi/a;->b(F)I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {p0, p3, v2}, Landroid/view/TextureView;->getBitmap(II)Landroid/graphics/Bitmap;

    .line 96
    .line 97
    .line 98
    move-result-object p3

    .line 99
    :goto_0
    if-eqz p3, :cond_5

    .line 100
    .line 101
    invoke-virtual {p3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    int-to-float v2, v2

    .line 106
    div-float/2addr v2, v3

    .line 107
    const/high16 v3, 0x40000000    # 2.0f

    .line 108
    .line 109
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    invoke-virtual {p3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    float-to-int v2, v2

    .line 118
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 119
    .line 120
    const/4 v5, 0x0

    .line 121
    invoke-static {v5, v3, v2, v4}, Landroid/graphics/Bitmap;->createBitmap(Landroid/util/DisplayMetrics;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    const-string v4, "createBitmap(...)"

    .line 126
    .line 127
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    sget-object v4, Lcom/apple/android/music/player/g1;->e:Landroid/graphics/Canvas;

    .line 131
    .line 132
    invoke-virtual {v4, v3}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 133
    .line 134
    .line 135
    new-instance v6, Landroid/graphics/Rect;

    .line 136
    .line 137
    invoke-virtual {p3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    sub-int/2addr v7, v2

    .line 142
    invoke-virtual {p3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    invoke-virtual {p3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 147
    .line 148
    .line 149
    move-result v8

    .line 150
    const/4 v9, 0x0

    .line 151
    invoke-direct {v6, v9, v7, v2, v8}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 152
    .line 153
    .line 154
    new-instance v2, Landroid/graphics/Rect;

    .line 155
    .line 156
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 157
    .line 158
    .line 159
    move-result v7

    .line 160
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 161
    .line 162
    .line 163
    move-result v8

    .line 164
    invoke-direct {v2, v9, v9, v7, v8}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 165
    .line 166
    .line 167
    sget-object v7, Lcom/apple/android/music/player/g1;->c:Landroid/graphics/Paint;

    .line 168
    .line 169
    invoke-virtual {v4, p3, v6, v2, v7}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v4, v5}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 173
    .line 174
    .line 175
    sget-object p3, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 176
    .line 177
    const/16 v2, 0x19

    .line 178
    .line 179
    invoke-static {p3, v3, v2}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    invoke-virtual {v4, p3}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    const v3, 0x7f0603c6

    .line 191
    .line 192
    .line 193
    invoke-virtual {v2, v3}, Landroid/content/Context;->getColor(I)I

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    const v6, 0x7f0603c7

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3, v6}, Landroid/content/Context;->getColor(I)I

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    filled-new-array {v2, v3}, [I

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    move v3, v9

    .line 213
    :goto_1
    if-ge v3, v1, :cond_2

    .line 214
    .line 215
    aget v6, v2, v3

    .line 216
    .line 217
    sget-object v7, Lcom/apple/android/music/player/g1;->d:Landroid/graphics/Paint;

    .line 218
    .line 219
    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v4, v7}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 223
    .line 224
    .line 225
    add-int/2addr v3, v0

    .line 226
    goto :goto_1

    .line 227
    :cond_2
    invoke-virtual {v4, v5}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 228
    .line 229
    .line 230
    new-instance v2, Lcom/apple/android/music/player/g1$b;

    .line 231
    .line 232
    invoke-direct {v2, p1, p0, p3}, Lcom/apple/android/music/player/g1$b;-><init>(Landroid/view/View;Landroid/view/TextureView;Landroid/graphics/Bitmap;)V

    .line 233
    .line 234
    .line 235
    new-instance p0, Landroid/graphics/drawable/PaintDrawable;

    .line 236
    .line 237
    invoke-direct {p0}, Landroid/graphics/drawable/PaintDrawable;-><init>()V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0}, Landroid/graphics/drawable/ShapeDrawable;->getPaint()Landroid/graphics/Paint;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setDither(Z)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 251
    .line 252
    .line 253
    new-instance v3, Landroid/graphics/drawable/shapes/RectShape;

    .line 254
    .line 255
    invoke-direct {v3}, Landroid/graphics/drawable/shapes/RectShape;-><init>()V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p0, v3}, Landroid/graphics/drawable/ShapeDrawable;->setShape(Landroid/graphics/drawable/shapes/Shape;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {p0, v2}, Landroid/graphics/drawable/ShapeDrawable;->setShaderFactory(Landroid/graphics/drawable/ShapeDrawable$ShaderFactory;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {p1, p0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 265
    .line 266
    .line 267
    int-to-float p0, v1

    .line 268
    mul-float/2addr p0, p0

    .line 269
    invoke-static {p3, v1, v1}, Lcom/google/android/renderscript/Toolkit;->b(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    move p3, v9

    .line 274
    move v2, p3

    .line 275
    move v3, v2

    .line 276
    move v4, v3

    .line 277
    :goto_2
    if-ge p3, v1, :cond_4

    .line 278
    .line 279
    move v5, v9

    .line 280
    :goto_3
    if-ge v5, v1, :cond_3

    .line 281
    .line 282
    invoke-virtual {p1, p3, v5}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 283
    .line 284
    .line 285
    move-result v6

    .line 286
    invoke-static {v6}, Landroid/graphics/Color;->red(I)I

    .line 287
    .line 288
    .line 289
    move-result v7

    .line 290
    add-int/2addr v2, v7

    .line 291
    invoke-static {v6}, Landroid/graphics/Color;->green(I)I

    .line 292
    .line 293
    .line 294
    move-result v7

    .line 295
    add-int/2addr v3, v7

    .line 296
    invoke-static {v6}, Landroid/graphics/Color;->blue(I)I

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    add-int/2addr v4, v6

    .line 301
    add-int/2addr v5, v0

    .line 302
    goto :goto_3

    .line 303
    :cond_3
    add-int/2addr p3, v0

    .line 304
    goto :goto_2

    .line 305
    :cond_4
    int-to-float p1, v2

    .line 306
    div-float/2addr p1, p0

    .line 307
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 308
    .line 309
    .line 310
    move-result p1

    .line 311
    int-to-float p3, v3

    .line 312
    div-float/2addr p3, p0

    .line 313
    invoke-static {p3}, Lqi/a;->b(F)I

    .line 314
    .line 315
    .line 316
    move-result p3

    .line 317
    int-to-float v1, v4

    .line 318
    div-float/2addr v1, p0

    .line 319
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 320
    .line 321
    .line 322
    move-result p0

    .line 323
    invoke-static {p1, p3, p0}, Landroid/graphics/Color;->rgb(III)I

    .line 324
    .line 325
    .line 326
    move-result p0

    .line 327
    new-instance p1, Lcom/apple/android/music/player/g1$c;

    .line 328
    .line 329
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/g1$c;-><init>(I)V

    .line 330
    .line 331
    .line 332
    if-eqz p2, :cond_5

    .line 333
    .line 334
    new-instance p0, Landroid/graphics/drawable/PaintDrawable;

    .line 335
    .line 336
    invoke-direct {p0}, Landroid/graphics/drawable/PaintDrawable;-><init>()V

    .line 337
    .line 338
    .line 339
    invoke-virtual {p0}, Landroid/graphics/drawable/ShapeDrawable;->getPaint()Landroid/graphics/Paint;

    .line 340
    .line 341
    .line 342
    move-result-object p3

    .line 343
    invoke-virtual {p3, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {p3, v0}, Landroid/graphics/Paint;->setDither(Z)V

    .line 347
    .line 348
    .line 349
    new-instance p3, Landroid/graphics/drawable/shapes/RectShape;

    .line 350
    .line 351
    invoke-direct {p3}, Landroid/graphics/drawable/shapes/RectShape;-><init>()V

    .line 352
    .line 353
    .line 354
    invoke-virtual {p0, p3}, Landroid/graphics/drawable/ShapeDrawable;->setShape(Landroid/graphics/drawable/shapes/Shape;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/ShapeDrawable;->setShaderFactory(Landroid/graphics/drawable/ShapeDrawable$ShaderFactory;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {p2, p0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 361
    .line 362
    .line 363
    :cond_5
    :goto_4
    return-void
.end method

.method public static final b(Landroid/view/TextureView;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    instance-of v2, v1, LY7/d;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    check-cast v1, LY7/d;

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move-object v1, v0

    .line 18
    :goto_1
    if-eqz v1, :cond_2

    .line 19
    .line 20
    invoke-virtual {v1}, LY7/d;->e()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    return-void
.end method

.method public static final c(Lcom/apple/android/music/model/PlaybackItem;FLcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/g1$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    aget v0, v0, v1

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eq v0, v2, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x2

    .line 19
    if-eq v0, p1, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    move v1, v2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const v0, 0x3ecccccd    # 0.4f

    .line 25
    .line 26
    .line 27
    cmpg-float v0, v0, p1

    .line 28
    .line 29
    if-gtz v0, :cond_2

    .line 30
    .line 31
    const/high16 v0, 0x3f400000    # 0.75f

    .line 32
    .line 33
    cmpg-float p1, p1, v0

    .line 34
    .line 35
    if-gtz p1, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    :goto_1
    instance-of p1, p0, Lcom/apple/android/music/model/Song;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    if-eqz p1, :cond_5

    .line 42
    .line 43
    if-eqz v1, :cond_5

    .line 44
    .line 45
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-eqz p0, :cond_3

    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getTitle()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move-object p0, v0

    .line 63
    :goto_2
    instance-of p1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    move-object p0, v0

    .line 71
    :goto_3
    if-eqz p0, :cond_5

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrame()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    if-eqz p0, :cond_5

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    :cond_5
    return-object v0
.end method

.method public static final varargs d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "flavors"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lcom/apple/android/music/model/Song;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object p0, v1

    .line 15
    :goto_0
    if-eqz p0, :cond_1

    .line 16
    .line 17
    array-length v0, p2

    .line 18
    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 23
    .line 24
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/g1;->e(Lcom/apple/android/music/model/Song;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    return-object v1
.end method

.method public static final varargs e(Lcom/apple/android/music/model/Song;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, "song"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "flavors"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    array-length v0, p2

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    const/4 v2, 0x0

    .line 14
    if-ge v1, v0, :cond_5

    .line 15
    .line 16
    aget-object v3, p2, v1

    .line 17
    .line 18
    sget-object v4, Lcom/apple/android/music/player/g1$a;->a:[I

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    aget v4, v4, v5

    .line 25
    .line 26
    const/4 v5, 0x1

    .line 27
    if-eq v4, v5, :cond_0

    .line 28
    .line 29
    const/4 v5, 0x2

    .line 30
    if-eq v4, v5, :cond_1

    .line 31
    .line 32
    goto :goto_3

    .line 33
    :cond_0
    const v4, 0x3ecccccd    # 0.4f

    .line 34
    .line 35
    .line 36
    cmpg-float v4, v4, p1

    .line 37
    .line 38
    if-gtz v4, :cond_4

    .line 39
    .line 40
    const/high16 v4, 0x3f400000    # 0.75f

    .line 41
    .line 42
    cmpg-float v4, p1, v4

    .line 43
    .line 44
    if-gtz v4, :cond_4

    .line 45
    .line 46
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    if-eqz v4, :cond_2

    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getTitle()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    move-object v3, v2

    .line 62
    :goto_1
    instance-of v4, v3, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 63
    .line 64
    if-eqz v4, :cond_3

    .line 65
    .line 66
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    move-object v3, v2

    .line 70
    :goto_2
    if-eqz v3, :cond_4

    .line 71
    .line 72
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getVideo()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    :cond_4
    :goto_3
    if-nez v2, :cond_5

    .line 77
    .line 78
    add-int/lit8 v1, v1, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_5
    return-object v2
.end method

.method public static final f(Lcom/apple/android/music/model/PlaybackItem;FLcom/apple/android/music/model/PlaybackItem;)Z
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p0, Lcom/apple/android/music/model/Song;

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    instance-of v0, p2, Lcom/apple/android/music/model/Song;

    .line 9
    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/player/g1;->b:[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 15
    .line 16
    array-length v1, v0

    .line 17
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 22
    .line 23
    invoke-static {p0, p1, v1}, Lcom/apple/android/music/player/g1;->e(Lcom/apple/android/music/model/Song;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p2, Lcom/apple/android/music/model/Song;

    .line 28
    .line 29
    array-length v1, v0

    .line 30
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 35
    .line 36
    invoke-static {p2, p1, v0}, Lcom/apple/android/music/player/g1;->e(Lcom/apple/android/music/model/Song;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-nez p2, :cond_2

    .line 47
    .line 48
    :cond_1
    invoke-static {}, Lja/u0;->c()Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-nez p2, :cond_3

    .line 53
    .line 54
    :cond_2
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-nez p0, :cond_3

    .line 59
    .line 60
    :goto_0
    const/4 p0, 0x1

    .line 61
    return p0

    .line 62
    :cond_3
    const/4 p0, 0x0

    .line 63
    return p0
.end method

.method public static final g(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-nez p2, :cond_2

    .line 8
    .line 9
    :cond_0
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 p2, 0x0

    .line 17
    :goto_0
    instance-of v0, p2, LY7/d;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eqz v0, :cond_5

    .line 21
    .line 22
    check-cast p2, LY7/d;

    .line 23
    .line 24
    iget-object v0, p2, LY7/d;->a:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_3

    .line 31
    .line 32
    :cond_2
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :cond_3
    invoke-virtual {p0}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_4

    .line 39
    .line 40
    invoke-virtual {p2, p1}, LY7/d;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z

    .line 41
    .line 42
    .line 43
    :cond_4
    invoke-static {p0}, Lcom/apple/android/music/player/g1;->b(Landroid/view/TextureView;)V

    .line 44
    .line 45
    .line 46
    return v1

    .line 47
    :cond_5
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    return v1
.end method

.method public static final h(Ljava/lang/String;Landroid/view/TextureView;LY7/a;Ljava/lang/String;Landroid/util/Size;Loi/a;LRb/g;)V
    .locals 8

    .line 1
    const-string v0, "motionMgrRegistry"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_5

    .line 7
    .line 8
    new-instance v1, LY7/d;

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v2, p0

    .line 12
    move-object v3, p2

    .line 13
    move-object v5, p3

    .line 14
    move-object v6, p5

    .line 15
    move-object v7, p6

    .line 16
    invoke-direct/range {v1 .. v7}, LY7/d;-><init>(Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;Loi/a;LRb/g;)V

    .line 17
    .line 18
    .line 19
    new-instance p0, LW/n;

    .line 20
    .line 21
    const/16 p2, 0x8

    .line 22
    .line 23
    invoke-direct {p0, v1, p2}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    if-eqz p4, :cond_1

    .line 27
    .line 28
    invoke-virtual {p4}, Landroid/util/Size;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    invoke-virtual {p4}, Landroid/util/Size;->getHeight()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-virtual {v1, p0, p2}, LY7/d;->f(II)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p4}, Landroid/util/Size;->getWidth()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_0

    .line 44
    .line 45
    invoke-virtual {p4}, Landroid/util/Size;->getHeight()I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-nez p0, :cond_4

    .line 50
    .line 51
    :cond_0
    invoke-virtual {p4}, Landroid/util/Size;->getWidth()I

    .line 52
    .line 53
    .line 54
    invoke-virtual {p4}, Landroid/util/Size;->getHeight()I

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-lez p2, :cond_2

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    if-lez p2, :cond_2

    .line 69
    .line 70
    invoke-virtual {p0, p1}, LW/n;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    if-eqz p2, :cond_3

    .line 79
    .line 80
    invoke-virtual {p1}, Landroid/view/View;->isLayoutRequested()Z

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-nez p2, :cond_3

    .line 85
    .line 86
    invoke-virtual {p0, p1}, LW/n;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    new-instance p2, Lcom/apple/android/music/player/h1;

    .line 91
    .line 92
    invoke-direct {p2, p0}, Lcom/apple/android/music/player/h1;-><init>(LW/n;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p2}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    :goto_0
    invoke-virtual {p1, v1}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    if-eqz p0, :cond_5

    .line 106
    .line 107
    invoke-virtual {v1, p0}, LY7/d;->d(Landroid/graphics/SurfaceTexture;)V

    .line 108
    .line 109
    .line 110
    :cond_5
    return-void
.end method

.method public static final i(Ljava/lang/String;Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;ZLcom/apple/android/music/player/fragment/I0;)V
    .locals 4

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto/16 :goto_3

    .line 4
    .line 5
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p2, v1}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 11
    .line 12
    .line 13
    if-eqz p3, :cond_1

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-interface {p1, p3}, Lq8/w0;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    :goto_0
    invoke-static {p3}, Lcom/apple/android/music/common/G;->d(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    sget-object p0, Landroid/widget/ImageView$ScaleType;->FIT_XY:Landroid/widget/ImageView$ScaleType;

    .line 30
    .line 31
    invoke-virtual {p2, p0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p2, p0}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    if-eqz p0, :cond_c

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_3

    .line 49
    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_3
    if-eqz p4, :cond_4

    .line 53
    .line 54
    if-eqz p3, :cond_4

    .line 55
    .line 56
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 57
    .line 58
    .line 59
    move-result-wide p3

    .line 60
    invoke-static {p3, p4}, Li7/a;->i(J)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    invoke-static {p3, p4}, Li7/a;->f(J)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    :cond_4
    sget-object p3, Lcom/apple/android/music/player/g1;->a:Lcom/apple/android/music/player/g1;

    .line 71
    .line 72
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    new-instance p3, Lad/h;

    .line 76
    .line 77
    invoke-direct {p3}, Lad/h;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object p4

    .line 84
    invoke-virtual {p4}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 85
    .line 86
    .line 87
    move-result-object p4

    .line 88
    invoke-virtual {p3, p4}, Lad/a;->B(Landroid/content/res/Resources$Theme;)Lad/a;

    .line 89
    .line 90
    .line 91
    if-eqz p1, :cond_5

    .line 92
    .line 93
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 94
    .line 95
    .line 96
    move-result-object p4

    .line 97
    invoke-virtual {p4}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 98
    .line 99
    .line 100
    move-result-object p4

    .line 101
    invoke-virtual {p4, p1}, Landroid/content/res/Resources$Theme;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p3, p1}, Lad/a;->j(Landroid/graphics/drawable/Drawable;)Lad/a;

    .line 106
    .line 107
    .line 108
    :cond_5
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    sget-object p4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 113
    .line 114
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object p4

    .line 118
    invoke-virtual {p1, p4}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-nez p1, :cond_6

    .line 123
    .line 124
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 129
    .line 130
    .line 131
    move-result-object p4

    .line 132
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    invoke-static {p4}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-eqz p1, :cond_6

    .line 140
    .line 141
    sget-object p1, Li7/a;->a:Ljava/io/File;

    .line 142
    .line 143
    if-eqz p0, :cond_6

    .line 144
    .line 145
    const-string p1, "https:"

    .line 146
    .line 147
    invoke-virtual {p0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-eqz p1, :cond_6

    .line 152
    .line 153
    invoke-virtual {p3}, Lad/a;->o()Lad/a;

    .line 154
    .line 155
    .line 156
    :cond_6
    invoke-static {p0}, Li7/a;->k(Ljava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-eqz p1, :cond_7

    .line 161
    .line 162
    invoke-virtual {p2, p3, v1, p0}, Lcom/apple/android/music/common/CustomImageView;->h(Lad/h;Lj7/a;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_7
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    const p4, 0x7f0705a1

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 178
    .line 179
    .line 180
    move-result p4

    .line 181
    int-to-float p4, p4

    .line 182
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    int-to-float v0, v0

    .line 187
    div-float/2addr p4, v0

    .line 188
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 193
    .line 194
    .line 195
    cmpg-float v0, v0, v2

    .line 196
    .line 197
    if-gtz v0, :cond_8

    .line 198
    .line 199
    const/4 v0, 0x0

    .line 200
    cmpl-float v0, p4, v0

    .line 201
    .line 202
    if-lez v0, :cond_8

    .line 203
    .line 204
    int-to-float v0, p1

    .line 205
    mul-float/2addr v0, p4

    .line 206
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 207
    .line 208
    .line 209
    move-result p4

    .line 210
    goto :goto_1

    .line 211
    :cond_8
    move p4, p1

    .line 212
    :goto_1
    const/4 v0, 0x1

    .line 213
    invoke-static {p0, v0}, Li7/e;->b(Ljava/lang/String;Z)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    sget-object v2, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 218
    .line 219
    invoke-static {v0, v2, p4, p1}, Li7/e;->k(Ljava/lang/String;Lj7/a;II)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    new-instance p4, LV8/e;

    .line 224
    .line 225
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 226
    .line 227
    .line 228
    iput-object p1, p4, LV8/e;->a:Ljava/lang/String;

    .line 229
    .line 230
    iput-object v0, p4, LV8/e;->b:Ljava/lang/String;

    .line 231
    .line 232
    iput-object v2, p4, LV8/e;->c:Lj7/a;

    .line 233
    .line 234
    invoke-static {p2}, Lcom/bumptech/glide/c;->e(Landroid/view/View;)Lcom/bumptech/glide/l;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-virtual {p1}, Lcom/bumptech/glide/l;->j()Lcom/bumptech/glide/k;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    sget-object v0, LIc/b;->PREFER_ARGB_8888:LIc/b;

    .line 243
    .line 244
    invoke-virtual {p1, v0}, Lad/a;->k(LIc/b;)Lad/a;

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1, p4}, Lcom/bumptech/glide/k;->S(Ljava/lang/Object;)Lcom/bumptech/glide/k;

    .line 248
    .line 249
    .line 250
    invoke-virtual {p1, p3}, Lcom/bumptech/glide/k;->J(Lad/a;)Lcom/bumptech/glide/k;

    .line 251
    .line 252
    .line 253
    if-eqz p5, :cond_9

    .line 254
    .line 255
    invoke-virtual {p1, p5}, Lcom/bumptech/glide/k;->Q(Lcom/apple/android/music/player/fragment/I0;)Lcom/bumptech/glide/k;

    .line 256
    .line 257
    .line 258
    :cond_9
    invoke-static {p0}, Li7/e;->e(Ljava/lang/String;)Z

    .line 259
    .line 260
    .line 261
    move-result p4

    .line 262
    if-eqz p4, :cond_a

    .line 263
    .line 264
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 265
    .line 266
    .line 267
    move-result p4

    .line 268
    if-lez p4, :cond_a

    .line 269
    .line 270
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 271
    .line 272
    .line 273
    move-result p4

    .line 274
    if-lez p4, :cond_a

    .line 275
    .line 276
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 277
    .line 278
    .line 279
    move-result p4

    .line 280
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 281
    .line 282
    .line 283
    move-result v3

    .line 284
    invoke-static {p0, v2, p4, v3}, Li7/e;->k(Ljava/lang/String;Lj7/a;II)Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    :cond_a
    invoke-static {p2}, Lcom/bumptech/glide/c;->e(Landroid/view/View;)Lcom/bumptech/glide/l;

    .line 289
    .line 290
    .line 291
    move-result-object p4

    .line 292
    invoke-virtual {p4}, Lcom/bumptech/glide/l;->j()Lcom/bumptech/glide/k;

    .line 293
    .line 294
    .line 295
    move-result-object p4

    .line 296
    invoke-virtual {p4, v0}, Lad/a;->k(LIc/b;)Lad/a;

    .line 297
    .line 298
    .line 299
    invoke-virtual {p4, p1}, Lcom/bumptech/glide/k;->V(Lcom/bumptech/glide/k;)Lcom/bumptech/glide/k;

    .line 300
    .line 301
    .line 302
    invoke-virtual {p4, p0}, Lcom/bumptech/glide/k;->T(Ljava/lang/String;)Lcom/bumptech/glide/k;

    .line 303
    .line 304
    .line 305
    invoke-virtual {p4, p3}, Lcom/bumptech/glide/k;->J(Lad/a;)Lcom/bumptech/glide/k;

    .line 306
    .line 307
    .line 308
    if-eqz p5, :cond_b

    .line 309
    .line 310
    invoke-virtual {p4, p5}, Lcom/bumptech/glide/k;->Q(Lcom/apple/android/music/player/fragment/I0;)Lcom/bumptech/glide/k;

    .line 311
    .line 312
    .line 313
    :cond_b
    invoke-virtual {p2}, Lcom/apple/android/music/player/PlayerTransitionImageView;->getImageViewTarget()Lcom/apple/android/music/common/CustomImageView$c;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    sget-object p1, Led/e;->a:Led/e$a;

    .line 318
    .line 319
    invoke-virtual {p4, p0, v1, p4, p1}, Lcom/bumptech/glide/k;->P(Lbd/i;Lad/f;Lad/a;Ljava/util/concurrent/Executor;)V

    .line 320
    .line 321
    .line 322
    return-void

    .line 323
    :cond_c
    :goto_2
    if-eqz p3, :cond_d

    .line 324
    .line 325
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 326
    .line 327
    .line 328
    move-result p0

    .line 329
    if-nez p0, :cond_d

    .line 330
    .line 331
    if-eqz p1, :cond_d

    .line 332
    .line 333
    sget-object p0, Landroid/widget/ImageView$ScaleType;->FIT_XY:Landroid/widget/ImageView$ScaleType;

    .line 334
    .line 335
    invoke-virtual {p2, p0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 339
    .line 340
    .line 341
    move-result-object p0

    .line 342
    invoke-virtual {p2, p0}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 343
    .line 344
    .line 345
    :cond_d
    :goto_3
    return-void
.end method
