.class public final Landroidx/media3/exoplayer/hls/HlsMediaSource;
.super LR3/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;
    }
.end annotation


# instance fields
.field public final h:LL3/d;

.field public final i:LL3/c;

.field public final j:Lcom/apple/android/music/library3/W;

.field public final k:Landroidx/media3/exoplayer/drm/k;

.field public final l:LV3/h;

.field public final m:Z

.field public final n:Z

.field public final o:I

.field public final p:LM3/b;

.field public final q:J

.field public r:Z

.field public s:Lz3/w$f;

.field public t:LF3/C;

.field public u:Lz3/w;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "media3.exoplayer.hls"

    .line 2
    .line 3
    invoke-static {v0}, Lz3/x;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lz3/w;LL3/c;LL3/d;Lcom/apple/android/music/library3/W;Landroidx/media3/exoplayer/drm/k;LV3/h;LM3/b;JZZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, LR3/a;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->u:Lz3/w;

    .line 3
    iget-object p1, p1, Lz3/w;->c:Lz3/w$f;

    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->s:Lz3/w$f;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->i:LL3/c;

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->h:LL3/d;

    .line 6
    iput-object p4, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->j:Lcom/apple/android/music/library3/W;

    .line 7
    iput-object p5, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->k:Landroidx/media3/exoplayer/drm/k;

    .line 8
    iput-object p6, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->l:LV3/h;

    .line 9
    iput-object p7, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->p:LM3/b;

    .line 10
    iput-wide p8, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->q:J

    .line 11
    iput-boolean p10, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->m:Z

    .line 12
    iput-boolean p11, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->n:Z

    .line 13
    iput p12, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->o:I

    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->r:Z

    return-void
.end method

.method public static u(LUf/E;J)LM3/d$c;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_2

    .line 8
    .line 9
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, LM3/d$c;

    .line 14
    .line 15
    iget-wide v3, v2, LM3/d$f;->e:J

    .line 16
    .line 17
    cmp-long v3, v3, p1

    .line 18
    .line 19
    if-gtz v3, :cond_0

    .line 20
    .line 21
    iget-boolean v4, v2, LM3/d$c;->x:Z

    .line 22
    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    move-object v0, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    if-lez v3, :cond_1

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    :goto_2
    return-object v0
.end method


