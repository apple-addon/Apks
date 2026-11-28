.class public abstract Lׅ/um1;
.super Lׅ/b10;
.source "_"


# instance fields
.field public A:Lׅ/gp;


# virtual methods
.method public final X()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/um1;->A:Lׅ/gp;

    .line 2
    .line 3
    return-object v0
.end method

.method public final х(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/um1;->A:Lׅ/gp;

    .line 2
    .line 3
    sget-object v0, Lׅ/gp;->Р:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 4
    .line 5
    sget-object v0, Lׅ/h02;->X:Lׅ/y10;

    .line 6
    .line 7
    invoke-virtual {p1, p2, v0}, Lׅ/gp;->B(Ljava/lang/Runnable;Lׅ/y10;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
