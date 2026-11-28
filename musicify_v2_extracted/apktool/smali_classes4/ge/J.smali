.class public final Lge/J;
.super Lne/g;
.source "MusicApp"


# static fields
.field public static final A0:Ljava/lang/Object;

.field public static final y0:Lge/b;

.field public static final z0:Ljava/lang/Object;


# instance fields
.field public f0:Lbe/d;

.field public final g0:Lcom/google/android/gms/cast/CastDevice;

.field public final h0:Lce/W;

.field public final i0:Ljava/util/HashMap;

.field public final j0:J

.field public final k0:Landroid/os/Bundle;

.field public l0:Lge/I;

.field public m0:Ljava/lang/String;

.field public n0:Z

.field public o0:Z

.field public p0:Z

.field public q0:D

.field public r0:Lbe/y;

.field public s0:I

.field public t0:I

.field public u0:Ljava/lang/String;

.field public v0:Ljava/lang/String;

.field public w0:Landroid/os/Bundle;

.field public final x0:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "CastClientImpl"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lge/J;->y0:Lge/b;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lge/J;->z0:Ljava/lang/Object;

    .line 17
    .line 18
    new-instance v0, Ljava/lang/Object;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lge/J;->A0:Ljava/lang/Object;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lne/d;Lcom/google/android/gms/cast/CastDevice;JLce/W;Landroid/os/Bundle;Lle/y;Lle/y;)V
    .locals 7

    .line 1
    const/16 v3, 0xa

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object/from16 v5, p9

    .line 8
    .line 9
    move-object/from16 v6, p10

    .line 10
    .line 11
    invoke-direct/range {v0 .. v6}, Lne/g;-><init>(Landroid/content/Context;Landroid/os/Looper;ILne/d;Lle/d;Lle/k;)V

    .line 12
    .line 13
    .line 14
    iput-object p4, p0, Lge/J;->g0:Lcom/google/android/gms/cast/CastDevice;

    .line 15
    .line 16
    iput-object p7, p0, Lge/J;->h0:Lce/W;

    .line 17
    .line 18
    iput-wide p5, p0, Lge/J;->j0:J

    .line 19
    .line 20
    iput-object p8, p0, Lge/J;->k0:Landroid/os/Bundle;

    .line 21
    .line 22
    new-instance p1, Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lge/J;->i0:Ljava/util/HashMap;

    .line 28
    .line 29
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 30
    .line 31
    const-wide/16 p2, 0x0

    .line 32
    .line 33
    invoke-direct {p1, p2, p3}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 34
    .line 35
    .line 36
    new-instance p1, Ljava/util/HashMap;

    .line 37
    .line 38
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lge/J;->x0:Ljava/util/HashMap;

    .line 42
    .line 43
    const/4 p1, -0x1

    .line 44
    iput p1, p0, Lge/J;->s0:I

    .line 45
    .line 46
    iput p1, p0, Lge/J;->t0:I

    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    iput-object p1, p0, Lge/J;->f0:Lbe/d;

    .line 50
    .line 51
    iput-object p1, p0, Lge/J;->m0:Ljava/lang/String;

    .line 52
    .line 53
    const-wide/16 p2, 0x0

    .line 54
    .line 55
    iput-wide p2, p0, Lge/J;->q0:D

    .line 56
    .line 57
    invoke-virtual {p0}, Lge/J;->I()V

    .line 58
    .line 59
    .line 60
    const/4 p2, 0x0

    .line 61
    iput-boolean p2, p0, Lge/J;->n0:Z

    .line 62
    .line 63
    iput-object p1, p0, Lge/J;->r0:Lbe/y;

    .line 64
    .line 65
    invoke-virtual {p0}, Lge/J;->I()V

    .line 66
    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public final A()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "com.google.android.gms.cast.internal.ICastDeviceController"

    .line 2
    .line 3
    return-object p0
.end method

.method public final B()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE"

    .line 2
    .line 3
    return-object p0
.end method

