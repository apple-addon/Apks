.class public Lr7/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/L;


# instance fields
.field public a:Lr7/L;

.field public b:Z

.field public final c:Lr7/G;

.field public d:Ls7/j;

.field public e:I

.field public f:Z


# direct methods
.method public constructor <init>(Lr7/L;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lr7/G;

    .line 5
    .line 6
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lr7/E;->c:Lr7/G;

    .line 10
    .line 11
    const v0, 0x7fffffff

    .line 12
    .line 13
    .line 14
    iput v0, p0, Lr7/E;->e:I

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lr7/E;->m(Lr7/L;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic d(Lr7/E;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lr7/E;->r()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lr7/E;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lr7/E;->r()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public J()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/E;->c:Lr7/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/G;->w()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lr7/E;->b:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    return v0
.end method

.method public end()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lr7/E;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lr7/E;->getServer()Lr7/y;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lr7/D;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lr7/D;-><init>(Lr7/E;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Lr7/E;->c:Lr7/G;

    .line 29
    .line 30
    monitor-enter v0

    .line 31
    :try_start_0
    iget-object v1, p0, Lr7/E;->c:Lr7/G;

    .line 32
    .line 33
    invoke-virtual {v1}, Lr7/G;->w()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    iput-boolean v1, p0, Lr7/E;->f:Z

    .line 41
    .line 42
    monitor-exit v0

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception v1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    iget-object v0, p0, Lr7/E;->a:Lr7/L;

    .line 48
    .line 49
    invoke-interface {v0}, Lr7/L;->end()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    throw v1
.end method

.method public f(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lr7/E;->b:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lr7/E;->r()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getClosedCallback()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/E;->a:Lr7/L;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/L;->getClosedCallback()Ls7/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/E;->a:Lr7/L;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/L;->getServer()Lr7/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getWriteableCallback()Ls7/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/E;->d:Ls7/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Lr7/L;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/E;->a:Lr7/L;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()I
    .locals 1

    .line 1
    iget v0, p0, Lr7/E;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/E;->a:Lr7/L;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/L;->isOpen()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lr7/E;->c:Lr7/G;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lr7/E;->c:Lr7/G;

    .line 5
    .line 6
    invoke-virtual {v1}, Lr7/G;->P()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    iget v2, p0, Lr7/E;->e:I

    .line 11
    .line 12
    if-ge v1, v2, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    monitor-exit v0

    .line 18
    return v1

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v1
.end method

.method public k(Lr7/G;)V
    .locals 0

    .line 1
    return-void
.end method

.method public l()I
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/E;->c:Lr7/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/G;->P()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m(Lr7/L;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lr7/E;->a:Lr7/L;

    .line 2
    .line 3
    new-instance v0, Lr7/C;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lr7/C;-><init>(Lr7/E;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public q(I)V
    .locals 0

    .line 1
    iput p1, p0, Lr7/E;->e:I

    .line 2
    .line 3
    return-void
.end method

.method public final r()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lr7/E;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lr7/E;->c:Lr7/G;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lr7/E;->a:Lr7/L;

    .line 10
    .line 11
    iget-object v2, p0, Lr7/E;->c:Lr7/G;

    .line 12
    .line 13
    invoke-interface {v1, v2}, Lr7/L;->write(Lr7/G;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lr7/E;->c:Lr7/G;

    .line 17
    .line 18
    invoke-virtual {v1}, Lr7/G;->x()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget-boolean v0, p0, Lr7/E;->f:Z

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lr7/E;->a:Lr7/L;

    .line 30
    .line 31
    invoke-interface {v0}, Lr7/L;->end()V

    .line 32
    .line 33
    .line 34
    :cond_1
    if-eqz v1, :cond_2

    .line 35
    .line 36
    iget-object v0, p0, Lr7/E;->d:Ls7/j;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-interface {v0}, Ls7/j;->a()V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void

    .line 44
    :catchall_0
    move-exception v1

    .line 45
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw v1
.end method

.method public setClosedCallback(Ls7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/E;->a:Lr7/L;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setWriteableCallback(Ls7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/E;->d:Ls7/j;

    .line 2
    .line 3
    return-void
.end method

.method public write(Lr7/G;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lr7/E;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lr7/E;->c:Lr7/G;

    .line 16
    .line 17
    monitor-enter v0

    .line 18
    :try_start_0
    iget-object v1, p0, Lr7/E;->c:Lr7/G;

    .line 19
    .line 20
    invoke-virtual {v1}, Lr7/G;->P()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iget v2, p0, Lr7/E;->e:I

    .line 25
    .line 26
    if-lt v1, v2, :cond_0

    .line 27
    .line 28
    monitor-exit v0

    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p0, p1}, Lr7/E;->k(Lr7/G;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lr7/E;->c:Lr7/G;

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Lr7/G;->j(Lr7/G;)V

    .line 38
    .line 39
    .line 40
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    invoke-virtual {p0}, Lr7/E;->getServer()Lr7/y;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v0, Lr7/B;

    .line 46
    .line 47
    invoke-direct {v0, p0}, Lr7/B;-><init>(Lr7/E;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    throw p1

    .line 56
    :cond_1
    invoke-virtual {p0, p1}, Lr7/E;->k(Lr7/G;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lr7/E;->J()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_2

    .line 64
    .line 65
    iget-object v0, p0, Lr7/E;->a:Lr7/L;

    .line 66
    .line 67
    invoke-interface {v0, p1}, Lr7/L;->write(Lr7/G;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    iget-object v0, p0, Lr7/E;->c:Lr7/G;

    .line 71
    .line 72
    monitor-enter v0

    .line 73
    :try_start_2
    iget-object v1, p0, Lr7/E;->c:Lr7/G;

    .line 74
    .line 75
    invoke-virtual {p1, v1}, Lr7/G;->j(Lr7/G;)V

    .line 76
    .line 77
    .line 78
    monitor-exit v0

    .line 79
    return-void

    .line 80
    :catchall_1
    move-exception p1

    .line 81
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 82
    throw p1
.end method
