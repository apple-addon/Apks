.class public Lcom/apple/android/music/common/behavior/StaticCollapsedBottomSheetBehavior;
.super Lcom/apple/android/music/player/PlayerBottomSheetBehavior;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Landroid/view/View;",
        ">",
        "Lcom/apple/android/music/player/PlayerBottomSheetBehavior<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public L0:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/player/PlayerBottomSheetBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x3

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final l(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/MotionEvent;",
            ")Z"
        }
    .end annotation

    .line 1
    iget p1, p0, Lcom/apple/android/music/player/PlayerBottomSheetBehavior;->H0:F

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    cmpl-float p1, p1, p2

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    if-lez p1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/behavior/StaticCollapsedBottomSheetBehavior;->L0:Landroid/view/View;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getRawX()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getRawY()F

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    const/4 v0, 0x2

    .line 30
    new-array v0, v0, [I

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 33
    .line 34
    .line 35
    aget v1, v0, p2

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    aget v0, v0, v2

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-lt p1, v1, :cond_0

    .line 49
    .line 50
    add-int/2addr v1, v3

    .line 51
    if-gt p1, v1, :cond_0

    .line 52
    .line 53
    if-lt p3, v0, :cond_0

    .line 54
    .line 55
    add-int/2addr v0, p0

    .line 56
    if-gt p3, v0, :cond_0

    .line 57
    .line 58
    return v2

    .line 59
    :cond_0
    return p2
.end method

.method public final m(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;I)Z"
        }
    .end annotation

    .line 1
    const v0, 0x7f0a0168

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/common/behavior/StaticCollapsedBottomSheetBehavior;->L0:Landroid/view/View;

    .line 9
    .line 10
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/player/PlayerBottomSheetBehavior;->m(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0
.end method

.method public final o(Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final w(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/MotionEvent;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/view/View;->isShown()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/view/View;->isAttachedToWindow()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    instance-of p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 24
    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 32
    .line 33
    const p2, 0x7f0a0167

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    if-nez p2, :cond_0

    .line 41
    .line 42
    const p2, 0x7f0a0166

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p2}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    :cond_0
    sget-object p0, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 50
    .line 51
    invoke-static {p2}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Lq8/K0;

    .line 56
    .line 57
    iget-object p0, p0, Lq8/K0;->b0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_1

    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 70
    .line 71
    sget-object p1, Lcom/apple/android/music/common/activity/PlayerActivity$m;->COLLAPSE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->i1(Lcom/apple/android/music/common/activity/PlayerActivity$m;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    const/4 p0, 0x1

    .line 77
    return p0
.end method
