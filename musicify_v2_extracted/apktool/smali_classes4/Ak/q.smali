.class public final LAk/q;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LAk/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LAk/d<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p1, LAk/q$a;

    .line 15
    .line 16
    invoke-direct {p1, p0}, LAk/q$a;-><init>(LAk/d;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, LNj/l;->u(Loi/l;)V

    .line 20
    .line 21
    .line 22
    new-instance p1, LAk/q$b;

    .line 23
    .line 24
    invoke-direct {p1, v0}, LAk/q$b;-><init>(LNj/l;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0, p1}, LAk/d;->l0(LAk/f;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    return-object p0
.end method

.method public static final b(LAk/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LAk/d<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p1, LAk/q$c;

    .line 15
    .line 16
    invoke-direct {p1, p0}, LAk/q$c;-><init>(LAk/d;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, LNj/l;->u(Loi/l;)V

    .line 20
    .line 21
    .line 22
    new-instance p1, LAk/q$d;

    .line 23
    .line 24
    invoke-direct {p1, v0}, LAk/q$d;-><init>(LNj/l;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0, p1}, LAk/d;->l0(LAk/f;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    return-object p0
.end method

.method public static final c(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Lfi/a;
    .locals 4

    .line 1
    instance-of v0, p1, LAk/t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LAk/t;

    .line 7
    .line 8
    iget v1, v0, LAk/t;->b:I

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
    iput v1, v0, LAk/t;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LAk/t;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LAk/t;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LAk/t;->b:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-eq v2, v3, :cond_1

    .line 35
    .line 36
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    new-instance p0, Lai/h;

    .line 48
    .line 49
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iput v3, v0, LAk/t;->b:I

    .line 57
    .line 58
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 59
    .line 60
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    new-instance v3, LAk/u;

    .line 65
    .line 66
    invoke-direct {v3, v0, p0}, LAk/u;-><init>(LAk/t;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v2, v3}, LXj/f;->c0(Lei/e;Ljava/lang/Runnable;)V

    .line 70
    .line 71
    .line 72
    return-object v1
.end method
