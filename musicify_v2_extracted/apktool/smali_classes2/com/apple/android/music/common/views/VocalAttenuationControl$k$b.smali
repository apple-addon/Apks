.class public final Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1$3"
    f = "VocalAttenuationControl.kt"
    l = {
        0x179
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
            "Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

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
    new-instance p1, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;->a:I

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
    iput v0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;->a:I

    .line 26
    .line 27
    const-wide/16 v2, 0xc8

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
    new-instance v1, LQ2/c;

    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 44
    .line 45
    iget v2, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->h:I

    .line 46
    .line 47
    int-to-float v2, v2

    .line 48
    invoke-direct {v1, v2}, LQ2/c;-><init>(F)V

    .line 49
    .line 50
    .line 51
    new-instance v2, LQ2/e;

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const v4, 0x7f070231

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    invoke-direct {v2, v3}, LQ2/e;-><init>(F)V

    .line 69
    .line 70
    .line 71
    const v3, 0x3f5c28f6    # 0.86f

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v3}, LQ2/e;->a(F)V

    .line 75
    .line 76
    .line 77
    const/high16 v3, 0x43af0000    # 350.0f

    .line 78
    .line 79
    invoke-virtual {v2, v3}, LQ2/e;->b(F)V

    .line 80
    .line 81
    .line 82
    new-instance v3, LN7/b;

    .line 83
    .line 84
    new-instance v4, LQ2/d;

    .line 85
    .line 86
    invoke-direct {v4, v1}, LQ2/d;-><init>(LQ2/c;)V

    .line 87
    .line 88
    .line 89
    const/4 v1, 0x0

    .line 90
    iput v1, v4, LQ2/b;->a:F

    .line 91
    .line 92
    iput v1, v4, LQ2/b;->h:F

    .line 93
    .line 94
    iput-object v2, v4, LQ2/d;->s:LQ2/e;

    .line 95
    .line 96
    new-instance v1, Lcom/apple/android/music/common/views/y0;

    .line 97
    .line 98
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/views/y0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4, v1}, LQ2/b;->b(LQ2/b$j;)V

    .line 102
    .line 103
    .line 104
    const/4 v1, 0x0

    .line 105
    invoke-direct {v3, v4, v1}, LN7/b;-><init>(LQ2/d;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sget v1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->b0:F

    .line 109
    .line 110
    invoke-static {p0, v1}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->h(Lcom/apple/android/music/common/views/VocalAttenuationControl;F)LN7/b;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    const/4 v1, 0x2

    .line 115
    new-array v1, v1, [Landroid/animation/Animator;

    .line 116
    .line 117
    const/4 v2, 0x0

    .line 118
    aput-object v3, v1, v2

    .line 119
    .line 120
    aput-object p0, v1, v0

    .line 121
    .line 122
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    check-cast p0, Ljava/util/Collection;

    .line 127
    .line 128
    invoke-virtual {p1, p0}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->start()V

    .line 132
    .line 133
    .line 134
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0
.end method
