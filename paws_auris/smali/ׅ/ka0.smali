.class public final Lׅ/ka0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/Handler$Callback;


# static fields
.field public static final P:Lcom/google/android/gms/common/api/Status;

.field public static p:Lׅ/ka0;

.field public static final Р:Lcom/google/android/gms/common/api/Status;

.field public static final р:Ljava/lang/Object;


# instance fields
.field public A:Lׅ/xd2;

.field public B:Z

.field public volatile H:Z

.field public final K:Lׅ/n9;

.field public final X:Lׅ/vb1;

.field public final x:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final y:Ljava/util/concurrent/atomic/AtomicInteger;

.field public А:Lcom/google/android/gms/common/internal/TelemetryData;

.field public В:J

.field public final К:Lׅ/n9;

.field public final Н:Lׅ/fd;

.field public final Х:Lׅ/ga0;

.field public final у:Lj$/util/concurrent/ConcurrentHashMap;

.field public final х:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const-string v2, "Sign-out occurred while this API call was in progress."

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lׅ/ka0;->Р:Lcom/google/android/gms/common/api/Status;

    .line 11
    .line 12
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 13
    .line 14
    const-string v2, "The user must be signed in to make this API call."

    .line 15
    .line 16
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lׅ/ka0;->P:Lcom/google/android/gms/common/api/Status;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/Object;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lׅ/ka0;->р:Ljava/lang/Object;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;)V
    .locals 6

    .line 1
    sget-object v0, Lׅ/ga0;->A:Lׅ/ga0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v1, 0x2710

    .line 7
    .line 8
    iput-wide v1, p0, Lׅ/ka0;->В:J

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-boolean v1, p0, Lׅ/ka0;->B:Z

    .line 12
    .line 13
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v2, p0, Lׅ/ka0;->x:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    .line 21
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    invoke-direct {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v2, p0, Lׅ/ka0;->y:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 27
    .line 28
    new-instance v2, Lj$/util/concurrent/ConcurrentHashMap;

    .line 29
    .line 30
    const/4 v4, 0x5

    .line 31
    const/high16 v5, 0x3f400000    # 0.75f

    .line 32
    .line 33
    invoke-direct {v2, v4, v5, v3}, Lj$/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 34
    .line 35
    .line 36
    iput-object v2, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 37
    .line 38
    new-instance v2, Lׅ/n9;

    .line 39
    .line 40
    invoke-direct {v2, v1}, Lׅ/n9;-><init>(I)V

    .line 41
    .line 42
    .line 43
    iput-object v2, p0, Lׅ/ka0;->К:Lׅ/n9;

    .line 44
    .line 45
    new-instance v2, Lׅ/n9;

    .line 46
    .line 47
    invoke-direct {v2, v1}, Lׅ/n9;-><init>(I)V

    .line 48
    .line 49
    .line 50
    iput-object v2, p0, Lׅ/ka0;->K:Lׅ/n9;

    .line 51
    .line 52
    iput-boolean v3, p0, Lׅ/ka0;->H:Z

    .line 53
    .line 54
    iput-object p1, p0, Lׅ/ka0;->х:Landroid/content/Context;

    .line 55
    .line 56
    new-instance v2, Lׅ/fd;

    .line 57
    .line 58
    const/4 v4, 0x3

    .line 59
    invoke-direct {v2, p2, p0, v4}, Lׅ/fd;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;I)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 63
    .line 64
    .line 65
    iput-object v2, p0, Lׅ/ka0;->Н:Lׅ/fd;

    .line 66
    .line 67
    iput-object v0, p0, Lׅ/ka0;->Х:Lׅ/ga0;

    .line 68
    .line 69
    new-instance p2, Lׅ/vb1;

    .line 70
    .line 71
    const/16 v0, 0x14

    .line 72
    .line 73
    invoke-direct {p2, v0}, Lׅ/vb1;-><init>(I)V

    .line 74
    .line 75
    .line 76
    iput-object p2, p0, Lׅ/ka0;->X:Lׅ/vb1;

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    sget-object p2, Lׅ/cy0;->K:Ljava/lang/Boolean;

    .line 83
    .line 84
    if-nez p2, :cond_1

    .line 85
    .line 86
    invoke-static {}, Lׅ/u31;->С()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_0

    .line 91
    .line 92
    const-string p2, "android.hardware.type.automotive"

    .line 93
    .line 94
    invoke-virtual {p1, p2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_0

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    const/4 v3, 0x0

    .line 102
    :goto_0
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    sput-object p1, Lׅ/cy0;->K:Ljava/lang/Boolean;

    .line 107
    .line 108
    :cond_1
    sget-object p1, Lׅ/cy0;->K:Ljava/lang/Boolean;

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_2

    .line 115
    .line 116
    iput-boolean v1, p0, Lׅ/ka0;->H:Z

    .line 117
    .line 118
    :cond_2
    const/4 p1, 0x6

    .line 119
    invoke-virtual {v2, p1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {v2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public static A(Landroid/content/Context;)Lׅ/ka0;
    .locals 4

    .line 1
    sget-object v0, Lׅ/ka0;->р:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/ka0;->p:Lׅ/ka0;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lׅ/er2;->В()Landroid/os/HandlerThread;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v2, Lׅ/ka0;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sget-object v3, Lׅ/ga0;->А:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-direct {v2, p0, v1}, Lׅ/ka0;-><init>(Landroid/content/Context;Landroid/os/Looper;)V

    .line 25
    .line 26
    .line 27
    sput-object v2, Lׅ/ka0;->p:Lׅ/ka0;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    :goto_0
    sget-object p0, Lׅ/ka0;->p:Lׅ/ka0;

    .line 33
    .line 34
    monitor-exit v0

    .line 35
    return-object p0

    .line 36
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p0
.end method

.method public static А(Lׅ/b6;Lcom/google/android/gms/common/ConnectionResult;)Lcom/google/android/gms/common/api/Status;
    .locals 5

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    iget-object p0, p0, Lׅ/b6;->B:Lׅ/i7;

    .line 4
    .line 5
    iget-object p0, p0, Lׅ/i7;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    new-instance v4, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x3f

    .line 28
    .line 29
    add-int/2addr v2, v3

    .line 30
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 31
    .line 32
    .line 33
    const-string v2, "API: "

    .line 34
    .line 35
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p0, " is not available on this device. Connection failed with: "

    .line 42
    .line 43
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    const/16 v1, 0x11

    .line 54
    .line 55
    iget-object v2, p1, Lcom/google/android/gms/common/ConnectionResult;->X:Landroid/app/PendingIntent;

    .line 56
    .line 57
    invoke-direct {v0, v1, p0, v2, p1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 58
    .line 59
    .line 60
    return-object v0
.end method


# virtual methods
.method public final B(Lׅ/xz1;ILׅ/fa0;)V
    .locals 8

    .line 1
    if-eqz p2, :cond_6

    .line 2
    .line 3
    iget-object v3, p3, Lׅ/fa0;->Х:Lׅ/b6;

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/ka0;->х()Z

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Lׅ/nk1;->В()Lׅ/nk1;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    iget-object p3, p3, Lׅ/nk1;->В:Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    if-eqz p3, :cond_3

    .line 20
    .line 21
    iget-boolean v1, p3, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->A:Z

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    iget-boolean p3, p3, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->X:Z

    .line 26
    .line 27
    iget-object v1, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lׅ/bd2;

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    iget-object v2, v1, Lׅ/bd2;->х:Lׅ/y5;

    .line 38
    .line 39
    instance-of v4, v2, Lׅ/ed;

    .line 40
    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    check-cast v2, Lׅ/ed;

    .line 44
    .line 45
    iget-object v4, v2, Lׅ/ed;->C:Lcom/google/android/gms/common/internal/zzj;

    .line 46
    .line 47
    if-eqz v4, :cond_1

    .line 48
    .line 49
    invoke-virtual {v2}, Lׅ/ed;->Р()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-nez v4, :cond_1

    .line 54
    .line 55
    invoke-static {v1, v2, p2}, Lׅ/ed2;->В(Lׅ/bd2;Lׅ/ed;I)Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    if-eqz p3, :cond_2

    .line 60
    .line 61
    iget v2, v1, Lׅ/bd2;->Р:I

    .line 62
    .line 63
    add-int/2addr v2, v0

    .line 64
    iput v2, v1, Lׅ/bd2;->Р:I

    .line 65
    .line 66
    iget-boolean v0, p3, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;->X:Z

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    move v0, p3

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    :goto_0
    const/4 p2, 0x0

    .line 72
    move-object v1, p0

    .line 73
    goto :goto_3

    .line 74
    :cond_3
    :goto_1
    new-instance p3, Lׅ/ed2;

    .line 75
    .line 76
    const-wide/16 v1, 0x0

    .line 77
    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 81
    .line 82
    .line 83
    move-result-wide v4

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    move-wide v4, v1

    .line 86
    :goto_2
    if-eqz v0, :cond_5

    .line 87
    .line 88
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 89
    .line 90
    .line 91
    move-result-wide v1

    .line 92
    :cond_5
    move-object v0, p3

    .line 93
    move-wide v6, v1

    .line 94
    move-object v1, p0

    .line 95
    move v2, p2

    .line 96
    invoke-direct/range {v0 .. v7}, Lׅ/ed2;-><init>(Lׅ/ka0;ILׅ/b6;JJ)V

    .line 97
    .line 98
    .line 99
    move-object p2, v0

    .line 100
    :goto_3
    if-eqz p2, :cond_7

    .line 101
    .line 102
    iget-object p1, p1, Lׅ/xz1;->В:Lׅ/kx0;

    .line 103
    .line 104
    iget-object p3, v1, Lׅ/ka0;->Н:Lׅ/fd;

    .line 105
    .line 106
    new-instance v0, Lׅ/q9;

    .line 107
    .line 108
    const/4 v2, 0x3

    .line 109
    invoke-direct {v0, p3, v2}, Lׅ/q9;-><init>(Landroid/os/Handler;I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    new-instance p3, Lׅ/fp2;

    .line 116
    .line 117
    invoke-direct {p3, v0, p2}, Lׅ/fp2;-><init>(Ljava/util/concurrent/Executor;Lׅ/wz0;)V

    .line 118
    .line 119
    .line 120
    iget-object p2, p1, Lׅ/kx0;->А:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast p2, Lׅ/b62;

    .line 123
    .line 124
    invoke-virtual {p2, p3}, Lׅ/b62;->В(Lׅ/fp2;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1}, Lׅ/kx0;->Р()V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :cond_6
    move-object v1, p0

    .line 132
    :cond_7
    return-void
.end method

.method public final X(Lcom/google/android/gms/common/ConnectionResult;I)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/ka0;->Х(Lcom/google/android/gms/common/ConnectionResult;I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x5

    .line 8
    const/4 v1, 0x0

    .line 9
    iget-object v2, p0, Lׅ/ka0;->Н:Lׅ/fd;

    .line 10
    .line 11
    invoke-virtual {v2, v0, p2, v1, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 14

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const-wide/32 v3, 0x493e0

    .line 7
    .line 8
    .line 9
    const/16 v5, 0x11

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x1

    .line 14
    packed-switch v0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    add-int/lit8 p1, p1, 0x14

    .line 28
    .line 29
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 30
    .line 31
    .line 32
    const-string p1, "Unknown message id: "

    .line 33
    .line 34
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string v0, "GoogleApiManager"

    .line 45
    .line 46
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    return v6

    .line 50
    :pswitch_0
    iput-boolean v6, p0, Lׅ/ka0;->B:Z

    .line 51
    .line 52
    return v8

    .line 53
    :pswitch_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Lׅ/fd2;

    .line 56
    .line 57
    iget-wide v3, p1, Lׅ/fd2;->А:J

    .line 58
    .line 59
    const-wide/16 v9, 0x0

    .line 60
    .line 61
    cmp-long v0, v3, v9

    .line 62
    .line 63
    if-nez v0, :cond_1

    .line 64
    .line 65
    new-instance v0, Lcom/google/android/gms/common/internal/TelemetryData;

    .line 66
    .line 67
    iget v3, p1, Lׅ/fd2;->B:I

    .line 68
    .line 69
    iget-object p1, p1, Lׅ/fd2;->В:Lcom/google/android/gms/common/internal/MethodInvocation;

    .line 70
    .line 71
    new-array v4, v8, [Lcom/google/android/gms/common/internal/MethodInvocation;

    .line 72
    .line 73
    aput-object p1, v4, v6

    .line 74
    .line 75
    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-direct {v0, v3, p1}, Lcom/google/android/gms/common/internal/TelemetryData;-><init>(ILjava/util/List;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lׅ/ka0;->A:Lׅ/xd2;

    .line 83
    .line 84
    if-nez p1, :cond_0

    .line 85
    .line 86
    iget-object p1, p0, Lׅ/ka0;->х:Landroid/content/Context;

    .line 87
    .line 88
    sget-object v3, Lׅ/g02;->B:Lׅ/g02;

    .line 89
    .line 90
    new-instance v4, Lׅ/xd2;

    .line 91
    .line 92
    sget-object v5, Lׅ/xd2;->К:Lׅ/i7;

    .line 93
    .line 94
    sget-object v7, Lׅ/ea0;->А:Lׅ/ea0;

    .line 95
    .line 96
    invoke-direct {v4, p1, v5, v3, v7}, Lׅ/fa0;-><init>(Landroid/content/Context;Lׅ/i7;Lׅ/x5;Lׅ/ea0;)V

    .line 97
    .line 98
    .line 99
    iput-object v4, p0, Lׅ/ka0;->A:Lׅ/xd2;

    .line 100
    .line 101
    :cond_0
    iget-object p1, p0, Lׅ/ka0;->A:Lׅ/xd2;

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    invoke-static {}, Lׅ/wz1;->B()Lׅ/wz1;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    new-array v4, v8, [Lcom/google/android/gms/common/Feature;

    .line 111
    .line 112
    sget-object v5, Lׅ/pd2;->В:Lcom/google/android/gms/common/Feature;

    .line 113
    .line 114
    aput-object v5, v4, v6

    .line 115
    .line 116
    iput-object v4, v3, Lׅ/wz1;->В:[Lcom/google/android/gms/common/Feature;

    .line 117
    .line 118
    iput-boolean v6, v3, Lׅ/wz1;->B:Z

    .line 119
    .line 120
    new-instance v4, Lׅ/ip1;

    .line 121
    .line 122
    invoke-direct {v4, v1, v0}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iput-object v4, v3, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 126
    .line 127
    invoke-virtual {v3}, Lׅ/wz1;->В()Lׅ/wz1;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {p1, v2, v0}, Lׅ/fa0;->А(ILׅ/wz1;)Lׅ/kx0;

    .line 132
    .line 133
    .line 134
    return v8

    .line 135
    :cond_1
    iget-object v0, p0, Lׅ/ka0;->А:Lcom/google/android/gms/common/internal/TelemetryData;

    .line 136
    .line 137
    if-eqz v0, :cond_8

    .line 138
    .line 139
    iget-object v9, v0, Lcom/google/android/gms/common/internal/TelemetryData;->A:Ljava/util/List;

    .line 140
    .line 141
    iget v0, v0, Lcom/google/android/gms/common/internal/TelemetryData;->B:I

    .line 142
    .line 143
    iget v10, p1, Lׅ/fd2;->B:I

    .line 144
    .line 145
    if-ne v0, v10, :cond_4

    .line 146
    .line 147
    if-eqz v9, :cond_2

    .line 148
    .line 149
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    iget v9, p1, Lׅ/fd2;->A:I

    .line 154
    .line 155
    if-lt v0, v9, :cond_2

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_2
    iget-object v0, p0, Lׅ/ka0;->А:Lcom/google/android/gms/common/internal/TelemetryData;

    .line 159
    .line 160
    iget-object v1, p1, Lׅ/fd2;->В:Lcom/google/android/gms/common/internal/MethodInvocation;

    .line 161
    .line 162
    iget-object v2, v0, Lcom/google/android/gms/common/internal/TelemetryData;->A:Ljava/util/List;

    .line 163
    .line 164
    if-nez v2, :cond_3

    .line 165
    .line 166
    new-instance v2, Ljava/util/ArrayList;

    .line 167
    .line 168
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 169
    .line 170
    .line 171
    iput-object v2, v0, Lcom/google/android/gms/common/internal/TelemetryData;->A:Ljava/util/List;

    .line 172
    .line 173
    :cond_3
    iget-object v0, v0, Lcom/google/android/gms/common/internal/TelemetryData;->A:Ljava/util/List;

    .line 174
    .line 175
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_4
    :goto_0
    iget-object v0, p0, Lׅ/ka0;->Н:Lׅ/fd;

    .line 180
    .line 181
    invoke-virtual {v0, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 182
    .line 183
    .line 184
    iget-object v0, p0, Lׅ/ka0;->А:Lcom/google/android/gms/common/internal/TelemetryData;

    .line 185
    .line 186
    if-eqz v0, :cond_8

    .line 187
    .line 188
    iget v9, v0, Lcom/google/android/gms/common/internal/TelemetryData;->B:I

    .line 189
    .line 190
    if-gtz v9, :cond_5

    .line 191
    .line 192
    invoke-virtual {p0}, Lׅ/ka0;->х()Z

    .line 193
    .line 194
    .line 195
    move-result v9

    .line 196
    if-eqz v9, :cond_7

    .line 197
    .line 198
    :cond_5
    iget-object v9, p0, Lׅ/ka0;->A:Lׅ/xd2;

    .line 199
    .line 200
    if-nez v9, :cond_6

    .line 201
    .line 202
    iget-object v9, p0, Lׅ/ka0;->х:Landroid/content/Context;

    .line 203
    .line 204
    sget-object v10, Lׅ/g02;->B:Lׅ/g02;

    .line 205
    .line 206
    new-instance v11, Lׅ/xd2;

    .line 207
    .line 208
    sget-object v12, Lׅ/xd2;->К:Lׅ/i7;

    .line 209
    .line 210
    sget-object v13, Lׅ/ea0;->А:Lׅ/ea0;

    .line 211
    .line 212
    invoke-direct {v11, v9, v12, v10, v13}, Lׅ/fa0;-><init>(Landroid/content/Context;Lׅ/i7;Lׅ/x5;Lׅ/ea0;)V

    .line 213
    .line 214
    .line 215
    iput-object v11, p0, Lׅ/ka0;->A:Lׅ/xd2;

    .line 216
    .line 217
    :cond_6
    iget-object v9, p0, Lׅ/ka0;->A:Lׅ/xd2;

    .line 218
    .line 219
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 220
    .line 221
    .line 222
    invoke-static {}, Lׅ/wz1;->B()Lׅ/wz1;

    .line 223
    .line 224
    .line 225
    move-result-object v10

    .line 226
    new-array v11, v8, [Lcom/google/android/gms/common/Feature;

    .line 227
    .line 228
    sget-object v12, Lׅ/pd2;->В:Lcom/google/android/gms/common/Feature;

    .line 229
    .line 230
    aput-object v12, v11, v6

    .line 231
    .line 232
    iput-object v11, v10, Lׅ/wz1;->В:[Lcom/google/android/gms/common/Feature;

    .line 233
    .line 234
    iput-boolean v6, v10, Lׅ/wz1;->B:Z

    .line 235
    .line 236
    new-instance v6, Lׅ/ip1;

    .line 237
    .line 238
    invoke-direct {v6, v1, v0}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    iput-object v6, v10, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 242
    .line 243
    invoke-virtual {v10}, Lׅ/wz1;->В()Lׅ/wz1;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {v9, v2, v0}, Lׅ/fa0;->А(ILׅ/wz1;)Lׅ/kx0;

    .line 248
    .line 249
    .line 250
    :cond_7
    iput-object v7, p0, Lׅ/ka0;->А:Lcom/google/android/gms/common/internal/TelemetryData;

    .line 251
    .line 252
    :cond_8
    :goto_1
    iget-object v0, p0, Lׅ/ka0;->А:Lcom/google/android/gms/common/internal/TelemetryData;

    .line 253
    .line 254
    if-nez v0, :cond_22

    .line 255
    .line 256
    new-instance v0, Ljava/util/ArrayList;

    .line 257
    .line 258
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 259
    .line 260
    .line 261
    iget-object v1, p1, Lׅ/fd2;->В:Lcom/google/android/gms/common/internal/MethodInvocation;

    .line 262
    .line 263
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    new-instance v1, Lcom/google/android/gms/common/internal/TelemetryData;

    .line 267
    .line 268
    iget p1, p1, Lׅ/fd2;->B:I

    .line 269
    .line 270
    invoke-direct {v1, p1, v0}, Lcom/google/android/gms/common/internal/TelemetryData;-><init>(ILjava/util/List;)V

    .line 271
    .line 272
    .line 273
    iput-object v1, p0, Lׅ/ka0;->А:Lcom/google/android/gms/common/internal/TelemetryData;

    .line 274
    .line 275
    iget-object p1, p0, Lׅ/ka0;->Н:Lׅ/fd;

    .line 276
    .line 277
    invoke-virtual {p1, v5}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-virtual {p1, v0, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 282
    .line 283
    .line 284
    return v8

    .line 285
    :pswitch_2
    iget-object p1, p0, Lׅ/ka0;->А:Lcom/google/android/gms/common/internal/TelemetryData;

    .line 286
    .line 287
    if-eqz p1, :cond_22

    .line 288
    .line 289
    iget v0, p1, Lcom/google/android/gms/common/internal/TelemetryData;->B:I

    .line 290
    .line 291
    if-gtz v0, :cond_9

    .line 292
    .line 293
    invoke-virtual {p0}, Lׅ/ka0;->х()Z

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    if-eqz v0, :cond_b

    .line 298
    .line 299
    :cond_9
    iget-object v0, p0, Lׅ/ka0;->A:Lׅ/xd2;

    .line 300
    .line 301
    if-nez v0, :cond_a

    .line 302
    .line 303
    iget-object v0, p0, Lׅ/ka0;->х:Landroid/content/Context;

    .line 304
    .line 305
    sget-object v3, Lׅ/g02;->B:Lׅ/g02;

    .line 306
    .line 307
    new-instance v4, Lׅ/xd2;

    .line 308
    .line 309
    sget-object v5, Lׅ/xd2;->К:Lׅ/i7;

    .line 310
    .line 311
    sget-object v9, Lׅ/ea0;->А:Lׅ/ea0;

    .line 312
    .line 313
    invoke-direct {v4, v0, v5, v3, v9}, Lׅ/fa0;-><init>(Landroid/content/Context;Lׅ/i7;Lׅ/x5;Lׅ/ea0;)V

    .line 314
    .line 315
    .line 316
    iput-object v4, p0, Lׅ/ka0;->A:Lׅ/xd2;

    .line 317
    .line 318
    :cond_a
    iget-object v0, p0, Lׅ/ka0;->A:Lׅ/xd2;

    .line 319
    .line 320
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    invoke-static {}, Lׅ/wz1;->B()Lׅ/wz1;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    new-array v4, v8, [Lcom/google/android/gms/common/Feature;

    .line 328
    .line 329
    sget-object v5, Lׅ/pd2;->В:Lcom/google/android/gms/common/Feature;

    .line 330
    .line 331
    aput-object v5, v4, v6

    .line 332
    .line 333
    iput-object v4, v3, Lׅ/wz1;->В:[Lcom/google/android/gms/common/Feature;

    .line 334
    .line 335
    iput-boolean v6, v3, Lׅ/wz1;->B:Z

    .line 336
    .line 337
    new-instance v4, Lׅ/ip1;

    .line 338
    .line 339
    invoke-direct {v4, v1, p1}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    iput-object v4, v3, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 343
    .line 344
    invoke-virtual {v3}, Lׅ/wz1;->В()Lׅ/wz1;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    invoke-virtual {v0, v2, p1}, Lׅ/fa0;->А(ILׅ/wz1;)Lׅ/kx0;

    .line 349
    .line 350
    .line 351
    :cond_b
    iput-object v7, p0, Lׅ/ka0;->А:Lcom/google/android/gms/common/internal/TelemetryData;

    .line 352
    .line 353
    return v8

    .line 354
    :pswitch_3
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 355
    .line 356
    check-cast p1, Lׅ/cd2;

    .line 357
    .line 358
    iget-object v0, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 359
    .line 360
    iget-object v2, p1, Lׅ/cd2;->В:Lׅ/b6;

    .line 361
    .line 362
    invoke-virtual {v0, v2}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    if-eqz v2, :cond_22

    .line 367
    .line 368
    iget-object v2, p1, Lׅ/cd2;->В:Lׅ/b6;

    .line 369
    .line 370
    invoke-virtual {v0, v2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    check-cast v0, Lׅ/bd2;

    .line 375
    .line 376
    iget-object v2, v0, Lׅ/bd2;->Н:Ljava/util/ArrayList;

    .line 377
    .line 378
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    if-eqz v2, :cond_22

    .line 383
    .line 384
    iget-object v2, v0, Lׅ/bd2;->P:Lׅ/ka0;

    .line 385
    .line 386
    iget-object v3, v2, Lׅ/ka0;->Н:Lׅ/fd;

    .line 387
    .line 388
    const/16 v4, 0xf

    .line 389
    .line 390
    invoke-virtual {v3, v4, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    iget-object v2, v2, Lׅ/ka0;->Н:Lׅ/fd;

    .line 394
    .line 395
    invoke-virtual {v2, v1, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    iget-object p1, p1, Lׅ/cd2;->B:Lcom/google/android/gms/common/Feature;

    .line 399
    .line 400
    iget-object v1, v0, Lׅ/bd2;->A:Ljava/util/LinkedList;

    .line 401
    .line 402
    new-instance v2, Ljava/util/ArrayList;

    .line 403
    .line 404
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    .line 405
    .line 406
    .line 407
    move-result v3

    .line 408
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 409
    .line 410
    .line 411
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 412
    .line 413
    .line 414
    move-result-object v3

    .line 415
    :cond_c
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 416
    .line 417
    .line 418
    move-result v4

    .line 419
    if-eqz v4, :cond_e

    .line 420
    .line 421
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    check-cast v4, Lׅ/jd2;

    .line 426
    .line 427
    if-eqz v4, :cond_c

    .line 428
    .line 429
    invoke-virtual {v4, v0}, Lׅ/jd2;->В(Lׅ/bd2;)[Lcom/google/android/gms/common/Feature;

    .line 430
    .line 431
    .line 432
    move-result-object v5

    .line 433
    if-eqz v5, :cond_c

    .line 434
    .line 435
    array-length v7, v5

    .line 436
    const/4 v9, 0x0

    .line 437
    :goto_3
    if-ge v9, v7, :cond_c

    .line 438
    .line 439
    aget-object v10, v5, v9

    .line 440
    .line 441
    invoke-static {v10, p1}, Lׅ/cm2;->О(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    move-result v10

    .line 445
    if-eqz v10, :cond_d

    .line 446
    .line 447
    if-ltz v9, :cond_c

    .line 448
    .line 449
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    goto :goto_2

    .line 453
    :cond_d
    add-int/lit8 v9, v9, 0x1

    .line 454
    .line 455
    goto :goto_3

    .line 456
    :cond_e
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    :goto_4
    if-ge v6, v0, :cond_22

    .line 461
    .line 462
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v3

    .line 466
    check-cast v3, Lׅ/jd2;

    .line 467
    .line 468
    invoke-virtual {v1, v3}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    new-instance v4, Lׅ/d52;

    .line 472
    .line 473
    invoke-direct {v4, p1}, Lׅ/d52;-><init>(Lcom/google/android/gms/common/Feature;)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v3, v4}, Lׅ/jd2;->A(Ljava/lang/Exception;)V

    .line 477
    .line 478
    .line 479
    add-int/lit8 v6, v6, 0x1

    .line 480
    .line 481
    goto :goto_4

    .line 482
    :pswitch_4
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 483
    .line 484
    check-cast p1, Lׅ/cd2;

    .line 485
    .line 486
    iget-object v0, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 487
    .line 488
    iget-object v1, p1, Lׅ/cd2;->В:Lׅ/b6;

    .line 489
    .line 490
    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result v1

    .line 494
    if-eqz v1, :cond_22

    .line 495
    .line 496
    iget-object v1, p1, Lׅ/cd2;->В:Lׅ/b6;

    .line 497
    .line 498
    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    check-cast v0, Lׅ/bd2;

    .line 503
    .line 504
    iget-object v1, v0, Lׅ/bd2;->Н:Ljava/util/ArrayList;

    .line 505
    .line 506
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 507
    .line 508
    .line 509
    move-result p1

    .line 510
    if-nez p1, :cond_f

    .line 511
    .line 512
    goto/16 :goto_10

    .line 513
    .line 514
    :cond_f
    iget-boolean p1, v0, Lׅ/bd2;->K:Z

    .line 515
    .line 516
    if-nez p1, :cond_22

    .line 517
    .line 518
    iget-object p1, v0, Lׅ/bd2;->х:Lׅ/y5;

    .line 519
    .line 520
    check-cast p1, Lׅ/ed;

    .line 521
    .line 522
    invoke-virtual {p1}, Lׅ/ed;->H()Z

    .line 523
    .line 524
    .line 525
    move-result p1

    .line 526
    if-nez p1, :cond_10

    .line 527
    .line 528
    invoke-virtual {v0}, Lׅ/bd2;->Р()V

    .line 529
    .line 530
    .line 531
    return v8

    .line 532
    :cond_10
    invoke-virtual {v0}, Lׅ/bd2;->A()V

    .line 533
    .line 534
    .line 535
    return v8

    .line 536
    :pswitch_5
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 537
    .line 538
    invoke-static {p1}, Lׅ/fw1;->A(Ljava/lang/Object;)Ljava/lang/ClassCastException;

    .line 539
    .line 540
    .line 541
    move-result-object p1

    .line 542
    throw p1

    .line 543
    :pswitch_6
    iget-object v0, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 544
    .line 545
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 546
    .line 547
    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v1

    .line 551
    if-eqz v1, :cond_22

    .line 552
    .line 553
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 554
    .line 555
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object p1

    .line 559
    check-cast p1, Lׅ/bd2;

    .line 560
    .line 561
    iget-object v0, p1, Lׅ/bd2;->P:Lׅ/ka0;

    .line 562
    .line 563
    iget-object v0, v0, Lׅ/ka0;->Н:Lׅ/fd;

    .line 564
    .line 565
    invoke-static {v0}, Lׅ/uh;->y(Landroid/os/Handler;)V

    .line 566
    .line 567
    .line 568
    iget-object v0, p1, Lׅ/bd2;->х:Lׅ/y5;

    .line 569
    .line 570
    check-cast v0, Lׅ/ed;

    .line 571
    .line 572
    invoke-virtual {v0}, Lׅ/ed;->H()Z

    .line 573
    .line 574
    .line 575
    move-result v1

    .line 576
    if-eqz v1, :cond_13

    .line 577
    .line 578
    iget-object v1, p1, Lׅ/bd2;->y:Ljava/util/HashMap;

    .line 579
    .line 580
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 581
    .line 582
    .line 583
    move-result v1

    .line 584
    if-eqz v1, :cond_13

    .line 585
    .line 586
    iget-object v1, p1, Lׅ/bd2;->X:Lׅ/vb1;

    .line 587
    .line 588
    iget-object v2, v1, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 589
    .line 590
    check-cast v2, Ljava/util/Map;

    .line 591
    .line 592
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 593
    .line 594
    .line 595
    move-result v2

    .line 596
    if-eqz v2, :cond_12

    .line 597
    .line 598
    iget-object v1, v1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 599
    .line 600
    check-cast v1, Ljava/util/Map;

    .line 601
    .line 602
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 603
    .line 604
    .line 605
    move-result v1

    .line 606
    if-nez v1, :cond_11

    .line 607
    .line 608
    goto :goto_5

    .line 609
    :cond_11
    const-string p1, "Timing out service connection."

    .line 610
    .line 611
    invoke-virtual {v0, p1}, Lׅ/ed;->х(Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    return v8

    .line 615
    :cond_12
    :goto_5
    invoke-virtual {p1}, Lׅ/bd2;->x()V

    .line 616
    .line 617
    .line 618
    :cond_13
    return v8

    .line 619
    :pswitch_7
    iget-object v0, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 620
    .line 621
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 622
    .line 623
    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 624
    .line 625
    .line 626
    move-result v1

    .line 627
    if-eqz v1, :cond_22

    .line 628
    .line 629
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 630
    .line 631
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object p1

    .line 635
    check-cast p1, Lׅ/bd2;

    .line 636
    .line 637
    iget-object v0, p1, Lׅ/bd2;->P:Lׅ/ka0;

    .line 638
    .line 639
    iget-object v1, v0, Lׅ/ka0;->Н:Lׅ/fd;

    .line 640
    .line 641
    invoke-static {v1}, Lׅ/uh;->y(Landroid/os/Handler;)V

    .line 642
    .line 643
    .line 644
    iget-boolean v1, p1, Lׅ/bd2;->K:Z

    .line 645
    .line 646
    if-eqz v1, :cond_22

    .line 647
    .line 648
    if-eqz v1, :cond_14

    .line 649
    .line 650
    iget-object v1, p1, Lׅ/bd2;->P:Lׅ/ka0;

    .line 651
    .line 652
    iget-object v1, v1, Lׅ/ka0;->Н:Lׅ/fd;

    .line 653
    .line 654
    iget-object v2, p1, Lׅ/bd2;->Х:Lׅ/b6;

    .line 655
    .line 656
    const/16 v3, 0xb

    .line 657
    .line 658
    invoke-virtual {v1, v3, v2}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 659
    .line 660
    .line 661
    const/16 v3, 0x9

    .line 662
    .line 663
    invoke-virtual {v1, v3, v2}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 664
    .line 665
    .line 666
    iput-boolean v6, p1, Lׅ/bd2;->K:Z

    .line 667
    .line 668
    :cond_14
    iget-object v1, v0, Lׅ/ka0;->х:Landroid/content/Context;

    .line 669
    .line 670
    iget-object v0, v0, Lׅ/ka0;->Х:Lׅ/ga0;

    .line 671
    .line 672
    sget v2, Lׅ/ha0;->В:I

    .line 673
    .line 674
    invoke-virtual {v0, v1, v2}, Lׅ/ha0;->B(Landroid/content/Context;I)I

    .line 675
    .line 676
    .line 677
    move-result v0

    .line 678
    const/16 v1, 0x12

    .line 679
    .line 680
    if-ne v0, v1, :cond_15

    .line 681
    .line 682
    const-string v0, "Connection timed out waiting for Google Play services update to complete."

    .line 683
    .line 684
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 685
    .line 686
    const/16 v2, 0x15

    .line 687
    .line 688
    invoke-direct {v1, v2, v0, v7, v7}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 689
    .line 690
    .line 691
    goto :goto_6

    .line 692
    :cond_15
    const-string v0, "API failed to connect while resuming due to an unknown error."

    .line 693
    .line 694
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 695
    .line 696
    const/16 v2, 0x16

    .line 697
    .line 698
    invoke-direct {v1, v2, v0, v7, v7}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 699
    .line 700
    .line 701
    :goto_6
    invoke-virtual {p1, v1}, Lׅ/bd2;->X(Lcom/google/android/gms/common/api/Status;)V

    .line 702
    .line 703
    .line 704
    iget-object p1, p1, Lׅ/bd2;->х:Lׅ/y5;

    .line 705
    .line 706
    const-string v0, "Timing out connection while resuming."

    .line 707
    .line 708
    check-cast p1, Lׅ/ed;

    .line 709
    .line 710
    invoke-virtual {p1, v0}, Lׅ/ed;->х(Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    return v8

    .line 714
    :pswitch_8
    iget-object p1, p0, Lׅ/ka0;->K:Lׅ/n9;

    .line 715
    .line 716
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 717
    .line 718
    .line 719
    new-instance v0, Lׅ/g9;

    .line 720
    .line 721
    invoke-direct {v0, p1}, Lׅ/g9;-><init>(Lׅ/n9;)V

    .line 722
    .line 723
    .line 724
    :cond_16
    :goto_7
    invoke-virtual {v0}, Lׅ/g9;->hasNext()Z

    .line 725
    .line 726
    .line 727
    move-result v1

    .line 728
    if-eqz v1, :cond_17

    .line 729
    .line 730
    invoke-virtual {v0}, Lׅ/g9;->next()Ljava/lang/Object;

    .line 731
    .line 732
    .line 733
    move-result-object v1

    .line 734
    check-cast v1, Lׅ/b6;

    .line 735
    .line 736
    iget-object v2, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 737
    .line 738
    invoke-virtual {v2, v1}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v1

    .line 742
    check-cast v1, Lׅ/bd2;

    .line 743
    .line 744
    if-eqz v1, :cond_16

    .line 745
    .line 746
    invoke-virtual {v1}, Lׅ/bd2;->H()V

    .line 747
    .line 748
    .line 749
    goto :goto_7

    .line 750
    :cond_17
    invoke-virtual {p1}, Lׅ/n9;->clear()V

    .line 751
    .line 752
    .line 753
    return v8

    .line 754
    :pswitch_9
    iget-object v0, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 755
    .line 756
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 757
    .line 758
    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 759
    .line 760
    .line 761
    move-result v1

    .line 762
    if-eqz v1, :cond_22

    .line 763
    .line 764
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 765
    .line 766
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 767
    .line 768
    .line 769
    move-result-object p1

    .line 770
    check-cast p1, Lׅ/bd2;

    .line 771
    .line 772
    iget-object v0, p1, Lׅ/bd2;->P:Lׅ/ka0;

    .line 773
    .line 774
    iget-object v0, v0, Lׅ/ka0;->Н:Lׅ/fd;

    .line 775
    .line 776
    invoke-static {v0}, Lׅ/uh;->y(Landroid/os/Handler;)V

    .line 777
    .line 778
    .line 779
    iget-boolean v0, p1, Lׅ/bd2;->K:Z

    .line 780
    .line 781
    if-eqz v0, :cond_22

    .line 782
    .line 783
    invoke-virtual {p1}, Lׅ/bd2;->Р()V

    .line 784
    .line 785
    .line 786
    return v8

    .line 787
    :pswitch_a
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 788
    .line 789
    check-cast p1, Lׅ/fa0;

    .line 790
    .line 791
    invoke-virtual {p0, p1}, Lׅ/ka0;->В(Lׅ/fa0;)Lׅ/bd2;

    .line 792
    .line 793
    .line 794
    return v8

    .line 795
    :pswitch_b
    iget-object p1, p0, Lׅ/ka0;->х:Landroid/content/Context;

    .line 796
    .line 797
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 798
    .line 799
    .line 800
    move-result-object v0

    .line 801
    instance-of v0, v0, Landroid/app/Application;

    .line 802
    .line 803
    if-eqz v0, :cond_22

    .line 804
    .line 805
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 806
    .line 807
    .line 808
    move-result-object p1

    .line 809
    check-cast p1, Landroid/app/Application;

    .line 810
    .line 811
    sget-object v0, Lׅ/dc;->y:Lׅ/dc;

    .line 812
    .line 813
    monitor-enter v0

    .line 814
    :try_start_0
    iget-boolean v1, v0, Lׅ/dc;->x:Z

    .line 815
    .line 816
    if-nez v1, :cond_18

    .line 817
    .line 818
    invoke-virtual {p1, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 819
    .line 820
    .line 821
    invoke-virtual {p1, v0}, Landroid/app/Application;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 822
    .line 823
    .line 824
    iput-boolean v8, v0, Lׅ/dc;->x:Z

    .line 825
    .line 826
    goto :goto_8

    .line 827
    :catchall_0
    move-exception p1

    .line 828
    goto :goto_b

    .line 829
    :cond_18
    :goto_8
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 830
    new-instance p1, Lׅ/zc2;

    .line 831
    .line 832
    invoke-direct {p1, p0}, Lׅ/zc2;-><init>(Lׅ/ka0;)V

    .line 833
    .line 834
    .line 835
    invoke-virtual {v0, p1}, Lׅ/dc;->В(Lׅ/zc2;)V

    .line 836
    .line 837
    .line 838
    iget-object p1, v0, Lׅ/dc;->B:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 839
    .line 840
    iget-object v0, v0, Lׅ/dc;->A:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 841
    .line 842
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 843
    .line 844
    .line 845
    move-result v1

    .line 846
    if-nez v1, :cond_1a

    .line 847
    .line 848
    invoke-static {}, Lׅ/fo;->H()Z

    .line 849
    .line 850
    .line 851
    move-result v1

    .line 852
    if-nez v1, :cond_19

    .line 853
    .line 854
    new-instance v1, Landroid/app/ActivityManager$RunningAppProcessInfo;

    .line 855
    .line 856
    invoke-direct {v1}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    .line 857
    .line 858
    .line 859
    invoke-static {v1}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    .line 860
    .line 861
    .line 862
    invoke-virtual {v0, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 863
    .line 864
    .line 865
    move-result v0

    .line 866
    if-nez v0, :cond_1a

    .line 867
    .line 868
    iget v0, v1, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    .line 869
    .line 870
    const/16 v1, 0x64

    .line 871
    .line 872
    if-le v0, v1, :cond_1a

    .line 873
    .line 874
    invoke-virtual {p1, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 875
    .line 876
    .line 877
    goto :goto_9

    .line 878
    :cond_19
    const/4 p1, 0x1

    .line 879
    goto :goto_a

    .line 880
    :cond_1a
    :goto_9
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 881
    .line 882
    .line 883
    move-result p1

    .line 884
    :goto_a
    if-nez p1, :cond_22

    .line 885
    .line 886
    iput-wide v3, p0, Lׅ/ka0;->В:J

    .line 887
    .line 888
    return v8

    .line 889
    :goto_b
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 890
    throw p1

    .line 891
    :pswitch_c
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 892
    .line 893
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 894
    .line 895
    check-cast p1, Lcom/google/android/gms/common/ConnectionResult;

    .line 896
    .line 897
    iget-object v1, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 898
    .line 899
    invoke-virtual {v1}, Lj$/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 900
    .line 901
    .line 902
    move-result-object v1

    .line 903
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 904
    .line 905
    .line 906
    move-result-object v1

    .line 907
    :cond_1b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 908
    .line 909
    .line 910
    move-result v2

    .line 911
    if-eqz v2, :cond_1c

    .line 912
    .line 913
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 914
    .line 915
    .line 916
    move-result-object v2

    .line 917
    check-cast v2, Lׅ/bd2;

    .line 918
    .line 919
    iget v3, v2, Lׅ/bd2;->у:I

    .line 920
    .line 921
    if-ne v3, v0, :cond_1b

    .line 922
    .line 923
    goto :goto_c

    .line 924
    :cond_1c
    move-object v2, v7

    .line 925
    :goto_c
    if-eqz v2, :cond_1e

    .line 926
    .line 927
    iget v0, p1, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 928
    .line 929
    const/16 v1, 0xd

    .line 930
    .line 931
    if-ne v0, v1, :cond_1d

    .line 932
    .line 933
    iget-object v0, p0, Lׅ/ka0;->Х:Lׅ/ga0;

    .line 934
    .line 935
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 936
    .line 937
    iget v3, p1, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 938
    .line 939
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 940
    .line 941
    .line 942
    sget v0, Lׅ/pa0;->А:I

    .line 943
    .line 944
    invoke-static {v3}, Lcom/google/android/gms/common/ConnectionResult;->у(I)Ljava/lang/String;

    .line 945
    .line 946
    .line 947
    move-result-object v0

    .line 948
    iget-object p1, p1, Lcom/google/android/gms/common/ConnectionResult;->x:Ljava/lang/String;

    .line 949
    .line 950
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 951
    .line 952
    .line 953
    move-result-object v3

    .line 954
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 955
    .line 956
    .line 957
    move-result v3

    .line 958
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 959
    .line 960
    .line 961
    move-result-object v4

    .line 962
    add-int/lit8 v3, v3, 0x45

    .line 963
    .line 964
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 965
    .line 966
    .line 967
    move-result v4

    .line 968
    new-instance v6, Ljava/lang/StringBuilder;

    .line 969
    .line 970
    add-int/2addr v3, v4

    .line 971
    invoke-direct {v6, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 972
    .line 973
    .line 974
    const-string v3, "Error resolution was canceled by the user, original error message: "

    .line 975
    .line 976
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 977
    .line 978
    .line 979
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 980
    .line 981
    .line 982
    const-string v0, ": "

    .line 983
    .line 984
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 985
    .line 986
    .line 987
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 988
    .line 989
    .line 990
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 991
    .line 992
    .line 993
    move-result-object p1

    .line 994
    invoke-direct {v1, v5, p1, v7, v7}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 995
    .line 996
    .line 997
    invoke-virtual {v2, v1}, Lׅ/bd2;->X(Lcom/google/android/gms/common/api/Status;)V

    .line 998
    .line 999
    .line 1000
    return v8

    .line 1001
    :cond_1d
    iget-object v0, v2, Lׅ/bd2;->Х:Lׅ/b6;

    .line 1002
    .line 1003
    invoke-static {v0, p1}, Lׅ/ka0;->А(Lׅ/b6;Lcom/google/android/gms/common/ConnectionResult;)Lcom/google/android/gms/common/api/Status;

    .line 1004
    .line 1005
    .line 1006
    move-result-object p1

    .line 1007
    invoke-virtual {v2, p1}, Lׅ/bd2;->X(Lcom/google/android/gms/common/api/Status;)V

    .line 1008
    .line 1009
    .line 1010
    return v8

    .line 1011
    :cond_1e
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1012
    .line 1013
    .line 1014
    move-result-object p1

    .line 1015
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 1016
    .line 1017
    .line 1018
    move-result p1

    .line 1019
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1020
    .line 1021
    add-int/lit8 p1, p1, 0x41

    .line 1022
    .line 1023
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 1024
    .line 1025
    .line 1026
    const-string p1, "Could not find API instance "

    .line 1027
    .line 1028
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1029
    .line 1030
    .line 1031
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1032
    .line 1033
    .line 1034
    const-string p1, " while trying to fail enqueued calls."

    .line 1035
    .line 1036
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1040
    .line 1041
    .line 1042
    move-result-object p1

    .line 1043
    new-instance v0, Ljava/lang/Exception;

    .line 1044
    .line 1045
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 1046
    .line 1047
    .line 1048
    const-string v1, "GoogleApiManager"

    .line 1049
    .line 1050
    invoke-static {v1, p1, v0}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1051
    .line 1052
    .line 1053
    return v8

    .line 1054
    :pswitch_d
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1055
    .line 1056
    check-cast p1, Lׅ/kd2;

    .line 1057
    .line 1058
    iget-object v0, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 1059
    .line 1060
    iget-object v1, p1, Lׅ/kd2;->А:Lׅ/fa0;

    .line 1061
    .line 1062
    iget-object v2, v1, Lׅ/fa0;->Х:Lׅ/b6;

    .line 1063
    .line 1064
    invoke-virtual {v0, v2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v0

    .line 1068
    check-cast v0, Lׅ/bd2;

    .line 1069
    .line 1070
    if-nez v0, :cond_1f

    .line 1071
    .line 1072
    invoke-virtual {p0, v1}, Lׅ/ka0;->В(Lׅ/fa0;)Lׅ/bd2;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v0

    .line 1076
    :cond_1f
    iget-object v1, v0, Lׅ/bd2;->х:Lׅ/y5;

    .line 1077
    .line 1078
    invoke-interface {v1}, Lׅ/y5;->B()Z

    .line 1079
    .line 1080
    .line 1081
    move-result v1

    .line 1082
    if-eqz v1, :cond_20

    .line 1083
    .line 1084
    iget-object v1, p0, Lׅ/ka0;->y:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1085
    .line 1086
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 1087
    .line 1088
    .line 1089
    move-result v1

    .line 1090
    iget v2, p1, Lׅ/kd2;->B:I

    .line 1091
    .line 1092
    if-eq v1, v2, :cond_20

    .line 1093
    .line 1094
    iget-object p1, p1, Lׅ/kd2;->В:Lׅ/jd2;

    .line 1095
    .line 1096
    sget-object v1, Lׅ/ka0;->Р:Lcom/google/android/gms/common/api/Status;

    .line 1097
    .line 1098
    invoke-virtual {p1, v1}, Lׅ/jd2;->А(Lcom/google/android/gms/common/api/Status;)V

    .line 1099
    .line 1100
    .line 1101
    invoke-virtual {v0}, Lׅ/bd2;->H()V

    .line 1102
    .line 1103
    .line 1104
    return v8

    .line 1105
    :cond_20
    iget-object p1, p1, Lׅ/kd2;->В:Lׅ/jd2;

    .line 1106
    .line 1107
    invoke-virtual {v0, p1}, Lׅ/bd2;->Н(Lׅ/jd2;)V

    .line 1108
    .line 1109
    .line 1110
    return v8

    .line 1111
    :pswitch_e
    iget-object p1, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 1112
    .line 1113
    invoke-virtual {p1}, Lj$/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 1114
    .line 1115
    .line 1116
    move-result-object p1

    .line 1117
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1118
    .line 1119
    .line 1120
    move-result-object p1

    .line 1121
    :goto_d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 1122
    .line 1123
    .line 1124
    move-result v0

    .line 1125
    if-eqz v0, :cond_22

    .line 1126
    .line 1127
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v0

    .line 1131
    check-cast v0, Lׅ/bd2;

    .line 1132
    .line 1133
    iget-object v1, v0, Lׅ/bd2;->P:Lׅ/ka0;

    .line 1134
    .line 1135
    iget-object v1, v1, Lׅ/ka0;->Н:Lׅ/fd;

    .line 1136
    .line 1137
    invoke-static {v1}, Lׅ/uh;->y(Landroid/os/Handler;)V

    .line 1138
    .line 1139
    .line 1140
    iput-object v7, v0, Lׅ/bd2;->H:Lcom/google/android/gms/common/ConnectionResult;

    .line 1141
    .line 1142
    invoke-virtual {v0}, Lׅ/bd2;->Р()V

    .line 1143
    .line 1144
    .line 1145
    goto :goto_d

    .line 1146
    :pswitch_f
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1147
    .line 1148
    invoke-static {p1}, Lׅ/fw1;->A(Ljava/lang/Object;)Ljava/lang/ClassCastException;

    .line 1149
    .line 1150
    .line 1151
    move-result-object p1

    .line 1152
    throw p1

    .line 1153
    :pswitch_10
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1154
    .line 1155
    check-cast p1, Ljava/lang/Boolean;

    .line 1156
    .line 1157
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1158
    .line 1159
    .line 1160
    move-result p1

    .line 1161
    if-eq v8, p1, :cond_21

    .line 1162
    .line 1163
    goto :goto_e

    .line 1164
    :cond_21
    const-wide/16 v3, 0x2710

    .line 1165
    .line 1166
    :goto_e
    iput-wide v3, p0, Lׅ/ka0;->В:J

    .line 1167
    .line 1168
    iget-object p1, p0, Lׅ/ka0;->Н:Lׅ/fd;

    .line 1169
    .line 1170
    const/16 v0, 0xc

    .line 1171
    .line 1172
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 1173
    .line 1174
    .line 1175
    iget-object v1, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 1176
    .line 1177
    invoke-virtual {v1}, Lj$/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 1178
    .line 1179
    .line 1180
    move-result-object v1

    .line 1181
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v1

    .line 1185
    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1186
    .line 1187
    .line 1188
    move-result v2

    .line 1189
    if-eqz v2, :cond_22

    .line 1190
    .line 1191
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v2

    .line 1195
    check-cast v2, Lׅ/b6;

    .line 1196
    .line 1197
    invoke-virtual {p1, v0, v2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 1198
    .line 1199
    .line 1200
    move-result-object v2

    .line 1201
    iget-wide v3, p0, Lׅ/ka0;->В:J

    .line 1202
    .line 1203
    invoke-virtual {p1, v2, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1204
    .line 1205
    .line 1206
    goto :goto_f

    .line 1207
    :cond_22
    :goto_10
    return v8

    .line 1208
    nop

    .line 1209
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_d
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_d
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final В(Lׅ/fa0;)Lׅ/bd2;
    .locals 3

    .line 1
    iget-object v0, p1, Lׅ/fa0;->Х:Lׅ/b6;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    check-cast v2, Lׅ/bd2;

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    new-instance v2, Lׅ/bd2;

    .line 14
    .line 15
    invoke-direct {v2, p0, p1}, Lׅ/bd2;-><init>(Lׅ/ka0;Lׅ/fa0;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v0, v2}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p1, v2, Lׅ/bd2;->х:Lׅ/y5;

    .line 22
    .line 23
    invoke-interface {p1}, Lׅ/y5;->B()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Lׅ/ka0;->K:Lׅ/n9;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lׅ/n9;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {v2}, Lׅ/bd2;->Р()V

    .line 35
    .line 36
    .line 37
    return-object v2
.end method

.method public final Х(Lcom/google/android/gms/common/ConnectionResult;I)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/ka0;->Х:Lׅ/ga0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/ka0;->х:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {v1}, Lׅ/hg0;->y(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto :goto_3

    .line 16
    :cond_0
    iget v2, p1, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 17
    .line 18
    iget-object p1, p1, Lcom/google/android/gms/common/ConnectionResult;->X:Landroid/app/PendingIntent;

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v5, 0x0

    .line 28
    :goto_0
    const/high16 v6, 0x8000000

    .line 29
    .line 30
    if-eqz v5, :cond_2

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_2
    const/4 p1, 0x0

    .line 34
    invoke-virtual {v0, v2, v1, p1}, Lׅ/ha0;->В(ILandroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    if-nez v5, :cond_3

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_3
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 42
    .line 43
    const/16 v7, 0x17

    .line 44
    .line 45
    if-lt p1, v7, :cond_4

    .line 46
    .line 47
    const/high16 p1, 0xc000000

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_4
    const/high16 p1, 0x8000000

    .line 51
    .line 52
    :goto_1
    invoke-static {v1, v3, v5, p1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    :goto_2
    if-eqz p1, :cond_5

    .line 57
    .line 58
    sget v5, Lcom/google/android/gms/common/api/GoogleApiActivity;->A:I

    .line 59
    .line 60
    new-instance v5, Landroid/content/Intent;

    .line 61
    .line 62
    const-class v7, Lcom/google/android/gms/common/api/GoogleApiActivity;

    .line 63
    .line 64
    invoke-direct {v5, v1, v7}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 65
    .line 66
    .line 67
    const-string v7, "pending_intent"

    .line 68
    .line 69
    invoke-virtual {v5, v7, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 70
    .line 71
    .line 72
    const-string p1, "failing_client_id"

    .line 73
    .line 74
    invoke-virtual {v5, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    const-string p1, "notify_manager"

    .line 78
    .line 79
    invoke-virtual {v5, p1, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 80
    .line 81
    .line 82
    sget p1, Lׅ/wd2;->В:I

    .line 83
    .line 84
    or-int/2addr p1, v6

    .line 85
    invoke-static {v1, v3, v5, p1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {v0, v1, v2, p1}, Lׅ/ga0;->Х(Landroid/content/Context;ILandroid/app/PendingIntent;)V

    .line 90
    .line 91
    .line 92
    return v4

    .line 93
    :cond_5
    :goto_3
    return v3
.end method

.method public final х()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/ka0;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Lׅ/nk1;->В()Lׅ/nk1;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, Lׅ/nk1;->В:Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-boolean v0, v0, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->A:Z

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lׅ/ka0;->X:Lׅ/vb1;

    .line 19
    .line 20
    const v1, 0xc1fa340

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lׅ/vb1;->о(I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, -0x1

    .line 28
    if-eq v0, v1, :cond_3

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 34
    return v0

    .line 35
    :cond_3
    :goto_1
    const/4 v0, 0x1

    .line 36
    return v0
.end method
