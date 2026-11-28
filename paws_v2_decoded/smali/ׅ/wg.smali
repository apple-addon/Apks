.class public abstract Lׅ/wg;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Landroid/graphics/Bitmap;

.field public static final В:Landroid/graphics/Bitmap;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1, v1, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lׅ/wg;->В:Landroid/graphics/Bitmap;

    .line 9
    .line 10
    sget-object v0, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    .line 11
    .line 12
    invoke-static {v1, v1, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lׅ/wg;->B:Landroid/graphics/Bitmap;

    .line 17
    .line 18
    return-void
.end method

.method public static A(II[IIILandroid/graphics/Rect;)V
    .locals 4

    .line 1
    array-length v0, p2

    .line 2
    if-eqz v0, :cond_4

    .line 3
    .line 4
    array-length v0, p2

    .line 5
    rem-int/lit8 v0, v0, 0x2

    .line 6
    .line 7
    if-nez v0, :cond_4

    .line 8
    .line 9
    array-length v0, p2

    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, p3

    .line 12
    move v3, p4

    .line 13
    :goto_0
    if-ge v1, v0, :cond_0

    .line 14
    .line 15
    aget v2, p2, v1

    .line 16
    .line 17
    add-int/lit8 v3, v1, 0x1

    .line 18
    .line 19
    aget v3, p2, v3

    .line 20
    .line 21
    if-gt p0, v2, :cond_1

    .line 22
    .line 23
    if-gt p1, v3, :cond_1

    .line 24
    .line 25
    :cond_0
    move p3, v2

    .line 26
    move p4, v3

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    if-ge v2, p3, :cond_3

    .line 29
    .line 30
    if-lt v3, p4, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    add-int/lit8 v1, v1, 0x2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    :goto_1
    iput p3, p5, Landroid/graphics/Rect;->right:I

    .line 37
    .line 38
    iput p4, p5, Landroid/graphics/Rect;->bottom:I

    .line 39
    .line 40
    return-void

    .line 41
    :cond_4
    new-instance p0, Ljava/lang/RuntimeException;

    .line 42
    .line 43
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 44
    .line 45
    .line 46
    throw p0
.end method

.method public static B(Landroid/graphics/Bitmap;Lׅ/vg;)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    iget v0, p1, Lׅ/vg;->B:I

    .line 2
    .line 3
    if-lez v0, :cond_12

    .line 4
    .line 5
    iget v0, p1, Lׅ/vg;->А:I

    .line 6
    .line 7
    if-lez v0, :cond_11

    .line 8
    .line 9
    iget-object v0, p1, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 10
    .line 11
    iget-object v0, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 17
    .line 18
    :goto_0
    invoke-static {v0}, Lׅ/wg;->Х(Landroid/graphics/Bitmap$Config;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 25
    .line 26
    :cond_1
    iget-object v1, p1, Lׅ/vg;->Н:Landroid/graphics/Rect;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    iget v4, p1, Lׅ/vg;->A:I

    .line 37
    .line 38
    const/4 v5, 0x5

    .line 39
    if-ne v4, v5, :cond_4

    .line 40
    .line 41
    iget v1, p1, Lׅ/vg;->B:I

    .line 42
    .line 43
    iget v4, p1, Lׅ/vg;->А:I

    .line 44
    .line 45
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-gtz v1, :cond_2

    .line 58
    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :cond_2
    invoke-static {v1, v1, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-nez v0, :cond_3

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_3
    invoke-static {v0, p0, p1}, Lׅ/wg;->y(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lׅ/vg;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    invoke-virtual {v0, p0}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 76
    .line 77
    .line 78
    return-object v0

    .line 79
    :cond_4
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    iget v5, p1, Lׅ/vg;->A:I

    .line 84
    .line 85
    const/4 v6, 0x1

    .line 86
    const/4 v7, 0x0

    .line 87
    if-ne v5, v6, :cond_5

    .line 88
    .line 89
    iget v2, p1, Lׅ/vg;->B:I

    .line 90
    .line 91
    iget v3, p1, Lׅ/vg;->А:I

    .line 92
    .line 93
    invoke-virtual {v1, v7, v7, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_5

    .line 97
    .line 98
    :cond_5
    const/4 v6, 0x2

    .line 99
    if-ne v5, v6, :cond_b

    .line 100
    .line 101
    iget v5, p1, Lׅ/vg;->B:I

    .line 102
    .line 103
    iget v6, p1, Lׅ/vg;->А:I

    .line 104
    .line 105
    if-ne v2, v5, :cond_6

    .line 106
    .line 107
    if-eq v3, v5, :cond_7

    .line 108
    .line 109
    :cond_6
    if-ne v2, v6, :cond_8

    .line 110
    .line 111
    if-eq v3, v6, :cond_7

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_7
    if-ne v0, v4, :cond_f

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_8
    :goto_1
    if-ne v2, v3, :cond_9

    .line 118
    .line 119
    invoke-static {v2, v5, v6}, Lׅ/wg;->В(III)I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    const/high16 v3, 0x3f800000    # 1.0f

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_9
    int-to-float v4, v2

    .line 127
    int-to-float v8, v3

    .line 128
    div-float/2addr v4, v8

    .line 129
    if-le v3, v2, :cond_a

    .line 130
    .line 131
    invoke-static {v3, v5, v6}, Lׅ/wg;->В(III)I

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    :goto_2
    move v3, v4

    .line 136
    goto :goto_3

    .line 137
    :cond_a
    invoke-static {v2, v5, v6}, Lׅ/wg;->В(III)I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    goto :goto_2

    .line 142
    :goto_3
    iput v3, p1, Lׅ/vg;->Х:F

    .line 143
    .line 144
    invoke-virtual {v1, v7, v7, v2, v2}, Landroid/graphics/Rect;->set(IIII)V

    .line 145
    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_b
    const/4 v6, 0x3

    .line 149
    const/high16 v8, 0x3f000000    # 0.5f

    .line 150
    .line 151
    if-ne v5, v6, :cond_d

    .line 152
    .line 153
    iget v5, p1, Lׅ/vg;->B:I

    .line 154
    .line 155
    if-gt v2, v5, :cond_c

    .line 156
    .line 157
    iget v6, p1, Lׅ/vg;->А:I

    .line 158
    .line 159
    if-gt v3, v6, :cond_c

    .line 160
    .line 161
    if-ne v0, v4, :cond_c

    .line 162
    .line 163
    :goto_4
    return-object p0

    .line 164
    :cond_c
    int-to-float v4, v5

    .line 165
    int-to-float v2, v2

    .line 166
    div-float/2addr v4, v2

    .line 167
    iget v5, p1, Lׅ/vg;->А:I

    .line 168
    .line 169
    int-to-float v5, v5

    .line 170
    int-to-float v3, v3

    .line 171
    div-float/2addr v5, v3

    .line 172
    invoke-static {v4, v5}, Ljava/lang/Math;->min(FF)F

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    mul-float v2, v2, v4

    .line 177
    .line 178
    add-float/2addr v2, v8

    .line 179
    float-to-int v2, v2

    .line 180
    iput v2, v1, Landroid/graphics/Rect;->right:I

    .line 181
    .line 182
    mul-float v4, v4, v3

    .line 183
    .line 184
    add-float/2addr v4, v8

    .line 185
    float-to-int v2, v4

    .line 186
    iput v2, v1, Landroid/graphics/Rect;->bottom:I

    .line 187
    .line 188
    iput v7, v1, Landroid/graphics/Rect;->top:I

    .line 189
    .line 190
    iput v7, v1, Landroid/graphics/Rect;->left:I

    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_d
    const/4 v4, 0x6

    .line 194
    if-ne v5, v4, :cond_e

    .line 195
    .line 196
    iget v4, p1, Lׅ/vg;->B:I

    .line 197
    .line 198
    int-to-float v4, v4

    .line 199
    int-to-float v2, v2

    .line 200
    div-float/2addr v4, v2

    .line 201
    iget v5, p1, Lׅ/vg;->А:I

    .line 202
    .line 203
    int-to-float v5, v5

    .line 204
    int-to-float v3, v3

    .line 205
    div-float/2addr v5, v3

    .line 206
    invoke-static {v4, v5}, Ljava/lang/Math;->max(FF)F

    .line 207
    .line 208
    .line 209
    move-result v4

    .line 210
    mul-float v2, v2, v4

    .line 211
    .line 212
    add-float/2addr v2, v8

    .line 213
    float-to-int v2, v2

    .line 214
    iput v2, v1, Landroid/graphics/Rect;->right:I

    .line 215
    .line 216
    mul-float v4, v4, v3

    .line 217
    .line 218
    add-float/2addr v4, v8

    .line 219
    float-to-int v2, v4

    .line 220
    iput v2, v1, Landroid/graphics/Rect;->bottom:I

    .line 221
    .line 222
    iput v7, v1, Landroid/graphics/Rect;->top:I

    .line 223
    .line 224
    iput v7, v1, Landroid/graphics/Rect;->left:I

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_e
    const/4 v2, 0x4

    .line 228
    if-ne v5, v2, :cond_10

    .line 229
    .line 230
    iget v2, p1, Lׅ/vg;->B:I

    .line 231
    .line 232
    iget v3, p1, Lׅ/vg;->А:I

    .line 233
    .line 234
    invoke-virtual {v1, v7, v7, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 235
    .line 236
    .line 237
    :cond_f
    :goto_5
    iget v2, v1, Landroid/graphics/Rect;->right:I

    .line 238
    .line 239
    iget v3, v1, Landroid/graphics/Rect;->bottom:I

    .line 240
    .line 241
    invoke-static {v2, v3, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    iget-object v2, p1, Lׅ/vg;->К:Landroid/graphics/Canvas;

    .line 246
    .line 247
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getDensity()I

    .line 248
    .line 249
    .line 250
    move-result v3

    .line 251
    invoke-virtual {v0, v3}, Landroid/graphics/Bitmap;->setDensity(I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v2, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 255
    .line 256
    .line 257
    iget-object p1, p1, Lׅ/vg;->K:Landroid/graphics/Paint;

    .line 258
    .line 259
    const/4 v3, 0x0

    .line 260
    invoke-virtual {v2, p0, v3, v1, p1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v2, v3}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 267
    .line 268
    .line 269
    move-result p0

    .line 270
    invoke-virtual {v0, p0}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 271
    .line 272
    .line 273
    return-object v0

    .line 274
    :cond_10
    new-instance p0, Ljava/lang/RuntimeException;

    .line 275
    .line 276
    new-instance v0, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    const-string v1, "bad scaleType="

    .line 279
    .line 280
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    iget p1, p1, Lׅ/vg;->A:I

    .line 284
    .line 285
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    throw p0

    .line 296
    :cond_11
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 297
    .line 298
    const-string p1, "scaleH must be > 0"

    .line 299
    .line 300
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    throw p0

    .line 304
    :cond_12
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 305
    .line 306
    const-string p1, "scaleW must be > 0"

    .line 307
    .line 308
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    throw p0
.end method

.method public static X([BLׅ/vg;)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 3
    .line 4
    array-length v1, p0

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {v0, p0, p1}, Lׅ/wg;->x(Ljava/io/FileDescriptor;[BLׅ/vg;)Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    :goto_0
    const-string p0, "BitmapUtils"

    .line 14
    .line 15
    const-string p1, "got null binary"

    .line 16
    .line 17
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public static x(Ljava/io/FileDescriptor;[BLׅ/vg;)Landroid/graphics/Bitmap;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v4, p2

    .line 6
    .line 7
    const-string v7, "BitmapUtils"

    .line 8
    .line 9
    iget-object v2, v4, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    :try_start_0
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inPurgeable:Z

    .line 14
    .line 15
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inInputShareable:Z

    .line 16
    .line 17
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 18
    .line 19
    iput-object v5, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    const/4 v6, 0x1

    .line 22
    iput-boolean v6, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 23
    .line 24
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 25
    .line 26
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 27
    .line 28
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 29
    .line 30
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inScreenDensity:I

    .line 31
    .line 32
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-static {v0, v5, v2}, Landroid/graphics/BitmapFactory;->decodeFileDescriptor(Ljava/io/FileDescriptor;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    goto/16 :goto_1b

    .line 42
    .line 43
    :catch_0
    move-exception v0

    .line 44
    goto/16 :goto_1c

    .line 45
    .line 46
    :cond_0
    array-length v8, v1

    .line 47
    invoke-static {v1, v3, v8, v2}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 48
    .line 49
    .line 50
    :goto_0
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 51
    .line 52
    const/4 v9, 0x0

    .line 53
    if-lez v8, :cond_19

    .line 54
    .line 55
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 56
    .line 57
    if-gtz v8, :cond_1

    .line 58
    .line 59
    goto/16 :goto_1a

    .line 60
    .line 61
    :cond_1
    iget-object v8, v2, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 62
    .line 63
    if-eqz v8, :cond_2

    .line 64
    .line 65
    const-string v10, "wbmp"

    .line 66
    .line 67
    invoke-virtual {v8, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-eqz v8, :cond_2

    .line 72
    .line 73
    iput v3, v4, Lׅ/vg;->X:I

    .line 74
    .line 75
    iput v3, v4, Lׅ/vg;->x:I

    .line 76
    .line 77
    iput v9, v4, Lׅ/vg;->Х:F

    .line 78
    .line 79
    const-string v0, "ignoring wbmp format due to the https://codereview.chromium.org/377443007/ bug"

    .line 80
    .line 81
    invoke-static {v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    return-object v5

    .line 85
    :cond_2
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 86
    .line 87
    iput v8, v4, Lׅ/vg;->X:I

    .line 88
    .line 89
    iget v10, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 90
    .line 91
    iput v10, v4, Lׅ/vg;->x:I

    .line 92
    .line 93
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 94
    .line 95
    iget v11, v4, Lׅ/vg;->B:I

    .line 96
    .line 97
    iget v12, v4, Lׅ/vg;->А:I

    .line 98
    .line 99
    iget-boolean v13, v4, Lׅ/vg;->х:Z

    .line 100
    .line 101
    iput-boolean v13, v2, Landroid/graphics/BitmapFactory$Options;->inInputShareable:Z

    .line 102
    .line 103
    iput-boolean v13, v2, Landroid/graphics/BitmapFactory$Options;->inPurgeable:Z

    .line 104
    .line 105
    shr-int/2addr v8, v6

    .line 106
    shr-int/2addr v10, v6

    .line 107
    const/4 v13, 0x1

    .line 108
    :goto_1
    if-lt v8, v11, :cond_3

    .line 109
    .line 110
    if-lt v10, v12, :cond_3

    .line 111
    .line 112
    shl-int/lit8 v13, v13, 0x1

    .line 113
    .line 114
    shr-int/lit8 v8, v8, 0x1

    .line 115
    .line 116
    shr-int/lit8 v10, v10, 0x1

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_3
    iput v13, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 120
    .line 121
    if-ge v13, v6, :cond_4

    .line 122
    .line 123
    goto/16 :goto_16

    .line 124
    .line 125
    :cond_4
    iget-object v8, v4, Lׅ/vg;->y:Lׅ/z5;

    .line 126
    .line 127
    if-eqz v8, :cond_5

    .line 128
    .line 129
    iget-object v8, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 130
    .line 131
    invoke-static {v8}, Lׅ/wg;->Х(Landroid/graphics/Bitmap$Config;)Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-nez v8, :cond_5

    .line 136
    .line 137
    iput-boolean v6, v2, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    .line 138
    .line 139
    :cond_5
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 140
    .line 141
    iget v10, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 142
    .line 143
    div-int v11, v8, v10

    .line 144
    .line 145
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 146
    .line 147
    div-int v12, v8, v10

    .line 148
    .line 149
    iget-object v8, v4, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 150
    .line 151
    iget-object v8, v8, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 152
    .line 153
    if-eqz v8, :cond_6

    .line 154
    .line 155
    move-object v10, v8

    .line 156
    goto :goto_2

    .line 157
    :cond_6
    sget-object v10, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 158
    .line 159
    :goto_2
    iget v13, v4, Lׅ/vg;->A:I

    .line 160
    .line 161
    const/4 v14, 0x4

    .line 162
    if-ne v13, v14, :cond_13

    .line 163
    .line 164
    invoke-static {v8}, Lׅ/wg;->Х(Landroid/graphics/Bitmap$Config;)Z

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    const/high16 v17, 0x3f000000    # 0.5f

    .line 169
    .line 170
    if-eqz v8, :cond_c

    .line 171
    .line 172
    iput-object v5, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 173
    .line 174
    iget-object v13, v4, Lׅ/vg;->у:[I

    .line 175
    .line 176
    iget v14, v4, Lׅ/vg;->B:I

    .line 177
    .line 178
    iget v15, v4, Lׅ/vg;->А:I

    .line 179
    .line 180
    iget-object v8, v4, Lׅ/vg;->Н:Landroid/graphics/Rect;

    .line 181
    .line 182
    move-object/from16 v16, v8

    .line 183
    .line 184
    invoke-static/range {v11 .. v16}, Lׅ/wg;->A(II[IIILandroid/graphics/Rect;)V

    .line 185
    .line 186
    .line 187
    iget-object v8, v4, Lׅ/vg;->Н:Landroid/graphics/Rect;

    .line 188
    .line 189
    iget v13, v8, Landroid/graphics/Rect;->right:I

    .line 190
    .line 191
    iget v8, v8, Landroid/graphics/Rect;->bottom:I

    .line 192
    .line 193
    if-lt v13, v11, :cond_7

    .line 194
    .line 195
    if-ge v8, v12, :cond_9

    .line 196
    .line 197
    :cond_7
    iput-boolean v6, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 198
    .line 199
    if-lt v11, v12, :cond_8

    .line 200
    .line 201
    iput v13, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 202
    .line 203
    iput v11, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 204
    .line 205
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 206
    .line 207
    iget v14, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 208
    .line 209
    int-to-float v15, v13

    .line 210
    int-to-float v9, v11

    .line 211
    div-float/2addr v15, v9

    .line 212
    int-to-float v8, v8

    .line 213
    int-to-float v9, v14

    .line 214
    div-float/2addr v8, v9

    .line 215
    add-float v8, v8, v17

    .line 216
    .line 217
    float-to-int v8, v8

    .line 218
    int-to-float v8, v8

    .line 219
    mul-float v8, v8, v15

    .line 220
    .line 221
    add-float v8, v8, v17

    .line 222
    .line 223
    float-to-int v8, v8

    .line 224
    if-le v8, v13, :cond_9

    .line 225
    .line 226
    add-int/lit8 v8, v11, 0x1

    .line 227
    .line 228
    iput v8, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_8
    iput v8, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 232
    .line 233
    iput v12, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 234
    .line 235
    iget v9, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 236
    .line 237
    iget v13, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 238
    .line 239
    int-to-float v14, v8

    .line 240
    int-to-float v15, v12

    .line 241
    div-float/2addr v14, v15

    .line 242
    int-to-float v9, v9

    .line 243
    int-to-float v13, v13

    .line 244
    div-float/2addr v9, v13

    .line 245
    add-float v9, v9, v17

    .line 246
    .line 247
    float-to-int v9, v9

    .line 248
    int-to-float v9, v9

    .line 249
    mul-float v9, v9, v14

    .line 250
    .line 251
    add-float v9, v9, v17

    .line 252
    .line 253
    float-to-int v9, v9

    .line 254
    if-le v9, v8, :cond_9

    .line 255
    .line 256
    add-int/lit8 v8, v12, 0x1

    .line 257
    .line 258
    iput v8, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 259
    .line 260
    :cond_9
    :goto_3
    if-eqz v0, :cond_a

    .line 261
    .line 262
    :try_start_1
    invoke-static {v0, v5, v2}, Landroid/graphics/BitmapFactory;->decodeFileDescriptor(Ljava/io/FileDescriptor;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    goto :goto_4

    .line 267
    :catchall_1
    move-exception v0

    .line 268
    goto :goto_6

    .line 269
    :cond_a
    array-length v8, v1

    .line 270
    invoke-static {v1, v3, v8, v2}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 271
    .line 272
    .line 273
    move-result-object v8
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 274
    :goto_4
    :try_start_2
    iput-object v5, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_4
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 275
    .line 276
    if-eqz v8, :cond_b

    .line 277
    .line 278
    :try_start_3
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getWidth()I

    .line 279
    .line 280
    .line 281
    move-result v11

    .line 282
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getHeight()I

    .line 283
    .line 284
    .line 285
    move-result v12

    .line 286
    invoke-virtual {v8, v3}, Landroid/graphics/Bitmap;->setDensity(I)V
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 287
    .line 288
    .line 289
    goto :goto_5

    .line 290
    :catchall_2
    move-exception v0

    .line 291
    goto :goto_7

    .line 292
    :catch_1
    const/4 v6, 0x0

    .line 293
    goto :goto_8

    .line 294
    :cond_b
    :goto_5
    :try_start_4
    iput-object v5, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 295
    .line 296
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 297
    .line 298
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 299
    .line 300
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 301
    .line 302
    move-object v9, v8

    .line 303
    const/4 v8, 0x0

    .line 304
    goto :goto_9

    .line 305
    :catchall_3
    move-exception v0

    .line 306
    move-object v5, v8

    .line 307
    goto/16 :goto_1b

    .line 308
    .line 309
    :catch_2
    move-exception v0

    .line 310
    move-object v5, v8

    .line 311
    goto/16 :goto_1c

    .line 312
    .line 313
    :goto_6
    move-object v8, v5

    .line 314
    :goto_7
    iput-object v5, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 315
    .line 316
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 317
    .line 318
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 319
    .line 320
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 321
    .line 322
    throw v0

    .line 323
    :catch_3
    move-object v8, v5

    .line 324
    :catch_4
    :goto_8
    iput-object v5, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 325
    .line 326
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 327
    .line 328
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 329
    .line 330
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I
    :try_end_4
    .catch Ljava/lang/OutOfMemoryError; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 331
    .line 332
    move-object v9, v8

    .line 333
    move v8, v6

    .line 334
    const/4 v6, 0x0

    .line 335
    :goto_9
    move/from16 v18, v8

    .line 336
    .line 337
    move v8, v6

    .line 338
    move/from16 v6, v18

    .line 339
    .line 340
    goto/16 :goto_12

    .line 341
    .line 342
    :cond_c
    :try_start_5
    sget-object v8, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 343
    .line 344
    if-ne v10, v8, :cond_d

    .line 345
    .line 346
    const/4 v8, 0x1

    .line 347
    goto :goto_a

    .line 348
    :cond_d
    const/4 v8, 0x0

    .line 349
    :goto_a
    invoke-static {v11, v12, v4, v10, v8}, Lׅ/wg;->у(IILׅ/vg;Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    if-eqz v8, :cond_13

    .line 354
    .line 355
    iput-object v8, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 356
    .line 357
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getWidth()I

    .line 358
    .line 359
    .line 360
    move-result v9

    .line 361
    if-lt v9, v11, :cond_e

    .line 362
    .line 363
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getHeight()I

    .line 364
    .line 365
    .line 366
    move-result v9

    .line 367
    if-ge v9, v12, :cond_10

    .line 368
    .line 369
    :cond_e
    iput-boolean v6, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 370
    .line 371
    if-le v11, v12, :cond_f

    .line 372
    .line 373
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getWidth()I

    .line 374
    .line 375
    .line 376
    move-result v9

    .line 377
    iput v9, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 378
    .line 379
    iput v11, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 380
    .line 381
    goto :goto_b

    .line 382
    :cond_f
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getHeight()I

    .line 383
    .line 384
    .line 385
    move-result v9

    .line 386
    iput v9, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 387
    .line 388
    iput v12, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 389
    .line 390
    :goto_b
    iget v9, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 391
    .line 392
    int-to-float v9, v9

    .line 393
    iget v13, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 394
    .line 395
    int-to-float v13, v13

    .line 396
    div-float/2addr v9, v13

    .line 397
    iget v13, v4, Lׅ/vg;->X:I

    .line 398
    .line 399
    int-to-float v13, v13

    .line 400
    iget v14, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 401
    .line 402
    int-to-float v14, v14

    .line 403
    div-float/2addr v13, v14

    .line 404
    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    .line 405
    .line 406
    .line 407
    move-result v13

    .line 408
    int-to-float v13, v13

    .line 409
    mul-float v13, v13, v9

    .line 410
    .line 411
    add-float v13, v13, v17

    .line 412
    .line 413
    float-to-int v13, v13

    .line 414
    iget v14, v4, Lׅ/vg;->x:I

    .line 415
    .line 416
    int-to-float v14, v14

    .line 417
    iget v15, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 418
    .line 419
    int-to-float v15, v15

    .line 420
    div-float/2addr v14, v15

    .line 421
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 422
    .line 423
    .line 424
    move-result v14

    .line 425
    int-to-float v14, v14

    .line 426
    mul-float v14, v14, v9

    .line 427
    .line 428
    add-float v14, v14, v17

    .line 429
    .line 430
    float-to-int v9, v14

    .line 431
    mul-int v13, v13, v9

    .line 432
    .line 433
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getWidth()I

    .line 434
    .line 435
    .line 436
    move-result v9

    .line 437
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getHeight()I

    .line 438
    .line 439
    .line 440
    move-result v8

    .line 441
    mul-int v9, v9, v8

    .line 442
    .line 443
    if-le v13, v9, :cond_10

    .line 444
    .line 445
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 446
    .line 447
    add-int/2addr v8, v6

    .line 448
    iput v8, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I
    :try_end_5
    .catch Ljava/lang/OutOfMemoryError; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 449
    .line 450
    :cond_10
    if-eqz v0, :cond_11

    .line 451
    .line 452
    :try_start_6
    invoke-static {v0, v5, v2}, Landroid/graphics/BitmapFactory;->decodeFileDescriptor(Ljava/io/FileDescriptor;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 453
    .line 454
    .line 455
    move-result-object v8

    .line 456
    :goto_c
    move-object v9, v8

    .line 457
    goto :goto_d

    .line 458
    :catchall_4
    move-exception v0

    .line 459
    goto :goto_f

    .line 460
    :cond_11
    array-length v8, v1

    .line 461
    invoke-static {v1, v3, v8, v2}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 462
    .line 463
    .line 464
    move-result-object v8
    :try_end_6
    .catch Ljava/lang/IllegalArgumentException; {:try_start_6 .. :try_end_6} :catch_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 465
    goto :goto_c

    .line 466
    :goto_d
    :try_start_7
    iput-object v5, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 467
    .line 468
    if-eqz v9, :cond_12

    .line 469
    .line 470
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getWidth()I

    .line 471
    .line 472
    .line 473
    move-result v11

    .line 474
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getHeight()I

    .line 475
    .line 476
    .line 477
    move-result v12

    .line 478
    invoke-virtual {v9, v3}, Landroid/graphics/Bitmap;->setDensity(I)V
    :try_end_7
    .catch Ljava/lang/IllegalArgumentException; {:try_start_7 .. :try_end_7} :catch_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 479
    .line 480
    .line 481
    goto :goto_e

    .line 482
    :catchall_5
    move-exception v0

    .line 483
    goto :goto_10

    .line 484
    :cond_12
    :goto_e
    :try_start_8
    iput-object v5, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 485
    .line 486
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 487
    .line 488
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 489
    .line 490
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 491
    .line 492
    const/4 v6, 0x0

    .line 493
    const/4 v8, 0x1

    .line 494
    goto :goto_12

    .line 495
    :catchall_6
    move-exception v0

    .line 496
    move-object v5, v9

    .line 497
    goto/16 :goto_1b

    .line 498
    .line 499
    :catch_5
    move-exception v0

    .line 500
    move-object v5, v9

    .line 501
    goto/16 :goto_1c

    .line 502
    .line 503
    :goto_f
    move-object v9, v5

    .line 504
    :goto_10
    iput-object v5, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 505
    .line 506
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 507
    .line 508
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 509
    .line 510
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 511
    .line 512
    throw v0

    .line 513
    :catch_6
    move-object v9, v5

    .line 514
    :catch_7
    iput-object v5, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 515
    .line 516
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 517
    .line 518
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 519
    .line 520
    iput v3, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 521
    .line 522
    :goto_11
    const/4 v8, 0x0

    .line 523
    goto :goto_12

    .line 524
    :cond_13
    move-object v9, v5

    .line 525
    goto :goto_11

    .line 526
    :goto_12
    if-eqz v6, :cond_16

    .line 527
    .line 528
    if-eqz v0, :cond_14

    .line 529
    .line 530
    invoke-static {v0, v5, v2}, Landroid/graphics/BitmapFactory;->decodeFileDescriptor(Ljava/io/FileDescriptor;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    :goto_13
    move-object v9, v0

    .line 535
    goto :goto_14

    .line 536
    :cond_14
    array-length v0, v1

    .line 537
    invoke-static {v1, v3, v0, v2}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 538
    .line 539
    .line 540
    move-result-object v0

    .line 541
    goto :goto_13

    .line 542
    :goto_14
    if-eqz v9, :cond_15

    .line 543
    .line 544
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getWidth()I

    .line 545
    .line 546
    .line 547
    move-result v11

    .line 548
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getHeight()I

    .line 549
    .line 550
    .line 551
    move-result v12
    :try_end_8
    .catch Ljava/lang/OutOfMemoryError; {:try_start_8 .. :try_end_8} :catch_5
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 552
    :cond_15
    move-object v1, v9

    .line 553
    move v2, v11

    .line 554
    const/4 v8, 0x0

    .line 555
    goto :goto_15

    .line 556
    :cond_16
    move-object v1, v9

    .line 557
    move v2, v11

    .line 558
    :goto_15
    if-nez v1, :cond_17

    .line 559
    .line 560
    :try_start_9
    iput v3, v4, Lׅ/vg;->X:I

    .line 561
    .line 562
    iput v3, v4, Lׅ/vg;->x:I

    .line 563
    .line 564
    const/4 v0, 0x0

    .line 565
    iput v0, v4, Lׅ/vg;->Х:F

    .line 566
    .line 567
    :goto_16
    return-object v5

    .line 568
    :goto_17
    move-object v5, v1

    .line 569
    goto :goto_1b

    .line 570
    :goto_18
    move-object v5, v1

    .line 571
    goto :goto_1c

    .line 572
    :cond_17
    if-nez v8, :cond_18

    .line 573
    .line 574
    iget v0, v4, Lׅ/vg;->A:I

    .line 575
    .line 576
    if-eqz v0, :cond_18

    .line 577
    .line 578
    const/4 v6, 0x1

    .line 579
    move-object v5, v10

    .line 580
    move v3, v12

    .line 581
    invoke-static/range {v1 .. v6}, Lׅ/wg;->К(Landroid/graphics/Bitmap;IILׅ/vg;Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 582
    .line 583
    .line 584
    move-result-object v0
    :try_end_9
    .catch Ljava/lang/OutOfMemoryError; {:try_start_9 .. :try_end_9} :catch_8
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 585
    move-object v5, v0

    .line 586
    goto :goto_19

    .line 587
    :catchall_7
    move-exception v0

    .line 588
    goto :goto_17

    .line 589
    :catch_8
    move-exception v0

    .line 590
    goto :goto_18

    .line 591
    :cond_18
    move-object v5, v1

    .line 592
    :goto_19
    :try_start_a
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->prepareToDraw()V

    .line 593
    .line 594
    .line 595
    goto :goto_1d

    .line 596
    :cond_19
    :goto_1a
    iput v3, v4, Lׅ/vg;->X:I

    .line 597
    .line 598
    iput v3, v4, Lׅ/vg;->x:I

    .line 599
    .line 600
    const/4 v0, 0x0

    .line 601
    iput v0, v4, Lׅ/vg;->Х:F
    :try_end_a
    .catch Ljava/lang/OutOfMemoryError; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 602
    .line 603
    return-object v5

    .line 604
    :goto_1b
    const-string v1, ""

    .line 605
    .line 606
    invoke-static {v7, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 607
    .line 608
    .line 609
    goto :goto_1d

    .line 610
    :goto_1c
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 611
    .line 612
    .line 613
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 614
    .line 615
    .line 616
    new-instance v1, Ljava/lang/StringBuilder;

    .line 617
    .line 618
    const-string v2, "scaleW="

    .line 619
    .line 620
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 621
    .line 622
    .line 623
    iget v2, v4, Lׅ/vg;->B:I

    .line 624
    .line 625
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 626
    .line 627
    .line 628
    const-string v2, " scaleH="

    .line 629
    .line 630
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 631
    .line 632
    .line 633
    iget v2, v4, Lׅ/vg;->А:I

    .line 634
    .line 635
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v1

    .line 642
    invoke-static {v7, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 643
    .line 644
    .line 645
    :goto_1d
    return-object v5
.end method

.method public static y(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lׅ/vg;)V
    .locals 11

    .line 1
    iget v0, p2, Lׅ/vg;->B:I

    .line 2
    .line 3
    if-lez v0, :cond_3

    .line 4
    .line 5
    iget v0, p2, Lׅ/vg;->А:I

    .line 6
    .line 7
    if-lez v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lׅ/wg;->Х(Landroid/graphics/Bitmap$Config;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getDensity()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0, v0}, Landroid/graphics/Bitmap;->setDensity(I)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p2, Lׅ/vg;->К:Landroid/graphics/Canvas;

    .line 37
    .line 38
    iget-object v1, p2, Lׅ/vg;->Р:Landroid/graphics/Matrix;

    .line 39
    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    new-instance v1, Landroid/graphics/Matrix;

    .line 43
    .line 44
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v1, p2, Lׅ/vg;->Р:Landroid/graphics/Matrix;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {v1}, Landroid/graphics/Matrix;->reset()V

    .line 51
    .line 52
    .line 53
    :goto_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    mul-int v6, v2, v5

    .line 70
    .line 71
    mul-int v7, v3, v4

    .line 72
    .line 73
    const/high16 v8, 0x3f000000    # 0.5f

    .line 74
    .line 75
    const/high16 v9, 0x3f800000    # 1.0f

    .line 76
    .line 77
    const/4 v10, 0x0

    .line 78
    if-le v6, v7, :cond_2

    .line 79
    .line 80
    int-to-float v5, v5

    .line 81
    int-to-float v3, v3

    .line 82
    div-float/2addr v5, v3

    .line 83
    invoke-static {v9, v5}, Ljava/lang/Math;->min(FF)F

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    int-to-float v4, v4

    .line 88
    int-to-float v2, v2

    .line 89
    mul-float v2, v2, v3

    .line 90
    .line 91
    sub-float/2addr v4, v2

    .line 92
    mul-float v4, v4, v8

    .line 93
    .line 94
    move v10, v4

    .line 95
    const/4 v4, 0x0

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    int-to-float v4, v4

    .line 98
    int-to-float v2, v2

    .line 99
    div-float/2addr v4, v2

    .line 100
    invoke-static {v9, v4}, Ljava/lang/Math;->min(FF)F

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    int-to-float v4, v5

    .line 105
    int-to-float v3, v3

    .line 106
    mul-float v3, v3, v2

    .line 107
    .line 108
    sub-float/2addr v4, v3

    .line 109
    mul-float v4, v4, v8

    .line 110
    .line 111
    move v3, v2

    .line 112
    :goto_1
    invoke-virtual {v1, v3, v3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 113
    .line 114
    .line 115
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    int-to-float v2, v2

    .line 120
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    int-to-float v3, v3

    .line 125
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, p0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 129
    .line 130
    .line 131
    iget-object p2, p2, Lׅ/vg;->K:Landroid/graphics/Paint;

    .line 132
    .line 133
    invoke-virtual {v0, p1, v1, p2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 134
    .line 135
    .line 136
    const/4 p2, 0x0

    .line 137
    invoke-virtual {v0, p2}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    invoke-virtual {p0, p1}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 149
    .line 150
    new-instance p1, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    const-string v0, "scaleW/H must be > 0 buCtx="

    .line 153
    .line 154
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw p0
.end method

.method public static А(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-gtz v0, :cond_1

    .line 14
    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :cond_1
    return-object p0
.end method

.method public static В(III)I
    .locals 2

    .line 1
    if-lt p1, p2, :cond_4

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-lt p2, v0, :cond_3

    .line 5
    .line 6
    :goto_0
    if-lt p1, p2, :cond_2

    .line 7
    .line 8
    if-lt p0, p1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    shr-int/lit8 v0, p1, 0x1

    .line 12
    .line 13
    shr-int/lit8 v1, p1, 0x4

    .line 14
    .line 15
    add-int/2addr v1, v0

    .line 16
    if-le p0, v1, :cond_1

    .line 17
    .line 18
    :goto_1
    return p1

    .line 19
    :cond_1
    move p1, v0

    .line 20
    goto :goto_0

    .line 21
    :cond_2
    return p2

    .line 22
    :cond_3
    new-instance p0, Ljava/lang/RuntimeException;

    .line 23
    .line 24
    const-string p1, "min="

    .line 25
    .line 26
    const-string v0, " < 1"

    .line 27
    .line 28
    invoke-static {p2, p1, v0}, Lׅ/hw1;->y(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_4
    new-instance p0, Ljava/lang/RuntimeException;

    .line 37
    .line 38
    const-string v0, "max="

    .line 39
    .line 40
    const-string v1, " < min="

    .line 41
    .line 42
    invoke-static {p1, v0, p2, v1}, Lׅ/cz0;->H(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0
.end method

.method public static К(Landroid/graphics/Bitmap;IILׅ/vg;Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;
    .locals 5

    .line 1
    invoke-static {p4}, Lׅ/wg;->Х(Landroid/graphics/Bitmap$Config;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_a

    .line 6
    .line 7
    iget v0, p3, Lׅ/vg;->A:I

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x5

    .line 12
    const/4 v4, 0x0

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {p1, p2, p3, p4, v0}, Lׅ/wg;->у(IILׅ/vg;Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v1, p3, Lׅ/vg;->y:Lׅ/z5;

    .line 25
    .line 26
    if-eqz v1, :cond_5

    .line 27
    .line 28
    if-ne v0, v3, :cond_1

    .line 29
    .line 30
    iget v0, p3, Lׅ/vg;->B:I

    .line 31
    .line 32
    iget v1, p3, Lׅ/vg;->А:I

    .line 33
    .line 34
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    move p2, p1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget p1, p3, Lׅ/vg;->B:I

    .line 49
    .line 50
    iget p2, p3, Lׅ/vg;->А:I

    .line 51
    .line 52
    :goto_0
    iget-object v0, p3, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 53
    .line 54
    iget-object v0, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 55
    .line 56
    if-nez v0, :cond_2

    .line 57
    .line 58
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 59
    .line 60
    :cond_2
    iget-object v0, p3, Lׅ/vg;->y:Lׅ/z5;

    .line 61
    .line 62
    invoke-virtual {v0, p1, p2}, Lׅ/i;->о(II)Landroid/graphics/Bitmap;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 75
    .line 76
    .line 77
    :cond_3
    invoke-virtual {v0, p1, p2, p4}, Landroid/graphics/Bitmap;->reconfigure(IILandroid/graphics/Bitmap$Config;)V

    .line 78
    .line 79
    .line 80
    :cond_4
    move-object p1, v0

    .line 81
    goto :goto_1

    .line 82
    :cond_5
    move-object p1, v4

    .line 83
    :goto_1
    if-eqz p1, :cond_a

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isMutable()Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    if-eqz p2, :cond_a

    .line 90
    .line 91
    iget p2, p3, Lׅ/vg;->A:I

    .line 92
    .line 93
    if-ne p2, v3, :cond_6

    .line 94
    .line 95
    invoke-static {p1, p0, p3}, Lׅ/wg;->y(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lׅ/vg;)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_6
    iget p2, p3, Lׅ/vg;->B:I

    .line 100
    .line 101
    if-lez p2, :cond_9

    .line 102
    .line 103
    iget p2, p3, Lׅ/vg;->А:I

    .line 104
    .line 105
    if-lez p2, :cond_8

    .line 106
    .line 107
    iget-object p2, p3, Lׅ/vg;->Н:Landroid/graphics/Rect;

    .line 108
    .line 109
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 110
    .line 111
    .line 112
    move-result p4

    .line 113
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    invoke-virtual {p2, v2, v2, p4, v0}, Landroid/graphics/Rect;->set(IIII)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getDensity()I

    .line 121
    .line 122
    .line 123
    move-result p4

    .line 124
    invoke-virtual {p1, p4}, Landroid/graphics/Bitmap;->setDensity(I)V

    .line 125
    .line 126
    .line 127
    iget-object p4, p3, Lׅ/vg;->К:Landroid/graphics/Canvas;

    .line 128
    .line 129
    invoke-virtual {p4, p1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 130
    .line 131
    .line 132
    iget-object p3, p3, Lׅ/vg;->K:Landroid/graphics/Paint;

    .line 133
    .line 134
    invoke-virtual {p4, p0, v4, p2, p3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p4, v4}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 141
    .line 142
    .line 143
    move-result p2

    .line 144
    invoke-virtual {p1, p2}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 145
    .line 146
    .line 147
    :goto_2
    if-eqz p5, :cond_7

    .line 148
    .line 149
    if-eq p1, p0, :cond_7

    .line 150
    .line 151
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    .line 152
    .line 153
    .line 154
    :cond_7
    return-object p1

    .line 155
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 156
    .line 157
    const-string p1, "scaleH must be > 0"

    .line 158
    .line 159
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p0

    .line 163
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 164
    .line 165
    const-string p1, "scaleW must be > 0"

    .line 166
    .line 167
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p0

    .line 171
    :cond_a
    invoke-static {p0, p3}, Lׅ/wg;->B(Landroid/graphics/Bitmap;Lׅ/vg;)Landroid/graphics/Bitmap;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    if-eqz p5, :cond_b

    .line 176
    .line 177
    if-eq p1, p0, :cond_b

    .line 178
    .line 179
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    .line 180
    .line 181
    .line 182
    :cond_b
    return-object p1
.end method

.method public static Х(Landroid/graphics/Bitmap$Config;)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lׅ/jc;->Х()Landroid/graphics/Bitmap$Config;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static у(IILׅ/vg;Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;
    .locals 10

    .line 1
    iget-object v2, p2, Lׅ/vg;->у:[I

    .line 2
    .line 3
    iget v3, p2, Lׅ/vg;->B:I

    .line 4
    .line 5
    iget v4, p2, Lׅ/vg;->А:I

    .line 6
    .line 7
    iget-object v5, p2, Lׅ/vg;->Н:Landroid/graphics/Rect;

    .line 8
    .line 9
    move v0, p0

    .line 10
    move v1, p1

    .line 11
    invoke-static/range {v0 .. v5}, Lׅ/wg;->A(II[IIILandroid/graphics/Rect;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p2, Lׅ/vg;->Н:Landroid/graphics/Rect;

    .line 15
    .line 16
    iget p1, p0, Landroid/graphics/Rect;->right:I

    .line 17
    .line 18
    iget p0, p0, Landroid/graphics/Rect;->bottom:I

    .line 19
    .line 20
    iget-object p2, p2, Lׅ/vg;->y:Lׅ/z5;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p2, p1, p0}, Lׅ/i;->о(II)Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isMutable()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_0

    .line 36
    .line 37
    move-object p2, v2

    .line 38
    :cond_0
    if-eqz p2, :cond_2

    .line 39
    .line 40
    if-eqz p4, :cond_2

    .line 41
    .line 42
    const/4 p4, 0x0

    .line 43
    invoke-virtual {p2, p4}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move-object p2, v2

    .line 48
    :cond_2
    :goto_0
    if-nez p2, :cond_3

    .line 49
    .line 50
    invoke-static {p1, p0, p3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    :cond_3
    if-gt v0, p1, :cond_5

    .line 55
    .line 56
    if-le v1, p0, :cond_4

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_4
    move p0, v0

    .line 60
    move p1, v1

    .line 61
    goto :goto_3

    .line 62
    :cond_5
    :goto_1
    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    .line 63
    .line 64
    if-le v0, v1, :cond_6

    .line 65
    .line 66
    int-to-double v5, p1

    .line 67
    int-to-double v7, v0

    .line 68
    div-double/2addr v5, v7

    .line 69
    int-to-double v0, v1

    .line 70
    mul-double v5, v5, v0

    .line 71
    .line 72
    add-double/2addr v5, v3

    .line 73
    double-to-int p0, v5

    .line 74
    :goto_2
    move v9, p1

    .line 75
    move p1, p0

    .line 76
    move p0, v9

    .line 77
    goto :goto_3

    .line 78
    :cond_6
    int-to-double v5, p0

    .line 79
    int-to-double v7, v1

    .line 80
    div-double/2addr v5, v7

    .line 81
    int-to-double v0, v0

    .line 82
    mul-double v5, v5, v0

    .line 83
    .line 84
    add-double/2addr v5, v3

    .line 85
    double-to-int p1, v5

    .line 86
    goto :goto_2

    .line 87
    :goto_3
    :try_start_0
    invoke-virtual {p2, p0, p1, p3}, Landroid/graphics/Bitmap;->reconfigure(IILandroid/graphics/Bitmap$Config;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    .line 90
    return-object p2

    .line 91
    :catch_0
    move-exception v0

    .line 92
    move-object p0, v0

    .line 93
    const-string p1, "BitmapUtils"

    .line 94
    .line 95
    const-string p2, ""

    .line 96
    .line 97
    invoke-static {p1, p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 98
    .line 99
    .line 100
    return-object v2
.end method

.method public static х(Landroid/graphics/Bitmap$Config;)I
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    sget-object v1, Lׅ/ug;->В:[I

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    aget p0, v1, p0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq p0, v1, :cond_3

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq p0, v2, :cond_2

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq p0, v1, :cond_1

    .line 21
    .line 22
    if-eq p0, v0, :cond_1

    .line 23
    .line 24
    return v0

    .line 25
    :cond_1
    return v2

    .line 26
    :cond_2
    return v1

    .line 27
    :cond_3
    const/16 p0, 0x8

    .line 28
    .line 29
    return p0
.end method
