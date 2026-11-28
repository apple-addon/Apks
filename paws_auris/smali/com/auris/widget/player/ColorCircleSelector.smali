.class public Lcom/auris/widget/player/ColorCircleSelector;
.super Lcom/auris/widget/base/NonOverlappingView;
.source "_"


# instance fields
.field public final A:Landroid/content/res/TypedArray;

.field public final B:[I

.field public C:I

.field public final H:Landroid/graphics/Paint;

.field public K:F

.field public final O:I

.field public final P:Landroid/graphics/Paint;

.field public final c:I

.field public o:I

.field public final p:I

.field public x:I

.field public final y:I

.field public final О:I

.field public Р:I

.field public С:Z

.field public о:I

.field public final р:I

.field public с:Lׅ/bn;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    sget-object v1, Lׅ/wa1;->O:[I

    .line 6
    .line 7
    invoke-virtual {p1, p2, v1, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2, v0, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3, v1}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v3, v2

    .line 28
    :goto_0
    if-eqz v3, :cond_2

    .line 29
    .line 30
    array-length v4, v3

    .line 31
    if-nez v4, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/auris/widget/player/ColorCircleSelector;->A:Landroid/content/res/TypedArray;

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    :goto_1
    new-array v3, v0, [I

    .line 46
    .line 47
    iput-object v2, p0, Lcom/auris/widget/player/ColorCircleSelector;->A:Landroid/content/res/TypedArray;

    .line 48
    .line 49
    :goto_2
    iput-object v3, p0, Lcom/auris/widget/player/ColorCircleSelector;->B:[I

    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    const/16 v0, 0x64

    .line 53
    .line 54
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    iput v1, p0, Lcom/auris/widget/player/ColorCircleSelector;->c:I

    .line 59
    .line 60
    iput v1, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 61
    .line 62
    const/4 v1, 0x6

    .line 63
    invoke-virtual {p2, v1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    iput v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->y:I

    .line 68
    .line 69
    new-instance v0, Landroid/graphics/Paint;

    .line 70
    .line 71
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->H:Landroid/graphics/Paint;

    .line 75
    .line 76
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 77
    .line 78
    .line 79
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 82
    .line 83
    .line 84
    new-instance v0, Landroid/graphics/Paint;

    .line 85
    .line 86
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->P:Landroid/graphics/Paint;

    .line 90
    .line 91
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 92
    .line 93
    .line 94
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 97
    .line 98
    .line 99
    const/4 v0, 0x3

    .line 100
    const/high16 v1, -0x10000

    .line 101
    .line 102
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iput v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->p:I

    .line 107
    .line 108
    const/4 v0, 0x2

    .line 109
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iput v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->р:I

    .line 114
    .line 115
    const/4 v0, 0x5

    .line 116
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    iput v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->О:I

    .line 121
    .line 122
    const/4 v0, 0x4

    .line 123
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    iput p1, p0, Lcom/auris/widget/player/ColorCircleSelector;->O:I

    .line 128
    .line 129
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 130
    .line 131
    .line 132
    return-void
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->с:Lׅ/bn;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v1, v0, Lׅ/bn;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    check-cast v0, Lׅ/bn;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->с:Lׅ/bn;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->с:Lׅ/bn;

    .line 21
    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    invoke-interface {v0}, Lׅ/bn;->q()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    :cond_1
    iget v1, p0, Lcom/auris/widget/player/ColorCircleSelector;->о:I

    .line 32
    .line 33
    if-eq v1, v0, :cond_2

    .line 34
    .line 35
    iput v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->о:I

    .line 36
    .line 37
    :cond_2
    iget-object v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->с:Lׅ/bn;

    .line 38
    .line 39
    invoke-interface {v0}, Lׅ/bn;->Y0()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iget v1, p0, Lcom/auris/widget/player/ColorCircleSelector;->o:I

    .line 44
    .line 45
    if-eq v1, v0, :cond_3

    .line 46
    .line 47
    iput v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->o:I

    .line 48
    .line 49
    :cond_3
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 14

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 5
    .line 6
    int-to-float v0, v0

    .line 7
    const/high16 v1, 0x40000000    # 2.0f

    .line 8
    .line 9
    div-float/2addr v0, v1

    .line 10
    iget v2, p0, Lcom/auris/widget/player/ColorCircleSelector;->y:I

    .line 11
    .line 12
    int-to-float v3, v2

    .line 13
    add-float/2addr v3, v0

    .line 14
    const/4 v4, 0x0

    .line 15
    move v7, v3

    .line 16
    move v8, v7

    .line 17
    const/4 v5, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    :goto_0
    iget-object v9, p0, Lcom/auris/widget/player/ColorCircleSelector;->B:[I

    .line 20
    .line 21
    array-length v10, v9

    .line 22
    if-ge v5, v10, :cond_a

    .line 23
    .line 24
    aget v9, v9, v5

    .line 25
    .line 26
    iget-object v10, p0, Lcom/auris/widget/player/ColorCircleSelector;->A:Landroid/content/res/TypedArray;

    .line 27
    .line 28
    if-eqz v10, :cond_0

    .line 29
    .line 30
    invoke-virtual {v10}, Landroid/content/res/TypedArray;->length()I

    .line 31
    .line 32
    .line 33
    move-result v11

    .line 34
    if-ge v5, v11, :cond_0

    .line 35
    .line 36
    invoke-virtual {v10, v5, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 37
    .line 38
    .line 39
    move-result v10

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    const/4 v10, 0x0

    .line 42
    :goto_1
    if-nez v9, :cond_1

    .line 43
    .line 44
    if-eqz v6, :cond_9

    .line 45
    .line 46
    mul-int/lit8 v6, v2, 0x2

    .line 47
    .line 48
    iget v7, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 49
    .line 50
    add-int/2addr v6, v7

    .line 51
    :goto_2
    int-to-float v6, v6

    .line 52
    add-float/2addr v8, v6

    .line 53
    move v7, v3

    .line 54
    const/4 v6, 0x0

    .line 55
    goto :goto_7

    .line 56
    :cond_1
    const/4 v11, 0x1

    .line 57
    if-eq v9, v11, :cond_3

    .line 58
    .line 59
    const/high16 v12, -0x1000000

    .line 60
    .line 61
    and-int v13, v9, v12

    .line 62
    .line 63
    if-nez v13, :cond_2

    .line 64
    .line 65
    or-int/2addr v9, v12

    .line 66
    :cond_2
    iget-object v12, p0, Lcom/auris/widget/player/ColorCircleSelector;->H:Landroid/graphics/Paint;

    .line 67
    .line 68
    invoke-virtual {v12, v9}, Landroid/graphics/Paint;->setColor(I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v7, v8, v0, v12}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    if-eqz v10, :cond_4

    .line 75
    .line 76
    iget v12, p0, Lcom/auris/widget/player/ColorCircleSelector;->o:I

    .line 77
    .line 78
    if-eq v10, v12, :cond_6

    .line 79
    .line 80
    :cond_4
    iget v10, p0, Lcom/auris/widget/player/ColorCircleSelector;->o:I

    .line 81
    .line 82
    if-nez v10, :cond_5

    .line 83
    .line 84
    iget v10, p0, Lcom/auris/widget/player/ColorCircleSelector;->о:I

    .line 85
    .line 86
    if-ne v10, v9, :cond_5

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_5
    const/4 v11, 0x0

    .line 90
    :cond_6
    :goto_3
    if-eqz v11, :cond_7

    .line 91
    .line 92
    iget v9, p0, Lcom/auris/widget/player/ColorCircleSelector;->O:I

    .line 93
    .line 94
    :goto_4
    int-to-float v9, v9

    .line 95
    goto :goto_5

    .line 96
    :cond_7
    iget v9, p0, Lcom/auris/widget/player/ColorCircleSelector;->р:I

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :goto_5
    iget-object v10, p0, Lcom/auris/widget/player/ColorCircleSelector;->P:Landroid/graphics/Paint;

    .line 100
    .line 101
    invoke-virtual {v10, v9}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 102
    .line 103
    .line 104
    if-eqz v11, :cond_8

    .line 105
    .line 106
    iget v11, p0, Lcom/auris/widget/player/ColorCircleSelector;->О:I

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_8
    iget v11, p0, Lcom/auris/widget/player/ColorCircleSelector;->p:I

    .line 110
    .line 111
    :goto_6
    invoke-virtual {v10, v11}, Landroid/graphics/Paint;->setColor(I)V

    .line 112
    .line 113
    .line 114
    div-float/2addr v9, v1

    .line 115
    add-float/2addr v9, v0

    .line 116
    invoke-virtual {p1, v7, v8, v9, v10}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 117
    .line 118
    .line 119
    iget v9, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 120
    .line 121
    int-to-float v10, v9

    .line 122
    iget v11, p0, Lcom/auris/widget/player/ColorCircleSelector;->K:F

    .line 123
    .line 124
    add-float/2addr v10, v11

    .line 125
    add-float/2addr v7, v10

    .line 126
    add-int/lit8 v6, v6, 0x1

    .line 127
    .line 128
    iget v10, p0, Lcom/auris/widget/player/ColorCircleSelector;->Р:I

    .line 129
    .line 130
    if-ne v6, v10, :cond_9

    .line 131
    .line 132
    mul-int/lit8 v6, v2, 0x2

    .line 133
    .line 134
    add-int/2addr v6, v9

    .line 135
    goto :goto_2

    .line 136
    :cond_9
    :goto_7
    add-int/lit8 v5, v5, 0x1

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_a
    return-void
.end method

.method public final onMeasure(II)V
    .locals 9

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget p2, p0, Lcom/auris/widget/player/ColorCircleSelector;->c:I

    .line 9
    .line 10
    iput p2, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 11
    .line 12
    iget v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->y:I

    .line 13
    .line 14
    mul-int/lit8 v1, v0, 0x2

    .line 15
    .line 16
    add-int/2addr v1, p2

    .line 17
    const/4 p2, 0x1

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x1

    .line 22
    const/4 v6, 0x0

    .line 23
    :goto_0
    iget-object v7, p0, Lcom/auris/widget/player/ColorCircleSelector;->B:[I

    .line 24
    .line 25
    array-length v8, v7

    .line 26
    if-ge v3, v8, :cond_2

    .line 27
    .line 28
    aget v7, v7, v3

    .line 29
    .line 30
    if-nez v7, :cond_0

    .line 31
    .line 32
    if-eqz v6, :cond_1

    .line 33
    .line 34
    add-int/lit8 v5, v5, 0x1

    .line 35
    .line 36
    const/4 v6, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 39
    .line 40
    if-le v6, v4, :cond_1

    .line 41
    .line 42
    move v4, v6

    .line 43
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    int-to-float v2, p1

    .line 47
    int-to-float v3, v4

    .line 48
    div-float/2addr v2, v3

    .line 49
    float-to-double v2, v2

    .line 50
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 51
    .line 52
    .line 53
    move-result-wide v2

    .line 54
    double-to-int v2, v2

    .line 55
    if-ge v2, v1, :cond_3

    .line 56
    .line 57
    mul-int/lit8 v1, v0, 0x2

    .line 58
    .line 59
    sub-int/2addr v2, v1

    .line 60
    invoke-static {v2, p2}, Ljava/lang/Math;->max(II)I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    iput p2, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 65
    .line 66
    mul-int/lit8 v1, v0, 0x2

    .line 67
    .line 68
    add-int/2addr v1, p2

    .line 69
    :cond_3
    mul-int/lit8 v0, v0, 0x2

    .line 70
    .line 71
    sub-int p2, p1, v0

    .line 72
    .line 73
    iget v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 74
    .line 75
    mul-int v0, v0, v4

    .line 76
    .line 77
    sub-int/2addr p2, v0

    .line 78
    int-to-float p2, p2

    .line 79
    add-int/lit8 v0, v4, -0x1

    .line 80
    .line 81
    int-to-float v0, v0

    .line 82
    div-float/2addr p2, v0

    .line 83
    const/4 v0, 0x0

    .line 84
    invoke-static {v0, p2}, Ljava/lang/Math;->max(FF)F

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    iput p2, p0, Lcom/auris/widget/player/ColorCircleSelector;->K:F

    .line 89
    .line 90
    iput v4, p0, Lcom/auris/widget/player/ColorCircleSelector;->Р:I

    .line 91
    .line 92
    iput v5, p0, Lcom/auris/widget/player/ColorCircleSelector;->C:I

    .line 93
    .line 94
    mul-int v5, v5, v1

    .line 95
    .line 96
    iget p2, p0, Lcom/auris/widget/player/ColorCircleSelector;->O:I

    .line 97
    .line 98
    iget v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->р:I

    .line 99
    .line 100
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    add-int/2addr p2, v5

    .line 105
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v3, 0x1

    .line 22
    if-eqz p1, :cond_4

    .line 23
    .line 24
    if-eq p1, v3, :cond_2

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    if-eq p1, v4, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    if-eq p1, v0, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-boolean p1, p0, Lcom/auris/widget/player/ColorCircleSelector;->С:Z

    .line 34
    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p0, v0, v2}, Lcom/auris/widget/player/ColorCircleSelector;->о(FF)V

    .line 38
    .line 39
    .line 40
    return v3

    .line 41
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 46
    .line 47
    .line 48
    iget-boolean p1, p0, Lcom/auris/widget/player/ColorCircleSelector;->С:Z

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    iput-boolean v1, p0, Lcom/auris/widget/player/ColorCircleSelector;->С:Z

    .line 53
    .line 54
    :cond_3
    :goto_0
    return v3

    .line 55
    :cond_4
    invoke-virtual {p0, v0, v2}, Lcom/auris/widget/player/ColorCircleSelector;->о(FF)V

    .line 56
    .line 57
    .line 58
    iput-boolean v3, p0, Lcom/auris/widget/player/ColorCircleSelector;->С:Z

    .line 59
    .line 60
    return v3
.end method

.method public final о(FF)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auris/widget/player/ColorCircleSelector;->y:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    int-to-float v0, v0

    .line 7
    iget v2, p0, Lcom/auris/widget/player/ColorCircleSelector;->K:F

    .line 8
    .line 9
    const/high16 v3, 0x40000000    # 2.0f

    .line 10
    .line 11
    div-float/2addr v2, v3

    .line 12
    add-float/2addr v2, v0

    .line 13
    const/4 v0, 0x1

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, -0x1

    .line 16
    const/4 v6, 0x0

    .line 17
    cmpl-float v7, p1, v6

    .line 18
    .line 19
    if-ltz v7, :cond_0

    .line 20
    .line 21
    cmpg-float v7, p1, v2

    .line 22
    .line 23
    if-gtz v7, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    int-to-float v7, v7

    .line 32
    cmpg-float v7, p1, v7

    .line 33
    .line 34
    if-gez v7, :cond_1

    .line 35
    .line 36
    sub-float/2addr p1, v2

    .line 37
    iget v2, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 38
    .line 39
    int-to-float v2, v2

    .line 40
    iget v7, p0, Lcom/auris/widget/player/ColorCircleSelector;->K:F

    .line 41
    .line 42
    add-float/2addr v2, v7

    .line 43
    div-float/2addr p1, v2

    .line 44
    float-to-double v7, p1

    .line 45
    invoke-static {v7, v8}, Ljava/lang/Math;->floor(D)D

    .line 46
    .line 47
    .line 48
    move-result-wide v7

    .line 49
    double-to-int p1, v7

    .line 50
    add-int/2addr p1, v0

    .line 51
    iget v2, p0, Lcom/auris/widget/player/ColorCircleSelector;->Р:I

    .line 52
    .line 53
    if-lt p1, v2, :cond_2

    .line 54
    .line 55
    add-int/lit8 p1, v2, -0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 p1, -0x1

    .line 59
    :cond_2
    :goto_0
    iget v2, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 60
    .line 61
    add-int/2addr v2, v1

    .line 62
    add-int/2addr v2, v1

    .line 63
    int-to-float v2, v2

    .line 64
    cmpl-float v6, p2, v6

    .line 65
    .line 66
    if-ltz v6, :cond_3

    .line 67
    .line 68
    cmpg-float v6, p2, v2

    .line 69
    .line 70
    if-gtz v6, :cond_3

    .line 71
    .line 72
    const/4 p2, 0x0

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    int-to-float v6, v6

    .line 79
    cmpg-float v6, p2, v6

    .line 80
    .line 81
    if-gtz v6, :cond_4

    .line 82
    .line 83
    sub-float/2addr p2, v2

    .line 84
    iget v2, p0, Lcom/auris/widget/player/ColorCircleSelector;->x:I

    .line 85
    .line 86
    int-to-float v2, v2

    .line 87
    int-to-float v1, v1

    .line 88
    mul-float v1, v1, v3

    .line 89
    .line 90
    add-float/2addr v1, v2

    .line 91
    div-float/2addr p2, v1

    .line 92
    float-to-double v1, p2

    .line 93
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 94
    .line 95
    .line 96
    move-result-wide v1

    .line 97
    double-to-int p2, v1

    .line 98
    add-int/2addr p2, v0

    .line 99
    iget v1, p0, Lcom/auris/widget/player/ColorCircleSelector;->C:I

    .line 100
    .line 101
    if-lt p2, v1, :cond_5

    .line 102
    .line 103
    add-int/lit8 p2, v1, -0x1

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_4
    const/4 p2, -0x1

    .line 107
    :cond_5
    :goto_1
    iget-object v1, p0, Lcom/auris/widget/player/ColorCircleSelector;->A:Landroid/content/res/TypedArray;

    .line 108
    .line 109
    if-ltz p1, :cond_b

    .line 110
    .line 111
    if-ltz p2, :cond_b

    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    const/4 v3, 0x0

    .line 115
    const/4 v6, 0x0

    .line 116
    :goto_2
    iget-object v7, p0, Lcom/auris/widget/player/ColorCircleSelector;->B:[I

    .line 117
    .line 118
    array-length v8, v7

    .line 119
    if-ge v2, v8, :cond_b

    .line 120
    .line 121
    aget v7, v7, v2

    .line 122
    .line 123
    if-nez v7, :cond_6

    .line 124
    .line 125
    if-eqz v6, :cond_a

    .line 126
    .line 127
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 128
    .line 129
    const/4 v6, 0x0

    .line 130
    goto :goto_5

    .line 131
    :cond_6
    if-ne p2, v3, :cond_9

    .line 132
    .line 133
    if-ne p1, v6, :cond_9

    .line 134
    .line 135
    if-eq v7, v0, :cond_7

    .line 136
    .line 137
    const/high16 p1, -0x1000000

    .line 138
    .line 139
    and-int p2, v7, p1

    .line 140
    .line 141
    if-nez p2, :cond_7

    .line 142
    .line 143
    or-int/2addr v7, p1

    .line 144
    :cond_7
    if-eqz v1, :cond_8

    .line 145
    .line 146
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->length()I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-ge v2, p1, :cond_8

    .line 151
    .line 152
    invoke-virtual {v1, v2, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    goto :goto_4

    .line 157
    :cond_8
    const/4 p1, 0x0

    .line 158
    :goto_4
    move v5, v2

    .line 159
    goto :goto_6

    .line 160
    :cond_9
    add-int/lit8 v6, v6, 0x1

    .line 161
    .line 162
    iget v7, p0, Lcom/auris/widget/player/ColorCircleSelector;->Р:I

    .line 163
    .line 164
    if-ne v6, v7, :cond_a

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_a
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_b
    const/4 p1, 0x0

    .line 171
    const/4 v7, 0x0

    .line 172
    :goto_6
    if-eqz v7, :cond_c

    .line 173
    .line 174
    iget p2, p0, Lcom/auris/widget/player/ColorCircleSelector;->о:I

    .line 175
    .line 176
    if-ne v7, p2, :cond_d

    .line 177
    .line 178
    :cond_c
    if-eqz p1, :cond_10

    .line 179
    .line 180
    iget p2, p0, Lcom/auris/widget/player/ColorCircleSelector;->o:I

    .line 181
    .line 182
    if-eq p1, p2, :cond_10

    .line 183
    .line 184
    :cond_d
    iput v7, p0, Lcom/auris/widget/player/ColorCircleSelector;->о:I

    .line 185
    .line 186
    iput p1, p0, Lcom/auris/widget/player/ColorCircleSelector;->o:I

    .line 187
    .line 188
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 189
    .line 190
    .line 191
    iget-object p1, p0, Lcom/auris/widget/player/ColorCircleSelector;->с:Lׅ/bn;

    .line 192
    .line 193
    if-eqz p1, :cond_10

    .line 194
    .line 195
    if-ne v7, v0, :cond_e

    .line 196
    .line 197
    const/4 v7, 0x0

    .line 198
    :cond_e
    if-eqz v1, :cond_f

    .line 199
    .line 200
    if-ltz v5, :cond_f

    .line 201
    .line 202
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->length()I

    .line 203
    .line 204
    .line 205
    move-result p1

    .line 206
    if-ge v5, p1, :cond_f

    .line 207
    .line 208
    :try_start_0
    invoke-virtual {v1, v5, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 209
    .line 210
    .line 211
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 212
    :catchall_0
    :cond_f
    iget-object p1, p0, Lcom/auris/widget/player/ColorCircleSelector;->с:Lׅ/bn;

    .line 213
    .line 214
    invoke-interface {p1, p0, v7, v4}, Lׅ/bn;->z(Lcom/auris/widget/player/ColorCircleSelector;II)V

    .line 215
    .line 216
    .line 217
    :cond_10
    return-void
.end method
