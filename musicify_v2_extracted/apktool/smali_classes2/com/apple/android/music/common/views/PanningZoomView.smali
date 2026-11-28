.class public Lcom/apple/android/music/common/views/PanningZoomView;
.super Landroid/view/View;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/views/PanningZoomView$a;
    }
.end annotation


# instance fields
.field public H:F

.field public L:F

.field public M:F

.field public Q:I

.field public T:I

.field public U:I

.field public V:I

.field public W:I

.field public final a:Landroid/content/Context;

.field public a0:I

.field public b:Landroid/graphics/drawable/BitmapDrawable;

.field public b0:Landroid/graphics/Rect;

.field public final c:Landroid/graphics/Paint;

.field public c0:Z

.field public final d:Landroid/graphics/Path;

.field public d0:I

.field public final e:Landroid/graphics/Rect;

.field public final e0:[F

.field public f:I

.field public final f0:Landroid/graphics/Matrix;

.field public g:I

.field public g0:F

.field public h:F

.field public h0:F

.field public i0:F

.field public j:F

.field public j0:F

.field public k:I

.field public k0:F

.field public l:Landroid/view/ScaleGestureDetector;

.field public l0:I

.field public m0:I

.field public n0:Landroid/animation/AnimatorSet;

.field public final o0:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Landroid/animation/Animator;",
            ">;"
        }
    .end annotation
.end field

.field public final p0:Landroid/view/animation/AccelerateInterpolator;

.field public x:F

