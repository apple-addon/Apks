.class public final Lcom/apple/android/music/player/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/K;->a:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/player/K;->b:Z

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
    iget-object p1, p0, Lcom/apple/android/music/player/K;->a:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/player/K;->b:Z

    .line 4
    .line 5
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->a(Z)V

    .line 6
    .line 7
    .line 8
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
