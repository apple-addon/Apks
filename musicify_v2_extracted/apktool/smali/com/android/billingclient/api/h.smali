.class public final Lcom/android/billingclient/api/h;
.super Lcom/android/billingclient/api/b;
.source "MusicApp"


# instance fields
.field public final I:Landroid/content/Context;

.field public volatile J:I

.field public volatile K:Lcom/google/android/gms/internal/play_billing/n;

.field public volatile L:Ls6/N;

.field public volatile M:Ljava/util/concurrent/ScheduledExecutorService;


# direct methods
.method public constructor <init>(LBh/b;Landroid/content/Context;Lcom/android/billingclient/api/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/android/billingclient/api/b;-><init>(LBh/b;Landroid/content/Context;Lcom/android/billingclient/api/a$a;)V

    const/4 p1, 0x0

    iput p1, p0, Lcom/android/billingclient/api/h;->J:I

    iput-object p2, p0, Lcom/android/billingclient/api/h;->I:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(LBh/b;Landroid/content/Context;Ls6/n;Lcom/android/billingclient/api/a$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/android/billingclient/api/b;-><init>(LBh/b;Landroid/content/Context;Ls6/n;Lcom/android/billingclient/api/a$a;)V

    const/4 p1, 0x0

    iput p1, p0, Lcom/android/billingclient/api/h;->J:I

    iput-object p2, p0, Lcom/android/billingclient/api/h;->I:Landroid/content/Context;

    return-void
.end method

.method public static synthetic L(Lcom/android/billingclient/api/h;Ls6/b;Ls6/c;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/android/billingclient/api/b;->a(Ls6/b;Ls6/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;Ls6/j;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/android/billingclient/api/b;->d(Lcom/android/billingclient/api/f;Ls6/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final declared-synchronized N()Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/android/billingclient/api/h;->J:I

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/android/billingclient/api/h;->K:Lcom/google/android/gms/internal/play_billing/n;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/android/billingclient/api/h;->L:Ls6/N;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    monitor-exit p0

    .line 21
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw v0
.end method

.method public final O(I)Lcom/google/android/gms/internal/play_billing/p0;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/android/billingclient/api/h;->N()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget p1, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 8
    .line 9
    const/4 p1, 0x5

    .line 10
    const-string v0, "BillingClientTesting"

    .line 11
    .line 12
    invoke-static {v0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 13
    .line 14
    .line 15
    sget-object p1, Lcom/google/android/gms/internal/play_billing/A2;->zzaP:Lcom/google/android/gms/internal/play_billing/A2;

    .line 16
    .line 17
    const/4 v0, -0x1

    .line 18
    const-string v1, "Billing Override Service connection is disconnected."

    .line 19
    .line 20
    invoke-static {v0, v1}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/16 v1, 0x1c

    .line 25
    .line 26
    invoke-virtual {p0, v1, v0, p1}, Lcom/android/billingclient/api/h;->P(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x0

    .line 30
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance p1, Lcom/google/android/gms/internal/play_billing/n0;

    .line 35
    .line 36
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/play_billing/n0;-><init>(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-object p1

    .line 40
    :cond_0
    new-instance v0, Ls6/J;

    .line 41
    .line 42
    invoke-direct {v0, p0, p1}, Ls6/J;-><init>(Lcom/android/billingclient/api/h;I)V

    .line 43
    .line 44
    .line 45
    new-instance p0, Lcom/google/android/gms/internal/play_billing/n3;

    .line 46
    .line 47
    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/n3;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance p1, Lcom/google/android/gms/internal/play_billing/q3;

    .line 51
    .line 52
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/play_billing/q3;-><init>(Lcom/google/android/gms/internal/play_billing/n3;)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/n3;->b:Lcom/google/android/gms/internal/play_billing/q3;

    .line 56
    .line 57
    const-class v1, Ls6/J;

    .line 58
    .line 59
    iput-object v1, p0, Lcom/google/android/gms/internal/play_billing/n3;->a:Ljava/lang/Object;

    .line 60
    .line 61
    :try_start_0
    invoke-virtual {v0, p0}, Ls6/J;->a(Lcom/google/android/gms/internal/play_billing/n3;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    const-string v0, "billingOverrideService.getBillingOverride"

    .line 65
    .line 66
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/n3;->a:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    return-object p1

    .line 69
    :catch_0
    move-exception p0

    .line 70
    new-instance v0, Lcom/google/android/gms/internal/play_billing/a1;

    .line 71
    .line 72
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/play_billing/a1;-><init>(Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lcom/google/android/gms/internal/play_billing/m3;->f:Lcom/google/android/gms/internal/play_billing/i0;

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    iget-object v2, p1, Lcom/google/android/gms/internal/play_billing/q3;->b:Lcom/google/android/gms/internal/play_billing/p3;

    .line 79
    .line 80
    invoke-virtual {p0, v2, v1, v0}, Lcom/google/android/gms/internal/play_billing/i0;->d(Lcom/google/android/gms/internal/play_billing/m3;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-eqz p0, :cond_1

    .line 85
    .line 86
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/m3;->b(Lcom/google/android/gms/internal/play_billing/m3;)V

    .line 87
    .line 88
    .line 89
    :cond_1
    return-object p1
.end method

.method public final P(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V
    .locals 2

    .line 1
    sget v0, Ls6/O;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 5
    .line 6
    invoke-static {p3, p1, p2, v0, v1}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string p2, "ApiFailure should not be null"

    .line 11
    .line 12
    invoke-static {p1, p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Ls6/T;->a(Lcom/google/android/gms/internal/play_billing/u2;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final Q(I)V
    .locals 1

    .line 1
    sget v0, Ls6/O;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 4
    .line 5
    invoke-static {p1, v0}, Ls6/O;->c(ILcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/x2;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "ApiSuccess should not be null"

    .line 10
    .line 11
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    :try_start_0
    iget-object v0, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 20
    .line 21
    invoke-virtual {p0, p1, v0}, Ls6/T;->j(Lcom/google/android/gms/internal/play_billing/x2;Lcom/google/android/gms/internal/play_billing/L2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    const-string p0, "BillingLogger"

    .line 26
    .line 27
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final R(ILw2/a;Ljava/lang/Runnable;)V
    .locals 7

    .line 1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/h;->O(I)Lcom/google/android/gms/internal/play_billing/p0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v2, p0, Lcom/android/billingclient/api/h;->M:Ljava/util/concurrent/ScheduledExecutorService;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iput-object v2, p0, Lcom/android/billingclient/api/h;->M:Ljava/util/concurrent/ScheduledExecutorService;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_2

    .line 21
    :cond_0
    :goto_0
    iget-object v2, p0, Lcom/android/billingclient/api/h;->M:Ljava/util/concurrent/ScheduledExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    new-instance v3, Lcom/google/android/gms/internal/play_billing/s0;

    .line 32
    .line 33
    invoke-direct {v3}, Lcom/google/android/gms/internal/play_billing/Y;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v0, v3, Lcom/google/android/gms/internal/play_billing/s0;->h:Lcom/google/android/gms/internal/play_billing/p0;

    .line 37
    .line 38
    new-instance v4, Lcom/google/android/gms/internal/play_billing/q0;

    .line 39
    .line 40
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v3, v4, Lcom/google/android/gms/internal/play_billing/q0;->a:Lcom/google/android/gms/internal/play_billing/s0;

    .line 44
    .line 45
    const-wide/16 v5, 0x6f54

    .line 46
    .line 47
    invoke-interface {v2, v4, v5, v6, v1}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iput-object v1, v3, Lcom/google/android/gms/internal/play_billing/s0;->j:Ljava/util/concurrent/ScheduledFuture;

    .line 52
    .line 53
    sget-object v1, Lcom/google/android/gms/internal/play_billing/j0;->zza:Lcom/google/android/gms/internal/play_billing/j0;

    .line 54
    .line 55
    invoke-interface {v0, v4, v1}, Lcom/google/android/gms/internal/play_billing/p0;->p(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 56
    .line 57
    .line 58
    move-object v0, v3

    .line 59
    :goto_1
    new-instance v1, Ls6/L;

    .line 60
    .line 61
    invoke-direct {v1, p0, p1, p2, p3}, Ls6/L;-><init>(Lcom/android/billingclient/api/h;ILw2/a;Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->g()Ljava/util/concurrent/ExecutorService;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    new-instance p1, Lcom/google/android/gms/internal/play_billing/m0;

    .line 69
    .line 70
    invoke-direct {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/m0;-><init>(Lcom/google/android/gms/internal/play_billing/p0;Ls6/L;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, p1, p0}, Lcom/google/android/gms/internal/play_billing/p0;->p(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    throw p1
.end method

.method public final a(Ls6/b;Ls6/c;)V
    .locals 3

    .line 1
    new-instance v0, Ls6/K;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Ls6/K;-><init>(Ls6/c;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lie/n;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-direct {v1, p0, p1, p2, v2}, Lie/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x3

    .line 13
    invoke-virtual {p0, p1, v0, v1}, Lcom/android/billingclient/api/h;->R(ILw2/a;Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    const/16 v0, 0x1b

    .line 3
    .line 4
    :try_start_0
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/h;->Q(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/h;->L:Ls6/N;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/android/billingclient/api/h;->K:Lcom/google/android/gms/internal/play_billing/n;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const-string v1, "BillingClientTesting"

    .line 17
    .line 18
    const-string v2, "Unbinding from Billing Override Service."

    .line 19
    .line 20
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/android/billingclient/api/h;->I:Landroid/content/Context;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/android/billingclient/api/h;->L:Ls6/N;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Ls6/N;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Ls6/N;-><init>(Lcom/android/billingclient/api/h;)V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Lcom/android/billingclient/api/h;->L:Ls6/N;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v1

    .line 39
    goto :goto_2

    .line 40
    :cond_0
    :goto_0
    const/4 v1, 0x0

    .line 41
    iput-object v1, p0, Lcom/android/billingclient/api/h;->K:Lcom/google/android/gms/internal/play_billing/n;

    .line 42
    .line 43
    iget-object v2, p0, Lcom/android/billingclient/api/h;->M:Ljava/util/concurrent/ScheduledExecutorService;

    .line 44
    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    iget-object v2, p0, Lcom/android/billingclient/api/h;->M:Ljava/util/concurrent/ScheduledExecutorService;

    .line 48
    .line 49
    invoke-interface {v2}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lcom/android/billingclient/api/h;->M:Ljava/util/concurrent/ScheduledExecutorService;
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :catch_0
    :try_start_2
    const-string v1, "BillingClientTesting"

    .line 56
    .line 57
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_1
    :try_start_3
    iput v0, p0, Lcom/android/billingclient/api/h;->J:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 61
    .line 62
    monitor-exit p0

    .line 63
    invoke-super {p0}, Lcom/android/billingclient/api/b;->b()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :catchall_1
    move-exception v0

    .line 68
    goto :goto_3

    .line 69
    :goto_2
    :try_start_4
    iput v0, p0, Lcom/android/billingclient/api/h;->J:I

    .line 70
    .line 71
    throw v1

    .line 72
    :goto_3
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 73
    throw v0
.end method

.method public final c(Landroid/app/Activity;Lcom/android/billingclient/api/c;)Lcom/android/billingclient/api/d;
    .locals 8

    .line 1
    const-string v0, "BillingClientTesting"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/h;->O(I)Lcom/google/android/gms/internal/play_billing/p0;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const/4 v3, 0x0

    .line 9
    const/16 v4, 0x1c

    .line 10
    .line 11
    :try_start_0
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 12
    .line 13
    const-wide/16 v6, 0x6f54

    .line 14
    .line 15
    invoke-interface {v2, v6, v7, v5}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v3
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v2

    .line 27
    instance-of v2, v2, Ljava/lang/InterruptedException;

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 36
    .line 37
    .line 38
    :cond_0
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzaQ:Lcom/google/android/gms/internal/play_billing/A2;

    .line 39
    .line 40
    sget-object v5, Lcom/android/billingclient/api/i;->F:Lcom/android/billingclient/api/d;

    .line 41
    .line 42
    invoke-virtual {p0, v4, v5, v2}, Lcom/android/billingclient/api/h;->P(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catch_1
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzaX:Lcom/google/android/gms/internal/play_billing/A2;

    .line 50
    .line 51
    sget-object v5, Lcom/android/billingclient/api/i;->F:Lcom/android/billingclient/api/d;

    .line 52
    .line 53
    invoke-virtual {p0, v4, v5, v2}, Lcom/android/billingclient/api/h;->P(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    if-lez v3, :cond_1

    .line 60
    .line 61
    const-string p1, "Billing override value was set by a license tester."

    .line 62
    .line 63
    invoke-static {v3, p1}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    sget-object p2, Lcom/google/android/gms/internal/play_billing/A2;->zzaO:Lcom/google/android/gms/internal/play_billing/A2;

    .line 68
    .line 69
    invoke-virtual {p0, v1, p1, p2}, Lcom/android/billingclient/api/h;->P(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    :try_start_1
    invoke-super {p0, p1, p2}, Lcom/android/billingclient/api/b;->c(Landroid/app/Activity;Lcom/android/billingclient/api/c;)Lcom/android/billingclient/api/d;

    .line 77
    .line 78
    .line 79
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 80
    goto :goto_1

    .line 81
    :catch_2
    sget-object p1, Lcom/google/android/gms/internal/play_billing/A2;->zzaY:Lcom/google/android/gms/internal/play_billing/A2;

    .line 82
    .line 83
    sget-object p2, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 84
    .line 85
    invoke-virtual {p0, v1, p2, p1}, Lcom/android/billingclient/api/h;->P(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    move-object p1, p2

    .line 92
    :goto_1
    return-object p1
.end method

.method public final d(Lcom/android/billingclient/api/f;Ls6/j;)V
    .locals 2

    .line 1
    new-instance v0, Ls6/H;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Ls6/H;-><init>(Ls6/j;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ls6/I;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1, p2}, Ls6/I;-><init>(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;Ls6/j;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x7

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lcom/android/billingclient/api/h;->R(ILw2/a;Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final f(Ls6/d;)V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/h;->N()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/16 v1, 0x1a

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v0, "BillingClientTesting"

    .line 11
    .line 12
    const-string v2, "Billing Override Service connection is valid. No need to re-initialize."

    .line 13
    .line 14
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/h;->Q(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    monitor-exit p0

    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_0
    :try_start_1
    iget v0, p0, Lcom/android/billingclient/api/h;->J:I

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    const/4 v3, 0x5

    .line 30
    if-ne v0, v2, :cond_1

    .line 31
    .line 32
    const-string v0, "BillingClientTesting"

    .line 33
    .line 34
    sget v1, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 35
    .line 36
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    .line 39
    monitor-exit p0

    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_1
    :try_start_2
    iget v0, p0, Lcom/android/billingclient/api/h;->J:I

    .line 43
    .line 44
    const/4 v4, 0x3

    .line 45
    if-ne v0, v4, :cond_2

    .line 46
    .line 47
    const-string v0, "BillingClientTesting"

    .line 48
    .line 49
    sget v2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 50
    .line 51
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 52
    .line 53
    .line 54
    const-string v0, "Billing Override Service connection is disconnected."

    .line 55
    .line 56
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzL:Lcom/google/android/gms/internal/play_billing/A2;

    .line 57
    .line 58
    const/4 v3, -0x1

    .line 59
    invoke-static {v3, v0}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0, v1, v0, v2}, Lcom/android/billingclient/api/h;->P(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 64
    .line 65
    .line 66
    monitor-exit p0

    .line 67
    goto/16 :goto_1

    .line 68
    .line 69
    :cond_2
    :try_start_3
    iput v2, p0, Lcom/android/billingclient/api/h;->J:I

    .line 70
    .line 71
    const-string v0, "BillingClientTesting"

    .line 72
    .line 73
    const-string v4, "Starting Billing Override Service setup."

    .line 74
    .line 75
    invoke-static {v0, v4}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, Ls6/N;

    .line 79
    .line 80
    invoke-direct {v0, p0}, Ls6/N;-><init>(Lcom/android/billingclient/api/h;)V

    .line 81
    .line 82
    .line 83
    iput-object v0, p0, Lcom/android/billingclient/api/h;->L:Ls6/N;

    .line 84
    .line 85
    new-instance v0, Landroid/content/Intent;

    .line 86
    .line 87
    const-string v4, "com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND"

    .line 88
    .line 89
    invoke-direct {v0, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    const-string v4, "com.google.android.apps.play.billingtestcompanion"

    .line 93
    .line 94
    invoke-virtual {v0, v4}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 95
    .line 96
    .line 97
    iget-object v4, p0, Lcom/android/billingclient/api/h;->I:Landroid/content/Context;

    .line 98
    .line 99
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    const/4 v6, 0x0

    .line 104
    invoke-virtual {v5, v0, v6}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    sget-object v7, Lcom/google/android/gms/internal/play_billing/A2;->zza:Lcom/google/android/gms/internal/play_billing/A2;

    .line 109
    .line 110
    if-eqz v5, :cond_5

    .line 111
    .line 112
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-nez v8, :cond_5

    .line 117
    .line 118
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    check-cast v5, Landroid/content/pm/ResolveInfo;

    .line 123
    .line 124
    iget-object v5, v5, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 125
    .line 126
    if-eqz v5, :cond_6

    .line 127
    .line 128
    iget-object v7, v5, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 129
    .line 130
    iget-object v5, v5, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 131
    .line 132
    const-string v8, "com.google.android.apps.play.billingtestcompanion"

    .line 133
    .line 134
    invoke-static {v7, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-eqz v8, :cond_4

    .line 139
    .line 140
    if-eqz v5, :cond_4

    .line 141
    .line 142
    new-instance v8, Landroid/content/ComponentName;

    .line 143
    .line 144
    invoke-direct {v8, v7, v5}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    new-instance v5, Landroid/content/Intent;

    .line 148
    .line 149
    invoke-direct {v5, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v5, v8}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 153
    .line 154
    .line 155
    iget-object v0, p0, Lcom/android/billingclient/api/h;->L:Ls6/N;

    .line 156
    .line 157
    invoke-virtual {v4, v5, v0, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-eqz v0, :cond_3

    .line 162
    .line 163
    const-string v0, "BillingClientTesting"

    .line 164
    .line 165
    const-string v1, "Billing Override Service was bonded successfully."

    .line 166
    .line 167
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 168
    .line 169
    .line 170
    monitor-exit p0

    .line 171
    goto :goto_1

    .line 172
    :cond_3
    :try_start_4
    const-string v0, "BillingClientTesting"

    .line 173
    .line 174
    sget-object v7, Lcom/google/android/gms/internal/play_billing/A2;->zzM:Lcom/google/android/gms/internal/play_billing/A2;

    .line 175
    .line 176
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 177
    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_4
    const-string v0, "BillingClientTesting"

    .line 181
    .line 182
    sget-object v7, Lcom/google/android/gms/internal/play_billing/A2;->zzM:Lcom/google/android/gms/internal/play_billing/A2;

    .line 183
    .line 184
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 185
    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_5
    sget-object v7, Lcom/google/android/gms/internal/play_billing/A2;->zzO:Lcom/google/android/gms/internal/play_billing/A2;

    .line 189
    .line 190
    :cond_6
    :goto_0
    iput v6, p0, Lcom/android/billingclient/api/h;->J:I

    .line 191
    .line 192
    const-string v0, "BillingClientTesting"

    .line 193
    .line 194
    const-string v2, "Billing Override Service unavailable on device."

    .line 195
    .line 196
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    const-string v0, "Billing Override Service unavailable on device."

    .line 200
    .line 201
    const/4 v2, 0x2

    .line 202
    invoke-static {v2, v0}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {p0, v1, v0, v7}, Lcom/android/billingclient/api/h;->P(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 207
    .line 208
    .line 209
    monitor-exit p0

    .line 210
    :goto_1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/b;->F(Ls6/d;)V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :goto_2
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 215
    throw p1
.end method
