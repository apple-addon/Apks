.class public final LL4/k;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public A:F

.field public B:F

.field public C:F

.field public D:F

.field public E:F

.field public F:F

.field public G:I

.field public H:I

.field public I:I

.field public J:I

.field public K:Landroid/text/StaticLayout;

.field public L:Landroid/text/StaticLayout;

.field public M:I

.field public N:I

.field public O:I

.field public P:Landroid/graphics/Rect;

.field public final Q:Landroid/graphics/RectF;

.field public final a:F

.field public final b:F

.field public final c:F

.field public final d:F

.field public final e:F

.field public final f:Landroid/text/TextPaint;

.field public final g:Landroid/graphics/Paint;

.field public final h:Landroid/graphics/Paint;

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

.field public t:I

.field public u:I

.field public v:I

.field public w:I

.field public x:I

.field public y:F

.field public z:F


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
    iput-object v0, p0, LL4/k;->Q:Landroid/graphics/RectF;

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
    iput v1, p0, LL4/k;->e:F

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
    iput v1, p0, LL4/k;->d:F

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
    iput p1, p0, LL4/k;->a:F

    .line 69
    .line 70
    iput p1, p0, LL4/k;->b:F

    .line 71
    .line 72
    iput p1, p0, LL4/k;->c:F

    .line 73
    .line 74
    new-instance p1, Landroid/text/TextPaint;

    .line 75
    .line 76
    invoke-direct {p1}, Landroid/text/TextPaint;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, LL4/k;->f:Landroid/text/TextPaint;

    .line 80
    .line 81
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setSubpixelText(Z)V

    .line 85
    .line 86
    .line 87
    new-instance p1, Landroid/graphics/Paint;

    .line 88
    .line 89
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object p1, p0, LL4/k;->g:Landroid/graphics/Paint;

    .line 93
    .line 94
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 95
    .line 96
    .line 97
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 98
    .line 99
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 100
    .line 101
    .line 102
    new-instance p1, Landroid/graphics/Paint;

    .line 103
    .line 104
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 105
    .line 106
    .line 107
    iput-object p1, p0, LL4/k;->h:Landroid/graphics/Paint;

    .line 108
    .line 109
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 113
    .line 114
    .line 115
    new-instance p1, Landroid/graphics/Paint;

    .line 116
    .line 117
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 118
    .line 119
    .line 120
    iput-object p1, p0, LL4/k;->i:Landroid/graphics/Paint;

    .line 121
    .line 122
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 126
    .line 127
    .line 128
    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Canvas;Z)V
    .locals 9

    .line 1
    if-eqz p2, :cond_b

    .line 2
    .line 3
    iget-object p2, p0, LL4/k;->K:Landroid/text/StaticLayout;

    .line 4
    .line 5
    iget-object v0, p0, LL4/k;->L:Landroid/text/StaticLayout;

    .line 6
    .line 7
    if-eqz p2, :cond_a

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget v2, p0, LL4/k;->M:I

    .line 18
    .line 19
    int-to-float v2, v2

    .line 20
    iget v3, p0, LL4/k;->N:I

    .line 21
    .line 22
    int-to-float v3, v3

    .line 23
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 24
    .line 25
    .line 26
    iget v2, p0, LL4/k;->v:I

    .line 27
    .line 28
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-lez v2, :cond_1

    .line 33
    .line 34
    iget-object v8, p0, LL4/k;->g:Landroid/graphics/Paint;

    .line 35
    .line 36
    iget v2, p0, LL4/k;->v:I

    .line 37
    .line 38
    invoke-virtual {v8, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 39
    .line 40
    .line 41
    iget v2, p0, LL4/k;->O:I

    .line 42
    .line 43
    neg-int v2, v2

    .line 44
    int-to-float v4, v2

    .line 45
    invoke-virtual {p2}, Landroid/text/Layout;->getWidth()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    iget v3, p0, LL4/k;->O:I

    .line 50
    .line 51
    add-int/2addr v2, v3

    .line 52
    int-to-float v6, v2

    .line 53
    invoke-virtual {p2}, Landroid/text/Layout;->getHeight()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    int-to-float v7, v2

    .line 58
    const/4 v5, 0x0

    .line 59
    move-object v3, p1

    .line 60
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    move-object v3, p1

    .line 65
    :goto_0
    iget p1, p0, LL4/k;->u:I

    .line 66
    .line 67
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-lez p1, :cond_2

    .line 72
    .line 73
    iget-object p1, p0, LL4/k;->h:Landroid/graphics/Paint;

    .line 74
    .line 75
    iget v2, p0, LL4/k;->u:I

    .line 76
    .line 77
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 78
    .line 79
    .line 80
    iget-object v2, p0, LL4/k;->Q:Landroid/graphics/RectF;

    .line 81
    .line 82
    iget v4, p0, LL4/k;->F:F

    .line 83
    .line 84
    invoke-virtual {v3, v2, v4, v4, p1}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 85
    .line 86
    .line 87
    :cond_2
    iget p1, p0, LL4/k;->x:I

    .line 88
    .line 89
    iget-object v2, p0, LL4/k;->f:Landroid/text/TextPaint;

    .line 90
    .line 91
    const/4 v4, 0x0

    .line 92
    const/4 v5, 0x1

    .line 93
    if-ne p1, v5, :cond_3

    .line 94
    .line 95
    sget-object p1, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 96
    .line 97
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 98
    .line 99
    .line 100
    iget p1, p0, LL4/k;->a:F

    .line 101
    .line 102
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 103
    .line 104
    .line 105
    iget p1, p0, LL4/k;->w:I

    .line 106
    .line 107
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 108
    .line 109
    .line 110
    sget-object p1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 111
    .line 112
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v3}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_3
    const/4 v6, 0x2

    .line 120
    iget v7, p0, LL4/k;->b:F

    .line 121
    .line 122
    if-ne p1, v6, :cond_4

    .line 123
    .line 124
    iget p1, p0, LL4/k;->c:F

    .line 125
    .line 126
    iget v0, p0, LL4/k;->w:I

    .line 127
    .line 128
    invoke-virtual {v2, v7, p1, p1, v0}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_4
    const/4 v6, 0x3

    .line 133
    if-eq p1, v6, :cond_5

    .line 134
    .line 135
    const/4 v8, 0x4

    .line 136
    if-ne p1, v8, :cond_9

    .line 137
    .line 138
    :cond_5
    if-ne p1, v6, :cond_6

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_6
    move v5, v4

    .line 142
    :goto_1
    const/4 p1, -0x1

    .line 143
    if-eqz v5, :cond_7

    .line 144
    .line 145
    move v6, p1

    .line 146
    goto :goto_2

    .line 147
    :cond_7
    iget v6, p0, LL4/k;->w:I

    .line 148
    .line 149
    :goto_2
    if-eqz v5, :cond_8

    .line 150
    .line 151
    iget p1, p0, LL4/k;->w:I

    .line 152
    .line 153
    :cond_8
    const/high16 v5, 0x40000000    # 2.0f

    .line 154
    .line 155
    div-float v5, v7, v5

    .line 156
    .line 157
    iget v8, p0, LL4/k;->t:I

    .line 158
    .line 159
    invoke-virtual {v2, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 160
    .line 161
    .line 162
    sget-object v8, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 163
    .line 164
    invoke-virtual {v2, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 165
    .line 166
    .line 167
    neg-float v8, v5

    .line 168
    invoke-virtual {v2, v7, v8, v8, v6}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, v3}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, v7, v5, v5, p1}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 175
    .line 176
    .line 177
    :cond_9
    :goto_3
    iget p0, p0, LL4/k;->t:I

    .line 178
    .line 179
    invoke-virtual {v2, p0}, Landroid/graphics/Paint;->setColor(I)V

    .line 180
    .line 181
    .line 182
    sget-object p0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 183
    .line 184
    invoke-virtual {v2, p0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p2, v3}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 188
    .line 189
    .line 190
    const/4 p0, 0x0

    .line 191
    invoke-virtual {v2, p0, p0, p0, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v3, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 195
    .line 196
    .line 197
    :cond_a
    :goto_4
    return-void

    .line 198
    :cond_b
    move-object v3, p1

    .line 199
    iget-object p1, p0, LL4/k;->P:Landroid/graphics/Rect;

    .line 200
    .line 201
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    .line 203
    .line 204
    iget-object p1, p0, LL4/k;->l:Landroid/graphics/Bitmap;

    .line 205
    .line 206
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    iget-object p1, p0, LL4/k;->l:Landroid/graphics/Bitmap;

    .line 210
    .line 211
    iget-object p2, p0, LL4/k;->P:Landroid/graphics/Rect;

    .line 212
    .line 213
    iget-object p0, p0, LL4/k;->i:Landroid/graphics/Paint;

    .line 214
    .line 215
    const/4 v0, 0x0

    .line 216
    invoke-virtual {v3, p1, v0, p2, p0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 217
    .line 218
    .line 219
    return-void
.end method
