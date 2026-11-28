.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateHeader(ZJLandroidx/databinding/ViewDataBinding;)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$q;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$q;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$q;->b:Z

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$q;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setHeaderExpanded(Z)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setHeaderAnimating(Z)V

    .line 10
    .line 11
    .line 12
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
