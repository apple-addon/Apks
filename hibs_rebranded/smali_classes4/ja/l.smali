.class public abstract Lja/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/reactivestreams/Publisher;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lorg/reactivestreams/Publisher<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "rx2.buffer-size"

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Integer;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    sput v0, Lja/l;->a:I

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static varargs A0([Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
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
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    aget-object p0, p0, v2

    .line 15
    .line 16
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    new-instance v0, Lxa/v;

    .line 22
    .line 23
    invoke-direct {v0, p0, v2}, Lxa/v;-><init>([Lorg/reactivestreams/Publisher;Z)V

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
.end method

.method public static A5(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/d;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lra/d<",
            "-TT;-TT;>;)",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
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
    invoke-static {p0, p1, p2, v0}, Lja/l;->B5(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/d;I)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static varargs A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 7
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
            "+TR;>;ZI[",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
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
    array-length v0, p3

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
    const-string v0, "zipper is null"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    const-string v0, "bufferSize"

    .line 15
    .line 16
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 17
    .line 18
    .line 19
    new-instance v0, Lxa/a2;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    move-object v1, v0

    .line 23
    move-object v2, p3

    .line 24
    move-object v4, p0

    .line 25
    move v5, p2

    .line 26
    move v6, p1

    .line 27
    invoke-direct/range {v1 .. v6}, Lxa/a2;-><init>([Lorg/reactivestreams/Publisher;Ljava/lang/Iterable;Lra/o;IZ)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static varargs B0([Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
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
    const/4 v0, 0x0

    .line 14
    aget-object p0, p0, v0

    .line 15
    .line 16
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    new-instance v0, Lxa/v;

    .line 22
    .line 23
    invoke-direct {v0, p0, v1}, Lxa/v;-><init>([Lorg/reactivestreams/Publisher;Z)V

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
.end method

.method public static B5(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/d;I)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lra/d<",
            "-TT;-TT;>;I)",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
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
    const-string v0, "isEqual is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "bufferSize"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 19
    .line 20
    .line 21
    new-instance v0, Lxa/o1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/o1;-><init>(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/d;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static B8(Ljava/lang/Iterable;Lra/o;ZI)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;ZI)",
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
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/a2;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    move-object v1, v0

    .line 20
    move-object v3, p0

    .line 21
    move-object v4, p1

    .line 22
    move v5, p3

    .line 23
    move v6, p2

    .line 24
    invoke-direct/range {v1 .. v6}, Lxa/a2;-><init>([Lorg/reactivestreams/Publisher;Ljava/lang/Iterable;Lra/o;IZ)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static varargs C0(II[Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "maxConcurrency"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    const-string v0, "prefetch"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/x;

    .line 17
    .line 18
    new-instance v2, Lxa/h0;

    .line 19
    .line 20
    invoke-direct {v2, p2}, Lxa/h0;-><init>([Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    sget-object v6, LHa/j;->a:LHa/j;

    .line 28
    .line 29
    move-object v1, v0

    .line 30
    move v4, p0

    .line 31
    move v5, p1

    .line 32
    invoke-direct/range {v1 .. v6}, Lxa/x;-><init>(Lja/l;Lra/o;IILHa/j;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public static varargs D0([Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1, p0}, Lja/l;->C0(II[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static E0(Ljava/lang/Iterable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lta/a;->k()Lra/o;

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

.method public static F0(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {p0, v0, v1}, Lja/l;->H0(Lorg/reactivestreams/Publisher;IZ)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static G3(Ljava/lang/Iterable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lja/l;->l2(Lra/o;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static H0(Lorg/reactivestreams/Publisher;IZ)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;IZ)",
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0, p1, p2}, Lja/l;->U0(Lra/o;IZ)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static H3(Ljava/lang/Iterable;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p0}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0, p1}, Lja/l;->m2(Lra/o;I)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static H4(II)Lja/l;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lja/l<",
            "Ljava/lang/Integer;",
            ">;"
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
    if-ltz p1, :cond_3

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    if-ne p1, v0, :cond_1

    .line 12
    .line 13
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lja/l;->p3(Ljava/lang/Object;)Lja/l;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_1
    int-to-long v0, p0

    .line 23
    add-int/lit8 v2, p1, -0x1

    .line 24
    .line 25
    int-to-long v2, v2

    .line 26
    add-long/2addr v0, v2

    .line 27
    const-wide/32 v2, 0x7fffffff

    .line 28
    .line 29
    .line 30
    cmp-long v4, v0, v2

    .line 31
    .line 32
    if-gtz v4, :cond_2

    .line 33
    .line 34
    new-instance v0, Lxa/U0;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1}, Lxa/U0;-><init>(II)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    const-string p1, "Integer overflow"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 53
    .line 54
    new-instance v0, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v1, "count >= 0 required but it was "

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p0
.end method

.method public static I0(Ljava/lang/Iterable;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p0, v0, v1}, Lja/l;->J0(Ljava/lang/Iterable;II)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static I3(Ljava/lang/Iterable;II)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;II)",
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v0, v1, p1, p2}, Lja/l;->w2(Lra/o;ZII)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static I4(JJ)Lja/l;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Lja/l<",
            "Ljava/lang/Long;",
            ">;"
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-ltz v2, :cond_4

    .line 6
    .line 7
    if-nez v2, :cond_0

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
    const-wide/16 v2, 0x1

    .line 15
    .line 16
    cmp-long v4, p2, v2

    .line 17
    .line 18
    if-nez v4, :cond_1

    .line 19
    .line 20
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Lja/l;->p3(Ljava/lang/Object;)Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    sub-long v2, p2, v2

    .line 30
    .line 31
    add-long/2addr v2, p0

    .line 32
    cmp-long v4, p0, v0

    .line 33
    .line 34
    if-lez v4, :cond_3

    .line 35
    .line 36
    cmp-long v4, v2, v0

    .line 37
    .line 38
    if-ltz v4, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    const-string p1, "Overflow! start + count is bigger than Long.MAX_VALUE"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_3
    :goto_0
    new-instance v0, Lxa/V0;

    .line 50
    .line 51
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/V0;-><init>(JJ)V

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v0, "count >= 0 required but it was "

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p0
.end method

.method public static J0(Ljava/lang/Iterable;II)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;II)",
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
    const-string v0, "maxConcurrency"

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
    new-instance v0, Lxa/x;

    .line 17
    .line 18
    new-instance v2, Lxa/k0;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lxa/k0;-><init>(Ljava/lang/Iterable;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    sget-object v6, LHa/j;->a:LHa/j;

    .line 28
    .line 29
    move-object v1, v0

    .line 30
    move v4, p1

    .line 31
    move v5, p2

    .line 32
    invoke-direct/range {v1 .. v6}, Lxa/x;-><init>(Lja/l;Lra/o;IILHa/j;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public static J3(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, v0}, Lja/l;->K3(Lorg/reactivestreams/Publisher;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static K0(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p0, v0, v1}, Lja/l;->L0(Lorg/reactivestreams/Publisher;II)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static K3(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0, p1}, Lja/l;->m2(Lra/o;I)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static L0(Lorg/reactivestreams/Publisher;II)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;II)",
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
    const-string v0, "maxConcurrency"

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
    new-instance v0, Lxa/y;

    .line 17
    .line 18
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    sget-object v6, LHa/j;->a:LHa/j;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    move-object v2, p0

    .line 26
    move v4, p1

    .line 27
    move v5, p2

    .line 28
    invoke-direct/range {v1 .. v6}, Lxa/y;-><init>(Lorg/reactivestreams/Publisher;Lra/o;IILHa/j;)V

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

.method public static varargs L2([Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)",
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
    const-string v0, "items is null"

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
    const/4 v0, 0x0

    .line 19
    aget-object p0, p0, v0

    .line 20
    .line 21
    invoke-static {p0}, Lja/l;->p3(Ljava/lang/Object;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    new-instance v0, Lxa/h0;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lxa/h0;-><init>([Ljava/lang/Object;)V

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

.method public static L3(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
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
    new-array v1, v0, [Lorg/reactivestreams/Publisher;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-object p0, v1, v2

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v1, p0

    .line 19
    .line 20
    invoke-static {v1}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0, p1, v2, v0}, Lja/l;->v2(Lra/o;ZI)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static L7(Lorg/reactivestreams/Publisher;)Lja/l;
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
        value = .enum Lna/a;->f:Lna/a;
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
    instance-of v0, p0, Lja/l;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lxa/m0;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lxa/m0;-><init>(Lorg/reactivestreams/Publisher;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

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
    const-string v0, "unsafeCreate(Flowable) should be upgraded"

    .line 23
    .line 24
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public static M2(Ljava/util/concurrent/Callable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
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
    const-string v0, "supplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/i0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lxa/i0;-><init>(Ljava/util/concurrent/Callable;)V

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

.method public static M3(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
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
    new-array v1, v0, [Lorg/reactivestreams/Publisher;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    aput-object p0, v1, v2

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v1, p0

    .line 24
    .line 25
    const/4 p0, 0x2

    .line 26
    aput-object p2, v1, p0

    .line 27
    .line 28
    invoke-static {v1}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0, p1, v2, v0}, Lja/l;->v2(Lra/o;ZI)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static N2(Ljava/util/concurrent/Future;)Lja/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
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
    const-string v0, "future is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/j0;

    .line 7
    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v0, p0, v1, v2, v3}, Lxa/j0;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static N3(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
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
    new-array v1, v0, [Lorg/reactivestreams/Publisher;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    aput-object p0, v1, v2

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v1, p0

    .line 29
    .line 30
    const/4 p0, 0x2

    .line 31
    aput-object p2, v1, p0

    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    aput-object p3, v1, p0

    .line 35
    .line 36
    invoke-static {v1}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1, v2, v0}, Lja/l;->v2(Lra/o;ZI)Lja/l;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static N7(Ljava/util/concurrent/Callable;Lra/o;Lra/g;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;",
            "Lra/g<",
            "-TD;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, p2, v0}, Lja/l;->O7(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static O2(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lja/l;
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
    new-instance v0, Lxa/j0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/j0;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static varargs O3(II[Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p2}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p2, v0, v1, p0, p1}, Lja/l;->w2(Lra/o;ZII)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static O7(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;",
            "Lra/g<",
            "-TD;>;Z)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/S1;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/S1;-><init>(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)V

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
.end method

.method public static P2(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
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
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, p2, p3}, Lja/l;->O2(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p4}, Lja/l;->f6(Lja/J;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static varargs P3([Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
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
    move-result-object v0

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    array-length p0, p0

    .line 10
    invoke-virtual {v0, v1, p0}, Lja/l;->m2(Lra/o;I)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static Q2(Ljava/util/concurrent/Future;Lja/J;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;",
            "Lja/J;",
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
    invoke-static {p0}, Lja/l;->N2(Ljava/util/concurrent/Future;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lja/l;->f6(Lja/J;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static varargs Q3(II[Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p2}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p2, v0, v1, p0, p1}, Lja/l;->w2(Lra/o;ZII)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static R2(Ljava/lang/Iterable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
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
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/k0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lxa/k0;-><init>(Ljava/lang/Iterable;)V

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

.method public static varargs R3([Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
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
    move-result-object v0

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x1

    .line 10
    array-length p0, p0

    .line 11
    invoke-virtual {v0, v1, v2, p0}, Lja/l;->v2(Lra/o;ZI)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static S2(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    instance-of v0, p0, Lja/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lja/l;

    .line 6
    .line 7
    invoke-static {p0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "publisher is null"

    .line 13
    .line 14
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    new-instance v0, Lxa/m0;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lxa/m0;-><init>(Lorg/reactivestreams/Publisher;)V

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

.method public static S3(Ljava/lang/Iterable;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lta/a;->k()Lra/o;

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

.method public static T2(Ljava/util/concurrent/Callable;Lra/b;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lra/b<",
            "TS;",
            "Lja/k<",
            "TT;>;>;)",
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
    const-string v0, "generator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lxa/t0;->i(Lra/b;)Lra/c;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p0, p1, v0}, Lja/l;->W2(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static T3(Ljava/lang/Iterable;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p0}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v0, v1, p1}, Lja/l;->v2(Lra/o;ZI)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static U()I
    .locals 1

    .line 1
    sget v0, Lja/l;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public static U2(Ljava/util/concurrent/Callable;Lra/b;Lra/g;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lra/b<",
            "TS;",
            "Lja/k<",
            "TT;>;>;",
            "Lra/g<",
            "-TS;>;)",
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
    const-string v0, "generator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lxa/t0;->i(Lra/b;)Lra/c;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p0, p1, p2}, Lja/l;->W2(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static U3(Ljava/lang/Iterable;II)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;II)",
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v0, v1, p1, p2}, Lja/l;->w2(Lra/o;ZII)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static V2(Ljava/util/concurrent/Callable;Lra/c;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lra/c<",
            "TS;",
            "Lja/k<",
            "TT;>;TS;>;)",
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
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, v0}, Lja/l;->W2(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static V3(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, v0}, Lja/l;->W3(Lorg/reactivestreams/Publisher;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static W2(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lra/c<",
            "TS;",
            "Lja/k<",
            "TT;>;TS;>;",
            "Lra/g<",
            "-TS;>;)",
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
    const-string v0, "initialState is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "generator is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "disposeState is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/n0;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2}, Lxa/n0;-><init>(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)V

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
.end method

.method public static W3(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v0, v1, p1}, Lja/l;->v2(Lra/o;ZI)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static X2(Lra/g;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/g<",
            "Lja/k<",
            "TT;>;>;)",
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
    const-string v0, "generator is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lta/a;->u()Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p0}, Lxa/t0;->j(Lra/g;)Lra/c;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v0, p0, v1}, Lja/l;->W2(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)Lja/l;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static X3(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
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
    new-array v1, v0, [Lorg/reactivestreams/Publisher;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-object p0, v1, v2

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v1, p0

    .line 19
    .line 20
    invoke-static {v1}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p1, v1, p0, v0}, Lja/l;->v2(Lra/o;ZI)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static Y3(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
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
    new-array v1, v0, [Lorg/reactivestreams/Publisher;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    aput-object p0, v1, v2

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v1, p0

    .line 24
    .line 25
    const/4 p1, 0x2

    .line 26
    aput-object p2, v1, p1

    .line 27
    .line 28
    invoke-static {v1}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p1, p2, p0, v0}, Lja/l;->v2(Lra/o;ZI)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static Z3(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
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
    new-array v1, v0, [Lorg/reactivestreams/Publisher;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    aput-object p0, v1, v2

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v1, p0

    .line 29
    .line 30
    const/4 p1, 0x2

    .line 31
    aput-object p2, v1, p1

    .line 32
    .line 33
    const/4 p1, 0x3

    .line 34
    aput-object p3, v1, p1

    .line 35
    .line 36
    invoke-static {v1}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1, p2, p0, v0}, Lja/l;->v2(Lra/o;ZI)Lja/l;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static a0(Ljava/lang/Iterable;Lra/o;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, v0}, Lja/l;->b0(Ljava/lang/Iterable;Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static b(Ljava/lang/Iterable;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/h;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1, p0}, Lxa/h;-><init>([Lorg/reactivestreams/Publisher;Ljava/lang/Iterable;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static b0(Ljava/lang/Iterable;Lra/o;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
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
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "combiner is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/u;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {v0, p0, p1, p2, v1}, Lxa/u;-><init>(Ljava/lang/Iterable;Lra/o;IZ)V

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

.method public static varargs c([Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    aget-object p0, p0, v0

    .line 19
    .line 20
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance v0, Lxa/h;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, p0, v1}, Lxa/h;-><init>([Lorg/reactivestreams/Publisher;Ljava/lang/Iterable;)V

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

.method public static c0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/n;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT5;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT6;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT7;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT8;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT9;>;",
            "Lra/n<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;-TT9;+TR;>;)",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {p9, v0}, Lja/l;->k0(Lra/o;[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0
.end method

.method public static d0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/m;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT5;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT6;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT7;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT8;>;",
            "Lra/m<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;+TR;>;)",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {p8, v0}, Lja/l;->k0(Lra/o;[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method

.method public static e0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/l;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT5;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT6;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT7;>;",
            "Lra/l<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;+TR;>;)",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {p7, v0}, Lja/l;->k0(Lra/o;[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0
.end method

.method public static e2()Lja/l;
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
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Lxa/X;->b:Lja/l;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static e4()Lja/l;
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
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Lxa/J0;->b:Lja/l;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static f0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/k;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT5;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT6;>;",
            "Lra/k<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;+TR;>;)",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {p6, v0}, Lja/l;->k0(Lra/o;[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method public static f2(Ljava/lang/Throwable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Throwable;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "throwable is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lta/a;->m(Ljava/lang/Object;)Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Lja/l;->g2(Ljava/util/concurrent/Callable;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static g0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/j;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT5;>;",
            "Lra/j<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;+TR;>;)",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {p5, v0}, Lja/l;->k0(Lra/o;[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public static g2(Ljava/util/concurrent/Callable;)Lja/l;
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
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/Y;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lxa/Y;-><init>(Ljava/util/concurrent/Callable;)V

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

.method public static h0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/i;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lra/i<",
            "-TT1;-TT2;-TT3;-TT4;+TR;>;)",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {p4, v0}, Lja/l;->k0(Lra/o;[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static h3(JJLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v5

    .line 5
    move-wide v0, p0

    .line 6
    move-wide v2, p2

    .line 7
    move-object v4, p4

    .line 8
    invoke-static/range {v0 .. v5}, Lja/l;->i3(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static i0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/h;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lra/h<",
            "-TT1;-TT2;-TT3;+TR;>;)",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {p3, v0}, Lja/l;->k0(Lra/o;[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static i3(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/u0;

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
    invoke-static {v1, v2, p2, p3}, Ljava/lang/Math;->max(JJ)J

    .line 20
    .line 21
    .line 22
    move-result-wide v4

    .line 23
    move-object v1, v0

    .line 24
    move-wide v2, p0

    .line 25
    move-object v6, p4

    .line 26
    move-object v7, p5

    .line 27
    invoke-direct/range {v1 .. v7}, Lxa/u0;-><init>(JJLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static j0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/c;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lra/c<",
            "-TT1;-TT2;+TR;>;)",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {p2, v0}, Lja/l;->k0(Lra/o;[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static j3(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v5

    .line 5
    move-wide v0, p0

    .line 6
    move-wide v2, p0

    .line 7
    move-object v4, p2

    .line 8
    invoke-static/range {v0 .. v5}, Lja/l;->i3(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static varargs k0(Lra/o;[Lorg/reactivestreams/Publisher;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1, p0, v0}, Lja/l;->m0([Lorg/reactivestreams/Publisher;Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static k3(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    move-wide v0, p0

    .line 2
    move-wide v2, p0

    .line 3
    move-object v4, p2

    .line 4
    move-object v5, p3

    .line 5
    invoke-static/range {v0 .. v5}, Lja/l;->i3(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static l0([Lorg/reactivestreams/Publisher;Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, v0}, Lja/l;->m0([Lorg/reactivestreams/Publisher;Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static l3(JJJJLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v9

    .line 5
    move-wide v0, p0

    .line 6
    move-wide v2, p2

    .line 7
    move-wide v4, p4

    .line 8
    move-wide/from16 v6, p6

    .line 9
    .line 10
    move-object/from16 v8, p8

    .line 11
    .line 12
    invoke-static/range {v0 .. v9}, Lja/l;->m3(JJJJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public static m0([Lorg/reactivestreams/Publisher;Lra/o;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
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
    const-string v0, "combiner is null"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    const-string v0, "bufferSize"

    .line 20
    .line 21
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 22
    .line 23
    .line 24
    new-instance v0, Lxa/u;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {v0, p0, p1, p2, v1}, Lxa/u;-><init>([Lorg/reactivestreams/Publisher;Lra/o;IZ)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static m3(JJJJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    move-wide/from16 v0, p2

    .line 2
    .line 3
    move-wide/from16 v2, p4

    .line 4
    .line 5
    move-object/from16 v9, p8

    .line 6
    .line 7
    move-object/from16 v10, p9

    .line 8
    .line 9
    const-wide/16 v4, 0x0

    .line 10
    .line 11
    cmp-long v6, v0, v4

    .line 12
    .line 13
    if-ltz v6, :cond_3

    .line 14
    .line 15
    if-nez v6, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, v2, v3, v9, v10}, Lja/l;->y1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_0
    const-wide/16 v6, 0x1

    .line 27
    .line 28
    sub-long/2addr v0, v6

    .line 29
    add-long v6, p0, v0

    .line 30
    .line 31
    cmp-long v0, p0, v4

    .line 32
    .line 33
    if-lez v0, :cond_2

    .line 34
    .line 35
    cmp-long v0, v6, v4

    .line 36
    .line 37
    if-ltz v0, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 41
    .line 42
    const-string v1, "Overflow! start + count is bigger than Long.MAX_VALUE"

    .line 43
    .line 44
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_2
    :goto_0
    const-string v0, "unit is null"

    .line 49
    .line 50
    invoke-static {v9, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    const-string v0, "scheduler is null"

    .line 54
    .line 55
    invoke-static {v10, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    new-instance v11, Lxa/v0;

    .line 59
    .line 60
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 61
    .line 62
    .line 63
    move-result-wide v12

    .line 64
    move-wide/from16 v0, p6

    .line 65
    .line 66
    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 67
    .line 68
    .line 69
    move-result-wide v14

    .line 70
    move-object v0, v11

    .line 71
    move-wide/from16 v1, p0

    .line 72
    .line 73
    move-wide v3, v6

    .line 74
    move-wide v5, v12

    .line 75
    move-wide v7, v14

    .line 76
    move-object/from16 v9, p8

    .line 77
    .line 78
    move-object/from16 v10, p9

    .line 79
    .line 80
    invoke-direct/range {v0 .. v10}, Lxa/v0;-><init>(JJJJLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v11}, LLa/a;->R(Lja/l;)Lja/l;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    return-object v0

    .line 88
    :cond_3
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 89
    .line 90
    new-instance v3, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    const-string v4, "count >= 0 required but it was "

    .line 96
    .line 97
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v2
.end method

.method public static n0(Ljava/lang/Iterable;Lra/o;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, v0}, Lja/l;->o0(Ljava/lang/Iterable;Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static o0(Ljava/lang/Iterable;Lra/o;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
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
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "combiner is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/u;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {v0, p0, p1, p2, v1}, Lxa/u;-><init>(Ljava/lang/Iterable;Lra/o;IZ)V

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

.method public static o7(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    invoke-static {p0, p1, p2, v0}, Lja/l;->p7(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static o8(Ljava/lang/Iterable;Lra/o;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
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
    new-instance v0, Lxa/a2;

    .line 12
    .line 13
    invoke-static {}, Lja/l;->U()I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    move-object v1, v0

    .line 20
    move-object v3, p0

    .line 21
    move-object v4, p1

    .line 22
    invoke-direct/range {v1 .. v6}, Lxa/a2;-><init>([Lorg/reactivestreams/Publisher;Ljava/lang/Iterable;Lra/o;IZ)V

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

.method public static varargs p0(Lra/o;I[Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 0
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
            "+TR;>;I[",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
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
    invoke-static {p2, p0, p1}, Lja/l;->s0([Lorg/reactivestreams/Publisher;Lra/o;I)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static p3(Ljava/lang/Object;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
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
    const-string v0, "item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/x0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lxa/x0;-><init>(Ljava/lang/Object;)V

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

.method public static p7(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    new-instance v0, Lxa/O1;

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
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/O1;-><init>(JLjava/util/concurrent/TimeUnit;Lja/J;)V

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

.method public static p8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/n;)Lja/l;
    .locals 3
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT5;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT6;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT7;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT8;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT9;>;",
            "Lra/n<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;-TT9;+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const/16 v1, 0x9

    .line 55
    .line 56
    new-array v1, v1, [Lorg/reactivestreams/Publisher;

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    aput-object p0, v1, v2

    .line 60
    .line 61
    const/4 p0, 0x1

    .line 62
    aput-object p1, v1, p0

    .line 63
    .line 64
    const/4 p0, 0x2

    .line 65
    aput-object p2, v1, p0

    .line 66
    .line 67
    const/4 p0, 0x3

    .line 68
    aput-object p3, v1, p0

    .line 69
    .line 70
    const/4 p0, 0x4

    .line 71
    aput-object p4, v1, p0

    .line 72
    .line 73
    const/4 p0, 0x5

    .line 74
    aput-object p5, v1, p0

    .line 75
    .line 76
    const/4 p0, 0x6

    .line 77
    aput-object p6, v1, p0

    .line 78
    .line 79
    const/4 p0, 0x7

    .line 80
    aput-object p7, v1, p0

    .line 81
    .line 82
    const/16 p0, 0x8

    .line 83
    .line 84
    aput-object p8, v1, p0

    .line 85
    .line 86
    invoke-static {p9, v2, v0, v1}, Lja/l;->A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0
.end method

.method public static varargs q0(Lra/o;[Lorg/reactivestreams/Publisher;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1, p0, v0}, Lja/l;->s0([Lorg/reactivestreams/Publisher;Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static q3(Ljava/lang/Object;Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;)",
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
    const-string v0, "The first item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "The second item is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [Ljava/lang/Object;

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
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static q8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/m;)Lja/l;
    .locals 3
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT5;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT6;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT7;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT8;>;",
            "Lra/m<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/16 v1, 0x8

    .line 50
    .line 51
    new-array v1, v1, [Lorg/reactivestreams/Publisher;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    aput-object p0, v1, v2

    .line 55
    .line 56
    const/4 p0, 0x1

    .line 57
    aput-object p1, v1, p0

    .line 58
    .line 59
    const/4 p0, 0x2

    .line 60
    aput-object p2, v1, p0

    .line 61
    .line 62
    const/4 p0, 0x3

    .line 63
    aput-object p3, v1, p0

    .line 64
    .line 65
    const/4 p0, 0x4

    .line 66
    aput-object p4, v1, p0

    .line 67
    .line 68
    const/4 p0, 0x5

    .line 69
    aput-object p5, v1, p0

    .line 70
    .line 71
    const/4 p0, 0x6

    .line 72
    aput-object p6, v1, p0

    .line 73
    .line 74
    const/4 p0, 0x7

    .line 75
    aput-object p7, v1, p0

    .line 76
    .line 77
    invoke-static {p8, v2, v0, v1}, Lja/l;->A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method

.method public static r0([Lorg/reactivestreams/Publisher;Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, v0}, Lja/l;->s0([Lorg/reactivestreams/Publisher;Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static r1(Lja/o;Lja/b;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/o<",
            "TT;>;",
            "Lja/b;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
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
    const-string v0, "mode is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/F;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lxa/F;-><init>(Lja/o;Lja/b;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static r3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;)",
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
    const-string v0, "The first item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "The second item is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "The third item is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    new-array v0, v0, [Ljava/lang/Object;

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
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static r8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/l;)Lja/l;
    .locals 3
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT5;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT6;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT7;>;",
            "Lra/l<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v1, 0x7

    .line 45
    new-array v1, v1, [Lorg/reactivestreams/Publisher;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    aput-object p0, v1, v2

    .line 49
    .line 50
    const/4 p0, 0x1

    .line 51
    aput-object p1, v1, p0

    .line 52
    .line 53
    const/4 p0, 0x2

    .line 54
    aput-object p2, v1, p0

    .line 55
    .line 56
    const/4 p0, 0x3

    .line 57
    aput-object p3, v1, p0

    .line 58
    .line 59
    const/4 p0, 0x4

    .line 60
    aput-object p4, v1, p0

    .line 61
    .line 62
    const/4 p0, 0x5

    .line 63
    aput-object p5, v1, p0

    .line 64
    .line 65
    const/4 p0, 0x6

    .line 66
    aput-object p6, v1, p0

    .line 67
    .line 68
    invoke-static {p7, v2, v0, v1}, Lja/l;->A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public static s0([Lorg/reactivestreams/Publisher;Lra/o;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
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
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "combiner is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    array-length v0, p0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    new-instance v0, Lxa/u;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-direct {v0, p0, p1, p2, v1}, Lxa/u;-><init>([Lorg/reactivestreams/Publisher;Lra/o;IZ)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static s3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;)",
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
    const-string v0, "The first item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "The second item is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "The third item is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "The fourth item is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    new-array v0, v0, [Ljava/lang/Object;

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
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static s8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/k;)Lja/l;
    .locals 3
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT5;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT6;>;",
            "Lra/k<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/4 v1, 0x6

    .line 40
    new-array v1, v1, [Lorg/reactivestreams/Publisher;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    aput-object p0, v1, v2

    .line 44
    .line 45
    const/4 p0, 0x1

    .line 46
    aput-object p1, v1, p0

    .line 47
    .line 48
    const/4 p0, 0x2

    .line 49
    aput-object p2, v1, p0

    .line 50
    .line 51
    const/4 p0, 0x3

    .line 52
    aput-object p3, v1, p0

    .line 53
    .line 54
    const/4 p0, 0x4

    .line 55
    aput-object p4, v1, p0

    .line 56
    .line 57
    const/4 p0, 0x5

    .line 58
    aput-object p5, v1, p0

    .line 59
    .line 60
    invoke-static {p6, v2, v0, v1}, Lja/l;->A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method

.method public static t3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;)",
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
    const-string v0, "The first item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "The second item is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "The third item is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "The fourth item is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "The fifth item is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x5

    .line 27
    new-array v0, v0, [Ljava/lang/Object;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    aput-object p0, v0, v1

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    aput-object p1, v0, p0

    .line 34
    .line 35
    const/4 p0, 0x2

    .line 36
    aput-object p2, v0, p0

    .line 37
    .line 38
    const/4 p0, 0x3

    .line 39
    aput-object p3, v0, p0

    .line 40
    .line 41
    const/4 p0, 0x4

    .line 42
    aput-object p4, v0, p0

    .line 43
    .line 44
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static t8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/j;)Lja/l;
    .locals 3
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT5;>;",
            "Lra/j<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x5

    .line 35
    new-array v1, v1, [Lorg/reactivestreams/Publisher;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    aput-object p0, v1, v2

    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    aput-object p1, v1, p0

    .line 42
    .line 43
    const/4 p0, 0x2

    .line 44
    aput-object p2, v1, p0

    .line 45
    .line 46
    const/4 p0, 0x3

    .line 47
    aput-object p3, v1, p0

    .line 48
    .line 49
    const/4 p0, 0x4

    .line 50
    aput-object p4, v1, p0

    .line 51
    .line 52
    invoke-static {p5, v2, v0, v1}, Lja/l;->A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static u0(Ljava/lang/Iterable;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x2

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {p0, v0, v1, v2}, Lja/l;->U0(Lra/o;IZ)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static u3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;)",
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
    const-string v0, "The first item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "The second item is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "The third item is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "The fourth item is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "The fifth item is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "The sixth item is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x6

    .line 32
    new-array v0, v0, [Ljava/lang/Object;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    aput-object p0, v0, v1

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    aput-object p1, v0, p0

    .line 39
    .line 40
    const/4 p0, 0x2

    .line 41
    aput-object p2, v0, p0

    .line 42
    .line 43
    const/4 p0, 0x3

    .line 44
    aput-object p3, v0, p0

    .line 45
    .line 46
    const/4 p0, 0x4

    .line 47
    aput-object p4, v0, p0

    .line 48
    .line 49
    const/4 p0, 0x5

    .line 50
    aput-object p5, v0, p0

    .line 51
    .line 52
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static u6(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lja/l;->j6(Lra/o;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static u8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/i;)Lja/l;
    .locals 3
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT4;>;",
            "Lra/i<",
            "-TT1;-TT2;-TT3;-TT4;+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x4

    .line 30
    new-array v1, v1, [Lorg/reactivestreams/Publisher;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    aput-object p0, v1, v2

    .line 34
    .line 35
    const/4 p0, 0x1

    .line 36
    aput-object p1, v1, p0

    .line 37
    .line 38
    const/4 p0, 0x2

    .line 39
    aput-object p2, v1, p0

    .line 40
    .line 41
    const/4 p0, 0x3

    .line 42
    aput-object p3, v1, p0

    .line 43
    .line 44
    invoke-static {p4, v2, v0, v1}, Lja/l;->A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static v0(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, v0}, Lja/l;->w0(Lorg/reactivestreams/Publisher;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static v3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;)",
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
    const-string v0, "The first item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "The second item is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "The third item is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "The fourth item is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "The fifth item is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "The sixth item is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v0, "The seventh item is null"

    .line 32
    .line 33
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x7

    .line 37
    new-array v0, v0, [Ljava/lang/Object;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    aput-object p0, v0, v1

    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    aput-object p1, v0, p0

    .line 44
    .line 45
    const/4 p0, 0x2

    .line 46
    aput-object p2, v0, p0

    .line 47
    .line 48
    const/4 p0, 0x3

    .line 49
    aput-object p3, v0, p0

    .line 50
    .line 51
    const/4 p0, 0x4

    .line 52
    aput-object p4, v0, p0

    .line 53
    .line 54
    const/4 p0, 0x5

    .line 55
    aput-object p5, v0, p0

    .line 56
    .line 57
    const/4 p0, 0x6

    .line 58
    aput-object p6, v0, p0

    .line 59
    .line 60
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method

.method public static v6(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0, p1}, Lja/l;->k6(Lra/o;I)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static v8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/h;)Lja/l;
    .locals 3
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT3;>;",
            "Lra/h<",
            "-TT1;-TT2;-TT3;+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x3

    .line 25
    new-array v1, v1, [Lorg/reactivestreams/Publisher;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    aput-object p0, v1, v2

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    aput-object p1, v1, p0

    .line 32
    .line 33
    const/4 p0, 0x2

    .line 34
    aput-object p2, v1, p0

    .line 35
    .line 36
    invoke-static {p3, v2, v0, v1}, Lja/l;->A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static w0(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0, p1}, Lja/l;->N0(Lra/o;I)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static w1(Ljava/util/concurrent/Callable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "supplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/I;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lxa/I;-><init>(Ljava/util/concurrent/Callable;)V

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

.method public static w3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;)",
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
    const-string v0, "The first item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "The second item is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "The third item is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "The fourth item is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "The fifth item is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "The sixth item is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v0, "The seventh item is null"

    .line 32
    .line 33
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-string v0, "The eighth item is null"

    .line 37
    .line 38
    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    const/16 v0, 0x8

    .line 42
    .line 43
    new-array v0, v0, [Ljava/lang/Object;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    aput-object p0, v0, v1

    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    aput-object p1, v0, p0

    .line 50
    .line 51
    const/4 p0, 0x2

    .line 52
    aput-object p2, v0, p0

    .line 53
    .line 54
    const/4 p0, 0x3

    .line 55
    aput-object p3, v0, p0

    .line 56
    .line 57
    const/4 p0, 0x4

    .line 58
    aput-object p4, v0, p0

    .line 59
    .line 60
    const/4 p0, 0x5

    .line 61
    aput-object p5, v0, p0

    .line 62
    .line 63
    const/4 p0, 0x6

    .line 64
    aput-object p6, v0, p0

    .line 65
    .line 66
    const/4 p0, 0x7

    .line 67
    aput-object p7, v0, p0

    .line 68
    .line 69
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method

.method public static w6(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, v0}, Lja/l;->x6(Lorg/reactivestreams/Publisher;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static w8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/c;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lra/c<",
            "-TT1;-TT2;+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x2

    .line 20
    new-array v1, v1, [Lorg/reactivestreams/Publisher;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    aput-object p0, v1, v2

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    aput-object p1, v1, p0

    .line 27
    .line 28
    invoke-static {p2, v2, v0, v1}, Lja/l;->A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static x0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {v0}, Lja/l;->A0([Lorg/reactivestreams/Publisher;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static x3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;TT;)",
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
    const-string v0, "The first item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "The second item is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "The third item is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "The fourth item is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "The fifth item is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "The sixth item is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v0, "The seventh item is null"

    .line 32
    .line 33
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-string v0, "The eighth item is null"

    .line 37
    .line 38
    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    const-string v0, "The ninth is null"

    .line 42
    .line 43
    invoke-static {p8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    const/16 v0, 0x9

    .line 47
    .line 48
    new-array v0, v0, [Ljava/lang/Object;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    aput-object p0, v0, v1

    .line 52
    .line 53
    const/4 p0, 0x1

    .line 54
    aput-object p1, v0, p0

    .line 55
    .line 56
    const/4 p0, 0x2

    .line 57
    aput-object p2, v0, p0

    .line 58
    .line 59
    const/4 p0, 0x3

    .line 60
    aput-object p3, v0, p0

    .line 61
    .line 62
    const/4 p0, 0x4

    .line 63
    aput-object p4, v0, p0

    .line 64
    .line 65
    const/4 p0, 0x5

    .line 66
    aput-object p5, v0, p0

    .line 67
    .line 68
    const/4 p0, 0x6

    .line 69
    aput-object p6, v0, p0

    .line 70
    .line 71
    const/4 p0, 0x7

    .line 72
    aput-object p7, v0, p0

    .line 73
    .line 74
    const/16 p0, 0x8

    .line 75
    .line 76
    aput-object p8, v0, p0

    .line 77
    .line 78
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
.end method

.method public static x6(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0, p1}, Lja/l;->p6(Lra/o;I)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static x8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/c;Z)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lra/c<",
            "-TT1;-TT2;+TR;>;Z)",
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
    invoke-static {}, Lja/l;->U()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x2

    .line 20
    new-array v1, v1, [Lorg/reactivestreams/Publisher;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    aput-object p0, v1, v2

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    aput-object p1, v1, p0

    .line 27
    .line 28
    invoke-static {p2, p3, v0, v1}, Lja/l;->A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static y0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {v0}, Lja/l;->A0([Lorg/reactivestreams/Publisher;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static y3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;TT;TT;)",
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
    const-string v0, "The first item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "The second item is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "The third item is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "The fourth item is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "The fifth item is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "The sixth item is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v0, "The seventh item is null"

    .line 32
    .line 33
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-string v0, "The eighth item is null"

    .line 37
    .line 38
    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    const-string v0, "The ninth item is null"

    .line 42
    .line 43
    invoke-static {p8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    const-string v0, "The tenth item is null"

    .line 47
    .line 48
    invoke-static {p9, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    const/16 v0, 0xa

    .line 52
    .line 53
    new-array v0, v0, [Ljava/lang/Object;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    aput-object p0, v0, v1

    .line 57
    .line 58
    const/4 p0, 0x1

    .line 59
    aput-object p1, v0, p0

    .line 60
    .line 61
    const/4 p0, 0x2

    .line 62
    aput-object p2, v0, p0

    .line 63
    .line 64
    const/4 p0, 0x3

    .line 65
    aput-object p3, v0, p0

    .line 66
    .line 67
    const/4 p0, 0x4

    .line 68
    aput-object p4, v0, p0

    .line 69
    .line 70
    const/4 p0, 0x5

    .line 71
    aput-object p5, v0, p0

    .line 72
    .line 73
    const/4 p0, 0x6

    .line 74
    aput-object p6, v0, p0

    .line 75
    .line 76
    const/4 p0, 0x7

    .line 77
    aput-object p7, v0, p0

    .line 78
    .line 79
    const/16 p0, 0x8

    .line 80
    .line 81
    aput-object p8, v0, p0

    .line 82
    .line 83
    const/16 p0, 0x9

    .line 84
    .line 85
    aput-object p9, v0, p0

    .line 86
    .line 87
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0
.end method

.method public static y5(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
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
    invoke-static {}, Lta/b;->d()Lra/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p0, p1, v0, v1}, Lja/l;->B5(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/d;I)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static y8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/c;ZI)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT2;>;",
            "Lra/c<",
            "-TT1;-TT2;+TR;>;ZI)",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {p2, p3, p4, v0}, Lja/l;->A8(Lra/o;ZI[Lorg/reactivestreams/Publisher;)Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static z0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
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
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {v0}, Lja/l;->A0([Lorg/reactivestreams/Publisher;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static z5(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;I)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;I)",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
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
    invoke-static {}, Lta/b;->d()Lra/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, v0, p2}, Lja/l;->B5(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/d;I)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static z8(Lorg/reactivestreams/Publisher;Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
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
    const-string v0, "zipper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lja/l;->w7()Lja/K;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p1}, Lxa/t0;->n(Lra/o;)Lra/o;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Lja/K;->c0(Lra/o;)Lja/l;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method


# virtual methods
.method public final A(Lra/g;Lra/g;Lra/a;I)V
    .locals 0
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
            "I)V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lxa/l;->d(Lorg/reactivestreams/Publisher;Lra/g;Lra/g;Lra/a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final A1(JLjava/util/concurrent/TimeUnit;Z)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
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
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move v5, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/l;->z1(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final A2(Lra/o;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;I)",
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
    const-string v0, "bufferSize"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/g0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/g0;-><init>(Lja/l;Lra/o;I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final A3()Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    new-instance v0, Lxa/y0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/y0;-><init>(Lorg/reactivestreams/Publisher;)V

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

.method public final A4()LKa/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LKa/b<",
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
    invoke-static {p0}, LKa/b;->y(Lorg/reactivestreams/Publisher;)LKa/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final A6(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    invoke-virtual {p0, p1}, Lja/l;->K6(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final A7(Lra/o;Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;TV;>;>;"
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
    const-string v0, "keySelector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "valueSelector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-static {}, LHa/m;->a()Ljava/util/concurrent/Callable;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, p2}, Lta/a;->G(Lra/o;Lra/o;)Lra/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, v0, p1}, Lja/l;->Y(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public final B(I)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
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
    invoke-virtual {p0, p1, p1}, Lja/l;->C(II)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final B1(Lorg/reactivestreams/Publisher;Lra/o;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;)",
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
    invoke-virtual {p0, p1}, Lja/l;->F1(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Lja/l;->C1(Lra/o;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final B2(Lra/o;Lra/c;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TV;>;)",
            "Lja/l<",
            "TV;>;"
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
    const-string v0, "resultSelector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lxa/t0;->a(Lra/o;)Lra/o;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {}, Lja/l;->U()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    invoke-static {}, Lja/l;->U()I

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    const/4 v4, 0x0

    .line 24
    move-object v1, p0

    .line 25
    move-object v3, p2

    .line 26
    invoke-virtual/range {v1 .. v6}, Lja/l;->r2(Lra/o;Lra/c;ZII)Lja/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final B3()Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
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
    new-instance v0, Lxa/z0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lxa/z0;-><init>(Lorg/reactivestreams/Publisher;Ljava/lang/Object;)V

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

.method public final B4(I)LKa/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LKa/b<",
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
    const-string v0, "parallelism"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, LKa/b;->z(Lorg/reactivestreams/Publisher;I)LKa/b;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final B6(I)Lja/l;
    .locals 3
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

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    if-ltz p1, :cond_2

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lxa/r0;

    .line 6
    .line 7
    invoke-direct {p1, p0}, Lxa/r0;-><init>(Lja/l;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, LLa/a;->R(Lja/l;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    if-ne p1, v0, :cond_1

    .line 17
    .line 18
    new-instance p1, Lxa/D1;

    .line 19
    .line 20
    invoke-direct {p1, p0}, Lxa/D1;-><init>(Lja/l;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, LLa/a;->R(Lja/l;)Lja/l;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_1
    new-instance v0, Lxa/C1;

    .line 29
    .line 30
    invoke-direct {v0, p0, p1}, Lxa/C1;-><init>(Lja/l;I)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_2
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v2, "count >= 0 required but it was "

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0
.end method

.method public final B7(Lra/o;Lra/o;Ljava/util/concurrent/Callable;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Map<",
            "TK;TV;>;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;TV;>;>;"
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
    const-string v0, "keySelector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "valueSelector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-static {p1, p2}, Lta/a;->G(Lra/o;Lra/o;)Lra/b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p3, p1}, Lja/l;->Y(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final C(II)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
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
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->D(IILjava/util/concurrent/Callable;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final C1(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;>;)",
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
    const-string v0, "itemDelayIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lxa/t0;->c(Lra/o;)Lra/o;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/l;->l2(Lra/o;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final C2(Lra/o;Lra/c;I)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TV;>;I)",
            "Lja/l<",
            "TV;>;"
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
    const-string v0, "resultSelector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lxa/t0;->a(Lra/o;)Lra/o;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-static {}, Lja/l;->U()I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    move-object v1, p0

    .line 21
    move-object v3, p2

    .line 22
    move v6, p3

    .line 23
    invoke-virtual/range {v1 .. v6}, Lja/l;->r2(Lra/o;Lra/c;ZII)Lja/l;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final C3(Lja/p;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/p<",
            "+TR;-TT;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "lifter is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/A0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/A0;-><init>(Lja/l;Lja/p;)V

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

.method public final C4(II)LKa/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "LKa/b<",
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
    const-string v0, "parallelism"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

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
    invoke-static {p0, p1, p2}, LKa/b;->A(Lorg/reactivestreams/Publisher;II)LKa/b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final C5()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lxa/p1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/p1;-><init>(Lja/l;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final C6(JJLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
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
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    const/4 v7, 0x0

    .line 6
    invoke-static {}, Lja/l;->U()I

    .line 7
    .line 8
    .line 9
    move-result v8

    .line 10
    move-object v0, p0

    .line 11
    move-wide v1, p1

    .line 12
    move-wide v3, p3

    .line 13
    move-object v5, p5

    .line 14
    invoke-virtual/range {v0 .. v8}, Lja/l;->E6(JJLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final C7(Lra/o;)Lja/K;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TT;>;>;>;"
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, LHa/m;->a()Ljava/util/concurrent/Callable;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {}, LHa/b;->c()Lra/o;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0, p1, v0, v1, v2}, Lja/l;->F7(Lra/o;Lra/o;Ljava/util/concurrent/Callable;Lra/o;)Lja/K;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final C8(Ljava/lang/Iterable;Lra/c;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "zipper is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/b2;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/b2;-><init>(Lja/l;Ljava/lang/Iterable;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final D(IILjava/util/concurrent/Callable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(II",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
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
    const-string v0, "count"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    const-string v0, "skip"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSupplier is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/m;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/m;-><init>(Lja/l;IILjava/util/concurrent/Callable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final D1(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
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
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/l;->E1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final D2(Lra/o;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;)",
            "Lja/l<",
            "TR;>;"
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
    const/4 v0, 0x0

    .line 2
    const v1, 0x7fffffff

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->E2(Lra/o;ZI)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final D3(J)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    new-instance v0, Lxa/B0;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1, p2}, Lxa/B0;-><init>(Lja/l;J)V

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

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "count >= 0 required but it was "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0
.end method

.method public final D4(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;+",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lja/l;->E4(Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final D5()Lja/l;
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
    invoke-virtual {p0}, Lja/l;->F4()Lqa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lqa/a;->L8()Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final D6(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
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
        value = "custom"
    .end annotation

    .line 1
    const/4 v7, 0x0

    .line 2
    invoke-static {}, Lja/l;->U()I

    .line 3
    .line 4
    .line 5
    move-result v8

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-wide v3, p3

    .line 9
    move-object v5, p5

    .line 10
    move-object v6, p6

    .line 11
    invoke-virtual/range {v0 .. v8}, Lja/l;->E6(JJLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final D7(Lra/o;Lra/o;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;"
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
    invoke-static {}, LHa/m;->a()Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, LHa/b;->c()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, p1, p2, v0, v1}, Lja/l;->F7(Lra/o;Lra/o;Ljava/util/concurrent/Callable;Lra/o;)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final D8(Lorg/reactivestreams/Publisher;Lra/c;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, p2}, Lja/l;->w8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/c;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final E(ILjava/util/concurrent/Callable;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(I",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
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
    invoke-virtual {p0, p1, p1, p2}, Lja/l;->D(IILjava/util/concurrent/Callable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final E1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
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
        value = "custom"
    .end annotation

    .line 1
    invoke-static {p1, p2, p3, p4}, Lja/l;->p7(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lja/l;->F1(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final E2(Lra/o;ZI)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;ZI)",
            "Lja/l<",
            "TR;>;"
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
    new-instance v0, Lxa/d0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/d0;-><init>(Lja/l;Lra/o;ZI)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final E3(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TR;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/C0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/C0;-><init>(Lja/l;Lra/o;)V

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

.method public final E4(Lra/o;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;I)",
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
    const-string v0, "selector is null"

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
    new-instance v0, Lxa/T0;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p0, p1, p2, v1}, Lxa/T0;-><init>(Lja/l;Lra/o;IZ)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final E5(Ljava/lang/Object;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lja/K<",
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
    const-string v0, "defaultItem is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/s1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/s1;-><init>(Lja/l;Ljava/lang/Object;)V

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

.method public final E6(JJLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "ZI)",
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
        value = "custom"
    .end annotation

    .line 1
    move-wide v2, p1

    .line 2
    const-string v0, "unit is null"

    .line 3
    .line 4
    move-object/from16 v6, p5

    .line 5
    .line 6
    invoke-static {v6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    const-string v0, "scheduler is null"

    .line 10
    .line 11
    move-object/from16 v7, p6

    .line 12
    .line 13
    invoke-static {v7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "bufferSize"

    .line 17
    .line 18
    move/from16 v8, p8

    .line 19
    .line 20
    invoke-static {v8, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 21
    .line 22
    .line 23
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    cmp-long v4, v2, v0

    .line 26
    .line 27
    if-ltz v4, :cond_0

    .line 28
    .line 29
    new-instance v10, Lxa/E1;

    .line 30
    .line 31
    move-object v0, v10

    .line 32
    move-object v1, p0

    .line 33
    move-wide v2, p1

    .line 34
    move-wide v4, p3

    .line 35
    move-object/from16 v6, p5

    .line 36
    .line 37
    move-object/from16 v7, p6

    .line 38
    .line 39
    move/from16 v8, p8

    .line 40
    .line 41
    move/from16 v9, p7

    .line 42
    .line 43
    invoke-direct/range {v0 .. v9}, Lxa/E1;-><init>(Lja/l;JJLjava/util/concurrent/TimeUnit;Lja/J;IZ)V

    .line 44
    .line 45
    .line 46
    invoke-static {v10}, LLa/a;->R(Lja/l;)Lja/l;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0

    .line 51
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 52
    .line 53
    new-instance v1, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v4, "count >= 0 required but it was "

    .line 59
    .line 60
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v0
.end method

.method public final E7(Lra/o;Lra/o;Ljava/util/concurrent/Callable;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;"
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
    invoke-static {}, LHa/b;->c()Lra/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/l;->F7(Lra/o;Lra/o;Ljava/util/concurrent/Callable;Lra/o;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final E8(Lorg/reactivestreams/Publisher;Lra/c;Z)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;Z)",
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
    invoke-static {p0, p1, p2, p3}, Lja/l;->x8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/c;Z)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final F(JJLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v6

    .line 5
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    .line 6
    .line 7
    .line 8
    move-result-object v7

    .line 9
    move-object v0, p0

    .line 10
    move-wide v1, p1

    .line 11
    move-wide v3, p3

    .line 12
    move-object v5, p5

    .line 13
    invoke-virtual/range {v0 .. v7}, Lja/l;->H(JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final F1(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;)",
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
    const-string v0, "subscriptionIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/K;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/K;-><init>(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)V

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

.method public final F2(Lra/o;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;)",
            "Lja/l<",
            "TR;>;"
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
    const/4 v0, 0x0

    .line 2
    const v1, 0x7fffffff

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->G2(Lra/o;ZI)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final F3()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "Lja/A<",
            "TT;>;>;"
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
    new-instance v0, Lxa/F0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/F0;-><init>(Lja/l;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final F4()Lqa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lqa/a<",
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
    invoke-virtual {p0, v0}, Lja/l;->G4(I)Lqa/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final F5()Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    new-instance v0, Lxa/r1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/r1;-><init>(Lja/l;)V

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

.method public final F6(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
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
    invoke-static {}, Lja/l;->U()I

    .line 7
    .line 8
    .line 9
    move-result v6

    .line 10
    move-object v0, p0

    .line 11
    move-wide v1, p1

    .line 12
    move-object v3, p3

    .line 13
    invoke-virtual/range {v0 .. v6}, Lja/l;->I6(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final F7(Lra/o;Lra/o;Ljava/util/concurrent/Callable;Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;",
            "Lra/o<",
            "-TK;+",
            "Ljava/util/Collection<",
            "-TV;>;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;"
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
    const-string v0, "keySelector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "valueSelector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "mapSupplier is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "collectionFactory is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p2, p4}, Lta/a;->H(Lra/o;Lra/o;Lra/o;)Lra/b;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p3, p1}, Lja/l;->Y(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final F8(Lorg/reactivestreams/Publisher;Lra/c;ZI)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;ZI)",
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
    invoke-static {p0, p1, p2, p3, p4}, Lja/l;->y8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/c;ZI)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final G(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    .line 4
    move-result-object v7

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-wide v3, p3

    .line 8
    move-object v5, p5

    .line 9
    move-object v6, p6

    .line 10
    invoke-virtual/range {v0 .. v7}, Lja/l;->H(JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final G1()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T2:",
            "Ljava/lang/Object;",
            ">()",
            "Lja/l<",
            "TT2;>;"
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
    new-instance v0, Lxa/L;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/L;-><init>(Lja/l;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final G2(Lra/o;ZI)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;ZI)",
            "Lja/l<",
            "TR;>;"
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
    new-instance v0, Lxa/f0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/f0;-><init>(Lja/l;Lra/o;ZI)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final G4(I)Lqa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lqa/a<",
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
    const-string v0, "bufferSize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lxa/S0;->R8(Lja/l;I)Lqa/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final G5()Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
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
    new-instance v0, Lxa/s1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lxa/s1;-><init>(Lja/l;Ljava/lang/Object;)V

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

.method public final G6(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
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
        value = "custom"
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    invoke-static {}, Lja/l;->U()I

    .line 3
    .line 4
    .line 5
    move-result v6

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    move-object v4, p4

    .line 10
    invoke-virtual/range {v0 .. v6}, Lja/l;->I6(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final G7()Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->f:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LAa/h0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/h0;-><init>(Lorg/reactivestreams/Publisher;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final H(JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;)Lja/l;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/l<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-object/from16 v7, p5

    .line 4
    .line 5
    invoke-static {v7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const-string v0, "scheduler is null"

    .line 9
    .line 10
    move-object/from16 v8, p6

    .line 11
    .line 12
    invoke-static {v8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string v0, "bufferSupplier is null"

    .line 16
    .line 17
    move-object/from16 v9, p7

    .line 18
    .line 19
    invoke-static {v9, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    new-instance v0, Lxa/q;

    .line 23
    .line 24
    const v10, 0x7fffffff

    .line 25
    .line 26
    .line 27
    const/4 v11, 0x0

    .line 28
    move-object v1, v0

    .line 29
    move-object v2, p0

    .line 30
    move-wide v3, p1

    .line 31
    move-wide v5, p3

    .line 32
    invoke-direct/range {v1 .. v11}, Lxa/q;-><init>(Lja/l;JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;IZ)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method

.method public final H1()Lja/l;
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lta/a;->g()Ljava/util/concurrent/Callable;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lja/l;->J1(Lra/o;Ljava/util/concurrent/Callable;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final H2(Lra/g;)Loa/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->f:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lja/l;->Z5(Lra/g;)Loa/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final H5(J)Lja/l;
    .locals 3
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-gtz v2, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Lxa/t1;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1, p2}, Lxa/t1;-><init>(Lja/l;J)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final H6(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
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
        value = "custom"
    .end annotation

    .line 1
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v6

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move v5, p5

    .line 10
    invoke-virtual/range {v0 .. v6}, Lja/l;->I6(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final H7()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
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
    invoke-static {}, Lta/a;->p()Ljava/util/Comparator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lja/l;->J7(Ljava/util/Comparator;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final I(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v4

    .line 5
    const v5, 0x7fffffff

    .line 6
    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-wide v1, p1

    .line 10
    move-object v3, p3

    .line 11
    invoke-virtual/range {v0 .. v5}, Lja/l;->L(JLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final I1(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;TK;>;)",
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
    invoke-static {}, Lta/a;->g()Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lja/l;->J1(Lra/o;Ljava/util/concurrent/Callable;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final I2(Lra/r;)Loa/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->f:Lna/a;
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
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->K2(Lra/r;Lra/g;Lra/a;)Loa/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final I5(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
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
    invoke-static {p1, p2, p3}, Lja/l;->o7(JLjava/util/concurrent/TimeUnit;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lja/l;->Q5(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final I6(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "ZI)",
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
        value = "custom"
    .end annotation

    .line 1
    const-wide v1, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move-wide v3, p1

    .line 8
    move-object v5, p3

    .line 9
    move-object v6, p4

    .line 10
    move v7, p5

    .line 11
    move v8, p6

    .line 12
    invoke-virtual/range {v0 .. v8}, Lja/l;->E6(JJLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final I7(I)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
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
    invoke-static {}, Lta/a;->p()Ljava/util/Comparator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1}, Lja/l;->K7(Ljava/util/Comparator;I)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final J(JLjava/util/concurrent/TimeUnit;I)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "I)",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move v5, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/l;->L(JLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final J1(Lra/o;Ljava/util/concurrent/Callable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;TK;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Collection<",
            "-TK;>;>;)",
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
    const-string v0, "keySelector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "collectionSupplier is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/N;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/N;-><init>(Lja/l;Lra/o;Ljava/util/concurrent/Callable;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final J2(Lra/r;Lra/g;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->f:Lna/a;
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
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->K2(Lra/r;Lra/g;Lra/a;)Loa/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final J4(I)Lja/l;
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

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, LEa/e;->b:Lja/J;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p0, v0, v1, p1}, Lja/l;->h4(Lja/J;ZI)Lja/l;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public final J5(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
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
        value = "custom"
    .end annotation

    .line 1
    invoke-static {p1, p2, p3, p4}, Lja/l;->p7(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lja/l;->Q5(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final J6(JLjava/util/concurrent/TimeUnit;Z)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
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
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v6

    .line 9
    move-object v0, p0

    .line 10
    move-wide v1, p1

    .line 11
    move-object v3, p3

    .line 12
    move v5, p4

    .line 13
    invoke-virtual/range {v0 .. v6}, Lja/l;->I6(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final J7(Ljava/util/Comparator;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;)",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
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
    const-string v0, "comparator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lja/l;->w7()Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Lta/a;->o(Ljava/util/Comparator;)Lra/o;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, Lja/K;->q0(Lra/o;)Lja/K;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final K(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    const/4 v7, 0x0

    .line 6
    const v5, 0x7fffffff

    .line 7
    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-wide v1, p1

    .line 11
    move-object v3, p3

    .line 12
    move-object v4, p4

    .line 13
    invoke-virtual/range {v0 .. v7}, Lja/l;->M(JLjava/util/concurrent/TimeUnit;Lja/J;ILjava/util/concurrent/Callable;Z)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final K1()Lja/l;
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lja/l;->M1(Lra/o;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final K2(Lra/r;Lra/g;Lra/a;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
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

    .annotation runtime Lna/b;
        value = .enum Lna/a;->f:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onNext is null"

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
    new-instance v0, LFa/i;

    .line 17
    .line 18
    invoke-direct {v0, p1, p2, p3}, LFa/i;-><init>(Lra/r;Lra/g;Lra/a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public final K4(Lra/c;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/c<",
            "TT;TT;TT;>;)",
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
    const-string v0, "reducer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/X0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/X0;-><init>(Lja/l;Lra/c;)V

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

.method public final K5(I)Lja/l;
    .locals 3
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

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance v0, Lxa/u1;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, Lxa/u1;-><init>(Lja/l;I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "count >= 0 required but it was "

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0
.end method

.method public final K6(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/G1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/G1;-><init>(Lja/l;Lorg/reactivestreams/Publisher;)V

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

.method public final K7(Ljava/util/Comparator;I)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;I)",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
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
    const-string v0, "comparator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, Lja/l;->x7(I)Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p1}, Lta/a;->o(Ljava/util/Comparator;)Lra/o;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p2, p1}, Lja/K;->q0(Lra/o;)Lja/K;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final L(JLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "I)",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    const/4 v7, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    move-object v4, p4

    .line 10
    move v5, p5

    .line 11
    invoke-virtual/range {v0 .. v7}, Lja/l;->M(JLjava/util/concurrent/TimeUnit;Lja/J;ILjava/util/concurrent/Callable;Z)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final L1(Lra/d;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/d<",
            "-TT;-TT;>;)",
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
    const-string v0, "comparer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/O;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, p0, v1, p1}, Lxa/O;-><init>(Lja/l;Lra/o;Lra/d;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final L4(Ljava/lang/Object;Lra/c;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lra/c<",
            "TR;-TT;TR;>;)",
            "Lja/K<",
            "TR;>;"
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
    const-string v0, "seed is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "reducer is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/Y0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/Y0;-><init>(Lorg/reactivestreams/Publisher;Ljava/lang/Object;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final L5(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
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
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    const/4 v5, 0x0

    .line 6
    invoke-static {}, Lja/l;->U()I

    .line 7
    .line 8
    .line 9
    move-result v6

    .line 10
    move-object v0, p0

    .line 11
    move-wide v1, p1

    .line 12
    move-object v3, p3

    .line 13
    invoke-virtual/range {v0 .. v6}, Lja/l;->O5(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final L6(Lra/r;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "stopPredicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/H1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/H1;-><init>(Lja/l;Lra/r;)V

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

.method public final M(JLjava/util/concurrent/TimeUnit;Lja/J;ILjava/util/concurrent/Callable;Z)Lja/l;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "I",
            "Ljava/util/concurrent/Callable<",
            "TU;>;Z)",
            "Lja/l<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-object v7, p3

    .line 4
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    const-string v0, "scheduler is null"

    .line 8
    .line 9
    move-object/from16 v8, p4

    .line 10
    .line 11
    invoke-static {v8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    const-string v0, "bufferSupplier is null"

    .line 15
    .line 16
    move-object/from16 v9, p6

    .line 17
    .line 18
    invoke-static {v9, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "count"

    .line 22
    .line 23
    move/from16 v10, p5

    .line 24
    .line 25
    invoke-static {v10, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 26
    .line 27
    .line 28
    new-instance v0, Lxa/q;

    .line 29
    .line 30
    move-object v1, v0

    .line 31
    move-object v2, p0

    .line 32
    move-wide v3, p1

    .line 33
    move-wide v5, p1

    .line 34
    move/from16 v11, p7

    .line 35
    .line 36
    invoke-direct/range {v1 .. v11}, Lxa/q;-><init>(Lja/l;JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;IZ)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method

.method public final M0(Lra/o;)Lja/l;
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/l;->N0(Lra/o;I)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final M1(Lra/o;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;TK;>;)",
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
    const-string v0, "keySelector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/O;

    .line 7
    .line 8
    invoke-static {}, Lta/b;->d()Lra/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, p0, p1, v1}, Lxa/O;-><init>(Lja/l;Lra/o;Lra/d;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final M4(Ljava/util/concurrent/Callable;Lra/c;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lra/c<",
            "TR;-TT;TR;>;)",
            "Lja/K<",
            "TR;>;"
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
    const-string v0, "seedSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "reducer is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/Z0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/Z0;-><init>(Lorg/reactivestreams/Publisher;Ljava/util/concurrent/Callable;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final M5(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    invoke-static {}, Lja/l;->U()I

    .line 3
    .line 4
    .line 5
    move-result v6

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    move-object v4, p4

    .line 10
    invoke-virtual/range {v0 .. v6}, Lja/l;->O5(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final M6(Lra/r;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/I1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/I1;-><init>(Lja/l;Lra/r;)V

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

.method public final M7(Lja/J;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/R1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/R1;-><init>(Lja/l;Lja/J;)V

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

.method public final N(Lja/l;Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TOpening:",
            "Ljava/lang/Object;",
            "TClosing:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/l<",
            "+TTOpening;>;",
            "Lra/o<",
            "-TTOpening;+",
            "Lorg/reactivestreams/Publisher<",
            "+TTClosing;>;>;)",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->O(Lja/l;Lra/o;Ljava/util/concurrent/Callable;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final N0(Lra/o;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;I)",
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
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    instance-of v0, p0, Lua/m;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    move-object p2, p0

    .line 16
    check-cast p2, Lua/m;

    .line 17
    .line 18
    invoke-interface {p2}, Lua/m;->call()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    invoke-static {p2, p1}, Lxa/k1;->a(Ljava/lang/Object;Lra/o;)Lja/l;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_1
    new-instance v0, Lxa/w;

    .line 35
    .line 36
    sget-object v1, LHa/j;->a:LHa/j;

    .line 37
    .line 38
    invoke-direct {v0, p0, p1, p2, v1}, Lxa/w;-><init>(Lja/l;Lra/o;ILHa/j;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public final N1(Lra/g;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onAfterNext is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/P;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/P;-><init>(Lja/l;Lra/g;)V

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

.method public final N4()Lja/l;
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
    invoke-virtual {p0, v0, v1}, Lja/l;->O4(J)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final N5(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v6

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move v5, p5

    .line 10
    invoke-virtual/range {v0 .. v6}, Lja/l;->O5(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final N6()LPa/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LPa/f<",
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
    new-instance v0, LPa/f;

    .line 2
    .line 3
    invoke-direct {v0}, LPa/f;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final O(Lja/l;Lra/o;Ljava/util/concurrent/Callable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TOpening:",
            "Ljava/lang/Object;",
            "TClosing:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Lja/l<",
            "+TTOpening;>;",
            "Lra/o<",
            "-TTOpening;+",
            "Lorg/reactivestreams/Publisher<",
            "+TTClosing;>;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/l<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "openingIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "closingIndicator is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSupplier is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/n;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/n;-><init>(Lja/l;Lorg/reactivestreams/Publisher;Lra/o;Ljava/util/concurrent/Callable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final O0(Lra/o;)Lja/c;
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
    invoke-virtual {p0, p1, v0}, Lja/l;->P0(Lra/o;I)Lja/c;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final O1(Lra/a;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    move-result-object v0

    .line 5
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lta/a;->c:Lra/a;

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, v2, p1}, Lja/l;->U1(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final O4(J)Lja/l;
    .locals 3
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_1

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance v0, Lxa/b1;

    .line 15
    .line 16
    invoke-direct {v0, p0, p1, p2}, Lxa/b1;-><init>(Lja/l;J)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v2, "times >= 0 required but it was "

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0
.end method

.method public final O5(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "ZI)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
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
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p6, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    shl-int/lit8 v7, p6, 0x1

    .line 17
    .line 18
    new-instance p6, Lxa/v1;

    .line 19
    .line 20
    move-object v1, p6

    .line 21
    move-object v2, p0

    .line 22
    move-wide v3, p1

    .line 23
    move-object v5, p3

    .line 24
    move-object v6, p4

    .line 25
    move v8, p5

    .line 26
    invoke-direct/range {v1 .. v8}, Lxa/v1;-><init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;IZ)V

    .line 27
    .line 28
    .line 29
    invoke-static {p6}, LLa/a;->R(Lja/l;)Lja/l;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final O6(J)LPa/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "LPa/f<",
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
    new-instance v0, LPa/f;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LPa/f;-><init>(J)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final P(Ljava/util/concurrent/Callable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;>;)",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lja/l;->Q(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final P0(Lra/o;I)Lja/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-TT;+",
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
    new-instance v0, Lza/c;

    .line 12
    .line 13
    sget-object v1, LHa/j;->a:LHa/j;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1, v1, p2}, Lza/c;-><init>(Lja/l;Lra/o;LHa/j;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final P1(Lra/a;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/Q;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/Q;-><init>(Lja/l;Lra/a;)V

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

.method public final P4(Lra/e;)Lja/l;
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
    const-string v0, "stop is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/c1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/c1;-><init>(Lja/l;Lra/e;)V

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

.method public final P5(JLjava/util/concurrent/TimeUnit;Z)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lja/l<",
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
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v6

    .line 9
    move-object v0, p0

    .line 10
    move-wide v1, p1

    .line 11
    move-object v3, p3

    .line 12
    move v5, p4

    .line 13
    invoke-virtual/range {v0 .. v6}, Lja/l;->O5(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final P6(JZ)LPa/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZ)",
            "LPa/f<",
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
    new-instance v0, LPa/f;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LPa/f;-><init>(J)V

    .line 4
    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LPa/f;->cancel()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final P7(J)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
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
    move-result v5

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-wide v3, p1

    .line 8
    invoke-virtual/range {v0 .. v5}, Lja/l;->R7(JJI)Lja/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final Q(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/l<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "boundaryIndicatorSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "bufferSupplier is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/o;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/o;-><init>(Lja/l;Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final Q0(Lra/o;)Lja/c;
    .locals 2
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
    const/4 v1, 0x2

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->S0(Lra/o;ZI)Lja/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final Q1(Lra/a;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    move-result-object v0

    .line 5
    sget-object v1, Lta/a;->g:Lra/q;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1, p1}, Lja/l;->W1(Lra/g;Lra/q;Lra/a;)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final Q4(Lra/o;)Lja/l;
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
    const-string v0, "handler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/d1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/d1;-><init>(Lja/l;Lra/o;)V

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

.method public final Q5(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;)",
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
    new-instance v0, Lxa/w1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/w1;-><init>(Lja/l;Lorg/reactivestreams/Publisher;)V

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

.method public final Q6(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/l;->R6(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final Q7(JJ)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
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
    move-result v5

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-wide v3, p3

    .line 8
    invoke-virtual/range {v0 .. v5}, Lja/l;->R7(JJI)Lja/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final R(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;)",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lja/l;->T(Lorg/reactivestreams/Publisher;Ljava/util/concurrent/Callable;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final R0(Lra/o;Z)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;Z)",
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
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->S0(Lra/o;ZI)Lja/c;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final R1(Lra/a;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    move-result-object v0

    .line 5
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lta/a;->c:Lra/a;

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, p1, v2}, Lja/l;->U1(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final R4(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;+",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;)",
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
    const-string v0, "selector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lxa/t0;->d(Lja/l;)Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p1}, Lxa/e1;->W8(Ljava/util/concurrent/Callable;Lra/o;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final R5(Lra/r;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/x1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/x1;-><init>(Lja/l;Lra/r;)V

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

.method public final R6(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    new-instance v0, Lxa/J1;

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
    invoke-direct/range {v1 .. v6}, Lxa/J1;-><init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final R7(JJI)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJI)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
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
    const-string v0, "skip"

    .line 2
    .line 3
    invoke-static {p3, p4, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 4
    .line 5
    .line 6
    const-string v0, "count"

    .line 7
    .line 8
    invoke-static {p1, p2, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/T1;

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    move-object v2, p0

    .line 20
    move-wide v3, p1

    .line 21
    move-wide v5, p3

    .line 22
    move v7, p5

    .line 23
    invoke-direct/range {v1 .. v7}, Lxa/T1;-><init>(Lja/l;JJI)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final S(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;I)",
            "Lja/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "initialCapacity"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Lta/a;->f(I)Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p0, p1, p2}, Lja/l;->T(Lorg/reactivestreams/Publisher;Ljava/util/concurrent/Callable;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final S0(Lra/o;ZI)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;ZI)",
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
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lza/c;

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    sget-object p2, LHa/j;->c:LHa/j;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object p2, LHa/j;->b:LHa/j;

    .line 19
    .line 20
    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lza/c;-><init>(Lja/l;Lra/o;LHa/j;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final S1(Lorg/reactivestreams/Subscriber;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "subscriber is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lxa/t0;->m(Lorg/reactivestreams/Subscriber;)Lra/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Lxa/t0;->l(Lorg/reactivestreams/Subscriber;)Lra/g;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {p1}, Lxa/t0;->k(Lorg/reactivestreams/Subscriber;)Lra/a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v2, Lta/a;->c:Lra/a;

    .line 19
    .line 20
    invoke-virtual {p0, v0, v1, p1, v2}, Lja/l;->U1(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final S4(Lra/o;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;+",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;I)",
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
    const-string v0, "selector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "bufferSize"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p2}, Lxa/t0;->e(Lja/l;I)Ljava/util/concurrent/Callable;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2, p1}, Lxa/e1;->W8(Ljava/util/concurrent/Callable;Lra/o;)Lja/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final S5()Lja/l;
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
    invoke-virtual {p0}, Lja/l;->w7()Lja/K;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lja/K;->p1()Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lta/a;->p()Ljava/util/Comparator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Lta/a;->o(Ljava/util/Comparator;)Lra/o;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lja/l;->E3(Lra/o;)Lja/l;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lja/l;->z2(Lra/o;)Lja/l;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public final S6(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lja/l;->p5(JLjava/util/concurrent/TimeUnit;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final S7(JJLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v6

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v7

    .line 9
    move-object v0, p0

    .line 10
    move-wide v1, p1

    .line 11
    move-wide v3, p3

    .line 12
    move-object v5, p5

    .line 13
    invoke-virtual/range {v0 .. v7}, Lja/l;->U7(JJLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final T(Lorg/reactivestreams/Publisher;Ljava/util/concurrent/Callable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/l<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "boundaryIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "bufferSupplier is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/p;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/p;-><init>(Lja/l;Lorg/reactivestreams/Publisher;Ljava/util/concurrent/Callable;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final T0(Lra/o;)Lja/l;
    .locals 2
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
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->U0(Lra/o;IZ)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final T1(Lra/g;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Lja/A<",
            "TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "consumer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->t(Lra/g;)Lra/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Lta/a;->s(Lra/g;)Lra/g;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {p1}, Lta/a;->r(Lra/g;)Lra/a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v2, Lta/a;->c:Lra/a;

    .line 19
    .line 20
    invoke-virtual {p0, v0, v1, p1, v2}, Lja/l;->U1(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final T4(Lra/o;IJLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;+",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;IJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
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
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move v2, p2

    .line 8
    move-wide v3, p3

    .line 9
    move-object v5, p5

    .line 10
    invoke-virtual/range {v0 .. v6}, Lja/l;->U4(Lra/o;IJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final T5(Ljava/util/Comparator;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;)",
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
    const-string v0, "sortFunction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lja/l;->w7()Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lja/K;->p1()Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p1}, Lta/a;->o(Ljava/util/Comparator;)Lra/o;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v0, p1}, Lja/l;->E3(Lra/o;)Lja/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1, v0}, Lja/l;->z2(Lra/o;)Lja/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final T6(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lja/l;->q5(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final T7(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v7

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-wide v3, p3

    .line 8
    move-object v5, p5

    .line 9
    move-object v6, p6

    .line 10
    invoke-virtual/range {v0 .. v7}, Lja/l;->U7(JJLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final U0(Lra/o;IZ)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;IZ)",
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
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    instance-of v0, p0, Lua/m;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    move-object p2, p0

    .line 16
    check-cast p2, Lua/m;

    .line 17
    .line 18
    invoke-interface {p2}, Lua/m;->call()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    invoke-static {p2, p1}, Lxa/k1;->a(Ljava/lang/Object;Lra/o;)Lja/l;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_1
    new-instance v0, Lxa/w;

    .line 35
    .line 36
    if-eqz p3, :cond_2

    .line 37
    .line 38
    sget-object p3, LHa/j;->c:LHa/j;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    sget-object p3, LHa/j;->b:LHa/j;

    .line 42
    .line 43
    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/w;-><init>(Lja/l;Lra/o;ILHa/j;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public final U1(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/l;
    .locals 7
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
            "Lra/a;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onNext is null"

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
    const-string v0, "onAfterTerminate is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance v0, Lxa/S;

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    move-object v5, p3

    .line 28
    move-object v6, p4

    .line 29
    invoke-direct/range {v1 .. v6}, Lxa/S;-><init>(Lja/l;Lra/g;Lra/g;Lra/a;Lra/a;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final U4(Lra/o;IJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;+",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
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
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "selector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "unit is null"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    const-string v0, "scheduler is null"

    .line 17
    .line 18
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-object v0, p0

    .line 22
    move v1, p2

    .line 23
    move-wide v2, p3

    .line 24
    move-object v4, p5

    .line 25
    move-object v5, p6

    .line 26
    invoke-static/range {v0 .. v5}, Lxa/t0;->f(Lja/l;IJLjava/util/concurrent/TimeUnit;Lja/J;)Ljava/util/concurrent/Callable;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-static {p2, p1}, Lxa/e1;->W8(Ljava/util/concurrent/Callable;Lra/o;)Lja/l;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public final U5(Ljava/lang/Iterable;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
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
    invoke-static {p1}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aput-object p1, v0, v1

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    aput-object p0, v0, p1

    .line 13
    .line 14
    invoke-static {v0}, Lja/l;->A0([Lorg/reactivestreams/Publisher;)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final U6(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    invoke-virtual/range {v0 .. v5}, Lja/l;->W6(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final U7(JJLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/l;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "I)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "bufferSize"

    .line 2
    .line 3
    move/from16 v11, p7

    .line 4
    .line 5
    invoke-static {v11, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 6
    .line 7
    .line 8
    const-string v0, "timespan"

    .line 9
    .line 10
    move-wide v3, p1

    .line 11
    invoke-static {p1, p2, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 12
    .line 13
    .line 14
    const-string v0, "timeskip"

    .line 15
    .line 16
    move-wide/from16 v5, p3

    .line 17
    .line 18
    invoke-static {v5, v6, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 19
    .line 20
    .line 21
    const-string v0, "scheduler is null"

    .line 22
    .line 23
    move-object/from16 v8, p6

    .line 24
    .line 25
    invoke-static {v8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    const-string v0, "unit is null"

    .line 29
    .line 30
    move-object/from16 v7, p5

    .line 31
    .line 32
    invoke-static {v7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    new-instance v0, Lxa/X1;

    .line 36
    .line 37
    const-wide v9, 0x7fffffffffffffffL

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    const/4 v12, 0x0

    .line 43
    move-object v1, v0

    .line 44
    move-object v2, p0

    .line 45
    invoke-direct/range {v1 .. v12}, Lxa/X1;-><init>(Lja/l;JJLjava/util/concurrent/TimeUnit;Lja/J;JIZ)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    return-object v0
.end method

.method public final V()Lja/l;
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
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lja/l;->W(I)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final V0(Lra/o;)Lja/l;
    .locals 2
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->W0(Lra/o;II)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final V1(Lra/g;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    move-result-object v0

    .line 5
    sget-object v1, Lta/a;->c:Lra/a;

    .line 6
    .line 7
    invoke-virtual {p0, v0, p1, v1, v1}, Lja/l;->U1(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final V4(Lra/o;ILja/J;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;+",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;I",
            "Lja/J;",
            ")",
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
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "selector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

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
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p2}, Lxa/t0;->e(Lja/l;I)Ljava/util/concurrent/Callable;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-static {p1, p3}, Lxa/t0;->h(Lra/o;Lja/J;)Lra/o;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p2, p1}, Lxa/e1;->W8(Ljava/util/concurrent/Callable;Lra/o;)Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final V5(Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    const-string v0, "item is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lja/l;->p3(Ljava/lang/Object;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 v0, 0x2

    .line 11
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    aput-object p1, v0, v1

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    aput-object p0, v0, p1

    .line 18
    .line 19
    invoke-static {v0}, Lja/l;->A0([Lorg/reactivestreams/Publisher;)Lja/l;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public final V6(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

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
    invoke-virtual/range {v0 .. v5}, Lja/l;->W6(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final V7(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v4

    .line 5
    const-wide v5, 0x7fffffffffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    const/4 v7, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-wide v1, p1

    .line 13
    move-object v3, p3

    .line 14
    invoke-virtual/range {v0 .. v7}, Lja/l;->a8(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final W(I)Lja/l;
    .locals 1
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

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "initialCapacity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/r;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/r;-><init>(Lja/l;I)V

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

.method public final W0(Lra/o;II)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;II)",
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
    const-string v0, "maxConcurrency"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    const-string v0, "prefetch"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/x;

    .line 17
    .line 18
    sget-object v6, LHa/j;->a:LHa/j;

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    move-object v2, p0

    .line 22
    move-object v3, p1

    .line 23
    move v4, p2

    .line 24
    move v5, p3

    .line 25
    invoke-direct/range {v1 .. v6}, Lxa/x;-><init>(Lja/l;Lra/o;IILHa/j;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public final W1(Lra/g;Lra/q;Lra/a;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Lorg/reactivestreams/Subscription;",
            ">;",
            "Lra/q;",
            "Lra/a;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    const-string v0, "onRequest is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "onCancel is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/T;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/T;-><init>(Lja/l;Lra/g;Lra/q;Lra/a;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final W4(Lra/o;JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;+",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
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
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v5

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move-wide v2, p2

    .line 8
    move-object v4, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/l;->X4(Lra/o;JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final W5(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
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
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {v0}, Lja/l;->A0([Lorg/reactivestreams/Publisher;)Lja/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final W6(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    new-instance v0, Lxa/K1;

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
    invoke-direct/range {v1 .. v7}, Lxa/K1;-><init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final W7(JLjava/util/concurrent/TimeUnit;J)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "J)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v4

    .line 5
    const/4 v7, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    move-wide v5, p4

    .line 10
    invoke-virtual/range {v0 .. v7}, Lja/l;->a8(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final X(Ljava/lang/Class;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;)",
            "Lja/l<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    invoke-virtual {p0, p1}, Lja/l;->E3(Lra/o;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final X0(Lra/o;IIZ)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;IIZ)",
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
    const-string v0, "maxConcurrency"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    const-string v0, "prefetch"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/x;

    .line 17
    .line 18
    if-eqz p4, :cond_0

    .line 19
    .line 20
    sget-object p4, LHa/j;->c:LHa/j;

    .line 21
    .line 22
    :goto_0
    move-object v6, p4

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    sget-object p4, LHa/j;->b:LHa/j;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    move-object v1, v0

    .line 28
    move-object v2, p0

    .line 29
    move-object v3, p1

    .line 30
    move v4, p2

    .line 31
    move v5, p3

    .line 32
    invoke-direct/range {v1 .. v6}, Lxa/x;-><init>(Lja/l;Lra/o;IILHa/j;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public final X1(Lra/g;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    move-result-object v0

    .line 5
    sget-object v1, Lta/a;->c:Lra/a;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0, v1, v1}, Lja/l;->U1(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final X4(Lra/o;JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;+",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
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
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "selector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "unit is null"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "scheduler is null"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p2, p3, p4, p5}, Lxa/t0;->g(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;)Ljava/util/concurrent/Callable;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-static {p2, p1}, Lxa/e1;->W8(Ljava/util/concurrent/Callable;Lra/o;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final varargs X5([Ljava/lang/Object;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TT;)",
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
    invoke-static {p1}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p1, v0, v1

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    aput-object p0, v0, p1

    .line 24
    .line 25
    invoke-static {v0}, Lja/l;->A0([Lorg/reactivestreams/Publisher;)Lja/l;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final X6(JLjava/util/concurrent/TimeUnit;Z)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move v5, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/l;->W6(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final X7(JLjava/util/concurrent/TimeUnit;JZ)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "JZ)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move-wide v5, p4

    .line 9
    move v7, p6

    .line 10
    invoke-virtual/range {v0 .. v7}, Lja/l;->a8(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final Y(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TU;>;",
            "Lra/b<",
            "-TU;-TT;>;)",
            "Lja/K<",
            "TU;>;"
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
    const-string v0, "initialItemSupplier is null"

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
    new-instance v0, Lxa/t;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/t;-><init>(Lja/l;Ljava/util/concurrent/Callable;Lra/b;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final Y0(Lra/o;Z)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;Z)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, p1, v0, v1, p2}, Lja/l;->X0(Lra/o;IIZ)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final Y1(Lra/q;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/q;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    move-result-object v0

    .line 5
    sget-object v1, Lta/a;->c:Lra/a;

    .line 6
    .line 7
    invoke-virtual {p0, v0, p1, v1}, Lja/l;->W1(Lra/g;Lra/q;Lra/a;)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final Y2(Lra/o;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;)",
            "Lja/l<",
            "Lqa/b<",
            "TK;TT;>;>;"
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {}, Lja/l;->U()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    invoke-virtual {p0, p1, v0, v1, v2}, Lja/l;->b3(Lra/o;Lra/o;ZI)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final Y4(Lra/o;Lja/J;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;+",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;",
            "Lja/J;",
            ")",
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
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "selector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lxa/t0;->d(Lja/l;)Ljava/util/concurrent/Callable;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, p2}, Lxa/t0;->h(Lra/o;Lja/J;)Lra/o;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {v0, p1}, Lxa/e1;->W8(Ljava/util/concurrent/Callable;Lra/o;)Lja/l;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public final Y5()Loa/c;
    .locals 4
    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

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
    sget-object v3, Lxa/t0$i;->a:Lxa/t0$i;

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, v2, v3}, Lja/l;->c6(Lra/g;Lra/g;Lra/a;Lra/g;)Loa/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public final Y6(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lja/l;->s1(JLjava/util/concurrent/TimeUnit;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final Y7(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-wide v5, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const/4 v7, 0x0

    .line 7
    move-object v0, p0

    .line 8
    move-wide v1, p1

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    invoke-virtual/range {v0 .. v7}, Lja/l;->a8(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Z(Ljava/lang/Object;Lra/b;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(TU;",
            "Lra/b<",
            "-TU;-TT;>;)",
            "Lja/K<",
            "TU;>;"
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
    const-string v0, "initialItem is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->m(Ljava/lang/Object;)Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, Lja/l;->Y(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final Z0(Lra/o;)Lja/l;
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/l;->a1(Lra/o;I)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final Z1(Lra/g;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Lorg/reactivestreams/Subscription;",
            ">;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Lta/a;->g:Lra/q;

    .line 2
    .line 3
    sget-object v1, Lta/a;->c:Lra/a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->W1(Lra/g;Lra/q;Lra/a;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final Z2(Lra/o;Lra/o;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;)",
            "Lja/l<",
            "Lqa/b<",
            "TK;TV;>;>;"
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
    invoke-static {}, Lja/l;->U()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-virtual {p0, p1, p2, v0, v1}, Lja/l;->b3(Lra/o;Lra/o;ZI)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final Z4()Lqa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lqa/a<",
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
    invoke-static {p0}, Lxa/e1;->V8(Lja/l;)Lqa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final Z5(Lra/g;)Loa/c;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "Loa/c;"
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
    sget-object v0, Lta/a;->f:Lra/g;

    .line 2
    .line 3
    sget-object v1, Lta/a;->c:Lra/a;

    .line 4
    .line 5
    sget-object v2, Lxa/t0$i;->a:Lxa/t0$i;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0, v1, v2}, Lja/l;->c6(Lra/g;Lra/g;Lra/a;Lra/g;)Loa/c;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final Z6(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lja/l;->t1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final Z7(JLjava/util/concurrent/TimeUnit;Lja/J;J)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "J)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const/4 v7, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    move-wide v5, p5

    .line 7
    invoke-virtual/range {v0 .. v7}, Lja/l;->a8(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final a(Lra/r;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/g;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/g;-><init>(Lja/l;Lra/r;)V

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

.method public final a1(Lra/o;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;I)",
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
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/g0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/g0;-><init>(Lja/l;Lra/o;I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final a2(Lra/a;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    move-result-object v0

    .line 5
    invoke-static {p1}, Lta/a;->a(Lra/a;)Lra/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lta/a;->c:Lra/a;

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, p1, v2}, Lja/l;->U1(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final a3(Lra/o;Lra/o;Z)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;Z)",
            "Lja/l<",
            "Lqa/b<",
            "TK;TV;>;>;"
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
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/l;->b3(Lra/o;Lra/o;ZI)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final a4(Lja/i;)Lja/l;
    .locals 1
    .param p1    # Lja/i;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/i;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/G0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/G0;-><init>(Lja/l;Lja/i;)V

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

.method public final a5(I)Lqa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lqa/a<",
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
    const-string v0, "bufferSize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lxa/e1;->R8(Lja/l;I)Lqa/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final a6(Lra/g;Lra/g;)Loa/c;
    .locals 2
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

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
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
    sget-object v1, Lxa/t0$i;->a:Lxa/t0$i;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, v0, v1}, Lja/l;->c6(Lra/g;Lra/g;Lra/a;Lra/g;)Loa/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final a7()Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, v0, v1}, Lja/l;->d7(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final a8(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "JZ)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v8

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move-wide v5, p5

    .line 10
    move/from16 v7, p7

    .line 11
    .line 12
    invoke-virtual/range {v0 .. v8}, Lja/l;->b8(JLjava/util/concurrent/TimeUnit;Lja/J;JZI)Lja/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public final b1(Lra/o;)Lja/l;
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/l;->c1(Lra/o;I)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final b2(J)Lja/s;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    new-instance v0, Lxa/V;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1, p2}, Lxa/V;-><init>(Lja/l;J)V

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

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "index >= 0 required but it was "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0
.end method

.method public final b3(Lra/o;Lra/o;ZI)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;ZI)",
            "Lja/l<",
            "Lqa/b<",
            "TK;TV;>;>;"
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
    const-string v0, "keySelector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "valueSelector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/o0;

    .line 17
    .line 18
    const/4 v7, 0x0

    .line 19
    move-object v1, v0

    .line 20
    move-object v2, p0

    .line 21
    move-object v3, p1

    .line 22
    move-object v4, p2

    .line 23
    move v5, p4

    .line 24
    move v6, p3

    .line 25
    invoke-direct/range {v1 .. v7}, Lxa/o0;-><init>(Lja/l;Lra/o;Lra/o;IZLra/o;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public final b4(Lja/y;)Lja/l;
    .locals 1
    .param p1    # Lja/y;
        .annotation build Lna/f;
        .end annotation
    .end param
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
    new-instance v0, Lxa/H0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/H0;-><init>(Lja/l;Lja/y;)V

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

.method public final b5(IJLjava/util/concurrent/TimeUnit;)Lqa/a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lqa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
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
    move-result-object v5

    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    move-wide v2, p2

    .line 8
    move-object v4, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/l;->c5(IJLjava/util/concurrent/TimeUnit;Lja/J;)Lqa/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final b6(Lra/g;Lra/g;Lra/a;)Loa/c;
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

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Lxa/t0$i;->a:Lxa/t0$i;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/l;->c6(Lra/g;Lra/g;Lra/a;Lra/g;)Loa/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final b7(Lja/J;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/l<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lja/l;->d7(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final b8(JLjava/util/concurrent/TimeUnit;Lja/J;JZI)Lja/l;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "JZI)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "bufferSize"

    .line 2
    .line 3
    move/from16 v11, p8

    .line 4
    .line 5
    invoke-static {v11, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 6
    .line 7
    .line 8
    const-string v0, "scheduler is null"

    .line 9
    .line 10
    move-object/from16 v8, p4

    .line 11
    .line 12
    invoke-static {v8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string v0, "unit is null"

    .line 16
    .line 17
    move-object/from16 v7, p3

    .line 18
    .line 19
    invoke-static {v7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    const-string v0, "count"

    .line 23
    .line 24
    move-wide/from16 v9, p5

    .line 25
    .line 26
    invoke-static {v9, v10, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 27
    .line 28
    .line 29
    new-instance v0, Lxa/X1;

    .line 30
    .line 31
    move-object v1, v0

    .line 32
    move-object v2, p0

    .line 33
    move-wide v3, p1

    .line 34
    move-wide v5, p1

    .line 35
    move/from16 v12, p7

    .line 36
    .line 37
    invoke-direct/range {v1 .. v12}, Lxa/X1;-><init>(Lja/l;JJLjava/util/concurrent/TimeUnit;Lja/J;JIZ)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0
.end method

.method public final c1(Lra/o;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;I)",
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
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lza/d;

    .line 12
    .line 13
    sget-object v1, LHa/j;->a:LHa/j;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1, v1, p2}, Lza/d;-><init>(Lja/l;Lra/o;LHa/j;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final c2(JLjava/lang/Object;)Lja/K;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTT;)",
            "Lja/K<",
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    const-string v0, "defaultItem is null"

    .line 8
    .line 9
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    new-instance v0, Lxa/W;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/W;-><init>(Lja/l;JLjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance p3, Ljava/lang/IndexOutOfBoundsException;

    .line 23
    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v1, "index >= 0 required but it was "

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {p3, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p3
.end method

.method public final c3(Lra/o;Lra/o;ZILra/o;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;ZI",
            "Lra/o<",
            "-",
            "Lra/g<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/lang/Object;",
            ">;>;)",
            "Lja/l<",
            "Lqa/b<",
            "TK;TV;>;>;"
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
    const-string v0, "keySelector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "valueSelector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    const-string v0, "evictingMapFactory is null"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance v0, Lxa/o0;

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    move v5, p4

    .line 28
    move v6, p3

    .line 29
    move-object v7, p5

    .line 30
    invoke-direct/range {v1 .. v7}, Lxa/o0;-><init>(Lja/l;Lra/o;Lra/o;IZLra/o;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

.method public final c4(Lja/Q;)Lja/l;
    .locals 1
    .param p1    # Lja/Q;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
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
    new-instance v0, Lxa/I0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/I0;-><init>(Lja/l;Lja/Q;)V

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

.method public final c5(IJLjava/util/concurrent/TimeUnit;Lja/J;)Lqa/a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lqa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "bufferSize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    const-string v1, "unit is null"

    .line 7
    .line 8
    invoke-static {p4, v1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v1, "scheduler is null"

    .line 12
    .line 13
    invoke-static {p5, v1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-object v0, p0

    .line 20
    move-wide v1, p2

    .line 21
    move-object v3, p4

    .line 22
    move-object v4, p5

    .line 23
    move v5, p1

    .line 24
    invoke-static/range {v0 .. v5}, Lxa/e1;->T8(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;I)Lqa/a;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final c6(Lra/g;Lra/g;Lra/a;Lra/g;)Loa/c;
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
            "Lra/g<",
            "-",
            "Lorg/reactivestreams/Subscription;",
            ">;)",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onNext is null"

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
    const-string v0, "onSubscribe is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance v0, LFa/m;

    .line 22
    .line 23
    invoke-direct {v0, p1, p2, p3, p4}, LFa/m;-><init>(Lra/g;Lra/g;Lra/a;Lra/g;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public final c7(Ljava/util/concurrent/TimeUnit;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lja/l;->d7(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final c8(Ljava/util/concurrent/Callable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;>;)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    invoke-virtual {p0, p1, v0}, Lja/l;->d8(Ljava/util/concurrent/Callable;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final d(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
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
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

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
    invoke-static {v0}, Lja/l;->c([Lorg/reactivestreams/Publisher;)Lja/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final d1(Lra/o;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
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
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->f1(Lra/o;ZI)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final d2(J)Lja/K;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lja/K<",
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    new-instance v0, Lxa/W;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p0, p1, p2, v1}, Lxa/W;-><init>(Lja/l;JLjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "index >= 0 required but it was "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public final d3(Lra/o;Z)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;Z)",
            "Lja/l<",
            "Lqa/b<",
            "TK;TT;>;>;"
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
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, p1, v0, p2, v1}, Lja/l;->b3(Lra/o;Lra/o;ZI)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final d4(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p0, p1}, Lja/l;->L3(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final d5(ILja/J;)Lqa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lja/J;",
            ")",
            "Lqa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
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
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lja/l;->a5(I)Lqa/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1, p2}, Lxa/e1;->X8(Lqa/a;Lja/J;)Lqa/a;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final d6(Lja/q;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/q<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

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
    invoke-static {p0, p1}, LLa/a;->h0(Lja/l;Lorg/reactivestreams/Subscriber;)Lorg/reactivestreams/Subscriber;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "Plugin returned null Subscriber"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lja/l;->e6(Lorg/reactivestreams/Subscriber;)V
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
    goto :goto_0

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :goto_0
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Ljava/lang/NullPointerException;

    .line 30
    .line 31
    const-string v1, "Actually not, but can\'t throw other exceptions due to RS"

    .line 32
    .line 33
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 37
    .line 38
    .line 39
    throw v0

    .line 40
    :goto_1
    throw p1
.end method

.method public final d7(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "unit is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/L1;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/L1;-><init>(Lja/l;Ljava/util/concurrent/TimeUnit;Lja/J;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final d8(Ljava/util/concurrent/Callable;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;>;I)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "boundaryIndicatorSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "bufferSize"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/W1;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/W1;-><init>(Lja/l;Ljava/util/concurrent/Callable;I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final e(Lra/r;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/j;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/j;-><init>(Lja/l;Lra/r;)V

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

.method public final e1(Lra/o;Z)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;Z)",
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->f1(Lra/o;ZI)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final e3(Lorg/reactivestreams/Publisher;Lra/o;Lra/o;Lra/c;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TRight:",
            "Ljava/lang/Object;",
            "T",
            "LeftEnd:Ljava/lang/Object;",
            "TRightEnd:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TTRight;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TT",
            "LeftEnd;",
            ">;>;",
            "Lra/o<",
            "-TTRight;+",
            "Lorg/reactivestreams/Publisher<",
            "TTRightEnd;>;>;",
            "Lra/c<",
            "-TT;-",
            "Lja/l<",
            "TTRight;>;+TR;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    const-string v0, "leftEnd is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "rightEnd is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "resultSelector is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance v0, Lxa/p0;

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    move-object v5, p3

    .line 28
    move-object v6, p4

    .line 29
    invoke-direct/range {v1 .. v6}, Lxa/p0;-><init>(Lja/l;Lorg/reactivestreams/Publisher;Lra/o;Lra/o;Lra/c;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final e5(JLjava/util/concurrent/TimeUnit;)Lqa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lqa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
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
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/l;->f5(JLjava/util/concurrent/TimeUnit;Lja/J;)Lqa/a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract e6(Lorg/reactivestreams/Subscriber;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation
.end method

.method public final e7(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    const/4 v4, 0x0

    .line 2
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 3
    .line 4
    .line 5
    move-result-object v5

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/l;->m7(JLjava/util/concurrent/TimeUnit;Lorg/reactivestreams/Publisher;Lja/J;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final e8(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    invoke-virtual {p0, p1, v0}, Lja/l;->f8(Lorg/reactivestreams/Publisher;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final f(Lja/m;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lja/m;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/m<",
            "TT;+TR;>;)TR;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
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
    check-cast p1, Lja/m;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/m;->a(Lja/l;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final f1(Lra/o;ZI)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;ZI)",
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
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lza/d;

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    sget-object p2, LHa/j;->c:LHa/j;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object p2, LHa/j;->b:LHa/j;

    .line 19
    .line 20
    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lza/d;-><init>(Lja/l;Lra/o;LHa/j;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final f3()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lxa/q0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/q0;-><init>(Lja/l;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final f4(Lja/J;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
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
        value = "custom"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {}, Lja/l;->U()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->h4(Lja/J;ZI)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final f5(JLjava/util/concurrent/TimeUnit;Lja/J;)Lqa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lqa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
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
    invoke-static {p0, p1, p2, p3, p4}, Lxa/e1;->S8(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;)Lqa/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final f6(Lja/J;)Lja/l;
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
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    instance-of v0, p0, Lxa/F;

    .line 7
    .line 8
    xor-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    invoke-virtual {p0, p1, v0}, Lja/l;->g6(Lja/J;Z)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final f7(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v5, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lja/l;->m7(JLjava/util/concurrent/TimeUnit;Lorg/reactivestreams/Publisher;Lja/J;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final f8(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;I)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "boundaryIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "bufferSize"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/U1;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/U1;-><init>(Lja/l;Lorg/reactivestreams/Publisher;I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final g1(Lra/o;)Lja/l;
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/l;->h1(Lra/o;I)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final g3()Lja/c;
    .locals 1
    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lxa/s0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/s0;-><init>(Lja/l;)V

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

.method public final g4(Lja/J;Z)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            "Z)",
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
        value = "custom"
    .end annotation

    .line 1
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->h4(Lja/J;ZI)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final g5(Lja/J;)Lqa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lqa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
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
    invoke-virtual {p0}, Lja/l;->Z4()Lqa/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p1}, Lxa/e1;->X8(Lqa/a;Lja/J;)Lqa/a;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final g6(Lja/J;Z)Lja/l;
    .locals 1
    .param p1    # Lja/J;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            "Z)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/y1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1, p2}, Lxa/y1;-><init>(Lja/l;Lja/J;Z)V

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

.method public final g7(JLjava/util/concurrent/TimeUnit;Lja/J;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Lorg/reactivestreams/Publisher<",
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
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    move-object v4, p5

    .line 10
    move-object v5, p4

    .line 11
    invoke-virtual/range {v0 .. v5}, Lja/l;->m7(JLjava/util/concurrent/TimeUnit;Lorg/reactivestreams/Publisher;Lja/J;)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final g8(Lorg/reactivestreams/Publisher;Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;",
            "Lra/o<",
            "-TU;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->h8(Lorg/reactivestreams/Publisher;Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final h()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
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
    new-instance v0, LFa/d;

    .line 2
    .line 3
    invoke-direct {v0}, LFa/d;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, LFa/c;->a()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public final h1(Lra/o;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;I)",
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
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lza/e;

    .line 12
    .line 13
    sget-object v1, LHa/j;->a:LHa/j;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1, v1, p2}, Lza/e;-><init>(Lja/l;Lra/o;LHa/j;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final h2(Lra/r;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/Z;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/Z;-><init>(Lja/l;Lra/r;)V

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

.method public final h4(Lja/J;ZI)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            "ZI)",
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
    const-string v0, "bufferSize"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/K0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/K0;-><init>(Lja/l;Lja/J;ZI)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final h5()Lja/l;
    .locals 3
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
    invoke-static {}, Lta/a;->c()Lra/r;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {p0, v0, v1, v2}, Lja/l;->j5(JLra/r;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public final h6(Lorg/reactivestreams/Subscriber;)Lorg/reactivestreams/Subscriber;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;>(TE;)TE;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lja/l;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 2
    .line 3
    .line 4
    return-object p1
.end method

.method public final h7(JLjava/util/concurrent/TimeUnit;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lorg/reactivestreams/Publisher<",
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
    move-result-object v6

    .line 10
    move-object v1, p0

    .line 11
    move-wide v2, p1

    .line 12
    move-object v4, p3

    .line 13
    move-object v5, p4

    .line 14
    invoke-virtual/range {v1 .. v6}, Lja/l;->m7(JLjava/util/concurrent/TimeUnit;Lorg/reactivestreams/Publisher;Lja/J;)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final h8(Lorg/reactivestreams/Publisher;Lra/o;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;",
            "Lra/o<",
            "-TU;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;I)",
            "Lja/l<",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "openingIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "closingIndicator is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, Lxa/V1;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/V1;-><init>(Lja/l;Lorg/reactivestreams/Publisher;Lra/o;I)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final i(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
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
    new-instance v0, LFa/d;

    .line 2
    .line 3
    invoke-direct {v0}, LFa/d;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, LFa/c;->a()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    move-object p1, v0

    .line 16
    :cond_0
    return-object p1
.end method

.method public final i1(Lra/o;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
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
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->k1(Lra/o;ZI)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final i2(Ljava/lang/Object;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1}, Lja/l;->c2(JLjava/lang/Object;)Lja/K;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final i4(Ljava/lang/Class;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;)",
            "Lja/l<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    invoke-virtual {p0, v0}, Lja/l;->h2(Lra/r;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lja/l;->X(Ljava/lang/Class;)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final i5(J)Lja/l;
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
    invoke-static {}, Lta/a;->c()Lra/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->j5(JLra/r;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final i6(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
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
    new-instance v0, Lxa/z1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/z1;-><init>(Lja/l;Lorg/reactivestreams/Publisher;)V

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

.method public final i7(Lorg/reactivestreams/Publisher;Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "firstTimeoutIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->n7(Lorg/reactivestreams/Publisher;Lra/o;Lorg/reactivestreams/Publisher;)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final i8(Ljava/lang/Iterable;Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "*>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "others is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "combiner is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/Z1;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/Z1;-><init>(Lja/l;Ljava/lang/Iterable;Lra/o;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final j(Lra/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/l;->k()Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {p1, v1}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    check-cast v0, Loa/c;

    .line 28
    .line 29
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, LHa/k;->e(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    throw p1

    .line 37
    :cond_0
    return-void
.end method

.method public final j1(Lra/o;Z)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;Z)",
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->k1(Lra/o;ZI)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final j2()Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lja/l;->b2(J)Lja/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final j4()Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-virtual {p0, v0, v1, v2}, Lja/l;->n4(IZZ)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final j5(JLra/r;)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    const-string v0, "predicate is null"

    .line 8
    .line 9
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    new-instance v0, Lxa/g1;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/g1;-><init>(Lja/l;JLra/r;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v1, "times >= 0 required but it was "

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p3
.end method

.method public final j6(Lra/o;)Lja/l;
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lja/l;->k6(Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final j7(Lorg/reactivestreams/Publisher;Lra/o;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;",
            "Lorg/reactivestreams/Publisher<",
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
    const-string v0, "firstTimeoutSelector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "other is null"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p3}, Lja/l;->n7(Lorg/reactivestreams/Publisher;Lra/o;Lorg/reactivestreams/Publisher;)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final j8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/j;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "TT3;>;",
            "Lorg/reactivestreams/Publisher<",
            "TT4;>;",
            "Lra/j<",
            "-TT;-TT1;-TT2;-TT3;-TT4;TR;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    invoke-static {p5}, Lta/a;->A(Lra/j;)Lra/o;

    .line 22
    .line 23
    .line 24
    move-result-object p5

    .line 25
    const/4 v0, 0x4

    .line 26
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    aput-object p1, v0, v1

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    aput-object p2, v0, p1

    .line 33
    .line 34
    const/4 p1, 0x2

    .line 35
    aput-object p3, v0, p1

    .line 36
    .line 37
    const/4 p1, 0x3

    .line 38
    aput-object p4, v0, p1

    .line 39
    .line 40
    invoke-virtual {p0, v0, p5}, Lja/l;->n8([Lorg/reactivestreams/Publisher;Lra/o;)Lja/l;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method

.method public final k()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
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
    invoke-virtual {p0, v0}, Lja/l;->l(I)Ljava/lang/Iterable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final k1(Lra/o;ZI)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;ZI)",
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
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lza/e;

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    sget-object p2, LHa/j;->c:LHa/j;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object p2, LHa/j;->b:LHa/j;

    .line 19
    .line 20
    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lza/e;-><init>(Lja/l;Lra/o;LHa/j;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final k2()Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lja/l;->d2(J)Lja/K;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final k4(I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lja/l;->n4(IZZ)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final k5(Lra/d;)Lja/l;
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/f1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/f1;-><init>(Lja/l;Lra/d;)V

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

.method public final k6(Lra/o;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;I)",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->l6(Lra/o;IZ)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final k7(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, v0}, Lja/l;->n7(Lorg/reactivestreams/Publisher;Lra/o;Lorg/reactivestreams/Publisher;)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final k8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/i;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "TT2;>;",
            "Lorg/reactivestreams/Publisher<",
            "TT3;>;",
            "Lra/i<",
            "-TT;-TT1;-TT2;-TT3;TR;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-static {p4}, Lta/a;->z(Lra/i;)Lra/o;

    .line 17
    .line 18
    .line 19
    move-result-object p4

    .line 20
    const/4 v0, 0x3

    .line 21
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    aput-object p1, v0, v1

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    aput-object p2, v0, p1

    .line 28
    .line 29
    const/4 p1, 0x2

    .line 30
    aput-object p3, v0, p1

    .line 31
    .line 32
    invoke-virtual {p0, v0, p4}, Lja/l;->n8([Lorg/reactivestreams/Publisher;Lra/o;)Lja/l;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final l(I)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/lang/Iterable<",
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
    const-string v0, "bufferSize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/b;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/b;-><init>(Lja/l;I)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final l1(Lja/i;)Lja/l;
    .locals 1
    .param p1    # Lja/i;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/i;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    new-instance v0, Lxa/A;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/A;-><init>(Lja/l;Lja/i;)V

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

.method public final l2(Lra/o;)Lja/l;
    .locals 3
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {p0, p1, v2, v0, v1}, Lja/l;->w2(Lra/o;ZII)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final l4(ILra/a;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lra/a;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0, p2}, Lja/l;->o4(IZZLra/a;)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final l5(Lra/r;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    invoke-virtual {p0, v0, v1, p1}, Lja/l;->j5(JLra/r;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public l6(Lra/o;IZ)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;IZ)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "bufferSize"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    instance-of v0, p0, Lua/m;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    move-object p2, p0

    .line 16
    check-cast p2, Lua/m;

    .line 17
    .line 18
    invoke-interface {p2}, Lua/m;->call()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    invoke-static {p2, p1}, Lxa/k1;->a(Ljava/lang/Object;Lra/o;)Lja/l;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_1
    new-instance v0, Lxa/A1;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/A1;-><init>(Lja/l;Lra/o;IZ)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public final l7(Lra/o;Lja/l;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;",
            "Lja/l<",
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
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0, p1, p2}, Lja/l;->n7(Lorg/reactivestreams/Publisher;Lra/o;Lorg/reactivestreams/Publisher;)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final l8(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/h;)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "TT1;>;",
            "Lorg/reactivestreams/Publisher<",
            "TT2;>;",
            "Lra/h<",
            "-TT;-TT1;-TT2;TR;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-static {p3}, Lta/a;->y(Lra/h;)Lra/o;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    const/4 v0, 0x2

    .line 16
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aput-object p1, v0, v1

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    aput-object p2, v0, p1

    .line 23
    .line 24
    invoke-virtual {p0, v0, p3}, Lja/l;->n8([Lorg/reactivestreams/Publisher;Lra/o;)Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final m()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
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
    new-instance v0, LFa/e;

    .line 2
    .line 3
    invoke-direct {v0}, LFa/e;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, LFa/c;->a()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public final m1(Lja/y;)Lja/l;
    .locals 1
    .param p1    # Lja/y;
        .annotation build Lna/f;
        .end annotation
    .end param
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
    new-instance v0, Lxa/B;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/B;-><init>(Lja/l;Lja/y;)V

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

.method public final m2(Lra/o;I)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;I)",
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
    const/4 v0, 0x0

    .line 2
    invoke-static {}, Lja/l;->U()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-virtual {p0, p1, v0, p2, v1}, Lja/l;->w2(Lra/o;ZII)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final m4(IZ)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->n4(IZZ)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final m5(Lra/e;)Lja/l;
    .locals 2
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
    invoke-virtual {p0, v0, v1, p1}, Lja/l;->j5(JLra/r;)Lja/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final m6(Lra/o;)Lja/c;
    .locals 2
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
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

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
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
    new-instance v0, Lza/f;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/f;-><init>(Lja/l;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final m7(JLjava/util/concurrent/TimeUnit;Lorg/reactivestreams/Publisher;Lja/J;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "timeUnit is null"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/N1;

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
    move-object v6, p5

    .line 18
    move-object v7, p4

    .line 19
    invoke-direct/range {v1 .. v7}, Lxa/N1;-><init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;Lorg/reactivestreams/Publisher;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final m8(Lorg/reactivestreams/Publisher;Lra/c;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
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
    const-string v0, "combiner is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/Y1;

    .line 12
    .line 13
    invoke-direct {v0, p0, p2, p1}, Lxa/Y1;-><init>(Lja/l;Lra/c;Lorg/reactivestreams/Publisher;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final n(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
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
    new-instance v0, LFa/e;

    .line 2
    .line 3
    invoke-direct {v0}, LFa/e;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, LFa/c;->a()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    move-object p1, v0

    .line 16
    :cond_0
    return-object p1
.end method

.method public final n1(Lja/Q;)Lja/l;
    .locals 1
    .param p1    # Lja/Q;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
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
    new-instance v0, Lxa/C;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/C;-><init>(Lja/l;Lja/Q;)V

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

.method public final n2(Lra/o;Lra/c;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v4

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v5

    .line 9
    const/4 v3, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p2

    .line 13
    invoke-virtual/range {v0 .. v5}, Lja/l;->r2(Lra/o;Lra/c;ZII)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final n3()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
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
    invoke-static {}, Lta/a;->b()Lra/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lja/l;->a(Lra/r;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final n4(IZZ)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZZ)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "bufferSize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/L0;

    .line 7
    .line 8
    sget-object v6, Lta/a;->c:Lra/a;

    .line 9
    .line 10
    move-object v1, v0

    .line 11
    move-object v2, p0

    .line 12
    move v3, p1

    .line 13
    move v4, p3

    .line 14
    move v5, p2

    .line 15
    invoke-direct/range {v1 .. v6}, Lxa/L0;-><init>(Lja/l;IZZLra/a;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final n5(Lra/o;)Lja/l;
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
    const-string v0, "handler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/h1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/h1;-><init>(Lja/l;Lra/o;)V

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

.method public final n6(Lra/o;)Lja/c;
    .locals 2
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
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

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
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
    new-instance v0, Lza/f;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/f;-><init>(Lja/l;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final n7(Lorg/reactivestreams/Publisher;Lra/o;Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "itemTimeoutIndicator is null"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/M1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/M1;-><init>(Lja/l;Lorg/reactivestreams/Publisher;Lra/o;Lorg/reactivestreams/Publisher;)V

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

.method public final n8([Lorg/reactivestreams/Publisher;Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">([",
            "Lorg/reactivestreams/Publisher<",
            "*>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "others is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "combiner is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/Z1;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/Z1;-><init>(Lja/l;[Lorg/reactivestreams/Publisher;Lra/o;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final o()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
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
    new-instance v0, Lxa/c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/c;-><init>(Lorg/reactivestreams/Publisher;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final o1(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-static {p0, p1}, Lja/l;->x0(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final o2(Lra/o;Lra/c;I)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;I)",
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
    const/4 v3, 0x0

    .line 2
    invoke-static {}, Lja/l;->U()I

    .line 3
    .line 4
    .line 5
    move-result v5

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move v4, p3

    .line 10
    invoke-virtual/range {v0 .. v5}, Lja/l;->r2(Lra/o;Lra/c;ZII)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final o3(Lorg/reactivestreams/Publisher;Lra/o;Lra/o;Lra/c;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TRight:",
            "Ljava/lang/Object;",
            "T",
            "LeftEnd:Ljava/lang/Object;",
            "TRightEnd:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TTRight;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TT",
            "LeftEnd;",
            ">;>;",
            "Lra/o<",
            "-TTRight;+",
            "Lorg/reactivestreams/Publisher<",
            "TTRightEnd;>;>;",
            "Lra/c<",
            "-TT;-TTRight;+TR;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    const-string v0, "leftEnd is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "rightEnd is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "resultSelector is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance v0, Lxa/w0;

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    move-object v5, p3

    .line 28
    move-object v6, p4

    .line 29
    invoke-direct/range {v1 .. v6}, Lxa/w0;-><init>(Lja/l;Lorg/reactivestreams/Publisher;Lra/o;Lra/o;Lra/c;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final o4(IZZLra/a;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZZ",
            "Lra/a;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onOverflow is null"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "capacity"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/L0;

    .line 12
    .line 13
    move-object v1, v0

    .line 14
    move-object v2, p0

    .line 15
    move v3, p1

    .line 16
    move v4, p3

    .line 17
    move v5, p2

    .line 18
    move-object v6, p4

    .line 19
    invoke-direct/range {v1 .. v6}, Lxa/L0;-><init>(Lja/l;IZZLra/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final o5(Lorg/reactivestreams/Subscriber;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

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
    instance-of v0, p1, LPa/d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, LPa/d;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lja/l;->d6(Lja/q;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, LPa/d;

    .line 17
    .line 18
    invoke-direct {v0, p1}, LPa/d;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public final o6(Lra/o;)Lja/l;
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
        value = .enum Lna/a;->c:Lna/a;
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
    invoke-virtual {p0, p1, v0}, Lja/l;->p6(Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final p(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/Iterable<",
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
    new-instance v0, Lxa/d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lxa/d;-><init>(Lja/l;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final p1(Ljava/lang/Object;)Lja/K;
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

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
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
    invoke-static {p1}, Lta/a;->i(Ljava/lang/Object;)Lra/r;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/l;->e(Lra/r;)Lja/K;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final p2(Lra/o;Lra/c;Z)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;Z)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v4

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v5

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    move v3, p3

    .line 13
    invoke-virtual/range {v0 .. v5}, Lja/l;->r2(Lra/o;Lra/c;ZII)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final p4(JLra/a;Lja/a;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lra/a;",
            "Lja/a;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "strategy is null"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "capacity"

    .line 7
    .line 8
    invoke-static {p1, p2, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/M0;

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
    invoke-direct/range {v1 .. v6}, Lxa/M0;-><init>(Lja/l;JLra/a;Lja/a;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final p5(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/l;->q5(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final p6(Lra/o;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;I)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lja/l;->l6(Lra/o;IZ)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final q()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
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
    new-instance v0, Lxa/e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/e;-><init>(Lorg/reactivestreams/Publisher;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final q1()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "Ljava/lang/Long;",
            ">;"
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
    new-instance v0, Lxa/E;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/E;-><init>(Lja/l;)V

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

.method public final q2(Lra/o;Lra/c;ZI)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;ZI)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v5

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move-object v2, p2

    .line 8
    move v3, p3

    .line 9
    move v4, p4

    .line 10
    invoke-virtual/range {v0 .. v5}, Lja/l;->r2(Lra/o;Lra/c;ZII)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final q4(Z)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lja/l<",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p0, v0, p1, v1}, Lja/l;->n4(IZZ)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final q5(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    new-instance v0, Lxa/j1;

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    move-object v1, v0

    .line 15
    move-object v2, p0

    .line 16
    move-wide v3, p1

    .line 17
    move-object v5, p3

    .line 18
    move-object v6, p4

    .line 19
    invoke-direct/range {v1 .. v7}, Lxa/j1;-><init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final q6(Lra/o;)Lja/l;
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
            "Lja/y<",
            "+TR;>;>;)",
            "Lja/l<",
            "TR;>;"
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
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lza/g;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/g;-><init>(Lja/l;Lra/o;Z)V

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

.method public final q7()Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, v0, v1}, Lja/l;->t7(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final r()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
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
    invoke-virtual {p0}, Lja/l;->G5()Lja/K;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lja/K;->i()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final r2(Lra/o;Lra/c;ZII)Lja/l;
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
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;ZII)",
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
    const-string v0, "combiner is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "maxConcurrency"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    const-string v0, "bufferSize"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p2}, Lxa/t0;->b(Lra/o;Lra/c;)Lra/o;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1, p3, p4, p5}, Lja/l;->w2(Lra/o;ZII)Lja/l;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final r4()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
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
    new-instance v0, Lxa/N0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/N0;-><init>(Lja/l;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final r5(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    new-instance v0, Lxa/j1;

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
    invoke-direct/range {v1 .. v7}, Lxa/j1;-><init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final r6(Lra/o;)Lja/l;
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
            "Lja/y<",
            "+TR;>;>;)",
            "Lja/l<",
            "TR;>;"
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
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lza/g;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/g;-><init>(Lja/l;Lra/o;Z)V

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

.method public final r7(Lja/J;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/l<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lja/l;->t7(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final s(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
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
    invoke-virtual {p0, p1}, Lja/l;->E5(Ljava/lang/Object;)Lja/K;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lja/K;->i()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final s1(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/l;->t1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final s2(Lra/o;Lra/o;Ljava/util/concurrent/Callable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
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
    const-string v0, "onNextMapper is null"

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
    new-instance v0, Lxa/D0;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/D0;-><init>(Lja/l;Lra/o;Lra/o;Ljava/util/concurrent/Callable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lja/l;->J3(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final s4(Lra/g;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "Lja/l<",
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
    const-string v0, "onDrop is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/N0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/N0;-><init>(Lja/l;Lra/g;)V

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

.method public final s5(JLjava/util/concurrent/TimeUnit;Z)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move v5, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/l;->r5(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final s6(Lra/o;)Lja/l;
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
            "Lja/Q<",
            "+TR;>;>;)",
            "Lja/l<",
            "TR;>;"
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
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lza/h;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/h;-><init>(Lja/l;Lra/o;Z)V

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

.method public final s7(Ljava/util/concurrent/TimeUnit;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lja/l;->t7(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final subscribe(Lorg/reactivestreams/Subscriber;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    instance-of v0, p1, Lja/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lja/q;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lja/l;->d6(Lja/q;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-string v0, "s is null"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance v0, LFa/u;

    .line 17
    .line 18
    invoke-direct {v0, p1}, LFa/u;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lja/l;->d6(Lja/q;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public final t()V
    .locals 0
    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, Lxa/l;->a(Lorg/reactivestreams/Publisher;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final t0(Lja/r;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/r<",
            "-TT;+TR;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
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
    check-cast p1, Lja/r;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/r;->a(Lja/l;)Lorg/reactivestreams/Publisher;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final t1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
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
    new-instance v0, Lxa/H;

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
    invoke-direct/range {v1 .. v6}, Lxa/H;-><init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final t2(Lra/o;Lra/o;Ljava/util/concurrent/Callable;I)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;",
            "Lra/o<",
            "Ljava/lang/Throwable;",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;I)",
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
    const-string v0, "onNextMapper is null"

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
    new-instance v0, Lxa/D0;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/D0;-><init>(Lja/l;Lra/o;Lra/o;Ljava/util/concurrent/Callable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, p4}, Lja/l;->K3(Lorg/reactivestreams/Publisher;I)Lja/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final t4()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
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
    new-instance v0, Lxa/P0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/P0;-><init>(Lja/l;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final t5(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sampler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/i1;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lxa/i1;-><init>(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Z)V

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

.method public final t6(Lra/o;)Lja/l;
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
            "Lja/Q<",
            "+TR;>;>;)",
            "Lja/l<",
            "TR;>;"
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
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lza/h;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/h;-><init>(Lja/l;Lra/o;Z)V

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

.method public final t7(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/l<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "unit is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-static {p1, p2}, Lta/a;->w(Ljava/util/concurrent/TimeUnit;Lja/J;)Lra/o;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Lja/l;->E3(Lra/o;)Lja/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final u(Lorg/reactivestreams/Subscriber;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lxa/l;->b(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Subscriber;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final u1(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "debounceIndicator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/G;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/G;-><init>(Lja/l;Lra/o;)V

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

.method public final u2(Lra/o;Z)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;Z)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lja/l;->U()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, p1, p2, v0, v1}, Lja/l;->w2(Lra/o;ZII)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final u4(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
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
    invoke-virtual {p0, p1}, Lja/l;->v4(Lra/o;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final u5(Lorg/reactivestreams/Publisher;Z)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;Z)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->e:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sampler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/i1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1, p2}, Lxa/i1;-><init>(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Z)V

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

.method public final u7(Lra/o;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "TT;>;TR;>;)TR;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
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

.method public final v(Lra/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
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
    invoke-static {p0, p1, v0, v1}, Lxa/l;->c(Lorg/reactivestreams/Publisher;Lra/g;Lra/g;Lra/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final v1(Ljava/lang/Object;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    const-string v0, "item is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lja/l;->p3(Ljava/lang/Object;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/l;->i6(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final v2(Lra/o;ZI)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;ZI)",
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/l;->w2(Lra/o;ZII)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final v4(Lra/o;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lorg/reactivestreams/Publisher<",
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
    const-string v0, "resumeFunction is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/Q0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lxa/Q0;-><init>(Lja/l;Lra/o;Z)V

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

.method public final v5(Ljava/lang/Object;Lra/c;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lra/c<",
            "TR;-TT;TR;>;)",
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
    const-string v0, "seed is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->m(Ljava/lang/Object;)Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, Lja/l;->x5(Ljava/util/concurrent/Callable;Lra/c;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final v7()Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/Future<",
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
    new-instance v0, LFa/j;

    .line 2
    .line 3
    invoke-direct {v0}, LFa/j;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/l;->h6(Lorg/reactivestreams/Subscriber;)Lorg/reactivestreams/Subscriber;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/util/concurrent/Future;

    .line 11
    .line 12
    return-object v0
.end method

.method public final w(Lra/g;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;I)V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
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
    invoke-static {p0, p1, v0, v1, p2}, Lxa/l;->d(Lorg/reactivestreams/Publisher;Lra/g;Lra/g;Lra/a;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final w2(Lra/o;ZII)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;ZII)",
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
    const-string v0, "maxConcurrency"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    instance-of v0, p0, Lua/m;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    move-object p2, p0

    .line 21
    check-cast p2, Lua/m;

    .line 22
    .line 23
    invoke-interface {p2}, Lua/m;->call()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-nez p2, :cond_0

    .line 28
    .line 29
    invoke-static {}, Lja/l;->e2()Lja/l;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_0
    invoke-static {p2, p1}, Lxa/k1;->a(Ljava/lang/Object;Lra/o;)Lja/l;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :cond_1
    new-instance v6, Lxa/a0;

    .line 40
    .line 41
    move-object v0, v6

    .line 42
    move-object v1, p0

    .line 43
    move-object v2, p1

    .line 44
    move v3, p2

    .line 45
    move v4, p3

    .line 46
    move v5, p4

    .line 47
    invoke-direct/range {v0 .. v5}, Lxa/a0;-><init>(Lja/l;Lra/o;ZII)V

    .line 48
    .line 49
    .line 50
    invoke-static {v6}, LLa/a;->R(Lja/l;)Lja/l;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    return-object p1
.end method

.method public final w4(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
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
    const-string v0, "valueSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/R0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/R0;-><init>(Lja/l;Lra/o;)V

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

.method public final w5(Lra/c;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/c<",
            "TT;TT;TT;>;)",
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
    const-string v0, "accumulator is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/l1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/l1;-><init>(Lja/l;Lra/c;)V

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

.method public final w7()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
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
    new-instance v0, Lxa/Q1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/Q1;-><init>(Lja/l;)V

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

.method public final x(Lra/g;Lra/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Lta/a;->c:Lra/a;

    .line 2
    .line 3
    invoke-static {p0, p1, p2, v0}, Lxa/l;->c(Lorg/reactivestreams/Publisher;Lra/g;Lra/g;Lra/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final x1(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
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
    invoke-virtual/range {v0 .. v5}, Lja/l;->z1(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final x2(Lra/o;)Lja/c;
    .locals 2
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

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7fffffff

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lja/l;->y2(Lra/o;ZI)Lja/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final x4(Ljava/lang/Object;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    invoke-virtual {p0, p1}, Lja/l;->w4(Lra/o;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final x5(Ljava/util/concurrent/Callable;Lra/c;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lra/c<",
            "TR;-TT;TR;>;)",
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
    const-string v0, "seedSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "accumulator is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/m1;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lxa/m1;-><init>(Lja/l;Ljava/util/concurrent/Callable;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final x7(I)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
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
    const-string v0, "capacityHint"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/Q1;

    .line 7
    .line 8
    invoke-static {p1}, Lta/a;->f(I)Ljava/util/concurrent/Callable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {v0, p0, p1}, Lxa/Q1;-><init>(Lja/l;Ljava/util/concurrent/Callable;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final y(Lra/g;Lra/g;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;I)V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Lta/a;->c:Lra/a;

    .line 2
    .line 3
    invoke-static {p0, p1, p2, v0, p3}, Lxa/l;->d(Lorg/reactivestreams/Publisher;Lra/g;Lra/g;Lra/a;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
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
    invoke-virtual/range {v0 .. v5}, Lja/l;->z1(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final y2(Lra/o;ZI)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;ZI)",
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
    new-instance v0, Lxa/c0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lxa/c0;-><init>(Lja/l;Lra/o;ZI)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final y4(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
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
    const-string v0, "next is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/Q0;

    .line 7
    .line 8
    invoke-static {p1}, Lta/a;->n(Ljava/lang/Object;)Lra/o;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, p0, p1, v1}, Lxa/Q0;-><init>(Lja/l;Lra/o;Z)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final y6(J)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    new-instance v0, Lxa/B1;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1, p2}, Lxa/B1;-><init>(Lja/l;J)V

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

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "count >= 0 required but it was "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0
.end method

.method public final y7(Ljava/util/concurrent/Callable;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/K<",
            "TU;>;"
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
    const-string v0, "collectionSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/Q1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/Q1;-><init>(Lja/l;Ljava/util/concurrent/Callable;)V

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

.method public final z(Lra/g;Lra/g;Lra/a;)V
    .locals 0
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
            ")V"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lxa/l;->c(Lorg/reactivestreams/Publisher;Lra/g;Lra/g;Lra/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final z1(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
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
    new-instance v0, Lxa/J;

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
    move v7, p5

    .line 24
    invoke-direct/range {v1 .. v7}, Lxa/J;-><init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public final z2(Lra/o;)Lja/l;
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
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lja/l;->A2(Lra/o;I)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z3(Ljava/lang/Object;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lja/K<",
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
    const-string v0, "defaultItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/z0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lxa/z0;-><init>(Lorg/reactivestreams/Publisher;Ljava/lang/Object;)V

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

.method public final z4()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lxa/M;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/M;-><init>(Lja/l;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final z6(JLjava/util/concurrent/TimeUnit;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->a:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, Lja/l;->o7(JLjava/util/concurrent/TimeUnit;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lja/l;->K6(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z7(Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;TT;>;>;"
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
    const-string v0, "keySelector is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LHa/m;->a()Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Lta/a;->F(Lra/o;)Lra/b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, v0, p1}, Lja/l;->Y(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
