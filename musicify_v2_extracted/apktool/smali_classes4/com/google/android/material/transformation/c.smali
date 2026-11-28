.class public final Lcom/google/android/material/transformation/c;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public final synthetic a:Ljf/e;


# direct methods
.method public constructor <init>(Ljf/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/transformation/c;->a:Ljf/e;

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
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/material/transformation/c;->a:Ljf/e;

    .line 2
    .line 3
    invoke-interface {p0}, Ljf/e;->getRevealInfo()Ljf/e$d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 8
    .line 9
    .line 10
    iput v0, p1, Ljf/e$d;->c:F

    .line 11
    .line 12
    invoke-interface {p0, p1}, Ljf/e;->setRevealInfo(Ljf/e$d;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
