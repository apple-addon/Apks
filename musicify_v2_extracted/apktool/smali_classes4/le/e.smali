.class public final Lle/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;


# static fields
.field public static final M:Lcom/google/android/gms/common/api/Status;

.field public static final Q:Lcom/google/android/gms/common/api/Status;

.field public static final T:Ljava/lang/Object;

.field public static U:Lle/e;


# instance fields
.field public final H:LGe/f;

.field public volatile L:Z

.field public a:J

.field public b:Z

.field public c:Lne/p;

.field public d:Lpe/c;

.field public final e:Landroid/content/Context;

.field public final f:Lje/e;

.field public final g:Lne/A;

.field public final h:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final j:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final k:Ljava/util/concurrent/ConcurrentHashMap;

.field public l:Lle/s;

.field public final x:LF/b;

.field public final y:LF/b;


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
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lle/e;->M:Lcom/google/android/gms/common/api/Status;

    .line 11
    .line 12
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 13
    .line 14
    const-string v2, "The user must be signed in to make this API call."

    .line 15
    .line 16
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lle/e;->Q:Lcom/google/android/gms/common/api/Status;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/Object;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lle/e;->T:Ljava/lang/Object;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lje/e;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x2710

    .line 5
    .line 6
    iput-wide v0, p0, Lle/e;->a:J

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lle/e;->b:Z

    .line 10
    .line 11
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lle/e;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 18
    .line 19
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lle/e;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 25
    .line 26
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 27
    .line 28
    const/4 v3, 0x5

    .line 29
    const/high16 v4, 0x3f400000    # 0.75f

    .line 30
    .line 31
    invoke-direct {v1, v3, v4, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lle/e;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    iput-object v1, p0, Lle/e;->l:Lle/s;

    .line 38
    .line 39
    new-instance v3, LF/b;

    .line 40
    .line 41
    invoke-direct {v3, v1}, LF/b;-><init>(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iput-object v3, p0, Lle/e;->x:LF/b;

    .line 45
    .line 46
    new-instance v3, LF/b;

    .line 47
    .line 48
    invoke-direct {v3, v1}, LF/b;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object v3, p0, Lle/e;->y:LF/b;

    .line 52
    .line 53
    iput-boolean v2, p0, Lle/e;->L:Z

    .line 54
    .line 55
    iput-object p1, p0, Lle/e;->e:Landroid/content/Context;

    .line 56
    .line 57
    new-instance v1, LGe/f;

    .line 58
    .line 59
    invoke-direct {v1, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, Lle/e;->H:LGe/f;

    .line 66
    .line 67
    iput-object p3, p0, Lle/e;->f:Lje/e;

    .line 68
    .line 69
    new-instance p2, Lne/A;

    .line 70
    .line 71
    invoke-direct {p2, p3}, Lne/A;-><init>(Lje/e;)V

    .line 72
    .line 73
    .line 74
    iput-object p2, p0, Lle/e;->g:Lne/A;

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    sget-object p2, Lse/b;->d:Ljava/lang/Boolean;

    .line 81
    .line 82
    if-nez p2, :cond_0

    .line 83
    .line 84
    const-string p2, "android.hardware.type.automotive"

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    sput-object p1, Lse/b;->d:Ljava/lang/Boolean;

    .line 95
    .line 96
    :cond_0
    sget-object p1, Lse/b;->d:Ljava/lang/Boolean;

    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_1

    .line 103
    .line 104
    iput-boolean v0, p0, Lle/e;->L:Z

    .line 105
    .line 106
    :cond_1
    const/4 p0, 0x6

    .line 107
    invoke-virtual {v1, p0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {v1, p0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public static c(Lle/a;Lje/b;)Lcom/google/android/gms/common/api/Status;
    .locals 5

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    iget-object p0, p0, Lle/a;->b:Lke/a;

    .line 4
    .line 5
    iget-object p0, p0, Lke/a;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    new-instance v4, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    add-int/lit8 v2, v2, 0x3f

    .line 26
    .line 27
    add-int/2addr v2, v3

    .line 28
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 29
    .line 30
    .line 31
    const-string v2, "API: "

    .line 32
    .line 33
    const-string v3, " is not available on this device. Connection failed with: "

    .line 34
    .line 35
    invoke-static {v4, v2, p0, v3, v1}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    iget-object v1, p1, Lje/b;->c:Landroid/app/PendingIntent;

    .line 40
    .line 41
    const/16 v2, 0x11

    .line 42
    .line 43
    invoke-direct {v0, v2, p0, v1, p1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method

.method public static d(Landroid/content/Context;)Lle/e;
    .locals 5

    .line 1
    sget-object v0, Lle/e;->T:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lle/e;->U:Lle/e;

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    sget-object v1, Lne/h;->a:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    :try_start_1
    sget-object v2, Lne/h;->c:Landroid/os/HandlerThread;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    monitor-exit v1

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    new-instance v2, Landroid/os/HandlerThread;

    .line 20
    .line 21
    const-string v3, "GoogleApiHandler"

    .line 22
    .line 23
    const/16 v4, 0x9

    .line 24
    .line 25
    invoke-direct {v2, v3, v4}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    sput-object v2, Lne/h;->c:Landroid/os/HandlerThread;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 31
    .line 32
    .line 33
    sget-object v2, Lne/h;->c:Landroid/os/HandlerThread;

    .line 34
    .line 35
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :goto_0
    :try_start_2
    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, Lle/e;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    sget-object v3, Lje/e;->d:Lje/e;

    .line 47
    .line 48
    invoke-direct {v2, p0, v1, v3}, Lle/e;-><init>(Landroid/content/Context;Landroid/os/Looper;Lje/e;)V

    .line 49
    .line 50
    .line 51
    sput-object v2, Lle/e;->U:Lle/e;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catchall_1
    move-exception p0

    .line 55
    goto :goto_3

    .line 56
    :goto_1
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 57
    :try_start_4
    throw p0

    .line 58
    :cond_1
    :goto_2
    sget-object p0, Lle/e;->U:Lle/e;

    .line 59
    .line 60
    monitor-exit v0

    .line 61
    return-object p0

    .line 62
    :goto_3
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 63
    throw p0
.end method


# virtual methods
.method public final a(Lke/f;)Lle/y;
    .locals 3

    .line 1
    iget-object v0, p0, Lle/e;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    iget-object v1, p1, Lke/f;->f:Lle/a;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    check-cast v2, Lle/y;

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    new-instance v2, Lle/y;

    .line 14
    .line 15
    invoke-direct {v2, p0, p1}, Lle/y;-><init>(Lle/e;Lke/f;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p1, v2, Lle/y;->g:Lke/a$f;

    .line 22
    .line 23
    invoke-interface {p1}, Lke/a$f;->g()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p0, p0, Lle/e;->y:LF/b;

    .line 30
    .line 31
    invoke-virtual {p0, v1}, LF/b;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {v2}, Lle/y;->p()V

    .line 35
    .line 36
    .line 37
    return-object v2
.end method

.method public final b(LVe/l;ILke/f;)V
    .locals 8

    .line 1
    if-eqz p2, :cond_6

    .line 2
    .line 3
    iget-object v3, p3, Lke/f;->f:Lle/a;

    .line 4
    .line 5
    invoke-virtual {p0}, Lle/e;->f()Z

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
    invoke-static {}, Lne/n;->a()Lne/n;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    iget-object p3, p3, Lne/n;->a:Lne/o;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    if-eqz p3, :cond_3

    .line 20
    .line 21
    iget-boolean v1, p3, Lne/o;->b:Z

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    iget-object v1, p0, Lle/e;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 26
    .line 27
    invoke-virtual {v1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lle/y;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object v2, v1, Lle/y;->g:Lke/a$f;

    .line 36
    .line 37
    instance-of v4, v2, Lne/b;

    .line 38
    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    check-cast v2, Lne/b;

    .line 42
    .line 43
    iget-object v4, v2, Lne/b;->Z:Lne/Y;

    .line 44
    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    invoke-virtual {v2}, Lne/b;->b()Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-nez v4, :cond_1

    .line 52
    .line 53
    invoke-static {v1, v2, p2}, Lle/F;->a(Lle/y;Lne/b;I)Lne/e;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    if-eqz p3, :cond_2

    .line 58
    .line 59
    iget v2, v1, Lle/y;->q:I

    .line 60
    .line 61
    add-int/2addr v2, v0

    .line 62
    iput v2, v1, Lle/y;->q:I

    .line 63
    .line 64
    iget-boolean v0, p3, Lne/e;->c:Z

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    iget-boolean v0, p3, Lne/o;->c:Z

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    :goto_0
    const/4 p2, 0x0

    .line 71
    move-object v1, p0

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    :goto_1
    new-instance p3, Lle/F;

    .line 74
    .line 75
    const-wide/16 v1, 0x0

    .line 76
    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 80
    .line 81
    .line 82
    move-result-wide v4

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    move-wide v4, v1

    .line 85
    :goto_2
    if-eqz v0, :cond_5

    .line 86
    .line 87
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 88
    .line 89
    .line 90
    move-result-wide v1

    .line 91
    :cond_5
    move-object v0, p3

    .line 92
    move-wide v6, v1

    .line 93
    move-object v1, p0

    .line 94
    move v2, p2

    .line 95
    invoke-direct/range {v0 .. v7}, Lle/F;-><init>(Lle/e;ILle/a;JJ)V

    .line 96
    .line 97
    .line 98
    move-object p2, v0

    .line 99
    :goto_3
    if-eqz p2, :cond_6

    .line 100
    .line 101
    iget-object p0, p1, LVe/l;->a:LVe/F;

    .line 102
    .line 103
    iget-object p1, v1, Lle/e;->H:LGe/f;

    .line 104
    .line 105
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    new-instance p3, Lle/C;

    .line 109
    .line 110
    invoke-direct {p3, p1}, Lle/C;-><init>(LGe/f;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, p3, p2}, LVe/F;->c(Ljava/util/concurrent/Executor;LVe/e;)V

    .line 114
    .line 115
    .line 116
    :cond_6
    return-void
.end method

.method public final e(Lle/s;)V
    .locals 2

    .line 1
    sget-object v0, Lle/e;->T:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lle/e;->l:Lle/s;

    .line 5
    .line 6
    if-eq v1, p1, :cond_0

    .line 7
    .line 8
    iput-object p1, p0, Lle/e;->l:Lle/s;

    .line 9
    .line 10
    iget-object v1, p0, Lle/e;->x:LF/b;

    .line 11
    .line 12
    invoke-virtual {v1}, LF/b;->clear()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    iget-object p0, p0, Lle/e;->x:LF/b;

    .line 19
    .line 20
    iget-object p1, p1, Lle/s;->f:LF/b;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, LF/b;->addAll(Ljava/util/Collection;)Z

    .line 23
    .line 24
    .line 25
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw p0
.end method

.method public final f()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lle/e;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Lne/n;->a()Lne/n;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, Lne/n;->a:Lne/o;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-boolean v0, v0, Lne/o;->b:Z

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    :cond_1
    iget-object p0, p0, Lle/e;->g:Lne/A;

    .line 19
    .line 20
    iget-object p0, p0, Lne/A;->a:Landroid/util/SparseIntArray;

    .line 21
    .line 22
    monitor-enter p0

    .line 23
    const/4 v0, -0x1

    .line 24
    const v1, 0xc1fa340

    .line 25
    .line 26
    .line 27
    :try_start_0
    invoke-virtual {p0, v1, v0}, Landroid/util/SparseIntArray;->get(II)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    monitor-exit p0

    .line 32
    if-eq v1, v0, :cond_3

    .line 33
    .line 34
    if-nez v1, :cond_2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 38
    return p0

    .line 39
    :cond_3
    :goto_1
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw v0
.end method

.method public final g(Lje/b;I)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lle/e;->f:Lje/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lle/e;->e:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {p0}, Lue/a;->i(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    iget v1, p1, Lje/b;->b:I

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    iget-object p1, p1, Lje/b;->c:Landroid/app/PendingIntent;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    move v4, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move v4, v2

    .line 28
    :goto_0
    if-eqz v4, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    const/4 p1, 0x0

    .line 32
    invoke-virtual {v0, v1, p0, p1}, Lje/f;->a(ILandroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-nez v4, :cond_3

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_3
    const/high16 p1, 0xc000000

    .line 40
    .line 41
    invoke-static {p0, v2, v4, p1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    :goto_1
    if-eqz p1, :cond_4

    .line 46
    .line 47
    sget v4, Lcom/google/android/gms/common/api/GoogleApiActivity;->b:I

    .line 48
    .line 49
    new-instance v4, Landroid/content/Intent;

    .line 50
    .line 51
    const-class v5, Lcom/google/android/gms/common/api/GoogleApiActivity;

    .line 52
    .line 53
    invoke-direct {v4, p0, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 54
    .line 55
    .line 56
    const-string v5, "pending_intent"

    .line 57
    .line 58
    invoke-virtual {v4, v5, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    const-string p1, "failing_client_id"

    .line 62
    .line 63
    invoke-virtual {v4, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 64
    .line 65
    .line 66
    const-string p1, "notify_manager"

    .line 67
    .line 68
    invoke-virtual {v4, p1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    sget p1, LGe/e;->a:I

    .line 72
    .line 73
    const/high16 p2, 0x8000000

    .line 74
    .line 75
    or-int/2addr p1, p2

    .line 76
    invoke-static {p0, v2, v4, p1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v0, p0, v1, p1}, Lje/e;->f(Landroid/content/Context;ILandroid/app/PendingIntent;)V

    .line 81
    .line 82
    .line 83
    return v3

    .line 84
    :cond_4
    :goto_2
    return v2
.end method

.method public final h(Lje/b;I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, Lle/e;->g(Lje/b;I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lle/e;->H:LGe/f;

    .line 8
    .line 9
    const/4 v0, 0x5

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, v0, p2, v1, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v1, Landroid/os/Message;->what:I

    .line 6
    .line 7
    iget-object v3, v0, Lle/e;->H:LGe/f;

    .line 8
    .line 9
    iget-object v4, v0, Lle/e;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    const-wide/32 v5, 0x493e0

    .line 12
    .line 13
    .line 14
    const/16 v7, 0x11

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    const/4 v9, 0x1

    .line 18
    const/4 v10, 0x0

    .line 19
    packed-switch v2, :pswitch_data_0

    .line 20
    .line 21
    .line 22
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    add-int/lit8 v0, v0, 0x14

    .line 33
    .line 34
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 35
    .line 36
    .line 37
    return v8

    .line 38
    :pswitch_0
    iput-boolean v8, v0, Lle/e;->b:Z

    .line 39
    .line 40
    return v9

    .line 41
    :pswitch_1
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, Lle/G;

    .line 44
    .line 45
    iget-wide v4, v1, Lle/G;->c:J

    .line 46
    .line 47
    const-wide/16 v11, 0x0

    .line 48
    .line 49
    cmp-long v2, v4, v11

    .line 50
    .line 51
    iget-object v6, v1, Lle/G;->a:Lne/k;

    .line 52
    .line 53
    iget v8, v1, Lle/G;->b:I

    .line 54
    .line 55
    if-nez v2, :cond_1

    .line 56
    .line 57
    new-instance v1, Lne/p;

    .line 58
    .line 59
    filled-new-array {v6}, [Lne/k;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-direct {v1, v8, v2}, Lne/p;-><init>(ILjava/util/List;)V

    .line 68
    .line 69
    .line 70
    iget-object v2, v0, Lle/e;->d:Lpe/c;

    .line 71
    .line 72
    if-nez v2, :cond_0

    .line 73
    .line 74
    sget-object v7, Lne/q;->b:Lne/q;

    .line 75
    .line 76
    new-instance v3, Lpe/c;

    .line 77
    .line 78
    sget-object v8, Lke/f$a;->c:Lke/f$a;

    .line 79
    .line 80
    sget-object v6, Lpe/c;->l:Lke/a;

    .line 81
    .line 82
    iget-object v4, v0, Lle/e;->e:Landroid/content/Context;

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    invoke-direct/range {v3 .. v8}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 86
    .line 87
    .line 88
    iput-object v3, v0, Lle/e;->d:Lpe/c;

    .line 89
    .line 90
    :cond_0
    iget-object v0, v0, Lle/e;->d:Lpe/c;

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Lpe/c;->e(Lne/p;)LVe/F;

    .line 93
    .line 94
    .line 95
    return v9

    .line 96
    :cond_1
    iget-object v2, v0, Lle/e;->c:Lne/p;

    .line 97
    .line 98
    if-eqz v2, :cond_8

    .line 99
    .line 100
    iget-object v11, v2, Lne/p;->b:Ljava/util/List;

    .line 101
    .line 102
    iget v2, v2, Lne/p;->a:I

    .line 103
    .line 104
    if-ne v2, v8, :cond_4

    .line 105
    .line 106
    if-eqz v11, :cond_2

    .line 107
    .line 108
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    iget v1, v1, Lle/G;->d:I

    .line 113
    .line 114
    if-lt v2, v1, :cond_2

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_2
    iget-object v1, v0, Lle/e;->c:Lne/p;

    .line 118
    .line 119
    iget-object v2, v1, Lne/p;->b:Ljava/util/List;

    .line 120
    .line 121
    if-nez v2, :cond_3

    .line 122
    .line 123
    new-instance v2, Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 126
    .line 127
    .line 128
    iput-object v2, v1, Lne/p;->b:Ljava/util/List;

    .line 129
    .line 130
    :cond_3
    iget-object v1, v1, Lne/p;->b:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {v1, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_4
    :goto_0
    invoke-virtual {v3, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 137
    .line 138
    .line 139
    iget-object v1, v0, Lle/e;->c:Lne/p;

    .line 140
    .line 141
    if-eqz v1, :cond_8

    .line 142
    .line 143
    iget v2, v1, Lne/p;->a:I

    .line 144
    .line 145
    if-gtz v2, :cond_5

    .line 146
    .line 147
    invoke-virtual {v0}, Lle/e;->f()Z

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    if-eqz v2, :cond_7

    .line 152
    .line 153
    :cond_5
    iget-object v2, v0, Lle/e;->d:Lpe/c;

    .line 154
    .line 155
    if-nez v2, :cond_6

    .line 156
    .line 157
    sget-object v15, Lne/q;->b:Lne/q;

    .line 158
    .line 159
    new-instance v11, Lpe/c;

    .line 160
    .line 161
    sget-object v16, Lke/f$a;->c:Lke/f$a;

    .line 162
    .line 163
    sget-object v14, Lpe/c;->l:Lke/a;

    .line 164
    .line 165
    iget-object v12, v0, Lle/e;->e:Landroid/content/Context;

    .line 166
    .line 167
    const/4 v13, 0x0

    .line 168
    invoke-direct/range {v11 .. v16}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 169
    .line 170
    .line 171
    iput-object v11, v0, Lle/e;->d:Lpe/c;

    .line 172
    .line 173
    :cond_6
    iget-object v2, v0, Lle/e;->d:Lpe/c;

    .line 174
    .line 175
    invoke-virtual {v2, v1}, Lpe/c;->e(Lne/p;)LVe/F;

    .line 176
    .line 177
    .line 178
    :cond_7
    iput-object v10, v0, Lle/e;->c:Lne/p;

    .line 179
    .line 180
    :cond_8
    :goto_1
    iget-object v1, v0, Lle/e;->c:Lne/p;

    .line 181
    .line 182
    if-nez v1, :cond_20

    .line 183
    .line 184
    new-instance v1, Ljava/util/ArrayList;

    .line 185
    .line 186
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    new-instance v2, Lne/p;

    .line 193
    .line 194
    invoke-direct {v2, v8, v1}, Lne/p;-><init>(ILjava/util/List;)V

    .line 195
    .line 196
    .line 197
    iput-object v2, v0, Lle/e;->c:Lne/p;

    .line 198
    .line 199
    invoke-virtual {v3, v7}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-virtual {v3, v0, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 204
    .line 205
    .line 206
    return v9

    .line 207
    :pswitch_2
    iget-object v1, v0, Lle/e;->c:Lne/p;

    .line 208
    .line 209
    if-eqz v1, :cond_20

    .line 210
    .line 211
    iget v2, v1, Lne/p;->a:I

    .line 212
    .line 213
    if-gtz v2, :cond_9

    .line 214
    .line 215
    invoke-virtual {v0}, Lle/e;->f()Z

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    if-eqz v2, :cond_b

    .line 220
    .line 221
    :cond_9
    iget-object v2, v0, Lle/e;->d:Lpe/c;

    .line 222
    .line 223
    if-nez v2, :cond_a

    .line 224
    .line 225
    sget-object v7, Lne/q;->b:Lne/q;

    .line 226
    .line 227
    new-instance v3, Lpe/c;

    .line 228
    .line 229
    sget-object v8, Lke/f$a;->c:Lke/f$a;

    .line 230
    .line 231
    sget-object v6, Lpe/c;->l:Lke/a;

    .line 232
    .line 233
    iget-object v4, v0, Lle/e;->e:Landroid/content/Context;

    .line 234
    .line 235
    const/4 v5, 0x0

    .line 236
    invoke-direct/range {v3 .. v8}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 237
    .line 238
    .line 239
    iput-object v3, v0, Lle/e;->d:Lpe/c;

    .line 240
    .line 241
    :cond_a
    iget-object v2, v0, Lle/e;->d:Lpe/c;

    .line 242
    .line 243
    invoke-virtual {v2, v1}, Lpe/c;->e(Lne/p;)LVe/F;

    .line 244
    .line 245
    .line 246
    :cond_b
    iput-object v10, v0, Lle/e;->c:Lne/p;

    .line 247
    .line 248
    return v9

    .line 249
    :pswitch_3
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v0, Lle/z;

    .line 252
    .line 253
    iget-object v1, v0, Lle/z;->a:Lle/a;

    .line 254
    .line 255
    invoke-virtual {v4, v1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    if-eqz v1, :cond_20

    .line 260
    .line 261
    iget-object v1, v0, Lle/z;->a:Lle/a;

    .line 262
    .line 263
    invoke-virtual {v4, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    check-cast v1, Lle/y;

    .line 268
    .line 269
    iget-object v2, v1, Lle/y;->o:Ljava/util/ArrayList;

    .line 270
    .line 271
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    if-eqz v2, :cond_20

    .line 276
    .line 277
    iget-object v2, v1, Lle/y;->r:Lle/e;

    .line 278
    .line 279
    iget-object v3, v2, Lle/e;->H:LGe/f;

    .line 280
    .line 281
    const/16 v4, 0xf

    .line 282
    .line 283
    invoke-virtual {v3, v4, v0}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    iget-object v2, v2, Lle/e;->H:LGe/f;

    .line 287
    .line 288
    const/16 v3, 0x10

    .line 289
    .line 290
    invoke-virtual {v2, v3, v0}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    iget-object v2, v1, Lle/y;->f:Ljava/util/LinkedList;

    .line 294
    .line 295
    new-instance v3, Ljava/util/ArrayList;

    .line 296
    .line 297
    invoke-virtual {v2}, Ljava/util/LinkedList;->size()I

    .line 298
    .line 299
    .line 300
    move-result v4

    .line 301
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 302
    .line 303
    .line 304
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 305
    .line 306
    .line 307
    move-result-object v4

    .line 308
    :cond_c
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 309
    .line 310
    .line 311
    move-result v5

    .line 312
    iget-object v6, v0, Lle/z;->b:Lje/d;

    .line 313
    .line 314
    if-eqz v5, :cond_e

    .line 315
    .line 316
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v5

    .line 320
    check-cast v5, Lle/Y;

    .line 321
    .line 322
    instance-of v7, v5, Lle/H;

    .line 323
    .line 324
    if-eqz v7, :cond_c

    .line 325
    .line 326
    move-object v7, v5

    .line 327
    check-cast v7, Lle/H;

    .line 328
    .line 329
    invoke-virtual {v7, v1}, Lle/H;->f(Lle/y;)[Lje/d;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    if-eqz v7, :cond_c

    .line 334
    .line 335
    array-length v10, v7

    .line 336
    move v11, v8

    .line 337
    :goto_3
    if-ge v11, v10, :cond_c

    .line 338
    .line 339
    aget-object v12, v7, v11

    .line 340
    .line 341
    invoke-static {v12, v6}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v12

    .line 345
    if-eqz v12, :cond_d

    .line 346
    .line 347
    if-ltz v11, :cond_c

    .line 348
    .line 349
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    goto :goto_2

    .line 353
    :cond_d
    add-int/2addr v11, v9

    .line 354
    goto :goto_3

    .line 355
    :cond_e
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    :goto_4
    if-ge v8, v0, :cond_20

    .line 360
    .line 361
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    check-cast v1, Lle/Y;

    .line 366
    .line 367
    invoke-virtual {v2, v1}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    new-instance v4, Lke/m;

    .line 371
    .line 372
    invoke-direct {v4, v6}, Lke/m;-><init>(Lje/d;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v1, v4}, Lle/Y;->b(Ljava/lang/RuntimeException;)V

    .line 376
    .line 377
    .line 378
    add-int/2addr v8, v9

    .line 379
    goto :goto_4

    .line 380
    :pswitch_4
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 381
    .line 382
    check-cast v0, Lle/z;

    .line 383
    .line 384
    iget-object v1, v0, Lle/z;->a:Lle/a;

    .line 385
    .line 386
    invoke-virtual {v4, v1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v1

    .line 390
    if-eqz v1, :cond_20

    .line 391
    .line 392
    iget-object v1, v0, Lle/z;->a:Lle/a;

    .line 393
    .line 394
    invoke-virtual {v4, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v1

    .line 398
    check-cast v1, Lle/y;

    .line 399
    .line 400
    iget-object v2, v1, Lle/y;->o:Ljava/util/ArrayList;

    .line 401
    .line 402
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v0

    .line 406
    if-nez v0, :cond_f

    .line 407
    .line 408
    goto/16 :goto_d

    .line 409
    .line 410
    :cond_f
    iget-boolean v0, v1, Lle/y;->n:Z

    .line 411
    .line 412
    if-nez v0, :cond_20

    .line 413
    .line 414
    iget-object v0, v1, Lle/y;->g:Lke/a$f;

    .line 415
    .line 416
    invoke-interface {v0}, Lke/a$f;->k()Z

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    if-nez v0, :cond_10

    .line 421
    .line 422
    invoke-virtual {v1}, Lle/y;->p()V

    .line 423
    .line 424
    .line 425
    return v9

    .line 426
    :cond_10
    invoke-virtual {v1}, Lle/y;->d()V

    .line 427
    .line 428
    .line 429
    return v9

    .line 430
    :pswitch_5
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 431
    .line 432
    check-cast v0, Lle/t;

    .line 433
    .line 434
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 435
    .line 436
    .line 437
    invoke-virtual {v4, v10}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result v0

    .line 441
    if-nez v0, :cond_11

    .line 442
    .line 443
    throw v10

    .line 444
    :cond_11
    invoke-virtual {v4, v10}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    check-cast v0, Lle/y;

    .line 449
    .line 450
    invoke-virtual {v0, v8}, Lle/y;->i(Z)Z

    .line 451
    .line 452
    .line 453
    throw v10

    .line 454
    :pswitch_6
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 455
    .line 456
    invoke-virtual {v4, v0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    if-eqz v0, :cond_20

    .line 461
    .line 462
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 463
    .line 464
    invoke-virtual {v4, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    check-cast v0, Lle/y;

    .line 469
    .line 470
    invoke-virtual {v0, v9}, Lle/y;->i(Z)Z

    .line 471
    .line 472
    .line 473
    return v9

    .line 474
    :pswitch_7
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 475
    .line 476
    invoke-virtual {v4, v0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v0

    .line 480
    if-eqz v0, :cond_20

    .line 481
    .line 482
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 483
    .line 484
    invoke-virtual {v4, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    check-cast v0, Lle/y;

    .line 489
    .line 490
    iget-object v1, v0, Lle/y;->r:Lle/e;

    .line 491
    .line 492
    iget-object v2, v1, Lle/e;->H:LGe/f;

    .line 493
    .line 494
    invoke-static {v2}, Lne/m;->c(Landroid/os/Handler;)V

    .line 495
    .line 496
    .line 497
    iget-boolean v2, v0, Lle/y;->n:Z

    .line 498
    .line 499
    if-eqz v2, :cond_20

    .line 500
    .line 501
    if-eqz v2, :cond_12

    .line 502
    .line 503
    iget-object v2, v0, Lle/y;->r:Lle/e;

    .line 504
    .line 505
    iget-object v3, v2, Lle/e;->H:LGe/f;

    .line 506
    .line 507
    iget-object v4, v0, Lle/y;->h:Lle/a;

    .line 508
    .line 509
    const/16 v5, 0xb

    .line 510
    .line 511
    invoke-virtual {v3, v5, v4}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 512
    .line 513
    .line 514
    iget-object v2, v2, Lle/e;->H:LGe/f;

    .line 515
    .line 516
    const/16 v3, 0x9

    .line 517
    .line 518
    invoke-virtual {v2, v3, v4}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 519
    .line 520
    .line 521
    iput-boolean v8, v0, Lle/y;->n:Z

    .line 522
    .line 523
    :cond_12
    sget v2, Lje/f;->a:I

    .line 524
    .line 525
    iget-object v3, v1, Lle/e;->f:Lje/e;

    .line 526
    .line 527
    iget-object v1, v1, Lle/e;->e:Landroid/content/Context;

    .line 528
    .line 529
    invoke-virtual {v3, v1, v2}, Lje/f;->b(Landroid/content/Context;I)I

    .line 530
    .line 531
    .line 532
    move-result v1

    .line 533
    const/16 v2, 0x12

    .line 534
    .line 535
    if-ne v1, v2, :cond_13

    .line 536
    .line 537
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 538
    .line 539
    const/16 v2, 0x15

    .line 540
    .line 541
    const-string v3, "Connection timed out waiting for Google Play services update to complete."

    .line 542
    .line 543
    invoke-direct {v1, v2, v3, v10, v10}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 544
    .line 545
    .line 546
    goto :goto_5

    .line 547
    :cond_13
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 548
    .line 549
    const/16 v2, 0x16

    .line 550
    .line 551
    const-string v3, "API failed to connect while resuming due to an unknown error."

    .line 552
    .line 553
    invoke-direct {v1, v2, v3, v10, v10}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 554
    .line 555
    .line 556
    :goto_5
    invoke-virtual {v0, v1}, Lle/y;->g(Lcom/google/android/gms/common/api/Status;)V

    .line 557
    .line 558
    .line 559
    iget-object v0, v0, Lle/y;->g:Lke/a$f;

    .line 560
    .line 561
    const-string v1, "Timing out connection while resuming."

    .line 562
    .line 563
    invoke-interface {v0, v1}, Lke/a$f;->a(Ljava/lang/String;)V

    .line 564
    .line 565
    .line 566
    return v9

    .line 567
    :pswitch_8
    iget-object v0, v0, Lle/e;->y:LF/b;

    .line 568
    .line 569
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 570
    .line 571
    .line 572
    new-instance v1, LF/b$a;

    .line 573
    .line 574
    invoke-direct {v1, v0}, LF/b$a;-><init>(LF/b;)V

    .line 575
    .line 576
    .line 577
    :cond_14
    :goto_6
    invoke-virtual {v1}, LF/e;->hasNext()Z

    .line 578
    .line 579
    .line 580
    move-result v2

    .line 581
    if-eqz v2, :cond_15

    .line 582
    .line 583
    invoke-virtual {v1}, LF/e;->next()Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    move-result-object v2

    .line 587
    check-cast v2, Lle/a;

    .line 588
    .line 589
    invoke-virtual {v4, v2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v2

    .line 593
    check-cast v2, Lle/y;

    .line 594
    .line 595
    if-eqz v2, :cond_14

    .line 596
    .line 597
    invoke-virtual {v2}, Lle/y;->o()V

    .line 598
    .line 599
    .line 600
    goto :goto_6

    .line 601
    :cond_15
    invoke-virtual {v0}, LF/b;->clear()V

    .line 602
    .line 603
    .line 604
    return v9

    .line 605
    :pswitch_9
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 606
    .line 607
    invoke-virtual {v4, v0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 608
    .line 609
    .line 610
    move-result v0

    .line 611
    if-eqz v0, :cond_20

    .line 612
    .line 613
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 614
    .line 615
    invoke-virtual {v4, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    check-cast v0, Lle/y;

    .line 620
    .line 621
    iget-object v1, v0, Lle/y;->r:Lle/e;

    .line 622
    .line 623
    iget-object v1, v1, Lle/e;->H:LGe/f;

    .line 624
    .line 625
    invoke-static {v1}, Lne/m;->c(Landroid/os/Handler;)V

    .line 626
    .line 627
    .line 628
    iget-boolean v1, v0, Lle/y;->n:Z

    .line 629
    .line 630
    if-eqz v1, :cond_20

    .line 631
    .line 632
    invoke-virtual {v0}, Lle/y;->p()V

    .line 633
    .line 634
    .line 635
    return v9

    .line 636
    :pswitch_a
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 637
    .line 638
    check-cast v1, Lke/f;

    .line 639
    .line 640
    invoke-virtual {v0, v1}, Lle/e;->a(Lke/f;)Lle/y;

    .line 641
    .line 642
    .line 643
    return v9

    .line 644
    :pswitch_b
    iget-object v1, v0, Lle/e;->e:Landroid/content/Context;

    .line 645
    .line 646
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 647
    .line 648
    .line 649
    move-result-object v2

    .line 650
    instance-of v2, v2, Landroid/app/Application;

    .line 651
    .line 652
    if-eqz v2, :cond_20

    .line 653
    .line 654
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 655
    .line 656
    .line 657
    move-result-object v1

    .line 658
    check-cast v1, Landroid/app/Application;

    .line 659
    .line 660
    invoke-static {v1}, Lle/b;->a(Landroid/app/Application;)V

    .line 661
    .line 662
    .line 663
    sget-object v1, Lle/b;->e:Lle/b;

    .line 664
    .line 665
    new-instance v2, Lle/v;

    .line 666
    .line 667
    invoke-direct {v2, v0}, Lle/v;-><init>(Lle/e;)V

    .line 668
    .line 669
    .line 670
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 671
    .line 672
    .line 673
    monitor-enter v1

    .line 674
    :try_start_0
    iget-object v3, v1, Lle/b;->c:Ljava/util/ArrayList;

    .line 675
    .line 676
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 677
    .line 678
    .line 679
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 680
    iget-object v2, v1, Lle/b;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 681
    .line 682
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 683
    .line 684
    .line 685
    move-result v3

    .line 686
    iget-object v1, v1, Lle/b;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 687
    .line 688
    if-nez v3, :cond_18

    .line 689
    .line 690
    sget-object v3, Lse/f;->b:Ljava/lang/Boolean;

    .line 691
    .line 692
    if-nez v3, :cond_16

    .line 693
    .line 694
    invoke-static {}, Landroid/os/Process;->isIsolated()Z

    .line 695
    .line 696
    .line 697
    move-result v3

    .line 698
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 699
    .line 700
    .line 701
    move-result-object v3

    .line 702
    sput-object v3, Lse/f;->b:Ljava/lang/Boolean;

    .line 703
    .line 704
    :cond_16
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 705
    .line 706
    .line 707
    move-result v3

    .line 708
    if-nez v3, :cond_17

    .line 709
    .line 710
    new-instance v3, Landroid/app/ActivityManager$RunningAppProcessInfo;

    .line 711
    .line 712
    invoke-direct {v3}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    .line 713
    .line 714
    .line 715
    invoke-static {v3}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    .line 716
    .line 717
    .line 718
    invoke-virtual {v2, v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 719
    .line 720
    .line 721
    move-result v2

    .line 722
    if-nez v2, :cond_18

    .line 723
    .line 724
    iget v2, v3, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    .line 725
    .line 726
    const/16 v3, 0x64

    .line 727
    .line 728
    if-le v2, v3, :cond_18

    .line 729
    .line 730
    invoke-virtual {v1, v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 731
    .line 732
    .line 733
    goto :goto_7

    .line 734
    :cond_17
    move v1, v9

    .line 735
    goto :goto_8

    .line 736
    :cond_18
    :goto_7
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 737
    .line 738
    .line 739
    move-result v1

    .line 740
    :goto_8
    if-nez v1, :cond_20

    .line 741
    .line 742
    iput-wide v5, v0, Lle/e;->a:J

    .line 743
    .line 744
    return v9

    .line 745
    :catchall_0
    move-exception v0

    .line 746
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 747
    throw v0

    .line 748
    :pswitch_c
    iget v2, v1, Landroid/os/Message;->arg1:I

    .line 749
    .line 750
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 751
    .line 752
    check-cast v1, Lje/b;

    .line 753
    .line 754
    invoke-virtual {v4}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 755
    .line 756
    .line 757
    move-result-object v3

    .line 758
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 759
    .line 760
    .line 761
    move-result-object v3

    .line 762
    :cond_19
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 763
    .line 764
    .line 765
    move-result v4

    .line 766
    if-eqz v4, :cond_1a

    .line 767
    .line 768
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 769
    .line 770
    .line 771
    move-result-object v4

    .line 772
    check-cast v4, Lle/y;

    .line 773
    .line 774
    iget v5, v4, Lle/y;->l:I

    .line 775
    .line 776
    if-ne v5, v2, :cond_19

    .line 777
    .line 778
    goto :goto_9

    .line 779
    :cond_1a
    move-object v4, v10

    .line 780
    :goto_9
    if-eqz v4, :cond_1c

    .line 781
    .line 782
    iget v2, v1, Lje/b;->b:I

    .line 783
    .line 784
    const/16 v3, 0xd

    .line 785
    .line 786
    if-ne v2, v3, :cond_1b

    .line 787
    .line 788
    new-instance v2, Lcom/google/android/gms/common/api/Status;

    .line 789
    .line 790
    iget-object v0, v0, Lle/e;->f:Lje/e;

    .line 791
    .line 792
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 793
    .line 794
    .line 795
    sget-object v0, Lje/i;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 796
    .line 797
    iget v0, v1, Lje/b;->b:I

    .line 798
    .line 799
    invoke-static {v0}, Lje/b;->b0(I)Ljava/lang/String;

    .line 800
    .line 801
    .line 802
    move-result-object v0

    .line 803
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 804
    .line 805
    .line 806
    move-result-object v3

    .line 807
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 808
    .line 809
    .line 810
    move-result v3

    .line 811
    iget-object v1, v1, Lje/b;->d:Ljava/lang/String;

    .line 812
    .line 813
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 814
    .line 815
    .line 816
    move-result-object v5

    .line 817
    add-int/lit8 v3, v3, 0x45

    .line 818
    .line 819
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 820
    .line 821
    .line 822
    move-result v5

    .line 823
    new-instance v6, Ljava/lang/StringBuilder;

    .line 824
    .line 825
    add-int/2addr v3, v5

    .line 826
    invoke-direct {v6, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 827
    .line 828
    .line 829
    const-string v3, "Error resolution was canceled by the user, original error message: "

    .line 830
    .line 831
    const-string v5, ": "

    .line 832
    .line 833
    invoke-static {v6, v3, v0, v5, v1}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    invoke-direct {v2, v7, v0, v10, v10}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v4, v2}, Lle/y;->g(Lcom/google/android/gms/common/api/Status;)V

    .line 841
    .line 842
    .line 843
    return v9

    .line 844
    :cond_1b
    iget-object v0, v4, Lle/y;->h:Lle/a;

    .line 845
    .line 846
    invoke-static {v0, v1}, Lle/e;->c(Lle/a;Lje/b;)Lcom/google/android/gms/common/api/Status;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    invoke-virtual {v4, v0}, Lle/y;->g(Lcom/google/android/gms/common/api/Status;)V

    .line 851
    .line 852
    .line 853
    return v9

    .line 854
    :cond_1c
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 855
    .line 856
    .line 857
    move-result-object v0

    .line 858
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 859
    .line 860
    .line 861
    move-result v0

    .line 862
    new-instance v1, Ljava/lang/StringBuilder;

    .line 863
    .line 864
    add-int/lit8 v0, v0, 0x41

    .line 865
    .line 866
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 867
    .line 868
    .line 869
    new-instance v0, Ljava/lang/Exception;

    .line 870
    .line 871
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 872
    .line 873
    .line 874
    return v9

    .line 875
    :pswitch_d
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 876
    .line 877
    check-cast v1, Lle/I;

    .line 878
    .line 879
    iget-object v2, v1, Lle/I;->c:Lke/f;

    .line 880
    .line 881
    iget-object v3, v2, Lke/f;->f:Lle/a;

    .line 882
    .line 883
    invoke-virtual {v4, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 884
    .line 885
    .line 886
    move-result-object v3

    .line 887
    check-cast v3, Lle/y;

    .line 888
    .line 889
    if-nez v3, :cond_1d

    .line 890
    .line 891
    invoke-virtual {v0, v2}, Lle/e;->a(Lke/f;)Lle/y;

    .line 892
    .line 893
    .line 894
    move-result-object v3

    .line 895
    :cond_1d
    iget-object v2, v3, Lle/y;->g:Lke/a$f;

    .line 896
    .line 897
    invoke-interface {v2}, Lke/a$f;->g()Z

    .line 898
    .line 899
    .line 900
    move-result v2

    .line 901
    iget-object v4, v1, Lle/I;->a:Lle/Y;

    .line 902
    .line 903
    if-eqz v2, :cond_1e

    .line 904
    .line 905
    iget-object v0, v0, Lle/e;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 906
    .line 907
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 908
    .line 909
    .line 910
    move-result v0

    .line 911
    iget v1, v1, Lle/I;->b:I

    .line 912
    .line 913
    if-eq v0, v1, :cond_1e

    .line 914
    .line 915
    sget-object v0, Lle/e;->M:Lcom/google/android/gms/common/api/Status;

    .line 916
    .line 917
    invoke-virtual {v4, v0}, Lle/Y;->a(Lcom/google/android/gms/common/api/Status;)V

    .line 918
    .line 919
    .line 920
    invoke-virtual {v3}, Lle/y;->o()V

    .line 921
    .line 922
    .line 923
    return v9

    .line 924
    :cond_1e
    invoke-virtual {v3, v4}, Lle/y;->n(Lle/Y;)V

    .line 925
    .line 926
    .line 927
    return v9

    .line 928
    :pswitch_e
    invoke-virtual {v4}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 929
    .line 930
    .line 931
    move-result-object v0

    .line 932
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 933
    .line 934
    .line 935
    move-result-object v0

    .line 936
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 937
    .line 938
    .line 939
    move-result v1

    .line 940
    if-eqz v1, :cond_20

    .line 941
    .line 942
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 943
    .line 944
    .line 945
    move-result-object v1

    .line 946
    check-cast v1, Lle/y;

    .line 947
    .line 948
    iget-object v2, v1, Lle/y;->r:Lle/e;

    .line 949
    .line 950
    iget-object v2, v2, Lle/e;->H:LGe/f;

    .line 951
    .line 952
    invoke-static {v2}, Lne/m;->c(Landroid/os/Handler;)V

    .line 953
    .line 954
    .line 955
    iput-object v10, v1, Lle/y;->p:Lje/b;

    .line 956
    .line 957
    invoke-virtual {v1}, Lle/y;->p()V

    .line 958
    .line 959
    .line 960
    goto :goto_a

    .line 961
    :pswitch_f
    iget-object v0, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 962
    .line 963
    check-cast v0, Lle/Z;

    .line 964
    .line 965
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 966
    .line 967
    .line 968
    throw v10

    .line 969
    :pswitch_10
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 970
    .line 971
    check-cast v1, Ljava/lang/Boolean;

    .line 972
    .line 973
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 974
    .line 975
    .line 976
    move-result v1

    .line 977
    if-eq v9, v1, :cond_1f

    .line 978
    .line 979
    goto :goto_b

    .line 980
    :cond_1f
    const-wide/16 v5, 0x2710

    .line 981
    .line 982
    :goto_b
    iput-wide v5, v0, Lle/e;->a:J

    .line 983
    .line 984
    const/16 v1, 0xc

    .line 985
    .line 986
    invoke-virtual {v3, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 987
    .line 988
    .line 989
    invoke-virtual {v4}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 990
    .line 991
    .line 992
    move-result-object v2

    .line 993
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 994
    .line 995
    .line 996
    move-result-object v2

    .line 997
    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 998
    .line 999
    .line 1000
    move-result v4

    .line 1001
    if-eqz v4, :cond_20

    .line 1002
    .line 1003
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v4

    .line 1007
    check-cast v4, Lle/a;

    .line 1008
    .line 1009
    invoke-virtual {v3, v1, v4}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v4

    .line 1013
    iget-wide v5, v0, Lle/e;->a:J

    .line 1014
    .line 1015
    invoke-virtual {v3, v4, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1016
    .line 1017
    .line 1018
    goto :goto_c

    .line 1019
    :cond_20
    :goto_d
    return v9

    .line 1020
    nop

    .line 1021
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
