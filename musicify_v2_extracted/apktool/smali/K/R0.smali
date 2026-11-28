.class public final LK/R0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.MutatorMutex$mutate$2"
    f = "MutatorMutex.kt"
    l = {
        0xd4,
        0x7f
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LZj/a;

.field public b:Ljava/lang/Object;

.field public c:LK/Q0;

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LK/O0;

.field public final synthetic g:LK/Q0;

.field public final synthetic h:Lgi/i;


# direct methods
.method public constructor <init>(LK/O0;LK/Q0;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK/O0;",
            "LK/Q0;",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LK/R0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LK/R0;->f:LK/O0;

    .line 2
    .line 3
    iput-object p2, p0, LK/R0;->g:LK/Q0;

    .line 4
    .line 5
    check-cast p3, Lgi/i;

    .line 6
    .line 7
    iput-object p3, p0, LK/R0;->h:Lgi/i;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, LK/R0;

    .line 2
    .line 3
    iget-object v1, p0, LK/R0;->h:Lgi/i;

    .line 4
    .line 5
    iget-object v2, p0, LK/R0;->f:LK/O0;

    .line 6
    .line 7
    iget-object p0, p0, LK/R0;->g:LK/Q0;

    .line 8
    .line 9
    invoke-direct {v0, v2, p0, v1, p2}, LK/R0;-><init>(LK/O0;LK/Q0;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LK/R0;->e:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LK/R0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LK/R0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LK/R0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LK/R0;->d:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v3, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LK/R0;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, LK/Q0;

    .line 17
    .line 18
    iget-object v1, p0, LK/R0;->a:LZj/a;

    .line 19
    .line 20
    iget-object p0, p0, LK/R0;->e:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, LK/Q0$a;

    .line 23
    .line 24
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    goto/16 :goto_2

    .line 28
    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 35
    .line 36
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :cond_1
    iget-object v1, p0, LK/R0;->c:LK/Q0;

    .line 41
    .line 42
    iget-object v3, p0, LK/R0;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v3, Loi/l;

    .line 45
    .line 46
    iget-object v5, p0, LK/R0;->a:LZj/a;

    .line 47
    .line 48
    iget-object v6, p0, LK/R0;->e:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v6, LK/Q0$a;

    .line 51
    .line 52
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    move-object p1, v1

    .line 56
    move-object v1, v6

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, LK/R0;->e:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p1, LNj/G;

    .line 64
    .line 65
    new-instance v1, LK/Q0$a;

    .line 66
    .line 67
    invoke-interface {p1}, LNj/G;->getCoroutineContext()Lei/e;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    sget-object v5, LNj/r0$a;->a:LNj/r0$a;

    .line 72
    .line 73
    invoke-interface {p1, v5}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    check-cast p1, LNj/r0;

    .line 81
    .line 82
    iget-object v5, p0, LK/R0;->f:LK/O0;

    .line 83
    .line 84
    invoke-direct {v1, v5, p1}, LK/Q0$a;-><init>(LK/O0;LNj/r0;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, LK/R0;->g:LK/Q0;

    .line 88
    .line 89
    invoke-static {p1, v1}, LK/Q0;->a(LK/Q0;LK/Q0$a;)V

    .line 90
    .line 91
    .line 92
    iput-object v1, p0, LK/R0;->e:Ljava/lang/Object;

    .line 93
    .line 94
    iget-object v5, p1, LK/Q0;->b:LZj/c;

    .line 95
    .line 96
    iput-object v5, p0, LK/R0;->a:LZj/a;

    .line 97
    .line 98
    iget-object v6, p0, LK/R0;->h:Lgi/i;

    .line 99
    .line 100
    iput-object v6, p0, LK/R0;->b:Ljava/lang/Object;

    .line 101
    .line 102
    iput-object p1, p0, LK/R0;->c:LK/Q0;

    .line 103
    .line 104
    iput v3, p0, LK/R0;->d:I

    .line 105
    .line 106
    invoke-virtual {v5, p0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    if-ne v3, v0, :cond_3

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    move-object v3, v6

    .line 114
    :goto_0
    :try_start_1
    iput-object v1, p0, LK/R0;->e:Ljava/lang/Object;

    .line 115
    .line 116
    iput-object v5, p0, LK/R0;->a:LZj/a;

    .line 117
    .line 118
    iput-object p1, p0, LK/R0;->b:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object v4, p0, LK/R0;->c:LK/Q0;

    .line 121
    .line 122
    iput v2, p0, LK/R0;->d:I

    .line 123
    .line 124
    invoke-interface {v3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 128
    if-ne p0, v0, :cond_4

    .line 129
    .line 130
    :goto_1
    return-object v0

    .line 131
    :cond_4
    move-object v0, p1

    .line 132
    move-object p1, p0

    .line 133
    move-object p0, v1

    .line 134
    move-object v1, v5

    .line 135
    :goto_2
    :try_start_2
    iget-object v0, v0, LK/Q0;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 136
    .line 137
    :cond_5
    invoke-virtual {v0, p0, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-eqz v2, :cond_6

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 148
    if-eq v2, p0, :cond_5

    .line 149
    .line 150
    :goto_3
    invoke-interface {v1, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    return-object p1

    .line 154
    :catchall_1
    move-exception p0

    .line 155
    move-object v0, p1

    .line 156
    move-object p1, p0

    .line 157
    move-object p0, v1

    .line 158
    move-object v1, v5

    .line 159
    :goto_4
    :try_start_3
    iget-object v0, v0, LK/Q0;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 160
    .line 161
    :goto_5
    invoke-virtual {v0, p0, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-nez v2, :cond_7

    .line 166
    .line 167
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    if-ne v2, p0, :cond_7

    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_7
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 175
    :catchall_2
    move-exception p0

    .line 176
    invoke-interface {v1, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    throw p0
.end method
