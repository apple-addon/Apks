.class public final Lx2/P;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lx2/S;

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public constructor <init>(Lx2/S;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx2/P;->a:Lx2/S;

    .line 2
    .line 3
    iput-object p2, p0, Lx2/P;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lx2/P;->a:Lx2/S;

    .line 2
    .line 3
    invoke-interface {p0}, Lx2/S;->c()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lx2/P;->a:Lx2/S;

    .line 2
    .line 3
    invoke-interface {p0}, Lx2/S;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lx2/P;->a:Lx2/S;

    .line 2
    .line 3
    invoke-interface {p0}, Lx2/S;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
