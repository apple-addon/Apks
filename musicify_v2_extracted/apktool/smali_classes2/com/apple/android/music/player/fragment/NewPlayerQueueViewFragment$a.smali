.class public final Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->Q1(I)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final a:Landroid/animation/ArgbEvaluator;

.field public final b:Landroid/animation/FloatEvaluator;

.field public final c:[I

.field public final d:[F

.field public final synthetic e:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->e:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->f:I

    .line 7
    .line 8
    new-instance p2, Landroid/animation/ArgbEvaluator;

    .line 9
    .line 10
    invoke-direct {p2}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->a:Landroid/animation/ArgbEvaluator;

    .line 14
    .line 15
    new-instance p2, Landroid/animation/FloatEvaluator;

    .line 16
    .line 17
    invoke-direct {p2}, Landroid/animation/FloatEvaluator;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->b:Landroid/animation/FloatEvaluator;

    .line 21
    .line 22
    iget-object p2, p1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    const-string v1, "queueSheetBinding"

    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    iget-object p2, p2, Lq8/oa;->d0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getBottomFadeColors()[I

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->c:[I

    .line 36
    .line 37
    iget-object p1, p1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p1, Lq8/oa;->d0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getBottomFadePositions()[F

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->d:[F

    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_1
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 10

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->e:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 11
    .line 12
    iget v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->f:I

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->z0:[I

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->B0:[I

    .line 20
    .line 21
    :goto_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    array-length v3, v2

    .line 25
    new-array v3, v3, [I

    .line 26
    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->A0:[F

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->C0:[F

    .line 33
    .line 34
    :goto_1
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    array-length v4, v1

    .line 38
    new-array v4, v4, [F

    .line 39
    .line 40
    array-length v5, v2

    .line 41
    const/4 v6, 0x0

    .line 42
    :goto_2
    if-ge v6, v5, :cond_2

    .line 43
    .line 44
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->a:Landroid/animation/ArgbEvaluator;

    .line 45
    .line 46
    iget-object v8, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->c:[I

    .line 47
    .line 48
    aget v8, v8, v6

    .line 49
    .line 50
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    aget v9, v2, v6

    .line 55
    .line 56
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    invoke-virtual {v7, p1, v8, v9}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    const-string v8, "null cannot be cast to non-null type kotlin.Int"

    .line 65
    .line 66
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    check-cast v7, Ljava/lang/Integer;

    .line 70
    .line 71
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    aput v7, v3, v6

    .line 76
    .line 77
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->b:Landroid/animation/FloatEvaluator;

    .line 78
    .line 79
    iget-object v8, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;->d:[F

    .line 80
    .line 81
    aget v8, v8, v6

    .line 82
    .line 83
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    aget v9, v1, v6

    .line 88
    .line 89
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 90
    .line 91
    .line 92
    move-result-object v9

    .line 93
    invoke-virtual {v7, p1, v8, v9}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    const-string v8, "evaluate(...)"

    .line 98
    .line 99
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    aput v7, v4, v6

    .line 107
    .line 108
    add-int/lit8 v6, v6, 0x1

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 112
    .line 113
    if-eqz p0, :cond_3

    .line 114
    .line 115
    iget-object p0, p0, Lq8/oa;->d0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 116
    .line 117
    invoke-virtual {p0, v3, v4}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b([I[F)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_3
    const-string p0, "queueSheetBinding"

    .line 122
    .line 123
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    const/4 p0, 0x0

    .line 127
    throw p0
.end method
