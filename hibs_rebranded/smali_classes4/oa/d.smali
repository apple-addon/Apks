.class public final Loa/d;
.super Ljava/lang/Object;
.source "SourceFile"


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

.method public static a()Loa/c;
    .locals 1
    .annotation build Lna/f;
    .end annotation

    .line 1
    sget-object v0, Lsa/e;->a:Lsa/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public static b()Loa/c;
    .locals 1
    .annotation build Lna/f;
    .end annotation

    .line 1
    sget-object v0, Lta/a;->b:Ljava/lang/Runnable;

    .line 2
    .line 3
    invoke-static {v0}, Loa/d;->f(Ljava/lang/Runnable;)Loa/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static c(Lra/a;)Loa/c;
    .locals 1
    .param p0    # Lra/a;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "run is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Loa/a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Loa/a;-><init>(Lra/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static d(Ljava/util/concurrent/Future;)Loa/c;
    .locals 1
    .param p0    # Ljava/util/concurrent/Future;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Future<",
            "*>;)",
            "Loa/c;"
        }
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "future is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-static {p0, v0}, Loa/d;->e(Ljava/util/concurrent/Future;Z)Loa/c;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static e(Ljava/util/concurrent/Future;Z)Loa/c;
    .locals 1
    .param p0    # Ljava/util/concurrent/Future;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Future<",
            "*>;Z)",
            "Loa/c;"
        }
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "future is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Loa/e;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Loa/e;-><init>(Ljava/util/concurrent/Future;Z)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static f(Ljava/lang/Runnable;)Loa/c;
    .locals 1
    .param p0    # Ljava/lang/Runnable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "run is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Loa/g;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Loa/g;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static g(Lorg/reactivestreams/Subscription;)Loa/c;
    .locals 1
    .param p0    # Lorg/reactivestreams/Subscription;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Lna/f;
    .end annotation

    .line 1
    const-string v0, "subscription is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Loa/i;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Loa/i;-><init>(Lorg/reactivestreams/Subscription;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
