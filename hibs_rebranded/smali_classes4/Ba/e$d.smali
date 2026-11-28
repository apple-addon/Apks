.class public final LBa/e$d;
.super LBa/e$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LBa/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LBa/e$b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final e:Lorg/reactivestreams/Subscriber;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lorg/reactivestreams/Subscriber;Lra/r;Lra/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;",
            "Lra/r<",
            "-TT;>;",
            "Lra/c<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Throwable;",
            "LKa/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2, p3}, LBa/e$b;-><init>(Lra/r;Lra/c;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/e$d;->e:Lorg/reactivestreams/Subscriber;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public g(Ljava/lang/Object;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-boolean v2, p0, LBa/e$b;->d:Z

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    if-nez v2, :cond_4

    .line 7
    .line 8
    const-wide/16 v4, 0x0

    .line 9
    .line 10
    :cond_0
    :try_start_0
    iget-object v2, p0, LBa/e$b;->a:Lra/r;

    .line 11
    .line 12
    invoke-interface {v2, p1}, Lra/r;->test(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, LBa/e$d;->e:Lorg/reactivestreams/Subscriber;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Lorg/reactivestreams/Subscriber;->onNext(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    return v3

    .line 25
    :catchall_0
    move-exception v2

    .line 26
    invoke-static {v2}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    :try_start_1
    iget-object v6, p0, LBa/e$b;->b:Lra/c;

    .line 30
    .line 31
    const-wide/16 v7, 0x1

    .line 32
    .line 33
    add-long/2addr v4, v7

    .line 34
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    invoke-interface {v6, v7, v2}, Lra/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    const-string v7, "The errorHandler returned a null item"

    .line 43
    .line 44
    invoke-static {v6, v7}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    check-cast v6, LKa/a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    .line 50
    sget-object v7, LBa/e$a;->a:[I

    .line 51
    .line 52
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    aget v6, v7, v6

    .line 57
    .line 58
    if-eq v6, v1, :cond_0

    .line 59
    .line 60
    if-eq v6, v0, :cond_3

    .line 61
    .line 62
    const/4 p1, 0x3

    .line 63
    if-eq v6, p1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0}, LBa/e$b;->cancel()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v2}, LBa/e$d;->onError(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    return v3

    .line 72
    :cond_2
    invoke-virtual {p0}, LBa/e$b;->cancel()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, LBa/e$d;->onComplete()V

    .line 76
    .line 77
    .line 78
    :cond_3
    return v3

    .line 79
    :catchall_1
    move-exception p1

    .line 80
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, LBa/e$b;->cancel()V

    .line 84
    .line 85
    .line 86
    new-instance v4, Lpa/a;

    .line 87
    .line 88
    new-array v0, v0, [Ljava/lang/Throwable;

    .line 89
    .line 90
    aput-object v2, v0, v3

    .line 91
    .line 92
    aput-object p1, v0, v1

    .line 93
    .line 94
    invoke-direct {v4, v0}, Lpa/a;-><init>([Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v4}, LBa/e$d;->onError(Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    :cond_4
    return v3
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LBa/e$b;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LBa/e$b;->d:Z

    .line 7
    .line 8
    iget-object v0, p0, LBa/e$d;->e:Lorg/reactivestreams/Subscriber;

    .line 9
    .line 10
    invoke-interface {v0}, Lorg/reactivestreams/Subscriber;->onComplete()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LBa/e$b;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LBa/e$b;->d:Z

    .line 11
    .line 12
    iget-object v0, p0, LBa/e$d;->e:Lorg/reactivestreams/Subscriber;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lorg/reactivestreams/Subscriber;->onError(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/Subscription;)V
    .locals 1

    .line 1
    iget-object v0, p0, LBa/e$b;->c:Lorg/reactivestreams/Subscription;

    .line 2
    .line 3
    invoke-static {v0, p1}, LGa/j;->l(Lorg/reactivestreams/Subscription;Lorg/reactivestreams/Subscription;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LBa/e$b;->c:Lorg/reactivestreams/Subscription;

    .line 10
    .line 11
    iget-object p1, p0, LBa/e$d;->e:Lorg/reactivestreams/Subscriber;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
