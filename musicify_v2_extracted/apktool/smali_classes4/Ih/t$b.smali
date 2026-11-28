.class public final LIh/t$b;
.super Ljava/util/concurrent/atomic/AtomicBoolean;
.source "MusicApp"

# interfaces
.implements Lzh/f;
.implements Lzk/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "Lzh/f<",
        "TT;>;",
        "Lzk/c;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x66f7ddf0554a95a7L


# instance fields
.field public final a:Lzh/f;

.field public final b:LIh/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIh/t<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:LIh/t$a;

.field public d:Lzk/c;


# direct methods
.method public constructor <init>(Lzh/f;LIh/t;LIh/t$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/t$b;->a:Lzh/f;

    .line 5
    .line 6
    iput-object p2, p0, LIh/t$b;->b:LIh/t;

    .line 7
    .line 8
    iput-object p3, p0, LIh/t$b;->c:LIh/t$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LIh/t$b;->b:LIh/t;

    .line 10
    .line 11
    iget-object v1, p0, LIh/t$b;->c:LIh/t$a;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LIh/t;->i(LIh/t$a;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LIh/t$b;->a:Lzh/f;

    .line 17
    .line 18
    invoke-interface {p0}, Lzk/b;->b()V

    .line 19
    .line 20
    .line 21
    :cond_0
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
    iget-object p0, p0, LIh/t$b;->a:Lzh/f;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lzk/b;->c(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final cancel()V
    .locals 5

    .line 1
    iget-object v0, p0, LIh/t$b;->d:Lzk/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_4

    .line 13
    .line 14
    iget-object v0, p0, LIh/t$b;->b:LIh/t;

    .line 15
    .line 16
    iget-object p0, p0, LIh/t$b;->c:LIh/t$a;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, v0, LIh/t;->d:LIh/t$a;

    .line 20
    .line 21
    if-eqz v1, :cond_3

    .line 22
    .line 23
    if-eq v1, p0, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget-wide v1, p0, LIh/t$a;->b:J

    .line 27
    .line 28
    const-wide/16 v3, 0x1

    .line 29
    .line 30
    sub-long/2addr v1, v3

    .line 31
    iput-wide v1, p0, LIh/t$a;->b:J

    .line 32
    .line 33
    const-wide/16 v3, 0x0

    .line 34
    .line 35
    cmp-long v1, v1, v3

    .line 36
    .line 37
    if-nez v1, :cond_2

    .line 38
    .line 39
    iget-boolean v1, p0, LIh/t$a;->c:Z

    .line 40
    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {v0, p0}, LIh/t;->j(LIh/t$a;)V

    .line 45
    .line 46
    .line 47
    monitor-exit v0

    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    :goto_0
    monitor-exit v0

    .line 52
    return-void

    .line 53
    :cond_3
    :goto_1
    monitor-exit v0

    .line 54
    return-void

    .line 55
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    throw p0

    .line 57
    :cond_4
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LIh/t$b;->d:Lzk/c;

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
    iput-object p1, p0, LIh/t$b;->d:Lzk/c;

    .line 10
    .line 11
    iget-object p1, p0, LIh/t$b;->a:Lzh/f;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lzk/b;->d(Lzk/c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LIh/t$b;->b:LIh/t;

    .line 10
    .line 11
    iget-object v1, p0, LIh/t$b;->c:LIh/t$a;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LIh/t;->i(LIh/t$a;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LIh/t$b;->a:Lzh/f;

    .line 17
    .line 18
    invoke-interface {p0, p1}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final s(J)V
    .locals 0

    .line 1
    iget-object p0, p0, LIh/t$b;->d:Lzk/c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lzk/c;->s(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
