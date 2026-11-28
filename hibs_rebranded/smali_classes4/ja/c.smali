.class public abstract Lja/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/i;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static A(Ljava/util/concurrent/Callable;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/i;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "completableSupplier"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/g;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/g;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static N(Ljava/lang/Throwable;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "error is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/n;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/n;-><init>(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static O(Ljava/util/concurrent/Callable;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "errorSupplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/o;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/o;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static P(Lra/a;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "run is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/p;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/p;-><init>(Lra/a;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static Q(Ljava/util/concurrent/Callable;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "*>;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "callable is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/q;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/q;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static Q0(JLjava/util/concurrent/TimeUnit;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, p2, v0}, Lja/c;->R0(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static R(Ljava/util/concurrent/Future;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Future<",
            "*>;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "future is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lta/a;->j(Ljava/util/concurrent/Future;)Lra/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Lja/c;->P(Lra/a;)Lja/c;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static R0(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "unit is null"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lwa/L;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lwa/L;-><init>(JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static S(Lja/y;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "TT;>;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "maybe is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/P;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/P;-><init>(Lja/y;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static T(Lja/G;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TT;>;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "observable is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/r;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/r;-><init>(Lja/G;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static U(Lorg/reactivestreams/Publisher;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TT;>;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "publisher is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/s;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/s;-><init>(Lorg/reactivestreams/Publisher;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static V(Ljava/lang/Runnable;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "run is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/t;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/t;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static V0(Ljava/lang/Throwable;)Ljava/lang/NullPointerException;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/NullPointerException;

    .line 2
    .line 3
    const-string v1, "Actually not, but can\'t pass out an exception otherwise..."

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static W(Lja/Q;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "TT;>;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "single is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/u;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/u;-><init>(Lja/Q;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static Z(Ljava/lang/Iterable;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/i;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/C;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/C;-><init>(Ljava/lang/Iterable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static Z0(Lja/i;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lja/c;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lwa/v;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lwa/v;-><init>(Lja/i;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string v0, "Use of unsafeCreate(Completable)!"

    .line 23
    .line 24
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public static a0(Lorg/reactivestreams/Publisher;)Lja/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/i;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {p0, v0, v1}, Lja/c;->c0(Lorg/reactivestreams/Publisher;IZ)Lja/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static b0(Lorg/reactivestreams/Publisher;I)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/i;",
            ">;I)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0}, Lja/c;->c0(Lorg/reactivestreams/Publisher;IZ)Lja/c;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static b1(Ljava/util/concurrent/Callable;Lra/o;Lra/g;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lra/o<",
            "-TR;+",
            "Lja/i;",
            ">;",
            "Lra/g<",
            "-TR;>;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, p2, v0}, Lja/c;->c1(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)Lja/c;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static c0(Lorg/reactivestreams/Publisher;IZ)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/i;",
            ">;IZ)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "maxConcurrency"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lwa/y;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lwa/y;-><init>(Lorg/reactivestreams/Publisher;IZ)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static c1(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lra/o<",
            "-TR;+",
            "Lja/i;",
            ">;",
            "Lra/g<",
            "-TR;>;Z)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "resourceSupplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "completableFunction is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "disposer is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance v0, Lwa/P;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lwa/P;-><init>(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static varargs d0([Lja/i;)Lja/c;
    .locals 2
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lja/c;->s()Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    array-length v0, p0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    aget-object p0, p0, v0

    .line 20
    .line 21
    invoke-static {p0}, Lja/c;->d1(Lja/i;)Lja/c;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    new-instance v0, Lwa/z;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lwa/z;-><init>([Lja/i;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static d1(Lja/i;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lja/c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lja/c;

    .line 11
    .line 12
    invoke-static {p0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, Lwa/v;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lwa/v;-><init>(Lja/i;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static e(Ljava/lang/Iterable;)Lja/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/i;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1, p0}, Lwa/a;-><init>([Lja/i;Ljava/lang/Iterable;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static varargs e0([Lja/i;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/A;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/A;-><init>([Lja/i;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static varargs f([Lja/i;)Lja/c;
    .locals 2
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lja/c;->s()Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    array-length v0, p0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    aget-object p0, p0, v0

    .line 20
    .line 21
    invoke-static {p0}, Lja/c;->d1(Lja/i;)Lja/c;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    new-instance v0, Lwa/a;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-direct {v0, p0, v1}, Lwa/a;-><init>([Lja/i;Ljava/lang/Iterable;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static f0(Ljava/lang/Iterable;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/i;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/B;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/B;-><init>(Ljava/lang/Iterable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static g0(Lorg/reactivestreams/Publisher;)Lja/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/i;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-static {p0, v0, v1}, Lja/c;->c0(Lorg/reactivestreams/Publisher;IZ)Lja/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static h0(Lorg/reactivestreams/Publisher;I)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/i;",
            ">;I)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, v0}, Lja/c;->c0(Lorg/reactivestreams/Publisher;IZ)Lja/c;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static j0()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Lwa/D;->a:Lja/c;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static s()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Lwa/m;->a:Lja/c;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static u(Ljava/lang/Iterable;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/i;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/e;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/e;-><init>(Ljava/lang/Iterable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static v(Lorg/reactivestreams/Publisher;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/i;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {p0, v0}, Lja/c;->w(Lorg/reactivestreams/Publisher;I)Lja/c;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static w(Lorg/reactivestreams/Publisher;I)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/i;",
            ">;I)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lwa/c;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lwa/c;-><init>(Lorg/reactivestreams/Publisher;I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static varargs x([Lja/i;)Lja/c;
    .locals 2
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lja/c;->s()Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    array-length v0, p0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    aget-object p0, p0, v0

    .line 20
    .line 21
    invoke-static {p0}, Lja/c;->d1(Lja/i;)Lja/c;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    new-instance v0, Lwa/d;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lwa/d;-><init>([Lja/i;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static z(Lja/g;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/f;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lwa/f;-><init>(Lja/g;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public final A0(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Lja/l;->W5(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final B(JLjava/util/concurrent/TimeUnit;)Lja/c;
    .locals 6
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/c;->D(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final B0(Lja/B;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/B<",
            "TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lja/c;->W0()Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1, v0}, Lja/B;->concatWith(Lja/G;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final C(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/c;
    .locals 6
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lja/c;->D(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/c;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final C0()Loa/c;
    .locals 1
    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lva/o;

    .line 2
    .line 3
    invoke-direct {v0}, Lva/o;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/c;->a(Lja/f;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final D(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/c;
    .locals 8
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "unit is null"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lwa/h;

    .line 12
    .line 13
    move-object v1, v0

    .line 14
    move-object v2, p0

    .line 15
    move-wide v3, p1

    .line 16
    move-object v5, p3

    .line 17
    move-object v6, p4

    .line 18
    move v7, p5

    .line 19
    invoke-direct/range {v1 .. v7}, Lwa/h;-><init>(Lja/i;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final D0(Lra/a;)Loa/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onComplete is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lva/j;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lva/j;-><init>(Lra/a;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lja/c;->a(Lja/f;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final E(Lra/a;)Lja/c;
    .locals 7
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    sget-object v6, Lta/a;->c:Lra/a;

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    move-object v3, v6

    .line 13
    move-object v4, v6

    .line 14
    move-object v5, p1

    .line 15
    invoke-virtual/range {v0 .. v6}, Lja/c;->K(Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;Lra/a;)Lja/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final E0(Lra/a;Lra/g;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onError is null"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "onComplete is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lva/j;

    .line 12
    .line 13
    invoke-direct {v0, p2, p1}, Lva/j;-><init>(Lra/g;Lra/a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lja/c;->a(Lja/f;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final F(Lra/a;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onFinally is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/k;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lwa/k;-><init>(Lja/i;Lra/a;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public abstract F0(Lja/f;)V
.end method

.method public final G(Lra/a;)Lja/c;
    .locals 7
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    sget-object v6, Lta/a;->c:Lra/a;

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    move-object v3, p1

    .line 13
    move-object v4, v6

    .line 14
    move-object v5, v6

    .line 15
    invoke-virtual/range {v0 .. v6}, Lja/c;->K(Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;Lra/a;)Lja/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final G0(Lja/J;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/I;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lwa/I;-><init>(Lja/i;Lja/J;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final H(Lra/a;)Lja/c;
    .locals 7
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    sget-object v5, Lta/a;->c:Lra/a;

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    move-object v3, v5

    .line 13
    move-object v4, v5

    .line 14
    move-object v6, p1

    .line 15
    invoke-virtual/range {v0 .. v6}, Lja/c;->K(Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;Lra/a;)Lja/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final H0(Lja/f;)Lja/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lja/f;",
            ">(TE;)TE;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lja/c;->a(Lja/f;)V

    .line 2
    .line 3
    .line 4
    return-object p1
.end method

.method public final I(Lra/g;)Lja/c;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    sget-object v6, Lta/a;->c:Lra/a;

    .line 6
    .line 7
    move-object v0, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, v6

    .line 10
    move-object v4, v6

    .line 11
    move-object v5, v6

    .line 12
    invoke-virtual/range {v0 .. v6}, Lja/c;->K(Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;Lra/a;)Lja/c;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final I0(Lja/i;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/J;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lwa/J;-><init>(Lja/c;Lja/i;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final J(Lra/g;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onEvent is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/l;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lwa/l;-><init>(Lja/i;Lra/g;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final J0()LJa/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJa/n<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LJa/n;

    .line 2
    .line 3
    invoke-direct {v0}, LJa/n;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/c;->a(Lja/f;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final K(Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;Lra/a;)Lja/c;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            "Lra/a;",
            "Lra/a;",
            "Lra/a;",
            ")",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onSubscribe is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "onError is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "onComplete is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "onTerminate is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "onAfterTerminate is null"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "onDispose is null"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    new-instance v0, Lwa/G;

    .line 32
    .line 33
    move-object v1, v0

    .line 34
    move-object v2, p0

    .line 35
    move-object v3, p1

    .line 36
    move-object v4, p2

    .line 37
    move-object v5, p3

    .line 38
    move-object v6, p4

    .line 39
    move-object v7, p5

    .line 40
    move-object v8, p6

    .line 41
    invoke-direct/range {v1 .. v8}, Lwa/G;-><init>(Lja/i;Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;Lra/a;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public final K0(Z)LJa/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "LJa/n<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LJa/n;

    .line 2
    .line 3
    invoke-direct {v0}, LJa/n;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LJa/n;->cancel()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0, v0}, Lja/c;->a(Lja/f;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final L(Lra/g;)Lja/c;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    sget-object v6, Lta/a;->c:Lra/a;

    .line 6
    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v3, v6

    .line 10
    move-object v4, v6

    .line 11
    move-object v5, v6

    .line 12
    invoke-virtual/range {v0 .. v6}, Lja/c;->K(Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;Lra/a;)Lja/c;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final L0(JLjava/util/concurrent/TimeUnit;)Lja/c;
    .locals 6
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/c;->P0(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/i;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final M(Lra/a;)Lja/c;
    .locals 7
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    sget-object v6, Lta/a;->c:Lra/a;

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    move-object v3, v6

    .line 13
    move-object v4, p1

    .line 14
    move-object v5, v6

    .line 15
    invoke-virtual/range {v0 .. v6}, Lja/c;->K(Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;Lra/a;)Lja/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final M0(JLjava/util/concurrent/TimeUnit;Lja/i;)Lja/c;
    .locals 7
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    move-object v1, p0

    .line 11
    move-wide v2, p1

    .line 12
    move-object v4, p3

    .line 13
    move-object v6, p4

    .line 14
    invoke-virtual/range {v1 .. v6}, Lja/c;->P0(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/i;)Lja/c;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final N0(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/c;
    .locals 6
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lja/c;->P0(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/i;)Lja/c;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final O0(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/i;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual/range {p0 .. p5}, Lja/c;->P0(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/i;)Lja/c;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final P0(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/i;)Lja/c;
    .locals 8
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "unit is null"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lwa/K;

    .line 12
    .line 13
    move-object v1, v0

    .line 14
    move-object v2, p0

    .line 15
    move-wide v3, p1

    .line 16
    move-object v5, p3

    .line 17
    move-object v6, p4

    .line 18
    move-object v7, p5

    .line 19
    invoke-direct/range {v1 .. v7}, Lwa/K;-><init>(Lja/i;JLjava/util/concurrent/TimeUnit;Lja/J;Lja/i;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final S0(Lra/o;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/c;",
            "TU;>;)TU;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "converter is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lra/o;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lra/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    return-object p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, LHa/k;->e(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    throw p1
.end method

.method public final T0()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    instance-of v0, p0, Lua/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lua/b;

    .line 7
    .line 8
    invoke-interface {v0}, Lua/b;->d()Lja/l;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Lwa/M;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lwa/M;-><init>(Lja/i;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final U0()Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    instance-of v0, p0, Lua/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lua/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lua/c;->c()Lja/s;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Lya/J;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lya/J;-><init>(Lja/i;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final W0()Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    instance-of v0, p0, Lua/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lua/d;

    .line 7
    .line 8
    invoke-interface {v0}, Lua/d;->b()Lja/B;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Lwa/N;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lwa/N;-><init>(Lja/i;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final X()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lwa/w;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lwa/w;-><init>(Lja/i;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final X0(Ljava/util/concurrent/Callable;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "completionValueSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/O;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lwa/O;-><init>(Lja/i;Ljava/util/concurrent/Callable;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final Y(Lja/h;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onLift is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/x;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lwa/x;-><init>(Lja/i;Lja/h;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Y0(Ljava/lang/Object;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "completionValue is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/O;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1, p1}, Lwa/O;-><init>(Lja/i;Ljava/util/concurrent/Callable;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final a(Lja/f;)V
    .locals 1
    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "s is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {p0, p1}, LLa/a;->d0(Lja/c;Lja/f;)Lja/f;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/c;->F0(Lja/f;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :goto_0
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p1}, Lja/c;->V0(Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    throw p1

    .line 29
    :goto_1
    throw p1
.end method

.method public final a1(Lja/J;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/j;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lwa/j;-><init>(Lja/i;Lja/J;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final g(Lja/i;)Lja/c;
    .locals 2
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lja/i;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    aput-object p1, v0, v1

    .line 14
    .line 15
    invoke-static {v0}, Lja/c;->f([Lja/i;)Lja/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final h(Lja/i;)Lja/c;
    .locals 0
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lja/c;->y(Lja/i;)Lja/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final i(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "next is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lza/b;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lza/b;-><init>(Lja/i;Lorg/reactivestreams/Publisher;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final i0(Lja/i;)Lja/c;
    .locals 2
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lja/i;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    aput-object p1, v0, v1

    .line 14
    .line 15
    invoke-static {v0}, Lja/c;->d0([Lja/i;)Lja/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final j(Lja/y;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "TT;>;)",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "next is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/o;

    .line 7
    .line 8
    invoke-direct {v0, p1, p0}, Lya/o;-><init>(Lja/y;Lja/i;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final k(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "next is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lza/a;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lza/a;-><init>(Lja/i;Lja/G;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final k0(Lja/J;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/E;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lwa/E;-><init>(Lja/i;Lja/J;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final l(Lja/Q;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "next is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/g;

    .line 7
    .line 8
    invoke-direct {v0, p1, p0}, LCa/g;-><init>(Lja/Q;Lja/i;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final l0()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->c()Lra/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lja/c;->m0(Lra/r;)Lja/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final m(Lja/d;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lja/d;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/d<",
            "+TR;>;)TR;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "converter is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lja/d;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/d;->a(Lja/c;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m0(Lra/r;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/F;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lwa/F;-><init>(Lja/i;Lra/r;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final n()V
    .locals 1
    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lva/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lva/h;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/c;->a(Lja/f;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lva/h;->b()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final n0(Lra/o;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/i;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "errorMapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/H;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lwa/H;-><init>(Lja/i;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final o(JLjava/util/concurrent/TimeUnit;)Z
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "unit is null"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lva/h;

    .line 7
    .line 8
    invoke-direct {v0}, Lva/h;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lja/c;->a(Lja/f;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1, p2, p3}, Lva/h;->a(JLjava/util/concurrent/TimeUnit;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public final o0()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lwa/i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lwa/i;-><init>(Lja/i;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final p()Ljava/lang/Throwable;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lva/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lva/h;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/c;->a(Lja/f;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lva/h;->d()Ljava/lang/Throwable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final p0()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lja/l;->N4()Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lja/c;->U(Lorg/reactivestreams/Publisher;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final q(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Throwable;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "unit is null"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lva/h;

    .line 7
    .line 8
    invoke-direct {v0}, Lva/h;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lja/c;->a(Lja/f;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1, p2, p3}, Lva/h;->e(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Throwable;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final q0(J)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lja/l;->O4(J)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/c;->U(Lorg/reactivestreams/Publisher;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final r()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lwa/b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lwa/b;-><init>(Lja/i;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final r0(Lra/e;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lja/l;->P4(Lra/e;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/c;->U(Lorg/reactivestreams/Publisher;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final s0(Lra/o;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "Ljava/lang/Object;",
            ">;+",
            "Lorg/reactivestreams/Publisher<",
            "*>;>;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lja/l;->Q4(Lra/o;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/c;->U(Lorg/reactivestreams/Publisher;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final t(Lja/j;)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "transformer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lja/j;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/j;->a(Lja/c;)Lja/i;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lja/c;->d1(Lja/i;)Lja/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final t0()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lja/l;->h5()Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lja/c;->U(Lorg/reactivestreams/Publisher;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final u0(J)Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lja/l;->i5(J)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/c;->U(Lorg/reactivestreams/Publisher;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final v0(JLra/r;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2, p3}, Lja/l;->j5(JLra/r;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/c;->U(Lorg/reactivestreams/Publisher;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final w0(Lra/d;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/d<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lja/l;->k5(Lra/d;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/c;->U(Lorg/reactivestreams/Publisher;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final x0(Lra/r;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lja/l;->l5(Lra/r;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/c;->U(Lorg/reactivestreams/Publisher;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final y(Lja/i;)Lja/c;
    .locals 2
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lja/i;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    aput-object p1, v0, v1

    .line 14
    .line 15
    invoke-static {v0}, Lja/c;->x([Lja/i;)Lja/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final y0(Lra/o;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "Ljava/lang/Throwable;",
            ">;+",
            "Lorg/reactivestreams/Publisher<",
            "*>;>;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/c;->T0()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lja/l;->n5(Lra/o;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/c;->U(Lorg/reactivestreams/Publisher;)Lja/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final z0(Lja/i;)Lja/c;
    .locals 2
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lja/i;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p1, v0, v1

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    aput-object p0, v0, p1

    .line 14
    .line 15
    invoke-static {v0}, Lja/c;->x([Lja/i;)Lja/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
