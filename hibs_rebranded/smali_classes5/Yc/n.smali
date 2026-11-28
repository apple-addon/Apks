.class public final LYc/n;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Future.kt\nkotlinx/coroutines/future/FutureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,197:1\n1#2:198\n314#3,11:199\n*S KotlinDebug\n*F\n+ 1 Future.kt\nkotlinx/coroutines/future/FutureKt\n*L\n172#1:199,11\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Future.kt\nkotlinx/coroutines/future/FutureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,197:1\n1#2:198\n314#3,11:199\n*S KotlinDebug\n*F\n+ 1 Future.kt\nkotlinx/coroutines/future/FutureKt\n*L\n172#1:199,11\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Lyc/p;Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LYc/n;->f(Lyc/p;Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(LRc/M0;Ljava/lang/Object;Ljava/lang/Throwable;)Lac/T0;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LYc/n;->k(LRc/M0;Ljava/lang/Object;Ljava/lang/Throwable;)Lac/T0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(LRc/b0;)Ljava/util/concurrent/CompletableFuture;
    .locals 2
    .param p0    # LRc/b0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LRc/b0<",
            "+TT;>;)",
            "Ljava/util/concurrent/CompletableFuture<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/appevents/gps/topics/c;->a()Ljava/util/concurrent/CompletableFuture;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, LYc/n;->j(LRc/M0;Ljava/util/concurrent/CompletableFuture;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LYc/n$a;

    .line 9
    .line 10
    invoke-direct {v1, v0, p0}, LYc/n$a;-><init>(Ljava/util/concurrent/CompletableFuture;LRc/b0;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v1}, LRc/M0;->l1(Lyc/l;)LRc/o0;

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final d(LRc/M0;)Ljava/util/concurrent/CompletableFuture;
    .locals 2
    .param p0    # LRc/M0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/M0;",
            ")",
            "Ljava/util/concurrent/CompletableFuture<",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/appevents/gps/topics/c;->a()Ljava/util/concurrent/CompletableFuture;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, LYc/n;->j(LRc/M0;Ljava/util/concurrent/CompletableFuture;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LYc/n$b;

    .line 9
    .line 10
    invoke-direct {v1, v0}, LYc/n$b;-><init>(Ljava/util/concurrent/CompletableFuture;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v1}, LRc/M0;->l1(Lyc/l;)LRc/o0;

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final e(Ljava/util/concurrent/CompletionStage;)LRc/b0;
    .locals 4
    .param p0    # Ljava/util/concurrent/CompletionStage;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/CompletionStage<",
            "TT;>;)",
            "LRc/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {p0}, LYc/f;->a(Ljava/util/concurrent/CompletionStage;)Ljava/util/concurrent/CompletableFuture;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LYc/g;->a(Ljava/util/concurrent/CompletableFuture;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    :try_start_0
    invoke-static {v0}, LYc/h;->a(Ljava/util/concurrent/CompletableFuture;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, LRc/A;->b(Ljava/lang/Object;)LRc/y;

    .line 18
    .line 19
    .line 20
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    goto :goto_2

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    instance-of v0, p0, Ljava/util/concurrent/ExecutionException;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    move-object v0, p0

    .line 28
    check-cast v0, Ljava/util/concurrent/ExecutionException;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v0, v3

    .line 32
    :goto_0
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move-object p0, v0

    .line 42
    :cond_2
    :goto_1
    invoke-static {v3, v2, v3}, LRc/A;->c(LRc/M0;ILjava/lang/Object;)LRc/y;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0, p0}, LRc/y;->j(Ljava/lang/Throwable;)Z

    .line 47
    .line 48
    .line 49
    move-object p0, v0

    .line 50
    :goto_2
    return-object p0

    .line 51
    :cond_3
    invoke-static {v3, v2, v3}, LRc/A;->c(LRc/M0;ILjava/lang/Object;)LRc/y;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-instance v2, LYc/n$c;

    .line 56
    .line 57
    invoke-direct {v2, v1}, LYc/n$c;-><init>(LRc/y;)V

    .line 58
    .line 59
    .line 60
    new-instance v3, LYc/l;

    .line 61
    .line 62
    invoke-direct {v3, v2}, LYc/l;-><init>(Lyc/p;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p0, v3}, LYc/j;->a(Ljava/util/concurrent/CompletionStage;Ljava/util/function/BiFunction;)Ljava/util/concurrent/CompletionStage;

    .line 66
    .line 67
    .line 68
    invoke-static {v1, v0}, LRc/Q0;->x(LRc/M0;Ljava/util/concurrent/Future;)LRc/o0;

    .line 69
    .line 70
    .line 71
    return-object v1
.end method

.method public static final f(Lyc/p;Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p0, p1, p2}, Lyc/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final g(Ljava/util/concurrent/CompletionStage;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p0    # Ljava/util/concurrent/CompletionStage;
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
            "Ljava/util/concurrent/CompletionStage<",
            "TT;>;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {p0}, LYc/f;->a(Ljava/util/concurrent/CompletionStage;)Ljava/util/concurrent/CompletableFuture;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LYc/g;->a(Ljava/util/concurrent/CompletableFuture;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    :try_start_0
    invoke-static {v0}, LYc/h;->a(Ljava/util/concurrent/CompletableFuture;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object p0

    .line 16
    :catch_0
    move-exception p0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object p0, p1

    .line 25
    :goto_0
    throw p0

    .line 26
    :cond_1
    new-instance v1, LRc/q;

    .line 27
    .line 28
    invoke-static {p1}, Llc/b;->d(Ljc/d;)Ljc/d;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/4 v3, 0x1

    .line 33
    invoke-direct {v1, v2, v3}, LRc/q;-><init>(Ljc/d;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, LRc/q;->F()V

    .line 37
    .line 38
    .line 39
    new-instance v2, LYc/e;

    .line 40
    .line 41
    invoke-direct {v2, v1}, LYc/e;-><init>(Ljc/d;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v2}, LYc/i;->a(Ljava/lang/Object;)Ljava/util/function/BiFunction;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {p0, v3}, LYc/j;->a(Ljava/util/concurrent/CompletionStage;Ljava/util/function/BiFunction;)Ljava/util/concurrent/CompletionStage;

    .line 49
    .line 50
    .line 51
    new-instance p0, LYc/n$d;

    .line 52
    .line 53
    invoke-direct {p0, v0, v2}, LYc/n$d;-><init>(Ljava/util/concurrent/CompletableFuture;LYc/e;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v1, p0}, LRc/p;->M(Lyc/l;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, LRc/q;->A()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-ne p0, v0, :cond_2

    .line 68
    .line 69
    invoke-static {p1}, Lmc/h;->c(Ljc/d;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    return-object p0
.end method

.method public static final h(LRc/T;Ljc/g;LRc/V;Lyc/p;)Ljava/util/concurrent/CompletableFuture;
    .locals 1
    .param p0    # LRc/T;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LRc/V;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LRc/T;",
            "Ljc/g;",
            "LRc/V;",
            "Lyc/p<",
            "-",
            "LRc/T;",
            "-",
            "Ljc/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/concurrent/CompletableFuture<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-virtual {p2}, LRc/V;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p0, p1}, LRc/M;->d(LRc/T;Ljc/g;)Ljc/g;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {}, Lcom/facebook/appevents/gps/topics/c;->a()Ljava/util/concurrent/CompletableFuture;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, LYc/a;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1}, LYc/a;-><init>(Ljc/g;Ljava/util/concurrent/CompletableFuture;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LYc/i;->a(Ljava/lang/Object;)Ljava/util/function/BiFunction;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p1, p0}, LYc/k;->a(Ljava/util/concurrent/CompletableFuture;Ljava/util/function/BiFunction;)Ljava/util/concurrent/CompletableFuture;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p2, v0, p3}, LRc/a;->D1(LRc/V;Ljava/lang/Object;Lyc/p;)V

    .line 30
    .line 31
    .line 32
    return-object p1

    .line 33
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, " start is not supported"

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p1
.end method

.method public static synthetic i(LRc/T;Ljc/g;LRc/V;Lyc/p;ILjava/lang/Object;)Ljava/util/concurrent/CompletableFuture;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p1, Ljc/i;->a:Ljc/i;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    sget-object p2, LRc/V;->a:LRc/V;

    .line 12
    .line 13
    :cond_1
    invoke-static {p0, p1, p2, p3}, LYc/n;->h(LRc/T;Ljc/g;LRc/V;Lyc/p;)Ljava/util/concurrent/CompletableFuture;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final j(LRc/M0;Ljava/util/concurrent/CompletableFuture;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/M0;",
            "Ljava/util/concurrent/CompletableFuture<",
            "*>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LYc/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LYc/m;-><init>(LRc/M0;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, v0}, LYc/k;->a(Ljava/util/concurrent/CompletableFuture;Ljava/util/function/BiFunction;)Ljava/util/concurrent/CompletableFuture;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final k(LRc/M0;Ljava/lang/Object;Ljava/lang/Throwable;)Lac/T0;
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p2, :cond_1

    .line 3
    .line 4
    instance-of v0, p2, Ljava/util/concurrent/CancellationException;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object p1, p2

    .line 9
    check-cast p1, Ljava/util/concurrent/CancellationException;

    .line 10
    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 12
    .line 13
    const-string p1, "CompletableFuture was completed exceptionally"

    .line 14
    .line 15
    invoke-static {p1, p2}, LRc/x0;->a(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_1
    invoke-interface {p0, p1}, LRc/M0;->e(Ljava/util/concurrent/CancellationException;)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lac/T0;->a:Lac/T0;

    .line 23
    .line 24
    return-object p0
.end method
