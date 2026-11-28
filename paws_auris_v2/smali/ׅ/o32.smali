.class public abstract Lׅ/o32;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Z

.field public static final А:Z

.field public static final В:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sput-boolean v1, Lׅ/o32;->В:Z

    .line 5
    .line 6
    sput-boolean v1, Lׅ/o32;->B:Z

    .line 7
    .line 8
    const/16 v2, 0x1c

    .line 9
    .line 10
    if-lt v0, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    sput-boolean v1, Lׅ/o32;->А:Z

    .line 15
    .line 16
    return-void
.end method

.method public static В(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)Landroid/widget/ImageView;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Landroid/graphics/Matrix;

    .line 6
    .line 7
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getScrollX()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    neg-int v3, v3

    .line 15
    int-to-float v3, v3

    .line 16
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getScrollY()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    neg-int v4, v4

    .line 21
    int-to-float v4, v4

    .line 22
    invoke-virtual {v2, v3, v4}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 23
    .line 24
    .line 25
    sget-object v3, Lׅ/h82;->В:Lׅ/j82;

    .line 26
    .line 27
    invoke-virtual {v3, v1, v2}, Lׅ/j82;->d(Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, v0, v2}, Lׅ/j82;->e(Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Landroid/graphics/RectF;

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    int-to-float v4, v4

    .line 40
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    int-to-float v5, v5

    .line 45
    const/4 v6, 0x0

    .line 46
    invoke-direct {v3, v6, v6, v4, v5}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v3}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 50
    .line 51
    .line 52
    iget v4, v3, Landroid/graphics/RectF;->left:F

    .line 53
    .line 54
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    iget v5, v3, Landroid/graphics/RectF;->top:F

    .line 59
    .line 60
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    iget v6, v3, Landroid/graphics/RectF;->right:F

    .line 65
    .line 66
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    iget v7, v3, Landroid/graphics/RectF;->bottom:F

    .line 71
    .line 72
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    new-instance v8, Landroid/widget/ImageView;

    .line 77
    .line 78
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    invoke-direct {v8, v9}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 83
    .line 84
    .line 85
    sget-object v9, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    .line 86
    .line 87
    invoke-virtual {v8, v9}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 88
    .line 89
    .line 90
    sget-boolean v9, Lׅ/o32;->В:Z

    .line 91
    .line 92
    const/4 v10, 0x0

    .line 93
    if-eqz v9, :cond_1

    .line 94
    .line 95
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    xor-int/lit8 v9, v9, 0x1

    .line 100
    .line 101
    if-nez v0, :cond_0

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 105
    .line 106
    .line 107
    move-result v11

    .line 108
    goto :goto_1

    .line 109
    :cond_1
    const/4 v9, 0x0

    .line 110
    :goto_0
    const/4 v11, 0x0

    .line 111
    :goto_1
    const/4 v12, 0x0

    .line 112
    sget-boolean v13, Lׅ/o32;->B:Z

    .line 113
    .line 114
    if-eqz v13, :cond_3

    .line 115
    .line 116
    if-eqz v9, :cond_3

    .line 117
    .line 118
    if-nez v11, :cond_2

    .line 119
    .line 120
    goto/16 :goto_4

    .line 121
    .line 122
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 123
    .line 124
    .line 125
    move-result-object v10

    .line 126
    check-cast v10, Landroid/view/ViewGroup;

    .line 127
    .line 128
    invoke-virtual {v10, v1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 129
    .line 130
    .line 131
    move-result v11

    .line 132
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 133
    .line 134
    .line 135
    move-result-object v14

    .line 136
    invoke-virtual {v14, v1}, Landroid/view/ViewGroupOverlay;->add(Landroid/view/View;)V

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_3
    move-object v10, v12

    .line 141
    const/4 v11, 0x0

    .line 142
    :goto_2
    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    .line 143
    .line 144
    .line 145
    move-result v14

    .line 146
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 147
    .line 148
    .line 149
    move-result v14

    .line 150
    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    .line 151
    .line 152
    .line 153
    move-result v15

    .line 154
    invoke-static {v15}, Ljava/lang/Math;->round(F)I

    .line 155
    .line 156
    .line 157
    move-result v15

    .line 158
    if-lez v14, :cond_5

    .line 159
    .line 160
    if-lez v15, :cond_5

    .line 161
    .line 162
    mul-int v12, v14, v15

    .line 163
    .line 164
    int-to-float v12, v12

    .line 165
    const/high16 v16, 0x49800000    # 1048576.0f

    .line 166
    .line 167
    div-float v12, v16, v12

    .line 168
    .line 169
    const/high16 v0, 0x3f800000    # 1.0f

    .line 170
    .line 171
    invoke-static {v0, v12}, Ljava/lang/Math;->min(FF)F

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    int-to-float v12, v14

    .line 176
    mul-float v12, v12, v0

    .line 177
    .line 178
    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    .line 179
    .line 180
    .line 181
    move-result v12

    .line 182
    int-to-float v14, v15

    .line 183
    mul-float v14, v14, v0

    .line 184
    .line 185
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 186
    .line 187
    .line 188
    move-result v14

    .line 189
    iget v15, v3, Landroid/graphics/RectF;->left:F

    .line 190
    .line 191
    neg-float v15, v15

    .line 192
    iget v3, v3, Landroid/graphics/RectF;->top:F

    .line 193
    .line 194
    neg-float v3, v3

    .line 195
    invoke-virtual {v2, v15, v3}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2, v0, v0}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 199
    .line 200
    .line 201
    sget-boolean v0, Lׅ/o32;->А:Z

    .line 202
    .line 203
    if-eqz v0, :cond_4

    .line 204
    .line 205
    new-instance v0, Landroid/graphics/Picture;

    .line 206
    .line 207
    invoke-direct {v0}, Landroid/graphics/Picture;-><init>()V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v12, v14}, Landroid/graphics/Picture;->beginRecording(II)Landroid/graphics/Canvas;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    invoke-virtual {v3, v2}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v1, v3}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0}, Landroid/graphics/Picture;->endRecording()V

    .line 221
    .line 222
    .line 223
    invoke-static {v0}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;

    .line 224
    .line 225
    .line 226
    move-result-object v12

    .line 227
    goto :goto_3

    .line 228
    :cond_4
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 229
    .line 230
    invoke-static {v12, v14, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 231
    .line 232
    .line 233
    move-result-object v12

    .line 234
    new-instance v0, Landroid/graphics/Canvas;

    .line 235
    .line 236
    invoke-direct {v0, v12}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v0, v2}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v1, v0}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 243
    .line 244
    .line 245
    :cond_5
    :goto_3
    if-eqz v13, :cond_6

    .line 246
    .line 247
    if-eqz v9, :cond_6

    .line 248
    .line 249
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-virtual {v0, v1}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v10, v1, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 257
    .line 258
    .line 259
    :cond_6
    :goto_4
    if-eqz v12, :cond_7

    .line 260
    .line 261
    invoke-virtual {v8, v12}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 262
    .line 263
    .line 264
    :cond_7
    sub-int v0, v6, v4

    .line 265
    .line 266
    const/high16 v1, 0x40000000    # 2.0f

    .line 267
    .line 268
    invoke-static {v0, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    sub-int v2, v7, v5

    .line 273
    .line 274
    invoke-static {v2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    invoke-virtual {v8, v0, v1}, Landroid/view/View;->measure(II)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v8, v4, v5, v6, v7}, Landroid/view/View;->layout(IIII)V

    .line 282
    .line 283
    .line 284
    return-object v8
.end method
