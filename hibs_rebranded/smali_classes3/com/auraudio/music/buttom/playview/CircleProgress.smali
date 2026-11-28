.class public Lcom/auraudio/music/buttom/playview/CircleProgress;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/buttom/playview/CircleProgress$b;,
        Lcom/auraudio/music/buttom/playview/CircleProgress$a;
    }
.end annotation


# static fields
.field public static final g:I = 0x64

.field public static final h:I = 0xa

.field public static final i:I = -0x3400

.field public static final j:Z = true

.field public static final k:I


# instance fields
.field public a:Lcom/auraudio/music/buttom/playview/CircleProgress$b;

.field public b:I

.field public c:I

.field public d:I

.field public e:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

.field public f:Landroid/graphics/drawable/Drawable;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/buttom/playview/CircleProgress;->c()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 3
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/buttom/playview/CircleProgress;->c()V

    .line 5
    sget-object v0, Lcom/auraudio/music/R$styleable;->CircleProgressBar:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x4

    const/16 v0, 0x64

    .line 6
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    iput p2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->b:I

    const/4 p2, 0x3

    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    const/4 v1, 0x2

    const/16 v2, 0xa

    .line 8
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$b;

    invoke-virtual {v2, p2}, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->b(Z)V

    if-nez p2, :cond_0

    .line 10
    iget-object p2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$b;

    invoke-virtual {p2, v1}, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->d(I)V

    :cond_0
    const/16 p2, -0x3400

    .line 11
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "paintColor = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, ""

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$b;

    invoke-virtual {v0, p2}, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->c(I)V

    .line 14
    iget-object p2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$b;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    iput v0, p2, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->c:I

    .line 15
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/buttom/playview/CircleProgress;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/buttom/playview/CircleProgress;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->b:I

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public final c()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/buttom/playview/CircleProgress$b;-><init>(Lcom/auraudio/music/buttom/playview/CircleProgress;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$b;

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/auraudio/music/buttom/playview/CircleProgress$a;-><init>(Lcom/auraudio/music/buttom/playview/CircleProgress;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->e:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 14
    .line 15
    const/16 v0, 0x64

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->b:I

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->c:I

    .line 21
    .line 22
    iput v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->d:I

    .line 23
    .line 24
    return-void
.end method

.method public d(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->e:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->b(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->e:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->c()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public declared-synchronized getMainProgress()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public declared-synchronized getSubProgress()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->f:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$b;

    .line 9
    .line 10
    iget-object v2, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->a:Landroid/graphics/RectF;

    .line 11
    .line 12
    iget-boolean v5, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->b:Z

    .line 13
    .line 14
    iget-object v6, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->i:Landroid/graphics/Paint;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const/high16 v4, 0x43b40000    # 360.0f

    .line 18
    .line 19
    move-object v1, p1

    .line 20
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->d:I

    .line 24
    .line 25
    int-to-float v0, v0

    .line 26
    iget v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->b:I

    .line 27
    .line 28
    int-to-float v1, v1

    .line 29
    div-float/2addr v0, v1

    .line 30
    const/high16 v1, 0x43b40000    # 360.0f

    .line 31
    .line 32
    mul-float v5, v0, v1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$b;

    .line 35
    .line 36
    iget-object v3, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->a:Landroid/graphics/RectF;

    .line 37
    .line 38
    iget v2, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->f:I

    .line 39
    .line 40
    int-to-float v4, v2

    .line 41
    iget-boolean v6, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->b:Z

    .line 42
    .line 43
    iget-object v7, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->h:Landroid/graphics/Paint;

    .line 44
    .line 45
    move-object v2, p1

    .line 46
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 47
    .line 48
    .line 49
    iget v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->c:I

    .line 50
    .line 51
    int-to-float v0, v0

    .line 52
    iget v2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->b:I

    .line 53
    .line 54
    int-to-float v2, v2

    .line 55
    div-float/2addr v0, v2

    .line 56
    mul-float v5, v0, v1

    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$b;

    .line 59
    .line 60
    iget-object v3, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->a:Landroid/graphics/RectF;

    .line 61
    .line 62
    iget v1, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->f:I

    .line 63
    .line 64
    int-to-float v4, v1

    .line 65
    iget-boolean v6, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->b:Z

    .line 66
    .line 67
    iget-object v7, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->g:Landroid/graphics/Paint;

    .line 68
    .line 69
    move-object v2, p1

    .line 70
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public onMeasure(II)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->f:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getMinimumWidth()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->f:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getMinimumHeight()I

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-static {v0, p1}, Landroid/view/View;->resolveSize(II)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-static {v0, p2}, Landroid/view/View;->resolveSize(II)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$b;

    .line 5
    .line 6
    invoke-virtual {p3, p1, p2}, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->a(II)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public declared-synchronized setMainProgress(I)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->c:I

    .line 3
    .line 4
    if-gez p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->c:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    iget p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->c:I

    .line 13
    .line 14
    iget v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->b:I

    .line 15
    .line 16
    if-le p1, v0, :cond_1

    .line 17
    .line 18
    iput v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->c:I

    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :goto_1
    monitor-exit p0

    .line 26
    throw p1
.end method

.method public setMaxProgtess(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->b:I

    .line 2
    .line 3
    return-void
.end method

.method public declared-synchronized setSubProgress(I)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->d:I

    .line 3
    .line 4
    if-gez p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->d:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    iget p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->d:I

    .line 13
    .line 14
    iget v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->b:I

    .line 15
    .line 16
    if-le p1, v0, :cond_1

    .line 17
    .line 18
    iput v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress;->d:I

    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :goto_1
    monitor-exit p0

    .line 26
    throw p1
.end method
