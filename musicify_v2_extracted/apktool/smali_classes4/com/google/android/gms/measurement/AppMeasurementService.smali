.class public final Lcom/google/android/gms/measurement/AppMeasurementService;
.super Landroid/app/Service;
.source "MusicApp"

# interfaces
.implements LRe/y3;


# instance fields
.field public a:LRe/v3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRe/v3<",
            "Lcom/google/android/gms/measurement/AppMeasurementService;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()LRe/v3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LRe/v3<",
            "Lcom/google/android/gms/measurement/AppMeasurementService;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/measurement/AppMeasurementService;->a:LRe/v3;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LRe/v3;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LRe/v3;-><init>(Landroid/app/Service;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/android/gms/measurement/AppMeasurementService;->a:LRe/v3;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/measurement/AppMeasurementService;->a:LRe/v3;

    .line 13
    .line 14
    return-object p0
.end method

.method public final l(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/app/Service;->stopSelfResult(I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final m(Landroid/content/Intent;)V
    .locals 1

    .line 1
    sget-object p0, Lp3/a;->a:Landroid/util/SparseArray;

    .line 2
    .line 3
    const-string p0, "androidx.contentpager.content.wakelockid"

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, p0, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object p1, Lp3/a;->a:Landroid/util/SparseArray;

    .line 14
    .line 15
    monitor-enter p1

    .line 16
    :try_start_0
    invoke-virtual {p1, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/os/PowerManager$WakeLock;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p0}, Landroid/util/SparseArray;->remove(I)V

    .line 28
    .line 29
    .line 30
    monitor-exit p1

    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    monitor-exit p1

    .line 35
    return-void

    .line 36
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p0
.end method

.method public final n(Landroid/app/job/JobParameters;)V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->a()LRe/v3;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, LRe/v3;->a()LRe/m0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string p1, "onBind called with null intent"

    .line 13
    .line 14
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v1, "com.google.android.gms.measurement.START"

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    new-instance p1, LRe/V0;

    .line 36
    .line 37
    iget-object p0, p0, LRe/v3;->a:Landroid/app/Service;

    .line 38
    .line 39
    invoke-static {p0}, LRe/c4;->g(Landroid/app/Service;)LRe/c4;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, LRe/V0;-><init>(LRe/c4;)V

    .line 44
    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_1
    invoke-virtual {p0}, LRe/v3;->a()LRe/m0;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const-string v1, "onBind received unknown action"

    .line 52
    .line 53
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 54
    .line 55
    invoke-virtual {p0, p1, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public final onCreate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->a()LRe/v3;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    iget-object p0, p0, LRe/v3;->a:Landroid/app/Service;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-static {p0, v0, v0}, LRe/R0;->c(Landroid/content/Context;Lcom/google/android/gms/internal/measurement/x0;Ljava/lang/Long;)LRe/R0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 16
    .line 17
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "Local AppMeasurementService is starting up"

    .line 21
    .line 22
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 23
    .line 24
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->a()LRe/v3;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, LRe/v3;->a:Landroid/app/Service;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v0, v1, v1}, LRe/R0;->c(Landroid/content/Context;Lcom/google/android/gms/internal/measurement/x0;Ljava/lang/Long;)LRe/R0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v0, v0, LRe/R0;->j:LRe/m0;

    .line 13
    .line 14
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "Local AppMeasurementService is shutting down"

    .line 18
    .line 19
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final onRebind(Landroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->a()LRe/v3;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LRe/v3;->a()LRe/m0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string p1, "onRebind called with null intent"

    .line 12
    .line 13
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0}, LRe/v3;->a()LRe/m0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v0, "onRebind called. action"

    .line 31
    .line 32
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 33
    .line 34
    invoke-virtual {p0, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->a()LRe/v3;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p2, p0, LRe/v3;->a:Landroid/app/Service;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {p2, v0, v0}, LRe/R0;->c(Landroid/content/Context;Lcom/google/android/gms/internal/measurement/x0;Ljava/lang/Long;)LRe/R0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v0, v0, LRe/R0;->j:LRe/m0;

    .line 13
    .line 14
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 15
    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const-string p0, "AppMeasurementService started with null intent"

    .line 20
    .line 21
    iget-object p1, v0, LRe/m0;->j:LRe/o0;

    .line 22
    .line 23
    invoke-virtual {p1, p0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-object v3, v0, LRe/m0;->H:LRe/o0;

    .line 36
    .line 37
    const-string v4, "Local AppMeasurementService called. startId, action"

    .line 38
    .line 39
    invoke-virtual {v3, v4, v2, v1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const-string v2, "com.google.android.gms.measurement.UPLOAD"

    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    new-instance v1, LRe/x3;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object p0, v1, LRe/x3;->a:LRe/v3;

    .line 56
    .line 57
    iput p3, v1, LRe/x3;->b:I

    .line 58
    .line 59
    iput-object v0, v1, LRe/x3;->c:LRe/m0;

    .line 60
    .line 61
    iput-object p1, v1, LRe/x3;->d:Landroid/content/Intent;

    .line 62
    .line 63
    invoke-static {p2}, LRe/c4;->g(Landroid/app/Service;)LRe/c4;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance p2, LRe/z3;

    .line 72
    .line 73
    invoke-direct {p2, p0, v1}, LRe/z3;-><init>(LRe/c4;Ljava/lang/Runnable;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, p2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    :goto_0
    const/4 p0, 0x2

    .line 80
    return p0
.end method

.method public final onUnbind(Landroid/content/Intent;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->a()LRe/v3;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LRe/v3;->a()LRe/m0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string p1, "onUnbind called with null intent"

    .line 12
    .line 13
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0}, LRe/v3;->a()LRe/m0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v0, "onUnbind called for intent. action"

    .line 31
    .line 32
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 33
    .line 34
    invoke-virtual {p0, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    const/4 p0, 0x1

    .line 38
    return p0
.end method
