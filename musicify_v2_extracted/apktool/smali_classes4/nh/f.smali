.class public final Lnh/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lnh/a;


# instance fields
.field public final H:Lnh/e;

.field public final a:[I

.field public final b:[I

.field public final c:Leightbitlab/com/blurview/BlurView;

.field public final d:Leightbitlab/com/blurview/BlurTarget;

.field public final e:Landroid/graphics/RenderNode;

.field public final f:F

.field public final g:Z

.field public h:Landroid/graphics/drawable/Drawable;

.field public final j:I

.field public k:F

.field public final l:Z

.field public x:Landroid/graphics/Bitmap;

.field public y:Lnh/g;


# direct methods
.method public constructor <init>(Leightbitlab/com/blurview/BlurView;Leightbitlab/com/blurview/BlurTarget;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v1, v0, [I

    .line 6
    .line 7
    iput-object v1, p0, Lnh/f;->a:[I

    .line 8
    .line 9
    new-array v0, v0, [I

    .line 10
    .line 11
    iput-object v0, p0, Lnh/f;->b:[I

    .line 12
    .line 13
    new-instance v0, Landroid/graphics/RenderNode;

    .line 14
    .line 15
    const-string v1, "BlurView node"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Landroid/graphics/RenderNode;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lnh/f;->e:Landroid/graphics/RenderNode;

    .line 21
    .line 22
    const/high16 v0, 0x3f800000    # 1.0f

    .line 23
    .line 24
    iput v0, p0, Lnh/f;->k:F

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lnh/f;->l:Z

    .line 28
    .line 29
    new-instance v1, Lnh/e;

    .line 30
    .line 31
    invoke-direct {v1, p0}, Lnh/e;-><init>(Lnh/f;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lnh/f;->H:Lnh/e;

    .line 35
    .line 36
    iput-object p1, p0, Lnh/f;->c:Leightbitlab/com/blurview/BlurView;

    .line 37
    .line 38
    iput p3, p0, Lnh/f;->j:I

    .line 39
    .line 40
    iput-object p2, p0, Lnh/f;->d:Leightbitlab/com/blurview/BlurTarget;

    .line 41
    .line 42
    const/high16 p2, 0x40800000    # 4.0f

    .line 43
    .line 44
    iput p2, p0, Lnh/f;->f:F

    .line 45
    .line 46
    iput-boolean v0, p0, Lnh/f;->g:Z

    .line 47
    .line 48
    const/4 p0, 0x0

    .line 49
    invoke-virtual {p1, p0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget v0, p0, Lnh/f;->k:F

    .line 2
    .line 3
    iget v1, p0, Lnh/f;->f:F

    .line 4
    .line 5
    mul-float/2addr v0, v1

    .line 6
    sget-object v1, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 7
    .line 8
    invoke-static {v0, v0}, LJ3/S;->a(FF)Landroid/graphics/RenderEffect;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object p0, p0, Lnh/f;->e:Landroid/graphics/RenderNode;

    .line 13
    .line 14
    invoke-static {p0, v0}, LY0/l;->a(Landroid/graphics/RenderNode;Landroid/graphics/RenderEffect;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final b(Z)Lnh/a;
    .locals 3

    .line 1
    iget-object v0, p0, Lnh/f;->c:Leightbitlab/com/blurview/BlurView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lnh/f;->H:Lnh/e;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, v2}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object p0
.end method

.method public final c()Lnh/a;
    .locals 1

    .line 1
    const/high16 v0, 0x41800000    # 16.0f

    .line 2
    .line 3
    iput v0, p0, Lnh/f;->k:F

    .line 4
    .line 5
    invoke-virtual {p0}, Lnh/f;->a()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final d(Landroid/graphics/drawable/Drawable;)Lnh/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lnh/f;->h:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final destroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lnh/f;->e:Landroid/graphics/RenderNode;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/RenderNode;->discardDisplayList()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lnh/f;->y:Lnh/g;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v1, v0, Lnh/g;->c:Landroid/renderscript/ScriptIntrinsicBlur;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/renderscript/BaseObj;->destroy()V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Lnh/g;->b:Landroid/renderscript/RenderScript;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/renderscript/RenderScript;->destroy()V

    .line 18
    .line 19
    .line 20
    iget-object v0, v0, Lnh/g;->d:Landroid/renderscript/Allocation;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/renderscript/Allocation;->destroy()V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Lnh/f;->y:Lnh/g;

    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final e()V
    .locals 0

    .line 1
    return-void
.end method

.method public final f(Landroid/graphics/Canvas;)Z
    .locals 14

    .line 1
    iget-boolean v0, p0, Lnh/f;->l:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto/16 :goto_1

    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lnh/f;->a:[I

    .line 9
    .line 10
    iget-object v2, p0, Lnh/f;->d:Leightbitlab/com/blurview/BlurTarget;

    .line 11
    .line 12
    invoke-virtual {v2, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lnh/f;->b:[I

    .line 16
    .line 17
    iget-object v4, p0, Lnh/f;->c:Leightbitlab/com/blurview/BlurView;

    .line 18
    .line 19
    invoke-virtual {v4, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    iget v6, p0, Lnh/f;->j:I

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    iget-boolean v8, p0, Lnh/f;->g:Z

    .line 30
    .line 31
    const/4 v9, 0x0

    .line 32
    if-eqz v5, :cond_4

    .line 33
    .line 34
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iget-object v5, p0, Lnh/f;->e:Landroid/graphics/RenderNode;

    .line 43
    .line 44
    invoke-virtual {v5, v7, v7, v0, v3}, Landroid/graphics/RenderNode;->setPosition(IIII)Z

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lnh/f;->g()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5}, Landroid/graphics/RenderNode;->beginRecording()Landroid/graphics/RecordingCanvas;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v3, p0, Lnh/f;->h:Landroid/graphics/drawable/Drawable;

    .line 55
    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    invoke-virtual {v3, v0}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object v2, v2, Leightbitlab/com/blurview/BlurTarget;->a:Landroid/graphics/RenderNode;

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Landroid/graphics/RecordingCanvas;->drawRenderNode(Landroid/graphics/RenderNode;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Lnh/f;->a()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v5}, Landroid/graphics/RenderNode;->endRecording()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    int-to-float p0, p0

    .line 80
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    int-to-float v0, v0

    .line 85
    invoke-virtual {p1, v9, v9, p0, v0}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v5}, Landroid/graphics/Canvas;->drawRenderNode(Landroid/graphics/RenderNode;)V

    .line 89
    .line 90
    .line 91
    if-eqz v8, :cond_2

    .line 92
    .line 93
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    invoke-static {p1, p0, v0, v2}, Lnh/c;->a(Landroid/graphics/Canvas;Landroid/content/Context;II)V

    .line 106
    .line 107
    .line 108
    :cond_2
    if-eqz v6, :cond_3

    .line 109
    .line 110
    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 111
    .line 112
    .line 113
    :cond_3
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 114
    .line 115
    .line 116
    return v1

    .line 117
    :cond_4
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    int-to-float v5, v5

    .line 126
    iget v11, p0, Lnh/f;->f:F

    .line 127
    .line 128
    div-float v11, v5, v11

    .line 129
    .line 130
    float-to-double v11, v11

    .line 131
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 132
    .line 133
    .line 134
    move-result-wide v11

    .line 135
    double-to-int v11, v11

    .line 136
    rem-int/lit8 v12, v11, 0x40

    .line 137
    .line 138
    if-nez v12, :cond_5

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_5
    sub-int/2addr v11, v12

    .line 142
    add-int/lit8 v11, v11, 0x40

    .line 143
    .line 144
    :goto_0
    int-to-float v12, v11

    .line 145
    div-float/2addr v5, v12

    .line 146
    int-to-float v10, v10

    .line 147
    div-float v12, v10, v5

    .line 148
    .line 149
    float-to-double v12, v12

    .line 150
    invoke-static {v12, v13}, Ljava/lang/Math;->ceil(D)D

    .line 151
    .line 152
    .line 153
    move-result-wide v12

    .line 154
    double-to-int v12, v12

    .line 155
    iget-object v13, p0, Lnh/f;->x:Landroid/graphics/Bitmap;

    .line 156
    .line 157
    if-eqz v13, :cond_6

    .line 158
    .line 159
    invoke-virtual {v13}, Landroid/graphics/Bitmap;->getWidth()I

    .line 160
    .line 161
    .line 162
    move-result v13

    .line 163
    if-ne v13, v11, :cond_6

    .line 164
    .line 165
    iget-object v13, p0, Lnh/f;->x:Landroid/graphics/Bitmap;

    .line 166
    .line 167
    invoke-virtual {v13}, Landroid/graphics/Bitmap;->getHeight()I

    .line 168
    .line 169
    .line 170
    move-result v13

    .line 171
    if-eq v13, v12, :cond_7

    .line 172
    .line 173
    :cond_6
    sget-object v13, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 174
    .line 175
    invoke-static {v11, v12, v13}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 176
    .line 177
    .line 178
    move-result-object v11

    .line 179
    iput-object v11, p0, Lnh/f;->x:Landroid/graphics/Bitmap;

    .line 180
    .line 181
    :cond_7
    new-instance v11, Landroid/graphics/Canvas;

    .line 182
    .line 183
    iget-object v13, p0, Lnh/f;->x:Landroid/graphics/Bitmap;

    .line 184
    .line 185
    invoke-direct {v11, v13}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v11}, Landroid/graphics/Canvas;->save()I

    .line 189
    .line 190
    .line 191
    int-to-float v12, v12

    .line 192
    div-float/2addr v10, v12

    .line 193
    aget v12, v3, v7

    .line 194
    .line 195
    aget v7, v0, v7

    .line 196
    .line 197
    sub-int/2addr v12, v7

    .line 198
    neg-int v7, v12

    .line 199
    int-to-float v7, v7

    .line 200
    div-float/2addr v7, v5

    .line 201
    aget v3, v3, v1

    .line 202
    .line 203
    aget v0, v0, v1

    .line 204
    .line 205
    sub-int/2addr v3, v0

    .line 206
    neg-int v0, v3

    .line 207
    int-to-float v0, v0

    .line 208
    div-float/2addr v0, v10

    .line 209
    invoke-virtual {v11, v7, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 210
    .line 211
    .line 212
    const/high16 v0, 0x3f800000    # 1.0f

    .line 213
    .line 214
    div-float v3, v0, v5

    .line 215
    .line 216
    div-float/2addr v0, v10

    .line 217
    invoke-virtual {v11, v3, v0}, Landroid/graphics/Canvas;->scale(FF)V

    .line 218
    .line 219
    .line 220
    iget-object v0, p0, Lnh/f;->h:Landroid/graphics/drawable/Drawable;

    .line 221
    .line 222
    if-eqz v0, :cond_8

    .line 223
    .line 224
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 225
    .line 226
    .line 227
    :cond_8
    :try_start_0
    invoke-virtual {v2, v11}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 228
    .line 229
    .line 230
    :catch_0
    invoke-virtual {v11}, Landroid/graphics/Canvas;->restore()V

    .line 231
    .line 232
    .line 233
    iget-object v0, p0, Lnh/f;->y:Lnh/g;

    .line 234
    .line 235
    if-nez v0, :cond_9

    .line 236
    .line 237
    new-instance v0, Lnh/g;

    .line 238
    .line 239
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-direct {v0, v2}, Lnh/g;-><init>(Landroid/content/Context;)V

    .line 244
    .line 245
    .line 246
    iput-object v0, p0, Lnh/f;->y:Lnh/g;

    .line 247
    .line 248
    :cond_9
    iget-object v0, p0, Lnh/f;->y:Lnh/g;

    .line 249
    .line 250
    iget-object v2, p0, Lnh/f;->x:Landroid/graphics/Bitmap;

    .line 251
    .line 252
    iget v3, p0, Lnh/f;->k:F

    .line 253
    .line 254
    invoke-virtual {v0, v2, v3}, Lnh/g;->a(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    .line 255
    .line 256
    .line 257
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 258
    .line 259
    .line 260
    invoke-virtual {p1, v5, v10}, Landroid/graphics/Canvas;->scale(FF)V

    .line 261
    .line 262
    .line 263
    iget-object v0, p0, Lnh/f;->y:Lnh/g;

    .line 264
    .line 265
    iget-object p0, p0, Lnh/f;->x:Landroid/graphics/Bitmap;

    .line 266
    .line 267
    iget-object v0, v0, Lnh/g;->a:Landroid/graphics/Paint;

    .line 268
    .line 269
    invoke-virtual {p1, p0, v9, v9, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 273
    .line 274
    .line 275
    if-eqz v8, :cond_a

    .line 276
    .line 277
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    invoke-static {p1, p0, v0, v2}, Lnh/c;->a(Landroid/graphics/Canvas;Landroid/content/Context;II)V

    .line 290
    .line 291
    .line 292
    :cond_a
    if-eqz v6, :cond_b

    .line 293
    .line 294
    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 295
    .line 296
    .line 297
    :cond_b
    :goto_1
    return v1
.end method

.method public final g()V
    .locals 6

    .line 1
    iget-object v0, p0, Lnh/f;->b:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v2, v0, v1

    .line 5
    .line 6
    iget-object v3, p0, Lnh/f;->a:[I

    .line 7
    .line 8
    aget v1, v3, v1

    .line 9
    .line 10
    sub-int/2addr v2, v1

    .line 11
    neg-int v1, v2

    .line 12
    int-to-float v1, v1

    .line 13
    const/4 v2, 0x1

    .line 14
    aget v0, v0, v2

    .line 15
    .line 16
    aget v2, v3, v2

    .line 17
    .line 18
    sub-int/2addr v0, v2

    .line 19
    neg-int v0, v0

    .line 20
    int-to-float v0, v0

    .line 21
    iget-object v2, p0, Lnh/f;->c:Leightbitlab/com/blurview/BlurView;

    .line 22
    .line 23
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    int-to-float v3, v3

    .line 28
    const/high16 v4, 0x40000000    # 2.0f

    .line 29
    .line 30
    div-float/2addr v3, v4

    .line 31
    sub-float/2addr v3, v1

    .line 32
    iget-object v5, p0, Lnh/f;->e:Landroid/graphics/RenderNode;

    .line 33
    .line 34
    invoke-virtual {v5, v3}, Landroid/graphics/RenderNode;->setPivotX(F)Z

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    int-to-float v2, v2

    .line 42
    div-float/2addr v2, v4

    .line 43
    sub-float/2addr v2, v0

    .line 44
    invoke-virtual {v5, v2}, Landroid/graphics/RenderNode;->setPivotY(F)Z

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, v1}, Landroid/graphics/RenderNode;->setTranslationX(F)Z

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, v0}, Landroid/graphics/RenderNode;->setTranslationY(F)Z

    .line 51
    .line 52
    .line 53
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 54
    .line 55
    const/16 v1, 0x1f

    .line 56
    .line 57
    if-ne v0, v1, :cond_0

    .line 58
    .line 59
    invoke-virtual {p0}, Lnh/f;->a()V

    .line 60
    .line 61
    .line 62
    :cond_0
    return-void
.end method
