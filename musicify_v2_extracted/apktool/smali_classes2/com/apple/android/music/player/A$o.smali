.class public final Lcom/apple/android/music/player/A$o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A;->j0(Lcom/apple/android/music/player/A$a;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final a:Landroid/animation/ArgbEvaluator;

.field public final synthetic b:[I

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:Lcom/apple/android/music/player/A;

.field public final synthetic e:[I

.field public final synthetic f:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;


# direct methods
.method public constructor <init>([ILjava/util/ArrayList;Lcom/apple/android/music/player/A;[ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/A$o;->b:[I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/A$o;->c:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/A$o;->d:Lcom/apple/android/music/player/A;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/A$o;->e:[I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/A$o;->f:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 13
    .line 14
    new-instance p1, Landroid/animation/ArgbEvaluator;

    .line 15
    .line 16
    invoke-direct {p1}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/player/A$o;->a:Landroid/animation/ArgbEvaluator;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 5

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
    iget-object v0, p0, Lcom/apple/android/music/player/A$o;->a:Landroid/animation/ArgbEvaluator;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/player/A$o;->c:Ljava/util/ArrayList;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Ljava/lang/Number;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    iget-object v4, p0, Lcom/apple/android/music/player/A$o;->b:[I

    .line 37
    .line 38
    aget v3, v4, v3

    .line 39
    .line 40
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v4, p0, Lcom/apple/android/music/player/A$o;->d:Lcom/apple/android/music/player/A;

    .line 45
    .line 46
    iget-object v4, v4, Lcom/apple/android/music/player/A;->P:[I

    .line 47
    .line 48
    aget v4, v4, v2

    .line 49
    .line 50
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v0, p1, v3, v4}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 59
    .line 60
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast p1, Ljava/lang/Integer;

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/player/A$o;->e:[I

    .line 74
    .line 75
    if-ge v2, v0, :cond_0

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    check-cast v4, Ljava/lang/Number;

    .line 82
    .line 83
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    aput p1, v3, v4

    .line 88
    .line 89
    add-int/lit8 v2, v2, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/A$o;->f:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 93
    .line 94
    iget-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->h:[F

    .line 95
    .line 96
    const/4 v0, 0x0

    .line 97
    invoke-virtual {p0, v3, p1, v0}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method
