.class public abstract Lde/D;
.super Lcom/google/android/gms/common/api/internal/BasePendingResult;
.source "MusicApp"


# instance fields
.field public n:Lde/B;

.field public final o:Z

.field public final synthetic p:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lde/D;->p:Lde/h;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-direct {p0, p1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;-><init>(Lle/D;)V

    .line 8
    .line 9
    .line 10
    iput-boolean p2, p0, Lde/D;->o:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final synthetic d(Lcom/google/android/gms/common/api/Status;)Lke/k;
    .locals 1

    .line 1
    new-instance v0, Lde/C;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lde/C;-><init>(Lde/D;Lcom/google/android/gms/common/api/Status;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public abstract l()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lge/p;
        }
    .end annotation
.end method

.method public final m()Lge/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lde/D;->n:Lde/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lde/B;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lde/B;-><init>(Lde/D;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lde/D;->n:Lde/B;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lde/D;->n:Lde/B;

    .line 13
    .line 14
    return-object p0
.end method

.method public final n()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lde/D;->o:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lde/D;->p:Lde/h;

    .line 6
    .line 7
    iget-object v1, v0, Lde/h;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lde/h$b;

    .line 24
    .line 25
    invoke-interface {v2}, Lde/h$b;->d()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, v0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Lde/h$a;

    .line 46
    .line 47
    invoke-virtual {v1}, Lde/h$a;->onSendingRemoteMediaRequest()V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    :try_start_0
    iget-object v0, p0, Lde/D;->p:Lde/h;

    .line 52
    .line 53
    iget-object v0, v0, Lde/h;->a:Ljava/lang/Object;

    .line 54
    .line 55
    monitor-enter v0
    :try_end_0
    .catch Lge/p; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    :try_start_1
    invoke-virtual {p0}, Lde/D;->l()V

    .line 57
    .line 58
    .line 59
    monitor-exit v0

    .line 60
    return-void

    .line 61
    :catchall_0
    move-exception v1

    .line 62
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    :try_start_2
    throw v1
    :try_end_2
    .catch Lge/p; {:try_start_2 .. :try_end_2} :catch_0

    .line 64
    :catch_0
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    const/16 v2, 0x834

    .line 68
    .line 69
    invoke-direct {v0, v2, v1, v1, v1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 70
    .line 71
    .line 72
    new-instance v1, Lde/C;

    .line 73
    .line 74
    invoke-direct {v1, p0, v0}, Lde/C;-><init>(Lde/D;Lcom/google/android/gms/common/api/Status;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
