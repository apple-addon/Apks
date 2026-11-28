.class public final Lׅ/r50;
.super Landroid/graphics/drawable/LayerDrawable;
.source "_"

# interfaces
.implements Landroid/graphics/drawable/Drawable$Callback;


# instance fields
.field public A:J

.field public B:I

.field public K:Z

.field public X:I

.field public x:I

.field public y:I


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    iget v0, p0, Lׅ/r50;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    if-eq v0, v2, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-wide v3, p0, Lׅ/r50;->A:J

    .line 11
    .line 12
    const-wide/16 v5, 0x0

    .line 13
    .line 14
    cmp-long v0, v3, v5

    .line 15
    .line 16
    if-ltz v0, :cond_2

    .line 17
    .line 18
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    iget-wide v5, p0, Lׅ/r50;->A:J

    .line 23
    .line 24
    sub-long/2addr v3, v5

    .line 25
    long-to-float v0, v3

    .line 26
    iget v3, p0, Lׅ/r50;->x:I

    .line 27
    .line 28
    int-to-float v3, v3

    .line 29
    div-float/2addr v0, v3

    .line 30
    const/high16 v3, 0x3f800000    # 1.0f

    .line 31
    .line 32
    cmpl-float v4, v0, v3

    .line 33
    .line 34
    if-ltz v4, :cond_1

    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v4, 0x0

    .line 39
    :goto_0
    invoke-static {v0, v3}, Ljava/lang/Math;->min(FF)F

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    int-to-float v3, v1

    .line 44
    iget v5, p0, Lׅ/r50;->X:I

    .line 45
    .line 46
    int-to-float v5, v5

    .line 47
    mul-float v5, v5, v0

    .line 48
    .line 49
    add-float/2addr v5, v3

    .line 50
    float-to-int v0, v5

    .line 51
    iput v0, p0, Lׅ/r50;->y:I

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    :goto_1
    const/4 v4, 0x1

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 57
    .line 58
    .line 59
    move-result-wide v3

    .line 60
    iput-wide v3, p0, Lׅ/r50;->A:J

    .line 61
    .line 62
    iput v2, p0, Lׅ/r50;->B:I

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    :goto_2
    iget v0, p0, Lׅ/r50;->y:I

    .line 66
    .line 67
    iget-boolean v3, p0, Lׅ/r50;->K:Z

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {p0, v2}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    const/16 v6, 0xff

    .line 78
    .line 79
    if-eqz v4, :cond_7

    .line 80
    .line 81
    if-nez v3, :cond_4

    .line 82
    .line 83
    if-ne v0, v6, :cond_5

    .line 84
    .line 85
    :cond_4
    if-nez v0, :cond_6

    .line 86
    .line 87
    :cond_5
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 88
    .line 89
    .line 90
    :cond_6
    if-ne v0, v6, :cond_b

    .line 91
    .line 92
    invoke-virtual {p0, v2}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_7
    if-eqz v3, :cond_8

    .line 100
    .line 101
    rsub-int v2, v0, 0xff

    .line 102
    .line 103
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 104
    .line 105
    .line 106
    :cond_8
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 107
    .line 108
    .line 109
    if-eqz v3, :cond_9

    .line 110
    .line 111
    invoke-virtual {v1, v6}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 112
    .line 113
    .line 114
    :cond_9
    if-lez v0, :cond_a

    .line 115
    .line 116
    invoke-virtual {v5, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v5, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 123
    .line 124
    .line 125
    :cond_a
    if-nez v4, :cond_b

    .line 126
    .line 127
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 128
    .line 129
    .line 130
    :cond_b
    return-void
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {v2, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 16
    .line 17
    .line 18
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-void
.end method
