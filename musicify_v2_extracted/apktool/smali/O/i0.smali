.class public final LO/i0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Li1/c;Li1/p;Lgi/a;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LO/h0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LO/h0;

    .line 7
    .line 8
    iget v1, v0, LO/h0;->d:I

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
    iput v1, v0, LO/h0;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/h0;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LO/h0;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/h0;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, LO/h0;->b:Li1/p;

    .line 38
    .line 39
    iget-object p1, v0, LO/h0;->a:Li1/c;

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    move-object v7, p1

    .line 45
    move-object p1, p0

    .line 46
    move-object p0, v7

    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p0}, Li1/c;->R0()Li1/o;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    iget-object p2, p2, Li1/o;->a:Ljava/lang/Object;

    .line 64
    .line 65
    move-object v2, p2

    .line 66
    check-cast v2, Ljava/util/Collection;

    .line 67
    .line 68
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    move v5, v4

    .line 73
    :goto_1
    if-ge v5, v2, :cond_6

    .line 74
    .line 75
    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    check-cast v6, Li1/x;

    .line 80
    .line 81
    iget-boolean v6, v6, Li1/x;->d:Z

    .line 82
    .line 83
    if-eqz v6, :cond_5

    .line 84
    .line 85
    :goto_2
    iput-object p0, v0, LO/h0;->a:Li1/c;

    .line 86
    .line 87
    iput-object p1, v0, LO/h0;->b:Li1/p;

    .line 88
    .line 89
    iput v3, v0, LO/h0;->d:I

    .line 90
    .line 91
    invoke-interface {p0, p1, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    if-ne p2, v1, :cond_3

    .line 96
    .line 97
    return-object v1

    .line 98
    :cond_3
    :goto_3
    check-cast p2, Li1/o;

    .line 99
    .line 100
    iget-object p2, p2, Li1/o;->a:Ljava/lang/Object;

    .line 101
    .line 102
    move-object v2, p2

    .line 103
    check-cast v2, Ljava/util/Collection;

    .line 104
    .line 105
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    move v5, v4

    .line 110
    :goto_4
    if-ge v5, v2, :cond_6

    .line 111
    .line 112
    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    check-cast v6, Li1/x;

    .line 117
    .line 118
    iget-boolean v6, v6, Li1/x;->d:Z

    .line 119
    .line 120
    if-eqz v6, :cond_4

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0
.end method

.method public static final b(Li1/E;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/E;",
            "Loi/p<",
            "-",
            "Li1/c;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LO/i0$a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, v0, p1, v2}, LO/i0$a;-><init>(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v1, p2}, Li1/E;->F0(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 16
    .line 17
    if-ne p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