.method public final D(Lje/b;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lne/b;->D(Lje/b;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lge/J;->K()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final E(ILandroid/os/IBinder;Landroid/os/Bundle;I)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "in onPostInitHandler; statusCode=%d"

    .line 10
    .line 11
    sget-object v2, Lge/J;->y0:Lge/b;

    .line 12
    .line 13
    invoke-virtual {v2, v1, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const/16 v0, 0x8fc

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    if-ne p1, v0, :cond_1

    .line 22
    .line 23
    :cond_0
    iput-boolean v1, p0, Lge/J;->o0:Z

    .line 24
    .line 25
    iput-boolean v1, p0, Lge/J;->p0:Z

    .line 26
    .line 27
    :cond_1
    if-ne p1, v0, :cond_2

    .line 28
    .line 29
    new-instance p1, Landroid/os/Bundle;

    .line 30
    .line 31
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lge/J;->w0:Landroid/os/Bundle;

    .line 35
    .line 36
    const-string v0, "com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING"

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 39
    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    :cond_2
    invoke-super {p0, p1, p2, p3, p4}, Lne/b;->E(ILandroid/os/IBinder;Landroid/os/Bundle;I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final I()V
    .locals 2

    .line 1
    iget-object p0, p0, Lge/J;->g0:Lcom/google/android/gms/cast/CastDevice;

    .line 2
    .line 3
    const-string v0, "device should not be null"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0x800

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/gms/cast/CastDevice;->j:Lge/D;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lge/D;->a(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x4

    .line 20
    invoke-virtual {v1, v0}, Lge/D;->a(I)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-virtual {v1, v0}, Lge/D;->a(I)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    const-string v0, "Chromecast Audio"

    .line 34
    .line 35
    iget-object p0, p0, Lcom/google/android/gms/cast/CastDevice;->e:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method

.method public final J(IJ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lge/J;->x0:Ljava/util/HashMap;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p0, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Lle/c;

    .line 13
    .line 14
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    new-instance p0, Lcom/google/android/gms/common/api/Status;

    .line 18
    .line 19
    const/4 p3, 0x0

    .line 20
    invoke-direct {p0, p1, p3, p3, p3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p2, p0}, Lle/c;->a(Lke/k;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw p1
.end method

.method public final K()V
    .locals 3

    .line 1
    sget-object v0, Lge/J;->y0:Lge/b;

    .line 2
    .line 3
    const-string v1, "removing all MessageReceivedCallbacks"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    invoke-virtual {v0, v1, v2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lge/J;->i0:Ljava/util/HashMap;

    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    invoke-virtual {p0}, Ljava/util/HashMap;->clear()V

    .line 15
    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v0
.end method

.method public final j()V
    .locals 6

    .line 1
    iget-object v0, p0, Lge/J;->l0:Lge/I;

    .line 2
    .line 3
    invoke-virtual {p0}, Lne/b;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lge/J;->y0:Lge/b;

    .line 16
    .line 17
    const-string v2, "disconnect(); ServiceListener=%s, isConnected=%b"

    .line 18
    .line 19
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lge/J;->l0:Lge/I;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    iput-object v2, p0, Lge/J;->l0:Lge/I;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v0, v0, Lge/I;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lge/J;

    .line 37
    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v4, -0x1

    .line 42
    iput v4, v0, Lge/J;->s0:I

    .line 43
    .line 44
    iput v4, v0, Lge/J;->t0:I

    .line 45
    .line 46
    iput-object v2, v0, Lge/J;->f0:Lbe/d;

    .line 47
    .line 48
    iput-object v2, v0, Lge/J;->m0:Ljava/lang/String;

    .line 49
    .line 50
    const-wide/16 v4, 0x0

    .line 51
    .line 52
    iput-wide v4, v0, Lge/J;->q0:D

    .line 53
    .line 54
    invoke-virtual {v0}, Lge/J;->I()V

    .line 55
    .line 56
    .line 57
    iput-boolean v3, v0, Lge/J;->n0:Z

    .line 58
    .line 59
    iput-object v2, v0, Lge/J;->r0:Lbe/y;

    .line 60
    .line 61
    move-object v2, v0

    .line 62
    :goto_0
    if-nez v2, :cond_1

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_1
    invoke-virtual {p0}, Lge/J;->K()V

    .line 66
    .line 67
    .line 68
    :try_start_0
    invoke-virtual {p0}, Lne/b;->z()Landroid/os/IInterface;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Lge/j;

    .line 73
    .line 74
    invoke-static {}, Lcom/google/android/gms/internal/cast/s2;->a()Lke/c;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/a;->s()Landroid/os/Parcel;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/cast/c0;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 83
    .line 84
    .line 85
    const/4 v2, 0x1

    .line 86
    invoke-virtual {v0, v4, v2}, Lcom/google/android/gms/internal/cast/a;->M3(Landroid/os/Parcel;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :catchall_0
    move-exception v0

    .line 91
    goto :goto_2

    .line 92
    :catch_0
    :try_start_1
    const-string v0, "Error while disconnecting the controller interface"

    .line 93
    .line 94
    new-array v2, v3, [Ljava/lang/Object;

    .line 95
    .line 96
    invoke-virtual {v1, v0, v2}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    .line 98
    .line 99
    :goto_1
    invoke-super {p0}, Lne/b;->j()V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :goto_2
    invoke-super {p0}, Lne/b;->j()V

    .line 104
    .line 105
    .line 106
    throw v0

    .line 107
    :cond_2
    :goto_3
    new-array p0, v3, [Ljava/lang/Object;

    .line 108
    .line 109
    const-string v0, "already disposed, so short-circuiting"

    .line 110
    .line 111
    invoke-virtual {v1, v0, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public final m()I
    .locals 0

    .line 1
    const p0, 0xc35000

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final synthetic s(Landroid/os/IBinder;)Landroid/os/IInterface;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const-string p0, "com.google.android.gms.cast.internal.ICastDeviceController"

    .line 6
    .line 7
    invoke-interface {p1, p0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    instance-of v0, p0, Lge/j;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p0, Lge/j;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_1
    new-instance p0, Lge/j;

    .line 19
    .line 20
    invoke-direct {p0, p1}, Lge/j;-><init>(Landroid/os/IBinder;)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public final w()Landroid/os/Bundle;
    .locals 2

    .line 1
    iget-object v0, p0, Lge/J;->w0:Landroid/os/Bundle;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-object v1, p0, Lge/J;->w0:Landroid/os/Bundle;

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    return-object v1
.end method

.method public final x()Landroid/os/Bundle;
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lge/J;->u0:Ljava/lang/String;

    .line 7
    .line 8
    iget-object v2, p0, Lge/J;->v0:Ljava/lang/String;

    .line 9
    .line 10
    filled-new-array {v1, v2}, [Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s"

    .line 15
    .line 16
    sget-object v3, Lge/J;->y0:Lge/b;

    .line 17
    .line 18
    invoke-virtual {v3, v2, v1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lge/J;->g0:Lcom/google/android/gms/cast/CastDevice;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const-string v2, "com.google.android.gms.cast.EXTRA_CAST_DEVICE"

    .line 27
    .line 28
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 29
    .line 30
    .line 31
    const-string v1, "com.google.android.gms.cast.EXTRA_CAST_FLAGS"

    .line 32
    .line 33
    iget-wide v2, p0, Lge/J;->j0:J

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lge/J;->k0:Landroid/os/Bundle;

    .line 39
    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    new-instance v1, Lge/I;

    .line 46
    .line 47
    invoke-direct {v1, p0}, Lge/I;-><init>(Lge/J;)V

    .line 48
    .line 49
    .line 50
    iput-object v1, p0, Lge/J;->l0:Lge/I;

    .line 51
    .line 52
    new-instance v2, Lcom/google/android/gms/common/internal/BinderWrapper;

    .line 53
    .line 54
    invoke-direct {v2, v1}, Lcom/google/android/gms/common/internal/BinderWrapper;-><init>(Lge/I;)V

    .line 55
    .line 56
    .line 57
    const-string v1, "listener"

    .line 58
    .line 59
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lge/J;->u0:Ljava/lang/String;

    .line 63
    .line 64
    if-eqz v1, :cond_1

    .line 65
    .line 66
    const-string v2, "last_application_id"

    .line 67
    .line 68
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object p0, p0, Lge/J;->v0:Ljava/lang/String;

    .line 72
    .line 73
    if-eqz p0, :cond_1

    .line 74
    .line 75
    const-string v1, "last_session_id"

    .line 76
    .line 77
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    return-object v0
.end method
