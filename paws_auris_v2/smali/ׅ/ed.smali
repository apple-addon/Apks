.class public abstract Lׅ/ed;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final c:[Lcom/google/android/gms/common/Feature;


# instance fields
.field public final A:Landroid/os/Looper;

.field public B:Lׅ/ev0;

.field public volatile C:Lcom/google/android/gms/common/internal/zzj;

.field public H:I

.field public final K:Ljava/util/ArrayList;

.field public volatile O:Lׅ/z4;

.field public final P:Lׅ/xz1;

.field public final X:Ljava/lang/Object;

.field public o:Z

.field public final p:Ljava/lang/String;

.field public final x:Ljava/lang/Object;

.field public y:Lׅ/td2;

.field public final А:Landroid/content/Context;

.field public volatile В:Ljava/lang/String;

.field public К:Landroid/os/IInterface;

.field public Н:Lׅ/zk2;

.field public volatile О:Ljava/lang/String;

.field public final Р:Lׅ/xz1;

.field public final С:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final Х:Lׅ/ih2;

.field public о:Lcom/google/android/gms/common/ConnectionResult;

.field public final р:I

.field public у:Lׅ/dd;

.field public final х:Lׅ/rq2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lcom/google/android/gms/common/Feature;

    .line 3
    .line 4
    sput-object v0, Lׅ/ed;->c:[Lcom/google/android/gms/common/Feature;

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lׅ/rq2;ILׅ/xz1;Lׅ/xz1;Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/w80;->А:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lׅ/ed;->В:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lׅ/ed;->X:Ljava/lang/Object;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/Object;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lׅ/ed;->x:Ljava/lang/Object;

    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lׅ/ed;->K:Ljava/util/ArrayList;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    iput v1, p0, Lׅ/ed;->H:I

    .line 32
    .line 33
    iput-object v0, p0, Lׅ/ed;->о:Lcom/google/android/gms/common/ConnectionResult;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    iput-boolean v1, p0, Lׅ/ed;->o:Z

    .line 37
    .line 38
    iput-object v0, p0, Lׅ/ed;->C:Lcom/google/android/gms/common/internal/zzj;

    .line 39
    .line 40
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lׅ/ed;->С:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 46
    .line 47
    const-string v0, "Context must not be null"

    .line 48
    .line 49
    invoke-static {p1, v0}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lׅ/ed;->А:Landroid/content/Context;

    .line 53
    .line 54
    const-string p1, "Looper must not be null"

    .line 55
    .line 56
    invoke-static {p2, p1}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iput-object p2, p0, Lׅ/ed;->A:Landroid/os/Looper;

    .line 60
    .line 61
    const-string p1, "Supervisor must not be null"

    .line 62
    .line 63
    invoke-static {p3, p1}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iput-object p3, p0, Lׅ/ed;->х:Lׅ/rq2;

    .line 67
    .line 68
    new-instance p1, Lׅ/ih2;

    .line 69
    .line 70
    invoke-direct {p1, p0, p2}, Lׅ/ih2;-><init>(Lׅ/ed;Landroid/os/Looper;)V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Lׅ/ed;->Х:Lׅ/ih2;

    .line 74
    .line 75
    iput p4, p0, Lׅ/ed;->р:I

    .line 76
    .line 77
    iput-object p5, p0, Lׅ/ed;->Р:Lׅ/xz1;

    .line 78
    .line 79
    iput-object p6, p0, Lׅ/ed;->P:Lׅ/xz1;

    .line 80
    .line 81
    iput-object p7, p0, Lׅ/ed;->p:Ljava/lang/String;

    .line 82
    .line 83
    return-void
.end method


# virtual methods
.method public A()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ed;->С:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ed;->K:Ljava/util/ArrayList;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Lׅ/pd2;

    .line 21
    .line 22
    invoke-virtual {v3}, Lׅ/pd2;->A()V

    .line 23
    .line 24
    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 31
    .line 32
    .line 33
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    iget-object v1, p0, Lׅ/ed;->x:Ljava/lang/Object;

    .line 35
    .line 36
    monitor-enter v1

    .line 37
    const/4 v0, 0x0

    .line 38
    :try_start_1
    iput-object v0, p0, Lׅ/ed;->y:Lׅ/td2;

    .line 39
    .line 40
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-virtual {p0, v1, v0}, Lׅ/ed;->о(ILandroid/os/IInterface;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :catchall_1
    move-exception v0

    .line 47
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 48
    throw v0

    .line 49
    :goto_1
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 50
    throw v1
.end method

.method public B()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final H()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ed;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/ed;->H:I

    .line 5
    .line 6
    const/4 v2, 0x4

    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    monitor-exit v0

    .line 13
    return v1

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw v1
.end method

.method public abstract K()Ljava/lang/String;
.end method

.method public final synthetic O()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ed;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/ed;->H:I

    .line 5
    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    const/4 v0, 0x3

    .line 8
    if-ne v1, v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lׅ/ed;->o:Z

    .line 12
    .line 13
    const/4 v0, 0x5

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x4

    .line 16
    :goto_0
    iget-object v1, p0, Lׅ/ed;->Х:Lׅ/ih2;

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/ed;->С:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/16 v3, 0x10

    .line 25
    .line 26
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw v1
.end method

.method public P(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public X()Landroid/os/Bundle;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public p()Z
    .locals 1

    .line 1
    instance-of v0, p0, Lׅ/xp2;

    .line 2
    .line 3
    return v0
.end method

.method public x()Landroid/os/Bundle;
    .locals 1

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final y(Lׅ/id0;Ljava/util/Set;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ed;->x()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v3, Lcom/google/android/gms/common/internal/GetServiceRequest;

    .line 10
    .line 11
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v5, 0x1f

    .line 14
    .line 15
    if-ge v4, v5, :cond_0

    .line 16
    .line 17
    iget-object v4, v1, Lׅ/ed;->О:Ljava/lang/String;

    .line 18
    .line 19
    :goto_0
    move-object/from16 v17, v4

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v4, v1, Lׅ/ed;->O:Lׅ/z4;

    .line 23
    .line 24
    if-nez v4, :cond_1

    .line 25
    .line 26
    iget-object v4, v1, Lׅ/ed;->О:Ljava/lang/String;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v4, v1, Lׅ/ed;->O:Lׅ/z4;

    .line 30
    .line 31
    iget-object v4, v4, Lׅ/z4;->A:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v4, Landroid/content/AttributionSource;

    .line 34
    .line 35
    if-nez v4, :cond_2

    .line 36
    .line 37
    iget-object v4, v1, Lׅ/ed;->О:Ljava/lang/String;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {v4}, Landroid/content/AttributionSource;->getAttributionTag()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    if-nez v5, :cond_3

    .line 45
    .line 46
    iget-object v4, v1, Lׅ/ed;->О:Ljava/lang/String;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-virtual {v4}, Landroid/content/AttributionSource;->getAttributionTag()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    goto :goto_0

    .line 54
    :goto_1
    iget v5, v1, Lׅ/ed;->р:I

    .line 55
    .line 56
    sget v6, Lׅ/x80;->В:I

    .line 57
    .line 58
    sget-object v9, Lcom/google/android/gms/common/internal/GetServiceRequest;->o:[Lcom/google/android/gms/common/api/Scope;

    .line 59
    .line 60
    new-instance v10, Landroid/os/Bundle;

    .line 61
    .line 62
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 63
    .line 64
    .line 65
    sget-object v12, Lcom/google/android/gms/common/internal/GetServiceRequest;->C:[Lcom/google/android/gms/common/Feature;

    .line 66
    .line 67
    const/4 v15, 0x0

    .line 68
    const/16 v16, 0x0

    .line 69
    .line 70
    const/4 v4, 0x6

    .line 71
    const/4 v7, 0x0

    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v11, 0x0

    .line 74
    const/4 v14, 0x1

    .line 75
    move-object v13, v12

    .line 76
    invoke-direct/range {v3 .. v17}, Lcom/google/android/gms/common/internal/GetServiceRequest;-><init>(IIILjava/lang/String;Landroid/os/IBinder;[Lcom/google/android/gms/common/api/Scope;Landroid/os/Bundle;Landroid/accounts/Account;[Lcom/google/android/gms/common/Feature;[Lcom/google/android/gms/common/Feature;ZIZLjava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v4, v1, Lׅ/ed;->А:Landroid/content/Context;

    .line 80
    .line 81
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    iput-object v4, v3, Lcom/google/android/gms/common/internal/GetServiceRequest;->x:Ljava/lang/String;

    .line 86
    .line 87
    iput-object v2, v3, Lcom/google/android/gms/common/internal/GetServiceRequest;->H:Landroid/os/Bundle;

    .line 88
    .line 89
    if-eqz v0, :cond_4

    .line 90
    .line 91
    const/4 v2, 0x0

    .line 92
    new-array v2, v2, [Lcom/google/android/gms/common/api/Scope;

    .line 93
    .line 94
    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, [Lcom/google/android/gms/common/api/Scope;

    .line 99
    .line 100
    iput-object v0, v3, Lcom/google/android/gms/common/internal/GetServiceRequest;->K:[Lcom/google/android/gms/common/api/Scope;

    .line 101
    .line 102
    :cond_4
    invoke-virtual {v1}, Lׅ/ed;->B()Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_5

    .line 107
    .line 108
    new-instance v0, Landroid/accounts/Account;

    .line 109
    .line 110
    const-string v2, "<<default account>>"

    .line 111
    .line 112
    const-string v4, "com.google"

    .line 113
    .line 114
    invoke-direct {v0, v2, v4}, Landroid/accounts/Account;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iput-object v0, v3, Lcom/google/android/gms/common/internal/GetServiceRequest;->Р:Landroid/accounts/Account;

    .line 118
    .line 119
    if-eqz p1, :cond_5

    .line 120
    .line 121
    move-object/from16 v0, p1

    .line 122
    .line 123
    check-cast v0, Lׅ/ld2;

    .line 124
    .line 125
    invoke-virtual {v0}, Lׅ/ld2;->asBinder()Landroid/os/IBinder;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    iput-object v0, v3, Lcom/google/android/gms/common/internal/GetServiceRequest;->y:Landroid/os/IBinder;

    .line 130
    .line 131
    :cond_5
    sget-object v0, Lׅ/ed;->c:[Lcom/google/android/gms/common/Feature;

    .line 132
    .line 133
    iput-object v0, v3, Lcom/google/android/gms/common/internal/GetServiceRequest;->P:[Lcom/google/android/gms/common/Feature;

    .line 134
    .line 135
    invoke-virtual {v1}, Lׅ/ed;->Х()[Lcom/google/android/gms/common/Feature;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iput-object v0, v3, Lcom/google/android/gms/common/internal/GetServiceRequest;->р:[Lcom/google/android/gms/common/Feature;

    .line 140
    .line 141
    invoke-virtual {v1}, Lׅ/ed;->p()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_6

    .line 146
    .line 147
    const/4 v0, 0x1

    .line 148
    iput-boolean v0, v3, Lcom/google/android/gms/common/internal/GetServiceRequest;->O:Z

    .line 149
    .line 150
    :cond_6
    :try_start_0
    iget-object v2, v1, Lׅ/ed;->x:Ljava/lang/Object;

    .line 151
    .line 152
    monitor-enter v2
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 153
    :try_start_1
    iget-object v0, v1, Lׅ/ed;->y:Lׅ/td2;

    .line 154
    .line 155
    if-eqz v0, :cond_7

    .line 156
    .line 157
    new-instance v4, Lׅ/ck2;

    .line 158
    .line 159
    iget-object v5, v1, Lׅ/ed;->С:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 160
    .line 161
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    invoke-direct {v4, v1, v5}, Lׅ/ck2;-><init>(Lׅ/ed;I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, v4, v3}, Lׅ/td2;->О(Lׅ/ck2;Lcom/google/android/gms/common/internal/GetServiceRequest;)V

    .line 169
    .line 170
    .line 171
    goto :goto_2

    .line 172
    :catchall_0
    move-exception v0

    .line 173
    goto :goto_3

    .line 174
    :cond_7
    const-string v0, "GmsClient"

    .line 175
    .line 176
    const-string v3, "mServiceBroker is null, client disconnected"

    .line 177
    .line 178
    invoke-static {v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 179
    .line 180
    .line 181
    :goto_2
    monitor-exit v2

    .line 182
    return-void

    .line 183
    :goto_3
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 184
    :try_start_2
    throw v0
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0

    .line 185
    :catch_0
    move-exception v0

    .line 186
    goto :goto_4

    .line 187
    :catch_1
    move-exception v0

    .line 188
    goto :goto_4

    .line 189
    :catch_2
    move-exception v0

    .line 190
    goto :goto_5

    .line 191
    :catch_3
    move-exception v0

    .line 192
    goto :goto_6

    .line 193
    :goto_4
    const-string v2, "GmsClient"

    .line 194
    .line 195
    const-string v3, "IGmsServiceBroker.getService failed"

    .line 196
    .line 197
    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 198
    .line 199
    .line 200
    iget-object v0, v1, Lׅ/ed;->С:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 201
    .line 202
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    const/16 v2, 0x8

    .line 207
    .line 208
    const/4 v3, 0x0

    .line 209
    invoke-virtual {v1, v2, v3, v3, v0}, Lׅ/ed;->р(ILandroid/os/IBinder;Landroid/os/Bundle;I)V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :goto_5
    throw v0

    .line 214
    :goto_6
    const-string v2, "GmsClient"

    .line 215
    .line 216
    const-string v3, "IGmsServiceBroker.getService failed"

    .line 217
    .line 218
    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 219
    .line 220
    .line 221
    iget-object v0, v1, Lׅ/ed;->С:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 222
    .line 223
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    iget-object v2, v1, Lׅ/ed;->Х:Lׅ/ih2;

    .line 228
    .line 229
    const/4 v3, 0x6

    .line 230
    const/4 v4, 0x3

    .line 231
    invoke-virtual {v2, v3, v0, v4}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {v2, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 236
    .line 237
    .line 238
    return-void
.end method

.method public abstract А(Landroid/os/IBinder;)Landroid/os/IInterface;
.end method

.method public abstract В()I
.end method

.method public abstract К()Ljava/lang/String;
.end method

.method public Н()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/ed;->В()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0xc9e4920

    .line 6
    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public final synthetic О(IILandroid/os/IInterface;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ed;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/ed;->H:I

    .line 5
    .line 6
    if-eq v1, p1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0, p2, p3}, Lׅ/ed;->о(ILandroid/os/IInterface;)V

    .line 14
    .line 15
    .line 16
    monitor-exit v0

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p1
.end method

.method public final Р()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ed;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/ed;->H:I

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x1

    .line 8
    if-eq v1, v2, :cond_1

    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v3, 0x0

    .line 15
    :cond_1
    :goto_0
    monitor-exit v0

    .line 16
    return v3

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v1
.end method

.method public Х()[Lcom/google/android/gms/common/Feature;
    .locals 1

    .line 1
    sget-object v0, Lׅ/ed;->c:[Lcom/google/android/gms/common/Feature;

    .line 2
    .line 3
    return-object v0
.end method

.method public final о(ILandroid/os/IInterface;)V
    .locals 12

    .line 1
    const-string v0, " on com.google.android.gms"

    .line 2
    .line 3
    const-string v1, " on com.google.android.gms"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x4

    .line 8
    if-eq p1, v4, :cond_0

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v5, 0x1

    .line 13
    :goto_0
    if-nez p2, :cond_1

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    const/4 v6, 0x1

    .line 18
    :goto_1
    if-ne v5, v6, :cond_f

    .line 19
    .line 20
    iget-object v5, p0, Lׅ/ed;->X:Ljava/lang/Object;

    .line 21
    .line 22
    monitor-enter v5

    .line 23
    :try_start_0
    iput p1, p0, Lׅ/ed;->H:I

    .line 24
    .line 25
    iput-object p2, p0, Lׅ/ed;->К:Landroid/os/IInterface;

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    if-eq p1, v3, :cond_c

    .line 29
    .line 30
    const/4 v7, 0x2

    .line 31
    if-eq p1, v7, :cond_3

    .line 32
    .line 33
    const/4 v7, 0x3

    .line 34
    if-eq p1, v7, :cond_3

    .line 35
    .line 36
    if-eq p1, v4, :cond_2

    .line 37
    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :cond_2
    invoke-static {p2}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_3

    .line 44
    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto/16 :goto_4

    .line 47
    .line 48
    :cond_3
    const-string p1, "Calling connect() while still connected, missing disconnect() for "

    .line 49
    .line 50
    const-string p2, "Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: "

    .line 51
    .line 52
    const-string v4, "unable to connect to service: "

    .line 53
    .line 54
    iget-object v7, p0, Lׅ/ed;->Н:Lׅ/zk2;

    .line 55
    .line 56
    if-eqz v7, :cond_5

    .line 57
    .line 58
    iget-object v8, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 59
    .line 60
    if-eqz v8, :cond_5

    .line 61
    .line 62
    const-string v9, "GmsClient"

    .line 63
    .line 64
    iget-object v8, v8, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v8, Ljava/lang/String;

    .line 67
    .line 68
    const-string v10, "com.google.android.gms"

    .line 69
    .line 70
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    add-int/lit8 v11, v11, 0x46

    .line 79
    .line 80
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 81
    .line 82
    .line 83
    move-result v10

    .line 84
    add-int/2addr v11, v10

    .line 85
    new-instance v10, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v10, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {v9, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lׅ/ed;->х:Lׅ/rq2;

    .line 107
    .line 108
    iget-object v1, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 109
    .line 110
    iget-object v1, v1, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v1, Ljava/lang/String;

    .line 113
    .line 114
    invoke-static {v1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    iget-object v8, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 118
    .line 119
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    iget-object v8, p0, Lׅ/ed;->p:Ljava/lang/String;

    .line 123
    .line 124
    if-nez v8, :cond_4

    .line 125
    .line 126
    iget-object v8, p0, Lׅ/ed;->А:Landroid/content/Context;

    .line 127
    .line 128
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    :cond_4
    iget-object v8, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 132
    .line 133
    iget-boolean v8, v8, Lׅ/ev0;->A:Z

    .line 134
    .line 135
    invoke-virtual {p1, v1, v7, v8}, Lׅ/rq2;->А(Ljava/lang/String;Landroid/content/ServiceConnection;Z)V

    .line 136
    .line 137
    .line 138
    iget-object p1, p0, Lׅ/ed;->С:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 139
    .line 140
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 141
    .line 142
    .line 143
    :cond_5
    new-instance p1, Lׅ/zk2;

    .line 144
    .line 145
    iget-object v1, p0, Lׅ/ed;->С:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 146
    .line 147
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    invoke-direct {p1, p0, v1}, Lׅ/zk2;-><init>(Lׅ/ed;I)V

    .line 152
    .line 153
    .line 154
    iput-object p1, p0, Lׅ/ed;->Н:Lׅ/zk2;

    .line 155
    .line 156
    new-instance v1, Lׅ/ev0;

    .line 157
    .line 158
    invoke-virtual {p0}, Lׅ/ed;->K()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    invoke-virtual {p0}, Lׅ/ed;->Н()Z

    .line 163
    .line 164
    .line 165
    move-result v8

    .line 166
    const/4 v9, 0x5

    .line 167
    invoke-direct {v1, v9, v7, v8}, Lׅ/ev0;-><init>(ILjava/lang/Object;Z)V

    .line 168
    .line 169
    .line 170
    iput-object v1, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 171
    .line 172
    if-eqz v8, :cond_7

    .line 173
    .line 174
    invoke-virtual {p0}, Lׅ/ed;->В()I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    const v7, 0x1110e58

    .line 179
    .line 180
    .line 181
    if-lt v1, v7, :cond_6

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 185
    .line 186
    iget-object v0, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 187
    .line 188
    iget-object v0, v0, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v0, Ljava/lang/String;

    .line 191
    .line 192
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw p1

    .line 204
    :cond_7
    :goto_2
    iget-object p2, p0, Lׅ/ed;->х:Lׅ/rq2;

    .line 205
    .line 206
    iget-object v1, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 207
    .line 208
    iget-object v1, v1, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v1, Ljava/lang/String;

    .line 211
    .line 212
    invoke-static {v1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    iget-object v7, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 216
    .line 217
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    iget-object v7, p0, Lׅ/ed;->p:Ljava/lang/String;

    .line 221
    .line 222
    if-nez v7, :cond_8

    .line 223
    .line 224
    iget-object v7, p0, Lׅ/ed;->А:Landroid/content/Context;

    .line 225
    .line 226
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 227
    .line 228
    .line 229
    move-result-object v7

    .line 230
    invoke-virtual {v7}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    :cond_8
    iget-object v8, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 235
    .line 236
    iget-boolean v8, v8, Lׅ/ev0;->A:Z

    .line 237
    .line 238
    new-instance v9, Lׅ/vp2;

    .line 239
    .line 240
    invoke-direct {v9, v1, v8}, Lׅ/vp2;-><init>(Ljava/lang/String;Z)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2, v9, p1, v7}, Lׅ/rq2;->B(Lׅ/vp2;Lׅ/zk2;Ljava/lang/String;)Lcom/google/android/gms/common/ConnectionResult;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    iget p2, p1, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 248
    .line 249
    if-nez p2, :cond_9

    .line 250
    .line 251
    const/4 v2, 0x1

    .line 252
    :cond_9
    if-nez v2, :cond_e

    .line 253
    .line 254
    const-string p2, "GmsClient"

    .line 255
    .line 256
    iget-object v1, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 257
    .line 258
    iget-object v1, v1, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v1, Ljava/lang/String;

    .line 261
    .line 262
    const-string v2, "com.google.android.gms"

    .line 263
    .line 264
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 269
    .line 270
    .line 271
    move-result v3

    .line 272
    add-int/lit8 v3, v3, 0x22

    .line 273
    .line 274
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    add-int/2addr v3, v2

    .line 279
    new-instance v2, Ljava/lang/StringBuilder;

    .line 280
    .line 281
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-static {p2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 298
    .line 299
    .line 300
    iget p2, p1, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 301
    .line 302
    const/4 v0, -0x1

    .line 303
    if-ne p2, v0, :cond_a

    .line 304
    .line 305
    const/16 p2, 0x10

    .line 306
    .line 307
    :cond_a
    iget-object v1, p1, Lcom/google/android/gms/common/ConnectionResult;->X:Landroid/app/PendingIntent;

    .line 308
    .line 309
    if-eqz v1, :cond_b

    .line 310
    .line 311
    new-instance v6, Landroid/os/Bundle;

    .line 312
    .line 313
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 314
    .line 315
    .line 316
    const-string v1, "pendingIntent"

    .line 317
    .line 318
    iget-object p1, p1, Lcom/google/android/gms/common/ConnectionResult;->X:Landroid/app/PendingIntent;

    .line 319
    .line 320
    invoke-virtual {v6, v1, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 321
    .line 322
    .line 323
    :cond_b
    iget-object p1, p0, Lׅ/ed;->С:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 324
    .line 325
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 326
    .line 327
    .line 328
    move-result p1

    .line 329
    new-instance v1, Lׅ/lm2;

    .line 330
    .line 331
    invoke-direct {v1, p0, p2, v6}, Lׅ/lm2;-><init>(Lׅ/ed;ILandroid/os/Bundle;)V

    .line 332
    .line 333
    .line 334
    iget-object p2, p0, Lׅ/ed;->Х:Lׅ/ih2;

    .line 335
    .line 336
    const/4 v2, 0x7

    .line 337
    invoke-virtual {p2, v2, p1, v0, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 342
    .line 343
    .line 344
    goto :goto_3

    .line 345
    :cond_c
    iget-object p1, p0, Lׅ/ed;->Н:Lׅ/zk2;

    .line 346
    .line 347
    if-eqz p1, :cond_e

    .line 348
    .line 349
    iget-object p2, p0, Lׅ/ed;->х:Lׅ/rq2;

    .line 350
    .line 351
    iget-object v0, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 352
    .line 353
    iget-object v0, v0, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 354
    .line 355
    check-cast v0, Ljava/lang/String;

    .line 356
    .line 357
    invoke-static {v0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    iget-object v1, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 361
    .line 362
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 363
    .line 364
    .line 365
    iget-object v1, p0, Lׅ/ed;->p:Ljava/lang/String;

    .line 366
    .line 367
    if-nez v1, :cond_d

    .line 368
    .line 369
    iget-object v1, p0, Lׅ/ed;->А:Landroid/content/Context;

    .line 370
    .line 371
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 372
    .line 373
    .line 374
    :cond_d
    iget-object v1, p0, Lׅ/ed;->B:Lׅ/ev0;

    .line 375
    .line 376
    iget-boolean v1, v1, Lׅ/ev0;->A:Z

    .line 377
    .line 378
    invoke-virtual {p2, v0, p1, v1}, Lׅ/rq2;->А(Ljava/lang/String;Landroid/content/ServiceConnection;Z)V

    .line 379
    .line 380
    .line 381
    iput-object v6, p0, Lׅ/ed;->Н:Lׅ/zk2;

    .line 382
    .line 383
    :cond_e
    :goto_3
    monitor-exit v5

    .line 384
    return-void

    .line 385
    :goto_4
    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 386
    throw p1

    .line 387
    :cond_f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 388
    .line 389
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 390
    .line 391
    .line 392
    throw p1
.end method

.method public р(ILandroid/os/IBinder;Landroid/os/Bundle;I)V
    .locals 1

    .line 1
    new-instance v0, Lׅ/kl2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lׅ/kl2;-><init>(Lׅ/ed;ILandroid/os/IBinder;Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    const/4 p2, -0x1

    .line 8
    iget-object p3, p0, Lׅ/ed;->Х:Lׅ/ih2;

    .line 9
    .line 10
    invoke-virtual {p3, p1, p4, p2, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p3, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final у()Landroid/os/IInterface;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ed;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/ed;->H:I

    .line 5
    .line 6
    const/4 v2, 0x5

    .line 7
    if-eq v1, v2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/ed;->H()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/ed;->К:Landroid/os/IInterface;

    .line 16
    .line 17
    const-string v2, "Client is connected but service is null"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    monitor-exit v0

    .line 23
    return-object v1

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v2, "Not connected. Call connect() and wait for onConnected() to be called."

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v1

    .line 34
    :cond_1
    new-instance v1, Landroid/os/DeadObjectException;

    .line 35
    .line 36
    invoke-direct {v1}, Landroid/os/DeadObjectException;-><init>()V

    .line 37
    .line 38
    .line 39
    throw v1

    .line 40
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    throw v1
.end method

.method public final х(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ed;->В:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/ed;->A()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
