.class public final LRe/T2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic b:LRe/k4;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:LRe/K2;


# direct methods
.method public constructor <init>(LRe/K2;Ljava/util/concurrent/atomic/AtomicReference;LRe/k4;Landroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/T2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    iput-object p3, p0, LRe/T2;->b:LRe/k4;

    .line 7
    .line 8
    iput-object p4, p0, LRe/T2;->c:Landroid/os/Bundle;

    .line 9
    .line 10
    iput-object p1, p0, LRe/T2;->d:LRe/K2;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LRe/T2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LRe/T2;->d:LRe/K2;

    .line 5
    .line 6
    iget-object v2, v1, LRe/K2;->d:LRe/U;

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 15
    .line 16
    const-string v2, "Failed to get trigger URIs; not connected to service"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    .line 20
    .line 21
    :try_start_1
    iget-object p0, p0, LRe/T2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 24
    .line 25
    .line 26
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    goto :goto_3

    .line 30
    :catchall_1
    move-exception v1

    .line 31
    goto :goto_2

    .line 32
    :catch_0
    move-exception v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    :try_start_2
    iget-object v1, p0, LRe/T2;->b:LRe/k4;

    .line 35
    .line 36
    iget-object v3, p0, LRe/T2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 37
    .line 38
    iget-object v4, p0, LRe/T2;->c:Landroid/os/Bundle;

    .line 39
    .line 40
    invoke-interface {v2, v1, v4}, LRe/U;->C(LRe/k4;Landroid/os/Bundle;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v3, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, LRe/T2;->d:LRe/K2;

    .line 48
    .line 49
    invoke-virtual {v1}, LRe/K2;->A()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    .line 51
    .line 52
    :try_start_3
    iget-object p0, p0, LRe/T2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :goto_0
    :try_start_4
    iget-object v2, p0, LRe/T2;->d:LRe/K2;

    .line 59
    .line 60
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 65
    .line 66
    const-string v3, "Failed to get trigger URIs; remote exception"

    .line 67
    .line 68
    invoke-virtual {v2, v1, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 69
    .line 70
    .line 71
    :try_start_5
    iget-object p0, p0, LRe/T2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 74
    .line 75
    .line 76
    :goto_1
    monitor-exit v0

    .line 77
    return-void

    .line 78
    :goto_2
    iget-object p0, p0, LRe/T2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 79
    .line 80
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 81
    .line 82
    .line 83
    throw v1

    .line 84
    :goto_3
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 85
    throw p0
.end method
