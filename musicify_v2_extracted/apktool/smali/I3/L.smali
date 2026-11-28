.class public final synthetic LI3/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/media3/exoplayer/c;

.field public final synthetic d:LJ3/R0;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;ZLandroidx/media3/exoplayer/c;LJ3/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/L;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-boolean p2, p0, LI3/L;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LI3/L;->c:Landroidx/media3/exoplayer/c;

    .line 9
    .line 10
    iput-object p4, p0, LI3/L;->d:LJ3/R0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LI3/L;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-boolean v1, p0, LI3/L;->b:Z

    .line 4
    .line 5
    iget-object v2, p0, LI3/L;->c:Landroidx/media3/exoplayer/c;

    .line 6
    .line 7
    iget-object p0, p0, LI3/L;->d:LJ3/R0;

    .line 8
    .line 9
    const-string v3, "media_metrics"

    .line 10
    .line 11
    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-static {v3}, LJ3/Z;->a(Ljava/lang/Object;)Landroid/media/metrics/MediaMetricsManager;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v4, LJ3/O0;

    .line 24
    .line 25
    invoke-static {v3}, LJ3/i0;->a(Landroid/media/metrics/MediaMetricsManager;)Landroid/media/metrics/PlaybackSession;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-direct {v4, v0, v3}, LJ3/O0;-><init>(Landroid/content/Context;Landroid/media/metrics/PlaybackSession;)V

    .line 30
    .line 31
    .line 32
    move-object v0, v4

    .line 33
    :goto_0
    if-nez v0, :cond_1

    .line 34
    .line 35
    const-string p0, "MediaMetricsService unavailable."

    .line 36
    .line 37
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    if-eqz v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    iget-object v1, v2, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 47
    .line 48
    invoke-interface {v1, v0}, LJ3/a;->d(LJ3/O0;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object v0, v0, LJ3/O0;->d:Landroid/media/metrics/PlaybackSession;

    .line 52
    .line 53
    invoke-static {v0}, LJ3/r0;->a(Landroid/media/metrics/PlaybackSession;)Landroid/media/metrics/LogSessionId;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    monitor-enter p0

    .line 58
    :try_start_0
    iget-object v1, p0, LJ3/R0;->b:LJ3/R0$a;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    iget-object v2, v1, LJ3/R0$a;->a:Landroid/media/metrics/LogSessionId;

    .line 64
    .line 65
    invoke-static {}, LJ3/P0;->a()Landroid/media/metrics/LogSessionId;

    .line 66
    .line 67
    .line 68
    invoke-static {v2}, LJ3/Q0;->a(Landroid/media/metrics/LogSessionId;)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 73
    .line 74
    .line 75
    iput-object v0, v1, LJ3/R0$a;->a:Landroid/media/metrics/LogSessionId;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    monitor-exit p0

    .line 78
    return-void

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    throw v0
.end method
