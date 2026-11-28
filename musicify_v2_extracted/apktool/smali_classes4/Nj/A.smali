.class public final LNj/A;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lei/e;Lei/e;Z)Lei/e;
    .locals 4

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    new-instance v1, LNj/x;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2}, LNj/x;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lei/e;->fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    new-instance v2, LNj/x;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-direct {v2, v3}, LNj/x;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, v0, v2}, Lei/e;->fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    invoke-interface {p0, p1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_0
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 45
    .line 46
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 50
    .line 51
    sget-object p1, Lei/f;->a:Lei/f;

    .line 52
    .line 53
    new-instance v2, LNj/y;

    .line 54
    .line 55
    invoke-direct {v2, v1, p2}, LNj/y;-><init>(Lkotlin/jvm/internal/F;Z)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p0, p1, v2}, Lei/e;->fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Lei/e;

    .line 63
    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    iget-object p2, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p2, Lei/e;

    .line 69
    .line 70
    new-instance v0, LNj/z;

    .line 71
    .line 72
    const/4 v2, 0x0

    .line 73
    const/4 v3, 0x0

    .line 74
    invoke-direct {v0, v2, v3}, LNj/z;-><init>(IB)V

    .line 75
    .line 76
    .line 77
    invoke-interface {p2, p1, v0}, Lei/e;->fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 82
    .line 83
    :cond_1
    iget-object p1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast p1, Lei/e;

    .line 86
    .line 87
    invoke-interface {p0, p1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0
.end method

.method public static final b(LNj/G;Lei/e;)Lei/e;
    .locals 1

    .line 1
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-static {p0, p1, v0}, LNj/A;->a(Lei/e;Lei/e;Z)Lei/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 11
    .line 12
    if-eq p0, p1, :cond_0

    .line 13
    .line 14
    sget-object v0, Lei/d$a;->a:Lei/d$a;

    .line 15
    .line 16
    invoke-interface {p0, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-interface {p0, p1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :cond_0
    return-object p0
.end method

.method public static final c(Lkotlin/coroutines/Continuation;Lei/e;Ljava/lang/Object;)LNj/U0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;",
            "Lei/e;",
            "Ljava/lang/Object;",
            ")",
            "LNj/U0<",
            "*>;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lgi/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    sget-object v0, LNj/V0;->a:LNj/V0;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    check-cast p0, Lgi/d;

    .line 16
    .line 17
    :cond_1
    instance-of v0, p0, LNj/V;

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    invoke-interface {p0}, Lgi/d;->getCallerFrame()Lgi/d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-nez p0, :cond_3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_3
    instance-of v0, p0, LNj/U0;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    move-object v1, p0

    .line 34
    check-cast v1, LNj/U0;

    .line 35
    .line 36
    :goto_0
    if-eqz v1, :cond_4

    .line 37
    .line 38
    invoke-virtual {v1, p1, p2}, LNj/U0;->F0(Lei/e;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_4
    :goto_1
    return-object v1
.end method
