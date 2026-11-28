.class public final Lxa/p0$d;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "SourceFile"

# interfaces
.implements Lja/q;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxa/p0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Lorg/reactivestreams/Subscription;",
        ">;",
        "Lja/q<",
        "Ljava/lang/Object;",
        ">;",
        "Loa/c;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1a24ec53e2780a15L


# instance fields
.field public final a:Lxa/p0$b;

.field public final b:Z


# direct methods
.method public constructor <init>(Lxa/p0$b;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/p0$d;->a:Lxa/p0$b;

    .line 5
    .line 6
    iput-boolean p2, p0, Lxa/p0$d;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 0

    .line 1
    invoke-static {p0}, LGa/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lorg/reactivestreams/Subscription;

    .line 6
    .line 7
    invoke-static {v0}, LGa/j;->d(Lorg/reactivestreams/Subscription;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/p0$d;->a:Lxa/p0$b;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lxa/p0$b;->d(Lxa/p0$d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/p0$d;->a:Lxa/p0$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lxa/p0$b;->a(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lxa/p0$d;->a:Lxa/p0$b;

    .line 2
    .line 3
    iget-boolean v1, p0, Lxa/p0$d;->b:Z

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lxa/p0$b;->b(ZLjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/Subscription;)V
    .locals 2

    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, v0, v1}, LGa/j;->j(Ljava/util/concurrent/atomic/AtomicReference;Lorg/reactivestreams/Subscription;J)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method
