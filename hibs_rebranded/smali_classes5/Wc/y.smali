.class public final synthetic LWc/y;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,172:1\n126#2,15:173\n126#2,15:188\n126#2,15:203\n126#2,15:218\n126#2,15:233\n*S KotlinDebug\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n72#1:173,15\n92#1:188,15\n106#1:203,15\n124#1:218,15\n137#1:233,15\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,172:1\n126#2,15:173\n126#2,15:188\n126#2,15:203\n126#2,15:218\n126#2,15:233\n*S KotlinDebug\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n72#1:173,15\n92#1:188,15\n106#1:203,15\n124#1:218,15\n137#1:233,15\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(LWc/i;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    instance-of v0, p1, LWc/y$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LWc/y$c;

    .line 7
    .line 8
    iget v1, v0, LWc/y$c;->d:I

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
    iput v1, v0, LWc/y$c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$c;

    .line 21
    .line 22
    invoke-direct {v0, p1}, LWc/y$c;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LWc/y$c;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$c;->d:I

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
    iget-object p0, v0, LWc/y$c;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LWc/y$a;

    .line 41
    .line 42
    iget-object v0, v0, LWc/y$c;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lzc/l0$h;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch LXc/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception p1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    new-instance p1, Lzc/l0$h;

    .line 64
    .line 65
    invoke-direct {p1}, Lzc/l0$h;-><init>()V

    .line 66
    .line 67
    .line 68
    sget-object v2, LXc/u;->a:LZc/V;

    .line 69
    .line 70
    iput-object v2, p1, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 71
    .line 72
    new-instance v2, LWc/y$a;

    .line 73
    .line 74
    invoke-direct {v2, p1}, LWc/y$a;-><init>(Lzc/l0$h;)V

    .line 75
    .line 76
    .line 77
    :try_start_1
    iput-object p1, v0, LWc/y$c;->a:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object v2, v0, LWc/y$c;->b:Ljava/lang/Object;

    .line 80
    .line 81
    iput v3, v0, LWc/y$c;->d:I

    .line 82
    .line 83
    invoke-interface {p0, v2, v0}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0
    :try_end_1
    .catch LXc/a; {:try_start_1 .. :try_end_1} :catch_1

    .line 87
    if-ne p0, v1, :cond_3

    .line 88
    .line 89
    return-object v1

    .line 90
    :cond_3
    move-object v0, p1

    .line 91
    goto :goto_2

    .line 92
    :catch_1
    move-exception p0

    .line 93
    move-object v0, p1

    .line 94
    move-object p1, p0

    .line 95
    move-object p0, v2

    .line 96
    :goto_1
    invoke-static {p1, p0}, LXc/q;->b(LXc/a;LWc/j;)V

    .line 97
    .line 98
    .line 99
    :goto_2
    iget-object p0, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 100
    .line 101
    sget-object p1, LXc/u;->a:LZc/V;

    .line 102
    .line 103
    if-eq p0, p1, :cond_4

    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 107
    .line 108
    const-string p1, "Expected at least one element"

    .line 109
    .line 110
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p0
.end method

