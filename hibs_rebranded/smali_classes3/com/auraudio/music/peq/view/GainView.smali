.class public Lcom/auraudio/music/peq/view/GainView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final c:Ljava/lang/String; = "GainView"


# instance fields
.field public a:[I

.field public b:Landroid/graphics/Paint;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/peq/view/GainView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/peq/view/GainView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 p1, 0x8

    .line 4
    new-array p1, p1, [I

    fill-array-data p1, :array_0

    iput-object p1, p0, Lcom/auraudio/music/peq/view/GainView;->a:[I

    .line 5
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/peq/view/GainView;->b:Landroid/graphics/Paint;

    return-void

    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method private getXIndex()[I
    .locals 5

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v1, v0, [I

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    sub-int/2addr v2, v3

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    sub-int/2addr v2, v3

    .line 19
    div-int/lit8 v2, v2, 0x7

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v0, :cond_0

    .line 23
    .line 24
    mul-int v4, v2, v3

    .line 25
    .line 26
    aput v4, v1, v3

    .line 27
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-object v1
.end method


# virtual methods
.method public a(F[Landroid/graphics/PointF;)F
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    aget-object v0, p2, v0

    .line 3
    .line 4
    iget v0, v0, Landroid/graphics/PointF;->x:F

    .line 5
    .line 6
    mul-float v0, v0, p1

    .line 7
    .line 8
    mul-float v0, v0, p1

    .line 9
    .line 10
    mul-float v0, v0, p1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    aget-object v1, p2, v1

    .line 14
    .line 15
    iget v1, v1, Landroid/graphics/PointF;->x:F

    .line 16
    .line 17
    const/high16 v2, 0x40400000    # 3.0f

    .line 18
    .line 19
    mul-float v1, v1, v2

    .line 20
    .line 21
    mul-float v1, v1, p1

    .line 22
    .line 23
    mul-float v1, v1, p1

    .line 24
    .line 25
    const/high16 v3, 0x3f800000    # 1.0f

    .line 26
    .line 27
    sub-float/2addr v3, p1

    .line 28
    mul-float v1, v1, v3

    .line 29
    .line 30
    const/4 v4, 0x2

    .line 31
    aget-object v4, p2, v4

    .line 32
    .line 33
    iget v4, v4, Landroid/graphics/PointF;->x:F

    .line 34
    .line 35
    mul-float v4, v4, v2

    .line 36
    .line 37
    mul-float v4, v4, p1

    .line 38
    .line 39
    mul-float v4, v4, v3

    .line 40
    .line 41
    mul-float v4, v4, v3

    .line 42
    .line 43
    const/4 p1, 0x3

    .line 44
    aget-object p1, p2, p1

    .line 45
    .line 46
    iget p1, p1, Landroid/graphics/PointF;->x:F

    .line 47
    .line 48
    mul-float p1, p1, v3

    .line 49
    .line 50
    mul-float p1, p1, v3

    .line 51
    .line 52
    mul-float p1, p1, v3

    .line 53
    .line 54
    add-float/2addr v0, v1

    .line 55
    add-float/2addr v0, v4

    .line 56
    add-float/2addr v0, p1

    .line 57
    return v0
.end method

.method public b(F[Landroid/graphics/PointF;)F
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    aget-object v0, p2, v0

    .line 3
    .line 4
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 5
    .line 6
    mul-float v0, v0, p1

    .line 7
    .line 8
    mul-float v0, v0, p1

    .line 9
    .line 10
    mul-float v0, v0, p1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    aget-object v1, p2, v1

    .line 14
    .line 15
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 16
    .line 17
    const/high16 v2, 0x40400000    # 3.0f

    .line 18
    .line 19
    mul-float v1, v1, v2

    .line 20
    .line 21
    mul-float v1, v1, p1

    .line 22
    .line 23
    mul-float v1, v1, p1

    .line 24
    .line 25
    const/high16 v3, 0x3f800000    # 1.0f

    .line 26
    .line 27
    sub-float/2addr v3, p1

    .line 28
    mul-float v1, v1, v3

    .line 29
    .line 30
    const/4 v4, 0x2

    .line 31
    aget-object v4, p2, v4

    .line 32
    .line 33
    iget v4, v4, Landroid/graphics/PointF;->y:F

    .line 34
    .line 35
    mul-float v4, v4, v2

    .line 36
    .line 37
    mul-float v4, v4, p1

    .line 38
    .line 39
    mul-float v4, v4, v3

    .line 40
    .line 41
    mul-float v4, v4, v3

    .line 42
    .line 43
    const/4 p1, 0x3

    .line 44
    aget-object p1, p2, p1

    .line 45
    .line 46
    iget p1, p1, Landroid/graphics/PointF;->y:F

    .line 47
    .line 48
    mul-float p1, p1, v3

    .line 49
    .line 50
    mul-float p1, p1, v3

    .line 51
    .line 52
    mul-float p1, p1, v3

    .line 53
    .line 54
    add-float/2addr v0, v1

    .line 55
    add-float/2addr v0, v4

    .line 56
    add-float/2addr v0, p1

    .line 57
    return v0
.end method

.method public c([Landroid/graphics/PointF;Landroid/graphics/Path;)V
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
    array-length v3, v1

    .line 8
    new-array v4, v3, [Landroid/graphics/PointF;

    .line 9
    .line 10
    const/4 v6, 0x0

    .line 11
    :goto_0
    const/high16 v7, 0x40000000    # 2.0f

    .line 12
    .line 13
    if-ge v6, v3, :cond_1

    .line 14
    .line 15
    add-int/lit8 v8, v6, 0x1

    .line 16
    .line 17
    rem-int v9, v8, v3

    .line 18
    .line 19
    new-instance v10, Landroid/graphics/PointF;

    .line 20
    .line 21
    invoke-direct {v10}, Landroid/graphics/PointF;-><init>()V

    .line 22
    .line 23
    .line 24
    aput-object v10, v4, v6

    .line 25
    .line 26
    add-int/lit8 v11, v3, -0x1

    .line 27
    .line 28
    if-ne v6, v11, :cond_0

    .line 29
    .line 30
    aget-object v6, v1, v6

    .line 31
    .line 32
    iget v9, v6, Landroid/graphics/PointF;->x:F

    .line 33
    .line 34
    iput v9, v10, Landroid/graphics/PointF;->x:F

    .line 35
    .line 36
    iget v6, v6, Landroid/graphics/PointF;->y:F

    .line 37
    .line 38
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingTop()I

    .line 43
    .line 44
    .line 45
    move-result v11

    .line 46
    sub-int/2addr v9, v11

    .line 47
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingBottom()I

    .line 48
    .line 49
    .line 50
    move-result v11

    .line 51
    sub-int/2addr v9, v11

    .line 52
    int-to-float v9, v9

    .line 53
    div-float/2addr v9, v7

    .line 54
    add-float/2addr v6, v9

    .line 55
    div-float/2addr v6, v7

    .line 56
    iput v6, v10, Landroid/graphics/PointF;->y:F

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    aget-object v6, v1, v6

    .line 60
    .line 61
    iget v11, v6, Landroid/graphics/PointF;->x:F

    .line 62
    .line 63
    aget-object v9, v1, v9

    .line 64
    .line 65
    iget v12, v9, Landroid/graphics/PointF;->x:F

    .line 66
    .line 67
    add-float/2addr v11, v12

    .line 68
    div-float/2addr v11, v7

    .line 69
    iput v11, v10, Landroid/graphics/PointF;->x:F

    .line 70
    .line 71
    iget v6, v6, Landroid/graphics/PointF;->y:F

    .line 72
    .line 73
    iget v9, v9, Landroid/graphics/PointF;->y:F

    .line 74
    .line 75
    add-float/2addr v6, v9

    .line 76
    div-float/2addr v6, v7

    .line 77
    iput v6, v10, Landroid/graphics/PointF;->y:F

    .line 78
    .line 79
    :goto_1
    move v6, v8

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    mul-int/lit8 v6, v3, 0x2

    .line 82
    .line 83
    new-array v8, v6, [Landroid/graphics/PointF;

    .line 84
    .line 85
    const/4 v9, 0x0

    .line 86
    :goto_2
    const/4 v10, 0x1

    .line 87
    if-ge v9, v3, :cond_3

    .line 88
    .line 89
    add-int v11, v9, v3

    .line 90
    .line 91
    sub-int/2addr v11, v10

    .line 92
    rem-int/2addr v11, v3

    .line 93
    if-nez v9, :cond_2

    .line 94
    .line 95
    const/4 v11, 0x0

    .line 96
    :cond_2
    new-instance v12, Landroid/graphics/PointF;

    .line 97
    .line 98
    invoke-direct {v12}, Landroid/graphics/PointF;-><init>()V

    .line 99
    .line 100
    .line 101
    aget-object v13, v4, v9

    .line 102
    .line 103
    iget v14, v13, Landroid/graphics/PointF;->x:F

    .line 104
    .line 105
    aget-object v15, v4, v11

    .line 106
    .line 107
    iget v5, v15, Landroid/graphics/PointF;->x:F

    .line 108
    .line 109
    add-float/2addr v14, v5

    .line 110
    div-float/2addr v14, v7

    .line 111
    iput v14, v12, Landroid/graphics/PointF;->x:F

    .line 112
    .line 113
    iget v5, v13, Landroid/graphics/PointF;->y:F

    .line 114
    .line 115
    iget v13, v15, Landroid/graphics/PointF;->y:F

    .line 116
    .line 117
    add-float/2addr v5, v13

    .line 118
    div-float/2addr v5, v7

    .line 119
    iput v5, v12, Landroid/graphics/PointF;->y:F

    .line 120
    .line 121
    aget-object v12, v1, v9

    .line 122
    .line 123
    iget v13, v12, Landroid/graphics/PointF;->x:F

    .line 124
    .line 125
    sub-float/2addr v13, v14

    .line 126
    iget v12, v12, Landroid/graphics/PointF;->y:F

    .line 127
    .line 128
    sub-float/2addr v12, v5

    .line 129
    mul-int/lit8 v5, v9, 0x2

    .line 130
    .line 131
    new-instance v14, Landroid/graphics/PointF;

    .line 132
    .line 133
    invoke-direct {v14}, Landroid/graphics/PointF;-><init>()V

    .line 134
    .line 135
    .line 136
    aput-object v14, v8, v5

    .line 137
    .line 138
    aget-object v11, v4, v11

    .line 139
    .line 140
    iget v15, v11, Landroid/graphics/PointF;->x:F

    .line 141
    .line 142
    add-float/2addr v15, v13

    .line 143
    iput v15, v14, Landroid/graphics/PointF;->x:F

    .line 144
    .line 145
    iget v11, v11, Landroid/graphics/PointF;->y:F

    .line 146
    .line 147
    add-float/2addr v11, v12

    .line 148
    iput v11, v14, Landroid/graphics/PointF;->y:F

    .line 149
    .line 150
    aget-object v7, v1, v9

    .line 151
    .line 152
    iget v10, v7, Landroid/graphics/PointF;->x:F

    .line 153
    .line 154
    sub-float/2addr v15, v10

    .line 155
    const v18, 0x3f19999a    # 0.6f

    .line 156
    .line 157
    .line 158
    mul-float v15, v15, v18

    .line 159
    .line 160
    iget v7, v7, Landroid/graphics/PointF;->y:F

    .line 161
    .line 162
    sub-float/2addr v11, v7

    .line 163
    mul-float v11, v11, v18

    .line 164
    .line 165
    add-float/2addr v10, v15

    .line 166
    iput v10, v14, Landroid/graphics/PointF;->x:F

    .line 167
    .line 168
    add-float/2addr v7, v11

    .line 169
    iput v7, v14, Landroid/graphics/PointF;->y:F

    .line 170
    .line 171
    const/4 v7, 0x1

    .line 172
    add-int/2addr v5, v7

    .line 173
    rem-int/2addr v5, v6

    .line 174
    new-instance v7, Landroid/graphics/PointF;

    .line 175
    .line 176
    invoke-direct {v7}, Landroid/graphics/PointF;-><init>()V

    .line 177
    .line 178
    .line 179
    aput-object v7, v8, v5

    .line 180
    .line 181
    aget-object v5, v4, v9

    .line 182
    .line 183
    iget v10, v5, Landroid/graphics/PointF;->x:F

    .line 184
    .line 185
    add-float/2addr v10, v13

    .line 186
    iput v10, v7, Landroid/graphics/PointF;->x:F

    .line 187
    .line 188
    iget v5, v5, Landroid/graphics/PointF;->y:F

    .line 189
    .line 190
    add-float/2addr v5, v12

    .line 191
    iput v5, v7, Landroid/graphics/PointF;->y:F

    .line 192
    .line 193
    aget-object v11, v1, v9

    .line 194
    .line 195
    iget v12, v11, Landroid/graphics/PointF;->x:F

    .line 196
    .line 197
    sub-float/2addr v10, v12

    .line 198
    mul-float v10, v10, v18

    .line 199
    .line 200
    iget v11, v11, Landroid/graphics/PointF;->y:F

    .line 201
    .line 202
    sub-float/2addr v5, v11

    .line 203
    mul-float v5, v5, v18

    .line 204
    .line 205
    add-float/2addr v12, v10

    .line 206
    iput v12, v7, Landroid/graphics/PointF;->x:F

    .line 207
    .line 208
    add-float/2addr v11, v5

    .line 209
    iput v11, v7, Landroid/graphics/PointF;->y:F

    .line 210
    .line 211
    add-int/lit8 v9, v9, 0x1

    .line 212
    .line 213
    const/high16 v7, 0x40000000    # 2.0f

    .line 214
    .line 215
    goto/16 :goto_2

    .line 216
    .line 217
    :cond_3
    const/4 v4, 0x4

    .line 218
    new-array v4, v4, [Landroid/graphics/PointF;

    .line 219
    .line 220
    const/4 v5, 0x0

    .line 221
    const/4 v7, 0x1

    .line 222
    :goto_3
    if-ge v5, v3, :cond_9

    .line 223
    .line 224
    aget-object v9, v1, v5

    .line 225
    .line 226
    const/4 v10, 0x0

    .line 227
    aput-object v9, v4, v10

    .line 228
    .line 229
    mul-int/lit8 v9, v5, 0x2

    .line 230
    .line 231
    add-int/lit8 v11, v9, 0x1

    .line 232
    .line 233
    aget-object v11, v8, v11

    .line 234
    .line 235
    const/4 v12, 0x1

    .line 236
    aput-object v11, v4, v12

    .line 237
    .line 238
    iget v11, v11, Landroid/graphics/PointF;->x:F

    .line 239
    .line 240
    aget-object v13, v1, v5

    .line 241
    .line 242
    iget v14, v13, Landroid/graphics/PointF;->x:F

    .line 243
    .line 244
    cmpg-float v11, v11, v14

    .line 245
    .line 246
    if-gez v11, :cond_4

    .line 247
    .line 248
    aput-object v13, v4, v12

    .line 249
    .line 250
    :cond_4
    add-int/lit8 v9, v9, 0x2

    .line 251
    .line 252
    rem-int/2addr v9, v6

    .line 253
    aget-object v9, v8, v9

    .line 254
    .line 255
    const/4 v11, 0x2

    .line 256
    aput-object v9, v4, v11

    .line 257
    .line 258
    iget v9, v9, Landroid/graphics/PointF;->x:F

    .line 259
    .line 260
    aget-object v13, v1, v5

    .line 261
    .line 262
    iget v14, v13, Landroid/graphics/PointF;->x:F

    .line 263
    .line 264
    cmpg-float v9, v9, v14

    .line 265
    .line 266
    if-gez v9, :cond_5

    .line 267
    .line 268
    aput-object v13, v4, v11

    .line 269
    .line 270
    :cond_5
    add-int/lit8 v9, v5, 0x1

    .line 271
    .line 272
    rem-int v11, v9, v3

    .line 273
    .line 274
    aget-object v11, v1, v11

    .line 275
    .line 276
    const/4 v13, 0x3

    .line 277
    aput-object v11, v4, v13

    .line 278
    .line 279
    iget v11, v11, Landroid/graphics/PointF;->x:F

    .line 280
    .line 281
    aget-object v5, v1, v5

    .line 282
    .line 283
    iget v14, v5, Landroid/graphics/PointF;->x:F

    .line 284
    .line 285
    cmpg-float v11, v11, v14

    .line 286
    .line 287
    if-gez v11, :cond_6

    .line 288
    .line 289
    aput-object v5, v4, v13

    .line 290
    .line 291
    :cond_6
    const/high16 v5, 0x3f800000    # 1.0f

    .line 292
    .line 293
    :goto_4
    const/4 v11, 0x0

    .line 294
    cmpl-float v11, v5, v11

    .line 295
    .line 296
    if-ltz v11, :cond_8

    .line 297
    .line 298
    invoke-virtual {v0, v5, v4}, Lcom/auraudio/music/peq/view/GainView;->a(F[Landroid/graphics/PointF;)F

    .line 299
    .line 300
    .line 301
    move-result v11

    .line 302
    invoke-virtual {v0, v5, v4}, Lcom/auraudio/music/peq/view/GainView;->b(F[Landroid/graphics/PointF;)F

    .line 303
    .line 304
    .line 305
    move-result v13

    .line 306
    float-to-double v14, v5

    .line 307
    const-wide v16, 0x3f747ae147ae147bL    # 0.005

    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    sub-double v14, v14, v16

    .line 313
    .line 314
    double-to-float v5, v14

    .line 315
    if-eqz v7, :cond_7

    .line 316
    .line 317
    invoke-virtual {v2, v11, v13}, Landroid/graphics/Path;->moveTo(FF)V

    .line 318
    .line 319
    .line 320
    const/4 v7, 0x0

    .line 321
    goto :goto_4

    .line 322
    :cond_7
    invoke-virtual {v2, v11, v13}, Landroid/graphics/Path;->lineTo(FF)V

    .line 323
    .line 324
    .line 325
    goto :goto_4

    .line 326
    :cond_8
    move v5, v9

    .line 327
    goto :goto_3

    .line 328
    :cond_9
    return-void
.end method

.method public d(Ljava/util/List;[Landroid/graphics/PointF;Landroid/graphics/Path;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/graphics/PointF;",
            ">;[",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/Path;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p2

    .line 3
    add-int/lit8 v1, v1, -0x1

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    aget-object v1, p2, v0

    .line 8
    .line 9
    iget v2, v1, Landroid/graphics/PointF;->x:F

    .line 10
    .line 11
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 12
    .line 13
    invoke-virtual {p3, v2, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 14
    .line 15
    .line 16
    mul-int/lit8 v1, v0, 0x2

    .line 17
    .line 18
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroid/graphics/PointF;

    .line 23
    .line 24
    iget v4, v2, Landroid/graphics/PointF;->x:F

    .line 25
    .line 26
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroid/graphics/PointF;

    .line 31
    .line 32
    iget v5, v2, Landroid/graphics/PointF;->y:F

    .line 33
    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Landroid/graphics/PointF;

    .line 41
    .line 42
    iget v6, v2, Landroid/graphics/PointF;->x:F

    .line 43
    .line 44
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Landroid/graphics/PointF;

    .line 49
    .line 50
    iget v7, v1, Landroid/graphics/PointF;->y:F

    .line 51
    .line 52
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    aget-object v1, p2, v0

    .line 55
    .line 56
    iget v8, v1, Landroid/graphics/PointF;->x:F

    .line 57
    .line 58
    iget v9, v1, Landroid/graphics/PointF;->y:F

    .line 59
    .line 60
    move-object v3, p3

    .line 61
    invoke-virtual/range {v3 .. v9}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return-void
.end method

.method public final e([Landroid/graphics/PointF;)Ljava/util/List;
    .locals 10

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aget-object v1, p1, v1

    .line 8
    .line 9
    iget v2, v1, Landroid/graphics/PointF;->x:F

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    aget-object v4, p1, v3

    .line 13
    .line 14
    iget v4, v4, Landroid/graphics/PointF;->x:F

    .line 15
    .line 16
    sub-float/2addr v4, v2

    .line 17
    const v5, 0x3e99999a    # 0.3f

    .line 18
    .line 19
    .line 20
    mul-float v4, v4, v5

    .line 21
    .line 22
    add-float/2addr v2, v4

    .line 23
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 24
    .line 25
    new-instance v4, Landroid/graphics/PointF;

    .line 26
    .line 27
    invoke-direct {v4, v2, v1}, Landroid/graphics/PointF;-><init>(FF)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    :goto_0
    array-length v2, p1

    .line 35
    sub-int/2addr v2, v3

    .line 36
    if-ge v1, v2, :cond_0

    .line 37
    .line 38
    add-int/lit8 v2, v1, 0x1

    .line 39
    .line 40
    aget-object v4, p1, v2

    .line 41
    .line 42
    iget v6, v4, Landroid/graphics/PointF;->y:F

    .line 43
    .line 44
    add-int/lit8 v7, v1, -0x1

    .line 45
    .line 46
    aget-object v7, p1, v7

    .line 47
    .line 48
    iget v8, v7, Landroid/graphics/PointF;->y:F

    .line 49
    .line 50
    sub-float/2addr v6, v8

    .line 51
    iget v4, v4, Landroid/graphics/PointF;->x:F

    .line 52
    .line 53
    iget v7, v7, Landroid/graphics/PointF;->x:F

    .line 54
    .line 55
    sub-float/2addr v4, v7

    .line 56
    div-float/2addr v6, v4

    .line 57
    aget-object v4, p1, v1

    .line 58
    .line 59
    iget v8, v4, Landroid/graphics/PointF;->y:F

    .line 60
    .line 61
    iget v4, v4, Landroid/graphics/PointF;->x:F

    .line 62
    .line 63
    mul-float v9, v6, v4

    .line 64
    .line 65
    sub-float/2addr v8, v9

    .line 66
    sub-float v7, v4, v7

    .line 67
    .line 68
    mul-float v7, v7, v5

    .line 69
    .line 70
    sub-float/2addr v4, v7

    .line 71
    mul-float v7, v6, v4

    .line 72
    .line 73
    add-float/2addr v7, v8

    .line 74
    new-instance v9, Landroid/graphics/PointF;

    .line 75
    .line 76
    invoke-direct {v9, v4, v7}, Landroid/graphics/PointF;-><init>(FF)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v0, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    aget-object v1, p1, v1

    .line 83
    .line 84
    iget v1, v1, Landroid/graphics/PointF;->x:F

    .line 85
    .line 86
    aget-object v4, p1, v2

    .line 87
    .line 88
    iget v4, v4, Landroid/graphics/PointF;->x:F

    .line 89
    .line 90
    sub-float/2addr v4, v1

    .line 91
    mul-float v4, v4, v5

    .line 92
    .line 93
    add-float/2addr v1, v4

    .line 94
    mul-float v6, v6, v1

    .line 95
    .line 96
    add-float/2addr v6, v8

    .line 97
    new-instance v4, Landroid/graphics/PointF;

    .line 98
    .line 99
    invoke-direct {v4, v1, v6}, Landroid/graphics/PointF;-><init>(FF)V

    .line 100
    .line 101
    .line 102
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move v1, v2

    .line 106
    goto :goto_0

    .line 107
    :cond_0
    array-length v1, p1

    .line 108
    sub-int/2addr v1, v3

    .line 109
    aget-object v1, p1, v1

    .line 110
    .line 111
    iget v1, v1, Landroid/graphics/PointF;->x:F

    .line 112
    .line 113
    array-length v2, p1

    .line 114
    sub-int/2addr v2, v3

    .line 115
    aget-object v2, p1, v2

    .line 116
    .line 117
    iget v2, v2, Landroid/graphics/PointF;->x:F

    .line 118
    .line 119
    array-length v4, p1

    .line 120
    add-int/lit8 v4, v4, -0x2

    .line 121
    .line 122
    aget-object v4, p1, v4

    .line 123
    .line 124
    iget v4, v4, Landroid/graphics/PointF;->x:F

    .line 125
    .line 126
    sub-float/2addr v2, v4

    .line 127
    mul-float v2, v2, v5

    .line 128
    .line 129
    sub-float/2addr v1, v2

    .line 130
    array-length v2, p1

    .line 131
    sub-int/2addr v2, v3

    .line 132
    aget-object p1, p1, v2

    .line 133
    .line 134
    iget p1, p1, Landroid/graphics/PointF;->y:F

    .line 135
    .line 136
    new-instance v2, Landroid/graphics/PointF;

    .line 137
    .line 138
    invoke-direct {v2, v1, p1}, Landroid/graphics/PointF;-><init>(FF)V

    .line 139
    .line 140
    .line 141
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    return-object v0
.end method

.method public f(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/peq/view/GainView;->a:[I

    .line 2
    .line 3
    aput p2, v0, p1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 13
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "DrawAllocation"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/peq/view/GainView;->a:[I

    .line 5
    .line 6
    array-length v0, v0

    .line 7
    new-array v0, v0, [I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/peq/view/GainView;->a:[I

    .line 12
    .line 13
    array-length v4, v3

    .line 14
    if-ge v2, v4, :cond_0

    .line 15
    .line 16
    aget v3, v3, v2

    .line 17
    .line 18
    neg-int v3, v3

    .line 19
    aput v3, v0, v2

    .line 20
    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/peq/view/GainView;->getXIndex()[I

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    array-length v3, v2

    .line 29
    new-array v4, v3, [I

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    sub-int/2addr v5, v6

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    sub-int/2addr v5, v6

    .line 45
    div-int/lit8 v5, v5, 0x2

    .line 46
    .line 47
    const/4 v6, 0x0

    .line 48
    :goto_1
    if-ge v6, v3, :cond_1

    .line 49
    .line 50
    aget v7, v0, v6

    .line 51
    .line 52
    mul-int v7, v7, v5

    .line 53
    .line 54
    div-int/lit8 v7, v7, 0xc

    .line 55
    .line 56
    add-int/2addr v7, v5

    .line 57
    aput v7, v4, v6

    .line 58
    .line 59
    add-int/lit8 v6, v6, 0x1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    array-length v0, v2

    .line 63
    const-wide v6, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    const-wide/16 v8, 0x1

    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    :goto_2
    if-ge v3, v0, :cond_4

    .line 72
    .line 73
    aget v10, v2, v3

    .line 74
    .line 75
    int-to-double v10, v10

    .line 76
    cmpl-double v12, v10, v8

    .line 77
    .line 78
    if-lez v12, :cond_2

    .line 79
    .line 80
    move-wide v8, v10

    .line 81
    :cond_2
    cmpg-double v12, v10, v6

    .line 82
    .line 83
    if-gez v12, :cond_3

    .line 84
    .line 85
    move-wide v6, v10

    .line 86
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    int-to-float v3, v3

    .line 102
    int-to-float v6, v6

    .line 103
    invoke-virtual {p1, v3, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 104
    .line 105
    .line 106
    iget-object v3, p0, Lcom/auraudio/music/peq/view/GainView;->b:Landroid/graphics/Paint;

    .line 107
    .line 108
    const/4 v6, 0x1

    .line 109
    invoke-virtual {v3, v6}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 110
    .line 111
    .line 112
    sget-object v6, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 113
    .line 114
    invoke-virtual {v3, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 115
    .line 116
    .line 117
    const/high16 v6, 0x40000000    # 2.0f

    .line 118
    .line 119
    invoke-virtual {v3, v6}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 120
    .line 121
    .line 122
    const-string v6, "#959595"

    .line 123
    .line 124
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    invoke-virtual {v3, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 129
    .line 130
    .line 131
    int-to-float v11, v5

    .line 132
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    sub-int/2addr v5, v6

    .line 141
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    sub-int/2addr v5, v6

    .line 146
    int-to-float v10, v5

    .line 147
    const/4 v8, 0x0

    .line 148
    move-object v7, p1

    .line 149
    move v9, v11

    .line 150
    move-object v12, v3

    .line 151
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 152
    .line 153
    .line 154
    array-length v5, v2

    .line 155
    new-array v6, v5, [Landroid/graphics/PointF;

    .line 156
    .line 157
    :goto_3
    if-ge v1, v5, :cond_5

    .line 158
    .line 159
    new-instance v7, Landroid/graphics/PointF;

    .line 160
    .line 161
    invoke-direct {v7}, Landroid/graphics/PointF;-><init>()V

    .line 162
    .line 163
    .line 164
    aput-object v7, v6, v1

    .line 165
    .line 166
    aget v8, v2, v1

    .line 167
    .line 168
    int-to-float v8, v8

    .line 169
    iput v8, v7, Landroid/graphics/PointF;->x:F

    .line 170
    .line 171
    aget v8, v4, v1

    .line 172
    .line 173
    int-to-float v8, v8

    .line 174
    iput v8, v7, Landroid/graphics/PointF;->y:F

    .line 175
    .line 176
    add-int/lit8 v1, v1, 0x1

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_5
    invoke-virtual {p0, v6}, Lcom/auraudio/music/peq/view/GainView;->e([Landroid/graphics/PointF;)Ljava/util/List;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    const/high16 v2, 0x40400000    # 3.0f

    .line 184
    .line 185
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 186
    .line 187
    .line 188
    const/high16 v2, -0x1000000

    .line 189
    .line 190
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 191
    .line 192
    .line 193
    new-instance v2, Landroid/graphics/Path;

    .line 194
    .line 195
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0, v1, v6, v2}, Lcom/auraudio/music/peq/view/GainView;->d(Ljava/util/List;[Landroid/graphics/PointF;Landroid/graphics/Path;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 205
    .line 206
    .line 207
    return-void
.end method
