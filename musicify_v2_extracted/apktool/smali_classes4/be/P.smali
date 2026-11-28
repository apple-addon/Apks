.class public final Lbe/P;
.super Lge/k;
.source "MusicApp"


# instance fields
.field public final synthetic f:Lbe/Q;


# direct methods
.method public constructor <init>(Lbe/Q;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbe/P;->f:Lbe/Q;

    .line 5
    .line 6
    invoke-direct {p0}, Lge/k;-><init>()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final A0(Lge/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lbe/Q;->g()Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LRe/o2;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, LRe/o2;-><init>(Lbe/P;Lge/c;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final C0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lbe/Q;->g()Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lbe/K;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lbe/K;-><init>(Lbe/P;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final D3(J)V
    .locals 1

    .line 1
    iget-object p0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0, p1, p2}, Lbe/Q;->f(IJ)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final I0()V
    .locals 2

    .line 1
    sget-object p0, Lbe/Q;->H:Lge/b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v1, "Deprecated callback: \"onStatusReceived\""

    .line 7
    .line 8
    invoke-virtual {p0, v1, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final N1(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lbe/Q;->e(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Q1(Lbe/d;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 7

    .line 1
    iget-object p0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    iput-object p1, p0, Lbe/Q;->u:Lbe/d;

    .line 4
    .line 5
    iput-object p2, p0, Lbe/Q;->v:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v0, Lge/E;

    .line 8
    .line 9
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v6, 0x0

    .line 13
    invoke-direct {v1, v2, v6, v6, v6}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 14
    .line 15
    .line 16
    move-object v2, p1

    .line 17
    move-object v3, p2

    .line 18
    move-object v4, p3

    .line 19
    move v5, p4

    .line 20
    invoke-direct/range {v0 .. v5}, Lge/E;-><init>(Lcom/google/android/gms/common/api/Status;Lbe/d;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lbe/Q;->s:Ljava/lang/Object;

    .line 24
    .line 25
    monitor-enter p1

    .line 26
    :try_start_0
    iget-object p2, p0, Lbe/Q;->p:LVe/l;

    .line 27
    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    invoke-virtual {p2, v0}, LVe/l;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    move-object p0, v0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    iput-object v6, p0, Lbe/Q;->p:LVe/l;

    .line 38
    .line 39
    monitor-exit p1

    .line 40
    return-void

    .line 41
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p0
.end method

.method public final T(Ljava/lang/String;[B)V
    .locals 0

    .line 1
    sget-object p0, Lbe/Q;->H:Lge/b;

    .line 2
    .line 3
    array-length p0, p2

    .line 4
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object p1, Lbe/Q;->H:Lge/b;

    .line 13
    .line 14
    const-string p2, "IGNORING: Receive (type=binary, ns=%s) <%d bytes>"

    .line 15
    .line 16
    invoke-virtual {p1, p2, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final l3(IJ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lbe/Q;->f(IJ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lbe/Q;->k(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lbe/Q;->g()Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lbe/O;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lbe/O;-><init>(Lbe/P;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final m2(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lbe/Q;->H:Lge/b;

    .line 6
    .line 7
    const-string v2, "Receive (type=text, ns=%s) %s"

    .line 8
    .line 9
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lbe/P;->f:Lbe/Q;

    .line 13
    .line 14
    invoke-virtual {v0}, Lbe/Q;->g()Landroid/os/Handler;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lbe/N;

    .line 19
    .line 20
    invoke-direct {v1, p0, p1, p2}, Lbe/N;-><init>(Lbe/P;Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final p(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lbe/Q;->g()Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lbe/L;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lbe/L;-><init>(Lbe/P;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final q(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lbe/Q;->e(I)V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lbe/Q;->E:Lce/W;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lbe/Q;->g()Landroid/os/Handler;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lbe/M;

    .line 15
    .line 16
    invoke-direct {v1, p0, p1}, Lbe/M;-><init>(Lbe/P;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final t0(Lge/f;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lbe/Q;->g()Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LO5/a;

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v1, v2, p0, p1, v3}, LO5/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final z1(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbe/P;->f:Lbe/Q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lbe/Q;->e(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
