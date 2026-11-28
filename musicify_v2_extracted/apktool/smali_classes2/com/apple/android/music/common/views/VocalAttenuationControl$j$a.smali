.class public final Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1$3"
    f = "VocalAttenuationControl.kt"
    l = {
        0x1d9
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/views/VocalAttenuationControl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/views/VocalAttenuationControl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;->a:I

    .line 5
    .line 6
    if-eqz v2, :cond_1

    .line 7
    .line 8
    if-ne v2, v0, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput v0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;->a:I

    .line 26
    .line 27
    const-wide/16 v2, 0x64

    .line 28
    .line 29
    invoke-static {v2, v3, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-ne p1, v1, :cond_2

    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_2
    :goto_0
    new-instance p1, Landroid/animation/AnimatorSet;

    .line 37
    .line 38
    invoke-direct {p1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 44
    .line 45
    iget-object v1, v1, Lq8/eg;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    iget v2, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->h:I

    .line 52
    .line 53
    filled-new-array {v1, v2}, [I

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const-wide/16 v2, 0x2ee

    .line 62
    .line 63
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 64
    .line 65
    .line 66
    new-instance v2, Landroid/view/animation/PathInterpolator;

    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    const v4, 0x3eb33333    # 0.35f

    .line 70
    .line 71
    .line 72
    const/high16 v5, 0x3f800000    # 1.0f

    .line 73
    .line 74
    invoke-direct {v2, v5, v3, v4, v5}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 78
    .line 79
    .line 80
    new-instance v2, Lcom/apple/android/music/common/views/x0;

    .line 81
    .line 82
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/views/x0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 86
    .line 87
    .line 88
    sget v2, Lcom/apple/android/music/common/views/VocalAttenuationControl;->a0:F

    .line 89
    .line 90
    invoke-static {p0, v2}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->h(Lcom/apple/android/music/common/views/VocalAttenuationControl;F)LN7/b;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    const/4 v2, 0x2

    .line 95
    new-array v2, v2, [Landroid/animation/Animator;

    .line 96
    .line 97
    const/4 v3, 0x0

    .line 98
    aput-object v1, v2, v3

    .line 99
    .line 100
    aput-object p0, v2, v0

    .line 101
    .line 102
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    check-cast p0, Ljava/util/Collection;

    .line 107
    .line 108
    invoke-virtual {p1, p0}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->start()V

    .line 112
    .line 113
    .line 114
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object p0
.end method
