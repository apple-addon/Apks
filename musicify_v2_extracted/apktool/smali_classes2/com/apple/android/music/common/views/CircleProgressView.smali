.class public Lcom/apple/android/music/common/views/CircleProgressView;
.super Landroid/view/View;
.source "MusicApp"


# instance fields
.field public a:I

.field public b:I

.field public c:F

.field public final d:Landroid/graphics/Paint;

.field public final e:Landroid/graphics/RectF;

.field public f:F

.field public g:Landroid/animation/ObjectAnimator;

.field public h:Z

.field public j:I

.field public k:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/CircleProgressView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/CircleProgressView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->h:Z

    const/4 v1, 0x0

    .line 5
    iput v1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->j:I

    .line 6
    iput v1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->k:I

    .line 7
    sget-object v2, Lcom/apple/android/music/P0;->c:[I

    invoke-virtual {p1, p2, v2, p3, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f070604

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p2

    float-to-int p2, p2

    const/4 p3, 0x4

    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    int-to-float p2, p2

    iput p2, p0, Lcom/apple/android/music/common/views/CircleProgressView;->f:F

    const/4 p2, 0x2

    .line 9
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_0

    .line 10
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    mul-int/2addr p3, p2

    iput p3, p0, Lcom/apple/android/music/common/views/CircleProgressView;->b:I

    goto :goto_0

    :cond_0
    const/4 p3, 0x3

    .line 11
    invoke-virtual {p1, p3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/apple/android/music/common/views/CircleProgressView;->b:I

    .line 12
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v2, 0x7f060081

    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result p3

    invoke-virtual {p1, v0, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p3

    iput p3, p0, Lcom/apple/android/music/common/views/CircleProgressView;->a:I

    .line 13
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/CircleProgressView;->getPaint()Landroid/graphics/Paint;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->d:Landroid/graphics/Paint;

    .line 16
    iget p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->b:I

    if-nez p1, :cond_1

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->b:I

    .line 18
    :cond_1
    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->e:Landroid/graphics/RectF;

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/CircleProgressView;->getStrokeWidth()F

    move-result p1

    float-to-int p1, p1

    div-int/2addr p1, p2

    .line 20
    iget-object p2, p0, Lcom/apple/android/music/common/views/CircleProgressView;->e:Landroid/graphics/RectF;

    int-to-float p3, p1

    iget v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->b:I

    sub-int/2addr v0, p1

    int-to-float p1, v0

    invoke-virtual {p2, p3, p3, p1, p1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 21
    invoke-virtual {p0, v1}, Landroid/view/View;->setWillNotDraw(Z)V

    return-void
.end method


# virtual methods
.method public getPaint()Landroid/graphics/Paint;
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 8
    .line 9
    .line 10
    iget v1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->a:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/CircleProgressView;->getStrokeWidth()F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-virtual {v0, p0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public final getProgress()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 2
    .line 3
    return p0
.end method

.method public getStrokeWidth()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->f:F

    .line 2
    .line 3
    return p0
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 5
    .line 6
    const/high16 v1, 0x43b40000    # 360.0f

    .line 7
    .line 8
    mul-float/2addr v0, v1

    .line 9
    float-to-int v0, v0

    .line 10
    iget-object v2, p0, Lcom/apple/android/music/common/views/CircleProgressView;->e:Landroid/graphics/RectF;

    .line 11
    .line 12
    int-to-float v4, v0

    .line 13
    const/4 v5, 0x0

    .line 14
    iget-object v6, p0, Lcom/apple/android/music/common/views/CircleProgressView;->d:Landroid/graphics/Paint;

    .line 15
    .line 16
    const/high16 v3, -0x3d4c0000    # -90.0f

    .line 17
    .line 18
    move-object v1, p1

    .line 19
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    cmpl-float v0, v0, v1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 16
    .line 17
    float-to-int v1, v1

    .line 18
    mul-int/lit8 v1, v1, 0x64

    .line 19
    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const v2, 0x7f1407d2

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    goto :goto_0

    .line 36
    :catch_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget p0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 41
    .line 42
    float-to-int p0, p0

    .line 43
    mul-int/lit8 p0, p0, 0x64

    .line 44
    .line 45
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    const v1, 0x7f140244

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1, p0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    :goto_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_0

    .line 65
    .line 66
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 5

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    iget p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->j:I

    .line 5
    .line 6
    iget p2, p0, Lcom/apple/android/music/common/views/CircleProgressView;->k:I

    .line 7
    .line 8
    iget v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->b:I

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iput v1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->b:I

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget v2, p0, Lcom/apple/android/music/common/views/CircleProgressView;->b:I

    .line 23
    .line 24
    sub-int/2addr v1, v2

    .line 25
    div-int/lit8 v1, v1, 0x2

    .line 26
    .line 27
    iput v1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->j:I

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget v2, p0, Lcom/apple/android/music/common/views/CircleProgressView;->b:I

    .line 34
    .line 35
    sub-int/2addr v1, v2

    .line 36
    div-int/lit8 v1, v1, 0x2

    .line 37
    .line 38
    iput v1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->k:I

    .line 39
    .line 40
    iget v3, p0, Lcom/apple/android/music/common/views/CircleProgressView;->j:I

    .line 41
    .line 42
    if-ne p1, v3, :cond_2

    .line 43
    .line 44
    if-ne p2, v1, :cond_2

    .line 45
    .line 46
    if-eq v0, v2, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return-void

    .line 50
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/CircleProgressView;->getStrokeWidth()F

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    float-to-int p1, p1

    .line 55
    div-int/lit8 p1, p1, 0x2

    .line 56
    .line 57
    iget-object p2, p0, Lcom/apple/android/music/common/views/CircleProgressView;->e:Landroid/graphics/RectF;

    .line 58
    .line 59
    iget v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->j:I

    .line 60
    .line 61
    add-int v1, p1, v0

    .line 62
    .line 63
    int-to-float v1, v1

    .line 64
    iget v2, p0, Lcom/apple/android/music/common/views/CircleProgressView;->k:I

    .line 65
    .line 66
    add-int v3, p1, v2

    .line 67
    .line 68
    int-to-float v3, v3

    .line 69
    iget p0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->b:I

    .line 70
    .line 71
    sub-int v4, p0, p1

    .line 72
    .line 73
    add-int/2addr v4, v0

    .line 74
    int-to-float v0, v4

    .line 75
    sub-int/2addr p0, p1

    .line 76
    add-int/2addr p0, v2

    .line 77
    int-to-float p0, p0

    .line 78
    invoke-virtual {p2, v1, v3, v0, p0}, Landroid/graphics/RectF;->set(FFFF)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public setIsAnimated(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->h:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setProgress(F)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->h:Z

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->g:Landroid/animation/ObjectAnimator;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/animation/Animator;->end()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    new-array v1, v1, [F

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    aput v0, v1, v2

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    aput p1, v1, v0

    .line 29
    .line 30
    const-string v0, "sweepAngle"

    .line 31
    .line 32
    invoke-static {p0, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->g:Landroid/animation/ObjectAnimator;

    .line 37
    .line 38
    const-wide/16 v1, 0x2ee

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->g:Landroid/animation/ObjectAnimator;

    .line 44
    .line 45
    new-instance v1, Landroid/view/animation/CycleInterpolator;

    .line 46
    .line 47
    iget v2, p0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 48
    .line 49
    sub-float v2, p1, v2

    .line 50
    .line 51
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    invoke-direct {v1, v2}, Landroid/view/animation/CycleInterpolator;-><init>(F)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->g:Landroid/animation/ObjectAnimator;

    .line 62
    .line 63
    new-instance v1, Lcom/apple/android/music/common/views/CircleProgressView$a;

    .line 64
    .line 65
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/common/views/CircleProgressView$a;-><init>(Lcom/apple/android/music/common/views/CircleProgressView;F)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->g:Landroid/animation/ObjectAnimator;

    .line 72
    .line 73
    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    const/high16 v0, 0x3f800000    # 1.0f

    .line 78
    .line 79
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    iput p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 84
    .line 85
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public setStrokeWith(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->f:F

    .line 2
    .line 3
    return-void
.end method

.method public setTintColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/views/CircleProgressView;->a:I

    .line 2
    .line 3
    const v0, 0x3ecccccd    # 0.4f

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/views/CircleProgressView;->d:Landroid/graphics/Paint;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
