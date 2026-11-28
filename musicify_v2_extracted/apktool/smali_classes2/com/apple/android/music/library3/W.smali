.class public Lcom/apple/android/music/library3/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;


# direct methods
.method public static b(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/Continuation;Loi/p;)Lkotlin/coroutines/Continuation;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p2, Lgi/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p2, Lgi/a;

    .line 11
    .line 12
    invoke-virtual {p2, p0, p1}, Lgi/a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lei/f;->a:Lei/f;

    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    new-instance v0, Lfi/b;

    .line 26
    .line 27
    invoke-direct {v0, p1, p0, p2}, Lfi/b;-><init>(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/Continuation;Loi/p;)V

    .line 28
    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_1
    new-instance v1, Lfi/c;

    .line 32
    .line 33
    invoke-direct {v1, p1, v0, p2, p0}, Lfi/c;-><init>(Lkotlin/coroutines/Continuation;Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public static c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lgi/c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, Lgi/c;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0}, Lgi/c;->intercepted()Lkotlin/coroutines/Continuation;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    return-object v0

    .line 25
    :cond_2
    :goto_1
    return-object p0
.end method

.method public static final d(LO/e1;Loi/a;Lz0/n;)LCk/u0;
    .locals 7

    .line 1
    const-string v0, "scrollableState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "pixelAmountProvider"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x3b679380

    .line 12
    .line 13
    .line 14
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 22
    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    sget-object v0, Lz0/V;->a:Lz0/S;

    .line 26
    .line 27
    invoke-interface {p2}, Lz0/n;->p()Lei/e;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v2, Lz0/e1;

    .line 32
    .line 33
    invoke-direct {v2, v0}, Lz0/e1;-><init>(Lei/e;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    move-object v0, v2

    .line 40
    :cond_0
    check-cast v0, LNj/G;

    .line 41
    .line 42
    invoke-static {p1, p2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-wide/16 v2, 0x64

    .line 47
    .line 48
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-static {v4, p2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    const v5, 0x6e6c34f1

    .line 57
    .line 58
    .line 59
    invoke-interface {p2, v5}, Lz0/n;->P(I)V

    .line 60
    .line 61
    .line 62
    invoke-interface {p2, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    invoke-interface {p2, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    or-int/2addr v5, v6

    .line 71
    invoke-interface {p2, v2, v3}, Lz0/n;->f(J)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    or-int/2addr v2, v5

    .line 76
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    if-nez v2, :cond_1

    .line 81
    .line 82
    if-ne v3, v1, :cond_2

    .line 83
    .line 84
    :cond_1
    new-instance v3, LCk/u0;

    .line 85
    .line 86
    new-instance v1, LCk/z0;

    .line 87
    .line 88
    const/4 v2, 0x0

    .line 89
    invoke-direct {v1, p1, v2, v4}, LCk/z0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-direct {v3, p0, v0, v1}, LCk/u0;-><init>(LO/e1;LNj/G;LCk/z0;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_2
    check-cast v3, LCk/u0;

    .line 99
    .line 100
    invoke-interface {p2}, Lz0/n;->J()V

    .line 101
    .line 102
    .line 103
    invoke-interface {p2}, Lz0/n;->J()V

    .line 104
    .line 105
    .line 106
    return-object v3
.end method

.method public static e(Loi/p;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lei/f;->a:Lei/f;

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    new-instance v0, Lfi/d;

    .line 15
    .line 16
    invoke-direct {v0, p2}, Lfi/d;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, Lfi/e;

    .line 21
    .line 22
    invoke-direct {v1, p2, v0}, Lfi/e;-><init>(Lkotlin/coroutines/Continuation;Lei/e;)V

    .line 23
    .line 24
    .line 25
    move-object v0, v1

    .line 26
    :goto_0
    const/4 p2, 0x2

    .line 27
    invoke-static {p2, p0}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p0, p1, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->e()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
