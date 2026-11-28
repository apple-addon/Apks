.class public final LNj/H;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lei/e;)LUj/d;
    .locals 2

    .line 1
    new-instance v0, LUj/d;

    .line 2
    .line 3
    sget-object v1, LNj/r0$a;->a:LNj/r0$a;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, LNj/u0;->c()LNj/t0;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {p0, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-direct {v0, p0}, LUj/d;-><init>(Lei/e;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public static final b()LUj/d;
    .locals 3

    .line 1
    new-instance v0, LUj/d;

    .line 2
    .line 3
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 8
    .line 9
    sget-object v2, LUj/q;->a:LOj/e;

    .line 10
    .line 11
    invoke-static {v1, v2}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, LUj/d;-><init>(Lei/e;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public static final c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, LL0/a;->c(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static final d(LNj/G;Ljava/util/concurrent/CancellationException;)V
    .locals 2

    .line 1
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/r0$a;->a:LNj/r0$a;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LNj/r0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v1, "Scope cannot be cancelled because it does not have a job: "

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1
.end method

.method public static final e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/p<",
            "-",
            "LNj/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LUj/u;

    .line 2
    .line 3
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p1, v1}, LUj/u;-><init>(Lkotlin/coroutines/Continuation;Lei/e;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-static {v0, p1, v0, p0}, LH1/a;->l(LUj/u;ZLUj/u;Loi/p;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 16
    .line 17
    return-object p0
.end method

.method public static final f(LNj/G;)V
    .locals 0

    .line 1
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LNj/u0;->i(Lei/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static final g(LNj/G;)Z
    .locals 1

    .line 1
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, LNj/r0$a;->a:LNj/r0$a;

    .line 6
    .line 7
    invoke-interface {p0, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, LNj/r0;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, LNj/r0;->isActive()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method
