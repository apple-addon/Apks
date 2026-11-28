.class public abstract Lׅ/pg;
.super Lcom/maxmpz/widget/base/NonOverlappingView;
.source "_"

# interfaces
.implements Lׅ/fm1;
.implements Lׅ/hm1;


# instance fields
.field public A:Landroid/graphics/drawable/Drawable;

.field public B:Lׅ/og;

.field public H:Z

.field public K:F

.field public P:Z

.field public x:Landroid/graphics/drawable/Drawable;

.field public y:Z

.field public Р:Z


# virtual methods
.method public I0(Lׅ/nm1;IZ)V
    .locals 5

    .line 1
    iget-object p1, p1, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/og;

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    iput-boolean p2, p0, Lׅ/pg;->P:Z

    .line 7
    .line 8
    if-eqz p1, :cond_5

    .line 9
    .line 10
    const/4 p3, 0x1

    .line 11
    iput-boolean p3, p0, Lׅ/pg;->y:Z

    .line 12
    .line 13
    iput-object p1, p0, Lׅ/pg;->B:Lׅ/og;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lׅ/pg;->A:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    iget-object p1, p1, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    sget-object v2, Lׅ/ng;->x:Lׅ/bg;

    .line 24
    .line 25
    if-eq p1, v2, :cond_2

    .line 26
    .line 27
    if-eq p1, v1, :cond_2

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    if-ne v3, v4, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iput-object p1, p0, Lׅ/pg;->x:Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iput-boolean p3, p0, Lׅ/pg;->P:Z

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    :goto_0
    iput-object v2, p0, Lׅ/pg;->x:Landroid/graphics/drawable/Drawable;

    .line 64
    .line 65
    move-object p1, v2

    .line 66
    :goto_1
    if-eqz v1, :cond_4

    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 69
    .line 70
    .line 71
    move-result p3

    .line 72
    const/16 v0, 0xff

    .line 73
    .line 74
    if-eq p3, v0, :cond_3

    .line 75
    .line 76
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    sget-object p3, Lׅ/ox0;->В:Lׅ/bg;

    .line 85
    .line 86
    if-eq p1, p3, :cond_4

    .line 87
    .line 88
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 89
    .line 90
    .line 91
    :cond_4
    :goto_2
    const/4 p1, 0x0

    .line 92
    iput p1, p0, Lׅ/pg;->K:F

    .line 93
    .line 94
    iput-boolean p2, p0, Lׅ/pg;->y:Z

    .line 95
    .line 96
    :cond_5
    return-void
.end method

