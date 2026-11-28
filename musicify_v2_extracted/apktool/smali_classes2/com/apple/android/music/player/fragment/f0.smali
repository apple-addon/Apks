.class public final Lcom/apple/android/music/player/fragment/f0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/f0;->a:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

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
    const p1, 0x7f0a06af

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/f0;->a:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/f0;->a:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 2
    .line 3
    const v0, 0x7f0a06af

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
