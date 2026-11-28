.class public final Lׅ/ll1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/util/concurrent/ArrayBlockingQueue;

.field public final B:Ljava/lang/Object;

.field public volatile X:Z

.field public x:I

.field public final А:Ljava/lang/Object;

.field public final В:I

.field public Х:Lׅ/kl1;

.field public volatile х:Lׅ/yl1;


# direct methods
.method public constructor <init>(II)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lׅ/ll1;->В:I

    .line 5
    .line 6
    if-lez p2, :cond_1

    .line 7
    .line 8
    if-lt p1, p2, :cond_0

    .line 9
    .line 10
    new-instance p2, Ljava/lang/Object;

    .line 11
    .line 12
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, Lׅ/ll1;->B:Ljava/lang/Object;

    .line 16
    .line 17
    new-instance p2, Ljava/lang/Object;

    .line 18
    .line 19
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, Lׅ/ll1;->А:Ljava/lang/Object;

    .line 23
    .line 24
    new-instance p2, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-direct {p2, p1, v0}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(IZ)V

    .line 28
    .line 29
    .line 30
    iput-object p2, p0, Lׅ/ll1;->A:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 31
    .line 32
    sget-object p1, Lׅ/yl1;->B:Lׅ/yl1;

    .line 33
    .line 34
    iput-object p1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    const-string v0, "Coordinator capacity must fit all worker stop markers: capacity="

    .line 38
    .line 39
    const-string v1, " workers="

    .line 40
    .line 41
    invoke-static {p1, v0, p2, v1}, Lׅ/cz0;->H(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p2

    .line 55
    :cond_1
    const-string p1, "workerCount must be positive: "

    .line 56
    .line 57
    invoke-static {p2, p1}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p2
.end method


# virtual methods
.method public final A(Lׅ/ql1;)Lׅ/sl1;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ll1;->B:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 5
    .line 6
    sget-object v2, Lׅ/yl1;->B:Lׅ/yl1;

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    sget-object p1, Lׅ/sl1;->X:Lׅ/sl1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-object p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    :try_start_1
    iget v1, p0, Lׅ/ll1;->x:I

    .line 17
    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    iput v1, p0, Lׅ/ll1;->x:I

    .line 21
    .line 22
    iget-object v1, p0, Lׅ/ll1;->A:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    sget-object p1, Lׅ/sl1;->B:Lׅ/sl1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    monitor-exit v0

    .line 33
    return-object p1

    .line 34
    :cond_1
    :try_start_2
    iget p1, p0, Lׅ/ll1;->x:I

    .line 35
    .line 36
    add-int/lit8 p1, p1, -0x1

    .line 37
    .line 38
    iput p1, p0, Lׅ/ll1;->x:I

    .line 39
    .line 40
    sget-object p1, Lׅ/sl1;->A:Lׅ/sl1;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    .line 42
    monitor-exit v0

    .line 43
    return-object p1

    .line 44
    :goto_0
    monitor-exit v0

    .line 45
    throw p1
.end method

.method public final B()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/ll1;->B:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/ll1;->x:I

    .line 5
    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 7
    .line 8
    iput v1, p0, Lׅ/ll1;->x:I

    .line 9
    .line 10
    if-ltz v1, :cond_3

    .line 11
    .line 12
    iget-object v1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 13
    .line 14
    sget-object v2, Lׅ/yl1;->B:Lׅ/yl1;

    .line 15
    .line 16
    if-ne v1, v2, :cond_2

    .line 17
    .line 18
    iget-boolean v1, p0, Lׅ/ll1;->X:Z

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iget v1, p0, Lׅ/ll1;->x:I

    .line 23
    .line 24
    if-nez v1, :cond_2

    .line 25
    .line 26
    iget-object v1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    sget-object v1, Lׅ/yl1;->A:Lׅ/yl1;

    .line 31
    .line 32
    iput-object v1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 33
    .line 34
    iget v1, p0, Lׅ/ll1;->В:I

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    :goto_0
    if-ge v2, v1, :cond_2

    .line 38
    .line 39
    iget-object v3, p0, Lׅ/ll1;->A:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 40
    .line 41
    iget-object v4, p0, Lׅ/ll1;->А:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_0

    .line 48
    .line 49
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const-string v1, "Unable to wake scan workers"

    .line 53
    .line 54
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v2

    .line 60
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string v2, "Check failed."

    .line 63
    .line 64
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    :catchall_0
    move-exception v1

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    monitor-exit v0

    .line 71
    return-void

    .line 72
    :cond_3
    :try_start_1
    const-string v1, "Negative scan outstanding count"

    .line 73
    .line 74
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 75
    .line 76
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    :goto_1
    monitor-exit v0

    .line 81
    throw v1
.end method

.method public final X()Lׅ/ul1;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ll1;->B:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Lׅ/tl1;

    .line 5
    .line 6
    iget-object v2, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 7
    .line 8
    iget-object v3, p0, Lׅ/ll1;->Х:Lׅ/kl1;

    .line 9
    .line 10
    invoke-direct {v1, v2, v3}, Lׅ/tl1;-><init>(Lׅ/yl1;Lׅ/kl1;)V

    .line 11
    .line 12
    .line 13
    iget v2, p0, Lׅ/ll1;->x:I

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-static {v1, v2, v3}, Lׅ/lr;->В(Lׅ/tl1;ILׅ/tt0;)Lׅ/ul1;

    .line 17
    .line 18
    .line 19
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    monitor-exit v0

    .line 24
    throw v1
.end method

.method public final x()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/ll1;->X:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/ll1;->A:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->take()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lׅ/ll1;->А:Ljava/lang/Object;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return-object v0

    .line 17
    :cond_0
    const-string v1, "null cannot be cast to non-null type T of com.maxmpz.audioplayer.scanner.folder.ScanCoordinator"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v1, "Worker take before initial roots were sealed"

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public final А()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 2
    .line 3
    sget-object v1, Lׅ/yl1;->B:Lׅ/yl1;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final В(Lׅ/kl1;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/ll1;->B:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 5
    .line 6
    sget-object v2, Lׅ/yl1;->B:Lׅ/yl1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :cond_0
    :try_start_1
    sget-object v1, Lׅ/yl1;->X:Lׅ/yl1;

    .line 13
    .line 14
    iput-object v1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 15
    .line 16
    iput-object p1, p0, Lׅ/ll1;->Х:Lׅ/kl1;

    .line 17
    .line 18
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lׅ/ll1;->A:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/util/concurrent/ArrayBlockingQueue;->drainTo(Ljava/util/Collection;)I

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v2, 0x0

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    :cond_2
    :goto_0
    if-ge v4, v1, :cond_4

    .line 44
    .line 45
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    add-int/lit8 v4, v4, 0x1

    .line 50
    .line 51
    iget-object v6, p0, Lׅ/ll1;->А:Ljava/lang/Object;

    .line 52
    .line 53
    if-eq v5, v6, :cond_2

    .line 54
    .line 55
    add-int/lit8 v3, v3, 0x1

    .line 56
    .line 57
    if-ltz v3, :cond_3

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    new-instance p1, Ljava/lang/ArithmeticException;

    .line 61
    .line 62
    const-string v1, "Count overflow has happened."

    .line 63
    .line 64
    invoke-direct {p1, v1}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :catchall_0
    move-exception p1

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    :goto_1
    iget p1, p0, Lׅ/ll1;->x:I

    .line 71
    .line 72
    sub-int/2addr p1, v3

    .line 73
    iput p1, p0, Lׅ/ll1;->x:I

    .line 74
    .line 75
    if-ltz p1, :cond_7

    .line 76
    .line 77
    iget p1, p0, Lׅ/ll1;->В:I

    .line 78
    .line 79
    :goto_2
    if-ge v2, p1, :cond_6

    .line 80
    .line 81
    iget-object v1, p0, Lׅ/ll1;->A:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 82
    .line 83
    iget-object v3, p0, Lׅ/ll1;->А:Ljava/lang/Object;

    .line 84
    .line 85
    invoke-virtual {v1, v3}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_5

    .line 90
    .line 91
    add-int/lit8 v2, v2, 0x1

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_5
    const-string p1, "Unable to wake scan workers"

    .line 95
    .line 96
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 97
    .line 98
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 102
    :cond_6
    monitor-exit v0

    .line 103
    return-void

    .line 104
    :cond_7
    :try_start_2
    const-string p1, "Negative scan outstanding count after cancellation"

    .line 105
    .line 106
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 107
    .line 108
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 112
    :goto_3
    monitor-exit v0

    .line 113
    throw p1
.end method

.method public final Х(Lׅ/ql1;)V
    .locals 4

    .line 1
    const-string v0, "Initial root published after terminal state="

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ll1;->B:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-object v2, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 7
    .line 8
    sget-object v3, Lׅ/yl1;->B:Lׅ/yl1;

    .line 9
    .line 10
    if-ne v2, v3, :cond_2

    .line 11
    .line 12
    iget-boolean v0, p0, Lׅ/ll1;->X:Z

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    iget v0, p0, Lׅ/ll1;->x:I

    .line 17
    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    iput v0, p0, Lׅ/ll1;->x:I

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/ll1;->A:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    monitor-exit v1

    .line 31
    return-void

    .line 32
    :cond_0
    :try_start_1
    iget p1, p0, Lׅ/ll1;->x:I

    .line 33
    .line 34
    add-int/lit8 p1, p1, -0x1

    .line 35
    .line 36
    iput p1, p0, Lׅ/ll1;->x:I

    .line 37
    .line 38
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string v0, "Initial scan roots exceed coordinator capacity"

    .line 41
    .line 42
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const-string p1, "Initial root published after sealing"

    .line 49
    .line 50
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_2
    iget-object p1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 57
    .line 58
    new-instance v2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    :goto_0
    monitor-exit v1

    .line 81
    throw p1
.end method

.method public final х()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/ll1;->B:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lׅ/ll1;->X:Z

    .line 5
    .line 6
    if-nez v1, :cond_3

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Lׅ/ll1;->X:Z

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 12
    .line 13
    sget-object v2, Lׅ/yl1;->B:Lׅ/yl1;

    .line 14
    .line 15
    if-ne v1, v2, :cond_2

    .line 16
    .line 17
    iget v1, p0, Lׅ/ll1;->x:I

    .line 18
    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 22
    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    sget-object v1, Lׅ/yl1;->A:Lׅ/yl1;

    .line 26
    .line 27
    iput-object v1, p0, Lׅ/ll1;->х:Lׅ/yl1;

    .line 28
    .line 29
    iget v1, p0, Lׅ/ll1;->В:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    :goto_0
    if-ge v2, v1, :cond_2

    .line 33
    .line 34
    iget-object v3, p0, Lׅ/ll1;->A:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 35
    .line 36
    iget-object v4, p0, Lׅ/ll1;->А:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_0

    .line 43
    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const-string v1, "Unable to wake scan workers"

    .line 48
    .line 49
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v2

    .line 55
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string v2, "Check failed."

    .line 58
    .line 59
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    :catchall_0
    move-exception v1

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    monitor-exit v0

    .line 66
    return-void

    .line 67
    :cond_3
    :try_start_1
    const-string v1, "Initial roots already sealed"

    .line 68
    .line 69
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    :goto_1
    monitor-exit v0

    .line 76
    throw v1
.end method
