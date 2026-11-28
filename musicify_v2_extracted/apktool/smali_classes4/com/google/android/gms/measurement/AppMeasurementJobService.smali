.class public final Lcom/google/android/gms/measurement/AppMeasurementJobService;
.super Landroid/app/job/JobService;
.source "MusicApp"

# interfaces
.implements LRe/y3;


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x18
.end annotation


# instance fields
.field public a:LRe/v3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRe/v3<",
            "Lcom/google/android/gms/measurement/AppMeasurementJobService;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/job/JobService;-><init>()V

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
            "Lcom/google/android/gms/measurement/AppMeasurementJobService;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/measurement/AppMeasurementJobService;->a:LRe/v3;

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
    iput-object v0, p0, Lcom/google/android/gms/measurement/AppMeasurementJobService;->a:LRe/v3;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/measurement/AppMeasurementJobService;->a:LRe/v3;

    .line 13
    .line 14
    return-object p0
.end method

.method public final l(I)Z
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

.method public final m(Landroid/content/Intent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final n(Landroid/app/job/JobParameters;)V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0x18
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroid/app/job/JobService;->jobFinished(Landroid/app/job/JobParameters;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final onCreate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementJobService;->a()LRe/v3;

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
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementJobService;->a()LRe/v3;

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
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementJobService;->a()LRe/v3;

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

.method public final onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementJobService;->a()LRe/v3;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/app/job/JobParameters;->getExtras()Landroid/os/PersistableBundle;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "action"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "com.google.android.gms.measurement.UPLOAD"

    .line 19
    .line 20
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iget-object v2, p0, LRe/v3;->a:Landroid/app/Service;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v2}, LRe/c4;->g(Landroid/app/Service;)LRe/c4;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const-string v4, "Local AppMeasurementJobService called. action"

    .line 40
    .line 41
    iget-object v5, v3, LRe/m0;->H:LRe/o0;

    .line 42
    .line 43
    invoke-virtual {v5, v0, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v4, LRe/w3;

    .line 47
    .line 48
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p0, v4, LRe/w3;->a:LRe/v3;

    .line 52
    .line 53
    iput-object v3, v4, LRe/w3;->b:LRe/m0;

    .line 54
    .line 55
    iput-object p1, v4, LRe/w3;->c:Landroid/app/job/JobParameters;

    .line 56
    .line 57
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    new-instance v5, LRe/z3;

    .line 62
    .line 63
    invoke-direct {v5, v1, v4}, LRe/z3;-><init>(LRe/c4;Ljava/lang/Runnable;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3, v5}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    const-string v1, "com.google.android.gms.measurement.SCION_UPLOAD"

    .line 70
    .line 71
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/measurement/C0;->a(Landroid/content/Context;Landroid/os/Bundle;)Lcom/google/android/gms/internal/measurement/C0;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    sget-object v2, LRe/I;->S0:LRe/S;

    .line 86
    .line 87
    invoke-virtual {v2, v0}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_1

    .line 98
    .line 99
    new-instance v0, LRe/u3;

    .line 100
    .line 101
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object p0, v0, LRe/u3;->a:LRe/v3;

    .line 105
    .line 106
    iput-object p1, v0, LRe/u3;->b:Landroid/app/job/JobParameters;

    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    new-instance p0, Lcom/google/android/gms/internal/measurement/O0;

    .line 112
    .line 113
    invoke-direct {p0, v1, v0}, Lcom/google/android/gms/internal/measurement/O0;-><init>(Lcom/google/android/gms/internal/measurement/C0;LRe/u3;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1, p0}, Lcom/google/android/gms/internal/measurement/C0;->b(Lcom/google/android/gms/internal/measurement/C0$a;)V

    .line 117
    .line 118
    .line 119
    :cond_1
    const/4 p0, 0x1

    .line 120
    return p0
.end method

.method public final onStopJob(Landroid/app/job/JobParameters;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final onUnbind(Landroid/content/Intent;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementJobService;->a()LRe/v3;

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
