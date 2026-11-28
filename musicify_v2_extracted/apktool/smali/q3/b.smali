.class public final Lq3/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LQj/g;Ljava/lang/Object;Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;Lz0/n;I)Lz0/t0;
    .locals 5

    .line 1
    sget-object v0, Lei/f;->a:Lei/f;

    .line 2
    .line 3
    filled-new-array {p0, p2, p3, v0}, [Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {p4, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    and-int/lit16 v3, p5, 0x1c00

    .line 12
    .line 13
    xor-int/lit16 v3, v3, 0xc00

    .line 14
    .line 15
    const/16 v4, 0x800

    .line 16
    .line 17
    if-le v3, v4, :cond_0

    .line 18
    .line 19
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-interface {p4, v3}, Lz0/n;->e(I)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-nez v3, :cond_1

    .line 28
    .line 29
    :cond_0
    and-int/lit16 p5, p5, 0xc00

    .line 30
    .line 31
    if-ne p5, v4, :cond_2

    .line 32
    .line 33
    :cond_1
    const/4 p5, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p5, 0x0

    .line 36
    :goto_0
    or-int/2addr p5, v2

    .line 37
    invoke-interface {p4, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    or-int/2addr p5, v0

    .line 42
    invoke-interface {p4, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    or-int/2addr p5, v0

    .line 47
    invoke-interface {p4}, Lz0/n;->A()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    if-nez p5, :cond_3

    .line 55
    .line 56
    if-ne v0, v2, :cond_4

    .line 57
    .line 58
    :cond_3
    new-instance v0, Lq3/a;

    .line 59
    .line 60
    invoke-direct {v0, p2, p3, p0, v3}, Lq3/a;-><init>(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;LQj/g;Lkotlin/coroutines/Continuation;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p4, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_4
    check-cast v0, Loi/p;

    .line 67
    .line 68
    invoke-interface {p4}, Lz0/n;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-ne p0, v2, :cond_5

    .line 73
    .line 74
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-interface {p4, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_5
    check-cast p0, Lz0/t0;

    .line 82
    .line 83
    const/4 p1, 0x4

    .line 84
    invoke-static {v1, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-interface {p4, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    invoke-interface {p4}, Lz0/n;->A()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    if-nez p2, :cond_6

    .line 97
    .line 98
    if-ne p3, v2, :cond_7

    .line 99
    .line 100
    :cond_6
    new-instance p3, Lz0/y1;

    .line 101
    .line 102
    invoke-direct {p3, v0, p0, v3}, Lz0/y1;-><init>(Loi/p;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {p4, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_7
    check-cast p3, Loi/p;

    .line 109
    .line 110
    invoke-static {p1, p3, p4}, Lz0/V;->h([Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 111
    .line 112
    .line 113
    return-object p0
.end method

.method public static final b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;
    .locals 7

    .line 1
    sget-object v0, Lq3/c;->a:Lz0/O0;

    .line 2
    .line 3
    invoke-interface {p2, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/lifecycle/C;

    .line 8
    .line 9
    sget-object v4, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 10
    .line 11
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    and-int/lit8 v6, p3, 0x70

    .line 16
    .line 17
    move-object v1, p0

    .line 18
    move-object v2, p1

    .line 19
    move-object v5, p2

    .line 20
    invoke-static/range {v1 .. v6}, Lq3/b;->a(LQj/g;Ljava/lang/Object;Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;Lz0/n;I)Lz0/t0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static final c(LQj/x0;Lz0/n;)Lz0/t0;
    .locals 7

    .line 1
    sget-object v0, Lq3/c;->a:Lz0/O0;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/lifecycle/C;

    .line 8
    .line 9
    sget-object v4, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 10
    .line 11
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/4 v6, 0x0

    .line 20
    move-object v1, p0

    .line 21
    move-object v5, p1

    .line 22
    invoke-static/range {v1 .. v6}, Lq3/b;->a(LQj/g;Ljava/lang/Object;Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;Lz0/n;I)Lz0/t0;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
