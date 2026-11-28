.class public final LO/B;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Float;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2"
    f = "Scrollable.kt"
    l = {
        0x418
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/C;

.field public b:LI/n;

.field public c:I

.field public final synthetic d:F

.field public final synthetic e:LO/C;

.field public final synthetic f:LO/i1$a;


# direct methods
.method public constructor <init>(FLO/C;LO/i1$a;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput p1, p0, LO/B;->d:F

    .line 2
    .line 3
    iput-object p2, p0, LO/B;->e:LO/C;

    .line 4
    .line 5
    iput-object p3, p0, LO/B;->f:LO/i1$a;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, LO/B;

    .line 2
    .line 3
    iget-object v0, p0, LO/B;->f:LO/i1$a;

    .line 4
    .line 5
    iget v1, p0, LO/B;->d:F

    .line 6
    .line 7
    iget-object p0, p0, LO/B;->e:LO/C;

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, LO/B;-><init>(FLO/C;LO/i1$a;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LO/B;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/B;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LO/B;->c:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, LO/B;->b:LI/n;

    .line 11
    .line 12
    iget-object p0, p0, LO/B;->a:Lkotlin/jvm/internal/C;

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget p1, p0, LO/B;->d:F

    .line 30
    .line 31
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const/high16 v3, 0x3f800000    # 1.0f

    .line 36
    .line 37
    cmpl-float v1, v1, v3

    .line 38
    .line 39
    if-lez v1, :cond_3

    .line 40
    .line 41
    new-instance v1, Lkotlin/jvm/internal/C;

    .line 42
    .line 43
    invoke-direct {v1}, Lkotlin/jvm/internal/C;-><init>()V

    .line 44
    .line 45
    .line 46
    iput p1, v1, Lkotlin/jvm/internal/C;->a:F

    .line 47
    .line 48
    new-instance v3, Lkotlin/jvm/internal/C;

    .line 49
    .line 50
    invoke-direct {v3}, Lkotlin/jvm/internal/C;-><init>()V

    .line 51
    .line 52
    .line 53
    const/16 v4, 0x1c

    .line 54
    .line 55
    const/4 v5, 0x0

    .line 56
    invoke-static {v5, p1, v4}, LGj/p;->b(FFI)LI/n;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :try_start_1
    iget-object v4, p0, LO/B;->e:LO/C;

    .line 61
    .line 62
    iget-object v5, v4, LO/C;->a:LI/y;

    .line 63
    .line 64
    iget-object v6, p0, LO/B;->f:LO/i1$a;

    .line 65
    .line 66
    new-instance v7, LO/A;

    .line 67
    .line 68
    invoke-direct {v7, v3, v6, v1, v4}, LO/A;-><init>(Lkotlin/jvm/internal/C;LO/i1$a;Lkotlin/jvm/internal/C;LO/C;)V

    .line 69
    .line 70
    .line 71
    iput-object v1, p0, LO/B;->a:Lkotlin/jvm/internal/C;

    .line 72
    .line 73
    iput-object p1, p0, LO/B;->b:LI/n;

    .line 74
    .line 75
    iput v2, p0, LO/B;->c:I

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    invoke-static {p1, v5, v2, v7, p0}, LI/v0;->d(LI/n;LI/y;ZLoi/l;Lgi/c;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 82
    if-ne p0, v0, :cond_2

    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_2
    move-object p0, v1

    .line 86
    goto :goto_0

    .line 87
    :catch_0
    move-object v0, p1

    .line 88
    move-object p0, v1

    .line 89
    :catch_1
    invoke-virtual {v0}, LI/n;->d()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Ljava/lang/Number;

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    iput p1, p0, Lkotlin/jvm/internal/C;->a:F

    .line 100
    .line 101
    :goto_0
    iget p1, p0, Lkotlin/jvm/internal/C;->a:F

    .line 102
    .line 103
    :cond_3
    new-instance p0, Ljava/lang/Float;

    .line 104
    .line 105
    invoke-direct {p0, p1}, Ljava/lang/Float;-><init>(F)V

    .line 106
    .line 107
    .line 108
    return-object p0
.end method
