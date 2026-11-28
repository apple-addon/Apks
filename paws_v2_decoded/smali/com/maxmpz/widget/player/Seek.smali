.class public Lcom/maxmpz/widget/player/Seek;
.super Landroid/widget/SeekBar;
.source "_"

# interfaces
.implements Lׅ/e41;


# instance fields
.field public A:F

.field public final B:Lׅ/f41;

.field public K:Z

.field public final x:I

.field public y:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x101007b

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/widget/player/Seek;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/SeekBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 p2, 0x2710

    .line 3
    invoke-virtual {p0, p2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 4
    new-instance p2, Lׅ/f41;

    invoke-direct {p2, p1, p0}, Lׅ/f41;-><init>(Landroid/content/Context;Lׅ/e41;)V

    iput-object p2, p0, Lcom/maxmpz/widget/player/Seek;->B:Lׅ/f41;

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const/high16 p2, 0x40800000    # 4.0f

    mul-float p1, p1, p2

    const/high16 p2, 0x3f000000    # 0.5f

    add-float/2addr p1, p2

    float-to-int p1, p1

    iput p1, p0, Lcom/maxmpz/widget/player/Seek;->x:I

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 7
    new-instance p2, Lׅ/kn1;

    .line 8
    invoke-direct {p2, p1}, Lׅ/dw;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 9
    invoke-virtual {p0, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final B(Landroid/view/MotionEvent;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    sub-int v2, v1, v2

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    sub-int/2addr v2, v3

    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v4, 0x0

    .line 37
    if-ge v0, v3, :cond_0

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    sub-int/2addr v1, v3

    .line 46
    if-le v0, v1, :cond_1

    .line 47
    .line 48
    const/high16 v1, 0x3f800000    # 1.0f

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    sub-int v1, v0, v1

    .line 56
    .line 57
    int-to-float v1, v1

    .line 58
    int-to-float v2, v2

    .line 59
    div-float/2addr v1, v2

    .line 60
    :goto_0
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getMax()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    int-to-float v2, v2

    .line 65
    mul-float v1, v1, v2

    .line 66
    .line 67
    add-float/2addr v1, v4

    .line 68
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    int-to-float v0, v0

    .line 73
    int-to-float p1, p1

    .line 74
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    invoke-virtual {v2, v0, p1}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 81
    .line 82
    .line 83
    :cond_2
    const/4 p1, 0x0

    .line 84
    invoke-virtual {p0, v1, p1}, Lcom/maxmpz/widget/player/Seek;->В(IZ)V

    .line 85
    .line 86
    .line 87
    int-to-float p1, v1

    .line 88
    const v0, 0x461c4000    # 10000.0f

    .line 89
    .line 90
    .line 91
    div-float/2addr p1, v0

    .line 92
    const/4 v0, 0x1

    .line 93
    iget-object v1, p0, Lcom/maxmpz/widget/player/Seek;->B:Lׅ/f41;

    .line 94
    .line 95
    invoke-virtual {v1, p1, v0}, Lׅ/f41;->Х(FZ)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/SeekBar;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/Seek;->B:Lׅ/f41;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lׅ/f41;->A(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/Seek;->B:Lׅ/f41;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/f41;->х()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/widget/SeekBar;->onDetachedFromWindow()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/Seek;->B:Lׅ/f41;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lׅ/f41;->А(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/SeekBar;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    sub-int/2addr p4, p2

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    sub-int/2addr p4, p2

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    sub-int/2addr p4, p2

    .line 16
    int-to-float p2, p4

    .line 17
    const p3, 0x461c4000    # 10000.0f

    .line 18
    .line 19
    .line 20
    div-float/2addr p2, p3

    .line 21
    iput p2, p1, Lcom/maxmpz/widget/player/Seek;->A:F

    .line 22
    .line 23
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/Seek;->B:Lׅ/f41;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lׅ/f41;->y(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 14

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
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v2, 0x40

    .line 14
    .line 15
    const/4 v3, -0x1

    .line 16
    iget-object v5, p0, Lcom/maxmpz/widget/player/Seek;->B:Lׅ/f41;

    .line 17
    .line 18
    const/4 v10, 0x1

    .line 19
    if-eqz v0, :cond_9

    .line 20
    .line 21
    const-wide/16 v11, -0x1

    .line 22
    .line 23
    const/16 v13, 0x400

    .line 24
    .line 25
    if-eq v0, v10, :cond_6

    .line 26
    .line 27
    const/4 v4, 0x2

    .line 28
    if-eq v0, v4, :cond_4

    .line 29
    .line 30
    const/4 p1, 0x3

    .line 31
    if-eq v0, p1, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/Seek;->y:Z

    .line 35
    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/Seek;->y:Z

    .line 39
    .line 40
    iget v7, v5, Lׅ/f41;->x:I

    .line 41
    .line 42
    if-eq v7, v3, :cond_2

    .line 43
    .line 44
    invoke-virtual {v5, v13}, Lׅ/f41;->y(I)V

    .line 45
    .line 46
    .line 47
    iget-object v4, v5, Lׅ/f41;->С:Lcom/maxmpz/widget/MsgBus;

    .line 48
    .line 49
    const/4 v8, 0x1

    .line 50
    const/4 v9, 0x0

    .line 51
    const v6, 0x7f0d00d3

    .line 52
    .line 53
    .line 54
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    iput-wide v11, v5, Lׅ/f41;->X:J

    .line 58
    .line 59
    invoke-virtual {v5, v2}, Lׅ/f41;->А(I)V

    .line 60
    .line 61
    .line 62
    iget-object v4, v5, Lׅ/f41;->о:Lcom/maxmpz/widget/MsgBus;

    .line 63
    .line 64
    const/4 v8, 0x0

    .line 65
    const/4 v9, 0x0

    .line 66
    const v6, 0x7f0d00ef

    .line 67
    .line 68
    .line 69
    const/4 v7, 0x0

    .line 70
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/Seek;->setPressed(Z)V

    .line 74
    .line 75
    .line 76
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 77
    .line 78
    .line 79
    return v10

    .line 80
    :cond_4
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/Seek;->y:Z

    .line 81
    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/Seek;->B(Landroid/view/MotionEvent;)V

    .line 85
    .line 86
    .line 87
    :cond_5
    :goto_0
    return v10

    .line 88
    :cond_6
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/Seek;->y:Z

    .line 89
    .line 90
    if-nez v0, :cond_7

    .line 91
    .line 92
    iput-boolean v10, p0, Lcom/maxmpz/widget/player/Seek;->y:Z

    .line 93
    .line 94
    invoke-virtual {v5, v2}, Lׅ/f41;->y(I)V

    .line 95
    .line 96
    .line 97
    iput v3, v5, Lׅ/f41;->x:I

    .line 98
    .line 99
    iget-object v4, v5, Lׅ/f41;->о:Lcom/maxmpz/widget/MsgBus;

    .line 100
    .line 101
    const/4 v8, 0x0

    .line 102
    const/4 v9, 0x0

    .line 103
    const v6, 0x7f0d00ed

    .line 104
    .line 105
    .line 106
    const/4 v7, 0x0

    .line 107
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :cond_7
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/Seek;->B(Landroid/view/MotionEvent;)V

    .line 111
    .line 112
    .line 113
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/Seek;->y:Z

    .line 114
    .line 115
    iget v7, v5, Lׅ/f41;->x:I

    .line 116
    .line 117
    if-eq v7, v3, :cond_8

    .line 118
    .line 119
    invoke-virtual {v5, v13}, Lׅ/f41;->y(I)V

    .line 120
    .line 121
    .line 122
    iget-object v4, v5, Lׅ/f41;->С:Lcom/maxmpz/widget/MsgBus;

    .line 123
    .line 124
    const/4 v8, 0x1

    .line 125
    const/4 v9, 0x0

    .line 126
    const v6, 0x7f0d00d3

    .line 127
    .line 128
    .line 129
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_8
    iput-wide v11, v5, Lׅ/f41;->X:J

    .line 133
    .line 134
    invoke-virtual {v5, v2}, Lׅ/f41;->А(I)V

    .line 135
    .line 136
    .line 137
    iget-object v4, v5, Lׅ/f41;->о:Lcom/maxmpz/widget/MsgBus;

    .line 138
    .line 139
    const/4 v8, 0x0

    .line 140
    const/4 v9, 0x0

    .line 141
    const v6, 0x7f0d00ef

    .line 142
    .line 143
    .line 144
    const/4 v7, 0x0

    .line 145
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/Seek;->setPressed(Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 152
    .line 153
    .line 154
    return v10

    .line 155
    :cond_9
    invoke-virtual {p0, v10}, Lcom/maxmpz/widget/player/Seek;->setPressed(Z)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0}, Landroid/widget/AbsSeekBar;->getThumb()Landroid/graphics/drawable/Drawable;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    if-eqz v0, :cond_a

    .line 163
    .line 164
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 165
    .line 166
    .line 167
    :cond_a
    iput-boolean v10, p0, Lcom/maxmpz/widget/player/Seek;->y:Z

    .line 168
    .line 169
    invoke-virtual {v5, v2}, Lׅ/f41;->y(I)V

    .line 170
    .line 171
    .line 172
    iput v3, v5, Lׅ/f41;->x:I

    .line 173
    .line 174
    iget-object v4, v5, Lׅ/f41;->о:Lcom/maxmpz/widget/MsgBus;

    .line 175
    .line 176
    const/4 v8, 0x0

    .line 177
    const/4 v9, 0x0

    .line 178
    const v6, 0x7f0d00ed

    .line 179
    .line 180
    .line 181
    const/4 v7, 0x0

    .line 182
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/Seek;->B(Landroid/view/MotionEvent;)V

    .line 186
    .line 187
    .line 188
    return v10
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/SeekBar;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/widget/player/Seek;->B:Lׅ/f41;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lׅ/f41;->x(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/SeekBar;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/Seek;->B:Lׅ/f41;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lׅ/f41;->y(I)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {v0, v1}, Lׅ/f41;->А(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final setPressed(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1}, Landroid/widget/SeekBar;->setPressed(Z)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final x(I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-super {p0, p1}, Landroid/widget/SeekBar;->setEnabled(Z)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/Seek;->K:Z

    .line 12
    .line 13
    invoke-super {p0, p1}, Landroid/widget/SeekBar;->setEnabled(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final y(Lׅ/m22;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget p1, p1, Lׅ/m22;->e:I

    .line 5
    .line 6
    invoke-static {p1}, Lׅ/ww0;->k(I)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/Seek;->K:Z

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    invoke-super {p0, v0}, Landroid/widget/SeekBar;->setEnabled(Z)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-super {p0, p1}, Landroid/widget/SeekBar;->setEnabled(Z)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final А(Lׅ/m22;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final В(IZ)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Landroid/widget/SeekBar;->setProgress(IZ)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final К(FZ)V
    .locals 4

    .line 1
    const v0, 0x461c4000    # 10000.0f

    .line 2
    .line 3
    .line 4
    mul-float p1, p1, v0

    .line 5
    .line 6
    const/high16 v0, 0x3f000000    # 0.5f

    .line 7
    .line 8
    add-float/2addr p1, v0

    .line 9
    float-to-int p1, p1

    .line 10
    iget v0, p0, Lcom/maxmpz/widget/player/Seek;->A:F

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz p2, :cond_2

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    cmpl-float v2, v0, v2

    .line 17
    .line 18
    if-lez v2, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    int-to-float v2, v2

    .line 25
    mul-float v2, v2, v0

    .line 26
    .line 27
    int-to-float v3, p1

    .line 28
    mul-float v0, v0, v3

    .line 29
    .line 30
    sub-float/2addr v2, v0

    .line 31
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget v2, p0, Lcom/maxmpz/widget/player/Seek;->x:I

    .line 40
    .line 41
    if-lt v0, v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/player/Seek;->В(IZ)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    const/4 p2, 0x1

    .line 48
    if-le v0, p2, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0, p1, v1}, Lcom/maxmpz/widget/player/Seek;->В(IZ)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void

    .line 54
    :cond_2
    invoke-virtual {p0, p1, v1}, Lcom/maxmpz/widget/player/Seek;->В(IZ)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
