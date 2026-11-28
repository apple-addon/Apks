.class public final Lׅ/ou2;
.super Lׅ/c22;
.source "_"


# virtual methods
.method public final H(Lׅ/ru2;Lׅ/qu2;Lׅ/qu2;)Z
    .locals 1

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    iget-object v0, p1, Lׅ/ru2;->y:Lׅ/qu2;

    .line 3
    .line 4
    if-ne v0, p2, :cond_0

    .line 5
    .line 6
    iput-object p3, p1, Lׅ/ru2;->y:Lׅ/qu2;

    .line 7
    .line 8
    monitor-exit p1

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :catchall_0
    move-exception p2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    monitor-exit p1

    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p2
.end method

.method public final K(Lׅ/qu2;Ljava/lang/Thread;)V
    .locals 0

    .line 1
    iput-object p2, p1, Lׅ/qu2;->В:Ljava/lang/Thread;

    .line 2
    .line 3
    return-void
.end method

.method public final y(Lׅ/mu2;)Lׅ/lu2;
    .locals 2

    .line 1
    sget-object v0, Lׅ/lu2;->B:Lׅ/lu2;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    iget-object v1, p1, Lׅ/ru2;->x:Lׅ/lu2;

    .line 5
    .line 6
    if-eq v1, v0, :cond_0

    .line 7
    .line 8
    iput-object v0, p1, Lׅ/ru2;->x:Lׅ/lu2;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    :goto_0
    monitor-exit p1

    .line 14
    return-object v1

    .line 15
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw v0
.end method

.method public final К(Lׅ/qu2;Lׅ/qu2;)V
    .locals 0

    .line 1
    iput-object p2, p1, Lׅ/qu2;->B:Lׅ/qu2;

    .line 2
    .line 3
    return-void
.end method

.method public final Н(Lׅ/ru2;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    iget-object v0, p1, Lׅ/ru2;->X:Ljava/lang/Object;

    .line 3
    .line 4
    if-ne v0, p2, :cond_0

    .line 5
    .line 6
    iput-object p3, p1, Lׅ/ru2;->X:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-exit p1

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :catchall_0
    move-exception p2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    monitor-exit p1

    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p2
.end method

.method public final у(Lׅ/mu2;)Lׅ/qu2;
    .locals 2

    .line 1
    sget-object v0, Lׅ/qu2;->А:Lׅ/qu2;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    iget-object v1, p1, Lׅ/ru2;->y:Lׅ/qu2;

    .line 5
    .line 6
    if-eq v1, v0, :cond_0

    .line 7
    .line 8
    iput-object v0, p1, Lׅ/ru2;->y:Lׅ/qu2;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    :goto_0
    monitor-exit p1

    .line 14
    return-object v1

    .line 15
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw v0
.end method
