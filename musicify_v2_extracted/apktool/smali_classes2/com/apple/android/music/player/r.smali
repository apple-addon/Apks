.class public final synthetic Lcom/apple/android/music/player/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/A$a;

.field public final synthetic b:Lq8/o9;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/A$a;Lq8/o9;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/r;->a:Lcom/apple/android/music/player/A$a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/r;->b:Lq8/o9;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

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
    move-result p1

    .line 21
    iget-object v0, p0, Lcom/apple/android/music/player/r;->a:Lcom/apple/android/music/player/A$a;

    .line 22
    .line 23
    iget v0, v0, Lcom/apple/android/music/player/A$a;->M:I

    .line 24
    .line 25
    int-to-float v0, v0

    .line 26
    mul-float/2addr p1, v0

    .line 27
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iget-object p0, p0, Lcom/apple/android/music/player/r;->b:Lq8/o9;

    .line 32
    .line 33
    iget-object p0, p0, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 34
    .line 35
    const-string v0, "bgLineFlexbox"

    .line 36
    .line 37
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 53
    .line 54
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0
.end method
