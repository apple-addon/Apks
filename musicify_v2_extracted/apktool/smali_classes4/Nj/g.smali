.class public final LNj/g;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;
    .locals 1

    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lei/f;->a:Lei/f;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    sget-object p2, LNj/I;->DEFAULT:LNj/I;

    .line 12
    .line 13
    :cond_1
    invoke-static {p0, p1}, LNj/A;->b(LNj/G;Lei/e;)Lei/e;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-object p1, LNj/I;->LAZY:LNj/I;

    .line 21
    .line 22
    if-ne p2, p1, :cond_2

    .line 23
    .line 24
    new-instance p1, LNj/z0;

    .line 25
    .line 26
    invoke-direct {p1, p0, p3}, LNj/z0;-><init>(Lei/e;Loi/p;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    new-instance p1, LNj/O;

    .line 31
    .line 32
    const/4 p4, 0x1

    .line 33
    invoke-direct {p1, p0, p4}, LNj/a;-><init>(Lei/e;Z)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual {p1, p2, p1, p3}, LNj/a;->B0(LNj/I;LNj/a;Loi/p;)V

    .line 37
    .line 38
    .line 39
    return-object p1
.end method

.method public static final b(LNj/G;Lei/e;LNj/I;Loi/p;)LNj/J0;
    .locals 1

    .line 1
    invoke-static {p0, p1}, LNj/A;->b(LNj/G;Lei/e;)Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object p1, LNj/I;->LAZY:LNj/I;

    .line 9
    .line 10
    if-ne p2, p1, :cond_0

    .line 11
    .line 12
    new-instance p1, LNj/A0;

    .line 13
    .line 14
    invoke-direct {p1, p0, p3}, LNj/A0;-><init>(Lei/e;Loi/p;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, LNj/J0;

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-direct {p1, p0, v0}, LNj/a;-><init>(Lei/e;Z)V

    .line 22
    .line 23
    .line 24
    :goto_0
    invoke-virtual {p1, p2, p1, p3}, LNj/a;->B0(LNj/I;LNj/a;Loi/p;)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method public static synthetic c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;
    .locals 1

    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lei/f;->a:Lei/f;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    sget-object p2, LNj/I;->DEFAULT:LNj/I;

    .line 12
    .line 13
    :cond_1
    invoke-static {p0, p1, p2, p3}, LNj/g;->b(LNj/G;Lei/e;LNj/I;Loi/p;)LNj/J0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final d(Lei/e;Loi/p;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lei/e;",
            "Loi/p<",
            "-",
            "LNj/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lei/d$a;->a:Lei/d$a;

    .line 6
    .line 7
    invoke-interface {p0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Lei/d;

    .line 12
    .line 13
    sget-object v3, Lei/f;->a:Lei/f;

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    invoke-static {}, LNj/N0;->a()LNj/e0;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {p0, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {v3, p0, v4}, LNj/A;->a(Lei/e;Lei/e;Z)Lei/e;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 31
    .line 32
    if-eq p0, v3, :cond_2

    .line 33
    .line 34
    invoke-interface {p0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    invoke-interface {p0, v3}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    instance-of v5, v2, LNj/e0;

    .line 46
    .line 47
    if-eqz v5, :cond_1

    .line 48
    .line 49
    check-cast v2, LNj/e0;

    .line 50
    .line 51
    :cond_1
    sget-object v2, LNj/N0;->a:Ljava/lang/ThreadLocal;

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, LNj/e0;

    .line 58
    .line 59
    invoke-static {v3, p0, v4}, LNj/A;->a(Lei/e;Lei/e;Z)Lei/e;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 64
    .line 65
    if-eq p0, v3, :cond_2

    .line 66
    .line 67
    invoke-interface {p0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-nez v1, :cond_2

    .line 72
    .line 73
    invoke-interface {p0, v3}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    :cond_2
    :goto_0
    new-instance v1, LNj/e;

    .line 78
    .line 79
    invoke-direct {v1, p0, v0, v2}, LNj/e;-><init>(Lei/e;Ljava/lang/Thread;LNj/e0;)V

    .line 80
    .line 81
    .line 82
    sget-object p0, LNj/I;->DEFAULT:LNj/I;

    .line 83
    .line 84
    invoke-virtual {v1, p0, v1, p1}, LNj/a;->B0(LNj/I;LNj/a;Loi/p;)V

    .line 85
    .line 86
    .line 87
    const/4 p0, 0x0

    .line 88
    iget-object p1, v1, LNj/e;->e:LNj/e0;

    .line 89
    .line 90
    if-eqz p1, :cond_3

    .line 91
    .line 92
    sget v0, LNj/e0;->e:I

    .line 93
    .line 94
    invoke-virtual {p1, p0}, LNj/e0;->D0(Z)V

    .line 95
    .line 96
    .line 97
    :cond_3
    :goto_1
    if-eqz p1, :cond_4

    .line 98
    .line 99
    :try_start_0
    invoke-virtual {p1}, LNj/e0;->L0()J

    .line 100
    .line 101
    .line 102
    move-result-wide v2

    .line 103
    goto :goto_2

    .line 104
    :catchall_0
    move-exception v0

    .line 105
    goto :goto_4

    .line 106
    :cond_4
    const-wide v2, 0x7fffffffffffffffL

    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    :goto_2
    invoke-virtual {v1}, LNj/x0;->z()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-nez v0, :cond_5

    .line 116
    .line 117
    invoke-static {v1, v2, v3}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(Ljava/lang/Object;J)V

    .line 118
    .line 119
    .line 120
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_3

    .line 125
    .line 126
    new-instance v0, Ljava/lang/InterruptedException;

    .line 127
    .line 128
    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1, v0}, LNj/x0;->P(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_5
    if-eqz p1, :cond_6

    .line 136
    .line 137
    sget v0, LNj/e0;->e:I

    .line 138
    .line 139
    invoke-virtual {p1, p0}, LNj/e0;->z0(Z)V

    .line 140
    .line 141
    .line 142
    :cond_6
    sget-object p0, LNj/x0;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 143
    .line 144
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-static {p0}, LNj/y0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    instance-of p1, p0, LNj/u;

    .line 153
    .line 154
    if-eqz p1, :cond_7

    .line 155
    .line 156
    move-object p1, p0

    .line 157
    check-cast p1, LNj/u;

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_7
    const/4 p1, 0x0

    .line 161
    :goto_3
    if-nez p1, :cond_8

    .line 162
    .line 163
    return-object p0

    .line 164
    :cond_8
    iget-object p0, p1, LNj/u;->a:Ljava/lang/Throwable;

    .line 165
    .line 166
    throw p0

    .line 167
    :goto_4
    if-eqz p1, :cond_9

    .line 168
    .line 169
    sget v1, LNj/e0;->e:I

    .line 170
    .line 171
    invoke-virtual {p1, p0}, LNj/e0;->z0(Z)V

    .line 172
    .line 173
    .line 174
    :cond_9
    throw v0
.end method

.method public static synthetic e(Loi/p;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lei/f;->a:Lei/f;

    .line 2
    .line 3
    invoke-static {v0, p0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lei/e;",
            "Loi/p<",
            "-",
            "LNj/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    new-instance v3, LNj/x;

    .line 9
    .line 10
    invoke-direct {v3, v0}, LNj/x;-><init>(I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v2, v3}, Lei/e;->fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/lang/Boolean;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    invoke-interface {v1, p0}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {v1, p0, v0}, LNj/A;->a(Lei/e;Lei/e;Z)Lei/e;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    :goto_0
    invoke-static {p0}, LNj/u0;->i(Lei/e;)V

    .line 35
    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    if-ne p0, v1, :cond_1

    .line 39
    .line 40
    new-instance v0, LUj/u;

    .line 41
    .line 42
    invoke-direct {v0, p2, p0}, LUj/u;-><init>(Lkotlin/coroutines/Continuation;Lei/e;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0, v2, v0, p1}, LH1/a;->l(LUj/u;ZLUj/u;Loi/p;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    sget-object v3, Lei/d$a;->a:Lei/d$a;

    .line 51
    .line 52
    invoke-interface {p0, v3}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-interface {v1, v3}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    new-instance v0, LNj/U0;

    .line 67
    .line 68
    invoke-direct {v0, p2, p0}, LNj/U0;-><init>(Lkotlin/coroutines/Continuation;Lei/e;)V

    .line 69
    .line 70
    .line 71
    const/4 p0, 0x0

    .line 72
    iget-object p2, v0, LNj/a;->c:Lei/e;

    .line 73
    .line 74
    invoke-static {p2, p0}, LUj/C;->c(Lei/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    :try_start_0
    invoke-static {v0, v2, v0, p1}, LH1/a;->l(LUj/u;ZLUj/u;Loi/p;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    invoke-static {p2, p0}, LUj/C;->a(Lei/e;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    move-object p0, p1

    .line 86
    goto :goto_1

    .line 87
    :catchall_0
    move-exception p1

    .line 88
    invoke-static {p2, p0}, LUj/C;->a(Lei/e;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    throw p1

    .line 92
    :cond_2
    new-instance v1, LNj/V;

    .line 93
    .line 94
    invoke-direct {v1, p2, p0}, LUj/u;-><init>(Lkotlin/coroutines/Continuation;Lei/e;)V

    .line 95
    .line 96
    .line 97
    :try_start_1
    invoke-static {v1, v1, p1}, Lcom/apple/android/music/library3/W;->b(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/Continuation;Loi/p;)Lkotlin/coroutines/Continuation;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    invoke-static {p1, p0}, LUj/h;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 108
    .line 109
    .line 110
    :cond_3
    sget-object p0, LNj/V;->e:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 111
    .line 112
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_6

    .line 117
    .line 118
    const/4 p0, 0x2

    .line 119
    if-ne p1, p0, :cond_5

    .line 120
    .line 121
    sget-object p0, LNj/x0;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 122
    .line 123
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-static {p0}, LNj/y0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    instance-of p1, p0, LNj/u;

    .line 132
    .line 133
    if-nez p1, :cond_4

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_4
    check-cast p0, LNj/u;

    .line 137
    .line 138
    iget-object p0, p0, LNj/u;->a:Ljava/lang/Throwable;

    .line 139
    .line 140
    throw p0

    .line 141
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 142
    .line 143
    const-string p1, "Already suspended"

    .line 144
    .line 145
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p0

    .line 149
    :cond_6
    invoke-virtual {p0, v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    if-eqz p0, :cond_3

    .line 154
    .line 155
    sget-object p0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 156
    .line 157
    :goto_1
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 158
    .line 159
    return-object p0

    .line 160
    :catchall_1
    move-exception p0

    .line 161
    instance-of p1, p0, LNj/U;

    .line 162
    .line 163
    if-eqz p1, :cond_7

    .line 164
    .line 165
    check-cast p0, LNj/U;

    .line 166
    .line 167
    iget-object p0, p0, LNj/U;->a:Ljava/lang/Throwable;

    .line 168
    .line 169
    :cond_7
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {v1, p1}, LNj/a;->resumeWith(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    throw p0
.end method
