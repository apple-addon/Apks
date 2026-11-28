.class public final Lcom/apple/android/music/player/fragment/PlayerMainFragment$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$d;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$d;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 6
    .line 7
    if-ne v1, v2, :cond_1

    .line 8
    .line 9
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 10
    .line 11
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 26
    .line 27
    iget v1, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 28
    .line 29
    const/4 v2, 0x3

    .line 30
    if-eq v1, v2, :cond_0

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    if-ne v1, v2, :cond_1

    .line 34
    .line 35
    :cond_0
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->V:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->isThermalThrottled()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    invoke-static {}, Lja/u0;->e()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_1

    .line 48
    .line 49
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 50
    .line 51
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 52
    .line 53
    invoke-virtual {v1}, Landroid/widget/ViewAnimator;->getCurrentView()Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sget-object v2, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 58
    .line 59
    invoke-static {v1}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lq8/Xf;

    .line 64
    .line 65
    iget-object v2, v1, Lq8/Xf;->a0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 66
    .line 67
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_1

    .line 72
    .line 73
    iget-object v2, v1, Lq8/Xf;->b0:Landroid/view/TextureView;

    .line 74
    .line 75
    invoke-virtual {v2}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    instance-of v3, v3, LY7/d;

    .line 80
    .line 81
    if-eqz v3, :cond_1

    .line 82
    .line 83
    invoke-virtual {v2}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    check-cast v3, LY7/d;

    .line 88
    .line 89
    invoke-virtual {v3}, LY7/d;->c()Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_1

    .line 94
    .line 95
    const/4 v3, 0x0

    .line 96
    iget-object v4, v1, Lq8/Xf;->X:Landroid/view/View;

    .line 97
    .line 98
    iget-object v1, v1, Lq8/Xf;->Y:Landroid/view/View;

    .line 99
    .line 100
    invoke-static {v2, v4, v1, v3}, Lcom/apple/android/music/player/g1;->a(Landroid/view/TextureView;Landroid/view/View;Landroid/view/View;Landroid/graphics/Bitmap;)V

    .line 101
    .line 102
    .line 103
    :cond_1
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Y:Landroid/os/Handler;

    .line 104
    .line 105
    const-wide/16 v1, 0x2a

    .line 106
    .line 107
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 108
    .line 109
    .line 110
    return-void
.end method