.field public y:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/PanningZoomView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/PanningZoomView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, -0x1

    .line 4
    iput p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k:I

    const/16 p2, 0x9

    .line 5
    new-array p2, p2, [F

    iput-object p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 6
    new-instance p2, Ljava/util/LinkedList;

    invoke-direct {p2}, Ljava/util/LinkedList;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->o0:Ljava/util/LinkedList;

    .line 7
    new-instance p2, Landroid/view/animation/AccelerateInterpolator;

    invoke-direct {p2}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->p0:Landroid/view/animation/AccelerateInterpolator;

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->a:Landroid/content/Context;

    const/4 p1, 0x1

    const/4 p2, 0x0

    .line 9
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 10
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->c:Landroid/graphics/Paint;

    .line 11
    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->d:Landroid/graphics/Path;

    .line 12
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e:Landroid/graphics/Rect;

    .line 13
    new-instance p1, Landroid/graphics/Matrix;

    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->getValues([F)V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    aget v3, v1, v2

    .line 10
    .line 11
    const/4 v4, 0x5

    .line 12
    aget v5, v1, v4

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    aget v6, v1, v6

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object v7, p0, Lcom/apple/android/music/common/views/PanningZoomView;->n0:Landroid/animation/AnimatorSet;

    .line 20
    .line 21
    if-eqz v7, :cond_0

    .line 22
    .line 23
    invoke-virtual {v7}, Landroid/animation/Animator;->end()V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v7, p0, Lcom/apple/android/music/common/views/PanningZoomView;->n0:Landroid/animation/AnimatorSet;

    .line 27
    .line 28
    if-eqz v7, :cond_1

    .line 29
    .line 30
    if-eqz p1, :cond_3

    .line 31
    .line 32
    :cond_1
    iget p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f:I

    .line 33
    .line 34
    int-to-float p1, p1

    .line 35
    mul-float/2addr p1, v6

    .line 36
    add-float v7, p1, v3

    .line 37
    .line 38
    iget v8, p0, Lcom/apple/android/music/common/views/PanningZoomView;->V:I

    .line 39
    .line 40
    int-to-float v8, v8

    .line 41
    cmpg-float v7, v7, v8

    .line 42
    .line 43
    if-gez v7, :cond_2

    .line 44
    .line 45
    sub-float/2addr v8, p1

    .line 46
    aput v8, v1, v2

    .line 47
    .line 48
    :cond_2
    iget p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->g:I

    .line 49
    .line 50
    int-to-float p1, p1

    .line 51
    mul-float/2addr p1, v6

    .line 52
    add-float v6, p1, v5

    .line 53
    .line 54
    iget v7, p0, Lcom/apple/android/music/common/views/PanningZoomView;->a0:I

    .line 55
    .line 56
    int-to-float v7, v7

    .line 57
    cmpg-float v6, v6, v7

    .line 58
    .line 59
    if-gez v6, :cond_3

    .line 60
    .line 61
    sub-float/2addr v7, p1

    .line 62
    aput v7, v1, v4

    .line 63
    .line 64
    :cond_3
    iget p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->U:I

    .line 65
    .line 66
    int-to-float p1, p1

    .line 67
    cmpl-float v3, v3, p1

    .line 68
    .line 69
    if-lez v3, :cond_4

    .line 70
    .line 71
    aput p1, v1, v2

    .line 72
    .line 73
    :cond_4
    iget p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->W:I

    .line 74
    .line 75
    int-to-float p0, p0

    .line 76
    cmpl-float p1, v5, p0

    .line 77
    .line 78
    if-lez p1, :cond_5

    .line 79
    .line 80
    aput p0, v1, v4

    .line 81
    .line 82
    :cond_5
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->setValues([F)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final b(Landroid/graphics/Rect;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->getValues([F)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    aget v0, v1, v0

    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    aget v2, v1, v2

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    aget v1, v1, v3

    .line 16
    .line 17
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->U:I

    .line 18
    .line 19
    int-to-float v3, v3

    .line 20
    sub-float/2addr v3, v0

    .line 21
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->W:I

    .line 22
    .line 23
    int-to-float v0, v0

    .line 24
    sub-float/2addr v0, v2

    .line 25
    div-float/2addr v3, v1

    .line 26
    float-to-int v2, v3

    .line 27
    iput v2, p1, Landroid/graphics/Rect;->left:I

    .line 28
    .line 29
    div-float/2addr v0, v1

    .line 30
    float-to-int v0, v0

    .line 31
    iput v0, p1, Landroid/graphics/Rect;->top:I

    .line 32
    .line 33
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->Q:I

    .line 34
    .line 35
    int-to-float v3, v3

    .line 36
    div-float/2addr v3, v1

    .line 37
    float-to-int v3, v3

    .line 38
    add-int/2addr v2, v3

    .line 39
    iput v2, p1, Landroid/graphics/Rect;->right:I

    .line 40
    .line 41
    iget p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->T:I

    .line 42
    .line 43
    int-to-float p0, p0

    .line 44
    div-float/2addr p0, v1

    .line 45
    float-to-int p0, p0

    .line 46
    add-int/2addr v0, p0

    .line 47
    iput v0, p1, Landroid/graphics/Rect;->bottom:I

    .line 48
    .line 49
    return-void
.end method

.method public final c()V
    .locals 8

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->Q:I

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->T:I

    .line 4
    .line 5
    int-to-float v0, v0

    .line 6
    const/high16 v2, 0x3f800000    # 1.0f

    .line 7
    .line 8
    mul-float/2addr v0, v2

    .line 9
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f:I

    .line 10
    .line 11
    int-to-float v3, v3

    .line 12
    div-float/2addr v0, v3

    .line 13
    int-to-float v1, v1

    .line 14
    mul-float/2addr v1, v2

    .line 15
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->g:I

    .line 16
    .line 17
    int-to-float v3, v3

    .line 18
    div-float/2addr v1, v3

    .line 19
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->H:F

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->d0:I

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    if-ne v3, v4, :cond_0

    .line 37
    .line 38
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->T:I

    .line 39
    .line 40
    sub-int v3, v1, v3

    .line 41
    .line 42
    div-int/lit8 v3, v3, 0x2

    .line 43
    .line 44
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->W:I

    .line 45
    .line 46
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->Q:I

    .line 47
    .line 48
    sub-int v3, v0, v3

    .line 49
    .line 50
    div-int/lit8 v3, v3, 0x2

    .line 51
    .line 52
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->U:I

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->L:F

    .line 56
    .line 57
    float-to-int v3, v3

    .line 58
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->U:I

    .line 59
    .line 60
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->M:F

    .line 61
    .line 62
    float-to-int v3, v3

    .line 63
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->W:I

    .line 64
    .line 65
    :goto_0
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->U:I

    .line 66
    .line 67
    iget v4, p0, Lcom/apple/android/music/common/views/PanningZoomView;->Q:I

    .line 68
    .line 69
    add-int/2addr v3, v4

    .line 70
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->V:I

    .line 71
    .line 72
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->W:I

    .line 73
    .line 74
    iget v4, p0, Lcom/apple/android/music/common/views/PanningZoomView;->T:I

    .line 75
    .line 76
    add-int/2addr v3, v4

    .line 77
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->a0:I

    .line 78
    .line 79
    new-instance v3, Landroid/graphics/Rect;

    .line 80
    .line 81
    iget v4, p0, Lcom/apple/android/music/common/views/PanningZoomView;->U:I

    .line 82
    .line 83
    iget v5, p0, Lcom/apple/android/music/common/views/PanningZoomView;->W:I

    .line 84
    .line 85
    iget v6, p0, Lcom/apple/android/music/common/views/PanningZoomView;->V:I

    .line 86
    .line 87
    iget v7, p0, Lcom/apple/android/music/common/views/PanningZoomView;->a0:I

    .line 88
    .line 89
    invoke-direct {v3, v4, v5, v6, v7}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 90
    .line 91
    .line 92
    iput-object v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->b0:Landroid/graphics/Rect;

    .line 93
    .line 94
    iget-boolean v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->c0:Z

    .line 95
    .line 96
    if-eqz v3, :cond_1

    .line 97
    .line 98
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->H:F

    .line 99
    .line 100
    iput v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->x:F

    .line 101
    .line 102
    return-void

    .line 103
    :cond_1
    int-to-float v0, v0

    .line 104
    mul-float/2addr v0, v2

    .line 105
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f:I

    .line 106
    .line 107
    int-to-float v3, v3

    .line 108
    div-float/2addr v0, v3

    .line 109
    int-to-float v1, v1

    .line 110
    mul-float/2addr v1, v2

    .line 111
    iget v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->g:I

    .line 112
    .line 113
    int-to-float v2, v2

    .line 114
    div-float/2addr v1, v2

    .line 115
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    iget v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->H:F

    .line 120
    .line 121
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    iput v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->x:F

    .line 126
    .line 127
    const/high16 v1, 0x41400000    # 12.0f

    .line 128
    .line 129
    mul-float/2addr v0, v1

    .line 130
    iput v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->y:F

    .line 131
    .line 132
    return-void
.end method

.method public final d()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->d:Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->d0:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x2

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    div-int/2addr v1, v3

    .line 17
    int-to-float v1, v1

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    div-int/2addr v2, v3

    .line 23
    int-to-float v2, v2

    .line 24
    iget p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->Q:I

    .line 25
    .line 26
    div-int/2addr p0, v3

    .line 27
    int-to-float p0, p0

    .line 28
    sget-object v3, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, p0, v3}, Landroid/graphics/Path;->addCircle(FFFLandroid/graphics/Path$Direction;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    if-ne v1, v3, :cond_1

    .line 35
    .line 36
    iget v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->U:I

    .line 37
    .line 38
    int-to-float v1, v1

    .line 39
    iget v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->W:I

    .line 40
    .line 41
    int-to-float v2, v2

    .line 42
    iget v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->V:I

    .line 43
    .line 44
    int-to-float v3, v3

    .line 45
    iget p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->a0:I

    .line 46
    .line 47
    int-to-float v4, p0

    .line 48
    sget-object v5, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 49
    .line 50
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void
.end method

.method public getScaleFactor()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/graphics/Matrix;->getValues([F)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    aget p0, p0, v0

    .line 10
    .line 11
    return p0
.end method

.method public getXPos()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/graphics/Matrix;->getValues([F)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    aget p0, p0, v0

    .line 10
    .line 11
    return p0
.end method

.method public getYPos()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/graphics/Matrix;->getValues([F)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x5

    .line 9
    aget p0, p0, v0

    .line 10
    .line 11
    return p0
.end method

.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->n0:Landroid/animation/AnimatorSet;

    .line 3
    .line 4
    return-void
.end method

.method public final onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->b:Landroid/graphics/drawable/BitmapDrawable;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->setMatrix(Landroid/graphics/Matrix;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->b:Landroid/graphics/drawable/BitmapDrawable;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/BitmapDrawable;->draw(Landroid/graphics/Canvas;)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->d0:I

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/16 v0, 0xcc

    .line 26
    .line 27
    const/16 v1, 0xff

    .line 28
    .line 29
    invoke-virtual {p1, v0, v1, v1, v1}, Landroid/graphics/Canvas;->drawARGB(IIII)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->d:Landroid/graphics/Path;

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e:Landroid/graphics/Rect;

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/PanningZoomView;->b(Landroid/graphics/Rect;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->b:Landroid/graphics/drawable/BitmapDrawable;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_1

    .line 56
    .line 57
    iget-object v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->b0:Landroid/graphics/Rect;

    .line 58
    .line 59
    iget-object p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->c:Landroid/graphics/Paint;

    .line 60
    .line 61
    invoke-virtual {p1, v1, v0, v2, p0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    return-void
.end method

.method public final onMeasure(II)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Landroid/graphics/Rect;

    .line 5
    .line 6
    iget p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->U:I

    .line 7
    .line 8
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->W:I

    .line 9
    .line 10
    iget v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->V:I

    .line 11
    .line 12
    iget v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->a0:I

    .line 13
    .line 14
    invoke-direct {p1, p2, v0, v1, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->b0:Landroid/graphics/Rect;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/PanningZoomView;->d()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->l0:I

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->m0:I

    .line 33
    .line 34
    iget p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f:I

    .line 35
    .line 36
    if-lez p1, :cond_3

    .line 37
    .line 38
    iget p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->g:I

    .line 39
    .line 40
    if-lez p1, :cond_3

    .line 41
    .line 42
    iget-boolean p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->c0:Z

    .line 43
    .line 44
    if-nez p1, :cond_1

    .line 45
    .line 46
    iget p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->Q:I

    .line 47
    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    iget p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->T:I

    .line 51
    .line 52
    if-nez p1, :cond_1

    .line 53
    .line 54
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    iput p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->Q:I

    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iput p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->T:I

    .line 65
    .line 66
    :cond_1
    iget-boolean p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->c0:Z

    .line 67
    .line 68
    if-nez p1, :cond_3

    .line 69
    .line 70
    iget p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->x:F

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/PanningZoomView;->c()V

    .line 73
    .line 74
    .line 75
    iget p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->x:F

    .line 76
    .line 77
    cmpl-float p1, p1, p2

    .line 78
    .line 79
    if-eqz p1, :cond_2

    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 82
    .line 83
    .line 84
    :cond_2
    iget p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->l0:I

    .line 85
    .line 86
    int-to-float p1, p1

    .line 87
    iget p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f:I

    .line 88
    .line 89
    int-to-float p2, p2

    .line 90
    div-float/2addr p1, p2

    .line 91
    iget p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->m0:I

    .line 92
    .line 93
    int-to-float p2, p2

    .line 94
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->g:I

    .line 95
    .line 96
    int-to-float v0, v0

    .line 97
    div-float/2addr p2, v0

    .line 98
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->H:F

    .line 99
    .line 100
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    iget-object p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 109
    .line 110
    invoke-virtual {p2, p1, p1}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 111
    .line 112
    .line 113
    const/high16 v0, 0x3f800000    # 1.0f

    .line 114
    .line 115
    iput v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k0:F

    .line 116
    .line 117
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->m0:I

    .line 118
    .line 119
    int-to-float v0, v0

    .line 120
    iget v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->g:I

    .line 121
    .line 122
    int-to-float v1, v1

    .line 123
    mul-float/2addr v1, p1

    .line 124
    sub-float/2addr v0, v1

    .line 125
    iget v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->l0:I

    .line 126
    .line 127
    int-to-float v1, v1

    .line 128
    iget v2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f:I

    .line 129
    .line 130
    int-to-float v2, v2

    .line 131
    mul-float/2addr p1, v2

    .line 132
    sub-float/2addr v1, p1

    .line 133
    const/high16 p1, 0x40000000    # 2.0f

    .line 134
    .line 135
    div-float/2addr v0, p1

    .line 136
    iput v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->g0:F

    .line 137
    .line 138
    div-float/2addr v1, p1

    .line 139
    iput v1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->h0:F

    .line 140
    .line 141
    invoke-virtual {p2, v1, v0}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 142
    .line 143
    .line 144
    iget p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->l0:I

    .line 145
    .line 146
    int-to-float p2, p2

    .line 147
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->h0:F

    .line 148
    .line 149
    mul-float/2addr v0, p1

    .line 150
    sub-float/2addr p2, v0

    .line 151
    iput p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->j0:F

    .line 152
    .line 153
    iget p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->m0:I

    .line 154
    .line 155
    int-to-float p2, p2

    .line 156
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->g0:F

    .line 157
    .line 158
    mul-float/2addr v0, p1

    .line 159
    sub-float/2addr p2, v0

    .line 160
    iput p2, p0, Lcom/apple/android/music/common/views/PanningZoomView;->i0:F

    .line 161
    .line 162
    const/4 p1, 0x0

    .line 163
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/PanningZoomView;->a(Z)V

    .line 164
    .line 165
    .line 166
    :cond_3
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->c0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->n0:Landroid/animation/AnimatorSet;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    :goto_0
    return v1

    .line 19
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->l:Landroid/view/ScaleGestureDetector;

    .line 20
    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Landroid/view/ScaleGestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 24
    .line 25
    .line 26
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    and-int/lit16 v0, v0, 0xff

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    if-eqz v0, :cond_b

    .line 34
    .line 35
    const/4 v3, -0x1

    .line 36
    if-eq v0, v2, :cond_a

    .line 37
    .line 38
    const/4 v4, 0x2

    .line 39
    if-eq v0, v4, :cond_8

    .line 40
    .line 41
    const/4 v4, 0x3

    .line 42
    if-eq v0, v4, :cond_7

    .line 43
    .line 44
    const/4 v3, 0x6

    .line 45
    if-eq v0, v3, :cond_4

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    const v3, 0xff00

    .line 53
    .line 54
    .line 55
    and-int/2addr v0, v3

    .line 56
    shr-int/lit8 v0, v0, 0x8

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    iget v4, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k:I

    .line 63
    .line 64
    if-ne v3, v4, :cond_6

    .line 65
    .line 66
    if-nez v0, :cond_5

    .line 67
    .line 68
    move v1, v2

    .line 69
    :cond_5
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iput v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->h:F

    .line 74
    .line 75
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iput v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->j:F

    .line 80
    .line 81
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    iput p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k:I

    .line 86
    .line 87
    :cond_6
    :goto_1
    return v2

    .line 88
    :cond_7
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k:I

    .line 89
    .line 90
    return v2

    .line 91
    :cond_8
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k:I

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->l:Landroid/view/ScaleGestureDetector;

    .line 106
    .line 107
    if-eqz v0, :cond_9

    .line 108
    .line 109
    invoke-virtual {v0}, Landroid/view/ScaleGestureDetector;->isInProgress()Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-nez v0, :cond_9

    .line 114
    .line 115
    iget v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->h:F

    .line 116
    .line 117
    sub-float v0, v3, v0

    .line 118
    .line 119
    iget v4, p0, Lcom/apple/android/music/common/views/PanningZoomView;->j:F

    .line 120
    .line 121
    sub-float v4, p1, v4

    .line 122
    .line 123
    iget-object v5, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 124
    .line 125
    invoke-virtual {v5, v0, v4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/views/PanningZoomView;->a(Z)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 132
    .line 133
    .line 134
    :cond_9
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->h:F

    .line 135
    .line 136
    iput p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->j:F

    .line 137
    .line 138
    return v2

    .line 139
    :cond_a
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k:I

    .line 140
    .line 141
    return v2

    .line 142
    :cond_b
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    iput v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->h:F

    .line 151
    .line 152
    iput v3, p0, Lcom/apple/android/music/common/views/PanningZoomView;->j:F

    .line 153
    .line 154
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    iput p1, p0, Lcom/apple/android/music/common/views/PanningZoomView;->k:I

    .line 159
    .line 160
    return v2
.end method

.method public setScaleFactor(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/graphics/Matrix;->getValues([F)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aput p1, p0, v1

    .line 10
    .line 11
    const/4 v1, 0x4

    .line 12
    aput p1, p0, v1

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Landroid/graphics/Matrix;->setValues([F)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setXPos(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/graphics/Matrix;->getValues([F)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    aput p1, p0, v1

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Landroid/graphics/Matrix;->setValues([F)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setYPos(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/graphics/Matrix;->getValues([F)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x5

    .line 9
    aput p1, p0, v1

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Landroid/graphics/Matrix;->setValues([F)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
