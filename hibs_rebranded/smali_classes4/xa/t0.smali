.class public final Lxa/t0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/t0$h;,
        Lxa/t0$o;,
        Lxa/t0$b;,
        Lxa/t0$a;,
        Lxa/t0$g;,
        Lxa/t0$p;,
        Lxa/t0$i;,
        Lxa/t0$c;,
        Lxa/t0$e;,
        Lxa/t0$d;,
        Lxa/t0$l;,
        Lxa/t0$m;,
        Lxa/t0$n;,
        Lxa/t0$f;,
        Lxa/t0$j;,
        Lxa/t0$k;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    const-string v1, "No instances!"

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw v0
.end method

.method public static a(Lra/o;)Lra/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;)",
            "Lra/o<",
            "TT;",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/t0$c;-><init>(Lra/o;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static b(Lra/o;Lra/c;)Lra/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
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
            "Lra/o<",
            "TT;",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$e;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lxa/t0$e;-><init>(Lra/c;Lra/o;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static c(Lra/o;)Lra/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;>;)",
            "Lra/o<",
            "TT;",
            "Lorg/reactivestreams/Publisher<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/t0$f;-><init>(Lra/o;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static d(Lja/l;)Ljava/util/concurrent/Callable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/l<",
            "TT;>;)",
            "Ljava/util/concurrent/Callable<",
            "Lqa/a<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/t0$g;-><init>(Lja/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static e(Lja/l;I)Ljava/util/concurrent/Callable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/l<",
            "TT;>;I)",
            "Ljava/util/concurrent/Callable<",
            "Lqa/a<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lxa/t0$a;-><init>(Lja/l;I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static f(Lja/l;IJLjava/util/concurrent/TimeUnit;Lja/J;)Ljava/util/concurrent/Callable;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/l<",
            "TT;>;IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Ljava/util/concurrent/Callable<",
            "Lqa/a<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    new-instance v7, Lxa/t0$b;

    .line 2
    .line 3
    move-object v0, v7

    .line 4
    move-object v1, p0

    .line 5
    move v2, p1

    .line 6
    move-wide v3, p2

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    invoke-direct/range {v0 .. v6}, Lxa/t0$b;-><init>(Lja/l;IJLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 10
    .line 11
    .line 12
    return-object v7
.end method

.method public static g(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;)Ljava/util/concurrent/Callable;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/l<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Ljava/util/concurrent/Callable<",
            "Lqa/a<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lxa/t0$o;

    .line 2
    .line 3
    move-object v0, v6

    .line 4
    move-object v1, p0

    .line 5
    move-wide v2, p1

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-direct/range {v0 .. v5}, Lxa/t0$o;-><init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static h(Lra/o;Lja/J;)Lra/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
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
            "Lra/o<",
            "Lja/l<",
            "TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "TR;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lxa/t0$h;-><init>(Lra/o;Lja/J;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static i(Lra/b;)Lra/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/b<",
            "TS;",
            "Lja/k<",
            "TT;>;>;)",
            "Lra/c<",
            "TS;",
            "Lja/k<",
            "TT;>;TS;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/t0$j;-><init>(Lra/b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static j(Lra/g;)Lra/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/g<",
            "Lja/k<",
            "TT;>;>;)",
            "Lra/c<",
            "TS;",
            "Lja/k<",
            "TT;>;TS;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$k;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/t0$k;-><init>(Lra/g;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static k(Lorg/reactivestreams/Subscriber;)Lra/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Subscriber<",
            "TT;>;)",
            "Lra/a;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$l;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/t0$l;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static l(Lorg/reactivestreams/Subscriber;)Lra/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Subscriber<",
            "TT;>;)",
            "Lra/g<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/t0$m;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static m(Lorg/reactivestreams/Subscriber;)Lra/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Subscriber<",
            "TT;>;)",
            "Lra/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/t0$n;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static n(Lra/o;)Lra/o;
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
            "+TR;>;)",
            "Lra/o<",
            "Ljava/util/List<",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/t0$p;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/t0$p;-><init>(Lra/o;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
