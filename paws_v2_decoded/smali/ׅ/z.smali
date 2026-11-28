.class public abstract Lׅ/z;
.super Lׅ/gn1;
.source "_"

# interfaces
.implements Lׅ/p51;
.implements Lׅ/v;


# instance fields
.field public a:I

.field public b:F

.field public d:I

.field public e:F

.field public f:Z


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/base/FastLayout;)V
    .locals 5

    .line 1
    new-instance v0, Lׅ/d0;

    .line 2
    .line 3
    new-instance v1, Lׅ/w;

    .line 4
    .line 5
    new-instance v2, Lׅ/qo;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-direct {v2, v3}, Lׅ/qo;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v4}, Lׅ/w;-><init>(Lׅ/qo;Lׅ/v;Z)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v1}, Lׅ/m0;-><init>(Lׅ/r61;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0, p1, v4, v0}, Lׅ/gn1;-><init>(Landroid/view/View;ZLׅ/m0;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lׅ/gn1;->A:Lׅ/m0;

    .line 26
    .line 27
    check-cast v0, Lׅ/d0;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/m0;->B:Lׅ/r61;

    .line 30
    .line 31
    check-cast v0, Lׅ/w;

    .line 32
    .line 33
    iput-object p0, v0, Lׅ/w;->A:Lׅ/v;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput p1, p0, Lׅ/z;->d:I

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/z;->a:I

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/z;->i()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final H()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/z;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public final O()V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/z;->a:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/z;->d:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    sub-int/2addr v1, v2

    .line 7
    const/4 v3, 0x0

    .line 8
    iget-object v4, p0, Lׅ/gn1;->X:Landroid/graphics/PointF;

    .line 9
    .line 10
    const/high16 v5, 0x3f800000    # 1.0f

    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    iget v1, v4, Landroid/graphics/PointF;->x:F

    .line 16
    .line 17
    cmpl-float v7, v1, v3

    .line 18
    .line 19
    if-ltz v7, :cond_0

    .line 20
    .line 21
    cmpg-float v7, v1, v5

    .line 22
    .line 23
    if-gtz v7, :cond_0

    .line 24
    .line 25
    const/16 v1, 0x10

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    cmpg-float v1, v1, v3

    .line 29
    .line 30
    if-gez v1, :cond_1

    .line 31
    .line 32
    const/16 v1, 0x24

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v1, 0x0

    .line 36
    :goto_0
    if-nez v0, :cond_3

    .line 37
    .line 38
    iget v0, v4, Landroid/graphics/PointF;->x:F

    .line 39
    .line 40
    cmpl-float v7, v0, v5

    .line 41
    .line 42
    if-lez v7, :cond_2

    .line 43
    .line 44
    const/4 v2, 0x2

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    cmpl-float v3, v0, v3

    .line 47
    .line 48
    if-ltz v3, :cond_3

    .line 49
    .line 50
    cmpg-float v0, v0, v5

    .line 51
    .line 52
    if-gtz v0, :cond_3

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    move v2, v1

    .line 56
    :goto_1
    iput v2, p0, Lׅ/gn1;->y:I

    .line 57
    .line 58
    and-int/lit8 v0, v2, 0x22

    .line 59
    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    iget v0, v4, Landroid/graphics/PointF;->x:F

    .line 63
    .line 64
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iput v0, p0, Lׅ/gn1;->K:I

    .line 69
    .line 70
    return-void

    .line 71
    :cond_4
    iput v6, p0, Lׅ/gn1;->K:I

    .line 72
    .line 73
    return-void
.end method

.method public final P()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final X()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/z;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public Y0(IZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final i()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/gn1;->X:Landroid/graphics/PointF;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/PointF;->x:F

    .line 4
    .line 5
    iget v1, p0, Lׅ/z;->a:I

    .line 6
    .line 7
    int-to-float v1, v1

    .line 8
    iget v2, p0, Lׅ/z;->b:F

    .line 9
    .line 10
    mul-float v1, v1, v2

    .line 11
    .line 12
    sub-float/2addr v0, v1

    .line 13
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    neg-int v0, v0

    .line 18
    const/4 v1, 0x1

    .line 19
    iput-boolean v1, p0, Lׅ/gn1;->P:Z

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {v1, v0, v2}, Landroid/view/View;->scrollTo(II)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Lׅ/gn1;->P:Z

    .line 32
    .line 33
    return-void
.end method

.method public final j(FFZ)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/gn1;->X:Landroid/graphics/PointF;

    .line 2
    .line 3
    iget p2, p1, Landroid/graphics/PointF;->x:F

    .line 4
    .line 5
    iget p3, p0, Lׅ/z;->a:I

    .line 6
    .line 7
    int-to-float p3, p3

    .line 8
    iget v0, p0, Lׅ/z;->b:F

    .line 9
    .line 10
    mul-float p3, p3, v0

    .line 11
    .line 12
    sub-float/2addr p2, p3

    .line 13
    invoke-static {p2}, Lkotlin/math/MathKt;->А(F)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    neg-int p2, p2

    .line 18
    iget p1, p1, Landroid/graphics/PointF;->x:F

    .line 19
    .line 20
    iget p3, p0, Lׅ/z;->b:F

    .line 21
    .line 22
    div-float/2addr p1, p3

    .line 23
    iput p1, p0, Lׅ/z;->e:F

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    iput-boolean p1, p0, Lׅ/gn1;->P:Z

    .line 27
    .line 28
    iget-object p1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->scrollTo(II)V

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    iput-boolean p1, p0, Lׅ/gn1;->P:Z

    .line 39
    .line 40
    iget p1, p0, Lׅ/gn1;->K:I

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    iget p2, p0, Lׅ/gn1;->y:I

    .line 45
    .line 46
    and-int/lit8 p3, p2, 0x20

    .line 47
    .line 48
    if-nez p3, :cond_0

    .line 49
    .line 50
    and-int/lit8 p2, p2, 0x2

    .line 51
    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/gn1;->a(I)V

    .line 55
    .line 56
    .line 57
    :cond_1
    return-void
.end method

.method public final o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p9}, Lׅ/gn1;->onLayoutChange(Landroid/view/View;IIIIIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Lׅ/gn1;->B:Landroid/view/View;

    .line 6
    .line 7
    check-cast p2, Landroid/view/ViewGroup;

    .line 8
    .line 9
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    iput p3, p1, Lׅ/z;->d:I

    .line 14
    .line 15
    const/4 p4, 0x0

    .line 16
    if-lez p3, :cond_0

    .line 17
    .line 18
    invoke-virtual {p2, p4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result p4

    .line 26
    :cond_0
    int-to-float p2, p4

    .line 27
    iput p2, p1, Lׅ/z;->b:F

    .line 28
    .line 29
    iget-boolean p2, p1, Lׅ/z;->f:Z

    .line 30
    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    const/4 p2, 0x1

    .line 34
    iput-boolean p2, p1, Lׅ/z;->f:Z

    .line 35
    .line 36
    invoke-virtual {p0}, Lׅ/z;->i()V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public final p()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/z;->e:F

    .line 2
    .line 3
    return v0
.end method

.method public final r0(Lׅ/q51;)I
    .locals 0

    .line 1
    iget p1, p0, Lׅ/z;->d:I

    .line 2
    .line 3
    return p1
.end method

.method public final x(Lcom/maxmpz/widget/base/FastLayout;IIII)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lׅ/gn1;->P:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    int-to-float p1, p2

    .line 6
    iget p2, p0, Lׅ/z;->b:F

    .line 7
    .line 8
    rem-float/2addr p1, p2

    .line 9
    neg-float p1, p1

    .line 10
    iget-object p2, p0, Lׅ/gn1;->X:Landroid/graphics/PointF;

    .line 11
    .line 12
    iput p1, p2, Landroid/graphics/PointF;->x:F

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final К()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/z;->b:F

    .line 2
    .line 3
    return v0
.end method

.method public final Р(IF)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/z;->a:I

    .line 2
    .line 3
    const p1, 0x3a83126f    # 0.001f

    .line 4
    .line 5
    .line 6
    cmpg-float p1, p2, p1

    .line 7
    .line 8
    if-gtz p1, :cond_0

    .line 9
    .line 10
    const p1, -0x457ced91    # -0.001f

    .line 11
    .line 12
    .line 13
    cmpl-float p1, p2, p1

    .line 14
    .line 15
    if-ltz p1, :cond_0

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    :cond_0
    iput p2, p0, Lׅ/z;->e:F

    .line 19
    .line 20
    iget p1, p0, Lׅ/z;->b:F

    .line 21
    .line 22
    mul-float p2, p2, p1

    .line 23
    .line 24
    iget-object p1, p0, Lׅ/gn1;->X:Landroid/graphics/PointF;

    .line 25
    .line 26
    iput p2, p1, Landroid/graphics/PointF;->x:F

    .line 27
    .line 28
    iget-object p1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lׅ/z;->i()V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method
