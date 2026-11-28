.class public final Lׅ/z02;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/util/concurrent/RejectedExecutionHandler;


# virtual methods
.method public final rejectedExecution(Ljava/lang/Runnable;Ljava/util/concurrent/ThreadPoolExecutor;)V
    .locals 8

    .line 1
    const-string p2, "ThreadPool"

    .line 2
    .line 3
    const-string v0, "rejectedExecution"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    sget-object p2, Lׅ/a12;->А:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    new-instance p2, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 14
    .line 15
    invoke-direct {p2}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object p2, Lׅ/a12;->A:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 19
    .line 20
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 21
    .line 22
    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 23
    .line 24
    sget-object v6, Lׅ/a12;->A:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 25
    .line 26
    sget-object v7, Lׅ/a12;->В:Lׅ/us;

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    const/4 v2, 0x5

    .line 30
    const-wide/16 v3, 0x5

    .line 31
    .line 32
    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lׅ/a12;->А:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 36
    .line 37
    const/4 p2, 0x1

    .line 38
    invoke-virtual {v0, p2}, Ljava/util/concurrent/ThreadPoolExecutor;->allowCoreThreadTimeOut(Z)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    move-object p1, v0

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    sget-object p2, Lׅ/a12;->А:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 47
    .line 48
    invoke-virtual {p2, p1}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw p1
.end method
