.class public abstract Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;
.super Ljava/util/concurrent/FutureTask;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/async/FutureListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/FutureTask<",
        "TT;>;",
        "Lcom/sun/jersey/api/client/async/FutureListener<",
        "Lcom/sun/jersey/api/client/ClientResponse;",
        ">;"
    }
.end annotation


# static fields
.field private static final NO_OP_CALLABLE:Ljava/util/concurrent/Callable;


# instance fields
.field private f:Ljava/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Future<",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->NO_OP_CALLABLE:Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->NO_OP_CALLABLE:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public cancel(Z)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->f:Ljava/util/concurrent/Future;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-super {p0}, Ljava/util/concurrent/FutureTask;->isCancelled()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    invoke-super {p0, v1}, Ljava/util/concurrent/FutureTask;->cancel(Z)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->f:Ljava/util/concurrent/Future;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    invoke-super {p0, v1}, Ljava/util/concurrent/FutureTask;->cancel(Z)Z

    .line 30
    .line 31
    .line 32
    :cond_2
    return p1
.end method

.method public abstract get(Lcom/sun/jersey/api/client/ClientResponse;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ")TT;"
        }
    .end annotation
.end method

.method public isCancelled()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->f:Ljava/util/concurrent/Future;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-super {p0}, Ljava/util/concurrent/FutureTask;->isCancelled()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-super {p0, v1}, Ljava/util/concurrent/FutureTask;->cancel(Z)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return v1

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public onComplete(Ljava/util/concurrent/Future;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Future<",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/sun/jersey/api/client/ClientResponse;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->get(Lcom/sun/jersey/api/client/ClientResponse;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Ljava/util/concurrent/FutureTask;->set(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_2

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Ljava/util/concurrent/FutureTask;->setException(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    goto :goto_2

    .line 23
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, Ljava/util/concurrent/FutureTask;->setException(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    goto :goto_2

    .line 31
    :catch_1
    const/4 p1, 0x1

    .line 32
    invoke-super {p0, p1}, Ljava/util/concurrent/FutureTask;->cancel(Z)Z

    .line 33
    .line 34
    .line 35
    :goto_2
    return-void
.end method

.method public setCancelableFuture(Ljava/util/concurrent/Future;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Future<",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->f:Ljava/util/concurrent/Future;

    .line 2
    .line 3
    return-void
.end method
