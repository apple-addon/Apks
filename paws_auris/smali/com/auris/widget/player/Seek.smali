.class public Lcom/auris/widget/player/Seek;
.super Landroid/widget/SeekBar;
.source "_"

# interfaces
.implements Lׅ/h51;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "AppCompatCustomView"
    }
.end annotation


# instance fields
.field public A:F

.field public final B:Lׅ/i51;

.field public K:Z

.field public final x:I

.field public y:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const v0, 0x101007b

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/SeekBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    .line 6
    .line 7
    const/16 p2, 0x2710

    .line 8
    .line 9
    invoke-virtual {p0, p2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 10
    .line 11
    .line 12
    new-instance p2, Lׅ/i51;

    .line 13
    .line 14
    invoke-direct {p2, p1, p0}, Lׅ/i51;-><init>(Landroid/content/Context;Lׅ/h51;)V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Lcom/auris/widget/player/Seek;->B:Lׅ/i51;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 28
    .line 29
    const/high16 p2, 0x40800000    # 4.0f

    .line 30
    .line 31
    mul-float p1, p1, p2

    .line 32
    .line 33
    const/high16 p2, 0x3f000000    # 0.5f

    .line 34
    .line 35
    add-float/2addr p1, p2

    .line 36
    float-to-int p1, p1

    .line 37
    iput p1, p0, Lcom/auris/widget/player/Seek;->x:I

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    new-instance p2, Lׅ/wo1;

    .line 46
    .line 47
    invoke-direct {p2, p1}, Lׅ/px;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 51
    .line 52
    .line 53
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
    invoke-virtual {p0, v1, p1}, Lcom/auris/widget/player/Seek;->В(IZ)V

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
    iget-object v1, p0, Lcom/auris/widget/player/Seek;->B:Lׅ/i51;

    .line 94
    .line 95
    invoke-virtual {v1, p1, v0}, Lׅ/i51;->Х(FZ)V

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
    iget-object v0, p0, Lcom/auris/widget/player/Seek;->B:Lׅ/i51;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lׅ/i51;->A(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/Seek;->B:Lׅ/i51;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/i51;->х()V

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
    iget-object v0, p0, Lcom/auris/widget/player/Seek;->B:Lׅ/i51;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lׅ/i51;->А(I)V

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
    iput p2, p1, Lcom/auris/widget/player/Seek;->A:F

    .line 22
    .line 23
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/Seek;->B:Lׅ/i51;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lׅ/i51;->у(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 11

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
    const/4 v2, -0x1

    .line 14
    const/16 v3, 0x40

    .line 15
    .line 16
    iget-object v5, p0, Lcom/auris/widget/player/Seek;->B:Lׅ/i51;

    .line 17
    .line 18
    const/4 v10, 0x1

    .line 19
    if-eqz v0, :cond_7

    .line 20
    .line 21
    if-eq v0, v10, :cond_5

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    if-eq v0, v2, :cond_3

    .line 25
    .line 26
    const/4 p1, 0x3

    .line 27
    if-eq v0, p1, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-boolean p1, p0, Lcom/auris/widget/player/Seek;->y:Z

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    iput-boolean v1, p0, Lcom/auris/widget/player/Seek;->y:Z

    .line 35
    .line 36
    invoke-virtual {v5}, Lׅ/i51;->X()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/Seek;->setPressed(Z)V

    .line 40
    .line 41
    .line 42
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 43
    .line 44
    .line 45
    return v10

    .line 46
    :cond_3
    iget-boolean v0, p0, Lcom/auris/widget/player/Seek;->y:Z

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/Seek;->B(Landroid/view/MotionEvent;)V

    .line 51
    .line 52
    .line 53
    :cond_4
    :goto_0
    return v10

    .line 54
    :cond_5
    iget-boolean v0, p0, Lcom/auris/widget/player/Seek;->y:Z

    .line 55
    .line 56
    if-nez v0, :cond_6

    .line 57
    .line 58
    iput-boolean v10, p0, Lcom/auris/widget/player/Seek;->y:Z

    .line 59
    .line 60
    invoke-virtual {v5, v3}, Lׅ/i51;->у(I)V

    .line 61
    .line 62
    .line 63
    iput v2, v5, Lׅ/i51;->x:I

    .line 64
    .line 65
    iget-object v4, v5, Lׅ/i51;->о:Lcom/auris/widget/MsgBus;

    .line 66
    .line 67
    const/4 v8, 0x0

    .line 68
    const/4 v9, 0x0

    .line 69
    const v6, 0x7f0d00ed

    .line 70
    .line 71
    .line 72
    const/4 v7, 0x0

    .line 73
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_6
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/Seek;->B(Landroid/view/MotionEvent;)V

    .line 77
    .line 78
    .line 79
    iput-boolean v1, p0, Lcom/auris/widget/player/Seek;->y:Z

    .line 80
    .line 81
    invoke-virtual {v5}, Lׅ/i51;->X()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/Seek;->setPressed(Z)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 88
    .line 89
    .line 90
    return v10

    .line 91
    :cond_7
    invoke-virtual {p0, v10}, Lcom/auris/widget/player/Seek;->setPressed(Z)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Landroid/widget/AbsSeekBar;->getThumb()Landroid/graphics/drawable/Drawable;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-eqz v0, :cond_8

    .line 99
    .line 100
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 101
    .line 102
    .line 103
    :cond_8
    iput-boolean v10, p0, Lcom/auris/widget/player/Seek;->y:Z

    .line 104
    .line 105
    invoke-virtual {v5, v3}, Lׅ/i51;->у(I)V

    .line 106
    .line 107
    .line 108
    iput v2, v5, Lׅ/i51;->x:I

    .line 109
    .line 110
    iget-object v4, v5, Lׅ/i51;->о:Lcom/auris/widget/MsgBus;

    .line 111
    .line 112
    const/4 v8, 0x0

    .line 113
    const/4 v9, 0x0

    .line 114
    const v6, 0x7f0d00ed

    .line 115
    .line 116
    .line 117
    const/4 v7, 0x0

    .line 118
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/Seek;->B(Landroid/view/MotionEvent;)V

    .line 122
    .line 123
    .line 124
    return v10
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/SeekBar;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auris/widget/player/Seek;->B:Lׅ/i51;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lׅ/i51;->y(I)V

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
    iget-object v0, p0, Lcom/auris/widget/player/Seek;->B:Lׅ/i51;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lׅ/i51;->у(I)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {v0, v1}, Lׅ/i51;->А(I)V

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
    iget-boolean p1, p0, Lcom/auris/widget/player/Seek;->K:Z

    .line 12
    .line 13
    invoke-super {p0, p1}, Landroid/widget/SeekBar;->setEnabled(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final y(Lׅ/z22;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget p1, p1, Lׅ/z22;->d:I

    .line 5
    .line 6
    invoke-static {p1}, Lׅ/u31;->g(I)Z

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
    iput-boolean p1, p0, Lcom/auris/widget/player/Seek;->K:Z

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

.method public final А(Lׅ/z22;)V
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
    iget v0, p0, Lcom/auris/widget/player/Seek;->A:F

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
    iget v2, p0, Lcom/auris/widget/player/Seek;->x:I

    .line 40
    .line 41
    if-lt v0, v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {p0, p1, p2}, Lcom/auris/widget/player/Seek;->В(IZ)V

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
    invoke-virtual {p0, p1, v1}, Lcom/auris/widget/player/Seek;->В(IZ)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void

    .line 54
    :cond_2
    invoke-virtual {p0, p1, v1}, Lcom/auris/widget/player/Seek;->В(IZ)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
