.class public abstract Lׅ/go1;
.super Lׅ/m20;
.source "_"


# instance fields
.field public A:Lׅ/nq;


# virtual methods
.method public final X()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/go1;->A:Lׅ/nq;

    .line 2
    .line 3
    return-object v0
.end method

.method public final х(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/go1;->A:Lׅ/nq;

    .line 2
    .line 3
    sget-object v0, Lׅ/nq;->Р:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 4
    .line 5
    sget-object v0, Lׅ/f02;->X:Lׅ/k30;

    .line 6
    .line 7
    invoke-virtual {p1, p2, v0}, Lׅ/nq;->B(Ljava/lang/Runnable;Lׅ/k30;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
