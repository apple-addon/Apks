.class public final Lle/s;
.super Lle/c0;
.source "MusicApp"


# instance fields
.field public final f:LF/b;

.field public final g:Lle/e;


# direct methods
.method public constructor <init>(Lle/g;Lle/e;Lje/e;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p3}, Lle/c0;-><init>(Lle/g;Lje/e;)V

    .line 2
    .line 3
    .line 4
    new-instance p3, LF/b;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p3, v0}, LF/b;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object p3, p0, Lle/s;->f:LF/b;

    .line 11
    .line 12
    iput-object p2, p0, Lle/s;->g:Lle/e;

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lle/g;->L(Lle/s;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lle/s;->f:LF/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LF/b;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lle/s;->g:Lle/e;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lle/e;->e(Lle/s;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lle/c0;->b:Z

    .line 3
    .line 4
    iget-object v0, p0, Lle/s;->f:LF/b;

    .line 5
    .line 6
    invoke-virtual {v0}, LF/b;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lle/s;->g:Lle/e;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Lle/e;->e(Lle/s;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final g()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lle/c0;->b:Z

    .line 3
    .line 4
    iget-object v0, p0, Lle/s;->g:Lle/e;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget-object v1, Lle/e;->T:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter v1

    .line 12
    :try_start_0
    iget-object v2, v0, Lle/e;->l:Lle/s;

    .line 13
    .line 14
    if-ne v2, p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    iput-object p0, v0, Lle/e;->l:Lle/s;

    .line 18
    .line 19
    iget-object p0, v0, Lle/e;->x:LF/b;

    .line 20
    .line 21
    invoke-virtual {p0}, LF/b;->clear()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit v1

    .line 28
    return-void

    .line 29
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p0
.end method
