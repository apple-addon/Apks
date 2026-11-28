.class public abstract Landroidx/media3/exoplayer/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/j;
.implements Landroidx/media3/exoplayer/k;


# instance fields
.field public H:Z

.field public L:Z

.field public M:Lz3/M;

.field public Q:LR3/v$b;

.field public T:Landroidx/media3/exoplayer/k$a;

.field public final a:Ljava/lang/Object;

.field public final b:I

.field public final c:LI3/b0;

.field public d:LI3/w0;

.field public e:I

.field public f:LJ3/R0;

.field public g:LC3/Q;

.field public h:I

.field public j:LR3/J;

.field public k:[Lz3/r;

.field public l:J

.field public x:J

.field public y:J


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/a;->a:Ljava/lang/Object;

    .line 10
    .line 11
    iput p1, p0, Landroidx/media3/exoplayer/a;->b:I

    .line 12
    .line 13
    new-instance p1, LI3/b0;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Landroidx/media3/exoplayer/a;->c:LI3/b0;

    .line 19
    .line 20
    const-wide/high16 v0, -0x8000000000000000L

    .line 21
    .line 22
    iput-wide v0, p0, Landroidx/media3/exoplayer/a;->y:J

    .line 23
    .line 24
    sget-object p1, Lz3/M;->a:Lz3/M$a;

    .line 25
    .line 26
    iput-object p1, p0, Landroidx/media3/exoplayer/a;->M:Lz3/M;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final disable()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v2, v1

    .line 9
    :goto_0
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->c:LI3/b0;

    .line 13
    .line 14
    invoke-virtual {v0}, LI3/b0;->a()V

    .line 15
    .line 16
    .line 17
    iput v1, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/a;->j:LR3/J;

    .line 21
    .line 22
    iput-object v0, p0, Landroidx/media3/exoplayer/a;->k:[Lz3/r;

    .line 23
    .line 24
    iput-boolean v1, p0, Landroidx/media3/exoplayer/a;->H:Z

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a;->p()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Landroidx/media3/exoplayer/a;->Q:LR3/v$b;

    .line 30
    .line 31
    return-void
.end method

.method public final f([Lz3/r;LR3/J;JJLR3/v$b;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/a;->H:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Landroidx/media3/exoplayer/a;->j:LR3/J;

    .line 9
    .line 10
    iput-object p7, p0, Landroidx/media3/exoplayer/a;->Q:LR3/v$b;

    .line 11
    .line 12
    iget-wide v0, p0, Landroidx/media3/exoplayer/a;->y:J

    .line 13
    .line 14
    const-wide/high16 v2, -0x8000000000000000L

    .line 15
    .line 16
    cmp-long p2, v0, v2

    .line 17
    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    iput-wide p3, p0, Landroidx/media3/exoplayer/a;->y:J

    .line 21
    .line 22
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/a;->k:[Lz3/r;

    .line 23
    .line 24
    iput-wide p5, p0, Landroidx/media3/exoplayer/a;->l:J

    .line 25
    .line 26
    move-object v0, p0

    .line 27
    move-object v1, p1

    .line 28
    move-wide v2, p3

    .line 29
    move-wide v4, p5

    .line 30
    move-object v6, p7

    .line 31
    invoke-virtual/range {v0 .. v6}, Landroidx/media3/exoplayer/a;->w([Lz3/r;JJLR3/v$b;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final getCapabilities()Landroidx/media3/exoplayer/a;
    .locals 0

    .line 1
    return-object p0
.end method

.method public getMediaClock()LI3/c0;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getReadingPositionUs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/a;->y:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getState()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 2
    .line 3
    return p0
.end method

.method public final getStream()LR3/J;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/a;->j:LR3/J;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTrackType()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/a;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final h(LI3/w0;[Lz3/r;LR3/J;ZZJJLR3/v$b;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 2
    .line 3
    const/4 v8, 0x0

    .line 4
    const/4 v9, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move v0, v9

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v8

    .line 10
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/a;->d:LI3/w0;

    .line 14
    .line 15
    move-object/from16 v7, p10

    .line 16
    .line 17
    iput-object v7, p0, Landroidx/media3/exoplayer/a;->Q:LR3/v$b;

    .line 18
    .line 19
    iput v9, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 20
    .line 21
    invoke-virtual {p0, p4, p5}, Landroidx/media3/exoplayer/a;->q(ZZ)V

    .line 22
    .line 23
    .line 24
    move-object v0, p0

    .line 25
    move-object v1, p2

    .line 26
    move-object v2, p3

    .line 27
    move-wide/from16 v3, p6

    .line 28
    .line 29
    move-wide/from16 v5, p8

    .line 30
    .line 31
    invoke-virtual/range {v0 .. v7}, Landroidx/media3/exoplayer/a;->f([Lz3/r;LR3/J;JJLR3/v$b;)V

    .line 32
    .line 33
    .line 34
    iput-boolean v8, p0, Landroidx/media3/exoplayer/a;->H:Z

    .line 35
    .line 36
    iput-wide v3, p0, Landroidx/media3/exoplayer/a;->x:J

    .line 37
    .line 38
    iput-wide v3, p0, Landroidx/media3/exoplayer/a;->y:J

    .line 39
    .line 40
    invoke-virtual {p0, v3, v4, p4, v9}, Landroidx/media3/exoplayer/a;->r(JZZ)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public handleMessage(ILjava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final hasReadStreamToEnd()Z
    .locals 4

    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/a;->y:J

    .line 2
    .line 3
    const-wide/high16 v2, -0x8000000000000000L

    .line 4
    .line 5
    cmp-long p0, v0, v2

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final isCurrentStreamFinal()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/a;->H:Z

    .line 2
    .line 3
    return p0
.end method

.method public isEnded()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a;->hasReadStreamToEnd()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final k(JZ)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/a;->H:Z

    .line 3
    .line 4
    iput-wide p1, p0, Landroidx/media3/exoplayer/a;->x:J

    .line 5
    .line 6
    iput-wide p1, p0, Landroidx/media3/exoplayer/a;->y:J

    .line 7
    .line 8
    if-nez p3, :cond_1

    .line 9
    .line 10
    iget-object p3, p0, Landroidx/media3/exoplayer/a;->j:LR3/J;

    .line 11
    .line 12
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-wide v1, p0, Landroidx/media3/exoplayer/a;->l:J

    .line 16
    .line 17
    sub-long v1, p1, v1

    .line 18
    .line 19
    invoke-interface {p3, v1, v2}, LR3/J;->skipData(J)I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    if-eqz p3, :cond_0

    .line 24
    .line 25
    const/4 p3, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move p3, v0

    .line 28
    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p2, v0, p3}, Landroidx/media3/exoplayer/a;->r(JZZ)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final m(ILJ3/R0;LC3/Q;)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/a;->e:I

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/a;->f:LJ3/R0;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 6
    .line 7
    return-void
.end method

.method public final maybeThrowStreamError()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/a;->j:LR3/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LR3/J;->maybeThrowError()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final n(Lz3/M;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->M:Lz3/M;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Landroidx/media3/exoplayer/a;->M:Lz3/M;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a;->x()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;
    .locals 10

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    iget-boolean v2, p0, Landroidx/media3/exoplayer/a;->L:Z

    .line 5
    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    iput-boolean v2, p0, Landroidx/media3/exoplayer/a;->L:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :try_start_0
    invoke-interface {p0, p2}, Landroidx/media3/exoplayer/k;->a(Lz3/r;)I

    .line 13
    .line 14
    .line 15
    move-result v3
    :try_end_0
    .catch LI3/k; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    and-int/lit8 v3, v3, 0x7

    .line 17
    .line 18
    iput-boolean v2, p0, Landroidx/media3/exoplayer/a;->L:Z

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    iput-boolean v2, p0, Landroidx/media3/exoplayer/a;->L:Z

    .line 23
    .line 24
    throw v0

    .line 25
    :catch_0
    iput-boolean v2, p0, Landroidx/media3/exoplayer/a;->L:Z

    .line 26
    .line 27
    :cond_0
    move v3, v0

    .line 28
    :goto_0
    invoke-interface {p0}, Landroidx/media3/exoplayer/j;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iget v5, p0, Landroidx/media3/exoplayer/a;->e:I

    .line 33
    .line 34
    iget-object v8, p0, Landroidx/media3/exoplayer/a;->Q:LR3/v$b;

    .line 35
    .line 36
    move v1, v0

    .line 37
    new-instance v0, LI3/k;

    .line 38
    .line 39
    if-nez p2, :cond_1

    .line 40
    .line 41
    move v7, v1

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v7, v3

    .line 44
    :goto_1
    const/4 v1, 0x1

    .line 45
    move-object v2, p1

    .line 46
    move-object v6, p2

    .line 47
    move v9, p3

    .line 48
    move v3, p4

    .line 49
    invoke-direct/range {v0 .. v9}, LI3/k;-><init>(ILjava/lang/Exception;ILjava/lang/String;ILz3/r;ILR3/v$b;Z)V

    .line 50
    .line 51
    .line 52
    return-object v0
.end method

.method public abstract p()V
.end method

.method public q(ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public abstract r(JZZ)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation
.end method

.method public final release()V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a;->s()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final reset()V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->c:LI3/b0;

    .line 12
    .line 13
    invoke-virtual {v0}, LI3/b0;->a()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a;->t()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public s()V
    .locals 0

    .line 1
    return-void
.end method

.method public final setCurrentStreamFinal()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/a;->H:Z

    .line 3
    .line 4
    return-void
.end method

.method public final start()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    iput v0, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a;->u()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final stop()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 11
    .line 12
    .line 13
    iput v2, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a;->v()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public supportsMixedMimeTypeAdaptation()I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public t()V
    .locals 0

    .line 1
    return-void
.end method

.method public u()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public v()V
    .locals 0

    .line 1
    return-void
.end method

.method public w([Lz3/r;JJLR3/v$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public x()V
    .locals 0

    .line 1
    return-void
.end method

.method public final y(LI3/b0;LH3/f;I)I
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->j:LR3/J;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, p1, p2, p3}, LR3/J;->a(LI3/b0;LH3/f;I)I

    .line 7
    .line 8
    .line 9
    move-result p3

    .line 10
    const/4 v0, -0x4

    .line 11
    if-ne p3, v0, :cond_2

    .line 12
    .line 13
    const/4 p1, 0x4

    .line 14
    invoke-virtual {p2, p1}, LH3/a;->e(I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    const-wide/high16 p1, -0x8000000000000000L

    .line 21
    .line 22
    iput-wide p1, p0, Landroidx/media3/exoplayer/a;->y:J

    .line 23
    .line 24
    iget-boolean p0, p0, Landroidx/media3/exoplayer/a;->H:Z

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    return v0

    .line 29
    :cond_0
    const/4 p0, -0x3

    .line 30
    return p0

    .line 31
    :cond_1
    iget-wide v0, p2, LH3/f;->f:J

    .line 32
    .line 33
    iget-wide v2, p0, Landroidx/media3/exoplayer/a;->l:J

    .line 34
    .line 35
    add-long/2addr v0, v2

    .line 36
    iput-wide v0, p2, LH3/f;->f:J

    .line 37
    .line 38
    iget-wide p1, p0, Landroidx/media3/exoplayer/a;->y:J

    .line 39
    .line 40
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 41
    .line 42
    .line 43
    move-result-wide p1

    .line 44
    iput-wide p1, p0, Landroidx/media3/exoplayer/a;->y:J

    .line 45
    .line 46
    return p3

    .line 47
    :cond_2
    const/4 p2, -0x5

    .line 48
    if-ne p3, p2, :cond_3

    .line 49
    .line 50
    iget-object p2, p1, LI3/b0;->b:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p2, Lz3/r;

    .line 53
    .line 54
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    iget-wide v0, p2, Lz3/r;->t:J

    .line 58
    .line 59
    const-wide v2, 0x7fffffffffffffffL

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    cmp-long v2, v0, v2

    .line 65
    .line 66
    if-eqz v2, :cond_3

    .line 67
    .line 68
    invoke-virtual {p2}, Lz3/r;->a()Lz3/r$a;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    iget-wide v2, p0, Landroidx/media3/exoplayer/a;->l:J

    .line 73
    .line 74
    add-long/2addr v0, v2

    .line 75
    iput-wide v0, p2, Lz3/r$a;->s:J

    .line 76
    .line 77
    new-instance p0, Lz3/r;

    .line 78
    .line 79
    invoke-direct {p0, p2}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 80
    .line 81
    .line 82
    iput-object p0, p1, LI3/b0;->b:Ljava/lang/Object;

    .line 83
    .line 84
    :cond_3
    return p3
.end method
