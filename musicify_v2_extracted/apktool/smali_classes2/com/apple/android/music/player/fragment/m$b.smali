.class public final Lcom/apple/android/music/player/fragment/m$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/m;->E1(ZLandroid/util/Size;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/PlayerTransitionImageView;

.field public final synthetic b:I

.field public final synthetic c:Landroid/util/Size;

.field public final synthetic d:I

.field public final synthetic e:Landroid/view/TextureView;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/PlayerTransitionImageView;ILandroid/util/Size;ILandroid/view/TextureView;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m$b;->a:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player/fragment/m$b;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/m$b;->c:Landroid/util/Size;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/player/fragment/m$b;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/fragment/m$b;->e:Landroid/view/TextureView;

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/android/music/player/fragment/m$b;->f:I

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/android/music/player/fragment/m$b;->g:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m$b;->a:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget v2, p0, Lcom/apple/android/music/player/fragment/m$b;->b:I

    .line 12
    .line 13
    int-to-float v3, v2

    .line 14
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/m$b;->c:Landroid/util/Size;

    .line 15
    .line 16
    invoke-virtual {v4}, Landroid/util/Size;->getWidth()I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    sub-int/2addr v5, v2

    .line 21
    int-to-float v2, v5

    .line 22
    mul-float/2addr v2, p1

    .line 23
    add-float/2addr v2, v3

    .line 24
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    iput v2, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 29
    .line 30
    iget v2, p0, Lcom/apple/android/music/player/fragment/m$b;->d:I

    .line 31
    .line 32
    int-to-float v3, v2

    .line 33
    invoke-virtual {v4}, Landroid/util/Size;->getHeight()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    sub-int/2addr v5, v2

    .line 38
    int-to-float v2, v5

    .line 39
    mul-float/2addr v2, p1

    .line 40
    add-float/2addr v2, v3

    .line 41
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    iput v2, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m$b;->e:Landroid/view/TextureView;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget v2, p0, Lcom/apple/android/music/player/fragment/m$b;->f:I

    .line 57
    .line 58
    int-to-float v3, v2

    .line 59
    invoke-virtual {v4}, Landroid/util/Size;->getWidth()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    sub-int/2addr v5, v2

    .line 64
    int-to-float v2, v5

    .line 65
    mul-float/2addr v2, p1

    .line 66
    add-float/2addr v2, v3

    .line 67
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    iput v2, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 72
    .line 73
    iget p0, p0, Lcom/apple/android/music/player/fragment/m$b;->g:I

    .line 74
    .line 75
    int-to-float v2, p0

    .line 76
    invoke-virtual {v4}, Landroid/util/Size;->getHeight()I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    sub-int/2addr v3, p0

    .line 81
    int-to-float p0, v3

    .line 82
    mul-float/2addr p1, p0

    .line 83
    add-float/2addr p1, v2

    .line 84
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    iput p0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method
