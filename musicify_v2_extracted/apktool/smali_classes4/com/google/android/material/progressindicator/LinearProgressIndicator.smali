.class public Lcom/google/android/material/progressindicator/LinearProgressIndicator;
.super Lvf/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvf/b<",
        "Lvf/q;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/progressindicator/LinearProgressIndicator;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x7f040377

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/progressindicator/LinearProgressIndicator;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lvf/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance p1, Lvf/k;

    iget-object p2, p0, Lvf/b;->a:Lvf/c;

    check-cast p2, Lvf/q;

    .line 5
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p1, Lvf/h;->a:Lvf/c;

    const/high16 p3, 0x43960000    # 300.0f

    .line 7
    iput p3, p1, Lvf/k;->b:F

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p3

    .line 9
    new-instance v0, Lvf/j;

    .line 10
    iget v1, p2, Lvf/q;->h:I

    if-nez v1, :cond_0

    .line 11
    new-instance v1, Lvf/m;

    invoke-direct {v1, p2}, Lvf/m;-><init>(Lvf/q;)V

    goto :goto_0

    .line 12
    :cond_0
    new-instance v1, Lvf/p;

    invoke-direct {v1, p3, p2}, Lvf/p;-><init>(Landroid/content/Context;Lvf/q;)V

    .line 13
    :goto_0
    invoke-direct {v0, p3, p2}, Lvf/g;-><init>(Landroid/content/Context;Lvf/c;)V

    .line 14
    iput-object p1, v0, Lvf/j;->x:Lvf/k;

    .line 15
    iput-object v1, v0, Lvf/j;->y:Lvf/i;

    .line 16
    iput-object v0, v1, Lvf/i;->a:Lvf/j;

    .line 17
    invoke-virtual {p0, v0}, Lvf/b;->setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p3

    .line 19
    new-instance v0, Lvf/d;

    invoke-direct {v0, p3, p2, p1}, Lvf/d;-><init>(Landroid/content/Context;Lvf/c;Lvf/k;)V

    .line 20
    invoke-virtual {p0, v0}, Lvf/b;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method


