.class public final synthetic LRe/R2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/K2;

.field public synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public synthetic c:LRe/k4;

.field public synthetic d:LRe/U3;


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LRe/R2;->a:LRe/K2;

    .line 2
    .line 3
    iget-object v1, p0, LRe/R2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    iget-object v2, p0, LRe/R2;->c:LRe/k4;

    .line 6
    .line 7
    iget-object p0, p0, LRe/R2;->d:LRe/U3;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    iget-object v3, v0, LRe/K2;->d:LRe/U;

    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 19
    .line 20
    const-string v2, "[sgtm] Failed to get upload batches; not connected to service"

    .line 21
    .line 22
    invoke-virtual {p0, v2}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    goto :goto_2

    .line 29
    :catch_0
    move-exception p0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    :try_start_2
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    new-instance v4, LRe/X2;

    .line 35
    .line 36
    invoke-direct {v4, v0, v1}, LRe/X2;-><init>(LRe/K2;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v3, v2, p0, v4}, LRe/U;->G3(LRe/k4;LRe/U3;LRe/a0;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, LRe/K2;->A()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :goto_0
    :try_start_3
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 51
    .line 52
    const-string v2, "[sgtm] Failed to get upload batches; remote exception"

    .line 53
    .line 54
    invoke-virtual {v0, p0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 58
    .line 59
    .line 60
    :goto_1
    monitor-exit v1

    .line 61
    return-void

    .line 62
    :goto_2
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 63
    throw p0
.end method
