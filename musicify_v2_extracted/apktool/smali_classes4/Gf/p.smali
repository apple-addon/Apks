.class public final LGf/p;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public final synthetic a:LGf/q;


# direct methods
.method public constructor <init>(LGf/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LGf/p;->a:LGf/q;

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
    iget-object p0, p0, LGf/p;->a:LGf/q;

    .line 2
    .line 3
    invoke-virtual {p0}, LGf/r;->q()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LGf/q;->r:Landroid/animation/ValueAnimator;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->start()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
