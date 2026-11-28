.class public final Lxa/l;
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

.method public static a(Lorg/reactivestreams/Publisher;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LHa/f;

    .line 2
    .line 3
    invoke-direct {v0}, LHa/f;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LFa/m;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    sget-object v3, Lta/a;->l:Lra/g;

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v0, v3}, LFa/m;-><init>(Lra/g;Lra/g;Lra/a;Lra/g;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0, v1}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v1}, LHa/e;->a(Ljava/util/concurrent/CountDownLatch;Loa/c;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, v0, LHa/f;->a:Ljava/lang/Throwable;

    .line 24
    .line 25
    if-nez p0, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-static {p0}, LHa/k;->e(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    throw p0
.end method

.method public static b(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Subscriber;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LFa/f;

    .line 7
    .line 8
    invoke-direct {v1, v0}, LFa/f;-><init>(Ljava/util/Queue;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v1}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    :try_start_0
    invoke-virtual {v1}, LFa/f;->a()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_1
    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-nez p0, :cond_3

    .line 26
    .line 27
    invoke-virtual {v1}, LFa/f;->a()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    invoke-static {}, LHa/e;->b()V

    .line 35
    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/concurrent/BlockingQueue;->take()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p0

    .line 43
    goto :goto_1

    .line 44
    :cond_3
    :goto_0
    invoke-virtual {v1}, LFa/f;->a()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_4

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_4
    sget-object v2, LFa/f;->b:Ljava/lang/Object;

    .line 52
    .line 53
    if-eq p0, v2, :cond_5

    .line 54
    .line 55
    invoke-static {p0, p1}, LHa/q;->d(Ljava/lang/Object;Lorg/reactivestreams/Subscriber;)Z

    .line 56
    .line 57
    .line 58
    move-result p0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    if-eqz p0, :cond_0

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :goto_1
    invoke-virtual {v1}, LFa/f;->cancel()V

    .line 63
    .line 64
    .line 65
    invoke-interface {p1, p0}, Lorg/reactivestreams/Subscriber;->onError(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    :cond_5
    :goto_2
    return-void
.end method

.method public static c(Lorg/reactivestreams/Publisher;Lra/g;Lra/g;Lra/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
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
    new-instance v0, LFa/m;

    .line 17
    .line 18
    sget-object v1, Lta/a;->l:Lra/g;

    .line 19
    .line 20
    invoke-direct {v0, p1, p2, p3, v1}, LFa/m;-><init>(Lra/g;Lra/g;Lra/a;Lra/g;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, v0}, Lxa/l;->b(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Subscriber;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static d(Lorg/reactivestreams/Publisher;Lra/g;Lra/g;Lra/a;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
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
    const-string v0, "number > 0 required"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 19
    .line 20
    .line 21
    new-instance v0, LFa/g;

    .line 22
    .line 23
    invoke-static {p4}, Lta/a;->d(I)Lra/g;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    move-object v1, v0

    .line 28
    move-object v2, p1

    .line 29
    move-object v3, p2

    .line 30
    move-object v4, p3

    .line 31
    move v6, p4

    .line 32
    invoke-direct/range {v1 .. v6}, LFa/g;-><init>(Lra/g;Lra/g;Lra/a;Lra/g;I)V

    .line 33
    .line 34
    .line 35
    invoke-static {p0, v0}, Lxa/l;->b(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Subscriber;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
