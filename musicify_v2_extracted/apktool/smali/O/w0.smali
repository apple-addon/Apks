.class public final LO/w0;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingMouseWheelEvents$1"
    f = "MouseWheelScrollable.kt"
    l = {
        0x87,
        0x8a
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LO/o0;


# direct methods
.method public constructor <init>(LO/o0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/o0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/w0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/w0;->c:LO/o0;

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
    .locals 1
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
    new-instance v0, LO/w0;

    .line 2
    .line 3
    iget-object p0, p0, LO/w0;->c:LO/o0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LO/w0;-><init>(LO/o0;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LO/w0;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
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
    invoke-virtual {p0, p1, p2}, LO/w0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/w0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/w0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LO/w0;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LO/w0;->c:LO/o0;

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    const/4 v9, 0x2

    .line 9
    const/4 v10, 0x1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    if-eq v1, v10, :cond_2

    .line 13
    .line 14
    if-ne v1, v9, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, LO/w0;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, LNj/G;

    .line 19
    .line 20
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    move-object v7, p0

    .line 24
    :cond_0
    move-object p1, v1

    .line 25
    goto :goto_3

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    move-object p0, v0

    .line 28
    goto :goto_4

    .line 29
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    .line 33
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_2
    iget-object v1, p0, LO/w0;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, LNj/G;

    .line 40
    .line 41
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LO/w0;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, LNj/G;

    .line 51
    .line 52
    :goto_0
    :try_start_2
    invoke-interface {p1}, LNj/G;->getCoroutineContext()Lei/e;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1}, LNj/u0;->m(Lei/e;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    iget-object v1, v2, LO/o0;->e:LPj/c;

    .line 63
    .line 64
    iput-object p1, p0, LO/w0;->b:Ljava/lang/Object;

    .line 65
    .line 66
    iput v10, p0, LO/w0;->a:I

    .line 67
    .line 68
    invoke-virtual {v1, p0}, LPj/c;->F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    if-ne v1, v0, :cond_4

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    move-object v11, v1

    .line 76
    move-object v1, p1

    .line 77
    move-object p1, v11

    .line 78
    :goto_1
    move-object v4, p1

    .line 79
    check-cast v4, LO/o0$a;

    .line 80
    .line 81
    iget-object p1, v2, LO/o0;->d:LO1/c;

    .line 82
    .line 83
    sget v3, LO/m0;->a:F

    .line 84
    .line 85
    invoke-interface {p1, v3}, LO1/c;->A1(F)F

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    iget-object p1, v2, LO/o0;->d:LO1/c;

    .line 90
    .line 91
    sget v3, LO/m0;->b:F

    .line 92
    .line 93
    invoke-interface {p1, v3}, LO1/c;->A1(F)F

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    iget-object v3, v2, LO/o0;->a:LO/m1;

    .line 98
    .line 99
    iput-object v1, p0, LO/w0;->b:Ljava/lang/Object;

    .line 100
    .line 101
    iput v9, p0, LO/w0;->a:I

    .line 102
    .line 103
    move-object v7, p0

    .line 104
    invoke-static/range {v2 .. v7}, LO/o0;->a(LO/o0;LO/m1;LO/o0$a;FFLgi/c;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 108
    if-ne p0, v0, :cond_0

    .line 109
    .line 110
    :goto_2
    return-object v0

    .line 111
    :goto_3
    move-object p0, v7

    .line 112
    goto :goto_0

    .line 113
    :cond_5
    iput-object v8, v2, LO/o0;->g:LNj/J0;

    .line 114
    .line 115
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0

    .line 118
    :goto_4
    iput-object v8, v2, LO/o0;->g:LNj/J0;

    .line 119
    .line 120
    throw p0
.end method
