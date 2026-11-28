.class public final Lׅ/hi2;
.super Lׅ/v80;
.source "_"

# interfaces
.implements Lׅ/or2;


# static fields
.field public static final h:Lׅ/zm0;

.field public static final i:Lׅ/g7;


# instance fields
.field public C:Z

.field public H:Z

.field public K:Lׅ/fd;

.field public O:Lcom/google/android/gms/cast/ApplicationMetadata;

.field public P:Lׅ/b02;

.field public final a:Lcom/google/android/gms/cast/CastDevice;

.field public final b:Ljava/util/HashMap;

.field public c:I

.field public final d:Ljava/util/HashMap;

.field public final e:Lׅ/tv2;

.field public final f:Ljava/util/List;

.field public g:I

.field public o:D

.field public final p:Ljava/lang/Object;

.field public final К:Lׅ/ei2;

.field public Н:Z

.field public final О:Ljava/lang/Object;

.field public Р:Lׅ/b02;

.field public С:I

.field public о:Ljava/lang/String;

.field public final р:Ljava/util/concurrent/atomic/AtomicLong;

.field public с:Lcom/google/android/gms/cast/zzat;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "CastClient"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/hi2;->h:Lׅ/zm0;

    .line 10
    .line 11
    new-instance v0, Lׅ/lc2;

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    invoke-direct {v0, v1}, Lׅ/lc2;-><init>(I)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lׅ/g7;

    .line 18
    .line 19
    const-string v2, "Cast.API_CXLESS"

    .line 20
    .line 21
    sget-object v3, Lׅ/if2;->В:Lׅ/kx;

    .line 22
    .line 23
    invoke-direct {v1, v2, v0, v3}, Lׅ/g7;-><init>(Ljava/lang/String;Lׅ/vp0;Lׅ/kx;)V

    .line 24
    .line 25
    .line 26
    sput-object v1, Lׅ/hi2;->i:Lׅ/g7;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/mj;)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/hi2;->i:Lׅ/g7;

    .line 2
    .line 3
    sget-object v1, Lׅ/u80;->А:Lׅ/u80;

    .line 4
    .line 5
    invoke-direct {p0, p1, v0, p2, v1}, Lׅ/v80;-><init>(Landroid/content/Context;Lׅ/g7;Lׅ/u5;Lׅ/u80;)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lׅ/ei2;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lׅ/ei2;-><init>(Lׅ/hi2;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lׅ/hi2;->К:Lׅ/ei2;

    .line 14
    .line 15
    new-instance p1, Ljava/lang/Object;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lׅ/hi2;->p:Ljava/lang/Object;

    .line 21
    .line 22
    new-instance p1, Ljava/lang/Object;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lׅ/hi2;->О:Ljava/lang/Object;

    .line 28
    .line 29
    new-instance p1, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Lj$/util/DesugarCollections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lׅ/hi2;->f:Ljava/util/List;

    .line 39
    .line 40
    iget-object p1, p2, Lׅ/mj;->A:Lׅ/tv2;

    .line 41
    .line 42
    iput-object p1, p0, Lׅ/hi2;->e:Lׅ/tv2;

    .line 43
    .line 44
    iget-object p1, p2, Lׅ/mj;->B:Lcom/google/android/gms/cast/CastDevice;

    .line 45
    .line 46
    iput-object p1, p0, Lׅ/hi2;->a:Lcom/google/android/gms/cast/CastDevice;

    .line 47
    .line 48
    new-instance p1, Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lׅ/hi2;->b:Ljava/util/HashMap;

    .line 54
    .line 55
    new-instance p1, Ljava/util/HashMap;

    .line 56
    .line 57
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Lׅ/hi2;->d:Ljava/util/HashMap;

    .line 61
    .line 62
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 63
    .line 64
    const-wide/16 v0, 0x0

    .line 65
    .line 66
    invoke-direct {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lׅ/hi2;->р:Ljava/util/concurrent/atomic/AtomicLong;

    .line 70
    .line 71
    const/4 p1, 0x1

    .line 72
    iput p1, p0, Lׅ/hi2;->g:I

    .line 73
    .line 74
    invoke-virtual {p0}, Lׅ/hi2;->H()V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public static A(Lׅ/hi2;JI)V
    .locals 0

    .line 1
    iget-object p0, p0, Lׅ/hi2;->b:Ljava/util/HashMap;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Lׅ/b02;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    if-eqz p2, :cond_2

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    if-nez p3, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2, p0}, Lׅ/b02;->B(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p1, Lcom/google/android/gms/common/api/Status;

    .line 28
    .line 29
    invoke-direct {p1, p3, p0, p0, p0}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p1, Lcom/google/android/gms/common/api/Status;->X:Landroid/app/PendingIntent;

    .line 33
    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    new-instance p0, Lׅ/jc1;

    .line 37
    .line 38
    invoke-direct {p0, p1}, Lׅ/x5;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance p0, Lׅ/x5;

    .line 43
    .line 44
    invoke-direct {p0, p1}, Lׅ/x5;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-virtual {p2, p0}, Lׅ/b02;->В(Ljava/lang/Exception;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    return-void

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw p1
.end method

.method public static Р(Lׅ/hi2;)Landroid/os/Handler;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/hi2;->K:Lׅ/fd;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/fd;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/v80;->X:Landroid/os/Looper;

    .line 8
    .line 9
    const/4 v2, 0x5

    .line 10
    invoke-direct {v0, v1, v2}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/hi2;->K:Lׅ/fd;

    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lׅ/hi2;->K:Lׅ/fd;

    .line 16
    .line 17
    return-object p0
.end method

.method public static х(Lׅ/hi2;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/hi2;->О:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/hi2;->P:Lׅ/b02;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p0

    .line 11
    goto :goto_2

    .line 12
    :cond_0
    const/4 v2, 0x0

    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    new-instance p1, Lcom/google/android/gms/common/api/Status;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {p1, v3, v2, v2, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Lׅ/b02;->B(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    new-instance v3, Lcom/google/android/gms/common/api/Status;

    .line 26
    .line 27
    invoke-direct {v3, p1, v2, v2, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, v3, Lcom/google/android/gms/common/api/Status;->X:Landroid/app/PendingIntent;

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    new-instance p1, Lׅ/jc1;

    .line 35
    .line 36
    invoke-direct {p1, v3}, Lׅ/x5;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    new-instance p1, Lׅ/x5;

    .line 41
    .line 42
    invoke-direct {p1, v3}, Lׅ/x5;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    invoke-virtual {v1, p1}, Lׅ/b02;->В(Ljava/lang/Exception;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    iput-object v2, p0, Lׅ/hi2;->P:Lׅ/b02;

    .line 49
    .line 50
    monitor-exit v0

    .line 51
    return-void

    .line 52
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    throw p0
.end method


# virtual methods
.method public final H()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/hi2;->a:Lcom/google/android/gms/cast/CastDevice;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/gms/cast/CastDevice;->P:Lׅ/y10;

    .line 4
    .line 5
    const/16 v2, 0x800

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Lׅ/y10;->A(I)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x4

    .line 15
    invoke-virtual {v1, v2}, Lׅ/y10;->A(I)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-virtual {v1, v2}, Lׅ/y10;->A(I)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    iget-object v0, v0, Lcom/google/android/gms/cast/CastDevice;->y:Ljava/lang/String;

    .line 29
    .line 30
    const-string v1, "Chromecast Audio"

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    return-void
.end method

.method public final K(Ljava/lang/String;Lׅ/oj;)Lׅ/ew0;
    .locals 2

    .line 1
    invoke-static {p1}, Lׅ/sj;->B(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/hi2;->d:Ljava/util/HashMap;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    monitor-exit v0

    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw p1

    .line 17
    :cond_0
    :goto_0
    invoke-static {}, Lׅ/bu1;->А()Lׅ/bu1;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lׅ/dh2;

    .line 22
    .line 23
    invoke-direct {v1, p0, p1, p2}, Lׅ/dh2;-><init>(Lׅ/hi2;Ljava/lang/String;Lׅ/oj;)V

    .line 24
    .line 25
    .line 26
    iput-object v1, v0, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 27
    .line 28
    const/16 p1, 0x20dd

    .line 29
    .line 30
    iput p1, v0, Lׅ/bu1;->B:I

    .line 31
    .line 32
    invoke-virtual {v0}, Lׅ/bu1;->B()Lׅ/bu1;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const/4 p2, 0x1

    .line 37
    invoke-virtual {p0, p2, p1}, Lׅ/v80;->А(ILׅ/bu1;)Lׅ/ew0;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1
.end method

.method public final X()V
    .locals 3

    .line 1
    sget-object v0, Lׅ/hi2;->h:Lׅ/zm0;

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
    invoke-virtual {v0, v1, v2}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/hi2;->d:Ljava/util/HashMap;

    .line 12
    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    return-void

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

.method public final x(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/hi2;->p:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/hi2;->Р:Lׅ/b02;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    new-instance v3, Lcom/google/android/gms/common/api/Status;

    .line 10
    .line 11
    invoke-direct {v3, p1, v2, v2, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, v3, Lcom/google/android/gms/common/api/Status;->X:Landroid/app/PendingIntent;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    new-instance p1, Lׅ/jc1;

    .line 19
    .line 20
    invoke-direct {p1, v3}, Lׅ/x5;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Lׅ/x5;

    .line 25
    .line 26
    invoke-direct {p1, v3}, Lׅ/x5;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    invoke-virtual {v1, p1}, Lׅ/b02;->В(Ljava/lang/Exception;)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    :goto_1
    iput-object v2, p0, Lׅ/hi2;->Р:Lׅ/b02;

    .line 36
    .line 37
    monitor-exit v0

    .line 38
    return-void

    .line 39
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw p1
.end method

.method public final y()Lׅ/ew0;
    .locals 2

    .line 1
    invoke-static {}, Lׅ/bu1;->А()Lׅ/bu1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lׅ/za0;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v1, v0, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 11
    .line 12
    const/16 v1, 0x20d3

    .line 13
    .line 14
    iput v1, v0, Lׅ/bu1;->B:I

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/bu1;->B()Lׅ/bu1;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {p0, v1, v0}, Lׅ/v80;->А(ILׅ/bu1;)Lׅ/ew0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0}, Lׅ/hi2;->X()V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lׅ/hi2;->К:Lׅ/ei2;

    .line 29
    .line 30
    invoke-virtual {p0, v1}, Lׅ/hi2;->Х(Lׅ/af2;)Lׅ/ew0;

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public final К(Ljava/lang/String;Ljava/lang/String;)Lׅ/ew0;
    .locals 3

    .line 1
    invoke-static {p1}, Lׅ/sj;->B(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/high16 v1, 0x80000

    .line 15
    .line 16
    if-gt v0, v1, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lׅ/bu1;->А()Lׅ/bu1;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lׅ/mh2;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-direct {v1, p0, p1, p2, v2}, Lׅ/mh2;-><init>(Lׅ/hi2;Ljava/lang/String;Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    iput-object v1, v0, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 29
    .line 30
    const/16 p1, 0x20d5

    .line 31
    .line 32
    iput p1, v0, Lׅ/bu1;->B:I

    .line 33
    .line 34
    invoke-virtual {v0}, Lׅ/bu1;->B()Lׅ/bu1;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const/4 p2, 0x1

    .line 39
    invoke-virtual {p0, p2, p1}, Lׅ/v80;->А(ILׅ/bu1;)Lׅ/ew0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :cond_0
    const/4 p1, 0x0

    .line 45
    new-array p1, p1, [Ljava/lang/Object;

    .line 46
    .line 47
    sget-object p2, Lׅ/hi2;->h:Lׅ/zm0;

    .line 48
    .line 49
    iget-object v0, p2, Lׅ/zm0;->В:Ljava/lang/String;

    .line 50
    .line 51
    const-string v1, "Message send failed. Message exceeds maximum size"

    .line 52
    .line 53
    invoke-virtual {p2, v1, p1}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 61
    .line 62
    const-string p2, "Message exceeds maximum size524288"

    .line 63
    .line 64
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 69
    .line 70
    const-string p2, "The message payload cannot be null or empty"

    .line 71
    .line 72
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p1
.end method

.method public final Н()Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/hi2;->g:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final Х(Lׅ/af2;)Lׅ/ew0;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lׅ/v80;->B(Lׅ/af2;)Lׅ/yl0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p1, p1, Lׅ/yl0;->В:Lׅ/xl0;

    .line 6
    .line 7
    const-string v0, "Key must not be null"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lׅ/v80;->у:Lׅ/a90;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    new-instance v1, Lׅ/b02;

    .line 18
    .line 19
    invoke-direct {v1}, Lׅ/b02;-><init>()V

    .line 20
    .line 21
    .line 22
    const/16 v2, 0x20df

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2, p0}, Lׅ/a90;->B(Lׅ/b02;ILׅ/v80;)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Lׅ/ed2;

    .line 28
    .line 29
    invoke-direct {v2, p1, v1}, Lׅ/ed2;-><init>(Lׅ/xl0;Lׅ/b02;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, v0, Lׅ/a90;->y:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 33
    .line 34
    new-instance v3, Lׅ/wc2;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-direct {v3, v2, p1, p0}, Lׅ/wc2;-><init>(Lׅ/vc2;ILׅ/v80;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 44
    .line 45
    const/16 v0, 0xd

    .line 46
    .line 47
    invoke-virtual {p1, v0, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 52
    .line 53
    .line 54
    iget-object p1, v1, Lׅ/b02;->В:Lׅ/ew0;

    .line 55
    .line 56
    return-object p1
.end method

.method public final у(Ljava/lang/String;)Lׅ/ew0;
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/hi2;->d:Ljava/util/HashMap;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lׅ/oj;

    .line 15
    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-static {}, Lׅ/bu1;->А()Lׅ/bu1;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v2, Lׅ/dh2;

    .line 22
    .line 23
    invoke-direct {v2, p0, v1, p1}, Lׅ/dh2;-><init>(Lׅ/hi2;Lׅ/oj;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iput-object v2, v0, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 27
    .line 28
    const/16 p1, 0x20de

    .line 29
    .line 30
    iput p1, v0, Lׅ/bu1;->B:I

    .line 31
    .line 32
    invoke-virtual {v0}, Lׅ/bu1;->B()Lׅ/bu1;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const/4 v0, 0x1

    .line 37
    invoke-virtual {p0, v0, p1}, Lׅ/v80;->А(ILׅ/bu1;)Lׅ/ew0;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    throw p1

    .line 45
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    const-string v0, "Channel namespace cannot be null or empty"

    .line 48
    .line 49
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p1
.end method
