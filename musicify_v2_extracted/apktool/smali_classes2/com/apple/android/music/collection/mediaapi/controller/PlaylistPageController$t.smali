.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateNonUberHeader(ZLq8/J3;J)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lq8/J3;

.field public final synthetic b:Landroid/animation/ObjectAnimator;

.field public final synthetic c:Landroid/animation/ValueAnimator;

.field public final synthetic d:Landroid/animation/ObjectAnimator;


# direct methods
.method public constructor <init>(Lq8/J3;Landroid/animation/ObjectAnimator;Landroid/animation/ValueAnimator;Landroid/animation/ObjectAnimator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;->a:Lq8/J3;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;->b:Landroid/animation/ObjectAnimator;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;->c:Landroid/animation/ValueAnimator;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;->d:Landroid/animation/ObjectAnimator;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;->a:Lq8/J3;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$s;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;->c:Landroid/animation/ValueAnimator;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;->d:Landroid/animation/ObjectAnimator;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;->b:Landroid/animation/ObjectAnimator;

    .line 10
    .line 11
    invoke-direct {v0, p1, p0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$s;-><init>(Lq8/J3;Landroid/animation/ObjectAnimator;Landroid/animation/ValueAnimator;Landroid/animation/ObjectAnimator;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p1, Lq8/J3;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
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
