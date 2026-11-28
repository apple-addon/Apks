.class public final synthetic Lo7/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lo7/V;->a:Z

    .line 5
    .line 6
    iput-object p1, p0, Lo7/V;->b:Landroid/view/View;

    .line 7
    .line 8
    iput-object p2, p0, Lo7/V;->c:Landroid/view/View;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo7/V;->c:Landroid/view/View;

    .line 2
    .line 3
    iget-boolean v1, p0, Lo7/V;->a:Z

    .line 4
    .line 5
    iget-object p0, p0, Lo7/V;->b:Landroid/view/View;

    .line 6
    .line 7
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->D(ZLandroid/view/View;Landroid/view/View;Landroid/animation/ValueAnimator;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
