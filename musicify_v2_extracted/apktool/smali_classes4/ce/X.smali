.class public final Lce/X;
.super Lbe/k0;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lce/e;


# direct methods
.method public synthetic constructor <init>(Lce/e;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lce/X;->a:Lce/e;

    .line 5
    .line 6
    invoke-direct {p0}, Lbe/k0;-><init>()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object p0, p0, Lce/X;->a:Lce/e;

    .line 2
    .line 3
    iget-object v0, p0, Lce/e;->e:Lce/v;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    :try_start_0
    iget-object v0, p0, Lce/e;->j:Lde/h;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lde/h;->x()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lce/e;->e:Lce/v;

    .line 16
    .line 17
    invoke-interface {v0}, Lce/v;->o3()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    const-class v0, Lce/v;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "onConnected"

    .line 28
    .line 29
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, Lce/e;->n:Lge/b;

    .line 34
    .line 35
    const-string v2, "Unable to call %s on %s."

    .line 36
    .line 37
    invoke-virtual {v1, v2, v0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    iget-object p0, p0, Lce/e;->m:Lcom/google/android/gms/internal/cast/n5;

    .line 41
    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    new-instance v0, Lcom/google/android/gms/internal/cast/l0;

    .line 45
    .line 46
    const/4 v1, 0x3

    .line 47
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 48
    .line 49
    .line 50
    new-instance v1, Lcom/google/android/gms/internal/cast/m0;

    .line 51
    .line 52
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/n5;->a:Lcom/google/android/gms/internal/cast/G6;

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_1
    return-void
.end method

.method public final b(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lce/X;->a:Lce/e;

    .line 2
    .line 3
    iget-object p0, p0, Lce/e;->e:Lce/v;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    new-instance v0, Lje/b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p1, v1, v1}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v0}, Lce/v;->G1(Lje/b;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    const-class p0, Lce/v;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string p1, "onConnectionFailed"

    .line 25
    .line 26
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Lce/e;->n:Lge/b;

    .line 31
    .line 32
    const-string v0, "Unable to call %s on %s."

    .line 33
    .line 34
    invoke-virtual {p1, v0, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final c(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lce/X;->a:Lce/e;

    .line 2
    .line 3
    iget-object p0, p0, Lce/e;->e:Lce/v;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    invoke-interface {p0, p1}, Lce/v;->m(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catch_0
    const-class p0, Lce/v;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string p1, "onConnectionSuspended"

    .line 19
    .line 20
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    sget-object p1, Lce/e;->n:Lge/b;

    .line 25
    .line 26
    const-string v0, "Unable to call %s on %s."

    .line 27
    .line 28
    invoke-virtual {p1, v0, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final d(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lce/X;->a:Lce/e;

    .line 2
    .line 3
    iget-object p0, p0, Lce/e;->e:Lce/v;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    new-instance v0, Lje/b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p1, v1, v1}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v0}, Lce/v;->G1(Lje/b;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    const-class p0, Lce/v;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string p1, "onDisconnected"

    .line 25
    .line 26
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Lce/e;->n:Lge/b;

    .line 31
    .line 32
    const-string v0, "Unable to call %s on %s."

    .line 33
    .line 34
    invoke-virtual {p1, v0, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
