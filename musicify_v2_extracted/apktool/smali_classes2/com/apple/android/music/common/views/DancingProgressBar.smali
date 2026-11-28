.class public Lcom/apple/android/music/common/views/DancingProgressBar;
.super Landroid/view/View;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/views/DancingProgressBar$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/os/Handler;

.field public final b:Landroid/graphics/Paint;

.field public c:I

.field public d:I

.field public final e:[Lcom/apple/android/music/common/views/DancingProgressBar$a;

.field public f:I

.field public g:I

.field public final h:Ljava/util/Random;

.field public j:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/DancingProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/DancingProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance p2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p3

    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p2, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->a:Landroid/os/Handler;

    .line 5
    new-instance p2, Ljava/util/Random;

    invoke-direct {p2}, Ljava/util/Random;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->h:Ljava/util/Random;

    .line 6
    new-instance p2, Landroid/graphics/Paint;

    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->b:Landroid/graphics/Paint;

    const p3, 0x7f060081

    .line 7
    invoke-virtual {p1, p3}, Landroid/content/Context;->getColor(I)I

    move-result p1

    .line 8
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 9
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const/4 p1, 0x4

    .line 10
    new-array p1, p1, [Lcom/apple/android/music/common/views/DancingProgressBar$a;

    iput-object p1, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->e:[Lcom/apple/android/music/common/views/DancingProgressBar$a;

    const/4 p1, 0x0

    .line 11
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->e:[Lcom/apple/android/music/common/views/DancingProgressBar$a;

    array-length p3, p2

    if-ge p1, p3, :cond_0

    .line 12
    new-instance p3, Lcom/apple/android/music/common/views/DancingProgressBar$a;

    invoke-direct {p3, p0}, Lcom/apple/android/music/common/views/DancingProgressBar$a;-><init>(Lcom/apple/android/music/common/views/DancingProgressBar;)V

    aput-object p3, p2, p1

    .line 13
    iget-object p2, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->e:[Lcom/apple/android/music/common/views/DancingProgressBar$a;

    aget-object p2, p2, p1

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->e:[Lcom/apple/android/music/common/views/DancingProgressBar$a;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    if-ge v2, v0, :cond_1

    .line 7
    .line 8
    aget-object v3, p0, v2

    .line 9
    .line 10
    iput-boolean v1, v3, Lcom/apple/android/music/common/views/DancingProgressBar$a;->c:Z

    .line 11
    .line 12
    iput-boolean v1, v3, Lcom/apple/android/music/common/views/DancingProgressBar$a;->b:Z

    .line 13
    .line 14
    iput v1, v3, Lcom/apple/android/music/common/views/DancingProgressBar$a;->a:I

    .line 15
    .line 16
    iget-object v3, v3, Lcom/apple/android/music/common/views/DancingProgressBar$a;->d:Landroid/animation/ValueAnimator;

    .line 17
    .line 18
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->cancel()V

    .line 25
    .line 26
    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public final b()V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->j:Z

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->e:[Lcom/apple/android/music/common/views/DancingProgressBar$a;

    .line 5
    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v3, v1, :cond_1

    .line 10
    .line 11
    aget-object v4, p0, v3

    .line 12
    .line 13
    iput-boolean v0, v4, Lcom/apple/android/music/common/views/DancingProgressBar$a;->c:Z

    .line 14
    .line 15
    iput-boolean v2, v4, Lcom/apple/android/music/common/views/DancingProgressBar$a;->b:Z

    .line 16
    .line 17
    iget-object v5, v4, Lcom/apple/android/music/common/views/DancingProgressBar$a;->e:Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 18
    .line 19
    iget-object v6, v5, Lcom/apple/android/music/common/views/DancingProgressBar;->h:Ljava/util/Random;

    .line 20
    .line 21
    invoke-virtual {v6}, Ljava/util/Random;->nextFloat()F

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    iget v7, v5, Lcom/apple/android/music/common/views/DancingProgressBar;->c:I

    .line 26
    .line 27
    int-to-float v8, v7

    .line 28
    iget v5, v5, Lcom/apple/android/music/common/views/DancingProgressBar;->d:I

    .line 29
    .line 30
    int-to-float v5, v5

    .line 31
    mul-float/2addr v5, v6

    .line 32
    add-float/2addr v5, v8

    .line 33
    float-to-int v5, v5

    .line 34
    iget-object v6, v4, Lcom/apple/android/music/common/views/DancingProgressBar$a;->d:Landroid/animation/ValueAnimator;

    .line 35
    .line 36
    filled-new-array {v7, v5}, [I

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v6, v5}, Landroid/animation/ValueAnimator;->setIntValues([I)V

    .line 41
    .line 42
    .line 43
    iget-object v4, v4, Lcom/apple/android/music/common/views/DancingProgressBar$a;->d:Landroid/animation/ValueAnimator;

    .line 44
    .line 45
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-nez v5, :cond_0

    .line 50
    .line 51
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->start()V

    .line 52
    .line 53
    .line 54
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    return-void
.end method

.method public final c()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f0700de

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->g:I

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const v1, 0x7f0700df

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->f:I

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    int-to-float v0, v0

    .line 40
    const v1, 0x3dcccccd    # 0.1f

    .line 41
    .line 42
    .line 43
    mul-float/2addr v0, v1

    .line 44
    float-to-int v0, v0

    .line 45
    iput v0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->c:I

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget v1, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->c:I

    .line 52
    .line 53
    sub-int/2addr v0, v1

    .line 54
    iput v0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->d:I

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->e:[Lcom/apple/android/music/common/views/DancingProgressBar$a;

    .line 57
    .line 58
    array-length v0, p0

    .line 59
    const/4 v1, 0x0

    .line 60
    move v2, v1

    .line 61
    :goto_0
    if-ge v2, v0, :cond_1

    .line 62
    .line 63
    aget-object v3, p0, v2

    .line 64
    .line 65
    iget-boolean v4, v3, Lcom/apple/android/music/common/views/DancingProgressBar$a;->c:Z

    .line 66
    .line 67
    if-nez v4, :cond_0

    .line 68
    .line 69
    iput-boolean v1, v3, Lcom/apple/android/music/common/views/DancingProgressBar$a;->c:Z

    .line 70
    .line 71
    iget-object v4, v3, Lcom/apple/android/music/common/views/DancingProgressBar$a;->e:Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 72
    .line 73
    iget v5, v4, Lcom/apple/android/music/common/views/DancingProgressBar;->c:I

    .line 74
    .line 75
    iput v5, v3, Lcom/apple/android/music/common/views/DancingProgressBar$a;->a:I

    .line 76
    .line 77
    invoke-virtual {v4}, Landroid/view/View;->postInvalidate()V

    .line 78
    .line 79
    .line 80
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->j:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/DancingProgressBar;->c()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/DancingProgressBar;->b()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/DancingProgressBar;->a()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->clearAnimation()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->e:[Lcom/apple/android/music/common/views/DancingProgressBar$a;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    .line 8
    aget-object v4, v0, v2

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    iget v4, v4, Lcom/apple/android/music/common/views/DancingProgressBar$a;->a:I

    .line 15
    .line 16
    sub-int/2addr v5, v4

    .line 17
    iget v4, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->f:I

    .line 18
    .line 19
    add-int/2addr v4, v3

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    int-to-float v8, v3

    .line 25
    int-to-float v9, v5

    .line 26
    int-to-float v10, v4

    .line 27
    int-to-float v11, v6

    .line 28
    iget-object v12, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->b:Landroid/graphics/Paint;

    .line 29
    .line 30
    move-object v7, p1

    .line 31
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 32
    .line 33
    .line 34
    iget p1, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->f:I

    .line 35
    .line 36
    iget v4, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->g:I

    .line 37
    .line 38
    add-int/2addr p1, v4

    .line 39
    add-int/2addr v3, p1

    .line 40
    add-int/lit8 v2, v2, 0x1

    .line 41
    .line 42
    move-object p1, v7

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-object v7, p1

    .line 45
    invoke-super {p0, v7}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/view/View;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/DancingProgressBar;->c()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public setBarColor(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/DancingProgressBar;->b:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
