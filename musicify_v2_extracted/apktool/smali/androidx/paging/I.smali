.class public final Landroidx/paging/I;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LT4/p0<",
        "Landroidx/paging/C<",
        "Ljava/lang/Object;",
        ">;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1"
    f = "PageFetcherSnapshot.kt"
    l = {
        0x286,
        0xa8,
        0x291
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:LZj/c;

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Landroidx/paging/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/H<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/H<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/I;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/I;->f:Landroidx/paging/H;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/paging/I;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/paging/I;->f:Landroidx/paging/H;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Landroidx/paging/I;-><init>(Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Landroidx/paging/I;->e:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LT4/p0;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/paging/I;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/paging/I;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/paging/I;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/paging/I;->d:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    iget-object v6, p0, Landroidx/paging/I;->f:Landroidx/paging/H;

    .line 10
    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v5, :cond_2

    .line 14
    .line 15
    if-eq v1, v4, :cond_1

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Landroidx/paging/I;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, LZj/a;

    .line 22
    .line 23
    iget-object v1, p0, Landroidx/paging/I;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, Landroidx/paging/N$a;

    .line 26
    .line 27
    iget-object p0, p0, Landroidx/paging/I;->e:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, LT4/p0;

    .line 30
    .line 31
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_3

    .line 35
    .line 36
    :cond_0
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
    iget-object v1, p0, Landroidx/paging/I;->e:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, LT4/p0;

    .line 47
    .line 48
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    iget-object v1, p0, Landroidx/paging/I;->c:LZj/c;

    .line 53
    .line 54
    iget-object v5, p0, Landroidx/paging/I;->b:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v5, Landroidx/paging/N$a;

    .line 57
    .line 58
    iget-object v7, p0, Landroidx/paging/I;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v7, LT4/j0;

    .line 61
    .line 62
    iget-object v8, p0, Landroidx/paging/I;->e:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v8, LT4/p0;

    .line 65
    .line 66
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :try_start_0
    iget-object p1, v5, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 70
    .line 71
    invoke-virtual {p1, v3}, Landroidx/paging/N;->a(Landroidx/paging/o0$a;)Landroidx/paging/d0;

    .line 72
    .line 73
    .line 74
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    invoke-interface {v1, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v7, p1}, LT4/j0;->a(Landroidx/paging/d0;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception p0

    .line 83
    invoke-interface {v1, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    throw p0

    .line 87
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Landroidx/paging/I;->e:Ljava/lang/Object;

    .line 91
    .line 92
    move-object v8, p1

    .line 93
    check-cast v8, LT4/p0;

    .line 94
    .line 95
    iget-object p1, v6, Landroidx/paging/H;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 96
    .line 97
    const/4 v1, 0x0

    .line 98
    invoke-virtual {p1, v1, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_7

    .line 103
    .line 104
    new-instance p1, Landroidx/paging/I$a;

    .line 105
    .line 106
    invoke-direct {p1, v6, v8, v3}, Landroidx/paging/I$a;-><init>(Landroidx/paging/H;LT4/p0;Lkotlin/coroutines/Continuation;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v8, v3, v3, p1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 110
    .line 111
    .line 112
    const/4 p1, 0x6

    .line 113
    invoke-static {v1, p1, v3}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    new-instance v1, Landroidx/paging/I$b;

    .line 118
    .line 119
    invoke-direct {v1, p1, v6, v3}, Landroidx/paging/I$b;-><init>(LPj/c;Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v8, v3, v3, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 123
    .line 124
    .line 125
    new-instance v1, Landroidx/paging/I$c;

    .line 126
    .line 127
    invoke-direct {v1, p1, v6, v3}, Landroidx/paging/I$c;-><init>(LPj/c;Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v8, v3, v3, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 131
    .line 132
    .line 133
    :goto_0
    iput-object v8, p0, Landroidx/paging/I;->e:Ljava/lang/Object;

    .line 134
    .line 135
    iput-object v3, p0, Landroidx/paging/I;->a:Ljava/lang/Object;

    .line 136
    .line 137
    iput-object v3, p0, Landroidx/paging/I;->b:Ljava/lang/Object;

    .line 138
    .line 139
    iput-object v3, p0, Landroidx/paging/I;->c:LZj/c;

    .line 140
    .line 141
    iput v4, p0, Landroidx/paging/I;->d:I

    .line 142
    .line 143
    invoke-virtual {v6, p0}, Landroidx/paging/H;->f(Lgi/c;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    if-ne p1, v0, :cond_4

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_4
    move-object v1, v8

    .line 151
    :goto_1
    iget-object p1, v6, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 152
    .line 153
    iget-object v4, p1, Landroidx/paging/N$a;->a:LZj/c;

    .line 154
    .line 155
    iput-object v1, p0, Landroidx/paging/I;->e:Ljava/lang/Object;

    .line 156
    .line 157
    iput-object p1, p0, Landroidx/paging/I;->a:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object v4, p0, Landroidx/paging/I;->b:Ljava/lang/Object;

    .line 160
    .line 161
    iput v2, p0, Landroidx/paging/I;->d:I

    .line 162
    .line 163
    invoke-virtual {v4, p0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    if-ne p0, v0, :cond_5

    .line 168
    .line 169
    :goto_2
    return-object v0

    .line 170
    :cond_5
    move-object p0, v1

    .line 171
    move-object v0, v4

    .line 172
    move-object v1, p1

    .line 173
    :goto_3
    :try_start_1
    iget-object p1, v1, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 174
    .line 175
    iget-object p1, p1, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 176
    .line 177
    sget-object v1, LT4/D;->REFRESH:LT4/D;

    .line 178
    .line 179
    invoke-virtual {p1, v1}, Landroidx/paging/B;->a(LT4/D;)Landroidx/paging/x;

    .line 180
    .line 181
    .line 182
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 183
    invoke-interface {v0, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    instance-of p1, p1, Landroidx/paging/x$a;

    .line 187
    .line 188
    if-nez p1, :cond_6

    .line 189
    .line 190
    invoke-static {v6, p0}, Landroidx/paging/H;->d(Landroidx/paging/H;LNj/G;)V

    .line 191
    .line 192
    .line 193
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0

    .line 196
    :catchall_1
    move-exception p0

    .line 197
    invoke-interface {v0, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    throw p0

    .line 201
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 202
    .line 203
    const-string p1, "Attempt to collect twice from pageEventFlow, which is an illegal operation. Did you forget to call Flow<PagingData<*>>.cachedIn(coroutineScope)?"

    .line 204
    .line 205
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw p0
.end method
