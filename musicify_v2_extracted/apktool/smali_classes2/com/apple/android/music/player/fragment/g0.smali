.class public final Lcom/apple/android/music/player/fragment/g0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public a:Z

.field public final synthetic b:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/g0;->b:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/g0;->a:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/g0;->a:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/g0;->a:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/g0;->b:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 6
    .line 7
    const/4 p1, 0x4

    .line 8
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method
