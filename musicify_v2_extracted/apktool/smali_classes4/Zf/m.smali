.class public final LZf/m;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZf/m$a;
    }
.end annotation


# direct methods
.method public static h1(LZf/f$a;LTf/e;Ljava/util/concurrent/Executor;)LZf/a$a;
    .locals 2

    .line 1
    sget v0, LZf/a;->l:I

    .line 2
    .line 3
    new-instance v0, LZf/a$a;

    .line 4
    .line 5
    invoke-direct {v0}, LZf/b;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object p0, v0, LZf/a;->h:LZf/f$a;

    .line 9
    .line 10
    const-class v1, Ljava/lang/Throwable;

    .line 11
    .line 12
    iput-object v1, v0, LZf/a;->j:Ljava/lang/Class;

    .line 13
    .line 14
    iput-object p1, v0, LZf/a;->k:LTf/e;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    sget-object p1, LZf/h;->INSTANCE:LZf/h;

    .line 20
    .line 21
    if-ne p2, p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, LZf/s;

    .line 25
    .line 26
    invoke-direct {p1, p2, v0}, LZf/s;-><init>(Ljava/util/concurrent/Executor;LZf/i$a;)V

    .line 27
    .line 28
    .line 29
    move-object p2, p1

    .line 30
    :goto_0
    invoke-virtual {p0, v0, p2}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public static i1(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "TV;>;)TV;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, LZf/x;->a(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v1, "Future was expected to be done: %s"

    .line 19
    .line 20
    invoke-static {v1, p0}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public static j1(Ljava/lang/Object;)LZf/o;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, LZf/o;->b:LZf/o;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LZf/o;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LZf/o;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static k1(LZf/q;LTf/e;Ljava/util/concurrent/Executor;)LZf/f$a;
    .locals 1

    .line 1
    sget v0, LZf/f;->k:I

    .line 2
    .line 3
    new-instance v0, LZf/f$a;

    .line 4
    .line 5
    invoke-direct {v0}, LZf/b;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iput-object p0, v0, LZf/f;->h:LZf/q;

    .line 12
    .line 13
    iput-object p1, v0, LZf/f;->j:LTf/e;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget-object p1, LZf/h;->INSTANCE:LZf/h;

    .line 19
    .line 20
    if-ne p2, p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, LZf/s;

    .line 24
    .line 25
    invoke-direct {p1, p2, v0}, LZf/s;-><init>(Ljava/util/concurrent/Executor;LZf/i$a;)V

    .line 26
    .line 27
    .line 28
    move-object p2, p1

    .line 29
    :goto_0
    invoke-interface {p0, v0, p2}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method
