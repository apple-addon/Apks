.class public final LNj/S0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LNj/R0;Loi/p;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "T::TU;>(",
            "LNj/R0<",
            "TU;-TT;>;",
            "Loi/p<",
            "-",
            "LNj/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LUj/u;->d:Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LNj/S;->d(Lei/e;)LNj/P;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-wide v1, p0, LNj/R0;->e:J

    .line 12
    .line 13
    iget-object v3, p0, LNj/a;->c:Lei/e;

    .line 14
    .line 15
    invoke-interface {v0, v1, v2, p0, v3}, LNj/P;->h(JLjava/lang/Runnable;Lei/e;)LNj/a0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, LNj/c0;

    .line 20
    .line 21
    invoke-direct {v1, v0}, LNj/c0;-><init>(LNj/a0;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, v1}, LNj/u0;->l(LNj/r0;LNj/w0;)LNj/a0;

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-static {p0, v0, p0, p1}, LH1/a;->l(LUj/u;ZLUj/u;Loi/p;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static final b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(J",
            "Loi/p<",
            "-",
            "LNj/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p0, v0

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LNj/R0;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1, p3}, LNj/R0;-><init>(JLkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, p2}, LNj/S0;->a(LNj/R0;Loi/p;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance p0, LNj/Q0;

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    const-string p2, "Timed out immediately"

    .line 23
    .line 24
    invoke-direct {p0, p2, p1}, LNj/Q0;-><init>(Ljava/lang/String;LNj/R0;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public static final c(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(J",
            "Loi/p<",
            "-",
            "LNj/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LNj/S;->e(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p0, p1, p2, p3}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(J",
            "Loi/p<",
            "-",
            "LNj/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, LNj/S0$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LNj/S0$a;

    .line 7
    .line 8
    iget v1, v0, LNj/S0$a;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LNj/S0$a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LNj/S0$a;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LNj/S0$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LNj/S0$a;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LNj/S0$a;->b:Lkotlin/jvm/internal/F;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    return-object p3

    .line 42
    :catch_0
    move-exception p1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    const-wide/16 v4, 0x0

    .line 56
    .line 57
    cmp-long p3, p0, v4

    .line 58
    .line 59
    if-gtz p3, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    new-instance p3, Lkotlin/jvm/internal/F;

    .line 63
    .line 64
    invoke-direct {p3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 65
    .line 66
    .line 67
    :try_start_1
    iput-object p2, v0, LNj/S0$a;->a:Loi/p;

    .line 68
    .line 69
    iput-object p3, v0, LNj/S0$a;->b:Lkotlin/jvm/internal/F;

    .line 70
    .line 71
    iput v3, v0, LNj/S0$a;->d:I

    .line 72
    .line 73
    new-instance v2, LNj/R0;

    .line 74
    .line 75
    invoke-direct {v2, p0, p1, v0}, LNj/R0;-><init>(JLkotlin/coroutines/Continuation;)V

    .line 76
    .line 77
    .line 78
    iput-object v2, p3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-static {v2, p2}, LNj/S0;->a(LNj/R0;Loi/p;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_1

    .line 84
    if-ne p0, v1, :cond_4

    .line 85
    .line 86
    return-object v1

    .line 87
    :cond_4
    return-object p0

    .line 88
    :catch_1
    move-exception p1

    .line 89
    move-object p0, p3

    .line 90
    :goto_1
    iget-object p2, p1, LNj/Q0;->a:LNj/R0;

    .line 91
    .line 92
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 93
    .line 94
    if-ne p2, p0, :cond_5

    .line 95
    .line 96
    :goto_2
    const/4 p0, 0x0

    .line 97
    return-object p0

    .line 98
    :cond_5
    throw p1
.end method
