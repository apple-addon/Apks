.class public Lcom/maxmpz/widget/base/FastCheckBoxOnly;
.super Lcom/maxmpz/widget/base/NonOverlappingView;
.source "_"

# interfaces
.implements Landroid/widget/Checkable;


# instance fields
.field public final A:Landroid/content/res/ColorStateList;

.field public final B:Landroid/graphics/drawable/Drawable;

.field public H:Lׅ/ec;

.field public K:Z

.field public x:Z

.field public y:I

.field public final Р:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    sget-object v0, Lׅ/m91;->q:[I

    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 p3, 0x1

    .line 4
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->K:Z

    .line 5
    sget p4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x17

    const/4 v1, 0x2

    if-lt p4, v0, :cond_0

    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {v1, p1, p2}, Lׅ/iy1;->X(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object p1

    .line 7
    :goto_0
    iget-object p4, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->A:Landroid/content/res/ColorStateList;

    if-eq p4, p1, :cond_2

    .line 8
    iput-object p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->A:Landroid/content/res/ColorStateList;

    if-eqz p1, :cond_1

    .line 9
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    if-eqz p1, :cond_1

    .line 10
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 11
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    if-eqz p1, :cond_2

    .line 12
    iget-object p4, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->A:Landroid/content/res/ColorStateList;

    invoke-virtual {p1, p4}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 13
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result p4

    if-eqz p4, :cond_2

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    move-result-object p4

    invoke-virtual {p1, p4}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 15
    :cond_2
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 16
    iget-object p4, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    const/4 v0, 0x0

    if-eq p1, p4, :cond_8

    if-eqz p4, :cond_3

    const/4 v1, 0x0

    .line 17
    invoke-virtual {p4, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 18
    invoke-virtual {p0, p4}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 19
    :cond_3
    iput-object p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    if-eqz p1, :cond_7

    .line 20
    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 21
    iget-object p4, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->A:Landroid/content/res/ColorStateList;

    if-eqz p4, :cond_4

    .line 22
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 23
    :cond_4
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result p4

    if-eqz p4, :cond_5

    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    move-result-object p4

    invoke-virtual {p1, p4}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 25
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result p4

    if-nez p4, :cond_6

    const/4 p4, 0x1

    goto :goto_1

    :cond_6
    const/4 p4, 0x0

    :goto_1
    invoke-virtual {p1, p4, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 26
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->A:Landroid/content/res/ColorStateList;

    if-eqz p1, :cond_7

    .line 27
    iget-object p4, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    if-eqz p4, :cond_7

    .line 28
    invoke-virtual {p4, p1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 29
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result p1

    if-eqz p1, :cond_7

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    move-result-object p1

    invoke-virtual {p4, p1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 31
    :cond_7
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->x:Z

    if-eqz p1, :cond_8

    .line 32
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_8
    const/4 p1, 0x3

    .line 34
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    if-eqz p1, :cond_9

    .line 35
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->Р:Z

    .line 36
    invoke-virtual {p0, p3}, Landroid/view/View;->setLongClickable(Z)V

    .line 37
    :cond_9
    invoke-virtual {p2, v0, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setChecked(Z)V

    .line 38
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->K:Z

    .line 39
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public final drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->drawableHotspotChanged(FF)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->K:Z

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

.method public final isChecked()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->y:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final jumpDrawablesToCurrentState()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final o(II)V
    .locals 5

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v3, 0x0

    .line 18
    :goto_0
    if-nez p1, :cond_2

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    const/4 v4, 0x0

    .line 23
    :goto_1
    if-eq v3, v4, :cond_6

    .line 24
    .line 25
    iget-object v4, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->H:Lׅ/ec;

    .line 26
    .line 27
    if-nez v4, :cond_3

    .line 28
    .line 29
    new-instance v4, Lׅ/ec;

    .line 30
    .line 31
    invoke-direct {v4, p0}, Lׅ/ec;-><init>(Lcom/maxmpz/widget/base/NonOverlappingView;)V

    .line 32
    .line 33
    .line 34
    iput-object v4, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->H:Lׅ/ec;

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_3
    invoke-virtual {v4}, Lׅ/e5;->B()Lׅ/e5;

    .line 38
    .line 39
    .line 40
    :goto_2
    iput p1, v4, Lׅ/ec;->р:I

    .line 41
    .line 42
    if-nez v3, :cond_4

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    const/16 p1, 0x8

    .line 52
    .line 53
    if-ne v0, p1, :cond_5

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Landroid/view/View;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->о(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/high16 p1, 0x3f800000    # 1.0f

    .line 66
    .line 67
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 68
    .line 69
    .line 70
    :cond_5
    :goto_3
    int-to-long p1, p2

    .line 71
    xor-int/lit8 v0, v3, 0x1

    .line 72
    .line 73
    invoke-virtual {v4, p1, p2, v0}, Lׅ/e5;->x(JZ)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_6
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setVisibility(I)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final onCreateDrawableState(I)[I
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    add-int/2addr p1, v0

    .line 3
    invoke-super {p0, p1}, Landroid/view/View;->onCreateDrawableState(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget v1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->y:I

    .line 8
    .line 9
    if-ne v1, v0, :cond_0

    .line 10
    .line 11
    array-length v1, p1

    .line 12
    sub-int/2addr v1, v0

    .line 13
    const v0, 0x10100a0

    .line 14
    .line 15
    .line 16
    aput v0, p1, v1

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    const/4 v2, 0x2

    .line 20
    if-ne v1, v2, :cond_1

    .line 21
    .line 22
    array-length v1, p1

    .line 23
    sub-int/2addr v1, v0

    .line 24
    const v0, 0x10100a6

    .line 25
    .line 26
    .line 27
    aput v0, p1, v1

    .line 28
    .line 29
    :cond_1
    return-object p1
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->H:Lׅ/ec;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1, v1}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->x:Z

    .line 4
    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    :cond_0
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->x:Z

    .line 9
    .line 10
    sub-int/2addr p4, p2

    .line 11
    sub-int/2addr p5, p3

    .line 12
    iget-object p2, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->K:Z

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    sub-int/2addr p4, v0

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    sub-int/2addr p5, v0

    .line 36
    invoke-virtual {p2, p1, p3, p4, p5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->K:Z

    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public final onMeasure(II)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    add-int/2addr v4, v3

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    add-int/2addr v3, v4

    .line 27
    if-le v3, v0, :cond_0

    .line 28
    .line 29
    move v0, v3

    .line 30
    :cond_0
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    add-int/2addr v3, v2

    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    add-int/2addr v2, v3

    .line 44
    if-le v2, v1, :cond_1

    .line 45
    .line 46
    move v1, v2

    .line 47
    :cond_1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    const/high16 v3, -0x80000000

    .line 56
    .line 57
    if-eq v2, v3, :cond_2

    .line 58
    .line 59
    if-eqz v2, :cond_4

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    if-ge v0, p1, :cond_3

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    :goto_0
    move v0, p1

    .line 66
    :cond_4
    :goto_1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    if-eq p1, v3, :cond_5

    .line 75
    .line 76
    if-eqz p1, :cond_7

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_5
    if-ge v1, p2, :cond_6

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_6
    :goto_2
    move v1, p2

    .line 83
    :cond_7
    :goto_3
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, p2, p1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final performClick()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->toggle()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/View;->performClick()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, v1}, Landroid/view/View;->playSoundEffect(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-static {p0}, Lׅ/ww0;->b(Landroid/view/View;)Z

    .line 15
    .line 16
    .line 17
    return v0
.end method

.method public final performLongClick()Z
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->performLongClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {p0, v1}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 7
    .line 8
    .line 9
    iget-boolean v2, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->Р:Z

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->о(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, Lׅ/ww0;->d(Landroid/view/View;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return v1

    .line 25
    :cond_1
    :goto_0
    return v0
.end method

.method public final setChecked(Z)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->y:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->y:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setVisibility(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->H:Lׅ/ec;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final toggle()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->Р:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->y:I

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    if-eq v0, v2, :cond_0

    .line 11
    .line 12
    if-eq v0, v3, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x2

    .line 17
    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->о(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_2
    iget v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->y:I

    .line 22
    .line 23
    if-eq v0, v2, :cond_3

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    :cond_3
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setChecked(Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->B:Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method public final о(I)V
    .locals 2

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-gt p1, v0, :cond_1

    .line 5
    .line 6
    iget v0, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->y:I

    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    iput p1, p0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->y:I

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string v1, "checkedState="

    .line 19
    .line 20
    invoke-static {p1, v1}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0
.end method
