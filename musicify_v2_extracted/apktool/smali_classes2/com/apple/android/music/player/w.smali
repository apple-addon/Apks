.class public final synthetic Lcom/apple/android/music/player/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/A;

.field public final synthetic b:F

.field public final synthetic c:Z

.field public final synthetic d:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

.field public final synthetic e:[I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/A;FZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/w;->a:Lcom/apple/android/music/player/A;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player/w;->b:F

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/player/w;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/w;->d:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/w;->e:[I

    .line 13
    .line 14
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
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "null cannot be cast to non-null type kotlin.Float"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p1, Ljava/lang/Float;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Lcom/apple/android/music/player/w;->a:Lcom/apple/android/music/player/A;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget v1, p0, Lcom/apple/android/music/player/w;->b:F

    .line 27
    .line 28
    iget-boolean v2, p0, Lcom/apple/android/music/player/w;->c:Z

    .line 29
    .line 30
    invoke-static {v0, v1, v2}, Lcom/apple/android/music/player/A;->m0(FFZ)[F

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/apple/android/music/player/w;->d:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/player/w;->e:[I

    .line 37
    .line 38
    invoke-virtual {v1, p0, v0, p1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
