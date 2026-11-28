.class public final LIh/c$a;
.super LPh/d;
.source "MusicApp"

# interfaces
.implements Lzk/c;
.implements Ljava/lang/Runnable;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/c;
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
        "LPh/d<",
        "TT;TU;TU;>;",
        "Lzk/c;",
        "Ljava/lang/Runnable;",
        "LAh/b;"
    }
.end annotation


# instance fields
.field public H:LAh/b;

.field public L:Lzk/c;

.field public M:J

.field public Q:J

.field public final h:LRh/b;

.field public final j:J

.field public final k:Ljava/util/concurrent/TimeUnit;

.field public final l:I

.field public final x:Lzh/l$b;

.field public y:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TU;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LYh/a;LRh/b;JLjava/util/concurrent/TimeUnit;ILzh/l$b;)V
    .locals 1

    .line 1
    new-instance v0, LNh/a;

    .line 2
    .line 3
    invoke-direct {v0}, LNh/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, LPh/d;-><init>(LYh/a;LNh/a;)V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, LIh/c$a;->h:LRh/b;

    .line 10
    .line 11
    iput-wide p3, p0, LIh/c$a;->j:J

    .line 12
    .line 13
    iput-object p5, p0, LIh/c$a;->k:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    iput p6, p0, LIh/c$a;->l:I

    .line 16
    .line 17
    iput-object p7, p0, LIh/c$a;->x:Lzh/l$b;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LIh/c$a;->y:Ljava/util/Collection;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, LIh/c$a;->y:Ljava/util/Collection;

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, LPh/d;->e:LNh/a;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, LNh/a;->offer(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, LPh/d;->g:Z

    .line 17
    .line 18
    invoke-virtual {p0}, LPh/d;->t()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, LPh/d;->e:LNh/a;

    .line 25
    .line 26
    iget-object v1, p0, LPh/d;->d:LYh/a;

    .line 27
    .line 28
    invoke-static {v0, v1, p0, p0}, LQd/b;->f(LNh/a;LYh/a;LAh/b;LPh/d;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p0, p0, LIh/c$a;->x:Lzh/l$b;

    .line 32
    .line 33
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw v0
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LIh/c$a;->y:Ljava/util/Collection;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget v1, p0, LIh/c$a;->l:I

    .line 18
    .line 19
    if-ge p1, v1, :cond_1

    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, LIh/c$a;->y:Ljava/util/Collection;

    .line 25
    .line 26
    iget-wide v1, p0, LIh/c$a;->M:J

    .line 27
    .line 28
    const-wide/16 v3, 0x1

    .line 29
    .line 30
    add-long/2addr v1, v3

    .line 31
    iput-wide v1, p0, LIh/c$a;->M:J

    .line 32
    .line 33
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-virtual {p0, v0, p0}, LPh/d;->u(Ljava/lang/Object;LAh/b;)V

    .line 35
    .line 36
    .line 37
    :try_start_1
    iget-object p1, p0, LIh/c$a;->h:LRh/b;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    new-instance p1, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 45
    .line 46
    .line 47
    monitor-enter p0

    .line 48
    :try_start_2
    iput-object p1, p0, LIh/c$a;->y:Ljava/util/Collection;

    .line 49
    .line 50
    iget-wide v0, p0, LIh/c$a;->Q:J

    .line 51
    .line 52
    add-long/2addr v0, v3

    .line 53
    iput-wide v0, p0, LIh/c$a;->Q:J

    .line 54
    .line 55
    monitor-exit p0

    .line 56
    return-void

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 59
    throw p1

    .line 60
    :catchall_2
    move-exception p1

    .line 61
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, LIh/c$a;->cancel()V

    .line 65
    .line 66
    .line 67
    iget-object p0, p0, LPh/d;->d:LYh/a;

    .line 68
    .line 69
    invoke-virtual {p0, p1}, LYh/a;->onError(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :goto_0
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    throw p1
.end method

.method public final cancel()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LPh/d;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LPh/d;->f:Z

    .line 7
    .line 8
    invoke-virtual {p0}, LIh/c$a;->dispose()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 9

    .line 1
    iget-object v1, p0, LPh/d;->d:LYh/a;

    .line 2
    .line 3
    iget-object v0, p0, LIh/c$a;->L:Lzk/c;

    .line 4
    .line 5
    invoke-static {v0, p1}, LQh/g;->n(Lzk/c;Lzk/c;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iput-object p1, p0, LIh/c$a;->L:Lzk/c;

    .line 13
    .line 14
    :try_start_0
    iget-object v0, p0, LIh/c$a;->h:LRh/b;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LIh/c$a;->y:Ljava/util/Collection;

    .line 25
    .line 26
    invoke-virtual {v1, p0}, LYh/a;->d(Lzk/c;)V

    .line 27
    .line 28
    .line 29
    iget-object v8, p0, LIh/c$a;->k:Ljava/util/concurrent/TimeUnit;

    .line 30
    .line 31
    iget-object v2, p0, LIh/c$a;->x:Lzh/l$b;

    .line 32
    .line 33
    iget-wide v4, p0, LIh/c$a;->j:J

    .line 34
    .line 35
    move-wide v6, v4

    .line 36
    move-object v3, p0

    .line 37
    invoke-virtual/range {v2 .. v8}, Lzh/l$b;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iput-object p0, v3, LIh/c$a;->H:LAh/b;

    .line 42
    .line 43
    const-wide v0, 0x7fffffffffffffffL

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    move-object v3, p0

    .line 54
    move-object p0, v0

    .line 55
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, v3, LIh/c$a;->x:Lzh/l$b;

    .line 59
    .line 60
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 61
    .line 62
    .line 63
    invoke-interface {p1}, Lzk/c;->cancel()V

    .line 64
    .line 65
    .line 66
    invoke-static {p0, v1}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, LIh/c$a;->y:Ljava/util/Collection;

    .line 4
    .line 5
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    iget-object v0, p0, LIh/c$a;->L:Lzk/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LIh/c$a;->x:Lzh/l$b;

    .line 12
    .line 13
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw v0
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, LIh/c$a;->x:Lzh/l$b;

    .line 2
    .line 3
    invoke-interface {p0}, LAh/b;->e()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, LIh/c$a;->y:Ljava/util/Collection;

    .line 4
    .line 5
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    iget-object v0, p0, LPh/d;->d:LYh/a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LYh/a;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LIh/c$a;->x:Lzh/l$b;

    .line 12
    .line 13
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw p1
.end method

.method public final r(LYh/a;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/util/Collection;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, LYh/a;->c(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final run()V
    .locals 6

    .line 1
    :try_start_0
    iget-object v0, p0, LIh/c$a;->h:LRh/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_1
    iget-object v1, p0, LIh/c$a;->y:Ljava/util/Collection;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-wide v2, p0, LIh/c$a;->M:J

    .line 17
    .line 18
    iget-wide v4, p0, LIh/c$a;->Q:J

    .line 19
    .line 20
    cmp-long v2, v2, v4

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iput-object v0, p0, LIh/c$a;->y:Ljava/util/Collection;

    .line 26
    .line 27
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    invoke-virtual {p0, v1, p0}, LPh/d;->u(Ljava/lang/Object;LAh/b;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    :try_start_2
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    throw v0

    .line 38
    :catchall_1
    move-exception v0

    .line 39
    invoke-static {v0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, LIh/c$a;->cancel()V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, LPh/d;->d:LYh/a;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, LYh/a;->onError(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final s(J)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, LQh/g;->g(J)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LPh/d;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library3/librarypin/q;->d(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
