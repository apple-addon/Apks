.class public final synthetic LK3/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK3/i$e;


# instance fields
.field public final synthetic a:LK3/M;


# direct methods
.method public synthetic constructor <init>(LK3/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/K;->a:LK3/M;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, LK3/K;->a:LK3/M;

    .line 2
    .line 3
    iget-object p0, p0, LK3/M;->n:LK3/Q$a;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LK3/Q$a;->a:LK3/Q;

    .line 8
    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->a:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter v0

    .line 12
    :try_start_0
    iget-object p0, p0, Landroidx/media3/exoplayer/a;->T:Landroidx/media3/exoplayer/k$a;

    .line 13
    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    check-cast p0, LU3/n;

    .line 18
    .line 19
    iget-object v0, p0, LU3/n;->c:Ljava/lang/Object;

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_1
    iget-object p0, p0, LU3/n;->f:LU3/n$d;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    monitor-exit v0

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p0

    .line 30
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw p0

    .line 32
    :catchall_1
    move-exception p0

    .line 33
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 34
    throw p0

    .line 35
    :cond_0
    return-void
.end method
