.class public final synthetic Lcom/google/android/gms/internal/cast/I0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/v1;

.field public final synthetic b:Lcom/google/android/gms/internal/cast/k3;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/cast/v1;Lcom/google/android/gms/internal/cast/k3;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/I0;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/I0;->b:Lcom/google/android/gms/internal/cast/k3;

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/gms/internal/cast/I0;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/I0;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/I0;->b:Lcom/google/android/gms/internal/cast/k3;

    .line 4
    .line 5
    iget p0, p0, Lcom/google/android/gms/internal/cast/I0;->c:I

    .line 6
    .line 7
    iget-object v2, v0, Lcom/google/android/gms/internal/cast/v1;->h:Lcom/google/android/gms/internal/cast/i0;

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    monitor-enter v2

    .line 13
    :try_start_0
    new-instance v3, LVe/l;

    .line 14
    .line 15
    invoke-direct {v3}, LVe/l;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v4, v2, Lcom/google/android/gms/internal/cast/i0;->a:Lcom/google/android/gms/internal/cast/C0;

    .line 19
    .line 20
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    new-instance v6, Lcom/google/android/gms/internal/cast/B0;

    .line 28
    .line 29
    invoke-direct {v6, v4}, Lcom/google/android/gms/internal/cast/B0;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput-object v6, v5, Lle/p$a;->a:Lle/n;

    .line 33
    .line 34
    const/16 v6, 0x1195

    .line 35
    .line 36
    iput v6, v5, Lle/p$a;->d:I

    .line 37
    .line 38
    invoke-virtual {v5}, Lle/p$a;->a()Lle/P;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    const/4 v6, 0x0

    .line 43
    invoke-virtual {v4, v6, v5}, Lke/f;->d(ILle/P;)LVe/F;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    new-instance v5, LDi/s;

    .line 48
    .line 49
    const/4 v6, 0x5

    .line 50
    invoke-direct {v5, v3, v6}, LDi/s;-><init>(Ljava/lang/Object;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    sget-object v6, LVe/m;->a:LVe/E;

    .line 57
    .line 58
    invoke-virtual {v4, v6, v5}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 59
    .line 60
    .line 61
    new-instance v5, LL3/p;

    .line 62
    .line 63
    invoke-direct {v5, v3}, LL3/p;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4, v5}, LVe/F;->d(LVe/f;)LVe/F;

    .line 67
    .line 68
    .line 69
    new-instance v4, Lcom/google/android/gms/internal/cast/h0;

    .line 70
    .line 71
    invoke-direct {v4, v3}, Lcom/google/android/gms/internal/cast/h0;-><init>(LVe/l;)V

    .line 72
    .line 73
    .line 74
    iget-wide v5, v2, Lcom/google/android/gms/internal/cast/i0;->b:J

    .line 75
    .line 76
    const-wide/16 v7, 0x3e8

    .line 77
    .line 78
    mul-long/2addr v5, v7

    .line 79
    iget-object v7, v2, Lcom/google/android/gms/internal/cast/i0;->c:Lcom/google/android/gms/internal/cast/s0;

    .line 80
    .line 81
    invoke-virtual {v7, v4, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 82
    .line 83
    .line 84
    iget-object v3, v3, LVe/l;->a:LVe/F;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    monitor-exit v2

    .line 87
    new-instance v2, Lcom/google/android/gms/internal/cast/V0;

    .line 88
    .line 89
    invoke-direct {v2, v0, v1, p0}, Lcom/google/android/gms/internal/cast/V0;-><init>(Lcom/google/android/gms/internal/cast/v1;Lcom/google/android/gms/internal/cast/k3;I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v2}, LVe/F;->f(LVe/g;)LVe/F;

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :catchall_0
    move-exception p0

    .line 97
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 98
    throw p0
.end method
