.class public final Lq0/f0;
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
    c = "androidx.compose.material.InternalMutatorMutex$mutate$2"
    f = "InternalMutatorMutex.kt"
    l = {
        0xb4,
        0x67
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LZj/a;

.field public b:Ljava/lang/Object;

.field public c:Lq0/e0;

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LK/O0;

.field public final synthetic g:Lq0/e0;

.field public final synthetic h:Lgi/i;


# direct methods
.method public constructor <init>(LK/O0;Lq0/e0;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK/O0;",
            "Lq0/e0;",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lq0/f0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lq0/f0;->f:LK/O0;

    .line 2
    .line 3
    iput-object p2, p0, Lq0/f0;->g:Lq0/e0;

    .line 4
    .line 5
    check-cast p3, Lgi/i;

    .line 6
    .line 7
    iput-object p3, p0, Lq0/f0;->h:Lgi/i;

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
    new-instance v0, Lq0/f0;

    .line 2
    .line 3
    iget-object v1, p0, Lq0/f0;->h:Lgi/i;

    .line 4
    .line 5
    iget-object v2, p0, Lq0/f0;->f:LK/O0;

    .line 6
    .line 7
    iget-object p0, p0, Lq0/f0;->g:Lq0/e0;

    .line 8
    .line 9
    invoke-direct {v0, v2, p0, v1, p2}, Lq0/f0;-><init>(LK/O0;Lq0/e0;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lq0/f0;->e:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lq0/f0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lq0/f0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lq0/f0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lq0/f0;->d:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v4, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lq0/f0;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lq0/e0;

    .line 17
    .line 18
    iget-object v1, p0, Lq0/f0;->a:LZj/a;

    .line 19
    .line 20
    iget-object p0, p0, Lq0/f0;->e:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lq0/e0$a;

    .line 23
    .line 24
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    goto/16 :goto_4

    .line 28
    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto/16 :goto_6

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
    iget-object v1, p0, Lq0/f0;->c:Lq0/e0;

    .line 41
    .line 42
    iget-object v4, p0, Lq0/f0;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v4, Loi/l;

    .line 45
    .line 46
    iget-object v5, p0, Lq0/f0;->a:LZj/a;

    .line 47
    .line 48
    iget-object v6, p0, Lq0/f0;->e:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v6, Lq0/e0$a;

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
    goto :goto_2

    .line 58
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lq0/f0;->e:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p1, LNj/G;

    .line 64
    .line 65
    new-instance v1, Lq0/e0$a;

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
    iget-object v5, p0, Lq0/f0;->f:LK/O0;

    .line 83
    .line 84
    invoke-direct {v1, v5, p1}, Lq0/e0$a;-><init>(LK/O0;LNj/r0;)V

    .line 85
    .line 86
    .line 87
    :goto_0
    iget-object p1, p0, Lq0/f0;->g:Lq0/e0;

    .line 88
    .line 89
    iget-object v5, p1, Lq0/e0;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 90
    .line 91
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    check-cast v6, Lq0/e0$a;

    .line 96
    .line 97
    if-eqz v6, :cond_4

    .line 98
    .line 99
    iget-object v7, v1, Lq0/e0$a;->a:LK/O0;

    .line 100
    .line 101
    iget-object v8, v6, Lq0/e0$a;->a:LK/O0;

    .line 102
    .line 103
    invoke-virtual {v7, v8}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    if-ltz v7, :cond_3

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_3
    new-instance p0, Ljava/util/concurrent/CancellationException;

    .line 111
    .line 112
    const-string p1, "Current mutation had a higher priority"

    .line 113
    .line 114
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p0

    .line 118
    :cond_4
    :goto_1
    invoke-virtual {v5, v6, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    if-eqz v7, :cond_b

    .line 123
    .line 124
    if-eqz v6, :cond_5

    .line 125
    .line 126
    iget-object v5, v6, Lq0/e0$a;->b:LNj/r0;

    .line 127
    .line 128
    invoke-interface {v5, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 129
    .line 130
    .line 131
    :cond_5
    iput-object v1, p0, Lq0/f0;->e:Ljava/lang/Object;

    .line 132
    .line 133
    iget-object v5, p1, Lq0/e0;->b:LZj/c;

    .line 134
    .line 135
    iput-object v5, p0, Lq0/f0;->a:LZj/a;

    .line 136
    .line 137
    iget-object v6, p0, Lq0/f0;->h:Lgi/i;

    .line 138
    .line 139
    iput-object v6, p0, Lq0/f0;->b:Ljava/lang/Object;

    .line 140
    .line 141
    iput-object p1, p0, Lq0/f0;->c:Lq0/e0;

    .line 142
    .line 143
    iput v4, p0, Lq0/f0;->d:I

    .line 144
    .line 145
    invoke-virtual {v5, p0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    if-ne v4, v0, :cond_6

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_6
    move-object v4, v6

    .line 153
    :goto_2
    :try_start_1
    iput-object v1, p0, Lq0/f0;->e:Ljava/lang/Object;

    .line 154
    .line 155
    iput-object v5, p0, Lq0/f0;->a:LZj/a;

    .line 156
    .line 157
    iput-object p1, p0, Lq0/f0;->b:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object v2, p0, Lq0/f0;->c:Lq0/e0;

    .line 160
    .line 161
    iput v3, p0, Lq0/f0;->d:I

    .line 162
    .line 163
    invoke-interface {v4, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 167
    if-ne p0, v0, :cond_7

    .line 168
    .line 169
    :goto_3
    return-object v0

    .line 170
    :cond_7
    move-object v0, p1

    .line 171
    move-object p1, p0

    .line 172
    move-object p0, v1

    .line 173
    move-object v1, v5

    .line 174
    :goto_4
    :try_start_2
    iget-object v0, v0, Lq0/e0;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 175
    .line 176
    :cond_8
    invoke-virtual {v0, p0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-eqz v3, :cond_9

    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 187
    if-eq v3, p0, :cond_8

    .line 188
    .line 189
    :goto_5
    invoke-interface {v1, v2}, LZj/a;->b(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    return-object p1

    .line 193
    :catchall_1
    move-exception p0

    .line 194
    move-object v0, p1

    .line 195
    move-object p1, p0

    .line 196
    move-object p0, v1

    .line 197
    move-object v1, v5

    .line 198
    :goto_6
    :try_start_3
    iget-object v0, v0, Lq0/e0;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 199
    .line 200
    :goto_7
    invoke-virtual {v0, p0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-nez v3, :cond_a

    .line 205
    .line 206
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    if-ne v3, p0, :cond_a

    .line 211
    .line 212
    goto :goto_7

    .line 213
    :cond_a
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 214
    :catchall_2
    move-exception p0

    .line 215
    invoke-interface {v1, v2}, LZj/a;->b(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    throw p0

    .line 219
    :cond_b
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    if-eq v7, v6, :cond_4

    .line 224
    .line 225
    goto/16 :goto_0
.end method
