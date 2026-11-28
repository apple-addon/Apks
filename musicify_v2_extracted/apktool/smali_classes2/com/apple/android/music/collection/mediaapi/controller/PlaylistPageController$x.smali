.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader(ZLq8/M3;J)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lq8/M3;

.field public final synthetic b:Landroid/animation/ObjectAnimator;

.field public final synthetic c:Landroid/animation/ObjectAnimator;


# direct methods
.method public constructor <init>(Lq8/M3;Landroid/animation/ObjectAnimator;Landroid/animation/ObjectAnimator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$x;->a:Lq8/M3;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$x;->b:Landroid/animation/ObjectAnimator;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$x;->c:Landroid/animation/ObjectAnimator;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$x;->a:Lq8/M3;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$w;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$x;->b:Landroid/animation/ObjectAnimator;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$x;->c:Landroid/animation/ObjectAnimator;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$w;-><init>(Lq8/M3;Landroid/animation/ObjectAnimator;Landroid/animation/ObjectAnimator;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p1, Lq8/M3;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method
