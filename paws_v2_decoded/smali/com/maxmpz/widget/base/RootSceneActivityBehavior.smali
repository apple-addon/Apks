.class public Lcom/maxmpz/widget/base/RootSceneActivityBehavior;
.super Lׅ/rm1;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;
.implements Landroid/view/ViewTreeObserver$OnWindowAttachListener;
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# instance fields
.field public k:I

.field public final l:Landroid/app/Activity;

.field public final m:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p5

    .line 5
    invoke-virtual {p5}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/view/ViewGroup;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {p0, v0, v1}, Lׅ/rm1;-><init>(Landroid/view/ViewGroup;Landroid/util/AttributeSet;)V

    .line 17
    .line 18
    .line 19
    iput-object p5, p0, Lcom/maxmpz/widget/base/RootSceneActivityBehavior;->l:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-virtual {p5}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lׅ/v81;

    .line 26
    .line 27
    iput-object p0, v0, Lׅ/v81;->P:Lׅ/u81;

    .line 28
    .line 29
    iget-object v0, p0, Lׅ/rm1;->P:Landroid/view/ViewGroup;

    .line 30
    .line 31
    const v1, 0x7f0d0137

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    const-string v2, "RootViewSceneHelper"

    .line 41
    .line 42
    const-string v3, ""

    .line 43
    .line 44
    invoke-static {v2, v3}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-virtual {v0, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p5}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 51
    .line 52
    .line 53
    move-result-object p5

    .line 54
    invoke-virtual {p5}, Landroid/view/Window;->isFloating()Z

    .line 55
    .line 56
    .line 57
    move-result p5

    .line 58
    iput-boolean p5, p0, Lcom/maxmpz/widget/base/RootSceneActivityBehavior;->m:Z

    .line 59
    .line 60
    iget-object p5, p0, Lׅ/rm1;->P:Landroid/view/ViewGroup;

    .line 61
    .line 62
    invoke-virtual {p5}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 63
    .line 64
    .line 65
    move-result-object p5

    .line 66
    invoke-virtual {p5, p0}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p5, p0}, Landroid/view/ViewTreeObserver;->addOnWindowAttachListener(Landroid/view/ViewTreeObserver$OnWindowAttachListener;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p5, p0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 73
    .line 74
    .line 75
    sget-object p5, Lׅ/m91;->s0:[I

    .line 76
    .line 77
    invoke-virtual {p1, p2, p5, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const/4 p2, 0x0

    .line 82
    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 83
    .line 84
    .line 85
    move-result p3

    .line 86
    if-nez p3, :cond_1

    .line 87
    .line 88
    iput-boolean p2, p0, Lcom/maxmpz/widget/base/RootSceneActivityBehavior;->m:Z

    .line 89
    .line 90
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 91
    .line 92
    .line 93
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 0

    .line 1
    iget p1, p0, Lׅ/rm1;->B:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lׅ/rm1;->a:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget p1, p0, Lׅ/rm1;->X:I

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lׅ/rm1;->f(I)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, Lׅ/rm1;->P:Landroid/view/ViewGroup;

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final onGlobalLayout()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/rm1;->B:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput v0, p0, Lcom/maxmpz/widget/base/RootSceneActivityBehavior;->k:I

    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final onPreDraw()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/RootSceneActivityBehavior;->k:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    sub-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/maxmpz/widget/base/RootSceneActivityBehavior;->k:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    return v1
.end method

.method public final onWindowAttached()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/RootSceneActivityBehavior;->l:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/view/ViewGroup;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->G(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onWindowDetached()V
    .locals 0

    .line 1
    return-void
.end method

.method public final Р(Landroid/view/ViewGroup;II)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne p1, v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-boolean v2, p0, Lcom/maxmpz/widget/base/RootSceneActivityBehavior;->m:Z

    .line 24
    .line 25
    const/high16 v3, 0x40000000    # 2.0f

    .line 26
    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    iget p3, p3, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 38
    .line 39
    sub-int/2addr v0, p2

    .line 40
    invoke-static {v0, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    const/high16 v0, -0x80000000

    .line 45
    .line 46
    invoke-static {p3, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    sub-int/2addr v0, p2

    .line 55
    invoke-static {v0, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    sub-int/2addr v1, p3

    .line 60
    invoke-static {v1, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 61
    .line 62
    .line 63
    move-result p3

    .line 64
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    .line 65
    .line 66
    .line 67
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    const/4 v0, 0x0

    .line 76
    invoke-virtual {p1, v0, v0, p2, p3}, Landroid/view/ViewGroup;->layout(IIII)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_1
    invoke-super {p0, p1, p2, p3}, Lׅ/rm1;->Р(Landroid/view/ViewGroup;II)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final о(ILandroid/view/ViewGroup;Lׅ/bx;)Lׅ/bx;
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lׅ/rm1;->о(ILandroid/view/ViewGroup;Lׅ/bx;)Lׅ/bx;

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    const p1, 0x7f0d0133

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-ne p2, v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    check-cast p1, Lׅ/nm1;

    .line 22
    .line 23
    invoke-virtual {p3, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-object p3
.end method
