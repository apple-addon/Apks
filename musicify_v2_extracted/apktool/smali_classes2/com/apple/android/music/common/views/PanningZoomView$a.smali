.class public final Lcom/apple/android/music/common/views/PanningZoomView$a;
.super Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/views/PanningZoomView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/PanningZoomView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/PanningZoomView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/PanningZoomView$a;->a:Lcom/apple/android/music/common/views/PanningZoomView;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onScale(Landroid/view/ScaleGestureDetector;)Z
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/PanningZoomView$a;->a:Lcom/apple/android/music/common/views/PanningZoomView;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->n0:Landroid/animation/AnimatorSet;

    .line 4
    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/ScaleGestureDetector;->getScaleFactor()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k0:F

    .line 12
    .line 13
    mul-float v2, v1, v0

    .line 14
    .line 15
    iput v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k0:F

    .line 16
    .line 17
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->y:F

    .line 18
    .line 19
    cmpl-float v2, v2, v3

    .line 20
    .line 21
    if-lez v2, :cond_0

    .line 22
    .line 23
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k0:F

    .line 24
    .line 25
    div-float v0, v3, v1

    .line 26
    .line 27
    :cond_0
    iget v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->j0:F

    .line 28
    .line 29
    iget v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k0:F

    .line 30
    .line 31
    mul-float/2addr v1, v2

    .line 32
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->l0:I

    .line 33
    .line 34
    int-to-float v4, v3

    .line 35
    cmpg-float v1, v1, v4

    .line 36
    .line 37
    if-lez v1, :cond_2

    .line 38
    .line 39
    iget v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->i0:F

    .line 40
    .line 41
    mul-float/2addr v1, v2

    .line 42
    iget v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->m0:I

    .line 43
    .line 44
    int-to-float v2, v2

    .line 45
    cmpg-float v1, v1, v2

    .line 46
    .line 47
    if-gtz v1, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/ScaleGestureDetector;->getFocusX()F

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-virtual {p1}, Landroid/view/ScaleGestureDetector;->getFocusY()F

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-virtual {v1, v0, v0, v2, p1}, Landroid/graphics/Matrix;->postScale(FFFF)Z

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 65
    .line 66
    div-int/lit8 v3, v3, 0x2

    .line 67
    .line 68
    int-to-float v1, v3

    .line 69
    iget v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->m0:I

    .line 70
    .line 71
    div-int/lit8 v2, v2, 0x2

    .line 72
    .line 73
    int-to-float v2, v2

    .line 74
    invoke-virtual {p1, v0, v0, v1, v2}, Landroid/graphics/Matrix;->postScale(FFFF)Z

    .line 75
    .line 76
    .line 77
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 78
    .line 79
    .line 80
    :cond_3
    const/4 p0, 0x1

    .line 81
    return p0
.end method

.method public final onScaleEnd(Landroid/view/ScaleGestureDetector;)V
    .locals 7

    .line 1
    const/4 p1, 0x1

    .line 2
    const/4 v0, 0x0

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/PanningZoomView$a;->a:Lcom/apple/android/music/common/views/PanningZoomView;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Landroid/graphics/Matrix;->getValues([F)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 13
    .line 14
    aget v1, v1, v0

    .line 15
    .line 16
    iget v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->H:F

    .line 17
    .line 18
    cmpg-float v1, v1, v2

    .line 19
    .line 20
    if-gez v1, :cond_2

    .line 21
    .line 22
    new-array v1, p1, [F

    .line 23
    .line 24
    aput v2, v1, v0

    .line 25
    .line 26
    const-string v2, "scaleFactor"

    .line 27
    .line 28
    invoke-static {p0, v2, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-wide/16 v2, 0x1f4

    .line 33
    .line 34
    invoke-virtual {v1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v4, p0, Lcom/apple/android/music/common/views/PanningZoomView;->p0:Landroid/view/animation/AccelerateInterpolator;

    .line 39
    .line 40
    invoke-virtual {v1, v4}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 47
    .line 48
    .line 49
    iget-object v5, p0, Lcom/apple/android/music/common/views/PanningZoomView;->o0:Ljava/util/LinkedList;

    .line 50
    .line 51
    invoke-virtual {v5}, Ljava/util/LinkedList;->clear()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/PanningZoomView;->getXPos()F

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    iget v6, p0, Lcom/apple/android/music/common/views/PanningZoomView;->U:I

    .line 62
    .line 63
    int-to-float v6, v6

    .line 64
    cmpl-float v1, v1, v6

    .line 65
    .line 66
    if-lez v1, :cond_0

    .line 67
    .line 68
    new-array v1, p1, [F

    .line 69
    .line 70
    aput v6, v1, v0

    .line 71
    .line 72
    const-string v6, "xPos"

    .line 73
    .line 74
    invoke-static {p0, v6, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1, v4}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/PanningZoomView;->getYPos()F

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    iget v6, p0, Lcom/apple/android/music/common/views/PanningZoomView;->W:I

    .line 93
    .line 94
    int-to-float v6, v6

    .line 95
    cmpl-float v1, v1, v6

    .line 96
    .line 97
    if-lez v1, :cond_1

    .line 98
    .line 99
    new-array p1, p1, [F

    .line 100
    .line 101
    aput v6, p1, v0

    .line 102
    .line 103
    const-string v0, "yPos"

    .line 104
    .line 105
    invoke-static {p0, v0, p1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1, v4}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v5, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    :cond_1
    new-instance p1, Landroid/animation/AnimatorSet;

    .line 120
    .line 121
    invoke-direct {p1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 122
    .line 123
    .line 124
    iput-object p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->n0:Landroid/animation/AnimatorSet;

    .line 125
    .line 126
    invoke-virtual {p1, v5}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 127
    .line 128
    .line 129
    iget-object p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->n0:Landroid/animation/AnimatorSet;

    .line 130
    .line 131
    invoke-virtual {p0}, Landroid/animation/Animator;->start()V

    .line 132
    .line 133
    .line 134
    :cond_2
    return-void
.end method
