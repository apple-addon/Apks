.class public final LR3/G;
.super LR3/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/G$b;
    }
.end annotation


# instance fields
.field public final h:LF3/f$a;

.field public final i:LA6/k;

.field public final j:Landroidx/media3/exoplayer/drm/k;

.field public final k:LV3/i;

.field public final l:I

.field public final m:Lz3/r;

.field public n:Z

.field public o:J

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:LF3/C;

.field public t:Lz3/w;


# direct methods
.method public constructor <init>(Lz3/w;LF3/f$a;LA6/k;Landroidx/media3/exoplayer/drm/k;LV3/i;ILz3/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LR3/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/G;->t:Lz3/w;

    .line 5
    .line 6
    iput-object p2, p0, LR3/G;->h:LF3/f$a;

    .line 7
    .line 8
    iput-object p3, p0, LR3/G;->i:LA6/k;

    .line 9
    .line 10
    iput-object p4, p0, LR3/G;->j:Landroidx/media3/exoplayer/drm/k;

    .line 11
    .line 12
    iput-object p5, p0, LR3/G;->k:LV3/i;

    .line 13
    .line 14
    iput p6, p0, LR3/G;->l:I

    .line 15
    .line 16
    iput-object p7, p0, LR3/G;->m:Lz3/r;

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    iput-boolean p1, p0, LR3/G;->n:Z

    .line 20
    .line 21
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    iput-wide p1, p0, LR3/G;->o:J

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final declared-synchronized b()Lz3/w;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LR3/G;->t:Lz3/w;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public final g(Lz3/w;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, LR3/G;->b()Lz3/w;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lz3/w;->b:Lz3/w$g;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object p1, p1, Lz3/w;->b:Lz3/w$g;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object v0, p1, Lz3/w$g;->a:Landroid/net/Uri;

    .line 15
    .line 16
    iget-object v1, p0, Lz3/w$g;->a:Landroid/net/Uri;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-wide v0, p1, Lz3/w$g;->h:J

    .line 25
    .line 26
    iget-wide v2, p0, Lz3/w$g;->h:J

    .line 27
    .line 28
    cmp-long v0, v0, v2

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    iget-object p1, p1, Lz3/w$g;->f:Ljava/lang/String;

    .line 33
    .line 34
    iget-object p0, p0, Lz3/w$g;->f:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p1, p0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_0

    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_0
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public final h(LR3/v$b;LV3/b;J)LR3/u;
    .locals 16

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v1, v8, LR3/G;->h:LF3/f$a;

    .line 6
    .line 7
    invoke-interface {v1}, LF3/f$a;->createDataSource()LF3/f;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v1, v8, LR3/G;->s:LF3/C;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v2, v1}, LF3/f;->a(LF3/C;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {v8}, LR3/G;->b()Lz3/w;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v1, v1, Lz3/w;->b:Lz3/w$g;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    new-instance v3, LR3/F;

    .line 28
    .line 29
    iget-object v4, v8, LR3/a;->g:LJ3/R0;

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    move-object v4, v3

    .line 35
    new-instance v3, LR3/c;

    .line 36
    .line 37
    iget-object v5, v8, LR3/G;->i:LA6/k;

    .line 38
    .line 39
    iget-object v5, v5, LA6/k;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v5, LZ3/r;

    .line 42
    .line 43
    invoke-direct {v3, v5}, LR3/c;-><init>(LZ3/r;)V

    .line 44
    .line 45
    .line 46
    new-instance v5, Landroidx/media3/exoplayer/drm/j$a;

    .line 47
    .line 48
    iget-object v6, v8, LR3/a;->d:Landroidx/media3/exoplayer/drm/j$a;

    .line 49
    .line 50
    iget-object v6, v6, Landroidx/media3/exoplayer/drm/j$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    invoke-direct {v5, v6, v7, v0}, Landroidx/media3/exoplayer/drm/j$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 54
    .line 55
    .line 56
    new-instance v6, LR3/z$a;

    .line 57
    .line 58
    iget-object v9, v8, LR3/a;->c:LR3/z$a;

    .line 59
    .line 60
    iget-object v9, v9, LR3/z$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 61
    .line 62
    invoke-direct {v6, v9, v7, v0}, LR3/z$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 63
    .line 64
    .line 65
    iget-wide v9, v1, Lz3/w$g;->h:J

    .line 66
    .line 67
    invoke-static {v9, v10}, LC3/d0;->N(J)J

    .line 68
    .line 69
    .line 70
    move-result-wide v13

    .line 71
    iget v11, v8, LR3/G;->l:I

    .line 72
    .line 73
    iget-object v12, v8, LR3/G;->m:Lz3/r;

    .line 74
    .line 75
    iget-object v0, v1, Lz3/w$g;->a:Landroid/net/Uri;

    .line 76
    .line 77
    move-object v7, v0

    .line 78
    move-object v0, v4

    .line 79
    iget-object v4, v8, LR3/G;->j:Landroidx/media3/exoplayer/drm/k;

    .line 80
    .line 81
    move-object v9, v7

    .line 82
    move-object v7, v6

    .line 83
    iget-object v6, v8, LR3/G;->k:LV3/i;

    .line 84
    .line 85
    iget-object v10, v1, Lz3/w$g;->f:Ljava/lang/String;

    .line 86
    .line 87
    const/4 v15, 0x0

    .line 88
    move-object v1, v9

    .line 89
    move-object/from16 v9, p2

    .line 90
    .line 91
    invoke-direct/range {v0 .. v15}, LR3/F;-><init>(Landroid/net/Uri;LF3/f;LR3/c;Landroidx/media3/exoplayer/drm/k;Landroidx/media3/exoplayer/drm/j$a;LV3/i;LR3/z$a;LR3/G;LV3/b;Ljava/lang/String;ILz3/r;JLW3/a;)V

    .line 92
    .line 93
    .line 94
    return-object v0
.end method

.method public final declared-synchronized i(Lz3/w;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, LR3/G;->t:Lz3/w;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public final j(LR3/u;)V
    .locals 6

    .line 1
    check-cast p1, LR3/F;

    .line 2
    .line 3
    iget-boolean p0, p1, LR3/F;->a0:Z

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    iget-object p0, p1, LR3/F;->X:[LR3/I;

    .line 9
    .line 10
    array-length v1, p0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    .line 14
    aget-object v3, p0, v2

    .line 15
    .line 16
    invoke-virtual {v3}, LR3/I;->j()V

    .line 17
    .line 18
    .line 19
    iget-object v4, v3, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    iget-object v5, v3, LR3/I;->e:Landroidx/media3/exoplayer/drm/j$a;

    .line 24
    .line 25
    invoke-interface {v4, v5}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, v3, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 29
    .line 30
    iput-object v0, v3, LR3/I;->g:Lz3/r;

    .line 31
    .line 32
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object p0, p1, LR3/F;->y:LV3/j;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LV3/j;->c(LV3/j$e;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p1, LR3/F;->T:Landroid/os/Handler;

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p1, LR3/F;->U:LR3/u$a;

    .line 46
    .line 47
    const/4 p0, 0x1

    .line 48
    iput-boolean p0, p1, LR3/F;->t0:Z

    .line 49
    .line 50
    return-void
.end method

.method public final maybeThrowSourceInfoRefreshError()V
    .locals 0

    .line 1
    return-void
.end method

.method public final r(LF3/C;)V
    .locals 2

    .line 1
    iput-object p1, p0, LR3/G;->s:LF3/C;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LR3/a;->g:LJ3/R0;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LR3/G;->j:Landroidx/media3/exoplayer/drm/k;

    .line 16
    .line 17
    invoke-interface {v1, p1, v0}, Landroidx/media3/exoplayer/drm/k;->d(Landroid/os/Looper;LJ3/R0;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/k;->prepare()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, LR3/G;->u()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final t()V
    .locals 0

    .line 1
    iget-object p0, p0, LR3/G;->j:Landroidx/media3/exoplayer/drm/k;

    .line 2
    .line 3
    invoke-interface {p0}, Landroidx/media3/exoplayer/drm/k;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final u()V
    .locals 6

    .line 1
    new-instance v0, LR3/M;

    .line 2
    .line 3
    iget-wide v1, p0, LR3/G;->o:J

    .line 4
    .line 5
    iget-boolean v3, p0, LR3/G;->p:Z

    .line 6
    .line 7
    iget-boolean v4, p0, LR3/G;->q:Z

    .line 8
    .line 9
    invoke-virtual {p0}, LR3/G;->b()Lz3/w;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-direct/range {v0 .. v5}, LR3/M;-><init>(JZZLz3/w;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v1, p0, LR3/G;->n:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    new-instance v1, LR3/G$a;

    .line 21
    .line 22
    invoke-direct {v1, v0}, LR3/o;-><init>(Lz3/M;)V

    .line 23
    .line 24
    .line 25
    move-object v0, v1

    .line 26
    :cond_0
    invoke-virtual {p0, v0}, LR3/a;->s(Lz3/M;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final v(JLZ3/F;Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LR3/G;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p3}, LZ3/F;->a()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p3}, LZ3/F;->a()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    xor-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    iput-boolean v0, p0, LR3/G;->r:Z

    .line 19
    .line 20
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    cmp-long v0, p1, v0

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-wide p1, p0, LR3/G;->o:J

    .line 30
    .line 31
    :cond_1
    invoke-interface {p3}, LZ3/F;->isSeekable()Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    iget-boolean v0, p0, LR3/G;->n:Z

    .line 36
    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    iget-wide v0, p0, LR3/G;->o:J

    .line 40
    .line 41
    cmp-long v0, v0, p1

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    iget-boolean v0, p0, LR3/G;->p:Z

    .line 46
    .line 47
    if-ne v0, p3, :cond_2

    .line 48
    .line 49
    iget-boolean v0, p0, LR3/G;->q:Z

    .line 50
    .line 51
    if-ne v0, p4, :cond_2

    .line 52
    .line 53
    :goto_0
    return-void

    .line 54
    :cond_2
    iput-wide p1, p0, LR3/G;->o:J

    .line 55
    .line 56
    iput-boolean p3, p0, LR3/G;->p:Z

    .line 57
    .line 58
    iput-boolean p4, p0, LR3/G;->q:Z

    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    iput-boolean p1, p0, LR3/G;->n:Z

    .line 62
    .line 63
    invoke-virtual {p0}, LR3/G;->u()V

    .line 64
    .line 65
    .line 66
    return-void
.end method
