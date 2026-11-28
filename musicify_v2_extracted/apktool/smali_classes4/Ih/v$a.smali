.class public final LIh/v$a;
.super LQh/c;
.source "MusicApp"

# interfaces
.implements Lzh/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;>",
        "LQh/c<",
        "TU;>;",
        "Lzh/f<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x70e2558c7ced9df0L


# instance fields
.field public c:Lzk/c;


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, LQh/c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LQh/c;->e(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LQh/c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Ljava/util/Collection;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, LQh/c;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget-object p0, p0, LIh/v$a;->c:Lzk/c;

    .line 9
    .line 10
    invoke-interface {p0}, Lzk/c;->cancel()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LIh/v$a;->c:Lzk/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, LQh/g;->n(Lzk/c;Lzk/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LIh/v$a;->c:Lzk/c;

    .line 10
    .line 11
    iget-object v0, p0, LQh/c;->a:Lzh/f;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lzk/b;->d(Lzk/c;)V

    .line 14
    .line 15
    .line 16
    const-wide v0, 0x7fffffffffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LQh/c;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object p0, p0, LQh/c;->a:Lzh/f;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
