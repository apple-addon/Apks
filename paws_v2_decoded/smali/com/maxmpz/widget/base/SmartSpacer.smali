.class public Lcom/maxmpz/widget/base/SmartSpacer;
.super Lcom/maxmpz/widget/base/NonOverlappingView;
.source "_"


# instance fields
.field public final A:I

.field public final B:I

.field public final x:I

.field public final y:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lׅ/m91;->B0:[I

    .line 5
    .line 6
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x1

    .line 11
    const/16 v0, 0x32

    .line 12
    .line 13
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iput v1, p0, Lcom/maxmpz/widget/base/SmartSpacer;->B:I

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v2, -0x1

    .line 21
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iput v1, p0, Lcom/maxmpz/widget/base/SmartSpacer;->A:I

    .line 26
    .line 27
    const/4 v1, 0x3

    .line 28
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iput v0, p0, Lcom/maxmpz/widget/base/SmartSpacer;->y:I

    .line 33
    .line 34
    const/4 v0, 0x2

    .line 35
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, p0, Lcom/maxmpz/widget/base/SmartSpacer;->x:I

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-nez p1, :cond_0

    .line 49
    .line 50
    invoke-virtual {p0, p2}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method


# virtual methods
.method public final onMeasure(II)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 6
    .line 7
    const/high16 v1, -0x80000000

    .line 8
    .line 9
    if-eqz v0, :cond_4

    .line 10
    .line 11
    const/16 v2, 0x8

    .line 12
    .line 13
    const/4 v3, -0x1

    .line 14
    iget v4, p0, Lcom/maxmpz/widget/base/SmartSpacer;->A:I

    .line 15
    .line 16
    if-eq v4, v3, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0, v4}, Lcom/maxmpz/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-ne v4, v2, :cond_1

    .line 29
    .line 30
    :cond_0
    iget v4, p0, Lcom/maxmpz/widget/base/SmartSpacer;->B:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/high16 v4, -0x80000000

    .line 34
    .line 35
    :goto_0
    iget v5, p0, Lcom/maxmpz/widget/base/SmartSpacer;->x:I

    .line 36
    .line 37
    if-eq v5, v3, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-ne v0, v2, :cond_3

    .line 50
    .line 51
    :cond_2
    iget v0, p0, Lcom/maxmpz/widget/base/SmartSpacer;->y:I

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    const/high16 v0, -0x80000000

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_4
    const/high16 v0, -0x80000000

    .line 58
    .line 59
    const/high16 v4, -0x80000000

    .line 60
    .line 61
    :goto_1
    if-ne v4, v1, :cond_5

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-static {v2, p2}, Landroid/view/View;->getDefaultSize(II)I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    :cond_5
    if-ne v0, v1, :cond_6

    .line 72
    .line 73
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    invoke-static {p2, p1}, Landroid/view/View;->getDefaultSize(II)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    :cond_6
    invoke-virtual {p0, v0, v4}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 82
    .line 83
    .line 84
    return-void
.end method