# virtual methods
.method public final a(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lvf/b;->a:Lvf/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast v0, Lvf/q;

    .line 6
    .line 7
    iget v0, v0, Lvf/q;->h:I

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-super {p0, p1, p2}, Lvf/b;->a(IZ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public getIndeterminateAnimationType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lvf/b;->a:Lvf/c;

    .line 2
    .line 3
    check-cast p0, Lvf/q;

    .line 4
    .line 5
    iget p0, p0, Lvf/q;->h:I

    .line 6
    .line 7
    return p0
.end method

.method public getIndicatorDirection()I
    .locals 0

    .line 1
    iget-object p0, p0, Lvf/b;->a:Lvf/c;

    .line 2
    .line 3
    check-cast p0, Lvf/q;

    .line 4
    .line 5
    iget p0, p0, Lvf/q;->i:I

    .line 6
    .line 7
    return p0
.end method

.method public getTrackStopIndicatorSize()I
    .locals 0

    .line 1
    iget-object p0, p0, Lvf/b;->a:Lvf/c;

    .line 2
    .line 3
    check-cast p0, Lvf/q;

    .line 4
    .line 5
    iget p0, p0, Lvf/q;->k:I

    .line 6
    .line 7
    return p0
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/view/View;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lvf/b;->a:Lvf/c;

    .line 5
    .line 6
    move-object p2, p1

    .line 7
    check-cast p2, Lvf/q;

    .line 8
    .line 9
    move-object p3, p1

    .line 10
    check-cast p3, Lvf/q;

    .line 11
    .line 12
    iget p3, p3, Lvf/q;->i:I

    .line 13
    .line 14
    const/4 p4, 0x1

    .line 15
    if-eq p3, p4, :cond_2

    .line 16
    .line 17
    sget-object p3, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    if-ne p3, p4, :cond_0

    .line 24
    .line 25
    move-object p3, p1

    .line 26
    check-cast p3, Lvf/q;

    .line 27
    .line 28
    iget p3, p3, Lvf/q;->i:I

    .line 29
    .line 30
    const/4 p5, 0x2

    .line 31
    if-eq p3, p5, :cond_2

    .line 32
    .line 33
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_1

    .line 38
    .line 39
    check-cast p1, Lvf/q;

    .line 40
    .line 41
    iget p0, p1, Lvf/q;->i:I

    .line 42
    .line 43
    const/4 p1, 0x3

    .line 44
    if-ne p0, p1, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 p4, 0x0

    .line 48
    :cond_2
    :goto_0
    iput-boolean p4, p2, Lvf/q;->j:Z

    .line 49
    .line 50
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 6
    .line 7
    .line 8
    move-result p4

    .line 9
    add-int/2addr p4, p3

    .line 10
    sub-int/2addr p1, p4

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 16
    .line 17
    .line 18
    move-result p4

    .line 19
    add-int/2addr p4, p3

    .line 20
    sub-int/2addr p2, p4

    .line 21
    invoke-virtual {p0}, Lvf/b;->getIndeterminateDrawable()Lvf/j;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    const/4 p4, 0x0

    .line 26
    if-eqz p3, :cond_0

    .line 27
    .line 28
    invoke-virtual {p3, p4, p4, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, Lvf/b;->getProgressDrawable()Lvf/d;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, p4, p4, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public setIndeterminateAnimationType(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lvf/b;->a:Lvf/c;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lvf/q;

    .line 5
    .line 6
    iget v1, v1, Lvf/q;->h:I

    .line 7
    .line 8
    if-ne v1, p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Lvf/b;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode."

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_2
    :goto_0
    move-object v1, v0

    .line 33
    check-cast v1, Lvf/q;

    .line 34
    .line 35
    iput p1, v1, Lvf/q;->h:I

    .line 36
    .line 37
    move-object v1, v0

    .line 38
    check-cast v1, Lvf/q;

    .line 39
    .line 40
    invoke-virtual {v1}, Lvf/q;->a()V

    .line 41
    .line 42
    .line 43
    if-nez p1, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0}, Lvf/b;->getIndeterminateDrawable()Lvf/j;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance v1, Lvf/m;

    .line 50
    .line 51
    check-cast v0, Lvf/q;

    .line 52
    .line 53
    invoke-direct {v1, v0}, Lvf/m;-><init>(Lvf/q;)V

    .line 54
    .line 55
    .line 56
    iput-object v1, p1, Lvf/j;->y:Lvf/i;

    .line 57
    .line 58
    iput-object p1, v1, Lvf/i;->a:Lvf/j;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-virtual {p0}, Lvf/b;->getIndeterminateDrawable()Lvf/j;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v1, Lvf/p;

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v0, Lvf/q;

    .line 72
    .line 73
    invoke-direct {v1, v2, v0}, Lvf/p;-><init>(Landroid/content/Context;Lvf/q;)V

    .line 74
    .line 75
    .line 76
    iput-object v1, p1, Lvf/j;->y:Lvf/i;

    .line 77
    .line 78
    iput-object p1, v1, Lvf/i;->a:Lvf/j;

    .line 79
    .line 80
    :goto_1
    invoke-virtual {p0}, Lvf/b;->invalidate()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public varargs setIndicatorColor([I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lvf/b;->setIndicatorColor([I)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lvf/b;->a:Lvf/c;

    .line 5
    .line 6
    check-cast p0, Lvf/q;

    .line 7
    .line 8
    invoke-virtual {p0}, Lvf/q;->a()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setIndicatorDirection(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lvf/b;->a:Lvf/c;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lvf/q;

    .line 5
    .line 6
    iput p1, v1, Lvf/q;->i:I

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Lvf/q;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq p1, v2, :cond_2

    .line 13
    .line 14
    sget-object v3, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-ne v3, v2, :cond_0

    .line 21
    .line 22
    check-cast v0, Lvf/q;

    .line 23
    .line 24
    iget v0, v0, Lvf/q;->i:I

    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    if-eq v0, v3, :cond_2

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    const/4 v0, 0x3

    .line 36
    if-ne p1, v0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v2, 0x0

    .line 40
    :cond_2
    :goto_0
    iput-boolean v2, v1, Lvf/q;->j:Z

    .line 41
    .line 42
    invoke-virtual {p0}, Lvf/b;->invalidate()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public setTrackCornerRadius(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lvf/b;->setTrackCornerRadius(I)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lvf/b;->a:Lvf/c;

    .line 5
    .line 6
    check-cast p1, Lvf/q;

    .line 7
    .line 8
    invoke-virtual {p1}, Lvf/q;->a()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lvf/b;->invalidate()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setTrackStopIndicatorSize(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lvf/b;->a:Lvf/c;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lvf/q;

    .line 5
    .line 6
    iget v1, v1, Lvf/q;->k:I

    .line 7
    .line 8
    if-eq v1, p1, :cond_0

    .line 9
    .line 10
    move-object v1, v0

    .line 11
    check-cast v1, Lvf/q;

    .line 12
    .line 13
    move-object v2, v0

    .line 14
    check-cast v2, Lvf/q;

    .line 15
    .line 16
    iget v2, v2, Lvf/c;->a:I

    .line 17
    .line 18
    invoke-static {p1, v2}, Ljava/lang/Math;->min(II)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, v1, Lvf/q;->k:I

    .line 23
    .line 24
    check-cast v0, Lvf/q;

    .line 25
    .line 26
    invoke-virtual {v0}, Lvf/q;->a()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lvf/b;->invalidate()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method
