.class public Ls9/s;
.super Lr9/b;
.source "SourceFile"


# instance fields
.field public h:[F

.field public i:[F

.field public j:F

.field public k:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lr9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v1, v0, [F

    .line 6
    .line 7
    iput-object v1, p0, Ls9/s;->h:[F

    .line 8
    .line 9
    new-array v0, v0, [F

    .line 10
    .line 11
    iput-object v0, p0, Ls9/s;->i:[F

    .line 12
    .line 13
    const/high16 v0, 0x3f800000    # 1.0f

    .line 14
    .line 15
    iput v0, p0, Ls9/s;->k:F

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public d(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    div-int/lit8 v0, v0, 0x5

    .line 6
    .line 7
    int-to-float v0, v0

    .line 8
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    div-int/lit8 v1, v1, 0x5

    .line 13
    .line 14
    int-to-float v1, v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    const/4 v3, 0x2

    .line 17
    if-ge v2, v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 20
    .line 21
    .line 22
    iget-object v3, p0, Ls9/s;->h:[F

    .line 23
    .line 24
    aget v3, v3, v2

    .line 25
    .line 26
    iget-object v4, p0, Ls9/s;->i:[F

    .line 27
    .line 28
    aget v4, v4, v2

    .line 29
    .line 30
    invoke-virtual {p1, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 31
    .line 32
    .line 33
    iget v3, p0, Ls9/s;->j:F

    .line 34
    .line 35
    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->rotate(F)V

    .line 36
    .line 37
    .line 38
    iget v3, p0, Ls9/s;->k:F

    .line 39
    .line 40
    invoke-virtual {p1, v3, v3}, Landroid/graphics/Canvas;->scale(FF)V

    .line 41
    .line 42
    .line 43
    new-instance v3, Landroid/graphics/RectF;

    .line 44
    .line 45
    neg-float v4, v0

    .line 46
    const/high16 v5, 0x40000000    # 2.0f

    .line 47
    .line 48
    div-float/2addr v4, v5

    .line 49
    neg-float v6, v1

    .line 50
    div-float/2addr v6, v5

    .line 51
    div-float v7, v0, v5

    .line 52
    .line 53
    div-float v5, v1, v5

    .line 54
    .line 55
    invoke-direct {v3, v4, v6, v7, v5}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v3, p2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 62
    .line 63
    .line 64
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    return-void
.end method

.method public m()Ljava/util/ArrayList;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroid/animation/ValueAnimator;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x3

    .line 5
    const/4 v3, 0x2

    .line 6
    const/4 v4, 0x1

    .line 7
    new-instance v5, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 13
    .line 14
    .line 15
    move-result v6

    .line 16
    const/4 v7, 0x5

    .line 17
    div-int/2addr v6, v7

    .line 18
    int-to-float v6, v6

    .line 19
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 20
    .line 21
    .line 22
    move-result v8

    .line 23
    div-int/2addr v8, v7

    .line 24
    int-to-float v8, v8

    .line 25
    const/4 v9, 0x0

    .line 26
    const/4 v10, 0x0

    .line 27
    :goto_0
    if-ge v10, v3, :cond_2

    .line 28
    .line 29
    iget-object v14, v0, Ls9/s;->h:[F

    .line 30
    .line 31
    aput v6, v14, v10

    .line 32
    .line 33
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 34
    .line 35
    .line 36
    move-result v14

    .line 37
    int-to-float v14, v14

    .line 38
    sub-float/2addr v14, v6

    .line 39
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 40
    .line 41
    .line 42
    move-result v15

    .line 43
    int-to-float v15, v15

    .line 44
    sub-float/2addr v15, v6

    .line 45
    new-array v11, v7, [F

    .line 46
    .line 47
    aput v6, v11, v9

    .line 48
    .line 49
    aput v14, v11, v4

    .line 50
    .line 51
    aput v15, v11, v3

    .line 52
    .line 53
    aput v6, v11, v2

    .line 54
    .line 55
    aput v6, v11, v1

    .line 56
    .line 57
    invoke-static {v11}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 58
    .line 59
    .line 60
    move-result-object v11

    .line 61
    if-ne v10, v4, :cond_0

    .line 62
    .line 63
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 64
    .line 65
    .line 66
    move-result v11

    .line 67
    int-to-float v11, v11

    .line 68
    sub-float/2addr v11, v6

    .line 69
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 70
    .line 71
    .line 72
    move-result v14

    .line 73
    int-to-float v14, v14

    .line 74
    sub-float/2addr v14, v6

    .line 75
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 76
    .line 77
    .line 78
    move-result v15

    .line 79
    int-to-float v15, v15

    .line 80
    sub-float/2addr v15, v6

    .line 81
    new-array v12, v7, [F

    .line 82
    .line 83
    aput v11, v12, v9

    .line 84
    .line 85
    aput v6, v12, v4

    .line 86
    .line 87
    aput v6, v12, v3

    .line 88
    .line 89
    aput v14, v12, v2

    .line 90
    .line 91
    aput v15, v12, v1

    .line 92
    .line 93
    invoke-static {v12}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    :cond_0
    new-instance v12, Landroid/view/animation/LinearInterpolator;

    .line 98
    .line 99
    invoke-direct {v12}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v11, v12}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 103
    .line 104
    .line 105
    const-wide/16 v12, 0x640

    .line 106
    .line 107
    invoke-virtual {v11, v12, v13}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 108
    .line 109
    .line 110
    const/4 v12, -0x1

    .line 111
    invoke-virtual {v11, v12}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 112
    .line 113
    .line 114
    new-instance v12, Ls9/s$a;

    .line 115
    .line 116
    invoke-direct {v12, v0, v10}, Ls9/s$a;-><init>(Ls9/s;I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v11, v12}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 120
    .line 121
    .line 122
    iget-object v12, v0, Ls9/s;->i:[F

    .line 123
    .line 124
    aput v8, v12, v10

    .line 125
    .line 126
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 127
    .line 128
    .line 129
    move-result v12

    .line 130
    int-to-float v12, v12

    .line 131
    sub-float/2addr v12, v8

    .line 132
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 133
    .line 134
    .line 135
    move-result v13

    .line 136
    int-to-float v13, v13

    .line 137
    sub-float/2addr v13, v8

    .line 138
    new-array v14, v7, [F

    .line 139
    .line 140
    aput v8, v14, v9

    .line 141
    .line 142
    aput v8, v14, v4

    .line 143
    .line 144
    aput v12, v14, v3

    .line 145
    .line 146
    aput v13, v14, v2

    .line 147
    .line 148
    aput v8, v14, v1

    .line 149
    .line 150
    invoke-static {v14}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 151
    .line 152
    .line 153
    move-result-object v12

    .line 154
    if-ne v10, v4, :cond_1

    .line 155
    .line 156
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 157
    .line 158
    .line 159
    move-result v12

    .line 160
    int-to-float v12, v12

    .line 161
    sub-float/2addr v12, v8

    .line 162
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 163
    .line 164
    .line 165
    move-result v13

    .line 166
    int-to-float v13, v13

    .line 167
    sub-float/2addr v13, v8

    .line 168
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 169
    .line 170
    .line 171
    move-result v14

    .line 172
    int-to-float v14, v14

    .line 173
    sub-float/2addr v14, v8

    .line 174
    new-array v15, v7, [F

    .line 175
    .line 176
    aput v12, v15, v9

    .line 177
    .line 178
    aput v13, v15, v4

    .line 179
    .line 180
    aput v8, v15, v3

    .line 181
    .line 182
    aput v8, v15, v2

    .line 183
    .line 184
    aput v14, v15, v1

    .line 185
    .line 186
    invoke-static {v15}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 187
    .line 188
    .line 189
    move-result-object v12

    .line 190
    :cond_1
    const-wide/16 v13, 0x640

    .line 191
    .line 192
    invoke-virtual {v12, v13, v14}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 193
    .line 194
    .line 195
    new-instance v13, Landroid/view/animation/LinearInterpolator;

    .line 196
    .line 197
    invoke-direct {v13}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v12, v13}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 201
    .line 202
    .line 203
    const/4 v13, -0x1

    .line 204
    invoke-virtual {v12, v13}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 205
    .line 206
    .line 207
    new-instance v13, Ls9/s$b;

    .line 208
    .line 209
    invoke-direct {v13, v0, v10}, Ls9/s$b;-><init>(Ls9/s;I)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v12, v13}, Lr9/b;->a(Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    invoke-virtual {v5, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    add-int/2addr v10, v4

    .line 222
    goto/16 :goto_0

    .line 223
    .line 224
    :cond_2
    new-array v1, v7, [F

    .line 225
    .line 226
    fill-array-data v1, :array_0

    .line 227
    .line 228
    .line 229
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    const-wide/16 v2, 0x640

    .line 234
    .line 235
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 236
    .line 237
    .line 238
    new-instance v4, Landroid/view/animation/LinearInterpolator;

    .line 239
    .line 240
    invoke-direct {v4}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v1, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 244
    .line 245
    .line 246
    const/4 v4, -0x1

    .line 247
    invoke-virtual {v1, v4}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 248
    .line 249
    .line 250
    new-instance v6, Ls9/s$c;

    .line 251
    .line 252
    invoke-direct {v6, v0}, Ls9/s$c;-><init>(Ls9/s;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0, v1, v6}, Lr9/b;->a(Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 256
    .line 257
    .line 258
    new-array v6, v7, [F

    .line 259
    .line 260
    fill-array-data v6, :array_1

    .line 261
    .line 262
    .line 263
    invoke-static {v6}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 264
    .line 265
    .line 266
    move-result-object v6

    .line 267
    invoke-virtual {v6, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 268
    .line 269
    .line 270
    new-instance v2, Landroid/view/animation/LinearInterpolator;

    .line 271
    .line 272
    invoke-direct {v2}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v6, v2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v6, v4}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 279
    .line 280
    .line 281
    new-instance v2, Ls9/s$d;

    .line 282
    .line 283
    invoke-direct {v2, v0}, Ls9/s$d;-><init>(Ls9/s;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v0, v6, v2}, Lr9/b;->a(Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    return-object v5

    .line 296
    nop

    .line 297
    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data

    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    :array_1
    .array-data 4
        0x0
        0x43340000    # 180.0f
        0x43b40000    # 360.0f
        0x44070000    # 540.0f
        0x44340000    # 720.0f
    .end array-data
.end method
