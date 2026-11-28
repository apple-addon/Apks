.class public final LJ4/k;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/k$b;,
        LJ4/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LF/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/a<",
            "TT;",
            "LJ4/q2$e;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LF/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/a<",
            "LJ4/q2$e;",
            "LJ4/k$b<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final d:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LJ4/G2;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LJ4/G2;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF/a;

    .line 5
    .line 6
    invoke-direct {v0}, LF/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LJ4/k;->b:LF/a;

    .line 10
    .line 11
    new-instance v0, LF/a;

    .line 12
    .line 13
    invoke-direct {v0}, LF/a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LJ4/k;->c:LF/a;

    .line 17
    .line 18
    new-instance v0, Ljava/lang/Object;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 24
    .line 25
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 26
    .line 27
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, LJ4/k;->d:Ljava/lang/ref/WeakReference;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LJ4/q2$e;LJ4/s4;Lz3/F$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "LJ4/q2$e;",
            "LJ4/s4;",
            "Lz3/F$a;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, LJ4/k;->b:LF/a;

    .line 11
    .line 12
    invoke-virtual {v1, p1, p2}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 16
    .line 17
    new-instance v1, LJ4/k$b;

    .line 18
    .line 19
    new-instance v2, LJ4/q4;

    .line 20
    .line 21
    invoke-direct {v2}, LJ4/q4;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-direct {v1, p1, v2, p3, p4}, LJ4/k$b;-><init>(Ljava/lang/Object;LJ4/q4;LJ4/s4;Lz3/F$a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p2, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 34
    .line 35
    invoke-virtual {p0, v1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, LJ4/k$b;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    iput-object p3, p0, LJ4/k$b;->d:LJ4/s4;

    .line 45
    .line 46
    iput-object p4, p0, LJ4/k$b;->e:Lz3/F$a;

    .line 47
    .line 48
    :goto_0
    monitor-exit v0

    .line 49
    return-void

    .line 50
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    throw p0
.end method

.method public final b(LJ4/q2$e;ILJ4/k$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LJ4/k$b;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, LJ4/k$b;->h:Lz3/F$a;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v1, Lz3/q$a;

    .line 20
    .line 21
    invoke-direct {v1}, Lz3/q$a;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object p1, p1, Lz3/F$a;->a:Lz3/q;

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Lz3/q$a;->b(Lz3/q;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p2}, Lz3/q$a;->a(I)V

    .line 30
    .line 31
    .line 32
    new-instance p1, Lz3/F$a;

    .line 33
    .line 34
    invoke-virtual {v1}, Lz3/q$a;->d()Lz3/q;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-direct {p1, p2}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, LJ4/k$b;->h:Lz3/F$a;

    .line 42
    .line 43
    iget-object p0, p0, LJ4/k$b;->c:Ljava/util/ArrayDeque;

    .line 44
    .line 45
    invoke-virtual {p0, p3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    :goto_0
    monitor-exit v0

    .line 52
    return-void

    .line 53
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    throw p0
.end method

.method public final c(LJ4/k$b;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/k$b<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/k;->d:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ4/G2;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    new-instance v6, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    const/4 v7, 0x1

    .line 15
    invoke-direct {v6, v7}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    const/4 v8, 0x0

    .line 25
    invoke-virtual {v6, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p1, LJ4/k$b;->c:Ljava/util/ArrayDeque;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    move-object v3, v1

    .line 35
    check-cast v3, LJ4/k$a;

    .line 36
    .line 37
    if-nez v3, :cond_1

    .line 38
    .line 39
    iput-boolean v8, p1, LJ4/k$b;->g:Z

    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    new-instance v4, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 43
    .line 44
    invoke-direct {v4, v7}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p1, LJ4/k$b;->a:Ljava/lang/Object;

    .line 48
    .line 49
    invoke-virtual {p0, v1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    new-instance v1, LJ4/i;

    .line 54
    .line 55
    move-object v2, p0

    .line 56
    move-object v5, p1

    .line 57
    invoke-direct/range {v1 .. v6}, LJ4/i;-><init>(LJ4/k;LJ4/k$a;Ljava/util/concurrent/atomic/AtomicBoolean;LJ4/k$b;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 58
    .line 59
    .line 60
    new-instance p0, LJ4/A2;

    .line 61
    .line 62
    invoke-direct {p0, v0, v9, v1}, LJ4/A2;-><init>(LJ4/G2;LJ4/q2$e;Ljava/lang/Runnable;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 66
    .line 67
    invoke-static {p1, p0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v4, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 71
    .line 72
    .line 73
    move-object p0, v2

    .line 74
    move-object p1, v5

    .line 75
    goto :goto_0

    .line 76
    :cond_2
    :goto_1
    return-void
.end method

.method public final d(LJ4/q2$e;)V
    .locals 5

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LJ4/k$b;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v2, v1, LJ4/k$b;->h:Lz3/F$a;

    .line 19
    .line 20
    sget-object v3, Lz3/F$a;->b:Lz3/F$a;

    .line 21
    .line 22
    iput-object v3, v1, LJ4/k$b;->h:Lz3/F$a;

    .line 23
    .line 24
    iget-object v3, v1, LJ4/k$b;->c:Ljava/util/ArrayDeque;

    .line 25
    .line 26
    new-instance v4, LJ4/h;

    .line 27
    .line 28
    invoke-direct {v4, p0, p1, v2}, LJ4/h;-><init>(LJ4/k;LJ4/q2$e;Lz3/F$a;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3, v4}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-boolean p1, v1, LJ4/k$b;->g:Z

    .line 35
    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    monitor-exit v0

    .line 39
    return-void

    .line 40
    :cond_1
    const/4 p1, 0x1

    .line 41
    iput-boolean p1, v1, LJ4/k$b;->g:Z

    .line 42
    .line 43
    invoke-virtual {p0, v1}, LJ4/k;->c(LJ4/k$b;)V

    .line 44
    .line 45
    .line 46
    monitor-exit v0

    .line 47
    return-void

    .line 48
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    throw p0
.end method

.method public final e(LJ4/q2$e;)Lz3/F$a;
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LJ4/k$b;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, LJ4/k$b;->e:Lz3/F$a;

    .line 15
    .line 16
    monitor-exit v0

    .line 17
    return-object p0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    monitor-exit v0

    .line 21
    const/4 p0, 0x0

    .line 22
    return-object p0

    .line 23
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw p0
.end method

.method public final f()LUf/E;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/E<",
            "LJ4/q2$e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->b:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0}, LF/a;->values()Ljava/util/Collection;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    monitor-exit v0

    .line 15
    return-object p0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw p0
.end method

.method public final g(Ljava/lang/Object;)LJ4/q2$e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "LJ4/q2$e;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->b:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LJ4/q2$e;

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-object p0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw p0
.end method

.method public final h(LJ4/q2$e;)Lz3/D;
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LJ4/k$b;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-object p1

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    monitor-exit v0

    .line 20
    return-object p1

    .line 21
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p0
.end method

.method public final i(LJ4/q2$e;)LJ4/m4;
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LJ4/k$b;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    monitor-exit v0

    .line 16
    return-object p0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    monitor-exit v0

    .line 20
    const/4 p0, 0x0

    .line 21
    return-object p0

    .line 22
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0
.end method

.method public final j(LJ4/q2$e;)LJ4/q4;
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LJ4/k$b;

    .line 11
    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, LJ4/k$b;->b:LJ4/q4;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p0
.end method

.method public final k(LJ4/q2$e;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    :goto_0
    monitor-exit v0

    .line 16
    return p0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p0
.end method

.method public final l(LJ4/q2$e;I)Z
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, LJ4/k$b;

    .line 11
    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    iget-object p0, p0, LJ4/k;->d:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, LJ4/G2;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p1, LJ4/k$b;->e:Lz3/F$a;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Lz3/F$a;->a(I)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    iget-object p0, p0, LJ4/G2;->t:LJ4/n4;

    .line 34
    .line 35
    invoke-virtual {p0}, LJ4/n4;->L()Lz3/F$a;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0, p2}, Lz3/F$a;->a(I)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_0

    .line 44
    .line 45
    const/4 p0, 0x1

    .line 46
    return p0

    .line 47
    :cond_0
    const/4 p0, 0x0

    .line 48
    return p0

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw p0
.end method

.method public final m(LJ4/q2$e;I)Z
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LJ4/k$b;

    .line 11
    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    if-eqz p0, :cond_3

    .line 14
    .line 15
    iget-object p0, p0, LJ4/k$b;->d:LJ4/s4;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    const/4 v0, 0x1

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    move v1, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v1, p1

    .line 27
    :goto_0
    const-string v2, "Use contains(Command) for custom command"

    .line 28
    .line 29
    invoke-static {v2, v1}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LJ4/s4;->a:LUf/L;

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, LJ4/r4;

    .line 49
    .line 50
    iget v1, v1, LJ4/r4;->a:I

    .line 51
    .line 52
    if-ne v1, p2, :cond_1

    .line 53
    .line 54
    move p1, v0

    .line 55
    :cond_2
    if-eqz p1, :cond_3

    .line 56
    .line 57
    const/4 p0, 0x1

    .line 58
    return p0

    .line 59
    :cond_3
    const/4 p0, 0x0

    .line 60
    return p0

    .line 61
    :catchall_0
    move-exception p0

    .line 62
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    throw p0
.end method

.method public final n(LJ4/q2$e;LJ4/r4;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LJ4/k$b;

    .line 11
    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, LJ4/k$b;->d:LJ4/s4;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, LJ4/s4;->a:LUf/L;

    .line 24
    .line 25
    invoke-virtual {p0, p2}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_0

    .line 30
    .line 31
    iget-object p0, p2, LJ4/r4;->b:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {p0}, LJ4/f;->n(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    :cond_0
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    return p0

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    throw p0
.end method

.method public final o(LJ4/q2$e;)V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LJ4/k$b;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object v2, p0, LJ4/k;->b:LF/a;

    .line 19
    .line 20
    iget-object v3, v1, LJ4/k$b;->a:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-virtual {v2, v3}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    iget-object v0, v1, LJ4/k$b;->b:LJ4/q4;

    .line 27
    .line 28
    invoke-virtual {v0}, LJ4/q4;->c()V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, LJ4/k;->d:Ljava/lang/ref/WeakReference;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, LJ4/G2;

    .line 38
    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, LJ4/G2;->p()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object v0, p0, LJ4/G2;->l:Landroid/os/Handler;

    .line 49
    .line 50
    new-instance v1, LJ4/g;

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-direct {v1, p0, v2, p1}, LJ4/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    :goto_0
    return-void

    .line 60
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    throw p0
.end method

.method public final p(LJ4/q2$e;LJ4/s4;Lz3/F$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LJ4/k$b;

    .line 11
    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    iput-object p2, p0, LJ4/k$b;->d:LJ4/s4;

    .line 15
    .line 16
    iget-object p1, p0, LJ4/k$b;->f:Lz3/F$a;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iput-object p3, p0, LJ4/k$b;->f:Lz3/F$a;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iput-object p3, p0, LJ4/k$b;->e:Lz3/F$a;

    .line 26
    .line 27
    :cond_1
    :goto_0
    monitor-exit v0

    .line 28
    return-void

    .line 29
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p0
.end method
