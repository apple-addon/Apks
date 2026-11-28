.class public final LIh/c$c;
.super LPh/d;
.source "MusicApp"

# interfaces
.implements Lzk/c;
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/c$c$a;
    }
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
        "Ljava/lang/Runnable;"
    }
.end annotation


# instance fields
.field public H:Lzk/c;

.field public final h:LRh/b;

.field public final j:J

.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final x:Lzh/l$b;

.field public final y:Ljava/util/LinkedList;


# direct methods
.method public constructor <init>(LYh/a;LRh/b;JJLjava/util/concurrent/TimeUnit;Lzh/l$b;)V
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
    iput-object p2, p0, LIh/c$c;->h:LRh/b;

    .line 10
    .line 11
    iput-wide p3, p0, LIh/c$c;->j:J

    .line 12
    .line 13
    iput-wide p5, p0, LIh/c$c;->k:J

    .line 14
    .line 15
    iput-object p7, p0, LIh/c$c;->l:Ljava/util/concurrent/TimeUnit;

    .line 16
    .line 17
    iput-object p8, p0, LIh/c$c;->x:Lzh/l$b;

    .line 18
    .line 19
    new-instance p1, Ljava/util/LinkedList;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LIh/c$c;->y:Ljava/util/LinkedList;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    .line 4
    iget-object v1, p0, LIh/c$c;->y:Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LIh/c$c;->y:Ljava/util/LinkedList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/LinkedList;->clear()V

    .line 12
    .line 13
    .line 14
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ljava/util/Collection;

    .line 30
    .line 31
    iget-object v2, p0, LPh/d;->e:LNh/a;

    .line 32
    .line 33
    invoke-virtual {v2, v1}, LNh/a;->offer(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v0, 0x1

    .line 38
    iput-boolean v0, p0, LPh/d;->g:Z

    .line 39
    .line 40
    invoke-virtual {p0}, LPh/d;->t()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    iget-object v0, p0, LPh/d;->e:LNh/a;

    .line 47
    .line 48
    iget-object v1, p0, LPh/d;->d:LYh/a;

    .line 49
    .line 50
    iget-object v2, p0, LIh/c$c;->x:Lzh/l$b;

    .line 51
    .line 52
    invoke-static {v0, v1, v2, p0}, LQd/b;->f(LNh/a;LYh/a;LAh/b;LPh/d;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    throw v0
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LIh/c$c;->y:Ljava/util/LinkedList;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/util/Collection;

    .line 19
    .line 20
    invoke-interface {v1, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    monitor-exit p0

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p1
.end method

.method public final cancel()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LPh/d;->f:Z

    .line 3
    .line 4
    iget-object v0, p0, LIh/c$c;->H:Lzk/c;

    .line 5
    .line 6
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LIh/c$c;->x:Lzh/l$b;

    .line 10
    .line 11
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 12
    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-object v0, p0, LIh/c$c;->y:Ljava/util/LinkedList;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/LinkedList;->clear()V

    .line 18
    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw v0
.end method

.method public final d(Lzk/c;)V
    .locals 11

    .line 1
    iget-object v1, p0, LIh/c$c;->x:Lzh/l$b;

    .line 2
    .line 3
    iget-object v2, p0, LPh/d;->d:LYh/a;

    .line 4
    .line 5
    iget-object v0, p0, LIh/c$c;->H:Lzk/c;

    .line 6
    .line 7
    invoke-static {v0, p1}, LQh/g;->n(Lzk/c;Lzk/c;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iput-object p1, p0, LIh/c$c;->H:Lzk/c;

    .line 15
    .line 16
    :try_start_0
    iget-object v0, p0, LIh/c$c;->h:LRh/b;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    iget-object v3, p0, LIh/c$c;->y:Ljava/util/LinkedList;

    .line 27
    .line 28
    invoke-virtual {v3, v0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p0}, LYh/a;->d(Lzk/c;)V

    .line 32
    .line 33
    .line 34
    const-wide v2, 0x7fffffffffffffffL

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    invoke-interface {p1, v2, v3}, Lzk/c;->s(J)V

    .line 40
    .line 41
    .line 42
    iget-object v10, p0, LIh/c$c;->l:Ljava/util/concurrent/TimeUnit;

    .line 43
    .line 44
    iget-object v4, p0, LIh/c$c;->x:Lzh/l$b;

    .line 45
    .line 46
    iget-wide v6, p0, LIh/c$c;->k:J

    .line 47
    .line 48
    move-wide v8, v6

    .line 49
    move-object v5, p0

    .line 50
    invoke-virtual/range {v4 .. v10}, Lzh/l$b;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 51
    .line 52
    .line 53
    new-instance p0, LIh/c$c$a;

    .line 54
    .line 55
    invoke-direct {p0, v5, v0}, LIh/c$c$a;-><init>(LIh/c$c;Ljava/util/Collection;)V

    .line 56
    .line 57
    .line 58
    iget-wide v2, v5, LIh/c$c;->j:J

    .line 59
    .line 60
    iget-object p1, v5, LIh/c$c;->l:Ljava/util/concurrent/TimeUnit;

    .line 61
    .line 62
    invoke-virtual {v1, p0, v2, v3, p1}, Lzh/l$b;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object p0, v0

    .line 68
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v1}, LAh/b;->dispose()V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1}, Lzk/c;->cancel()V

    .line 75
    .line 76
    .line 77
    invoke-static {p0, v2}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LPh/d;->g:Z

    .line 3
    .line 4
    iget-object v0, p0, LIh/c$c;->x:Lzh/l$b;

    .line 5
    .line 6
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 7
    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-object v0, p0, LIh/c$c;->y:Ljava/util/LinkedList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/LinkedList;->clear()V

    .line 13
    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object p0, p0, LPh/d;->d:LYh/a;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, LYh/a;->onError(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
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
    .locals 5

    .line 1
    iget-boolean v0, p0, LPh/d;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, LIh/c$c;->h:LRh/b;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    .line 16
    monitor-enter p0

    .line 17
    :try_start_1
    iget-boolean v1, p0, LPh/d;->f:Z

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v1, p0, LIh/c$c;->y:Ljava/util/LinkedList;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    iget-object v1, p0, LIh/c$c;->x:Lzh/l$b;

    .line 32
    .line 33
    new-instance v2, LIh/c$c$a;

    .line 34
    .line 35
    invoke-direct {v2, p0, v0}, LIh/c$c$a;-><init>(LIh/c$c;Ljava/util/Collection;)V

    .line 36
    .line 37
    .line 38
    iget-wide v3, p0, LIh/c$c;->j:J

    .line 39
    .line 40
    iget-object p0, p0, LIh/c$c;->l:Ljava/util/concurrent/TimeUnit;

    .line 41
    .line 42
    invoke-virtual {v1, v2, v3, v4, p0}, Lzh/l$b;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    throw v0

    .line 48
    :catchall_1
    move-exception v0

    .line 49
    invoke-static {v0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, LIh/c$c;->cancel()V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, LPh/d;->d:LYh/a;

    .line 56
    .line 57
    invoke-virtual {p0, v0}, LYh/a;->onError(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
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
