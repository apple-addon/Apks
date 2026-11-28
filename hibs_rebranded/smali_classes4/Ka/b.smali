.class public abstract LKa/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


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

.method public static A(Lorg/reactivestreams/Publisher;II)LKa/b;
    .locals 1
    .param p0    # Lorg/reactivestreams/Publisher;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;II)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "parallelism"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    const-string v0, "prefetch"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, LBa/h;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2}, LBa/h;-><init>(Lorg/reactivestreams/Publisher;II)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static varargs B([Lorg/reactivestreams/Publisher;)LKa/b;
    .locals 1
    .param p0    # [Lorg/reactivestreams/Publisher;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
            "TT;>;)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    if-eqz v0, :cond_0

    .line 3
    .line 4
    new-instance v0, LBa/g;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LBa/g;-><init>([Lorg/reactivestreams/Publisher;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string v0, "Zero publishers not supported"

    .line 17
    .line 18
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public static y(Lorg/reactivestreams/Publisher;)LKa/b;
    .locals 2
    .param p0    # Lorg/reactivestreams/Publisher;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .line 1
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {}, Lja/l;->U()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {p0, v0, v1}, LKa/b;->A(Lorg/reactivestreams/Publisher;II)LKa/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static z(Lorg/reactivestreams/Publisher;I)LKa/b;
    .locals 1
    .param p0    # Lorg/reactivestreams/Publisher;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;I)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .line 1
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, v0}, LKa/b;->A(Lorg/reactivestreams/Publisher;II)LKa/b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public final C(Lra/o;)LKa/b;
    .locals 1
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TR;>;)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "mapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/j;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LBa/j;-><init>(LKa/b;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final D(Lra/o;LKa/a;)LKa/b;
    .locals 1
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # LKa/a;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TR;>;",
            "LKa/a;",
            ")",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "mapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "errorHandler is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/k;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LBa/k;-><init>(LKa/b;Lra/o;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final E(Lra/o;Lra/c;)LKa/b;
    .locals 1
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # Lra/c;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TR;>;",
            "Lra/c<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Throwable;",
            "LKa/a;",
            ">;)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "mapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "errorHandler is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/k;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LBa/k;-><init>(LKa/b;Lra/o;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public abstract F()I
.end method

.method public final G(Ljava/util/concurrent/Callable;Lra/c;)LKa/b;
    .locals 1
    .param p1    # Ljava/util/concurrent/Callable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # Lra/c;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lra/c<",
            "TR;-TT;TR;>;)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "initialSupplier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "reducer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/m;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LBa/m;-><init>(LKa/b;Ljava/util/concurrent/Callable;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final H(Lra/c;)Lja/l;
    .locals 1
    .param p1    # Lra/c;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/c<",
            "TT;TT;TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "reducer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/n;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LBa/n;-><init>(LKa/b;Lra/c;)V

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

.method public final I(Lja/J;)LKa/b;
    .locals 1
    .param p1    # Lja/J;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, v0}, LKa/b;->J(Lja/J;I)LKa/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final J(Lja/J;I)LKa/b;
    .locals 1
    .param p1    # Lja/J;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            "I)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "scheduler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/o;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LBa/o;-><init>(LKa/b;Lja/J;I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final K()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, LKa/b;->L(I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final L(I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "prefetch"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/i;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, LBa/i;-><init>(LKa/b;IZ)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final M()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, LKa/b;->N(I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final N(I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "prefetch"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/i;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, LBa/i;-><init>(LKa/b;IZ)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final O(Ljava/util/Comparator;)Lja/l;
    .locals 1
    .param p1    # Ljava/util/Comparator;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LKa/b;->P(Ljava/util/Comparator;I)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final P(Ljava/util/Comparator;I)Lja/l;
    .locals 1
    .param p1    # Ljava/util/Comparator;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;I)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "comparator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "capacityHint"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LKa/b;->F()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    div-int/2addr p2, v0

    .line 16
    add-int/lit8 p2, p2, 0x1

    .line 17
    .line 18
    invoke-static {p2}, Lta/a;->f(I)Ljava/util/concurrent/Callable;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {}, LHa/o;->b()Lra/c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, p2, v0}, LKa/b;->G(Ljava/util/concurrent/Callable;Lra/c;)LKa/b;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    new-instance v0, LHa/w;

    .line 31
    .line 32
    invoke-direct {v0, p1}, LHa/w;-><init>(Ljava/util/Comparator;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v0}, LKa/b;->C(Lra/o;)LKa/b;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    new-instance v0, LBa/p;

    .line 40
    .line 41
    invoke-direct {v0, p2, p1}, LBa/p;-><init>(LKa/b;Ljava/util/Comparator;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public abstract Q([Lorg/reactivestreams/Subscriber;)V
    .param p1    # [Lorg/reactivestreams/Subscriber;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation
.end method

.method public final R(Lra/o;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "LKa/b<",
            "TT;>;TU;>;)TU;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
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

.method public final S(Ljava/util/Comparator;)Lja/l;
    .locals 1
    .param p1    # Ljava/util/Comparator;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;)",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LKa/b;->T(Ljava/util/Comparator;I)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final T(Ljava/util/Comparator;I)Lja/l;
    .locals 1
    .param p1    # Ljava/util/Comparator;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;I)",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "comparator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "capacityHint"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LKa/b;->F()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    div-int/2addr p2, v0

    .line 16
    add-int/lit8 p2, p2, 0x1

    .line 17
    .line 18
    invoke-static {p2}, Lta/a;->f(I)Ljava/util/concurrent/Callable;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {}, LHa/o;->b()Lra/c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, p2, v0}, LKa/b;->G(Ljava/util/concurrent/Callable;Lra/c;)LKa/b;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    new-instance v0, LHa/w;

    .line 31
    .line 32
    invoke-direct {v0, p1}, LHa/w;-><init>(Ljava/util/Comparator;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v0}, LKa/b;->C(Lra/o;)LKa/b;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    new-instance v0, LHa/p;

    .line 40
    .line 41
    invoke-direct {v0, p1}, LHa/p;-><init>(Ljava/util/Comparator;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, v0}, LKa/b;->H(Lra/c;)Lja/l;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, LLa/a;->R(Lja/l;)Lja/l;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1
.end method

.method public final U([Lorg/reactivestreams/Subscriber;)Z
    .locals 5
    .param p1    # [Lorg/reactivestreams/Subscriber;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/reactivestreams/Subscriber<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LKa/b;->F()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    array-length v1, p1

    .line 6
    if-eq v1, v0, :cond_1

    .line 7
    .line 8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v3, "parallelism = "

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, ", subscribers = "

    .line 24
    .line 25
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    array-length v0, p1

    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    array-length v0, p1

    .line 40
    const/4 v2, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    :goto_0
    if-ge v3, v0, :cond_0

    .line 43
    .line 44
    aget-object v4, p1, v3

    .line 45
    .line 46
    invoke-static {v1, v4}, LGa/g;->b(Ljava/lang/Throwable;Lorg/reactivestreams/Subscriber;)V

    .line 47
    .line 48
    .line 49
    add-int/lit8 v3, v3, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    return v2

    .line 53
    :cond_1
    const/4 p1, 0x1

    .line 54
    return p1
.end method

.method public final a(LKa/c;)Ljava/lang/Object;
    .locals 1
    .param p1    # LKa/c;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "LKa/c<",
            "TT;TR;>;)TR;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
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
    check-cast p1, LKa/c;

    .line 8
    .line 9
    invoke-interface {p1, p0}, LKa/c;->a(LKa/b;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final b(Ljava/util/concurrent/Callable;Lra/b;)LKa/b;
    .locals 1
    .param p1    # Ljava/util/concurrent/Callable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # Lra/b;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<C:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TC;>;",
            "Lra/b<",
            "-TC;-TT;>;)",
            "LKa/b<",
            "TC;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "collectionSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "collector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/a;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LBa/a;-><init>(LKa/b;Ljava/util/concurrent/Callable;Lra/b;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final c(LKa/d;)LKa/b;
    .locals 1
    .param p1    # LKa/d;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "LKa/d<",
            "TT;TU;>;)",
            "LKa/b<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "composer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LKa/d;

    .line 8
    .line 9
    invoke-interface {p1, p0}, LKa/d;->a(LKa/b;)LKa/b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, LLa/a;->P(LKa/b;)LKa/b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final d(Lra/o;)LKa/b;
    .locals 1
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, LKa/b;->e(Lra/o;I)LKa/b;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final e(Lra/o;I)LKa/b;
    .locals 2
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;I)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/b;

    .line 12
    .line 13
    sget-object v1, LHa/j;->a:LHa/j;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1, p2, v1}, LBa/b;-><init>(LKa/b;Lra/o;ILHa/j;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final f(Lra/o;IZ)LKa/b;
    .locals 1
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;IZ)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/b;

    .line 12
    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    sget-object p3, LHa/j;->c:LHa/j;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object p3, LHa/j;->b:LHa/j;

    .line 19
    .line 20
    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, LBa/b;-><init>(LKa/b;Lra/o;ILHa/j;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final g(Lra/o;Z)LKa/b;
    .locals 1
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;Z)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LKa/b;->f(Lra/o;IZ)LKa/b;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final h(Lra/g;)LKa/b;
    .locals 11
    .param p1    # Lra/g;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "onAfterNext is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/l;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    sget-object v10, Lta/a;->c:Lra/a;

    .line 17
    .line 18
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 19
    .line 20
    .line 21
    move-result-object v8

    .line 22
    sget-object v9, Lta/a;->g:Lra/q;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    move-object v2, p0

    .line 26
    move-object v4, p1

    .line 27
    move-object v6, v10

    .line 28
    move-object v7, v10

    .line 29
    invoke-direct/range {v1 .. v10}, LBa/l;-><init>(LKa/b;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/g;Lra/q;Lra/a;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final i(Lra/a;)LKa/b;
    .locals 11
    .param p1    # Lra/a;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "onAfterTerminate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/l;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    sget-object v10, Lta/a;->c:Lra/a;

    .line 21
    .line 22
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    sget-object v9, Lta/a;->g:Lra/q;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v2, p0

    .line 30
    move-object v6, v10

    .line 31
    move-object v7, p1

    .line 32
    invoke-direct/range {v1 .. v10}, LBa/l;-><init>(LKa/b;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/g;Lra/q;Lra/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public final j(Lra/a;)LKa/b;
    .locals 11
    .param p1    # Lra/a;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "onCancel is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/l;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    sget-object v7, Lta/a;->c:Lra/a;

    .line 21
    .line 22
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    sget-object v9, Lta/a;->g:Lra/q;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v2, p0

    .line 30
    move-object v6, v7

    .line 31
    move-object v10, p1

    .line 32
    invoke-direct/range {v1 .. v10}, LBa/l;-><init>(LKa/b;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/g;Lra/q;Lra/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public final k(Lra/a;)LKa/b;
    .locals 11
    .param p1    # Lra/a;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "onComplete is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/l;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    sget-object v10, Lta/a;->c:Lra/a;

    .line 21
    .line 22
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    sget-object v9, Lta/a;->g:Lra/q;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v2, p0

    .line 30
    move-object v6, p1

    .line 31
    move-object v7, v10

    .line 32
    invoke-direct/range {v1 .. v10}, LBa/l;-><init>(LKa/b;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/g;Lra/q;Lra/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public final l(Lra/g;)LKa/b;
    .locals 11
    .param p1    # Lra/g;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "Ljava/lang/Throwable;",
            ">;)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "onError is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/l;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    sget-object v10, Lta/a;->c:Lra/a;

    .line 17
    .line 18
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 19
    .line 20
    .line 21
    move-result-object v8

    .line 22
    sget-object v9, Lta/a;->g:Lra/q;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    move-object v2, p0

    .line 26
    move-object v5, p1

    .line 27
    move-object v6, v10

    .line 28
    move-object v7, v10

    .line 29
    invoke-direct/range {v1 .. v10}, LBa/l;-><init>(LKa/b;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/g;Lra/q;Lra/a;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final m(Lra/g;)LKa/b;
    .locals 11
    .param p1    # Lra/g;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "onNext is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/l;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    sget-object v10, Lta/a;->c:Lra/a;

    .line 17
    .line 18
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 19
    .line 20
    .line 21
    move-result-object v8

    .line 22
    sget-object v9, Lta/a;->g:Lra/q;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    move-object v2, p0

    .line 26
    move-object v3, p1

    .line 27
    move-object v6, v10

    .line 28
    move-object v7, v10

    .line 29
    invoke-direct/range {v1 .. v10}, LBa/l;-><init>(LKa/b;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/g;Lra/q;Lra/a;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final n(Lra/g;LKa/a;)LKa/b;
    .locals 1
    .param p1    # Lra/g;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # LKa/a;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "LKa/a;",
            ")",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "onNext is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "errorHandler is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/c;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LBa/c;-><init>(LKa/b;Lra/g;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final o(Lra/g;Lra/c;)LKa/b;
    .locals 1
    .param p1    # Lra/g;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # Lra/c;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "Lra/c<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Throwable;",
            "LKa/a;",
            ">;)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "onNext is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "errorHandler is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/c;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LBa/c;-><init>(LKa/b;Lra/g;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final p(Lra/q;)LKa/b;
    .locals 11
    .param p1    # Lra/q;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/q;",
            ")",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "onRequest is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/l;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    sget-object v10, Lta/a;->c:Lra/a;

    .line 21
    .line 22
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    move-object v1, v0

    .line 27
    move-object v2, p0

    .line 28
    move-object v6, v10

    .line 29
    move-object v7, v10

    .line 30
    move-object v9, p1

    .line 31
    invoke-direct/range {v1 .. v10}, LBa/l;-><init>(LKa/b;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/g;Lra/q;Lra/a;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public final q(Lra/g;)LKa/b;
    .locals 11
    .param p1    # Lra/g;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Lorg/reactivestreams/Subscription;",
            ">;)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "onSubscribe is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/l;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    sget-object v10, Lta/a;->c:Lra/a;

    .line 21
    .line 22
    sget-object v9, Lta/a;->g:Lra/q;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    move-object v2, p0

    .line 26
    move-object v6, v10

    .line 27
    move-object v7, v10

    .line 28
    move-object v8, p1

    .line 29
    invoke-direct/range {v1 .. v10}, LBa/l;-><init>(LKa/b;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/g;Lra/q;Lra/a;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final r(Lra/r;)LKa/b;
    .locals 1
    .param p1    # Lra/r;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .line 1
    const-string v0, "predicate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LBa/d;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LBa/d;-><init>(LKa/b;Lra/r;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final s(Lra/r;LKa/a;)LKa/b;
    .locals 1
    .param p1    # Lra/r;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # LKa/a;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;",
            "LKa/a;",
            ")",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .line 1
    const-string v0, "predicate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "errorHandler is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/e;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LBa/e;-><init>(LKa/b;Lra/r;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final t(Lra/r;Lra/c;)LKa/b;
    .locals 1
    .param p1    # Lra/r;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # Lra/c;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;",
            "Lra/c<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Throwable;",
            "LKa/a;",
            ">;)",
            "LKa/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .line 1
    const-string v0, "predicate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "errorHandler is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LBa/e;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LBa/e;-><init>(LKa/b;Lra/r;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final u(Lra/o;)LKa/b;
    .locals 3
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lja/l;->U()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {p0, p1, v2, v0, v1}, LKa/b;->x(Lra/o;ZII)LKa/b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final v(Lra/o;Z)LKa/b;
    .locals 2
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;Z)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lja/l;->U()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-virtual {p0, p1, p2, v0, v1}, LKa/b;->x(Lra/o;ZII)LKa/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final w(Lra/o;ZI)LKa/b;
    .locals 1
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;ZI)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, LKa/b;->x(Lra/o;ZII)LKa/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final x(Lra/o;ZII)LKa/b;
    .locals 7
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;ZII)",
            "LKa/b<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "maxConcurrency"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    const-string v0, "prefetch"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, LBa/f;

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    move-object v2, p0

    .line 20
    move-object v3, p1

    .line 21
    move v4, p2

    .line 22
    move v5, p3

    .line 23
    move v6, p4

    .line 24
    invoke-direct/range {v1 .. v6}, LBa/f;-><init>(LKa/b;Lra/o;ZII)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, LLa/a;->P(LKa/b;)LKa/b;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method
