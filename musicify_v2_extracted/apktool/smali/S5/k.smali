.class public final LS5/k;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "MusicApp"


# instance fields
.field public final synthetic a:LS5/l;


# direct methods
.method public constructor <init>(LS5/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS5/k;->a:LS5/l;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onBlockedStatusChanged(Landroid/net/Network;Z)V
    .locals 7

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS5/k;->a:LS5/l;

    .line 7
    .line 8
    iget-object v0, v0, LS5/l;->f:Landroid/net/ConnectivityManager;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    sget v0, LS5/m;->a:I

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LS5/k;->a:LS5/l;

    .line 30
    .line 31
    iget-object v0, p1, LS5/i;->e:Ljava/lang/Object;

    .line 32
    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p1}, LS5/l;->a()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :cond_0
    check-cast v0, LQ5/f;

    .line 40
    .line 41
    iget-object p1, p0, LS5/k;->a:LS5/l;

    .line 42
    .line 43
    iget-object v1, p1, LS5/l;->g:Ljava/lang/Object;

    .line 44
    .line 45
    monitor-enter v1

    .line 46
    :try_start_0
    iget-boolean v2, p1, LS5/l;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    if-ne v2, p2, :cond_1

    .line 49
    .line 50
    monitor-exit v1

    .line 51
    return-void

    .line 52
    :cond_1
    :try_start_1
    iput-boolean p2, p1, LS5/l;->h:Z

    .line 53
    .line 54
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    .line 56
    monitor-exit v1

    .line 57
    iget-object p0, p0, LS5/k;->a:LS5/l;

    .line 58
    .line 59
    iget-boolean v2, v0, LQ5/f;->a:Z

    .line 60
    .line 61
    iget-boolean v3, v0, LQ5/f;->b:Z

    .line 62
    .line 63
    iget-boolean v4, v0, LQ5/f;->c:Z

    .line 64
    .line 65
    iget-boolean v5, v0, LQ5/f;->d:Z

    .line 66
    .line 67
    new-instance v1, LQ5/f;

    .line 68
    .line 69
    move v6, p2

    .line 70
    invoke-direct/range {v1 .. v6}, LQ5/f;-><init>(ZZZZZ)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v1}, LS5/i;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :catchall_0
    move-exception v0

    .line 78
    move-object p0, v0

    .line 79
    monitor-exit v1

    .line 80
    throw p0

    .line 81
    :cond_2
    return-void
.end method

.method public final onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V
    .locals 1

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "capabilities"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget v0, LS5/m;->a:I

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, LS5/k;->a:LS5/l;

    .line 24
    .line 25
    iget-boolean p1, p0, LS5/l;->h:Z

    .line 26
    .line 27
    invoke-static {p2, p1}, LS5/m;->a(Landroid/net/NetworkCapabilities;Z)LQ5/f;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, p1}, LS5/i;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final onLost(Landroid/net/Network;)V
    .locals 7

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget v0, LS5/m;->a:I

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    new-instance v1, LQ5/f;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    invoke-direct/range {v1 .. v6}, LQ5/f;-><init>(ZZZZZ)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LS5/k;->a:LS5/l;

    .line 26
    .line 27
    invoke-virtual {p0, v1}, LS5/i;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
