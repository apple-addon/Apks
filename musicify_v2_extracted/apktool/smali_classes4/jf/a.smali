.class public final Ljf/a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public final synthetic a:Ljf/e;


# direct methods
.method public constructor <init>(Ljf/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljf/a;->a:Ljf/e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ljf/a;->a:Ljf/e;

    .line 2
    .line 3
    invoke-interface {p0}, Ljf/e;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ljf/a;->a:Ljf/e;

    .line 2
    .line 3
    invoke-interface {p0}, Ljf/e;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
