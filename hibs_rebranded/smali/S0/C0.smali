.class public final LS0/C0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRoomDatabaseExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabaseExt.kt\nandroidx/room/RoomDatabaseKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,175:1\n314#2,11:176\n*S KotlinDebug\n*F\n+ 1 RoomDatabaseExt.kt\nandroidx/room/RoomDatabaseKt\n*L\n113#1:176,11\n*E\n"
.end annotation

.annotation build Lxc/h;
    name = "RoomDatabaseKt"
.end annotation


# direct methods
.method public static final synthetic a(Ljava/util/concurrent/Executor;LRc/M0;Ljc/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LS0/C0;->c(Ljava/util/concurrent/Executor;LRc/M0;Ljc/d;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LS0/B0;Ljc/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LS0/C0;->d(LS0/B0;Ljc/d;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(Ljava/util/concurrent/Executor;LRc/M0;Ljc/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "LRc/M0;",
            "Ljc/d<",
            "-",
            "Ljc/e;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LRc/q;

    .line 2
    .line 3
    invoke-static {p2}, Llc/b;->d(Ljc/d;)Ljc/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, LRc/q;-><init>(Ljc/d;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LRc/q;->F()V

    .line 12
    .line 13
    .line 14
    new-instance v1, LS0/C0$a;

    .line 15
    .line 16
    invoke-direct {v1, p1}, LS0/C0$a;-><init>(LRc/M0;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, LRc/p;->M(Lyc/l;)V

    .line 20
    .line 21
    .line 22
    :try_start_0
    new-instance v1, LS0/C0$b;

    .line 23
    .line 24
    invoke-direct {v1, v0, p1}, LS0/C0$b;-><init>(LRc/p;LRc/M0;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p0

    .line 32
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string v1, "Unable to acquire a thread to perform the database transaction."

    .line 35
    .line 36
    invoke-direct {p1, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v0, p1}, LRc/p;->c(Ljava/lang/Throwable;)Z

    .line 40
    .line 41
    .line 42
    :goto_0
    invoke-virtual {v0}, LRc/q;->A()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-ne p0, p1, :cond_0

    .line 51
    .line 52
    invoke-static {p2}, Lmc/h;->c(Ljc/d;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-object p0
.end method

.method public static final d(LS0/B0;Ljc/d;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS0/B0;",
            "Ljc/d<",
            "-",
            "Ljc/g;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LS0/C0$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LS0/C0$c;

    .line 7
    .line 8
    iget v1, v0, LS0/C0$c;->d:I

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
    iput v1, v0, LS0/C0$c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LS0/C0$c;

    .line 21
    .line 22
    invoke-direct {v0, p1}, LS0/C0$c;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LS0/C0$c;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LS0/C0$c;->d:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, LS0/C0$c;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LRc/B;

    .line 41
    .line 42
    iget-object v0, v0, LS0/C0$c;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, LS0/B0;

    .line 45
    .line 46
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const/4 p1, 0x0

    .line 62
    invoke-static {p1, v3, p1}, LRc/Q0;->c(LRc/M0;ILjava/lang/Object;)LRc/B;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-interface {v0}, Ljc/d;->getContext()Ljc/g;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    sget-object v4, LRc/M0;->B2:LRc/M0$b;

    .line 71
    .line 72
    invoke-interface {v2, v4}, Ljc/g;->g(Ljc/g$c;)Ljc/g$b;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, LRc/M0;

    .line 77
    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    new-instance v4, LS0/C0$d;

    .line 81
    .line 82
    invoke-direct {v4, p1}, LS0/C0$d;-><init>(LRc/B;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v2, v4}, LRc/M0;->l1(Lyc/l;)LRc/o0;

    .line 86
    .line 87
    .line 88
    :cond_3
    invoke-virtual {p0}, LS0/B0;->x()Ljava/util/concurrent/Executor;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    iput-object p0, v0, LS0/C0$c;->a:Ljava/lang/Object;

    .line 93
    .line 94
    iput-object p1, v0, LS0/C0$c;->b:Ljava/lang/Object;

    .line 95
    .line 96
    iput v3, v0, LS0/C0$c;->d:I

    .line 97
    .line 98
    invoke-static {v2, p1, v0}, LS0/C0;->c(Ljava/util/concurrent/Executor;LRc/M0;Ljc/d;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-ne v0, v1, :cond_4

    .line 103
    .line 104
    return-object v1

    .line 105
    :cond_4
    move-object v5, v0

    .line 106
    move-object v0, p0

    .line 107
    move-object p0, p1

    .line 108
    move-object p1, v5

    .line 109
    :goto_1
    check-cast p1, Ljc/e;

    .line 110
    .line 111
    new-instance v1, LS0/P0;

    .line 112
    .line 113
    invoke-direct {v1, p0, p1}, LS0/P0;-><init>(LRc/M0;Ljc/e;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, LS0/B0;->w()Ljava/lang/ThreadLocal;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    invoke-static {p0}, Lmc/b;->f(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-static {v0, p0}, LRc/p1;->a(Ljava/lang/ThreadLocal;Ljava/lang/Object;)LRc/o1;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-interface {p1, v1}, Ljc/g;->y1(Ljc/g;)Ljc/g;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-interface {p1, p0}, Ljc/g;->y1(Ljc/g;)Ljc/g;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0
.end method

.method public static final e(LS0/B0;Lyc/l;Ljc/d;)Ljava/lang/Object;
    .locals 5
    .param p0    # LS0/B0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "LS0/B0;",
            "Lyc/l<",
            "-",
            "Ljc/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    instance-of v0, p2, LS0/C0$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LS0/C0$e;

    .line 7
    .line 8
    iget v1, v0, LS0/C0$e;->d:I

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
    iput v1, v0, LS0/C0$e;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LS0/C0$e;

    .line 21
    .line 22
    invoke-direct {v0, p2}, LS0/C0$e;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LS0/C0$e;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LS0/C0$e;->d:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v0, LS0/C0$e;->b:Ljava/lang/Object;

    .line 54
    .line 55
    move-object p1, p0

    .line 56
    check-cast p1, Lyc/l;

    .line 57
    .line 58
    iget-object p0, v0, LS0/C0$e;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, LS0/B0;

    .line 61
    .line 62
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v0}, Ljc/d;->getContext()Ljc/g;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    sget-object v2, LS0/P0;->d:LS0/P0$a;

    .line 74
    .line 75
    invoke-interface {p2, v2}, Ljc/g;->g(Ljc/g$c;)Ljc/g$b;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    check-cast p2, LS0/P0;

    .line 80
    .line 81
    if-eqz p2, :cond_4

    .line 82
    .line 83
    invoke-virtual {p2}, LS0/P0;->b()Ljc/e;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    if-eqz p2, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    iput-object p0, v0, LS0/C0$e;->a:Ljava/lang/Object;

    .line 91
    .line 92
    iput-object p1, v0, LS0/C0$e;->b:Ljava/lang/Object;

    .line 93
    .line 94
    iput v4, v0, LS0/C0$e;->d:I

    .line 95
    .line 96
    invoke-static {p0, v0}, LS0/C0;->d(LS0/B0;Ljc/d;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    if-ne p2, v1, :cond_5

    .line 101
    .line 102
    return-object v1

    .line 103
    :cond_5
    :goto_1
    check-cast p2, Ljc/g;

    .line 104
    .line 105
    :goto_2
    new-instance v2, LS0/C0$f;

    .line 106
    .line 107
    const/4 v4, 0x0

    .line 108
    invoke-direct {v2, p0, p1, v4}, LS0/C0$f;-><init>(LS0/B0;Lyc/l;Ljc/d;)V

    .line 109
    .line 110
    .line 111
    iput-object v4, v0, LS0/C0$e;->a:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object v4, v0, LS0/C0$e;->b:Ljava/lang/Object;

    .line 114
    .line 115
    iput v3, v0, LS0/C0$e;->d:I

    .line 116
    .line 117
    invoke-static {p2, v2, v0}, LRc/i;->h(Ljc/g;Lyc/p;Ljc/d;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    if-ne p2, v1, :cond_6

    .line 122
    .line 123
    return-object v1

    .line 124
    :cond_6
    :goto_3
    return-object p2
.end method
