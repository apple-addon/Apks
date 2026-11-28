.class public final Lׅ/pz;
.super Lׅ/cy0;
.source "_"


# instance fields
.field public final synthetic Н:Lׅ/qz;


# direct methods
.method public constructor <init>(Lׅ/qz;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/pz;->Н:Lׅ/qz;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final h(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/pz;->Н:Lׅ/qz;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/qz;->А:Lׅ/wz;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/wz;->A(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final k(Lׅ/s11;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/pz;->Н:Lׅ/qz;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/qz;->B:Lׅ/s11;

    .line 4
    .line 5
    new-instance p1, Lׅ/ft0;

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/qz;->B:Lׅ/s11;

    .line 8
    .line 9
    iget-object v2, v0, Lׅ/qz;->А:Lׅ/wz;

    .line 10
    .line 11
    iget-object v3, v2, Lׅ/wz;->Х:Lׅ/ec0;

    .line 12
    .line 13
    iget-object v2, v2, Lׅ/wz;->x:Lׅ/at;

    .line 14
    .line 15
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v5, 0x22

    .line 18
    .line 19
    if-lt v4, v5, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lׅ/u31;->Н()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {}, Lׅ/u31;->Н()Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    :goto_0
    invoke-direct {p1, v1, v3, v2, v4}, Lׅ/ft0;-><init>(Lׅ/s11;Lׅ/ec0;Lׅ/at;Ljava/util/Set;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, v0, Lׅ/qz;->В:Lׅ/ft0;

    .line 34
    .line 35
    iget-object p1, v0, Lׅ/qz;->А:Lׅ/wz;

    .line 36
    .line 37
    iget-object v0, p1, Lׅ/wz;->B:Lׅ/n9;

    .line 38
    .line 39
    new-instance v1, Ljava/util/ArrayList;

    .line 40
    .line 41
    iget v2, v0, Lׅ/n9;->X:I

    .line 42
    .line 43
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iget-object v2, p1, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 53
    .line 54
    .line 55
    const/4 v2, 0x1

    .line 56
    :try_start_0
    iput v2, p1, Lׅ/wz;->А:I

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Lׅ/n9;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    .line 64
    iget-object p1, p1, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 71
    .line 72
    .line 73
    const/4 p1, 0x0

    .line 74
    :goto_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-ge p1, v0, :cond_1

    .line 79
    .line 80
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Lׅ/uz;

    .line 85
    .line 86
    iget-object v2, v0, Lׅ/uz;->B:Lׅ/eo;

    .line 87
    .line 88
    new-instance v3, Lׅ/tz;

    .line 89
    .line 90
    invoke-direct {v3, v0}, Lׅ/tz;-><init>(Lׅ/uz;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v3}, Lׅ/eo;->execute(Ljava/lang/Runnable;)V

    .line 94
    .line 95
    .line 96
    add-int/lit8 p1, p1, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_1
    return-void

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    iget-object p1, p1, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 108
    .line 109
    .line 110
    throw v0
.end method
