.class public final Lׅ/vb1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/oj;


# static fields
.field public static final у:Lׅ/zm0;


# instance fields
.field public final A:Lׅ/k32;

.field public final B:Lׅ/fd;

.field public final X:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final x:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final y:Lj$/util/concurrent/ConcurrentHashMap;

.field public final А:Lׅ/xf2;

.field public final В:Ljava/lang/Object;

.field public Х:Lׅ/or2;

.field public final х:Lׅ/pq0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "RemoteMediaClient"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/vb1;->у:Lׅ/zm0;

    .line 10
    .line 11
    sget-object v0, Lׅ/xf2;->o:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lׅ/xf2;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/vb1;->X:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 17
    .line 18
    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    .line 24
    .line 25
    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lׅ/vb1;->y:Lj$/util/concurrent/ConcurrentHashMap;

    .line 29
    .line 30
    new-instance v0, Ljava/lang/Object;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lׅ/vb1;->В:Ljava/lang/Object;

    .line 36
    .line 37
    new-instance v0, Lׅ/fd;

    .line 38
    .line 39
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const/4 v2, 0x5

    .line 44
    invoke-direct {v0, v1, v2}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lׅ/vb1;->B:Lׅ/fd;

    .line 48
    .line 49
    new-instance v0, Lׅ/k32;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Lׅ/k32;-><init>(Lׅ/vb1;)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lׅ/vb1;->A:Lׅ/k32;

    .line 55
    .line 56
    iput-object p1, p0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 57
    .line 58
    new-instance v1, Lׅ/xz1;

    .line 59
    .line 60
    const/16 v2, 0xf

    .line 61
    .line 62
    invoke-direct {v1, v2, p0}, Lׅ/xz1;-><init>(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iput-object v1, p1, Lׅ/xf2;->x:Lׅ/xz1;

    .line 66
    .line 67
    iput-object v0, p1, Lׅ/ak2;->А:Lׅ/k32;

    .line 68
    .line 69
    new-instance p1, Lׅ/pq0;

    .line 70
    .line 71
    invoke-direct {p1, p0}, Lׅ/pq0;-><init>(Lׅ/vb1;)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Lׅ/vb1;->х:Lׅ/pq0;

    .line 75
    .line 76
    return-void
.end method

.method public static final C(Lׅ/rh2;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lׅ/rh2;->D()V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catchall_0
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 6
    .line 7
    const/16 v1, 0x834

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v2, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lׅ/nh2;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v1, v0, v2}, Lׅ/nh2;-><init>(Lcom/google/android/gms/common/api/Status;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->s(Lׅ/ti1;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catch_0
    move-exception p0

    .line 24
    throw p0
.end method

.method public static О()Lׅ/ox1;
    .locals 4

    .line 1
    new-instance v0, Lׅ/ox1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lׅ/ox1;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 8
    .line 9
    const/16 v2, 0x11

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v1, v2, v3, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lׅ/nh2;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, v1, v3}, Lׅ/nh2;-><init>(Lcom/google/android/gms/common/api/Status;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->s(Lׅ/ti1;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method


# virtual methods
.method public final A()Lcom/google/android/gms/cast/MediaInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vb1;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, v1, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 16
    .line 17
    :goto_0
    monitor-exit v0

    .line 18
    return-object v1

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v1
.end method

.method public final B()J
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/vb1;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 8
    .line 9
    invoke-virtual {v1}, Lׅ/xf2;->H()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    monitor-exit v0

    .line 14
    return-wide v1

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
.end method

.method public final H()Z
    .locals 1

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/vb1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-boolean v0, v0, Lcom/google/android/gms/cast/MediaStatus;->c:Z

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public final K()Z
    .locals 3

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/vb1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget v0, v0, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq v0, v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lׅ/vb1;->у()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/vb1;->В:Ljava/lang/Object;

    .line 23
    .line 24
    monitor-enter v0

    .line 25
    :try_start_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lׅ/vb1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    iget v2, v2, Lcom/google/android/gms/cast/MediaStatus;->K:I

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v1

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const/4 v2, 0x0

    .line 40
    :goto_0
    monitor-exit v0

    .line 41
    const/4 v0, 0x2

    .line 42
    if-eq v2, v0, :cond_1

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw v1

    .line 47
    :cond_1
    const/4 v0, 0x1

    .line 48
    return v0

    .line 49
    :cond_2
    :goto_2
    return v1
.end method

.method public final O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vb1;->Х:Lׅ/or2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 10
    .line 11
    iget-object v1, v1, Lׅ/ak2;->B:Ljava/lang/String;

    .line 12
    .line 13
    check-cast v0, Lׅ/hi2;

    .line 14
    .line 15
    invoke-virtual {v0, v1, p0}, Lׅ/hi2;->K(Ljava/lang/String;Lׅ/oj;)Lׅ/ew0;

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lׅ/vp0;->x()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lׅ/vb1;->o()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    new-instance v0, Lׅ/ue2;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-direct {v0, p0, v1}, Lׅ/ue2;-><init>(Lׅ/vb1;I)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final P(Lׅ/bs0;)Lcom/google/android/gms/common/api/internal/BasePendingResult;
    .locals 2

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/vb1;->o()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance v0, Lׅ/tf2;

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-direct {v0, p0, p1, v1}, Lׅ/tf2;-><init>(Lׅ/vb1;Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public final X()J
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/vb1;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, v1, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 16
    .line 17
    :goto_0
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-wide v1, v1, Lcom/google/android/gms/cast/MediaInfo;->y:J

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const-wide/16 v1, 0x0

    .line 23
    .line 24
    :goto_1
    monitor-exit v0

    .line 25
    return-wide v1

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v1
.end method

.method public final o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vb1;->Х:Lׅ/or2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final p()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/vb1;->A()Lcom/google/android/gms/cast/MediaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/vb1;->x()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, Lׅ/vb1;->y()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, 0x6

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    return v2

    .line 23
    :cond_1
    invoke-virtual {p0}, Lׅ/vb1;->Н()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    return v0

    .line 31
    :cond_2
    invoke-virtual {p0}, Lׅ/vb1;->K()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    return v0

    .line 39
    :cond_3
    invoke-virtual {p0}, Lׅ/vb1;->К()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    invoke-virtual {p0}, Lׅ/vb1;->А()Lcom/google/android/gms/cast/MediaQueueItem;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    iget-object v0, v0, Lcom/google/android/gms/cast/MediaQueueItem;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 52
    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    return v2

    .line 56
    :cond_4
    :goto_0
    return v1
.end method

.method public final x()Z
    .locals 2

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/vb1;->y()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    invoke-static {}, Lׅ/vp0;->x()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lׅ/vb1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget v0, v0, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 20
    .line 21
    const/4 v1, 0x5

    .line 22
    if-ne v0, v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Lׅ/vb1;->Н()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lׅ/vb1;->K()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lׅ/vb1;->К()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v0, 0x0

    .line 45
    return v0

    .line 46
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 47
    return v0
.end method

.method public final y()Z
    .locals 2

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/vb1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget v0, v0, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final А()Lcom/google/android/gms/cast/MediaQueueItem;
    .locals 4

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/vb1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_0
    iget v2, v0, Lcom/google/android/gms/cast/MediaStatus;->О:I

    .line 13
    .line 14
    iget-object v3, v0, Lcom/google/android/gms/cast/MediaStatus;->f:Landroid/util/SparseArray;

    .line 15
    .line 16
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/lang/Integer;

    .line 21
    .line 22
    if-nez v2, :cond_1

    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_1
    iget-object v0, v0, Lcom/google/android/gms/cast/MediaStatus;->С:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/google/android/gms/cast/MediaQueueItem;

    .line 36
    .line 37
    return-object v0
.end method

.method public final В(Ljava/lang/String;)V
    .locals 44

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const-string v0, "insertBefore"

    .line 4
    .line 5
    move-object/from16 v2, p0

    .line 6
    .line 7
    iget-object v3, v2, Lׅ/vb1;->А:Lׅ/xf2;

    .line 8
    .line 9
    iget-object v4, v3, Lׅ/xf2;->у:Lׅ/mg2;

    .line 10
    .line 11
    iget-object v5, v3, Lׅ/ak2;->A:Ljava/util/List;

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    new-array v7, v6, [Ljava/lang/Object;

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    aput-object v1, v7, v8

    .line 18
    .line 19
    iget-object v9, v3, Lׅ/ak2;->В:Lׅ/zm0;

    .line 20
    .line 21
    const-string v10, "message received: %s"

    .line 22
    .line 23
    invoke-virtual {v9, v10, v7}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v7, v9, Lׅ/zm0;->В:Ljava/lang/String;

    .line 27
    .line 28
    :try_start_0
    new-instance v10, Lorg/json/JSONObject;

    .line 29
    .line 30
    invoke-direct {v10, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v11, "type"

    .line 34
    .line 35
    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v11

    .line 39
    const-string v12, "requestId"

    .line 40
    .line 41
    const-wide/16 v13, -0x1

    .line 42
    .line 43
    invoke-virtual {v10, v12, v13, v14}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 44
    .line 45
    .line 46
    move-result-wide v12

    .line 47
    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result v14
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    .line 51
    const/16 v16, 0x1

    .line 52
    .line 53
    const-string v6, "itemIds"

    .line 54
    .line 55
    const/4 v15, 0x0

    .line 56
    sparse-switch v14, :sswitch_data_0

    .line 57
    .line 58
    .line 59
    goto/16 :goto_15

    .line 60
    .line 61
    :sswitch_0
    const-string v0, "QUEUE_ITEM_IDS"

    .line 62
    .line 63
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_13

    .line 68
    .line 69
    :try_start_1
    iget-object v4, v3, Lׅ/xf2;->О:Lׅ/mg2;

    .line 70
    .line 71
    invoke-virtual {v4, v12, v13, v8, v15}, Lׅ/mg2;->B(JILׅ/ya0;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3, v10, v0}, Lׅ/xf2;->x(Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 78
    .line 79
    if-eqz v0, :cond_13

    .line 80
    .line 81
    invoke-virtual {v10, v6}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Lׅ/xf2;->Н(Lorg/json/JSONArray;)[I

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-eqz v0, :cond_13

    .line 90
    .line 91
    iget-object v3, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 92
    .line 93
    iget-object v3, v3, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v3, Lׅ/vb1;

    .line 96
    .line 97
    iget-object v3, v3, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_13

    .line 108
    .line 109
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    check-cast v4, Lׅ/ak;

    .line 114
    .line 115
    invoke-virtual {v4, v0}, Lׅ/ak;->у([I)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :catch_0
    move-exception v0

    .line 120
    goto/16 :goto_16

    .line 121
    .line 122
    :sswitch_1
    const-string v0, "MEDIA_STATUS"

    .line 123
    .line 124
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_13

    .line 129
    .line 130
    :try_start_2
    const-string v0, "status"

    .line 131
    .line 132
    invoke-virtual {v10, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-lez v6, :cond_d

    .line 141
    .line 142
    invoke-virtual {v0, v8}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {v4, v12, v13}, Lׅ/mg2;->А(J)Z

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    iget-object v6, v3, Lׅ/xf2;->Р:Lׅ/mg2;

    .line 151
    .line 152
    invoke-virtual {v6}, Lׅ/mg2;->A()Z

    .line 153
    .line 154
    .line 155
    move-result v10

    .line 156
    if-eqz v10, :cond_1

    .line 157
    .line 158
    invoke-virtual {v6, v12, v13}, Lׅ/mg2;->А(J)Z

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    if-eqz v6, :cond_0

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_0
    :goto_1
    const/4 v6, 0x1

    .line 166
    goto :goto_3

    .line 167
    :cond_1
    :goto_2
    iget-object v6, v3, Lׅ/xf2;->P:Lׅ/mg2;

    .line 168
    .line 169
    invoke-virtual {v6}, Lׅ/mg2;->A()Z

    .line 170
    .line 171
    .line 172
    move-result v10

    .line 173
    if-eqz v10, :cond_2

    .line 174
    .line 175
    invoke-virtual {v6, v12, v13}, Lׅ/mg2;->А(J)Z

    .line 176
    .line 177
    .line 178
    move-result v6

    .line 179
    if-nez v6, :cond_2

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_2
    const/4 v6, 0x0

    .line 183
    :goto_3
    if-nez v4, :cond_4

    .line 184
    .line 185
    iget-object v4, v3, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 186
    .line 187
    if-nez v4, :cond_3

    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_3
    invoke-virtual {v4, v0, v6}, Lcom/google/android/gms/cast/MediaStatus;->В(Lorg/json/JSONObject;I)I

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    goto :goto_5

    .line 195
    :cond_4
    :goto_4
    new-instance v17, Lcom/google/android/gms/cast/MediaStatus;

    .line 196
    .line 197
    const/16 v42, 0x0

    .line 198
    .line 199
    const/16 v43, 0x0

    .line 200
    .line 201
    const/16 v18, 0x0

    .line 202
    .line 203
    const-wide/16 v19, 0x0

    .line 204
    .line 205
    const/16 v21, 0x0

    .line 206
    .line 207
    const-wide/16 v22, 0x0

    .line 208
    .line 209
    const/16 v24, 0x0

    .line 210
    .line 211
    const/16 v25, 0x0

    .line 212
    .line 213
    const-wide/16 v26, 0x0

    .line 214
    .line 215
    const-wide/16 v28, 0x0

    .line 216
    .line 217
    const-wide/16 v30, 0x0

    .line 218
    .line 219
    const/16 v32, 0x0

    .line 220
    .line 221
    const/16 v33, 0x0

    .line 222
    .line 223
    const/16 v34, 0x0

    .line 224
    .line 225
    const/16 v35, 0x0

    .line 226
    .line 227
    const/16 v36, 0x0

    .line 228
    .line 229
    const/16 v37, 0x0

    .line 230
    .line 231
    const/16 v38, 0x0

    .line 232
    .line 233
    const/16 v39, 0x0

    .line 234
    .line 235
    const/16 v40, 0x0

    .line 236
    .line 237
    const/16 v41, 0x0

    .line 238
    .line 239
    invoke-direct/range {v17 .. v43}, Lcom/google/android/gms/cast/MediaStatus;-><init>(Lcom/google/android/gms/cast/MediaInfo;JIDIIJJDZ[JIILjava/lang/String;ILjava/util/ArrayList;ZLcom/google/android/gms/cast/AdBreakStatus;Lcom/google/android/gms/cast/VideoInfo;Lcom/google/android/gms/cast/MediaLiveSeekableRange;Lcom/google/android/gms/cast/MediaQueueData;)V

    .line 240
    .line 241
    .line 242
    move-object/from16 v4, v17

    .line 243
    .line 244
    invoke-virtual {v4, v0, v8}, Lcom/google/android/gms/cast/MediaStatus;->В(Lorg/json/JSONObject;I)I

    .line 245
    .line 246
    .line 247
    iput-object v4, v3, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 248
    .line 249
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 250
    .line 251
    .line 252
    move-result-wide v10

    .line 253
    iput-wide v10, v3, Lׅ/xf2;->х:J

    .line 254
    .line 255
    const/16 v0, 0x7f

    .line 256
    .line 257
    :goto_5
    and-int/lit8 v4, v0, 0x1

    .line 258
    .line 259
    if-eqz v4, :cond_5

    .line 260
    .line 261
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 262
    .line 263
    .line 264
    move-result-wide v10

    .line 265
    iput-wide v10, v3, Lׅ/xf2;->х:J

    .line 266
    .line 267
    const/4 v4, -0x1

    .line 268
    iput v4, v3, Lׅ/xf2;->y:I

    .line 269
    .line 270
    const/4 v4, 0x1

    .line 271
    goto :goto_6

    .line 272
    :cond_5
    const/4 v4, 0x0

    .line 273
    :goto_6
    and-int/lit8 v6, v0, 0x2

    .line 274
    .line 275
    if-eqz v6, :cond_6

    .line 276
    .line 277
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 278
    .line 279
    .line 280
    move-result-wide v10

    .line 281
    iput-wide v10, v3, Lׅ/xf2;->х:J

    .line 282
    .line 283
    const/4 v4, 0x1

    .line 284
    :cond_6
    and-int/lit16 v6, v0, 0x80

    .line 285
    .line 286
    if-eqz v6, :cond_7

    .line 287
    .line 288
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 289
    .line 290
    .line 291
    move-result-wide v10

    .line 292
    iput-wide v10, v3, Lׅ/xf2;->х:J

    .line 293
    .line 294
    :cond_7
    and-int/lit8 v6, v0, 0x4

    .line 295
    .line 296
    if-eqz v6, :cond_8

    .line 297
    .line 298
    invoke-virtual {v3}, Lׅ/xf2;->y()V

    .line 299
    .line 300
    .line 301
    :cond_8
    and-int/lit8 v6, v0, 0x8

    .line 302
    .line 303
    if-eqz v6, :cond_9

    .line 304
    .line 305
    invoke-virtual {v3}, Lׅ/xf2;->К()V

    .line 306
    .line 307
    .line 308
    :cond_9
    and-int/lit8 v6, v0, 0x10

    .line 309
    .line 310
    if-eqz v6, :cond_a

    .line 311
    .line 312
    invoke-virtual {v3}, Lׅ/xf2;->у()V

    .line 313
    .line 314
    .line 315
    :cond_a
    and-int/lit8 v6, v0, 0x20

    .line 316
    .line 317
    if-eqz v6, :cond_b

    .line 318
    .line 319
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 320
    .line 321
    .line 322
    move-result-wide v10

    .line 323
    iput-wide v10, v3, Lׅ/xf2;->х:J

    .line 324
    .line 325
    iget-object v6, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 326
    .line 327
    if-eqz v6, :cond_b

    .line 328
    .line 329
    invoke-virtual {v6}, Lׅ/xz1;->e()V

    .line 330
    .line 331
    .line 332
    :cond_b
    and-int/lit8 v0, v0, 0x40

    .line 333
    .line 334
    if-eqz v0, :cond_c

    .line 335
    .line 336
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 337
    .line 338
    .line 339
    move-result-wide v10

    .line 340
    iput-wide v10, v3, Lׅ/xf2;->х:J

    .line 341
    .line 342
    goto :goto_7

    .line 343
    :cond_c
    if-eqz v4, :cond_e

    .line 344
    .line 345
    :goto_7
    invoke-virtual {v3}, Lׅ/xf2;->K()V

    .line 346
    .line 347
    .line 348
    goto :goto_8

    .line 349
    :cond_d
    iput-object v15, v3, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 350
    .line 351
    invoke-virtual {v3}, Lׅ/xf2;->K()V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v3}, Lׅ/xf2;->y()V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v3}, Lׅ/xf2;->К()V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v3}, Lׅ/xf2;->у()V

    .line 361
    .line 362
    .line 363
    :cond_e
    :goto_8
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    if-eqz v3, :cond_13

    .line 372
    .line 373
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    check-cast v3, Lׅ/mg2;

    .line 378
    .line 379
    invoke-virtual {v3, v12, v13, v8, v15}, Lׅ/mg2;->B(JILׅ/ya0;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    .line 380
    .line 381
    .line 382
    goto :goto_9

    .line 383
    :sswitch_2
    const-string v0, "INVALID_PLAYER_STATE"

    .line 384
    .line 385
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    if-eqz v0, :cond_13

    .line 390
    .line 391
    :try_start_3
    const-string v0, "received unexpected error: Invalid Player State."

    .line 392
    .line 393
    new-array v3, v8, [Ljava/lang/Object;

    .line 394
    .line 395
    invoke-virtual {v9, v0, v3}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    invoke-static {v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 400
    .line 401
    .line 402
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 407
    .line 408
    .line 409
    move-result v3

    .line 410
    if-eqz v3, :cond_13

    .line 411
    .line 412
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    check-cast v3, Lׅ/mg2;

    .line 417
    .line 418
    invoke-static {v10}, Lׅ/xf2;->Х(Lorg/json/JSONObject;)Lׅ/ya0;

    .line 419
    .line 420
    .line 421
    move-result-object v4

    .line 422
    const/16 v5, 0x834

    .line 423
    .line 424
    invoke-virtual {v3, v12, v13, v5, v4}, Lׅ/mg2;->B(JILׅ/ya0;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_0

    .line 425
    .line 426
    .line 427
    goto :goto_a

    .line 428
    :sswitch_3
    const-string v4, "QUEUE_CHANGE"

    .line 429
    .line 430
    invoke-virtual {v11, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 431
    .line 432
    .line 433
    move-result v5

    .line 434
    if-eqz v5, :cond_13

    .line 435
    .line 436
    :try_start_4
    iget-object v5, v3, Lׅ/xf2;->о:Lׅ/mg2;

    .line 437
    .line 438
    invoke-virtual {v5, v12, v13, v8, v15}, Lׅ/mg2;->B(JILׅ/ya0;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v3, v10, v4}, Lׅ/xf2;->x(Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    iget-object v4, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 445
    .line 446
    if-eqz v4, :cond_13

    .line 447
    .line 448
    const-string v4, "changeType"

    .line 449
    .line 450
    invoke-virtual {v10, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v4

    .line 454
    invoke-virtual {v10, v6}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 455
    .line 456
    .line 457
    move-result-object v5

    .line 458
    invoke-static {v5}, Lׅ/xf2;->Н(Lorg/json/JSONArray;)[I

    .line 459
    .line 460
    .line 461
    move-result-object v5

    .line 462
    invoke-virtual {v10, v0, v8}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 463
    .line 464
    .line 465
    move-result v11

    .line 466
    if-eqz v5, :cond_13

    .line 467
    .line 468
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 469
    .line 470
    .line 471
    move-result v12
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_0

    .line 472
    sparse-switch v12, :sswitch_data_1

    .line 473
    .line 474
    .line 475
    goto/16 :goto_15

    .line 476
    .line 477
    :sswitch_4
    const-string v0, "ITEMS_CHANGE"

    .line 478
    .line 479
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    if-eqz v0, :cond_13

    .line 484
    .line 485
    :try_start_5
    iget-object v0, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 486
    .line 487
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 488
    .line 489
    check-cast v0, Lׅ/vb1;

    .line 490
    .line 491
    iget-object v0, v0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 492
    .line 493
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 494
    .line 495
    .line 496
    move-result-object v0

    .line 497
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 498
    .line 499
    .line 500
    move-result v3

    .line 501
    if-eqz v3, :cond_13

    .line 502
    .line 503
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    check-cast v3, Lׅ/ak;

    .line 508
    .line 509
    invoke-virtual {v3, v5}, Lׅ/ak;->O([I)V
    :try_end_5
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_0

    .line 510
    .line 511
    .line 512
    goto :goto_b

    .line 513
    :sswitch_5
    const-string v5, "UPDATE"

    .line 514
    .line 515
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    move-result v4

    .line 519
    if-eqz v4, :cond_13

    .line 520
    .line 521
    :try_start_6
    invoke-virtual {v10, v6}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 522
    .line 523
    .line 524
    move-result-object v4

    .line 525
    invoke-static {v4}, Lׅ/xf2;->Н(Lorg/json/JSONArray;)[I

    .line 526
    .line 527
    .line 528
    move-result-object v4

    .line 529
    const-string v5, "A list of item IDs is expected in a QUEUE UPDATE message."

    .line 530
    .line 531
    invoke-static {v4, v5}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    const-string v5, "reorderItemIds"

    .line 535
    .line 536
    invoke-virtual {v10, v5}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 537
    .line 538
    .line 539
    move-result-object v5

    .line 540
    if-eqz v5, :cond_f

    .line 541
    .line 542
    invoke-static {v4}, Lׅ/sj;->А([I)Ljava/util/ArrayList;

    .line 543
    .line 544
    .line 545
    move-result-object v4

    .line 546
    invoke-virtual {v10, v0, v8}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 547
    .line 548
    .line 549
    move-result v0

    .line 550
    invoke-static {v5}, Lׅ/xf2;->Н(Lorg/json/JSONArray;)[I

    .line 551
    .line 552
    .line 553
    move-result-object v5

    .line 554
    invoke-static {v5}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 555
    .line 556
    .line 557
    invoke-static {v5}, Lׅ/sj;->А([I)Ljava/util/ArrayList;

    .line 558
    .line 559
    .line 560
    move-result-object v5

    .line 561
    iget-object v3, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 562
    .line 563
    iget-object v3, v3, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 564
    .line 565
    check-cast v3, Lׅ/vb1;

    .line 566
    .line 567
    iget-object v3, v3, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 568
    .line 569
    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 570
    .line 571
    .line 572
    move-result-object v3

    .line 573
    :goto_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 574
    .line 575
    .line 576
    move-result v6

    .line 577
    if-eqz v6, :cond_13

    .line 578
    .line 579
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v6

    .line 583
    check-cast v6, Lׅ/ak;

    .line 584
    .line 585
    invoke-virtual {v6, v4, v5, v0}, Lׅ/ak;->p(Ljava/util/ArrayList;Ljava/util/ArrayList;I)V

    .line 586
    .line 587
    .line 588
    goto :goto_c

    .line 589
    :cond_f
    iget-object v0, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 590
    .line 591
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 592
    .line 593
    check-cast v0, Lׅ/vb1;

    .line 594
    .line 595
    iget-object v0, v0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 596
    .line 597
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 602
    .line 603
    .line 604
    move-result v3

    .line 605
    if-eqz v3, :cond_13

    .line 606
    .line 607
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object v3

    .line 611
    check-cast v3, Lׅ/ak;

    .line 612
    .line 613
    invoke-virtual {v3, v4}, Lׅ/ak;->у([I)V
    :try_end_6
    .catch Lorg/json/JSONException; {:try_start_6 .. :try_end_6} :catch_0

    .line 614
    .line 615
    .line 616
    goto :goto_d

    .line 617
    :sswitch_6
    const-string v0, "REMOVE"

    .line 618
    .line 619
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 620
    .line 621
    .line 622
    move-result v0

    .line 623
    if-eqz v0, :cond_13

    .line 624
    .line 625
    :try_start_7
    iget-object v0, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 626
    .line 627
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 628
    .line 629
    check-cast v0, Lׅ/vb1;

    .line 630
    .line 631
    iget-object v0, v0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 632
    .line 633
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 638
    .line 639
    .line 640
    move-result v3

    .line 641
    if-eqz v3, :cond_13

    .line 642
    .line 643
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    move-result-object v3

    .line 647
    check-cast v3, Lׅ/ak;

    .line 648
    .line 649
    invoke-virtual {v3, v5}, Lׅ/ak;->P([I)V
    :try_end_7
    .catch Lorg/json/JSONException; {:try_start_7 .. :try_end_7} :catch_0

    .line 650
    .line 651
    .line 652
    goto :goto_e

    .line 653
    :sswitch_7
    const-string v0, "INSERT"

    .line 654
    .line 655
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 656
    .line 657
    .line 658
    move-result v0

    .line 659
    if-eqz v0, :cond_13

    .line 660
    .line 661
    :try_start_8
    iget-object v0, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 662
    .line 663
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 664
    .line 665
    check-cast v0, Lׅ/vb1;

    .line 666
    .line 667
    iget-object v0, v0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 668
    .line 669
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 674
    .line 675
    .line 676
    move-result v3

    .line 677
    if-eqz v3, :cond_13

    .line 678
    .line 679
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 680
    .line 681
    .line 682
    move-result-object v3

    .line 683
    check-cast v3, Lׅ/ak;

    .line 684
    .line 685
    invoke-virtual {v3, v5, v11}, Lׅ/ak;->K([II)V
    :try_end_8
    .catch Lorg/json/JSONException; {:try_start_8 .. :try_end_8} :catch_0

    .line 686
    .line 687
    .line 688
    goto :goto_f

    .line 689
    :sswitch_8
    const-string v0, "ERROR"

    .line 690
    .line 691
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 692
    .line 693
    .line 694
    move-result v0

    .line 695
    if-eqz v0, :cond_13

    .line 696
    .line 697
    :try_start_9
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 698
    .line 699
    .line 700
    move-result-object v0

    .line 701
    :goto_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 702
    .line 703
    .line 704
    move-result v4

    .line 705
    if-eqz v4, :cond_10

    .line 706
    .line 707
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 708
    .line 709
    .line 710
    move-result-object v4

    .line 711
    check-cast v4, Lׅ/mg2;

    .line 712
    .line 713
    invoke-static {v10}, Lׅ/xf2;->Х(Lorg/json/JSONObject;)Lׅ/ya0;

    .line 714
    .line 715
    .line 716
    move-result-object v5

    .line 717
    const/16 v6, 0x834

    .line 718
    .line 719
    invoke-virtual {v4, v12, v13, v6, v5}, Lׅ/mg2;->B(JILׅ/ya0;)V

    .line 720
    .line 721
    .line 722
    goto :goto_10

    .line 723
    :cond_10
    iget-object v0, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 724
    .line 725
    if-eqz v0, :cond_13

    .line 726
    .line 727
    invoke-static {v10}, Lcom/google/android/gms/cast/MediaError;->В(Lorg/json/JSONObject;)Lcom/google/android/gms/cast/MediaError;

    .line 728
    .line 729
    .line 730
    iget-object v0, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 731
    .line 732
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 733
    .line 734
    check-cast v0, Lׅ/vb1;

    .line 735
    .line 736
    iget-object v0, v0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 737
    .line 738
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 739
    .line 740
    .line 741
    move-result-object v0

    .line 742
    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 743
    .line 744
    .line 745
    move-result v3

    .line 746
    if-eqz v3, :cond_13

    .line 747
    .line 748
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 749
    .line 750
    .line 751
    move-result-object v3

    .line 752
    check-cast v3, Lׅ/ak;

    .line 753
    .line 754
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_9
    .catch Lorg/json/JSONException; {:try_start_9 .. :try_end_9} :catch_0

    .line 755
    .line 756
    .line 757
    goto :goto_11

    .line 758
    :sswitch_9
    const-string v0, "LOAD_FAILED"

    .line 759
    .line 760
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 761
    .line 762
    .line 763
    move-result v0

    .line 764
    if-eqz v0, :cond_13

    .line 765
    .line 766
    :try_start_a
    invoke-static {v10}, Lׅ/xf2;->Х(Lorg/json/JSONObject;)Lׅ/ya0;

    .line 767
    .line 768
    .line 769
    move-result-object v0

    .line 770
    const/16 v5, 0x834

    .line 771
    .line 772
    invoke-virtual {v4, v12, v13, v5, v0}, Lׅ/mg2;->B(JILׅ/ya0;)V
    :try_end_a
    .catch Lorg/json/JSONException; {:try_start_a .. :try_end_a} :catch_0

    .line 773
    .line 774
    .line 775
    return-void

    .line 776
    :sswitch_a
    const-string v0, "INVALID_REQUEST"

    .line 777
    .line 778
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 779
    .line 780
    .line 781
    move-result v0

    .line 782
    if-eqz v0, :cond_13

    .line 783
    .line 784
    :try_start_b
    const-string v0, "received unexpected error: Invalid Request."

    .line 785
    .line 786
    new-array v3, v8, [Ljava/lang/Object;

    .line 787
    .line 788
    invoke-virtual {v9, v0, v3}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    move-result-object v0

    .line 792
    invoke-static {v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 793
    .line 794
    .line 795
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 796
    .line 797
    .line 798
    move-result-object v0

    .line 799
    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 800
    .line 801
    .line 802
    move-result v3

    .line 803
    if-eqz v3, :cond_13

    .line 804
    .line 805
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 806
    .line 807
    .line 808
    move-result-object v3

    .line 809
    check-cast v3, Lׅ/mg2;

    .line 810
    .line 811
    invoke-static {v10}, Lׅ/xf2;->Х(Lorg/json/JSONObject;)Lׅ/ya0;

    .line 812
    .line 813
    .line 814
    move-result-object v4

    .line 815
    const/16 v5, 0x7d1

    .line 816
    .line 817
    invoke-virtual {v3, v12, v13, v5, v4}, Lׅ/mg2;->B(JILׅ/ya0;)V
    :try_end_b
    .catch Lorg/json/JSONException; {:try_start_b .. :try_end_b} :catch_0

    .line 818
    .line 819
    .line 820
    goto :goto_12

    .line 821
    :sswitch_b
    const-string v0, "QUEUE_ITEMS"

    .line 822
    .line 823
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 824
    .line 825
    .line 826
    move-result v4

    .line 827
    if-eqz v4, :cond_13

    .line 828
    .line 829
    :try_start_c
    iget-object v4, v3, Lׅ/xf2;->O:Lׅ/mg2;

    .line 830
    .line 831
    invoke-virtual {v4, v12, v13, v8, v15}, Lׅ/mg2;->B(JILׅ/ya0;)V

    .line 832
    .line 833
    .line 834
    invoke-virtual {v3, v10, v0}, Lׅ/xf2;->x(Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 835
    .line 836
    .line 837
    iget-object v0, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 838
    .line 839
    if-nez v0, :cond_11

    .line 840
    .line 841
    goto :goto_15

    .line 842
    :cond_11
    const-string v0, "items"

    .line 843
    .line 844
    invoke-virtual {v10, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 845
    .line 846
    .line 847
    move-result-object v0

    .line 848
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 849
    .line 850
    .line 851
    move-result v4

    .line 852
    new-array v4, v4, [Lcom/google/android/gms/cast/MediaQueueItem;

    .line 853
    .line 854
    const/4 v5, 0x0

    .line 855
    :goto_13
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 856
    .line 857
    .line 858
    move-result v6

    .line 859
    if-ge v5, v6, :cond_12

    .line 860
    .line 861
    new-instance v6, Lׅ/ul0;

    .line 862
    .line 863
    invoke-virtual {v0, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 864
    .line 865
    .line 866
    move-result-object v10

    .line 867
    invoke-direct {v6, v10}, Lׅ/ul0;-><init>(Lorg/json/JSONObject;)V

    .line 868
    .line 869
    .line 870
    invoke-virtual {v6}, Lׅ/ul0;->X()Lcom/google/android/gms/cast/MediaQueueItem;

    .line 871
    .line 872
    .line 873
    move-result-object v6

    .line 874
    aput-object v6, v4, v5

    .line 875
    .line 876
    add-int/lit8 v5, v5, 0x1

    .line 877
    .line 878
    goto :goto_13

    .line 879
    :cond_12
    iget-object v0, v3, Lׅ/xf2;->x:Lׅ/xz1;

    .line 880
    .line 881
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 882
    .line 883
    check-cast v0, Lׅ/vb1;

    .line 884
    .line 885
    iget-object v0, v0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 886
    .line 887
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 888
    .line 889
    .line 890
    move-result-object v0

    .line 891
    :goto_14
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 892
    .line 893
    .line 894
    move-result v3

    .line 895
    if-eqz v3, :cond_13

    .line 896
    .line 897
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 898
    .line 899
    .line 900
    move-result-object v3

    .line 901
    check-cast v3, Lׅ/ak;

    .line 902
    .line 903
    invoke-virtual {v3, v4}, Lׅ/ak;->H([Lcom/google/android/gms/cast/MediaQueueItem;)V
    :try_end_c
    .catch Lorg/json/JSONException; {:try_start_c .. :try_end_c} :catch_0

    .line 904
    .line 905
    .line 906
    goto :goto_14

    .line 907
    :sswitch_c
    const-string v0, "LOAD_CANCELLED"

    .line 908
    .line 909
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 910
    .line 911
    .line 912
    move-result v0

    .line 913
    if-eqz v0, :cond_13

    .line 914
    .line 915
    :try_start_d
    invoke-static {v10}, Lׅ/xf2;->Х(Lorg/json/JSONObject;)Lׅ/ya0;

    .line 916
    .line 917
    .line 918
    move-result-object v0

    .line 919
    const/16 v3, 0x835

    .line 920
    .line 921
    invoke-virtual {v4, v12, v13, v3, v0}, Lׅ/mg2;->B(JILׅ/ya0;)V
    :try_end_d
    .catch Lorg/json/JSONException; {:try_start_d .. :try_end_d} :catch_0

    .line 922
    .line 923
    .line 924
    :cond_13
    :goto_15
    return-void

    .line 925
    :catch_1
    move-exception v0

    .line 926
    const/16 v16, 0x1

    .line 927
    .line 928
    :goto_16
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 929
    .line 930
    .line 931
    move-result-object v0

    .line 932
    const/4 v3, 0x2

    .line 933
    new-array v3, v3, [Ljava/lang/Object;

    .line 934
    .line 935
    aput-object v0, v3, v8

    .line 936
    .line 937
    aput-object v1, v3, v16

    .line 938
    .line 939
    const-string v0, "Message is malformed (%s); ignoring: %s"

    .line 940
    .line 941
    invoke-virtual {v9, v0, v3}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 942
    .line 943
    .line 944
    move-result-object v0

    .line 945
    invoke-static {v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 946
    .line 947
    .line 948
    return-void

    .line 949
    :sswitch_data_0
    .sparse-switch
        -0x6d1d76e8 -> :sswitch_c
        -0x6ab4c52e -> :sswitch_b
        -0x430e23f9 -> :sswitch_a
        -0xfa7664a -> :sswitch_9
        0x3f2d9e8 -> :sswitch_8
        0x93422be -> :sswitch_3
        0x19b9b2fb -> :sswitch_2
        0x3115c4cd -> :sswitch_1
        0x7d988afa -> :sswitch_0
    .end sparse-switch

    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    :sswitch_data_1
    .sparse-switch
        -0x7efc4947 -> :sswitch_7
        -0x7022137c -> :sswitch_6
        -0x6a6cd337 -> :sswitch_5
        0x42ef412f -> :sswitch_4
    .end sparse-switch
.end method

.method public final К()Z
    .locals 1

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/vb1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget v0, v0, Lcom/google/android/gms/cast/MediaStatus;->О:I

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public final Н()Z
    .locals 2

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/vb1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget v0, v0, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final Р(Lׅ/ak;)V
    .locals 1

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final Х()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vb1;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/vb1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget v1, v1, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v1, 0x1

    .line 19
    :goto_0
    monitor-exit v0

    .line 20
    return v1

    .line 21
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1
.end method

.method public final о(Lׅ/hi2;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Lׅ/k32;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/vb1;->Х:Lׅ/or2;

    .line 4
    .line 5
    if-ne v1, p1, :cond_0

    .line 6
    .line 7
    goto :goto_3

    .line 8
    :cond_0
    if-eqz v1, :cond_2

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 11
    .line 12
    iget-object v3, v2, Lׅ/ak2;->A:Ljava/util/List;

    .line 13
    .line 14
    monitor-enter v3

    .line 15
    :try_start_0
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-eqz v5, :cond_1

    .line 24
    .line 25
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    check-cast v5, Lׅ/mg2;

    .line 30
    .line 31
    const/16 v6, 0x7d2

    .line 32
    .line 33
    invoke-virtual {v5, v6}, Lׅ/mg2;->Х(I)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    invoke-virtual {v2}, Lׅ/xf2;->X()V

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lׅ/vb1;->х:Lׅ/pq0;

    .line 44
    .line 45
    invoke-virtual {v2}, Lׅ/pq0;->А()V

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lׅ/vp0;->x()V

    .line 49
    .line 50
    .line 51
    iget-object v2, p0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 52
    .line 53
    iget-object v2, v2, Lׅ/ak2;->B:Ljava/lang/String;

    .line 54
    .line 55
    check-cast v1, Lׅ/hi2;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Lׅ/hi2;->у(Ljava/lang/String;)Lׅ/ew0;

    .line 58
    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    iput-object v1, v0, Lׅ/k32;->A:Ljava/lang/Object;

    .line 62
    .line 63
    iget-object v2, p0, Lׅ/vb1;->B:Lׅ/fd;

    .line 64
    .line 65
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :goto_1
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    throw p1

    .line 71
    :cond_2
    :goto_2
    iput-object p1, p0, Lׅ/vb1;->Х:Lׅ/or2;

    .line 72
    .line 73
    if-eqz p1, :cond_3

    .line 74
    .line 75
    iput-object p1, v0, Lׅ/k32;->A:Ljava/lang/Object;

    .line 76
    .line 77
    :cond_3
    :goto_3
    return-void
.end method

.method public final р()V
    .locals 3

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/vb1;->Х()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x4

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lׅ/vb1;->o()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    new-instance v0, Lׅ/cg2;

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    invoke-direct {v0, p0, v2, v1}, Lׅ/cg2;-><init>(Lׅ/vb1;Lorg/json/JSONObject;I)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    :goto_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/vb1;->o()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_3

    .line 47
    .line 48
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    new-instance v0, Lׅ/cg2;

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-direct {v0, p0, v2, v1}, Lׅ/cg2;-><init>(Lׅ/vb1;Lorg/json/JSONObject;I)V

    .line 56
    .line 57
    .line 58
    invoke-static {v0}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final у()Z
    .locals 2

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/vb1;->A()Lcom/google/android/gms/cast/MediaInfo;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget v0, v0, Lcom/google/android/gms/cast/MediaInfo;->A:I

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final х()Lcom/google/android/gms/cast/MediaStatus;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vb1;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    return-object v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw v1
.end method
