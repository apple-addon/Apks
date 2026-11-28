.class public final Lcom/apple/android/music/player/fragment/n0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic j:I

.field public final synthetic k:F

.field public final synthetic l:F

.field public final synthetic x:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;ZFFFFIIIIFF)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/n0;->x:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/player/fragment/n0;->a:Z

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/player/fragment/n0;->b:F

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/player/fragment/n0;->c:F

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/player/fragment/n0;->d:F

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/android/music/player/fragment/n0;->e:F

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/android/music/player/fragment/n0;->f:I

    .line 17
    .line 18
    iput p8, p0, Lcom/apple/android/music/player/fragment/n0;->g:I

    .line 19
    .line 20
    iput p9, p0, Lcom/apple/android/music/player/fragment/n0;->h:I

    .line 21
    .line 22
    iput p10, p0, Lcom/apple/android/music/player/fragment/n0;->j:I

    .line 23
    .line 24
    iput p11, p0, Lcom/apple/android/music/player/fragment/n0;->k:F

    .line 25
    .line 26
    iput p12, p0, Lcom/apple/android/music/player/fragment/n0;->l:F

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/n0;->x:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 6
    .line 7
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 8
    .line 9
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getOutlineProvider()Landroid/view/ViewOutlineProvider;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;

    .line 16
    .line 17
    iget-boolean v2, p0, Lcom/apple/android/music/player/fragment/n0;->a:Z

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const/high16 v2, 0x3f800000    # 1.0f

    .line 22
    .line 23
    sub-float/2addr v2, p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v2, p1

    .line 26
    :goto_0
    iput v2, v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;->a:F

    .line 27
    .line 28
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 29
    .line 30
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/view/View;->invalidateOutline()V

    .line 33
    .line 34
    .line 35
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 36
    .line 37
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 38
    .line 39
    iget v2, p0, Lcom/apple/android/music/player/fragment/n0;->c:F

    .line 40
    .line 41
    iget v3, p0, Lcom/apple/android/music/player/fragment/n0;->b:F

    .line 42
    .line 43
    sub-float/2addr v2, v3

    .line 44
    mul-float/2addr v2, p1

    .line 45
    add-float/2addr v2, v3

    .line 46
    invoke-virtual {v1, v2}, Landroid/view/View;->setX(F)V

    .line 47
    .line 48
    .line 49
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 50
    .line 51
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 52
    .line 53
    iget v2, p0, Lcom/apple/android/music/player/fragment/n0;->e:F

    .line 54
    .line 55
    iget v3, p0, Lcom/apple/android/music/player/fragment/n0;->d:F

    .line 56
    .line 57
    sub-float/2addr v2, v3

    .line 58
    mul-float/2addr v2, p1

    .line 59
    add-float/2addr v2, v3

    .line 60
    invoke-virtual {v1, v2}, Landroid/view/View;->setY(F)V

    .line 61
    .line 62
    .line 63
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 64
    .line 65
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 66
    .line 67
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget v2, p0, Lcom/apple/android/music/player/fragment/n0;->f:I

    .line 72
    .line 73
    int-to-float v3, v2

    .line 74
    iget v4, p0, Lcom/apple/android/music/player/fragment/n0;->g:I

    .line 75
    .line 76
    sub-int/2addr v4, v2

    .line 77
    int-to-float v2, v4

    .line 78
    mul-float/2addr v2, p1

    .line 79
    add-float/2addr v2, v3

    .line 80
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    iput v2, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 85
    .line 86
    iget v2, p0, Lcom/apple/android/music/player/fragment/n0;->h:I

    .line 87
    .line 88
    int-to-float v3, v2

    .line 89
    iget v4, p0, Lcom/apple/android/music/player/fragment/n0;->j:I

    .line 90
    .line 91
    sub-int/2addr v4, v2

    .line 92
    int-to-float v2, v4

    .line 93
    mul-float/2addr v2, p1

    .line 94
    add-float/2addr v2, v3

    .line 95
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    iput v2, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 100
    .line 101
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 102
    .line 103
    iget-object v2, v2, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 104
    .line 105
    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 106
    .line 107
    .line 108
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 109
    .line 110
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 111
    .line 112
    iget v1, p0, Lcom/apple/android/music/player/fragment/n0;->l:F

    .line 113
    .line 114
    iget p0, p0, Lcom/apple/android/music/player/fragment/n0;->k:F

    .line 115
    .line 116
    sub-float/2addr v1, p0

    .line 117
    mul-float/2addr v1, p1

    .line 118
    add-float/2addr v1, p0

    .line 119
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 120
    .line 121
    .line 122
    return-void
.end method
