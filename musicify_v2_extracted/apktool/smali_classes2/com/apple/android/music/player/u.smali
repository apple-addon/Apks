.class public final synthetic Lcom/apple/android/music/player/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:F

.field public final synthetic c:Lkotlin/jvm/internal/C;

.field public final synthetic d:Lcom/apple/android/music/player/A;

.field public final synthetic e:F

.field public final synthetic f:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

.field public final synthetic g:[I


# direct methods
.method public synthetic constructor <init>(ZFLkotlin/jvm/internal/C;Lcom/apple/android/music/player/A;FLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/player/u;->a:Z

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player/u;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/u;->c:Lkotlin/jvm/internal/C;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/u;->d:Lcom/apple/android/music/player/A;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/player/u;->e:F

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/player/u;->f:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/player/u;->g:[I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 3

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/u;->c:Lkotlin/jvm/internal/C;

    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/apple/android/music/player/u;->a:Z

    .line 9
    .line 10
    iget v2, p0, Lcom/apple/android/music/player/u;->b:F

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget v0, v0, Lkotlin/jvm/internal/C;->a:F

    .line 19
    .line 20
    mul-float/2addr p1, v0

    .line 21
    add-float/2addr p1, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iget v0, v0, Lkotlin/jvm/internal/C;->a:F

    .line 28
    .line 29
    mul-float/2addr p1, v0

    .line 30
    sub-float p1, v2, p1

    .line 31
    .line 32
    :goto_0
    const/4 v0, 0x0

    .line 33
    cmpg-float v0, p1, v0

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/player/u;->d:Lcom/apple/android/music/player/A;

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {v1}, Lcom/apple/android/music/player/A;->n0(Z)[F

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 48
    .line 49
    cmpg-float v0, p1, v0

    .line 50
    .line 51
    if-nez v0, :cond_2

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-static {v1}, Lcom/apple/android/music/player/A;->l0(Z)[F

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget v0, p0, Lcom/apple/android/music/player/u;->e:F

    .line 65
    .line 66
    invoke-static {p1, v0, v1}, Lcom/apple/android/music/player/A;->m0(FFZ)[F

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :goto_1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-object v1, p0, Lcom/apple/android/music/player/u;->f:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 75
    .line 76
    iget-object p0, p0, Lcom/apple/android/music/player/u;->g:[I

    .line 77
    .line 78
    invoke-virtual {v1, p0, v0, p1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