# virtual methods
.method public final declared-synchronized b()Lz3/w;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->u:Lz3/w;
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
    invoke-virtual {p0}, Landroidx/media3/exoplayer/hls/HlsMediaSource;->b()Lz3/w;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object v0, p0, Lz3/w;->b:Lz3/w$g;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v1, p1, Lz3/w;->b:Lz3/w$g;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v2, v1, Lz3/w$g;->a:Landroid/net/Uri;

    .line 15
    .line 16
    iget-object v3, v0, Lz3/w$g;->a:Landroid/net/Uri;

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    iget-object v2, v1, Lz3/w$g;->e:Ljava/util/List;

    .line 25
    .line 26
    iget-object v3, v0, Lz3/w$g;->e:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v2, v3}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    iget-object v1, v1, Lz3/w$g;->c:Lz3/w$e;

    .line 35
    .line 36
    iget-object v0, v0, Lz3/w$g;->c:Lz3/w$e;

    .line 37
    .line 38
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    iget-object p0, p0, Lz3/w;->c:Lz3/w$f;

    .line 45
    .line 46
    iget-object p1, p1, Lz3/w;->c:Lz3/w$f;

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lz3/w$f;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_0

    .line 53
    .line 54
    const/4 p0, 0x1

    .line 55
    return p0

    .line 56
    :cond_0
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public final h(LR3/v$b;LV3/b;J)LR3/u;
    .locals 15

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    new-instance v8, LR3/z$a;

    .line 4
    .line 5
    iget-object v1, p0, LR3/a;->c:LR3/z$a;

    .line 6
    .line 7
    iget-object v1, v1, LR3/z$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v8, v1, v2, v0}, LR3/z$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 11
    .line 12
    .line 13
    new-instance v6, Landroidx/media3/exoplayer/drm/j$a;

    .line 14
    .line 15
    iget-object v1, p0, LR3/a;->d:Landroidx/media3/exoplayer/drm/j$a;

    .line 16
    .line 17
    iget-object v1, v1, Landroidx/media3/exoplayer/drm/j$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 18
    .line 19
    invoke-direct {v6, v1, v2, v0}, Landroidx/media3/exoplayer/drm/j$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, LL3/i;

    .line 23
    .line 24
    iget-object v4, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->t:LF3/C;

    .line 25
    .line 26
    iget-object v14, p0, LR3/a;->g:LJ3/R0;

    .line 27
    .line 28
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-boolean v12, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->n:Z

    .line 32
    .line 33
    iget v13, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->o:I

    .line 34
    .line 35
    iget-object v1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->h:LL3/d;

    .line 36
    .line 37
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->p:LM3/b;

    .line 38
    .line 39
    iget-object v3, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->i:LL3/c;

    .line 40
    .line 41
    iget-object v5, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->k:Landroidx/media3/exoplayer/drm/k;

    .line 42
    .line 43
    iget-object v7, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->l:LV3/h;

    .line 44
    .line 45
    iget-object v10, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->j:Lcom/apple/android/music/library3/W;

    .line 46
    .line 47
    iget-boolean v11, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->m:Z

    .line 48
    .line 49
    move-object/from16 v9, p2

    .line 50
    .line 51
    invoke-direct/range {v0 .. v14}, LL3/i;-><init>(LL3/d;LM3/b;LL3/c;LF3/C;Landroidx/media3/exoplayer/drm/k;Landroidx/media3/exoplayer/drm/j$a;LV3/h;LR3/z$a;LV3/b;Lcom/apple/android/music/library3/W;ZZILJ3/R0;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method public final declared-synchronized i(Lz3/w;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->u:Lz3/w;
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
    .locals 11

    .line 1
    check-cast p1, LL3/i;

    .line 2
    .line 3
    iget-object p0, p1, LL3/i;->b:LM3/b;

    .line 4
    .line 5
    iget-object p0, p0, LM3/b;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iget-object p0, p1, LL3/i;->W:[LL3/m;

    .line 11
    .line 12
    array-length v0, p0

    .line 13
    const/4 v1, 0x0

    .line 14
    move v2, v1

    .line 15
    :goto_0
    const/4 v3, 0x0

    .line 16
    if-ge v2, v0, :cond_2

    .line 17
    .line 18
    aget-object v4, p0, v2

    .line 19
    .line 20
    iget-boolean v5, v4, LL3/m;->g0:Z

    .line 21
    .line 22
    if-eqz v5, :cond_1

    .line 23
    .line 24
    iget-object v5, v4, LL3/m;->Y:[LL3/m$b;

    .line 25
    .line 26
    array-length v6, v5

    .line 27
    move v7, v1

    .line 28
    :goto_1
    if-ge v7, v6, :cond_1

    .line 29
    .line 30
    aget-object v8, v5, v7

    .line 31
    .line 32
    invoke-virtual {v8}, LR3/I;->j()V

    .line 33
    .line 34
    .line 35
    iget-object v9, v8, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 36
    .line 37
    if-eqz v9, :cond_0

    .line 38
    .line 39
    iget-object v10, v8, LR3/I;->e:Landroidx/media3/exoplayer/drm/j$a;

    .line 40
    .line 41
    invoke-interface {v9, v10}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 42
    .line 43
    .line 44
    iput-object v3, v8, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 45
    .line 46
    iput-object v3, v8, LR3/I;->g:Lz3/r;

    .line 47
    .line 48
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    iget-object v5, v4, LL3/m;->d:LL3/f;

    .line 52
    .line 53
    iget-object v6, v5, LL3/f;->r:LU3/q;

    .line 54
    .line 55
    invoke-interface {v6}, LU3/q;->getSelectedIndexInTrackGroup()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    iget-object v7, v5, LL3/f;->e:[LM3/m;

    .line 60
    .line 61
    aget-object v6, v7, v6

    .line 62
    .line 63
    invoke-virtual {v6}, LM3/m;->c()Landroid/net/Uri;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    iget-object v7, v5, LL3/f;->g:LM3/b;

    .line 68
    .line 69
    invoke-virtual {v7, v6}, LM3/b;->b(Landroid/net/Uri;)V

    .line 70
    .line 71
    .line 72
    iput-object v3, v5, LL3/f;->n:LR3/b;

    .line 73
    .line 74
    iget-object v5, v4, LL3/m;->l:LV3/j;

    .line 75
    .line 76
    invoke-virtual {v5, v4}, LV3/j;->c(LV3/j$e;)V

    .line 77
    .line 78
    .line 79
    iget-object v5, v4, LL3/m;->U:Landroid/os/Handler;

    .line 80
    .line 81
    invoke-virtual {v5, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    const/4 v3, 0x1

    .line 85
    iput-boolean v3, v4, LL3/m;->k0:Z

    .line 86
    .line 87
    iget-object v3, v4, LL3/m;->V:Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 90
    .line 91
    .line 92
    add-int/lit8 v2, v2, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    iput-boolean v1, p1, LL3/i;->b0:Z

    .line 96
    .line 97
    iput-object v3, p1, LL3/i;->T:LR3/u$a;

    .line 98
    .line 99
    return-void
.end method

.method public final maybeThrowSourceInfoRefreshError()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->p:LM3/b;

    .line 2
    .line 3
    iget-object v0, p0, LM3/b;->g:LV3/j;

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v1, v0, LV3/j;->c:Ljava/io/IOException;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    iget-object v0, v0, LV3/j;->b:LV3/j$c;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object v1, v0, LV3/j$c;->e:Ljava/io/IOException;

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    iget v2, v0, LV3/j$c;->f:I

    .line 20
    .line 21
    iget v0, v0, LV3/j$c;->a:I

    .line 22
    .line 23
    if-gt v2, v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    throw v1

    .line 27
    :cond_1
    throw v1

    .line 28
    :cond_2
    :goto_0
    iget-object v0, p0, LM3/b;->l:Lz3/B;

    .line 29
    .line 30
    if-nez v0, :cond_4

    .line 31
    .line 32
    iget-object v0, p0, LM3/b;->M:Landroid/net/Uri;

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0, v0}, LM3/b;->p(Landroid/net/Uri;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    return-void

    .line 40
    :cond_4
    throw v0
.end method

.method public final r(LF3/C;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iput-object v1, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->t:LF3/C;

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v2, v0, LR3/a;->g:LJ3/R0;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-object v3, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->k:Landroidx/media3/exoplayer/drm/k;

    .line 20
    .line 21
    invoke-interface {v3, v1, v2}, Landroidx/media3/exoplayer/drm/k;->d(Landroid/os/Looper;LJ3/R0;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v3}, Landroidx/media3/exoplayer/drm/k;->prepare()V

    .line 25
    .line 26
    .line 27
    new-instance v1, LR3/z$a;

    .line 28
    .line 29
    iget-object v2, v0, LR3/a;->c:LR3/z$a;

    .line 30
    .line 31
    iget-object v2, v2, LR3/z$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-direct {v1, v2, v3, v4}, LR3/z$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Landroidx/media3/exoplayer/hls/HlsMediaSource;->b()Lz3/w;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget-object v2, v2, Lz3/w;->b:Lz3/w$g;

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    iget-object v5, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->p:LM3/b;

    .line 48
    .line 49
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {v4}, LC3/d0;->p(LX3/i$e;)Landroid/os/Handler;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    iput-object v4, v5, LM3/b;->h:Landroid/os/Handler;

    .line 57
    .line 58
    iput-object v1, v5, LM3/b;->f:LR3/z$a;

    .line 59
    .line 60
    iput-object v0, v5, LM3/b;->j:Landroidx/media3/exoplayer/hls/HlsMediaSource;

    .line 61
    .line 62
    sget-object v18, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 63
    .line 64
    const-string v0, "The uri must be set."

    .line 65
    .line 66
    iget-object v7, v2, Lz3/w$g;->a:Landroid/net/Uri;

    .line 67
    .line 68
    invoke-static {v7, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    new-instance v6, LF3/n;

    .line 72
    .line 73
    const-wide/16 v12, 0x0

    .line 74
    .line 75
    const-wide/16 v14, -0x1

    .line 76
    .line 77
    const-wide/16 v10, 0x0

    .line 78
    .line 79
    const/4 v8, 0x1

    .line 80
    const/4 v9, 0x0

    .line 81
    const/16 v16, 0x0

    .line 82
    .line 83
    const/16 v17, 0x1

    .line 84
    .line 85
    invoke-direct/range {v6 .. v18}, LF3/n;-><init>(Landroid/net/Uri;I[BJJJLjava/lang/String;ILjava/util/Map;)V

    .line 86
    .line 87
    .line 88
    new-instance v0, LV3/k;

    .line 89
    .line 90
    iget-object v1, v5, LM3/b;->a:LL3/c;

    .line 91
    .line 92
    iget-object v1, v1, LL3/c;->a:LF3/f$a;

    .line 93
    .line 94
    invoke-interface {v1}, LF3/f$a;->createDataSource()LF3/f;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iget-object v2, v5, LM3/b;->b:LM3/i;

    .line 99
    .line 100
    invoke-interface {v2}, LM3/i;->createPlaylistParser()LV3/k$a;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-direct {v0, v1, v6, v2}, LV3/k;-><init>(LF3/f;LF3/n;LV3/k$a;)V

    .line 105
    .line 106
    .line 107
    iget-object v1, v5, LM3/b;->g:LV3/j;

    .line 108
    .line 109
    if-nez v1, :cond_0

    .line 110
    .line 111
    const/4 v3, 0x1

    .line 112
    :cond_0
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 113
    .line 114
    .line 115
    new-instance v1, LV3/j;

    .line 116
    .line 117
    const-string v2, "DefaultHlsPlaylistTracker:MultivariantPlaylist"

    .line 118
    .line 119
    invoke-direct {v1, v2}, LV3/j;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iput-object v1, v5, LM3/b;->g:LV3/j;

    .line 123
    .line 124
    iget-object v2, v5, LM3/b;->c:LV3/h;

    .line 125
    .line 126
    iget v3, v0, LV3/k;->c:I

    .line 127
    .line 128
    invoke-virtual {v2, v3}, LV3/h;->getMinimumLoadableRetryCount(I)I

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    invoke-virtual {v1, v0, v5, v2}, LV3/j;->d(LV3/j$d;LV3/j$a;I)V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public final t()V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->p:LM3/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, LM3/b;->M:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object v1, v0, LM3/b;->Q:LM3/d;

    .line 7
    .line 8
    iput-object v1, v0, LM3/b;->k:LM3/f;

    .line 9
    .line 10
    iput-object v1, v0, LM3/b;->x:LUf/E;

    .line 11
    .line 12
    iput-object v1, v0, LM3/b;->y:LUf/E;

    .line 13
    .line 14
    iput-object v1, v0, LM3/b;->H:LUf/E;

    .line 15
    .line 16
    iput-object v1, v0, LM3/b;->L:LUf/E;

    .line 17
    .line 18
    iput-object v1, v0, LM3/b;->l:Lz3/B;

    .line 19
    .line 20
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    iput-wide v2, v0, LM3/b;->U:J

    .line 26
    .line 27
    iget-object v2, v0, LM3/b;->g:LV3/j;

    .line 28
    .line 29
    invoke-virtual {v2, v1}, LV3/j;->c(LV3/j$e;)V

    .line 30
    .line 31
    .line 32
    iput-object v1, v0, LM3/b;->g:LV3/j;

    .line 33
    .line 34
    iget-object v2, v0, LM3/b;->d:Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, LM3/b$c;

    .line 55
    .line 56
    iget-object v4, v4, LM3/b$c;->b:Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-eqz v5, :cond_0

    .line 71
    .line 72
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    check-cast v5, LM3/b$b;

    .line 77
    .line 78
    iget-object v5, v5, LM3/b$b;->c:LV3/j;

    .line 79
    .line 80
    invoke-virtual {v5, v1}, LV3/j;->c(LV3/j$e;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    iget-object v3, v0, LM3/b;->h:Landroid/os/Handler;

    .line 85
    .line 86
    invoke-virtual {v3, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iput-object v1, v0, LM3/b;->h:Landroid/os/Handler;

    .line 90
    .line 91
    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 92
    .line 93
    .line 94
    iget-object p0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->k:Landroidx/media3/exoplayer/drm/k;

    .line 95
    .line 96
    invoke-interface {p0}, Landroidx/media3/exoplayer/drm/k;->release()V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final v(LM3/d;)V
    .locals 40

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-boolean v2, v1, LM3/d;->p:Z

    .line 6
    .line 7
    iget-wide v5, v1, LM3/d;->h:J

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-static {v5, v6}, LC3/d0;->e0(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v7

    .line 15
    move-wide v12, v7

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    :goto_0
    const/4 v7, 0x1

    .line 23
    const/4 v8, 0x2

    .line 24
    iget v9, v1, LM3/d;->d:I

    .line 25
    .line 26
    if-eq v9, v8, :cond_2

    .line 27
    .line 28
    if-ne v9, v7, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    :goto_1
    move-wide v10, v12

    .line 38
    :goto_2
    new-instance v14, LBd/c;

    .line 39
    .line 40
    iget-object v15, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->p:LM3/b;

    .line 41
    .line 42
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    iget-object v3, v15, LM3/b;->k:LM3/f;

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    const/4 v4, 0x2

    .line 53
    invoke-direct {v14, v4}, LBd/c;-><init>(I)V

    .line 54
    .line 55
    .line 56
    iget-boolean v4, v15, LM3/b;->T:Z

    .line 57
    .line 58
    move/from16 v19, v9

    .line 59
    .line 60
    iget-wide v8, v1, LM3/d;->u:J

    .line 61
    .line 62
    const-wide/16 v20, 0x0

    .line 63
    .line 64
    iget-object v7, v1, LM3/d;->x:LUf/E;

    .line 65
    .line 66
    move/from16 v22, v2

    .line 67
    .line 68
    iget-object v2, v1, LM3/d;->r:LUf/E;

    .line 69
    .line 70
    move/from16 v23, v4

    .line 71
    .line 72
    iget-boolean v4, v1, LM3/d;->g:Z

    .line 73
    .line 74
    move-wide/from16 v24, v5

    .line 75
    .line 76
    move v6, v4

    .line 77
    iget-wide v4, v1, LM3/d;->e:J

    .line 78
    .line 79
    if-eqz v23, :cond_16

    .line 80
    .line 81
    move-wide/from16 v26, v4

    .line 82
    .line 83
    iget-wide v4, v15, LM3/b;->U:J

    .line 84
    .line 85
    sub-long v4, v24, v4

    .line 86
    .line 87
    iget-boolean v15, v1, LM3/d;->o:Z

    .line 88
    .line 89
    if-eqz v15, :cond_3

    .line 90
    .line 91
    add-long v30, v4, v8

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_3
    move-wide/from16 v30, v16

    .line 95
    .line 96
    :goto_3
    if-eqz v22, :cond_4

    .line 97
    .line 98
    move-wide/from16 v22, v4

    .line 99
    .line 100
    iget-wide v4, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->q:J

    .line 101
    .line 102
    invoke-static {v4, v5}, LC3/d0;->z(J)J

    .line 103
    .line 104
    .line 105
    move-result-wide v4

    .line 106
    invoke-static {v4, v5}, LC3/d0;->N(J)J

    .line 107
    .line 108
    .line 109
    move-result-wide v4

    .line 110
    add-long v24, v24, v8

    .line 111
    .line 112
    sub-long v4, v4, v24

    .line 113
    .line 114
    move-wide/from16 v34, v4

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_4
    move-wide/from16 v22, v4

    .line 118
    .line 119
    move-wide/from16 v34, v20

    .line 120
    .line 121
    :goto_4
    iget-object v4, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->s:Lz3/w$f;

    .line 122
    .line 123
    iget-wide v4, v4, Lz3/w$f;->a:J

    .line 124
    .line 125
    cmp-long v24, v4, v16

    .line 126
    .line 127
    move-wide/from16 v32, v4

    .line 128
    .line 129
    iget-object v4, v1, LM3/d;->v:LM3/d$g;

    .line 130
    .line 131
    if-eqz v24, :cond_5

    .line 132
    .line 133
    invoke-static/range {v32 .. v33}, LC3/d0;->N(J)J

    .line 134
    .line 135
    .line 136
    move-result-wide v24

    .line 137
    move-wide/from16 v32, v24

    .line 138
    .line 139
    move/from16 v24, v6

    .line 140
    .line 141
    goto :goto_6

    .line 142
    :cond_5
    cmp-long v5, v26, v16

    .line 143
    .line 144
    if-eqz v5, :cond_6

    .line 145
    .line 146
    sub-long v24, v8, v26

    .line 147
    .line 148
    move-wide/from16 v38, v24

    .line 149
    .line 150
    move/from16 v24, v6

    .line 151
    .line 152
    move-wide/from16 v5, v38

    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_6
    move/from16 v24, v6

    .line 156
    .line 157
    iget-wide v5, v4, LM3/d$g;->d:J

    .line 158
    .line 159
    cmp-long v25, v5, v16

    .line 160
    .line 161
    if-eqz v25, :cond_7

    .line 162
    .line 163
    move-wide/from16 v32, v5

    .line 164
    .line 165
    iget-wide v5, v1, LM3/d;->n:J

    .line 166
    .line 167
    cmp-long v5, v5, v16

    .line 168
    .line 169
    if-eqz v5, :cond_7

    .line 170
    .line 171
    move-wide/from16 v5, v32

    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_7
    iget-wide v5, v4, LM3/d$g;->c:J

    .line 175
    .line 176
    cmp-long v25, v5, v16

    .line 177
    .line 178
    if-eqz v25, :cond_8

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_8
    const-wide/16 v32, 0x3

    .line 182
    .line 183
    iget-wide v5, v1, LM3/d;->m:J

    .line 184
    .line 185
    mul-long v5, v5, v32

    .line 186
    .line 187
    :goto_5
    add-long v5, v5, v34

    .line 188
    .line 189
    move-wide/from16 v32, v5

    .line 190
    .line 191
    :goto_6
    add-long v36, v8, v34

    .line 192
    .line 193
    invoke-static/range {v32 .. v37}, LC3/d0;->k(JJJ)J

    .line 194
    .line 195
    .line 196
    move-result-wide v5

    .line 197
    invoke-virtual {v0}, Landroidx/media3/exoplayer/hls/HlsMediaSource;->b()Lz3/w;

    .line 198
    .line 199
    .line 200
    move-result-object v8

    .line 201
    iget-object v8, v8, Lz3/w;->c:Lz3/w$f;

    .line 202
    .line 203
    iget v9, v8, Lz3/w$f;->d:F

    .line 204
    .line 205
    const v25, -0x800001

    .line 206
    .line 207
    .line 208
    cmpl-float v9, v9, v25

    .line 209
    .line 210
    if-nez v9, :cond_9

    .line 211
    .line 212
    iget v8, v8, Lz3/w$f;->e:F

    .line 213
    .line 214
    cmpl-float v8, v8, v25

    .line 215
    .line 216
    if-nez v8, :cond_9

    .line 217
    .line 218
    iget-wide v8, v4, LM3/d$g;->c:J

    .line 219
    .line 220
    cmp-long v8, v8, v16

    .line 221
    .line 222
    if-nez v8, :cond_9

    .line 223
    .line 224
    iget-wide v8, v4, LM3/d$g;->d:J

    .line 225
    .line 226
    cmp-long v4, v8, v16

    .line 227
    .line 228
    if-nez v4, :cond_9

    .line 229
    .line 230
    const/4 v4, 0x1

    .line 231
    goto :goto_7

    .line 232
    :cond_9
    const/4 v4, 0x0

    .line 233
    :goto_7
    iget-object v8, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->s:Lz3/w$f;

    .line 234
    .line 235
    invoke-virtual {v8}, Lz3/w$f;->a()Lz3/w$f$a;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    move-wide/from16 v32, v5

    .line 240
    .line 241
    move v6, v4

    .line 242
    invoke-static/range {v32 .. v33}, LC3/d0;->e0(J)J

    .line 243
    .line 244
    .line 245
    move-result-wide v4

    .line 246
    iput-wide v4, v8, Lz3/w$f$a;->a:J

    .line 247
    .line 248
    const/high16 v4, 0x3f800000    # 1.0f

    .line 249
    .line 250
    if-eqz v6, :cond_a

    .line 251
    .line 252
    move v5, v4

    .line 253
    goto :goto_8

    .line 254
    :cond_a
    iget-object v5, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->s:Lz3/w$f;

    .line 255
    .line 256
    iget v5, v5, Lz3/w$f;->d:F

    .line 257
    .line 258
    :goto_8
    iput v5, v8, Lz3/w$f$a;->d:F

    .line 259
    .line 260
    if-eqz v6, :cond_b

    .line 261
    .line 262
    goto :goto_9

    .line 263
    :cond_b
    iget-object v4, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->s:Lz3/w$f;

    .line 264
    .line 265
    iget v4, v4, Lz3/w$f;->e:F

    .line 266
    .line 267
    :goto_9
    iput v4, v8, Lz3/w$f$a;->e:F

    .line 268
    .line 269
    new-instance v4, Lz3/w$f;

    .line 270
    .line 271
    invoke-direct {v4, v8}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 272
    .line 273
    .line 274
    iput-object v4, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->s:Lz3/w$f;

    .line 275
    .line 276
    iget-object v4, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->u:Lz3/w;

    .line 277
    .line 278
    if-nez v4, :cond_c

    .line 279
    .line 280
    const-string v4, "updateLiveConfiguration() ERROR invalid mediaItem"

    .line 281
    .line 282
    invoke-static {v4}, LC3/x;->b(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    goto :goto_a

    .line 286
    :cond_c
    iget-object v4, v4, Lz3/w;->d:Lz3/y;

    .line 287
    .line 288
    if-nez v4, :cond_d

    .line 289
    .line 290
    const-string v4, "updateLiveConfiguration() ERROR invalid mediaMetadata"

    .line 291
    .line 292
    invoke-static {v4}, LC3/x;->b(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    goto :goto_a

    .line 296
    :cond_d
    iget-object v4, v4, Lz3/y;->J:Landroid/os/Bundle;

    .line 297
    .line 298
    if-nez v4, :cond_e

    .line 299
    .line 300
    const-string v4, "updateLiveConfiguration() ERROR invalid extras"

    .line 301
    .line 302
    invoke-static {v4}, LC3/x;->b(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    goto :goto_a

    .line 306
    :cond_e
    const-string v5, "targetLiveOffset"

    .line 307
    .line 308
    invoke-static/range {v32 .. v33}, LC3/d0;->e0(J)J

    .line 309
    .line 310
    .line 311
    move-result-wide v8

    .line 312
    invoke-virtual {v4, v5, v8, v9}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 313
    .line 314
    .line 315
    :goto_a
    cmp-long v4, v26, v16

    .line 316
    .line 317
    if-eqz v4, :cond_f

    .line 318
    .line 319
    move-wide/from16 v4, v26

    .line 320
    .line 321
    goto :goto_b

    .line 322
    :cond_f
    iget-object v4, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->s:Lz3/w$f;

    .line 323
    .line 324
    iget-wide v4, v4, Lz3/w$f;->a:J

    .line 325
    .line 326
    invoke-static {v4, v5}, LC3/d0;->N(J)J

    .line 327
    .line 328
    .line 329
    move-result-wide v4

    .line 330
    sub-long v4, v36, v4

    .line 331
    .line 332
    :goto_b
    if-eqz v24, :cond_10

    .line 333
    .line 334
    :goto_c
    move-wide/from16 v20, v4

    .line 335
    .line 336
    goto :goto_d

    .line 337
    :cond_10
    iget-object v6, v1, LM3/d;->s:LUf/E;

    .line 338
    .line 339
    invoke-static {v6, v4, v5}, Landroidx/media3/exoplayer/hls/HlsMediaSource;->u(LUf/E;J)LM3/d$c;

    .line 340
    .line 341
    .line 342
    move-result-object v6

    .line 343
    if-eqz v6, :cond_11

    .line 344
    .line 345
    iget-wide v4, v6, LM3/d$f;->e:J

    .line 346
    .line 347
    goto :goto_c

    .line 348
    :cond_11
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 349
    .line 350
    .line 351
    move-result v6

    .line 352
    if-eqz v6, :cond_12

    .line 353
    .line 354
    goto :goto_d

    .line 355
    :cond_12
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 356
    .line 357
    .line 358
    move-result-object v6

    .line 359
    const/4 v8, 0x1

    .line 360
    invoke-static {v2, v6, v8}, LC3/d0;->d(LUf/E;Ljava/lang/Long;Z)I

    .line 361
    .line 362
    .line 363
    move-result v6

    .line 364
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    check-cast v2, LM3/d$e;

    .line 369
    .line 370
    iget-object v6, v2, LM3/d$e;->y:LUf/E;

    .line 371
    .line 372
    invoke-static {v6, v4, v5}, Landroidx/media3/exoplayer/hls/HlsMediaSource;->u(LUf/E;J)LM3/d$c;

    .line 373
    .line 374
    .line 375
    move-result-object v4

    .line 376
    if-eqz v4, :cond_13

    .line 377
    .line 378
    iget-wide v4, v4, LM3/d$f;->e:J

    .line 379
    .line 380
    goto :goto_c

    .line 381
    :cond_13
    iget-wide v4, v2, LM3/d$f;->e:J

    .line 382
    .line 383
    goto :goto_c

    .line 384
    :goto_d
    iget-boolean v2, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->r:Z

    .line 385
    .line 386
    const/4 v4, 0x0

    .line 387
    if-eqz v2, :cond_14

    .line 388
    .line 389
    iput-boolean v4, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->r:Z

    .line 390
    .line 391
    iget-wide v5, v3, LM3/f;->o:J

    .line 392
    .line 393
    cmp-long v2, v5, v16

    .line 394
    .line 395
    if-eqz v2, :cond_14

    .line 396
    .line 397
    move-wide/from16 v20, v5

    .line 398
    .line 399
    :cond_14
    move/from16 v5, v19

    .line 400
    .line 401
    const/4 v2, 0x2

    .line 402
    if-ne v5, v2, :cond_15

    .line 403
    .line 404
    iget-boolean v2, v1, LM3/d;->f:Z

    .line 405
    .line 406
    if-eqz v2, :cond_15

    .line 407
    .line 408
    const/16 v24, 0x1

    .line 409
    .line 410
    goto :goto_e

    .line 411
    :cond_15
    move/from16 v24, v4

    .line 412
    .line 413
    :goto_e
    new-instance v9, LR3/M;

    .line 414
    .line 415
    const/16 v29, 0x1

    .line 416
    .line 417
    xor-int/lit8 v2, v15, 0x1

    .line 418
    .line 419
    invoke-virtual {v0}, Landroidx/media3/exoplayer/hls/HlsMediaSource;->b()Lz3/w;

    .line 420
    .line 421
    .line 422
    move-result-object v26

    .line 423
    iget-object v5, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->s:Lz3/w$f;

    .line 424
    .line 425
    invoke-static {v7}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 426
    .line 427
    .line 428
    move-result-object v28

    .line 429
    iget-wide v6, v1, LM3/d;->u:J

    .line 430
    .line 431
    move-wide/from16 v18, v22

    .line 432
    .line 433
    const/16 v22, 0x1

    .line 434
    .line 435
    move/from16 v23, v2

    .line 436
    .line 437
    move-object/from16 v27, v5

    .line 438
    .line 439
    move-wide/from16 v16, v6

    .line 440
    .line 441
    move-object/from16 v25, v14

    .line 442
    .line 443
    move-wide/from16 v14, v30

    .line 444
    .line 445
    invoke-direct/range {v9 .. v28}, LR3/M;-><init>(JJJJJJZZZLBd/c;Lz3/w;Lz3/w$f;LUf/E;)V

    .line 446
    .line 447
    .line 448
    goto :goto_11

    .line 449
    :cond_16
    move-wide/from16 v26, v4

    .line 450
    .line 451
    move/from16 v24, v6

    .line 452
    .line 453
    move-object/from16 v25, v14

    .line 454
    .line 455
    const/4 v4, 0x0

    .line 456
    cmp-long v5, v26, v16

    .line 457
    .line 458
    if-eqz v5, :cond_1a

    .line 459
    .line 460
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 461
    .line 462
    .line 463
    move-result v5

    .line 464
    if-eqz v5, :cond_17

    .line 465
    .line 466
    goto :goto_10

    .line 467
    :cond_17
    if-nez v24, :cond_19

    .line 468
    .line 469
    cmp-long v5, v26, v8

    .line 470
    .line 471
    if-nez v5, :cond_18

    .line 472
    .line 473
    goto :goto_f

    .line 474
    :cond_18
    invoke-static/range {v26 .. v27}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 475
    .line 476
    .line 477
    move-result-object v5

    .line 478
    const/4 v8, 0x1

    .line 479
    invoke-static {v2, v5, v8}, LC3/d0;->d(LUf/E;Ljava/lang/Long;Z)I

    .line 480
    .line 481
    .line 482
    move-result v5

    .line 483
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    check-cast v2, LM3/d$e;

    .line 488
    .line 489
    iget-wide v5, v2, LM3/d$f;->e:J

    .line 490
    .line 491
    move-wide/from16 v20, v5

    .line 492
    .line 493
    goto :goto_10

    .line 494
    :cond_19
    :goto_f
    move-wide/from16 v20, v26

    .line 495
    .line 496
    :cond_1a
    :goto_10
    new-instance v9, LR3/M;

    .line 497
    .line 498
    invoke-virtual {v0}, Landroidx/media3/exoplayer/hls/HlsMediaSource;->b()Lz3/w;

    .line 499
    .line 500
    .line 501
    move-result-object v26

    .line 502
    invoke-static {v7}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 503
    .line 504
    .line 505
    move-result-object v28

    .line 506
    const/16 v22, 0x1

    .line 507
    .line 508
    const/16 v23, 0x0

    .line 509
    .line 510
    iget-wide v14, v1, LM3/d;->u:J

    .line 511
    .line 512
    const-wide/16 v18, 0x0

    .line 513
    .line 514
    const/16 v24, 0x1

    .line 515
    .line 516
    const/16 v27, 0x0

    .line 517
    .line 518
    move-wide/from16 v16, v14

    .line 519
    .line 520
    invoke-direct/range {v9 .. v28}, LR3/M;-><init>(JJJJJJZZZLBd/c;Lz3/w;Lz3/w$f;LUf/E;)V

    .line 521
    .line 522
    .line 523
    :goto_11
    const-string v1, "onPrimaryPlaylistRefreshed() refreshing playlist..."

    .line 524
    .line 525
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    iget-object v1, v0, Landroidx/media3/exoplayer/hls/HlsMediaSource;->u:Lz3/w;

    .line 529
    .line 530
    if-nez v1, :cond_1b

    .line 531
    .line 532
    const-string v1, "addSessionDataToMediaItem() ERROR invalid mediaItem"

    .line 533
    .line 534
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    goto/16 :goto_14

    .line 538
    .line 539
    :cond_1b
    iget-object v1, v1, Lz3/w;->d:Lz3/y;

    .line 540
    .line 541
    if-nez v1, :cond_1c

    .line 542
    .line 543
    const-string v1, "addSessionDataToMediaItem() ERROR invalid mediaMetadata"

    .line 544
    .line 545
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    goto/16 :goto_14

    .line 549
    .line 550
    :cond_1c
    iget-object v1, v1, Lz3/y;->J:Landroid/os/Bundle;

    .line 551
    .line 552
    if-nez v1, :cond_1d

    .line 553
    .line 554
    const-string v1, "addSessionDataToMediaItem() ERROR invalid extras"

    .line 555
    .line 556
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    goto :goto_14

    .line 560
    :cond_1d
    iget-object v2, v3, LM3/f;->n:Ljava/util/List;

    .line 561
    .line 562
    if-eqz v2, :cond_20

    .line 563
    .line 564
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 565
    .line 566
    .line 567
    move-result v3

    .line 568
    if-eqz v3, :cond_1e

    .line 569
    .line 570
    goto :goto_13

    .line 571
    :cond_1e
    new-instance v3, Ljava/lang/StringBuilder;

    .line 572
    .line 573
    const-string v5, "addSessionDataToMediaItem() numOfElements: "

    .line 574
    .line 575
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 579
    .line 580
    .line 581
    move-result v5

    .line 582
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v3

    .line 589
    invoke-static {v3}, LC3/x;->b(Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    new-instance v3, Landroid/util/SparseArray;

    .line 593
    .line 594
    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    .line 595
    .line 596
    .line 597
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 598
    .line 599
    .line 600
    move-result-object v2

    .line 601
    move v7, v4

    .line 602
    :goto_12
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 603
    .line 604
    .line 605
    move-result v4

    .line 606
    if-eqz v4, :cond_1f

    .line 607
    .line 608
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v4

    .line 612
    check-cast v4, LM3/f$b;

    .line 613
    .line 614
    new-instance v5, Landroid/os/Bundle;

    .line 615
    .line 616
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 617
    .line 618
    .line 619
    iget-object v6, v4, LM3/f$b;->a:Ljava/lang/String;

    .line 620
    .line 621
    const-string v8, "data-id"

    .line 622
    .line 623
    invoke-virtual {v5, v8, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    const-string v6, "language"

    .line 627
    .line 628
    iget-object v8, v4, LM3/f$b;->c:Ljava/lang/String;

    .line 629
    .line 630
    invoke-virtual {v5, v6, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 631
    .line 632
    .line 633
    const-string v6, "uri"

    .line 634
    .line 635
    iget-object v8, v4, LM3/f$b;->d:Ljava/lang/String;

    .line 636
    .line 637
    invoke-virtual {v5, v6, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 638
    .line 639
    .line 640
    const-string v6, "value"

    .line 641
    .line 642
    iget-object v4, v4, LM3/f$b;->b:Ljava/lang/String;

    .line 643
    .line 644
    invoke-virtual {v5, v6, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    invoke-virtual {v3, v7, v5}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 648
    .line 649
    .line 650
    const/16 v29, 0x1

    .line 651
    .line 652
    add-int/lit8 v7, v7, 0x1

    .line 653
    .line 654
    goto :goto_12

    .line 655
    :cond_1f
    const-string v2, "session-data"

    .line 656
    .line 657
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 658
    .line 659
    .line 660
    goto :goto_14

    .line 661
    :cond_20
    :goto_13
    const-string v1, "addSessionDataToMediaItem() ERROR invalid sessionData from MVP"

    .line 662
    .line 663
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 664
    .line 665
    .line 666
    :goto_14
    invoke-virtual {v0, v9}, LR3/a;->s(Lz3/M;)V

    .line 667
    .line 668
    .line 669
    return-void
.end method
