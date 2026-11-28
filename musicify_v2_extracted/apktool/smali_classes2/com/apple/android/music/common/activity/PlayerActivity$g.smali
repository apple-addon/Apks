.class public final Lcom/apple/android/music/common/activity/PlayerActivity$g;
.super Lcom/google/android/material/appbar/AppBarLayout$Behavior;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/PlayerActivity;->E0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic L:Lcom/apple/android/music/common/activity/PlayerActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$g;->L:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/android/material/appbar/AppBarLayout$Behavior;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final l(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    check-cast p2, Lcom/google/android/material/appbar/AppBarLayout;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$g;->L:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    sget-object p0, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_0
    sget-object v0, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 19
    .line 20
    invoke-super {p0, p1, p2, p3}, LYe/d;->l(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
.end method
