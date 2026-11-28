.class public final Ll6/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ll6/c;


# instance fields
.field public final a:F

.field public final b:F

.field public final c:F

.field public final d:F

.field public final e:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, v0, v0, v0}, Ll6/b;-><init>(FFFF)V

    return-void
.end method

.method public constructor <init>(FFFF)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Ll6/b;->a:F

    .line 4
    iput p2, p0, Ll6/b;->b:F

    .line 5
    iput p3, p0, Ll6/b;->c:F

    .line 6
    iput p4, p0, Ll6/b;->d:F

    const/4 v0, 0x0

    cmpl-float v1, p1, v0

    if-ltz v1, :cond_0

    cmpl-float v1, p2, v0

    if-ltz v1, :cond_0

    cmpl-float v1, p3, v0

    if-ltz v1, :cond_0

    cmpl-float v0, p4, v0

    if-ltz v0, :cond_0

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-class v1, Ll6/b;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x2d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const/16 p1, 0x2c

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ll6/b;->e:Ljava/lang/String;

    return-void

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "All radii must be >= 0."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ll6/b;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Landroid/graphics/Bitmap;Lj6/g;)Landroid/graphics/Bitmap;
    .locals 11

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    new-instance v2, Landroid/graphics/Paint;

    .line 4
    .line 5
    const/4 v3, 0x3

    .line 6
    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 7
    .line 8
    .line 9
    sget-object v4, Lj6/g;->c:Lj6/g;

    .line 10
    .line 11
    invoke-static {p2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    new-instance v5, Lkotlin/Pair;

    .line 34
    .line 35
    invoke-direct {v5, p2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    iget-object v4, p2, Lj6/g;->a:Lj6/a;

    .line 40
    .line 41
    instance-of v5, v4, Lj6/a$a;

    .line 42
    .line 43
    iget-object v6, p2, Lj6/g;->b:Lj6/a;

    .line 44
    .line 45
    if-eqz v5, :cond_1

    .line 46
    .line 47
    instance-of v5, v6, Lj6/a$a;

    .line 48
    .line 49
    if-eqz v5, :cond_1

    .line 50
    .line 51
    check-cast v4, Lj6/a$a;

    .line 52
    .line 53
    iget p2, v4, Lj6/a$a;->a:I

    .line 54
    .line 55
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    check-cast v6, Lj6/a$a;

    .line 60
    .line 61
    iget v4, v6, Lj6/a$a;->a:I

    .line 62
    .line 63
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    new-instance v5, Lkotlin/Pair;

    .line 68
    .line 69
    invoke-direct {v5, p2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    iget-object p2, p2, Lj6/g;->a:Lj6/a;

    .line 82
    .line 83
    instance-of v7, p2, Lj6/a$a;

    .line 84
    .line 85
    const/high16 v8, -0x80000000

    .line 86
    .line 87
    if-eqz v7, :cond_2

    .line 88
    .line 89
    check-cast p2, Lj6/a$a;

    .line 90
    .line 91
    iget p2, p2, Lj6/a$a;->a:I

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    move p2, v8

    .line 95
    :goto_0
    instance-of v7, v6, Lj6/a$a;

    .line 96
    .line 97
    if-eqz v7, :cond_3

    .line 98
    .line 99
    check-cast v6, Lj6/a$a;

    .line 100
    .line 101
    iget v8, v6, Lj6/a$a;->a:I

    .line 102
    .line 103
    :cond_3
    sget-object v6, Lj6/f;->FILL:Lj6/f;

    .line 104
    .line 105
    invoke-static {v4, v5, p2, v8, v6}, LZ5/h;->a(IIIILj6/f;)D

    .line 106
    .line 107
    .line 108
    move-result-wide v4

    .line 109
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    int-to-double v6, p2

    .line 114
    mul-double/2addr v6, v4

    .line 115
    invoke-static {v6, v7}, Lqi/a;->a(D)I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    int-to-double v6, v6

    .line 124
    mul-double/2addr v4, v6

    .line 125
    invoke-static {v4, v5}, Lqi/a;->a(D)I

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    new-instance v5, Lkotlin/Pair;

    .line 138
    .line 139
    invoke-direct {v5, p2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :goto_1
    invoke-virtual {v5}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    check-cast p2, Ljava/lang/Number;

    .line 147
    .line 148
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 149
    .line 150
    .line 151
    move-result p2

    .line 152
    invoke-virtual {v5}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    check-cast v4, Ljava/lang/Number;

    .line 157
    .line 158
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    if-nez v5, :cond_4

    .line 167
    .line 168
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 169
    .line 170
    :cond_4
    invoke-static {p2, v4, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    new-instance v6, Landroid/graphics/Canvas;

    .line 175
    .line 176
    invoke-direct {v6, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 177
    .line 178
    .line 179
    sget-object v7, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    .line 180
    .line 181
    invoke-virtual {v6, v1, v7}, Landroid/graphics/Canvas;->drawColor(ILandroid/graphics/PorterDuff$Mode;)V

    .line 182
    .line 183
    .line 184
    new-instance v7, Landroid/graphics/Matrix;

    .line 185
    .line 186
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 190
    .line 191
    .line 192
    move-result v8

    .line 193
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 194
    .line 195
    .line 196
    move-result v9

    .line 197
    sget-object v10, Lj6/f;->FILL:Lj6/f;

    .line 198
    .line 199
    invoke-static {v8, v9, p2, v4, v10}, LZ5/h;->a(IIIILj6/f;)D

    .line 200
    .line 201
    .line 202
    move-result-wide v8

    .line 203
    double-to-float v8, v8

    .line 204
    int-to-float p2, p2

    .line 205
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 206
    .line 207
    .line 208
    move-result v9

    .line 209
    int-to-float v9, v9

    .line 210
    mul-float/2addr v9, v8

    .line 211
    sub-float/2addr p2, v9

    .line 212
    int-to-float v9, v0

    .line 213
    div-float/2addr p2, v9

    .line 214
    int-to-float v4, v4

    .line 215
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 216
    .line 217
    .line 218
    move-result v10

    .line 219
    int-to-float v10, v10

    .line 220
    mul-float/2addr v10, v8

    .line 221
    sub-float/2addr v4, v10

    .line 222
    div-float/2addr v4, v9

    .line 223
    invoke-virtual {v7, p2, v4}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v7, v8, v8}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 227
    .line 228
    .line 229
    new-instance p2, Landroid/graphics/BitmapShader;

    .line 230
    .line 231
    sget-object v4, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 232
    .line 233
    invoke-direct {p2, p1, v4, v4}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {p2, v7}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 240
    .line 241
    .line 242
    iget p1, p0, Ll6/b;->a:F

    .line 243
    .line 244
    iget p2, p0, Ll6/b;->b:F

    .line 245
    .line 246
    iget v4, p0, Ll6/b;->d:F

    .line 247
    .line 248
    iget p0, p0, Ll6/b;->c:F

    .line 249
    .line 250
    const/16 v7, 0x8

    .line 251
    .line 252
    new-array v7, v7, [F

    .line 253
    .line 254
    aput p1, v7, v1

    .line 255
    .line 256
    const/4 v1, 0x1

    .line 257
    aput p1, v7, v1

    .line 258
    .line 259
    aput p2, v7, v0

    .line 260
    .line 261
    aput p2, v7, v3

    .line 262
    .line 263
    const/4 p1, 0x4

    .line 264
    aput v4, v7, p1

    .line 265
    .line 266
    const/4 p1, 0x5

    .line 267
    aput v4, v7, p1

    .line 268
    .line 269
    const/4 p1, 0x6

    .line 270
    aput p0, v7, p1

    .line 271
    .line 272
    const/4 p1, 0x7

    .line 273
    aput p0, v7, p1

    .line 274
    .line 275
    new-instance p0, Landroid/graphics/RectF;

    .line 276
    .line 277
    invoke-virtual {v6}, Landroid/graphics/Canvas;->getWidth()I

    .line 278
    .line 279
    .line 280
    move-result p1

    .line 281
    int-to-float p1, p1

    .line 282
    invoke-virtual {v6}, Landroid/graphics/Canvas;->getHeight()I

    .line 283
    .line 284
    .line 285
    move-result p2

    .line 286
    int-to-float p2, p2

    .line 287
    const/4 v0, 0x0

    .line 288
    invoke-direct {p0, v0, v0, p1, p2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 289
    .line 290
    .line 291
    new-instance p1, Landroid/graphics/Path;

    .line 292
    .line 293
    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    .line 294
    .line 295
    .line 296
    sget-object p2, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 297
    .line 298
    invoke-virtual {p1, p0, v7, p2}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v6, p1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 302
    .line 303
    .line 304
    return-object v5
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Ll6/b;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    check-cast p1, Ll6/b;

    .line 10
    .line 11
    iget v1, p1, Ll6/b;->a:F

    .line 12
    .line 13
    iget v2, p0, Ll6/b;->a:F

    .line 14
    .line 15
    cmpg-float v1, v2, v1

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    iget v1, p0, Ll6/b;->b:F

    .line 20
    .line 21
    iget v2, p1, Ll6/b;->b:F

    .line 22
    .line 23
    cmpg-float v1, v1, v2

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    iget v1, p0, Ll6/b;->c:F

    .line 28
    .line 29
    iget v2, p1, Ll6/b;->c:F

    .line 30
    .line 31
    cmpg-float v1, v1, v2

    .line 32
    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    iget p0, p0, Ll6/b;->d:F

    .line 36
    .line 37
    iget p1, p1, Ll6/b;->d:F

    .line 38
    .line 39
    cmpg-float p0, p0, p1

    .line 40
    .line 41
    if-nez p0, :cond_1

    .line 42
    .line 43
    return v0

    .line 44
    :cond_1
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget v0, p0, Ll6/b;->a:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Ll6/b;->b:F

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, Ll6/b;->c:F

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget p0, p0, Ll6/b;->d:F

    .line 23
    .line 24
    invoke-static {p0}, Ljava/lang/Float;->hashCode(F)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    add-int/2addr p0, v0

    .line 29
    return p0
.end method
