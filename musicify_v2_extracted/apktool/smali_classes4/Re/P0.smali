.class public final LRe/P0;
.super Ljava/util/concurrent/FutureTask;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/FutureTask<",
        "TV;>;",
        "Ljava/lang/Comparable<",
        "LRe/P0<",
        "TV;>;>;"
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:Z

.field public final c:Ljava/lang/String;

.field public final synthetic d:LRe/O0;


# direct methods
.method public constructor <init>(LRe/O0;Ljava/lang/Runnable;ZLjava/lang/String;)V
    .locals 2

    .line 1
    iput-object p1, p0, LRe/P0;->d:LRe/O0;

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p2, v0}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/lang/Runnable;Ljava/lang/Object;)V

    .line 3
    sget-object p2, LRe/O0;->l:Ljava/util/concurrent/atomic/AtomicLong;

    .line 4
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v0

    iput-wide v0, p0, LRe/P0;->a:J

    .line 5
    iput-object p4, p0, LRe/P0;->c:Ljava/lang/String;

    .line 6
    iput-boolean p3, p0, LRe/P0;->b:Z

    const-wide p2, 0x7fffffffffffffffL

    cmp-long p0, v0, p2

    if-nez p0, :cond_0

    .line 7
    invoke-virtual {p1}, LRe/u1;->j()LRe/m0;

    move-result-object p0

    const-string p1, "Tasks index overflow"

    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(LRe/O0;Ljava/util/concurrent/Callable;Z)V
    .locals 2

    .line 8
    iput-object p1, p0, LRe/P0;->d:LRe/O0;

    .line 9
    invoke-direct {p0, p2}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    .line 10
    sget-object p2, LRe/O0;->l:Ljava/util/concurrent/atomic/AtomicLong;

    .line 11
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v0

    iput-wide v0, p0, LRe/P0;->a:J

    .line 12
    const-string p2, "Task exception on worker thread"

    iput-object p2, p0, LRe/P0;->c:Ljava/lang/String;

    .line 13
    iput-boolean p3, p0, LRe/P0;->b:Z

    const-wide p2, 0x7fffffffffffffffL

    cmp-long p0, v0, p2

    if-nez p0, :cond_0

    .line 14
    invoke-virtual {p1}, LRe/u1;->j()LRe/m0;

    move-result-object p0

    const-string p1, "Tasks index overflow"

    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 4

    .line 1
    check-cast p1, LRe/P0;

    .line 2
    .line 3
    iget-boolean v0, p1, LRe/P0;->b:Z

    .line 4
    .line 5
    iget-boolean v1, p0, LRe/P0;->b:Z

    .line 6
    .line 7
    if-eq v1, v0, :cond_0

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-wide v0, p1, LRe/P0;->a:J

    .line 13
    .line 14
    iget-wide v2, p0, LRe/P0;->a:J

    .line 15
    .line 16
    cmp-long p1, v2, v0

    .line 17
    .line 18
    if-gez p1, :cond_1

    .line 19
    .line 20
    :goto_0
    const/4 p0, -0x1

    .line 21
    return p0

    .line 22
    :cond_1
    if-lez p1, :cond_3

    .line 23
    .line 24
    :cond_2
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_3
    iget-object p0, p0, LRe/P0;->d:LRe/O0;

    .line 27
    .line 28
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object p0, p0, LRe/m0;->g:LRe/o0;

    .line 37
    .line 38
    const-string v0, "Two tasks share the same index. index"

    .line 39
    .line 40
    invoke-virtual {p0, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x0

    .line 44
    return p0
.end method

.method public final setException(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, LRe/P0;->d:LRe/O0;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LRe/P0;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 10
    .line 11
    invoke-virtual {v0, p1, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-super {p0, p1}, Ljava/util/concurrent/FutureTask;->setException(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