.method public Q(Lׅ/nm1;ZII)V
    .locals 4

    .line 1
    iget-object p1, p0, Lׅ/pg;->B:Lׅ/og;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lׅ/pg;->y:Z

    .line 8
    .line 9
    iget-object p3, p0, Lׅ/pg;->x:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    const/4 v0, 0x0

    .line 13
    const/16 v1, 0xff

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    sget-object p2, Lׅ/ng;->x:Lׅ/bg;

    .line 18
    .line 19
    if-eq p3, p2, :cond_3

    .line 20
    .line 21
    iput-boolean p1, p0, Lׅ/pg;->H:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-super {p0, p3}, Lcom/maxmpz/widget/base/NonOverlappingView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 40
    .line 41
    .line 42
    iput-object p3, p0, Lׅ/pg;->A:Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    invoke-virtual {p0, p1, p2, v3, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 45
    .line 46
    .line 47
    iput-boolean p4, p0, Lׅ/pg;->H:Z

    .line 48
    .line 49
    if-eqz p3, :cond_3

    .line 50
    .line 51
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eq p1, v1, :cond_3

    .line 56
    .line 57
    invoke-virtual {p3, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object p1, p0, Lׅ/pg;->A:Landroid/graphics/drawable/Drawable;

    .line 62
    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 66
    .line 67
    .line 68
    :cond_2
    if-eqz p3, :cond_3

    .line 69
    .line 70
    sget-object p1, Lׅ/ng;->x:Lׅ/bg;

    .line 71
    .line 72
    if-eq p3, p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p3, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    :goto_0
    iput-boolean p4, p0, Lׅ/pg;->y:Z

    .line 78
    .line 79
    iput-object v0, p0, Lׅ/pg;->x:Landroid/graphics/drawable/Drawable;

    .line 80
    .line 81
    iput-object v0, p0, Lׅ/pg;->B:Lׅ/og;

    .line 82
    .line 83
    return-void
.end method

.method public W0(Lׅ/nm1;F)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/pg;->B:Lׅ/og;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 7
    .line 8
    cmpl-float v0, p2, p1

    .line 9
    .line 10
    if-lez v0, :cond_1

    .line 11
    .line 12
    const/high16 p2, 0x3f800000    # 1.0f

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    cmpg-float v0, p2, p1

    .line 17
    .line 18
    if-gez v0, :cond_2

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    :cond_2
    :goto_0
    iput p2, p0, Lׅ/pg;->K:F

    .line 22
    .line 23
    iget-boolean p1, p0, Lׅ/pg;->P:Z

    .line 24
    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 28
    .line 29
    .line 30
    :cond_3
    :goto_1
    return-void
.end method

.method public c()Lׅ/og;
    .locals 2

    .line 1
    new-instance v0, Lׅ/og;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/pg;->A:Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    iput-object v1, v0, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/pg;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/View;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public l0(Lׅ/nm1;ILandroid/util/AttributeSet;IIILׅ/nm1;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p6

    .line 5
    sget-object v0, Lׅ/m91;->x:[I

    .line 6
    .line 7
    invoke-virtual {p6, p3, v0, p4, p5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v6, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v3, p1

    .line 14
    move v5, p2

    .line 15
    move-object v4, p7

    .line 16
    invoke-virtual/range {v1 .. v6}, Lׅ/pg;->с(Landroid/content/res/TypedArray;Lׅ/nm1;Lׅ/nm1;II)Lׅ/og;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public o()Lׅ/og;
    .locals 1

    .line 1
    new-instance v0, Lׅ/og;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lׅ/pg;->B:Lׅ/og;

    .line 10
    .line 11
    if-eqz v2, :cond_3

    .line 12
    .line 13
    const/high16 v2, 0x437f0000    # 255.0f

    .line 14
    .line 15
    iget v3, p0, Lׅ/pg;->K:F

    .line 16
    .line 17
    mul-float v3, v3, v2

    .line 18
    .line 19
    const/high16 v2, 0x3f000000    # 0.5f

    .line 20
    .line 21
    add-float/2addr v3, v2

    .line 22
    float-to-int v2, v3

    .line 23
    rsub-int v3, v2, 0xff

    .line 24
    .line 25
    iget-object v4, p0, Lׅ/pg;->x:Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    iget-object v5, p0, Lׅ/pg;->A:Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    sget-object v6, Lׅ/ng;->x:Lׅ/bg;

    .line 30
    .line 31
    const/4 v7, 0x1

    .line 32
    const/4 v8, 0x0

    .line 33
    if-ne v4, v6, :cond_0

    .line 34
    .line 35
    if-eqz v5, :cond_3

    .line 36
    .line 37
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/16 v1, 0xff

    .line 42
    .line 43
    if-eq v0, v1, :cond_3

    .line 44
    .line 45
    iput-boolean v7, p0, Lׅ/pg;->y:Z

    .line 46
    .line 47
    invoke-virtual {v5, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 48
    .line 49
    .line 50
    iput-boolean v8, p0, Lׅ/pg;->y:Z

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    if-eqz v4, :cond_2

    .line 54
    .line 55
    iput-boolean v7, p0, Lׅ/pg;->y:Z

    .line 56
    .line 57
    invoke-virtual {v4, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 58
    .line 59
    .line 60
    iget-boolean v2, p0, Lׅ/pg;->Р:Z

    .line 61
    .line 62
    if-eqz v2, :cond_1

    .line 63
    .line 64
    iput-boolean v8, p0, Lׅ/pg;->Р:Z

    .line 65
    .line 66
    invoke-virtual {v4, v8, v8, v1, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 67
    .line 68
    .line 69
    :cond_1
    iput-boolean v8, p0, Lׅ/pg;->y:Z

    .line 70
    .line 71
    invoke-virtual {v4, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    if-eqz v5, :cond_3

    .line 75
    .line 76
    iput-boolean v7, p0, Lׅ/pg;->y:Z

    .line 77
    .line 78
    invoke-virtual {v5, v3}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 79
    .line 80
    .line 81
    iput-boolean v8, p0, Lׅ/pg;->y:Z

    .line 82
    .line 83
    :cond_3
    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/pg;->Р:Z

    .line 3
    .line 4
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final requestLayout()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/pg;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/view/View;->requestLayout()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/NonOverlappingView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/pg;->A:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    return-void
.end method

.method public о(Lׅ/og;Lׅ/og;)V
    .locals 0

    .line 1
    iget-object p2, p2, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iput-object p2, p1, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    return-void
.end method

.method public final с(Landroid/content/res/TypedArray;Lׅ/nm1;Lׅ/nm1;II)Lׅ/og;
    .locals 2

    .line 1
    iget-object v0, p2, Lׅ/nm1;->С:Lׅ/nm1;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/og;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/pg;->c()Lׅ/og;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, v0, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 14
    .line 15
    :cond_0
    iget v0, p2, Lׅ/nm1;->о:I

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const v0, 0x7f0d0133

    .line 20
    .line 21
    .line 22
    if-ne p4, v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {p0}, Lׅ/pg;->o()Lׅ/og;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz p3, :cond_2

    .line 30
    .line 31
    iget-object p3, p3, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p3, Lׅ/og;

    .line 34
    .line 35
    if-eqz p3, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0, v1, p3}, Lׅ/pg;->о(Lׅ/og;Lׅ/og;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    :goto_0
    iput-object v1, p2, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 41
    .line 42
    invoke-virtual {p1, p5}, Landroid/content/res/TypedArray;->getType(I)I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    const/16 p3, 0x10

    .line 47
    .line 48
    const/4 p4, 0x0

    .line 49
    if-lt p2, p3, :cond_3

    .line 50
    .line 51
    const/16 p3, 0x1f

    .line 52
    .line 53
    if-gt p2, p3, :cond_3

    .line 54
    .line 55
    const/4 p3, 0x0

    .line 56
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 57
    .line 58
    .line 59
    move-result p3

    .line 60
    if-nez p3, :cond_3

    .line 61
    .line 62
    iput-object p4, v1, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 63
    .line 64
    return-object v1

    .line 65
    :cond_3
    if-eqz p2, :cond_4

    .line 66
    .line 67
    invoke-virtual {p1, p5}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, v1, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_4
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 75
    .line 76
    const/16 p3, 0x16

    .line 77
    .line 78
    if-lt p2, p3, :cond_5

    .line 79
    .line 80
    invoke-virtual {p1, p5}, Landroid/content/res/TypedArray;->hasValueOrEmpty(I)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_5

    .line 85
    .line 86
    iput-object p4, v1, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_5
    iget-object p1, v1, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 90
    .line 91
    if-nez p1, :cond_6

    .line 92
    .line 93
    sget-object p1, Lׅ/ng;->x:Lׅ/bg;

    .line 94
    .line 95
    iput-object p1, v1, Lׅ/og;->В:Landroid/graphics/drawable/Drawable;

    .line 96
    .line 97
    :cond_6
    return-object v1
.end method
