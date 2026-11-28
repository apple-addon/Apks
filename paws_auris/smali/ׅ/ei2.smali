.class public abstract Lׅ/ei2;
.super Lcom/google/android/gms/common/api/internal/BasePendingResult;
.source "_"


# instance fields
.field public h:Lׅ/ip1;

.field public final i:Z

.field public final synthetic j:Lׅ/hd1;


# direct methods
.method public constructor <init>(Lׅ/hd1;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ei2;->j:Lׅ/hd1;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/android/gms/common/api/internal/BasePendingResult;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lׅ/ei2;->i:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final D()Lׅ/rg2;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ei2;->h:Lׅ/ip1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/ip1;

    .line 6
    .line 7
    const/16 v1, 0x13

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lׅ/ei2;->h:Lׅ/ip1;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lׅ/ei2;->h:Lׅ/ip1;

    .line 15
    .line 16
    return-object v0
.end method

.method public final E()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/ei2;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/ei2;->j:Lׅ/hd1;

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/hd1;->X:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    iget-object v0, v0, Lׅ/hd1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lׅ/fk;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    new-instance v0, Ljava/lang/ClassCastException;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_1
    :try_start_0
    iget-object v0, p0, Lׅ/ei2;->j:Lׅ/hd1;

    .line 55
    .line 56
    iget-object v0, v0, Lׅ/hd1;->В:Ljava/lang/Object;

    .line 57
    .line 58
    monitor-enter v0
    :try_end_0
    .catch Lׅ/ig2; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    :try_start_1
    invoke-virtual {p0}, Lׅ/ei2;->z()V

    .line 60
    .line 61
    .line 62
    monitor-exit v0

    .line 63
    return-void

    .line 64
    :catchall_0
    move-exception v1

    .line 65
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    :try_start_2
    throw v1
    :try_end_2
    .catch Lׅ/ig2; {:try_start_2 .. :try_end_2} :catch_0

    .line 67
    :catch_0
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 68
    .line 69
    const/16 v1, 0x834

    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    invoke-direct {v0, v1, v2, v2, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 73
    .line 74
    .line 75
    new-instance v1, Lׅ/ai2;

    .line 76
    .line 77
    const/4 v2, 0x1

    .line 78
    invoke-direct {v1, v0, v2}, Lׅ/ai2;-><init>(Lcom/google/android/gms/common/api/Status;I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->t(Lׅ/ck1;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final synthetic n(Lcom/google/android/gms/common/api/Status;)Lׅ/ck1;
    .locals 2

    .line 1
    new-instance v0, Lׅ/ai2;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p1, v1}, Lׅ/ai2;-><init>(Lcom/google/android/gms/common/api/Status;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public abstract z()V
.end method
