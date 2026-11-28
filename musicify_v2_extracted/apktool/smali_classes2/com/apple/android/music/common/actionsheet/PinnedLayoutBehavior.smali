.class public Lcom/apple/android/music/common/actionsheet/PinnedLayoutBehavior;
.super Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/coordinatorlayout/widget/CoordinatorLayout$c<",
        "Landroid/widget/LinearLayout;",
        ">;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;-><init>()V

    return-void
.end method


# virtual methods
.method public final g(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z
    .locals 0

    .line 1
    check-cast p2, Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/16 p1, 0x8

    .line 8
    .line 9
    if-ne p0, p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    instance-of p0, p3, Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p3}, Landroid/view/View;->getId()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const p1, 0x7f0a0094

    .line 21
    .line 22
    .line 23
    if-ne p0, p1, :cond_1

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public final i(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z
    .locals 2

    .line 1
    check-cast p2, Landroid/widget/LinearLayout;

    .line 2
    .line 3
    check-cast p3, Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    invoke-virtual {p3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x0

    .line 10
    if-lez p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p3}, Landroid/view/View;->getTop()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p3, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-virtual {p3}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    add-int/2addr p3, p1

    .line 25
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 v1, 0x1

    .line 30
    if-le p3, p1, :cond_0

    .line 31
    .line 32
    int-to-float p0, p3

    .line 33
    sget-object p1, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 34
    .line 35
    invoke-virtual {p2, p0}, Landroid/view/View;->setY(F)V

    .line 36
    .line 37
    .line 38
    return v1

    .line 39
    :cond_0
    iget p0, p0, Lcom/apple/android/music/common/actionsheet/PinnedLayoutBehavior;->a:I

    .line 40
    .line 41
    if-le p1, p0, :cond_1

    .line 42
    .line 43
    if-gt p3, p0, :cond_1

    .line 44
    .line 45
    int-to-float p0, p3

    .line 46
    sget-object p1, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 47
    .line 48
    invoke-virtual {p2, p0}, Landroid/view/View;->setY(F)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_1
    return v0
.end method

.method public final m(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z
    .locals 5

    .line 1
    check-cast p2, Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_0
    invoke-virtual {p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->q(Landroid/view/View;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    sub-int/2addr p3, v0

    .line 25
    iput p3, p0, Lcom/apple/android/music/common/actionsheet/PinnedLayoutBehavior;->a:I

    .line 26
    .line 27
    int-to-float p3, p3

    .line 28
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 29
    .line 30
    invoke-virtual {p2, p3}, Landroid/view/View;->setY(F)V

    .line 31
    .line 32
    .line 33
    iget-boolean p3, p0, Lcom/apple/android/music/common/actionsheet/PinnedLayoutBehavior;->b:Z

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    if-nez p3, :cond_1

    .line 37
    .line 38
    const p3, 0x7f0a0094

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    check-cast p3, Landroidx/recyclerview/widget/RecyclerView;

    .line 46
    .line 47
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    iget v2, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 60
    .line 61
    invoke-static {v1}, Lcom/apple/android/music/utils/f1;->i(Landroid/content/Context;)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-static {v1}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    sub-int/2addr v2, v3

    .line 70
    sub-int/2addr v2, v1

    .line 71
    invoke-virtual {p3}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    new-instance v4, Lcom/apple/android/music/common/actionsheet/K;

    .line 76
    .line 77
    invoke-direct {v4, p3, p2, v2, v1}, Lcom/apple/android/music/common/actionsheet/K;-><init>(Landroidx/recyclerview/widget/RecyclerView;III)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v4}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 81
    .line 82
    .line 83
    new-instance v1, Lcom/apple/android/music/common/actionsheet/L;

    .line 84
    .line 85
    invoke-direct {v1, p3, p2}, Lcom/apple/android/music/common/actionsheet/L;-><init>(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 89
    .line 90
    .line 91
    iput-boolean v0, p0, Lcom/apple/android/music/common/actionsheet/PinnedLayoutBehavior;->b:Z

    .line 92
    .line 93
    :cond_1
    return v0
.end method
