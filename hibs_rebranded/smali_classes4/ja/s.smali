.class public abstract Lja/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/y;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lja/y<",
        "TT;>;"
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

.method public static A0(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lja/s;->B0(Lorg/reactivestreams/Publisher;I)Lja/l;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static B0(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/y<",
            "+TT;>;>;I)",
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
    const-string v0, "source is null"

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
    new-instance v0, Lxa/e0;

    .line 12
    .line 13
    invoke-static {}, Lya/n0;->b()Lra/o;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v6, 0x1

    .line 19
    move-object v1, v0

    .line 20
    move-object v2, p0

    .line 21
    move v5, p1

    .line 22
    invoke-direct/range {v1 .. v6}, Lxa/e0;-><init>(Lorg/reactivestreams/Publisher;Lra/o;ZII)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static C0(Lja/y;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/G;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, p0, v1}, Lya/G;-><init>(Lja/y;Lra/o;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static D(Lja/w;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/w<",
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
    const-string v0, "onSubscribe is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/j;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/j;-><init>(Lja/w;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static varargs D0([Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/y<",
            "+TT;>;)",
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
    invoke-static {}, Lja/l;->e2()Lja/l;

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
    new-instance v0, Lya/l0;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    aget-object p0, p0, v1

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lya/l0;-><init>(Lja/y;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    new-instance v0, Lya/W;

    .line 32
    .line 33
    invoke-direct {v0, p0}, Lya/W;-><init>([Lja/y;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static varargs E0([Lja/y;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/y<",
            "+TT;>;)",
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
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-static {p0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, Lya/n0;->b()Lra/o;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x1

    .line 18
    array-length p0, p0

    .line 19
    invoke-virtual {v0, v1, v2, p0}, Lja/l;->v2(Lra/o;ZI)Lja/l;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static F(Ljava/util/concurrent/Callable;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    const-string v0, "maybeSupplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/k;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/k;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static F0(Lja/y;Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [Lja/y;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-object p0, v0, v1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v0, p0

    .line 19
    .line 20
    invoke-static {v0}, Lja/s;->E0([Lja/y;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static G1(JLjava/util/concurrent/TimeUnit;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/s<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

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
    invoke-static {p0, p1, p2, v0}, Lja/s;->H1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/s;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static H0(Lja/y;Lja/y;Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    new-array v0, v0, [Lja/y;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, v0, v1

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v0, p0

    .line 24
    .line 25
    const/4 p0, 0x2

    .line 26
    aput-object p2, v0, p0

    .line 27
    .line 28
    invoke-static {v0}, Lja/s;->E0([Lja/y;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static H1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/s;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/s<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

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
    new-instance v0, Lya/k0;

    .line 12
    .line 13
    const-wide/16 v1, 0x0

    .line 14
    .line 15
    invoke-static {v1, v2, p0, p1}, Ljava/lang/Math;->max(JJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    invoke-direct {v0, p0, p1, p2, p3}, Lya/k0;-><init>(JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static I0(Lja/y;Lja/y;Lja/y;Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    new-array v0, v0, [Lja/y;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    aput-object p0, v0, v1

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v0, p0

    .line 29
    .line 30
    const/4 p0, 0x2

    .line 31
    aput-object p2, v0, p0

    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    aput-object p3, v0, p0

    .line 35
    .line 36
    invoke-static {v0}, Lja/s;->E0([Lja/y;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static J0(Ljava/lang/Iterable;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    invoke-static {p0}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lya/n0;->b()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v0, v1}, Lja/l;->u2(Lra/o;Z)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static K0(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lja/s;->L0(Lorg/reactivestreams/Publisher;I)Lja/l;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static L0(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/y<",
            "+TT;>;>;I)",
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
    const-string v0, "source is null"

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
    new-instance v0, Lxa/e0;

    .line 12
    .line 13
    invoke-static {}, Lya/n0;->b()Lra/o;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/4 v4, 0x1

    .line 18
    const/4 v6, 0x1

    .line 19
    move-object v1, v0

    .line 20
    move-object v2, p0

    .line 21
    move v5, p1

    .line 22
    invoke-direct/range {v1 .. v6}, Lxa/e0;-><init>(Lorg/reactivestreams/Publisher;Lra/o;ZII)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static N0()Lja/s;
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
    sget-object v0, Lya/X;->a:Lya/X;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static N1(Lja/y;)Lja/s;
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
    instance-of v0, p0, Lja/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "onSubscribe is null"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    new-instance v0, Lya/p0;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lya/p0;-><init>(Lja/y;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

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
    const-string v0, "unsafeCreate(Maybe) should be upgraded"

    .line 23
    .line 24
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public static P1(Ljava/util/concurrent/Callable;Lra/o;Lra/g;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TD;>;",
            "Lra/o<",
            "-TD;+",
            "Lja/y<",
            "+TT;>;>;",
            "Lra/g<",
            "-TD;>;)",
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
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, p2, v0}, Lja/s;->Q1(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)Lja/s;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static Q1(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TD;>;",
            "Lra/o<",
            "-TD;+",
            "Lja/y<",
            "+TT;>;>;",
            "Lra/g<",
            "-TD;>;Z)",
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
    const-string v0, "resourceSupplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "sourceSupplier is null"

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
    new-instance v0, Lya/r0;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lya/r0;-><init>(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static R1(Lja/y;)Lja/s;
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
    instance-of v0, p0, Lja/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lja/s;

    .line 6
    .line 7
    invoke-static {p0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "onSubscribe is null"

    .line 13
    .line 14
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    new-instance v0, Lya/p0;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lya/p0;-><init>(Lja/y;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static S1(Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lra/n;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "T8:",
            "Ljava/lang/Object;",
            "T9:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT1;>;",
            "Lja/y<",
            "+TT2;>;",
            "Lja/y<",
            "+TT3;>;",
            "Lja/y<",
            "+TT4;>;",
            "Lja/y<",
            "+TT5;>;",
            "Lja/y<",
            "+TT6;>;",
            "Lja/y<",
            "+TT7;>;",
            "Lja/y<",
            "+TT8;>;",
            "Lja/y<",
            "+TT9;>;",
            "Lra/n<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;-TT9;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "source5 is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "source6 is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v0, "source7 is null"

    .line 32
    .line 33
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-string v0, "source8 is null"

    .line 37
    .line 38
    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    const-string v0, "source9 is null"

    .line 42
    .line 43
    invoke-static {p8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    invoke-static {p9}, Lta/a;->E(Lra/n;)Lra/o;

    .line 47
    .line 48
    .line 49
    move-result-object p9

    .line 50
    const/16 v0, 0x9

    .line 51
    .line 52
    new-array v0, v0, [Lja/y;

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    aput-object p0, v0, v1

    .line 56
    .line 57
    const/4 p0, 0x1

    .line 58
    aput-object p1, v0, p0

    .line 59
    .line 60
    const/4 p0, 0x2

    .line 61
    aput-object p2, v0, p0

    .line 62
    .line 63
    const/4 p0, 0x3

    .line 64
    aput-object p3, v0, p0

    .line 65
    .line 66
    const/4 p0, 0x4

    .line 67
    aput-object p4, v0, p0

    .line 68
    .line 69
    const/4 p0, 0x5

    .line 70
    aput-object p5, v0, p0

    .line 71
    .line 72
    const/4 p0, 0x6

    .line 73
    aput-object p6, v0, p0

    .line 74
    .line 75
    const/4 p0, 0x7

    .line 76
    aput-object p7, v0, p0

    .line 77
    .line 78
    const/16 p0, 0x8

    .line 79
    .line 80
    aput-object p8, v0, p0

    .line 81
    .line 82
    invoke-static {p9, v0}, Lja/s;->b2(Lra/o;[Lja/y;)Lja/s;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0
.end method

.method public static T1(Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lra/m;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "T8:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT1;>;",
            "Lja/y<",
            "+TT2;>;",
            "Lja/y<",
            "+TT3;>;",
            "Lja/y<",
            "+TT4;>;",
            "Lja/y<",
            "+TT5;>;",
            "Lja/y<",
            "+TT6;>;",
            "Lja/y<",
            "+TT7;>;",
            "Lja/y<",
            "+TT8;>;",
            "Lra/m<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "source5 is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "source6 is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v0, "source7 is null"

    .line 32
    .line 33
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-string v0, "source8 is null"

    .line 37
    .line 38
    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    invoke-static {p8}, Lta/a;->D(Lra/m;)Lra/o;

    .line 42
    .line 43
    .line 44
    move-result-object p8

    .line 45
    const/16 v0, 0x8

    .line 46
    .line 47
    new-array v0, v0, [Lja/y;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    aput-object p0, v0, v1

    .line 51
    .line 52
    const/4 p0, 0x1

    .line 53
    aput-object p1, v0, p0

    .line 54
    .line 55
    const/4 p0, 0x2

    .line 56
    aput-object p2, v0, p0

    .line 57
    .line 58
    const/4 p0, 0x3

    .line 59
    aput-object p3, v0, p0

    .line 60
    .line 61
    const/4 p0, 0x4

    .line 62
    aput-object p4, v0, p0

    .line 63
    .line 64
    const/4 p0, 0x5

    .line 65
    aput-object p5, v0, p0

    .line 66
    .line 67
    const/4 p0, 0x6

    .line 68
    aput-object p6, v0, p0

    .line 69
    .line 70
    const/4 p0, 0x7

    .line 71
    aput-object p7, v0, p0

    .line 72
    .line 73
    invoke-static {p8, v0}, Lja/s;->b2(Lra/o;[Lja/y;)Lja/s;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method

.method public static U1(Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lra/l;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT1;>;",
            "Lja/y<",
            "+TT2;>;",
            "Lja/y<",
            "+TT3;>;",
            "Lja/y<",
            "+TT4;>;",
            "Lja/y<",
            "+TT5;>;",
            "Lja/y<",
            "+TT6;>;",
            "Lja/y<",
            "+TT7;>;",
            "Lra/l<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "source5 is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "source6 is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v0, "source7 is null"

    .line 32
    .line 33
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    invoke-static {p7}, Lta/a;->C(Lra/l;)Lra/o;

    .line 37
    .line 38
    .line 39
    move-result-object p7

    .line 40
    const/4 v0, 0x7

    .line 41
    new-array v0, v0, [Lja/y;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    aput-object p0, v0, v1

    .line 45
    .line 46
    const/4 p0, 0x1

    .line 47
    aput-object p1, v0, p0

    .line 48
    .line 49
    const/4 p0, 0x2

    .line 50
    aput-object p2, v0, p0

    .line 51
    .line 52
    const/4 p0, 0x3

    .line 53
    aput-object p3, v0, p0

    .line 54
    .line 55
    const/4 p0, 0x4

    .line 56
    aput-object p4, v0, p0

    .line 57
    .line 58
    const/4 p0, 0x5

    .line 59
    aput-object p5, v0, p0

    .line 60
    .line 61
    const/4 p0, 0x6

    .line 62
    aput-object p6, v0, p0

    .line 63
    .line 64
    invoke-static {p7, v0}, Lja/s;->b2(Lra/o;[Lja/y;)Lja/s;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0
.end method

.method public static V()Lja/s;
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
    sget-object v0, Lya/t;->a:Lya/t;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static V1(Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lra/k;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT1;>;",
            "Lja/y<",
            "+TT2;>;",
            "Lja/y<",
            "+TT3;>;",
            "Lja/y<",
            "+TT4;>;",
            "Lja/y<",
            "+TT5;>;",
            "Lja/y<",
            "+TT6;>;",
            "Lra/k<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "source5 is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "source6 is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    invoke-static {p6}, Lta/a;->B(Lra/k;)Lra/o;

    .line 32
    .line 33
    .line 34
    move-result-object p6

    .line 35
    const/4 v0, 0x6

    .line 36
    new-array v0, v0, [Lja/y;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    aput-object p0, v0, v1

    .line 40
    .line 41
    const/4 p0, 0x1

    .line 42
    aput-object p1, v0, p0

    .line 43
    .line 44
    const/4 p0, 0x2

    .line 45
    aput-object p2, v0, p0

    .line 46
    .line 47
    const/4 p0, 0x3

    .line 48
    aput-object p3, v0, p0

    .line 49
    .line 50
    const/4 p0, 0x4

    .line 51
    aput-object p4, v0, p0

    .line 52
    .line 53
    const/4 p0, 0x5

    .line 54
    aput-object p5, v0, p0

    .line 55
    .line 56
    invoke-static {p6, v0}, Lja/s;->b2(Lra/o;[Lja/y;)Lja/s;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method public static W(Ljava/lang/Throwable;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Throwable;",
            ")",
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
    const-string v0, "exception is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/v;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/v;-><init>(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static W1(Lja/y;Lja/y;Lja/y;Lja/y;Lja/y;Lra/j;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT1;>;",
            "Lja/y<",
            "+TT2;>;",
            "Lja/y<",
            "+TT3;>;",
            "Lja/y<",
            "+TT4;>;",
            "Lja/y<",
            "+TT5;>;",
            "Lra/j<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "source5 is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    invoke-static {p5}, Lta/a;->A(Lra/j;)Lra/o;

    .line 27
    .line 28
    .line 29
    move-result-object p5

    .line 30
    const/4 v0, 0x5

    .line 31
    new-array v0, v0, [Lja/y;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    aput-object p0, v0, v1

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    aput-object p1, v0, p0

    .line 38
    .line 39
    const/4 p0, 0x2

    .line 40
    aput-object p2, v0, p0

    .line 41
    .line 42
    const/4 p0, 0x3

    .line 43
    aput-object p3, v0, p0

    .line 44
    .line 45
    const/4 p0, 0x4

    .line 46
    aput-object p4, v0, p0

    .line 47
    .line 48
    invoke-static {p5, v0}, Lja/s;->b2(Lra/o;[Lja/y;)Lja/s;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public static X(Ljava/util/concurrent/Callable;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/lang/Throwable;",
            ">;)",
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
    const-string v0, "errorSupplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/w;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/w;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static X1(Lja/y;Lja/y;Lja/y;Lja/y;Lra/i;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT1;>;",
            "Lja/y<",
            "+TT2;>;",
            "Lja/y<",
            "+TT3;>;",
            "Lja/y<",
            "+TT4;>;",
            "Lra/i<",
            "-TT1;-TT2;-TT3;-TT4;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    invoke-static {p4}, Lta/a;->z(Lra/i;)Lra/o;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    const/4 v0, 0x4

    .line 26
    new-array v0, v0, [Lja/y;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    aput-object p0, v0, v1

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    aput-object p1, v0, p0

    .line 33
    .line 34
    const/4 p0, 0x2

    .line 35
    aput-object p2, v0, p0

    .line 36
    .line 37
    const/4 p0, 0x3

    .line 38
    aput-object p3, v0, p0

    .line 39
    .line 40
    invoke-static {p4, v0}, Lja/s;->b2(Lra/o;[Lja/y;)Lja/s;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static Y1(Lja/y;Lja/y;Lja/y;Lra/h;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT1;>;",
            "Lja/y<",
            "+TT2;>;",
            "Lja/y<",
            "+TT3;>;",
            "Lra/h<",
            "-TT1;-TT2;-TT3;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-static {p3}, Lta/a;->y(Lra/h;)Lra/o;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    const/4 v0, 0x3

    .line 21
    new-array v0, v0, [Lja/y;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    aput-object p0, v0, v1

    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    aput-object p1, v0, p0

    .line 28
    .line 29
    const/4 p0, 0x2

    .line 30
    aput-object p2, v0, p0

    .line 31
    .line 32
    invoke-static {p3, v0}, Lja/s;->b2(Lra/o;[Lja/y;)Lja/s;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static Z1(Lja/y;Lja/y;Lra/c;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT1;>;",
            "Lja/y<",
            "+TT2;>;",
            "Lra/c<",
            "-TT1;-TT2;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Lta/a;->x(Lra/c;)Lra/o;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const/4 v0, 0x2

    .line 16
    new-array v0, v0, [Lja/y;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aput-object p0, v0, v1

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    aput-object p1, v0, p0

    .line 23
    .line 24
    invoke-static {p2, v0}, Lja/s;->b2(Lra/o;[Lja/y;)Lja/s;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static a2(Ljava/lang/Iterable;Lra/o;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/y<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "zipper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "sources is null"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lya/t0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lya/t0;-><init>(Ljava/lang/Iterable;Lra/o;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static varargs b2(Lra/o;[Lja/y;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;[",
            "Lja/y<",
            "+TT;>;)",
            "Lja/s<",
            "TR;>;"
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
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    array-length v0, p1

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lja/s;->V()Lja/s;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const-string v0, "zipper is null"

    .line 15
    .line 16
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    new-instance v0, Lya/s0;

    .line 20
    .line 21
    invoke-direct {v0, p1, p0}, Lya/s0;-><init>([Lja/y;Lra/o;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static c(Ljava/lang/Iterable;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/b;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1, p0}, Lya/b;-><init>([Lja/y;Ljava/lang/Iterable;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static varargs e([Lja/y;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/y<",
            "+TT;>;)",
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
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lja/s;->V()Lja/s;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    array-length v0, p0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aget-object p0, p0, v0

    .line 15
    .line 16
    invoke-static {p0}, Lja/s;->R1(Lja/y;)Lja/s;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    new-instance v0, Lya/b;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-direct {v0, p0, v1}, Lya/b;-><init>([Lja/y;Ljava/lang/Iterable;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static j0(Lra/a;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/a;",
            ")",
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
    const-string v0, "run is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/H;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/H;-><init>(Lra/a;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static j1(Lja/y;Lja/y;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;)",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/b;->d()Lra/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, v0}, Lja/s;->k1(Lja/y;Lja/y;Lra/d;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static k0(Ljava/util/concurrent/Callable;)Lja/s;
    .locals 1
    .param p0    # Ljava/util/concurrent/Callable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TT;>;)",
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
    const-string v0, "callable is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/I;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/I;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static k1(Lja/y;Lja/y;Lra/d;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lra/d<",
            "-TT;-TT;>;)",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "isEqual is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance v0, Lya/u;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2}, Lya/u;-><init>(Lja/y;Lja/y;Lra/d;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static l0(Lja/i;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/i;",
            ")",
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
    const-string v0, "completableSource is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/J;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/J;-><init>(Lja/i;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static m(Lja/y;Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [Lja/y;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-object p0, v0, v1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v0, p0

    .line 19
    .line 20
    invoke-static {v0}, Lja/s;->s([Lja/y;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static m0(Ljava/util/concurrent/Future;)Lja/s;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;)",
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
    const-string v0, "future is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/K;

    .line 7
    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v0, p0, v1, v2, v3}, Lya/K;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static n(Lja/y;Lja/y;Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    new-array v0, v0, [Lja/y;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, v0, v1

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v0, p0

    .line 24
    .line 25
    const/4 p0, 0x2

    .line 26
    aput-object p2, v0, p0

    .line 27
    .line 28
    invoke-static {v0}, Lja/s;->s([Lja/y;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static n0(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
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
    const-string v0, "future is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "unit is null"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lya/K;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lya/K;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static o(Lja/y;Lja/y;Lja/y;Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    new-array v0, v0, [Lja/y;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    aput-object p0, v0, v1

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v0, p0

    .line 29
    .line 30
    const/4 p0, 0x2

    .line 31
    aput-object p2, v0, p0

    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    aput-object p3, v0, p0

    .line 35
    .line 36
    invoke-static {v0}, Lja/s;->s([Lja/y;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static o0(Ljava/lang/Runnable;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Runnable;",
            ")",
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
    const-string v0, "run is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/L;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/L;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static p(Ljava/lang/Iterable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/g;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/g;-><init>(Ljava/lang/Iterable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static p0(Lja/Q;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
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
    const-string v0, "singleSource is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/M;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/M;-><init>(Lja/Q;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static q(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    const/4 v0, 0x2

    .line 2
    invoke-static {p0, v0}, Lja/s;->r(Lorg/reactivestreams/Publisher;I)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static r(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/y<",
            "+TT;>;>;I)",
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
    new-instance v0, Lxa/z;

    .line 12
    .line 13
    invoke-static {}, Lya/n0;->b()Lra/o;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, LHa/j;->a:LHa/j;

    .line 18
    .line 19
    invoke-direct {v0, p0, v1, p1, v2}, Lxa/z;-><init>(Lorg/reactivestreams/Publisher;Lra/o;ILHa/j;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static varargs s([Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/y<",
            "+TT;>;)",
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
    invoke-static {}, Lja/l;->e2()Lja/l;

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
    new-instance v0, Lya/l0;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    aget-object p0, p0, v1

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lya/l0;-><init>(Lja/y;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    new-instance v0, Lya/e;

    .line 32
    .line 33
    invoke-direct {v0, p0}, Lya/e;-><init>([Lja/y;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static varargs t([Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/y<",
            "+TT;>;)",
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
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    array-length v0, p0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    new-instance v0, Lya/l0;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    aget-object p0, p0, v1

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lya/l0;-><init>(Lja/y;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    new-instance v0, Lya/f;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lya/f;-><init>([Lja/y;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static t0(Ljava/lang/Object;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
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
    const-string v0, "item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/T;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lya/T;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static varargs u([Lja/y;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/y<",
            "+TT;>;)",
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
    invoke-static {p0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lya/n0;->b()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lja/l;->V0(Lra/o;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static v(Ljava/lang/Iterable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {}, Lya/n0;->b()Lra/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, v0}, Lja/l;->T0(Lra/o;)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static w(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lya/n0;->b()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lja/l;->T0(Lra/o;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static w0(Lja/y;Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [Lja/y;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-object p0, v0, v1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v0, p0

    .line 19
    .line 20
    invoke-static {v0}, Lja/s;->D0([Lja/y;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static x(Ljava/lang/Iterable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    invoke-static {p0}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lya/n0;->b()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lja/l;->V0(Lra/o;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static x0(Lja/y;Lja/y;Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    new-array v0, v0, [Lja/y;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, v0, v1

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v0, p0

    .line 24
    .line 25
    const/4 p0, 0x2

    .line 26
    aput-object p2, v0, p0

    .line 27
    .line 28
    invoke-static {v0}, Lja/s;->D0([Lja/y;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static y(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lya/n0;->b()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lja/l;->V0(Lra/o;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static y0(Lja/y;Lja/y;Lja/y;Lja/y;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    new-array v0, v0, [Lja/y;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    aput-object p0, v0, v1

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v0, p0

    .line 29
    .line 30
    const/4 p0, 0x2

    .line 31
    aput-object p2, v0, p0

    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    aput-object p3, v0, p0

    .line 35
    .line 36
    invoke-static {v0}, Lja/s;->D0([Lja/y;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static z0(Ljava/lang/Iterable;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    invoke-static {p0}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lja/s;->A0(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public final A(Lja/y;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "+TT;>;)",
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
    invoke-static {p0, p1}, Lja/s;->m(Lja/y;Lja/y;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final A1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/s;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {p1, p2, p3, p4}, Lja/s;->H1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/s;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lja/s;->C1(Lja/y;)Lja/s;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final B(Ljava/lang/Object;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "item is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/h;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/h;-><init>(Lja/y;Ljava/lang/Object;)V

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

.method public final B1(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/y;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Lja/y<",
            "+TT;>;)",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "fallback is null"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2, p3, p4}, Lja/s;->H1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/s;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p5}, Lja/s;->D1(Lja/y;Lja/y;)Lja/s;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final C()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lya/i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lya/i;-><init>(Lja/y;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final C1(Lja/y;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "TU;>;)",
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
    const-string v0, "timeoutIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/i0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lya/i0;-><init>(Lja/y;Lja/y;Lja/y;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final D1(Lja/y;Lja/y;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "TU;>;",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "timeoutIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "fallback is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lya/i0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lya/i0;-><init>(Lja/y;Lja/y;Lja/y;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final E(Ljava/lang/Object;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    const-string v0, "item is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lja/s;->t0(Ljava/lang/Object;)Lja/s;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/s;->s1(Lja/y;)Lja/s;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final E1(Lorg/reactivestreams/Publisher;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;)",
            "Lja/s<",
            "TT;>;"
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
    const-string v0, "timeoutIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/j0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lya/j0;-><init>(Lja/y;Lorg/reactivestreams/Publisher;Lja/y;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final F1(Lorg/reactivestreams/Publisher;Lja/y;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;",
            "Lja/y<",
            "+TT;>;)",
            "Lja/s<",
            "TT;>;"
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
    const-string v0, "timeoutIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "fallback is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lya/j0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lya/j0;-><init>(Lja/y;Lorg/reactivestreams/Publisher;Lja/y;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final G(JLjava/util/concurrent/TimeUnit;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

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
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/s;->H(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/s;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final H(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/s;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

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
    new-instance v0, Lya/l;

    .line 12
    .line 13
    const-wide/16 v1, 0x0

    .line 14
    .line 15
    invoke-static {v1, v2, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide v3

    .line 19
    move-object v1, v0

    .line 20
    move-object v2, p0

    .line 21
    move-object v5, p3

    .line 22
    move-object v6, p4

    .line 23
    invoke-direct/range {v1 .. v6}, Lya/l;-><init>(Lja/y;JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final I(Lorg/reactivestreams/Publisher;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;)",
            "Lja/s<",
            "TT;>;"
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
    const-string v0, "delayIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/m;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/m;-><init>(Lja/y;Lorg/reactivestreams/Publisher;)V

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

.method public final I1(Lra/o;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/s<",
            "TT;>;TR;>;)TR;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "convert is null"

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

.method public final J(JLjava/util/concurrent/TimeUnit;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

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
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/s;->K(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/s;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final J1()Lja/l;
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
    new-instance v0, Lya/l0;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lya/l0;-><init>(Lja/y;)V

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

.method public final K(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/s;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {p1, p2, p3, p4}, Lja/l;->p7(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lja/s;->L(Lorg/reactivestreams/Publisher;)Lja/s;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final K1()Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    new-instance v0, Lya/m0;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lya/m0;-><init>(Lja/y;)V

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

.method public final L(Lorg/reactivestreams/Publisher;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;)",
            "Lja/s<",
            "TT;>;"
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
    const-string v0, "subscriptionIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/n;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/n;-><init>(Lja/y;Lorg/reactivestreams/Publisher;)V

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

.method public final L1()Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    new-instance v0, Lya/o0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lya/o0;-><init>(Lja/y;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final M(Lra/g;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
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
    const-string v0, "doAfterSuccess is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/q;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/q;-><init>(Lja/y;Lra/g;)V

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

.method public final M0(Lja/y;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "+TT;>;)",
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
    invoke-static {p0, p1}, Lja/s;->w0(Lja/y;Lja/y;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final M1(Ljava/lang/Object;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    const-string v0, "defaultValue is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/o0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/o0;-><init>(Lja/y;Ljava/lang/Object;)V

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

.method public final N(Lra/a;)Lja/s;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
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
    new-instance v8, Lya/c0;

    .line 2
    .line 3
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    sget-object v7, Lta/a;->c:Lra/a;

    .line 16
    .line 17
    const-string v0, "onAfterTerminate is null"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    move-object v6, p1

    .line 24
    check-cast v6, Lra/a;

    .line 25
    .line 26
    move-object v0, v8

    .line 27
    move-object v1, p0

    .line 28
    move-object v5, v7

    .line 29
    invoke-direct/range {v0 .. v7}, Lya/c0;-><init>(Lja/y;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v8}, LLa/a;->S(Lja/s;)Lja/s;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final O(Lra/a;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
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
    const-string v0, "onFinally is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/r;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/r;-><init>(Lja/y;Lra/a;)V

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

.method public final O0(Lja/J;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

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
    new-instance v0, Lya/Y;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/Y;-><init>(Lja/y;Lja/J;)V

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

.method public final O1(Lja/J;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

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
    new-instance v0, Lya/q0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/q0;-><init>(Lja/y;Lja/J;)V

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

.method public final P(Lra/a;)Lja/s;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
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
    new-instance v8, Lya/c0;

    .line 2
    .line 3
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    const-string v0, "onComplete is null"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    move-object v5, p1

    .line 22
    check-cast v5, Lra/a;

    .line 23
    .line 24
    sget-object v7, Lta/a;->c:Lra/a;

    .line 25
    .line 26
    move-object v0, v8

    .line 27
    move-object v1, p0

    .line 28
    move-object v6, v7

    .line 29
    invoke-direct/range {v0 .. v7}, Lya/c0;-><init>(Lja/y;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v8}, LLa/a;->S(Lja/s;)Lja/s;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final P0(Ljava/lang/Class;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;)",
            "Lja/s<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "clazz is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->l(Ljava/lang/Class;)Lra/r;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lja/s;->Y(Lra/r;)Lja/s;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lja/s;->k(Ljava/lang/Class;)Lja/s;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final Q(Lra/a;)Lja/s;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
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
    new-instance v8, Lya/c0;

    .line 2
    .line 3
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    sget-object v6, Lta/a;->c:Lra/a;

    .line 16
    .line 17
    const-string v0, "onDispose is null"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    move-object v7, p1

    .line 24
    check-cast v7, Lra/a;

    .line 25
    .line 26
    move-object v0, v8

    .line 27
    move-object v1, p0

    .line 28
    move-object v5, v6

    .line 29
    invoke-direct/range {v0 .. v7}, Lya/c0;-><init>(Lja/y;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v8}, LLa/a;->S(Lja/s;)Lja/s;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final Q0()Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    invoke-static {}, Lta/a;->c()Lra/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lja/s;->R0(Lra/r;)Lja/s;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final R(Lra/g;)Lja/s;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    new-instance v8, Lya/c0;

    .line 2
    .line 3
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const-string v0, "onError is null"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    move-object v4, p1

    .line 18
    check-cast v4, Lra/g;

    .line 19
    .line 20
    sget-object v7, Lta/a;->c:Lra/a;

    .line 21
    .line 22
    move-object v0, v8

    .line 23
    move-object v1, p0

    .line 24
    move-object v5, v7

    .line 25
    move-object v6, v7

    .line 26
    invoke-direct/range {v0 .. v7}, Lya/c0;-><init>(Lja/y;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v8}, LLa/a;->S(Lja/s;)Lja/s;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final R0(Lra/r;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/Z;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/Z;-><init>(Lja/y;Lra/r;)V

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

.method public final S(Lra/b;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/b<",
            "-TT;-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    const-string v0, "onEvent is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/s;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/s;-><init>(Lja/y;Lra/b;)V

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

.method public final S0(Lja/y;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "+TT;>;)",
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
    invoke-static {p1}, Lta/a;->n(Ljava/lang/Object;)Lra/o;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/s;->T0(Lra/o;)Lja/s;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final T(Lra/g;)Lja/s;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;)",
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
    new-instance v8, Lya/c0;

    .line 2
    .line 3
    const-string v0, "onSubscribe is null"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, Lra/g;

    .line 11
    .line 12
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    sget-object v7, Lta/a;->c:Lra/a;

    .line 21
    .line 22
    move-object v0, v8

    .line 23
    move-object v1, p0

    .line 24
    move-object v5, v7

    .line 25
    move-object v6, v7

    .line 26
    invoke-direct/range {v0 .. v7}, Lya/c0;-><init>(Lja/y;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v8}, LLa/a;->S(Lja/s;)Lja/s;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final T0(Lra/o;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/y<",
            "+TT;>;>;)",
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
    const-string v0, "resumeFunction is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/a0;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lya/a0;-><init>(Lja/y;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final U(Lra/g;)Lja/s;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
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
    new-instance v8, Lya/c0;

    .line 2
    .line 3
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    const-string v0, "onSubscribe is null"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    move-object v3, p1

    .line 14
    check-cast v3, Lra/g;

    .line 15
    .line 16
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    sget-object v7, Lta/a;->c:Lra/a;

    .line 21
    .line 22
    move-object v0, v8

    .line 23
    move-object v1, p0

    .line 24
    move-object v5, v7

    .line 25
    move-object v6, v7

    .line 26
    invoke-direct/range {v0 .. v7}, Lya/c0;-><init>(Lja/y;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v8}, LLa/a;->S(Lja/s;)Lja/s;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final U0(Lra/o;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+TT;>;)",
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
    const-string v0, "valueSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/b0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/b0;-><init>(Lja/y;Lra/o;)V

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

.method public final V0(Ljava/lang/Object;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    const-string v0, "item is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->n(Ljava/lang/Object;)Lra/o;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/s;->U0(Lra/o;)Lja/s;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final W0(Lja/y;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "+TT;>;)",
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
    new-instance v0, Lya/a0;

    .line 7
    .line 8
    invoke-static {p1}, Lta/a;->n(Ljava/lang/Object;)Lra/o;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, p1, v1}, Lya/a0;-><init>(Lja/y;Lra/o;Z)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final X0()Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    new-instance v0, Lya/p;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lya/p;-><init>(Lja/y;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final Y(Lra/r;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/x;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/x;-><init>(Lja/y;Lra/r;)V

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

.method public final Y0()Lja/l;
    .locals 2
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
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, v1}, Lja/s;->Z0(J)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final Z(Lra/o;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/G;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/G;-><init>(Lja/y;Lra/o;)V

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

.method public final Z0(J)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    invoke-virtual {p0}, Lja/s;->J1()Lja/l;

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
    return-object p1
.end method

.method public final a(Lja/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "observer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, LLa/a;->e0(Lja/s;Lja/v;)Lja/v;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "observer returned by the RxJavaPlugins hook is null"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    :try_start_0
    invoke-virtual {p0, p1}, Lja/s;->p1(Lja/v;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Ljava/lang/NullPointerException;

    .line 24
    .line 25
    const-string v1, "subscribeActual failed"

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :catch_0
    move-exception p1

    .line 35
    throw p1
.end method

.method public final a0(Lra/o;Lra/c;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "resultSelector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lya/z;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lya/z;-><init>(Lja/y;Lra/o;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final a1(Lra/e;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/e;",
            ")",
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
    invoke-virtual {p0}, Lja/s;->J1()Lja/l;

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
    return-object p1
.end method

.method public final b0(Lra/o;Lra/o;Ljava/util/concurrent/Callable;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/y<",
            "+TR;>;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/y<",
            "+TR;>;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onSuccessMapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "onErrorMapper is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "onCompleteSupplier is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance v0, Lya/D;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lya/D;-><init>(Lja/y;Lra/o;Lra/o;Ljava/util/concurrent/Callable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final b1(Lra/o;)Lja/l;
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
    invoke-virtual {p0}, Lja/s;->J1()Lja/l;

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
    return-object p1
.end method

.method public final c0(Lra/o;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-TT;+",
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
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/A;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/A;-><init>(Lja/y;Lra/o;)V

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

.method public final c1()Lja/s;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {}, Lta/a;->c()Lra/r;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {p0, v0, v1, v2}, Lja/s;->e1(JLra/r;)Lja/s;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public final c2(Lja/y;Lra/c;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "+TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
            "Lja/s<",
            "TR;>;"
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
    invoke-static {p0, p1, p2}, Lja/s;->Z1(Lja/y;Lja/y;Lra/c;)Lja/s;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final d0(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lza/i;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lza/i;-><init>(Lja/y;Lra/o;)V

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

.method public final d1(J)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    invoke-static {}, Lta/a;->c()Lra/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lja/s;->e1(JLra/r;)Lja/s;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final e0(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;)",
            "Lja/l<",
            "TR;>;"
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
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lza/j;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lza/j;-><init>(Lja/y;Lra/o;)V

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

.method public final e1(JLra/r;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    invoke-virtual {p0}, Lja/s;->J1()Lja/l;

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
    invoke-virtual {p1}, Lja/l;->F5()Lja/s;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final f(Lja/y;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lja/y;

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
    invoke-static {v0}, Lja/s;->e([Lja/y;)Lja/s;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final f0(Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/E;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/E;-><init>(Lja/y;Lra/o;)V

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

.method public final f1(Lra/d;)Lja/s;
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
    invoke-virtual {p0}, Lja/s;->J1()Lja/l;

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
    invoke-virtual {p1}, Lja/l;->F5()Lja/s;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final g(Lja/t;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lja/t;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/t<",
            "TT;+TR;>;)TR;"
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
    check-cast p1, Lja/t;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/t;->a(Lja/s;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final g0(Lra/o;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/F;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/F;-><init>(Lja/y;Lra/o;)V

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

.method public final g1(Lra/r;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, v1, p1}, Lja/s;->e1(JLra/r;)Lja/s;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final h()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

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
    invoke-virtual {p0, v0}, Lja/s;->a(Lja/v;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lva/h;->b()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final h0(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;)",
            "Lja/l<",
            "TU;>;"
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
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/B;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/B;-><init>(Lja/y;Lra/o;)V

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

.method public final h1(Lra/e;)Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/e;",
            ")",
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
    const-string v0, "stop is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-wide v0, 0x7fffffffffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lta/a;->v(Lra/e;)Lra/r;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, v0, v1, p1}, Lja/s;->e1(JLra/r;)Lja/s;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final i(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "defaultValue is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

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
    invoke-virtual {p0, v0}, Lja/s;->a(Lja/v;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lva/h;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final i0(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;)",
            "Lja/B<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/C;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/C;-><init>(Lja/y;Lra/o;)V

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

.method public final i1(Lra/o;)Lja/s;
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
    invoke-virtual {p0}, Lja/s;->J1()Lja/l;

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
    invoke-virtual {p1}, Lja/l;->F5()Lja/s;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final j()Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    new-instance v0, Lya/c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lya/c;-><init>(Lja/y;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final k(Ljava/lang/Class;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+TU;>;)",
            "Lja/s<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "clazz is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->e(Ljava/lang/Class;)Lra/o;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/s;->v0(Lra/o;)Lja/s;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final l(Lja/z;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/z<",
            "-TT;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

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
    check-cast p1, Lja/z;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/z;->a(Lja/s;)Lja/y;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lja/s;->R1(Lja/y;)Lja/s;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final l1()Loa/c;
    .locals 3
    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lta/a;->f:Lra/g;

    .line 6
    .line 7
    sget-object v2, Lta/a;->c:Lra/a;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1, v2}, Lja/s;->o1(Lra/g;Lra/g;Lra/a;)Loa/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final m1(Lra/g;)Loa/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Lta/a;->f:Lra/g;

    .line 2
    .line 3
    sget-object v1, Lta/a;->c:Lra/a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lja/s;->o1(Lra/g;Lra/g;Lra/a;)Loa/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final n1(Lra/g;Lra/g;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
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
    sget-object v0, Lta/a;->c:Lra/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lja/s;->o1(Lra/g;Lra/g;Lra/a;)Loa/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final o1(Lra/g;Lra/g;Lra/a;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            ")",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onSuccess is null"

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
    new-instance v0, Lya/d;

    .line 17
    .line 18
    invoke-direct {v0, p1, p2, p3}, Lya/d;-><init>(Lra/g;Lra/g;Lra/a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lja/s;->r1(Lja/v;)Lja/v;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Loa/c;

    .line 26
    .line 27
    return-object p1
.end method

.method public abstract p1(Lja/v;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation
.end method

.method public final q0()Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    new-instance v0, Lya/N;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lya/N;-><init>(Lja/y;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final q1(Lja/J;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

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
    new-instance v0, Lya/d0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/d0;-><init>(Lja/y;Lja/J;)V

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

.method public final r0()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lya/P;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lya/P;-><init>(Lja/y;)V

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

.method public final r1(Lja/v;)Lja/v;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lja/v<",
            "-TT;>;>(TE;)TE;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lja/s;->a(Lja/v;)V

    .line 2
    .line 3
    .line 4
    return-object p1
.end method

.method public final s0()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lya/S;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lya/S;-><init>(Lja/y;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final s1(Lja/y;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/e0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/e0;-><init>(Lja/y;Lja/y;)V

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

.method public final t1(Lja/Q;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/f0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/f0;-><init>(Lja/y;Lja/Q;)V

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

.method public final u0(Lja/x;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/x<",
            "+TR;-TT;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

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
    new-instance v0, Lya/U;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/U;-><init>(Lja/y;Lja/x;)V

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

.method public final u1(Lja/y;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/y<",
            "TU;>;)",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/g0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/g0;-><init>(Lja/y;Lja/y;)V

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

.method public final v0(Lra/o;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TR;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/V;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/V;-><init>(Lja/y;Lra/o;)V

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

.method public final v1(Lorg/reactivestreams/Publisher;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;)",
            "Lja/s<",
            "TT;>;"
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/h0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/h0;-><init>(Lja/y;Lorg/reactivestreams/Publisher;)V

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

.method public final w1()LJa/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJa/n<",
            "TT;>;"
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
    invoke-virtual {p0, v0}, Lja/s;->a(Lja/v;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final x1(Z)LJa/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "LJa/n<",
            "TT;>;"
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
    invoke-virtual {p0, v0}, Lja/s;->a(Lja/v;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final y1(JLjava/util/concurrent/TimeUnit;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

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
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/s;->A1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/s;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lra/o;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/G;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/G;-><init>(Lja/y;Lra/o;)V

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

.method public final z1(JLjava/util/concurrent/TimeUnit;Lja/y;)Lja/s;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/y<",
            "+TT;>;)",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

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
    invoke-virtual/range {v1 .. v6}, Lja/s;->B1(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/y;)Lja/s;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
