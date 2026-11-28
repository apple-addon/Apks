.class public abstract LRe/v;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static volatile d:Lcom/google/android/gms/internal/measurement/j0;


# instance fields
.field public final a:LRe/w1;

.field public final b:LRe/z;

.field public volatile c:J


# direct methods
.method public constructor <init>(LRe/w1;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LRe/v;->a:LRe/w1;

    .line 8
    .line 9
    new-instance v0, LRe/z;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, LRe/z;-><init>(LRe/v;LRe/w1;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LRe/v;->b:LRe/z;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, LRe/v;->c:J

    .line 4
    .line 5
    invoke-virtual {p0}, LRe/v;->d()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, LRe/v;->b:LRe/z;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final b(J)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LRe/v;->a()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    cmp-long v0, p1, v0

    .line 7
    .line 8
    if-ltz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, LRe/v;->a:LRe/w1;

    .line 11
    .line 12
    invoke-interface {v0}, LRe/w1;->b()Lse/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lse/a;->a()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    iput-wide v0, p0, LRe/v;->c:J

    .line 21
    .line 22
    invoke-virtual {p0}, LRe/v;->d()Landroid/os/Handler;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, LRe/v;->b:LRe/z;

    .line 27
    .line 28
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    iget-object p0, p0, LRe/v;->a:LRe/w1;

    .line 35
    .line 36
    invoke-interface {p0}, LRe/w1;->j()LRe/m0;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 41
    .line 42
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string p2, "Failed to schedule delayed post. time"

    .line 47
    .line 48
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public abstract c()V
.end method

.method public final d()Landroid/os/Handler;
    .locals 2

    .line 1
    sget-object v0, LRe/v;->d:Lcom/google/android/gms/internal/measurement/j0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p0, LRe/v;->d:Lcom/google/android/gms/internal/measurement/j0;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const-class v0, LRe/v;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    sget-object v1, LRe/v;->d:Lcom/google/android/gms/internal/measurement/j0;

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    new-instance v1, Lcom/google/android/gms/internal/measurement/j0;

    .line 16
    .line 17
    iget-object p0, p0, LRe/v;->a:LRe/w1;

    .line 18
    .line 19
    invoke-interface {p0}, LRe/w1;->a()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-direct {v1, p0}, Lcom/google/android/gms/internal/measurement/j0;-><init>(Landroid/os/Looper;)V

    .line 28
    .line 29
    .line 30
    sput-object v1, LRe/v;->d:Lcom/google/android/gms/internal/measurement/j0;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    sget-object p0, LRe/v;->d:Lcom/google/android/gms/internal/measurement/j0;

    .line 36
    .line 37
    monitor-exit v0

    .line 38
    return-object p0

    .line 39
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw p0
.end method
