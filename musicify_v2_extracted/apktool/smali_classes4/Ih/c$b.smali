.class public final LIh/c$b;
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
    name = "b"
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
.field public final H:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LAh/b;",
            ">;"
        }
    .end annotation
.end field

.field public final h:LRh/b;

.field public final j:J

.field public final k:Ljava/util/concurrent/TimeUnit;

.field public final l:LOh/b;

.field public x:Lzk/c;

.field public y:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TU;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LYh/a;LRh/b;JLjava/util/concurrent/TimeUnit;LOh/b;)V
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
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LIh/c$b;->H:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    .line 16
    iput-object p2, p0, LIh/c$b;->h:LRh/b;

    .line 17
    .line 18
    iput-wide p3, p0, LIh/c$b;->j:J

    .line 19
    .line 20
    iput-object p5, p0, LIh/c$b;->k:Ljava/util/concurrent/TimeUnit;

    .line 21
    .line 22
    iput-object p6, p0, LIh/c$b;->l:LOh/b;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, LIh/c$b;->H:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, LIh/c$b;->y:Ljava/util/Collection;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    iput-object v1, p0, LIh/c$b;->y:Ljava/util/Collection;

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    iget-object v2, p0, LPh/d;->e:LNh/a;

    .line 20
    .line 21
    invoke-virtual {v2, v0}, LNh/a;->offer(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, LPh/d;->g:Z

    .line 26
    .line 27
    invoke-virtual {p0}, LPh/d;->t()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, LPh/d;->e:LNh/a;

    .line 34
    .line 35
    iget-object v2, p0, LPh/d;->d:LYh/a;

    .line 36
    .line 37
    invoke-static {v0, v2, v1, p0}, LQd/b;->f(LNh/a;LYh/a;LAh/b;LPh/d;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void

    .line 41
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw v0
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LIh/c$b;->y:Ljava/util/Collection;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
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
    iget-object v0, p0, LIh/c$b;->x:Lzk/c;

    .line 5
    .line 6
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LIh/c$b;->H:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 9

    .line 1
    iget-object v0, p0, LIh/c$b;->x:Lzk/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, LQh/g;->n(Lzk/c;Lzk/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iput-object p1, p0, LIh/c$b;->x:Lzk/c;

    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, LIh/c$b;->h:LRh/b;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LIh/c$b;->y:Ljava/util/Collection;

    .line 22
    .line 23
    iget-object v0, p0, LPh/d;->d:LYh/a;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, LYh/a;->d(Lzk/c;)V

    .line 26
    .line 27
    .line 28
    iget-boolean v0, p0, LPh/d;->f:Z

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    const-wide v0, 0x7fffffffffffffffL

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, LIh/c$b;->l:LOh/b;

    .line 41
    .line 42
    iget-wide v4, p0, LIh/c$b;->j:J

    .line 43
    .line 44
    iget-object v8, p0, LIh/c$b;->k:Ljava/util/concurrent/TimeUnit;

    .line 45
    .line 46
    move-wide v6, v4

    .line 47
    move-object v3, p0

    .line 48
    invoke-virtual/range {v2 .. v8}, LOh/b;->e(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    iget-object p1, v3, LIh/c$b;->H:Ljava/util/concurrent/atomic/AtomicReference;

    .line 53
    .line 54
    :cond_0
    const/4 v0, 0x0

    .line 55
    invoke-virtual {p1, v0, p0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_0

    .line 67
    .line 68
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    move-object v3, p0

    .line 74
    move-object p0, v0

    .line 75
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3}, LIh/c$b;->cancel()V

    .line 79
    .line 80
    .line 81
    iget-object p1, v3, LPh/d;->d:LYh/a;

    .line 82
    .line 83
    invoke-static {p0, p1}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    :goto_0
    return-void
.end method

.method public final dispose()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LIh/c$b;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget-object p0, p0, LIh/c$b;->H:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v0, LEh/b;->DISPOSED:LEh/b;

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LIh/c$b;->H:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    const/4 v0, 0x0

    .line 8
    :try_start_0
    iput-object v0, p0, LIh/c$b;->y:Ljava/util/Collection;

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object p0, p0, LPh/d;->d:LYh/a;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LYh/a;->onError(Ljava/lang/Throwable;)V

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
    iget-object p0, p0, LPh/d;->d:LYh/a;

    .line 4
    .line 5
    invoke-virtual {p0, p2}, LYh/a;->c(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final run()V
    .locals 7

    .line 1
    :try_start_0
    iget-object v0, p0, LIh/c$b;->h:LRh/b;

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
    iget-object v1, p0, LIh/c$b;->y:Ljava/util/Collection;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iput-object v0, p0, LIh/c$b;->y:Ljava/util/Collection;

    .line 21
    .line 22
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    iget-object v0, p0, LPh/d;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x0

    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-virtual {v0, v3, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    move v3, v2

    .line 40
    :cond_1
    iget-object v0, p0, LPh/d;->d:LYh/a;

    .line 41
    .line 42
    iget-object v2, p0, LPh/d;->e:LNh/a;

    .line 43
    .line 44
    if-eqz v3, :cond_4

    .line 45
    .line 46
    iget-object v3, p0, LPh/d;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    const-wide/16 v5, 0x0

    .line 53
    .line 54
    cmp-long v5, v3, v5

    .line 55
    .line 56
    if-eqz v5, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0, v0, v1}, LIh/c$b;->r(LYh/a;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const-wide v5, 0x7fffffffffffffffL

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    cmp-long v1, v3, v5

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    iget-object v1, p0, LPh/d;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 71
    .line 72
    const-wide/16 v3, -0x1

    .line 73
    .line 74
    invoke-virtual {v1, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 75
    .line 76
    .line 77
    :cond_2
    iget-object v1, p0, LPh/d;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 78
    .line 79
    const/4 v3, -0x1

    .line 80
    invoke-virtual {v1, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-nez v1, :cond_5

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_3
    invoke-virtual {p0}, LIh/c$b;->cancel()V

    .line 88
    .line 89
    .line 90
    new-instance p0, LBh/c;

    .line 91
    .line 92
    const-string v1, "Could not emit value due to lack of requests"

    .line 93
    .line 94
    invoke-direct {p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, p0}, LYh/a;->onError(Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_4
    invoke-virtual {v2, v1}, LNh/a;->offer(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, LPh/d;->t()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_5

    .line 109
    .line 110
    :goto_0
    return-void

    .line 111
    :cond_5
    invoke-static {v2, v0, p0, p0}, LQd/b;->f(LNh/a;LYh/a;LAh/b;LPh/d;)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 116
    throw v0

    .line 117
    :catchall_1
    move-exception v0

    .line 118
    invoke-static {v0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, LIh/c$b;->cancel()V

    .line 122
    .line 123
    .line 124
    iget-object p0, p0, LPh/d;->d:LYh/a;

    .line 125
    .line 126
    invoke-virtual {p0, v0}, LYh/a;->onError(Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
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
