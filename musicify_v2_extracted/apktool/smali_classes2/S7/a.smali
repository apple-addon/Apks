.class public final LS7/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public A:F

.field public B:F

.field public C:I

.field public D:I

.field public E:I

.field public F:I

.field public G:Landroid/text/StaticLayout;

.field public H:I

.field public I:I

.field public J:I

.field public K:Landroid/graphics/Rect;

.field public final a:Landroid/graphics/RectF;

.field public final b:F

.field public final c:F

.field public final d:F

.field public final e:F

.field public final f:F

.field public final g:F

.field public final h:Landroid/text/TextPaint;

.field public final i:Landroid/graphics/Paint;

.field public j:Ljava/lang/CharSequence;

.field public k:Landroid/text/Layout$Alignment;

.field public l:Landroid/graphics/Bitmap;

.field public m:F

.field public n:I

.field public o:I

.field public p:F

.field public q:I

.field public r:F

.field public s:F

.field public t:Z

.field public u:Z

.field public v:I

.field public w:I

.field public x:I

.field public y:I

.field public z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/RectF;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LS7/a;->a:Landroid/graphics/RectF;

    .line 10
    .line 11
    const v0, 0x1010217

    .line 12
    .line 13
    .line 14
    const v1, 0x1010218

    .line 15
    .line 16
    .line 17
    filled-new-array {v0, v1}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {p1, v1, v0, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, v2, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    int-to-float v1, v1

    .line 32
    iput v1, p0, LS7/a;->g:F

    .line 33
    .line 34
    const/high16 v1, 0x3f800000    # 1.0f

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    invoke-virtual {v0, v2, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iput v1, p0, LS7/a;->f:F

    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget p1, p1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 55
    .line 56
    int-to-float p1, p1

    .line 57
    const/high16 v0, 0x40000000    # 2.0f

    .line 58
    .line 59
    mul-float/2addr p1, v0

    .line 60
    const/high16 v0, 0x43200000    # 160.0f

    .line 61
    .line 62
    div-float/2addr p1, v0

    .line 63
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    int-to-float p1, p1

    .line 68
    iput p1, p0, LS7/a;->b:F

    .line 69
    .line 70
    iput p1, p0, LS7/a;->c:F

    .line 71
    .line 72
    iput p1, p0, LS7/a;->d:F

    .line 73
    .line 74
    iput p1, p0, LS7/a;->e:F

    .line 75
    .line 76
    new-instance p1, Landroid/text/TextPaint;

    .line 77
    .line 78
    invoke-direct {p1}, Landroid/text/TextPaint;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, LS7/a;->h:Landroid/text/TextPaint;

    .line 82
    .line 83
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setSubpixelText(Z)V

    .line 87
    .line 88
    .line 89
    new-instance p1, Landroid/graphics/Paint;

    .line 90
    .line 91
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object p1, p0, LS7/a;->i:Landroid/graphics/Paint;

    .line 95
    .line 96
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 97
    .line 98
    .line 99
    sget-object p0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 100
    .line 101
    invoke-virtual {p1, p0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Canvas;Z)V
    .locals 9

    .line 1
    if-eqz p2, :cond_a

    .line 2
    .line 3
    iget-object p2, p0, LS7/a;->G:Landroid/text/StaticLayout;

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget v1, p0, LS7/a;->H:I

    .line 13
    .line 14
    int-to-float v1, v1

    .line 15
    iget v2, p0, LS7/a;->I:I

    .line 16
    .line 17
    int-to-float v2, v2

    .line 18
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 19
    .line 20
    .line 21
    iget v1, p0, LS7/a;->x:I

    .line 22
    .line 23
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    iget-object v7, p0, LS7/a;->i:Landroid/graphics/Paint;

    .line 28
    .line 29
    if-lez v1, :cond_1

    .line 30
    .line 31
    iget v1, p0, LS7/a;->x:I

    .line 32
    .line 33
    invoke-virtual {v7, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 34
    .line 35
    .line 36
    iget v1, p0, LS7/a;->J:I

    .line 37
    .line 38
    neg-int v1, v1

    .line 39
    int-to-float v3, v1

    .line 40
    invoke-virtual {p2}, Landroid/text/Layout;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget v2, p0, LS7/a;->J:I

    .line 45
    .line 46
    add-int/2addr v1, v2

    .line 47
    int-to-float v5, v1

    .line 48
    invoke-virtual {p2}, Landroid/text/Layout;->getHeight()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    int-to-float v6, v1

    .line 53
    const/4 v4, 0x0

    .line 54
    move-object v2, p1

    .line 55
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    move-object v2, p1

    .line 60
    :goto_0
    iget p1, p0, LS7/a;->w:I

    .line 61
    .line 62
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    const/4 v1, 0x0

    .line 67
    if-lez p1, :cond_2

    .line 68
    .line 69
    iget p1, p0, LS7/a;->w:I

    .line 70
    .line 71
    invoke-virtual {v7, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, v1}, Landroid/text/StaticLayout;->getLineTop(I)I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    int-to-float p1, p1

    .line 79
    invoke-virtual {p2}, Landroid/text/StaticLayout;->getLineCount()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    move v4, v1

    .line 84
    :goto_1
    if-ge v4, v3, :cond_2

    .line 85
    .line 86
    iget-object v5, p0, LS7/a;->a:Landroid/graphics/RectF;

    .line 87
    .line 88
    invoke-virtual {p2, v4}, Landroid/text/Layout;->getLineLeft(I)F

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    iget v8, p0, LS7/a;->J:I

    .line 93
    .line 94
    int-to-float v8, v8

    .line 95
    sub-float/2addr v6, v8

    .line 96
    iput v6, v5, Landroid/graphics/RectF;->left:F

    .line 97
    .line 98
    invoke-virtual {p2, v4}, Landroid/text/Layout;->getLineRight(I)F

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    iget v8, p0, LS7/a;->J:I

    .line 103
    .line 104
    int-to-float v8, v8

    .line 105
    add-float/2addr v6, v8

    .line 106
    iput v6, v5, Landroid/graphics/RectF;->right:F

    .line 107
    .line 108
    iput p1, v5, Landroid/graphics/RectF;->top:F

    .line 109
    .line 110
    invoke-virtual {p2, v4}, Landroid/text/Layout;->getLineBottom(I)I

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    int-to-float p1, p1

    .line 115
    iput p1, v5, Landroid/graphics/RectF;->bottom:F

    .line 116
    .line 117
    iget v6, p0, LS7/a;->b:F

    .line 118
    .line 119
    invoke-virtual {v2, v5, v6, v6, v7}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 120
    .line 121
    .line 122
    add-int/lit8 v4, v4, 0x1

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_2
    iget p1, p0, LS7/a;->z:I

    .line 126
    .line 127
    iget-object v3, p0, LS7/a;->h:Landroid/text/TextPaint;

    .line 128
    .line 129
    const/4 v4, 0x1

    .line 130
    if-ne p1, v4, :cond_3

    .line 131
    .line 132
    sget-object p1, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 133
    .line 134
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 135
    .line 136
    .line 137
    iget p1, p0, LS7/a;->c:F

    .line 138
    .line 139
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 140
    .line 141
    .line 142
    iget p1, p0, LS7/a;->y:I

    .line 143
    .line 144
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 145
    .line 146
    .line 147
    sget-object p1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 148
    .line 149
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p2, v2}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_3
    const/4 v5, 0x2

    .line 157
    iget v6, p0, LS7/a;->d:F

    .line 158
    .line 159
    if-ne p1, v5, :cond_4

    .line 160
    .line 161
    iget p1, p0, LS7/a;->e:F

    .line 162
    .line 163
    iget v4, p0, LS7/a;->y:I

    .line 164
    .line 165
    invoke-virtual {v3, v6, p1, p1, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 166
    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_4
    const/4 v5, 0x3

    .line 170
    if-eq p1, v5, :cond_5

    .line 171
    .line 172
    const/4 v7, 0x4

    .line 173
    if-ne p1, v7, :cond_9

    .line 174
    .line 175
    :cond_5
    if-ne p1, v5, :cond_6

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_6
    move v4, v1

    .line 179
    :goto_2
    const/4 p1, -0x1

    .line 180
    if-eqz v4, :cond_7

    .line 181
    .line 182
    move v5, p1

    .line 183
    goto :goto_3

    .line 184
    :cond_7
    iget v5, p0, LS7/a;->y:I

    .line 185
    .line 186
    :goto_3
    if-eqz v4, :cond_8

    .line 187
    .line 188
    iget p1, p0, LS7/a;->y:I

    .line 189
    .line 190
    :cond_8
    const/high16 v4, 0x40000000    # 2.0f

    .line 191
    .line 192
    div-float v4, v6, v4

    .line 193
    .line 194
    iget v7, p0, LS7/a;->v:I

    .line 195
    .line 196
    invoke-virtual {v3, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 197
    .line 198
    .line 199
    sget-object v7, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 200
    .line 201
    invoke-virtual {v3, v7}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 202
    .line 203
    .line 204
    neg-float v7, v4

    .line 205
    invoke-virtual {v3, v6, v7, v7, v5}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, v2}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v3, v6, v4, v4, p1}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 212
    .line 213
    .line 214
    :cond_9
    :goto_4
    iget p0, p0, LS7/a;->v:I

    .line 215
    .line 216
    invoke-virtual {v3, p0}, Landroid/graphics/Paint;->setColor(I)V

    .line 217
    .line 218
    .line 219
    sget-object p0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 220
    .line 221
    invoke-virtual {v3, p0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p2, v2}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 225
    .line 226
    .line 227
    const/4 p0, 0x0

    .line 228
    invoke-virtual {v3, p0, p0, p0, v1}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v2, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_a
    move-object v2, p1

    .line 236
    iget-object p1, p0, LS7/a;->l:Landroid/graphics/Bitmap;

    .line 237
    .line 238
    const/4 p2, 0x0

    .line 239
    iget-object p0, p0, LS7/a;->K:Landroid/graphics/Rect;

    .line 240
    .line 241
    invoke-virtual {v2, p1, p2, p0, p2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 242
    .line 243
    .line 244
    return-void
.end method
