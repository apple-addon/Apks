.class public final Lde/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbe/e$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lde/h$d;,
        Lde/h$c;,
        Lde/h$a;,
        Lde/h$b;
    }
.end annotation


# static fields
.field public static final x:Lge/b;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Lcom/google/android/gms/internal/cast/s0;

.field public final c:Lge/q;

.field public final d:Lde/x;

.field public final e:Lde/d;

.field public f:Lbe/Q;

.field public g:LVe/l;

.field public final h:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final j:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final k:Ljava/util/concurrent/ConcurrentHashMap;

.field public final l:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "RemoteMediaClient"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lde/h;->x:Lge/b;

    .line 10
    .line 11
    sget-object v0, Lge/q;->y:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lge/q;)V
    .locals 2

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
    iput-object v0, p0, Lde/h;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lde/h;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 24
    .line 25
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lde/h;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 31
    .line 32
    new-instance v0, Ljava/lang/Object;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lde/h;->a:Ljava/lang/Object;

    .line 38
    .line 39
    new-instance v0, Lcom/google/android/gms/internal/cast/s0;

    .line 40
    .line 41
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/s0;-><init>(Landroid/os/Looper;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lde/h;->b:Lcom/google/android/gms/internal/cast/s0;

    .line 49
    .line 50
    new-instance v0, Lde/x;

    .line 51
    .line 52
    invoke-direct {v0, p0}, Lde/x;-><init>(Lde/h;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lde/h;->d:Lde/x;

    .line 56
    .line 57
    iput-object p1, p0, Lde/h;->c:Lge/q;

    .line 58
    .line 59
    new-instance v1, Lde/F;

    .line 60
    .line 61
    invoke-direct {v1, p0}, Lde/F;-><init>(Lde/h;)V

    .line 62
    .line 63
    .line 64
    iput-object v1, p1, Lge/q;->h:Lde/F;

    .line 65
    .line 66
    iput-object v0, p1, Lge/v;->c:Lde/x;

    .line 67
    .line 68
    new-instance p1, Lde/d;

    .line 69
    .line 70
    invoke-direct {p1, p0}, Lde/d;-><init>(Lde/h;)V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Lde/h;->e:Lde/d;

    .line 74
    .line 75
    return-void
.end method

.method public static A()Lde/z;
    .locals 4

    .line 1
    new-instance v0, Lde/z;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;-><init>(Lle/D;)V

    .line 5
    .line 6
    .line 7
    new-instance v2, Lcom/google/android/gms/common/api/Status;

    .line 8
    .line 9
    const/16 v3, 0x11

    .line 10
    .line 11
    invoke-direct {v2, v3, v1, v1, v1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lde/y;

    .line 15
    .line 16
    invoke-direct {v1, v0, v2}, Lde/y;-><init>(Lde/z;Lcom/google/android/gms/common/api/Status;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public static final D(Lde/D;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lde/D;->n()V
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
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x834

    .line 9
    .line 10
    invoke-direct {v0, v2, v1, v1, v1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lde/C;

    .line 14
    .line 15
    invoke-direct {v1, p0, v0}, Lde/C;-><init>(Lde/D;Lcom/google/android/gms/common/api/Status;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catch_0
    move-exception p0

    .line 23
    throw p0
.end method


# virtual methods
.method public final B()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lde/h;->f:Lbe/Q;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final C(Ljava/util/HashSet;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->o()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0}, Lde/h;->n()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lde/h;->k()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Lde/h;->y()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_0
    invoke-virtual {p0}, Lde/h;->m()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    const-wide/16 v1, 0x0

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lde/h;->d()Lbe/n;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_3

    .line 44
    .line 45
    iget-object p0, p0, Lbe/n;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 46
    .line 47
    if-eqz p0, :cond_3

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lde/h$d;

    .line 64
    .line 65
    iget-wide v3, p0, Lcom/google/android/gms/cast/MediaInfo;->e:J

    .line 66
    .line 67
    invoke-interface {v0, v1, v2, v3, v4}, Lde/h$d;->a(JJ)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Lde/h$d;

    .line 86
    .line 87
    invoke-interface {p1, v1, v2, v1, v2}, Lde/h$d;->a(JJ)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    :goto_2
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Lde/h$d;

    .line 106
    .line 107
    invoke-virtual {p0}, Lde/h;->b()J

    .line 108
    .line 109
    .line 110
    move-result-wide v1

    .line 111
    invoke-virtual {p0}, Lde/h;->i()J

    .line 112
    .line 113
    .line 114
    move-result-wide v3

    .line 115
    invoke-interface {v0, v1, v2, v3, v4}, Lde/h$d;->a(JJ)V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_3
    return-void
.end method

.method public final a(Lde/h$d;)V
    .locals 4

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    iget-object v0, p0, Lde/h;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v1, p0, Lde/h;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 18
    .line 19
    const-wide/16 v2, 0x1f4

    .line 20
    .line 21
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lde/H;

    .line 30
    .line 31
    if-nez v3, :cond_1

    .line 32
    .line 33
    new-instance v3, Lde/H;

    .line 34
    .line 35
    invoke-direct {v3, p0}, Lde/H;-><init>(Lde/h;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object v1, v3, Lde/H;->a:Ljava/util/HashSet;

    .line 42
    .line 43
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lde/h;->j()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    iget-object p0, v3, Lde/H;->e:Lde/h;

    .line 56
    .line 57
    iget-object p1, p0, Lde/h;->b:Lcom/google/android/gms/internal/cast/s0;

    .line 58
    .line 59
    iget-object v0, v3, Lde/H;->c:Lde/G;

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    const/4 p1, 0x1

    .line 65
    iput-boolean p1, v3, Lde/H;->d:Z

    .line 66
    .line 67
    iget-wide v1, v3, Lde/H;->b:J

    .line 68
    .line 69
    iget-object p0, p0, Lde/h;->b:Lcom/google/android/gms/internal/cast/s0;

    .line 70
    .line 71
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 72
    .line 73
    .line 74
    :cond_2
    :goto_0
    return-void
.end method

.method public final b()J
    .locals 3

    .line 1
    iget-object v0, p0, Lde/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    const-string v1, "Must be called from the main thread."

    .line 5
    .line 6
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lde/h;->c:Lge/q;

    .line 10
    .line 11
    invoke-virtual {p0}, Lge/q;->o()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    monitor-exit v0

    .line 16
    return-wide v1

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p0
.end method

.method public final c()Lbe/n;
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget v0, p0, Lbe/p;->c:I

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lbe/p;->a0(I)Lbe/n;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final d()Lbe/n;
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget v0, p0, Lbe/p;->x:I

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lbe/p;->a0(I)Lbe/n;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final e()Lcom/google/android/gms/cast/MediaInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lde/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    const-string v1, "Must be called from the main thread."

    .line 5
    .line 6
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lde/h;->c:Lge/q;

    .line 10
    .line 11
    iget-object p0, p0, Lge/q;->f:Lbe/p;

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p0, p0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 18
    .line 19
    :goto_0
    monitor-exit v0

    .line 20
    return-object p0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0
.end method

.method public final f()Lde/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lde/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    const-string v1, "Must be called from the main thread."

    .line 5
    .line 6
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lde/h;->e:Lde/d;

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    return-object p0

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw p0
.end method

.method public final g()Lbe/p;
    .locals 2

    .line 1
    iget-object v0, p0, Lde/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    const-string v1, "Must be called from the main thread."

    .line 5
    .line 6
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lde/h;->c:Lge/q;

    .line 10
    .line 11
    iget-object p0, p0, Lge/q;->f:Lbe/p;

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-object p0

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p0
.end method

.method public final h()I
    .locals 2

    .line 1
    iget-object v0, p0, Lde/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    const-string v1, "Must be called from the main thread."

    .line 5
    .line 6
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget p0, p0, Lbe/p;->e:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x1

    .line 19
    :goto_0
    monitor-exit v0

    .line 20
    return p0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0
.end method

.method public final i()J
    .locals 3

    .line 1
    iget-object v0, p0, Lde/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    const-string v1, "Must be called from the main thread."

    .line 5
    .line 6
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lde/h;->c:Lge/q;

    .line 10
    .line 11
    iget-object p0, p0, Lge/q;->f:Lbe/p;

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p0, p0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 18
    .line 19
    :goto_0
    if-eqz p0, :cond_1

    .line 20
    .line 21
    iget-wide v1, p0, Lcom/google/android/gms/cast/MediaInfo;->e:J

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const-wide/16 v1, 0x0

    .line 25
    .line 26
    :goto_1
    monitor-exit v0

    .line 27
    return-wide v1

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p0
.end method

.method public final j()Z
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lde/h;->y()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lde/h;->o()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lde/h;->n()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lde/h;->m()Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    return p0

    .line 39
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 40
    return p0
.end method

.method public final k()Z
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget p0, p0, Lbe/p;->e:I

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final l()Z
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->e()Lcom/google/android/gms/cast/MediaInfo;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    iget p0, p0, Lcom/google/android/gms/cast/MediaInfo;->b:I

    .line 14
    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final m()Z
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget p0, p0, Lbe/p;->x:I

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final n()Z
    .locals 4

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_4

    .line 12
    .line 13
    iget v0, v0, Lbe/p;->e:I

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    const/4 v3, 0x1

    .line 17
    if-eq v0, v2, :cond_3

    .line 18
    .line 19
    invoke-virtual {p0}, Lde/h;->l()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Lde/h;->a:Ljava/lang/Object;

    .line 26
    .line 27
    monitor-enter v0

    .line 28
    :try_start_0
    const-string v2, "Must be called from the main thread."

    .line 29
    .line 30
    invoke-static {v2}, Lne/m;->d(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    iget p0, p0, Lbe/p;->f:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move p0, v1

    .line 43
    :goto_0
    monitor-exit v0

    .line 44
    const/4 v0, 0x2

    .line 45
    if-eq p0, v0, :cond_1

    .line 46
    .line 47
    return v1

    .line 48
    :cond_1
    return v3

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    throw p0

    .line 52
    :cond_2
    return v1

    .line 53
    :cond_3
    return v3

    .line 54
    :cond_4
    return v1
.end method

.method public final o()Z
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget p0, p0, Lbe/p;->e:I

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final onMessageReceived(Lcom/google/android/gms/cast/CastDevice;Ljava/lang/String;Ljava/lang/String;)V
    .locals 42

    .line 1
    move-object/from16 v1, p3

    .line 2
    .line 3
    const-string v0, "insertBefore"

    .line 4
    .line 5
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    move-object/from16 v3, p0

    .line 10
    .line 11
    iget-object v3, v3, Lde/h;->c:Lge/q;

    .line 12
    .line 13
    iget-object v4, v3, Lge/v;->a:Lge/b;

    .line 14
    .line 15
    const-string v5, "message received: %s"

    .line 16
    .line 17
    invoke-virtual {v4, v5, v2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 21
    .line 22
    invoke-direct {v2, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v5, "type"

    .line 26
    .line 27
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    const-string v6, "requestId"

    .line 32
    .line 33
    const-wide/16 v7, -0x1

    .line 34
    .line 35
    invoke-virtual {v2, v6, v7, v8}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 36
    .line 37
    .line 38
    move-result-wide v6

    .line 39
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v8
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    const-string v11, "QUEUE_ITEMS"

    .line 44
    .line 45
    const-string v12, "QUEUE_CHANGE"

    .line 46
    .line 47
    const-string v13, "QUEUE_ITEM_IDS"

    .line 48
    .line 49
    const/4 v14, 0x0

    .line 50
    sparse-switch v8, :sswitch_data_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :sswitch_0
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_0

    .line 59
    .line 60
    const/4 v5, 0x6

    .line 61
    goto :goto_1

    .line 62
    :sswitch_1
    const-string v8, "MEDIA_STATUS"

    .line 63
    .line 64
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-eqz v5, :cond_0

    .line 69
    .line 70
    move v5, v14

    .line 71
    goto :goto_1

    .line 72
    :sswitch_2
    const-string v8, "INVALID_PLAYER_STATE"

    .line 73
    .line 74
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-eqz v5, :cond_0

    .line 79
    .line 80
    const/4 v5, 0x1

    .line 81
    goto :goto_1

    .line 82
    :sswitch_3
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    if-eqz v5, :cond_0

    .line 87
    .line 88
    const/4 v5, 0x7

    .line 89
    goto :goto_1

    .line 90
    :sswitch_4
    const-string v8, "ERROR"

    .line 91
    .line 92
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-eqz v5, :cond_0

    .line 97
    .line 98
    const/4 v5, 0x5

    .line 99
    goto :goto_1

    .line 100
    :sswitch_5
    const-string v8, "LOAD_FAILED"

    .line 101
    .line 102
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-eqz v5, :cond_0

    .line 107
    .line 108
    const/4 v5, 0x2

    .line 109
    goto :goto_1

    .line 110
    :sswitch_6
    const-string v8, "INVALID_REQUEST"

    .line 111
    .line 112
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    if-eqz v5, :cond_0

    .line 117
    .line 118
    const/4 v5, 0x4

    .line 119
    goto :goto_1

    .line 120
    :sswitch_7
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-eqz v5, :cond_0

    .line 125
    .line 126
    const/16 v5, 0x8

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :sswitch_8
    const-string v8, "LOAD_CANCELLED"

    .line 130
    .line 131
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    if-eqz v5, :cond_0

    .line 136
    .line 137
    const/4 v5, 0x3

    .line 138
    goto :goto_1

    .line 139
    :cond_0
    :goto_0
    const/4 v5, -0x1

    .line 140
    :goto_1
    iget-object v8, v3, Lge/q;->j:Lge/t;

    .line 141
    .line 142
    const-string v15, "itemIds"

    .line 143
    .line 144
    iget-object v9, v3, Lge/v;->d:Ljava/util/List;

    .line 145
    .line 146
    const/4 v10, 0x0

    .line 147
    packed-switch v5, :pswitch_data_0

    .line 148
    .line 149
    .line 150
    goto/16 :goto_1c

    .line 151
    .line 152
    :pswitch_0
    :try_start_1
    iget-object v0, v3, Lge/q;->w:Lge/t;

    .line 153
    .line 154
    invoke-virtual {v0, v6, v7, v14, v10}, Lge/t;->d(JILG/b;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3, v2, v11}, Lge/q;->g(Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    iget-object v0, v3, Lge/q;->h:Lde/F;

    .line 161
    .line 162
    if-nez v0, :cond_1

    .line 163
    .line 164
    goto/16 :goto_1c

    .line 165
    .line 166
    :cond_1
    const-string v0, "items"

    .line 167
    .line 168
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    new-array v2, v2, [Lbe/n;

    .line 177
    .line 178
    :goto_2
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-ge v14, v5, :cond_2

    .line 183
    .line 184
    new-instance v5, Lbe/n$a;

    .line 185
    .line 186
    invoke-virtual {v0, v14}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    invoke-direct {v5, v6}, Lbe/n$a;-><init>(Lorg/json/JSONObject;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v5}, Lbe/n$a;->a()Lbe/n;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    aput-object v5, v2, v14

    .line 198
    .line 199
    add-int/lit8 v14, v14, 0x1

    .line 200
    .line 201
    goto :goto_2

    .line 202
    :catch_0
    move-exception v0

    .line 203
    goto/16 :goto_1b

    .line 204
    .line 205
    :cond_2
    iget-object v0, v3, Lge/q;->h:Lde/F;

    .line 206
    .line 207
    iget-object v0, v0, Lde/F;->a:Lde/h;

    .line 208
    .line 209
    iget-object v0, v0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    if-eqz v3, :cond_1a

    .line 220
    .line 221
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    check-cast v3, Lde/h$a;

    .line 226
    .line 227
    invoke-virtual {v3, v2}, Lde/h$a;->zzf([Lbe/n;)V

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :pswitch_1
    iget-object v5, v3, Lge/q;->x:Lge/t;

    .line 232
    .line 233
    invoke-virtual {v5, v6, v7, v14, v10}, Lge/t;->d(JILG/b;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v3, v2, v12}, Lge/q;->g(Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    iget-object v5, v3, Lge/q;->h:Lde/F;

    .line 240
    .line 241
    if-eqz v5, :cond_1a

    .line 242
    .line 243
    const-string v5, "changeType"

    .line 244
    .line 245
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    invoke-virtual {v2, v15}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-static {v6}, Lge/q;->h(Lorg/json/JSONArray;)[I

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-virtual {v2, v0, v14}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 258
    .line 259
    .line 260
    move-result v7

    .line 261
    if-eqz v6, :cond_1a

    .line 262
    .line 263
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 264
    .line 265
    .line 266
    move-result v8
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 267
    sparse-switch v8, :sswitch_data_1

    .line 268
    .line 269
    .line 270
    goto :goto_4

    .line 271
    :sswitch_9
    const-string v8, "ITEMS_CHANGE"

    .line 272
    .line 273
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v5

    .line 277
    if-eqz v5, :cond_3

    .line 278
    .line 279
    const/4 v5, 0x1

    .line 280
    goto :goto_5

    .line 281
    :sswitch_a
    const-string v8, "UPDATE"

    .line 282
    .line 283
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v5

    .line 287
    if-eqz v5, :cond_3

    .line 288
    .line 289
    const/4 v5, 0x3

    .line 290
    goto :goto_5

    .line 291
    :sswitch_b
    const-string v8, "REMOVE"

    .line 292
    .line 293
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v5

    .line 297
    if-eqz v5, :cond_3

    .line 298
    .line 299
    const/4 v5, 0x2

    .line 300
    goto :goto_5

    .line 301
    :sswitch_c
    const-string v8, "INSERT"

    .line 302
    .line 303
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v5

    .line 307
    if-eqz v5, :cond_3

    .line 308
    .line 309
    move v5, v14

    .line 310
    goto :goto_5

    .line 311
    :cond_3
    :goto_4
    const/4 v5, -0x1

    .line 312
    :goto_5
    if-eqz v5, :cond_8

    .line 313
    .line 314
    const/4 v11, 0x1

    .line 315
    if-eq v5, v11, :cond_7

    .line 316
    .line 317
    const/4 v7, 0x2

    .line 318
    if-eq v5, v7, :cond_6

    .line 319
    .line 320
    const/4 v7, 0x3

    .line 321
    if-eq v5, v7, :cond_4

    .line 322
    .line 323
    goto/16 :goto_1c

    .line 324
    .line 325
    :cond_4
    :try_start_2
    invoke-virtual {v2, v15}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    invoke-static {v5}, Lge/q;->h(Lorg/json/JSONArray;)[I

    .line 330
    .line 331
    .line 332
    move-result-object v5

    .line 333
    const-string v6, "A list of item IDs is expected in a QUEUE UPDATE message."

    .line 334
    .line 335
    invoke-static {v5, v6}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    const-string v6, "reorderItemIds"

    .line 339
    .line 340
    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 341
    .line 342
    .line 343
    move-result-object v6

    .line 344
    if-eqz v6, :cond_5

    .line 345
    .line 346
    invoke-static {v5}, Lge/a;->f([I)Ljava/util/ArrayList;

    .line 347
    .line 348
    .line 349
    move-result-object v5

    .line 350
    invoke-virtual {v2, v0, v14}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    invoke-static {v6}, Lge/q;->h(Lorg/json/JSONArray;)[I

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    invoke-static {v2}, Lge/a;->f([I)Ljava/util/ArrayList;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    iget-object v3, v3, Lge/q;->h:Lde/F;

    .line 366
    .line 367
    iget-object v3, v3, Lde/F;->a:Lde/h;

    .line 368
    .line 369
    iget-object v3, v3, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 370
    .line 371
    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 376
    .line 377
    .line 378
    move-result v6

    .line 379
    if-eqz v6, :cond_1a

    .line 380
    .line 381
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v6

    .line 385
    check-cast v6, Lde/h$a;

    .line 386
    .line 387
    invoke-virtual {v6, v5, v2, v0}, Lde/h$a;->zzg(Ljava/util/List;Ljava/util/List;I)V

    .line 388
    .line 389
    .line 390
    goto :goto_6

    .line 391
    :cond_5
    iget-object v0, v3, Lge/q;->h:Lde/F;

    .line 392
    .line 393
    iget-object v0, v0, Lde/F;->a:Lde/h;

    .line 394
    .line 395
    iget-object v0, v0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 396
    .line 397
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    if-eqz v2, :cond_1a

    .line 406
    .line 407
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v2

    .line 411
    check-cast v2, Lde/h$a;

    .line 412
    .line 413
    invoke-virtual {v2, v5}, Lde/h$a;->zzb([I)V

    .line 414
    .line 415
    .line 416
    goto :goto_7

    .line 417
    :cond_6
    iget-object v0, v3, Lge/q;->h:Lde/F;

    .line 418
    .line 419
    iget-object v0, v0, Lde/F;->a:Lde/h;

    .line 420
    .line 421
    iget-object v0, v0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 422
    .line 423
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    if-eqz v2, :cond_1a

    .line 432
    .line 433
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v2

    .line 437
    check-cast v2, Lde/h$a;

    .line 438
    .line 439
    invoke-virtual {v2, v6}, Lde/h$a;->zze([I)V

    .line 440
    .line 441
    .line 442
    goto :goto_8

    .line 443
    :cond_7
    iget-object v0, v3, Lge/q;->h:Lde/F;

    .line 444
    .line 445
    iget-object v0, v0, Lde/F;->a:Lde/h;

    .line 446
    .line 447
    iget-object v0, v0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 448
    .line 449
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 454
    .line 455
    .line 456
    move-result v2

    .line 457
    if-eqz v2, :cond_1a

    .line 458
    .line 459
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object v2

    .line 463
    check-cast v2, Lde/h$a;

    .line 464
    .line 465
    invoke-virtual {v2, v6}, Lde/h$a;->zzd([I)V

    .line 466
    .line 467
    .line 468
    goto :goto_9

    .line 469
    :cond_8
    iget-object v0, v3, Lge/q;->h:Lde/F;

    .line 470
    .line 471
    iget-object v0, v0, Lde/F;->a:Lde/h;

    .line 472
    .line 473
    iget-object v0, v0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 474
    .line 475
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 480
    .line 481
    .line 482
    move-result v2

    .line 483
    if-eqz v2, :cond_1a

    .line 484
    .line 485
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    check-cast v2, Lde/h$a;

    .line 490
    .line 491
    invoke-virtual {v2, v6, v7}, Lde/h$a;->zzc([II)V

    .line 492
    .line 493
    .line 494
    goto :goto_a

    .line 495
    :pswitch_2
    iget-object v0, v3, Lge/q;->v:Lge/t;

    .line 496
    .line 497
    invoke-virtual {v0, v6, v7, v14, v10}, Lge/t;->d(JILG/b;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v3, v2, v13}, Lge/q;->g(Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    iget-object v0, v3, Lge/q;->h:Lde/F;

    .line 504
    .line 505
    if-eqz v0, :cond_1a

    .line 506
    .line 507
    invoke-virtual {v2, v15}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    invoke-static {v0}, Lge/q;->h(Lorg/json/JSONArray;)[I

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    if-eqz v0, :cond_1a

    .line 516
    .line 517
    iget-object v2, v3, Lge/q;->h:Lde/F;

    .line 518
    .line 519
    iget-object v2, v2, Lde/F;->a:Lde/h;

    .line 520
    .line 521
    iget-object v2, v2, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 522
    .line 523
    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 524
    .line 525
    .line 526
    move-result-object v2

    .line 527
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 528
    .line 529
    .line 530
    move-result v3

    .line 531
    if-eqz v3, :cond_1a

    .line 532
    .line 533
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v3

    .line 537
    check-cast v3, Lde/h$a;

    .line 538
    .line 539
    invoke-virtual {v3, v0}, Lde/h$a;->zzb([I)V

    .line 540
    .line 541
    .line 542
    goto :goto_b

    .line 543
    :pswitch_3
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 548
    .line 549
    .line 550
    move-result v5

    .line 551
    if-eqz v5, :cond_9

    .line 552
    .line 553
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v5

    .line 557
    check-cast v5, Lge/t;

    .line 558
    .line 559
    invoke-static {v2}, Lge/q;->n(Lorg/json/JSONObject;)LG/b;

    .line 560
    .line 561
    .line 562
    move-result-object v8

    .line 563
    const/16 v9, 0x834

    .line 564
    .line 565
    invoke-virtual {v5, v6, v7, v9, v8}, Lge/t;->d(JILG/b;)V

    .line 566
    .line 567
    .line 568
    goto :goto_c

    .line 569
    :cond_9
    iget-object v0, v3, Lge/q;->h:Lde/F;

    .line 570
    .line 571
    if-eqz v0, :cond_1a

    .line 572
    .line 573
    invoke-static {v2}, Lcom/google/android/gms/cast/MediaError;->a0(Lorg/json/JSONObject;)Lcom/google/android/gms/cast/MediaError;

    .line 574
    .line 575
    .line 576
    move-result-object v0

    .line 577
    iget-object v2, v3, Lge/q;->h:Lde/F;

    .line 578
    .line 579
    iget-object v2, v2, Lde/F;->a:Lde/h;

    .line 580
    .line 581
    iget-object v2, v2, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 582
    .line 583
    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 584
    .line 585
    .line 586
    move-result-object v2

    .line 587
    :goto_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 588
    .line 589
    .line 590
    move-result v3

    .line 591
    if-eqz v3, :cond_1a

    .line 592
    .line 593
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v3

    .line 597
    check-cast v3, Lde/h$a;

    .line 598
    .line 599
    invoke-virtual {v3, v0}, Lde/h$a;->onMediaError(Lcom/google/android/gms/cast/MediaError;)V

    .line 600
    .line 601
    .line 602
    goto :goto_d

    .line 603
    :pswitch_4
    const-string v0, "received unexpected error: Invalid Request."

    .line 604
    .line 605
    new-array v3, v14, [Ljava/lang/Object;

    .line 606
    .line 607
    invoke-virtual {v4, v0, v3}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 608
    .line 609
    .line 610
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 615
    .line 616
    .line 617
    move-result v3

    .line 618
    if-eqz v3, :cond_1a

    .line 619
    .line 620
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v3

    .line 624
    check-cast v3, Lge/t;

    .line 625
    .line 626
    invoke-static {v2}, Lge/q;->n(Lorg/json/JSONObject;)LG/b;

    .line 627
    .line 628
    .line 629
    move-result-object v5

    .line 630
    const/16 v8, 0x7d1

    .line 631
    .line 632
    invoke-virtual {v3, v6, v7, v8, v5}, Lge/t;->d(JILG/b;)V

    .line 633
    .line 634
    .line 635
    goto :goto_e

    .line 636
    :pswitch_5
    invoke-static {v2}, Lge/q;->n(Lorg/json/JSONObject;)LG/b;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    const/16 v2, 0x835

    .line 641
    .line 642
    invoke-virtual {v8, v6, v7, v2, v0}, Lge/t;->d(JILG/b;)V

    .line 643
    .line 644
    .line 645
    return-void

    .line 646
    :pswitch_6
    invoke-static {v2}, Lge/q;->n(Lorg/json/JSONObject;)LG/b;

    .line 647
    .line 648
    .line 649
    move-result-object v0

    .line 650
    const/16 v9, 0x834

    .line 651
    .line 652
    invoke-virtual {v8, v6, v7, v9, v0}, Lge/t;->d(JILG/b;)V

    .line 653
    .line 654
    .line 655
    return-void

    .line 656
    :pswitch_7
    const-string v0, "received unexpected error: Invalid Player State."

    .line 657
    .line 658
    new-array v3, v14, [Ljava/lang/Object;

    .line 659
    .line 660
    invoke-virtual {v4, v0, v3}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 661
    .line 662
    .line 663
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 664
    .line 665
    .line 666
    move-result-object v0

    .line 667
    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 668
    .line 669
    .line 670
    move-result v3

    .line 671
    if-eqz v3, :cond_1a

    .line 672
    .line 673
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v3

    .line 677
    check-cast v3, Lge/t;

    .line 678
    .line 679
    invoke-static {v2}, Lge/q;->n(Lorg/json/JSONObject;)LG/b;

    .line 680
    .line 681
    .line 682
    move-result-object v5

    .line 683
    const/16 v9, 0x834

    .line 684
    .line 685
    invoke-virtual {v3, v6, v7, v9, v5}, Lge/t;->d(JILG/b;)V

    .line 686
    .line 687
    .line 688
    goto :goto_f

    .line 689
    :pswitch_8
    const/4 v11, 0x1

    .line 690
    const-string v0, "status"

    .line 691
    .line 692
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 693
    .line 694
    .line 695
    move-result-object v0

    .line 696
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 697
    .line 698
    .line 699
    move-result v2

    .line 700
    if-lez v2, :cond_18

    .line 701
    .line 702
    invoke-virtual {v0, v14}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 703
    .line 704
    .line 705
    move-result-object v0

    .line 706
    invoke-virtual {v8, v6, v7}, Lge/t;->c(J)Z

    .line 707
    .line 708
    .line 709
    move-result v2

    .line 710
    iget-object v5, v3, Lge/q;->o:Lge/t;

    .line 711
    .line 712
    invoke-virtual {v5}, Lge/t;->b()Z

    .line 713
    .line 714
    .line 715
    move-result v8

    .line 716
    if-eqz v8, :cond_b

    .line 717
    .line 718
    invoke-virtual {v5, v6, v7}, Lge/t;->c(J)Z

    .line 719
    .line 720
    .line 721
    move-result v5

    .line 722
    if-eqz v5, :cond_a

    .line 723
    .line 724
    goto :goto_11

    .line 725
    :cond_a
    :goto_10
    move v5, v11

    .line 726
    goto :goto_12

    .line 727
    :cond_b
    :goto_11
    iget-object v5, v3, Lge/q;->p:Lge/t;

    .line 728
    .line 729
    invoke-virtual {v5}, Lge/t;->b()Z

    .line 730
    .line 731
    .line 732
    move-result v8

    .line 733
    if-eqz v8, :cond_c

    .line 734
    .line 735
    invoke-virtual {v5, v6, v7}, Lge/t;->c(J)Z

    .line 736
    .line 737
    .line 738
    move-result v5

    .line 739
    if-nez v5, :cond_c

    .line 740
    .line 741
    goto :goto_10

    .line 742
    :cond_c
    move v5, v14

    .line 743
    :goto_12
    if-nez v2, :cond_e

    .line 744
    .line 745
    iget-object v2, v3, Lge/q;->f:Lbe/p;

    .line 746
    .line 747
    if-nez v2, :cond_d

    .line 748
    .line 749
    goto :goto_13

    .line 750
    :cond_d
    invoke-virtual {v2, v5, v0}, Lbe/p;->b0(ILorg/json/JSONObject;)I

    .line 751
    .line 752
    .line 753
    move-result v0

    .line 754
    goto :goto_14

    .line 755
    :cond_e
    :goto_13
    new-instance v15, Lbe/p;

    .line 756
    .line 757
    const/16 v36, 0x0

    .line 758
    .line 759
    const/16 v37, 0x0

    .line 760
    .line 761
    const/16 v38, 0x0

    .line 762
    .line 763
    const/16 v39, 0x0

    .line 764
    .line 765
    const/16 v40, 0x0

    .line 766
    .line 767
    const/16 v41, 0x0

    .line 768
    .line 769
    const/16 v16, 0x0

    .line 770
    .line 771
    const-wide/16 v17, 0x0

    .line 772
    .line 773
    const/16 v19, 0x0

    .line 774
    .line 775
    const-wide/16 v20, 0x0

    .line 776
    .line 777
    const/16 v22, 0x0

    .line 778
    .line 779
    const/16 v23, 0x0

    .line 780
    .line 781
    const-wide/16 v24, 0x0

    .line 782
    .line 783
    const-wide/16 v26, 0x0

    .line 784
    .line 785
    const-wide/16 v28, 0x0

    .line 786
    .line 787
    const/16 v30, 0x0

    .line 788
    .line 789
    const/16 v31, 0x0

    .line 790
    .line 791
    const/16 v32, 0x0

    .line 792
    .line 793
    const/16 v33, 0x0

    .line 794
    .line 795
    const/16 v34, 0x0

    .line 796
    .line 797
    const/16 v35, 0x0

    .line 798
    .line 799
    invoke-direct/range {v15 .. v41}, Lbe/p;-><init>(Lcom/google/android/gms/cast/MediaInfo;JIDIIJJDZ[JIILjava/lang/String;ILjava/util/ArrayList;ZLbe/c;Lbe/t;Lbe/i;Lbe/m;)V

    .line 800
    .line 801
    .line 802
    invoke-virtual {v15, v14, v0}, Lbe/p;->b0(ILorg/json/JSONObject;)I

    .line 803
    .line 804
    .line 805
    iput-object v15, v3, Lge/q;->f:Lbe/p;

    .line 806
    .line 807
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 808
    .line 809
    .line 810
    move-result-wide v12

    .line 811
    iput-wide v12, v3, Lge/q;->e:J

    .line 812
    .line 813
    const/16 v0, 0x7f

    .line 814
    .line 815
    :goto_14
    and-int/lit8 v2, v0, 0x1

    .line 816
    .line 817
    if-eqz v2, :cond_f

    .line 818
    .line 819
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 820
    .line 821
    .line 822
    move-result-wide v12

    .line 823
    iput-wide v12, v3, Lge/q;->e:J

    .line 824
    .line 825
    const/4 v2, -0x1

    .line 826
    iput v2, v3, Lge/q;->i:I

    .line 827
    .line 828
    move v2, v11

    .line 829
    goto :goto_15

    .line 830
    :cond_f
    move v2, v14

    .line 831
    :goto_15
    and-int/lit8 v5, v0, 0x2

    .line 832
    .line 833
    if-eqz v5, :cond_10

    .line 834
    .line 835
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 836
    .line 837
    .line 838
    move-result-wide v12

    .line 839
    iput-wide v12, v3, Lge/q;->e:J

    .line 840
    .line 841
    move v2, v11

    .line 842
    :cond_10
    and-int/lit16 v5, v0, 0x80

    .line 843
    .line 844
    if-eqz v5, :cond_11

    .line 845
    .line 846
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 847
    .line 848
    .line 849
    move-result-wide v11

    .line 850
    iput-wide v11, v3, Lge/q;->e:J

    .line 851
    .line 852
    :cond_11
    and-int/lit8 v5, v0, 0x4

    .line 853
    .line 854
    if-eqz v5, :cond_12

    .line 855
    .line 856
    invoke-virtual {v3}, Lge/q;->j()V

    .line 857
    .line 858
    .line 859
    :cond_12
    and-int/lit8 v5, v0, 0x8

    .line 860
    .line 861
    if-eqz v5, :cond_13

    .line 862
    .line 863
    invoke-virtual {v3}, Lge/q;->k()V

    .line 864
    .line 865
    .line 866
    :cond_13
    and-int/lit8 v5, v0, 0x10

    .line 867
    .line 868
    if-eqz v5, :cond_14

    .line 869
    .line 870
    invoke-virtual {v3}, Lge/q;->l()V

    .line 871
    .line 872
    .line 873
    :cond_14
    and-int/lit8 v5, v0, 0x20

    .line 874
    .line 875
    if-eqz v5, :cond_16

    .line 876
    .line 877
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 878
    .line 879
    .line 880
    move-result-wide v11

    .line 881
    iput-wide v11, v3, Lge/q;->e:J

    .line 882
    .line 883
    iget-object v5, v3, Lge/q;->h:Lde/F;

    .line 884
    .line 885
    if-eqz v5, :cond_16

    .line 886
    .line 887
    iget-object v5, v5, Lde/F;->a:Lde/h;

    .line 888
    .line 889
    iget-object v8, v5, Lde/h;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 890
    .line 891
    invoke-virtual {v8}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 892
    .line 893
    .line 894
    move-result-object v8

    .line 895
    :goto_16
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 896
    .line 897
    .line 898
    move-result v11

    .line 899
    if-eqz v11, :cond_15

    .line 900
    .line 901
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 902
    .line 903
    .line 904
    move-result-object v11

    .line 905
    check-cast v11, Lde/h$b;

    .line 906
    .line 907
    invoke-interface {v11}, Lde/h$b;->a()V

    .line 908
    .line 909
    .line 910
    goto :goto_16

    .line 911
    :cond_15
    iget-object v5, v5, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 912
    .line 913
    invoke-virtual {v5}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 914
    .line 915
    .line 916
    move-result-object v5

    .line 917
    :goto_17
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 918
    .line 919
    .line 920
    move-result v8

    .line 921
    if-eqz v8, :cond_16

    .line 922
    .line 923
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 924
    .line 925
    .line 926
    move-result-object v8

    .line 927
    check-cast v8, Lde/h$a;

    .line 928
    .line 929
    invoke-virtual {v8}, Lde/h$a;->onAdBreakStatusUpdated()V

    .line 930
    .line 931
    .line 932
    goto :goto_17

    .line 933
    :cond_16
    and-int/lit8 v0, v0, 0x40

    .line 934
    .line 935
    if-eqz v0, :cond_17

    .line 936
    .line 937
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 938
    .line 939
    .line 940
    move-result-wide v11

    .line 941
    iput-wide v11, v3, Lge/q;->e:J

    .line 942
    .line 943
    goto :goto_18

    .line 944
    :cond_17
    if-eqz v2, :cond_19

    .line 945
    .line 946
    :goto_18
    invoke-virtual {v3}, Lge/q;->i()V

    .line 947
    .line 948
    .line 949
    goto :goto_19

    .line 950
    :cond_18
    iput-object v10, v3, Lge/q;->f:Lbe/p;

    .line 951
    .line 952
    invoke-virtual {v3}, Lge/q;->i()V

    .line 953
    .line 954
    .line 955
    invoke-virtual {v3}, Lge/q;->j()V

    .line 956
    .line 957
    .line 958
    invoke-virtual {v3}, Lge/q;->k()V

    .line 959
    .line 960
    .line 961
    invoke-virtual {v3}, Lge/q;->l()V

    .line 962
    .line 963
    .line 964
    :cond_19
    :goto_19
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 965
    .line 966
    .line 967
    move-result-object v0

    .line 968
    :goto_1a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 969
    .line 970
    .line 971
    move-result v2

    .line 972
    if-eqz v2, :cond_1a

    .line 973
    .line 974
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 975
    .line 976
    .line 977
    move-result-object v2

    .line 978
    check-cast v2, Lge/t;

    .line 979
    .line 980
    invoke-virtual {v2, v6, v7, v14, v10}, Lge/t;->d(JILG/b;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    .line 981
    .line 982
    .line 983
    goto :goto_1a

    .line 984
    :goto_1b
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 985
    .line 986
    .line 987
    move-result-object v0

    .line 988
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 989
    .line 990
    .line 991
    move-result-object v0

    .line 992
    const-string v1, "Message is malformed (%s); ignoring: %s"

    .line 993
    .line 994
    invoke-virtual {v4, v1, v0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 995
    .line 996
    .line 997
    :cond_1a
    :goto_1c
    return-void

    .line 998
    nop

    .line 999
    :sswitch_data_0
    .sparse-switch
        -0x6d1d76e8 -> :sswitch_8
        -0x6ab4c52e -> :sswitch_7
        -0x430e23f9 -> :sswitch_6
        -0xfa7664a -> :sswitch_5
        0x3f2d9e8 -> :sswitch_4
        0x93422be -> :sswitch_3
        0x19b9b2fb -> :sswitch_2
        0x3115c4cd -> :sswitch_1
        0x7d988afa -> :sswitch_0
    .end sparse-switch

    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    :sswitch_data_1
    .sparse-switch
        -0x7efc4947 -> :sswitch_c
        -0x7022137c -> :sswitch_b
        -0x6a6cd337 -> :sswitch_a
        0x42ef412f -> :sswitch_9
    .end sparse-switch
.end method

.method public final p()Z
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget-boolean p0, p0, Lbe/p;->T:Z

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final q(Lbe/j;)Lcom/google/android/gms/common/api/internal/BasePendingResult;
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->B()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, Lde/r;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1}, Lde/r;-><init>(Lde/h;Lbe/j;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Lde/h;->D(Lde/D;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final r()V
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->B()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v0, Lde/k;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lde/k;-><init>(Lde/h;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lde/h;->D(Lde/D;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final s()V
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->B()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v0, Lde/j;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lde/j;-><init>(Lde/h;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lde/h;->D(Lde/D;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final t(Lde/h$a;)V
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final u(Lbe/o;)Lcom/google/android/gms/common/api/internal/BasePendingResult;
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->B()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, Lde/v;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1}, Lde/v;-><init>(Lde/h;Lbe/o;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Lde/h;->D(Lde/D;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final v()V
    .locals 3

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->h()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x4

    .line 11
    if-eq v1, v2, :cond_2

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lde/h;->B()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance v0, Lde/u;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lde/u;-><init>(Lde/h;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Lde/h;->D(Lde/D;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    :goto_0
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lde/h;->B()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_3

    .line 47
    .line 48
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    new-instance v0, Lde/s;

    .line 53
    .line 54
    invoke-direct {v0, p0}, Lde/s;-><init>(Lde/h;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v0}, Lde/h;->D(Lde/D;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final w(Lbe/Q;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lde/h;->f:Lbe/Q;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_3

    .line 6
    .line 7
    :cond_0
    if-eqz v0, :cond_3

    .line 8
    .line 9
    iget-object v1, p0, Lde/h;->c:Lge/q;

    .line 10
    .line 11
    iget-object v2, v1, Lge/v;->d:Ljava/util/List;

    .line 12
    .line 13
    monitor-enter v2

    .line 14
    :try_start_0
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lge/t;

    .line 29
    .line 30
    const/16 v5, 0x7d2

    .line 31
    .line 32
    invoke-virtual {v4, v5}, Lge/t;->e(I)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    invoke-virtual {v1}, Lge/q;->m()V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lde/h;->e:Lde/d;

    .line 43
    .line 44
    invoke-virtual {v1}, Lde/d;->e()V

    .line 45
    .line 46
    .line 47
    const-string v1, "Must be called from the main thread."

    .line 48
    .line 49
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lde/h;->c:Lge/q;

    .line 53
    .line 54
    iget-object v1, v1, Lge/v;->b:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-nez v2, :cond_2

    .line 61
    .line 62
    iget-object v2, v0, Lbe/Q;->D:Ljava/util/HashMap;

    .line 63
    .line 64
    monitor-enter v2

    .line 65
    :try_start_1
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Lbe/e$d;

    .line 70
    .line 71
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 72
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    new-instance v4, LEi/S;

    .line 77
    .line 78
    const/4 v5, 0x3

    .line 79
    invoke-direct {v4, v0, v3, v1, v5}, LEi/S;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    iput-object v4, v2, Lle/p$a;->a:Lle/n;

    .line 83
    .line 84
    const/16 v1, 0x20de

    .line 85
    .line 86
    iput v1, v2, Lle/p$a;->d:I

    .line 87
    .line 88
    invoke-virtual {v2}, Lle/p$a;->a()Lle/P;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const/4 v2, 0x1

    .line 93
    invoke-virtual {v0, v2, v1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lde/h;->d:Lde/x;

    .line 97
    .line 98
    const/4 v1, 0x0

    .line 99
    iput-object v1, v0, Lde/x;->a:Lbe/Q;

    .line 100
    .line 101
    iget-object v0, p0, Lde/h;->b:Lcom/google/android/gms/internal/cast/s0;

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    goto :goto_2

    .line 107
    :catchall_1
    move-exception p0

    .line 108
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 109
    throw p0

    .line 110
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 111
    .line 112
    const-string p1, "Channel namespace cannot be null or empty"

    .line 113
    .line 114
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p0

    .line 118
    :goto_1
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 119
    throw p0

    .line 120
    :cond_3
    :goto_2
    iput-object p1, p0, Lde/h;->f:Lbe/Q;

    .line 121
    .line 122
    if-eqz p1, :cond_4

    .line 123
    .line 124
    iget-object p0, p0, Lde/h;->d:Lde/x;

    .line 125
    .line 126
    iput-object p1, p0, Lde/x;->a:Lbe/Q;

    .line 127
    .line 128
    :cond_4
    :goto_3
    return-void
.end method

.method public final x()V
    .locals 3

    .line 1
    iget-object v0, p0, Lde/h;->f:Lbe/Q;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const-string v1, "Must be called from the main thread."

    .line 7
    .line 8
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lde/h;->c:Lge/q;

    .line 12
    .line 13
    iget-object v2, v2, Lge/v;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v2, p0}, Lbe/Q;->m(Ljava/lang/String;Lbe/e$d;)LVe/F;

    .line 16
    .line 17
    .line 18
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lde/h;->B()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    new-instance v0, Lde/W;

    .line 32
    .line 33
    invoke-direct {v0, p0}, Lde/W;-><init>(Lde/h;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, Lde/h;->D(Lde/D;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final y()Z
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget p0, p0, Lbe/p;->e:I

    .line 13
    .line 14
    const/4 v0, 0x5

    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final z()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lde/h;->e()Lcom/google/android/gms/cast/MediaInfo;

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
    invoke-virtual {p0}, Lde/h;->j()Z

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
    invoke-virtual {p0}, Lde/h;->k()Z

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
    invoke-virtual {p0}, Lde/h;->o()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 p0, 0x3

    .line 30
    return p0

    .line 31
    :cond_2
    invoke-virtual {p0}, Lde/h;->n()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    const/4 p0, 0x2

    .line 38
    return p0

    .line 39
    :cond_3
    invoke-virtual {p0}, Lde/h;->m()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    invoke-virtual {p0}, Lde/h;->d()Lbe/n;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_4

    .line 50
    .line 51
    iget-object p0, p0, Lbe/n;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 52
    .line 53
    if-eqz p0, :cond_4

    .line 54
    .line 55
    return v2

    .line 56
    :cond_4
    :goto_0
    return v1
.end method
