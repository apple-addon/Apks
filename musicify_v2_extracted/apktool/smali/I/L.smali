.class public final LI/L;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/l;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lp1/D0$a;->a:Lp1/D0$a;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lp1/D0;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lz0/m0;->a(Lei/e;)Lz0/k0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0, p0, p1}, Lz0/k0;->o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    new-instance p1, LI/K;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {p1, p0, v1}, LI/K;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0}, Lp1/D0;->d0()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method
