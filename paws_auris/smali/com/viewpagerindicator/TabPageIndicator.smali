.class public Lcom/viewpagerindicator/TabPageIndicator;
.super Landroid/widget/HorizontalScrollView;
.source "_"

# interfaces
.implements Lׅ/i31;


# static fields
.field public static final synthetic P:I


# instance fields
.field public final A:Lׅ/z1;

.field public B:Lׅ/us1;

.field public H:I

.field public K:Lׅ/m82;

.field public final x:Landroid/widget/LinearLayout;

.field public y:Landroidx/viewpager/widget/ViewPager;

.field public Р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, Lׅ/z1;

    .line 5
    .line 6
    const/4 v0, 0x7

    .line 7
    invoke-direct {p2, v0, p0}, Lׅ/z1;-><init>(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, Lcom/viewpagerindicator/TabPageIndicator;->A:Lׅ/z1;

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-virtual {p0, p2}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    .line 14
    .line 15
    .line 16
    new-instance p2, Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    const v1, 0x7f010cbb

    .line 20
    .line 21
    .line 22
    invoke-direct {p2, p1, v0, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, Lcom/viewpagerindicator/TabPageIndicator;->x:Landroid/widget/LinearLayout;

    .line 26
    .line 27
    new-instance p1, Landroid/view/ViewGroup$LayoutParams;

    .line 28
    .line 29
    const/4 v0, -0x2

    .line 30
    const/4 v1, -0x1

    .line 31
    invoke-direct {p1, v0, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final A(Landroidx/viewpager/widget/ViewPager;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->y:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz v0, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-object v1, v0, Landroidx/viewpager/widget/ViewPager;->F:Lcom/viewpagerindicator/TabPageIndicator;

    .line 10
    .line 11
    :cond_1
    iget-object v0, p1, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/h80;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iput-object p1, p0, Lcom/viewpagerindicator/TabPageIndicator;->y:Landroidx/viewpager/widget/ViewPager;

    .line 16
    .line 17
    iput-object p0, p1, Landroidx/viewpager/widget/ViewPager;->F:Lcom/viewpagerindicator/TabPageIndicator;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/viewpagerindicator/TabPageIndicator;->B()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v0, "ViewPager does not have adapter instance."

    .line 26
    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1
.end method

.method public final B()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->x:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/viewpagerindicator/TabPageIndicator;->y:Landroidx/viewpager/widget/ViewPager;

    .line 7
    .line 8
    iget-object v1, v1, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/h80;

    .line 9
    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    invoke-virtual {v1}, Lׅ/h80;->А()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    const/4 v5, 0x1

    .line 19
    if-ge v4, v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v1, v4}, Lׅ/h80;->х(I)Ljava/lang/CharSequence;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    if-nez v6, :cond_0

    .line 26
    .line 27
    const-string v6, ""

    .line 28
    .line 29
    :cond_0
    new-instance v7, Lׅ/cz1;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    invoke-direct {v7, p0, v8}, Lׅ/cz1;-><init>(Lcom/viewpagerindicator/TabPageIndicator;Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    iput v4, v7, Lׅ/cz1;->B:I

    .line 39
    .line 40
    invoke-virtual {v7, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 41
    .line 42
    .line 43
    iget-object v5, p0, Lcom/viewpagerindicator/TabPageIndicator;->A:Lׅ/z1;

    .line 44
    .line 45
    invoke-virtual {v7, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    .line 52
    .line 53
    const/4 v6, -0x1

    .line 54
    const/high16 v8, 0x3f800000    # 1.0f

    .line 55
    .line 56
    invoke-direct {v5, v3, v6, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v7, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v4, v4, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->Р:I

    .line 66
    .line 67
    if-le v0, v2, :cond_2

    .line 68
    .line 69
    sub-int/2addr v2, v5

    .line 70
    iput v2, p0, Lcom/viewpagerindicator/TabPageIndicator;->Р:I

    .line 71
    .line 72
    :cond_2
    iget v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->Р:I

    .line 73
    .line 74
    invoke-virtual {p0, v0}, Lcom/viewpagerindicator/TabPageIndicator;->x(I)V

    .line 75
    .line 76
    .line 77
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final X(Landroidx/viewpager/widget/ViewPager;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/viewpagerindicator/TabPageIndicator;->A(Landroidx/viewpager/widget/ViewPager;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/viewpagerindicator/TabPageIndicator;->x(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/HorizontalScrollView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->B:Lׅ/us1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/HorizontalScrollView;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->B:Lׅ/us1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 5

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/high16 v2, 0x40000000    # 2.0f

    .line 7
    .line 8
    if-ne v0, v2, :cond_0

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v3, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0, v3}, Landroid/widget/HorizontalScrollView;->setFillViewport(Z)V

    .line 14
    .line 15
    .line 16
    iget-object v4, p0, Lcom/viewpagerindicator/TabPageIndicator;->x:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-le v4, v1, :cond_3

    .line 23
    .line 24
    if-eq v0, v2, :cond_1

    .line 25
    .line 26
    const/high16 v1, -0x80000000

    .line 27
    .line 28
    if-ne v0, v1, :cond_3

    .line 29
    .line 30
    :cond_1
    const/4 v0, 0x2

    .line 31
    if-le v4, v0, :cond_2

    .line 32
    .line 33
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    int-to-float v0, v0

    .line 38
    const v1, 0x3ecccccd    # 0.4f

    .line 39
    .line 40
    .line 41
    mul-float v0, v0, v1

    .line 42
    .line 43
    float-to-int v0, v0

    .line 44
    iput v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->H:I

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    div-int/2addr v1, v0

    .line 52
    iput v1, p0, Lcom/viewpagerindicator/TabPageIndicator;->H:I

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 v0, -0x1

    .line 56
    iput v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->H:I

    .line 57
    .line 58
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-super {p0, p1, p2}, Landroid/widget/HorizontalScrollView;->onMeasure(II)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz v3, :cond_4

    .line 70
    .line 71
    if-eq v0, p1, :cond_4

    .line 72
    .line 73
    iget p1, p0, Lcom/viewpagerindicator/TabPageIndicator;->Р:I

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lcom/viewpagerindicator/TabPageIndicator;->x(I)V

    .line 76
    .line 77
    .line 78
    :cond_4
    return-void
.end method

.method public final x(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->y:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iput p1, p0, Lcom/viewpagerindicator/TabPageIndicator;->Р:I

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->с(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->x:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    if-ge v3, v1, :cond_3

    .line 19
    .line 20
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    if-ne v3, p1, :cond_0

    .line 25
    .line 26
    const/4 v5, 0x1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const/4 v5, 0x0

    .line 29
    :goto_1
    invoke-virtual {v4, v5}, Landroid/view/View;->setSelected(Z)V

    .line 30
    .line 31
    .line 32
    if-eqz v5, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    iget-object v5, p0, Lcom/viewpagerindicator/TabPageIndicator;->B:Lׅ/us1;

    .line 39
    .line 40
    if-eqz v5, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0, v5}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 43
    .line 44
    .line 45
    :cond_1
    new-instance v5, Lׅ/us1;

    .line 46
    .line 47
    const/16 v6, 0x8

    .line 48
    .line 49
    invoke-direct {v5, p0, v6, v4}, Lׅ/us1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iput-object v5, p0, Lcom/viewpagerindicator/TabPageIndicator;->B:Lׅ/us1;

    .line 53
    .line 54
    invoke-virtual {p0, v5}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 55
    .line 56
    .line 57
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    return-void

    .line 61
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string v0, "ViewPager has not been bound."

    .line 64
    .line 65
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p1
.end method

.method public final А(I)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/viewpagerindicator/TabPageIndicator;->x(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->K:Lׅ/m82;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lׅ/m82;->А(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final В(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->K:Lׅ/m82;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lׅ/m82;->В(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final Х(Lׅ/vf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/viewpagerindicator/TabPageIndicator;->K:Lׅ/m82;

    .line 2
    .line 3
    return-void
.end method

.method public final х(IIF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/viewpagerindicator/TabPageIndicator;->K:Lׅ/m82;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lׅ/m82;->х(IIF)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
