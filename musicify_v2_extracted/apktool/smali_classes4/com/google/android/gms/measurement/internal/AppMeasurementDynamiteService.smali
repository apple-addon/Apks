.class public Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;
.super Lcom/google/android/gms/internal/measurement/n0;
.source "MusicApp"


# annotations
.annotation build Lcom/google/android/gms/common/util/DynamiteApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$b;,
        Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$a;
    }
.end annotation


# instance fields
.field public f:LRe/R0;

.field public final g:LF/a;


# direct methods
.method public static $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/q0;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q0;->k1()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception p1

    .line 6
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 7
    .line 8
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 12
    .line 13
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "Failed to call IDynamiteUploadBatchesCallback"

    .line 17
    .line 18
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 19
    .line 20
    invoke-virtual {p0, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/n0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 6
    .line 7
    new-instance v0, LF/a;

    .line 8
    .line 9
    invoke-direct {v0}, LF/a;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->g:LF/a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v0, "Attempting to perform action before initialize."

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public beginAdUnitExposure(Ljava/lang/String;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->Q:LRe/w;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->d(LRe/O;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p2, p3, p1}, LRe/w;->o(JLjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public clearConditionalUserProperty(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p3}, LRe/I1;->z(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public clearMeasurementEnabled(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance p2, LRe/o2;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-direct {p2, p0, v0}, LRe/o2;-><init>(LRe/I1;Ljava/lang/Boolean;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public endAdUnitExposure(Ljava/lang/String;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->Q:LRe/w;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->d(LRe/O;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p2, p3, p1}, LRe/w;->r(JLjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public generateEventId(Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->x:LRe/o4;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->g(LRe/u1;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LRe/o4;->r0()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 19
    .line 20
    iget-object p0, p0, LRe/R0;->x:LRe/o4;

    .line 21
    .line 22
    invoke-static {p0}, LRe/R0;->g(LRe/u1;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1, v0, v1}, LRe/o4;->G(Lcom/google/android/gms/internal/measurement/p0;J)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getAppInstanceId(Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->k:LRe/O0;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, LRe/C1;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v1, p0, v2, p1}, LRe/C1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public getCachedAppInstanceId(Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, LRe/I1;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->j1(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public getConditionalUserProperties(Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->k:LRe/O0;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, LRe/s3;

    .line 12
    .line 13
    invoke-direct {v1, p0, p3, p1, p2}, LRe/s3;-><init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/p0;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public getCurrentScreenClass(Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, LRe/u1;->a:LRe/R0;

    .line 12
    .line 13
    iget-object v0, v0, LRe/R0;->L:LRe/F2;

    .line 14
    .line 15
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, v0, LRe/F2;->c:LRe/D2;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, v0, LRe/D2;->b:Ljava/lang/String;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->j1(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public getCurrentScreenName(Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, LRe/u1;->a:LRe/R0;

    .line 12
    .line 13
    iget-object v0, v0, LRe/R0;->L:LRe/F2;

    .line 14
    .line 15
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, v0, LRe/F2;->c:LRe/D2;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, v0, LRe/D2;->a:Ljava/lang/String;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->j1(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public getGmpAppId(Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, LRe/u1;->a:LRe/R0;

    .line 12
    .line 13
    iget-object v1, v0, LRe/R0;->b:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :try_start_0
    iget-object v2, v0, LRe/R0;->a:Landroid/content/Context;

    .line 20
    .line 21
    iget-object v3, v0, LRe/R0;->U:Ljava/lang/String;

    .line 22
    .line 23
    const-string v4, "google_app_id"

    .line 24
    .line 25
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-nez v6, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-static {v2}, LRe/M0;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    :goto_0
    const-string v2, "string"

    .line 44
    .line 45
    invoke-virtual {v5, v4, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v2
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    if-nez v2, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    :try_start_1
    invoke-virtual {v5, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0

    .line 56
    move-object v1, v0

    .line 57
    goto :goto_1

    .line 58
    :catch_0
    move-exception v2

    .line 59
    iget-object v0, v0, LRe/R0;->j:LRe/m0;

    .line 60
    .line 61
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 62
    .line 63
    .line 64
    const-string v3, "getGoogleAppId failed with exception"

    .line 65
    .line 66
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 67
    .line 68
    invoke-virtual {v0, v2, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :catch_1
    :goto_1
    invoke-virtual {p0, v1, p1}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->j1(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public getMaxUserProperties(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 18
    .line 19
    iget-object p0, p0, LRe/R0;->x:LRe/o4;

    .line 20
    .line 21
    invoke-static {p0}, LRe/R0;->g(LRe/u1;)V

    .line 22
    .line 23
    .line 24
    const/16 p1, 0x19

    .line 25
    .line 26
    invoke-virtual {p0, p2, p1}, LRe/o4;->F(Lcom/google/android/gms/internal/measurement/p0;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public getSessionId(Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, LRe/l2;

    .line 16
    .line 17
    invoke-direct {v1, p0, p1}, LRe/l2;-><init>(LRe/I1;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public getTestFlag(Lcom/google/android/gms/internal/measurement/p0;I)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_4

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-eq p2, v0, :cond_3

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    if-eq p2, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    if-eq p2, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    if-eq p2, v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p2, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 20
    .line 21
    iget-object p2, p2, LRe/R0;->x:LRe/o4;

    .line 22
    .line 23
    invoke-static {p2}, LRe/R0;->g(LRe/u1;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 27
    .line 28
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 29
    .line 30
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v5, LRe/T1;

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-direct {v5, p0, v2, v1}, LRe/T1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const-wide/16 v2, 0x3a98

    .line 49
    .line 50
    const-string v4, "boolean test flag value"

    .line 51
    .line 52
    invoke-virtual/range {v0 .. v5}, LRe/O0;->n(Ljava/util/concurrent/atomic/AtomicReference;JLjava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    invoke-virtual {p2, p1, p0}, LRe/o4;->J(Lcom/google/android/gms/internal/measurement/p0;Z)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    iget-object p2, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 67
    .line 68
    iget-object p2, p2, LRe/R0;->x:LRe/o4;

    .line 69
    .line 70
    invoke-static {p2}, LRe/R0;->g(LRe/u1;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 74
    .line 75
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 76
    .line 77
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 78
    .line 79
    .line 80
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 81
    .line 82
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v5, LRe/n2;

    .line 90
    .line 91
    invoke-direct {v5, p0, v1}, LRe/n2;-><init>(LRe/I1;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 92
    .line 93
    .line 94
    const-wide/16 v2, 0x3a98

    .line 95
    .line 96
    const-string v4, "int test flag value"

    .line 97
    .line 98
    invoke-virtual/range {v0 .. v5}, LRe/O0;->n(Ljava/util/concurrent/atomic/AtomicReference;JLjava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    check-cast p0, Ljava/lang/Integer;

    .line 103
    .line 104
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    invoke-virtual {p2, p1, p0}, LRe/o4;->F(Lcom/google/android/gms/internal/measurement/p0;I)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_2
    iget-object p2, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 113
    .line 114
    iget-object p2, p2, LRe/R0;->x:LRe/o4;

    .line 115
    .line 116
    invoke-static {p2}, LRe/R0;->g(LRe/u1;)V

    .line 117
    .line 118
    .line 119
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 120
    .line 121
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 122
    .line 123
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 124
    .line 125
    .line 126
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 127
    .line 128
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    new-instance v5, LNj/I0;

    .line 136
    .line 137
    invoke-direct {v5, p0, v1}, LNj/I0;-><init>(LRe/I1;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 138
    .line 139
    .line 140
    const-wide/16 v2, 0x3a98

    .line 141
    .line 142
    const-string v4, "double test flag value"

    .line 143
    .line 144
    invoke-virtual/range {v0 .. v5}, LRe/O0;->n(Ljava/util/concurrent/atomic/AtomicReference;JLjava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    check-cast p0, Ljava/lang/Double;

    .line 149
    .line 150
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 151
    .line 152
    .line 153
    move-result-wide v0

    .line 154
    new-instance p0, Landroid/os/Bundle;

    .line 155
    .line 156
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 157
    .line 158
    .line 159
    const-string v2, "r"

    .line 160
    .line 161
    invoke-virtual {p0, v2, v0, v1}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 162
    .line 163
    .line 164
    :try_start_0
    invoke-interface {p1, p0}, Lcom/google/android/gms/internal/measurement/p0;->o(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :catch_0
    move-exception v0

    .line 169
    move-object p0, v0

    .line 170
    iget-object p1, p2, LRe/u1;->a:LRe/R0;

    .line 171
    .line 172
    iget-object p1, p1, LRe/R0;->j:LRe/m0;

    .line 173
    .line 174
    invoke-static {p1}, LRe/R0;->h(LRe/x1;)V

    .line 175
    .line 176
    .line 177
    const-string p2, "Error returning double value to wrapper"

    .line 178
    .line 179
    iget-object p1, p1, LRe/m0;->j:LRe/o0;

    .line 180
    .line 181
    invoke-virtual {p1, p0, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :cond_3
    iget-object p2, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 186
    .line 187
    iget-object p2, p2, LRe/R0;->x:LRe/o4;

    .line 188
    .line 189
    invoke-static {p2}, LRe/R0;->g(LRe/u1;)V

    .line 190
    .line 191
    .line 192
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 193
    .line 194
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 195
    .line 196
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 197
    .line 198
    .line 199
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 200
    .line 201
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    new-instance v5, LRe/T0;

    .line 209
    .line 210
    const/4 v2, 0x1

    .line 211
    invoke-direct {v5, p0, v1, v2}, LRe/T0;-><init>(LRe/w1;Ljava/lang/Object;I)V

    .line 212
    .line 213
    .line 214
    const-wide/16 v2, 0x3a98

    .line 215
    .line 216
    const-string v4, "long test flag value"

    .line 217
    .line 218
    invoke-virtual/range {v0 .. v5}, LRe/O0;->n(Ljava/util/concurrent/atomic/AtomicReference;JLjava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    check-cast p0, Ljava/lang/Long;

    .line 223
    .line 224
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 225
    .line 226
    .line 227
    move-result-wide v0

    .line 228
    invoke-virtual {p2, p1, v0, v1}, LRe/o4;->G(Lcom/google/android/gms/internal/measurement/p0;J)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :cond_4
    iget-object p2, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 233
    .line 234
    iget-object p2, p2, LRe/R0;->x:LRe/o4;

    .line 235
    .line 236
    invoke-static {p2}, LRe/R0;->g(LRe/u1;)V

    .line 237
    .line 238
    .line 239
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 240
    .line 241
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 242
    .line 243
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 244
    .line 245
    .line 246
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 247
    .line 248
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    new-instance v5, LRe/e2;

    .line 256
    .line 257
    invoke-direct {v5, p0, v1}, LRe/e2;-><init>(LRe/I1;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 258
    .line 259
    .line 260
    const-wide/16 v2, 0x3a98

    .line 261
    .line 262
    const-string v4, "String test flag value"

    .line 263
    .line 264
    invoke-virtual/range {v0 .. v5}, LRe/O0;->n(Ljava/util/concurrent/atomic/AtomicReference;JLjava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    check-cast p0, Ljava/lang/String;

    .line 269
    .line 270
    invoke-virtual {p2, p0, p1}, LRe/o4;->M(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 271
    .line 272
    .line 273
    return-void
.end method

.method public getUserProperties(Ljava/lang/String;Ljava/lang/String;ZLcom/google/android/gms/internal/measurement/p0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->k:LRe/O0;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, LRe/v2;

    .line 12
    .line 13
    move-object v2, p0

    .line 14
    move-object v4, p1

    .line 15
    move-object v5, p2

    .line 16
    move v6, p3

    .line 17
    move-object v3, p4

    .line 18
    invoke-direct/range {v1 .. v6}, LRe/v2;-><init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/p0;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public initForTests(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public initialize(Lve/a;Lcom/google/android/gms/internal/measurement/x0;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-static {p1, p2, p3}, LRe/R0;->c(Landroid/content/Context;Lcom/google/android/gms/internal/measurement/x0;Ljava/lang/Long;)LRe/R0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object p0, v0, LRe/R0;->j:LRe/m0;

    .line 26
    .line 27
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 28
    .line 29
    .line 30
    const-string p1, "Attempting to initialize multiple times"

    .line 31
    .line 32
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public isDataCollectionEnabled(Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->k:LRe/O0;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, LRe/U2;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1}, LRe/U2;-><init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final j1(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->x:LRe/o4;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->g(LRe/u1;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, LRe/o4;->M(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public logEvent(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZZJ)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p2

    .line 13
    move-object v3, p3

    .line 14
    move v4, p4

    .line 15
    move v5, p5

    .line 16
    move-wide v6, p6

    .line 17
    invoke-virtual/range {v0 .. v7}, LRe/I1;->A(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZZJ)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public logEventAndBundle(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/measurement/p0;J)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Landroid/os/Bundle;

    .line 8
    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    invoke-direct {v0, p3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    :goto_0
    const-string v1, "_o"

    .line 19
    .line 20
    const-string v5, "app"

    .line 21
    .line 22
    invoke-virtual {v0, v1, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, LRe/G;

    .line 26
    .line 27
    new-instance v4, LRe/F;

    .line 28
    .line 29
    invoke-direct {v4, p3}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    move-object v3, p2

    .line 33
    move-wide v6, p5

    .line 34
    invoke-direct/range {v2 .. v7}, LRe/G;-><init>(Ljava/lang/String;LRe/F;Ljava/lang/String;J)V

    .line 35
    .line 36
    .line 37
    iget-object p2, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 38
    .line 39
    iget-object p2, p2, LRe/R0;->k:LRe/O0;

    .line 40
    .line 41
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 42
    .line 43
    .line 44
    new-instance p3, LRe/d1;

    .line 45
    .line 46
    invoke-direct {p3, p0, p4, v2, p1}, LRe/d1;-><init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/p0;LRe/G;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p3}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public logHealthData(ILjava/lang/String;Lve/a;Lve/a;Lve/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    move-object v6, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {p3}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    move-object v6, p3

    .line 14
    :goto_0
    if-nez p4, :cond_1

    .line 15
    .line 16
    move-object v7, v0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-static {p4}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    move-object v7, p3

    .line 23
    :goto_1
    if-nez p5, :cond_2

    .line 24
    .line 25
    :goto_2
    move-object v8, v0

    .line 26
    goto :goto_3

    .line 27
    :cond_2
    invoke-static {p5}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_2

    .line 32
    :goto_3
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 33
    .line 34
    iget-object v1, p0, LRe/R0;->j:LRe/m0;

    .line 35
    .line 36
    invoke-static {v1}, LRe/R0;->h(LRe/x1;)V

    .line 37
    .line 38
    .line 39
    const/4 v3, 0x1

    .line 40
    const/4 v4, 0x0

    .line 41
    move v2, p1

    .line 42
    move-object v5, p2

    .line 43
    invoke-virtual/range {v1 .. v8}, LRe/m0;->p(IZZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public onActivityCreated(Lve/a;Landroid/os/Bundle;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->onActivityCreatedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;J)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onActivityCreatedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;J)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p3, p3, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p3}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object p3, p3, LRe/I1;->c:LRe/r2;

    .line 12
    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 16
    .line 17
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 18
    .line 19
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LRe/I1;->E()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p3, p1, p2}, LRe/r2;->b(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public onActivityDestroyed(Lve/a;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->onActivityDestroyedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onActivityDestroyedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p2, p2, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p2}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p2, LRe/I1;->c:LRe/r2;

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 16
    .line 17
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 18
    .line 19
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LRe/I1;->E()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, p1}, LRe/r2;->a(Lcom/google/android/gms/internal/measurement/A0;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public onActivityPaused(Lve/a;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->onActivityPausedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onActivityPausedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p2, p2, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p2}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p2, LRe/I1;->c:LRe/r2;

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 16
    .line 17
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 18
    .line 19
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LRe/I1;->E()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, p1}, LRe/r2;->c(Lcom/google/android/gms/internal/measurement/A0;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public onActivityResumed(Lve/a;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->onActivityResumedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onActivityResumedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p2, p2, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p2}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p2, LRe/I1;->c:LRe/r2;

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 16
    .line 17
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 18
    .line 19
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LRe/I1;->E()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, p1}, LRe/r2;->e(Lcom/google/android/gms/internal/measurement/A0;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public onActivitySaveInstanceState(Lve/a;Lcom/google/android/gms/internal/measurement/p0;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->onActivitySaveInstanceStateByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;Lcom/google/android/gms/internal/measurement/p0;J)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onActivitySaveInstanceStateByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;Lcom/google/android/gms/internal/measurement/p0;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p3, p3, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p3}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object p3, p3, LRe/I1;->c:LRe/r2;

    .line 12
    .line 13
    new-instance p4, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {p4}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 21
    .line 22
    iget-object v0, v0, LRe/R0;->M:LRe/I1;

    .line 23
    .line 24
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, LRe/I1;->E()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p3, p1, p4}, LRe/r2;->d(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    :try_start_0
    invoke-interface {p2, p4}, Lcom/google/android/gms/internal/measurement/p0;->o(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catch_0
    move-exception p1

    .line 38
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 39
    .line 40
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 41
    .line 42
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 43
    .line 44
    .line 45
    const-string p2, "Error returning bundle value to wrapper"

    .line 46
    .line 47
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 48
    .line 49
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public onActivityStarted(Lve/a;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->onActivityStartedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onActivityStartedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p1, p1, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p1}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p1, LRe/I1;->c:LRe/r2;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 16
    .line 17
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 18
    .line 19
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LRe/I1;->E()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public onActivityStopped(Lve/a;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->onActivityStoppedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onActivityStoppedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p1, p1, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p1}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p1, LRe/I1;->c:LRe/r2;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 16
    .line 17
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 18
    .line 19
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LRe/I1;->E()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public performAction(Landroid/os/Bundle;Lcom/google/android/gms/internal/measurement/p0;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    invoke-interface {p2, p0}, Lcom/google/android/gms/internal/measurement/p0;->o(Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public registerOnMeasurementEventListener(Lcom/google/android/gms/internal/measurement/u0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->g:LF/a;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->g:LF/a;

    .line 8
    .line 9
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/u0;->a()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, LRe/H1;

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    new-instance v1, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$a;

    .line 26
    .line 27
    invoke-direct {v1, p0, p1}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$a;-><init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/u0;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->g:LF/a;

    .line 31
    .line 32
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/u0;->a()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v2, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 48
    .line 49
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 50
    .line 51
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, LRe/I1;->e:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 58
    .line 59
    invoke-virtual {p1, v1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-nez p1, :cond_1

    .line 64
    .line 65
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    const-string p1, "OnEventListener already registered"

    .line 70
    .line 71
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 72
    .line 73
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    return-void

    .line 77
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    throw p0
.end method

.method public resetAnalyticsData(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, LRe/I1;->J(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, LRe/i2;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1, p2}, LRe/i2;-><init>(LRe/I1;J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public retrieveAndUploadBatches(Lcom/google/android/gms/internal/measurement/q0;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-virtual {v1}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 4
    .line 5
    .line 6
    iget-object v0, v1, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 7
    .line 8
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 9
    .line 10
    sget-object v2, LRe/I;->Q0:LRe/S;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {v0, v3, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto/16 :goto_7

    .line 20
    .line 21
    :cond_0
    iget-object v0, v1, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 22
    .line 23
    iget-object v4, v0, LRe/R0;->M:LRe/I1;

    .line 24
    .line 25
    invoke-static {v4}, LRe/R0;->e(LRe/j0;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, v4, LRe/u1;->a:LRe/R0;

    .line 29
    .line 30
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 31
    .line 32
    invoke-virtual {v0, v3, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    goto/16 :goto_7

    .line 39
    .line 40
    :cond_1
    invoke-virtual {v4}, LRe/j0;->n()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, LRe/O0;->t()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 58
    .line 59
    const-string v1, "Cannot retrieve and upload batches from analytics worker thread"

    .line 60
    .line 61
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iget-object v0, v0, LRe/O0;->d:LRe/S0;

    .line 74
    .line 75
    if-ne v2, v0, :cond_3

    .line 76
    .line 77
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 82
    .line 83
    const-string v1, "Cannot retrieve and upload batches from analytics network thread"

    .line 84
    .line 85
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_3
    invoke-static {}, LRe/e;->g()Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 100
    .line 101
    const-string v1, "Cannot retrieve and upload batches from main thread"

    .line 102
    .line 103
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_4
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 112
    .line 113
    const-string v2, "[sgtm] Started client-side batch upload work."

    .line 114
    .line 115
    invoke-virtual {v0, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    const/4 v0, 0x0

    .line 119
    move v2, v0

    .line 120
    move v3, v2

    .line 121
    :goto_0
    if-nez v2, :cond_d

    .line 122
    .line 123
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    iget-object v5, v5, LRe/m0;->H:LRe/o0;

    .line 128
    .line 129
    const-string v6, "[sgtm] Getting upload batches from service (FE)"

    .line 130
    .line 131
    invoke-virtual {v5, v6}, LRe/o0;->b(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    new-instance v8, Ljava/util/concurrent/atomic/AtomicReference;

    .line 135
    .line 136
    invoke-direct {v8}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    const-string v11, "[sgtm] Getting upload batches"

    .line 144
    .line 145
    new-instance v12, LRe/Q1;

    .line 146
    .line 147
    invoke-direct {v12}, LRe/Q1;-><init>()V

    .line 148
    .line 149
    .line 150
    iput-object v4, v12, LRe/Q1;->b:Ljava/lang/Object;

    .line 151
    .line 152
    iput-object v8, v12, LRe/Q1;->c:Ljava/lang/Object;

    .line 153
    .line 154
    const-wide/16 v9, 0x2710

    .line 155
    .line 156
    invoke-virtual/range {v7 .. v12}, LRe/O0;->n(Ljava/util/concurrent/atomic/AtomicReference;JLjava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    check-cast v5, LRe/W3;

    .line 164
    .line 165
    if-eqz v5, :cond_d

    .line 166
    .line 167
    iget-object v6, v5, LRe/W3;->a:Ljava/util/List;

    .line 168
    .line 169
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    if-nez v6, :cond_d

    .line 174
    .line 175
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    iget-object v6, v6, LRe/m0;->H:LRe/o0;

    .line 180
    .line 181
    const-string v7, "[sgtm] Retrieved upload batches. count"

    .line 182
    .line 183
    iget-object v8, v5, LRe/W3;->a:Ljava/util/List;

    .line 184
    .line 185
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    invoke-virtual {v6, v8, v7}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    iget-object v6, v5, LRe/W3;->a:Ljava/util/List;

    .line 197
    .line 198
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    add-int/2addr v6, v0

    .line 203
    iget-object v0, v5, LRe/W3;->a:Ljava/util/List;

    .line 204
    .line 205
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    :cond_5
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-eqz v0, :cond_c

    .line 214
    .line 215
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    move-object v7, v0

    .line 220
    check-cast v7, LRe/R3;

    .line 221
    .line 222
    :try_start_0
    new-instance v0, Ljava/net/URI;

    .line 223
    .line 224
    iget-object v8, v7, LRe/R3;->c:Ljava/lang/String;

    .line 225
    .line 226
    invoke-direct {v0, v8}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0}, Ljava/net/URI;->toURL()Ljava/net/URL;

    .line 230
    .line 231
    .line 232
    move-result-object v12
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_1

    .line 233
    new-instance v8, Ljava/util/concurrent/atomic/AtomicReference;

    .line 234
    .line 235
    invoke-direct {v8}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 236
    .line 237
    .line 238
    iget-object v0, v4, LRe/u1;->a:LRe/R0;

    .line 239
    .line 240
    invoke-virtual {v0}, LRe/R0;->o()LRe/b0;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {v0}, LRe/j0;->n()V

    .line 245
    .line 246
    .line 247
    iget-object v9, v0, LRe/b0;->g:Ljava/lang/String;

    .line 248
    .line 249
    invoke-static {v9}, Lne/m;->h(Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    iget-object v11, v0, LRe/b0;->g:Ljava/lang/String;

    .line 253
    .line 254
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 259
    .line 260
    const-string v9, "[sgtm] Uploading data from app. row_id, url, uncompressed size"

    .line 261
    .line 262
    iget-wide v13, v7, LRe/R3;->a:J

    .line 263
    .line 264
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 265
    .line 266
    .line 267
    move-result-object v10

    .line 268
    iget-object v13, v7, LRe/R3;->c:Ljava/lang/String;

    .line 269
    .line 270
    iget-object v14, v7, LRe/R3;->b:[B

    .line 271
    .line 272
    array-length v14, v14

    .line 273
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 274
    .line 275
    .line 276
    move-result-object v14

    .line 277
    invoke-virtual {v0, v9, v10, v13, v14}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    iget-object v0, v7, LRe/R3;->g:Ljava/lang/String;

    .line 281
    .line 282
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-nez v0, :cond_6

    .line 287
    .line 288
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 293
    .line 294
    const-string v9, "[sgtm] Uploading data from app. row_id"

    .line 295
    .line 296
    iget-wide v13, v7, LRe/R3;->a:J

    .line 297
    .line 298
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 299
    .line 300
    .line 301
    move-result-object v10

    .line 302
    iget-object v13, v7, LRe/R3;->g:Ljava/lang/String;

    .line 303
    .line 304
    invoke-virtual {v0, v9, v10, v13}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    :cond_6
    new-instance v14, Ljava/util/HashMap;

    .line 308
    .line 309
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 310
    .line 311
    .line 312
    iget-object v0, v7, LRe/R3;->d:Landroid/os/Bundle;

    .line 313
    .line 314
    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    :cond_7
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 323
    .line 324
    .line 325
    move-result v9

    .line 326
    if-eqz v9, :cond_8

    .line 327
    .line 328
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v9

    .line 332
    check-cast v9, Ljava/lang/String;

    .line 333
    .line 334
    iget-object v10, v7, LRe/R3;->d:Landroid/os/Bundle;

    .line 335
    .line 336
    invoke-virtual {v10, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v10

    .line 340
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 341
    .line 342
    .line 343
    move-result v13

    .line 344
    if-nez v13, :cond_7

    .line 345
    .line 346
    invoke-virtual {v14, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    goto :goto_2

    .line 350
    :cond_8
    iget-object v0, v4, LRe/u1;->a:LRe/R0;

    .line 351
    .line 352
    iget-object v10, v0, LRe/R0;->T:LRe/w2;

    .line 353
    .line 354
    invoke-static {v10}, LRe/R0;->h(LRe/x1;)V

    .line 355
    .line 356
    .line 357
    iget-object v13, v7, LRe/R3;->b:[B

    .line 358
    .line 359
    new-instance v15, LRe/S1;

    .line 360
    .line 361
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 362
    .line 363
    .line 364
    iput-object v4, v15, LRe/S1;->a:LRe/I1;

    .line 365
    .line 366
    iput-object v8, v15, LRe/S1;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 367
    .line 368
    iput-object v7, v15, LRe/S1;->c:LRe/R3;

    .line 369
    .line 370
    invoke-virtual {v10}, LRe/x1;->h()V

    .line 371
    .line 372
    .line 373
    invoke-static {v12}, Lne/m;->h(Ljava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    invoke-static {v13}, Lne/m;->h(Ljava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v10}, LRe/u1;->k()LRe/O0;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    new-instance v9, LRe/y2;

    .line 384
    .line 385
    invoke-direct/range {v9 .. v15}, LRe/y2;-><init>(LRe/w2;Ljava/lang/String;Ljava/net/URL;[BLjava/util/HashMap;LRe/u2;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v0, v9}, LRe/O0;->p(Ljava/lang/Runnable;)V

    .line 389
    .line 390
    .line 391
    :try_start_1
    invoke-virtual {v4}, LRe/u1;->e()LRe/o4;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    iget-object v7, v0, LRe/u1;->a:LRe/R0;

    .line 396
    .line 397
    iget-object v7, v7, LRe/R0;->H:Lse/a;

    .line 398
    .line 399
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 400
    .line 401
    .line 402
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 403
    .line 404
    .line 405
    move-result-wide v9

    .line 406
    const-wide/32 v11, 0xea60

    .line 407
    .line 408
    .line 409
    add-long/2addr v9, v11

    .line 410
    monitor-enter v8
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 411
    :goto_3
    :try_start_2
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v7

    .line 415
    if-nez v7, :cond_9

    .line 416
    .line 417
    const-wide/16 v13, 0x0

    .line 418
    .line 419
    cmp-long v7, v11, v13

    .line 420
    .line 421
    if-lez v7, :cond_9

    .line 422
    .line 423
    invoke-virtual {v8, v11, v12}, Ljava/lang/Object;->wait(J)V

    .line 424
    .line 425
    .line 426
    iget-object v7, v0, LRe/u1;->a:LRe/R0;

    .line 427
    .line 428
    iget-object v7, v7, LRe/R0;->H:Lse/a;

    .line 429
    .line 430
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 431
    .line 432
    .line 433
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 434
    .line 435
    .line 436
    move-result-wide v11

    .line 437
    sub-long v11, v9, v11

    .line 438
    .line 439
    goto :goto_3

    .line 440
    :catchall_0
    move-exception v0

    .line 441
    goto :goto_4

    .line 442
    :cond_9
    monitor-exit v8

    .line 443
    goto :goto_5

    .line 444
    :goto_4
    monitor-exit v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 445
    :try_start_3
    throw v0
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0

    .line 446
    :catch_0
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 451
    .line 452
    const-string v7, "[sgtm] Interrupted waiting for uploading batch"

    .line 453
    .line 454
    invoke-virtual {v0, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    :goto_5
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    if-nez v0, :cond_a

    .line 462
    .line 463
    sget-object v0, LRe/C2;->zza:LRe/C2;

    .line 464
    .line 465
    goto :goto_6

    .line 466
    :cond_a
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    check-cast v0, LRe/C2;

    .line 471
    .line 472
    goto :goto_6

    .line 473
    :catch_1
    move-exception v0

    .line 474
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 475
    .line 476
    .line 477
    move-result-object v8

    .line 478
    iget-object v8, v8, LRe/m0;->f:LRe/o0;

    .line 479
    .line 480
    const-string v9, "[sgtm] Bad upload url for row_id"

    .line 481
    .line 482
    iget-object v10, v7, LRe/R3;->c:Ljava/lang/String;

    .line 483
    .line 484
    iget-wide v11, v7, LRe/R3;->a:J

    .line 485
    .line 486
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 487
    .line 488
    .line 489
    move-result-object v7

    .line 490
    invoke-virtual {v8, v9, v10, v7, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    sget-object v0, LRe/C2;->zzc:LRe/C2;

    .line 494
    .line 495
    :goto_6
    sget-object v7, LRe/C2;->zzb:LRe/C2;

    .line 496
    .line 497
    if-ne v0, v7, :cond_b

    .line 498
    .line 499
    add-int/lit8 v3, v3, 0x1

    .line 500
    .line 501
    goto/16 :goto_1

    .line 502
    .line 503
    :cond_b
    sget-object v7, LRe/C2;->zzd:LRe/C2;

    .line 504
    .line 505
    if-ne v0, v7, :cond_5

    .line 506
    .line 507
    const/4 v2, 0x1

    .line 508
    :cond_c
    move v0, v6

    .line 509
    goto/16 :goto_0

    .line 510
    .line 511
    :cond_d
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 512
    .line 513
    .line 514
    move-result-object v2

    .line 515
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 516
    .line 517
    const-string v4, "[sgtm] Completed client-side batch upload work. total, success"

    .line 518
    .line 519
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    invoke-virtual {v2, v4, v0, v3}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 528
    .line 529
    .line 530
    invoke-static/range {p0 .. p1}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->$r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/q0;)V

    .line 531
    .line 532
    .line 533
    :goto_7
    return-void
.end method

.method public setConditionalUserProperty(Landroid/os/Bundle;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 7
    .line 8
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 9
    .line 10
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 11
    .line 12
    .line 13
    const-string p1, "Conditional user property must not be null"

    .line 14
    .line 15
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 22
    .line 23
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 24
    .line 25
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, p2, p3}, LRe/I1;->w(Landroid/os/Bundle;J)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public setConsent(Landroid/os/Bundle;J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, LRe/P1;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p0, v1, LRe/P1;->a:LRe/I1;

    .line 21
    .line 22
    iput-object p1, v1, LRe/P1;->b:Landroid/os/Bundle;

    .line 23
    .line 24
    iput-wide p2, v1, LRe/P1;->c:J

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LRe/O0;->s(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public setConsentThirdParty(Landroid/os/Bundle;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    const/16 v0, -0x14

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0, p2, p3}, LRe/I1;->v(Landroid/os/Bundle;IJ)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setCurrentScreen(Lve/a;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    move-object v0, p0

    .line 18
    move-object v2, p2

    .line 19
    move-object v3, p3

    .line 20
    move-wide v4, p4

    .line 21
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->setCurrentScreenByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;Ljava/lang/String;Ljava/lang/String;J)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public setCurrentScreenByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->L:LRe/F2;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    iget-object p4, p0, LRe/u1;->a:LRe/R0;

    .line 12
    .line 13
    iget-object p4, p4, LRe/R0;->g:LRe/j;

    .line 14
    .line 15
    invoke-virtual {p4}, LRe/j;->t()Z

    .line 16
    .line 17
    .line 18
    move-result p4

    .line 19
    if-nez p4, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 26
    .line 27
    const-string p1, "setCurrentScreen cannot be called while screen reporting is disabled."

    .line 28
    .line 29
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object p4, p0, LRe/F2;->c:LRe/D2;

    .line 34
    .line 35
    if-nez p4, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 42
    .line 43
    const-string p1, "setCurrentScreen cannot be called while no activity active"

    .line 44
    .line 45
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    iget-object p5, p0, LRe/F2;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 50
    .line 51
    iget v0, p1, Lcom/google/android/gms/internal/measurement/A0;->a:I

    .line 52
    .line 53
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p5, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p5

    .line 61
    if-nez p5, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 68
    .line 69
    const-string p1, "setCurrentScreen must be called with an activity in the activity lifecycle"

    .line 70
    .line 71
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    if-nez p3, :cond_3

    .line 76
    .line 77
    iget-object p3, p1, Lcom/google/android/gms/internal/measurement/A0;->b:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p0, p3}, LRe/F2;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    :cond_3
    iget-object p5, p4, LRe/D2;->b:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {p5, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p5

    .line 89
    iget-object p4, p4, LRe/D2;->a:Ljava/lang/String;

    .line 90
    .line 91
    invoke-static {p4, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p4

    .line 95
    if-eqz p5, :cond_4

    .line 96
    .line 97
    if-eqz p4, :cond_4

    .line 98
    .line 99
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 104
    .line 105
    const-string p1, "setCurrentScreen cannot be called with the same class and name"

    .line 106
    .line 107
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_4
    const/16 p4, 0x1f4

    .line 112
    .line 113
    if-eqz p2, :cond_6

    .line 114
    .line 115
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 116
    .line 117
    .line 118
    move-result p5

    .line 119
    if-lez p5, :cond_5

    .line 120
    .line 121
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result p5

    .line 125
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 126
    .line 127
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 128
    .line 129
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    if-le p5, p4, :cond_6

    .line 133
    .line 134
    :cond_5
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 139
    .line 140
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    const-string p2, "Invalid screen name length in setCurrentScreen. Length"

    .line 149
    .line 150
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_6
    if-eqz p3, :cond_8

    .line 155
    .line 156
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 157
    .line 158
    .line 159
    move-result p5

    .line 160
    if-lez p5, :cond_7

    .line 161
    .line 162
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 163
    .line 164
    .line 165
    move-result p5

    .line 166
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 167
    .line 168
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 169
    .line 170
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    if-le p5, p4, :cond_8

    .line 174
    .line 175
    :cond_7
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 180
    .line 181
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    const-string p2, "Invalid class name length in setCurrentScreen. Length"

    .line 190
    .line 191
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_8
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 196
    .line 197
    .line 198
    move-result-object p4

    .line 199
    iget-object p4, p4, LRe/m0;->H:LRe/o0;

    .line 200
    .line 201
    if-nez p2, :cond_9

    .line 202
    .line 203
    const-string p5, "null"

    .line 204
    .line 205
    goto :goto_0

    .line 206
    :cond_9
    move-object p5, p2

    .line 207
    :goto_0
    const-string v0, "Setting current screen to name, class"

    .line 208
    .line 209
    invoke-virtual {p4, v0, p5, p3}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    new-instance p4, LRe/D2;

    .line 213
    .line 214
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 215
    .line 216
    .line 217
    move-result-object p5

    .line 218
    invoke-virtual {p5}, LRe/o4;->r0()J

    .line 219
    .line 220
    .line 221
    move-result-wide v0

    .line 222
    invoke-direct {p4, p2, p3, v0, v1}, LRe/D2;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    .line 223
    .line 224
    .line 225
    iget-object p2, p0, LRe/F2;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 226
    .line 227
    iget p3, p1, Lcom/google/android/gms/internal/measurement/A0;->a:I

    .line 228
    .line 229
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 230
    .line 231
    .line 232
    move-result-object p3

    .line 233
    invoke-virtual {p2, p3, p4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/A0;->b:Ljava/lang/String;

    .line 237
    .line 238
    const/4 p2, 0x1

    .line 239
    invoke-virtual {p0, p1, p4, p2}, LRe/F2;->t(Ljava/lang/String;LRe/D2;Z)V

    .line 240
    .line 241
    .line 242
    return-void
.end method

.method public setDataCollectionEnabled(Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, LRe/Z1;

    .line 19
    .line 20
    invoke-direct {v1, p0, p1}, LRe/Z1;-><init>(LRe/I1;Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public setDefaultEventParameters(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    new-instance p1, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 22
    .line 23
    .line 24
    move-object p1, v0

    .line 25
    :goto_0
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, LRe/N1;

    .line 30
    .line 31
    invoke-direct {v1}, LRe/N1;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p0, v1, LRe/N1;->b:Ljava/lang/Object;

    .line 35
    .line 36
    iput-object p1, v1, LRe/N1;->c:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public setEventInterceptor(Lcom/google/android/gms/internal/measurement/u0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$b;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$b;-><init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/u0;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 10
    .line 11
    iget-object p1, p1, LRe/R0;->k:LRe/O0;

    .line 12
    .line 13
    invoke-static {p1}, LRe/R0;->h(LRe/x1;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, LRe/O0;->t()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 23
    .line 24
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 25
    .line 26
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, LRe/O;->g()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LRe/I1;->d:LRe/E1;

    .line 36
    .line 37
    if-eq v0, p1, :cond_1

    .line 38
    .line 39
    if-nez p1, :cond_0

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 p1, 0x0

    .line 44
    :goto_0
    const-string v1, "EventInterceptor already set."

    .line 45
    .line 46
    invoke-static {v1, p1}, Lne/m;->j(Ljava/lang/String;Z)V

    .line 47
    .line 48
    .line 49
    :cond_1
    iput-object v0, p0, LRe/I1;->d:LRe/E1;

    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    iget-object p1, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 53
    .line 54
    iget-object p1, p1, LRe/R0;->k:LRe/O0;

    .line 55
    .line 56
    invoke-static {p1}, LRe/R0;->h(LRe/x1;)V

    .line 57
    .line 58
    .line 59
    new-instance v1, Lcom/google/android/gms/measurement/internal/a;

    .line 60
    .line 61
    invoke-direct {v1, p0, v0}, Lcom/google/android/gms/measurement/internal/a;-><init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$b;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public setInstanceIdProvider(Lcom/google/android/gms/internal/measurement/v0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setMeasurementEnabled(ZJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    new-instance p3, LRe/o2;

    .line 23
    .line 24
    invoke-direct {p3, p0, p1}, LRe/o2;-><init>(LRe/I1;Ljava/lang/Boolean;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, p3}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public setMinimumSessionDuration(J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setSessionTimeoutDuration(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, LRe/b2;

    .line 16
    .line 17
    invoke-direct {v1, p0, p1, p2}, LRe/b2;-><init>(LRe/I1;J)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public setSgtmDebugInfo(Landroid/content/Intent;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string p1, "Activity intent has no data. Preview Mode was not enabled."

    .line 22
    .line 23
    iget-object p0, p0, LRe/m0;->x:LRe/o0;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const-string v0, "sgtm_debug_enable"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    const-string v2, "1"

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const-string v0, "sgtm_preview_key"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    const-string v0, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: "

    .line 65
    .line 66
    iget-object p0, p0, LRe/m0;->x:LRe/o0;

    .line 67
    .line 68
    invoke-virtual {p0, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object p0, v1, LRe/R0;->g:LRe/j;

    .line 72
    .line 73
    iput-object p1, p0, LRe/j;->c:Ljava/lang/String;

    .line 74
    .line 75
    :cond_2
    return-void

    .line 76
    :cond_3
    :goto_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    const-string p1, "[sgtm] Preview Mode was not enabled."

    .line 81
    .line 82
    iget-object p0, p0, LRe/m0;->x:LRe/o0;

    .line 83
    .line 84
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object p0, v1, LRe/R0;->g:LRe/j;

    .line 88
    .line 89
    const/4 p1, 0x0

    .line 90
    iput-object p1, p0, LRe/j;->c:Ljava/lang/String;

    .line 91
    .line 92
    return-void
.end method

.method public setUserId(Ljava/lang/String;J)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 5
    .line 6
    iget-object v0, p0, LRe/R0;->M:LRe/I1;

    .line 7
    .line 8
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    iget-object p0, v0, LRe/u1;->a:LRe/R0;

    .line 20
    .line 21
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 22
    .line 23
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "User ID must be non-empty or null"

    .line 27
    .line 28
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 29
    .line 30
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    invoke-virtual {v0}, LRe/u1;->k()LRe/O0;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    new-instance v1, LRe/M1;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v0, v1, LRe/M1;->a:LRe/I1;

    .line 44
    .line 45
    iput-object p1, v1, LRe/M1;->b:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {p0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 48
    .line 49
    .line 50
    const/4 v4, 0x1

    .line 51
    const/4 v1, 0x0

    .line 52
    const-string v2, "_id"

    .line 53
    .line 54
    move-object v3, p1

    .line 55
    move-wide v5, p2

    .line 56
    invoke-virtual/range {v0 .. v6}, LRe/I1;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public setUserProperty(Ljava/lang/String;Ljava/lang/String;Lve/a;ZJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    invoke-static {p3}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 9
    .line 10
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 11
    .line 12
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual/range {p0 .. p6}, LRe/I1;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public unregisterOnMeasurementEventListener(Lcom/google/android/gms/internal/measurement/u0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->g:LF/a;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->g:LF/a;

    .line 8
    .line 9
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/u0;->a()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, LRe/H1;

    .line 22
    .line 23
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    new-instance v1, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$a;

    .line 27
    .line 28
    invoke-direct {v1, p0, p1}, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$a;-><init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/u0;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 32
    .line 33
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 34
    .line 35
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, LRe/I1;->e:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_1

    .line 48
    .line 49
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    const-string p1, "OnEventListener had not been registered"

    .line 54
    .line 55
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 56
    .line 57
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void

    .line 61
    :catchall_0
    move-exception p0

    .line 62
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    throw p0
.end method
