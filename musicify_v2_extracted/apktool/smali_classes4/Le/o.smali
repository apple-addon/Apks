.class public final LLe/o;
.super LLe/w;
.source "MusicApp"


# instance fields
.field public final h0:LLe/n;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lle/y;Lle/y;Lne/d;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LLe/w;-><init>(Landroid/content/Context;Landroid/os/Looper;Lle/y;Lle/y;Lne/d;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LLe/n;

    .line 5
    .line 6
    iget-object p2, p0, LLe/w;->g0:LLe/v;

    .line 7
    .line 8
    invoke-direct {p1, p2}, LLe/n;-><init>(LLe/v;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LLe/o;->h0:LLe/n;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final F()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final I(Lle/h$a;LPe/i;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LLe/o;->h0:LLe/n;

    .line 2
    .line 3
    iget-object v0, p0, LLe/n;->a:LLe/v;

    .line 4
    .line 5
    iget-object v0, v0, LLe/v;->a:LLe/w;

    .line 6
    .line 7
    invoke-virtual {v0}, Lne/b;->r()V

    .line 8
    .line 9
    .line 10
    const-string v0, "Invalid null listener key"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LLe/n;->d:Ljava/util/HashMap;

    .line 16
    .line 17
    monitor-enter v1

    .line 18
    :try_start_0
    iget-object v0, p0, LLe/n;->d:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    move-object v7, p1

    .line 25
    check-cast v7, LLe/k;

    .line 26
    .line 27
    if-eqz v7, :cond_0

    .line 28
    .line 29
    monitor-enter v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    :try_start_1
    iget-object p1, v7, LLe/k;->g:Lle/h;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-object v0, p1, Lle/h;->b:Ljava/lang/Object;

    .line 34
    .line 35
    iput-object v0, p1, Lle/h;->c:Lle/h$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 36
    .line 37
    :try_start_2
    monitor-exit v7

    .line 38
    iget-object p0, p0, LLe/n;->a:LLe/v;

    .line 39
    .line 40
    invoke-virtual {p0}, LLe/v;->a()LLe/h;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    new-instance v2, LLe/s;

    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v3, 0x2

    .line 49
    const/4 v4, 0x0

    .line 50
    move-object v8, p2

    .line 51
    invoke-direct/range {v2 .. v8}, LLe/s;-><init>(ILLe/q;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Landroid/os/IBinder;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p0, v2}, LLe/h;->A1(LLe/s;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    move-object p0, v0

    .line 60
    goto :goto_1

    .line 61
    :catchall_1
    move-exception v0

    .line 62
    move-object p0, v0

    .line 63
    :try_start_3
    monitor-exit v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 64
    :try_start_4
    throw p0

    .line 65
    :cond_0
    :goto_0
    monitor-exit v1

    .line 66
    return-void

    .line 67
    :goto_1
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 68
    throw p0
.end method

.method public final j()V
    .locals 2

    .line 1
    iget-object v0, p0, LLe/o;->h0:LLe/n;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lne/b;->k()Z

    .line 5
    .line 6
    .line 7
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    :try_start_1
    iget-object v1, p0, LLe/o;->h0:LLe/n;

    .line 11
    .line 12
    invoke-virtual {v1}, LLe/n;->b()V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LLe/o;->h0:LLe/n;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :catch_0
    :cond_0
    :goto_0
    :try_start_2
    invoke-super {p0}, Lne/b;->j()V

    .line 24
    .line 25
    .line 26
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    throw p0
.end method
