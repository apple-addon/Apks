.class public final LI3/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI3/c0;


# instance fields
.field public final a:LI3/B0;

.field public final b:Landroidx/media3/exoplayer/d;

.field public c:Landroidx/media3/exoplayer/j;

.field public d:LI3/c0;

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/d;LC3/Q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/h;->b:Landroidx/media3/exoplayer/d;

    .line 5
    .line 6
    new-instance p1, LI3/B0;

    .line 7
    .line 8
    invoke-direct {p1, p2}, LI3/B0;-><init>(LC3/Q;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LI3/h;->a:LI3/B0;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, LI3/h;->e:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/j;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Landroidx/media3/exoplayer/j;->getMediaClock()LI3/c0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LI3/h;->d:LI3/c0;

    .line 8
    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iput-object v0, p0, LI3/h;->d:LI3/c0;

    .line 14
    .line 15
    iput-object p1, p0, LI3/h;->c:Landroidx/media3/exoplayer/j;

    .line 16
    .line 17
    iget-object p0, p0, LI3/h;->a:LI3/B0;

    .line 18
    .line 19
    iget-object p0, p0, LI3/B0;->e:Lz3/E;

    .line 20
    .line 21
    check-cast v0, LK3/Q;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, LK3/Q;->b(Lz3/E;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "Multiple renderer media clocks enabled."

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance p1, LI3/k;

    .line 35
    .line 36
    const/4 v0, 0x2

    .line 37
    const/16 v1, 0x3e8

    .line 38
    .line 39
    invoke-direct {p1, v0, p0, v1}, LI3/k;-><init>(ILjava/lang/Exception;I)V

    .line 40
    .line 41
    .line 42
    throw p1

    .line 43
    :cond_1
    return-void
.end method

.method public final b(Lz3/E;)V
    .locals 1

    .line 1
    iget-object v0, p0, LI3/h;->d:LI3/c0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, LI3/c0;->b(Lz3/E;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LI3/h;->d:LI3/c0;

    .line 9
    .line 10
    invoke-interface {p1}, LI3/c0;->getPlaybackParameters()Lz3/E;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :cond_0
    iget-object p0, p0, LI3/h;->a:LI3/B0;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, LI3/B0;->b(Lz3/E;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final g()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LI3/h;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LI3/h;->a:LI3/B0;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, p0, LI3/h;->d:LI3/c0;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-interface {p0}, LI3/c0;->g()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final getPlaybackParameters()Lz3/E;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/h;->d:LI3/c0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LI3/c0;->getPlaybackParameters()Lz3/E;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, LI3/h;->a:LI3/B0;

    .line 11
    .line 12
    iget-object p0, p0, LI3/B0;->e:Lz3/E;

    .line 13
    .line 14
    return-object p0
.end method

.method public final getPositionUs()J
    .locals 2

    .line 1
    iget-boolean v0, p0, LI3/h;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LI3/h;->a:LI3/B0;

    .line 6
    .line 7
    invoke-virtual {p0}, LI3/B0;->getPositionUs()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0

    .line 12
    :cond_0
    iget-object p0, p0, LI3/h;->d:LI3/c0;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-interface {p0}, LI3/c0;->getPositionUs()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    return-wide v0
.end method
