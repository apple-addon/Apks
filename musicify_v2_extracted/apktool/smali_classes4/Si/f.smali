.class public final LSi/f;
.super LRe/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSi/f$a;
    }
.end annotation


# virtual methods
.method public final d(LEi/g0;LSi/a;Luj/c0;Luj/z;)Luj/d0;
    .locals 1

    .line 1
    const-string v0, "typeAttr"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParameterUpperBoundEraser"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p2, LSi/a;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-super {p0, p1, p2, p3, p4}, LRe/e;->d(LEi/g0;LSi/a;Luj/c0;Luj/z;)Luj/d0;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    iget-boolean p0, p2, LSi/a;->d:Z

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    sget-object p0, LSi/b;->INFLEXIBLE:LSi/b;

    .line 26
    .line 27
    invoke-virtual {p2, p0}, LSi/a;->c(LSi/b;)LSi/a;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    :goto_0
    sget-object p0, LSi/f$a;->a:[I

    .line 32
    .line 33
    iget-object p3, p2, LSi/a;->c:LSi/b;

    .line 34
    .line 35
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    aget p0, p0, p3

    .line 40
    .line 41
    const/4 p3, 0x1

    .line 42
    if-eq p0, p3, :cond_6

    .line 43
    .line 44
    const/4 p3, 0x2

    .line 45
    if-eq p0, p3, :cond_3

    .line 46
    .line 47
    const/4 p3, 0x3

    .line 48
    if-ne p0, p3, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    new-instance p0, Lai/n;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_3
    :goto_1
    invoke-interface {p1}, LEi/g0;->B()Luj/p0;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p0}, Luj/p0;->a()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_4

    .line 66
    .line 67
    new-instance p0, Luj/f0;

    .line 68
    .line 69
    sget-object p2, Luj/p0;->INVARIANT:Luj/p0;

    .line 70
    .line 71
    invoke-static {p1}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, LBi/m;->o()Luj/H;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-direct {p0, p1, p2}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 80
    .line 81
    .line 82
    return-object p0

    .line 83
    :cond_4
    invoke-virtual {p4}, Luj/z;->n0()Luj/Y;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-interface {p0}, Luj/Y;->getParameters()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    const-string p3, "getParameters(...)"

    .line 92
    .line 93
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    check-cast p0, Ljava/util/Collection;

    .line 97
    .line 98
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    if-nez p0, :cond_5

    .line 103
    .line 104
    new-instance p0, Luj/f0;

    .line 105
    .line 106
    sget-object p1, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 107
    .line 108
    invoke-direct {p0, p4, p1}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 109
    .line 110
    .line 111
    return-object p0

    .line 112
    :cond_5
    invoke-static {p1, p2}, Luj/m0;->k(LEi/g0;LSi/a;)Luj/e0;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_6
    new-instance p0, Luj/f0;

    .line 118
    .line 119
    sget-object p1, Luj/p0;->INVARIANT:Luj/p0;

    .line 120
    .line 121
    invoke-direct {p0, p4, p1}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 122
    .line 123
    .line 124
    return-object p0
.end method
