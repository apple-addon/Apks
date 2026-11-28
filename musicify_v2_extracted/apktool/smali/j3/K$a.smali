.class public final Lj3/K$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lj3/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;LM5/j;LM5/u;Lj3/p;)Ljava/lang/Object;
    .locals 0

    .line 1
    const-string p0, "context"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string p1, "getInstance(...)"

    .line 11
    .line 12
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2, p3, p4}, LM5/D;->a(Ljava/lang/String;LM5/j;LM5/u;)LM5/v;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, LM5/v;->getResult()LZf/q;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0, p5}, Lk8/V;->b(LZf/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    if-ne p0, p1, :cond_0

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method

.method public final b(Landroid/content/Context;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p3, Lj3/J;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lj3/J;

    .line 7
    .line 8
    iget v1, v0, Lj3/J;->c:I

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
    iput v1, v0, Lj3/J;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj3/J;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lj3/J;-><init>(Lj3/K$a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lj3/J;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lj3/J;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "context"

    .line 52
    .line 53
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p1}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string p1, "getInstance(...)"

    .line 61
    .line 62
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 66
    .line 67
    const-string v1, "<this>"

    .line 68
    .line 69
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object p0, p0, LN5/Z;->d:LV5/b;

    .line 73
    .line 74
    const-string v1, "executor"

    .line 75
    .line 76
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string v1, "name"

    .line 80
    .line 81
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    new-instance v1, LK/w0;

    .line 85
    .line 86
    const/4 v3, 0x2

    .line 87
    invoke-direct {v1, p2, v3}, LK/w0;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {p0}, LV5/b;->b()Landroidx/work/impl/utils/m;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    const-string p2, "getSerialTaskExecutor(...)"

    .line 95
    .line 96
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    new-instance p2, Landroidx/work/impl/utils/n;

    .line 100
    .line 101
    const/4 v3, 0x0

    .line 102
    invoke-direct {p2, v1, v3, p1}, Landroidx/work/impl/utils/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    const-string p1, "loadStatusFuture"

    .line 106
    .line 107
    invoke-static {p0, p1, p2}, LM5/q;->a(LV5/a;Ljava/lang/String;Loi/a;)LT1/c$d;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    iput v2, v0, Lj3/J;->c:I

    .line 112
    .line 113
    invoke-static {p0, v0}, Lk8/V;->b(LZf/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-ne p0, p3, :cond_3

    .line 118
    .line 119
    return-object p3

    .line 120
    :cond_3
    :goto_1
    check-cast p0, Ljava/util/List;

    .line 121
    .line 122
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    const/4 p2, 0x0

    .line 127
    move p3, p2

    .line 128
    :goto_2
    if-ge p3, p1, :cond_5

    .line 129
    .line 130
    invoke-interface {p0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, LM5/C;

    .line 135
    .line 136
    sget-object v1, LM5/C$b;->RUNNING:LM5/C$b;

    .line 137
    .line 138
    sget-object v3, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 139
    .line 140
    filled-new-array {v1, v3}, [LM5/C$b;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    iget-object v0, v0, LM5/C;->b:LM5/C$b;

    .line 149
    .line 150
    invoke-interface {v1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_4

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_4
    add-int/lit8 p3, p3, 0x1

    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_5
    move v2, p2

    .line 161
    :goto_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0
.end method
