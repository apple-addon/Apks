.class public Lcom/auris/widget/base/FitsStatusBarView;
.super Lׅ/pg;
.source "_"


# instance fields
.field public p:I

.field public О:I

.field public р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-virtual {p0, p1}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lׅ/c40;->р:Lׅ/xu1;

    .line 10
    .line 11
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/16 p1, 0x8

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method


# virtual methods
.method public final fitSystemWindows(Landroid/graphics/Rect;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/graphics/Rect;->top:I

    .line 2
    .line 3
    iput v0, p0, Lcom/auris/widget/base/FitsStatusBarView;->р:I

    .line 4
    .line 5
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 6
    .line 7
    iget v1, p0, Lcom/auris/widget/base/FitsStatusBarView;->p:I

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget v0, p0, Lcom/auris/widget/base/FitsStatusBarView;->О:I

    .line 12
    .line 13
    iget v1, p1, Landroid/graphics/Rect;->right:I

    .line 14
    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->forceLayout()V

    .line 18
    .line 19
    .line 20
    :cond_1
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 21
    .line 22
    iput v0, p0, Lcom/auris/widget/base/FitsStatusBarView;->p:I

    .line 23
    .line 24
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 25
    .line 26
    iput p1, p0, Lcom/auris/widget/base/FitsStatusBarView;->О:I

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lׅ/c40;->d()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    const v0, 0x7f0d002d

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lׅ/zn1;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    sget-object v1, Lׅ/c40;->р:Lׅ/xu1;

    .line 22
    .line 23
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x4

    .line 31
    :goto_0
    invoke-virtual {v0, v1}, Lׅ/zn1;->А(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final onMeasure(II)V
    .locals 2

    .line 1
    iget p2, p0, Lcom/auris/widget/base/FitsStatusBarView;->р:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p2, v0, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    iget v0, p0, Lcom/auris/widget/base/FitsStatusBarView;->p:I

    .line 9
    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lׅ/r40;

    .line 17
    .line 18
    const/16 v1, 0x35

    .line 19
    .line 20
    iput v1, v0, Lׅ/r40;->X:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget v0, p0, Lcom/auris/widget/base/FitsStatusBarView;->О:I

    .line 24
    .line 25
    if-lez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lׅ/r40;

    .line 32
    .line 33
    const/16 v1, 0x33

    .line 34
    .line 35
    iput v1, v0, Lׅ/r40;->X:I

    .line 36
    .line 37
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-static {v0, p1}, Landroid/view/View;->getDefaultSize(II)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    iget v0, p0, Lcom/auris/widget/base/FitsStatusBarView;->p:I

    .line 46
    .line 47
    sub-int/2addr p1, v0

    .line 48
    iget v0, p0, Lcom/auris/widget/base/FitsStatusBarView;->О:I

    .line 49
    .line 50
    sub-int/2addr p1, v0

    .line 51
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
