.class public final Lׅ/zk;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:F

.field public B:Lׅ/cw;

.field public А:I

.field public final В:Lׅ/cl;

.field public Х:F

.field public х:F


# direct methods
.method public constructor <init>(Lׅ/cl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/zk;->В:Lׅ/cl;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput p1, p0, Lׅ/zk;->А:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final A()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/zk;->В:Lׅ/cl;

    .line 2
    .line 3
    iget v1, v0, Lׅ/cl;->X:I

    .line 4
    .line 5
    iget v0, v0, Lׅ/cl;->x:I

    .line 6
    .line 7
    mul-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public final B(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFI)V
    .locals 8

    .line 1
    cmpl-float v1, p3, p4

    .line 2
    .line 3
    if-nez v1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 8
    .line 9
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 10
    .line 11
    .line 12
    sget-object v1, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    .line 13
    .line 14
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p5}, Landroid/graphics/Paint;->setColor(I)V

    .line 22
    .line 23
    .line 24
    iget v1, p0, Lׅ/zk;->A:F

    .line 25
    .line 26
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 27
    .line 28
    .line 29
    const/high16 v7, 0x43b40000    # 360.0f

    .line 30
    .line 31
    mul-float v1, p3, v7

    .line 32
    .line 33
    iget v3, p0, Lׅ/zk;->А:I

    .line 34
    .line 35
    int-to-float v3, v3

    .line 36
    mul-float v5, v1, v3

    .line 37
    .line 38
    cmpl-float v1, p4, p3

    .line 39
    .line 40
    if-ltz v1, :cond_1

    .line 41
    .line 42
    sub-float v1, p4, p3

    .line 43
    .line 44
    :goto_0
    mul-float v1, v1, v7

    .line 45
    .line 46
    mul-float v1, v1, v3

    .line 47
    .line 48
    move v4, v1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const/high16 v1, 0x3f800000    # 1.0f

    .line 51
    .line 52
    add-float/2addr v1, p4

    .line 53
    sub-float/2addr v1, p3

    .line 54
    goto :goto_0

    .line 55
    :goto_1
    new-instance v2, Landroid/graphics/RectF;

    .line 56
    .line 57
    iget v1, p0, Lׅ/zk;->Х:F

    .line 58
    .line 59
    neg-float v3, v1

    .line 60
    invoke-direct {v2, v3, v3, v1, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 61
    .line 62
    .line 63
    move v3, v5

    .line 64
    const/4 v5, 0x0

    .line 65
    move-object v1, p1

    .line 66
    move-object v6, p2

    .line 67
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 68
    .line 69
    .line 70
    move v6, v4

    .line 71
    iget v1, p0, Lׅ/zk;->х:F

    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    cmpl-float v1, v1, v4

    .line 75
    .line 76
    if-lez v1, :cond_2

    .line 77
    .line 78
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    cmpg-float v1, v1, v7

    .line 83
    .line 84
    if-gez v1, :cond_2

    .line 85
    .line 86
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 87
    .line 88
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 89
    .line 90
    .line 91
    move v5, v3

    .line 92
    iget v3, p0, Lׅ/zk;->A:F

    .line 93
    .line 94
    iget v4, p0, Lׅ/zk;->х:F

    .line 95
    .line 96
    move-object v0, p0

    .line 97
    move-object v1, p1

    .line 98
    move-object v2, p2

    .line 99
    invoke-virtual/range {v0 .. v5}, Lׅ/zk;->В(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFF)V

    .line 100
    .line 101
    .line 102
    move v3, v5

    .line 103
    iget v1, p0, Lׅ/zk;->A:F

    .line 104
    .line 105
    iget v4, p0, Lׅ/zk;->х:F

    .line 106
    .line 107
    add-float v5, v3, v6

    .line 108
    .line 109
    move v3, v1

    .line 110
    move-object v1, p1

    .line 111
    invoke-virtual/range {v0 .. v5}, Lׅ/zk;->В(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFF)V

    .line 112
    .line 113
    .line 114
    :cond_2
    :goto_2
    return-void
.end method

.method public final А(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/zk;->В:Lׅ/cl;

    .line 2
    .line 3
    iget v0, v0, Lׅ/cl;->A:I

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/zk;->B:Lׅ/cw;

    .line 6
    .line 7
    iget v1, v1, Lׅ/cw;->р:I

    .line 8
    .line 9
    invoke-static {v0, v1}, Lׅ/tt0;->X(II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 14
    .line 15
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 16
    .line 17
    .line 18
    sget-object v1, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    .line 19
    .line 20
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 28
    .line 29
    .line 30
    iget v0, p0, Lׅ/zk;->A:F

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 33
    .line 34
    .line 35
    new-instance v2, Landroid/graphics/RectF;

    .line 36
    .line 37
    iget v0, p0, Lׅ/zk;->Х:F

    .line 38
    .line 39
    neg-float v1, v0

    .line 40
    invoke-direct {v2, v1, v1, v0, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 41
    .line 42
    .line 43
    const/high16 v4, 0x43b40000    # 360.0f

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v3, 0x0

    .line 47
    move-object v1, p1

    .line 48
    move-object v6, p2

    .line 49
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final В(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFF)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p5}, Landroid/graphics/Canvas;->rotate(F)V

    .line 5
    .line 6
    .line 7
    new-instance p5, Landroid/graphics/RectF;

    .line 8
    .line 9
    iget v0, p0, Lׅ/zk;->Х:F

    .line 10
    .line 11
    const/high16 v1, 0x40000000    # 2.0f

    .line 12
    .line 13
    div-float/2addr p3, v1

    .line 14
    sub-float v1, v0, p3

    .line 15
    .line 16
    add-float/2addr v0, p3

    .line 17
    neg-float p3, p4

    .line 18
    invoke-direct {p5, v1, p4, v0, p3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p5, p4, p4, p2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final х(Landroid/graphics/Canvas;F)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/zk;->В:Lׅ/cl;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v1, v0, Lׅ/cl;->X:I

    .line 7
    .line 8
    iget v2, v0, Lׅ/cl;->Х:I

    .line 9
    .line 10
    iget v3, v0, Lׅ/cl;->х:I

    .line 11
    .line 12
    iget v4, v0, Lׅ/cl;->В:I

    .line 13
    .line 14
    int-to-float v5, v1

    .line 15
    const/high16 v6, 0x40000000    # 2.0f

    .line 16
    .line 17
    div-float/2addr v5, v6

    .line 18
    iget v7, v0, Lׅ/cl;->x:I

    .line 19
    .line 20
    int-to-float v7, v7

    .line 21
    add-float/2addr v5, v7

    .line 22
    invoke-virtual {p1, v5, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 23
    .line 24
    .line 25
    const/high16 v7, -0x3d4c0000    # -90.0f

    .line 26
    .line 27
    invoke-virtual {p1, v7}, Landroid/graphics/Canvas;->rotate(F)V

    .line 28
    .line 29
    .line 30
    neg-float v7, v5

    .line 31
    invoke-virtual {p1, v7, v7, v5, v5}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 32
    .line 33
    .line 34
    iget p1, v0, Lׅ/cl;->y:I

    .line 35
    .line 36
    const/4 v5, 0x1

    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p1, -0x1

    .line 42
    :goto_0
    iput p1, p0, Lׅ/zk;->А:I

    .line 43
    .line 44
    int-to-float p1, v4

    .line 45
    mul-float v7, p1, p2

    .line 46
    .line 47
    iput v7, p0, Lׅ/zk;->A:F

    .line 48
    .line 49
    iget v0, v0, Lׅ/cl;->B:I

    .line 50
    .line 51
    int-to-float v0, v0

    .line 52
    mul-float v0, v0, p2

    .line 53
    .line 54
    iput v0, p0, Lׅ/zk;->х:F

    .line 55
    .line 56
    sub-int/2addr v1, v4

    .line 57
    int-to-float v0, v1

    .line 58
    div-float/2addr v0, v6

    .line 59
    iput v0, p0, Lׅ/zk;->Х:F

    .line 60
    .line 61
    iget-object v0, p0, Lׅ/zk;->B:Lׅ/cw;

    .line 62
    .line 63
    iget-object v0, v0, Lׅ/cw;->x:Landroid/animation/ObjectAnimator;

    .line 64
    .line 65
    const/high16 v1, 0x3f800000    # 1.0f

    .line 66
    .line 67
    const/4 v4, 0x2

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    if-eq v3, v4, :cond_4

    .line 78
    .line 79
    :cond_2
    :goto_1
    iget-object v0, p0, Lׅ/zk;->B:Lׅ/cw;

    .line 80
    .line 81
    iget-object v0, v0, Lׅ/cw;->y:Landroid/animation/ObjectAnimator;

    .line 82
    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_3

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_3
    if-ne v2, v5, :cond_5

    .line 93
    .line 94
    :cond_4
    iget v0, p0, Lׅ/zk;->Х:F

    .line 95
    .line 96
    sub-float/2addr v1, p2

    .line 97
    mul-float v1, v1, p1

    .line 98
    .line 99
    div-float/2addr v1, v6

    .line 100
    add-float/2addr v1, v0

    .line 101
    iput v1, p0, Lׅ/zk;->Х:F

    .line 102
    .line 103
    return-void

    .line 104
    :cond_5
    :goto_2
    iget-object v0, p0, Lׅ/zk;->B:Lׅ/cw;

    .line 105
    .line 106
    iget-object v0, v0, Lׅ/cw;->x:Landroid/animation/ObjectAnimator;

    .line 107
    .line 108
    if-eqz v0, :cond_7

    .line 109
    .line 110
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_6

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_6
    if-eq v3, v5, :cond_9

    .line 118
    .line 119
    :cond_7
    :goto_3
    iget-object v0, p0, Lׅ/zk;->B:Lׅ/cw;

    .line 120
    .line 121
    iget-object v0, v0, Lׅ/cw;->y:Landroid/animation/ObjectAnimator;

    .line 122
    .line 123
    if-eqz v0, :cond_a

    .line 124
    .line 125
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-nez v0, :cond_8

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_8
    if-ne v2, v4, :cond_a

    .line 133
    .line 134
    :cond_9
    iget v0, p0, Lׅ/zk;->Х:F

    .line 135
    .line 136
    sub-float/2addr v1, p2

    .line 137
    mul-float v1, v1, p1

    .line 138
    .line 139
    div-float/2addr v1, v6

    .line 140
    sub-float/2addr v0, v1

    .line 141
    iput v0, p0, Lׅ/zk;->Х:F

    .line 142
    .line 143
    :cond_a
    :goto_4
    return-void
.end method