.method public static final b(LWc/i;Lyc/p;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Lyc/p<",
            "-TT;-",
            "Ljc/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    instance-of v0, p2, LWc/y$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LWc/y$d;

    .line 7
    .line 8
    iget v1, v0, LWc/y$d;->e:I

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
    iput v1, v0, LWc/y$d;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$d;

    .line 21
    .line 22
    invoke-direct {v0, p2}, LWc/y$d;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LWc/y$d;->d:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$d;->e:I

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
    iget-object p0, v0, LWc/y$d;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LWc/y$b;

    .line 41
    .line 42
    iget-object p1, v0, LWc/y$d;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Lzc/l0$h;

    .line 45
    .line 46
    iget-object v0, v0, LWc/y$d;->a:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Lyc/p;

    .line 49
    .line 50
    :try_start_0
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch LXc/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catch_0
    move-exception p2

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    new-instance p2, Lzc/l0$h;

    .line 68
    .line 69
    invoke-direct {p2}, Lzc/l0$h;-><init>()V

    .line 70
    .line 71
    .line 72
    sget-object v2, LXc/u;->a:LZc/V;

    .line 73
    .line 74
    iput-object v2, p2, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 75
    .line 76
    new-instance v2, LWc/y$b;

    .line 77
    .line 78
    invoke-direct {v2, p1, p2}, LWc/y$b;-><init>(Lyc/p;Lzc/l0$h;)V

    .line 79
    .line 80
    .line 81
    :try_start_1
    iput-object p1, v0, LWc/y$d;->a:Ljava/lang/Object;

    .line 82
    .line 83
    iput-object p2, v0, LWc/y$d;->b:Ljava/lang/Object;

    .line 84
    .line 85
    iput-object v2, v0, LWc/y$d;->c:Ljava/lang/Object;

    .line 86
    .line 87
    iput v3, v0, LWc/y$d;->e:I

    .line 88
    .line 89
    invoke-interface {p0, v2, v0}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p0
    :try_end_1
    .catch LXc/a; {:try_start_1 .. :try_end_1} :catch_1

    .line 93
    if-ne p0, v1, :cond_3

    .line 94
    .line 95
    return-object v1

    .line 96
    :cond_3
    move-object v0, p1

    .line 97
    move-object p1, p2

    .line 98
    goto :goto_2

    .line 99
    :catch_1
    move-exception p0

    .line 100
    move-object v0, p1

    .line 101
    move-object p1, p2

    .line 102
    move-object p2, p0

    .line 103
    move-object p0, v2

    .line 104
    :goto_1
    invoke-static {p2, p0}, LXc/q;->b(LXc/a;LWc/j;)V

    .line 105
    .line 106
    .line 107
    :goto_2
    iget-object p0, p1, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 108
    .line 109
    sget-object p1, LXc/u;->a:LZc/V;

    .line 110
    .line 111
    if-eq p0, p1, :cond_4

    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 115
    .line 116
    new-instance p1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string p2, "Expected at least one element matching the predicate "

    .line 122
    .line 123
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw p0
.end method

.method public static final c(LWc/i;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    instance-of v0, p1, LWc/y$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LWc/y$g;

    .line 7
    .line 8
    iget v1, v0, LWc/y$g;->d:I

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
    iput v1, v0, LWc/y$g;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$g;

    .line 21
    .line 22
    invoke-direct {v0, p1}, LWc/y$g;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LWc/y$g;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$g;->d:I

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
    iget-object p0, v0, LWc/y$g;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LWc/y$e;

    .line 41
    .line 42
    iget-object v0, v0, LWc/y$g;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lzc/l0$h;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch LXc/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception p1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    new-instance p1, Lzc/l0$h;

    .line 64
    .line 65
    invoke-direct {p1}, Lzc/l0$h;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance v2, LWc/y$e;

    .line 69
    .line 70
    invoke-direct {v2, p1}, LWc/y$e;-><init>(Lzc/l0$h;)V

    .line 71
    .line 72
    .line 73
    :try_start_1
    iput-object p1, v0, LWc/y$g;->a:Ljava/lang/Object;

    .line 74
    .line 75
    iput-object v2, v0, LWc/y$g;->b:Ljava/lang/Object;

    .line 76
    .line 77
    iput v3, v0, LWc/y$g;->d:I

    .line 78
    .line 79
    invoke-interface {p0, v2, v0}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0
    :try_end_1
    .catch LXc/a; {:try_start_1 .. :try_end_1} :catch_1

    .line 83
    if-ne p0, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    move-object v0, p1

    .line 87
    goto :goto_2

    .line 88
    :catch_1
    move-exception p0

    .line 89
    move-object v0, p1

    .line 90
    move-object p1, p0

    .line 91
    move-object p0, v2

    .line 92
    :goto_1
    invoke-static {p1, p0}, LXc/q;->b(LXc/a;LWc/j;)V

    .line 93
    .line 94
    .line 95
    :goto_2
    iget-object p0, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 96
    .line 97
    return-object p0
.end method

.method public static final d(LWc/i;Lyc/p;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Lyc/p<",
            "-TT;-",
            "Ljc/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    instance-of v0, p2, LWc/y$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LWc/y$h;

    .line 7
    .line 8
    iget v1, v0, LWc/y$h;->d:I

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
    iput v1, v0, LWc/y$h;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$h;

    .line 21
    .line 22
    invoke-direct {v0, p2}, LWc/y$h;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LWc/y$h;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$h;->d:I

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
    iget-object p0, v0, LWc/y$h;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LWc/y$f;

    .line 41
    .line 42
    iget-object p1, v0, LWc/y$h;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Lzc/l0$h;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch LXc/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception p2

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    new-instance p2, Lzc/l0$h;

    .line 64
    .line 65
    invoke-direct {p2}, Lzc/l0$h;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance v2, LWc/y$f;

    .line 69
    .line 70
    invoke-direct {v2, p1, p2}, LWc/y$f;-><init>(Lyc/p;Lzc/l0$h;)V

    .line 71
    .line 72
    .line 73
    :try_start_1
    iput-object p2, v0, LWc/y$h;->a:Ljava/lang/Object;

    .line 74
    .line 75
    iput-object v2, v0, LWc/y$h;->b:Ljava/lang/Object;

    .line 76
    .line 77
    iput v3, v0, LWc/y$h;->d:I

    .line 78
    .line 79
    invoke-interface {p0, v2, v0}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0
    :try_end_1
    .catch LXc/a; {:try_start_1 .. :try_end_1} :catch_1

    .line 83
    if-ne p0, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    move-object p1, p2

    .line 87
    goto :goto_2

    .line 88
    :catch_1
    move-exception p0

    .line 89
    move-object p1, p2

    .line 90
    move-object p2, p0

    .line 91
    move-object p0, v2

    .line 92
    :goto_1
    invoke-static {p2, p0}, LXc/q;->b(LXc/a;LWc/j;)V

    .line 93
    .line 94
    .line 95
    :goto_2
    iget-object p0, p1, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 96
    .line 97
    return-object p0
.end method

.method public static final e(LWc/i;Ljava/lang/Object;Lyc/q;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lyc/q;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;TR;",
            "Lyc/q<",
            "-TR;-TT;-",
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
    instance-of v0, p3, LWc/y$i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LWc/y$i;

    .line 7
    .line 8
    iget v1, v0, LWc/y$i;->c:I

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
    iput v1, v0, LWc/y$i;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$i;

    .line 21
    .line 22
    invoke-direct {v0, p3}, LWc/y$i;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LWc/y$i;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$i;->c:I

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
    iget-object p0, v0, LWc/y$i;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lzc/l0$h;

    .line 41
    .line 42
    invoke-static {p3}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p3}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance p3, Lzc/l0$h;

    .line 58
    .line 59
    invoke-direct {p3}, Lzc/l0$h;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p1, p3, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 63
    .line 64
    new-instance p1, LWc/y$j;

    .line 65
    .line 66
    invoke-direct {p1, p3, p2}, LWc/y$j;-><init>(Lzc/l0$h;Lyc/q;)V

    .line 67
    .line 68
    .line 69
    iput-object p3, v0, LWc/y$i;->a:Ljava/lang/Object;

    .line 70
    .line 71
    iput v3, v0, LWc/y$i;->c:I

    .line 72
    .line 73
    invoke-interface {p0, p1, v0}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    if-ne p0, v1, :cond_3

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_3
    move-object p0, p3

    .line 81
    :goto_1
    iget-object p0, p0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 82
    .line 83
    return-object p0
.end method

.method public static final f(LWc/i;Ljava/lang/Object;Lyc/q;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;TR;",
            "Lyc/q<",
            "-TR;-TT;-",
            "Ljc/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lzc/l0$h;

    .line 2
    .line 3
    invoke-direct {v0}, Lzc/l0$h;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance p1, LWc/y$j;

    .line 9
    .line 10
    invoke-direct {p1, v0, p2}, LWc/y$j;-><init>(Lzc/l0$h;Lyc/q;)V

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x0

    .line 14
    invoke-static {p2}, Lzc/I;->e(I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0, p1, p3}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    invoke-static {p0}, Lzc/I;->e(I)V

    .line 22
    .line 23
    .line 24
    iget-object p0, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 25
    .line 26
    return-object p0
.end method

.method public static final g(LWc/i;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    instance-of v0, p1, LWc/y$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LWc/y$k;

    .line 7
    .line 8
    iget v1, v0, LWc/y$k;->c:I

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
    iput v1, v0, LWc/y$k;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$k;

    .line 21
    .line 22
    invoke-direct {v0, p1}, LWc/y$k;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LWc/y$k;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$k;->c:I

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
    iget-object p0, v0, LWc/y$k;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lzc/l0$h;

    .line 41
    .line 42
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance p1, Lzc/l0$h;

    .line 58
    .line 59
    invoke-direct {p1}, Lzc/l0$h;-><init>()V

    .line 60
    .line 61
    .line 62
    sget-object v2, LXc/u;->a:LZc/V;

    .line 63
    .line 64
    iput-object v2, p1, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 65
    .line 66
    new-instance v2, LWc/y$l;

    .line 67
    .line 68
    invoke-direct {v2, p1}, LWc/y$l;-><init>(Lzc/l0$h;)V

    .line 69
    .line 70
    .line 71
    iput-object p1, v0, LWc/y$k;->a:Ljava/lang/Object;

    .line 72
    .line 73
    iput v3, v0, LWc/y$k;->c:I

    .line 74
    .line 75
    invoke-interface {p0, v2, v0}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    move-object p0, p1

    .line 83
    :goto_1
    iget-object p0, p0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 84
    .line 85
    sget-object p1, LXc/u;->a:LZc/V;

    .line 86
    .line 87
    if-eq p0, p1, :cond_4

    .line 88
    .line 89
    return-object p0

    .line 90
    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 91
    .line 92
    const-string p1, "Expected at least one element"

    .line 93
    .line 94
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p0
.end method

.method public static final h(LWc/i;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    instance-of v0, p1, LWc/y$m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LWc/y$m;

    .line 7
    .line 8
    iget v1, v0, LWc/y$m;->c:I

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
    iput v1, v0, LWc/y$m;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$m;

    .line 21
    .line 22
    invoke-direct {v0, p1}, LWc/y$m;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LWc/y$m;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$m;->c:I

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
    iget-object p0, v0, LWc/y$m;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lzc/l0$h;

    .line 41
    .line 42
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance p1, Lzc/l0$h;

    .line 58
    .line 59
    invoke-direct {p1}, Lzc/l0$h;-><init>()V

    .line 60
    .line 61
    .line 62
    new-instance v2, LWc/y$n;

    .line 63
    .line 64
    invoke-direct {v2, p1}, LWc/y$n;-><init>(Lzc/l0$h;)V

    .line 65
    .line 66
    .line 67
    iput-object p1, v0, LWc/y$m;->a:Ljava/lang/Object;

    .line 68
    .line 69
    iput v3, v0, LWc/y$m;->c:I

    .line 70
    .line 71
    invoke-interface {p0, v2, v0}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-ne p0, v1, :cond_3

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_3
    move-object p0, p1

    .line 79
    :goto_1
    iget-object p0, p0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 80
    .line 81
    return-object p0
.end method

.method public static final i(LWc/i;Lyc/q;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lyc/q;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<S:",
            "Ljava/lang/Object;",
            "T::TS;>(",
            "LWc/i<",
            "+TT;>;",
            "Lyc/q<",
            "-TS;-TT;-",
            "Ljc/d<",
            "-TS;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-TS;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    instance-of v0, p2, LWc/y$o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LWc/y$o;

    .line 7
    .line 8
    iget v1, v0, LWc/y$o;->c:I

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
    iput v1, v0, LWc/y$o;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$o;

    .line 21
    .line 22
    invoke-direct {v0, p2}, LWc/y$o;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LWc/y$o;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$o;->c:I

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
    iget-object p0, v0, LWc/y$o;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lzc/l0$h;

    .line 41
    .line 42
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance p2, Lzc/l0$h;

    .line 58
    .line 59
    invoke-direct {p2}, Lzc/l0$h;-><init>()V

    .line 60
    .line 61
    .line 62
    sget-object v2, LXc/u;->a:LZc/V;

    .line 63
    .line 64
    iput-object v2, p2, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 65
    .line 66
    new-instance v2, LWc/y$p;

    .line 67
    .line 68
    invoke-direct {v2, p2, p1}, LWc/y$p;-><init>(Lzc/l0$h;Lyc/q;)V

    .line 69
    .line 70
    .line 71
    iput-object p2, v0, LWc/y$o;->a:Ljava/lang/Object;

    .line 72
    .line 73
    iput v3, v0, LWc/y$o;->c:I

    .line 74
    .line 75
    invoke-interface {p0, v2, v0}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    move-object p0, p2

    .line 83
    :goto_1
    iget-object p0, p0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 84
    .line 85
    sget-object p1, LXc/u;->a:LZc/V;

    .line 86
    .line 87
    if-eq p0, p1, :cond_4

    .line 88
    .line 89
    return-object p0

    .line 90
    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 91
    .line 92
    const-string p1, "Empty flow can\'t be reduced"

    .line 93
    .line 94
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p0
.end method

.method public static final j(LWc/i;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    instance-of v0, p1, LWc/y$q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LWc/y$q;

    .line 7
    .line 8
    iget v1, v0, LWc/y$q;->c:I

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
    iput v1, v0, LWc/y$q;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$q;

    .line 21
    .line 22
    invoke-direct {v0, p1}, LWc/y$q;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LWc/y$q;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$q;->c:I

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
    iget-object p0, v0, LWc/y$q;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lzc/l0$h;

    .line 41
    .line 42
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance p1, Lzc/l0$h;

    .line 58
    .line 59
    invoke-direct {p1}, Lzc/l0$h;-><init>()V

    .line 60
    .line 61
    .line 62
    sget-object v2, LXc/u;->a:LZc/V;

    .line 63
    .line 64
    iput-object v2, p1, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 65
    .line 66
    new-instance v2, LWc/y$r;

    .line 67
    .line 68
    invoke-direct {v2, p1}, LWc/y$r;-><init>(Lzc/l0$h;)V

    .line 69
    .line 70
    .line 71
    iput-object p1, v0, LWc/y$q;->a:Ljava/lang/Object;

    .line 72
    .line 73
    iput v3, v0, LWc/y$q;->c:I

    .line 74
    .line 75
    invoke-interface {p0, v2, v0}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    move-object p0, p1

    .line 83
    :goto_1
    iget-object p0, p0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 84
    .line 85
    sget-object p1, LXc/u;->a:LZc/V;

    .line 86
    .line 87
    if-eq p0, p1, :cond_4

    .line 88
    .line 89
    return-object p0

    .line 90
    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 91
    .line 92
    const-string p1, "Flow is empty"

    .line 93
    .line 94
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p0
.end method

.method public static final k(LWc/i;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    instance-of v0, p1, LWc/y$t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LWc/y$t;

    .line 7
    .line 8
    iget v1, v0, LWc/y$t;->d:I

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
    iput v1, v0, LWc/y$t;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$t;

    .line 21
    .line 22
    invoke-direct {v0, p1}, LWc/y$t;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LWc/y$t;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$t;->d:I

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
    iget-object p0, v0, LWc/y$t;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LWc/y$s;

    .line 41
    .line 42
    iget-object v0, v0, LWc/y$t;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lzc/l0$h;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch LXc/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception p1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    new-instance p1, Lzc/l0$h;

    .line 64
    .line 65
    invoke-direct {p1}, Lzc/l0$h;-><init>()V

    .line 66
    .line 67
    .line 68
    sget-object v2, LXc/u;->a:LZc/V;

    .line 69
    .line 70
    iput-object v2, p1, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 71
    .line 72
    new-instance v2, LWc/y$s;

    .line 73
    .line 74
    invoke-direct {v2, p1}, LWc/y$s;-><init>(Lzc/l0$h;)V

    .line 75
    .line 76
    .line 77
    :try_start_1
    iput-object p1, v0, LWc/y$t;->a:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object v2, v0, LWc/y$t;->b:Ljava/lang/Object;

    .line 80
    .line 81
    iput v3, v0, LWc/y$t;->d:I

    .line 82
    .line 83
    invoke-interface {p0, v2, v0}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0
    :try_end_1
    .catch LXc/a; {:try_start_1 .. :try_end_1} :catch_1

    .line 87
    if-ne p0, v1, :cond_3

    .line 88
    .line 89
    return-object v1

    .line 90
    :cond_3
    move-object v0, p1

    .line 91
    goto :goto_2

    .line 92
    :catch_1
    move-exception p0

    .line 93
    move-object v0, p1

    .line 94
    move-object p1, p0

    .line 95
    move-object p0, v2

    .line 96
    :goto_1
    invoke-static {p1, p0}, LXc/q;->b(LXc/a;LWc/j;)V

    .line 97
    .line 98
    .line 99
    :goto_2
    iget-object p0, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 100
    .line 101
    sget-object p1, LXc/u;->a:LZc/V;

    .line 102
    .line 103
    if-ne p0, p1, :cond_4

    .line 104
    .line 105
    const/4 p0, 0x0

    .line 106
    :cond_4
    return-object p0
.end method
