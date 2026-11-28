.class public Ls9/p;
.super Lr9/b;
.source "SourceFile"


# instance fields
.field public h:[F

.field public i:[F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lr9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    new-array v1, v0, [F

    .line 6
    .line 7
    iput-object v1, p0, Ls9/p;->h:[F

    .line 8
    .line 9
    new-array v0, v0, [F

    .line 10
    .line 11
    iput-object v0, p0, Ls9/p;->i:[F

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public d(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V
    .locals 3

    .line 1
    const/high16 v0, 0x40400000    # 3.0f

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 7
    .line 8
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    const/4 v1, 0x3

    .line 13
    if-ge v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ls9/p;->h:[F

    .line 19
    .line 20
    aget v1, v1, v0

    .line 21
    .line 22
    iget-object v2, p0, Ls9/p;->i:[F

    .line 23
    .line 24
    aget v2, v2, v0

    .line 25
    .line 26
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    div-int/lit8 v1, v1, 0xa

    .line 34
    .line 35
    int-to-float v1, v1

    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {p1, v2, v2, v1, p2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-void
.end method

.method public m()Ljava/util/ArrayList;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroid/animation/ValueAnimator;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x1

    .line 5
    new-instance v4, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    div-int/lit8 v5, v5, 0x5

    .line 15
    .line 16
    int-to-float v5, v5

    .line 17
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    div-int/lit8 v6, v6, 0x5

    .line 22
    .line 23
    int-to-float v6, v6

    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v8, 0x0

    .line 26
    :goto_0
    if-ge v8, v2, :cond_4

    .line 27
    .line 28
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 29
    .line 30
    .line 31
    move-result v9

    .line 32
    div-int/2addr v9, v1

    .line 33
    int-to-float v9, v9

    .line 34
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 35
    .line 36
    .line 37
    move-result v10

    .line 38
    int-to-float v10, v10

    .line 39
    sub-float/2addr v10, v5

    .line 40
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 41
    .line 42
    .line 43
    move-result v11

    .line 44
    div-int/2addr v11, v1

    .line 45
    int-to-float v11, v11

    .line 46
    new-array v12, v0, [F

    .line 47
    .line 48
    aput v9, v12, v7

    .line 49
    .line 50
    aput v10, v12, v3

    .line 51
    .line 52
    aput v5, v12, v1

    .line 53
    .line 54
    aput v11, v12, v2

    .line 55
    .line 56
    invoke-static {v12}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    if-ne v8, v3, :cond_0

    .line 61
    .line 62
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    int-to-float v9, v9

    .line 67
    sub-float/2addr v9, v5

    .line 68
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 69
    .line 70
    .line 71
    move-result v10

    .line 72
    div-int/2addr v10, v1

    .line 73
    int-to-float v10, v10

    .line 74
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    int-to-float v11, v11

    .line 79
    sub-float/2addr v11, v5

    .line 80
    new-array v12, v0, [F

    .line 81
    .line 82
    aput v9, v12, v7

    .line 83
    .line 84
    aput v5, v12, v3

    .line 85
    .line 86
    aput v10, v12, v1

    .line 87
    .line 88
    aput v11, v12, v2

    .line 89
    .line 90
    invoke-static {v12}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 91
    .line 92
    .line 93
    move-result-object v9

    .line 94
    goto :goto_1

    .line 95
    :cond_0
    if-ne v8, v1, :cond_1

    .line 96
    .line 97
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    div-int/2addr v9, v1

    .line 102
    int-to-float v9, v9

    .line 103
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    int-to-float v10, v10

    .line 108
    sub-float/2addr v10, v5

    .line 109
    new-array v11, v0, [F

    .line 110
    .line 111
    aput v5, v11, v7

    .line 112
    .line 113
    aput v9, v11, v3

    .line 114
    .line 115
    aput v10, v11, v1

    .line 116
    .line 117
    aput v5, v11, v2

    .line 118
    .line 119
    invoke-static {v11}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    :cond_1
    :goto_1
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 124
    .line 125
    .line 126
    move-result v10

    .line 127
    int-to-float v10, v10

    .line 128
    sub-float/2addr v10, v6

    .line 129
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 130
    .line 131
    .line 132
    move-result v11

    .line 133
    int-to-float v11, v11

    .line 134
    sub-float/2addr v11, v6

    .line 135
    new-array v12, v0, [F

    .line 136
    .line 137
    aput v6, v12, v7

    .line 138
    .line 139
    aput v10, v12, v3

    .line 140
    .line 141
    aput v11, v12, v1

    .line 142
    .line 143
    aput v6, v12, v2

    .line 144
    .line 145
    invoke-static {v12}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    if-ne v8, v3, :cond_2

    .line 150
    .line 151
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 152
    .line 153
    .line 154
    move-result v10

    .line 155
    int-to-float v10, v10

    .line 156
    sub-float/2addr v10, v6

    .line 157
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    int-to-float v11, v11

    .line 162
    sub-float/2addr v11, v6

    .line 163
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 164
    .line 165
    .line 166
    move-result v12

    .line 167
    int-to-float v12, v12

    .line 168
    sub-float/2addr v12, v6

    .line 169
    new-array v13, v0, [F

    .line 170
    .line 171
    aput v10, v13, v7

    .line 172
    .line 173
    aput v11, v13, v3

    .line 174
    .line 175
    aput v6, v13, v1

    .line 176
    .line 177
    aput v12, v13, v2

    .line 178
    .line 179
    invoke-static {v13}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 180
    .line 181
    .line 182
    move-result-object v10

    .line 183
    goto :goto_2

    .line 184
    :cond_2
    if-ne v8, v1, :cond_3

    .line 185
    .line 186
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 187
    .line 188
    .line 189
    move-result v10

    .line 190
    int-to-float v10, v10

    .line 191
    sub-float/2addr v10, v6

    .line 192
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 193
    .line 194
    .line 195
    move-result v11

    .line 196
    int-to-float v11, v11

    .line 197
    sub-float/2addr v11, v6

    .line 198
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 199
    .line 200
    .line 201
    move-result v12

    .line 202
    int-to-float v12, v12

    .line 203
    sub-float/2addr v12, v6

    .line 204
    new-array v13, v0, [F

    .line 205
    .line 206
    aput v10, v13, v7

    .line 207
    .line 208
    aput v6, v13, v3

    .line 209
    .line 210
    aput v11, v13, v1

    .line 211
    .line 212
    aput v12, v13, v2

    .line 213
    .line 214
    invoke-static {v13}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 215
    .line 216
    .line 217
    move-result-object v10

    .line 218
    :cond_3
    :goto_2
    const-wide/16 v11, 0x7d0

    .line 219
    .line 220
    invoke-virtual {v9, v11, v12}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 221
    .line 222
    .line 223
    new-instance v13, Landroid/view/animation/LinearInterpolator;

    .line 224
    .line 225
    invoke-direct {v13}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v9, v13}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 229
    .line 230
    .line 231
    const/4 v13, -0x1

    .line 232
    invoke-virtual {v9, v13}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 233
    .line 234
    .line 235
    new-instance v14, Ls9/p$a;

    .line 236
    .line 237
    invoke-direct {v14, p0, v8}, Ls9/p$a;-><init>(Ls9/p;I)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, v9, v14}, Lr9/b;->a(Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v10, v11, v12}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 244
    .line 245
    .line 246
    new-instance v11, Landroid/view/animation/LinearInterpolator;

    .line 247
    .line 248
    invoke-direct {v11}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v10, v11}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v10, v13}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 255
    .line 256
    .line 257
    new-instance v11, Ls9/p$b;

    .line 258
    .line 259
    invoke-direct {v11, p0, v8}, Ls9/p$b;-><init>(Ls9/p;I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p0, v10, v11}, Lr9/b;->a(Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    add-int/2addr v8, v3

    .line 272
    goto/16 :goto_0

    .line 273
    .line 274
    :cond_4
    return-object v4
.end method
