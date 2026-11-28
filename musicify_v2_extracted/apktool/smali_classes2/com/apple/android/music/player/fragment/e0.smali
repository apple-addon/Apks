.class public final Lcom/apple/android/music/player/fragment/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

.field public final synthetic c:[I

.field public final synthetic d:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;ZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;[I)V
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
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/e0;->d:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/player/fragment/e0;->a:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/e0;->b:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/fragment/e0;->c:[I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/e0;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/Float;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v1, 0x0

    .line 16
    add-float/2addr p1, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ljava/lang/Float;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const/high16 v1, 0x3f800000    # 1.0f

    .line 29
    .line 30
    sub-float p1, v1, p1

    .line 31
    .line 32
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/e0;->d:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 33
    .line 34
    iget-object v1, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p0:Lcom/apple/android/music/player/A;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    const/high16 v1, 0x3fc00000    # 1.5f

    .line 40
    .line 41
    invoke-static {p1, v1, v0}, Lcom/apple/android/music/player/A;->m0(FFZ)[F

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/e0;->b:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    sget-object v1, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 51
    .line 52
    const-string v2, "position"

    .line 53
    .line 54
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 65
    .line 66
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/e0;->c:[I

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-virtual {v0, p0, p1, v1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method
