.class public final Lׅ/b10;
.super Landroid/graphics/drawable/Drawable;
.source "_"


# instance fields
.field public final A:Landroid/graphics/Path;

.field public final B:Landroid/graphics/Paint;

.field public X:F

.field public final x:F

.field public y:F

.field public final А:Landroid/graphics/Paint;

.field public final В:Landroid/graphics/Paint;

.field public final К:I

.field public Х:F

.field public у:F

.field public х:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Paint;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/b10;->В:Landroid/graphics/Paint;

    .line 10
    .line 11
    new-instance v1, Landroid/graphics/Paint;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lׅ/b10;->А:Landroid/graphics/Paint;

    .line 17
    .line 18
    iput p4, p0, Lׅ/b10;->К:I

    .line 19
    .line 20
    const/4 p4, 0x1

    .line 21
    invoke-virtual {v0, p4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 22
    .line 23
    .line 24
    sget-object p4, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 25
    .line 26
    invoke-virtual {v0, p4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 27
    .line 28
    .line 29
    new-instance p4, Landroid/graphics/Paint;

    .line 30
    .line 31
    invoke-direct {p4, v0}, Landroid/graphics/Paint;-><init>(Landroid/graphics/Paint;)V

    .line 32
    .line 33
    .line 34
    iput-object p4, p0, Lׅ/b10;->B:Landroid/graphics/Paint;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 38
    .line 39
    .line 40
    new-instance v3, Landroid/graphics/Path;

    .line 41
    .line 42
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v3, p0, Lׅ/b10;->A:Landroid/graphics/Path;

    .line 46
    .line 47
    sget-object v3, Lׅ/wa1;->i:[I

    .line 48
    .line 49
    invoke-virtual {p1, p2, v3, p3, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    const/4 p3, 0x4

    .line 54
    const/4 v3, -0x1

    .line 55
    invoke-virtual {p2, p3, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    invoke-virtual {p4, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 60
    .line 61
    .line 62
    const/4 p3, 0x5

    .line 63
    invoke-virtual {p2, p3, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    invoke-virtual {v0, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 68
    .line 69
    .line 70
    const/16 p3, 0x9

    .line 71
    .line 72
    const/4 v3, 0x3

    .line 73
    invoke-virtual {p2, p3, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 74
    .line 75
    .line 76
    move-result p3

    .line 77
    int-to-float p3, p3

    .line 78
    invoke-virtual {v0, p3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p4, p3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 82
    .line 83
    .line 84
    const/4 p3, 0x6

    .line 85
    invoke-virtual {p2, p3, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    invoke-virtual {v1, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 90
    .line 91
    .line 92
    const/4 p3, 0x7

    .line 93
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p3

    .line 97
    invoke-static {p3}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 98
    .line 99
    .line 100
    move-result p4

    .line 101
    if-nez p4, :cond_1

    .line 102
    .line 103
    const-string p4, ","

    .line 104
    .line 105
    invoke-virtual {p3, p4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p3

    .line 109
    array-length p4, p3

    .line 110
    new-array p4, p4, [F

    .line 111
    .line 112
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 121
    .line 122
    const/4 v0, 0x0

    .line 123
    const/4 v1, 0x0

    .line 124
    :goto_0
    array-length v3, p3

    .line 125
    if-ge v1, v3, :cond_0

    .line 126
    .line 127
    :try_start_0
    aget-object v3, p3, v1

    .line 128
    .line 129
    invoke-static {v3}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    mul-float v3, v3, p1

    .line 134
    .line 135
    aput v3, p4, v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 136
    .line 137
    add-float/2addr v0, v3

    .line 138
    goto :goto_1

    .line 139
    :catch_0
    move-exception v3

    .line 140
    const-string v4, "EqBgDrawable"

    .line 141
    .line 142
    const-string v5, ""

    .line 143
    .line 144
    invoke-static {v4, v5, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 145
    .line 146
    .line 147
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_0
    const/16 p1, 0x8

    .line 151
    .line 152
    invoke-virtual {p2, p1, v2}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    int-to-float p1, p1

    .line 157
    new-instance p3, Landroid/graphics/DashPathEffect;

    .line 158
    .line 159
    invoke-direct {p3, p4, p1}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 160
    .line 161
    .line 162
    iget-object p1, p0, Lׅ/b10;->В:Landroid/graphics/Paint;

    .line 163
    .line 164
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 165
    .line 166
    .line 167
    iget-object p1, p0, Lׅ/b10;->B:Landroid/graphics/Paint;

    .line 168
    .line 169
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 170
    .line 171
    .line 172
    iput v0, p0, Lׅ/b10;->x:F

    .line 173
    .line 174
    :cond_1
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 175
    .line 176
    .line 177
    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/b10;->А:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    ushr-int/lit8 v1, v1, 0x18

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lׅ/b10;->К:I

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    iget-object v2, p0, Lׅ/b10;->В:Landroid/graphics/Paint;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    iget-object v4, p0, Lׅ/b10;->B:Landroid/graphics/Paint;

    .line 28
    .line 29
    iget-object v5, p0, Lׅ/b10;->A:Landroid/graphics/Path;

    .line 30
    .line 31
    if-ne v0, v1, :cond_1

    .line 32
    .line 33
    iget v0, p0, Lׅ/b10;->y:F

    .line 34
    .line 35
    iget v1, p0, Lׅ/b10;->х:F

    .line 36
    .line 37
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v5, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 41
    .line 42
    .line 43
    iget v0, p0, Lׅ/b10;->х:F

    .line 44
    .line 45
    neg-float v0, v0

    .line 46
    iget v1, p0, Lׅ/b10;->Х:F

    .line 47
    .line 48
    add-float/2addr v0, v1

    .line 49
    invoke-virtual {p1, v3, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v5, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 53
    .line 54
    .line 55
    iget v0, p0, Lׅ/b10;->Х:F

    .line 56
    .line 57
    neg-float v0, v0

    .line 58
    iget v1, p0, Lׅ/b10;->X:F

    .line 59
    .line 60
    add-float/2addr v0, v1

    .line 61
    invoke-virtual {p1, v3, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v5, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    iget v0, p0, Lׅ/b10;->х:F

    .line 69
    .line 70
    iget v1, p0, Lׅ/b10;->у:F

    .line 71
    .line 72
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v5, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 76
    .line 77
    .line 78
    iget v0, p0, Lׅ/b10;->х:F

    .line 79
    .line 80
    neg-float v0, v0

    .line 81
    iget v1, p0, Lׅ/b10;->Х:F

    .line 82
    .line 83
    add-float/2addr v0, v1

    .line 84
    invoke-virtual {p1, v0, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v5, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 88
    .line 89
    .line 90
    iget v0, p0, Lׅ/b10;->Х:F

    .line 91
    .line 92
    neg-float v0, v0

    .line 93
    iget v1, p0, Lׅ/b10;->X:F

    .line 94
    .line 95
    add-float/2addr v0, v1

    .line 96
    invoke-virtual {p1, v0, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v5, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 100
    .line 101
    .line 102
    :goto_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public final getOpacity()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/b10;->A:Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lׅ/b10;->К:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    const/high16 v4, 0x40000000    # 2.0f

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget v1, p1, Landroid/graphics/Rect;->left:I

    .line 15
    .line 16
    int-to-float v2, v1

    .line 17
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 18
    .line 19
    sub-int/2addr p1, v1

    .line 20
    int-to-float p1, p1

    .line 21
    iget v1, p0, Lׅ/b10;->x:F

    .line 22
    .line 23
    sub-float/2addr p1, v1

    .line 24
    div-float/2addr p1, v4

    .line 25
    add-float/2addr p1, v2

    .line 26
    iput p1, p0, Lׅ/b10;->y:F

    .line 27
    .line 28
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 33
    .line 34
    int-to-float v2, v1

    .line 35
    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    .line 36
    .line 37
    sub-int/2addr p1, v1

    .line 38
    int-to-float p1, p1

    .line 39
    iget v1, p0, Lׅ/b10;->x:F

    .line 40
    .line 41
    sub-float/2addr p1, v1

    .line 42
    div-float/2addr p1, v4

    .line 43
    add-float/2addr p1, v2

    .line 44
    iput p1, p0, Lׅ/b10;->у:F

    .line 45
    .line 46
    invoke-virtual {v0, v3, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final setAlpha(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    return-void
.end method
