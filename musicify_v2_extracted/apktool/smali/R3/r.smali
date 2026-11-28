.class public final LR3/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/u;
.implements LR3/u$a;


# instance fields
.field public final a:LR3/v$b;

.field public final b:J

.field public final c:LV3/b;

.field public d:LR3/v;

.field public e:LR3/u;

.field public f:LR3/u$a;

.field public g:Z

.field public h:J


# direct methods
.method public constructor <init>(LR3/v$b;LV3/b;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/r;->a:LR3/v$b;

    .line 5
    .line 6
    iput-object p2, p0, LR3/r;->c:LV3/b;

    .line 7
    .line 8
    iput-wide p3, p0, LR3/r;->b:J

    .line 9
    .line 10
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    iput-wide p1, p0, LR3/r;->h:J

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/f;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, LR3/K;->a(Landroidx/media3/exoplayer/f;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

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

.method public final b(LR3/u;)V
    .locals 1

    .line 1
    iget-object p1, p0, LR3/r;->f:LR3/u$a;

    .line 2
    .line 3
    sget v0, LC3/d0;->a:I

    .line 4
    .line 5
    invoke-interface {p1, p0}, LR3/u$a;->b(LR3/u;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final c(LR3/K;)V
    .locals 1

    .line 1
    check-cast p1, LR3/u;

    .line 2
    .line 3
    iget-object p1, p0, LR3/r;->f:LR3/u$a;

    .line 4
    .line 5
    sget v0, LC3/d0;->a:I

    .line 6
    .line 7
    invoke-interface {p1, p0}, LR3/K$a;->c(LR3/K;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final d(LR3/u$a;J)V
    .locals 2

    .line 1
    iput-object p1, p0, LR3/r;->f:LR3/u$a;

    .line 2
    .line 3
    iget-object p1, p0, LR3/r;->e:LR3/u;

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-wide p2, p0, LR3/r;->h:J

    .line 8
    .line 9
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v0, p2, v0

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-wide p2, p0, LR3/r;->b:J

    .line 20
    .line 21
    :goto_0
    invoke-interface {p1, p0, p2, p3}, LR3/u;->d(LR3/u$a;J)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final discardBuffer(JZ)V
    .locals 1

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    sget v0, LC3/d0;->a:I

    .line 4
    .line 5
    invoke-interface {p0, p1, p2, p3}, LR3/u;->discardBuffer(JZ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final e(LR3/v$b;)V
    .locals 4

    .line 1
    iget-wide v0, p0, LR3/r;->h:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v2, v0, v2

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-wide v0, p0, LR3/r;->b:J

    .line 14
    .line 15
    :goto_0
    iget-object v2, p0, LR3/r;->d:LR3/v;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v3, p0, LR3/r;->c:LV3/b;

    .line 21
    .line 22
    invoke-interface {v2, p1, v3, v0, v1}, LR3/v;->h(LR3/v$b;LV3/b;J)LR3/u;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, LR3/r;->e:LR3/u;

    .line 27
    .line 28
    iget-object v2, p0, LR3/r;->f:LR3/u$a;

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-interface {p1, p0, v0, v1}, LR3/u;->d(LR3/u$a;J)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public final g([LU3/q;[Z[LR3/J;[ZJ)J
    .locals 6

    .line 1
    iget-wide v0, p0, LR3/r;->h:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    iget-wide v4, p0, LR3/r;->b:J

    .line 13
    .line 14
    cmp-long v4, p5, v4

    .line 15
    .line 16
    if-nez v4, :cond_0

    .line 17
    .line 18
    move-wide p5, v0

    .line 19
    :cond_0
    iput-wide v2, p0, LR3/r;->h:J

    .line 20
    .line 21
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 22
    .line 23
    sget v0, LC3/d0;->a:I

    .line 24
    .line 25
    invoke-interface/range {p0 .. p6}, LR3/u;->g([LU3/q;[Z[LR3/J;[ZJ)J

    .line 26
    .line 27
    .line 28
    move-result-wide p0

    .line 29
    return-wide p0
.end method

.method public final getBufferedPositionUs()J
    .locals 2

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    sget v0, LC3/d0;->a:I

    .line 4
    .line 5
    invoke-interface {p0}, LR3/K;->getBufferedPositionUs()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final getNextLoadPositionUs()J
    .locals 2

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    sget v0, LC3/d0;->a:I

    .line 4
    .line 5
    invoke-interface {p0}, LR3/K;->getNextLoadPositionUs()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final getTrackGroups()LR3/T;
    .locals 1

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    sget v0, LC3/d0;->a:I

    .line 4
    .line 5
    invoke-interface {p0}, LR3/u;->getTrackGroups()LR3/T;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final h()V
    .locals 0

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LR3/u;->h()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final i(JLI3/A0;)J
    .locals 1

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    sget v0, LC3/d0;->a:I

    .line 4
    .line 5
    invoke-interface {p0, p1, p2, p3}, LR3/u;->i(JLI3/A0;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method public final isLoading()Z
    .locals 0

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LR3/K;->isLoading()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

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

.method public final maybeThrowPrepareError()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LR3/u;->maybeThrowPrepareError()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p0, p0, LR3/r;->d:LR3/v;

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, LR3/v;->maybeThrowSourceInfoRefreshError()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    :cond_1
    return-void

    .line 17
    :catch_0
    move-exception p0

    .line 18
    throw p0
.end method

.method public final readDiscontinuity()J
    .locals 2

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    sget v0, LC3/d0;->a:I

    .line 4
    .line 5
    invoke-interface {p0}, LR3/u;->readDiscontinuity()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final reevaluateBuffer(J)V
    .locals 1

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    sget v0, LC3/d0;->a:I

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, LR3/K;->reevaluateBuffer(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final seekToUs(J)J
    .locals 1

    .line 1
    iget-object p0, p0, LR3/r;->e:LR3/u;

    .line 2
    .line 3
    sget v0, LC3/d0;->a:I

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, LR3/u;->seekToUs(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method
