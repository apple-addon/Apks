.class public final Lwa/K$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwa/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Loa/b;

.field public final b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final c:Lja/f;


# direct methods
.method public constructor <init>(Loa/b;Ljava/util/concurrent/atomic/AtomicBoolean;Lja/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/K$b;->a:Loa/b;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/K$b;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/K$b;->c:Lja/f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 3

    .line 1
    iget-object v0, p0, Lwa/K$b;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lwa/K$b;->a:Loa/b;

    .line 12
    .line 13
    invoke-virtual {v0}, Loa/b;->dispose()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lwa/K$b;->c:Lja/f;

    .line 17
    .line 18
    invoke-interface {v0}, Lja/f;->onComplete()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lwa/K$b;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lwa/K$b;->a:Loa/b;

    .line 12
    .line 13
    invoke-virtual {v0}, Loa/b;->dispose()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lwa/K$b;->c:Lja/f;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lja/f;->onError(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lwa/K$b;->a:Loa/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Loa/b;->c(Loa/c;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
