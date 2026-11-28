.class public final Lcom/apple/android/music/player/fragment/o0;
.super Lv5/s;
.source "MusicApp"


# instance fields
.field public final synthetic a:Landroid/animation/ValueAnimator;

.field public final synthetic b:Z

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:F

.field public final synthetic h:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Landroid/animation/ValueAnimator;ZFFIIF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/o0;->h:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/o0;->a:Landroid/animation/ValueAnimator;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/player/fragment/o0;->b:Z

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/player/fragment/o0;->c:F

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/player/fragment/o0;->d:F

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/android/music/player/fragment/o0;->e:I

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/android/music/player/fragment/o0;->f:I

    .line 17
    .line 18
    iput p8, p0, Lcom/apple/android/music/player/fragment/o0;->g:F

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final c(Lv5/p;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/o0;->h:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 4
    .line 5
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getOutlineProvider()Landroid/view/ViewOutlineProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/apple/android/music/player/fragment/o0;->b:Z

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const/high16 v1, 0x3f800000    # 1.0f

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    :goto_0
    iput v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;->a:F

    .line 22
    .line 23
    iget-object v0, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 24
    .line 25
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->invalidateOutline()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 31
    .line 32
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 33
    .line 34
    iget v1, p0, Lcom/apple/android/music/player/fragment/o0;->c:F

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setX(F)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 40
    .line 41
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 42
    .line 43
    iget v1, p0, Lcom/apple/android/music/player/fragment/o0;->d:F

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/view/View;->setY(F)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 49
    .line 50
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget v1, p0, Lcom/apple/android/music/player/fragment/o0;->e:I

    .line 57
    .line 58
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 59
    .line 60
    iget v1, p0, Lcom/apple/android/music/player/fragment/o0;->f:I

    .line 61
    .line 62
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 63
    .line 64
    iget-object v1, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 65
    .line 66
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 72
    .line 73
    iget-object p1, p1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 74
    .line 75
    iget p0, p0, Lcom/apple/android/music/player/fragment/o0;->g:F

    .line 76
    .line 77
    invoke-virtual {p1, p0}, Landroid/view/View;->setAlpha(F)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final e(Lv5/p;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Lv5/p;->y(Lv5/p$d;)Lv5/p;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final f(Lv5/p;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/o0;->a:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->start()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
